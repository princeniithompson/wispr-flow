// Package bundle: com.revenuecat.purchases.ui.revenuecatui.customercenter.data (22 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.CreateSupportTicketData
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class CreateSupportTicketData {
    public static final int $stable;
    private final Function0 onCancel;
    private final Function0 onClose;
    private final v52 onSubmit;

    public CreateSupportTicketData(v52 p0, Function0 p1, Function0 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        onSubmit = p0;
        onCancel = p1;
        onClose = p2;
        return;
    }

    public static CreateSupportTicketData copy$default(CreateSupportTicketData p0, v52 p1, Function0 p2, Function0 p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(onSubmit, onCancel, onClose);
        return CreateSupportTicketData.copy(..);
    }

    public final v52 component1() {
        return onSubmit;
    }

    public final Function0 component2() {
        return onCancel;
    }

    public final Function0 component3() {
        return onClose;
    }

    public final CreateSupportTicketData copy(v52 p0, Function0 p1, Function0 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new CreateSupportTicketData(p0, p1, p2);
        return new CreateSupportTicketData(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(onSubmit, onSubmit);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(onCancel, onCancel);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(onClose, onClose);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final Function0 getOnCancel() {
        return onCancel;
    }

    public final Function0 getOnClose() {
        return onClose;
    }

    public final v52 getOnSubmit() {
        return onSubmit;
    }

    public int hashCode() {
        onSubmit.hashCode();
        onCancel.hashCode();
        onClose.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CreateSupportTicketData(onSubmit=");
        new StringBuilder(..).append(onSubmit);
        new StringBuilder(..).append(", onCancel=");
        new StringBuilder(..).append(onCancel);
        new StringBuilder(..).append(", onClose=");
        new StringBuilder(..).append(onClose);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.CustomerCenterConfigDataExtensionsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class CustomerCenterConfigDataExtensionsKt {
    public static final wk0 getColorForTheme(CustomerCenterConfigData$Appearance p0, boolean p1, Function1 p2) {
        p0.getClass();
        p2.getClass();
        if (if-eqz(p1)) goto L_d;
        p0.getDark();
      L_d:
        CustomerCenterConfigData$Appearance.getLight();
      L_11:
        if (if-eqz(CustomerCenterConfigData$Appearance.getLight(..))) goto L_28;
        p2.invoke(CustomerCenterConfigData$Appearance.getLight(..));
        if (if-eqz(Function1.invoke(..))) goto L_28;
        Function1.invoke(..).getColorInt();
        dd0.d(PaywallColor.getColorInt(..));
        wk0.a(dd0.d(..), p1);
        return wk0.a(..);
      L_28:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.CustomerCenterConfigTestData
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class CustomerCenterConfigTestData {
    public static final int $stable;
    public static final CustomerCenterConfigTestData INSTANCE;
    private static final VirtualCurrencies fiveVirtualCurrencies;
    private static final VirtualCurrencies fourVirtualCurrencies;
    private static final PurchaseInformation purchaseInformationFreeTrial;
    private static final PurchaseInformation purchaseInformationLifetime;
    private static final PurchaseInformation purchaseInformationMonthlyRenewing;
    private static final PurchaseInformation purchaseInformationPromotional;
    private static final PurchaseInformation purchaseInformationYearlyExpired;
    private static final PurchaseInformation purchaseInformationYearlyExpiring;
    private static final CustomerCenterConfigData$Appearance standardAppearance;

    static <clinit>() {
        new CustomerCenterConfigTestData();
        INSTANCE = new CustomerCenterConfigTestData(..);
        new PaywallColor("#007AFF");
        new PaywallColor("#000000");
        new PaywallColor("#f5f5f7");
        new PaywallColor("#7A0000");
        new PaywallColor("#287aff");
        new CustomerCenterConfigData$Appearance$ColorInformation(new PaywallColor(..), new PaywallColor(..), new PaywallColor(..), new PaywallColor(..), new PaywallColor(..));
        new PaywallColor("#FFFFFF");
        new PaywallColor("#FFFFFF");
        new PaywallColor("#A96800");
        new PaywallColor("#FF2600");
        new PaywallColor("#000000");
        new CustomerCenterConfigData$Appearance$ColorInformation(new PaywallColor(..), new PaywallColor(..), new PaywallColor(..), new PaywallColor(..), new PaywallColor(..));
        new CustomerCenterConfigData$Appearance(new CustomerCenterConfigData$Appearance$ColorInformation(..), new CustomerCenterConfigData$Appearance$ColorInformation(..));
        standardAppearance = new CustomerCenterConfigData$Appearance(..);
        new PriceDetails$Paid("$4.99");
        new ExpirationOrRenewal$Renewal("June 1st, 2024");
        Uri.parse("https://play.google.com/store/account/subscriptions");
        new Price("$4.99", 4990000L, new PaywallColor(..), "US");
        new Period(1, Period$Unit.MONTH, "P1M");
        new TestStoreProduct("monthly_product_id", "Basic", "title", "description", new Price(..), new Period(..), 0, 0, 192, 0);
        new PurchaseInformation("Basic", new PriceDetails$Paid(..), new ExpirationOrRenewal$Renewal(..), new TestStoreProduct(..), Store.PLAY_STORE, 1, Uri.parse(..), 0, 0, 0, 0);
        purchaseInformationMonthlyRenewing = new PurchaseInformation(..);
        new PriceDetails$Paid("$40.99");
        new ExpirationOrRenewal$Expiration("June 1st, 2024");
        Uri.parse("https://play.google.com/store/account/subscriptions");
        new Price("$40.99", 40990000L, new PurchaseInformation(..), "US");
        new Period(1, Period$Unit.YEAR, "P1Y");
        new TestStoreProduct("yearly_product_id", "Basic", "title", "description", new Price(..), new Period(..), 0, 0, 192, 0);
        new PurchaseInformation("Basic", new PriceDetails$Paid(..), new ExpirationOrRenewal$Expiration(..), new TestStoreProduct, Store.PLAY_STORE, 1, Uri.parse(..), 0, 0, 1, 0);
        purchaseInformationYearlyExpiring = new PurchaseInformation(..);
        new PriceDetails$Paid("$40.99");
        new ExpirationOrRenewal$Expiration("June 1st, 2024");
        Uri.parse("https://play.google.com/store/account/subscriptions");
        new Price("$40.99", 40990000L, new PurchaseInformation(..), "US");
        new Period(1, Period$Unit.YEAR, "P1Y");
        new TestStoreProduct("yearly_product_id", "Basic", "title", "description", new Price(..), new Period(..), 0, 0, 192, 0);
        new PurchaseInformation("Basic", new PriceDetails$Paid(..), new ExpirationOrRenewal$Expiration(..), new TestStoreProduct, Store.PLAY_STORE, 1, Uri.parse(..), 1, 0, 1, 0);
        purchaseInformationYearlyExpired = new PurchaseInformation(..);
        new PriceDetails$Paid("$100.99");
        Uri.parse("https://play.google.com/store/account/subscriptions");
        new PurchaseInformation("Lifetime", new PriceDetails$Paid(..), 0, 0, Store.APP_STORE, 0, Uri.parse(..), 0, 0, 0, 1);
        purchaseInformationLifetime = new PurchaseInformation(..);
        new ExpirationOrRenewal$Expiration("June 15th, 2024");
        Uri.parse("https://play.google.com/store/account/subscriptions");
        new Price("$59.99", 59990000L, new Price(..), "US");
        new Period(1, Period$Unit.YEAR, "P1Y");
        new TestStoreProduct("premium_yearly_product_id", "Premium", "title", "description", new Price(..), new Period(..), 0, 0, 192, 0);
        new PurchaseInformation("Premium", PriceDetails$Free.INSTANCE, new ExpirationOrRenewal$Expiration(..), new TestStoreProduct, Store.PLAY_STORE, 1, Uri.parse(..), 0, 1, 0, 0);
        purchaseInformationFreeTrial = new PurchaseInformation(..);
        new ExpirationOrRenewal$Expiration("April 24th, 2225");
        new PurchaseInformation("rc_promo_Test1_lifetime", PriceDetails$Free.INSTANCE, new ExpirationOrRenewal$Expiration(..), 0, Store.PROMOTIONAL, 0, 0, 0, 0, 1, 0);
        purchaseInformationPromotional = new PurchaseInformation(..);
        new VirtualCurrency(100, "Gold", "GLD", "It's gold");
        new Pair("GLD", new VirtualCurrency(..));
        new VirtualCurrency(200, "Silver", "SLV", "It's silver");
        new Pair("SLV", new VirtualCurrency(..));
        new VirtualCurrency(300, "Bronze", "BRNZ", "It's bronze");
        new Pair("BRNZ", new VirtualCurrency(..));
        new VirtualCurrency(400, "Platinum", "PLTNM", "It's platinum");
        new Pair("PLTNM", new VirtualCurrency(..));
        c.f(Pair.<init>(..));
        new VirtualCurrencies(c.f(..));
        fourVirtualCurrencies = new VirtualCurrencies(..);
        new VirtualCurrency(100, "Gold", "GLD", "It's gold");
        new Pair("GLD", new VirtualCurrency(..));
        new VirtualCurrency(200, "Silver", "SLV", "It's silver");
        new Pair("SLV", new VirtualCurrency(..));
        new VirtualCurrency(300, "Bronze", "BRNZ", "It's bronze");
        new Pair("BRNZ", new VirtualCurrency(..));
        new VirtualCurrency(400, "Platinum", "PLTNM", "It's platinum");
        new Pair("PLTNM", new VirtualCurrency(..));
        new VirtualCurrency(1, "RC Coin", "RC_COIN", "RevenueCat Coin");
        new Pair("RC_COIN", new VirtualCurrency(..));
        c.f(Pair.<init>(..));
        new VirtualCurrencies(c.f(..));
        fiveVirtualCurrencies = new VirtualCurrencies(..);
        $stable = 8;
        return;
    }

    private CustomerCenterConfigTestData() {
        new Object();
        return;
    }

    public static CustomerCenterConfigData customerCenterData$default(CustomerCenterConfigTestData p0, boolean p1, boolean p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_b;
      L_b:
        p0.customerCenterData(0, 0);
        return CustomerCenterConfigTestData.customerCenterData(..);
    }

    public final CustomerCenterConfigData customerCenterData(boolean p0, boolean p1) {
        new CustomerCenterConfigData$HelpPath("1", "Check for previous purchases", CustomerCenterConfigData$HelpPath$PathType.MISSING_PURCHASE, 0, 0, 0, 0, 0, 248, 0);
        xp5.q("monthly", "offer_id");
        new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer("offer_id", 1, "Wait a minute...", "Before you cancel, please consider accepting this one time offer", xp5.q(..));
        new CustomerCenterConfigData$HelpPath("2", "Request a refund", CustomerCenterConfigData$HelpPath$PathType.REFUND_REQUEST, new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer(..), 0, 0, 0, 0, 240, 0);
        new CustomerCenterConfigData$HelpPath("3", "Change plans", CustomerCenterConfigData$HelpPath$PathType.CHANGE_PLANS, 0, 0, 0, 0, 0, 248, 0);
        xp5.q("monthly", "offer_id");
        new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer("offer_id", 1, "Wait a minute...", "Before you cancel, please consider accepting this offer", xp5.q(..));
        new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option("1", "Too expensive", new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer(..));
        new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option("2", "Don't use the app", 0, 4, 0);
        new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option("3", "Bought by mistake", 0, 4, 0);
        b.j(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option.<init>(..));
        new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey("Why are you cancelling?", b.j(..));
        new CustomerCenterConfigData$HelpPath("4", "Cancel subscription", CustomerCenterConfigData$HelpPath$PathType.CANCEL, 0, new CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey(..), 0, 0, 0, 232, 0);
        new CustomerCenterConfigData$HelpPath("5", "FAQ", CustomerCenterConfigData$HelpPath$PathType.CUSTOM_URL, 0, 0, "https://www.revenuecat.com/docs/customer-center-faq", 0, 0, 216, 0);
        b.j(CustomerCenterConfigData$HelpPath.<init>(..));
        new CustomerCenterConfigData$Screen(CustomerCenterConfigData$Screen$ScreenType.MANAGEMENT, "Manage Subscription", 0, b.j(..), 0, 16, 0);
        new Pair(CustomerCenterConfigData$Screen$ScreenType.MANAGEMENT, new CustomerCenterConfigData$Screen(..));
        new CustomerCenterConfigData$HelpPath("9q9719171o", "Check for previous purchases", CustomerCenterConfigData$HelpPath$PathType.MISSING_PURCHASE, 0, 0, 0, 0, 0, 248, 0);
        a.c(new CustomerCenterConfigData$HelpPath(..));
        new CustomerCenterConfigData$Screen(CustomerCenterConfigData$Screen$ScreenType.NO_ACTIVE, "No subscriptions found", "We can try checking your account for any previous purchases", a.c(..), 0, 16, 0);
        new Pair(CustomerCenterConfigData$Screen$ScreenType.NO_ACTIVE, new CustomerCenterConfigData$Screen(..));
        c.f(Pair.<init>(..));
        new Pair("cancel", "Cancel");
        new Pair("back", "Back");
        c.f(Pair.<init>(..));
        new CustomerCenterConfigData$Localization("en_US", c.f(..));
        Boolean.valueOf(p0);
        new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        new CustomerCenterConfigData$Support$SupportTickets(p1, new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails(..), CustomerCenterConfigData$Support$SupportTickets$CustomerType.NOT_ACTIVE);
        new CustomerCenterConfigData$Support("test-support@revenuecat.com", Boolean.valueOf(..), 0, new CustomerCenterConfigData$Support$SupportTickets(..), 4, 0);
        new CustomerCenterConfigData(c.f(..), CustomerCenterConfigTestData.standardAppearance, new CustomerCenterConfigData$Localization(..), new CustomerCenterConfigData$Support, 0, 16, 0);
        return new CustomerCenterConfigData(..);
    }

    public final VirtualCurrencies getFiveVirtualCurrencies() {
        return CustomerCenterConfigTestData.fiveVirtualCurrencies;
    }

    public final VirtualCurrencies getFourVirtualCurrencies() {
        return CustomerCenterConfigTestData.fourVirtualCurrencies;
    }

    public final PurchaseInformation getPurchaseInformationFreeTrial() {
        return CustomerCenterConfigTestData.purchaseInformationFreeTrial;
    }

    public final PurchaseInformation getPurchaseInformationLifetime() {
        return CustomerCenterConfigTestData.purchaseInformationLifetime;
    }

    public final PurchaseInformation getPurchaseInformationMonthlyRenewing() {
        return CustomerCenterConfigTestData.purchaseInformationMonthlyRenewing;
    }

    public final PurchaseInformation getPurchaseInformationPromotional() {
        return CustomerCenterConfigTestData.purchaseInformationPromotional;
    }

    public final PurchaseInformation getPurchaseInformationYearlyExpired() {
        return CustomerCenterConfigTestData.purchaseInformationYearlyExpired;
    }

    public final PurchaseInformation getPurchaseInformationYearlyExpiring() {
        return CustomerCenterConfigTestData.purchaseInformationYearlyExpiring;
    }

    public final CustomerCenterConfigData$Appearance getStandardAppearance() {
        return CustomerCenterConfigTestData.standardAppearance;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.CustomerCenterState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public abstract class CustomerCenterState {
    public static final int $stable;
    private final CustomerCenterState$NavigationButtonType navigationButtonType;

    private CustomerCenterState(CustomerCenterState$NavigationButtonType p0) {
        new Object();
        navigationButtonType = p0;
        return;
    }

    public CustomerCenterState(CustomerCenterState$NavigationButtonType p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_6;
      L_6:
        new CustomerCenterState(CustomerCenterState$NavigationButtonType.CLOSE, 0);
        return;
    }

    public CustomerCenterState(CustomerCenterState$NavigationButtonType p0, DefaultConstructorMarker p1) {
        new CustomerCenterState(p0);
        return;
    }

    public CustomerCenterState$NavigationButtonType getNavigationButtonType() {
        return navigationButtonType;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.ExpirationOrRenewal
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public abstract class ExpirationOrRenewal {
    public static final int $stable;

    private ExpirationOrRenewal() {
        new Object();
        return;
    }

    public ExpirationOrRenewal(DefaultConstructorMarker p0) {
        new ExpirationOrRenewal();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.FeedbackSurveyData
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class FeedbackSurveyData {
    public static final int $stable = 8;
    private final CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey feedbackSurvey;
    private final Function1 onAnswerSubmitted;

    public FeedbackSurveyData(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        feedbackSurvey = p0;
        onAnswerSubmitted = p1;
        return;
    }

    public static FeedbackSurveyData copy$default(FeedbackSurveyData p0, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey p1, Function1 p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(feedbackSurvey, onAnswerSubmitted);
        return FeedbackSurveyData.copy(..);
    }

    public final CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey component1() {
        return feedbackSurvey;
    }

    public final Function1 component2() {
        return onAnswerSubmitted;
    }

    public final FeedbackSurveyData copy(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        new FeedbackSurveyData(p0, p1);
        return new FeedbackSurveyData(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(feedbackSurvey, feedbackSurvey);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(onAnswerSubmitted, onAnswerSubmitted);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey getFeedbackSurvey() {
        return feedbackSurvey;
    }

    public final Function1 getOnAnswerSubmitted() {
        return onAnswerSubmitted;
    }

    public int hashCode() {
        feedbackSurvey.hashCode();
        onAnswerSubmitted.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("FeedbackSurveyData(feedbackSurvey=");
        new StringBuilder(..).append(feedbackSurvey);
        new StringBuilder(..).append(", onAnswerSubmitted=");
        new StringBuilder(..).append(onAnswerSubmitted);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.PathUtils
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class PathUtils {
    public static final int $stable;
    public static final PathUtils INSTANCE;

    static <clinit>() {
        new PathUtils();
        INSTANCE = new PathUtils(..);
        return;
    }

    private PathUtils() {
        new Object();
        return;
    }

    private final boolean isGeneralPath(CustomerCenterConfigData$HelpPath p0) {
        p0.getType();
        Enum.ordinal();
        ra0.d();
        return 0;
        return 0;
        return 1;
    }

    private final boolean isSubscriptionSpecificPath(CustomerCenterConfigData$HelpPath p0) {
        p0.getType();
        Enum.ordinal();
        ra0.d();
        return 0;
        return 1;
        return 0;
    }

    public final List filterGeneralPaths(List p0) {
        db0.t(p0);
        p0.iterator();
      L_8:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_21;
        Iterable.iterator(..).next();
        PathUtils.INSTANCE.isGeneralPath(Iterator.next(..));
        if (if-eqz(PathUtils.isGeneralPath(..))) goto L_8;
        db0.t(..).add(Iterator.next(..));
      L_21:
        return db0.t(..);
    }

    public final List filterSubscriptionSpecificPaths(List p0) {
        db0.t(p0);
        p0.iterator();
      L_8:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_21;
        Iterable.iterator(..).next();
        PathUtils.INSTANCE.isSubscriptionSpecificPath(Iterator.next(..));
        if (if-eqz(PathUtils.isSubscriptionSpecificPath(..))) goto L_8;
        db0.t(..).add(Iterator.next(..));
      L_21:
        return db0.t(..);
    }

    public final SettingsButtonStyle getButtonStyleForPath(CustomerCenterConfigData$HelpPath p0) {
        p0.getClass();
        PathUtils.isSubscriptionSpecificPath(p0);
        if (if-eqz(PathUtils.isSubscriptionSpecificPath(..))) goto L_c;
        return SettingsButtonStyle.FILLED;
      L_c:
        return SettingsButtonStyle.OUTLINED;
    }

    public final List sortPathsByButtonPriority(List p0) {
        p0.getClass();
        new PathUtils$sortPathsByButtonPriority$$inlined$sortedBy$1();
        CollectionsKt.i0(p0, new PathUtils$sortPathsByButtonPriority$$inlined$sortedBy$1(..));
        return CollectionsKt.i0(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.PriceDetails
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public abstract class PriceDetails {
    public static final int $stable;

    private PriceDetails() {
        new Object();
        return;
    }

    public PriceDetails(DefaultConstructorMarker p0) {
        new PriceDetails();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.PromotionalOfferData
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class PromotionalOfferData {
    public static final int $stable = 8;
    private final CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer configuredPromotionalOffer;
    private final String localizedPricingPhasesDescription;
    private final CustomerCenterConfigData$HelpPath originalPath;
    private final SubscriptionOption subscriptionOption;

    public PromotionalOfferData(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p0, SubscriptionOption p1, CustomerCenterConfigData$HelpPath p2, String p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        configuredPromotionalOffer = p0;
        subscriptionOption = p1;
        originalPath = p2;
        localizedPricingPhasesDescription = p3;
        return;
    }

    public static PromotionalOfferData copy$default(PromotionalOfferData p0, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p1, SubscriptionOption p2, CustomerCenterConfigData$HelpPath p3, String p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(configuredPromotionalOffer, subscriptionOption, originalPath, localizedPricingPhasesDescription);
        return PromotionalOfferData.copy(..);
    }

    public final CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer component1() {
        return configuredPromotionalOffer;
    }

    public final SubscriptionOption component2() {
        return subscriptionOption;
    }

    public final CustomerCenterConfigData$HelpPath component3() {
        return originalPath;
    }

    public final String component4() {
        return localizedPricingPhasesDescription;
    }

    public final PromotionalOfferData copy(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p0, SubscriptionOption p1, CustomerCenterConfigData$HelpPath p2, String p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new PromotionalOfferData(p0, p1, p2, p3);
        return new PromotionalOfferData(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(configuredPromotionalOffer, configuredPromotionalOffer);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(subscriptionOption, subscriptionOption);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(originalPath, originalPath);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(localizedPricingPhasesDescription, localizedPricingPhasesDescription);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        return 1;
    }

    public final CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer getConfiguredPromotionalOffer() {
        return configuredPromotionalOffer;
    }

    public final String getLocalizedPricingPhasesDescription() {
        return localizedPricingPhasesDescription;
    }

    public final CustomerCenterConfigData$HelpPath getOriginalPath() {
        return originalPath;
    }

    public final SubscriptionOption getSubscriptionOption() {
        return subscriptionOption;
    }

    public int hashCode() {
        configuredPromotionalOffer.hashCode();
        subscriptionOption.hashCode();
        originalPath.hashCode();
        localizedPricingPhasesDescription.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PromotionalOfferData(configuredPromotionalOffer=");
        new StringBuilder(..).append(configuredPromotionalOffer);
        new StringBuilder(..).append(", subscriptionOption=");
        new StringBuilder(..).append(subscriptionOption);
        new StringBuilder(..).append(", originalPath=");
        new StringBuilder(..).append(originalPath);
        new StringBuilder(..).append(", localizedPricingPhasesDescription=");
        sx2.r(new StringBuilder(..), localizedPricingPhasesDescription, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.PurchaseInformation
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class PurchaseInformation {
    public static final int $stable = 8;
    private final ExpirationOrRenewal expirationOrRenewal;
    private final boolean isCancelled;
    private final boolean isExpired;
    private final boolean isLifetime;
    private boolean isSubscription;
    private final boolean isTrial;
    private final Uri managementURL;
    private final PriceDetails pricePaid;
    private final StoreProduct product;
    private final Store store;
    private final String title;

    public PurchaseInformation(EntitlementInfo p0, StoreProduct p1, TransactionDetails p2, DateFormatter p3, Locale p4, CustomerCenterConfigData$Localization p5) {
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        PurchaseInformationKt.access$determineTitle(p0, p1, p2, p5);
        PurchaseInformationKt.access$determineExpirationOrRenewal(p0, p2, p3, p4);
        if (if-eqz(p0)) goto L_25;
        p0.getStore();
        if (if-nez(EntitlementInfo.getStore(..))) goto L_23;
      L_23:
      L_25:
        p2.getStore();
      L_2a:
        PurchaseInformationKt.access$determinePrice(p1, p2);
        if (if-eqz(v4)) goto L_3f;
        p2.getStore();
        if (if-eq(TransactionDetails.getStore(..), Store.PROMOTIONAL)) goto L_3f;
      L_3f:
      L_40:
        if (if-eqz(v4)) goto L_47;
      L_47:
      L_48:
        if (if-eqz(0)) goto L_4f;
        0.getManagementURL();
      L_4f:
      L_50:
        if (if-eqz(p0)) goto L_59;
        p0.isActive();
      L_59:
        if (if-eqz(EntitlementInfo.isActive(..))) goto L_66;
        p2.isActive();
        if (if-nez(TransactionDetails$Subscription.isActive(..))) goto L_6a;
      L_66:
        if (if-eqz(TransactionDetails$Subscription.isActive(..))) goto L_7d;
      L_6a:
        PurchaseInformationKt.access$determineTrialStatus(p0, p2);
        PurchaseInformationKt.access$determineCancellationStatus(p0, p2);
        PurchaseInformationKt.access$determineLifetimeStatus(p0, p2);
        new PurchaseInformation(PurchaseInformationKt.access$determineTitle(..), PurchaseInformationKt.access$determinePrice(..), PurchaseInformationKt.access$determineExpirationOrRenewal(..), p1, EntitlementInfo.getStore(..), 1, 0, 1, PurchaseInformationKt.access$determineTrialStatus(..), PurchaseInformationKt.access$determineCancellationStatus(..), PurchaseInformationKt.access$determineLifetimeStatus(..));
        return;
      L_7d:
        ra0.d();
        throw PurchaseInformationKt.access$determineTrialStatus(..);
    }

    public PurchaseInformation(EntitlementInfo p0, StoreProduct p1, TransactionDetails p2, DateFormatter p3, Locale p4, CustomerCenterConfigData$Localization p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        if (if-eqz(p6)) goto L_14;
        new DefaultDateFormatter();
      L_14:
        new PurchaseInformation(0, 0, p2, new DefaultDateFormatter(..), p4, p5);
        return;
    }

    public PurchaseInformation(String p0, PriceDetails p1, ExpirationOrRenewal p2, StoreProduct p3, Store p4, boolean p5, Uri p6, boolean p7, boolean p8, boolean p9, boolean p10) {
        p1.getClass();
        p4.getClass();
        new Object();
        title = p0;
        pricePaid = p1;
        expirationOrRenewal = p2;
        product = p3;
        store = p4;
        isSubscription = p5;
        managementURL = p6;
        isExpired = p7;
        isTrial = p8;
        isCancelled = p9;
        isLifetime = p10;
        return;
    }

    public static PurchaseInformation copy$default(PurchaseInformation p0, String p1, PriceDetails p2, ExpirationOrRenewal p3, StoreProduct p4, Store p5, boolean p6, Uri p7, boolean p8, boolean p9, boolean p10, boolean p11, int p12, Object p13) {
        if (if-eqz(p13)) goto L_6;
      L_6:
        if (if-eqz(p13)) goto L_c;
      L_c:
        if (if-eqz(p13)) goto L_12;
      L_12:
        if (if-eqz(p13)) goto L_18;
      L_18:
        if (if-eqz(p13)) goto L_1e;
      L_1e:
        if (if-eqz(p13)) goto L_24;
      L_24:
        if (if-eqz(p13)) goto L_2a;
      L_2a:
        if (if-eqz(p13)) goto L_30;
      L_30:
        if (if-eqz(p13)) goto L_36;
      L_36:
        if (if-eqz(p13)) goto L_3c;
      L_3c:
        if (if-eqz(p12)) goto L_42;
      L_42:
        p0.copy(title, pricePaid, expirationOrRenewal, product, store, isSubscription, managementURL, isExpired, isTrial, isCancelled, isLifetime);
        return PurchaseInformation.copy(..);
    }

    public final String component1() {
        return title;
    }

    public final boolean component10() {
        return isCancelled;
    }

    public final boolean component11() {
        return isLifetime;
    }

    public final PriceDetails component2() {
        return pricePaid;
    }

    public final ExpirationOrRenewal component3() {
        return expirationOrRenewal;
    }

    public final StoreProduct component4() {
        return product;
    }

    public final Store component5() {
        return store;
    }

    public final boolean component6() {
        return isSubscription;
    }

    public final Uri component7() {
        return managementURL;
    }

    public final boolean component8() {
        return isExpired;
    }

    public final boolean component9() {
        return isTrial;
    }

    public final PurchaseInformation copy(String p0, PriceDetails p1, ExpirationOrRenewal p2, StoreProduct p3, Store p4, boolean p5, Uri p6, boolean p7, boolean p8, boolean p9, boolean p10) {
        p1.getClass();
        p4.getClass();
        new PurchaseInformation(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return new PurchaseInformation(..);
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
        Intrinsics.c(pricePaid, pricePaid);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(expirationOrRenewal, expirationOrRenewal);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(product, product);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        if (if-eq(store, store)) goto L_3f;
        return 0;
      L_3f:
        if (if-eq(isSubscription, isSubscription)) goto L_46;
        return 0;
      L_46:
        Intrinsics.c(managementURL, managementURL);
        if (if-nez(Intrinsics.c(..))) goto L_51;
        return 0;
      L_51:
        if (if-eq(isExpired, isExpired)) goto L_58;
        return 0;
      L_58:
        if (if-eq(isTrial, isTrial)) goto L_5f;
        return 0;
      L_5f:
        if (if-eq(isCancelled, isCancelled)) goto L_66;
        return 0;
      L_66:
        if (if-eq(isLifetime, isLifetime)) goto L_6d;
        return 0;
      L_6d:
        return 1;
    }

    public final String expirationString(String p0, CustomerCenterConfigData$Localization p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(isExpired)) goto L_17;
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.PURCHASE_INFO_EXPIRED_ON_DATE);
        d.r(CustomerCenterConfigData$Localization.commonLocalizedString(..), "{{ date }}", p0);
        return d.r(..);
      L_17:
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.PURCHASE_INFO_EXPIRES_ON_DATE);
        d.r(CustomerCenterConfigData$Localization.commonLocalizedString(..), "{{ date }}", p0);
        return d.r(..);
    }

    public final ExpirationOrRenewal getExpirationOrRenewal() {
        return expirationOrRenewal;
    }

    public final Uri getManagementURL() {
        return managementURL;
    }

    public final PriceDetails getPricePaid() {
        return pricePaid;
    }

    public final StoreProduct getProduct() {
        return product;
    }

    public final Store getStore() {
        return store;
    }

    public final String getTitle() {
        return title;
    }

    public int hashCode() {
        if (if-nez(title)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        pricePaid.hashCode();
        if (if-nez(expirationOrRenewal)) goto L_1c;
      L_1c:
        0.hashCode();
      L_20:
        if (if-nez(product)) goto L_28;
      L_28:
        0.hashCode();
      L_2c:
        store.hashCode();
        xp5.e(Object.hashCode(..), 31, isSubscription);
        if (if-nez(managementURL)) goto L_41;
      L_41:
        managementURL.hashCode();
      L_45:
        xp5.e(xp5.e(..), 31, isExpired);
        xp5.e(xp5.e(..), 31, isTrial);
        xp5.e(xp5.e(..), 31, isCancelled);
        Boolean.hashCode(isLifetime);
        return Boolean.hashCode(..);
    }

    public final boolean isCancelled() {
        return isCancelled;
    }

    public final boolean isExpired() {
        return isExpired;
    }

    public final boolean isLifetime() {
        return isLifetime;
    }

    public final boolean isSubscription() {
        return isSubscription;
    }

    public final boolean isTrial() {
        return isTrial;
    }

    public final String renewalString(String p0, CustomerCenterConfigData$Localization p1) {
        p0.getClass();
        p1.getClass();
        Intrinsics.c(pricePaid, PriceDetails$Free.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_12;
      L_12:
        Intrinsics.c(pricePaid, PriceDetails$Unknown.INSTANCE);
      L_18:
        if (if-eqz(Intrinsics.c(..))) goto L_27;
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.RENEWS_ON_DATE);
        d.r(CustomerCenterConfigData$Localization.commonLocalizedString(..), "{{ date }}", p0);
        return d.r(..);
      L_27:
        if (if-eqz(pricePaid)) goto L_50;
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.LAST_CHARGE_WAS);
        pricePaid.getPrice();
        d.r(CustomerCenterConfigData$Localization.commonLocalizedString(..), "{{ price }}", PriceDetails$Paid.getPrice(..));
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.NEXT_BILLING_DATE_ON);
        d.r(CustomerCenterConfigData$Localization.commonLocalizedString(..), "{{ date }}", p0);
        sx2.h(10, d.r(..), d.r(..));
        return sx2.h(..);
      L_50:
        ra0.d();
        return 0;
    }

    public final void setSubscription(boolean p0) {
        isSubscription = p0;
        return;
    }

    public String toString() {
        new StringBuilder("PurchaseInformation(title=");
        new StringBuilder(..).append(title);
        new StringBuilder(..).append(", pricePaid=");
        new StringBuilder(..).append(pricePaid);
        new StringBuilder(..).append(", expirationOrRenewal=");
        new StringBuilder(..).append(expirationOrRenewal);
        new StringBuilder(..).append(", product=");
        new StringBuilder(..).append(product);
        new StringBuilder(..).append(", store=");
        new StringBuilder(..).append(store);
        new StringBuilder(..).append(", isSubscription=");
        new StringBuilder(..).append(isSubscription);
        new StringBuilder(..).append(", managementURL=");
        new StringBuilder(..).append(managementURL);
        new StringBuilder(..).append(", isExpired=");
        new StringBuilder(..).append(isExpired);
        new StringBuilder(..).append(", isTrial=");
        new StringBuilder(..).append(isTrial);
        new StringBuilder(..).append(", isCancelled=");
        new StringBuilder(..).append(isCancelled);
        new StringBuilder(..).append(", isLifetime=");
        sx2.s(new StringBuilder(..), isLifetime, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.PurchaseInformationKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class PurchaseInformationKt {
    public static final boolean access$determineCancellationStatus(EntitlementInfo p0, TransactionDetails p1) {
        PurchaseInformationKt.determineCancellationStatus(p0, p1);
        return PurchaseInformationKt.determineCancellationStatus(..);
    }

    public static final ExpirationOrRenewal access$determineExpirationOrRenewal(EntitlementInfo p0, TransactionDetails p1, DateFormatter p2, Locale p3) {
        PurchaseInformationKt.determineExpirationOrRenewal(p0, p1, p2, p3);
        return PurchaseInformationKt.determineExpirationOrRenewal(..);
    }

    public static final boolean access$determineLifetimeStatus(EntitlementInfo p0, TransactionDetails p1) {
        PurchaseInformationKt.determineLifetimeStatus(p0, p1);
        return PurchaseInformationKt.determineLifetimeStatus(..);
    }

    public static final PriceDetails access$determinePrice(StoreProduct p0, TransactionDetails p1) {
        PurchaseInformationKt.determinePrice(p0, p1);
        return PurchaseInformationKt.determinePrice(..);
    }

    public static final String access$determineTitle(EntitlementInfo p0, StoreProduct p1, TransactionDetails p2, CustomerCenterConfigData$Localization p3) {
        PurchaseInformationKt.determineTitle(p0, p1, p2, p3);
        return PurchaseInformationKt.determineTitle(..);
    }

    public static final boolean access$determineTrialStatus(EntitlementInfo p0, TransactionDetails p1) {
        PurchaseInformationKt.determineTrialStatus(p0, p1);
        return PurchaseInformationKt.determineTrialStatus(..);
    }

    private static final boolean determineCancellationStatus(EntitlementInfo p0, TransactionDetails p1) {
        if (if-eqz(p0)) goto L_12;
        p0.getUnsubscribeDetectedAt();
        if (if-eqz(EntitlementInfo.getUnsubscribeDetectedAt(..))) goto L_12;
        p0.getWillRenew();
        if (if-nez(EntitlementInfo.getWillRenew(..))) goto L_12;
      L_12:
      L_13:
        if (if-eqz(EntitlementInfo.getUnsubscribeDetectedAt(..))) goto L_1a;
      L_1a:
      L_1b:
        if (if-eqz(0)) goto L_23;
        0.getWillRenew();
      L_23:
      L_24:
        if (if-nez(0)) goto L_2a;
        if (if-eqz(0)) goto L_29;
      L_29:
        return 0;
      L_2a:
        return 1;
    }

    private static final ExpirationOrRenewal determineExpirationOrRenewal(EntitlementInfo p0, TransactionDetails p1, DateFormatter p2, Locale p3) {
        if (if-eqz(p0)) goto L_f;
        PurchaseInformationKt.renewalDate(p0, p2, p3);
        if (if-eqz(PurchaseInformationKt.renewalDate(..))) goto L_f;
        new ExpirationOrRenewal$Renewal(PurchaseInformationKt.renewalDate(..));
      L_f:
        if (if-eqz(new ExpirationOrRenewal$Renewal(..))) goto L_1e;
        PurchaseInformationKt.expirationDate(new ExpirationOrRenewal$Renewal(..), p2, p3);
        if (if-eqz(PurchaseInformationKt.expirationDate(..))) goto L_1e;
        new ExpirationOrRenewal$Expiration(PurchaseInformationKt.expirationDate(..));
      L_1e:
      L_1f:
        PurchaseInformationKt.renewalDate(p1, p2, p3);
        if (if-eqz(PurchaseInformationKt.renewalDate(..))) goto L_2b;
        new ExpirationOrRenewal$Renewal(PurchaseInformationKt.renewalDate(..));
      L_2b:
        PurchaseInformationKt.expirationDate(p1, p2, p3);
        if (if-eqz(PurchaseInformationKt.expirationDate(..))) goto L_36;
        new ExpirationOrRenewal$Expiration(PurchaseInformationKt.expirationDate(..));
      L_36:
        if (if-nez(0)) goto L_39;
        return new ExpirationOrRenewal$Expiration(..);
      L_39:
        return 0;
    }

    private static final boolean determineLifetimeStatus(EntitlementInfo p0, TransactionDetails p1) {
        if (if-eqz(p0)) goto L_c;
        PurchaseInformationKt.isPromotionalLifetime(p0);
        if (if-ne(PurchaseInformationKt.isPromotionalLifetime(..), 1)) goto L_c;
      L_c:
      L_d:
        if (if-nez(v3)) goto L_1d;
        p1.getStore();
        if (if-eq(TransactionDetails.getStore(..), Store.PROMOTIONAL)) goto L_1d;
        if (if-eqz(p0)) goto L_1d;
      L_1d:
      L_1e:
        if (if-nez(0)) goto L_24;
        if (if-eqz(0)) goto L_23;
      L_23:
        return 0;
      L_24:
        return 1;
    }

    private static final PriceDetails determinePrice(StoreProduct p0, TransactionDetails p1) {
        p1.getStore();
        if (if-eq(TransactionDetails.getStore(..), Store.PROMOTIONAL)) goto L_5c;
        p1.getPrice();
        if (if-eqz(TransactionDetails.getPrice(..))) goto L_19;
        TransactionDetails.getPrice(..).getAmountMicros();
        if (if-nez(TransactionDetails.getPrice(..))) goto L_19;
      L_19:
        p1.getPrice();
        if (if-eqz(TransactionDetails.getPrice(..))) goto L_3a;
        TransactionDetails.getPrice(..).getAmountMicros();
        if (if-lez(TransactionDetails.getPrice(..))) goto L_3a;
        p1.getPrice();
        if (if-eqz(TransactionDetails.getPrice(..))) goto L_37;
        TransactionDetails.getPrice(..).getFormatted();
        new PriceDetails$Paid(Price.getFormatted(..));
        return new PriceDetails$Paid(..);
      L_37:
        return PriceDetails$Unknown.INSTANCE;
      L_3a:
        if (if-eqz(PriceDetails$Unknown.INSTANCE)) goto L_59;
        PriceDetails$Unknown.INSTANCE.getPrice();
        StoreProduct.getPrice(..).getAmountMicros();
        if (if-nez(StoreProduct.getPrice(..))) goto L_4b;
        return PriceDetails$Free.INSTANCE;
      L_4b:
        PriceDetails$Free.INSTANCE.getPrice();
        StoreProduct.getPrice(..).getFormatted();
        new PriceDetails$Paid(Price.getFormatted(..));
        return new PriceDetails$Paid(..);
      L_59:
        return PriceDetails$Unknown.INSTANCE;
      L_5c:
        return PriceDetails$Free.INSTANCE;
    }

    private static final String determineTitle(EntitlementInfo p0, StoreProduct p1, TransactionDetails p2, CustomerCenterConfigData$Localization p3) {
        p2.getStore();
        if (if-ne(TransactionDetails.getStore(..), Store.PROMOTIONAL)) goto L_f;
        if (if-eqz(p0)) goto L_f;
        p0.getIdentifier();
        return EntitlementInfo.getIdentifier(..);
      L_f:
        if (if-eqz(p1)) goto L_19;
        p1.getTitle();
        if (if-nez(StoreProduct.getTitle(..))) goto L_18;
      L_18:
        return StoreProduct.getTitle(..);
      L_19:
        if (if-eqz(StoreProduct.getTitle(..))) goto L_24;
        p3.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.TYPE_SUBSCRIPTION);
        return CustomerCenterConfigData$Localization.commonLocalizedString(..);
      L_24:
        if (if-eqz(CustomerCenterConfigData$Localization.commonLocalizedString(..))) goto L_2f;
        p3.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.TYPE_ONE_TIME_PURCHASE);
        return CustomerCenterConfigData$Localization.commonLocalizedString(..);
      L_2f:
        ra0.d();
        return 0;
    }

    private static final boolean determineTrialStatus(EntitlementInfo p0, TransactionDetails p1) {
        if (if-eqz(p0)) goto L_8;
        p0.getPeriodType();
      L_8:
      L_9:
        if (if-eq(0, PeriodType.TRIAL)) goto L_20;
        if (if-eqz(0)) goto L_15;
      L_15:
        if (if-eqz(p1)) goto L_1e;
        p1.isTrial();
        if (if-ne(TransactionDetails$Subscription.isTrial(..), 1)) goto L_1e;
      L_1e:
        return 0;
      L_20:
        return 1;
    }

    private static final String expirationDate(EntitlementInfo p0, DateFormatter p1, Locale p2) {
        PurchaseInformationKt.isPromotionalLifetime(p0);
        if (if-nez(PurchaseInformationKt.isPromotionalLifetime(..))) goto L_1d;
        p0.getWillRenew();
        if (if-eqz(EntitlementInfo.getWillRenew(..))) goto L_12;
        p0.isActive();
        if (if-nez(EntitlementInfo.isActive(..))) goto L_1d;
      L_12:
        p0.getExpirationDate();
        if (if-eqz(EntitlementInfo.getExpirationDate(..))) goto L_1d;
        p1.format(EntitlementInfo.getExpirationDate(..), p2);
        return DateFormatter.format(..);
      L_1d:
        return 0;
    }

    private static final String expirationDate(TransactionDetails p0, DateFormatter p1, Locale p2) {
        if (if-eqz(v0)) goto L_2a;
        p0.getExpiresDate();
        if (if-eqz(TransactionDetails$Subscription.getExpiresDate(..))) goto L_2a;
        p0.getClass();
        PurchaseInformationKt.isExpiringOrExpired(p0);
        if (if-eqz(PurchaseInformationKt.isExpiringOrExpired(..))) goto L_2a;
        p0.getClass();
        p0.getExpiresDate();
        Object.getClass();
        p1.format(TransactionDetails$Subscription.getExpiresDate(..), p2);
        return DateFormatter.format(..);
      L_2a:
        return 0;
    }

    private static final boolean isExpiringOrExpired(TransactionDetails$Subscription p0) {
        p0.getWillRenew();
        if (if-eqz(TransactionDetails$Subscription.getWillRenew(..))) goto L_f;
        p0.isActive();
        if (if-nez(TransactionDetails$Subscription.isActive(..))) goto L_d;
      L_d:
        return 0;
      L_f:
        return 1;
    }

    private static final boolean isPromotionalLifetime(EntitlementInfo p0) {
        p0.getStore();
        if (if-ne(EntitlementInfo.getStore(..), Store.PROMOTIONAL)) goto L_17;
        p0.getProductIdentifier();
        d.m(EntitlementInfo.getProductIdentifier(..), "_lifetime", 0);
        if (if-eqz(d.m(..))) goto L_17;
        return 1;
      L_17:
        return 0;
    }

    private static final String renewalDate(EntitlementInfo p0, DateFormatter p1, Locale p2) {
        p0.getWillRenew();
        if (if-eqz(EntitlementInfo.getWillRenew(..))) goto L_17;
        PurchaseInformationKt.isPromotionalLifetime(p0);
        if (if-nez(PurchaseInformationKt.isPromotionalLifetime(..))) goto L_17;
        p0.getExpirationDate();
        if (if-eqz(EntitlementInfo.getExpirationDate(..))) goto L_17;
        p1.format(EntitlementInfo.getExpirationDate(..), p2);
        return DateFormatter.format(..);
      L_17:
        return 0;
    }

    private static final String renewalDate(TransactionDetails p0, DateFormatter p1, Locale p2) {
        if (if-eqz(v0)) goto L_1b;
        p0.getWillRenew();
        if (if-eqz(TransactionDetails$Subscription.getWillRenew(..))) goto L_1b;
        p0.getExpiresDate();
        if (if-eqz(TransactionDetails$Subscription.getExpiresDate(..))) goto L_1b;
        p0.getExpiresDate();
        p1.format(TransactionDetails$Subscription.getExpiresDate(..), p2);
        return DateFormatter.format(..);
      L_1b:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.CustomerCenterState$Error
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class CustomerCenterState$Error extends CustomerCenterState {
    public static final int $stable;
    private final PurchasesError error;

    public CustomerCenterState$Error(PurchasesError p0) {
        p0.getClass();
        new CustomerCenterState(0, 1, 0);
        error = p0;
        return;
    }

    public static CustomerCenterState$Error copy$default(CustomerCenterState$Error p0, PurchasesError p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(error);
        return CustomerCenterState$Error.copy(..);
    }

    public final PurchasesError component1() {
        return error;
    }

    public final CustomerCenterState$Error copy(PurchasesError p0) {
        p0.getClass();
        new CustomerCenterState$Error(p0);
        return new CustomerCenterState$Error(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(error, error);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final PurchasesError getError() {
        return error;
    }

    public int hashCode() {
        error.hashCode();
        return PurchasesError.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Error(error=");
        new StringBuilder(..).append(error);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.CustomerCenterState$Loading
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class CustomerCenterState$Loading extends CustomerCenterState {
    public static final int $stable;
    public static final CustomerCenterState$Loading INSTANCE;

    static <clinit>() {
        new CustomerCenterState$Loading();
        INSTANCE = new CustomerCenterState$Loading(..);
        return;
    }

    private CustomerCenterState$Loading() {
        new CustomerCenterState(0, 1, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.CustomerCenterState$NavigationButtonType
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class CustomerCenterState$NavigationButtonType extends Enum {
    private static final CustomerCenterState$NavigationButtonType[] $VALUES;
    public static final CustomerCenterState$NavigationButtonType BACK;
    public static final CustomerCenterState$NavigationButtonType CLOSE;

    private static final CustomerCenterState$NavigationButtonType[] $values() {
        return v0;
    }

    static <clinit>() {
        new CustomerCenterState$NavigationButtonType("BACK", 0);
        BACK = new CustomerCenterState$NavigationButtonType(..);
        new CustomerCenterState$NavigationButtonType("CLOSE", 1);
        CLOSE = new CustomerCenterState$NavigationButtonType(..);
        CustomerCenterState$NavigationButtonType.$values();
        $VALUES = CustomerCenterState$NavigationButtonType.$values(..);
        return;
    }

    private CustomerCenterState$NavigationButtonType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static CustomerCenterState$NavigationButtonType valueOf(String p0) {
        Enum.valueOf(CustomerCenterState$NavigationButtonType.class, p0);
        return Enum.valueOf(..);
    }

    public static CustomerCenterState$NavigationButtonType[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.CustomerCenterState$NotLoaded
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class CustomerCenterState$NotLoaded extends CustomerCenterState {
    public static final int $stable;
    public static final CustomerCenterState$NotLoaded INSTANCE;

    static <clinit>() {
        new CustomerCenterState$NotLoaded();
        INSTANCE = new CustomerCenterState$NotLoaded(..);
        return;
    }

    private CustomerCenterState$NotLoaded() {
        new CustomerCenterState(0, 1, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.CustomerCenterState$Success
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class CustomerCenterState$Success extends CustomerCenterState {
    public static final int $stable = 8;
    private final CustomerCenterConfigData customerCenterConfigData;
    private final List detailScreenPaths;
    private final boolean isRefreshing;
    private final List mainScreenPaths;
    private final CustomerCenterState$NavigationButtonType navigationButtonType;
    private final CustomerCenterNavigationState navigationState;
    private final Offering noActiveScreenOffering;
    private final List purchases;
    private final RestorePurchasesState restorePurchasesState;
    private final boolean showSupportTicketSuccessSnackbar;
    private final VirtualCurrencies virtualCurrencies;

    public CustomerCenterState$Success(CustomerCenterConfigData p0, List p1, List p2, List p3, RestorePurchasesState p4, Offering p5, CustomerCenterNavigationState p6, CustomerCenterState$NavigationButtonType p7, VirtualCurrencies p8, boolean p9, boolean p10) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p6.getClass();
        p7.getClass();
        new CustomerCenterState(p7, 0);
        customerCenterConfigData = p0;
        purchases = p1;
        mainScreenPaths = p2;
        detailScreenPaths = p3;
        restorePurchasesState = p4;
        noActiveScreenOffering = p5;
        navigationState = p6;
        navigationButtonType = p7;
        virtualCurrencies = p8;
        showSupportTicketSuccessSnackbar = p9;
        isRefreshing = p10;
        return;
    }

    public CustomerCenterState$Success(CustomerCenterConfigData p0, List p1, List p2, List p3, RestorePurchasesState p4, Offering p5, CustomerCenterNavigationState p6, CustomerCenterState$NavigationButtonType p7, VirtualCurrencies p8, boolean p9, boolean p10, int p11, DefaultConstructorMarker p12) {
        if (if-eqz(v1)) goto L_8;
      L_8:
        if (if-eqz(EmptyList.d)) goto L_11;
      L_11:
      L_13:
        if (if-eqz(EmptyList.d)) goto L_1b;
      L_1b:
      L_1d:
        if (if-eqz(EmptyList.d)) goto L_24;
      L_24:
      L_26:
        if (if-eqz(EmptyList.d)) goto L_2c;
      L_2c:
      L_2e:
        if (if-eqz(EmptyList.d)) goto L_4e;
        EmptyList.d.isEmpty();
        p0.getManagementScreen();
        if (if-eqz(CustomerCenterConfigData.getManagementScreen(..))) goto L_46;
        CustomerCenterConfigData$Screen.getTitle();
      L_46:
      L_47:
        new CustomerCenterNavigationState(v8, 0, 0, 4, 0);
      L_4e:
      L_50:
        if (if-eqz(CustomerCenterConfigData$Screen.getTitle(..))) goto L_58;
      L_58:
      L_5a:
        if (if-eqz(CustomerCenterState$NavigationButtonType.CLOSE)) goto L_60;
      L_60:
      L_62:
        if (if-eqz(CustomerCenterState$NavigationButtonType.CLOSE)) goto L_69;
      L_69:
      L_6b:
        if (if-eqz(CustomerCenterState$NavigationButtonType.CLOSE)) goto L_73;
      L_70:
      L_73:
      L_76:
        new CustomerCenterState$Success(p0, EmptyList.d, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static CustomerCenterState$Success copy$default(CustomerCenterState$Success p0, CustomerCenterConfigData p1, List p2, List p3, List p4, RestorePurchasesState p5, Offering p6, CustomerCenterNavigationState p7, CustomerCenterState$NavigationButtonType p8, VirtualCurrencies p9, boolean p10, boolean p11, int p12, Object p13) {
        if (if-eqz(p13)) goto L_6;
      L_6:
        if (if-eqz(p13)) goto L_c;
      L_c:
        if (if-eqz(p13)) goto L_12;
      L_12:
        if (if-eqz(p13)) goto L_18;
      L_18:
        if (if-eqz(p13)) goto L_1e;
      L_1e:
        if (if-eqz(p13)) goto L_24;
      L_24:
        if (if-eqz(p13)) goto L_2a;
      L_2a:
        if (if-eqz(p13)) goto L_30;
      L_30:
        if (if-eqz(p13)) goto L_36;
      L_36:
        if (if-eqz(p13)) goto L_3c;
      L_3c:
        if (if-eqz(p12)) goto L_42;
      L_42:
        p0.copy(customerCenterConfigData, purchases, mainScreenPaths, detailScreenPaths, restorePurchasesState, noActiveScreenOffering, navigationState, navigationButtonType, virtualCurrencies, showSupportTicketSuccessSnackbar, isRefreshing);
        return CustomerCenterState$Success.copy(..);
    }

    public final CustomerCenterConfigData component1() {
        return customerCenterConfigData;
    }

    public final boolean component10() {
        return showSupportTicketSuccessSnackbar;
    }

    public final boolean component11() {
        return isRefreshing;
    }

    public final List component2() {
        return purchases;
    }

    public final List component3() {
        return mainScreenPaths;
    }

    public final List component4() {
        return detailScreenPaths;
    }

    public final RestorePurchasesState component5() {
        return restorePurchasesState;
    }

    public final Offering component6() {
        return noActiveScreenOffering;
    }

    public final CustomerCenterNavigationState component7() {
        return navigationState;
    }

    public final CustomerCenterState$NavigationButtonType component8() {
        return navigationButtonType;
    }

    public final VirtualCurrencies component9() {
        return virtualCurrencies;
    }

    public final CustomerCenterState$Success copy(CustomerCenterConfigData p0, List p1, List p2, List p3, RestorePurchasesState p4, Offering p5, CustomerCenterNavigationState p6, CustomerCenterState$NavigationButtonType p7, VirtualCurrencies p8, boolean p9, boolean p10) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p6.getClass();
        p7.getClass();
        new CustomerCenterState$Success(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return new CustomerCenterState$Success(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(customerCenterConfigData, customerCenterConfigData);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(purchases, purchases);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(mainScreenPaths, mainScreenPaths);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(detailScreenPaths, detailScreenPaths);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        if (if-eq(restorePurchasesState, restorePurchasesState)) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(noActiveScreenOffering, noActiveScreenOffering);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(navigationState, navigationState);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        if (if-eq(navigationButtonType, navigationButtonType)) goto L_5c;
        return 0;
      L_5c:
        Intrinsics.c(virtualCurrencies, virtualCurrencies);
        if (if-nez(Intrinsics.c(..))) goto L_67;
        return 0;
      L_67:
        if (if-eq(showSupportTicketSuccessSnackbar, showSupportTicketSuccessSnackbar)) goto L_6e;
        return 0;
      L_6e:
        if (if-eq(isRefreshing, isRefreshing)) goto L_75;
        return 0;
      L_75:
        return 1;
    }

    public final CustomerCenterDestination getCurrentDestination() {
        navigationState.getCurrentDestination();
        return CustomerCenterNavigationState.getCurrentDestination(..);
    }

    public final CustomerCenterConfigData getCustomerCenterConfigData() {
        return customerCenterConfigData;
    }

    public final List getDetailScreenPaths() {
        return detailScreenPaths;
    }

    public final List getMainScreenPaths() {
        return mainScreenPaths;
    }

    public CustomerCenterState$NavigationButtonType getNavigationButtonType() {
        return navigationButtonType;
    }

    public final CustomerCenterNavigationState getNavigationState() {
        return navigationState;
    }

    public final Offering getNoActiveScreenOffering() {
        return noActiveScreenOffering;
    }

    public final List getPurchases() {
        return purchases;
    }

    public final RestorePurchasesState getRestorePurchasesState() {
        return restorePurchasesState;
    }

    public final boolean getShowSupportTicketSuccessSnackbar() {
        return showSupportTicketSuccessSnackbar;
    }

    public final VirtualCurrencies getVirtualCurrencies() {
        return virtualCurrencies;
    }

    public int hashCode() {
        customerCenterConfigData.hashCode();
        xp5.d(CustomerCenterConfigData.hashCode(..), 31, purchases);
        xp5.d(xp5.d(..), 31, mainScreenPaths);
        xp5.d(xp5.d(..), 31, detailScreenPaths);
        if (if-nez(restorePurchasesState)) goto L_22;
      L_22:
        0.hashCode();
      L_26:
        if (if-nez(noActiveScreenOffering)) goto L_2e;
      L_2e:
        0.hashCode();
      L_32:
        navigationState.hashCode();
        navigationButtonType.hashCode();
        if (if-nez(virtualCurrencies)) goto L_49;
      L_49:
        VirtualCurrencies.hashCode();
      L_4d:
        xp5.e(Object.hashCode(..), 31, showSupportTicketSuccessSnackbar);
        Boolean.hashCode(isRefreshing);
        return Boolean.hashCode(..);
    }

    public final boolean isRefreshing() {
        return isRefreshing;
    }

    public String toString() {
        new StringBuilder("Success(customerCenterConfigData=");
        new StringBuilder(..).append(customerCenterConfigData);
        new StringBuilder(..).append(", purchases=");
        new StringBuilder(..).append(purchases);
        new StringBuilder(..).append(", mainScreenPaths=");
        new StringBuilder(..).append(mainScreenPaths);
        new StringBuilder(..).append(", detailScreenPaths=");
        new StringBuilder(..).append(detailScreenPaths);
        new StringBuilder(..).append(", restorePurchasesState=");
        new StringBuilder(..).append(restorePurchasesState);
        new StringBuilder(..).append(", noActiveScreenOffering=");
        new StringBuilder(..).append(noActiveScreenOffering);
        new StringBuilder(..).append(", navigationState=");
        new StringBuilder(..).append(navigationState);
        new StringBuilder(..).append(", navigationButtonType=");
        new StringBuilder(..).append(navigationButtonType);
        new StringBuilder(..).append(", virtualCurrencies=");
        new StringBuilder(..).append(virtualCurrencies);
        new StringBuilder(..).append(", showSupportTicketSuccessSnackbar=");
        new StringBuilder(..).append(showSupportTicketSuccessSnackbar);
        new StringBuilder(..).append(", isRefreshing=");
        sx2.s(new StringBuilder(..), isRefreshing, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.ExpirationOrRenewal$Expiration
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class ExpirationOrRenewal$Expiration extends ExpirationOrRenewal {
    public static final int $stable;
    private final String date;

    public ExpirationOrRenewal$Expiration(String p0) {
        p0.getClass();
        new ExpirationOrRenewal(0);
        date = p0;
        return;
    }

    public static ExpirationOrRenewal$Expiration copy$default(ExpirationOrRenewal$Expiration p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(date);
        return ExpirationOrRenewal$Expiration.copy(..);
    }

    public final String component1() {
        return date;
    }

    public final ExpirationOrRenewal$Expiration copy(String p0) {
        p0.getClass();
        new ExpirationOrRenewal$Expiration(p0);
        return new ExpirationOrRenewal$Expiration(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(date, date);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getDate() {
        return date;
    }

    public int hashCode() {
        date.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Expiration(date=");
        sx2.r(new StringBuilder(..), date, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.ExpirationOrRenewal$Renewal
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class ExpirationOrRenewal$Renewal extends ExpirationOrRenewal {
    public static final int $stable;
    private final String date;

    public ExpirationOrRenewal$Renewal(String p0) {
        p0.getClass();
        new ExpirationOrRenewal(0);
        date = p0;
        return;
    }

    public static ExpirationOrRenewal$Renewal copy$default(ExpirationOrRenewal$Renewal p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(date);
        return ExpirationOrRenewal$Renewal.copy(..);
    }

    public final String component1() {
        return date;
    }

    public final ExpirationOrRenewal$Renewal copy(String p0) {
        p0.getClass();
        new ExpirationOrRenewal$Renewal(p0);
        return new ExpirationOrRenewal$Renewal(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(date, date);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getDate() {
        return date;
    }

    public int hashCode() {
        date.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Renewal(date=");
        sx2.r(new StringBuilder(..), date, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.PathUtils$sortPathsByButtonPriority$$inlined$sortedBy$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class PathUtils$sortPathsByButtonPriority$$inlined$sortedBy$1 {
    public PathUtils$sortPathsByButtonPriority$$inlined$sortedBy$1() {
        new Object();
        return;
    }

    public final int compare(Object p0, Object p1) {
        PathUtils.INSTANCE.getButtonStyleForPath(p0);
        PathUtils.getButtonStyleForPath(..).ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_1d;
        if (if-ne(Enum.ordinal(..), 2)) goto L_19;
      L_19:
        ra0.d();
        return 0;
      L_1d:
      L_1e:
        Integer.valueOf(0);
        PathUtils.INSTANCE.getButtonStyleForPath(p1);
        PathUtils.getButtonStyleForPath(..).ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_38;
        if (if-ne(Enum.ordinal(..), 2)) goto L_34;
      L_34:
        ra0.d();
        return 1;
      L_38:
        Integer.valueOf(1);
        Integer.valueOf(..).compareTo(Integer.valueOf(..));
        return Comparable.compareTo(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.PriceDetails$Free
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class PriceDetails$Free extends PriceDetails {
    public static final int $stable;
    public static final PriceDetails$Free INSTANCE;

    static <clinit>() {
        new PriceDetails$Free();
        INSTANCE = new PriceDetails$Free(..);
        return;
    }

    private PriceDetails$Free() {
        new PriceDetails(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.PriceDetails$Paid
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class PriceDetails$Paid extends PriceDetails {
    public static final int $stable;
    private final String price;

    public PriceDetails$Paid(String p0) {
        p0.getClass();
        new PriceDetails(0);
        price = p0;
        return;
    }

    public static PriceDetails$Paid copy$default(PriceDetails$Paid p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(price);
        return PriceDetails$Paid.copy(..);
    }

    public final String component1() {
        return price;
    }

    public final PriceDetails$Paid copy(String p0) {
        p0.getClass();
        new PriceDetails$Paid(p0);
        return new PriceDetails$Paid(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(price, price);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getPrice() {
        return price;
    }

    public int hashCode() {
        price.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Paid(price=");
        sx2.r(new StringBuilder(..), price, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.data.PriceDetails$Unknown
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.data;

public final class PriceDetails$Unknown extends PriceDetails {
    public static final int $stable;
    public static final PriceDetails$Unknown INSTANCE;

    static <clinit>() {
        new PriceDetails$Unknown();
        INSTANCE = new PriceDetails$Unknown(..);
        return;
    }

    private PriceDetails$Unknown() {
        new PriceDetails(0);
        return;
    }

}

