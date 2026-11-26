// Package bundle: com.revenuecat.purchases.ui.revenuecatui.views (28 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.CompatComposeView
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

public abstract class CompatComposeView extends a {
    public static final int $stable = 0;
    private static final CompatComposeView$Companion Companion = null;
    private static final String KEY_SAVED_INSTANCE_STATE = "com.revenuecat.CompatComposeView.saved_instance_state";
    private boolean isManagingLifecycle;
    private boolean isManagingSavedState;
    private boolean isManagingViewModelStore;
    private final CompatComposeView$lifecycleObserver$1 lifecycleObserver;
    private ec3 lifecycleOwner;
    private final xb5 savedStateRegistry;
    private final yb5 savedStateRegistryController;
    private final lp6 viewModelStore;

    static <clinit>() {
        new CompatComposeView$Companion(0);
        Companion = new CompatComposeView$Companion(..);
        $stable = 8;
        return;
    }

    public CompatComposeView(Context p0) {
        p0.getClass();
        new CompatComposeView(p0, 0, 0, 6, 0);
        return;
    }

    public CompatComposeView(Context p0, AttributeSet p1) {
        p0.getClass();
        new CompatComposeView(p0, p1, 0, 4, 0);
        return;
    }

    public CompatComposeView(Context p0, AttributeSet p1, int p2) {
        p0.getClass();
        new a(p0, p1, p2);
        new CompatComposeView$lifecycleObserver$1(new a(..));
        lifecycleObserver = new CompatComposeView$lifecycleObserver$1(..);
        lb4.o(new a(..));
        savedStateRegistryController = lb4.o(..);
        savedStateRegistry = b;
        new lp6();
        viewModelStore = new lp6(..);
        return;
    }

    public CompatComposeView(Context p0, AttributeSet p1, int p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        if (if-eqz(p3)) goto L_a;
      L_a:
        new CompatComposeView(p0, 0, 0);
        return;
    }

    public static final void access$onDestroy(CompatComposeView p0) {
        p0.onDestroy();
        return;
    }

    private final void deinitViewTreeOwners() {
        CompatComposeView.isManagingViewTree();
        if (if-nez(CompatComposeView.isManagingViewTree(..))) goto L_7;
      L_7:
        CompatComposeView.findWindowRoot(this);
        if (if-nez(CompatComposeView.findWindowRoot(..))) goto L_e;
      L_e:
        ce4.l(CompatComposeView.findWindowRoot(..));
        if (if-ne(ce4.l(..), this)) goto L_1b;
        CompatComposeView.findWindowRoot(..).setTag(0x7F0A01B0, 0);
      L_1b:
        de4.o(CompatComposeView.findWindowRoot(..));
        if (if-ne(de4.o(..), this)) goto L_27;
        CompatComposeView.findWindowRoot(..).setTag(0x7F0A01B3, 0);
      L_27:
        ge4.k(CompatComposeView.findWindowRoot(..));
        if (if-ne(ge4.k(..), this)) goto L_33;
        CompatComposeView.findWindowRoot(..).setTag(0x7F0A01B4, 0);
      L_33:
        return;
    }

    private final View findWindowRoot(View p0) {
        p0.getParent();
      L_5:
        if (if-eqz(View.getParent(..))) goto L_13;
        if (if-eqz(v0)) goto L_13;
        View.getParent(..).getParent();
      L_13:
        return View.getParent(..);
    }

    private final void initViewTreeOwners() {
        CompatComposeView.findWindowRoot(this);
        if (if-nez(CompatComposeView.findWindowRoot(..))) goto L_7;
      L_7:
        ce4.l(CompatComposeView.findWindowRoot(..));
        if (if-nez(lifecycleOwner)) goto L_2e;
        if (if-nez(ce4.l(..))) goto L_22;
        View.getContext();
        View.getContext(..).getClass();
        ContextExtensionsKt.getActivity(View.getContext(..));
        new CompatComposeView$ViewLifecycleOwner(ContextExtensionsKt.getActivity(..));
      L_22:
      L_23:
        lifecycleOwner = ce4.l(..);
        CompatComposeView.getLifecycle();
        CompatComposeView.getLifecycle(..).addObserver(lifecycleObserver);
      L_2e:
        if (if-nez(ce4.l(..))) goto L_39;
        CompatComposeView.findWindowRoot(..).setTag(0x7F0A01B0, this);
        isManagingLifecycle = 1;
      L_39:
        de4.o(CompatComposeView.findWindowRoot(..));
        if (if-nez(de4.o(..))) goto L_47;
        CompatComposeView.findWindowRoot(..).setTag(0x7F0A01B3, this);
        isManagingSavedState = 1;
      L_47:
        ge4.k(CompatComposeView.findWindowRoot(..));
        if (if-nez(ge4.k(..))) goto L_55;
        CompatComposeView.findWindowRoot(..).setTag(0x7F0A01B4, this);
        isManagingViewModelStore = 1;
      L_55:
        return;
    }

    private final boolean isManagingViewTree() {
        if (if-nez(isManagingLifecycle)) goto L_f;
        if (if-nez(isManagingSavedState)) goto L_f;
        if (if-eqz(isManagingViewModelStore)) goto L_d;
      L_d:
        return 0;
      L_f:
        return 1;
    }

    private final void onDestroy() {
        if (if-eqz(isManagingViewModelStore)) goto L_b;
        CompatComposeView.getViewModelStore();
        lp6.a();
      L_b:
        if (if-eqz(lifecycleOwner)) goto L_1a;
        lifecycleOwner.getLifecycle();
        if (if-eqz(ec3.getLifecycle(..))) goto L_1a;
        ec3.getLifecycle(..).removeObserver(lifecycleObserver);
      L_1a:
        lifecycleOwner = 0;
        return;
    }

    private final void performRestore(Parcelable p0) {
        new Bundle();
        new Bundle(..).putParcelable("com.revenuecat.CompatComposeView.saved_instance_state", p0);
        savedStateRegistryController.a(new Bundle(..));
        return;
    }

    private final Bundle performSave(Parcelable p0) {
        new Bundle();
        new Bundle(..).putParcelable("com.revenuecat.CompatComposeView.saved_instance_state", p0);
        savedStateRegistryController.b(new Bundle(..));
        return new Bundle(..);
    }

    public final void destroy() {
        Logger.INSTANCE.d("CompatComposeView: Destroying lifecycle owner since destroy() was called.");
        if (if-eqz(Logger.INSTANCE)) goto L_10;
      L_10:
      L_11:
        if (if-eqz(0)) goto L_16;
        0.destroy();
      L_16:
        return;
    }

    public boolean dispatchKeyEvent(KeyEvent p0) {
        p0.getClass();
        CompatComposeView.isManagingViewTree();
        if (if-nez(CompatComposeView.isManagingViewTree(..))) goto L_e;
        View.dispatchKeyEvent(p0);
        return View.dispatchKeyEvent(..);
      L_e:
        p0.getKeyCode();
        if (if-ne(KeyEvent.getKeyCode(..), 4)) goto L_20;
        p0.getAction();
        if (if-ne(KeyEvent.getAction(..), 1)) goto L_20;
        View.dispatchKeyEvent(..).onBackPressed();
        return 1;
      L_20:
        View.dispatchKeyEvent(..).dispatchKeyEvent(p0);
        return View.dispatchKeyEvent(..);
    }

    public Lifecycle getLifecycle() {
        if (if-eqz(lifecycleOwner)) goto L_c;
        lifecycleOwner.getLifecycle();
        if (if-nez(ec3.getLifecycle(..))) goto L_b;
      L_b:
        return ec3.getLifecycle(..);
      L_c:
        new CompatComposeView$lifecycle$1();
        return new CompatComposeView$lifecycle$1(..);
    }

    public xb5 getSavedStateRegistry() {
        return savedStateRegistry;
    }

    public lp6 getViewModelStore() {
        return viewModelStore;
    }

    public void onAttachedToWindow() {
        if (if-eqz(lifecycleOwner)) goto L_17;
        if (if-eqz(v1)) goto L_17;
        Logger.INSTANCE.w("Attaching a previously-detached view to a window. Resetting state");
        lifecycleOwner.destroy();
        CompatComposeView.onDestroy();
      L_17:
        CompatComposeView.initViewTreeOwners();
        if (if-eqz(isManagingSavedState)) goto L_29;
        a.a();
        CompatComposeView.performRestore(0);
      L_29:
        if (if-eqz("Attaching a previously-detached view to a window. Resetting state")) goto L_32;
      L_32:
        if (if-eqz(lifecycleOwner)) goto L_37;
        lifecycleOwner.onAttachedToWindow();
      L_37:
        a.onAttachedToWindow();
        return;
    }

    public void onBackPressed() {
        View.getParent();
        if (if-eqz(v1)) goto L_b;
      L_b:
      L_c:
        if (if-eqz(0)) goto L_11;
        0.removeView(this);
      L_11:
        return;
    }

    public void onDetachedFromWindow() {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_a:
        if (if-eqz(0)) goto L_f;
        0.onDetachedFromWindow();
      L_f:
        CompatComposeView.deinitViewTreeOwners();
        View.onDetachedFromWindow();
        return;
    }

    public void onRestoreInstanceState(Parcelable p0) {
        View.onRestoreInstanceState(p0);
        if (if-eqz(isManagingSavedState)) goto L_a;
        CompatComposeView.performRestore(p0);
      L_a:
        return;
    }

    public Parcelable onSaveInstanceState() {
        View.onSaveInstanceState();
        if (if-eqz(isManagingSavedState)) goto L_b;
        CompatComposeView.performSave(View.onSaveInstanceState(..));
      L_b:
        return View.onSaveInstanceState(..);
    }

    public void onWindowFocusChanged(boolean p0) {
        View.onWindowFocusChanged(p0);
        if (if-eqz(p0)) goto L_15;
        CompatComposeView.isManagingViewTree();
        if (if-eqz(CompatComposeView.isManagingViewTree(..))) goto L_15;
        View.setFocusableInTouchMode(1);
        View.setFocusable(1);
        View.requestFocus();
      L_15:
        if (if-eqz(1)) goto L_1e;
      L_1e:
      L_1f:
        if (if-eqz(0)) goto L_24;
        0.onWindowFocusChanged(p0);
      L_24:
        return;
    }

    public void onWindowVisibilityChanged(int p0) {
        View.onWindowVisibilityChanged(p0);
        if (if-eqz(v0)) goto L_c;
      L_c:
      L_d:
        if (if-eqz(0)) goto L_12;
        0.onWindowVisibilityChanged(p0);
      L_12:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.CustomerCenterView
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

public final class CustomerCenterView extends CompatComposeView {
    public static final int $stable = 8;
    private CustomerCenterListener customerCenterListener;
    private final CustomerCenterOptions customerCenterOptions;
    private Function0 dismissHandler;
    private final CustomerCenterView$internalListener$1 internalListener;

    public CustomerCenterView(Context p0) {
        p0.getClass();
        new CustomerCenterView(p0, 0, 0, 6, 0);
        return;
    }

    public CustomerCenterView(Context p0, AttributeSet p1) {
        p0.getClass();
        new CompatComposeView(p0, p1, 0, 4, 0);
        new CustomerCenterView$internalListener$1(new CompatComposeView(..));
        internalListener = new CustomerCenterView$internalListener$1(..);
        new CustomerCenterOptions$Builder();
        CustomerCenterOptions$Builder.setListener(new CustomerCenterView$internalListener$1(..));
        CustomerCenterOptions$Builder.build();
        customerCenterOptions = CustomerCenterOptions$Builder.build(..);
        new CompatComposeView(..).init();
        return;
    }

    public CustomerCenterView(Context p0, AttributeSet p1, int p2) {
        p0.getClass();
        new CompatComposeView(p0, p1, p2);
        new CustomerCenterView$internalListener$1(new CompatComposeView(..));
        internalListener = new CustomerCenterView$internalListener$1(..);
        new CustomerCenterOptions$Builder();
        CustomerCenterOptions$Builder.setListener(new CustomerCenterView$internalListener$1(..));
        CustomerCenterOptions$Builder.build();
        customerCenterOptions = CustomerCenterOptions$Builder.build(..);
        new CompatComposeView(..).init();
        return;
    }

    public CustomerCenterView(Context p0, CustomerCenterListener p1) {
        p0.getClass();
        new CustomerCenterView(p0, p1, 0, 4, 0);
        return;
    }

    public CustomerCenterView(Context p0, CustomerCenterListener p1, Function0 p2) {
        p0.getClass();
        new CompatComposeView(p0, 0, 0, 6, 0);
        new CustomerCenterView$internalListener$1(new CompatComposeView(..));
        internalListener = new CustomerCenterView$internalListener$1(..);
        new CustomerCenterOptions$Builder();
        CustomerCenterOptions$Builder.setListener(new CustomerCenterView$internalListener$1(..));
        CustomerCenterOptions$Builder.build();
        customerCenterOptions = CustomerCenterOptions$Builder.build(..);
        customerCenterListener = p1;
        dismissHandler = p2;
        new CompatComposeView(..).init();
        return;
    }

    public CustomerCenterView(Context p0, CustomerCenterListener p1, Function0 p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_b;
      L_b:
        new CustomerCenterView(p0, 0, 0);
        return;
    }

    public CustomerCenterView(Context p0, Function0 p1) {
        p0.getClass();
        new CustomerCenterView(p0, 0, p1);
        return;
    }

    public CustomerCenterView(Context p0, Function0 p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new CustomerCenterView(p0, 0);
        return;
    }

    public static final void access$dismiss(CustomerCenterView p0) {
        p0.dismiss();
        return;
    }

    public static final CustomerCenterListener access$getCustomerCenterListener$p(CustomerCenterView p0) {
        return customerCenterListener;
    }

    public static final CustomerCenterOptions access$getCustomerCenterOptions$p(CustomerCenterView p0) {
        return customerCenterOptions;
    }

    private final void dismiss() {
        if (if-eqz(dismissHandler)) goto L_7;
        dismissHandler.invoke();
      L_7:
        CompatComposeView.destroy();
        return;
    }

    private final void init() {
        Logger.INSTANCE.d("Initialized CustomerCenterView");
        return;
    }

    public void Content(yo0 p0, int p1) {
        p0.e0(1372663828);
        new CustomerCenterView$Content$1(this);
        i13.E(1061986288, new CustomerCenterView$Content$1(..), p0);
        RevenueCatThemeKt.RevenueCatTheme(i13.E(..), p0, 6);
        p0.q(0);
        return;
    }

    public void onBackPressed() {
        if (if-eqz(dismissHandler)) goto L_a;
        CustomerCenterView.dismiss();
      L_a:
      L_b:
        if (if-nez(0)) goto L_10;
        CompatComposeView.onBackPressed();
      L_10:
        return;
    }

    public final void setCustomerCenterListener(CustomerCenterListener p0) {
        customerCenterListener = p0;
        return;
    }

    public final void setDismissHandler(Function0 p0) {
        dismissHandler = p0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.OriginalTemplatePaywallFooterView
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

public class OriginalTemplatePaywallFooterView extends FrameLayout {
    public static final int $stable = 8;
    private Function0 dismissHandler;
    private boolean initialCondensed;
    private FontProvider initialFontProvider;
    private OfferingSelection$IdAndPresentedOfferingContext initialOfferingInfo;
    private PaywallListener internalListener;
    private PaywallListener listener;
    private final uy3 paywallOptionsState;

    public OriginalTemplatePaywallFooterView(Context p0) {
        p0.getClass();
        new OriginalTemplatePaywallFooterView(p0, 0, 0, 0, 0, 0, 62, 0);
        return;
    }

    public OriginalTemplatePaywallFooterView(Context p0, AttributeSet p1) {
        p0.getClass();
        new FrameLayout(p0, p1);
        new OriginalTemplatePaywallFooterView$paywallOptionsState$1(new FrameLayout(..));
        new PaywallOptions$Builder(new OriginalTemplatePaywallFooterView$paywallOptionsState$1(..));
        new PaywallOptions$Builder(..).build();
        h.g(PaywallOptions$Builder.build(..));
        paywallOptionsState = h.g(..);
        new OriginalTemplatePaywallFooterView$internalListener$1(new FrameLayout(..));
        internalListener = new OriginalTemplatePaywallFooterView$internalListener$1(..);
        new FrameLayout(..).init(p0, p1);
        return;
    }

    public OriginalTemplatePaywallFooterView(Context p0, AttributeSet p1, int p2) {
        p0.getClass();
        new FrameLayout(p0, p1, p2);
        new OriginalTemplatePaywallFooterView$paywallOptionsState$1(new FrameLayout(..));
        new PaywallOptions$Builder(new OriginalTemplatePaywallFooterView$paywallOptionsState$1(..));
        new PaywallOptions$Builder(..).build();
        h.g(PaywallOptions$Builder.build(..));
        paywallOptionsState = h.g(..);
        new OriginalTemplatePaywallFooterView$internalListener$1(new FrameLayout(..));
        internalListener = new OriginalTemplatePaywallFooterView$internalListener$1(..);
        new FrameLayout(..).init(p0, p1);
        return;
    }

    public OriginalTemplatePaywallFooterView(Context p0, Offering p1) {
        p0.getClass();
        new OriginalTemplatePaywallFooterView(p0, p1, 0, 0, 0, 0, 60, 0);
        return;
    }

    public OriginalTemplatePaywallFooterView(Context p0, Offering p1, PaywallListener p2) {
        p0.getClass();
        new OriginalTemplatePaywallFooterView(p0, p1, p2, 0, 0, 0, 56, 0);
        return;
    }

    public OriginalTemplatePaywallFooterView(Context p0, Offering p1, PaywallListener p2, FontProvider p3) {
        p0.getClass();
        new OriginalTemplatePaywallFooterView(p0, p1, p2, p3, 0, 0, 48, 0);
        return;
    }

    public OriginalTemplatePaywallFooterView(Context p0, Offering p1, PaywallListener p2, FontProvider p3, boolean p4) {
        p0.getClass();
        new OriginalTemplatePaywallFooterView(p0, p1, p2, p3, p4, 0, 32, 0);
        return;
    }

    public OriginalTemplatePaywallFooterView(Context p0, Offering p1, PaywallListener p2, FontProvider p3, boolean p4, Function0 p5) {
        p0.getClass();
        new FrameLayout(p0);
        new OriginalTemplatePaywallFooterView$paywallOptionsState$1(new FrameLayout(..));
        new PaywallOptions$Builder(new OriginalTemplatePaywallFooterView$paywallOptionsState$1(..));
        new PaywallOptions$Builder(..).build();
        h.g(PaywallOptions$Builder.build(..));
        paywallOptionsState = h.g(..);
        new OriginalTemplatePaywallFooterView$internalListener$1(new FrameLayout(..));
        internalListener = new OriginalTemplatePaywallFooterView$internalListener$1(..);
        new FrameLayout(..).setPaywallListener(p2);
        new FrameLayout(..).setDismissHandler(p5);
        if (if-eqz(p1)) goto L_2f;
        p1.getIdentifier();
      L_2f:
      L_30:
        new FrameLayout(..).setOfferingId(0);
        initialFontProvider = p3;
        initialCondensed = p4;
        new FrameLayout(..).init(p0, 0);
        return;
    }

    public OriginalTemplatePaywallFooterView(Context p0, Offering p1, PaywallListener p2, FontProvider p3, boolean p4, Function0 p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        if (if-eqz(p7)) goto L_10;
      L_10:
        if (if-eqz(p7)) goto L_15;
      L_15:
        if (if-eqz(p6)) goto L_1a;
      L_1a:
        new OriginalTemplatePaywallFooterView(p0, 0, 0, 0, 0, 0);
        return;
    }

    public static final Function0 access$getDismissHandler$p(OriginalTemplatePaywallFooterView p0) {
        return dismissHandler;
    }

    public static final boolean access$getInitialCondensed$p(OriginalTemplatePaywallFooterView p0) {
        return initialCondensed;
    }

    public static final PaywallListener access$getListener$p(OriginalTemplatePaywallFooterView p0) {
        return listener;
    }

    public static final uy3 access$getPaywallOptionsState$p(OriginalTemplatePaywallFooterView p0) {
        return paywallOptionsState;
    }

    private final PaywallOptions getPaywallOptions() {
        paywallOptionsState.getValue();
        return zt5.getValue(..);
    }

    private final void init(Context p0, AttributeSet p1) {
        OriginalTemplatePaywallFooterView.parseAttributes(p0, p1);
        new OriginalTemplatePaywallFooterView$init$1(this);
        new PaywallOptions$Builder(new OriginalTemplatePaywallFooterView$init$1(..));
        new PaywallOptions$Builder(..).setListener(internalListener);
        PaywallOptions$Builder.setFontProvider(initialFontProvider);
        PaywallOptions$Builder.setOfferingIdAndPresentedOfferingContext$revenuecatui_defaultsRelease(initialOfferingInfo);
        PaywallOptions$Builder.build();
        OriginalTemplatePaywallFooterView.setPaywallOptions(PaywallOptions$Builder.build(..));
        new OriginalTemplatePaywallFooterView$init$2(p0, this);
        ViewGroup.addView(new OriginalTemplatePaywallFooterView$init$2(..));
        return;
    }

    private final void parseAttributes(Context p0, AttributeSet p1) {
        R$styleable.PaywallFooterView.getClass();
        PaywallViewAttributesReader$Companion.parseAttributes(p0, p1, R$styleable.PaywallFooterView);
        if (if-nez(PaywallViewAttributesReader$Companion.parseAttributes(..))) goto L_e;
      L_e:
        PaywallViewAttributesReader$PaywallViewAttributes.component1();
        PaywallViewAttributesReader$PaywallViewAttributes.component2();
        PaywallViewAttributesReader$PaywallViewAttributes.component4();
        if (if-eqz(PaywallViewAttributesReader$PaywallViewAttributes.component1(..))) goto L_23;
        new OfferingSelection$IdAndPresentedOfferingContext(PaywallViewAttributesReader$PaywallViewAttributes.component1(..), 0);
      L_23:
        initialOfferingInfo = new OfferingSelection$IdAndPresentedOfferingContext(..);
        initialFontProvider = PaywallViewAttributesReader$PaywallViewAttributes.component2(..);
        if (if-eqz(PaywallViewAttributesReader$PaywallViewAttributes.component4(..))) goto L_2f;
        Boolean.booleanValue();
        initialCondensed = Boolean.booleanValue(..);
      L_2f:
        return;
    }

    private final void setPaywallOptions(PaywallOptions p0) {
        paywallOptionsState.setValue(p0);
        return;
    }

    public final void setDismissHandler(Function0 p0) {
        dismissHandler = p0;
        return;
    }

    public final void setFontProvider(FontProvider p0) {
        OriginalTemplatePaywallFooterView.getPaywallOptions();
        PaywallOptions.copy$revenuecatui_defaultsRelease$default(OriginalTemplatePaywallFooterView.getPaywallOptions(..), 0, 0, p0, 0, 0, 0, 0, 0, 0, 0, 0, 2043, 0);
        OriginalTemplatePaywallFooterView.setPaywallOptions(PaywallOptions.copy$revenuecatui_defaultsRelease$default(..));
        return;
    }

    public final void setOfferingId(String p0) {
        if (if-nez(p0)) goto L_8;
      L_8:
        new OfferingSelection$IdAndPresentedOfferingContext(OfferingSelection$None.INSTANCE, 0);
      L_f:
        OriginalTemplatePaywallFooterView.getPaywallOptions();
        PaywallOptions.copy$revenuecatui_defaultsRelease$default(OriginalTemplatePaywallFooterView.getPaywallOptions(..), new OfferingSelection$IdAndPresentedOfferingContext(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2046, 0);
        OriginalTemplatePaywallFooterView.setPaywallOptions(PaywallOptions.copy$revenuecatui_defaultsRelease$default(..));
        return;
    }

    public final void setOfferingIdAndPresentedOfferingContext(String p0, PresentedOfferingContext p1) {
        if (if-nez(p0)) goto L_21;
        OriginalTemplatePaywallFooterView.getPaywallOptions();
        PaywallOptions.copy$revenuecatui_defaultsRelease$default(OriginalTemplatePaywallFooterView.getPaywallOptions(..), OfferingSelection$None.INSTANCE, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2046, 0);
        OriginalTemplatePaywallFooterView.setPaywallOptions(PaywallOptions.copy$revenuecatui_defaultsRelease$default(..));
        return;
      L_21:
        OriginalTemplatePaywallFooterView.getPaywallOptions();
        new OfferingSelection$IdAndPresentedOfferingContext(PaywallOptions.copy$revenuecatui_defaultsRelease$default(..), p1);
        PaywallOptions.copy$revenuecatui_defaultsRelease$default(OriginalTemplatePaywallFooterView.getPaywallOptions(..), new OfferingSelection$IdAndPresentedOfferingContext(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2046, 0);
        OriginalTemplatePaywallFooterView.setPaywallOptions(PaywallOptions.copy$revenuecatui_defaultsRelease$default(..));
        return;
    }

    public final void setPaywallListener(PaywallListener p0) {
        listener = p0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.PaywallFooterView
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

public class PaywallFooterView extends OriginalTemplatePaywallFooterView {
    public static final int $stable;

    public PaywallFooterView(Context p0) {
        p0.getClass();
        new PaywallFooterView(p0, 0, 0, 0, 0, 0, 62, 0);
        return;
    }

    public PaywallFooterView(Context p0, AttributeSet p1) {
        p0.getClass();
        new PaywallFooterView(p0, p1, 0);
        return;
    }

    public PaywallFooterView(Context p0, AttributeSet p1, int p2) {
        p0.getClass();
        new OriginalTemplatePaywallFooterView(p0, p1, p2);
        return;
    }

    public PaywallFooterView(Context p0, Offering p1) {
        p0.getClass();
        new PaywallFooterView(p0, p1, 0, 0, 0, 0, 60, 0);
        return;
    }

    public PaywallFooterView(Context p0, Offering p1, PaywallListener p2) {
        p0.getClass();
        new PaywallFooterView(p0, p1, p2, 0, 0, 0, 56, 0);
        return;
    }

    public PaywallFooterView(Context p0, Offering p1, PaywallListener p2, FontProvider p3) {
        p0.getClass();
        new PaywallFooterView(p0, p1, p2, p3, 0, 0, 48, 0);
        return;
    }

    public PaywallFooterView(Context p0, Offering p1, PaywallListener p2, FontProvider p3, boolean p4) {
        p0.getClass();
        new PaywallFooterView(p0, p1, p2, p3, p4, 0, 32, 0);
        return;
    }

    public PaywallFooterView(Context p0, Offering p1, PaywallListener p2, FontProvider p3, boolean p4, Function0 p5) {
        p0.getClass();
        new PaywallFooterView(p0, 0);
        return;
    }

    public PaywallFooterView(Context p0, Offering p1, PaywallListener p2, FontProvider p3, boolean p4, Function0 p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        if (if-eqz(p7)) goto L_10;
      L_10:
        if (if-eqz(p7)) goto L_15;
      L_15:
        if (if-eqz(p6)) goto L_1a;
      L_1a:
        new PaywallFooterView(p0, 0, 0, 0, 0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.PaywallView
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

public final class PaywallView extends CompatComposeView {
    public static final int $stable = 8;
    private Function0 dismissHandler;
    private FontProvider initialFontProvider;
    private OfferingSelection$IdAndPresentedOfferingContext initialOfferingInfo;
    private PaywallListener internalListener;
    private PaywallListener listener;
    private final uy3 paywallOptionsState;
    private PaywallPurchaseLogic purchaseLogic;
    private Boolean shouldDisplayDismissButton;

    public PaywallView(Context p0) {
        p0.getClass();
        new PaywallView(p0, 0, 0, 0, 0, 0, 0, 126, 0);
        return;
    }

    public PaywallView(Context p0, AttributeSet p1) {
        p0.getClass();
        new CompatComposeView(p0, p1, 0, 4, 0);
        new PaywallView$paywallOptionsState$1(new CompatComposeView(..));
        new PaywallOptions$Builder(new PaywallView$paywallOptionsState$1(..));
        new PaywallOptions$Builder(..).build();
        h.g(PaywallOptions$Builder.build(..));
        paywallOptionsState = h.g(..);
        new PaywallView$internalListener$1(new CompatComposeView(..));
        internalListener = new PaywallView$internalListener$1(..);
        new CompatComposeView(..).init(p0, p1);
        return;
    }

    public PaywallView(Context p0, AttributeSet p1, int p2) {
        p0.getClass();
        new CompatComposeView(p0, p1, p2);
        new PaywallView$paywallOptionsState$1(new CompatComposeView(..));
        new PaywallOptions$Builder(new PaywallView$paywallOptionsState$1(..));
        new PaywallOptions$Builder(..).build();
        h.g(PaywallOptions$Builder.build(..));
        paywallOptionsState = h.g(..);
        new PaywallView$internalListener$1(new CompatComposeView(..));
        internalListener = new PaywallView$internalListener$1(..);
        new CompatComposeView(..).init(p0, p1);
        return;
    }

    public PaywallView(Context p0, Offering p1) {
        p0.getClass();
        new PaywallView(p0, p1, 0, 0, 0, 0, 0, 124, 0);
        return;
    }

    public PaywallView(Context p0, Offering p1, PaywallListener p2) {
        p0.getClass();
        new PaywallView(p0, p1, p2, 0, 0, 0, 0, 120, 0);
        return;
    }

    public PaywallView(Context p0, Offering p1, PaywallListener p2, FontProvider p3) {
        p0.getClass();
        new PaywallView(p0, p1, p2, p3, 0, 0, 0, 112, 0);
        return;
    }

    public PaywallView(Context p0, Offering p1, PaywallListener p2, FontProvider p3, Boolean p4) {
        p0.getClass();
        new PaywallView(p0, p1, p2, p3, p4, 0, 0, 96, 0);
        return;
    }

    public PaywallView(Context p0, Offering p1, PaywallListener p2, FontProvider p3, Boolean p4, PaywallPurchaseLogic p5) {
        p0.getClass();
        new PaywallView(p0, p1, p2, p3, p4, p5, 0, 64, 0);
        return;
    }

    public PaywallView(Context p0, Offering p1, PaywallListener p2, FontProvider p3, Boolean p4, PaywallPurchaseLogic p5, Function0 p6) {
        p0.getClass();
        new CompatComposeView(p0, 0, 0, 6, 0);
        new PaywallView$paywallOptionsState$1(new CompatComposeView(..));
        new PaywallOptions$Builder(new PaywallView$paywallOptionsState$1(..));
        new PaywallOptions$Builder(..).build();
        h.g(PaywallOptions$Builder.build(..));
        paywallOptionsState = h.g(..);
        new PaywallView$internalListener$1(new CompatComposeView(..));
        internalListener = new PaywallView$internalListener$1(..);
        new CompatComposeView(..).setPaywallListener(p2);
        new CompatComposeView(..).setDismissHandler(p6);
        new CompatComposeView(..).setPurchaseLogic(p5);
        if (if-eqz(p1)) goto L_3d;
        p1.getIdentifier();
        p1.getPresentedOfferingContext();
        new CompatComposeView(..).setOfferingId(Offering.getIdentifier(..), Offering.getPresentedOfferingContext(..));
      L_3d:
        shouldDisplayDismissButton = p4;
        initialFontProvider = p3;
        new CompatComposeView(..).init(p0, 0);
        return;
    }

    public PaywallView(Context p0, Offering p1, PaywallListener p2, FontProvider p3, Boolean p4, PaywallPurchaseLogic p5, Function0 p6, int p7, DefaultConstructorMarker p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p8)) goto L_b;
      L_b:
        if (if-eqz(p8)) goto L_10;
      L_10:
        if (if-eqz(p8)) goto L_15;
      L_15:
        if (if-eqz(p8)) goto L_1a;
      L_1a:
        if (if-eqz(p7)) goto L_1f;
      L_1f:
        new PaywallView(p0, 0, 0, 0, 0, 0, 0);
        return;
    }

    public PaywallView(Context p0, Offering p1, PaywallListener p2, FontProvider p3, Boolean p4, Function0 p5) {
        p0.getClass();
        new PaywallView(p0, p1, p2, p3, p4, 0, p5);
        return;
    }

    private static final PaywallOptions Content$lambda$4(uy3 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    public static final PaywallOptions access$Content$lambda$4(uy3 p0) {
        PaywallView.Content$lambda$4(p0);
        return PaywallView.Content$lambda$4(..);
    }

    public static final void access$dismiss(PaywallView p0) {
        p0.dismiss();
        return;
    }

    public static final PaywallListener access$getListener$p(PaywallView p0) {
        return listener;
    }

    private final void dismiss() {
        if (if-eqz(dismissHandler)) goto L_7;
        dismissHandler.invoke();
      L_7:
        return;
    }

    private final PaywallOptions getPaywallOptions() {
        paywallOptionsState.getValue();
        return zt5.getValue(..);
    }

    private final void init(Context p0, AttributeSet p1) {
        PaywallView.parseAttributes(p0, p1);
        new PaywallView$init$1(this);
        new PaywallOptions$Builder(new PaywallView$init$1(..));
        new PaywallOptions$Builder(..).setListener(internalListener);
        PaywallOptions$Builder.setFontProvider(initialFontProvider);
        PaywallOptions$Builder.setOfferingIdAndPresentedOfferingContext$revenuecatui_defaultsRelease(initialOfferingInfo);
        if (if-eqz(shouldDisplayDismissButton)) goto L_28;
        shouldDisplayDismissButton.booleanValue();
      L_28:
      L_29:
        PaywallOptions$Builder.setShouldDisplayDismissButton(0);
        PaywallOptions$Builder.setPurchaseLogic(purchaseLogic);
        PaywallOptions$Builder.build();
        PaywallView.setPaywallOptions(PaywallOptions$Builder.build(..));
        return;
    }

    private final void parseAttributes(Context p0, AttributeSet p1) {
        R$styleable.PaywallView.getClass();
        PaywallViewAttributesReader$Companion.parseAttributes(p0, p1, R$styleable.PaywallView);
        if (if-nez(PaywallViewAttributesReader$Companion.parseAttributes(..))) goto L_e;
        return;
      L_e:
        PaywallViewAttributesReader$PaywallViewAttributes.component1();
        PaywallViewAttributesReader$PaywallViewAttributes.component2();
        PaywallViewAttributesReader$PaywallViewAttributes.component3();
        if (if-eqz(PaywallViewAttributesReader$PaywallViewAttributes.component1(..))) goto L_23;
        new OfferingSelection$IdAndPresentedOfferingContext(PaywallViewAttributesReader$PaywallViewAttributes.component1(..), 0);
      L_23:
        initialOfferingInfo = new OfferingSelection$IdAndPresentedOfferingContext(..);
        initialFontProvider = PaywallViewAttributesReader$PaywallViewAttributes.component2(..);
        shouldDisplayDismissButton = PaywallViewAttributesReader$PaywallViewAttributes.component3(..);
        return;
    }

    public static void setOfferingId$default(PaywallView p0, String p1, PresentedOfferingContext p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        p0.setOfferingId(p1, 0);
        return;
    }

    private final void setPaywallOptions(PaywallOptions p0) {
        paywallOptionsState.setValue(p0);
        return;
    }

    public void Content(yo0 p0, int p1) {
        p0.e0(1456977972);
        p0.e0(502102285);
        p0.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1b;
        p0.o0(paywallOptionsState);
      L_1b:
        p0.q(0);
        new PaywallView$Content$1(paywallOptionsState);
        i13.E(226220304, new PaywallView$Content$1(..), p0);
        RevenueCatThemeKt.RevenueCatTheme(i13.E(..), p0, 6);
        p0.q(0);
        return;
    }

    public void onBackPressed() {
        if (if-eqz(dismissHandler)) goto L_a;
        PaywallView.dismiss();
      L_a:
      L_b:
        if (if-nez(0)) goto L_10;
        CompatComposeView.onBackPressed();
      L_10:
        return;
    }

    public final void setCustomVariables(Map p0) {
        p0.getClass();
        CustomVariableKeyValidator.INSTANCE.validateAndFilter(p0);
        PaywallView.getPaywallOptions();
        PaywallOptions.copy$revenuecatui_defaultsRelease$default(PaywallView.getPaywallOptions(..), 0, 0, 0, 0, 0, 0, 0, 0, CustomVariableKeyValidator.validateAndFilter(..), 0, 0, 1791, 0);
        PaywallView.setPaywallOptions(PaywallOptions.copy$revenuecatui_defaultsRelease$default(..));
        return;
    }

    public final void setDismissHandler(Function0 p0) {
        dismissHandler = p0;
        return;
    }

    public final void setDisplayDismissButton(boolean p0) {
        PaywallView.getPaywallOptions();
        PaywallOptions.copy$revenuecatui_defaultsRelease$default(PaywallView.getPaywallOptions(..), 0, p0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2045, 0);
        PaywallView.setPaywallOptions(PaywallOptions.copy$revenuecatui_defaultsRelease$default(..));
        return;
    }

    public final void setFontProvider(FontProvider p0) {
        PaywallView.getPaywallOptions();
        PaywallOptions.copy$revenuecatui_defaultsRelease$default(PaywallView.getPaywallOptions(..), 0, 0, p0, 0, 0, 0, 0, 0, 0, 0, 0, 2043, 0);
        PaywallView.setPaywallOptions(PaywallOptions.copy$revenuecatui_defaultsRelease$default(..));
        return;
    }

    public final void setOfferingId(String p0) {
        PaywallView.setOfferingId$default(this, p0, 0, 2, 0);
        return;
    }

    public final void setOfferingId(String p0, PresentedOfferingContext p1) {
        if (if-nez(p0)) goto L_8;
      L_8:
        new OfferingSelection$IdAndPresentedOfferingContext(OfferingSelection$None.INSTANCE, p1);
      L_10:
        PaywallView.getPaywallOptions();
        PaywallOptions.copy$revenuecatui_defaultsRelease$default(PaywallView.getPaywallOptions(..), new OfferingSelection$IdAndPresentedOfferingContext(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2046, 0);
        PaywallView.setPaywallOptions(PaywallOptions.copy$revenuecatui_defaultsRelease$default(..));
        return;
    }

    public final void setPaywallListener(PaywallListener p0) {
        listener = p0;
        return;
    }

    public final void setPurchaseLogic(PaywallPurchaseLogic p0) {
        purchaseLogic = p0;
        PaywallView.getPaywallOptions();
        PaywallOptions.copy$revenuecatui_defaultsRelease$default(PaywallView.getPaywallOptions(..), 0, 0, 0, 0, p0, 0, 0, 0, 0, 0, 0, 2031, 0);
        PaywallView.setPaywallOptions(PaywallOptions.copy$revenuecatui_defaultsRelease$default(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.PaywallViewAttributesReader
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

public final class PaywallViewAttributesReader {
    public static final int $stable = 0;
    public static final PaywallViewAttributesReader$Companion Companion = null;
    public static final boolean DEFAULT_CONDENSED = false;
    private static final Map styleablesByStyleSet;

    static <clinit>() {
        new PaywallViewAttributesReader$Companion(0);
        Companion = new PaywallViewAttributesReader$Companion(..);
        Integer.valueOf(R$styleable.PaywallView_offeringIdentifier);
        new Pair(PaywallViewAttributesReader$Companion$Attributes.OfferingId, Integer.valueOf(..));
        Integer.valueOf(R$styleable.PaywallView_shouldDisplayDismissButton);
        new Pair(PaywallViewAttributesReader$Companion$Attributes.ShouldDisplayDismissButton, Integer.valueOf(..));
        Integer.valueOf(R$styleable.PaywallView_android_fontFamily);
        new Pair(PaywallViewAttributesReader$Companion$Attributes.FontFamily, Integer.valueOf(..));
        c.f(Pair.<init>(..));
        new Pair(R$styleable.PaywallView, c.f(..));
        Integer.valueOf(R$styleable.PaywallFooterView_offeringIdentifier);
        new Pair(PaywallViewAttributesReader$Companion$Attributes.OfferingId, Integer.valueOf(..));
        Integer.valueOf(R$styleable.PaywallFooterView_android_fontFamily);
        new Pair(PaywallViewAttributesReader$Companion$Attributes.FontFamily, Integer.valueOf(..));
        c.f(Pair.<init>(..));
        new Pair(R$styleable.PaywallFooterView, c.f(..));
        c.f(Pair.<init>(..));
        styleablesByStyleSet = c.f(..);
        return;
    }

    public PaywallViewAttributesReader() {
        new Object();
        return;
    }

    public static final Map access$getStyleablesByStyleSet$cp() {
        return PaywallViewAttributesReader.styleablesByStyleSet;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.RevenueCatThemeKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

public final class RevenueCatThemeKt {
    public static final void RevenueCatTheme(Function2 p0, yo0 p1, int p2) {
        p0.getClass();
        p1.g0(450518819);
        if (if-nez(450518819)) goto L_21;
        p1.h(p0);
        if (if-eqz(gp0.h(..))) goto L_1e;
      L_1e:
      L_1f:
      L_21:
      L_22:
        if (if-ne(v2, 2)) goto L_31;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_2d;
      L_2d:
        p1.Y();
      L_31:
        ls2.z(p1);
        if (if-eqz(ls2.z(..))) goto L_4a;
        gl0.c(0L, v9, 0L, v11, 0L, v13, 0L, v15, 0L, v17, 0L, v19, -1);
      L_4a:
        gl0.g(0L, v9, 0L, v11, 0L, v13, 0L, v15, 0L, v17, 0L, v19, -1);
      L_4e:
        dn3.b(gl0.g(..), 0, 0, p0, p1, v5, 6);
      L_59:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_66;
        new RevenueCatThemeKt$RevenueCatTheme$1(p0, p2);
        d = new RevenueCatThemeKt$RevenueCatTheme$1(..);
      L_66:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.CompatComposeView$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

final class CompatComposeView$Companion {
    private CompatComposeView$Companion() {
        new Object();
        return;
    }

    public CompatComposeView$Companion(DefaultConstructorMarker p0) {
        new CompatComposeView$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.CompatComposeView$ViewLifecycleOwner
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

final class CompatComposeView$ViewLifecycleOwner {
    private final Activity activity;
    private Application$ActivityLifecycleCallbacks activityLifecycleCallbacks;
    private final p lifecycleRegistry;

    public CompatComposeView$ViewLifecycleOwner(Activity p0) {
        new Object();
        activity = p0;
        new p(new Object(..), 1);
        lifecycleRegistry = new p(..);
        if (if-eqz(p0)) goto L_1f;
        new CompatComposeView$ViewLifecycleOwner$1$1(p0, new Object(..));
        p0.getApplication();
        if (if-eqz(Activity.getApplication(..))) goto L_1d;
        Activity.getApplication(..).registerActivityLifecycleCallbacks(new CompatComposeView$ViewLifecycleOwner$1$1(..));
      L_1d:
        activityLifecycleCallbacks = new CompatComposeView$ViewLifecycleOwner$1$1(..);
      L_1f:
        return;
    }

    public final void destroy() {
        if (if-ne(c, Lifecycle$State.d)) goto L_9;
        return;
      L_9:
        if (if-eqz(activityLifecycleCallbacks)) goto L_1d;
        if (if-eqz(activity)) goto L_1a;
        activity.getApplication();
        if (if-eqz(Activity.getApplication(..))) goto L_1a;
        Activity.getApplication(..).unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
      L_1a:
        activityLifecycleCallbacks = 0;
      L_1d:
        c.b(Lifecycle$State.v);
        if (if-eqz(Lifecycle$State.b(..))) goto L_30;
        lifecycleRegistry.c(Lifecycle$Event.ON_STOP);
      L_30:
        lifecycleRegistry.c(Lifecycle$Event.ON_DESTROY);
        return;
    }

    public Lifecycle getLifecycle() {
        return lifecycleRegistry;
    }

    public final void onAttachedToWindow() {
        lifecycleRegistry.c(Lifecycle$Event.ON_CREATE);
        lifecycleRegistry.c(Lifecycle$Event.ON_START);
        return;
    }

    public final void onDetachedFromWindow() {
        CompatComposeView$ViewLifecycleOwner.destroy();
        return;
    }

    public final void onWindowFocusChanged(boolean p0) {
        if (if-eqz(p0)) goto L_a;
        lifecycleRegistry.c(Lifecycle$Event.ON_RESUME);
        return;
      L_a:
        lifecycleRegistry.c(Lifecycle$Event.ON_PAUSE);
        return;
    }

    public final void onWindowVisibilityChanged(int p0) {
        if (if-nez(p0)) goto L_a;
        lifecycleRegistry.c(Lifecycle$Event.ON_START);
        return;
      L_a:
        lifecycleRegistry.c(Lifecycle$Event.ON_STOP);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.CompatComposeView$ViewLifecycleOwner$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

public final class CompatComposeView$ViewLifecycleOwner$1$1 {
    final Activity $act;
    final CompatComposeView$ViewLifecycleOwner this$0;

    public CompatComposeView$ViewLifecycleOwner$1$1(Activity p0, CompatComposeView$ViewLifecycleOwner p1) {
        $act = p0;
        this$0 = p1;
        new Object();
        return;
    }

    public void onActivityCreated(Activity p0, Bundle p1) {
        p0.getClass();
        return;
    }

    public void onActivityDestroyed(Activity p0) {
        p0.getClass();
        if (if-ne(p0, $act)) goto L_c;
        this$0.destroy();
      L_c:
        return;
    }

    public void onActivityPaused(Activity p0) {
        p0.getClass();
        return;
    }

    public void onActivityResumed(Activity p0) {
        p0.getClass();
        return;
    }

    public void onActivitySaveInstanceState(Activity p0, Bundle p1) {
        p0.getClass();
        p1.getClass();
        return;
    }

    public void onActivityStarted(Activity p0) {
        p0.getClass();
        return;
    }

    public void onActivityStopped(Activity p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.CompatComposeView$lifecycle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

public final class CompatComposeView$lifecycle$1 extends Lifecycle {
    public CompatComposeView$lifecycle$1() {
        new Lifecycle();
        return;
    }

    public void addObserver(dc3 p0) {
        p0.getClass();
        Logger.INSTANCE.e("CompatComposeView: Attempted to add a LifecycleObserver when no LifecycleOwner is set.");
        return;
    }

    public Lifecycle$State getCurrentState() {
        return Lifecycle$State.e;
    }

    public void removeObserver(dc3 p0) {
        p0.getClass();
        Logger.INSTANCE.e("CompatComposeView: Attempted to remove LifecycleObserver when no LifecycleOwner is set.");
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.CompatComposeView$lifecycleObserver$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

public final class CompatComposeView$lifecycleObserver$1 {
    final CompatComposeView this$0;

    public CompatComposeView$lifecycleObserver$1(CompatComposeView p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public void onDestroy(ec3 p0) {
        p0.getClass();
        CompatComposeView.access$onDestroy(this$0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.CustomerCenterView$Content$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

final class CustomerCenterView$Content$1 extends Lambda {
    final CustomerCenterView this$0;

    public CustomerCenterView$Content$1(CustomerCenterView p0) {
        this$0 = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CustomerCenterView$Content$1.invoke(p0, Number.intValue(..));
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
        CustomerCenterView.access$getCustomerCenterOptions$p(this$0);
        p0.e0(573881428);
        p0.h(this$0);
        p0.Q();
        if (if-nez(gp0.h(..))) goto L_34;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_3c;
      L_34:
        new CustomerCenterView$Content$1$1$1(this$0);
        p0.o0(new CustomerCenterView$Content$1$1$1(..));
      L_3c:
        p0.q(0);
        CustomerCenterKt.CustomerCenter(0, CustomerCenterView.access$getCustomerCenterOptions$p(..), new CustomerCenterView$Content$1$1$1(..), p0, 0, 1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.CustomerCenterView$Content$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

final class CustomerCenterView$Content$1$1$1 extends Lambda {
    final CustomerCenterView this$0;

    public CustomerCenterView$Content$1$1$1(CustomerCenterView p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CustomerCenterView$Content$1$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        CustomerCenterView.access$dismiss(this$0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.CustomerCenterView$internalListener$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

public final class CustomerCenterView$internalListener$1 {
    final CustomerCenterView this$0;

    public CustomerCenterView$internalListener$1(CustomerCenterView p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public void onCustomActionSelected(String p0, String p1) {
        p0.getClass();
        CustomerCenterView.access$getCustomerCenterListener$p(this$0);
        if (if-eqz(CustomerCenterView.access$getCustomerCenterListener$p(..))) goto L_e;
        CustomerCenterListener.onCustomActionSelected(p0, p1);
      L_e:
        return;
    }

    public void onFeedbackSurveyCompleted(String p0) {
        p0.getClass();
        CustomerCenterView.access$getCustomerCenterListener$p(this$0);
        if (if-eqz(CustomerCenterView.access$getCustomerCenterListener$p(..))) goto L_e;
        CustomerCenterListener.onFeedbackSurveyCompleted(p0);
      L_e:
        return;
    }

    public void onManagementOptionSelected(CustomerCenterManagementOption p0) {
        p0.getClass();
        CustomerCenterView.access$getCustomerCenterListener$p(this$0);
        if (if-eqz(CustomerCenterView.access$getCustomerCenterListener$p(..))) goto L_e;
        CustomerCenterListener.onManagementOptionSelected(p0);
      L_e:
        return;
    }

    public void onPromotionalOfferSucceeded(CustomerInfo p0, StoreTransaction p1) {
        p0.getClass();
        p1.getClass();
        CustomerCenterView.access$getCustomerCenterListener$p(this$0);
        if (if-eqz(CustomerCenterView.access$getCustomerCenterListener$p(..))) goto L_11;
        CustomerCenterListener.onPromotionalOfferSucceeded(p0, p1);
      L_11:
        return;
    }

    public void onRestoreCompleted(CustomerInfo p0) {
        p0.getClass();
        CustomerCenterView.access$getCustomerCenterListener$p(this$0);
        if (if-eqz(CustomerCenterView.access$getCustomerCenterListener$p(..))) goto L_e;
        CustomerCenterListener.onRestoreCompleted(p0);
      L_e:
        return;
    }

    public void onRestoreFailed(PurchasesError p0) {
        p0.getClass();
        CustomerCenterView.access$getCustomerCenterListener$p(this$0);
        if (if-eqz(CustomerCenterView.access$getCustomerCenterListener$p(..))) goto L_e;
        CustomerCenterListener.onRestoreFailed(p0);
      L_e:
        return;
    }

    public void onRestoreInitiated(Resumable p0) {
        p0.getClass();
        CustomerCenterView.access$getCustomerCenterListener$p(this$0);
        if (if-eqz(CustomerCenterView.access$getCustomerCenterListener$p(..))) goto L_12;
        CustomerCenterListener.onRestoreInitiated(p0);
      L_12:
      L_13:
        if (if-nez(0)) goto L_1a;
        Resumable.invoke$default(p0, 0, 1, 0);
      L_1a:
        return;
    }

    public void onRestoreStarted() {
        CustomerCenterView.access$getCustomerCenterListener$p(this$0);
        if (if-eqz(CustomerCenterView.access$getCustomerCenterListener$p(..))) goto L_b;
        CustomerCenterListener.onRestoreStarted();
      L_b:
        return;
    }

    public void onShowingManageSubscriptions() {
        CustomerCenterView.access$getCustomerCenterListener$p(this$0);
        if (if-eqz(CustomerCenterView.access$getCustomerCenterListener$p(..))) goto L_b;
        CustomerCenterListener.onShowingManageSubscriptions();
      L_b:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.OriginalTemplatePaywallFooterView$init$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

final class OriginalTemplatePaywallFooterView$init$1 extends Lambda {
    final OriginalTemplatePaywallFooterView this$0;

    public OriginalTemplatePaywallFooterView$init$1(OriginalTemplatePaywallFooterView p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OriginalTemplatePaywallFooterView$init$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        OriginalTemplatePaywallFooterView.access$getDismissHandler$p(this$0);
        if (if-eqz(OriginalTemplatePaywallFooterView.access$getDismissHandler$p(..))) goto L_b;
        Function0.invoke();
      L_b:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.OriginalTemplatePaywallFooterView$init$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

public final class OriginalTemplatePaywallFooterView$init$2 extends CompatComposeView {
    final OriginalTemplatePaywallFooterView this$0;

    public OriginalTemplatePaywallFooterView$init$2(Context p0, OriginalTemplatePaywallFooterView p1) {
        this$0 = p1;
        new CompatComposeView(p0, 0, 0, 6, 0);
        return;
    }

    private static final PaywallOptions Content$lambda$1(uy3 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    public static final PaywallOptions access$Content$lambda$1(uy3 p0) {
        OriginalTemplatePaywallFooterView$init$2.Content$lambda$1(p0);
        return OriginalTemplatePaywallFooterView$init$2.Content$lambda$1(..);
    }

    public void Content(yo0 p0, int p1) {
        p0.e0(951143030);
        p0.e0(-704713074);
        p0.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1f;
        OriginalTemplatePaywallFooterView.access$getPaywallOptionsState$p(this$0);
        p0.o0(OriginalTemplatePaywallFooterView.access$getPaywallOptionsState$p(..));
      L_1f:
        p0.q(0);
        new OriginalTemplatePaywallFooterView$init$2$Content$1(this$0, OriginalTemplatePaywallFooterView.access$getPaywallOptionsState$p(..));
        i13.E(-1757622246, new OriginalTemplatePaywallFooterView$init$2$Content$1(..), p0);
        RevenueCatThemeKt.RevenueCatTheme(i13.E(..), p0, 6);
        p0.q(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.OriginalTemplatePaywallFooterView$init$2$Content$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

final class OriginalTemplatePaywallFooterView$init$2$Content$1 extends Lambda {
    final uy3 $paywallOptions$delegate;
    final OriginalTemplatePaywallFooterView this$0;

    public OriginalTemplatePaywallFooterView$init$2$Content$1(OriginalTemplatePaywallFooterView p0, uy3 p1) {
        this$0 = p0;
        $paywallOptions$delegate = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        OriginalTemplatePaywallFooterView$init$2$Content$1.invoke(p0, Number.intValue(..));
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
        OriginalTemplatePaywallFooterView$init$2.access$Content$lambda$1($paywallOptions$delegate);
        OriginalTemplatePaywallFooterView.access$getInitialCondensed$p(this$0);
        PaywallFooterKt.OriginalTemplatePaywallFooter(OriginalTemplatePaywallFooterView$init$2.access$Content$lambda$1(..), OriginalTemplatePaywallFooterView.access$getInitialCondensed$p(..), 0, p0, 0, 4);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.OriginalTemplatePaywallFooterView$internalListener$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

public final class OriginalTemplatePaywallFooterView$internalListener$1 {
    final OriginalTemplatePaywallFooterView this$0;

    public OriginalTemplatePaywallFooterView$internalListener$1(OriginalTemplatePaywallFooterView p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public void onPurchaseCancelled() {
        OriginalTemplatePaywallFooterView.access$getListener$p(this$0);
        if (if-eqz(OriginalTemplatePaywallFooterView.access$getListener$p(..))) goto L_b;
        PaywallListener.onPurchaseCancelled();
      L_b:
        return;
    }

    public void onPurchaseCompleted(CustomerInfo p0, StoreTransaction p1) {
        p0.getClass();
        p1.getClass();
        OriginalTemplatePaywallFooterView.access$getListener$p(this$0);
        if (if-eqz(OriginalTemplatePaywallFooterView.access$getListener$p(..))) goto L_11;
        PaywallListener.onPurchaseCompleted(p0, p1);
      L_11:
        return;
    }

    public void onPurchaseError(PurchasesError p0) {
        p0.getClass();
        OriginalTemplatePaywallFooterView.access$getListener$p(this$0);
        if (if-eqz(OriginalTemplatePaywallFooterView.access$getListener$p(..))) goto L_e;
        PaywallListener.onPurchaseError(p0);
      L_e:
        return;
    }

    public void onPurchaseStarted(Package p0) {
        p0.getClass();
        OriginalTemplatePaywallFooterView.access$getListener$p(this$0);
        if (if-eqz(OriginalTemplatePaywallFooterView.access$getListener$p(..))) goto L_e;
        PaywallListener.onPurchaseStarted(p0);
      L_e:
        return;
    }

    public void onRestoreCompleted(CustomerInfo p0) {
        p0.getClass();
        OriginalTemplatePaywallFooterView.access$getListener$p(this$0);
        if (if-eqz(OriginalTemplatePaywallFooterView.access$getListener$p(..))) goto L_e;
        PaywallListener.onRestoreCompleted(p0);
      L_e:
        return;
    }

    public void onRestoreError(PurchasesError p0) {
        p0.getClass();
        OriginalTemplatePaywallFooterView.access$getListener$p(this$0);
        if (if-eqz(OriginalTemplatePaywallFooterView.access$getListener$p(..))) goto L_e;
        PaywallListener.onRestoreError(p0);
      L_e:
        return;
    }

    public void onRestoreInitiated(Resumable p0) {
        p0.getClass();
        OriginalTemplatePaywallFooterView.access$getListener$p(this$0);
        if (if-eqz(OriginalTemplatePaywallFooterView.access$getListener$p(..))) goto L_12;
        PaywallListener.onRestoreInitiated(p0);
      L_12:
      L_13:
        if (if-nez(0)) goto L_1a;
        Resumable.invoke$default(p0, 0, 1, 0);
      L_1a:
        return;
    }

    public void onRestoreStarted() {
        OriginalTemplatePaywallFooterView.access$getListener$p(this$0);
        if (if-eqz(OriginalTemplatePaywallFooterView.access$getListener$p(..))) goto L_b;
        PaywallListener.onRestoreStarted();
      L_b:
        return;
    }

    public void onUrlOpened(String p0) {
        p0.getClass();
        OriginalTemplatePaywallFooterView.access$getListener$p(this$0);
        if (if-eqz(OriginalTemplatePaywallFooterView.access$getListener$p(..))) goto L_e;
        PaywallListener.onUrlOpened(p0);
      L_e:
        return;
    }

    public void onWebCheckoutOpened() {
        OriginalTemplatePaywallFooterView.access$getListener$p(this$0);
        if (if-eqz(OriginalTemplatePaywallFooterView.access$getListener$p(..))) goto L_b;
        PaywallListener.onWebCheckoutOpened();
      L_b:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.OriginalTemplatePaywallFooterView$paywallOptionsState$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

final class OriginalTemplatePaywallFooterView$paywallOptionsState$1 extends Lambda {
    final OriginalTemplatePaywallFooterView this$0;

    public OriginalTemplatePaywallFooterView$paywallOptionsState$1(OriginalTemplatePaywallFooterView p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OriginalTemplatePaywallFooterView$paywallOptionsState$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        OriginalTemplatePaywallFooterView.access$getDismissHandler$p(this$0);
        if (if-eqz(OriginalTemplatePaywallFooterView.access$getDismissHandler$p(..))) goto L_b;
        Function0.invoke();
      L_b:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.PaywallView$Content$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

final class PaywallView$Content$1 extends Lambda {
    final uy3 $paywallOptions$delegate;

    public PaywallView$Content$1(uy3 p0) {
        $paywallOptions$delegate = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        PaywallView$Content$1.invoke(p0, Number.intValue(..));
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
        PaywallView.access$Content$lambda$4($paywallOptions$delegate);
        PaywallKt.Paywall(PaywallView.access$Content$lambda$4(..), p0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.PaywallView$init$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

final class PaywallView$init$1 extends Lambda {
    final PaywallView this$0;

    public PaywallView$init$1(PaywallView p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PaywallView$init$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        PaywallView.access$dismiss(this$0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.PaywallView$internalListener$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

public final class PaywallView$internalListener$1 {
    final PaywallView this$0;

    public PaywallView$internalListener$1(PaywallView p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public void onPurchaseCancelled() {
        PaywallView.access$getListener$p(this$0);
        if (if-eqz(PaywallView.access$getListener$p(..))) goto L_b;
        PaywallView.access$getListener$p(..).onPurchaseCancelled();
      L_b:
        return;
    }

    public void onPurchaseCompleted(CustomerInfo p0, StoreTransaction p1) {
        p0.getClass();
        p1.getClass();
        PaywallView.access$getListener$p(this$0);
        if (if-eqz(PaywallView.access$getListener$p(..))) goto L_11;
        PaywallView.access$getListener$p(..).onPurchaseCompleted(p0, p1);
      L_11:
        return;
    }

    public void onPurchaseError(PurchasesError p0) {
        p0.getClass();
        PaywallView.access$getListener$p(this$0);
        if (if-eqz(PaywallView.access$getListener$p(..))) goto L_e;
        PaywallView.access$getListener$p(..).onPurchaseError(p0);
      L_e:
        return;
    }

    public void onPurchasePackageInitiated(Package p0, Resumable p1) {
        p0.getClass();
        p1.getClass();
        PaywallView.access$getListener$p(this$0);
        if (if-eqz(PaywallView.access$getListener$p(..))) goto L_15;
        PaywallView.access$getListener$p(..).onPurchasePackageInitiated(p0, p1);
      L_15:
      L_16:
        if (if-nez(0)) goto L_1d;
        Resumable.invoke$default(p1, 0, 1, 0);
      L_1d:
        return;
    }

    public void onPurchaseStarted(Package p0) {
        p0.getClass();
        PaywallView.access$getListener$p(this$0);
        if (if-eqz(PaywallView.access$getListener$p(..))) goto L_e;
        PaywallView.access$getListener$p(..).onPurchaseStarted(p0);
      L_e:
        return;
    }

    public void onRestoreCompleted(CustomerInfo p0) {
        p0.getClass();
        PaywallView.access$getListener$p(this$0);
        if (if-eqz(PaywallView.access$getListener$p(..))) goto L_e;
        PaywallView.access$getListener$p(..).onRestoreCompleted(p0);
      L_e:
        return;
    }

    public void onRestoreError(PurchasesError p0) {
        p0.getClass();
        PaywallView.access$getListener$p(this$0);
        if (if-eqz(PaywallView.access$getListener$p(..))) goto L_e;
        PaywallView.access$getListener$p(..).onRestoreError(p0);
      L_e:
        return;
    }

    public void onRestoreInitiated(Resumable p0) {
        p0.getClass();
        PaywallView.access$getListener$p(this$0);
        if (if-eqz(PaywallView.access$getListener$p(..))) goto L_12;
        PaywallView.access$getListener$p(..).onRestoreInitiated(p0);
      L_12:
      L_13:
        if (if-nez(0)) goto L_1a;
        Resumable.invoke$default(p0, 0, 1, 0);
      L_1a:
        return;
    }

    public void onRestoreStarted() {
        PaywallView.access$getListener$p(this$0);
        if (if-eqz(PaywallView.access$getListener$p(..))) goto L_b;
        PaywallView.access$getListener$p(..).onRestoreStarted();
      L_b:
        return;
    }

    public void onUrlOpened(String p0) {
        p0.getClass();
        PaywallView.access$getListener$p(this$0);
        if (if-eqz(PaywallView.access$getListener$p(..))) goto L_e;
        PaywallView.access$getListener$p(..).onUrlOpened(p0);
      L_e:
        return;
    }

    public void onWebCheckoutOpened() {
        PaywallView.access$getListener$p(this$0);
        if (if-eqz(PaywallView.access$getListener$p(..))) goto L_b;
        PaywallView.access$getListener$p(..).onWebCheckoutOpened();
      L_b:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.PaywallView$paywallOptionsState$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

final class PaywallView$paywallOptionsState$1 extends Lambda {
    final PaywallView this$0;

    public PaywallView$paywallOptionsState$1(PaywallView p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PaywallView$paywallOptionsState$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        PaywallView.access$dismiss(this$0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.PaywallViewAttributesReader$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

public final class PaywallViewAttributesReader$Companion {
    private PaywallViewAttributesReader$Companion() {
        new Object();
        return;
    }

    public PaywallViewAttributesReader$Companion(DefaultConstructorMarker p0) {
        new PaywallViewAttributesReader$Companion();
        return;
    }

    public final PaywallViewAttributesReader$PaywallViewAttributes parseAttributes(Context p0, AttributeSet p1, int[] p2) {
        p0.getClass();
        p2.getClass();
        if (if-nez(p1)) goto L_a;
        return 0;
      L_a:
        new Object();
        new Object();
        p0.obtainStyledAttributes(p1, p2, 0, 0);
        PaywallViewAttributesReader.access$getStyleablesByStyleSet$cp();
        Map.get(p2);
        if (if-nez(Map.get(..))) goto L_33;
        Logger.INSTANCE.e("Styleable not found for PaywallView");
        Context.obtainStyledAttributes(..).recycle();
        return 0;
      L_33:
        Map.get(PaywallViewAttributesReader$Companion$Attributes.FontFamily);
        if (if-eqz(Map.get(..))) goto L_4a;
        Map.get(..).intValue();
        Context.obtainStyledAttributes(..).getResourceId(Number.intValue(..), 0);
        Integer.valueOf(TypedArray.getResourceId(..));
      L_4a:
      L_4b:
        d = 0;
        Map.get(PaywallViewAttributesReader$Companion$Attributes.OfferingId);
        if (if-eqz(Map.get(..))) goto L_60;
        Map.get(..).intValue();
        Context.obtainStyledAttributes(..).getString(Number.intValue(..));
      L_60:
      L_61:
        d = 0;
        Map.get(PaywallViewAttributesReader$Companion$Attributes.ShouldDisplayDismissButton);
        if (if-eqz(Map.get(..))) goto L_80;
        Map.get(..).intValue();
        Context.obtainStyledAttributes(..).hasValue(Number.intValue(..));
        if (if-eqz(TypedArray.hasValue(..))) goto L_80;
        Context.obtainStyledAttributes(..).getBoolean(Number.intValue(..), 0);
        Boolean.valueOf(TypedArray.getBoolean(..));
      L_80:
      L_81:
        Context.obtainStyledAttributes(..).hasValue(R$styleable.PaywallFooterView_condensed);
        if (if-eqz(TypedArray.hasValue(..))) goto L_94;
        Context.obtainStyledAttributes(..).getBoolean(R$styleable.PaywallFooterView_condensed, 0);
        Boolean.valueOf(TypedArray.getBoolean(..));
      L_94:
      L_95:
        Context.obtainStyledAttributes(..).recycle();
        if (if-eqz(d)) goto L_d4;
        d.intValue();
        if (if-lez(Number.intValue(..))) goto L_a5;
      L_a5:
      L_a6:
        if (if-eqz(0)) goto L_d4;
        0.intValue();
        k55.a(Number.intValue(..), Logger.INSTANCE);
        if (if-nez(k55.a(..))) goto L_ba;
        Logger.INSTANCE.e("Font given for PaywallView not found");
      L_ba:
        new yl3(4);
        e = Logger.INSTANCE;
        VarHandle.storeStoreFence();
        new Object();
        A = new yl3(..);
        VarHandle.storeStoreFence();
        new CustomFontProvider(new Object(..));
      L_d4:
        new PaywallViewAttributesReader$PaywallViewAttributes(d, new CustomFontProvider(..), 0, 0);
        return new PaywallViewAttributesReader$PaywallViewAttributes(..);
      L_de:
        d.recycle();
        throw new CustomFontProvider(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.PaywallViewAttributesReader$Companion$Attributes
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

final class PaywallViewAttributesReader$Companion$Attributes extends Enum {
    private static final PaywallViewAttributesReader$Companion$Attributes[] $VALUES;
    public static final PaywallViewAttributesReader$Companion$Attributes FontFamily;
    public static final PaywallViewAttributesReader$Companion$Attributes OfferingId;
    public static final PaywallViewAttributesReader$Companion$Attributes ShouldDisplayDismissButton;

    private static final PaywallViewAttributesReader$Companion$Attributes[] $values() {
        return v0;
    }

    static <clinit>() {
        new PaywallViewAttributesReader$Companion$Attributes("OfferingId", 0);
        OfferingId = new PaywallViewAttributesReader$Companion$Attributes(..);
        new PaywallViewAttributesReader$Companion$Attributes("ShouldDisplayDismissButton", 1);
        ShouldDisplayDismissButton = new PaywallViewAttributesReader$Companion$Attributes(..);
        new PaywallViewAttributesReader$Companion$Attributes("FontFamily", 2);
        FontFamily = new PaywallViewAttributesReader$Companion$Attributes(..);
        PaywallViewAttributesReader$Companion$Attributes.$values();
        $VALUES = PaywallViewAttributesReader$Companion$Attributes.$values(..);
        return;
    }

    private PaywallViewAttributesReader$Companion$Attributes(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static PaywallViewAttributesReader$Companion$Attributes valueOf(String p0) {
        Enum.valueOf(PaywallViewAttributesReader$Companion$Attributes.class, p0);
        return Enum.valueOf(..);
    }

    public static PaywallViewAttributesReader$Companion$Attributes[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.PaywallViewAttributesReader$PaywallViewAttributes
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

public final class PaywallViewAttributesReader$PaywallViewAttributes {
    public static final int $stable = 8;
    private final Boolean condensed;
    private final FontProvider fontProvider;
    private final String offeringId;
    private final Boolean shouldDisplayDismissButton;

    public PaywallViewAttributesReader$PaywallViewAttributes(String p0, FontProvider p1, Boolean p2, Boolean p3) {
        new Object();
        offeringId = p0;
        fontProvider = p1;
        shouldDisplayDismissButton = p2;
        condensed = p3;
        return;
    }

    public static PaywallViewAttributesReader$PaywallViewAttributes copy$default(PaywallViewAttributesReader$PaywallViewAttributes p0, String p1, FontProvider p2, Boolean p3, Boolean p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(offeringId, fontProvider, shouldDisplayDismissButton, condensed);
        return PaywallViewAttributesReader$PaywallViewAttributes.copy(..);
    }

    public final String component1() {
        return offeringId;
    }

    public final FontProvider component2() {
        return fontProvider;
    }

    public final Boolean component3() {
        return shouldDisplayDismissButton;
    }

    public final Boolean component4() {
        return condensed;
    }

    public final PaywallViewAttributesReader$PaywallViewAttributes copy(String p0, FontProvider p1, Boolean p2, Boolean p3) {
        new PaywallViewAttributesReader$PaywallViewAttributes(p0, p1, p2, p3);
        return new PaywallViewAttributesReader$PaywallViewAttributes(..);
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
        Intrinsics.c(fontProvider, fontProvider);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(shouldDisplayDismissButton, shouldDisplayDismissButton);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(condensed, condensed);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        return 1;
    }

    public final Boolean getCondensed() {
        return condensed;
    }

    public final FontProvider getFontProvider() {
        return fontProvider;
    }

    public final String getOfferingId() {
        return offeringId;
    }

    public final Boolean getShouldDisplayDismissButton() {
        return shouldDisplayDismissButton;
    }

    public int hashCode() {
        if (if-nez(offeringId)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(fontProvider)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(shouldDisplayDismissButton)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(condensed)) goto L_2c;
      L_2c:
        condensed.hashCode();
      L_30:
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PaywallViewAttributes(offeringId=");
        new StringBuilder(..).append(offeringId);
        new StringBuilder(..).append(", fontProvider=");
        new StringBuilder(..).append(fontProvider);
        new StringBuilder(..).append(", shouldDisplayDismissButton=");
        new StringBuilder(..).append(shouldDisplayDismissButton);
        new StringBuilder(..).append(", condensed=");
        new StringBuilder(..).append(condensed);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.views.RevenueCatThemeKt$RevenueCatTheme$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.views;

final class RevenueCatThemeKt$RevenueCatTheme$1 extends Lambda {
    final int $$changed;
    final Function2 $content;

    public RevenueCatThemeKt$RevenueCatTheme$1(Function2 p0, int p1) {
        $content = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        RevenueCatThemeKt$RevenueCatTheme$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        RevenueCatThemeKt.RevenueCatTheme($content, p0, ec4.S(..));
        return;
    }

}

