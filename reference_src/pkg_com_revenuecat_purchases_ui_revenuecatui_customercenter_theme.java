// Package bundle: com.revenuecat.purchases.ui.revenuecatui.customercenter.theme (3 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.theme.CustomerCenterPreviewThemeKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.theme;

public final class CustomerCenterPreviewThemeKt {
    private static final fl0 DarkColorScheme;
    private static final fl0 LightColorScheme;

    static <clinit>() {
        dd0.f(4279199743L, v1);
        dd0.f(4293981433L, v1);
        dd0.f(4280229663L, v1);
        dd0.f(4294967295L, v7);
        dd0.f(4280229663L, v1);
        gl0.g(dd0.f(..), v3, wk0.f, v5, dd0.f(..), v7, dd0.f(..), v9, dd0.f(..), v11, dd0.f(..), v13, 0xFFFE1FFC);
        LightColorScheme = gl0.g(..);
        dd0.f(4286695300L, v1);
        dd0.f(4280953386L, v1);
        dd0.f(4292927712L, v1);
        dd0.f(4279374354L, v7);
        dd0.f(4292927712L, v1);
        gl0.c(dd0.f(..), v3, wk0.b, v5, dd0.f(..), v7, dd0.f(..), v9, dd0.f(..), v11, dd0.f(..), v13, 0xFFFE1FFC);
        DarkColorScheme = gl0.c(..);
        return;
    }

    public static final void CustomerCenterPreviewTheme(Function2 p0, yo0 p1, int p2) {
        p0.getClass();
        p1.g0(482903071);
        if (if-nez(482903071)) goto L_1c;
        p1.h(p0);
        if (if-eqz(gp0.h(..))) goto L_19;
      L_19:
      L_1a:
      L_1c:
      L_1d:
        if (if-ne(v1, 2)) goto L_2d;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_28;
      L_28:
        p1.Y();
      L_2d:
        ls2.z(p1);
        if (if-eqz(ls2.z(..))) goto L_36;
      L_36:
      L_38:
        p1.j(g.f);
        p1.e0(-1492930134);
        gp0.j(..).isInEditMode();
        if (if-nez(View.isInEditMode(..))) goto L_76;
        p1.e0(-1492928745);
        p1.h(gp0.j(..));
        p1.g(ls2.z(..));
        p1.Q();
        if (if-nez(gp0.h(..))) goto L_66;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_6e;
      L_66:
        new CustomerCenterPreviewThemeKt$CustomerCenterPreviewTheme$1$1(gp0.j(..), ls2.z(..));
        p1.o0(new CustomerCenterPreviewThemeKt$CustomerCenterPreviewTheme$1$1(..));
      L_6e:
        p1.q(0);
        tj1.h(new CustomerCenterPreviewThemeKt$CustomerCenterPreviewTheme$1$1(..), p1);
      L_76:
        p1.q(0);
        dn3.b(CustomerCenterPreviewThemeKt.LightColorScheme, 0, 0, p0, p1, 0, 6);
      L_85:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_92;
        new CustomerCenterPreviewThemeKt$CustomerCenterPreviewTheme$2(p0, p2);
        d = new CustomerCenterPreviewThemeKt$CustomerCenterPreviewTheme$2(..);
      L_92:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.theme.CustomerCenterPreviewThemeKt$CustomerCenterPreviewTheme$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.theme;

final class CustomerCenterPreviewThemeKt$CustomerCenterPreviewTheme$1$1 extends Lambda {
    final boolean $isDarkTheme;
    final View $view;

    public CustomerCenterPreviewThemeKt$CustomerCenterPreviewTheme$1$1(View p0, boolean p1) {
        $view = p0;
        $isDarkTheme = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CustomerCenterPreviewThemeKt$CustomerCenterPreviewTheme$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $view.getContext();
        View.getContext(..).getClass();
        View.getContext(..).getWindow();
        new cu2($view, Activity.getWindow(..));
        new cu2(..).C($isDarkTheme);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.theme.CustomerCenterPreviewThemeKt$CustomerCenterPreviewTheme$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.theme;

final class CustomerCenterPreviewThemeKt$CustomerCenterPreviewTheme$2 extends Lambda {
    final int $$changed;
    final Function2 $content;

    public CustomerCenterPreviewThemeKt$CustomerCenterPreviewTheme$2(Function2 p0, int p1) {
        $content = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CustomerCenterPreviewThemeKt$CustomerCenterPreviewTheme$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme($content, p0, ec4.S(..));
        return;
    }

}

