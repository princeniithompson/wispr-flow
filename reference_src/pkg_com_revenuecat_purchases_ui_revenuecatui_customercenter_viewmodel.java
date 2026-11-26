// Package bundle: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel (35 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModel
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

public abstract class CustomerCenterViewModel {
    public static Object loadAndDisplayPromotionalOffer$default(CustomerCenterViewModel p0, Context p1, StoreProduct p2, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p3, CustomerCenterConfigData$HelpPath p4, PurchaseInformation p5, nv0 p6, int p7, Object p8) {
        if (if-nez(p8)) goto L_13;
        if (if-eqz(p7)) goto L_7;
      L_7:
        p0.loadAndDisplayPromotionalOffer(p1, p2, p3, p4, 0, p6);
        return CustomerCenterViewModel.loadAndDisplayPromotionalOffer(..);
      L_13:
        ts3.m("Super calls with default arguments not supported in this target, function: loadAndDisplayPromotionalOffer");
        return 0;
    }

    public static void openURL$default(CustomerCenterViewModel p0, Context p1, String p2, CustomerCenterConfigData$HelpPath$OpenMethod p3, int p4, Object p5) {
        if (if-nez(p5)) goto L_c;
        if (if-eqz(p4)) goto L_8;
      L_8:
        p0.openURL(p1, p2, CustomerCenterConfigData$HelpPath$OpenMethod.EXTERNAL);
        return;
      L_c:
        ts3.m("Super calls with default arguments not supported in this target, function: openURL");
        return;
    }

    public abstract void clearActionError() {
        // native or abstract
    }

    public abstract void contactSupport(Context p0, String p1) {
        // native or abstract
    }

    public abstract void dismissPromotionalOffer(Context p0, CustomerCenterConfigData$HelpPath p1) {
        // native or abstract
    }

    public abstract Object dismissRestoreDialog(nv0 p0) {
        // native or abstract
    }

    public abstract void dismissSupportTicketSuccessSnackbar() {
        // native or abstract
    }

    public abstract zt5 getActionError() {
        // native or abstract
    }

    public abstract StateFlow getState() {
        // native or abstract
    }

    public abstract Object loadAndDisplayPromotionalOffer(Context p0, StoreProduct p1, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p2, CustomerCenterConfigData$HelpPath p3, PurchaseInformation p4, nv0 p5) {
        // native or abstract
    }

    public abstract Object loadCustomerCenter(nv0 p0) {
        // native or abstract
    }

    public abstract Object onAcceptedPromotionalOffer(SubscriptionOption p0, Activity p1, nv0 p2) {
        // native or abstract
    }

    public abstract void onActivityResumed() {
        // native or abstract
    }

    public abstract void onActivityStarted() {
        // native or abstract
    }

    public abstract void onActivityStopped(boolean p0) {
        // native or abstract
    }

    public abstract void onCustomActionSelected(CustomActionData p0) {
        // native or abstract
    }

    public abstract void onNavigationButtonPressed(Context p0, Function0 p1) {
        // native or abstract
    }

    public abstract void openURL(Context p0, String p1, CustomerCenterConfigData$HelpPath$OpenMethod p2) {
        // native or abstract
    }

    public abstract void pathButtonPressed(Context p0, CustomerCenterConfigData$HelpPath p1, PurchaseInformation p2) {
        // native or abstract
    }

    public abstract void refreshColors(fl0 p0, boolean p1) {
        // native or abstract
    }

    public abstract Object refreshCustomerCenter(nv0 p0) {
        // native or abstract
    }

    public abstract void refreshStateIfLocaleChanged() {
        // native or abstract
    }

    public abstract Object restorePurchases(nv0 p0) {
        // native or abstract
    }

    public abstract void selectPurchase(PurchaseInformation p0) {
        // native or abstract
    }

    public abstract void showCreateSupportTicket() {
        // native or abstract
    }

    public abstract void showPaywall(Context p0) {
        // native or abstract
    }

    public abstract void showVirtualCurrencyBalances() {
        // native or abstract
    }

    public abstract void trackImpressionIfNeeded() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelFactory
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

public final class CustomerCenterViewModelFactory extends kp6 {
    public static final int $stable = 8;
    private final fl0 colorScheme;
    private final boolean isDarkMode;
    private final CustomerCenterListener listener;
    private final PurchasesType purchases;

    public CustomerCenterViewModelFactory(PurchasesType p0, fl0 p1, boolean p2, CustomerCenterListener p3) {
        p0.getClass();
        p1.getClass();
        new Object();
        purchases = p0;
        colorScheme = p1;
        isDarkMode = p2;
        listener = p3;
        return;
    }

    public CustomerCenterViewModelFactory(PurchasesType p0, fl0 p1, boolean p2, CustomerCenterListener p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        new CustomerCenterViewModelFactory(p0, p1, p2, 0);
        return;
    }

    public dp6 create(Class p0) {
        p0.getClass();
        new CustomerCenterViewModelImpl(purchases, 0, 0, colorScheme, isDarkMode, listener, 6, 0);
        return new CustomerCenterViewModelImpl(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

public final class CustomerCenterViewModelImpl extends dp6 {
    public static final int $stable = 0;
    public static final CustomerCenterViewModelImpl$Companion Companion = null;
    private static final long STOP_FLOW_TIMEOUT = 5000L;
    private final uy3 _actionError;
    private final MutableStateFlow _colorScheme;
    private final MutableStateFlow _lastLocaleList;
    private final MutableStateFlow _state;
    private final fl0 colorScheme;
    private final DateFormatter dateFormatter;
    private CustomerCenterImpressionEvent$CreationData impressionCreationData;
    private boolean isDarkMode;
    private final CustomerCenterListener listener;
    private final Locale locale;
    private final PurchasesType purchases;
    private boolean shouldRefreshOnResume;
    private final StateFlow state;
    private boolean wasBackgrounded;

    static <clinit>() {
        new CustomerCenterViewModelImpl$Companion(0);
        Companion = new CustomerCenterViewModelImpl$Companion(..);
        $stable = 8;
        return;
    }

    public CustomerCenterViewModelImpl(PurchasesType p0, DateFormatter p1, Locale p2, fl0 p3, boolean p4, CustomerCenterListener p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new dp6();
        purchases = p0;
        dateFormatter = p1;
        locale = p2;
        colorScheme = p3;
        isDarkMode = p4;
        listener = p5;
        new dp6(..).getCurrentLocaleList();
        StateFlowKt.a(CustomerCenterViewModelImpl.getCurrentLocaleList(..));
        _lastLocaleList = StateFlowKt.a(..);
        StateFlowKt.a(p3);
        _colorScheme = StateFlowKt.a(..);
        StateFlowKt.a(CustomerCenterState$NotLoaded.INSTANCE);
        _state = StateFlowKt.a(..);
        new CustomerCenterViewModelImpl$state$1(new dp6(..), 0);
        FlowKt.B(StateFlowKt.a(..), new CustomerCenterViewModelImpl$state$1(..));
        fp6.a(new dp6(..));
        SharingStarted$Companion.a(2);
        FlowKt.G(FlowKt.B(..), fp6.a(..), SharingStarted$Companion.a(..), CustomerCenterState$Loading.INSTANCE);
        state = FlowKt.G(..);
        h.g(0);
        _actionError = h.g(..);
        return;
    }

    public CustomerCenterViewModelImpl(PurchasesType p0, DateFormatter p1, Locale p2, fl0 p3, boolean p4, CustomerCenterListener p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p7)) goto L_9;
        new DefaultDateFormatter();
      L_9:
        if (if-eqz(new DefaultDateFormatter(..))) goto L_15;
        Locale.getDefault();
        Locale.getDefault(..).getClass();
      L_15:
        if (if-eqz(new DefaultDateFormatter(..))) goto L_1b;
      L_1b:
        new CustomerCenterViewModelImpl(p0, new DefaultDateFormatter(..), Locale.getDefault(..), p3, p4, 0);
        return;
    }

    public static final Object access$createPurchaseInformation(CustomerCenterViewModelImpl p0, TransactionDetails p1, EntitlementInfo p2, DateFormatter p3, Locale p4, CustomerCenterConfigData$Localization p5, nv0 p6) {
        p0.createPurchaseInformation(p1, p2, p3, p4, p5, p6);
        return CustomerCenterViewModelImpl.createPurchaseInformation(..);
    }

    public static final Object access$findTargetProduct(CustomerCenterViewModelImpl p0, String p1, String p2, nv0 p3) {
        p0.findTargetProduct(p1, p2, p3);
        return CustomerCenterViewModelImpl.findTargetProduct(..);
    }

    public static final Object access$getPromotionalSubscriptionOption(CustomerCenterViewModelImpl p0, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p1, StoreProduct p2, nv0 p3) {
        p0.getPromotionalSubscriptionOption(p1, p2, p3);
        return CustomerCenterViewModelImpl.getPromotionalSubscriptionOption(..);
    }

    public static final PurchasesType access$getPurchases$p(CustomerCenterViewModelImpl p0) {
        return purchases;
    }

    public static final MutableStateFlow access$get_state$p(CustomerCenterViewModelImpl p0) {
        return _state;
    }

    public static final void access$goBackToMain(CustomerCenterViewModelImpl p0) {
        p0.goBackToMain();
        return;
    }

    public static final void access$handlePaywallError(CustomerCenterViewModelImpl p0, String p1, PurchasesErrorCode p2) {
        p0.handlePaywallError(p1, p2);
        return;
    }

    public static final Object access$handlePromotionalOffer(CustomerCenterViewModelImpl p0, Context p1, StoreProduct p2, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p3, CustomerCenterConfigData$HelpPath p4, PurchaseInformation p5, nv0 p6) {
        p0.handlePromotionalOffer(p1, p2, p3, p4, p5, p6);
        return CustomerCenterViewModelImpl.handlePromotionalOffer(..);
    }

    public static final void access$handleSupportTicketSubmit(CustomerCenterViewModelImpl p0, String p1, String p2, Function0 p3, Function0 p4) {
        p0.handleSupportTicketSubmit(p1, p2, p3, p4);
        return;
    }

    public static final void access$launchPaywallActivity(CustomerCenterViewModelImpl p0, Context p1, Offering p2) {
        p0.launchPaywallActivity(p1, p2);
        return;
    }

    public static final Object access$loadCustomerCenter(CustomerCenterViewModelImpl p0, boolean p1, nv0 p2) {
        p0.loadCustomerCenter(p1, p2);
        return CustomerCenterViewModelImpl.loadCustomerCenter(..);
    }

    public static final Object access$loadPurchases(CustomerCenterViewModelImpl p0, DateFormatter p1, Locale p2, CustomerCenterConfigData$Localization p3, nv0 p4) {
        p0.loadPurchases(p1, p2, p3, p4);
        return CustomerCenterViewModelImpl.loadPurchases(..);
    }

    public static final void access$mainPathAction(CustomerCenterViewModelImpl p0, CustomerCenterConfigData$HelpPath p1, Context p2, PurchaseInformation p3) {
        p0.mainPathAction(p1, p2, p3);
        return;
    }

    public static final void access$notifyListenersForFeedbackSurveyCompleted(CustomerCenterViewModelImpl p0, String p1) {
        p0.notifyListenersForFeedbackSurveyCompleted(p1);
        return;
    }

    public static final Object access$shouldResumeRestorePurchases(CustomerCenterViewModelImpl p0, CustomerCenterListener p1, String p2, nv0 p3) {
        p0.shouldResumeRestorePurchases(p1, p2, p3);
        return CustomerCenterViewModelImpl.shouldResumeRestorePurchases(..);
    }

    public static final void access$trackCustomerCenterEventOptionChosen(CustomerCenterViewModelImpl p0, CustomerCenterConfigData$HelpPath$PathType p1, String p2, String p3) {
        p0.trackCustomerCenterEventOptionChosen(p1, p2, p3);
        return;
    }

    private final TransactionDetails$Subscription asTransactionDetails(SubscriptionInfo p0) {
        p0.getProductIdentifier();
        p0.getProductPlanIdentifier();
        p0.getStore();
        p0.isActive();
        p0.getWillRenew();
        p0.getExpiresDate();
        p0.getPeriodType();
        if (if-ne(SubscriptionInfo.getPeriodType(..), PeriodType.TRIAL)) goto L_25;
      L_23:
      L_25:
      L_27:
        p0.getManagementURL();
        p0.getPrice();
        p0.isSandbox();
        new TransactionDetails$Subscription(SubscriptionInfo.getProductIdentifier(..), SubscriptionInfo.getProductPlanIdentifier(..), SubscriptionInfo.getStore(..), SubscriptionInfo.isActive(..), SubscriptionInfo.getWillRenew(..), SubscriptionInfo.getExpiresDate(..), 1, SubscriptionInfo.getManagementURL(..), SubscriptionInfo.getPrice(..), SubscriptionInfo.isSandbox(..));
        return new TransactionDetails$Subscription(..);
    }

    private final List computeMainScreenPaths(CustomerCenterState$Success p0) {
        p0.getPurchases();
        Collection.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_36;
        p0.getPurchases();
        if (if-eqz(CustomerCenterState$Success.getPurchases(..))) goto L_17;
        Collection.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_17;
      L_17:
        Iterable.iterator();
      L_1b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_36;
        Iterable.iterator(..).next();
        Iterator.next(..).isExpired();
        if (if-nez(PurchaseInformation.isExpired(..))) goto L_1b;
        p0.getCustomerCenterConfigData();
        CustomerCenterConfigData.getManagementScreen();
      L_36:
        p0.getCustomerCenterConfigData();
        CustomerCenterConfigData.getNoActiveScreen();
      L_3e:
        if (if-eqz(CustomerCenterConfigData.getNoActiveScreen(..))) goto L_65;
        p0.getPurchases();
        List.size();
        if (if-ne(List.size(..), 1)) goto L_56;
        p0.getPurchases();
        CollectionsKt.N(CustomerCenterState$Success.getPurchases(..));
      L_56:
      L_57:
        p0.getCustomerCenterConfigData();
        CustomerCenterConfigData.getLocalization();
        CustomerCenterViewModelImpl.supportedPaths(0, CustomerCenterConfigData.getNoActiveScreen(..), CustomerCenterConfigData.getLocalization(..));
        if (if-nez(CustomerCenterViewModelImpl.supportedPaths(..))) goto L_67;
      L_65:
      L_67:
        p0.getPurchases();
        List.size();
        if (if-le(List.size(..), 1)) goto L_77;
        PathUtils.INSTANCE.filterGeneralPaths(EmptyList.d);
      L_77:
        return PathUtils.filterGeneralPaths(..);
    }

    private final Object createPurchaseInformation(TransactionDetails p0, EntitlementInfo p1, DateFormatter p2, Locale p3, CustomerCenterConfigData$Localization p4, nv0 p5) {
        if (if-eqz(v3)) goto L_15;
        if (if-eqz(v6)) goto L_15;
        label = label;
      L_15:
        new CustomerCenterViewModelImpl$createPurchaseInformation$1(this, p5);
      L_1a:
        if (if-eqz(label)) goto L_47;
        if (if-ne(label, 1)) goto L_41;
        b.b(result);
      L_41:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_47:
        b.b(result);
        p0.getStore();
        if (if-ne(TransactionDetails.getStore(..), Store.PLAY_STORE)) goto L_9c;
        p0.getProductIdentifier();
        if (if-eqz(Store.PLAY_STORE)) goto L_60;
      L_60:
      L_61:
        if (if-eqz(0)) goto L_67;
        0.getProductPlanIdentifier();
      L_67:
        L$0 = p0;
        L$1 = p1;
        L$2 = p2;
        L$3 = p3;
        L$4 = p4;
        label = 1;
        purchases.awaitGetProduct(TransactionDetails.getProductIdentifier(..), TransactionDetails$Subscription.getProductPlanIdentifier(..), L$0);
        if (if-ne(PurchasesType.awaitGetProduct(..), L$2)) goto L_7b;
        return L$2;
      L_7b:
      L_7f:
        if (if-nez(PurchasesType.awaitGetProduct(..))) goto L_b8;
        new StringBuilder("Could not find product, loading without product information: ");
        p0.getProductIdentifier();
        new StringBuilder(..).append(TransactionDetails.getProductIdentifier(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
      L_9c:
        new StringBuilder("Active product is not from Google, loading without product information: ");
        p0.getStore();
        new StringBuilder(..).append(TransactionDetails.getStore(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
      L_b8:
        new PurchaseInformation(p1, PurchasesType.awaitGetProduct(..), p0, p2, p3, p4);
        return new PurchaseInformation;
    }

    private final void displayFeedbackSurvey(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey p0, Function1 p1) {
      L_4:
        _state.getValue();
        if (if-eqz(v3)) goto L_43;
        new FeedbackSurveyData(p0, p1);
        p0.getTitle();
        new CustomerCenterDestination$FeedbackSurvey(new FeedbackSurveyData(..), CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey.getTitle(..));
        MutableStateFlow.getValue(..).getNavigationState();
        CustomerCenterNavigationState.push(new CustomerCenterDestination$FeedbackSurvey(..));
        CustomerCenterState$Success.copy$default(MutableStateFlow.getValue(..), 0, 0, 0, 0, 0, 0, CustomerCenterNavigationState.push(..), CustomerCenterState$NavigationButtonType.BACK, 0, 0, 0, 1855, 0);
      L_43:
      L_47:
        _state.d(MutableStateFlow.getValue(..), CustomerCenterState$Success.copy$default(..));
        if (if-eqz(MutableStateFlow.d(..))) goto L_4;
        return;
    }

    private final List findActiveTransactions(CustomerInfo p0) {
        p0.getSubscriptionsByProductIdentifier();
        Map.values();
        new ArrayList();
        Map.values(..).iterator();
      L_13:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2a;
        Iterable.iterator(..).next();
        Iterator.next(..).isActive();
        if (if-eqz(SubscriptionInfo.isActive(..))) goto L_13;
        new ArrayList(..).add(Iterator.next(..));
      L_2a:
        new CustomerCenterViewModelImpl$findActiveTransactions$$inlined$sortedBy$1();
        CollectionsKt.i0(new ArrayList(..), new CustomerCenterViewModelImpl$findActiveTransactions$$inlined$sortedBy$1(..));
        new ArrayList();
        CollectionsKt.i0(..).iterator();
      L_3c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_55;
        Iterable.iterator(..).next();
        Iterator.next(..).getStore();
        if (if-ne(SubscriptionInfo.getStore(..), Store.PLAY_STORE)) goto L_3c;
        new ArrayList(..).add(Iterator.next(..));
      L_55:
        p0.getNonSubscriptionTransactions();
        new ArrayList();
        Iterable.iterator();
      L_62:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_7b;
        Iterable.iterator(..).next();
        Iterator.next(..).getStore();
        if (if-ne(Transaction.getStore(..), Store.PLAY_STORE)) goto L_62;
        new ArrayList(..).add(Iterator.next(..));
      L_7b:
        new ArrayList();
        CollectionsKt.i0(..).iterator();
      L_84:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_9d;
        Iterable.iterator(..).next();
        Iterator.next(..).getStore();
        if (if-eq(SubscriptionInfo.getStore(..), Store.PLAY_STORE)) goto L_84;
        new ArrayList(..).add(Iterator.next(..));
      L_9d:
        p0.getNonSubscriptionTransactions();
        new ArrayList();
        Iterable.iterator();
      L_aa:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_c3;
        Iterable.iterator(..).next();
        Iterator.next(..).getStore();
        if (if-eq(Transaction.getStore(..), Store.PLAY_STORE)) goto L_aa;
        new ArrayList(..).add(Iterator.next(..));
      L_c3:
        CollectionsKt.Z(new ArrayList(..), new ArrayList(..));
        CollectionsKt.Z(new ArrayList(..), CollectionsKt.Z(..));
        CollectionsKt.Z(new ArrayList(..), CollectionsKt.Z(..));
        new ArrayList();
        CollectionsKt.Z(..).iterator();
      L_d8:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_111;
        ArrayList.iterator(..).next();
        if (if-eqz(new ArrayList(..))) goto L_ed;
        CustomerCenterViewModelImpl.asTransactionDetails(Iterator.next(..));
      L_ed:
        if (if-eqz(new ArrayList(..))) goto L_10a;
        Transaction.getProductIdentifier();
        Transaction.getStore();
        Transaction.getPrice();
        Transaction.isSandbox();
        new TransactionDetails$NonSubscription(Transaction.getProductIdentifier(..), Transaction.getStore(..), Transaction.getPrice(..), Transaction.isSandbox(..));
      L_10a:
      L_10b:
        if (if-eqz(0)) goto L_d8;
        new ArrayList(..).add(0);
      L_111:
        return new ArrayList(..);
    }

    private final TransactionDetails$Subscription findLatestExpiredSubscription(CustomerInfo p0) {
        p0.getSubscriptionsByProductIdentifier();
        Map.values();
        new ArrayList();
        Map.values(..).iterator();
      L_13:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_30;
        Iterable.iterator(..).next();
        Iterator.next(..).isActive();
        if (if-nez(SubscriptionInfo.isActive(..))) goto L_13;
        Iterator.next(..).getExpiresDate();
        if (if-eqz(SubscriptionInfo.getExpiresDate(..))) goto L_13;
        new ArrayList(..).add(Iterator.next(..));
      L_30:
        new ArrayList(..).iterator();
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_3d;
      L_3d:
        Iterable.iterator(..).next();
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_48;
      L_48:
        Iterator.next(..).getExpiresDate();
        SubscriptionInfo.getExpiresDate(..).getClass();
      L_52:
        Iterable.iterator(..).next();
        Iterator.next(..).getExpiresDate();
        SubscriptionInfo.getExpiresDate(..).getClass();
        SubscriptionInfo.getExpiresDate(..).compareTo(SubscriptionInfo.getExpiresDate(..));
        if (if-gez(Comparable.compareTo(..))) goto L_68;
      L_68:
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_52;
      L_6e:
        if (if-eqz(Iterator.next(..))) goto L_77;
        CustomerCenterViewModelImpl.asTransactionDetails(Iterator.next(..));
        return CustomerCenterViewModelImpl.asTransactionDetails(..);
      L_77:
        return 0;
    }

    private final Object findTargetProduct(String p0, String p1, nv0 p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new CustomerCenterViewModelImpl$findTargetProduct$1(this, p2);
      L_18:
        if (if-eqz(label)) goto L_2e;
        if (if-ne(label, 1)) goto L_27;
        b.b(result);
      L_27:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_2e:
        b.b(result);
        StringsKt.V(p0, b.b(..), 0, 6);
        CollectionsKt.N(StringsKt.V(..));
        CollectionsKt.P(1, StringsKt.V(..));
        if (if-nez(CollectionsKt.P(..))) goto L_4c;
      L_4c:
      L_4d:
        label = 1;
        purchases.awaitGetProduct(CollectionsKt.N(..), CollectionsKt.P(..), new CustomerCenterViewModelImpl$findTargetProduct$1(..));
        if (if-ne(PurchasesType.awaitGetProduct(..), CoroutineSingletons.d)) goto L_58;
        return CoroutineSingletons.d;
      L_58:
        return PurchasesType.awaitGetProduct(..);
    }

    private final yh3 getCurrentLocaleList() {
        purchases.getPreferredUILocaleOverride();
        if (if-nez(PurchasesType.getPreferredUILocaleOverride(..))) goto L_d;
        yh3.c();
        return yh3.c(..);
      L_d:
        LocaleHelpersKt.createLocaleFromString(yh3.c(..));
        new LocaleList(v0);
        yh3.d(new LocaleList(..));
        return yh3.d(..);
        new StringBuilder("Invalid preferred locale format: ");
        new StringBuilder(..).append(yh3.d(..));
        new StringBuilder(..).append(". Using system default.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        yh3.c();
        return yh3.c(..);
    }

    private final SubscriptionOption getCustomerCenterSubscriptionOption(String p0, StoreProduct p1) {
        p1.getSubscriptionOptions();
        if (if-eqz(StoreProduct.getSubscriptionOptions(..))) goto L_37;
        Iterable.iterator();
      L_b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_35;
        Iterable.iterator(..).next();
        if (if-eqz(v2)) goto L_b;
        Iterator.next(..).getTags();
        SubscriptionOption.getTags(..).contains("rc-customer-center");
        if (if-eqz(List.contains(..))) goto L_b;
        Iterator.next(..).getOfferId();
        Intrinsics.c(GoogleSubscriptionOption.getOfferId(..), p0);
        if (if-eqz(Intrinsics.c(..))) goto L_b;
      L_35:
      L_37:
        return Iterator.next(..);
    }

    private final Object getPromotionalSubscriptionOption(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p0, StoreProduct p1, nv0 p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new CustomerCenterViewModelImpl$getPromotionalSubscriptionOption$1(this, p2);
      L_18:
        if (if-eqz(label)) goto L_3e;
        if (if-ne(label, 1)) goto L_38;
        b.b(result);
      L_38:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_3e:
        b.b(result);
        GoogleStoreProductKt.getGoogleProduct(L$1);
        L$0.getCrossProductPromotions();
        L$1.getId();
        Map.get(StoreProduct.getId(..));
        if (if-nez(Map.get(..))) goto L_84;
        if (if-eqz(GoogleStoreProductKt.getGoogleProduct(..))) goto L_66;
        L$0.getCrossProductPromotions();
        GoogleStoreProduct.getProductId();
        Map.get(GoogleStoreProduct.getProductId(..));
      L_66:
      L_67:
        if (if-nez(0)) goto L_84;
        L$0.getProductMapping();
        L$1.getId();
        Map.get(StoreProduct.getId(..));
        if (if-eqz(Map.get(..))) goto L_83;
        L$1.getId();
        new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion(Map.get(..), StoreProduct.getId(..));
      L_83:
      L_84:
        if (if-nez(0)) goto L_9e;
        new StringBuilder("No promotional offer configured for product ");
        L$1.getId();
        new StringBuilder(..).append(StoreProduct.getId(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        return 0;
      L_9e:
        0.getTargetProductId();
        StoreProduct.getId(..).getId();
        Intrinsics.c(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion.getTargetProductId(..), StoreProduct.getId(..));
        if (if-eqz(Intrinsics.c(..))) goto L_ae;
      L_ae:
        if (if-eqz("No promotional offer configured for product ")) goto L_b5;
        GoogleStoreProduct.getBasePlanId();
      L_b5:
      L_b6:
        if (if-eqz(0)) goto L_d9;
        0.getTargetProductId();
        GoogleStoreProduct.getBasePlanId();
        GoogleStoreProduct.getBasePlanId(..).getClass();
        L$0 = Logger.INSTANCE;
        L$1 = StoreProduct.getId(..);
        L$2 = 0;
        label = 1;
        Logger.INSTANCE.findTargetProduct(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion.getTargetProductId(..), GoogleStoreProduct.getBasePlanId(..), new CustomerCenterViewModelImpl$getPromotionalSubscriptionOption$1(..));
        if (if-ne(CustomerCenterViewModelImpl.findTargetProduct(..), CoroutineSingletons.d)) goto L_d2;
        return CoroutineSingletons.d;
      L_d2:
      L_d9:
      L_db:
        if (if-nez(0)) goto L_101;
        new StringBuilder("Could not find discount of product (");
        0.getTargetProductId();
        new StringBuilder(..).append(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion.getTargetProductId(..));
        new StringBuilder(..).append(") for active subscription ");
        StoreProduct.getId();
        new StringBuilder(..).append(StoreProduct.getId(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        return 0;
      L_101:
        0.getStoreOfferIdentifier();
        Logger.INSTANCE.getCustomerCenterSubscriptionOption(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion.getStoreOfferIdentifier(..), new StringBuilder(..));
        return CustomerCenterViewModelImpl.getCustomerCenterSubscriptionOption(..);
    }

    private final void goBackToMain() {
      L_2:
        _state.getValue();
        if (if-eqz(v3)) goto L_13;
        CustomerCenterViewModelImpl.resetToMainScreen(MutableStateFlow.getValue(..));
      L_13:
        _state.d(MutableStateFlow.getValue(..), CustomerCenterViewModelImpl.resetToMainScreen(..));
        if (if-eqz(MutableStateFlow.d(..))) goto L_2;
        return;
    }

    private final void handleCancelPath(Context p0, PurchaseInformation p1) {
        _state.getValue();
        if (if-eqz(v1)) goto L_e;
      L_e:
      L_f:
        if (if-nez(0)) goto L_12;
        return;
      L_12:
        if (if-nez(p1)) goto L_3a;
        0.getCurrentDestination();
        if (if-eqz(v1)) goto L_23;
        CustomerCenterDestination$SelectedPurchaseDetail.getPurchaseInformation();
      L_23:
        0.getPurchases();
        List.size();
        if (if-ne(List.size(..), 1)) goto L_39;
        0.getPurchases();
        CollectionsKt.N(CustomerCenterState$Success.getPurchases(..));
      L_39:
      L_3a:
        if (if-eqz(0)) goto L_41;
        0.getStore();
      L_41:
      L_42:
        if (if-ne(0, Store.PLAY_STORE)) goto L_54;
        0.getProduct();
        if (if-eqz(PurchaseInformation.getProduct(..))) goto L_54;
        0.getProduct();
        CustomerCenterViewModelImpl.startGoogleProductCancellation(p0, PurchaseInformation.getProduct(..));
        return;
      L_54:
        if (if-eqz(PurchaseInformation.getProduct(..))) goto L_5b;
        PurchaseInformation.getProduct(..).getStore();
      L_5b:
      L_5c:
        if (if-ne(0, Store.AMAZON)) goto L_6e;
        PurchaseInformation.getProduct(..).getManagementURL();
        if (if-eqz(PurchaseInformation.getManagementURL(..))) goto L_6e;
        PurchaseInformation.getProduct(..).getManagementURL();
        CustomerCenterViewModelImpl.startAmazonCancellation(p0, PurchaseInformation.getManagementURL(..));
        return;
      L_6e:
        if (if-eqz(PurchaseInformation.getManagementURL(..))) goto L_74;
        PurchaseInformation.getManagementURL();
      L_74:
        if (if-eqz(PurchaseInformation.getManagementURL(..))) goto L_7e;
        PurchaseInformation.getManagementURL();
        CustomerCenterViewModelImpl.startManagementUrlCancellation(p0, PurchaseInformation.getManagementURL(..));
        return;
      L_7e:
        Logger.INSTANCE.e("No product or management URL available for cancel path");
        return;
    }

    public static void handleCancelPath$default(CustomerCenterViewModelImpl p0, Context p1, PurchaseInformation p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        p0.handleCancelPath(p1, 0);
        return;
    }

    private final void handlePaywallError(String p0, PurchasesErrorCode p1) {
        Logger.INSTANCE.e(p0);
        new PurchasesError(p1, p0);
        _actionError.setValue(new PurchasesError(..));
        return;
    }

    private final Object handlePromotionalOffer(Context p0, StoreProduct p1, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p2, CustomerCenterConfigData$HelpPath p3, PurchaseInformation p4, nv0 p5) {
        if (if-eqz(p1)) goto L_9;
        if (if-eqz(p2)) goto L_9;
        CustomerCenterViewModelImpl.loadAndDisplayPromotionalOffer(p0, p1, p2, p3, p4, p5);
        return CustomerCenterViewModelImpl.loadAndDisplayPromotionalOffer(..);
      L_9:
        return Boolean.FALSE;
    }

    private final void handleSupportTicketSubmit(String p0, String p1, Function0 p2, Function0 p3) {
        _state.getValue();
        if (if-nez(MutableStateFlow.getValue(..))) goto L_d;
        return;
      L_d:
        fp6.a(this);
        new CustomerCenterViewModelImpl$handleSupportTicketSubmit$1(p0, p1, this, p2, p3, 0);
        BuildersKt.d(fp6.a(..), 0, 0, new CustomerCenterViewModelImpl$handleSupportTicketSubmit$1(..), 3);
        return;
    }

    private final boolean isPathAllowedForStore(CustomerCenterConfigData$HelpPath p0, PurchaseInformation p1) {
        p0.getType();
        Enum.ordinal();
        ra0.d();
        return 0;
        if (if-eqz(p1)) goto L_1d;
        p1.getStore();
      L_1d:
      L_1e:
        if (if-eq(0, Store.PLAY_STORE)) goto L_2c;
        if (if-eqz(p1)) goto L_28;
        p1.getManagementURL();
      L_28:
        if (if-eqz(PurchaseInformation.getManagementURL(..))) goto L_2b;
      L_2b:
        return 0;
      L_2c:
        return 1;
    }

    private final boolean isPathAllowedForSubscriptionState(CustomerCenterConfigData$HelpPath p0, PurchaseInformation p1) {
        p0.getType();
        if (if-ne(CustomerCenterConfigData$HelpPath.getType(..), CustomerCenterConfigData$HelpPath$PathType.CANCEL)) goto L_1a;
        if (if-eqz(p1)) goto L_18;
        p1.isSubscription();
        if (if-ne(PurchaseInformation.isSubscription(..), 1)) goto L_18;
        p1.isExpired();
        if (if-nez(PurchaseInformation.isExpired(..))) goto L_18;
        return 1;
      L_18:
        return 0;
      L_1a:
        return 1;
    }

    private final void launchPaywallActivity(Context p0, Offering p1) {
        new StringBuilder("Showing paywall for offering: ");
        p1.getIdentifier();
        new StringBuilder(..).append(Offering.getIdentifier(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        p1.getIdentifier();
        p1.getPresentedOfferingContext();
        new OfferingSelection$IdAndPresentedOfferingContext(Offering.getIdentifier(..), Offering.getPresentedOfferingContext(..));
        new PaywallActivityArgs(0, new OfferingSelection$IdAndPresentedOfferingContext(..), 0, 1, 0, 0, 0, 0, 245, 0);
        new Intent(p0, PaywallActivity.class);
        new Intent(..).putExtra("paywall_args", new PaywallActivityArgs(..));
        new Intent(..).addFlags(0x10000000);
        p0.startActivity(new Intent(..));
        new StringBuilder("Successfully launched paywall for offering: ");
        p1.getIdentifier();
        new StringBuilder(..).append(Offering.getIdentifier(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        return;
      L_67:
        new StringBuilder("Invalid argument for paywall: ");
        StringBuilder.toString(..).getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        CustomerCenterViewModelImpl.handlePaywallError(StringBuilder.toString(..), PurchasesErrorCode.UnknownError);
      L_7f:
        new StringBuilder("Security error launching paywall: ");
        StringBuilder.toString(..).getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        CustomerCenterViewModelImpl.handlePaywallError(StringBuilder.toString(..), PurchasesErrorCode.UnknownError);
      L_97:
        new StringBuilder("PaywallActivity not found: ");
        StringBuilder.toString(..).getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        CustomerCenterViewModelImpl.handlePaywallError(StringBuilder.toString(..), PurchasesErrorCode.ConfigurationError);
      L_ae:
        return;
    }

    private final void launchRefreshIfPossible() {
        _state.getValue();
        if (if-eqz(v1)) goto L_22;
        MutableStateFlow.getValue(..).isRefreshing();
        if (if-nez(CustomerCenterState$Success.isRefreshing(..))) goto L_22;
        fp6.a(this);
        new CustomerCenterViewModelImpl$launchRefreshIfPossible$1(this, 0);
        BuildersKt.d(fp6.a(..), 0, 0, new CustomerCenterViewModelImpl$launchRefreshIfPossible$1(..), 3);
      L_22:
        return;
    }

    private final Object loadCustomerCenter(boolean p0, nv0 p1) {
        if (if-eqz(v3)) goto L_19;
        if (if-eqz(v6)) goto L_19;
        label = label;
      L_19:
        new CustomerCenterViewModelImpl$loadCustomerCenter$2(this, p1);
      L_1e:
        if (if-eqz(label)) goto L_a7;
        if (if-eq(label, 1)) goto L_92;
        if (if-eq(label, 2)) goto L_77;
        if (if-eq(label, 3)) goto L_57;
        if (if-ne(label, 4)) goto L_51;
        b.b(result);
      L_51:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_57:
        b.b("call to 'resume' before 'invoke' with coroutine");
      L_77:
        b.b("call to 'resume' before 'invoke' with coroutine");
      L_92:
        b.b("call to 'resume' before 'invoke' with coroutine");
      L_a7:
        b.b("call to 'resume' before 'invoke' with coroutine");
      L_ac:
        _state.getValue();
        if (if-eqz(Z$0)) goto L_d9;
        if (if-eqz(v12)) goto L_d9;
        CustomerCenterState$Success.copy$default(MutableStateFlow.getValue(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1023, 0);
      L_d9:
        if (if-nez(v12)) goto L_df;
      L_df:
        _state.d(MutableStateFlow.getValue(..), CustomerCenterState$Loading.INSTANCE);
        if (if-eqz(MutableStateFlow.d(..))) goto L_ac;
        L$0 = Z$0;
        Z$0 = Z$0;
        label = 1;
        purchases.awaitCustomerCenterConfigData(L$0);
        if (if-ne(PurchasesType.awaitCustomerCenterConfigData(..), L$2)) goto L_f5;
      L_f5:
        CustomerCenterConfigData.getLocalization();
        L$0 = Z$0;
        L$1 = PurchasesType.awaitCustomerCenterConfigData(..);
        Z$0 = Z$0;
        label = L$1;
        Z$0.loadPurchases(dateFormatter, locale, CustomerCenterConfigData.getLocalization(..), L$0);
        if (if-ne(CustomerCenterViewModelImpl.loadPurchases(..), L$2)) goto L_10f;
      L_10f:
      L_114:
        CustomerCenterConfigData.getSupport();
        CustomerCenterConfigData$Support.getDisplayVirtualCurrencies();
        Intrinsics.c(CustomerCenterConfigData$Support.getDisplayVirtualCurrencies(..), Boolean.TRUE);
        if (if-eqz(Intrinsics.c(..))) goto L_14f;
        purchases.invalidateVirtualCurrenciesCache();
        L$0 = Z$0;
        L$1 = PurchasesType.awaitCustomerCenterConfigData(..);
        L$2 = CustomerCenterViewModelImpl.loadPurchases(..);
        Z$0 = Z$0;
        label = L$1;
        purchases.awaitGetVirtualCurrencies(L$0);
        if (if-ne(PurchasesType.awaitGetVirtualCurrencies(..), L$2)) goto L_13e;
      L_13e:
      L_144:
      L_14f:
      L_152:
        CustomerCenterConfigData.getNoActiveScreen();
        if (if-eqz(CustomerCenterConfigData.getNoActiveScreen(..))) goto L_196;
        L$0 = Z$0;
        L$1 = PurchasesType.awaitGetVirtualCurrencies(..);
        L$2 = PurchasesType.awaitGetVirtualCurrencies(..);
        L$3 = 0;
        Z$0 = Z$0;
        label = 4;
        ScreenOfferingExtensionsKt.resolveOfferingSuspend(CustomerCenterConfigData.getNoActiveScreen(..), purchases, L$0);
        if (if-ne(ScreenOfferingExtensionsKt.resolveOfferingSuspend(..), L$2)) goto L_16d;
      L_16c:
        return L$2;
      L_16d:
      L_172:
      L_177:
      L_17b:
        new StringBuilder();
        new StringBuilder(..).append("Failed to resolve NO_ACTIVE screen offering: ");
        new StringBuilder(..).append(ScreenOfferingExtensionsKt.resolveOfferingSuspend(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
      L_194:
      L_196:
        new CustomerCenterState$Success(PurchasesType.awaitGetVirtualCurrencies(..), "Failed to resolve NO_ACTIVE screen offering: ", EmptyList.d, EmptyList.d, 0, ScreenOfferingExtensionsKt.resolveOfferingSuspend(..), 0, 0, 0, 0, 0, 720, 0);
        Z$0.computeMainScreenPaths(new CustomerCenterState$Success(..));
      L_1b2:
        _state.getValue();
        CustomerCenterState$Success.copy$default(new CustomerCenterState$Success(..), 0, 0, CustomerCenterViewModelImpl.computeMainScreenPaths(..), 0, 0, 0, 0, 0, 0, 0, 0, 2043, 0);
        Z$0.preservingUIStateIfRefresh(CustomerCenterState$Success.copy$default(..), 0, MutableStateFlow.getValue(..));
        _state.d(MutableStateFlow.getValue(..), CustomerCenterViewModelImpl.preservingUIStateIfRefresh(..));
        if (if-eqz(MutableStateFlow.d(..))) goto L_1df;
      L_1df:
      L_1e1:
      L_1e3:
        _state.getValue();
        if (if-eqz(0)) goto L_217;
        if (if-eqz(0)) goto L_217;
        Logger.INSTANCE.e("Error refreshing Customer Center data, keeping existing state", MutableStateFlow.getValue(..));
        CustomerCenterState$Success.copy$default(MutableStateFlow.getValue(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
      L_217:
        MutableStateFlow.getValue(..).getError();
        new CustomerCenterState$Error(PurchasesException.getError(..));
      L_220:
        _state.d(MutableStateFlow.getValue(..), new CustomerCenterState$Error(..));
        if (if-eqz(MutableStateFlow.d(..))) goto L_1e3;
      L_226:
        return Unit.a;
    }

    private final Object loadPurchases(DateFormatter p0, Locale p1, CustomerCenterConfigData$Localization p2, nv0 p3) {
        if (if-eqz(v2)) goto L_18;
        if (if-eqz(v5)) goto L_18;
        label = label;
      L_16:
      L_18:
        new CustomerCenterViewModelImpl$loadPurchases$1(this, p3);
      L_1e:
        if (if-eqz(label)) goto L_7b;
        if (if-eq(label, 1)) goto L_64;
        if (if-eq(label, 2)) goto L_3b;
        if (if-ne(label, 3)) goto L_35;
        b.b(result);
      L_35:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_3b:
        b.b(result);
      L_64:
        b.b(result);
      L_7b:
        b.b(result);
        L$0 = L$3;
        L$1 = p0;
        L$2 = p1;
        L$3 = p2;
        label = L$1;
        purchases.awaitCustomerInfo(CacheFetchPolicy.FETCH_CURRENT, p3);
        if (if-ne(PurchasesType.awaitCustomerInfo(..), CoroutineSingletons.d)) goto L_9a;
      L_9a:
      L_9d:
        PurchasesType.awaitCustomerInfo(..).getActiveSubscriptions();
        Collection.isEmpty();
        PurchasesType.awaitCustomerInfo(..).getNonSubscriptionTransactions();
        Collection.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_b5;
        if (if-nez(Collection.isEmpty(..))) goto L_174;
      L_b5:
        L$3.findActiveTransactions(PurchasesType.awaitCustomerInfo(..));
        Collection.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_16d;
        ok0.p(CustomerCenterViewModelImpl.findActiveTransactions(..), 10);
        new ArrayList(ok0.p(..));
        Iterable.iterator();
      L_d5:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_16a;
        Iterable.iterator(..).next();
        PurchasesType.awaitCustomerInfo(..).getEntitlements();
        CustomerInfo.getEntitlements(..).getActive();
        EntitlementInfos.getActive(..).values();
        Map.values(..).iterator();
      L_f5:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_111;
        Iterable.iterator(..).next();
        Iterator.next(..).getProductIdentifier();
        Iterator.next(..).getProductIdentifier();
        Intrinsics.c(EntitlementInfo.getProductIdentifier(..), TransactionDetails.getProductIdentifier(..));
        if (if-eqz(Intrinsics.c(..))) goto L_f5;
      L_111:
      L_112:
        if (if-nez(0)) goto L_147;
        PurchasesType.awaitCustomerInfo(..).getEntitlements();
        CustomerInfo.getEntitlements(..).getAll();
        EntitlementInfos.getAll(..).values();
        Map.values(..).iterator();
      L_128:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_144;
        Iterable.iterator(..).next();
        Iterator.next(..).getProductIdentifier();
        Iterator.next(..).getProductIdentifier();
        Intrinsics.c(EntitlementInfo.getProductIdentifier(..), TransactionDetails.getProductIdentifier(..));
        if (if-eqz(Intrinsics.c(..))) goto L_128;
      L_144:
      L_145:
      L_147:
        L$0 = L$3;
        L$1 = p0;
        L$2 = p1;
        L$3 = p2;
        L$4 = PurchasesType.awaitCustomerInfo(..);
        L$5 = new ArrayList(..);
        L$6 = Iterable.iterator(..);
        L$7 = new ArrayList(..);
        label = 2;
        L$3.createPurchaseInformation(Iterator.next(..), 0, p0, p1, p2, p3);
        if (if-ne(CustomerCenterViewModelImpl.createPurchaseInformation(..), CoroutineSingletons.d)) goto L_162;
      L_162:
      L_163:
        new ArrayList(..).add(CustomerCenterViewModelImpl.createPurchaseInformation(..));
      L_16a:
        return new ArrayList(..);
      L_16d:
        Logger.INSTANCE.w("Could not find subscription information");
      L_174:
        Iterable.iterator(..).findLatestExpiredSubscription(CustomerCenterViewModelImpl.createPurchaseInformation(..));
        if (if-eqz(CustomerCenterViewModelImpl.findLatestExpiredSubscription(..))) goto L_1f8;
        CustomerInfo.getEntitlements();
        CustomerInfo.getEntitlements(..).getActive();
        EntitlementInfos.getActive(..).values();
        Map.values(..).iterator();
      L_18c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1a8;
        Iterable.iterator(..).next();
        Iterator.next(..).getProductIdentifier();
        TransactionDetails$Subscription.getProductIdentifier();
        Intrinsics.c(EntitlementInfo.getProductIdentifier(..), TransactionDetails$Subscription.getProductIdentifier(..));
        if (if-eqz(Intrinsics.c(..))) goto L_18c;
      L_1a8:
      L_1a9:
        if (if-nez(0)) goto L_1df;
        CustomerInfo.getEntitlements();
        CustomerInfo.getEntitlements(..).getAll();
        EntitlementInfos.getAll(..).values();
        Map.values(..).iterator();
      L_1bf:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1db;
        Iterable.iterator(..).next();
        Iterator.next(..).getProductIdentifier();
        TransactionDetails$Subscription.getProductIdentifier();
        Intrinsics.c(EntitlementInfo.getProductIdentifier(..), TransactionDetails$Subscription.getProductIdentifier(..));
        if (if-eqz(Intrinsics.c(..))) goto L_1bf;
      L_1db:
      L_1dc:
      L_1df:
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = 0;
        label = new ArrayList(..);
        Iterable.iterator(..).createPurchaseInformation(CustomerCenterViewModelImpl.findLatestExpiredSubscription(..), 0, PurchasesType.awaitCustomerInfo(..), 0, L$3, Iterator.next(..));
        if (if-ne(CustomerCenterViewModelImpl.createPurchaseInformation(..), CoroutineSingletons.d)) goto L_1f3;
      L_1f2:
        return CoroutineSingletons.d;
      L_1f3:
        a.c(CustomerCenterViewModelImpl.createPurchaseInformation(..));
        return a.c(..);
      L_1f8:
        return EmptyList.d;
    }

    private final void mainPathAction(CustomerCenterConfigData$HelpPath p0, Context p1, PurchaseInformation p2) {
        p0.getType();
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_52;
        if (if-eq(Enum.ordinal(..), 2)) goto L_4e;
        if (if-eq(Enum.ordinal(..), 3)) goto L_3c;
        if (if-eq(Enum.ordinal(..), 4)) goto L_1f;
      L_1f:
        p0.getActionIdentifier();
        if (if-eqz(CustomerCenterConfigData$HelpPath.getActionIdentifier(..))) goto L_7c;
        if (if-eqz(p2)) goto L_34;
        p2.getProduct();
        if (if-eqz(PurchaseInformation.getProduct(..))) goto L_34;
        PurchaseInformation.getProduct(..).getId();
      L_34:
      L_35:
        new CustomActionData(CustomerCenterConfigData$HelpPath.getActionIdentifier(..), 0);
        CustomerCenterViewModelImpl.onCustomActionSelected(new CustomActionData(..));
        return;
      L_3c:
        p0.getUrl();
        if (if-eqz(CustomerCenterConfigData$HelpPath.getUrl(..))) goto L_7c;
        p0.getOpenMethod();
        if (if-nez(CustomerCenterConfigData$HelpPath.getOpenMethod(..))) goto L_4a;
      L_4a:
        CustomerCenterViewModelImpl.openURL(CustomerCenterConfigData$HelpPath.getActionIdentifier(..), CustomerCenterConfigData$HelpPath.getUrl(..), CustomerCenterConfigData$HelpPath$OpenMethod.EXTERNAL);
        return;
      L_4e:
        CustomerCenterViewModelImpl.handleCancelPath(CustomerCenterConfigData$HelpPath.getActionIdentifier(..), CustomerCenterConfigData$HelpPath.getUrl(..));
        return;
      L_52:
      L_54:
        _state.getValue();
        if (if-eqz(CustomerCenterConfigData$HelpPath$OpenMethod.EXTERNAL)) goto L_76;
        CustomerCenterState$Success.copy$default(MutableStateFlow.getValue(..), 0, 0, 0, 0, RestorePurchasesState.RESTORING, 0, 0, 0, 0, 0, 0, 2031, 0);
      L_76:
        _state.d(MutableStateFlow.getValue(..), CustomerCenterState$Success.copy$default(..));
        if (if-eqz(MutableStateFlow.d(..))) goto L_54;
      L_7c:
        return;
    }

    public static void mainPathAction$default(CustomerCenterViewModelImpl p0, CustomerCenterConfigData$HelpPath p1, Context p2, PurchaseInformation p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        p0.mainPathAction(p1, p2, 0);
        return;
    }

    private final void notifyListenersForCustomActionSelected(CustomActionData p0) {
        if (if-eqz(listener)) goto L_f;
        p0.getActionIdentifier();
        p0.getPurchaseIdentifier();
        listener.onCustomActionSelected(CustomActionData.getActionIdentifier(..), CustomActionData.getPurchaseIdentifier(..));
      L_f:
        purchases.getCustomerCenterListener();
        if (if-eqz(PurchasesType.getCustomerCenterListener(..))) goto L_22;
        p0.getActionIdentifier();
        p0.getPurchaseIdentifier();
        CustomerCenterListener.onCustomActionSelected(CustomActionData.getActionIdentifier(..), CustomActionData.getPurchaseIdentifier(..));
      L_22:
        return;
    }

    private final void notifyListenersForFeedbackSurveyCompleted(String p0) {
        if (if-eqz(listener)) goto L_7;
        listener.onFeedbackSurveyCompleted(p0);
      L_7:
        purchases.getCustomerCenterListener();
        if (if-eqz(PurchasesType.getCustomerCenterListener(..))) goto L_12;
        CustomerCenterListener.onFeedbackSurveyCompleted(p0);
      L_12:
        return;
    }

    private final void notifyListenersForManageSubscription() {
        if (if-eqz(listener)) goto L_7;
        listener.onShowingManageSubscriptions();
      L_7:
        purchases.getCustomerCenterListener();
        if (if-eqz(PurchasesType.getCustomerCenterListener(..))) goto L_12;
        CustomerCenterListener.onShowingManageSubscriptions();
      L_12:
        return;
    }

    private final void notifyListenersForManagementOptionSelected(CustomerCenterConfigData$HelpPath p0, PurchaseInformation p1) {
        p0.getType();
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_46;
        if (if-eq(Enum.ordinal(..), 2)) goto L_43;
        if (if-eq(Enum.ordinal(..), 3)) goto L_33;
        if (if-eq(Enum.ordinal(..), 4)) goto L_1a;
      L_1a:
        p0.getActionIdentifier();
        if (if-eqz(CustomerCenterConfigData$HelpPath.getActionIdentifier(..))) goto L_48;
        if (if-eqz(p1)) goto L_2e;
        p1.getProduct();
        if (if-eqz(PurchaseInformation.getProduct(..))) goto L_2e;
        PurchaseInformation.getProduct(..).getId();
      L_2e:
        new CustomerCenterManagementOption$CustomAction(CustomerCenterConfigData$HelpPath.getActionIdentifier(..), StoreProduct.getId(..));
      L_33:
        CustomerCenterConfigData$HelpPath.getUrl();
        if (if-eqz(CustomerCenterConfigData$HelpPath.getUrl(..))) goto L_48;
        Uri.parse(CustomerCenterConfigData$HelpPath.getUrl(..));
        new CustomerCenterManagementOption$CustomUrl(Uri.parse(..));
      L_43:
      L_46:
      L_48:
        if (if-eqz(CustomerCenterManagementOption$MissingPurchase.INSTANCE)) goto L_5c;
        if (if-eqz(listener)) goto L_51;
        listener.onManagementOptionSelected(CustomerCenterManagementOption$MissingPurchase.INSTANCE);
      L_51:
        purchases.getCustomerCenterListener();
        if (if-eqz(PurchasesType.getCustomerCenterListener(..))) goto L_5c;
        CustomerCenterListener.onManagementOptionSelected(CustomerCenterManagementOption$MissingPurchase.INSTANCE);
      L_5c:
        return;
    }

    private final void notifyListenersForPromotionalOfferSucceeded(CustomerInfo p0, StoreTransaction p1) {
        if (if-eqz(listener)) goto L_7;
        listener.onPromotionalOfferSucceeded(p0, p1);
      L_7:
        purchases.getCustomerCenterListener();
        if (if-eqz(PurchasesType.getCustomerCenterListener(..))) goto L_12;
        CustomerCenterListener.onPromotionalOfferSucceeded(p0, p1);
      L_12:
        return;
    }

    private final void notifyListenersForRestoreCompleted(CustomerInfo p0) {
        if (if-eqz(listener)) goto L_7;
        listener.onRestoreCompleted(p0);
      L_7:
        purchases.getCustomerCenterListener();
        if (if-eqz(PurchasesType.getCustomerCenterListener(..))) goto L_12;
        CustomerCenterListener.onRestoreCompleted(p0);
      L_12:
        return;
    }

    private final void notifyListenersForRestoreFailed(PurchasesError p0) {
        if (if-eqz(listener)) goto L_7;
        listener.onRestoreFailed(p0);
      L_7:
        purchases.getCustomerCenterListener();
        if (if-eqz(PurchasesType.getCustomerCenterListener(..))) goto L_12;
        CustomerCenterListener.onRestoreFailed(p0);
      L_12:
        return;
    }

    private final void notifyListenersForRestoreStarted() {
        if (if-eqz(listener)) goto L_7;
        listener.onRestoreStarted();
      L_7:
        purchases.getCustomerCenterListener();
        if (if-eqz(PurchasesType.getCustomerCenterListener(..))) goto L_12;
        CustomerCenterListener.onRestoreStarted();
      L_12:
        return;
    }

    private final CustomerCenterState$Success preservingUIStateIfRefresh(CustomerCenterState$Success p0, boolean p1, CustomerCenterState p2) {
        if (if-eqz(p1)) goto L_30;
        if (if-nez(v1)) goto L_9;
      L_9:
        p2.getNavigationState();
        p2.getNavigationButtonType();
        p2.getRestorePurchasesState();
        p2.getShowSupportTicketSuccessSnackbar();
        p2.getDetailScreenPaths();
        CustomerCenterState$Success.copy$default(p0, 0, 0, 0, CustomerCenterState$Success.getDetailScreenPaths(..), CustomerCenterState$Success.getRestorePurchasesState(..), 0, CustomerCenterState$Success.getNavigationState(..), CustomerCenterState.getNavigationButtonType(..), 0, CustomerCenterState$Success.getShowSupportTicketSuccessSnackbar(..), 0, 1319, 0);
        return CustomerCenterState$Success.copy$default(..);
      L_30:
        return p0;
    }

    private final CustomerCenterState$Success resetToMainScreen(CustomerCenterState$Success p0) {
        p0.getNavigationState();
        CustomerCenterNavigationState.popToMain();
        CustomerCenterState$Success.copy$default(p0, 0, 0, 0, 0, 0, 0, CustomerCenterNavigationState.popToMain(..), CustomerCenterState$NavigationButtonType.CLOSE, 0, 0, 0, 1839, 0);
        return CustomerCenterState$Success.copy$default(..);
    }

    private final Object shouldResumeRestorePurchases(CustomerCenterListener p0, String p1, nv0 p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new CustomerCenterViewModelImpl$shouldResumeRestorePurchases$1(this, p2);
      L_18:
        if (if-eqz(label)) goto L_36;
        if (if-ne(label, 1)) goto L_30;
        b.b(result);
      L_30:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_36:
        b.b("call to 'resume' before 'invoke' with coroutine");
        L$0 = L$0;
        L$1 = p1;
        label = 1;
        ms2.b(new CustomerCenterViewModelImpl$shouldResumeRestorePurchases$1(..));
        new CancellableContinuationImpl(1, ms2.b(..));
        new CancellableContinuationImpl(..).s();
        new StringBuilder("Restore Purchases Initiated… waiting for ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append(" to proceed.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        if (if-eqz(L$0)) goto L_6f;
        new CustomerCenterViewModelImpl$shouldResumeRestorePurchases$shouldResume$1$1(new CancellableContinuationImpl(..));
        L$0.onRestoreInitiated(new CustomerCenterViewModelImpl$shouldResumeRestorePurchases$shouldResume$1$1(..));
      L_6f:
        if (if-nez(Unit.a)) goto L_76;
        CancellableContinuationExtensionsKt.safeResume(new CancellableContinuationImpl(..), Boolean.TRUE);
      L_76:
        new CancellableContinuationImpl(..).r();
        if (if-ne(CancellableContinuationImpl.r(..), CoroutineSingletons.d)) goto L_7d;
        return CoroutineSingletons.d;
      L_7d:
        CancellableContinuationImpl.r(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_88;
      L_88:
      L_8a:
        new StringBuilder("Restore Purchases gate complete. The SDK **");
        new StringBuilder(..).append("will not");
        new StringBuilder(..).append("** attempt to restore purchases.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        Boolean.valueOf(Boolean.booleanValue(..));
        return Boolean.valueOf(..);
    }

    private final void showManageSubscriptions(Context p0, String p1) {
        p0.getPackageName();
        new StringBuilder("https://play.google.com/store/account/subscriptions?sku=");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append("&package=");
        new StringBuilder(..).append(Context.getPackageName(..));
        new StringBuilder(..).toString();
        Uri.parse(StringBuilder.toString(..));
        new Intent("android.intent.action.VIEW", Uri.parse(..));
        p0.startActivity(new Intent(..));
        return;
        Logger.INSTANCE.e("Error opening manage subscriptions", Uri.parse(..));
        return;
    }

    private final void startAmazonCancellation(Context p0, Uri p1) {
        shouldRefreshOnResume = 1;
        CustomerCenterViewModelImpl.notifyListenersForManageSubscription();
        Uri.parse("amzn://apps/library/subscriptions");
        new Intent("android.intent.action.VIEW", Uri.parse(..));
        p0.startActivity(new Intent(..));
        return;
        p1.toString();
        Uri.toString(..).getClass();
        CustomerCenterViewModelImpl.openURL(p0, Uri.toString(..), CustomerCenterConfigData$HelpPath$OpenMethod.EXTERNAL);
        return;
    }

    private final void startGoogleProductCancellation(Context p0, StoreProduct p1) {
        if (if-eqz(v0)) goto L_7;
      L_7:
      L_8:
        if (if-nez(0)) goto L_12;
        Logger.INSTANCE.e("Expected GoogleStoreProduct for Play Store cancellation");
        return;
      L_12:
        shouldRefreshOnResume = 1;
        Logger.INSTANCE.notifyListenersForManageSubscription();
        0.getProductId();
        Logger.INSTANCE.showManageSubscriptions("Expected GoogleStoreProduct for Play Store cancellation", GoogleStoreProduct.getProductId(..));
        return;
    }

    private final void startManagementUrlCancellation(Context p0, Uri p1) {
        shouldRefreshOnResume = 1;
        CustomerCenterViewModelImpl.notifyListenersForManageSubscription();
        p1.toString();
        Uri.toString(..).getClass();
        CustomerCenterViewModelImpl.openURL(p0, Uri.toString(..), CustomerCenterConfigData$HelpPath$OpenMethod.EXTERNAL);
        return;
    }

    private final List supportedPaths(PurchaseInformation p0, CustomerCenterConfigData$Screen p1, CustomerCenterConfigData$Localization p2) {
        p1.getPaths();
        new ArrayList();
        Iterable.iterator();
      L_d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_24;
        Iterable.iterator(..).next();
        CustomerCenterViewModelImpl.isPathAllowedForStore(Iterator.next(..), p0);
        if (if-eqz(CustomerCenterViewModelImpl.isPathAllowedForStore(..))) goto L_d;
        new ArrayList(..).add(Iterator.next(..));
      L_24:
        new ArrayList();
        new ArrayList(..).iterator();
      L_2d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_44;
        Iterable.iterator(..).next();
        CustomerCenterViewModelImpl.isPathAllowedForSubscriptionState(Iterator.next(..), p0);
        if (if-eqz(CustomerCenterViewModelImpl.isPathAllowedForSubscriptionState(..))) goto L_2d;
        new ArrayList(..).add(Iterator.next(..));
      L_44:
        CustomerCenterViewModelImpl.transformPathsOnSubscriptionState(new ArrayList(..), p0, p2);
        return CustomerCenterViewModelImpl.transformPathsOnSubscriptionState(..);
    }

    private final void trackCustomerCenterEventOptionChosen(CustomerCenterConfigData$HelpPath$PathType p0, String p1, String p2) {
        _lastLocaleList.getValue();
        MutableStateFlow.getValue(..).b(0);
        if (if-nez(yh3.b(..))) goto L_15;
        Locale.getDefault();
      L_15:
        new Date();
        Locale.getDefault(..).toString();
        Locale.toString(..).getClass();
        new CustomerCenterSurveyOptionChosenEvent$Data(new Date(..), isDarkMode, Locale.toString(..), 0, 0, 0, p0, p1, p2, 0, 568, 0);
        new CustomerCenterSurveyOptionChosenEvent(0, new CustomerCenterSurveyOptionChosenEvent$Data(..), 1, 0);
        purchases.track(new CustomerCenterSurveyOptionChosenEvent(..));
        return;
    }

    private final List transformPathsOnSubscriptionState(List p0, PurchaseInformation p1, CustomerCenterConfigData$Localization p2) {
        ok0.p(p0, 10);
        new ArrayList(ok0.p(..));
        p0.iterator();
      L_f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_45;
        Iterable.iterator(..).next();
        Iterator.next(..).getType();
        if (if-ne(CustomerCenterConfigData$HelpPath.getType(..), CustomerCenterConfigData$HelpPath$PathType.CANCEL)) goto L_41;
        if (if-eqz(p1)) goto L_41;
        p1.isCancelled();
        if (if-ne(PurchaseInformation.isCancelled(..), 1)) goto L_41;
        p2.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.RESUBSCRIBE);
        CustomerCenterConfigData$HelpPath.copy$default(Iterator.next(..), 0, CustomerCenterConfigData$Localization.commonLocalizedString(..), 0, 0, 0, 0, 0, 0, 229, 0);
      L_41:
        new ArrayList(..).add(CustomerCenterConfigData$HelpPath.copy$default(..));
      L_45:
        return new ArrayList(..);
    }

    private final void tryFallbackToCurrentOffering(Context p0) {
        Purchases.Companion.getSharedInstance();
        new CustomerCenterViewModelImpl$tryFallbackToCurrentOffering$1(this);
        new CustomerCenterViewModelImpl$tryFallbackToCurrentOffering$2(this, p0);
        ListenerConversionsCommonKt.getOfferingsWith(Purchases$Companion.getSharedInstance(..), new CustomerCenterViewModelImpl$tryFallbackToCurrentOffering$1(..), new CustomerCenterViewModelImpl$tryFallbackToCurrentOffering$2(..));
        return;
    }

    public void clearActionError() {
        _actionError.setValue(0);
        return;
    }

    public void contactSupport(Context p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Intent("android.intent.action.SENDTO");
        new StringBuilder("mailto:");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).toString();
        Uri.parse(StringBuilder.toString(..));
        new Intent(..).setData(Uri.parse(..));
        new Intent(..).putExtra("android.intent.extra.SUBJECT", "Support Request");
        new Intent(..).putExtra("android.intent.extra.TEXT", "Support request details...");
        Intent.createChooser(new Intent(..), "Contact Support");
        p0.startActivity(Intent.createChooser(..));
        return;
    }

    public void dismissPromotionalOffer(Context p0, CustomerCenterConfigData$HelpPath p1) {
        p0.getClass();
        p1.getClass();
        _state.getValue();
        if (if-eqz(v2)) goto L_16;
      L_16:
      L_17:
        if (if-eqz(0)) goto L_1e;
        0.getCurrentDestination();
      L_1e:
      L_1f:
        if (if-eqz(v2)) goto L_29;
        0.getPurchaseInformation();
      L_29:
        CustomerCenterViewModelImpl.mainPathAction(p1, p0, CustomerCenterDestination$PromotionalOffer.getPurchaseInformation(..));
      L_32:
        _state.getValue();
        if (if-eqz(CustomerCenterDestination$PromotionalOffer.getPurchaseInformation(..))) goto L_5b;
        MutableStateFlow.getValue(..).getNavigationState();
        CustomerCenterNavigationState.popToMain();
        CustomerCenterState$Success.copy$default(MutableStateFlow.getValue(..), 0, 0, 0, 0, 0, 0, CustomerCenterNavigationState.popToMain(..), CustomerCenterState$NavigationButtonType.CLOSE, 0, 0, 0, 1855, 0);
      L_5b:
        _state.d(MutableStateFlow.getValue(..), CustomerCenterState$Success.copy$default(..));
        if (if-eqz(MutableStateFlow.d(..))) goto L_32;
        return;
    }

    public Object dismissRestoreDialog(nv0 p0) {
        CustomerCenterViewModelImpl.loadCustomerCenter(p0);
        if (if-ne(CustomerCenterViewModelImpl.loadCustomerCenter(..), CoroutineSingletons.d)) goto L_9;
        return CustomerCenterViewModelImpl.loadCustomerCenter(..);
      L_9:
        return Unit.a;
    }

    public void dismissSupportTicketSuccessSnackbar() {
      L_4:
        _state.getValue();
        if (if-eqz(v3)) goto L_25;
        CustomerCenterState$Success.copy$default(MutableStateFlow.getValue(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1535, 0);
      L_25:
        _state.d(MutableStateFlow.getValue(..), CustomerCenterState$Success.copy$default(..));
        if (if-eqz(MutableStateFlow.d(..))) goto L_4;
        return;
    }

    public zt5 getActionError() {
        return _actionError;
    }

    public StateFlow getState() {
        return state;
    }

    public Object loadAndDisplayPromotionalOffer(Context p0, StoreProduct p1, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p2, CustomerCenterConfigData$HelpPath p3, PurchaseInformation p4, nv0 p5) {
        if (if-eqz(v3)) goto L_19;
        if (if-eqz(v6)) goto L_19;
        label = label;
      L_19:
        new CustomerCenterViewModelImpl$loadAndDisplayPromotionalOffer$1(this, p5);
      L_1e:
        if (if-eqz(label)) goto L_49;
        if (if-ne(label, 1)) goto L_42;
        b.b(result);
      L_42:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_49:
        b.b(L$2);
        L$1.getEligible();
        if (if-nez(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer.getEligible(..))) goto L_7d;
        new StringBuilder("User not eligible for promo with id '");
        L$1.getAndroidOfferId();
        new StringBuilder(..).append(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer.getAndroidOfferId(..));
        new StringBuilder(..).append("'. Check eligibility configuration in the dashboard, and make sure the user has an active/expired subscription for the product with id '");
        p1.getId();
        new StringBuilder(..).append(StoreProduct.getId(..));
        new StringBuilder(..).append("'.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        return Boolean.FALSE;
      L_7d:
        L$0 = Boolean.FALSE;
        L$1 = StringBuilder.toString(..);
        L$2 = p3;
        L$3 = p4;
        label = 1;
        Boolean.FALSE.getPromotionalSubscriptionOption(StringBuilder.toString(..), p1, "User not eligible for promo with id '");
        if (if-ne(CustomerCenterViewModelImpl.getPromotionalSubscriptionOption(..), L$1)) goto L_94;
        return L$1;
      L_94:
        if (if-nez(CustomerCenterViewModelImpl.getPromotionalSubscriptionOption(..))) goto L_9b;
        return Boolean.FALSE;
      L_9b:
      L_9e:
        _state.getValue();
        if (if-eqz(v10)) goto L_f0;
        MutableStateFlow.getValue(..).getCustomerCenterConfigData();
        CustomerCenterConfigData.getLocalization();
        SubscriptionOptionExtensionsKt.getLocalizedDescription(CustomerCenterViewModelImpl.getPromotionalSubscriptionOption(..), CustomerCenterConfigData.getLocalization(..), locale);
        new PromotionalOfferData(StringBuilder.toString(..), CustomerCenterViewModelImpl.getPromotionalSubscriptionOption(..), p3, SubscriptionOptionExtensionsKt.getLocalizedDescription(..));
        new CustomerCenterDestination$PromotionalOffer(new PromotionalOfferData(..), p4);
        MutableStateFlow.getValue(..).getNavigationState();
        CustomerCenterNavigationState.push(new CustomerCenterDestination$PromotionalOffer(..));
        CustomerCenterState$Success.copy$default(MutableStateFlow.getValue(..), 0, 0, 0, 0, 0, 0, CustomerCenterNavigationState.push(..), CustomerCenterState$NavigationButtonType.CLOSE, 0, 0, 0, 1855, 0);
        MutableStateFlow.getValue(..).getNavigationState();
        CustomerCenterNavigationState.push(new CustomerCenterDestination$PromotionalOffer(..));
        CustomerCenterState$Success.copy$default(MutableStateFlow.getValue(..), 0, 0, 0, 0, 0, 0, CustomerCenterNavigationState.push(..), CustomerCenterState$NavigationButtonType.CLOSE, 0, 0, 0, 1855, 0);
      L_f0:
        _state.d(MutableStateFlow.getValue(..), CustomerCenterState$Success.copy$default(..));
        if (if-eqz(MutableStateFlow.d(..))) goto L_9e;
        Boolean.valueOf(1);
        return Boolean.valueOf(..);
    }

    public Object loadCustomerCenter(nv0 p0) {
        CustomerCenterViewModelImpl.loadCustomerCenter(0, p0);
        if (if-ne(CustomerCenterViewModelImpl.loadCustomerCenter(..), CoroutineSingletons.d)) goto L_a;
        return CustomerCenterViewModelImpl.loadCustomerCenter(..);
      L_a:
        return Unit.a;
    }

    public Object onAcceptedPromotionalOffer(SubscriptionOption p0, Activity p1, nv0 p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new CustomerCenterViewModelImpl$onAcceptedPromotionalOffer$1(this, p2);
      L_18:
        if (if-eqz(label)) goto L_3f;
        if (if-eq(label, 1)) goto L_37;
        if (if-ne(label, 2)) goto L_30;
        b.b(result);
      L_30:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_37:
        b.b(result);
      L_3f:
        b.b(result);
        if (if-nez(p1)) goto L_5c;
        Logger.INSTANCE.e("Activity is null when accepting promotional offer");
        new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, "Couldn't perform purchase");
        _actionError.setValue(new PurchasesError(..));
        return Unit.a;
      L_5c:
        new PurchaseParams$Builder(PurchasesErrorCode.PurchaseInvalidError, new PurchasesError(..));
        L$0 = Unit.a;
        label = 1;
        purchases.awaitPurchase(new PurchaseParams$Builder(..), new CustomerCenterViewModelImpl$onAcceptedPromotionalOffer$1(..));
        if (if-ne(PurchasesType.awaitPurchase(..), CoroutineSingletons.d)) goto L_6e;
      L_6e:
        PurchasesType.awaitPurchase(..).getCustomerInfo();
        PurchasesType.awaitPurchase(..).getStoreTransaction();
        Unit.a.notifyListenersForPromotionalOfferSucceeded(PurchaseResult.getCustomerInfo(..), PurchaseResult.getStoreTransaction(..));
        L$0 = Unit.a;
        label = 2;
        Unit.a.loadCustomerCenter(new CustomerCenterViewModelImpl$onAcceptedPromotionalOffer$1(..));
        if (if-ne(CustomerCenterViewModelImpl.loadCustomerCenter(..), CoroutineSingletons.d)) goto L_9a;
      L_85:
        return CoroutineSingletons.d;
      L_86:
        PurchaseResult.getCustomerInfo(..).getCode();
        if (if-eq(PurchasesException.getCode(..), PurchasesErrorCode.PurchaseCancelledError)) goto L_9a;
        PurchaseResult.getCustomerInfo(..).getError();
        _actionError.setValue(PurchasesException.getError(..));
        CustomerCenterViewModelImpl.goBackToMain();
      L_9a:
        return Unit.a;
    }

    public void onActivityResumed() {
        if (if-eqz(shouldRefreshOnResume)) goto L_11;
        shouldRefreshOnResume = 0;
        Logger.INSTANCE.d("Refreshing Customer Center after returning from manage subscriptions");
        CustomerCenterViewModelImpl.launchRefreshIfPossible();
      L_11:
        return;
    }

    public void onActivityStarted() {
        if (if-eqz(wasBackgrounded)) goto L_e;
        wasBackgrounded = 0;
        if (if-nez(shouldRefreshOnResume)) goto L_e;
        CustomerCenterViewModelImpl.launchRefreshIfPossible();
      L_e:
        return;
    }

    public void onActivityStopped(boolean p0) {
        if (if-nez(p0)) goto L_5;
        wasBackgrounded = 1;
      L_5:
        return;
    }

    public void onCustomActionSelected(CustomActionData p0) {
        p0.getClass();
        CustomerCenterViewModelImpl.notifyListenersForCustomActionSelected(p0);
        return;
    }

    public void onNavigationButtonPressed(Context p0, Function0 p1) {
        p0.getClass();
        p1.getClass();
        _state.getValue();
        if (if-eqz(v2)) goto L_35;
        MutableStateFlow.getValue(..).getCurrentDestination();
        if (if-eqz(CustomerCenterState$Success.getCurrentDestination(..))) goto L_35;
        MutableStateFlow.getValue(..).getCurrentDestination();
        Object.getClass();
        CustomerCenterDestination$PromotionalOffer.getData();
        PromotionalOfferData.getOriginalPath();
        CustomerCenterViewModelImpl.dismissPromotionalOffer(p0, PromotionalOfferData.getOriginalPath(..));
        return;
      L_35:
        CustomerCenterViewModelImpl.getState();
        StateFlow.getValue();
        StateFlow.getValue(..).getNavigationButtonType();
      L_45:
        _state.getValue();
        if (if-eqz(v4)) goto L_8a;
        if (if-ne(CustomerCenterState.getNavigationButtonType(..), CustomerCenterState$NavigationButtonType.BACK)) goto L_8a;
        MutableStateFlow.getValue(..).getNavigationState();
        CustomerCenterNavigationState.getCanNavigateBack();
        if (if-eqz(CustomerCenterNavigationState.getCanNavigateBack(..))) goto L_87;
        MutableStateFlow.getValue(..).getNavigationState();
        CustomerCenterNavigationState.pop();
        CustomerCenterNavigationState.getCanNavigateBack();
        if (if-eqz(CustomerCenterNavigationState.getCanNavigateBack(..))) goto L_71;
      L_6f:
      L_71:
      L_74:
        CustomerCenterState$Success.copy$default(MutableStateFlow.getValue(..), 0, 0, 0, 0, 0, 0, CustomerCenterNavigationState.pop(..), CustomerCenterState$NavigationButtonType.BACK, 0, 0, 0, 1855, 0);
      L_87:
      L_8a:
      L_8c:
        _state.d(MutableStateFlow.getValue(..), CustomerCenterState$NotLoaded.INSTANCE);
        if (if-eqz(MutableStateFlow.d(..))) goto L_45;
        if (if-ne(CustomerCenterState.getNavigationButtonType(..), CustomerCenterState$NavigationButtonType.CLOSE)) goto L_99;
        p1.invoke();
      L_99:
        return;
    }

    public void openURL(Context p0, String p1, CustomerCenterConfigData$HelpPath$OpenMethod p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p2.ordinal();
        if (if-eq(CustomerCenterViewModelImpl$WhenMappings.$EnumSwitchMapping$1, 1)) goto L_1e;
        if (if-ne(CustomerCenterViewModelImpl$WhenMappings.$EnumSwitchMapping$1, 2)) goto L_1a;
      L_1a:
        ra0.d();
        return;
      L_1e:
      L_20:
        URLOpener.INSTANCE.openURL$revenuecatui_defaultsRelease(p0, p1, URLOpeningMethod.IN_APP_BROWSER);
        return;
    }

    public void pathButtonPressed(Context p0, CustomerCenterConfigData$HelpPath p1, PurchaseInformation p2) {
        p0.getClass();
        p1.getClass();
        CustomerCenterViewModelImpl.notifyListenersForManagementOptionSelected(p1, p2);
        p1.getFeedbackSurvey();
        if (if-eqz(CustomerCenterConfigData$HelpPath.getFeedbackSurvey(..))) goto L_18;
        new CustomerCenterViewModelImpl$pathButtonPressed$1$1(this, p1, p0, p2);
        CustomerCenterViewModelImpl.displayFeedbackSurvey(CustomerCenterConfigData$HelpPath.getFeedbackSurvey(..), new CustomerCenterViewModelImpl$pathButtonPressed$1$1(..));
        return;
      L_18:
        fp6.a(this);
        new CustomerCenterViewModelImpl$pathButtonPressed$2(this, p0, p2, p1, 0);
        BuildersKt.d(fp6.a(..), 0, 0, new CustomerCenterViewModelImpl$pathButtonPressed$2(..), 3);
        return;
    }

    public void refreshColors(fl0 p0, boolean p1) {
        p0.getClass();
        isDarkMode = p1;
        _colorScheme.setValue(p0);
        return;
    }

    public Object refreshCustomerCenter(nv0 p0) {
        CustomerCenterViewModelImpl.loadCustomerCenter(1, p0);
        if (if-ne(CustomerCenterViewModelImpl.loadCustomerCenter(..), CoroutineSingletons.d)) goto L_a;
        return CustomerCenterViewModelImpl.loadCustomerCenter(..);
      L_a:
        return Unit.a;
    }

    public void refreshStateIfLocaleChanged() {
        CustomerCenterViewModelImpl.getCurrentLocaleList();
        _lastLocaleList.getValue();
        Intrinsics.c(MutableStateFlow.getValue(..), CustomerCenterViewModelImpl.getCurrentLocaleList(..));
        if (if-nez(Intrinsics.c(..))) goto L_15;
        _lastLocaleList.setValue(CustomerCenterViewModelImpl.getCurrentLocaleList(..));
      L_15:
        return;
    }

    public Object restorePurchases(nv0 p0) {
        if (if-eqz(v2)) goto L_17;
        if (if-eqz(v5)) goto L_17;
        label = label;
      L_17:
        new CustomerCenterViewModelImpl$restorePurchases$1(this, p0);
      L_1c:
        if (if-eqz(label)) goto L_52;
        if (if-eq(label, 1)) goto L_4a;
        if (if-eq(label, 2)) goto L_41;
        if (if-ne(label, 3)) goto L_3a;
        b.b(result);
      L_3a:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_41:
        b.b(result);
      L_48:
      L_4a:
        b.b(result);
      L_52:
        b.b(result);
        L$0 = L$0;
        label = 1;
        L$0.shouldResumeRestorePurchases(listener, "listener", L$0);
        if (if-ne(CustomerCenterViewModelImpl.shouldResumeRestorePurchases(..), CoroutineSingletons.d)) goto L_64;
      L_64:
        Boolean.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_159;
        purchases.getCustomerCenterListener();
        L$0 = L$0;
        label = 2;
        L$0.shouldResumeRestorePurchases(PurchasesType.getCustomerCenterListener(..), "purchases.customerCenterListener", L$0);
        if (if-ne(CustomerCenterViewModelImpl.shouldResumeRestorePurchases(..), CoroutineSingletons.d)) goto L_48;
      L_7f:
        Boolean.booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_89;
      L_89:
        "purchases.customerCenterListener".notifyListenersForRestoreStarted();
      L_8e:
        _state.getValue();
        if (if-eqz(v8)) goto L_b5;
        CustomerCenterState$Success.copy$default(MutableStateFlow.getValue(..), 0, 0, 0, 0, RestorePurchasesState.RESTORING, 0, 0, 0, 0, 0, 0, 2031, 0);
      L_b5:
        _state.d(MutableStateFlow.getValue(..), CustomerCenterState$Success.copy$default(..));
        if (if-eqz(MutableStateFlow.d(..))) goto L_8e;
        L$0 = "purchases.customerCenterListener";
        label = 3;
        purchases.awaitRestore(L$0);
        if (if-ne(PurchasesType.awaitRestore(..), CoroutineSingletons.d)) goto L_c8;
      L_c7:
        return CoroutineSingletons.d;
      L_c8:
      L_c9:
        PurchasesType.awaitRestore(..).getActiveSubscriptions();
        Collection.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_e3;
        PurchasesType.awaitRestore(..).getNonSubscriptionTransactions();
        Collection.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_e2;
      L_e2:
      L_e3:
        "purchases.customerCenterListener".notifyListenersForRestoreCompleted(PurchasesType.awaitRestore(..));
      L_e8:
        _state.getValue();
        if (if-eqz("purchases.customerCenterListener")) goto L_115;
        if (if-eqz(0)) goto L_fc;
      L_fa:
      L_fc:
      L_ff:
        CustomerCenterState$Success.copy$default(MutableStateFlow.getValue(..), 0, 0, 0, 0, RestorePurchasesState.PURCHASES_RECOVERED, 0, 0, 0, 0, 0, 0, 2031, 0);
      L_115:
        _state.d(MutableStateFlow.getValue(..), CustomerCenterState$Success.copy$default(..));
        if (if-eqz(MutableStateFlow.d(..))) goto L_e8;
      L_11e:
        Logger.INSTANCE.e("Error restoring purchases", _state);
        _state.getError();
        "purchases.customerCenterListener".notifyListenersForRestoreFailed(PurchasesException.getError(..));
      L_12e:
        _state.getValue();
        if (if-eqz("Error restoring purchases")) goto L_150;
        CustomerCenterState$Success.copy$default(MutableStateFlow.getValue(..), 0, 0, 0, 0, RestorePurchasesState.PURCHASES_NOT_FOUND, 0, 0, 0, 0, 0, 0, 2031, 0);
      L_150:
        _state.d(MutableStateFlow.getValue(..), CustomerCenterState$Success.copy$default(..));
        if (if-eqz(MutableStateFlow.d(..))) goto L_12e;
      L_156:
        return Unit.a;
      L_159:
        return Unit.a;
    }

    public void selectPurchase(PurchaseInformation p0) {
        p0.getClass();
      L_9:
        _state.getValue();
        if (if-eqz(v5)) goto L_6c;
        MutableStateFlow.getValue(..).getCustomerCenterConfigData();
        CustomerCenterConfigData.getManagementScreen();
        if (if-eqz(CustomerCenterConfigData.getManagementScreen(..))) goto L_59;
        MutableStateFlow.getValue(..).getCustomerCenterConfigData();
        CustomerCenterConfigData.getLocalization();
        CustomerCenterViewModelImpl.supportedPaths(p0, CustomerCenterConfigData.getManagementScreen(..), CustomerCenterConfigData.getLocalization(..));
        PathUtils.INSTANCE.filterSubscriptionSpecificPaths(CustomerCenterViewModelImpl.supportedPaths(..));
        MutableStateFlow.getValue(..).getNavigationState();
        CustomerCenterConfigData$Screen.getTitle();
        new CustomerCenterDestination$SelectedPurchaseDetail(p0, CustomerCenterConfigData$Screen.getTitle(..));
        CustomerCenterNavigationState.push(new CustomerCenterDestination$SelectedPurchaseDetail(..));
        CustomerCenterState$Success.copy$default(MutableStateFlow.getValue(..), 0, 0, 0, PathUtils.filterSubscriptionSpecificPaths(..), 0, 0, CustomerCenterNavigationState.push(..), CustomerCenterState$NavigationButtonType.BACK, 0, 0, 0, 1847, 0);
      L_59:
        Logger.INSTANCE.e("No management screen available in the customer center config data");
        new PurchasesError(PurchasesErrorCode.UnknownError, "No management screen available in the customer center config data");
        new CustomerCenterState$Error(new PurchasesError(..));
      L_6c:
        _state.d(MutableStateFlow.getValue(..), new CustomerCenterState$Error(..));
        if (if-eqz(MutableStateFlow.d(..))) goto L_9;
        return;
    }

    public void showCreateSupportTicket() {
        _state.getValue();
        if (if-nez(v2)) goto L_f;
      L_f:
      L_11:
        _state.getValue();
        if (if-eqz(v5)) goto L_67;
        new CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$1(this);
        new CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$2(this);
        new CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$3(this);
        new CreateSupportTicketData(new CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$1(..), new CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$2(..), new CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$3(..));
        MutableStateFlow.getValue(..).getCustomerCenterConfigData();
        CustomerCenterConfigData.getLocalization();
        CustomerCenterConfigData$Localization.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.SUPPORT_TICKET_CREATE);
        new CustomerCenterDestination$CreateSupportTicket(new CreateSupportTicketData(..), CustomerCenterConfigData$Localization.commonLocalizedString(..));
        MutableStateFlow.getValue(..).getNavigationState();
        CustomerCenterNavigationState.push(new CustomerCenterDestination$CreateSupportTicket(..));
        CustomerCenterState$Success.copy$default(MutableStateFlow.getValue(..), 0, 0, 0, 0, 0, 0, CustomerCenterNavigationState.push(..), CustomerCenterState$NavigationButtonType.BACK, 0, 0, 0, 1855, 0);
      L_67:
        _state.d(MutableStateFlow.getValue(..), CustomerCenterState$Success.copy$default(..));
        if (if-eqz(MutableStateFlow.d(..))) goto L_11;
      L_6d:
        return;
    }

    public void showPaywall(Context p0) {
        p0.getClass();
        _state.getValue();
        if (if-nez(v1)) goto L_10;
        return;
      L_10:
        MutableStateFlow.getValue(..).getNoActiveScreenOffering();
        if (if-eqz(CustomerCenterState$Success.getNoActiveScreenOffering(..))) goto L_1c;
        CustomerCenterViewModelImpl.launchPaywallActivity(p0, CustomerCenterState$Success.getNoActiveScreenOffering(..));
        return;
      L_1c:
        CustomerCenterViewModelImpl.tryFallbackToCurrentOffering(p0);
        return;
    }

    public void showVirtualCurrencyBalances() {
        _state.getValue();
        if (if-nez(v2)) goto L_f;
      L_f:
        MutableStateFlow.getValue(..).getCustomerCenterConfigData();
        CustomerCenterConfigData.getSupport();
        CustomerCenterConfigData$Support.getDisplayVirtualCurrencies();
        Intrinsics.c(CustomerCenterConfigData$Support.getDisplayVirtualCurrencies(..), Boolean.TRUE);
        if (if-nez(Intrinsics.c(..))) goto L_26;
      L_26:
      L_28:
        _state.getValue();
        if (if-eqz(v4)) goto L_66;
        MutableStateFlow.getValue(..).getCustomerCenterConfigData();
        CustomerCenterConfigData.getLocalization();
        CustomerCenterConfigData$Localization.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.VIRTUAL_CURRENCY_BALANCES_SCREEN_HEADER);
        new CustomerCenterDestination$VirtualCurrencyBalances(CustomerCenterConfigData$Localization.commonLocalizedString(..));
        MutableStateFlow.getValue(..).getNavigationState();
        CustomerCenterNavigationState.push(new CustomerCenterDestination$VirtualCurrencyBalances(..));
        CustomerCenterState$Success.copy$default(MutableStateFlow.getValue(..), 0, 0, 0, 0, 0, 0, CustomerCenterNavigationState.push(..), CustomerCenterState$NavigationButtonType.BACK, 0, 0, 0, 1855, 0);
      L_66:
        _state.d(MutableStateFlow.getValue(..), CustomerCenterState$Success.copy$default(..));
        if (if-eqz(MutableStateFlow.d(..))) goto L_28;
      L_6c:
        return;
    }

    public void trackImpressionIfNeeded() {
        if (if-nez(impressionCreationData)) goto L_44;
        new CustomerCenterImpressionEvent$CreationData(0, 0, 3, 0);
        impressionCreationData = new CustomerCenterImpressionEvent$CreationData(..);
        _lastLocaleList.getValue();
        MutableStateFlow.getValue(..).b(0);
        if (if-nez(yh3.b(..))) goto L_20;
        Locale.getDefault();
      L_20:
        new Date();
        Locale.getDefault(..).toString();
        Locale.toString(..).getClass();
        new CustomerCenterImpressionEvent$Data(new Date(..), isDarkMode, Locale.toString(..), 0, 0, 0, 56, 0);
        new CustomerCenterImpressionEvent(0, new CustomerCenterImpressionEvent$Data(..), 1, 0);
        purchases.track(new CustomerCenterImpressionEvent(..));
      L_44:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.TransactionDetails
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

public abstract class TransactionDetails {
    public static final int $stable;
    private final boolean isSandbox;
    private final Price price;
    private final String productIdentifier;
    private final Store store;

    private TransactionDetails(String p0, Store p1, Price p2, boolean p3) {
        new Object();
        productIdentifier = p0;
        store = p1;
        price = p2;
        isSandbox = p3;
        return;
    }

    public TransactionDetails(String p0, Store p1, Price p2, boolean p3, DefaultConstructorMarker p4) {
        new TransactionDetails(p0, p1, p2, p3);
        return;
    }

    public Price getPrice() {
        return price;
    }

    public String getProductIdentifier() {
        return productIdentifier;
    }

    public Store getStore() {
        return store;
    }

    public boolean isSandbox() {
        return isSandbox;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.VirtualCurrencyBalancesScreenViewModel
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

public final class VirtualCurrencyBalancesScreenViewModel extends dp6 {
    public static final int $stable = 0;
    public static final VirtualCurrencyBalancesScreenViewModel$Companion Companion = null;
    private static final long STOP_TIMEOUT_MILLIS = 5000L;
    private final PurchasesType purchases;
    private final StateFlow viewState;

    static <clinit>() {
        new VirtualCurrencyBalancesScreenViewModel$Companion(0);
        Companion = new VirtualCurrencyBalancesScreenViewModel$Companion(..);
        return;
    }

    public VirtualCurrencyBalancesScreenViewModel(PurchasesType p0) {
        p0.getClass();
        new dp6();
        purchases = p0;
        new VirtualCurrencyBalancesScreenViewModel$viewState$1(new dp6(..), 0);
        FlowKt.v(new VirtualCurrencyBalancesScreenViewModel$viewState$1(..));
        fp6.a(new dp6(..));
        SharingStarted$Companion.a(2);
        FlowKt.G(FlowKt.v(..), fp6.a(..), SharingStarted$Companion.a(..), VirtualCurrencyBalancesScreenViewState$Loading.INSTANCE);
        viewState = FlowKt.G(..);
        return;
    }

    public static final PurchasesType access$getPurchases$p(VirtualCurrencyBalancesScreenViewModel p0) {
        return purchases;
    }

    public final StateFlow getViewState() {
        return viewState;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.VirtualCurrencyBalancesScreenViewModelFactory
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

public final class VirtualCurrencyBalancesScreenViewModelFactory extends kp6 {
    public static final int $stable = 8;
    private final PurchasesType purchases;

    public VirtualCurrencyBalancesScreenViewModelFactory(PurchasesType p0) {
        p0.getClass();
        new Object();
        purchases = p0;
        return;
    }

    public dp6 create(Class p0) {
        p0.getClass();
        new VirtualCurrencyBalancesScreenViewModel(purchases);
        return new VirtualCurrencyBalancesScreenViewModel(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModel$DefaultImpls
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

public final class CustomerCenterViewModel$DefaultImpls {
    public static Object loadAndDisplayPromotionalOffer$default(CustomerCenterViewModel p0, Context p1, StoreProduct p2, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer p3, CustomerCenterConfigData$HelpPath p4, PurchaseInformation p5, nv0 p6, int p7, Object p8) {
        CustomerCenterViewModel.loadAndDisplayPromotionalOffer$default(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return CustomerCenterViewModel.loadAndDisplayPromotionalOffer$default(..);
    }

    public static void openURL$default(CustomerCenterViewModel p0, Context p1, String p2, CustomerCenterConfigData$HelpPath$OpenMethod p3, int p4, Object p5) {
        CustomerCenterViewModel.openURL$default(p0, p1, p2, p3, p4, p5);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

public final class CustomerCenterViewModelImpl$Companion {
    private CustomerCenterViewModelImpl$Companion() {
        new Object();
        return;
    }

    public CustomerCenterViewModelImpl$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterViewModelImpl$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$createPurchaseInformation$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$createPurchaseInformation$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    Object result;
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$createPurchaseInformation$1(CustomerCenterViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        CustomerCenterViewModelImpl.access$createPurchaseInformation(this$0, 0, 0, 0, 0, 0, this);
        return CustomerCenterViewModelImpl.access$createPurchaseInformation(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$findActiveTransactions$$inlined$sortedBy$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

public final class CustomerCenterViewModelImpl$findActiveTransactions$$inlined$sortedBy$1 {
    public CustomerCenterViewModelImpl$findActiveTransactions$$inlined$sortedBy$1() {
        new Object();
        return;
    }

    public final int compare(Object p0, Object p1) {
        p0.getExpiresDate();
        p1.getExpiresDate();
        jm0.a(SubscriptionInfo.getExpiresDate(..), SubscriptionInfo.getExpiresDate(..));
        return jm0.a(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$findTargetProduct$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$findTargetProduct$1 extends ContinuationImpl {
    int label;
    Object result;
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$findTargetProduct$1(CustomerCenterViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        CustomerCenterViewModelImpl.access$findTargetProduct(this$0, 0, 0, this);
        return CustomerCenterViewModelImpl.access$findTargetProduct(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$getPromotionalSubscriptionOption$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$getPromotionalSubscriptionOption$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$getPromotionalSubscriptionOption$1(CustomerCenterViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        CustomerCenterViewModelImpl.access$getPromotionalSubscriptionOption(this$0, 0, 0, this);
        return CustomerCenterViewModelImpl.access$getPromotionalSubscriptionOption(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$handleSupportTicketSubmit$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$handleSupportTicketSubmit$1 extends SuspendLambda {
    final String $description;
    final String $email;
    final Function0 $onError;
    final Function0 $onSuccess;
    int label;
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$handleSupportTicketSubmit$1(String p0, String p1, CustomerCenterViewModelImpl p2, Function0 p3, Function0 p4, nv0 p5) {
        $email = p0;
        $description = p1;
        this$0 = p2;
        $onSuccess = p3;
        $onError = p4;
        new SuspendLambda(2, p5);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CustomerCenterViewModelImpl$handleSupportTicketSubmit$1($email, $description, this$0, $onSuccess, $onError, p1);
        return new CustomerCenterViewModelImpl$handleSupportTicketSubmit$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        CustomerCenterViewModelImpl$handleSupportTicketSubmit$1.invoke(p0, p1);
        return CustomerCenterViewModelImpl$handleSupportTicketSubmit$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        CustomerCenterViewModelImpl$handleSupportTicketSubmit$1.create(p0, p1);
        CustomerCenterViewModelImpl$handleSupportTicketSubmit$1.invokeSuspend(Unit.a);
        return CustomerCenterViewModelImpl$handleSupportTicketSubmit$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_1d;
        if (if-ne(label, 1)) goto L_16;
        b.b(p0);
      L_16:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_1d:
        b.b(p0);
        new StringBuilder(0);
        new StringBuilder(..).append($email);
        new StringBuilder(..).append(", Description: ");
        new StringBuilder(..).append($description);
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        CustomerCenterViewModelImpl.access$getPurchases$p(this$0);
        label = 1;
        PurchasesType.awaitCreateSupportTicket($email, $description, this);
        if (if-ne(PurchasesType.awaitCreateSupportTicket(..), CoroutineSingletons.d)) goto L_50;
        return CoroutineSingletons.d;
      L_50:
        CreateSupportTicketResult.getSuccess();
        if (if-eqz(CreateSupportTicketResult.getSuccess(..))) goto L_b3;
        Logger.INSTANCE.d("Support ticket created successfully");
        CustomerCenterViewModelImpl.access$get_state$p(this$0);
      L_65:
        MutableStateFlow.getValue();
        if (if-eqz(1)) goto L_a7;
        MutableStateFlow.getValue(..).getNavigationState();
        CustomerCenterNavigationState.pop();
        MutableStateFlow.getValue(..).getNavigationState();
        CustomerCenterNavigationState.pop();
        CustomerCenterNavigationState.getCanNavigateBack();
        if (if-eqz(CustomerCenterNavigationState.getCanNavigateBack(..))) goto L_92;
      L_90:
      L_92:
      L_95:
        CustomerCenterState$Success.copy$default(MutableStateFlow.getValue(..), 0, 0, 0, 0, 0, 0, CustomerCenterNavigationState.pop(..), CustomerCenterState$NavigationButtonType.BACK, 0, 1, 0, 1343, 0);
      L_a7:
        MutableStateFlow.d(MutableStateFlow.getValue(..), CustomerCenterState$Success.copy$default(..));
        if (if-eqz(MutableStateFlow.d(..))) goto L_65;
        $onSuccess.invoke();
      L_b3:
        Logger.INSTANCE.e("Support ticket creation returned false");
        $onError.invoke();
      L_c0:
        Logger.INSTANCE.e("Error creating support ticket", $onError);
        $onError.invoke();
      L_cc:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$launchRefreshIfPossible$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$launchRefreshIfPossible$1 extends SuspendLambda {
    int label;
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$launchRefreshIfPossible$1(CustomerCenterViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CustomerCenterViewModelImpl$launchRefreshIfPossible$1(this$0, p1);
        return new CustomerCenterViewModelImpl$launchRefreshIfPossible$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        CustomerCenterViewModelImpl$launchRefreshIfPossible$1.invoke(p0, p1);
        return CustomerCenterViewModelImpl$launchRefreshIfPossible$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        CustomerCenterViewModelImpl$launchRefreshIfPossible$1.create(p0, p1);
        CustomerCenterViewModelImpl$launchRefreshIfPossible$1.invokeSuspend(Unit.a);
        return CustomerCenterViewModelImpl$launchRefreshIfPossible$1.invokeSuspend(..);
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
        this$0.refreshCustomerCenter(0);
        if (if-ne(CustomerCenterViewModelImpl.refreshCustomerCenter(..), CoroutineSingletons.d)) goto L_22;
        return CoroutineSingletons.d;
      L_22:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$loadAndDisplayPromotionalOffer$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$loadAndDisplayPromotionalOffer$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$loadAndDisplayPromotionalOffer$1(CustomerCenterViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.loadAndDisplayPromotionalOffer(0, 0, 0, 0, 0, this);
        return CustomerCenterViewModelImpl.loadAndDisplayPromotionalOffer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$loadCustomerCenter$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$loadCustomerCenter$2 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    Object result;
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$loadCustomerCenter$2(CustomerCenterViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        CustomerCenterViewModelImpl.access$loadCustomerCenter(this$0, 0, this);
        return CustomerCenterViewModelImpl.access$loadCustomerCenter(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$loadPurchases$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$loadPurchases$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    Object result;
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$loadPurchases$1(CustomerCenterViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        CustomerCenterViewModelImpl.access$loadPurchases(this$0, 0, 0, 0, this);
        return CustomerCenterViewModelImpl.access$loadPurchases(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$onAcceptedPromotionalOffer$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$onAcceptedPromotionalOffer$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$onAcceptedPromotionalOffer$1(CustomerCenterViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.onAcceptedPromotionalOffer(0, 0, this);
        return CustomerCenterViewModelImpl.onAcceptedPromotionalOffer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$pathButtonPressed$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$pathButtonPressed$1$1 extends Lambda {
    final Context $context;
    final CustomerCenterConfigData$HelpPath $path;
    final PurchaseInformation $purchaseInformation;
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$pathButtonPressed$1$1(CustomerCenterViewModelImpl p0, CustomerCenterConfigData$HelpPath p1, Context p2, PurchaseInformation p3) {
        this$0 = p0;
        $path = p1;
        $context = p2;
        $purchaseInformation = p3;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        CustomerCenterViewModelImpl$pathButtonPressed$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option p0) {
        if (if-eqz(p0)) goto L_31;
        $path.getType();
        $path.getUrl();
        p0.getId();
        CustomerCenterViewModelImpl.access$trackCustomerCenterEventOptionChosen(this$0, CustomerCenterConfigData$HelpPath.getType(..), CustomerCenterConfigData$HelpPath.getUrl(..), CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option.getId(..));
        p0.getId();
        CustomerCenterViewModelImpl.access$notifyListenersForFeedbackSurveyCompleted(this$0, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option.getId(..));
        fp6.a(this$0);
        new CustomerCenterViewModelImpl$pathButtonPressed$1$1$1$1(this$0, $context, $purchaseInformation, p0, $path, 0);
        BuildersKt.d(fp6.a(..), 0, 0, new CustomerCenterViewModelImpl$pathButtonPressed$1$1$1$1(..), 3);
        return;
      L_31:
        CustomerCenterViewModelImpl.access$goBackToMain(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$pathButtonPressed$1$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$pathButtonPressed$1$1$1$1 extends SuspendLambda {
    final Context $context;
    final CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option $it;
    final CustomerCenterConfigData$HelpPath $path;
    final PurchaseInformation $purchaseInformation;
    int label;
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$pathButtonPressed$1$1$1$1(CustomerCenterViewModelImpl p0, Context p1, PurchaseInformation p2, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option p3, CustomerCenterConfigData$HelpPath p4, nv0 p5) {
        this$0 = p0;
        $context = p1;
        $purchaseInformation = p2;
        $it = p3;
        $path = p4;
        new SuspendLambda(2, p5);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CustomerCenterViewModelImpl$pathButtonPressed$1$1$1$1(this$0, $context, $purchaseInformation, $it, $path, p1);
        return new CustomerCenterViewModelImpl$pathButtonPressed$1$1$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        CustomerCenterViewModelImpl$pathButtonPressed$1$1$1$1.invoke(p0, p1);
        return CustomerCenterViewModelImpl$pathButtonPressed$1$1$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        CustomerCenterViewModelImpl$pathButtonPressed$1$1$1$1.create(p0, p1);
        CustomerCenterViewModelImpl$pathButtonPressed$1$1$1$1.invokeSuspend(Unit.a);
        return CustomerCenterViewModelImpl$pathButtonPressed$1$1$1$1.invokeSuspend(..);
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
        if (if-eqz($purchaseInformation)) goto L_25;
        $purchaseInformation.getProduct();
      L_25:
        $it.getPromotionalOffer();
        label = 1;
        CustomerCenterViewModelImpl.access$handlePromotionalOffer(this$0, $context, PurchaseInformation.getProduct(..), CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option.getPromotionalOffer(..), $path, $purchaseInformation, "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(CustomerCenterViewModelImpl.access$handlePromotionalOffer(..), CoroutineSingletons.d)) goto L_3a;
        return CoroutineSingletons.d;
      L_3a:
        Boolean.booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_52;
        CustomerCenterViewModelImpl.access$goBackToMain(this$0);
        CustomerCenterViewModelImpl.access$mainPathAction(this$0, $path, $context, $purchaseInformation);
      L_52:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$pathButtonPressed$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$pathButtonPressed$2 extends SuspendLambda {
    final Context $context;
    final CustomerCenterConfigData$HelpPath $path;
    final PurchaseInformation $purchaseInformation;
    int label;
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$pathButtonPressed$2(CustomerCenterViewModelImpl p0, Context p1, PurchaseInformation p2, CustomerCenterConfigData$HelpPath p3, nv0 p4) {
        this$0 = p0;
        $context = p1;
        $purchaseInformation = p2;
        $path = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CustomerCenterViewModelImpl$pathButtonPressed$2(this$0, $context, $purchaseInformation, $path, p1);
        return new CustomerCenterViewModelImpl$pathButtonPressed$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        CustomerCenterViewModelImpl$pathButtonPressed$2.invoke(p0, p1);
        return CustomerCenterViewModelImpl$pathButtonPressed$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        CustomerCenterViewModelImpl$pathButtonPressed$2.create(p0, p1);
        CustomerCenterViewModelImpl$pathButtonPressed$2.invokeSuspend(Unit.a);
        return CustomerCenterViewModelImpl$pathButtonPressed$2.invokeSuspend(..);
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
        if (if-eqz($purchaseInformation)) goto L_25;
        $purchaseInformation.getProduct();
      L_25:
        $path.getPromotionalOffer();
        label = 1;
        CustomerCenterViewModelImpl.access$handlePromotionalOffer(this$0, $context, PurchaseInformation.getProduct(..), CustomerCenterConfigData$HelpPath.getPromotionalOffer(..), $path, $purchaseInformation, "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(CustomerCenterViewModelImpl.access$handlePromotionalOffer(..), CoroutineSingletons.d)) goto L_3a;
        return CoroutineSingletons.d;
      L_3a:
        Boolean.booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_4d;
        CustomerCenterViewModelImpl.access$mainPathAction(this$0, $path, $context, $purchaseInformation);
      L_4d:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$restorePurchases$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$restorePurchases$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$restorePurchases$1(CustomerCenterViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.restorePurchases(this);
        return CustomerCenterViewModelImpl.restorePurchases(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$shouldResumeRestorePurchases$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$shouldResumeRestorePurchases$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$shouldResumeRestorePurchases$1(CustomerCenterViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        CustomerCenterViewModelImpl.access$shouldResumeRestorePurchases(this$0, 0, 0, this);
        return CustomerCenterViewModelImpl.access$shouldResumeRestorePurchases(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$shouldResumeRestorePurchases$shouldResume$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$shouldResumeRestorePurchases$shouldResume$1$1 {
    final CancellableContinuation $continuation;

    public CustomerCenterViewModelImpl$shouldResumeRestorePurchases$shouldResume$1$1(CancellableContinuation p0) {
        $continuation = p0;
        new Object();
        return;
    }

    public final void resume(boolean p0) {
        Boolean.valueOf(p0);
        CancellableContinuationExtensionsKt.safeResume($continuation, Boolean.valueOf(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$1 extends Lambda {
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$1(CustomerCenterViewModelImpl p0) {
        this$0 = p0;
        new Lambda(4);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2, Object p3) {
        CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$1.invoke(p0, p1, p2, p3);
        return Unit.a;
    }

    public final void invoke(String p0, String p1, Function0 p2, Function0 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        CustomerCenterViewModelImpl.access$handleSupportTicketSubmit(this$0, p0, p1, p2, p3);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$2 extends Lambda {
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$2(CustomerCenterViewModelImpl p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$2.invoke();
        return Unit.a;
    }

    public final void invoke() {
        CustomerCenterViewModelImpl.access$goBackToMain(this$0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$3 extends Lambda {
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$3(CustomerCenterViewModelImpl p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$3.invoke();
        return Unit.a;
    }

    public final void invoke() {
        CustomerCenterViewModelImpl.access$goBackToMain(this$0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$state$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$state$1 extends SuspendLambda {
    int label;
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$state$1(CustomerCenterViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CustomerCenterViewModelImpl$state$1(this$0, p1);
        return new CustomerCenterViewModelImpl$state$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        CustomerCenterViewModelImpl$state$1.invoke(p0, p1);
        return CustomerCenterViewModelImpl$state$1.invoke(..);
    }

    public final Object invoke(FlowCollector p0, nv0 p1) {
        CustomerCenterViewModelImpl$state$1.create(p0, p1);
        CustomerCenterViewModelImpl$state$1.invokeSuspend(Unit.a);
        return CustomerCenterViewModelImpl$state$1.invokeSuspend(..);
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
        CustomerCenterViewModelImpl.access$get_state$p(this$0);
        MutableStateFlow.getValue();
        if (if-nez(label)) goto L_2f;
        if (if-nez(label)) goto L_2f;
        if (if-eqz(MutableStateFlow.getValue(..))) goto L_3a;
      L_2f:
        label = 1;
        this$0.loadCustomerCenter(0);
        if (if-ne(CustomerCenterViewModelImpl.loadCustomerCenter(..), CoroutineSingletons.d)) goto L_3a;
        return CoroutineSingletons.d;
      L_3a:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$tryFallbackToCurrentOffering$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$tryFallbackToCurrentOffering$1 extends Lambda {
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$tryFallbackToCurrentOffering$1(CustomerCenterViewModelImpl p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        CustomerCenterViewModelImpl$tryFallbackToCurrentOffering$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        new StringBuilder("Failed to get current offering: ");
        p0.getMessage();
        new StringBuilder(..).append(PurchasesError.getMessage(..));
        new StringBuilder(..).toString();
        p0.getCode();
        CustomerCenterViewModelImpl.access$handlePaywallError(this$0, StringBuilder.toString(..), PurchasesError.getCode(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.CustomerCenterViewModelImpl$tryFallbackToCurrentOffering$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class CustomerCenterViewModelImpl$tryFallbackToCurrentOffering$2 extends Lambda {
    final Context $context;
    final CustomerCenterViewModelImpl this$0;

    public CustomerCenterViewModelImpl$tryFallbackToCurrentOffering$2(CustomerCenterViewModelImpl p0, Context p1) {
        this$0 = p0;
        $context = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        CustomerCenterViewModelImpl$tryFallbackToCurrentOffering$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Offerings p0) {
        p0.getClass();
        p0.getCurrent();
        if (if-eqz(Offerings.getCurrent(..))) goto L_28;
        new StringBuilder("Falling back to current offering: ");
        Offerings.getCurrent(..).getIdentifier();
        new StringBuilder(..).append(Offering.getIdentifier(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        CustomerCenterViewModelImpl.access$launchPaywallActivity(this$0, $context, Offerings.getCurrent(..));
        return;
      L_28:
        CustomerCenterViewModelImpl.access$handlePaywallError(this$0, "No offering available for paywall presentation", PurchasesErrorCode.ConfigurationError);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.TransactionDetails$NonSubscription
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

public final class TransactionDetails$NonSubscription extends TransactionDetails {
    public static final int $stable;
    private final boolean isSandbox;
    private final Price price;
    private final String productIdentifier;
    private final Store store;

    public TransactionDetails$NonSubscription(String p0, Store p1, Price p2, boolean p3) {
        p0.getClass();
        p1.getClass();
        new TransactionDetails(p0, p1, p2, p3, 0);
        productIdentifier = p0;
        store = p1;
        price = p2;
        isSandbox = p3;
        return;
    }

    public static TransactionDetails$NonSubscription copy$default(TransactionDetails$NonSubscription p0, String p1, Store p2, Price p3, boolean p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(productIdentifier, store, price, isSandbox);
        return TransactionDetails$NonSubscription.copy(..);
    }

    public final String component1() {
        return productIdentifier;
    }

    public final Store component2() {
        return store;
    }

    public final Price component3() {
        return price;
    }

    public final boolean component4() {
        return isSandbox;
    }

    public final TransactionDetails$NonSubscription copy(String p0, Store p1, Price p2, boolean p3) {
        p0.getClass();
        p1.getClass();
        new TransactionDetails$NonSubscription(p0, p1, p2, p3);
        return new TransactionDetails$NonSubscription(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(productIdentifier, productIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(store, store)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(price, price);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        if (if-eq(isSandbox, isSandbox)) goto L_30;
        return 0;
      L_30:
        return 1;
    }

    public Price getPrice() {
        return price;
    }

    public String getProductIdentifier() {
        return productIdentifier;
    }

    public Store getStore() {
        return store;
    }

    public int hashCode() {
        productIdentifier.hashCode();
        store.hashCode();
        if (if-nez(price)) goto L_17;
      L_17:
        0.hashCode();
      L_1b:
        Boolean.hashCode(isSandbox);
        return Boolean.hashCode(..);
    }

    public boolean isSandbox() {
        return isSandbox;
    }

    public String toString() {
        new StringBuilder("NonSubscription(productIdentifier=");
        new StringBuilder(..).append(productIdentifier);
        new StringBuilder(..).append(", store=");
        new StringBuilder(..).append(store);
        new StringBuilder(..).append(", price=");
        new StringBuilder(..).append(price);
        new StringBuilder(..).append(", isSandbox=");
        sx2.s(new StringBuilder(..), isSandbox, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.TransactionDetails$Subscription
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

public final class TransactionDetails$Subscription extends TransactionDetails {
    public static final int $stable;
    private final Date expiresDate;
    private final boolean isActive;
    private final boolean isSandbox;
    private final boolean isTrial;
    private final Uri managementURL;
    private final Price price;
    private final String productIdentifier;
    private final String productPlanIdentifier;
    private final Store store;
    private final boolean willRenew;

    public TransactionDetails$Subscription(String p0, String p1, Store p2, boolean p3, boolean p4, Date p5, boolean p6, Uri p7, Price p8, boolean p9) {
        p0.getClass();
        p2.getClass();
        new TransactionDetails(p0, p2, p8, p9, 0);
        productIdentifier = p0;
        productPlanIdentifier = p1;
        store = p2;
        isActive = p3;
        willRenew = p4;
        expiresDate = p5;
        isTrial = p6;
        managementURL = p7;
        price = p8;
        isSandbox = p9;
        return;
    }

    public static TransactionDetails$Subscription copy$default(TransactionDetails$Subscription p0, String p1, String p2, Store p3, boolean p4, boolean p5, Date p6, boolean p7, Uri p8, Price p9, boolean p10, int p11, Object p12) {
        if (if-eqz(p12)) goto L_6;
      L_6:
        if (if-eqz(p12)) goto L_c;
      L_c:
        if (if-eqz(p12)) goto L_12;
      L_12:
        if (if-eqz(p12)) goto L_18;
      L_18:
        if (if-eqz(p12)) goto L_1e;
      L_1e:
        if (if-eqz(p12)) goto L_24;
      L_24:
        if (if-eqz(p12)) goto L_2a;
      L_2a:
        if (if-eqz(p12)) goto L_30;
      L_30:
        if (if-eqz(p12)) goto L_36;
      L_36:
        if (if-eqz(p11)) goto L_3c;
      L_3c:
        p0.copy(productIdentifier, productPlanIdentifier, store, isActive, willRenew, expiresDate, isTrial, managementURL, price, isSandbox);
        return TransactionDetails$Subscription.copy(..);
    }

    public final String component1() {
        return productIdentifier;
    }

    public final boolean component10() {
        return isSandbox;
    }

    public final String component2() {
        return productPlanIdentifier;
    }

    public final Store component3() {
        return store;
    }

    public final boolean component4() {
        return isActive;
    }

    public final boolean component5() {
        return willRenew;
    }

    public final Date component6() {
        return expiresDate;
    }

    public final boolean component7() {
        return isTrial;
    }

    public final Uri component8() {
        return managementURL;
    }

    public final Price component9() {
        return price;
    }

    public final TransactionDetails$Subscription copy(String p0, String p1, Store p2, boolean p3, boolean p4, Date p5, boolean p6, Uri p7, Price p8, boolean p9) {
        p0.getClass();
        p2.getClass();
        new TransactionDetails$Subscription(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9);
        return new TransactionDetails$Subscription(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(productIdentifier, productIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(productPlanIdentifier, productPlanIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(store, store)) goto L_29;
        return 0;
      L_29:
        if (if-eq(isActive, isActive)) goto L_30;
        return 0;
      L_30:
        if (if-eq(willRenew, willRenew)) goto L_37;
        return 0;
      L_37:
        Intrinsics.c(expiresDate, expiresDate);
        if (if-nez(Intrinsics.c(..))) goto L_42;
        return 0;
      L_42:
        if (if-eq(isTrial, isTrial)) goto L_49;
        return 0;
      L_49:
        Intrinsics.c(managementURL, managementURL);
        if (if-nez(Intrinsics.c(..))) goto L_54;
        return 0;
      L_54:
        Intrinsics.c(price, price);
        if (if-nez(Intrinsics.c(..))) goto L_5f;
        return 0;
      L_5f:
        if (if-eq(isSandbox, isSandbox)) goto L_66;
        return 0;
      L_66:
        return 1;
    }

    public final Date getExpiresDate() {
        return expiresDate;
    }

    public final Uri getManagementURL() {
        return managementURL;
    }

    public Price getPrice() {
        return price;
    }

    public String getProductIdentifier() {
        return productIdentifier;
    }

    public final String getProductPlanIdentifier() {
        return productPlanIdentifier;
    }

    public Store getStore() {
        return store;
    }

    public final boolean getWillRenew() {
        return willRenew;
    }

    public int hashCode() {
        productIdentifier.hashCode();
        if (if-nez(productPlanIdentifier)) goto L_10;
      L_10:
        0.hashCode();
      L_14:
        store.hashCode();
        xp5.e(Object.hashCode(..), 31, isActive);
        xp5.e(xp5.e(..), 31, willRenew);
        if (if-nez(expiresDate)) goto L_30;
      L_30:
        0.hashCode();
      L_34:
        xp5.e(xp5.e(..), 31, isTrial);
        if (if-nez(managementURL)) goto L_42;
      L_42:
        0.hashCode();
      L_46:
        if (if-nez(price)) goto L_4d;
      L_4d:
        price.hashCode();
      L_51:
        Boolean.hashCode(isSandbox);
        return Boolean.hashCode(..);
    }

    public final boolean isActive() {
        return isActive;
    }

    public boolean isSandbox() {
        return isSandbox;
    }

    public final boolean isTrial() {
        return isTrial;
    }

    public String toString() {
        new StringBuilder("Subscription(productIdentifier=");
        new StringBuilder(..).append(productIdentifier);
        new StringBuilder(..).append(", productPlanIdentifier=");
        new StringBuilder(..).append(productPlanIdentifier);
        new StringBuilder(..).append(", store=");
        new StringBuilder(..).append(store);
        new StringBuilder(..).append(", isActive=");
        new StringBuilder(..).append(isActive);
        new StringBuilder(..).append(", willRenew=");
        new StringBuilder(..).append(willRenew);
        new StringBuilder(..).append(", expiresDate=");
        new StringBuilder(..).append(expiresDate);
        new StringBuilder(..).append(", isTrial=");
        new StringBuilder(..).append(isTrial);
        new StringBuilder(..).append(", managementURL=");
        new StringBuilder(..).append(managementURL);
        new StringBuilder(..).append(", price=");
        new StringBuilder(..).append(price);
        new StringBuilder(..).append(", isSandbox=");
        sx2.s(new StringBuilder(..), isSandbox, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.VirtualCurrencyBalancesScreenViewModel$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

public final class VirtualCurrencyBalancesScreenViewModel$Companion {
    private VirtualCurrencyBalancesScreenViewModel$Companion() {
        new Object();
        return;
    }

    public VirtualCurrencyBalancesScreenViewModel$Companion(DefaultConstructorMarker p0) {
        new VirtualCurrencyBalancesScreenViewModel$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.VirtualCurrencyBalancesScreenViewModel$viewState$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

final class VirtualCurrencyBalancesScreenViewModel$viewState$1 extends SuspendLambda {
    private Object L$0;
    int label;
    final VirtualCurrencyBalancesScreenViewModel this$0;

    public VirtualCurrencyBalancesScreenViewModel$viewState$1(VirtualCurrencyBalancesScreenViewModel p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new VirtualCurrencyBalancesScreenViewModel$viewState$1(this$0, p1);
        L$0 = p0;
        return new VirtualCurrencyBalancesScreenViewModel$viewState$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        VirtualCurrencyBalancesScreenViewModel$viewState$1.invoke(p0, p1);
        return VirtualCurrencyBalancesScreenViewModel$viewState$1.invoke(..);
    }

    public final Object invoke(FlowCollector p0, nv0 p1) {
        VirtualCurrencyBalancesScreenViewModel$viewState$1.create(p0, p1);
        VirtualCurrencyBalancesScreenViewModel$viewState$1.invokeSuspend(Unit.a);
        return VirtualCurrencyBalancesScreenViewModel$viewState$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_39;
        if (if-eq(label, 1)) goto L_31;
        if (if-eq(label, 2)) goto L_29;
        if (if-eq(label, 3)) goto L_1e;
        if (if-ne(label, 4)) goto L_18;
        b.b(p0);
      L_18:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_1e:
        b.b(p0);
      L_29:
        b.b(p0);
      L_31:
        b.b(p0);
      L_39:
        b.b(p0);
        L$0 = L$0;
        label = 1;
        L$0.emit(VirtualCurrencyBalancesScreenViewState$Loading.INSTANCE, "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(FlowCollector.emit(..), CoroutineSingletons.d)) goto L_4d;
      L_4d:
      L_4e:
        VirtualCurrencyBalancesScreenViewModel.access$getPurchases$p(this$0);
        PurchasesType.invalidateVirtualCurrenciesCache();
        VirtualCurrencyBalancesScreenViewModel.access$getPurchases$p(this$0);
        L$0 = L$0;
        label = 2;
        PurchasesType.awaitGetVirtualCurrencies("call to 'resume' before 'invoke' with coroutine");
        if (if-ne(PurchasesType.awaitGetVirtualCurrencies(..), CoroutineSingletons.d)) goto L_68;
      L_68:
        VirtualCurrencies.getAll();
        VirtualCurrencies.getAll(..).values();
        new VirtualCurrencyBalancesScreenViewModel$viewState$1$invokeSuspend$$inlined$sortedByDescending$1();
        CollectionsKt.i0(Map.values(..), new VirtualCurrencyBalancesScreenViewModel$viewState$1$invokeSuspend$$inlined$sortedByDescending$1(..));
        new VirtualCurrencyBalancesScreenViewState$Loaded(CollectionsKt.i0(..));
        L$0 = L$0;
        label = 3;
        L$0.emit(new VirtualCurrencyBalancesScreenViewState$Loaded(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(FlowCollector.emit(..), CoroutineSingletons.d)) goto L_a1;
      L_8d:
        CollectionsKt.i0(..).getError();
        new VirtualCurrencyBalancesScreenViewState$Error(PurchasesException.getError(..));
        L$0 = 0;
        label = 4;
        L$0.emit(new VirtualCurrencyBalancesScreenViewState$Error(..), FlowCollector.emit(..));
        if (if-ne(FlowCollector.emit(..), CoroutineSingletons.d)) goto L_a1;
      L_a0:
        return CoroutineSingletons.d;
      L_a1:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel.VirtualCurrencyBalancesScreenViewModel$viewState$1$invokeSuspend$$inlined$sortedByDescending$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel;

public final class VirtualCurrencyBalancesScreenViewModel$viewState$1$invokeSuspend$$inlined$sortedByDescending$1 {
    public VirtualCurrencyBalancesScreenViewModel$viewState$1$invokeSuspend$$inlined$sortedByDescending$1() {
        new Object();
        return;
    }

    public final int compare(Object p0, Object p1) {
        p1.getBalance();
        Integer.valueOf(VirtualCurrency.getBalance(..));
        p0.getBalance();
        Integer.valueOf(VirtualCurrency.getBalance(..));
        Integer.valueOf(..).compareTo(Integer.valueOf(..));
        return Comparable.compareTo(..);
    }

}

