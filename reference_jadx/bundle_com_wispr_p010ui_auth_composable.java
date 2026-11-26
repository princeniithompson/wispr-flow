
// ===== FILE: com/wispr/p010ui/auth/composable/AuthComposableKt.java =====
package com.wispr.p010ui.auth.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.AbstractC0302h;
import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.C1803R;
import com.wispr.design.DpSize;
import com.wispr.design.FlowColors;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.LoaderComponentsKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.extension.SafeUriHandlerKt;
import com.wispr.p010ui.view.AppLogoKt;
import com.wispr.shared.SharedBuildConfig;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C2305f6;
import p000.C2317fi;
import p000.C2443hi;
import p000.C2477ig;
import p000.C3485nt;
import p000.C3532ot;
import p000.C3775uz;
import p000.C3951zn;
import p000.a36;
import p000.av3;
import p000.b22;
import p000.c86;
import p000.ck5;
import p000.ck6;
import p000.d46;
import p000.db0;
import p000.dd0;
import p000.ec4;
import p000.g26;
import p000.gf2;
import p000.gj4;
import p000.gp0;
import p000.h06;
import p000.h76;
import p000.ha4;
import p000.ir5;
import p000.k76;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.t05;
import p000.t10;
import p000.tf6;
import p000.u26;
import p000.uy3;
import p000.v12;
import p000.vo0;
import p000.w12;
import p000.w66;
import p000.wh3;
import p000.wk0;
import p000.x02;
import p000.x40;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yd5;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u001a\u007f\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m14736d2 = {"Lav3;", "modifier", "", DeviceDimensionProvider.KEY_APP_VERSION, "", "isLoading", "errorMessage", "Lkotlin/Function0;", "", "onSignInWithGoogleClicked", "onSignInWithMicrosoftClicked", "onSignInWithAppleClicked", "onSignInWithSsoClicked", "onSignInWithEmailClicked", "AuthComposable", "(Lav3;Ljava/lang/String;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "AuthComposablePreview", "(Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthComposableKt {
    /* JADX WARN: Removed duplicated region for block: B:101:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x04d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AuthComposable(av3 av3Var, String str, boolean z, String str2, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        boolean z2;
        int i4;
        String str3;
        int i5;
        int i6;
        int i7;
        Function0<Unit> function06;
        t05 m11860u;
        Function0<Unit> function07;
        DpSize dpSize;
        xu3 xu3Var;
        String str4;
        boolean z3;
        gp0 gp0Var;
        tf6 tf6Var;
        uy3 uy3Var;
        Object obj;
        Object m11815Q;
        int i8;
        Object obj2;
        str.getClass();
        function0.getClass();
        function02.getClass();
        function03.getClass();
        function04.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1573275792);
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var2.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var2.m11832f(str) ? 32 : 16;
        }
        int i10 = i2 & 4;
        if (i10 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            z2 = z;
            i3 |= gp0Var2.m11834g(z2) ? y13.f42929j : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                str3 = str2;
                i3 |= gp0Var2.m11832f(str3) ? 2048 : 1024;
                if ((i & 24576) == 0) {
                    i3 |= gp0Var2.m11836h(function0) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                }
                if ((196608 & i) == 0) {
                    i3 |= gp0Var2.m11836h(function02) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                }
                if ((1572864 & i) == 0) {
                    i3 |= gp0Var2.m11836h(function03) ? 1048576 : 524288;
                }
                if ((12582912 & i) == 0) {
                    i3 |= gp0Var2.m11836h(function04) ? 8388608 : 4194304;
                }
                i5 = i2 & y13.f42929j;
                if (i5 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    i3 |= gp0Var2.m11836h(function05) ? 67108864 : 33554432;
                }
                i6 = i3;
                if (gp0Var2.m11817V(i6 & 1, (i6 & 38347923) != 38347922)) {
                    xu3 xu3Var2 = xu3.f42743d;
                    av3 av3Var3 = i9 != 0 ? xu3Var2 : av3Var2;
                    boolean z4 = i10 != 0 ? false : z2;
                    String str5 = i4 != 0 ? null : str3;
                    tf6 tf6Var2 = xo0.f42596a;
                    if (i5 != 0) {
                        Object m11815Q2 = gp0Var2.m11815Q();
                        if (m11815Q2 == tf6Var2) {
                            m11815Q2 = new C3951zn(24);
                            gp0Var2.m11851o0(m11815Q2);
                        }
                        function07 = (Function0) m11815Q2;
                    } else {
                        function07 = function05;
                    }
                    yd5 m19690P = u26.m19690P(gp0Var2);
                    ck6 rememberSafeUriHandler = SafeUriHandlerKt.rememberSafeUriHandler(gp0Var2, 0);
                    Object m11815Q3 = gp0Var2.m11815Q();
                    if (m11815Q3 == tf6Var2) {
                        m11815Q3 = AbstractC0302h.m985g(null);
                        gp0Var2.m11851o0(m11815Q3);
                    }
                    uy3 uy3Var2 = (uy3) m11815Q3;
                    FillElement fillElement = AbstractC0119b.f2069c;
                    av3 then = av3Var3.then(fillElement);
                    qn3 m20769d = x40.m20769d(g26.f18716v, false);
                    int hashCode = Long.hashCode(gp0Var2.f19555T);
                    gj4 m11844l = gp0Var2.m11844l();
                    av3 m1010d = AbstractC0308b.m1010d(gp0Var2, then);
                    vo0.f40536a.getClass();
                    Function0 function08 = C0370d.f4407b;
                    gp0Var2.m11839i0();
                    if (gp0Var2.f19554S) {
                        gp0Var2.m11842k(function08);
                    } else {
                        gp0Var2.m11857r0();
                    }
                    Function2 function2 = C0370d.f4412g;
                    ha4.m12129z(gp0Var2, m20769d, function2);
                    Function2 function22 = C0370d.f4411f;
                    ha4.m12129z(gp0Var2, m11844l, function22);
                    Integer valueOf = Integer.valueOf(hashCode);
                    av3 av3Var4 = av3Var3;
                    Function2 function23 = C0370d.f4415j;
                    ha4.m12122s(gp0Var2, valueOf, function23);
                    Function1 function1 = C0370d.f4416k;
                    ha4.m12126w(gp0Var2, function1);
                    Function2 function24 = C0370d.f4409d;
                    ha4.m12129z(gp0Var2, m1010d, function24);
                    long j = wk0.f41513f;
                    gf2 gf2Var = np3.f32564O;
                    av3 then2 = nx3.m17272q(xu3Var2, j, gf2Var).then(fillElement);
                    DpSize dpSize2 = DpSize.INSTANCE;
                    av3 m19692R = u26.m19692R(qa7.m18211U(qa7.m18209S(then2, dpSize2.m22706getExtraLargeD9Ej5fM(), 0.0f, 2), 0.0f, 0.0f, 0.0f, dpSize2.m22710getLargeD9Ej5fM(), 7), m19690P, true, true);
                    t10 t10Var = g26.f18687U;
                    ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41615g, t10Var, gp0Var2, 54);
                    int hashCode2 = Long.hashCode(gp0Var2.f19555T);
                    gj4 m11844l2 = gp0Var2.m11844l();
                    av3 m1010d2 = AbstractC0308b.m1010d(gp0Var2, m19692R);
                    gp0Var2.m11839i0();
                    if (gp0Var2.f19554S) {
                        gp0Var2.m11842k(function08);
                    } else {
                        gp0Var2.m11857r0();
                    }
                    ha4.m12129z(gp0Var2, m17638a, function2);
                    ha4.m12129z(gp0Var2, m11844l2, function22);
                    db0.m9173w(hashCode2, gp0Var2, function23, gp0Var2, function1);
                    ha4.m12129z(gp0Var2, m1010d2, function24);
                    ql0 m17638a2 = ol0.m17638a(AbstractC3839wo.f41611c, t10Var, gp0Var2, 48);
                    int hashCode3 = Long.hashCode(gp0Var2.f19555T);
                    gj4 m11844l3 = gp0Var2.m11844l();
                    av3 m1010d3 = AbstractC0308b.m1010d(gp0Var2, xu3Var2);
                    gp0Var2.m11839i0();
                    if (gp0Var2.f19554S) {
                        gp0Var2.m11842k(function08);
                    } else {
                        gp0Var2.m11857r0();
                    }
                    ha4.m12129z(gp0Var2, m17638a2, function2);
                    ha4.m12129z(gp0Var2, m11844l3, function22);
                    db0.m9173w(hashCode3, gp0Var2, function23, gp0Var2, function1);
                    ha4.m12129z(gp0Var2, m1010d3, function24);
                    nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var2, dpSize2.m22709getHugeD9Ej5fM()));
                    AppLogoKt.m22889AppLogouFdPcIQ(null, 0.0f, null, gp0Var2, 0, 7);
                    xp5.m20989u(dpSize2, xu3Var2, gp0Var2);
                    h76.m12055d("Wispr Flow\n".concat(str), AbstractC0119b.m639r(xu3Var2, 0.0f, 0.0f, 220.0f, 11), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), 0L, 0L, null, null, 0L, 0L, null, 16744447), gp0Var2, 48, 0, 131068);
                    nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var2, dpSize2.m22709getHugeD9Ej5fM()));
                    boolean z5 = !z4;
                    ButtonComponentsKt.m22732AuthButtonNikODws(xu3Var2, z5, "Continue with Google", 0L, 0L, 0L, 0L, Integer.valueOf(C1803R.drawable.ic_auth_google), function0, gp0Var2, ((i6 << 12) & 234881024) | 390, 120);
                    gp0 gp0Var3 = gp0Var2;
                    AbstractC2387g.m11501w(dpSize2, xu3Var2, gp0Var3);
                    ButtonComponentsKt.SecondaryAuthButton(xu3Var2, z5, "Continue with Apple", Integer.valueOf(C1803R.drawable.ic_auth_apple), function03, gp0Var3, ((i6 >> 6) & 57344) | 390, 0);
                    AbstractC2387g.m11501w(dpSize2, xu3Var2, gp0Var3);
                    ButtonComponentsKt.SecondaryAuthButton(xu3Var2, z5, "Continue with Microsoft", null, function02, gp0Var3, ((i6 >> 3) & 57344) | 390, 8);
                    AbstractC2387g.m11501w(dpSize2, xu3Var2, gp0Var3);
                    int i11 = i6 >> 9;
                    ButtonComponentsKt.SecondaryAuthButton(xu3Var2, z5, "Continue with SSO", null, function04, gp0Var3, (i11 & 57344) | 390, 8);
                    AbstractC2387g.m11501w(dpSize2, xu3Var2, gp0Var3);
                    Function0<Unit> function09 = function07;
                    ButtonComponentsKt.SecondaryAuthButton(xu3Var2, z5, "Continue with Email", null, function09, gp0Var3, ((i6 >> 12) & 57344) | 390, 8);
                    xp5.m20989u(dpSize2, xu3Var2, gp0Var3);
                    if (str5 != null) {
                        gp0Var3.m11831e0(273655895);
                        dpSize = dpSize2;
                        xu3Var = xu3Var2;
                        String str6 = str5;
                        h76.m12055d(str6, AbstractC0119b.m639r(xu3Var2, 0.0f, 0.0f, 320.0f, 11), FlowColors.INSTANCE.m22723getErrorColor0d7_KjU(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getH2MobileStyle(), gp0Var3, (i11 & 14) | 48, 0, 130040);
                        str4 = str6;
                        gp0 gp0Var4 = gp0Var3;
                        nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
                        z3 = false;
                        gp0Var4.m11854q(false);
                        gp0Var = gp0Var4;
                    } else {
                        dpSize = dpSize2;
                        xu3Var = xu3Var2;
                        str4 = str5;
                        z3 = false;
                        gp0Var3.m11831e0(274037412);
                        gp0Var3.m11854q(false);
                        gp0Var = gp0Var3;
                    }
                    C2317fi c2317fi = new C2317fi();
                    c2317fi.m10549c("By continuing, you acknowledge that you have read and agreed to our ");
                    c2317fi.m10553g("TOS", "https://wisprflow.ai/terms-of-service");
                    b22 b22Var = b22.f7395O;
                    d46 d46Var = d46.f15632c;
                    int m10554h = c2317fi.m10554h(new ir5(0L, 0L, b22Var, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, d46Var, (ck5) null, 61435));
                    try {
                        c2317fi.m10549c("Terms of Service");
                        c2317fi.m10551e(m10554h);
                        c2317fi.m10550d();
                        c2317fi.m10549c(" and ");
                        c2317fi.m10553g("PP", "https://wisprflow.ai/privacy-policy");
                        int m10554h2 = c2317fi.m10554h(new ir5(0L, 0L, b22Var, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, d46Var, (ck5) null, 61435));
                        try {
                            c2317fi.m10549c("Privacy Policy");
                            c2317fi.m10551e(m10554h2);
                            c2317fi.m10550d();
                            c2317fi.m10549c(".");
                            C2443hi m10555i = c2317fi.m10555i();
                            av3 m639r = AbstractC0119b.m639r(xu3Var, 0.0f, 0.0f, 320.0f, 11);
                            Unit unit = Unit.f27308a;
                            boolean m11832f = gp0Var.m11832f(m10555i) | gp0Var.m11836h(rememberSafeUriHandler);
                            Object m11815Q4 = gp0Var.m11815Q();
                            if (m11832f) {
                                tf6Var = tf6Var2;
                            } else {
                                tf6Var = tf6Var2;
                                if (m11815Q4 != tf6Var) {
                                    uy3Var = uy3Var2;
                                    obj = m11815Q4;
                                    av3 m11970a = h06.m11970a(m639r, unit, (PointerInputEventHandler) obj);
                                    c86 m2902a = c86.m2902a(TypeKt.getSmallTextStyle(), 0L, 0L, b22.f7394N, null, 0L, 0L, null, 16744443);
                                    long m9307f = dd0.m9307f(4284833895L);
                                    m11815Q = gp0Var.m11815Q();
                                    if (m11815Q != tf6Var) {
                                        i8 = 1;
                                        C2477ig c2477ig = new C2477ig(i8);
                                        c2477ig.f21557e = uy3Var;
                                        VarHandle.storeStoreFence();
                                        gp0Var.m11851o0(c2477ig);
                                        obj2 = c2477ig;
                                    } else {
                                        i8 = 1;
                                        obj2 = m11815Q;
                                    }
                                    gp0 gp0Var5 = gp0Var;
                                    h76.m12056e(m10555i, m11970a, m9307f, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, (Function1) obj2, m2902a, gp0Var5, 384, 12582912, 131064);
                                    gp0Var2 = gp0Var5;
                                    nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22709getHugeD9Ej5fM()));
                                    gp0Var2.m11854q(true);
                                    gp0Var2.m11854q(true);
                                    if (z4) {
                                        i7 = 0;
                                        gp0Var2.m11831e0(-341491560);
                                        gp0Var2.m11854q(false);
                                    } else {
                                        gp0Var2.m11831e0(-341766406);
                                        av3 m17272q = nx3.m17272q(fillElement, wk0.m20551c(0.7f, j), gf2Var);
                                        i7 = 0;
                                        qn3 m20769d2 = x40.m20769d(g26.f18678L, false);
                                        int hashCode4 = Long.hashCode(gp0Var2.f19555T);
                                        gj4 m11844l4 = gp0Var2.m11844l();
                                        av3 m1010d4 = AbstractC0308b.m1010d(gp0Var2, m17272q);
                                        gp0Var2.m11839i0();
                                        if (gp0Var2.f19554S) {
                                            gp0Var2.m11842k(function08);
                                        } else {
                                            gp0Var2.m11857r0();
                                        }
                                        ha4.m12129z(gp0Var2, m20769d2, function2);
                                        ha4.m12129z(gp0Var2, m11844l4, function22);
                                        db0.m9173w(hashCode4, gp0Var2, function23, gp0Var2, function1);
                                        ha4.m12129z(gp0Var2, m1010d4, function24);
                                        LoaderComponentsKt.m22746DefaultCircularLoaderd_3_b6Q(0L, 0L, 0.0f, gp0Var2, 0, 7);
                                        gp0Var2.m11854q(true);
                                        gp0Var2.m11854q(false);
                                    }
                                    gp0Var2.m11854q(true);
                                    function06 = function09;
                                    str3 = str4;
                                    z2 = z4;
                                    av3Var2 = av3Var4;
                                }
                            }
                            C3532ot c3532ot = new C3532ot();
                            uy3Var = uy3Var2;
                            c3532ot.f33930d = uy3Var;
                            c3532ot.f33931e = m10555i;
                            c3532ot.f33932i = rememberSafeUriHandler;
                            VarHandle.storeStoreFence();
                            gp0Var.m11851o0(c3532ot);
                            obj = c3532ot;
                            av3 m11970a2 = h06.m11970a(m639r, unit, (PointerInputEventHandler) obj);
                            c86 m2902a2 = c86.m2902a(TypeKt.getSmallTextStyle(), 0L, 0L, b22.f7394N, null, 0L, 0L, null, 16744443);
                            long m9307f2 = dd0.m9307f(4284833895L);
                            m11815Q = gp0Var.m11815Q();
                            if (m11815Q != tf6Var) {
                            }
                            gp0 gp0Var52 = gp0Var;
                            h76.m12056e(m10555i, m11970a2, m9307f2, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, (Function1) obj2, m2902a2, gp0Var52, 384, 12582912, 131064);
                            gp0Var2 = gp0Var52;
                            nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22709getHugeD9Ej5fM()));
                            gp0Var2.m11854q(true);
                            gp0Var2.m11854q(true);
                            if (z4) {
                            }
                            gp0Var2.m11854q(true);
                            function06 = function09;
                            str3 = str4;
                            z2 = z4;
                            av3Var2 = av3Var4;
                        } finally {
                        }
                    } finally {
                    }
                } else {
                    i7 = 0;
                    gp0Var2.m11820Y();
                    function06 = function05;
                }
                m11860u = gp0Var2.m11860u();
                if (m11860u != null) {
                    C3485nt c3485nt = new C3485nt(i7);
                    c3485nt.f32669i = av3Var2;
                    c3485nt.f32661B = str;
                    c3485nt.f32670v = z2;
                    c3485nt.f32662L = str3;
                    c3485nt.f32668e = function0;
                    c3485nt.f32663M = function02;
                    c3485nt.f32664N = function03;
                    c3485nt.f32665O = function04;
                    c3485nt.f32666P = function06;
                    c3485nt.f32671w = i;
                    c3485nt.f32660A = i2;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = c3485nt;
                    return;
                }
                return;
            }
            str3 = str2;
            if ((i & 24576) == 0) {
            }
            if ((196608 & i) == 0) {
            }
            if ((1572864 & i) == 0) {
            }
            if ((12582912 & i) == 0) {
            }
            i5 = i2 & y13.f42929j;
            if (i5 != 0) {
            }
            i6 = i3;
            if (gp0Var2.m11817V(i6 & 1, (i6 & 38347923) != 38347922)) {
            }
            m11860u = gp0Var2.m11860u();
            if (m11860u != null) {
            }
        }
        z2 = z;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        str3 = str2;
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if ((12582912 & i) == 0) {
        }
        i5 = i2 & y13.f42929j;
        if (i5 != 0) {
        }
        i6 = i3;
        if (gp0Var2.m11817V(i6 & 1, (i6 & 38347923) != 38347922)) {
        }
        m11860u = gp0Var2.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthComposable$lambda$2$0$0$2$0(uy3 uy3Var, k76 k76Var) {
        k76Var.getClass();
        uy3Var.setValue(k76Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthComposable$lambda$3(av3 av3Var, String str, boolean z, String str2, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, int i, int i2, yo0 yo0Var, int i3) {
        AuthComposable(av3Var, str, z, str2, function0, function02, function03, function04, function05, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void AuthComposablePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(2015280169);
        int i2 = 22;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            String versionName = SharedBuildConfig.INSTANCE.getVersionName();
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C3951zn(19);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C3951zn(20);
                gp0Var.m11851o0(m11815Q2);
            }
            Function0 function02 = (Function0) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new C3951zn(21);
                gp0Var.m11851o0(m11815Q3);
            }
            Function0 function03 = (Function0) m11815Q3;
            Object m11815Q4 = gp0Var.m11815Q();
            if (m11815Q4 == tf6Var) {
                m11815Q4 = new C3951zn(i2);
                gp0Var.m11851o0(m11815Q4);
            }
            Function0 function04 = (Function0) m11815Q4;
            Object m11815Q5 = gp0Var.m11815Q();
            if (m11815Q5 == tf6Var) {
                m11815Q5 = new C3951zn(23);
                gp0Var.m11851o0(m11815Q5);
            }
            AuthComposable(null, versionName, false, null, function0, function02, function03, function04, (Function0) m11815Q5, gp0Var, 115040256, 13);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(i2);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthComposablePreview$lambda$5(int i, yo0 yo0Var, int i2) {
        AuthComposablePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/composable/AuthSignInErrorComposableKt.java =====
package com.wispr.p010ui.auth.composable;

import androidx.compose.p001ui.semantics.AbstractC0443f;
import com.wispr.auth.AbstractC1719c;
import com.wispr.auth.AuthLinkFailureReason;
import com.wispr.design.components.AuthStatusAction;
import com.wispr.design.components.AuthStatusPanelKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.auth.AuthSessionState;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000.C2305f6;
import p000.C2429h4;
import p000.C3653ru;
import p000.C3693st;
import p000.C3730tt;
import p000.av3;
import p000.ec4;
import p000.gp0;
import p000.lg5;
import p000.ra0;
import p000.rg5;
import p000.t05;
import p000.tf6;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\n\u001a\u00020\u00072\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000e\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000f\u0010\u000b\"\u0018\u0010\u0014\u001a\u00020\u0011*\u00020\u00108AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/ui/auth/AuthSessionState$FailedInBrowser;", "state", "Lcom/wispr/design/components/AuthStatusAction;", "primaryAction", "secondaryAction", "Lav3;", "modifier", "", "AuthSignInErrorComposable", "(Lcom/wispr/ui/auth/AuthSessionState$FailedInBrowser;Lcom/wispr/design/components/AuthStatusAction;Lcom/wispr/design/components/AuthStatusAction;Lav3;Lyo0;II)V", "AuthSignInErrorPreview", "(Lcom/wispr/ui/auth/AuthSessionState$FailedInBrowser;Lyo0;I)V", "AuthSignInErrorMediumFontPreview", "(Lyo0;I)V", "AuthSignInErrorLargeFontPreview", "AuthSignInErrorPreviewContent", "Lcom/wispr/auth/AuthLinkFailureReason;", "", "getMessageRes", "(Lcom/wispr/auth/AuthLinkFailureReason;)I", "messageRes", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthSignInErrorComposableKt {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AuthLinkFailureReason.values().length];
            try {
                iArr[AuthLinkFailureReason.f11452i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AuthLinkFailureReason.f11453v.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AuthLinkFailureReason.f11454w.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AuthLinkFailureReason.f11444A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AuthLinkFailureReason.f11445B.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AuthLinkFailureReason.f11446L.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AuthLinkFailureReason.f11447M.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AuthLinkFailureReason.f11448N.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AuthSignInErrorComposable(AuthSessionState.FailedInBrowser failedInBrowser, AuthStatusAction authStatusAction, AuthStatusAction authStatusAction2, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        av3 av3Var3;
        t05 m11860u;
        failedInBrowser.getClass();
        authStatusAction.getClass();
        authStatusAction2.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1677834710);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(failedInBrowser) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(authStatusAction) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11832f(authStatusAction2) ? y13.f42929j : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var.m11832f(av3Var2) ? 2048 : 1024;
            int i5 = 1;
            if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
                gp0Var.m11820Y();
                av3Var3 = av3Var2;
            } else {
                av3Var3 = i4 != 0 ? xu3.f42743d : av3Var2;
                Object m11815Q = gp0Var.m11815Q();
                if (m11815Q == xo0.f42596a) {
                    m11815Q = new C3693st(3);
                    gp0Var.m11851o0(m11815Q);
                }
                int i6 = i3 << 9;
                AuthStatusPanelKt.AuthStatusScreen(xe4.m20883v(C1966R.string.auth_failed_title, new Object[]{xe4.m20884w(gp0Var, AuthWaitingComposableKt.getDisplayNameRes(failedInBrowser.getProvider()))}, gp0Var), lg5.m16097c(av3Var3, true, (Function1) m11815Q), xe4.m20884w(gp0Var, getMessageRes(failedInBrowser.getReason())), false, authStatusAction, authStatusAction2, gp0Var, (57344 & i6) | 3072 | (i6 & 458752), 0);
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C2429h4 c2429h4 = new C2429h4(i5);
                c2429h4.f20123v = failedInBrowser;
                c2429h4.f20124w = authStatusAction;
                c2429h4.f20118A = authStatusAction2;
                c2429h4.f20119B = av3Var3;
                c2429h4.f20121e = i;
                c2429h4.f20122i = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c2429h4;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        int i52 = 1;
        if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSignInErrorComposable$lambda$0$0(rg5 rg5Var) {
        rg5Var.getClass();
        AbstractC0443f.m1529i(rg5Var, 0);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSignInErrorComposable$lambda$1(AuthSessionState.FailedInBrowser failedInBrowser, AuthStatusAction authStatusAction, AuthStatusAction authStatusAction2, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        AuthSignInErrorComposable(failedInBrowser, authStatusAction, authStatusAction2, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void AuthSignInErrorLargeFontPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(724545372);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AuthSignInErrorPreviewContent(new AuthSessionState.FailedInBrowser(AbstractC1719c.e.f11905c, AuthLinkFailureReason.f11454w), gp0Var, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(24);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSignInErrorLargeFontPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AuthSignInErrorLargeFontPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AuthSignInErrorMediumFontPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(391662902);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AuthSignInErrorPreviewContent(new AuthSessionState.FailedInBrowser(AbstractC1719c.e.f11905c, AuthLinkFailureReason.f11454w), gp0Var, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(23);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSignInErrorMediumFontPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AuthSignInErrorMediumFontPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AuthSignInErrorPreview(AuthSessionState.FailedInBrowser failedInBrowser, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1690328392);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11832f(failedInBrowser) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 0;
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            AuthSignInErrorPreviewContent(failedInBrowser, gp0Var, i2 & 14);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3653ru c3653ru = new C3653ru(i3);
            c3653ru.f36824e = failedInBrowser;
            c3653ru.f36825i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3653ru;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSignInErrorPreview$lambda$0(AuthSessionState.FailedInBrowser failedInBrowser, int i, yo0 yo0Var, int i2) {
        AuthSignInErrorPreview(failedInBrowser, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AuthSignInErrorPreviewContent(AuthSessionState.FailedInBrowser failedInBrowser, yo0 yo0Var, int i) {
        int i2;
        AuthSessionState.FailedInBrowser failedInBrowser2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-740947423);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11832f(failedInBrowser) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 1;
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C3730tt(17);
                gp0Var.m11851o0(m11815Q);
            }
            AuthStatusAction authStatusAction = new AuthStatusAction("Try again", (Function0) m11815Q);
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C3730tt(18);
                gp0Var.m11851o0(m11815Q2);
            }
            failedInBrowser2 = failedInBrowser;
            AuthSignInErrorComposable(failedInBrowser2, authStatusAction, new AuthStatusAction("Use another sign-in method", (Function0) m11815Q2), null, gp0Var, (i2 & 14) | 432, 8);
        } else {
            failedInBrowser2 = failedInBrowser;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3653ru c3653ru = new C3653ru(i3);
            c3653ru.f36824e = failedInBrowser2;
            c3653ru.f36825i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3653ru;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSignInErrorPreviewContent$lambda$2(AuthSessionState.FailedInBrowser failedInBrowser, int i, yo0 yo0Var, int i2) {
        AuthSignInErrorPreviewContent(failedInBrowser, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final int getMessageRes(AuthLinkFailureReason authLinkFailureReason) {
        authLinkFailureReason.getClass();
        switch (WhenMappings.$EnumSwitchMapping$0[authLinkFailureReason.ordinal()]) {
            case 1:
                return C1966R.string.auth_failed_organization_selection_required;
            case 2:
                return C1966R.string.auth_failed_sso_required;
            case 3:
                return C1966R.string.auth_failed_sso_not_configured;
            case 4:
                return C1966R.string.auth_failed_access_denied;
            case 5:
                return C1966R.string.auth_failed_invalid_grant;
            case 6:
                return C1966R.string.auth_failed_server_error;
            case 7:
                return C1966R.string.auth_failed_email_unverified;
            case 8:
                return C1966R.string.auth_failed_unknown;
            default:
                ra0.m18540d();
                return 0;
        }
    }
}

// ===== FILE: com/wispr/p010ui/auth/composable/AuthWaitingComposableKt.java =====
package com.wispr.p010ui.auth.composable;

import com.wispr.auth.AbstractC1719c;
import com.wispr.design.components.AuthStatusAction;
import com.wispr.design.components.AuthStatusPanelKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.auth.AuthSessionState;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p000.C2256dv;
import p000.C2429h4;
import p000.C3883xu;
import p000.av3;
import p000.ec4;
import p000.gp0;
import p000.ra0;
import p000.t05;
import p000.tf6;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a9\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\f\u0010\u000b\u001a\u000f\u0010\r\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\r\u0010\u000b\u001a\u000f\u0010\u000e\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000e\u0010\u000b\u001a\u000f\u0010\u000f\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000f\u0010\u000b\u001a\u000f\u0010\u0010\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\u000b\u001a\u000f\u0010\u0011\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0011\u0010\u000b\"\u0018\u0010\u0016\u001a\u00020\u0013*\u00020\u00128AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/ui/auth/AuthSessionState$InBrowser;", "state", "Lav3;", "modifier", "Lcom/wispr/design/components/AuthStatusAction;", "primaryAction", "secondaryAction", "", "AuthWaitingComposable", "(Lcom/wispr/ui/auth/AuthSessionState$InBrowser;Lav3;Lcom/wispr/design/components/AuthStatusAction;Lcom/wispr/design/components/AuthStatusAction;Lyo0;II)V", "AuthWaitingGooglePreview", "(Lyo0;I)V", "AuthWaitingApplePreview", "AuthWaitingMicrosoftPreview", "AuthWaitingSsoPreview", "AuthWaitingResumedPreview", "AuthWaitingResumedSsoPreview", "AuthWaitingLargeFontPreview", "Lcom/wispr/auth/c;", "", "getDisplayNameRes", "(Lcom/wispr/auth/c;)I", "displayNameRes", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthWaitingComposableKt {
    private static final void AuthWaitingApplePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-307648514);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AuthSessionState.InBrowser inBrowser = new AuthSessionState.InBrowser(AbstractC1719c.a.f11902c, 0L, false, false, 12, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new C2256dv(3);
                gp0Var.m11851o0(m11815Q);
            }
            AuthWaitingComposable(inBrowser, null, null, new AuthStatusAction("Cancel", (Function0) m11815Q), gp0Var, 3078, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(13);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthWaitingApplePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        AuthWaitingApplePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AuthWaitingComposable(AuthSessionState.InBrowser inBrowser, av3 av3Var, AuthStatusAction authStatusAction, AuthStatusAction authStatusAction2, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        int i4;
        AuthStatusAction authStatusAction3;
        int i5;
        AuthStatusAction authStatusAction4;
        av3 av3Var3;
        t05 m11860u;
        String m20883v;
        String m20884w;
        inBrowser.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1812101761);
        int i6 = 2;
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(inBrowser) ? 4 : 2) | i;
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
                authStatusAction3 = authStatusAction;
                i3 |= gp0Var.m11832f(authStatusAction3) ? y13.f42929j : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    authStatusAction4 = authStatusAction2;
                    i3 |= gp0Var.m11832f(authStatusAction4) ? 2048 : 1024;
                    if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
                        gp0Var.m11820Y();
                        av3Var3 = av3Var2;
                    } else {
                        av3Var3 = i7 != 0 ? xu3.f42743d : av3Var2;
                        if (i4 != 0) {
                            authStatusAction3 = null;
                        }
                        AuthStatusAction authStatusAction5 = i5 != 0 ? null : authStatusAction4;
                        String m20884w2 = xe4.m20884w(gp0Var, getDisplayNameRes(inBrowser.getProvider()));
                        boolean z = !inBrowser.getResumedFromProcessDeath();
                        if (inBrowser.getResumedFromProcessDeath()) {
                            gp0Var.m11831e0(-879112543);
                            m20883v = xe4.m20884w(gp0Var, C1966R.string.auth_resume_title);
                            gp0Var.m11854q(false);
                        } else {
                            gp0Var.m11831e0(-879040654);
                            m20883v = xe4.m20883v(C1966R.string.auth_waiting_title, new Object[]{m20884w2}, gp0Var);
                            gp0Var.m11854q(false);
                        }
                        if (inBrowser.getResumedFromProcessDeath()) {
                            gp0Var.m11831e0(-878905711);
                            m20884w = xe4.m20883v(C1966R.string.auth_resume_message, new Object[]{m20884w2}, gp0Var);
                            gp0Var.m11854q(false);
                        } else {
                            gp0Var.m11831e0(-878818818);
                            m20884w = xe4.m20884w(gp0Var, C1966R.string.auth_waiting_message);
                            gp0Var.m11854q(false);
                        }
                        int i8 = i3 & 112;
                        int i9 = i3 << 6;
                        AuthStatusPanelKt.AuthStatusScreen(m20883v, av3Var3, m20884w, z, authStatusAction3, authStatusAction5, gp0Var, (i9 & 458752) | i8 | (57344 & i9), 0);
                        authStatusAction4 = authStatusAction5;
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u == null) {
                        C2429h4 c2429h4 = new C2429h4(i6);
                        c2429h4.f20123v = inBrowser;
                        c2429h4.f20124w = av3Var3;
                        c2429h4.f20118A = authStatusAction3;
                        c2429h4.f20119B = authStatusAction4;
                        c2429h4.f20121e = i;
                        c2429h4.f20122i = i2;
                        VarHandle.storeStoreFence();
                        m11860u.f38135d = c2429h4;
                        return;
                    }
                    return;
                }
                authStatusAction4 = authStatusAction2;
                if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                }
            }
            authStatusAction3 = authStatusAction;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            authStatusAction4 = authStatusAction2;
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
        authStatusAction3 = authStatusAction;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        authStatusAction4 = authStatusAction2;
        if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthWaitingComposable$lambda$0(AuthSessionState.InBrowser inBrowser, av3 av3Var, AuthStatusAction authStatusAction, AuthStatusAction authStatusAction2, int i, int i2, yo0 yo0Var, int i3) {
        AuthWaitingComposable(inBrowser, av3Var, authStatusAction, authStatusAction2, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void AuthWaitingGooglePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1137901525);
        int i2 = 0;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AuthSessionState.InBrowser inBrowser = new AuthSessionState.InBrowser(AbstractC1719c.d.f11904c, 0L, false, false, 12, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new C2256dv(i2);
                gp0Var.m11851o0(m11815Q);
            }
            AuthWaitingComposable(inBrowser, null, null, new AuthStatusAction("Cancel", (Function0) m11815Q), gp0Var, 3078, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(12);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthWaitingGooglePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        AuthWaitingGooglePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AuthWaitingLargeFontPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-960981426);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AuthSessionState.InBrowser inBrowser = new AuthSessionState.InBrowser(AbstractC1719c.d.f11904c, 0L, false, false, 12, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new C2256dv(2);
                gp0Var.m11851o0(m11815Q);
            }
            AuthWaitingComposable(inBrowser, null, null, new AuthStatusAction("Cancel", (Function0) m11815Q), gp0Var, 3078, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(11);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthWaitingLargeFontPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        AuthWaitingLargeFontPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AuthWaitingMicrosoftPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-260474094);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AuthSessionState.InBrowser inBrowser = new AuthSessionState.InBrowser(AbstractC1719c.e.f11905c, 0L, false, false, 12, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new C2256dv(7);
                gp0Var.m11851o0(m11815Q);
            }
            AuthWaitingComposable(inBrowser, null, null, new AuthStatusAction("Cancel", (Function0) m11815Q), gp0Var, 3078, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(9);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthWaitingMicrosoftPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        AuthWaitingMicrosoftPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AuthWaitingResumedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-468737861);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AuthSessionState.InBrowser inBrowser = new AuthSessionState.InBrowser(AbstractC1719c.d.f11904c, 0L, true, false, 8, null);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C2256dv(4);
                gp0Var.m11851o0(m11815Q);
            }
            AuthStatusAction authStatusAction = new AuthStatusAction("Try again", (Function0) m11815Q);
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C2256dv(5);
                gp0Var.m11851o0(m11815Q2);
            }
            AuthWaitingComposable(inBrowser, null, authStatusAction, new AuthStatusAction("Cancel", (Function0) m11815Q2), gp0Var, 3462, 2);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(14);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthWaitingResumedPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        AuthWaitingResumedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AuthWaitingResumedSsoPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1523119274);
        int i2 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AuthSessionState.InBrowser inBrowser = new AuthSessionState.InBrowser(AbstractC1719c.f.f11906c, 0L, true, false, 8, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new C2256dv(i2);
                gp0Var.m11851o0(m11815Q);
            }
            AuthWaitingComposable(inBrowser, null, null, new AuthStatusAction("Cancel", (Function0) m11815Q), gp0Var, 3078, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(10);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthWaitingResumedSsoPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        AuthWaitingResumedSsoPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AuthWaitingSsoPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1911253363);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AuthSessionState.InBrowser inBrowser = new AuthSessionState.InBrowser(AbstractC1719c.f.f11906c, 0L, false, false, 12, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new C2256dv(6);
                gp0Var.m11851o0(m11815Q);
            }
            AuthWaitingComposable(inBrowser, null, null, new AuthStatusAction("Cancel", (Function0) m11815Q), gp0Var, 3078, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(15);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthWaitingSsoPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        AuthWaitingSsoPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final int getDisplayNameRes(AbstractC1719c abstractC1719c) {
        abstractC1719c.getClass();
        if (Intrinsics.m14858c(abstractC1719c, AbstractC1719c.d.f11904c)) {
            return C1966R.string.auth_provider_google;
        }
        if (Intrinsics.m14858c(abstractC1719c, AbstractC1719c.a.f11902c)) {
            return C1966R.string.auth_provider_apple;
        }
        if (Intrinsics.m14858c(abstractC1719c, AbstractC1719c.e.f11905c)) {
            return C1966R.string.auth_provider_microsoft;
        }
        if (Intrinsics.m14858c(abstractC1719c, AbstractC1719c.f.f11906c)) {
            return C1966R.string.auth_provider_sso;
        }
        if (Intrinsics.m14858c(abstractC1719c, AbstractC1719c.c.f11903c)) {
            return C1966R.string.auth_provider_email;
        }
        ra0.m18540d();
        return 0;
    }
}

// ===== FILE: com/wispr/p010ui/auth/composable/ComposableSingletons$IpAllowlistBlockedComposableKt.java =====
package com.wispr.p010ui.auth.composable;

import androidx.compose.runtime.internal.C0303a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.gp0;
import p000.t70;
import p000.tf6;
import p000.xn0;
import p000.xo0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$IpAllowlistBlockedComposableKt {
    public static final ComposableSingletons$IpAllowlistBlockedComposableKt INSTANCE = new ComposableSingletons$IpAllowlistBlockedComposableKt();

    /* renamed from: lambda$-1167117004, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45001lambda$1167117004 = new C0303a(false, -1167117004, new xn0(18));

    /* renamed from: lambda$-1472071984, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45002lambda$1472071984 = new C0303a(false, -1472071984, new xn0(19));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1167117004$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new t70(18);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new t70(19);
                gp0Var.m11851o0(m11815Q2);
            }
            Function0 function02 = (Function0) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new t70(20);
                gp0Var.m11851o0(m11815Q3);
            }
            IpAllowlistBlockedComposableKt.IpAllowlistBlockedComposable(null, function0, function02, (Function0) m11815Q3, gp0Var, 3504, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1472071984$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new t70(21);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new t70(22);
                gp0Var.m11851o0(m11815Q2);
            }
            Function0 function02 = (Function0) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new t70(23);
                gp0Var.m11851o0(m11815Q3);
            }
            IpAllowlistBlockedComposableKt.IpAllowlistBlockedComposable(null, function0, function02, (Function0) m11815Q3, gp0Var, 3504, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1167117004$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22813getLambda$1167117004$ui() {
        return f45001lambda$1167117004;
    }

    /* renamed from: getLambda$-1472071984$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22814getLambda$1472071984$ui() {
        return f45002lambda$1472071984;
    }
}

// ===== FILE: com/wispr/p010ui/auth/composable/IpAllowlistBlockedComposableKt.java =====
package com.wispr.p010ui.auth.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.p010ui.C1966R;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C2429h4;
import p000.C2441hg;
import p000.a36;
import p000.av3;
import p000.b22;
import p000.c86;
import p000.db0;
import p000.ec4;
import p000.eh6;
import p000.fh6;
import p000.fl0;
import p000.g26;
import p000.gj4;
import p000.gl0;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.mu5;
import p000.nf4;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.sj2;
import p000.t05;
import p000.u26;
import p000.vo0;
import p000.x40;
import p000.xe4;
import p000.xp5;
import p000.xu3;
import p000.xz5;
import p000.y13;
import p000.yd5;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u001aC\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, m14736d2 = {"Lav3;", "modifier", "Lkotlin/Function0;", "", "onRetry", "onSignOut", "onBack", "IpAllowlistBlockedComposable", "(Lav3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "IpAllowlistBlockedComposableLightPreview", "(Lyo0;I)V", "IpAllowlistBlockedComposableDarkPreview", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class IpAllowlistBlockedComposableKt {
    public static final void IpAllowlistBlockedComposable(av3 av3Var, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        int i4;
        function0.getClass();
        function02.getClass();
        function03.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(81388076);
        int i5 = i2 & 1;
        int i6 = 4;
        if (i5 != 0) {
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
            i3 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11836h(function02) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var.m11836h(function03) ? 2048 : 1024;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 1171) != 1170)) {
            av3 av3Var3 = i5 != 0 ? xu3.f42743d : av3Var2;
            u26.m19698a(false, (i3 >> 6) & 112, function03, gp0Var, 1);
            yd5 m19690P = u26.m19690P(gp0Var);
            av3 then = av3Var3.then(AbstractC0119b.f2069c);
            long j = ((fl0) gp0Var.m11840j(gl0.f19464a)).f18187n;
            C2441hg c2441hg = new C2441hg(i6);
            c2441hg.f20535e = m19690P;
            c2441hg.f20537v = function0;
            c2441hg.f20536i = function02;
            VarHandle.storeStoreFence();
            i4 = 6;
            xz5.m21081a(then, null, j, 0L, 0.0f, 0.0f, null, i13.m12497E(-1043617423, c2441hg, gp0Var), gp0Var, 12582912, 122);
            av3Var2 = av3Var3;
        } else {
            i4 = 6;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2429h4 c2429h4 = new C2429h4(i4);
            c2429h4.f20123v = av3Var2;
            c2429h4.f20124w = function0;
            c2429h4.f20118A = function02;
            c2429h4.f20119B = function03;
            c2429h4.f20121e = i;
            c2429h4.f20122i = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2429h4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IpAllowlistBlockedComposable$lambda$0(yd5 yd5Var, Function0 function0, Function0 function02, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            FillElement fillElement = AbstractC0119b.f2069c;
            DpSize dpSize = DpSize.INSTANCE;
            av3 m19692R = u26.m19692R(qa7.m18208R(fillElement, dpSize.m22706getExtraLargeD9Ej5fM(), dpSize.m22710getLargeD9Ej5fM()), yd5Var, true, true);
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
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
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41613e, g26.f18687U, gp0Var, 54);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            xu3 xu3Var = xu3.f42743d;
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, xu3Var);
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
            av3 m639r = AbstractC0119b.m639r(xu3Var, 0.0f, 0.0f, 320.0f, 11);
            String m20884w = xe4.m20884w(gp0Var, C1966R.string.ip_allowlist_blocked_title);
            mu5 mu5Var = fh6.f18081a;
            c86 c86Var = ((eh6) gp0Var.m11840j(mu5Var)).f17022e;
            b22 b22Var = b22.f7394N;
            mu5 mu5Var2 = gl0.f19464a;
            h76.m12055d(m20884w, m639r, ((fl0) gp0Var.m11840j(mu5Var2)).f18188o, null, 0L, b22Var, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, c86Var, gp0Var, 1572912, 0, 129976);
            xp5.m20989u(dpSize, xu3Var, gp0Var);
            h76.m12055d(xe4.m20884w(gp0Var, C1966R.string.ip_allowlist_blocked_subtitle_generic), AbstractC0119b.m639r(xu3Var, 0.0f, 0.0f, 320.0f, 11), ((fl0) gp0Var.m11840j(mu5Var2)).f18192s, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, ((eh6) gp0Var.m11840j(mu5Var)).f17027j, gp0Var, 48, 0, 130040);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22706getExtraLargeD9Ej5fM()));
            ButtonComponentsKt.m22732AuthButtonNikODws(null, false, xe4.m20884w(gp0Var, C1966R.string.ip_allowlist_blocked_retry), 0L, 0L, 0L, 0L, null, function0, gp0Var, 0, 251);
            AbstractC2387g.m11501w(dpSize, xu3Var, gp0Var);
            ButtonComponentsKt.SecondaryAuthButton(null, false, xe4.m20884w(gp0Var, C1966R.string.ip_allowlist_blocked_sign_out), null, function02, gp0Var, 0, 11);
            gp0Var.m11854q(true);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IpAllowlistBlockedComposable$lambda$1(av3 av3Var, Function0 function0, Function0 function02, Function0 function03, int i, int i2, yo0 yo0Var, int i3) {
        IpAllowlistBlockedComposable(av3Var, function0, function02, function03, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void IpAllowlistBlockedComposableDarkPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-132066997);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ThemeKt.FlowAppTheme(true, false, ComposableSingletons$IpAllowlistBlockedComposableKt.INSTANCE.m22814getLambda$1472071984$ui(), gp0Var, 438, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(8);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IpAllowlistBlockedComposableDarkPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        IpAllowlistBlockedComposableDarkPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void IpAllowlistBlockedComposableLightPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1718331929);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ThemeKt.FlowAppTheme(false, false, ComposableSingletons$IpAllowlistBlockedComposableKt.INSTANCE.m22813getLambda$1167117004$ui(), gp0Var, 438, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(9);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IpAllowlistBlockedComposableLightPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        IpAllowlistBlockedComposableLightPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}
