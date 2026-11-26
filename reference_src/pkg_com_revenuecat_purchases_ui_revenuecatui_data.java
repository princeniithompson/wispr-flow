// Package bundle: com.revenuecat.purchases.ui.revenuecatui.data (70 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.MockPurchasesType
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class MockPurchasesType {
    public static final int $stable = 8;
    private final String appUserID;
    private final CustomerCenterListener customerCenterListener;
    private final String preferredUILocaleOverride;
    private final PurchasesAreCompletedBy purchasesAreCompletedBy;
    private final String storefrontCountryCode;

    public MockPurchasesType() {
        new MockPurchasesType(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public MockPurchasesType(String p0, String p1, PurchasesAreCompletedBy p2, String p3, CustomerCenterListener p4) {
        p0.getClass();
        p2.getClass();
        new Object();
        appUserID = p0;
        preferredUILocaleOverride = p1;
        purchasesAreCompletedBy = p2;
        storefrontCountryCode = p3;
        customerCenterListener = p4;
        return;
    }

    public MockPurchasesType(String p0, String p1, PurchasesAreCompletedBy p2, String p3, CustomerCenterListener p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p6)) goto L_17;
      L_17:
        if (if-eqz(p5)) goto L_22;
      L_22:
      L_28:
        new MockPurchasesType("", this, "", 0, PurchasesAreCompletedBy.REVENUECAT);
        return;
    }

    public Object awaitCreateSupportTicket(String p0, String p1, nv0 p2) {
        new CreateSupportTicketResult(1);
        return new CreateSupportTicketResult(..);
    }

    public Object awaitCustomerCenterConfigData(nv0 p0) {
        new Error("Mock implementation for previews only");
        throw new Error(..);
    }

    public Object awaitCustomerInfo(CacheFetchPolicy p0, nv0 p1) {
        new Error("Mock implementation for previews only");
        throw new Error(..);
    }

    public Object awaitGetProduct(String p0, String p1, nv0 p2) {
        new Error("Mock implementation for previews only");
        throw new Error(..);
    }

    public Object awaitGetUiConfig(nv0 p0) {
        new Error("Mock implementation for previews only");
        throw new Error(..);
    }

    public Object awaitGetVirtualCurrencies(nv0 p0) {
        new Error("Mock implementation for previews only");
        throw new Error(..);
    }

    public Object awaitGetWorkflow(String p0, nv0 p1) {
        new Error("Mock implementation for previews only");
        throw new Error(..);
    }

    public Object awaitOfferings(nv0 p0) {
        new Error("Mock implementation for previews only");
        throw new Error(..);
    }

    public Object awaitPurchase(PurchaseParams$Builder p0, nv0 p1) {
        new Error("Mock implementation for previews only");
        throw new Error(..);
    }

    public Object awaitRestore(nv0 p0) {
        new Error("Mock implementation for previews only");
        throw new Error(..);
    }

    public Object awaitSyncPurchases(nv0 p0) {
        new Error("Mock implementation for previews only");
        throw new Error(..);
    }

    public String getAppUserID() {
        return appUserID;
    }

    public CustomerCenterListener getCustomerCenterListener() {
        return customerCenterListener;
    }

    public String getPreferredUILocaleOverride() {
        return preferredUILocaleOverride;
    }

    public PurchasesAreCompletedBy getPurchasesAreCompletedBy() {
        return purchasesAreCompletedBy;
    }

    public String getStorefrontCountryCode() {
        return storefrontCountryCode;
    }

    public void invalidateVirtualCurrenciesCache() {
        return;
    }

    public Object resolveWorkflow(String p0, nv0 p1) {
        return WorkflowResolution$NoWorkflow.INSTANCE;
    }

    public void track(FeatureEvent p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public abstract class PaywallState {
}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallStateKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallStateKt {
    public static final PaywallState$Loaded$Components$AvailablePackages$Info access$authoredDefaultIfVisible(List p0, Map p1) {
        PaywallStateKt.authoredDefaultIfVisible(p0, p1);
        return PaywallStateKt.authoredDefaultIfVisible(..);
    }

    public static final PaywallState$Loaded$Components$AvailablePackages$Info access$defaultSelection(List p0, Map p1) {
        PaywallStateKt.defaultSelection(p0, p1);
        return PaywallStateKt.defaultSelection(..);
    }

    public static final PaywallState$Loaded$Components$AvailablePackages$Info access$firstVisible(List p0, Map p1) {
        PaywallStateKt.firstVisible(p0, p1);
        return PaywallStateKt.firstVisible(..);
    }

    public static final boolean access$resolvesVisible(PaywallState$Loaded$Components$AvailablePackages$Info p0, Map p1) {
        PaywallStateKt.resolvesVisible(p0, p1);
        return PaywallStateKt.resolvesVisible(..);
    }

    private static final PaywallState$Loaded$Components$AvailablePackages$Info authoredDefaultIfVisible(List p0, Map p1) {
        p0.iterator();
      L_4:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1e;
        Iterable.iterator(..).next();
        Iterator.next(..).isSelectedByDefault();
        if (if-eqz(PaywallState$Loaded$Components$AvailablePackages$Info.isSelectedByDefault(..))) goto L_4;
        PaywallStateKt.resolvesVisible(Iterator.next(..), p1);
        if (if-eqz(PaywallStateKt.resolvesVisible(..))) goto L_4;
      L_1e:
      L_1f:
        return 0;
    }

    private static final PaywallState$Loaded$Components$AvailablePackages$Info defaultSelection(List p0, Map p1) {
        PaywallStateKt.authoredDefaultIfVisible(p0, p1);
        if (if-nez(PaywallStateKt.authoredDefaultIfVisible(..))) goto L_b;
        PaywallStateKt.firstVisible(p0, p1);
        return PaywallStateKt.firstVisible(..);
      L_b:
        return PaywallStateKt.authoredDefaultIfVisible(..);
    }

    private static final PaywallState$Loaded$Components$AvailablePackages$Info firstVisible(List p0, Map p1) {
        p0.iterator();
      L_4:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_18;
        Iterable.iterator(..).next();
        PaywallStateKt.resolvesVisible(Iterator.next(..), p1);
        if (if-eqz(PaywallStateKt.resolvesVisible(..))) goto L_4;
      L_18:
      L_19:
        return 0;
    }

    public static final Map getAvailableStorefrontCountryLocalesByLanguage(String p0, Locale[] p1) {
        p1.getClass();
        if (if-eqz(p0)) goto L_6e;
        StringsKt.N(p0);
        if (if-eqz(StringsKt.N(..))) goto L_c;
      L_c:
        new ArrayList();
      L_13:
        if (if-ge(0, v1)) goto L_34;
        Locale.getCountry();
        d.n(Locale.getCountry(..), p0, 1);
        if (if-eqz(d.n(..))) goto L_31;
        Locale.getVariant();
        d.n(Locale.getVariant(..), "POSIX", 1);
        if (if-nez(d.n(..))) goto L_31;
        new ArrayList(..).add(v3);
      L_31:
      L_34:
        ok0.p(new ArrayList(..), 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_43;
      L_43:
        new LinkedHashMap(16);
        new ArrayList(..).iterator();
      L_4c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6d;
        Iterable.iterator(..).next();
        Iterator.next(..).getLanguage();
        Locale.getLanguage(..).getClass();
        Locale.getLanguage(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        new LinkedHashMap(..).put(String.toLowerCase(..), Iterator.next(..));
      L_6d:
        return new LinkedHashMap(..);
      L_6e:
        c.c();
        return c.c(..);
    }

    public static Map getAvailableStorefrontCountryLocalesByLanguage$default(String p0, Locale[] p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_b;
        Locale.getAvailableLocales();
        Locale.getAvailableLocales(..).getClass();
      L_b:
        PaywallStateKt.getAvailableStorefrontCountryLocalesByLanguage(p0, Locale.getAvailableLocales(..));
        return PaywallStateKt.getAvailableStorefrontCountryLocalesByLanguage(..);
    }

    public static final TemplateConfiguration$Colors getCurrentColors(PaywallState$Loaded$Legacy p0, yo0 p1, int p2) {
        p0.getClass();
        p0.getTemplateConfiguration();
        TemplateConfiguration.getCurrentColors(p1, 0);
        return TemplateConfiguration.getCurrentColors(..);
    }

    public static final ProcessedLocalizedConfiguration getSelectedLocalization(PaywallState$Loaded$Legacy p0) {
        p0.getClass();
        p0.getSelectedPackage();
        zt5.getValue();
        zt5.getValue(..).getLocalization();
        return TemplateConfiguration$PackageInfo.getLocalization(..);
    }

    public static final boolean isInFullScreenMode(PaywallState$Loaded$Legacy p0) {
        p0.getClass();
        p0.getTemplateConfiguration();
        TemplateConfiguration.getMode();
        PaywallModeKt.isFullScreen(TemplateConfiguration.getMode(..));
        return PaywallModeKt.isFullScreen(..);
    }

    public static final PaywallState$Loaded$Legacy loadedLegacy(PaywallState p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_9;
        return 0;
      L_9:
        if (if-eqz(v0)) goto L_20;
        if (if-eqz(v2)) goto L_17;
        return p0;
      L_17:
        if (if-eqz(p0)) goto L_1c;
        return 0;
      L_1c:
        ra0.d();
        return 0;
      L_20:
        if (if-eqz(p0)) goto L_25;
        return 0;
      L_25:
        ra0.d();
        return 0;
    }

    private static final boolean resolvesVisible(PaywallState$Loaded$Components$AvailablePackages$Info p0, Map p1) {
        p0.getVisibilityOverrides();
        p0.getOfferEligibility();
        if (if-nez(PaywallState$Loaded$Components$AvailablePackages$Info.getOfferEligibility(..))) goto L_e;
      L_e:
        new ConditionContext(0, p1, 0, 4, 0);
        PresentedPartialKt.buildPresentedPartial(PaywallState$Loaded$Components$AvailablePackages$Info.getVisibilityOverrides(..), ScreenCondition.COMPACT, OfferEligibility$Ineligible.INSTANCE, ComponentViewState.DEFAULT, new ConditionContext(..));
        if (if-eqz(PresentedPartialKt.buildPresentedPartial(..))) goto L_33;
        PresentedPackagePartial.getPartial();
        if (if-eqz(PresentedPackagePartial.getPartial(..))) goto L_33;
        PartialPackageComponent.getVisible();
        if (if-eqz(PartialPackageComponent.getVisible(..))) goto L_33;
        Boolean.booleanValue();
        return Boolean.booleanValue(..);
      L_33:
        Boolean.booleanValue(..).getVisible();
        return PaywallState$Loaded$Components$AvailablePackages$Info.getVisible(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallStateStore
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallStateStore {
    public static final int $stable;
    private final wp5 currentValues;
    private final ConcurrentHashMap declaredDefaults;
    private final ConcurrentHashMap declaredTypes;

    public PaywallStateStore(Map p0) {
        p0.getClass();
        new Object();
        new ConcurrentHashMap();
        declaredTypes = new ConcurrentHashMap(..);
        new ConcurrentHashMap();
        declaredDefaults = new ConcurrentHashMap(..);
        h.f();
        currentValues = h.f(..);
        new Object(..).registerDeclarations(p0);
        return;
    }

    public static void applyUpdates$default(PaywallStateStore p0, List p1, d p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        p0.applyUpdates(p1, 0);
        return;
    }

    public final void applyUpdates(List p0, d p1) {
        p0.getClass();
        p0.iterator();
      L_8:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6a;
        Iterable.iterator(..).next();
        if (if-eqz(v1)) goto L_1d;
      L_1d:
      L_1e:
        if (if-nez(0)) goto L_21;
      L_21:
        0.getValue();
        if (if-eqz(v2)) goto L_30;
        StateUpdate$Set.getValue(..).getValue();
      L_30:
        Intrinsics.c(StateUpdateValue$Literal.getValue(..), StateUpdateValue$PayloadReference.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_64;
        if (if-nez(p1)) goto L_3b;
      L_3b:
      L_3c:
        0.getKey();
        declaredTypes.get(StateUpdate$Set.getKey(..));
        if (if-nez(ConcurrentHashMap.get(..))) goto L_4b;
      L_4b:
        PaywallStateStoreKt.access$matchesDeclaredType(p1, ConcurrentHashMap.get(..));
        if (if-eqz(PaywallStateStoreKt.access$matchesDeclaredType(..))) goto L_8;
        0.getKey();
        currentValues.get(StateUpdate$Set.getKey(..));
        if (if-nez(wp5.get(..))) goto L_60;
      L_60:
        wp5.get(..).setValue(p1);
      L_64:
        new RuntimeException();
        throw new RuntimeException(..);
      L_6a:
        return;
      L_6c:
        throw new RuntimeException(..);
    }

    public final d currentValueOrDefault(String p0) {
        p0.getClass();
        currentValues.get(p0);
        if (if-eqz(wp5.get(..))) goto L_17;
        wp5.get(..).getValue();
        if (if-nez(zt5.getValue(..))) goto L_16;
      L_16:
        return zt5.getValue(..);
      L_17:
        declaredDefaults.get(p0);
        return ConcurrentHashMap.get(..);
    }

    public final void registerDeclarations(Map p0) {
        p0.getClass();
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_c:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4e;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        declaredDefaults.containsKey(Map$Entry.getKey(..));
        if (if-nez(ConcurrentHashMap.containsKey(..))) goto L_c;
        Map$Entry.getValue(..).getType();
        declaredTypes.put(Map$Entry.getKey(..), StateDeclaration.getType(..));
        Map$Entry.getValue(..).getDefaultValue();
        declaredDefaults.put(Map$Entry.getKey(..), StateDeclaration.getDefaultValue(..));
        Map$Entry.getValue(..).getDefaultValue();
        h.g(StateDeclaration.getDefaultValue(..));
        currentValues.put(Map$Entry.getKey(..), h.g(..));
      L_4e:
        return;
      L_50:
        throw Set.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallStateStoreKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallStateStoreKt {
    public static final boolean access$matchesDeclaredType(d p0, StateDeclaration$ValueType p1) {
        PaywallStateStoreKt.matchesDeclaredType(p0, p1);
        return PaywallStateStoreKt.matchesDeclaredType(..);
    }

    private static final boolean matchesDeclaredType(d p0, StateDeclaration$ValueType p1) {
        p1.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_66;
        if (if-eq(Enum.ordinal(..), 2)) goto L_61;
        if (if-eq(Enum.ordinal(..), 3)) goto L_30;
        if (if-eq(Enum.ordinal(..), 4)) goto L_1d;
        if (if-ne(Enum.ordinal(..), 5)) goto L_19;
      L_19:
        ra0.d();
        return 0;
      L_1d:
        5.b();
        if (if-nez(d.b(..))) goto L_73;
        5.a();
        c.f(d.a(..));
        if (if-eqz(c.f(..))) goto L_73;
      L_30:
        c.f(..).b();
        if (if-nez(d.b(..))) goto L_73;
        vv2.j(c.f(..));
        if (if-nez(vv2.j(..))) goto L_72;
        c.f(..).a();
        c.f(d.a(..));
        if (if-eqz(c.f(..))) goto L_52;
        c.f(..).doubleValue();
        Double.valueOf(Double.doubleValue(..), vv2.j(..));
      L_52:
      L_53:
        if (if-eqz(0)) goto L_60;
        0.doubleValue();
        if (if-nez(Double.doubleValue(..))) goto L_60;
        return 1;
      L_60:
        return 0;
      L_61:
        Double.doubleValue(..).b();
        return d.b(..);
      L_66:
        d.b(..).b();
        if (if-nez(d.b(..))) goto L_73;
        vv2.e(d.b(..));
        if (if-eqz(vv2.e(..))) goto L_73;
      L_72:
        return 1;
      L_73:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public abstract class PaywallViewModel {
    public static void access$trackComponentInteraction$jd(PaywallViewModel p0, PaywallComponentType p1, String p2, String p3, String p4) {
        p0.trackComponentInteraction(p1, p2, p3, p4);
        return;
    }

    public static void closePaywall$default(PaywallViewModel p0, PaywallResult p1, int p2, Object p3) {
        if (if-nez(p3)) goto L_b;
        if (if-eqz(p2)) goto L_7;
      L_7:
        p0.closePaywall(0);
        return;
      L_b:
        ts3.m("Super calls with default arguments not supported in this target, function: closePaywall");
        return;
    }

    public static Object handlePackagePurchase$default(PaywallViewModel p0, Activity p1, Package p2, ResolvedOffer p3, nv0 p4, int p5, Object p6) {
        if (if-nez(p6)) goto L_c;
        if (if-eqz(p5)) goto L_7;
      L_7:
        p0.handlePackagePurchase(p1, p2, 0, p4);
        return PaywallViewModel.handlePackagePurchase(..);
      L_c:
        ts3.m("Super calls with default arguments not supported in this target, function: handlePackagePurchase");
        return 0;
    }

    public static void trackComponentInteraction$default(PaywallViewModel p0, PaywallComponentType p1, String p2, String p3, String p4, int p5, Object p6) {
        if (if-nez(p6)) goto L_b;
        if (if-eqz(p5)) goto L_7;
      L_7:
        p0.trackComponentInteraction(p1, p2, p3, 0);
        return;
      L_b:
        ts3.m("Super calls with default arguments not supported in this target, function: trackComponentInteraction");
        return;
    }

    public abstract void clearActionError() {
        // native or abstract
    }

    public abstract void closePaywall(PaywallResult p0) {
        // native or abstract
    }

    public abstract zt5 getActionError() {
        // native or abstract
    }

    public abstract zt5 getActionInProgress() {
        // native or abstract
    }

    public abstract zt5 getPurchaseCompleted() {
        // native or abstract
    }

    public abstract ResourceProvider getResourceProvider() {
        // native or abstract
    }

    public abstract StateFlow getState() {
        // native or abstract
    }

    public abstract String getWebCheckoutUrl(PaywallAction$External$LaunchWebCheckout p0) {
        // native or abstract
    }

    public abstract zt5 getWorkflowState() {
        // native or abstract
    }

    public abstract boolean handleBackNavigation() {
        // native or abstract
    }

    public abstract Object handlePackagePurchase(Activity p0, Package p1, ResolvedOffer p2, nv0 p3) {
        // native or abstract
    }

    public abstract Object handleRestorePurchases(nv0 p0) {
        // native or abstract
    }

    public abstract void handleWorkflowAction(String p0, WorkflowTriggerType p1) {
        // native or abstract
    }

    public abstract void invalidateCustomerInfoCache() {
        // native or abstract
    }

    public abstract void notifyUrlOpened(String p0) {
        // native or abstract
    }

    public abstract void notifyWebCheckoutOpened() {
        // native or abstract
    }

    public abstract void onPaywallDismissed() {
        // native or abstract
    }

    public abstract void onPaywallPresented() {
        // native or abstract
    }

    public abstract void onTransitionComplete(int p0) {
        // native or abstract
    }

    public abstract void preloadExitOffering() {
        // native or abstract
    }

    public abstract void purchaseSelectedPackage(Activity p0) {
        // native or abstract
    }

    public abstract void refreshStateIfColorsChanged(fl0 p0, boolean p1) {
        // native or abstract
    }

    public abstract void refreshStateIfLocaleChanged() {
        // native or abstract
    }

    public abstract void restorePurchases() {
        // native or abstract
    }

    public abstract void selectPackage(TemplateConfiguration$PackageInfo p0) {
        // native or abstract
    }

    public abstract void trackComponentInteraction(PaywallComponentInteractionData p0) {
        // native or abstract
    }

    public void trackComponentInteraction(PaywallComponentType p0, String p1, String p2, String p3) {
        p0.getClass();
        p2.getClass();
        new PaywallComponentInteractionData(p0, p1, p2, p3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        PaywallViewModel.trackComponentInteraction(new PaywallComponentInteractionData(..));
        return;
    }

    public abstract void trackExitOffer(ExitOfferType p0, String p1) {
        // native or abstract
    }

    public abstract void trackPaywallImpressionIfNeeded() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelFactory
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallViewModelFactory extends kp6 {
    public static final int $stable = 8;
    private final fl0 colorScheme;
    private final boolean isDarkMode;
    private final PaywallOptions options;
    private final boolean preview;
    private final ResourceProvider resourceProvider;
    private final Function1 shouldDisplayBlock;

    public PaywallViewModelFactory(ResourceProvider p0, PaywallOptions p1, fl0 p2, boolean p3, Function1 p4, boolean p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        resourceProvider = p0;
        options = p1;
        colorScheme = p2;
        isDarkMode = p3;
        shouldDisplayBlock = p4;
        preview = p5;
        return;
    }

    public PaywallViewModelFactory(ResourceProvider p0, PaywallOptions p1, fl0 p2, boolean p3, Function1 p4, boolean p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p6)) goto L_5;
      L_5:
        new PaywallViewModelFactory(p0, p1, p2, p3, p4, 0);
        return;
    }

    public dp6 create(Class p0) {
        p0.getClass();
        new PaywallViewModelImpl(resourceProvider, 0, options, colorScheme, isDarkMode, shouldDisplayBlock, preview, 0, 0, 386, 0);
        return new PaywallViewModelImpl(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallViewModelImpl extends dp6 {
    public static final int $stable;
    private final uy3 _actionError;
    private final uy3 _actionInProgress;
    private final MutableStateFlow _colorScheme;
    private final MutableStateFlow _lastLocaleList;
    private final uy3 _purchaseCompleted;
    private final MutableStateFlow _state;
    private final uy3 _workflowState;
    private final CoroutineDispatcher backgroundDispatcher;
    private PublishedWorkflow currentWorkflow;
    private Offerings currentWorkflowOfferings;
    private PresentedOfferingContext currentWorkflowPresentedOfferingContext;
    private PaywallStateStore currentWorkflowStateStore;
    private boolean currentWorkflowStepTracksPaywallEvents;
    private UiConfig currentWorkflowUiConfig;
    private PaywallViewModelImpl$ExitOfferData exitOfferData;
    private boolean isDarkMode;
    private PaywallOptions options;
    private PaywallEvent$Data paywallPresentationData;
    private Job preWarmJob;
    private final ProductChangeCalculator productChangeCalculator;
    private final PurchasesType purchases;
    private final ResourceProvider resourceProvider;
    private final Function1 shouldDisplayBlock;
    private boolean shouldReloadStateOnNextPresentation;
    private PaywallStateStore standaloneStateStore;
    private int transitionIdCounter;
    private Job updateStateJob;
    private final VariableDataProvider variableDataProvider;
    private boolean workflowCompletedInSession;
    private WorkflowNavigator workflowNavigator;
    private final Map workflowStepStateCache;
    private String workflowTraceId;

    public PaywallViewModelImpl(ResourceProvider p0, PurchasesType p1, PaywallOptions p2, fl0 p3, boolean p4, Function1 p5, boolean p6, ProductChangeCalculator p7, CoroutineDispatcher p8) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p7.getClass();
        p8.getClass();
        new dp6();
        resourceProvider = p0;
        purchases = p1;
        options = p2;
        isDarkMode = p4;
        shouldDisplayBlock = p5;
        productChangeCalculator = p7;
        backgroundDispatcher = p8;
        new dp6(..).getResourceProvider();
        new VariableDataProvider(PaywallViewModelImpl.getResourceProvider(..), p6);
        variableDataProvider = new VariableDataProvider(..);
        StateFlowKt.a(PaywallState$Loading.INSTANCE);
        _state = StateFlowKt.a(..);
        h.g(Boolean.FALSE);
        _actionInProgress = h.g(..);
        h.g(0);
        _actionError = h.g(..);
        h.g(Boolean.FALSE);
        _purchaseCompleted = h.g(..);
        h.g(0);
        _workflowState = h.g(..);
        db0.f();
        workflowTraceId = db0.f(..);
        new dp6(..).getCurrentLocaleList();
        StateFlowKt.a(PaywallViewModelImpl.getCurrentLocaleList(..));
        _lastLocaleList = StateFlowKt.a(..);
        StateFlowKt.a(p3);
        _colorScheme = StateFlowKt.a(..);
        PaywallOptionsKt.emptyUiConfig();
        currentWorkflowUiConfig = PaywallOptionsKt.emptyUiConfig(..);
        currentWorkflowStepTracksPaywallEvents = 1;
        new LinkedHashMap();
        workflowStepStateCache = new LinkedHashMap(..);
        new PaywallViewModelImpl$ExitOfferData$Loading(0, 1, 0);
        exitOfferData = new PaywallViewModelImpl$ExitOfferData$Loading(..);
        new dp6(..).updateState();
        new dp6(..).validateState();
        return;
    }

    public PaywallViewModelImpl(ResourceProvider p0, PurchasesType p1, PaywallOptions p2, fl0 p3, boolean p4, Function1 p5, boolean p6, ProductChangeCalculator p7, CoroutineDispatcher p8, int p9, DefaultConstructorMarker p10) {
        if (if-eqz(v1)) goto L_f;
        new PurchasesImpl(0, 1, 0);
      L_f:
      L_11:
        if (if-eqz(new PurchasesImpl(..))) goto L_18;
      L_18:
      L_1a:
        if (if-eqz(0)) goto L_25;
        new ProductChangeCalculator(p1);
      L_25:
      L_27:
        if (if-eqz(p9)) goto L_39;
      L_2e:
      L_39:
      L_3c:
        new PaywallViewModelImpl(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static final PaywallState access$computeStateForStep(PaywallViewModelImpl p0, WorkflowStep p1, PublishedWorkflow p2, UiConfig p3, Offerings p4, PresentedOfferingContext p5, PaywallStateStore p6) {
        p0.computeStateForStep(p1, p2, p3, p4, p5, p6);
        return PaywallViewModelImpl.computeStateForStep(..);
    }

    public static final void access$finishAction(PaywallViewModelImpl p0) {
        p0.finishAction();
        return;
    }

    public static final CoroutineDispatcher access$getBackgroundDispatcher$p(PaywallViewModelImpl p0) {
        return backgroundDispatcher;
    }

    public static final PaywallStateStore access$getCurrentWorkflowStateStore$p(PaywallViewModelImpl p0) {
        return currentWorkflowStateStore;
    }

    public static final PaywallListener access$getListener(PaywallViewModelImpl p0) {
        p0.getListener();
        return PaywallViewModelImpl.getListener(..);
    }

    public static final PaywallOptions access$getOptions$p(PaywallViewModelImpl p0) {
        return options;
    }

    public static final PurchasesType access$getPurchases$p(PaywallViewModelImpl p0) {
        return purchases;
    }

    public static final Map access$getWorkflowStepStateCache$p(PaywallViewModelImpl p0) {
        return workflowStepStateCache;
    }

    public static final MutableStateFlow access$get_lastLocaleList$p(PaywallViewModelImpl p0) {
        return _lastLocaleList;
    }

    public static final MutableStateFlow access$get_state$p(PaywallViewModelImpl p0) {
        return _state;
    }

    public static final uy3 access$get_workflowState$p(PaywallViewModelImpl p0) {
        return _workflowState;
    }

    public static final Object access$performPackagePurchase(PaywallViewModelImpl p0, Activity p1, Package p2, ResolvedOffer p3, nv0 p4) {
        p0.performPackagePurchase(p1, p2, p3, p4);
        return PaywallViewModelImpl.performPackagePurchase(..);
    }

    public static final Object access$performPurchase(PaywallViewModelImpl p0, Activity p1, Package p2, ProductChangeConfig p3, SubscriptionOption p4, nv0 p5) {
        p0.performPurchase(p1, p2, p3, p4, p5);
        return PaywallViewModelImpl.performPurchase(..);
    }

    public static final Object access$performPurchaseIfNecessary(PaywallViewModelImpl p0, Activity p1, PaywallState$Loaded$Components$SelectedPackageInfo p2, ProductChangeConfig p3, nv0 p4) {
        p0.performPurchaseIfNecessary(p1, p2, p3, p4);
        return PaywallViewModelImpl.performPurchaseIfNecessary(..);
    }

    public static final Object access$performRestore(PaywallViewModelImpl p0, nv0 p1) {
        p0.performRestore(p1);
        return PaywallViewModelImpl.performRestore(..);
    }

    public static final Object access$presentWorkflow(PaywallViewModelImpl p0, String p1, Offering p2, Offerings p3, nv0 p4) {
        p0.presentWorkflow(p1, p2, p3, p4);
        return PaywallViewModelImpl.presentWorkflow(..);
    }

    public static final Object access$presentWorkflowOrResolveFallback(PaywallViewModelImpl p0, Offering p1, Offerings p2, nv0 p3) {
        p0.presentWorkflowOrResolveFallback(p1, p2, p3);
        return PaywallViewModelImpl.presentWorkflowOrResolveFallback(..);
    }

    public static final Object access$reloadOfferingAfterConfigDisabled(PaywallViewModelImpl p0, Offering p1, nv0 p2) {
        p0.reloadOfferingAfterConfigDisabled(p1, p2);
        return PaywallViewModelImpl.reloadOfferingAfterConfigDisabled(..);
    }

    public static final Object access$resolveOfferingSelection(PaywallViewModelImpl p0, OfferingSelection p1, nv0 p2) {
        p0.resolveOfferingSelection(p1, p2);
        return PaywallViewModelImpl.resolveOfferingSelection(..);
    }

    public static final Object access$runExclusiveAction(PaywallViewModelImpl p0, Function1 p1, nv0 p2) {
        p0.runExclusiveAction(p1, p2);
        return PaywallViewModelImpl.runExclusiveAction(..);
    }

    public static final void access$startWorkflowPresentation(PaywallViewModelImpl p0, PublishedWorkflow p1, UiConfig p2, Offerings p3, PresentedOfferingContext p4) {
        p0.startWorkflowPresentation(p1, p2, p3, p4);
        return;
    }

    public static final LocaleList access$toFrameworkLocaleList(PaywallViewModelImpl p0, yh3 p1) {
        p0.toFrameworkLocaleList(p1);
        return PaywallViewModelImpl.toFrameworkLocaleList(..);
    }

    public static final void access$updateExitOfferData(PaywallViewModelImpl p0, PaywallViewModelImpl$ExitOfferData p1) {
        p0.updateExitOfferData(p1);
        return;
    }

    public static final Object access$updateStateFromOffering(PaywallViewModelImpl p0, OfferingSelection p1, nv0 p2) {
        p0.updateStateFromOffering(p1, p2);
        return PaywallViewModelImpl.updateStateFromOffering(..);
    }

    private final void buildStateFromStep(WorkflowStep p0, PublishedWorkflow p1, UiConfig p2, Offerings p3, PresentedOfferingContext p4, String p5, NavigationDirection p6, boolean p7) {
        p0.getId();
        workflowStepStateCache.get(WorkflowStep.getId(..));
        if (if-eqz(Map.get(..))) goto L_14;
      L_14:
        PaywallViewModelImpl.computeStateForStep(p0, p1, Map.get(..), p3, p4, currentWorkflowStateStore);
      L_20:
        if (if-nez(Map.get(..))) goto L_2f;
        if (if-eqz(p3)) goto L_2f;
        p0.getId();
        workflowStepStateCache.put(WorkflowStep.getId(..), PaywallViewModelImpl.computeStateForStep(..));
      L_2f:
        if (if-eqz(workflowStepStateCache)) goto L_52;
        p1.getSingleStepFallbackId();
        if (if-eqz(PublishedWorkflow.getSingleStepFallbackId(..))) goto L_49;
        workflowStepStateCache.get(PublishedWorkflow.getSingleStepFallbackId(..));
        if (if-eqz(Map.get(..))) goto L_49;
        Map.get(..).getSelectedPackageInfo();
      L_49:
      L_4a:
        if (if-eqz(0)) goto L_52;
        PaywallState$Loaded$Components.setDefaultPackage$revenuecatui_defaultsRelease(0);
      L_52:
        if (if-nez(p7)) goto L_55;
        return;
      L_55:
        if (if-eqz(workflowStepStateCache)) goto L_60;
        PaywallViewModelImpl.tracksPaywallEvents(p0, p1);
        if (if-eqz(PaywallViewModelImpl.tracksPaywallEvents(..))) goto L_60;
      L_60:
      L_61:
        currentWorkflowStepTracksPaywallEvents = 0;
        if (if-eqz(p5)) goto L_72;
        if (if-eqz(p6)) goto L_72;
        transitionIdCounter = transitionIdCounter;
        new WorkflowPendingTransition(p5, p6, transitionIdCounter);
      L_72:
      L_73:
        if (if-nez(workflowStepStateCache)) goto L_7e;
        PaywallViewModelImpl.getCurrentWorkflowStep();
        if (if-eqz(PaywallViewModelImpl.getCurrentWorkflowStep(..))) goto L_7e;
        PaywallViewModelImpl.trackWorkflowStepCompleted(PaywallViewModelImpl.getCurrentWorkflowStep(..), 0);
      L_7e:
        if (if-eqz(workflowStepStateCache)) goto L_91;
        p0.getId();
        c.p(workflowStepStateCache);
        new WorkflowPaywallUiState(WorkflowStep.getId(..), c.p(..), 0);
      L_91:
        _workflowState.setValue(new WorkflowPaywallUiState(..));
        _state.setValue(PaywallViewModelImpl.computeStateForStep(..));
        return;
    }

    public static void buildStateFromStep$default(PaywallViewModelImpl p0, WorkflowStep p1, PublishedWorkflow p2, UiConfig p3, Offerings p4, PresentedOfferingContext p5, String p6, NavigationDirection p7, boolean p8, int p9, Object p10) {
        if (if-eqz(p10)) goto L_6;
      L_6:
        if (if-eqz(p10)) goto L_b;
      L_b:
        if (if-eqz(p9)) goto L_10;
      L_10:
        p0.buildStateFromStep(p1, p2, p3, p4, p5, 0, 0, 1);
        return;
    }

    private final void buildWorkflowStates(PublishedWorkflow p0, UiConfig p1, Offerings p2, PresentedOfferingContext p3, WorkflowStep p4, boolean p5) {
        if (if-eqz(preWarmJob)) goto L_8;
        preWarmJob.e(0);
      L_8:
        workflowStepStateCache.clear();
        _workflowState.setValue(0);
        if (if-eqz(p5)) goto L_25;
        db0.f();
        workflowTraceId = db0.f(..);
        c.c();
        new PaywallStateStore(c.c(..));
        currentWorkflowStateStore = new PaywallStateStore(..);
      L_25:
        p0.getSingleStepFallbackId();
        if (if-eqz(PublishedWorkflow.getSingleStepFallbackId(..))) goto L_36;
        p0.getSteps();
        PublishedWorkflow.getSteps(..).get(PublishedWorkflow.getSingleStepFallbackId(..));
      L_36:
      L_37:
        if (if-eqz(0)) goto L_56;
        0.getId();
        p4.getId();
        Intrinsics.c(WorkflowStep.getId(..), WorkflowStep.getId(..));
        if (if-nez(Intrinsics.c(..))) goto L_56;
        PaywallViewModelImpl.buildStateFromStep$default(this, 0, p0, p1, p2, p3, 0, 0, 0, 96, 0);
      L_56:
        PaywallViewModelImpl.buildStateFromStep$default(this, p4, p0, p1, p2, p3, 0, 0, 0, 224, 0);
        if (if-eqz(p5)) goto L_78;
        _workflowState.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_78;
        PaywallViewModelImpl.trackWorkflowStepStarted(p4, 0, PaywallViewModelImpl$WorkflowStepEntryReason.START);
      L_78:
        PaywallViewModelImpl.preWarmWorkflowStepCache(p0, p1, p2, p3);
        return;
    }

    private final PaywallState calculateState(Offering p0, fl0 p1, String p2, PaywallMode p3, PaywallStateStore p4) {
        p0.getAvailablePackages();
        Offering.getAvailablePackages(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_12;
        new PaywallState$Error("No packages available");
        return new PaywallState$Error(..);
      L_12:
        new PaywallState$Error(..).getResourceProvider();
        OfferingToStateMapperKt.validatedPaywall("No packages available", p1, PaywallViewModelImpl.getResourceProvider(..));
        if (if-eqz(v1)) goto L_2e;
        PaywallModeKt.isFullScreen(p3);
        if (if-nez(PaywallModeKt.isFullScreen(..))) goto L_2e;
        new PaywallState$Error(..).getResourceProvider();
        OfferingToStateMapperKt.fallbackPaywall("No packages available", p1, PaywallViewModelImpl.getResourceProvider(..), PaywallValidationError$InvalidModeForComponentsPaywall.INSTANCE);
      L_2e:
        PaywallValidationResult.getErrors();
        if (if-eqz(PaywallValidationResult.getErrors(..))) goto L_55;
        Iterable.iterator();
      L_38:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4e;
        Iterable.iterator(..).next();
        Iterator.next(..).associatedErrorString("No packages available");
        Logger.INSTANCE.e(PaywallValidationError.associatedErrorString(..));
      L_4e:
        Logger.INSTANCE.e("Displaying default template due to validation errors.");
      L_55:
        if (if-eqz(Logger.INSTANCE)) goto L_77;
        PaywallValidationResult$Legacy.getDisplayablePaywall();
        PaywallValidationResult$Legacy.getTemplate();
        options.getShouldDisplayDismissButton$revenuecatui_defaultsRelease();
        PaywallValidationResult$Legacy.getWarning();
        OfferingToStateMapperKt.toLegacyPaywallState("No packages available", variableDataProvider, p3, PaywallValidationResult$Legacy.getDisplayablePaywall(..), PaywallValidationResult$Legacy.getTemplate(..), PaywallOptions.getShouldDisplayDismissButton$revenuecatui_defaultsRelease(..), p2, PaywallValidationResult$Legacy.getWarning(..));
        return OfferingToStateMapperKt.toLegacyPaywallState(..);
      L_77:
        if (if-eqz("No packages available")) goto L_98;
        options.getCustomVariables();
        PaywallViewModelImpl.extractDefaultCustomVariables("No packages available");
        OfferingToStateMapperKt.toComponentsPaywallState("No packages available", OfferingToStateMapperKt.fallbackPaywall(..), p2, PaywallViewModelImpl$calculateState$2.INSTANCE, purchases, PaywallOptions.getCustomVariables(..), PaywallViewModelImpl.extractDefaultCustomVariables(..), p4, _actionInProgress);
        return OfferingToStateMapperKt.toComponentsPaywallState(..);
      L_98:
        ra0.d();
        return 0;
    }

    public static PaywallState calculateState$default(PaywallViewModelImpl p0, Offering p1, fl0 p2, String p3, PaywallMode p4, PaywallStateStore p5, int p6, Object p7) {
        if (if-eqz(p6)) goto L_5;
      L_5:
        p0.calculateState(p1, p2, p3, p4, 0);
        return PaywallViewModelImpl.calculateState(..);
    }

    private final void cancelStateUpdate() {
        if (if-eqz(updateStateJob)) goto L_8;
        updateStateJob.e(0);
      L_8:
        return;
    }

    private final void clearWorkflowState() {
        if (if-eqz(preWarmJob)) goto L_8;
        preWarmJob.e(0);
      L_8:
        preWarmJob = 0;
        workflowNavigator = 0;
        currentWorkflow = 0;
        currentWorkflowOfferings = 0;
        currentWorkflowPresentedOfferingContext = 0;
        currentWorkflowStepTracksPaywallEvents = 1;
        workflowStepStateCache.clear();
        currentWorkflowStateStore = 0;
        _workflowState.setValue(0);
        workflowCompletedInSession = 0;
        return;
    }

    private final PaywallViewModelImpl$PaywallPresentationFingerprint computePresentationFingerprint() {
        _state.getValue();
        if (if-eqz(v1)) goto L_21;
        PaywallViewModelImpl.getMode();
        _lastLocaleList.getValue();
        PaywallViewModelImpl.presentationFingerprintLegacy(MutableStateFlow.getValue(..), PaywallViewModelImpl.getMode(..), MutableStateFlow.getValue(..), isDarkMode);
        return PaywallViewModelImpl.presentationFingerprintLegacy(..);
      L_21:
        if (if-eqz(PaywallViewModelImpl.getMode(..))) goto L_32;
        PaywallViewModelImpl.getMode();
        PaywallViewModelImpl.presentationFingerprintComponents(MutableStateFlow.getValue(..), PaywallViewModelImpl.getMode(..), isDarkMode);
        return PaywallViewModelImpl.presentationFingerprintComponents(..);
      L_32:
        if (if-eqz(PaywallViewModelImpl.presentationFingerprintComponents(..))) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(1)) goto L_3e;
        return 0;
      L_3e:
        ra0.d();
        return 0;
    }

    private final PaywallState computeStateForStep(WorkflowStep p0, PublishedWorkflow p1, UiConfig p2, Offerings p3, PresentedOfferingContext p4, PaywallStateStore p5) {
        p0.getScreenId();
        if (if-nez(WorkflowStep.getScreenId(..))) goto L_33;
        new StringBuilder("Step '");
        p0.getId();
        new StringBuilder(..).append(WorkflowStep.getId(..));
        new StringBuilder(..).append("' has no screen_id in workflow '");
        p1.getId();
        new StringBuilder(..).append(PublishedWorkflow.getId(..));
        new StringBuilder(..).append(39);
        new StringBuilder(..).toString();
        new PaywallState$Error(StringBuilder.toString(..));
        return new PaywallState$Error(..);
      L_33:
        p1.getScreens();
        PublishedWorkflow.getScreens(..).get(PublishedWorkflow.getId(..));
        if (if-nez(Map.get(..))) goto L_5b;
        g.l("Screen '", PublishedWorkflow.getId(..), "' not found in workflow '");
        p1.getId();
        g.l(..).append(PublishedWorkflow.getId(..));
        g.l(..).append(39);
        g.l(..).toString();
        new PaywallState$Error(StringBuilder.toString(..));
        return new PaywallState$Error(..);
      L_5b:
        Map.get(..).getOfferingIdentifier();
        if (if-nez(WorkflowScreen.getOfferingIdentifier(..))) goto L_7b;
        g.l("Screen '", PublishedWorkflow.getId(..), "' has no offering_id in workflow '");
        p1.getId();
        g.l(..).append(PublishedWorkflow.getId(..));
        g.l(..).append(39);
        g.l(..).toString();
        new PaywallState$Error(StringBuilder.toString(..));
        return new PaywallState$Error(..);
      L_7b:
        p3.get(WorkflowScreen.getOfferingIdentifier(..));
        if (if-nez(Offerings.get(..))) goto L_a2;
        new StringBuilder("Offering '");
        new StringBuilder(..).append(WorkflowScreen.getOfferingIdentifier(..));
        new StringBuilder(..).append("' not found for screen '");
        new StringBuilder(..).append(PublishedWorkflow.getId(..));
        new StringBuilder(..).append(39);
        new StringBuilder(..).toString();
        new PaywallState$Error(StringBuilder.toString(..));
        return new PaywallState$Error(..);
      L_a2:
        WorkflowScreenMapper.INSTANCE.toPaywallComponents("' not found for screen '", PublishedWorkflow.getId(..), p2);
        Offerings.get(..).getIdentifier();
        Offerings.get(..).getServerDescription();
        Offerings.get(..).getMetadata();
        Offerings.get(..).getAvailablePackages();
        Offerings.get(..).getWebCheckoutURL();
        new Offering(Offering.getIdentifier(..), Offering.getServerDescription(..), Offering.getMetadata(..), Offering.getAvailablePackages(..), 0, WorkflowScreenMapper.toPaywallComponents(..), Offering.getWebCheckoutURL(..), 16, 0);
        if (if-eqz(StringBuilder.toString(..))) goto L_cf;
        new Offering(..).copy(StringBuilder.toString(..));
        if (if-nez(Offering.copy(..))) goto L_d0;
      L_cf:
      L_d0:
        _colorScheme.getValue();
        purchases.getStorefrontCountryCode();
        options.getMode$revenuecatui_defaultsRelease();
        new PaywallState$Error(..).calculateState(new Offering(..), MutableStateFlow.getValue(..), PurchasesType.getStorefrontCountryCode(..), PaywallOptions.getMode$revenuecatui_defaultsRelease(..), p5);
        return PaywallViewModelImpl.calculateState(..);
    }

    private final PaywallEvent$Data createEventData() {
        if (if-eqz(currentWorkflow)) goto L_a;
        currentWorkflow.getId();
      L_a:
      L_b:
        _workflowState.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_1a;
        zt5.getValue(..).getCurrentStepId();
      L_1a:
      L_1b:
        PaywallViewModelImpl.getPaywallEventTraceId();
        PaywallViewModelImpl.getState();
        PaywallViewModelImpl.getState(..).getValue();
        if (if-eqz(v5)) goto L_34;
        PaywallViewModelImpl.createEventData(StateFlow.getValue(..), 0, 0, PaywallViewModelImpl.getPaywallEventTraceId(..));
        return PaywallViewModelImpl.createEventData(..);
      L_34:
        if (if-eqz(v5)) goto L_3f;
        PaywallViewModelImpl.createEventData(StateFlow.getValue(..), 0, 0, PaywallViewModelImpl.getPaywallEventTraceId(..));
        return PaywallViewModelImpl.createEventData(..);
      L_3f:
        if (if-eqz(PaywallViewModelImpl.createEventData(..))) goto L_45;
      L_45:
      L_47:
        if (if-eqz(1)) goto L_5d;
        new StringBuilder("Unexpected state trying to create event data: ");
        new StringBuilder(..).append(StateFlow.getValue(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.e(StringBuilder.toString(..));
        return 0;
      L_5d:
        ra0.d();
        return 0;
    }

    private final PaywallEvent$Data createEventData(PaywallState$Loaded$Components p0, String p1, String p2, String p3) {
        p0.getOffering();
        p0.getOffering();
        Offering.getPaywallComponents();
        if (if-eqz(Offering.getPaywallComponents(..))) goto L_5e;
        Offering.getPaywallComponents(..).getDataOrNull();
        if (if-nez(Offering$PaywallComponents.getDataOrNull(..))) goto L_17;
      L_17:
        PaywallComponentsData.getId();
        PaywallViewModelImpl.getPresentedOfferingContextOrDefault(PaywallState$Loaded$Components.getOffering(..));
        PaywallComponentsData.getRevision();
        UUID.randomUUID();
        UUID.randomUUID(..).getClass();
        PaywallViewModelImpl.getMode();
        PaywallViewModelImpl.getMode(..).name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        p0.getLocale();
        a.toLanguageTag();
        new PaywallEvent$Data(PaywallComponentsData.getId(..), PaywallViewModelImpl.getPresentedOfferingContextOrDefault(..), PaywallComponentsData.getRevision(..), UUID.randomUUID(..), String.toLowerCase(..), Locale.toLanguageTag(..), isDarkMode, 0, 0, 0, 0, 0, 0, p1, p2);
        return new PaywallEvent$Data(..);
      L_5e:
        Logger.INSTANCE.e("Null paywall revision trying to create event data");
        return 0;
    }

    private final PaywallEvent$Data createEventData(PaywallState$Loaded$Legacy p0, String p1, String p2, String p3) {
        p0.getOffering();
        p0.getOffering();
        Offering.getPaywall();
        if (if-eqz(Offering.getPaywall(..))) goto L_17;
        Offering.getPaywall(..).getRevision();
      L_15:
      L_17:
        p0.getOffering();
        Offering.getPaywallComponents();
        if (if-eqz(Offering.getPaywallComponents(..))) goto L_a4;
        Offering.getPaywallComponents(..).getDataOrNull();
        if (if-eqz(Offering$PaywallComponents.getDataOrNull(..))) goto L_a4;
        PaywallComponentsData.getRevision();
      L_2c:
        p0.getOffering();
        Offering.getPaywall();
        if (if-eqz(Offering.getPaywall(..))) goto L_3f;
        Offering.getPaywall(..).getId();
        if (if-nez(PaywallData.getId(..))) goto L_3d;
      L_3d:
      L_3f:
        p0.getOffering();
        Offering.getPaywallComponents();
        if (if-eqz(Offering.getPaywallComponents(..))) goto L_53;
        Offering.getPaywallComponents(..).getDataOrNull();
        if (if-eqz(Offering$PaywallComponents.getDataOrNull(..))) goto L_53;
        PaywallComponentsData.getId();
      L_53:
      L_54:
        _lastLocaleList.getValue();
        MutableStateFlow.getValue(..).b(0);
        if (if-nez(yh3.b(..))) goto L_67;
        Locale.getDefault();
      L_67:
        PaywallViewModelImpl.getPresentedOfferingContextOrDefault(PaywallState$Loaded$Legacy.getOffering(..));
        UUID.randomUUID();
        UUID.randomUUID(..).getClass();
        PaywallViewModelImpl.getMode();
        PaywallViewModelImpl.getMode(..).name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        Locale.getDefault(..).toString();
        Locale.toString(..).getClass();
        new PaywallEvent$Data(PaywallComponentsData.getId(..), PaywallViewModelImpl.getPresentedOfferingContextOrDefault(..), PaywallData.getRevision(..), UUID.randomUUID(..), String.toLowerCase(..), Locale.toString(..), isDarkMode, 0, 0, 0, 0, 0, 0, p1, p2);
        return new PaywallEvent$Data(..);
      L_a4:
        Logger.INSTANCE.e("Null paywall revision trying to create event data");
        return Locale.ROOT;
    }

    private final void endPresentationSession() {
        PaywallViewModelImpl.cancelStateUpdate();
        paywallPresentationData = 0;
        standaloneStateStore = 0;
        PaywallViewModelImpl.clearWorkflowState();
        shouldReloadStateOnNextPresentation = 1;
        return;
    }

    private final Map extractDefaultCustomVariables(Offering p0) {
        p0.getPaywallComponents();
        if (if-eqz(Offering.getPaywallComponents(..))) goto L_4e;
        Offering.getPaywallComponents(..).getUiConfig();
        if (if-eqz(Offering$PaywallComponents.getUiConfig(..))) goto L_4e;
        UiConfig.getCustomVariables();
        if (if-eqz(UiConfig.getCustomVariables(..))) goto L_4e;
        UiConfig.getCustomVariables(..).size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        UiConfig.getCustomVariables(..).entrySet();
        Map.entrySet(..).iterator();
      L_29:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4d;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).getDefaultValue();
        CustomVariableValue.Companion.from(UiConfig$CustomVariableDefinition.getDefaultValue(..));
        new LinkedHashMap(..).put(Map$Entry.getKey(..), CustomVariableValue$Companion.from(..));
      L_4d:
        return new LinkedHashMap(..);
      L_4e:
        c.c();
        return c.c(..);
    }

    private final void finishAction() {
        _actionInProgress.setValue(Boolean.FALSE);
        return;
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
        Logger.INSTANCE.e(StringBuilder.toString(..), v0);
        yh3.c();
        return yh3.c(..);
    }

    private final WorkflowStep getCurrentWorkflowStep() {
        _workflowState.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_22;
        zt5.getValue(..).getCurrentStepId();
        if (if-nez(WorkflowPaywallUiState.getCurrentStepId(..))) goto L_11;
      L_11:
        if (if-eqz(currentWorkflow)) goto L_22;
        currentWorkflow.getSteps();
        if (if-eqz(PublishedWorkflow.getSteps(..))) goto L_22;
        PublishedWorkflow.getSteps(..).get(WorkflowPaywallUiState.getCurrentStepId(..));
        return Map.get(..);
      L_22:
        return 0;
    }

    private final PaywallListener getListener() {
        options.getListener();
        return PaywallOptions.getListener(..);
    }

    private final PaywallMode getMode() {
        options.getMode$revenuecatui_defaultsRelease();
        return PaywallOptions.getMode$revenuecatui_defaultsRelease(..);
    }

    private final String getPaywallEventTraceId() {
        if (if-eqz(currentWorkflow)) goto L_7;
        return workflowTraceId;
      L_7:
        return 0;
    }

    private final PresentedOfferingContext getPresentedOfferingContextOrDefault(Offering p0) {
        p0.getPresentedOfferingContext();
        if (if-nez(Offering.getPresentedOfferingContext(..))) goto L_f;
        p0.getIdentifier();
        new PresentedOfferingContext(Offering.getIdentifier(..));
      L_f:
        return new PresentedOfferingContext(..);
    }

    private final PaywallPurchaseLogic getPurchaseLogic() {
        options.getPurchaseLogic();
        return PaywallOptions.getPurchaseLogic(..);
    }

    private final boolean getShouldTriggerExitOfferForCurrentStep() {
        if (if-eqz(v1)) goto L_27;
        exitOfferData.getTriggeringWorkflowStepId();
        if (if-eqz(PaywallViewModelImpl$ExitOfferData$Configured.getTriggeringWorkflowStepId(..))) goto L_26;
        _workflowState.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_1f;
        zt5.getValue(..).getCurrentStepId();
      L_1f:
      L_20:
        Intrinsics.c(0, PaywallViewModelImpl$ExitOfferData$Configured.getTriggeringWorkflowStepId(..));
        if (if-eqz(Intrinsics.c(..))) goto L_30;
      L_26:
        return 1;
      L_27:
        if (if-eqz(Intrinsics.c(..))) goto L_2c;
      L_2c:
      L_2e:
        if (if-eqz(1)) goto L_31;
      L_30:
        return 0;
      L_31:
        ra0.d();
        return 0;
    }

    private final boolean isTerminalStep(PublishedWorkflow p0, String p1) {
        p0.getSteps();
        PublishedWorkflow.getSteps(..).get(p1);
        if (if-nez(Map.get(..))) goto L_e;
        return 0;
      L_e:
        Map.get(..).getTriggerActions();
        WorkflowStep.getTriggerActions(..).values();
        if (if-eqz(p1)) goto L_27;
        Map.values(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_27;
        return 1;
      L_27:
        Map.values(..).iterator();
      L_2b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3c;
        Iterable.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_2b;
        return 0;
      L_3c:
        return 1;
    }

    private final Object performPackagePurchase(Activity p0, Package p1, ResolvedOffer p2, nv0 p3) {
        _state.getValue();
        if (if-eqz(v1)) goto L_2f;
        MutableStateFlow.getValue(..).getSelectedPackage();
        zt5.getValue();
        zt5.getValue(..).getRcPackage();
        PaywallViewModelImpl.performPurchase$default(this, p0, TemplateConfiguration$PackageInfo.getRcPackage(..), 0, 0, p3, 4, 0);
        if (if-ne(PaywallViewModelImpl.performPurchase$default(..), CoroutineSingletons.d)) goto L_2c;
        return PaywallViewModelImpl.performPurchase$default(..);
      L_2c:
        return Unit.a;
      L_2f:
        if (if-eqz(CoroutineSingletons.d)) goto L_70;
        if (if-eqz(zt5.getValue(..))) goto L_45;
        zt5.getValue(..).getIdentifier();
        PackageExtensionsKt.calculateOfferEligibility(p2, zt5.getValue(..));
        new PaywallState$Loaded$Components$SelectedPackageInfo(zt5.getValue(..), p2, Package.getIdentifier(..), PackageExtensionsKt.calculateOfferEligibility(..));
      L_45:
        PaywallState$Loaded$Components.getSelectedPackageInfo();
      L_4c:
        PaywallState$Loaded$Components.getOffering();
        Offering.getPaywallComponents();
        if (if-eqz(Offering.getPaywallComponents(..))) goto L_63;
        Offering.getPaywallComponents(..).getDataOrNull();
        if (if-eqz(Offering$PaywallComponents.getDataOrNull(..))) goto L_63;
        PaywallComponentsData.getProductChangeConfig();
      L_63:
      L_64:
        Unit.a.performPurchaseIfNecessary(CoroutineSingletons.d, PaywallState$Loaded$Components.getSelectedPackageInfo(..), 0, p3);
        if (if-ne(PaywallViewModelImpl.performPurchaseIfNecessary(..), CoroutineSingletons.d)) goto L_6d;
        return PaywallViewModelImpl.performPurchaseIfNecessary(..);
      L_6d:
        return Unit.a;
      L_70:
        if (if-eqz(Unit.a)) goto L_76;
      L_76:
      L_78:
        if (if-eqz(1)) goto L_8d;
        new StringBuilder("Unexpected state trying to purchase package: ");
        new StringBuilder(..).append(this);
        new StringBuilder(..).toString();
        Logger.INSTANCE.e(StringBuilder.toString(..));
      L_8d:
        return Unit.a;
    }

    private final Object performPurchase(Activity p0, Package p1, ProductChangeConfig p2, SubscriptionOption p3, nv0 p4) {
        if (if-eqz(v5)) goto L_1d;
        if (if-eqz(v8)) goto L_1d;
        label = label;
      L_1d:
        new PaywallViewModelImpl$performPurchase$1(this, p4);
      L_22:
        if (if-eqz(label)) goto L_a9;
        if (if-eq(label, 1)) goto L_8c;
        if (if-eq(label, 2)) goto L_72;
        if (if-eq(label, 3)) goto L_63;
        if (if-eq(label, 4)) goto L_54;
        if (if-ne(label, 5)) goto L_4e;
        b.b(result);
      L_4e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_54:
        b.b(result);
      L_63:
        b.b(result);
      L_72:
        b.b(result);
      L_8c:
        b.b(result);
      L_a9:
        b.b(result);
        L$0 = L$4;
        L$1 = p0;
        L$2 = L$2;
        L$3 = p2;
        L$4 = p3;
        label = 1;
        ms2.b(new PaywallViewModelImpl$performPurchase$1(..));
        new CancellableContinuationImpl(1, ms2.b(..));
        new CancellableContinuationImpl(..).s();
        PaywallViewModelImpl.access$getListener(L$4);
        if (if-eqz(PaywallViewModelImpl.access$getListener(..))) goto L_db;
        new PaywallViewModelImpl$performPurchase$shouldResume$1$1(new CancellableContinuationImpl(..));
        PaywallListener.onPurchasePackageInitiated(L$2, new PaywallViewModelImpl$performPurchase$shouldResume$1$1(..));
      L_db:
      L_dc:
        if (if-nez(0)) goto L_e3;
        CancellableContinuationExtensionsKt.safeResume(new CancellableContinuationImpl(..), Boolean.TRUE);
      L_e3:
        new CancellableContinuationImpl(..).r();
        if (if-ne(CancellableContinuationImpl.r(..), CoroutineSingletons.d)) goto L_eb;
      L_eb:
      L_f0:
        CancellableContinuationImpl.r(..).booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_102;
        Logger.INSTANCE.d("Purchase cancelled listener.onPurchasePackageInitiated returned false");
        return Unit.a;
      L_102:
        L$4.trackPaywallPurchaseInitiated("Purchase cancelled listener.onPurchasePackageInitiated returned false");
        if (if-eqz(p2)) goto L_126;
        L$0 = L$4;
        L$1 = p0;
        L$2 = "Purchase cancelled listener.onPurchasePackageInitiated returned false";
        L$3 = Unit.a;
        L$4 = 0;
        label = 2;
        productChangeCalculator.calculateProductChangeInfo("Purchase cancelled listener.onPurchasePackageInitiated returned false", p2, new PaywallViewModelImpl$performPurchase$1(..));
        if (if-ne(ProductChangeCalculator.calculateProductChangeInfo(..), CoroutineSingletons.d)) goto L_11d;
      L_11d:
      L_11e:
      L_126:
      L_127:
        purchases.getPurchasesAreCompletedBy();
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_1f9;
        if (if-eq(Enum.ordinal(..), 2)) goto L_152;
        new StringBuilder("Unsupported purchase completion type: ");
        purchases.getPurchasesAreCompletedBy();
        new StringBuilder(..).append(PurchasesType.getPurchasesAreCompletedBy(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.e(StringBuilder.toString(..));
      L_152:
        L$4.getListener();
        if (if-eqz(PaywallViewModelImpl.getListener(..))) goto L_15b;
        PaywallViewModelImpl.getListener(..).onPurchaseStarted("Purchase cancelled listener.onPurchasePackageInitiated returned false");
      L_15b:
        L$4.getPurchaseLogic();
        if (if-eqz(PaywallViewModelImpl.getPurchaseLogic(..))) goto L_168;
        Logger.INSTANCE.e("myAppPurchaseLogic expected to be null when purchases.purchasesAreCompletedBy is .REVENUECAT. \nmyAppPurchaseLogic.performPurchase will not be executed.");
      L_168:
        if (if-eqz(Logger.INSTANCE)) goto L_178;
        new PurchaseParams$Builder(p0, Logger.INSTANCE);
        Package.getPresentedOfferingContext();
        new PurchaseParams$Builder(..).presentedOfferingContext(Package.getPresentedOfferingContext(..));
      L_178:
        new PurchaseParams$Builder(p0, "Purchase cancelled listener.onPurchasePackageInitiated returned false");
      L_17d:
        if (if-eqz(StringBuilder.toString(..))) goto L_1af;
        new StringBuilder(PurchasesType.getPurchasesAreCompletedBy(..));
        StringBuilder.toString(..).getOldProductId();
        new StringBuilder(..).append(ProductChangeInfo.getOldProductId(..));
        new StringBuilder(..).append(" with mode ");
        StringBuilder.toString(..).getReplacementMode();
        new StringBuilder(..).append(ProductChangeInfo.getReplacementMode(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        StringBuilder.toString(..).getOldProductId();
        new PurchaseParams$Builder(..).oldProductId(ProductChangeInfo.getOldProductId(..));
        StringBuilder.toString(..).getReplacementMode();
        PurchaseParams$Builder.replacementMode(ProductChangeInfo.getReplacementMode(..));
      L_1af:
        L$0 = L$4;
        L$1 = "Purchase cancelled listener.onPurchasePackageInitiated returned false";
        L$2 = 0;
        L$3 = 0;
        L$4 = 0;
        label = 5;
        purchases.awaitPurchase(new PurchaseParams$Builder(..), new PaywallViewModelImpl$performPurchase$1(..));
        if (if-ne(PurchasesType.awaitPurchase(..), CoroutineSingletons.d)) goto L_1c6;
      L_1c6:
      L_1c7:
        _purchaseCompleted.setValue(Boolean.TRUE);
        workflowCompletedInSession = 1;
        L$4.getListener();
        if (if-eqz(PaywallViewModelImpl.getListener(..))) goto L_1e3;
        PurchasesType.awaitPurchase(..).getCustomerInfo();
        PurchasesType.awaitPurchase(..).getStoreTransaction();
        PaywallViewModelImpl.getListener(..).onPurchaseCompleted(PurchaseResult.getCustomerInfo(..), PurchaseResult.getStoreTransaction(..));
      L_1e3:
        Logger.INSTANCE.d("Dismissing paywall after purchase");
        L$4.trackCurrentWorkflowStepCompleted();
        L$4.endPresentationSession();
        options.getDismissRequest();
        PaywallOptions.getDismissRequest(..).invoke();
      L_1f9:
        L$4.getPurchaseLogic();
        if (if-eqz(PaywallViewModelImpl.getPurchaseLogic(..))) goto L_276;
        if (if-eqz(PurchaseResult.getStoreTransaction(..))) goto L_20f;
        ProductChangeInfo.getOldProductId();
        ProductChangeInfo.getReplacementMode();
        new ProductChange(ProductChangeInfo.getOldProductId(..), ProductChangeInfo.getReplacementMode(..));
      L_20f:
      L_210:
        new PaywallPurchaseLogicParams("Purchase cancelled listener.onPurchasePackageInitiated returned false", 0, PaywallOptions.getDismissRequest(..));
        L$0 = L$4;
        L$1 = "Purchase cancelled listener.onPurchasePackageInitiated returned false";
        L$2 = 0;
        L$3 = 0;
        L$4 = 0;
        label = 3;
        PaywallPurchaseLogic.performPurchase(p0, new PaywallPurchaseLogicParams(..), new PaywallViewModelImpl$performPurchase$1(..));
        if (if-ne(PaywallPurchaseLogic.performPurchase(..), CoroutineSingletons.d)) goto L_229;
      L_229:
      L_22a:
        if (if-eqz(3)) goto L_259;
        L$0 = L$4;
        L$1 = "Purchase cancelled listener.onPurchasePackageInitiated returned false";
        label = 4;
        purchases.awaitSyncPurchases(new PaywallViewModelImpl$performPurchase$1(..));
        if (if-ne(PurchasesType.awaitSyncPurchases(..), CoroutineSingletons.d)) goto L_240;
      L_23f:
        return CoroutineSingletons.d;
      L_240:
        _purchaseCompleted.setValue(Boolean.TRUE);
        workflowCompletedInSession = 1;
        Logger.INSTANCE.d("Dismissing paywall after purchase");
        new PaywallResult$Purchased(PurchasesType.awaitSyncPurchases(..));
        L$4.closePaywall(new PaywallResult$Purchased(..));
      L_259:
        if (if-eqz(new PaywallResult$Purchased(..))) goto L_261;
        L$4.trackPaywallCancel();
      L_261:
        if (if-eqz(new PaywallResult$Purchased(..))) goto L_2b0;
        PurchasesType.awaitSyncPurchases(..).getErrorDetails();
        if (if-eqz(PurchaseLogicResult$Error.getErrorDetails(..))) goto L_2b0;
        L$4.trackPaywallPurchaseError("Purchase cancelled listener.onPurchasePackageInitiated returned false", PurchaseLogicResult$Error.getErrorDetails(..));
        _actionError.setValue(PurchaseLogicResult$Error.getErrorDetails(..));
      L_276:
        new IllegalStateException("myAppPurchaseLogic must not be null when purchases.purchasesAreCompletedBy is PurchasesAreCompletedBy.MY_APP");
        throw new IllegalStateException(..);
      L_27e:
        PurchasesException.getCode();
        if (if-ne(PurchasesException.getCode(..), PurchasesErrorCode.PurchaseCancelledError)) goto L_293;
        L$4.trackPaywallCancel();
        L$4.getListener();
        if (if-eqz(PaywallViewModelImpl.getListener(..))) goto L_2b0;
        PaywallViewModelImpl.getListener(..).onPurchaseCancelled();
      L_293:
        PaywallViewModelImpl.getListener(..).getError();
        L$4.trackPaywallPurchaseError("Purchase cancelled listener.onPurchasePackageInitiated returned false", PurchasesException.getError(..));
        L$4.getListener();
        if (if-eqz(PaywallViewModelImpl.getListener(..))) goto L_2a7;
        PaywallViewModelImpl.getListener(..).getError();
        PaywallViewModelImpl.getListener(..).onPurchaseError(PurchasesException.getError(..));
      L_2a7:
        PaywallViewModelImpl.getListener(..).getError();
        _actionError.setValue(PurchasesException.getError(..));
      L_2b0:
        return Unit.a;
    }

    public static Object performPurchase$default(PaywallViewModelImpl p0, Activity p1, Package p2, ProductChangeConfig p3, SubscriptionOption p4, nv0 p5, int p6, Object p7) {
        if (if-eqz(p6)) goto L_5;
      L_5:
        p0.performPurchase(p1, p2, 0, p4, p5);
        return PaywallViewModelImpl.performPurchase(..);
    }

    private final Object performPurchaseIfNecessary(Activity p0, PaywallState$Loaded$Components$SelectedPackageInfo p1, ProductChangeConfig p2, nv0 p3) {
        if (if-nez(p1)) goto L_c;
        Logger.INSTANCE.w("Ignoring purchase request as no package is selected");
        return Unit.a;
      L_c:
        p1.getRcPackage();
        p1.getResolvedOffer();
        if (if-eqz(PaywallState$Loaded$Components$SelectedPackageInfo.getResolvedOffer(..))) goto L_20;
        ResolvedOffer.getSubscriptionOption();
      L_1a:
      L_20:
      L_22:
        Unit.a.performPurchase("Ignoring purchase request as no package is selected", PaywallState$Loaded$Components$SelectedPackageInfo.getRcPackage(..), p2, ResolvedOffer.getSubscriptionOption(..), p3);
        if (if-ne(PaywallViewModelImpl.performPurchase(..), CoroutineSingletons.d)) goto L_2b;
        return PaywallViewModelImpl.performPurchase(..);
      L_2b:
        return Unit.a;
    }

    private final Object performRestore(nv0 p0) {
        if (if-eqz(v4)) goto L_1b;
        if (if-eqz(v7)) goto L_1b;
        label = label;
      L_1b:
        new PaywallViewModelImpl$performRestore$1(this, p0);
      L_20:
        if (if-eqz(label)) goto L_7c;
        if (if-eq(label, 1)) goto L_6f;
        if (if-eq(label, 2)) goto L_61;
        if (if-eq(label, 3)) goto L_57;
        if (if-eq(label, 4)) goto L_4d;
        if (if-ne(label, 5)) goto L_47;
        b.b(result);
      L_47:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_4d:
        b.b(result);
      L_57:
        b.b(result);
      L_61:
        b.b(result);
      L_6f:
        b.b(result);
      L_76:
      L_7c:
        b.b(L$0);
        L$0 = result;
        label = 1;
        ms2.b(new PaywallViewModelImpl$performRestore$1(..));
        new CancellableContinuationImpl(1, ms2.b(..));
        new CancellableContinuationImpl(..).s();
        Logger.INSTANCE.d("Restore Purchases Initiated… waiting for listener.onRestoreInitiated to proceed.");
        PaywallViewModelImpl.access$getListener(result);
        if (if-eqz(PaywallViewModelImpl.access$getListener(..))) goto L_a7;
        new PaywallViewModelImpl$performRestore$shouldResume$1$1(new CancellableContinuationImpl(..));
        PaywallListener.onRestoreInitiated(new PaywallViewModelImpl$performRestore$shouldResume$1$1(..));
      L_a7:
      L_a8:
        if (if-nez(0)) goto L_af;
        CancellableContinuationExtensionsKt.safeResume(new CancellableContinuationImpl(..), Boolean.TRUE);
      L_af:
        new CancellableContinuationImpl(..).r();
        if (if-ne(CancellableContinuationImpl.r(..), CoroutineSingletons.d)) goto L_76;
      L_b7:
        result.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_c2;
      L_c2:
      L_c4:
        new StringBuilder("Restore Purchases gate complete. The SDK **");
        new StringBuilder(..).append("will not");
        new StringBuilder(..).append("** attempt to restore purchases.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        if (if-nez(Boolean.booleanValue(..))) goto L_e1;
        return Unit.a;
      L_e1:
        CancellableContinuationImpl.r(..).getPurchaseLogic();
        if (if-eqz(PaywallViewModelImpl.getPurchaseLogic(..))) goto L_f2;
        new PaywallViewModelImpl$performRestore$customRestoreHandler$1$1(PaywallViewModelImpl.getPurchaseLogic(..));
      L_f2:
      L_f3:
        purchases.getPurchasesAreCompletedBy();
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_185;
        if (if-eq(Enum.ordinal(..), 2)) goto L_11c;
        new StringBuilder(CancellableContinuationImpl.r(..));
        purchases.getPurchasesAreCompletedBy();
        new StringBuilder(..).append(PurchasesType.getPurchasesAreCompletedBy(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.e(StringBuilder.toString(..));
      L_11c:
        CancellableContinuationImpl.r(..).getListener();
        if (if-eqz(PaywallViewModelImpl.getListener(..))) goto L_125;
        PaywallViewModelImpl.getListener(..).onRestoreStarted();
      L_125:
        if (if-eqz(StringBuilder.toString(..))) goto L_12c;
        Logger.INSTANCE.w("myAppPurchaseLogic expected be null when purchases.purchasesAreCompletedBy is .REVENUECAT.\nmyAppPurchaseLogic.performRestore will not be executed.");
      L_12c:
        L$0 = CancellableContinuationImpl.r(..);
        label = 5;
        purchases.awaitRestore(new PaywallViewModelImpl$performRestore$1(..));
        if (if-ne(PurchasesType.awaitRestore(..), CoroutineSingletons.d)) goto L_13a;
      L_13a:
      L_13c:
        new StringBuilder(PurchasesType.getPurchasesAreCompletedBy(..));
        new StringBuilder(..).append(PurchasesType.awaitRestore(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.i(StringBuilder.toString(..));
        workflowCompletedInSession = 1;
        CancellableContinuationImpl.r(..).getListener();
        if (if-eqz(PaywallViewModelImpl.getListener(..))) goto L_15a;
        PaywallViewModelImpl.getListener(..).onRestoreCompleted(PurchasesType.awaitRestore(..));
      L_15a:
        if (if-eqz(shouldDisplayBlock)) goto L_22b;
        shouldDisplayBlock.invoke(PurchasesType.awaitRestore(..));
        Function1.invoke(..).booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_22b;
        _purchaseCompleted.setValue(Boolean.TRUE);
        Logger.INSTANCE.d("Dismissing paywall after restore since display condition has not been met");
        CancellableContinuationImpl.r(..).trackCurrentWorkflowStepCompleted();
        CancellableContinuationImpl.r(..).endPresentationSession();
        options.getDismissRequest();
        PaywallOptions.getDismissRequest(..).invoke();
      L_185:
        if (if-eqz(PaywallOptions.getDismissRequest(..))) goto L_1fa;
        L$0 = _purchaseCompleted;
        L$1 = PaywallOptions.getDismissRequest(..);
        label = 2;
        PurchasesType.awaitCustomerInfo$default(purchases, 0, new StringBuilder(..), 1, 0);
        if (if-ne(PurchasesType.awaitCustomerInfo$default(..), CoroutineSingletons.d)) goto L_196;
      L_196:
      L_198:
        L$0 = _purchaseCompleted;
        L$1 = 0;
        label = 3;
        PaywallOptions.getDismissRequest(..).invoke(PurchasesType.awaitCustomerInfo$default(..), new StringBuilder(..));
        if (if-ne(Function2.invoke(..), CoroutineSingletons.d)) goto L_1a7;
      L_1a7:
        if (if-eqz(PaywallOptions.getDismissRequest(..))) goto L_1e4;
        L$0 = _purchaseCompleted;
        label = 4;
        purchases.awaitSyncPurchases(new StringBuilder(..));
        if (if-ne(PurchasesType.awaitSyncPurchases(..), CoroutineSingletons.d)) goto L_1bb;
      L_1ba:
        return CoroutineSingletons.d;
      L_1bb:
        workflowCompletedInSession = 1;
        if (if-eqz(shouldDisplayBlock)) goto L_22b;
        shouldDisplayBlock.invoke(PurchasesType.awaitSyncPurchases(..));
        Function1.invoke(..).booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_22b;
        _purchaseCompleted.setValue(Boolean.TRUE);
        Logger.INSTANCE.d("Dismissing paywall after restore since display condition has not been met");
        new PaywallResult$Restored(PurchasesType.awaitSyncPurchases(..));
        _purchaseCompleted.closePaywall(new PaywallResult$Restored(..));
      L_1e4:
        if (if-nez(new PaywallResult$Restored(..))) goto L_22b;
        if (if-eqz(new PaywallResult$Restored(..))) goto L_22b;
        PurchasesType.awaitSyncPurchases(..).getErrorDetails();
        if (if-eqz(PurchaseLogicResult$Error.getErrorDetails(..))) goto L_22b;
        _actionError.setValue(PurchaseLogicResult$Error.getErrorDetails(..));
      L_1fa:
        new IllegalStateException("myAppPurchaseLogic must not be null when purchases.purchasesAreCompletedBy is PurchasesAreCompletedBy.MY_APP");
        throw new IllegalStateException(..);
      L_202:
        new StringBuilder("Error restoring purchases: ");
        new StringBuilder(..).append("myAppPurchaseLogic must not be null when purchases.purchasesAreCompletedBy is PurchasesAreCompletedBy.MY_APP");
        new StringBuilder(..).toString();
        Logger.INSTANCE.e(StringBuilder.toString(..));
        _purchaseCompleted.getListener();
        if (if-eqz(PaywallViewModelImpl.getListener(..))) goto L_222;
        PurchasesException.getError();
        PaywallViewModelImpl.getListener(..).onRestoreError(PurchasesException.getError(..));
      L_222:
        PurchasesException.getError();
        _actionError.setValue(PurchasesException.getError(..));
      L_22b:
        return Unit.a;
    }

    private final void preWarmWorkflowStepCache(PublishedWorkflow p0, UiConfig p1, Offerings p2, PresentedOfferingContext p3) {
        fp6.a(this);
        new PaywallViewModelImpl$preWarmWorkflowStepCache$1(p0, this, currentWorkflowStateStore, p1, p2, p3, 0);
        BuildersKt.d(fp6.a(..), 0, 0, new PaywallViewModelImpl$preWarmWorkflowStepCache$1(..), 3);
        preWarmJob = BuildersKt.d(..);
        return;
    }

    private final boolean presentInjectedWorkflowIfNeeded(OfferingSelection p0) {
        options.getInjectedWorkflow$revenuecatui_defaultsRelease();
        if (if-nez(PaywallOptions.getInjectedWorkflow$revenuecatui_defaultsRelease(..))) goto L_a;
        return 0;
      L_a:
        p0.getOffering();
        if (if-nez(OfferingSelection.getOffering(..))) goto L_17;
        Logger.INSTANCE.w("Paywalls: injectedWorkflow set without a concrete Offering (use setOffering); workflow screens may fail to resolve their packages.");
      L_17:
        if (if-eqz(OfferingSelection.getOffering(..))) goto L_28;
        OfferingSelection.getOffering(..).getIdentifier();
        new Pair(Offering.getIdentifier(..), OfferingSelection.getOffering(..));
        um3.b(new Pair(..));
        if (if-nez(um3.b(..))) goto L_2c;
      L_28:
        c.c();
      L_2c:
        new Offerings(OfferingSelection.getOffering(..), c.c(..));
        options.getInjectedWorkflowUiConfig$revenuecatui_defaultsRelease();
        if (if-eqz(OfferingSelection.getOffering(..))) goto L_3e;
        OfferingSelection.getOffering(..).getPresentedOfferingContext();
      L_3e:
      L_3f:
        0.startWorkflowPresentation(PaywallOptions.getInjectedWorkflow$revenuecatui_defaultsRelease(..), PaywallOptions.getInjectedWorkflowUiConfig$revenuecatui_defaultsRelease(..), new Offerings(..), 0);
        return 1;
    }

    private final Object presentWorkflow(String p0, Offering p1, Offerings p2, nv0 p3) {
        new PaywallViewModelImpl$presentWorkflow$2(this, p1, p0, p2, 0);
        CoroutineScopeKt.c(new PaywallViewModelImpl$presentWorkflow$2(..), p3);
        if (if-ne(CoroutineScopeKt.c(..), CoroutineSingletons.d)) goto L_13;
        return CoroutineScopeKt.c(..);
      L_13:
        return Unit.a;
    }

    private final Object presentWorkflowOrResolveFallback(Offering p0, Offerings p1, nv0 p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new PaywallViewModelImpl$presentWorkflowOrResolveFallback$1(this, p2);
      L_18:
        if (if-eqz(label)) goto L_51;
        if (if-eq(label, 1)) goto L_3f;
        if (if-eq(label, 2)) goto L_35;
        if (if-ne(label, 3)) goto L_2f;
        b.b(result);
      L_2f:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_35:
        b.b(result);
      L_3f:
        b.b(result);
      L_51:
        b.b(result);
        L$1.getIdentifier();
        L$0 = L$0;
        L$1 = L$1;
        L$2 = L$2;
        label = 1;
        purchases.resolveWorkflow(Offering.getIdentifier(..), new PaywallViewModelImpl$presentWorkflowOrResolveFallback$1(..));
        if (if-ne(PurchasesType.resolveWorkflow(..), CoroutineSingletons.d)) goto L_69;
      L_69:
        if (if-eqz(Offering.getIdentifier(..))) goto L_8b;
        PurchasesType.resolveWorkflow(..).getWorkflowId();
        L$0 = L$0;
        L$1 = 0;
        L$2 = 0;
        label = 2;
        L$0.presentWorkflow(WorkflowResolution$Found.getWorkflowId(..), L$1, L$2, new PaywallViewModelImpl$presentWorkflowOrResolveFallback$1(..));
        if (if-ne(PaywallViewModelImpl.presentWorkflow(..), CoroutineSingletons.d)) goto L_84;
      L_84:
        return PaywallViewModelImpl$WorkflowOutcome$Presented.INSTANCE;
      L_87:
        PaywallViewModelImpl.clearWorkflowState();
        throw PaywallViewModelImpl.presentWorkflow(..);
      L_8b:
        Intrinsics.c(WorkflowResolution$Found.getWorkflowId(..), WorkflowResolution$NoWorkflow.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_9c;
        PaywallViewModelImpl.clearWorkflowState();
        new PaywallViewModelImpl$WorkflowOutcome$Fallback(PaywallViewModelImpl.presentWorkflow(..), L$2);
        return new PaywallViewModelImpl$WorkflowOutcome$Fallback(..);
      L_9c:
        Intrinsics.c(WorkflowResolution$Found.getWorkflowId(..), WorkflowResolution$Disabled.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_ee;
        Offering.getPaywallComponents();
        if (if-eqz(Offering.getPaywallComponents(..))) goto L_b3;
        PaywallViewModelImpl.clearWorkflowState();
        new PaywallViewModelImpl$WorkflowOutcome$Fallback(PaywallViewModelImpl.presentWorkflow(..), L$2);
        return new PaywallViewModelImpl$WorkflowOutcome$Fallback(..);
      L_b3:
        new StringBuilder("Paywalls: Workflows unavailable for offering '");
        Offering.getIdentifier();
        new StringBuilder(..).append(Offering.getIdentifier(..));
        new StringBuilder(..).append("' after a remote config disable. Falling back to the offerings-provided paywall.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        label = 3;
        PaywallViewModelImpl.reloadOfferingAfterConfigDisabled(PaywallViewModelImpl.presentWorkflow(..), new PaywallViewModelImpl$presentWorkflowOrResolveFallback$1(..));
        if (if-ne(PaywallViewModelImpl.reloadOfferingAfterConfigDisabled(..), CoroutineSingletons.d)) goto L_de;
      L_dd:
        return CoroutineSingletons.d;
      L_de:
        PaywallViewModelImpl$ReloadedOffering.getOffering();
        PaywallViewModelImpl$ReloadedOffering.getOfferings();
        new PaywallViewModelImpl$WorkflowOutcome$Fallback(PaywallViewModelImpl$ReloadedOffering.getOffering(..), PaywallViewModelImpl$ReloadedOffering.getOfferings(..));
        return new PaywallViewModelImpl$WorkflowOutcome$Fallback(..);
      L_ee:
        Intrinsics.c(PaywallViewModelImpl.reloadOfferingAfterConfigDisabled(..), WorkflowResolution$Unavailable.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_11b;
        new StringBuilder("Paywalls: Workflows topic unavailable for offering '");
        Offering.getIdentifier();
        new StringBuilder(..).append(Offering.getIdentifier(..));
        new StringBuilder(..).append("' (transient failure). Falling back to the default paywall.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        PaywallViewModelImpl.clearWorkflowState();
        new PaywallViewModelImpl$WorkflowOutcome$Fallback(PaywallViewModelImpl$ReloadedOffering.getOffering(..), PaywallViewModelImpl$ReloadedOffering.getOfferings(..));
        return new PaywallViewModelImpl$WorkflowOutcome$Fallback(..);
      L_11b:
        ra0.d();
        return 0;
    }

    private final PaywallViewModelImpl$PaywallPresentationFingerprint presentationFingerprint(PaywallEvent$Data p0) {
        p0.getPaywallIdentifier();
        p0.getPresentedOfferingContext();
        p0.getPaywallRevision();
        p0.getDisplayMode();
        p0.getLocaleIdentifier();
        p0.getDarkMode();
        new PaywallViewModelImpl$PaywallPresentationFingerprint(PaywallEvent$Data.getPaywallIdentifier(..), PaywallEvent$Data.getPresentedOfferingContext(..), PaywallEvent$Data.getPaywallRevision(..), PaywallEvent$Data.getDisplayMode(..), PaywallEvent$Data.getLocaleIdentifier(..), PaywallEvent$Data.getDarkMode(..));
        return new PaywallViewModelImpl$PaywallPresentationFingerprint(..);
    }

    private final PaywallViewModelImpl$PaywallPresentationFingerprint presentationFingerprintComponents(PaywallState$Loaded$Components p0, PaywallMode p1, boolean p2) {
        p0.getOffering();
        Offering.getPaywallComponents();
        if (if-eqz(Offering.getPaywallComponents(..))) goto L_3f;
        Offering.getPaywallComponents(..).getDataOrNull();
        if (if-nez(Offering$PaywallComponents.getDataOrNull(..))) goto L_11;
      L_11:
        PaywallComponentsData.getId();
        p0.getOffering();
        PaywallViewModelImpl.getPresentedOfferingContextOrDefault(PaywallState$Loaded$Components.getOffering(..));
        PaywallComponentsData.getRevision();
        p1.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        p0.getLocale();
        a.toLanguageTag();
        new PaywallViewModelImpl$PaywallPresentationFingerprint(PaywallComponentsData.getId(..), PaywallViewModelImpl.getPresentedOfferingContextOrDefault(..), PaywallComponentsData.getRevision(..), String.toLowerCase(..), Locale.toLanguageTag(..), p2);
        return new PaywallViewModelImpl$PaywallPresentationFingerprint(..);
      L_3f:
        return 0;
    }

    private final PaywallViewModelImpl$PaywallPresentationFingerprint presentationFingerprintLegacy(PaywallState$Loaded$Legacy p0, PaywallMode p1, yh3 p2, boolean p3) {
        p0.getOffering();
        Offering.getPaywall();
        if (if-eqz(Offering.getPaywall(..))) goto L_11;
        Offering.getPaywall(..).getRevision();
      L_f:
      L_11:
        p0.getOffering();
        Offering.getPaywallComponents();
        if (if-eqz(Offering.getPaywallComponents(..))) goto L_7c;
        Offering.getPaywallComponents(..).getDataOrNull();
        if (if-eqz(Offering$PaywallComponents.getDataOrNull(..))) goto L_7c;
        PaywallComponentsData.getRevision();
      L_26:
        p0.getOffering();
        Offering.getPaywall();
        if (if-eqz(Offering.getPaywall(..))) goto L_39;
        Offering.getPaywall(..).getId();
        if (if-nez(PaywallData.getId(..))) goto L_37;
      L_37:
      L_39:
        p0.getOffering();
        Offering.getPaywallComponents();
        if (if-eqz(Offering.getPaywallComponents(..))) goto L_4d;
        Offering.getPaywallComponents(..).getDataOrNull();
        if (if-eqz(Offering$PaywallComponents.getDataOrNull(..))) goto L_4d;
        PaywallComponentsData.getId();
      L_4d:
      L_4e:
        p2.b(0);
        if (if-nez(yh3.b(..))) goto L_59;
        Locale.getDefault();
      L_59:
        p0.getOffering();
        PaywallViewModelImpl.getPresentedOfferingContextOrDefault(PaywallState$Loaded$Legacy.getOffering(..));
        p1.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        Locale.getDefault(..).toString();
        Locale.toString(..).getClass();
        new PaywallViewModelImpl$PaywallPresentationFingerprint(PaywallComponentsData.getId(..), PaywallViewModelImpl.getPresentedOfferingContextOrDefault(..), PaywallData.getRevision(..), String.toLowerCase(..), Locale.toString(..), p3);
        return new PaywallViewModelImpl$PaywallPresentationFingerprint(..);
      L_7c:
        return PaywallComponentsData.getId(..);
    }

    private final void rebuildWorkflowStepStates() {
        if (if-nez(currentWorkflow)) goto L_5;
      L_5:
        if (if-nez(currentWorkflowOfferings)) goto L_a;
      L_a:
        if (if-eqz(workflowNavigator)) goto L_1e;
        workflowNavigator.getCurrentStep();
        if (if-nez(WorkflowNavigator.getCurrentStep(..))) goto L_15;
      L_15:
        PaywallViewModelImpl.buildWorkflowStates(currentWorkflow, currentWorkflowUiConfig, currentWorkflowOfferings, currentWorkflowPresentedOfferingContext, WorkflowNavigator.getCurrentStep(..), 0);
      L_1e:
        return;
    }

    private final Object reloadOfferingAfterConfigDisabled(Offering p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new PaywallViewModelImpl$reloadOfferingAfterConfigDisabled$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_37;
        if (if-ne(label, 1)) goto L_30;
        b.b(result);
      L_30:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_37:
        b.b(result);
        L$0 = 0;
        L$1 = L$1;
        label = 1;
        purchases.awaitOfferings(new PaywallViewModelImpl$reloadOfferingAfterConfigDisabled$1(..));
        if (if-ne(PurchasesType.awaitOfferings(..), CoroutineSingletons.d)) goto L_49;
        return CoroutineSingletons.d;
      L_49:
        L$1.getIdentifier();
        PurchasesType.awaitOfferings(..).get(Offering.getIdentifier(..));
        if (if-eqz(Offerings.get(..))) goto L_62;
        L$1.getPresentedOfferingContext();
        if (if-eqz(Offering.getPresentedOfferingContext(..))) goto L_61;
        Offerings.get(..).copy(Offering.getPresentedOfferingContext(..));
        if (if-nez(Offering.copy(..))) goto L_62;
      L_61:
      L_62:
        0.clearWorkflowState();
        new PaywallViewModelImpl$ReloadedOffering(Offerings.get(..), PurchasesType.awaitOfferings(..));
        return new PaywallViewModelImpl$ReloadedOffering(..);
    }

    private final PaywallViewModelImpl$ExitOfferData resolveIfNeeded(PaywallViewModelImpl$ExitOfferData p0) {
        if (if-eqz(this)) goto L_4a;
        p0.getPreloadRequested();
        if (if-eqz(PaywallViewModelImpl$ExitOfferData.getPreloadRequested(..))) goto L_4a;
        p0.getPreloadedOffering();
        if (if-eqz(PaywallViewModelImpl$ExitOfferData$Configured.getPreloadedOffering(..))) goto L_14;
      L_14:
        p0.getOfferings();
        p0.getOfferingId();
        Offerings.get(PaywallViewModelImpl$ExitOfferData$Configured.getOfferingId(..));
        if (if-nez(Offerings.get(..))) goto L_3e;
        new StringBuilder("Paywalls: Exit offering '");
        p0.getOfferingId();
        new StringBuilder(..).append(PaywallViewModelImpl$ExitOfferData$Configured.getOfferingId(..));
        new StringBuilder(..).append("' not found in available offerings.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
      L_3e:
        PaywallViewModelImpl$ExitOfferData$Configured.copy$default(p0, 0, 0, 0, 0, Offerings.get(..), 15, 0);
        return PaywallViewModelImpl$ExitOfferData$Configured.copy$default(..);
      L_4a:
        return StringBuilder.toString(..);
    }

    private final Object resolveOfferingSelection(OfferingSelection p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new PaywallViewModelImpl$resolveOfferingSelection$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_4a;
        if (if-eq(label, 1)) goto L_3f;
        if (if-eq(label, 2)) goto L_35;
        if (if-ne(label, 3)) goto L_2f;
        b.b(result);
      L_2f:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_35:
        b.b(result);
      L_3f:
        b.b(result);
      L_4a:
        b.b(result);
        if (if-eqz(result)) goto L_ad;
        L$0.getOfferingType();
        Offering.getPaywallComponents();
        if (if-eqz(Offering.getPaywallComponents(..))) goto L_75;
        Offering.getPaywallComponents(..).getDataOrNull();
        if (if-eqz(Offering$PaywallComponents.getDataOrNull(..))) goto L_75;
        PaywallComponentsData.getExitOffers();
        if (if-eqz(PaywallComponentsData.getExitOffers(..))) goto L_75;
        ExitOffers.getDismiss();
        if (if-eqz(ExitOffers.getDismiss(..))) goto L_75;
        ExitOffers.getDismiss(..).getOfferingId();
      L_75:
      L_76:
        if (if-eqz(0)) goto L_a1;
        L$0 = L$0;
        label = 1;
        purchases.awaitOfferings(new PaywallViewModelImpl$resolveOfferingSelection$1(..));
        if (if-ne(PurchasesType.awaitOfferings(..), CoroutineSingletons.d)) goto L_86;
      L_86:
      L_8a:
        new StringBuilder("Paywalls: Failed to fetch offerings for exit offer preloading: ");
        purchases.getMessage();
        new StringBuilder(..).append(PurchasesException.getMessage(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
      L_a1:
        L$0.getOfferingType();
        new PaywallViewModelImpl$ResolvedOfferingSelection(OfferingSelection$OfferingType.getOfferingType(..), PurchasesType.awaitOfferings(..));
        return new PaywallViewModelImpl$ResolvedOfferingSelection(..);
      L_ad:
        if (if-eqz(Logger.INSTANCE)) goto L_e6;
        L$0 = OfferingSelection$OfferingType.getOfferingType(..);
        label = 2;
        purchases.awaitOfferings(new StringBuilder(..));
        if (if-ne(PurchasesType.awaitOfferings(..), "Paywalls: Failed to fetch offerings for exit offer preloading: ")) goto L_be;
      L_be:
        OfferingSelection$IdAndPresentedOfferingContext.getPresentedOfferingContext();
        OfferingSelection$IdAndPresentedOfferingContext.getOfferingId();
        PurchasesType.awaitOfferings(..).get(OfferingSelection$IdAndPresentedOfferingContext.getOfferingId(..));
        if (if-nez(Offerings.get(..))) goto L_d4;
        PurchasesType.awaitOfferings(..).getCurrent();
      L_d4:
        if (if-eqz(OfferingSelection$IdAndPresentedOfferingContext.getPresentedOfferingContext(..))) goto L_e0;
        if (if-eqz(Offerings.getCurrent(..))) goto L_dc;
        Offerings.getCurrent(..).copy(OfferingSelection$IdAndPresentedOfferingContext.getPresentedOfferingContext(..));
      L_dc:
        if (if-nez(Offering.copy(..))) goto L_df;
      L_df:
      L_e0:
        new PaywallViewModelImpl$ResolvedOfferingSelection(Offering.copy(..), PurchasesType.awaitOfferings(..));
        return new PaywallViewModelImpl$ResolvedOfferingSelection(..);
      L_e6:
        if (if-eqz(Offering.copy(..))) goto L_101;
        label = 3;
        purchases.awaitOfferings(new StringBuilder(..));
        if (if-ne(PurchasesType.awaitOfferings(..), "Paywalls: Failed to fetch offerings for exit offer preloading: ")) goto L_f5;
      L_f4:
        return "Paywalls: Failed to fetch offerings for exit offer preloading: ";
      L_f5:
        PurchasesType.awaitOfferings(..).getCurrent();
        new PaywallViewModelImpl$ResolvedOfferingSelection(Offerings.getCurrent(..), PurchasesType.awaitOfferings(..));
        return new PaywallViewModelImpl$ResolvedOfferingSelection(..);
      L_101:
        ra0.d();
        return Offering.copy(..);
    }

    private final Object runExclusiveAction(Function1 p0, nv0 p1) {
        PaywallViewModelImpl.verifyNoActionInProgressOrStartAction();
        if (if-eqz(PaywallViewModelImpl.verifyNoActionInProgressOrStartAction(..))) goto L_9;
        return Unit.a;
      L_9:
        fp6.a(Unit.a);
        new PaywallViewModelImpl$runExclusiveAction$2(p0, Unit.a, 0);
        BuildersKt.d(fp6.a(..), 0, 0, new PaywallViewModelImpl$runExclusiveAction$2(..), 3);
        BuildersKt.d(..).F0(p1);
        if (if-ne(JobSupport.F0(..), CoroutineSingletons.d)) goto L_23;
        return JobSupport.F0(..);
      L_23:
        return Unit.a;
    }

    private final void startWorkflowPresentation(PublishedWorkflow p0, UiConfig p1, Offerings p2, PresentedOfferingContext p3) {
        p0.getSteps();
        p0.getInitialStepId();
        PublishedWorkflow.getSteps(..).get(PublishedWorkflow.getInitialStepId(..));
        if (if-nez(Map.get(..))) goto L_4e;
        new PaywallViewModelImpl$ExitOfferData$Unavailable(0, 1, 0);
        PaywallViewModelImpl.updateExitOfferData(new PaywallViewModelImpl$ExitOfferData$Unavailable(..));
        new StringBuilder("Initial step '");
        p0.getInitialStepId();
        new StringBuilder(..).append(PublishedWorkflow.getInitialStepId(..));
        new StringBuilder(..).append("' not found in workflow '");
        p0.getId();
        new StringBuilder(..).append(PublishedWorkflow.getId(..));
        new StringBuilder(..).append(39);
        new StringBuilder(..).toString();
        new PaywallState$Error(StringBuilder.toString(..));
        _state.setValue(new PaywallState$Error(..));
        return;
      L_4e:
        _state.trackCurrentWorkflowStepCompleted();
        currentWorkflow = StringBuilder.toString(..);
        currentWorkflowUiConfig = p1;
        currentWorkflowOfferings = p2;
        currentWorkflowPresentedOfferingContext = p3;
        new WorkflowNavigator(StringBuilder.toString(..));
        workflowNavigator = new WorkflowNavigator(..);
        StringBuilder.toString(..).getDismissExitOffer();
        if (if-eqz(PublishedWorkflow.getDismissExitOffer(..))) goto L_81;
        WorkflowExitOffer.getOfferingId();
        WorkflowExitOffer.getStepId();
        new PaywallViewModelImpl$ExitOfferData$Configured(WorkflowExitOffer.getOfferingId(..), p2, WorkflowExitOffer.getStepId(..), 0, 0, 24, 0);
      L_81:
        new PaywallViewModelImpl$ExitOfferData$Unavailable("' not found in workflow '", new StringBuilder(..), PublishedWorkflow.getDismissExitOffer(..));
      L_86:
        _state.updateExitOfferData(new PaywallViewModelImpl$ExitOfferData$Unavailable(..));
        StringBuilder.toString(..).getSingleStepFallbackId();
        if (if-eqz(PublishedWorkflow.getSingleStepFallbackId(..))) goto L_b1;
        StringBuilder.toString(..).getSteps();
        PublishedWorkflow.getSteps(..).get(PublishedWorkflow.getSingleStepFallbackId(..));
        if (if-nez(Map.get(..))) goto L_b1;
        new StringBuilder("Workflow singleStepFallbackId '");
        new StringBuilder(..).append(PublishedWorkflow.getSingleStepFallbackId(..));
        new StringBuilder(..).append("' not found in steps");
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
      L_b1:
        _state.buildWorkflowStates(StringBuilder.toString(..), p1, p2, p3, new PaywallViewModelImpl$ExitOfferData$Unavailable(..), 1);
        return;
    }

    public static void startWorkflowPresentationFromResult$revenuecatui_defaultsRelease$default(PaywallViewModelImpl p0, PublishedWorkflow p1, Offerings p2, PresentedOfferingContext p3, UiConfig p4, int p5, Object p6) {
        if (if-eqz(p5)) goto L_8;
        PaywallOptionsKt.emptyUiConfig();
      L_8:
        p0.startWorkflowPresentationFromResult$revenuecatui_defaultsRelease(p1, p2, p3, PaywallOptionsKt.emptyUiConfig(..));
        return;
    }

    private final LocaleList toFrameworkLocaleList(yh3 p0) {
        a.size();
      L_b:
        if (if-ge(0, LocaleList.size(..))) goto L_19;
        p0.b(0);
        yh3.b(..).getClass();
      L_19:
        Arrays.copyOf(v0, LocaleList.size(..));
        new LocaleList(Arrays.copyOf(..));
        return new LocaleList(..);
    }

    private final void track(PaywallEventType p0) {
        if (if-nez(paywallPresentationData)) goto L_18;
        new StringBuilder("Paywall event data is null, not tracking event ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        Logger.INSTANCE.e(StringBuilder.toString(..));
        return;
      L_18:
        UUID.randomUUID();
        UUID.randomUUID(..).getClass();
        new Date();
        new PaywallEvent$CreationData(UUID.randomUUID(..), new Date(..));
        new PaywallEvent(new PaywallEvent$CreationData(..), paywallPresentationData, StringBuilder.toString(..), 0, 8, 0);
        purchases.track(new PaywallEvent(..));
        return;
    }

    private final void trackCurrentWorkflowAbandoned() {
        if (if-nez(currentWorkflow)) goto L_5;
      L_5:
        PaywallViewModelImpl.getCurrentWorkflowStep();
        if (if-nez(PaywallViewModelImpl.getCurrentWorkflowStep(..))) goto L_c;
      L_b:
        return;
      L_c:
        UUID.randomUUID();
        UUID.randomUUID(..).getClass();
        new Date();
        new WorkflowEvent$CreationData(UUID.randomUUID(..), new Date(..));
        currentWorkflow.getId();
        WorkflowStep.getId();
        WorkflowStep.getId();
        currentWorkflow.getInitialStepId();
        Intrinsics.c(WorkflowStep.getId(..), PublishedWorkflow.getInitialStepId(..));
        Boolean.valueOf(Intrinsics.c(..));
        WorkflowStep.getId();
        PaywallViewModelImpl.isTerminalStep(currentWorkflow, WorkflowStep.getId(..));
        Boolean.valueOf(PaywallViewModelImpl.isTerminalStep(..));
        new WorkflowEvent$Close(new WorkflowEvent$CreationData(..), PublishedWorkflow.getId(..), WorkflowStep.getId(..), workflowTraceId, Boolean.valueOf(..), Boolean.valueOf(..));
        purchases.track(new WorkflowEvent$Close(..));
        return;
    }

    private final void trackCurrentWorkflowStepCompleted() {
        PaywallViewModelImpl.getCurrentWorkflowStep();
        if (if-eqz(PaywallViewModelImpl.getCurrentWorkflowStep(..))) goto L_a;
        PaywallViewModelImpl.trackWorkflowStepCompleted(PaywallViewModelImpl.getCurrentWorkflowStep(..), 0);
      L_a:
        return;
    }

    private final void trackPaywallCancel() {
        PaywallViewModelImpl.track(PaywallEventType.CANCEL);
        return;
    }

    private final void trackPaywallClose() {
        if (if-eqz(paywallPresentationData)) goto L_9;
        PaywallViewModelImpl.track(PaywallEventType.CLOSE);
      L_9:
        return;
    }

    private final void trackPaywallPurchaseError(Package p0, PurchasesError p1) {
        if (if-nez(paywallPresentationData)) goto L_e;
        Logger.INSTANCE.e("Paywall event data is null, not tracking purchase error event");
        return;
      L_e:
        p0.getProduct();
        PaywallProductIdentifierKt.paywallProductIdentifier(Package.getProduct(..));
        p0.getIdentifier();
        p1.getCode();
        PurchasesError.getCode(..).getCode();
        Integer.valueOf(PurchasesErrorCode.getCode(..));
        p1.getMessage();
        PaywallEvent$Data.copy$default("Paywall event data is null, not tracking purchase error event", 0, 0, 0, 0, 0, 0, 0, 0, 0, Package.getIdentifier(..), PaywallProductIdentifierKt.paywallProductIdentifier(..), Integer.valueOf(..), PurchasesError.getMessage(..), 0, 0);
        UUID.randomUUID();
        UUID.randomUUID(..).getClass();
        new Date();
        new PaywallEvent$CreationData(UUID.randomUUID(..), new Date(..));
        new PaywallEvent(new PaywallEvent$CreationData(..), PaywallEvent$Data.copy$default(..), PaywallEventType.PURCHASE_ERROR, 0, 8, 0);
        purchases.track(new PaywallEvent(..));
        return;
    }

    private final void trackPaywallPurchaseInitiated(Package p0) {
        if (if-nez(paywallPresentationData)) goto L_e;
        Logger.INSTANCE.e("Paywall event data is null, not tracking purchase initiated event");
        return;
      L_e:
        p0.getProduct();
        PaywallProductIdentifierKt.paywallProductIdentifier(Package.getProduct(..));
        p0.getIdentifier();
        PaywallEvent$Data.copy$default("Paywall event data is null, not tracking purchase initiated event", 0, 0, 0, 0, 0, 0, 0, 0, 0, Package.getIdentifier(..), PaywallProductIdentifierKt.paywallProductIdentifier(..), 0, 0, 0, 0);
        UUID.randomUUID();
        UUID.randomUUID(..).getClass();
        new Date();
        new PaywallEvent$CreationData(UUID.randomUUID(..), new Date(..));
        new PaywallEvent(new PaywallEvent$CreationData(..), PaywallEvent$Data.copy$default(..), PaywallEventType.PURCHASE_INITIATED, 0, 8, 0);
        purchases.track(new PaywallEvent(..));
        return;
    }

    private final void trackWorkflowStepCompleted(WorkflowStep p0, String p1) {
        if (if-nez(currentWorkflow)) goto L_5;
        return;
      L_5:
        UUID.randomUUID();
        UUID.randomUUID(..).getClass();
        new Date();
        new WorkflowEvent$CreationData(UUID.randomUUID(..), new Date(..));
        currentWorkflow.getId();
        p0.getId();
        p0.getId();
        currentWorkflow.getInitialStepId();
        Intrinsics.c(WorkflowStep.getId(..), PublishedWorkflow.getInitialStepId(..));
        Boolean.valueOf(Intrinsics.c(..));
        p0.getId();
        PaywallViewModelImpl.isTerminalStep(currentWorkflow, WorkflowStep.getId(..));
        Boolean.valueOf(PaywallViewModelImpl.isTerminalStep(..));
        new WorkflowEvent$StepCompleted(new WorkflowEvent$CreationData(..), PublishedWorkflow.getId(..), WorkflowStep.getId(..), workflowTraceId, p1, Boolean.valueOf(..), Boolean.valueOf(..));
        purchases.track(new WorkflowEvent$StepCompleted(..));
        return;
    }

    private final void trackWorkflowStepNavigation(WorkflowStep p0, WorkflowStep p1, PaywallViewModelImpl$WorkflowStepEntryReason p2) {
        _workflowState.getValue();
        if (if-nez(zt5.getValue(..))) goto L_9;
        return;
      L_9:
        if (if-eqz(p0)) goto L_12;
        p1.getId();
        PaywallViewModelImpl.trackWorkflowStepCompleted(p0, WorkflowStep.getId(..));
      L_12:
        if (if-eqz(p0)) goto L_19;
        p0.getId();
      L_19:
      L_1a:
        PaywallViewModelImpl.trackWorkflowStepStarted(p1, 0, p2);
        return;
    }

    private final void trackWorkflowStepStarted(WorkflowStep p0, String p1, PaywallViewModelImpl$WorkflowStepEntryReason p2) {
        if (if-nez(currentWorkflow)) goto L_5;
        return;
      L_5:
        UUID.randomUUID();
        UUID.randomUUID(..).getClass();
        new Date();
        new WorkflowEvent$CreationData(UUID.randomUUID(..), new Date(..));
        currentWorkflow.getId();
        p0.getId();
        p2.getValue();
        p0.getId();
        currentWorkflow.getInitialStepId();
        Intrinsics.c(WorkflowStep.getId(..), PublishedWorkflow.getInitialStepId(..));
        Boolean.valueOf(Intrinsics.c(..));
        p0.getId();
        PaywallViewModelImpl.isTerminalStep(currentWorkflow, WorkflowStep.getId(..));
        Boolean.valueOf(PaywallViewModelImpl.isTerminalStep(..));
        new WorkflowEvent$StepStarted(new WorkflowEvent$CreationData(..), PublishedWorkflow.getId(..), WorkflowStep.getId(..), workflowTraceId, p1, PaywallViewModelImpl$WorkflowStepEntryReason.getValue(..), Boolean.valueOf(..), Boolean.valueOf(..));
        purchases.track(new WorkflowEvent$StepStarted(..));
        return;
    }

    private final boolean tracksPaywallEvents(WorkflowStep p0, PublishedWorkflow p1) {
        p0.getStepScreenType();
        if (if-nez(WorkflowStep.getStepScreenType(..))) goto L_13;
        p0.getId();
        p1.getSingleStepFallbackId();
        Intrinsics.c(WorkflowStep.getId(..), PublishedWorkflow.getSingleStepFallbackId(..));
        return Intrinsics.c(..);
      L_13:
        Intrinsics.c(..).contains("paywall");
        return List.contains(..);
    }

    private final void updateExitOfferData(PaywallViewModelImpl$ExitOfferData p0) {
        exitOfferData.getPreloadRequested();
        if (if-eqz(PaywallViewModelImpl$ExitOfferData.getPreloadRequested(..))) goto L_c;
        p0.withPreloadRequested();
      L_c:
        PaywallViewModelImpl.resolveIfNeeded(PaywallViewModelImpl$ExitOfferData.withPreloadRequested(..));
        exitOfferData = PaywallViewModelImpl.resolveIfNeeded(..);
        return;
    }

    private final void updatePaywallState(Offering p0) {
        if (if-nez(p0)) goto L_f;
        new PaywallState$Error("You do not have a current offering configured in the RevenueCat dashboard.");
        _state.setValue(new PaywallState$Error(..));
        return;
      L_f:
        if (if-nez(standaloneStateStore)) goto L_1e;
        c.c();
        new PaywallStateStore(c.c(..));
        standaloneStateStore = new PaywallStateStore(..);
      L_1e:
        _colorScheme.getValue();
        purchases.getStorefrontCountryCode();
        options.getMode$revenuecatui_defaultsRelease();
        _state.calculateState(new PaywallState$Error(..), MutableStateFlow.getValue(..), PurchasesType.getStorefrontCountryCode(..), PaywallOptions.getMode$revenuecatui_defaultsRelease(..), new PaywallStateStore(..));
        _state.setValue(PaywallViewModelImpl.calculateState(..));
        return;
    }

    private final void updateState() {
        if (if-eqz(shouldReloadStateOnNextPresentation)) goto L_5;
        return;
      L_5:
        PaywallViewModelImpl.cancelStateUpdate();
        fp6.a(this);
        new PaywallViewModelImpl$updateState$1(this, 0);
        BuildersKt.d(fp6.a(..), 0, 0, new PaywallViewModelImpl$updateState$1(..), 3);
        updateStateJob = BuildersKt.d(..);
        return;
    }

    private final Object updateStateFromOffering(OfferingSelection p0, nv0 p1) {
        if (if-eqz(v2)) goto L_17;
        if (if-eqz(v5)) goto L_17;
        label = label;
      L_17:
        new PaywallViewModelImpl$updateStateFromOffering$1(this, p1);
      L_1c:
        if (if-eqz(label)) goto L_49;
        if (if-eq(label, 1)) goto L_41;
        if (if-ne(label, 2)) goto L_3b;
        b.b(result);
      L_3b:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_41:
        b.b(result);
      L_49:
        b.b(result);
        PaywallViewModelImpl.presentInjectedWorkflowIfNeeded(p0);
        if (if-eqz(PaywallViewModelImpl.presentInjectedWorkflowIfNeeded(..))) goto L_55;
        return Unit.a;
      L_55:
        L$0 = Unit.a;
        label = 1;
        Unit.a.resolveOfferingSelection(p0, L$0);
        if (if-ne(PaywallViewModelImpl.resolveOfferingSelection(..), L$1)) goto L_62;
      L_62:
        PaywallViewModelImpl$ResolvedOfferingSelection.getSelectedOffering();
        PaywallViewModelImpl$ResolvedOfferingSelection.getOfferingsForExitOfferLookup();
        if (if-eqz(PaywallViewModelImpl$ResolvedOfferingSelection.getSelectedOffering(..))) goto L_aa;
        Offering.getPaywall();
        if (if-nez(Offering.getPaywall(..))) goto L_aa;
        L$0 = Unit.a;
        L$1 = PaywallViewModelImpl$ResolvedOfferingSelection.getSelectedOffering(..);
        L$2 = PaywallViewModelImpl$ResolvedOfferingSelection.getOfferingsForExitOfferLookup(..);
        label = 2;
        Unit.a.presentWorkflowOrResolveFallback(PaywallViewModelImpl$ResolvedOfferingSelection.getSelectedOffering(..), PaywallViewModelImpl$ResolvedOfferingSelection.getOfferingsForExitOfferLookup(..), L$0);
        if (if-ne(PaywallViewModelImpl.presentWorkflowOrResolveFallback(..), L$1)) goto L_83;
      L_82:
        return L$1;
      L_83:
      L_88:
        Intrinsics.c(PaywallViewModelImpl.presentWorkflowOrResolveFallback(..), PaywallViewModelImpl$WorkflowOutcome$Presented.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_95;
        return Unit.a;
      L_95:
        if (if-eqz(Intrinsics.c(..))) goto L_a6;
        PaywallViewModelImpl$WorkflowOutcome$Fallback.getOffering();
        PaywallViewModelImpl$WorkflowOutcome$Fallback.getOfferings();
      L_a6:
      L_aa:
      L_ab:
        if (if-eqz(PaywallViewModelImpl$ResolvedOfferingSelection.getSelectedOffering(..))) goto L_cb;
        Offering.getPaywallComponents();
        if (if-eqz(Offering.getPaywallComponents(..))) goto L_cb;
        Offering.getPaywallComponents(..).getDataOrNull();
        if (if-eqz(Offering$PaywallComponents.getDataOrNull(..))) goto L_cb;
        PaywallComponentsData.getExitOffers();
        if (if-eqz(PaywallComponentsData.getExitOffers(..))) goto L_cb;
        ExitOffers.getDismiss();
        if (if-eqz(ExitOffers.getDismiss(..))) goto L_cb;
        ExitOffers.getDismiss(..).getOfferingId();
      L_cb:
      L_cc:
        if (if-eqz(0)) goto L_dc;
        if (if-eqz(PaywallViewModelImpl$WorkflowOutcome$Fallback.getOfferings(..))) goto L_dc;
        new PaywallViewModelImpl$ExitOfferData$Configured(0, PaywallViewModelImpl$WorkflowOutcome$Fallback.getOfferings(..), 0, 0, 0, 28, 0);
      L_dc:
        new PaywallViewModelImpl$ExitOfferData$Unavailable(0, 1, 0);
      L_e2:
        Unit.a.updateExitOfferData(new PaywallViewModelImpl$ExitOfferData$Unavailable(..));
        Unit.a.updatePaywallState(PaywallViewModelImpl$ResolvedOfferingSelection.getSelectedOffering(..));
        return Unit.a;
    }

    private final void validateState() {
        purchases.getPurchasesAreCompletedBy();
        if (if-ne(PurchasesType.getPurchasesAreCompletedBy(..), PurchasesAreCompletedBy.MY_APP)) goto L_1e;
        options.getPurchaseLogic();
        if (if-nez(PaywallOptions.getPurchaseLogic(..))) goto L_1e;
        new PaywallState$Error("myAppPurchaseLogic is null, but is required when purchases.purchasesAreCompletedBy is .MY_APP. App purchases will not be successful.");
        _state.setValue(new PaywallState$Error(..));
      L_1e:
        return;
    }

    private final String validateStep(WorkflowStep p0, PublishedWorkflow p1, Offerings p2) {
        p0.getScreenId();
        if (if-nez(WorkflowStep.getScreenId(..))) goto L_2a;
        new StringBuilder("Step '");
        p0.getId();
        new StringBuilder(..).append(WorkflowStep.getId(..));
        new StringBuilder(..).append("' has no screen_id in workflow '");
        p1.getId();
        new StringBuilder(..).append(PublishedWorkflow.getId(..));
        new StringBuilder(..).append(39);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
      L_2a:
        p1.getScreens();
        PublishedWorkflow.getScreens(..).get(StringBuilder.toString(..));
        if (if-nez(Map.get(..))) goto L_4d;
        g.l("Screen '", StringBuilder.toString(..), "' not found in workflow '");
        p1.getId();
        g.l(..).append(PublishedWorkflow.getId(..));
        g.l(..).append(39);
        g.l(..).toString();
        return StringBuilder.toString(..);
      L_4d:
        PublishedWorkflow.getId(..).getOfferingIdentifier();
        if (if-nez(WorkflowScreen.getOfferingIdentifier(..))) goto L_68;
        g.l("Screen '", StringBuilder.toString(..), "' has no offering_id in workflow '");
        p1.getId();
        g.l(..).append(PublishedWorkflow.getId(..));
        g.l(..).append(39);
        g.l(..).toString();
        return StringBuilder.toString(..);
      L_68:
        "Step '".get(PublishedWorkflow.getId(..));
        if (if-nez(Offerings.get(..))) goto L_88;
        new StringBuilder("Offering '");
        new StringBuilder(..).append(PublishedWorkflow.getId(..));
        new StringBuilder(..).append("' not found for screen '");
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append(39);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
      L_88:
        return 0;
    }

    private final boolean verifyNoActionInProgressOrStartAction() {
        _actionInProgress.getValue();
        zt5.getValue(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_17;
        Logger.INSTANCE.d("Ignoring purchase or restore because there already is an action in progress");
        return 1;
      L_17:
        _actionInProgress.setValue(Boolean.TRUE);
        return 0;
    }

    private final PaywallEvent$Data withCurrentWorkflowMetadata(PaywallEvent$Data p0) {
        if (if-eqz(currentWorkflow)) goto L_c;
        currentWorkflow.getId();
      L_c:
      L_d:
        _workflowState.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_1b;
        zt5.getValue(..).getCurrentStepId();
      L_1b:
        PaywallViewModelImpl.getPaywallEventTraceId();
        p0.getWorkflowId();
        Intrinsics.c(PaywallEvent$Data.getWorkflowId(..), 0);
        if (if-eqz(Intrinsics.c(..))) goto L_3e;
        p0.getStepId();
        Intrinsics.c(PaywallEvent$Data.getStepId(..), WorkflowPaywallUiState.getCurrentStepId(..));
        if (if-eqz(Intrinsics.c(..))) goto L_3e;
        p0.getTraceId();
        Intrinsics.c(PaywallEvent$Data.getTraceId(..), PaywallViewModelImpl.getPaywallEventTraceId(..));
        if (if-eqz(Intrinsics.c(..))) goto L_3e;
        return p0;
      L_3e:
        PaywallEvent$Data.copy$default(p0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, WorkflowPaywallUiState.getCurrentStepId(..));
        return PaywallEvent$Data.copy$default(..);
    }

    public void clearActionError() {
        _actionError.setValue(0);
        return;
    }

    public void closePaywall(PaywallResult p0) {
        Logger.INSTANCE.d("Paywalls: Close paywall initiated");
        PaywallViewModelImpl.trackCurrentWorkflowStepCompleted();
        if (if-nez(workflowCompletedInSession)) goto L_11;
        PaywallViewModelImpl.trackCurrentWorkflowAbandoned();
      L_11:
        PaywallViewModelImpl.trackPaywallClose();
        _purchaseCompleted.getValue();
        zt5.getValue(..).booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_2d;
        PaywallViewModelImpl.getShouldTriggerExitOfferForCurrentStep();
        if (if-eqz(PaywallViewModelImpl.getShouldTriggerExitOfferForCurrentStep(..))) goto L_2d;
        PaywallViewModelImpl.getPreloadedExitOffering$revenuecatui_defaultsRelease();
      L_2d:
      L_2e:
        if (if-eqz(0)) goto L_39;
        0.getIdentifier();
        PaywallViewModelImpl.trackExitOffer(ExitOfferType.DISMISS, Offering.getIdentifier(..));
      L_39:
        PaywallViewModelImpl.endPresentationSession();
        options.getDismissRequestWithExitOffering$revenuecatui_defaultsRelease();
        if (if-eqz(PaywallOptions.getDismissRequestWithExitOffering$revenuecatui_defaultsRelease(..))) goto L_48;
        Function2.invoke(0, p0);
        return;
      L_48:
        options.getDismissRequest();
        PaywallOptions.getDismissRequest(..).invoke();
        return;
    }

    public zt5 getActionError() {
        return _actionError;
    }

    public zt5 getActionInProgress() {
        return _actionInProgress;
    }

    public final Offering getPreloadedExitOffering$revenuecatui_defaultsRelease() {
        if (if-eqz(v0)) goto L_a;
      L_a:
      L_b:
        if (if-eqz(0)) goto L_12;
        0.getPreloadedOffering();
        return PaywallViewModelImpl$ExitOfferData$Configured.getPreloadedOffering(..);
      L_12:
        return 0;
    }

    public zt5 getPurchaseCompleted() {
        return _purchaseCompleted;
    }

    public ResourceProvider getResourceProvider() {
        return resourceProvider;
    }

    public StateFlow getState() {
        FlowKt.b(_state);
        return FlowKt.b(..);
    }

    public String getWebCheckoutUrl(PaywallAction$External$LaunchWebCheckout p0) {
        p0.getClass();
        PaywallViewModelImpl.getState();
        PaywallViewModelImpl.getState(..).getValue();
        if (if-eqz(v0)) goto L_13;
      L_13:
      L_14:
        if (if-nez(0)) goto L_1e;
        Logger.INSTANCE.e("Web checkout URL can only be constructed for loaded Components paywalls");
        return 0;
      L_1e:
        WebCheckoutUrlResolverKt.resolveWebCheckoutUrlForInteraction(Logger.INSTANCE, "Web checkout URL can only be constructed for loaded Components paywalls");
        return WebCheckoutUrlResolverKt.resolveWebCheckoutUrlForInteraction(..);
    }

    public zt5 getWorkflowState() {
        return _workflowState;
    }

    public boolean handleBackNavigation() {
        if (if-nez(workflowNavigator)) goto L_6;
        return 0;
      L_6:
        workflowNavigator.getCanNavigateBack();
        if (if-nez(WorkflowNavigator.getCanNavigateBack(..))) goto L_d;
        return 0;
      L_d:
        if (if-nez(currentWorkflow)) goto L_12;
        return 0;
      L_12:
        if (if-nez(currentWorkflowOfferings)) goto L_17;
        return 0;
      L_17:
        workflowNavigator.getPeekBackStep();
        if (if-nez(WorkflowNavigator.getPeekBackStep(..))) goto L_1e;
        return 0;
      L_1e:
        PaywallViewModelImpl.validateStep(WorkflowNavigator.getPeekBackStep(..), currentWorkflow, currentWorkflowOfferings);
        if (if-eqz(PaywallViewModelImpl.validateStep(..))) goto L_44;
        new StringBuilder("Cannot navigate back to step '");
        WorkflowStep.getId();
        new StringBuilder(..).append(WorkflowStep.getId(..));
        new StringBuilder(..).append("': ");
        new StringBuilder(..).append(PaywallViewModelImpl.validateStep(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.e(StringBuilder.toString(..));
        return 0;
      L_44:
        StringBuilder.toString(..).getCurrentStep();
        if (if-eqz(WorkflowNavigator.getCurrentStep(..))) goto L_50;
        WorkflowNavigator.getCurrentStep(..).getId();
      L_4e:
      L_50:
      L_52:
        StringBuilder.toString(..).navigateBack();
        if (if-nez(WorkflowNavigator.navigateBack(..))) goto L_60;
        Logger.INSTANCE.e("navigateBack returned null after canNavigateBack was true — this is a bug");
        return 0;
      L_60:
        PaywallViewModelImpl.buildStateFromStep$default(Logger.INSTANCE, WorkflowNavigator.navigateBack(..), currentWorkflow, currentWorkflowUiConfig, currentWorkflowOfferings, currentWorkflowPresentedOfferingContext, WorkflowStep.getId(..), NavigationDirection.BACKWARD, 0, 128, 0);
        Logger.INSTANCE.trackWorkflowStepNavigation(WorkflowNavigator.getCurrentStep(..), WorkflowNavigator.navigateBack(..), PaywallViewModelImpl$WorkflowStepEntryReason.BACK);
        return 1;
    }

    public Object handlePackagePurchase(Activity p0, Package p1, ResolvedOffer p2, nv0 p3) {
        new PaywallViewModelImpl$handlePackagePurchase$2(this, p0, p1, p2, 0);
        PaywallViewModelImpl.runExclusiveAction(new PaywallViewModelImpl$handlePackagePurchase$2(..), p3);
        if (if-ne(PaywallViewModelImpl.runExclusiveAction(..), CoroutineSingletons.d)) goto L_13;
        return PaywallViewModelImpl.runExclusiveAction(..);
      L_13:
        return Unit.a;
    }

    public Object handleRestorePurchases(nv0 p0) {
        new PaywallViewModelImpl$handleRestorePurchases$2(this, 0);
        PaywallViewModelImpl.runExclusiveAction(new PaywallViewModelImpl$handleRestorePurchases$2(..), p0);
        if (if-ne(PaywallViewModelImpl.runExclusiveAction(..), CoroutineSingletons.d)) goto L_f;
        return PaywallViewModelImpl.runExclusiveAction(..);
      L_f:
        return Unit.a;
    }

    public void handleWorkflowAction(String p0, WorkflowTriggerType p1) {
        p0.getClass();
        p1.getClass();
        if (if-nez(workflowNavigator)) goto L_b;
      L_b:
        if (if-nez(currentWorkflow)) goto L_10;
      L_10:
        if (if-nez(currentWorkflowOfferings)) goto L_15;
      L_15:
        workflowNavigator.peekTriggerStep(p0, p1);
        if (if-nez(WorkflowNavigator.peekTriggerStep(..))) goto L_1c;
      L_1b:
        return;
      L_1c:
        PaywallViewModelImpl.validateStep(WorkflowNavigator.peekTriggerStep(..), currentWorkflow, currentWorkflowOfferings);
        if (if-eqz(PaywallViewModelImpl.validateStep(..))) goto L_42;
        new StringBuilder("Cannot navigate to step '");
        WorkflowStep.getId();
        new StringBuilder(..).append(WorkflowStep.getId(..));
        new StringBuilder(..).append("': ");
        new StringBuilder(..).append(PaywallViewModelImpl.validateStep(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.e(StringBuilder.toString(..));
        return;
      L_42:
        workflowNavigator.getCurrentStep();
        if (if-eqz(WorkflowNavigator.getCurrentStep(..))) goto L_4e;
        WorkflowNavigator.getCurrentStep(..).getId();
      L_4c:
      L_4e:
      L_50:
        workflowNavigator.triggerAction(StringBuilder.toString(..), "': ");
        if (if-nez(WorkflowNavigator.triggerAction(..))) goto L_5e;
        Logger.INSTANCE.e("triggerAction returned null after peekTriggerStep succeeded — this is a bug");
        return;
      L_5e:
        PaywallViewModelImpl.buildStateFromStep$default(Logger.INSTANCE, WorkflowNavigator.triggerAction(..), currentWorkflow, currentWorkflowUiConfig, currentWorkflowOfferings, currentWorkflowPresentedOfferingContext, WorkflowStep.getId(..), NavigationDirection.FORWARD, 0, 128, 0);
        Logger.INSTANCE.trackWorkflowStepNavigation(WorkflowNavigator.getCurrentStep(..), WorkflowNavigator.triggerAction(..), PaywallViewModelImpl$WorkflowStepEntryReason.FORWARD);
        return;
    }

    public void invalidateCustomerInfoCache() {
        purchases.invalidateVirtualCurrenciesCache();
        return;
    }

    public void notifyUrlOpened(String p0) {
        p0.getClass();
        PaywallViewModelImpl.getListener();
        if (if-eqz(PaywallViewModelImpl.getListener(..))) goto L_c;
        PaywallViewModelImpl.getListener(..).onUrlOpened(p0);
      L_c:
        return;
    }

    public void notifyWebCheckoutOpened() {
        PaywallViewModelImpl.getListener();
        if (if-eqz(PaywallViewModelImpl.getListener(..))) goto L_9;
        PaywallViewModelImpl.getListener(..).onWebCheckoutOpened();
      L_9:
        return;
    }

    public void onPaywallDismissed() {
        if (if-eqz(shouldReloadStateOnNextPresentation)) goto L_e;
        PaywallViewModelImpl.cancelStateUpdate();
        _state.setValue(PaywallState$Loading.INSTANCE);
      L_e:
        return;
    }

    public void onPaywallPresented() {
        if (if-nez(shouldReloadStateOnNextPresentation)) goto L_5;
        return;
      L_5:
        shouldReloadStateOnNextPresentation = 0;
        PaywallViewModelImpl.updateState();
        return;
    }

    public void onTransitionComplete(int p0) {
        _workflowState.getValue();
        if (if-nez(zt5.getValue(..))) goto L_c;
      L_c:
        zt5.getValue(..).getPendingTransition();
        if (if-eqz(WorkflowPaywallUiState.getPendingTransition(..))) goto L_26;
        WorkflowPendingTransition.getId();
        if (if-ne(WorkflowPendingTransition.getId(..), p0)) goto L_26;
        WorkflowPaywallUiState.copy$default(zt5.getValue(..), 0, 0, 0, 3, 0);
        _workflowState.setValue(WorkflowPaywallUiState.copy$default(..));
      L_26:
        return;
    }

    public void preloadExitOffering() {
        exitOfferData.withPreloadRequested();
        PaywallViewModelImpl.resolveIfNeeded(PaywallViewModelImpl$ExitOfferData.withPreloadRequested(..));
        exitOfferData = PaywallViewModelImpl.resolveIfNeeded(..);
        return;
    }

    public void purchaseSelectedPackage(Activity p0) {
        if (if-nez(p0)) goto L_a;
        Logger.INSTANCE.e("Activity is null, not initiating package purchase");
        return;
      L_a:
        fp6.a(Logger.INSTANCE);
        new PaywallViewModelImpl$purchaseSelectedPackage$1(Logger.INSTANCE, "Activity is null, not initiating package purchase", 0);
        BuildersKt.d(fp6.a(..), 0, 0, new PaywallViewModelImpl$purchaseSelectedPackage$1(..), 3);
        return;
    }

    public void refreshStateIfColorsChanged(fl0 p0, boolean p1) {
        p0.getClass();
        if (if-eq(isDarkMode, p1)) goto L_9;
        isDarkMode = p1;
      L_9:
        _colorScheme.getValue();
        Intrinsics.c(MutableStateFlow.getValue(..), p0);
        if (if-nez(Intrinsics.c(..))) goto L_25;
        _colorScheme.setValue(p0);
        if (if-eqz(workflowNavigator)) goto L_22;
        PaywallViewModelImpl.rebuildWorkflowStepStates();
        return;
      L_22:
        PaywallViewModelImpl.updateState();
      L_25:
        return;
    }

    public void refreshStateIfLocaleChanged() {
        PaywallViewModelImpl.getCurrentLocaleList();
        _lastLocaleList.getValue();
        Intrinsics.c(MutableStateFlow.getValue(..), PaywallViewModelImpl.getCurrentLocaleList(..));
        if (if-nez(Intrinsics.c(..))) goto L_53;
        _lastLocaleList.setValue(PaywallViewModelImpl.getCurrentLocaleList(..));
        _state.getValue();
        if (if-eqz(v2)) goto L_50;
        PaywallViewModelImpl.toFrameworkLocaleList(PaywallViewModelImpl.getCurrentLocaleList(..));
        PaywallState$Loaded$Components.update$default(MutableStateFlow.getValue(..), PaywallViewModelImpl.toFrameworkLocaleList(..), 0, 0, 6, 0);
        workflowStepStateCache.values();
        Map.values(..).iterator();
      L_3b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_53;
        Iterable.iterator(..).next();
        PaywallState$Loaded$Components.update$default(Iterator.next(..), PaywallViewModelImpl.toFrameworkLocaleList(..), 0, 0, 6, 0);
      L_50:
        Iterable.iterator(..).updateState();
      L_53:
        return;
    }

    public void restorePurchases() {
        fp6.a(this);
        new PaywallViewModelImpl$restorePurchases$1(this, 0);
        BuildersKt.d(fp6.a(..), 0, 0, new PaywallViewModelImpl$restorePurchases$1(..), 3);
        return;
    }

    public void selectPackage(TemplateConfiguration$PackageInfo p0) {
        p0.getClass();
        _state.getValue();
        if (if-eqz(v0)) goto L_15;
        MutableStateFlow.getValue(..).selectPackage(p0);
        return;
      L_15:
        new StringBuilder("Unexpected state trying to select package: ");
        new StringBuilder(..).append(MutableStateFlow.getValue(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.e(StringBuilder.toString(..));
        return;
    }

    public final void startWorkflowPresentationFromResult$revenuecatui_defaultsRelease(PublishedWorkflow p0, Offerings p1, PresentedOfferingContext p2, UiConfig p3) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        PaywallViewModelImpl.cancelStateUpdate();
        PaywallViewModelImpl.startWorkflowPresentation(p0, p3, p1, p2);
        return;
    }

    public void trackComponentInteraction(PaywallComponentInteractionData p0) {
        p0.getClass();
        if (if-nez(paywallPresentationData)) goto L_18;
        if (if-eqz(currentWorkflow)) goto L_10;
        if (if-nez(currentWorkflowStepTracksPaywallEvents)) goto L_10;
        return;
      L_10:
        Logger.INSTANCE.e("Paywall event data is null, not tracking paywall component interaction");
        return;
      L_18:
        UUID.randomUUID();
        UUID.randomUUID(..).getClass();
        new Date();
        new PaywallEvent$CreationData(UUID.randomUUID(..), new Date(..));
        new PaywallEvent(new PaywallEvent$CreationData(..), paywallPresentationData, PaywallEventType.COMPONENT_INTERACTION, "Paywall event data is null, not tracking paywall component interaction");
        purchases.track(new PaywallEvent(..));
        return;
    }

    public void trackExitOffer(ExitOfferType p0, String p1) {
        p0.getClass();
        p1.getClass();
        if (if-nez(paywallPresentationData)) goto L_14;
        Logger.INSTANCE.e("Paywall event data is null, not tracking exit offer event");
        return;
      L_14:
        PaywallEvent$Data.copy$default("Paywall event data is null, not tracking exit offer event", 0, 0, 0, 0, 0, 0, 0, p0, p1, 0, 0, 0, 0, 0, 0);
        UUID.randomUUID();
        UUID.randomUUID(..).getClass();
        new Date();
        new PaywallEvent$CreationData(UUID.randomUUID(..), new Date(..));
        new PaywallEvent(new PaywallEvent$CreationData(..), PaywallEvent$Data.copy$default(..), PaywallEventType.EXIT_OFFER, 0, 8, 0);
        purchases.track(new PaywallEvent(..));
        return;
    }

    public void trackPaywallImpressionIfNeeded() {
        if (if-eqz(shouldReloadStateOnNextPresentation)) goto L_5;
      L_5:
        if (if-eqz(currentWorkflow)) goto L_b;
      L_b:
      L_c:
        if (if-eqz(0)) goto L_16;
        if (if-nez(currentWorkflowStepTracksPaywallEvents)) goto L_16;
        paywallPresentationData = 0;
        return;
      L_16:
        PaywallViewModelImpl.computePresentationFingerprint();
        if (if-nez(PaywallViewModelImpl.computePresentationFingerprint(..))) goto L_1d;
      L_1d:
        if (if-eqz(paywallPresentationData)) goto L_26;
        PaywallViewModelImpl.presentationFingerprint(paywallPresentationData);
      L_26:
      L_27:
        Intrinsics.c(0, PaywallViewModelImpl.computePresentationFingerprint(..));
        if (if-eqz(Intrinsics.c(..))) goto L_34;
        PaywallViewModelImpl.withCurrentWorkflowMetadata(paywallPresentationData);
        paywallPresentationData = PaywallViewModelImpl.withCurrentWorkflowMetadata(..);
        return;
      L_34:
        if (if-eqz(paywallPresentationData)) goto L_3f;
        if (if-nez(PaywallViewModelImpl.withCurrentWorkflowMetadata(..))) goto L_3d;
        PaywallViewModelImpl.track(PaywallEventType.CLOSE);
      L_3d:
        paywallPresentationData = 0;
      L_3f:
        PaywallViewModelImpl.createEventData();
        if (if-nez(PaywallViewModelImpl.createEventData(..))) goto L_46;
      L_45:
        return;
      L_46:
        paywallPresentationData = PaywallViewModelImpl.createEventData(..);
        PaywallViewModelImpl.track(PaywallEventType.IMPRESSION);
        return;
    }

    public final void updateOptions(PaywallOptions p0) {
        p0.getClass();
        options.hashCode();
        p0.hashCode();
        if (if-eq(PaywallOptions.hashCode(..), PaywallOptions.hashCode(..))) goto L_11;
      L_11:
      L_12:
        options = p0;
        if (if-eqz(0)) goto L_19;
        PaywallViewModelImpl.updateState();
      L_19:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.ProductChangeCalculator
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class ProductChangeCalculator {
    public static final int $stable = 0;
    public static final ProductChangeCalculator$Companion Companion = null;
    private static final int MONTHS_IN_HALF_YEAR = 6;
    private static final int MONTHS_IN_QUARTER = 3;
    private static final int MONTHS_IN_YEAR = 12;
    private static final long SANDBOX_HALF_YEAR_MINUTES = 15L;
    private static final long SANDBOX_MONTHLY_MINUTES = 5L;
    private static final long SANDBOX_QUARTER_MINUTES = 10L;
    private static final long SANDBOX_YEARLY_MINUTES = 30L;
    private final PurchasesType purchases;

    static <clinit>() {
        new ProductChangeCalculator$Companion(0);
        Companion = new ProductChangeCalculator$Companion(..);
        $stable = 8;
        return;
    }

    public ProductChangeCalculator(PurchasesType p0) {
        p0.getClass();
        new Object();
        purchases = p0;
        return;
    }

    public static final Object access$calculateProductChange(ProductChangeCalculator p0, SubscriptionInfo p1, Package p2, ProductChangeConfig p3, nv0 p4) {
        p0.calculateProductChange(p1, p2, p3, p4);
        return ProductChangeCalculator.calculateProductChange(..);
    }

    private final Object calculateProductChange(SubscriptionInfo p0, Package p1, ProductChangeConfig p2, nv0 p3) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new ProductChangeCalculator$calculateProductChange$1(this, p3);
      L_18:
        if (if-eqz(label)) goto L_47;
        if (if-ne(label, 1)) goto L_41;
        b.b(result);
      L_41:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_47:
        b.b(L$3);
        L$0.getProductIdentifier();
        L$0.getProductPlanIdentifier();
        L$1.getProduct();
        ProductChangeCalculator.Companion.subscriptionIdentifiers$revenuecatui_defaultsRelease(Package.getProduct(..));
        Intrinsics.c(SubscriptionInfo.getProductIdentifier(..), d);
        if (if-eqz(Intrinsics.c(..))) goto L_7f;
        new StringBuilder("Same product (");
        new StringBuilder(..).append(d);
        new StringBuilder(..).append("), Google handles base plan change automatically");
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        return 0;
      L_7f:
        L$0 = StringBuilder.toString(..);
        L$1 = "), Google handles base plan change automatically";
        L$2 = L$2;
        L$3 = SubscriptionInfo.getProductIdentifier(..);
        L$4 = d;
        label = 1;
        purchases.awaitGetProduct(SubscriptionInfo.getProductIdentifier(..), SubscriptionInfo.getProductPlanIdentifier(..), result);
        if (if-ne(PurchasesType.awaitGetProduct(..), CoroutineSingletons.d)) goto L_94;
        return CoroutineSingletons.d;
      L_94:
      L_96:
        StringBuilder.toString(..).isSandbox();
        if (if-eqz(PurchasesType.awaitGetProduct(..))) goto L_a4;
        ProductChangeCalculator.Companion.getNormalizedPrice$revenuecatui_defaultsRelease(PurchasesType.awaitGetProduct(..), SubscriptionInfo.isSandbox(..));
      L_a4:
        Package.getProduct();
        ProductChangeCalculator.Companion.getNormalizedPrice$revenuecatui_defaultsRelease(Package.getProduct(..), SubscriptionInfo.isSandbox(..));
        if (if-eqz(ProductChangeCalculator$Companion.getNormalizedPrice$revenuecatui_defaultsRelease(..))) goto L_ee;
        if (if-eqz(ProductChangeCalculator$Companion.getNormalizedPrice$revenuecatui_defaultsRelease(..))) goto L_ee;
        Long.longValue();
        Long.longValue();
        if (if-lez(Long.longValue(..))) goto L_ee;
        g.m("Detected upgrade: ", SubscriptionInfo.getProductIdentifier(..), " -> ", d, " (old: ");
        g.m(..).append(ProductChangeCalculator$Companion.getNormalizedPrice$revenuecatui_defaultsRelease(..));
        g.m(..).append(", new: ");
        g.m(..).append(ProductChangeCalculator$Companion.getNormalizedPrice$revenuecatui_defaultsRelease(..));
        g.m(..).append(", sandbox: ");
        g.m(..).append(SubscriptionInfo.isSandbox(..));
        g.m(..).append(41);
        g.m(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        L$2.getUpgradeReplacementMode();
      L_ee:
        g.m("Detected downgrade: ", SubscriptionInfo.getProductIdentifier(..), " -> ", ProductChangeConfig.getUpgradeReplacementMode(..), " (old: ");
        g.m(..).append(ProductChangeCalculator$Companion.getNormalizedPrice$revenuecatui_defaultsRelease(..));
        g.m(..).append(", new: ");
        g.m(..).append(ProductChangeCalculator$Companion.getNormalizedPrice$revenuecatui_defaultsRelease(..));
        g.m(..).append(", sandbox: ");
        g.m(..).append(SubscriptionInfo.isSandbox(..));
        g.m(..).append(41);
        g.m(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        L$2.getDowngradeReplacementMode();
      L_113:
        new ProductChangeInfo(SubscriptionInfo.getProductIdentifier(..), ProductChangeConfig.getDowngradeReplacementMode(..));
        return new ProductChangeInfo(..);
    }

    public final Object calculateProductChangeInfo(Package p0, ProductChangeConfig p1, nv0 p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new ProductChangeCalculator$calculateProductChangeInfo$1(this, p2);
      L_18:
        if (if-eqz(label)) goto L_47;
        if (if-eq(label, 1)) goto L_35;
        if (if-ne(label, 2)) goto L_2f;
        b.b(result);
      L_2f:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_35:
        b.b(result);
      L_47:
        b.b(result);
        L$1.getProduct();
        Package.getProduct(..).getType();
        if (if-eq(StoreProduct.getType(..), ProductType.SUBS)) goto L_57;
        return 0;
      L_57:
        L$0 = L$0;
        L$1 = L$1;
        L$2 = L$2;
        label = 1;
        PurchasesType.awaitCustomerInfo$default(purchases, 0, new ProductChangeCalculator$calculateProductChangeInfo$1(..), 1, 0);
        if (if-ne(PurchasesType.awaitCustomerInfo$default(..), CoroutineSingletons.d)) goto L_68;
      L_68:
        CustomerInfo.getSubscriptionsByProductIdentifier();
        Map.values();
        Map.values(..).iterator();
      L_78:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_94;
        Iterable.iterator(..).next();
        Iterator.next(..).isActive();
        if (if-eqz(SubscriptionInfo.isActive(..))) goto L_78;
        Iterator.next(..).getStore();
        if (if-ne(SubscriptionInfo.getStore(..), Store.PLAY_STORE)) goto L_78;
      L_94:
      L_95:
        if (if-eqz(0)) goto L_ab;
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        label = 2;
        L$0.calculateProductChange(0, L$1, L$2, new ProductChangeCalculator$calculateProductChangeInfo$1(..));
        if (if-ne(ProductChangeCalculator.calculateProductChange(..), CoroutineSingletons.d)) goto L_a8;
      L_a7:
        return CoroutineSingletons.d;
      L_a8:
        return ProductChangeCalculator.calculateProductChange(..);
      L_ab:
        return 0;
      L_ac:
        new StringBuilder("Error determining product change info: ");
        L$0.getMessage();
        new StringBuilder(..).append(PurchasesException.getMessage(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.e(StringBuilder.toString(..));
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.ProductChangeInfo
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class ProductChangeInfo {
    public static final int $stable = 8;
    private final String oldProductId;
    private final StoreReplacementMode replacementMode;

    public ProductChangeInfo(String p0, StoreReplacementMode p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        oldProductId = p0;
        replacementMode = p1;
        return;
    }

    public static ProductChangeInfo copy$default(ProductChangeInfo p0, String p1, StoreReplacementMode p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(oldProductId, replacementMode);
        return ProductChangeInfo.copy(..);
    }

    public final String component1() {
        return oldProductId;
    }

    public final StoreReplacementMode component2() {
        return replacementMode;
    }

    public final ProductChangeInfo copy(String p0, StoreReplacementMode p1) {
        p0.getClass();
        p1.getClass();
        new ProductChangeInfo(p0, p1);
        return new ProductChangeInfo(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(oldProductId, oldProductId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(replacementMode, replacementMode);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getOldProductId() {
        return oldProductId;
    }

    public final StoreReplacementMode getReplacementMode() {
        return replacementMode;
    }

    public int hashCode() {
        oldProductId.hashCode();
        replacementMode.hashCode();
        return StoreReplacementMode.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ProductChangeInfo(oldProductId=");
        new StringBuilder(..).append(oldProductId);
        new StringBuilder(..).append(", replacementMode=");
        new StringBuilder(..).append(replacementMode);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PurchasesImpl
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PurchasesImpl {
    public static final int $stable = 8;
    private final Purchases purchases;

    public PurchasesImpl() {
        new PurchasesImpl(0, 1, 0);
        return;
    }

    public PurchasesImpl(Purchases p0) {
        p0.getClass();
        new Object();
        purchases = p0;
        return;
    }

    public PurchasesImpl(Purchases p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_a;
        Purchases.Companion.getSharedInstance();
      L_a:
        new PurchasesImpl(Purchases$Companion.getSharedInstance(..));
        return;
    }

    public Object awaitCreateSupportTicket(String p0, String p1, nv0 p2) {
        CoroutinesExtensionsKt.awaitCreateSupportTicket(purchases, p0, p1, p2);
        return CoroutinesExtensionsKt.awaitCreateSupportTicket(..);
    }

    public Object awaitCustomerCenterConfigData(nv0 p0) {
        CoroutinesExtensionsKt.awaitCustomerCenterConfigData(purchases, p0);
        return CoroutinesExtensionsKt.awaitCustomerCenterConfigData(..);
    }

    public Object awaitCustomerInfo(CacheFetchPolicy p0, nv0 p1) {
        CoroutinesExtensionsKt.awaitCustomerInfo(purchases, p0, p1);
        return CoroutinesExtensionsKt.awaitCustomerInfo(..);
    }

    public Object awaitGetProduct(String p0, String p1, nv0 p2) {
        if (if-eqz(v0)) goto L_14;
        if (if-eqz(v3)) goto L_14;
        label = label;
      L_12:
      L_14:
        new PurchasesImpl$awaitGetProduct$1(this, p2);
      L_1a:
        if (if-eqz(label)) goto L_35;
        if (if-ne(label, 1)) goto L_2f;
        b.b(result);
      L_2f:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_35:
        b.b(result);
        a.c(p0);
        L$0 = L$0;
        label = 1;
        CoroutinesExtensionsCommonKt.awaitGetProducts$default(purchases, a.c(..), 0, p2, 2, 0);
        if (if-ne(CoroutinesExtensionsCommonKt.awaitGetProducts$default(..), CoroutineSingletons.d)) goto L_4d;
        return CoroutineSingletons.d;
      L_4d:
        if (if-nez(L$0)) goto L_58;
        CollectionsKt.firstOrNull(CoroutinesExtensionsCommonKt.awaitGetProducts$default(..));
        return CollectionsKt.firstOrNull(..);
      L_58:
        Iterable.iterator();
      L_5c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_7c;
        Iterable.iterator(..).next();
        GoogleStoreProductKt.getGoogleProduct(Iterator.next(..));
        if (if-eqz(GoogleStoreProductKt.getGoogleProduct(..))) goto L_74;
        GoogleStoreProduct.getBasePlanId();
      L_74:
      L_75:
        Intrinsics.c(0, L$0);
        if (if-eqz(Intrinsics.c(..))) goto L_5c;
      L_7c:
        return Iterator.next(..);
    }

    public Object awaitGetUiConfig(nv0 p0) {
        purchases.awaitGetUiConfig(p0);
        return Purchases.awaitGetUiConfig(..);
    }

    public Object awaitGetVirtualCurrencies(nv0 p0) {
        CoroutinesExtensionsKt.awaitGetVirtualCurrencies(purchases, p0);
        return CoroutinesExtensionsKt.awaitGetVirtualCurrencies(..);
    }

    public Object awaitGetWorkflow(String p0, nv0 p1) {
        purchases.awaitGetWorkflow(p0, p1);
        return Purchases.awaitGetWorkflow(..);
    }

    public Object awaitOfferings(nv0 p0) {
        CoroutinesExtensionsCommonKt.awaitOfferings(purchases, p0);
        return CoroutinesExtensionsCommonKt.awaitOfferings(..);
    }

    public Object awaitPurchase(PurchaseParams$Builder p0, nv0 p1) {
        p0.build();
        CoroutinesExtensionsCommonKt.awaitPurchase(purchases, PurchaseParams$Builder.build(..), p1);
        return CoroutinesExtensionsCommonKt.awaitPurchase(..);
    }

    public Object awaitRestore(nv0 p0) {
        CoroutinesExtensionsCommonKt.awaitRestore(purchases, p0);
        return CoroutinesExtensionsCommonKt.awaitRestore(..);
    }

    public Object awaitSyncPurchases(nv0 p0) {
        CoroutinesExtensionsKt.awaitSyncPurchases(purchases, p0);
        return CoroutinesExtensionsKt.awaitSyncPurchases(..);
    }

    public String getAppUserID() {
        purchases.getAppUserID();
        return Purchases.getAppUserID(..);
    }

    public CustomerCenterListener getCustomerCenterListener() {
        purchases.getCustomerCenterListener();
        return Purchases.getCustomerCenterListener(..);
    }

    public String getPreferredUILocaleOverride() {
        purchases.getPreferredUILocaleOverride();
        return Purchases.getPreferredUILocaleOverride(..);
    }

    public PurchasesAreCompletedBy getPurchasesAreCompletedBy() {
        purchases.getPurchasesAreCompletedBy();
        return Purchases.getPurchasesAreCompletedBy(..);
    }

    public String getStorefrontCountryCode() {
        purchases.getStorefrontCountryCode();
        return Purchases.getStorefrontCountryCode(..);
    }

    public void invalidateVirtualCurrenciesCache() {
        purchases.invalidateVirtualCurrenciesCache();
        return;
    }

    public Object resolveWorkflow(String p0, nv0 p1) {
        purchases.resolveWorkflow(p0, p1);
        return Purchases.resolveWorkflow(..);
    }

    public void track(FeatureEvent p0) {
        p0.getClass();
        purchases.track(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PurchasesType
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public abstract class PurchasesType {
    public static Object awaitCustomerInfo$default(PurchasesType p0, CacheFetchPolicy p1, nv0 p2, int p3, Object p4) {
        if (if-nez(p4)) goto L_11;
        if (if-eqz(p3)) goto L_c;
        CacheFetchPolicy.Companion.default();
      L_c:
        p0.awaitCustomerInfo(CacheFetchPolicy$Companion.default(..), p2);
        return PurchasesType.awaitCustomerInfo(..);
      L_11:
        ts3.m("Super calls with default arguments not supported in this target, function: awaitCustomerInfo");
        return 0;
    }

    public abstract Object awaitCreateSupportTicket(String p0, String p1, nv0 p2) {
        // native or abstract
    }

    public abstract Object awaitCustomerCenterConfigData(nv0 p0) {
        // native or abstract
    }

    public abstract Object awaitCustomerInfo(CacheFetchPolicy p0, nv0 p1) {
        // native or abstract
    }

    public abstract Object awaitGetProduct(String p0, String p1, nv0 p2) {
        // native or abstract
    }

    public abstract Object awaitGetUiConfig(nv0 p0) {
        // native or abstract
    }

    public abstract Object awaitGetVirtualCurrencies(nv0 p0) {
        // native or abstract
    }

    public abstract Object awaitGetWorkflow(String p0, nv0 p1) {
        // native or abstract
    }

    public abstract Object awaitOfferings(nv0 p0) {
        // native or abstract
    }

    public abstract Object awaitPurchase(PurchaseParams$Builder p0, nv0 p1) {
        // native or abstract
    }

    public abstract Object awaitRestore(nv0 p0) {
        // native or abstract
    }

    public abstract Object awaitSyncPurchases(nv0 p0) {
        // native or abstract
    }

    public abstract String getAppUserID() {
        // native or abstract
    }

    public abstract CustomerCenterListener getCustomerCenterListener() {
        // native or abstract
    }

    public abstract String getPreferredUILocaleOverride() {
        // native or abstract
    }

    public abstract PurchasesAreCompletedBy getPurchasesAreCompletedBy() {
        // native or abstract
    }

    public abstract String getStorefrontCountryCode() {
        // native or abstract
    }

    public abstract void invalidateVirtualCurrenciesCache() {
        // native or abstract
    }

    public abstract Object resolveWorkflow(String p0, nv0 p1) {
        // native or abstract
    }

    public abstract void track(FeatureEvent p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.WorkflowPaywallUiState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class WorkflowPaywallUiState {
    public static final int $stable;
    private final String currentStepId;
    private final WorkflowPendingTransition pendingTransition;
    private final Map stepStates;

    public WorkflowPaywallUiState(String p0, Map p1, WorkflowPendingTransition p2) {
        p0.getClass();
        p1.getClass();
        new Object();
        currentStepId = p0;
        stepStates = p1;
        pendingTransition = p2;
        return;
    }

    public WorkflowPaywallUiState(String p0, Map p1, WorkflowPendingTransition p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        new WorkflowPaywallUiState(p0, p1, 0);
        return;
    }

    public static WorkflowPaywallUiState copy$default(WorkflowPaywallUiState p0, String p1, Map p2, WorkflowPendingTransition p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(currentStepId, stepStates, pendingTransition);
        return WorkflowPaywallUiState.copy(..);
    }

    public final String component1() {
        return currentStepId;
    }

    public final Map component2() {
        return stepStates;
    }

    public final WorkflowPendingTransition component3() {
        return pendingTransition;
    }

    public final WorkflowPaywallUiState copy(String p0, Map p1, WorkflowPendingTransition p2) {
        p0.getClass();
        p1.getClass();
        new WorkflowPaywallUiState(p0, p1, p2);
        return new WorkflowPaywallUiState(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(currentStepId, currentStepId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(stepStates, stepStates);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(pendingTransition, pendingTransition);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final String getCurrentStepId() {
        return currentStepId;
    }

    public final WorkflowPendingTransition getPendingTransition() {
        return pendingTransition;
    }

    public final Map getStepStates() {
        return stepStates;
    }

    public int hashCode() {
        currentStepId.hashCode();
        xp5.h(stepStates, String.hashCode(..), 31);
        if (if-nez(pendingTransition)) goto L_15;
      L_15:
        0.hashCode();
      L_19:
        return xp5.h(..);
    }

    public String toString() {
        new StringBuilder("WorkflowPaywallUiState(currentStepId=");
        new StringBuilder(..).append(currentStepId);
        new StringBuilder(..).append(", stepStates=");
        new StringBuilder(..).append(stepStates);
        new StringBuilder(..).append(", pendingTransition=");
        new StringBuilder(..).append(pendingTransition);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.WorkflowPendingTransition
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class WorkflowPendingTransition {
    public static final int $stable;
    private final NavigationDirection direction;
    private final String fromStepId;
    private final int id;

    public WorkflowPendingTransition(String p0, NavigationDirection p1, int p2) {
        p0.getClass();
        p1.getClass();
        new Object();
        fromStepId = p0;
        direction = p1;
        id = p2;
        return;
    }

    public static WorkflowPendingTransition copy$default(WorkflowPendingTransition p0, String p1, NavigationDirection p2, int p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(fromStepId, direction, id);
        return WorkflowPendingTransition.copy(..);
    }

    public final String component1() {
        return fromStepId;
    }

    public final NavigationDirection component2() {
        return direction;
    }

    public final int component3() {
        return id;
    }

    public final WorkflowPendingTransition copy(String p0, NavigationDirection p1, int p2) {
        p0.getClass();
        p1.getClass();
        new WorkflowPendingTransition(p0, p1, p2);
        return new WorkflowPendingTransition(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(fromStepId, fromStepId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(direction, direction)) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(id, id)) goto L_25;
        return 0;
      L_25:
        return 1;
    }

    public final NavigationDirection getDirection() {
        return direction;
    }

    public final String getFromStepId() {
        return fromStepId;
    }

    public final int getId() {
        return id;
    }

    public int hashCode() {
        fromStepId.hashCode();
        direction.hashCode();
        Integer.hashCode(id);
        return Integer.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WorkflowPendingTransition(fromStepId=");
        new StringBuilder(..).append(fromStepId);
        new StringBuilder(..).append(", direction=");
        new StringBuilder(..).append(direction);
        new StringBuilder(..).append(", id=");
        db0.l(new StringBuilder(..), id, 41);
        return db0.l(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallState$Error
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallState$Error {
    public static final int $stable;
    private final String errorMessage;

    public PaywallState$Error(String p0) {
        p0.getClass();
        new Object();
        errorMessage = p0;
        new StringBuilder("Paywall transitioned to error state: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        Logger.INSTANCE.e(StringBuilder.toString(..));
        return;
    }

    public static PaywallState$Error copy$default(PaywallState$Error p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(errorMessage);
        return PaywallState$Error.copy(..);
    }

    public final String component1() {
        return errorMessage;
    }

    public final PaywallState$Error copy(String p0) {
        p0.getClass();
        new PaywallState$Error(p0);
        return new PaywallState$Error(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(errorMessage, errorMessage);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getErrorMessage() {
        return errorMessage;
    }

    public int hashCode() {
        errorMessage.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Error(errorMessage=");
        sx2.r(new StringBuilder(..), errorMessage, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallState$Loaded
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public abstract class PaywallState$Loaded {
    public abstract Offering getOffering() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallState$Loaded$Components
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallState$Loaded$Components {
    public static final int $stable;
    private final y63 availableStorefrontCountryLocalesByLanguage$delegate;
    private final BackgroundStyles background;
    private final uy3 clickScopedActionInProgress$delegate;
    private final zt5 currencyLocale$delegate;
    private final Map customVariables;
    private final Function0 dateProvider;
    private final Map defaultCustomVariables;
    private final uy3 defaultPackageInfo$delegate;
    private int footerHeightPx;
    private final ComponentStyle header;
    private int headerHeightPx;
    private final String initialSelectedPackageOutsideTabs;
    private final String initialSelectedPackageUniqueId;
    private final zt5 locale$delegate;
    private final uy3 localeId$delegate;
    private final NonEmptySet locales;
    private final boolean mainStackHasHeroImage;
    private final Map mergedCustomVariables;
    private final zt5 mostExpensivePricePerMonthMicros$delegate;
    private final Offering offering;
    private final PaywallState$Loaded$Components$AvailablePackages packages;
    private final Set packagesOutsideTabsUniqueIds;
    private final PurchasesType purchases;
    private final zt5 selectedOfferEligibility$delegate;
    private final wp5 selectedPackageByTab;
    private final zt5 selectedPackageInfo$delegate;
    private final uy3 selectedPackageUniqueId$delegate;
    private final zx3 selectedTabIndex$delegate;
    private final SimpleSheetState sheet;
    private final boolean showPricesWithDecimals;
    private final ComponentStyle stack;
    private final PaywallStateStore stateStore;
    private final ComponentStyle stickyFooter;
    private final String storefrontCountryCode;
    private final Map tabsByUniqueId;
    private final UiConfig$VariableConfig variableConfig;
    private final VariableDataProvider variableDataProvider;
    private final zt5 viewModelActionInProgress;
    private final String visibleFallbackForHiddenDefaultOutsideTabs;

    public PaywallState$Loaded$Components(ComponentStyle p0, ComponentStyle p1, ComponentStyle p2, BackgroundStyles p3, boolean p4, boolean p5, UiConfig$VariableConfig p6, VariableDataProvider p7, Offering p8, NonEmptySet p9, String p10, Function0 p11, PaywallState$Loaded$Components$AvailablePackages p12, Map p13, Map p14, wh3 p15, Integer p16, SimpleSheetState p17, PurchasesType p18, PaywallStateStore p19, zt5 p20) {
        p0.getClass();
        p3.getClass();
        p6.getClass();
        p7.getClass();
        p8.getClass();
        p9.getClass();
        p11.getClass();
        p12.getClass();
        p13.getClass();
        p14.getClass();
        p15.getClass();
        p17.getClass();
        p18.getClass();
        p19.getClass();
        p20.getClass();
        new Object();
        stack = p0;
        header = p1;
        stickyFooter = p2;
        background = p3;
        mainStackHasHeroImage = p4;
        showPricesWithDecimals = p5;
        variableConfig = p6;
        variableDataProvider = p7;
        offering = p8;
        locales = p9;
        storefrontCountryCode = p10;
        dateProvider = p11;
        packages = p12;
        customVariables = p13;
        defaultCustomVariables = p14;
        purchases = p18;
        stateStore = p19;
        viewModelActionInProgress = p20;
        c.j(p14, p13);
        mergedCustomVariables = c.j(..);
        p12.getPackagesOutsideTabs();
        Iterable.iterator();
      L_6c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_89;
        Iterable.iterator(..).next();
        Iterator.next(..).isSelectedByDefault();
        if (if-eqz(PaywallState$Loaded$Components$AvailablePackages$Info.isSelectedByDefault(..))) goto L_6c;
        PaywallStateKt.access$resolvesVisible(Iterator.next(..), mergedCustomVariables);
        if (if-eqz(PaywallStateKt.access$resolvesVisible(..))) goto L_6c;
      L_89:
      L_8a:
        if (if-eqz(0)) goto L_93;
        0.getUniqueId();
      L_93:
      L_94:
        initialSelectedPackageOutsideTabs = 0;
        packages.getPackagesOutsideTabs();
        if (if-eqz(PaywallState$Loaded$Components$AvailablePackages.getPackagesOutsideTabs(..))) goto L_a5;
        Collection.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_a5;
      L_a5:
        Iterable.iterator();
      L_a9:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_bc;
        Iterable.iterator(..).next();
        Iterator.next(..).isSelectedByDefault();
        if (if-eqz(PaywallState$Loaded$Components$AvailablePackages$Info.isSelectedByDefault(..))) goto L_a9;
      L_bc:
      L_bd:
        if (if-eqz(0)) goto L_e3;
        0.iterator();
      L_c3:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_d9;
        Iterable.iterator(..).next();
        PaywallStateKt.access$resolvesVisible(Iterator.next(..), mergedCustomVariables);
        if (if-eqz(PaywallStateKt.access$resolvesVisible(..))) goto L_c3;
      L_d9:
      L_da:
        if (if-eqz(0)) goto L_e3;
        0.getUniqueId();
      L_e3:
      L_e4:
        visibleFallbackForHiddenDefaultOutsideTabs = 0;
        packages.getPackagesOutsideTabs();
        new LinkedHashSet();
        Iterable.iterator();
      L_f5:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_109;
        Iterable.iterator(..).next();
        Iterator.next(..).getUniqueId();
        new LinkedHashSet(..).add(PaywallState$Loaded$Components$AvailablePackages$Info.getUniqueId(..));
      L_109:
        packagesOutsideTabsUniqueIds = new LinkedHashSet(..);
        new LinkedHashMap();
        packages.getPackagesByTab();
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_11e:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_162;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).intValue();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).iterator();
      L_13e:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_11e;
        Iterable.iterator(..).next();
        Iterator.next(..).getUniqueId();
        new LinkedHashMap(..).getOrDefault(PaywallState$Loaded$Components$AvailablePackages$Info.getUniqueId(..), EmptySet.d);
        Integer.valueOf(Number.intValue(..));
        oj5.g(Integer.valueOf(..), LinkedHashMap.getOrDefault(..));
        new LinkedHashMap(..).put(PaywallState$Loaded$Components$AvailablePackages$Info.getUniqueId(..), oj5.g(..));
      L_162:
        tabsByUniqueId = new LinkedHashMap(..);
        new Object(..).toLocaleId-8pYHj4M(p15);
        LocaleId.box-impl(PaywallState$Loaded$Components.toLocaleId-8pYHj4M(..));
        h.g(LocaleId.box-impl(..));
        localeId$delegate = h.g(..);
        new PaywallState$Loaded$Components$availableStorefrontCountryLocalesByLanguage$2(new Object(..));
        a.b(new PaywallState$Loaded$Components$availableStorefrontCountryLocalesByLanguage$2(..));
        availableStorefrontCountryLocalesByLanguage$delegate = a.b(..);
        new PaywallState$Loaded$Components$locale$2(new Object(..));
        h.e(new PaywallState$Loaded$Components$locale$2(..));
        locale$delegate = h.e(..);
        new PaywallState$Loaded$Components$currencyLocale$2(new Object(..));
        h.e(new PaywallState$Loaded$Components$currencyLocale$2(..));
        currencyLocale$delegate = h.e(..);
        h.f();
        packages.getPackagesByTab();
        Map.size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_1b6:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1de;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        PaywallStateKt.access$defaultSelection(Map$Entry.getValue(..), mergedCustomVariables);
        if (if-eqz(PaywallStateKt.access$defaultSelection(..))) goto L_1d9;
        PaywallState$Loaded$Components$AvailablePackages$Info.getUniqueId();
      L_1d9:
      L_1da:
        new LinkedHashMap(..).put(Map$Entry.getKey(..), 0);
      L_1de:
        h.f(..).putAll(new LinkedHashMap(..));
        selectedPackageByTab = h.f(..);
        if (if-eqz(p16)) goto L_1ea;
        p16.intValue();
      L_1ea:
      L_1eb:
        new tg4(0);
        selectedTabIndex$delegate = new tg4(..);
        if (if-nez(initialSelectedPackageOutsideTabs)) goto L_230;
        new Object(..).getSelectedTabIndex();
        Integer.valueOf(PaywallState$Loaded$Components.getSelectedTabIndex(..));
        h.f(..).get(Integer.valueOf(..));
        if (if-nez(wp5.get(..))) goto L_230;
        packages.getPackagesByTab();
        new Object(..).getSelectedTabIndex();
        Integer.valueOf(PaywallState$Loaded$Components.getSelectedTabIndex(..));
        Map.get(Integer.valueOf(..));
        if (if-eqz(Map.get(..))) goto L_22b;
        PaywallStateKt.access$defaultSelection(Map.get(..), mergedCustomVariables);
        if (if-eqz(PaywallStateKt.access$defaultSelection(..))) goto L_22b;
        PaywallState$Loaded$Components$AvailablePackages$Info.getUniqueId();
      L_22b:
      L_22c:
        if (if-nez(0)) goto L_230;
      L_230:
        initialSelectedPackageUniqueId = visibleFallbackForHiddenDefaultOutsideTabs;
        h.g(visibleFallbackForHiddenDefaultOutsideTabs);
        selectedPackageUniqueId$delegate = h.g(..);
        h.g(0);
        defaultPackageInfo$delegate = h.g(..);
        new PaywallState$Loaded$Components$selectedPackageInfo$2(new Object(..));
        h.e(new PaywallState$Loaded$Components$selectedPackageInfo$2(..));
        selectedPackageInfo$delegate = h.e(..);
        new PaywallState$Loaded$Components$selectedOfferEligibility$2(new Object(..));
        h.e(new PaywallState$Loaded$Components$selectedOfferEligibility$2(..));
        selectedOfferEligibility$delegate = h.e(..);
        new PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$2(new Object(..));
        h.e(new PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$2(..));
        mostExpensivePricePerMonthMicros$delegate = h.e(..);
        h.g(Boolean.FALSE);
        clickScopedActionInProgress$delegate = h.g(..);
        sheet = p17;
        return;
    }

    public PaywallState$Loaded$Components(ComponentStyle p0, ComponentStyle p1, ComponentStyle p2, BackgroundStyles p3, boolean p4, boolean p5, UiConfig$VariableConfig p6, VariableDataProvider p7, Offering p8, NonEmptySet p9, String p10, Function0 p11, PaywallState$Loaded$Components$AvailablePackages p12, Map p13, Map p14, wh3 p15, Integer p16, SimpleSheetState p17, PurchasesType p18, PaywallStateStore p19, zt5 p20, int p21, DefaultConstructorMarker p22) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(0)) goto L_16;
        c.c();
      L_16:
      L_18:
        if (if-eqz(c.c(..))) goto L_23;
        c.c();
      L_23:
      L_25:
        if (if-eqz(32768)) goto L_36;
        xl4.a.y();
      L_36:
      L_38:
        if (if-eqz(0x10000)) goto L_41;
      L_41:
      L_43:
        if (if-eqz(0x20000)) goto L_50;
        new SimpleSheetState();
      L_50:
      L_52:
        if (if-eqz(0x80000)) goto L_63;
        c.c();
        new PaywallStateStore(c.c(..));
      L_63:
      L_65:
        if (if-eqz(p21)) goto L_8f;
        h.g(Boolean.FALSE);
      L_72:
      L_8f:
      L_92:
        new PaywallState$Loaded$Components(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static final PaywallState$Loaded$Components$AvailablePackages$Info access$findPackageInfoByUniqueId(PaywallState$Loaded$Components p0, String p1) {
        p0.findPackageInfoByUniqueId(p1);
        return PaywallState$Loaded$Components.findPackageInfoByUniqueId(..);
    }

    public static final Map access$getAvailableStorefrontCountryLocalesByLanguage(PaywallState$Loaded$Components p0) {
        p0.getAvailableStorefrontCountryLocalesByLanguage();
        return PaywallState$Loaded$Components.getAvailableStorefrontCountryLocalesByLanguage(..);
    }

    public static final PaywallState$Loaded$Components$SelectedPackageInfo access$getDefaultPackageInfo(PaywallState$Loaded$Components p0) {
        p0.getDefaultPackageInfo();
        return PaywallState$Loaded$Components.getDefaultPackageInfo(..);
    }

    public static final String access$getLocaleId-uqtKvyA(PaywallState$Loaded$Components p0) {
        p0.getLocaleId-uqtKvyA();
        return PaywallState$Loaded$Components.getLocaleId-uqtKvyA(..);
    }

    public static final PaywallState$Loaded$Components$AvailablePackages access$getPackages$p(PaywallState$Loaded$Components p0) {
        return packages;
    }

    public static final String access$getSelectedPackageUniqueId(PaywallState$Loaded$Components p0) {
        p0.getSelectedPackageUniqueId();
        return PaywallState$Loaded$Components.getSelectedPackageUniqueId(..);
    }

    public static final String access$getStorefrontCountryCode$p(PaywallState$Loaded$Components p0) {
        return storefrontCountryCode;
    }

    public static final Long access$mostExpensivePricePerMonthMicros(PaywallState$Loaded$Components p0, List p1) {
        p0.mostExpensivePricePerMonthMicros(p1);
        return PaywallState$Loaded$Components.mostExpensivePricePerMonthMicros(..);
    }

    private final PaywallState$Loaded$Components$AvailablePackages$Info findPackageInfoByUniqueId(String p0) {
        packages.getPackagesOutsideTabs();
        Iterable.iterator();
      L_a:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_23;
        Iterable.iterator(..).next();
        Iterator.next(..).getUniqueId();
        Intrinsics.c(PaywallState$Loaded$Components$AvailablePackages$Info.getUniqueId(..), p0);
        if (if-eqz(Intrinsics.c(..))) goto L_a;
      L_23:
      L_24:
        if (if-nez(0)) goto L_57;
        packages.getPackagesByTab();
        Map.values();
        ok0.q(Map.values(..));
        ok0.q(..).iterator();
      L_3c:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_54;
        ArrayList.iterator(..).next();
        Iterator.next(..).getUniqueId();
        Intrinsics.c(PaywallState$Loaded$Components$AvailablePackages$Info.getUniqueId(..), p0);
        if (if-eqz(Intrinsics.c(..))) goto L_3c;
      L_54:
        return Iterator.next(..);
      L_57:
        return Intrinsics.c(..);
    }

    private final Map getAvailableStorefrontCountryLocalesByLanguage() {
        y63.getValue();
        return y63.getValue(..);
    }

    private final PaywallState$Loaded$Components$SelectedPackageInfo getDefaultPackageInfo() {
        defaultPackageInfo$delegate.getValue();
        return zt5.getValue(..);
    }

    private final String getLocaleId-uqtKvyA() {
        localeId$delegate.getValue();
        zt5.getValue(..).unbox-impl();
        return LocaleId.unbox-impl(..);
    }

    private final String getSelectedPackageUniqueId() {
        selectedPackageUniqueId$delegate.getValue();
        return zt5.getValue(..);
    }

    private final Long mostExpensivePricePerMonthMicros(List p0) {
        CollectionsKt.F(p0);
        a.q(CollectionsKt.F(..), PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$4.INSTANCE);
        a.r(a.q(..), PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$5.INSTANCE);
        a.r(..).iterator();
        hv1.iterator(..).hasNext();
        if (if-nez(gv1.hasNext(..))) goto L_1f;
      L_1f:
        hv1.iterator(..).next();
        hv1.iterator(..).hasNext();
        if (if-nez(gv1.hasNext(..))) goto L_2a;
      L_2a:
        gv1.next(..).getAmountMicros();
      L_31:
        hv1.iterator(..).next();
        gv1.next(..).getAmountMicros();
        if (if-gez(v6)) goto L_42;
      L_42:
        hv1.iterator(..).hasNext();
        if (if-nez(gv1.hasNext(..))) goto L_31;
      L_48:
        if (if-eqz(gv1.next(..))) goto L_55;
        gv1.next(..).getAmountMicros();
        Long.valueOf(Price.getAmountMicros(..), gv1.next(..));
        return Long.valueOf(..);
      L_55:
        return 0;
    }

    private final void setClickScopedActionInProgress(boolean p0) {
        Boolean.valueOf(p0);
        clickScopedActionInProgress$delegate.setValue(Boolean.valueOf(..));
        return;
    }

    private final void setDefaultPackageInfo(PaywallState$Loaded$Components$SelectedPackageInfo p0) {
        defaultPackageInfo$delegate.setValue(p0);
        return;
    }

    private final void setLocaleId-_KYeFs0(String p0) {
        LocaleId.box-impl(p0);
        localeId$delegate.setValue(LocaleId.box-impl(..));
        return;
    }

    private final void setSelectedPackageUniqueId(String p0) {
        selectedPackageUniqueId$delegate.setValue(p0);
        return;
    }

    private final void setSelectedTabIndex(int p0) {
        selectedTabIndex$delegate.l(p0);
        return;
    }

    private final String toLocaleId-8pYHj4M(wh3 p0) {
        purchases.getPreferredUILocaleOverride();
        ok0.p(p0, 10);
        new ArrayList(ok0.p(..));
        d.iterator();
      L_17:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2f;
        List.iterator(..).next();
        LocalizationKt.toLocaleId(Iterator.next(..));
        LocaleId.box-impl(LocalizationKt.toLocaleId(..));
        new ArrayList(..).add(LocaleId.box-impl(..));
      L_2f:
        locales.getHead();
        CollectionsKt.b0(new ArrayList(..), NonEmptySet.getHead(..));
        if (if-eqz(PurchasesType.getPreferredUILocaleOverride(..))) goto L_58;
        LocaleHelpersKt.createLocaleFromString(PurchasesType.getPreferredUILocaleOverride(..));
        LocalizationKt.toComposeLocale(LocaleHelpersKt.createLocaleFromString(..));
        LocalizationKt.toLocaleId(LocalizationKt.toComposeLocale(..));
      L_4a:
        if (if-eqz(0)) goto L_58;
        LocaleId.box-impl(0);
        a.c(LocaleId.box-impl(..));
        CollectionsKt.Z(CollectionsKt.b0(..), a.c(..));
      L_58:
        CollectionsKt.Z(..).iterator();
      L_5c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_7d;
        Iterable.iterator(..).next();
        Iterator.next(..).unbox-impl();
        LocalizationKt.getBestMatch-64pKzr8(locales, LocaleId.unbox-impl(..));
        if (if-eqz(LocalizationKt.getBestMatch-64pKzr8(..))) goto L_79;
        LocaleId.box-impl(LocalizationKt.getBestMatch-64pKzr8(..));
      L_79:
      L_7a:
        if (if-nez(0)) goto L_7e;
      L_7d:
      L_7e:
        if (if-eqz(0)) goto L_85;
        0.unbox-impl();
        return LocaleId.unbox-impl(..);
      L_85:
        ag5.m("No element of the collection was transformed to a non-null value.");
        return 0;
    }

    public static void update$default(PaywallState$Loaded$Components p0, LocaleList p1, Integer p2, Boolean p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_b;
      L_b:
        if (if-eqz(p4)) goto L_10;
      L_10:
        p0.update(0, 0, 0);
        return;
    }

    public final Package defaultPackageForPackageRowAnalytics() {
        PaywallState$Loaded$Components.peekDefaultPackageUniqueIdAfterSheetDismiss();
        if (if-nez(PaywallState$Loaded$Components.peekDefaultPackageUniqueIdAfterSheetDismiss(..))) goto L_8;
        return 0;
      L_8:
        PaywallState$Loaded$Components.findPackageInfoByUniqueId(PaywallState$Loaded$Components.peekDefaultPackageUniqueIdAfterSheetDismiss(..));
        if (if-eqz(PaywallState$Loaded$Components.findPackageInfoByUniqueId(..))) goto L_13;
        PaywallState$Loaded$Components$AvailablePackages$Info.getPkg();
        return PaywallState$Loaded$Components$AvailablePackages$Info.getPkg(..);
      L_13:
        return 0;
    }

    public final boolean getActionInProgress() {
        zt5.getValue();
        zt5.getValue(..).booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_17;
        PaywallState$Loaded$Components.getClickScopedActionInProgress();
        if (if-eqz(PaywallState$Loaded$Components.getClickScopedActionInProgress(..))) goto L_15;
      L_15:
        return 0;
      L_17:
        return 1;
    }

    public final String getAppUserID() {
        purchases.getAppUserID();
        return PurchasesType.getAppUserID(..);
    }

    public final BackgroundStyles getBackground() {
        return background;
    }

    public final boolean getClickScopedActionInProgress() {
        clickScopedActionInProgress$delegate.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    public final vh3 getCurrencyLocale() {
        currencyLocale$delegate.getValue();
        return zt5.getValue(..);
    }

    public final Date getCurrentDate() {
        dateProvider.invoke();
        return Function0.invoke(..);
    }

    public final Map getCustomVariables() {
        return customVariables;
    }

    public final Map getDefaultCustomVariables() {
        return defaultCustomVariables;
    }

    public final int getFooterHeightPx() {
        return footerHeightPx;
    }

    public final ComponentStyle getHeader() {
        return header;
    }

    public final int getHeaderHeightPx() {
        return headerHeightPx;
    }

    public final vh3 getLocale() {
        locale$delegate.getValue();
        return zt5.getValue(..);
    }

    public final boolean getMainStackHasHeroImage() {
        return mainStackHasHeroImage;
    }

    public final Map getMergedCustomVariables() {
        return mergedCustomVariables;
    }

    public final Long getMostExpensivePricePerMonthMicros() {
        zt5.getValue();
        return zt5.getValue(..);
    }

    public Offering getOffering() {
        return offering;
    }

    public final OfferEligibility getSelectedOfferEligibility() {
        selectedOfferEligibility$delegate.getValue();
        return zt5.getValue(..);
    }

    public final PaywallState$Loaded$Components$SelectedPackageInfo getSelectedPackageInfo() {
        selectedPackageInfo$delegate.getValue();
        return zt5.getValue(..);
    }

    public final int getSelectedTabIndex() {
        selectedTabIndex$delegate.k();
        return tg4.k(..);
    }

    public final SimpleSheetState getSheet() {
        return sheet;
    }

    public final boolean getShowPricesWithDecimals() {
        return showPricesWithDecimals;
    }

    public final ComponentStyle getStack() {
        return stack;
    }

    public final PaywallStateStore getStateStore() {
        return stateStore;
    }

    public final ComponentStyle getStickyFooter() {
        return stickyFooter;
    }

    public final UiConfig$VariableConfig getVariableConfig() {
        return variableConfig;
    }

    public final VariableDataProvider getVariableDataProvider() {
        return variableDataProvider;
    }

    public final String peekDefaultPackageUniqueIdAfterSheetDismiss() {
        packages.getPackagesByTab();
        PaywallState$Loaded$Components.getSelectedTabIndex();
        Integer.valueOf(PaywallState$Loaded$Components.getSelectedTabIndex(..));
        Map.get(Integer.valueOf(..));
        if (if-eqz(Map.get(..))) goto L_26;
        PaywallStateKt.access$authoredDefaultIfVisible(Map.get(..), mergedCustomVariables);
        if (if-eqz(PaywallStateKt.access$authoredDefaultIfVisible(..))) goto L_26;
        PaywallState$Loaded$Components$AvailablePackages$Info.getUniqueId();
        if (if-nez(PaywallState$Loaded$Components$AvailablePackages$Info.getUniqueId(..))) goto L_25;
      L_25:
        return PaywallState$Loaded$Components$AvailablePackages$Info.getUniqueId(..);
      L_26:
        if (if-nez(initialSelectedPackageOutsideTabs)) goto L_52;
        PaywallState$Loaded$Components.getSelectedTabIndex();
        Integer.valueOf(PaywallState$Loaded$Components.getSelectedTabIndex(..));
        selectedPackageByTab.get(Integer.valueOf(..));
        if (if-nez(wp5.get(..))) goto L_52;
        if (if-eqz(Map.get(..))) goto L_4b;
        PaywallStateKt.access$firstVisible(Map.get(..), mergedCustomVariables);
        if (if-eqz(PaywallStateKt.access$firstVisible(..))) goto L_4b;
        PaywallState$Loaded$Components$AvailablePackages$Info.getUniqueId();
      L_4b:
      L_4c:
        if (if-nez(0)) goto L_51;
        return visibleFallbackForHiddenDefaultOutsideTabs;
      L_51:
        return 0;
      L_52:
        return mergedCustomVariables;
    }

    public final PaywallState$Loaded$Components$SelectedPackageInfo peekSelectedPackageInfoAfterSheetDismiss() {
        PaywallState$Loaded$Components.peekDefaultPackageUniqueIdAfterSheetDismiss();
        if (if-eqz(PaywallState$Loaded$Components.peekDefaultPackageUniqueIdAfterSheetDismiss(..))) goto L_c;
        PaywallState$Loaded$Components.findPackageInfoByUniqueId(PaywallState$Loaded$Components.peekDefaultPackageUniqueIdAfterSheetDismiss(..));
      L_c:
      L_d:
        if (if-eqz(PaywallState$Loaded$Components.peekDefaultPackageUniqueIdAfterSheetDismiss(..))) goto L_2a;
        if (if-eqz(0)) goto L_2a;
        0.getPkg();
        0.getResolvedOffer();
        0.getResolvedOffer();
        0.getPkg();
        PackageExtensionsKt.calculateOfferEligibility(PaywallState$Loaded$Components$AvailablePackages$Info.getResolvedOffer(..), PaywallState$Loaded$Components$AvailablePackages$Info.getPkg(..));
        new PaywallState$Loaded$Components$SelectedPackageInfo(PaywallState$Loaded$Components$AvailablePackages$Info.getPkg(..), PaywallState$Loaded$Components$AvailablePackages$Info.getResolvedOffer(..), PaywallState$Loaded$Components.peekDefaultPackageUniqueIdAfterSheetDismiss(..), PackageExtensionsKt.calculateOfferEligibility(..));
      L_2a:
        return new PaywallState$Loaded$Components$SelectedPackageInfo(..);
    }

    public final void resetToDefaultPackage() {
        PaywallState$Loaded$Components.peekDefaultPackageUniqueIdAfterSheetDismiss();
        PaywallState$Loaded$Components.setSelectedPackageUniqueId(PaywallState$Loaded$Components.peekDefaultPackageUniqueIdAfterSheetDismiss(..));
        return;
    }

    public final void setDefaultPackage$revenuecatui_defaultsRelease(PaywallState$Loaded$Components$SelectedPackageInfo p0) {
        p0.getClass();
        PaywallState$Loaded$Components.getDefaultPackageInfo();
        if (if-nez(PaywallState$Loaded$Components.getDefaultPackageInfo(..))) goto L_c;
        PaywallState$Loaded$Components.setDefaultPackageInfo(p0);
      L_c:
        return;
    }

    public final void setFooterHeightPx$revenuecatui_defaultsRelease(int p0) {
        footerHeightPx = p0;
        return;
    }

    public final void setHeaderHeightPx$revenuecatui_defaultsRelease(int p0) {
        headerHeightPx = p0;
        return;
    }

    public final void update(LocaleList p0, Integer p1, Boolean p2) {
        if (if-eqz(p0)) goto L_65;
        p0.toLanguageTags();
        LocaleList.toLanguageTags(..).getClass();
        StringsKt.V(LocaleList.toLanguageTags(..), Object.getClass(..), 0, 6);
        StringsKt.V(..).size();
        new ArrayList(List.size(..));
        StringsKt.V(..).size();
      L_25:
        if (if-ge(0, Collection.size(..))) goto L_3b;
        StringsKt.V(..).get(0);
        StringsKt.h0(List.get(..));
        StringsKt.h0(..).toString();
        new ArrayList(..).add(Object.toString(..));
      L_3b:
        new ArrayList(..).size();
        new ArrayList(ArrayList.size(..));
        new ArrayList(..).size();
      L_48:
        if (if-ge(0, ArrayList.size(..))) goto L_5b;
        new ArrayList(..).get(0);
        new vh3(ArrayList.get(..));
        new ArrayList(..).add(new vh3(..));
      L_5b:
        new wh3(new ArrayList(..));
        PaywallState$Loaded$Components.toLocaleId-8pYHj4M(new wh3(..));
        PaywallState$Loaded$Components.setLocaleId-_KYeFs0(PaywallState$Loaded$Components.toLocaleId-8pYHj4M(..));
      L_65:
        if (if-eqz(p1)) goto L_d2;
        p1.intValue();
        PaywallState$Loaded$Components.setSelectedTabIndex(Integer.intValue(..));
        PaywallState$Loaded$Components.getSelectedPackageUniqueId();
        if (if-eqz(PaywallState$Loaded$Components.getSelectedPackageUniqueId(..))) goto L_83;
        PaywallState$Loaded$Components.getSelectedPackageUniqueId();
        CollectionsKt.H(PaywallState$Loaded$Components.getSelectedPackageUniqueId(..), packagesOutsideTabsUniqueIds);
        if (if-eqz(CollectionsKt.H(..))) goto L_83;
      L_83:
        selectedPackageByTab.get(p1);
        if (if-nez(wp5.get(..))) goto L_cf;
        if (if-nez(initialSelectedPackageOutsideTabs)) goto L_cf;
        packages.getPackagesByTab();
        Map.get(p1);
        if (if-eqz(Map.get(..))) goto L_ca;
        PaywallStateKt.access$defaultSelection(Map.get(..), mergedCustomVariables);
        if (if-eqz(PaywallStateKt.access$defaultSelection(..))) goto L_ca;
        PaywallState$Loaded$Components$AvailablePackages$Info.isSelectedByDefault();
        if (if-nez(PaywallState$Loaded$Components$AvailablePackages$Info.isSelectedByDefault(..))) goto L_c5;
        new StringBuilder("Could not find a visible default package for tab ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append(". Using the first visible package instead.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
      L_c5:
        PaywallState$Loaded$Components$AvailablePackages$Info.getUniqueId();
      L_ca:
      L_cb:
        if (if-nez(0)) goto L_cf;
      L_cf:
        PaywallState$Loaded$Components.setSelectedPackageUniqueId(visibleFallbackForHiddenDefaultOutsideTabs);
      L_d2:
        if (if-eqz(p2)) goto L_db;
        p2.booleanValue();
        PaywallState$Loaded$Components.setClickScopedActionInProgress(Boolean.booleanValue(..));
      L_db:
        return;
    }

    public final void update(String p0) {
        p0.getClass();
        PaywallState$Loaded$Components.setSelectedPackageUniqueId(p0);
        PaywallState$Loaded$Components.getSelectedTabIndex();
        tabsByUniqueId.get(p0);
        if (if-eqz(Map.get(..))) goto L_28;
        Integer.valueOf(PaywallState$Loaded$Components.getSelectedTabIndex(..));
        Map.get(..).contains(Integer.valueOf(..));
        if (if-ne(Set.contains(..), 1)) goto L_28;
        Integer.valueOf(PaywallState$Loaded$Components.getSelectedTabIndex(..));
        selectedPackageByTab.put(Integer.valueOf(..), p0);
      L_28:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallState$Loaded$Components$AvailablePackages
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallState$Loaded$Components$AvailablePackages {
    public static final int $stable = 8;
    private final Map packagesByTab;
    private final List packagesOutsideTabs;

    public PaywallState$Loaded$Components$AvailablePackages(List p0, Map p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        packagesOutsideTabs = p0;
        packagesByTab = p1;
        return;
    }

    public static PaywallState$Loaded$Components$AvailablePackages copy$default(PaywallState$Loaded$Components$AvailablePackages p0, List p1, Map p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(packagesOutsideTabs, packagesByTab);
        return PaywallState$Loaded$Components$AvailablePackages.copy(..);
    }

    public final List component1() {
        return packagesOutsideTabs;
    }

    public final Map component2() {
        return packagesByTab;
    }

    public final PaywallState$Loaded$Components$AvailablePackages copy(List p0, Map p1) {
        p0.getClass();
        p1.getClass();
        new PaywallState$Loaded$Components$AvailablePackages(p0, p1);
        return new PaywallState$Loaded$Components$AvailablePackages(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(packagesOutsideTabs, packagesOutsideTabs);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(packagesByTab, packagesByTab);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final boolean getHasAnyPackages() {
        packagesOutsideTabs.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_13;
        packagesByTab.isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_11;
      L_11:
        return 0;
      L_13:
        return 1;
    }

    public final Map getPackagesByTab() {
        return packagesByTab;
    }

    public final List getPackagesOutsideTabs() {
        return packagesOutsideTabs;
    }

    public int hashCode() {
        packagesOutsideTabs.hashCode();
        packagesByTab.hashCode();
        return Object.hashCode(..);
    }

    public final PaywallState$Loaded$Components$AvailablePackages merge(PaywallState$Loaded$Components$AvailablePackages p0) {
        if (if-eqz(p0)) goto L_8;
      L_8:
      L_9:
        if (if-nez(0)) goto L_d;
      L_d:
        CollectionsKt.Z(EmptyList.d, packagesOutsideTabs);
        packagesByTab.isEmpty();
        if (if-eqz(Map.isEmpty(..))) goto L_25;
        if (if-eqz(p0)) goto L_1d;
      L_1d:
        if (if-nez(packagesByTab)) goto L_24;
        c.c();
      L_24:
      L_25:
        new PaywallState$Loaded$Components$AvailablePackages(CollectionsKt.Z(..), packagesByTab);
        return new PaywallState$Loaded$Components$AvailablePackages(..);
    }

    public String toString() {
        new StringBuilder("AvailablePackages(packagesOutsideTabs=");
        new StringBuilder(..).append(packagesOutsideTabs);
        new StringBuilder(..).append(", packagesByTab=");
        xp5.o(new StringBuilder(..), packagesByTab, 41);
        return xp5.o(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallState$Loaded$Components$AvailablePackages$Info
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallState$Loaded$Components$AvailablePackages$Info {
    public static final int $stable = 8;
    private final boolean isSelectedByDefault;
    private final OfferEligibility offerEligibility;
    private final Package pkg;
    private final ResolvedOffer resolvedOffer;
    private final String uniqueId;
    private final List visibilityOverrides;
    private final boolean visible;

    public PaywallState$Loaded$Components$AvailablePackages$Info(Package p0, boolean p1, ResolvedOffer p2, boolean p3, List p4, OfferEligibility p5) {
        p0.getClass();
        p4.getClass();
        new Object();
        pkg = p0;
        isSelectedByDefault = p1;
        resolvedOffer = p2;
        visible = p3;
        visibilityOverrides = p4;
        offerEligibility = p5;
        if (if-eqz(p1)) goto L_1d;
      L_1d:
      L_1e:
        if (if-eqz(0)) goto L_2a;
        0.getOption();
        if (if-eqz(ResolvedOffer$ConfiguredOffer.getOption(..))) goto L_2a;
        SubscriptionOption.getId();
      L_2a:
        if (if-eqz(SubscriptionOption.getId(..))) goto L_45;
        new StringBuilder();
        p0.getIdentifier();
        new StringBuilder(..).append(Package.getIdentifier(..));
        new StringBuilder(..).append(58);
        new StringBuilder(..).append(SubscriptionOption.getId(..));
        new StringBuilder(..).toString();
      L_45:
        StringBuilder.toString(..).getIdentifier();
      L_49:
        uniqueId = Package.getIdentifier(..);
        return;
    }

    public PaywallState$Loaded$Components$AvailablePackages$Info(Package p0, boolean p1, ResolvedOffer p2, boolean p3, List p4, OfferEligibility p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        if (if-eqz(p7)) goto L_11;
      L_11:
        if (if-eqz(p6)) goto L_16;
      L_16:
        new PaywallState$Loaded$Components$AvailablePackages$Info(p0, p1, 0, 1, EmptyList.d, 0);
        return;
    }

    public static PaywallState$Loaded$Components$AvailablePackages$Info copy$default(PaywallState$Loaded$Components$AvailablePackages$Info p0, Package p1, boolean p2, ResolvedOffer p3, boolean p4, List p5, OfferEligibility p6, int p7, Object p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p8)) goto L_c;
      L_c:
        if (if-eqz(p8)) goto L_12;
      L_12:
        if (if-eqz(p8)) goto L_18;
      L_18:
        if (if-eqz(p8)) goto L_1e;
      L_1e:
        if (if-eqz(p7)) goto L_24;
      L_24:
        p0.copy(pkg, isSelectedByDefault, resolvedOffer, visible, visibilityOverrides, offerEligibility);
        return PaywallState$Loaded$Components$AvailablePackages$Info.copy(..);
    }

    public final Package component1() {
        return pkg;
    }

    public final boolean component2() {
        return isSelectedByDefault;
    }

    public final ResolvedOffer component3() {
        return resolvedOffer;
    }

    public final boolean component4() {
        return visible;
    }

    public final List component5() {
        return visibilityOverrides;
    }

    public final OfferEligibility component6() {
        return offerEligibility;
    }

    public final PaywallState$Loaded$Components$AvailablePackages$Info copy(Package p0, boolean p1, ResolvedOffer p2, boolean p3, List p4, OfferEligibility p5) {
        p0.getClass();
        p4.getClass();
        new PaywallState$Loaded$Components$AvailablePackages$Info(p0, p1, p2, p3, p4, p5);
        return new PaywallState$Loaded$Components$AvailablePackages$Info(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(pkg, pkg);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(isSelectedByDefault, isSelectedByDefault)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(resolvedOffer, resolvedOffer);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        if (if-eq(visible, visible)) goto L_30;
        return 0;
      L_30:
        Intrinsics.c(visibilityOverrides, visibilityOverrides);
        if (if-nez(Intrinsics.c(..))) goto L_3b;
        return 0;
      L_3b:
        Intrinsics.c(offerEligibility, offerEligibility);
        if (if-nez(Intrinsics.c(..))) goto L_46;
        return 0;
      L_46:
        return 1;
    }

    public final OfferEligibility getOfferEligibility() {
        return offerEligibility;
    }

    public final Package getPkg() {
        return pkg;
    }

    public final ResolvedOffer getResolvedOffer() {
        return resolvedOffer;
    }

    public final String getUniqueId() {
        return uniqueId;
    }

    public final List getVisibilityOverrides() {
        return visibilityOverrides;
    }

    public final boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        pkg.hashCode();
        xp5.e(Package.hashCode(..), 31, isSelectedByDefault);
        if (if-nez(resolvedOffer)) goto L_16;
      L_16:
        0.hashCode();
      L_1a:
        xp5.e(xp5.e(..), 31, visible);
        xp5.d(xp5.e(..), 31, visibilityOverrides);
        if (if-nez(offerEligibility)) goto L_2d;
      L_2d:
        offerEligibility.hashCode();
      L_31:
        return xp5.d(..);
    }

    public final boolean isSelectedByDefault() {
        return isSelectedByDefault;
    }

    public String toString() {
        new StringBuilder("Info(pkg=");
        new StringBuilder(..).append(pkg);
        new StringBuilder(..).append(", isSelectedByDefault=");
        new StringBuilder(..).append(isSelectedByDefault);
        new StringBuilder(..).append(", resolvedOffer=");
        new StringBuilder(..).append(resolvedOffer);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", visibilityOverrides=");
        new StringBuilder(..).append(visibilityOverrides);
        new StringBuilder(..).append(", offerEligibility=");
        new StringBuilder(..).append(offerEligibility);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallState$Loaded$Components$SelectedPackageInfo
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallState$Loaded$Components$SelectedPackageInfo {
    public static final int $stable = 8;
    private final OfferEligibility offerEligibility;
    private final Package rcPackage;
    private final ResolvedOffer resolvedOffer;
    private final String uniqueId;

    public PaywallState$Loaded$Components$SelectedPackageInfo(Package p0, ResolvedOffer p1, String p2, OfferEligibility p3) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        rcPackage = p0;
        resolvedOffer = p1;
        uniqueId = p2;
        offerEligibility = p3;
        return;
    }

    public PaywallState$Loaded$Components$SelectedPackageInfo(Package p0, ResolvedOffer p1, String p2, OfferEligibility p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        new PaywallState$Loaded$Components$SelectedPackageInfo(p0, 0, p2, p3);
        return;
    }

    public static PaywallState$Loaded$Components$SelectedPackageInfo copy$default(PaywallState$Loaded$Components$SelectedPackageInfo p0, Package p1, ResolvedOffer p2, String p3, OfferEligibility p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(rcPackage, resolvedOffer, uniqueId, offerEligibility);
        return PaywallState$Loaded$Components$SelectedPackageInfo.copy(..);
    }

    public final Package component1() {
        return rcPackage;
    }

    public final ResolvedOffer component2() {
        return resolvedOffer;
    }

    public final String component3() {
        return uniqueId;
    }

    public final OfferEligibility component4() {
        return offerEligibility;
    }

    public final PaywallState$Loaded$Components$SelectedPackageInfo copy(Package p0, ResolvedOffer p1, String p2, OfferEligibility p3) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        new PaywallState$Loaded$Components$SelectedPackageInfo(p0, p1, p2, p3);
        return new PaywallState$Loaded$Components$SelectedPackageInfo(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(rcPackage, rcPackage);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(resolvedOffer, resolvedOffer);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(uniqueId, uniqueId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(offerEligibility, offerEligibility);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        return 1;
    }

    public final OfferEligibility getOfferEligibility() {
        return offerEligibility;
    }

    public final Package getRcPackage() {
        return rcPackage;
    }

    public final ResolvedOffer getResolvedOffer() {
        return resolvedOffer;
    }

    public final String getUniqueId() {
        return uniqueId;
    }

    public int hashCode() {
        rcPackage.hashCode();
        if (if-nez(resolvedOffer)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        xp5.f(Package.hashCode(..), uniqueId, 31);
        offerEligibility.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("SelectedPackageInfo(rcPackage=");
        new StringBuilder(..).append(rcPackage);
        new StringBuilder(..).append(", resolvedOffer=");
        new StringBuilder(..).append(resolvedOffer);
        new StringBuilder(..).append(", uniqueId=");
        new StringBuilder(..).append(uniqueId);
        new StringBuilder(..).append(", offerEligibility=");
        new StringBuilder(..).append(offerEligibility);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallState$Loaded$Components$availableStorefrontCountryLocalesByLanguage$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallState$Loaded$Components$availableStorefrontCountryLocalesByLanguage$2 extends Lambda {
    final PaywallState$Loaded$Components this$0;

    public PaywallState$Loaded$Components$availableStorefrontCountryLocalesByLanguage$2(PaywallState$Loaded$Components p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PaywallState$Loaded$Components$availableStorefrontCountryLocalesByLanguage$2.invoke();
        return PaywallState$Loaded$Components$availableStorefrontCountryLocalesByLanguage$2.invoke(..);
    }

    public final Map invoke() {
        PaywallState$Loaded$Components.access$getStorefrontCountryCode$p(this$0);
        PaywallStateKt.getAvailableStorefrontCountryLocalesByLanguage$default(PaywallState$Loaded$Components.access$getStorefrontCountryCode$p(..), 0, 2, 0);
        return PaywallStateKt.getAvailableStorefrontCountryLocalesByLanguage$default(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallState$Loaded$Components$currencyLocale$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallState$Loaded$Components$currencyLocale$2 extends Lambda {
    final PaywallState$Loaded$Components this$0;

    public PaywallState$Loaded$Components$currencyLocale$2(PaywallState$Loaded$Components p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PaywallState$Loaded$Components$currencyLocale$2.invoke();
        return PaywallState$Loaded$Components$currencyLocale$2.invoke(..);
    }

    public final vh3 invoke() {
        PaywallState$Loaded$Components.access$getStorefrontCountryCode$p(this$0);
        if (if-eqz(PaywallState$Loaded$Components.access$getStorefrontCountryCode$p(..))) goto L_76;
        StringsKt.N(PaywallState$Loaded$Components.access$getStorefrontCountryCode$p(..));
        if (if-eqz(StringsKt.N(..))) goto L_f;
      L_f:
        this$0.getLocale();
        a.getLanguage();
        Locale.getLanguage(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        PaywallState$Loaded$Components.access$getAvailableStorefrontCountryLocalesByLanguage(this$0);
        Map.get(String.toLowerCase(..));
        if (if-nez(Map.get(..))) goto L_6e;
        PaywallState$Loaded$Components.access$getAvailableStorefrontCountryLocalesByLanguage(this$0);
        Map.values();
        CollectionsKt.O(Map.values(..));
        if (if-nez(CollectionsKt.O(..))) goto L_6e;
        new Locale$Builder();
        this$0.getLocale();
        LocalizationKt.toJavaLocale(PaywallState$Loaded$Components.getLocale(..));
        new Locale$Builder(..).setLocale(LocalizationKt.toJavaLocale(..));
        PaywallState$Loaded$Components.access$getStorefrontCountryCode$p(this$0);
        String.toUpperCase(Locale.ROOT);
        String.toUpperCase(..).getClass();
        Locale$Builder.setLocale(..).setRegion(String.toUpperCase(..));
        Locale$Builder.setRegion(..).build();
      L_6e:
        Locale$Builder.build(..).getClass();
        LocalizationKt.toComposeLocale(Locale$Builder.build(..));
        return LocalizationKt.toComposeLocale(..);
      L_76:
        this$0.getLocale();
        return PaywallState$Loaded$Components.getLocale(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallState$Loaded$Components$locale$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallState$Loaded$Components$locale$2 extends Lambda {
    final PaywallState$Loaded$Components this$0;

    public PaywallState$Loaded$Components$locale$2(PaywallState$Loaded$Components p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PaywallState$Loaded$Components$locale$2.invoke();
        return PaywallState$Loaded$Components$locale$2.invoke(..);
    }

    public final vh3 invoke() {
        PaywallState$Loaded$Components.access$getLocaleId-uqtKvyA(this$0);
        LocalizationKt.toComposeLocale-_KYeFs0(PaywallState$Loaded$Components.access$getLocaleId-uqtKvyA(..));
        return LocalizationKt.toComposeLocale-_KYeFs0(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$2 extends Lambda {
    final PaywallState$Loaded$Components this$0;

    public PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$2(PaywallState$Loaded$Components p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Long invoke() {
        PaywallState$Loaded$Components.access$getPackages$p(this$0);
        PaywallState$Loaded$Components$AvailablePackages.getPackagesOutsideTabs();
        PaywallState$Loaded$Components.access$getPackages$p(this$0);
        PaywallState$Loaded$Components$AvailablePackages.getPackagesByTab();
        this$0.getSelectedTabIndex();
        Integer.valueOf(PaywallState$Loaded$Components.getSelectedTabIndex(..));
        Map.get(Integer.valueOf(..));
        if (if-nez(Map.get(..))) goto L_28;
      L_28:
        CollectionsKt.Z(EmptyList.d, PaywallState$Loaded$Components$AvailablePackages.getPackagesOutsideTabs(..));
        PaywallState$Loaded$Components.access$mostExpensivePricePerMonthMicros(this$0, CollectionsKt.Z(..));
        return PaywallState$Loaded$Components.access$mostExpensivePricePerMonthMicros(..);
    }

    public Object invoke() {
        PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$2.invoke();
        return PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$4
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$4 extends Lambda {
    public static final PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$4 INSTANCE;

    static <clinit>() {
        new PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$4();
        INSTANCE = new PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$4(..);
        return;
    }

    public PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$4() {
        new Lambda(1);
        return;
    }

    public final StoreProduct invoke(PaywallState$Loaded$Components$AvailablePackages$Info p0) {
        p0.getClass();
        p0.getPkg();
        Package.getProduct();
        return Package.getProduct(..);
    }

    public Object invoke(Object p0) {
        PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$4.invoke(p0);
        return PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$4.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$5
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$5 extends Lambda {
    public static final PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$5 INSTANCE;

    static <clinit>() {
        new PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$5();
        INSTANCE = new PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$5(..);
        return;
    }

    public PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$5() {
        new Lambda(1);
        return;
    }

    public final Price invoke(StoreProduct p0) {
        p0.getClass();
        StoreProduct.pricePerMonth$default(p0, 0, 1, 0);
        return StoreProduct.pricePerMonth$default(..);
    }

    public Object invoke(Object p0) {
        PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$5.invoke(p0);
        return PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$5.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallState$Loaded$Components$selectedOfferEligibility$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallState$Loaded$Components$selectedOfferEligibility$2 extends Lambda {
    final PaywallState$Loaded$Components this$0;

    public PaywallState$Loaded$Components$selectedOfferEligibility$2(PaywallState$Loaded$Components p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final OfferEligibility invoke() {
        this$0.getSelectedPackageInfo();
        if (if-eqz(PaywallState$Loaded$Components.getSelectedPackageInfo(..))) goto L_10;
        PaywallState$Loaded$Components$SelectedPackageInfo.getOfferEligibility();
        if (if-nez(PaywallState$Loaded$Components$SelectedPackageInfo.getOfferEligibility(..))) goto L_f;
      L_f:
        return PaywallState$Loaded$Components$SelectedPackageInfo.getOfferEligibility(..);
      L_10:
        return OfferEligibility$Ineligible.INSTANCE;
    }

    public Object invoke() {
        PaywallState$Loaded$Components$selectedOfferEligibility$2.invoke();
        return PaywallState$Loaded$Components$selectedOfferEligibility$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallState$Loaded$Components$selectedPackageInfo$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallState$Loaded$Components$selectedPackageInfo$2 extends Lambda {
    final PaywallState$Loaded$Components this$0;

    public PaywallState$Loaded$Components$selectedPackageInfo$2(PaywallState$Loaded$Components p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final PaywallState$Loaded$Components$SelectedPackageInfo invoke() {
        PaywallState$Loaded$Components.access$getSelectedPackageUniqueId(this$0);
        if (if-eqz(PaywallState$Loaded$Components.access$getSelectedPackageUniqueId(..))) goto L_2a;
        PaywallState$Loaded$Components.access$findPackageInfoByUniqueId(this$0, PaywallState$Loaded$Components.access$getSelectedPackageUniqueId(..));
        if (if-eqz(PaywallState$Loaded$Components.access$findPackageInfoByUniqueId(..))) goto L_2a;
        PaywallState$Loaded$Components$AvailablePackages$Info.getPkg();
        PaywallState$Loaded$Components$AvailablePackages$Info.getResolvedOffer();
        PaywallState$Loaded$Components$AvailablePackages$Info.getResolvedOffer();
        PaywallState$Loaded$Components$AvailablePackages$Info.getPkg();
        PackageExtensionsKt.calculateOfferEligibility(PaywallState$Loaded$Components$AvailablePackages$Info.getResolvedOffer(..), PaywallState$Loaded$Components$AvailablePackages$Info.getPkg(..));
        new PaywallState$Loaded$Components$SelectedPackageInfo(PaywallState$Loaded$Components$AvailablePackages$Info.getPkg(..), PaywallState$Loaded$Components$AvailablePackages$Info.getResolvedOffer(..), PaywallState$Loaded$Components.access$getSelectedPackageUniqueId(..), PackageExtensionsKt.calculateOfferEligibility(..));
      L_2a:
        if (if-nez(new PaywallState$Loaded$Components$SelectedPackageInfo(..))) goto L_33;
        PaywallState$Loaded$Components.access$getDefaultPackageInfo(this$0);
        return PaywallState$Loaded$Components.access$getDefaultPackageInfo(..);
      L_33:
        return new PaywallState$Loaded$Components$SelectedPackageInfo(..);
    }

    public Object invoke() {
        PaywallState$Loaded$Components$selectedPackageInfo$2.invoke();
        return PaywallState$Loaded$Components$selectedPackageInfo$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallState$Loaded$Legacy
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallState$Loaded$Legacy {
    public static final int $stable;
    private final Offering offering;
    private final uy3 selectedPackage;
    private final boolean shouldDisplayDismissButton;
    private final TemplateConfiguration templateConfiguration;
    private final PaywallWarning validationWarning;

    public PaywallState$Loaded$Legacy(Offering p0, TemplateConfiguration p1, TemplateConfiguration$PackageInfo p2, boolean p3, PaywallWarning p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        h.g(p2);
        new PaywallState$Loaded$Legacy(p0, p1, h.g(..), p3, p4);
        return;
    }

    public PaywallState$Loaded$Legacy(Offering p0, TemplateConfiguration p1, TemplateConfiguration$PackageInfo p2, boolean p3, PaywallWarning p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p5)) goto L_5;
      L_5:
        new PaywallState$Loaded$Legacy(p0, p1, p2, p3, 0);
        return;
    }

    public PaywallState$Loaded$Legacy(Offering p0, TemplateConfiguration p1, uy3 p2, boolean p3, PaywallWarning p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        offering = p0;
        templateConfiguration = p1;
        selectedPackage = p2;
        shouldDisplayDismissButton = p3;
        validationWarning = p4;
        return;
    }

    public PaywallState$Loaded$Legacy(Offering p0, TemplateConfiguration p1, uy3 p2, boolean p3, PaywallWarning p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p5)) goto L_5;
      L_5:
        new PaywallState$Loaded$Legacy(p0, p1, p2, p3, 0);
        return;
    }

    public static PaywallState$Loaded$Legacy copy$default(PaywallState$Loaded$Legacy p0, Offering p1, TemplateConfiguration p2, uy3 p3, boolean p4, PaywallWarning p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_c;
      L_c:
        if (if-eqz(p7)) goto L_12;
      L_12:
        if (if-eqz(p7)) goto L_18;
      L_18:
        if (if-eqz(p6)) goto L_1e;
      L_1e:
        p0.copy(offering, templateConfiguration, selectedPackage, shouldDisplayDismissButton, validationWarning);
        return PaywallState$Loaded$Legacy.copy(..);
    }

    public final Offering component1() {
        return offering;
    }

    public final TemplateConfiguration component2() {
        return templateConfiguration;
    }

    public final uy3 component3() {
        return selectedPackage;
    }

    public final boolean component4() {
        return shouldDisplayDismissButton;
    }

    public final PaywallWarning component5() {
        return validationWarning;
    }

    public final PaywallState$Loaded$Legacy copy(Offering p0, TemplateConfiguration p1, uy3 p2, boolean p3, PaywallWarning p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new PaywallState$Loaded$Legacy(p0, p1, p2, p3, p4);
        return new PaywallState$Loaded$Legacy(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(offering, offering);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(templateConfiguration, templateConfiguration);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(selectedPackage, selectedPackage);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        if (if-eq(shouldDisplayDismissButton, shouldDisplayDismissButton)) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(validationWarning, validationWarning);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        return 1;
    }

    public Offering getOffering() {
        return offering;
    }

    public final uy3 getSelectedPackage() {
        return selectedPackage;
    }

    public final boolean getShouldDisplayDismissButton() {
        return shouldDisplayDismissButton;
    }

    public final TemplateConfiguration getTemplateConfiguration() {
        return templateConfiguration;
    }

    public final PaywallWarning getValidationWarning() {
        return validationWarning;
    }

    public int hashCode() {
        offering.hashCode();
        templateConfiguration.hashCode();
        selectedPackage.hashCode();
        xp5.e(Object.hashCode(..), 31, shouldDisplayDismissButton);
        if (if-nez(validationWarning)) goto L_25;
      L_25:
        0.hashCode();
      L_29:
        return xp5.e(..);
    }

    public final void selectPackage(TemplateConfiguration$PackageInfo p0) {
        p0.getClass();
        selectedPackage.setValue(p0);
        return;
    }

    public String toString() {
        new StringBuilder("Legacy(offering=");
        new StringBuilder(..).append(offering);
        new StringBuilder(..).append(", templateConfiguration=");
        new StringBuilder(..).append(templateConfiguration);
        new StringBuilder(..).append(", selectedPackage=");
        new StringBuilder(..).append(selectedPackage);
        new StringBuilder(..).append(", shouldDisplayDismissButton=");
        new StringBuilder(..).append(shouldDisplayDismissButton);
        new StringBuilder(..).append(", validationWarning=");
        new StringBuilder(..).append(validationWarning);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallState$Loading
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallState$Loading {
    public static final int $stable;
    public static final PaywallState$Loading INSTANCE;

    static <clinit>() {
        new PaywallState$Loading();
        INSTANCE = new PaywallState$Loading(..);
        return;
    }

    private PaywallState$Loading() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel$DefaultImpls
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallViewModel$DefaultImpls {
    public static void closePaywall$default(PaywallViewModel p0, PaywallResult p1, int p2, Object p3) {
        PaywallViewModel.closePaywall$default(p0, p1, p2, p3);
        return;
    }

    public static Object handlePackagePurchase$default(PaywallViewModel p0, Activity p1, Package p2, ResolvedOffer p3, nv0 p4, int p5, Object p6) {
        PaywallViewModel.handlePackagePurchase$default(p0, p1, p2, p3, p4, p5, p6);
        return PaywallViewModel.handlePackagePurchase$default(..);
    }

    public static void trackComponentInteraction(PaywallViewModel p0, PaywallComponentType p1, String p2, String p3, String p4) {
        p1.getClass();
        p3.getClass();
        PaywallViewModel.access$trackComponentInteraction$jd(p0, p1, p2, p3, p4);
        return;
    }

    public static void trackComponentInteraction$default(PaywallViewModel p0, PaywallComponentType p1, String p2, String p3, String p4, int p5, Object p6) {
        PaywallViewModel.trackComponentInteraction$default(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$ExitOfferData
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

abstract class PaywallViewModelImpl$ExitOfferData {
    public static PaywallViewModelImpl$ExitOfferData access$withPreloadRequested$jd(PaywallViewModelImpl$ExitOfferData p0) {
        p0.withPreloadRequested();
        return PaywallViewModelImpl$ExitOfferData.withPreloadRequested(..);
    }

    public abstract boolean getPreloadRequested() {
        // native or abstract
    }

    public PaywallViewModelImpl$ExitOfferData withPreloadRequested() {
        if (if-eqz(v0)) goto L_c;
        PaywallViewModelImpl$ExitOfferData$Loading.copy(1);
        return PaywallViewModelImpl$ExitOfferData$Loading.copy(..);
      L_c:
        if (if-eqz(v0)) goto L_17;
        PaywallViewModelImpl$ExitOfferData$Unavailable.copy(1);
        return PaywallViewModelImpl$ExitOfferData$Unavailable.copy(..);
      L_17:
        if (if-eqz(v0)) goto L_2b;
        PaywallViewModelImpl$ExitOfferData$Configured.copy$default(PaywallViewModelImpl$ExitOfferData$Unavailable.copy(..), 0, 0, 0, 1, 0, 23, 0);
        return PaywallViewModelImpl$ExitOfferData$Configured.copy$default(..);
      L_2b:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$ExitOfferData$Configured
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallViewModelImpl$ExitOfferData$Configured {
    public static final int $stable = 8;
    private final String offeringId;
    private final Offerings offerings;
    private final boolean preloadRequested;
    private final Offering preloadedOffering;
    private final String triggeringWorkflowStepId;

    public PaywallViewModelImpl$ExitOfferData$Configured(String p0, Offerings p1, String p2, boolean p3, Offering p4) {
        p0.getClass();
        p1.getClass();
        new Object();
        offeringId = p0;
        offerings = p1;
        triggeringWorkflowStepId = p2;
        preloadRequested = p3;
        preloadedOffering = p4;
        return;
    }

    public PaywallViewModelImpl$ExitOfferData$Configured(String p0, Offerings p1, String p2, boolean p3, Offering p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_b;
      L_b:
        if (if-eqz(p5)) goto L_10;
      L_10:
        new PaywallViewModelImpl$ExitOfferData$Configured(p0, p1, 0, 0, 0);
        return;
    }

    public static PaywallViewModelImpl$ExitOfferData$Configured copy$default(PaywallViewModelImpl$ExitOfferData$Configured p0, String p1, Offerings p2, String p3, boolean p4, Offering p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_c;
      L_c:
        if (if-eqz(p7)) goto L_12;
      L_12:
        if (if-eqz(p7)) goto L_18;
      L_18:
        if (if-eqz(p6)) goto L_1e;
      L_1e:
        p0.copy(offeringId, offerings, triggeringWorkflowStepId, preloadRequested, preloadedOffering);
        return PaywallViewModelImpl$ExitOfferData$Configured.copy(..);
    }

    public final String component1() {
        return offeringId;
    }

    public final Offerings component2() {
        return offerings;
    }

    public final String component3() {
        return triggeringWorkflowStepId;
    }

    public final boolean component4() {
        return preloadRequested;
    }

    public final Offering component5() {
        return preloadedOffering;
    }

    public final PaywallViewModelImpl$ExitOfferData$Configured copy(String p0, Offerings p1, String p2, boolean p3, Offering p4) {
        p0.getClass();
        p1.getClass();
        new PaywallViewModelImpl$ExitOfferData$Configured(p0, p1, p2, p3, p4);
        return new PaywallViewModelImpl$ExitOfferData$Configured(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(offeringId, offeringId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(offerings, offerings);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(triggeringWorkflowStepId, triggeringWorkflowStepId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        if (if-eq(preloadRequested, preloadRequested)) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(preloadedOffering, preloadedOffering);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        return 1;
    }

    public final String getOfferingId() {
        return offeringId;
    }

    public final Offerings getOfferings() {
        return offerings;
    }

    public boolean getPreloadRequested() {
        return preloadRequested;
    }

    public final Offering getPreloadedOffering() {
        return preloadedOffering;
    }

    public final String getTriggeringWorkflowStepId() {
        return triggeringWorkflowStepId;
    }

    public int hashCode() {
        offeringId.hashCode();
        offerings.hashCode();
        if (if-nez(triggeringWorkflowStepId)) goto L_18;
      L_18:
        0.hashCode();
      L_1c:
        xp5.e(Offerings.hashCode(..), 31, preloadRequested);
        if (if-nez(preloadedOffering)) goto L_29;
      L_29:
        preloadedOffering.hashCode();
      L_2d:
        return xp5.e(..);
    }

    public String toString() {
        new StringBuilder("Configured(offeringId=");
        new StringBuilder(..).append(offeringId);
        new StringBuilder(..).append(", offerings=");
        new StringBuilder(..).append(offerings);
        new StringBuilder(..).append(", triggeringWorkflowStepId=");
        new StringBuilder(..).append(triggeringWorkflowStepId);
        new StringBuilder(..).append(", preloadRequested=");
        new StringBuilder(..).append(preloadRequested);
        new StringBuilder(..).append(", preloadedOffering=");
        new StringBuilder(..).append(preloadedOffering);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$ExitOfferData$DefaultImpls
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallViewModelImpl$ExitOfferData$DefaultImpls {
    public static PaywallViewModelImpl$ExitOfferData withPreloadRequested(PaywallViewModelImpl$ExitOfferData p0) {
        PaywallViewModelImpl$ExitOfferData.access$withPreloadRequested$jd(p0);
        return PaywallViewModelImpl$ExitOfferData.access$withPreloadRequested$jd(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$ExitOfferData$Loading
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallViewModelImpl$ExitOfferData$Loading {
    public static final int $stable;
    private final boolean preloadRequested;

    public PaywallViewModelImpl$ExitOfferData$Loading() {
        new PaywallViewModelImpl$ExitOfferData$Loading(0, 1, 0);
        return;
    }

    public PaywallViewModelImpl$ExitOfferData$Loading(boolean p0) {
        new Object();
        preloadRequested = p0;
        return;
    }

    public PaywallViewModelImpl$ExitOfferData$Loading(boolean p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_5;
      L_5:
        new PaywallViewModelImpl$ExitOfferData$Loading(0);
        return;
    }

    public static PaywallViewModelImpl$ExitOfferData$Loading copy$default(PaywallViewModelImpl$ExitOfferData$Loading p0, boolean p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(preloadRequested);
        return PaywallViewModelImpl$ExitOfferData$Loading.copy(..);
    }

    public final boolean component1() {
        return preloadRequested;
    }

    public final PaywallViewModelImpl$ExitOfferData$Loading copy(boolean p0) {
        new PaywallViewModelImpl$ExitOfferData$Loading(p0);
        return new PaywallViewModelImpl$ExitOfferData$Loading(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(preloadRequested, preloadRequested)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public boolean getPreloadRequested() {
        return preloadRequested;
    }

    public int hashCode() {
        Boolean.hashCode(preloadRequested);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Loading(preloadRequested=");
        sx2.s(new StringBuilder(..), preloadRequested, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$ExitOfferData$Unavailable
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallViewModelImpl$ExitOfferData$Unavailable {
    public static final int $stable;
    private final boolean preloadRequested;

    public PaywallViewModelImpl$ExitOfferData$Unavailable() {
        new PaywallViewModelImpl$ExitOfferData$Unavailable(0, 1, 0);
        return;
    }

    public PaywallViewModelImpl$ExitOfferData$Unavailable(boolean p0) {
        new Object();
        preloadRequested = p0;
        return;
    }

    public PaywallViewModelImpl$ExitOfferData$Unavailable(boolean p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_5;
      L_5:
        new PaywallViewModelImpl$ExitOfferData$Unavailable(0);
        return;
    }

    public static PaywallViewModelImpl$ExitOfferData$Unavailable copy$default(PaywallViewModelImpl$ExitOfferData$Unavailable p0, boolean p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(preloadRequested);
        return PaywallViewModelImpl$ExitOfferData$Unavailable.copy(..);
    }

    public final boolean component1() {
        return preloadRequested;
    }

    public final PaywallViewModelImpl$ExitOfferData$Unavailable copy(boolean p0) {
        new PaywallViewModelImpl$ExitOfferData$Unavailable(p0);
        return new PaywallViewModelImpl$ExitOfferData$Unavailable(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(preloadRequested, preloadRequested)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public boolean getPreloadRequested() {
        return preloadRequested;
    }

    public int hashCode() {
        Boolean.hashCode(preloadRequested);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Unavailable(preloadRequested=");
        sx2.s(new StringBuilder(..), preloadRequested, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$PaywallPresentationFingerprint
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$PaywallPresentationFingerprint {
    private final boolean darkMode;
    private final String displayMode;
    private final String localeIdentifier;
    private final String paywallIdentifier;
    private final int paywallRevision;
    private final PresentedOfferingContext presentedOfferingContext;

    public PaywallViewModelImpl$PaywallPresentationFingerprint(String p0, PresentedOfferingContext p1, int p2, String p3, String p4, boolean p5) {
        p1.getClass();
        p3.getClass();
        p4.getClass();
        new Object();
        paywallIdentifier = p0;
        presentedOfferingContext = p1;
        paywallRevision = p2;
        displayMode = p3;
        localeIdentifier = p4;
        darkMode = p5;
        return;
    }

    public static PaywallViewModelImpl$PaywallPresentationFingerprint copy$default(PaywallViewModelImpl$PaywallPresentationFingerprint p0, String p1, PresentedOfferingContext p2, int p3, String p4, String p5, boolean p6, int p7, Object p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p8)) goto L_c;
      L_c:
        if (if-eqz(p8)) goto L_12;
      L_12:
        if (if-eqz(p8)) goto L_18;
      L_18:
        if (if-eqz(p8)) goto L_1e;
      L_1e:
        if (if-eqz(p7)) goto L_24;
      L_24:
        p0.copy(paywallIdentifier, presentedOfferingContext, paywallRevision, displayMode, localeIdentifier, darkMode);
        return PaywallViewModelImpl$PaywallPresentationFingerprint.copy(..);
    }

    public final String component1() {
        return paywallIdentifier;
    }

    public final PresentedOfferingContext component2() {
        return presentedOfferingContext;
    }

    public final int component3() {
        return paywallRevision;
    }

    public final String component4() {
        return displayMode;
    }

    public final String component5() {
        return localeIdentifier;
    }

    public final boolean component6() {
        return darkMode;
    }

    public final PaywallViewModelImpl$PaywallPresentationFingerprint copy(String p0, PresentedOfferingContext p1, int p2, String p3, String p4, boolean p5) {
        p1.getClass();
        p3.getClass();
        p4.getClass();
        new PaywallViewModelImpl$PaywallPresentationFingerprint(p0, p1, p2, p3, p4, p5);
        return new PaywallViewModelImpl$PaywallPresentationFingerprint(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(paywallIdentifier, paywallIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(presentedOfferingContext, presentedOfferingContext);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(paywallRevision, paywallRevision)) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(displayMode, displayMode);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(localeIdentifier, localeIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        if (if-eq(darkMode, darkMode)) goto L_46;
        return 0;
      L_46:
        return 1;
    }

    public final boolean getDarkMode() {
        return darkMode;
    }

    public final String getDisplayMode() {
        return displayMode;
    }

    public final String getLocaleIdentifier() {
        return localeIdentifier;
    }

    public final String getPaywallIdentifier() {
        return paywallIdentifier;
    }

    public final int getPaywallRevision() {
        return paywallRevision;
    }

    public final PresentedOfferingContext getPresentedOfferingContext() {
        return presentedOfferingContext;
    }

    public int hashCode() {
        if (if-nez(paywallIdentifier)) goto L_6;
      L_6:
        0.hashCode();
      L_a:
        presentedOfferingContext.hashCode();
        sx2.a(paywallRevision, PresentedOfferingContext.hashCode(..), 31);
        xp5.f(sx2.a(..), displayMode, 31);
        xp5.f(xp5.f(..), localeIdentifier, 31);
        Boolean.hashCode(darkMode);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PaywallPresentationFingerprint(paywallIdentifier=");
        new StringBuilder(..).append(paywallIdentifier);
        new StringBuilder(..).append(", presentedOfferingContext=");
        new StringBuilder(..).append(presentedOfferingContext);
        new StringBuilder(..).append(", paywallRevision=");
        new StringBuilder(..).append(paywallRevision);
        new StringBuilder(..).append(", displayMode=");
        new StringBuilder(..).append(displayMode);
        new StringBuilder(..).append(", localeIdentifier=");
        new StringBuilder(..).append(localeIdentifier);
        new StringBuilder(..).append(", darkMode=");
        sx2.s(new StringBuilder(..), darkMode, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$ReloadedOffering
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$ReloadedOffering {
    private final Offering offering;
    private final Offerings offerings;

    public PaywallViewModelImpl$ReloadedOffering(Offering p0, Offerings p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        offering = p0;
        offerings = p1;
        return;
    }

    public static PaywallViewModelImpl$ReloadedOffering copy$default(PaywallViewModelImpl$ReloadedOffering p0, Offering p1, Offerings p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(offering, offerings);
        return PaywallViewModelImpl$ReloadedOffering.copy(..);
    }

    public final Offering component1() {
        return offering;
    }

    public final Offerings component2() {
        return offerings;
    }

    public final PaywallViewModelImpl$ReloadedOffering copy(Offering p0, Offerings p1) {
        p0.getClass();
        p1.getClass();
        new PaywallViewModelImpl$ReloadedOffering(p0, p1);
        return new PaywallViewModelImpl$ReloadedOffering(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(offering, offering);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(offerings, offerings);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final Offering getOffering() {
        return offering;
    }

    public final Offerings getOfferings() {
        return offerings;
    }

    public int hashCode() {
        offering.hashCode();
        offerings.hashCode();
        return Offerings.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ReloadedOffering(offering=");
        new StringBuilder(..).append(offering);
        new StringBuilder(..).append(", offerings=");
        new StringBuilder(..).append(offerings);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$ResolvedOfferingSelection
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$ResolvedOfferingSelection {
    private final Offerings offeringsForExitOfferLookup;
    private final Offering selectedOffering;

    public PaywallViewModelImpl$ResolvedOfferingSelection(Offering p0, Offerings p1) {
        new Object();
        selectedOffering = p0;
        offeringsForExitOfferLookup = p1;
        return;
    }

    public static PaywallViewModelImpl$ResolvedOfferingSelection copy$default(PaywallViewModelImpl$ResolvedOfferingSelection p0, Offering p1, Offerings p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(selectedOffering, offeringsForExitOfferLookup);
        return PaywallViewModelImpl$ResolvedOfferingSelection.copy(..);
    }

    public final Offering component1() {
        return selectedOffering;
    }

    public final Offerings component2() {
        return offeringsForExitOfferLookup;
    }

    public final PaywallViewModelImpl$ResolvedOfferingSelection copy(Offering p0, Offerings p1) {
        new PaywallViewModelImpl$ResolvedOfferingSelection(p0, p1);
        return new PaywallViewModelImpl$ResolvedOfferingSelection(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(selectedOffering, selectedOffering);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(offeringsForExitOfferLookup, offeringsForExitOfferLookup);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final Offerings getOfferingsForExitOfferLookup() {
        return offeringsForExitOfferLookup;
    }

    public final Offering getSelectedOffering() {
        return selectedOffering;
    }

    public int hashCode() {
        if (if-nez(selectedOffering)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(offeringsForExitOfferLookup)) goto L_12;
      L_12:
        offeringsForExitOfferLookup.hashCode();
      L_16:
        return Offering.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ResolvedOfferingSelection(selectedOffering=");
        new StringBuilder(..).append(selectedOffering);
        new StringBuilder(..).append(", offeringsForExitOfferLookup=");
        new StringBuilder(..).append(offeringsForExitOfferLookup);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$WorkflowOutcome
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

abstract class PaywallViewModelImpl$WorkflowOutcome {
}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$WorkflowOutcome$Fallback
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallViewModelImpl$WorkflowOutcome$Fallback {
    public static final int $stable = 8;
    private final Offering offering;
    private final Offerings offerings;

    public PaywallViewModelImpl$WorkflowOutcome$Fallback(Offering p0, Offerings p1) {
        p0.getClass();
        new Object();
        offering = p0;
        offerings = p1;
        return;
    }

    public static PaywallViewModelImpl$WorkflowOutcome$Fallback copy$default(PaywallViewModelImpl$WorkflowOutcome$Fallback p0, Offering p1, Offerings p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(offering, offerings);
        return PaywallViewModelImpl$WorkflowOutcome$Fallback.copy(..);
    }

    public final Offering component1() {
        return offering;
    }

    public final Offerings component2() {
        return offerings;
    }

    public final PaywallViewModelImpl$WorkflowOutcome$Fallback copy(Offering p0, Offerings p1) {
        p0.getClass();
        new PaywallViewModelImpl$WorkflowOutcome$Fallback(p0, p1);
        return new PaywallViewModelImpl$WorkflowOutcome$Fallback(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(offering, offering);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(offerings, offerings);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final Offering getOffering() {
        return offering;
    }

    public final Offerings getOfferings() {
        return offerings;
    }

    public int hashCode() {
        offering.hashCode();
        if (if-nez(offerings)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return Offering.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Fallback(offering=");
        new StringBuilder(..).append(offering);
        new StringBuilder(..).append(", offerings=");
        new StringBuilder(..).append(offerings);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$WorkflowOutcome$Presented
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PaywallViewModelImpl$WorkflowOutcome$Presented {
    public static final int $stable;
    public static final PaywallViewModelImpl$WorkflowOutcome$Presented INSTANCE;

    static <clinit>() {
        new PaywallViewModelImpl$WorkflowOutcome$Presented();
        INSTANCE = new PaywallViewModelImpl$WorkflowOutcome$Presented(..);
        return;
    }

    private PaywallViewModelImpl$WorkflowOutcome$Presented() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$WorkflowStepEntryReason
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$WorkflowStepEntryReason extends Enum {
    private static final PaywallViewModelImpl$WorkflowStepEntryReason[] $VALUES;
    public static final PaywallViewModelImpl$WorkflowStepEntryReason BACK;
    public static final PaywallViewModelImpl$WorkflowStepEntryReason FORWARD;
    public static final PaywallViewModelImpl$WorkflowStepEntryReason START;
    private final String value;

    private static final PaywallViewModelImpl$WorkflowStepEntryReason[] $values() {
        return v0;
    }

    static <clinit>() {
        new PaywallViewModelImpl$WorkflowStepEntryReason("START", 0, "start");
        START = new PaywallViewModelImpl$WorkflowStepEntryReason(..);
        new PaywallViewModelImpl$WorkflowStepEntryReason("FORWARD", 1, "forward");
        FORWARD = new PaywallViewModelImpl$WorkflowStepEntryReason(..);
        new PaywallViewModelImpl$WorkflowStepEntryReason("BACK", 2, "back");
        BACK = new PaywallViewModelImpl$WorkflowStepEntryReason(..);
        PaywallViewModelImpl$WorkflowStepEntryReason.$values();
        $VALUES = PaywallViewModelImpl$WorkflowStepEntryReason.$values(..);
        return;
    }

    private PaywallViewModelImpl$WorkflowStepEntryReason(String p0, int p1, String p2) {
        new Enum(p0, p1);
        value = p2;
        return;
    }

    public static PaywallViewModelImpl$WorkflowStepEntryReason valueOf(String p0) {
        Enum.valueOf(PaywallViewModelImpl$WorkflowStepEntryReason.class, p0);
        return Enum.valueOf(..);
    }

    public static PaywallViewModelImpl$WorkflowStepEntryReason[] values() {
        Object.clone();
        return Object.clone(..);
    }

    public final String getValue() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$calculateState$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$calculateState$2 extends Lambda {
    public static final PaywallViewModelImpl$calculateState$2 INSTANCE;

    static <clinit>() {
        new PaywallViewModelImpl$calculateState$2();
        INSTANCE = new PaywallViewModelImpl$calculateState$2(..);
        return;
    }

    public PaywallViewModelImpl$calculateState$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PaywallViewModelImpl$calculateState$2.invoke();
        return PaywallViewModelImpl$calculateState$2.invoke(..);
    }

    public final Date invoke() {
        new Date();
        return new Date(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$handlePackagePurchase$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$handlePackagePurchase$2 extends SuspendLambda {
    final Activity $activity;
    final Package $pkg;
    final ResolvedOffer $resolvedOffer;
    int label;
    final PaywallViewModelImpl this$0;

    public PaywallViewModelImpl$handlePackagePurchase$2(PaywallViewModelImpl p0, Activity p1, Package p2, ResolvedOffer p3, nv0 p4) {
        this$0 = p0;
        $activity = p1;
        $pkg = p2;
        $resolvedOffer = p3;
        new SuspendLambda(1, p4);
        return;
    }

    public final nv0 create(nv0 p0) {
        new PaywallViewModelImpl$handlePackagePurchase$2(this$0, $activity, $pkg, $resolvedOffer, p0);
        return new PaywallViewModelImpl$handlePackagePurchase$2(..);
    }

    public Object invoke(Object p0) {
        PaywallViewModelImpl$handlePackagePurchase$2.invoke(p0);
        return PaywallViewModelImpl$handlePackagePurchase$2.invoke(..);
    }

    public final Object invoke(nv0 p0) {
        PaywallViewModelImpl$handlePackagePurchase$2.create(p0);
        PaywallViewModelImpl$handlePackagePurchase$2.invokeSuspend(Unit.a);
        return PaywallViewModelImpl$handlePackagePurchase$2.invokeSuspend(..);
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
        PaywallViewModelImpl.access$performPackagePurchase(this$0, $activity, $pkg, $resolvedOffer, 0);
        if (if-ne(PaywallViewModelImpl.access$performPackagePurchase(..), CoroutineSingletons.d)) goto L_28;
        return CoroutineSingletons.d;
      L_28:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$handleRestorePurchases$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$handleRestorePurchases$2 extends SuspendLambda {
    int label;
    final PaywallViewModelImpl this$0;

    public PaywallViewModelImpl$handleRestorePurchases$2(PaywallViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(1, p1);
        return;
    }

    public final nv0 create(nv0 p0) {
        new PaywallViewModelImpl$handleRestorePurchases$2(this$0, p0);
        return new PaywallViewModelImpl$handleRestorePurchases$2(..);
    }

    public Object invoke(Object p0) {
        PaywallViewModelImpl$handleRestorePurchases$2.invoke(p0);
        return PaywallViewModelImpl$handleRestorePurchases$2.invoke(..);
    }

    public final Object invoke(nv0 p0) {
        PaywallViewModelImpl$handleRestorePurchases$2.create(p0);
        PaywallViewModelImpl$handleRestorePurchases$2.invokeSuspend(Unit.a);
        return PaywallViewModelImpl$handleRestorePurchases$2.invokeSuspend(..);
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
        PaywallViewModelImpl.access$performRestore(this$0, 0);
        if (if-ne(PaywallViewModelImpl.access$performRestore(..), CoroutineSingletons.d)) goto L_22;
        return CoroutineSingletons.d;
      L_22:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$performPurchase$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$performPurchase$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    Object result;
    final PaywallViewModelImpl this$0;

    public PaywallViewModelImpl$performPurchase$1(PaywallViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        PaywallViewModelImpl.access$performPurchase(this$0, 0, 0, 0, 0, this);
        return PaywallViewModelImpl.access$performPurchase(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$performPurchase$shouldResume$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$performPurchase$shouldResume$1$1 {
    final CancellableContinuation $continuation;

    public PaywallViewModelImpl$performPurchase$shouldResume$1$1(CancellableContinuation p0) {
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$performRestore$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$performRestore$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final PaywallViewModelImpl this$0;

    public PaywallViewModelImpl$performRestore$1(PaywallViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        PaywallViewModelImpl.access$performRestore(this$0, this);
        return PaywallViewModelImpl.access$performRestore(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$performRestore$customRestoreHandler$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$performRestore$customRestoreHandler$1$1 extends FunctionReferenceImpl {
    public PaywallViewModelImpl$performRestore$customRestoreHandler$1$1(Object p0) {
        new FunctionReference(2, p0, PaywallPurchaseLogic.class, "performRestore", "performRestore(Lcom/revenuecat/purchases/CustomerInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        return;
    }

    public final Object invoke(CustomerInfo p0, nv0 p1) {
        receiver.performRestore(p0, p1);
        return PaywallPurchaseLogic.performRestore(..);
    }

    public Object invoke(Object p0, Object p1) {
        PaywallViewModelImpl$performRestore$customRestoreHandler$1$1.invoke(p0, p1);
        return PaywallViewModelImpl$performRestore$customRestoreHandler$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$performRestore$shouldResume$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$performRestore$shouldResume$1$1 {
    final CancellableContinuation $continuation;

    public PaywallViewModelImpl$performRestore$shouldResume$1$1(CancellableContinuation p0) {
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$preWarmWorkflowStepCache$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$preWarmWorkflowStepCache$1 extends SuspendLambda {
    final Offerings $offerings;
    final PresentedOfferingContext $presentedOfferingContext;
    final PaywallStateStore $stateStore;
    final UiConfig $uiConfig;
    final PublishedWorkflow $workflow;
    Object L$0;
    Object L$1;
    int label;
    final PaywallViewModelImpl this$0;

    public PaywallViewModelImpl$preWarmWorkflowStepCache$1(PublishedWorkflow p0, PaywallViewModelImpl p1, PaywallStateStore p2, UiConfig p3, Offerings p4, PresentedOfferingContext p5, nv0 p6) {
        $workflow = p0;
        this$0 = p1;
        $stateStore = p2;
        $uiConfig = p3;
        $offerings = p4;
        $presentedOfferingContext = p5;
        new SuspendLambda(2, p6);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new PaywallViewModelImpl$preWarmWorkflowStepCache$1($workflow, this$0, $stateStore, $uiConfig, $offerings, $presentedOfferingContext, p1);
        return new PaywallViewModelImpl$preWarmWorkflowStepCache$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        PaywallViewModelImpl$preWarmWorkflowStepCache$1.invoke(p0, p1);
        return PaywallViewModelImpl$preWarmWorkflowStepCache$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        PaywallViewModelImpl$preWarmWorkflowStepCache$1.create(p0, p1);
        PaywallViewModelImpl$preWarmWorkflowStepCache$1.invokeSuspend(Unit.a);
        return PaywallViewModelImpl$preWarmWorkflowStepCache$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_1c;
        if (if-ne(label, 1)) goto L_16;
        b.b(p0);
      L_16:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_1c:
        b.b(p0);
        $workflow.getSteps();
        PublishedWorkflow.getSteps(..).entrySet();
        Map.entrySet(..).iterator();
      L_2e:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_dd;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        PaywallViewModelImpl.access$getWorkflowStepStateCache$p(this$0);
        Map.containsKey(Map$Entry.getKey(..));
        if (if-nez(Map.containsKey(..))) goto L_2e;
        PaywallViewModelImpl.access$getBackgroundDispatcher$p(this$0);
        new PaywallViewModelImpl$preWarmWorkflowStepCache$1$computed$1(this$0, Map$Entry.getValue(..), $workflow, $uiConfig, $offerings, $presentedOfferingContext, $stateStore, 0);
        L$0 = Set.iterator(..);
        L$1 = Map$Entry.getKey(..);
        label = 1;
        BuildersKt.g(PaywallViewModelImpl.access$getBackgroundDispatcher$p(..), new PaywallViewModelImpl$preWarmWorkflowStepCache$1$computed$1(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(BuildersKt.g(..), CoroutineSingletons.d)) goto L_78;
        return CoroutineSingletons.d;
      L_78:
        PaywallViewModelImpl.access$getCurrentWorkflowStateStore$p(this$0);
        if (if-eq($stateStore, PaywallViewModelImpl.access$getCurrentWorkflowStateStore$p(..))) goto L_87;
        return Unit.a;
      L_87:
        if (if-eqz($stateStore)) goto L_2e;
        PaywallViewModelImpl.access$getWorkflowStepStateCache$p(this$0);
        Map.containsKey(Map$Entry.getKey(..));
        if (if-nez(Map.containsKey(..))) goto L_2e;
        PaywallViewModelImpl.access$getWorkflowStepStateCache$p(this$0);
        Map.put(Map$Entry.getKey(..), BuildersKt.g(..));
        PaywallViewModelImpl.access$get_lastLocaleList$p(this$0);
        MutableStateFlow.getValue();
        PaywallViewModelImpl.access$toFrameworkLocaleList(this$0, MutableStateFlow.getValue(..));
        PaywallState$Loaded$Components.update$default(BuildersKt.g(..), PaywallViewModelImpl.access$toFrameworkLocaleList(..), 0, 0, 6, 0);
        $workflow.getSingleStepFallbackId();
        if (if-eqz(PublishedWorkflow.getSingleStepFallbackId(..))) goto L_2e;
        PaywallViewModelImpl.access$getWorkflowStepStateCache$p(this$0);
        Map.get(PublishedWorkflow.getSingleStepFallbackId(..));
        if (if-eqz(Map.get(..))) goto L_d5;
        Map.get(..).getSelectedPackageInfo();
      L_d5:
      L_d6:
        if (if-eqz(0)) goto L_2e;
        BuildersKt.g(..).setDefaultPackage$revenuecatui_defaultsRelease(0);
      L_dd:
        PaywallViewModelImpl.access$get_workflowState$p(this$0);
        PaywallViewModelImpl.access$get_workflowState$p(this$0);
        zt5.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_104;
        PaywallViewModelImpl.access$getWorkflowStepStateCache$p(this$0);
        c.p(PaywallViewModelImpl.access$getWorkflowStepStateCache$p(..));
        WorkflowPaywallUiState.copy$default(zt5.getValue(..), 0, c.p(..), 0, 5, 0);
      L_104:
        uy3.setValue(WorkflowPaywallUiState.copy$default(..));
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$preWarmWorkflowStepCache$1$computed$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$preWarmWorkflowStepCache$1$computed$1 extends SuspendLambda {
    final Offerings $offerings;
    final PresentedOfferingContext $presentedOfferingContext;
    final PaywallStateStore $stateStore;
    final WorkflowStep $step;
    final UiConfig $uiConfig;
    final PublishedWorkflow $workflow;
    int label;
    final PaywallViewModelImpl this$0;

    public PaywallViewModelImpl$preWarmWorkflowStepCache$1$computed$1(PaywallViewModelImpl p0, WorkflowStep p1, PublishedWorkflow p2, UiConfig p3, Offerings p4, PresentedOfferingContext p5, PaywallStateStore p6, nv0 p7) {
        this$0 = p0;
        $step = p1;
        $workflow = p2;
        $uiConfig = p3;
        $offerings = p4;
        $presentedOfferingContext = p5;
        $stateStore = p6;
        new SuspendLambda(2, p7);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new PaywallViewModelImpl$preWarmWorkflowStepCache$1$computed$1(this$0, $step, $workflow, $uiConfig, $offerings, $presentedOfferingContext, $stateStore, p1);
        return new PaywallViewModelImpl$preWarmWorkflowStepCache$1$computed$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        PaywallViewModelImpl$preWarmWorkflowStepCache$1$computed$1.invoke(p0, p1);
        return PaywallViewModelImpl$preWarmWorkflowStepCache$1$computed$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        PaywallViewModelImpl$preWarmWorkflowStepCache$1$computed$1.create(p0, p1);
        PaywallViewModelImpl$preWarmWorkflowStepCache$1$computed$1.invokeSuspend(Unit.a);
        return PaywallViewModelImpl$preWarmWorkflowStepCache$1$computed$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_1c;
        b.b(p0);
        PaywallViewModelImpl.access$computeStateForStep(this$0, $step, $workflow, $uiConfig, $offerings, $presentedOfferingContext, $stateStore);
        return PaywallViewModelImpl.access$computeStateForStep(..);
      L_1c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$presentWorkflow$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$presentWorkflow$2 extends SuspendLambda {
    final Offering $offering;
    final Offerings $preloadedOfferings;
    final String $workflowId;
    private Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final PaywallViewModelImpl this$0;

    public PaywallViewModelImpl$presentWorkflow$2(PaywallViewModelImpl p0, Offering p1, String p2, Offerings p3, nv0 p4) {
        this$0 = p0;
        $offering = p1;
        $workflowId = p2;
        $preloadedOfferings = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new PaywallViewModelImpl$presentWorkflow$2(this$0, $offering, $workflowId, $preloadedOfferings, p1);
        L$0 = p0;
        return new PaywallViewModelImpl$presentWorkflow$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        PaywallViewModelImpl$presentWorkflow$2.invoke(p0, p1);
        return PaywallViewModelImpl$presentWorkflow$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        PaywallViewModelImpl$presentWorkflow$2.create(p0, p1);
        PaywallViewModelImpl$presentWorkflow$2.invokeSuspend(Unit.a);
        return PaywallViewModelImpl$presentWorkflow$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_48;
        if (if-eq(label, 1)) goto L_38;
        if (if-eq(label, 2)) goto L_27;
        if (if-ne(label, 3)) goto L_21;
        b.b(p0);
      L_21:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_27:
        b.b(p0);
      L_38:
        b.b(p0);
      L_48:
        b.b(p0);
        new PaywallViewModelImpl$presentWorkflow$2$workflowDeferred$1(this$0, $workflowId, L$0);
        BuildersKt.b(L$0, L$0, new PaywallViewModelImpl$presentWorkflow$2$workflowDeferred$1(..), L$0);
        new PaywallViewModelImpl$presentWorkflow$2$uiConfigDeferred$1(this$0, L$0);
        BuildersKt.b(L$0, L$0, new PaywallViewModelImpl$presentWorkflow$2$uiConfigDeferred$1(..), L$0);
        new PaywallViewModelImpl$presentWorkflow$2$offeringsDeferred$1($preloadedOfferings, this$0, L$0);
        BuildersKt.b(L$0, L$0, new PaywallViewModelImpl$presentWorkflow$2$offeringsDeferred$1(..), L$0);
        L$0 = BuildersKt.b(..);
        L$1 = BuildersKt.b(..);
        L$2 = this$0;
        label = L$1;
        BuildersKt.b(..).q0("call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Deferred.q0(..), L$2)) goto L_85;
      L_85:
      L_89:
        L$0 = BuildersKt.b(..);
        L$1 = this$0;
        L$2 = Deferred.q0(..);
        label = L$1;
        BuildersKt.b(..).q0("call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Deferred.q0(..), L$2)) goto L_9a;
      L_9a:
      L_9e:
        L$0 = this$0;
        L$1 = Deferred.q0(..);
        L$2 = Deferred.q0(..);
        label = L$0;
        BuildersKt.b(..).q0("call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Deferred.q0(..), L$2)) goto L_af;
      L_ae:
        return L$2;
      L_af:
      L_b2:
        $offering.getPresentedOfferingContext();
        PaywallViewModelImpl.access$startWorkflowPresentation(this$0, Deferred.q0(..), Deferred.q0(..), Deferred.q0(..), Offering.getPresentedOfferingContext(..));
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$presentWorkflow$2$offeringsDeferred$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$presentWorkflow$2$offeringsDeferred$1 extends SuspendLambda {
    final Offerings $preloadedOfferings;
    int label;
    final PaywallViewModelImpl this$0;

    public PaywallViewModelImpl$presentWorkflow$2$offeringsDeferred$1(Offerings p0, PaywallViewModelImpl p1, nv0 p2) {
        $preloadedOfferings = p0;
        this$0 = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new PaywallViewModelImpl$presentWorkflow$2$offeringsDeferred$1($preloadedOfferings, this$0, p1);
        return new PaywallViewModelImpl$presentWorkflow$2$offeringsDeferred$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        PaywallViewModelImpl$presentWorkflow$2$offeringsDeferred$1.invoke(p0, p1);
        return PaywallViewModelImpl$presentWorkflow$2$offeringsDeferred$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        PaywallViewModelImpl$presentWorkflow$2$offeringsDeferred$1.create(p0, p1);
        PaywallViewModelImpl$presentWorkflow$2$offeringsDeferred$1.invokeSuspend(Unit.a);
        return PaywallViewModelImpl$presentWorkflow$2$offeringsDeferred$1.invokeSuspend(..);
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
        if (if-nez($preloadedOfferings)) goto L_2c;
        PaywallViewModelImpl.access$getPurchases$p(this$0);
        label = 1;
        PurchasesType.awaitOfferings(0);
        if (if-ne(PurchasesType.awaitOfferings(..), CoroutineSingletons.d)) goto L_2a;
        return CoroutineSingletons.d;
      L_2a:
      L_2c:
        return PurchasesType.awaitOfferings(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$presentWorkflow$2$uiConfigDeferred$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$presentWorkflow$2$uiConfigDeferred$1 extends SuspendLambda {
    int label;
    final PaywallViewModelImpl this$0;

    public PaywallViewModelImpl$presentWorkflow$2$uiConfigDeferred$1(PaywallViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new PaywallViewModelImpl$presentWorkflow$2$uiConfigDeferred$1(this$0, p1);
        return new PaywallViewModelImpl$presentWorkflow$2$uiConfigDeferred$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        PaywallViewModelImpl$presentWorkflow$2$uiConfigDeferred$1.invoke(p0, p1);
        return PaywallViewModelImpl$presentWorkflow$2$uiConfigDeferred$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        PaywallViewModelImpl$presentWorkflow$2$uiConfigDeferred$1.create(p0, p1);
        PaywallViewModelImpl$presentWorkflow$2$uiConfigDeferred$1.invokeSuspend(Unit.a);
        return PaywallViewModelImpl$presentWorkflow$2$uiConfigDeferred$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_d;
        b.b(p0);
        return p0;
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        PaywallViewModelImpl.access$getPurchases$p(this$0);
        label = 1;
        PurchasesType.awaitGetUiConfig(0);
        if (if-ne(PurchasesType.awaitGetUiConfig(..), CoroutineSingletons.d)) goto L_26;
        return CoroutineSingletons.d;
      L_26:
        return PurchasesType.awaitGetUiConfig(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$presentWorkflow$2$workflowDeferred$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$presentWorkflow$2$workflowDeferred$1 extends SuspendLambda {
    final String $workflowId;
    int label;
    final PaywallViewModelImpl this$0;

    public PaywallViewModelImpl$presentWorkflow$2$workflowDeferred$1(PaywallViewModelImpl p0, String p1, nv0 p2) {
        this$0 = p0;
        $workflowId = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new PaywallViewModelImpl$presentWorkflow$2$workflowDeferred$1(this$0, $workflowId, p1);
        return new PaywallViewModelImpl$presentWorkflow$2$workflowDeferred$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        PaywallViewModelImpl$presentWorkflow$2$workflowDeferred$1.invoke(p0, p1);
        return PaywallViewModelImpl$presentWorkflow$2$workflowDeferred$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        PaywallViewModelImpl$presentWorkflow$2$workflowDeferred$1.create(p0, p1);
        PaywallViewModelImpl$presentWorkflow$2$workflowDeferred$1.invokeSuspend(Unit.a);
        return PaywallViewModelImpl$presentWorkflow$2$workflowDeferred$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_d;
        b.b(p0);
        return p0;
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        PaywallViewModelImpl.access$getPurchases$p(this$0);
        label = 1;
        PurchasesType.awaitGetWorkflow($workflowId, 0);
        if (if-ne(PurchasesType.awaitGetWorkflow(..), CoroutineSingletons.d)) goto L_28;
        return CoroutineSingletons.d;
      L_28:
        return PurchasesType.awaitGetWorkflow(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$presentWorkflowOrResolveFallback$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$presentWorkflowOrResolveFallback$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final PaywallViewModelImpl this$0;

    public PaywallViewModelImpl$presentWorkflowOrResolveFallback$1(PaywallViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        PaywallViewModelImpl.access$presentWorkflowOrResolveFallback(this$0, 0, 0, this);
        return PaywallViewModelImpl.access$presentWorkflowOrResolveFallback(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$purchaseSelectedPackage$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$purchaseSelectedPackage$1 extends SuspendLambda {
    final Activity $activity;
    int label;
    final PaywallViewModelImpl this$0;

    public PaywallViewModelImpl$purchaseSelectedPackage$1(PaywallViewModelImpl p0, Activity p1, nv0 p2) {
        this$0 = p0;
        $activity = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new PaywallViewModelImpl$purchaseSelectedPackage$1(this$0, $activity, p1);
        return new PaywallViewModelImpl$purchaseSelectedPackage$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        PaywallViewModelImpl$purchaseSelectedPackage$1.invoke(p0, p1);
        return PaywallViewModelImpl$purchaseSelectedPackage$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        PaywallViewModelImpl$purchaseSelectedPackage$1.create(p0, p1);
        PaywallViewModelImpl$purchaseSelectedPackage$1.invokeSuspend(Unit.a);
        return PaywallViewModelImpl$purchaseSelectedPackage$1.invokeSuspend(..);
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
        PaywallViewModel.handlePackagePurchase$default(this$0, $activity, 0, 0, 0, 4, 0);
        if (if-ne(PaywallViewModel.handlePackagePurchase$default(..), CoroutineSingletons.d)) goto L_2a;
        return CoroutineSingletons.d;
      L_2a:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$reloadOfferingAfterConfigDisabled$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$reloadOfferingAfterConfigDisabled$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final PaywallViewModelImpl this$0;

    public PaywallViewModelImpl$reloadOfferingAfterConfigDisabled$1(PaywallViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        PaywallViewModelImpl.access$reloadOfferingAfterConfigDisabled(this$0, 0, this);
        return PaywallViewModelImpl.access$reloadOfferingAfterConfigDisabled(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$resolveOfferingSelection$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$resolveOfferingSelection$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final PaywallViewModelImpl this$0;

    public PaywallViewModelImpl$resolveOfferingSelection$1(PaywallViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        PaywallViewModelImpl.access$resolveOfferingSelection(this$0, 0, this);
        return PaywallViewModelImpl.access$resolveOfferingSelection(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$restorePurchases$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$restorePurchases$1 extends SuspendLambda {
    int label;
    final PaywallViewModelImpl this$0;

    public PaywallViewModelImpl$restorePurchases$1(PaywallViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new PaywallViewModelImpl$restorePurchases$1(this$0, p1);
        return new PaywallViewModelImpl$restorePurchases$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        PaywallViewModelImpl$restorePurchases$1.invoke(p0, p1);
        return PaywallViewModelImpl$restorePurchases$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        PaywallViewModelImpl$restorePurchases$1.create(p0, p1);
        PaywallViewModelImpl$restorePurchases$1.invokeSuspend(Unit.a);
        return PaywallViewModelImpl$restorePurchases$1.invokeSuspend(..);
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
        this$0.handleRestorePurchases(0);
        if (if-ne(PaywallViewModelImpl.handleRestorePurchases(..), CoroutineSingletons.d)) goto L_22;
        return CoroutineSingletons.d;
      L_22:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$runExclusiveAction$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$runExclusiveAction$2 extends SuspendLambda {
    final Function1 $block;
    int label;
    final PaywallViewModelImpl this$0;

    public PaywallViewModelImpl$runExclusiveAction$2(Function1 p0, PaywallViewModelImpl p1, nv0 p2) {
        $block = p0;
        this$0 = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new PaywallViewModelImpl$runExclusiveAction$2($block, this$0, p1);
        return new PaywallViewModelImpl$runExclusiveAction$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        PaywallViewModelImpl$runExclusiveAction$2.invoke(p0, p1);
        return PaywallViewModelImpl$runExclusiveAction$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        PaywallViewModelImpl$runExclusiveAction$2.create(p0, p1);
        PaywallViewModelImpl$runExclusiveAction$2.invokeSuspend(Unit.a);
        return PaywallViewModelImpl$runExclusiveAction$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_16;
        if (if-ne(label, 1)) goto L_f;
        b.b(p0);
      L_f:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_16:
        b.b(p0);
        label = 1;
        $block.invoke(0);
        if (if-ne(Function1.invoke(..), CoroutineSingletons.d)) goto L_24;
        return CoroutineSingletons.d;
      L_24:
        PaywallViewModelImpl.access$finishAction(this$0);
        return Unit.a;
      L_2c:
        PaywallViewModelImpl.access$finishAction(this$0);
        throw Function1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$updateState$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$updateState$1 extends SuspendLambda {
    int label;
    final PaywallViewModelImpl this$0;

    public PaywallViewModelImpl$updateState$1(PaywallViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new PaywallViewModelImpl$updateState$1(this$0, p1);
        return new PaywallViewModelImpl$updateState$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        PaywallViewModelImpl$updateState$1.invoke(p0, p1);
        return PaywallViewModelImpl$updateState$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        PaywallViewModelImpl$updateState$1.create(p0, p1);
        PaywallViewModelImpl$updateState$1.invokeSuspend(Unit.a);
        return PaywallViewModelImpl$updateState$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_16;
        if (if-ne(label, 1)) goto L_10;
        b.b(p0);
      L_10:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_16:
        b.b(p0);
        PaywallViewModelImpl.access$getOptions$p(this$0);
        PaywallOptions.getOfferingSelection$revenuecatui_defaultsRelease();
        label = 1;
        PaywallViewModelImpl.access$updateStateFromOffering(this$0, PaywallOptions.getOfferingSelection$revenuecatui_defaultsRelease(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(PaywallViewModelImpl.access$updateStateFromOffering(..), CoroutineSingletons.d)) goto L_6b;
        return CoroutineSingletons.d;
      L_2c:
        new PaywallViewModelImpl$ExitOfferData$Unavailable(0, 1, 0);
        PaywallViewModelImpl.access$updateExitOfferData(this$0, new PaywallViewModelImpl$ExitOfferData$Unavailable(..));
        PaywallViewModelImpl.access$get_state$p(this$0);
        new StringBuilder("Error ");
        this$0.getCode();
        PurchasesException.getCode(..).getCode();
        new StringBuilder(..).append(PurchasesErrorCode.getCode(..));
        new StringBuilder(..).append(": ");
        this$0.getCode();
        PurchasesException.getCode(..).getDescription();
        new StringBuilder(..).append(PurchasesErrorCode.getDescription(..));
        new StringBuilder(..).toString();
        new PaywallState$Error(StringBuilder.toString(..));
        MutableStateFlow.setValue(new PaywallState$Error(..));
      L_6b:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$updateStateFromOffering$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PaywallViewModelImpl$updateStateFromOffering$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final PaywallViewModelImpl this$0;

    public PaywallViewModelImpl$updateStateFromOffering$1(PaywallViewModelImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        PaywallViewModelImpl.access$updateStateFromOffering(this$0, 0, this);
        return PaywallViewModelImpl.access$updateStateFromOffering(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.ProductChangeCalculator$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class ProductChangeCalculator$Companion {
    private ProductChangeCalculator$Companion() {
        new Object();
        return;
    }

    public ProductChangeCalculator$Companion(DefaultConstructorMarker p0) {
        new ProductChangeCalculator$Companion();
        return;
    }

    public final Long getNormalizedPrice$revenuecatui_defaultsRelease(StoreProduct p0, boolean p1) {
        p0.getClass();
        p0.getPeriod();
        if (if-nez(StoreProduct.getPeriod(..))) goto L_b;
        return 0;
      L_b:
        p0.getPrice();
        StoreProduct.getPrice(..).getAmountMicros();
        if (if-eqz(p1)) goto L_1f;
        ProductChangeCalculator$Companion.getSandboxRenewalMinutes$revenuecatui_defaultsRelease(StoreProduct.getPeriod(..));
        Long.valueOf(Price.getAmountMicros(..), v3);
        return Long.valueOf(..);
      L_1f:
        StoreProduct.pricePerMonth$default(p0, 0, 1, 0);
        if (if-eqz(StoreProduct.pricePerMonth$default(..))) goto L_2f;
        Price.getAmountMicros();
        Long.valueOf(Price.getAmountMicros(..), p0);
        return Long.valueOf(..);
      L_2f:
        return 0;
    }

    public final long getSandboxRenewalMinutes$revenuecatui_defaultsRelease(Period p0) {
        p0.getClass();
        p0.getValueInMonths();
        if (if-ltz(Color(0x40280000))) goto L_10;
        return 30L;
      L_10:
        if (if-ltz(Color(0x40180000))) goto L_19;
        return 15L;
      L_19:
        if (if-ltz(15L)) goto L_22;
        return 10L;
      L_22:
        return 5L;
    }

    public final Pair parseProductIdentifier$revenuecatui_defaultsRelease(String p0) {
        p0.getClass();
        StringsKt.d0(p0, ":");
        StringsKt.a0(p0, ":", "");
        StringsKt.a0(..).length();
        if (if-lez(String.length(..))) goto L_16;
      L_16:
      L_17:
        new Pair(StringsKt.d0(..), 0);
        return new Pair(..);
    }

    public final Pair subscriptionIdentifiers$revenuecatui_defaultsRelease(StoreProduct p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_17;
        p0.getProductId();
        p0.getBasePlanId();
        new Pair(GoogleStoreProduct.getProductId(..), GoogleStoreProduct.getBasePlanId(..));
        return new Pair(..);
      L_17:
        GoogleStoreProduct.getBasePlanId(..).getId();
        GoogleStoreProduct.getProductId(..).parseProductIdentifier$revenuecatui_defaultsRelease(StoreProduct.getId(..));
        return ProductChangeCalculator$Companion.parseProductIdentifier$revenuecatui_defaultsRelease(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.ProductChangeCalculator$calculateProductChange$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class ProductChangeCalculator$calculateProductChange$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    Object result;
    final ProductChangeCalculator this$0;

    public ProductChangeCalculator$calculateProductChange$1(ProductChangeCalculator p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        ProductChangeCalculator.access$calculateProductChange(this$0, 0, 0, 0, this);
        return ProductChangeCalculator.access$calculateProductChange(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.ProductChangeCalculator$calculateProductChangeInfo$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class ProductChangeCalculator$calculateProductChangeInfo$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final ProductChangeCalculator this$0;

    public ProductChangeCalculator$calculateProductChangeInfo$1(ProductChangeCalculator p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.calculateProductChangeInfo(0, 0, this);
        return ProductChangeCalculator.calculateProductChangeInfo(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PurchasesImpl$awaitGetProduct$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

final class PurchasesImpl$awaitGetProduct$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final PurchasesImpl this$0;

    public PurchasesImpl$awaitGetProduct$1(PurchasesImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.awaitGetProduct(0, 0, this);
        return PurchasesImpl.awaitGetProduct(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.data.PurchasesType$DefaultImpls
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.data;

public final class PurchasesType$DefaultImpls {
    public static Object awaitCustomerInfo$default(PurchasesType p0, CacheFetchPolicy p1, nv0 p2, int p3, Object p4) {
        PurchasesType.awaitCustomerInfo$default(p0, p1, p2, p3, p4);
        return PurchasesType.awaitCustomerInfo$default(..);
    }

}

