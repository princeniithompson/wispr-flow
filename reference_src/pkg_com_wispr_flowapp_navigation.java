// Package bundle: com.wispr.flowapp.navigation (149 classes)

// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavInteractor
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavInteractor {
    public static final int $stable = 8;
    private final SharedPrefsManager sharedPrefsManager;

    public AppNavInteractor(SharedPrefsManager p0) {
        p0.getClass();
        new Object();
        sharedPrefsManager = p0;
        return;
    }

    public final boolean getFirstAppLaunchCaptured() {
        SharedPrefsManager.getBoolean$default(sharedPrefsManager, "keyPrefFirstAppLaunchCaptured", 0, 2, 0);
        return SharedPrefsManager.getBoolean$default(..);
    }

    public final void setFirstAppLaunchCaptured(boolean p0) {
        sharedPrefsManager.putBoolean("keyPrefFirstAppLaunchCaptured", p0, 1);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavInteractor_Factory
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavInteractor_Factory {
    private final xw4 sharedPrefsManagerProvider;

    private AppNavInteractor_Factory(xw4 p0) {
        new Object();
        sharedPrefsManagerProvider = p0;
        return;
    }

    public static AppNavInteractor_Factory create(xw4 p0) {
        new AppNavInteractor_Factory(p0);
        return new AppNavInteractor_Factory(..);
    }

    public static AppNavInteractor newInstance(SharedPrefsManager p0) {
        new AppNavInteractor(p0);
        return new AppNavInteractor(..);
    }

    public AppNavInteractor get() {
        sharedPrefsManagerProvider.get();
        AppNavInteractor_Factory.newInstance(yw4.get(..));
        return AppNavInteractor_Factory.newInstance(..);
    }

    public Object get() {
        AppNavInteractor_Factory.get();
        return AppNavInteractor_Factory.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt {
    private static final long SERVICE_START_WAIT_MS = 1500L;

    public static boolean A(c04 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$27$6$0$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$27$6$0$0(..);
    }

    public static Unit A0(StylesViewModel p0, StyleCategory p1, WritingStyle p2) {
        AppNavScreenKt.AppNavScreen$lambda$39$27$4$0(p0, p1, p2);
        return AppNavScreenKt.AppNavScreen$lambda$39$27$4$0(..);
    }

    public static final void AppNavScreen(AppNavViewModel p0, Function0 p1, Function0 p2, Function0 p3, Function0 p4, Function1 p5, yo0 p6, int p7, int p8) {
        p0.getClass();
        p1.getClass();
        p5.getClass();
        p6.g0(-1937493046);
        if (if-nez(-1937493046)) goto L_31;
        if (if-nez(-1937493046)) goto L_26;
        p6.f(p0);
      L_26:
        p6.h(p0);
      L_2a:
        if (if-eqz(gp0.h(..))) goto L_2e;
      L_2e:
      L_2f:
      L_31:
      L_32:
        if (if-nez(v1)) goto L_42;
        p6.h(p1);
        if (if-eqz(gp0.h(..))) goto L_3f;
      L_3f:
      L_41:
      L_42:
        if (if-eqz(16)) goto L_4b;
      L_48:
      L_4b:
        if (if-nez(p2)) goto L_48;
        p6.h(p2);
        if (if-eqz(gp0.h(..))) goto L_5a;
      L_5a:
      L_5c:
      L_5d:
        if (if-eqz(128)) goto L_66;
      L_63:
      L_66:
        if (if-nez(p3)) goto L_63;
        p6.h(p3);
        if (if-eqz(gp0.h(..))) goto L_75;
      L_75:
      L_77:
      L_78:
        if (if-eqz(1024)) goto L_82;
      L_7e:
      L_80:
      L_82:
        if (if-nez(p4)) goto L_7e;
        p6.h(p4);
        if (if-eqz(gp0.h(..))) goto L_91;
      L_91:
      L_93:
      L_95:
        if (if-eq(p7, 9362)) goto L_a0;
      L_a0:
      L_a1:
        p6.V(9362, 0);
        if (if-eqz(gp0.V(..))) goto L_af9;
        if (if-eqz(16)) goto L_c0;
        p6.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_bd;
        new u6(27);
        p6.o0(new u6(..));
      L_bd:
      L_c0:
      L_c1:
        if (if-eqz(128)) goto L_d6;
        p6.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_d3;
        new u6(28);
        p6.o0(new u6(..));
      L_d3:
      L_d6:
      L_d7:
        if (if-eqz(1024)) goto L_ec;
        p6.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_e9;
        new u6(29);
        p6.o0(new u6(..));
      L_e9:
      L_ec:
        p6.j(ih3.a);
        if (if-nez(gp0.j(..))) goto L_100;
        p6.e0(210545617);
      L_fc:
        p6.q(0);
      L_100:
        p6.e0(2085001776);
        ContextExtensionKt.LockPortraitOrientationUntilDisposed(gp0.j(..), p6, 0);
      L_10a:
        p0.getAuthStatusStateFlow();
        a.b(AppNavViewModel.getAuthStatusStateFlow(..), p6, 0);
        p0.isResolvingAuthDeepLink();
        a.b(AppNavViewModel.isResolvingAuthDeepLink(..), p6, 0);
        p0.getPendingDeepLinkBackStack();
        a.b(AppNavViewModel.getPendingDeepLinkBackStack(..), p6, 0);
        p0.getIpBlockStateFlow();
        a.b(AppNavViewModel.getIpBlockStateFlow(..), p6, 0);
        p6.j(g.b);
        p6.j(oh3.a);
        ma4.s(a.b(..), p6);
        CollectionsKt.V(ma4.s(..));
        Boolean.valueOf(CollectionsKt.V(..));
        p6.h(gp0.j(..));
        p6.g(CollectionsKt.V(..));
        p6.Q();
        if (if-nez(gp0.h(..))) goto L_170;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_178;
      L_170:
        new AppNavScreenKt$AppNavScreen$4$1(gp0.j(..), CollectionsKt.V(..), 0);
        p6.o0(new AppNavScreenKt$AppNavScreen$4$1(..));
      L_178:
        tj1.f(gp0.j(..), Boolean.valueOf(..), new AppNavScreenKt$AppNavScreen$4$1(..), p6);
        p6.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_18c;
        h.g(Boolean.FALSE);
        p6.o0(h.g(..));
      L_18c:
        if (if-eq(Boolean.valueOf(..), 4)) goto L_1a1;
        if (if-eqz(4)) goto L_19e;
        p6.h(p0);
        if (if-eqz(gp0.h(..))) goto L_19e;
      L_19e:
      L_1a1:
      L_1a2:
        p6.h(ma4.s(..));
        p6.Q();
        if (if-nez(1)) goto L_1af;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1c0;
      L_1af:
        new vn(0);
        e = p0;
        i = ma4.s(..);
        VarHandle.storeStoreFence();
        p6.o0(new vn(..));
      L_1c0:
        if (if-eq(Boolean.valueOf(..), 4)) goto L_1d2;
        if (if-eqz(4)) goto L_1d0;
        p6.h(p0);
        if (if-eqz(gp0.h(..))) goto L_1d0;
      L_1d0:
      L_1d2:
      L_1d3:
        p6.h(ma4.s(..));
        p6.Q();
        if (if-nez(1)) goto L_1e1;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1f1;
      L_1e1:
        new vn(1);
        e = p0;
        i = ma4.s(..);
        VarHandle.storeStoreFence();
        p6.o0(new vn(..));
      L_1f1:
        if (if-eq(Boolean.valueOf(..), 4)) goto L_207;
        if (if-eqz(4)) goto L_205;
        p6.h(p0);
        if (if-eqz(gp0.h(..))) goto L_205;
      L_205:
      L_207:
      L_208:
        p6.h(ma4.s(..));
        p6.Q();
        if (if-nez(1)) goto L_21c;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_219;
      L_219:
      L_21c:
        new AppNavScreenKt$AppNavScreen$5$1(p0, ma4.s(..), 0);
        p6.o0(new AppNavScreenKt$AppNavScreen$5$1(..));
      L_227:
        tj1.d(p6, Unit.a, new AppNavScreenKt$AppNavScreen$5$1(..));
        p6.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_23b;
        h.g(Boolean.FALSE);
        p6.o0(h.g(..));
      L_23b:
        p6.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_24c;
        h.g(Boolean.FALSE);
        p6.o0(h.g(..));
      L_24c:
        p6.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_25f;
        tj1.i(EmptyCoroutineContext.d, p6);
        p6.o0(tj1.i(..));
      L_25f:
        p6.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_272;
        h.g(Boolean.FALSE);
        p6.o0(h.g(..));
      L_272:
        new k8(0);
        p6.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_28c;
        new m4(25);
        p6.o0(new m4(..));
      L_28c:
        vy4.y(new k8(..), new m4(..), p6, 48);
        new k8(4);
        if (if-eq(Boolean.valueOf(..), 4)) goto L_2a8;
        if (if-eqz(4)) goto L_2a6;
        p6.h(p0);
        if (if-eqz(gp0.h(..))) goto L_2a6;
      L_2a6:
      L_2a8:
      L_2a9:
        p6.Q();
        if (if-nez(1)) goto L_2b4;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_2b2;
      L_2b2:
      L_2b4:
        new wn(0);
        e = p0;
        VarHandle.storeStoreFence();
        p6.o0(new wn(..));
      L_2c2:
        vy4.y(new k8(..), new wn(..), p6, 0);
        p0.getInAppUpdateState();
        a.b(AppNavViewModel.getInAppUpdateState(..), p6, 0);
        AccessibilityHealthState.INSTANCE.getSurfacedGhostKind();
        a.b(AccessibilityHealthState.getSurfacedGhostKind(..), p6, 0);
        AppNavScreenKt.AppNavScreen$lambda$21(a.b(..));
        AppNavScreenKt.AppNavScreen$lambda$22(a.b(..));
        p6.f(AppNavScreenKt.AppNavScreen$lambda$21(..));
        Enum.ordinal();
        p6.d(Enum.ordinal(..));
        p6.Q();
        if (if-nez(gp0.d(..))) goto L_306;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_2ff;
      L_2ff:
      L_306:
        p0.ghostUpdateArm();
        AppNavScreenKt.AppNavScreen$lambda$22(a.b(..));
        if (if-eq(AppNavScreenKt.AppNavScreen$lambda$22(..), GhostKind.None)) goto L_31c;
      L_31c:
      L_31d:
        AppNavScreenKt.AppNavScreen$lambda$21(a.b(..));
        UpdateGateDecision.INSTANCE.offersCard(AppNavViewModel.ghostUpdateArm(..), 0, AppNavScreenKt.AppNavScreen$lambda$21(..));
        Boolean.valueOf(UpdateGateDecision.offersCard(..));
        p6.o0(Boolean.valueOf(..));
      L_32c:
        Boolean.valueOf(..).booleanValue();
        p6.f(vy4.y(..));
        p6.Q();
        if (if-nez(gp0.f(..))) goto L_340;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_34f;
      L_340:
        new g4(9);
        e = p0;
        i = vy4.y(..);
        VarHandle.storeStoreFence();
        p6.o0(new g4(..));
      L_34f:
        AppNavScreenKt.AppNavScreen$lambda$22(a.b(..));
        p6.f(a.b(..));
        if (if-eq(Boolean.valueOf(..), 4)) goto L_369;
        if (if-eqz(4)) goto L_367;
        p6.h(p0);
        if (if-eqz(gp0.h(..))) goto L_367;
      L_367:
      L_369:
      L_36a:
        p6.Q();
        if (if-nez(1)) goto L_37a;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_377;
      L_377:
      L_37a:
        new AppNavScreenKt$AppNavScreen$6$1(p0, a.b(..), 0);
        p6.o0(new AppNavScreenKt$AppNavScreen$6$1(..));
      L_385:
        tj1.d(p6, AppNavScreenKt.AppNavScreen$lambda$22(..), new AppNavScreenKt$AppNavScreen$6$1(..));
        if (if-eq(Boolean.valueOf(..), 4)) goto L_39a;
        if (if-eqz(AppNavScreenKt.AppNavScreen$lambda$22(..))) goto L_398;
        p6.h(p0);
        if (if-eqz(gp0.h(..))) goto L_398;
      L_398:
      L_39a:
      L_39b:
        p6.h(vy4.y(..));
        p6.Q();
        if (if-nez(1)) goto L_3a8;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_3b1;
      L_3a8:
        new AppNavScreenKt$AppNavScreen$7$1(p0, vy4.y(..), 0);
        p6.o0(new AppNavScreenKt$AppNavScreen$7$1(..));
      L_3b1:
        tj1.d(p6, vy4.y(..), new AppNavScreenKt$AppNavScreen$7$1(..));
        AppNavScreenKt.AppNavScreen$lambda$21(a.b(..));
        Boolean.valueOf(AppNavScreenKt.AppNavScreen$lambda$21(..));
        p6.g(AppNavScreenKt.AppNavScreen$lambda$21(..));
        p6.h(gp0.j(..));
        if (if-eq(Boolean.valueOf(..), 4)) goto L_3d9;
        if (if-eqz(gp0.h(..))) goto L_3d7;
        p6.h(p0);
        if (if-eqz(gp0.h(..))) goto L_3d7;
      L_3d7:
      L_3d9:
      L_3da:
        p6.Q();
        if (if-nez(gp0.g(..))) goto L_3e3;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_3ec;
      L_3e3:
        new AppNavScreenKt$AppNavScreen$8$1(AppNavScreenKt.AppNavScreen$lambda$21(..), gp0.j(..), p0, 0);
        p6.o0(new AppNavScreenKt$AppNavScreen$8$1(..));
      L_3ec:
        tj1.d(p6, Boolean.valueOf(..), new AppNavScreenKt$AppNavScreen$8$1(..));
        CollectionsKt.n0(ma4.s(..));
        p6.h(ma4.s(..));
        p6.Q();
        if (if-nez(gp0.h(..))) goto L_401;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_40a;
      L_401:
        new AppNavScreenKt$AppNavScreen$9$1(ma4.s(..), h.g(..), 0);
        p6.o0(new AppNavScreenKt$AppNavScreen$9$1(..));
      L_40a:
        tj1.d(p6, CollectionsKt.n0(..), new AppNavScreenKt$AppNavScreen$9$1(..));
        p6.h(ma4.s(..));
        p6.h(gp0.j(..));
        if (if-eq(Boolean.valueOf(..), 4)) goto L_428;
        if (if-eqz(gp0.h(..))) goto L_426;
        p6.h(p0);
        if (if-eqz(gp0.h(..))) goto L_426;
      L_426:
      L_428:
      L_429:
        p6.f(a.b(..));
        p6.h(gp0.j(..));
        p6.Q();
        if (if-nez(gp0.h(..))) goto L_43c;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_456;
      L_43c:
        new xn(0);
        w = gp0.j(..);
        A = ma4.s(..);
        B = gp0.j(..);
        L = p0;
        e = a.b(..);
        i = h.g(..);
        v = h.g(..);
        VarHandle.storeStoreFence();
        p6.o0(new xn(..));
      L_456:
        tj1.b(gp0.j(..), new xn(..), p6);
        a.b(..).getValue();
        a.b(..).getValue();
        a.b(..).getValue();
        CollectionsKt.n0(ma4.s(..));
        p6.h(ma4.s(..));
        if (if-eq(Boolean.valueOf(..), 4)) goto L_483;
        if (if-eqz(zt5.getValue(..))) goto L_481;
        p6.h(p0);
        if (if-eqz(gp0.h(..))) goto L_481;
      L_481:
      L_483:
      L_484:
        p6.f(a.b(..));
        p6.f(a.b(..));
        p6.f(a.b(..));
        p6.h(gp0.j(..));
        p6.Q();
        if (if-nez(gp0.h(..))) goto L_4bf;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_4a6;
      L_4a6:
      L_4bf:
        new AppNavScreenKt$AppNavScreen$11$1(a.b(..), p0, a.b(..), a.b(..), ma4.s(..), a.b(..), 0);
        p6.o0(new AppNavScreenKt$AppNavScreen$11$1(..));
      L_4e3:
        tj1.g(v9, new AppNavScreenKt$AppNavScreen$11$1(..), p6);
        a.b(..).getValue();
        Boolean.valueOf(zt5.getValue(..));
        p6.f(a.b(..));
        p6.h(a.b(..));
        p6.Q();
        if (if-nez(gp0.f(..))) goto L_503;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_50c;
      L_503:
        new AppNavScreenKt$AppNavScreen$12$1(a.b(..), a.b(..), 0);
        p6.o0(new AppNavScreenKt$AppNavScreen$12$1(..));
      L_50c:
        tj1.d(p6, Boolean.valueOf(..), new AppNavScreenKt$AppNavScreen$12$1(..));
        a.b(..).getValue();
        Boolean.valueOf(zt5.getValue(..));
        p6.f(a.b(..));
        if (if-eq(gp0.j(..), 4)) goto L_52f;
        if (if-eqz(4)) goto L_52d;
        p6.h(p0);
        if (if-eqz(gp0.h(..))) goto L_52d;
      L_52d:
      L_52f:
      L_530:
        p6.h(a.b(..));
        p6.f(new vn(..));
        p6.Q();
        if (if-nez(gp0.f(..))) goto L_545;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_54f;
      L_545:
        new AppNavScreenKt$AppNavScreen$13$1(a.b(..), p0, a.b(..), new vn(..), 0);
        p6.o0(new AppNavScreenKt$AppNavScreen$13$1(..));
      L_54f:
        tj1.d(p6, Boolean.valueOf(..), new AppNavScreenKt$AppNavScreen$13$1(..));
        a.b(..).getValue();
        a.b(..).getValue();
        p6.f(a.b(..));
        if (if-eq(gp0.j(..), 4)) goto L_570;
        if (if-eqz(4)) goto L_56e;
        p6.h(p0);
        if (if-eqz(gp0.h(..))) goto L_56e;
      L_56e:
      L_570:
      L_571:
        p6.f(a.b(..));
        p6.h(a.b(..));
        p6.h(a.b(..));
        p6.Q();
        if (if-nez(gp0.f(..))) goto L_589;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_58b;
      L_589:
      L_58b:
      L_58f:
        new AppNavScreenKt$AppNavScreen$14$1(zt5.getValue(..), p0, a.b(..), a.b(..), a.b(..), 0);
        p6.o0(new AppNavScreenKt$AppNavScreen$14$1(..));
      L_5a5:
        tj1.f(zt5.getValue(..), a.b(..), new AppNavScreenKt$AppNavScreen$14$1(..), p6);
        if (if-eq(gp0.j(..), 4)) goto L_5ba;
        if (if-eqz(4)) goto L_5b8;
        p6.h(p0);
        if (if-eqz(gp0.h(..))) goto L_5b8;
      L_5b8:
      L_5ba:
      L_5bb:
        p6.h(a.b(..));
        p6.Q();
        if (if-nez(1)) goto L_5c8;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_5d1;
      L_5c8:
        new AppNavScreenKt$AppNavScreen$15$1(p0, a.b(..), 0);
        p6.o0(new AppNavScreenKt$AppNavScreen$15$1(..));
      L_5d1:
        tj1.d(p6, Unit.a, new AppNavScreenKt$AppNavScreen$15$1(..));
        a.b(..).getValue();
        p6.h(a.b(..));
        p6.f(a.b(..));
        if (if-eq(gp0.j(..), 4)) goto L_5f3;
        if (if-eqz(gp0.f(..))) goto L_5f1;
        p6.h(p0);
        if (if-eqz(gp0.h(..))) goto L_5f1;
      L_5f1:
      L_5f3:
      L_5f4:
        p6.f(a.b(..));
        p6.Q();
        if (if-nez(gp0.h(..))) goto L_607;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_603;
      L_603:
      L_607:
        new AppNavScreenKt$AppNavScreen$16$1(a.b(..), a.b(..), p0, a.b(..), 0);
        p6.o0(new AppNavScreenKt$AppNavScreen$16$1(..));
      L_617:
        tj1.d(p6, zt5.getValue(..), new AppNavScreenKt$AppNavScreen$16$1(..));
        a.b(..).getValue();
        p6.h(a.b(..));
        p6.f(a.b(..));
        if (if-eq(gp0.j(..), 4)) goto L_63b;
        if (if-eqz(a.b(..))) goto L_639;
        p6.h(p0);
        if (if-eqz(gp0.h(..))) goto L_639;
      L_639:
      L_63b:
      L_63c:
        p6.Q();
        if (if-nez(gp0.h(..))) goto L_648;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_646;
      L_646:
      L_648:
        new AppNavScreenKt$AppNavScreen$17$1(a.b(..), a.b(..), p0, 0);
        p6.o0(new AppNavScreenKt$AppNavScreen$17$1(..));
      L_651:
        tj1.d(p6, zt5.getValue(..), new AppNavScreenKt$AppNavScreen$17$1(..));
        SupportSubmissionOutcomeHostKt.SupportSubmissionOutcomeHost(0, p6, 0, 1);
        LinkedInOutcomeHostKt.LinkedInOutcomeHost(0, p6, 0, 1);
        p6.h(a.b(..));
        p6.Q();
        if (if-nez(gp0.h(..))) goto L_66a;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_677;
      L_66a:
        new fn(28);
        e = a.b(..);
        VarHandle.storeStoreFence();
        p6.o0(new fn(..));
      L_677:
        p6.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_689;
        new m4(24);
        p6.o0(new m4(..));
      L_689:
        p6.e0(2085769857);
        new lm1(AppNavScreenKt$AppNavScreen$$inlined$entryProvider$default$1.INSTANCE);
        new mn(0);
        i = p0;
        e = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(-1760433634, new mn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$ValuePropRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$1.INSTANCE, c.c(..), i13.E(..));
        new nn(0);
        e = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(878807188, new nn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$EducateWhatIsFlowRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$2.INSTANCE, c.c(..), i13.E(..));
        ComposableSingletons$AppNavScreenKt.getLambda$1580318319$app();
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$SplashRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$3.INSTANCE, c.c(..), ComposableSingletons$AppNavScreenKt.getLambda$1580318319$app(..));
        new nn(1);
        e = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(-1599366753, new nn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$SignUpRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$4.INSTANCE, c.c(..), i13.E(..));
        new nn(2);
        e = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(192846783, new nn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$SsoRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$5.INSTANCE, c.c(..), i13.E(..));
        new nn(3);
        e = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(-1875288469, new nn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$EmailRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$6.INSTANCE, c.c(..), i13.E(..));
        new nn(4);
        e = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(901515628, new nn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$EmailSignInRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$7.INSTANCE, c.c(..), i13.E(..));
        new nn(5);
        e = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(-1697503039, new nn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$EmailSignUpRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$8.INSTANCE, c.c(..), i13.E(..));
        new nn(6);
        e = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(1838371907, new nn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$9.INSTANCE, c.c(..), i13.E(..));
        new nn(7);
        e = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(-1957203632, new nn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$10.INSTANCE, c.c(..), i13.E(..));
        new nn(8);
        e = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(1644510167, new nn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$11.INSTANCE, c.c(..), i13.E(..));
        new mn(1);
        e = a.b(..);
        i = p0;
        VarHandle.storeStoreFence();
        i13.E(1193439352, new mn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$ExistingProviderRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$12.INSTANCE, c.c(..), i13.E(..));
        ComposableSingletons$AppNavScreenKt.getLambda$-1739349273$app();
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$IpAllowlistBlockedRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$13.INSTANCE, c.c(..), ComposableSingletons$AppNavScreenKt.getLambda$-1739349273$app(..));
        new Object();
        d = p1;
        e = p0;
        i = a.b(..);
        v = zt5.getValue(..);
        w = a.b(..);
        A = p2;
        B = p3;
        L = new u6(..);
        VarHandle.storeStoreFence();
        i13.E(2038163415, new Object(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$OnboardingRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$14.INSTANCE, c.c(..), i13.E(..));
        new pn(0);
        w = p0;
        A = a.b(..);
        B = a.b(..);
        i = Boolean.valueOf(..);
        e = new g4(..);
        L = new vn(..);
        v = h.g(..);
        VarHandle.storeStoreFence();
        i13.E(8860531, new pn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$DashboardRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$15.INSTANCE, c.c(..), i13.E(..));
        new qn(0);
        e = p0;
        i = a.b(..);
        v = tj1.i(..);
        w = a.b(..);
        A = new vn(..);
        B = h.g(..);
        VarHandle.storeStoreFence();
        i13.E(935603661, new qn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$SettingsRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$16.INSTANCE, c.c(..), i13.E(..));
        new rn(0);
        e = a.b(..);
        i = h.g(..);
        VarHandle.storeStoreFence();
        i13.E(871109736, new rn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$AccessibilityPermissionRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$17.INSTANCE, c.c(..), i13.E(..));
        new rn(1);
        e = a.b(..);
        i = h.g(..);
        VarHandle.storeStoreFence();
        i13.E(716648547, new rn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$AccessibilityLegalRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$18.INSTANCE, c.c(..), i13.E(..));
        new nn(9);
        e = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(819570120, new nn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$LanguagesRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$19.INSTANCE, c.c(..), i13.E(..));
        new nn(10);
        e = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(-1669416001, new nn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$BubbleSizeRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$20.INSTANCE, c.c(..), i13.E(..));
        new nn(11);
        e = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(346958093, new nn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$BubbleOpacityRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$21.INSTANCE, c.c(..), i13.E(..));
        new nn(12);
        e = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(924708414, new nn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$22.INSTANCE, c.c(..), i13.E(..));
        new nn(13);
        e = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(-240122521, new nn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$23.INSTANCE, c.c(..), i13.E(..));
        new sn(0);
        i = a.b(..);
        v = p0;
        w = a.b(..);
        A = new vn(..);
        e = h.g(..);
        VarHandle.storeStoreFence();
        i13.E(2027468892, new sn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$AccountRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$24.INSTANCE, c.c(..), i13.E(..));
        new rn(2);
        e = a.b(..);
        i = h.g(..);
        VarHandle.storeStoreFence();
        i13.E(-158140631, new rn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$PlanRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$25.INSTANCE, c.c(..), i13.E(..));
        new rn(3);
        e = a.b(..);
        i = h.g(..);
        VarHandle.storeStoreFence();
        i13.E(144179672, new rn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$FeedbackReportRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$26.INSTANCE, c.c(..), i13.E(..));
        new nn(14);
        e = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(-675617912, new nn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$ReportTranscriptionRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$27.INSTANCE, c.c(..), i13.E(..));
        new nn(15);
        e = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(-1483328391, new nn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$LinkedInConnectRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$28.INSTANCE, c.c(..), i13.E(..));
        new nn(16);
        e = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(-2027677221, new nn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$StylePersonalizationRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$29.INSTANCE, c.c(..), i13.E(..));
        new tn(0);
        e = new lm1(..);
        i = a.b(..);
        VarHandle.storeStoreFence();
        i13.E(910822931, new tn(..), p6);
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$PersonalizationStepRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$30.INSTANCE, c.c(..), i13.E(..));
        ComposableSingletons$AppNavScreenKt.getLambda$-1341605319$app();
        c.c();
        f35.a.getOrCreateKotlinClass(AppRoute$ForceUpdateRoute.class);
        new lm1(..).a(g35.getOrCreateKotlinClass(..), AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$31.INSTANCE, c.c(..), ComposableSingletons$AppNavScreenKt.getLambda$-1341605319$app(..));
        new b0(24);
        e = new lm1(..);
        VarHandle.storeStoreFence();
        p6.q(0);
        a.c(a.b(..), 0, 0, new fn(..), 0, 0, new m4(..), 0, 0, new b0(..), p6, 0xc00000, 886);
      L_af9:
        a.b(..).Y();
      L_b01:
        a.b(..).u();
        if (if-eqz(gp0.u(..))) goto L_b27;
        new un(0);
        A = p0;
        i = 0;
        B = 0;
        L = p3;
        M = new u6(..);
        e = p5;
        v = p7;
        w = p8;
        VarHandle.storeStoreFence();
        d = new un(..);
      L_b27:
        return;
    }

    private static final Unit AppNavScreen$lambda$0$0() {
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$1$0() {
        return Unit.a;
    }

    private static final boolean AppNavScreen$lambda$11(uy3 p0) {
        p0.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    private static final void AppNavScreen$lambda$12(uy3 p0, boolean p1) {
        Boolean.valueOf(p1);
        p0.setValue(Boolean.valueOf(..));
        return;
    }

    private static final boolean AppNavScreen$lambda$14(uy3 p0) {
        p0.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    private static final void AppNavScreen$lambda$15(uy3 p0, boolean p1) {
        Boolean.valueOf(p1);
        p0.setValue(Boolean.valueOf(..));
        return;
    }

    private static final boolean AppNavScreen$lambda$17(uy3 p0) {
        p0.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    private static final void AppNavScreen$lambda$18(uy3 p0, boolean p1) {
        Boolean.valueOf(p1);
        p0.setValue(Boolean.valueOf(..));
        return;
    }

    private static final Unit AppNavScreen$lambda$19$0(boolean p0) {
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$2$0() {
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$20$0(AppNavViewModel p0, c8 p1) {
        p1.getClass();
        p0.onInAppUpdateFlowResult(d);
        return Unit.a;
    }

    private static final InAppUpdateState AppNavScreen$lambda$21(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final GhostKind AppNavScreen$lambda$22(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final Unit AppNavScreen$lambda$24$0(AppNavViewModel p0, xk3 p1) {
        p0.startInAppUpdate(p1);
        return Unit.a;
    }

    private static final ae1 AppNavScreen$lambda$29$0(ec3 p0, vz3 p1, Context p2, AppNavViewModel p3, zt5 p4, uy3 p5, uy3 p6, be1 p7) {
        p7.getClass();
        new Object();
        d = p1;
        e = p2;
        i = p3;
        v = p4;
        w = p5;
        A = p6;
        VarHandle.storeStoreFence();
        p0.getLifecycle();
        ec3.getLifecycle(..).addObserver(new Object(..));
        new AppNavScreenKt$AppNavScreen$lambda$29$0$$inlined$onDispose$1(p0, new Object(..));
        return new AppNavScreenKt$AppNavScreen$lambda$29$0$$inlined$onDispose$1(..);
    }

    private static final void AppNavScreen$lambda$29$0$0(vz3 p0, Context p1, AppNavViewModel p2, zt5 p3, uy3 p4, uy3 p5, ec3 p6, Lifecycle$Event p7) {
        p6.getClass();
        p7.getClass();
        p7.ordinal();
        if (if-eq(AppNavScreenKt$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_7c;
        if (if-eq(AppNavScreenKt$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_1c;
        if (if-eq(AppNavScreenKt$WhenMappings.$EnumSwitchMapping$0, 3)) goto L_18;
      L_18:
        p2.onReturnedToForeground();
        return;
      L_1c:
        AppNavScreenKt.AppNavScreen$lambda$17(p5);
        if (if-eqz(AppNavScreenKt.AppNavScreen$lambda$17(..))) goto L_2d;
        AppNavScreenKt.AppNavScreen$lambda$18(p5, 0);
        BackStackExtensionsKt.navigateTo(3, AppRoute$SplashRoute.INSTANCE, 0);
      L_2d:
        ContextExtensionKt.isAccessibilityServiceEnabled(p1);
        p2.onAccessibilityServiceForegroundCheck(ContextExtensionKt.isAccessibilityServiceEnabled(..));
        p3.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_54;
        ServiceStateHolder.INSTANCE.isRunning();
        ServiceStateHolder.isRunning(..).getValue();
        StateFlow.getValue(..).booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_54;
        ContextExtensionKt.startFlowServiceIfPermitted$default(p1, "foreground_recovery", 0, 2, 0);
      L_54:
        CollectionsKt.V(3);
        p3.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_85;
        if (if-nez(ContextExtensionKt.isAccessibilityServiceEnabled(..))) goto L_85;
        p2.isOnboardingCompleted();
        if (if-eqz(AppNavViewModel.isOnboardingCompleted(..))) goto L_85;
        if (if-eqz(AppNavViewModel.isOnboardingCompleted(..))) goto L_85;
        if (if-nez(AppNavViewModel.isOnboardingCompleted(..))) goto L_85;
        if (if-nez(CollectionsKt.V(..))) goto L_85;
        3.a(AppRoute$SignedInRoute$AccessibilityPermissionRoute.INSTANCE);
        return;
      L_7c:
        AppNavScreenKt.AppNavScreen$lambda$14(2);
        if (if-eqz(AppNavScreenKt.AppNavScreen$lambda$14(..))) goto L_85;
        AppNavScreenKt.AppNavScreen$lambda$18(ContextExtensionKt.isAccessibilityServiceEnabled(..), 0);
      L_85:
        return;
    }

    private static final Unit AppNavScreen$lambda$37$0(vz3 p0) {
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final g AppNavScreen$lambda$38$0(hh p0) {
        p0.getClass();
        zx6.d0(220, 90, 0, 4);
        i.d(zx6.d0(..), 2);
        zx6.d0(90, 0, 0, 6);
        i.e(zx6.d0(..), 2);
        new g(i.d(..), i.e(..));
        return new g(..);
    }

    private static final Unit AppNavScreen$lambda$39$0(AppNavViewModel p0, vz3 p1, AppRoute$AuthRoute$ValuePropRoute p2, yo0 p3, int p4) {
        p2.getClass();
        if (if-eq(p2, 16)) goto L_c;
      L_c:
      L_d:
        p3.V(p4, 0);
        if (if-eqz(gp0.V(..))) goto L_44;
        p3.h(p0);
        p3.h(p1);
        p3.Q();
        if (if-nez(gp0.h(..))) goto L_2a;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_39;
      L_2a:
        new hn(1);
        e = p0;
        i = p1;
        VarHandle.storeStoreFence();
        p3.o0(new hn(..));
      L_39:
        ValuePropScreenKt.ValuePropScreen(0, 0, new hn(..), p3, 0, 3);
      L_44:
        p3.Y();
      L_47:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$0$0$0(AppNavViewModel p0, vz3 p1) {
        p0.isOnboardingIntroPreLoginEnabled();
        if (if-eqz(AppNavViewModel.isOnboardingIntroPreLoginEnabled(..))) goto L_f;
        BackStackExtensionsKt.navigateTo(p1, AppRoute$AuthRoute$EducateWhatIsFlowRoute.INSTANCE, 0);
      L_f:
        BackStackExtensionsKt.navigateTo(p1, AppRoute$AuthRoute$SignUpRoute.INSTANCE, 0);
      L_16:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$1(vz3 p0, AppRoute$AuthRoute$EducateWhatIsFlowRoute p1, yo0 p2, int p3) {
        p1.getClass();
        if (if-eq(p1, 16)) goto L_c;
      L_c:
      L_d:
        p2.V(p3, 0);
        if (if-eqz(gp0.V(..))) goto L_3e;
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_25;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_33;
      L_25:
        new yn(2);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new yn(..));
      L_33:
        EducateWhatIsFlowScreenKt.EducateWhatIsFlowScreen(0, 0, new yn(..), p2, 0, 3);
      L_3e:
        p2.Y();
      L_41:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$1$0$0(vz3 p0) {
        BackStackExtensionsKt.navigateTo(p0, AppRoute$AuthRoute$SignUpRoute.INSTANCE, 0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$10(vz3 p0, AppNavViewModel p1, AppRoute$AuthRoute$ExistingProviderRoute p2, yo0 p3, int p4) {
        p2.getClass();
        if (if-nez(v0)) goto L_20;
        if (if-nez(v0)) goto L_13;
        p3.f(p2);
      L_13:
        p3.h(p2);
      L_1a:
        if (if-eqz(gp0.h(..))) goto L_1e;
      L_1e:
      L_1f:
      L_20:
        if (if-eq(2, 18)) goto L_2a;
      L_2a:
      L_2b:
        p3.V(p4, 0);
        if (if-eqz(gp0.V(..))) goto L_69;
        p2.getEmail();
        p2.getProvider();
        p3.h(p0);
        p3.h(p1);
        p3.Q();
        if (if-nez(gp0.h(..))) goto L_50;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_5f;
      L_50:
        new hn(0);
        i = p0;
        e = p1;
        VarHandle.storeStoreFence();
        p3.o0(new hn(..));
      L_5f:
        AuthExistingProviderScreenKt.AuthExistingProviderScreen(0, AppRoute$AuthRoute$ExistingProviderRoute.getEmail(..), AppRoute$AuthRoute$ExistingProviderRoute.getProvider(..), new hn(..), p3, 0, 1);
      L_69:
        p3.Y();
      L_6c:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$10$0$0(vz3 p0, AppNavViewModel p1) {
        p1.getDefaultSignedOutRoute();
        BackStackExtensionsKt.navigateTo(p0, AppNavViewModel.getDefaultSignedOutRoute(..), 0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$11(Function0 p0, AppNavViewModel p1, Context p2, zt5 p3, vz3 p4, Function0 p5, Function0 p6, Function0 p7, AppRoute$SignedInRoute$OnboardingRoute p8, yo0 p9, int p10) {
        p8.getClass();
        if (if-eq(v4, 16)) goto L_14;
      L_14:
      L_15:
        p9.V(16, 0);
        if (if-eqz(gp0.V(..))) goto L_63;
        p9.h(p1);
        p9.h(p2);
        p9.f(p3);
        p9.h(p4);
        p9.Q();
        if (if-nez(gp0.h(..))) goto L_3e;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_51;
      L_3e:
        new jn(1);
        e = p1;
        i = p2;
        w = p3;
        v = p4;
        VarHandle.storeStoreFence();
        p9.o0(new jn(..));
      L_51:
        OnboardingScreenKt.OnboardingScreen(0, p0, new jn(..), p5, p6, p7, p9, 0, 1);
      L_63:
        p9.Y();
      L_66:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$11$0$0(AppNavViewModel p0, Context p1, zt5 p2, vz3 p3) {
        p0.setOnboardingCompleted();
        ContextExtensionKt.startFlowServiceIfPermitted$default(p1, "onboarding_complete", 0, 2, 0);
        p2.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_3b;
        zt5.getValue(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_1b;
      L_1b:
        CollectionsKt.N(zt5.getValue(..));
        CollectionsKt.I(1, zt5.getValue(..));
        CollectionsKt.I(..).toArray(0);
        Arrays.copyOf(Collection.toArray(..), 0);
        BackStackExtensionsKt.navigateTo(p3, CollectionsKt.N(..), Arrays.copyOf(..));
        p0.consumePendingDeepLinkBackStack();
      L_3b:
        new AppRoute$SignedInRoute$DashboardRoute(0, 1, 0);
        BackStackExtensionsKt.navigateTo(p3, new AppRoute$SignedInRoute$DashboardRoute(..), Arrays.copyOf(..));
      L_45:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$12(AppNavViewModel p0, vz3 p1, Context p2, boolean p3, Function0 p4, Function1 p5, uy3 p6, AppRoute$SignedInRoute$DashboardRoute p7, yo0 p8, int p9) {
        p7.getClass();
        if (if-nez(v3)) goto L_2b;
        if (if-nez(v3)) goto L_1b;
        p8.f(p7);
      L_1b:
        p8.h(p7);
      L_23:
        if (if-eqz(gp0.h(..))) goto L_27;
      L_27:
      L_28:
      L_2b:
      L_2d:
        if (if-eq(v5, 18)) goto L_37;
      L_37:
      L_38:
        p8.V(p9, 0);
        if (if-eqz(gp0.V(..))) goto L_1ab;
        p7.getInitialTab();
        AppNavScreenKt.AppNavScreen$lambda$5(p6);
        p8.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_63;
        new j6(5);
        e = p6;
        VarHandle.storeStoreFence();
        p8.o0(new j6(..));
      L_63:
        p0.getReviewNotificationEvent();
        p8.h(p1);
        p8.Q();
        if (if-nez(gp0.h(..))) goto L_76;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_83;
      L_76:
        new yn(0);
        e = p1;
        VarHandle.storeStoreFence();
        p8.o0(new yn(..));
      L_83:
        p8.h(p1);
        p8.Q();
        if (if-nez(gp0.h(..))) goto L_92;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_9f;
      L_92:
        new yn(1);
        e = p1;
        VarHandle.storeStoreFence();
        p8.o0(new yn(..));
      L_9f:
        p8.h(p1);
        p8.Q();
        if (if-nez(gp0.h(..))) goto L_af;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_bd;
      L_af:
        new yn(3);
        e = p1;
        VarHandle.storeStoreFence();
        p8.o0(new yn(..));
      L_bd:
        p8.h(p1);
        p8.Q();
        if (if-nez(gp0.h(..))) goto L_cd;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_da;
      L_cd:
        new yn(4);
        e = p1;
        VarHandle.storeStoreFence();
        p8.o0(new yn(..));
      L_da:
        p8.h(p1);
        p8.Q();
        if (if-nez(gp0.h(..))) goto L_ea;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_f7;
      L_ea:
        new ln(1);
        e = p1;
        VarHandle.storeStoreFence();
        p8.o0(new ln(..));
      L_f7:
        p8.h(p1);
        p8.Q();
        if (if-nez(gp0.h(..))) goto L_107;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_114;
      L_107:
        new yn(5);
        e = p1;
        VarHandle.storeStoreFence();
        p8.o0(new yn(..));
      L_114:
        p8.h(p2);
        p8.h(p1);
        p8.Q();
        if (if-nez(gp0.h(..))) goto L_129;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_13a;
      L_129:
        new g4(10);
        e = p2;
        i = p1;
        VarHandle.storeStoreFence();
        p8.o0(new g4(..));
      L_13a:
        p8.h(p2);
        p8.Q();
        if (if-nez(gp0.h(..))) goto L_14a;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_157;
      L_14a:
        new s4(4);
        e = p2;
        VarHandle.storeStoreFence();
        p8.o0(new s4(..));
      L_157:
        p8.h(p2);
        p8.Q();
        if (if-nez(gp0.h(..))) goto L_167;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_174;
      L_167:
        new s4(5);
        e = p2;
        VarHandle.storeStoreFence();
        p8.o0(new s4(..));
      L_174:
        p8.h(p1);
        p8.Q();
        if (if-nez(gp0.h(..))) goto L_184;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_193;
      L_184:
        new fn(29);
        e = p1;
        VarHandle.storeStoreFence();
        p8.o0(new fn(..));
      L_193:
        DashboardScreenKt.DashboardScreen(0, AppRoute$SignedInRoute$DashboardRoute.getInitialTab(..), 0, AppNavScreenKt.AppNavScreen$lambda$5(..), new j6(..), AppNavViewModel.getReviewNotificationEvent(..), new yn(..), new yn(..), new yn(..), new yn(..), new ln(..), new yn(..), new g4(..), new s4(..), new s4(..), p3);
      L_1ab:
        p8.Y();
      L_1b0:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$12$0$0(uy3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$6(p0, 0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$12$1$0(vz3 p0) {
        FeedbackReportTab.ReportIssue.ordinal();
        new AppRoute$SignedInRoute$FeedbackReportRoute(Enum.ordinal(..));
        p0.a(new AppRoute$SignedInRoute$FeedbackReportRoute(..));
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$12$10$0(vz3 p0) {
        p0.a(AppRoute$SignedInRoute$StylePersonalizationRoute.INSTANCE);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$12$2$0(vz3 p0) {
        FeedbackReportTab.ShareFeedback.ordinal();
        new AppRoute$SignedInRoute$FeedbackReportRoute(Enum.ordinal(..));
        p0.a(new AppRoute$SignedInRoute$FeedbackReportRoute(..));
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$12$3$0(vz3 p0) {
        p0.a(AppRoute$SignedInRoute$SettingsRoute.INSTANCE);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$12$4$0(vz3 p0) {
        p0.a(AppRoute$SignedInRoute$AccountRoute.INSTANCE);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$12$5$0(vz3 p0, String p1) {
        p1.getClass();
        new AppRoute$SignedInRoute$ReportTranscriptionRoute(p1);
        p0.a(new AppRoute$SignedInRoute$ReportTranscriptionRoute(..));
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$12$6$0(vz3 p0) {
        p0.a(AppRoute$SignedInRoute$AccessibilityPermissionRoute.INSTANCE);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$12$7$0(Context p0, vz3 p1) {
        ContextExtensionKt.startFlowServiceIfPermitted(p0, "accessibility_repair_card", "com.wispr.flowapp.ACTION_REPAIR_ACCESSIBILITY");
        if (if-nez(ContextExtensionKt.startFlowServiceIfPermitted(..))) goto L_f;
        p1.a(AppRoute$SignedInRoute$AccessibilityPermissionRoute.INSTANCE);
      L_f:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$12$8$0(Context p0) {
        AppNavScreenKt.startGhostGuide(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$12$9$0(Context p0) {
        DeviceProtectionManager.INSTANCE.launchAutostartSettings(p0);
        if (if-nez(DeviceProtectionManager.launchAutostartSettings(..))) goto L_b;
        AppNavScreenKt.startGhostGuide(p0);
      L_b:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$13(AppNavViewModel p0, vz3 p1, CoroutineScope p2, Context p3, Function1 p4, uy3 p5, AppRoute$SignedInRoute$SettingsRoute p6, yo0 p7, int p8) {
        p6.getClass();
        if (if-eq(v5, 16)) goto L_17;
      L_17:
      L_18:
        p7.V(16, 0);
        if (if-eqz(gp0.V(..))) goto L_162;
        StringExtensionsKt.appVersionString();
        p0.isWisprFlowUser();
        p7.h(p1);
        p7.Q();
        if (if-nez(gp0.h(..))) goto L_3a;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_4b;
      L_3a:
        new gn(1);
        e = p1;
        i = p5;
        VarHandle.storeStoreFence();
        p7.o0(new gn(..));
      L_4b:
        p7.h(p1);
        p7.Q();
        if (if-nez(gp0.h(..))) goto L_59;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_68;
      L_59:
        new fn(9);
        e = p1;
        VarHandle.storeStoreFence();
        p7.o0(new fn(..));
      L_68:
        p7.h(p1);
        p7.Q();
        if (if-nez(gp0.h(..))) goto L_76;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_85;
      L_76:
        new fn(10);
        e = p1;
        VarHandle.storeStoreFence();
        p7.o0(new fn(..));
      L_85:
        p7.h(p1);
        p7.Q();
        if (if-nez(gp0.h(..))) goto L_93;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_a2;
      L_93:
        new fn(11);
        e = p1;
        VarHandle.storeStoreFence();
        p7.o0(new fn(..));
      L_a2:
        p7.h(p2);
        p7.h(p0);
        p7.h(p1);
        p7.h(p3);
        p7.Q();
        if (if-nez(gp0.h(..))) goto L_c2;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_d5;
      L_c2:
        new jn(0);
        w = p2;
        e = p0;
        v = p1;
        i = p3;
        VarHandle.storeStoreFence();
        p7.o0(new jn(..));
      L_d5:
        p7.h(p1);
        p7.Q();
        if (if-nez(gp0.h(..))) goto L_e5;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_f4;
      L_e5:
        new fn(12);
        e = p1;
        VarHandle.storeStoreFence();
        p7.o0(new fn(..));
      L_f4:
        p7.f(p4);
        p7.Q();
        if (if-nez(gp0.f(..))) goto L_104;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_112;
      L_104:
        new ae(1);
        e = p4;
        VarHandle.storeStoreFence();
        p7.o0(new ae(..));
      L_112:
        p7.h(p1);
        p7.Q();
        if (if-nez(gp0.h(..))) goto L_122;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_131;
      L_122:
        new fn(13);
        e = p1;
        VarHandle.storeStoreFence();
        p7.o0(new fn(..));
      L_131:
        p7.h(p1);
        p7.Q();
        if (if-nez(gp0.h(..))) goto L_141;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_150;
      L_141:
        new fn(14);
        e = p1;
        VarHandle.storeStoreFence();
        p7.o0(new fn(..));
      L_150:
        SettingsScreenKt.SettingsScreen(0, StringExtensionsKt.appVersionString(..), AppNavViewModel.isWisprFlowUser(..), new gn(..), new fn(..), new fn(..), new fn(..), new jn(..), new fn(..), new ae(..), new fn(..), new fn(..), p7, 0, 0, 1);
      L_162:
        0.Y();
      L_167:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$13$0$0(vz3 p0, uy3 p1) {
        AppNavScreenKt.AppNavScreen$lambda$6(p1, 1);
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$13$1$0(vz3 p0) {
        p0.a(AppRoute$SignedInRoute$LanguagesRoute.INSTANCE);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$13$2$0(vz3 p0) {
        p0.a(AppRoute$SignedInRoute$BubbleSizeRoute.INSTANCE);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$13$3$0(vz3 p0) {
        p0.a(AppRoute$SignedInRoute$BubbleOpacityRoute.INSTANCE);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$13$4$0(CoroutineScope p0, AppNavViewModel p1, vz3 p2, Context p3) {
        new AppNavScreenKt$AppNavScreen$20$14$5$1$1(p1, p2, p3, 0);
        BuildersKt.d(p0, 0, 0, new AppNavScreenKt$AppNavScreen$20$14$5$1$1(..), 3);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$13$5$0(vz3 p0) {
        LinkedInConnectSource.SETTINGS.getAnalyticsValue();
        new AppRoute$SignedInRoute$LinkedInConnectRoute(LinkedInConnectSource.getAnalyticsValue(..));
        p0.a(new AppRoute$SignedInRoute$LinkedInConnectRoute(..));
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$13$6$0(Function1 p0) {
        p0.invoke("settings");
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$13$7$0(vz3 p0) {
        p0.a(AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute.INSTANCE);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$13$8$0(vz3 p0) {
        p0.a(AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute.INSTANCE);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$14(vz3 p0, uy3 p1, AppRoute$SignedInRoute$AccessibilityPermissionRoute p2, yo0 p3, int p4) {
        p2.getClass();
        if (if-eq(p2, 16)) goto L_c;
      L_c:
      L_d:
        p3.V(p4, 0);
        if (if-eqz(gp0.V(..))) goto L_7c;
        AppNavScreenKt.AppNavScreen$lambda$11(p1);
        p3.h(p0);
        p3.Q();
        if (if-nez(gp0.h(..))) goto L_29;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_38;
      L_29:
        new fn(19);
        e = p0;
        VarHandle.storeStoreFence();
        p3.o0(new fn(..));
      L_38:
        p3.h(p0);
        p3.Q();
        if (if-nez(gp0.h(..))) goto L_47;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_56;
      L_47:
        new fn(20);
        e = p0;
        VarHandle.storeStoreFence();
        p3.o0(new fn(..));
      L_56:
        p3.h(p0);
        p3.Q();
        if (if-nez(gp0.h(..))) goto L_65;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_74;
      L_65:
        new fn(21);
        e = p0;
        VarHandle.storeStoreFence();
        p3.o0(new fn(..));
      L_74:
        AccessibilityPermissionScreenKt.AccessibilityPermissionScreen(AppNavScreenKt.AppNavScreen$lambda$11(..), new fn(..), new fn(..), new fn(..), p3, 0);
      L_7c:
        p3.Y();
      L_7f:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$14$0$0(vz3 p0) {
        BackStackExtensionsKt.replaceTop(p0, AppRoute$SignedInRoute$AccessibilityLegalRoute.INSTANCE);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$14$1$0(vz3 p0) {
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$14$2$0(vz3 p0) {
        new AppRoute$SignedInRoute$DashboardRoute(0, 1, 0);
        BackStackExtensionsKt.navigateTo(p0, new AppRoute$SignedInRoute$DashboardRoute(..), 0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$15(vz3 p0, uy3 p1, AppRoute$SignedInRoute$AccessibilityLegalRoute p2, yo0 p3, int p4) {
        p2.getClass();
        if (if-eq(p2, 16)) goto L_d;
      L_d:
      L_e:
        p3.V(p4, 0);
        if (if-eqz(gp0.V(..))) goto L_79;
        p3.h(p0);
        p3.Q();
        if (if-nez(gp0.h(..))) goto L_26;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_34;
      L_26:
        new fn(4);
        e = p0;
        VarHandle.storeStoreFence();
        p3.o0(new fn(..));
      L_34:
        p3.h(p0);
        p3.Q();
        if (if-nez(gp0.h(..))) goto L_43;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_51;
      L_43:
        new fn(5);
        e = p0;
        VarHandle.storeStoreFence();
        p3.o0(new fn(..));
      L_51:
        p3.h(p0);
        p3.Q();
        if (if-nez(gp0.h(..))) goto L_60;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_6f;
      L_60:
        new gn(0);
        e = p0;
        i = p1;
        VarHandle.storeStoreFence();
        p3.o0(new gn(..));
      L_6f:
        AccessibilityLegalScreenKt.AccessibilityLegalScreen(0, new fn(..), new fn(..), new gn(..), p3, 0, 1);
      L_79:
        p3.Y();
      L_7c:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$15$0$0(vz3 p0) {
        new AppRoute$SignedInRoute$DashboardRoute(0, 1, 0);
        BackStackExtensionsKt.navigateTo(p0, new AppRoute$SignedInRoute$DashboardRoute(..), 0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$15$1$0(vz3 p0) {
        BackStackExtensionsKt.replaceTop(p0, AppRoute$SignedInRoute$AccessibilityPermissionRoute.INSTANCE);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$15$2$0(vz3 p0, uy3 p1) {
        AppNavScreenKt.AppNavScreen$lambda$12(p1, 1);
        BackStackExtensionsKt.replaceTop(p0, AppRoute$SignedInRoute$AccessibilityPermissionRoute.INSTANCE);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$16(vz3 p0, AppRoute$SignedInRoute$LanguagesRoute p1, yo0 p2, int p3) {
        p1.getClass();
        if (if-eq(p1, 16)) goto L_d;
      L_d:
      L_e:
        p2.V(p3, 0);
        if (if-eqz(gp0.V(..))) goto L_3b;
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_25;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_34;
      L_25:
        new fn(23);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new fn(..));
      L_34:
        LanguagesScreenKt.LanguagesScreen(0, new fn(..), p2, 0, 1);
      L_3b:
        p2.Y();
      L_3e:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$16$0$0(vz3 p0) {
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$17(vz3 p0, AppRoute$SignedInRoute$BubbleSizeRoute p1, yo0 p2, int p3) {
        p1.getClass();
        if (if-eq(p1, 16)) goto L_d;
      L_d:
      L_e:
        p2.V(p3, 0);
        if (if-eqz(gp0.V(..))) goto L_3a;
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_25;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_33;
      L_25:
        new fn(6);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new fn(..));
      L_33:
        BubbleSizeScreenKt.BubbleSizeScreen(0, new fn(..), p2, 0, 1);
      L_3a:
        p2.Y();
      L_3d:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$17$0$0(vz3 p0) {
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$18(vz3 p0, AppRoute$SignedInRoute$BubbleOpacityRoute p1, yo0 p2, int p3) {
        p1.getClass();
        if (if-eq(p1, 16)) goto L_d;
      L_d:
      L_e:
        p2.V(p3, 0);
        if (if-eqz(gp0.V(..))) goto L_3b;
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_25;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_34;
      L_25:
        new fn(17);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new fn(..));
      L_34:
        BubbleOpacityScreenKt.BubbleOpacityScreen(0, new fn(..), p2, 0, 1);
      L_3b:
        p2.Y();
      L_3e:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$18$0$0(vz3 p0) {
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$19(vz3 p0, AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute p1, yo0 p2, int p3) {
        p1.getClass();
        if (if-eq(p1, 16)) goto L_d;
      L_d:
      L_e:
        p2.V(p3, 0);
        if (if-eqz(gp0.V(..))) goto L_3b;
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_25;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_34;
      L_25:
        new fn(18);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new fn(..));
      L_34:
        BillingPlanOverrideInternalScreenKt.BillingPlanOverrideInternalScreen(0, new fn(..), p2, 0, 1);
      L_3b:
        p2.Y();
      L_3e:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$19$0$0(vz3 p0) {
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$2(vz3 p0, AppRoute$AuthRoute$SignUpRoute p1, yo0 p2, int p3) {
        p1.getClass();
        if (if-eq(p1, 16)) goto L_c;
      L_c:
      L_d:
        p2.V(p3, 0);
        if (if-eqz(gp0.V(..))) goto L_60;
        StringExtensionsKt.appVersionString();
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_29;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_37;
      L_29:
        new fn(7);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new fn(..));
      L_37:
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_46;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_55;
      L_46:
        new fn(8);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new fn(..));
      L_55:
        AuthScreenKt.AuthScreen(0, StringExtensionsKt.appVersionString(..), 0, new fn(..), new fn(..), p2, 0, 5);
      L_60:
        p2.Y();
      L_63:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$2$0$0(vz3 p0) {
        p0.a(AppRoute$AuthRoute$SsoRoute.INSTANCE);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$2$1$0(vz3 p0) {
        p0.a(AppRoute$AuthRoute$EmailRoute.INSTANCE);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$20(vz3 p0, AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute p1, yo0 p2, int p3) {
        p1.getClass();
        if (if-eq(p1, 16)) goto L_d;
      L_d:
      L_e:
        p2.V(p3, 0);
        if (if-eqz(gp0.V(..))) goto L_3b;
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_25;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_34;
      L_25:
        new fn(27);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new fn(..));
      L_34:
        WeeklyLimitOverrideInternalScreenKt.WeeklyLimitOverrideInternalScreen(0, new fn(..), p2, 0, 1);
      L_3b:
        p2.Y();
      L_3e:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$20$0$0(vz3 p0) {
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$21(vz3 p0, AppNavViewModel p1, Context p2, Function1 p3, uy3 p4, AppRoute$SignedInRoute$AccountRoute p5, yo0 p6, int p7) {
        p5.getClass();
        if (if-eq(p5, 16)) goto L_c;
      L_c:
      L_d:
        p6.V(p7, 0);
        if (if-eqz(gp0.V(..))) goto L_87;
        p6.h(p0);
        p6.Q();
        if (if-nez(gp0.h(..))) goto L_26;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_35;
      L_26:
        new gn(2);
        e = p0;
        i = p4;
        VarHandle.storeStoreFence();
        p6.o0(new gn(..));
      L_35:
        p6.h(p1);
        p6.h(p0);
        p6.h(p2);
        p6.Q();
        if (if-nez(gp0.h(..))) goto L_4e;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_60;
      L_4e:
        new f4(6);
        i = p1;
        e = p0;
        v = p2;
        VarHandle.storeStoreFence();
        p6.o0(new f4(..));
      L_60:
        p6.f(p3);
        p6.Q();
        if (if-nez(gp0.f(..))) goto L_6f;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_7c;
      L_6f:
        new ae(2);
        e = p3;
        VarHandle.storeStoreFence();
        p6.o0(new ae(..));
      L_7c:
        AccountScreenKt.AccountScreen(0, 0, new gn(..), new f4(..), new ae(..), p6, 0, 3);
      L_87:
        p6.Y();
      L_8a:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$21$0$0(vz3 p0, uy3 p1) {
        AppNavScreenKt.AppNavScreen$lambda$6(p1, 1);
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$21$1$0(AppNavViewModel p0, vz3 p1, Context p2) {
        p0.signOut();
        p0.getDefaultSignedOutRoute();
        BackStackExtensionsKt.navigateTo(p1, AppNavViewModel.getDefaultSignedOutRoute(..), 0);
        Toast.makeText(p2, "You are signed out!", 1);
        Toast.makeText(..).show();
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$21$2$0(Function1 p0) {
        p0.invoke("account");
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$22(vz3 p0, uy3 p1, AppRoute$SignedInRoute$PlanRoute p2, yo0 p3, int p4) {
        p2.getClass();
        if (if-nez(v2)) goto L_29;
        if (if-nez(v2)) goto L_19;
        p3.f(p2);
      L_19:
        p3.h(p2);
      L_21:
        if (if-eqz(gp0.h(..))) goto L_25;
      L_25:
      L_26:
      L_29:
      L_2b:
        if (if-eq(v4, 18)) goto L_35;
      L_35:
      L_36:
        p3.V(18, 0);
        if (if-eqz(gp0.V(..))) goto L_89;
        p2.getSource();
        p2.getAutoOpenPaywall();
        if (if-eq(gp0.V(..), 4)) goto L_58;
        if (if-eqz(p4)) goto L_59;
        p3.h(p2);
        if (if-eqz(gp0.h(..))) goto L_59;
      L_58:
      L_59:
        p3.h(p0);
        p3.Q();
        if (if-nez(gp0.h(..))) goto L_68;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_7c;
      L_68:
        new f4(7);
        i = p2;
        v = p0;
        e = p1;
        VarHandle.storeStoreFence();
        p3.o0(new f4(..));
      L_7c:
        PlanScreenKt.PlanScreen(AppRoute$SignedInRoute$PlanRoute.getSource(..), new f4(..), 0, AppRoute$SignedInRoute$PlanRoute.getAutoOpenPaywall(..), 0, 0, p3, 0, 52);
      L_89:
        p3.Y();
      L_8c:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$22$0$0(AppRoute$SignedInRoute$PlanRoute p0, vz3 p1, uy3 p2) {
        p0.getSource();
        Intrinsics.c(AppRoute$SignedInRoute$PlanRoute.getSource(..), "drawer");
        if (if-eqz(Intrinsics.c(..))) goto L_10;
        AppNavScreenKt.AppNavScreen$lambda$6(p2, 1);
      L_10:
        BackStackExtensionsKt.safeRemoveLast(p1);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$23(vz3 p0, uy3 p1, AppRoute$SignedInRoute$FeedbackReportRoute p2, yo0 p3, int p4) {
        p2.getClass();
        if (if-nez(v0)) goto L_20;
        if (if-nez(v0)) goto L_13;
        p3.f(p2);
      L_13:
        p3.h(p2);
      L_1a:
        if (if-eqz(gp0.h(..))) goto L_1e;
      L_1e:
      L_1f:
      L_20:
        if (if-eq(2, 18)) goto L_29;
      L_29:
      L_2a:
        p3.V(p4, 0);
        if (if-eqz(gp0.V(..))) goto L_63;
        p2.getInitialTab();
        p3.h(p0);
        p3.Q();
        if (if-nez(gp0.h(..))) goto L_46;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_56;
      L_46:
        new gn(3);
        e = p0;
        i = p1;
        VarHandle.storeStoreFence();
        p3.o0(new gn(..));
      L_56:
        FeedbackReportScreenKt.FeedbackReportScreen(0, "2.8.7", AppRoute$SignedInRoute$FeedbackReportRoute.getInitialTab(..), new gn(..), p3, 48, 1);
      L_63:
        p3.Y();
      L_66:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$23$0$0(vz3 p0, uy3 p1) {
        AppNavScreenKt.AppNavScreen$lambda$6(p1, 1);
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$24(vz3 p0, AppRoute$SignedInRoute$ReportTranscriptionRoute p1, yo0 p2, int p3) {
        p1.getClass();
        if (if-nez(v0)) goto L_20;
        if (if-nez(v0)) goto L_13;
        p2.f(p1);
      L_13:
        p2.h(p1);
      L_1a:
        if (if-eqz(gp0.h(..))) goto L_1e;
      L_1e:
      L_1f:
      L_20:
        if (if-eq(2, 18)) goto L_29;
      L_29:
      L_2a:
        p2.V(p3, 0);
        if (if-eqz(gp0.V(..))) goto L_61;
        p1.getTranscriptId();
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_46;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_54;
      L_46:
        new fn(3);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new fn(..));
      L_54:
        ReportTranscriptionScreenKt.ReportTranscriptionScreen(AppRoute$SignedInRoute$ReportTranscriptionRoute.getTranscriptId(..), "2.8.7", 0, new fn(..), p2, 48, 4);
      L_61:
        p2.Y();
      L_64:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$24$0$0(vz3 p0) {
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$25(vz3 p0, AppRoute$SignedInRoute$LinkedInConnectRoute p1, yo0 p2, int p3) {
        p1.getClass();
        if (if-nez(v0)) goto L_21;
        if (if-nez(v0)) goto L_14;
        p2.f(p1);
      L_14:
        p2.h(p1);
      L_1b:
        if (if-eqz(gp0.h(..))) goto L_1f;
      L_1f:
      L_20:
      L_21:
        if (if-eq(2, 18)) goto L_2a;
      L_2a:
      L_2b:
        p2.V(p3, 0);
        if (if-eqz(gp0.V(..))) goto L_64;
        p1.getSource();
        LinkedInConnectSource.Companion.fromAnalyticsValue(AppRoute$SignedInRoute$LinkedInConnectRoute.getSource(..));
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_4d;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_5a;
      L_4d:
        new fn(2);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new fn(..));
      L_5a:
        LinkedInConnectScreenKt.LinkedInConnectScreen(LinkedInConnectSource$Companion.fromAnalyticsValue(..), new fn(..), 0, p2, 0, 4);
      L_64:
        p2.Y();
      L_67:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$25$0$0(vz3 p0) {
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$26(vz3 p0, AppRoute$SignedInRoute$StylePersonalizationRoute p1, yo0 p2, int p3) {
        p1.getClass();
        if (if-eq(p1, 16)) goto L_d;
      L_d:
      L_e:
        p2.V(p3, 0);
        if (if-eqz(gp0.V(..))) goto L_d4;
        p2.j(ih3.a);
        if (if-eqz(p2)) goto L_27;
      L_27:
      L_28:
        if (if-nez(0)) goto L_2d;
        return Unit.a;
      L_2d:
        ls2.n(0, p2);
        0.getDefaultViewModelCreationExtras();
        f35.a.getOrCreateKotlinClass(StylesViewModel.class);
        qc4.A(g35.getOrCreateKotlinClass(..), 0, 0, ls2.n(..), ib2.getDefaultViewModelCreationExtras(..), p2);
        p2.h(qc4.A(..));
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_53;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_5b;
      L_53:
        new AppNavScreenKt$AppNavScreen$20$27$1$1(qc4.A(..), 0);
        p2.o0(new AppNavScreenKt$AppNavScreen$20$27$1$1(..));
      L_5b:
        tj1.d(p2, qc4.A(..), new AppNavScreenKt$AppNavScreen$20$27$1$1(..));
        p2.h(qc4.A(..));
        p2.h(Unit.a);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_71;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_80;
      L_71:
        new en(0);
        e = qc4.A(..);
        i = Unit.a;
        VarHandle.storeStoreFence();
        p2.o0(new en(..));
      L_80:
        u26.a(0, 0, new en(..), p2, 1);
        p2.h(qc4.A(..));
        p2.h(Unit.a);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_96;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_a5;
      L_96:
        new en(1);
        e = qc4.A(..);
        i = Unit.a;
        VarHandle.storeStoreFence();
        p2.o0(new en(..));
      L_a5:
        p2.h(qc4.A(..));
        p2.h(Unit.a);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_b8;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_c8;
      L_b8:
        new en(2);
        e = qc4.A(..);
        i = Unit.a;
        VarHandle.storeStoreFence();
        p2.o0(new en(..));
      L_c8:
        StylePersonalizationScreenKt.StylePersonalizationScreen(new en(..), new en(..), 0, p2, 0, 4);
      L_d4:
        p2.Y();
      L_d8:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$26$1$0(StylesViewModel p0, vz3 p1) {
        p0.cancelPersonalizationIntro();
        BackStackExtensionsKt.safeRemoveLast(p1);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$26$2$0(StylesViewModel p0, vz3 p1) {
        p0.cancelPersonalizationIntro();
        BackStackExtensionsKt.safeRemoveLast(p1);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$26$3$0(StylesViewModel p0, vz3 p1) {
        p0.startPersonalization();
        new AppRoute$SignedInRoute$PersonalizationStepRoute(0);
        p1.a(new AppRoute$SignedInRoute$PersonalizationStepRoute(..));
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$27(lm1 p0, vz3 p1, AppRoute$SignedInRoute$PersonalizationStepRoute p2, yo0 p3, int p4) {
        p2.getClass();
        if (if-nez(v2)) goto L_29;
        if (if-nez(v2)) goto L_19;
        p3.f(p2);
      L_19:
        p3.h(p2);
      L_21:
        if (if-eqz(gp0.h(..))) goto L_25;
      L_25:
      L_26:
      L_29:
      L_2b:
        if (if-eq(v4, 18)) goto L_35;
      L_35:
      L_36:
        p3.V(18, 0);
        if (if-eqz(gp0.V(..))) goto L_1c3;
        p3.j(ih3.a);
        if (if-eqz(18)) goto L_51;
      L_51:
      L_52:
        if (if-nez(0)) goto L_57;
        return Unit.a;
      L_57:
        ls2.n(0, p3);
        0.getDefaultViewModelCreationExtras();
        f35.a.getOrCreateKotlinClass(StylesViewModel.class);
        qc4.A(g35.getOrCreateKotlinClass(..), 0, 0, ls2.n(..), ib2.getDefaultViewModelCreationExtras(..), p3);
        p2.getStepIndex();
        qc4.A(..).getCategoryForStep(AppRoute$SignedInRoute$PersonalizationStepRoute.getStepIndex(..));
        if (if-nez(StylesViewModel.getCategoryForStep(..))) goto L_8d;
        p2.getStepIndex();
        xp5.j(AppRoute$SignedInRoute$PersonalizationStepRoute.getStepIndex(..), "Invalid stepIndex: ");
        FlowLoggerKt.loge$default("AppNavScreen", xp5.j(..), 0, 4, 0);
        BackStackExtensionsKt.safeRemoveLast(Unit.a);
        return Unit.a;
      L_8d:
        xp5.j(..).getStepIndex();
        Integer.valueOf(AppRoute$SignedInRoute$PersonalizationStepRoute.getStepIndex(..));
        p3.h(qc4.A(..));
        Enum.ordinal();
        p3.d(Enum.ordinal(..));
        p3.Q();
        if (if-nez(gp0.h(..))) goto L_ac;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_b4;
      L_ac:
        new AppNavScreenKt$AppNavScreen$20$28$1$1(qc4.A(..), StylesViewModel.getCategoryForStep(..), 0);
        p3.o0(new AppNavScreenKt$AppNavScreen$20$28$1$1(..));
      L_b4:
        tj1.d(p3, Integer.valueOf(..), new AppNavScreenKt$AppNavScreen$20$28$1$1(..));
        p3.j(g.b);
        p3.h(qc4.A(..));
        p3.h(Unit.a);
        p3.h(gp0.j(..));
        p3.Q();
        if (if-nez(gp0.h(..))) goto L_d7;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_df;
      L_d7:
        new AppNavScreenKt$AppNavScreen$20$28$2$1(qc4.A(..), Unit.a, gp0.j(..), 0);
        p3.o0(new AppNavScreenKt$AppNavScreen$20$28$2$1(..));
      L_df:
        tj1.d(p3, qc4.A(..), new AppNavScreenKt$AppNavScreen$20$28$2$1(..));
        qc4.A(..).getPendingStepSelection();
        a.b(StylesViewModel.getPendingStepSelection(..), p3, 0);
        p3.f(qc4.A(..));
        Enum.ordinal();
        p3.d(Enum.ordinal(..));
        p3.Q();
        if (if-nez(gp0.f(..))) goto L_101;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_110;
      L_101:
        new y(4);
        e = qc4.A(..);
        i = StylesViewModel.getCategoryForStep(..);
        VarHandle.storeStoreFence();
        p3.o0(new y(..));
      L_110:
        p3.h(qc4.A(..));
        p3.h(Unit.a);
        p3.Q();
        if (if-nez(gp0.h(..))) goto L_123;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_133;
      L_123:
        new en(3);
        e = qc4.A(..);
        i = Unit.a;
        VarHandle.storeStoreFence();
        p3.o0(new en(..));
      L_133:
        u26.a(0, 0, new en(..), p3, 1);
        xp5.j(..).getStepIndex();
        AppNavScreenKt.AppNavScreen$lambda$39$27$3(a.b(..));
        if (if-nez(AppNavScreenKt.AppNavScreen$lambda$39$27$3(..))) goto L_146;
        qc4.A(..).getStyleForCategory(StylesViewModel.getCategoryForStep(..));
      L_146:
        p3.h(qc4.A(..));
        if (if-eq(0, 4)) goto L_15b;
        if (if-eqz(v15)) goto L_159;
        p3.h(xp5.j(..));
        if (if-eqz(gp0.h(..))) goto L_159;
      L_159:
      L_15b:
      L_15c:
        p3.h(Unit.a);
        p3.Q();
        if (if-nez(gp0.h(..))) goto L_16a;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_17b;
      L_16a:
        new f4(4);
        i = qc4.A(..);
        v = xp5.j(..);
        e = Unit.a;
        VarHandle.storeStoreFence();
        p3.o0(new f4(..));
      L_17b:
        p3.h(qc4.A(..));
        Enum.ordinal();
        p3.d(Enum.ordinal(..));
        if (if-eq(0, 4)) goto L_199;
        if (if-eqz("AppNavScreen")) goto L_198;
        p3.h(xp5.j(..));
        if (if-eqz(gp0.h(..))) goto L_198;
      L_198:
      L_199:
        p3.Q();
        if (if-nez(gp0.h(..))) goto L_1a2;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1b4;
      L_1a2:
        new f4(5);
        i = qc4.A(..);
        v = StylesViewModel.getCategoryForStep(..);
        e = xp5.j(..);
        VarHandle.storeStoreFence();
        p3.o0(new f4(..));
      L_1b4:
        PersonalizationStepScreenKt.PersonalizationStepScreen(StylesViewModel.getCategoryForStep(..), AppRoute$SignedInRoute$PersonalizationStepRoute.getStepIndex(..), StylesViewModel.getStyleForCategory(..), new y(..), new f4(..), new f4(..), 0, p3, 0, 64);
      L_1c3:
        new f4(..).Y();
      L_1c6:
        return Unit.a;
    }

    private static final WritingStyle AppNavScreen$lambda$39$27$3(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final Unit AppNavScreen$lambda$39$27$4$0(StylesViewModel p0, StyleCategory p1, WritingStyle p2) {
        p2.getClass();
        p0.selectPendingStyle(p1, p2);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$27$5$0(StylesViewModel p0, vz3 p1) {
        p0.goBackFromStep();
        BackStackExtensionsKt.safeRemoveLast(p1);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$27$6$0(StylesViewModel p0, AppRoute$SignedInRoute$PersonalizationStepRoute p1, vz3 p2) {
        p1.getStepIndex();
        p0.cancelPersonalization(AppRoute$SignedInRoute$PersonalizationStepRoute.getStepIndex(..));
        new m4(26);
        sk0.x(p2, new m4(..));
        return Unit.a;
    }

    private static final boolean AppNavScreen$lambda$39$27$6$0$0(c04 p0) {
        p0.getClass();
        if (if-nez(v0)) goto L_e;
        if (if-eqz(p0)) goto L_c;
      L_c:
        return 0;
      L_e:
        return 1;
    }

    private static final Unit AppNavScreen$lambda$39$27$7$0(StylesViewModel p0, StyleCategory p1, AppRoute$SignedInRoute$PersonalizationStepRoute p2) {
        p2.getStepIndex();
        p0.commitStepAndAdvance(p1, AppRoute$SignedInRoute$PersonalizationStepRoute.getStepIndex(..));
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$3(vz3 p0, AppRoute$AuthRoute$SsoRoute p1, yo0 p2, int p3) {
        p1.getClass();
        if (if-eq(p1, 16)) goto L_c;
      L_c:
      L_d:
        p2.V(p3, 0);
        if (if-eqz(gp0.V(..))) goto L_3f;
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_25;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_34;
      L_25:
        new fn(22);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new fn(..));
      L_34:
        AuthSsoScreenKt.AuthSsoScreen(0, 0, new fn(..), p2, 0, 3);
      L_3f:
        p2.Y();
      L_42:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$3$0$0(vz3 p0) {
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$4(vz3 p0, AppRoute$AuthRoute$EmailRoute p1, yo0 p2, int p3) {
        p1.getClass();
        if (if-eq(p1, 16)) goto L_d;
      L_d:
      L_e:
        p2.V(p3, 0);
        if (if-eqz(gp0.V(..))) goto L_94;
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_26;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_34;
      L_26:
        new ln(2);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new ln(..));
      L_34:
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_43;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_51;
      L_43:
        new ln(3);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new ln(..));
      L_51:
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_60;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_6d;
      L_60:
        new kn(1);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new kn(..));
      L_6d:
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_7c;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_89;
      L_7c:
        new fn(0);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new fn(..));
      L_89:
        AuthEmailScreenKt.AuthEmailScreen(0, 0, new ln(..), new ln(..), new kn(..), new fn(..), p2, 0, 3);
      L_94:
        p2.Y();
      L_97:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$4$0$0(vz3 p0, String p1) {
        p1.getClass();
        new AppRoute$AuthRoute$EmailSignInRoute(p1);
        p0.a(new AppRoute$AuthRoute$EmailSignInRoute(..));
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$4$1$0(vz3 p0, String p1) {
        p1.getClass();
        new AppRoute$AuthRoute$EmailSignUpRoute(p1);
        p0.a(new AppRoute$AuthRoute$EmailSignUpRoute(..));
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$4$2$0(vz3 p0, String p1, String p2) {
        p1.getClass();
        p2.getClass();
        new AppRoute$AuthRoute$ExistingProviderRoute(p1, p2);
        p0.a(new AppRoute$AuthRoute$ExistingProviderRoute(..));
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$4$3$0(vz3 p0) {
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$5(vz3 p0, AppRoute$AuthRoute$EmailSignInRoute p1, yo0 p2, int p3) {
        p1.getClass();
        if (if-nez(v2)) goto L_29;
        if (if-nez(v2)) goto L_19;
        p2.f(p1);
      L_19:
        p2.h(p1);
      L_21:
        if (if-eqz(gp0.h(..))) goto L_25;
      L_25:
      L_26:
      L_29:
      L_2b:
        if (if-eq(v4, 18)) goto L_35;
      L_35:
      L_36:
        p2.V(18, 0);
        if (if-eqz(gp0.V(..))) goto L_d0;
        p1.getEmail();
        p2.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_58;
        new u6(26);
        p2.o0(new u6(..));
      L_58:
        p2.h(p0);
        if (if-eq(26, 4)) goto L_70;
        if (if-eqz(p3)) goto L_6f;
        p2.h(p1);
        if (if-eqz(gp0.h(..))) goto L_6f;
      L_6f:
      L_70:
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_7a;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_89;
      L_7a:
        new g4(8);
        e = p0;
        i = p1;
        VarHandle.storeStoreFence();
        p2.o0(new g4(..));
      L_89:
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_98;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_a5;
      L_98:
        new ln(0);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new ln(..));
      L_a5:
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_b4;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_c3;
      L_b4:
        new fn(24);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new fn(..));
      L_c3:
        AuthEmailSignInScreenKt.AuthEmailSignInScreen(0, AppRoute$AuthRoute$EmailSignInRoute.getEmail(..), 0, new u6(..), new g4(..), new ln(..), new fn(..), p2, 3072, 5);
      L_d0:
        p2.Y();
      L_d3:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$5$0$0() {
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$5$1$0(vz3 p0, AppRoute$AuthRoute$EmailSignInRoute p1) {
        p1.getEmail();
        new AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute(AppRoute$AuthRoute$EmailSignInRoute.getEmail(..));
        p0.a(new AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute(..));
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$5$2$0(vz3 p0, String p1) {
        p1.getClass();
        new AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute(p1);
        p0.a(new AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute(..));
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$5$3$0(vz3 p0) {
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$6(vz3 p0, AppRoute$AuthRoute$EmailSignUpRoute p1, yo0 p2, int p3) {
        p1.getClass();
        if (if-nez(v2)) goto L_29;
        if (if-nez(v2)) goto L_19;
        p2.f(p1);
      L_19:
        p2.h(p1);
      L_21:
        if (if-eqz(gp0.h(..))) goto L_25;
      L_25:
      L_26:
      L_29:
      L_2b:
        if (if-eq(v4, 18)) goto L_35;
      L_35:
      L_36:
        p2.V(18, 0);
        if (if-eqz(gp0.V(..))) goto L_bb;
        p1.getEmail();
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_54;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_61;
      L_54:
        new kn(0);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new kn(..));
      L_61:
        p2.h(p0);
        if (if-eq(new kn(..), 4)) goto L_76;
        if (if-eqz(p3)) goto L_77;
        p2.h(p1);
        if (if-eqz(gp0.h(..))) goto L_77;
      L_76:
      L_77:
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_81;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_91;
      L_81:
        new g4(7);
        e = p0;
        i = p1;
        VarHandle.storeStoreFence();
        p2.o0(new g4(..));
      L_91:
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_a0;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_af;
      L_a0:
        new fn(16);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new fn(..));
      L_af:
        AuthEmailSignUpScreenKt.AuthEmailSignUpScreen(0, AppRoute$AuthRoute$EmailSignUpRoute.getEmail(..), 0, new kn(..), new g4(..), new fn(..), p2, 0, 5);
      L_bb:
        p2.Y();
      L_be:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$6$0$0(vz3 p0, String p1, String p2) {
        p1.getClass();
        p2.getClass();
        new AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute(p1, p2);
        p0.a(new AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute(..));
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$6$1$0(vz3 p0, AppRoute$AuthRoute$EmailSignUpRoute p1) {
        p1.getEmail();
        new AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute(AppRoute$AuthRoute$EmailSignUpRoute.getEmail(..));
        p0.a(new AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute(..));
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$6$2$0(vz3 p0) {
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$7(vz3 p0, AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute p1, yo0 p2, int p3) {
        p1.getClass();
        if (if-nez(v2)) goto L_29;
        if (if-nez(v2)) goto L_19;
        p2.f(p1);
      L_19:
        p2.h(p1);
      L_21:
        if (if-eqz(gp0.h(..))) goto L_25;
      L_25:
      L_26:
      L_29:
      L_2b:
        if (if-eq(v4, 18)) goto L_35;
      L_35:
      L_36:
        p2.V(18, 0);
        if (if-eqz(gp0.V(..))) goto L_b5;
        p1.getEmail();
        p1.getUserId();
        p2.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_5c;
        new u6(24);
        p2.o0(new u6(..));
      L_5c:
        p2.h(p0);
        if (if-eq(24, 4)) goto L_71;
        if (if-eqz(p3)) goto L_72;
        p2.h(p1);
        if (if-eqz(gp0.h(..))) goto L_72;
      L_71:
      L_72:
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_7c;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_8c;
      L_7c:
        new g4(6);
        e = p0;
        i = p1;
        VarHandle.storeStoreFence();
        p2.o0(new g4(..));
      L_8c:
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_9b;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_a8;
      L_9b:
        new fn(1);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new fn(..));
      L_a8:
        AuthEmailVerificationScreenKt.AuthEmailVerificationScreen(0, AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute.getEmail(..), AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute.getUserId(..), 0, new u6(..), new g4(..), new fn(..), p2, 24576, 9);
      L_b5:
        p2.Y();
      L_b8:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$7$0$0() {
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$7$1$0(vz3 p0, AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute p1) {
        p1.getEmail();
        new AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute(AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute.getEmail(..));
        p0.a(new AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute(..));
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$7$2$0(vz3 p0) {
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$8(vz3 p0, AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute p1, yo0 p2, int p3) {
        p1.getClass();
        if (if-nez(v0)) goto L_20;
        if (if-nez(v0)) goto L_13;
        p2.f(p1);
      L_13:
        p2.h(p1);
      L_1a:
        if (if-eqz(gp0.h(..))) goto L_1e;
      L_1e:
      L_1f:
      L_20:
        if (if-eq(2, 18)) goto L_29;
      L_29:
      L_2a:
        p2.V(p3, 0);
        if (if-eqz(gp0.V(..))) goto L_74;
        p1.getEmail();
        p2.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_4a;
        new u6(25);
        p2.o0(new u6(..));
      L_4a:
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_59;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_68;
      L_59:
        new fn(15);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new fn(..));
      L_68:
        AuthEmailOtpScreenKt.AuthEmailOtpScreen(0, AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute.getEmail(..), 0, new u6(..), new fn(..), p2, 3072, 5);
      L_74:
        p2.Y();
      L_77:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$8$0$0() {
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$8$1$0(vz3 p0) {
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$9(vz3 p0, AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute p1, yo0 p2, int p3) {
        p1.getClass();
        if (if-nez(v0)) goto L_20;
        if (if-nez(v0)) goto L_13;
        p2.f(p1);
      L_13:
        p2.h(p1);
      L_1a:
        if (if-eqz(gp0.h(..))) goto L_1e;
      L_1e:
      L_1f:
      L_20:
        if (if-eq(2, 18)) goto L_29;
      L_29:
      L_2a:
        p2.V(p3, 0);
        if (if-eqz(gp0.V(..))) goto L_7e;
        p1.getEmail();
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_46;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_55;
      L_46:
        new fn(25);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new fn(..));
      L_55:
        p2.h(p0);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_64;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_73;
      L_64:
        new fn(26);
        e = p0;
        VarHandle.storeStoreFence();
        p2.o0(new fn(..));
      L_73:
        AuthForgotPasswordScreenKt.AuthForgotPasswordScreen(0, AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute.getEmail(..), 0, new fn(..), new fn(..), p2, 0, 5);
      L_7e:
        p2.Y();
      L_81:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$9$0$0(vz3 p0) {
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$39$9$1$0(vz3 p0) {
        BackStackExtensionsKt.safeRemoveLast(p0);
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$40(AppNavViewModel p0, Function0 p1, Function0 p2, Function0 p3, Function0 p4, Function1 p5, int p6, int p7, yo0 p8, int p9) {
        ec4.S(v0);
        AppNavScreenKt.AppNavScreen(p0, p1, p2, p3, p4, p5, p8, ec4.S(..), p7);
        return Unit.a;
    }

    private static final boolean AppNavScreen$lambda$5(uy3 p0) {
        p0.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    private static final void AppNavScreen$lambda$6(uy3 p0, boolean p1) {
        Boolean.valueOf(p1);
        p0.setValue(Boolean.valueOf(..));
        return;
    }

    private static final Unit AppNavScreen$lambda$7$0(AppNavViewModel p0, vz3 p1, String p2) {
        p2.getClass();
        p0.isMonetizationEnabled();
        if (if-eqz(AppNavViewModel.isMonetizationEnabled(..))) goto L_1f;
        CollectionsKt.V(p1);
        if (if-nez(CollectionsKt.V(..))) goto L_1f;
        new AppRoute$SignedInRoute$PlanRoute(p2, 0, 0L, v4, 6, 0);
        p1.a(new AppRoute$SignedInRoute$PlanRoute(..));
      L_1f:
        return Unit.a;
    }

    private static final Unit AppNavScreen$lambda$8$0(AppNavViewModel p0, vz3 p1, PlanPageRequest p2) {
        p2.getClass();
        p0.isMonetizationEnabled();
        if (if-eqz(AppNavViewModel.isMonetizationEnabled(..))) goto L_34;
        p2.getSource();
        p2.getAutoOpenPaywall();
        System.nanoTime();
        new AppRoute$SignedInRoute$PlanRoute(PlanPageRequest.getSource(..), PlanPageRequest.getAutoOpenPaywall(..), System.nanoTime(..), v2);
        CollectionsKt.V(p1);
        if (if-eqz(CollectionsKt.V(..))) goto L_31;
        p1.size();
        d.set(vz3.size(..), new AppRoute$SignedInRoute$PlanRoute(..));
      L_31:
        d.a(up5.set(..));
      L_34:
        return Unit.a;
    }

    public static Unit B(AppNavViewModel p0, xk3 p1) {
        AppNavScreenKt.AppNavScreen$lambda$24$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$24$0(..);
    }

    public static Unit B0(vz3 p0, AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute p1, yo0 p2, int p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$8(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$8(..);
    }

    public static Unit C(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$13$1$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$13$1$0(..);
    }

    public static Unit C0(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$24$0$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$24$0$0(..);
    }

    public static Unit D(AppNavViewModel p0, vz3 p1, String p2) {
        AppNavScreenKt.AppNavScreen$lambda$7$0(p0, p1, p2);
        return AppNavScreenKt.AppNavScreen$lambda$7$0(..);
    }

    public static Unit D0() {
        AppNavScreenKt.AppNavScreen$lambda$39$5$0$0();
        return AppNavScreenKt.AppNavScreen$lambda$39$5$0$0(..);
    }

    public static Unit E(vz3 p0, AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute p1, yo0 p2, int p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$20(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$20(..);
    }

    public static Unit E0(AppRoute$SignedInRoute$PlanRoute p0, vz3 p1, uy3 p2) {
        AppNavScreenKt.AppNavScreen$lambda$39$22$0$0(p0, p1, p2);
        return AppNavScreenKt.AppNavScreen$lambda$39$22$0$0(..);
    }

    public static Unit F(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$15$0$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$15$0$0(..);
    }

    public static Unit F0(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$18$0$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$18$0$0(..);
    }

    public static Unit G(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$2$1$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$2$1$0(..);
    }

    public static Unit G0(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$12$6$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$12$6$0(..);
    }

    public static ae1 H(ec3 p0, vz3 p1, Context p2, AppNavViewModel p3, zt5 p4, uy3 p5, uy3 p6, be1 p7) {
        AppNavScreenKt.AppNavScreen$lambda$29$0(p0, p1, p2, p3, p4, p5, p6, p7);
        return AppNavScreenKt.AppNavScreen$lambda$29$0(..);
    }

    public static Unit H0(vz3 p0, String p1, String p2) {
        AppNavScreenKt.AppNavScreen$lambda$39$4$2$0(p0, p1, p2);
        return AppNavScreenKt.AppNavScreen$lambda$39$4$2$0(..);
    }

    public static Unit I(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$37$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$37$0(..);
    }

    public static Unit I0(AppNavViewModel p0, vz3 p1, CoroutineScope p2, Context p3, Function1 p4, uy3 p5, AppRoute$SignedInRoute$SettingsRoute p6, yo0 p7, int p8) {
        AppNavScreenKt.AppNavScreen$lambda$39$13(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return AppNavScreenKt.AppNavScreen$lambda$39$13(..);
    }

    public static Unit J(StylesViewModel p0, vz3 p1) {
        AppNavScreenKt.AppNavScreen$lambda$39$26$1$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$39$26$1$0(..);
    }

    public static Unit J0(vz3 p0, AppRoute$AuthRoute$SsoRoute p1, yo0 p2, int p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$3(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$3(..);
    }

    public static Unit K(vz3 p0, AppRoute$AuthRoute$EducateWhatIsFlowRoute p1, yo0 p2, int p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$1(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$1(..);
    }

    public static Unit K0(AppNavViewModel p0, vz3 p1, PlanPageRequest p2) {
        AppNavScreenKt.AppNavScreen$lambda$8$0(p0, p1, p2);
        return AppNavScreenKt.AppNavScreen$lambda$8$0(..);
    }

    public static Unit L(AppNavViewModel p0, c8 p1) {
        AppNavScreenKt.AppNavScreen$lambda$20$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$20$0(..);
    }

    public static Unit L0(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$8$1$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$8$1$0(..);
    }

    public static Unit M(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$13$3$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$13$3$0(..);
    }

    public static Unit M0(vz3 p0, uy3 p1) {
        AppNavScreenKt.AppNavScreen$lambda$39$13$0$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$39$13$0$0(..);
    }

    public static Unit N(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$14$1$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$14$1$0(..);
    }

    public static Unit N0(vz3 p0, AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute p1, yo0 p2, int p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$9(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$9(..);
    }

    public static Unit O(vz3 p0, AppRoute$AuthRoute$EmailSignInRoute p1) {
        AppNavScreenKt.AppNavScreen$lambda$39$5$1$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$39$5$1$0(..);
    }

    public static Unit O0(vz3 p0, AppRoute$SignedInRoute$LinkedInConnectRoute p1, yo0 p2, int p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$25(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$25(..);
    }

    public static Unit P(vz3 p0, AppRoute$AuthRoute$SignUpRoute p1, yo0 p2, int p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$2(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$2(..);
    }

    public static Unit P0(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$16$0$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$16$0$0(..);
    }

    public static Unit Q(vz3 p0, String p1) {
        AppNavScreenKt.AppNavScreen$lambda$39$5$2$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$39$5$2$0(..);
    }

    public static Unit Q0(vz3 p0, AppNavViewModel p1) {
        AppNavScreenKt.AppNavScreen$lambda$39$0$0$0(p1, p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$0$0$0(..);
    }

    public static Unit R(vz3 p0, AppNavViewModel p1, AppRoute$AuthRoute$ExistingProviderRoute p2, yo0 p3, int p4) {
        AppNavScreenKt.AppNavScreen$lambda$39$10(p0, p1, p2, p3, p4);
        return AppNavScreenKt.AppNavScreen$lambda$39$10(..);
    }

    public static Unit R0(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$14$0$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$14$0$0(..);
    }

    public static Unit S() {
        AppNavScreenKt.AppNavScreen$lambda$2$0();
        return AppNavScreenKt.AppNavScreen$lambda$2$0(..);
    }

    public static Unit S0(Function1 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$13$6$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$13$6$0(..);
    }

    public static Unit T(vz3 p0, String p1) {
        AppNavScreenKt.AppNavScreen$lambda$39$4$0$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$39$4$0$0(..);
    }

    public static Unit T0(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$12$4$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$12$4$0(..);
    }

    public static Unit U(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$1$0$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$1$0$0(..);
    }

    public static Unit U0() {
        AppNavScreenKt.AppNavScreen$lambda$1$0();
        return AppNavScreenKt.AppNavScreen$lambda$1$0(..);
    }

    public static Unit V(AppNavViewModel p0, vz3 p1, Context p2) {
        AppNavScreenKt.AppNavScreen$lambda$39$21$1$0(p0, p1, p2);
        return AppNavScreenKt.AppNavScreen$lambda$39$21$1$0(..);
    }

    public static Unit V0(StylesViewModel p0, vz3 p1) {
        AppNavScreenKt.AppNavScreen$lambda$39$27$5$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$39$27$5$0(..);
    }

    public static Unit W(vz3 p0, AppRoute$AuthRoute$EmailSignInRoute p1, yo0 p2, int p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$5(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$5(..);
    }

    public static Unit W0(vz3 p0, AppRoute$SignedInRoute$LanguagesRoute p1, yo0 p2, int p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$16(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$16(..);
    }

    public static Unit X(vz3 p0, AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute p1) {
        AppNavScreenKt.AppNavScreen$lambda$39$7$1$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$39$7$1$0(..);
    }

    public static Unit X0(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$12$3$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$12$3$0(..);
    }

    public static Unit Y(Context p0, vz3 p1) {
        AppNavScreenKt.AppNavScreen$lambda$39$12$7$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$39$12$7$0(..);
    }

    public static Unit Y0(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$12$1$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$12$1$0(..);
    }

    public static Unit Z(Function0 p0, AppNavViewModel p1, Context p2, uy3 p3, vz3 p4, Function0 p5, Function0 p6, Function0 p7, AppRoute$SignedInRoute$OnboardingRoute p8, yo0 p9, int p10) {
        AppNavScreenKt.AppNavScreen$lambda$39$11(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return AppNavScreenKt.AppNavScreen$lambda$39$11(..);
    }

    public static Unit Z0(vz3 p0, AppRoute$SignedInRoute$ReportTranscriptionRoute p1, yo0 p2, int p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$24(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$24(..);
    }

    public static Unit a(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$4$3$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$4$3$0(..);
    }

    public static Unit a0(AppNavViewModel p0, vz3 p1, Context p2, boolean p3, Function0 p4, Function1 p5, uy3 p6, AppRoute$SignedInRoute$DashboardRoute p7, yo0 p8, int p9) {
        AppNavScreenKt.AppNavScreen$lambda$39$12(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9);
        return AppNavScreenKt.AppNavScreen$lambda$39$12(..);
    }

    public static Unit a1(Function1 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$21$2$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$21$2$0(..);
    }

    public static final void access$AppNavScreen$lambda$15(uy3 p0, boolean p1) {
        AppNavScreenKt.AppNavScreen$lambda$15(p0, p1);
        return;
    }

    public static final GhostKind access$AppNavScreen$lambda$22(zt5 p0) {
        AppNavScreenKt.AppNavScreen$lambda$22(p0);
        return AppNavScreenKt.AppNavScreen$lambda$22(..);
    }

    public static Unit b(lm1 p0, vz3 p1, AppRoute$SignedInRoute$PersonalizationStepRoute p2, yo0 p3, int p4) {
        AppNavScreenKt.AppNavScreen$lambda$39$27(p0, p1, p2, p3, p4);
        return AppNavScreenKt.AppNavScreen$lambda$39$27(..);
    }

    public static Unit b0(CoroutineScope p0, AppNavViewModel p1, vz3 p2, Context p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$13$4$0(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$13$4$0(..);
    }

    public static Unit b1(vz3 p0, AppRoute$AuthRoute$EmailSignUpRoute p1) {
        AppNavScreenKt.AppNavScreen$lambda$39$6$1$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$39$6$1$0(..);
    }

    public static Unit c(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$17$0$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$17$0$0(..);
    }

    public static Unit c0(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$6$2$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$6$2$0(..);
    }

    public static Unit c1(StylesViewModel p0, AppRoute$SignedInRoute$PersonalizationStepRoute p1, vz3 p2) {
        AppNavScreenKt.AppNavScreen$lambda$39$27$6$0(p0, p1, p2);
        return AppNavScreenKt.AppNavScreen$lambda$39$27$6$0(..);
    }

    public static g d(hh p0) {
        AppNavScreenKt.AppNavScreen$lambda$38$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$38$0(..);
    }

    public static Unit d0() {
        AppNavScreenKt.AppNavScreen$lambda$39$8$0$0();
        return AppNavScreenKt.AppNavScreen$lambda$39$8$0$0(..);
    }

    public static Unit d1(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$13$2$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$13$2$0(..);
    }

    public static Unit e(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$3$0$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$3$0$0(..);
    }

    public static Unit e0(StylesViewModel p0, StyleCategory p1, AppRoute$SignedInRoute$PersonalizationStepRoute p2) {
        AppNavScreenKt.AppNavScreen$lambda$39$27$7$0(p0, p1, p2);
        return AppNavScreenKt.AppNavScreen$lambda$39$27$7$0(..);
    }

    public static Unit e1(vz3 p0, AppNavViewModel p1) {
        AppNavScreenKt.AppNavScreen$lambda$39$10$0$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$39$10$0$0(..);
    }

    public static Unit f(vz3 p0, AppNavViewModel p1, Context p2, Function1 p3, uy3 p4, AppRoute$SignedInRoute$AccountRoute p5, yo0 p6, int p7) {
        AppNavScreenKt.AppNavScreen$lambda$39$21(p0, p1, p2, p3, p4, p5, p6, p7);
        return AppNavScreenKt.AppNavScreen$lambda$39$21(..);
    }

    public static Unit f0(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$14$2$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$14$2$0(..);
    }

    public static Unit f1(vz3 p0, AppRoute$SignedInRoute$BubbleOpacityRoute p1, yo0 p2, int p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$18(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$18(..);
    }

    public static Unit g(vz3 p0, String p1) {
        AppNavScreenKt.AppNavScreen$lambda$39$4$1$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$39$4$1$0(..);
    }

    public static Unit g0(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$25$0$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$25$0$0(..);
    }

    public static Unit g1(vz3 p0, AppRoute$AuthRoute$EmailRoute p1, yo0 p2, int p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$4(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$4(..);
    }

    public static Unit h() {
        AppNavScreenKt.AppNavScreen$lambda$0$0();
        return AppNavScreenKt.AppNavScreen$lambda$0$0(..);
    }

    public static Unit h0(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$13$8$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$13$8$0(..);
    }

    public static Unit h1(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$13$7$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$13$7$0(..);
    }

    public static Unit i() {
        AppNavScreenKt.AppNavScreen$lambda$39$7$0$0();
        return AppNavScreenKt.AppNavScreen$lambda$39$7$0$0(..);
    }

    public static Unit i0(vz3 p0, uy3 p1, AppRoute$SignedInRoute$AccessibilityLegalRoute p2, yo0 p3, int p4) {
        AppNavScreenKt.AppNavScreen$lambda$39$15(p0, p1, p2, p3, p4);
        return AppNavScreenKt.AppNavScreen$lambda$39$15(..);
    }

    public static Unit j(vz3 p0, AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute p1, yo0 p2, int p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$19(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$19(..);
    }

    public static Unit j0(AppNavViewModel p0, Context p1, zt5 p2, vz3 p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$11$0$0(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$11$0$0(..);
    }

    public static Unit k(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$12$2$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$12$2$0(..);
    }

    public static Unit k0(StylesViewModel p0, vz3 p1) {
        AppNavScreenKt.AppNavScreen$lambda$39$26$3$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$39$26$3$0(..);
    }

    public static Unit l(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$13$5$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$13$5$0(..);
    }

    public static Unit l0(vz3 p0, AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute p1, yo0 p2, int p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$7(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$7(..);
    }

    public static Unit m(Context p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$12$8$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$12$8$0(..);
    }

    public static Unit m0(AppNavViewModel p0, Function0 p1, Function0 p2, Function0 p3, Function0 p4, Function1 p5, int p6, int p7, yo0 p8, int p9) {
        AppNavScreenKt.AppNavScreen$lambda$40(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9);
        return AppNavScreenKt.AppNavScreen$lambda$40(..);
    }

    public static Unit n(vz3 p0, AppRoute$AuthRoute$EmailSignUpRoute p1, yo0 p2, int p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$6(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$6(..);
    }

    public static Unit n0(uy3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$12$0$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$12$0$0(..);
    }

    public static Unit o(vz3 p0, uy3 p1, AppRoute$SignedInRoute$FeedbackReportRoute p2, yo0 p3, int p4) {
        AppNavScreenKt.AppNavScreen$lambda$39$23(p0, p1, p2, p3, p4);
        return AppNavScreenKt.AppNavScreen$lambda$39$23(..);
    }

    public static Unit o0(vz3 p0, uy3 p1, AppRoute$SignedInRoute$AccessibilityPermissionRoute p2, yo0 p3, int p4) {
        AppNavScreenKt.AppNavScreen$lambda$39$14(p0, p1, p2, p3, p4);
        return AppNavScreenKt.AppNavScreen$lambda$39$14(..);
    }

    public static Unit p(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$19$0$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$19$0$0(..);
    }

    public static Unit p0(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$9$0$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$9$0$0(..);
    }

    public static Unit q(vz3 p0, uy3 p1) {
        AppNavScreenKt.AppNavScreen$lambda$39$15$2$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$39$15$2$0(..);
    }

    public static Unit q0(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$9$1$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$9$1$0(..);
    }

    public static Unit r(boolean p0) {
        AppNavScreenKt.AppNavScreen$lambda$19$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$19$0(..);
    }

    public static Unit r0(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$7$2$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$7$2$0(..);
    }

    public static Unit s(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$15$1$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$15$1$0(..);
    }

    public static Unit s0(vz3 p0, String p1) {
        AppNavScreenKt.AppNavScreen$lambda$39$12$5$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$39$12$5$0(..);
    }

    private static final void startGhostGuide(Context p0) {
        AccessibilityHealthState.INSTANCE.getSurfacedGhostKind();
        StateFlow.getValue();
        AccessibilitySettingsPipActivity$Companion.newIntent(p0, AccessibilitySettingsPipActivity$PipContentMode.GHOST_GUIDE, StateFlow.getValue(..));
        p0.startActivity(AccessibilitySettingsPipActivity$Companion.newIntent(..));
        return;
    }

    public static Unit t(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$2$0$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$2$0$0(..);
    }

    public static Unit t0(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$5$3$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$5$3$0(..);
    }

    public static Unit u(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$20$0$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$20$0$0(..);
    }

    public static Unit u0(vz3 p0, uy3 p1, AppRoute$SignedInRoute$PlanRoute p2, yo0 p3, int p4) {
        AppNavScreenKt.AppNavScreen$lambda$39$22(p0, p1, p2, p3, p4);
        return AppNavScreenKt.AppNavScreen$lambda$39$22(..);
    }

    public static Unit v(vz3 p0, AppRoute$SignedInRoute$StylePersonalizationRoute p1, yo0 p2, int p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$26(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$26(..);
    }

    public static Unit v0(vz3 p0, AppRoute$SignedInRoute$BubbleSizeRoute p1, yo0 p2, int p3) {
        AppNavScreenKt.AppNavScreen$lambda$39$17(p0, p1, p2, p3);
        return AppNavScreenKt.AppNavScreen$lambda$39$17(..);
    }

    public static Unit w(Context p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$12$9$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$12$9$0(..);
    }

    public static Unit w0(AppNavViewModel p0, vz3 p1, AppRoute$AuthRoute$ValuePropRoute p2, yo0 p3, int p4) {
        AppNavScreenKt.AppNavScreen$lambda$39$0(p0, p1, p2, p3, p4);
        return AppNavScreenKt.AppNavScreen$lambda$39$0(..);
    }

    public static Unit x(StylesViewModel p0, vz3 p1) {
        AppNavScreenKt.AppNavScreen$lambda$39$26$2$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$39$26$2$0(..);
    }

    public static Unit x0(vz3 p0, uy3 p1) {
        AppNavScreenKt.AppNavScreen$lambda$39$23$0$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$39$23$0$0(..);
    }

    public static Unit y(vz3 p0) {
        AppNavScreenKt.AppNavScreen$lambda$39$12$10$0(p0);
        return AppNavScreenKt.AppNavScreen$lambda$39$12$10$0(..);
    }

    public static Unit y0(vz3 p0, uy3 p1) {
        AppNavScreenKt.AppNavScreen$lambda$39$21$0$0(p0, p1);
        return AppNavScreenKt.AppNavScreen$lambda$39$21$0$0(..);
    }

    public static void z(vz3 p0, Context p1, AppNavViewModel p2, zt5 p3, uy3 p4, uy3 p5, ec3 p6, Lifecycle$Event p7) {
        AppNavScreenKt.AppNavScreen$lambda$29$0$0(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static Unit z0(vz3 p0, String p1, String p2) {
        AppNavScreenKt.AppNavScreen$lambda$39$6$0$0(p0, p1, p2);
        return AppNavScreenKt.AppNavScreen$lambda$39$6$0$0(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavViewModel
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavViewModel extends yg {
    public static final int $stable = 0;
    public static final String AUTH_ERROR_REASON_PARAMETER = "reason";
    private static final AppNavViewModel$Companion Companion = null;
    public static final String KEY_PLAN_PAGE_REQUEST = "plan_page_request";
    public static final String LINKEDIN_CONNECT_PATH_SEGMENT = "connect";
    public static final String LINKEDIN_ERROR_PATH_SEGMENT = "error";
    public static final String LINKEDIN_SUCCESS_PATH_SEGMENT = "success";
    private final Channel _ghostUpdateActionEvent;
    private final MutableStateFlow _isResolvingAuthDeepLink;
    private final MutableStateFlow _pendingDeepLinkBackStack;
    private final Channel _reviewNotificationEvent;
    private final AnalyticsInteractor analyticsInteractor;
    private final AppNavInteractor appNavInteractor;
    private final AuthSessionStore authSessionStore;
    private final AuthenticatorRepository authenticatorRepository;
    private final DictationStateManager dictationStateManager;
    private final AtomicBoolean firstAppLaunchEnqueued;
    private final Flow ghostUpdateActionEvent;
    private Uri handledAuthDeepLink;
    private final InAppUpdateGate inAppUpdateGate;
    private final StateFlow ipBlockStateFlow;
    private final StateFlow isResolvingAuthDeepLink;
    private final LinkedInConnectManager linkedInConnectManager;
    private final MonetizationGate monetizationGate;
    private final OnboardingRepository onboardingRepository;
    private final OnboardingStepOrder onboardingStepOrder;
    private final StateFlow pendingDeepLinkBackStack;
    private final StateFlow planPageRequest;
    private final PurchaseInteractor purchaseInteractor;
    private final Flow reviewNotificationEvent;
    private final rb5 savedStateHandle;
    private final SharedPrefsManager sharedPrefsManager;
    private final StylesInteractor stylesInteractor;
    private final ValuePropInteractor valuePropInteractor;
    private final WeeklyWordLimitsEnrollmentCoordinator weeklyWordLimitsEnrollment;

    static <clinit>() {
        new AppNavViewModel$Companion(0);
        Companion = new AppNavViewModel$Companion(..);
        $stable = 8;
        return;
    }

    public AppNavViewModel(Application p0, AppNavInteractor p1, AnalyticsInteractor p2, AuthenticatorRepository p3, rb5 p4, AuthSessionStore p5, OnboardingRepository p6, OnboardingStepOrder p7, SharedPrefsManager p8, ValuePropInteractor p9, LinkedInConnectManager p10, InAppUpdateGate p11, DictationStateManager p12, MonetizationGate p13, PurchaseInteractor p14, WeeklyWordLimitsEnrollmentCoordinator p15, StylesInteractor p16, ts2 p17) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        p11.getClass();
        p12.getClass();
        p13.getClass();
        p14.getClass();
        p15.getClass();
        p16.getClass();
        p17.getClass();
        new yg(p0);
        appNavInteractor = p1;
        analyticsInteractor = p2;
        authenticatorRepository = p3;
        savedStateHandle = p4;
        authSessionStore = p5;
        onboardingRepository = p6;
        onboardingStepOrder = p7;
        sharedPrefsManager = p8;
        valuePropInteractor = p9;
        linkedInConnectManager = p10;
        inAppUpdateGate = p11;
        dictationStateManager = p12;
        monetizationGate = p13;
        purchaseInteractor = p14;
        weeklyWordLimitsEnrollment = p15;
        stylesInteractor = p16;
        p17.b();
        ipBlockStateFlow = ts2.b(..);
        StateFlowKt.a(0);
        _pendingDeepLinkBackStack = StateFlowKt.a(..);
        FlowKt.b(StateFlowKt.a(..));
        pendingDeepLinkBackStack = FlowKt.b(..);
        new AtomicBoolean(0);
        firstAppLaunchEnqueued = new AtomicBoolean(..);
        StateFlowKt.a(Boolean.FALSE);
        _isResolvingAuthDeepLink = StateFlowKt.a(..);
        FlowKt.b(StateFlowKt.a(..));
        isResolvingAuthDeepLink = FlowKt.b(..);
        ChannelKt.a(-2, 6, 0);
        _reviewNotificationEvent = ChannelKt.a(..);
        FlowKt.D(ChannelKt.a(..));
        reviewNotificationEvent = FlowKt.D(..);
        w.containsKey("plan_page_request");
        if (if-eqz(Map.containsKey(..))) goto L_cb;
        w.get("plan_page_request");
        if (if-nez(LinkedHashMap.get(..))) goto L_c4;
        e.containsKey("plan_page_request");
        if (if-nez(Map.containsKey(..))) goto L_b9;
        e.put("plan_page_request", 0);
      L_b9:
        e.get("plan_page_request");
        StateFlowKt.a(LinkedHashMap.get(..));
        w.put("plan_page_request", StateFlowKt.a(..));
      L_c4:
        FlowKt.b(StateFlowKt.a(..));
      L_cb:
        LinkedHashMap.get("plan_page_request");
        if (if-nez(LinkedHashMap.get(..))) goto L_e9;
        e.containsKey("plan_page_request");
        if (if-nez(Map.containsKey(..))) goto L_de;
        e.put("plan_page_request", 0);
      L_de:
        e.get("plan_page_request");
        StateFlowKt.a(LinkedHashMap.get(..));
        Map.put("plan_page_request", StateFlowKt.a(..));
      L_e9:
        FlowKt.b(StateFlowKt.a(..));
      L_ef:
        planPageRequest = FlowKt.b(..);
        fp6.a(new yg(..));
        new AppNavViewModel$1(new yg(..), 0);
        BuildersKt.d(fp6.a(..), 0, 0, new AppNavViewModel$1(..), 3);
        ChannelKt.a(-2, 6, 0);
        _ghostUpdateActionEvent = ChannelKt.a(..);
        FlowKt.D(ChannelKt.a(..));
        ghostUpdateActionEvent = FlowKt.D(..);
        return;
    }

    public static Unit a(AppNavViewModel p0) {
        AppNavViewModel.onActivityCreated$lambda$0$0(p0);
        return AppNavViewModel.onActivityCreated$lambda$0$0(..);
    }

    public static final AnalyticsInteractor access$getAnalyticsInteractor$p(AppNavViewModel p0) {
        return analyticsInteractor;
    }

    public static final AuthenticatorRepository access$getAuthenticatorRepository$p(AppNavViewModel p0) {
        return authenticatorRepository;
    }

    public static final MutableStateFlow access$get_isResolvingAuthDeepLink$p(AppNavViewModel p0) {
        return _isResolvingAuthDeepLink;
    }

    public static Unit b(AppNavViewModel p0, String p1) {
        AppNavViewModel.handleAuthDeepLink$lambda$3(p0, p1);
        return AppNavViewModel.handleAuthDeepLink$lambda$3(..);
    }

    public static boolean c(Uri p0, AppNavViewModel p1) {
        AppNavViewModel.handleAuthDeepLink$lambda$2(p0, p1);
        return AppNavViewModel.handleAuthDeepLink$lambda$2(..);
    }

    public static Unit d(SharedPreferences$Editor p0) {
        AppNavViewModel.onAccessibilityServiceForegroundCheck$lambda$0$0(p0);
        return AppNavViewModel.onAccessibilityServiceForegroundCheck$lambda$0$0(..);
    }

    private final void handleAuthDeepLink(Uri p0) {
        p0.getPath();
        p0.getQueryParameterNames();
        b.a(Uri.getQueryParameterNames(..));
      L_16:
        if (if-eqz(Result.e)) goto L_1c;
      L_1c:
        if (if-nez(0)) goto L_22;
      L_22:
        p0.getQueryParameter("reason");
        b.a(Uri.getQueryParameter(..));
      L_31:
        if (if-eqz(Result.e)) goto L_36;
      L_36:
        new g4(11);
        e = p0;
        i = this;
        VarHandle.storeStoreFence();
        new AppNavViewModel$handleAuthDeepLink$route$4(authenticatorRepository);
        new AppNavViewModel$handleAuthDeepLink$route$5(authSessionStore);
        new wn(1);
        e = this;
        VarHandle.storeStoreFence();
        AuthLinkRoutingKt.routeAuthLink(Uri.getPath(..), EmptySet.d, 0, new g4(..), new AppNavViewModel$handleAuthDeepLink$route$4(..), new AppNavViewModel$handleAuthDeepLink$route$5(..), new wn(..));
        AuthLinkRoutingKt.routeAuthLink(..).ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_103;
        if (if-eq(Enum.ordinal(..), 2)) goto L_fa;
        if (if-ne(Enum.ordinal(..), 3)) goto L_f6;
        handledAuthDeepLink = p0;
        p0.getQueryParameter("refresh_token");
        p0.getQueryParameter("access_token");
        AppNavViewModel.toAuthProvider(p0);
        KotlinExtensionKt.tag(this);
        new StringBuilder("#auth: auth deep link for ");
        new StringBuilder(..).append(AppNavViewModel.toAuthProvider(..));
        new StringBuilder(..).append(", tokens [REDACTED]");
        new StringBuilder(..).toString();
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), StringBuilder.toString(..));
        if (if-eqz(Uri.getQueryParameter(..))) goto L_eb;
        if (if-eqz(Uri.getQueryParameter(..))) goto L_eb;
        authSessionStore.c();
        authenticatorRepository.E0(AppNavViewModel.toAuthProvider(..));
        new MapBuilder();
        if (if-eqz(AppNavViewModel.toAuthProvider(..))) goto L_c4;
        AnalyticsEvent$Property.getKey();
        AppNavViewModel.toAuthProvider(..).a();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), c.a(..));
      L_c4:
        new MapBuilder(..).b();
        new AnalyticsEvent$AuthAnalyticsEvent$DeepLinkReceived(MapBuilder.b(..));
        AnalyticsInteractor.captureWhenReady$default(analyticsInteractor, new AnalyticsEvent$AuthAnalyticsEvent$DeepLinkReceived(..), 0, 0, 6, 0);
        _isResolvingAuthDeepLink.setValue(Boolean.TRUE);
        fp6.a(this);
        new AppNavViewModel$handleAuthDeepLink$2(this, Uri.getQueryParameter(..), Uri.getQueryParameter(..), AppNavViewModel.toAuthProvider(..), 0);
        BuildersKt.d(fp6.a(..), 0, 0, new AppNavViewModel$handleAuthDeepLink$2(..), 3);
      L_eb:
        KotlinExtensionKt.tag(this);
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(..), "#auth: missing tokens in auth deep link", 0, 4, 0);
      L_f6:
        ra0.d();
        return;
      L_fa:
        KotlinExtensionKt.tag(this);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), "#auth: ignoring replayed auth deep link");
      L_103:
        return;
    }

    private static final boolean handleAuthDeepLink$lambda$2(Uri p0, AppNavViewModel p1) {
        Intrinsics.c(p0, handledAuthDeepLink);
        return Intrinsics.c(..);
    }

    private static final Unit handleAuthDeepLink$lambda$3(AppNavViewModel p0, String p1) {
        p1.getClass();
        KotlinExtensionKt.tag(p0);
        db0.j("#auth: auth error link refused (", p1, ")");
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(..), db0.j(..), 0, 4, 0);
        AuthSignalTelemetry.a.k(p1);
        return Unit.a;
    }

    public static void handleDeepLink$default(AppNavViewModel p0, Intent p1, boolean p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        p0.handleDeepLink(p1, 0);
        return;
    }

    private final void handleLinkedInConnectDeepLink(Uri p0) {
        p0.getPathSegments();
        if (if-nez(Uri.getPathSegments(..))) goto L_8;
      L_8:
        CollectionsKt.V(EmptyList.d);
        Intrinsics.c(CollectionsKt.V(..), "success");
        if (if-eqz(Intrinsics.c(..))) goto L_2c;
        KotlinExtensionKt.tag(this);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), "#linkedin: connect callback success");
        p0.toString();
        Uri.toString(..).getClass();
        linkedInConnectManager.onConnectSuccessDeepLink(Uri.toString(..));
        return;
      L_2c:
        Intrinsics.c(KotlinExtensionKt.tag(..), "error");
        if (if-eqz(Intrinsics.c(..))) goto L_67;
        Uri.toString(..).getQueryParameter("reason");
        b.a(Uri.getQueryParameter(..));
      L_45:
        if (if-eqz(Result.e)) goto L_4a;
      L_4a:
      L_4b:
        LinkedInModelsKt.normalizeCallbackFailureReason(b.a(..));
        KotlinExtensionKt.tag(linkedInConnectManager);
        g.y("#linkedin: connect callback error reason=", LinkedInModelsKt.normalizeCallbackFailureReason(..), KotlinExtensionKt.tag(..));
        Uri.toString(..).toString();
        Uri.toString(..).getClass();
        linkedInConnectManager.onConnectErrorDeepLink(Uri.toString(..), LinkedInModelsKt.normalizeCallbackFailureReason(..));
        return;
      L_67:
        KotlinExtensionKt.tag(linkedInConnectManager);
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(..), "#linkedin: connect callback with no outcome segment, ignoring", KotlinExtensionKt.tag(..), 4, KotlinExtensionKt.tag(..));
        return;
    }

    private final void handleMarketingRedirectDeepLink(Uri p0) {
        p0.getPathSegments();
        if (if-nez(Uri.getPathSegments(..))) goto L_8;
      L_8:
        MarketingDeepLinkRoutingKt.marketingRedirectBackStack(EmptyList.d);
        KotlinExtensionKt.tag(this);
        ok0.p(MarketingDeepLinkRoutingKt.marketingRedirectBackStack(..), 10);
        new ArrayList(ok0.p(..));
        Iterable.iterator();
      L_1f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3d;
        Iterable.iterator(..).next();
        Iterator.next(..).getClass();
        f35.a.getOrCreateKotlinClass(Object.getClass(..));
        g35.getOrCreateKotlinClass(..).getSimpleName();
        new ArrayList(..).add(nz2.getSimpleName(..));
      L_3d:
        new StringBuilder("#deeplink: marketing redirect segments=");
        new StringBuilder(..).append(EmptyList.d);
        new StringBuilder(..).append(" -> ");
        new StringBuilder(..).append(new ArrayList(..));
        new StringBuilder(..).toString();
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), StringBuilder.toString(..));
        _pendingDeepLinkBackStack.setValue(MarketingDeepLinkRoutingKt.marketingRedirectBackStack(..));
        return;
    }

    private final boolean isAuthDeepLink(Uri p0) {
        p0.getHost();
        d.n(Uri.getHost(..), "auth", 0);
        if (if-eqz(d.n(..))) goto L_1d;
        p0.getScheme();
        if (if-eqz(Uri.getScheme(..))) goto L_1d;
        d.t(Uri.getScheme(..), "wispr-flow", 0);
        if (if-ne(d.t(..), 1)) goto L_1d;
        return 1;
      L_1d:
        return 0;
    }

    private final boolean isLinkedInConnectDeepLink(Uri p0) {
        p0.getHost();
        d.n(Uri.getHost(..), "linkedin", 0);
        if (if-eqz(d.n(..))) goto L_31;
        p0.getScheme();
        if (if-eqz(Uri.getScheme(..))) goto L_31;
        d.t(Uri.getScheme(..), "wispr-flow", 0);
        if (if-ne(d.t(..), 1)) goto L_31;
        p0.getPathSegments();
        if (if-nez(Uri.getPathSegments(..))) goto L_24;
      L_24:
        CollectionsKt.firstOrNull(EmptyList.d);
        Intrinsics.c(CollectionsKt.firstOrNull(..), "connect");
        if (if-eqz(Intrinsics.c(..))) goto L_31;
        return 1;
      L_31:
        return 0;
    }

    private final boolean isMarketingRedirectDeepLink(Uri p0) {
        p0.getHost();
        d.n(Uri.getHost(..), "open", 0);
        if (if-eqz(d.n(..))) goto L_1d;
        p0.getScheme();
        if (if-eqz(Uri.getScheme(..))) goto L_1d;
        d.t(Uri.getScheme(..), "wispr-flow", 0);
        if (if-ne(d.t(..), 1)) goto L_1d;
        return 1;
      L_1d:
        return 0;
    }

    private static final Unit onAccessibilityServiceForegroundCheck$lambda$0$0(SharedPreferences$Editor p0) {
        p0.getClass();
        p0.remove("accessibility_last_exit_reason_code");
        p0.remove("accessibility_last_exit_reason_timestamp");
        return Unit.a;
    }

    private static final Unit onActivityCreated$lambda$0$0(AppNavViewModel p0) {
        appNavInteractor.setFirstAppLaunchCaptured(1);
        return Unit.a;
    }

    private final AccessibilityServiceTerminationTelemetry$RecentExitReason recentAccessibilityExitReason() {
        sharedPrefsManager.contains("accessibility_last_exit_reason_code");
        if (if-nez(SharedPrefsManager.contains(..))) goto L_c;
        return 0;
      L_c:
        SharedPrefsManager.getInt$default(sharedPrefsManager, "accessibility_last_exit_reason_code", 0, 2, 0);
        sharedPrefsManager.getLong("accessibility_last_exit_reason_timestamp", 0L, 2);
        if (if-gtz(sharedPrefsManager)) goto L_23;
        return 0;
      L_23:
        new AccessibilityServiceTerminationTelemetry$RecentExitReason(SharedPrefsManager.getInt$default(..), SharedPrefsManager.getLong(..), v6);
        return new AccessibilityServiceTerminationTelemetry$RecentExitReason(..);
    }

    private final boolean surfacedGhost() {
        AccessibilityHealthState.INSTANCE.getSurfacedGhostKind();
        StateFlow.getValue();
        if (if-eq(StateFlow.getValue(..), GhostKind.None)) goto L_10;
        return 1;
      L_10:
        return 0;
    }

    private final c toAuthProvider(Uri p0) {
        new Regex("auth/(.*?)/success");
        p0.toString();
        Uri.toString(..).getClass();
        Regex.a(new Regex(..), Uri.toString(..));
        if (if-eqz(Regex.a(..))) goto L_23;
        Regex.a(..).b();
        cn3.b(..).get(1);
      L_23:
      L_24:
        if (if-eqz(0)) goto L_2d;
        c.b.a(0);
        return c$b.a(..);
      L_2d:
        return c.b;
    }

    public final void checkInAppUpdateForGhost() {
        analyticsInteractor.resolveGhostUpdate();
        AppNavViewModel.surfacedGhost();
        InAppUpdateGate.check$default(inAppUpdateGate, AnalyticsInteractor.resolveGhostUpdate(..), AppNavViewModel.surfacedGhost(..), 0, 4, 0);
        return;
    }

    public final UpdateGateDecision$Completion completeInAppUpdateIfReady() {
        dictationStateManager.isActive();
        inAppUpdateGate.completeUpdate(DictationStateManager.isActive(..));
        return InAppUpdateGate.completeUpdate(..);
    }

    public final void consumePendingDeepLinkBackStack() {
        _pendingDeepLinkBackStack.setValue(0);
        return;
    }

    public final StateFlow getAuthStatusStateFlow() {
        authenticatorRepository.g0();
        return AuthenticatorRepository.g0(..);
    }

    public final AppRoute$SignedInRoute getDefaultSignedInRoute() {
        AppNavViewModel.isOnboardingCompleted();
        if (if-eqz(AppNavViewModel.isOnboardingCompleted(..))) goto L_e;
        new AppRoute$SignedInRoute$DashboardRoute(0, 1, 0);
        return new AppRoute$SignedInRoute$DashboardRoute(..);
      L_e:
        return AppRoute$SignedInRoute$OnboardingRoute.INSTANCE;
    }

    public final AppRoute$AuthRoute getDefaultSignedOutRoute() {
        ValuePropInteractor.didReadValueProp();
        if (if-nez(ValuePropInteractor.didReadValueProp(..))) goto L_b;
        return AppRoute$AuthRoute$ValuePropRoute.INSTANCE;
      L_b:
        AppNavViewModel.isOnboardingIntroPreLoginEnabled();
        if (if-eqz(AppNavViewModel.isOnboardingIntroPreLoginEnabled(..))) goto L_1f;
        sharedPrefsManager.getBoolean("keyEducateWhatIsFlowCompleted", 0);
        if (if-nez(SharedPrefsManager.getBoolean(..))) goto L_1f;
        return AppRoute$AuthRoute$EducateWhatIsFlowRoute.INSTANCE;
      L_1f:
        return AppRoute$AuthRoute$SignUpRoute.INSTANCE;
    }

    public final Flow getGhostUpdateActionEvent() {
        return ghostUpdateActionEvent;
    }

    public final StateFlow getInAppUpdateState() {
        inAppUpdateGate.getState();
        return InAppUpdateGate.getState(..);
    }

    public final StateFlow getIpBlockStateFlow() {
        return ipBlockStateFlow;
    }

    public final StateFlow getMonetizationEnabledFlow() {
        monetizationGate.isEnabledFlow();
        return MonetizationGate.isEnabledFlow(..);
    }

    public final StateFlow getPendingDeepLinkBackStack() {
        return pendingDeepLinkBackStack;
    }

    public final StateFlow getPlanPageRequest() {
        return planPageRequest;
    }

    public final Flow getReviewNotificationEvent() {
        return reviewNotificationEvent;
    }

    public final SharedFlow getSessionExpiredEvent() {
        authenticatorRepository.o0();
        return AuthenticatorRepository.o0(..);
    }

    public final GhostUpdateArm ghostUpdateArm() {
        analyticsInteractor.peekGhostUpdate();
        MultiArmFlagReader$Resolved.getVariant();
        GhostUpdateArm.Companion.fromVariant(MultiArmFlagReader$Resolved.getVariant(..));
        return GhostUpdateArm$Companion.fromVariant(..);
    }

    public final void handleDeepLink(Intent p0, boolean p1) {
        p0.getClass();
        p0.getData();
        if (if-nez(Intent.getData(..))) goto L_15;
        KotlinExtensionKt.tag(this);
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(..), "#auth: no data in the intent", 0, 4, 0);
        return;
      L_15:
        "#auth: no data in the intent".getAction();
        Intrinsics.c(Intent.getAction(..), "android.intent.action.VIEW");
        if (if-eqz(Intrinsics.c(..))) goto L_62;
        KotlinExtensionKt.tag(..).isAuthDeepLink(Intent.getData(..));
        if (if-eqz(AppNavViewModel.isAuthDeepLink(..))) goto L_37;
        if (if-eqz(p1)) goto L_33;
        KotlinExtensionKt.tag(KotlinExtensionKt.tag(..));
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), "#auth: ignoring the auth link a restored activity relaunched with");
        return;
      L_33:
        KotlinExtensionKt.tag(..).handleAuthDeepLink(Intent.getData(..));
        return;
      L_37:
        KotlinExtensionKt.tag(..).isLinkedInConnectDeepLink(Intent.getData(..));
        if (if-eqz(AppNavViewModel.isLinkedInConnectDeepLink(..))) goto L_41;
        KotlinExtensionKt.tag(..).handleLinkedInConnectDeepLink(Intent.getData(..));
        return;
      L_41:
        KotlinExtensionKt.tag(..).isMarketingRedirectDeepLink(Intent.getData(..));
        if (if-eqz(AppNavViewModel.isMarketingRedirectDeepLink(..))) goto L_4b;
        KotlinExtensionKt.tag(..).handleMarketingRedirectDeepLink(Intent.getData(..));
        return;
      L_4b:
        KotlinExtensionKt.tag(KotlinExtensionKt.tag(..));
        Intent.getData(..).getScheme();
        Intent.getData(..).getHost();
        sx2.p("#auth: unhandled deeplink ", Uri.getScheme(..), "://", Uri.getHost(..));
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(..), sx2.p(..), 0, 4, 0);
      L_62:
        return;
    }

    public final boolean isMonetizationEnabled() {
        monetizationGate.isEnabled();
        return MonetizationGate.isEnabled(..);
    }

    public final boolean isOnboardingCompleted() {
        authenticatorRepository.q0();
        if (if-eqz(AuthenticatorRepository.q0(..))) goto L_12;
        sharedPrefsManager.getBooleanForUser(AuthenticatorRepository.q0(..), "isOnboardingCompleted", 0);
        return SharedPrefsManager.getBooleanForUser(..);
      L_12:
        onboardingRepository.isOnboardingCompleted();
        return OnboardingRepository.isOnboardingCompleted(..);
    }

    public final boolean isOnboardingIntroPreLoginEnabled() {
        onboardingStepOrder.getIdentity();
        Intrinsics.c(OnboardingStepOrder.getIdentity(..), "intro_pre_login");
        return Intrinsics.c(..);
    }

    public final StateFlow isResolvingAuthDeepLink() {
        return isResolvingAuthDeepLink;
    }

    public final boolean isWisprFlowUser() {
        analyticsInteractor.isWisprFlowUser();
        return AnalyticsInteractor.isWisprFlowUser(..);
    }

    public final boolean onAccessibilityServiceForegroundCheck(boolean p0) {
        SharedPrefsManager.getString$default(sharedPrefsManager, "accessibility_last_known_service_enabled", 0, 2, 0);
        if (if-eqz(SharedPrefsManager.getString$default(..))) goto L_14;
        StringsKt.f0(SharedPrefsManager.getString$default(..));
      L_14:
      L_15:
        AccessibilityServiceTerminationTelemetry$LastAppContext$Companion.loadFromPrefs(sharedPrefsManager);
        AppNavViewModel.recentAccessibilityExitReason();
        AccessibilityServiceTerminationTelemetry.permissionChangeForStateTransition$default(AccessibilityServiceTerminationTelemetry.INSTANCE, 0, p0, AppNavViewModel.recentAccessibilityExitReason(..), 0L, v10, 8, 0);
        if (if-eqz(AccessibilityServiceTerminationTelemetry.permissionChangeForStateTransition$default(..))) goto L_5e;
        AccessibilityServiceTerminationTelemetry.buildPermissionChangeEventProperties(AccessibilityServiceTerminationTelemetry$LastAppContext$Companion.loadFromPrefs(..), AccessibilityServiceTerminationTelemetry.permissionChangeForStateTransition$default(..), "app_foreground_check");
        c.r(AccessibilityServiceTerminationTelemetry.buildPermissionChangeEventProperties(..));
        AccessibilityServiceTerminationTelemetryKt.addDeviceProperties(c.r(..));
        new AnalyticsEvent$DiagnosticsEvent$AccessibilityPermissionChanged(c.r(..));
        AnalyticsInteractor.capture$default(analyticsInteractor, new AnalyticsEvent$DiagnosticsEvent$AccessibilityPermissionChanged(..), 0, 0, 0, 0, 30, 0);
        new m4(27);
        SharedPrefsManager.edit$default(sharedPrefsManager, 0, new m4(..), 1, 0);
      L_5e:
        AccessibilityServiceTerminationTelemetry.shouldCaptureDisabledTransition(0, p0);
        if (if-eqz(AccessibilityServiceTerminationTelemetry.shouldCaptureDisabledTransition(..))) goto L_8c;
        if (if-eqz(AccessibilityServiceTerminationTelemetry.permissionChangeForStateTransition$default(..))) goto L_86;
        AccessibilityServiceTerminationTelemetry.buildDisabledEventProperties(AccessibilityServiceTerminationTelemetry$LastAppContext$Companion.loadFromPrefs(..), "app_foreground_check", AccessibilityServiceTerminationTelemetry.permissionChangeForStateTransition$default(..));
        c.r(AccessibilityServiceTerminationTelemetry.buildDisabledEventProperties(..));
        AccessibilityServiceTerminationTelemetryKt.addDeviceProperties(c.r(..));
        new AnalyticsEvent$DiagnosticsEvent$AccessibilityServiceTerminated(c.r(..));
        AnalyticsInteractor.capture$default(analyticsInteractor, new AnalyticsEvent$DiagnosticsEvent$AccessibilityServiceTerminated(..), 0, 0, 0, 0, 30, 0);
      L_86:
        ra0.j("Disabled transition requires a resolved permission change");
        return 0;
      L_8c:
        String.valueOf(p0);
        sharedPrefsManager.putString("accessibility_last_known_service_enabled", String.valueOf(..), 1);
        return AccessibilityServiceTerminationTelemetry.shouldCaptureDisabledTransition(..);
    }

    public final void onActivityCreated() {
        authenticatorRepository.C0();
        appNavInteractor.getFirstAppLaunchCaptured();
        if (if-nez(AppNavInteractor.getFirstAppLaunchCaptured(..))) goto L_38;
        firstAppLaunchEnqueued.compareAndSet(0, 1);
        if (if-eqz(AtomicBoolean.compareAndSet(..))) goto L_38;
        new i5(5);
        e = this;
        VarHandle.storeStoreFence();
        AnalyticsInteractor.captureWhenReady$default(analyticsInteractor, AnalyticsEvent$AppEvent$FirstAppLaunch.INSTANCE, 0, new i5(..), 2, 0);
        if (if-nez(AnalyticsInteractor.captureWhenReady$default(..))) goto L_38;
        firstAppLaunchEnqueued.set(0);
      L_38:
        return;
      L_3a:
        throw firstAppLaunchEnqueued;
    }

    public void onCleared() {
        dp6.onCleared();
        _ghostUpdateActionEvent.k(0);
        _reviewNotificationEvent.k(0);
        return;
    }

    public final void onGhostUpdateActionTapped() {
        _ghostUpdateActionEvent.d(Unit.a);
        if (if-eqz(Unit.a)) goto L_1f;
        KotlinExtensionKt.tag(this);
        sx2.q("ghost update tap dropped: channel trySend failed (closed=", ")", SendChannel.d(..));
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(..), sx2.q(..), 0, 4, 0);
      L_1f:
        return;
    }

    public final void onInAppUpdateFlowResult(int p0) {
        inAppUpdateGate.onFlowResult(p0);
        return;
    }

    public final void onPlanPageRequestConsumed() {
        savedStateHandle.a(0);
        return;
    }

    public final void onPlanPageRequested(PlanPageRequest p0) {
        p0.getClass();
        savedStateHandle.a(p0);
        return;
    }

    public final void onReturnedToForeground() {
        linkedInConnectManager.onReturnedToForeground();
        purchaseInteractor.onAppForegrounded();
        stylesInteractor.onAppForegrounded();
        return;
    }

    public final void onReviewNotificationTapped() {
        _reviewNotificationEvent.d(Unit.a);
        if (if-eqz(Unit.a)) goto L_1f;
        KotlinExtensionKt.tag(this);
        sx2.q("review-nudge tap dropped: channel trySend failed (closed=", ")", SendChannel.d(..));
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(..), sx2.q(..), 0, 4, 0);
      L_1f:
        return;
    }

    public final void setOnboardingCompleted() {
        AnalyticsInteractor.capture$default(analyticsInteractor, AnalyticsEvent$OnboardingAnalyticsEvent$OnboardingComplete.INSTANCE, 0, 0, 0, 0, 30, 0);
        analyticsInteractor.disableFeatureFlagTracking();
        analyticsInteractor.stopSessionReplay();
        onboardingRepository.setOnboardingCompleted();
        weeklyWordLimitsEnrollment.onOnboardingCompleted();
        return;
    }

    public final boolean shouldForceUpdate() {
        analyticsInteractor.shouldForceUpdate();
        return AnalyticsInteractor.shouldForceUpdate(..);
    }

    public final void signOut() {
        fp6.a(this);
        new AppNavViewModel$signOut$1(this, 0);
        BuildersKt.d(fp6.a(..), 0, 0, new AppNavViewModel$signOut$1(..), 3);
        return;
    }

    public final void startInAppUpdate(l8 p0) {
        p0.getClass();
        AppNavViewModel.ghostUpdateArm();
        AppNavViewModel.surfacedGhost();
        inAppUpdateGate.getState();
        InAppUpdateGate.getState(..).getValue();
        UpdateGateDecision.INSTANCE.allowsStart(AppNavViewModel.ghostUpdateArm(..), AppNavViewModel.surfacedGhost(..), StateFlow.getValue(..));
        if (if-nez(UpdateGateDecision.allowsStart(..))) goto L_2b;
        KotlinExtensionKt.tag(this);
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(..), "in-app update start refused: no ghost surface offers it", 0, 4, 0);
        return;
      L_2b:
        inAppUpdateGate.startFlexibleFlow("in-app update start refused: no ghost surface offers it");
        return;
    }

    public final void testResetOnboarding() {
        analyticsInteractor.testResetOnboarding();
        onboardingRepository.testResetOnboarding();
        analyticsInteractor.enableFeatureFlagTracking();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavViewModel_Factory
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavViewModel_Factory {
    private final xw4 analyticsInteractorProvider;
    private final xw4 appNavInteractorProvider;
    private final xw4 applicationProvider;
    private final xw4 authSessionStoreProvider;
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 dictationStateManagerProvider;
    private final xw4 inAppUpdateGateProvider;
    private final xw4 ipBlockStateRepositoryProvider;
    private final xw4 linkedInConnectManagerProvider;
    private final xw4 monetizationGateProvider;
    private final xw4 onboardingRepositoryProvider;
    private final xw4 onboardingStepOrderProvider;
    private final xw4 purchaseInteractorProvider;
    private final xw4 savedStateHandleProvider;
    private final xw4 sharedPrefsManagerProvider;
    private final xw4 stylesInteractorProvider;
    private final xw4 valuePropInteractorProvider;
    private final xw4 weeklyWordLimitsEnrollmentProvider;

    private AppNavViewModel_Factory(xw4 p0, xw4 p1, xw4 p2, xw4 p3, xw4 p4, xw4 p5, xw4 p6, xw4 p7, xw4 p8, xw4 p9, xw4 p10, xw4 p11, xw4 p12, xw4 p13, xw4 p14, xw4 p15, xw4 p16, xw4 p17) {
        new Object();
        applicationProvider = p0;
        appNavInteractorProvider = p1;
        analyticsInteractorProvider = p2;
        authenticatorRepositoryProvider = p3;
        savedStateHandleProvider = p4;
        authSessionStoreProvider = p5;
        onboardingRepositoryProvider = p6;
        onboardingStepOrderProvider = p7;
        sharedPrefsManagerProvider = p8;
        valuePropInteractorProvider = p9;
        linkedInConnectManagerProvider = p10;
        inAppUpdateGateProvider = p11;
        dictationStateManagerProvider = p12;
        monetizationGateProvider = p13;
        purchaseInteractorProvider = p14;
        weeklyWordLimitsEnrollmentProvider = p15;
        stylesInteractorProvider = p16;
        ipBlockStateRepositoryProvider = p17;
        return;
    }

    public static AppNavViewModel_Factory create(xw4 p0, xw4 p1, xw4 p2, xw4 p3, xw4 p4, xw4 p5, xw4 p6, xw4 p7, xw4 p8, xw4 p9, xw4 p10, xw4 p11, xw4 p12, xw4 p13, xw4 p14, xw4 p15, xw4 p16, xw4 p17) {
        new AppNavViewModel_Factory(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return new AppNavViewModel_Factory(..);
    }

    public static AppNavViewModel newInstance(Application p0, AppNavInteractor p1, AnalyticsInteractor p2, AuthenticatorRepository p3, rb5 p4, AuthSessionStore p5, OnboardingRepository p6, OnboardingStepOrder p7, SharedPrefsManager p8, ValuePropInteractor p9, LinkedInConnectManager p10, InAppUpdateGate p11, DictationStateManager p12, MonetizationGate p13, PurchaseInteractor p14, WeeklyWordLimitsEnrollmentCoordinator p15, StylesInteractor p16, ts2 p17) {
        new AppNavViewModel(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return new AppNavViewModel(..);
    }

    public AppNavViewModel get() {
        applicationProvider.get();
        appNavInteractorProvider.get();
        analyticsInteractorProvider.get();
        authenticatorRepositoryProvider.get();
        savedStateHandleProvider.get();
        authSessionStoreProvider.get();
        onboardingRepositoryProvider.get();
        onboardingStepOrderProvider.get();
        sharedPrefsManagerProvider.get();
        yw4.get();
        linkedInConnectManagerProvider.get();
        inAppUpdateGateProvider.get();
        dictationStateManagerProvider.get();
        monetizationGateProvider.get();
        purchaseInteractorProvider.get();
        weeklyWordLimitsEnrollmentProvider.get();
        stylesInteractorProvider.get();
        ipBlockStateRepositoryProvider.get();
        AppNavViewModel_Factory.newInstance(yw4.get(..), yw4.get(..), yw4.get(..), yw4.get(..), yw4.get(..), yw4.get(..), yw4.get(..), yw4.get(..), yw4.get(..), yw4.get(..), yw4.get(..), yw4.get(..), yw4.get(..), yw4.get(..), yw4.get(..), yw4.get(..));
        return AppNavViewModel_Factory.newInstance(..);
    }

    public Object get() {
        AppNavViewModel_Factory.get();
        return AppNavViewModel_Factory.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavViewModel_HiltModules
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavViewModel_HiltModules {
    private AppNavViewModel_HiltModules() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavViewModel_HiltModules_BindsModule_Binds_LazyMapKey
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static AppNavViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.flowapp.navigation.AppNavViewModel";

    public AppNavViewModel_HiltModules_BindsModule_Binds_LazyMapKey() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavViewModel_HiltModules_KeyModule_ProvideFactory
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavViewModel_HiltModules_KeyModule_ProvideFactory {
    public AppNavViewModel_HiltModules_KeyModule_ProvideFactory() {
        new Object();
        return;
    }

    public static AppNavViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return AppNavViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        AppNavViewModel_HiltModules$KeyModule.provide();
        return AppNavViewModel_HiltModules$KeyModule.provide(..);
    }

    public Boolean get() {
        AppNavViewModel_HiltModules_KeyModule_ProvideFactory.provide();
        Boolean.valueOf(AppNavViewModel_HiltModules_KeyModule_ProvideFactory.provide(..));
        return Boolean.valueOf(..);
    }

    public Object get() {
        AppNavViewModel_HiltModules_KeyModule_ProvideFactory.get();
        return AppNavViewModel_HiltModules_KeyModule_ProvideFactory.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavViewModel_HiltModules_KeyModule_Provide_LazyMapKey
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static AppNavViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.flowapp.navigation.AppNavViewModel";

    public AppNavViewModel_HiltModules_KeyModule_Provide_LazyMapKey() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute
// ============================================================
package com.wispr.flowapp.navigation;

public abstract class AppRoute {
    public static final AppRoute$Companion Companion;

    static <clinit>() {
        Companion = AppRoute$Companion.$$INSTANCE;
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AuthLinkRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AuthLinkRoute extends Enum {
    private static final qm1 $ENTRIES;
    private static final AuthLinkRoute[] $VALUES;
    public static final AuthLinkRoute ERROR_LINK;
    public static final AuthLinkRoute REPLAY;
    public static final AuthLinkRoute TOKEN_LINK;

    private static final AuthLinkRoute[] $values() {
        return v0;
    }

    static <clinit>() {
        new AuthLinkRoute("ERROR_LINK", 0);
        ERROR_LINK = new AuthLinkRoute(..);
        new AuthLinkRoute("REPLAY", 1);
        REPLAY = new AuthLinkRoute(..);
        new AuthLinkRoute("TOKEN_LINK", 2);
        TOKEN_LINK = new AuthLinkRoute(..);
        AuthLinkRoute.$values();
        $VALUES = AuthLinkRoute.$values(..);
        a.a(AuthLinkRoute.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private AuthLinkRoute(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static qm1 getEntries() {
        return AuthLinkRoute.$ENTRIES;
    }

    public static AuthLinkRoute valueOf(String p0) {
        Enum.valueOf(AuthLinkRoute.class, p0);
        return Enum.valueOf(..);
    }

    public static AuthLinkRoute[] values() {
        AuthLinkRoute.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AuthLinkRoutingKt
// ============================================================
package com.wispr.flowapp.navigation;

public final class AuthLinkRoutingKt {
    public static final AuthLinkRoute routeAuthLink(String p0, Set p1, String p2, Function0 p3, Function1 p4, Function0 p5, Function1 p6) {
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        if (if-nez(p0)) goto L_13;
      L_13:
        StringsKt.U("", 1, 6);
        new ArrayList();
        StringsKt.U(..).iterator();
      L_29:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_40;
        Iterable.iterator(..).next();
        Iterator.next(..).length();
        if (if-lez(String.length(..))) goto L_29;
        new ArrayList(..).add(Iterator.next(..));
      L_40:
        a.a(new ArrayList(..), p1, p2);
        Objects.checkIndex(0, 3);
        if (if-nez(a.a(..))) goto L_5c;
        p3.invoke();
        Function0.invoke(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_59;
        return AuthLinkRoute.REPLAY;
      L_59:
        return AuthLinkRoute.TOKEN_LINK;
      L_5c:
        if (if-eqz(3)) goto L_6a;
        AuthLinkRoute.TOKEN_LINK.d();
        p6.invoke(b$b.d(..));
      L_6a:
        if (if-eqz(3)) goto L_86;
        b$b.d(..).d();
        p4.invoke(b$c.d(..));
        Function1.invoke(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_83;
        p5.invoke();
      L_83:
        return AuthLinkRoute.ERROR_LINK;
      L_86:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.BackStackExtensionsKt
// ============================================================
package com.wispr.flowapp.navigation;

public final class BackStackExtensionsKt {
    public static final void navigateTo(List p0, c04 p1, c04[] p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        kp5.j();
        if (if-eqz(v1)) goto L_15;
      L_15:
      L_16:
        if (if-eqz(0)) goto L_4a;
        0.C(0, 0);
        if (if-eqz(sy3.C(..))) goto L_4a;
        sy3.C(..).j();
        p0.clear();
        p0.add(p1);
        if (if-nez(p1)) goto L_2c;
      L_2c:
        sk0.u(p0, p2);
      L_2f:
        hp5.q(hp5.j(..));
        sy3.C(..).w();
        sy3.w(..).e();
        sy3.C(..).c();
        return;
        hp5.q(hp5.j(..));
        throw sy3.w(..);
      L_44:
        throw sy3.w(..);
        sy3.C(..).c();
        throw sy3.w(..);
      L_4a:
        ra0.p("Cannot create a mutable snapshot of an read-only snapshot");
        return;
    }

    public static final void replaceTop(List p0, c04 p1) {
        p0.getClass();
        p1.getClass();
        kp5.j();
        if (if-eqz(v1)) goto L_12;
      L_12:
      L_13:
        if (if-eqz(0)) goto L_4e;
        0.C(0, 0);
        if (if-eqz(sy3.C(..))) goto L_4e;
        sy3.C(..).j();
        p0.size();
        if (if-lez(List.size(..))) goto L_31;
        p0.size();
        p0.remove(List.size(..));
      L_31:
        p0.add(p1);
        hp5.q(hp5.j(..));
        sy3.C(..).w();
        sy3.w(..).e();
        sy3.C(..).c();
        return;
      L_44:
        hp5.q(hp5.j(..));
        throw sy3.w(..);
      L_48:
        throw sy3.w(..);
        sy3.C(..).c();
        throw sy3.w(..);
      L_4e:
        ra0.p("Cannot create a mutable snapshot of an read-only snapshot");
        return;
    }

    public static final c04 safeRemoveLast(List p0) {
        p0.getClass();
        p0.size();
        if (if-le(List.size(..), 1)) goto L_11;
        sk0.z(p0);
        return sk0.z(..);
      L_11:
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.MarketingDeepLinkRoutingKt
// ============================================================
package com.wispr.flowapp.navigation;

public final class MarketingDeepLinkRoutingKt {
    public static final String DEEP_LINK_PAGE_ACCESSIBILITY_REPAIR = "accessibility-repair";
    public static final String DEEP_LINK_PAGE_LINKEDIN = "linkedin";
    private static final String PAGE_SETTINGS = "settings";
    private static final String SOURCE_LINKEDIN_AD = null;
    private static final String SUBPAGE_ACCOUNT = "account";
    private static final String SUBPAGE_LANGUAGE = "language";

    static <clinit>() {
        LinkedInConnectSource.LINKEDIN_AD.getAnalyticsValue();
        SOURCE_LINKEDIN_AD = LinkedInConnectSource.getAnalyticsValue(..);
        return;
    }

    public static final List marketingRedirectBackStack(List p0) {
        p0.getClass();
        CollectionsKt.P(0, p0);
        CollectionsKt.P(1, p0);
        if (if-eqz(CollectionsKt.P(..))) goto L_f0;
        CollectionsKt.P(..).hashCode();
        CollectionsKt.P(..).equals("settings");
        if (if-nez(String.equals(..))) goto L_28;
      L_28:
        Intrinsics.c(CollectionsKt.P(..), "language");
        if (if-eqz(Intrinsics.c(..))) goto L_47;
        new AppRoute$SignedInRoute$DashboardRoute(0, 1, 0);
        b.j(3);
        return b.j(..);
      L_47:
        Intrinsics.c(b.j(..), "account");
        if (if-eqz(Intrinsics.c(..))) goto L_61;
        new AppRoute$SignedInRoute$DashboardRoute(0, 1, 0);
        b.j("account");
        return b.j(..);
      L_61:
        new AppRoute$SignedInRoute$DashboardRoute(0, 1, 0);
        b.j("account");
        return b.j(..);
        "account".equals("accessibility-repair");
        if (if-nez(String.equals(..))) goto L_7c;
      L_7c:
        new AppRoute$SignedInRoute$DashboardRoute(0, 1, 0);
        b.j("account");
        return b.j(..);
        "account".equals("linkedin");
        if (if-nez(String.equals(..))) goto L_97;
      L_97:
        new AppRoute$SignedInRoute$DashboardRoute(0, 1, 0);
        new AppRoute$SignedInRoute$LinkedInConnectRoute(MarketingDeepLinkRoutingKt.SOURCE_LINKEDIN_AD);
        b.j(MarketingDeepLinkRoutingKt.SOURCE_LINKEDIN_AD);
        return b.j(..);
        String.equals("snippets");
        if (if-nez(String.equals(..))) goto L_b7;
      L_b7:
        new AppRoute$SignedInRoute$DashboardRoute("snippets");
        a.c(new AppRoute$SignedInRoute$DashboardRoute(..));
        return a.c(..);
        String.equals("dictionary");
        if (if-nez(String.equals(..))) goto L_ca;
      L_ca:
        new AppRoute$SignedInRoute$DashboardRoute("dictionary");
        a.c(new AppRoute$SignedInRoute$DashboardRoute(..));
        return a.c(..);
        String.equals("style");
        if (if-nez(String.equals(..))) goto L_e6;
      L_dc:
        new AppRoute$SignedInRoute$DashboardRoute(MarketingDeepLinkRoutingKt.SOURCE_LINKEDIN_AD, 1, MarketingDeepLinkRoutingKt.SOURCE_LINKEDIN_AD);
        a.c(new AppRoute$SignedInRoute$DashboardRoute(..));
        return a.c(..);
      L_e6:
        new AppRoute$SignedInRoute$DashboardRoute(a.c(..));
        a.c(new AppRoute$SignedInRoute$DashboardRoute(..));
        return a.c(..);
      L_f0:
        new AppRoute$SignedInRoute$DashboardRoute(MarketingDeepLinkRoutingKt.SOURCE_LINKEDIN_AD, 1, MarketingDeepLinkRoutingKt.SOURCE_LINKEDIN_AD);
        a.c(new AppRoute$SignedInRoute$DashboardRoute(..));
        return a.c(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.PlanPageIntents
// ============================================================
package com.wispr.flowapp.navigation;

public final class PlanPageIntents {
    public static final int $stable = 0;
    public static final String EXTRA_AUTO_OPEN_PAYWALL = "extra_auto_open_paywall";
    public static final String EXTRA_OPEN_PLAN_PAGE = "extra_open_plan_page";
    public static final String EXTRA_PLAN_PAGE_SOURCE = "extra_plan_page_source";
    public static final PlanPageIntents INSTANCE = null;
    public static final String PLAN_PAGE_ENTRY_CLASS = "com.wispr.flowapp.activity.PlanPageEntryActivity";

    static <clinit>() {
        new PlanPageIntents();
        INSTANCE = new PlanPageIntents(..);
        return;
    }

    private PlanPageIntents() {
        new Object();
        return;
    }

    public final void clear(Intent p0) {
        p0.getClass();
        p0.removeExtra("extra_open_plan_page");
        p0.removeExtra("extra_plan_page_source");
        p0.removeExtra("extra_auto_open_paywall");
        return;
    }

    public final PlanPageRequest fromIntent(Intent p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.getBooleanExtra("extra_open_plan_page", 0);
        p0.getStringExtra("extra_plan_page_source");
        p0.getBooleanExtra("extra_auto_open_paywall", 0);
        p0.getComponent();
        if (if-eqz(Intent.getComponent(..))) goto L_24;
        Intent.getComponent(..).getClassName();
      L_24:
      L_25:
        Intrinsics.c(0, "com.wispr.flowapp.activity.PlanPageEntryActivity");
        PlanPageIntents.request(Intent.getBooleanExtra(..), Intent.getStringExtra(..), Intent.getBooleanExtra(..), Intrinsics.c(..), p1);
        return PlanPageIntents.request(..);
    }

    public final Intent openPlanPage(Context p0, String p1, boolean p2) {
        p0.getClass();
        p1.getClass();
        new Intent();
        new ComponentName(p0, "com.wispr.flowapp.activity.PlanPageEntryActivity");
        new Intent(..).setComponent(new ComponentName(..));
        new Intent(..).putExtra("extra_open_plan_page", 1);
        new Intent(..).putExtra("extra_plan_page_source", p1);
        new Intent(..).putExtra("extra_auto_open_paywall", p2);
        new Intent(..).setFlags(0x14000000);
        return new Intent(..);
    }

    public final PlanPageRequest request(boolean p0, String p1, boolean p2, boolean p3, String p4) {
        p4.getClass();
        if (if-eqz(p0)) goto L_11;
        if (if-nez(p3)) goto L_8;
      L_8:
        if (if-nez(p1)) goto L_d;
      L_d:
        new PlanPageRequest(p4, p2);
        return new PlanPageRequest(..);
      L_11:
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.PlanPageRequest
// ============================================================
package com.wispr.flowapp.navigation;

public final class PlanPageRequest {
    public static final int $stable;
    public static final Parcelable$Creator CREATOR;
    private final boolean autoOpenPaywall;
    private final String source;

    static <clinit>() {
        new PlanPageRequest$Creator();
        CREATOR = new PlanPageRequest$Creator(..);
        return;
    }

    public PlanPageRequest(String p0, boolean p1) {
        p0.getClass();
        new Object();
        source = p0;
        autoOpenPaywall = p1;
        return;
    }

    public static PlanPageRequest copy$default(PlanPageRequest p0, String p1, boolean p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(source, autoOpenPaywall);
        return PlanPageRequest.copy(..);
    }

    public final String component1() {
        return source;
    }

    public final boolean component2() {
        return autoOpenPaywall;
    }

    public final PlanPageRequest copy(String p0, boolean p1) {
        p0.getClass();
        new PlanPageRequest(p0, p1);
        return new PlanPageRequest(..);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(source, source);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(autoOpenPaywall, autoOpenPaywall)) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final boolean getAutoOpenPaywall() {
        return autoOpenPaywall;
    }

    public final String getSource() {
        return source;
    }

    public int hashCode() {
        source.hashCode();
        Boolean.hashCode(autoOpenPaywall);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PlanPageRequest(source=");
        new StringBuilder(..).append(source);
        new StringBuilder(..).append(", autoOpenPaywall=");
        new StringBuilder(..).append(autoOpenPaywall);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public final void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeString(source);
        p0.writeInt(autoOpenPaywall);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppClass_018 (orig: a)
// ============================================================
// Original DEX symbol: com.wispr.flowapp.navigation.AppClass_018
package com.wispr.flowapp.navigation;

public final class AppClass_018 /* orig: a */ {
    public final int d;

    public a(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        AppNavScreenKt$AppNavScreen$5$1$1.a(p0);
      L_b:
        Boolean.valueOf(AppNavScreenKt$AppNavScreen$5$1$1.a(..));
        return Boolean.valueOf(..);
        AppNavScreenKt$AppNavScreen$20$28$2$1$1.a(p0);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$$inlined$entryProvider$default$1
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$$inlined$entryProvider$default$1 {
    public static final AppNavScreenKt$AppNavScreen$$inlined$entryProvider$default$1 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$$inlined$entryProvider$default$1();
        INSTANCE = new AppNavScreenKt$AppNavScreen$$inlined$entryProvider$default$1(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$$inlined$entryProvider$default$1() {
        new Object();
        return;
    }

    public Object invoke(Object p0) {
        AppNavScreenKt$AppNavScreen$$inlined$entryProvider$default$1.invoke(p0);
        return AppNavScreenKt$AppNavScreen$$inlined$entryProvider$default$1.invoke(..);
    }

    public final Void invoke(Object p0) {
        db0.h(p0, "Unknown screen ");
        new IllegalStateException(db0.h(..));
        throw new IllegalStateException(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$11$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$11$1 extends SuspendLambda {
    final AppNavViewModel $appNavViewModel;
    final vz3 $backStack;
    final Context $context;
    final zt5 $ipBlockState;
    final zt5 $isResolvingAuthDeepLink;
    final zt5 $signInStatus;
    int label;

    public AppNavScreenKt$AppNavScreen$11$1(vz3 p0, AppNavViewModel p1, zt5 p2, zt5 p3, zt5 p4, Context p5, nv0 p6) {
        $backStack = p0;
        $appNavViewModel = p1;
        $ipBlockState = p2;
        $signInStatus = p3;
        $isResolvingAuthDeepLink = p4;
        $context = p5;
        new SuspendLambda(2, p6);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$11$1($backStack, $appNavViewModel, $ipBlockState, $signInStatus, $isResolvingAuthDeepLink, $context, p1);
        return new AppNavScreenKt$AppNavScreen$11$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$11$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$11$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$11$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$11$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$11$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_89;
        b.b(p0);
        CollectionsKt.V($backStack);
        if (if-eqz(label)) goto L_86;
        $appNavViewModel.shouldForceUpdate();
        if (if-eqz(AppNavViewModel.shouldForceUpdate(..))) goto L_21;
      L_21:
        $ipBlockState.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_2c;
      L_2c:
        $signInStatus.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_3d;
        $appNavViewModel.getDefaultSignedInRoute();
      L_3d:
        $signInStatus.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_5f;
        $isResolvingAuthDeepLink.getValue();
        zt5.getValue(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_59;
      L_59:
        $appNavViewModel.getDefaultSignedOutRoute();
      L_5f:
        if (if-eqz(AppNavViewModel.getDefaultSignedOutRoute(..))) goto L_86;
        CollectionsKt.V(..).equals(AppNavViewModel.getDefaultSignedOutRoute(..));
        if (if-nez(Object.equals(..))) goto L_86;
        if (if-eqz(Object.equals(..))) goto L_81;
        ContextExtensionKt.isAccessibilityServiceEnabled($context);
        if (if-nez(ContextExtensionKt.isAccessibilityServiceEnabled(..))) goto L_81;
        BackStackExtensionsKt.navigateTo($backStack, AppNavViewModel.getDefaultSignedOutRoute(..), 1);
      L_81:
        BackStackExtensionsKt.navigateTo($backStack, AppNavViewModel.getDefaultSignedOutRoute(..), 1);
      L_86:
        return Unit.a;
      L_89:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return AppNavViewModel.getDefaultSignedOutRoute(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$12$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$12$1 extends SuspendLambda {
    final Context $context;
    final zt5 $signInStatus;
    int label;

    public AppNavScreenKt$AppNavScreen$12$1(zt5 p0, Context p1, nv0 p2) {
        $signInStatus = p0;
        $context = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$12$1($signInStatus, $context, p1);
        return new AppNavScreenKt$AppNavScreen$12$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$12$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$12$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$12$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$12$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$12$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_15;
        if (if-ne(label, 1)) goto L_f;
        b.b(p0);
      L_f:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_15:
        b.b(p0);
        $signInStatus.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_4f;
        ContextExtensionKt.startFlowServiceIfPermitted$default($context, "auth_signed_in", 0, 2, 0);
        if (if-eqz(ContextExtensionKt.startFlowServiceIfPermitted$default(..))) goto L_47;
        new AppNavScreenKt$AppNavScreen$12$1$started$1(0);
        label = 1;
        TimeoutKt.c(1500L, v6, new AppNavScreenKt$AppNavScreen$12$1$started$1(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(TimeoutKt.c(..), CoroutineSingletons.d)) goto L_3c;
        return CoroutineSingletons.d;
      L_3c:
        if (if-eqz(TimeoutKt.c(..))) goto L_3f;
      L_3f:
        ContextExtensionKt.startFlowServiceIfPermitted$default($context, "auth_signed_in_retry", 0, 2, 0);
      L_47:
        FlowLoggerKt.logw$default("AppNavScreen", "#auth post-login FlowService start was not issued — see startFlowServiceIfPermitted logs", 0, 4, 0);
      L_4f:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$12$1$started$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$12$1$started$1 extends SuspendLambda {
    int label;

    public AppNavScreenKt$AppNavScreen$12$1$started$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$12$1$started$1(p1);
        return new AppNavScreenKt$AppNavScreen$12$1$started$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$12$1$started$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$12$1$started$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$12$1$started$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$12$1$started$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$12$1$started$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_e;
        b.b(p0);
        return p0;
      L_e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        ServiceStateHolder.INSTANCE.isRunning();
        new AppNavScreenKt$AppNavScreen$12$1$started$1$1(0);
        label = 1;
        FlowKt.t(ServiceStateHolder.isRunning(..), new AppNavScreenKt$AppNavScreen$12$1$started$1$1(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(FlowKt.t(..), CoroutineSingletons.d)) goto L_2b;
        return CoroutineSingletons.d;
      L_2b:
        return FlowKt.t(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$12$1$started$1$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$12$1$started$1$1 extends SuspendLambda {
    boolean Z$0;
    int label;

    public AppNavScreenKt$AppNavScreen$12$1$started$1$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$12$1$started$1$1(p1);
        p0.booleanValue();
        Z$0 = Boolean.booleanValue(..);
        return new AppNavScreenKt$AppNavScreen$12$1$started$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        p0.booleanValue();
        AppNavScreenKt$AppNavScreen$12$1$started$1$1.invoke(Boolean.booleanValue(..), p1);
        return AppNavScreenKt$AppNavScreen$12$1$started$1$1.invoke(..);
    }

    public final Object invoke(boolean p0, nv0 p1) {
        Boolean.valueOf(p0);
        AppNavScreenKt$AppNavScreen$12$1$started$1$1.create(Boolean.valueOf(..), p1);
        AppNavScreenKt$AppNavScreen$12$1$started$1$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$12$1$started$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_10;
        b.b(p0);
        Boolean.valueOf(Z$0);
        return Boolean.valueOf(..);
      L_10:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$13$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$13$1 extends SuspendLambda {
    final AppNavViewModel $appNavViewModel;
    final Context $context;
    final Function1 $openPlanRoute;
    final zt5 $signInStatus;
    int label;

    public AppNavScreenKt$AppNavScreen$13$1(zt5 p0, AppNavViewModel p1, Context p2, Function1 p3, nv0 p4) {
        $signInStatus = p0;
        $appNavViewModel = p1;
        $context = p2;
        $openPlanRoute = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$13$1($signInStatus, $appNavViewModel, $context, $openPlanRoute, p1);
        return new AppNavScreenKt$AppNavScreen$13$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$13$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$13$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$13$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$13$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$13$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_d;
        b.b(p0);
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        $signInStatus.getValue();
        if (if-nez(zt5.getValue(..))) goto L_24;
        return Unit.a;
      L_24:
        $appNavViewModel.getPlanPageRequest();
        FlowKt.r(AppNavViewModel.getPlanPageRequest(..));
        new AppNavScreenKt$AppNavScreen$13$1$1($appNavViewModel, $context, $openPlanRoute);
        label = 1;
        FlowKt.r(..).collect(new AppNavScreenKt$AppNavScreen$13$1$1(..), Unit.a);
        if (if-ne(FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1.collect(..), CoroutineSingletons.d)) goto L_42;
        return CoroutineSingletons.d;
      L_42:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$13$1$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$13$1$1 {
    final AppNavViewModel $appNavViewModel;
    final Context $context;
    final Function1 $openPlanRoute;

    public AppNavScreenKt$AppNavScreen$13$1$1(AppNavViewModel p0, Context p1, Function1 p2) {
        $appNavViewModel = p0;
        $context = p1;
        $openPlanRoute = p2;
        new Object();
        return;
    }

    public final Object emit(PlanPageRequest p0, nv0 p1) {
        $appNavViewModel.onPlanPageRequestConsumed();
        $appNavViewModel.shouldForceUpdate();
        if (if-eqz(AppNavViewModel.shouldForceUpdate(..))) goto L_10;
        return Unit.a;
      L_10:
        $appNavViewModel.isOnboardingCompleted();
        if (if-nez(AppNavViewModel.isOnboardingCompleted(..))) goto L_1b;
        return Unit.a;
      L_1b:
        ContextExtensionKt.isAccessibilityServiceEnabled($context);
        if (if-nez(ContextExtensionKt.isAccessibilityServiceEnabled(..))) goto L_26;
        return Unit.a;
      L_26:
        $openPlanRoute.invoke(p0);
        return Unit.a;
    }

    public Object emit(Object p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$13$1$1.emit(p0, p1);
        return AppNavScreenKt$AppNavScreen$13$1$1.emit(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$14$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$14$1 extends SuspendLambda {
    final AppNavViewModel $appNavViewModel;
    final vz3 $backStack;
    final Context $context;
    final zt5 $pendingDeepLinkBackStack;
    final zt5 $signInStatus;
    int label;

    public AppNavScreenKt$AppNavScreen$14$1(zt5 p0, AppNavViewModel p1, zt5 p2, vz3 p3, Context p4, nv0 p5) {
        $pendingDeepLinkBackStack = p0;
        $appNavViewModel = p1;
        $signInStatus = p2;
        $backStack = p3;
        $context = p4;
        new SuspendLambda(2, p5);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$14$1($pendingDeepLinkBackStack, $appNavViewModel, $signInStatus, $backStack, $context, p1);
        return new AppNavScreenKt$AppNavScreen$14$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$14$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$14$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$14$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$14$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$14$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_91;
        b.b(p0);
        $pendingDeepLinkBackStack.getValue();
        if (if-nez(zt5.getValue(..))) goto L_17;
        return Unit.a;
      L_17:
        zt5.getValue(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_20;
        return Unit.a;
      L_20:
        $appNavViewModel.shouldForceUpdate();
        if (if-eqz(AppNavViewModel.shouldForceUpdate(..))) goto L_2b;
        return Unit.a;
      L_2b:
        $signInStatus.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_8e;
        $appNavViewModel.isOnboardingCompleted();
        if (if-nez(AppNavViewModel.isOnboardingCompleted(..))) goto L_48;
        BackStackExtensionsKt.navigateTo($backStack, AppRoute$SignedInRoute$OnboardingRoute.INSTANCE, AppNavViewModel.isOnboardingCompleted(..));
      L_48:
        CollectionsKt.U(AppRoute$SignedInRoute$OnboardingRoute.INSTANCE);
        if (if-nez(CollectionsKt.U(..))) goto L_79;
        ContextExtensionKt.isAccessibilityServiceEnabled($context);
        if (if-nez(ContextExtensionKt.isAccessibilityServiceEnabled(..))) goto L_5a;
      L_5a:
        CollectionsKt.N(AppRoute$SignedInRoute$OnboardingRoute.INSTANCE);
        CollectionsKt.I(1, AppRoute$SignedInRoute$OnboardingRoute.INSTANCE);
        CollectionsKt.I(..).toArray(0);
        Arrays.copyOf(Collection.toArray(..), 0);
        BackStackExtensionsKt.navigateTo($backStack, CollectionsKt.N(..), Arrays.copyOf(..));
      L_79:
        new AppRoute$SignedInRoute$DashboardRoute(CollectionsKt.N(..), 1, CollectionsKt.N(..));
        BackStackExtensionsKt.navigateTo($backStack, new AppRoute$SignedInRoute$DashboardRoute(..), CollectionsKt.N(..));
      L_89:
        $appNavViewModel.consumePendingDeepLinkBackStack();
      L_8e:
        return Unit.a;
      L_91:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return CollectionsKt.N(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$15$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$15$1 extends SuspendLambda {
    final AppNavViewModel $appNavViewModel;
    final Context $context;
    int label;

    public AppNavScreenKt$AppNavScreen$15$1(AppNavViewModel p0, Context p1, nv0 p2) {
        $appNavViewModel = p0;
        $context = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$15$1($appNavViewModel, $context, p1);
        return new AppNavScreenKt$AppNavScreen$15$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$15$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$15$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$15$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$15$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$15$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-eq(label, 1)) goto L_10;
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_10:
        b.b(p0);
      L_14:
        b.b(p0);
        $appNavViewModel.getSessionExpiredEvent();
        new AppNavScreenKt$AppNavScreen$15$1$1($context);
        label = 1;
        Flow.collect(new AppNavScreenKt$AppNavScreen$15$1$1(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_2d;
        return CoroutineSingletons.d;
      L_2d:
        l61.b();
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$15$1$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$15$1$1 {
    final Context $context;

    public AppNavScreenKt$AppNavScreen$15$1$1(Context p0) {
        $context = p0;
        new Object();
        return;
    }

    public Object emit(Object p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$15$1$1.emit(p0, p1);
        return AppNavScreenKt$AppNavScreen$15$1$1.emit(..);
    }

    public final Object emit(Unit p0, nv0 p1) {
        Toast.makeText($context, "Your session has expired. Please sign in again.", 1);
        Toast.makeText(..).show();
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$16$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$16$1 extends SuspendLambda {
    final AppNavViewModel $appNavViewModel;
    final vz3 $backStack;
    final zt5 $ipBlockState;
    final zt5 $signInStatus;
    int label;

    public AppNavScreenKt$AppNavScreen$16$1(vz3 p0, zt5 p1, AppNavViewModel p2, zt5 p3, nv0 p4) {
        $backStack = p0;
        $signInStatus = p1;
        $appNavViewModel = p2;
        $ipBlockState = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$16$1($backStack, $signInStatus, $appNavViewModel, $ipBlockState, p1);
        return new AppNavScreenKt$AppNavScreen$16$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$16$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$16$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$16$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$16$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$16$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_6a;
        b.b(p0);
        CollectionsKt.V($backStack);
        if (if-nez(label)) goto L_67;
        $signInStatus.getValue();
        if (if-eqz(v2)) goto L_35;
        if (if-eqz(CollectionsKt.V(..))) goto L_67;
        $appNavViewModel.getDefaultSignedInRoute();
        BackStackExtensionsKt.navigateTo($backStack, AppNavViewModel.getDefaultSignedInRoute(..), zt5.getValue(..));
      L_35:
        Intrinsics.c(zt5.getValue(..), vu$b.a);
        if (if-eqz(Intrinsics.c(..))) goto L_5a;
        if (if-eqz($backStack)) goto L_67;
        $ipBlockState.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_4c;
      L_4c:
        $appNavViewModel.getDefaultSignedOutRoute();
      L_52:
        BackStackExtensionsKt.navigateTo($backStack, AppNavViewModel.getDefaultSignedOutRoute(..), zt5.getValue(..));
      L_5a:
        Intrinsics.c(zt5.getValue(..), vu$c.a);
        if (if-eqz(Intrinsics.c(..))) goto L_63;
      L_63:
        ra0.d();
        return 0;
      L_67:
        return Unit.a;
      L_6a:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$17$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$17$1 extends SuspendLambda {
    final AppNavViewModel $appNavViewModel;
    final vz3 $backStack;
    final zt5 $ipBlockState;
    int label;

    public AppNavScreenKt$AppNavScreen$17$1(vz3 p0, zt5 p1, AppNavViewModel p2, nv0 p3) {
        $backStack = p0;
        $ipBlockState = p1;
        $appNavViewModel = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$17$1($backStack, $ipBlockState, $appNavViewModel, p1);
        return new AppNavScreenKt$AppNavScreen$17$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$17$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$17$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$17$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$17$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$17$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_57;
        b.b(p0);
        CollectionsKt.V($backStack);
        if (if-nez(CollectionsKt.V(..))) goto L_16;
        return Unit.a;
      L_16:
        if (if-eqz(label)) goto L_1d;
        return Unit.a;
      L_1d:
        if (if-eqz(label)) goto L_24;
        return Unit.a;
      L_24:
        $ipBlockState.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_3b;
        if (if-nez(zt5.getValue(..))) goto L_3b;
        BackStackExtensionsKt.navigateTo($backStack, AppRoute$AuthRoute$IpAllowlistBlockedRoute.INSTANCE, zt5.getValue(..));
      L_3b:
        $ipBlockState.getValue();
        if (if-nez(zt5.getValue(..))) goto L_54;
        if (if-eqz(AppRoute$AuthRoute$IpAllowlistBlockedRoute.INSTANCE)) goto L_54;
        $appNavViewModel.getDefaultSignedOutRoute();
        BackStackExtensionsKt.navigateTo($backStack, AppNavViewModel.getDefaultSignedOutRoute(..), zt5.getValue(..));
      L_54:
        return Unit.a;
      L_57:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$20$14$5$1$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$20$14$5$1$1 extends SuspendLambda {
    final AppNavViewModel $appNavViewModel;
    final vz3 $backStack;
    final Context $context;
    int label;

    public AppNavScreenKt$AppNavScreen$20$14$5$1$1(AppNavViewModel p0, vz3 p1, Context p2, nv0 p3) {
        $appNavViewModel = p0;
        $backStack = p1;
        $context = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$20$14$5$1$1($appNavViewModel, $backStack, $context, p1);
        return new AppNavScreenKt$AppNavScreen$20$14$5$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$20$14$5$1$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$20$14$5$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$20$14$5$1$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$20$14$5$1$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$20$14$5$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_2b;
        b.b(p0);
        $appNavViewModel.testResetOnboarding();
        $appNavViewModel.getDefaultSignedInRoute();
        BackStackExtensionsKt.navigateTo($backStack, AppNavViewModel.getDefaultSignedInRoute(..), 0);
        Toast.makeText($context, "Onboarding reset. Please revoke permissions in Settings to fully reset.", 1);
        Toast.makeText(..).show();
        return Unit.a;
      L_2b:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$20$27$1$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$20$27$1$1 extends SuspendLambda {
    final StylesViewModel $stylesViewModel;
    int label;

    public AppNavScreenKt$AppNavScreen$20$27$1$1(StylesViewModel p0, nv0 p1) {
        $stylesViewModel = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$20$27$1$1($stylesViewModel, p1);
        return new AppNavScreenKt$AppNavScreen$20$27$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$20$27$1$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$20$27$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$20$27$1$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$20$27$1$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$20$27$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_11;
        b.b(p0);
        $stylesViewModel.enterPersonalizationFlow();
        return Unit.a;
      L_11:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$20$28$1$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$20$28$1$1 extends SuspendLambda {
    final StyleCategory $category;
    final StylesViewModel $stylesViewModel;
    int label;

    public AppNavScreenKt$AppNavScreen$20$28$1$1(StylesViewModel p0, StyleCategory p1, nv0 p2) {
        $stylesViewModel = p0;
        $category = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$20$28$1$1($stylesViewModel, $category, p1);
        return new AppNavScreenKt$AppNavScreen$20$28$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$20$28$1$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$20$28$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$20$28$1$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$20$28$1$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$20$28$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_13;
        b.b(p0);
        $stylesViewModel.initializeStep($category);
        return Unit.a;
      L_13:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$20$28$2$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$20$28$2$1 extends SuspendLambda {
    final vz3 $backStack;
    final Context $context;
    final StylesViewModel $stylesViewModel;
    int label;

    public AppNavScreenKt$AppNavScreen$20$28$2$1(StylesViewModel p0, vz3 p1, Context p2, nv0 p3) {
        $stylesViewModel = p0;
        $backStack = p1;
        $context = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$20$28$2$1($stylesViewModel, $backStack, $context, p1);
        return new AppNavScreenKt$AppNavScreen$20$28$2$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$20$28$2$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$20$28$2$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$20$28$2$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$20$28$2$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$20$28$2$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-eq(label, 1)) goto L_10;
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_10:
        b.b(p0);
      L_14:
        b.b(p0);
        $stylesViewModel.getNavEvents();
        new AppNavScreenKt$AppNavScreen$20$28$2$1$1($backStack, $context);
        label = 1;
        StylesViewModel.getNavEvents(..).collect(new AppNavScreenKt$AppNavScreen$20$28$2$1$1(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_2f;
        return CoroutineSingletons.d;
      L_2f:
        l61.b();
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$20$28$2$1$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$20$28$2$1$1 {
    final vz3 $backStack;
    final Context $context;

    public AppNavScreenKt$AppNavScreen$20$28$2$1$1(vz3 p0, Context p1) {
        $backStack = p0;
        $context = p1;
        new Object();
        return;
    }

    public static boolean a(c04 p0) {
        AppNavScreenKt$AppNavScreen$20$28$2$1$1.emit$lambda$0(p0);
        return AppNavScreenKt$AppNavScreen$20$28$2$1$1.emit$lambda$0(..);
    }

    private static final boolean emit$lambda$0(c04 p0) {
        p0.getClass();
        if (if-nez(v0)) goto L_e;
        if (if-eqz(p0)) goto L_c;
      L_c:
        return 0;
      L_e:
        return 1;
    }

    public final Object emit(PersonalizationNavAction p0, nv0 p1) {
        if (if-eqz(p1)) goto L_17;
        p0.getStepIndex();
        new AppRoute$SignedInRoute$PersonalizationStepRoute(PersonalizationNavAction$GoToStep.getStepIndex(..));
        d.add(new AppRoute$SignedInRoute$PersonalizationStepRoute(..));
      L_17:
        if (if-eqz(new AppRoute$SignedInRoute$PersonalizationStepRoute(..))) goto L_27;
        new a(0);
        sk0.x($backStack, new a(..));
      L_27:
        if (if-nez(new AppRoute$SignedInRoute$PersonalizationStepRoute(..))) goto L_39;
        Intrinsics.c(new a(..), PersonalizationNavAction$SaveFailed.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_34;
      L_34:
        ra0.d();
        return 0;
      L_39:
        Toast.makeText($context, R$string.styles_step_save_failed, 0);
        Toast.makeText(..).show();
      L_44:
        return Unit.a;
    }

    public Object emit(Object p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$20$28$2$1$1.emit(p0, p1);
        return AppNavScreenKt$AppNavScreen$20$28$2$1$1.emit(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$4$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$4$1 extends SuspendLambda {
    final Activity $activity;
    final boolean $darkSystemBarIcons;
    int label;

    public AppNavScreenKt$AppNavScreen$4$1(Activity p0, boolean p1, nv0 p2) {
        $activity = p0;
        $darkSystemBarIcons = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$4$1($activity, $darkSystemBarIcons, p1);
        return new AppNavScreenKt$AppNavScreen$4$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$4$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$4$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$4$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$4$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$4$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_2b;
        b.b(p0);
        if (if-eqz($activity)) goto L_28;
        $activity.getWindow();
        if (if-nez(Activity.getWindow(..))) goto L_14;
      L_14:
        Activity.getWindow(..).getDecorView();
        new cu2(Window.getDecorView(..), Activity.getWindow(..));
        new cu2(..).C($darkSystemBarIcons);
        new cu2(..).B($darkSystemBarIcons);
        return Unit.a;
      L_28:
        return Unit.a;
      L_2b:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$5$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$5$1 extends SuspendLambda {
    final AppNavViewModel $appNavViewModel;
    final vz3 $backStack;
    int label;

    public AppNavScreenKt$AppNavScreen$5$1(AppNavViewModel p0, vz3 p1, nv0 p2) {
        $appNavViewModel = p0;
        $backStack = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$5$1($appNavViewModel, $backStack, p1);
        return new AppNavScreenKt$AppNavScreen$5$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$5$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$5$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$5$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$5$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$5$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-eq(label, 1)) goto L_10;
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_10:
        b.b(p0);
      L_14:
        b.b(p0);
        $appNavViewModel.getMonetizationEnabledFlow();
        new AppNavScreenKt$AppNavScreen$5$1$1($backStack);
        label = 1;
        Flow.collect(new AppNavScreenKt$AppNavScreen$5$1$1(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_2d;
        return CoroutineSingletons.d;
      L_2d:
        l61.b();
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$5$1$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$5$1$1 {
    final vz3 $backStack;

    public AppNavScreenKt$AppNavScreen$5$1$1(vz3 p0) {
        $backStack = p0;
        new Object();
        return;
    }

    public static boolean a(c04 p0) {
        AppNavScreenKt$AppNavScreen$5$1$1.emit$lambda$0(p0);
        return AppNavScreenKt$AppNavScreen$5$1$1.emit$lambda$0(..);
    }

    private static final boolean emit$lambda$0(c04 p0) {
        p0.getClass();
        return p0;
    }

    public Object emit(Object p0, nv0 p1) {
        p0.booleanValue();
        AppNavScreenKt$AppNavScreen$5$1$1.emit(Boolean.booleanValue(..), p1);
        return AppNavScreenKt$AppNavScreen$5$1$1.emit(..);
    }

    public final Object emit(boolean p0, nv0 p1) {
        if (if-nez(p0)) goto L_d;
        new a(1);
        sk0.x($backStack, new a(..));
      L_d:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$6$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$6$1 extends SuspendLambda {
    final AppNavViewModel $appNavViewModel;
    final zt5 $ghostKind$delegate;
    int label;

    public AppNavScreenKt$AppNavScreen$6$1(AppNavViewModel p0, zt5 p1, nv0 p2) {
        $appNavViewModel = p0;
        $ghostKind$delegate = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$6$1($appNavViewModel, $ghostKind$delegate, p1);
        return new AppNavScreenKt$AppNavScreen$6$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$6$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$6$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$6$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$6$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$6$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_1b;
        b.b(p0);
        AppNavScreenKt.access$AppNavScreen$lambda$22($ghostKind$delegate);
        if (if-eq(AppNavScreenKt.access$AppNavScreen$lambda$22(..), GhostKind.None)) goto L_18;
        $appNavViewModel.checkInAppUpdateForGhost();
      L_18:
        return Unit.a;
      L_1b:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$7$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$7$1 extends SuspendLambda {
    final AppNavViewModel $appNavViewModel;
    final xk3 $inAppUpdateLauncher;
    int label;

    public AppNavScreenKt$AppNavScreen$7$1(AppNavViewModel p0, xk3 p1, nv0 p2) {
        $appNavViewModel = p0;
        $inAppUpdateLauncher = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$7$1($appNavViewModel, $inAppUpdateLauncher, p1);
        return new AppNavScreenKt$AppNavScreen$7$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$7$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$7$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$7$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$7$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$7$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_d;
        b.b(p0);
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        $appNavViewModel.getGhostUpdateActionEvent();
        new AppNavScreenKt$AppNavScreen$7$1$1($appNavViewModel, $inAppUpdateLauncher);
        label = 1;
        Flow.collect(new AppNavScreenKt$AppNavScreen$7$1$1(..), 0);
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_2f;
        return CoroutineSingletons.d;
      L_2f:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$7$1$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$7$1$1 {
    final AppNavViewModel $appNavViewModel;
    final xk3 $inAppUpdateLauncher;

    public AppNavScreenKt$AppNavScreen$7$1$1(AppNavViewModel p0, xk3 p1) {
        $appNavViewModel = p0;
        $inAppUpdateLauncher = p1;
        new Object();
        return;
    }

    public Object emit(Object p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$7$1$1.emit(p0, p1);
        return AppNavScreenKt$AppNavScreen$7$1$1.emit(..);
    }

    public final Object emit(Unit p0, nv0 p1) {
        $appNavViewModel.startInAppUpdate($inAppUpdateLauncher);
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$8$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$8$1 extends SuspendLambda {
    final AppNavViewModel $appNavViewModel;
    final ec3 $lifecycleOwner;
    final boolean $updateDownloaded;
    int label;

    public AppNavScreenKt$AppNavScreen$8$1(boolean p0, ec3 p1, AppNavViewModel p2, nv0 p3) {
        $updateDownloaded = p0;
        $lifecycleOwner = p1;
        $appNavViewModel = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$8$1($updateDownloaded, $lifecycleOwner, $appNavViewModel, p1);
        return new AppNavScreenKt$AppNavScreen$8$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$8$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$8$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$8$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$8$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$8$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_e;
        b.b(p0);
      L_e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        if (if-nez($updateDownloaded)) goto L_1e;
        return Unit.a;
      L_1e:
        new AppNavScreenKt$AppNavScreen$8$1$1($appNavViewModel, 0);
        label = 1;
        u.a($lifecycleOwner, Lifecycle$State.w, new AppNavScreenKt$AppNavScreen$8$1$1(..), Unit.a);
        if (if-ne(u.a(..), CoroutineSingletons.d)) goto L_32;
        return CoroutineSingletons.d;
      L_32:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$8$1$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$8$1$1 extends SuspendLambda {
    final AppNavViewModel $appNavViewModel;
    int label;

    public AppNavScreenKt$AppNavScreen$8$1$1(AppNavViewModel p0, nv0 p1) {
        $appNavViewModel = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$8$1$1($appNavViewModel, p1);
        return new AppNavScreenKt$AppNavScreen$8$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$8$1$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$8$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$8$1$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$8$1$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$8$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_11;
        b.b(p0);
        $appNavViewModel.completeInAppUpdateIfReady();
        return Unit.a;
      L_11:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$9$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavScreenKt$AppNavScreen$9$1 extends SuspendLambda {
    final vz3 $backStack;
    final uy3 $isOnAuthRoute$delegate;
    int label;

    public AppNavScreenKt$AppNavScreen$9$1(vz3 p0, uy3 p1, nv0 p2) {
        $backStack = p0;
        $isOnAuthRoute$delegate = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavScreenKt$AppNavScreen$9$1($backStack, $isOnAuthRoute$delegate, p1);
        return new AppNavScreenKt$AppNavScreen$9$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavScreenKt$AppNavScreen$9$1.invoke(p0, p1);
        return AppNavScreenKt$AppNavScreen$9$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavScreenKt$AppNavScreen$9$1.create(p0, p1);
        AppNavScreenKt$AppNavScreen$9$1.invokeSuspend(Unit.a);
        return AppNavScreenKt$AppNavScreen$9$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_28;
        b.b(p0);
        CollectionsKt.V($backStack);
        if (if-eqz(label)) goto L_21;
        if (if-nez(label)) goto L_21;
        if (if-nez(CollectionsKt.V(..))) goto L_21;
      L_21:
      L_22:
        AppNavScreenKt.access$AppNavScreen$lambda$15($isOnAuthRoute$delegate, 0);
        return Unit.a;
      L_28:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$29$0$$inlined$onDispose$1
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$29$0$$inlined$onDispose$1 {
    final ec3 $lifecycleOwner$inlined;
    final m $observer$inlined;

    public AppNavScreenKt$AppNavScreen$lambda$29$0$$inlined$onDispose$1(ec3 p0, m p1) {
        $lifecycleOwner$inlined = p0;
        $observer$inlined = p1;
        new Object();
        return;
    }

    public void dispose() {
        $lifecycleOwner$inlined.getLifecycle();
        ec3.getLifecycle(..).removeObserver($observer$inlined);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$1
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$1 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$1 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$1();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$1(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$1() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$10
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$10 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$10 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$10();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$10(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$10() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$11
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$11 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$11 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$11();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$11(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$11() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$12
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$12 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$12 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$12();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$12(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$12() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$13
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$13 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$13 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$13();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$13(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$13() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$14
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$14 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$14 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$14();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$14(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$14() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$15
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$15 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$15 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$15();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$15(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$15() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$16
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$16 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$16 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$16();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$16(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$16() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$17
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$17 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$17 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$17();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$17(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$17() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$18
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$18 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$18 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$18();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$18(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$18() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$19
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$19 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$19 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$19();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$19(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$19() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$2
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$2 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$2 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$2();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$2(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$2() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$20
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$20 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$20 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$20();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$20(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$20() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$21
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$21 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$21 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$21();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$21(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$21() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$22
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$22 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$22 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$22();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$22(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$22() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$23
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$23 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$23 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$23();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$23(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$23() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$24
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$24 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$24 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$24();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$24(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$24() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$25
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$25 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$25 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$25();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$25(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$25() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$26
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$26 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$26 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$26();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$26(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$26() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$27
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$27 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$27 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$27();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$27(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$27() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$28
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$28 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$28 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$28();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$28(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$28() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$29
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$29 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$29 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$29();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$29(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$29() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$3
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$3 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$3 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$3();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$3(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$3() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$30
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$30 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$30 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$30();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$30(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$30() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$31
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$31 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$31 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$31();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$31(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$31() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$4
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$4 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$4 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$4();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$4(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$4() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$5
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$5 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$5 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$5();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$5(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$5() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$6
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$6 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$6 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$6();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$6(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$6() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$7
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$7 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$7 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$7();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$7(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$7() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$8
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$8 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$8 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$8();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$8(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$8() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$9
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$9 {
    public static final AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$9 INSTANCE;

    static <clinit>() {
        new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$9();
        INSTANCE = new AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$9(..);
        return;
    }

    public AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$9() {
        new Object();
        return;
    }

    public final Object invoke(Object p0) {
        p0.toString();
        return Object.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavViewModel$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavViewModel$1 extends SuspendLambda {
    int label;
    final AppNavViewModel this$0;

    public AppNavViewModel$1(AppNavViewModel p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavViewModel$1(this$0, p1);
        return new AppNavViewModel$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavViewModel$1.invoke(p0, p1);
        return AppNavViewModel$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavViewModel$1.create(p0, p1);
        AppNavViewModel$1.create(..).invokeSuspend(Unit.a);
        return AppNavViewModel$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-eq(label, 1)) goto L_10;
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_10:
        b.b(p0);
      L_14:
        b.b(p0);
        AppNavViewModel.access$getAuthenticatorRepository$p(this$0);
        AuthenticatorRepository.g0();
        new AppNavViewModel$1$1(this$0);
        label = 1;
        AuthenticatorRepository.g0(..).collect(new AppNavViewModel$1$1(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_31;
        return CoroutineSingletons.d;
      L_31:
        l61.b();
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavViewModel$1$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavViewModel$1$1 {
    final AppNavViewModel this$0;

    public AppNavViewModel$1$1(AppNavViewModel p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public Object emit(Object p0, nv0 p1) {
        AppNavViewModel$1$1.emit(p0, p1);
        return AppNavViewModel$1$1.emit(..);
    }

    public final Object emit(vu p0, nv0 p1) {
        Intrinsics.c(p0, vu$b.a);
        if (if-eqz(Intrinsics.c(..))) goto L_d;
        this$0.onPlanPageRequestConsumed();
      L_d:
        Intrinsics.c(p0, vu$a.a);
        if (if-eqz(Intrinsics.c(..))) goto L_1e;
        AppNavViewModel.access$getAuthenticatorRepository$p(this$0);
        AuthenticatorRepository.G0();
      L_1e:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavViewModel$Companion
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavViewModel$Companion {
    private AppNavViewModel$Companion() {
        new Object();
        return;
    }

    public AppNavViewModel$Companion(DefaultConstructorMarker p0) {
        new AppNavViewModel$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavViewModel$handleAuthDeepLink$2
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavViewModel$handleAuthDeepLink$2 extends SuspendLambda {
    final String $accessToken;
    final c $provider;
    final String $refreshToken;
    private Object L$0;
    int label;
    final AppNavViewModel this$0;

    public AppNavViewModel$handleAuthDeepLink$2(AppNavViewModel p0, String p1, String p2, c p3, nv0 p4) {
        this$0 = p0;
        $accessToken = p1;
        $refreshToken = p2;
        $provider = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavViewModel$handleAuthDeepLink$2(this$0, $accessToken, $refreshToken, $provider, p1);
        L$0 = p0;
        return new AppNavViewModel$handleAuthDeepLink$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavViewModel$handleAuthDeepLink$2.invoke(p0, p1);
        return AppNavViewModel$handleAuthDeepLink$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavViewModel$handleAuthDeepLink$2.create(p0, p1);
        AppNavViewModel$handleAuthDeepLink$2.invokeSuspend(Unit.a);
        return AppNavViewModel$handleAuthDeepLink$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_1c;
        if (if-ne(label, 1)) goto L_15;
        b.b(p0);
      L_15:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_1c:
        b.b(p0);
        AppNavViewModel.access$getAuthenticatorRepository$p(this$0);
        L$0 = L$0;
        label = 1;
        AuthenticatorRepository.y0($accessToken, $refreshToken, 0);
        if (if-ne(AuthenticatorRepository.y0(..), CoroutineSingletons.d)) goto L_34;
        return CoroutineSingletons.d;
      L_34:
        KotlinExtensionKt.tag(L$0);
        new StringBuilder("#auth client setup starting for successful ");
        new StringBuilder(..).append($provider);
        new StringBuilder(..).append(" authentication");
        new StringBuilder(..).toString();
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), StringBuilder.toString(..));
        AppNavViewModel.access$get_isResolvingAuthDeepLink$p(this$0);
        MutableStateFlow.setValue(Boolean.FALSE);
        return Unit.a;
      L_5c:
        AppNavViewModel.access$get_isResolvingAuthDeepLink$p(this$0);
        MutableStateFlow.setValue(Boolean.FALSE);
        throw Boolean.FALSE;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavViewModel$handleAuthDeepLink$route$4
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavViewModel$handleAuthDeepLink$route$4 extends FunctionReferenceImpl {
    public AppNavViewModel$handleAuthDeepLink$route$4(Object p0) {
        new FunctionReference(1, p0, AuthenticatorRepository.class, "onAuthErrorLinkReceived", "onAuthErrorLinkReceived(Lcom/wispr/auth/AuthErrorLink;)Z", 0);
        return;
    }

    public final Boolean invoke(cu p0) {
        p0.getClass();
        receiver.F0(p0);
        Boolean.valueOf(AuthenticatorRepository.F0(..));
        return Boolean.valueOf(..);
    }

    public Object invoke(Object p0) {
        AppNavViewModel$handleAuthDeepLink$route$4.invoke(p0);
        return AppNavViewModel$handleAuthDeepLink$route$4.invoke(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavViewModel$handleAuthDeepLink$route$5
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavViewModel$handleAuthDeepLink$route$5 extends FunctionReferenceImpl {
    public AppNavViewModel$handleAuthDeepLink$route$5(Object p0) {
        new FunctionReference(0, p0, AuthSessionStore.class, "clear", "clear()V", 0);
        return;
    }

    public Object invoke() {
        AppNavViewModel$handleAuthDeepLink$route$5.invoke();
        return Unit.a;
    }

    public final void invoke() {
        receiver.c();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavViewModel$signOut$1
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavViewModel$signOut$1 extends SuspendLambda {
    int label;
    final AppNavViewModel this$0;

    public AppNavViewModel$signOut$1(AppNavViewModel p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppNavViewModel$signOut$1(this$0, p1);
        return new AppNavViewModel$signOut$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppNavViewModel$signOut$1.invoke(p0, p1);
        return AppNavViewModel$signOut$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppNavViewModel$signOut$1.create(p0, p1);
        AppNavViewModel$signOut$1.create(..).invokeSuspend(Unit.a);
        return AppNavViewModel$signOut$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_e;
        b.b(p0);
      L_e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        AppNavViewModel.access$getAuthenticatorRepository$p(this$0);
        label = 1;
        AuthenticatorRepository.e1(AppNavViewModel.access$getAuthenticatorRepository$p(..), 0, "call to 'resume' before 'invoke' with coroutine", 1, 0);
        if (if-ne(AuthenticatorRepository.e1(..), CoroutineSingletons.d)) goto L_27;
        return CoroutineSingletons.d;
      L_27:
        AppNavViewModel.access$getAnalyticsInteractor$p(this$0);
        AnalyticsInteractor.reset();
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavViewModel_HiltModules$BindsModule
// ============================================================
package com.wispr.flowapp.navigation;

public abstract class AppNavViewModel_HiltModules$BindsModule {
    private AppNavViewModel_HiltModules$BindsModule() {
        new Object();
        return;
    }

    public abstract dp6 binds(AppNavViewModel p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavViewModel_HiltModules$KeyModule
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppNavViewModel_HiltModules$KeyModule {
    private AppNavViewModel_HiltModules$KeyModule() {
        new Object();
        return;
    }

    public static boolean provide() {
        return 1;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppNavViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder
// ============================================================
package com.wispr.flowapp.navigation;

final class AppNavViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder {
    static final AppNavViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE;

    static <clinit>() {
        new AppNavViewModel_HiltModules_KeyModule_ProvideFactory();
        INSTANCE = new AppNavViewModel_HiltModules_KeyModule_ProvideFactory(..);
        return;
    }

    private AppNavViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute
// ============================================================
package com.wispr.flowapp.navigation;

public abstract class AppRoute$AuthRoute {
    public static final AppRoute$AuthRoute$Companion Companion;

    static <clinit>() {
        Companion = AppRoute$AuthRoute$Companion.$$INSTANCE;
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$AuthRecoveryRoute
// ============================================================
package com.wispr.flowapp.navigation;

public abstract class AppRoute$AuthRoute$AuthRecoveryRoute {
}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute {
    public static final int $stable;
    public static final AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$Companion Companion;
    private final String email;

    static <clinit>() {
        new AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$Companion(0);
        Companion = new AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$Companion(..);
        return;
    }

    public AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute(int p0, String p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        email = p1;
        return;
      L_b:
        AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer.getDescriptor();
        de4.H(p0, 1, AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer.getDescriptor(..));
        throw 0;
    }

    public AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute(String p0) {
        p0.getClass();
        new Object();
        email = p0;
        return;
    }

    public static AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute copy$default(AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(email);
        return AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute.copy(..);
    }

    public static final void write$Self$app(AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, email);
        return;
    }

    public final String component1() {
        return email;
    }

    public final AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute copy(String p0) {
        p0.getClass();
        new AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute(p0);
        return new AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(email, email);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getEmail() {
        return email;
    }

    public int hashCode() {
        email.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        db0.j("ForgotPasswordRoute(email=", email, ")");
        return db0.j(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer {
    public static final int $stable;
    public static final AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer();
        INSTANCE = new AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.AuthRoute.AuthRecoveryRoute.ForgotPasswordRoute", new AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("email", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer() {
        new Object();
        return;
    }

    public final KSerializer[] childSerializers() {
        return 1;
    }

    public final AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute deserialize(Decoder p0) {
        p0.getClass();
        p0.a(AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer.descriptor);
      L_f:
        if (if-eqz(1)) goto L_26;
        Decoder.a(..).u(AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer.descriptor);
        if (if-eq(kp0.u(..), -1)) goto L_24;
        if (if-nez(kp0.u(..))) goto L_20;
        Decoder.a(..).r(AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer.descriptor, 0);
      L_20:
        l61.f(kp0.u(..));
        return 0;
      L_24:
      L_26:
        Decoder.a(..).b(AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer.descriptor);
        new AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute(1, kp0.r(..), 0);
        return new AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute(..);
    }

    public Object deserialize(Decoder p0) {
        AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer.deserialize(p0);
        return AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer.deserialize(..);
    }

    public final SerialDescriptor getDescriptor() {
        return AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer.descriptor;
    }

    public final void serialize(Encoder p0, AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute p1) {
        p0.getClass();
        p1.getClass();
        p0.a(AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer.descriptor);
        AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute.write$Self$app(p1, Encoder.a(..), AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer.descriptor);
        Encoder.a(..).b(AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer.descriptor);
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$Companion
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$Companion {
    private AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$Companion() {
        new Object();
        return;
    }

    public AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$Companion(DefaultConstructorMarker p0) {
        new AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$Companion();
        return;
    }

    public final KSerializer serializer() {
        return AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$Companion
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$Companion {
    static final AppRoute$AuthRoute$Companion $$INSTANCE;

    static <clinit>() {
        new AppRoute$AuthRoute$Companion();
        $$INSTANCE = new AppRoute$AuthRoute$Companion(..);
        return;
    }

    private AppRoute$AuthRoute$Companion() {
        new Object();
        return;
    }

    public final KSerializer serializer() {
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$EducateWhatIsFlowRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$EmailRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$EmailSignInRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$EmailSignUpRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$ExistingProviderRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$IpAllowlistBlockedRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$SignUpRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$SsoRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$ValuePropRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute.class);
        new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.EducateWhatIsFlowRoute", AppRoute$AuthRoute$EducateWhatIsFlowRoute.INSTANCE, 3);
        new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.EmailRoute", AppRoute$AuthRoute$EmailRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.AuthRoute.EducateWhatIsFlowRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.IpAllowlistBlockedRoute", AppRoute$AuthRoute$IpAllowlistBlockedRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.AuthRoute.EmailRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.SignUpRoute", AppRoute$AuthRoute$SignUpRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.AuthRoute.IpAllowlistBlockedRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.SsoRoute", AppRoute$AuthRoute$SsoRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.AuthRoute.SignUpRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.ValuePropRoute", AppRoute$AuthRoute$ValuePropRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.AuthRoute.SsoRoute");
        new ke5("com.wispr.flowapp.navigation.AppRoute.AuthRoute", g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), 12, new wm1(..));
        return new ke5(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$EducateWhatIsFlowRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$EducateWhatIsFlowRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$AuthRoute$EducateWhatIsFlowRoute INSTANCE;

    static <clinit>() {
        new AppRoute$AuthRoute$EducateWhatIsFlowRoute();
        INSTANCE = new AppRoute$AuthRoute$EducateWhatIsFlowRoute(..);
        new zn(0);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$AuthRoute$EducateWhatIsFlowRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.EducateWhatIsFlowRoute", AppRoute$AuthRoute$EducateWhatIsFlowRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$AuthRoute$EducateWhatIsFlowRoute._init_$_anonymous_();
        return AppRoute$AuthRoute$EducateWhatIsFlowRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return -226912076;
    }

    public final KSerializer serializer() {
        AppRoute$AuthRoute$EducateWhatIsFlowRoute.get$cachedSerializer();
        return AppRoute$AuthRoute$EducateWhatIsFlowRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "EducateWhatIsFlowRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$EmailRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$EmailRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$AuthRoute$EmailRoute INSTANCE;

    static <clinit>() {
        new AppRoute$AuthRoute$EmailRoute();
        INSTANCE = new AppRoute$AuthRoute$EmailRoute(..);
        new zn(1);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$AuthRoute$EmailRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.EmailRoute", AppRoute$AuthRoute$EmailRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$AuthRoute$EmailRoute._init_$_anonymous_();
        return AppRoute$AuthRoute$EmailRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return 1842778937;
    }

    public final KSerializer serializer() {
        AppRoute$AuthRoute$EmailRoute.get$cachedSerializer();
        return AppRoute$AuthRoute$EmailRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "EmailRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$EmailSignInRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$EmailSignInRoute {
    public static final int $stable;
    public static final AppRoute$AuthRoute$EmailSignInRoute$Companion Companion;
    private final String email;

    static <clinit>() {
        new AppRoute$AuthRoute$EmailSignInRoute$Companion(0);
        Companion = new AppRoute$AuthRoute$EmailSignInRoute$Companion(..);
        return;
    }

    public AppRoute$AuthRoute$EmailSignInRoute(int p0, String p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        email = p1;
        return;
      L_b:
        AppRoute$AuthRoute$EmailSignInRoute$$serializer.getDescriptor();
        de4.H(p0, 1, AppRoute$AuthRoute$EmailSignInRoute$$serializer.getDescriptor(..));
        throw 0;
    }

    public AppRoute$AuthRoute$EmailSignInRoute(String p0) {
        p0.getClass();
        new Object();
        email = p0;
        return;
    }

    public static AppRoute$AuthRoute$EmailSignInRoute copy$default(AppRoute$AuthRoute$EmailSignInRoute p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(email);
        return AppRoute$AuthRoute$EmailSignInRoute.copy(..);
    }

    public static final void write$Self$app(AppRoute$AuthRoute$EmailSignInRoute p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, email);
        return;
    }

    public final String component1() {
        return email;
    }

    public final AppRoute$AuthRoute$EmailSignInRoute copy(String p0) {
        p0.getClass();
        new AppRoute$AuthRoute$EmailSignInRoute(p0);
        return new AppRoute$AuthRoute$EmailSignInRoute(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(email, email);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getEmail() {
        return email;
    }

    public int hashCode() {
        email.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        db0.j("EmailSignInRoute(email=", email, ")");
        return db0.j(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$EmailSignInRoute$$serializer
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$EmailSignInRoute$$serializer {
    public static final int $stable;
    public static final AppRoute$AuthRoute$EmailSignInRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new AppRoute$AuthRoute$EmailSignInRoute$$serializer();
        INSTANCE = new AppRoute$AuthRoute$EmailSignInRoute$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.AuthRoute.EmailSignInRoute", new AppRoute$AuthRoute$EmailSignInRoute$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("email", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private AppRoute$AuthRoute$EmailSignInRoute$$serializer() {
        new Object();
        return;
    }

    public final KSerializer[] childSerializers() {
        return 1;
    }

    public final AppRoute$AuthRoute$EmailSignInRoute deserialize(Decoder p0) {
        p0.getClass();
        p0.a(AppRoute$AuthRoute$EmailSignInRoute$$serializer.descriptor);
      L_f:
        if (if-eqz(1)) goto L_26;
        Decoder.a(..).u(AppRoute$AuthRoute$EmailSignInRoute$$serializer.descriptor);
        if (if-eq(kp0.u(..), -1)) goto L_24;
        if (if-nez(kp0.u(..))) goto L_20;
        Decoder.a(..).r(AppRoute$AuthRoute$EmailSignInRoute$$serializer.descriptor, 0);
      L_20:
        l61.f(kp0.u(..));
        return 0;
      L_24:
      L_26:
        Decoder.a(..).b(AppRoute$AuthRoute$EmailSignInRoute$$serializer.descriptor);
        new AppRoute$AuthRoute$EmailSignInRoute(1, kp0.r(..), 0);
        return new AppRoute$AuthRoute$EmailSignInRoute(..);
    }

    public Object deserialize(Decoder p0) {
        AppRoute$AuthRoute$EmailSignInRoute$$serializer.deserialize(p0);
        return AppRoute$AuthRoute$EmailSignInRoute$$serializer.deserialize(..);
    }

    public final SerialDescriptor getDescriptor() {
        return AppRoute$AuthRoute$EmailSignInRoute$$serializer.descriptor;
    }

    public final void serialize(Encoder p0, AppRoute$AuthRoute$EmailSignInRoute p1) {
        p0.getClass();
        p1.getClass();
        p0.a(AppRoute$AuthRoute$EmailSignInRoute$$serializer.descriptor);
        AppRoute$AuthRoute$EmailSignInRoute.write$Self$app(p1, Encoder.a(..), AppRoute$AuthRoute$EmailSignInRoute$$serializer.descriptor);
        Encoder.a(..).b(AppRoute$AuthRoute$EmailSignInRoute$$serializer.descriptor);
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        AppRoute$AuthRoute$EmailSignInRoute$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$EmailSignInRoute$Companion
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$EmailSignInRoute$Companion {
    private AppRoute$AuthRoute$EmailSignInRoute$Companion() {
        new Object();
        return;
    }

    public AppRoute$AuthRoute$EmailSignInRoute$Companion(DefaultConstructorMarker p0) {
        new AppRoute$AuthRoute$EmailSignInRoute$Companion();
        return;
    }

    public final KSerializer serializer() {
        return AppRoute$AuthRoute$EmailSignInRoute$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$EmailSignUpRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$EmailSignUpRoute {
    public static final int $stable;
    public static final AppRoute$AuthRoute$EmailSignUpRoute$Companion Companion;
    private final String email;

    static <clinit>() {
        new AppRoute$AuthRoute$EmailSignUpRoute$Companion(0);
        Companion = new AppRoute$AuthRoute$EmailSignUpRoute$Companion(..);
        return;
    }

    public AppRoute$AuthRoute$EmailSignUpRoute(int p0, String p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        email = p1;
        return;
      L_b:
        AppRoute$AuthRoute$EmailSignUpRoute$$serializer.getDescriptor();
        de4.H(p0, 1, AppRoute$AuthRoute$EmailSignUpRoute$$serializer.getDescriptor(..));
        throw 0;
    }

    public AppRoute$AuthRoute$EmailSignUpRoute(String p0) {
        p0.getClass();
        new Object();
        email = p0;
        return;
    }

    public static AppRoute$AuthRoute$EmailSignUpRoute copy$default(AppRoute$AuthRoute$EmailSignUpRoute p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(email);
        return AppRoute$AuthRoute$EmailSignUpRoute.copy(..);
    }

    public static final void write$Self$app(AppRoute$AuthRoute$EmailSignUpRoute p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, email);
        return;
    }

    public final String component1() {
        return email;
    }

    public final AppRoute$AuthRoute$EmailSignUpRoute copy(String p0) {
        p0.getClass();
        new AppRoute$AuthRoute$EmailSignUpRoute(p0);
        return new AppRoute$AuthRoute$EmailSignUpRoute(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(email, email);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getEmail() {
        return email;
    }

    public int hashCode() {
        email.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        db0.j("EmailSignUpRoute(email=", email, ")");
        return db0.j(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$EmailSignUpRoute$$serializer
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$EmailSignUpRoute$$serializer {
    public static final int $stable;
    public static final AppRoute$AuthRoute$EmailSignUpRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new AppRoute$AuthRoute$EmailSignUpRoute$$serializer();
        INSTANCE = new AppRoute$AuthRoute$EmailSignUpRoute$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.AuthRoute.EmailSignUpRoute", new AppRoute$AuthRoute$EmailSignUpRoute$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("email", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private AppRoute$AuthRoute$EmailSignUpRoute$$serializer() {
        new Object();
        return;
    }

    public final KSerializer[] childSerializers() {
        return 1;
    }

    public final AppRoute$AuthRoute$EmailSignUpRoute deserialize(Decoder p0) {
        p0.getClass();
        p0.a(AppRoute$AuthRoute$EmailSignUpRoute$$serializer.descriptor);
      L_f:
        if (if-eqz(1)) goto L_26;
        Decoder.a(..).u(AppRoute$AuthRoute$EmailSignUpRoute$$serializer.descriptor);
        if (if-eq(kp0.u(..), -1)) goto L_24;
        if (if-nez(kp0.u(..))) goto L_20;
        Decoder.a(..).r(AppRoute$AuthRoute$EmailSignUpRoute$$serializer.descriptor, 0);
      L_20:
        l61.f(kp0.u(..));
        return 0;
      L_24:
      L_26:
        Decoder.a(..).b(AppRoute$AuthRoute$EmailSignUpRoute$$serializer.descriptor);
        new AppRoute$AuthRoute$EmailSignUpRoute(1, kp0.r(..), 0);
        return new AppRoute$AuthRoute$EmailSignUpRoute(..);
    }

    public Object deserialize(Decoder p0) {
        AppRoute$AuthRoute$EmailSignUpRoute$$serializer.deserialize(p0);
        return AppRoute$AuthRoute$EmailSignUpRoute$$serializer.deserialize(..);
    }

    public final SerialDescriptor getDescriptor() {
        return AppRoute$AuthRoute$EmailSignUpRoute$$serializer.descriptor;
    }

    public final void serialize(Encoder p0, AppRoute$AuthRoute$EmailSignUpRoute p1) {
        p0.getClass();
        p1.getClass();
        p0.a(AppRoute$AuthRoute$EmailSignUpRoute$$serializer.descriptor);
        AppRoute$AuthRoute$EmailSignUpRoute.write$Self$app(p1, Encoder.a(..), AppRoute$AuthRoute$EmailSignUpRoute$$serializer.descriptor);
        Encoder.a(..).b(AppRoute$AuthRoute$EmailSignUpRoute$$serializer.descriptor);
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        AppRoute$AuthRoute$EmailSignUpRoute$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$EmailSignUpRoute$Companion
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$EmailSignUpRoute$Companion {
    private AppRoute$AuthRoute$EmailSignUpRoute$Companion() {
        new Object();
        return;
    }

    public AppRoute$AuthRoute$EmailSignUpRoute$Companion(DefaultConstructorMarker p0) {
        new AppRoute$AuthRoute$EmailSignUpRoute$Companion();
        return;
    }

    public final KSerializer serializer() {
        return AppRoute$AuthRoute$EmailSignUpRoute$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$ExistingProviderRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$ExistingProviderRoute {
    public static final int $stable;
    public static final AppRoute$AuthRoute$ExistingProviderRoute$Companion Companion;
    private final String email;
    private final String provider;

    static <clinit>() {
        new AppRoute$AuthRoute$ExistingProviderRoute$Companion(0);
        Companion = new AppRoute$AuthRoute$ExistingProviderRoute$Companion(..);
        return;
    }

    public AppRoute$AuthRoute$ExistingProviderRoute(int p0, String p1, String p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        email = p1;
        provider = p2;
        return;
      L_d:
        AppRoute$AuthRoute$ExistingProviderRoute$$serializer.getDescriptor();
        de4.H(p0, 3, AppRoute$AuthRoute$ExistingProviderRoute$$serializer.getDescriptor(..));
        throw 0;
    }

    public AppRoute$AuthRoute$ExistingProviderRoute(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        email = p0;
        provider = p1;
        return;
    }

    public static AppRoute$AuthRoute$ExistingProviderRoute copy$default(AppRoute$AuthRoute$ExistingProviderRoute p0, String p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(email, provider);
        return AppRoute$AuthRoute$ExistingProviderRoute.copy(..);
    }

    public static final void write$Self$app(AppRoute$AuthRoute$ExistingProviderRoute p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, email);
        p1.U(p2, 1, provider);
        return;
    }

    public final String component1() {
        return email;
    }

    public final String component2() {
        return provider;
    }

    public final AppRoute$AuthRoute$ExistingProviderRoute copy(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new AppRoute$AuthRoute$ExistingProviderRoute(p0, p1);
        return new AppRoute$AuthRoute$ExistingProviderRoute(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(email, email);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(provider, provider);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getEmail() {
        return email;
    }

    public final String getProvider() {
        return provider;
    }

    public int hashCode() {
        email.hashCode();
        provider.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        db0.k("ExistingProviderRoute(email=", email, ", provider=", provider, ")");
        return db0.k(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$ExistingProviderRoute$$serializer
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$ExistingProviderRoute$$serializer {
    public static final int $stable;
    public static final AppRoute$AuthRoute$ExistingProviderRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new AppRoute$AuthRoute$ExistingProviderRoute$$serializer();
        INSTANCE = new AppRoute$AuthRoute$ExistingProviderRoute$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.AuthRoute.ExistingProviderRoute", new AppRoute$AuthRoute$ExistingProviderRoute$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("email", 0);
        PluginGeneratedSerialDescriptor.j("provider", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private AppRoute$AuthRoute$ExistingProviderRoute$$serializer() {
        new Object();
        return;
    }

    public final KSerializer[] childSerializers() {
        return 2;
    }

    public final AppRoute$AuthRoute$ExistingProviderRoute deserialize(Decoder p0) {
        p0.getClass();
        p0.a(AppRoute$AuthRoute$ExistingProviderRoute$$serializer.descriptor);
      L_10:
        if (if-eqz(1)) goto L_31;
        Decoder.a(..).u(AppRoute$AuthRoute$ExistingProviderRoute$$serializer.descriptor);
        if (if-eq(kp0.u(..), -1)) goto L_2f;
        if (if-eqz(kp0.u(..))) goto L_28;
        if (if-ne(kp0.u(..), 1)) goto L_24;
        Decoder.a(..).r(AppRoute$AuthRoute$ExistingProviderRoute$$serializer.descriptor, 1);
      L_24:
        l61.f(kp0.u(..));
        return 0;
      L_28:
        Decoder.a(..).r(AppRoute$AuthRoute$ExistingProviderRoute$$serializer.descriptor, 0);
      L_2f:
      L_31:
        Decoder.a(..).b(AppRoute$AuthRoute$ExistingProviderRoute$$serializer.descriptor);
        new AppRoute$AuthRoute$ExistingProviderRoute(0, kp0.r(..), kp0.r(..), 0);
        return new AppRoute$AuthRoute$ExistingProviderRoute(..);
    }

    public Object deserialize(Decoder p0) {
        AppRoute$AuthRoute$ExistingProviderRoute$$serializer.deserialize(p0);
        return AppRoute$AuthRoute$ExistingProviderRoute$$serializer.deserialize(..);
    }

    public final SerialDescriptor getDescriptor() {
        return AppRoute$AuthRoute$ExistingProviderRoute$$serializer.descriptor;
    }

    public final void serialize(Encoder p0, AppRoute$AuthRoute$ExistingProviderRoute p1) {
        p0.getClass();
        p1.getClass();
        p0.a(AppRoute$AuthRoute$ExistingProviderRoute$$serializer.descriptor);
        AppRoute$AuthRoute$ExistingProviderRoute.write$Self$app(p1, Encoder.a(..), AppRoute$AuthRoute$ExistingProviderRoute$$serializer.descriptor);
        Encoder.a(..).b(AppRoute$AuthRoute$ExistingProviderRoute$$serializer.descriptor);
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        AppRoute$AuthRoute$ExistingProviderRoute$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$ExistingProviderRoute$Companion
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$ExistingProviderRoute$Companion {
    private AppRoute$AuthRoute$ExistingProviderRoute$Companion() {
        new Object();
        return;
    }

    public AppRoute$AuthRoute$ExistingProviderRoute$Companion(DefaultConstructorMarker p0) {
        new AppRoute$AuthRoute$ExistingProviderRoute$Companion();
        return;
    }

    public final KSerializer serializer() {
        return AppRoute$AuthRoute$ExistingProviderRoute$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$IpAllowlistBlockedRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$IpAllowlistBlockedRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$AuthRoute$IpAllowlistBlockedRoute INSTANCE;

    static <clinit>() {
        new AppRoute$AuthRoute$IpAllowlistBlockedRoute();
        INSTANCE = new AppRoute$AuthRoute$IpAllowlistBlockedRoute(..);
        new zn(2);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$AuthRoute$IpAllowlistBlockedRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.IpAllowlistBlockedRoute", AppRoute$AuthRoute$IpAllowlistBlockedRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$AuthRoute$IpAllowlistBlockedRoute._init_$_anonymous_();
        return AppRoute$AuthRoute$IpAllowlistBlockedRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return 937314865;
    }

    public final KSerializer serializer() {
        AppRoute$AuthRoute$IpAllowlistBlockedRoute.get$cachedSerializer();
        return AppRoute$AuthRoute$IpAllowlistBlockedRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "IpAllowlistBlockedRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$SignUpRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$SignUpRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$AuthRoute$SignUpRoute INSTANCE;

    static <clinit>() {
        new AppRoute$AuthRoute$SignUpRoute();
        INSTANCE = new AppRoute$AuthRoute$SignUpRoute(..);
        new zn(3);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$AuthRoute$SignUpRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.SignUpRoute", AppRoute$AuthRoute$SignUpRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$AuthRoute$SignUpRoute._init_$_anonymous_();
        return AppRoute$AuthRoute$SignUpRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return -1841364411;
    }

    public final KSerializer serializer() {
        AppRoute$AuthRoute$SignUpRoute.get$cachedSerializer();
        return AppRoute$AuthRoute$SignUpRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "SignUpRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$SsoRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$SsoRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$AuthRoute$SsoRoute INSTANCE;

    static <clinit>() {
        new AppRoute$AuthRoute$SsoRoute();
        INSTANCE = new AppRoute$AuthRoute$SsoRoute(..);
        new zn(4);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$AuthRoute$SsoRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.SsoRoute", AppRoute$AuthRoute$SsoRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$AuthRoute$SsoRoute._init_$_anonymous_();
        return AppRoute$AuthRoute$SsoRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return -602371162;
    }

    public final KSerializer serializer() {
        AppRoute$AuthRoute$SsoRoute.get$cachedSerializer();
        return AppRoute$AuthRoute$SsoRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "SsoRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$ValuePropRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$ValuePropRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$AuthRoute$ValuePropRoute INSTANCE;

    static <clinit>() {
        new AppRoute$AuthRoute$ValuePropRoute();
        INSTANCE = new AppRoute$AuthRoute$ValuePropRoute(..);
        new zn(5);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$AuthRoute$ValuePropRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.ValuePropRoute", AppRoute$AuthRoute$ValuePropRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$AuthRoute$ValuePropRoute._init_$_anonymous_();
        return AppRoute$AuthRoute$ValuePropRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return -361683103;
    }

    public final KSerializer serializer() {
        AppRoute$AuthRoute$ValuePropRoute.get$cachedSerializer();
        return AppRoute$AuthRoute$ValuePropRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "ValuePropRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$VerificationRoute
// ============================================================
package com.wispr.flowapp.navigation;

public abstract class AppRoute$AuthRoute$VerificationRoute {
}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute {
    public static final int $stable;
    public static final AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$Companion Companion;
    private final String email;

    static <clinit>() {
        new AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$Companion(0);
        Companion = new AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$Companion(..);
        return;
    }

    public AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute(int p0, String p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        email = p1;
        return;
      L_b:
        AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.getDescriptor();
        de4.H(p0, 1, AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.getDescriptor(..));
        throw 0;
    }

    public AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute(String p0) {
        p0.getClass();
        new Object();
        email = p0;
        return;
    }

    public static AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute copy$default(AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(email);
        return AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute.copy(..);
    }

    public static final void write$Self$app(AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, email);
        return;
    }

    public final String component1() {
        return email;
    }

    public final AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute copy(String p0) {
        p0.getClass();
        new AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute(p0);
        return new AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(email, email);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getEmail() {
        return email;
    }

    public int hashCode() {
        email.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        db0.j("EmailOtpRoute(email=", email, ")");
        return db0.j(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer {
    public static final int $stable;
    public static final AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer();
        INSTANCE = new AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.AuthRoute.VerificationRoute.EmailOtpRoute", new AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("email", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer() {
        new Object();
        return;
    }

    public final KSerializer[] childSerializers() {
        return 1;
    }

    public final AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute deserialize(Decoder p0) {
        p0.getClass();
        p0.a(AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.descriptor);
      L_f:
        if (if-eqz(1)) goto L_26;
        Decoder.a(..).u(AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.descriptor);
        if (if-eq(kp0.u(..), -1)) goto L_24;
        if (if-nez(kp0.u(..))) goto L_20;
        Decoder.a(..).r(AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.descriptor, 0);
      L_20:
        l61.f(kp0.u(..));
        return 0;
      L_24:
      L_26:
        Decoder.a(..).b(AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.descriptor);
        new AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute(1, kp0.r(..), 0);
        return new AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute(..);
    }

    public Object deserialize(Decoder p0) {
        AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.deserialize(p0);
        return AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.deserialize(..);
    }

    public final SerialDescriptor getDescriptor() {
        return AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.descriptor;
    }

    public final void serialize(Encoder p0, AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute p1) {
        p0.getClass();
        p1.getClass();
        p0.a(AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.descriptor);
        AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute.write$Self$app(p1, Encoder.a(..), AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.descriptor);
        Encoder.a(..).b(AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.descriptor);
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$Companion
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$Companion {
    private AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$Companion() {
        new Object();
        return;
    }

    public AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$Companion(DefaultConstructorMarker p0) {
        new AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$Companion();
        return;
    }

    public final KSerializer serializer() {
        return AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute {
    public static final int $stable;
    public static final AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$Companion Companion;
    private final String email;
    private final String userId;

    static <clinit>() {
        new AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$Companion(0);
        Companion = new AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$Companion(..);
        return;
    }

    public AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute(int p0, String p1, String p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        email = p1;
        userId = p2;
        return;
      L_d:
        AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer.getDescriptor();
        de4.H(p0, 3, AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer.getDescriptor(..));
        throw 0;
    }

    public AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        email = p0;
        userId = p1;
        return;
    }

    public static AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute copy$default(AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute p0, String p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(email, userId);
        return AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute.copy(..);
    }

    public static final void write$Self$app(AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, email);
        p1.U(p2, 1, userId);
        return;
    }

    public final String component1() {
        return email;
    }

    public final String component2() {
        return userId;
    }

    public final AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute copy(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute(p0, p1);
        return new AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(email, email);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(userId, userId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getEmail() {
        return email;
    }

    public final String getUserId() {
        return userId;
    }

    public int hashCode() {
        email.hashCode();
        userId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        db0.k("EmailVerificationRoute(email=", email, ", userId=", userId, ")");
        return db0.k(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer {
    public static final int $stable;
    public static final AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer();
        INSTANCE = new AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.AuthRoute.VerificationRoute.EmailVerificationRoute", new AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("email", 0);
        PluginGeneratedSerialDescriptor.j("userId", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer() {
        new Object();
        return;
    }

    public final KSerializer[] childSerializers() {
        return 2;
    }

    public final AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute deserialize(Decoder p0) {
        p0.getClass();
        p0.a(AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer.descriptor);
      L_10:
        if (if-eqz(1)) goto L_31;
        Decoder.a(..).u(AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer.descriptor);
        if (if-eq(kp0.u(..), -1)) goto L_2f;
        if (if-eqz(kp0.u(..))) goto L_28;
        if (if-ne(kp0.u(..), 1)) goto L_24;
        Decoder.a(..).r(AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer.descriptor, 1);
      L_24:
        l61.f(kp0.u(..));
        return 0;
      L_28:
        Decoder.a(..).r(AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer.descriptor, 0);
      L_2f:
      L_31:
        Decoder.a(..).b(AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer.descriptor);
        new AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute(0, kp0.r(..), kp0.r(..), 0);
        return new AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute(..);
    }

    public Object deserialize(Decoder p0) {
        AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer.deserialize(p0);
        return AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer.deserialize(..);
    }

    public final SerialDescriptor getDescriptor() {
        return AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer.descriptor;
    }

    public final void serialize(Encoder p0, AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute p1) {
        p0.getClass();
        p1.getClass();
        p0.a(AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer.descriptor);
        AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute.write$Self$app(p1, Encoder.a(..), AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer.descriptor);
        Encoder.a(..).b(AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer.descriptor);
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$Companion
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$Companion {
    private AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$Companion() {
        new Object();
        return;
    }

    public AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$Companion(DefaultConstructorMarker p0) {
        new AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$Companion();
        return;
    }

    public final KSerializer serializer() {
        return AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$Companion
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$Companion {
    static final AppRoute$Companion $$INSTANCE;

    static <clinit>() {
        new AppRoute$Companion();
        $$INSTANCE = new AppRoute$Companion(..);
        return;
    }

    private AppRoute$Companion() {
        new Object();
        return;
    }

    public final KSerializer serializer() {
        f35.a.getOrCreateKotlinClass(AppRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$EducateWhatIsFlowRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$EmailRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$EmailSignInRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$EmailSignUpRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$ExistingProviderRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$IpAllowlistBlockedRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$SignUpRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$SsoRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$ValuePropRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$ForceUpdateRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$AccessibilityLegalRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$AccessibilityPermissionRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$AccountRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$BubbleOpacityRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$BubbleSizeRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$DashboardRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$FeedbackReportRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$LanguagesRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$LinkedInConnectRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$OnboardingRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$PersonalizationStepRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$PlanRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$ReportTranscriptionRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$SettingsRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$StylePersonalizationRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SplashRoute.class);
        new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.EducateWhatIsFlowRoute", AppRoute$AuthRoute$EducateWhatIsFlowRoute.INSTANCE, 3);
        new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.EmailRoute", AppRoute$AuthRoute$EmailRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.AuthRoute.EducateWhatIsFlowRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.IpAllowlistBlockedRoute", AppRoute$AuthRoute$IpAllowlistBlockedRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.AuthRoute.EmailRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.SignUpRoute", AppRoute$AuthRoute$SignUpRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.AuthRoute.IpAllowlistBlockedRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.SsoRoute", AppRoute$AuthRoute$SsoRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.AuthRoute.SignUpRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.ValuePropRoute", AppRoute$AuthRoute$ValuePropRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.AuthRoute.SsoRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.ForceUpdateRoute", AppRoute$ForceUpdateRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.AuthRoute.ValuePropRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccessibilityLegalRoute", AppRoute$SignedInRoute$AccessibilityLegalRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.ForceUpdateRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccessibilityPermissionRoute", AppRoute$SignedInRoute$AccessibilityPermissionRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccessibilityLegalRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccountRoute", AppRoute$SignedInRoute$AccountRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccessibilityPermissionRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BillingPlanOverrideInternalRoute", AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccountRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BubbleOpacityRoute", AppRoute$SignedInRoute$BubbleOpacityRoute.INSTANCE, new wm1(..));
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BubbleSizeRoute", AppRoute$SignedInRoute$BubbleSizeRoute.INSTANCE, new wm1(..));
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.LanguagesRoute", AppRoute$SignedInRoute$LanguagesRoute.INSTANCE, new wm1(..));
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.OnboardingRoute", AppRoute$SignedInRoute$OnboardingRoute.INSTANCE, new wm1(..));
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.SettingsRoute", AppRoute$SignedInRoute$SettingsRoute.INSTANCE, new wm1(..));
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.StylePersonalizationRoute", AppRoute$SignedInRoute$StylePersonalizationRoute.INSTANCE, new wm1(..));
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.WeeklyLimitOverrideInternalRoute", AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute.INSTANCE, new wm1(..));
        new wm1("com.wispr.flowapp.navigation.AppRoute.SplashRoute", AppRoute$SplashRoute.INSTANCE, new wm1(..));
        new ke5("com.wispr.flowapp.navigation.AppRoute", g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), 31, 26);
        return new ke5(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$ForceUpdateRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$ForceUpdateRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$ForceUpdateRoute INSTANCE;

    static <clinit>() {
        new AppRoute$ForceUpdateRoute();
        INSTANCE = new AppRoute$ForceUpdateRoute(..);
        new zn(6);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$ForceUpdateRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.ForceUpdateRoute", AppRoute$ForceUpdateRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$ForceUpdateRoute._init_$_anonymous_();
        return AppRoute$ForceUpdateRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return -1659921644;
    }

    public final KSerializer serializer() {
        AppRoute$ForceUpdateRoute.get$cachedSerializer();
        return AppRoute$ForceUpdateRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "ForceUpdateRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute
// ============================================================
package com.wispr.flowapp.navigation;

public abstract class AppRoute$SignedInRoute {
    public static final AppRoute$SignedInRoute$Companion Companion;

    static <clinit>() {
        Companion = AppRoute$SignedInRoute$Companion.$$INSTANCE;
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$AccessibilityLegalRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$AccessibilityLegalRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$SignedInRoute$AccessibilityLegalRoute INSTANCE;

    static <clinit>() {
        new AppRoute$SignedInRoute$AccessibilityLegalRoute();
        INSTANCE = new AppRoute$SignedInRoute$AccessibilityLegalRoute(..);
        new zn(7);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$SignedInRoute$AccessibilityLegalRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccessibilityLegalRoute", AppRoute$SignedInRoute$AccessibilityLegalRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$SignedInRoute$AccessibilityLegalRoute._init_$_anonymous_();
        return AppRoute$SignedInRoute$AccessibilityLegalRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return -620620359;
    }

    public final KSerializer serializer() {
        AppRoute$SignedInRoute$AccessibilityLegalRoute.get$cachedSerializer();
        return AppRoute$SignedInRoute$AccessibilityLegalRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "AccessibilityLegalRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$AccessibilityPermissionRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$AccessibilityPermissionRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$SignedInRoute$AccessibilityPermissionRoute INSTANCE;

    static <clinit>() {
        new AppRoute$SignedInRoute$AccessibilityPermissionRoute();
        INSTANCE = new AppRoute$SignedInRoute$AccessibilityPermissionRoute(..);
        new zn(8);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$SignedInRoute$AccessibilityPermissionRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccessibilityPermissionRoute", AppRoute$SignedInRoute$AccessibilityPermissionRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$SignedInRoute$AccessibilityPermissionRoute._init_$_anonymous_();
        return AppRoute$SignedInRoute$AccessibilityPermissionRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return 133668017;
    }

    public final KSerializer serializer() {
        AppRoute$SignedInRoute$AccessibilityPermissionRoute.get$cachedSerializer();
        return AppRoute$SignedInRoute$AccessibilityPermissionRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "AccessibilityPermissionRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$AccountRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$AccountRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$SignedInRoute$AccountRoute INSTANCE;

    static <clinit>() {
        new AppRoute$SignedInRoute$AccountRoute();
        INSTANCE = new AppRoute$SignedInRoute$AccountRoute(..);
        new zn(9);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$SignedInRoute$AccountRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccountRoute", AppRoute$SignedInRoute$AccountRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$SignedInRoute$AccountRoute._init_$_anonymous_();
        return AppRoute$SignedInRoute$AccountRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return -836740031;
    }

    public final KSerializer serializer() {
        AppRoute$SignedInRoute$AccountRoute.get$cachedSerializer();
        return AppRoute$SignedInRoute$AccountRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "AccountRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute INSTANCE;

    static <clinit>() {
        new AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute();
        INSTANCE = new AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute(..);
        new zn(10);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BillingPlanOverrideInternalRoute", AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute._init_$_anonymous_();
        return AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return -2032956703;
    }

    public final KSerializer serializer() {
        AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute.get$cachedSerializer();
        return AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "BillingPlanOverrideInternalRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$BubbleOpacityRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$BubbleOpacityRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$SignedInRoute$BubbleOpacityRoute INSTANCE;

    static <clinit>() {
        new AppRoute$SignedInRoute$BubbleOpacityRoute();
        INSTANCE = new AppRoute$SignedInRoute$BubbleOpacityRoute(..);
        new zn(11);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$SignedInRoute$BubbleOpacityRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BubbleOpacityRoute", AppRoute$SignedInRoute$BubbleOpacityRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$SignedInRoute$BubbleOpacityRoute._init_$_anonymous_();
        return AppRoute$SignedInRoute$BubbleOpacityRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return -1869279217;
    }

    public final KSerializer serializer() {
        AppRoute$SignedInRoute$BubbleOpacityRoute.get$cachedSerializer();
        return AppRoute$SignedInRoute$BubbleOpacityRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "BubbleOpacityRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$BubbleSizeRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$BubbleSizeRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$SignedInRoute$BubbleSizeRoute INSTANCE;

    static <clinit>() {
        new AppRoute$SignedInRoute$BubbleSizeRoute();
        INSTANCE = new AppRoute$SignedInRoute$BubbleSizeRoute(..);
        new zn(12);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$SignedInRoute$BubbleSizeRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BubbleSizeRoute", AppRoute$SignedInRoute$BubbleSizeRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$SignedInRoute$BubbleSizeRoute._init_$_anonymous_();
        return AppRoute$SignedInRoute$BubbleSizeRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return -1623030441;
    }

    public final KSerializer serializer() {
        AppRoute$SignedInRoute$BubbleSizeRoute.get$cachedSerializer();
        return AppRoute$SignedInRoute$BubbleSizeRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "BubbleSizeRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$Companion
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$Companion {
    static final AppRoute$SignedInRoute$Companion $$INSTANCE;

    static <clinit>() {
        new AppRoute$SignedInRoute$Companion();
        $$INSTANCE = new AppRoute$SignedInRoute$Companion(..);
        return;
    }

    private AppRoute$SignedInRoute$Companion() {
        new Object();
        return;
    }

    public final KSerializer serializer() {
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$AccessibilityLegalRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$AccessibilityPermissionRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$AccountRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$BubbleOpacityRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$BubbleSizeRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$DashboardRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$FeedbackReportRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$LanguagesRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$LinkedInConnectRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$OnboardingRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$PersonalizationStepRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$PlanRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$ReportTranscriptionRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$SettingsRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$StylePersonalizationRoute.class);
        f35.a.getOrCreateKotlinClass(AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute.class);
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccessibilityLegalRoute", AppRoute$SignedInRoute$AccessibilityLegalRoute.INSTANCE, 3);
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccessibilityPermissionRoute", AppRoute$SignedInRoute$AccessibilityPermissionRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccessibilityLegalRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccountRoute", AppRoute$SignedInRoute$AccountRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccessibilityPermissionRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BillingPlanOverrideInternalRoute", AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccountRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BubbleOpacityRoute", AppRoute$SignedInRoute$BubbleOpacityRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BillingPlanOverrideInternalRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BubbleSizeRoute", AppRoute$SignedInRoute$BubbleSizeRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BubbleOpacityRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.LanguagesRoute", AppRoute$SignedInRoute$LanguagesRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BubbleSizeRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.OnboardingRoute", AppRoute$SignedInRoute$OnboardingRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.SignedInRoute.LanguagesRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.SettingsRoute", AppRoute$SignedInRoute$SettingsRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.SignedInRoute.OnboardingRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.StylePersonalizationRoute", AppRoute$SignedInRoute$StylePersonalizationRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.SignedInRoute.SettingsRoute");
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.WeeklyLimitOverrideInternalRoute", AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute.INSTANCE, "com.wispr.flowapp.navigation.AppRoute.SignedInRoute.StylePersonalizationRoute");
        new ke5("com.wispr.flowapp.navigation.AppRoute.SignedInRoute", g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), 17, new wm1(..));
        return new ke5(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$DashboardRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$DashboardRoute {
    public static final int $stable;
    public static final AppRoute$SignedInRoute$DashboardRoute$Companion Companion;
    private final String initialTab;

    static <clinit>() {
        new AppRoute$SignedInRoute$DashboardRoute$Companion(0);
        Companion = new AppRoute$SignedInRoute$DashboardRoute$Companion(..);
        return;
    }

    public AppRoute$SignedInRoute$DashboardRoute() {
        new AppRoute$SignedInRoute$DashboardRoute(0, 1, 0);
        return;
    }

    public AppRoute$SignedInRoute$DashboardRoute(int p0, String p1, ih5 p2) {
        new Object();
        if (if-nez(p0)) goto L_b;
        initialTab = 0;
        return;
      L_b:
        initialTab = p1;
        return;
    }

    public AppRoute$SignedInRoute$DashboardRoute(String p0) {
        new Object();
        initialTab = p0;
        return;
    }

    public AppRoute$SignedInRoute$DashboardRoute(String p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_5;
      L_5:
        new AppRoute$SignedInRoute$DashboardRoute(0);
        return;
    }

    public static AppRoute$SignedInRoute$DashboardRoute copy$default(AppRoute$SignedInRoute$DashboardRoute p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(initialTab);
        return AppRoute$SignedInRoute$DashboardRoute.copy(..);
    }

    public static final void write$Self$app(AppRoute$SignedInRoute$DashboardRoute p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(initialTab)) goto L_13;
      L_b:
        p1.A(p2, 0, bw5.a, initialTab);
      L_13:
        return;
    }

    public final String component1() {
        return initialTab;
    }

    public final AppRoute$SignedInRoute$DashboardRoute copy(String p0) {
        new AppRoute$SignedInRoute$DashboardRoute(p0);
        return new AppRoute$SignedInRoute$DashboardRoute(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(initialTab, initialTab);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getInitialTab() {
        return initialTab;
    }

    public int hashCode() {
        if (if-nez(initialTab)) goto L_6;
        return 0;
      L_6:
        0.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        db0.j("DashboardRoute(initialTab=", initialTab, ")");
        return db0.j(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$DashboardRoute$$serializer
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$DashboardRoute$$serializer {
    public static final int $stable;
    public static final AppRoute$SignedInRoute$DashboardRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new AppRoute$SignedInRoute$DashboardRoute$$serializer();
        INSTANCE = new AppRoute$SignedInRoute$DashboardRoute$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.DashboardRoute", new AppRoute$SignedInRoute$DashboardRoute$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("initialTab", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private AppRoute$SignedInRoute$DashboardRoute$$serializer() {
        new Object();
        return;
    }

    public final KSerializer[] childSerializers() {
        np3.H(bw5.a);
        return 1;
    }

    public final AppRoute$SignedInRoute$DashboardRoute deserialize(Decoder p0) {
        p0.getClass();
        p0.a(AppRoute$SignedInRoute$DashboardRoute$$serializer.descriptor);
      L_f:
        if (if-eqz(1)) goto L_2b;
        Decoder.a(..).u(AppRoute$SignedInRoute$DashboardRoute$$serializer.descriptor);
        if (if-eq(kp0.u(..), -1)) goto L_29;
        if (if-nez(kp0.u(..))) goto L_25;
        Decoder.a(..).a0(AppRoute$SignedInRoute$DashboardRoute$$serializer.descriptor, 0, bw5.a, 0);
      L_25:
        l61.f(kp0.u(..));
        return 0;
      L_29:
      L_2b:
        Decoder.a(..).b(AppRoute$SignedInRoute$DashboardRoute$$serializer.descriptor);
        new AppRoute$SignedInRoute$DashboardRoute(1, kp0.a0(..), 0);
        return new AppRoute$SignedInRoute$DashboardRoute(..);
    }

    public Object deserialize(Decoder p0) {
        AppRoute$SignedInRoute$DashboardRoute$$serializer.deserialize(p0);
        return AppRoute$SignedInRoute$DashboardRoute$$serializer.deserialize(..);
    }

    public final SerialDescriptor getDescriptor() {
        return AppRoute$SignedInRoute$DashboardRoute$$serializer.descriptor;
    }

    public final void serialize(Encoder p0, AppRoute$SignedInRoute$DashboardRoute p1) {
        p0.getClass();
        p1.getClass();
        p0.a(AppRoute$SignedInRoute$DashboardRoute$$serializer.descriptor);
        AppRoute$SignedInRoute$DashboardRoute.write$Self$app(p1, Encoder.a(..), AppRoute$SignedInRoute$DashboardRoute$$serializer.descriptor);
        Encoder.a(..).b(AppRoute$SignedInRoute$DashboardRoute$$serializer.descriptor);
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        AppRoute$SignedInRoute$DashboardRoute$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$DashboardRoute$Companion
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$DashboardRoute$Companion {
    private AppRoute$SignedInRoute$DashboardRoute$Companion() {
        new Object();
        return;
    }

    public AppRoute$SignedInRoute$DashboardRoute$Companion(DefaultConstructorMarker p0) {
        new AppRoute$SignedInRoute$DashboardRoute$Companion();
        return;
    }

    public final KSerializer serializer() {
        return AppRoute$SignedInRoute$DashboardRoute$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$FeedbackReportRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$FeedbackReportRoute {
    public static final int $stable;
    public static final AppRoute$SignedInRoute$FeedbackReportRoute$Companion Companion;
    private final int initialTab;

    static <clinit>() {
        new AppRoute$SignedInRoute$FeedbackReportRoute$Companion(0);
        Companion = new AppRoute$SignedInRoute$FeedbackReportRoute$Companion(..);
        return;
    }

    public AppRoute$SignedInRoute$FeedbackReportRoute() {
        new AppRoute$SignedInRoute$FeedbackReportRoute(0, 1, 0);
        return;
    }

    public AppRoute$SignedInRoute$FeedbackReportRoute(int p0) {
        new Object();
        initialTab = p0;
        return;
    }

    public AppRoute$SignedInRoute$FeedbackReportRoute(int p0, int p1, ih5 p2) {
        new Object();
        if (if-nez(p0)) goto L_10;
        FeedbackReportTab.ShareFeedback.ordinal();
        initialTab = Enum.ordinal(..);
        return;
      L_10:
        initialTab = p1;
        return;
    }

    public AppRoute$SignedInRoute$FeedbackReportRoute(int p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_a;
        FeedbackReportTab.ShareFeedback.ordinal();
      L_a:
        new AppRoute$SignedInRoute$FeedbackReportRoute(Enum.ordinal(..));
        return;
    }

    public static AppRoute$SignedInRoute$FeedbackReportRoute copy$default(AppRoute$SignedInRoute$FeedbackReportRoute p0, int p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(initialTab);
        return AppRoute$SignedInRoute$FeedbackReportRoute.copy(..);
    }

    public static final void write$Self$app(AppRoute$SignedInRoute$FeedbackReportRoute p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        FeedbackReportTab.ShareFeedback.ordinal();
        if (if-eq(initialTab, Enum.ordinal(..))) goto L_17;
      L_11:
        p1.N(0, initialTab, p2);
      L_17:
        return;
    }

    public final int component1() {
        return initialTab;
    }

    public final AppRoute$SignedInRoute$FeedbackReportRoute copy(int p0) {
        new AppRoute$SignedInRoute$FeedbackReportRoute(p0);
        return new AppRoute$SignedInRoute$FeedbackReportRoute(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(initialTab, initialTab)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public final int getInitialTab() {
        return initialTab;
    }

    public int hashCode() {
        Integer.hashCode(initialTab);
        return Integer.hashCode(..);
    }

    public String toString() {
        sx2.i(initialTab, "FeedbackReportRoute(initialTab=", ")");
        return sx2.i(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$FeedbackReportRoute$$serializer
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$FeedbackReportRoute$$serializer {
    public static final int $stable;
    public static final AppRoute$SignedInRoute$FeedbackReportRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new AppRoute$SignedInRoute$FeedbackReportRoute$$serializer();
        INSTANCE = new AppRoute$SignedInRoute$FeedbackReportRoute$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.FeedbackReportRoute", new AppRoute$SignedInRoute$FeedbackReportRoute$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("initialTab", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private AppRoute$SignedInRoute$FeedbackReportRoute$$serializer() {
        new Object();
        return;
    }

    public final KSerializer[] childSerializers() {
        return 1;
    }

    public final AppRoute$SignedInRoute$FeedbackReportRoute deserialize(Decoder p0) {
        p0.getClass();
        p0.a(AppRoute$SignedInRoute$FeedbackReportRoute$$serializer.descriptor);
      L_e:
        if (if-eqz(1)) goto L_26;
        Decoder.a(..).u(AppRoute$SignedInRoute$FeedbackReportRoute$$serializer.descriptor);
        if (if-eq(kp0.u(..), -1)) goto L_24;
        if (if-nez(kp0.u(..))) goto L_20;
        Decoder.a(..).n(AppRoute$SignedInRoute$FeedbackReportRoute$$serializer.descriptor, 0);
      L_20:
        l61.f(kp0.u(..));
        return 0;
      L_24:
      L_26:
        Decoder.a(..).b(AppRoute$SignedInRoute$FeedbackReportRoute$$serializer.descriptor);
        new AppRoute$SignedInRoute$FeedbackReportRoute(1, kp0.n(..), 0);
        return new AppRoute$SignedInRoute$FeedbackReportRoute(..);
    }

    public Object deserialize(Decoder p0) {
        AppRoute$SignedInRoute$FeedbackReportRoute$$serializer.deserialize(p0);
        return AppRoute$SignedInRoute$FeedbackReportRoute$$serializer.deserialize(..);
    }

    public final SerialDescriptor getDescriptor() {
        return AppRoute$SignedInRoute$FeedbackReportRoute$$serializer.descriptor;
    }

    public final void serialize(Encoder p0, AppRoute$SignedInRoute$FeedbackReportRoute p1) {
        p0.getClass();
        p1.getClass();
        p0.a(AppRoute$SignedInRoute$FeedbackReportRoute$$serializer.descriptor);
        AppRoute$SignedInRoute$FeedbackReportRoute.write$Self$app(p1, Encoder.a(..), AppRoute$SignedInRoute$FeedbackReportRoute$$serializer.descriptor);
        Encoder.a(..).b(AppRoute$SignedInRoute$FeedbackReportRoute$$serializer.descriptor);
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        AppRoute$SignedInRoute$FeedbackReportRoute$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$FeedbackReportRoute$Companion
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$FeedbackReportRoute$Companion {
    private AppRoute$SignedInRoute$FeedbackReportRoute$Companion() {
        new Object();
        return;
    }

    public AppRoute$SignedInRoute$FeedbackReportRoute$Companion(DefaultConstructorMarker p0) {
        new AppRoute$SignedInRoute$FeedbackReportRoute$Companion();
        return;
    }

    public final KSerializer serializer() {
        return AppRoute$SignedInRoute$FeedbackReportRoute$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$LanguagesRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$LanguagesRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$SignedInRoute$LanguagesRoute INSTANCE;

    static <clinit>() {
        new AppRoute$SignedInRoute$LanguagesRoute();
        INSTANCE = new AppRoute$SignedInRoute$LanguagesRoute(..);
        new zn(13);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$SignedInRoute$LanguagesRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.LanguagesRoute", AppRoute$SignedInRoute$LanguagesRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$SignedInRoute$LanguagesRoute._init_$_anonymous_();
        return AppRoute$SignedInRoute$LanguagesRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return 1888099795;
    }

    public final KSerializer serializer() {
        AppRoute$SignedInRoute$LanguagesRoute.get$cachedSerializer();
        return AppRoute$SignedInRoute$LanguagesRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "LanguagesRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$LinkedInConnectRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$LinkedInConnectRoute {
    public static final int $stable;
    public static final AppRoute$SignedInRoute$LinkedInConnectRoute$Companion Companion;
    private final String source;

    static <clinit>() {
        new AppRoute$SignedInRoute$LinkedInConnectRoute$Companion(0);
        Companion = new AppRoute$SignedInRoute$LinkedInConnectRoute$Companion(..);
        return;
    }

    public AppRoute$SignedInRoute$LinkedInConnectRoute() {
        new AppRoute$SignedInRoute$LinkedInConnectRoute(0, 1, 0);
        return;
    }

    public AppRoute$SignedInRoute$LinkedInConnectRoute(int p0, String p1, ih5 p2) {
        new Object();
        if (if-nez(p0)) goto L_10;
        LinkedInConnectSource.SETTINGS.getAnalyticsValue();
        source = LinkedInConnectSource.getAnalyticsValue(..);
        return;
      L_10:
        source = p1;
        return;
    }

    public AppRoute$SignedInRoute$LinkedInConnectRoute(String p0) {
        p0.getClass();
        new Object();
        source = p0;
        return;
    }

    public AppRoute$SignedInRoute$LinkedInConnectRoute(String p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_a;
        LinkedInConnectSource.SETTINGS.getAnalyticsValue();
      L_a:
        new AppRoute$SignedInRoute$LinkedInConnectRoute(LinkedInConnectSource.getAnalyticsValue(..));
        return;
    }

    public static AppRoute$SignedInRoute$LinkedInConnectRoute copy$default(AppRoute$SignedInRoute$LinkedInConnectRoute p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(source);
        return AppRoute$SignedInRoute$LinkedInConnectRoute.copy(..);
    }

    public static final void write$Self$app(AppRoute$SignedInRoute$LinkedInConnectRoute p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        LinkedInConnectSource.SETTINGS.getAnalyticsValue();
        Intrinsics.c(source, LinkedInConnectSource.getAnalyticsValue(..));
        if (if-nez(Intrinsics.c(..))) goto L_1b;
      L_15:
        p1.U(p2, 0, source);
      L_1b:
        return;
    }

    public final String component1() {
        return source;
    }

    public final AppRoute$SignedInRoute$LinkedInConnectRoute copy(String p0) {
        p0.getClass();
        new AppRoute$SignedInRoute$LinkedInConnectRoute(p0);
        return new AppRoute$SignedInRoute$LinkedInConnectRoute(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(source, source);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getSource() {
        return source;
    }

    public int hashCode() {
        source.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        db0.j("LinkedInConnectRoute(source=", source, ")");
        return db0.j(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer {
    public static final int $stable;
    public static final AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer();
        INSTANCE = new AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.LinkedInConnectRoute", new AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("source", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer() {
        new Object();
        return;
    }

    public final KSerializer[] childSerializers() {
        return 1;
    }

    public final AppRoute$SignedInRoute$LinkedInConnectRoute deserialize(Decoder p0) {
        p0.getClass();
        p0.a(AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer.descriptor);
      L_f:
        if (if-eqz(1)) goto L_26;
        Decoder.a(..).u(AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer.descriptor);
        if (if-eq(kp0.u(..), -1)) goto L_24;
        if (if-nez(kp0.u(..))) goto L_20;
        Decoder.a(..).r(AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer.descriptor, 0);
      L_20:
        l61.f(kp0.u(..));
        return 0;
      L_24:
      L_26:
        Decoder.a(..).b(AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer.descriptor);
        new AppRoute$SignedInRoute$LinkedInConnectRoute(1, kp0.r(..), 0);
        return new AppRoute$SignedInRoute$LinkedInConnectRoute(..);
    }

    public Object deserialize(Decoder p0) {
        AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer.deserialize(p0);
        return AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer.deserialize(..);
    }

    public final SerialDescriptor getDescriptor() {
        return AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer.descriptor;
    }

    public final void serialize(Encoder p0, AppRoute$SignedInRoute$LinkedInConnectRoute p1) {
        p0.getClass();
        p1.getClass();
        p0.a(AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer.descriptor);
        AppRoute$SignedInRoute$LinkedInConnectRoute.write$Self$app(p1, Encoder.a(..), AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer.descriptor);
        Encoder.a(..).b(AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer.descriptor);
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$LinkedInConnectRoute$Companion
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$LinkedInConnectRoute$Companion {
    private AppRoute$SignedInRoute$LinkedInConnectRoute$Companion() {
        new Object();
        return;
    }

    public AppRoute$SignedInRoute$LinkedInConnectRoute$Companion(DefaultConstructorMarker p0) {
        new AppRoute$SignedInRoute$LinkedInConnectRoute$Companion();
        return;
    }

    public final KSerializer serializer() {
        return AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$OnboardingRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$OnboardingRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$SignedInRoute$OnboardingRoute INSTANCE;

    static <clinit>() {
        new AppRoute$SignedInRoute$OnboardingRoute();
        INSTANCE = new AppRoute$SignedInRoute$OnboardingRoute(..);
        new zn(14);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$SignedInRoute$OnboardingRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.OnboardingRoute", AppRoute$SignedInRoute$OnboardingRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$SignedInRoute$OnboardingRoute._init_$_anonymous_();
        return AppRoute$SignedInRoute$OnboardingRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return -915593559;
    }

    public final KSerializer serializer() {
        AppRoute$SignedInRoute$OnboardingRoute.get$cachedSerializer();
        return AppRoute$SignedInRoute$OnboardingRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "OnboardingRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$PersonalizationStepRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$PersonalizationStepRoute {
    public static final int $stable;
    public static final AppRoute$SignedInRoute$PersonalizationStepRoute$Companion Companion;
    private final int stepIndex;

    static <clinit>() {
        new AppRoute$SignedInRoute$PersonalizationStepRoute$Companion(0);
        Companion = new AppRoute$SignedInRoute$PersonalizationStepRoute$Companion(..);
        return;
    }

    public AppRoute$SignedInRoute$PersonalizationStepRoute(int p0) {
        new Object();
        stepIndex = p0;
        return;
    }

    public AppRoute$SignedInRoute$PersonalizationStepRoute(int p0, int p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        stepIndex = p1;
        return;
      L_b:
        AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.getDescriptor();
        de4.H(p0, 1, AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.getDescriptor(..));
        throw 0;
    }

    public static AppRoute$SignedInRoute$PersonalizationStepRoute copy$default(AppRoute$SignedInRoute$PersonalizationStepRoute p0, int p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(stepIndex);
        return AppRoute$SignedInRoute$PersonalizationStepRoute.copy(..);
    }

    public static final void write$Self$app(AppRoute$SignedInRoute$PersonalizationStepRoute p0, lp0 p1, SerialDescriptor p2) {
        p1.N(0, stepIndex, p2);
        return;
    }

    public final int component1() {
        return stepIndex;
    }

    public final AppRoute$SignedInRoute$PersonalizationStepRoute copy(int p0) {
        new AppRoute$SignedInRoute$PersonalizationStepRoute(p0);
        return new AppRoute$SignedInRoute$PersonalizationStepRoute(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(stepIndex, stepIndex)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public final int getStepIndex() {
        return stepIndex;
    }

    public int hashCode() {
        Integer.hashCode(stepIndex);
        return Integer.hashCode(..);
    }

    public String toString() {
        sx2.i(stepIndex, "PersonalizationStepRoute(stepIndex=", ")");
        return sx2.i(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer {
    public static final int $stable;
    public static final AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer();
        INSTANCE = new AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.PersonalizationStepRoute", new AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("stepIndex", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer() {
        new Object();
        return;
    }

    public final KSerializer[] childSerializers() {
        return 1;
    }

    public final AppRoute$SignedInRoute$PersonalizationStepRoute deserialize(Decoder p0) {
        p0.getClass();
        p0.a(AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.descriptor);
      L_e:
        if (if-eqz(1)) goto L_26;
        Decoder.a(..).u(AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.descriptor);
        if (if-eq(kp0.u(..), -1)) goto L_24;
        if (if-nez(kp0.u(..))) goto L_20;
        Decoder.a(..).n(AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.descriptor, 0);
      L_20:
        l61.f(kp0.u(..));
        return 0;
      L_24:
      L_26:
        Decoder.a(..).b(AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.descriptor);
        new AppRoute$SignedInRoute$PersonalizationStepRoute(1, kp0.n(..), 0);
        return new AppRoute$SignedInRoute$PersonalizationStepRoute(..);
    }

    public Object deserialize(Decoder p0) {
        AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.deserialize(p0);
        return AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.deserialize(..);
    }

    public final SerialDescriptor getDescriptor() {
        return AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.descriptor;
    }

    public final void serialize(Encoder p0, AppRoute$SignedInRoute$PersonalizationStepRoute p1) {
        p0.getClass();
        p1.getClass();
        p0.a(AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.descriptor);
        AppRoute$SignedInRoute$PersonalizationStepRoute.write$Self$app(p1, Encoder.a(..), AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.descriptor);
        Encoder.a(..).b(AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.descriptor);
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$PersonalizationStepRoute$Companion
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$PersonalizationStepRoute$Companion {
    private AppRoute$SignedInRoute$PersonalizationStepRoute$Companion() {
        new Object();
        return;
    }

    public AppRoute$SignedInRoute$PersonalizationStepRoute$Companion(DefaultConstructorMarker p0) {
        new AppRoute$SignedInRoute$PersonalizationStepRoute$Companion();
        return;
    }

    public final KSerializer serializer() {
        return AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$PlanRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$PlanRoute {
    public static final int $stable;
    public static final AppRoute$SignedInRoute$PlanRoute$Companion Companion;
    private final boolean autoOpenPaywall;
    private final long requestId;
    private final String source;

    static <clinit>() {
        new AppRoute$SignedInRoute$PlanRoute$Companion(0);
        Companion = new AppRoute$SignedInRoute$PlanRoute$Companion(..);
        return;
    }

    public AppRoute$SignedInRoute$PlanRoute(int p0, String p1, boolean p2, long p3, ih5 p4) {
        if (if-ne(1, p4)) goto L_20;
        new Object();
        source = p1;
        if (if-nez(p1)) goto L_12;
        autoOpenPaywall = 0;
      L_12:
        autoOpenPaywall = p2;
      L_14:
        if (if-nez(p0)) goto L_1d;
        requestId = 0L;
        return;
      L_1d:
        requestId = p3;
        return;
      L_20:
        AppRoute$SignedInRoute$PlanRoute$$serializer.getDescriptor();
        de4.H(0L, 1, AppRoute$SignedInRoute$PlanRoute$$serializer.getDescriptor(..));
        throw 0;
    }

    public AppRoute$SignedInRoute$PlanRoute(String p0, boolean p1, long p2) {
        p0.getClass();
        new Object();
        source = p0;
        autoOpenPaywall = p1;
        requestId = p2;
        return;
    }

    public AppRoute$SignedInRoute$PlanRoute(String p0, boolean p1, long p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        if (if-eqz(p3)) goto L_b;
      L_b:
        new AppRoute$SignedInRoute$PlanRoute(p0, 0, 0L, v4);
        return;
    }

    public static AppRoute$SignedInRoute$PlanRoute copy$default(AppRoute$SignedInRoute$PlanRoute p0, String p1, boolean p2, long p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(source, autoOpenPaywall, requestId, v4);
        return AppRoute$SignedInRoute$PlanRoute.copy(..);
    }

    public static final void write$Self$app(AppRoute$SignedInRoute$PlanRoute p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, source);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_d;
      L_d:
        if (if-eqz(autoOpenPaywall)) goto L_17;
      L_11:
        p1.T(p2, 1, autoOpenPaywall);
      L_17:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1e;
      L_1e:
        if (if-eqz(requestId)) goto L_2c;
      L_26:
        p1.f0(p2, 2, requestId, 1);
      L_2c:
        return;
    }

    public final String component1() {
        return source;
    }

    public final boolean component2() {
        return autoOpenPaywall;
    }

    public final long component3() {
        return requestId;
    }

    public final AppRoute$SignedInRoute$PlanRoute copy(String p0, boolean p1, long p2) {
        p0.getClass();
        new AppRoute$SignedInRoute$PlanRoute(p0, p1, p2, v4);
        return new AppRoute$SignedInRoute$PlanRoute(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(source, source);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(autoOpenPaywall, autoOpenPaywall)) goto L_1e;
        return 0;
      L_1e:
        if (if-eqz(requestId)) goto L_27;
        return 0;
      L_27:
        return 1;
    }

    public final boolean getAutoOpenPaywall() {
        return autoOpenPaywall;
    }

    public final long getRequestId() {
        return requestId;
    }

    public final String getSource() {
        return source;
    }

    public int hashCode() {
        source.hashCode();
        xp5.e(String.hashCode(..), 31, autoOpenPaywall);
        Long.hashCode(requestId, autoOpenPaywall);
        return Long.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PlanRoute(source=");
        new StringBuilder(..).append(source);
        new StringBuilder(..).append(", autoOpenPaywall=");
        new StringBuilder(..).append(autoOpenPaywall);
        new StringBuilder(..).append(", requestId=");
        sx2.l(requestId, v3, ")", new StringBuilder(..));
        return sx2.l(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$PlanRoute$$serializer
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$PlanRoute$$serializer {
    public static final int $stable;
    public static final AppRoute$SignedInRoute$PlanRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new AppRoute$SignedInRoute$PlanRoute$$serializer();
        INSTANCE = new AppRoute$SignedInRoute$PlanRoute$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.PlanRoute", new AppRoute$SignedInRoute$PlanRoute$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("source", 0);
        PluginGeneratedSerialDescriptor.j("autoOpenPaywall", 1);
        PluginGeneratedSerialDescriptor.j("requestId", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private AppRoute$SignedInRoute$PlanRoute$$serializer() {
        new Object();
        return;
    }

    public final KSerializer[] childSerializers() {
        return 3;
    }

    public final AppRoute$SignedInRoute$PlanRoute deserialize(Decoder p0) {
        p0.getClass();
        p0.a(AppRoute$SignedInRoute$PlanRoute$$serializer.descriptor);
      L_13:
        if (if-eqz(1)) goto L_3e;
        Decoder.a(..).u(AppRoute$SignedInRoute$PlanRoute$$serializer.descriptor);
        if (if-eq(kp0.u(..), -1)) goto L_3c;
        if (if-eqz(kp0.u(..))) goto L_35;
        if (if-eq(kp0.u(..), 1)) goto L_2e;
        if (if-ne(kp0.u(..), 2)) goto L_2a;
        Decoder.a(..).i(AppRoute$SignedInRoute$PlanRoute$$serializer.descriptor, 2);
      L_2a:
        l61.f(kp0.u(..));
        return 0;
      L_2e:
        Decoder.a(..).W(AppRoute$SignedInRoute$PlanRoute$$serializer.descriptor, 1);
      L_35:
        Decoder.a(..).r(AppRoute$SignedInRoute$PlanRoute$$serializer.descriptor, 0);
      L_3c:
      L_3e:
        Decoder.a(..).b(AppRoute$SignedInRoute$PlanRoute$$serializer.descriptor);
        new AppRoute$SignedInRoute$PlanRoute(0, kp0.r(..), kp0.W(..), kp0.i(..), v10, 0);
        return new AppRoute$SignedInRoute$PlanRoute(..);
    }

    public Object deserialize(Decoder p0) {
        AppRoute$SignedInRoute$PlanRoute$$serializer.deserialize(p0);
        return AppRoute$SignedInRoute$PlanRoute$$serializer.deserialize(..);
    }

    public final SerialDescriptor getDescriptor() {
        return AppRoute$SignedInRoute$PlanRoute$$serializer.descriptor;
    }

    public final void serialize(Encoder p0, AppRoute$SignedInRoute$PlanRoute p1) {
        p0.getClass();
        p1.getClass();
        p0.a(AppRoute$SignedInRoute$PlanRoute$$serializer.descriptor);
        AppRoute$SignedInRoute$PlanRoute.write$Self$app(p1, Encoder.a(..), AppRoute$SignedInRoute$PlanRoute$$serializer.descriptor);
        Encoder.a(..).b(AppRoute$SignedInRoute$PlanRoute$$serializer.descriptor);
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        AppRoute$SignedInRoute$PlanRoute$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$PlanRoute$Companion
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$PlanRoute$Companion {
    private AppRoute$SignedInRoute$PlanRoute$Companion() {
        new Object();
        return;
    }

    public AppRoute$SignedInRoute$PlanRoute$Companion(DefaultConstructorMarker p0) {
        new AppRoute$SignedInRoute$PlanRoute$Companion();
        return;
    }

    public final KSerializer serializer() {
        return AppRoute$SignedInRoute$PlanRoute$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$ReportTranscriptionRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$ReportTranscriptionRoute {
    public static final int $stable;
    public static final AppRoute$SignedInRoute$ReportTranscriptionRoute$Companion Companion;
    private final String transcriptId;

    static <clinit>() {
        new AppRoute$SignedInRoute$ReportTranscriptionRoute$Companion(0);
        Companion = new AppRoute$SignedInRoute$ReportTranscriptionRoute$Companion(..);
        return;
    }

    public AppRoute$SignedInRoute$ReportTranscriptionRoute(int p0, String p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        transcriptId = p1;
        return;
      L_b:
        AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.getDescriptor();
        de4.H(p0, 1, AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.getDescriptor(..));
        throw 0;
    }

    public AppRoute$SignedInRoute$ReportTranscriptionRoute(String p0) {
        p0.getClass();
        new Object();
        transcriptId = p0;
        return;
    }

    public static AppRoute$SignedInRoute$ReportTranscriptionRoute copy$default(AppRoute$SignedInRoute$ReportTranscriptionRoute p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(transcriptId);
        return AppRoute$SignedInRoute$ReportTranscriptionRoute.copy(..);
    }

    public static final void write$Self$app(AppRoute$SignedInRoute$ReportTranscriptionRoute p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, transcriptId);
        return;
    }

    public final String component1() {
        return transcriptId;
    }

    public final AppRoute$SignedInRoute$ReportTranscriptionRoute copy(String p0) {
        p0.getClass();
        new AppRoute$SignedInRoute$ReportTranscriptionRoute(p0);
        return new AppRoute$SignedInRoute$ReportTranscriptionRoute(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(transcriptId, transcriptId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getTranscriptId() {
        return transcriptId;
    }

    public int hashCode() {
        transcriptId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        db0.j("ReportTranscriptionRoute(transcriptId=", transcriptId, ")");
        return db0.j(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer {
    public static final int $stable;
    public static final AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer();
        INSTANCE = new AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.ReportTranscriptionRoute", new AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("transcriptId", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer() {
        new Object();
        return;
    }

    public final KSerializer[] childSerializers() {
        return 1;
    }

    public final AppRoute$SignedInRoute$ReportTranscriptionRoute deserialize(Decoder p0) {
        p0.getClass();
        p0.a(AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.descriptor);
      L_f:
        if (if-eqz(1)) goto L_26;
        Decoder.a(..).u(AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.descriptor);
        if (if-eq(kp0.u(..), -1)) goto L_24;
        if (if-nez(kp0.u(..))) goto L_20;
        Decoder.a(..).r(AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.descriptor, 0);
      L_20:
        l61.f(kp0.u(..));
        return 0;
      L_24:
      L_26:
        Decoder.a(..).b(AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.descriptor);
        new AppRoute$SignedInRoute$ReportTranscriptionRoute(1, kp0.r(..), 0);
        return new AppRoute$SignedInRoute$ReportTranscriptionRoute(..);
    }

    public Object deserialize(Decoder p0) {
        AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.deserialize(p0);
        return AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.deserialize(..);
    }

    public final SerialDescriptor getDescriptor() {
        return AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.descriptor;
    }

    public final void serialize(Encoder p0, AppRoute$SignedInRoute$ReportTranscriptionRoute p1) {
        p0.getClass();
        p1.getClass();
        p0.a(AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.descriptor);
        AppRoute$SignedInRoute$ReportTranscriptionRoute.write$Self$app(p1, Encoder.a(..), AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.descriptor);
        Encoder.a(..).b(AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.descriptor);
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$ReportTranscriptionRoute$Companion
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$ReportTranscriptionRoute$Companion {
    private AppRoute$SignedInRoute$ReportTranscriptionRoute$Companion() {
        new Object();
        return;
    }

    public AppRoute$SignedInRoute$ReportTranscriptionRoute$Companion(DefaultConstructorMarker p0) {
        new AppRoute$SignedInRoute$ReportTranscriptionRoute$Companion();
        return;
    }

    public final KSerializer serializer() {
        return AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$SettingsRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$SettingsRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$SignedInRoute$SettingsRoute INSTANCE;

    static <clinit>() {
        new AppRoute$SignedInRoute$SettingsRoute();
        INSTANCE = new AppRoute$SignedInRoute$SettingsRoute(..);
        new zn(15);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$SignedInRoute$SettingsRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.SettingsRoute", AppRoute$SignedInRoute$SettingsRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$SignedInRoute$SettingsRoute._init_$_anonymous_();
        return AppRoute$SignedInRoute$SettingsRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return 116545633;
    }

    public final KSerializer serializer() {
        AppRoute$SignedInRoute$SettingsRoute.get$cachedSerializer();
        return AppRoute$SignedInRoute$SettingsRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "SettingsRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$StylePersonalizationRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$StylePersonalizationRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$SignedInRoute$StylePersonalizationRoute INSTANCE;

    static <clinit>() {
        new AppRoute$SignedInRoute$StylePersonalizationRoute();
        INSTANCE = new AppRoute$SignedInRoute$StylePersonalizationRoute(..);
        new zn(16);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$SignedInRoute$StylePersonalizationRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.StylePersonalizationRoute", AppRoute$SignedInRoute$StylePersonalizationRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$SignedInRoute$StylePersonalizationRoute._init_$_anonymous_();
        return AppRoute$SignedInRoute$StylePersonalizationRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return -1144732207;
    }

    public final KSerializer serializer() {
        AppRoute$SignedInRoute$StylePersonalizationRoute.get$cachedSerializer();
        return AppRoute$SignedInRoute$StylePersonalizationRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "StylePersonalizationRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute INSTANCE;

    static <clinit>() {
        new AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute();
        INSTANCE = new AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute(..);
        new zn(17);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.WeeklyLimitOverrideInternalRoute", AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute._init_$_anonymous_();
        return AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return -1517790933;
    }

    public final KSerializer serializer() {
        AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute.get$cachedSerializer();
        return AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "WeeklyLimitOverrideInternalRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.AppRoute$SplashRoute
// ============================================================
package com.wispr.flowapp.navigation;

public final class AppRoute$SplashRoute {
    private static final y63 $cachedSerializer$delegate;
    public static final int $stable;
    public static final AppRoute$SplashRoute INSTANCE;

    static <clinit>() {
        new AppRoute$SplashRoute();
        INSTANCE = new AppRoute$SplashRoute(..);
        new zn(18);
        a.a(LazyThreadSafetyMode.e, new zn(..));
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private AppRoute$SplashRoute() {
        new Object();
        return;
    }

    private static final KSerializer _init_$_anonymous_() {
        new wm1("com.wispr.flowapp.navigation.AppRoute.SplashRoute", AppRoute$SplashRoute.INSTANCE, 0);
        return new wm1(..);
    }

    public static KSerializer a() {
        AppRoute$SplashRoute._init_$_anonymous_();
        return AppRoute$SplashRoute._init_$_anonymous_(..);
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public int hashCode() {
        return -1415287613;
    }

    public final KSerializer serializer() {
        AppRoute$SplashRoute.get$cachedSerializer();
        return AppRoute$SplashRoute.get$cachedSerializer(..);
    }

    public String toString() {
        return "SplashRoute";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.ComposableSingletons$AppNavScreenKt
// ============================================================
package com.wispr.flowapp.navigation;

public final class ComposableSingletons$AppNavScreenKt {
    public static final ComposableSingletons$AppNavScreenKt INSTANCE;
    private static u52 lambda$-1341605319;
    private static u52 lambda$-1739349273;
    private static u52 lambda$1580318319;

    static <clinit>() {
        new ComposableSingletons$AppNavScreenKt();
        INSTANCE = new ComposableSingletons$AppNavScreenKt(..);
        new q5(4);
        new a(0, 1580318319, new q5(..));
        lambda$1580318319 = new a(..);
        new q5(5);
        new a(0, -1739349273, new q5(..));
        lambda$-1739349273 = new a(..);
        new q5(6);
        new a(0, -1341605319, new q5(..));
        lambda$-1341605319 = new a(..);
        return;
    }

    public ComposableSingletons$AppNavScreenKt() {
        new Object();
        return;
    }

    public static Unit a(AppRoute$AuthRoute$IpAllowlistBlockedRoute p0, yo0 p1, int p2) {
        ComposableSingletons$AppNavScreenKt.lambda__1739349273$lambda$0(p0, p1, p2);
        return ComposableSingletons$AppNavScreenKt.lambda__1739349273$lambda$0(..);
    }

    public static Unit b(AppRoute$ForceUpdateRoute p0, yo0 p1, int p2) {
        ComposableSingletons$AppNavScreenKt.lambda__1341605319$lambda$0(p0, p1, p2);
        return ComposableSingletons$AppNavScreenKt.lambda__1341605319$lambda$0(..);
    }

    public static Unit c(AppRoute$SplashRoute p0, yo0 p1, int p2) {
        ComposableSingletons$AppNavScreenKt.lambda_1580318319$lambda$0(p0, p1, p2);
        return ComposableSingletons$AppNavScreenKt.lambda_1580318319$lambda$0(..);
    }

    private static final Unit lambda_1580318319$lambda$0(AppRoute$SplashRoute p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-eq(p0, 16)) goto L_d;
      L_d:
      L_e:
        p1.V(p2, 0);
        if (if-eqz(gp0.V(..))) goto L_1b;
        SplashScreenKt.SplashScreen(p1, 0);
      L_1b:
        p1.Y();
      L_1e:
        return Unit.a;
    }

    private static final Unit lambda__1341605319$lambda$0(AppRoute$ForceUpdateRoute p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-eq(p0, 16)) goto L_d;
      L_d:
      L_e:
        p1.V(p2, 0);
        if (if-eqz(gp0.V(..))) goto L_20;
        StringExtensionsKt.appVersionString();
        UpgradeScreenKt.UpgradeScreen(0, StringExtensionsKt.appVersionString(..), p1, 0, 1);
      L_20:
        p1.Y();
      L_23:
        return Unit.a;
    }

    private static final Unit lambda__1739349273$lambda$0(AppRoute$AuthRoute$IpAllowlistBlockedRoute p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-eq(p0, 16)) goto L_d;
      L_d:
      L_e:
        p1.V(p2, 0);
        if (if-eqz(gp0.V(..))) goto L_1d;
        IpAllowlistBlockedScreenKt.IpAllowlistBlockedScreen(0, 0, p1, 0, 3);
      L_1d:
        p1.Y();
      L_20:
        return Unit.a;
    }

    public final u52 getLambda$-1341605319$app() {
        return ComposableSingletons$AppNavScreenKt.lambda$-1341605319;
    }

    public final u52 getLambda$-1739349273$app() {
        return ComposableSingletons$AppNavScreenKt.lambda$-1739349273;
    }

    public final u52 getLambda$1580318319$app() {
        return ComposableSingletons$AppNavScreenKt.lambda$1580318319;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.navigation.PlanPageRequest$Creator
// ============================================================
package com.wispr.flowapp.navigation;

public final class PlanPageRequest$Creator {
    public PlanPageRequest$Creator() {
        new Object();
        return;
    }

    public final PlanPageRequest createFromParcel(Parcel p0) {
        p0.getClass();
        p0.readString();
        p0.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_11;
      L_11:
      L_12:
        new PlanPageRequest(Parcel.readString(..), 0);
        return new PlanPageRequest(..);
    }

    public Object createFromParcel(Parcel p0) {
        PlanPageRequest$Creator.createFromParcel(p0);
        return PlanPageRequest$Creator.createFromParcel(..);
    }

    public final PlanPageRequest[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        PlanPageRequest$Creator.newArray(p0);
        return PlanPageRequest$Creator.newArray(..);
    }

}

