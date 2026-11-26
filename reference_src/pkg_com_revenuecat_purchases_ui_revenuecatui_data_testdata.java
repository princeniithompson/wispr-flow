// Package bundle: com.revenuecat.purchases.ui.revenuecatui.data.testdata (10 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.testdata.MockResourceProvider
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data.testdata;

public final class MockResourceProvider {
    public static final int $stable = 8;
    private final List assetPaths;
    private final Map downloadedFilesByUrl;
    private final Map fontFamiliesByXmlResourceId;
    private final AssetManager mockAssetManager;
    private final Map resourceIds;

    public MockResourceProvider() {
        new MockResourceProvider(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public MockResourceProvider(Map p0, List p1, Map p2, Map p3, AssetManager p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        resourceIds = p0;
        assetPaths = p1;
        downloadedFilesByUrl = p2;
        fontFamiliesByXmlResourceId = p3;
        mockAssetManager = p4;
        return;
    }

    public MockResourceProvider(Map p0, List p1, Map p2, Map p3, AssetManager p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_8;
        c.c();
      L_8:
        if (if-eqz(p6)) goto L_e;
      L_e:
        if (if-eqz(p6)) goto L_16;
        c.c();
      L_16:
        if (if-eqz(p6)) goto L_1e;
        c.c();
      L_1e:
        if (if-eqz(p5)) goto L_23;
      L_23:
        new MockResourceProvider(c.c(..), EmptyList.d, c.c(..), c.c(..), 0);
        return;
    }

    public String getApplicationName() {
        return "Mock Paywall";
    }

    public Map getAssetFontPaths(List p0) {
        p0.getClass();
        ok0.p(p0, 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_14;
      L_14:
        new LinkedHashMap(16);
        p0.iterator();
      L_1b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_40;
        Iterable.iterator(..).next();
        d.m(Iterator.next(..), ".ttf", 0);
        if (if-eqz(d.m(..))) goto L_32;
      L_32:
        Iterator.next(..).concat(".ttf");
      L_36:
        "fonts/".concat(String.concat(..));
        new LinkedHashMap(..).put(Iterator.next(..), String.concat(..));
      L_40:
        new LinkedHashMap();
        new LinkedHashMap(..).entrySet();
        LinkedHashMap.entrySet(..).iterator();
      L_4d:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_71;
        Set.iterator(..).next();
        Iterator.next(..).getValue();
        assetPaths.contains(Map$Entry.getValue(..));
        if (if-eqz(List.contains(..))) goto L_4d;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_71:
        return new LinkedHashMap(..);
    }

    public AssetManager getAssetManager() {
        return mockAssetManager;
    }

    public DownloadedFontFamily getCachedFontFamilyOrStartDownload(UiConfig$AppConfig$FontsConfig$FontInfo$Name p0) {
        p0.getClass();
        p0.getUrl();
        downloadedFilesByUrl.get(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getUrl(..));
        return Map.get(..);
    }

    public Locale getLocale() {
        Locale.getDefault();
        Locale.getDefault(..).getClass();
        return Locale.getDefault(..);
    }

    public int getResourceIdentifier(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        resourceIds.get(p1);
        if (if-eqz(Map.get(..))) goto L_1d;
        Map.get(..).get(p0);
        if (if-eqz(Map.get(..))) goto L_1d;
        Map.get(..).intValue();
        return Integer.intValue(..);
      L_1d:
        return 0;
    }

    public String getString(int p0, Object[] p1) {
        p1.getClass();
        if (if-ne(p0, R$string.restore_purchases)) goto L_a;
        return "Restore purchases";
      L_a:
        if (if-ne(p0, R$string.annual)) goto L_11;
        return "Annual";
      L_11:
        if (if-ne(p0, R$string.semester)) goto L_18;
        return "6 month";
      L_18:
        if (if-ne(p0, R$string.quarter)) goto L_1f;
        return "3 month";
      L_1f:
        if (if-ne(p0, R$string.bimonthly)) goto L_26;
        return "2 month";
      L_26:
        if (if-ne(p0, R$string.monthly)) goto L_2d;
        return "Monthly";
      L_2d:
        if (if-ne(p0, R$string.weekly)) goto L_34;
        return "Weekly";
      L_34:
        if (if-ne(p0, R$string.lifetime)) goto L_3b;
        return "Lifetime";
      L_3b:
        if (if-ne(p0, R$string.continue_cta)) goto L_42;
        return "Continue";
      L_42:
        if (if-ne(p0, R$string.default_offer_details_with_intro_offer)) goto L_49;
        return "Start your {{ sub_offer_duration }} trial, then {{ total_price_and_per_month }}.";
      L_49:
        if (if-ne(p0, R$string.package_discount)) goto L_62;
        new StringBuilder();
        new StringBuilder(..).append(0);
        new StringBuilder(..).append("% off");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
      L_62:
        ts3.h("% off", "Unknown string resource ");
        return 0;
    }

    public x02 getXmlFontFamily(int p0) {
        Integer.valueOf(p0);
        fontFamiliesByXmlResourceId.get(Integer.valueOf(..));
        return Map.get(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.testdata.MockViewModel
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data.testdata;

public final class MockViewModel extends dp6 {
    public static final int $stable = 0;
    private static final MockViewModel$Companion Companion = null;
    private static final long MILLIS_2025_01_25 = 1737763200000L;
    public static final long fakePurchaseDelayMillis = 2000L;
    private final uy3 _actionError;
    private final uy3 _actionInProgress;
    private final MutableStateFlow _state;
    private final boolean allowsPurchases;
    private int clearActionErrorCallCount;
    private int closePaywallCallCount;
    private int getWebCheckoutUrlCallCount;
    private List getWebCheckoutUrlParams;
    private int handleBackNavigationCallCount;
    private boolean handleBackNavigationResult;
    private int handlePackagePurchaseCount;
    private List handlePackagePurchaseParams;
    private int handleRestorePurchasesCallCount;
    private int handleWorkflowActionCallCount;
    private List handleWorkflowActionParams;
    private int invalidateCustomerInfoCacheCallCount;
    private List notifyUrlOpenedParams;
    private int notifyWebCheckoutOpenedCallCount;
    private int onTransitionCompleteCallCount;
    private int preloadExitOfferingCallCount;
    private final zt5 purchaseCompleted;
    private int purchaseSelectedPackageCallCount;
    private List purchaseSelectedPackageIdentifiers;
    private List purchaseSelectedPackageParams;
    private int refreshStateIfColorsChangedCallCount;
    private int refreshStateIfLocaleChangedCallCount;
    private int restorePurchasesCallCount;
    private int selectPackageCallCount;
    private List selectPackageCallParams;
    private final boolean shouldErrorOnUnsupportedMethods;
    private int trackComponentInteractionCallCount;
    private final List trackComponentInteractionParams;
    private int trackExitOfferCallCount;
    private List trackExitOfferParams;
    private int trackPaywallImpressionIfNeededCallCount;
    private int updateOptionsCallCount;
    private List updateOptionsParams;
    private final String webCheckoutUrl;
    private final zt5 workflowState;

    static <clinit>() {
        new MockViewModel$Companion(0);
        Companion = new MockViewModel$Companion(..);
        return;
    }

    public MockViewModel(PaywallMode p0, Offering p1, PaywallWarning p2, boolean p3, boolean p4, String p5) {
        p0.getClass();
        p1.getClass();
        new dp6();
        allowsPurchases = p3;
        shouldErrorOnUnsupportedMethods = p4;
        webCheckoutUrl = p5;
        h.g(Boolean.FALSE);
        purchaseCompleted = h.g(..);
        h.g(0);
        workflowState = h.g(..);
        TestData$Constants.INSTANCE.getCurrentColorScheme();
        new dp6(..).getResourceProvider();
        OfferingToStateMapperKt.validatedPaywall(p1, TestData$Constants.getCurrentColorScheme(..), MockViewModel.getResourceProvider(..));
        if (if-eqz(MockViewModel.getResourceProvider(..))) goto L_5b;
        new dp6(..).getResourceProvider();
        new VariableDataProvider(MockViewModel.getResourceProvider(..), 0, 2, 0);
        PaywallValidationResult$Legacy.getDisplayablePaywall();
        PaywallValidationResult$Legacy.getTemplate();
        OfferingToStateMapperKt.toLegacyPaywallState(p1, new VariableDataProvider(..), p0, PaywallValidationResult$Legacy.getDisplayablePaywall(..), PaywallValidationResult$Legacy.getTemplate(..), 0, "US", p2);
      L_5b:
        if (if-eqz(MockViewModel.getResourceProvider(..))) goto L_d5;
        new MockPurchasesType(0, 0, 0, 0, 0, 31, 0);
        OfferingToStateMapperKt.toComponentsPaywallState$default(p1, OfferingToStateMapperKt.toLegacyPaywallState(..), 0, MockViewModel$_state$1.INSTANCE, new MockPurchasesType(..), 0, 0, 0, 0, 240, 0);
      L_7c:
        StateFlowKt.a(OfferingToStateMapperKt.toComponentsPaywallState$default(..));
        _state = StateFlowKt.a(..);
        h.g(Boolean.FALSE);
        _actionInProgress = h.g(..);
        h.g(0);
        _actionError = h.g(..);
        new ArrayList();
        trackExitOfferParams = new ArrayList(..);
        new ArrayList();
        trackComponentInteractionParams = new ArrayList(..);
        new ArrayList();
        selectPackageCallParams = new ArrayList(..);
        new ArrayList();
        getWebCheckoutUrlParams = new ArrayList(..);
        new ArrayList();
        notifyUrlOpenedParams = new ArrayList(..);
        new ArrayList();
        purchaseSelectedPackageParams = new ArrayList(..);
        new ArrayList();
        purchaseSelectedPackageIdentifiers = new ArrayList(..);
        new ArrayList();
        handlePackagePurchaseParams = new ArrayList(..);
        new ArrayList();
        handleWorkflowActionParams = new ArrayList(..);
        new ArrayList();
        updateOptionsParams = new ArrayList(..);
        return;
      L_d5:
        ra0.d();
        throw 0;
    }

    public MockViewModel(PaywallMode p0, Offering p1, PaywallWarning p2, boolean p3, boolean p4, String p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p7)) goto L_a;
        PaywallMode.Companion.getDefault();
      L_a:
        if (if-eqz(p7)) goto L_10;
      L_10:
        if (if-eqz(p7)) goto L_15;
      L_15:
        if (if-eqz(p7)) goto L_1a;
      L_1a:
        if (if-eqz(p6)) goto L_26;
      L_26:
      L_2d:
        new MockViewModel(PaywallMode$Companion.getDefault(..), this, PaywallMode$Companion.getDefault(..), p1, 0, 0);
        return;
    }

    public static final Object access$awaitSimulateActionInProgress(MockViewModel p0, nv0 p1) {
        p0.awaitSimulateActionInProgress(p1);
        return MockViewModel.awaitSimulateActionInProgress(..);
    }

    private final Object awaitSimulateActionInProgress(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new MockViewModel$awaitSimulateActionInProgress$1(this, p0);
      L_18:
        if (if-eqz(label)) goto L_32;
        if (if-ne(label, 1)) goto L_2b;
        b.b(result);
      L_2b:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_32:
        b.b(result);
        _actionInProgress.setValue(Boolean.TRUE);
        L$0 = 0;
        label = 1;
        DelayKt.b(2000L, 1, new MockViewModel$awaitSimulateActionInProgress$1(..));
        if (if-ne(DelayKt.b(..), CoroutineSingletons.d)) goto L_49;
        return CoroutineSingletons.d;
      L_49:
        _actionInProgress.setValue(Boolean.FALSE);
        return Unit.a;
    }

    private final void simulateActionInProgress() {
        fp6.a(this);
        new MockViewModel$simulateActionInProgress$1(this, 0);
        BuildersKt.d(fp6.a(..), 0, 0, new MockViewModel$simulateActionInProgress$1(..), 3);
        return;
    }

    private final void unsupportedMethod(String p0) {
        if (if-nez(shouldErrorOnUnsupportedMethods)) goto L_5;
        return;
      L_5:
        ts3.j(p0);
        return;
    }

    public static void unsupportedMethod$default(MockViewModel p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.unsupportedMethod("Not supported");
        return;
    }

    public void clearActionError() {
        clearActionErrorCallCount = clearActionErrorCallCount;
        _actionError.setValue(0);
        return;
    }

    public void closePaywall(PaywallResult p0) {
        closePaywallCallCount = closePaywallCallCount;
        return;
    }

    public zt5 getActionError() {
        return _actionError;
    }

    public zt5 getActionInProgress() {
        return _actionInProgress;
    }

    public final int getClearActionErrorCallCount() {
        return clearActionErrorCallCount;
    }

    public final int getClosePaywallCallCount() {
        return closePaywallCallCount;
    }

    public final int getGetWebCheckoutUrlCallCount() {
        return getWebCheckoutUrlCallCount;
    }

    public final List getGetWebCheckoutUrlParams() {
        return getWebCheckoutUrlParams;
    }

    public final int getHandleBackNavigationCallCount() {
        return handleBackNavigationCallCount;
    }

    public final boolean getHandleBackNavigationResult() {
        return handleBackNavigationResult;
    }

    public final int getHandlePackagePurchaseCount() {
        return handlePackagePurchaseCount;
    }

    public final List getHandlePackagePurchaseParams() {
        return handlePackagePurchaseParams;
    }

    public final int getHandleRestorePurchasesCallCount() {
        return handleRestorePurchasesCallCount;
    }

    public final int getHandleWorkflowActionCallCount() {
        return handleWorkflowActionCallCount;
    }

    public final List getHandleWorkflowActionParams() {
        return handleWorkflowActionParams;
    }

    public final int getInvalidateCustomerInfoCacheCallCount() {
        return invalidateCustomerInfoCacheCallCount;
    }

    public final List getNotifyUrlOpenedParams() {
        return notifyUrlOpenedParams;
    }

    public final int getNotifyWebCheckoutOpenedCallCount() {
        return notifyWebCheckoutOpenedCallCount;
    }

    public final int getOnTransitionCompleteCallCount() {
        return onTransitionCompleteCallCount;
    }

    public final int getPreloadExitOfferingCallCount() {
        return preloadExitOfferingCallCount;
    }

    public zt5 getPurchaseCompleted() {
        return purchaseCompleted;
    }

    public final int getPurchaseSelectedPackageCallCount() {
        return purchaseSelectedPackageCallCount;
    }

    public final List getPurchaseSelectedPackageIdentifiers() {
        return purchaseSelectedPackageIdentifiers;
    }

    public final List getPurchaseSelectedPackageParams() {
        return purchaseSelectedPackageParams;
    }

    public final int getRefreshStateIfColorsChangedCallCount() {
        return refreshStateIfColorsChangedCallCount;
    }

    public final int getRefreshStateIfLocaleChangedCallCount() {
        return refreshStateIfLocaleChangedCallCount;
    }

    public ResourceProvider getResourceProvider() {
        new MockResourceProvider(0, 0, 0, 0, 0, 31, 0);
        return new MockResourceProvider(..);
    }

    public final int getRestorePurchasesCallCount() {
        return restorePurchasesCallCount;
    }

    public final int getSelectPackageCallCount() {
        return selectPackageCallCount;
    }

    public final List getSelectPackageCallParams() {
        return selectPackageCallParams;
    }

    public StateFlow getState() {
        FlowKt.b(_state);
        return FlowKt.b(..);
    }

    public final int getTrackComponentInteractionCallCount() {
        return trackComponentInteractionCallCount;
    }

    public final List getTrackComponentInteractionParams() {
        return trackComponentInteractionParams;
    }

    public final int getTrackExitOfferCallCount() {
        return trackExitOfferCallCount;
    }

    public final List getTrackExitOfferParams() {
        return trackExitOfferParams;
    }

    public final int getTrackPaywallImpressionIfNeededCallCount() {
        return trackPaywallImpressionIfNeededCallCount;
    }

    public final int getUpdateOptionsCallCount() {
        return updateOptionsCallCount;
    }

    public final List getUpdateOptionsParams() {
        return updateOptionsParams;
    }

    public String getWebCheckoutUrl(PaywallAction$External$LaunchWebCheckout p0) {
        p0.getClass();
        getWebCheckoutUrlCallCount = getWebCheckoutUrlCallCount;
        getWebCheckoutUrlParams.add(p0);
        return webCheckoutUrl;
    }

    public zt5 getWorkflowState() {
        return workflowState;
    }

    public boolean handleBackNavigation() {
        handleBackNavigationCallCount = handleBackNavigationCallCount;
        return handleBackNavigationResult;
    }

    public Object handlePackagePurchase(Activity p0, Package p1, ResolvedOffer p2, nv0 p3) {
        handlePackagePurchaseCount = handlePackagePurchaseCount;
        new Pair(p0, p1);
        handlePackagePurchaseParams.add(new Pair(..));
        if (if-eqz(allowsPurchases)) goto L_18;
        MockViewModel.simulateActionInProgress();
      L_18:
        MockViewModel.unsupportedMethod("Can't purchase mock view model");
      L_1d:
        return Unit.a;
    }

    public Object handleRestorePurchases(nv0 p0) {
        handleRestorePurchasesCallCount = handleRestorePurchasesCallCount;
        if (if-eqz(allowsPurchases)) goto L_e;
        MockViewModel.simulateActionInProgress();
      L_e:
        MockViewModel.unsupportedMethod("Can't restore purchases");
      L_13:
        return Unit.a;
    }

    public void handleWorkflowAction(String p0, WorkflowTriggerType p1) {
        p0.getClass();
        p1.getClass();
        handleWorkflowActionCallCount = handleWorkflowActionCallCount;
        new Pair(p0, p1);
        handleWorkflowActionParams.add(new Pair(..));
        return;
    }

    public void invalidateCustomerInfoCache() {
        invalidateCustomerInfoCacheCallCount = invalidateCustomerInfoCacheCallCount;
        return;
    }

    public final PaywallState$Loaded$Legacy loadedLegacyState() {
        MockViewModel.getState();
        MockViewModel.getState(..).getValue();
        PaywallStateKt.loadedLegacy(StateFlow.getValue(..));
        return PaywallStateKt.loadedLegacy(..);
    }

    public void notifyUrlOpened(String p0) {
        p0.getClass();
        notifyUrlOpenedParams.add(p0);
        return;
    }

    public void notifyWebCheckoutOpened() {
        notifyWebCheckoutOpenedCallCount = notifyWebCheckoutOpenedCallCount;
        return;
    }

    public void onPaywallDismissed() {
        return;
    }

    public void onPaywallPresented() {
        return;
    }

    public void onTransitionComplete(int p0) {
        onTransitionCompleteCallCount = onTransitionCompleteCallCount;
        return;
    }

    public void preloadExitOffering() {
        preloadExitOfferingCallCount = preloadExitOfferingCallCount;
        return;
    }

    public void purchaseSelectedPackage(Activity p0) {
        purchaseSelectedPackageCallCount = purchaseSelectedPackageCallCount;
        purchaseSelectedPackageParams.add(p0);
        MockViewModel.loadedLegacyState();
        if (if-eqz(MockViewModel.loadedLegacyState(..))) goto L_2c;
        MockViewModel.loadedLegacyState(..).getSelectedPackage();
        if (if-eqz(PaywallState$Loaded$Legacy.getSelectedPackage(..))) goto L_2c;
        zt5.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_2c;
        zt5.getValue(..).getRcPackage();
        if (if-eqz(TemplateConfiguration$PackageInfo.getRcPackage(..))) goto L_2c;
        Package.getIdentifier();
      L_2c:
      L_2d:
        purchaseSelectedPackageIdentifiers.add(0);
        if (if-eqz(allowsPurchases)) goto L_38;
        MockViewModel.simulateActionInProgress();
        return;
      L_38:
        MockViewModel.unsupportedMethod("Can't purchase mock view model");
        return;
    }

    public void refreshStateIfColorsChanged(fl0 p0, boolean p1) {
        p0.getClass();
        refreshStateIfColorsChangedCallCount = refreshStateIfColorsChangedCallCount;
        return;
    }

    public void refreshStateIfLocaleChanged() {
        refreshStateIfLocaleChangedCallCount = refreshStateIfLocaleChangedCallCount;
        return;
    }

    public void restorePurchases() {
        restorePurchasesCallCount = restorePurchasesCallCount;
        if (if-eqz(allowsPurchases)) goto L_e;
        MockViewModel.simulateActionInProgress();
        return;
      L_e:
        MockViewModel.unsupportedMethod("Can't restore purchases");
        return;
    }

    public void selectPackage(TemplateConfiguration$PackageInfo p0) {
        p0.getClass();
        selectPackageCallCount = selectPackageCallCount;
        selectPackageCallParams.add(p0);
        MockViewModel.loadedLegacyState();
        if (if-eqz(MockViewModel.loadedLegacyState(..))) goto L_1b;
        MockViewModel.loadedLegacyState(..).selectPackage(p0);
      L_1b:
      L_1c:
        if (if-nez(0)) goto L_21;
        MockViewModel.unsupportedMethod$default(this, 0, 1, 0);
      L_21:
        return;
    }

    public final void setHandleBackNavigationResult(boolean p0) {
        handleBackNavigationResult = p0;
        return;
    }

    public void trackComponentInteraction(PaywallComponentInteractionData p0) {
        p0.getClass();
        trackComponentInteractionCallCount = trackComponentInteractionCallCount;
        trackComponentInteractionParams.add(p0);
        return;
    }

    public void trackExitOffer(ExitOfferType p0, String p1) {
        p0.getClass();
        p1.getClass();
        trackExitOfferCallCount = trackExitOfferCallCount;
        new Pair(p0, p1);
        trackExitOfferParams.add(new Pair(..));
        return;
    }

    public void trackPaywallImpressionIfNeeded() {
        trackPaywallImpressionIfNeededCallCount = trackPaywallImpressionIfNeededCallCount;
        return;
    }

    public final void updateOptions(PaywallOptions p0) {
        p0.getClass();
        updateOptionsCallCount = updateOptionsCallCount;
        updateOptionsParams.add(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.testdata.TestData
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data.testdata;

public final class TestData {
    public static final int $stable = 0;
    public static final TestData INSTANCE = null;
    private static final String TEMPLATE_1_ID = "Template1";
    private static final String TEMPLATE_2_ID = "Template2";
    private static final String TEMPLATE_3_ID = "Template3";
    private static final String TEMPLATE_4_ID = "Template4";
    private static final String TEMPLATE_5_ID = "Template5";
    private static final String TEMPLATE_7_CUSTOM_PACKAGE_ID = "Template7CustomPackage";
    private static final String TEMPLATE_7_ID = "Template7";
    private static final Offering offeringWithNoPaywall;
    private static final Offering template1Offering;
    private static final Offering template1OfferingNoFooter;
    private static final Offering template2Offering;
    private static final Offering template3Offering;
    private static final Offering template4Offering;
    private static final Offering template5Offering;
    private static final Offering template7CustomPackageOffering;
    private static final Offering template7Offering;

    static <clinit>() {
        new TestData();
        INSTANCE = new TestData(..);
        TestData$Packages.INSTANCE.getMonthly();
        new TestData(..).copy(TestData$Packages.getMonthly(..), "Template1");
        a.c(TestData.copy(..));
        c.c();
        new Offering("Template1", "", c.c(..), a.c(..), 0, 0, 0, 96, 0);
        offeringWithNoPaywall = new Offering(..);
        TestData$Packages.INSTANCE.getMonthly();
        new TestData(..).copy(TestData$Packages.getMonthly(..), "Template1");
        a.c(TestData.copy(..));
        c.c();
        Template1TestDataKt.getTemplate1(new TestData(..));
        new Offering("Template1", "", c.c(..), a.c(..), Template1TestDataKt.getTemplate1(..), 0, 0, 96, 0);
        template1Offering = new Offering(..);
        TestData$Packages.INSTANCE.getMonthly();
        new TestData(..).copy(TestData$Packages.getMonthly(..), "Template1");
        a.c(TestData.copy(..));
        c.c();
        Template1TestDataKt.getTemplate1(new TestData(..));
        Template1TestDataKt.getTemplate1(new TestData(..));
        Template1TestDataKt.getTemplate1(..).getConfig();
        PaywallData$Configuration.copy$default(PaywallData.getConfig(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 7743, 0);
        PaywallData.copy$default(Template1TestDataKt.getTemplate1(..), 0, PaywallData$Configuration.copy$default(..), 0, 0, 0, 0, 0, 0, 253, 0);
        new Offering("Template1", "", c.c(..), a.c(..), PaywallData.copy$default(..), 0, 0, 96, 0);
        template1OfferingNoFooter = new Offering(..);
        TestData$Packages.INSTANCE.getWeekly();
        new TestData(..).copy(TestData$Packages.getWeekly(..), "Template2");
        TestData$Packages.INSTANCE.getMonthly();
        new TestData(..).copy(TestData$Packages.getMonthly(..), "Template2");
        TestData$Packages.INSTANCE.getAnnual();
        new TestData(..).copy(TestData$Packages.getAnnual(..), "Template2");
        TestData$Packages.INSTANCE.getLifetime();
        new TestData(..).copy(TestData$Packages.getLifetime(..), "Template2");
        b.j(v2);
        c.c();
        Template2TestDataKt.getTemplate2(new TestData(..));
        new Offering("Template2", "", c.c(..), b.j(..), Template2TestDataKt.getTemplate2(..), 0, 0, 96, 0);
        template2Offering = new Offering(..);
        TestData$Packages.INSTANCE.getMonthly();
        new TestData(..).copy(TestData$Packages.getMonthly(..), "Template3");
        a.c(TestData.copy(..));
        c.c();
        Template3TestDataKt.getTemplate3(new TestData(..));
        new Offering("Template3", "", c.c(..), a.c(..), Template3TestDataKt.getTemplate3(..), 0, 0, 96, 0);
        template3Offering = new Offering(..);
        TestData$Packages.INSTANCE.getMonthly();
        new TestData(..).copy(TestData$Packages.getMonthly(..), "Template4");
        TestData$Packages.INSTANCE.getSemester();
        new TestData(..).copy(TestData$Packages.getSemester(..), "Template4");
        TestData$Packages.INSTANCE.getAnnual();
        new TestData(..).copy(TestData$Packages.getAnnual(..), "Template4");
        TestData$Packages.INSTANCE.getWeekly();
        new TestData(..).copy(TestData$Packages.getWeekly(..), "Template4");
        b.j(v2);
        c.c();
        Template4TestDataKt.getTemplate4(new TestData(..));
        new Offering("Template4", "", c.c(..), b.j(..), Template4TestDataKt.getTemplate4(..), 0, 0, 96, 0);
        template4Offering = new Offering(..);
        TestData$Packages.INSTANCE.getMonthly();
        new TestData(..).copy(TestData$Packages.getMonthly(..), "Template5");
        TestData$Packages.INSTANCE.getAnnual();
        new TestData(..).copy(TestData$Packages.getAnnual(..), "Template5");
        b.j(v2);
        c.c();
        Template5TestDataKt.getTemplate5(new TestData(..));
        new Offering("Template5", "", c.c(..), b.j(..), Template5TestDataKt.getTemplate5(..), 0, 0, 96, 0);
        template5Offering = new Offering(..);
        TestData$Packages.INSTANCE.getMonthly();
        new TestData(..).copy(TestData$Packages.getMonthly(..), "Template7");
        TestData$Packages.INSTANCE.getAnnual();
        new TestData(..).copy(TestData$Packages.getAnnual(..), "Template7");
        TestData$Packages.INSTANCE.getBimonthly();
        new TestData(..).copy(TestData$Packages.getBimonthly(..), "Template7");
        TestData$Packages.INSTANCE.getQuarterly();
        new TestData(..).copy(TestData$Packages.getQuarterly(..), "Template7");
        TestData$Packages.INSTANCE.getSemester();
        new TestData(..).copy(TestData$Packages.getSemester(..), "Template7");
        TestData$Packages.INSTANCE.getLifetime();
        new TestData(..).copy(TestData$Packages.getLifetime(..), "Template7");
        b.j(v2);
        c.c();
        Template7TestDataKt.getTemplate7(new TestData(..));
        new Offering("Template7", "", c.c(..), b.j(..), Template7TestDataKt.getTemplate7(..), 0, 0, 96, 0);
        template7Offering = new Offering(..);
        TestData$Packages.INSTANCE.getMonthly();
        new TestData(..).copy(TestData$Packages.getMonthly(..), "Template7CustomPackage");
        TestData$Packages.INSTANCE.getAnnual();
        new TestData(..).copy(TestData$Packages.getAnnual(..), "Template7CustomPackage");
        TestData$Packages.INSTANCE.getBimonthly();
        new TestData(..).copy(TestData$Packages.getBimonthly(..), "Template7CustomPackage");
        TestData$Packages.INSTANCE.getQuarterly();
        new TestData(..).copy(TestData$Packages.getQuarterly(..), "Template7CustomPackage");
        TestData$Packages.INSTANCE.getSemester();
        new TestData(..).copy(TestData$Packages.getSemester(..), "Template7CustomPackage");
        TestData$Packages.INSTANCE.getLifetime();
        new TestData(..).copy(TestData$Packages.getLifetime(..), "Template7CustomPackage");
        b.j(v1);
        c.c();
        Template7CustomPackagesTestDataKt.getTemplate7CustomPackages(new TestData(..));
        new Offering("Template7CustomPackage", "", c.c(..), b.j(..), Template7CustomPackagesTestDataKt.getTemplate7CustomPackages(..), 0, 0, 96, 0);
        template7CustomPackageOffering = new Offering(..);
        $stable = 8;
        return;
    }

    private TestData() {
        new Object();
        return;
    }

    public final Package copy(Package p0, String p1) {
        p0.getClass();
        p1.getClass();
        new PresentedOfferingContext(p1);
        p0.getIdentifier();
        p0.getPackageType();
        p0.getProduct();
        Package.getProduct(..).copyWithPresentedOfferingContext(new PresentedOfferingContext(..));
        p0.getWebCheckoutURL();
        new Package(Package.getIdentifier(..), Package.getPackageType(..), StoreProduct.copyWithPresentedOfferingContext(..), new PresentedOfferingContext(..), Package.getWebCheckoutURL(..));
        return new Package(..);
    }

    public final Offering getOfferingWithNoPaywall() {
        return TestData.offeringWithNoPaywall;
    }

    public final Offering getTemplate1Offering() {
        return TestData.template1Offering;
    }

    public final Offering getTemplate1OfferingNoFooter() {
        return TestData.template1OfferingNoFooter;
    }

    public final Offering getTemplate2Offering() {
        return TestData.template2Offering;
    }

    public final Offering getTemplate3Offering() {
        return TestData.template3Offering;
    }

    public final Offering getTemplate4Offering() {
        return TestData.template4Offering;
    }

    public final Offering getTemplate5Offering() {
        return TestData.template5Offering;
    }

    public final Offering getTemplate7CustomPackageOffering() {
        return TestData.template7CustomPackageOffering;
    }

    public final Offering getTemplate7Offering() {
        return TestData.template7Offering;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.testdata.MockViewModel$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data.testdata;

final class MockViewModel$Companion {
    private MockViewModel$Companion() {
        new Object();
        return;
    }

    public MockViewModel$Companion(DefaultConstructorMarker p0) {
        new MockViewModel$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.testdata.MockViewModel$_state$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data.testdata;

final class MockViewModel$_state$1 extends Lambda {
    public static final MockViewModel$_state$1 INSTANCE;

    static <clinit>() {
        new MockViewModel$_state$1();
        INSTANCE = new MockViewModel$_state$1(..);
        return;
    }

    public MockViewModel$_state$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        MockViewModel$_state$1.invoke();
        return MockViewModel$_state$1.invoke(..);
    }

    public final Date invoke() {
        new Date(0x1949ac21c00L, v1);
        return new Date(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.testdata.MockViewModel$awaitSimulateActionInProgress$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data.testdata;

final class MockViewModel$awaitSimulateActionInProgress$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final MockViewModel this$0;

    public MockViewModel$awaitSimulateActionInProgress$1(MockViewModel p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        MockViewModel.access$awaitSimulateActionInProgress(this$0, this);
        return MockViewModel.access$awaitSimulateActionInProgress(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.testdata.MockViewModel$simulateActionInProgress$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data.testdata;

final class MockViewModel$simulateActionInProgress$1 extends SuspendLambda {
    int label;
    final MockViewModel this$0;

    public MockViewModel$simulateActionInProgress$1(MockViewModel p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new MockViewModel$simulateActionInProgress$1(this$0, p1);
        return new MockViewModel$simulateActionInProgress$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        MockViewModel$simulateActionInProgress$1.invoke(p0, p1);
        return MockViewModel$simulateActionInProgress$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        MockViewModel$simulateActionInProgress$1.create(p0, p1);
        MockViewModel$simulateActionInProgress$1.invokeSuspend(Unit.a);
        return MockViewModel$simulateActionInProgress$1.invokeSuspend(..);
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
        MockViewModel.access$awaitSimulateActionInProgress(this$0, 0);
        if (if-ne(MockViewModel.access$awaitSimulateActionInProgress(..), CoroutineSingletons.d)) goto L_22;
        return CoroutineSingletons.d;
      L_22:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.testdata.TestData$Components
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data.testdata;

public final class TestData$Components {
    public static final int $stable;
    public static final TestData$Components INSTANCE;
    private static final PackageComponent monthlyPackageComponent;

    static <clinit>() {
        new TestData$Components();
        INSTANCE = new TestData$Components(..);
        PackageType.MONTHLY.getIdentifier();
        PackageType.getIdentifier(..).getClass();
        new StackComponent(EmptyList.d, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        new PackageComponent(PackageType.getIdentifier(..), 0, new StackComponent(..), 0, 0, 0, 0, 120, 0);
        monthlyPackageComponent = new PackageComponent(..);
        return;
    }

    private TestData$Components() {
        new Object();
        return;
    }

    public final PackageComponent getMonthlyPackageComponent() {
        return TestData$Components.monthlyPackageComponent;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.testdata.TestData$Constants
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data.testdata;

public final class TestData$Constants {
    public static final int $stable;
    public static final TestData$Constants INSTANCE;
    private static final URL assetBaseURL;
    private static final fl0 currentColorScheme;
    private static final PaywallData$Configuration$Images images;
    private static final PaywallData$LocalizedConfiguration localization;
    private static final List zeroDecimalPlaceCountries;

    static <clinit>() {
        new TestData$Constants();
        INSTANCE = new TestData$Constants(..);
        new PaywallData$Configuration$Images("9a17e0a7_1689854430..jpeg", "9a17e0a7_1689854342..jpg", "9a17e0a7_1689854430..jpeg");
        images = new PaywallData$Configuration$Images(..);
        new URL("https://assets.pawwalls.com");
        assetBaseURL = new URL(..);
        b.j(URL.<init>(..));
        zeroDecimalPlaceCountries = b.j(..);
        new PaywallData$LocalizedConfiguration("Call to action for _better_ conversion.", "Lorem ipsum is simply dummy text of the ~printing and~ typesetting industry.", "Subscribe for {{ sub_price_per_month }}/mo", 0, 0, "{{ total_price_and_per_month }}", "{{ total_price_and_per_month }} after {{ sub_offer_duration }} trial", 0, "{{ sub_period }}", EmptyList.d, 0, 0, 3224, 0);
        localization = new PaywallData$LocalizedConfiguration(..);
        new fl0(wk0.f, "Subscribe for {{ sub_price_per_month }}/mo", wk0.f, 0, wk0.f, "{{ total_price_and_per_month }} after {{ sub_offer_duration }} trial", wk0.f, "{{ sub_period }}", wk0.h, 0, wk0.b, 3224, wk0.b, v16, wk0.b);
        currentColorScheme = new fl0(..);
        $stable = 8;
        return;
    }

    private TestData$Constants() {
        new Object();
        return;
    }

    public final URL getAssetBaseURL() {
        return TestData$Constants.assetBaseURL;
    }

    public final fl0 getCurrentColorScheme() {
        return TestData$Constants.currentColorScheme;
    }

    public final PaywallData$Configuration$Images getImages() {
        return TestData$Constants.images;
    }

    public final PaywallData$LocalizedConfiguration getLocalization() {
        return TestData$Constants.localization;
    }

    public final List getZeroDecimalPlaceCountries() {
        return TestData$Constants.zeroDecimalPlaceCountries;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.testdata.TestData$Packages
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data.testdata;

public final class TestData$Packages {
    public static final int $stable;
    public static final TestData$Packages INSTANCE;
    private static final Package annual;
    private static final Package annualEuros;
    private static final Package annualTaiwan;
    private static final Package bimonthly;
    private static final Package custom;
    private static final Package customLifetime;
    private static final Package lifetime;
    private static final Package monthly;
    private static final Package monthlyMexico;
    private static final Package quarterly;
    private static final Package quarterlyThailand;
    private static final Package semester;
    private static final Package unknown;
    private static final Package weekly;

    static <clinit>() {
        new TestData$Packages();
        INSTANCE = new TestData$Packages(..);
        PackageType.WEEKLY.getIdentifier();
        PackageType.getIdentifier(..).getClass();
        new Price("$1.49", 1490000L, v4, "USD");
        new Period(1, Period$Unit.WEEK, "P1W");
        new TestStoreProduct("com.revenuecat.weekly_product", "Weekly", "Weekly (App name)", "Weekly", new Price(..), new Period(..), 0, 0, 192, 0);
        new Package(PackageType.getIdentifier(..), PackageType.WEEKLY, new TestStoreProduct(..), "offering");
        weekly = new Package(..);
        PackageType.MONTHLY.getIdentifier();
        PackageType.getIdentifier(..).getClass();
        new Price("$7.99", 7990000L, new Package(..), "USD");
        new Period(1, Period$Unit.MONTH, "P1M");
        new TestStoreProduct("com.revenuecat.monthly_product", "Monthly", "Monthly (App name)", "Monthly", new Price(..), new Period(..), 0, 0, 192, 0);
        new PresentedOfferingContext("offering");
        new StringBuilder("https://test-web-billing.revenuecat.com?rc_package=");
        PackageType.MONTHLY.getIdentifier();
        new StringBuilder(..).append(PackageType.getIdentifier(..));
        new StringBuilder(..).toString();
        new URL(StringBuilder.toString(..));
        new Package(PackageType.getIdentifier(..), PackageType.MONTHLY, new TestStoreProduct(..), new PresentedOfferingContext(..), new URL(..));
        monthly = new Package(..);
        PackageType.ANNUAL.getIdentifier();
        PackageType.getIdentifier(..).getClass();
        new Price("$67.99", 67990000L, new PresentedOfferingContext(..), "USD");
        new Period(1, Period$Unit.YEAR, "P1Y");
        new Period(1, Period$Unit.MONTH, "P1M");
        new TestStoreProduct("com.revenuecat.annual_product", "Annual", "Annual (App name)", "Annual", new Price(..), new Period(..), new Period(..), 0, 128, 0);
        new PresentedOfferingContext("offering");
        new StringBuilder("https://test-web-billing.revenuecat.com?rc_package=");
        PackageType.ANNUAL.getIdentifier();
        new StringBuilder(..).append(PackageType.getIdentifier(..));
        new StringBuilder(..).toString();
        new URL(StringBuilder.toString(..));
        new Package(PackageType.getIdentifier(..), PackageType.ANNUAL, new TestStoreProduct(..), new PresentedOfferingContext(..), new URL(..));
        annual = new Package(..);
        PackageType.ANNUAL.getIdentifier();
        PackageType.getIdentifier(..).getClass();
        new Price("67,99 €", 67990000L, new PresentedOfferingContext(..), "EUR");
        new Period(1, Period$Unit.YEAR, "P1Y");
        new Period(1, Period$Unit.MONTH, "P1M");
        new TestStoreProduct("com.revenuecat.annual_product", "Annual", "Annual (App name)", "Annual", new Price(..), new Period(..), new Period(..), 0, 128, 0);
        new Package(PackageType.getIdentifier(..), PackageType.ANNUAL, new TestStoreProduct(..), "offering");
        annualEuros = new Package(..);
        PackageType.LIFETIME.getIdentifier();
        PackageType.getIdentifier(..).getClass();
        new Price("$1,000", 1000000000L, "EUR", "USD");
        new TestStoreProduct("com.revenuecat.lifetime_product", "Lifetime", "Lifetime (App name)", "Lifetime", new Price(..), 0, 0, 0, 192, 0);
        new Package(PackageType.getIdentifier(..), PackageType.LIFETIME, new TestStoreProduct(..), "offering");
        lifetime = new Package(..);
        PackageType.TWO_MONTH.getIdentifier();
        PackageType.getIdentifier(..).getClass();
        new Price("$15.99", 15990000L, "EUR", "USD");
        new Period(2, Period$Unit.MONTH, "P2M");
        new Price("$3.99", 3990000L, new Price(..), "USD");
        new TestStoreProduct("com.revenuecat.bimonthly_product", "2 month", "2 month (App name)", "2 month", new Price(..), new Period(..), 0, new Price(..), 64, 0);
        new Package(PackageType.getIdentifier(..), PackageType.TWO_MONTH, new TestStoreProduct(..), "offering");
        bimonthly = new Package(..);
        PackageType.THREE_MONTH.getIdentifier();
        PackageType.getIdentifier(..).getClass();
        new Price("$23.99", 23990000L, new Price(..), "USD");
        new Period(3, Period$Unit.MONTH, "P3M");
        new Period(2, Period$Unit.WEEK, "P2W");
        new Price("$3.99", 3990000L, "P3M", "USD");
        new TestStoreProduct("com.revenuecat.quarterly_product", "3 month", "3 month (App name)", "3 month", new Price(..), new Period(..), new Period(..), new Price(..));
        new Package(PackageType.getIdentifier(..), PackageType.THREE_MONTH, new TestStoreProduct(..), "offering");
        quarterly = new Package(..);
        PackageType.SIX_MONTH.getIdentifier();
        PackageType.getIdentifier(..).getClass();
        new Price("$39.99", 39990000L, "$3.99", "USD");
        new Period(6, Period$Unit.MONTH, "P6M");
        new TestStoreProduct("com.revenuecat.semester_product", "6 month", "6 month (App name)", "6 month", new Price(..), new Period(..), 0, 0, 192, 0);
        new Package(PackageType.getIdentifier(..), PackageType.SIX_MONTH, new TestStoreProduct(..), "offering");
        semester = new Package(..);
        new Price("$39.99", 39990000L, new Package(..), "USD");
        new Period(6, Period$Unit.MONTH, "P6M");
        new TestStoreProduct("com.revenuecat.semester_product", "6 month", "6 month (App name)", "6 month", new Price(..), new Period(..), 0, 0, 192, 0);
        new Package("Custom", PackageType.CUSTOM, new TestStoreProduct(..), "offering");
        custom = new Package(..);
        new Price("$1,000", 1000000000L, "Custom", "USD");
        new TestStoreProduct("com.revenuecat.custom_lifetime_product", "Custom Lifetime", "Custom Lifetime (App name)", "Custom Lifetime", new Price(..), 0, 0, 0, 192, 0);
        new Package("custom_lifetime", PackageType.CUSTOM, new TestStoreProduct(..), "offering");
        customLifetime = new Package(..);
        new Price("$39.99", 39990000L, "Custom", "USD");
        new Period(6, Period$Unit.MONTH, "P6M");
        new TestStoreProduct("com.revenuecat.semester_product", "6 month", "6 month (App name)", "6 month", new Price(..), new Period(..), 0, 0, 192, 0);
        new Package("Unknown", PackageType.UNKNOWN, new TestStoreProduct(..), "offering");
        unknown = new Package(..);
        PackageType.ANNUAL.getIdentifier();
        PackageType.getIdentifier(..).getClass();
        new Price("NT$67.00", 67000000L, "Unknown", "TWD");
        new Period(1, Period$Unit.YEAR, "P1Y");
        new Period(1, Period$Unit.MONTH, "P1M");
        new TestStoreProduct("com.revenuecat.annual_product", "Annual", "Annual (App name)", "Annual", new Price(..), new Period(..), new Period(..), 0, 128, 0);
        new Package(PackageType.getIdentifier(..), PackageType.ANNUAL, new TestStoreProduct(..), "offering");
        annualTaiwan = new Package(..);
        PackageType.MONTHLY.getIdentifier();
        PackageType.getIdentifier(..).getClass();
        new Price("$8.00", 8000000L, new Package(..), "MXN");
        new Period(1, Period$Unit.MONTH, "P1M");
        new TestStoreProduct("com.revenuecat.monthly_product", "Monthly", "Monthly (App name)", "Monthly", new Price(..), new Period(..), 0, 0, 192, 0);
        new Package(PackageType.getIdentifier(..), PackageType.MONTHLY, new TestStoreProduct(..), "offering");
        monthlyMexico = new Package(..);
        PackageType.THREE_MONTH.getIdentifier();
        PackageType.getIdentifier(..).getClass();
        new Price("THB24.00", 24000000L, PackageType.MONTHLY, "THB");
        new Period(3, Period$Unit.MONTH, "P3M");
        new Price("THB4.00", 4000000L, "P1Y", "THB");
        new TestStoreProduct("com.revenuecat.quarterly_product", "3 month", "3 month (App name)", "3 month", new Price(..), new Period(..), 0, new Price(..), 64, 0);
        new Package(PackageType.getIdentifier(..), PackageType.THREE_MONTH, new TestStoreProduct(..), "offering");
        quarterlyThailand = new Package(..);
        $stable = 8;
        return;
    }

    private TestData$Packages() {
        new Object();
        return;
    }

    public final Package getAnnual() {
        return TestData$Packages.annual;
    }

    public final Package getAnnualEuros() {
        return TestData$Packages.annualEuros;
    }

    public final Package getAnnualTaiwan() {
        return TestData$Packages.annualTaiwan;
    }

    public final Package getBimonthly() {
        return TestData$Packages.bimonthly;
    }

    public final Package getCustom() {
        return TestData$Packages.custom;
    }

    public final Package getCustomLifetime() {
        return TestData$Packages.customLifetime;
    }

    public final Package getLifetime() {
        return TestData$Packages.lifetime;
    }

    public final Package getMonthly() {
        return TestData$Packages.monthly;
    }

    public final Package getMonthlyMexico() {
        return TestData$Packages.monthlyMexico;
    }

    public final Package getQuarterly() {
        return TestData$Packages.quarterly;
    }

    public final Package getQuarterlyThailand() {
        return TestData$Packages.quarterlyThailand;
    }

    public final Package getSemester() {
        return TestData$Packages.semester;
    }

    public final Package getUnknown() {
        return TestData$Packages.unknown;
    }

    public final Package getWeekly() {
        return TestData$Packages.weekly;
    }

}

