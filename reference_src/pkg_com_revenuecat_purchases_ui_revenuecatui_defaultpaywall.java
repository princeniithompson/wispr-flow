// Package bundle: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall (41 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallPreviewOverrides
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

public final class DefaultPaywallPreviewOverrides {
    public static final int $stable = 8;
    private final Bitmap appIconBitmap;
    private final String appName;
    private final Boolean isDebugBuild;
    private final List prominentColors;

    public DefaultPaywallPreviewOverrides() {
        new DefaultPaywallPreviewOverrides(0, 0, 0, 0, 15, 0);
        return;
    }

    public DefaultPaywallPreviewOverrides(String p0, Bitmap p1, List p2, Boolean p3) {
        new Object();
        appName = p0;
        appIconBitmap = p1;
        prominentColors = p2;
        isDebugBuild = p3;
        return;
    }

    public DefaultPaywallPreviewOverrides(String p0, Bitmap p1, List p2, Boolean p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_b;
      L_b:
        if (if-eqz(p5)) goto L_10;
      L_10:
        if (if-eqz(p4)) goto L_15;
      L_15:
        new DefaultPaywallPreviewOverrides(0, 0, 0, 0);
        return;
    }

    public static DefaultPaywallPreviewOverrides copy$default(DefaultPaywallPreviewOverrides p0, String p1, Bitmap p2, List p3, Boolean p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(appName, appIconBitmap, prominentColors, isDebugBuild);
        return DefaultPaywallPreviewOverrides.copy(..);
    }

    public final String component1() {
        return appName;
    }

    public final Bitmap component2() {
        return appIconBitmap;
    }

    public final List component3() {
        return prominentColors;
    }

    public final Boolean component4() {
        return isDebugBuild;
    }

    public final DefaultPaywallPreviewOverrides copy(String p0, Bitmap p1, List p2, Boolean p3) {
        new DefaultPaywallPreviewOverrides(p0, p1, p2, p3);
        return new DefaultPaywallPreviewOverrides(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(appName, appName);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(appIconBitmap, appIconBitmap);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(prominentColors, prominentColors);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(isDebugBuild, isDebugBuild);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        return 1;
    }

    public final Bitmap getAppIconBitmap() {
        return appIconBitmap;
    }

    public final String getAppName() {
        return appName;
    }

    public final List getProminentColors() {
        return prominentColors;
    }

    public int hashCode() {
        if (if-nez(appName)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(appIconBitmap)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(prominentColors)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(isDebugBuild)) goto L_2c;
      L_2c:
        isDebugBuild.hashCode();
      L_30:
        return String.hashCode(..);
    }

    public final Boolean isDebugBuild() {
        return isDebugBuild;
    }

    public String toString() {
        new StringBuilder("DefaultPaywallPreviewOverrides(appName=");
        new StringBuilder(..).append(appName);
        new StringBuilder(..).append(", appIconBitmap=");
        new StringBuilder(..).append(appIconBitmap);
        new StringBuilder(..).append(", prominentColors=");
        new StringBuilder(..).append(prominentColors);
        new StringBuilder(..).append(", isDebugBuild=");
        new StringBuilder(..).append(isDebugBuild);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallPreviewsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

public final class DefaultPaywallPreviewsKt {
    private static final List previewPackages;

    static <clinit>() {
        TestData$Packages.INSTANCE.getAnnual();
        TestData$Packages.INSTANCE.getMonthly();
        b.j(v0);
        ok0.p(b.j(..), 10);
        new ArrayList(ok0.p(..));
        b.j(..).iterator();
      L_21:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5c;
        Iterable.iterator(..).next();
        Iterator.next(..).getProduct();
        Package.getProduct(..).getName();
        Iterator.next(..).getProduct();
        Package.getProduct(..).getName();
        new ProcessedLocalizedConfiguration(StoreProduct.getName(..), 0, "Continue", 0, 0, 0, 0, 0, StoreProduct.getName(..), 0, 0, 0, 1024, 0);
        new TemplateConfiguration$PackageInfo(Iterator.next(..), new ProcessedLocalizedConfiguration(..), 0);
        new ArrayList(..).add(new TemplateConfiguration$PackageInfo(..));
      L_5c:
        previewPackages = new ArrayList(..);
        return;
    }

    private static final void DefaultPaywallBlueGreenPreview(yo0 p0, int p1) {
        p0.g0(657651692);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        DualColorImageGenerator.INSTANCE.getBlueGreen();
        DefaultPaywallPreviewsKt.DefaultPaywallPreview(DualColorImageGenerator.getBlueGreen(..), 0, p0, 48);
      L_21:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_2e;
        new DefaultPaywallPreviewsKt$DefaultPaywallBlueGreenPreview$1(p1);
        d = new DefaultPaywallPreviewsKt$DefaultPaywallBlueGreenPreview$1(..);
      L_2e:
        return;
    }

    private static final void DefaultPaywallPreview(DualColorImageGenerator$PreviewAppIcon p0, PaywallWarning p1, yo0 p2, int p3) {
        p2.g0(1946056999);
        if (if-nez(1946056999)) goto L_1f;
        p2.h(p0);
        if (if-eqz(gp0.h(..))) goto L_1c;
      L_1c:
      L_1d:
      L_1f:
      L_20:
        if (if-nez(v4)) goto L_30;
        p2.f(p1);
        if (if-eqz(gp0.f(..))) goto L_2d;
      L_2d:
      L_2f:
      L_30:
        if (if-ne(p3, 18)) goto L_41;
        p2.F();
        if (if-nez(gp0.F(..))) goto L_3d;
      L_3d:
        p2.Y();
      L_41:
        ls2.z(p2);
        if (if-eqz(ls2.z(..))) goto L_5a;
        gl0.c(0L, v9, 0L, v11, 0L, v13, 0L, v15, 0L, v17, 0L, v19, -1);
      L_5a:
        gl0.g(0L, v9, 0L, v11, 0L, v13, 0L, v15, 0L, v17, 0L, v19, -1);
      L_5e:
        new DefaultPaywallPreviewsKt$DefaultPaywallPreview$1(p1, p0);
        i13.E(2020893435, new DefaultPaywallPreviewsKt$DefaultPaywallPreview$1(..), p2);
        dn3.b(gl0.g(..), 0, 0, i13.E(..), p2, 3072, 6);
      L_72:
        p2.u();
        if (if-eqz(gp0.u(..))) goto L_7f;
        new DefaultPaywallPreviewsKt$DefaultPaywallPreview$2(p0, p1, p3);
        d = new DefaultPaywallPreviewsKt$DefaultPaywallPreview$2(..);
      L_7f:
        return;
    }

    private static final void DefaultPaywallPurpleOrangePreview(yo0 p0, int p1) {
        p0.g0(361581643);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        DualColorImageGenerator.INSTANCE.getPurpleOrange();
        DefaultPaywallPreviewsKt.DefaultPaywallPreview(DualColorImageGenerator.getPurpleOrange(..), 0, p0, 48);
      L_21:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_2e;
        new DefaultPaywallPreviewsKt$DefaultPaywallPurpleOrangePreview$1(p1);
        d = new DefaultPaywallPreviewsKt$DefaultPaywallPurpleOrangePreview$1(..);
      L_2e:
        return;
    }

    private static final void DefaultPaywallRedGreenPreview(yo0 p0, int p1) {
        p0.g0(-848283725);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        DualColorImageGenerator.INSTANCE.getRedGreen();
        DefaultPaywallPreviewsKt.DefaultPaywallPreview(DualColorImageGenerator.getRedGreen(..), 0, p0, 48);
      L_21:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_2e;
        new DefaultPaywallPreviewsKt$DefaultPaywallRedGreenPreview$1(p1);
        d = new DefaultPaywallPreviewsKt$DefaultPaywallRedGreenPreview$1(..);
      L_2e:
        return;
    }

    private static final void DefaultPaywallWarningLocalizationPreview(yo0 p0, int p1) {
        p0.g0(-197693384);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        DualColorImageGenerator.INSTANCE.getRedGreen();
        DefaultPaywallPreviewsKt.DefaultPaywallPreview(DualColorImageGenerator.getRedGreen(..), PaywallWarning$MissingLocalization.INSTANCE, p0, 48);
      L_22:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_2f;
        new DefaultPaywallPreviewsKt$DefaultPaywallWarningLocalizationPreview$1(p1);
        d = new DefaultPaywallPreviewsKt$DefaultPaywallWarningLocalizationPreview$1(..);
      L_2f:
        return;
    }

    private static final void DefaultPaywallWarningNoPaywallPreview(yo0 p0, int p1) {
        p0.g0(-684325386);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        DualColorImageGenerator.INSTANCE.getPurpleOrange();
        new PaywallWarning$NoPaywall("WAT");
        DefaultPaywallPreviewsKt.DefaultPaywallPreview(DualColorImageGenerator.getPurpleOrange(..), new PaywallWarning$NoPaywall(..), p0, 0);
      L_26:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_33;
        new DefaultPaywallPreviewsKt$DefaultPaywallWarningNoPaywallPreview$1(p1);
        d = new DefaultPaywallPreviewsKt$DefaultPaywallWarningNoPaywallPreview$1(..);
      L_33:
        return;
    }

    public static final void access$DefaultPaywallBlueGreenPreview(yo0 p0, int p1) {
        DefaultPaywallPreviewsKt.DefaultPaywallBlueGreenPreview(p0, p1);
        return;
    }

    public static final void access$DefaultPaywallPreview(DualColorImageGenerator$PreviewAppIcon p0, PaywallWarning p1, yo0 p2, int p3) {
        DefaultPaywallPreviewsKt.DefaultPaywallPreview(p0, p1, p2, p3);
        return;
    }

    public static final void access$DefaultPaywallPurpleOrangePreview(yo0 p0, int p1) {
        DefaultPaywallPreviewsKt.DefaultPaywallPurpleOrangePreview(p0, p1);
        return;
    }

    public static final void access$DefaultPaywallRedGreenPreview(yo0 p0, int p1) {
        DefaultPaywallPreviewsKt.DefaultPaywallRedGreenPreview(p0, p1);
        return;
    }

    public static final void access$DefaultPaywallWarningLocalizationPreview(yo0 p0, int p1) {
        DefaultPaywallPreviewsKt.DefaultPaywallWarningLocalizationPreview(p0, p1);
        return;
    }

    public static final void access$DefaultPaywallWarningNoPaywallPreview(yo0 p0, int p1) {
        DefaultPaywallPreviewsKt.DefaultPaywallWarningNoPaywallPreview(p0, p1);
        return;
    }

    public static final List access$getPreviewPackages$p() {
        return DefaultPaywallPreviewsKt.previewPackages;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

public final class DefaultPaywallViewKt {
    private static final long RevenueCatBrandRed;

    static <clinit>() {
        dd0.f(4294071387L, v1);
        RevenueCatBrandRed = dd0.f(..);
        return;
    }

    private static final void AppIconSection-cf5BqRc(Bitmap p0, String p1, long p2, av3 p3, yo0 p4, int p5, int p6) {
        p4.g0(897617685);
        if (if-eqz(897617685)) goto L_17;
      L_17:
        if (if-nez(897617685)) goto L_26;
        p4.h(p0);
        if (if-eqz(gp0.h(..))) goto L_23;
      L_23:
      L_24:
      L_26:
      L_27:
        if (if-eqz(v7)) goto L_30;
      L_2d:
      L_30:
        if (if-nez(p1)) goto L_2d;
        p4.f(p1);
        if (if-eqz(gp0.f(..))) goto L_3f;
      L_3f:
      L_41:
      L_42:
        if (if-eqz(16)) goto L_49;
      L_49:
        if (if-nez(16)) goto L_59;
        p4.e(p2, v4);
        if (if-eqz(gp0.e(..))) goto L_56;
      L_56:
      L_58:
      L_59:
        if (if-eqz(128)) goto L_62;
      L_5f:
      L_62:
        if (if-nez(p3)) goto L_5f;
        p4.f(p3);
        if (if-eqz(gp0.f(..))) goto L_71;
      L_71:
      L_73:
      L_74:
        if (if-ne(1024, 1170)) goto L_88;
        p4.F();
        if (if-nez(gp0.F(..))) goto L_81;
      L_81:
        p4.Y();
      L_88:
        if (if-eqz(128)) goto L_8e;
      L_8e:
      L_8f:
        wo.g(16.0f);
        ol0.a(wo.g(..), g26.U, p4, 54);
        np3.F(p4);
        p4.l();
        b.d(p4, p3);
        Object.getClass();
        p4.i0();
        if (if-eqz(S)) goto L_bb;
        p4.k(d.b);
      L_bb:
        p4.r0();
      L_be:
        ha4.z(p4, ol0.a(..), d.g);
        ha4.z(p4, gp0.l(..), d.f);
        if (if-nez(S)) goto L_df;
        p4.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_e4;
      L_df:
      L_e1:
        g.s(np3.F(..), p4, np3.F(..), d.j);
      L_e4:
        ha4.z(p4, b.d(..), d.d);
        p4.e0(79062105);
        if (if-nez(p0)) goto L_f6;
      L_f6:
        b.o(xu3.d, 120.0f);
        f95.b(31.0f);
        wk0.c(1045220557, 0, v4);
        wk0.c(1045220557, 0, v4);
        tf4.I(b.o(..), 6.0f, f95.b(..), wk0.c(..), v21, wk0.c(..), v23, 4);
        x40.d(g26.v, 0);
        np3.F(p4);
        p4.l();
        b.d(p4, tf4.I(..));
        p4.i0();
        if (if-eqz(S)) goto L_134;
        p4.k(d.b);
      L_134:
        p4.r0();
      L_137:
        ha4.z(p4, x40.d(..), d.g);
        ha4.z(p4, gp0.l(..), d.f);
        if (if-nez(S)) goto L_14f;
        p4.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_152;
      L_14f:
        g.s(np3.F(..), p4, np3.F(..), d.j);
      L_152:
        ha4.z(p4, b.d(..), 1);
        new ee(p0);
        ku0.a.getClass();
        f95.b(31.0f);
        nx3.w(b.c, f95.b(..));
        o40.f(new ee(..), "App Icon", nx3.w(..), p4, 24624);
        p4.q(1);
      L_175:
        p4.q(0);
        p4.j(fh6.a);
        p4.j(gl0.a);
        qa7.S(xu3.d, 16.0f, 0, 2);
        a36.a(3);
        h76.b(p1, qa7.S(..), q, 3, 0L, 16.0f, b22.O, 0L, d.b, a36.a(..), 0L, 6.0f, 0, 0, 0, 0);
        p4.q(1);
      L_1cb:
        p4.u();
        if (if-eqz(gp0.u(..))) goto L_1de;
        new DefaultPaywallViewKt$AppIconSection$2(p0, p1, p2, q, p3, p5, p6);
        d = new DefaultPaywallViewKt$AppIconSection$2(..);
      L_1de:
        return;
    }

    private static final void DefaultPaywallFooter-ZkgLGzA(Function0 p0, Function0 p1, boolean p2, long p3, long p4, yo0 p5, int p6) {
        p5.g0(-1968152504);
        if (if-nez(-1968152504)) goto L_1d;
        p5.h(p0);
        if (if-eqz(gp0.h(..))) goto L_1a;
      L_1a:
      L_1b:
      L_1d:
      L_1e:
        if (if-nez(v1)) goto L_30;
        p5.h(p1);
        if (if-eqz(gp0.h(..))) goto L_2d;
      L_2d:
      L_2f:
      L_30:
        if (if-nez(16)) goto L_42;
        p5.g(p2);
        if (if-eqz(gp0.g(..))) goto L_3f;
      L_3f:
      L_41:
      L_42:
        if (if-nez(128)) goto L_55;
        p5.e(p3, v2);
        if (if-eqz(gp0.e(..))) goto L_51;
      L_51:
      L_53:
      L_55:
      L_57:
        if (if-nez(1024)) goto L_69;
        p5.e(p4, v13);
        if (if-eqz(gp0.e(..))) goto L_66;
      L_66:
      L_68:
      L_69:
        if (if-ne(p6, 9362)) goto L_7c;
        p5.F();
        if (if-nez(gp0.F(..))) goto L_77;
      L_77:
        p5.Y();
      L_7c:
        b.e(xu3.d, 1.0f);
        p5.j(gl0.a);
        wk0.c(1064514355, p, gl0.a);
        nx3.q(b.e(..), wk0.c(..), gl0.a, np3.O);
        x40.d(g26.L, 0);
        np3.F(p5);
        p5.l();
        b.d(p5, nx3.q(..));
        Object.getClass();
        p5.i0();
        if (if-eqz(S)) goto L_c2;
        p5.k(d.b);
      L_c2:
        p5.r0();
      L_c5:
        ha4.z(p5, x40.d(..), d.g);
        ha4.z(p5, gp0.l(..), d.f);
        if (if-nez(S)) goto L_e3;
        p5.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_e6;
      L_e3:
        g.s(np3.F(..), p5, np3.F(..), d.j);
      L_e6:
        ha4.z(p5, b.d(..), d.d);
        ReadableContentWidth.INSTANCE.getDp-D9Ej5fM();
        b.t(xu3.d, 0, ReadableContentWidth.getDp-D9Ej5fM(..), 1);
        b.e(b.t(..), 1.0f);
        p.a();
        new qm6(22);
        db7.c0(b.e(..), p.a(..), new qm6(..));
        qa7.Q(db7.c0(..), 16.0f);
        ol0.a(wo.c, g26.U, p5, 48);
        np3.F(p5);
        p5.l();
        b.d(p5, qa7.Q(..));
        p5.i0();
        if (if-eqz(S)) goto L_133;
        p5.k(d.b);
      L_133:
        p5.r0();
      L_136:
        ha4.z(p5, ol0.a(..), d.g);
        ha4.z(p5, gp0.l(..), d.f);
        if (if-nez(S)) goto L_14e;
        p5.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_151;
      L_14e:
        g.s(np3.F(..), p5, np3.F(..), d.j);
      L_151:
        ha4.z(p5, b.d(..), d.d);
        i80.a(p3, Intrinsics.c(..), p4, d.j, p5, 12);
        b.t(xu3.d, 0, 480.0f, 1);
        b.e(b.t(..), 1.0f);
        b.g(b.e(..), 52.0f);
        ComposableSingletons$DefaultPaywallViewKt.getLambda-2$revenuecatui_defaultsRelease();
        b.a(p0, b.g(..), p2, 0, i80.a(..), 0, 0, 0, ComposableSingletons$DefaultPaywallViewKt.getLambda-2$revenuecatui_defaultsRelease(..), p5, v19, 488);
        b.g(xu3.d, 8.0f);
        nf4.b(p5, b.g(..));
        p5.j(gl0.a);
        p5.j(gl0.a);
        i80.d(gp0.j(..));
        i80.d(..).a(wk0.m, b.g(..), q, 0, wk0.m, 0, wk0.m, 0);
        ComposableSingletons$DefaultPaywallViewKt.getLambda-3$revenuecatui_defaultsRelease();
        b.i(p1, 0, 0, 0, o70.a(..), 0, ComposableSingletons$DefaultPaywallViewKt.getLambda-3$revenuecatui_defaultsRelease(..), p5, ComposableSingletons$DefaultPaywallViewKt.getLambda-2$revenuecatui_defaultsRelease(..), 494);
        p5.q(1);
        p5.q(1);
      L_1d8:
        p5.u();
        if (if-eqz(gp0.u(..))) goto L_1f1;
        new DefaultPaywallViewKt$DefaultPaywallFooter$2(p0, p1, p2, p3, 8.0f, p4, p6, p6);
        d = new DefaultPaywallViewKt$DefaultPaywallFooter$2(..);
      L_1f1:
        return;
    }

    public static final void DefaultPaywallView(List p0, TemplateConfiguration$PackageInfo p1, PaywallWarning p2, Function1 p3, Function0 p4, Function0 p5, av3 p6, DefaultPaywallPreviewOverrides p7, yo0 p8, int p9, int p10) {
        p0.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p8.g0(-145140846);
        if (if-eqz(-145140846)) goto L_23;
      L_23:
        if (if-nez(-145140846)) goto L_34;
        p8.h(p0);
        if (if-eqz(gp0.h(..))) goto L_31;
      L_31:
      L_32:
      L_34:
      L_35:
        if (if-eqz(v3)) goto L_3e;
      L_3e:
        if (if-nez(v3)) goto L_50;
        p8.f(p1);
        if (if-eqz(gp0.f(..))) goto L_4d;
      L_4d:
      L_4f:
      L_50:
        if (if-eqz(16)) goto L_59;
      L_56:
      L_59:
        if (if-nez(p2)) goto L_56;
        p8.f(p2);
        if (if-eqz(gp0.f(..))) goto L_68;
      L_68:
      L_6a:
      L_6b:
        if (if-eqz(128)) goto L_74;
      L_71:
      L_74:
        if (if-nez(p3)) goto L_71;
        p8.h(p3);
        if (if-eqz(gp0.h(..))) goto L_83;
      L_83:
      L_85:
      L_86:
        if (if-eqz(1024)) goto L_8f;
      L_8c:
      L_8f:
        if (if-nez(p4)) goto L_8c;
        p8.h(p4);
        if (if-eqz(gp0.h(..))) goto L_9e;
      L_9e:
      L_a0:
      L_a1:
        if (if-eqz(8192)) goto L_ab;
      L_a8:
      L_ab:
        if (if-nez(p5)) goto L_a8;
        p8.h(p5);
        if (if-eqz(gp0.h(..))) goto L_ba;
      L_ba:
      L_bc:
      L_bd:
        if (if-eqz(0x10000)) goto L_c7;
      L_c4:
      L_c7:
        if (if-nez(p6)) goto L_c4;
        p8.f(p6);
        if (if-eqz(gp0.f(..))) goto L_d5;
      L_d5:
      L_d7:
      L_d8:
        if (if-eqz(0x80000)) goto L_e2;
      L_df:
      L_e2:
        if (if-nez(p7)) goto L_df;
        p8.h(p7);
        if (if-eqz(gp0.h(..))) goto L_f0;
      L_f0:
      L_f2:
      L_f3:
        if (if-ne(p9, 4793490)) goto L_10a;
        p8.F();
        if (if-nez(gp0.F(..))) goto L_103;
      L_103:
        p8.Y();
      L_10a:
        if (if-eqz(p6)) goto L_10f;
      L_10f:
        if (if-eqz(0x80000)) goto L_113;
      L_113:
      L_114:
        p8.j(g.b);
        ls2.z(p8);
        if (if-eqz(p7)) goto L_129;
        p7.isDebugBuild();
      L_126:
      L_129:
      L_12b:
        p8.e0(-332621739);
        if (if-nez(0)) goto L_160;
        p8.e0(-332620685);
        p8.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_155;
        gp0.j(..).getApplicationInfo();
        if (if-eqz(flags)) goto L_14d;
      L_14d:
      L_14e:
        Boolean.valueOf(0);
        p8.o0(Boolean.valueOf(..));
      L_155:
        Boolean.valueOf(..).booleanValue();
        p8.q(0);
      L_160:
        Boolean.booleanValue(..).booleanValue();
      L_165:
        p8.q(0);
        if (if-eqz(p7)) goto L_171;
        p7.getAppName();
      L_171:
      L_173:
        p8.e0(-332616071);
        if (if-nez(0)) goto L_19b;
        p8.e0(-332615172);
        p8.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_190;
        AppStyleExtractor.INSTANCE.getAppName(gp0.j(..));
        p8.o0(AppStyleExtractor.getAppName(..));
      L_190:
        p8.q(0);
      L_198:
      L_19b:
      L_19d:
        sx2.g(-332612730, p8, 0);
        if (if-ne(sx2.g(..), xo0.a)) goto L_1b5;
        if (if-eqz(p7)) goto L_1ad;
        p7.getAppIconBitmap();
      L_1ad:
      L_1ae:
        h.g(0);
        p8.o0(h.g(..));
      L_1b5:
        p8.q(0);
        if (if-eqz(p7)) goto L_1c3;
        p7.getProminentColors();
      L_1c3:
      L_1c4:
        DefaultPaywallViewKt.DefaultPaywallView$lambda$3(h.g(..));
        p8.e0(-332606687);
        p8.f(DefaultPaywallViewKt.DefaultPaywallView$lambda$3(..));
        p8.f(0);
        p8.Q();
        if (if-nez(gp0.f(..))) goto L_1df;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1ec;
      L_1df:
        if (if-nez(0)) goto L_1e4;
      L_1e4:
      L_1e5:
        h.g(0);
        p8.o0(h.g(..));
      L_1ec:
        p8.q(0);
        DefaultPaywallViewKt.DefaultPaywallView$lambda$3(h.g(..));
        p8.e0(-332600662);
        p8.h(0);
        p8.f(h.g(..));
        p8.h(gp0.j(..));
        p8.Q();
        if (if-nez(gp0.h(..))) goto L_220;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_217;
      L_217:
      L_220:
        new DefaultPaywallViewKt$DefaultPaywallView$1$1(0, h.g(..), h.g(..), gp0.j(..), 0);
        p8.o0(new DefaultPaywallViewKt$DefaultPaywallView$1$1(..));
      L_236:
        p8.q(0);
        tj1.f(DefaultPaywallViewKt.DefaultPaywallView$lambda$3(..), 0, new DefaultPaywallViewKt$DefaultPaywallView$1$1(..), p8);
        if (if-eqz(Boolean.booleanValue(..))) goto L_244;
      L_244:
      L_246:
        if (if-eqz(0)) goto L_24a;
      L_24a:
      L_24b:
        DefaultPaywallViewKt.DefaultPaywallView$lambda$6(h.g(..));
        List.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_26a;
        p8.e0(-1720073337);
        p8.j(gl0.a);
        p8.q(0);
      L_26a:
        p8.e0(-1720010872);
        DefaultPaywallViewKt.DefaultPaywallView$lambda$6(h.g(..));
        if (if-eqz(ls2.z(..))) goto L_279;
      L_279:
      L_27b:
        ColorComputationHelpersKt.selectColorWithBestContrast-4WTKRHQ(DefaultPaywallViewKt.DefaultPaywallView$lambda$6(..), wk0.f, 0);
        if (if-nez(ColorComputationHelpersKt.selectColorWithBestContrast-4WTKRHQ(..))) goto L_28d;
        p8.j(gl0.a);
      L_28b:
      L_28d:
      L_290:
        p8.q(0);
      L_293:
        if (if-eqz(0)) goto L_298;
      L_298:
      L_299:
        p8.e0(-332565442);
        if (if-eqz(0)) goto L_2a7;
      L_2a3:
      L_2a7:
        DefaultPaywallViewKt.DefaultPaywallView$lambda$6(h.g(..));
        if (if-eqz(ls2.z(..))) goto L_2b0;
      L_2b0:
      L_2b2:
        wk0.a(wk0.f, Boolean.booleanValue(..));
        a.c(wk0.a(..));
        CollectionsKt.Z(a.c(..), DefaultPaywallViewKt.DefaultPaywallView$lambda$6(..));
        ColorComputationHelpersKt.selectColorWithBestContrast-4WTKRHQ(CollectionsKt.Z(..), wk0.f, 0);
        if (if-nez(ColorComputationHelpersKt.selectColorWithBestContrast-4WTKRHQ(..))) goto L_2cf;
        p8.j(gl0.a);
      L_2cf:
      L_2d2:
        p8.q(0);
        xu3.d.then(b.c);
        wk0.c(1045220557, a, gp0.h(..));
        wk0.a(wk0.c(..), Boolean.booleanValue(..));
        wk0.c(0, a, gp0.h(..));
        wk0.a(wk0.c(..), 0);
        b.j(v13);
        r50.a(s50.Companion, b.j(..));
        nx3.p(av3.then(..), r50.a(..), 0, 6);
        x40.d(g26.v, 0);
        np3.F(p8);
        p8.l();
        b.d(p8, nx3.p(..));
        Object.getClass();
        p8.i0();
        if (if-eqz(S)) goto L_32c;
        p8.k(d.b);
      L_32c:
        p8.r0();
      L_32f:
        ha4.z(p8, x40.d(..), d.g);
        ha4.z(p8, gp0.l(..), d.f);
        if (if-nez(S)) goto L_34d;
        p8.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_350;
      L_34d:
        g.s(np3.F(..), p8, np3.F(..), d.j);
      L_350:
        ha4.z(p8, b.d(..), d.d);
        new DefaultPaywallViewKt$DefaultPaywallView$2$1(p0, p4, p5, p1, a, 0, wk0.f, h.g(..));
        i13.E(-1275945433, new DefaultPaywallViewKt$DefaultPaywallView$2$1(..), p8);
        new DefaultPaywallViewKt$DefaultPaywallView$2$2(p0, a, p5, wk0.f, a, p1, p3, 0, 0, h.g(..), h.g(..));
        i13.E(-291497059, new DefaultPaywallViewKt$DefaultPaywallView$2$2(..), p8);
        ec4.a(b.c, 0, i13.E(..), 0, 0, 0, wk0.l, p3, 0L, 0, 0, i13.E(..), p8, 806879622, 442);
        p8.q(1);
      L_3a1:
        p8.u();
        if (if-eqz(gp0.u(..))) goto L_3ba;
        new DefaultPaywallViewKt$DefaultPaywallView$3(p0, p1, p2, p3, p4, p5, xu3.d, p7, p9, p10);
        d = new DefaultPaywallViewKt$DefaultPaywallView$3(..);
      L_3ba:
        return;
    }

    private static final Bitmap DefaultPaywallView$lambda$3(uy3 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final void DefaultPaywallView$lambda$4(uy3 p0, Bitmap p1) {
        p0.setValue(p1);
        return;
    }

    private static final List DefaultPaywallView$lambda$6(uy3 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final void DefaultPaywallView$lambda$7(uy3 p0, List p1) {
        p0.setValue(p1);
        return;
    }

    public static final void access$AppIconSection-cf5BqRc(Bitmap p0, String p1, long p2, av3 p3, yo0 p4, int p5, int p6) {
        DefaultPaywallViewKt.AppIconSection-cf5BqRc(p0, p1, p2, v3, p3, p4, p5, p6);
        return;
    }

    public static final void access$DefaultPaywallFooter-ZkgLGzA(Function0 p0, Function0 p1, boolean p2, long p3, long p4, yo0 p5, int p6) {
        DefaultPaywallViewKt.DefaultPaywallFooter-ZkgLGzA(p0, p1, p2, p3, v4, p4, v6, p5, p6);
        return;
    }

    public static final Bitmap access$DefaultPaywallView$lambda$3(uy3 p0) {
        DefaultPaywallViewKt.DefaultPaywallView$lambda$3(p0);
        return DefaultPaywallViewKt.DefaultPaywallView$lambda$3(..);
    }

    public static final void access$DefaultPaywallView$lambda$4(uy3 p0, Bitmap p1) {
        DefaultPaywallViewKt.DefaultPaywallView$lambda$4(p0, p1);
        return;
    }

    public static final void access$DefaultPaywallView$lambda$7(uy3 p0, List p1) {
        DefaultPaywallViewKt.DefaultPaywallView$lambda$7(p0, p1);
        return;
    }

    public static final long access$getRevenueCatBrandRed$p() {
        return DefaultPaywallViewKt.RevenueCatBrandRed;
    }

    private static void getRevenueCatBrandRed$annotations() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallWarningKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

public final class DefaultPaywallWarningKt {
    public static final void DefaultPaywallWarning-3IgeMak(PaywallWarning p0, long p1, av3 p2, yo0 p3, int p4, int p5) {
        p0.getClass();
        p3.g0(-1893499378);
        if (if-nez(-1893499378)) goto L_1b;
        p3.F();
        if (if-nez(gp0.F(..))) goto L_16;
      L_16:
        p3.Y();
      L_19:
      L_1b:
        if (if-eqz(gp0.F(..))) goto L_19;
      L_22:
        p3.u();
        if (if-eqz(gp0.u(..))) goto L_33;
        new DefaultPaywallWarningKt$DefaultPaywallWarning$1(p0, p1, v3, p2, p4, p5);
        d = new DefaultPaywallWarningKt$DefaultPaywallWarning$1(..);
      L_33:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultProductCellKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

public final class DefaultProductCellKt {
    public static final void DefaultProductCell-qi6gXK8(Package p0, long p1, long p2, boolean p3, Function0 p4, av3 p5, yo0 p6, int p7, int p8) {
        p0.getClass();
        p4.getClass();
        p6.g0(-1369842881);
        if (if-eqz(-1369842881)) goto L_1f;
      L_1f:
        if (if-nez(-1369842881)) goto L_30;
        p6.h(p0);
        if (if-eqz(gp0.h(..))) goto L_2d;
      L_2d:
      L_2e:
      L_30:
      L_31:
        if (if-eqz(v2)) goto L_3a;
      L_37:
      L_3a:
        if (if-nez(p1)) goto L_37;
        p6.e(p1, v3);
        if (if-eqz(gp0.e(..))) goto L_49;
      L_49:
      L_4b:
      L_4c:
        if (if-eqz(16)) goto L_55;
      L_52:
      L_55:
        if (if-nez(p2)) goto L_52;
        p6.e(p2, v5);
        if (if-eqz(gp0.e(..))) goto L_64;
      L_64:
      L_66:
      L_67:
        if (if-eqz(128)) goto L_6e;
      L_6e:
        if (if-nez(128)) goto L_7e;
        p6.g(p3);
        if (if-eqz(gp0.g(..))) goto L_7b;
      L_7b:
      L_7d:
      L_7e:
        if (if-eqz(1024)) goto L_85;
      L_85:
        if (if-nez(1024)) goto L_95;
        p6.h(p4);
        if (if-eqz(gp0.h(..))) goto L_92;
      L_92:
      L_94:
      L_95:
        if (if-eqz(8192)) goto L_9f;
      L_9c:
      L_9f:
        if (if-nez(p5)) goto L_9c;
        p6.f(p5);
        if (if-eqz(gp0.f(..))) goto L_ad;
      L_ad:
      L_af:
      L_b0:
        if (if-ne(p7, 74898)) goto L_c6;
        p6.F();
        if (if-nez(gp0.F(..))) goto L_c0;
      L_c0:
        p6.Y();
      L_c6:
        if (if-eqz(p5)) goto L_cb;
      L_cb:
      L_cc:
        p6.e0(-241973088);
        if (if-eqz(p3)) goto L_d8;
      L_d8:
        p6.j(gl0.a);
        wk0.c(0.5f, r, 74898);
      L_e6:
        p6.q(0);
        k.a(wk0.c(..), 74898, 0, "productCellBackground", p6, 384, 10);
        p6.e0(-241966450);
        if (if-eqz(p3)) goto L_104;
      L_104:
        p6.j(gl0.a);
      L_10e:
        p6.q(0);
        k.a(q, 74898, 0, "productCellContent", p6, 384, 10);
        b.t(p5, 0, 560.0f, 1);
        b.e(b.t(..), 1.0f);
        f95.b(18.0f);
        nx3.w(b.e(..), f95.b(..));
        DefaultProductCellKt.DefaultProductCell_qi6gXK8$lambda$0(k.a(..));
        nx3.q(nx3.w(..), DefaultProductCellKt.DefaultProductCell_qi6gXK8$lambda$0(..), 1, np3.O);
        z75.a(3);
        p.a();
        new il4(1);
        e = p3;
        i = z75.a(..);
        v = p4;
        VarHandle.storeStoreFence();
        b.a(nx3.q(..), p.a(..), new il4(..));
        p0.getIdentifier();
        TestTag.INSTANCE.selectButtonTestTag(Package.getIdentifier(..));
        s.a(b.a(..), TestTag.selectButtonTestTag(..));
        qa7.Q(s.a(..), 16.0f);
        wo.g(12.0f);
        m95.a(wo.g(..), g26.R, p6, 54);
        np3.F(p6);
        p6.l();
        b.d(p6, qa7.Q(..));
        Object.getClass();
        p6.i0();
        if (if-eqz(S)) goto L_19c;
        p6.k(d.b);
      L_19c:
        p6.r0();
      L_19f:
        ha4.z(p6, m95.a(..), d.g);
        ha4.z(p6, gp0.l(..), d.f);
        if (if-nez(S)) goto L_1bd;
        p6.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_1c0;
      L_1bd:
        g.s(np3.F(..), p6, np3.F(..), d.j);
      L_1c0:
        ha4.z(p6, b.d(..), d.d);
        if (if-eqz(p3)) goto L_1cd;
        CheckCircleKt.getCheckCircle();
      L_1cb:
      L_1cd:
        CircleOutlinedKt.getCircleOutlined();
      L_1d2:
        DefaultProductCellKt.DefaultProductCell_qi6gXK8$lambda$1(k.a(..));
        if (if-eqz(p3)) goto L_1db;
      L_1db:
      L_1dd:
        wk0.c(0.5f, DefaultProductCellKt.DefaultProductCell_qi6gXK8$lambda$1(..), np3.F(..));
        qj2.a(CheckCircleKt.getCheckCircle(..), 0, 0, wk0.c(..), p6, p6, 48, 4);
        p0.getProduct();
        Package.getProduct(..).getName();
        p6.j(fh6.a);
        DefaultProductCellKt.DefaultProductCell_qi6gXK8$lambda$1(k.a(..));
        new v63(1.0f, 1);
        h76.b(StoreProduct.getName(..), new v63(..), DefaultProductCellKt.DefaultProductCell_qi6gXK8$lambda$1(..), wk0.c(..), 0L, fh6.a, b22.N, 0L, v18, 0, 0L, v21, 2, 0, 1, 0);
        p0.getProduct();
        Package.getProduct(..).getPrice();
        StoreProduct.getPrice(..).getFormatted();
        p6.j(fh6.a);
        DefaultProductCellKt.DefaultProductCell_qi6gXK8$lambda$1(k.a(..));
        h76.b(Price.getFormatted(..), 0, DefaultProductCellKt.DefaultProductCell_qi6gXK8$lambda$1(..), wk0.c(..), 0L, fh6.a, 0, 0L, v18, 0, 0L, v21, 0, 0, 0, 0);
        p6.q(1);
      L_269:
        p6.u();
        if (if-eqz(gp0.u(..))) goto L_27a;
        new DefaultProductCellKt$DefaultProductCell$2(p0, p1, v3, p2, v5, p3, p4, p5, p7, p8);
        d = new DefaultProductCellKt$DefaultProductCell$2(..);
      L_27a:
        return;
    }

    private static final long DefaultProductCell_qi6gXK8$lambda$0(zt5 p0) {
        p0.getValue();
        return a;
    }

    private static final long DefaultProductCell_qi6gXK8$lambda$1(zt5 p0) {
        p0.getValue();
        return a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DualColorImageGenerator
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

public final class DualColorImageGenerator {
    public static final int $stable = 0;
    private static final int DEFAULT_IMAGE_SIZE = 200;
    public static final DualColorImageGenerator INSTANCE;
    private static final y63 blueGreen$delegate;
    private static final y63 purpleOrange$delegate;
    private static final y63 redGreen$delegate;

    static <clinit>() {
        new DualColorImageGenerator();
        INSTANCE = new DualColorImageGenerator(..);
        a.b(DualColorImageGenerator$redGreen$2.INSTANCE);
        redGreen$delegate = a.b(..);
        a.b(DualColorImageGenerator$blueGreen$2.INSTANCE);
        blueGreen$delegate = a.b(..);
        a.b(DualColorImageGenerator$purpleOrange$2.INSTANCE);
        purpleOrange$delegate = a.b(..);
        $stable = 8;
        return;
    }

    private DualColorImageGenerator() {
        new Object();
        return;
    }

    public static DualColorImageGenerator$PreviewAppIcon create-RFnl5yQ$default(DualColorImageGenerator p0, long p1, long p2, int p3, int p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_7;
      L_7:
        if (if-eqz(p5)) goto L_c;
      L_c:
        p0.create-RFnl5yQ(p1, v3, p2, v5, 200, 200);
        return DualColorImageGenerator.create-RFnl5yQ(..);
    }

    private final Bitmap createBitmap(int p0, int p1, int p2, int p3) {
        if (if-lez(p2)) goto L_30;
        if (if-gtz(p3)) goto L_5;
      L_5:
        Bitmap.createBitmap(p2, p3, Bitmap$Config.ARGB_8888);
        Bitmap.createBitmap(..).getClass();
        new Canvas(Bitmap.createBitmap(..));
        new Paint();
        new Paint(..).setColor(p0);
        new Canvas(..).drawRect(0, 0, 2.0f, v4, new Paint(..));
        new Paint(..).setColor(p1);
        new Canvas(..).drawRect(2.0f, 0, p2, v4, new Paint(..));
        return Bitmap.createBitmap(..);
      L_30:
        return 0;
    }

    public static void getPurpleOrange$annotations() {
        return;
    }

    public final DualColorImageGenerator$PreviewAppIcon create-RFnl5yQ(long p0, long p1, int p2, int p3) {
        dd0.i0(p0, v2);
        dd0.i0(p1, v4);
        DualColorImageGenerator.createBitmap(dd0.i0(..), dd0.i0(..), p2, p3);
        if (if-nez(DualColorImageGenerator.createBitmap(..))) goto L_10;
        return 0;
      L_10:
        AppStyleExtractor.INSTANCE.extractProminentColors$revenuecatui_defaultsRelease(0, 2);
        new DualColorImageGenerator$PreviewAppIcon(0, AppStyleExtractor.extractProminentColors$revenuecatui_defaultsRelease(..));
        return new DualColorImageGenerator$PreviewAppIcon(..);
    }

    public final DualColorImageGenerator$PreviewAppIcon getBlueGreen() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final DualColorImageGenerator$PreviewAppIcon getPurpleOrange() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final DualColorImageGenerator$PreviewAppIcon getRedGreen() {
        y63.getValue();
        return y63.getValue(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.ReadableContentWidth
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class ReadableContentWidth {
    public static final ReadableContentWidth INSTANCE;
    private static final float dp;

    static <clinit>() {
        new ReadableContentWidth();
        INSTANCE = new ReadableContentWidth(..);
        dp = 1142784000;
        return;
    }

    private ReadableContentWidth() {
        new Object();
        return;
    }

    public final float getDp-D9Ej5fM() {
        return ReadableContentWidth.dp;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.ComposableSingletons$DefaultPaywallViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

public final class ComposableSingletons$DefaultPaywallViewKt {
    public static final ComposableSingletons$DefaultPaywallViewKt INSTANCE;
    public static u52 lambda-1;
    public static u52 lambda-2;
    public static u52 lambda-3;

    static <clinit>() {
        new ComposableSingletons$DefaultPaywallViewKt();
        INSTANCE = new ComposableSingletons$DefaultPaywallViewKt(..);
        new a(0, 619696328, ComposableSingletons$DefaultPaywallViewKt$lambda-1$1.INSTANCE);
        lambda-1 = new a(..);
        new a(0, -1207225124, ComposableSingletons$DefaultPaywallViewKt$lambda-2$1.INSTANCE);
        lambda-2 = new a(..);
        new a(0, -1536372177, ComposableSingletons$DefaultPaywallViewKt$lambda-3$1.INSTANCE);
        lambda-3 = new a(..);
        return;
    }

    public ComposableSingletons$DefaultPaywallViewKt() {
        new Object();
        return;
    }

    public final u52 getLambda-1$revenuecatui_defaultsRelease() {
        return ComposableSingletons$DefaultPaywallViewKt.lambda-1;
    }

    public final u52 getLambda-2$revenuecatui_defaultsRelease() {
        return ComposableSingletons$DefaultPaywallViewKt.lambda-2;
    }

    public final u52 getLambda-3$revenuecatui_defaultsRelease() {
        return ComposableSingletons$DefaultPaywallViewKt.lambda-3;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.ComposableSingletons$DefaultPaywallViewKt$lambda-1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class ComposableSingletons$DefaultPaywallViewKt$lambda-1$1 extends Lambda {
    public static final ComposableSingletons$DefaultPaywallViewKt$lambda-1$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$DefaultPaywallViewKt$lambda-1$1();
        INSTANCE = new ComposableSingletons$DefaultPaywallViewKt$lambda-1$1(..);
        return;
    }

    public ComposableSingletons$DefaultPaywallViewKt$lambda-1$1() {
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        ComposableSingletons$DefaultPaywallViewKt$lambda-1$1.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(y73 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-ne(this, 16)) goto L_17;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_13;
      L_13:
        p1.Y();
        return;
      L_17:
        b.g(xu3.d, 16.0f);
        nf4.b(p1, b.g(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.ComposableSingletons$DefaultPaywallViewKt$lambda-2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class ComposableSingletons$DefaultPaywallViewKt$lambda-2$1 extends Lambda {
    public static final ComposableSingletons$DefaultPaywallViewKt$lambda-2$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$DefaultPaywallViewKt$lambda-2$1();
        INSTANCE = new ComposableSingletons$DefaultPaywallViewKt$lambda-2$1(..);
        return;
    }

    public ComposableSingletons$DefaultPaywallViewKt$lambda-2$1() {
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        ComposableSingletons$DefaultPaywallViewKt$lambda-2$1.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(o95 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-ne(v1, 16)) goto L_19;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p1.Y();
        return;
      L_19:
        xe4.w(p1, R$string.revenuecatui_purchase);
        h76.b(xe4.w(..), 0, 0L, v3, 0L, v5, b22.O, 0L, v8, 0, 0L, v11, 0, 0, 0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.ComposableSingletons$DefaultPaywallViewKt$lambda-3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class ComposableSingletons$DefaultPaywallViewKt$lambda-3$1 extends Lambda {
    public static final ComposableSingletons$DefaultPaywallViewKt$lambda-3$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$DefaultPaywallViewKt$lambda-3$1();
        INSTANCE = new ComposableSingletons$DefaultPaywallViewKt$lambda-3$1(..);
        return;
    }

    public ComposableSingletons$DefaultPaywallViewKt$lambda-3$1() {
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        ComposableSingletons$DefaultPaywallViewKt$lambda-3$1.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(o95 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-ne(v1, 16)) goto L_19;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p1.Y();
        return;
      L_19:
        xe4.w(p1, R$string.revenuecatui_restore_purchases);
        h76.b(xe4.w(..), 0, 0L, v3, 0L, v5, 0, 0L, v8, 0, 0L, v11, 0, 0, 0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallPreviewsKt$DefaultPaywallBlueGreenPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallPreviewsKt$DefaultPaywallBlueGreenPreview$1 extends Lambda {
    final int $$changed;

    public DefaultPaywallPreviewsKt$DefaultPaywallBlueGreenPreview$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        DefaultPaywallPreviewsKt$DefaultPaywallBlueGreenPreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        DefaultPaywallPreviewsKt.access$DefaultPaywallBlueGreenPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallPreviewsKt$DefaultPaywallPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallPreviewsKt$DefaultPaywallPreview$1 extends Lambda {
    final DualColorImageGenerator$PreviewAppIcon $icon;
    final PaywallWarning $warning;

    public DefaultPaywallPreviewsKt$DefaultPaywallPreview$1(PaywallWarning p0, DualColorImageGenerator$PreviewAppIcon p1) {
        $warning = p0;
        $icon = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        DefaultPaywallPreviewsKt$DefaultPaywallPreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        DefaultPaywallPreviewsKt.access$getPreviewPackages$p();
        DefaultPaywallPreviewsKt.access$getPreviewPackages$p();
        CollectionsKt.N(DefaultPaywallPreviewsKt.access$getPreviewPackages$p(..));
        p0.j(gl0.a);
        nx3.q(xu3.d, n, v8, np3.O);
        $icon.getBitmap();
        $icon.getProminentColors();
        new DefaultPaywallPreviewOverrides("RevenueCat", DualColorImageGenerator$PreviewAppIcon.getBitmap(..), DualColorImageGenerator$PreviewAppIcon.getProminentColors(..), Boolean.TRUE);
        DefaultPaywallViewKt.DefaultPaywallView(DefaultPaywallPreviewsKt.access$getPreviewPackages$p(..), CollectionsKt.N(..), $warning, DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$1.INSTANCE, DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$2.INSTANCE, DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$3.INSTANCE, nx3.q(..), new DefaultPaywallPreviewOverrides(..), p0, 224256, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$1 extends Lambda {
    public static final DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$1 INSTANCE;

    static <clinit>() {
        new DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$1();
        INSTANCE = new DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$1(..);
        return;
    }

    public DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(TemplateConfiguration$PackageInfo p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$2 extends Lambda {
    public static final DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$2 INSTANCE;

    static <clinit>() {
        new DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$2();
        INSTANCE = new DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$2(..);
        return;
    }

    public DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$2.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$3 extends Lambda {
    public static final DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$3 INSTANCE;

    static <clinit>() {
        new DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$3();
        INSTANCE = new DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$3(..);
        return;
    }

    public DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$3() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$3.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallPreviewsKt$DefaultPaywallPreview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallPreviewsKt$DefaultPaywallPreview$2 extends Lambda {
    final int $$changed;
    final DualColorImageGenerator$PreviewAppIcon $icon;
    final PaywallWarning $warning;

    public DefaultPaywallPreviewsKt$DefaultPaywallPreview$2(DualColorImageGenerator$PreviewAppIcon p0, PaywallWarning p1, int p2) {
        $icon = p0;
        $warning = p1;
        $$changed = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        DefaultPaywallPreviewsKt$DefaultPaywallPreview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        DefaultPaywallPreviewsKt.access$DefaultPaywallPreview($icon, $warning, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallPreviewsKt$DefaultPaywallPurpleOrangePreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallPreviewsKt$DefaultPaywallPurpleOrangePreview$1 extends Lambda {
    final int $$changed;

    public DefaultPaywallPreviewsKt$DefaultPaywallPurpleOrangePreview$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        DefaultPaywallPreviewsKt$DefaultPaywallPurpleOrangePreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        DefaultPaywallPreviewsKt.access$DefaultPaywallPurpleOrangePreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallPreviewsKt$DefaultPaywallRedGreenPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallPreviewsKt$DefaultPaywallRedGreenPreview$1 extends Lambda {
    final int $$changed;

    public DefaultPaywallPreviewsKt$DefaultPaywallRedGreenPreview$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        DefaultPaywallPreviewsKt$DefaultPaywallRedGreenPreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        DefaultPaywallPreviewsKt.access$DefaultPaywallRedGreenPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallPreviewsKt$DefaultPaywallWarningLocalizationPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallPreviewsKt$DefaultPaywallWarningLocalizationPreview$1 extends Lambda {
    final int $$changed;

    public DefaultPaywallPreviewsKt$DefaultPaywallWarningLocalizationPreview$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        DefaultPaywallPreviewsKt$DefaultPaywallWarningLocalizationPreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        DefaultPaywallPreviewsKt.access$DefaultPaywallWarningLocalizationPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallPreviewsKt$DefaultPaywallWarningNoPaywallPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallPreviewsKt$DefaultPaywallWarningNoPaywallPreview$1 extends Lambda {
    final int $$changed;

    public DefaultPaywallPreviewsKt$DefaultPaywallWarningNoPaywallPreview$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        DefaultPaywallPreviewsKt$DefaultPaywallWarningNoPaywallPreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        DefaultPaywallPreviewsKt.access$DefaultPaywallWarningNoPaywallPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallViewKt$AppIconSection$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallViewKt$AppIconSection$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final String $appName;
    final Bitmap $bitmap;
    final av3 $modifier;
    final long $shadowColor;

    public DefaultPaywallViewKt$AppIconSection$2(Bitmap p0, String p1, long p2, av3 p3, int p4, int p5) {
        $bitmap = p0;
        $appName = p1;
        $shadowColor = p2;
        $modifier = p3;
        $$changed = p4;
        $$default = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        DefaultPaywallViewKt$AppIconSection$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        DefaultPaywallViewKt.access$AppIconSection-cf5BqRc($bitmap, $appName, $shadowColor, v3, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallViewKt$DefaultPaywallFooter$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallViewKt$DefaultPaywallFooter$2 extends Lambda {
    final int $$changed;
    final long $foregroundOnAccentColor;
    final long $mainColor;
    final Function0 $onPurchase;
    final Function0 $onRestore;
    final boolean $purchaseEnabled;

    public DefaultPaywallViewKt$DefaultPaywallFooter$2(Function0 p0, Function0 p1, boolean p2, long p3, long p4, int p5) {
        $onPurchase = p0;
        $onRestore = p1;
        $purchaseEnabled = p2;
        $mainColor = p3;
        $foregroundOnAccentColor = p4;
        $$changed = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        DefaultPaywallViewKt$DefaultPaywallFooter$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        DefaultPaywallViewKt.access$DefaultPaywallFooter-ZkgLGzA($onPurchase, $onRestore, $purchaseEnabled, $mainColor, v4, $foregroundOnAccentColor, v6, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallViewKt$DefaultPaywallView$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallViewKt$DefaultPaywallView$1$1 extends SuspendLambda {
    final uy3 $appIconBitmap$delegate;
    final Context $context;
    final uy3 $prominentColors$delegate;
    final List $providedProminentColors;
    Object L$0;
    int label;

    public DefaultPaywallViewKt$DefaultPaywallView$1$1(List p0, uy3 p1, uy3 p2, Context p3, nv0 p4) {
        $providedProminentColors = p0;
        $appIconBitmap$delegate = p1;
        $prominentColors$delegate = p2;
        $context = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new DefaultPaywallViewKt$DefaultPaywallView$1$1($providedProminentColors, $appIconBitmap$delegate, $prominentColors$delegate, $context, p1);
        return new DefaultPaywallViewKt$DefaultPaywallView$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        DefaultPaywallViewKt$DefaultPaywallView$1$1.invoke(p0, p1);
        return DefaultPaywallViewKt$DefaultPaywallView$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        DefaultPaywallViewKt$DefaultPaywallView$1$1.create(p0, p1);
        DefaultPaywallViewKt$DefaultPaywallView$1$1.invokeSuspend(Unit.a);
        return DefaultPaywallViewKt$DefaultPaywallView$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_21;
        if (if-eq(label, 1)) goto L_18;
        if (if-ne(label, 2)) goto L_12;
        b.b(p0);
      L_12:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_18:
        b.b(p0);
      L_21:
        b.b(p0);
        if (if-nez($providedProminentColors)) goto L_48;
        DefaultPaywallViewKt.access$DefaultPaywallView$lambda$3($appIconBitmap$delegate);
        L$0 = $prominentColors$delegate;
        label = 1;
        AppStyleExtractor.getProminentColorsFromBitmap$default(AppStyleExtractor.INSTANCE, DefaultPaywallViewKt.access$DefaultPaywallView$lambda$3(..), 2, 0, "call to 'resume' before 'invoke' with coroutine", 4, 0);
        if (if-ne(AppStyleExtractor.getProminentColorsFromBitmap$default(..), CoroutineSingletons.d)) goto L_42;
      L_42:
        DefaultPaywallViewKt.access$DefaultPaywallView$lambda$7($prominentColors$delegate, AppStyleExtractor.getProminentColorsFromBitmap$default(..));
      L_48:
      L_49:
        DefaultPaywallViewKt.access$DefaultPaywallView$lambda$3($appIconBitmap$delegate);
        if (if-nez(DefaultPaywallViewKt.access$DefaultPaywallView$lambda$3(..))) goto L_6c;
        new DefaultPaywallViewKt$DefaultPaywallView$1$1$bitmap$1($context, 0);
        L$0 = 0;
        label = 2;
        BuildersKt.g(Dispatchers.a, new DefaultPaywallViewKt$DefaultPaywallView$1$1$bitmap$1(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(BuildersKt.g(..), CoroutineSingletons.d)) goto L_65;
      L_64:
        return CoroutineSingletons.d;
      L_65:
        DefaultPaywallViewKt.access$DefaultPaywallView$lambda$4($appIconBitmap$delegate, BuildersKt.g(..));
      L_6c:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallViewKt$DefaultPaywallView$1$1$bitmap$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallViewKt$DefaultPaywallView$1$1$bitmap$1 extends SuspendLambda {
    final Context $context;
    int label;

    public DefaultPaywallViewKt$DefaultPaywallView$1$1$bitmap$1(Context p0, nv0 p1) {
        $context = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new DefaultPaywallViewKt$DefaultPaywallView$1$1$bitmap$1($context, p1);
        return new DefaultPaywallViewKt$DefaultPaywallView$1$1$bitmap$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        DefaultPaywallViewKt$DefaultPaywallView$1$1$bitmap$1.invoke(p0, p1);
        return DefaultPaywallViewKt$DefaultPaywallView$1$1$bitmap$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        DefaultPaywallViewKt$DefaultPaywallView$1$1$bitmap$1.create(p0, p1);
        DefaultPaywallViewKt$DefaultPaywallView$1$1$bitmap$1.invokeSuspend(Unit.a);
        return DefaultPaywallViewKt$DefaultPaywallView$1$1$bitmap$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_12;
        b.b(p0);
        AppStyleExtractor.INSTANCE.getAppIconBitmap($context);
        return AppStyleExtractor.getAppIconBitmap(..);
      L_12:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallViewKt$DefaultPaywallView$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallViewKt$DefaultPaywallView$2$1 extends Lambda {
    final long $foregroundOnAccentColor;
    final long $mainColor;
    final Function0 $onPurchase;
    final Function0 $onRestore;
    final List $packages;
    final TemplateConfiguration$PackageInfo $selectedPackage;

    public DefaultPaywallViewKt$DefaultPaywallView$2$1(List p0, Function0 p1, Function0 p2, TemplateConfiguration$PackageInfo p3, long p4, long p5) {
        $packages = p0;
        $onPurchase = p1;
        $onRestore = p2;
        $selectedPackage = p3;
        $mainColor = p4;
        $foregroundOnAccentColor = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        DefaultPaywallViewKt$DefaultPaywallView$2$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        $packages.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_31;
        if (if-eqz($selectedPackage)) goto L_26;
      L_24:
      L_26:
      L_28:
        DefaultPaywallViewKt.access$DefaultPaywallFooter-ZkgLGzA($onPurchase, $onRestore, 1, $mainColor, v4, $foregroundOnAccentColor, v6, p0, 0);
      L_31:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallViewKt$DefaultPaywallView$2$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallViewKt$DefaultPaywallView$2$2 extends Lambda {
    final uy3 $appIconBitmap$delegate;
    final String $appName;
    final long $foregroundOnAccentColor;
    final long $mainColor;
    final Function1 $onSelectPackage;
    final List $packages;
    final TemplateConfiguration$PackageInfo $selectedPackage;
    final boolean $shouldShowWarning;
    final PaywallWarning $warningToShow;

    public DefaultPaywallViewKt$DefaultPaywallView$2$2(List p0, long p1, long p2, TemplateConfiguration$PackageInfo p3, Function1 p4, boolean p5, PaywallWarning p6, String p7, uy3 p8) {
        $packages = p0;
        $mainColor = p1;
        $foregroundOnAccentColor = p2;
        $selectedPackage = p3;
        $onSelectPackage = p4;
        $shouldShowWarning = p5;
        $warningToShow = p6;
        $appName = p7;
        $appIconBitmap$delegate = p8;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        DefaultPaywallViewKt$DefaultPaywallView$2$2.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(cd4 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-nez(v1)) goto L_1c;
        p1.f(p0);
        if (if-eqz(gp0.f(..))) goto L_18;
      L_18:
      L_19:
      L_1c:
      L_20:
        if (if-ne(p2, 18)) goto L_34;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_30;
      L_30:
        p1.Y();
        return;
      L_34:
        x40.d(g26.w, 0);
        np3.F(p1);
        p1.l();
        b.d(p1, b.c);
        Object.getClass();
        p1.i0();
        if (if-eqz(S)) goto L_76;
        p1.k(d.b);
      L_76:
        p1.r0();
      L_79:
        ha4.z(p1, x40.d(..), d.g);
        ha4.z(p1, gp0.l(..), d.f);
        if (if-nez(S)) goto L_9a;
        p1.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_9f;
      L_9a:
      L_9c:
        g.s(np3.F(..), p1, np3.F(..), d.j);
      L_9f:
        ha4.z(p1, b.d(..), d.d);
        b.c(xu3.d, 1.0f);
        ReadableContentWidth.INSTANCE.getDp-D9Ej5fM();
        b.t(b.c(..), 0, ReadableContentWidth.getDp-D9Ej5fM(..), 1);
        ol0.a(wo.c, g26.T, p1, 0);
        np3.F(p1);
        p1.l();
        b.d(p1, b.t(..));
        p1.i0();
        if (if-eqz(S)) goto L_dc;
        p1.k(d.b);
      L_dc:
        p1.r0();
      L_df:
        ha4.z(p1, ol0.a(..), d.g);
        ha4.z(p1, gp0.l(..), d.f);
        if (if-nez(S)) goto L_f7;
        p1.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_fa;
      L_f7:
        g.s(np3.F(..), p1, np3.F(..), d.j);
      L_fa:
        ha4.z(p1, b.d(..), d.d);
        b.e(xu3.d, 1.0f);
        wo.g(24.0f);
        ol0.a(wo.g(..), g26.U, p1, 54);
        np3.F(p1);
        p1.l();
        b.d(p1, b.e(..));
        p1.i0();
        if (if-eqz(S)) goto L_12a;
        p1.k(d.b);
      L_12a:
        p1.r0();
      L_12d:
        ha4.z(p1, ol0.a(..), d.g);
        ha4.z(p1, gp0.l(..), d.f);
        if (if-nez(S)) goto L_145;
        p1.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_148;
      L_145:
        g.s(np3.F(..), p1, np3.F(..), d.j);
      L_148:
        ha4.z(p1, b.d(..), d.d);
        p0.d();
        b.g(xu3.d, cd4.d(..));
        nf4.b(p1, b.g(..));
        p1.e0(1177952101);
        if (if-eqz($shouldShowWarning)) goto L_1c7;
        p1.j(fh6.a);
        p1.j(gl0.a);
        b.e(xu3.d, 1.0f);
        a36.a(3);
        h76.b("RevenueCat Paywalls", b.e(..), q, Integer.valueOf(..), 0L, p1, b22.O, 0L, 1.0f, a36.a(..), 0L, np3.F(..), 0, 0, 0, 0);
      L_1c5:
      L_1c7:
      L_1db:
        p1.q(0);
        if (if-eqz(0)) goto L_1fe;
        p1.e0(-2137487916);
        DefaultPaywallViewKt.access$getRevenueCatBrandRed$p();
        DefaultPaywallWarningKt.DefaultPaywallWarning-3IgeMak(0, DefaultPaywallViewKt.access$getRevenueCatBrandRed$p(..), q, 0, p1, 48, 4);
        p1.q(0);
      L_1fc:
      L_1fe:
        p1.e0(-2137342092);
        DefaultPaywallViewKt.access$DefaultPaywallView$lambda$3(h);
        DefaultPaywallViewKt.access$AppIconSection-cf5BqRc(DefaultPaywallViewKt.access$DefaultPaywallView$lambda$3(..), 0, p1, 0, 0, p1, 0, 8);
        p1.q(0);
      L_21a:
        p1.q(1);
        ColumnScopeInstance.a.c(b.e(..), 1.0f, 1);
        nf4.b(p1, ColumnScopeInstance.c(..));
        nf4.t(b.e(..));
        p0.a();
        qa7.U(nf4.t(..), 0, 0, 0, cd4.a(..), 7);
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        wo.g(8.0f);
        p1.e0(1936762612);
        p1.h(0);
        p1.e(p1, 0);
        p1.e(0, a36.a(..));
        p1.f($selectedPackage);
        p1.f($onSelectPackage);
        p1.Q();
        if (if-nez(gp0.h(..))) goto L_27b;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_285;
      L_27b:
        new DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1(0, p1, b.e(..), 0, a36.a(..), $selectedPackage, $onSelectPackage);
        p1.o0(new DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1(..));
      L_285:
        p1.q(0);
        zx6.c(qa7.U(..), 0, new gd4(..), wo.g(..), g26.U, 0, 0, new DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1(..), p1, 221568, 202);
        p1.q(1);
        p1.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1 extends Lambda {
    final long $foregroundOnAccentColor;
    final long $mainColor;
    final Function1 $onSelectPackage;
    final List $packages;
    final TemplateConfiguration$PackageInfo $selectedPackage;

    public DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1(List p0, long p1, long p2, TemplateConfiguration$PackageInfo p3, Function1 p4) {
        $packages = p0;
        $mainColor = p1;
        $foregroundOnAccentColor = p2;
        $selectedPackage = p3;
        $onSelectPackage = p4;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(qa3 p0) {
        p0.getClass();
        $packages.size();
        if (if-eqz(DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$1.INSTANCE)) goto L_1e;
        new DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$2(DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$1.INSTANCE, $packages);
      L_1e:
      L_1f:
        new DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$3(DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$1.INSTANCE, $packages);
        new DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$4($packages, $mainColor, v3, $foregroundOnAccentColor, v5, $selectedPackage, $onSelectPackage);
        new a(1, -632812321, new DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$4(..));
        p0.a0(List.size(..), 0, new DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$3(..), new a(..));
        $packages.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_48;
        ComposableSingletons$DefaultPaywallViewKt.getLambda-1$revenuecatui_defaultsRelease();
        p0.Z(0, 0, ComposableSingletons$DefaultPaywallViewKt.getLambda-1$revenuecatui_defaultsRelease(..));
      L_48:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$1 extends Lambda {
    public static final DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$1 INSTANCE;

    static <clinit>() {
        new DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$1();
        INSTANCE = new DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$1(..);
        return;
    }

    public DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$1() {
        new Lambda(1);
        return;
    }

    public final Object invoke(TemplateConfiguration$PackageInfo p0) {
        p0.getClass();
        p0.getRcPackage();
        Package.getIdentifier();
        return Package.getIdentifier(..);
    }

    public Object invoke(Object p0) {
        DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$1.invoke(p0);
        return DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$2$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$2$1$1 extends Lambda {
    final Function1 $onSelectPackage;
    final TemplateConfiguration$PackageInfo $packageInfo;

    public DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$2$1$1(Function1 p0, TemplateConfiguration$PackageInfo p1) {
        $onSelectPackage = p0;
        $packageInfo = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$2$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $onSelectPackage.invoke($packageInfo);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

public final class DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$1 extends Lambda {
    public static final DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$1 INSTANCE;

    static <clinit>() {
        new DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$1();
        INSTANCE = new DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$1(..);
        return;
    }

    public DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$1.invoke(p0);
        return DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$1.invoke(..);
    }

    public final Void invoke(Object p0) {
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

public final class DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$2 extends Lambda {
    final List $items;
    final Function1 $key;

    public DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$2(Function1 p0, List p1) {
        $key = p0;
        $items = p1;
        new Lambda(1);
        return;
    }

    public final Object invoke(int p0) {
        $items.get(p0);
        $key.invoke(List.get(..));
        return Function1.invoke(..);
    }

    public Object invoke(Object p0) {
        p0.intValue();
        DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$2.invoke(Number.intValue(..));
        return DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

public final class DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$3 extends Lambda {
    final Function1 $contentType;
    final List $items;

    public DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$3(Function1 p0, List p1) {
        $contentType = p0;
        $items = p1;
        new Lambda(1);
        return;
    }

    public final Object invoke(int p0) {
        $items.get(p0);
        $contentType.invoke(List.get(..));
        return Function1.invoke(..);
    }

    public Object invoke(Object p0) {
        p0.intValue();
        DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$3.invoke(Number.intValue(..));
        return DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$3.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$4
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

public final class DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$4 extends Lambda {
    final long $foregroundOnAccentColor$inlined;
    final List $items;
    final long $mainColor$inlined;
    final Function1 $onSelectPackage$inlined;
    final TemplateConfiguration$PackageInfo $selectedPackage$inlined;

    public DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$4(List p0, long p1, long p2, TemplateConfiguration$PackageInfo p3, Function1 p4) {
        $items = p0;
        $mainColor$inlined = p1;
        $foregroundOnAccentColor$inlined = p2;
        $selectedPackage$inlined = p3;
        $onSelectPackage$inlined = p4;
        new Lambda(4);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2, Object p3) {
        p1.intValue();
        p3.intValue();
        DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$4.invoke(p0, Number.intValue(..), p2, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(y73 p0, int p1, yo0 p2, int p3) {
        if (if-nez(v0)) goto L_12;
        p2.f(p0);
        if (if-eqz(gp0.f(..))) goto L_f;
      L_f:
      L_10:
      L_12:
      L_13:
        if (if-nez(p3)) goto L_26;
        p2.d(p1);
        if (if-eqz(gp0.d(..))) goto L_23;
      L_23:
      L_25:
      L_26:
        if (if-ne(p3, 146)) goto L_3a;
        p2.F();
        if (if-nez(gp0.F(..))) goto L_36;
      L_36:
        p2.Y();
        return;
      L_3a:
        $items.get(p1);
        p2.e0(-350675214);
        List.get(..).getRcPackage();
        Intrinsics.c($selectedPackage$inlined, List.get(..));
        p2.e0(819982243);
        p2.f($onSelectPackage$inlined);
        p2.f(List.get(..));
        p2.Q();
        if (if-nez(gp0.f(..))) goto L_74;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_7e;
      L_74:
        new DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$2$1$1($onSelectPackage$inlined, List.get(..));
        p2.o0(new DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$2$1$1(..));
      L_7e:
        p2.q(0);
        DefaultProductCellKt.DefaultProductCell-qi6gXK8(TemplateConfiguration$PackageInfo.getRcPackage(..), $mainColor$inlined, v2, $foregroundOnAccentColor$inlined, v4, Intrinsics.c(..), new DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$2$1$1(..), 0, p2, 0, 32);
        p2.q(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallViewKt$DefaultPaywallView$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallViewKt$DefaultPaywallView$3 extends Lambda {
    final int $$changed;
    final int $$default;
    final av3 $modifier;
    final Function0 $onPurchase;
    final Function0 $onRestore;
    final Function1 $onSelectPackage;
    final List $packages;
    final DefaultPaywallPreviewOverrides $previewOverrides;
    final TemplateConfiguration$PackageInfo $selectedPackage;
    final PaywallWarning $warning;

    public DefaultPaywallViewKt$DefaultPaywallView$3(List p0, TemplateConfiguration$PackageInfo p1, PaywallWarning p2, Function1 p3, Function0 p4, Function0 p5, av3 p6, DefaultPaywallPreviewOverrides p7, int p8, int p9) {
        $packages = p0;
        $selectedPackage = p1;
        $warning = p2;
        $onSelectPackage = p3;
        $onPurchase = p4;
        $onRestore = p5;
        $modifier = p6;
        $previewOverrides = p7;
        $$changed = p8;
        $$default = p9;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        DefaultPaywallViewKt$DefaultPaywallView$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        DefaultPaywallViewKt.DefaultPaywallView($packages, $selectedPackage, $warning, $onSelectPackage, $onPurchase, $onRestore, $modifier, $previewOverrides, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultPaywallWarningKt$DefaultPaywallWarning$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultPaywallWarningKt$DefaultPaywallWarning$1 extends Lambda {
    final int $$changed;
    final int $$default;
    final av3 $modifier;
    final PaywallWarning $warning;
    final long $warningColor;

    public DefaultPaywallWarningKt$DefaultPaywallWarning$1(PaywallWarning p0, long p1, av3 p2, int p3, int p4) {
        $warning = p0;
        $warningColor = p1;
        $modifier = p2;
        $$changed = p3;
        $$default = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        DefaultPaywallWarningKt$DefaultPaywallWarning$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        DefaultPaywallWarningKt.DefaultPaywallWarning-3IgeMak($warning, $warningColor, v2, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DefaultProductCellKt$DefaultProductCell$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DefaultProductCellKt$DefaultProductCell$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final long $accentColor;
    final boolean $isSelected;
    final av3 $modifier;
    final Function0 $onSelect;
    final Package $pkg;
    final long $selectedFontColor;

    public DefaultProductCellKt$DefaultProductCell$2(Package p0, long p1, long p2, boolean p3, Function0 p4, av3 p5, int p6, int p7) {
        $pkg = p0;
        $accentColor = p1;
        $selectedFontColor = p2;
        $isSelected = p3;
        $onSelect = p4;
        $modifier = p5;
        $$changed = p6;
        $$default = p7;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        DefaultProductCellKt$DefaultProductCell$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        DefaultProductCellKt.DefaultProductCell-qi6gXK8($pkg, $accentColor, v2, $selectedFontColor, v4, $isSelected, $onSelect, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DualColorImageGenerator$PreviewAppIcon
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

public final class DualColorImageGenerator$PreviewAppIcon {
    public static final int $stable = 8;
    private final Bitmap bitmap;
    private final List prominentColors;

    public DualColorImageGenerator$PreviewAppIcon(Bitmap p0, List p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        bitmap = p0;
        prominentColors = p1;
        return;
    }

    public static DualColorImageGenerator$PreviewAppIcon copy$default(DualColorImageGenerator$PreviewAppIcon p0, Bitmap p1, List p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(bitmap, prominentColors);
        return DualColorImageGenerator$PreviewAppIcon.copy(..);
    }

    public final Bitmap component1() {
        return bitmap;
    }

    public final List component2() {
        return prominentColors;
    }

    public final DualColorImageGenerator$PreviewAppIcon copy(Bitmap p0, List p1) {
        p0.getClass();
        p1.getClass();
        new DualColorImageGenerator$PreviewAppIcon(p0, p1);
        return new DualColorImageGenerator$PreviewAppIcon(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(bitmap, bitmap);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(prominentColors, prominentColors);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final Bitmap getBitmap() {
        return bitmap;
    }

    public final List getProminentColors() {
        return prominentColors;
    }

    public int hashCode() {
        bitmap.hashCode();
        prominentColors.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PreviewAppIcon(bitmap=");
        new StringBuilder(..).append(bitmap);
        new StringBuilder(..).append(", prominentColors=");
        db0.q(new StringBuilder(..), prominentColors, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DualColorImageGenerator$blueGreen$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DualColorImageGenerator$blueGreen$2 extends Lambda {
    public static final DualColorImageGenerator$blueGreen$2 INSTANCE;

    static <clinit>() {
        new DualColorImageGenerator$blueGreen$2();
        INSTANCE = new DualColorImageGenerator$blueGreen$2(..);
        return;
    }

    public DualColorImageGenerator$blueGreen$2() {
        new Lambda(0);
        return;
    }

    public final DualColorImageGenerator$PreviewAppIcon invoke() {
        DualColorImageGenerator.create-RFnl5yQ$default(DualColorImageGenerator.INSTANCE, wk0.i, v2, wk0.h, v4, 0, 0, 12, 0);
        if (if-eqz(DualColorImageGenerator.create-RFnl5yQ$default(..))) goto L_14;
        return DualColorImageGenerator.create-RFnl5yQ$default(..);
      L_14:
        ra0.p("Failed to generate blueGreen preview icon");
        return 0;
    }

    public Object invoke() {
        DualColorImageGenerator$blueGreen$2.invoke();
        return DualColorImageGenerator$blueGreen$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DualColorImageGenerator$purpleOrange$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DualColorImageGenerator$purpleOrange$2 extends Lambda {
    public static final DualColorImageGenerator$purpleOrange$2 INSTANCE;

    static <clinit>() {
        new DualColorImageGenerator$purpleOrange$2();
        INSTANCE = new DualColorImageGenerator$purpleOrange$2(..);
        return;
    }

    public DualColorImageGenerator$purpleOrange$2() {
        new Lambda(0);
        return;
    }

    public final DualColorImageGenerator$PreviewAppIcon invoke() {
        dd0.f(4286578816L, v2);
        dd0.f(4294944000L, v4);
        DualColorImageGenerator.create-RFnl5yQ$default(DualColorImageGenerator.INSTANCE, dd0.f(..), v2, dd0.f(..), v4, 0, 0, 12, 0);
        if (if-eqz(DualColorImageGenerator.create-RFnl5yQ$default(..))) goto L_20;
        return DualColorImageGenerator.create-RFnl5yQ$default(..);
      L_20:
        ra0.p("Failed to generate purpleOrange preview icon");
        return 0;
    }

    public Object invoke() {
        DualColorImageGenerator$purpleOrange$2.invoke();
        return DualColorImageGenerator$purpleOrange$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.defaultpaywall.DualColorImageGenerator$redGreen$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.defaultpaywall;

final class DualColorImageGenerator$redGreen$2 extends Lambda {
    public static final DualColorImageGenerator$redGreen$2 INSTANCE;

    static <clinit>() {
        new DualColorImageGenerator$redGreen$2();
        INSTANCE = new DualColorImageGenerator$redGreen$2(..);
        return;
    }

    public DualColorImageGenerator$redGreen$2() {
        new Lambda(0);
        return;
    }

    public final DualColorImageGenerator$PreviewAppIcon invoke() {
        DualColorImageGenerator.create-RFnl5yQ$default(DualColorImageGenerator.INSTANCE, wk0.g, v2, wk0.h, v4, 0, 0, 12, 0);
        if (if-eqz(DualColorImageGenerator.create-RFnl5yQ$default(..))) goto L_14;
        return DualColorImageGenerator.create-RFnl5yQ$default(..);
      L_14:
        ra0.p("Failed to generate redGreen preview icon");
        return 0;
    }

    public Object invoke() {
        DualColorImageGenerator$redGreen$2.invoke();
        return DualColorImageGenerator$redGreen$2.invoke(..);
    }

}

