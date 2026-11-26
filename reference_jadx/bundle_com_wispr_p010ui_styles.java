
// ===== FILE: com/wispr/p010ui/styles/AppsIndicatorKt.java =====
package com.wispr.p010ui.styles;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.data.styles.StyleCategory;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.C1966R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.jvm.functions.Function0;
import p000.AbstractC3839wo;
import p000.C2305f6;
import p000.C3404lo;
import p000.C3441mo;
import p000.av3;
import p000.e95;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.nf4;
import p000.nx3;
import p000.o40;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.ra0;
import p000.t05;
import p000.t40;
import p000.u26;
import p000.vo0;
import p000.wk0;
import p000.x40;
import p000.xe4;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u001d\u0010\u000b\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0012\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u000f\u0010\u0013\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0013\u0010\u0011\u001a\u000f\u0010\u0014\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\u0011¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/data/styles/StyleCategory;", "category", "Lav3;", "modifier", "", "AppsIndicator", "(Lcom/wispr/data/styles/StyleCategory;Lav3;Lyo0;II)V", "AppsIndicatorCompact", "", "", "icons", "OverlappingIcons", "(Ljava/util/List;Lyo0;I)V", "Lkotlin/Pair;", "categoryIconsAndDescription", "(Lcom/wispr/data/styles/StyleCategory;)Lkotlin/Pair;", "AppsIndicatorPersonalPreview", "(Lyo0;I)V", "AppsIndicatorWorkPreview", "AppsIndicatorEmailPreview", "AppsIndicatorOtherPreview", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AppsIndicatorKt {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StyleCategory.values().length];
            try {
                iArr[StyleCategory.PERSONAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StyleCategory.WORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StyleCategory.EMAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StyleCategory.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AppsIndicator(StyleCategory styleCategory, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        t05 m11860u;
        styleCategory.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1625074352);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11828d(styleCategory.ordinal()) ? 4 : 2) | i;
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
                xu3 xu3Var = xu3.f42743d;
                av3 av3Var3 = i4 != 0 ? xu3Var : av3Var2;
                Pair<List<Integer>, Integer> categoryIconsAndDescription = categoryIconsAndDescription(styleCategory);
                List list = (List) categoryIconsAndDescription.f27293d;
                int intValue = ((Number) categoryIconsAndDescription.f27294e).intValue();
                av3 m626e = AbstractC0119b.m626e(av3Var3, 1.0f);
                DpSize dpSize = DpSize.INSTANCE;
                av3 m18208R = qa7.m18208R(m626e, dpSize.m22712getMediumD9Ej5fM(), dpSize.m22714getMediumSmallD9Ej5fM());
                ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 48);
                int hashCode = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l = gp0Var.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18208R);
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
                OverlappingIcons(list, gp0Var, 0);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
                h76.m12055d(xe4.m20884w(gp0Var, intValue), null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getFadedDefaultTextStyle(), gp0Var, 0, 0, 131070);
                gp0Var = gp0Var;
                gp0Var.m11854q(true);
                av3Var2 = av3Var3;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C3441mo c3441mo = new C3441mo(0);
                c3441mo.f31415e = styleCategory;
                c3441mo.f31416i = av3Var2;
                c3441mo.f31417v = i;
                c3441mo.f31418w = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c3441mo;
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
    public static final Unit AppsIndicator$lambda$1(StyleCategory styleCategory, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        AppsIndicator(styleCategory, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    public static final void AppsIndicatorCompact(StyleCategory styleCategory, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        styleCategory.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-592177259);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11828d(styleCategory.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(av3Var) ? 32 : 16;
        }
        int i5 = 1;
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                av3Var = xu3.f42743d;
            }
            List list = (List) categoryIconsAndDescription(styleCategory).f27293d;
            av3 m640s = AbstractC0119b.m640s(av3Var, DimenKt.getAppIconSize() + (DimenKt.getAppIconOverlapOffset() * (list.size() - 1)));
            qn3 m20769d = x40.m20769d(g26.f18675B, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m640s);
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
            OverlappingIcons(list, gp0Var, 0);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3441mo c3441mo = new C3441mo(i5);
            c3441mo.f31415e = styleCategory;
            c3441mo.f31416i = av3Var;
            c3441mo.f31417v = i;
            c3441mo.f31418w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3441mo;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppsIndicatorCompact$lambda$1(StyleCategory styleCategory, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        AppsIndicatorCompact(styleCategory, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void AppsIndicatorEmailPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-109226096);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ThemeKt.FlowAppTheme(false, false, ComposableSingletons$AppsIndicatorKt.INSTANCE.m22881getLambda$153839403$ui(), gp0Var, 384, 3);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(21);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppsIndicatorEmailPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AppsIndicatorEmailPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AppsIndicatorOtherPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-634819684);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ThemeKt.FlowAppTheme(false, false, ComposableSingletons$AppsIndicatorKt.INSTANCE.m22883getLambda$679432991$ui(), gp0Var, 384, 3);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(18);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppsIndicatorOtherPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AppsIndicatorOtherPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AppsIndicatorPersonalPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-140606418);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ThemeKt.FlowAppTheme(false, false, ComposableSingletons$AppsIndicatorKt.INSTANCE.m22882getLambda$2070740791$ui(), gp0Var, 384, 3);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(19);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppsIndicatorPersonalPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AppsIndicatorPersonalPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AppsIndicatorWorkPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-814453443);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ThemeKt.FlowAppTheme(false, false, ComposableSingletons$AppsIndicatorKt.INSTANCE.getLambda$1262317400$ui(), gp0Var, 384, 3);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(20);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppsIndicatorWorkPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AppsIndicatorWorkPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OverlappingIcons(List<Integer> list, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1963515482);
        int i2 = (i & 6) == 0 ? ((i & 8) == 0 ? gp0Var.m11832f(list) : gp0Var.m11836h(list) ? 4 : 2) | i : i;
        int i3 = 0;
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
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
            ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            gp0Var.m11831e0(-1027424261);
            int i4 = 0;
            for (Object obj : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    C3246b.m14806o();
                    throw null;
                }
                int intValue = ((Number) obj).intValue();
                av3 m636o = AbstractC0119b.m636o(u26.m19689O(xu3Var, DimenKt.getAppIconOverlapOffset() * i4, 0.0f, 2), DimenKt.getAppIconSize());
                DpSize dpSize = DpSize.INSTANCE;
                float m22717getXxSmallD9Ej5fM = dpSize.m22717getXxSmallD9Ej5fM();
                long j = wk0.f41513f;
                e95 e95Var = f95.f17898a;
                av3 m17272q = nx3.m17272q(qa7.m18207Q(t40.m19341j(m636o, m22717getXxSmallD9Ej5fM, j, e95Var), dpSize.m22717getXxSmallD9Ej5fM()), ColorKt.getBorderLight(), e95Var);
                qn3 m20769d2 = x40.m20769d(g26.f18678L, false);
                int hashCode2 = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l2 = gp0Var.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m17272q);
                vo0.f40536a.getClass();
                Function0 function02 = C0370d.f4407b;
                gp0Var.m11839i0();
                if (gp0Var.f19554S) {
                    gp0Var.m11842k(function02);
                } else {
                    gp0Var.m11857r0();
                }
                ha4.m12129z(gp0Var, m20769d2, C0370d.f4412g);
                ha4.m12129z(gp0Var, m11844l2, C0370d.f4411f);
                ha4.m12122s(gp0Var, Integer.valueOf(hashCode2), C0370d.f4415j);
                ha4.m12126w(gp0Var, C0370d.f4416k);
                ha4.m12129z(gp0Var, m1010d2, C0370d.f4409d);
                o40.m17399e(nf4.m16963r(intValue, gp0Var, 0), null, nx3.m17278w(AbstractC0119b.m636o(xu3Var, DimenKt.getAppIconInnerSize()), f95.m10457b(dpSize.m22715getSmallD9Ej5fM())), null, null, 0.0f, null, gp0Var, 56, 120);
                gp0Var.m11854q(true);
                i4 = i5;
            }
            gp0Var.m11854q(false);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3404lo c3404lo = new C3404lo(i3);
            c3404lo.f30381e = list;
            c3404lo.f30382i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3404lo;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverlappingIcons$lambda$1(List list, int i, yo0 yo0Var, int i2) {
        OverlappingIcons(list, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final Pair<List<Integer>, Integer> categoryIconsAndDescription(StyleCategory styleCategory) {
        int i = WhenMappings.$EnumSwitchMapping$0[styleCategory.ordinal()];
        if (i == 1) {
            return new Pair<>(C3246b.m14801j(Integer.valueOf(C1966R.drawable.ic_app_messages), Integer.valueOf(C1966R.drawable.ic_app_messenger), Integer.valueOf(C1966R.drawable.ic_app_whatsapp), Integer.valueOf(C1966R.drawable.ic_app_telegram)), Integer.valueOf(C1966R.string.styles_apps_consumer_messengers));
        }
        if (i == 2) {
            return new Pair<>(C3246b.m14801j(Integer.valueOf(C1966R.drawable.ic_app_slack), Integer.valueOf(C1966R.drawable.ic_app_teams)), Integer.valueOf(C1966R.string.styles_apps_workplace_messengers));
        }
        if (i == 3) {
            return new Pair<>(C3246b.m14801j(Integer.valueOf(C1966R.drawable.ic_app_gmail), Integer.valueOf(C1966R.drawable.ic_app_chat), Integer.valueOf(C1966R.drawable.ic_app_outlook), Integer.valueOf(C1966R.drawable.ic_app_mail)), Integer.valueOf(C1966R.string.styles_apps_email));
        }
        if (i == 4) {
            return new Pair<>(C3246b.m14801j(Integer.valueOf(C1966R.drawable.ic_app_docs), Integer.valueOf(C1966R.drawable.ic_app_chatgpt), Integer.valueOf(C1966R.drawable.ic_app_notes)), Integer.valueOf(C1966R.string.styles_apps_other));
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/styles/C2195a.java =====
package com.wispr.p010ui.styles;

import com.wispr.p010ui.styles.StylesScreenState;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;

/* renamed from: com.wispr.ui.styles.a */
/* loaded from: classes3.dex */
public final class C2195a implements FlowCollector {

    /* renamed from: d */
    public /* synthetic */ StylesViewModel f14994d;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, nv0 nv0Var) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        boolean z;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        Map map = (Map) obj;
        StylesViewModel stylesViewModel = this.f14994d;
        mutableStateFlow = stylesViewModel._stylesByCategory;
        mutableStateFlow.setValue(map);
        mutableStateFlow2 = stylesViewModel._screenState;
        if (Intrinsics.m14858c(mutableStateFlow2.getValue(), StylesScreenState.Loading.INSTANCE)) {
            if (map.isEmpty()) {
                z = stylesViewModel.syncCompleted;
                if (z) {
                    mutableStateFlow3 = stylesViewModel._screenState;
                    mutableStateFlow3.setValue(StylesScreenState.Error.INSTANCE);
                }
            } else {
                mutableStateFlow4 = stylesViewModel._screenState;
                mutableStateFlow4.setValue(StylesScreenState.Content.INSTANCE);
            }
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/ComposableSingletons$AppsIndicatorKt.java =====
package com.wispr.p010ui.styles;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.data.styles.StyleCategory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.C3601qo;
import p000.gp0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$AppsIndicatorKt {
    public static final ComposableSingletons$AppsIndicatorKt INSTANCE = new ComposableSingletons$AppsIndicatorKt();

    /* renamed from: lambda$-2070740791, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45048lambda$2070740791 = new C0303a(false, -2070740791, new C3601qo(11));
    private static Function2<yo0, Integer, Unit> lambda$1262317400 = new C0303a(false, 1262317400, new C3601qo(12));

    /* renamed from: lambda$-153839403, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45047lambda$153839403 = new C0303a(false, -153839403, new C3601qo(13));

    /* renamed from: lambda$-679432991, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45049lambda$679432991 = new C0303a(false, -679432991, new C3601qo(14));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1262317400$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            AppsIndicatorKt.AppsIndicator(StyleCategory.WORK, null, gp0Var, 6, 2);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__153839403$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            AppsIndicatorKt.AppsIndicator(StyleCategory.EMAIL, null, gp0Var, 6, 2);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2070740791$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            AppsIndicatorKt.AppsIndicator(StyleCategory.PERSONAL, null, gp0Var, 6, 2);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__679432991$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            AppsIndicatorKt.AppsIndicator(StyleCategory.OTHER, null, gp0Var, 6, 2);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-153839403$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22881getLambda$153839403$ui() {
        return f45047lambda$153839403;
    }

    /* renamed from: getLambda$-2070740791$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22882getLambda$2070740791$ui() {
        return f45048lambda$2070740791;
    }

    /* renamed from: getLambda$-679432991$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22883getLambda$679432991$ui() {
        return f45049lambda$679432991;
    }

    public final Function2<yo0, Integer, Unit> getLambda$1262317400$ui() {
        return lambda$1262317400;
    }
}

// ===== FILE: com/wispr/p010ui/styles/ComposableSingletons$PersonalizationStepScreenKt.java =====
package com.wispr.p010ui.styles;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.data.styles.StyleCategory;
import com.wispr.data.styles.WritingStyle;
import com.wispr.design.ColorKt;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.C1966R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.c86;
import p000.do0;
import p000.eo0;
import p000.fo0;
import p000.gp0;
import p000.h76;
import p000.i60;
import p000.o95;
import p000.t70;
import p000.tf6;
import p000.u52;
import p000.xe4;
import p000.xo0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$PersonalizationStepScreenKt {
    public static final ComposableSingletons$PersonalizationStepScreenKt INSTANCE = new ComposableSingletons$PersonalizationStepScreenKt();

    /* renamed from: lambda$-580450009, reason: not valid java name */
    private static u52 f45050lambda$580450009 = new C0303a(false, -580450009, new eo0(1));

    /* renamed from: lambda$-619874773, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45051lambda$619874773 = new C0303a(false, -619874773, new do0(15));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__580450009$lambda$0(o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d(xe4.m20884w(gp0Var, C1966R.string.styles_cancel), null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getButtonTextStyle(), ColorKt.getNeutral800(), 0L, null, null, 0L, 0L, null, 16777214), gp0Var, 0, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__619874773$lambda$0(yo0 yo0Var, int i) {
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            StyleCategory styleCategory = StyleCategory.PERSONAL;
            WritingStyle defaultStyle = styleCategory.getDefaultStyle();
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new i60(15);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new t70(29);
                gp0Var.m11851o0(m11815Q2);
            }
            Function0 function0 = (Function0) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new fo0(i2);
                gp0Var.m11851o0(m11815Q3);
            }
            PersonalizationStepScreenKt.PersonalizationStepScreen(styleCategory, 0, defaultStyle, function1, function0, (Function0) m11815Q3, null, gp0Var, 224310, 64);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__619874773$lambda$0$0$0(WritingStyle writingStyle) {
        writingStyle.getClass();
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-580450009$ui, reason: not valid java name */
    public final u52 m22884getLambda$580450009$ui() {
        return f45050lambda$580450009;
    }

    /* renamed from: getLambda$-619874773$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22885getLambda$619874773$ui() {
        return f45051lambda$619874773;
    }
}

// ===== FILE: com/wispr/p010ui/styles/ComposableSingletons$SegmentedPickerKt.java =====
package com.wispr.p010ui.styles;

import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.DpSize;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.av3;
import p000.do0;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.i60;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.tf6;
import p000.vo0;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$SegmentedPickerKt {
    public static final ComposableSingletons$SegmentedPickerKt INSTANCE = new ComposableSingletons$SegmentedPickerKt();
    private static Function2<yo0, Integer, Unit> lambda$1601684130 = new C0303a(false, 1601684130, new do0(22));
    private static Function2<yo0, Integer, Unit> lambda$1541575715 = new C0303a(false, 1541575715, new do0(23));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1541575715$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            DpSize dpSize = DpSize.INSTANCE;
            float m22712getMediumD9Ej5fM = dpSize.m22712getMediumD9Ej5fM();
            xu3 xu3Var = xu3.f42743d;
            av3 m18207Q = qa7.m18207Q(xu3Var, m22712getMediumD9Ej5fM);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18207Q);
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
            List m14801j = C3246b.m14801j("Personal", "Work", "Email", "Other");
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new i60(16);
                gp0Var.m11851o0(m11815Q);
            }
            SegmentedPickerKt.SegmentedPicker(null, m14801j, 0, (Function1) m11815Q, gp0Var, 3504, 1);
            xp5.m20989u(dpSize, xu3Var, gp0Var);
            List m14801j2 = C3246b.m14801j("Personal", "Work", "Email", "Other");
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new i60(17);
                gp0Var.m11851o0(m11815Q2);
            }
            SegmentedPickerKt.SegmentedPicker(null, m14801j2, 2, (Function1) m11815Q2, gp0Var, 3504, 1);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1541575715$lambda$0$0$0$0(int i) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1541575715$lambda$0$0$1$0(int i) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1601684130$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    public final Function2<yo0, Integer, Unit> getLambda$1541575715$ui() {
        return lambda$1541575715;
    }

    public final Function2<yo0, Integer, Unit> getLambda$1601684130$ui() {
        return lambda$1601684130;
    }
}

// ===== FILE: com/wispr/p010ui/styles/ComposableSingletons$StylePersonalizationScreenKt.java =====
package com.wispr.p010ui.styles;

import androidx.compose.runtime.internal.C0303a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.do0;
import p000.fo0;
import p000.gp0;
import p000.tf6;
import p000.xo0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$StylePersonalizationScreenKt {
    public static final ComposableSingletons$StylePersonalizationScreenKt INSTANCE = new ComposableSingletons$StylePersonalizationScreenKt();

    /* renamed from: lambda$-20188387, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45052lambda$20188387 = new C0303a(false, -20188387, new do0(29));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__20188387$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new fo0(6);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new fo0(7);
                gp0Var.m11851o0(m11815Q2);
            }
            StylePersonalizationScreenKt.StylePersonalizationScreen(function0, (Function0) m11815Q2, null, gp0Var, 54, 4);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-20188387$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22886getLambda$20188387$ui() {
        return f45052lambda$20188387;
    }
}

// ===== FILE: com/wispr/p010ui/styles/ComposableSingletons$StyleSelectionBottomSheetKt.java =====
package com.wispr.p010ui.styles;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.data.styles.StyleCategory;
import com.wispr.data.styles.WritingStyle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.fo0;
import p000.gp0;
import p000.i60;
import p000.io0;
import p000.tf6;
import p000.xo0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$StyleSelectionBottomSheetKt {
    public static final ComposableSingletons$StyleSelectionBottomSheetKt INSTANCE = new ComposableSingletons$StyleSelectionBottomSheetKt();
    private static Function2<yo0, Integer, Unit> lambda$2005107057 = new C0303a(false, 2005107057, new io0(0));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2005107057$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            StyleCategory styleCategory = StyleCategory.PERSONAL;
            WritingStyle writingStyle = WritingStyle.CASUAL;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new i60(18);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new fo0(8);
                gp0Var.m11851o0(m11815Q2);
            }
            Function0 function0 = (Function0) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new fo0(9);
                gp0Var.m11851o0(m11815Q3);
            }
            StyleSelectionBottomSheetKt.StyleSelectionBottomSheet(styleCategory, writingStyle, writingStyle, false, function1, function0, (Function0) m11815Q3, gp0Var, 1797558);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2005107057$lambda$0$0$0(WritingStyle writingStyle) {
        writingStyle.getClass();
        return Unit.f27308a;
    }

    public final Function2<yo0, Integer, Unit> getLambda$2005107057$ui() {
        return lambda$2005107057;
    }
}

// ===== FILE: com/wispr/p010ui/styles/ComposableSingletons$StylesScreenKt.java =====
package com.wispr.p010ui.styles;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ColorKt;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.C1966R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.eo0;
import p000.fo0;
import p000.gp0;
import p000.h76;
import p000.io0;
import p000.o95;
import p000.u52;
import p000.xe4;
import p000.xo0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$StylesScreenKt {
    public static final ComposableSingletons$StylesScreenKt INSTANCE = new ComposableSingletons$StylesScreenKt();

    /* renamed from: lambda$-1933981787, reason: not valid java name */
    private static u52 f45053lambda$1933981787 = new C0303a(false, -1933981787, new eo0(14));
    private static Function2<yo0, Integer, Unit> lambda$149150650 = new C0303a(false, 149150650, new io0(1));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_149150650$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new fo0(10);
                gp0Var.m11851o0(m11815Q);
            }
            StylesScreenKt.StylesErrorState("Something went wrong. Please try again.", (Function0) m11815Q, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1933981787$lambda$0(o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d(xe4.m20884w(gp0Var, C1966R.string.styles_retry), null, ColorKt.getPrimary800(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var, 0, 0, 131066);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1933981787$ui, reason: not valid java name */
    public final u52 m22887getLambda$1933981787$ui() {
        return f45053lambda$1933981787;
    }

    public final Function2<yo0, Integer, Unit> getLambda$149150650$ui() {
        return lambda$149150650;
    }
}

// ===== FILE: com/wispr/p010ui/styles/PersonalizationNavAction.java =====
package com.wispr.p010ui.styles;

import kotlin.Metadata;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/styles/PersonalizationNavAction;", "", "GoToStep", "Finish", "StepSaveFailed", "SaveFailed", "Lcom/wispr/ui/styles/PersonalizationNavAction$Finish;", "Lcom/wispr/ui/styles/PersonalizationNavAction$GoToStep;", "Lcom/wispr/ui/styles/PersonalizationNavAction$SaveFailed;", "Lcom/wispr/ui/styles/PersonalizationNavAction$StepSaveFailed;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface PersonalizationNavAction {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/styles/PersonalizationNavAction$Finish;", "Lcom/wispr/ui/styles/PersonalizationNavAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Finish implements PersonalizationNavAction {
        public static final int $stable = 0;
        public static final Finish INSTANCE = new Finish();

        private Finish() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Finish);
        }

        public int hashCode() {
            return 309980098;
        }

        public String toString() {
            return "Finish";
        }
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/styles/PersonalizationNavAction$GoToStep;", "Lcom/wispr/ui/styles/PersonalizationNavAction;", "stepIndex", "", "<init>", "(I)V", "getStepIndex", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class GoToStep implements PersonalizationNavAction {
        public static final int $stable = 0;
        private final int stepIndex;

        public GoToStep(int i) {
            this.stepIndex = i;
        }

        public static /* synthetic */ GoToStep copy$default(GoToStep goToStep, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = goToStep.stepIndex;
            }
            return goToStep.copy(i);
        }

        /* renamed from: component1, reason: from getter */
        public final int getStepIndex() {
            return this.stepIndex;
        }

        public final GoToStep copy(int stepIndex) {
            return new GoToStep(stepIndex);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GoToStep) && this.stepIndex == ((GoToStep) other).stepIndex;
        }

        public final int getStepIndex() {
            return this.stepIndex;
        }

        public int hashCode() {
            return Integer.hashCode(this.stepIndex);
        }

        public String toString() {
            return sx2.m19177i(this.stepIndex, "GoToStep(stepIndex=", ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/styles/PersonalizationNavAction$SaveFailed;", "Lcom/wispr/ui/styles/PersonalizationNavAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class SaveFailed implements PersonalizationNavAction {
        public static final int $stable = 0;
        public static final SaveFailed INSTANCE = new SaveFailed();

        private SaveFailed() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SaveFailed);
        }

        public int hashCode() {
            return 205955017;
        }

        public String toString() {
            return "SaveFailed";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/styles/PersonalizationNavAction$StepSaveFailed;", "Lcom/wispr/ui/styles/PersonalizationNavAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class StepSaveFailed implements PersonalizationNavAction {
        public static final int $stable = 0;
        public static final StepSaveFailed INSTANCE = new StepSaveFailed();

        private StepSaveFailed() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof StepSaveFailed);
        }

        public int hashCode() {
            return -491781067;
        }

        public String toString() {
            return "StepSaveFailed";
        }
    }
}

// ===== FILE: com/wispr/p010ui/styles/PersonalizationStepScreenKt.java =====
package com.wispr.p010ui.styles;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.material3.AbstractC0242b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0424p;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.data.styles.StyleCategory;
import com.wispr.data.styles.WritingStyle;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.design.components.HighlightRange;
import com.wispr.design.components.StyleCardKt;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C2317fi;
import p000.C3667s6;
import p000.C3685so;
import p000.C3763uo;
import p000.C3775uz;
import p000.a36;
import p000.av3;
import p000.b22;
import p000.c86;
import p000.ck5;
import p000.d46;
import p000.db0;
import p000.db7;
import p000.e95;
import p000.ec4;
import p000.ef3;
import p000.f95;
import p000.ff3;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.ir5;
import p000.k84;
import p000.m95;
import p000.n95;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.o70;
import p000.o95;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.qm6;
import p000.qn3;
import p000.t05;
import p000.t10;
import p000.t40;
import p000.u26;
import p000.v12;
import p000.vj4;
import p000.vo0;
import p000.w12;
import p000.w66;
import p000.wh3;
import p000.wj4;
import p000.wk0;
import p000.x02;
import p000.x40;
import p000.xe4;
import p000.xj4;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aa\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0011\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\u0010\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a-\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001f\"\u0014\u0010!\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\"\u0014\u0010#\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"\"\u0017\u0010$\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m14736d2 = {"Lcom/wispr/data/styles/StyleCategory;", "category", "", "stepIndex", "Lcom/wispr/data/styles/WritingStyle;", "selectedStyle", "Lkotlin/Function1;", "", "onStyleSelected", "Lkotlin/Function0;", "onCancel", "onNext", "Lav3;", "modifier", "PersonalizationStepScreen", "(Lcom/wispr/data/styles/StyleCategory;ILcom/wispr/data/styles/WritingStyle;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lav3;Lyo0;II)V", "activeStep", "PersonalizationHeader", "(Lkotlin/jvm/functions/Function0;ILyo0;II)V", "totalSteps", "StepIndicatorRow", "(IILav3;Lyo0;II)V", "", "buttonText", "onClick", "PersonalizationBottomBar", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "PersonalizationStepScreenPreview", "(Lyo0;I)V", "Le95;", "stepIndicatorShape", "Le95;", "cardShape", "selectedCardBorderModifier", "Lav3;", "unselectedCardBorderModifier", "TOTAL_STEPS", "I", "getTOTAL_STEPS", "()I", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PersonalizationStepScreenKt {
    private static final int TOTAL_STEPS;
    private static final e95 cardShape;
    private static final av3 selectedCardBorderModifier;
    private static final e95 stepIndicatorShape = f95.m10457b(DimenKt.getStepIndicatorCornerRadius());
    private static final av3 unselectedCardBorderModifier;

    static {
        DpSize dpSize = DpSize.INSTANCE;
        e95 m10457b = f95.m10457b(dpSize.m22715getSmallD9Ej5fM());
        cardShape = m10457b;
        float m22717getXxSmallD9Ej5fM = dpSize.m22717getXxSmallD9Ej5fM();
        long borderDark = ColorKt.getBorderDark();
        xu3 xu3Var = xu3.f42743d;
        selectedCardBorderModifier = t40.m19341j(xu3Var, m22717getXxSmallD9Ej5fM, borderDark, m10457b);
        unselectedCardBorderModifier = t40.m19341j(xu3Var, dpSize.m22717getXxSmallD9Ej5fM(), ColorKt.getBorderLight(), m10457b);
        TOTAL_STEPS = StyleCategory.getEntries().size();
    }

    public static final void PersonalizationBottomBar(String str, Function0<Unit> function0, yo0 yo0Var, int i) {
        int i2;
        Function0<Unit> function02 = function0;
        str.getClass();
        function02.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1050322443);
        if ((i & 6) == 0) {
            i2 = i | (gp0Var.m11832f(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function02) ? 32 : 16;
        }
        int i3 = i2;
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            xu3 xu3Var = xu3.f42743d;
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            long j = wk0.f41513f;
            av3 m17272q = nx3.m17272q(m626e, j, np3.f32564O);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m17272q);
            vo0.f40536a.getClass();
            Function0 function03 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function03);
            } else {
                gp0Var.m11857r0();
            }
            Function2 function2 = C0370d.f4412g;
            ha4.m12129z(gp0Var, m17638a, function2);
            Function2 function22 = C0370d.f4411f;
            ha4.m12129z(gp0Var, m11844l, function22);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var, valueOf, function23);
            Function1 function1 = C0370d.f4416k;
            ha4.m12126w(gp0Var, function1);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var, m1010d, function24);
            zx6.m21720a(null, 0.0f, ColorKt.getBorderLight(), gp0Var, 0, 3);
            av3 m626e2 = AbstractC0119b.m626e(xu3Var, 1.0f);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m9216c0 = db7.m9216c0(qa7.m18208R(m626e2, dpSize.m22710getLargeD9Ej5fM(), dpSize.m22710getLargeD9Ej5fM()), AbstractC0424p.m1486a(), new qm6(22));
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m9216c0);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function03);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m20769d, function2);
            ha4.m12129z(gp0Var, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function1);
            ha4.m12129z(gp0Var, m1010d2, function24);
            e95 m10457b = f95.m10457b(DimenKt.getButtonCornerRadius());
            o70 o70Var = new o70(ColorKt.getNeutral900(), j, ColorKt.getNeutral900(), j);
            av3 m628g = AbstractC0119b.m628g(AbstractC0119b.m626e(xu3Var, 1.0f), DimenKt.getSmallButtonHeight());
            ef3 ef3Var = new ef3(3);
            ef3Var.f16953e = str;
            VarHandle.storeStoreFence();
            function02 = function0;
            AbstractC0242b.m847a(function02, m628g, false, m10457b, o70Var, null, null, null, i13.m12497E(521829151, ef3Var, gp0Var), gp0Var, ((i3 >> 3) & 14) | WordLimitSheetLaunch.FLAGS, 484);
            gp0Var = gp0Var;
            gp0Var.m11854q(true);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3667s6 c3667s6 = new C3667s6(2);
            c3667s6.f37219e = str;
            c3667s6.f37220i = function02;
            c3667s6.f37221v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3667s6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationBottomBar$lambda$0$0$0(String str, o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d(str, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getButtonTextStyle(), wk0.f41513f, 0L, null, null, 0L, 0L, null, 16777214), gp0Var, 0, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationBottomBar$lambda$1(String str, Function0 function0, int i, yo0 yo0Var, int i2) {
        PersonalizationBottomBar(str, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PersonalizationHeader(Function0<Unit> function0, int i, yo0 yo0Var, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        Function0<Unit> function02;
        int i7;
        t05 m11860u;
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1506226200);
        if ((i2 & 6) == 0) {
            i4 = (gp0Var.m11836h(function0) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i8 = i3 & 2;
        if (i8 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i5 = i;
            i4 |= gp0Var.m11828d(i5) ? 32 : 16;
            i6 = i4;
            int i9 = 1;
            if (gp0Var.m11817V(i6 & 1, (i6 & 19) == 18)) {
                function02 = function0;
                gp0Var.m11820Y();
                i7 = i5;
            } else {
                int i10 = i8 != 0 ? -1 : i5;
                xu3 xu3Var = xu3.f42743d;
                av3 m628g = AbstractC0119b.m628g(AbstractC0119b.m626e(xu3Var, 1.0f), DimenKt.getNavigationBarHeight());
                DpSize dpSize = DpSize.INSTANCE;
                av3 m18209S = qa7.m18209S(m628g, dpSize.m22714getMediumSmallD9Ej5fM(), 0.0f, 2);
                n95 m16404a = m95.m16404a(AbstractC3839wo.f41615g, g26.f18685S, gp0Var, 54);
                int hashCode = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l = gp0Var.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18209S);
                vo0.f40536a.getClass();
                Function0 function03 = C0370d.f4407b;
                gp0Var.m11839i0();
                if (gp0Var.f19554S) {
                    gp0Var.m11842k(function03);
                } else {
                    gp0Var.m11857r0();
                }
                ha4.m12129z(gp0Var, m16404a, C0370d.f4412g);
                ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
                ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
                ha4.m12126w(gp0Var, C0370d.f4416k);
                ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
                AbstractC0242b.m855i(function0, null, false, null, null, null, ComposableSingletons$PersonalizationStepScreenKt.INSTANCE.m22884getLambda$580450009$ui(), gp0Var, (i6 & 14) | WordLimitSheetLaunch.FLAGS, 510);
                gp0Var = gp0Var;
                function02 = function0;
                i7 = i10;
                StepIndicatorRow(i7, 0, qa7.m18211U(xu3Var, 0.0f, 0.0f, 0.0f, dpSize.m22712getMediumD9Ej5fM(), 7), gp0Var, (i6 >> 3) & 14, 2);
                gp0Var.m11854q(true);
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                ff3 ff3Var = new ff3(i9);
                ff3Var.f18041w = function02;
                ff3Var.f18038e = i7;
                ff3Var.f18039i = i2;
                ff3Var.f18040v = i3;
                VarHandle.storeStoreFence();
                m11860u.f38135d = ff3Var;
                return;
            }
            return;
        }
        i5 = i;
        i6 = i4;
        int i92 = 1;
        if (gp0Var.m11817V(i6 & 1, (i6 & 19) == 18)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationHeader$lambda$1(Function0 function0, int i, int i2, int i3, yo0 yo0Var, int i4) {
        PersonalizationHeader(function0, i, yo0Var, ec4.m9957S(i2 | 1), i3);
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PersonalizationStepScreen(StyleCategory styleCategory, int i, WritingStyle writingStyle, Function1<? super WritingStyle, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, av3 av3Var, yo0 yo0Var, int i2, int i3) {
        av3 av3Var2;
        int i4;
        WritingStyle writingStyle2;
        gp0 gp0Var;
        t05 m11860u;
        Function0 function03;
        Object obj;
        Function1<? super WritingStyle, Unit> function12 = function1;
        Function0<Unit> function04 = function02;
        styleCategory.getClass();
        writingStyle.getClass();
        function12.getClass();
        function0.getClass();
        function04.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1680549769);
        int i5 = (i2 & 6) == 0 ? (gp0Var2.m11828d(styleCategory.ordinal()) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i5 |= gp0Var2.m11828d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= gp0Var2.m11828d(writingStyle.ordinal()) ? y13.f42929j : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= gp0Var2.m11836h(function12) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= gp0Var2.m11836h(function0) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= gp0Var2.m11836h(function04) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        int i6 = i3 & 64;
        if (i6 != 0) {
            i5 |= 1572864;
        } else if ((1572864 & i2) == 0) {
            av3Var2 = av3Var;
            i5 |= gp0Var2.m11832f(av3Var2) ? 1048576 : 524288;
            i4 = i5;
            if (gp0Var2.m11817V(i4 & 1, (599187 & i5) == 599186)) {
                writingStyle2 = writingStyle;
                gp0Var2.m11820Y();
                gp0Var = gp0Var2;
            } else {
                xu3 xu3Var = xu3.f42743d;
                av3 av3Var3 = i6 != 0 ? xu3Var : av3Var2;
                av3 m17272q = nx3.m17272q(av3Var3.then(AbstractC0119b.f2069c), wk0.f41513f, np3.f32564O);
                t10 t10Var = g26.f18686T;
                C3685so c3685so = AbstractC3839wo.f41611c;
                ql0 m17638a = ol0.m17638a(c3685so, t10Var, gp0Var2, 0);
                av3 av3Var4 = av3Var3;
                int hashCode = Long.hashCode(gp0Var2.f19555T);
                gj4 m11844l = gp0Var2.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m17272q);
                vo0.f40536a.getClass();
                Function0 function05 = C0370d.f4407b;
                gp0Var2.m11839i0();
                if (gp0Var2.f19554S) {
                    gp0Var2.m11842k(function05);
                } else {
                    gp0Var2.m11857r0();
                }
                Function2 function2 = C0370d.f4412g;
                ha4.m12129z(gp0Var2, m17638a, function2);
                Function2 function22 = C0370d.f4411f;
                ha4.m12129z(gp0Var2, m11844l, function22);
                Integer valueOf = Integer.valueOf(hashCode);
                Function2 function23 = C0370d.f4415j;
                ha4.m12122s(gp0Var2, valueOf, function23);
                Function1 function13 = C0370d.f4416k;
                ha4.m12126w(gp0Var2, function13);
                Function2 function24 = C0370d.f4409d;
                ha4.m12129z(gp0Var2, m1010d, function24);
                int i7 = i4 >> 12;
                PersonalizationHeader(function0, i, gp0Var2, (i7 & 14) | (i4 & 112), 0);
                zx6.m21720a(null, 0.0f, ColorKt.getBorderLight(), gp0Var2, 0, 3);
                av3 m19692R = u26.m19692R(AbstractC0119b.m626e(ColumnScopeInstance.f2043a.m621c(xu3Var, 1.0f, true), 1.0f), u26.m19690P(gp0Var2), true, true);
                DpSize dpSize = DpSize.INSTANCE;
                av3 m18209S = qa7.m18209S(m19692R, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
                ql0 m17638a2 = ol0.m17638a(c3685so, g26.f18687U, gp0Var2, 48);
                int hashCode2 = Long.hashCode(gp0Var2.f19555T);
                gj4 m11844l2 = gp0Var2.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var2, m18209S);
                gp0Var2.m11839i0();
                if (gp0Var2.f19554S) {
                    function03 = function05;
                    gp0Var2.m11842k(function03);
                } else {
                    function03 = function05;
                    gp0Var2.m11857r0();
                }
                ha4.m12129z(gp0Var2, m17638a2, function2);
                ha4.m12129z(gp0Var2, m11844l2, function22);
                db0.m9173w(hashCode2, gp0Var2, function23, gp0Var2, function13);
                ha4.m12129z(gp0Var2, m1010d2, function24);
                nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22716getXxLargeD9Ej5fM()));
                C2317fi c2317fi = new C2317fi();
                c2317fi.m10549c(xe4.m20884w(gp0Var2, C1966R.string.styles_how_do_you_write));
                int m10554h = c2317fi.m10554h(new ir5(ColorKt.getAccentPurple(), 0L, (b22) null, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65534));
                try {
                    String lowerCase = styleCategory.getDisplayName().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    c2317fi.m10549c(lowerCase.concat("?"));
                    c2317fi.m10551e(m10554h);
                    Function0 function06 = function03;
                    h76.m12056e(c2317fi.m10555i(), null, 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, null, TypeKt.getPersonalizationTitleStyle(), gp0Var2, 0, 0, 261118);
                    gp0 gp0Var3 = gp0Var2;
                    xp5.m20989u(dpSize, xu3Var, gp0Var3);
                    int i8 = i4;
                    AppsIndicatorKt.AppsIndicatorCompact(styleCategory, null, gp0Var3, i8 & 14, 2);
                    nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var, dpSize.m22716getXxLargeD9Ej5fM()));
                    C3763uo m20583g = AbstractC3839wo.m20583g(dpSize.m22712getMediumD9Ej5fM());
                    int i9 = 0;
                    ql0 m17638a3 = ol0.m17638a(m20583g, t10Var, gp0Var3, 0);
                    int hashCode3 = Long.hashCode(gp0Var3.f19555T);
                    gj4 m11844l3 = gp0Var3.m11844l();
                    av3 m1010d3 = AbstractC0308b.m1010d(gp0Var3, xu3Var);
                    gp0Var3.m11839i0();
                    if (gp0Var3.f19554S) {
                        gp0Var3.m11842k(function06);
                    } else {
                        gp0Var3.m11857r0();
                    }
                    ha4.m12129z(gp0Var3, m17638a3, function2);
                    ha4.m12129z(gp0Var3, m11844l3, function22);
                    db0.m9173w(hashCode3, gp0Var3, function23, gp0Var3, function13);
                    ha4.m12129z(gp0Var3, m1010d3, function24);
                    gp0Var3.m11831e0(1911775488);
                    gp0 gp0Var4 = gp0Var3;
                    for (WritingStyle writingStyle3 : styleCategory.getAvailableStyles()) {
                        StylePreviewContent previewContentFor = StylePreviewDataKt.previewContentFor(writingStyle3, styleCategory, gp0Var4, (i8 << 3) & 112, i9);
                        int i10 = writingStyle3 == writingStyle ? 1 : i9;
                        String title = previewContentFor.getTitle();
                        String subtitle = previewContentFor.getSubtitle();
                        String avatarLetter = previewContentFor.getAvatarLetter();
                        String bodyText = previewContentFor.getBodyText();
                        List<HighlightRange> highlights = previewContentFor.getHighlights();
                        int i11 = ((i8 & 7168) == 2048 ? 1 : i9) | (gp0Var4.m11828d(writingStyle3.ordinal()) ? 1 : 0);
                        Object m11815Q = gp0Var4.m11815Q();
                        if (i11 != 0 || m11815Q == xo0.f42596a) {
                            vj4 vj4Var = new vj4(i9);
                            vj4Var.f40451e = function1;
                            vj4Var.f40452i = writingStyle3;
                            VarHandle.storeStoreFence();
                            gp0Var4.m11851o0(vj4Var);
                            obj = vj4Var;
                        } else {
                            obj = m11815Q;
                        }
                        gp0 gp0Var5 = gp0Var4;
                        StyleCardKt.StyleCard(title, subtitle, avatarLetter, bodyText, i10, highlights, false, true, (Function0) obj, i10 != 0 ? selectedCardBorderModifier : unselectedCardBorderModifier, gp0Var5, 12582912, 64);
                        i9 = i9;
                        gp0Var4 = gp0Var5;
                        i8 = i8;
                    }
                    writingStyle2 = writingStyle;
                    function12 = function1;
                    gp0Var4.m11854q(i9);
                    gp0Var4.m11854q(true);
                    nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var, DpSize.INSTANCE.m22712getMediumD9Ej5fM()));
                    gp0Var4.m11854q(true);
                    function04 = function02;
                    PersonalizationBottomBar(xe4.m20884w(gp0Var4, C1966R.string.styles_next), function04, gp0Var4, i7 & 112);
                    gp0Var4.m11854q(true);
                    av3Var2 = av3Var4;
                    gp0Var = gp0Var4;
                } catch (Throwable th) {
                    c2317fi.m10551e(m10554h);
                    throw th;
                }
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                wj4 wj4Var = new wj4();
                wj4Var.f41503d = styleCategory;
                wj4Var.f41504e = i;
                wj4Var.f41505i = writingStyle2;
                wj4Var.f41506v = function12;
                wj4Var.f41507w = function0;
                wj4Var.f41499A = function04;
                wj4Var.f41500B = av3Var2;
                wj4Var.f41501L = i2;
                wj4Var.f41502M = i3;
                VarHandle.storeStoreFence();
                m11860u.f38135d = wj4Var;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        i4 = i5;
        if (gp0Var2.m11817V(i4 & 1, (599187 & i5) == 599186)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationStepScreen$lambda$0$0$1$0$0$0(Function1 function1, WritingStyle writingStyle) {
        function1.invoke(writingStyle);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationStepScreen$lambda$1(StyleCategory styleCategory, int i, WritingStyle writingStyle, Function1 function1, Function0 function0, Function0 function02, av3 av3Var, int i2, int i3, yo0 yo0Var, int i4) {
        PersonalizationStepScreen(styleCategory, i, writingStyle, function1, function0, function02, av3Var, yo0Var, ec4.m9957S(i2 | 1), i3);
        return Unit.f27308a;
    }

    private static final void PersonalizationStepScreenPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1749577840);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ThemeKt.FlowAppTheme(false, false, ComposableSingletons$PersonalizationStepScreenKt.INSTANCE.m22885getLambda$619874773$ui(), gp0Var, 432, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(25);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationStepScreenPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PersonalizationStepScreenPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void StepIndicatorRow(int i, int i2, av3 av3Var, yo0 yo0Var, int i3, int i4) {
        int i5;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-557896150);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (gp0Var.m11828d(i) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i7 = i4 & 2;
        if (i7 != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= gp0Var.m11828d(i2) ? 32 : 16;
        }
        int i8 = i4 & 4;
        if (i8 != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= gp0Var.m11832f(av3Var) ? y13.f42929j : 128;
        }
        if (gp0Var.m11817V(i5 & 1, (i5 & 147) != 146)) {
            if (i6 != 0) {
                i = -1;
            }
            if (i7 != 0) {
                i2 = TOTAL_STEPS;
            }
            xu3 xu3Var = xu3.f42743d;
            if (i8 != 0) {
                av3Var = xu3Var;
            }
            n95 m16404a = m95.m16404a(AbstractC3839wo.m20583g(DpSize.INSTANCE.m22707getExtraSmallD9Ej5fM()), g26.f18683Q, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, av3Var);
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
            gp0Var.m11831e0(394397822);
            int i9 = 0;
            while (i9 < i2) {
                x40.m20766a(nx3.m17272q(AbstractC0119b.m628g(AbstractC0119b.m640s(xu3Var, DimenKt.getStepIndicatorWidth()), DpSize.INSTANCE.m22707getExtraSmallD9Ej5fM()), i9 <= i ? ColorKt.getBorderDark() : ColorKt.getBorderLight(), stepIndicatorShape), gp0Var, 0);
                i9++;
            }
            gp0Var.m11854q(false);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            xj4 xj4Var = new xj4();
            xj4Var.f42411d = i;
            xj4Var.f42412e = i2;
            xj4Var.f42413i = av3Var;
            xj4Var.f42414v = i3;
            xj4Var.f42415w = i4;
            VarHandle.storeStoreFence();
            m11860u.f38135d = xj4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepIndicatorRow$lambda$1(int i, int i2, av3 av3Var, int i3, int i4, yo0 yo0Var, int i5) {
        StepIndicatorRow(i, i2, av3Var, yo0Var, ec4.m9957S(i3 | 1), i4);
        return Unit.f27308a;
    }

    public static final int getTOTAL_STEPS() {
        return TOTAL_STEPS;
    }
}

// ===== FILE: com/wispr/p010ui/styles/SegmentedPickerKt.java =====
package com.wispr.p010ui.styles;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.material3.AbstractC0242b;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.C3221k3;
import p000.av3;
import p000.b22;
import p000.ba4;
import p000.bw0;
import p000.c86;
import p000.cf1;
import p000.dd0;
import p000.e95;
import p000.ec4;
import p000.ek5;
import p000.fk5;
import p000.fl0;
import p000.ft1;
import p000.gl0;
import p000.gp0;
import p000.h40;
import p000.h76;
import p000.i13;
import p000.if5;
import p000.ik5;
import p000.jf5;
import p000.ll4;
import p000.nb4;
import p000.nf5;
import p000.np3;
import p000.om5;
import p000.t05;
import p000.wk0;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aC\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\bH\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m14736d2 = {"Lav3;", "modifier", "", "", "options", "", "selectedIndex", "Lkotlin/Function1;", "", "onOptionSelected", "SegmentedPicker", "(Lav3;Ljava/util/List;ILkotlin/jvm/functions/Function1;Lyo0;II)V", "SegmentedPickerPreview", "(Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SegmentedPickerKt {
    public static final void SegmentedPicker(av3 av3Var, List<String> list, int i, Function1<? super Integer, Unit> function1, yo0 yo0Var, int i2, int i3) {
        av3 av3Var2;
        int i4;
        av3 av3Var3;
        long j;
        long j2;
        list.getClass();
        function1.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1757912717);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            av3Var2 = av3Var;
        } else if ((i2 & 6) == 0) {
            av3Var2 = av3Var;
            i4 = (gp0Var.m11832f(av3Var2) ? 4 : 2) | i2;
        } else {
            av3Var2 = av3Var;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? gp0Var.m11832f(list) : gp0Var.m11836h(list) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= gp0Var.m11828d(i) ? y13.f42929j : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= gp0Var.m11836h(function1) ? 2048 : 1024;
        }
        if (gp0Var.m11817V(i4 & 1, (i4 & 1171) != 1170)) {
            av3Var3 = i5 != 0 ? xu3.f42743d : av3Var2;
            float f = jf5.f25736a;
            long pageNavigationBarBackground = ColorKt.getPageNavigationBarBackground();
            long j3 = wk0.f41509b;
            long j4 = wk0.f41519l;
            long m3Gray = ColorKt.getM3Gray();
            long pageNavigationBarBackground2 = ColorKt.getPageNavigationBarBackground();
            long pageNavigationBarBackground3 = ColorKt.getPageNavigationBarBackground();
            long j5 = wk0.f41520m;
            fl0 fl0Var = (fl0) gp0Var.m11840j(gl0.f19464a);
            if5 if5Var = fl0Var.f18177h0;
            if (if5Var == null) {
                ColorSchemeKeyTokens colorSchemeKeyTokens = nb4.f32180g;
                long m11724e = gl0.m11724e(fl0Var, colorSchemeKeyTokens);
                long m11724e2 = gl0.m11724e(fl0Var, nb4.f32181h);
                ColorSchemeKeyTokens colorSchemeKeyTokens2 = nb4.f32178e;
                long m11724e3 = gl0.m11724e(fl0Var, colorSchemeKeyTokens2);
                long j6 = wk0.f41519l;
                j = j3;
                long m11724e4 = gl0.m11724e(fl0Var, nb4.f32183j);
                long m11724e5 = gl0.m11724e(fl0Var, colorSchemeKeyTokens2);
                long m11724e6 = gl0.m11724e(fl0Var, colorSchemeKeyTokens);
                ColorSchemeKeyTokens colorSchemeKeyTokens3 = nb4.f32174a;
                long m11724e7 = gl0.m11724e(fl0Var, colorSchemeKeyTokens3);
                j2 = j4;
                float f2 = nb4.f32175b;
                long m20551c = wk0.m20551c(f2, m11724e7);
                long m11724e8 = gl0.m11724e(fl0Var, colorSchemeKeyTokens2);
                float f3 = nb4.f32176c;
                if5Var = new if5(m11724e, m11724e2, m11724e3, j6, m11724e4, m11724e5, m11724e6, m20551c, wk0.m20551c(f3, m11724e8), j6, wk0.m20551c(f2, gl0.m11724e(fl0Var, colorSchemeKeyTokens3)), wk0.m20551c(f3, gl0.m11724e(fl0Var, colorSchemeKeyTokens2)));
                fl0Var.f18177h0 = if5Var;
            } else {
                j = j3;
                j2 = j4;
            }
            long j7 = pageNavigationBarBackground != 16 ? pageNavigationBarBackground : if5Var.f21542a;
            long j8 = j != 16 ? j : if5Var.f21543b;
            long j9 = pageNavigationBarBackground2 != 16 ? pageNavigationBarBackground2 : if5Var.f21544c;
            long j10 = j2 != 16 ? j2 : if5Var.f21545d;
            if (m3Gray == 16) {
                m3Gray = if5Var.f21546e;
            }
            if5 if5Var2 = new if5(j7, j8, j9, j10, m3Gray, pageNavigationBarBackground3 != 16 ? pageNavigationBarBackground3 : if5Var.f21547f, j5 != 16 ? j5 : if5Var.f21548g, j5 != 16 ? j5 : if5Var.f21549h, j5 != 16 ? j5 : if5Var.f21550i, j5 != 16 ? j5 : if5Var.f21551j, j5 != 16 ? j5 : if5Var.f21552k, j5 != 16 ? j5 : if5Var.f21553l);
            av3 m626e = AbstractC0119b.m626e(av3Var3, 1.0f);
            nf5 nf5Var = new nf5();
            nf5Var.f32313d = list;
            nf5Var.f32314e = i;
            nf5Var.f32315i = function1;
            nf5Var.f32316v = if5Var2;
            VarHandle.storeStoreFence();
            AbstractC0242b.m852f(m626e, 0.0f, i13.m12497E(-61681640, nf5Var, gp0Var), gp0Var, 384);
        } else {
            gp0Var.m11820Y();
            av3Var3 = av3Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ft1 ft1Var = new ft1(2);
            ft1Var.f18424A = av3Var3;
            ft1Var.f18427e = list;
            ft1Var.f18428i = i;
            ft1Var.f18425B = function1;
            ft1Var.f18429v = i2;
            ft1Var.f18430w = i3;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ft1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        if (r10 == p000.xo0.f42596a) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [gf2] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit SegmentedPicker$lambda$0(List list, int i, Function1 function1, if5 if5Var, om5 om5Var, yo0 yo0Var, int i2) {
        om5 om5Var2;
        int i3;
        Object obj;
        e95 e95Var;
        om5Var.getClass();
        int i4 = 2;
        if ((i2 & 6) == 0) {
            om5Var2 = om5Var;
            i3 = i2 | (((gp0) yo0Var).m11832f(om5Var2) ? 4 : 2);
        } else {
            om5Var2 = om5Var;
            i3 = i2;
        }
        int i5 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            int i6 = 0;
            for (Object obj2 : list) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    C3246b.m14806o();
                    throw null;
                }
                String str = (String) obj2;
                boolean z = i6 == i ? i5 : 0;
                boolean m11832f = gp0Var.m11832f(function1) | gp0Var.m11828d(i6);
                Object m11815Q = gp0Var.m11815Q();
                if (!m11832f) {
                    obj = m11815Q;
                }
                C3221k3 c3221k3 = new C3221k3(i4);
                c3221k3.f26584i = function1;
                c3221k3.f26583e = i6;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3221k3);
                obj = c3221k3;
                Function0 function0 = (Function0) obj;
                float f = jf5.f25736a;
                int size = list.size();
                ek5 m12705b = ik5.m12705b(nb4.f32182i, gp0Var);
                m12705b.getClass();
                e95 e95Var2 = (e95) m12705b;
                if (size != i5) {
                    if (i6 == 0) {
                        cf1 cf1Var = fk5.f18130i;
                        e95Var = e95.m9919a(e95Var2, null, cf1Var, cf1Var, null, 9);
                    } else if (i6 == size - 1) {
                        cf1 cf1Var2 = fk5.f18130i;
                        e95Var = e95.m9919a(e95Var2, cf1Var2, null, null, cf1Var2, 6);
                    } else {
                        e95Var = np3.f32564O;
                    }
                    e95Var2 = e95Var;
                }
                h40 m9299b = dd0.m9299b(DpSize.INSTANCE.m22717getXxSmallD9Ej5fM(), ColorKt.getPageNavigationBarBackground());
                Function2<yo0, Integer, Unit> lambda$1601684130$ui = ComposableSingletons$SegmentedPickerKt.INSTANCE.getLambda$1601684130$ui();
                bw0 bw0Var = new bw0(3);
                bw0Var.f8213i = str;
                bw0Var.f8212e = z;
                VarHandle.storeStoreFence();
                AbstractC0242b.m850d(om5Var2, z, function0, e95Var2, null, false, if5Var, m9299b, null, lambda$1601684130$ui, i13.m12497E(1358067952, bw0Var, gp0Var), gp0Var, i3 & 14);
                om5Var2 = om5Var;
                i6 = i7;
                i5 = i5;
            }
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedPicker$lambda$0$0$0$0(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedPicker$lambda$0$0$1(String str, boolean z, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d(str, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getPillLabelStyle(), z ? wk0.f41509b : ColorKt.getM3Gray(), 0L, z ? b22.f7394N : b22.f7393M, null, ba4.m2350i(-0.08d), 0L, null, 16777082), gp0Var, 0, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedPicker$lambda$1(av3 av3Var, List list, int i, Function1 function1, int i2, int i3, yo0 yo0Var, int i4) {
        SegmentedPicker(av3Var, list, i, function1, yo0Var, ec4.m9957S(i2 | 1), i3);
        return Unit.f27308a;
    }

    private static final void SegmentedPickerPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-535195128);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ThemeKt.FlowAppTheme(false, false, ComposableSingletons$SegmentedPickerKt.INSTANCE.getLambda$1541575715$ui(), gp0Var, 432, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(26);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedPickerPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        SegmentedPickerPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylePersonalizationScreenKt.java =====
package com.wispr.p010ui.styles;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.FlowColors;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.C1966R;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C2266e4;
import p000.C2317fi;
import p000.C2443hi;
import p000.C3404lo;
import p000.C3685so;
import p000.C3775uz;
import p000.a36;
import p000.aq5;
import p000.av3;
import p000.b22;
import p000.c86;
import p000.ck5;
import p000.d46;
import p000.db0;
import p000.e95;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.ir5;
import p000.ju0;
import p000.ku0;
import p000.m95;
import p000.mf4;
import p000.n95;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.o40;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.t05;
import p000.t10;
import p000.t40;
import p000.v12;
import p000.vo0;
import p000.w12;
import p000.w66;
import p000.wh3;
import p000.wk0;
import p000.x02;
import p000.xe4;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\u0006\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\b\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\r\u001a\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u000f\u0010\t\"\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m14736d2 = {"Lkotlin/Function0;", "", "onCancel", "onStartPersonalization", "Lav3;", "modifier", "StylePersonalizationScreen", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lav3;Lyo0;II)V", "AppIconsGrid", "(Lyo0;I)V", "", "", "icons", "AppIconRow", "(Ljava/util/List;Lyo0;I)V", "StylePersonalizationScreenPreview", "Le95;", "iconCorner", "Le95;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class StylePersonalizationScreenKt {
    private static final e95 iconCorner = f95.m10457b(DpSize.INSTANCE.m22714getMediumSmallD9Ej5fM());

    private static final void AppIconRow(List<Integer> list, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-668054963);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? gp0Var.m11832f(list) : gp0Var.m11836h(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            n95 m16404a = m95.m16404a(AbstractC3839wo.m20583g(DpSize.INSTANCE.m22712getMediumD9Ej5fM()), g26.f18683Q, gp0Var, 0);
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
            ha4.m12129z(gp0Var, m16404a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            gp0Var.m11831e0(840616245);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                mf4 m16963r = nf4.m16963r(((Number) it.next()).intValue(), gp0Var, 0);
                ku0.f29498a.getClass();
                ju0 ju0Var = g26.f18698e0;
                av3 m636o = AbstractC0119b.m636o(xu3Var, DpSize.INSTANCE.m22709getHugeD9Ej5fM());
                e95 e95Var = iconCorner;
                o40.m17399e(m16963r, null, t40.m19341j(nx3.m17278w(m636o, e95Var), DimenKt.getTranscriptLogCardPillBorderWidth(), FlowColors.INSTANCE.m22726getInitBorderColor0d7_KjU(), e95Var), null, ju0Var, 0.0f, null, gp0Var, 24632, LanguageOuterClass.Language.LANGUAGE_GERMAN_SWISS_VALUE);
            }
            gp0Var.m11854q(false);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3404lo c3404lo = new C3404lo(i3);
            c3404lo.f30381e = list;
            c3404lo.f30382i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3404lo;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppIconRow$lambda$1(List list, int i, yo0 yo0Var, int i2) {
        AppIconRow(list, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AppIconsGrid(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(365747920);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            List m14801j = C3246b.m14801j(Integer.valueOf(C1966R.drawable.ic_app_messages), Integer.valueOf(C1966R.drawable.ic_app_whatsapp), Integer.valueOf(C1966R.drawable.ic_app_messenger));
            List m14801j2 = C3246b.m14801j(Integer.valueOf(C1966R.drawable.ic_app_telegram), Integer.valueOf(C1966R.drawable.ic_app_gmail), Integer.valueOf(C1966R.drawable.ic_app_chat), Integer.valueOf(C1966R.drawable.ic_app_mail));
            List m14801j3 = C3246b.m14801j(Integer.valueOf(C1966R.drawable.ic_app_outlook), Integer.valueOf(C1966R.drawable.ic_app_teams), Integer.valueOf(C1966R.drawable.ic_app_slack));
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.m20583g(DpSize.INSTANCE.m22712getMediumD9Ej5fM()), g26.f18687U, gp0Var, 48);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3.f42743d);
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
            AppIconRow(m14801j, gp0Var, 0);
            AppIconRow(m14801j2, gp0Var, 0);
            AppIconRow(m14801j3, gp0Var, 0);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(12);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppIconsGrid$lambda$1(int i, yo0 yo0Var, int i2) {
        AppIconsGrid(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void StylePersonalizationScreen(Function0<Unit> function0, Function0<Unit> function02, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        int i4;
        t05 m11860u;
        function0.getClass();
        function02.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(343349391);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11836h(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11836h(function02) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var.m11832f(av3Var2) ? y13.f42929j : 128;
            i4 = i3;
            if (gp0Var.m11817V(i4 & 1, (i4 & 147) == 146)) {
                gp0Var.m11820Y();
            } else {
                xu3 xu3Var = xu3.f42743d;
                av3 av3Var3 = i5 != 0 ? xu3Var : av3Var2;
                av3 m17272q = nx3.m17272q(av3Var3.then(AbstractC0119b.f2069c), wk0.f41513f, np3.f32564O);
                t10 t10Var = g26.f18686T;
                C3685so c3685so = AbstractC3839wo.f41611c;
                ql0 m17638a = ol0.m17638a(c3685so, t10Var, gp0Var, 0);
                int hashCode = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l = gp0Var.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var, m17272q);
                vo0.f40536a.getClass();
                Function0 function03 = C0370d.f4407b;
                gp0Var.m11839i0();
                if (gp0Var.f19554S) {
                    gp0Var.m11842k(function03);
                } else {
                    gp0Var.m11857r0();
                }
                Function2 function2 = C0370d.f4412g;
                ha4.m12129z(gp0Var, m17638a, function2);
                Function2 function22 = C0370d.f4411f;
                ha4.m12129z(gp0Var, m11844l, function22);
                Integer valueOf = Integer.valueOf(hashCode);
                Function2 function23 = C0370d.f4415j;
                ha4.m12122s(gp0Var, valueOf, function23);
                Function1 function1 = C0370d.f4416k;
                ha4.m12126w(gp0Var, function1);
                Function2 function24 = C0370d.f4409d;
                ha4.m12129z(gp0Var, m1010d, function24);
                PersonalizationStepScreenKt.PersonalizationHeader(function0, 0, gp0Var, i4 & 14, 2);
                av3 av3Var4 = av3Var3;
                zx6.m21720a(null, 0.0f, ColorKt.getBorderLight(), gp0Var, 0, 3);
                av3 m626e = AbstractC0119b.m626e(ColumnScopeInstance.f2043a.m621c(xu3Var, 1.0f, true), 1.0f);
                DpSize dpSize = DpSize.INSTANCE;
                av3 m18209S = qa7.m18209S(m626e, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
                ql0 m17638a2 = ol0.m17638a(c3685so, g26.f18687U, gp0Var, 48);
                int hashCode2 = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l2 = gp0Var.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m18209S);
                gp0Var.m11839i0();
                if (gp0Var.f19554S) {
                    gp0Var.m11842k(function03);
                } else {
                    gp0Var.m11857r0();
                }
                ha4.m12129z(gp0Var, m17638a2, function2);
                ha4.m12129z(gp0Var, m11844l2, function22);
                db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function1);
                ha4.m12129z(gp0Var, m1010d2, function24);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22716getXxLargeD9Ej5fM()));
                gp0Var.m11831e0(16457353);
                C2317fi c2317fi = new C2317fi();
                c2317fi.m10549c(xe4.m20884w(gp0Var, C1966R.string.styles_personalize_title));
                c2317fi.m10549c(" ");
                int m10554h = c2317fi.m10554h(new ir5(0L, 0L, (b22) null, v12.m19911a(1), (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65527));
                try {
                    c2317fi.m10549c(xe4.m20884w(gp0Var, C1966R.string.styles_personalize_title_you));
                    c2317fi.m10551e(m10554h);
                    C2443hi m10555i = c2317fi.m10555i();
                    gp0Var.m11854q(false);
                    h76.m12056e(m10555i, null, 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, null, TypeKt.getPersonalizationTitleStyle(), gp0Var, 0, 0, 261118);
                    xp5.m20989u(dpSize, xu3Var, gp0Var);
                    h76.m12055d(xe4.m20884w(gp0Var, C1966R.string.styles_personalize_subtitle), AbstractC0119b.m640s(xu3Var, DimenKt.getPersonalizationSubtitleWidth()), 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getEducationCardSubtitleStyle(), ColorKt.getNeutral800(), 0L, null, null, 0L, 0L, null, 16777214), gp0Var, 0, 0, 130044);
                    gp0Var = gp0Var;
                    nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22716getXxLargeD9Ej5fM()));
                    AppIconsGrid(gp0Var, 0);
                    gp0Var.m11854q(true);
                    PersonalizationStepScreenKt.PersonalizationBottomBar(xe4.m20884w(gp0Var, C1966R.string.styles_start_personalization), function02, gp0Var, i4 & 112);
                    gp0Var.m11854q(true);
                    av3Var2 = av3Var4;
                } catch (Throwable th) {
                    c2317fi.m10551e(m10554h);
                    throw th;
                }
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C2266e4 c2266e4 = new C2266e4(4);
                c2266e4.f16565e = function0;
                c2266e4.f16566i = function02;
                c2266e4.f16567v = av3Var2;
                c2266e4.f16568w = i;
                c2266e4.f16563A = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c2266e4;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        i4 = i3;
        if (gp0Var.m11817V(i4 & 1, (i4 & 147) == 146)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StylePersonalizationScreen$lambda$1(Function0 function0, Function0 function02, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        StylePersonalizationScreen(function0, function02, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void StylePersonalizationScreenPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(961890114);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ThemeKt.FlowAppTheme(false, false, ComposableSingletons$StylePersonalizationScreenKt.INSTANCE.m22886getLambda$20188387$ui(), gp0Var, 432, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(11);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StylePersonalizationScreenPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        StylePersonalizationScreenPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylePreviewCardKt.java =====
package com.wispr.p010ui.styles;

import com.wispr.data.styles.StyleCategory;
import com.wispr.data.styles.WritingStyle;
import com.wispr.design.DpSize;
import com.wispr.design.components.StyleCardKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.C2429h4;
import p000.av3;
import p000.ec4;
import p000.gp0;
import p000.qa7;
import p000.t05;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/data/styles/StyleCategory;", "category", "Lcom/wispr/data/styles/WritingStyle;", "selectedStyle", "Lkotlin/Function0;", "", "onClick", "Lav3;", "modifier", "StylePreviewCard", "(Lcom/wispr/data/styles/StyleCategory;Lcom/wispr/data/styles/WritingStyle;Lkotlin/jvm/functions/Function0;Lav3;Lyo0;II)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class StylePreviewCardKt {
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void StylePreviewCard(StyleCategory styleCategory, WritingStyle writingStyle, Function0<Unit> function0, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        t05 m11860u;
        styleCategory.getClass();
        writingStyle.getClass();
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1919917633);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11828d(styleCategory.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11828d(writingStyle.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11836h(function0) ? y13.f42929j : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var.m11832f(av3Var2) ? 2048 : 1024;
            if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
                gp0Var.m11820Y();
            } else {
                av3 av3Var3 = i4 != 0 ? xu3.f42743d : av3Var2;
                StylePreviewContent previewContentFor = StylePreviewDataKt.previewContentFor(writingStyle, styleCategory, gp0Var, ((i3 >> 3) & 14) | ((i3 << 3) & 112), 0);
                StyleCardKt.StyleCard(previewContentFor.getTitle(), previewContentFor.getSubtitle(), previewContentFor.getAvatarLetter(), previewContentFor.getBodyText(), true, null, true, false, function0, qa7.m18209S(av3Var3, DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2), gp0Var, ((i3 << 18) & 234881024) | 1597440, 160);
                av3Var2 = av3Var3;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C2429h4 c2429h4 = new C2429h4(13);
                c2429h4.f20123v = styleCategory;
                c2429h4.f20118A = writingStyle;
                c2429h4.f20124w = function0;
                c2429h4.f20119B = av3Var2;
                c2429h4.f20121e = i;
                c2429h4.f20122i = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c2429h4;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StylePreviewCard$lambda$0(StyleCategory styleCategory, WritingStyle writingStyle, Function0 function0, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        StylePreviewCard(styleCategory, writingStyle, function0, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylePreviewContent.java =====
package com.wispr.p010ui.styles;

import com.wispr.design.components.HighlightRange;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.xp5;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012Ê\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001f"}, m14736d2 = {"Lcom/wispr/ui/styles/StylePreviewContent;", "", CustomerIOPushNotificationHandler.TITLE_KEY, "", "subtitle", "avatarLetter", "bodyText", "highlights", "", "Lcom/wispr/design/components/HighlightRange;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getAvatarLetter", "getBodyText", "getHighlights", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class StylePreviewContent {
    public static final int $stable = 8;
    private final String avatarLetter;
    private final String bodyText;
    private final List<HighlightRange> highlights;
    private final String subtitle;
    private final String title;

    public StylePreviewContent(String str, String str2, String str3, String str4, List<HighlightRange> list) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        this.title = str;
        this.subtitle = str2;
        this.avatarLetter = str3;
        this.bodyText = str4;
        this.highlights = list;
    }

    public static /* synthetic */ StylePreviewContent copy$default(StylePreviewContent stylePreviewContent, String str, String str2, String str3, String str4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stylePreviewContent.title;
        }
        if ((i & 2) != 0) {
            str2 = stylePreviewContent.subtitle;
        }
        if ((i & 4) != 0) {
            str3 = stylePreviewContent.avatarLetter;
        }
        if ((i & 8) != 0) {
            str4 = stylePreviewContent.bodyText;
        }
        if ((i & 16) != 0) {
            list = stylePreviewContent.highlights;
        }
        List list2 = list;
        String str5 = str3;
        return stylePreviewContent.copy(str, str2, str5, str4, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAvatarLetter() {
        return this.avatarLetter;
    }

    /* renamed from: component4, reason: from getter */
    public final String getBodyText() {
        return this.bodyText;
    }

    public final List<HighlightRange> component5() {
        return this.highlights;
    }

    public final StylePreviewContent copy(String title, String subtitle, String avatarLetter, String bodyText, List<HighlightRange> highlights) {
        title.getClass();
        subtitle.getClass();
        avatarLetter.getClass();
        bodyText.getClass();
        highlights.getClass();
        return new StylePreviewContent(title, subtitle, avatarLetter, bodyText, highlights);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StylePreviewContent)) {
            return false;
        }
        StylePreviewContent stylePreviewContent = (StylePreviewContent) other;
        return Intrinsics.m14858c(this.title, stylePreviewContent.title) && Intrinsics.m14858c(this.subtitle, stylePreviewContent.subtitle) && Intrinsics.m14858c(this.avatarLetter, stylePreviewContent.avatarLetter) && Intrinsics.m14858c(this.bodyText, stylePreviewContent.bodyText) && Intrinsics.m14858c(this.highlights, stylePreviewContent.highlights);
    }

    public final String getAvatarLetter() {
        return this.avatarLetter;
    }

    public final String getBodyText() {
        return this.bodyText;
    }

    public final List<HighlightRange> getHighlights() {
        return this.highlights;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.highlights.hashCode() + xp5.m20974f(xp5.m20974f(xp5.m20974f(this.title.hashCode() * 31, this.subtitle, 31), this.avatarLetter, 31), this.bodyText, 31);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.avatarLetter;
        String str4 = this.bodyText;
        List<HighlightRange> list = this.highlights;
        StringBuilder m11491m = AbstractC2387g.m11491m("StylePreviewContent(title=", str, ", subtitle=", str2, ", avatarLetter=");
        xp5.m20992x(m11491m, str3, ", bodyText=", str4, ", highlights=");
        return AbstractC2387g.m11488j(m11491m, list, ")");
    }

    public StylePreviewContent(String str, String str2, String str3, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i & 16) != 0 ? EmptyList.f27311d : list);
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylePreviewDataKt.java =====
package com.wispr.p010ui.styles;

import com.wispr.data.styles.StyleCategory;
import com.wispr.data.styles.WritingStyle;
import com.wispr.design.components.HighlightRange;
import com.wispr.design.components.HighlightType;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.dashboard.DashboardContractKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import p000.gp0;
import p000.ra0;
import p000.xe4;
import p000.xp5;
import p000.yo0;

@Metadata(m14735d1 = {"\u00002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u001aQ\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00012.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u0000\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\"&\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\"&\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011\"&\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011\"&\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011\"&\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011\"&\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011\"&\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011\"&\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0011\"&\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011\"&\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0011\"&\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0011\"&\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0011¨\u0006\u001d"}, m14736d2 = {"", "Lkotlin/Pair;", "", "Lcom/wispr/design/components/HighlightType;", "segments", "", "Lcom/wispr/design/components/HighlightRange;", "buildHighlightedPreview", "([Lkotlin/Pair;)Lkotlin/Pair;", "Lcom/wispr/data/styles/WritingStyle;", DashboardContractKt.TAB_STYLE, "Lcom/wispr/data/styles/StyleCategory;", "category", "Lcom/wispr/ui/styles/StylePreviewContent;", "previewContentFor", "(Lcom/wispr/data/styles/WritingStyle;Lcom/wispr/data/styles/StyleCategory;Lyo0;II)Lcom/wispr/ui/styles/StylePreviewContent;", "personalFormal", "Lkotlin/Pair;", "personalCasual", "personalVeryCasual", "workFormal", "workCasual", "workExcited", "emailFormal", "emailCasual", "emailExcited", "otherFormal", "otherCasual", "otherExcited", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class StylePreviewDataKt {
    private static final Pair<String, List<HighlightRange>> emailCasual;
    private static final Pair<String, List<HighlightRange>> emailExcited;
    private static final Pair<String, List<HighlightRange>> emailFormal;
    private static final Pair<String, List<HighlightRange>> otherCasual;
    private static final Pair<String, List<HighlightRange>> otherExcited;
    private static final Pair<String, List<HighlightRange>> otherFormal;
    private static final Pair<String, List<HighlightRange>> personalCasual;
    private static final Pair<String, List<HighlightRange>> personalFormal;
    private static final Pair<String, List<HighlightRange>> personalVeryCasual;
    private static final Pair<String, List<HighlightRange>> workCasual;
    private static final Pair<String, List<HighlightRange>> workExcited;
    private static final Pair<String, List<HighlightRange>> workFormal;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[WritingStyle.values().length];
            try {
                iArr[WritingStyle.FORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WritingStyle.CASUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WritingStyle.VERY_CASUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WritingStyle.EXCITED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WritingStyle.DEFAULT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[StyleCategory.values().length];
            try {
                iArr2[StyleCategory.PERSONAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[StyleCategory.WORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[StyleCategory.EMAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[StyleCategory.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    static {
        HighlightType highlightType = HighlightType.TEXT;
        Pair pair = new Pair("H", highlightType);
        Pair pair2 = new Pair("ey", null);
        HighlightType highlightType2 = HighlightType.PUNCTUATION;
        personalFormal = buildHighlightedPreview(pair, pair2, new Pair(",", highlightType2), new Pair(" are you free for lunch tomorrow? ", null), new Pair("L", highlightType), new Pair("et’s do 12 if that works for you", null), new Pair(".", highlightType2));
        personalCasual = buildHighlightedPreview(new Pair("H", highlightType), new Pair("ey", null), new Pair(" are you free for lunch tomorrow? ", null), new Pair("L", highlightType), new Pair("et’s do 12 if that works for you", null));
        personalVeryCasual = buildHighlightedPreview(new Pair("h", highlightType), new Pair("ey are you free for lunch tomorrow? ", null), new Pair("l", highlightType), new Pair("et’s do 12 if that works for you", null));
        workFormal = buildHighlightedPreview(new Pair("H", highlightType), new Pair("ey", null), new Pair(",", highlightType2), new Pair(" if you’re free", null), new Pair(",", highlightType2), new Pair(" let’s chat about the great results", null), new Pair(".", highlightType2));
        workCasual = buildHighlightedPreview(new Pair("H", highlightType), new Pair("ey", null), new Pair(",", highlightType2), new Pair(" if you’re free let’s chat about the great results", null));
        Pair pair3 = new Pair("H", highlightType);
        Pair pair4 = new Pair("ey", null);
        Pair pair5 = new Pair(",", highlightType2);
        Pair pair6 = new Pair(" if you’re free", null);
        Pair pair7 = new Pair(",", highlightType2);
        Pair pair8 = new Pair(" let’s chat about the great results", null);
        HighlightType highlightType3 = HighlightType.PUNCTUATION_LARGE;
        workExcited = buildHighlightedPreview(pair3, pair4, pair5, pair6, pair7, pair8, new Pair("!", highlightType3));
        emailFormal = buildHighlightedPreview(new Pair("H", highlightType), new Pair("i Alex", null), new Pair(",", highlightType2), new Pair("\n\n", null), new Pair("I", highlightType), new Pair("t was great talking with you today. ", null), new Pair("L", highlightType), new Pair("ooking forward to our next chat", null), new Pair(".", highlightType2), new Pair("\n\nBest, Mary", null));
        emailCasual = buildHighlightedPreview(new Pair("H", highlightType), new Pair("i Alex", null), new Pair(",", highlightType2), new Pair(" it was great talking with you today. ", null), new Pair("L", highlightType), new Pair("ooking forward to our next chat", null), new Pair(".", highlightType2), new Pair("\n\nBest, Mary", null));
        emailExcited = buildHighlightedPreview(new Pair("H", highlightType), new Pair("i Alex", null), new Pair(",", highlightType2), new Pair("\n\n", null), new Pair("I", highlightType), new Pair("t was great talking with you today. ", null), new Pair("L", highlightType), new Pair("ooking forward to our next chat", null), new Pair("!", highlightType3), new Pair("\n\nBest, Mary", null));
        otherFormal = buildHighlightedPreview(new Pair("So", highlightType), new Pair(" far", null), new Pair(",", highlightType2), new Pair(" ", null), new Pair("I am", highlightType), new Pair(" enjoying the new workout routine.\n\n", null), new Pair("I am", highlightType), new Pair(" excited for tomorrow’s workout", null), new Pair(",", highlightType2), new Pair(" especially after a full night of rest", null), new Pair(".", highlightType2));
        otherCasual = buildHighlightedPreview(new Pair("So", highlightType), new Pair(" far ", null), new Pair("I’m", highlightType), new Pair(" enjoying the new workout routine.\n\n", null), new Pair("I’m", highlightType), new Pair(" excited for tomorrow’s workout especially after a full night of rest", null), new Pair(".", highlightType2));
        otherExcited = buildHighlightedPreview(new Pair("So", highlightType), new Pair(" far", null), new Pair(",", highlightType2), new Pair(" ", null), new Pair("I’m", highlightType), new Pair(" enjoying the new workout routine.\n\n", null), new Pair("I’m", highlightType), new Pair(" excited for tomorrow’s workout", null), new Pair(",", highlightType2), new Pair(" especially after a full night of rest", null), new Pair("!", highlightType3));
    }

    private static final Pair<String, List<HighlightRange>> buildHighlightedPreview(Pair<String, ? extends HighlightType>... pairArr) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        for (Pair<String, ? extends HighlightType> pair : pairArr) {
            String str = (String) pair.f27293d;
            HighlightType highlightType = (HighlightType) pair.f27294e;
            int length = sb.length();
            sb.append(str);
            if (highlightType != null) {
                arrayList.add(new HighlightRange(length, sb.length(), highlightType));
            }
        }
        return new Pair<>(sb.toString(), arrayList);
    }

    public static final StylePreviewContent previewContentFor(WritingStyle writingStyle, StyleCategory styleCategory, yo0 yo0Var, int i, int i2) {
        Pair<String, List<HighlightRange>> pair;
        writingStyle.getClass();
        if ((i2 & 2) != 0) {
            styleCategory = StyleCategory.PERSONAL;
        }
        int i3 = WhenMappings.$EnumSwitchMapping$1[styleCategory.ordinal()];
        if (i3 == 1) {
            int i4 = WhenMappings.$EnumSwitchMapping$0[writingStyle.ordinal()];
            pair = i4 != 1 ? i4 != 2 ? i4 != 3 ? personalFormal : personalVeryCasual : personalCasual : personalFormal;
        } else if (i3 == 2) {
            int i5 = WhenMappings.$EnumSwitchMapping$0[writingStyle.ordinal()];
            pair = i5 != 1 ? i5 != 2 ? i5 != 4 ? workFormal : workExcited : workCasual : workFormal;
        } else if (i3 == 3) {
            int i6 = WhenMappings.$EnumSwitchMapping$0[writingStyle.ordinal()];
            pair = i6 != 1 ? i6 != 2 ? i6 != 4 ? emailFormal : emailExcited : emailCasual : emailFormal;
        } else {
            if (i3 != 4) {
                ra0.m18540d();
                return null;
            }
            int i7 = WhenMappings.$EnumSwitchMapping$0[writingStyle.ordinal()];
            pair = i7 != 1 ? i7 != 2 ? i7 != 4 ? otherFormal : otherExcited : otherCasual : otherFormal;
        }
        String str = (String) pair.f27293d;
        List list = (List) pair.f27294e;
        int i8 = WhenMappings.$EnumSwitchMapping$0[writingStyle.ordinal()];
        if (i8 == 1) {
            gp0 gp0Var = (gp0) yo0Var;
            gp0Var.m11831e0(-262521668);
            StylePreviewContent stylePreviewContent = new StylePreviewContent(xe4.m20884w(gp0Var, C1966R.string.style_formal_title), xe4.m20884w(gp0Var, C1966R.string.style_formal_subtitle), "J", str, list);
            gp0Var.m11854q(false);
            return stylePreviewContent;
        }
        if (i8 == 2) {
            gp0 gp0Var2 = (gp0) yo0Var;
            gp0Var2.m11831e0(-262512100);
            StylePreviewContent stylePreviewContent2 = new StylePreviewContent(xe4.m20884w(gp0Var2, C1966R.string.style_casual_title), xe4.m20884w(gp0Var2, C1966R.string.style_casual_subtitle), "J", str, list);
            gp0Var2.m11854q(false);
            return stylePreviewContent2;
        }
        if (i8 == 3) {
            gp0 gp0Var3 = (gp0) yo0Var;
            gp0Var3.m11831e0(-262502362);
            StylePreviewContent stylePreviewContent3 = new StylePreviewContent(xe4.m20884w(gp0Var3, C1966R.string.style_very_casual_title), xe4.m20884w(gp0Var3, C1966R.string.style_very_casual_subtitle), "J", str, list);
            gp0Var3.m11854q(false);
            return stylePreviewContent3;
        }
        if (i8 == 4) {
            gp0 gp0Var4 = (gp0) yo0Var;
            gp0Var4.m11831e0(-262492450);
            StylePreviewContent stylePreviewContent4 = new StylePreviewContent(xe4.m20884w(gp0Var4, C1966R.string.style_excited_title), xe4.m20884w(gp0Var4, C1966R.string.style_excited_subtitle), "J", str, list);
            gp0Var4.m11854q(false);
            return stylePreviewContent4;
        }
        if (i8 != 5) {
            throw xp5.m20986r(-262521871, (gp0) yo0Var, false);
        }
        gp0 gp0Var5 = (gp0) yo0Var;
        gp0Var5.m11831e0(-262482786);
        StylePreviewContent stylePreviewContent5 = new StylePreviewContent(xe4.m20884w(gp0Var5, C1966R.string.style_default_title), xe4.m20884w(gp0Var5, C1966R.string.style_default_subtitle), "J", str, list);
        gp0Var5.m11854q(false);
        return stylePreviewContent5;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StyleSelectionBottomSheetKt$StyleSelectionBottomSheet$1$1$1$1$1.java =====
package com.wispr.p010ui.styles;

import androidx.compose.material3.C0291z;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.styles.StyleSelectionBottomSheetKt$StyleSelectionBottomSheet$1$1$1$1$1", m19201f = "StyleSelectionBottomSheet.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_LINGALA_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class StyleSelectionBottomSheetKt$StyleSelectionBottomSheet$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14945d;

    /* renamed from: e */
    public final /* synthetic */ C0291z f14946e;

    /* renamed from: i */
    public final /* synthetic */ Function0 f14947i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleSelectionBottomSheetKt$StyleSelectionBottomSheet$1$1$1$1$1(C0291z c0291z, Function0 function0, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14946e = c0291z;
        this.f14947i = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new StyleSelectionBottomSheetKt$StyleSelectionBottomSheet$1$1$1$1$1(this.f14946e, this.f14947i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StyleSelectionBottomSheetKt$StyleSelectionBottomSheet$1$1$1$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14945d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.f14945d = 1;
            if (this.f14946e.m919c(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        this.f14947i.invoke();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StyleSelectionBottomSheetKt$StyleSelectionBottomSheet$1$1$2$1$1.java =====
package com.wispr.p010ui.styles;

import androidx.compose.material3.C0291z;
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
@sz0(m19200c = "com.wispr.ui.styles.StyleSelectionBottomSheetKt$StyleSelectionBottomSheet$1$1$2$1$1", m19201f = "StyleSelectionBottomSheet.kt", m19202l = {122}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class StyleSelectionBottomSheetKt$StyleSelectionBottomSheet$1$1$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14948d;

    /* renamed from: e */
    public final /* synthetic */ C0291z f14949e;

    /* renamed from: i */
    public final /* synthetic */ Function0 f14950i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleSelectionBottomSheetKt$StyleSelectionBottomSheet$1$1$2$1$1(C0291z c0291z, Function0 function0, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14949e = c0291z;
        this.f14950i = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new StyleSelectionBottomSheetKt$StyleSelectionBottomSheet$1$1$2$1$1(this.f14949e, this.f14950i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StyleSelectionBottomSheetKt$StyleSelectionBottomSheet$1$1$2$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14948d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.f14948d = 1;
            if (this.f14949e.m919c(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        this.f14950i.invoke();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StyleSelectionBottomSheetKt.java =====
package com.wispr.p010ui.styles;

import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.material3.AbstractC0285t;
import androidx.compose.material3.C0291z;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0424p;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.data.styles.StyleCategory;
import com.wispr.data.styles.WritingStyle;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.design.components.HighlightRange;
import com.wispr.design.components.StyleCardKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import p000.AbstractC3839wo;
import p000.aq5;
import p000.av3;
import p000.b50;
import p000.c86;
import p000.cx5;
import p000.db0;
import p000.db7;
import p000.dx5;
import p000.e95;
import p000.ec4;
import p000.eg0;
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
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.qm6;
import p000.qn3;
import p000.rl0;
import p000.t05;
import p000.t40;
import p000.tf6;
import p000.tj1;
import p000.u26;
import p000.v10;
import p000.vj4;
import p000.vo0;
import p000.wk0;
import p000.x40;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a_\u0010\r\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/data/styles/StyleCategory;", "category", "Lcom/wispr/data/styles/WritingStyle;", "committedStyle", "draftSelection", "", "hasChanged", "Lkotlin/Function1;", "", "onDraftChanged", "Lkotlin/Function0;", "onSave", "onDismiss", "StyleSelectionBottomSheet", "(Lcom/wispr/data/styles/StyleCategory;Lcom/wispr/data/styles/WritingStyle;Lcom/wispr/data/styles/WritingStyle;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "StyleSelectionBottomSheetPreview", "(Lyo0;I)V", "Le95;", "selectedBorderShape", "Le95;", "Lav3;", "selectedBorderModifier", "Lav3;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class StyleSelectionBottomSheetKt {
    private static final av3 selectedBorderModifier;
    private static final e95 selectedBorderShape;

    static {
        DpSize dpSize = DpSize.INSTANCE;
        e95 m10457b = f95.m10457b(dpSize.m22715getSmallD9Ej5fM());
        selectedBorderShape = m10457b;
        selectedBorderModifier = t40.m19341j(xu3.f42743d, dpSize.m22717getXxSmallD9Ej5fM(), ColorKt.getBorderDark(), m10457b);
    }

    public static final void StyleSelectionBottomSheet(StyleCategory styleCategory, WritingStyle writingStyle, WritingStyle writingStyle2, boolean z, Function1<? super WritingStyle, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        int i3;
        styleCategory.getClass();
        writingStyle.getClass();
        writingStyle2.getClass();
        function1.getClass();
        function0.getClass();
        function02.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(250580974);
        if ((i & 6) == 0) {
            i2 = (gp0Var2.m11828d(styleCategory.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var2.m11828d(writingStyle2.ordinal()) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gp0Var2.m11834g(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gp0Var2.m11836h(function1) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= gp0Var2.m11836h(function0) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        if ((1572864 & i) == 0) {
            i2 |= gp0Var2.m11836h(function02) ? 1048576 : 524288;
        }
        if (gp0Var2.m11817V(i2 & 1, (599171 & i2) != 599170)) {
            C0291z m907f = AbstractC0285t.m907f(6, gp0Var2, 2);
            Object m11815Q = gp0Var2.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = tj1.m19495i(EmptyCoroutineContext.f27357d, gp0Var2);
                gp0Var2.m11851o0(m11815Q);
            }
            long neutral100 = ColorKt.getNeutral100();
            av3 m18211U = qa7.m18211U(db7.m9216c0(xu3.f42743d, AbstractC0424p.m1486a(), new qm6(25)), 0.0f, DimenKt.getBottomSheetTopPadding(), 0.0f, 0.0f, 13);
            dx5 dx5Var = new dx5();
            dx5Var.f16384d = (CoroutineScope) m11815Q;
            dx5Var.f16385e = m907f;
            dx5Var.f16386i = function02;
            dx5Var.f16387v = styleCategory;
            dx5Var.f16388w = z;
            dx5Var.f16381A = function0;
            dx5Var.f16382B = writingStyle2;
            dx5Var.f16383L = function1;
            VarHandle.storeStoreFence();
            gp0Var = gp0Var2;
            i3 = 4;
            AbstractC0285t.m902a(function02, m18211U, m907f, 0.0f, false, null, neutral100, 0L, 0L, null, null, null, i13.m12497E(-974869168, dx5Var, gp0Var2), gp0Var, (i2 >> 18) & 14, 7096);
        } else {
            gp0Var = gp0Var2;
            i3 = 4;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            eg0 eg0Var = new eg0(i3);
            eg0Var.f16972v = styleCategory;
            eg0Var.f16965A = writingStyle;
            eg0Var.f16966B = writingStyle2;
            eg0Var.f16970e = z;
            eg0Var.f16967L = function1;
            eg0Var.f16973w = function0;
            eg0Var.f16968M = function02;
            eg0Var.f16971i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = eg0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v8, types: [av3] */
    public static final Unit StyleSelectionBottomSheet$lambda$0(CoroutineScope coroutineScope, C0291z c0291z, Function0 function0, StyleCategory styleCategory, boolean z, Function0 function02, WritingStyle writingStyle, Function1 function1, rl0 rl0Var, yo0 yo0Var, int i) {
        DpSize dpSize;
        Object obj;
        xu3 xu3Var;
        gp0 gp0Var;
        av3 av3Var;
        av3 m621c;
        rl0Var.getClass();
        int i2 = (i & 6) == 0 ? i | (((gp0) yo0Var).m11832f(rl0Var) ? 4 : 2) : i;
        gp0 gp0Var2 = (gp0) yo0Var;
        if (gp0Var2.m11817V(i2 & 1, (i2 & 19) != 18)) {
            xu3 xu3Var2 = xu3.f42743d;
            av3 m628g = AbstractC0119b.m628g(AbstractC0119b.m626e(xu3Var2, 1.0f), DimenKt.getNavigationBarHeight());
            long j = wk0.f41513f;
            gf2 gf2Var = np3.f32564O;
            av3 m19341j = t40.m19341j(nx3.m17272q(m628g, j, gf2Var), DimenKt.getTranscriptLogCardPillBorderWidth(), ColorKt.getBorderLight(), gf2Var);
            DpSize dpSize2 = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(m19341j, dpSize2.m22714getMediumSmallD9Ej5fM(), 0.0f, 2);
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m18209S);
            vo0.f40536a.getClass();
            Function0 function03 = C0370d.f4407b;
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function03);
            } else {
                gp0Var2.m11857r0();
            }
            Function2 function2 = C0370d.f4412g;
            ha4.m12129z(gp0Var2, m20769d, function2);
            Function2 function22 = C0370d.f4411f;
            ha4.m12129z(gp0Var2, m11844l, function22);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var2, valueOf, function23);
            Function1 function12 = C0370d.f4416k;
            ha4.m12126w(gp0Var2, function12);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var2, m1010d, function24);
            String m20884w = xe4.m20884w(gp0Var2, C1966R.string.styles_cancel);
            c86 m2902a = c86.m2902a(TypeKt.getSheetActionTextStyle(), ColorKt.getNeutral800(), 0L, null, null, 0L, 0L, null, 16777214);
            v10 v10Var = g26.f18675B;
            b50 b50Var = b50.f7459a;
            av3 mo85a = b50Var.mo85a(xu3Var2, v10Var);
            boolean m11836h = gp0Var2.m11836h(coroutineScope) | gp0Var2.m11832f(c0291z) | gp0Var2.m11832f(function0);
            Object m11815Q = gp0Var2.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11836h || m11815Q == tf6Var) {
                dpSize = dpSize2;
                cx5 cx5Var = new cx5(0);
                cx5Var.f15468e = coroutineScope;
                cx5Var.f15469i = c0291z;
                cx5Var.f15470v = function0;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(cx5Var);
                obj = cx5Var;
            } else {
                dpSize = dpSize2;
                obj = m11815Q;
            }
            h76.m12055d(m20884w, qa7.m18208R(AbstractC0074e.m482d(mo85a, false, null, null, (Function0) obj, 15), dpSize.m22712getMediumD9Ej5fM(), dpSize.m22715getSmallD9Ej5fM()), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, m2902a, gp0Var2, 0, 0, 131068);
            h76.m12055d(xe4.m20883v(C1966R.string.styles_category_style, new Object[]{styleCategory.getTabLabel()}, gp0Var2), b50Var.mo85a(xu3Var2, g26.f18678L), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getScreenTitleStyle(), ColorKt.getNeutral800(), 0L, null, null, 0L, 0L, null, 16777214), gp0Var2, 0, 0, 131068);
            String m20884w2 = xe4.m20884w(gp0Var2, C1966R.string.styles_save);
            c86 m2902a2 = c86.m2902a(TypeKt.getSheetActionTextStyle(), z ? ColorKt.getNeutral800() : ColorKt.getNeutral200(), 0L, null, null, 0L, 0L, null, 16777214);
            av3 mo85a2 = b50Var.mo85a(xu3Var2, g26.f18679M);
            if (z) {
                gp0Var2.m11831e0(-2138957042);
                boolean m11836h2 = gp0Var2.m11836h(coroutineScope) | gp0Var2.m11832f(c0291z) | gp0Var2.m11832f(function02);
                Object m11815Q2 = gp0Var2.m11815Q();
                Object obj2 = m11815Q2;
                if (m11836h2 || m11815Q2 == tf6Var) {
                    cx5 cx5Var2 = new cx5(1);
                    cx5Var2.f15468e = coroutineScope;
                    cx5Var2.f15469i = c0291z;
                    cx5Var2.f15470v = function02;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(cx5Var2);
                    obj2 = cx5Var2;
                }
                gp0Var = gp0Var2;
                av3Var = AbstractC0074e.m482d(xu3Var2, false, null, null, (Function0) obj2, 15);
                xu3Var = xu3Var2;
                gp0Var.m11854q(false);
            } else {
                xu3Var = xu3Var2;
                gp0Var = gp0Var2;
                gp0Var.m11831e0(-2138674260);
                gp0Var.m11854q(false);
                av3Var = xu3Var;
            }
            gp0 gp0Var3 = gp0Var;
            h76.m12055d(m20884w2, qa7.m18208R(mo85a2.then(av3Var), dpSize.m22712getMediumD9Ej5fM(), dpSize.m22715getSmallD9Ej5fM()), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, m2902a2, gp0Var3, 0, 0, 131068);
            gp0 gp0Var4 = gp0Var3;
            gp0Var4.m11854q(true);
            m621c = ((ColumnScopeInstance) rl0Var).m621c(AbstractC0119b.m626e(xu3Var, 1.0f), 1.0f, true);
            av3 m19692R = u26.m19692R(db7.m9216c0(qa7.m18209S(m621c, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2), AbstractC0424p.m1486a(), new qm6(22)), u26.m19690P(gp0Var4), true, true);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.m20583g(dpSize.m22714getMediumSmallD9Ej5fM()), g26.f18686T, gp0Var4, 0);
            int hashCode2 = Long.hashCode(gp0Var4.f19555T);
            gj4 m11844l2 = gp0Var4.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var4, m19692R);
            gp0Var4.m11839i0();
            if (gp0Var4.f19554S) {
                gp0Var4.m11842k(function03);
            } else {
                gp0Var4.m11857r0();
            }
            ha4.m12129z(gp0Var4, m17638a, function2);
            ha4.m12129z(gp0Var4, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var4, function23, gp0Var4, function12);
            ha4.m12129z(gp0Var4, m1010d2, function24);
            nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            gp0Var4.m11831e0(2097127599);
            gp0 gp0Var5 = gp0Var4;
            for (WritingStyle writingStyle2 : styleCategory.getAvailableStyles()) {
                StylePreviewContent previewContentFor = StylePreviewDataKt.previewContentFor(writingStyle2, styleCategory, gp0Var5, 0, 0);
                boolean z2 = writingStyle2 == writingStyle;
                String title = previewContentFor.getTitle();
                String subtitle = previewContentFor.getSubtitle();
                String avatarLetter = previewContentFor.getAvatarLetter();
                String bodyText = previewContentFor.getBodyText();
                List<HighlightRange> highlights = previewContentFor.getHighlights();
                boolean m11832f = gp0Var5.m11832f(function1) | gp0Var5.m11828d(writingStyle2.ordinal());
                Object m11815Q3 = gp0Var5.m11815Q();
                Object obj3 = m11815Q3;
                if (m11832f || m11815Q3 == tf6Var) {
                    vj4 vj4Var = new vj4(1);
                    vj4Var.f40451e = function1;
                    vj4Var.f40452i = writingStyle2;
                    VarHandle.storeStoreFence();
                    gp0Var5.m11851o0(vj4Var);
                    obj3 = vj4Var;
                }
                gp0 gp0Var6 = gp0Var5;
                StyleCardKt.StyleCard(title, subtitle, avatarLetter, bodyText, z2, highlights, false, true, (Function0) obj3, z2 ? selectedBorderModifier : xu3Var, gp0Var6, 12582912, 64);
                gp0Var5 = gp0Var6;
            }
            gp0Var5.m11854q(false);
            nf4.m16947b(gp0Var5, AbstractC0119b.m628g(xu3Var, DpSize.INSTANCE.m22712getMediumD9Ej5fM()));
            gp0Var5.m11854q(true);
        } else {
            gp0Var2.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StyleSelectionBottomSheet$lambda$0$0$0$0(CoroutineScope coroutineScope, C0291z c0291z, Function0 function0) {
        BuildersKt.m15240d(coroutineScope, null, null, new StyleSelectionBottomSheetKt$StyleSelectionBottomSheet$1$1$1$1$1(c0291z, function0, null), 3);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StyleSelectionBottomSheet$lambda$0$0$1$0(CoroutineScope coroutineScope, C0291z c0291z, Function0 function0) {
        BuildersKt.m15240d(coroutineScope, null, null, new StyleSelectionBottomSheetKt$StyleSelectionBottomSheet$1$1$2$1$1(c0291z, function0, null), 3);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StyleSelectionBottomSheet$lambda$0$1$0$0$0(Function1 function1, WritingStyle writingStyle) {
        function1.invoke(writingStyle);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StyleSelectionBottomSheet$lambda$1(StyleCategory styleCategory, WritingStyle writingStyle, WritingStyle writingStyle2, boolean z, Function1 function1, Function0 function0, Function0 function02, int i, yo0 yo0Var, int i2) {
        StyleSelectionBottomSheet(styleCategory, writingStyle, writingStyle2, z, function1, function0, function02, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void StyleSelectionBottomSheetPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(875403990);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ThemeKt.FlowAppTheme(false, false, ComposableSingletons$StyleSelectionBottomSheetKt.INSTANCE.getLambda$2005107057$ui(), gp0Var, 432, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(13);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StyleSelectionBottomSheetPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        StyleSelectionBottomSheetPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesLoadingStateKt.java =====
package com.wispr.p010ui.styles;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.components.ShimmerPlaceholderKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.AbstractC3839wo;
import p000.C3223k5;
import p000.av3;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.nf4;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.t05;
import p000.vo0;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14736d2 = {"Lav3;", "modifier", "", "StylesLoadingState", "(Lav3;Lyo0;II)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class StylesLoadingStateKt {
    public static final void StylesLoadingState(av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-782603849);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(av3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 3) != 2)) {
            xu3 xu3Var = xu3.f42743d;
            if (i4 != 0) {
                av3Var = xu3Var;
            }
            av3 m18209S = qa7.m18209S(AbstractC0119b.m626e(av3Var, 1.0f), DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2);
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
            gp0Var.m11831e0(726950891);
            for (int i5 = 0; i5 < 3; i5++) {
                ShimmerPlaceholderKt.ShimmerPlaceholder(AbstractC0119b.m628g(AbstractC0119b.m626e(xu3Var, 1.0f), DimenKt.getStyleCardPlaceholderHeight()), null, false, gp0Var, 0, 6);
                if (i5 < 2) {
                    gp0Var.m11831e0(1798746223);
                    nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, DpSize.INSTANCE.m22714getMediumSmallD9Ej5fM()));
                    gp0Var.m11854q(false);
                } else {
                    gp0Var.m11831e0(1798828869);
                    gp0Var.m11854q(false);
                }
            }
            gp0Var.m11854q(false);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3223k5 c3223k5 = new C3223k5(5);
            c3223k5.f26662e = av3Var;
            c3223k5.f26663i = i;
            c3223k5.f26664v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3223k5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StylesLoadingState$lambda$1(av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        StylesLoadingState(av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesScreenKt$StylesContent$1$1.java =====
package com.wispr.p010ui.styles;

import androidx.compose.foundation.pager.AbstractC0142e;
import androidx.compose.runtime.AbstractC0302h;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.AbstractFlow;
import kotlinx.coroutines.flow.Flow;
import p000.C3821w6;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.v93;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.styles.StylesScreenKt$StylesContent$1$1", m19201f = "StylesScreen.kt", m19202l = {156}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class StylesScreenKt$StylesContent$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14951d;

    /* renamed from: e */
    public final /* synthetic */ AbstractC0142e f14952e;

    /* renamed from: i */
    public final /* synthetic */ Function1 f14953i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesScreenKt$StylesContent$1$1(AbstractC0142e abstractC0142e, Function1 function1, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14952e = abstractC0142e;
        this.f14953i = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new StylesScreenKt$StylesContent$1$1(this.f14952e, this.f14953i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StylesScreenKt$StylesContent$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14951d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            v93 v93Var = new v93(2);
            v93Var.f40201e = this.f14952e;
            VarHandle.storeStoreFence();
            Flow m990l = AbstractC0302h.m990l(v93Var);
            C3821w6 c3821w6 = new C3821w6(14);
            c3821w6.f41010e = this.f14953i;
            VarHandle.storeStoreFence();
            this.f14951d = 1;
            if (((AbstractFlow) m990l).collect(c3821w6, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/styles/StylesScreenKt$StylesContent$2$1.java =====
package com.wispr.p010ui.styles;

import androidx.compose.foundation.pager.AbstractC0142e;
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
import p000.tg4;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.styles.StylesScreenKt$StylesContent$2$1", m19201f = "StylesScreen.kt", m19202l = {164}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class StylesScreenKt$StylesContent$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14954d;

    /* renamed from: e */
    public final /* synthetic */ AbstractC0142e f14955e;

    /* renamed from: i */
    public final /* synthetic */ int f14956i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesScreenKt$StylesContent$2$1(AbstractC0142e abstractC0142e, int i, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14955e = abstractC0142e;
        this.f14956i = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new StylesScreenKt$StylesContent$2$1(this.f14955e, this.f14956i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StylesScreenKt$StylesContent$2$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14954d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            AbstractC0142e abstractC0142e = this.f14955e;
            int m19465k = ((tg4) abstractC0142e.f2290d.f30163i).m19465k();
            int i2 = this.f14956i;
            if (m19465k != i2) {
                this.f14954d = 1;
                if (AbstractC0142e.m688g(abstractC0142e, i2, null, this, 6) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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

// ===== FILE: com/wispr/p010ui/styles/StylesScreenKt$StylesScreen$2$1.java =====
package com.wispr.p010ui.styles;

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
@sz0(m19200c = "com.wispr.ui.styles.StylesScreenKt$StylesScreen$2$1", m19201f = "StylesScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class StylesScreenKt$StylesScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ StylesViewModel f14957d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesScreenKt$StylesScreen$2$1(StylesViewModel stylesViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14957d = stylesViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new StylesScreenKt$StylesScreen$2$1(this.f14957d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StylesScreenKt$StylesScreen$2$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14957d.syncStyles();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesScreenKt$StylesScreen$3$1.java =====
package com.wispr.p010ui.styles;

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
import p000.fx5;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.styles.StylesScreenKt$StylesScreen$3$1", m19201f = "StylesScreen.kt", m19202l = {72}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class StylesScreenKt$StylesScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14958d;

    /* renamed from: e */
    public final /* synthetic */ StylesViewModel f14959e;

    /* renamed from: i */
    public final /* synthetic */ Context f14960i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesScreenKt$StylesScreen$3$1(StylesViewModel stylesViewModel, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14959e = stylesViewModel;
        this.f14960i = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new StylesScreenKt$StylesScreen$3$1(this.f14959e, this.f14960i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((StylesScreenKt$StylesScreen$3$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14958d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<PersonalizationNavAction> navEvents = this.f14959e.getNavEvents();
            fx5 fx5Var = new fx5();
            fx5Var.f18568d = this.f14960i;
            VarHandle.storeStoreFence();
            this.f14958d = 1;
            if (navEvents.collect(fx5Var, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/styles/StylesScreenKt$StylesScreen$4$1$1$1.java =====
package com.wispr.p010ui.styles;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class StylesScreenKt$StylesScreen$4$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((StylesViewModel) this.receiver).retry();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesScreenKt$StylesScreen$4$1$2$1.java =====
package com.wispr.p010ui.styles;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class StylesScreenKt$StylesScreen$4$1$2$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((StylesViewModel) this.receiver).selectTab(((Number) obj).intValue());
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesScreenKt$StylesScreen$5$1.java =====
package com.wispr.p010ui.styles;

import com.wispr.data.styles.WritingStyle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class StylesScreenKt$StylesScreen$5$1 extends FunctionReferenceImpl implements Function1<WritingStyle, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WritingStyle writingStyle = (WritingStyle) obj;
        writingStyle.getClass();
        ((StylesViewModel) this.receiver).selectBottomSheetDraft(writingStyle);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesScreenKt$StylesScreen$7$1.java =====
package com.wispr.p010ui.styles;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class StylesScreenKt$StylesScreen$7$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((StylesViewModel) this.receiver).dismissStyleSelection();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesScreenKt.java =====
package com.wispr.p010ui.styles;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.material3.AbstractC0242b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.lifecycle.compose.AbstractC0498a;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.data.styles.StyleCategory;
import com.wispr.data.styles.WritingStyle;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.styles.StylesScreenState;
import com.wispr.p010ui.view.MakeFlowSoundLikeYouCardKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C2268e6;
import p000.C2428h3;
import p000.C3223k5;
import p000.C3225k7;
import p000.C3387l7;
import p000.C3667s6;
import p000.a36;
import p000.ae5;
import p000.aq5;
import p000.av3;
import p000.b50;
import p000.ce4;
import p000.db0;
import p000.ec4;
import p000.ex5;
import p000.f35;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.ib2;
import p000.je4;
import p000.ls2;
import p000.mp6;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.ok0;
import p000.ol0;
import p000.qa7;
import p000.qc4;
import p000.qi5;
import p000.ql0;
import p000.qn3;
import p000.ra0;
import p000.se4;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.u26;
import p000.uh3;
import p000.uj5;
import p000.uy3;
import p000.vc2;
import p000.vo0;
import p000.vw0;
import p000.vz2;
import p000.x40;
import p000.xe4;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.z31;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a3\u0010\u0007\u001a\u00020\u00012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aq\u0010\u0016\u001a\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a%\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010\u001d\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u000f\u0010\u001f\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u001f\u0010 ¨\u0006(²\u0006\f\u0010\"\u001a\u00020!8\nX\u008a\u0084\u0002²\u0006\u0018\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f0\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\f\u0010$\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\u000e\u0010%\u001a\u0004\u0018\u00010\u000f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010&\u001a\u0004\u0018\u00010\u000f8\nX\u008a\u0084\u0002²\u0006\f\u0010'\u001a\u00020\u00148\nX\u008a\u0084\u0002"}, m14736d2 = {"Lkotlin/Function0;", "", "onStylePersonalizationClicked", "Lav3;", "modifier", "Lcom/wispr/ui/styles/StylesViewModel;", "viewModel", "StylesScreen", "(Lkotlin/jvm/functions/Function0;Lav3;Lcom/wispr/ui/styles/StylesViewModel;Lyo0;II)V", "", "Lcom/wispr/data/styles/StyleCategory;", "categories", "", "selectedTabIndex", "", "Lcom/wispr/data/styles/WritingStyle;", "stylesByCategory", "Lkotlin/Function1;", "onTabSelected", "onStyleCardClicked", "", "showPersonalizationCard", "StylesContent", "(Ljava/util/List;ILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLyo0;I)V", "", "message", "onRetry", "StylesErrorState", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "StylesEnglishOnlyBanner", "(Lav3;Lyo0;II)V", "StylesErrorStatePreview", "(Lyo0;I)V", "Lcom/wispr/ui/styles/StylesScreenState;", "screenState", "showBottomSheet", "isPersonalizationCompleted", "draftSelection", "committedStyle", "hasChanges", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class StylesScreenKt {
    private static final void StylesContent(List<? extends StyleCategory> list, int i, Map<StyleCategory, ? extends WritingStyle> map, Function1<? super Integer, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, boolean z, yo0 yo0Var, int i2) {
        int i3;
        Function1<? super Integer, Unit> function12 = function1;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1049104457);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? gp0Var.m11832f(list) : gp0Var.m11836h(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= gp0Var.m11828d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? gp0Var.m11832f(map) : gp0Var.m11836h(map) ? y13.f42929j : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= gp0Var.m11836h(function12) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= gp0Var.m11836h(function0) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= gp0Var.m11836h(function02) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        if ((1572864 & i2) == 0) {
            i3 |= gp0Var.m11834g(z) ? 1048576 : 524288;
        }
        int i4 = i3;
        boolean z2 = false;
        if (gp0Var.m11817V(i4 & 1, (599187 & i4) != 599186)) {
            int i5 = i4 & 14;
            boolean z3 = i5 == 4 || ((i4 & 8) != 0 && gp0Var.m11836h(list));
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (z3 || m11815Q == tf6Var) {
                C3225k7 c3225k7 = new C3225k7(9);
                c3225k7.f26741e = list;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3225k7);
                obj = c3225k7;
            }
            z31 m19021b = se4.m19021b(i, (Function0) obj, gp0Var, (i4 >> 3) & 14, 2);
            int i6 = i4 & 7168;
            boolean m11832f = gp0Var.m11832f(m19021b) | (i6 == 2048);
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11832f || m11815Q2 == tf6Var) {
                m11815Q2 = new StylesScreenKt$StylesContent$1$1(m19021b, function12, null);
                gp0Var.m11851o0(m11815Q2);
            }
            tj1.m19490d(gp0Var, m19021b, (Function2) m11815Q2);
            Integer valueOf = Integer.valueOf(i);
            boolean m11832f2 = ((i4 & 112) == 32) | gp0Var.m11832f(m19021b);
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11832f2 || m11815Q3 == tf6Var) {
                m11815Q3 = new StylesScreenKt$StylesContent$2$1(m19021b, i, null);
                gp0Var.m11851o0(m11815Q3);
            }
            tj1.m19490d(gp0Var, valueOf, (Function2) m11815Q3);
            DpSize dpSize = DpSize.INSTANCE;
            xu3 xu3Var = xu3.f42743d;
            xp5.m20989u(dpSize, xu3Var, gp0Var);
            boolean z4 = i5 == 4 || ((i4 & 8) != 0 && gp0Var.m11832f(list));
            Object m11815Q4 = gp0Var.m11815Q();
            Object obj2 = m11815Q4;
            if (z4 || m11815Q4 == tf6Var) {
                ArrayList arrayList = new ArrayList(ok0.m17613p(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((StyleCategory) it.next()).getTabLabel());
                }
                gp0Var.m11851o0(arrayList);
                obj2 = arrayList;
            }
            function12 = function1;
            SegmentedPickerKt.SegmentedPicker(qa7.m18209S(xu3Var, DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2), (List) obj2, i, function12, gp0Var, ((i4 << 3) & 896) | i6, 0);
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            if (i5 == 4 || ((i4 & 8) != 0 && gp0Var.m11836h(list))) {
                z2 = true;
            }
            Object m11815Q5 = gp0Var.m11815Q();
            Object obj3 = m11815Q5;
            if (z2 || m11815Q5 == tf6Var) {
                C3387l7 c3387l7 = new C3387l7(4);
                c3387l7.f29909e = list;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3387l7);
                obj3 = c3387l7;
            }
            Function1 function13 = (Function1) obj3;
            ex5 ex5Var = new ex5();
            ex5Var.f17453d = list;
            ex5Var.f17454e = map;
            ex5Var.f17455i = z;
            ex5Var.f17456v = function02;
            ex5Var.f17457w = function0;
            VarHandle.storeStoreFence();
            ce4.m3038a(m19021b, m626e, null, null, 0, 0.0f, null, null, false, function13, null, null, null, i13.m12497E(2141343958, ex5Var, gp0Var), gp0Var, 48, 24576, 15356);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2428h3 c2428h3 = new C2428h3(5);
            c2428h3.f20094L = list;
            c2428h3.f20092A = i;
            c2428h3.f20098i = map;
            c2428h3.f20095M = function12;
            c2428h3.f20097e = function0;
            c2428h3.f20100w = function02;
            c2428h3.f20099v = z;
            c2428h3.f20093B = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2428h3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object StylesContent$lambda$4$0(List list, int i) {
        return ((StyleCategory) list.get(i)).name();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StylesContent$lambda$5(List list, Map map, boolean z, Function0 function0, Function0 function02, je4 je4Var, int i, yo0 yo0Var, int i2) {
        int i3;
        je4Var.getClass();
        if ((i2 & 48) == 0) {
            i3 = i2 | (((gp0) yo0Var).m11828d(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i3 & 1, (i3 & 145) != 144)) {
            StyleCategory styleCategory = (StyleCategory) list.get(i);
            WritingStyle writingStyle = (WritingStyle) map.get(styleCategory);
            if (writingStyle == null) {
                writingStyle = styleCategory.getDefaultStyle();
            }
            WritingStyle writingStyle2 = writingStyle;
            av3 m19692R = u26.m19692R(AbstractC0119b.f2069c, u26.m19690P(gp0Var), true, true);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m19692R);
            vo0.f40536a.getClass();
            Function0 function03 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function03);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            DpSize dpSize = DpSize.INSTANCE;
            xu3 xu3Var = xu3.f42743d;
            xp5.m20989u(dpSize, xu3Var, gp0Var);
            AppsIndicatorKt.AppsIndicator(styleCategory, null, gp0Var, 0, 2);
            xp5.m20989u(dpSize, xu3Var, gp0Var);
            if (z) {
                gp0Var.m11831e0(1578423119);
                MakeFlowSoundLikeYouCardKt.MakeFlowSoundLikeYouCard(qa7.m18209S(xu3Var, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2), function0, gp0Var, 0, 0);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22710getLargeD9Ej5fM()));
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(1578687394);
                gp0Var.m11854q(false);
            }
            StylePreviewCardKt.StylePreviewCard(styleCategory, writingStyle2, function02, null, gp0Var, 0, 8);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StylesContent$lambda$6(List list, int i, Map map, Function1 function1, Function0 function0, Function0 function02, boolean z, int i2, yo0 yo0Var, int i3) {
        StylesContent(list, i, map, function1, function0, function02, z, yo0Var, ec4.m9957S(i2 | 1));
        return Unit.f27308a;
    }

    private static final void StylesEnglishOnlyBanner(av3 av3Var, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        gp0 gp0Var;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-507518195);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var2.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if (gp0Var2.m11817V(i3 & 1, (i3 & 3) != 2)) {
            av3 av3Var3 = i4 != 0 ? xu3.f42743d : av3Var2;
            gp0Var = gp0Var2;
            h76.m12055d(xe4.m20884w(gp0Var2, C1966R.string.styles_english_only), qa7.m18207Q(nx3.m17272q(AbstractC0119b.m626e(av3Var3, 1.0f), ColorKt.getNeutral100(), np3.f32564O), DpSize.INSTANCE.m22715getSmallD9Ej5fM()), ColorKt.getNeutral500(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getSmallTextStyle(), gp0Var, 0, 0, 130040);
            av3Var2 = av3Var3;
        } else {
            gp0Var = gp0Var2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3223k5 c3223k5 = new C3223k5(6);
            c3223k5.f26662e = av3Var2;
            c3223k5.f26663i = i;
            c3223k5.f26664v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3223k5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StylesEnglishOnlyBanner$lambda$0(av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        StylesEnglishOnlyBanner(av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StylesErrorState(String str, Function0<Unit> function0, yo0 yo0Var, int i) {
        int i2;
        String str2;
        Function0<Unit> function02;
        int i3;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(235928370);
        if ((i & 6) == 0) {
            i2 = i | (gp0Var.m11832f(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        int i4 = i2;
        if (gp0Var.m11817V(i4 & 1, (i4 & 19) != 18)) {
            FillElement fillElement = AbstractC0119b.f2069c;
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18207Q = qa7.m18207Q(fillElement, dpSize.m22706getExtraLargeD9Ej5fM());
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41613e, g26.f18687U, gp0Var, 54);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18207Q);
            vo0.f40536a.getClass();
            Function0 function03 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function03);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            h76.m12055d(str, null, ColorKt.getNeutral500(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var, i4 & 14, 0, 130042);
            str2 = str;
            gp0Var = gp0Var;
            xp5.m20989u(dpSize, xu3.f42743d, gp0Var);
            i3 = 3;
            function02 = function0;
            AbstractC0242b.m855i(function02, null, false, null, null, null, ComposableSingletons$StylesScreenKt.INSTANCE.m22887getLambda$1933981787$ui(), gp0Var, ((i4 >> 3) & 14) | WordLimitSheetLaunch.FLAGS, 510);
            gp0Var.m11854q(true);
        } else {
            str2 = str;
            function02 = function0;
            i3 = 3;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3667s6 c3667s6 = new C3667s6(i3);
            c3667s6.f37219e = str2;
            c3667s6.f37220i = function02;
            c3667s6.f37221v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3667s6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StylesErrorState$lambda$1(String str, Function0 function0, int i, yo0 yo0Var, int i2) {
        StylesErrorState(str, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void StylesErrorStatePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-31781153);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ThemeKt.FlowAppTheme(false, false, ComposableSingletons$StylesScreenKt.INSTANCE.getLambda$149150650$ui(), gp0Var, 432, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(14);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StylesErrorStatePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        StylesErrorStatePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x028c, code lost:
    
        if (r2 == r1) goto L131;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void StylesScreen(Function0<Unit> function0, av3 av3Var, StylesViewModel stylesViewModel, yo0 yo0Var, int i, int i2) {
        Function0<Unit> function02;
        int i3;
        av3 av3Var2;
        int i4;
        gp0 gp0Var;
        t05 m11860u;
        Function0<Unit> function03;
        xu3 xu3Var;
        gp0 gp0Var2;
        StylesViewModel stylesViewModel2;
        int i5;
        av3 av3Var3;
        gp0 gp0Var3;
        boolean z;
        tf6 tf6Var;
        StylesViewModel stylesViewModel3;
        boolean z2;
        int i6;
        int i7;
        xu3 xu3Var2;
        List<StyleCategory> list;
        int i8;
        gp0 gp0Var4;
        StylesViewModel stylesViewModel4;
        int i9;
        StylesViewModel stylesViewModel5 = stylesViewModel;
        gp0 gp0Var5 = (gp0) yo0Var;
        gp0Var5.m11835g0(-1734114381);
        int i10 = i2 & 1;
        if (i10 != 0) {
            i3 = i | 6;
            function02 = function0;
        } else if ((i & 6) == 0) {
            function02 = function0;
            i3 = (gp0Var5.m11836h(function02) ? 4 : 2) | i;
        } else {
            function02 = function0;
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var5.m11832f(av3Var2) ? 32 : 16;
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    if ((i & 512) == 0 ? gp0Var5.m11832f(stylesViewModel5) : gp0Var5.m11836h(stylesViewModel5)) {
                        i9 = 256;
                        i3 |= i9;
                    }
                }
                i9 = 128;
                i3 |= i9;
            }
            i4 = i3;
            if (!gp0Var5.m11817V(i4 & 1, (i4 & 147) == 146)) {
                gp0Var5.m11823a0();
                int i12 = i & 1;
                int i13 = 13;
                xu3 xu3Var3 = xu3.f42743d;
                tf6 tf6Var2 = xo0.f42596a;
                if (i12 == 0 || gp0Var5.m11801C()) {
                    if (i10 != 0) {
                        Object m11815Q = gp0Var5.m11815Q();
                        if (m11815Q == tf6Var2) {
                            m11815Q = new uj5(i13);
                            gp0Var5.m11851o0(m11815Q);
                        }
                        function03 = (Function0) m11815Q;
                    } else {
                        function03 = function02;
                    }
                    av3 av3Var4 = i11 != 0 ? xu3Var3 : av3Var2;
                    if ((i2 & 4) != 0) {
                        mp6 m19815a = uh3.m19815a(gp0Var5);
                        if (m19815a == null) {
                            ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                            return;
                        }
                        vc2 m16230n = ls2.m16230n(m19815a, gp0Var5);
                        xu3Var = xu3Var3;
                        gp0 gp0Var6 = gp0Var5;
                        stylesViewModel5 = (StylesViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(StylesViewModel.class), m19815a, null, m16230n, m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var6);
                        i4 &= -897;
                        gp0Var2 = gp0Var6;
                    } else {
                        xu3Var = xu3Var3;
                        gp0Var2 = gp0Var5;
                    }
                    stylesViewModel2 = stylesViewModel5;
                    i5 = i4;
                    av3Var3 = av3Var4;
                    gp0Var3 = gp0Var2;
                } else {
                    gp0Var5.m11820Y();
                    if ((i2 & 4) != 0) {
                        i4 &= -897;
                    }
                    xu3Var = xu3Var3;
                    gp0Var3 = gp0Var5;
                    stylesViewModel2 = stylesViewModel5;
                    function03 = function02;
                    av3Var3 = av3Var2;
                    i5 = i4;
                }
                gp0Var3.m11856r();
                uy3 m1665b = AbstractC0498a.m1665b(stylesViewModel2.getScreenState(), gp0Var3, 0);
                uy3 m1665b2 = AbstractC0498a.m1665b(stylesViewModel2.getStylesByCategory(), gp0Var3, 0);
                uy3 m1665b3 = AbstractC0498a.m1665b(stylesViewModel2.getSelectedTabIndex(), gp0Var3, 0);
                uy3 m1665b4 = AbstractC0498a.m1665b(stylesViewModel2.getShowBottomSheet(), gp0Var3, 0);
                uy3 m1665b5 = AbstractC0498a.m1665b(stylesViewModel2.isPersonalizationCompleted(), gp0Var3, 0);
                List<StyleCategory> categories = stylesViewModel2.getCategories();
                Unit unit = Unit.f27308a;
                int i14 = (i5 & 896) ^ 384;
                boolean z3 = (i14 > 256 && gp0Var3.m11836h(stylesViewModel2)) || (i5 & 384) == 256;
                Object m11815Q2 = gp0Var3.m11815Q();
                if (z3 || m11815Q2 == tf6Var2) {
                    m11815Q2 = new StylesScreenKt$StylesScreen$2$1(stylesViewModel2, null);
                    gp0Var3.m11851o0(m11815Q2);
                }
                tj1.m19490d(gp0Var3, unit, (Function2) m11815Q2);
                Context context = (Context) gp0Var3.m11840j(AbstractC0415g.f4837b);
                boolean m11836h = ((i14 > 256 && gp0Var3.m11836h(stylesViewModel2)) || (i5 & 384) == 256) | gp0Var3.m11836h(context);
                Object m11815Q3 = gp0Var3.m11815Q();
                if (m11836h || m11815Q3 == tf6Var2) {
                    m11815Q3 = new StylesScreenKt$StylesScreen$3$1(stylesViewModel2, context, null);
                    gp0Var3.m11851o0(m11815Q3);
                }
                tj1.m19490d(gp0Var3, stylesViewModel2, (Function2) m11815Q3);
                Object m11815Q4 = gp0Var3.m11815Q();
                Object obj = m11815Q4;
                if (m11815Q4 == tf6Var2) {
                    ae5 ae5Var = new ae5(13);
                    ae5Var.f438e = stylesViewModel2;
                    VarHandle.storeStoreFence();
                    gp0Var3.m11851o0(ae5Var);
                    obj = ae5Var;
                }
                Function0 function04 = (Function0) obj;
                FillElement fillElement = AbstractC0119b.f2069c;
                av3 then = av3Var3.then(fillElement);
                av3 av3Var5 = av3Var3;
                qn3 m20769d = x40.m20769d(g26.f18716v, false);
                int hashCode = Long.hashCode(gp0Var3.f19555T);
                gj4 m11844l = gp0Var3.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var3, then);
                vo0.f40536a.getClass();
                Function0 function05 = C0370d.f4407b;
                gp0Var3.m11839i0();
                if (gp0Var3.f19554S) {
                    gp0Var3.m11842k(function05);
                } else {
                    gp0Var3.m11857r0();
                }
                Function2 function2 = C0370d.f4412g;
                ha4.m12129z(gp0Var3, m20769d, function2);
                Function2 function22 = C0370d.f4411f;
                ha4.m12129z(gp0Var3, m11844l, function22);
                Integer valueOf = Integer.valueOf(hashCode);
                Function2 function23 = C0370d.f4415j;
                ha4.m12122s(gp0Var3, valueOf, function23);
                Function1 function1 = C0370d.f4416k;
                ha4.m12126w(gp0Var3, function1);
                Function2 function24 = C0370d.f4409d;
                ha4.m12129z(gp0Var3, m1010d, function24);
                ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var3, 0);
                int hashCode2 = Long.hashCode(gp0Var3.f19555T);
                gj4 m11844l2 = gp0Var3.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var3, fillElement);
                gp0Var3.m11839i0();
                if (gp0Var3.f19554S) {
                    gp0Var3.m11842k(function05);
                } else {
                    gp0Var3.m11857r0();
                }
                ha4.m12129z(gp0Var3, m17638a, function2);
                ha4.m12129z(gp0Var3, m11844l2, function22);
                db0.m9173w(hashCode2, gp0Var3, function23, gp0Var3, function1);
                ha4.m12129z(gp0Var3, m1010d2, function24);
                StylesScreenState StylesScreen$lambda$1 = StylesScreen$lambda$1(m1665b);
                Objects.checkIndex(0, 4);
                if (StylesScreen$lambda$1 != null) {
                    if (StylesScreen$lambda$1 instanceof StylesScreenState.Loading) {
                        gp0Var3.m11831e0(867560785);
                        xp5.m20989u(DpSize.INSTANCE, xu3Var, gp0Var3);
                        StylesLoadingStateKt.StylesLoadingState(null, gp0Var3, 0, 1);
                        gp0Var3.m11854q(false);
                        i8 = 0;
                        stylesViewModel3 = stylesViewModel2;
                        i6 = i5;
                        i7 = i14;
                        xu3Var2 = xu3Var;
                        tf6Var = tf6Var2;
                    } else if (StylesScreen$lambda$1 instanceof StylesScreenState.Error) {
                        gp0Var3.m11831e0(867739624);
                        String m20884w = xe4.m20884w(gp0Var3, C1966R.string.styles_error);
                        boolean z4 = (i14 > 256 && gp0Var3.m11836h(stylesViewModel2)) || (i5 & 384) == 256;
                        Object m11815Q5 = gp0Var3.m11815Q();
                        if (z4) {
                            tf6Var = tf6Var2;
                        } else {
                            tf6Var = tf6Var2;
                        }
                        m11815Q5 = new StylesScreenKt$StylesScreen$4$1$1$1(0, stylesViewModel2, StylesViewModel.class, "retry", "retry()V", 0);
                        gp0Var3.m11851o0(m11815Q5);
                        i8 = 0;
                        StylesErrorState(m20884w, (Function0) ((vz2) m11815Q5), gp0Var3, 0);
                        gp0Var3.m11854q(false);
                        stylesViewModel3 = stylesViewModel2;
                        i6 = i5;
                        i7 = i14;
                        xu3Var2 = xu3Var;
                    } else {
                        tf6Var = tf6Var2;
                        if (StylesScreen$lambda$1 instanceof StylesScreenState.Content) {
                            gp0Var3.m11831e0(868001016);
                            int StylesScreen$lambda$3 = StylesScreen$lambda$3(m1665b3);
                            Map<StyleCategory, WritingStyle> StylesScreen$lambda$2 = StylesScreen$lambda$2(m1665b2);
                            boolean z5 = (i14 > 256 && gp0Var3.m11836h(stylesViewModel2)) || (i5 & 384) == 256;
                            Object m11815Q6 = gp0Var3.m11815Q();
                            if (z5 || m11815Q6 == tf6Var) {
                                StylesViewModel stylesViewModel6 = stylesViewModel2;
                                m11815Q6 = new StylesScreenKt$StylesScreen$4$1$2$1(1, stylesViewModel6, StylesViewModel.class, "selectTab", "selectTab(I)V", 0);
                                stylesViewModel3 = stylesViewModel6;
                                gp0Var3.m11851o0(m11815Q6);
                            } else {
                                stylesViewModel3 = stylesViewModel2;
                            }
                            z2 = true;
                            i6 = i5;
                            i7 = i14;
                            xu3Var2 = xu3Var;
                            gp0 gp0Var7 = gp0Var3;
                            list = categories;
                            StylesContent(list, StylesScreen$lambda$3, StylesScreen$lambda$2, (Function1) ((vz2) m11815Q6), function04, function03, !StylesScreen$lambda$5(m1665b5), gp0Var7, ((i5 << 15) & 458752) | 24576);
                            i8 = 0;
                            gp0Var7.m11854q(false);
                            gp0Var4 = gp0Var7;
                            gp0Var4.m11854q(z2);
                            StylesEnglishOnlyBanner(b50.f7459a.mo85a(xu3Var2, g26.f18681O), gp0Var4, i8, i8);
                            gp0Var4.m11854q(z2);
                            uy3 m1665b6 = AbstractC0498a.m1665b(stylesViewModel3.getBottomSheetDraftSelection(), gp0Var4, i8);
                            uy3 m1665b7 = AbstractC0498a.m1665b(stylesViewModel3.getBottomSheetCommittedStyle(), gp0Var4, i8);
                            uy3 m1665b8 = AbstractC0498a.m1665b(stylesViewModel3.getBottomSheetHasChanges(), gp0Var4, i8);
                            StyleCategory styleCategory = (StyleCategory) CollectionsKt.m14759P(StylesScreen$lambda$3(m1665b3), list);
                            if (StylesScreen$lambda$4(m1665b4) || !(StylesScreen$lambda$1(m1665b) instanceof StylesScreenState.Content) || styleCategory == null || StylesScreen$lambda$11(m1665b7) == null) {
                                stylesViewModel4 = stylesViewModel3;
                                gp0Var4.m11831e0(-1130869489);
                                gp0Var4.m11854q(false);
                            } else {
                                gp0Var4.m11831e0(-1131301939);
                                WritingStyle StylesScreen$lambda$11 = StylesScreen$lambda$11(m1665b7);
                                StylesScreen$lambda$11.getClass();
                                WritingStyle StylesScreen$lambda$10 = StylesScreen$lambda$10(m1665b6);
                                if (StylesScreen$lambda$10 == null) {
                                    StylesScreen$lambda$10 = StylesScreen$lambda$11(m1665b7);
                                    StylesScreen$lambda$10.getClass();
                                }
                                boolean StylesScreen$lambda$12 = StylesScreen$lambda$12(m1665b8);
                                boolean z6 = ((i7 <= 256 || !gp0Var4.m11836h(stylesViewModel3)) && (i6 & 384) != 256) ? false : z2;
                                Object m11815Q7 = gp0Var4.m11815Q();
                                if (z6 || m11815Q7 == tf6Var) {
                                    m11815Q7 = new StylesScreenKt$StylesScreen$5$1(1, stylesViewModel3, StylesViewModel.class, "selectBottomSheetDraft", "selectBottomSheetDraft(Lcom/wispr/data/styles/WritingStyle;)V", 0);
                                    gp0Var4.m11851o0(m11815Q7);
                                }
                                Function1 function12 = (Function1) ((vz2) m11815Q7);
                                boolean m11828d = (((i7 <= 256 || !gp0Var4.m11836h(stylesViewModel3)) && (i6 & 384) != 256) ? false : z2) | gp0Var4.m11828d(styleCategory.ordinal());
                                Object m11815Q8 = gp0Var4.m11815Q();
                                Object obj2 = m11815Q8;
                                if (m11828d || m11815Q8 == tf6Var) {
                                    qi5 qi5Var = new qi5(5);
                                    qi5Var.f35608e = stylesViewModel3;
                                    qi5Var.f35609i = styleCategory;
                                    VarHandle.storeStoreFence();
                                    gp0Var4.m11851o0(qi5Var);
                                    obj2 = qi5Var;
                                }
                                Function0 function06 = (Function0) obj2;
                                boolean z7 = ((i7 <= 256 || !gp0Var4.m11836h(stylesViewModel3)) && (i6 & 384) != 256) ? false : z2;
                                Object m11815Q9 = gp0Var4.m11815Q();
                                if (z7 || m11815Q9 == tf6Var) {
                                    stylesViewModel4 = stylesViewModel3;
                                    m11815Q9 = new StylesScreenKt$StylesScreen$7$1(0, stylesViewModel4, StylesViewModel.class, "dismissStyleSelection", "dismissStyleSelection()V", 0);
                                    gp0Var4.m11851o0(m11815Q9);
                                } else {
                                    stylesViewModel4 = stylesViewModel3;
                                }
                                StyleSelectionBottomSheetKt.StyleSelectionBottomSheet(styleCategory, StylesScreen$lambda$11, StylesScreen$lambda$10, StylesScreen$lambda$12, function12, function06, (Function0) ((vz2) m11815Q9), gp0Var4, 0);
                                gp0Var4.m11854q(false);
                            }
                            av3Var2 = av3Var5;
                            function02 = function03;
                            stylesViewModel5 = stylesViewModel4;
                            gp0Var = gp0Var4;
                        } else {
                            z = false;
                        }
                    }
                    list = categories;
                    z2 = true;
                    gp0Var4 = gp0Var3;
                    gp0Var4.m11854q(z2);
                    StylesEnglishOnlyBanner(b50.f7459a.mo85a(xu3Var2, g26.f18681O), gp0Var4, i8, i8);
                    gp0Var4.m11854q(z2);
                    uy3 m1665b62 = AbstractC0498a.m1665b(stylesViewModel3.getBottomSheetDraftSelection(), gp0Var4, i8);
                    uy3 m1665b72 = AbstractC0498a.m1665b(stylesViewModel3.getBottomSheetCommittedStyle(), gp0Var4, i8);
                    uy3 m1665b82 = AbstractC0498a.m1665b(stylesViewModel3.getBottomSheetHasChanges(), gp0Var4, i8);
                    StyleCategory styleCategory2 = (StyleCategory) CollectionsKt.m14759P(StylesScreen$lambda$3(m1665b3), list);
                    if (StylesScreen$lambda$4(m1665b4)) {
                    }
                    stylesViewModel4 = stylesViewModel3;
                    gp0Var4.m11831e0(-1130869489);
                    gp0Var4.m11854q(false);
                    av3Var2 = av3Var5;
                    function02 = function03;
                    stylesViewModel5 = stylesViewModel4;
                    gp0Var = gp0Var4;
                } else {
                    z = false;
                }
                throw xp5.m20986r(1413457868, gp0Var3, z);
            }
            gp0Var5.m11820Y();
            gp0Var = gp0Var5;
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C2268e6 c2268e6 = new C2268e6(9);
                c2268e6.f16707w = function02;
                c2268e6.f16704e = av3Var2;
                c2268e6.f16702A = stylesViewModel5;
                c2268e6.f16705i = i;
                c2268e6.f16706v = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c2268e6;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        if ((i & 384) == 0) {
        }
        i4 = i3;
        if (!gp0Var5.m11817V(i4 & 1, (i4 & 147) == 146)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    private static final StylesScreenState StylesScreen$lambda$1(zt5 zt5Var) {
        return (StylesScreenState) zt5Var.getValue();
    }

    private static final WritingStyle StylesScreen$lambda$10(zt5 zt5Var) {
        return (WritingStyle) zt5Var.getValue();
    }

    private static final WritingStyle StylesScreen$lambda$11(zt5 zt5Var) {
        return (WritingStyle) zt5Var.getValue();
    }

    private static final boolean StylesScreen$lambda$12(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StylesScreen$lambda$14$0(StylesViewModel stylesViewModel, StyleCategory styleCategory) {
        stylesViewModel.commitBottomSheetSelection(styleCategory);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StylesScreen$lambda$16(Function0 function0, av3 av3Var, StylesViewModel stylesViewModel, int i, int i2, yo0 yo0Var, int i3) {
        StylesScreen(function0, av3Var, stylesViewModel, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final Map<StyleCategory, WritingStyle> StylesScreen$lambda$2(zt5 zt5Var) {
        return (Map) zt5Var.getValue();
    }

    private static final int StylesScreen$lambda$3(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).intValue();
    }

    private static final boolean StylesScreen$lambda$4(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    private static final boolean StylesScreen$lambda$5(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StylesScreen$lambda$8$0(StylesViewModel stylesViewModel) {
        stylesViewModel.showStyleSelection();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesScreenState.java =====
package com.wispr.p010ui.styles;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/styles/StylesScreenState;", "", "Loading", "Content", "Error", "Lcom/wispr/ui/styles/StylesScreenState$Content;", "Lcom/wispr/ui/styles/StylesScreenState$Error;", "Lcom/wispr/ui/styles/StylesScreenState$Loading;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface StylesScreenState {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/styles/StylesScreenState$Content;", "Lcom/wispr/ui/styles/StylesScreenState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Content implements StylesScreenState {
        public static final int $stable = 0;
        public static final Content INSTANCE = new Content();

        private Content() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Content);
        }

        public int hashCode() {
            return -1062254172;
        }

        public String toString() {
            return "Content";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/styles/StylesScreenState$Error;", "Lcom/wispr/ui/styles/StylesScreenState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Error implements StylesScreenState {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        private Error() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Error);
        }

        public int hashCode() {
            return 948319731;
        }

        public String toString() {
            return "Error";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/styles/StylesScreenState$Loading;", "Lcom/wispr/ui/styles/StylesScreenState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Loading implements StylesScreenState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Loading);
        }

        public int hashCode() {
            return -1677134233;
        }

        public String toString() {
            return "Loading";
        }
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel$applyAndPersistStyle$1.java =====
package com.wispr.p010ui.styles;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.styles.StylesViewModel$applyAndPersistStyle$1", m19201f = "StylesViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class StylesViewModel$applyAndPersistStyle$1 extends SuspendLambda implements Function1<nv0<? super Unit>, Object> {
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(nv0 nv0Var) {
        return new StylesViewModel$applyAndPersistStyle$1(1, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((StylesViewModel$applyAndPersistStyle$1) create((nv0) obj)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel$applyAndPersistStyle$2.java =====
package com.wispr.p010ui.styles;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "it", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.styles.StylesViewModel$applyAndPersistStyle$2", m19201f = "StylesViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class StylesViewModel$applyAndPersistStyle$2 extends SuspendLambda implements Function2<Throwable, nv0<? super Unit>, Object> {
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new StylesViewModel$applyAndPersistStyle$2(2, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StylesViewModel$applyAndPersistStyle$2) create((Throwable) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel$applyAndPersistStyle$3.java =====
package com.wispr.p010ui.styles;

import com.wispr.data.styles.StyleCategory;
import com.wispr.data.styles.StylesInteractor;
import com.wispr.data.styles.WritingStyle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.styles.StylesViewModel$applyAndPersistStyle$3", m19201f = "StylesViewModel.kt", m19202l = {286, 287, 288}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class StylesViewModel$applyAndPersistStyle$3 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ Function1 f14963A;

    /* renamed from: B */
    public final /* synthetic */ Function2 f14964B;

    /* renamed from: d */
    public Object f14965d;

    /* renamed from: e */
    public int f14966e;

    /* renamed from: i */
    public final /* synthetic */ StylesViewModel f14967i;

    /* renamed from: v */
    public final /* synthetic */ StyleCategory f14968v;

    /* renamed from: w */
    public final /* synthetic */ WritingStyle f14969w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesViewModel$applyAndPersistStyle$3(StylesViewModel stylesViewModel, StyleCategory styleCategory, WritingStyle writingStyle, Function1 function1, Function2 function2, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14967i = stylesViewModel;
        this.f14968v = styleCategory;
        this.f14969w = writingStyle;
        this.f14963A = function1;
        this.f14964B = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new StylesViewModel$applyAndPersistStyle$3(this.f14967i, this.f14968v, this.f14969w, this.f14963A, this.f14964B, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StylesViewModel$applyAndPersistStyle$3) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0065, code lost:
    
        if (r5.f14964B.invoke(r6, r5) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0067, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        if (r5.f14963A.invoke(r5) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003c, code lost:
    
        if (r6 == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m22698updateStyle0E7RQCE;
        Object obj2;
        Throwable m14743b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14966e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            StylesInteractor stylesInteractor = this.f14967i.interactor;
            this.f14966e = 1;
            m22698updateStyle0E7RQCE = stylesInteractor.m22698updateStyle0E7RQCE(this.f14968v, this.f14969w, this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        AbstractC3244b.m14748b(obj);
                        return Unit.f27308a;
                    }
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj2 = this.f14965d;
                AbstractC3244b.m14748b(obj);
                m14743b = Result.m14743b(obj2);
                if (m14743b != null) {
                    this.f14965d = obj2;
                    this.f14966e = 3;
                }
                return Unit.f27308a;
            }
            AbstractC3244b.m14748b(obj);
            m22698updateStyle0E7RQCE = ((Result) obj).f27296d;
        }
        obj2 = m22698updateStyle0E7RQCE;
        u55 u55Var = Result.f27295e;
        if (!(obj2 instanceof Result.Failure)) {
            this.f14965d = obj2;
            this.f14966e = 2;
        }
        m14743b = Result.m14743b(obj2);
        if (m14743b != null) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel$bottomSheetCommittedStyle$1.java =====
package com.wispr.p010ui.styles;

import com.wispr.data.styles.StyleCategory;
import com.wispr.data.styles.WritingStyle;
import java.util.Map;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/data/styles/WritingStyle;", "tabIndex", "", "styles", "", "Lcom/wispr/data/styles/StyleCategory;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.styles.StylesViewModel$bottomSheetCommittedStyle$1", m19201f = "StylesViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class StylesViewModel$bottomSheetCommittedStyle$1 extends SuspendLambda implements u52 {

    /* renamed from: d */
    public /* synthetic */ int f14970d;

    /* renamed from: e */
    public /* synthetic */ Map f14971e;

    /* renamed from: i */
    public final /* synthetic */ StylesViewModel f14972i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesViewModel$bottomSheetCommittedStyle$1(StylesViewModel stylesViewModel, nv0 nv0Var) {
        super(3, nv0Var);
        this.f14972i = stylesViewModel;
    }

    @Override // p000.u52
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int intValue = ((Number) obj).intValue();
        StylesViewModel$bottomSheetCommittedStyle$1 stylesViewModel$bottomSheetCommittedStyle$1 = new StylesViewModel$bottomSheetCommittedStyle$1(this.f14972i, (nv0) obj3);
        stylesViewModel$bottomSheetCommittedStyle$1.f14970d = intValue;
        stylesViewModel$bottomSheetCommittedStyle$1.f14971e = (Map) obj2;
        return stylesViewModel$bottomSheetCommittedStyle$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.f14970d;
        Map map = this.f14971e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        StyleCategory styleCategory = (StyleCategory) CollectionsKt.m14759P(i, this.f14972i.getCategories());
        if (styleCategory == null) {
            return null;
        }
        WritingStyle writingStyle = (WritingStyle) map.get(styleCategory);
        return writingStyle == null ? styleCategory.getDefaultStyle() : writingStyle;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel$bottomSheetHasChanges$1.java =====
package com.wispr.p010ui.styles;

import com.wispr.data.styles.WritingStyle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n"}, m14736d2 = {"<anonymous>", "", "draft", "Lcom/wispr/data/styles/WritingStyle;", "committed"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.styles.StylesViewModel$bottomSheetHasChanges$1", m19201f = "StylesViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class StylesViewModel$bottomSheetHasChanges$1 extends SuspendLambda implements u52 {

    /* renamed from: d */
    public /* synthetic */ WritingStyle f14973d;

    /* renamed from: e */
    public /* synthetic */ WritingStyle f14974e;

    @Override // p000.u52
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        StylesViewModel$bottomSheetHasChanges$1 stylesViewModel$bottomSheetHasChanges$1 = new StylesViewModel$bottomSheetHasChanges$1(3, (nv0) obj3);
        stylesViewModel$bottomSheetHasChanges$1.f14973d = (WritingStyle) obj;
        stylesViewModel$bottomSheetHasChanges$1.f14974e = (WritingStyle) obj2;
        return stylesViewModel$bottomSheetHasChanges$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WritingStyle writingStyle = this.f14973d;
        WritingStyle writingStyle2 = this.f14974e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        return Boolean.valueOf((writingStyle == null || writingStyle2 == null || writingStyle == writingStyle2) ? false : true);
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel$commitBottomSheetSelection$1.java =====
package com.wispr.p010ui.styles;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.styles.StylesViewModel$commitBottomSheetSelection$1", m19201f = "StylesViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class StylesViewModel$commitBottomSheetSelection$1 extends SuspendLambda implements Function1<nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ StylesViewModel f14975d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesViewModel$commitBottomSheetSelection$1(StylesViewModel stylesViewModel, nv0 nv0Var) {
        super(1, nv0Var);
        this.f14975d = stylesViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(nv0 nv0Var) {
        return new StylesViewModel$commitBottomSheetSelection$1(this.f14975d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((StylesViewModel$commitBottomSheetSelection$1) create((nv0) obj)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        StylesViewModel stylesViewModel = this.f14975d;
        stylesViewModel.interactor.markPersonalizationCompleted();
        mutableStateFlow = stylesViewModel._showBottomSheet;
        mutableStateFlow.setValue(Boolean.FALSE);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel$commitBottomSheetSelection$2.java =====
package com.wispr.p010ui.styles;

import com.wispr.p010ui.styles.PersonalizationNavAction;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.MutableSharedFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "it", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.styles.StylesViewModel$commitBottomSheetSelection$2", m19201f = "StylesViewModel.kt", m19202l = {338}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class StylesViewModel$commitBottomSheetSelection$2 extends SuspendLambda implements Function2<Throwable, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14976d;

    /* renamed from: e */
    public final /* synthetic */ StylesViewModel f14977e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesViewModel$commitBottomSheetSelection$2(StylesViewModel stylesViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14977e = stylesViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new StylesViewModel$commitBottomSheetSelection$2(this.f14977e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StylesViewModel$commitBottomSheetSelection$2) create((Throwable) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableSharedFlow mutableSharedFlow;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14976d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutableSharedFlow = this.f14977e._navEvents;
            PersonalizationNavAction.SaveFailed saveFailed = PersonalizationNavAction.SaveFailed.INSTANCE;
            this.f14976d = 1;
            if (mutableSharedFlow.emit(saveFailed, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel$commitStepAndAdvance$1.java =====
package com.wispr.p010ui.styles;

import com.wispr.analytics.PersonalizationStylesTelemetry;
import com.wispr.data.styles.StylesInteractor;
import com.wispr.p010ui.styles.PersonalizationNavAction;
import java.util.Map;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.MutableSharedFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.styles.StylesViewModel$commitStepAndAdvance$1", m19201f = "StylesViewModel.kt", m19202l = {241, 248, 249}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class StylesViewModel$commitStepAndAdvance$1 extends SuspendLambda implements Function1<nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14978d;

    /* renamed from: e */
    public PersonalizationStylesTelemetry f14979e;

    /* renamed from: i */
    public int f14980i;

    /* renamed from: v */
    public final /* synthetic */ int f14981v;

    /* renamed from: w */
    public final /* synthetic */ StylesViewModel f14982w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesViewModel$commitStepAndAdvance$1(int i, StylesViewModel stylesViewModel, nv0 nv0Var) {
        super(1, nv0Var);
        this.f14981v = i;
        this.f14982w = stylesViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(nv0 nv0Var) {
        return new StylesViewModel$commitStepAndAdvance$1(this.f14981v, this.f14982w, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((StylesViewModel$commitStepAndAdvance$1) create((nv0) obj)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x007e, code lost:
    
        if (r9.emit(r4, r8) != r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        if (r9.emit(r2, r8) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        PersonalizationStylesTelemetry personalizationStylesTelemetry;
        PersonalizationStylesTelemetry personalizationStylesTelemetry2;
        MutableSharedFlow mutableSharedFlow;
        MutableSharedFlow mutableSharedFlow2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i2 = this.f14980i;
        StylesViewModel stylesViewModel = this.f14982w;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    i = this.f14978d;
                    personalizationStylesTelemetry2 = this.f14979e;
                    AbstractC3244b.m14748b(obj);
                    personalizationStylesTelemetry2.trackFlowCompleted((Map) obj);
                    mutableSharedFlow2 = stylesViewModel._navEvents;
                    PersonalizationNavAction.Finish finish = PersonalizationNavAction.Finish.INSTANCE;
                    this.f14979e = null;
                    this.f14978d = i;
                    this.f14980i = 3;
                } else if (i2 != 3) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            AbstractC3244b.m14748b(obj);
            return Unit.f27308a;
        }
        AbstractC3244b.m14748b(obj);
        i = this.f14981v + 1;
        if (i < stylesViewModel.getCategories().size()) {
            mutableSharedFlow = stylesViewModel._navEvents;
            PersonalizationNavAction.GoToStep goToStep = new PersonalizationNavAction.GoToStep(i);
            this.f14978d = i;
            this.f14980i = 1;
        } else {
            stylesViewModel.interactor.markPersonalizationCompleted();
            personalizationStylesTelemetry = stylesViewModel.telemetry;
            StylesInteractor stylesInteractor = stylesViewModel.interactor;
            this.f14979e = personalizationStylesTelemetry;
            this.f14978d = i;
            this.f14980i = 2;
            Object styles = stylesInteractor.getStyles(this);
            if (styles != coroutineSingletons) {
                personalizationStylesTelemetry2 = personalizationStylesTelemetry;
                obj = styles;
                personalizationStylesTelemetry2.trackFlowCompleted((Map) obj);
                mutableSharedFlow2 = stylesViewModel._navEvents;
                PersonalizationNavAction.Finish finish2 = PersonalizationNavAction.Finish.INSTANCE;
                this.f14979e = null;
                this.f14978d = i;
                this.f14980i = 3;
            }
        }
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel$commitStepAndAdvance$2.java =====
package com.wispr.p010ui.styles;

import com.revenuecat.purchases.p006ui.revenuecatui.helpers.ColorExtractionConstants;
import com.wispr.data.styles.WritingStyle;
import com.wispr.p010ui.styles.PersonalizationNavAction;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "it", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.styles.StylesViewModel$commitStepAndAdvance$2", m19201f = "StylesViewModel.kt", m19202l = {ColorExtractionConstants.COLOR_COMPONENT_MASK}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class StylesViewModel$commitStepAndAdvance$2 extends SuspendLambda implements Function2<Throwable, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14983d;

    /* renamed from: e */
    public final /* synthetic */ StylesViewModel f14984e;

    /* renamed from: i */
    public final /* synthetic */ WritingStyle f14985i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesViewModel$commitStepAndAdvance$2(StylesViewModel stylesViewModel, WritingStyle writingStyle, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14984e = stylesViewModel;
        this.f14985i = writingStyle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new StylesViewModel$commitStepAndAdvance$2(this.f14984e, this.f14985i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StylesViewModel$commitStepAndAdvance$2) create((Throwable) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableSharedFlow mutableSharedFlow;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14983d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            StylesViewModel stylesViewModel = this.f14984e;
            mutableStateFlow = stylesViewModel._pendingStepSelection;
            mutableStateFlow.setValue(this.f14985i);
            mutableSharedFlow = stylesViewModel._navEvents;
            PersonalizationNavAction.StepSaveFailed stepSaveFailed = PersonalizationNavAction.StepSaveFailed.INSTANCE;
            this.f14983d = 1;
            if (mutableSharedFlow.emit(stepSaveFailed, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel$special$$inlined$map$1.java =====
package com.wispr.p010ui.styles;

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
public final class StylesViewModel$special$$inlined$map$1 implements Flow<Boolean> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.ui.styles.StylesViewModel$special$$inlined$map$1", m19201f = "StylesViewModel.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.ui.styles.StylesViewModel$special$$inlined$map$1$1 */
    public static final class C21921 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C21921(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StylesViewModel$special$$inlined$map$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.ui.styles.StylesViewModel$special$$inlined$map$1$2 */
    public static final class C21932<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.ui.styles.StylesViewModel$special$$inlined$map$1$2", m19201f = "StylesViewModel.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.ui.styles.StylesViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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
                return C21932.this.emit(null, this);
            }
        }

        public C21932(FlowCollector flowCollector) {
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
                        Boolean valueOf = Boolean.valueOf(((StylePersonalizationSnapshot) obj).getCompleted());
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

    public StylesViewModel$special$$inlined$map$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C21921 c21921;
        int i;
        if (nv0Var instanceof C21921) {
            c21921 = (C21921) nv0Var;
            int i2 = c21921.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c21921.label = i2 - Integer.MIN_VALUE;
                Object obj = c21921.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c21921.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C21932 c21932 = new C21932(flowCollector);
                    c21921.L$0 = null;
                    c21921.L$1 = null;
                    c21921.L$2 = null;
                    c21921.label = 1;
                    if (flow.collect(c21932, c21921) == coroutineSingletons) {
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
        c21921 = new C21921(nv0Var);
        Object obj2 = c21921.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c21921.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel$syncStyles$1$currentStyles$1.java =====
package com.wispr.p010ui.styles;

import com.wispr.data.styles.StyleCategory;
import com.wispr.data.styles.StylesInteractor;
import com.wispr.data.styles.WritingStyle;
import com.wispr.p010ui.bubble.SnoozeConstants;
import java.util.Map;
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

@Metadata(m14735d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, m14736d2 = {"<anonymous>", "", "Lcom/wispr/data/styles/StyleCategory;", "Lcom/wispr/data/styles/WritingStyle;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.styles.StylesViewModel$syncStyles$1$currentStyles$1", m19201f = "StylesViewModel.kt", m19202l = {SnoozeConstants.EXIT_DURATION_MS}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
final class StylesViewModel$syncStyles$1$currentStyles$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Map<StyleCategory, ? extends WritingStyle>>, Object> {

    /* renamed from: d */
    public int f14990d;

    /* renamed from: e */
    public final /* synthetic */ StylesViewModel f14991e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesViewModel$syncStyles$1$currentStyles$1(StylesViewModel stylesViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14991e = stylesViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new StylesViewModel$syncStyles$1$currentStyles$1(this.f14991e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StylesViewModel$syncStyles$1$currentStyles$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14990d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        StylesInteractor stylesInteractor = this.f14991e.interactor;
        this.f14990d = 1;
        Object styles = stylesInteractor.getStyles(this);
        return styles == coroutineSingletons ? coroutineSingletons : styles;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel$syncStyles$1$result$1.java =====
package com.wispr.p010ui.styles;

import com.wispr.data.styles.StylesInteractor;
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
@sz0(m19200c = "com.wispr.ui.styles.StylesViewModel$syncStyles$1$result$1", m19201f = "StylesViewModel.kt", m19202l = {137}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
final class StylesViewModel$syncStyles$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends Unit>>, Object> {

    /* renamed from: d */
    public int f14992d;

    /* renamed from: e */
    public final /* synthetic */ StylesViewModel f14993e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesViewModel$syncStyles$1$result$1(StylesViewModel stylesViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14993e = stylesViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new StylesViewModel$syncStyles$1$result$1(this.f14993e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StylesViewModel$syncStyles$1$result$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m22696syncStylesgIAlus$default;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14992d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            StylesInteractor stylesInteractor = this.f14993e.interactor;
            this.f14992d = 1;
            m22696syncStylesgIAlus$default = StylesInteractor.m22696syncStylesgIAlus$default(stylesInteractor, false, this, 1, null);
            if (m22696syncStylesgIAlus$default == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            m22696syncStylesgIAlus$default = ((Result) obj).f27296d;
        }
        return Result.m14742a(m22696syncStylesgIAlus$default);
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel$syncStyles$1.java =====
package com.wispr.p010ui.styles;

import com.wispr.p010ui.bubble.SnoozeConstants;
import com.wispr.p010ui.styles.StylesScreenState;
import java.util.Map;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.styles.StylesViewModel$syncStyles$1", m19201f = "StylesViewModel.kt", m19202l = {136, SnoozeConstants.EXIT_DURATION_MS}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class StylesViewModel$syncStyles$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14986d;

    /* renamed from: e */
    public Object f14987e;

    /* renamed from: i */
    public int f14988i;

    /* renamed from: v */
    public final /* synthetic */ StylesViewModel f14989v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesViewModel$syncStyles$1(StylesViewModel stylesViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14989v = stylesViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new StylesViewModel$syncStyles$1(this.f14989v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StylesViewModel$syncStyles$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0052, code lost:
    
        if (r8 == r0) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x007e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        int i;
        MutableStateFlow mutableStateFlow2;
        Object obj2;
        int i2;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        MutableStateFlow mutableStateFlow5;
        Object obj3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i3 = this.f14988i;
        StylesViewModel stylesViewModel = this.f14989v;
        if (i3 == 0) {
            AbstractC3244b.m14748b(obj);
            mutableStateFlow = stylesViewModel._screenState;
            boolean m14858c = Intrinsics.m14858c(mutableStateFlow.getValue(), StylesScreenState.Content.INSTANCE);
            i = !m14858c ? 1 : 0;
            if (!m14858c) {
                mutableStateFlow2 = stylesViewModel._screenState;
                mutableStateFlow2.setValue(StylesScreenState.Loading.INSTANCE);
            }
            DefaultScheduler defaultScheduler = Dispatchers.f28594a;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
            StylesViewModel$syncStyles$1$result$1 stylesViewModel$syncStyles$1$result$1 = new StylesViewModel$syncStyles$1$result$1(stylesViewModel, null);
            this.f14986d = i;
            this.f14988i = 1;
            obj = BuildersKt.m15243g(defaultIoScheduler, stylesViewModel$syncStyles$1$result$1, this);
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = this.f14986d;
                obj2 = this.f14987e;
                AbstractC3244b.m14748b(obj);
                Map map = (Map) obj;
                u55 u55Var = Result.f27295e;
                if (obj2 instanceof Result.Failure) {
                    mutableStateFlow3 = stylesViewModel._screenState;
                    mutableStateFlow3.setValue(!map.isEmpty() ? StylesScreenState.Content.INSTANCE : StylesScreenState.Error.INSTANCE);
                } else {
                    mutableStateFlow4 = stylesViewModel._screenState;
                    if (!map.isEmpty()) {
                        obj3 = StylesScreenState.Content.INSTANCE;
                    } else if (i2 != 0) {
                        obj3 = StylesScreenState.Error.INSTANCE;
                    } else {
                        mutableStateFlow5 = stylesViewModel._screenState;
                        obj3 = (StylesScreenState) mutableStateFlow5.getValue();
                    }
                    mutableStateFlow4.setValue(obj3);
                }
                return Unit.f27308a;
            }
            i = this.f14986d;
            AbstractC3244b.m14748b(obj);
        }
        Object obj4 = ((Result) obj).f27296d;
        stylesViewModel.syncCompleted = true;
        DefaultScheduler defaultScheduler2 = Dispatchers.f28594a;
        DefaultIoScheduler defaultIoScheduler2 = DefaultIoScheduler.f29260e;
        StylesViewModel$syncStyles$1$currentStyles$1 stylesViewModel$syncStyles$1$currentStyles$1 = new StylesViewModel$syncStyles$1$currentStyles$1(stylesViewModel, null);
        this.f14987e = obj4;
        this.f14986d = i;
        this.f14988i = 2;
        Object m15243g = BuildersKt.m15243g(defaultIoScheduler2, stylesViewModel$syncStyles$1$currentStyles$1, this);
        if (m15243g != coroutineSingletons) {
            obj = m15243g;
            obj2 = obj4;
            i2 = i;
            Map map2 = (Map) obj;
            u55 u55Var2 = Result.f27295e;
            if (obj2 instanceof Result.Failure) {
            }
            return Unit.f27308a;
        }
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel.java =====
package com.wispr.p010ui.styles;

import com.wispr.analytics.PersonalizationStylesTelemetry;
import com.wispr.data.styles.StyleCategory;
import com.wispr.data.styles.StylePersonalizationSnapshot;
import com.wispr.data.styles.StylesInteractor;
import com.wispr.data.styles.WritingStyle;
import com.wispr.p010ui.dashboard.DashboardContractKt;
import com.wispr.p010ui.styles.StylesScreenState;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.collections.C3248c;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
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
import p000.nv0;
import p000.ny4;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\nJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\nJ\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\nJ\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\nJ\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0013¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\b¢\u0006\u0004\b\"\u0010\nJ\u0015\u0010#\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b#\u0010\u000eJ\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010\nJ\u0015\u0010%\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0013¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b'\u0010\u001cJ\r\u0010(\u001a\u00020\b¢\u0006\u0004\b(\u0010\nJe\u00100\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00132\u001e\b\u0002\u0010,\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0*\u0012\u0006\u0012\u0004\u0018\u00010+0)2$\b\u0002\u0010/\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020.\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0*\u0012\u0006\u0012\u0004\u0018\u00010+0-H\u0002¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103R\u001a\u00106\u001a\b\u0012\u0004\u0012\u000205048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001d\u00109\u001a\b\u0012\u0004\u0012\u000205088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R&\u0010>\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00130=048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00107R)\u0010?\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00130=088\u0006¢\u0006\f\n\u0004\b?\u0010:\u001a\u0004\b@\u0010<R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00107R\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000b088\u0006¢\u0006\f\n\u0004\bB\u0010:\u001a\u0004\bC\u0010<R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020D048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u00107R\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020D088\u0006¢\u0006\f\n\u0004\bF\u0010:\u001a\u0004\bG\u0010<R\u001c\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0013048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u00107R\u001f\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0013088\u0006¢\u0006\f\n\u0004\bI\u0010:\u001a\u0004\bJ\u0010<R\u001c\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0013048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u00107R\u001f\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0013088\u0006¢\u0006\f\n\u0004\bL\u0010:\u001a\u0004\bM\u0010<R\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020D088\u0006¢\u0006\f\n\u0004\bN\u0010:\u001a\u0004\bN\u0010<R\u0016\u0010O\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00110Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001f\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0013088\u0006¢\u0006\f\n\u0004\bV\u0010:\u001a\u0004\bW\u0010<R\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020D088\u0006¢\u0006\f\n\u0004\bX\u0010:\u001a\u0004\bY\u0010<R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020[0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u001d\u0010_\u001a\b\u0012\u0004\u0012\u00020[0^8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u0018\u0010d\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010e¨\u0006f"}, m14736d2 = {"Lcom/wispr/ui/styles/StylesViewModel;", "Ldp6;", "Lcom/wispr/data/styles/StylesInteractor;", "interactor", "Lcom/wispr/analytics/PersonalizationStylesTelemetry;", "telemetry", "<init>", "(Lcom/wispr/data/styles/StylesInteractor;Lcom/wispr/analytics/PersonalizationStylesTelemetry;)V", "", "syncStyles", "()V", "", "index", "selectTab", "(I)V", "showStyleSelection", "dismissStyleSelection", "Lcom/wispr/data/styles/StyleCategory;", "category", "Lcom/wispr/data/styles/WritingStyle;", "getStyleForCategory", "(Lcom/wispr/data/styles/StyleCategory;)Lcom/wispr/data/styles/WritingStyle;", "stepIndex", "getCategoryForStep", "(I)Lcom/wispr/data/styles/StyleCategory;", "enterPersonalizationFlow", "startPersonalization", "initializeStep", "(Lcom/wispr/data/styles/StyleCategory;)V", DashboardContractKt.TAB_STYLE, "selectPendingStyle", "(Lcom/wispr/data/styles/StyleCategory;Lcom/wispr/data/styles/WritingStyle;)V", "commitStepAndAdvance", "(Lcom/wispr/data/styles/StyleCategory;I)V", "goBackFromStep", "cancelPersonalization", "cancelPersonalizationIntro", "selectBottomSheetDraft", "(Lcom/wispr/data/styles/WritingStyle;)V", "commitBottomSheetSelection", "retry", "Lkotlin/Function1;", "Lnv0;", "", "onSuccess", "Lkotlin/Function2;", "", "onFailure", "applyAndPersistStyle", "(Lcom/wispr/data/styles/StyleCategory;Lcom/wispr/data/styles/WritingStyle;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "Lcom/wispr/data/styles/StylesInteractor;", "Lcom/wispr/analytics/PersonalizationStylesTelemetry;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wispr/ui/styles/StylesScreenState;", "_screenState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "screenState", "Lkotlinx/coroutines/flow/StateFlow;", "getScreenState", "()Lkotlinx/coroutines/flow/StateFlow;", "", "_stylesByCategory", "stylesByCategory", "getStylesByCategory", "_selectedTabIndex", "selectedTabIndex", "getSelectedTabIndex", "", "_showBottomSheet", "showBottomSheet", "getShowBottomSheet", "_pendingStepSelection", "pendingStepSelection", "getPendingStepSelection", "_bottomSheetDraftSelection", "bottomSheetDraftSelection", "getBottomSheetDraftSelection", "isPersonalizationCompleted", "syncCompleted", "Z", "", "categories", "Ljava/util/List;", "getCategories", "()Ljava/util/List;", "bottomSheetCommittedStyle", "getBottomSheetCommittedStyle", "bottomSheetHasChanges", "getBottomSheetHasChanges", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/wispr/ui/styles/PersonalizationNavAction;", "_navEvents", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", "navEvents", "Lkotlinx/coroutines/flow/SharedFlow;", "getNavEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "Lkotlinx/coroutines/Job;", "syncJob", "Lkotlinx/coroutines/Job;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class StylesViewModel extends dp6 {
    public static final int $stable = 8;
    private final MutableStateFlow<WritingStyle> _bottomSheetDraftSelection;
    private final MutableSharedFlow<PersonalizationNavAction> _navEvents;
    private final MutableStateFlow<WritingStyle> _pendingStepSelection;
    private final MutableStateFlow<StylesScreenState> _screenState;
    private final MutableStateFlow<Integer> _selectedTabIndex;
    private final MutableStateFlow<Boolean> _showBottomSheet;
    private final MutableStateFlow<Map<StyleCategory, WritingStyle>> _stylesByCategory;
    private final StateFlow<WritingStyle> bottomSheetCommittedStyle;
    private final StateFlow<WritingStyle> bottomSheetDraftSelection;
    private final StateFlow<Boolean> bottomSheetHasChanges;
    private final List<StyleCategory> categories;
    private final StylesInteractor interactor;
    private final StateFlow<Boolean> isPersonalizationCompleted;
    private final SharedFlow<PersonalizationNavAction> navEvents;
    private final StateFlow<WritingStyle> pendingStepSelection;
    private final StateFlow<StylesScreenState> screenState;
    private final StateFlow<Integer> selectedTabIndex;
    private final StateFlow<Boolean> showBottomSheet;
    private final StateFlow<Map<StyleCategory, WritingStyle>> stylesByCategory;
    private volatile boolean syncCompleted;
    private Job syncJob;
    private final PersonalizationStylesTelemetry telemetry;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.styles.StylesViewModel$1", m19201f = "StylesViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_LINGALA_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.styles.StylesViewModel$1 */
    public static final class C21941 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14961d;

        public C21941(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return StylesViewModel.this.new C21941(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21941) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14961d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StylesViewModel stylesViewModel = StylesViewModel.this;
                Flow<Map<StyleCategory, WritingStyle>> observeStyles = stylesViewModel.interactor.observeStyles();
                C2195a c2195a = new C2195a();
                c2195a.f14994d = stylesViewModel;
                VarHandle.storeStoreFence();
                this.f14961d = 1;
                if (observeStyles.collect(c2195a, this) == coroutineSingletons) {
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

    public StylesViewModel(StylesInteractor stylesInteractor, PersonalizationStylesTelemetry personalizationStylesTelemetry) {
        stylesInteractor.getClass();
        personalizationStylesTelemetry.getClass();
        this.interactor = stylesInteractor;
        this.telemetry = personalizationStylesTelemetry;
        MutableStateFlow<StylesScreenState> m15518a = StateFlowKt.m15518a(StylesScreenState.Loading.INSTANCE);
        this._screenState = m15518a;
        this.screenState = FlowKt.m15459b(m15518a);
        MutableStateFlow<Map<StyleCategory, WritingStyle>> m15518a2 = StateFlowKt.m15518a(C3248c.m14835c());
        this._stylesByCategory = m15518a2;
        this.stylesByCategory = FlowKt.m15459b(m15518a2);
        MutableStateFlow<Integer> m15518a3 = StateFlowKt.m15518a(0);
        this._selectedTabIndex = m15518a3;
        this.selectedTabIndex = FlowKt.m15459b(m15518a3);
        Boolean bool = Boolean.FALSE;
        MutableStateFlow<Boolean> m15518a4 = StateFlowKt.m15518a(bool);
        this._showBottomSheet = m15518a4;
        this.showBottomSheet = FlowKt.m15459b(m15518a4);
        MutableStateFlow<WritingStyle> m15518a5 = StateFlowKt.m15518a(null);
        this._pendingStepSelection = m15518a5;
        this.pendingStepSelection = FlowKt.m15459b(m15518a5);
        MutableStateFlow<WritingStyle> m15518a6 = StateFlowKt.m15518a(null);
        this._bottomSheetDraftSelection = m15518a6;
        this.bottomSheetDraftSelection = FlowKt.m15459b(m15518a6);
        this.isPersonalizationCompleted = FlowKt.m15455G(FlowKt.m15468k(new StylesViewModel$special$$inlined$map$1(stylesInteractor.getPersonalizationSnapshot())), fp6.m11349a(this), SharingStarted.Companion.m15515a(2), Boolean.valueOf(((StylePersonalizationSnapshot) stylesInteractor.getPersonalizationSnapshot().getValue()).getCompleted()));
        this.categories = StyleCategory.getEntries();
        StateFlow<WritingStyle> m15455G = FlowKt.m15455G(FlowKt.m15480w(m15518a3, m15518a2, new StylesViewModel$bottomSheetCommittedStyle$1(this, null)), fp6.m11349a(this), SharingStarted.Companion.m15515a(2), null);
        this.bottomSheetCommittedStyle = m15455G;
        this.bottomSheetHasChanges = FlowKt.m15455G(FlowKt.m15480w(m15518a6, m15455G, new StylesViewModel$bottomSheetHasChanges$1(3, null)), fp6.m11349a(this), SharingStarted.Companion.m15515a(2), bool);
        SharedFlowImpl m15509b = SharedFlowKt.m15509b(0, 0, null, 7);
        this._navEvents = m15509b;
        this.navEvents = FlowKt.m15458a(m15509b);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C21941(null), 3);
    }

    private final void applyAndPersistStyle(StyleCategory category, WritingStyle style, Function1<? super nv0<? super Unit>, ? extends Object> onSuccess, Function2<? super Throwable, ? super nv0<? super Unit>, ? extends Object> onFailure) {
        this.interactor.applyStyleOptimistic(category, style);
        dk0 m11349a = fp6.m11349a(this);
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        BuildersKt.m15240d(m11349a, DefaultIoScheduler.f29260e, null, new StylesViewModel$applyAndPersistStyle$3(this, category, style, onSuccess, onFailure, null), 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void applyAndPersistStyle$default(StylesViewModel stylesViewModel, StyleCategory styleCategory, WritingStyle writingStyle, Function1 function1, Function2 function2, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new StylesViewModel$applyAndPersistStyle$1(1, null);
        }
        if ((i & 8) != 0) {
            function2 = new StylesViewModel$applyAndPersistStyle$2(2, null);
        }
        stylesViewModel.applyAndPersistStyle(styleCategory, writingStyle, function1, function2);
    }

    public final void cancelPersonalization(int stepIndex) {
        this._pendingStepSelection.setValue(null);
        this.telemetry.trackFlowSkippedAtStep(stepIndex);
    }

    public final void cancelPersonalizationIntro() {
        this.telemetry.trackFlowSkippedAtIntro();
    }

    public final void commitBottomSheetSelection(StyleCategory category) {
        category.getClass();
        WritingStyle writingStyle = (WritingStyle) this._bottomSheetDraftSelection.getValue();
        if (writingStyle == null) {
            return;
        }
        this._bottomSheetDraftSelection.setValue(null);
        this.telemetry.trackStyleSavedFromStylesTab(category, writingStyle);
        applyAndPersistStyle(category, writingStyle, new StylesViewModel$commitBottomSheetSelection$1(this, null), new StylesViewModel$commitBottomSheetSelection$2(this, null));
    }

    public final void commitStepAndAdvance(StyleCategory category, int stepIndex) {
        category.getClass();
        WritingStyle writingStyle = (WritingStyle) this._pendingStepSelection.getValue();
        if (writingStyle == null) {
            writingStyle = getStyleForCategory(category);
        }
        this._pendingStepSelection.setValue(null);
        this.telemetry.trackStageCompleted(category, writingStyle);
        applyAndPersistStyle(category, writingStyle, new StylesViewModel$commitStepAndAdvance$1(stepIndex, this, null), new StylesViewModel$commitStepAndAdvance$2(this, writingStyle, null));
    }

    public final void dismissStyleSelection() {
        this._showBottomSheet.setValue(Boolean.FALSE);
        this._bottomSheetDraftSelection.setValue(null);
    }

    public final void enterPersonalizationFlow() {
        this.telemetry.onFlowEntered(false);
    }

    public final StateFlow<WritingStyle> getBottomSheetCommittedStyle() {
        return this.bottomSheetCommittedStyle;
    }

    public final StateFlow<WritingStyle> getBottomSheetDraftSelection() {
        return this.bottomSheetDraftSelection;
    }

    public final StateFlow<Boolean> getBottomSheetHasChanges() {
        return this.bottomSheetHasChanges;
    }

    public final List<StyleCategory> getCategories() {
        return this.categories;
    }

    public final StyleCategory getCategoryForStep(int stepIndex) {
        return (StyleCategory) CollectionsKt.m14759P(stepIndex, this.categories);
    }

    public final SharedFlow<PersonalizationNavAction> getNavEvents() {
        return this.navEvents;
    }

    public final StateFlow<WritingStyle> getPendingStepSelection() {
        return this.pendingStepSelection;
    }

    public final StateFlow<StylesScreenState> getScreenState() {
        return this.screenState;
    }

    public final StateFlow<Integer> getSelectedTabIndex() {
        return this.selectedTabIndex;
    }

    public final StateFlow<Boolean> getShowBottomSheet() {
        return this.showBottomSheet;
    }

    public final WritingStyle getStyleForCategory(StyleCategory category) {
        category.getClass();
        WritingStyle writingStyle = (WritingStyle) ((Map) this._stylesByCategory.getValue()).get(category);
        return writingStyle == null ? category.getDefaultStyle() : writingStyle;
    }

    public final StateFlow<Map<StyleCategory, WritingStyle>> getStylesByCategory() {
        return this.stylesByCategory;
    }

    public final void goBackFromStep() {
        this._pendingStepSelection.setValue(null);
    }

    public final void initializeStep(StyleCategory category) {
        category.getClass();
        this._pendingStepSelection.setValue(getStyleForCategory(category));
    }

    public final StateFlow<Boolean> isPersonalizationCompleted() {
        return this.isPersonalizationCompleted;
    }

    public final void retry() {
        syncStyles();
    }

    public final void selectBottomSheetDraft(WritingStyle style) {
        style.getClass();
        this._bottomSheetDraftSelection.setValue(style);
    }

    public final void selectPendingStyle(StyleCategory category, WritingStyle style) {
        category.getClass();
        style.getClass();
        this._pendingStepSelection.setValue(style);
        this.telemetry.trackStyleSelected(category, style);
    }

    public final void selectTab(int index) {
        this._selectedTabIndex.setValue(Integer.valueOf(ny4.m17294f(index, 0, C3246b.m14800i(this.categories))));
    }

    public final void showStyleSelection() {
        WritingStyle writingStyle = (WritingStyle) this.bottomSheetCommittedStyle.getValue();
        if (writingStyle == null) {
            return;
        }
        this._bottomSheetDraftSelection.setValue(writingStyle);
        this._showBottomSheet.setValue(Boolean.TRUE);
    }

    public final void startPersonalization() {
        this.telemetry.trackFlowStarted();
    }

    public final void syncStyles() {
        Job job = this.syncJob;
        if (job != null) {
            job.mo15328e(null);
        }
        this.syncJob = BuildersKt.m15240d(fp6.m11349a(this), null, null, new StylesViewModel$syncStyles$1(this, null), 3);
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel_Factory.java =====
package com.wispr.p010ui.styles;

import com.wispr.analytics.PersonalizationStylesTelemetry;
import com.wispr.data.styles.StylesInteractor;
import p000.xw4;

/* loaded from: classes3.dex */
public final class StylesViewModel_Factory implements xw4 {
    private final xw4 interactorProvider;
    private final xw4 telemetryProvider;

    private StylesViewModel_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.interactorProvider = xw4Var;
        this.telemetryProvider = xw4Var2;
    }

    public static StylesViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new StylesViewModel_Factory(xw4Var, xw4Var2);
    }

    public static StylesViewModel newInstance(StylesInteractor stylesInteractor, PersonalizationStylesTelemetry personalizationStylesTelemetry) {
        return new StylesViewModel(stylesInteractor, personalizationStylesTelemetry);
    }

    @Override // p000.yw4
    public StylesViewModel get() {
        return newInstance((StylesInteractor) this.interactorProvider.get(), (PersonalizationStylesTelemetry) this.telemetryProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel_HiltModules.java =====
package com.wispr.p010ui.styles;

import p000.dp6;

/* loaded from: classes3.dex */
public final class StylesViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(StylesViewModel stylesViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private StylesViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.p010ui.styles;

/* loaded from: classes3.dex */
public final class StylesViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static StylesViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.styles.StylesViewModel";
}

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.styles;

import com.wispr.p010ui.styles.StylesViewModel_HiltModules;
import p000.gx5;
import p000.xw4;

/* loaded from: classes3.dex */
public final class StylesViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static StylesViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return gx5.f19847a;
    }

    public static boolean provide() {
        return StylesViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/styles/StylesViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.p010ui.styles;

/* loaded from: classes3.dex */
public final class StylesViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static StylesViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.styles.StylesViewModel";
}
