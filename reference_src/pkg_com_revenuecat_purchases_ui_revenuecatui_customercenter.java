// Package bundle: com.revenuecat.purchases.ui.revenuecatui.customercenter (74 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.CustomerCenterActivity
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

public final class CustomerCenterActivity extends en0 {
    public static final int $stable = 0;
    public static final CustomerCenterActivity$Companion Companion = null;
    private static final String EXTRA_WAS_LAUNCHED_THROUGH_SDK = "was_launched_through_sdk";

    static <clinit>() {
        new CustomerCenterActivity$Companion(0);
        Companion = new CustomerCenterActivity$Companion(..);
        return;
    }

    public CustomerCenterActivity() {
        new en0();
        return;
    }

    public void onCreate(Bundle p0) {
        en0.onCreate(p0);
        SdkConfigurationStateKt.restoreSdkConfigurationIfNeeded(this, p0);
        Activity.getIntent();
        Activity.getIntent(..).getBooleanExtra("was_launched_through_sdk", 0);
        if (if-nez(Intent.getBooleanExtra(..))) goto L_26;
        Purchases.Companion.isConfigured();
        if (if-nez(Purchases$Companion.isConfigured(..))) goto L_26;
        Logger.INSTANCE.e("CustomerCenterActivity was launched incorrectly. Please use ShowCustomerCenter activity result contract, CustomerCenter composable, or CustomerCenterView to display the Customer Center.");
        Activity.finish();
        return;
      L_26:
        new CustomerCenterActivity$onCreate$1(this);
        new a(1, 2072096008, new CustomerCenterActivity$onCreate$1(..));
        fn0.a(this, new a(..));
        return;
    }

    public void onSaveInstanceState(Bundle p0) {
        p0.getClass();
        SdkConfigurationStateKt.saveSdkConfiguration(p0);
        en0.onSaveInstanceState(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.CustomerCenterConstants
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

public final class CustomerCenterConstants {
    public static final int $stable;
    public static final CustomerCenterConstants INSTANCE;

    static <clinit>() {
        new CustomerCenterConstants();
        INSTANCE = new CustomerCenterConstants(..);
        return;
    }

    private CustomerCenterConstants() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.CustomerCenterKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

public final class CustomerCenterKt {
    public static final void CustomerCenter(av3 p0, CustomerCenterOptions p1, Function0 p2, yo0 p3, int p4, int p5) {
        p2.getClass();
        p3.g0(-1783539150);
        if (if-eqz(-1783539150)) goto L_12;
      L_12:
        if (if-nez(v1)) goto L_21;
        p3.f(p0);
        if (if-eqz(gp0.f(..))) goto L_1e;
      L_1e:
      L_1f:
      L_21:
      L_22:
        if (if-nez(v2)) goto L_36;
        if (if-nez(v2)) goto L_33;
        p3.h(p1);
        if (if-eqz(gp0.h(..))) goto L_33;
      L_33:
      L_35:
      L_36:
        if (if-eqz(16)) goto L_3d;
      L_3d:
        if (if-nez(16)) goto L_4d;
        p3.h(p2);
        if (if-eqz(gp0.h(..))) goto L_4a;
      L_4a:
      L_4c:
      L_4d:
        if (if-ne(p4, 146)) goto L_60;
        p3.F();
        if (if-nez(gp0.F(..))) goto L_5a;
      L_5a:
        p3.Y();
      L_5d:
      L_60:
        p3.a0();
        if (if-eqz(gp0.F(..))) goto L_72;
        p3.C();
        if (if-eqz(gp0.C(..))) goto L_6e;
      L_6e:
        p3.Y();
      L_72:
        if (if-eqz(-1783539150)) goto L_76;
      L_76:
        if (if-eqz(-1783539150)) goto L_83;
        new CustomerCenterOptions$Builder();
        CustomerCenterOptions$Builder.build();
      L_83:
        p3.r();
        p3.j(gl0.a);
        wk0.a(o, 146);
        ut0.a.a(wk0.a(..));
        new CustomerCenterKt$CustomerCenter$1(xu3.d, CustomerCenterOptions$Builder.build(..), p2);
        i13.E(-676995342, new CustomerCenterKt$CustomerCenter$1(..), p3);
        nx3.f(rq0.a(..), i13.E(..), p3, 56);
      L_ac:
        p3.u();
        if (if-eqz(gp0.u(..))) goto L_bc;
        new CustomerCenterKt$CustomerCenter$2(p0, p1, p2, p4, p5);
        d = new CustomerCenterKt$CustomerCenter$2(..);
      L_bc:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.CustomerCenterOptions
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

public final class CustomerCenterOptions {
    public static final int $stable = 8;
    private final CustomerCenterListener listener;

    public CustomerCenterOptions(CustomerCenterListener p0) {
        new Object();
        listener = p0;
        return;
    }

    public CustomerCenterOptions(CustomerCenterOptions$Builder p0) {
        p0.getClass();
        p0.getListener$revenuecatui_defaultsRelease();
        new CustomerCenterOptions(CustomerCenterOptions$Builder.getListener$revenuecatui_defaultsRelease(..));
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_b;
        p0.getClass();
      L_b:
      L_c:
        CustomerCenterOptions.class.equals(0);
        if (if-nez(Object.equals(..))) goto L_16;
        return 0;
      L_16:
        p0.getClass();
        Intrinsics.c(listener, listener);
        return Intrinsics.c(..);
    }

    public final CustomerCenterListener getListener$revenuecatui_defaultsRelease() {
        return listener;
    }

    public int hashCode() {
        if (if-eqz(listener)) goto L_9;
        listener.hashCode();
        return Object.hashCode(..);
      L_9:
        return 0;
    }

    public String toString() {
        new StringBuilder("CustomerCenterOptions(listener=");
        new StringBuilder(..).append(listener);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.CustomerCenterScaffoldConfig
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class CustomerCenterScaffoldConfig {
    private final CustomerCenterState$NavigationButtonType navigationButtonType;
    private final boolean shouldUseLargeTopBar;
    private final String title;

    public CustomerCenterScaffoldConfig(String p0, boolean p1, CustomerCenterState$NavigationButtonType p2) {
        p2.getClass();
        new Object();
        title = p0;
        shouldUseLargeTopBar = p1;
        navigationButtonType = p2;
        return;
    }

    public static CustomerCenterScaffoldConfig copy$default(CustomerCenterScaffoldConfig p0, String p1, boolean p2, CustomerCenterState$NavigationButtonType p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(title, shouldUseLargeTopBar, navigationButtonType);
        return CustomerCenterScaffoldConfig.copy(..);
    }

    public final String component1() {
        return title;
    }

    public final boolean component2() {
        return shouldUseLargeTopBar;
    }

    public final CustomerCenterState$NavigationButtonType component3() {
        return navigationButtonType;
    }

    public final CustomerCenterScaffoldConfig copy(String p0, boolean p1, CustomerCenterState$NavigationButtonType p2) {
        p2.getClass();
        new CustomerCenterScaffoldConfig(p0, p1, p2);
        return new CustomerCenterScaffoldConfig(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(title, title);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(shouldUseLargeTopBar, shouldUseLargeTopBar)) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(navigationButtonType, navigationButtonType)) goto L_25;
        return 0;
      L_25:
        return 1;
    }

    public final CustomerCenterState$NavigationButtonType getNavigationButtonType() {
        return navigationButtonType;
    }

    public final boolean getShouldUseLargeTopBar() {
        return shouldUseLargeTopBar;
    }

    public final String getTitle() {
        return title;
    }

    public int hashCode() {
        if (if-nez(title)) goto L_6;
      L_6:
        0.hashCode();
      L_a:
        xp5.e(String.hashCode(..), 31, shouldUseLargeTopBar);
        navigationButtonType.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CustomerCenterScaffoldConfig(title=");
        new StringBuilder(..).append(title);
        new StringBuilder(..).append(", shouldUseLargeTopBar=");
        new StringBuilder(..).append(shouldUseLargeTopBar);
        new StringBuilder(..).append(", navigationButtonType=");
        new StringBuilder(..).append(navigationButtonType);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.CustomerCenterUIConstants
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

public final class CustomerCenterUIConstants {
    public static final int $stable = 0;
    private static final float ContentUnavailableIconSize = 0.0f;
    private static final float ContentUnavailableViewPaddingHorizontal = 0.0f;
    private static final float ContentUnavailableViewPaddingText = 0.0f;
    private static final float ContentUnavailableViewPaddingVertical = 0.0f;
    public static final CustomerCenterUIConstants INSTANCE = null;
    private static final float ManagementViewHorizontalPadding = 0.0f;
    private static final float ManagementViewSpacer = 0.0f;
    private static final float ManagementViewTitleTopPadding = 0.0f;
    private static final float PaddingMedium = 0.0f;
    private static final float PaddingSmall = 0.0f;
    private static final float PaddingTiny = 0.0f;
    private static final float PaddingXL = 0.0f;
    public static final float SettingsRowMainTextAlpha = 1.0f;
    private static final long SettingsRowMainTextSize = 0L;
    public static final float SettingsRowSupportingTextAlpha = 0.6f;
    private static final long SettingsRowSupportingTextSize;
    private static final float SubscriptionViewHorizontalSpace;
    private static final float SubscriptionViewIconSize;
    private static final float SubscriptionViewRowHeight;

    static <clinit>() {
        new CustomerCenterUIConstants();
        INSTANCE = new CustomerCenterUIConstants(..);
        PaddingTiny = 4.0f;
        PaddingSmall = 8.0f;
        PaddingMedium = 16.0f;
        PaddingXL = 32.0f;
        ManagementViewTitleTopPadding = 64.0f;
        ba4.j(20);
        SettingsRowMainTextSize = ba4.j(..);
        ba4.j(14);
        SettingsRowSupportingTextSize = ba4.j(..);
        SubscriptionViewRowHeight = 60.0f;
        SubscriptionViewHorizontalSpace = 8.0f;
        SubscriptionViewIconSize = 24.0f;
        ContentUnavailableViewPaddingHorizontal = 16.0f;
        ContentUnavailableViewPaddingVertical = 20.0f;
        ContentUnavailableViewPaddingText = 4.0f;
        ContentUnavailableIconSize = 24.0f;
        ManagementViewHorizontalPadding = 16.0f;
        ManagementViewSpacer = 32.0f;
        return;
    }

    private CustomerCenterUIConstants() {
        new Object();
        return;
    }

    public final float getContentUnavailableIconSize-D9Ej5fM() {
        return CustomerCenterUIConstants.ContentUnavailableIconSize;
    }

    public final float getContentUnavailableViewPaddingHorizontal-D9Ej5fM() {
        return CustomerCenterUIConstants.ContentUnavailableViewPaddingHorizontal;
    }

    public final float getContentUnavailableViewPaddingText-D9Ej5fM() {
        return CustomerCenterUIConstants.ContentUnavailableViewPaddingText;
    }

    public final float getContentUnavailableViewPaddingVertical-D9Ej5fM() {
        return CustomerCenterUIConstants.ContentUnavailableViewPaddingVertical;
    }

    public final float getManagementViewHorizontalPadding-D9Ej5fM() {
        return CustomerCenterUIConstants.ManagementViewHorizontalPadding;
    }

    public final float getManagementViewSpacer-D9Ej5fM() {
        return CustomerCenterUIConstants.ManagementViewSpacer;
    }

    public final float getManagementViewTitleTopPadding-D9Ej5fM() {
        return CustomerCenterUIConstants.ManagementViewTitleTopPadding;
    }

    public final long getSettingsRowMainTextSize-XSAIIZE() {
        return CustomerCenterUIConstants.SettingsRowMainTextSize;
    }

    public final long getSettingsRowSupportingTextSize-XSAIIZE() {
        return CustomerCenterUIConstants.SettingsRowSupportingTextSize;
    }

    public final float getSubscriptionViewHorizontalSpace-D9Ej5fM() {
        return CustomerCenterUIConstants.SubscriptionViewHorizontalSpace;
    }

    public final float getSubscriptionViewIconSize-D9Ej5fM() {
        return CustomerCenterUIConstants.SubscriptionViewIconSize;
    }

    public final float getSubscriptionViewRowHeight-D9Ej5fM() {
        return CustomerCenterUIConstants.SubscriptionViewRowHeight;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

public final class InternalCustomerCenterKt {
    private static final CustomerCenterConfigData previewConfigData;

    static <clinit>() {
        new CustomerCenterConfigData$HelpPath("path-id-1", "Subscription", CustomerCenterConfigData$HelpPath$PathType.CANCEL, 0, 0, 0, 0, 0, 160, 0);
        a.c(new CustomerCenterConfigData$HelpPath(..));
        new CustomerCenterConfigData$Screen(CustomerCenterConfigData$Screen$ScreenType.MANAGEMENT, "Manage Subscription", "Manage subscription subtitle", a.c(..), 0, 16, 0);
        new Pair(CustomerCenterConfigData$Screen$ScreenType.MANAGEMENT, new CustomerCenterConfigData$Screen(..));
        new CustomerCenterConfigData$HelpPath("9q9719171o", "Check for previous purchases", CustomerCenterConfigData$HelpPath$PathType.MISSING_PURCHASE, 0, 0, 0, 0, 0, 248, 0);
        a.c(new CustomerCenterConfigData$HelpPath(..));
        new CustomerCenterConfigData$Screen(CustomerCenterConfigData$Screen$ScreenType.NO_ACTIVE, "No subscriptions found", "We can try checking your account for any previous purchases", a.c(..), 0, 16, 0);
        new Pair(CustomerCenterConfigData$Screen$ScreenType.NO_ACTIVE, new CustomerCenterConfigData$Screen(..));
        c.f(Pair.<init>(..));
        new CustomerCenterConfigData$Appearance(0, 0, 3, 0);
        new Pair("cancel", "Cancel");
        new Pair("subscription", "Subscription");
        c.f(Pair.<init>(..));
        new CustomerCenterConfigData$Localization("en_US", c.f(..));
        new CustomerCenterConfigData$Support$SupportTickets(0, 0, 0, 7, 0);
        new CustomerCenterConfigData$Support("test@revenuecat.com", 0, 0, new CustomerCenterConfigData$Support$SupportTickets(..), 6, 0);
        new CustomerCenterConfigData(c.f(..), new CustomerCenterConfigData$Appearance(..), new CustomerCenterConfigData$Localization(..), new CustomerCenterConfigData$Support, 0, 16, 0);
        previewConfigData = new CustomerCenterConfigData(..);
        return;
    }

    public static final void CustomerCenterErrorPreview(yo0 p0, int p1) {
        p0.g0(-117134989);
        if (if-nez(p1)) goto L_16;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_12;
      L_12:
        p0.Y();
      L_16:
        new PurchasesError(PurchasesErrorCode.UnknownBackendError, 0, 2, 0);
        new CustomerCenterState$Error(new PurchasesError(..));
        qa7.Q(b.c, 10.0f);
        InternalCustomerCenterKt.InternalCustomerCenter(new CustomerCenterState$Error(..), qa7.Q(..), InternalCustomerCenterKt$CustomerCenterErrorPreview$1.INSTANCE, p0, 432, 0);
      L_34:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_41;
        new InternalCustomerCenterKt$CustomerCenterErrorPreview$2(p1);
        d = new InternalCustomerCenterKt$CustomerCenterErrorPreview$2(..);
      L_41:
        return;
    }

    private static final void CustomerCenterLoaded(CustomerCenterState$Success p0, Function1 p1, yo0 p2, int p3) {
        p2.g0(-1615276070);
        if (if-nez(-1615276070)) goto L_1f;
        p2.h(p0);
        if (if-eqz(gp0.h(..))) goto L_1c;
      L_1c:
      L_1d:
      L_1f:
      L_20:
        if (if-nez(v2)) goto L_30;
        p2.h(p1);
        if (if-eqz(gp0.h(..))) goto L_2d;
      L_2d:
      L_2f:
      L_30:
        if (if-ne(p3, 18)) goto L_46;
        p2.F();
        if (if-nez(gp0.F(..))) goto L_3e;
      L_3e:
        p2.Y();
      L_46:
        p2.e0(526827882);
        p2.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_5c;
        new g0();
        p2.o0(new g0(..));
      L_5c:
        p2.q(0);
        h.k(p0, p2);
        p0.getCustomerCenterConfigData();
        CustomerCenterConfigData.getLocalization();
        CustomerCenterConfigData$Localization.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.SENT);
        h.k(CustomerCenterConfigData$Localization.commonLocalizedString(..), p2);
        p0.getShowSupportTicketSuccessSnackbar();
        Boolean.valueOf(CustomerCenterState$Success.getShowSupportTicketSuccessSnackbar(..));
        p2.e0(526840544);
        p2.h(p0);
        p2.f(h.k(..));
        p2.f(h.k(..));
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_9c;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_9e;
      L_9c:
      L_9e:
      L_a1:
        new InternalCustomerCenterKt$CustomerCenterLoaded$1$1(p0, new g0(..), h.k(..), h.k(..), 0);
        p2.o0(new InternalCustomerCenterKt$CustomerCenterLoaded$1$1(..));
      L_ad:
        p2.q(0);
        tj1.d(p2, Boolean.valueOf(..), new InternalCustomerCenterKt$CustomerCenterLoaded$1$1(..));
        p0.isRefreshing();
        if (if-eqz(CustomerCenterState$Success.isRefreshing(..))) goto L_be;
      L_be:
      L_c0:
        zx6.d0(300, 0, 0, 6);
        b.b(1.0f, zx6.d0(..), "refreshAlpha", p2, 3120, 20);
        x40.d(g26.v, 0);
        np3.F(p2);
        p2.l();
        b.d(p2, b.c);
        Object.getClass();
        p2.i0();
        if (if-eqz(S)) goto L_f9;
        p2.k(d.b);
      L_f9:
        p2.r0();
      L_fc:
        ha4.z(p2, x40.d(..), d.g);
        ha4.z(p2, gp0.l(..), d.f);
        if (if-nez(S)) goto L_11a;
        p2.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_11d;
      L_11a:
        g.s(np3.F(..), p2, np3.F(..), d.j);
      L_11d:
        ha4.z(p2, b.d(..), d.d);
        p2.e0(-244583743);
        p2.f(b.b(..));
        p2.Q();
        if (if-nez(gp0.f(..))) goto L_134;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_13c;
      L_134:
        new InternalCustomerCenterKt$CustomerCenterLoaded$2$1$1(b.b(..));
        p2.o0(new InternalCustomerCenterKt$CustomerCenterLoaded$2$1$1(..));
      L_13c:
        p2.q(0);
        d.a(b.c, new InternalCustomerCenterKt$CustomerCenterLoaded$2$1$1(..));
        x40.d(g26.v, 0);
        np3.F(p2);
        p2.l();
        b.d(p2, d.a(..));
        p2.i0();
        if (if-eqz(S)) goto L_161;
        p2.k(d.b);
      L_161:
        p2.r0();
      L_164:
        ha4.z(p2, x40.d(..), d.g);
        ha4.z(p2, gp0.l(..), d.f);
        if (if-nez(S)) goto L_17c;
        p2.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_17f;
      L_17c:
        g.s(np3.F(..), p2, np3.F(..), d.j);
      L_17f:
        ha4.z(p2, b.d(..), d.d);
        p0.getCurrentDestination();
        InternalCustomerCenterKt.CustomerCenterNavHost(CustomerCenterState$Success.getCurrentDestination(..), p0, p1, 0, p2, d.d, 8);
        p2.q(1);
        p2.e0(-244573442);
        p0.isRefreshing();
        if (if-eqz(CustomerCenterState$Success.isRefreshing(..))) goto L_1c2;
        b50.a.a(xu3.d, g26.L);
        ku4.b(b50.a(..), 0L, gp0.l(..), 0, 0L, d.b, 0, p2, 0, 30);
      L_1c2:
      L_1c3:
        p2.q(0L);
        b50.a.a(xu3.d, g26.O);
        qa7.Q(b50.a(..), 16.0f);
        b.g(new g0(..), qa7.Q(..), 0, p2, 6, 4);
        p2.q(1);
      L_1e0:
        p2.u();
        if (if-eqz(gp0.u(..))) goto L_1ed;
        new InternalCustomerCenterKt$CustomerCenterLoaded$3(p0, p1, p3);
        d = new InternalCustomerCenterKt$CustomerCenterLoaded$3(..);
      L_1ed:
        return;
    }

    private static final Function1 CustomerCenterLoaded$lambda$13(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final String CustomerCenterLoaded$lambda$14(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final float CustomerCenterLoaded$lambda$16(zt5 p0) {
        p0.getValue();
        zt5.getValue(..).floatValue();
        return Number.floatValue(..);
    }

    public static final void CustomerCenterLoadedPreview(yo0 p0, int p1) {
        p0.g0(899134290);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        CustomerCenterConfigTestData.getPurchaseInformationMonthlyRenewing();
        a.c(CustomerCenterConfigTestData.getPurchaseInformationMonthlyRenewing(..));
        CustomerCenterConfigData.getManagementScreen();
        if (if-eqz(CustomerCenterConfigData.getManagementScreen(..))) goto L_35;
        CustomerCenterConfigData$Screen.getPaths();
        if (if-nez(CustomerCenterConfigData$Screen.getPaths(..))) goto L_33;
      L_33:
      L_35:
      L_38:
        CustomerCenterConfigData.getManagementScreen();
        if (if-eqz(CustomerCenterConfigData.getManagementScreen(..))) goto L_68;
        CustomerCenterConfigData$Screen.getPaths();
        if (if-eqz(CustomerCenterConfigData$Screen.getPaths(..))) goto L_68;
        new ArrayList();
        Iterable.iterator();
      L_4d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_66;
        Iterable.iterator(..).next();
        Iterator.next(..).getType();
        if (if-ne(CustomerCenterConfigData$HelpPath.getType(..), CustomerCenterConfigData$HelpPath$PathType.CANCEL)) goto L_4d;
        new ArrayList(..).add(Iterator.next(..));
      L_66:
      L_68:
      L_6b:
        new CustomerCenterState$Success(InternalCustomerCenterKt.previewConfigData, a.c(..), CustomerCenterConfigData$Screen.getPaths(..), new ArrayList(..), 0, 0, 0, 0, 0, 0, 0, 2032, 0);
        qa7.Q(b.c, 10.0f);
        InternalCustomerCenterKt.InternalCustomerCenter(new CustomerCenterState$Success, qa7.Q(..), InternalCustomerCenterKt$CustomerCenterLoadedPreview$2.INSTANCE, p0, 432, 0);
      L_8d:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_9a;
        new InternalCustomerCenterKt$CustomerCenterLoadedPreview$3(p1);
        d = new InternalCustomerCenterKt$CustomerCenterLoadedPreview$3(..);
      L_9a:
        return;
    }

    public static final void CustomerCenterLoadingPreview(yo0 p0, int p1) {
        p0.g0(626880743);
        if (if-nez(p1)) goto L_16;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_12;
      L_12:
        p0.Y();
      L_16:
        qa7.Q(b.c, 10.0f);
        InternalCustomerCenterKt.InternalCustomerCenter(CustomerCenterState$Loading.INSTANCE, qa7.Q(..), InternalCustomerCenterKt$CustomerCenterLoadingPreview$1.INSTANCE, p0, 438, 0);
      L_28:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_35;
        new InternalCustomerCenterKt$CustomerCenterLoadingPreview$2(p1);
        d = new InternalCustomerCenterKt$CustomerCenterLoadingPreview$2(..);
      L_35:
        return;
    }

    public static final void CustomerCenterMultiplePurchasesPreview(yo0 p0, int p1) {
        p0.g0(348505677);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        CustomerCenterConfigTestData.getPurchaseInformationMonthlyRenewing();
        CustomerCenterConfigTestData.getPurchaseInformationYearlyExpiring();
        b.j(v1);
        CustomerCenterConfigData.getManagementScreen();
        if (if-eqz(CustomerCenterConfigData.getManagementScreen(..))) goto L_66;
        CustomerCenterConfigData$Screen.getPaths();
        if (if-eqz(CustomerCenterConfigData$Screen.getPaths(..))) goto L_66;
        new ArrayList();
        Iterable.iterator();
      L_43:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_64;
        Iterable.iterator(..).next();
        Iterator.next(..).getType();
        if (if-eq(CustomerCenterConfigData$HelpPath.getType(..), CustomerCenterConfigData$HelpPath$PathType.MISSING_PURCHASE)) goto L_60;
        Iterator.next(..).getType();
        if (if-ne(CustomerCenterConfigData$HelpPath.getType(..), CustomerCenterConfigData$HelpPath$PathType.CUSTOM_URL)) goto L_43;
      L_60:
        new ArrayList(..).add(Iterator.next(..));
      L_64:
      L_66:
      L_69:
        CustomerCenterConfigData.getManagementScreen();
        if (if-eqz(CustomerCenterConfigData.getManagementScreen(..))) goto L_9b;
        CustomerCenterConfigData$Screen.getPaths();
        if (if-eqz(CustomerCenterConfigData$Screen.getPaths(..))) goto L_9b;
        new ArrayList();
        Iterable.iterator();
      L_80:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_99;
        Iterable.iterator(..).next();
        Iterator.next(..).getType();
        if (if-ne(CustomerCenterConfigData$HelpPath.getType(..), CustomerCenterConfigData$HelpPath$PathType.CANCEL)) goto L_80;
        new ArrayList(..).add(Iterator.next(..));
      L_99:
      L_9b:
      L_9e:
        new CustomerCenterState$Success(InternalCustomerCenterKt.previewConfigData, b.j(..), new ArrayList(..), new ArrayList(..), 0, 0, 0, 0, 0, 0, 0, 2032, 0);
        qa7.Q(b.c, 10.0f);
        InternalCustomerCenterKt.InternalCustomerCenter(new CustomerCenterState$Success, qa7.Q(..), InternalCustomerCenterKt$CustomerCenterMultiplePurchasesPreview$3.INSTANCE, p0, 432, 0);
      L_c0:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_cd;
        new InternalCustomerCenterKt$CustomerCenterMultiplePurchasesPreview$4(p1);
        d = new InternalCustomerCenterKt$CustomerCenterMultiplePurchasesPreview$4(..);
      L_cd:
        return;
    }

    private static final void CustomerCenterNavHost(CustomerCenterDestination p0, CustomerCenterState$Success p1, Function1 p2, av3 p3, yo0 p4, int p5, int p6) {
        p4.g0(1951868238);
        if (if-eqz(1951868238)) goto L_19;
      L_19:
        if (if-nez(1951868238)) goto L_2a;
        p4.f(p0);
        if (if-eqz(gp0.f(..))) goto L_27;
      L_27:
      L_28:
      L_2a:
      L_2b:
        if (if-eqz(v4)) goto L_32;
      L_32:
        if (if-nez(v4)) goto L_42;
        p4.h(p1);
        if (if-eqz(gp0.h(..))) goto L_3f;
      L_3f:
      L_41:
      L_42:
        if (if-eqz(16)) goto L_4b;
      L_4b:
        if (if-nez(16)) goto L_5a;
        p4.h(p2);
        if (if-eqz(gp0.h(..))) goto L_57;
      L_57:
      L_59:
      L_5a:
        if (if-eqz(128)) goto L_63;
      L_60:
      L_63:
        if (if-nez(p3)) goto L_60;
        p4.f(p3);
        if (if-eqz(gp0.f(..))) goto L_72;
      L_72:
      L_74:
      L_75:
        if (if-ne(1024, 1170)) goto L_89;
        p4.F();
        if (if-nez(gp0.F(..))) goto L_82;
      L_82:
        p4.Y();
      L_89:
        if (if-eqz(p3)) goto L_8e;
      L_8e:
        p4.e0(1852369294);
        p4.h(p1);
        p4.Q();
        if (if-nez(gp0.h(..))) goto L_a2;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_aa;
      L_a2:
        new InternalCustomerCenterKt$CustomerCenterNavHost$1$1(p1);
        p4.o0(new InternalCustomerCenterKt$CustomerCenterNavHost$1$1(..));
      L_aa:
        p4.q(0);
        new InternalCustomerCenterKt$CustomerCenterNavHost$2(p1, p2);
        i13.E(1269377464, new InternalCustomerCenterKt$CustomerCenterNavHost$2(..), p4);
        a.b(p0, xu3.d, new InternalCustomerCenterKt$CustomerCenterNavHost$1$1(..), 0, "CustomerCenterScreens", 0, i13.E(..), p4, v14, 40);
        p1.getRestorePurchasesState();
        if (if-eqz(CustomerCenterState$Success.getRestorePurchasesState(..))) goto L_17a;
        p1.getRestorePurchasesState();
        p1.getCustomerCenterConfigData();
        CustomerCenterConfigData.getLocalization();
        p4.e0(1852461565);
        if (if-ne(p5, 256)) goto L_fa;
      L_fa:
      L_fb:
        p4.Q();
        if (if-nez(0)) goto L_103;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_10b;
      L_103:
        new InternalCustomerCenterKt$CustomerCenterNavHost$3$1(p2);
        p4.o0(new InternalCustomerCenterKt$CustomerCenterNavHost$3$1(..));
      L_10b:
        p4.q(0);
        p4.e0(1852464151);
        if (if-ne(p5, 256)) goto L_11b;
      L_11b:
      L_11c:
        p4.Q();
        if (if-nez(0)) goto L_124;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_12c;
      L_124:
        new InternalCustomerCenterKt$CustomerCenterNavHost$4$1(p2);
        p4.o0(new InternalCustomerCenterKt$CustomerCenterNavHost$4$1(..));
      L_12c:
        p4.q(0);
        p1.getCustomerCenterConfigData();
        CustomerCenterConfigData.getSupport();
        CustomerCenterConfigData$Support.getEmail();
        p4.e0(1852468783);
        if (if-nez(CustomerCenterConfigData$Support.getEmail(..))) goto L_14a;
      L_14a:
        p4.e0(750103265);
        if (if-ne(0, 256)) goto L_153;
      L_153:
      L_154:
        p4.f(0);
        p4.Q();
        if (if-nez(gp0.f(..))) goto L_161;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_169;
      L_161:
        new InternalCustomerCenterKt$CustomerCenterNavHost$5$1$1(p2, 0);
        p4.o0(new InternalCustomerCenterKt$CustomerCenterNavHost$5$1$1(..));
      L_169:
        p4.q(0);
      L_170:
        p4.q(0);
        RestorePurchasesDialogKt.RestorePurchasesDialog(CustomerCenterState$Success.getRestorePurchasesState(..), CustomerCenterConfigData.getLocalization(..), new InternalCustomerCenterKt$CustomerCenterNavHost$3$1(..), new InternalCustomerCenterKt$CustomerCenterNavHost$4$1(..), new InternalCustomerCenterKt$CustomerCenterNavHost$5$1$1(..), p4, 0);
      L_17a:
      L_17b:
        p4.u();
        if (if-eqz(gp0.u(..))) goto L_18c;
        new InternalCustomerCenterKt$CustomerCenterNavHost$6(p0, p1, p2, xu3.d, p5, p6);
        d = new InternalCustomerCenterKt$CustomerCenterNavHost$6(..);
      L_18c:
        return;
    }

    private static final void CustomerCenterNavigationIcon(CustomerCenterState$NavigationButtonType p0, Function1 p1, yo0 p2, int p3) {
        p2.g0(-501948109);
        if (if-nez(-501948109)) goto L_18;
        p2.f(p0);
        if (if-eqz(gp0.f(..))) goto L_15;
      L_15:
      L_16:
      L_18:
      L_19:
        if (if-nez(v0)) goto L_2a;
        p2.h(p1);
        if (if-eqz(gp0.h(..))) goto L_27;
      L_27:
      L_29:
      L_2a:
        if (if-ne(16, 18)) goto L_3b;
        p2.F();
        if (if-nez(gp0.F(..))) goto L_37;
      L_37:
        p2.Y();
      L_3b:
        p2.e0(1087660344);
        if (if-ne(p3, 32)) goto L_48;
      L_48:
      L_49:
        p2.Q();
        if (if-nez(0)) goto L_53;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_5b;
      L_53:
        new InternalCustomerCenterKt$CustomerCenterNavigationIcon$1$1(p1);
        p2.o0(new InternalCustomerCenterKt$CustomerCenterNavigationIcon$1$1(..));
      L_5b:
        p2.q(0);
        new InternalCustomerCenterKt$CustomerCenterNavigationIcon$2(p0);
        i13.E(-1324873520, new InternalCustomerCenterKt$CustomerCenterNavigationIcon$2(..), p2);
        ra7.d(new InternalCustomerCenterKt$CustomerCenterNavigationIcon$1$1(..), 0, 0, 0, i13.E(..), p2, 0x30000, 30);
      L_77:
        p2.u();
        if (if-eqz(gp0.u(..))) goto L_84;
        new InternalCustomerCenterKt$CustomerCenterNavigationIcon$3(p0, p1, p3);
        d = new InternalCustomerCenterKt$CustomerCenterNavigationIcon$3(..);
      L_84:
        return;
    }

    public static final void CustomerCenterNoActiveScreenPreview(yo0 p0, int p1) {
        p0.g0(595047360);
        if (if-nez(p1)) goto L_19;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_19:
        new CustomerCenterState$Success(InternalCustomerCenterKt.previewConfigData, EmptyList.d, EmptyList.d, EmptyList.d, 0, 0, 0, 0, 0, 0, 0, 2032, 0);
        qa7.Q(b.c, 10.0f);
        InternalCustomerCenterKt.InternalCustomerCenter(new CustomerCenterState$Success, qa7.Q(..), InternalCustomerCenterKt$CustomerCenterNoActiveScreenPreview$1.INSTANCE, p0, 432, 0);
      L_41:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_4e;
        new InternalCustomerCenterKt$CustomerCenterNoActiveScreenPreview$2(p1);
        d = new InternalCustomerCenterKt$CustomerCenterNoActiveScreenPreview$2(..);
      L_4e:
        return;
    }

    private static final void CustomerCenterScaffold(Function1 p0, CustomerCenterScaffoldConfig p1, av3 p2, Function2 p3, yo0 p4, int p5, int p6) {
        p4.g0(-132697204);
        if (if-eqz(-132697204)) goto L_19;
      L_19:
        if (if-nez(-132697204)) goto L_28;
        p4.h(p0);
        if (if-eqz(gp0.h(..))) goto L_25;
      L_25:
      L_26:
      L_28:
      L_29:
        if (if-eqz(v6)) goto L_30;
      L_30:
        if (if-nez(v6)) goto L_40;
        p4.f(p1);
        if (if-eqz(gp0.f(..))) goto L_3d;
      L_3d:
      L_3f:
      L_40:
        if (if-eqz(16)) goto L_49;
      L_46:
      L_49:
        if (if-nez(p2)) goto L_46;
        p4.f(p2);
        if (if-eqz(gp0.f(..))) goto L_58;
      L_58:
      L_5a:
      L_5b:
        if (if-eqz(128)) goto L_62;
      L_62:
        if (if-nez(128)) goto L_72;
        p4.h(p3);
        if (if-eqz(gp0.h(..))) goto L_6f;
      L_6f:
      L_71:
      L_72:
        if (if-ne(p5, 1170)) goto L_87;
        p4.F();
        if (if-nez(gp0.F(..))) goto L_7f;
      L_7f:
        p4.Y();
      L_87:
        if (if-eqz(16)) goto L_8c;
      L_8c:
      L_8d:
        p4.e0(-377111390);
        p1.getTitle();
        if (if-eqz(CustomerCenterScaffoldConfig.getTitle(..))) goto L_132;
        p1.getShouldUseLargeTopBar();
        if (if-eqz(CustomerCenterScaffoldConfig.getShouldUseLargeTopBar(..))) goto L_132;
        p4.c(0xFF7FFFFF);
        p4.c(0);
        p4.c(0);
        p4.Q();
        if (if-nez(gp0.c(..))) goto L_c4;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_d1;
      L_c4:
        new u6(21);
        VarHandle.storeStoreFence();
        p4.o0(new u6(..));
      L_d1:
        qa4.u(a.a, ya6.d, new u6(..), p4, 0);
        p4.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_e9;
        new uj5(24);
        p4.o0(new uj5(..));
      L_e9:
        np3.T0(MotionSchemeKeyTokens.i, p4);
        ls5.a(p4);
        p4.f(qa4.u(..));
        p4.f(new uj5(..));
        p4.f(np3.T0(..));
        p4.f(ls5.a(..));
        p4.Q();
        if (if-nez(gp0.f(..))) goto L_110;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_12f;
      L_110:
        new Object();
        a = qa4.u(..);
        b = np3.T0(..);
        c = ls5.a(..);
        d = new uj5(..);
        new Object();
        d = new Object(..);
        VarHandle.storeStoreFence();
        e = new Object(..);
        VarHandle.storeStoreFence();
        p4.o0(new Object(..));
      L_12f:
      L_132:
      L_133:
        p4.q(0);
        ModifierExtensionsKt.applyIfNotNull(p2, 0, InternalCustomerCenterKt$CustomerCenterScaffold$1.INSTANCE);
        new InternalCustomerCenterKt$CustomerCenterScaffold$2(p1, 0, p0);
        i13.E(422219848, new InternalCustomerCenterKt$CustomerCenterScaffold$2(..), p4);
        new InternalCustomerCenterKt$CustomerCenterScaffold$3(p3);
        i13.E(-50242659, new InternalCustomerCenterKt$CustomerCenterScaffold$3(..), p4);
        ec4.a(ModifierExtensionsKt.applyIfNotNull(..), i13.E(..), 0, 0, 0, 0, 0L, 0, 0L, v15, 0, i13.E(..), p4, 805306416, 508);
      L_168:
        p4.u();
        if (if-eqz(gp0.u(..))) goto L_177;
        new InternalCustomerCenterKt$CustomerCenterScaffold$4(p0, p1, p2, p3, p5, p6);
        d = new InternalCustomerCenterKt$CustomerCenterScaffold$4(..);
      L_177:
        return;
    }

    private static final void CustomerCenterTopBar(CustomerCenterScaffoldConfig p0, xa6 p1, Function1 p2, yo0 p3, int p4) {
        p3.g0(317175815);
        if (if-nez(317175815)) goto L_21;
        p3.f(p0);
        if (if-eqz(gp0.f(..))) goto L_1e;
      L_1e:
      L_1f:
      L_21:
      L_22:
        if (if-nez(v2)) goto L_32;
        p3.f(p1);
        if (if-eqz(gp0.f(..))) goto L_2f;
      L_2f:
      L_31:
      L_32:
        if (if-nez(16)) goto L_42;
        p3.h(p2);
        if (if-eqz(gp0.h(..))) goto L_3f;
      L_3f:
      L_41:
      L_42:
        if (if-ne(128, 146)) goto L_55;
        p3.F();
        if (if-nez(gp0.F(..))) goto L_4f;
      L_4f:
        p3.Y();
      L_55:
        p3.j(gl0.a);
        p3.j(gl0.a);
        p3.j(gl0.a);
        p3.j(gl0.a);
        ua6.c(n, v15, n, v17, o, v19, o, v21, wk0.m, v23, o, v25, p3, 0);
        p0.getShouldUseLargeTopBar();
        if (if-eqz(CustomerCenterScaffoldConfig.getShouldUseLargeTopBar(..))) goto L_cb;
        p3.e0(1321464226);
        new InternalCustomerCenterKt$CustomerCenterTopBar$1(p0);
        i13.E(391648475, new InternalCustomerCenterKt$CustomerCenterTopBar$1(..), p3);
        new InternalCustomerCenterKt$CustomerCenterTopBar$2(p0, p2);
        i13.E(389814109, new InternalCustomerCenterKt$CustomerCenterTopBar$2(..), p3);
        a.b(i13.E(..), 0, i13.E(..), 0, 0, 0, 0, ua6.c(..), p1, p3, v11);
        p3.q(0);
      L_cb:
        p3.e0(1321910068);
        new InternalCustomerCenterKt$CustomerCenterTopBar$3(p0);
        i13.E(1110666087, new InternalCustomerCenterKt$CustomerCenterTopBar$3(..), p3);
        new InternalCustomerCenterKt$CustomerCenterTopBar$4(p0, p2);
        i13.E(237000485, new InternalCustomerCenterKt$CustomerCenterTopBar$4(..), p3);
        a.d(i13.E(..), 0, i13.E(..), 0, 0, 0, 0, p3, 390);
        p3.q(0);
      L_f6:
        p3.u();
        if (if-eqz(gp0.u(..))) goto L_103;
        new InternalCustomerCenterKt$CustomerCenterTopBar$5(p0, p1, p2, p4);
        d = new InternalCustomerCenterKt$CustomerCenterTopBar$5(..);
      L_103:
        return;
    }

    public static final void InternalCustomerCenter(av3 p0, CustomerCenterListener p1, CustomerCenterViewModel p2, Function0 p3, yo0 p4, int p5, int p6) {
        p3.getClass();
        p4.g0(220814959);
        if (if-eqz(220814959)) goto L_1d;
      L_1d:
        if (if-nez(p0)) goto L_2e;
        p4.f(p0);
        if (if-eqz(gp0.f(..))) goto L_2b;
      L_2b:
      L_2c:
      L_2e:
      L_31:
        if (if-eqz(v6)) goto L_3a;
      L_37:
      L_3a:
        if (if-nez(p1)) goto L_37;
        p4.h(p1);
        if (if-eqz(gp0.h(..))) goto L_49;
      L_49:
      L_4b:
      L_4c:
        if (if-nez(16)) goto L_6a;
        if (if-nez(16)) goto L_67;
        if (if-nez(16)) goto L_5f;
        p4.f(p2);
      L_5f:
        p4.h(p2);
      L_63:
        if (if-eqz(gp0.h(..))) goto L_67;
      L_67:
      L_69:
      L_6a:
        if (if-eqz(128)) goto L_71;
      L_71:
        if (if-nez(128)) goto L_81;
        p4.h(p3);
        if (if-eqz(gp0.h(..))) goto L_7e;
      L_7e:
      L_80:
      L_81:
        if (if-ne(1024, 1170)) goto L_97;
        p4.F();
        if (if-nez(gp0.F(..))) goto L_8e;
      L_8e:
        p4.Y();
      L_94:
      L_97:
        p4.a0();
        if (if-eqz(gp0.F(..))) goto L_b4;
        p4.C();
        if (if-eqz(gp0.C(..))) goto L_a6;
      L_a6:
        p4.Y();
        if (if-eqz(p0)) goto L_af;
      L_af:
      L_b4:
        if (if-eqz(p2)) goto L_b9;
      L_b9:
      L_ba:
        if (if-eqz(v6)) goto L_bd;
      L_bd:
        if (if-eqz(p1)) goto L_d9;
        ls2.z(p4);
        InternalCustomerCenterKt.getCustomerCenterViewModel(ls2.z(..), 0, 0, 0, p4, v11, 12);
      L_d2:
      L_d9:
      L_db:
        0.r();
        0.j(gl0.a);
        ls2.z(0);
        Boolean.valueOf(ls2.z(..));
        0.e0(392046750);
        if (if-le(392046750, 256)) goto L_105;
        0.h(InternalCustomerCenterKt.getCustomerCenterViewModel(..));
        if (if-nez(gp0.h(..))) goto L_102;
      L_102:
      L_105:
        if (if-ne(12, 256)) goto L_10e;
      L_10b:
      L_10e:
      L_10f:
        0.f(gp0.j(..));
        0.g(ls2.z(..));
        0.Q();
        if (if-nez(0)) goto L_125;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_12d;
      L_125:
        new InternalCustomerCenterKt$InternalCustomerCenter$1$1(InternalCustomerCenterKt.getCustomerCenterViewModel(..), gp0.j(..), ls2.z(..), 0);
        0.o0(new InternalCustomerCenterKt$InternalCustomerCenter$1$1(..));
      L_12d:
        0.q(0);
        tj1.f(gp0.j(..), Boolean.valueOf(..), new InternalCustomerCenterKt$InternalCustomerCenter$1$1(..), 0);
        CustomerCenterViewModel.getState();
        a.b(CustomerCenterViewModel.getState(..), 0, 0);
        0.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_152;
        tj1.i(EmptyCoroutineContext.d, 0);
        new a(tj1.i(..));
        0.o0(new a(..));
      L_152:
        0.j(g.b);
        InternalCustomerCenterKt.InternalCustomerCenter$lambda$1(a.b(..));
        Boolean.valueOf(InternalCustomerCenterKt.InternalCustomerCenter$lambda$1(..));
        0.e0(392055540);
        0.f(a.b(..));
        if (if-le(392046750, 256)) goto L_17e;
        0.h(InternalCustomerCenterKt.getCustomerCenterViewModel(..));
        if (if-nez(gp0.h(..))) goto L_182;
      L_17e:
        if (if-ne(0, 256)) goto L_185;
      L_182:
      L_185:
      L_186:
        0.Q();
        if (if-nez(0)) goto L_18f;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_198;
      L_18f:
        new InternalCustomerCenterKt$InternalCustomerCenter$2$1(InternalCustomerCenterKt.getCustomerCenterViewModel(..), a.b(..), 0);
        0.o0(new InternalCustomerCenterKt$InternalCustomerCenter$2$1(..));
      L_198:
        0.q(0);
        tj1.d(0, Boolean.valueOf(..), new InternalCustomerCenterKt$InternalCustomerCenter$2$1(..));
        0.e0(392059989);
        if (if-le(392046750, 256)) goto L_1b3;
        0.h(InternalCustomerCenterKt.getCustomerCenterViewModel(..));
        if (if-nez(gp0.h(..))) goto L_1b7;
      L_1b3:
        if (if-ne(gp0.h(..), 256)) goto L_1ba;
      L_1b7:
      L_1ba:
      L_1bb:
        0.Q();
        if (if-nez(0)) goto L_1c3;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1cc;
      L_1c3:
        new InternalCustomerCenterKt$InternalCustomerCenter$3$1(InternalCustomerCenterKt.getCustomerCenterViewModel(..), 0);
        0.o0(new InternalCustomerCenterKt$InternalCustomerCenter$3$1(..));
      L_1cc:
        0.q(0);
        tj1.d(0, Unit.a, new InternalCustomerCenterKt$InternalCustomerCenter$3$1(..));
        0.j(oh3.a);
        ContextExtensionsKt.getActivity(gp0.j(..));
        0.e0(392084262);
        if (if-le(392046750, 256)) goto L_1f1;
        0.h(InternalCustomerCenterKt.getCustomerCenterViewModel(..));
        if (if-nez(gp0.h(..))) goto L_1f5;
      L_1f1:
        if (if-ne(gp0.h(..), 256)) goto L_1f8;
      L_1f5:
      L_1f8:
      L_1f9:
        0.h(ContextExtensionsKt.getActivity(..));
        0.h(gp0.j(..));
        0.Q();
        if (if-nez(0)) goto L_20b;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_213;
      L_20b:
        new InternalCustomerCenterKt$InternalCustomerCenter$4$1(gp0.j(..), InternalCustomerCenterKt.getCustomerCenterViewModel(..), ContextExtensionsKt.getActivity(..));
        0.o0(new InternalCustomerCenterKt$InternalCustomerCenter$4$1(..));
      L_213:
        0.q(0);
        tj1.b(gp0.j(..), new InternalCustomerCenterKt$InternalCustomerCenter$4$1(..), 0);
        0.e0(392105865);
        if (if-le(392046750, 256)) goto L_22c;
        0.h(InternalCustomerCenterKt.getCustomerCenterViewModel(..));
        if (if-nez(gp0.h(..))) goto L_230;
      L_22c:
        if (if-ne(gp0.h(..), 256)) goto L_233;
      L_230:
      L_233:
      L_234:
        0.h(gp0.j(..));
        if (if-ne(gp0.h(..), 2048)) goto L_242;
      L_242:
      L_243:
        0.Q();
        if (if-nez(0)) goto L_24c;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_254;
      L_24c:
        new InternalCustomerCenterKt$InternalCustomerCenter$5$1(InternalCustomerCenterKt.getCustomerCenterViewModel(..), gp0.j(..), p3);
        0.o0(new InternalCustomerCenterKt$InternalCustomerCenter$5$1(..));
      L_254:
        0.q(0);
        u26.a(0, 0, new InternalCustomerCenterKt$InternalCustomerCenter$5$1(..), 0, 1);
        CustomerCenterViewModel.getActionError();
        zt5.getValue();
        0.e0(392109318);
        if (if-nez(zt5.getValue(..))) goto L_273;
      L_273:
        0.e0(1614414492);
        if (if-le(392046750, 256)) goto L_283;
        0.h(InternalCustomerCenterKt.getCustomerCenterViewModel(..));
        if (if-nez(gp0.h(..))) goto L_287;
      L_283:
        if (if-ne(1, 256)) goto L_289;
      L_287:
      L_289:
      L_28a:
        0.Q();
        if (if-nez(0)) goto L_292;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_29a;
      L_292:
        new InternalCustomerCenterKt$InternalCustomerCenter$6$1$1(InternalCustomerCenterKt.getCustomerCenterViewModel(..));
        0.o0(new InternalCustomerCenterKt$InternalCustomerCenter$6$1$1(..));
      L_29a:
        0.q(0);
        zt5.getValue(..).getMessage();
        ErrorDialogKt.ErrorDialog(new InternalCustomerCenterKt$InternalCustomerCenter$6$1$1(..), PurchasesError.getMessage(..), 0, 0);
      L_2a9:
        0.q(0);
        InternalCustomerCenterKt.InternalCustomerCenter$lambda$1(a.b(..));
        0.e0(392118215);
        if (if-le(392046750, 256)) goto L_2c0;
        0.h(InternalCustomerCenterKt.getCustomerCenterViewModel(..));
        if (if-nez(gp0.h(..))) goto L_2c4;
      L_2c0:
        if (if-ne(gp0.h(..), 256)) goto L_2c6;
      L_2c4:
      L_2c6:
      L_2c7:
        0.h(gp0.j(..));
        0.h(d);
        if (if-ne(gp0.h(..), 2048)) goto L_2d7;
      L_2d7:
      L_2d8:
        0.Q();
        if (if-nez(gp0.h(..))) goto L_2e1;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_2e9;
      L_2e1:
        new InternalCustomerCenterKt$InternalCustomerCenter$7$1(InternalCustomerCenterKt.getCustomerCenterViewModel(..), gp0.j(..), d, p3);
        0.o0(new InternalCustomerCenterKt$InternalCustomerCenter$7$1(..));
      L_2e9:
        0.q(0);
        InternalCustomerCenterKt.InternalCustomerCenter(InternalCustomerCenterKt.InternalCustomerCenter$lambda$1(..), p1, new InternalCustomerCenterKt$InternalCustomerCenter$7$1(..), 0, p2, 0);
      L_300:
        p2.u();
        if (if-eqz(gp0.u(..))) goto L_30f;
        new InternalCustomerCenterKt$InternalCustomerCenter$8(p1, 0, InternalCustomerCenterKt.getCustomerCenterViewModel(..), p3, p5, p6);
        d = new InternalCustomerCenterKt$InternalCustomerCenter$8(..);
      L_30f:
        return;
    }

    private static final void InternalCustomerCenter(CustomerCenterState p0, av3 p1, Function1 p2, yo0 p3, int p4, int p5) {
        p3.g0(-456940664);
        if (if-eqz(-456940664)) goto L_10;
      L_10:
        if (if-nez(-456940664)) goto L_1f;
        p3.f(p0);
        if (if-eqz(gp0.f(..))) goto L_1c;
      L_1c:
      L_1d:
      L_1f:
      L_20:
        if (if-eqz(v2)) goto L_27;
      L_27:
        if (if-nez(v3)) goto L_37;
        p3.f(p1);
        if (if-eqz(gp0.f(..))) goto L_34;
      L_34:
      L_36:
      L_37:
        if (if-eqz(16)) goto L_3e;
      L_3e:
        if (if-nez(16)) goto L_4e;
        p3.h(p2);
        if (if-eqz(gp0.h(..))) goto L_4b;
      L_4b:
      L_4d:
      L_4e:
        if (if-ne(128, 146)) goto L_61;
        p3.F();
        if (if-nez(gp0.F(..))) goto L_5b;
      L_5b:
        p3.Y();
      L_61:
        if (if-eqz(p1)) goto L_66;
      L_66:
      L_67:
        InternalCustomerCenterKt.createColorScheme(p0, p3, p4);
        InternalCustomerCenterKt.createScaffoldState(p0, p3, p4);
        ScaffoldConfigData.component1();
        ScaffoldConfigData.component2();
        ScaffoldConfigData.component3();
        new InternalCustomerCenterKt$InternalCustomerCenter$9(p1, ScaffoldConfigData.component1(..), ScaffoldConfigData.component3(..), ScaffoldConfigData.component2(..), p2, p0);
        i13.E(252597340, new InternalCustomerCenterKt$InternalCustomerCenter$9(..), p3);
        dn3.b(InternalCustomerCenterKt.createColorScheme(..), 0, 0, i13.E(..), p3, 3072, 6);
      L_98:
        p3.u();
        if (if-eqz(gp0.u(..))) goto L_a9;
        new InternalCustomerCenterKt$InternalCustomerCenter$10(p0, p1, p2, p4, p5);
        d = new InternalCustomerCenterKt$InternalCustomerCenter$10(..);
      L_a9:
        return;
    }

    private static final CustomerCenterState InternalCustomerCenter$lambda$1(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final void MainScreenContent(CustomerCenterState$Success p0, Function1 p1, yo0 p2, int p3) {
        p2.g0(-622947142);
        if (if-nez(-622947142)) goto L_1f;
        p2.h(p0);
        if (if-eqz(gp0.h(..))) goto L_1c;
      L_1c:
      L_1d:
      L_1f:
      L_20:
        if (if-nez(v2)) goto L_31;
        p2.h(p1);
        if (if-eqz(gp0.h(..))) goto L_2e;
      L_2e:
      L_30:
      L_31:
        if (if-ne(16, 18)) goto L_43;
        p2.F();
        if (if-nez(gp0.F(..))) goto L_3e;
      L_3e:
        p2.Y();
      L_43:
        p0.getCustomerCenterConfigData();
        p0.getPurchases();
        Collection.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_cb;
        p2.e0(387234953);
        CustomerCenterConfigData.getManagementScreen();
        if (if-nez(CustomerCenterConfigData.getManagementScreen(..))) goto L_60;
      L_60:
        p0.getMainScreenPaths();
        CustomerCenterConfigData.getSupport();
        CustomerCenterConfigData$Support.getEmail();
        p0.getVirtualCurrencies();
        CustomerCenterConfigData.getAppearance();
        CustomerCenterConfigData.getLocalization();
        CustomerCenterConfigData.getSupport();
        CustomerCenterConfigData$Support.getSupportTickets();
        p2.e0(684114534);
        p2.h(p0);
        if (if-ne(v6, 32)) goto L_95;
      L_95:
      L_96:
        p2.Q();
        if (if-nez(0)) goto L_a1;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_a9;
      L_a1:
        new InternalCustomerCenterKt$MainScreenContent$1$1$1(p0, p1);
        p2.o0(new InternalCustomerCenterKt$MainScreenContent$1$1$1(..));
      L_a9:
        p2.q(0);
        p0.getPurchases();
        RelevantPurchasesListViewKt.RelevantPurchasesListView(CustomerCenterState$Success.getMainScreenPaths(..), CustomerCenterConfigData$Support.getEmail(..), CustomerCenterState$Success.getVirtualCurrencies(..), CustomerCenterConfigData.getAppearance(..), CustomerCenterConfigData.getLocalization(..), CustomerCenterConfigData$Support.getSupportTickets(..), new InternalCustomerCenterKt$MainScreenContent$1$1$1(..), p1, 0, CustomerCenterState$Success.getPurchases(..), p2, p3, 256);
      L_c5:
        p2.q(0);
      L_cb:
        p2.e0(388207578);
        CustomerCenterConfigData.getNoActiveScreen();
        if (if-nez(CustomerCenterConfigData.getNoActiveScreen(..))) goto L_de;
      L_de:
        CustomerCenterConfigData.getSupport();
        CustomerCenterConfigData$Support.getEmail();
        CustomerCenterConfigData.getAppearance();
        CustomerCenterConfigData.getLocalization();
        CustomerCenterConfigData.getSupport();
        CustomerCenterConfigData$Support.getSupportTickets();
        p0.getNoActiveScreenOffering();
        p0.getVirtualCurrencies();
        NoActiveUserManagementViewKt.NoActiveUserManagementView(CustomerCenterConfigData.getNoActiveScreen(..), CustomerCenterConfigData$Support.getEmail(..), CustomerCenterConfigData.getAppearance(..), CustomerCenterConfigData.getLocalization(..), CustomerCenterConfigData$Support.getSupportTickets(..), CustomerCenterState$Success.getNoActiveScreenOffering(..), CustomerCenterState$Success.getVirtualCurrencies(..), p1, p2, CustomerCenterState$Success.getPurchases(..), 0);
      L_10b:
        p2.q(0);
      L_10e:
        p2.u();
        if (if-eqz(gp0.u(..))) goto L_11b;
        new InternalCustomerCenterKt$MainScreenContent$5(p0, p1, p3);
        d = new InternalCustomerCenterKt$MainScreenContent$5(..);
      L_11b:
        return;
    }

    public static final void access$CustomerCenterLoaded(CustomerCenterState$Success p0, Function1 p1, yo0 p2, int p3) {
        InternalCustomerCenterKt.CustomerCenterLoaded(p0, p1, p2, p3);
        return;
    }

    public static final Function1 access$CustomerCenterLoaded$lambda$13(zt5 p0) {
        InternalCustomerCenterKt.CustomerCenterLoaded$lambda$13(p0);
        return InternalCustomerCenterKt.CustomerCenterLoaded$lambda$13(..);
    }

    public static final String access$CustomerCenterLoaded$lambda$14(zt5 p0) {
        InternalCustomerCenterKt.CustomerCenterLoaded$lambda$14(p0);
        return InternalCustomerCenterKt.CustomerCenterLoaded$lambda$14(..);
    }

    public static final float access$CustomerCenterLoaded$lambda$16(zt5 p0) {
        InternalCustomerCenterKt.CustomerCenterLoaded$lambda$16(p0);
        return InternalCustomerCenterKt.CustomerCenterLoaded$lambda$16(..);
    }

    public static final void access$CustomerCenterNavHost(CustomerCenterDestination p0, CustomerCenterState$Success p1, Function1 p2, av3 p3, yo0 p4, int p5, int p6) {
        InternalCustomerCenterKt.CustomerCenterNavHost(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final void access$CustomerCenterNavigationIcon(CustomerCenterState$NavigationButtonType p0, Function1 p1, yo0 p2, int p3) {
        InternalCustomerCenterKt.CustomerCenterNavigationIcon(p0, p1, p2, p3);
        return;
    }

    public static final void access$CustomerCenterScaffold(Function1 p0, CustomerCenterScaffoldConfig p1, av3 p2, Function2 p3, yo0 p4, int p5, int p6) {
        InternalCustomerCenterKt.CustomerCenterScaffold(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final void access$CustomerCenterTopBar(CustomerCenterScaffoldConfig p0, xa6 p1, Function1 p2, yo0 p3, int p4) {
        InternalCustomerCenterKt.CustomerCenterTopBar(p0, p1, p2, p3, p4);
        return;
    }

    public static final void access$InternalCustomerCenter(CustomerCenterState p0, av3 p1, Function1 p2, yo0 p3, int p4, int p5) {
        InternalCustomerCenterKt.InternalCustomerCenter(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final CustomerCenterState access$InternalCustomerCenter$lambda$1(zt5 p0) {
        InternalCustomerCenterKt.InternalCustomerCenter$lambda$1(p0);
        return InternalCustomerCenterKt.InternalCustomerCenter$lambda$1(..);
    }

    public static final void access$MainScreenContent(CustomerCenterState$Success p0, Function1 p1, yo0 p2, int p3) {
        InternalCustomerCenterKt.MainScreenContent(p0, p1, p2, p3);
        return;
    }

    private static final fl0 createColorScheme(CustomerCenterState p0, yo0 p1, int p2) {
        p1.e0(352157510);
        ls2.z(p1);
        p1.j(gl0.a);
        p1.e0(636383891);
        if (if-le(636383891, 4)) goto L_2b;
        p1.f(p0);
        if (if-nez(gp0.f(..))) goto L_2f;
      L_2b:
        if (if-ne(gp0.f(..), 4)) goto L_31;
      L_2f:
      L_31:
      L_32:
        p1.g(ls2.z(..));
        p1.f(gp0.j(..));
        p1.Q();
        if (if-nez(0)) goto L_46;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_13a;
      L_46:
        if (if-eqz(xo0.a)) goto L_136;
        p0.getCustomerCenterConfigData();
        CustomerCenterConfigData.getAppearance();
        CustomerCenterConfigDataExtensionsKt.getColorForTheme(CustomerCenterConfigData.getAppearance(..), ls2.z(..), InternalCustomerCenterKt$createColorScheme$1$accentColor$1.INSTANCE);
        p0.getCurrentDestination();
        if (if-eqz(CustomerCenterState$Success.getCurrentDestination(..))) goto L_69;
        CustomerCenterConfigDataExtensionsKt.getColorForTheme(CustomerCenterConfigData.getAppearance(..), ls2.z(..), InternalCustomerCenterKt$createColorScheme$1$backgroundColor$1.INSTANCE);
      L_69:
      L_6a:
        if (if-eqz(CustomerCenterConfigDataExtensionsKt.getColorForTheme(..))) goto L_70;
      L_6e:
      L_70:
      L_73:
        if (if-eqz(0)) goto L_7a;
      L_77:
      L_7a:
      L_7d:
        new fl0(a, v10, b, v12, c, v14, d, v16, e, v18, f, v20, g, v22, h);
      L_136:
        p1.o0(new fl0(..));
      L_13a:
        p1.q(0);
        p1.q(0);
        return new fl0(..);
    }

    private static final ScaffoldConfigData createScaffoldState(CustomerCenterState p0, yo0 p1, int p2) {
        p1.e0(953700373);
        p1.e0(2044243650);
        if (if-le(2044243650, 4)) goto L_1d;
        p1.f(p0);
        if (if-nez(gp0.f(..))) goto L_21;
      L_1d:
        if (if-ne(p2, 4)) goto L_23;
      L_21:
      L_23:
      L_24:
        p1.Q();
        if (if-nez(0)) goto L_2e;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_64;
      L_2e:
        if (if-eqz(xo0.a)) goto L_58;
        p0.getNavigationState();
        CustomerCenterNavigationState.getCurrentDestination();
        CustomerCenterDestination.getTitle();
        p0.getNavigationButtonType();
        p0.getCurrentDestination();
        if (if-eqz(CustomerCenterState$Success.getCurrentDestination(..))) goto L_50;
        if (if-eqz(CustomerCenterDestination.getTitle(..))) goto L_50;
      L_50:
      L_51:
        new ScaffoldConfigData(CustomerCenterDestination.getTitle(..), CustomerCenterState.getNavigationButtonType(..), 0);
      L_58:
        new ScaffoldConfigData(0, CustomerCenterState$NavigationButtonType.CLOSE, 0);
      L_61:
        p1.o0(new ScaffoldConfigData(..));
      L_64:
        p1.q(0);
        p1.q(0);
        return new ScaffoldConfigData(..);
    }

    private static final CustomerCenterViewModel getCustomerCenterViewModel(boolean p0, CustomerCenterListener p1, PurchasesType p2, CustomerCenterViewModel p3, yo0 p4, int p5, int p6) {
        p4.e0(1278114306);
        if (if-eqz(1278114306)) goto L_f;
      L_f:
        if (if-eqz(1278114306)) goto L_19;
        new PurchasesImpl(0, 1, 0);
      L_19:
        if (if-eqz(1)) goto L_61;
        p4.j(gl0.a);
        new CustomerCenterViewModelFactory(new PurchasesImpl(..), gp0.j(..), p0, 0);
        p4.f0(1729797275);
        uh3.a(p4);
        if (if-eqz(uh3.a(..))) goto L_5b;
        if (if-eqz(1729797275)) goto L_44;
        uh3.a(..).getDefaultViewModelCreationExtras();
      L_42:
      L_44:
      L_47:
        f35.a.getOrCreateKotlinClass(CustomerCenterViewModelImpl.class);
        qc4.A(g35.getOrCreateKotlinClass(..), uh3.a(..), 0, new CustomerCenterViewModelFactory(..), ib2.getDefaultViewModelCreationExtras(..), p4);
        p4.q(0);
      L_5b:
        ra0.p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        return 0;
      L_61:
        p4.q(0);
        return qc4.A(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.ScaffoldConfigData
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class ScaffoldConfigData {
    private final CustomerCenterState$NavigationButtonType navigationButtonType;
    private final boolean shouldUseLargeTopBar;
    private final String title;

    public ScaffoldConfigData(String p0, CustomerCenterState$NavigationButtonType p1, boolean p2) {
        p1.getClass();
        new Object();
        title = p0;
        navigationButtonType = p1;
        shouldUseLargeTopBar = p2;
        return;
    }

    public static ScaffoldConfigData copy$default(ScaffoldConfigData p0, String p1, CustomerCenterState$NavigationButtonType p2, boolean p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(title, navigationButtonType, shouldUseLargeTopBar);
        return ScaffoldConfigData.copy(..);
    }

    public final String component1() {
        return title;
    }

    public final CustomerCenterState$NavigationButtonType component2() {
        return navigationButtonType;
    }

    public final boolean component3() {
        return shouldUseLargeTopBar;
    }

    public final ScaffoldConfigData copy(String p0, CustomerCenterState$NavigationButtonType p1, boolean p2) {
        p1.getClass();
        new ScaffoldConfigData(p0, p1, p2);
        return new ScaffoldConfigData(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(title, title);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(navigationButtonType, navigationButtonType)) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(shouldUseLargeTopBar, shouldUseLargeTopBar)) goto L_25;
        return 0;
      L_25:
        return 1;
    }

    public final CustomerCenterState$NavigationButtonType getNavigationButtonType() {
        return navigationButtonType;
    }

    public final boolean getShouldUseLargeTopBar() {
        return shouldUseLargeTopBar;
    }

    public final String getTitle() {
        return title;
    }

    public int hashCode() {
        if (if-nez(title)) goto L_6;
      L_6:
        0.hashCode();
      L_a:
        navigationButtonType.hashCode();
        Boolean.hashCode(shouldUseLargeTopBar);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ScaffoldConfigData(title=");
        new StringBuilder(..).append(title);
        new StringBuilder(..).append(", navigationButtonType=");
        new StringBuilder(..).append(navigationButtonType);
        new StringBuilder(..).append(", shouldUseLargeTopBar=");
        sx2.s(new StringBuilder(..), shouldUseLargeTopBar, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.ScreenOfferingExtensionsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

public final class ScreenOfferingExtensionsKt {
    public static final String resolveButtonText(CustomerCenterConfigData$Screen p0, CustomerCenterConfigData$Localization p1) {
        p0.getClass();
        p1.getClass();
        p0.getOffering();
        if (if-eqz(CustomerCenterConfigData$Screen.getOffering(..))) goto L_14;
        CustomerCenterConfigData$ScreenOffering.getButtonText();
        if (if-nez(CustomerCenterConfigData$ScreenOffering.getButtonText(..))) goto L_13;
      L_13:
        return CustomerCenterConfigData$ScreenOffering.getButtonText(..);
      L_14:
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.BUY_SUBSCRIPTION);
        return CustomerCenterConfigData$Localization.commonLocalizedString(..);
    }

    public static final Object resolveOfferingSuspend(CustomerCenterConfigData$Screen p0, PurchasesType p1, nv0 p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new ScreenOfferingExtensionsKt$resolveOfferingSuspend$1(p2);
      L_18:
        if (if-eqz(label)) goto L_32;
        if (if-ne(label, 1)) goto L_2c;
        b.b(result);
      L_2c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_32:
        b.b(result);
        CustomerCenterConfigData$Screen.getOffering();
        if (if-nez(CustomerCenterConfigData$Screen.getOffering(..))) goto L_3c;
        return 0;
      L_3c:
        L$0 = CustomerCenterConfigData$Screen.getOffering(..);
        label = 1;
        p1.awaitOfferings(new ScreenOfferingExtensionsKt$resolveOfferingSuspend$1(..));
        if (if-ne(PurchasesType.awaitOfferings(..), CoroutineSingletons.d)) goto L_47;
        return CoroutineSingletons.d;
      L_47:
        CustomerCenterConfigData$ScreenOffering.getType();
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_70;
        if (if-ne(Enum.ordinal(..), 2)) goto L_6c;
        CustomerCenterConfigData$ScreenOffering.getOfferingId();
        if (if-eqz(CustomerCenterConfigData$ScreenOffering.getOfferingId(..))) goto L_6b;
        PurchasesType.awaitOfferings(..).getAll();
        Offerings.getAll(..).get(CustomerCenterConfigData$ScreenOffering.getOfferingId(..));
        return Map.get(..);
      L_6b:
        return 0;
      L_6c:
        ra0.d();
        return 0;
      L_70:
        PurchasesType.awaitOfferings(..).getCurrent();
        return Offerings.getCurrent(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.ShowCustomerCenter
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

public final class ShowCustomerCenter extends g8 {
    public static final int $stable;

    public ShowCustomerCenter() {
        new Object();
        return;
    }

    public Intent createIntent(Context p0, Object p1) {
        ShowCustomerCenter.createIntent(p0, p1);
        return ShowCustomerCenter.createIntent(..);
    }

    public Intent createIntent(Context p0, Unit p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterActivity.Companion.createIntent$revenuecatui_defaultsRelease(p0);
        return CustomerCenterActivity$Companion.createIntent$revenuecatui_defaultsRelease(..);
    }

    public Object parseResult(int p0, Intent p1) {
        ShowCustomerCenter.parseResult(p0, p1);
        return Unit.a;
    }

    public void parseResult(int p0, Intent p1) {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.AppClass_610 (orig: a)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.ui.revenuecatui.customercenter.AppClass_610
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

public final class AppClass_610 /* orig: a */ {
    public CustomerCenterViewModel d;
    public Activity e;

    public final void e(ec3 p0, Lifecycle$Event p1) {
        InternalCustomerCenterKt$InternalCustomerCenter$4$1.a(d, e, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.CustomerCenterActivity$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

public final class CustomerCenterActivity$Companion {
    private CustomerCenterActivity$Companion() {
        new Object();
        return;
    }

    public CustomerCenterActivity$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterActivity$Companion();
        return;
    }

    public final Intent createIntent$revenuecatui_defaultsRelease(Context p0) {
        p0.getClass();
        new Intent(p0, CustomerCenterActivity.class);
        new Intent(..).putExtra("was_launched_through_sdk", 1);
        return new Intent(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.CustomerCenterActivity$onCreate$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class CustomerCenterActivity$onCreate$1 extends Lambda {
    final CustomerCenterActivity this$0;

    public CustomerCenterActivity$onCreate$1(CustomerCenterActivity p0) {
        this$0 = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CustomerCenterActivity$onCreate$1.invoke(p0, Number.intValue(..));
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
        ls2.z(p0);
        if (if-eqz(ls2.z(..))) goto L_2c;
        gl0.c(0L, v1, 0L, v3, 0L, v5, 0L, v7, 0L, v9, 0L, v11, -1);
      L_2a:
      L_2c:
        gl0.g(gl0.c(..), v1, 0L, v3, 0L, v5, 0L, v7, 0L, v9, 0L, v11, -1);
      L_31:
        new CustomerCenterActivity$onCreate$1$1(this$0);
        i13.E(1428363188, new CustomerCenterActivity$onCreate$1$1(..), p0);
        dn3.b(gl0.c(..), 0, 0, i13.E(..), p0, 3072, 6);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.CustomerCenterActivity$onCreate$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class CustomerCenterActivity$onCreate$1$1 extends Lambda {
    final CustomerCenterActivity this$0;

    public CustomerCenterActivity$onCreate$1$1(CustomerCenterActivity p0) {
        this$0 = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CustomerCenterActivity$onCreate$1$1.invoke(p0, Number.intValue(..));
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
        p0.e0(1948489528);
        p0.f(this$0);
        p0.Q();
        if (if-nez(gp0.f(..))) goto L_30;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_38;
      L_30:
        new CustomerCenterActivity$onCreate$1$1$1$1(this$0);
        p0.o0(new CustomerCenterActivity$onCreate$1$1$1$1(..));
      L_38:
        p0.q(0);
        CustomerCenterKt.CustomerCenter(b.c, 0, new CustomerCenterActivity$onCreate$1$1$1$1(..), p0, 6, 2);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.CustomerCenterActivity$onCreate$1$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class CustomerCenterActivity$onCreate$1$1$1$1 extends Lambda {
    final CustomerCenterActivity this$0;

    public CustomerCenterActivity$onCreate$1$1$1$1(CustomerCenterActivity p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CustomerCenterActivity$onCreate$1$1$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        this$0.setResult(-1);
        this$0.finish();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.CustomerCenterConstants$Card
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

public final class CustomerCenterConstants$Card {
    public static final int $stable = 0;
    private static final float BADGE_CORNER_SIZE = 0.0f;
    private static final float BADGE_HORIZONTAL_PADDING = 0.0f;
    private static final float BADGE_VERTICAL_PADDING = 0.0f;
    private static final float CARD_PADDING = 0.0f;
    public static final long COLOR_BADGE_ACTIVE = 2568082563L;
    public static final int COLOR_BADGE_CANCELLED = 871519323;
    public static final int COLOR_BADGE_EXPIRED = 438115104;
    public static final int COLOR_BADGE_FREE_TRIAL = 1542834780;
    public static final CustomerCenterConstants$Card INSTANCE = null;
    public static final float LIFETIME_BORDER_ALPHA = 0.29f;
    private static final float MIDDLE_CORNER_SIZE;
    private static final float ROUNDED_CORNER_SIZE;
    private static final float TITLE_ROW_BOTTOM_PADDING;

    static <clinit>() {
        new CustomerCenterConstants$Card();
        INSTANCE = new CustomerCenterConstants$Card(..);
        ROUNDED_CORNER_SIZE = 24.0f;
        MIDDLE_CORNER_SIZE = 4.0f;
        BADGE_CORNER_SIZE = 4.0f;
        CARD_PADDING = 24.0f;
        TITLE_ROW_BOTTOM_PADDING = 4.0f;
        BADGE_HORIZONTAL_PADDING = 8.0f;
        BADGE_VERTICAL_PADDING = 2.0f;
        return;
    }

    private CustomerCenterConstants$Card() {
        new Object();
        return;
    }

    public final float getBADGE_CORNER_SIZE-D9Ej5fM() {
        return CustomerCenterConstants$Card.BADGE_CORNER_SIZE;
    }

    public final float getBADGE_HORIZONTAL_PADDING-D9Ej5fM() {
        return CustomerCenterConstants$Card.BADGE_HORIZONTAL_PADDING;
    }

    public final float getBADGE_VERTICAL_PADDING-D9Ej5fM() {
        return CustomerCenterConstants$Card.BADGE_VERTICAL_PADDING;
    }

    public final float getCARD_PADDING-D9Ej5fM() {
        return CustomerCenterConstants$Card.CARD_PADDING;
    }

    public final float getMIDDLE_CORNER_SIZE-D9Ej5fM() {
        return CustomerCenterConstants$Card.MIDDLE_CORNER_SIZE;
    }

    public final float getROUNDED_CORNER_SIZE-D9Ej5fM() {
        return CustomerCenterConstants$Card.ROUNDED_CORNER_SIZE;
    }

    public final float getTITLE_ROW_BOTTOM_PADDING-D9Ej5fM() {
        return CustomerCenterConstants$Card.TITLE_ROW_BOTTOM_PADDING;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.CustomerCenterConstants$Layout
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

public final class CustomerCenterConstants$Layout {
    public static final int $stable;
    private static final float BUTTONS_BOTTOM_PADDING;
    private static final float BUTTONS_SPACING;
    private static final float BUTTONS_TOP_PADDING;
    private static final float HORIZONTAL_PADDING;
    public static final CustomerCenterConstants$Layout INSTANCE;
    private static final float ITEMS_SPACING;
    private static final float SECTION_SPACING;
    private static final float SECTION_TITLE_BOTTOM_PADDING;
    private static final float TOP_PADDING_AFTER_TOP_BAR;

    static <clinit>() {
        new CustomerCenterConstants$Layout();
        INSTANCE = new CustomerCenterConstants$Layout(..);
        TOP_PADDING_AFTER_TOP_BAR = 8.0f;
        HORIZONTAL_PADDING = 16.0f;
        ITEMS_SPACING = 2.0f;
        SECTION_SPACING = 24.0f;
        SECTION_TITLE_BOTTOM_PADDING = 8.0f;
        BUTTONS_TOP_PADDING = 24.0f;
        BUTTONS_BOTTOM_PADDING = 24.0f;
        BUTTONS_SPACING = 12.0f;
        return;
    }

    private CustomerCenterConstants$Layout() {
        new Object();
        return;
    }

    public final float getBUTTONS_BOTTOM_PADDING-D9Ej5fM() {
        return CustomerCenterConstants$Layout.BUTTONS_BOTTOM_PADDING;
    }

    public final float getBUTTONS_SPACING-D9Ej5fM() {
        return CustomerCenterConstants$Layout.BUTTONS_SPACING;
    }

    public final float getBUTTONS_TOP_PADDING-D9Ej5fM() {
        return CustomerCenterConstants$Layout.BUTTONS_TOP_PADDING;
    }

    public final float getHORIZONTAL_PADDING-D9Ej5fM() {
        return CustomerCenterConstants$Layout.HORIZONTAL_PADDING;
    }

    public final float getITEMS_SPACING-D9Ej5fM() {
        return CustomerCenterConstants$Layout.ITEMS_SPACING;
    }

    public final float getSECTION_SPACING-D9Ej5fM() {
        return CustomerCenterConstants$Layout.SECTION_SPACING;
    }

    public final float getSECTION_TITLE_BOTTOM_PADDING-D9Ej5fM() {
        return CustomerCenterConstants$Layout.SECTION_TITLE_BOTTOM_PADDING;
    }

    public final float getTOP_PADDING_AFTER_TOP_BAR-D9Ej5fM() {
        return CustomerCenterConstants$Layout.TOP_PADDING_AFTER_TOP_BAR;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.CustomerCenterConstants$Management
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

public final class CustomerCenterConstants$Management {
    public static final int $stable = 0;
    public static final String AMAZON_MANAGEMENT_URL = "amzn://apps/library/subscriptions";
    public static final CustomerCenterConstants$Management INSTANCE = null;
    public static final String MANAGEMENT_URL = "https://play.google.com/store/account/subscriptions";

    static <clinit>() {
        new CustomerCenterConstants$Management();
        INSTANCE = new CustomerCenterConstants$Management(..);
        return;
    }

    private CustomerCenterConstants$Management() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.CustomerCenterKt$CustomerCenter$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class CustomerCenterKt$CustomerCenter$1 extends Lambda {
    final av3 $modifier;
    final Function0 $onDismiss;
    final CustomerCenterOptions $options;

    public CustomerCenterKt$CustomerCenter$1(av3 p0, CustomerCenterOptions p1, Function0 p2) {
        $modifier = p0;
        $options = p1;
        $onDismiss = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CustomerCenterKt$CustomerCenter$1.invoke(p0, Number.intValue(..));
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
        $options.getListener$revenuecatui_defaultsRelease();
        InternalCustomerCenterKt.InternalCustomerCenter($modifier, CustomerCenterOptions.getListener$revenuecatui_defaultsRelease(..), 0, $onDismiss, p0, 0, 4);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.CustomerCenterKt$CustomerCenter$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class CustomerCenterKt$CustomerCenter$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final av3 $modifier;
    final Function0 $onDismiss;
    final CustomerCenterOptions $options;

    public CustomerCenterKt$CustomerCenter$2(av3 p0, CustomerCenterOptions p1, Function0 p2, int p3, int p4) {
        $modifier = p0;
        $options = p1;
        $onDismiss = p2;
        $$changed = p3;
        $$default = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CustomerCenterKt$CustomerCenter$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CustomerCenterKt.CustomerCenter($modifier, $options, $onDismiss, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.CustomerCenterOptions$Builder
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

public final class CustomerCenterOptions$Builder {
    public static final int $stable = 8;
    private CustomerCenterListener listener;

    public CustomerCenterOptions$Builder() {
        new Object();
        return;
    }

    public final CustomerCenterOptions build() {
        new CustomerCenterOptions(this);
        return new CustomerCenterOptions(..);
    }

    public final CustomerCenterListener getListener$revenuecatui_defaultsRelease() {
        return listener;
    }

    public final CustomerCenterOptions$Builder setListener(CustomerCenterListener p0) {
        listener = p0;
        return this;
    }

    public final void setListener$revenuecatui_defaultsRelease(CustomerCenterListener p0) {
        listener = p0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterErrorPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterErrorPreview$1 extends Lambda {
    public static final InternalCustomerCenterKt$CustomerCenterErrorPreview$1 INSTANCE;

    static <clinit>() {
        new InternalCustomerCenterKt$CustomerCenterErrorPreview$1();
        INSTANCE = new InternalCustomerCenterKt$CustomerCenterErrorPreview$1(..);
        return;
    }

    public InternalCustomerCenterKt$CustomerCenterErrorPreview$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        InternalCustomerCenterKt$CustomerCenterErrorPreview$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterAction p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterErrorPreview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterErrorPreview$2 extends Lambda {
    final int $$changed;

    public InternalCustomerCenterKt$CustomerCenterErrorPreview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$CustomerCenterErrorPreview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        InternalCustomerCenterKt.CustomerCenterErrorPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterLoaded$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterLoaded$1$1 extends SuspendLambda {
    final zt5 $latestMessage$delegate;
    final zt5 $latestOnAction$delegate;
    final g0 $snackbarHostState;
    final CustomerCenterState$Success $state;
    int label;

    public InternalCustomerCenterKt$CustomerCenterLoaded$1$1(CustomerCenterState$Success p0, g0 p1, zt5 p2, zt5 p3, nv0 p4) {
        $state = p0;
        $snackbarHostState = p1;
        $latestMessage$delegate = p2;
        $latestOnAction$delegate = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new InternalCustomerCenterKt$CustomerCenterLoaded$1$1($state, $snackbarHostState, $latestMessage$delegate, $latestOnAction$delegate, p1);
        return new InternalCustomerCenterKt$CustomerCenterLoaded$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        InternalCustomerCenterKt$CustomerCenterLoaded$1$1.invoke(p0, p1);
        return InternalCustomerCenterKt$CustomerCenterLoaded$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        InternalCustomerCenterKt$CustomerCenterLoaded$1$1.create(p0, p1);
        InternalCustomerCenterKt$CustomerCenterLoaded$1$1.invokeSuspend(Unit.a);
        return InternalCustomerCenterKt$CustomerCenterLoaded$1$1.invokeSuspend(..);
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
        $state.getShowSupportTicketSuccessSnackbar();
        if (if-eqz(CustomerCenterState$Success.getShowSupportTicketSuccessSnackbar(..))) goto L_3b;
        InternalCustomerCenterKt.access$CustomerCenterLoaded$lambda$14($latestMessage$delegate);
        label = 1;
        g0.b($snackbarHostState, InternalCustomerCenterKt.access$CustomerCenterLoaded$lambda$14(..), 0);
        if (if-ne(g0.b(..), CoroutineSingletons.d)) goto L_30;
        return CoroutineSingletons.d;
      L_30:
        InternalCustomerCenterKt.access$CustomerCenterLoaded$lambda$13($latestOnAction$delegate);
        Function1.invoke(CustomerCenterAction$DismissSupportTicketSuccessSnackbar.INSTANCE);
      L_3b:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterLoaded$2$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterLoaded$2$1$1 extends Lambda {
    final zt5 $contentAlpha$delegate;

    public InternalCustomerCenterKt$CustomerCenterLoaded$2$1$1(zt5 p0) {
        $contentAlpha$delegate = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        InternalCustomerCenterKt$CustomerCenterLoaded$2$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(h92 p0) {
        p0.getClass();
        InternalCustomerCenterKt.access$CustomerCenterLoaded$lambda$16($contentAlpha$delegate);
        p0.c(InternalCustomerCenterKt.access$CustomerCenterLoaded$lambda$16(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterLoaded$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterLoaded$3 extends Lambda {
    final int $$changed;
    final Function1 $onAction;
    final CustomerCenterState$Success $state;

    public InternalCustomerCenterKt$CustomerCenterLoaded$3(CustomerCenterState$Success p0, Function1 p1, int p2) {
        $state = p0;
        $onAction = p1;
        $$changed = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$CustomerCenterLoaded$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        InternalCustomerCenterKt.access$CustomerCenterLoaded($state, $onAction, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterLoadedPreview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterLoadedPreview$2 extends Lambda {
    public static final InternalCustomerCenterKt$CustomerCenterLoadedPreview$2 INSTANCE;

    static <clinit>() {
        new InternalCustomerCenterKt$CustomerCenterLoadedPreview$2();
        INSTANCE = new InternalCustomerCenterKt$CustomerCenterLoadedPreview$2(..);
        return;
    }

    public InternalCustomerCenterKt$CustomerCenterLoadedPreview$2() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        InternalCustomerCenterKt$CustomerCenterLoadedPreview$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterAction p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterLoadedPreview$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterLoadedPreview$3 extends Lambda {
    final int $$changed;

    public InternalCustomerCenterKt$CustomerCenterLoadedPreview$3(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$CustomerCenterLoadedPreview$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        InternalCustomerCenterKt.CustomerCenterLoadedPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterLoadingPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterLoadingPreview$1 extends Lambda {
    public static final InternalCustomerCenterKt$CustomerCenterLoadingPreview$1 INSTANCE;

    static <clinit>() {
        new InternalCustomerCenterKt$CustomerCenterLoadingPreview$1();
        INSTANCE = new InternalCustomerCenterKt$CustomerCenterLoadingPreview$1(..);
        return;
    }

    public InternalCustomerCenterKt$CustomerCenterLoadingPreview$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        InternalCustomerCenterKt$CustomerCenterLoadingPreview$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterAction p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterLoadingPreview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterLoadingPreview$2 extends Lambda {
    final int $$changed;

    public InternalCustomerCenterKt$CustomerCenterLoadingPreview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$CustomerCenterLoadingPreview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        InternalCustomerCenterKt.CustomerCenterLoadingPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterMultiplePurchasesPreview$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterMultiplePurchasesPreview$3 extends Lambda {
    public static final InternalCustomerCenterKt$CustomerCenterMultiplePurchasesPreview$3 INSTANCE;

    static <clinit>() {
        new InternalCustomerCenterKt$CustomerCenterMultiplePurchasesPreview$3();
        INSTANCE = new InternalCustomerCenterKt$CustomerCenterMultiplePurchasesPreview$3(..);
        return;
    }

    public InternalCustomerCenterKt$CustomerCenterMultiplePurchasesPreview$3() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        InternalCustomerCenterKt$CustomerCenterMultiplePurchasesPreview$3.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterAction p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterMultiplePurchasesPreview$4
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterMultiplePurchasesPreview$4 extends Lambda {
    final int $$changed;

    public InternalCustomerCenterKt$CustomerCenterMultiplePurchasesPreview$4(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$CustomerCenterMultiplePurchasesPreview$4.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        InternalCustomerCenterKt.CustomerCenterMultiplePurchasesPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterNavHost$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterNavHost$1$1 extends Lambda {
    final CustomerCenterState$Success $customerCenterState;

    public InternalCustomerCenterKt$CustomerCenterNavHost$1$1(CustomerCenterState$Success p0) {
        $customerCenterState = p0;
        new Lambda(1);
        return;
    }

    public final g invoke(hh p0) {
        p0.getClass();
        p0.b();
        p0.a();
        $customerCenterState.getNavigationState();
        CustomerCenterAnimations.INSTANCE.getTransitionForNavigation(jh.b(..), jh.a(..), CustomerCenterState$Success.getNavigationState(..));
        return CustomerCenterAnimations.getTransitionForNavigation(..);
    }

    public Object invoke(Object p0) {
        InternalCustomerCenterKt$CustomerCenterNavHost$1$1.invoke(p0);
        return InternalCustomerCenterKt$CustomerCenterNavHost$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterNavHost$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterNavHost$2 extends Lambda {
    final CustomerCenterState$Success $customerCenterState;
    final Function1 $onAction;

    public InternalCustomerCenterKt$CustomerCenterNavHost$2(CustomerCenterState$Success p0, Function1 p1) {
        $customerCenterState = p0;
        $onAction = p1;
        new Lambda(4);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2, Object p3) {
        p3.intValue();
        InternalCustomerCenterKt$CustomerCenterNavHost$2.invoke(p0, p1, p2, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(fh p0, CustomerCenterDestination p1, yo0 p2, int p3) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(p0)) goto L_1e;
        p2.e0(1775650687);
        InternalCustomerCenterKt.access$MainScreenContent($customerCenterState, $onAction, p2, 0);
        p2.q(0);
        return;
      L_1e:
        if (if-eqz($customerCenterState)) goto L_37;
        p2.e0(1775865145);
        p1.getData();
        FeedbackSurveyViewKt.FeedbackSurveyView(CustomerCenterDestination$FeedbackSurvey.getData(..), p2, 0);
        p2.q(0);
        return;
      L_37:
        if (if-eqz($customerCenterState)) goto L_c9;
        p2.e0(1776013542);
        p1.getData();
        $customerCenterState.getCustomerCenterConfigData();
        CustomerCenterConfigData.getAppearance();
        $customerCenterState.getCustomerCenterConfigData();
        CustomerCenterConfigData.getLocalization();
        p2.e0(750037078);
        p2.f($onAction);
        p2.Q();
        if (if-nez(gp0.f(..))) goto L_77;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_7f;
      L_77:
        new InternalCustomerCenterKt$CustomerCenterNavHost$2$1$1($onAction);
        p2.o0(new InternalCustomerCenterKt$CustomerCenterNavHost$2$1$1(..));
      L_7f:
        p2.q(0);
        p2.e0(750042794);
        p2.f($onAction);
        if (if-le($onAction, 32)) goto L_9e;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_a2;
      L_9e:
        if (if-ne(gp0.f(..), 32)) goto L_a4;
      L_a2:
      L_a4:
      L_a5:
        p2.Q();
        if (if-nez(gp0.f(..))) goto L_b0;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_b8;
      L_b0:
        new InternalCustomerCenterKt$CustomerCenterNavHost$2$2$1($onAction, p1);
        p2.o0(new InternalCustomerCenterKt$CustomerCenterNavHost$2$2$1(..));
      L_b8:
        p2.q(0);
        PromotionalOfferScreenKt.PromotionalOfferScreen(CustomerCenterDestination$PromotionalOffer.getData(..), CustomerCenterConfigData.getAppearance(..), CustomerCenterConfigData.getLocalization(..), new InternalCustomerCenterKt$CustomerCenterNavHost$2$1$1(..), new InternalCustomerCenterKt$CustomerCenterNavHost$2$2$1(..), 0, p2, 0, 32);
        p2.q(0);
        return;
      L_c9:
        if (if-eqz(gp0.f(..))) goto L_107;
        gp0.e0(1776733331);
        $customerCenterState.getCustomerCenterConfigData();
        CustomerCenterConfigData.getSupport();
        CustomerCenterConfigData$Support.getEmail();
        $customerCenterState.getCustomerCenterConfigData();
        CustomerCenterConfigData.getLocalization();
        p1.getPurchaseInformation();
        $customerCenterState.getDetailScreenPaths();
        SelectedPurchaseDetailViewKt.SelectedPurchaseDetailView(CustomerCenterConfigData$Support.getEmail(..), CustomerCenterConfigData.getLocalization(..), CustomerCenterDestination$SelectedPurchaseDetail.getPurchaseInformation(..), CustomerCenterState$Success.getDetailScreenPaths(..), 0, $onAction, new InternalCustomerCenterKt$CustomerCenterNavHost$2$2$1(..), 0, 16);
        gp0.q(0);
        return;
      L_107:
        if (if-eqz($customerCenterState)) goto L_134;
        gp0.e0(1777251093);
        $customerCenterState.getCustomerCenterConfigData();
        CustomerCenterConfigData.getAppearance();
        $customerCenterState.getCustomerCenterConfigData();
        CustomerCenterConfigData.getLocalization();
        VirtualCurrencyBalancesScreenKt.VirtualCurrencyBalancesScreen(CustomerCenterConfigData.getAppearance(..), CustomerCenterConfigData.getLocalization(..), 0, 0, new InternalCustomerCenterKt$CustomerCenterNavHost$2$2$1(..), 0, 12);
        gp0.q(0);
        return;
      L_134:
        if (if-eqz(CustomerCenterState$Success.getCustomerCenterConfigData(..))) goto L_15e;
        gp0.e0(1777576872);
        p1.getData();
        $customerCenterState.getCustomerCenterConfigData();
        CustomerCenterConfigData.getLocalization();
        CreateSupportTicketViewKt.CreateSupportTicketView(CustomerCenterDestination$CreateSupportTicket.getData(..), CustomerCenterConfigData.getLocalization(..), 0, 0, 0, new InternalCustomerCenterKt$CustomerCenterNavHost$2$2$1(..), 0, 28);
        gp0.q(0);
        return;
      L_15e:
        gp0.e0(1777791485);
        gp0.q(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterNavHost$2$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterNavHost$2$1$1 extends Lambda {
    final Function1 $onAction;

    public InternalCustomerCenterKt$CustomerCenterNavHost$2$1$1(Function1 p0) {
        $onAction = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        InternalCustomerCenterKt$CustomerCenterNavHost$2$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(SubscriptionOption p0) {
        p0.getClass();
        new CustomerCenterAction$PurchasePromotionalOffer(p0);
        $onAction.invoke(new CustomerCenterAction$PurchasePromotionalOffer(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterNavHost$2$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterNavHost$2$2$1 extends Lambda {
    final CustomerCenterDestination $destination;
    final Function1 $onAction;

    public InternalCustomerCenterKt$CustomerCenterNavHost$2$2$1(Function1 p0, CustomerCenterDestination p1) {
        $onAction = p0;
        $destination = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        InternalCustomerCenterKt$CustomerCenterNavHost$2$2$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $destination.getData();
        PromotionalOfferData.getOriginalPath();
        new CustomerCenterAction$DismissPromotionalOffer(PromotionalOfferData.getOriginalPath(..));
        $onAction.invoke(new CustomerCenterAction$DismissPromotionalOffer(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterNavHost$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterNavHost$3$1 extends Lambda {
    final Function1 $onAction;

    public InternalCustomerCenterKt$CustomerCenterNavHost$3$1(Function1 p0) {
        $onAction = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        InternalCustomerCenterKt$CustomerCenterNavHost$3$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $onAction.invoke(CustomerCenterAction$DismissRestoreDialog.INSTANCE);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterNavHost$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterNavHost$4$1 extends Lambda {
    final Function1 $onAction;

    public InternalCustomerCenterKt$CustomerCenterNavHost$4$1(Function1 p0) {
        $onAction = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        InternalCustomerCenterKt$CustomerCenterNavHost$4$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $onAction.invoke(CustomerCenterAction$PerformRestore.INSTANCE);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterNavHost$5$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterNavHost$5$1$1 extends Lambda {
    final String $email;
    final Function1 $onAction;

    public InternalCustomerCenterKt$CustomerCenterNavHost$5$1$1(Function1 p0, String p1) {
        $onAction = p0;
        $email = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        InternalCustomerCenterKt$CustomerCenterNavHost$5$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        new CustomerCenterAction$ContactSupport($email);
        $onAction.invoke(new CustomerCenterAction$ContactSupport(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterNavHost$6
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterNavHost$6 extends Lambda {
    final int $$changed;
    final int $$default;
    final CustomerCenterDestination $currentDestination;
    final CustomerCenterState$Success $customerCenterState;
    final av3 $modifier;
    final Function1 $onAction;

    public InternalCustomerCenterKt$CustomerCenterNavHost$6(CustomerCenterDestination p0, CustomerCenterState$Success p1, Function1 p2, av3 p3, int p4, int p5) {
        $currentDestination = p0;
        $customerCenterState = p1;
        $onAction = p2;
        $modifier = p3;
        $$changed = p4;
        $$default = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$CustomerCenterNavHost$6.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        InternalCustomerCenterKt.access$CustomerCenterNavHost($currentDestination, $customerCenterState, $onAction, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterNavigationIcon$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterNavigationIcon$1$1 extends Lambda {
    final Function1 $onAction;

    public InternalCustomerCenterKt$CustomerCenterNavigationIcon$1$1(Function1 p0) {
        $onAction = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        InternalCustomerCenterKt$CustomerCenterNavigationIcon$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $onAction.invoke(CustomerCenterAction$NavigationButtonPressed.INSTANCE);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterNavigationIcon$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterNavigationIcon$2 extends Lambda {
    final CustomerCenterState$NavigationButtonType $navigationButtonType;

    public InternalCustomerCenterKt$CustomerCenterNavigationIcon$2(CustomerCenterState$NavigationButtonType p0) {
        $navigationButtonType = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$CustomerCenterNavigationIcon$2.invoke(p0, Number.intValue(..));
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
        $navigationButtonType.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_2c;
        if (if-ne(Enum.ordinal(..), 2)) goto L_28;
        CloseKt.getClose();
      L_26:
      L_28:
        ra0.d();
        return;
      L_2c:
        ArrowBackKt.getArrowBack();
      L_31:
        qj2.a(CloseKt.getClose(..), 0, 0, 0L, v4, p0, 48, 12);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterNavigationIcon$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterNavigationIcon$3 extends Lambda {
    final int $$changed;
    final CustomerCenterState$NavigationButtonType $navigationButtonType;
    final Function1 $onAction;

    public InternalCustomerCenterKt$CustomerCenterNavigationIcon$3(CustomerCenterState$NavigationButtonType p0, Function1 p1, int p2) {
        $navigationButtonType = p0;
        $onAction = p1;
        $$changed = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$CustomerCenterNavigationIcon$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        InternalCustomerCenterKt.access$CustomerCenterNavigationIcon($navigationButtonType, $onAction, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterNoActiveScreenPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterNoActiveScreenPreview$1 extends Lambda {
    public static final InternalCustomerCenterKt$CustomerCenterNoActiveScreenPreview$1 INSTANCE;

    static <clinit>() {
        new InternalCustomerCenterKt$CustomerCenterNoActiveScreenPreview$1();
        INSTANCE = new InternalCustomerCenterKt$CustomerCenterNoActiveScreenPreview$1(..);
        return;
    }

    public InternalCustomerCenterKt$CustomerCenterNoActiveScreenPreview$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        InternalCustomerCenterKt$CustomerCenterNoActiveScreenPreview$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterAction p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterNoActiveScreenPreview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterNoActiveScreenPreview$2 extends Lambda {
    final int $$changed;

    public InternalCustomerCenterKt$CustomerCenterNoActiveScreenPreview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$CustomerCenterNoActiveScreenPreview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        InternalCustomerCenterKt.CustomerCenterNoActiveScreenPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterScaffold$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterScaffold$1 extends Lambda {
    public static final InternalCustomerCenterKt$CustomerCenterScaffold$1 INSTANCE;

    static <clinit>() {
        new InternalCustomerCenterKt$CustomerCenterScaffold$1();
        INSTANCE = new InternalCustomerCenterKt$CustomerCenterScaffold$1(..);
        return;
    }

    public InternalCustomerCenterKt$CustomerCenterScaffold$1() {
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, xa6 p1) {
        p0.getClass();
        p1.getClass();
        c.a(p0, e, 0);
        return c.a(..);
    }

    public Object invoke(Object p0, Object p1) {
        InternalCustomerCenterKt$CustomerCenterScaffold$1.invoke(p0, p1);
        return InternalCustomerCenterKt$CustomerCenterScaffold$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterScaffold$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterScaffold$2 extends Lambda {
    final Function1 $onAction;
    final CustomerCenterScaffoldConfig $scaffoldConfig;
    final xa6 $scrollBehavior;

    public InternalCustomerCenterKt$CustomerCenterScaffold$2(CustomerCenterScaffoldConfig p0, xa6 p1, Function1 p2) {
        $scaffoldConfig = p0;
        $scrollBehavior = p1;
        $onAction = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$CustomerCenterScaffold$2.invoke(p0, Number.intValue(..));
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
        InternalCustomerCenterKt.access$CustomerCenterTopBar($scaffoldConfig, $scrollBehavior, $onAction, p0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterScaffold$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterScaffold$3 extends Lambda {
    final Function2 $mainContent;

    public InternalCustomerCenterKt$CustomerCenterScaffold$3(Function2 p0) {
        $mainContent = p0;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        InternalCustomerCenterKt$CustomerCenterScaffold$3.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(cd4 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-nez(v0)) goto L_14;
        p1.f(p0);
        if (if-eqz(gp0.f(..))) goto L_12;
      L_12:
      L_13:
      L_14:
        if (if-ne(p2, 18)) goto L_28;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_24;
      L_24:
        p1.Y();
        return;
      L_28:
        qa7.P(b.c, p0);
        ol0.a(wo.c, g26.U, p1, 54);
        np3.F(p1);
        p1.l();
        b.d(p1, qa7.P(..));
        Object.getClass();
        p1.i0();
        if (if-eqz(S)) goto L_5b;
        p1.k(d.b);
      L_5b:
        p1.r0();
      L_5e:
        ha4.z(p1, ol0.a(..), d.g);
        ha4.z(p1, gp0.l(..), d.f);
        if (if-nez(S)) goto L_7c;
        p1.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_7f;
      L_7c:
        g.s(np3.F(..), p1, np3.F(..), d.j);
      L_7f:
        ha4.z(p1, b.d(..), d.d);
        Integer.valueOf(0);
        $mainContent.invoke(p1, Integer.valueOf(..));
        p1.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterScaffold$4
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterScaffold$4 extends Lambda {
    final int $$changed;
    final int $$default;
    final Function2 $mainContent;
    final av3 $modifier;
    final Function1 $onAction;
    final CustomerCenterScaffoldConfig $scaffoldConfig;

    public InternalCustomerCenterKt$CustomerCenterScaffold$4(Function1 p0, CustomerCenterScaffoldConfig p1, av3 p2, Function2 p3, int p4, int p5) {
        $onAction = p0;
        $scaffoldConfig = p1;
        $modifier = p2;
        $mainContent = p3;
        $$changed = p4;
        $$default = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$CustomerCenterScaffold$4.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        InternalCustomerCenterKt.access$CustomerCenterScaffold($onAction, $scaffoldConfig, $modifier, $mainContent, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterTopBar$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterTopBar$1 extends Lambda {
    final CustomerCenterScaffoldConfig $scaffoldConfig;

    public InternalCustomerCenterKt$CustomerCenterTopBar$1(CustomerCenterScaffoldConfig p0) {
        $scaffoldConfig = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$CustomerCenterTopBar$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_f;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_12;
      L_f:
      L_12:
        gp0.Y();
        return;
      L_16:
        $scaffoldConfig.getTitle();
        if (if-nez(CustomerCenterScaffoldConfig.getTitle(..))) goto L_1f;
        return;
      L_1f:
        h76.b(CustomerCenterScaffoldConfig.getTitle(..), 0, 0L, v4, 0L, v6, 0, 0L, v9, 0, 0L, v12, 0, 0, 0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterTopBar$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterTopBar$2 extends Lambda {
    final Function1 $onAction;
    final CustomerCenterScaffoldConfig $scaffoldConfig;

    public InternalCustomerCenterKt$CustomerCenterTopBar$2(CustomerCenterScaffoldConfig p0, Function1 p1) {
        $scaffoldConfig = p0;
        $onAction = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$CustomerCenterTopBar$2.invoke(p0, Number.intValue(..));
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
        $scaffoldConfig.getNavigationButtonType();
        InternalCustomerCenterKt.access$CustomerCenterNavigationIcon(CustomerCenterScaffoldConfig.getNavigationButtonType(..), $onAction, p0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterTopBar$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterTopBar$3 extends Lambda {
    final CustomerCenterScaffoldConfig $scaffoldConfig;

    public InternalCustomerCenterKt$CustomerCenterTopBar$3(CustomerCenterScaffoldConfig p0) {
        $scaffoldConfig = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$CustomerCenterTopBar$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_f;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_12;
      L_f:
      L_12:
        gp0.Y();
        return;
      L_16:
        $scaffoldConfig.getTitle();
        if (if-nez(CustomerCenterScaffoldConfig.getTitle(..))) goto L_1f;
        return;
      L_1f:
        h76.b(CustomerCenterScaffoldConfig.getTitle(..), 0, 0L, v4, 0L, v6, 0, 0L, v9, 0, 0L, v12, 0, 0, 0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterTopBar$4
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterTopBar$4 extends Lambda {
    final Function1 $onAction;
    final CustomerCenterScaffoldConfig $scaffoldConfig;

    public InternalCustomerCenterKt$CustomerCenterTopBar$4(CustomerCenterScaffoldConfig p0, Function1 p1) {
        $scaffoldConfig = p0;
        $onAction = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$CustomerCenterTopBar$4.invoke(p0, Number.intValue(..));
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
        $scaffoldConfig.getNavigationButtonType();
        InternalCustomerCenterKt.access$CustomerCenterNavigationIcon(CustomerCenterScaffoldConfig.getNavigationButtonType(..), $onAction, p0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$CustomerCenterTopBar$5
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$CustomerCenterTopBar$5 extends Lambda {
    final int $$changed;
    final Function1 $onAction;
    final CustomerCenterScaffoldConfig $scaffoldConfig;
    final xa6 $scrollBehavior;

    public InternalCustomerCenterKt$CustomerCenterTopBar$5(CustomerCenterScaffoldConfig p0, xa6 p1, Function1 p2, int p3) {
        $scaffoldConfig = p0;
        $scrollBehavior = p1;
        $onAction = p2;
        $$changed = p3;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$CustomerCenterTopBar$5.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        InternalCustomerCenterKt.access$CustomerCenterTopBar($scaffoldConfig, $scrollBehavior, $onAction, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$InternalCustomerCenter$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$InternalCustomerCenter$1$1 extends SuspendLambda {
    final fl0 $colorScheme;
    final boolean $isDark;
    final CustomerCenterViewModel $viewModel;
    int label;

    public InternalCustomerCenterKt$InternalCustomerCenter$1$1(CustomerCenterViewModel p0, fl0 p1, boolean p2, nv0 p3) {
        $viewModel = p0;
        $colorScheme = p1;
        $isDark = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new InternalCustomerCenterKt$InternalCustomerCenter$1$1($viewModel, $colorScheme, $isDark, p1);
        return new InternalCustomerCenterKt$InternalCustomerCenter$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        InternalCustomerCenterKt$InternalCustomerCenter$1$1.invoke(p0, p1);
        return InternalCustomerCenterKt$InternalCustomerCenter$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        InternalCustomerCenterKt$InternalCustomerCenter$1$1.create(p0, p1);
        InternalCustomerCenterKt$InternalCustomerCenter$1$1.invokeSuspend(Unit.a);
        return InternalCustomerCenterKt$InternalCustomerCenter$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_15;
        b.b(p0);
        $viewModel.refreshColors($colorScheme, $isDark);
        return Unit.a;
      L_15:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$InternalCustomerCenter$10
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$InternalCustomerCenter$10 extends Lambda {
    final int $$changed;
    final int $$default;
    final av3 $modifier;
    final Function1 $onAction;
    final CustomerCenterState $state;

    public InternalCustomerCenterKt$InternalCustomerCenter$10(CustomerCenterState p0, av3 p1, Function1 p2, int p3, int p4) {
        $state = p0;
        $modifier = p1;
        $onAction = p2;
        $$changed = p3;
        $$default = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$InternalCustomerCenter$10.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        InternalCustomerCenterKt.access$InternalCustomerCenter($state, $modifier, $onAction, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$InternalCustomerCenter$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$InternalCustomerCenter$2$1 extends SuspendLambda {
    final zt5 $state$delegate;
    final CustomerCenterViewModel $viewModel;
    int label;

    public InternalCustomerCenterKt$InternalCustomerCenter$2$1(CustomerCenterViewModel p0, zt5 p1, nv0 p2) {
        $viewModel = p0;
        $state$delegate = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new InternalCustomerCenterKt$InternalCustomerCenter$2$1($viewModel, $state$delegate, p1);
        return new InternalCustomerCenterKt$InternalCustomerCenter$2$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        InternalCustomerCenterKt$InternalCustomerCenter$2$1.invoke(p0, p1);
        return InternalCustomerCenterKt$InternalCustomerCenter$2$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        InternalCustomerCenterKt$InternalCustomerCenter$2$1.create(p0, p1);
        InternalCustomerCenterKt$InternalCustomerCenter$2$1.invokeSuspend(Unit.a);
        return InternalCustomerCenterKt$InternalCustomerCenter$2$1.invokeSuspend(..);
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
        InternalCustomerCenterKt.access$InternalCustomerCenter$lambda$1($state$delegate);
        if (if-eqz(InternalCustomerCenterKt.access$InternalCustomerCenter$lambda$1(..))) goto L_2c;
        label = 1;
        $viewModel.loadCustomerCenter(0);
        if (if-ne(CustomerCenterViewModel.loadCustomerCenter(..), CoroutineSingletons.d)) goto L_2c;
        return CoroutineSingletons.d;
      L_2c:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$InternalCustomerCenter$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$InternalCustomerCenter$3$1 extends SuspendLambda {
    final CustomerCenterViewModel $viewModel;
    int label;

    public InternalCustomerCenterKt$InternalCustomerCenter$3$1(CustomerCenterViewModel p0, nv0 p1) {
        $viewModel = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new InternalCustomerCenterKt$InternalCustomerCenter$3$1($viewModel, p1);
        return new InternalCustomerCenterKt$InternalCustomerCenter$3$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        InternalCustomerCenterKt$InternalCustomerCenter$3$1.invoke(p0, p1);
        return InternalCustomerCenterKt$InternalCustomerCenter$3$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        InternalCustomerCenterKt$InternalCustomerCenter$3$1.create(p0, p1);
        InternalCustomerCenterKt$InternalCustomerCenter$3$1.invokeSuspend(Unit.a);
        return InternalCustomerCenterKt$InternalCustomerCenter$3$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_11;
        b.b(p0);
        $viewModel.trackImpressionIfNeeded();
        return Unit.a;
      L_11:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$InternalCustomerCenter$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$InternalCustomerCenter$4$1 extends Lambda {
    final Activity $activity;
    final ec3 $lifecycleOwner;
    final CustomerCenterViewModel $viewModel;

    public InternalCustomerCenterKt$InternalCustomerCenter$4$1(ec3 p0, CustomerCenterViewModel p1, Activity p2) {
        $lifecycleOwner = p0;
        $viewModel = p1;
        $activity = p2;
        new Lambda(1);
        return;
    }

    public static void a(CustomerCenterViewModel p0, Activity p1, ec3 p2, Lifecycle$Event p3) {
        InternalCustomerCenterKt$InternalCustomerCenter$4$1.invoke$lambda$0(p0, p1, p2, p3);
        return;
    }

    private static final void invoke$lambda$0(CustomerCenterViewModel p0, Activity p1, ec3 p2, Lifecycle$Event p3) {
        p2.getClass();
        p3.getClass();
        p3.ordinal();
        if (if-eq(InternalCustomerCenterKt$InternalCustomerCenter$4$1$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_20;
        if (if-eq(InternalCustomerCenterKt$InternalCustomerCenter$4$1$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_1c;
        if (if-eq(InternalCustomerCenterKt$InternalCustomerCenter$4$1$WhenMappings.$EnumSwitchMapping$0, 3)) goto L_18;
        return;
      L_18:
        p0.onActivityResumed();
        return;
      L_1c:
        p0.onActivityStarted();
        return;
      L_20:
        if (if-eqz(3)) goto L_2a;
        3.isChangingConfigurations();
        if (if-ne(Activity.isChangingConfigurations(..), 1)) goto L_2a;
      L_2a:
      L_2b:
        p0.onActivityStopped(0);
        return;
    }

    public final ae1 invoke(be1 p0) {
        p0.getClass();
        new Object();
        d = $viewModel;
        e = $activity;
        VarHandle.storeStoreFence();
        $lifecycleOwner.getLifecycle();
        ec3.getLifecycle(..).addObserver(new Object(..));
        new InternalCustomerCenterKt$InternalCustomerCenter$4$1$invoke$$inlined$onDispose$1($lifecycleOwner, new Object(..));
        return new InternalCustomerCenterKt$InternalCustomerCenter$4$1$invoke$$inlined$onDispose$1(..);
    }

    public Object invoke(Object p0) {
        InternalCustomerCenterKt$InternalCustomerCenter$4$1.invoke(p0);
        return InternalCustomerCenterKt$InternalCustomerCenter$4$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$InternalCustomerCenter$4$1$invoke$$inlined$onDispose$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

public final class InternalCustomerCenterKt$InternalCustomerCenter$4$1$invoke$$inlined$onDispose$1 {
    final ec3 $lifecycleOwner$inlined;
    final m $observer$inlined;

    public InternalCustomerCenterKt$InternalCustomerCenter$4$1$invoke$$inlined$onDispose$1(ec3 p0, m p1) {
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$InternalCustomerCenter$5$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$InternalCustomerCenter$5$1 extends Lambda {
    final Context $context;
    final Function0 $onDismiss;
    final CustomerCenterViewModel $viewModel;

    public InternalCustomerCenterKt$InternalCustomerCenter$5$1(CustomerCenterViewModel p0, Context p1, Function0 p2) {
        $viewModel = p0;
        $context = p1;
        $onDismiss = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        InternalCustomerCenterKt$InternalCustomerCenter$5$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $viewModel.onNavigationButtonPressed($context, $onDismiss);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$InternalCustomerCenter$6$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$InternalCustomerCenter$6$1$1 extends FunctionReferenceImpl {
    public InternalCustomerCenterKt$InternalCustomerCenter$6$1$1(Object p0) {
        new FunctionReference(0, p0, CustomerCenterViewModel.class, "clearActionError", "clearActionError()V", 0);
        return;
    }

    public Object invoke() {
        InternalCustomerCenterKt$InternalCustomerCenter$6$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        receiver.clearActionError();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$InternalCustomerCenter$7$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$InternalCustomerCenter$7$1 extends Lambda {
    final Context $context;
    final CoroutineScope $coroutineScope;
    final Function0 $onDismiss;
    final CustomerCenterViewModel $viewModel;

    public InternalCustomerCenterKt$InternalCustomerCenter$7$1(CustomerCenterViewModel p0, Context p1, CoroutineScope p2, Function0 p3) {
        $viewModel = p0;
        $context = p1;
        $coroutineScope = p2;
        $onDismiss = p3;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        InternalCustomerCenterKt$InternalCustomerCenter$7$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterAction p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_19;
        p0.getPath();
        p0.getPurchaseInformation();
        $viewModel.pathButtonPressed($context, CustomerCenterAction$PathButtonPressed.getPath(..), CustomerCenterAction$PathButtonPressed.getPurchaseInformation(..));
        return;
      L_19:
        if (if-eqz($viewModel)) goto L_2c;
        new InternalCustomerCenterKt$InternalCustomerCenter$7$1$1($viewModel, 0);
        BuildersKt.d($coroutineScope, 0, 0, new InternalCustomerCenterKt$InternalCustomerCenter$7$1$1(..), 3);
        return;
      L_2c:
        if (if-eqz(new InternalCustomerCenterKt$InternalCustomerCenter$7$1$1(..))) goto L_3d;
        new InternalCustomerCenterKt$InternalCustomerCenter$7$1$2($viewModel, 0);
        BuildersKt.d($coroutineScope, 0, 0, new InternalCustomerCenterKt$InternalCustomerCenter$7$1$2(..), 3);
        return;
      L_3d:
        if (if-eqz(new InternalCustomerCenterKt$InternalCustomerCenter$7$1$2(..))) goto L_4f;
        $coroutineScope.getEmail();
        $viewModel.contactSupport($context, CustomerCenterAction$ContactSupport.getEmail(..));
        return;
      L_4f:
        if (if-eqz($viewModel)) goto L_64;
        CustomerCenterAction$OpenURL.getUrl();
        CustomerCenterViewModel.openURL$default($viewModel, $context, CustomerCenterAction$OpenURL.getUrl(..), 0, 4, 0);
        return;
      L_64:
        if (if-eqz($viewModel)) goto L_72;
        $viewModel.onNavigationButtonPressed($context, $onDismiss);
        return;
      L_72:
        if (if-eqz($context)) goto L_84;
        $viewModel.getOriginalPath();
        $viewModel.dismissPromotionalOffer($context, CustomerCenterAction$DismissPromotionalOffer.getOriginalPath(..));
        return;
      L_84:
        if (if-eqz($viewModel)) goto L_9b;
        ContextExtensionsKt.getActivity($context);
        new InternalCustomerCenterKt$InternalCustomerCenter$7$1$3($viewModel, CustomerCenterAction$DismissPromotionalOffer.getOriginalPath(..), ContextExtensionsKt.getActivity(..), 0);
        BuildersKt.d($coroutineScope, 0, 0, new InternalCustomerCenterKt$InternalCustomerCenter$7$1$3(..), 3);
        return;
      L_9b:
        if (if-eqz(ContextExtensionsKt.getActivity(..))) goto L_ab;
        CustomerCenterAction$CustomActionSelected.getCustomActionData();
        $viewModel.onCustomActionSelected(CustomerCenterAction$CustomActionSelected.getCustomActionData(..));
        return;
      L_ab:
        if (if-eqz(ContextExtensionsKt.getActivity(..))) goto L_bb;
        CustomerCenterAction$SelectPurchase.getPurchase();
        $viewModel.selectPurchase(CustomerCenterAction$SelectPurchase.getPurchase(..));
        return;
      L_bb:
        if (if-eqz(ContextExtensionsKt.getActivity(..))) goto L_c7;
        $viewModel.showPaywall($context);
        return;
      L_c7:
        if (if-eqz(ContextExtensionsKt.getActivity(..))) goto L_d1;
        $viewModel.showVirtualCurrencyBalances();
        return;
      L_d1:
        if (if-eqz(ContextExtensionsKt.getActivity(..))) goto L_db;
        $viewModel.showCreateSupportTicket();
        return;
      L_db:
        if (if-eqz($viewModel)) goto L_e4;
        $viewModel.dismissSupportTicketSuccessSnackbar();
      L_e4:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$InternalCustomerCenter$7$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$InternalCustomerCenter$7$1$1 extends SuspendLambda {
    final CustomerCenterViewModel $viewModel;
    int label;

    public InternalCustomerCenterKt$InternalCustomerCenter$7$1$1(CustomerCenterViewModel p0, nv0 p1) {
        $viewModel = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new InternalCustomerCenterKt$InternalCustomerCenter$7$1$1($viewModel, p1);
        return new InternalCustomerCenterKt$InternalCustomerCenter$7$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        InternalCustomerCenterKt$InternalCustomerCenter$7$1$1.invoke(p0, p1);
        return InternalCustomerCenterKt$InternalCustomerCenter$7$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        InternalCustomerCenterKt$InternalCustomerCenter$7$1$1.create(p0, p1);
        InternalCustomerCenterKt$InternalCustomerCenter$7$1$1.invokeSuspend(Unit.a);
        return InternalCustomerCenterKt$InternalCustomerCenter$7$1$1.invokeSuspend(..);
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
        label = 1;
        $viewModel.restorePurchases(0);
        if (if-ne(CustomerCenterViewModel.restorePurchases(..), CoroutineSingletons.d)) goto L_22;
        return CoroutineSingletons.d;
      L_22:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$InternalCustomerCenter$7$1$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$InternalCustomerCenter$7$1$2 extends SuspendLambda {
    final CustomerCenterViewModel $viewModel;
    int label;

    public InternalCustomerCenterKt$InternalCustomerCenter$7$1$2(CustomerCenterViewModel p0, nv0 p1) {
        $viewModel = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new InternalCustomerCenterKt$InternalCustomerCenter$7$1$2($viewModel, p1);
        return new InternalCustomerCenterKt$InternalCustomerCenter$7$1$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        InternalCustomerCenterKt$InternalCustomerCenter$7$1$2.invoke(p0, p1);
        return InternalCustomerCenterKt$InternalCustomerCenter$7$1$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        InternalCustomerCenterKt$InternalCustomerCenter$7$1$2.create(p0, p1);
        InternalCustomerCenterKt$InternalCustomerCenter$7$1$2.invokeSuspend(Unit.a);
        return InternalCustomerCenterKt$InternalCustomerCenter$7$1$2.invokeSuspend(..);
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
        label = 1;
        $viewModel.dismissRestoreDialog(0);
        if (if-ne(CustomerCenterViewModel.dismissRestoreDialog(..), CoroutineSingletons.d)) goto L_22;
        return CoroutineSingletons.d;
      L_22:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$InternalCustomerCenter$7$1$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$InternalCustomerCenter$7$1$3 extends SuspendLambda {
    final CustomerCenterAction $action;
    final Activity $activity;
    final CustomerCenterViewModel $viewModel;
    int label;

    public InternalCustomerCenterKt$InternalCustomerCenter$7$1$3(CustomerCenterViewModel p0, CustomerCenterAction p1, Activity p2, nv0 p3) {
        $viewModel = p0;
        $action = p1;
        $activity = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new InternalCustomerCenterKt$InternalCustomerCenter$7$1$3($viewModel, $action, $activity, p1);
        return new InternalCustomerCenterKt$InternalCustomerCenter$7$1$3(..);
    }

    public Object invoke(Object p0, Object p1) {
        InternalCustomerCenterKt$InternalCustomerCenter$7$1$3.invoke(p0, p1);
        return InternalCustomerCenterKt$InternalCustomerCenter$7$1$3.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        InternalCustomerCenterKt$InternalCustomerCenter$7$1$3.create(p0, p1);
        InternalCustomerCenterKt$InternalCustomerCenter$7$1$3.invokeSuspend(Unit.a);
        return InternalCustomerCenterKt$InternalCustomerCenter$7$1$3.invokeSuspend(..);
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
        $action.getSubscriptionOption();
        label = 1;
        $viewModel.onAcceptedPromotionalOffer(CustomerCenterAction$PurchasePromotionalOffer.getSubscriptionOption(..), $activity, 0);
        if (if-ne(CustomerCenterViewModel.onAcceptedPromotionalOffer(..), CoroutineSingletons.d)) goto L_2c;
        return CoroutineSingletons.d;
      L_2c:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$InternalCustomerCenter$8
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$InternalCustomerCenter$8 extends Lambda {
    final int $$changed;
    final int $$default;
    final CustomerCenterListener $listener;
    final av3 $modifier;
    final Function0 $onDismiss;
    final CustomerCenterViewModel $viewModel;

    public InternalCustomerCenterKt$InternalCustomerCenter$8(av3 p0, CustomerCenterListener p1, CustomerCenterViewModel p2, Function0 p3, int p4, int p5) {
        $modifier = p0;
        $listener = p1;
        $viewModel = p2;
        $onDismiss = p3;
        $$changed = p4;
        $$default = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$InternalCustomerCenter$8.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        InternalCustomerCenterKt.InternalCustomerCenter($modifier, $listener, $viewModel, $onDismiss, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$InternalCustomerCenter$9
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$InternalCustomerCenter$9 extends Lambda {
    final av3 $modifier;
    final CustomerCenterState$NavigationButtonType $navigationButtonType;
    final Function1 $onAction;
    final boolean $shouldUseLargeTopBar;
    final CustomerCenterState $state;
    final String $title;

    public InternalCustomerCenterKt$InternalCustomerCenter$9(av3 p0, String p1, boolean p2, CustomerCenterState$NavigationButtonType p3, Function1 p4, CustomerCenterState p5) {
        $modifier = p0;
        $title = p1;
        $shouldUseLargeTopBar = p2;
        $navigationButtonType = p3;
        $onAction = p4;
        $state = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$InternalCustomerCenter$9.invoke(p0, Number.intValue(..));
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
        p0.j(gl0.a);
        nx3.q($modifier, n, p0, np3.O);
        new CustomerCenterScaffoldConfig($title, $shouldUseLargeTopBar, $navigationButtonType);
        new InternalCustomerCenterKt$InternalCustomerCenter$9$1($state, $onAction);
        i13.E(-98702717, new InternalCustomerCenterKt$InternalCustomerCenter$9$1(..), p0);
        InternalCustomerCenterKt.access$CustomerCenterScaffold($onAction, new CustomerCenterScaffoldConfig(..), nx3.q(..), i13.E(..), p0, 3072, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$InternalCustomerCenter$9$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$InternalCustomerCenter$9$1 extends Lambda {
    final Function1 $onAction;
    final CustomerCenterState $state;

    public InternalCustomerCenterKt$InternalCustomerCenter$9$1(CustomerCenterState p0, Function1 p1) {
        $state = p0;
        $onAction = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$InternalCustomerCenter$9$1.invoke(p0, Number.intValue(..));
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
        if (if-eqz(gp0.F(..))) goto L_26;
        p0.e0(1633707983);
        p0.q(0);
      L_26:
        if (if-eqz(gp0.F(..))) goto L_39;
        p0.e0(1633779903);
        CustomerCenterLoadingViewKt.CustomerCenterLoadingView(p0, 0);
        p0.q(0);
      L_39:
        if (if-eqz(gp0.F(..))) goto L_50;
        p0.e0(1633896060);
        CustomerCenterErrorViewKt.CustomerCenterErrorView($state, p0, 0);
        p0.q(0);
      L_50:
        if (if-eqz(1633896060)) goto L_69;
        p0.e0(1634020091);
        InternalCustomerCenterKt.access$CustomerCenterLoaded($state, $onAction, p0, 0);
        p0.q(0);
      L_69:
        p0.e0(1634194466);
        p0.q(0);
      L_74:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$MainScreenContent$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$MainScreenContent$1$1$1 extends Lambda {
    final Function1 $onAction;
    final CustomerCenterState$Success $state;

    public InternalCustomerCenterKt$MainScreenContent$1$1$1(CustomerCenterState$Success p0, Function1 p1) {
        $state = p0;
        $onAction = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        InternalCustomerCenterKt$MainScreenContent$1$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchaseInformation p0) {
        p0.getClass();
        $state.getPurchases();
        List.size();
        if (if-le(List.size(..), 1)) goto L_1a;
        new CustomerCenterAction$SelectPurchase(p0);
        $onAction.invoke(new CustomerCenterAction$SelectPurchase(..));
      L_1a:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$MainScreenContent$5
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$MainScreenContent$5 extends Lambda {
    final int $$changed;
    final Function1 $onAction;
    final CustomerCenterState$Success $state;

    public InternalCustomerCenterKt$MainScreenContent$5(CustomerCenterState$Success p0, Function1 p1, int p2) {
        $state = p0;
        $onAction = p1;
        $$changed = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        InternalCustomerCenterKt$MainScreenContent$5.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        InternalCustomerCenterKt.access$MainScreenContent($state, $onAction, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$createColorScheme$1$accentColor$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$createColorScheme$1$accentColor$1 extends Lambda {
    public static final InternalCustomerCenterKt$createColorScheme$1$accentColor$1 INSTANCE;

    static <clinit>() {
        new InternalCustomerCenterKt$createColorScheme$1$accentColor$1();
        INSTANCE = new InternalCustomerCenterKt$createColorScheme$1$accentColor$1(..);
        return;
    }

    public InternalCustomerCenterKt$createColorScheme$1$accentColor$1() {
        new Lambda(1);
        return;
    }

    public final PaywallColor invoke(CustomerCenterConfigData$Appearance$ColorInformation p0) {
        p0.getClass();
        p0.getAccentColor();
        return CustomerCenterConfigData$Appearance$ColorInformation.getAccentColor(..);
    }

    public Object invoke(Object p0) {
        InternalCustomerCenterKt$createColorScheme$1$accentColor$1.invoke(p0);
        return InternalCustomerCenterKt$createColorScheme$1$accentColor$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.InternalCustomerCenterKt$createColorScheme$1$backgroundColor$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class InternalCustomerCenterKt$createColorScheme$1$backgroundColor$1 extends Lambda {
    public static final InternalCustomerCenterKt$createColorScheme$1$backgroundColor$1 INSTANCE;

    static <clinit>() {
        new InternalCustomerCenterKt$createColorScheme$1$backgroundColor$1();
        INSTANCE = new InternalCustomerCenterKt$createColorScheme$1$backgroundColor$1(..);
        return;
    }

    public InternalCustomerCenterKt$createColorScheme$1$backgroundColor$1() {
        new Lambda(1);
        return;
    }

    public final PaywallColor invoke(CustomerCenterConfigData$Appearance$ColorInformation p0) {
        p0.getClass();
        p0.getBackgroundColor();
        return CustomerCenterConfigData$Appearance$ColorInformation.getBackgroundColor(..);
    }

    public Object invoke(Object p0) {
        InternalCustomerCenterKt$createColorScheme$1$backgroundColor$1.invoke(p0);
        return InternalCustomerCenterKt$createColorScheme$1$backgroundColor$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.ScreenOfferingExtensionsKt$resolveOfferingSuspend$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter;

final class ScreenOfferingExtensionsKt$resolveOfferingSuspend$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public ScreenOfferingExtensionsKt$resolveOfferingSuspend$1(nv0 p0) {
        new ContinuationImpl(p0);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        ScreenOfferingExtensionsKt.resolveOfferingSuspend(0, 0, this);
        return ScreenOfferingExtensionsKt.resolveOfferingSuspend(..);
    }

}

