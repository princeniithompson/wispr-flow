
// ===== FILE: com/wispr/p010ui/view/ActionCard.java =====
package com.wispr.p010ui.view;

import com.wispr.design.DimenKt;
import com.wispr.design.TypeKt;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.C2443hi;
import p000.b22;
import p000.c86;
import p000.cd4;
import p000.ra0;
import p000.y13;

@Metadata(m14735d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001Bk\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u000e\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b&\u0010\"R\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b'\u0010\"R\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0013\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010+\u001a\u0004\b,\u0010-R\u0011\u00101\u001a\u00020.8F¢\u0006\u0006\u001a\u0004\b/\u00100\u0082\u0001\u00042345¨\u00066"}, m14736d2 = {"Lcom/wispr/ui/view/ActionCard;", "", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lkotlin/Function0;", "", "onButtonClick", "Lc86;", "titleStyle", "Lb22;", "titleFontWeight", "descriptionStyle", "buttonTextStyle", "Lcd4;", "contentPadding", "Lbf1;", "outerHorizontalPadding", "<init>", "(Lhi;Lhi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lc86;Lb22;Lc86;Lc86;Lcd4;F)V", "Lhi;", "getTitle", "()Lhi;", "getDescription", "Ljava/lang/String;", "getButtonLabel", "()Ljava/lang/String;", "Lkotlin/jvm/functions/Function0;", "getOnButtonClick", "()Lkotlin/jvm/functions/Function0;", "Lc86;", "getTitleStyle", "()Lc86;", "Lb22;", "getTitleFontWeight", "()Lb22;", "getDescriptionStyle", "getButtonTextStyle", "Lcd4;", "getContentPadding", "()Lcd4;", "F", "getOuterHorizontalPadding-D9Ej5fM", "()F", "", "getDisplayOrder", "()I", "displayOrder", "Lcom/wispr/ui/view/ErrorCard;", "Lcom/wispr/ui/view/PersonalizationCard;", "Lcom/wispr/ui/view/WarningCard;", "Lcom/wispr/ui/view/WordLimitActionCard;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public abstract class ActionCard {
    public static final int $stable = 8;
    private final String buttonLabel;
    private final c86 buttonTextStyle;
    private final cd4 contentPadding;
    private final C2443hi description;
    private final c86 descriptionStyle;
    private final Function0<Unit> onButtonClick;
    private final float outerHorizontalPadding;
    private final C2443hi title;
    private final b22 titleFontWeight;
    private final c86 titleStyle;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ActionCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0 function0, c86 c86Var, b22 b22Var, c86 c86Var2, c86 c86Var3, cd4 cd4Var, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2443hi, c2443hi2, str, function0, r7, r8, (i & 64) != 0 ? TypeKt.getTranscriptBodyStyle() : c86Var2, (i & 128) != 0 ? TypeKt.getTranscriptBodyStyle() : c86Var3, (i & y13.f42929j) != 0 ? DimenKt.getActionCardContentPadding() : cd4Var, (i & 512) != 0 ? 0.0f : f, null);
        b22 b22Var2;
        c86 actionCardTitleStyle = (i & 16) != 0 ? ActionCardsPagerComposableKt.getActionCardTitleStyle() : c86Var;
        if ((i & 32) != 0) {
            b22 b22Var3 = b22.f7398e;
            b22Var2 = b22.f7392L;
        } else {
            b22Var2 = b22Var;
        }
    }

    public String getButtonLabel() {
        return this.buttonLabel;
    }

    public c86 getButtonTextStyle() {
        return this.buttonTextStyle;
    }

    public cd4 getContentPadding() {
        return this.contentPadding;
    }

    public C2443hi getDescription() {
        return this.description;
    }

    public c86 getDescriptionStyle() {
        return this.descriptionStyle;
    }

    public final int getDisplayOrder() {
        Objects.checkIndex(0, 5);
        if (this instanceof WordLimitActionCard) {
            return 0;
        }
        if (this instanceof ErrorCard) {
            return 1;
        }
        if (this instanceof WarningCard) {
            return 2;
        }
        if (this instanceof PersonalizationCard) {
            return 3;
        }
        ra0.m18540d();
        return 0;
    }

    public Function0<Unit> getOnButtonClick() {
        return this.onButtonClick;
    }

    /* renamed from: getOuterHorizontalPadding-D9Ej5fM, reason: not valid java name and from getter */
    public float getOuterHorizontalPadding() {
        return this.outerHorizontalPadding;
    }

    public C2443hi getTitle() {
        return this.title;
    }

    public b22 getTitleFontWeight() {
        return this.titleFontWeight;
    }

    public c86 getTitleStyle() {
        return this.titleStyle;
    }

    private ActionCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0<Unit> function0, c86 c86Var, b22 b22Var, c86 c86Var2, c86 c86Var3, cd4 cd4Var, float f) {
        c2443hi.getClass();
        c2443hi2.getClass();
        str.getClass();
        function0.getClass();
        c86Var.getClass();
        b22Var.getClass();
        c86Var2.getClass();
        c86Var3.getClass();
        cd4Var.getClass();
        this.title = c2443hi;
        this.description = c2443hi2;
        this.buttonLabel = str;
        this.onButtonClick = function0;
        this.titleStyle = c86Var;
        this.titleFontWeight = b22Var;
        this.descriptionStyle = c86Var2;
        this.buttonTextStyle = c86Var3;
        this.contentPadding = cd4Var;
        this.outerHorizontalPadding = f;
    }

    public /* synthetic */ ActionCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0 function0, c86 c86Var, b22 b22Var, c86 c86Var2, c86 c86Var3, cd4 cd4Var, float f, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2443hi, c2443hi2, str, function0, c86Var, b22Var, c86Var2, c86Var3, cd4Var, f);
    }
}

// ===== FILE: com/wispr/p010ui/view/ActionCardsPagerComposableKt.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.CardDismiss;
import com.wispr.design.components.WordLimitCardKt;
import com.wispr.p010ui.view.ErrorCard;
import com.wispr.p010ui.view.PersonalizationCard;
import com.wispr.p010ui.view.WarningCard;
import com.wispr.p010ui.view.WordLimitActionCard;
import java.lang.invoke.VarHandle;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3245a;
import kotlin.collections.C3246b;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000.AbstractC3839wo;
import p000.C2305f6;
import p000.C2432h7;
import p000.C2443hi;
import p000.C2467i5;
import p000.C2469i7;
import p000.C3187j7;
import p000.C3225k7;
import p000.C3387l7;
import p000.C3745u6;
import p000.av3;
import p000.ba4;
import p000.c86;
import p000.cd4;
import p000.ce4;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.i13;
import p000.je4;
import p000.ls2;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.ra0;
import p000.se4;
import p000.t05;
import p000.t53;
import p000.tf6;
import p000.vo0;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.yo0;
import p000.z31;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u000f\u0010\u0017\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001c\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001c\u0010\u0018\u001a\u000f\u0010\u001d\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001d\u0010\u0018\u001a\u000f\u0010\u001e\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001e\u0010\u0018\"\u001a\u0010 \u001a\u00020\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0014\u0010$\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%\"\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, m14736d2 = {"Lav3;", "modifier", "", "Lcom/wispr/ui/view/ActionCard;", "actionCards", "", "ActionCardsPagerComposable", "(Lav3;Ljava/util/List;Lyo0;II)V", "card", "", "index", "", "actionCardKey", "(Lcom/wispr/ui/view/ActionCard;I)Ljava/lang/String;", "Lkotlin/Function0;", "onViewed", "reportViewedWhenVisible", "(Lav3;Lkotlin/jvm/functions/Function0;)Lav3;", "", "hardCap", "Lcom/wispr/ui/view/WordLimitActionCard;", "previewWordLimitCard", "(Z)Lcom/wispr/ui/view/WordLimitActionCard;", "ActionCardsPagerWordLimitFirstPreview", "(Lyo0;I)V", "Lcom/wispr/ui/view/PersonalizationCard$StylePersonalizationCard;", "previewStylePersonalizationCard", "()Lcom/wispr/ui/view/PersonalizationCard$StylePersonalizationCard;", "ActionCardsPagerStylesCardPreview", "ActionCardsPagerStylesCardWithWarningPreview", "ActionCardsPagerHardCapPreview", "Lc86;", "actionCardTitleStyle", "Lc86;", "getActionCardTitleStyle", "()Lc86;", "actionCardPageModifier", "Lav3;", "Lcd4;", "actionCardPagerPadding", "Lcd4;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ActionCardsPagerComposableKt {
    private static final c86 actionCardTitleStyle = c86.m2902a(TypeKt.getDayHeaderStyle(), 0, ba4.m2351j(32), null, null, 0, ba4.m2351j(34), null, 16646141);
    private static final av3 actionCardPageModifier = AbstractC0119b.m628g(xu3.f42743d, DimenKt.getInsightsCardHeight());
    private static final cd4 actionCardPagerPadding = qa7.m18216b(0.0f, DpSize.INSTANCE.m22715getSmallD9Ej5fM(), 1);

    public static final void ActionCardsPagerComposable(av3 av3Var, List<? extends ActionCard> list, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        int i4;
        gp0 gp0Var;
        int i5;
        Object obj;
        list.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(599630922);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = i | (gp0Var2.m11832f(av3Var2) ? 4 : 2);
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? gp0Var2.m11832f(list) : gp0Var2.m11836h(list) ? 32 : 16;
        }
        int i7 = 0;
        if (gp0Var2.m11817V(i3 & 1, (i3 & 19) != 18)) {
            xu3 xu3Var = xu3.f42743d;
            av3 av3Var3 = i6 != 0 ? xu3Var : av3Var2;
            int i8 = i3 & 112;
            boolean z = i8 == 32 || ((i3 & 64) != 0 && gp0Var2.m11836h(list));
            Object m11815Q = gp0Var2.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj2 = m11815Q;
            if (z || m11815Q == tf6Var) {
                C3225k7 c3225k7 = new C3225k7(i7);
                c3225k7.f26741e = list;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(c3225k7);
                obj2 = c3225k7;
            }
            z31 m19021b = se4.m19021b(0, (Function0) obj2, gp0Var2, 0, 3);
            av3 m626e = AbstractC0119b.m626e(av3Var3, 1.0f);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var2, 0);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m626e);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function0);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var2, C0370d.f4416k);
            ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
            int i9 = i3;
            cd4 cd4Var = actionCardPagerPadding;
            float m22712getMediumD9Ej5fM = DpSize.INSTANCE.m22712getMediumD9Ej5fM();
            boolean z2 = i8 == 32 || ((i9 & 64) != 0 && gp0Var2.m11836h(list));
            Object m11815Q2 = gp0Var2.m11815Q();
            if (z2 || m11815Q2 == tf6Var) {
                i5 = 0;
                C3387l7 c3387l7 = new C3387l7(i5);
                c3387l7.f29909e = list;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(c3387l7);
                obj = c3387l7;
            } else {
                i5 = 0;
                obj = m11815Q2;
            }
            Function1 function1 = (Function1) obj;
            C2432h7 c2432h7 = new C2432h7(i5);
            c2432h7.f20217e = list;
            VarHandle.storeStoreFence();
            av3 av3Var4 = av3Var3;
            ce4.m3038a(m19021b, null, cd4Var, null, 1, m22712getMediumD9Ej5fM, null, null, false, function1, null, null, null, i13.m12497E(629935027, c2432h7, gp0Var2), gp0Var2, 24960, 24576, 15306);
            gp0 gp0Var3 = gp0Var2;
            if (list.size() > 1) {
                gp0Var3.m11831e0(1785141857);
                PageIndicatorKt.m22895PageIndicatoreaDK9VM(m19021b, AbstractC0119b.m626e(xu3Var, 1.0f), ColorKt.getNeutral800(), ColorKt.getIndicatorInactive(), gp0Var3, 48, 0);
                i4 = 0;
                gp0Var3.m11854q(false);
            } else {
                i4 = 0;
                gp0Var3.m11831e0(1785369614);
                gp0Var3.m11854q(false);
            }
            gp0Var3.m11854q(true);
            av3Var2 = av3Var4;
            gp0Var = gp0Var3;
        } else {
            i4 = 0;
            gp0Var2.m11820Y();
            gp0Var = gp0Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2469i7 c2469i7 = new C2469i7(i4);
            c2469i7.f21276i = av3Var2;
            c2469i7.f21275e = list;
            c2469i7.f21277v = i;
            c2469i7.f21278w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2469i7;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object ActionCardsPagerComposable$lambda$1$0$0(List list, int i) {
        String actionCardKey;
        ActionCard actionCard = (ActionCard) CollectionsKt.m14759P(i, list);
        return (actionCard == null || (actionCardKey = actionCardKey(actionCard, i)) == null) ? xp5.m20978j(i, "fallback_") : actionCardKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardsPagerComposable$lambda$1$1(List list, je4 je4Var, int i, yo0 yo0Var, int i2) {
        int i3;
        je4Var.getClass();
        if ((i2 & 48) == 0) {
            i3 = i2 | (((gp0) yo0Var).m11828d(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i3 & 1, (i3 & 145) != 144)) {
            ActionCard actionCard = (ActionCard) CollectionsKt.m14759P(i, list);
            if (actionCard == null) {
                return Unit.f27308a;
            }
            Objects.checkIndex(0, 4);
            boolean z = actionCard instanceof WordLimitActionCard;
            Object obj = xo0.f42596a;
            if (z) {
                gp0Var.m11831e0(1682585677);
                WordLimitActionCard wordLimitActionCard = (WordLimitActionCard) actionCard;
                boolean m11832f = gp0Var.m11832f(wordLimitActionCard);
                Object m11815Q = gp0Var.m11815Q();
                Object obj2 = m11815Q;
                if (m11832f || m11815Q == obj) {
                    C2467i5 c2467i5 = new C2467i5(2);
                    c2467i5.f21241e = actionCard;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(c2467i5);
                    obj2 = c2467i5;
                }
                Function0 function0 = (Function0) obj2;
                boolean m11832f2 = gp0Var.m11832f(wordLimitActionCard);
                Object m11815Q2 = gp0Var.m11815Q();
                if (m11832f2 || m11815Q2 == obj) {
                    m11815Q2 = wordLimitActionCard.getIsDismissible() ? new CardDismiss(wordLimitActionCard.getDismissContentDescription(), wordLimitActionCard.getOnDismiss()) : null;
                    gp0Var.m11851o0(m11815Q2);
                }
                String str = actionCard.getTitle().f20582e;
                String str2 = actionCard.getDescription().f20582e;
                String buttonLabel = actionCard.getButtonLabel();
                Function0<Unit> onButtonClick = actionCard.getOnButtonClick();
                cd4 contentPadding = actionCard.getContentPadding();
                WordLimitCardKt.m22758WordLimitCardgMrHQkA(str, str2, buttonLabel, onButtonClick, reportViewedWhenVisible(actionCardPageModifier, wordLimitActionCard.getOnViewed()), function0, (CardDismiss) m11815Q2, actionCard.getOuterHorizontalPadding(), contentPadding, gp0Var, 0, 0);
                gp0Var.m11854q(false);
            } else if (actionCard instanceof ErrorCard) {
                gp0Var.m11831e0(-222778177);
                ErrorCardComposableKt.m22893ErrorCardComposableSP1uraA(actionCardPageModifier, actionCard.getTitle(), actionCard.getDescription(), actionCard.getButtonLabel(), 0L, actionCard.getTitleStyle(), actionCard.getTitleFontWeight(), actionCard.getDescriptionStyle(), actionCard.getButtonTextStyle(), actionCard.getContentPadding(), actionCard.getOuterHorizontalPadding(), null, actionCard.getOnButtonClick(), gp0Var, 6, 0, 2064);
                gp0Var.m11854q(false);
            } else if (actionCard instanceof PersonalizationCard.StylePersonalizationCard) {
                gp0Var.m11831e0(1684598414);
                PersonalizationCard.StylePersonalizationCard stylePersonalizationCard = (PersonalizationCard.StylePersonalizationCard) actionCard;
                boolean m11832f3 = gp0Var.m11832f(stylePersonalizationCard);
                Object m11815Q3 = gp0Var.m11815Q();
                if (m11832f3 || m11815Q3 == obj) {
                    m11815Q3 = new CardDismiss(stylePersonalizationCard.getDismissContentDescription(), stylePersonalizationCard.getOnDismiss());
                    gp0Var.m11851o0(m11815Q3);
                }
                NonErrorCardComposableKt.m22894NonErrorCardComposableSP1uraA(actionCardPageModifier, actionCard.getTitle(), actionCard.getDescription(), actionCard.getButtonLabel(), 0L, actionCard.getTitleStyle(), actionCard.getTitleFontWeight(), actionCard.getDescriptionStyle(), actionCard.getButtonTextStyle(), actionCard.getContentPadding(), actionCard.getOuterHorizontalPadding(), (CardDismiss) m11815Q3, actionCard.getOnButtonClick(), gp0Var, 6, 0, 16);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(-222719486);
                NonErrorCardComposableKt.m22894NonErrorCardComposableSP1uraA(actionCardPageModifier, actionCard.getTitle(), actionCard.getDescription(), actionCard.getButtonLabel(), 0L, actionCard.getTitleStyle(), actionCard.getTitleFontWeight(), actionCard.getDescriptionStyle(), actionCard.getButtonTextStyle(), actionCard.getContentPadding(), actionCard.getOuterHorizontalPadding(), null, actionCard.getOnButtonClick(), gp0Var, 6, 0, 2064);
                gp0Var.m11854q(false);
            }
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ActionCardsPagerComposable$lambda$1$1$0$0(ActionCard actionCard) {
        return ((WordLimitActionCard) actionCard).getProgress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardsPagerComposable$lambda$2(av3 av3Var, List list, int i, int i2, yo0 yo0Var, int i3) {
        ActionCardsPagerComposable(av3Var, list, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void ActionCardsPagerHardCapPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1914822159);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ActionCardsPagerComposable(qa7.m18209S(xu3.f42743d, DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2), C3245a.m14794c(previewWordLimitCard(true)), gp0Var, 0, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(16);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardsPagerHardCapPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        ActionCardsPagerHardCapPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ActionCardsPagerStylesCardPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-608199964);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ActionCardsPagerComposable(qa7.m18209S(xu3.f42743d, DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2), C3245a.m14794c(previewStylePersonalizationCard()), gp0Var, 0, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(13);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardsPagerStylesCardPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        ActionCardsPagerStylesCardPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ActionCardsPagerStylesCardWithWarningPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(511306190);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PersonalizationCard.StylePersonalizationCard previewStylePersonalizationCard = previewStylePersonalizationCard();
            C2443hi c2443hi = new C2443hi("Flow Bubble Disabled");
            C2443hi c2443hi2 = new C2443hi("The Flow Bubble was turned off.");
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new C3745u6(7);
                gp0Var.m11851o0(m11815Q);
            }
            ActionCardsPagerComposable(qa7.m18209S(xu3.f42743d, DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2), CollectionsKt.m14778i0(C3246b.m14801j(previewStylePersonalizationCard, new WarningCard.ServiceNotRunningWarningCard(c2443hi, c2443hi2, "Turn Back On", (Function0) m11815Q)), new Comparator() { // from class: com.wispr.ui.view.ActionCardsPagerComposableKt$ActionCardsPagerStylesCardWithWarningPreview$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return Integer.valueOf(((ActionCard) t).getDisplayOrder()).compareTo(Integer.valueOf(((ActionCard) t2).getDisplayOrder()));
                }
            }), gp0Var, 0, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(15);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardsPagerStylesCardWithWarningPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        ActionCardsPagerStylesCardWithWarningPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ActionCardsPagerWordLimitFirstPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1279856241);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            C2443hi c2443hi = new C2443hi("We can't hear you");
            C2443hi c2443hi2 = new C2443hi("To use Flow, allow the app to use Microphone");
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new C3745u6(6);
                gp0Var.m11851o0(m11815Q);
            }
            ActionCardsPagerComposable(qa7.m18209S(xu3.f42743d, DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2), CollectionsKt.m14778i0(C3246b.m14801j(new ErrorCard.MicPermissionErrorMissingCard(c2443hi, c2443hi2, "Allow Microphone", (Function0) m11815Q), previewWordLimitCard(false)), new Comparator() { // from class: com.wispr.ui.view.ActionCardsPagerComposableKt$ActionCardsPagerWordLimitFirstPreview$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return Integer.valueOf(((ActionCard) t).getDisplayOrder()).compareTo(Integer.valueOf(((ActionCard) t2).getDisplayOrder()));
                }
            }), gp0Var, 0, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(14);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardsPagerWordLimitFirstPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        ActionCardsPagerWordLimitFirstPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final String actionCardKey(ActionCard actionCard, int i) {
        Objects.checkIndex(0, 14);
        if (actionCard != null) {
            if (actionCard instanceof WordLimitActionCard.WordsRemainingCard) {
                return xp5.m20978j(i, "WordLimitWarning_");
            }
            if (actionCard instanceof WordLimitActionCard.NoWordsRemainingCard) {
                return xp5.m20978j(i, "WordLimitNoWords_");
            }
            if (actionCard instanceof WordLimitActionCard.HardCapCard) {
                return xp5.m20978j(i, "WordLimitHardCap_");
            }
            if (actionCard instanceof ErrorCard.MicPermissionErrorMissingCard) {
                return xp5.m20978j(i, "MicPermission_");
            }
            if (actionCard instanceof ErrorCard.OnScreenPermissionMissingErrorCard) {
                return xp5.m20978j(i, "OnScreenPermission_");
            }
            if (actionCard instanceof ErrorCard.AccessibilityPermissionMissingErrorCard) {
                return xp5.m20978j(i, "AccessibilityPermission_");
            }
            if (actionCard instanceof WarningCard.BatteryOptimizationWarningCard) {
                return xp5.m20978j(i, "BatteryOptimization_");
            }
            if (actionCard instanceof WarningCard.ShortcutNotNecessaryWarningCard) {
                return xp5.m20978j(i, "ShortcutNotNecessary_");
            }
            if (actionCard instanceof WarningCard.SnoozeActiveCard) {
                return xp5.m20978j(i, "SnoozeActive_");
            }
            if (actionCard instanceof WarningCard.ServiceNotRunningWarningCard) {
                return xp5.m20978j(i, "ServiceNotRunning_");
            }
            if (actionCard instanceof WarningCard.AccessibilityServiceUnresponsiveWarningCard) {
                return xp5.m20978j(i, "AccessibilityServiceUnresponsive_");
            }
            if (actionCard instanceof WarningCard.AccessibilityGhostWarningCard) {
                return xp5.m20978j(i, "AccessibilityGhost_");
            }
            if (actionCard instanceof PersonalizationCard.StylePersonalizationCard) {
                return xp5.m20978j(i, "StylePersonalization_");
            }
        }
        ra0.m18540d();
        return null;
    }

    public static final c86 getActionCardTitleStyle() {
        return actionCardTitleStyle;
    }

    private static final PersonalizationCard.StylePersonalizationCard previewStylePersonalizationCard() {
        return new PersonalizationCard.StylePersonalizationCard(new C2443hi("Make Flow sound like you"), new C2443hi("Flow adapts to how you write in different apps"), "Start now", new C3745u6(4), new C3745u6(5), "Dismiss");
    }

    private static final WordLimitActionCard previewWordLimitCard(boolean z) {
        C2443hi c2443hi = new C2443hi(z ? "No words remaining" : "You're approaching your weekly free limit");
        C2443hi c2443hi2 = new C2443hi(z ? "You've hit your weekly word limit. Upgrade to continue using Flow." : "Flow will slow down once you reach your limit.");
        return z ? new WordLimitActionCard.HardCapCard(c2443hi, c2443hi2, "Get unlimited words", new C3745u6(3), 1.0f, new C3745u6(8), new C3745u6(9), "Dismiss") : new WordLimitActionCard.WordsRemainingCard(c2443hi, c2443hi2, "Get unlimited words", new C3745u6(10), 0.8f, new C3745u6(11), new C3745u6(12), "Dismiss");
    }

    private static final av3 reportViewedWhenVisible(av3 av3Var, Function0<Unit> function0) {
        C3187j7 c3187j7 = new C3187j7(0);
        c3187j7.f25482e = function0;
        VarHandle.storeStoreFence();
        return zx6.m21707M(av3Var, c3187j7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reportViewedWhenVisible$lambda$0(Function0 function0, t53 t53Var) {
        t53Var.getClass();
        if (t53Var.mo1226g() && !ls2.m16224g(t53Var, true).m21451g()) {
            function0.invoke();
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/AppLogoKt.java =====
package com.wispr.p010ui.view;

import android.graphics.BlendModeColorFilter;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.p010ui.C1966R;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.C2305f6;
import p000.C3950zm;
import p000.av3;
import p000.dd0;
import p000.e30;
import p000.e95;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.ku0;
import p000.mf4;
import p000.nf4;
import p000.nx3;
import p000.o40;
import p000.qa7;
import p000.qn3;
import p000.t05;
import p000.v27;
import p000.vo0;
import p000.wk0;
import p000.x40;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a-\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\n\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m14736d2 = {"Lav3;", "modifier", "Lbf1;", "logoSize", "Le95;", "shape", "", "AppLogo-uFdPcIQ", "(Lav3;FLe95;Lyo0;II)V", "AppLogo", "AppLogoPreview", "(Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AppLogoKt {
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e8  */
    /* renamed from: AppLogo-uFdPcIQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m22889AppLogouFdPcIQ(av3 av3Var, float f, e95 e95Var, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        float f2;
        e95 e95Var2;
        av3 av3Var3;
        float f3;
        e95 e95Var3;
        int i4;
        int i5;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-106672515);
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
            if ((i2 & 2) == 0) {
                f2 = f;
                if (gp0Var.m11826c(f2)) {
                    i5 = 32;
                    i3 |= i5;
                }
            } else {
                f2 = f;
            }
            i5 = 16;
            i3 |= i5;
        } else {
            f2 = f;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                e95Var2 = e95Var;
                if (gp0Var.m11832f(e95Var2)) {
                    i4 = y13.f42929j;
                    i3 |= i4;
                }
            } else {
                e95Var2 = e95Var;
            }
            i4 = 128;
            i3 |= i4;
        } else {
            e95Var2 = e95Var;
        }
        int i7 = 1;
        if (gp0Var.m11817V(i3 & 1, (i3 & 147) != 146)) {
            gp0Var.m11823a0();
            int i8 = i & 1;
            xu3 xu3Var = xu3.f42743d;
            if (i8 == 0 || gp0Var.m11801C()) {
                if (i6 != 0) {
                    av3Var2 = xu3Var;
                }
                float m22718getXxxLargeD9Ej5fM = (i2 & 2) != 0 ? DpSize.INSTANCE.m22718getXxxLargeD9Ej5fM() : f2;
                if ((i2 & 4) != 0) {
                    f3 = m22718getXxxLargeD9Ej5fM;
                    av3Var3 = av3Var2;
                    e95Var3 = ThemeKt.getDefaultRoundedCornerShape();
                    gp0Var.m11856r();
                    av3 m18207Q = qa7.m18207Q(nx3.m17272q(AbstractC0119b.m636o(xu3Var, f3), ColorKt.getNeutral900(), e95Var3), DpSize.INSTANCE.m22715getSmallD9Ej5fM());
                    qn3 m20769d = x40.m20769d(g26.f18716v, false);
                    int hashCode = Long.hashCode(gp0Var.f19555T);
                    gj4 m11844l = gp0Var.m11844l();
                    av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18207Q);
                    vo0.f40536a.getClass();
                    Function0 function0 = C0370d.f4407b;
                    gp0Var.m11839i0();
                    if (gp0Var.f19554S) {
                        gp0Var.m11857r0();
                    } else {
                        gp0Var.m11842k(function0);
                    }
                    ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
                    ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
                    ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
                    ha4.m12126w(gp0Var, C0370d.f4416k);
                    ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
                    av3 m636o = AbstractC0119b.m636o(av3Var3, f3);
                    mf4 m16963r = nf4.m16963r(C1966R.drawable.ic_bar_wispr, gp0Var, 0);
                    long j = wk0.f41513f;
                    BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(dd0.m9314i0(j), v27.m19943X(5));
                    e30 e30Var = new e30();
                    e30Var.f43479a = blendModeColorFilter;
                    e30Var.f16547b = j;
                    e30Var.f16548c = 5;
                    VarHandle.storeStoreFence();
                    ku0.f29498a.getClass();
                    o40.m17399e(m16963r, "App logo", m636o, null, g26.f18701h0, 0.0f, e30Var, gp0Var, 1597496, 40);
                    gp0Var.m11854q(true);
                } else {
                    f3 = m22718getXxxLargeD9Ej5fM;
                    av3Var3 = av3Var2;
                }
            } else {
                gp0Var.m11820Y();
                av3Var3 = av3Var2;
                f3 = f2;
            }
            e95Var3 = e95Var2;
            gp0Var.m11856r();
            av3 m18207Q2 = qa7.m18207Q(nx3.m17272q(AbstractC0119b.m636o(xu3Var, f3), ColorKt.getNeutral900(), e95Var3), DpSize.INSTANCE.m22715getSmallD9Ej5fM());
            qn3 m20769d2 = x40.m20769d(g26.f18716v, false);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m18207Q2);
            vo0.f40536a.getClass();
            Function0 function02 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
            }
            ha4.m12129z(gp0Var, m20769d2, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l2, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode2), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d2, C0370d.f4409d);
            av3 m636o2 = AbstractC0119b.m636o(av3Var3, f3);
            mf4 m16963r2 = nf4.m16963r(C1966R.drawable.ic_bar_wispr, gp0Var, 0);
            long j2 = wk0.f41513f;
            BlendModeColorFilter blendModeColorFilter2 = new BlendModeColorFilter(dd0.m9314i0(j2), v27.m19943X(5));
            e30 e30Var2 = new e30();
            e30Var2.f43479a = blendModeColorFilter2;
            e30Var2.f16547b = j2;
            e30Var2.f16548c = 5;
            VarHandle.storeStoreFence();
            ku0.f29498a.getClass();
            o40.m17399e(m16963r2, "App logo", m636o2, null, g26.f18701h0, 0.0f, e30Var2, gp0Var, 1597496, 40);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
            av3Var3 = av3Var2;
            f3 = f2;
            e95Var3 = e95Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3950zm c3950zm = new C3950zm(i7);
            c3950zm.f44567w = av3Var3;
            c3950zm.f44564e = f3;
            c3950zm.f44562A = e95Var3;
            c3950zm.f44565i = i;
            c3950zm.f44566v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3950zm;
        }
    }

    private static final void AppLogoPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1113394509);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            m22889AppLogouFdPcIQ(null, 0.0f, null, gp0Var, 0, 7);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(17);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppLogoPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AppLogoPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppLogo_uFdPcIQ$lambda$1(av3 av3Var, float f, e95 e95Var, int i, int i2, yo0 yo0Var, int i3) {
        m22889AppLogouFdPcIQ(av3Var, f, e95Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/BarConfig.java =====
package com.wispr.p010ui.view;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \t2\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\nÊ\u0001\f\b\f\u0012\b\b\r\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/ui/view/BarConfig;", "", "initialXAnchor", "Lcom/wispr/ui/view/XAnchor;", "<init>", "(Lcom/wispr/ui/view/XAnchor;)V", "getInitialXAnchor", "()Lcom/wispr/ui/view/XAnchor;", "LeftRightWithVerticalOffset", "Companion", "Lcom/wispr/ui/view/BarConfig$LeftRightWithVerticalOffset;", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public abstract class BarConfig {
    public static final int DEFAULT_Y_ANCHOR = 35;
    public static final int TOTAL_Y_ANCHORS = 100;
    private final XAnchor initialXAnchor;
    public static final int $stable = 8;

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/view/BarConfig$LeftRightWithVerticalOffset;", "Lcom/wispr/ui/view/BarConfig;", "desc", "", "<init>", "(Ljava/lang/String;)V", "getDesc", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class LeftRightWithVerticalOffset extends BarConfig {
        public static final int $stable = 0;
        private final String desc;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LeftRightWithVerticalOffset(String str) {
            super(XAnchor.Right, null);
            str.getClass();
            this.desc = str;
        }

        public static /* synthetic */ LeftRightWithVerticalOffset copy$default(LeftRightWithVerticalOffset leftRightWithVerticalOffset, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = leftRightWithVerticalOffset.desc;
            }
            return leftRightWithVerticalOffset.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        public final LeftRightWithVerticalOffset copy(String desc) {
            desc.getClass();
            return new LeftRightWithVerticalOffset(desc);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LeftRightWithVerticalOffset) && Intrinsics.m14858c(this.desc, ((LeftRightWithVerticalOffset) other).desc);
        }

        public final String getDesc() {
            return this.desc;
        }

        public int hashCode() {
            return this.desc.hashCode();
        }

        public String toString() {
            return db0.m9160j("LeftRightWithVerticalOffset(desc=", this.desc, ")");
        }
    }

    private BarConfig(XAnchor xAnchor) {
        this.initialXAnchor = xAnchor;
    }

    public final XAnchor getInitialXAnchor() {
        return this.initialXAnchor;
    }

    public /* synthetic */ BarConfig(XAnchor xAnchor, DefaultConstructorMarker defaultConstructorMarker) {
        this(xAnchor);
    }
}

// ===== FILE: com/wispr/p010ui/view/BorderedCheckedItemKt.java =====
package com.wispr.p010ui.view;

import android.graphics.BlendModeColorFilter;
import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.C1803R;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.dashboard.DashboardContractKt;
import com.wispr.p010ui.view.BorderedCheckedItemStyle;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C2259dy;
import p000.C3647ro;
import p000.C3685so;
import p000.C3693st;
import p000.C3883xu;
import p000.av3;
import p000.b22;
import p000.c86;
import p000.db0;
import p000.dd0;
import p000.dg0;
import p000.e30;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i40;
import p000.j40;
import p000.k40;
import p000.m95;
import p000.mf4;
import p000.n95;
import p000.nf4;
import p000.nx3;
import p000.o40;
import p000.ol0;
import p000.ow2;
import p000.qa7;
import p000.ql0;
import p000.re0;
import p000.t05;
import p000.t10;
import p000.t40;
import p000.tf6;
import p000.u10;
import p000.v27;
import p000.v63;
import p000.vo0;
import p000.vr0;
import p000.wk0;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u001a[\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0011\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0011\u0010\u0010\u001a\u000f\u0010\u0012\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0012\u0010\u0010\u001a\u000f\u0010\u0013\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0013\u0010\u0010\u001a\u000f\u0010\u0014\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0014\u0010\u0010\u001a\u000f\u0010\u0015\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0015\u0010\u0010¨\u0006\u0016"}, m14736d2 = {"Lav3;", "modifier", "", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "Lcom/wispr/ui/view/BorderedCheckedItemStyle;", DashboardContractKt.TAB_STYLE, "", "isChecked", "isEnabled", "Lkotlin/Function1;", "", "onItemClick", "BorderedCheckedItem", "(Lav3;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/ui/view/BorderedCheckedItemStyle;ZZLkotlin/jvm/functions/Function1;Lyo0;II)V", "BorderedCheckedItemPreview", "(Lyo0;I)V", "BorderedCheckedItemPreview2", "BorderedCheckedItemDisabledPreview", "BorderedCheckedItemPlainStylePreview", "BorderedCheckedItemIconOnlySelectedPreview", "BorderedCheckedItemIconOnlyUnselectedPreview", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BorderedCheckedItemKt {
    /* JADX WARN: Removed duplicated region for block: B:128:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BorderedCheckedItem(av3 av3Var, String str, String str2, BorderedCheckedItemStyle borderedCheckedItemStyle, boolean z, boolean z2, Function1<? super Boolean, Unit> function1, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        Function1<? super Boolean, Unit> function12;
        int i6;
        String str3;
        gp0 gp0Var;
        t05 m11860u;
        Function1<? super Boolean, Unit> function13;
        Function1<? super Boolean, Unit> function14;
        av3 av3Var3;
        boolean z5;
        boolean z6;
        xu3 xu3Var;
        boolean z7;
        boolean z8;
        boolean z9;
        gp0 gp0Var2;
        Function1<? super Boolean, Unit> function15;
        boolean z10;
        Object obj;
        Function0 function0;
        boolean z11;
        e30 e30Var;
        u10 u10Var = g26.f18684R;
        str.getClass();
        str2.getClass();
        borderedCheckedItemStyle.getClass();
        gp0 gp0Var3 = (gp0) yo0Var;
        gp0Var3.m11835g0(-22245479);
        int i7 = i2 & 1;
        if (i7 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var3.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var3.m11832f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var3.m11832f(str2) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? gp0Var3.m11832f(borderedCheckedItemStyle) : gp0Var3.m11836h(borderedCheckedItemStyle) ? 2048 : 1024;
        }
        int i8 = i2 & 16;
        if (i8 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            z3 = z;
            i3 |= gp0Var3.m11834g(z3) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= 196608;
            } else if ((196608 & i) == 0) {
                z4 = z2;
                i3 |= gp0Var3.m11834g(z4) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                i5 = i2 & 64;
                if (i5 != 0) {
                    i3 |= 1572864;
                } else if ((1572864 & i) == 0) {
                    function12 = function1;
                    i3 |= gp0Var3.m11836h(function12) ? 1048576 : 524288;
                    i6 = i3;
                    if (gp0Var3.m11817V(i6 & 1, (i6 & 599187) == 599186)) {
                        str3 = str2;
                        gp0Var3.m11820Y();
                        gp0Var = gp0Var3;
                    } else {
                        xu3 xu3Var2 = xu3.f42743d;
                        av3 av3Var4 = i7 != 0 ? xu3Var2 : av3Var2;
                        boolean z12 = i8 != 0 ? true : z3;
                        boolean z13 = i4 != 0 ? true : z4;
                        tf6 tf6Var = xo0.f42596a;
                        if (i5 != 0) {
                            Object m11815Q = gp0Var3.m11815Q();
                            if (m11815Q == tf6Var) {
                                m11815Q = new C3693st(24);
                                gp0Var3.m11851o0(m11815Q);
                            }
                            function13 = (Function1) m11815Q;
                        } else {
                            function13 = function12;
                        }
                        boolean z14 = (borderedCheckedItemStyle instanceof BorderedCheckedItemStyle.CheckboxStyle) || (borderedCheckedItemStyle instanceof BorderedCheckedItemStyle.IconifiedCheckboxStyle);
                        av3 m626e = AbstractC0119b.m626e(av3Var4, 1.0f);
                        int i9 = i6 & 3670016;
                        int i10 = i6 & 57344;
                        boolean z15 = (i9 == 1048576) | (i10 == 16384);
                        Object m11815Q2 = gp0Var3.m11815Q();
                        Object obj2 = m11815Q2;
                        if (z15 || m11815Q2 == tf6Var) {
                            j40 j40Var = new j40(0);
                            j40Var.f25374e = function13;
                            j40Var.f25375i = z12;
                            VarHandle.storeStoreFence();
                            gp0Var3.m11851o0(j40Var);
                            obj2 = j40Var;
                        }
                        boolean z16 = z13;
                        av3 m482d = AbstractC0074e.m482d(m626e, z16, null, null, (Function0) obj2, 14);
                        DpSize dpSize = DpSize.INSTANCE;
                        av3 av3Var5 = av3Var4;
                        boolean z17 = z12;
                        av3 m18208R = qa7.m18208R(nx3.m17272q(t40.m19341j(m482d, dpSize.m22717getXxSmallD9Ej5fM(), z12 ? z16 ? dd0.m9307f(4279833889L) : ColorKt.getNeutral500() : ColorKt.getBorderLight(), f95.m10457b(12.0f)), z17 ? ColorKt.getLumen() : wk0.f41519l, f95.m10457b(12.0f)), z14 ? 0.0f : dpSize.m22710getLargeD9Ej5fM(), dpSize.m22710getLargeD9Ej5fM());
                        t10 t10Var = g26.f18686T;
                        C3685so c3685so = AbstractC3839wo.f41611c;
                        ql0 m17638a = ol0.m17638a(c3685so, t10Var, gp0Var3, 0);
                        Function1<? super Boolean, Unit> function16 = function13;
                        boolean z18 = z14;
                        int hashCode = Long.hashCode(gp0Var3.f19555T);
                        gj4 m11844l = gp0Var3.m11844l();
                        av3 m1010d = AbstractC0308b.m1010d(gp0Var3, m18208R);
                        vo0.f40536a.getClass();
                        Function0 function02 = C0370d.f4407b;
                        gp0Var3.m11839i0();
                        if (gp0Var3.f19554S) {
                            gp0Var3.m11842k(function02);
                        } else {
                            gp0Var3.m11857r0();
                        }
                        Function2 function2 = C0370d.f4412g;
                        ha4.m12129z(gp0Var3, m17638a, function2);
                        Function2 function22 = C0370d.f4411f;
                        ha4.m12129z(gp0Var3, m11844l, function22);
                        Integer valueOf = Integer.valueOf(hashCode);
                        Function2 function23 = C0370d.f4415j;
                        ha4.m12122s(gp0Var3, valueOf, function23);
                        Function1 function17 = C0370d.f4416k;
                        ha4.m12126w(gp0Var3, function17);
                        Function2 function24 = C0370d.f4409d;
                        ha4.m12129z(gp0Var3, m1010d, function24);
                        C3647ro c3647ro = AbstractC3839wo.f41609a;
                        if (z18) {
                            gp0Var3.m11831e0(-516779007);
                            av3 m626e2 = AbstractC0119b.m626e(xu3Var2, 1.0f);
                            n95 m16404a = m95.m16404a(c3647ro, g26.f18683Q, gp0Var3, 48);
                            int hashCode2 = Long.hashCode(gp0Var3.f19555T);
                            gj4 m11844l2 = gp0Var3.m11844l();
                            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var3, m626e2);
                            gp0Var3.m11839i0();
                            if (gp0Var3.f19554S) {
                                gp0Var3.m11842k(function02);
                            } else {
                                gp0Var3.m11857r0();
                            }
                            ha4.m12129z(gp0Var3, m16404a, function2);
                            ha4.m12129z(gp0Var3, m11844l2, function22);
                            db0.m9173w(hashCode2, gp0Var3, function23, gp0Var3, function17);
                            ha4.m12129z(gp0Var3, m1010d2, function24);
                            av3 m628g = AbstractC0119b.m628g(xu3Var2, dpSize.m22710getLargeD9Ej5fM());
                            av3Var3 = av3Var5;
                            dg0 m18673l = re0.m18673l(ColorKt.getPrimary800(), ColorKt.getNeutral400(), wk0.f41513f, wk0.m20551c(0.38f, ColorKt.getPrimary800()), ColorKt.getNeutral300(), gp0Var3);
                            boolean z19 = (i10 == 16384) | (i9 == 1048576);
                            Object m11815Q3 = gp0Var3.m11815Q();
                            if (z19 || m11815Q3 == tf6Var) {
                                C2259dy c2259dy = new C2259dy(1);
                                function15 = function16;
                                c2259dy.f16393i = function15;
                                z10 = z17;
                                c2259dy.f16392e = z10;
                                VarHandle.storeStoreFence();
                                gp0Var3.m11851o0(c2259dy);
                                obj = c2259dy;
                            } else {
                                function15 = function16;
                                z10 = z17;
                                obj = m11815Q3;
                            }
                            int i11 = i6 >> 6;
                            vr0.m20215b(z10, (Function1) obj, m628g, z16, m18673l, gp0Var3, ((i6 >> 12) & 14) | (i11 & 7168), 32);
                            z5 = z10;
                            z6 = z16;
                            nf4.m16947b(gp0Var3, AbstractC0119b.m640s(xu3Var2, dpSize.m22715getSmallD9Ej5fM()));
                            v63 v63Var = new v63(1.0f, true);
                            ql0 m17638a2 = ol0.m17638a(c3685so, t10Var, gp0Var3, 0);
                            int hashCode3 = Long.hashCode(gp0Var3.f19555T);
                            gj4 m11844l3 = gp0Var3.m11844l();
                            av3 m1010d3 = AbstractC0308b.m1010d(gp0Var3, v63Var);
                            gp0Var3.m11839i0();
                            if (gp0Var3.f19554S) {
                                function0 = function02;
                                gp0Var3.m11842k(function0);
                            } else {
                                function0 = function02;
                                gp0Var3.m11857r0();
                            }
                            ha4.m12129z(gp0Var3, m17638a2, function2);
                            ha4.m12129z(gp0Var3, m11844l3, function22);
                            db0.m9173w(hashCode3, gp0Var3, function23, gp0Var3, function17);
                            ha4.m12129z(gp0Var3, m1010d3, function24);
                            av3 m18211U = qa7.m18211U(xu3Var2, 0.0f, 0.0f, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 11);
                            n95 m16404a2 = m95.m16404a(c3647ro, u10Var, gp0Var3, 48);
                            int hashCode4 = Long.hashCode(gp0Var3.f19555T);
                            gj4 m11844l4 = gp0Var3.m11844l();
                            av3 m1010d4 = AbstractC0308b.m1010d(gp0Var3, m18211U);
                            gp0Var3.m11839i0();
                            if (gp0Var3.f19554S) {
                                gp0Var3.m11842k(function0);
                            } else {
                                gp0Var3.m11857r0();
                            }
                            ha4.m12129z(gp0Var3, m16404a2, function2);
                            ha4.m12129z(gp0Var3, m11844l4, function22);
                            db0.m9173w(hashCode4, gp0Var3, function23, gp0Var3, function17);
                            ha4.m12129z(gp0Var3, m1010d4, function24);
                            if (borderedCheckedItemStyle instanceof BorderedCheckedItemStyle.IconifiedCheckboxStyle) {
                                gp0Var3.m11831e0(285159693);
                                av3 m636o = AbstractC0119b.m636o(xu3Var2, dpSize.m22710getLargeD9Ej5fM());
                                mf4 m16963r = nf4.m16963r(((BorderedCheckedItemStyle.IconifiedCheckboxStyle) borderedCheckedItemStyle).getIconResId(), gp0Var3, 0);
                                if (z5) {
                                    long primary800 = ColorKt.getPrimary800();
                                    BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(dd0.m9314i0(primary800), v27.m19943X(5));
                                    e30Var = new e30();
                                    e30Var.f43479a = blendModeColorFilter;
                                    e30Var.f16547b = primary800;
                                    e30Var.f16548c = 5;
                                    VarHandle.storeStoreFence();
                                } else {
                                    e30Var = null;
                                }
                                o40.m17399e(m16963r, "Idle", m636o, null, null, 0.0f, e30Var, gp0Var3, 56, 56);
                                nf4.m16947b(gp0Var3, AbstractC0119b.m640s(xu3Var2, 12.0f));
                                z11 = false;
                                gp0Var3.m11854q(false);
                            } else {
                                z11 = false;
                                gp0Var3.m11831e0(285754552);
                                gp0Var3.m11854q(false);
                            }
                            function14 = function15;
                            h76.m12055d(str, null, z6 ? ColorKt.getNeutral800() : ColorKt.getNeutral400(), ow2.m17766b0(TypeKt.getH2MobileStyle().f8530a.f25029b), 0L, null, 0L, null, 0L, 0, false, 1, 0, null, TypeKt.getH2MobileStyle(), gp0Var3, (i6 >> 3) & 14, 24576, 114674);
                            gp0Var3.m11854q(true);
                            nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var2, dpSize.m22715getSmallD9Ej5fM()));
                            h76.m12055d(str2, null, z6 ? dd0.m9307f(4284833895L) : ColorKt.getNeutral400(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getDefaultTextStyle(), gp0Var3, i11 & 14, 0, 131066);
                            gp0 gp0Var4 = gp0Var3;
                            gp0Var4.m11854q(true);
                            gp0Var4.m11854q(true);
                            gp0Var4.m11854q(false);
                            z9 = true;
                            str3 = str2;
                            gp0Var2 = gp0Var4;
                        } else {
                            function14 = function16;
                            av3Var3 = av3Var5;
                            z5 = z17;
                            z6 = z16;
                            gp0Var3.m11831e0(-514268627);
                            ql0 m17638a3 = ol0.m17638a(c3685so, t10Var, gp0Var3, 0);
                            int hashCode5 = Long.hashCode(gp0Var3.f19555T);
                            gj4 m11844l5 = gp0Var3.m11844l();
                            av3 m1010d5 = AbstractC0308b.m1010d(gp0Var3, xu3Var2);
                            gp0Var3.m11839i0();
                            if (gp0Var3.f19554S) {
                                gp0Var3.m11842k(function02);
                            } else {
                                gp0Var3.m11857r0();
                            }
                            ha4.m12129z(gp0Var3, m17638a3, function2);
                            ha4.m12129z(gp0Var3, m11844l5, function22);
                            db0.m9173w(hashCode5, gp0Var3, function23, gp0Var3, function17);
                            ha4.m12129z(gp0Var3, m1010d5, function24);
                            av3 m626e3 = AbstractC0119b.m626e(xu3Var2, 1.0f);
                            n95 m16404a3 = m95.m16404a(c3647ro, u10Var, gp0Var3, 48);
                            int hashCode6 = Long.hashCode(gp0Var3.f19555T);
                            gj4 m11844l6 = gp0Var3.m11844l();
                            av3 m1010d6 = AbstractC0308b.m1010d(gp0Var3, m626e3);
                            gp0Var3.m11839i0();
                            if (gp0Var3.f19554S) {
                                gp0Var3.m11842k(function02);
                            } else {
                                gp0Var3.m11857r0();
                            }
                            ha4.m12129z(gp0Var3, m16404a3, function2);
                            ha4.m12129z(gp0Var3, m11844l6, function22);
                            db0.m9173w(hashCode6, gp0Var3, function23, gp0Var3, function17);
                            ha4.m12129z(gp0Var3, m1010d6, function24);
                            h76.m12055d(str, null, z6 ? ColorKt.getNeutral800() : ColorKt.getNeutral400(), ow2.m17766b0(TypeKt.getH2MobileStyle().f8530a.f25029b), 0L, null, 0L, null, 0L, 0, false, 1, 0, null, c86.m2902a(TypeKt.getH2MobileStyle(), 0L, 0L, new b22(650), null, 0L, 0L, null, 16777211), gp0Var3, (i6 >> 3) & 14, 24576, 114674);
                            if (borderedCheckedItemStyle instanceof BorderedCheckedItemStyle.IconOnlyStyle) {
                                gp0Var3.m11831e0(316149115);
                                z7 = true;
                                nf4.m16947b(gp0Var3, new v63(1.0f, true));
                                xu3Var = xu3Var2;
                                av3 m636o2 = AbstractC0119b.m636o(xu3Var, dpSize.m22710getLargeD9Ej5fM());
                                z8 = false;
                                mf4 m16963r2 = nf4.m16963r(((BorderedCheckedItemStyle.IconOnlyStyle) borderedCheckedItemStyle).getIconResId(), gp0Var3, 0);
                                long neutral800 = z5 ? ColorKt.getNeutral800() : ColorKt.getNeutral500();
                                BlendModeColorFilter blendModeColorFilter2 = new BlendModeColorFilter(dd0.m9314i0(neutral800), v27.m19943X(5));
                                e30 e30Var2 = new e30();
                                e30Var2.f43479a = blendModeColorFilter2;
                                e30Var2.f16547b = neutral800;
                                e30Var2.f16548c = 5;
                                VarHandle.storeStoreFence();
                                o40.m17399e(m16963r2, "Lock icon", m636o2, null, null, 0.0f, e30Var2, gp0Var3, 56, 56);
                                gp0Var3.m11854q(false);
                            } else {
                                xu3Var = xu3Var2;
                                z7 = true;
                                z8 = false;
                                gp0Var3.m11831e0(316643069);
                                gp0Var3.m11854q(false);
                            }
                            gp0Var3.m11854q(z7);
                            nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var, 6.0f));
                            str3 = str2;
                            h76.m12055d(str3, null, z6 ? dd0.m9307f(4286544770L) : ColorKt.getNeutral400(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), 0L, 0L, new b22(550), null, 0L, 0L, null, 16777211), gp0Var3, (i6 >> 6) & 14, 0, 131066);
                            gp0 gp0Var5 = gp0Var3;
                            z9 = true;
                            gp0Var5.m11854q(true);
                            gp0Var5.m11854q(false);
                            gp0Var2 = gp0Var5;
                        }
                        gp0Var2.m11854q(z9);
                        function12 = function14;
                        av3Var2 = av3Var3;
                        z3 = z5;
                        z4 = z6;
                        gp0Var = gp0Var2;
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u == null) {
                        k40 k40Var = new k40();
                        k40Var.f26625d = av3Var2;
                        k40Var.f26626e = str;
                        k40Var.f26627i = str3;
                        k40Var.f26628v = borderedCheckedItemStyle;
                        k40Var.f26629w = z3;
                        k40Var.f26621A = z4;
                        k40Var.f26622B = function12;
                        k40Var.f26623L = i;
                        k40Var.f26624M = i2;
                        VarHandle.storeStoreFence();
                        m11860u.f38135d = k40Var;
                        return;
                    }
                    return;
                }
                function12 = function1;
                i6 = i3;
                if (gp0Var3.m11817V(i6 & 1, (i6 & 599187) == 599186)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                }
            }
            z4 = z2;
            i5 = i2 & 64;
            if (i5 != 0) {
            }
            function12 = function1;
            i6 = i3;
            if (gp0Var3.m11817V(i6 & 1, (i6 & 599187) == 599186)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
            }
        }
        z3 = z;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        z4 = z2;
        i5 = i2 & 64;
        if (i5 != 0) {
        }
        function12 = function1;
        i6 = i3;
        if (gp0Var3.m11817V(i6 & 1, (i6 & 599187) == 599186)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedCheckedItem$lambda$0$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedCheckedItem$lambda$1$0(Function1 function1, boolean z) {
        function1.invoke(Boolean.valueOf(!z));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedCheckedItem$lambda$2$0$0$0(Function1 function1, boolean z, boolean z2) {
        function1.invoke(Boolean.valueOf(!z));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedCheckedItem$lambda$3(av3 av3Var, String str, String str2, BorderedCheckedItemStyle borderedCheckedItemStyle, boolean z, boolean z2, Function1 function1, int i, int i2, yo0 yo0Var, int i3) {
        BorderedCheckedItem(av3Var, str, str2, borderedCheckedItemStyle, z, z2, function1, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void BorderedCheckedItemDisabledPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1432758511);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BorderedCheckedItem(null, "Help improve flow", "To make Flow better, this option lets us collect your audio, transcript, and edits to evaluate, train and improve Flow's features and AI models", BorderedCheckedItemStyle.CheckboxStyle.INSTANCE, false, false, null, gp0Var, 224304, 65);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(27);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedCheckedItemDisabledPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        BorderedCheckedItemDisabledPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void BorderedCheckedItemIconOnlySelectedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1923155085);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BorderedCheckedItem(null, "Privacy Mode", "If enabled, none of your dictation data will be used to train or improve AI models, by Wispr or any third party.", new BorderedCheckedItemStyle.IconOnlyStyle(C1803R.drawable.ic_lock_privacy), false, false, null, gp0Var, 48, 113);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(29);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedCheckedItemIconOnlySelectedPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        BorderedCheckedItemIconOnlySelectedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void BorderedCheckedItemIconOnlyUnselectedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(878965076);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BorderedCheckedItem(null, "Privacy Mode", "If enabled, none of your dictation data will be used to train or improve AI models, by Wispr or any third party.", new BorderedCheckedItemStyle.IconOnlyStyle(C1803R.drawable.ic_lock_privacy), false, false, null, gp0Var, 24624, 97);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(2);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedCheckedItemIconOnlyUnselectedPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        BorderedCheckedItemIconOnlyUnselectedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void BorderedCheckedItemPlainStylePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1561035162);
        int i2 = 0;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BorderedCheckedItem(null, "Help improve Wispr Flow", "To make Flow better, this option lets us collect your audio, transcript, and edits to evaluate, train and improve Flow's features and AI models", BorderedCheckedItemStyle.PlainStyle.INSTANCE, false, false, null, gp0Var, 3120, 113);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(i2);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedCheckedItemPlainStylePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        BorderedCheckedItemPlainStylePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void BorderedCheckedItemPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-2134833107);
        int i2 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BorderedCheckedItem(null, "Help improve flow", "To make Flow better, this option lets us collect your audio, transcript, and edits to evaluate, train and improve Flow's features and AI models", BorderedCheckedItemStyle.CheckboxStyle.INSTANCE, false, false, null, gp0Var, 3120, 113);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(i2);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedCheckedItemPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        BorderedCheckedItemPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void BorderedCheckedItemPreview2(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(441392753);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BorderedCheckedItem(null, "Privacy Mode", "If enabled, none of your dictation data will be used to train or improve AI models, by Wispr or any third party.", new BorderedCheckedItemStyle.IconifiedCheckboxStyle(C1803R.drawable.ic_lock_privacy), false, false, null, gp0Var, 48, 113);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(28);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedCheckedItemPreview2$lambda$0(int i, yo0 yo0Var, int i2) {
        BorderedCheckedItemPreview2(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/BorderedCheckedItemStyle.java =====
package com.wispr.p010ui.view;

import kotlin.Metadata;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/view/BorderedCheckedItemStyle;", "", "CheckboxStyle", "IconifiedCheckboxStyle", "PlainStyle", "IconOnlyStyle", "Lcom/wispr/ui/view/BorderedCheckedItemStyle$CheckboxStyle;", "Lcom/wispr/ui/view/BorderedCheckedItemStyle$IconOnlyStyle;", "Lcom/wispr/ui/view/BorderedCheckedItemStyle$IconifiedCheckboxStyle;", "Lcom/wispr/ui/view/BorderedCheckedItemStyle$PlainStyle;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface BorderedCheckedItemStyle {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/view/BorderedCheckedItemStyle$CheckboxStyle;", "Lcom/wispr/ui/view/BorderedCheckedItemStyle;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class CheckboxStyle implements BorderedCheckedItemStyle {
        public static final int $stable = 0;
        public static final CheckboxStyle INSTANCE = new CheckboxStyle();

        private CheckboxStyle() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof CheckboxStyle);
        }

        public int hashCode() {
            return 1098149417;
        }

        public String toString() {
            return "CheckboxStyle";
        }
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/view/BorderedCheckedItemStyle$IconOnlyStyle;", "Lcom/wispr/ui/view/BorderedCheckedItemStyle;", "iconResId", "", "<init>", "(I)V", "getIconResId", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class IconOnlyStyle implements BorderedCheckedItemStyle {
        public static final int $stable = 0;
        private final int iconResId;

        public IconOnlyStyle(int i) {
            this.iconResId = i;
        }

        public static /* synthetic */ IconOnlyStyle copy$default(IconOnlyStyle iconOnlyStyle, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = iconOnlyStyle.iconResId;
            }
            return iconOnlyStyle.copy(i);
        }

        /* renamed from: component1, reason: from getter */
        public final int getIconResId() {
            return this.iconResId;
        }

        public final IconOnlyStyle copy(int iconResId) {
            return new IconOnlyStyle(iconResId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IconOnlyStyle) && this.iconResId == ((IconOnlyStyle) other).iconResId;
        }

        public final int getIconResId() {
            return this.iconResId;
        }

        public int hashCode() {
            return Integer.hashCode(this.iconResId);
        }

        public String toString() {
            return sx2.m19177i(this.iconResId, "IconOnlyStyle(iconResId=", ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/view/BorderedCheckedItemStyle$IconifiedCheckboxStyle;", "Lcom/wispr/ui/view/BorderedCheckedItemStyle;", "iconResId", "", "<init>", "(I)V", "getIconResId", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class IconifiedCheckboxStyle implements BorderedCheckedItemStyle {
        public static final int $stable = 0;
        private final int iconResId;

        public IconifiedCheckboxStyle(int i) {
            this.iconResId = i;
        }

        public static /* synthetic */ IconifiedCheckboxStyle copy$default(IconifiedCheckboxStyle iconifiedCheckboxStyle, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = iconifiedCheckboxStyle.iconResId;
            }
            return iconifiedCheckboxStyle.copy(i);
        }

        /* renamed from: component1, reason: from getter */
        public final int getIconResId() {
            return this.iconResId;
        }

        public final IconifiedCheckboxStyle copy(int iconResId) {
            return new IconifiedCheckboxStyle(iconResId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IconifiedCheckboxStyle) && this.iconResId == ((IconifiedCheckboxStyle) other).iconResId;
        }

        public final int getIconResId() {
            return this.iconResId;
        }

        public int hashCode() {
            return Integer.hashCode(this.iconResId);
        }

        public String toString() {
            return sx2.m19177i(this.iconResId, "IconifiedCheckboxStyle(iconResId=", ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/view/BorderedCheckedItemStyle$PlainStyle;", "Lcom/wispr/ui/view/BorderedCheckedItemStyle;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class PlainStyle implements BorderedCheckedItemStyle {
        public static final int $stable = 0;
        public static final PlainStyle INSTANCE = new PlainStyle();

        private PlainStyle() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PlainStyle);
        }

        public int hashCode() {
            return 1982853484;
        }

        public String toString() {
            return "PlainStyle";
        }
    }
}

// ===== FILE: com/wispr/p010ui/view/C2204a.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.gestures.AbstractC0101n;
import androidx.compose.foundation.gestures.C0092e;
import androidx.compose.p001ui.input.pointer.C0349e;
import androidx.compose.p001ui.input.pointer.C0350f;
import androidx.compose.p001ui.input.pointer.PointerEventPass;
import androidx.compose.p001ui.input.pointer.PointerInputEventHandler;
import com.wispr.p010ui.view.BarConfig;
import java.util.Iterator;
import kotlin.AbstractC3244b;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import p000.InterfaceC3811vx;
import p000.bo4;
import p000.db7;
import p000.fb2;
import p000.go4;
import p000.ko4;
import p000.me4;
import p000.nv0;
import p000.ra0;
import p000.uy3;
import p000.xe4;
import p000.zx3;

/* renamed from: com.wispr.ui.view.a */
/* loaded from: classes3.dex */
public final class C2204a implements PointerInputEventHandler {

    /* renamed from: A */
    public final /* synthetic */ C0092e f15115A;

    /* renamed from: B */
    public final /* synthetic */ C0092e f15116B;

    /* renamed from: L */
    public final /* synthetic */ uy3 f15117L;

    /* renamed from: M */
    public final /* synthetic */ BarConfig.LeftRightWithVerticalOffset f15118M;

    /* renamed from: N */
    public final /* synthetic */ float f15119N;

    /* renamed from: O */
    public final /* synthetic */ float f15120O;

    /* renamed from: P */
    public final /* synthetic */ int f15121P;

    /* renamed from: Q */
    public final /* synthetic */ float f15122Q;

    /* renamed from: R */
    public final /* synthetic */ CoroutineScope f15123R;

    /* renamed from: S */
    public final /* synthetic */ uy3 f15124S;

    /* renamed from: T */
    public final /* synthetic */ zx3 f15125T;

    /* renamed from: U */
    public final /* synthetic */ uy3 f15126U;

    /* renamed from: V */
    public final /* synthetic */ uy3 f15127V;

    /* renamed from: W */
    public final /* synthetic */ uy3 f15128W;

    /* renamed from: X */
    public final /* synthetic */ uy3 f15129X;

    /* renamed from: Y */
    public final /* synthetic */ uy3 f15130Y;

    /* renamed from: d */
    public final /* synthetic */ uy3 f15131d;

    /* renamed from: e */
    public final /* synthetic */ uy3 f15132e;

    /* renamed from: i */
    public final /* synthetic */ fb2 f15133i;

    /* renamed from: v */
    public final /* synthetic */ uy3 f15134v;

    /* renamed from: w */
    public final /* synthetic */ uy3 f15135w;

    public C2204a(uy3 uy3Var, uy3 uy3Var2, fb2 fb2Var, uy3 uy3Var3, uy3 uy3Var4, C0092e c0092e, C0092e c0092e2, uy3 uy3Var5, BarConfig.LeftRightWithVerticalOffset leftRightWithVerticalOffset, float f, float f2, int i, float f3, CoroutineScope coroutineScope, uy3 uy3Var6, zx3 zx3Var, uy3 uy3Var7, uy3 uy3Var8, uy3 uy3Var9, uy3 uy3Var10, uy3 uy3Var11) {
        this.f15131d = uy3Var;
        this.f15132e = uy3Var2;
        this.f15133i = fb2Var;
        this.f15134v = uy3Var3;
        this.f15135w = uy3Var4;
        this.f15115A = c0092e;
        this.f15116B = c0092e2;
        this.f15117L = uy3Var5;
        this.f15118M = leftRightWithVerticalOffset;
        this.f15119N = f;
        this.f15120O = f2;
        this.f15121P = i;
        this.f15122Q = f3;
        this.f15123R = coroutineScope;
        this.f15124S = uy3Var6;
        this.f15125T = zx3Var;
        this.f15126U = uy3Var7;
        this.f15127V = uy3Var8;
        this.f15128W = uy3Var9;
        this.f15129X = uy3Var10;
        this.f15130Y = uy3Var11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0142 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0196 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r0v27, types: [zt5] */
    /* JADX WARN: Type inference failed for: r0v30, types: [zt5] */
    /* JADX WARN: Type inference failed for: r26v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0143 -> B:10:0x016a). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m8833a(InterfaceC3811vx interfaceC3811vx, fb2 fb2Var, float f, uy3 uy3Var, uy3 uy3Var2, C0092e c0092e, C0092e c0092e2, uy3 uy3Var3, BarConfig.LeftRightWithVerticalOffset leftRightWithVerticalOffset, float f2, float f3, int i, float f4, CoroutineScope coroutineScope, uy3 uy3Var4, zx3 zx3Var, long j, boolean z, Function0 function0, BaseContinuationImpl baseContinuationImpl) {
        FloatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1 floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1;
        int i2;
        fb2 fb2Var2;
        uy3 uy3Var5;
        uy3 uy3Var6;
        C0092e c0092e3;
        C0092e c0092e4;
        uy3 uy3Var7;
        BarConfig.LeftRightWithVerticalOffset leftRightWithVerticalOffset2;
        float f5;
        float f6;
        int i3;
        CoroutineScope coroutineScope2;
        uy3 uy3Var8;
        long j2;
        boolean z2;
        boolean z3;
        Function0 function02;
        FloatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1 floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12;
        CoroutineSingletons coroutineSingletons;
        float f7;
        float f8;
        float f9;
        zx3 zx3Var2;
        uy3 uy3Var9;
        InterfaceC3811vx interfaceC3811vx2;
        float f10;
        Job FloatingBar$lambda$18$13;
        Function0 FloatingBar$lambda$10;
        float f11;
        Object m1142e;
        InterfaceC3811vx interfaceC3811vx3;
        CoroutineSingletons coroutineSingletons2;
        float f12;
        go4 go4Var;
        Function0 FloatingBar$lambda$11;
        Job FloatingBar$lambda$18$snapToEdge;
        long j3;
        float f13;
        float f14;
        Job FloatingBar$lambda$18$132;
        Function0 FloatingBar$lambda$102;
        Iterator it;
        if (baseContinuationImpl instanceof FloatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1) {
            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1 = (FloatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1) baseContinuationImpl;
            int i4 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15051b0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15051b0 = i4 - Integer.MIN_VALUE;
                Object obj = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15050a0;
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.f27361d;
                i2 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15051b0;
                if (i2 != 0) {
                    AbstractC3244b.m14748b(obj);
                    if (z) {
                        FloatingBar$lambda$18$13 = FloatingBarKt.FloatingBar$lambda$18$13(uy3Var);
                        if (FloatingBar$lambda$18$13 != null) {
                            FloatingBar$lambda$18$13.mo15328e(null);
                        }
                        uy3Var5 = uy3Var;
                        uy3Var5.setValue(null);
                        fb2Var2 = fb2Var;
                        fb2Var2.mo22815performHapticFeedbackCdsT49E(23);
                        FloatingBar$lambda$10 = FloatingBarKt.FloatingBar$lambda$10(uy3Var2);
                        FloatingBar$lambda$10.invoke();
                    } else {
                        fb2Var2 = fb2Var;
                        uy3Var5 = uy3Var;
                    }
                    uy3Var6 = uy3Var2;
                    c0092e3 = c0092e;
                    c0092e4 = c0092e2;
                    uy3Var7 = uy3Var3;
                    leftRightWithVerticalOffset2 = leftRightWithVerticalOffset;
                    f5 = f2;
                    f6 = f3;
                    i3 = i;
                    coroutineScope2 = coroutineScope;
                    uy3Var8 = uy3Var4;
                    j2 = j;
                    z2 = z;
                    z3 = z2;
                    function02 = function0;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1;
                    coroutineSingletons = coroutineSingletons3;
                    f7 = 0.0f;
                    f8 = 0.0f;
                    f9 = f;
                    zx3Var2 = zx3Var;
                    uy3Var9 = uy3Var5;
                    interfaceC3811vx2 = interfaceC3811vx;
                    f10 = f4;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15052d = interfaceC3811vx2;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15053e = fb2Var2;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15054i = uy3Var9;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15055v = uy3Var6;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15056w = c0092e3;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15033A = c0092e4;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15034B = uy3Var7;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15035L = leftRightWithVerticalOffset2;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15036M = coroutineScope2;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15037N = uy3Var8;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15038O = zx3Var2;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15039P = function02;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15040Q = f9;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15041R = f5;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15042S = f6;
                    float f15 = f9;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15046W = i3;
                    float f16 = f10;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15043T = f16;
                    zx3 zx3Var3 = zx3Var2;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15048Y = j2;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15049Z = z2;
                    boolean z4 = z3;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15047X = z4 ? 1 : 0;
                    float f17 = f8;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15044U = f17;
                    f11 = f17;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15045V = f7;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15051b0 = 1;
                    m1142e = ((C0349e) interfaceC3811vx2).m1142e(PointerEventPass.f4125e, floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12);
                    interfaceC3811vx3 = interfaceC3811vx2;
                    coroutineSingletons2 = coroutineSingletons;
                    if (m1142e == coroutineSingletons2) {
                    }
                } else {
                    if (i2 != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    float f18 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15045V;
                    float f19 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15044U;
                    ?? r8 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15047X;
                    boolean z5 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15049Z;
                    long j4 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15048Y;
                    float f20 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15043T;
                    int i5 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15046W;
                    float f21 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15042S;
                    float f22 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15041R;
                    float f23 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15040Q;
                    Function0 function03 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15039P;
                    zx3 zx3Var4 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15038O;
                    uy3 uy3Var10 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15037N;
                    CoroutineScope coroutineScope3 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15036M;
                    BarConfig.LeftRightWithVerticalOffset leftRightWithVerticalOffset3 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15035L;
                    ?? r0 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15034B;
                    C0092e c0092e5 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15033A;
                    C0092e c0092e6 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15056w;
                    ?? r02 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15055v;
                    uy3 uy3Var11 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15054i;
                    fb2 fb2Var3 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15053e;
                    InterfaceC3811vx interfaceC3811vx4 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15052d;
                    AbstractC3244b.m14748b(obj);
                    uy3 uy3Var12 = uy3Var10;
                    CoroutineScope coroutineScope4 = coroutineScope3;
                    interfaceC3811vx3 = interfaceC3811vx4;
                    FloatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1 floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$13 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1;
                    CoroutineSingletons coroutineSingletons4 = coroutineSingletons3;
                    Function0 function04 = function03;
                    zx3 zx3Var5 = zx3Var4;
                    f11 = f19;
                    boolean z6 = z5;
                    long j5 = j4;
                    Object obj2 = obj;
                    uy3 uy3Var13 = r0;
                    C0092e c0092e7 = c0092e5;
                    uy3 uy3Var14 = r02;
                    uy3 uy3Var15 = uy3Var11;
                    fb2 fb2Var4 = fb2Var3;
                    boolean z7 = r8;
                    float f24 = f21;
                    BarConfig.LeftRightWithVerticalOffset leftRightWithVerticalOffset4 = leftRightWithVerticalOffset3;
                    C0092e c0092e8 = c0092e6;
                    Iterator it2 = ((bo4) obj2).f7948a.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            f12 = f18;
                            go4Var = null;
                            break;
                        }
                        ?? next = it2.next();
                        it = it2;
                        f12 = f18;
                        if (xe4.m20868g(((go4) next).f19510a, j5)) {
                            go4Var = next;
                            break;
                        }
                        it2 = it;
                        f18 = f12;
                    }
                    go4 go4Var2 = go4Var;
                    if (go4Var2 != null || !go4Var2.f19513d) {
                        if (function04 != null) {
                            function04.invoke();
                        }
                        if (z7) {
                            FloatingBar$lambda$11 = FloatingBarKt.FloatingBar$lambda$11(uy3Var13);
                            FloatingBar$lambda$11.invoke();
                            FloatingBar$lambda$18$snapToEdge = FloatingBarKt.FloatingBar$lambda$18$snapToEdge(c0092e8, c0092e7, leftRightWithVerticalOffset4, f22, f24, i5, f20, fb2Var4, coroutineScope4, uy3Var12, zx3Var5, (r25 & 2048) != 0);
                            uy3Var15.setValue(FloatingBar$lambda$18$snapToEdge);
                        }
                        return Boolean.valueOf(!z7);
                    }
                    if (z7) {
                        j3 = j5;
                        f13 = f12;
                        f14 = f11;
                    } else {
                        long m16520s = me4.m16520s(go4Var2, false);
                        j3 = j5;
                        f14 = Float.intBitsToFloat((int) (m16520s >> 32)) + f11;
                        f13 = Float.intBitsToFloat((int) (m16520s & 4294967295L)) + f12;
                        if ((f13 * f13) + (f14 * f14) > f23 * f23) {
                            FloatingBar$lambda$18$132 = FloatingBarKt.FloatingBar$lambda$18$13(uy3Var15);
                            if (FloatingBar$lambda$18$132 != null) {
                                FloatingBar$lambda$18$132.mo15328e(null);
                            }
                            uy3Var15.setValue(null);
                            fb2Var4.mo22815performHapticFeedbackCdsT49E(23);
                            FloatingBar$lambda$102 = FloatingBarKt.FloatingBar$lambda$10(uy3Var14);
                            FloatingBar$lambda$102.invoke();
                            z3 = true;
                            if (z3) {
                                FloatingBarKt.FloatingBar$lambda$18$applyDragDelta(c0092e8, c0092e7, go4Var2);
                            }
                            InterfaceC3811vx interfaceC3811vx5 = interfaceC3811vx3;
                            f8 = f14;
                            interfaceC3811vx2 = interfaceC3811vx5;
                            zx3Var2 = zx3Var5;
                            fb2Var2 = fb2Var4;
                            uy3Var9 = uy3Var15;
                            c0092e3 = c0092e8;
                            uy3Var7 = uy3Var13;
                            i3 = i5;
                            f5 = f22;
                            f6 = f24;
                            function02 = function04;
                            uy3Var8 = uy3Var12;
                            coroutineSingletons = coroutineSingletons4;
                            f7 = f13;
                            f9 = f23;
                            uy3Var6 = uy3Var14;
                            c0092e4 = c0092e7;
                            f10 = f20;
                            leftRightWithVerticalOffset2 = leftRightWithVerticalOffset4;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$13;
                            coroutineScope2 = coroutineScope4;
                            z2 = z6;
                            j2 = j3;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15052d = interfaceC3811vx2;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15053e = fb2Var2;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15054i = uy3Var9;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15055v = uy3Var6;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15056w = c0092e3;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15033A = c0092e4;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15034B = uy3Var7;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15035L = leftRightWithVerticalOffset2;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15036M = coroutineScope2;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15037N = uy3Var8;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15038O = zx3Var2;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15039P = function02;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15040Q = f9;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15041R = f5;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15042S = f6;
                            float f152 = f9;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15046W = i3;
                            float f162 = f10;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15043T = f162;
                            zx3 zx3Var32 = zx3Var2;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15048Y = j2;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15049Z = z2;
                            boolean z42 = z3;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15047X = z42 ? 1 : 0;
                            float f172 = f8;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15044U = f172;
                            f11 = f172;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15045V = f7;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15051b0 = 1;
                            m1142e = ((C0349e) interfaceC3811vx2).m1142e(PointerEventPass.f4125e, floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12);
                            interfaceC3811vx3 = interfaceC3811vx2;
                            coroutineSingletons2 = coroutineSingletons;
                            if (m1142e == coroutineSingletons2) {
                                return coroutineSingletons2;
                            }
                            zx3Var5 = zx3Var32;
                            coroutineSingletons4 = coroutineSingletons2;
                            f24 = f6;
                            z6 = z2;
                            uy3Var13 = uy3Var7;
                            coroutineScope4 = coroutineScope2;
                            c0092e8 = c0092e3;
                            leftRightWithVerticalOffset4 = leftRightWithVerticalOffset2;
                            uy3Var15 = uy3Var9;
                            c0092e7 = c0092e4;
                            fb2Var4 = fb2Var2;
                            uy3Var14 = uy3Var6;
                            f18 = f7;
                            f23 = f152;
                            uy3Var12 = uy3Var8;
                            f22 = f5;
                            z7 = z42 ? 1 : 0;
                            Function0 function05 = function02;
                            i5 = i3;
                            obj2 = m1142e;
                            j5 = j2;
                            floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$13 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12;
                            function04 = function05;
                            f20 = f162;
                            Iterator it22 = ((bo4) obj2).f7948a.iterator();
                            while (true) {
                                if (it22.hasNext()) {
                                }
                                it22 = it;
                                f18 = f12;
                            }
                            go4 go4Var22 = go4Var;
                            if (go4Var22 != null) {
                            }
                            if (function04 != null) {
                            }
                            if (z7) {
                            }
                            return Boolean.valueOf(!z7);
                        }
                    }
                    z3 = z7;
                    if (z3) {
                    }
                    InterfaceC3811vx interfaceC3811vx52 = interfaceC3811vx3;
                    f8 = f14;
                    interfaceC3811vx2 = interfaceC3811vx52;
                    zx3Var2 = zx3Var5;
                    fb2Var2 = fb2Var4;
                    uy3Var9 = uy3Var15;
                    c0092e3 = c0092e8;
                    uy3Var7 = uy3Var13;
                    i3 = i5;
                    f5 = f22;
                    f6 = f24;
                    function02 = function04;
                    uy3Var8 = uy3Var12;
                    coroutineSingletons = coroutineSingletons4;
                    f7 = f13;
                    f9 = f23;
                    uy3Var6 = uy3Var14;
                    c0092e4 = c0092e7;
                    f10 = f20;
                    leftRightWithVerticalOffset2 = leftRightWithVerticalOffset4;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$13;
                    coroutineScope2 = coroutineScope4;
                    z2 = z6;
                    j2 = j3;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15052d = interfaceC3811vx2;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15053e = fb2Var2;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15054i = uy3Var9;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15055v = uy3Var6;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15056w = c0092e3;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15033A = c0092e4;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15034B = uy3Var7;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15035L = leftRightWithVerticalOffset2;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15036M = coroutineScope2;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15037N = uy3Var8;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15038O = zx3Var2;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15039P = function02;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15040Q = f9;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15041R = f5;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15042S = f6;
                    float f1522 = f9;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15046W = i3;
                    float f1622 = f10;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15043T = f1622;
                    zx3 zx3Var322 = zx3Var2;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15048Y = j2;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15049Z = z2;
                    boolean z422 = z3;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15047X = z422 ? 1 : 0;
                    float f1722 = f8;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15044U = f1722;
                    f11 = f1722;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15045V = f7;
                    floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12.f15051b0 = 1;
                    m1142e = ((C0349e) interfaceC3811vx2).m1142e(PointerEventPass.f4125e, floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$12);
                    interfaceC3811vx3 = interfaceC3811vx2;
                    coroutineSingletons2 = coroutineSingletons;
                    if (m1142e == coroutineSingletons2) {
                    }
                }
            }
        }
        floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1 = new FloatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1(baseContinuationImpl);
        Object obj3 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15050a0;
        CoroutineSingletons coroutineSingletons32 = CoroutineSingletons.f27361d;
        i2 = floatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.f15051b0;
        if (i2 != 0) {
        }
    }

    @Override // androidx.compose.p001ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ko4 ko4Var, nv0 nv0Var) {
        C0350f c0350f = (C0350f) ko4Var;
        c0350f.getClass();
        Object m550b = AbstractC0101n.m550b(ko4Var, new FloatingBarKt$FloatingBar$8$12$1$1(db7.m9205U((C0350f) ko4Var).f4451f0.mo2879b(), this.f15131d, this.f15132e, this.f15133i, db7.m9205U(c0350f).f4451f0.mo2881f(), this.f15134v, this.f15135w, this.f15115A, this.f15116B, this.f15117L, this.f15118M, this.f15119N, this.f15120O, this.f15121P, this.f15122Q, this.f15123R, this.f15124S, this.f15125T, this.f15126U, this.f15127V, this.f15128W, this.f15129X, this.f15130Y, null), nv0Var);
        return m550b == CoroutineSingletons.f27361d ? m550b : Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/C2205b.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.gestures.C0092e;
import com.wispr.p010ui.view.BarConfig;
import kotlin.AbstractC3244b;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.FlowCollector;
import p000.fb2;
import p000.nv0;
import p000.ra0;
import p000.uy3;
import p000.zx3;

/* renamed from: com.wispr.ui.view.b */
/* loaded from: classes3.dex */
public final class C2205b implements FlowCollector {

    /* renamed from: A */
    public /* synthetic */ uy3 f15136A;

    /* renamed from: B */
    public /* synthetic */ zx3 f15137B;

    /* renamed from: d */
    public /* synthetic */ C0092e f15138d;

    /* renamed from: e */
    public /* synthetic */ BarConfig.LeftRightWithVerticalOffset f15139e;

    /* renamed from: i */
    public /* synthetic */ C0092e f15140i;

    /* renamed from: v */
    public /* synthetic */ int f15141v;

    /* renamed from: w */
    public /* synthetic */ fb2 f15142w;

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
    
        if (androidx.compose.foundation.gestures.AbstractC0090c.m499k(r8, r3, r1) != r2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        if (androidx.compose.foundation.gestures.AbstractC0090c.m499k(r8, r3, r1) == r2) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Unit unit, nv0 nv0Var) {
        FloatingBarKt$FloatingBar$8$4$1$1$emit$1 floatingBarKt$FloatingBar$8$4$1$1$emit$1;
        int i;
        int i2 = this.f15141v;
        BarConfig.LeftRightWithVerticalOffset leftRightWithVerticalOffset = this.f15139e;
        if (nv0Var instanceof FloatingBarKt$FloatingBar$8$4$1$1$emit$1) {
            floatingBarKt$FloatingBar$8$4$1$1$emit$1 = (FloatingBarKt$FloatingBar$8$4$1$1$emit$1) nv0Var;
            int i3 = floatingBarKt$FloatingBar$8$4$1$1$emit$1.f15076i;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                floatingBarKt$FloatingBar$8$4$1$1$emit$1.f15076i = i3 - Integer.MIN_VALUE;
                Object obj = floatingBarKt$FloatingBar$8$4$1$1$emit$1.f15074d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = floatingBarKt$FloatingBar$8$4$1$1$emit$1.f15076i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    C0092e c0092e = this.f15138d;
                    XAnchor initialXAnchor = leftRightWithVerticalOffset.getInitialXAnchor();
                    floatingBarKt$FloatingBar$8$4$1$1$emit$1.f15076i = 1;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                        this.f15136A.setValue(leftRightWithVerticalOffset.getInitialXAnchor());
                        FloatingBarKt.FloatingBar$lambda$18$11(this.f15137B, i2);
                        this.f15142w.mo22815performHapticFeedbackCdsT49E(16);
                        return Unit.f27308a;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                C0092e c0092e2 = this.f15140i;
                Integer num = new Integer(i2);
                floatingBarKt$FloatingBar$8$4$1$1$emit$1.f15076i = 2;
            }
        }
        floatingBarKt$FloatingBar$8$4$1$1$emit$1 = new FloatingBarKt$FloatingBar$8$4$1$1$emit$1(this, nv0Var);
        Object obj2 = floatingBarKt$FloatingBar$8$4$1$1$emit$1.f15074d;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = floatingBarKt$FloatingBar$8$4$1$1$emit$1.f15076i;
        if (i != 0) {
        }
        C0092e c0092e22 = this.f15140i;
        Integer num2 = new Integer(i2);
        floatingBarKt$FloatingBar$8$4$1$1$emit$1.f15076i = 2;
    }
}

// ===== FILE: com/wispr/p010ui/view/ComposableSingletons$PermissionItemKt.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.av3;
import p000.do0;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.ol0;
import p000.ql0;
import p000.vo0;
import p000.xu3;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$PermissionItemKt {
    public static final ComposableSingletons$PermissionItemKt INSTANCE = new ComposableSingletons$PermissionItemKt();
    private static Function2<yo0, Integer, Unit> lambda$236973611 = new C0303a(false, 236973611, new do0(13));

    /* renamed from: lambda$-2034388898, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45054lambda$2034388898 = new C0303a(false, -2034388898, new do0(14));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_236973611$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2034388898$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            av3 m639r = AbstractC0119b.m639r(xu3.f42743d, 0.0f, DpSize.INSTANCE.m22718getXxxLargeD9Ej5fM(), 0.0f, 13);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41613e, g26.f18686T, gp0Var, 6);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m639r);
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
            h76.m12055d("Please provide mic permission.", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getDefaultTextStyle(), gp0Var, 6, 0, 131070);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-2034388898$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22890getLambda$2034388898$ui() {
        return f45054lambda$2034388898;
    }

    public final Function2<yo0, Integer, Unit> getLambda$236973611$ui() {
        return lambda$236973611;
    }
}

// ===== FILE: com/wispr/p010ui/view/ComposableSingletons$RoundedBorderSquareKt.java =====
package com.wispr.p010ui.view;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.C1803R;
import com.wispr.p010ui.onboarding.composable.OnboardingStartedFallbackComposableKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.do0;
import p000.gp0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$RoundedBorderSquareKt {
    public static final ComposableSingletons$RoundedBorderSquareKt INSTANCE = new ComposableSingletons$RoundedBorderSquareKt();

    /* renamed from: lambda$-670635337, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45055lambda$670635337 = new C0303a(false, -670635337, new do0(20));
    private static Function2<yo0, Integer, Unit> lambda$1330584825 = new C0303a(false, 1330584825, new do0(21));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1330584825$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            OnboardingStartedFallbackComposableKt.OnboardingStartedFallbackComposable(gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__670635337$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            IconifiedInstructionParagraphKt.IconifiedInstructionParagraph(null, C1803R.drawable.ic_tap, "Tap in any text field", "Flow appears automatically", null, 0, gp0Var, 3456, 49);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-670635337$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22891getLambda$670635337$ui() {
        return f45055lambda$670635337;
    }

    public final Function2<yo0, Integer, Unit> getLambda$1330584825$ui() {
        return lambda$1330584825;
    }
}

// ===== FILE: com/wispr/p010ui/view/ComposableSingletons$TopBarBackNavIconKt.java =====
package com.wispr.p010ui.view;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ColorKt;
import com.wispr.p010ui.C1966R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.gp0;
import p000.io0;
import p000.nf4;
import p000.qj2;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$TopBarBackNavIconKt {
    public static final ComposableSingletons$TopBarBackNavIconKt INSTANCE = new ComposableSingletons$TopBarBackNavIconKt();

    /* renamed from: lambda$-1449087236, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45056lambda$1449087236 = new C0303a(false, -1449087236, new io0(2));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1449087236$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            qj2.m18301b(nf4.m16963r(C1966R.drawable.ic_arrow_back, gp0Var, 0), "Back", null, ColorKt.getNeutral900(), gp0Var, 56, 4);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1449087236$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22892getLambda$1449087236$ui() {
        return f45056lambda$1449087236;
    }
}

// ===== FILE: com/wispr/p010ui/view/ErrorCard.java =====
package com.wispr.p010ui.view;

import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.C2443hi;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\f\r\u000eB/\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/ui/view/ErrorCard;", "Lcom/wispr/ui/view/ActionCard;", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lkotlin/Function0;", "", "onButtonClick", "<init>", "(Lhi;Lhi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "MicPermissionErrorMissingCard", "OnScreenPermissionMissingErrorCard", "AccessibilityPermissionMissingErrorCard", "Lcom/wispr/ui/view/ErrorCard$AccessibilityPermissionMissingErrorCard;", "Lcom/wispr/ui/view/ErrorCard$MicPermissionErrorMissingCard;", "Lcom/wispr/ui/view/ErrorCard$OnScreenPermissionMissingErrorCard;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public abstract class ErrorCard extends ActionCard {
    public static final int $stable = 8;

    @Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/view/ErrorCard$AccessibilityPermissionMissingErrorCard;", "Lcom/wispr/ui/view/ErrorCard;", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lkotlin/Function0;", "", "onButtonClick", "<init>", "(Lhi;Lhi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class AccessibilityPermissionMissingErrorCard extends ErrorCard {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccessibilityPermissionMissingErrorCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0<Unit> function0) {
            super(c2443hi, c2443hi2, str, function0, null);
            c2443hi.getClass();
            c2443hi2.getClass();
            str.getClass();
            function0.getClass();
        }
    }

    @Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/view/ErrorCard$MicPermissionErrorMissingCard;", "Lcom/wispr/ui/view/ErrorCard;", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lkotlin/Function0;", "", "onButtonClick", "<init>", "(Lhi;Lhi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class MicPermissionErrorMissingCard extends ErrorCard {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MicPermissionErrorMissingCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0<Unit> function0) {
            super(c2443hi, c2443hi2, str, function0, null);
            c2443hi.getClass();
            c2443hi2.getClass();
            str.getClass();
            function0.getClass();
        }
    }

    @Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/view/ErrorCard$OnScreenPermissionMissingErrorCard;", "Lcom/wispr/ui/view/ErrorCard;", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lkotlin/Function0;", "", "onButtonClick", "<init>", "(Lhi;Lhi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class OnScreenPermissionMissingErrorCard extends ErrorCard {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnScreenPermissionMissingErrorCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0<Unit> function0) {
            super(c2443hi, c2443hi2, str, function0, null);
            c2443hi.getClass();
            c2443hi2.getClass();
            str.getClass();
            function0.getClass();
        }
    }

    private ErrorCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0<Unit> function0) {
        super(c2443hi, c2443hi2, str, function0, null, null, null, null, null, 0.0f, 1008, null);
    }

    public /* synthetic */ ErrorCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2443hi, c2443hi2, str, function0);
    }
}

// ===== FILE: com/wispr/p010ui/view/ErrorCardComposableKt.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.semantics.AbstractC0443f;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.CardDismiss;
import com.wispr.design.components.CardDismissButtonKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.protection.BatteryPermissionCoordinator;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C2280ei;
import p000.C2443hi;
import p000.a36;
import p000.av3;
import p000.b22;
import p000.b50;
import p000.c86;
import p000.cd4;
import p000.db0;
import p000.e95;
import p000.ec4;
import p000.en1;
import p000.fn1;
import p000.g26;
import p000.gj4;
import p000.gn1;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.hn1;
import p000.in1;
import p000.lg5;
import p000.nf4;
import p000.nx3;
import p000.ol0;
import p000.ow2;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.qy0;
import p000.rg5;
import p000.t05;
import p000.tf6;
import p000.uy0;
import p000.vo0;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\u001a\u0091\u0001\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u000f\u0010\u001f\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u000f\u0010!\u001a\u00020\u0016H\u0003¢\u0006\u0004\b!\u0010 \u001a\u000f\u0010\"\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\"\u0010 \u001a\u000f\u0010#\u001a\u00020\u0016H\u0003¢\u0006\u0004\b#\u0010 \u001a\u000f\u0010$\u001a\u00020\u0016H\u0003¢\u0006\u0004\b$\u0010 \"\u0014\u0010%\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, m14736d2 = {"Lav3;", "modifier", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lwk0;", "bgColor", "Lc86;", "titleStyle", "Lb22;", "titleFontWeight", "descriptionStyle", "buttonTextStyle", "Lcd4;", "contentPadding", "Lbf1;", "outerHorizontalPadding", "Lcom/wispr/design/components/CardDismiss;", "dismiss", "Lkotlin/Function0;", "", "onButtonClick", "ErrorCardComposable-SP1uraA", "(Lav3;Lhi;Lhi;Ljava/lang/String;JLc86;Lb22;Lc86;Lc86;Lcd4;FLcom/wispr/design/components/CardDismiss;Lkotlin/jvm/functions/Function0;Lyo0;III)V", "ErrorCardComposable", "", "isDismissible", "ErrorCardPreviewContent", "(Ljava/lang/String;ZLyo0;I)V", "ErrorCardDismissiblePreview", "(Lyo0;I)V", "ErrorCardDismissibleLongTitlePreview", "ErrorCardLongTitlePreview", "ErrorCardFontScalePreview", "ErrorCardPreview", "LONG_PREVIEW_TITLE", "Ljava/lang/String;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ErrorCardComposableKt {
    private static final String LONG_PREVIEW_TITLE = "Flow can't insert text into this app right now";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0190  */
    /* renamed from: ErrorCardComposable-SP1uraA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m22893ErrorCardComposableSP1uraA(av3 av3Var, C2443hi c2443hi, C2443hi c2443hi2, String str, long j, c86 c86Var, b22 b22Var, c86 c86Var2, c86 c86Var3, cd4 cd4Var, float f, CardDismiss cardDismiss, Function0<Unit> function0, yo0 yo0Var, int i, int i2, int i3) {
        av3 av3Var2;
        int i4;
        long j2;
        c86 c86Var4;
        b22 b22Var2;
        c86 c86Var5;
        int i5;
        int i6;
        int i7;
        C2443hi c2443hi3;
        String str2;
        int i8;
        c86 c86Var6;
        cd4 cd4Var2;
        float f2;
        CardDismiss cardDismiss2;
        t05 m11860u;
        c86 c86Var7;
        c86 c86Var8;
        int i9;
        cd4 cd4Var3;
        float f3;
        float f4;
        av3 av3Var3;
        CardDismiss cardDismiss3;
        c86 c86Var9;
        int i10;
        c86 c86Var10;
        int i11;
        long j3;
        boolean z;
        av3 av3Var4;
        int i12;
        int i13;
        int i14;
        int i15;
        Function0<Unit> function02 = function0;
        c2443hi.getClass();
        c2443hi2.getClass();
        str.getClass();
        function02.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-91905626);
        int i16 = i3 & 1;
        if (i16 != 0) {
            i4 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i4 = (gp0Var.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= gp0Var.m11832f(c2443hi) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= gp0Var.m11832f(c2443hi2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= gp0Var.m11832f(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            j2 = j;
            i4 |= ((i3 & 16) == 0 && gp0Var.m11830e(j2)) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        } else {
            j2 = j;
        }
        if ((i & 196608) == 0) {
            c86Var4 = c86Var;
            i4 |= ((i3 & 32) == 0 && gp0Var.m11832f(c86Var4)) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        } else {
            c86Var4 = c86Var;
        }
        int i17 = i3 & 64;
        if (i17 != 0) {
            i4 |= 1572864;
            b22Var2 = b22Var;
        } else {
            b22Var2 = b22Var;
            if ((i & 1572864) == 0) {
                i4 |= gp0Var.m11832f(b22Var2) ? 1048576 : 524288;
            }
        }
        if ((i & 12582912) == 0) {
            if ((i3 & 128) == 0) {
                c86Var5 = c86Var2;
                if (gp0Var.m11832f(c86Var5)) {
                    i15 = 8388608;
                    i4 |= i15;
                }
            } else {
                c86Var5 = c86Var2;
            }
            i15 = 4194304;
            i4 |= i15;
        } else {
            c86Var5 = c86Var2;
        }
        if ((i & 100663296) == 0) {
            if ((i3 & y13.f42929j) == 0 && gp0Var.m11832f(c86Var3)) {
                i14 = 67108864;
                i4 |= i14;
            }
            i14 = 33554432;
            i4 |= i14;
        }
        if ((i & WordLimitSheetLaunch.FLAGS) == 0) {
            if ((i3 & 512) == 0 && gp0Var.m11832f(cd4Var)) {
                i13 = 536870912;
                i4 |= i13;
            }
            i13 = BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
            i4 |= i13;
        }
        if ((i2 & 6) == 0) {
            if ((i3 & 1024) == 0 && gp0Var.m11826c(f)) {
                i12 = 4;
                i5 = i2 | i12;
            }
            i12 = 2;
            i5 = i2 | i12;
        } else {
            i5 = i2;
        }
        int i18 = i3 & 2048;
        if (i18 != 0) {
            i5 |= 48;
        } else if ((i2 & 48) == 0) {
            i6 = i18;
            i5 |= gp0Var.m11832f(cardDismiss) ? 32 : 16;
            if ((i2 & 384) == 0) {
                i5 |= gp0Var.m11836h(function02) ? 256 : 128;
            }
            i7 = i5;
            if (gp0Var.m11817V(i4 & 1, (i4 & 306783379) == 306783378 || (i7 & 147) != 146)) {
                c2443hi3 = c2443hi2;
                str2 = str;
                i8 = 0;
                gp0Var.m11820Y();
                c86Var6 = c86Var3;
                cd4Var2 = cd4Var;
                f2 = f;
                cardDismiss2 = cardDismiss;
            } else {
                gp0Var.m11823a0();
                int i19 = i & 1;
                xu3 xu3Var = xu3.f42743d;
                if (i19 == 0 || gp0Var.m11801C()) {
                    if (i16 != 0) {
                        av3Var2 = xu3Var;
                    }
                    if ((i3 & 16) != 0) {
                        j2 = ColorKt.getErrorCardBackground();
                        i4 &= -57345;
                    }
                    if ((i3 & 32) != 0) {
                        c86Var7 = TypeKt.getLargeTextStyle();
                        i4 &= -458753;
                    } else {
                        c86Var7 = c86Var4;
                    }
                    b22 b22Var3 = i17 != 0 ? b22.f7395O : b22Var2;
                    if ((i3 & 128) != 0) {
                        c86Var5 = TypeKt.getDefaultTextStyle();
                        i4 &= -29360129;
                    }
                    if ((i3 & y13.f42929j) != 0) {
                        c86Var8 = TypeKt.getDefaultTextStyle();
                        i4 &= -234881025;
                    } else {
                        c86Var8 = c86Var3;
                    }
                    if ((i3 & 512) != 0) {
                        i9 = i7;
                        cd4Var3 = qa7.m18216b(DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2);
                        i4 &= -1879048193;
                    } else {
                        i9 = i7;
                        cd4Var3 = cd4Var;
                    }
                    if ((i3 & 1024) != 0) {
                        f3 = DpSize.INSTANCE.m22707getExtraSmallD9Ej5fM();
                        i9 &= -15;
                    } else {
                        f3 = f;
                    }
                    if (i6 != 0) {
                        cardDismiss3 = null;
                        av3 av3Var5 = av3Var2;
                        f4 = f3;
                        av3Var3 = av3Var5;
                    } else {
                        av3 av3Var6 = av3Var2;
                        f4 = f3;
                        av3Var3 = av3Var6;
                        cardDismiss3 = cardDismiss;
                    }
                    c86Var9 = c86Var5;
                    i10 = i4;
                    c86Var10 = c86Var8;
                    i11 = i9;
                    b22Var2 = b22Var3;
                    j3 = j2;
                } else {
                    gp0Var.m11820Y();
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                    }
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                    }
                    if ((i3 & 128) != 0) {
                        i4 &= -29360129;
                    }
                    if ((i3 & y13.f42929j) != 0) {
                        i4 &= -234881025;
                    }
                    if ((i3 & 512) != 0) {
                        i4 &= -1879048193;
                    }
                    if ((i3 & 1024) != 0) {
                        i7 &= -15;
                    }
                    c86Var10 = c86Var3;
                    cd4Var3 = cd4Var;
                    cardDismiss3 = cardDismiss;
                    i11 = i7;
                    c86Var7 = c86Var4;
                    c86Var9 = c86Var5;
                    av3Var3 = av3Var2;
                    i10 = i4;
                    j3 = j2;
                    f4 = f;
                }
                gp0Var.m11856r();
                e95 defaultLargeRoundedCornerShape = ThemeKt.getDefaultLargeRoundedCornerShape();
                av3 m17272q = nx3.m17272q(nx3.m17278w(qa7.m18209S(AbstractC0119b.m626e(av3Var3, 1.0f), f4, 0.0f, 2), defaultLargeRoundedCornerShape), j3, defaultLargeRoundedCornerShape);
                if (cardDismiss3 != null) {
                    gp0Var.m11831e0(1873039563);
                    Object m11815Q = gp0Var.m11815Q();
                    if (m11815Q == xo0.f42596a) {
                        z = false;
                        m11815Q = new in1(0 == true ? 1 : 0);
                        gp0Var.m11851o0(m11815Q);
                    } else {
                        z = false;
                    }
                    av3Var4 = lg5.m16097c(xu3Var, z, (Function1) m11815Q);
                    gp0Var.m11854q(z);
                } else {
                    z = false;
                    gp0Var.m11831e0(1873040910);
                    gp0Var.m11854q(false);
                    av3Var4 = xu3Var;
                }
                av3 then = m17272q.then(av3Var4);
                qn3 m20769d = x40.m20769d(g26.f18716v, z);
                int hashCode = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l = gp0Var.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var, then);
                vo0.f40536a.getClass();
                Function0 function03 = C0370d.f4407b;
                gp0Var.m11839i0();
                av3 av3Var7 = av3Var3;
                if (gp0Var.f19554S) {
                    gp0Var.m11842k(function03);
                } else {
                    gp0Var.m11857r0();
                }
                Function2 function2 = C0370d.f4412g;
                ha4.m12129z(gp0Var, m20769d, function2);
                Function2 function22 = C0370d.f4411f;
                ha4.m12129z(gp0Var, m11844l, function22);
                Integer valueOf = Integer.valueOf(hashCode);
                Function2 function23 = C0370d.f4415j;
                ha4.m12122s(gp0Var, valueOf, function23);
                Function1 function1 = C0370d.f4416k;
                ha4.m12126w(gp0Var, function1);
                Function2 function24 = C0370d.f4409d;
                ha4.m12129z(gp0Var, m1010d, function24);
                av3 m18206P = qa7.m18206P(AbstractC0119b.m628g(AbstractC0119b.m626e(xu3Var, 1.0f), DimenKt.getInsightsCardHeight()), cd4Var3);
                cd4 cd4Var4 = cd4Var3;
                long j4 = j3;
                ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41613e, g26.f18687U, gp0Var, 54);
                int hashCode2 = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l2 = gp0Var.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m18206P);
                gp0Var.m11839i0();
                if (gp0Var.f19554S) {
                    gp0Var.m11842k(function03);
                } else {
                    gp0Var.m11857r0();
                }
                ha4.m12129z(gp0Var, m17638a, function2);
                ha4.m12129z(gp0Var, m11844l2, function22);
                db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function1);
                ha4.m12129z(gp0Var, m1010d2, function24);
                int i20 = i10 >> 3;
                float f5 = f4;
                b22 b22Var4 = b22Var2;
                CardDismiss cardDismiss4 = cardDismiss3;
                c86 c86Var11 = c86Var9;
                c86 c86Var12 = c86Var7;
                h76.m12056e(c2443hi, qa7.m18209S(xu3Var, cardDismiss3 != null ? DpSize.INSTANCE.m22716getXxLargeD9Ej5fM() : 0.0f, 0.0f, 2), ColorKt.getM3Gray(), ow2.m17766b0(c86Var7.f8530a.f25029b), 0L, b22Var4, 0L, a36.m68a(3), 0L, 0, false, 1, 0, null, null, c86Var12, gp0Var, (i20 & 14) | (i10 & 3670016), ((i10 << 9) & 234881024) | 24576, 244656);
                DpSize dpSize = DpSize.INSTANCE;
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                h76.m12056e(c2443hi2, ColumnScopeInstance.f2043a.m621c(xu3Var, 1.0f, false), ColorKt.getM3Gray(), ow2.m17766b0(c86Var11.f8530a.f25029b), 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, null, c86Var11, gp0Var, (i10 >> 6) & 14, (i10 << 3) & 234881024, 261104);
                c2443hi3 = c2443hi2;
                gp0Var = gp0Var;
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
                av3 maxWidth360dp = ModifierExtensionKt.maxWidth360dp(xu3Var);
                int i21 = (i20 & 896) | ((i10 >> 12) & 57344) | (458752 & (i11 << 9));
                str2 = str;
                c86Var6 = c86Var10;
                ButtonComponentsKt.m22738TertiaryButtonKgUXRuw(maxWidth360dp, false, str2, 0L, c86Var6, function0, gp0Var, i21, 10);
                function02 = function0;
                gp0Var.m11854q(true);
                if (cardDismiss4 != null) {
                    gp0Var.m11831e0(-2142697511);
                    i8 = 0;
                    CardDismissButtonKt.CardDismissButton(cardDismiss4, b50.f7459a.mo85a(xu3Var, g26.f18673A), gp0Var, (i11 >> 3) & 14, 0);
                    gp0Var.m11854q(false);
                } else {
                    i8 = 0;
                    gp0Var.m11831e0(-2142596606);
                    gp0Var.m11854q(false);
                }
                gp0Var.m11854q(true);
                cardDismiss2 = cardDismiss4;
                c86Var5 = c86Var11;
                j2 = j4;
                av3Var2 = av3Var7;
                f2 = f5;
                cd4Var2 = cd4Var4;
                c86Var4 = c86Var12;
                b22Var2 = b22Var4;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                en1 en1Var = new en1(i8);
                en1Var.f17162e = av3Var2;
                en1Var.f17163i = c2443hi;
                en1Var.f17164v = c2443hi3;
                en1Var.f17165w = str2;
                en1Var.f17149A = j2;
                en1Var.f17150B = c86Var4;
                en1Var.f17151L = b22Var2;
                en1Var.f17152M = c86Var5;
                en1Var.f17153N = c86Var6;
                en1Var.f17154O = cd4Var2;
                en1Var.f17155P = f2;
                en1Var.f17156Q = cardDismiss2;
                en1Var.f17157R = function02;
                en1Var.f17158S = i;
                en1Var.f17159T = i2;
                en1Var.f17160U = i3;
                VarHandle.storeStoreFence();
                m11860u.f38135d = en1Var;
                return;
            }
            return;
        }
        i6 = i18;
        if ((i2 & 384) == 0) {
        }
        i7 = i5;
        if (gp0Var.m11817V(i4 & 1, (i4 & 306783379) == 306783378 || (i7 & 147) != 146)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorCardComposable_SP1uraA$lambda$0$0(rg5 rg5Var) {
        rg5Var.getClass();
        AbstractC0443f.m1536p(rg5Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorCardComposable_SP1uraA$lambda$2(av3 av3Var, C2443hi c2443hi, C2443hi c2443hi2, String str, long j, c86 c86Var, b22 b22Var, c86 c86Var2, c86 c86Var3, cd4 cd4Var, float f, CardDismiss cardDismiss, Function0 function0, int i, int i2, int i3, yo0 yo0Var, int i4) {
        m22893ErrorCardComposableSP1uraA(av3Var, c2443hi, c2443hi2, str, j, c86Var, b22Var, c86Var2, c86Var3, cd4Var, f, cardDismiss, function0, yo0Var, ec4.m9957S(i | 1), ec4.m9957S(i2), i3);
        return Unit.f27308a;
    }

    private static final void ErrorCardDismissibleLongTitlePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1986569838);
        int i2 = 0;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ErrorCardPreviewContent(LONG_PREVIEW_TITLE, true, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(i2);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorCardDismissibleLongTitlePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        ErrorCardDismissibleLongTitlePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ErrorCardDismissiblePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-2049280922);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ErrorCardPreviewContent("Flow can't insert text", true, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(27);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorCardDismissiblePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        ErrorCardDismissiblePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ErrorCardFontScalePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-747207001);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ErrorCardPreviewContent("Flow can't insert text", false, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(26);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorCardFontScalePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        ErrorCardFontScalePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ErrorCardLongTitlePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1150318470);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ErrorCardPreviewContent(LONG_PREVIEW_TITLE, false, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(29);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorCardLongTitlePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        ErrorCardLongTitlePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ErrorCardPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1020884914);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            StringBuilder sb = new StringBuilder(16);
            ArrayList m11493o = AbstractC2387g.m11493o();
            String m9164n = db0.m9164n(sb, "Flow can't insert text");
            ArrayList arrayList = new ArrayList(m11493o.size());
            int size = m11493o.size();
            for (int i2 = 0; i2 < size; i2 = AbstractC2387g.m11479a(sb, (C2280ei) m11493o.get(i2), arrayList, i2, 1)) {
            }
            C2443hi c2443hi = new C2443hi(m9164n, arrayList);
            StringBuilder sb2 = new StringBuilder(16);
            ArrayList m11493o2 = AbstractC2387g.m11493o();
            String m9164n2 = db0.m9164n(sb2, "Turn on accessibility for Flow in Settings so that Flow can insert the transcribed text");
            ArrayList arrayList2 = new ArrayList(m11493o2.size());
            int size2 = m11493o2.size();
            for (int i3 = 0; i3 < size2; i3 = AbstractC2387g.m11479a(sb2, (C2280ei) m11493o2.get(i3), arrayList2, i3, 1)) {
            }
            C2443hi c2443hi2 = new C2443hi(m9164n2, arrayList2);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new qy0(29);
                gp0Var.m11851o0(m11815Q);
            }
            m22893ErrorCardComposableSP1uraA(null, c2443hi, c2443hi2, "Open Settings", 0L, null, null, null, null, null, 0.0f, null, (Function0) m11815Q, gp0Var, 3072, 384, 4081);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(28);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorCardPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        ErrorCardPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ErrorCardPreviewContent(String str, boolean z, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        int i3;
        CardDismiss cardDismiss;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-1962747330);
        if ((i & 6) == 0) {
            i2 = i | (gp0Var2.m11832f(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var2.m11834g(z) ? 32 : 16;
        }
        int i4 = 1;
        int i5 = 0;
        if (gp0Var2.m11817V(i2 & 1, (i2 & 19) != 18)) {
            C2443hi c2443hi = new C2443hi(str);
            C2443hi c2443hi2 = new C2443hi("Turn on accessibility for Flow in Settings so it can insert transcribed text");
            tf6 tf6Var = xo0.f42596a;
            if (z) {
                gp0Var2.m11831e0(-709530633);
                Object m11815Q = gp0Var2.m11815Q();
                if (m11815Q == tf6Var) {
                    m11815Q = new fn1(i5);
                    gp0Var2.m11851o0(m11815Q);
                }
                cardDismiss = new CardDismiss("Dismiss", (Function0) m11815Q);
                gp0Var2.m11854q(false);
            } else {
                gp0Var2.m11831e0(-520583041);
                gp0Var2.m11854q(false);
                cardDismiss = null;
            }
            CardDismiss cardDismiss2 = cardDismiss;
            Object m11815Q2 = gp0Var2.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new fn1(i4);
                gp0Var2.m11851o0(m11815Q2);
            }
            gp0Var = gp0Var2;
            i3 = 0;
            m22893ErrorCardComposableSP1uraA(null, c2443hi, c2443hi2, "Open Settings", 0L, null, null, null, null, null, 0.0f, cardDismiss2, (Function0) m11815Q2, gp0Var, 3456, 384, 2033);
        } else {
            gp0Var = gp0Var2;
            i3 = 0;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            gn1 gn1Var = new gn1(i3);
            gn1Var.f19486e = str;
            gn1Var.f19487i = z;
            gn1Var.f19488v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = gn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorCardPreviewContent$lambda$2(String str, boolean z, int i, yo0 yo0Var, int i2) {
        ErrorCardPreviewContent(str, z, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/ExitDialogKt.java =====
package com.wispr.p010ui.view;

import com.wispr.design.components.ConfirmationDialogKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.C3620r6;
import p000.ec4;
import p000.fn1;
import p000.gp0;
import p000.hn1;
import p000.t05;
import p000.tf6;
import p000.xo0;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a+\u0010\u0004\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u000f\u0010\u0006\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lkotlin/Function0;", "", "onDismiss", "onConfirmExit", "ExitSetupDialog", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "ExitDialogPreview", "(Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ExitDialogKt {
    private static final void ExitDialogPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-576915585);
        int i2 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new fn1(2);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new fn1(3);
                gp0Var.m11851o0(m11815Q2);
            }
            ExitSetupDialog(function0, (Function0) m11815Q2, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(i2);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExitDialogPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        ExitDialogPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void ExitSetupDialog(Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i) {
        int i2;
        Function0<Unit> function03;
        Function0<Unit> function04;
        function0.getClass();
        function02.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(480793312);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11836h(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function02) ? 32 : 16;
        }
        int i3 = 1;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            int i4 = i2 << 12;
            function03 = function0;
            function04 = function02;
            ConfirmationDialogKt.ConfirmationDialog("Are you sure you want to exit?", null, "Yes", "No", function03, function04, gp0Var, (57344 & i4) | 3462 | (i4 & 458752), 2);
        } else {
            function03 = function0;
            function04 = function02;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3620r6 c3620r6 = new C3620r6(i3);
            c3620r6.f36140e = function03;
            c3620r6.f36141i = function04;
            c3620r6.f36142v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3620r6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExitSetupDialog$lambda$0(Function0 function0, Function0 function02, int i, yo0 yo0Var, int i2) {
        ExitSetupDialog(function0, function02, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/FloatingBarKt$FloatingBar$8$1$1$preDrawCb$1.java =====
package com.wispr.p010ui.view;

import android.view.View;
import android.view.ViewTreeObserver;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$BooleanRef;
import p000.st4;

@Metadata(m14735d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m14736d2 = {"com/wispr/ui/view/FloatingBarKt$FloatingBar$8$1$1$preDrawCb$1", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "onPreDraw", "", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class FloatingBarKt$FloatingBar$8$1$1$preDrawCb$1 implements ViewTreeObserver.OnPreDrawListener {
    final /* synthetic */ Ref$BooleanRef $confirmScheduled;
    final /* synthetic */ FlowBubbleUseCaseImpl.VisibilityEpoch $epoch;
    final /* synthetic */ FlowBubbleUseCaseImpl $useCase;
    final /* synthetic */ View $view;

    public FloatingBarKt$FloatingBar$8$1$1$preDrawCb$1(Ref$BooleanRef ref$BooleanRef, View view, FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, FlowBubbleUseCaseImpl.VisibilityEpoch visibilityEpoch) {
        this.$confirmScheduled = ref$BooleanRef;
        this.$view = view;
        this.$useCase = flowBubbleUseCaseImpl;
        this.$epoch = visibilityEpoch;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPreDraw$lambda$0(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, FlowBubbleUseCaseImpl.VisibilityEpoch visibilityEpoch) {
        flowBubbleUseCaseImpl.notifyRenderConfirmed(visibilityEpoch.getId());
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        Ref$BooleanRef ref$BooleanRef = this.$confirmScheduled;
        if (!ref$BooleanRef.f27384d) {
            ref$BooleanRef.f27384d = true;
            ViewTreeObserver viewTreeObserver = this.$view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
                FlowBubbleUseCaseImpl flowBubbleUseCaseImpl = this.$useCase;
                FlowBubbleUseCaseImpl.VisibilityEpoch visibilityEpoch = this.$epoch;
                st4 st4Var = new st4(25);
                st4Var.f37922i = flowBubbleUseCaseImpl;
                st4Var.f37921e = visibilityEpoch;
                VarHandle.storeStoreFence();
                viewTreeObserver.registerFrameCommitCallback(st4Var);
            }
        }
        return true;
    }
}

// ===== FILE: com/wispr/p010ui/view/FloatingBarKt$FloatingBar$8$12$1$1$classification$1.java =====
package com.wispr.p010ui.view;

import androidx.compose.p001ui.input.pointer.C0349e;
import androidx.compose.p001ui.input.pointer.PointerEventPass;
import java.util.Iterator;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import p000.InterfaceC3811vx;
import p000.bo4;
import p000.go4;
import p000.me4;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.xe4;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m14736d2 = {"Lvx;", "", "<anonymous>", "(Lvx;)Ljava/lang/Object;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.view.FloatingBarKt$FloatingBar$8$12$1$1$classification$1", m19201f = "FloatingBar.kt", m19202l = {679}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
final class FloatingBarKt$FloatingBar$8$12$1$1$classification$1 extends RestrictedSuspendLambda implements Function2<InterfaceC3811vx, nv0<? super Object>, Object> {

    /* renamed from: A */
    public final /* synthetic */ long f15027A;

    /* renamed from: d */
    public int f15028d;

    /* renamed from: e */
    public /* synthetic */ Object f15029e;

    /* renamed from: i */
    public final /* synthetic */ Ref$FloatRef f15030i;

    /* renamed from: v */
    public final /* synthetic */ Ref$FloatRef f15031v;

    /* renamed from: w */
    public final /* synthetic */ float f15032w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingBarKt$FloatingBar$8$12$1$1$classification$1(Ref$FloatRef ref$FloatRef, Ref$FloatRef ref$FloatRef2, float f, long j, nv0 nv0Var) {
        super(2, nv0Var);
        this.f15030i = ref$FloatRef;
        this.f15031v = ref$FloatRef2;
        this.f15032w = f;
        this.f15027A = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        FloatingBarKt$FloatingBar$8$12$1$1$classification$1 floatingBarKt$FloatingBar$8$12$1$1$classification$1 = new FloatingBarKt$FloatingBar$8$12$1$1$classification$1(this.f15030i, this.f15031v, this.f15032w, this.f15027A, nv0Var);
        floatingBarKt$FloatingBar$8$12$1$1$classification$1.f15029e = obj;
        return floatingBarKt$FloatingBar$8$12$1$1$classification$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingBarKt$FloatingBar$8$12$1$1$classification$1) create((InterfaceC3811vx) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0025 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0023 -> B:5:0x0026). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Object obj2;
        go4 go4Var;
        InterfaceC3811vx interfaceC3811vx = (InterfaceC3811vx) this.f15029e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f15028d;
        if (i != 0) {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            it = ((bo4) obj).f7948a.iterator();
            while (true) {
                if (it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                if (xe4.m20868g(((go4) obj2).f19510a, this.f15027A)) {
                    break;
                }
            }
            go4Var = (go4) obj2;
            if (go4Var == null && go4Var.f19513d) {
                long m16520s = me4.m16520s(go4Var, false);
                Ref$FloatRef ref$FloatRef = this.f15030i;
                ref$FloatRef.f27385d = Float.intBitsToFloat((int) (m16520s >> 32)) + ref$FloatRef.f27385d;
                Ref$FloatRef ref$FloatRef2 = this.f15031v;
                float intBitsToFloat = Float.intBitsToFloat((int) (m16520s & 4294967295L)) + ref$FloatRef2.f27385d;
                ref$FloatRef2.f27385d = intBitsToFloat;
                float f = ref$FloatRef.f27385d;
                float f2 = (intBitsToFloat * intBitsToFloat) + (f * f);
                float f3 = this.f15032w;
                if (f2 > f3 * f3) {
                    go4Var.m11794a();
                    return GestureClassification.f15113e;
                }
                this.f15029e = interfaceC3811vx;
                this.f15028d = 1;
                obj = ((C0349e) interfaceC3811vx).m1142e(PointerEventPass.f4125e, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                it = ((bo4) obj).f7948a.iterator();
                while (true) {
                    if (it.hasNext()) {
                    }
                }
                go4Var = (go4) obj2;
                if (go4Var == null) {
                    return GestureClassification.f15112d;
                }
                long m16520s2 = me4.m16520s(go4Var, false);
                Ref$FloatRef ref$FloatRef3 = this.f15030i;
                ref$FloatRef3.f27385d = Float.intBitsToFloat((int) (m16520s2 >> 32)) + ref$FloatRef3.f27385d;
                Ref$FloatRef ref$FloatRef22 = this.f15031v;
                float intBitsToFloat2 = Float.intBitsToFloat((int) (m16520s2 & 4294967295L)) + ref$FloatRef22.f27385d;
                ref$FloatRef22.f27385d = intBitsToFloat2;
                float f4 = ref$FloatRef3.f27385d;
                float f22 = (intBitsToFloat2 * intBitsToFloat2) + (f4 * f4);
                float f32 = this.f15032w;
                if (f22 > f32 * f32) {
                }
                this.f15029e = interfaceC3811vx;
                this.f15028d = 1;
                obj = ((C0349e) interfaceC3811vx).m1142e(PointerEventPass.f4125e, this);
                if (obj == coroutineSingletons) {
                }
                it = ((bo4) obj).f7948a.iterator();
                while (true) {
                    if (it.hasNext()) {
                    }
                }
                go4Var = (go4) obj2;
                if (go4Var == null) {
                }
            }
            return GestureClassification.f15112d;
        }
        AbstractC3244b.m14748b(obj);
        this.f15029e = interfaceC3811vx;
        this.f15028d = 1;
        obj = ((C0349e) interfaceC3811vx).m1142e(PointerEventPass.f4125e, this);
        if (obj == coroutineSingletons) {
        }
        it = ((bo4) obj).f7948a.iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        go4Var = (go4) obj2;
        if (go4Var == null) {
        }
    }
}

// ===== FILE: com/wispr/p010ui/view/FloatingBarKt$FloatingBar$8$12$1$1.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.gestures.AbstractC0112w;
import androidx.compose.foundation.gestures.C0092e;
import androidx.compose.p001ui.input.pointer.C0349e;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.p010ui.view.BarConfig;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.CoroutineScope;
import p000.C3186j6;
import p000.InterfaceC3811vx;
import p000.fb2;
import p000.go4;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.uy3;
import p000.zx3;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m14736d2 = {"Lvx;", "", "<anonymous>", "(Lvx;)V"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.view.FloatingBarKt$FloatingBar$8$12$1$1", m19201f = "FloatingBar.kt", m19202l = {657, 666, 677, 727, 757}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
final class FloatingBarKt$FloatingBar$8$12$1$1 extends RestrictedSuspendLambda implements Function2<InterfaceC3811vx, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ uy3 f15001A;

    /* renamed from: B */
    public final /* synthetic */ fb2 f15002B;

    /* renamed from: L */
    public final /* synthetic */ float f15003L;

    /* renamed from: M */
    public final /* synthetic */ uy3 f15004M;

    /* renamed from: N */
    public final /* synthetic */ uy3 f15005N;

    /* renamed from: O */
    public final /* synthetic */ C0092e f15006O;

    /* renamed from: P */
    public final /* synthetic */ C0092e f15007P;

    /* renamed from: Q */
    public final /* synthetic */ uy3 f15008Q;

    /* renamed from: R */
    public final /* synthetic */ BarConfig.LeftRightWithVerticalOffset f15009R;

    /* renamed from: S */
    public final /* synthetic */ float f15010S;

    /* renamed from: T */
    public final /* synthetic */ float f15011T;

    /* renamed from: U */
    public final /* synthetic */ int f15012U;

    /* renamed from: V */
    public final /* synthetic */ float f15013V;

    /* renamed from: W */
    public final /* synthetic */ CoroutineScope f15014W;

    /* renamed from: X */
    public final /* synthetic */ uy3 f15015X;

    /* renamed from: Y */
    public final /* synthetic */ zx3 f15016Y;

    /* renamed from: Z */
    public final /* synthetic */ uy3 f15017Z;

    /* renamed from: a0 */
    public final /* synthetic */ uy3 f15018a0;

    /* renamed from: b0 */
    public final /* synthetic */ uy3 f15019b0;

    /* renamed from: c0 */
    public final /* synthetic */ uy3 f15020c0;

    /* renamed from: d */
    public long f15021d;

    /* renamed from: d0 */
    public final /* synthetic */ uy3 f15022d0;

    /* renamed from: e */
    public int f15023e;

    /* renamed from: i */
    public /* synthetic */ Object f15024i;

    /* renamed from: v */
    public final /* synthetic */ long f15025v;

    /* renamed from: w */
    public final /* synthetic */ uy3 f15026w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingBarKt$FloatingBar$8$12$1$1(long j, uy3 uy3Var, uy3 uy3Var2, fb2 fb2Var, float f, uy3 uy3Var3, uy3 uy3Var4, C0092e c0092e, C0092e c0092e2, uy3 uy3Var5, BarConfig.LeftRightWithVerticalOffset leftRightWithVerticalOffset, float f2, float f3, int i, float f4, CoroutineScope coroutineScope, uy3 uy3Var6, zx3 zx3Var, uy3 uy3Var7, uy3 uy3Var8, uy3 uy3Var9, uy3 uy3Var10, uy3 uy3Var11, nv0 nv0Var) {
        super(2, nv0Var);
        this.f15025v = j;
        this.f15026w = uy3Var;
        this.f15001A = uy3Var2;
        this.f15002B = fb2Var;
        this.f15003L = f;
        this.f15004M = uy3Var3;
        this.f15005N = uy3Var4;
        this.f15006O = c0092e;
        this.f15007P = c0092e2;
        this.f15008Q = uy3Var5;
        this.f15009R = leftRightWithVerticalOffset;
        this.f15010S = f2;
        this.f15011T = f3;
        this.f15012U = i;
        this.f15013V = f4;
        this.f15014W = coroutineScope;
        this.f15015X = uy3Var6;
        this.f15016Y = zx3Var;
        this.f15017Z = uy3Var7;
        this.f15018a0 = uy3Var8;
        this.f15019b0 = uy3Var9;
        this.f15020c0 = uy3Var10;
        this.f15022d0 = uy3Var11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        FloatingBarKt$FloatingBar$8$12$1$1 floatingBarKt$FloatingBar$8$12$1$1 = new FloatingBarKt$FloatingBar$8$12$1$1(this.f15025v, this.f15026w, this.f15001A, this.f15002B, this.f15003L, this.f15004M, this.f15005N, this.f15006O, this.f15007P, this.f15008Q, this.f15009R, this.f15010S, this.f15011T, this.f15012U, this.f15013V, this.f15014W, this.f15015X, this.f15016Y, this.f15017Z, this.f15018a0, this.f15019b0, this.f15020c0, this.f15022d0, nv0Var);
        floatingBarKt$FloatingBar$8$12$1$1.f15024i = obj;
        return floatingBarKt$FloatingBar$8$12$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingBarKt$FloatingBar$8$12$1$1) create((InterfaceC3811vx) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00de  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m599c;
        Function0 FloatingBar$lambda$12;
        FloatingBarKt$FloatingBar$8$12$1$1 floatingBarKt$FloatingBar$8$12$1$1;
        CoroutineSingletons coroutineSingletons;
        boolean z;
        uy3 uy3Var;
        InterfaceC3811vx interfaceC3811vx;
        uy3 uy3Var2;
        long j;
        Object m1146s;
        uy3 uy3Var3;
        Object m8833a;
        FloatingBarKt$FloatingBar$8$12$1$1 floatingBarKt$FloatingBar$8$12$1$12;
        boolean booleanValue;
        Function0 FloatingBar$lambda$13;
        GestureClassification gestureClassification;
        boolean FloatingBar$lambda$18$17;
        Function0 FloatingBar$lambda$8;
        C3186j6 c3186j6;
        Object m8833a2;
        uy3 uy3Var4;
        boolean z2;
        Object m8833a3;
        uy3 uy3Var5;
        boolean z3;
        boolean FloatingBar$lambda$18$172;
        Function0 FloatingBar$lambda$7;
        InterfaceC3811vx interfaceC3811vx2 = (InterfaceC3811vx) this.f15024i;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        int i = this.f15023e;
        BarConfig.LeftRightWithVerticalOffset leftRightWithVerticalOffset = this.f15009R;
        uy3 uy3Var6 = this.f15008Q;
        uy3 uy3Var7 = this.f15005N;
        uy3 uy3Var8 = this.f15026w;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.f15024i = interfaceC3811vx2;
            this.f15023e = 1;
            m599c = AbstractC0112w.m599c(interfaceC3811vx2, true, this, 2);
            if (m599c == coroutineSingletons2) {
                return coroutineSingletons2;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    AbstractC3244b.m14748b(obj);
                    m8833a = obj;
                    floatingBarKt$FloatingBar$8$12$1$12 = this;
                    uy3Var3 = uy3Var8;
                    booleanValue = ((Boolean) m8833a).booleanValue();
                    FloatingBarKt.FloatingBar$lambda$18$40(uy3Var3, false);
                    if (!booleanValue) {
                        FloatingBar$lambda$13 = FloatingBarKt.FloatingBar$lambda$13(floatingBarKt$FloatingBar$8$12$1$12.f15017Z);
                        FloatingBar$lambda$13.invoke();
                    }
                    return Unit.f27308a;
                }
                if (i != 3) {
                    if (i == 4) {
                        AbstractC3244b.m14748b(obj);
                        uy3Var5 = uy3Var8;
                        z3 = false;
                        FloatingBarKt.FloatingBar$lambda$18$40(uy3Var5, z3);
                        return Unit.f27308a;
                    }
                    if (i != 5) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    uy3Var4 = uy3Var8;
                    z2 = false;
                    FloatingBarKt.FloatingBar$lambda$18$40(uy3Var4, z2);
                    return Unit.f27308a;
                }
                long j2 = this.f15021d;
                AbstractC3244b.m14748b(obj);
                floatingBarKt$FloatingBar$8$12$1$1 = this;
                coroutineSingletons = coroutineSingletons2;
                interfaceC3811vx = interfaceC3811vx2;
                uy3Var2 = uy3Var8;
                j = j2;
                uy3Var = uy3Var7;
                m1146s = obj;
                z = false;
                gestureClassification = GestureClassification.f15112d;
                uy3 uy3Var9 = floatingBarKt$FloatingBar$8$12$1$1.f15018a0;
                if (m1146s != gestureClassification) {
                    FloatingBarKt.FloatingBar$lambda$18$40(uy3Var2, z);
                    FloatingBar$lambda$18$172 = FloatingBarKt.FloatingBar$lambda$18$17(uy3Var9);
                    if (FloatingBar$lambda$18$172) {
                        FloatingBarKt.FloatingBar$lambda$18$18(uy3Var9, z);
                    }
                    FloatingBar$lambda$7 = FloatingBarKt.FloatingBar$lambda$7(floatingBarKt$FloatingBar$8$12$1$1.f15019b0);
                    FloatingBar$lambda$7.invoke();
                } else if (m1146s == GestureClassification.f15113e) {
                    floatingBarKt$FloatingBar$8$12$1$1.f15024i = null;
                    floatingBarKt$FloatingBar$8$12$1$1.f15021d = j;
                    floatingBarKt$FloatingBar$8$12$1$1.f15023e = 4;
                    uy3 uy3Var10 = uy3Var2;
                    m8833a3 = C2204a.m8833a(interfaceC3811vx, floatingBarKt$FloatingBar$8$12$1$1.f15002B, floatingBarKt$FloatingBar$8$12$1$1.f15003L, floatingBarKt$FloatingBar$8$12$1$1.f15004M, uy3Var, floatingBarKt$FloatingBar$8$12$1$1.f15006O, floatingBarKt$FloatingBar$8$12$1$1.f15007P, uy3Var6, leftRightWithVerticalOffset, floatingBarKt$FloatingBar$8$12$1$1.f15010S, floatingBarKt$FloatingBar$8$12$1$1.f15011T, floatingBarKt$FloatingBar$8$12$1$1.f15012U, floatingBarKt$FloatingBar$8$12$1$1.f15013V, floatingBarKt$FloatingBar$8$12$1$1.f15014W, floatingBarKt$FloatingBar$8$12$1$1.f15015X, floatingBarKt$FloatingBar$8$12$1$1.f15016Y, j, (r42 & ETagPayloadStore.CHUNK_CHARS) == 0, (r42 & 131072) != 0 ? null : null, this);
                    if (m8833a3 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    uy3Var5 = uy3Var10;
                    z3 = false;
                    FloatingBarKt.FloatingBar$lambda$18$40(uy3Var5, z3);
                } else {
                    boolean z4 = z;
                    FloatingBarKt$FloatingBar$8$12$1$1 floatingBarKt$FloatingBar$8$12$1$13 = floatingBarKt$FloatingBar$8$12$1$1;
                    InterfaceC3811vx interfaceC3811vx3 = interfaceC3811vx;
                    uy3 uy3Var11 = uy3Var;
                    long j3 = j;
                    if (m1146s == null) {
                        FloatingBar$lambda$18$17 = FloatingBarKt.FloatingBar$lambda$18$17(uy3Var9);
                        if (FloatingBar$lambda$18$17) {
                            FloatingBarKt.FloatingBar$lambda$18$18(uy3Var9, z4);
                        }
                        FloatingBar$lambda$8 = FloatingBarKt.FloatingBar$lambda$8(floatingBarKt$FloatingBar$8$12$1$13.f15020c0);
                        if (((Boolean) FloatingBar$lambda$8.invoke()).booleanValue()) {
                            C3186j6 c3186j62 = new C3186j6(18);
                            c3186j62.f25429e = floatingBarKt$FloatingBar$8$12$1$13.f15022d0;
                            VarHandle.storeStoreFence();
                            c3186j6 = c3186j62;
                        } else {
                            c3186j6 = null;
                        }
                        floatingBarKt$FloatingBar$8$12$1$13.f15024i = null;
                        floatingBarKt$FloatingBar$8$12$1$13.f15021d = j3;
                        floatingBarKt$FloatingBar$8$12$1$13.f15023e = 5;
                        uy3 uy3Var12 = uy3Var2;
                        m8833a2 = C2204a.m8833a(interfaceC3811vx3, floatingBarKt$FloatingBar$8$12$1$13.f15002B, floatingBarKt$FloatingBar$8$12$1$13.f15003L, floatingBarKt$FloatingBar$8$12$1$13.f15004M, uy3Var11, floatingBarKt$FloatingBar$8$12$1$13.f15006O, floatingBarKt$FloatingBar$8$12$1$13.f15007P, uy3Var6, leftRightWithVerticalOffset, floatingBarKt$FloatingBar$8$12$1$13.f15010S, floatingBarKt$FloatingBar$8$12$1$13.f15011T, floatingBarKt$FloatingBar$8$12$1$13.f15012U, floatingBarKt$FloatingBar$8$12$1$13.f15013V, floatingBarKt$FloatingBar$8$12$1$13.f15014W, floatingBarKt$FloatingBar$8$12$1$13.f15015X, floatingBarKt$FloatingBar$8$12$1$13.f15016Y, j3, (r42 & ETagPayloadStore.CHUNK_CHARS) == 0, (r42 & 131072) != 0 ? null : c3186j6, floatingBarKt$FloatingBar$8$12$1$13);
                        if (m8833a2 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        uy3Var4 = uy3Var12;
                        z2 = false;
                        FloatingBarKt.FloatingBar$lambda$18$40(uy3Var4, z2);
                    }
                }
                return Unit.f27308a;
            }
            AbstractC3244b.m14748b(obj);
            m599c = obj;
        }
        go4 go4Var = (go4) m599c;
        long j4 = go4Var.f19510a;
        FloatingBarKt.FloatingBar$lambda$18$40(uy3Var8, true);
        FloatingBar$lambda$12 = FloatingBarKt.FloatingBar$lambda$12(this.f15001A);
        if (((Boolean) FloatingBar$lambda$12.invoke()).booleanValue()) {
            this.f15024i = null;
            this.f15021d = j4;
            this.f15023e = 2;
            uy3Var3 = uy3Var8;
            m8833a = C2204a.m8833a(interfaceC3811vx2, this.f15002B, this.f15003L, this.f15004M, uy3Var7, this.f15006O, this.f15007P, uy3Var6, leftRightWithVerticalOffset, this.f15010S, this.f15011T, this.f15012U, this.f15013V, this.f15014W, this.f15015X, this.f15016Y, j4, (r42 & ETagPayloadStore.CHUNK_CHARS) == 0, (r42 & 131072) != 0 ? null : null, this);
            floatingBarKt$FloatingBar$8$12$1$12 = this;
            if (m8833a == coroutineSingletons2) {
                return coroutineSingletons2;
            }
            booleanValue = ((Boolean) m8833a).booleanValue();
            FloatingBarKt.FloatingBar$lambda$18$40(uy3Var3, false);
            if (!booleanValue) {
            }
            return Unit.f27308a;
        }
        floatingBarKt$FloatingBar$8$12$1$1 = this;
        coroutineSingletons = coroutineSingletons2;
        z = false;
        uy3Var = uy3Var7;
        interfaceC3811vx = interfaceC3811vx2;
        uy3Var2 = uy3Var8;
        go4Var.m11794a();
        FloatingBarKt$FloatingBar$8$12$1$1$classification$1 floatingBarKt$FloatingBar$8$12$1$1$classification$1 = new FloatingBarKt$FloatingBar$8$12$1$1$classification$1(new Ref$FloatRef(), new Ref$FloatRef(), floatingBarKt$FloatingBar$8$12$1$1.f15003L, j4, null);
        j = j4;
        floatingBarKt$FloatingBar$8$12$1$1.f15024i = interfaceC3811vx;
        floatingBarKt$FloatingBar$8$12$1$1.f15021d = j;
        floatingBarKt$FloatingBar$8$12$1$1.f15023e = 3;
        m1146s = ((C0349e) interfaceC3811vx).m1146s(floatingBarKt$FloatingBar$8$12$1$1.f15025v, floatingBarKt$FloatingBar$8$12$1$1$classification$1, floatingBarKt$FloatingBar$8$12$1$1);
        if (m1146s == coroutineSingletons) {
            return coroutineSingletons;
        }
        gestureClassification = GestureClassification.f15112d;
        uy3 uy3Var92 = floatingBarKt$FloatingBar$8$12$1$1.f15018a0;
        if (m1146s != gestureClassification) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/FloatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.gestures.C0092e;
import com.wispr.p010ui.view.BarConfig;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import p000.InterfaceC3811vx;
import p000.fb2;
import p000.sz0;
import p000.uy3;
import p000.zt5;
import p000.zx3;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.view.FloatingBarKt$FloatingBar$8$12$1", m19201f = "FloatingBar.kt", m19202l = {625}, m19203m = "invoke$handleDragLoop", m19204v = 2)
/* loaded from: classes3.dex */
final class FloatingBarKt$FloatingBar$8$12$1$invoke$handleDragLoop$1 extends ContinuationImpl {

    /* renamed from: A */
    public C0092e f15033A;

    /* renamed from: B */
    public zt5 f15034B;

    /* renamed from: L */
    public BarConfig.LeftRightWithVerticalOffset f15035L;

    /* renamed from: M */
    public CoroutineScope f15036M;

    /* renamed from: N */
    public uy3 f15037N;

    /* renamed from: O */
    public zx3 f15038O;

    /* renamed from: P */
    public Function0 f15039P;

    /* renamed from: Q */
    public float f15040Q;

    /* renamed from: R */
    public float f15041R;

    /* renamed from: S */
    public float f15042S;

    /* renamed from: T */
    public float f15043T;

    /* renamed from: U */
    public float f15044U;

    /* renamed from: V */
    public float f15045V;

    /* renamed from: W */
    public int f15046W;

    /* renamed from: X */
    public int f15047X;

    /* renamed from: Y */
    public long f15048Y;

    /* renamed from: Z */
    public boolean f15049Z;

    /* renamed from: a0 */
    public /* synthetic */ Object f15050a0;

    /* renamed from: b0 */
    public int f15051b0;

    /* renamed from: d */
    public InterfaceC3811vx f15052d;

    /* renamed from: e */
    public fb2 f15053e;

    /* renamed from: i */
    public uy3 f15054i;

    /* renamed from: v */
    public zt5 f15055v;

    /* renamed from: w */
    public C0092e f15056w;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f15050a0 = obj;
        this.f15051b0 |= Integer.MIN_VALUE;
        return C2204a.m8833a(null, null, 0.0f, null, null, null, null, null, null, 0.0f, 0.0f, 0, 0.0f, null, null, null, 0L, false, null, this);
    }
}

// ===== FILE: com/wispr/p010ui/view/FloatingBarKt$FloatingBar$8$2$1.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.gestures.AbstractC0090c;
import androidx.compose.foundation.gestures.C0092e;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.e21;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.view.FloatingBarKt$FloatingBar$8$2$1", m19201f = "FloatingBar.kt", m19202l = {357}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FloatingBarKt$FloatingBar$8$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f15057d;

    /* renamed from: e */
    public final /* synthetic */ C0092e f15058e;

    /* renamed from: i */
    public final /* synthetic */ e21 f15059i;

    /* renamed from: v */
    public final /* synthetic */ uy3 f15060v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingBarKt$FloatingBar$8$2$1(C0092e c0092e, e21 e21Var, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f15058e = c0092e;
        this.f15059i = e21Var;
        this.f15060v = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new FloatingBarKt$FloatingBar$8$2$1(this.f15058e, this.f15059i, this.f15060v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingBarKt$FloatingBar$8$2$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        XAnchor FloatingBar$lambda$18$7;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f15057d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            e21 e21Var = this.f15059i;
            C0092e c0092e = this.f15058e;
            C0092e.m507h(c0092e, e21Var);
            FloatingBar$lambda$18$7 = FloatingBarKt.FloatingBar$lambda$18$7(this.f15060v);
            this.f15057d = 1;
            if (AbstractC0090c.m499k(c0092e, FloatingBar$lambda$18$7, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/view/FloatingBarKt$FloatingBar$8$3$1.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.gestures.AbstractC0090c;
import androidx.compose.foundation.gestures.C0092e;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.e21;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.zx3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.view.FloatingBarKt$FloatingBar$8$3$1", m19201f = "FloatingBar.kt", m19202l = {365}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FloatingBarKt$FloatingBar$8$3$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f15061d;

    /* renamed from: e */
    public final /* synthetic */ C0092e f15062e;

    /* renamed from: i */
    public final /* synthetic */ e21 f15063i;

    /* renamed from: v */
    public final /* synthetic */ zx3 f15064v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingBarKt$FloatingBar$8$3$1(C0092e c0092e, e21 e21Var, zx3 zx3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f15062e = c0092e;
        this.f15063i = e21Var;
        this.f15064v = zx3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new FloatingBarKt$FloatingBar$8$3$1(this.f15062e, this.f15063i, this.f15064v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingBarKt$FloatingBar$8$3$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int FloatingBar$lambda$18$10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f15061d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            e21 e21Var = this.f15063i;
            C0092e c0092e = this.f15062e;
            C0092e.m507h(c0092e, e21Var);
            FloatingBar$lambda$18$10 = FloatingBarKt.FloatingBar$lambda$18$10(this.f15064v);
            Integer num = new Integer(FloatingBar$lambda$18$10);
            this.f15061d = 1;
            if (AbstractC0090c.m499k(c0092e, num, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/view/FloatingBarKt$FloatingBar$8$4$1$1$emit$1.java =====
package com.wispr.p010ui.view;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.view.FloatingBarKt$FloatingBar$8$4$1$1", m19201f = "FloatingBar.kt", m19202l = {371, 372}, m19203m = "emit", m19204v = 2)
/* loaded from: classes3.dex */
final class FloatingBarKt$FloatingBar$8$4$1$1$emit$1 extends ContinuationImpl {

    /* renamed from: d */
    public /* synthetic */ Object f15074d;

    /* renamed from: e */
    public final /* synthetic */ C2205b f15075e;

    /* renamed from: i */
    public int f15076i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingBarKt$FloatingBar$8$4$1$1$emit$1(C2205b c2205b, nv0 nv0Var) {
        super(nv0Var);
        this.f15075e = c2205b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f15074d = obj;
        this.f15076i |= Integer.MIN_VALUE;
        return this.f15075e.emit(null, this);
    }
}

// ===== FILE: com/wispr/p010ui/view/FloatingBarKt$FloatingBar$8$4$1.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.gestures.C0092e;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.view.BarConfig;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import p000.fb2;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.uy3;
import p000.zx3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.view.FloatingBarKt$FloatingBar$8$4$1", m19201f = "FloatingBar.kt", m19202l = {370}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FloatingBarKt$FloatingBar$8$4$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ int f15065A;

    /* renamed from: B */
    public final /* synthetic */ fb2 f15066B;

    /* renamed from: L */
    public final /* synthetic */ uy3 f15067L;

    /* renamed from: M */
    public final /* synthetic */ zx3 f15068M;

    /* renamed from: d */
    public int f15069d;

    /* renamed from: e */
    public final /* synthetic */ FlowBubbleUseCaseImpl f15070e;

    /* renamed from: i */
    public final /* synthetic */ C0092e f15071i;

    /* renamed from: v */
    public final /* synthetic */ BarConfig.LeftRightWithVerticalOffset f15072v;

    /* renamed from: w */
    public final /* synthetic */ C0092e f15073w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingBarKt$FloatingBar$8$4$1(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, C0092e c0092e, BarConfig.LeftRightWithVerticalOffset leftRightWithVerticalOffset, C0092e c0092e2, int i, fb2 fb2Var, uy3 uy3Var, zx3 zx3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f15070e = flowBubbleUseCaseImpl;
        this.f15071i = c0092e;
        this.f15072v = leftRightWithVerticalOffset;
        this.f15073w = c0092e2;
        this.f15065A = i;
        this.f15066B = fb2Var;
        this.f15067L = uy3Var;
        this.f15068M = zx3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new FloatingBarKt$FloatingBar$8$4$1(this.f15070e, this.f15071i, this.f15072v, this.f15073w, this.f15065A, this.f15066B, this.f15067L, this.f15068M, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((FloatingBarKt$FloatingBar$8$4$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f15069d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            MutableSharedFlow<Unit> resetPositionFlow = this.f15070e.getResetPositionFlow();
            C2205b c2205b = new C2205b();
            c2205b.f15138d = this.f15071i;
            c2205b.f15139e = this.f15072v;
            c2205b.f15140i = this.f15073w;
            c2205b.f15141v = this.f15065A;
            c2205b.f15142w = this.f15066B;
            c2205b.f15136A = this.f15067L;
            c2205b.f15137B = this.f15068M;
            VarHandle.storeStoreFence();
            this.f15069d = 1;
            if (resetPositionFlow.collect(c2205b, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/view/FloatingBarKt$FloatingBar$8$5$1$invokeSuspend$$inlined$filter$1.java =====
package com.wispr.p010ui.view;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Triple;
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
public final class FloatingBarKt$FloatingBar$8$5$1$invokeSuspend$$inlined$filter$1 implements Flow<Triple<? extends Float, ? extends Float, ? extends Integer>> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.ui.view.FloatingBarKt$FloatingBar$8$5$1$invokeSuspend$$inlined$filter$1", m19201f = "FloatingBar.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.ui.view.FloatingBarKt$FloatingBar$8$5$1$invokeSuspend$$inlined$filter$1$1 */
    public static final class C22011 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C22011(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FloatingBarKt$FloatingBar$8$5$1$invokeSuspend$$inlined$filter$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.ui.view.FloatingBarKt$FloatingBar$8$5$1$invokeSuspend$$inlined$filter$1$2 */
    public static final class C22022<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.ui.view.FloatingBarKt$FloatingBar$8$5$1$invokeSuspend$$inlined$filter$1$2", m19201f = "FloatingBar.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.ui.view.FloatingBarKt$FloatingBar$8$5$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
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
                return C22022.this.emit(null, this);
            }
        }

        public C22022(FlowCollector flowCollector) {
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
                        Triple triple = (Triple) obj;
                        float floatValue = ((Number) triple.f27305d).floatValue();
                        float floatValue2 = ((Number) triple.f27306e).floatValue();
                        if (Math.abs(floatValue) <= Float.MAX_VALUE && Math.abs(floatValue2) <= Float.MAX_VALUE) {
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

    public FloatingBarKt$FloatingBar$8$5$1$invokeSuspend$$inlined$filter$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C22011 c22011;
        int i;
        if (nv0Var instanceof C22011) {
            c22011 = (C22011) nv0Var;
            int i2 = c22011.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c22011.label = i2 - Integer.MIN_VALUE;
                Object obj = c22011.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c22011.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C22022 c22022 = new C22022(flowCollector);
                    c22011.L$0 = null;
                    c22011.L$1 = null;
                    c22011.L$2 = null;
                    c22011.label = 1;
                    if (flow.collect(c22022, c22011) == coroutineSingletons) {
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
        c22011 = new C22011(nv0Var);
        Object obj2 = c22011.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c22011.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/FloatingBarKt$FloatingBar$8$5$1.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.gestures.C0092e;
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
import p000.C2303f4;
import p000.ey1;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;
import p000.zx3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.view.FloatingBarKt$FloatingBar$8$5$1", m19201f = "FloatingBar.kt", m19202l = {383}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FloatingBarKt$FloatingBar$8$5$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ u52 f15077A;

    /* renamed from: d */
    public int f15078d;

    /* renamed from: e */
    public final /* synthetic */ C0092e f15079e;

    /* renamed from: i */
    public final /* synthetic */ C0092e f15080i;

    /* renamed from: v */
    public final /* synthetic */ zx3 f15081v;

    /* renamed from: w */
    public final /* synthetic */ int f15082w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingBarKt$FloatingBar$8$5$1(C0092e c0092e, C0092e c0092e2, zx3 zx3Var, int i, u52 u52Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f15079e = c0092e;
        this.f15080i = c0092e2;
        this.f15081v = zx3Var;
        this.f15082w = i;
        this.f15077A = u52Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new FloatingBarKt$FloatingBar$8$5$1(this.f15079e, this.f15080i, this.f15081v, this.f15082w, this.f15077A, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingBarKt$FloatingBar$8$5$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f15078d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            C2303f4 c2303f4 = new C2303f4(16);
            c2303f4.f17708i = this.f15079e;
            c2303f4.f17709v = this.f15080i;
            c2303f4.f17707e = this.f15081v;
            VarHandle.storeStoreFence();
            Flow m15468k = FlowKt.m15468k(new FloatingBarKt$FloatingBar$8$5$1$invokeSuspend$$inlined$filter$1(AbstractC0302h.m990l(c2303f4)));
            ey1 ey1Var = new ey1(0);
            ey1Var.f17472e = this.f15082w;
            ey1Var.f17473i = this.f15077A;
            VarHandle.storeStoreFence();
            this.f15078d = 1;
            if (m15468k.collect(ey1Var, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/view/FloatingBarKt$FloatingBar$8$6$1.java =====
package com.wispr.p010ui.view;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.view.FloatingBarKt$FloatingBar$8$6$1", m19201f = "FloatingBar.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FloatingBarKt$FloatingBar$8$6$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ boolean f15083d;

    /* renamed from: e */
    public final /* synthetic */ boolean f15084e;

    /* renamed from: i */
    public final /* synthetic */ boolean f15085i;

    /* renamed from: v */
    public final /* synthetic */ uy3 f15086v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingBarKt$FloatingBar$8$6$1(boolean z, boolean z2, boolean z3, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f15083d = z;
        this.f15084e = z2;
        this.f15085i = z3;
        this.f15086v = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new FloatingBarKt$FloatingBar$8$6$1(this.f15083d, this.f15084e, this.f15085i, this.f15086v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingBarKt$FloatingBar$8$6$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        if (!this.f15083d || (!this.f15084e && !this.f15085i)) {
            FloatingBarKt.FloatingBar$lambda$18$18(this.f15086v, false);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/FloatingBarKt$FloatingBar$8$7$1.java =====
package com.wispr.p010ui.view;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.view.FloatingBarKt$FloatingBar$8$7$1", m19201f = "FloatingBar.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FloatingBarKt$FloatingBar$8$7$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ boolean f15087d;

    /* renamed from: e */
    public final /* synthetic */ boolean f15088e;

    /* renamed from: i */
    public final /* synthetic */ uy3 f15089i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingBarKt$FloatingBar$8$7$1(boolean z, boolean z2, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f15087d = z;
        this.f15088e = z2;
        this.f15089i = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new FloatingBarKt$FloatingBar$8$7$1(this.f15087d, this.f15088e, this.f15089i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingBarKt$FloatingBar$8$7$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        if (this.f15087d && this.f15088e) {
            FloatingBarKt.FloatingBar$lambda$18$18(this.f15089i, true);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/FloatingBarKt$FloatingBar$8$8$1.java =====
package com.wispr.p010ui.view;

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
@sz0(m19200c = "com.wispr.ui.view.FloatingBarKt$FloatingBar$8$8$1", m19201f = "FloatingBar.kt", m19202l = {455}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FloatingBarKt$FloatingBar$8$8$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f15090d;

    /* renamed from: e */
    public final /* synthetic */ boolean f15091e;

    /* renamed from: i */
    public final /* synthetic */ boolean f15092i;

    /* renamed from: v */
    public final /* synthetic */ uy3 f15093v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingBarKt$FloatingBar$8$8$1(boolean z, boolean z2, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f15091e = z;
        this.f15092i = z2;
        this.f15093v = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new FloatingBarKt$FloatingBar$8$8$1(this.f15091e, this.f15092i, this.f15093v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingBarKt$FloatingBar$8$8$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean FloatingBar$lambda$18$17;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f15090d;
        uy3 uy3Var = this.f15093v;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            if (this.f15091e && this.f15092i) {
                FloatingBar$lambda$18$17 = FloatingBarKt.FloatingBar$lambda$18$17(uy3Var);
                if (!FloatingBar$lambda$18$17) {
                    this.f15090d = 1;
                    if (DelayKt.m15300b(5000L, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            return Unit.f27308a;
        }
        if (i != 1) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        FloatingBarKt.FloatingBar$lambda$18$18(uy3Var, true);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/FloatingBarKt$FloatingBar$8$9$1.java =====
package com.wispr.p010ui.view;

import android.view.View;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import p000.C3454n;
import p000.RunnableC3751uc;
import p000.ms2;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.uy3;
import p000.zx3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.view.FloatingBarKt$FloatingBar$8$9$1", m19201f = "FloatingBar.kt", m19202l = {1143}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FloatingBarKt$FloatingBar$8$9$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public View f15094d;

    /* renamed from: e */
    public int f15095e;

    /* renamed from: i */
    public final /* synthetic */ zx3 f15096i;

    /* renamed from: v */
    public final /* synthetic */ View f15097v;

    /* renamed from: w */
    public final /* synthetic */ uy3 f15098w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingBarKt$FloatingBar$8$9$1(zx3 zx3Var, View view, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f15096i = zx3Var;
        this.f15097v = view;
        this.f15098w = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new FloatingBarKt$FloatingBar$8$9$1(this.f15096i, this.f15097v, this.f15098w, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingBarKt$FloatingBar$8$9$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int FloatingBar$lambda$18$46;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f15095e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FloatingBar$lambda$18$46 = FloatingBarKt.FloatingBar$lambda$18$46(this.f15096i);
            if (FloatingBar$lambda$18$46 > 0) {
                View view = this.f15097v;
                this.f15094d = view;
                this.f15095e = 1;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ms2.m16676b(this));
                cancellableContinuationImpl.m15266s();
                RunnableC3751uc runnableC3751uc = new RunnableC3751uc(8);
                runnableC3751uc.f39391e = cancellableContinuationImpl;
                VarHandle.storeStoreFence();
                view.post(runnableC3751uc);
                C3454n c3454n = new C3454n(9);
                c3454n.f31759e = view;
                c3454n.f31760i = runnableC3751uc;
                VarHandle.storeStoreFence();
                cancellableContinuationImpl.m15268u(c3454n);
                if (cancellableContinuationImpl.m15265r() == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f27308a;
        }
        if (i != 1) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        FloatingBarKt.FloatingBar$lambda$18$44(this.f15098w, false);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/FloatingBarKt$FloatingBar$8$snapToEdge$1$ax$1.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.gestures.AbstractC0090c;
import androidx.compose.foundation.gestures.C0092e;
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
@sz0(m19200c = "com.wispr.ui.view.FloatingBarKt$FloatingBar$8$snapToEdge$1$ax$1", m19201f = "FloatingBar.kt", m19202l = {566}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
final class FloatingBarKt$FloatingBar$8$snapToEdge$1$ax$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f15106d;

    /* renamed from: e */
    public final /* synthetic */ C0092e f15107e;

    /* renamed from: i */
    public final /* synthetic */ XAnchor f15108i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingBarKt$FloatingBar$8$snapToEdge$1$ax$1(C0092e c0092e, XAnchor xAnchor, nv0 nv0Var) {
        super(2, nv0Var);
        this.f15107e = c0092e;
        this.f15108i = xAnchor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new FloatingBarKt$FloatingBar$8$snapToEdge$1$ax$1(this.f15107e, this.f15108i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingBarKt$FloatingBar$8$snapToEdge$1$ax$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f15106d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.f15106d = 1;
            if (AbstractC0090c.m496h(this.f15107e, this.f15108i, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/view/FloatingBarKt$FloatingBar$8$snapToEdge$1$ay$1.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.gestures.AbstractC0090c;
import androidx.compose.foundation.gestures.C0092e;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.view.FloatingBarKt$FloatingBar$8$snapToEdge$1$ay$1", m19201f = "FloatingBar.kt", m19202l = {567}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
final class FloatingBarKt$FloatingBar$8$snapToEdge$1$ay$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f15109d;

    /* renamed from: e */
    public final /* synthetic */ C0092e f15110e;

    /* renamed from: i */
    public final /* synthetic */ Ref$IntRef f15111i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingBarKt$FloatingBar$8$snapToEdge$1$ay$1(C0092e c0092e, Ref$IntRef ref$IntRef, nv0 nv0Var) {
        super(2, nv0Var);
        this.f15110e = c0092e;
        this.f15111i = ref$IntRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new FloatingBarKt$FloatingBar$8$snapToEdge$1$ay$1(this.f15110e, this.f15111i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingBarKt$FloatingBar$8$snapToEdge$1$ay$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f15109d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            Integer num = new Integer(this.f15111i.f27386d);
            this.f15109d = 1;
            if (AbstractC0090c.m496h(this.f15110e, num, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/view/FloatingBarKt$FloatingBar$8$snapToEdge$1.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.gestures.C0092e;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.view.FloatingBarKt$FloatingBar$8$snapToEdge$1", m19201f = "FloatingBar.kt", m19202l = {568, 568}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FloatingBarKt$FloatingBar$8$snapToEdge$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ C0092e f15099A;

    /* renamed from: B */
    public final /* synthetic */ C0092e f15100B;

    /* renamed from: d */
    public Object f15101d;

    /* renamed from: e */
    public int f15102e;

    /* renamed from: i */
    public /* synthetic */ Object f15103i;

    /* renamed from: v */
    public final /* synthetic */ XAnchor f15104v;

    /* renamed from: w */
    public final /* synthetic */ Ref$IntRef f15105w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingBarKt$FloatingBar$8$snapToEdge$1(XAnchor xAnchor, Ref$IntRef ref$IntRef, C0092e c0092e, C0092e c0092e2, nv0 nv0Var) {
        super(2, nv0Var);
        this.f15104v = xAnchor;
        this.f15105w = ref$IntRef;
        this.f15099A = c0092e;
        this.f15100B = c0092e2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        FloatingBarKt$FloatingBar$8$snapToEdge$1 floatingBarKt$FloatingBar$8$snapToEdge$1 = new FloatingBarKt$FloatingBar$8$snapToEdge$1(this.f15104v, this.f15105w, this.f15099A, this.f15100B, nv0Var);
        floatingBarKt$FloatingBar$8$snapToEdge$1.f15103i = obj;
        return floatingBarKt$FloatingBar$8$snapToEdge$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingBarKt$FloatingBar$8$snapToEdge$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0058, code lost:
    
        if (r0.mo15278q0(r9) == r1) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005a, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r10.mo15278q0(r9) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Deferred m15238b;
        CoroutineScope coroutineScope = (CoroutineScope) this.f15103i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f15102e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            Deferred m15238b2 = BuildersKt.m15238b(coroutineScope, null, new FloatingBarKt$FloatingBar$8$snapToEdge$1$ax$1(this.f15099A, this.f15104v, null), 3);
            m15238b = BuildersKt.m15238b(coroutineScope, null, new FloatingBarKt$FloatingBar$8$snapToEdge$1$ay$1(this.f15100B, this.f15105w, null), 3);
            this.f15103i = null;
            this.f15101d = m15238b;
            this.f15102e = 1;
        } else {
            if (i != 1) {
                if (i == 2) {
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m15238b = (Deferred) this.f15101d;
            AbstractC3244b.m14748b(obj);
        }
        this.f15103i = null;
        this.f15101d = null;
        this.f15102e = 2;
    }
}

// ===== FILE: com/wispr/p010ui/view/FloatingBarKt.java =====
package com.wispr.p010ui.view;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.animation.core.AbstractC0055b;
import androidx.compose.foundation.gestures.AbstractC0090c;
import androidx.compose.foundation.gestures.C0092e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.graphics.AbstractC0329d;
import androidx.compose.p001ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.p001ui.platform.AbstractC0421m;
import androidx.compose.runtime.AbstractC0302h;
import androidx.lifecycle.compose.AbstractC0498a;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.connectivity.ConnectivityState;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.bubble.BubbleRenderModel;
import com.wispr.p010ui.bubble.BubbleSizeKt;
import com.wispr.p010ui.bubble.DictationPhase;
import com.wispr.p010ui.bubble.FlowBubbleUIEvent;
import com.wispr.p010ui.bubble.FlowStateExtKt;
import com.wispr.p010ui.bubble.IconHorizontalPos;
import com.wispr.p010ui.bubble.RecordingToggleResult;
import com.wispr.p010ui.bubble.composable.BubbleComposableKt;
import com.wispr.p010ui.bubble.composable.BubbleErrorComposableKt;
import com.wispr.p010ui.bubble.composable.BubbleErrorRetryingComposableKt;
import com.wispr.p010ui.bubble.composable.BubblePOPOComposableKt;
import com.wispr.p010ui.bubble.composable.BubblePTTComposableKt;
import com.wispr.p010ui.bubble.composable.BubbleRepairComposableKt;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.protection.BatteryPermissionCoordinator;
import com.wispr.p010ui.view.BarConfig;
import com.wispr.p010ui.view.FloatingBarKt;
import com.wispr.shared.flow.FlowErrorType;
import com.wispr.shared.flow.FlowState;
import com.wispr.shared.flow.RepairKind;
import com.wispr.shared.preferences.PreferenceKeys;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import p000.AbstractC3839wo;
import p000.C0015ae;
import p000.C2392g4;
import p000.C3203jn;
import p000.C3385l5;
import p000.C3889y;
import p000.ae1;
import p000.av3;
import p000.ay1;
import p000.be1;
import p000.bf1;
import p000.by1;
import p000.c81;
import p000.cy1;
import p000.dy1;
import p000.e13;
import p000.e21;
import p000.e95;
import p000.ec4;
import p000.eq2;
import p000.f35;
import p000.f54;
import p000.f75;
import p000.f95;
import p000.fb2;
import p000.fn1;
import p000.g26;
import p000.gj4;
import p000.gn3;
import p000.go4;
import p000.gp0;
import p000.h06;
import p000.h92;
import p000.ha4;
import p000.hn1;
import p000.hx0;
import p000.in1;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.ny4;
import p000.nz2;
import p000.o40;
import p000.ol0;
import p000.pc6;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.qs5;
import p000.ra0;
import p000.ri1;
import p000.si1;
import p000.t05;
import p000.t10;
import p000.tf4;
import p000.tg4;
import p000.tj1;
import p000.u52;
import p000.uy3;
import p000.uz0;
import p000.vo0;
import p000.vx1;
import p000.w86;
import p000.wk0;
import p000.wx1;
import p000.x40;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.xx1;
import p000.y13;
import p000.yo0;
import p000.zf1;
import p000.zt5;
import p000.zx1;
import p000.zx3;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001aÅ\u0002\u0010#\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\n0\u00182\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001b2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u001b2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u001b2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u001b2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u001bH\u0007¢\u0006\u0004\b#\u0010$\u001ay\u0010.\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00052\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\n0\u00182\b\b\u0002\u0010,\u001a\u00020\u00052\b\b\u0002\u0010-\u001a\u00020\u0005H\u0003¢\u0006\u0004\b.\u0010/\u001a\u000f\u00100\u001a\u00020\nH\u0003¢\u0006\u0004\b0\u00101\u001a\u000f\u00102\u001a\u00020\nH\u0003¢\u0006\u0004\b2\u00101\u001a\u0013\u00103\u001a\u00020)*\u00020)H\u0002¢\u0006\u0004\b3\u00104\u001a/\u00106\u001a\u00020\t2\u0006\u00105\u001a\u00020%2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005H\u0002¢\u0006\u0004\b6\u00107\u001a)\u0010<\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u00108*\b\u0012\u0004\u0012\u00028\u0000092\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=\"\u0014\u0010?\u001a\u00020>8\u0002X\u0082T¢\u0006\u0006\n\u0004\b?\u0010@\"\u0014\u0010A\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\bA\u0010B\"\u0014\u0010C\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\bC\u0010B\"\u0014\u0010D\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\bD\u0010B\"\u0014\u0010E\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\bE\u0010B\"\u0014\u0010F\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\bF\u0010B\"\u0014\u0010H\u001a\u00020G8\u0002X\u0082T¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006c²\u0006\u0012\u0010J\u001a\b\u0012\u0004\u0012\u00020\n0\u001b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010L\u001a\b\u0012\u0004\u0012\u00020\n0\u001b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010M\u001a\b\u0012\u0004\u0012\u00020\n0\u001b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010N\u001a\b\u0012\u0004\u0012\u00020\n0\u001b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010P\u001a\b\u0012\u0004\u0012\u00020\n0\u001b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010Q\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010R\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010S\u001a\u00020)8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010T\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010V\u001a\u0004\u0018\u00010U8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010X\u001a\u00020W8\nX\u008a\u0084\u0002²\u0006\u000e\u0010,\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\f\u0010(\u001a\u00020'8\nX\u008a\u0084\u0002²\u0006\u0010\u0010Y\u001a\u0004\u0018\u00010)8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010Z\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\f\u0010[\u001a\u00020:8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\\\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010]\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010^\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010_\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010`\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010a\u001a\u00020:8\nX\u008a\u0084\u0002²\u0006\f\u0010b\u001a\u00020:8\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "Lcom/wispr/ui/bubble/usecase/FlowBubbleUseCaseImpl;", "useCase", "Lkotlin/Function2;", "", "Lcom/wispr/ui/bubble/RecordingToggleResult;", "onRecordingToggled", "Lkotlin/Function3;", "", "", "onOffsetChange", "screenWidthPx", "screenHeightPx", "marginPx", "shadowPaddingPx", "numVerticalAnchors", "initialVerticalAnchorIndex", "Lfb2;", "hapticFeedback", "hideCopyButton", PreferenceKeys.KEY_SHRINK_BUBBLE, PreferenceKeys.KEY_SHRINK_BUBBLE_TO_DOT, PreferenceKeys.KEY_SHRINK_BUBBLE_IN_SEARCH, "Lkotlin/Function1;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "onUIEvent", "Lkotlin/Function0;", "onTap", "onLongPress", "onFingerUpAfterLongPress", "onDragStart", "onDragEnd", "isGestureBlocked", "onBlockedPress", FloatingBarKt.TAG, "(Lav3;Lcom/wispr/ui/bubble/usecase/FlowBubbleUseCaseImpl;Lkotlin/jvm/functions/Function2;Lu52;IIIIIILfb2;ZZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;IIII)V", "Lcom/wispr/shared/flow/FlowState;", "uiState", "Lcom/wispr/connectivity/ConnectivityState;", "connectivityState", "Lcom/wispr/ui/view/XAnchor;", "dockedAnchor", "showCopyButton", "isMinimized", "useDotStyle", "FlowBarComposable", "(Lcom/wispr/shared/flow/FlowState;Lcom/wispr/ui/bubble/usecase/FlowBubbleUseCaseImpl;Lcom/wispr/connectivity/ConnectivityState;Lcom/wispr/ui/view/XAnchor;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ZZLyo0;II)V", "MinimizedBubbleComposable", "(Lyo0;I)V", "DotBubbleComposable", "toSnapTarget", "(Lcom/wispr/ui/view/XAnchor;)Lcom/wispr/ui/view/XAnchor;", "state", "transitionKey", "(Lcom/wispr/shared/flow/FlowState;ZZZ)I", "T", "Landroidx/compose/foundation/gestures/e;", "", "currentPosition", "closestAnchor", "(Landroidx/compose/foundation/gestures/e;F)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "STATE_FADE_IN_MS", "I", "MAX_BASE_TRANSITION_KEY", "COPY_BUTTON_KEY_OFFSET", "MINIMIZED_KEY_OFFSET", "DOT_KEY_OFFSET", "", "MINIMIZE_DELAY_MS", "J", "currentOnTap", "currentOnLongPress", "currentOnFingerUpAfterLongPress", "currentOnDragStart", "currentOnDragEnd", "currentIsGestureBlocked", "currentOnBlockedPress", "vw", "vh", "userSelectedAnchor", "userSelectedYAnchor", "Lkotlinx/coroutines/Job;", "snapJob", "Lcom/wispr/ui/bubble/BubbleRenderModel;", "renderModel", "frozenPttAnchor", "isPressed", "pressScale", "transitionHidden", "transitionGeneration", "lastTransitionKey", "lastScreenWidth", "lastScreenHeight", "fadeInAlpha", "audioLevel", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class FloatingBarKt {
    public static final int COPY_BUTTON_KEY_OFFSET = 9;
    public static final int DOT_KEY_OFFSET = 27;
    public static final int MAX_BASE_TRANSITION_KEY = 8;
    public static final int MINIMIZED_KEY_OFFSET = 18;
    private static final long MINIMIZE_DELAY_MS = 5000;
    private static final int STATE_FADE_IN_MS = 200;
    private static final String TAG = "FloatingBar";

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[XAnchor.values().length];
            try {
                iArr[XAnchor.LeftEdge.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XAnchor.Left.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[XAnchor.RightEdge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[XAnchor.Right.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[RepairKind.values().length];
            try {
                iArr2[RepairKind.Rebinding.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[RepairKind.PermissionRevoked.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[RepairKind.ServiceUnresponsive.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private static final void DotBubbleComposable(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1484261348);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            float flowBubbleShadowElevation = DimenKt.getFlowBubbleShadowElevation();
            e95 e95Var = f95.f17898a;
            x40.m20766a(AbstractC0119b.m636o(nx3.m17272q(nx3.m17278w(tf4.m19418I(xu3.f42743d, flowBubbleShadowElevation, e95Var, 0L, 0L, 24), e95Var), ColorKt.getFlowBubbleColor(), np3.f32564O), DpSize.INSTANCE.m22712getMediumD9Ej5fM()), gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(16);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DotBubbleComposable$lambda$0(int i, yo0 yo0Var, int i2) {
        DotBubbleComposable(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x08b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x092e  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0941  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0983  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x098e  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x09ab  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x09cf  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x09e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0a2f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0a61  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0a6f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0a85  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0a98  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0ace  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0adf  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0af0  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0b29  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0b44  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0b59  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0b74  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0ba4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0bbd  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0bc8  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0c03  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0c20 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0c38  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0c4d  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0cc7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0d1a  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0d4b  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0d95  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0e3f  */
    /* JADX WARN: Removed duplicated region for block: B:374:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0d99  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0d51  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0d1e  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0bf6  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0bcf  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0bc0  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0b66  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0b4f  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0b3c  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0b09  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0aa2  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0a63  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x09d2  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x09a0  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x094c  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0939  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0930  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0e17  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void FloatingBar(av3 av3Var, final FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, final Function2<? super Boolean, ? super Boolean, RecordingToggleResult> function2, final u52 u52Var, final int i, final int i2, final int i3, final int i4, int i5, int i6, fb2 fb2Var, boolean z, boolean z2, boolean z3, boolean z4, final Function1<? super FlowBubbleUIEvent, Unit> function1, Function0<Unit> function0, Function0<Boolean> function02, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, Function0<Boolean> function06, Function0<Unit> function07, yo0 yo0Var, final int i7, final int i8, final int i9, final int i10) {
        av3 av3Var2;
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
        final int i30;
        final fb2 fb2Var2;
        final boolean z5;
        final boolean z6;
        final boolean z7;
        final boolean z8;
        final Function0<Unit> function08;
        final Function0<Boolean> function09;
        final Function0<Unit> function010;
        final Function0<Unit> function011;
        final Function0<Unit> function012;
        final Function0<Boolean> function013;
        final Function0<Unit> function014;
        final av3 av3Var3;
        gp0 gp0Var;
        final int i31;
        t05 m11860u;
        fb2 fb2Var3;
        boolean z9;
        boolean z10;
        boolean z11;
        Function0<Unit> function015;
        Function0<Unit> function016;
        Function0<Boolean> function017;
        Function0<Boolean> function018;
        Function0<Unit> function019;
        Function0<Unit> function020;
        Function0<Unit> function021;
        Function0<Unit> function022;
        Function0<Unit> function023;
        Function0<Unit> function024;
        Function0<Boolean> function025;
        int i32;
        Function0<Boolean> function026;
        Function0<Unit> function027;
        Function0<Unit> function028;
        Function0<Unit> function029;
        fb2 fb2Var4;
        xu3 xu3Var;
        int i33;
        av3 av3Var4;
        int i34;
        int i35;
        boolean z12;
        Function0<Unit> function030;
        Function0<Boolean> function031;
        Function0<Unit> function032;
        Function0<Boolean> function033;
        Function0<Boolean> function034;
        int i36;
        uy3 uy3Var;
        boolean z13;
        boolean z14;
        int FloatingBar$lambda$18$1;
        boolean z15;
        uz0 uz0Var;
        qs5 qs5Var;
        Object obj;
        float f;
        fb2 fb2Var5;
        boolean z16;
        boolean z17;
        boolean z18;
        Object m11815Q;
        gp0 gp0Var2;
        BarConfig.LeftRightWithVerticalOffset leftRightWithVerticalOffset;
        fb2 fb2Var6;
        FlowState flowState;
        Object obj2;
        int i37;
        int i38;
        boolean z19;
        int i39;
        View view;
        int i40;
        xu3 xu3Var2;
        boolean z20;
        av3 av3Var5;
        boolean z21;
        float f2;
        float f3;
        CoroutineScope coroutineScope;
        XAnchor xAnchor;
        int i41;
        C0092e c0092e;
        int i42;
        C0092e c0092e2;
        int i43;
        boolean z22;
        Object obj3;
        C0092e c0092e3;
        C0092e c0092e4;
        zx3 zx3Var;
        boolean isHoldToDictate;
        Object m11815Q2;
        XAnchor FloatingBar$lambda$18$33;
        boolean m11834g;
        Object m11815Q3;
        boolean z23;
        boolean z24;
        zx3 zx3Var2;
        uy3 uy3Var2;
        boolean m11834g2;
        Object m11815Q4;
        int i44;
        boolean m11834g3;
        Object m11815Q5;
        Object m11815Q6;
        uy3 uy3Var3;
        FlowState flowState2;
        float f4;
        gp0 gp0Var3;
        Object m11815Q7;
        uy3 uy3Var4;
        Object m11815Q8;
        zx3 zx3Var3;
        Object m11815Q9;
        boolean z25;
        uy3 uy3Var5;
        int i45;
        boolean z26;
        boolean z27;
        boolean z28;
        Object obj4;
        zx3 zx3Var4;
        int transitionKey;
        boolean z29;
        Object m11815Q10;
        int i46;
        zx3 zx3Var5;
        Object m11815Q11;
        boolean z30;
        int i47;
        zx3 zx3Var6;
        boolean m11836h;
        Object m11815Q12;
        ri1 ri1Var;
        boolean m11826c;
        Object m11815Q13;
        Object m11815Q14;
        boolean m11828d;
        Object m11815Q15;
        fb2 fb2Var7;
        av3 m17272q;
        int i48;
        flowBubbleUseCaseImpl.getClass();
        function2.getClass();
        u52Var.getClass();
        function1.getClass();
        gp0 gp0Var4 = (gp0) yo0Var;
        gp0Var4.m11835g0(-903646185);
        int i49 = i10 & 1;
        if (i49 != 0) {
            i11 = i7 | 6;
            av3Var2 = av3Var;
        } else if ((i7 & 6) == 0) {
            av3Var2 = av3Var;
            i11 = (gp0Var4.m11832f(av3Var2) ? 4 : 2) | i7;
        } else {
            av3Var2 = av3Var;
            i11 = i7;
        }
        if ((i7 & 48) == 0) {
            i11 |= (i7 & 64) == 0 ? gp0Var4.m11832f(flowBubbleUseCaseImpl) : gp0Var4.m11836h(flowBubbleUseCaseImpl) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i11 |= gp0Var4.m11836h(function2) ? y13.f42929j : 128;
        }
        if ((i7 & 3072) == 0) {
            i11 |= gp0Var4.m11836h(u52Var) ? 2048 : 1024;
        }
        if ((i7 & 24576) == 0) {
            i11 |= gp0Var4.m11828d(i) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((i7 & 196608) == 0) {
            i11 |= gp0Var4.m11828d(i2) ? 131072 : 65536;
        }
        if ((i7 & 1572864) == 0) {
            i11 |= gp0Var4.m11828d(i3) ? 1048576 : 524288;
        }
        if ((i7 & 12582912) == 0) {
            i11 |= gp0Var4.m11828d(i4) ? 8388608 : 4194304;
        }
        int i50 = i10 & y13.f42929j;
        if (i50 != 0) {
            i11 |= 100663296;
        } else if ((i7 & 100663296) == 0) {
            i11 |= gp0Var4.m11828d(i5) ? 67108864 : 33554432;
        }
        int i51 = i10 & 512;
        int i52 = BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
        if (i51 != 0) {
            i11 |= WordLimitSheetLaunch.FLAGS;
        } else if ((i7 & WordLimitSheetLaunch.FLAGS) == 0) {
            i11 |= gp0Var4.m11828d(i6) ? 536870912 : 268435456;
        }
        if ((i8 & 6) == 0) {
            if ((i10 & 1024) == 0) {
                if ((i8 & 8) == 0 ? gp0Var4.m11832f(fb2Var) : gp0Var4.m11836h(fb2Var)) {
                    i48 = 4;
                    i12 = i48 | i8;
                }
            }
            i48 = 2;
            i12 = i48 | i8;
        } else {
            i12 = i8;
        }
        int i53 = i10 & 2048;
        if (i53 != 0) {
            i12 |= 48;
        } else if ((i8 & 48) == 0) {
            i13 = i53;
            i12 |= gp0Var4.m11834g(z) ? 32 : 16;
            i14 = i10 & 4096;
            if (i14 == 0) {
                i12 |= 384;
                i15 = i14;
            } else {
                i15 = i14;
                if ((i8 & 384) == 0) {
                    i12 |= gp0Var4.m11834g(z2) ? y13.f42929j : 128;
                    i16 = i10 & 8192;
                    if (i16 != 0) {
                        i12 |= 3072;
                        i17 = i16;
                    } else {
                        i17 = i16;
                        if ((i8 & 3072) == 0) {
                            i12 |= gp0Var4.m11834g(z3) ? 2048 : 1024;
                            i18 = i10 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
                            if (i18 == 0) {
                                i12 |= 24576;
                                i19 = i18;
                            } else {
                                i19 = i18;
                                if ((i8 & 24576) == 0) {
                                    i12 |= gp0Var4.m11834g(z4) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                                    if ((i8 & 196608) == 0) {
                                        i12 |= gp0Var4.m11836h(function1) ? 131072 : 65536;
                                    }
                                    i20 = i10 & ETagPayloadStore.CHUNK_CHARS;
                                    if (i20 != 0) {
                                        i12 |= 1572864;
                                    } else if ((i8 & 1572864) == 0) {
                                        i12 |= gp0Var4.m11836h(function0) ? 1048576 : 524288;
                                    }
                                    i21 = i10 & 131072;
                                    if (i21 != 0) {
                                        i12 |= 12582912;
                                    } else if ((i8 & 12582912) == 0) {
                                        i12 |= gp0Var4.m11836h(function02) ? 8388608 : 4194304;
                                    }
                                    i22 = i10 & ETagPayloadStore.WRITE_BUFFER_BYTES;
                                    if (i22 != 0) {
                                        i12 |= 100663296;
                                    } else if ((i8 & 100663296) == 0) {
                                        i12 |= gp0Var4.m11836h(function03) ? 67108864 : 33554432;
                                    }
                                    i23 = i10 & 524288;
                                    if (i23 != 0) {
                                        i12 |= WordLimitSheetLaunch.FLAGS;
                                    } else if ((i8 & WordLimitSheetLaunch.FLAGS) == 0) {
                                        if (gp0Var4.m11836h(function04)) {
                                            i52 = 536870912;
                                        }
                                        i12 |= i52;
                                    }
                                    i24 = i10 & 1048576;
                                    if (i24 != 0) {
                                        i25 = i9 | 6;
                                    } else if ((i9 & 6) == 0) {
                                        i25 = i9 | (gp0Var4.m11836h(function05) ? 4 : 2);
                                    } else {
                                        i25 = i9;
                                    }
                                    i26 = i10 & 2097152;
                                    if (i26 != 0) {
                                        i25 |= 48;
                                    } else if ((i9 & 48) == 0) {
                                        i25 |= gp0Var4.m11836h(function06) ? 32 : 16;
                                    }
                                    int i54 = i25;
                                    i27 = i10 & 4194304;
                                    if (i27 != 0) {
                                        i28 = i54 | 384;
                                    } else if ((i9 & 384) == 0) {
                                        i28 = i54 | (gp0Var4.m11836h(function07) ? y13.f42929j : 128);
                                    } else {
                                        i28 = i54;
                                    }
                                    i29 = i12;
                                    if (gp0Var4.m11817V(i11 & 1, ((i11 & 306783379) != 306783378 && (i29 & 306783379) == 306783378 && (i28 & 147) == 146) ? false : true)) {
                                        gp0Var4.m11823a0();
                                        int i55 = i7 & 1;
                                        xu3 xu3Var3 = xu3.f42743d;
                                        Object obj5 = xo0.f42596a;
                                        if (i55 == 0 || gp0Var4.m11801C()) {
                                            if (i49 != 0) {
                                                av3Var2 = xu3Var3;
                                            }
                                            int i56 = i50 != 0 ? 100 : i5;
                                            int i57 = i51 != 0 ? 35 : i6;
                                            if ((i10 & 1024) != 0) {
                                                fb2Var3 = (fb2) gp0Var4.m11840j(AbstractC0421m.f4874l);
                                                i29 &= -15;
                                            } else {
                                                fb2Var3 = fb2Var;
                                            }
                                            z9 = i13 != 0 ? false : z;
                                            z10 = i15 != 0 ? false : z2;
                                            boolean z31 = i17 != 0 ? false : z3;
                                            z11 = i19 != 0 ? false : z4;
                                            int i58 = i56;
                                            if (i20 != 0) {
                                                Object m11815Q16 = gp0Var4.m11815Q();
                                                if (m11815Q16 == obj5) {
                                                    m11815Q16 = new fn1(24);
                                                    gp0Var4.m11851o0(m11815Q16);
                                                }
                                                function015 = (Function0) m11815Q16;
                                            } else {
                                                function015 = function0;
                                            }
                                            if (i21 != 0) {
                                                Object m11815Q17 = gp0Var4.m11815Q();
                                                if (m11815Q17 == obj5) {
                                                    function016 = function015;
                                                    m11815Q17 = new fn1(25);
                                                    gp0Var4.m11851o0(m11815Q17);
                                                } else {
                                                    function016 = function015;
                                                }
                                                function017 = (Function0) m11815Q17;
                                            } else {
                                                function016 = function015;
                                                function017 = function02;
                                            }
                                            if (i22 != 0) {
                                                Object m11815Q18 = gp0Var4.m11815Q();
                                                if (m11815Q18 == obj5) {
                                                    function018 = function017;
                                                    m11815Q18 = new fn1(26);
                                                    gp0Var4.m11851o0(m11815Q18);
                                                } else {
                                                    function018 = function017;
                                                }
                                                function019 = (Function0) m11815Q18;
                                            } else {
                                                function018 = function017;
                                                function019 = function03;
                                            }
                                            if (i23 != 0) {
                                                Object m11815Q19 = gp0Var4.m11815Q();
                                                if (m11815Q19 == obj5) {
                                                    function020 = function019;
                                                    m11815Q19 = new fn1(27);
                                                    gp0Var4.m11851o0(m11815Q19);
                                                } else {
                                                    function020 = function019;
                                                }
                                                function021 = (Function0) m11815Q19;
                                            } else {
                                                function020 = function019;
                                                function021 = function04;
                                            }
                                            if (i24 != 0) {
                                                Object m11815Q20 = gp0Var4.m11815Q();
                                                if (m11815Q20 == obj5) {
                                                    function022 = function021;
                                                    m11815Q20 = new fn1(28);
                                                    gp0Var4.m11851o0(m11815Q20);
                                                } else {
                                                    function022 = function021;
                                                }
                                                function023 = (Function0) m11815Q20;
                                            } else {
                                                function022 = function021;
                                                function023 = function05;
                                            }
                                            if (i26 != 0) {
                                                Object m11815Q21 = gp0Var4.m11815Q();
                                                if (m11815Q21 == obj5) {
                                                    function024 = function023;
                                                    m11815Q21 = new fn1(29);
                                                    gp0Var4.m11851o0(m11815Q21);
                                                } else {
                                                    function024 = function023;
                                                }
                                                function025 = (Function0) m11815Q21;
                                            } else {
                                                function024 = function023;
                                                function025 = function06;
                                            }
                                            if (i27 != 0) {
                                                Object m11815Q22 = gp0Var4.m11815Q();
                                                if (m11815Q22 == obj5) {
                                                    function033 = function025;
                                                    m11815Q22 = new zx1(0);
                                                    gp0Var4.m11851o0(m11815Q22);
                                                } else {
                                                    function033 = function025;
                                                }
                                                Function0<Unit> function035 = (Function0) m11815Q22;
                                                i32 = i58;
                                                function026 = function018;
                                                function027 = function020;
                                                function028 = function022;
                                                function029 = function024;
                                                fb2Var4 = fb2Var3;
                                                xu3Var = xu3Var3;
                                                i33 = i57;
                                                i34 = i11;
                                                i35 = i29;
                                                z12 = z31;
                                                function031 = function033;
                                                function032 = function035;
                                                av3Var4 = av3Var2;
                                                function030 = function016;
                                            } else {
                                                Function0<Boolean> function036 = function025;
                                                i32 = i58;
                                                function026 = function018;
                                                function027 = function020;
                                                function028 = function022;
                                                function029 = function024;
                                                fb2Var4 = fb2Var3;
                                                xu3Var = xu3Var3;
                                                i33 = i57;
                                                av3Var4 = av3Var2;
                                                i34 = i11;
                                                i35 = i29;
                                                z12 = z31;
                                                function030 = function016;
                                                function031 = function036;
                                                function032 = function07;
                                            }
                                        } else {
                                            gp0Var4.m11820Y();
                                            if ((i10 & 1024) != 0) {
                                                i32 = i5;
                                                fb2Var4 = fb2Var;
                                                z9 = z;
                                                z10 = z2;
                                                z12 = z3;
                                                z11 = z4;
                                                function026 = function02;
                                                function027 = function03;
                                                function028 = function04;
                                                function029 = function05;
                                                function032 = function07;
                                                i35 = i29 & (-15);
                                                xu3Var = xu3Var3;
                                                av3Var4 = av3Var2;
                                                i34 = i11;
                                            } else {
                                                i32 = i5;
                                                fb2Var4 = fb2Var;
                                                z9 = z;
                                                z10 = z2;
                                                z12 = z3;
                                                z11 = z4;
                                                function026 = function02;
                                                function027 = function03;
                                                function028 = function04;
                                                function029 = function05;
                                                function032 = function07;
                                                xu3Var = xu3Var3;
                                                av3Var4 = av3Var2;
                                                i34 = i11;
                                                i35 = i29;
                                            }
                                            i33 = i6;
                                            function030 = function0;
                                            function031 = function06;
                                        }
                                        gp0Var4.m11856r();
                                        uy3 m989k = AbstractC0302h.m989k(function030, gp0Var4);
                                        uy3 m989k2 = AbstractC0302h.m989k(function026, gp0Var4);
                                        Function0<Boolean> function037 = function026;
                                        uy3 m989k3 = AbstractC0302h.m989k(function027, gp0Var4);
                                        Function0<Unit> function038 = function027;
                                        uy3 m989k4 = AbstractC0302h.m989k(function028, gp0Var4);
                                        Function0<Unit> function039 = function028;
                                        uy3 m989k5 = AbstractC0302h.m989k(function029, gp0Var4);
                                        Function0<Unit> function040 = function029;
                                        uy3 m989k6 = AbstractC0302h.m989k(function031, gp0Var4);
                                        uy3 m989k7 = AbstractC0302h.m989k(function032, gp0Var4);
                                        Function0<Unit> function041 = function032;
                                        c81 c81Var = (c81) gp0Var4.m11840j(AbstractC0421m.f4870h);
                                        boolean m11832f = gp0Var4.m11832f(c81Var);
                                        Function0<Unit> function042 = function030;
                                        Object m11815Q23 = gp0Var4.m11815Q();
                                        if (m11832f || m11815Q23 == obj5) {
                                            e13 e13Var = new e13(c81Var);
                                            function034 = function031;
                                            uz0 uz0Var2 = new uz0();
                                            uz0Var2.f39964a = e13Var;
                                            VarHandle.storeStoreFence();
                                            gp0Var4.m11851o0(uz0Var2);
                                            m11815Q23 = uz0Var2;
                                        } else {
                                            function034 = function031;
                                        }
                                        uz0 uz0Var3 = (uz0) m11815Q23;
                                        float mo571k0 = c81Var.mo571k0(100.0f);
                                        Object m11815Q24 = gp0Var4.m11815Q();
                                        if (m11815Q24 == obj5) {
                                            m11815Q24 = tj1.m19495i(EmptyCoroutineContext.f27357d, gp0Var4);
                                            gp0Var4.m11851o0(m11815Q24);
                                        }
                                        CoroutineScope coroutineScope2 = (CoroutineScope) m11815Q24;
                                        BarConfig.LeftRightWithVerticalOffset leftRightWithVerticalOffset2 = new BarConfig.LeftRightWithVerticalOffset("Docked left/right, full vertical range with flowBubbleHeight edge bounce");
                                        float mo571k02 = c81Var.mo571k0(DimenKt.getFlowBubbleHeight());
                                        boolean z32 = (i34 & 234881024) == 67108864;
                                        Object m11815Q25 = gp0Var4.m11815Q();
                                        if (z32 || m11815Q25 == obj5) {
                                            m11815Q25 = Integer.valueOf(i32 < 1 ? 1 : i32);
                                            gp0Var4.m11851o0(m11815Q25);
                                        }
                                        int intValue = ((Number) m11815Q25).intValue();
                                        View view2 = (View) gp0Var4.m11840j(AbstractC0415g.f4841f);
                                        int i59 = i32;
                                        av3 m18207Q = qa7.m18207Q(av3Var4, DimenKt.getFlowBubbleShadowPadding());
                                        av3 av3Var6 = av3Var4;
                                        qn3 m20769d = x40.m20769d(g26.f18716v, false);
                                        int hashCode = Long.hashCode(gp0Var4.f19555T);
                                        gj4 m11844l = gp0Var4.m11844l();
                                        av3 m1010d = AbstractC0308b.m1010d(gp0Var4, m18207Q);
                                        vo0.f40536a.getClass();
                                        Function0 function043 = C0370d.f4407b;
                                        gp0Var4.m11839i0();
                                        if (gp0Var4.f19554S) {
                                            gp0Var4.m11842k(function043);
                                        } else {
                                            gp0Var4.m11857r0();
                                        }
                                        ha4.m12129z(gp0Var4, m20769d, C0370d.f4412g);
                                        ha4.m12129z(gp0Var4, m11844l, C0370d.f4411f);
                                        ha4.m12122s(gp0Var4, Integer.valueOf(hashCode), C0370d.f4415j);
                                        ha4.m12126w(gp0Var4, C0370d.f4416k);
                                        ha4.m12129z(gp0Var4, m1010d, C0370d.f4409d);
                                        Object m11815Q26 = gp0Var4.m11815Q();
                                        if (m11815Q26 == obj5) {
                                            i36 = 0;
                                            m11815Q26 = new tg4(0);
                                            gp0Var4.m11851o0(m11815Q26);
                                        } else {
                                            i36 = 0;
                                        }
                                        zx3 zx3Var7 = (zx3) m11815Q26;
                                        Object m11815Q27 = gp0Var4.m11815Q();
                                        if (m11815Q27 == obj5) {
                                            m11815Q27 = new tg4(i36);
                                            gp0Var4.m11851o0(m11815Q27);
                                        }
                                        zx3 zx3Var8 = (zx3) m11815Q27;
                                        Object m11815Q28 = gp0Var4.m11815Q();
                                        if (m11815Q28 == obj5) {
                                            m11815Q28 = AbstractC0302h.m985g(leftRightWithVerticalOffset2.getInitialXAnchor());
                                            gp0Var4.m11851o0(m11815Q28);
                                        }
                                        uy3 uy3Var6 = (uy3) m11815Q28;
                                        Object m11815Q29 = gp0Var4.m11815Q();
                                        if (m11815Q29 == obj5) {
                                            m11815Q29 = new tg4(i33);
                                            gp0Var4.m11851o0(m11815Q29);
                                        }
                                        zx3 zx3Var9 = (zx3) m11815Q29;
                                        Object m11815Q30 = gp0Var4.m11815Q();
                                        if (m11815Q30 == obj5) {
                                            m11815Q30 = AbstractC0302h.m985g(null);
                                            gp0Var4.m11851o0(m11815Q30);
                                        }
                                        uy3 uy3Var7 = (uy3) m11815Q30;
                                        uy3 m1665b = AbstractC0498a.m1665b(flowBubbleUseCaseImpl.getBubbleRenderModelFlow(), gp0Var4, 0);
                                        FlowState flowState3 = FloatingBar$lambda$18$15(m1665b).getFlowState();
                                        if (!FloatingBar$lambda$18$15(m1665b).getShowCopyButton() || z9) {
                                            uy3Var = m989k5;
                                            z13 = false;
                                        } else {
                                            uy3Var = m989k5;
                                            z13 = true;
                                        }
                                        boolean isSearchField = FloatingBar$lambda$18$15(m1665b).isSearchField();
                                        Object m11815Q31 = gp0Var4.m11815Q();
                                        if (m11815Q31 == obj5) {
                                            m11815Q31 = AbstractC0302h.m985g(Boolean.FALSE);
                                            gp0Var4.m11851o0(m11815Q31);
                                        }
                                        uy3 uy3Var8 = (uy3) m11815Q31;
                                        boolean z33 = flowState3 instanceof FlowState.Ready;
                                        int i60 = i33;
                                        nz2 orCreateKotlinClass = f35.f17688a.getOrCreateKotlinClass(flowState3.getClass());
                                        int i61 = i34 & 112;
                                        boolean m11836h2 = (i61 == 32 || ((i34 & 64) != 0 && gp0Var4.m11836h(flowBubbleUseCaseImpl))) | gp0Var4.m11836h(view2) | gp0Var4.m11832f(flowState3);
                                        Object m11815Q32 = gp0Var4.m11815Q();
                                        int i62 = 15;
                                        Object obj6 = m11815Q32;
                                        if (m11836h2 || m11815Q32 == obj5) {
                                            C3385l5 c3385l5 = new C3385l5(i62);
                                            c3385l5.f29830e = flowBubbleUseCaseImpl;
                                            c3385l5.f29831i = view2;
                                            c3385l5.f29832v = flowState3;
                                            VarHandle.storeStoreFence();
                                            gp0Var4.m11851o0(c3385l5);
                                            obj6 = c3385l5;
                                        }
                                        tj1.m19488b(orCreateKotlinClass, (Function1) obj6, gp0Var4);
                                        boolean z34 = z10 && z11 && isSearchField;
                                        boolean z35 = FloatingBar$lambda$18$17(uy3Var8) && z33 && (z10 || z34);
                                        bf1 bubbleContentWidthDp = BubbleSizeKt.bubbleContentWidthDp(flowState3, z13, z35, z12);
                                        if (bubbleContentWidthDp != null) {
                                            z14 = z35;
                                            FloatingBar$lambda$18$1 = c81Var.mo560G(bubbleContentWidthDp.f7694d);
                                        } else {
                                            z14 = z35;
                                            FloatingBar$lambda$18$1 = FloatingBar$lambda$18$1(zx3Var7);
                                        }
                                        int i63 = FloatingBar$lambda$18$1;
                                        boolean m11828d2 = ((i34 & 57344) == 16384) | gp0Var4.m11828d(FloatingBar$lambda$18$1) | ((i34 & 3670016) == 1048576);
                                        Object m11815Q33 = gp0Var4.m11815Q();
                                        if (m11828d2 || m11815Q33 == obj5) {
                                            float f5 = i3;
                                            int i64 = i - i63;
                                            int i65 = i64 - i3;
                                            if (i65 < i3) {
                                                i65 = i3;
                                            }
                                            float m17291c = ny4.m17291c(i64);
                                            z15 = z12;
                                            ay1 ay1Var = new ay1();
                                            ay1Var.f7295d = f5;
                                            ay1Var.f7296e = i65;
                                            ay1Var.f7297i = m17291c;
                                            VarHandle.storeStoreFence();
                                            m11815Q33 = AbstractC0090c.m490b(ay1Var);
                                            gp0Var4.m11851o0(m11815Q33);
                                        } else {
                                            z15 = z12;
                                        }
                                        e21 e21Var = (e21) m11815Q33;
                                        int i66 = i34 & 458752;
                                        boolean m11828d3 = gp0Var4.m11828d(FloatingBar$lambda$18$4(zx3Var8)) | (i66 == 131072);
                                        Object m11815Q34 = gp0Var4.m11815Q();
                                        if (m11828d3 || m11815Q34 == obj5) {
                                            m11815Q34 = Float.valueOf(ny4.m17291c(i2));
                                            gp0Var4.m11851o0(m11815Q34);
                                        }
                                        float floatValue = ((Number) m11815Q34).floatValue();
                                        boolean m11826c2 = gp0Var4.m11826c(floatValue) | gp0Var4.m11828d(intValue);
                                        Object m11815Q35 = gp0Var4.m11815Q();
                                        if (m11826c2 || m11815Q35 == obj5) {
                                            m11815Q35 = Float.valueOf(intValue > 1 ? floatValue / (intValue - 1) : 0.0f);
                                            gp0Var4.m11851o0(m11815Q35);
                                        }
                                        float floatValue2 = ((Number) m11815Q35).floatValue();
                                        boolean m11828d4 = gp0Var4.m11828d(FloatingBar$lambda$18$4(zx3Var8)) | (i66 == 131072);
                                        Object m11815Q36 = gp0Var4.m11815Q();
                                        if (m11828d4 || m11815Q36 == obj5) {
                                            float f6 = intValue > 1 ? ((floatValue - mo571k02) - 0.0f) / (intValue - 1) : 0.0f;
                                            by1 by1Var = new by1();
                                            by1Var.f8291d = intValue;
                                            by1Var.f8292e = f6;
                                            VarHandle.storeStoreFence();
                                            m11815Q36 = AbstractC0090c.m490b(by1Var);
                                            gp0Var4.m11851o0(m11815Q36);
                                        }
                                        e21 e21Var2 = (e21) m11815Q36;
                                        qs5 m21723b0 = zx6.m21723b0(0.5f, 350.0f, null, 4);
                                        Object m11815Q37 = gp0Var4.m11815Q();
                                        if (m11815Q37 == obj5) {
                                            XAnchor initialXAnchor = leftRightWithVerticalOffset2.getInitialXAnchor();
                                            e21 m490b = AbstractC0090c.m490b(new in1(11));
                                            in1 in1Var = new in1(12);
                                            wx1 wx1Var = new wx1(0);
                                            f = mo571k0;
                                            wx1Var.f41876e = f;
                                            VarHandle.storeStoreFence();
                                            obj = AbstractC0090c.m489a(initialXAnchor, m490b, in1Var, wx1Var, m21723b0, uz0Var3);
                                            qs5Var = m21723b0;
                                            uz0Var = uz0Var3;
                                            gp0Var4.m11851o0(obj);
                                        } else {
                                            uz0Var = uz0Var3;
                                            qs5Var = m21723b0;
                                            obj = m11815Q37;
                                            f = mo571k0;
                                        }
                                        C0092e c0092e5 = (C0092e) obj;
                                        uz0 uz0Var4 = uz0Var;
                                        Object m11815Q38 = gp0Var4.m11815Q();
                                        if (m11815Q38 == obj5) {
                                            Integer valueOf = Integer.valueOf(i60);
                                            qs5 qs5Var2 = qs5Var;
                                            e21 m490b2 = AbstractC0090c.m490b(new in1(13));
                                            in1 in1Var2 = new in1(14);
                                            wx1 wx1Var2 = new wx1(1);
                                            wx1Var2.f41876e = f;
                                            VarHandle.storeStoreFence();
                                            m11815Q38 = AbstractC0090c.m489a(valueOf, m490b2, in1Var2, wx1Var2, qs5Var2, uz0Var4);
                                            gp0Var4.m11851o0(m11815Q38);
                                        }
                                        C0092e c0092e6 = (C0092e) m11815Q38;
                                        boolean m11836h3 = gp0Var4.m11836h(e21Var);
                                        Object m11815Q39 = gp0Var4.m11815Q();
                                        if (m11836h3 || m11815Q39 == obj5) {
                                            m11815Q39 = new FloatingBarKt$FloatingBar$8$2$1(c0092e5, e21Var, uy3Var6, null);
                                            gp0Var4.m11851o0(m11815Q39);
                                        }
                                        tj1.m19490d(gp0Var4, e21Var, (Function2) m11815Q39);
                                        boolean m11836h4 = gp0Var4.m11836h(e21Var2);
                                        Object m11815Q40 = gp0Var4.m11815Q();
                                        if (m11836h4 || m11815Q40 == obj5) {
                                            m11815Q40 = new FloatingBarKt$FloatingBar$8$3$1(c0092e6, e21Var2, zx3Var9, null);
                                            gp0Var4.m11851o0(m11815Q40);
                                        }
                                        tj1.m19490d(gp0Var4, e21Var2, (Function2) m11815Q40);
                                        Unit unit = Unit.f27308a;
                                        boolean m11832f2 = ((i34 & 1879048192) == 536870912) | (i61 == 32 || ((i34 & 64) != 0 && gp0Var4.m11836h(flowBubbleUseCaseImpl))) | gp0Var4.m11832f(leftRightWithVerticalOffset2);
                                        int i67 = i35;
                                        int i68 = (i67 & 14) ^ 6;
                                        if (i68 > 4) {
                                            fb2Var5 = fb2Var4;
                                            if (gp0Var4.m11836h(fb2Var5)) {
                                                z16 = m11832f2;
                                                z17 = true;
                                                z18 = z16 | z17;
                                                m11815Q = gp0Var4.m11815Q();
                                                if (!z18 || m11815Q == obj5) {
                                                    fb2 fb2Var8 = fb2Var5;
                                                    gp0Var2 = gp0Var4;
                                                    leftRightWithVerticalOffset = leftRightWithVerticalOffset2;
                                                    fb2Var6 = fb2Var8;
                                                    flowState = flowState3;
                                                    obj2 = obj5;
                                                    i37 = i68;
                                                    i38 = i61;
                                                    z19 = z13;
                                                    i39 = intValue;
                                                    view = view2;
                                                    i40 = i34;
                                                    xu3Var2 = xu3Var;
                                                    z20 = z15;
                                                    av3Var5 = av3Var6;
                                                    z21 = z14;
                                                    f2 = floatValue2;
                                                    f3 = floatValue;
                                                    coroutineScope = coroutineScope2;
                                                    xAnchor = null;
                                                    i41 = 8388608;
                                                    c0092e = c0092e6;
                                                    i42 = i67;
                                                    Object floatingBarKt$FloatingBar$8$4$1 = new FloatingBarKt$FloatingBar$8$4$1(flowBubbleUseCaseImpl, c0092e5, leftRightWithVerticalOffset, c0092e, i60, fb2Var6, uy3Var6, zx3Var9, null);
                                                    c0092e2 = c0092e5;
                                                    i43 = i60;
                                                    gp0Var2.m11851o0(floatingBarKt$FloatingBar$8$4$1);
                                                    m11815Q = floatingBarKt$FloatingBar$8$4$1;
                                                } else {
                                                    fb2 fb2Var9 = fb2Var5;
                                                    gp0Var2 = gp0Var4;
                                                    leftRightWithVerticalOffset = leftRightWithVerticalOffset2;
                                                    fb2Var6 = fb2Var9;
                                                    flowState = flowState3;
                                                    i37 = i68;
                                                    i38 = i61;
                                                    obj2 = obj5;
                                                    z19 = z13;
                                                    i39 = intValue;
                                                    view = view2;
                                                    i40 = i34;
                                                    xu3Var2 = xu3Var;
                                                    z20 = z15;
                                                    av3Var5 = av3Var6;
                                                    i43 = i60;
                                                    z21 = z14;
                                                    f2 = floatValue2;
                                                    f3 = floatValue;
                                                    coroutineScope = coroutineScope2;
                                                    xAnchor = null;
                                                    i41 = 8388608;
                                                    c0092e2 = c0092e5;
                                                    c0092e = c0092e6;
                                                    i42 = i67;
                                                }
                                                tj1.m19490d(gp0Var2, unit, (Function2) m11815Q);
                                                z22 = ((i40 & 7168) == 2048) | ((29360128 & i40) == i41);
                                                Object m11815Q41 = gp0Var2.m11815Q();
                                                if (z22) {
                                                    obj3 = obj2;
                                                } else {
                                                    obj3 = obj2;
                                                    if (m11815Q41 != obj3) {
                                                        c0092e4 = c0092e;
                                                        zx3Var = zx3Var7;
                                                        c0092e3 = c0092e2;
                                                        tj1.m19492f(c0092e3, c0092e4, (Function2) m11815Q41, gp0Var2);
                                                        uy3 m1665b2 = AbstractC0498a.m1665b(flowBubbleUseCaseImpl.getConnectivityStateFlow(), gp0Var2, 0);
                                                        isHoldToDictate = FlowStateExtKt.isHoldToDictate(flowState);
                                                        m11815Q2 = gp0Var2.m11815Q();
                                                        if (m11815Q2 == obj3) {
                                                            m11815Q2 = AbstractC0302h.m985g(xAnchor);
                                                            gp0Var2.m11851o0(m11815Q2);
                                                        }
                                                        uy3 uy3Var9 = (uy3) m11815Q2;
                                                        if (!isHoldToDictate && FloatingBar$lambda$18$33(uy3Var9) == null) {
                                                            uy3Var9.setValue(FloatingBar$lambda$18$7(uy3Var6));
                                                        } else if (!isHoldToDictate) {
                                                            uy3Var9.setValue(xAnchor);
                                                            FloatingBar$lambda$18$33 = FloatingBar$lambda$18$33(uy3Var9);
                                                            if (FloatingBar$lambda$18$33 == null) {
                                                                FloatingBar$lambda$18$33 = FloatingBar$lambda$18$7(uy3Var6);
                                                            }
                                                            Boolean valueOf2 = Boolean.valueOf(z33);
                                                            Boolean valueOf3 = Boolean.valueOf(z10);
                                                            C0092e c0092e7 = c0092e3;
                                                            Boolean valueOf4 = Boolean.valueOf(z34);
                                                            C0092e c0092e8 = c0092e4;
                                                            int i69 = i42 & 896;
                                                            m11834g = gp0Var2.m11834g(z33) | (i69 == 256) | gp0Var2.m11834g(z34);
                                                            m11815Q3 = gp0Var2.m11815Q();
                                                            if (!m11834g || m11815Q3 == obj3) {
                                                                z23 = z34;
                                                                boolean z36 = z10;
                                                                m11815Q3 = new FloatingBarKt$FloatingBar$8$6$1(z33, z36, z23, uy3Var8, null);
                                                                z24 = z36;
                                                                zx3Var2 = zx3Var9;
                                                                uy3Var2 = uy3Var8;
                                                                gp0Var2.m11851o0(m11815Q3);
                                                            } else {
                                                                zx3Var2 = zx3Var9;
                                                                z23 = z34;
                                                                z24 = z10;
                                                                uy3Var2 = uy3Var8;
                                                            }
                                                            tj1.m19491e(valueOf2, valueOf3, valueOf4, (Function2) m11815Q3, gp0Var2);
                                                            Boolean valueOf5 = Boolean.valueOf(z23);
                                                            Boolean valueOf6 = Boolean.valueOf(z33);
                                                            boolean z37 = z23;
                                                            m11834g2 = gp0Var2.m11834g(z37) | gp0Var2.m11834g(z33);
                                                            XAnchor xAnchor2 = FloatingBar$lambda$18$33;
                                                            m11815Q4 = gp0Var2.m11815Q();
                                                            if (!m11834g2 || m11815Q4 == obj3) {
                                                                i44 = i40;
                                                                m11815Q4 = new FloatingBarKt$FloatingBar$8$7$1(z37, z33, uy3Var2, null);
                                                                gp0Var2.m11851o0(m11815Q4);
                                                            } else {
                                                                i44 = i40;
                                                            }
                                                            tj1.m19492f(valueOf5, valueOf6, (Function2) m11815Q4, gp0Var2);
                                                            Object[] objArr = {Boolean.valueOf(z33), Boolean.valueOf(FloatingBar$lambda$18$17(uy3Var2)), Boolean.valueOf(z24), Boolean.valueOf(z37)};
                                                            m11834g3 = (i69 == 256) | gp0Var2.m11834g(z33);
                                                            m11815Q5 = gp0Var2.m11815Q();
                                                            if (!m11834g3 || m11815Q5 == obj3) {
                                                                m11815Q5 = new FloatingBarKt$FloatingBar$8$8$1(z24, z33, uy3Var2, null);
                                                                gp0Var2.m11851o0(m11815Q5);
                                                            }
                                                            tj1.m19493g(objArr, (Function2) m11815Q5, gp0Var2);
                                                            m11815Q6 = gp0Var2.m11815Q();
                                                            if (m11815Q6 == obj3) {
                                                                m11815Q6 = AbstractC0302h.m985g(Boolean.FALSE);
                                                                gp0Var2.m11851o0(m11815Q6);
                                                            }
                                                            uy3Var3 = (uy3) m11815Q6;
                                                            if (FloatingBar$lambda$18$39(uy3Var3)) {
                                                                flowState2 = flowState;
                                                                if (flowState2 instanceof FlowState.Ready) {
                                                                    f4 = 0.95f;
                                                                    hx0 hx0Var = si1.f37591a;
                                                                    gp0Var3 = gp0Var2;
                                                                    zt5 m398b = AbstractC0055b.m398b(f4, zx6.m21727d0(100, 0, hx0Var, 2), "bubblePressScale", gp0Var3, 3072, 20);
                                                                    m11815Q7 = gp0Var3.m11815Q();
                                                                    if (m11815Q7 == obj3) {
                                                                        m11815Q7 = AbstractC0302h.m985g(Boolean.FALSE);
                                                                        gp0Var3.m11851o0(m11815Q7);
                                                                    }
                                                                    uy3Var4 = (uy3) m11815Q7;
                                                                    m11815Q8 = gp0Var3.m11815Q();
                                                                    if (m11815Q8 == obj3) {
                                                                        m11815Q8 = new tg4(0);
                                                                        gp0Var3.m11851o0(m11815Q8);
                                                                    }
                                                                    zx3Var3 = (zx3) m11815Q8;
                                                                    m11815Q9 = gp0Var3.m11815Q();
                                                                    if (m11815Q9 != obj3) {
                                                                        uy3Var5 = uy3Var2;
                                                                        i45 = i42;
                                                                        z25 = z19;
                                                                        z27 = z20;
                                                                        z28 = z21;
                                                                        z26 = z24;
                                                                        obj4 = new tg4(transitionKey(flowState2, z25, z28, z27));
                                                                        gp0Var3.m11851o0(obj4);
                                                                    } else {
                                                                        z25 = z19;
                                                                        uy3Var5 = uy3Var2;
                                                                        i45 = i42;
                                                                        z26 = z24;
                                                                        z27 = z20;
                                                                        z28 = z21;
                                                                        obj4 = m11815Q9;
                                                                    }
                                                                    zx3Var4 = (zx3) obj4;
                                                                    transitionKey = transitionKey(flowState2, z25, z28, z27);
                                                                    FlowState flowState4 = flowState2;
                                                                    if (transitionKey == FloatingBar$lambda$18$49(zx3Var4)) {
                                                                        FloatingBar$lambda$18$44(uy3Var4, true);
                                                                        z29 = true;
                                                                        FloatingBar$lambda$18$47(zx3Var3, FloatingBar$lambda$18$46(zx3Var3) + 1);
                                                                        FloatingBar$lambda$18$50(zx3Var4, transitionKey);
                                                                    } else {
                                                                        z29 = true;
                                                                    }
                                                                    m11815Q10 = gp0Var3.m11815Q();
                                                                    if (m11815Q10 != obj3) {
                                                                        i46 = i;
                                                                        m11815Q10 = new tg4(i46);
                                                                        gp0Var3.m11851o0(m11815Q10);
                                                                    } else {
                                                                        i46 = i;
                                                                    }
                                                                    zx3Var5 = (zx3) m11815Q10;
                                                                    m11815Q11 = gp0Var3.m11815Q();
                                                                    if (m11815Q11 != obj3) {
                                                                        z30 = z25;
                                                                        i47 = i2;
                                                                        m11815Q11 = new tg4(i47);
                                                                        gp0Var3.m11851o0(m11815Q11);
                                                                    } else {
                                                                        z30 = z25;
                                                                        i47 = i2;
                                                                    }
                                                                    zx3Var6 = (zx3) m11815Q11;
                                                                    boolean z38 = z28;
                                                                    if (i46 == FloatingBar$lambda$18$52(zx3Var5) || i47 != FloatingBar$lambda$18$55(zx3Var6)) {
                                                                        boolean z39 = z29;
                                                                        FloatingBar$lambda$18$44(uy3Var4, z39);
                                                                        z29 = z39;
                                                                        FloatingBar$lambda$18$47(zx3Var3, FloatingBar$lambda$18$46(zx3Var3) + 1);
                                                                        FloatingBar$lambda$18$53(zx3Var5, i46);
                                                                        FloatingBar$lambda$18$56(zx3Var6, i47);
                                                                    }
                                                                    Integer valueOf7 = Integer.valueOf(FloatingBar$lambda$18$46(zx3Var3));
                                                                    View view3 = view;
                                                                    m11836h = gp0Var3.m11836h(view3);
                                                                    m11815Q12 = gp0Var3.m11815Q();
                                                                    if (!m11836h || m11815Q12 == obj3) {
                                                                        ri1Var = null;
                                                                        m11815Q12 = new FloatingBarKt$FloatingBar$8$9$1(zx3Var3, view3, uy3Var4, null);
                                                                        gp0Var3.m11851o0(m11815Q12);
                                                                    } else {
                                                                        ri1Var = null;
                                                                    }
                                                                    tj1.m19490d(gp0Var3, valueOf7, (Function2) m11815Q12);
                                                                    float FloatingBar$lambda$18$58 = FloatingBar$lambda$18$43(uy3Var4) ? 0.0f : FloatingBar$lambda$18$58(AbstractC0055b.m398b(!FloatingBar$lambda$18$43(uy3Var4) ? 0.0f : 1.0f, !FloatingBar$lambda$18$43(uy3Var4) ? zx6.m21727d0(0, 0, ri1Var, 6) : zx6.m21727d0(200, 0, hx0Var, 2), "fadeInAlpha", gp0Var3, 3072, 20));
                                                                    t10 t10Var = (FloatingBar$lambda$18$7(uy3Var6) != XAnchor.Right || FloatingBar$lambda$18$7(uy3Var6) == XAnchor.RightEdge) ? g26.f18688V : g26.f18686T;
                                                                    m11826c = gp0Var3.m11826c(FloatingBar$lambda$18$58) | gp0Var3.m11832f(m398b);
                                                                    m11815Q13 = gp0Var3.m11815Q();
                                                                    if (!m11826c || m11815Q13 == obj3) {
                                                                        m11815Q13 = new xx1(FloatingBar$lambda$18$58, m398b);
                                                                        gp0Var3.m11851o0(m11815Q13);
                                                                    }
                                                                    xu3 xu3Var4 = xu3Var2;
                                                                    av3 m1095a = AbstractC0329d.m1095a(xu3Var4, (Function1) m11815Q13);
                                                                    m11815Q14 = gp0Var3.m11815Q();
                                                                    if (m11815Q14 == obj3) {
                                                                        m11815Q14 = new C3889y(zx3Var, zx3Var8);
                                                                        gp0Var3.m11851o0(m11815Q14);
                                                                    }
                                                                    av3 m17237S = nx3.m17237S(m1095a, (Function1) m11815Q14);
                                                                    if ((i37 > 4 || !gp0Var3.m11836h(fb2Var6)) && (i45 & 6) != 4) {
                                                                        z29 = false;
                                                                    }
                                                                    uy3 uy3Var10 = uy3Var;
                                                                    float f7 = f2;
                                                                    boolean m11832f3 = z29 | gp0Var3.m11832f(m989k4) | gp0Var3.m11832f(uy3Var10) | gp0Var3.m11832f(leftRightWithVerticalOffset) | gp0Var3.m11826c(f7) | gp0Var3.m11826c(mo571k02);
                                                                    int i70 = i39;
                                                                    BarConfig.LeftRightWithVerticalOffset leftRightWithVerticalOffset3 = leftRightWithVerticalOffset;
                                                                    float f8 = f3;
                                                                    m11828d = m11832f3 | gp0Var3.m11828d(i70) | gp0Var3.m11826c(f8) | gp0Var3.m11836h(coroutineScope) | gp0Var3.m11832f(m989k6) | gp0Var3.m11832f(m989k7) | gp0Var3.m11832f(m989k) | gp0Var3.m11832f(m989k2) | gp0Var3.m11832f(m989k3);
                                                                    m11815Q15 = gp0Var3.m11815Q();
                                                                    if (!m11828d || m11815Q15 == obj3) {
                                                                        fb2 fb2Var10 = fb2Var6;
                                                                        m11815Q15 = new C2204a(uy3Var3, m989k6, fb2Var10, uy3Var7, m989k4, c0092e7, c0092e8, uy3Var10, leftRightWithVerticalOffset3, f7, mo571k02, i70, f8, coroutineScope, uy3Var6, zx3Var2, m989k7, uy3Var5, m989k, m989k2, m989k3);
                                                                        fb2Var7 = fb2Var10;
                                                                        gp0Var3.m11851o0(m11815Q15);
                                                                    } else {
                                                                        fb2Var7 = fb2Var6;
                                                                    }
                                                                    av3 m11970a = h06.m11970a(m17237S, unit, (PointerInputEventHandler) m11815Q15);
                                                                    int i71 = wk0.f41521n;
                                                                    m17272q = nx3.m17272q(m11970a, w86.m20421t(), np3.f32564O);
                                                                    ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, t10Var, gp0Var3, 0);
                                                                    int hashCode2 = Long.hashCode(np3.m17093G(gp0Var3));
                                                                    gj4 m11799A = gp0Var3.m11799A();
                                                                    av3 m1010d2 = AbstractC0308b.m1010d(gp0Var3, m17272q);
                                                                    Function0 m1269b = C0370d.m1269b();
                                                                    gp0Var3.m11839i0();
                                                                    if (gp0Var3.m11803E()) {
                                                                        gp0Var3.m11857r0();
                                                                    } else {
                                                                        gp0Var3.m11842k(m1269b);
                                                                    }
                                                                    ha4.m12129z(gp0Var3, m17638a, C0370d.m1271d());
                                                                    ha4.m12129z(gp0Var3, m11799A, C0370d.m1273f());
                                                                    ha4.m12122s(gp0Var3, Integer.valueOf(hashCode2), C0370d.m1270c());
                                                                    ha4.m12126w(gp0Var3, C0370d.m1268a());
                                                                    ha4.m12129z(gp0Var3, m1010d2, C0370d.m1272e());
                                                                    av3 m644w = !z38 ? AbstractC0119b.m644w(xu3Var4, null, 3) : bubbleContentWidthDp != null ? AbstractC0119b.m631j(AbstractC0119b.m635n(xu3Var4, bubbleContentWidthDp.f7694d), DimenKt.getFlowBubbleHeight()) : AbstractC0119b.m645x(AbstractC0119b.m628g(xu3Var4, DimenKt.getFlowBubbleHeight()), null, 3);
                                                                    qn3 m20769d2 = x40.m20769d(g26.f18681O, false);
                                                                    int hashCode3 = Long.hashCode(np3.m17093G(gp0Var3));
                                                                    gj4 m11799A2 = gp0Var3.m11799A();
                                                                    av3 m1010d3 = AbstractC0308b.m1010d(gp0Var3, m644w);
                                                                    Function0 m1269b2 = C0370d.m1269b();
                                                                    gp0Var3.m11839i0();
                                                                    if (gp0Var3.m11803E()) {
                                                                        gp0Var3.m11857r0();
                                                                    } else {
                                                                        gp0Var3.m11842k(m1269b2);
                                                                    }
                                                                    ha4.m12129z(gp0Var3, m20769d2, C0370d.m1271d());
                                                                    ha4.m12129z(gp0Var3, m11799A2, C0370d.m1273f());
                                                                    ha4.m12122s(gp0Var3, Integer.valueOf(hashCode3), C0370d.m1270c());
                                                                    ha4.m12126w(gp0Var3, C0370d.m1268a());
                                                                    ha4.m12129z(gp0Var3, m1010d3, C0370d.m1272e());
                                                                    boolean z40 = z27;
                                                                    FlowBarComposable(flowState4, flowBubbleUseCaseImpl, FloatingBar$lambda$18$31(m1665b2), xAnchor2, z30, function2, function1, z38, z40, gp0Var3, (FlowBubbleUseCaseImpl.$stable << 3) | i38 | ((i44 << 9) & 458752) | ((i45 << 3) & 3670016) | ((i45 << 15) & 234881024), 0);
                                                                    gp0Var3.m11858s();
                                                                    gp0Var3.m11858s();
                                                                    gp0Var3.m11858s();
                                                                    z7 = z40;
                                                                    gp0Var = gp0Var3;
                                                                    fb2Var2 = fb2Var7;
                                                                    av3Var3 = av3Var5;
                                                                    i30 = i43;
                                                                    z8 = z11;
                                                                    function09 = function037;
                                                                    function010 = function038;
                                                                    function011 = function039;
                                                                    function012 = function040;
                                                                    function014 = function041;
                                                                    function013 = function034;
                                                                    z5 = z9;
                                                                    i31 = i59;
                                                                    function08 = function042;
                                                                    z6 = z26;
                                                                }
                                                            } else {
                                                                flowState2 = flowState;
                                                            }
                                                            f4 = 1.0f;
                                                            hx0 hx0Var2 = si1.f37591a;
                                                            gp0Var3 = gp0Var2;
                                                            zt5 m398b2 = AbstractC0055b.m398b(f4, zx6.m21727d0(100, 0, hx0Var2, 2), "bubblePressScale", gp0Var3, 3072, 20);
                                                            m11815Q7 = gp0Var3.m11815Q();
                                                            if (m11815Q7 == obj3) {
                                                            }
                                                            uy3Var4 = (uy3) m11815Q7;
                                                            m11815Q8 = gp0Var3.m11815Q();
                                                            if (m11815Q8 == obj3) {
                                                            }
                                                            zx3Var3 = (zx3) m11815Q8;
                                                            m11815Q9 = gp0Var3.m11815Q();
                                                            if (m11815Q9 != obj3) {
                                                            }
                                                            zx3Var4 = (zx3) obj4;
                                                            transitionKey = transitionKey(flowState2, z25, z28, z27);
                                                            FlowState flowState42 = flowState2;
                                                            if (transitionKey == FloatingBar$lambda$18$49(zx3Var4)) {
                                                            }
                                                            m11815Q10 = gp0Var3.m11815Q();
                                                            if (m11815Q10 != obj3) {
                                                            }
                                                            zx3Var5 = (zx3) m11815Q10;
                                                            m11815Q11 = gp0Var3.m11815Q();
                                                            if (m11815Q11 != obj3) {
                                                            }
                                                            zx3Var6 = (zx3) m11815Q11;
                                                            boolean z382 = z28;
                                                            if (i46 == FloatingBar$lambda$18$52(zx3Var5)) {
                                                            }
                                                            boolean z392 = z29;
                                                            FloatingBar$lambda$18$44(uy3Var4, z392);
                                                            z29 = z392;
                                                            FloatingBar$lambda$18$47(zx3Var3, FloatingBar$lambda$18$46(zx3Var3) + 1);
                                                            FloatingBar$lambda$18$53(zx3Var5, i46);
                                                            FloatingBar$lambda$18$56(zx3Var6, i47);
                                                            Integer valueOf72 = Integer.valueOf(FloatingBar$lambda$18$46(zx3Var3));
                                                            View view32 = view;
                                                            m11836h = gp0Var3.m11836h(view32);
                                                            m11815Q12 = gp0Var3.m11815Q();
                                                            if (m11836h) {
                                                            }
                                                            ri1Var = null;
                                                            m11815Q12 = new FloatingBarKt$FloatingBar$8$9$1(zx3Var3, view32, uy3Var4, null);
                                                            gp0Var3.m11851o0(m11815Q12);
                                                            tj1.m19490d(gp0Var3, valueOf72, (Function2) m11815Q12);
                                                            float FloatingBar$lambda$18$582 = FloatingBar$lambda$18$43(uy3Var4) ? 0.0f : FloatingBar$lambda$18$58(AbstractC0055b.m398b(!FloatingBar$lambda$18$43(uy3Var4) ? 0.0f : 1.0f, !FloatingBar$lambda$18$43(uy3Var4) ? zx6.m21727d0(0, 0, ri1Var, 6) : zx6.m21727d0(200, 0, hx0Var2, 2), "fadeInAlpha", gp0Var3, 3072, 20));
                                                            if (FloatingBar$lambda$18$7(uy3Var6) != XAnchor.Right) {
                                                            }
                                                            m11826c = gp0Var3.m11826c(FloatingBar$lambda$18$582) | gp0Var3.m11832f(m398b2);
                                                            m11815Q13 = gp0Var3.m11815Q();
                                                            if (!m11826c) {
                                                            }
                                                            m11815Q13 = new xx1(FloatingBar$lambda$18$582, m398b2);
                                                            gp0Var3.m11851o0(m11815Q13);
                                                            xu3 xu3Var42 = xu3Var2;
                                                            av3 m1095a2 = AbstractC0329d.m1095a(xu3Var42, (Function1) m11815Q13);
                                                            m11815Q14 = gp0Var3.m11815Q();
                                                            if (m11815Q14 == obj3) {
                                                            }
                                                            av3 m17237S2 = nx3.m17237S(m1095a2, (Function1) m11815Q14);
                                                            if (i37 > 4) {
                                                            }
                                                            z29 = false;
                                                            uy3 uy3Var102 = uy3Var;
                                                            float f72 = f2;
                                                            boolean m11832f32 = z29 | gp0Var3.m11832f(m989k4) | gp0Var3.m11832f(uy3Var102) | gp0Var3.m11832f(leftRightWithVerticalOffset) | gp0Var3.m11826c(f72) | gp0Var3.m11826c(mo571k02);
                                                            int i702 = i39;
                                                            BarConfig.LeftRightWithVerticalOffset leftRightWithVerticalOffset32 = leftRightWithVerticalOffset;
                                                            float f82 = f3;
                                                            m11828d = m11832f32 | gp0Var3.m11828d(i702) | gp0Var3.m11826c(f82) | gp0Var3.m11836h(coroutineScope) | gp0Var3.m11832f(m989k6) | gp0Var3.m11832f(m989k7) | gp0Var3.m11832f(m989k) | gp0Var3.m11832f(m989k2) | gp0Var3.m11832f(m989k3);
                                                            m11815Q15 = gp0Var3.m11815Q();
                                                            if (m11828d) {
                                                            }
                                                            fb2 fb2Var102 = fb2Var6;
                                                            m11815Q15 = new C2204a(uy3Var3, m989k6, fb2Var102, uy3Var7, m989k4, c0092e7, c0092e8, uy3Var102, leftRightWithVerticalOffset32, f72, mo571k02, i702, f82, coroutineScope, uy3Var6, zx3Var2, m989k7, uy3Var5, m989k, m989k2, m989k3);
                                                            fb2Var7 = fb2Var102;
                                                            gp0Var3.m11851o0(m11815Q15);
                                                            av3 m11970a2 = h06.m11970a(m17237S2, unit, (PointerInputEventHandler) m11815Q15);
                                                            int i712 = wk0.f41521n;
                                                            m17272q = nx3.m17272q(m11970a2, w86.m20421t(), np3.f32564O);
                                                            ql0 m17638a2 = ol0.m17638a(AbstractC3839wo.f41611c, t10Var, gp0Var3, 0);
                                                            int hashCode22 = Long.hashCode(np3.m17093G(gp0Var3));
                                                            gj4 m11799A3 = gp0Var3.m11799A();
                                                            av3 m1010d22 = AbstractC0308b.m1010d(gp0Var3, m17272q);
                                                            Function0 m1269b3 = C0370d.m1269b();
                                                            gp0Var3.m11839i0();
                                                            if (gp0Var3.m11803E()) {
                                                            }
                                                            ha4.m12129z(gp0Var3, m17638a2, C0370d.m1271d());
                                                            ha4.m12129z(gp0Var3, m11799A3, C0370d.m1273f());
                                                            ha4.m12122s(gp0Var3, Integer.valueOf(hashCode22), C0370d.m1270c());
                                                            ha4.m12126w(gp0Var3, C0370d.m1268a());
                                                            ha4.m12129z(gp0Var3, m1010d22, C0370d.m1272e());
                                                            if (!z382) {
                                                            }
                                                            qn3 m20769d22 = x40.m20769d(g26.f18681O, false);
                                                            int hashCode32 = Long.hashCode(np3.m17093G(gp0Var3));
                                                            gj4 m11799A22 = gp0Var3.m11799A();
                                                            av3 m1010d32 = AbstractC0308b.m1010d(gp0Var3, m644w);
                                                            Function0 m1269b22 = C0370d.m1269b();
                                                            gp0Var3.m11839i0();
                                                            if (gp0Var3.m11803E()) {
                                                            }
                                                            ha4.m12129z(gp0Var3, m20769d22, C0370d.m1271d());
                                                            ha4.m12129z(gp0Var3, m11799A22, C0370d.m1273f());
                                                            ha4.m12122s(gp0Var3, Integer.valueOf(hashCode32), C0370d.m1270c());
                                                            ha4.m12126w(gp0Var3, C0370d.m1268a());
                                                            ha4.m12129z(gp0Var3, m1010d32, C0370d.m1272e());
                                                            boolean z402 = z27;
                                                            FlowBarComposable(flowState42, flowBubbleUseCaseImpl, FloatingBar$lambda$18$31(m1665b2), xAnchor2, z30, function2, function1, z382, z402, gp0Var3, (FlowBubbleUseCaseImpl.$stable << 3) | i38 | ((i44 << 9) & 458752) | ((i45 << 3) & 3670016) | ((i45 << 15) & 234881024), 0);
                                                            gp0Var3.m11858s();
                                                            gp0Var3.m11858s();
                                                            gp0Var3.m11858s();
                                                            z7 = z402;
                                                            gp0Var = gp0Var3;
                                                            fb2Var2 = fb2Var7;
                                                            av3Var3 = av3Var5;
                                                            i30 = i43;
                                                            z8 = z11;
                                                            function09 = function037;
                                                            function010 = function038;
                                                            function011 = function039;
                                                            function012 = function040;
                                                            function014 = function041;
                                                            function013 = function034;
                                                            z5 = z9;
                                                            i31 = i59;
                                                            function08 = function042;
                                                            z6 = z26;
                                                        }
                                                        FloatingBar$lambda$18$33 = FloatingBar$lambda$18$33(uy3Var9);
                                                        if (FloatingBar$lambda$18$33 == null) {
                                                        }
                                                        Boolean valueOf22 = Boolean.valueOf(z33);
                                                        Boolean valueOf32 = Boolean.valueOf(z10);
                                                        C0092e c0092e72 = c0092e3;
                                                        Boolean valueOf42 = Boolean.valueOf(z34);
                                                        C0092e c0092e82 = c0092e4;
                                                        int i692 = i42 & 896;
                                                        m11834g = gp0Var2.m11834g(z33) | (i692 == 256) | gp0Var2.m11834g(z34);
                                                        m11815Q3 = gp0Var2.m11815Q();
                                                        if (m11834g) {
                                                        }
                                                        z23 = z34;
                                                        boolean z362 = z10;
                                                        m11815Q3 = new FloatingBarKt$FloatingBar$8$6$1(z33, z362, z23, uy3Var8, null);
                                                        z24 = z362;
                                                        zx3Var2 = zx3Var9;
                                                        uy3Var2 = uy3Var8;
                                                        gp0Var2.m11851o0(m11815Q3);
                                                        tj1.m19491e(valueOf22, valueOf32, valueOf42, (Function2) m11815Q3, gp0Var2);
                                                        Boolean valueOf52 = Boolean.valueOf(z23);
                                                        Boolean valueOf62 = Boolean.valueOf(z33);
                                                        boolean z372 = z23;
                                                        m11834g2 = gp0Var2.m11834g(z372) | gp0Var2.m11834g(z33);
                                                        XAnchor xAnchor22 = FloatingBar$lambda$18$33;
                                                        m11815Q4 = gp0Var2.m11815Q();
                                                        if (m11834g2) {
                                                        }
                                                        i44 = i40;
                                                        m11815Q4 = new FloatingBarKt$FloatingBar$8$7$1(z372, z33, uy3Var2, null);
                                                        gp0Var2.m11851o0(m11815Q4);
                                                        tj1.m19492f(valueOf52, valueOf62, (Function2) m11815Q4, gp0Var2);
                                                        Object[] objArr2 = {Boolean.valueOf(z33), Boolean.valueOf(FloatingBar$lambda$18$17(uy3Var2)), Boolean.valueOf(z24), Boolean.valueOf(z372)};
                                                        m11834g3 = (i692 == 256) | gp0Var2.m11834g(z33);
                                                        m11815Q5 = gp0Var2.m11815Q();
                                                        if (!m11834g3) {
                                                        }
                                                        m11815Q5 = new FloatingBarKt$FloatingBar$8$8$1(z24, z33, uy3Var2, null);
                                                        gp0Var2.m11851o0(m11815Q5);
                                                        tj1.m19493g(objArr2, (Function2) m11815Q5, gp0Var2);
                                                        m11815Q6 = gp0Var2.m11815Q();
                                                        if (m11815Q6 == obj3) {
                                                        }
                                                        uy3Var3 = (uy3) m11815Q6;
                                                        if (FloatingBar$lambda$18$39(uy3Var3)) {
                                                        }
                                                        f4 = 1.0f;
                                                        hx0 hx0Var22 = si1.f37591a;
                                                        gp0Var3 = gp0Var2;
                                                        zt5 m398b22 = AbstractC0055b.m398b(f4, zx6.m21727d0(100, 0, hx0Var22, 2), "bubblePressScale", gp0Var3, 3072, 20);
                                                        m11815Q7 = gp0Var3.m11815Q();
                                                        if (m11815Q7 == obj3) {
                                                        }
                                                        uy3Var4 = (uy3) m11815Q7;
                                                        m11815Q8 = gp0Var3.m11815Q();
                                                        if (m11815Q8 == obj3) {
                                                        }
                                                        zx3Var3 = (zx3) m11815Q8;
                                                        m11815Q9 = gp0Var3.m11815Q();
                                                        if (m11815Q9 != obj3) {
                                                        }
                                                        zx3Var4 = (zx3) obj4;
                                                        transitionKey = transitionKey(flowState2, z25, z28, z27);
                                                        FlowState flowState422 = flowState2;
                                                        if (transitionKey == FloatingBar$lambda$18$49(zx3Var4)) {
                                                        }
                                                        m11815Q10 = gp0Var3.m11815Q();
                                                        if (m11815Q10 != obj3) {
                                                        }
                                                        zx3Var5 = (zx3) m11815Q10;
                                                        m11815Q11 = gp0Var3.m11815Q();
                                                        if (m11815Q11 != obj3) {
                                                        }
                                                        zx3Var6 = (zx3) m11815Q11;
                                                        boolean z3822 = z28;
                                                        if (i46 == FloatingBar$lambda$18$52(zx3Var5)) {
                                                        }
                                                        boolean z3922 = z29;
                                                        FloatingBar$lambda$18$44(uy3Var4, z3922);
                                                        z29 = z3922;
                                                        FloatingBar$lambda$18$47(zx3Var3, FloatingBar$lambda$18$46(zx3Var3) + 1);
                                                        FloatingBar$lambda$18$53(zx3Var5, i46);
                                                        FloatingBar$lambda$18$56(zx3Var6, i47);
                                                        Integer valueOf722 = Integer.valueOf(FloatingBar$lambda$18$46(zx3Var3));
                                                        View view322 = view;
                                                        m11836h = gp0Var3.m11836h(view322);
                                                        m11815Q12 = gp0Var3.m11815Q();
                                                        if (m11836h) {
                                                        }
                                                        ri1Var = null;
                                                        m11815Q12 = new FloatingBarKt$FloatingBar$8$9$1(zx3Var3, view322, uy3Var4, null);
                                                        gp0Var3.m11851o0(m11815Q12);
                                                        tj1.m19490d(gp0Var3, valueOf722, (Function2) m11815Q12);
                                                        float FloatingBar$lambda$18$5822 = FloatingBar$lambda$18$43(uy3Var4) ? 0.0f : FloatingBar$lambda$18$58(AbstractC0055b.m398b(!FloatingBar$lambda$18$43(uy3Var4) ? 0.0f : 1.0f, !FloatingBar$lambda$18$43(uy3Var4) ? zx6.m21727d0(0, 0, ri1Var, 6) : zx6.m21727d0(200, 0, hx0Var22, 2), "fadeInAlpha", gp0Var3, 3072, 20));
                                                        if (FloatingBar$lambda$18$7(uy3Var6) != XAnchor.Right) {
                                                        }
                                                        m11826c = gp0Var3.m11826c(FloatingBar$lambda$18$5822) | gp0Var3.m11832f(m398b22);
                                                        m11815Q13 = gp0Var3.m11815Q();
                                                        if (!m11826c) {
                                                        }
                                                        m11815Q13 = new xx1(FloatingBar$lambda$18$5822, m398b22);
                                                        gp0Var3.m11851o0(m11815Q13);
                                                        xu3 xu3Var422 = xu3Var2;
                                                        av3 m1095a22 = AbstractC0329d.m1095a(xu3Var422, (Function1) m11815Q13);
                                                        m11815Q14 = gp0Var3.m11815Q();
                                                        if (m11815Q14 == obj3) {
                                                        }
                                                        av3 m17237S22 = nx3.m17237S(m1095a22, (Function1) m11815Q14);
                                                        if (i37 > 4) {
                                                        }
                                                        z29 = false;
                                                        uy3 uy3Var1022 = uy3Var;
                                                        float f722 = f2;
                                                        boolean m11832f322 = z29 | gp0Var3.m11832f(m989k4) | gp0Var3.m11832f(uy3Var1022) | gp0Var3.m11832f(leftRightWithVerticalOffset) | gp0Var3.m11826c(f722) | gp0Var3.m11826c(mo571k02);
                                                        int i7022 = i39;
                                                        BarConfig.LeftRightWithVerticalOffset leftRightWithVerticalOffset322 = leftRightWithVerticalOffset;
                                                        float f822 = f3;
                                                        m11828d = m11832f322 | gp0Var3.m11828d(i7022) | gp0Var3.m11826c(f822) | gp0Var3.m11836h(coroutineScope) | gp0Var3.m11832f(m989k6) | gp0Var3.m11832f(m989k7) | gp0Var3.m11832f(m989k) | gp0Var3.m11832f(m989k2) | gp0Var3.m11832f(m989k3);
                                                        m11815Q15 = gp0Var3.m11815Q();
                                                        if (m11828d) {
                                                        }
                                                        fb2 fb2Var1022 = fb2Var6;
                                                        m11815Q15 = new C2204a(uy3Var3, m989k6, fb2Var1022, uy3Var7, m989k4, c0092e72, c0092e82, uy3Var1022, leftRightWithVerticalOffset322, f722, mo571k02, i7022, f822, coroutineScope, uy3Var6, zx3Var2, m989k7, uy3Var5, m989k, m989k2, m989k3);
                                                        fb2Var7 = fb2Var1022;
                                                        gp0Var3.m11851o0(m11815Q15);
                                                        av3 m11970a22 = h06.m11970a(m17237S22, unit, (PointerInputEventHandler) m11815Q15);
                                                        int i7122 = wk0.f41521n;
                                                        m17272q = nx3.m17272q(m11970a22, w86.m20421t(), np3.f32564O);
                                                        ql0 m17638a22 = ol0.m17638a(AbstractC3839wo.f41611c, t10Var, gp0Var3, 0);
                                                        int hashCode222 = Long.hashCode(np3.m17093G(gp0Var3));
                                                        gj4 m11799A32 = gp0Var3.m11799A();
                                                        av3 m1010d222 = AbstractC0308b.m1010d(gp0Var3, m17272q);
                                                        Function0 m1269b32 = C0370d.m1269b();
                                                        gp0Var3.m11839i0();
                                                        if (gp0Var3.m11803E()) {
                                                        }
                                                        ha4.m12129z(gp0Var3, m17638a22, C0370d.m1271d());
                                                        ha4.m12129z(gp0Var3, m11799A32, C0370d.m1273f());
                                                        ha4.m12122s(gp0Var3, Integer.valueOf(hashCode222), C0370d.m1270c());
                                                        ha4.m12126w(gp0Var3, C0370d.m1268a());
                                                        ha4.m12129z(gp0Var3, m1010d222, C0370d.m1272e());
                                                        if (!z3822) {
                                                        }
                                                        qn3 m20769d222 = x40.m20769d(g26.f18681O, false);
                                                        int hashCode322 = Long.hashCode(np3.m17093G(gp0Var3));
                                                        gj4 m11799A222 = gp0Var3.m11799A();
                                                        av3 m1010d322 = AbstractC0308b.m1010d(gp0Var3, m644w);
                                                        Function0 m1269b222 = C0370d.m1269b();
                                                        gp0Var3.m11839i0();
                                                        if (gp0Var3.m11803E()) {
                                                        }
                                                        ha4.m12129z(gp0Var3, m20769d222, C0370d.m1271d());
                                                        ha4.m12129z(gp0Var3, m11799A222, C0370d.m1273f());
                                                        ha4.m12122s(gp0Var3, Integer.valueOf(hashCode322), C0370d.m1270c());
                                                        ha4.m12126w(gp0Var3, C0370d.m1268a());
                                                        ha4.m12129z(gp0Var3, m1010d322, C0370d.m1272e());
                                                        boolean z4022 = z27;
                                                        FlowBarComposable(flowState422, flowBubbleUseCaseImpl, FloatingBar$lambda$18$31(m1665b2), xAnchor22, z30, function2, function1, z3822, z4022, gp0Var3, (FlowBubbleUseCaseImpl.$stable << 3) | i38 | ((i44 << 9) & 458752) | ((i45 << 3) & 3670016) | ((i45 << 15) & 234881024), 0);
                                                        gp0Var3.m11858s();
                                                        gp0Var3.m11858s();
                                                        gp0Var3.m11858s();
                                                        z7 = z4022;
                                                        gp0Var = gp0Var3;
                                                        fb2Var2 = fb2Var7;
                                                        av3Var3 = av3Var5;
                                                        i30 = i43;
                                                        z8 = z11;
                                                        function09 = function037;
                                                        function010 = function038;
                                                        function011 = function039;
                                                        function012 = function040;
                                                        function014 = function041;
                                                        function013 = function034;
                                                        z5 = z9;
                                                        i31 = i59;
                                                        function08 = function042;
                                                        z6 = z26;
                                                    }
                                                }
                                                C0092e c0092e9 = c0092e;
                                                C0092e c0092e10 = c0092e2;
                                                m11815Q41 = new FloatingBarKt$FloatingBar$8$5$1(c0092e10, c0092e9, zx3Var7, i4, u52Var, null);
                                                c0092e3 = c0092e10;
                                                c0092e4 = c0092e9;
                                                zx3Var = zx3Var7;
                                                gp0Var2.m11851o0(m11815Q41);
                                                tj1.m19492f(c0092e3, c0092e4, (Function2) m11815Q41, gp0Var2);
                                                uy3 m1665b22 = AbstractC0498a.m1665b(flowBubbleUseCaseImpl.getConnectivityStateFlow(), gp0Var2, 0);
                                                isHoldToDictate = FlowStateExtKt.isHoldToDictate(flowState);
                                                m11815Q2 = gp0Var2.m11815Q();
                                                if (m11815Q2 == obj3) {
                                                }
                                                uy3 uy3Var92 = (uy3) m11815Q2;
                                                if (!isHoldToDictate) {
                                                }
                                                if (!isHoldToDictate) {
                                                }
                                                FloatingBar$lambda$18$33 = FloatingBar$lambda$18$33(uy3Var92);
                                                if (FloatingBar$lambda$18$33 == null) {
                                                }
                                                Boolean valueOf222 = Boolean.valueOf(z33);
                                                Boolean valueOf322 = Boolean.valueOf(z10);
                                                C0092e c0092e722 = c0092e3;
                                                Boolean valueOf422 = Boolean.valueOf(z34);
                                                C0092e c0092e822 = c0092e4;
                                                int i6922 = i42 & 896;
                                                m11834g = gp0Var2.m11834g(z33) | (i6922 == 256) | gp0Var2.m11834g(z34);
                                                m11815Q3 = gp0Var2.m11815Q();
                                                if (m11834g) {
                                                }
                                                z23 = z34;
                                                boolean z3622 = z10;
                                                m11815Q3 = new FloatingBarKt$FloatingBar$8$6$1(z33, z3622, z23, uy3Var8, null);
                                                z24 = z3622;
                                                zx3Var2 = zx3Var9;
                                                uy3Var2 = uy3Var8;
                                                gp0Var2.m11851o0(m11815Q3);
                                                tj1.m19491e(valueOf222, valueOf322, valueOf422, (Function2) m11815Q3, gp0Var2);
                                                Boolean valueOf522 = Boolean.valueOf(z23);
                                                Boolean valueOf622 = Boolean.valueOf(z33);
                                                boolean z3722 = z23;
                                                m11834g2 = gp0Var2.m11834g(z3722) | gp0Var2.m11834g(z33);
                                                XAnchor xAnchor222 = FloatingBar$lambda$18$33;
                                                m11815Q4 = gp0Var2.m11815Q();
                                                if (m11834g2) {
                                                }
                                                i44 = i40;
                                                m11815Q4 = new FloatingBarKt$FloatingBar$8$7$1(z3722, z33, uy3Var2, null);
                                                gp0Var2.m11851o0(m11815Q4);
                                                tj1.m19492f(valueOf522, valueOf622, (Function2) m11815Q4, gp0Var2);
                                                Object[] objArr22 = {Boolean.valueOf(z33), Boolean.valueOf(FloatingBar$lambda$18$17(uy3Var2)), Boolean.valueOf(z24), Boolean.valueOf(z3722)};
                                                m11834g3 = (i6922 == 256) | gp0Var2.m11834g(z33);
                                                m11815Q5 = gp0Var2.m11815Q();
                                                if (!m11834g3) {
                                                }
                                                m11815Q5 = new FloatingBarKt$FloatingBar$8$8$1(z24, z33, uy3Var2, null);
                                                gp0Var2.m11851o0(m11815Q5);
                                                tj1.m19493g(objArr22, (Function2) m11815Q5, gp0Var2);
                                                m11815Q6 = gp0Var2.m11815Q();
                                                if (m11815Q6 == obj3) {
                                                }
                                                uy3Var3 = (uy3) m11815Q6;
                                                if (FloatingBar$lambda$18$39(uy3Var3)) {
                                                }
                                                f4 = 1.0f;
                                                hx0 hx0Var222 = si1.f37591a;
                                                gp0Var3 = gp0Var2;
                                                zt5 m398b222 = AbstractC0055b.m398b(f4, zx6.m21727d0(100, 0, hx0Var222, 2), "bubblePressScale", gp0Var3, 3072, 20);
                                                m11815Q7 = gp0Var3.m11815Q();
                                                if (m11815Q7 == obj3) {
                                                }
                                                uy3Var4 = (uy3) m11815Q7;
                                                m11815Q8 = gp0Var3.m11815Q();
                                                if (m11815Q8 == obj3) {
                                                }
                                                zx3Var3 = (zx3) m11815Q8;
                                                m11815Q9 = gp0Var3.m11815Q();
                                                if (m11815Q9 != obj3) {
                                                }
                                                zx3Var4 = (zx3) obj4;
                                                transitionKey = transitionKey(flowState2, z25, z28, z27);
                                                FlowState flowState4222 = flowState2;
                                                if (transitionKey == FloatingBar$lambda$18$49(zx3Var4)) {
                                                }
                                                m11815Q10 = gp0Var3.m11815Q();
                                                if (m11815Q10 != obj3) {
                                                }
                                                zx3Var5 = (zx3) m11815Q10;
                                                m11815Q11 = gp0Var3.m11815Q();
                                                if (m11815Q11 != obj3) {
                                                }
                                                zx3Var6 = (zx3) m11815Q11;
                                                boolean z38222 = z28;
                                                if (i46 == FloatingBar$lambda$18$52(zx3Var5)) {
                                                }
                                                boolean z39222 = z29;
                                                FloatingBar$lambda$18$44(uy3Var4, z39222);
                                                z29 = z39222;
                                                FloatingBar$lambda$18$47(zx3Var3, FloatingBar$lambda$18$46(zx3Var3) + 1);
                                                FloatingBar$lambda$18$53(zx3Var5, i46);
                                                FloatingBar$lambda$18$56(zx3Var6, i47);
                                                Integer valueOf7222 = Integer.valueOf(FloatingBar$lambda$18$46(zx3Var3));
                                                View view3222 = view;
                                                m11836h = gp0Var3.m11836h(view3222);
                                                m11815Q12 = gp0Var3.m11815Q();
                                                if (m11836h) {
                                                }
                                                ri1Var = null;
                                                m11815Q12 = new FloatingBarKt$FloatingBar$8$9$1(zx3Var3, view3222, uy3Var4, null);
                                                gp0Var3.m11851o0(m11815Q12);
                                                tj1.m19490d(gp0Var3, valueOf7222, (Function2) m11815Q12);
                                                float FloatingBar$lambda$18$58222 = FloatingBar$lambda$18$43(uy3Var4) ? 0.0f : FloatingBar$lambda$18$58(AbstractC0055b.m398b(!FloatingBar$lambda$18$43(uy3Var4) ? 0.0f : 1.0f, !FloatingBar$lambda$18$43(uy3Var4) ? zx6.m21727d0(0, 0, ri1Var, 6) : zx6.m21727d0(200, 0, hx0Var222, 2), "fadeInAlpha", gp0Var3, 3072, 20));
                                                if (FloatingBar$lambda$18$7(uy3Var6) != XAnchor.Right) {
                                                }
                                                m11826c = gp0Var3.m11826c(FloatingBar$lambda$18$58222) | gp0Var3.m11832f(m398b222);
                                                m11815Q13 = gp0Var3.m11815Q();
                                                if (!m11826c) {
                                                }
                                                m11815Q13 = new xx1(FloatingBar$lambda$18$58222, m398b222);
                                                gp0Var3.m11851o0(m11815Q13);
                                                xu3 xu3Var4222 = xu3Var2;
                                                av3 m1095a222 = AbstractC0329d.m1095a(xu3Var4222, (Function1) m11815Q13);
                                                m11815Q14 = gp0Var3.m11815Q();
                                                if (m11815Q14 == obj3) {
                                                }
                                                av3 m17237S222 = nx3.m17237S(m1095a222, (Function1) m11815Q14);
                                                if (i37 > 4) {
                                                }
                                                z29 = false;
                                                uy3 uy3Var10222 = uy3Var;
                                                float f7222 = f2;
                                                boolean m11832f3222 = z29 | gp0Var3.m11832f(m989k4) | gp0Var3.m11832f(uy3Var10222) | gp0Var3.m11832f(leftRightWithVerticalOffset) | gp0Var3.m11826c(f7222) | gp0Var3.m11826c(mo571k02);
                                                int i70222 = i39;
                                                BarConfig.LeftRightWithVerticalOffset leftRightWithVerticalOffset3222 = leftRightWithVerticalOffset;
                                                float f8222 = f3;
                                                m11828d = m11832f3222 | gp0Var3.m11828d(i70222) | gp0Var3.m11826c(f8222) | gp0Var3.m11836h(coroutineScope) | gp0Var3.m11832f(m989k6) | gp0Var3.m11832f(m989k7) | gp0Var3.m11832f(m989k) | gp0Var3.m11832f(m989k2) | gp0Var3.m11832f(m989k3);
                                                m11815Q15 = gp0Var3.m11815Q();
                                                if (m11828d) {
                                                }
                                                fb2 fb2Var10222 = fb2Var6;
                                                m11815Q15 = new C2204a(uy3Var3, m989k6, fb2Var10222, uy3Var7, m989k4, c0092e722, c0092e822, uy3Var10222, leftRightWithVerticalOffset3222, f7222, mo571k02, i70222, f8222, coroutineScope, uy3Var6, zx3Var2, m989k7, uy3Var5, m989k, m989k2, m989k3);
                                                fb2Var7 = fb2Var10222;
                                                gp0Var3.m11851o0(m11815Q15);
                                                av3 m11970a222 = h06.m11970a(m17237S222, unit, (PointerInputEventHandler) m11815Q15);
                                                int i71222 = wk0.f41521n;
                                                m17272q = nx3.m17272q(m11970a222, w86.m20421t(), np3.f32564O);
                                                ql0 m17638a222 = ol0.m17638a(AbstractC3839wo.f41611c, t10Var, gp0Var3, 0);
                                                int hashCode2222 = Long.hashCode(np3.m17093G(gp0Var3));
                                                gj4 m11799A322 = gp0Var3.m11799A();
                                                av3 m1010d2222 = AbstractC0308b.m1010d(gp0Var3, m17272q);
                                                Function0 m1269b322 = C0370d.m1269b();
                                                gp0Var3.m11839i0();
                                                if (gp0Var3.m11803E()) {
                                                }
                                                ha4.m12129z(gp0Var3, m17638a222, C0370d.m1271d());
                                                ha4.m12129z(gp0Var3, m11799A322, C0370d.m1273f());
                                                ha4.m12122s(gp0Var3, Integer.valueOf(hashCode2222), C0370d.m1270c());
                                                ha4.m12126w(gp0Var3, C0370d.m1268a());
                                                ha4.m12129z(gp0Var3, m1010d2222, C0370d.m1272e());
                                                if (!z38222) {
                                                }
                                                qn3 m20769d2222 = x40.m20769d(g26.f18681O, false);
                                                int hashCode3222 = Long.hashCode(np3.m17093G(gp0Var3));
                                                gj4 m11799A2222 = gp0Var3.m11799A();
                                                av3 m1010d3222 = AbstractC0308b.m1010d(gp0Var3, m644w);
                                                Function0 m1269b2222 = C0370d.m1269b();
                                                gp0Var3.m11839i0();
                                                if (gp0Var3.m11803E()) {
                                                }
                                                ha4.m12129z(gp0Var3, m20769d2222, C0370d.m1271d());
                                                ha4.m12129z(gp0Var3, m11799A2222, C0370d.m1273f());
                                                ha4.m12122s(gp0Var3, Integer.valueOf(hashCode3222), C0370d.m1270c());
                                                ha4.m12126w(gp0Var3, C0370d.m1268a());
                                                ha4.m12129z(gp0Var3, m1010d3222, C0370d.m1272e());
                                                boolean z40222 = z27;
                                                FlowBarComposable(flowState4222, flowBubbleUseCaseImpl, FloatingBar$lambda$18$31(m1665b22), xAnchor222, z30, function2, function1, z38222, z40222, gp0Var3, (FlowBubbleUseCaseImpl.$stable << 3) | i38 | ((i44 << 9) & 458752) | ((i45 << 3) & 3670016) | ((i45 << 15) & 234881024), 0);
                                                gp0Var3.m11858s();
                                                gp0Var3.m11858s();
                                                gp0Var3.m11858s();
                                                z7 = z40222;
                                                gp0Var = gp0Var3;
                                                fb2Var2 = fb2Var7;
                                                av3Var3 = av3Var5;
                                                i30 = i43;
                                                z8 = z11;
                                                function09 = function037;
                                                function010 = function038;
                                                function011 = function039;
                                                function012 = function040;
                                                function014 = function041;
                                                function013 = function034;
                                                z5 = z9;
                                                i31 = i59;
                                                function08 = function042;
                                                z6 = z26;
                                            }
                                        } else {
                                            fb2Var5 = fb2Var4;
                                        }
                                        z16 = m11832f2;
                                        if ((i67 & 6) != 4) {
                                            z17 = false;
                                            z18 = z16 | z17;
                                            m11815Q = gp0Var4.m11815Q();
                                            if (z18) {
                                            }
                                            fb2 fb2Var82 = fb2Var5;
                                            gp0Var2 = gp0Var4;
                                            leftRightWithVerticalOffset = leftRightWithVerticalOffset2;
                                            fb2Var6 = fb2Var82;
                                            flowState = flowState3;
                                            obj2 = obj5;
                                            i37 = i68;
                                            i38 = i61;
                                            z19 = z13;
                                            i39 = intValue;
                                            view = view2;
                                            i40 = i34;
                                            xu3Var2 = xu3Var;
                                            z20 = z15;
                                            av3Var5 = av3Var6;
                                            z21 = z14;
                                            f2 = floatValue2;
                                            f3 = floatValue;
                                            coroutineScope = coroutineScope2;
                                            xAnchor = null;
                                            i41 = 8388608;
                                            c0092e = c0092e6;
                                            i42 = i67;
                                            Object floatingBarKt$FloatingBar$8$4$12 = new FloatingBarKt$FloatingBar$8$4$1(flowBubbleUseCaseImpl, c0092e5, leftRightWithVerticalOffset, c0092e, i60, fb2Var6, uy3Var6, zx3Var9, null);
                                            c0092e2 = c0092e5;
                                            i43 = i60;
                                            gp0Var2.m11851o0(floatingBarKt$FloatingBar$8$4$12);
                                            m11815Q = floatingBarKt$FloatingBar$8$4$12;
                                            tj1.m19490d(gp0Var2, unit, (Function2) m11815Q);
                                            z22 = ((i40 & 7168) == 2048) | ((29360128 & i40) == i41);
                                            Object m11815Q412 = gp0Var2.m11815Q();
                                            if (z22) {
                                            }
                                            C0092e c0092e92 = c0092e;
                                            C0092e c0092e102 = c0092e2;
                                            m11815Q412 = new FloatingBarKt$FloatingBar$8$5$1(c0092e102, c0092e92, zx3Var7, i4, u52Var, null);
                                            c0092e3 = c0092e102;
                                            c0092e4 = c0092e92;
                                            zx3Var = zx3Var7;
                                            gp0Var2.m11851o0(m11815Q412);
                                            tj1.m19492f(c0092e3, c0092e4, (Function2) m11815Q412, gp0Var2);
                                            uy3 m1665b222 = AbstractC0498a.m1665b(flowBubbleUseCaseImpl.getConnectivityStateFlow(), gp0Var2, 0);
                                            isHoldToDictate = FlowStateExtKt.isHoldToDictate(flowState);
                                            m11815Q2 = gp0Var2.m11815Q();
                                            if (m11815Q2 == obj3) {
                                            }
                                            uy3 uy3Var922 = (uy3) m11815Q2;
                                            if (!isHoldToDictate) {
                                            }
                                            if (!isHoldToDictate) {
                                            }
                                            FloatingBar$lambda$18$33 = FloatingBar$lambda$18$33(uy3Var922);
                                            if (FloatingBar$lambda$18$33 == null) {
                                            }
                                            Boolean valueOf2222 = Boolean.valueOf(z33);
                                            Boolean valueOf3222 = Boolean.valueOf(z10);
                                            C0092e c0092e7222 = c0092e3;
                                            Boolean valueOf4222 = Boolean.valueOf(z34);
                                            C0092e c0092e8222 = c0092e4;
                                            int i69222 = i42 & 896;
                                            m11834g = gp0Var2.m11834g(z33) | (i69222 == 256) | gp0Var2.m11834g(z34);
                                            m11815Q3 = gp0Var2.m11815Q();
                                            if (m11834g) {
                                            }
                                            z23 = z34;
                                            boolean z36222 = z10;
                                            m11815Q3 = new FloatingBarKt$FloatingBar$8$6$1(z33, z36222, z23, uy3Var8, null);
                                            z24 = z36222;
                                            zx3Var2 = zx3Var9;
                                            uy3Var2 = uy3Var8;
                                            gp0Var2.m11851o0(m11815Q3);
                                            tj1.m19491e(valueOf2222, valueOf3222, valueOf4222, (Function2) m11815Q3, gp0Var2);
                                            Boolean valueOf5222 = Boolean.valueOf(z23);
                                            Boolean valueOf6222 = Boolean.valueOf(z33);
                                            boolean z37222 = z23;
                                            m11834g2 = gp0Var2.m11834g(z37222) | gp0Var2.m11834g(z33);
                                            XAnchor xAnchor2222 = FloatingBar$lambda$18$33;
                                            m11815Q4 = gp0Var2.m11815Q();
                                            if (m11834g2) {
                                            }
                                            i44 = i40;
                                            m11815Q4 = new FloatingBarKt$FloatingBar$8$7$1(z37222, z33, uy3Var2, null);
                                            gp0Var2.m11851o0(m11815Q4);
                                            tj1.m19492f(valueOf5222, valueOf6222, (Function2) m11815Q4, gp0Var2);
                                            Object[] objArr222 = {Boolean.valueOf(z33), Boolean.valueOf(FloatingBar$lambda$18$17(uy3Var2)), Boolean.valueOf(z24), Boolean.valueOf(z37222)};
                                            m11834g3 = (i69222 == 256) | gp0Var2.m11834g(z33);
                                            m11815Q5 = gp0Var2.m11815Q();
                                            if (!m11834g3) {
                                            }
                                            m11815Q5 = new FloatingBarKt$FloatingBar$8$8$1(z24, z33, uy3Var2, null);
                                            gp0Var2.m11851o0(m11815Q5);
                                            tj1.m19493g(objArr222, (Function2) m11815Q5, gp0Var2);
                                            m11815Q6 = gp0Var2.m11815Q();
                                            if (m11815Q6 == obj3) {
                                            }
                                            uy3Var3 = (uy3) m11815Q6;
                                            if (FloatingBar$lambda$18$39(uy3Var3)) {
                                            }
                                            f4 = 1.0f;
                                            hx0 hx0Var2222 = si1.f37591a;
                                            gp0Var3 = gp0Var2;
                                            zt5 m398b2222 = AbstractC0055b.m398b(f4, zx6.m21727d0(100, 0, hx0Var2222, 2), "bubblePressScale", gp0Var3, 3072, 20);
                                            m11815Q7 = gp0Var3.m11815Q();
                                            if (m11815Q7 == obj3) {
                                            }
                                            uy3Var4 = (uy3) m11815Q7;
                                            m11815Q8 = gp0Var3.m11815Q();
                                            if (m11815Q8 == obj3) {
                                            }
                                            zx3Var3 = (zx3) m11815Q8;
                                            m11815Q9 = gp0Var3.m11815Q();
                                            if (m11815Q9 != obj3) {
                                            }
                                            zx3Var4 = (zx3) obj4;
                                            transitionKey = transitionKey(flowState2, z25, z28, z27);
                                            FlowState flowState42222 = flowState2;
                                            if (transitionKey == FloatingBar$lambda$18$49(zx3Var4)) {
                                            }
                                            m11815Q10 = gp0Var3.m11815Q();
                                            if (m11815Q10 != obj3) {
                                            }
                                            zx3Var5 = (zx3) m11815Q10;
                                            m11815Q11 = gp0Var3.m11815Q();
                                            if (m11815Q11 != obj3) {
                                            }
                                            zx3Var6 = (zx3) m11815Q11;
                                            boolean z382222 = z28;
                                            if (i46 == FloatingBar$lambda$18$52(zx3Var5)) {
                                            }
                                            boolean z392222 = z29;
                                            FloatingBar$lambda$18$44(uy3Var4, z392222);
                                            z29 = z392222;
                                            FloatingBar$lambda$18$47(zx3Var3, FloatingBar$lambda$18$46(zx3Var3) + 1);
                                            FloatingBar$lambda$18$53(zx3Var5, i46);
                                            FloatingBar$lambda$18$56(zx3Var6, i47);
                                            Integer valueOf72222 = Integer.valueOf(FloatingBar$lambda$18$46(zx3Var3));
                                            View view32222 = view;
                                            m11836h = gp0Var3.m11836h(view32222);
                                            m11815Q12 = gp0Var3.m11815Q();
                                            if (m11836h) {
                                            }
                                            ri1Var = null;
                                            m11815Q12 = new FloatingBarKt$FloatingBar$8$9$1(zx3Var3, view32222, uy3Var4, null);
                                            gp0Var3.m11851o0(m11815Q12);
                                            tj1.m19490d(gp0Var3, valueOf72222, (Function2) m11815Q12);
                                            float FloatingBar$lambda$18$582222 = FloatingBar$lambda$18$43(uy3Var4) ? 0.0f : FloatingBar$lambda$18$58(AbstractC0055b.m398b(!FloatingBar$lambda$18$43(uy3Var4) ? 0.0f : 1.0f, !FloatingBar$lambda$18$43(uy3Var4) ? zx6.m21727d0(0, 0, ri1Var, 6) : zx6.m21727d0(200, 0, hx0Var2222, 2), "fadeInAlpha", gp0Var3, 3072, 20));
                                            if (FloatingBar$lambda$18$7(uy3Var6) != XAnchor.Right) {
                                            }
                                            m11826c = gp0Var3.m11826c(FloatingBar$lambda$18$582222) | gp0Var3.m11832f(m398b2222);
                                            m11815Q13 = gp0Var3.m11815Q();
                                            if (!m11826c) {
                                            }
                                            m11815Q13 = new xx1(FloatingBar$lambda$18$582222, m398b2222);
                                            gp0Var3.m11851o0(m11815Q13);
                                            xu3 xu3Var42222 = xu3Var2;
                                            av3 m1095a2222 = AbstractC0329d.m1095a(xu3Var42222, (Function1) m11815Q13);
                                            m11815Q14 = gp0Var3.m11815Q();
                                            if (m11815Q14 == obj3) {
                                            }
                                            av3 m17237S2222 = nx3.m17237S(m1095a2222, (Function1) m11815Q14);
                                            if (i37 > 4) {
                                            }
                                            z29 = false;
                                            uy3 uy3Var102222 = uy3Var;
                                            float f72222 = f2;
                                            boolean m11832f32222 = z29 | gp0Var3.m11832f(m989k4) | gp0Var3.m11832f(uy3Var102222) | gp0Var3.m11832f(leftRightWithVerticalOffset) | gp0Var3.m11826c(f72222) | gp0Var3.m11826c(mo571k02);
                                            int i702222 = i39;
                                            BarConfig.LeftRightWithVerticalOffset leftRightWithVerticalOffset32222 = leftRightWithVerticalOffset;
                                            float f82222 = f3;
                                            m11828d = m11832f32222 | gp0Var3.m11828d(i702222) | gp0Var3.m11826c(f82222) | gp0Var3.m11836h(coroutineScope) | gp0Var3.m11832f(m989k6) | gp0Var3.m11832f(m989k7) | gp0Var3.m11832f(m989k) | gp0Var3.m11832f(m989k2) | gp0Var3.m11832f(m989k3);
                                            m11815Q15 = gp0Var3.m11815Q();
                                            if (m11828d) {
                                            }
                                            fb2 fb2Var102222 = fb2Var6;
                                            m11815Q15 = new C2204a(uy3Var3, m989k6, fb2Var102222, uy3Var7, m989k4, c0092e7222, c0092e8222, uy3Var102222, leftRightWithVerticalOffset32222, f72222, mo571k02, i702222, f82222, coroutineScope, uy3Var6, zx3Var2, m989k7, uy3Var5, m989k, m989k2, m989k3);
                                            fb2Var7 = fb2Var102222;
                                            gp0Var3.m11851o0(m11815Q15);
                                            av3 m11970a2222 = h06.m11970a(m17237S2222, unit, (PointerInputEventHandler) m11815Q15);
                                            int i712222 = wk0.f41521n;
                                            m17272q = nx3.m17272q(m11970a2222, w86.m20421t(), np3.f32564O);
                                            ql0 m17638a2222 = ol0.m17638a(AbstractC3839wo.f41611c, t10Var, gp0Var3, 0);
                                            int hashCode22222 = Long.hashCode(np3.m17093G(gp0Var3));
                                            gj4 m11799A3222 = gp0Var3.m11799A();
                                            av3 m1010d22222 = AbstractC0308b.m1010d(gp0Var3, m17272q);
                                            Function0 m1269b3222 = C0370d.m1269b();
                                            gp0Var3.m11839i0();
                                            if (gp0Var3.m11803E()) {
                                            }
                                            ha4.m12129z(gp0Var3, m17638a2222, C0370d.m1271d());
                                            ha4.m12129z(gp0Var3, m11799A3222, C0370d.m1273f());
                                            ha4.m12122s(gp0Var3, Integer.valueOf(hashCode22222), C0370d.m1270c());
                                            ha4.m12126w(gp0Var3, C0370d.m1268a());
                                            ha4.m12129z(gp0Var3, m1010d22222, C0370d.m1272e());
                                            if (!z382222) {
                                            }
                                            qn3 m20769d22222 = x40.m20769d(g26.f18681O, false);
                                            int hashCode32222 = Long.hashCode(np3.m17093G(gp0Var3));
                                            gj4 m11799A22222 = gp0Var3.m11799A();
                                            av3 m1010d32222 = AbstractC0308b.m1010d(gp0Var3, m644w);
                                            Function0 m1269b22222 = C0370d.m1269b();
                                            gp0Var3.m11839i0();
                                            if (gp0Var3.m11803E()) {
                                            }
                                            ha4.m12129z(gp0Var3, m20769d22222, C0370d.m1271d());
                                            ha4.m12129z(gp0Var3, m11799A22222, C0370d.m1273f());
                                            ha4.m12122s(gp0Var3, Integer.valueOf(hashCode32222), C0370d.m1270c());
                                            ha4.m12126w(gp0Var3, C0370d.m1268a());
                                            ha4.m12129z(gp0Var3, m1010d32222, C0370d.m1272e());
                                            boolean z402222 = z27;
                                            FlowBarComposable(flowState42222, flowBubbleUseCaseImpl, FloatingBar$lambda$18$31(m1665b222), xAnchor2222, z30, function2, function1, z382222, z402222, gp0Var3, (FlowBubbleUseCaseImpl.$stable << 3) | i38 | ((i44 << 9) & 458752) | ((i45 << 3) & 3670016) | ((i45 << 15) & 234881024), 0);
                                            gp0Var3.m11858s();
                                            gp0Var3.m11858s();
                                            gp0Var3.m11858s();
                                            z7 = z402222;
                                            gp0Var = gp0Var3;
                                            fb2Var2 = fb2Var7;
                                            av3Var3 = av3Var5;
                                            i30 = i43;
                                            z8 = z11;
                                            function09 = function037;
                                            function010 = function038;
                                            function011 = function039;
                                            function012 = function040;
                                            function014 = function041;
                                            function013 = function034;
                                            z5 = z9;
                                            i31 = i59;
                                            function08 = function042;
                                            z6 = z26;
                                        }
                                        z17 = true;
                                        z18 = z16 | z17;
                                        m11815Q = gp0Var4.m11815Q();
                                        if (z18) {
                                        }
                                        fb2 fb2Var822 = fb2Var5;
                                        gp0Var2 = gp0Var4;
                                        leftRightWithVerticalOffset = leftRightWithVerticalOffset2;
                                        fb2Var6 = fb2Var822;
                                        flowState = flowState3;
                                        obj2 = obj5;
                                        i37 = i68;
                                        i38 = i61;
                                        z19 = z13;
                                        i39 = intValue;
                                        view = view2;
                                        i40 = i34;
                                        xu3Var2 = xu3Var;
                                        z20 = z15;
                                        av3Var5 = av3Var6;
                                        z21 = z14;
                                        f2 = floatValue2;
                                        f3 = floatValue;
                                        coroutineScope = coroutineScope2;
                                        xAnchor = null;
                                        i41 = 8388608;
                                        c0092e = c0092e6;
                                        i42 = i67;
                                        Object floatingBarKt$FloatingBar$8$4$122 = new FloatingBarKt$FloatingBar$8$4$1(flowBubbleUseCaseImpl, c0092e5, leftRightWithVerticalOffset, c0092e, i60, fb2Var6, uy3Var6, zx3Var9, null);
                                        c0092e2 = c0092e5;
                                        i43 = i60;
                                        gp0Var2.m11851o0(floatingBarKt$FloatingBar$8$4$122);
                                        m11815Q = floatingBarKt$FloatingBar$8$4$122;
                                        tj1.m19490d(gp0Var2, unit, (Function2) m11815Q);
                                        z22 = ((i40 & 7168) == 2048) | ((29360128 & i40) == i41);
                                        Object m11815Q4122 = gp0Var2.m11815Q();
                                        if (z22) {
                                        }
                                        C0092e c0092e922 = c0092e;
                                        C0092e c0092e1022 = c0092e2;
                                        m11815Q4122 = new FloatingBarKt$FloatingBar$8$5$1(c0092e1022, c0092e922, zx3Var7, i4, u52Var, null);
                                        c0092e3 = c0092e1022;
                                        c0092e4 = c0092e922;
                                        zx3Var = zx3Var7;
                                        gp0Var2.m11851o0(m11815Q4122);
                                        tj1.m19492f(c0092e3, c0092e4, (Function2) m11815Q4122, gp0Var2);
                                        uy3 m1665b2222 = AbstractC0498a.m1665b(flowBubbleUseCaseImpl.getConnectivityStateFlow(), gp0Var2, 0);
                                        isHoldToDictate = FlowStateExtKt.isHoldToDictate(flowState);
                                        m11815Q2 = gp0Var2.m11815Q();
                                        if (m11815Q2 == obj3) {
                                        }
                                        uy3 uy3Var9222 = (uy3) m11815Q2;
                                        if (!isHoldToDictate) {
                                        }
                                        if (!isHoldToDictate) {
                                        }
                                        FloatingBar$lambda$18$33 = FloatingBar$lambda$18$33(uy3Var9222);
                                        if (FloatingBar$lambda$18$33 == null) {
                                        }
                                        Boolean valueOf22222 = Boolean.valueOf(z33);
                                        Boolean valueOf32222 = Boolean.valueOf(z10);
                                        C0092e c0092e72222 = c0092e3;
                                        Boolean valueOf42222 = Boolean.valueOf(z34);
                                        C0092e c0092e82222 = c0092e4;
                                        int i692222 = i42 & 896;
                                        m11834g = gp0Var2.m11834g(z33) | (i692222 == 256) | gp0Var2.m11834g(z34);
                                        m11815Q3 = gp0Var2.m11815Q();
                                        if (m11834g) {
                                        }
                                        z23 = z34;
                                        boolean z362222 = z10;
                                        m11815Q3 = new FloatingBarKt$FloatingBar$8$6$1(z33, z362222, z23, uy3Var8, null);
                                        z24 = z362222;
                                        zx3Var2 = zx3Var9;
                                        uy3Var2 = uy3Var8;
                                        gp0Var2.m11851o0(m11815Q3);
                                        tj1.m19491e(valueOf22222, valueOf32222, valueOf42222, (Function2) m11815Q3, gp0Var2);
                                        Boolean valueOf52222 = Boolean.valueOf(z23);
                                        Boolean valueOf62222 = Boolean.valueOf(z33);
                                        boolean z372222 = z23;
                                        m11834g2 = gp0Var2.m11834g(z372222) | gp0Var2.m11834g(z33);
                                        XAnchor xAnchor22222 = FloatingBar$lambda$18$33;
                                        m11815Q4 = gp0Var2.m11815Q();
                                        if (m11834g2) {
                                        }
                                        i44 = i40;
                                        m11815Q4 = new FloatingBarKt$FloatingBar$8$7$1(z372222, z33, uy3Var2, null);
                                        gp0Var2.m11851o0(m11815Q4);
                                        tj1.m19492f(valueOf52222, valueOf62222, (Function2) m11815Q4, gp0Var2);
                                        Object[] objArr2222 = {Boolean.valueOf(z33), Boolean.valueOf(FloatingBar$lambda$18$17(uy3Var2)), Boolean.valueOf(z24), Boolean.valueOf(z372222)};
                                        m11834g3 = (i692222 == 256) | gp0Var2.m11834g(z33);
                                        m11815Q5 = gp0Var2.m11815Q();
                                        if (!m11834g3) {
                                        }
                                        m11815Q5 = new FloatingBarKt$FloatingBar$8$8$1(z24, z33, uy3Var2, null);
                                        gp0Var2.m11851o0(m11815Q5);
                                        tj1.m19493g(objArr2222, (Function2) m11815Q5, gp0Var2);
                                        m11815Q6 = gp0Var2.m11815Q();
                                        if (m11815Q6 == obj3) {
                                        }
                                        uy3Var3 = (uy3) m11815Q6;
                                        if (FloatingBar$lambda$18$39(uy3Var3)) {
                                        }
                                        f4 = 1.0f;
                                        hx0 hx0Var22222 = si1.f37591a;
                                        gp0Var3 = gp0Var2;
                                        zt5 m398b22222 = AbstractC0055b.m398b(f4, zx6.m21727d0(100, 0, hx0Var22222, 2), "bubblePressScale", gp0Var3, 3072, 20);
                                        m11815Q7 = gp0Var3.m11815Q();
                                        if (m11815Q7 == obj3) {
                                        }
                                        uy3Var4 = (uy3) m11815Q7;
                                        m11815Q8 = gp0Var3.m11815Q();
                                        if (m11815Q8 == obj3) {
                                        }
                                        zx3Var3 = (zx3) m11815Q8;
                                        m11815Q9 = gp0Var3.m11815Q();
                                        if (m11815Q9 != obj3) {
                                        }
                                        zx3Var4 = (zx3) obj4;
                                        transitionKey = transitionKey(flowState2, z25, z28, z27);
                                        FlowState flowState422222 = flowState2;
                                        if (transitionKey == FloatingBar$lambda$18$49(zx3Var4)) {
                                        }
                                        m11815Q10 = gp0Var3.m11815Q();
                                        if (m11815Q10 != obj3) {
                                        }
                                        zx3Var5 = (zx3) m11815Q10;
                                        m11815Q11 = gp0Var3.m11815Q();
                                        if (m11815Q11 != obj3) {
                                        }
                                        zx3Var6 = (zx3) m11815Q11;
                                        boolean z3822222 = z28;
                                        if (i46 == FloatingBar$lambda$18$52(zx3Var5)) {
                                        }
                                        boolean z3922222 = z29;
                                        FloatingBar$lambda$18$44(uy3Var4, z3922222);
                                        z29 = z3922222;
                                        FloatingBar$lambda$18$47(zx3Var3, FloatingBar$lambda$18$46(zx3Var3) + 1);
                                        FloatingBar$lambda$18$53(zx3Var5, i46);
                                        FloatingBar$lambda$18$56(zx3Var6, i47);
                                        Integer valueOf722222 = Integer.valueOf(FloatingBar$lambda$18$46(zx3Var3));
                                        View view322222 = view;
                                        m11836h = gp0Var3.m11836h(view322222);
                                        m11815Q12 = gp0Var3.m11815Q();
                                        if (m11836h) {
                                        }
                                        ri1Var = null;
                                        m11815Q12 = new FloatingBarKt$FloatingBar$8$9$1(zx3Var3, view322222, uy3Var4, null);
                                        gp0Var3.m11851o0(m11815Q12);
                                        tj1.m19490d(gp0Var3, valueOf722222, (Function2) m11815Q12);
                                        float FloatingBar$lambda$18$5822222 = FloatingBar$lambda$18$43(uy3Var4) ? 0.0f : FloatingBar$lambda$18$58(AbstractC0055b.m398b(!FloatingBar$lambda$18$43(uy3Var4) ? 0.0f : 1.0f, !FloatingBar$lambda$18$43(uy3Var4) ? zx6.m21727d0(0, 0, ri1Var, 6) : zx6.m21727d0(200, 0, hx0Var22222, 2), "fadeInAlpha", gp0Var3, 3072, 20));
                                        if (FloatingBar$lambda$18$7(uy3Var6) != XAnchor.Right) {
                                        }
                                        m11826c = gp0Var3.m11826c(FloatingBar$lambda$18$5822222) | gp0Var3.m11832f(m398b22222);
                                        m11815Q13 = gp0Var3.m11815Q();
                                        if (!m11826c) {
                                        }
                                        m11815Q13 = new xx1(FloatingBar$lambda$18$5822222, m398b22222);
                                        gp0Var3.m11851o0(m11815Q13);
                                        xu3 xu3Var422222 = xu3Var2;
                                        av3 m1095a22222 = AbstractC0329d.m1095a(xu3Var422222, (Function1) m11815Q13);
                                        m11815Q14 = gp0Var3.m11815Q();
                                        if (m11815Q14 == obj3) {
                                        }
                                        av3 m17237S22222 = nx3.m17237S(m1095a22222, (Function1) m11815Q14);
                                        if (i37 > 4) {
                                        }
                                        z29 = false;
                                        uy3 uy3Var1022222 = uy3Var;
                                        float f722222 = f2;
                                        boolean m11832f322222 = z29 | gp0Var3.m11832f(m989k4) | gp0Var3.m11832f(uy3Var1022222) | gp0Var3.m11832f(leftRightWithVerticalOffset) | gp0Var3.m11826c(f722222) | gp0Var3.m11826c(mo571k02);
                                        int i7022222 = i39;
                                        BarConfig.LeftRightWithVerticalOffset leftRightWithVerticalOffset322222 = leftRightWithVerticalOffset;
                                        float f822222 = f3;
                                        m11828d = m11832f322222 | gp0Var3.m11828d(i7022222) | gp0Var3.m11826c(f822222) | gp0Var3.m11836h(coroutineScope) | gp0Var3.m11832f(m989k6) | gp0Var3.m11832f(m989k7) | gp0Var3.m11832f(m989k) | gp0Var3.m11832f(m989k2) | gp0Var3.m11832f(m989k3);
                                        m11815Q15 = gp0Var3.m11815Q();
                                        if (m11828d) {
                                        }
                                        fb2 fb2Var1022222 = fb2Var6;
                                        m11815Q15 = new C2204a(uy3Var3, m989k6, fb2Var1022222, uy3Var7, m989k4, c0092e72222, c0092e82222, uy3Var1022222, leftRightWithVerticalOffset322222, f722222, mo571k02, i7022222, f822222, coroutineScope, uy3Var6, zx3Var2, m989k7, uy3Var5, m989k, m989k2, m989k3);
                                        fb2Var7 = fb2Var1022222;
                                        gp0Var3.m11851o0(m11815Q15);
                                        av3 m11970a22222 = h06.m11970a(m17237S22222, unit, (PointerInputEventHandler) m11815Q15);
                                        int i7122222 = wk0.f41521n;
                                        m17272q = nx3.m17272q(m11970a22222, w86.m20421t(), np3.f32564O);
                                        ql0 m17638a22222 = ol0.m17638a(AbstractC3839wo.f41611c, t10Var, gp0Var3, 0);
                                        int hashCode222222 = Long.hashCode(np3.m17093G(gp0Var3));
                                        gj4 m11799A32222 = gp0Var3.m11799A();
                                        av3 m1010d222222 = AbstractC0308b.m1010d(gp0Var3, m17272q);
                                        Function0 m1269b32222 = C0370d.m1269b();
                                        gp0Var3.m11839i0();
                                        if (gp0Var3.m11803E()) {
                                        }
                                        ha4.m12129z(gp0Var3, m17638a22222, C0370d.m1271d());
                                        ha4.m12129z(gp0Var3, m11799A32222, C0370d.m1273f());
                                        ha4.m12122s(gp0Var3, Integer.valueOf(hashCode222222), C0370d.m1270c());
                                        ha4.m12126w(gp0Var3, C0370d.m1268a());
                                        ha4.m12129z(gp0Var3, m1010d222222, C0370d.m1272e());
                                        if (!z3822222) {
                                        }
                                        qn3 m20769d222222 = x40.m20769d(g26.f18681O, false);
                                        int hashCode322222 = Long.hashCode(np3.m17093G(gp0Var3));
                                        gj4 m11799A222222 = gp0Var3.m11799A();
                                        av3 m1010d322222 = AbstractC0308b.m1010d(gp0Var3, m644w);
                                        Function0 m1269b222222 = C0370d.m1269b();
                                        gp0Var3.m11839i0();
                                        if (gp0Var3.m11803E()) {
                                        }
                                        ha4.m12129z(gp0Var3, m20769d222222, C0370d.m1271d());
                                        ha4.m12129z(gp0Var3, m11799A222222, C0370d.m1273f());
                                        ha4.m12122s(gp0Var3, Integer.valueOf(hashCode322222), C0370d.m1270c());
                                        ha4.m12126w(gp0Var3, C0370d.m1268a());
                                        ha4.m12129z(gp0Var3, m1010d322222, C0370d.m1272e());
                                        boolean z4022222 = z27;
                                        FlowBarComposable(flowState422222, flowBubbleUseCaseImpl, FloatingBar$lambda$18$31(m1665b2222), xAnchor22222, z30, function2, function1, z3822222, z4022222, gp0Var3, (FlowBubbleUseCaseImpl.$stable << 3) | i38 | ((i44 << 9) & 458752) | ((i45 << 3) & 3670016) | ((i45 << 15) & 234881024), 0);
                                        gp0Var3.m11858s();
                                        gp0Var3.m11858s();
                                        gp0Var3.m11858s();
                                        z7 = z4022222;
                                        gp0Var = gp0Var3;
                                        fb2Var2 = fb2Var7;
                                        av3Var3 = av3Var5;
                                        i30 = i43;
                                        z8 = z11;
                                        function09 = function037;
                                        function010 = function038;
                                        function011 = function039;
                                        function012 = function040;
                                        function014 = function041;
                                        function013 = function034;
                                        z5 = z9;
                                        i31 = i59;
                                        function08 = function042;
                                        z6 = z26;
                                    } else {
                                        gp0Var4.m11820Y();
                                        i30 = i6;
                                        fb2Var2 = fb2Var;
                                        z5 = z;
                                        z6 = z2;
                                        z7 = z3;
                                        z8 = z4;
                                        function08 = function0;
                                        function09 = function02;
                                        function010 = function03;
                                        function011 = function04;
                                        function012 = function05;
                                        function013 = function06;
                                        function014 = function07;
                                        av3Var3 = av3Var2;
                                        gp0Var = gp0Var4;
                                        i31 = i5;
                                    }
                                    m11860u = gp0Var.m11860u();
                                    if (m11860u != null) {
                                        m11860u.m19243e(new Function2() { // from class: yx1
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj7, Object obj8) {
                                                Unit FloatingBar$lambda$19;
                                                int intValue2 = ((Integer) obj8).intValue();
                                                FloatingBar$lambda$19 = FloatingBarKt.FloatingBar$lambda$19(av3.this, flowBubbleUseCaseImpl, function2, u52Var, i, i2, i3, i4, i31, i30, fb2Var2, z5, z6, z7, z8, function1, function08, function09, function010, function011, function012, function013, function014, i7, i8, i9, i10, (yo0) obj7, intValue2);
                                                return FloatingBar$lambda$19;
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                            }
                            if ((i8 & 196608) == 0) {
                            }
                            i20 = i10 & ETagPayloadStore.CHUNK_CHARS;
                            if (i20 != 0) {
                            }
                            i21 = i10 & 131072;
                            if (i21 != 0) {
                            }
                            i22 = i10 & ETagPayloadStore.WRITE_BUFFER_BYTES;
                            if (i22 != 0) {
                            }
                            i23 = i10 & 524288;
                            if (i23 != 0) {
                            }
                            i24 = i10 & 1048576;
                            if (i24 != 0) {
                            }
                            i26 = i10 & 2097152;
                            if (i26 != 0) {
                            }
                            int i542 = i25;
                            i27 = i10 & 4194304;
                            if (i27 != 0) {
                            }
                            i29 = i12;
                            if (gp0Var4.m11817V(i11 & 1, ((i11 & 306783379) != 306783378 && (i29 & 306783379) == 306783378 && (i28 & 147) == 146) ? false : true)) {
                            }
                            m11860u = gp0Var.m11860u();
                            if (m11860u != null) {
                            }
                        }
                    }
                    i18 = i10 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
                    if (i18 == 0) {
                    }
                    if ((i8 & 196608) == 0) {
                    }
                    i20 = i10 & ETagPayloadStore.CHUNK_CHARS;
                    if (i20 != 0) {
                    }
                    i21 = i10 & 131072;
                    if (i21 != 0) {
                    }
                    i22 = i10 & ETagPayloadStore.WRITE_BUFFER_BYTES;
                    if (i22 != 0) {
                    }
                    i23 = i10 & 524288;
                    if (i23 != 0) {
                    }
                    i24 = i10 & 1048576;
                    if (i24 != 0) {
                    }
                    i26 = i10 & 2097152;
                    if (i26 != 0) {
                    }
                    int i5422 = i25;
                    i27 = i10 & 4194304;
                    if (i27 != 0) {
                    }
                    i29 = i12;
                    if (gp0Var4.m11817V(i11 & 1, ((i11 & 306783379) != 306783378 && (i29 & 306783379) == 306783378 && (i28 & 147) == 146) ? false : true)) {
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u != null) {
                    }
                }
            }
            i16 = i10 & 8192;
            if (i16 != 0) {
            }
            i18 = i10 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
            if (i18 == 0) {
            }
            if ((i8 & 196608) == 0) {
            }
            i20 = i10 & ETagPayloadStore.CHUNK_CHARS;
            if (i20 != 0) {
            }
            i21 = i10 & 131072;
            if (i21 != 0) {
            }
            i22 = i10 & ETagPayloadStore.WRITE_BUFFER_BYTES;
            if (i22 != 0) {
            }
            i23 = i10 & 524288;
            if (i23 != 0) {
            }
            i24 = i10 & 1048576;
            if (i24 != 0) {
            }
            i26 = i10 & 2097152;
            if (i26 != 0) {
            }
            int i54222 = i25;
            i27 = i10 & 4194304;
            if (i27 != 0) {
            }
            i29 = i12;
            if (gp0Var4.m11817V(i11 & 1, ((i11 & 306783379) != 306783378 && (i29 & 306783379) == 306783378 && (i28 & 147) == 146) ? false : true)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        i13 = i53;
        i14 = i10 & 4096;
        if (i14 == 0) {
        }
        i16 = i10 & 8192;
        if (i16 != 0) {
        }
        i18 = i10 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
        if (i18 == 0) {
        }
        if ((i8 & 196608) == 0) {
        }
        i20 = i10 & ETagPayloadStore.CHUNK_CHARS;
        if (i20 != 0) {
        }
        i21 = i10 & 131072;
        if (i21 != 0) {
        }
        i22 = i10 & ETagPayloadStore.WRITE_BUFFER_BYTES;
        if (i22 != 0) {
        }
        i23 = i10 & 524288;
        if (i23 != 0) {
        }
        i24 = i10 & 1048576;
        if (i24 != 0) {
        }
        i26 = i10 & 2097152;
        if (i26 != 0) {
        }
        int i542222 = i25;
        i27 = i10 & 4194304;
        if (i27 != 0) {
        }
        i29 = i12;
        if (gp0Var4.m11817V(i11 & 1, ((i11 & 306783379) != 306783378 && (i29 & 306783379) == 306783378 && (i28 & 147) == 146) ? false : true)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FloatingBar$lambda$1$0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> FloatingBar$lambda$10(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> FloatingBar$lambda$11(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Boolean> FloatingBar$lambda$12(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> FloatingBar$lambda$13(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int FloatingBar$lambda$18$1(zx3 zx3Var) {
        return ((tg4) zx3Var).m19465k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int FloatingBar$lambda$18$10(zx3 zx3Var) {
        return ((tg4) zx3Var).m19465k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FloatingBar$lambda$18$11(zx3 zx3Var, int i) {
        ((tg4) zx3Var).m19466l(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Job FloatingBar$lambda$18$13(uy3 uy3Var) {
        return (Job) uy3Var.getValue();
    }

    private static final BubbleRenderModel FloatingBar$lambda$18$15(zt5 zt5Var) {
        return (BubbleRenderModel) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FloatingBar$lambda$18$17(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FloatingBar$lambda$18$18(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ae1 FloatingBar$lambda$18$19$0(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, final View view, FlowState flowState, be1 be1Var) {
        be1Var.getClass();
        FlowBubbleUseCaseImpl.VisibilityEpoch visibilityEpoch = flowBubbleUseCaseImpl.getVisibilityEpoch();
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if ((flowState instanceof FlowState.Idle) || visibilityEpoch.getId().length() == 0 || !viewTreeObserver.isAlive()) {
            return new ae1() { // from class: com.wispr.ui.view.FloatingBarKt$FloatingBar$lambda$18$19$0$$inlined$onDispose$1
                @Override // p000.ae1
                public void dispose() {
                }
            };
        }
        final FloatingBarKt$FloatingBar$8$1$1$preDrawCb$1 floatingBarKt$FloatingBar$8$1$1$preDrawCb$1 = new FloatingBarKt$FloatingBar$8$1$1$preDrawCb$1(new Ref$BooleanRef(), view, flowBubbleUseCaseImpl, visibilityEpoch);
        viewTreeObserver.addOnPreDrawListener(floatingBarKt$FloatingBar$8$1$1$preDrawCb$1);
        return new ae1() { // from class: com.wispr.ui.view.FloatingBarKt$FloatingBar$lambda$18$19$0$$inlined$onDispose$2
            @Override // p000.ae1
            public void dispose() {
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                if (viewTreeObserver2.isAlive()) {
                    viewTreeObserver2.removeOnPreDrawListener(floatingBarKt$FloatingBar$8$1$1$preDrawCb$1);
                }
            }
        };
    }

    private static final void FloatingBar$lambda$18$2(zx3 zx3Var, int i) {
        ((tg4) zx3Var).m19466l(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingBar$lambda$18$21$0(float f, float f2, float f3, float f4, zf1 zf1Var) {
        zf1Var.getClass();
        zf1Var.m21574a(XAnchor.LeftEdge, f);
        zf1Var.m21574a(XAnchor.Left, f2);
        zf1Var.m21574a(XAnchor.Right, f3);
        zf1Var.m21574a(XAnchor.RightEdge, f4);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingBar$lambda$18$24$0(int i, float f, float f2, zf1 zf1Var) {
        zf1Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            zf1Var.m21574a(Integer.valueOf(i2), (i2 * f2) + f);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingBar$lambda$18$25$0(zf1 zf1Var) {
        zf1Var.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float FloatingBar$lambda$18$25$1(float f) {
        return f * 0.5f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float FloatingBar$lambda$18$25$2(float f) {
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingBar$lambda$18$26$0(zf1 zf1Var) {
        zf1Var.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float FloatingBar$lambda$18$26$1(float f) {
        return f * 0.5f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float FloatingBar$lambda$18$26$2(float f) {
        return f;
    }

    private static final ConnectivityState FloatingBar$lambda$18$31(zt5 zt5Var) {
        return (ConnectivityState) zt5Var.getValue();
    }

    private static final XAnchor FloatingBar$lambda$18$33(uy3 uy3Var) {
        return (XAnchor) uy3Var.getValue();
    }

    private static final boolean FloatingBar$lambda$18$39(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    private static final int FloatingBar$lambda$18$4(zx3 zx3Var) {
        return ((tg4) zx3Var).m19465k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FloatingBar$lambda$18$40(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    private static final float FloatingBar$lambda$18$41(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    private static final boolean FloatingBar$lambda$18$43(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FloatingBar$lambda$18$44(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int FloatingBar$lambda$18$46(zx3 zx3Var) {
        return ((tg4) zx3Var).m19465k();
    }

    private static final void FloatingBar$lambda$18$47(zx3 zx3Var, int i) {
        ((tg4) zx3Var).m19466l(i);
    }

    private static final int FloatingBar$lambda$18$49(zx3 zx3Var) {
        return ((tg4) zx3Var).m19465k();
    }

    private static final void FloatingBar$lambda$18$5(zx3 zx3Var, int i) {
        ((tg4) zx3Var).m19466l(i);
    }

    private static final void FloatingBar$lambda$18$50(zx3 zx3Var, int i) {
        ((tg4) zx3Var).m19466l(i);
    }

    private static final int FloatingBar$lambda$18$52(zx3 zx3Var) {
        return ((tg4) zx3Var).m19465k();
    }

    private static final void FloatingBar$lambda$18$53(zx3 zx3Var, int i) {
        ((tg4) zx3Var).m19466l(i);
    }

    private static final int FloatingBar$lambda$18$55(zx3 zx3Var) {
        return ((tg4) zx3Var).m19465k();
    }

    private static final void FloatingBar$lambda$18$56(zx3 zx3Var, int i) {
        ((tg4) zx3Var).m19466l(i);
    }

    private static final float FloatingBar$lambda$18$58(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingBar$lambda$18$59$0(float f, zt5 zt5Var, h92 h92Var) {
        h92Var.getClass();
        f75 f75Var = (f75) h92Var;
        f75Var.m10427c(f);
        f75Var.m10434s(FloatingBar$lambda$18$41(zt5Var));
        f75Var.m10435t(FloatingBar$lambda$18$41(zt5Var));
        int i = pc6.f34519c;
        f75Var.m10423D(pc6.f34518b);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingBar$lambda$18$60$0(zx3 zx3Var, zx3 zx3Var2, eq2 eq2Var) {
        FloatingBar$lambda$18$2(zx3Var, (int) (eq2Var.f17278a >> 32));
        FloatingBar$lambda$18$5(zx3Var2, (int) (eq2Var.f17278a & 4294967295L));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final XAnchor FloatingBar$lambda$18$7(uy3 uy3Var) {
        return (XAnchor) uy3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FloatingBar$lambda$18$applyDragDelta(C0092e c0092e, C0092e c0092e2, go4 go4Var) {
        long m10403h = f54.m10403h(go4Var.f19512c, go4Var.f19516g);
        float m511d = c0092e.m511d(Float.intBitsToFloat((int) (m10403h >> 32)));
        c0092e.m512e();
        c0092e.f1881n.m20006a(m511d, 0.0f);
        float m511d2 = c0092e2.m511d(Float.intBitsToFloat((int) (m10403h & 4294967295L)));
        c0092e2.m512e();
        c0092e2.f1881n.m20006a(m511d2, 0.0f);
        go4Var.m11794a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Job FloatingBar$lambda$18$snapToEdge(C0092e c0092e, C0092e c0092e2, BarConfig.LeftRightWithVerticalOffset leftRightWithVerticalOffset, float f, float f2, int i, float f3, fb2 fb2Var, CoroutineScope coroutineScope, uy3 uy3Var, zx3 zx3Var, boolean z) {
        float m512e = c0092e.m512e();
        float m512e2 = c0092e2.m512e();
        XAnchor xAnchor = (XAnchor) closestAnchor(c0092e, m512e);
        if (xAnchor == null) {
            xAnchor = leftRightWithVerticalOffset.getInitialXAnchor();
        }
        XAnchor snapTarget = toSnapTarget(xAnchor);
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        Integer num = (Integer) closestAnchor(c0092e2, m512e2);
        int intValue = num != null ? num.intValue() : 0;
        ref$IntRef.f27386d = intValue;
        if (f > 0.0f) {
            float f4 = intValue * f;
            if (f4 < f2) {
                ref$IntRef.f27386d = ny4.m17294f(gn3.m11743b(f2 / f), 0, i - 1);
            } else {
                float f5 = f3 - f2;
                if (f4 > f5) {
                    ref$IntRef.f27386d = ny4.m17294f(gn3.m11743b(f5 / f), 0, i - 1);
                }
            }
        }
        uy3Var.setValue(snapTarget);
        FloatingBar$lambda$18$11(zx3Var, ref$IntRef.f27386d);
        if (z) {
            fb2Var.mo22815performHapticFeedbackCdsT49E(13);
        }
        return BuildersKt.m15240d(coroutineScope, null, null, new FloatingBarKt$FloatingBar$8$snapToEdge$1(snapTarget, ref$IntRef, c0092e, c0092e2, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingBar$lambda$19(av3 av3Var, FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, Function2 function2, u52 u52Var, int i, int i2, int i3, int i4, int i5, int i6, fb2 fb2Var, boolean z, boolean z2, boolean z3, boolean z4, Function1 function1, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, int i7, int i8, int i9, int i10, yo0 yo0Var, int i11) {
        FloatingBar(av3Var, flowBubbleUseCaseImpl, function2, u52Var, i, i2, i3, i4, i5, i6, fb2Var, z, z2, z3, z4, function1, function0, function02, function03, function04, function05, function06, function07, yo0Var, ec4.m9957S(i7 | 1), ec4.m9957S(i8), ec4.m9957S(i9), i10);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FloatingBar$lambda$5$0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> FloatingBar$lambda$7(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Boolean> FloatingBar$lambda$8(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> FloatingBar$lambda$9(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    private static final void FlowBarComposable(FlowState flowState, FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, ConnectivityState connectivityState, XAnchor xAnchor, boolean z, Function2<? super Boolean, ? super Boolean, RecordingToggleResult> function2, Function1<? super FlowBubbleUIEvent, Unit> function1, boolean z2, boolean z3, yo0 yo0Var, int i, int i2) {
        int i3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        Object obj;
        boolean z11;
        boolean z12;
        boolean z13 = z;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-2024277310);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(flowState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? gp0Var.m11832f(flowBubbleUseCaseImpl) : gp0Var.m11836h(flowBubbleUseCaseImpl) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11836h(connectivityState) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var.m11828d(xAnchor.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gp0Var.m11834g(z13) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= gp0Var.m11836h(function2) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        if ((1572864 & i) == 0) {
            i3 |= gp0Var.m11836h(function1) ? 1048576 : 524288;
        }
        int i4 = i2 & 128;
        if (i4 != 0) {
            i3 |= 12582912;
            z4 = z2;
        } else {
            z4 = z2;
            if ((i & 12582912) == 0) {
                i3 |= gp0Var.m11834g(z4) ? 8388608 : 4194304;
            }
        }
        int i5 = i2 & y13.f42929j;
        if (i5 != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            i3 |= gp0Var.m11834g(z3) ? 67108864 : 33554432;
        }
        int i6 = i3;
        int i7 = 0;
        if (gp0Var.m11817V(i6 & 1, (i3 & 38347923) != 38347922)) {
            boolean z14 = i4 != 0 ? false : z4;
            boolean z15 = i5 != 0 ? false : z3;
            if (z14) {
                gp0Var.m11831e0(390870314);
                if (z15) {
                    gp0Var.m11831e0(390893843);
                    DotBubbleComposable(gp0Var, 0);
                    gp0Var.m11854q(false);
                } else {
                    gp0Var.m11831e0(390944621);
                    MinimizedBubbleComposable(gp0Var, 0);
                    gp0Var.m11854q(false);
                }
                gp0Var.m11854q(false);
                t05 m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    vx1 vx1Var = new vx1(i7);
                    vx1Var.f40766e = flowState;
                    vx1Var.f40767i = flowBubbleUseCaseImpl;
                    vx1Var.f40768v = connectivityState;
                    vx1Var.f40769w = xAnchor;
                    vx1Var.f40758A = z13;
                    vx1Var.f40759B = function2;
                    vx1Var.f40760L = function1;
                    vx1Var.f40761M = z14;
                    vx1Var.f40762N = z15;
                    vx1Var.f40763O = i;
                    vx1Var.f40764P = i2;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = vx1Var;
                    return;
                }
                return;
            }
            gp0Var.m11831e0(391014464);
            gp0Var.m11854q(false);
            Object obj2 = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
            boolean z16 = connectivityState instanceof ConnectivityState.Disconnected;
            XAnchor xAnchor2 = XAnchor.Right;
            IconHorizontalPos iconHorizontalPos = xAnchor == xAnchor2 ? IconHorizontalPos.Right : IconHorizontalPos.Left;
            uy3 m1665b = AbstractC0498a.m1665b(flowBubbleUseCaseImpl.getAudioLevelFlow(), gp0Var, 0);
            boolean z17 = flowState instanceof FlowState.Recording;
            Object obj3 = xo0.f42596a;
            if (z17) {
                gp0Var.m11831e0(391698045);
                DictationPhase.Dictating dictating = new DictationPhase.Dictating(FlowBarComposable$lambda$1(m1665b));
                FlowState.Recording recording = (FlowState.Recording) flowState;
                z6 = z14;
                z7 = z15;
                gp0Var.m11827c0(289740615, Boolean.valueOf(recording.isHoldToDictate()));
                if (recording.isHoldToDictate()) {
                    gp0Var.m11831e0(392072060);
                    boolean z18 = ((i6 & 458752) == 131072) | ((i6 & 3670016) == 1048576);
                    Object m11815Q = gp0Var.m11815Q();
                    Object obj4 = m11815Q;
                    if (z18 || m11815Q == obj3) {
                        cy1 cy1Var = new cy1(0);
                        cy1Var.f15475e = function2;
                        cy1Var.f15476i = function1;
                        VarHandle.storeStoreFence();
                        gp0Var.m11851o0(cy1Var);
                        obj4 = cy1Var;
                    }
                    BubblePTTComposableKt.BubblePTTComposable(null, dictating, z16, iconHorizontalPos, (Function0) obj4, gp0Var, DictationPhase.Dictating.$stable << 3, 1);
                    z12 = false;
                    gp0Var.m11854q(false);
                } else {
                    gp0Var.m11831e0(392506463);
                    int i8 = 458752 & i6;
                    int i9 = i6 & 3670016;
                    boolean z19 = (i9 == 1048576) | (i8 == 131072);
                    Object m11815Q2 = gp0Var.m11815Q();
                    Object obj5 = m11815Q2;
                    if (z19 || m11815Q2 == obj3) {
                        cy1 cy1Var2 = new cy1(1);
                        cy1Var2.f15475e = function2;
                        cy1Var2.f15476i = function1;
                        VarHandle.storeStoreFence();
                        gp0Var.m11851o0(cy1Var2);
                        obj5 = cy1Var2;
                    }
                    Function0 function0 = (Function0) obj5;
                    boolean m11836h = (i9 == 1048576) | (i8 == 131072) | ((i6 & 14) == 4) | gp0Var.m11836h(obj2);
                    Object m11815Q3 = gp0Var.m11815Q();
                    Object obj6 = m11815Q3;
                    if (m11836h || m11815Q3 == obj3) {
                        C3203jn c3203jn = new C3203jn(5);
                        c3203jn.f25945w = function2;
                        c3203jn.f25942e = function1;
                        c3203jn.f25944v = recording;
                        c3203jn.f25943i = obj2;
                        VarHandle.storeStoreFence();
                        gp0Var.m11851o0(c3203jn);
                        obj6 = c3203jn;
                    }
                    BubblePOPOComposableKt.BubblePOPOComposable(null, dictating, z16, function0, (Function0) obj6, gp0Var, DictationPhase.Dictating.$stable << 3, 1);
                    z12 = false;
                    gp0Var.m11854q(false);
                }
                gp0Var.m11854q(z12);
                gp0Var.m11854q(z12);
            } else {
                z6 = z14;
                z7 = z15;
                IconHorizontalPos iconHorizontalPos2 = iconHorizontalPos;
                if (flowState instanceof FlowState.Error) {
                    gp0Var.m11831e0(393395698);
                    FlowState.Error error = (FlowState.Error) flowState;
                    if (error.getLoading()) {
                        gp0Var.m11831e0(393371859);
                        BubbleErrorRetryingComposableKt.BubbleErrorRetryingComposable(null, error.getErrorType(), z16, gp0Var, 0, 1);
                        z11 = false;
                        gp0Var.m11854q(false);
                    } else {
                        gp0Var.m11831e0(393601042);
                        FlowErrorType errorType = error.getErrorType();
                        int i10 = i6 & 14;
                        int i11 = i6 & 3670016;
                        boolean z20 = (i10 == 4) | (i11 == 1048576);
                        Object m11815Q4 = gp0Var.m11815Q();
                        Object obj7 = m11815Q4;
                        if (z20 || m11815Q4 == obj3) {
                            dy1 dy1Var = new dy1(0);
                            dy1Var.f16398e = error;
                            dy1Var.f16399i = function1;
                            VarHandle.storeStoreFence();
                            gp0Var.m11851o0(dy1Var);
                            obj7 = dy1Var;
                        }
                        Function0 function02 = (Function0) obj7;
                        boolean z21 = (i10 == 4) | (i11 == 1048576);
                        Object m11815Q5 = gp0Var.m11815Q();
                        if (z21 || m11815Q5 == obj3) {
                            dy1 dy1Var2 = new dy1(1);
                            dy1Var2.f16398e = error;
                            dy1Var2.f16399i = function1;
                            VarHandle.storeStoreFence();
                            gp0Var.m11851o0(dy1Var2);
                            obj = dy1Var2;
                        } else {
                            obj = m11815Q5;
                        }
                        BubbleErrorComposableKt.BubbleErrorComposable(null, errorType, z16, function02, (Function0) obj, gp0Var, 0, 1);
                        z11 = false;
                        gp0Var.m11854q(false);
                    }
                    gp0Var.m11854q(z11);
                } else {
                    FlowState.Ready ready = FlowState.Ready.INSTANCE;
                    if (Intrinsics.m14858c(flowState, ready) || Intrinsics.m14858c(flowState, FlowState.Idle.INSTANCE)) {
                        gp0Var.m11831e0(395432181);
                        boolean m14858c = Intrinsics.m14858c(flowState, ready);
                        boolean z22 = xAnchor == xAnchor2;
                        boolean m11836h2 = ((i6 & 112) == 32 || ((i6 & 64) != 0 && gp0Var.m11836h(flowBubbleUseCaseImpl))) | gp0Var.m11836h(obj2);
                        Object m11815Q6 = gp0Var.m11815Q();
                        Object obj8 = m11815Q6;
                        if (m11836h2 || m11815Q6 == obj3) {
                            C2392g4 c2392g4 = new C2392g4(29);
                            c2392g4.f18749e = flowBubbleUseCaseImpl;
                            c2392g4.f18750i = obj2;
                            VarHandle.storeStoreFence();
                            gp0Var.m11851o0(c2392g4);
                            obj8 = c2392g4;
                        }
                        z13 = z;
                        z8 = z6;
                        z9 = z7;
                        BubbleComposableKt.BubbleComposable(null, m14858c, z16, z13, z22, (Function0) obj8, gp0Var, (i6 >> 3) & 7168, 1);
                        gp0Var.m11854q(false);
                        z4 = z8;
                        z5 = z9;
                    } else if (flowState instanceof FlowState.Processing) {
                        gp0Var.m11831e0(395810474);
                        DictationPhase.Transcribing transcribing = DictationPhase.Transcribing.INSTANCE;
                        FlowState.Processing processing = (FlowState.Processing) flowState;
                        gp0Var.m11827c0(289864780, Boolean.valueOf(processing.isHoldToDictate()));
                        if (processing.isHoldToDictate()) {
                            gp0Var.m11831e0(395937202);
                            boolean z23 = (i6 & 3670016) == 1048576;
                            Object m11815Q7 = gp0Var.m11815Q();
                            Object obj9 = m11815Q7;
                            if (z23 || m11815Q7 == obj3) {
                                C0015ae c0015ae = new C0015ae(6);
                                c0015ae.f388e = function1;
                                VarHandle.storeStoreFence();
                                gp0Var.m11851o0(c0015ae);
                                obj9 = c0015ae;
                            }
                            BubblePTTComposableKt.BubblePTTComposable(null, transcribing, z16, iconHorizontalPos2, (Function0) obj9, gp0Var, 48, 1);
                            z10 = false;
                            gp0Var.m11854q(false);
                        } else {
                            gp0Var.m11831e0(396242180);
                            boolean z24 = (i6 & 3670016) == 1048576;
                            Object m11815Q8 = gp0Var.m11815Q();
                            Object obj10 = m11815Q8;
                            if (z24 || m11815Q8 == obj3) {
                                C0015ae c0015ae2 = new C0015ae(7);
                                c0015ae2.f388e = function1;
                                VarHandle.storeStoreFence();
                                gp0Var.m11851o0(c0015ae2);
                                obj10 = c0015ae2;
                            }
                            Function0 function03 = (Function0) obj10;
                            Object m11815Q9 = gp0Var.m11815Q();
                            if (m11815Q9 == obj3) {
                                m11815Q9 = new fn1(23);
                                gp0Var.m11851o0(m11815Q9);
                            }
                            BubblePOPOComposableKt.BubblePOPOComposable(null, transcribing, z16, function03, (Function0) m11815Q9, gp0Var, 24624, 1);
                            z10 = false;
                            gp0Var.m11854q(false);
                        }
                        gp0Var.m11854q(z10);
                        gp0Var.m11854q(z10);
                    } else {
                        if (!(flowState instanceof FlowState.Repair)) {
                            throw xp5.m20986r(289732111, gp0Var, false);
                        }
                        gp0Var.m11831e0(396581041);
                        RepairKind kind = ((FlowState.Repair) flowState).getKind();
                        int i12 = i6 & 3670016;
                        boolean z25 = i12 == 1048576;
                        Object m11815Q10 = gp0Var.m11815Q();
                        Object obj11 = m11815Q10;
                        if (z25 || m11815Q10 == obj3) {
                            C0015ae c0015ae3 = new C0015ae(8);
                            c0015ae3.f388e = function1;
                            VarHandle.storeStoreFence();
                            gp0Var.m11851o0(c0015ae3);
                            obj11 = c0015ae3;
                        }
                        Function0 function04 = (Function0) obj11;
                        boolean z26 = i12 == 1048576;
                        Object m11815Q11 = gp0Var.m11815Q();
                        Object obj12 = m11815Q11;
                        if (z26 || m11815Q11 == obj3) {
                            C0015ae c0015ae4 = new C0015ae(9);
                            c0015ae4.f388e = function1;
                            VarHandle.storeStoreFence();
                            gp0Var.m11851o0(c0015ae4);
                            obj12 = c0015ae4;
                        }
                        BubbleRepairComposableKt.BubbleRepairComposable(null, kind, function04, (Function0) obj12, gp0Var, 0, 1);
                        gp0Var.m11854q(false);
                    }
                }
            }
            z13 = z;
            z8 = z6;
            z9 = z7;
            z4 = z8;
            z5 = z9;
        } else {
            gp0Var.m11820Y();
            z5 = z3;
        }
        t05 m11860u2 = gp0Var.m11860u();
        if (m11860u2 != null) {
            vx1 vx1Var2 = new vx1(1);
            vx1Var2.f40766e = flowState;
            vx1Var2.f40767i = flowBubbleUseCaseImpl;
            vx1Var2.f40768v = connectivityState;
            vx1Var2.f40769w = xAnchor;
            vx1Var2.f40758A = z13;
            vx1Var2.f40759B = function2;
            vx1Var2.f40760L = function1;
            vx1Var2.f40761M = z4;
            vx1Var2.f40762N = z5;
            vx1Var2.f40763O = i;
            vx1Var2.f40764P = i2;
            VarHandle.storeStoreFence();
            m11860u2.f38135d = vx1Var2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBarComposable$lambda$0(FlowState flowState, FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, ConnectivityState connectivityState, XAnchor xAnchor, boolean z, Function2 function2, Function1 function1, boolean z2, boolean z3, int i, int i2, yo0 yo0Var, int i3) {
        FlowBarComposable(flowState, flowBubbleUseCaseImpl, connectivityState, xAnchor, z, function2, function1, z2, z3, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final float FlowBarComposable$lambda$1(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBarComposable$lambda$11$0(Function1 function1) {
        function1.invoke(FlowBubbleUIEvent.OpenAccessibilityRepair.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBarComposable$lambda$12$0(Function1 function1) {
        function1.invoke(FlowBubbleUIEvent.OpenServiceUnresponsiveRepair.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBarComposable$lambda$13(FlowState flowState, FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, ConnectivityState connectivityState, XAnchor xAnchor, boolean z, Function2 function2, Function1 function1, boolean z2, boolean z3, int i, int i2, yo0 yo0Var, int i3) {
        FlowBarComposable(flowState, flowBubbleUseCaseImpl, connectivityState, xAnchor, z, function2, function1, z2, z3, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBarComposable$lambda$2$0(Function2 function2, Function1 function1) {
        Boolean bool = Boolean.FALSE;
        function2.invoke(bool, bool);
        function1.invoke(FlowBubbleUIEvent.CancelDictation.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBarComposable$lambda$3$0(Function2 function2, Function1 function1) {
        Boolean bool = Boolean.FALSE;
        function2.invoke(bool, bool);
        function1.invoke(FlowBubbleUIEvent.CancelDictation.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit FlowBarComposable$lambda$4$0(Function2 function2, Function1 function1, FlowState flowState, Context context) {
        function2.invoke(Boolean.TRUE, Boolean.FALSE);
        function1.invoke(new FlowBubbleUIEvent.TranscribeAudio(((FlowState.Recording) flowState).isHoldToDictate(), null, 2, 0 == true ? 1 : 0));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBarComposable$lambda$5$0(FlowState flowState, Function1 function1) {
        FlowErrorType errorType = ((FlowState.Error) flowState).getErrorType();
        Objects.checkIndex(0, 3);
        if (errorType != null) {
            if (errorType instanceof FlowErrorType.FailedToPaste) {
                function1.invoke(new FlowBubbleUIEvent.PasteFromClipboard(((FlowErrorType.FailedToPaste) errorType).getFailedText()));
            } else if (errorType instanceof FlowErrorType.FailedToTranscribe) {
                String lastRecordingFilePath = ((FlowErrorType.FailedToTranscribe) errorType).getLastRecordingFilePath();
                if (lastRecordingFilePath != null) {
                    function1.invoke(new FlowBubbleUIEvent.RetryTranscription(lastRecordingFilePath));
                } else {
                    function1.invoke(FlowBubbleUIEvent.DisplayFlowBubble.INSTANCE);
                }
            }
            return Unit.f27308a;
        }
        ra0.m18540d();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBarComposable$lambda$6$0(FlowState flowState, Function1 function1) {
        FlowErrorType errorType = ((FlowState.Error) flowState).getErrorType();
        Objects.checkIndex(0, 3);
        if (errorType != null) {
            if (errorType instanceof FlowErrorType.FailedToPaste) {
                function1.invoke(FlowBubbleUIEvent.DismissError.INSTANCE);
            } else if (errorType instanceof FlowErrorType.FailedToTranscribe) {
                function1.invoke(FlowBubbleUIEvent.StartDictationFromError.INSTANCE);
            }
            return Unit.f27308a;
        }
        ra0.m18540d();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBarComposable$lambda$7$0(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, Context context) {
        flowBubbleUseCaseImpl.onCopyButtonClicked(context);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBarComposable$lambda$8$0(Function1 function1) {
        function1.invoke(FlowBubbleUIEvent.DisplayFlowBubble.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBarComposable$lambda$9$0(Function1 function1) {
        function1.invoke(FlowBubbleUIEvent.DisplayFlowBubble.INSTANCE);
        return Unit.f27308a;
    }

    private static final void MinimizedBubbleComposable(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-660806951);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DpSize dpSize = DpSize.INSTANCE;
            e95 m10457b = f95.m10457b(dpSize.m22715getSmallD9Ej5fM());
            float flowBubbleShadowElevation = DimenKt.getFlowBubbleShadowElevation();
            xu3 xu3Var = xu3.f42743d;
            av3 m17272q = nx3.m17272q(nx3.m17278w(tf4.m19418I(xu3Var, flowBubbleShadowElevation, m10457b, 0L, 0L, 24), m10457b), ColorKt.getFlowBubbleColor(), np3.f32564O);
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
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
            o40.m17399e(nf4.m16963r(C1966R.drawable.ic_bar_wispr, gp0Var, 0), "Dictate", qa7.m18207Q(AbstractC0119b.m636o(xu3Var, DimenKt.getFlowBubbleMinimizedSize()), dpSize.m22715getSmallD9Ej5fM()), null, null, 0.0f, null, gp0Var, 56, 120);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(17);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinimizedBubbleComposable$lambda$1(int i, yo0 yo0Var, int i2) {
        MinimizedBubbleComposable(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final <T> T closestAnchor(C0092e c0092e, float f) {
        if (c0092e.m509b().f16528c == 0) {
            return null;
        }
        return (T) c0092e.m509b().m9792a(f);
    }

    private static final XAnchor toSnapTarget(XAnchor xAnchor) {
        int i = WhenMappings.$EnumSwitchMapping$0[xAnchor.ordinal()];
        if (i == 1 || i == 2) {
            return XAnchor.Left;
        }
        if (i == 3 || i == 4) {
            return XAnchor.Right;
        }
        ra0.m18540d();
        return null;
    }

    private static final int transitionKey(FlowState flowState, boolean z, boolean z2, boolean z3) {
        if (z2) {
            return z3 ? 27 : 18;
        }
        int i = 0;
        int i2 = 7;
        Objects.checkIndex(0, 7);
        if (flowState != null) {
            if (!(flowState instanceof FlowState.Idle) && !(flowState instanceof FlowState.Ready)) {
                if ((flowState instanceof FlowState.Recording) || (flowState instanceof FlowState.Processing)) {
                    i = FlowStateExtKt.isHoldToDictate(flowState) ? 1 : 2;
                } else if (flowState instanceof FlowState.Error) {
                    i = ((FlowState.Error) flowState).getLoading() ? 5 : 6;
                } else if (flowState instanceof FlowState.Repair) {
                    int i3 = WhenMappings.$EnumSwitchMapping$1[((FlowState.Repair) flowState).getKind().ordinal()];
                    if (i3 != 1) {
                        if (i3 != 2) {
                            i2 = 3;
                            if (i3 != 3) {
                                ra0.m18540d();
                                return 0;
                            }
                        } else {
                            i = 8;
                        }
                    }
                    i = i2;
                }
            }
            return z ? ((flowState instanceof FlowState.Idle) || (flowState instanceof FlowState.Ready)) ? i + 9 : i : i;
        }
        ra0.m18540d();
        return 0;
    }
}

// ===== FILE: com/wispr/p010ui/view/FlowScreenLayoutManager.java =====
package com.wispr.p010ui.view;

import android.view.View;
import android.view.WindowManager;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import p000.AbstractC2387g;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007J\u0014\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0013H\u0007b\u0002\b\u0016J\f\u0010\u0017\u001a\u00020\u000bH\u0007b\u0002\b\u0016J\u0014\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0007H\u0007b\u0002\b\u0016JP\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b$\u0012\b\b%\u0012\u0004\b\u0003\u0010\u0000¨\u0006#"}, m14736d2 = {"Lcom/wispr/ui/view/FlowScreenLayoutManager;", "Landroid/view/View$OnLayoutChangeListener;", "windowManager", "Landroid/view/WindowManager;", "overlayParams", "Landroid/view/WindowManager$LayoutParams;", "screenWidthPx", "", "<init>", "(Landroid/view/WindowManager;Landroid/view/WindowManager$LayoutParams;I)V", "updateScreenDimensions", "", "newScreenWidthPx", "newScreenHeightPx", "dockedRight", "Ljava/util/concurrent/atomic/AtomicBoolean;", "lastWidth", "isAttached", "managedView", "Landroid/view/View;", "attach", "view", "Landroidx/annotation/MainThread;", "detach", "updateDockedSide", "absX", "onLayoutChange", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class FlowScreenLayoutManager implements View.OnLayoutChangeListener {
    public static final int $stable = 8;
    private final AtomicBoolean dockedRight;
    private final AtomicBoolean isAttached;
    private int lastWidth;
    private View managedView;
    private final WindowManager.LayoutParams overlayParams;
    private volatile int screenWidthPx;
    private final WindowManager windowManager;

    public FlowScreenLayoutManager(WindowManager windowManager, WindowManager.LayoutParams layoutParams, int i) {
        windowManager.getClass();
        layoutParams.getClass();
        this.windowManager = windowManager;
        this.overlayParams = layoutParams;
        this.screenWidthPx = i;
        this.dockedRight = new AtomicBoolean(true);
        this.isAttached = new AtomicBoolean(false);
    }

    public final void attach(View view) {
        view.getClass();
        this.managedView = view;
        this.isAttached.set(true);
        view.addOnLayoutChangeListener(this);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Attached to view");
    }

    public final void detach() {
        if (this.isAttached.getAndSet(false)) {
            View view = this.managedView;
            if (view != null) {
                view.removeOnLayoutChangeListener(this);
            }
            this.managedView = null;
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Detached from view");
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        int i;
        int i2;
        view.getClass();
        if (this.isAttached.get() && (i = right - left) > 0 && i != (i2 = this.lastWidth)) {
            this.lastWidth = i;
            if (i2 == 0) {
                return;
            }
            if (!this.dockedRight.get()) {
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), sx2.m19183o("Size ", i2, i, "→", " (left-docked, no correction needed)"));
                return;
            }
            int i3 = i - i2;
            this.overlayParams.x -= i3;
            String tag = KotlinExtensionKt.tag(this);
            int i4 = this.overlayParams.x;
            StringBuilder m19192x = sx2.m19192x("Size ", i2, i, "→", ", correcting x by -");
            m19192x.append(i3);
            m19192x.append(" → ");
            m19192x.append(i4);
            FlowLoggerKt.logd(tag, m19192x.toString());
            try {
                this.windowManager.updateViewLayout(view, this.overlayParams);
            } catch (IllegalArgumentException e) {
                AbstractC2387g.m11503y("onLayoutChange position fix skipped: ", e.getMessage(), KotlinExtensionKt.tag(this));
            } catch (IllegalStateException e2) {
                AbstractC2387g.m11503y("onLayoutChange position fix skipped: ", e2.getMessage(), KotlinExtensionKt.tag(this));
            }
        }
    }

    public final void updateDockedSide(int absX) {
        boolean z = absX > this.screenWidthPx / 2;
        if (z != this.dockedRight.getAndSet(z)) {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Docking side changed: ".concat(z ? "RIGHT" : "LEFT"));
        }
    }

    public final void updateScreenDimensions(int newScreenWidthPx, int newScreenHeightPx) {
        this.screenWidthPx = newScreenWidthPx;
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Screen dimensions updated to " + newScreenWidthPx + "x" + newScreenHeightPx);
    }
}

// ===== FILE: com/wispr/p010ui/view/GestureClassification.java =====
package com.wispr.p010ui.view;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, m14736d2 = {"Lcom/wispr/ui/view/GestureClassification;", "", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
final class GestureClassification {

    /* renamed from: d */
    public static final GestureClassification f15112d;

    /* renamed from: e */
    public static final GestureClassification f15113e;

    /* renamed from: i */
    public static final /* synthetic */ GestureClassification[] f15114i;

    static {
        GestureClassification gestureClassification = new GestureClassification("TAP", 0);
        f15112d = gestureClassification;
        GestureClassification gestureClassification2 = new GestureClassification("DRAG", 1);
        f15113e = gestureClassification2;
        GestureClassification[] gestureClassificationArr = {gestureClassification, gestureClassification2};
        f15114i = gestureClassificationArr;
        AbstractC3261a.m14855a(gestureClassificationArr);
    }

    public static GestureClassification valueOf(String str) {
        return (GestureClassification) Enum.valueOf(GestureClassification.class, str);
    }

    public static GestureClassification[] values() {
        return (GestureClassification[]) f15114i.clone();
    }
}

// ===== FILE: com/wispr/p010ui/view/IconifiedInstructionParagraphKt.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.C1803R;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.AbstractC3839wo;
import p000.av3;
import p000.c86;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.hn1;
import p000.nf4;
import p000.o40;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.rj2;
import p000.t05;
import p000.vo0;
import p000.wk0;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\u001aE\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\tH\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000e\u0010\r\u001a\u000f\u0010\u000f\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, m14736d2 = {"Lav3;", "modifier", "", "iconResId", "", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "iconContentDesc", "maxLinesDesc", "", "IconifiedInstructionParagraph", "(Lav3;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILyo0;II)V", "IconifiedInstructionPreviewParagraphPreview", "(Lyo0;I)V", "IconifiedInstructionPreviewParagraphPreview2", "IconifiedInstructionPreviewParagraphPreview3", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class IconifiedInstructionParagraphKt {
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void IconifiedInstructionParagraph(av3 av3Var, int i, String str, String str2, String str3, int i2, yo0 yo0Var, int i3, int i4) {
        av3 av3Var2;
        int i5;
        String str4;
        int i6;
        String str5;
        t05 m11860u;
        int i7;
        av3 av3Var3;
        int i8;
        String str6;
        int i9;
        str.getClass();
        str2.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(436812169);
        int i10 = i4 & 1;
        if (i10 != 0) {
            i5 = i3 | 6;
            av3Var2 = av3Var;
        } else if ((i3 & 6) == 0) {
            av3Var2 = av3Var;
            i5 = (gp0Var.m11832f(av3Var2) ? 4 : 2) | i3;
        } else {
            av3Var2 = av3Var;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= gp0Var.m11828d(i) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= gp0Var.m11832f(str) ? y13.f42929j : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= gp0Var.m11832f(str2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                str4 = str3;
                if (gp0Var.m11832f(str4)) {
                    i9 = AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
                    i5 |= i9;
                }
            } else {
                str4 = str3;
            }
            i9 = 8192;
            i5 |= i9;
        } else {
            str4 = str3;
        }
        int i11 = i4 & 32;
        if (i11 != 0) {
            i5 |= 196608;
        } else if ((196608 & i3) == 0) {
            i6 = i2;
            i5 |= gp0Var.m11828d(i6) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
            if (gp0Var.m11817V(i5 & 1, (74899 & i5) == 74898)) {
                str5 = str2;
                gp0Var.m11820Y();
            } else {
                gp0Var.m11823a0();
                int i12 = i3 & 1;
                xu3 xu3Var = xu3.f42743d;
                if (i12 == 0 || gp0Var.m11801C()) {
                    if (i10 != 0) {
                        av3Var2 = xu3Var;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        str4 = str;
                    }
                    if (i11 != 0) {
                        i7 = 2;
                        av3Var3 = av3Var2;
                        i8 = i5;
                        str6 = str4;
                        gp0Var.m11856r();
                        DpSize dpSize = DpSize.INSTANCE;
                        av3 m18207Q = qa7.m18207Q(av3Var3, dpSize.m22712getMediumD9Ej5fM());
                        ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
                        int hashCode = Long.hashCode(gp0Var.f19555T);
                        gj4 m11844l = gp0Var.m11844l();
                        av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18207Q);
                        vo0.f40536a.getClass();
                        Function0 function0 = C0370d.f4407b;
                        gp0Var.m11839i0();
                        if (gp0Var.f19554S) {
                            gp0Var.m11857r0();
                        } else {
                            gp0Var.m11842k(function0);
                        }
                        ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
                        ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
                        ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
                        ha4.m12126w(gp0Var, C0370d.f4416k);
                        ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
                        int i13 = i8 >> 3;
                        int i14 = i8 >> 9;
                        o40.m17399e(nf4.m16963r(i, gp0Var, i13 & 14), str6, AbstractC0119b.m636o(xu3Var, dpSize.m22710getLargeD9Ej5fM()), null, null, 0.0f, null, gp0Var, 8 | (i14 & 112), 120);
                        nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                        c86 largeBoldTextStyle = TypeKt.getLargeBoldTextStyle();
                        long j = wk0.f41513f;
                        h76.m12055d(str, null, j, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, largeBoldTextStyle, gp0Var, ((i8 >> 6) & 14) | 384, 0, 131066);
                        int i15 = i7;
                        str5 = str2;
                        h76.m12055d(str5, null, j, null, 0L, null, 0L, null, 0L, 0, false, i15, 0, null, TypeKt.getLargeTextStyle(), gp0Var, (i14 & 14) | 384, i13 & 57344, 114682);
                        gp0Var = gp0Var;
                        gp0Var.m11854q(true);
                        i6 = i15;
                        av3Var2 = av3Var3;
                        str4 = str6;
                    }
                } else {
                    gp0Var.m11820Y();
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                    }
                }
                av3Var3 = av3Var2;
                i8 = i5;
                str6 = str4;
                i7 = i6;
                gp0Var.m11856r();
                DpSize dpSize2 = DpSize.INSTANCE;
                av3 m18207Q2 = qa7.m18207Q(av3Var3, dpSize2.m22712getMediumD9Ej5fM());
                ql0 m17638a2 = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
                int hashCode2 = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l2 = gp0Var.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m18207Q2);
                vo0.f40536a.getClass();
                Function0 function02 = C0370d.f4407b;
                gp0Var.m11839i0();
                if (gp0Var.f19554S) {
                }
                ha4.m12129z(gp0Var, m17638a2, C0370d.f4412g);
                ha4.m12129z(gp0Var, m11844l2, C0370d.f4411f);
                ha4.m12122s(gp0Var, Integer.valueOf(hashCode2), C0370d.f4415j);
                ha4.m12126w(gp0Var, C0370d.f4416k);
                ha4.m12129z(gp0Var, m1010d2, C0370d.f4409d);
                int i132 = i8 >> 3;
                int i142 = i8 >> 9;
                o40.m17399e(nf4.m16963r(i, gp0Var, i132 & 14), str6, AbstractC0119b.m636o(xu3Var, dpSize2.m22710getLargeD9Ej5fM()), null, null, 0.0f, null, gp0Var, 8 | (i142 & 112), 120);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize2.m22715getSmallD9Ej5fM()));
                c86 largeBoldTextStyle2 = TypeKt.getLargeBoldTextStyle();
                long j2 = wk0.f41513f;
                h76.m12055d(str, null, j2, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, largeBoldTextStyle2, gp0Var, ((i8 >> 6) & 14) | 384, 0, 131066);
                int i152 = i7;
                str5 = str2;
                h76.m12055d(str5, null, j2, null, 0L, null, 0L, null, 0L, 0, false, i152, 0, null, TypeKt.getLargeTextStyle(), gp0Var, (i142 & 14) | 384, i132 & 57344, 114682);
                gp0Var = gp0Var;
                gp0Var.m11854q(true);
                i6 = i152;
                av3Var2 = av3Var3;
                str4 = str6;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                rj2 rj2Var = new rj2();
                rj2Var.f36551d = av3Var2;
                rj2Var.f36552e = i;
                rj2Var.f36553i = str;
                rj2Var.f36554v = str5;
                rj2Var.f36555w = str4;
                rj2Var.f36548A = i6;
                rj2Var.f36549B = i3;
                rj2Var.f36550L = i4;
                VarHandle.storeStoreFence();
                m11860u.f38135d = rj2Var;
                return;
            }
            return;
        }
        i6 = i2;
        if (gp0Var.m11817V(i5 & 1, (74899 & i5) == 74898)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconifiedInstructionParagraph$lambda$1(av3 av3Var, int i, String str, String str2, String str3, int i2, int i3, int i4, yo0 yo0Var, int i5) {
        IconifiedInstructionParagraph(av3Var, i, str, str2, str3, i2, yo0Var, ec4.m9957S(i3 | 1), i4);
        return Unit.f27308a;
    }

    private static final void IconifiedInstructionPreviewParagraphPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-979294085);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            IconifiedInstructionParagraph(null, C1803R.drawable.ic_tap, "Tap in any text field", "Flow appears automatically", null, 0, gp0Var, 3456, 49);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(28);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconifiedInstructionPreviewParagraphPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        IconifiedInstructionPreviewParagraphPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void IconifiedInstructionPreviewParagraphPreview2(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-605311107);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            IconifiedInstructionParagraph(null, C1803R.drawable.ic_mic_sm, "Press and hold to speak", "Say what you want to write", null, 0, gp0Var, 3456, 49);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(29);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconifiedInstructionPreviewParagraphPreview2$lambda$0(int i, yo0 yo0Var, int i2) {
        IconifiedInstructionPreviewParagraphPreview2(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void IconifiedInstructionPreviewParagraphPreview3(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1213387970);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            IconifiedInstructionParagraph(null, C1803R.drawable.ic_font, "Your speech becomes text", "Right where you're typing.\nIn any app.", null, 0, gp0Var, 3456, 49);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(27);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconifiedInstructionPreviewParagraphPreview3$lambda$0(int i, yo0 yo0Var, int i2) {
        IconifiedInstructionPreviewParagraphPreview3(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/IconifiedNoticeParagraphKt.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.design.C1803R;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.AbstractC3839wo;
import p000.av3;
import p000.c86;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.nf4;
import p000.o40;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.sj2;
import p000.t05;
import p000.tj2;
import p000.vo0;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a=\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\r\u001a\u00020\bH\u0003¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, m14736d2 = {"Lav3;", "modifier", "", "iconResId", "", AudioSharingTelemetry.Content.TEXT, "iconContentDesc", "maxLinesDesc", "", "IconifiedNoticeParagraph", "(Lav3;ILjava/lang/String;Ljava/lang/String;ILyo0;II)V", "IconifiedNoticeParagraphPreview", "(Lyo0;I)V", "IconifiedNoticeParagraphPreview2", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class IconifiedNoticeParagraphKt {
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void IconifiedNoticeParagraph(av3 av3Var, int i, String str, String str2, int i2, yo0 yo0Var, int i3, int i4) {
        av3 av3Var2;
        int i5;
        String str3;
        int i6;
        t05 m11860u;
        int i7;
        av3 av3Var3;
        int i8;
        String str4;
        int i9;
        str.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(708174368);
        int i10 = i4 & 1;
        if (i10 != 0) {
            i5 = i3 | 6;
            av3Var2 = av3Var;
        } else if ((i3 & 6) == 0) {
            av3Var2 = av3Var;
            i5 = (gp0Var.m11832f(av3Var2) ? 4 : 2) | i3;
        } else {
            av3Var2 = av3Var;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= gp0Var.m11828d(i) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= gp0Var.m11832f(str) ? y13.f42929j : 128;
        }
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                str3 = str2;
                if (gp0Var.m11832f(str3)) {
                    i9 = 2048;
                    i5 |= i9;
                }
            } else {
                str3 = str2;
            }
            i9 = 1024;
            i5 |= i9;
        } else {
            str3 = str2;
        }
        int i11 = i4 & 16;
        if (i11 != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            i6 = i2;
            i5 |= gp0Var.m11828d(i6) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            if (gp0Var.m11817V(i5 & 1, (i5 & 9363) == 9362)) {
                gp0Var.m11820Y();
            } else {
                gp0Var.m11823a0();
                int i12 = i3 & 1;
                xu3 xu3Var = xu3.f42743d;
                if (i12 == 0 || gp0Var.m11801C()) {
                    if (i10 != 0) {
                        av3Var2 = xu3Var;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        str3 = str;
                    }
                    if (i11 != 0) {
                        i7 = 4;
                        av3Var3 = av3Var2;
                        i8 = i5;
                        str4 = str3;
                        gp0Var.m11856r();
                        av3 m18207Q = qa7.m18207Q(AbstractC0119b.m626e(av3Var3, 1.0f), 20.0f);
                        ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var, 48);
                        int hashCode = Long.hashCode(gp0Var.f19555T);
                        gj4 m11844l = gp0Var.m11844l();
                        av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18207Q);
                        vo0.f40536a.getClass();
                        Function0 function0 = C0370d.f4407b;
                        gp0Var.m11839i0();
                        if (gp0Var.f19554S) {
                            gp0Var.m11857r0();
                        } else {
                            gp0Var.m11842k(function0);
                        }
                        ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
                        ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
                        ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
                        ha4.m12126w(gp0Var, C0370d.f4416k);
                        ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
                        int i13 = i8 >> 6;
                        o40.m17399e(nf4.m16963r(i, gp0Var, (i8 >> 3) & 14), str4, AbstractC0119b.m636o(xu3Var, DpSize.INSTANCE.m22710getLargeD9Ej5fM()), null, null, 0.0f, null, gp0Var, 8 | (i13 & 112), 120);
                        nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, 12.0f));
                        h76.m12055d(str, null, ColorKt.getM3Gray(), null, 0L, null, 0L, null, 0L, 0, false, i7, 0, null, c86.m2902a(TypeKt.getLargeTextStyle(), 0L, 0L, null, null, 0L, 0L, null, 16744447), gp0Var, i13 & 14, i8 & 57344, 114682);
                        gp0Var = gp0Var;
                        gp0Var.m11854q(true);
                        i6 = i7;
                        str3 = str4;
                        av3Var2 = av3Var3;
                    }
                } else {
                    gp0Var.m11820Y();
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                    }
                }
                av3Var3 = av3Var2;
                i8 = i5;
                str4 = str3;
                i7 = i6;
                gp0Var.m11856r();
                av3 m18207Q2 = qa7.m18207Q(AbstractC0119b.m626e(av3Var3, 1.0f), 20.0f);
                ql0 m17638a2 = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var, 48);
                int hashCode2 = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l2 = gp0Var.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m18207Q2);
                vo0.f40536a.getClass();
                Function0 function02 = C0370d.f4407b;
                gp0Var.m11839i0();
                if (gp0Var.f19554S) {
                }
                ha4.m12129z(gp0Var, m17638a2, C0370d.f4412g);
                ha4.m12129z(gp0Var, m11844l2, C0370d.f4411f);
                ha4.m12122s(gp0Var, Integer.valueOf(hashCode2), C0370d.f4415j);
                ha4.m12126w(gp0Var, C0370d.f4416k);
                ha4.m12129z(gp0Var, m1010d2, C0370d.f4409d);
                int i132 = i8 >> 6;
                o40.m17399e(nf4.m16963r(i, gp0Var, (i8 >> 3) & 14), str4, AbstractC0119b.m636o(xu3Var, DpSize.INSTANCE.m22710getLargeD9Ej5fM()), null, null, 0.0f, null, gp0Var, 8 | (i132 & 112), 120);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, 12.0f));
                h76.m12055d(str, null, ColorKt.getM3Gray(), null, 0L, null, 0L, null, 0L, 0, false, i7, 0, null, c86.m2902a(TypeKt.getLargeTextStyle(), 0L, 0L, null, null, 0L, 0L, null, 16744447), gp0Var, i132 & 14, i8 & 57344, 114682);
                gp0Var = gp0Var;
                gp0Var.m11854q(true);
                i6 = i7;
                str3 = str4;
                av3Var2 = av3Var3;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                tj2 tj2Var = new tj2();
                tj2Var.f38642d = av3Var2;
                tj2Var.f38643e = i;
                tj2Var.f38644i = str;
                tj2Var.f38645v = str3;
                tj2Var.f38646w = i6;
                tj2Var.f38640A = i3;
                tj2Var.f38641B = i4;
                VarHandle.storeStoreFence();
                m11860u.f38135d = tj2Var;
                return;
            }
            return;
        }
        i6 = i2;
        if (gp0Var.m11817V(i5 & 1, (i5 & 9363) == 9362)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconifiedNoticeParagraph$lambda$1(av3 av3Var, int i, String str, String str2, int i2, int i3, int i4, yo0 yo0Var, int i5) {
        IconifiedNoticeParagraph(av3Var, i, str, str2, i2, yo0Var, ec4.m9957S(i3 | 1), i4);
        return Unit.f27308a;
    }

    private static final void IconifiedNoticeParagraphPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-197004609);
        int i2 = 0;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            IconifiedNoticeParagraph(null, C1803R.drawable.ic_privacy_lock, "Flow doesn't read your screen\nor access your content", null, 0, gp0Var, 384, 25);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(i2);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconifiedNoticeParagraphPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        IconifiedNoticeParagraphPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void IconifiedNoticeParagraphPreview2(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-62188487);
        int i2 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            IconifiedNoticeParagraph(null, C1803R.drawable.ic_obfuscated, "None of your dictation data will be stored or used for model training by us or any third party", null, 0, gp0Var, 384, 25);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(i2);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconifiedNoticeParagraphPreview2$lambda$0(int i, yo0 yo0Var, int i2) {
        IconifiedNoticeParagraphPreview2(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/LifecycleAwareExoPlayerKt.java =====
package com.wispr.p010ui.view;

import android.content.Context;
import android.media.AudioTrack;
import android.media.Spatializer;
import android.os.Handler;
import android.view.Surface;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.runtime.AbstractC0302h;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.C3385l5;
import p000.C3812vy;
import p000.C3843ws;
import p000.RunnableC3383l3;
import p000.bc3;
import p000.cp3;
import p000.cq1;
import p000.dz0;
import p000.f11;
import p000.fp2;
import p000.gp0;
import p000.hl6;
import p000.iq1;
import p000.k16;
import p000.kx0;
import p000.l61;
import p000.lc3;
import p000.m51;
import p000.mc3;
import p000.n51;
import p000.om4;
import p000.pp1;
import p000.s31;
import p000.s51;
import p000.t11;
import p000.tf6;
import p000.uy3;
import p000.xo0;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m14736d2 = {"", SubscriberAttributeKt.JSON_NAME_KEY, "Lkotlin/Function1;", "Landroid/content/Context;", "Lpp1;", "factory", "Lzt5;", "rememberLifecycleAwareExoPlayer", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lyo0;I)Lzt5;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class LifecycleAwareExoPlayerKt {
    public static final zt5 rememberLifecycleAwareExoPlayer(Object obj, Function1<? super Context, ? extends pp1> function1, yo0 yo0Var, int i) {
        obj.getClass();
        function1.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
        boolean m11832f = gp0Var.m11832f(obj);
        Object m11815Q = gp0Var.m11815Q();
        tf6 tf6Var = xo0.f42596a;
        if (m11832f || m11815Q == tf6Var) {
            m11815Q = AbstractC0302h.m985g(null);
            gp0Var.m11851o0(m11815Q);
        }
        uy3 uy3Var = (uy3) m11815Q;
        boolean m11836h = ((((i & 112) ^ 48) > 32 && gp0Var.m11832f(function1)) || (i & 48) == 32) | gp0Var.m11836h(context) | gp0Var.m11832f(uy3Var);
        Object m11815Q2 = gp0Var.m11815Q();
        Object obj2 = m11815Q2;
        if (m11836h || m11815Q2 == tf6Var) {
            C3385l5 c3385l5 = new C3385l5(20);
            c3385l5.f29830e = function1;
            c3385l5.f29832v = context;
            c3385l5.f29831i = uy3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3385l5);
            obj2 = c3385l5;
        }
        bc3.m2420c(obj, context, null, (Function1) obj2, gp0Var, i & 14);
        return uy3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final mc3 rememberLifecycleAwareExoPlayer$lambda$1$0(Function1 function1, Context context, final uy3 uy3Var, final lc3 lc3Var) {
        lc3Var.getClass();
        final pp1 pp1Var = (pp1) function1.invoke(context);
        uy3Var.setValue(pp1Var);
        return new mc3() { // from class: com.wispr.ui.view.LifecycleAwareExoPlayerKt$rememberLifecycleAwareExoPlayer$lambda$1$0$$inlined$onStopOrDispose$1
            @Override // p000.mc3
            public void runStopOrDisposeEffect() {
                String str;
                boolean z;
                m51 m51Var;
                AudioTrack audioTrack;
                uy3Var.setValue(null);
                cq1 cq1Var = (cq1) pp1Var;
                cq1Var.getClass();
                StringBuilder sb = new StringBuilder("Release ");
                sb.append(Integer.toHexString(System.identityHashCode(cq1Var)));
                sb.append(" [AndroidXMedia3/1.3.1] [");
                sb.append(hl6.f20669e);
                sb.append("] [");
                HashSet hashSet = cp3.f15156a;
                synchronized (cp3.class) {
                    str = cp3.f15157b;
                }
                sb.append(str);
                sb.append("]");
                dz0.m9699H(sb.toString());
                cq1Var.m8863O();
                int i = hl6.f20665a;
                if (i < 21 && (audioTrack = cq1Var.f15188O) != null) {
                    audioTrack.release();
                    cq1Var.f15188O = null;
                }
                cq1Var.f15234z.m2410n();
                cq1Var.f15175B.getClass();
                cq1Var.f15176C.getClass();
                C3843ws c3843ws = cq1Var.f15174A;
                c3843ws.f41712c = null;
                c3843ws.m20628a();
                iq1 iq1Var = cq1Var.f15219k;
                synchronized (iq1Var) {
                    if (!iq1Var.f24957c0 && iq1Var.f24942N.getThread().isAlive()) {
                        iq1Var.f24940L.m14495d(7);
                        s31 s31Var = new s31(2);
                        s31Var.f37128e = iq1Var;
                        VarHandle.storeStoreFence();
                        iq1Var.m13938h0(s31Var, iq1Var.f24953Y);
                        z = iq1Var.f24957c0;
                    }
                    z = true;
                }
                if (!z) {
                    cq1Var.f15220l.m2488e(10, new l61(11));
                }
                cq1Var.f15220l.m2487d();
                cq1Var.f15216i.f26559a.removeCallbacksAndMessages(null);
                t11 t11Var = cq1Var.f15228t;
                f11 f11Var = cq1Var.f15226r;
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) t11Var.f38152b.f43504e;
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    C3812vy c3812vy = (C3812vy) it.next();
                    if (c3812vy.f40804b == f11Var) {
                        c3812vy.f40805c = true;
                        copyOnWriteArrayList.remove(c3812vy);
                    }
                }
                om4 om4Var = cq1Var.f15213g0;
                if (om4Var.f33654o) {
                    cq1Var.f15213g0 = om4Var.m17658a();
                }
                om4 m17664g = cq1Var.f15213g0.m17664g(1);
                cq1Var.f15213g0 = m17664g;
                om4 m17659b = m17664g.m17659b(m17664g.f33641b);
                cq1Var.f15213g0 = m17659b;
                m17659b.f33655p = m17659b.f33657r;
                cq1Var.f15213g0.f33656q = 0L;
                f11 f11Var2 = cq1Var.f15226r;
                k16 k16Var = f11Var2.f17575L;
                fp2.m11334o(k16Var);
                RunnableC3383l3 runnableC3383l3 = new RunnableC3383l3(9);
                runnableC3383l3.f29770e = f11Var2;
                VarHandle.storeStoreFence();
                k16Var.m14494c(runnableC3383l3);
                s51 s51Var = cq1Var.f15214h;
                synchronized (s51Var.f37175c) {
                    if (i >= 32) {
                        try {
                            n51 n51Var = s51Var.f37180h;
                            if (n51Var != null && (m51Var = (m51) n51Var.f31921e) != null && ((Handler) n51Var.f31920d) != null) {
                                ((Spatializer) n51Var.f31919c).removeOnSpatializerStateChangedListener(m51Var);
                                ((Handler) n51Var.f31920d).removeCallbacksAndMessages(null);
                                n51Var.f31920d = null;
                                n51Var.f31921e = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                s51Var.f37173a = null;
                s51Var.f37174b = null;
                cq1Var.m8887y();
                Surface surface = cq1Var.f15190Q;
                if (surface != null) {
                    surface.release();
                    cq1Var.f15190Q = null;
                }
                cq1Var.f15203b0 = kx0.f29557b;
            }
        };
    }
}

// ===== FILE: com/wispr/p010ui/view/MakeFlowSoundLikeYouCardKt.java =====
package com.wispr.p010ui.view;

import com.wispr.design.DimenKt;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.C1966R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.AbstractC2387g;
import p000.C2280ei;
import p000.C2443hi;
import p000.C3895y4;
import p000.av3;
import p000.b22;
import p000.ec4;
import p000.fh3;
import p000.gp0;
import p000.lh3;
import p000.t05;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m14736d2 = {"Lav3;", "modifier", "Lkotlin/Function0;", "", "onTap", "MakeFlowSoundLikeYouCard", "(Lav3;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "MakeFlowSoundLikeYouCardPreview", "(Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class MakeFlowSoundLikeYouCardKt {
    public static final void MakeFlowSoundLikeYouCard(av3 av3Var, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        av3 av3Var3;
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1639042884);
        int i4 = i2 & 1;
        if (i4 != 0) {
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
            i3 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            av3Var3 = i4 != 0 ? xu3.f42743d : av3Var2;
            StringBuilder sb = new StringBuilder(16);
            ArrayList m11493o = AbstractC2387g.m11493o();
            new ArrayList();
            sb.append(xe4.m20884w(gp0Var, C1966R.string.make_flow_sound_like_you_title));
            String sb2 = sb.toString();
            ArrayList arrayList = new ArrayList(m11493o.size());
            int size = m11493o.size();
            for (int i5 = 0; i5 < size; i5 = AbstractC2387g.m11479a(sb, (C2280ei) m11493o.get(i5), arrayList, i5, 1)) {
            }
            C2443hi c2443hi = new C2443hi(sb2, arrayList);
            StringBuilder sb3 = new StringBuilder(16);
            ArrayList m11493o2 = AbstractC2387g.m11493o();
            new ArrayList();
            sb3.append(xe4.m20884w(gp0Var, C1966R.string.make_flow_sound_like_you_description));
            String sb4 = sb3.toString();
            ArrayList arrayList2 = new ArrayList(m11493o2.size());
            int size2 = m11493o2.size();
            for (int i6 = 0; i6 < size2; i6 = AbstractC2387g.m11479a(sb3, (C2280ei) m11493o2.get(i6), arrayList2, i6, 1)) {
            }
            NonErrorCardComposableKt.m22894NonErrorCardComposableSP1uraA(av3Var3, c2443hi, new C2443hi(sb4, arrayList2), xe4.m20884w(gp0Var, C1966R.string.make_flow_sound_like_you_button), 0L, ActionCardsPagerComposableKt.getActionCardTitleStyle(), b22.f7392L, TypeKt.getTranscriptBodyStyle(), TypeKt.getTranscriptBodyStyle(), DimenKt.getActionCardContentPadding(), 0.0f, null, function0, gp0Var, (i3 & 14) | 1572864, ((i3 << 3) & 896) | 6, 2064);
        } else {
            gp0Var.m11820Y();
            av3Var3 = av3Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3895y4 c3895y4 = new C3895y4(9);
            c3895y4.f42990i = av3Var3;
            c3895y4.f42989e = function0;
            c3895y4.f42991v = i;
            c3895y4.f42992w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3895y4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MakeFlowSoundLikeYouCard$lambda$2(av3 av3Var, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        MakeFlowSoundLikeYouCard(av3Var, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void MakeFlowSoundLikeYouCardPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(490562207);
        int i2 = 19;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new lh3(i2);
                gp0Var.m11851o0(m11815Q);
            }
            MakeFlowSoundLikeYouCard(null, (Function0) m11815Q, gp0Var, 48, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fh3 fh3Var = new fh3(i2);
            fh3Var.f18073e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fh3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MakeFlowSoundLikeYouCardPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        MakeFlowSoundLikeYouCardPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/NonErrorCardComposableKt.java =====
package com.wispr.p010ui.view;

import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.CardDismiss;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.protection.BatteryPermissionCoordinator;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.AbstractC2387g;
import p000.C2280ei;
import p000.C2443hi;
import p000.av3;
import p000.b22;
import p000.c86;
import p000.cd4;
import p000.db0;
import p000.dd0;
import p000.e34;
import p000.ec4;
import p000.en1;
import p000.fh3;
import p000.gn1;
import p000.gp0;
import p000.lh3;
import p000.qa7;
import p000.t05;
import p000.tf6;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\u001a\u0091\u0001\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001b\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001d\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u001d\u0010\u001c\u001a\u001f\u0010 \u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b \u0010!\u001a\u000f\u0010\"\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\"\u0010\u001c\u001a\u000f\u0010#\u001a\u00020\u0016H\u0003¢\u0006\u0004\b#\u0010\u001c\u001a\u000f\u0010$\u001a\u00020\u0016H\u0003¢\u0006\u0004\b$\u0010\u001c\u001a\u000f\u0010%\u001a\u00020\u0016H\u0003¢\u0006\u0004\b%\u0010\u001c\"\u0014\u0010&\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010'\"\u0014\u0010(\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010'¨\u0006)"}, m14736d2 = {"Lav3;", "modifier", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lwk0;", "bgColor", "Lc86;", "titleStyle", "Lb22;", "titleFontWeight", "descriptionStyle", "buttonTextStyle", "Lcd4;", "contentPadding", "Lbf1;", "outerHorizontalPadding", "Lcom/wispr/design/components/CardDismiss;", "dismiss", "Lkotlin/Function0;", "", "onButtonClick", "NonErrorCardComposable-SP1uraA", "(Lav3;Lhi;Lhi;Ljava/lang/String;JLc86;Lb22;Lc86;Lc86;Lcd4;FLcom/wispr/design/components/CardDismiss;Lkotlin/jvm/functions/Function0;Lyo0;III)V", "NonErrorCardComposable", "NonErrorCardPreview", "(Lyo0;I)V", "ServiceNotRunningWarningCardPreview", "", "isDismissible", "NonErrorCardPreviewContent", "(Ljava/lang/String;ZLyo0;I)V", "NonErrorCardDismissiblePreview", "NonErrorCardDismissibleLongTitlePreview", "NonErrorCardLongTitlePreview", "NonErrorCardFontScalePreview", "STYLES_PREVIEW_TITLE", "Ljava/lang/String;", "LONG_PREVIEW_TITLE", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class NonErrorCardComposableKt {
    private static final String LONG_PREVIEW_TITLE = "Make Flow sound like you in every app you write in";
    private static final String STYLES_PREVIEW_TITLE = "Make Flow sound like you";

    /* JADX WARN: Removed duplicated region for block: B:111:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0190  */
    /* renamed from: NonErrorCardComposable-SP1uraA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m22894NonErrorCardComposableSP1uraA(av3 av3Var, C2443hi c2443hi, C2443hi c2443hi2, String str, long j, c86 c86Var, b22 b22Var, c86 c86Var2, c86 c86Var3, cd4 cd4Var, float f, CardDismiss cardDismiss, Function0<Unit> function0, yo0 yo0Var, int i, int i2, int i3) {
        int i4;
        long j2;
        c86 c86Var4;
        b22 b22Var2;
        c86 c86Var5;
        int i5;
        int i6;
        int i7;
        C2443hi c2443hi3;
        C2443hi c2443hi4;
        String str2;
        av3 av3Var2;
        cd4 cd4Var2;
        float f2;
        c86 c86Var6;
        long j3;
        b22 b22Var3;
        c86 c86Var7;
        CardDismiss cardDismiss2;
        t05 m11860u;
        c86 c86Var8;
        cd4 cd4Var3;
        float f3;
        int i8;
        int i9;
        c86 c86Var9;
        int i10;
        int i11;
        int i12;
        int i13;
        c2443hi.getClass();
        c2443hi2.getClass();
        str.getClass();
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1961055674);
        int i14 = i3 & 1;
        if (i14 != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (gp0Var.m11832f(av3Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= gp0Var.m11832f(c2443hi) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= gp0Var.m11832f(c2443hi2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= gp0Var.m11832f(str) ? 2048 : 1024;
        }
        int i15 = i3 & 16;
        if (i15 != 0) {
            i4 |= 24576;
            j2 = j;
        } else {
            j2 = j;
            if ((i & 24576) == 0) {
                i4 |= gp0Var.m11830e(j2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            }
        }
        if ((i & 196608) == 0) {
            c86Var4 = c86Var;
            i4 |= ((i3 & 32) == 0 && gp0Var.m11832f(c86Var4)) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        } else {
            c86Var4 = c86Var;
        }
        int i16 = i3 & 64;
        if (i16 != 0) {
            i4 |= 1572864;
            b22Var2 = b22Var;
        } else {
            b22Var2 = b22Var;
            if ((i & 1572864) == 0) {
                i4 |= gp0Var.m11832f(b22Var2) ? 1048576 : 524288;
            }
        }
        if ((i & 12582912) == 0) {
            if ((i3 & 128) == 0) {
                c86Var5 = c86Var2;
                if (gp0Var.m11832f(c86Var5)) {
                    i13 = 8388608;
                    i4 |= i13;
                }
            } else {
                c86Var5 = c86Var2;
            }
            i13 = 4194304;
            i4 |= i13;
        } else {
            c86Var5 = c86Var2;
        }
        if ((i & 100663296) == 0) {
            if ((i3 & y13.f42929j) == 0 && gp0Var.m11832f(c86Var3)) {
                i12 = 67108864;
                i4 |= i12;
            }
            i12 = 33554432;
            i4 |= i12;
        }
        if ((i & WordLimitSheetLaunch.FLAGS) == 0) {
            if ((i3 & 512) == 0 && gp0Var.m11832f(cd4Var)) {
                i11 = 536870912;
                i4 |= i11;
            }
            i11 = BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
            i4 |= i11;
        }
        if ((i2 & 6) == 0) {
            if ((i3 & 1024) == 0 && gp0Var.m11826c(f)) {
                i10 = 4;
                i5 = i2 | i10;
            }
            i10 = 2;
            i5 = i2 | i10;
        } else {
            i5 = i2;
        }
        int i17 = i3 & 2048;
        if (i17 != 0) {
            i5 |= 48;
        } else if ((i2 & 48) == 0) {
            i6 = i17;
            i5 |= gp0Var.m11832f(cardDismiss) ? 32 : 16;
            if ((i2 & 384) == 0) {
                i5 |= gp0Var.m11836h(function0) ? 256 : 128;
            }
            i7 = i5;
            if (gp0Var.m11817V(i4 & 1, (i4 & 306783379) == 306783378 || (i7 & 147) != 146)) {
                c2443hi3 = c2443hi;
                c2443hi4 = c2443hi2;
                str2 = str;
                gp0Var.m11820Y();
                av3Var2 = av3Var;
                cd4Var2 = cd4Var;
                f2 = f;
                c86Var6 = c86Var4;
                j3 = j2;
                b22Var3 = b22Var2;
                c86Var7 = c86Var3;
                cardDismiss2 = cardDismiss;
            } else {
                gp0Var.m11823a0();
                if ((i & 1) == 0 || gp0Var.m11801C()) {
                    av3 av3Var3 = i14 != 0 ? xu3.f42743d : av3Var;
                    if (i15 != 0) {
                        j2 = dd0.m9307f(4294957226L);
                    }
                    if ((i3 & 32) != 0) {
                        c86Var6 = TypeKt.getLargeTextStyle();
                        i4 &= -458753;
                    } else {
                        c86Var6 = c86Var4;
                    }
                    b22Var3 = i16 != 0 ? b22.f7395O : b22Var2;
                    if ((i3 & 128) != 0) {
                        i4 &= -29360129;
                        c86Var5 = TypeKt.getDefaultTextStyle();
                    }
                    if ((i3 & y13.f42929j) != 0) {
                        c86Var8 = TypeKt.getDefaultTextStyle();
                        i4 &= -234881025;
                    } else {
                        c86Var8 = c86Var3;
                    }
                    if ((i3 & 512) != 0) {
                        cd4Var3 = qa7.m18216b(DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2);
                        i4 &= -1879048193;
                    } else {
                        cd4Var3 = cd4Var;
                    }
                    if ((i3 & 1024) != 0) {
                        f3 = DpSize.INSTANCE.m22707getExtraSmallD9Ej5fM();
                        i7 &= -15;
                    } else {
                        f3 = f;
                    }
                    if (i6 != 0) {
                        cardDismiss2 = null;
                        av3 av3Var4 = av3Var3;
                        i8 = i7;
                        av3Var2 = av3Var4;
                        int i18 = i4;
                        cd4Var2 = cd4Var3;
                        i9 = i18;
                    } else {
                        av3 av3Var5 = av3Var3;
                        i8 = i7;
                        av3Var2 = av3Var5;
                        int i19 = i4;
                        cd4Var2 = cd4Var3;
                        i9 = i19;
                        cardDismiss2 = cardDismiss;
                    }
                    j3 = j2;
                    c86Var7 = c86Var8;
                    c86Var9 = c86Var5;
                    f2 = f3;
                } else {
                    gp0Var.m11820Y();
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                    }
                    if ((i3 & 128) != 0) {
                        i4 &= -29360129;
                    }
                    if ((i3 & y13.f42929j) != 0) {
                        i4 &= -234881025;
                    }
                    if ((i3 & 512) != 0) {
                        i4 &= -1879048193;
                    }
                    if ((i3 & 1024) != 0) {
                        i7 &= -15;
                    }
                    f2 = f;
                    i8 = i7;
                    c86Var6 = c86Var4;
                    j3 = j2;
                    i9 = i4;
                    b22Var3 = b22Var2;
                    c86Var9 = c86Var5;
                    av3Var2 = av3Var;
                    c86Var7 = c86Var3;
                    cd4Var2 = cd4Var;
                    cardDismiss2 = cardDismiss;
                }
                gp0Var.m11856r();
                int i20 = i9 & 2147483646;
                int i21 = i8 & 1022;
                c2443hi4 = c2443hi2;
                str2 = str;
                c2443hi3 = c2443hi;
                ErrorCardComposableKt.m22893ErrorCardComposableSP1uraA(av3Var2, c2443hi3, c2443hi4, str2, j3, c86Var6, b22Var3, c86Var9, c86Var7, cd4Var2, f2, cardDismiss2, function0, gp0Var, i20, i21, 0);
                c86Var5 = c86Var9;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                en1 en1Var = new en1(1);
                en1Var.f17162e = av3Var2;
                en1Var.f17163i = c2443hi3;
                en1Var.f17164v = c2443hi4;
                en1Var.f17165w = str2;
                en1Var.f17149A = j3;
                en1Var.f17150B = c86Var6;
                en1Var.f17151L = b22Var3;
                en1Var.f17152M = c86Var5;
                en1Var.f17153N = c86Var7;
                en1Var.f17154O = cd4Var2;
                en1Var.f17155P = f2;
                en1Var.f17156Q = cardDismiss2;
                en1Var.f17157R = function0;
                en1Var.f17158S = i;
                en1Var.f17159T = i2;
                en1Var.f17160U = i3;
                VarHandle.storeStoreFence();
                m11860u.f38135d = en1Var;
                return;
            }
            return;
        }
        i6 = i17;
        if ((i2 & 384) == 0) {
        }
        i7 = i5;
        if (gp0Var.m11817V(i4 & 1, (i4 & 306783379) == 306783378 || (i7 & 147) != 146)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NonErrorCardComposable_SP1uraA$lambda$0(av3 av3Var, C2443hi c2443hi, C2443hi c2443hi2, String str, long j, c86 c86Var, b22 b22Var, c86 c86Var2, c86 c86Var3, cd4 cd4Var, float f, CardDismiss cardDismiss, Function0 function0, int i, int i2, int i3, yo0 yo0Var, int i4) {
        m22894NonErrorCardComposableSP1uraA(av3Var, c2443hi, c2443hi2, str, j, c86Var, b22Var, c86Var2, c86Var3, cd4Var, f, cardDismiss, function0, yo0Var, ec4.m9957S(i | 1), ec4.m9957S(i2), i3);
        return Unit.f27308a;
    }

    private static final void NonErrorCardDismissibleLongTitlePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1578356082);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            NonErrorCardPreviewContent(LONG_PREVIEW_TITLE, true, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fh3 fh3Var = new fh3(22);
            fh3Var.f18073e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fh3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NonErrorCardDismissibleLongTitlePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        NonErrorCardDismissibleLongTitlePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void NonErrorCardDismissiblePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1736394372);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            NonErrorCardPreviewContent(STYLES_PREVIEW_TITLE, true, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fh3 fh3Var = new fh3(24);
            fh3Var.f18073e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fh3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NonErrorCardDismissiblePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        NonErrorCardDismissiblePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void NonErrorCardFontScalePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1037550555);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            NonErrorCardPreviewContent(STYLES_PREVIEW_TITLE, false, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fh3 fh3Var = new fh3(23);
            fh3Var.f18073e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fh3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NonErrorCardFontScalePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        NonErrorCardFontScalePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void NonErrorCardLongTitlePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-140692836);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            NonErrorCardPreviewContent(LONG_PREVIEW_TITLE, false, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fh3 fh3Var = new fh3(21);
            fh3Var.f18073e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fh3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NonErrorCardLongTitlePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        NonErrorCardLongTitlePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void NonErrorCardPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-2425582);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            StringBuilder sb = new StringBuilder(16);
            ArrayList m11493o = AbstractC2387g.m11493o();
            String m9164n = db0.m9164n(sb, "Keep Wispr Flow running");
            ArrayList arrayList = new ArrayList(m11493o.size());
            int size = m11493o.size();
            for (int i2 = 0; i2 < size; i2 = AbstractC2387g.m11479a(sb, (C2280ei) m11493o.get(i2), arrayList, i2, 1)) {
            }
            C2443hi c2443hi = new C2443hi(m9164n, arrayList);
            StringBuilder sb2 = new StringBuilder(16);
            ArrayList m11493o2 = AbstractC2387g.m11493o();
            String m9164n2 = db0.m9164n(sb2, "This helps Wispr Flow stay ready when you need it.\u2028You can change this anytime");
            ArrayList arrayList2 = new ArrayList(m11493o2.size());
            int size2 = m11493o2.size();
            for (int i3 = 0; i3 < size2; i3 = AbstractC2387g.m11479a(sb2, (C2280ei) m11493o2.get(i3), arrayList2, i3, 1)) {
            }
            C2443hi c2443hi2 = new C2443hi(m9164n2, arrayList2);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new lh3(29);
                gp0Var.m11851o0(m11815Q);
            }
            m22894NonErrorCardComposableSP1uraA(null, c2443hi, c2443hi2, "Allow", 0L, null, null, null, null, null, 0.0f, null, (Function0) m11815Q, gp0Var, 3072, 384, 4081);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fh3 fh3Var = new fh3(20);
            fh3Var.f18073e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fh3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NonErrorCardPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        NonErrorCardPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void NonErrorCardPreviewContent(String str, boolean z, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        int i3;
        CardDismiss cardDismiss;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-581942428);
        if ((i & 6) == 0) {
            i2 = i | (gp0Var2.m11832f(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var2.m11834g(z) ? 32 : 16;
        }
        int i4 = 0;
        if (gp0Var2.m11817V(i2 & 1, (i2 & 19) != 18)) {
            C2443hi c2443hi = new C2443hi(str);
            C2443hi c2443hi2 = new C2443hi("Flow adapts to how you write in different apps");
            tf6 tf6Var = xo0.f42596a;
            if (z) {
                gp0Var2.m11831e0(-900915171);
                Object m11815Q = gp0Var2.m11815Q();
                if (m11815Q == tf6Var) {
                    m11815Q = new lh3(28);
                    gp0Var2.m11851o0(m11815Q);
                }
                cardDismiss = new CardDismiss("Dismiss", (Function0) m11815Q);
                gp0Var2.m11854q(false);
            } else {
                gp0Var2.m11831e0(2136430873);
                gp0Var2.m11854q(false);
                cardDismiss = null;
            }
            CardDismiss cardDismiss2 = cardDismiss;
            Object m11815Q2 = gp0Var2.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new e34(i4);
                gp0Var2.m11851o0(m11815Q2);
            }
            gp0Var = gp0Var2;
            i3 = 2;
            m22894NonErrorCardComposableSP1uraA(null, c2443hi, c2443hi2, "Start now", 0L, null, null, null, null, null, 0.0f, cardDismiss2, (Function0) m11815Q2, gp0Var, 3456, 384, 2033);
        } else {
            gp0Var = gp0Var2;
            i3 = 2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            gn1 gn1Var = new gn1(i3);
            gn1Var.f19486e = str;
            gn1Var.f19487i = z;
            gn1Var.f19488v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = gn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NonErrorCardPreviewContent$lambda$2(String str, boolean z, int i, yo0 yo0Var, int i2) {
        NonErrorCardPreviewContent(str, z, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ServiceNotRunningWarningCardPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1941288398);
        int i2 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            StringBuilder sb = new StringBuilder(16);
            ArrayList m11493o = AbstractC2387g.m11493o();
            String m9164n = db0.m9164n(sb, "Flow Bubble Disabled");
            ArrayList arrayList = new ArrayList(m11493o.size());
            int size = m11493o.size();
            for (int i3 = 0; i3 < size; i3 = AbstractC2387g.m11479a(sb, (C2280ei) m11493o.get(i3), arrayList, i3, 1)) {
            }
            C2443hi c2443hi = new C2443hi(m9164n, arrayList);
            StringBuilder sb2 = new StringBuilder(16);
            ArrayList m11493o2 = AbstractC2387g.m11493o();
            String m9164n2 = db0.m9164n(sb2, "The Flow Bubble was turned off.");
            ArrayList arrayList2 = new ArrayList(m11493o2.size());
            int size2 = m11493o2.size();
            for (int i4 = 0; i4 < size2; i4 = AbstractC2387g.m11479a(sb2, (C2280ei) m11493o2.get(i4), arrayList2, i4, 1)) {
            }
            C2443hi c2443hi2 = new C2443hi(m9164n2, arrayList2);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new e34(i2);
                gp0Var.m11851o0(m11815Q);
            }
            m22894NonErrorCardComposableSP1uraA(null, c2443hi, c2443hi2, "Turn Back On", 0L, null, null, null, null, null, 0.0f, null, (Function0) m11815Q, gp0Var, 3072, 384, 4081);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fh3 fh3Var = new fh3(25);
            fh3Var.f18073e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fh3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceNotRunningWarningCardPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        ServiceNotRunningWarningCardPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/OverlayAnimationSuppressor.java =====
package com.wispr.p010ui.view;

import android.view.WindowManager;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.reflect.Field;
import kotlin.Metadata;
import p000.db0;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\n\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0002J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/ui/view/OverlayAnimationSuppressor;", "", "<init>", "()V", "PRIVATE_FLAG_NO_MOVE_ANIMATION", "", "probed", "", "probeSucceeded", "privateFlagsField", "Ljava/lang/reflect/Field;", "apply", "", "params", "Landroid/view/WindowManager$LayoutParams;", "onApplyFailure", "e", "", "resolveField", "onProbeFailure", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OverlayAnimationSuppressor {
    public static final int $stable = 0;
    public static final OverlayAnimationSuppressor INSTANCE = new OverlayAnimationSuppressor();
    private static final int PRIVATE_FLAG_NO_MOVE_ANIMATION = 64;
    private static volatile Field privateFlagsField;
    private static volatile boolean probeSucceeded;
    private static volatile boolean probed;

    private OverlayAnimationSuppressor() {
    }

    private final void onApplyFailure(Throwable e) {
        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("OverlayAnimationSuppressor.apply failed: ", e.getMessage()), (Throwable) null, 4, (Object) null);
    }

    private final void onProbeFailure(Throwable e) {
        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9161k("OverlayAnimationSuppressor: privateFlags unavailable (", e.getClass().getSimpleName(), ": ", e.getMessage(), ") — OEM animation suppression no-ops"), (Throwable) null, 4, (Object) null);
        probeSucceeded = false;
    }

    private final Field resolveField() {
        if (probed) {
            if (probeSucceeded) {
                return privateFlagsField;
            }
            return null;
        }
        synchronized (this) {
            if (probed) {
                return probeSucceeded ? privateFlagsField : null;
            }
            try {
                privateFlagsField = WindowManager.LayoutParams.class.getField("privateFlags");
                probeSucceeded = true;
            } catch (NoSuchFieldException e) {
                INSTANCE.onProbeFailure(e);
            } catch (SecurityException e2) {
                INSTANCE.onProbeFailure(e2);
            }
            probed = true;
            if (probeSucceeded) {
                return privateFlagsField;
            }
            return null;
        }
    }

    public final void apply(WindowManager.LayoutParams params) {
        params.getClass();
        Field resolveField = resolveField();
        if (resolveField == null) {
            return;
        }
        try {
            int i = resolveField.getInt(params);
            if ((i & 64) == 0) {
                resolveField.setInt(params, i | 64);
            }
        } catch (IllegalAccessException e) {
            onApplyFailure(e);
        } catch (IllegalArgumentException e2) {
            onApplyFailure(e2);
        } catch (SecurityException e3) {
            onApplyFailure(e3);
        }
    }
}

// ===== FILE: com/wispr/p010ui/view/PageIndicatorKt.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.pager.AbstractC0142e;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.DpSize;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.AbstractC3839wo;
import p000.av3;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.m95;
import p000.n95;
import p000.np3;
import p000.nx3;
import p000.qa7;
import p000.t05;
import p000.td4;
import p000.tg4;
import p000.vo0;
import p000.wk0;
import p000.x40;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, m14736d2 = {"Landroidx/compose/foundation/pager/e;", "pagerState", "Lav3;", "modifier", "Lwk0;", "activeColor", "inactiveColor", "", "PageIndicator-eaDK9VM", "(Landroidx/compose/foundation/pager/e;Lav3;JJLyo0;II)V", "PageIndicator", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PageIndicatorKt {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0047  */
    /* renamed from: PageIndicator-eaDK9VM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m22895PageIndicatoreaDK9VM(AbstractC0142e abstractC0142e, av3 av3Var, long j, long j2, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        int i4;
        long j3;
        int i5;
        long j4;
        int i6;
        long j5;
        long j6;
        t05 m11860u;
        abstractC0142e.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1483075568);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(abstractC0142e) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var.m11832f(av3Var2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                j3 = j;
                i3 |= gp0Var.m11830e(j3) ? y13.f42929j : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    j4 = j2;
                    i3 |= gp0Var.m11830e(j4) ? 2048 : 1024;
                    if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
                        i6 = 0;
                        gp0Var.m11820Y();
                        j5 = j3;
                        j6 = j4;
                    } else {
                        xu3 xu3Var = xu3.f42743d;
                        if (i7 != 0) {
                            av3Var2 = xu3Var;
                        }
                        j5 = i4 != 0 ? wk0.f41513f : j3;
                        j6 = i5 != 0 ? wk0.m20551c(0.5f, wk0.f41513f) : j4;
                        av3 m643v = AbstractC0119b.m643v(av3Var2, null, 3);
                        n95 m16404a = m95.m16404a(AbstractC3839wo.f41613e, g26.f18683Q, gp0Var, 6);
                        int hashCode = Long.hashCode(gp0Var.f19555T);
                        gj4 m11844l = gp0Var.m11844l();
                        av3 m1010d = AbstractC0308b.m1010d(gp0Var, m643v);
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
                        gp0Var.m11831e0(-1449179147);
                        int mo696m = abstractC0142e.mo696m();
                        int i8 = 0;
                        while (i8 < mo696m) {
                            long j7 = ((tg4) abstractC0142e.f2290d.f30163i).m19465k() == i8 ? j5 : j6;
                            DpSize dpSize = DpSize.INSTANCE;
                            x40.m20766a(AbstractC0119b.m628g(AbstractC0119b.m640s(nx3.m17272q(nx3.m17278w(qa7.m18207Q(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM()), f95.f17898a), j7, np3.f32564O), dpSize.m22715getSmallD9Ej5fM()), dpSize.m22715getSmallD9Ej5fM()), gp0Var, 0);
                            i8++;
                            xu3Var = xu3Var;
                        }
                        i6 = 0;
                        gp0Var.m11854q(false);
                        gp0Var.m11854q(true);
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u == null) {
                        td4 td4Var = new td4(i6);
                        td4Var.f38497A = abstractC0142e;
                        td4Var.f38498B = av3Var2;
                        td4Var.f38500e = j5;
                        td4Var.f38501i = j6;
                        td4Var.f38502v = i;
                        td4Var.f38503w = i2;
                        VarHandle.storeStoreFence();
                        m11860u.f38135d = td4Var;
                        return;
                    }
                    return;
                }
                j4 = j2;
                if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                }
            }
            j3 = j;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            j4 = j2;
            if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
            }
        }
        av3Var2 = av3Var;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        j3 = j;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        j4 = j2;
        if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageIndicator_eaDK9VM$lambda$1(AbstractC0142e abstractC0142e, av3 av3Var, long j, long j2, int i, int i2, yo0 yo0Var, int i3) {
        m22895PageIndicatoreaDK9VM(abstractC0142e, av3Var, j, j2, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/PermissionItemKt.java =====
package com.wispr.p010ui.view;

import android.graphics.BlendModeColorFilter;
import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.a84;
import p000.av3;
import p000.db0;
import p000.dd0;
import p000.e30;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.k84;
import p000.m95;
import p000.n81;
import p000.n95;
import p000.nf4;
import p000.nx3;
import p000.o40;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.t05;
import p000.v27;
import p000.vo0;
import p000.wk0;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zi4;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001ac\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0003\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0012\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0014\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m14736d2 = {"Lav3;", "contentModifier", "", "hasPermission", "", "noPermissionIcon", "Lkotlin/Function0;", "", "noPermissionContent", "", "permissionGrantedText", "permissionGrantedIcon", "Lwk0;", "noPermissionIconTint", "onClickWhenNoPermission", "PermissionItem-3csKH6Y", "(Lav3;ZILkotlin/jvm/functions/Function2;Ljava/lang/String;IJLkotlin/jvm/functions/Function0;Lyo0;II)V", "PermissionItem", "PermissionItemHasPreview", "(Lyo0;I)V", "PermissionItemNoPermPreview", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PermissionItemKt {
    /* JADX WARN: Removed duplicated region for block: B:100:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    @n81
    /* renamed from: PermissionItem-3csKH6Y, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m22896PermissionItem3csKH6Y(av3 av3Var, boolean z, int i, Function2<? super yo0, ? super Integer, Unit> function2, String str, int i2, long j, Function0<Unit> function0, yo0 yo0Var, int i3, int i4) {
        av3 av3Var2;
        int i5;
        int i6;
        long j2;
        int i7;
        String str2;
        Function0<Unit> function02;
        gp0 gp0Var;
        Function2<? super yo0, ? super Integer, Unit> function22;
        int i8;
        t05 m11860u;
        int i9;
        int i10;
        int i11;
        av3 av3Var3;
        long j3;
        av3 av3Var4;
        e30 e30Var;
        int i12;
        boolean z2;
        int i13;
        function2.getClass();
        str.getClass();
        function0.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(777180197);
        int i14 = i4 & 1;
        if (i14 != 0) {
            i5 = i3 | 6;
            av3Var2 = av3Var;
        } else if ((i3 & 6) == 0) {
            av3Var2 = av3Var;
            i5 = (gp0Var2.m11832f(av3Var2) ? 4 : 2) | i3;
        } else {
            av3Var2 = av3Var;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= gp0Var2.m11834g(z) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= gp0Var2.m11828d(i) ? y13.f42929j : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= gp0Var2.m11836h(function2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= gp0Var2.m11832f(str) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                i6 = i2;
                if (gp0Var2.m11828d(i6)) {
                    i13 = 131072;
                    i5 |= i13;
                }
            } else {
                i6 = i2;
            }
            i13 = ETagPayloadStore.CHUNK_CHARS;
            i5 |= i13;
        } else {
            i6 = i2;
        }
        int i15 = i4 & 64;
        if (i15 != 0) {
            i5 |= 1572864;
        } else if ((1572864 & i3) == 0) {
            j2 = j;
            i5 |= gp0Var2.m11830e(j2) ? 1048576 : 524288;
            if ((12582912 & i3) == 0) {
                i5 |= gp0Var2.m11836h(function0) ? 8388608 : 4194304;
            }
            if (gp0Var2.m11817V(i5 & 1, (4793491 & i5) == 4793490)) {
                i7 = i3;
                str2 = str;
                function02 = function0;
                gp0Var = gp0Var2;
                function22 = function2;
                i8 = i4;
                gp0Var.m11820Y();
            } else {
                gp0Var2.m11823a0();
                int i16 = i3 & 1;
                xu3 xu3Var = xu3.f42743d;
                if (i16 == 0 || gp0Var2.m11801C()) {
                    if (i14 != 0) {
                        av3Var2 = xu3Var;
                    }
                    if ((i4 & 32) != 0) {
                        i9 = C1966R.drawable.ic_check_complete;
                        i5 &= -458753;
                    } else {
                        i9 = i6;
                    }
                    if (i15 != 0) {
                        j2 = wk0.f41520m;
                    }
                    i10 = i5;
                    long j4 = j2;
                    i11 = i9;
                    av3Var3 = av3Var2;
                    j3 = j4;
                } else {
                    gp0Var2.m11820Y();
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                    }
                    long j5 = j2;
                    av3Var3 = av3Var2;
                    j3 = j5;
                    i10 = i5;
                    i11 = i6;
                }
                gp0Var2.m11856r();
                av3 m17272q = nx3.m17272q(AbstractC0119b.m644w(xu3Var, null, 3), ColorKt.getPrimary300(), f95.m10457b(22.0f));
                ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var2, 48);
                int hashCode = Long.hashCode(gp0Var2.f19555T);
                gj4 m11844l = gp0Var2.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m17272q);
                vo0.f40536a.getClass();
                Function0 function03 = C0370d.f4407b;
                gp0Var2.m11839i0();
                if (gp0Var2.f19554S) {
                    gp0Var2.m11842k(function03);
                } else {
                    gp0Var2.m11857r0();
                }
                Function2 function23 = C0370d.f4412g;
                ha4.m12129z(gp0Var2, m17638a, function23);
                Function2 function24 = C0370d.f4411f;
                ha4.m12129z(gp0Var2, m11844l, function24);
                Integer valueOf = Integer.valueOf(hashCode);
                Function2 function25 = C0370d.f4415j;
                ha4.m12122s(gp0Var2, valueOf, function25);
                Function1 function1 = C0370d.f4416k;
                ha4.m12126w(gp0Var2, function1);
                av3 av3Var5 = av3Var3;
                Function2 function26 = C0370d.f4409d;
                ha4.m12129z(gp0Var2, m1010d, function26);
                DpSize dpSize = DpSize.INSTANCE;
                long j6 = j3;
                av3 m482d = AbstractC0074e.m482d(AbstractC0119b.m644w(qa7.m18207Q(xu3Var, dpSize.m22715getSmallD9Ej5fM()), null, 3), !z, null, null, function0, 14);
                n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18684R, gp0Var2, 48);
                int hashCode2 = Long.hashCode(gp0Var2.f19555T);
                gj4 m11844l2 = gp0Var2.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var2, m482d);
                gp0Var2.m11839i0();
                if (gp0Var2.f19554S) {
                    gp0Var2.m11842k(function03);
                } else {
                    gp0Var2.m11857r0();
                }
                ha4.m12129z(gp0Var2, m16404a, function23);
                ha4.m12129z(gp0Var2, m11844l2, function24);
                db0.m9173w(hashCode2, gp0Var2, function25, gp0Var2, function1);
                ha4.m12129z(gp0Var2, m1010d2, function26);
                if (z) {
                    gp0Var2.m11831e0(-2098279275);
                    int i17 = i11;
                    o40.m17399e(nf4.m16963r(i11, gp0Var2, (i10 >> 15) & 14), null, qa7.m18207Q(AbstractC0119b.m636o(xu3Var, dpSize.m22718getXxxLargeD9Ej5fM()), dpSize.m22707getExtraSmallD9Ej5fM()), null, null, 0.0f, null, gp0Var2, 56, 120);
                    nf4.m16947b(gp0Var2, AbstractC0119b.m640s(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM()));
                    av3 m639r = AbstractC0119b.m639r(av3Var5, 0.0f, dpSize.m22718getXxxLargeD9Ej5fM(), 0.0f, 13);
                    ql0 m17638a2 = ol0.m17638a(AbstractC3839wo.f41613e, g26.f18686T, gp0Var2, 6);
                    int hashCode3 = Long.hashCode(gp0Var2.f19555T);
                    gj4 m11844l3 = gp0Var2.m11844l();
                    av3 m1010d3 = AbstractC0308b.m1010d(gp0Var2, m639r);
                    gp0Var2.m11839i0();
                    if (gp0Var2.f19554S) {
                        gp0Var2.m11842k(function03);
                    } else {
                        gp0Var2.m11857r0();
                    }
                    ha4.m12129z(gp0Var2, m17638a2, function23);
                    ha4.m12129z(gp0Var2, m11844l3, function24);
                    db0.m9173w(hashCode3, gp0Var2, function25, gp0Var2, function1);
                    ha4.m12129z(gp0Var2, m1010d3, function26);
                    av3Var4 = av3Var5;
                    z2 = true;
                    h76.m12055d(str, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getDefaultTextStyle(), gp0Var2, (i10 >> 12) & 14, 0, 131070);
                    str2 = str;
                    gp0Var = gp0Var2;
                    gp0Var.m11854q(true);
                    gp0Var.m11854q(false);
                    function22 = function2;
                    function02 = function0;
                    i12 = i17;
                } else {
                    str2 = str;
                    av3Var4 = av3Var5;
                    function02 = function0;
                    gp0Var = gp0Var2;
                    int i18 = i11;
                    int i19 = i10;
                    gp0Var.m11831e0(-2097605862);
                    if (wk0.m20552d(j6, wk0.f41520m)) {
                        e30Var = null;
                    } else {
                        BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(dd0.m9314i0(j6), v27.m19943X(5));
                        e30Var = new e30();
                        e30Var.f43479a = blendModeColorFilter;
                        e30Var.f16547b = j6;
                        e30Var.f16548c = 5;
                        VarHandle.storeStoreFence();
                    }
                    j6 = j6;
                    i12 = i18;
                    o40.m17399e(nf4.m16963r(i, gp0Var, (i19 >> 6) & 14), null, qa7.m18207Q(AbstractC0119b.m636o(xu3Var, dpSize.m22718getXxxLargeD9Ej5fM()), dpSize.m22707getExtraSmallD9Ej5fM()), null, null, 0.0f, e30Var, gp0Var, 56, 56);
                    nf4.m16947b(gp0Var, AbstractC0119b.m640s(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM()));
                    function22 = function2;
                    AbstractC2387g.m11498t((i19 >> 9) & 14, function22, gp0Var, false);
                    z2 = true;
                }
                gp0Var.m11854q(z2);
                gp0Var.m11854q(z2);
                i6 = i12;
                i7 = i3;
                i8 = i4;
                j2 = j6;
                av3Var2 = av3Var4;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                zi4 zi4Var = new zi4();
                zi4Var.f44479d = av3Var2;
                zi4Var.f44480e = z;
                zi4Var.f44481i = i;
                zi4Var.f44482v = function22;
                zi4Var.f44483w = str2;
                zi4Var.f44474A = i6;
                zi4Var.f44475B = j2;
                zi4Var.f44476L = function02;
                zi4Var.f44477M = i7;
                zi4Var.f44478N = i8;
                VarHandle.storeStoreFence();
                m11860u.f38135d = zi4Var;
                return;
            }
            return;
        }
        j2 = j;
        if ((12582912 & i3) == 0) {
        }
        if (gp0Var2.m11817V(i5 & 1, (4793491 & i5) == 4793490)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    private static final void PermissionItemHasPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1251314279);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            int i2 = C1966R.drawable.ic_no_mic;
            Function2<yo0, Integer, Unit> lambda$236973611$ui = ComposableSingletons$PermissionItemKt.INSTANCE.getLambda$236973611$ui();
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new a84(18);
                gp0Var.m11851o0(m11815Q);
            }
            m22896PermissionItem3csKH6Y(null, true, i2, lambda$236973611$ui, "Mic permission granted.", 0, 0L, (Function0) m11815Q, gp0Var, 12610608, 97);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(24);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PermissionItemHasPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        PermissionItemHasPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PermissionItemNoPermPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1623444016);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            int i2 = C1966R.drawable.ic_no_mic;
            Function2<yo0, Integer, Unit> m22890getLambda$2034388898$ui = ComposableSingletons$PermissionItemKt.INSTANCE.m22890getLambda$2034388898$ui();
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new a84(17);
                gp0Var.m11851o0(m11815Q);
            }
            m22896PermissionItem3csKH6Y(null, false, i2, m22890getLambda$2034388898$ui, "Mic permission granted.", 0, 0L, (Function0) m11815Q, gp0Var, 12610608, 97);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(23);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PermissionItemNoPermPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        PermissionItemNoPermPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PermissionItem_3csKH6Y$lambda$1(av3 av3Var, boolean z, int i, Function2 function2, String str, int i2, long j, Function0 function0, int i3, int i4, yo0 yo0Var, int i5) {
        m22896PermissionItem3csKH6Y(av3Var, z, i, function2, str, i2, j, function0, yo0Var, ec4.m9957S(i3 | 1), i4);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/PersonalizationCard.java =====
package com.wispr.p010ui.view;

import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.C2443hi;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\fB/\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b\u0082\u0001\u0001\r¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/ui/view/PersonalizationCard;", "Lcom/wispr/ui/view/ActionCard;", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lkotlin/Function0;", "", "onButtonClick", "<init>", "(Lhi;Lhi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "StylePersonalizationCard", "Lcom/wispr/ui/view/PersonalizationCard$StylePersonalizationCard;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public abstract class PersonalizationCard extends ActionCard {
    public static final int $stable = 8;

    @Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/ui/view/PersonalizationCard$StylePersonalizationCard;", "Lcom/wispr/ui/view/PersonalizationCard;", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lkotlin/Function0;", "", "onButtonClick", "onDismiss", "dismissContentDescription", "<init>", "(Lhi;Lhi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "Lkotlin/jvm/functions/Function0;", "getOnDismiss", "()Lkotlin/jvm/functions/Function0;", "Ljava/lang/String;", "getDismissContentDescription", "()Ljava/lang/String;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class StylePersonalizationCard extends PersonalizationCard {
        public static final int $stable = 0;
        private final String dismissContentDescription;
        private final Function0<Unit> onDismiss;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StylePersonalizationCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0<Unit> function0, Function0<Unit> function02, String str2) {
            super(c2443hi, c2443hi2, str, function0, null);
            c2443hi.getClass();
            c2443hi2.getClass();
            str.getClass();
            function0.getClass();
            function02.getClass();
            str2.getClass();
            this.onDismiss = function02;
            this.dismissContentDescription = str2;
        }

        public final String getDismissContentDescription() {
            return this.dismissContentDescription;
        }

        public final Function0<Unit> getOnDismiss() {
            return this.onDismiss;
        }
    }

    private PersonalizationCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0<Unit> function0) {
        super(c2443hi, c2443hi2, str, function0, null, null, null, null, null, 0.0f, 1008, null);
    }

    public /* synthetic */ PersonalizationCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2443hi, c2443hi2, str, function0);
    }
}

// ===== FILE: com/wispr/p010ui/view/PromoCardKt.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C2431h6;
import p000.C3581q4;
import p000.a36;
import p000.av3;
import p000.b50;
import p000.db0;
import p000.e95;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.ll4;
import p000.md0;
import p000.nd0;
import p000.nf4;
import p000.np4;
import p000.nx3;
import p000.ol0;
import p000.q93;
import p000.qa7;
import p000.qj2;
import p000.ql0;
import p000.qn3;
import p000.ra7;
import p000.rl0;
import p000.t05;
import p000.vo0;
import p000.wk0;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a?\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\r\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, m14736d2 = {"", CustomerIOPushNotificationHandler.TITLE_KEY, CustomerIOPushNotificationHandler.BODY_KEY, "dismissContentDescription", "Lkotlin/Function0;", "", "onDismiss", "Lav3;", "modifier", "PromoCard", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lav3;Lyo0;II)V", "PromoCardShortPreview", "(Lyo0;I)V", "PromoCardWrappingPreview", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PromoCardKt {
    public static final void PromoCard(String str, String str2, String str3, Function0<Unit> function0, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        str.getClass();
        str2.getClass();
        str3.getClass();
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(541439567);
        int i4 = 4;
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11832f(str3) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var.m11836h(function0) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            i3 |= gp0Var.m11832f(av3Var) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
            if (i5 != 0) {
                av3Var = xu3.f42743d;
            }
            av3 m626e = AbstractC0119b.m626e(av3Var, 1.0f);
            e95 defaultMediumRoundedCornerShape = ThemeKt.getDefaultMediumRoundedCornerShape();
            md0 m21737k = zx6.m21737k(wk0.f41513f, gp0Var, 24582);
            nd0 m21738l = zx6.m21738l(0.0f, 62);
            q93 q93Var = new q93(i4);
            q93Var.f35326e = function0;
            q93Var.f35327i = str;
            q93Var.f35328v = str2;
            q93Var.f35329w = str3;
            VarHandle.storeStoreFence();
            nx3.m17253e(m626e, defaultMediumRoundedCornerShape, m21737k, m21738l, i13.m12497E(-1640815843, q93Var, gp0Var), gp0Var, 196608);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2431h6 c2431h6 = new C2431h6(5);
            c2431h6.f20193B = str;
            c2431h6.f20194L = str2;
            c2431h6.f20197i = str3;
            c2431h6.f20196e = function0;
            c2431h6.f20198v = av3Var;
            c2431h6.f20199w = i;
            c2431h6.f20192A = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2431h6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PromoCard$lambda$0(Function0 function0, String str, String str2, String str3, rl0 rl0Var, yo0 yo0Var, int i) {
        rl0Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            xu3 xu3Var = xu3.f42743d;
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3Var);
            vo0.f40536a.getClass();
            Function0 function02 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function02);
            } else {
                gp0Var.m11857r0();
            }
            Function2 function2 = C0370d.f4412g;
            ha4.m12129z(gp0Var, m20769d, function2);
            Function2 function22 = C0370d.f4411f;
            ha4.m12129z(gp0Var, m11844l, function22);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var, valueOf, function23);
            Function1 function1 = C0370d.f4416k;
            ha4.m12126w(gp0Var, function1);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var, m1010d, function24);
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18211U = qa7.m18211U(m626e, 0.0f, dpSize.m22715getSmallD9Ej5fM(), 0.0f, 0.0f, 13);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var, 48);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m18211U);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function02);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, function2);
            ha4.m12129z(gp0Var, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function1);
            ha4.m12129z(gp0Var, m1010d2, function24);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22716getXxLargeD9Ej5fM()));
            h76.m12055d(str, qa7.m18209S(AbstractC0119b.m626e(xu3Var, 1.0f), DimenKt.getEducationCardSubtitleHorizontalPadding(), 0.0f, 2), 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getEducationCardTitleStyle(), gp0Var, 0, 0, 130044);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM()));
            h76.m12055d(str2, qa7.m18209S(AbstractC0119b.m626e(xu3Var, 1.0f), DimenKt.getEducationCardSubtitleHorizontalPadding(), 0.0f, 2), 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getEducationCardSubtitleStyle(), gp0Var, 0, 0, 130044);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22706getExtraLargeD9Ej5fM()));
            gp0Var.m11854q(true);
            av3 m636o = AbstractC0119b.m636o(qa7.m18211U(b50.f7459a.mo85a(xu3Var, g26.f18673A), 0.0f, dpSize.m22715getSmallD9Ej5fM(), dpSize.m22715getSmallD9Ej5fM(), 0.0f, 9), dpSize.m22706getExtraLargeD9Ej5fM());
            C3581q4 c3581q4 = new C3581q4(7);
            c3581q4.f35182e = str3;
            VarHandle.storeStoreFence();
            ra7.m18587c(function0, m636o, false, null, null, i13.m12497E(268223481, c3581q4, gp0Var), gp0Var, 1572864, 60);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PromoCard$lambda$0$0$1(String str, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            float m22706getExtraLargeD9Ej5fM = DpSize.INSTANCE.m22706getExtraLargeD9Ej5fM();
            xu3 xu3Var = xu3.f42743d;
            av3 m17272q = nx3.m17272q(AbstractC0119b.m636o(xu3Var, m22706getExtraLargeD9Ej5fM), ColorKt.getEducationDismissBackground(), f95.f17898a);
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
            qj2.m18301b(nf4.m16963r(C1966R.drawable.ic_close, gp0Var, 0), str, AbstractC0119b.m636o(xu3Var, DimenKt.getTranscriptLogCardIconSizeMedium()), wk0.f41513f, gp0Var, 3080, 0);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PromoCard$lambda$1(String str, String str2, String str3, Function0 function0, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        PromoCard(str, str2, str3, function0, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void PromoCardShortPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(88312947);
        int i2 = 7;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new np4(i2);
                gp0Var.m11851o0(m11815Q);
            }
            PromoCard("Card title", "A short supporting line.", "Dismiss", (Function0) m11815Q, null, gp0Var, 3510, 16);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(i2);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PromoCardShortPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        PromoCardShortPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PromoCardWrappingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-877552335);
        int i2 = 6;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new np4(i2);
                gp0Var.m11851o0(m11815Q);
            }
            PromoCard("Card title that wraps onto two lines", "A longer supporting line that wraps onto multiple lines within the card body.", "Dismiss", (Function0) m11815Q, null, gp0Var, 3510, 16);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(i2);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PromoCardWrappingPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        PromoCardWrappingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/PulsatingCircularPointerKt.java =====
package com.wispr.p010ui.view;

import androidx.compose.animation.core.C0056c;
import com.wispr.design.AnimKt;
import com.wispr.design.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import p000.C2243dh;
import p000.av3;
import p000.ec4;
import p000.en2;
import p000.gp0;
import p000.hx4;
import p000.i13;
import p000.lg1;
import p000.ll4;
import p000.t05;
import p000.vy4;
import p000.xu3;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a!\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\u000f²\u0006\f\u0010\u000b\u001a\u00020\n8\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\n8\nX\u008a\u0084\u0002²\u0006\f\u0010\r\u001a\u00020\n8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000e\u001a\u00020\n8\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "Lbf1;", "radius", "", "PulsatingCircularPointer-rAjV9yQ", "(Lav3;FLyo0;II)V", "PulsatingCircularPointer", "PulsatingCircularPointerPreview", "(Lyo0;I)V", "", "animatedRadius", "animatedAlpha", "outerRadius", "outerAlpha", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PulsatingCircularPointerKt {
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c1, code lost:
    
        if (r5 == p000.xo0.f42596a) goto L33;
     */
    /* renamed from: PulsatingCircularPointer-rAjV9yQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m22897PulsatingCircularPointerrAjV9yQ(av3 av3Var, float f, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        av3 av3Var3;
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-355654472);
        int i4 = i2 & 1;
        if (i4 != 0) {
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
            i3 |= gp0Var.m11826c(f) ? 32 : 16;
        }
        int i5 = i3;
        int i6 = 0;
        if (gp0Var.m11817V(i5 & 1, (i5 & 19) != 18)) {
            av3Var3 = i4 != 0 ? xu3.f42743d : av3Var2;
            C0056c m20326x = vy4.m20326x(gp0Var);
            en2 m20308f = vy4.m20308f(m20326x, 16.0f, f * 1.15f, AnimKt.slowInfinitePulsating$default(null, 1, null), gp0Var, 28728);
            en2 m20308f2 = vy4.m20308f(m20326x, 1.0f, 0.85f, AnimKt.slowInfinitePulsating$default(null, 1, null), gp0Var, 29112);
            en2 m20308f3 = vy4.m20308f(m20326x, 16.0f, 2.0f * f, AnimKt.slowInfinitePulsating$default(null, 1, null), gp0Var, 28728);
            en2 m20308f4 = vy4.m20308f(m20326x, 0.95f, 0.1f, AnimKt.slowInfinitePulsating$default(null, 1, null), gp0Var, 29112);
            boolean m11832f = gp0Var.m11832f(m20308f4) | gp0Var.m11832f(m20308f3) | gp0Var.m11832f(m20308f) | gp0Var.m11832f(m20308f2);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C2243dh c2243dh = new C2243dh(9);
            c2243dh.f16050e = m20308f4;
            c2243dh.f16051i = m20308f3;
            c2243dh.f16052v = m20308f;
            c2243dh.f16053w = m20308f2;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2243dh);
            obj = c2243dh;
            i13.m12508b(av3Var3, (Function1) obj, gp0Var, i5 & 14);
        } else {
            gp0Var.m11820Y();
            av3Var3 = av3Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hx4 hx4Var = new hx4(i6);
            hx4Var.f20976w = av3Var3;
            hx4Var.f20973e = f;
            hx4Var.f20974i = i;
            hx4Var.f20975v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hx4Var;
        }
    }

    private static final void PulsatingCircularPointerPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1716172767);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            m22897PulsatingCircularPointerrAjV9yQ(null, 96.0f, gp0Var, 48, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(8);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PulsatingCircularPointerPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PulsatingCircularPointerPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final float PulsatingCircularPointer_rAjV9yQ$lambda$0(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    private static final float PulsatingCircularPointer_rAjV9yQ$lambda$1(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    private static final float PulsatingCircularPointer_rAjV9yQ$lambda$2(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    private static final float PulsatingCircularPointer_rAjV9yQ$lambda$3(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PulsatingCircularPointer_rAjV9yQ$lambda$4$0(zt5 zt5Var, zt5 zt5Var2, zt5 zt5Var3, zt5 zt5Var4, lg1 lg1Var) {
        lg1Var.getClass();
        lg1.m16094x(lg1Var, ColorKt.getVividPurple(), PulsatingCircularPointer_rAjV9yQ$lambda$2(zt5Var2), 0L, PulsatingCircularPointer_rAjV9yQ$lambda$3(zt5Var), null, 116);
        lg1.m16094x(lg1Var, ColorKt.getVividPurple(), PulsatingCircularPointer_rAjV9yQ$lambda$0(zt5Var3), 0L, PulsatingCircularPointer_rAjV9yQ$lambda$1(zt5Var4), null, 116);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PulsatingCircularPointer_rAjV9yQ$lambda$5(av3 av3Var, float f, int i, int i2, yo0 yo0Var, int i3) {
        m22897PulsatingCircularPointerrAjV9yQ(av3Var, f, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/PurpleTextButtonKt.java =====
package com.wispr.p010ui.view;

import androidx.compose.material3.AbstractC0242b;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.design.ColorKt;
import com.wispr.design.TypeKt;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.av3;
import p000.b22;
import p000.c86;
import p000.ec4;
import p000.ef3;
import p000.gp0;
import p000.h76;
import p000.i13;
import p000.ll4;
import p000.mx4;
import p000.np4;
import p000.o95;
import p000.t05;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m14736d2 = {"", AudioSharingTelemetry.Content.TEXT, "Lkotlin/Function0;", "", "onClick", "Lav3;", "modifier", "PurpleTextButton", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lav3;Lyo0;II)V", "PurpleTextButtonPreview", "(Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PurpleTextButtonKt {
    public static final void PurpleTextButton(String str, Function0<Unit> function0, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        str.getClass();
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-448031427);
        int i4 = 4;
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= gp0Var.m11832f(av3Var) ? y13.f42929j : 128;
        }
        int i6 = 0;
        if (gp0Var.m11817V(i3 & 1, (i3 & 147) != 146)) {
            av3 av3Var3 = i5 != 0 ? xu3.f42743d : av3Var;
            ef3 ef3Var = new ef3(i4);
            ef3Var.f16953e = str;
            VarHandle.storeStoreFence();
            int i7 = i3 >> 3;
            av3Var2 = av3Var3;
            AbstractC0242b.m855i(function0, av3Var2, false, null, null, null, i13.m12497E(-1980108000, ef3Var, gp0Var), gp0Var, (i7 & 14) | WordLimitSheetLaunch.FLAGS | (i7 & 112), 508);
        } else {
            gp0Var.m11820Y();
            av3Var2 = av3Var;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            mx4 mx4Var = new mx4(i6);
            mx4Var.f31716i = str;
            mx4Var.f31717v = function0;
            mx4Var.f31715e = av3Var2;
            mx4Var.f31718w = i;
            mx4Var.f31713A = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = mx4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurpleTextButton$lambda$0(String str, o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d(str, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getWVividPurple(), 0L, b22.f7394N, null, 0L, 0L, null, 16777210), gp0Var, 0, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurpleTextButton$lambda$1(String str, Function0 function0, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        PurpleTextButton(str, function0, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void PurpleTextButtonPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(423250143);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new np4(8);
                gp0Var.m11851o0(m11815Q);
            }
            PurpleTextButton("Very Purple Text Button", (Function0) m11815Q, null, gp0Var, 54, 4);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(9);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PurpleTextButtonPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        PurpleTextButtonPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/RoundedBorderSquareKt.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.AbstractC0302h;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.extension.ComposableExtensionKt;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC2387g;
import p000.C3460n5;
import p000.av3;
import p000.d95;
import p000.db0;
import p000.e95;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.ku0;
import p000.ll4;
import p000.nf4;
import p000.nx3;
import p000.o40;
import p000.qn3;
import p000.t05;
import p000.t40;
import p000.uy3;
import p000.v10;
import p000.vo0;
import p000.wk0;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u001a=\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, m14736d2 = {"Lav3;", "modifier", "", "imgResId", "", "showImageInitially", "Lkotlin/Function0;", "", "imgPlaceholderComposable", "RoundedBorderSquare", "(Lav3;IZLkotlin/jvm/functions/Function2;Lyo0;II)V", "content", "RoundedBorderTextSquare", "(Lav3;Lkotlin/jvm/functions/Function2;Lyo0;II)V", "RoundedBorderSquarePreview", "(Lyo0;I)V", "RoundedBorderSquarePreview2", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class RoundedBorderSquareKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0060  */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void RoundedBorderSquare(av3 av3Var, int i, boolean z, Function2<? super yo0, ? super Integer, Unit> function2, yo0 yo0Var, int i2, int i3) {
        av3 av3Var2;
        int i4;
        boolean z2;
        int i5;
        Function2<? super yo0, ? super Integer, Unit> function22;
        ?? r3;
        av3 av3Var3;
        t05 m11860u;
        Function2<? super yo0, ? super Integer, Unit> function23;
        boolean z3;
        boolean z4;
        boolean z5;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1374944242);
        int i6 = i3 & 1;
        if (i6 != 0) {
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
            i4 |= gp0Var.m11828d(i) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            z2 = z;
            i4 |= gp0Var.m11834g(z2) ? y13.f42929j : 128;
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                function22 = function2;
                i4 |= gp0Var.m11836h(function22) ? 2048 : 1024;
                if (gp0Var.m11817V(i4 & 1, (i4 & 1171) != 1170)) {
                    xu3 xu3Var = xu3.f42743d;
                    av3 av3Var4 = i6 != 0 ? xu3Var : av3Var2;
                    boolean z6 = i7 != 0 ? true : z2;
                    if (i5 != 0) {
                        function22 = null;
                    }
                    float onboardingVideoSize = ComposableExtensionKt.onboardingVideoSize(gp0Var, 0);
                    Object m11815Q = gp0Var.m11815Q();
                    if (m11815Q == xo0.f42596a) {
                        m11815Q = AbstractC0302h.m985g(Boolean.valueOf(z6 || function22 == null));
                        gp0Var.m11851o0(m11815Q);
                    }
                    uy3 uy3Var = (uy3) m11815Q;
                    e95 defaultLargeRoundedCornerShape = ThemeKt.getDefaultLargeRoundedCornerShape();
                    av3 m636o = AbstractC0119b.m636o(av3Var4, onboardingVideoSize);
                    v10 v10Var = g26.f18716v;
                    qn3 m20769d = x40.m20769d(v10Var, false);
                    int hashCode = Long.hashCode(gp0Var.f19555T);
                    gj4 m11844l = gp0Var.m11844l();
                    av3 m1010d = AbstractC0308b.m1010d(gp0Var, m636o);
                    vo0.f40536a.getClass();
                    Function0 function0 = C0370d.f4407b;
                    gp0Var.m11839i0();
                    int i8 = i4;
                    if (gp0Var.f19554S) {
                        gp0Var.m11842k(function0);
                    } else {
                        gp0Var.m11857r0();
                    }
                    Function2 function24 = C0370d.f4412g;
                    ha4.m12129z(gp0Var, m20769d, function24);
                    Function2 function25 = C0370d.f4411f;
                    ha4.m12129z(gp0Var, m11844l, function25);
                    Integer valueOf = Integer.valueOf(hashCode);
                    Function2 function26 = C0370d.f4415j;
                    ha4.m12122s(gp0Var, valueOf, function26);
                    Function1 function1 = C0370d.f4416k;
                    ha4.m12126w(gp0Var, function1);
                    Function2<? super yo0, ? super Integer, Unit> function27 = function22;
                    Function2 function28 = C0370d.f4409d;
                    ha4.m12129z(gp0Var, m1010d, function28);
                    if (((Boolean) uy3Var.getValue()).booleanValue()) {
                        gp0Var.m11831e0(1519954985);
                        av3 av3Var5 = av3Var4;
                        av3 m17272q = nx3.m17272q(nx3.m17278w(AbstractC0119b.m636o(av3Var4, onboardingVideoSize), defaultLargeRoundedCornerShape), wk0.f41519l, ThemeKt.getDefaultLargeRoundedCornerShape());
                        qn3 m20769d2 = x40.m20769d(v10Var, false);
                        int hashCode2 = Long.hashCode(gp0Var.f19555T);
                        gj4 m11844l2 = gp0Var.m11844l();
                        av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m17272q);
                        gp0Var.m11839i0();
                        if (gp0Var.f19554S) {
                            gp0Var.m11842k(function0);
                        } else {
                            gp0Var.m11857r0();
                        }
                        ha4.m12129z(gp0Var, m20769d2, function24);
                        ha4.m12129z(gp0Var, m11844l2, function25);
                        db0.m9173w(hashCode2, gp0Var, function26, gp0Var, function1);
                        ha4.m12129z(gp0Var, m1010d2, function28);
                        av3 m17278w = nx3.m17278w(AbstractC0119b.m636o(xu3Var, onboardingVideoSize), defaultLargeRoundedCornerShape);
                        ku0.f29498a.getClass();
                        function23 = function27;
                        o40.m17399e(nf4.m16963r(i, gp0Var, (i8 >> 3) & 14), "Image", m17278w, null, g26.f18705k0, 0.0f, null, gp0Var, 24632, LanguageOuterClass.Language.LANGUAGE_GERMAN_SWISS_VALUE);
                        gp0Var.m11854q(true);
                        z5 = false;
                        gp0Var.m11854q(false);
                        z4 = true;
                        av3Var3 = av3Var5;
                    } else {
                        function23 = function27;
                        gp0Var.m11831e0(1520619470);
                        av3Var3 = av3Var4;
                        av3 m636o2 = AbstractC0119b.m636o(nx3.m17272q(nx3.m17278w(av3Var3, defaultLargeRoundedCornerShape), ColorKt.getM3Gray(), ThemeKt.getDefaultLargeRoundedCornerShape()), onboardingVideoSize);
                        qn3 m20769d3 = x40.m20769d(v10Var, false);
                        int hashCode3 = Long.hashCode(gp0Var.f19555T);
                        gj4 m11844l3 = gp0Var.m11844l();
                        av3 m1010d3 = AbstractC0308b.m1010d(gp0Var, m636o2);
                        gp0Var.m11839i0();
                        if (gp0Var.f19554S) {
                            gp0Var.m11842k(function0);
                        } else {
                            gp0Var.m11857r0();
                        }
                        ha4.m12129z(gp0Var, m20769d3, function24);
                        ha4.m12129z(gp0Var, m11844l3, function25);
                        db0.m9173w(hashCode3, gp0Var, function26, gp0Var, function1);
                        ha4.m12129z(gp0Var, m1010d3, function28);
                        if (function23 == null) {
                            gp0Var.m11831e0(-9278697);
                            z3 = false;
                            gp0Var.m11854q(false);
                        } else {
                            z3 = false;
                            gp0Var.m11831e0(-1247225302);
                            AbstractC2387g.m11498t((i8 >> 9) & 14, function23, gp0Var, false);
                        }
                        z4 = true;
                        gp0Var.m11854q(true);
                        gp0Var.m11854q(z3);
                        z5 = z3;
                    }
                    gp0Var.m11854q(z4);
                    function22 = function23;
                    z2 = z6;
                    r3 = z5;
                } else {
                    r3 = 0;
                    gp0Var.m11820Y();
                    av3Var3 = av3Var2;
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    d95 d95Var = new d95(r3);
                    d95Var.f15791e = av3Var3;
                    d95Var.f15792i = i;
                    d95Var.f15793v = z2;
                    d95Var.f15794w = function22;
                    d95Var.f15788A = i2;
                    d95Var.f15789B = i3;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = d95Var;
                    return;
                }
                return;
            }
            function22 = function2;
            if (gp0Var.m11817V(i4 & 1, (i4 & 1171) != 1170)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        z2 = z;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        function22 = function2;
        if (gp0Var.m11817V(i4 & 1, (i4 & 1171) != 1170)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoundedBorderSquare$lambda$2(av3 av3Var, int i, boolean z, Function2 function2, int i2, int i3, yo0 yo0Var, int i4) {
        RoundedBorderSquare(av3Var, i, z, function2, yo0Var, ec4.m9957S(i2 | 1), i3);
        return Unit.f27308a;
    }

    private static final void RoundedBorderSquarePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1253761951);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            RoundedBorderSquare(null, C1966R.drawable.bg_placeholder_onboarding, true, ComposableSingletons$RoundedBorderSquareKt.INSTANCE.m22891getLambda$670635337$ui(), gp0Var, 3456, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(21);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoundedBorderSquarePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        RoundedBorderSquarePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void RoundedBorderSquarePreview2(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(857358609);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            RoundedBorderSquare(null, C1966R.drawable.bg_placeholder_onboarding, false, ComposableSingletons$RoundedBorderSquareKt.INSTANCE.getLambda$1330584825$ui(), gp0Var, 3456, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(22);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoundedBorderSquarePreview2$lambda$0(int i, yo0 yo0Var, int i2) {
        RoundedBorderSquarePreview2(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void RoundedBorderTextSquare(av3 av3Var, Function2<? super yo0, ? super Integer, Unit> function2, yo0 yo0Var, int i, int i2) {
        int i3;
        function2.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1595286494);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(av3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11836h(function2) ? 32 : 16;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                av3Var = xu3.f42743d;
            }
            av3 m636o = AbstractC0119b.m636o(t40.m19341j(nx3.m17272q(nx3.m17278w(av3Var, ThemeKt.getDefaultLargeRoundedCornerShape()), ColorKt.getPrimary300(), ThemeKt.getDefaultLargeRoundedCornerShape()), DpSize.INSTANCE.m22717getXxSmallD9Ej5fM(), wk0.f41509b, ThemeKt.getDefaultLargeRoundedCornerShape()), ComposableExtensionKt.onboardingVideoSize(gp0Var, 0));
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m636o);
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
            AbstractC2387g.m11498t((i3 >> 3) & 14, function2, gp0Var, true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3460n5 c3460n5 = new C3460n5(10);
            c3460n5.f31914w = av3Var;
            c3460n5.f31911e = function2;
            c3460n5.f31912i = i;
            c3460n5.f31913v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3460n5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoundedBorderTextSquare$lambda$1(av3 av3Var, Function2 function2, int i, int i2, yo0 yo0Var, int i3) {
        RoundedBorderTextSquare(av3Var, function2, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/SegmentedProgressIndicatorKt.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.layout.AbstractC0119b;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.jvm.functions.Function1;
import p000.av3;
import p000.dd0;
import p000.ec4;
import p000.gp0;
import p000.i13;
import p000.lg1;
import p000.ll4;
import p000.of5;
import p000.pf5;
import p000.qf5;
import p000.t05;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\u001aO\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0011\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0011\u0010\u0010\u001a\u000f\u0010\u0012\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0012\u0010\u0010\u001a\u000f\u0010\u0013\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0013\u0010\u0010\u001a\u000f\u0010\u0014\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0014\u0010\u0010\u001a\u000f\u0010\u0015\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0015\u0010\u0010\u001a\u000f\u0010\u0016\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0016\u0010\u0010¨\u0006\u0017"}, m14736d2 = {"Lav3;", "modifier", "", "progress", "", "", "segmentGroups", "Lwk0;", "segmentColor", "trackColor", "gapWidth", "", "SegmentedProgressIndicator-jB83MbM", "(Lav3;FLjava/util/List;JJFLyo0;II)V", "SegmentedProgressIndicator", "SegmentedProgressIndicatorGroupedPreview", "(Lyo0;I)V", "SegmentedProgressIndicatorGroupedPreview2", "SegmentedProgressIndicatorPreview1", "SegmentedProgressIndicatorPreview2", "SegmentedProgressIndicatorPreview3", "SegmentedProgressIndicatorPreview4", "SegmentedProgressIndicatorPreview5", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SegmentedProgressIndicatorKt {
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0185, code lost:
    
        if (r9 == p000.xo0.f42596a) goto L126;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014c  */
    /* renamed from: SegmentedProgressIndicator-jB83MbM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m22898SegmentedProgressIndicatorjB83MbM(av3 av3Var, float f, List<Integer> list, long j, long j2, float f2, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        long j3;
        long j4;
        List<Integer> list2;
        long j5;
        long j6;
        float f3;
        boolean z;
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1232141592);
        int i4 = i2 & 1;
        if (i4 != 0) {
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
            i3 |= gp0Var.m11826c(f) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? gp0Var.m11832f(list) : gp0Var.m11836h(list) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            j3 = j;
            i3 |= ((i2 & 8) == 0 && gp0Var.m11830e(j3)) ? 2048 : 1024;
        } else {
            j3 = j;
        }
        int i6 = i2 & 16;
        if (i6 != 0) {
            i3 |= 24576;
            j4 = j2;
        } else {
            j4 = j2;
            if ((i & 24576) == 0) {
                i3 |= gp0Var.m11830e(j4) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            }
        }
        int i7 = i2 & 32;
        if (i7 != 0) {
            i3 |= 196608;
        } else if ((i & 196608) == 0) {
            i3 |= gp0Var.m11826c(f2) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 74899) != 74898)) {
            gp0Var.m11823a0();
            if ((i & 1) == 0 || gp0Var.m11801C()) {
                if (i4 != 0) {
                    av3Var2 = xu3.f42743d;
                }
                list2 = i5 != 0 ? C3246b.m14801j(1, 1, 1, 1, 1) : list;
                if ((i2 & 8) != 0) {
                    j6 = ColorKt.getPrimary800();
                    i3 &= -7169;
                } else {
                    j6 = j3;
                }
                j5 = i6 != 0 ? dd0.m9307f(4292861408L) : j4;
                if (i7 != 0) {
                    f3 = 16.0f;
                    gp0Var.m11856r();
                    av3 m628g = AbstractC0119b.m628g(AbstractC0119b.m626e(av3Var2, 1.0f), DpSize.INSTANCE.m22707getExtraSmallD9Ej5fM());
                    z = ((458752 & i3) != 131072) | ((i3 & 896) != 256 || ((i3 & 512) != 0 && gp0Var.m11836h(list2))) | ((i3 & 112) != 32) | ((57344 & i3) != 16384) | ((((i3 & 7168) ^ 3072) <= 2048 && gp0Var.m11830e(j6)) || (i3 & 3072) == 2048);
                    Object m11815Q = gp0Var.m11815Q();
                    if (!z) {
                        obj = m11815Q;
                    }
                    pf5 pf5Var = new pf5();
                    pf5Var.f34583d = list2;
                    pf5Var.f34584e = f3;
                    pf5Var.f34585i = f;
                    pf5Var.f34586v = j5;
                    pf5Var.f34587w = j6;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(pf5Var);
                    obj = pf5Var;
                    i13.m12508b(m628g, (Function1) obj, gp0Var, 0);
                }
            } else {
                gp0Var.m11820Y();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
                list2 = list;
                j5 = j4;
                j6 = j3;
            }
            f3 = f2;
            gp0Var.m11856r();
            av3 m628g2 = AbstractC0119b.m628g(AbstractC0119b.m626e(av3Var2, 1.0f), DpSize.INSTANCE.m22707getExtraSmallD9Ej5fM());
            if ((i3 & 896) != 256) {
            }
            z = ((458752 & i3) != 131072) | ((i3 & 896) != 256 || ((i3 & 512) != 0 && gp0Var.m11836h(list2))) | ((i3 & 112) != 32) | ((57344 & i3) != 16384) | ((((i3 & 7168) ^ 3072) <= 2048 && gp0Var.m11830e(j6)) || (i3 & 3072) == 2048);
            Object m11815Q2 = gp0Var.m11815Q();
            if (!z) {
            }
            pf5 pf5Var2 = new pf5();
            pf5Var2.f34583d = list2;
            pf5Var2.f34584e = f3;
            pf5Var2.f34585i = f;
            pf5Var2.f34586v = j5;
            pf5Var2.f34587w = j6;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(pf5Var2);
            obj = pf5Var2;
            i13.m12508b(m628g2, (Function1) obj, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
            list2 = list;
            j5 = j4;
            j6 = j3;
            f3 = f2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            qf5 qf5Var = new qf5();
            qf5Var.f35496d = av3Var2;
            qf5Var.f35497e = f;
            qf5Var.f35498i = list2;
            qf5Var.f35499v = j6;
            qf5Var.f35500w = j5;
            qf5Var.f35493A = f3;
            qf5Var.f35494B = i;
            qf5Var.f35495L = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = qf5Var;
        }
    }

    private static final void SegmentedProgressIndicatorGroupedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1241358977);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            m22898SegmentedProgressIndicatorjB83MbM(null, 0.25f, C3246b.m14801j(1, 8, 1, 1, 1), 0L, 0L, 0.0f, gp0Var, 432, 57);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            of5 of5Var = new of5(2);
            of5Var.f33419e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = of5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedProgressIndicatorGroupedPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        SegmentedProgressIndicatorGroupedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void SegmentedProgressIndicatorGroupedPreview2(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1565560479);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            m22898SegmentedProgressIndicatorjB83MbM(null, 0.75f, C3246b.m14801j(1, 8, 1, 1, 1), 0L, 0L, 0.0f, gp0Var, 432, 57);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(29);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedProgressIndicatorGroupedPreview2$lambda$0(int i, yo0 yo0Var, int i2) {
        SegmentedProgressIndicatorGroupedPreview2(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void SegmentedProgressIndicatorPreview1(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1695911234);
        int i2 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            m22898SegmentedProgressIndicatorjB83MbM(null, 0.0f, null, 0L, 0L, 0.0f, gp0Var, 48, 61);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            of5 of5Var = new of5(i2);
            of5Var.f33419e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = of5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedProgressIndicatorPreview1$lambda$0(int i, yo0 yo0Var, int i2) {
        SegmentedProgressIndicatorPreview1(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void SegmentedProgressIndicatorPreview2(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-478768863);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            m22898SegmentedProgressIndicatorjB83MbM(null, 0.1f, null, 0L, 0L, 0.0f, gp0Var, 48, 61);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            of5 of5Var = new of5(3);
            of5Var.f33419e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = of5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedProgressIndicatorPreview2$lambda$0(int i, yo0 yo0Var, int i2) {
        SegmentedProgressIndicatorPreview2(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void SegmentedProgressIndicatorPreview3(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1641518336);
        int i2 = 0;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            m22898SegmentedProgressIndicatorjB83MbM(null, 0.3f, null, 0L, 0L, 0.0f, gp0Var, 48, 61);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            of5 of5Var = new of5(i2);
            of5Var.f33419e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = of5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedProgressIndicatorPreview3$lambda$0(int i, yo0 yo0Var, int i2) {
        SegmentedProgressIndicatorPreview3(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void SegmentedProgressIndicatorPreview4(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-533161761);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            m22898SegmentedProgressIndicatorjB83MbM(null, 0.5f, null, 0L, 0L, 0.0f, gp0Var, 48, 61);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(27);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedProgressIndicatorPreview4$lambda$0(int i, yo0 yo0Var, int i2) {
        SegmentedProgressIndicatorPreview4(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void SegmentedProgressIndicatorPreview5(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1587125438);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            m22898SegmentedProgressIndicatorjB83MbM(null, 1.0f, null, 0L, 0L, 0.0f, gp0Var, 48, 61);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(28);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedProgressIndicatorPreview5$lambda$0(int i, yo0 yo0Var, int i2) {
        SegmentedProgressIndicatorPreview5(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedProgressIndicator_jB83MbM$lambda$0$0(List list, float f, float f2, long j, long j2, lg1 lg1Var) {
        lg1Var.getClass();
        if (list.isEmpty()) {
            return Unit.f27308a;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (lg1Var.mo12038b() >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (lg1Var.mo12038b() & 4294967295L));
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((Number) it.next()).intValue();
        }
        float f3 = (intBitsToFloat - ((list.size() - 1 >= 0 ? r1 : 0) * f)) / i;
        float f4 = intBitsToFloat * f2;
        Iterator it2 = list.iterator();
        float f5 = 0.0f;
        while (it2.hasNext()) {
            float intValue = (((Number) it2.next()).intValue() * f3) + f5;
            float f6 = intBitsToFloat2 / 2.0f;
            lg1Var.mo12045o(j, (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L), (Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(intValue) << 32), intBitsToFloat2, (r19 & 16) != 0 ? 0 : 0);
            float f7 = f4 > intValue ? intValue : f4;
            if (f7 < f5) {
                f7 = f5;
            }
            if (f7 > f5) {
                lg1Var.mo12045o(j2, (Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32), (Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(f7) << 32), intBitsToFloat2, (r19 & 16) != 0 ? 0 : 0);
            }
            f5 = intValue + f;
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedProgressIndicator_jB83MbM$lambda$1(av3 av3Var, float f, List list, long j, long j2, float f2, int i, int i2, yo0 yo0Var, int i3) {
        m22898SegmentedProgressIndicatorjB83MbM(av3Var, f, list, j, j2, f2, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/Step.java =====
package com.wispr.p010ui.view;

import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.p010ui.dashboard.DashboardContractKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/ui/view/Step;", "", AudioSharingTelemetry.Content.TEXT, "", DashboardContractKt.TAB_STYLE, "Lcom/wispr/ui/view/Style;", "<init>", "(Ljava/lang/String;Lcom/wispr/ui/view/Style;)V", "getText", "()Ljava/lang/String;", "getStyle", "()Lcom/wispr/ui/view/Style;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Step {
    public static final int $stable = 0;
    private final Style style;
    private final String text;

    public Step(String str, Style style) {
        str.getClass();
        style.getClass();
        this.text = str;
        this.style = style;
    }

    public static /* synthetic */ Step copy$default(Step step, String str, Style style, int i, Object obj) {
        if ((i & 1) != 0) {
            str = step.text;
        }
        if ((i & 2) != 0) {
            style = step.style;
        }
        return step.copy(str, style);
    }

    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final Style getStyle() {
        return this.style;
    }

    public final Step copy(String text, Style style) {
        text.getClass();
        style.getClass();
        return new Step(text, style);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Step)) {
            return false;
        }
        Step step = (Step) other;
        return Intrinsics.m14858c(this.text, step.text) && this.style == step.style;
    }

    public final Style getStyle() {
        return this.style;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return this.style.hashCode() + (this.text.hashCode() * 31);
    }

    public String toString() {
        return "Step(text=" + this.text + ", style=" + this.style + ")";
    }

    public /* synthetic */ Step(String str, Style style, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? Style.Normal : style);
    }
}

// ===== FILE: com/wispr/p010ui/view/StepByStepInstructionStepKt.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.dashboard.DashboardContractKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.AbstractC3839wo;
import p000.aq5;
import p000.av3;
import p000.b22;
import p000.ba4;
import p000.c86;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.m95;
import p000.n95;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.ra0;
import p000.t05;
import p000.td4;
import p000.uu5;
import p000.vo0;
import p000.wk0;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u001aG\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a1\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0011\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0013\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, m14736d2 = {"Lav3;", "modifier", "", "indexText", AudioSharingTelemetry.Content.TEXT, "Lcom/wispr/ui/view/Style;", DashboardContractKt.TAB_STYLE, "Lwk0;", "bgColor", "textColor", "", "StepByStepInstructionStep-wBJOh4Y", "(Lav3;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/ui/view/Style;JJLyo0;II)V", "StepByStepInstructionStep", "IndexWithRoundBackground-eaDK9VM", "(Ljava/lang/String;Lcom/wispr/ui/view/Style;JJLyo0;II)V", "IndexWithRoundBackground", "StepByStepInstructionStepPreview", "(Lyo0;I)V", "StepByStepInstructionStepPreview2", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class StepByStepInstructionStepKt {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Style.values().length];
            try {
                iArr[Style.Normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Style.Action.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Style.Neutral.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* renamed from: IndexWithRoundBackground-eaDK9VM, reason: not valid java name */
    private static final void m22899IndexWithRoundBackgroundeaDK9VM(String str, Style style, long j, long j2, yo0 yo0Var, int i, int i2) {
        int i3;
        long j3;
        gp0 gp0Var;
        long m3Gray;
        long j4;
        int i4;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-350801544);
        if ((i & 6) == 0) {
            i3 = (gp0Var2.m11832f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var2.m11828d(style.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var2.m11830e(j) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                j3 = j2;
                if (gp0Var2.m11830e(j3)) {
                    i4 = 2048;
                    i3 |= i4;
                }
            } else {
                j3 = j2;
            }
            i4 = 1024;
            i3 |= i4;
        } else {
            j3 = j2;
        }
        if (gp0Var2.m11817V(i3 & 1, (i3 & 1171) != 1170)) {
            gp0Var2.m11823a0();
            if ((i & 1) != 0 && !gp0Var2.m11801C()) {
                gp0Var2.m11820Y();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            } else if ((i2 & 8) != 0) {
                int i5 = WhenMappings.$EnumSwitchMapping$0[style.ordinal()];
                if (i5 == 1) {
                    m3Gray = ColorKt.getM3Gray();
                } else if (i5 == 2) {
                    m3Gray = ColorKt.getWVividPurple();
                } else {
                    if (i5 != 3) {
                        ra0.m18540d();
                        return;
                    }
                    m3Gray = wk0.f41519l;
                }
                i3 &= -7169;
                j4 = m3Gray;
                int i6 = i3;
                long j5 = j4;
                gp0Var2.m11856r();
                gp0Var = gp0Var2;
                h76.m12055d(str, nx3.m17272q(nx3.m17278w(xu3.f42743d, f95.m10457b(DpSize.INSTANCE.m22712getMediumD9Ej5fM())), j5, np3.f32564O), j, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getLargeTextStyle(), 0L, 0L, b22.f7394N, null, ba4.m2351j(1), 0L, null, 16777083), gp0Var, i6 & 910, 0, 131064);
                j3 = j5;
            }
            j4 = j3;
            int i62 = i3;
            long j52 = j4;
            gp0Var2.m11856r();
            gp0Var = gp0Var2;
            h76.m12055d(str, nx3.m17272q(nx3.m17278w(xu3.f42743d, f95.m10457b(DpSize.INSTANCE.m22712getMediumD9Ej5fM())), j52, np3.f32564O), j, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getLargeTextStyle(), 0L, 0L, b22.f7394N, null, ba4.m2351j(1), 0L, null, 16777083), gp0Var, i62 & 910, 0, 131064);
            j3 = j52;
        } else {
            gp0Var = gp0Var2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            td4 td4Var = new td4(1);
            td4Var.f38497A = str;
            td4Var.f38498B = style;
            td4Var.f38500e = j;
            td4Var.f38501i = j3;
            td4Var.f38502v = i;
            td4Var.f38503w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = td4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IndexWithRoundBackground_eaDK9VM$lambda$0(String str, Style style, long j, long j2, int i, int i2, yo0 yo0Var, int i3) {
        m22899IndexWithRoundBackgroundeaDK9VM(str, style, j, j2, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* renamed from: StepByStepInstructionStep-wBJOh4Y, reason: not valid java name */
    public static final void m22900StepByStepInstructionStepwBJOh4Y(av3 av3Var, String str, String str2, Style style, long j, long j2, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        long j3;
        long j4;
        Style style2;
        Style style3;
        long j5;
        int i4;
        int i5;
        String str3 = str2;
        str.getClass();
        str3.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1835776451);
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
            i3 |= gp0Var.m11832f(str3) ? y13.f42929j : 128;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= gp0Var.m11828d(style == null ? -1 : style.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                j3 = j;
                if (gp0Var.m11830e(j3)) {
                    i5 = AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
                    i3 |= i5;
                }
            } else {
                j3 = j;
            }
            i5 = 8192;
            i3 |= i5;
        } else {
            j3 = j;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                j4 = j2;
                if (gp0Var.m11830e(j4)) {
                    i4 = 131072;
                    i3 |= i4;
                }
            } else {
                j4 = j2;
            }
            i4 = ETagPayloadStore.CHUNK_CHARS;
            i3 |= i4;
        } else {
            j4 = j2;
        }
        if (gp0Var.m11817V(i3 & 1, (74899 & i3) != 74898)) {
            gp0Var.m11823a0();
            int i8 = i & 1;
            xu3 xu3Var = xu3.f42743d;
            if (i8 == 0 || gp0Var.m11801C()) {
                if (i6 != 0) {
                    av3Var2 = xu3Var;
                }
                style3 = i7 != 0 ? Style.Normal : style;
                if ((i2 & 16) != 0) {
                    j3 = ColorKt.getNeutral300();
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    int i9 = WhenMappings.$EnumSwitchMapping$0[style3.ordinal()];
                    if (i9 == 1) {
                        j4 = ColorKt.getM3Gray();
                    } else if (i9 == 2) {
                        j4 = ColorKt.getWVividPurple();
                    } else {
                        if (i9 != 3) {
                            ra0.m18540d();
                            return;
                        }
                        j4 = ColorKt.getNeutral400();
                    }
                    i3 &= -458753;
                }
            } else {
                gp0Var.m11820Y();
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                }
                style3 = style;
            }
            int i10 = i3;
            long j6 = j3;
            long j7 = j4;
            av3 av3Var3 = av3Var2;
            gp0Var.m11856r();
            n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18684R, gp0Var, 48);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, av3Var3);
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
            int i11 = WhenMappings.$EnumSwitchMapping$0[style3.ordinal()];
            if (i11 == 1 || i11 == 2) {
                j5 = j6;
            } else {
                if (i11 != 3) {
                    ra0.m18540d();
                    return;
                }
                j5 = j7;
            }
            int i12 = i10 >> 6;
            m22899IndexWithRoundBackgroundeaDK9VM(str, style3, j5, 0L, gp0Var, ((i10 >> 3) & 14) | (i12 & 112), 8);
            nf4.m16947b(gp0Var, AbstractC0119b.m640s(xu3Var, 6.0f));
            h76.m12055d(str2, null, j7, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getLargeBoldTextStyle(), gp0Var, (i12 & 14) | ((i10 >> 9) & 896), 0, 131066);
            str3 = str2;
            gp0Var = gp0Var;
            gp0Var.m11854q(true);
            j4 = j7;
            j3 = j6;
            style2 = style3;
            av3Var2 = av3Var3;
        } else {
            gp0Var.m11820Y();
            style2 = style;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uu5 uu5Var = new uu5();
            uu5Var.f39833d = av3Var2;
            uu5Var.f39834e = str;
            uu5Var.f39835i = str3;
            uu5Var.f39836v = style2;
            uu5Var.f39837w = j3;
            uu5Var.f39830A = j4;
            uu5Var.f39831B = i;
            uu5Var.f39832L = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uu5Var;
        }
    }

    private static final void StepByStepInstructionStepPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(2117584245);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            m22900StepByStepInstructionStepwBJOh4Y(null, " 0 ", "open any app", null, 0L, 0L, gp0Var, 432, 57);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(9);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepByStepInstructionStepPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        StepByStepInstructionStepPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void StepByStepInstructionStepPreview2(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1060948047);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            m22900StepByStepInstructionStepwBJOh4Y(null, " 1 ", "tap on the text field", Style.Action, 0L, 0L, gp0Var, 3504, 49);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(8);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepByStepInstructionStepPreview2$lambda$0(int i, yo0 yo0Var, int i2) {
        StepByStepInstructionStepPreview2(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepByStepInstructionStep_wBJOh4Y$lambda$1(av3 av3Var, String str, String str2, Style style, long j, long j2, int i, int i2, yo0 yo0Var, int i3) {
        m22900StepByStepInstructionStepwBJOh4Y(av3Var, str, str2, style, j, j2, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/StepByStepInstructionsComposableKt.java =====
package com.wispr.p010ui.view;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.DpSize;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.jvm.functions.Function0;
import p000.AbstractC3839wo;
import p000.C2469i7;
import p000.aq5;
import p000.av3;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.nf4;
import p000.ol0;
import p000.ql0;
import p000.sx2;
import p000.t05;
import p000.vo0;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a'\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\b\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m14736d2 = {"Lav3;", "modifier", "", "Lcom/wispr/ui/view/Step;", "steps", "", "StepByStepInstructionsComposable", "(Lav3;Ljava/util/List;Lyo0;II)V", "StepByStepInstructionsPreview", "(Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class StepByStepInstructionsComposableKt {
    public static final void StepByStepInstructionsComposable(av3 av3Var, List<Step> list, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        boolean z;
        list.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1874803978);
        int i4 = i2 & 1;
        if (i4 != 0) {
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
            i3 |= (i & 64) == 0 ? gp0Var.m11832f(list) : gp0Var.m11836h(list) ? 32 : 16;
        }
        boolean z2 = false;
        boolean z3 = true;
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            xu3 xu3Var = xu3.f42743d;
            av3 av3Var3 = i4 != 0 ? xu3Var : av3Var2;
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, av3Var3);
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
            gp0Var.m11831e0(818081217);
            int i5 = 0;
            for (Object obj : list) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    C3246b.m14806o();
                    throw null;
                }
                Step step = (Step) obj;
                xu3 xu3Var2 = xu3Var;
                av3 av3Var4 = av3Var3;
                boolean z4 = z3;
                int i7 = i5;
                StepByStepInstructionStepKt.m22900StepByStepInstructionStepwBJOh4Y(null, sx2.m19177i(i6, " ", " "), step.getText(), step.getStyle(), 0L, 0L, gp0Var, 0, 49);
                if (i7 != list.size() - (z4 ? 1 : 0)) {
                    gp0Var.m11831e0(422416199);
                    nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var2, DpSize.INSTANCE.m22715getSmallD9Ej5fM()));
                    z = false;
                    gp0Var.m11854q(false);
                } else {
                    z = false;
                    gp0Var.m11831e0(422525753);
                    gp0Var.m11854q(false);
                }
                z3 = z4 ? 1 : 0;
                xu3Var = xu3Var2;
                i5 = i6;
                z2 = z;
                av3Var3 = av3Var4;
            }
            gp0Var.m11854q(z2);
            gp0Var.m11854q(z3);
            av3Var2 = av3Var3;
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2469i7 c2469i7 = new C2469i7(2);
            c2469i7.f21276i = av3Var2;
            c2469i7.f21275e = list;
            c2469i7.f21277v = i;
            c2469i7.f21278w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2469i7;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepByStepInstructionsComposable$lambda$1(av3 av3Var, List list, int i, int i2, yo0 yo0Var, int i3) {
        StepByStepInstructionsComposable(av3Var, list, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void StepByStepInstructionsPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1884322034);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            int i2 = 2;
            StepByStepInstructionsComposable(null, C3246b.m14801j(new Step("open any app", null, i2, 0 == true ? 1 : 0), new Step("tap on the text field", Style.Action), new Step("talk", 0 == true ? 1 : 0, i2, 0 == true ? 1 : 0)), gp0Var, 0, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(10);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepByStepInstructionsPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        StepByStepInstructionsPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/Style.java =====
package com.wispr.p010ui.view;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/ui/view/Style;", "", "<init>", "(Ljava/lang/String;I)V", "Normal", "Action", "Neutral", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class Style {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ Style[] $VALUES;
    public static final Style Normal = new Style("Normal", 0);
    public static final Style Action = new Style("Action", 1);
    public static final Style Neutral = new Style("Neutral", 2);

    private static final /* synthetic */ Style[] $values() {
        return new Style[]{Normal, Action, Neutral};
    }

    static {
        Style[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private Style(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static Style valueOf(String str) {
        return (Style) Enum.valueOf(Style.class, str);
    }

    public static Style[] values() {
        return (Style[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/p010ui/view/TopBarBackNavIconKt.java =====
package com.wispr.p010ui.view;

import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000.C3433mg;
import p000.ec4;
import p000.gp0;
import p000.n44;
import p000.ra7;
import p000.t05;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"", "lastClickTime", "Lkotlin/Function1;", "", "onBackPressed", "TopBarBackNavIcon", "(JLkotlin/jvm/functions/Function1;Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class TopBarBackNavIconKt {
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
    
        if (r1 == p000.xo0.f42596a) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TopBarBackNavIcon(long j, Function1<? super Long, Unit> function1, yo0 yo0Var, int i) {
        int i2;
        Object obj;
        function1.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(627048158);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11830e(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function1) ? 32 : 16;
        }
        int i4 = 1;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object m11815Q = gp0Var.m11815Q();
            if (!z) {
                obj = m11815Q;
            }
            C3433mg c3433mg = new C3433mg(i3);
            c3433mg.f31291e = j;
            c3433mg.f31292i = function1;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3433mg);
            obj = c3433mg;
            ra7.m18587c((Function0) obj, null, false, null, null, ComposableSingletons$TopBarBackNavIconKt.INSTANCE.m22892getLambda$1449087236$ui(), gp0Var, 1572864, 62);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            n44 n44Var = new n44(i4);
            n44Var.f31891e = j;
            n44Var.f31893v = function1;
            n44Var.f31892i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = n44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopBarBackNavIcon$lambda$0$0(long j, Function1 function1) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - j > 1000) {
            function1.invoke(Long.valueOf(currentTimeMillis));
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopBarBackNavIcon$lambda$1(long j, Function1 function1, int i, yo0 yo0Var, int i2) {
        TopBarBackNavIcon(j, function1, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/VideoPlayerKt.java =====
package com.wispr.p010ui.view;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.viewinterop.AbstractC0458c;
import androidx.compose.runtime.AbstractC0302h;
import androidx.media3.common.PlaybackException;
import androidx.media3.p002ui.PlayerView;
import com.wispr.p010ui.extension.ComposableExtensionKt;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC2387g;
import p000.C3208js;
import p000.C3422m5;
import p000.ae1;
import p000.av3;
import p000.bc6;
import p000.be1;
import p000.bp3;
import p000.cq1;
import p000.d95;
import p000.ec4;
import p000.et3;
import p000.fp3;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.j96;
import p000.jo6;
import p000.kx0;
import p000.ly1;
import p000.oj1;
import p000.op1;
import p000.pm4;
import p000.pp1;
import p000.qm4;
import p000.qm6;
import p000.qn3;
import p000.rb1;
import p000.rm4;
import p000.sm4;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.tm4;
import p000.um4;
import p000.uy3;
import p000.vo0;
import p000.wb6;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a;\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f²\u0006\u000e\u0010\u000b\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lav3;", "modifier", "", "videoResId", "", "scaleToFit", "Lkotlin/Function0;", "", WeeklyWordLimitsSnapshot.SOURCE_FALLBACK, "VideoPlayer", "(Lav3;IZLkotlin/jvm/functions/Function2;Lyo0;II)V", "hasPlaybackError", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class VideoPlayerKt {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void VideoPlayer(av3 av3Var, int i, boolean z, Function2<? super yo0, ? super Integer, Unit> function2, yo0 yo0Var, int i2, int i3) {
        av3 av3Var2;
        int i4;
        boolean z2;
        int i5;
        t05 m11860u;
        function2.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-285067470);
        int i6 = i3 & 1;
        if (i6 != 0) {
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
            i4 |= gp0Var.m11828d(i) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            z2 = z;
            i4 |= gp0Var.m11834g(z2) ? 256 : 128;
            if ((i2 & 3072) == 0) {
                i4 |= gp0Var.m11836h(function2) ? 2048 : 1024;
            }
            int i8 = 1;
            if (gp0Var.m11817V(i4 & 1, (i4 & 1171) == 1170)) {
                i5 = 1;
                gp0Var.m11820Y();
            } else {
                xu3 xu3Var = xu3.f42743d;
                if (i6 != 0) {
                    av3Var2 = xu3Var;
                }
                if (i7 != 0) {
                    z2 = true;
                }
                Pair pair = new Pair(Integer.valueOf(i), Boolean.valueOf(z2));
                boolean z3 = ((i4 & 112) == 32) | ((i4 & 896) == 256);
                Object m11815Q = gp0Var.m11815Q();
                tf6 tf6Var = xo0.f42596a;
                Object obj = m11815Q;
                if (z3 || m11815Q == tf6Var) {
                    ly1 ly1Var = new ly1(i8);
                    ly1Var.f30655e = i;
                    ly1Var.f30656i = z2;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(ly1Var);
                    obj = ly1Var;
                }
                pp1 pp1Var = (pp1) LifecycleAwareExoPlayerKt.rememberLifecycleAwareExoPlayer(pair, (Function1) obj, gp0Var, 0).getValue();
                boolean m11832f = gp0Var.m11832f(pp1Var);
                Object m11815Q2 = gp0Var.m11815Q();
                if (m11832f || m11815Q2 == tf6Var) {
                    m11815Q2 = AbstractC0302h.m985g(Boolean.FALSE);
                    gp0Var.m11851o0(m11815Q2);
                }
                uy3 uy3Var = (uy3) m11815Q2;
                boolean m11836h = gp0Var.m11836h(pp1Var) | gp0Var.m11832f(uy3Var);
                Object m11815Q3 = gp0Var.m11815Q();
                Object obj2 = m11815Q3;
                if (m11836h || m11815Q3 == tf6Var) {
                    oj1 oj1Var = new oj1(i8);
                    oj1Var.f33500e = pp1Var;
                    oj1Var.f33501i = uy3Var;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(oj1Var);
                    obj2 = oj1Var;
                }
                tj1.m19488b(pp1Var, (Function1) obj2, gp0Var);
                av3 m636o = AbstractC0119b.m636o(av3Var2, ComposableExtensionKt.onboardingVideoSize(gp0Var, 0));
                qn3 m20769d = x40.m20769d(g26.f18716v, false);
                av3 av3Var3 = av3Var2;
                int hashCode = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l = gp0Var.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var, m636o);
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
                if (VideoPlayer$lambda$2(uy3Var)) {
                    gp0Var.m11831e0(1662052834);
                    AbstractC2387g.m11498t((i4 >> 9) & 14, function2, gp0Var, false);
                } else if (pp1Var != null) {
                    gp0Var.m11831e0(-15900411);
                    Object m11815Q4 = gp0Var.m11815Q();
                    if (m11815Q4 == tf6Var) {
                        m11815Q4 = new qm6(2);
                        gp0Var.m11851o0(m11815Q4);
                    }
                    Function1 function1 = (Function1) m11815Q4;
                    boolean m11836h2 = gp0Var.m11836h(pp1Var);
                    Object m11815Q5 = gp0Var.m11815Q();
                    Object obj3 = m11815Q5;
                    if (m11836h2 || m11815Q5 == tf6Var) {
                        C3422m5 c3422m5 = new C3422m5(2);
                        c3422m5.f30947e = pp1Var;
                        VarHandle.storeStoreFence();
                        gp0Var.m11851o0(c3422m5);
                        obj3 = c3422m5;
                    }
                    AbstractC0458c.m1562a(function1, xu3Var, (Function1) obj3, gp0Var, 54);
                    gp0Var.m11854q(false);
                } else {
                    gp0Var.m11831e0(-14828214);
                    gp0Var.m11854q(false);
                }
                i5 = 1;
                gp0Var.m11854q(true);
                av3Var2 = av3Var3;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                d95 d95Var = new d95(i5);
                d95Var.f15791e = av3Var2;
                d95Var.f15792i = i;
                d95Var.f15793v = z2;
                d95Var.f15794w = function2;
                d95Var.f15788A = i2;
                d95Var.f15789B = i3;
                VarHandle.storeStoreFence();
                m11860u.f38135d = d95Var;
                return;
            }
            return;
        }
        z2 = z;
        if ((i2 & 3072) == 0) {
        }
        int i82 = 1;
        if (gp0Var.m11817V(i4 & 1, (i4 & 1171) == 1170)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final pp1 VideoPlayer$lambda$0$0(int i, boolean z, Context context) {
        context.getClass();
        cq1 m17702a = new op1(context).m17702a();
        m17702a.m8853E(bp3.m2654a("android.resource://" + context.getPackageName() + "/" + i));
        m17702a.m8885w();
        m17702a.m8855G(true);
        m17702a.m8856H(1);
        if (z) {
            m17702a.m8863O();
            m17702a.f15195V = 2;
            m17702a.m8852D(2, 4, 2);
        }
        return m17702a;
    }

    private static final boolean VideoPlayer$lambda$2(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VideoPlayer$lambda$3(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.wispr.ui.view.VideoPlayerKt$VideoPlayer$1$1$listener$1, java.lang.Object] */
    public static final ae1 VideoPlayer$lambda$4$0(final pp1 pp1Var, final uy3 uy3Var, be1 be1Var) {
        be1Var.getClass();
        if (pp1Var == null) {
            return new ae1() { // from class: com.wispr.ui.view.VideoPlayerKt$VideoPlayer$lambda$4$0$$inlined$onDispose$1
                @Override // p000.ae1
                public void dispose() {
                }
            };
        }
        final ?? r2 = new sm4() { // from class: com.wispr.ui.view.VideoPlayerKt$VideoPlayer$1$1$listener$1
            public /* bridge */ /* synthetic */ void onAudioAttributesChanged(C3208js c3208js) {
            }

            public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(qm4 qm4Var) {
            }

            @Override // p000.sm4
            @Deprecated
            public /* bridge */ /* synthetic */ void onCues(List list) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onCues(kx0 kx0Var) {
            }

            public /* bridge */ /* synthetic */ void onDeviceInfoChanged(rb1 rb1Var) {
            }

            public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onEvents(um4 um4Var, rm4 rm4Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
            }

            @Override // p000.sm4
            @Deprecated
            public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z) {
            }

            public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onMediaItemTransition(bp3 bp3Var, int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onMediaMetadataChanged(fp3 fp3Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onMetadata(et3 et3Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(pm4 pm4Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
            }

            @Override // p000.sm4
            public void onPlayerError(PlaybackException error) {
                error.getClass();
                VideoPlayerKt.VideoPlayer$lambda$3(uy3.this, true);
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
            }

            @Override // p000.sm4
            @Deprecated
            public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            }

            public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(fp3 fp3Var) {
            }

            @Override // p000.sm4
            @Deprecated
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(tm4 tm4Var, tm4 tm4Var2, int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i) {
            }

            public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j) {
            }

            public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onTimelineChanged(j96 j96Var, int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(wb6 wb6Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onTracksChanged(bc6 bc6Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onVideoSizeChanged(jo6 jo6Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onVolumeChanged(float f) {
            }
        };
        ((cq1) pp1Var).f15220l.m2484a(r2);
        return new ae1() { // from class: com.wispr.ui.view.VideoPlayerKt$VideoPlayer$lambda$4$0$$inlined$onDispose$2
            @Override // p000.ae1
            public void dispose() {
                ((cq1) pp1.this).m8886x(r2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlayerView VideoPlayer$lambda$5$0$0(Context context) {
        context.getClass();
        PlayerView playerView = new PlayerView(context);
        playerView.setUseController(false);
        playerView.setResizeMode(1);
        return playerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoPlayer$lambda$5$1$0(pp1 pp1Var, PlayerView playerView) {
        playerView.getClass();
        playerView.setPlayer(pp1Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoPlayer$lambda$6(av3 av3Var, int i, boolean z, Function2 function2, int i2, int i3, yo0 yo0Var, int i4) {
        VideoPlayer(av3Var, i, z, function2, yo0Var, ec4.m9957S(i2 | 1), i3);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/view/WarningCard.java =====
package com.wispr.p010ui.view;

import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.C2443hi;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\f\r\u000e\u000f\u0010\u0011B/\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b\u0082\u0001\u0006\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/ui/view/WarningCard;", "Lcom/wispr/ui/view/ActionCard;", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lkotlin/Function0;", "", "onButtonClick", "<init>", "(Lhi;Lhi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "BatteryOptimizationWarningCard", "ShortcutNotNecessaryWarningCard", "SnoozeActiveCard", "ServiceNotRunningWarningCard", "AccessibilityServiceUnresponsiveWarningCard", "AccessibilityGhostWarningCard", "Lcom/wispr/ui/view/WarningCard$AccessibilityGhostWarningCard;", "Lcom/wispr/ui/view/WarningCard$AccessibilityServiceUnresponsiveWarningCard;", "Lcom/wispr/ui/view/WarningCard$BatteryOptimizationWarningCard;", "Lcom/wispr/ui/view/WarningCard$ServiceNotRunningWarningCard;", "Lcom/wispr/ui/view/WarningCard$ShortcutNotNecessaryWarningCard;", "Lcom/wispr/ui/view/WarningCard$SnoozeActiveCard;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public abstract class WarningCard extends ActionCard {
    public static final int $stable = 8;

    @Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/view/WarningCard$AccessibilityGhostWarningCard;", "Lcom/wispr/ui/view/WarningCard;", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lkotlin/Function0;", "", "onButtonClick", "<init>", "(Lhi;Lhi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class AccessibilityGhostWarningCard extends WarningCard {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccessibilityGhostWarningCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0<Unit> function0) {
            super(c2443hi, c2443hi2, str, function0, null);
            c2443hi.getClass();
            c2443hi2.getClass();
            str.getClass();
            function0.getClass();
        }
    }

    @Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/view/WarningCard$AccessibilityServiceUnresponsiveWarningCard;", "Lcom/wispr/ui/view/WarningCard;", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lkotlin/Function0;", "", "onButtonClick", "<init>", "(Lhi;Lhi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class AccessibilityServiceUnresponsiveWarningCard extends WarningCard {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccessibilityServiceUnresponsiveWarningCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0<Unit> function0) {
            super(c2443hi, c2443hi2, str, function0, null);
            c2443hi.getClass();
            c2443hi2.getClass();
            str.getClass();
            function0.getClass();
        }
    }

    @Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/view/WarningCard$BatteryOptimizationWarningCard;", "Lcom/wispr/ui/view/WarningCard;", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lkotlin/Function0;", "", "onButtonClick", "<init>", "(Lhi;Lhi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class BatteryOptimizationWarningCard extends WarningCard {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BatteryOptimizationWarningCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0<Unit> function0) {
            super(c2443hi, c2443hi2, str, function0, null);
            c2443hi.getClass();
            c2443hi2.getClass();
            str.getClass();
            function0.getClass();
        }
    }

    @Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/view/WarningCard$ServiceNotRunningWarningCard;", "Lcom/wispr/ui/view/WarningCard;", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lkotlin/Function0;", "", "onButtonClick", "<init>", "(Lhi;Lhi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ServiceNotRunningWarningCard extends WarningCard {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ServiceNotRunningWarningCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0<Unit> function0) {
            super(c2443hi, c2443hi2, str, function0, null);
            c2443hi.getClass();
            c2443hi2.getClass();
            str.getClass();
            function0.getClass();
        }
    }

    @Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/view/WarningCard$ShortcutNotNecessaryWarningCard;", "Lcom/wispr/ui/view/WarningCard;", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lkotlin/Function0;", "", "onButtonClick", "<init>", "(Lhi;Lhi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ShortcutNotNecessaryWarningCard extends WarningCard {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShortcutNotNecessaryWarningCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0<Unit> function0) {
            super(c2443hi, c2443hi2, str, function0, null);
            c2443hi.getClass();
            c2443hi2.getClass();
            str.getClass();
            function0.getClass();
        }
    }

    @Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/view/WarningCard$SnoozeActiveCard;", "Lcom/wispr/ui/view/WarningCard;", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lkotlin/Function0;", "", "onButtonClick", "<init>", "(Lhi;Lhi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class SnoozeActiveCard extends WarningCard {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SnoozeActiveCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0<Unit> function0) {
            super(c2443hi, c2443hi2, str, function0, null);
            c2443hi.getClass();
            c2443hi2.getClass();
            str.getClass();
            function0.getClass();
        }
    }

    private WarningCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0<Unit> function0) {
        super(c2443hi, c2443hi2, str, function0, null, null, null, null, null, 0.0f, 1008, null);
    }

    public /* synthetic */ WarningCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2443hi, c2443hi2, str, function0);
    }
}

// ===== FILE: com/wispr/p010ui/view/WordLimitActionCard.java =====
package com.wispr.p010ui.view;

import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.C2443hi;

@Metadata(m14735d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u001e\u001f B[\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u000e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\u0082\u0001\u0003!\"#¨\u0006$"}, m14736d2 = {"Lcom/wispr/ui/view/WordLimitActionCard;", "Lcom/wispr/ui/view/ActionCard;", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lkotlin/Function0;", "", "onButtonClick", "", "progress", "onViewed", "onDismiss", "dismissContentDescription", "<init>", "(Lhi;Lhi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;FLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "F", "getProgress", "()F", "Lkotlin/jvm/functions/Function0;", "getOnViewed", "()Lkotlin/jvm/functions/Function0;", "getOnDismiss", "Ljava/lang/String;", "getDismissContentDescription", "()Ljava/lang/String;", "", "isDismissible", "()Z", "WordsRemainingCard", "NoWordsRemainingCard", "HardCapCard", "Lcom/wispr/ui/view/WordLimitActionCard$HardCapCard;", "Lcom/wispr/ui/view/WordLimitActionCard$NoWordsRemainingCard;", "Lcom/wispr/ui/view/WordLimitActionCard$WordsRemainingCard;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public abstract class WordLimitActionCard extends ActionCard {
    public static final int $stable = 8;
    private final String dismissContentDescription;
    private final Function0<Unit> onDismiss;
    private final Function0<Unit> onViewed;
    private final float progress;

    @Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096D¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/ui/view/WordLimitActionCard$HardCapCard;", "Lcom/wispr/ui/view/WordLimitActionCard;", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lkotlin/Function0;", "", "onButtonClick", "", "progress", "onViewed", "onDismiss", "dismissContentDescription", "<init>", "(Lhi;Lhi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;FLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "", "isDismissible", "Z", "()Z", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class HardCapCard extends WordLimitActionCard {
        public static final int $stable = 0;
        private final boolean isDismissible;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HardCapCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0<Unit> function0, float f, Function0<Unit> function02, Function0<Unit> function03, String str2) {
            super(c2443hi, c2443hi2, str, function0, f, function02, function03, str2, null);
            c2443hi.getClass();
            c2443hi2.getClass();
            str.getClass();
            function0.getClass();
            function02.getClass();
            function03.getClass();
            str2.getClass();
        }

        @Override // com.wispr.p010ui.view.WordLimitActionCard
        /* renamed from: isDismissible, reason: from getter */
        public boolean getIsDismissible() {
            return this.isDismissible;
        }
    }

    @Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096D¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/ui/view/WordLimitActionCard$NoWordsRemainingCard;", "Lcom/wispr/ui/view/WordLimitActionCard;", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lkotlin/Function0;", "", "onButtonClick", "", "progress", "onViewed", "onDismiss", "dismissContentDescription", "<init>", "(Lhi;Lhi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;FLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "", "isDismissible", "Z", "()Z", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class NoWordsRemainingCard extends WordLimitActionCard {
        public static final int $stable = 0;
        private final boolean isDismissible;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoWordsRemainingCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0<Unit> function0, float f, Function0<Unit> function02, Function0<Unit> function03, String str2) {
            super(c2443hi, c2443hi2, str, function0, f, function02, function03, str2, null);
            c2443hi.getClass();
            c2443hi2.getClass();
            str.getClass();
            function0.getClass();
            function02.getClass();
            function03.getClass();
            str2.getClass();
            this.isDismissible = true;
        }

        @Override // com.wispr.p010ui.view.WordLimitActionCard
        /* renamed from: isDismissible, reason: from getter */
        public boolean getIsDismissible() {
            return this.isDismissible;
        }
    }

    @Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096D¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/ui/view/WordLimitActionCard$WordsRemainingCard;", "Lcom/wispr/ui/view/WordLimitActionCard;", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "", "buttonLabel", "Lkotlin/Function0;", "", "onButtonClick", "", "progress", "onViewed", "onDismiss", "dismissContentDescription", "<init>", "(Lhi;Lhi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;FLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "", "isDismissible", "Z", "()Z", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class WordsRemainingCard extends WordLimitActionCard {
        public static final int $stable = 0;
        private final boolean isDismissible;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WordsRemainingCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0<Unit> function0, float f, Function0<Unit> function02, Function0<Unit> function03, String str2) {
            super(c2443hi, c2443hi2, str, function0, f, function02, function03, str2, null);
            c2443hi.getClass();
            c2443hi2.getClass();
            str.getClass();
            function0.getClass();
            function02.getClass();
            function03.getClass();
            str2.getClass();
            this.isDismissible = true;
        }

        @Override // com.wispr.p010ui.view.WordLimitActionCard
        /* renamed from: isDismissible, reason: from getter */
        public boolean getIsDismissible() {
            return this.isDismissible;
        }
    }

    private WordLimitActionCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0<Unit> function0, float f, Function0<Unit> function02, Function0<Unit> function03, String str2) {
        super(c2443hi, c2443hi2, str, function0, null, null, null, null, null, 0.0f, 1008, null);
        this.progress = f;
        this.onViewed = function02;
        this.onDismiss = function03;
        this.dismissContentDescription = str2;
    }

    public final String getDismissContentDescription() {
        return this.dismissContentDescription;
    }

    public final Function0<Unit> getOnDismiss() {
        return this.onDismiss;
    }

    public final Function0<Unit> getOnViewed() {
        return this.onViewed;
    }

    public final float getProgress() {
        return this.progress;
    }

    /* renamed from: isDismissible */
    public abstract boolean getIsDismissible();

    public /* synthetic */ WordLimitActionCard(C2443hi c2443hi, C2443hi c2443hi2, String str, Function0 function0, float f, Function0 function02, Function0 function03, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2443hi, c2443hi2, str, function0, f, function02, function03, str2);
    }
}

// ===== FILE: com/wispr/p010ui/view/XAnchor.java =====
package com.wispr.p010ui.view;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/ui/view/XAnchor;", "", "<init>", "(Ljava/lang/String;I)V", "LeftEdge", "Left", "Right", "RightEdge", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class XAnchor {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ XAnchor[] $VALUES;
    public static final XAnchor LeftEdge = new XAnchor("LeftEdge", 0);
    public static final XAnchor Left = new XAnchor("Left", 1);
    public static final XAnchor Right = new XAnchor("Right", 2);
    public static final XAnchor RightEdge = new XAnchor("RightEdge", 3);

    private static final /* synthetic */ XAnchor[] $values() {
        return new XAnchor[]{LeftEdge, Left, Right, RightEdge};
    }

    static {
        XAnchor[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private XAnchor(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static XAnchor valueOf(String str) {
        return (XAnchor) Enum.valueOf(XAnchor.class, str);
    }

    public static XAnchor[] values() {
        return (XAnchor[]) $VALUES.clone();
    }
}
