// Package bundle: io.customer.messaginginapp.ui.core (3 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.ui.core.BaseInlineInAppMessageView
// ============================================================
package io.customer.messaginginapp.ui.core;

public abstract class BaseInlineInAppMessageView extends FrameLayout {
    private final y63 controller$delegate;
    private boolean hasSubscribedToController;
    private final DefaultLifecycleObserver lifecycleObserver;

    public BaseInlineInAppMessageView(Context p0) {
        p0.getClass();
        new BaseInlineInAppMessageView(p0, 0, 0, 0, 14, 0);
        return;
    }

    public BaseInlineInAppMessageView(Context p0, AttributeSet p1) {
        p0.getClass();
        new BaseInlineInAppMessageView(p0, p1, 0, 0, 12, 0);
        return;
    }

    public BaseInlineInAppMessageView(Context p0, AttributeSet p1, int p2) {
        p0.getClass();
        new BaseInlineInAppMessageView(p0, p1, p2, 0, 8, 0);
        return;
    }

    public BaseInlineInAppMessageView(Context p0, AttributeSet p1, int p2, int p3) {
        p0.getClass();
        new FrameLayout(p0, p1, p2, p3);
        new i5(9);
        e = new FrameLayout(..);
        VarHandle.storeStoreFence();
        a.b(new i5(..));
        controller$delegate = a.b(..);
        new BaseInlineInAppMessageView$lifecycleObserver$1(new FrameLayout(..));
        lifecycleObserver = new BaseInlineInAppMessageView$lifecycleObserver$1(..);
        return;
    }

    public BaseInlineInAppMessageView(Context p0, AttributeSet p1, int p2, int p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_5;
      L_5:
        if (if-eqz(p5)) goto L_b;
      L_b:
        if (if-eqz(p4)) goto L_10;
      L_10:
        new BaseInlineInAppMessageView(p0, 0, 0, 0);
        return;
    }

    public static InlineInAppMessageViewController a(BaseInlineInAppMessageView p0) {
        BaseInlineInAppMessageView.controller_delegate$lambda$0(p0);
        return BaseInlineInAppMessageView.controller_delegate$lambda$0(..);
    }

    private static final InlineInAppMessageViewController controller_delegate$lambda$0(BaseInlineInAppMessageView p0) {
        new InAppHostViewDelegateImpl(p0);
        p0.getPlatformDelegate();
        new InlineInAppMessageViewController(new InAppHostViewDelegateImpl(..), BaseInlineInAppMessageView.getPlatformDelegate(..));
        return new InlineInAppMessageViewController(..);
    }

    private final Lifecycle getViewLifecycleOwner() {
        ce4.l(this);
        if (if-eqz(ce4.l(..))) goto L_b;
        ce4.l(..).getLifecycle();
        return ec3.getLifecycle(..);
      L_b:
        return 0;
    }

    public final void configureView() {
        BaseInlineInAppMessageView.getController$messaginginapp_release();
        InAppMessageViewController.setViewCallback(this);
        return;
    }

    public final InlineInAppMessageViewController getController$messaginginapp_release() {
        controller$delegate.getValue();
        return y63.getValue(..);
    }

    public final String getElementId() {
        BaseInlineInAppMessageView.getController$messaginginapp_release();
        InlineInAppMessageViewController.getElementId$messaginginapp_release();
        return InlineInAppMessageViewController.getElementId$messaginginapp_release(..);
    }

    public abstract InAppPlatformDelegate getPlatformDelegate() {
        // native or abstract
    }

    public void onAttachedToWindow() {
        View.onAttachedToWindow();
        BaseInlineInAppMessageView.getViewLifecycleOwner();
        if (if-eqz(BaseInlineInAppMessageView.getViewLifecycleOwner(..))) goto L_f;
        Lifecycle.addObserver(lifecycleObserver);
        return;
      L_f:
        if (if-nez(hasSubscribedToController)) goto L_19;
        lifecycleObserver.onViewOwnerCreated();
        hasSubscribedToController = 1;
      L_19:
        return;
    }

    public void onDetachedFromWindow() {
        View.onDetachedFromWindow();
        if (if-eqz(hasSubscribedToController)) goto L_e;
        BaseInlineInAppMessageView.onViewOwnerDestroyed();
        hasSubscribedToController = 0;
        return;
      L_e:
        BaseInlineInAppMessageView.getViewLifecycleOwner();
        if (if-eqz(BaseInlineInAppMessageView.getViewLifecycleOwner(..))) goto L_19;
        Lifecycle.removeObserver(lifecycleObserver);
      L_19:
        return;
    }

    public final void onViewOwnerCreated() {
        BaseInlineInAppMessageView.getController$messaginginapp_release();
        InlineInAppMessageViewController.onViewOwnerCreated$messaginginapp_release();
        return;
    }

    public final void onViewOwnerDestroyed() {
        BaseInlineInAppMessageView.getController$messaginginapp_release();
        InlineInAppMessageViewController.onViewOwnerDestroyed$messaginginapp_release();
        return;
    }

    public void onViewSizeChanged(int p0, int p1) {
        InlineInAppMessageViewCallback$DefaultImpls.onViewSizeChanged(this, p0, p1);
        return;
    }

    public final void setActionListener(InlineMessageActionListener p0) {
        p0.getClass();
        BaseInlineInAppMessageView.getController$messaginginapp_release();
        InAppMessageViewController.setActionListener(p0);
        return;
    }

    public final void setElementId(String p0) {
        BaseInlineInAppMessageView.getController$messaginginapp_release();
        InlineInAppMessageViewController.setElementId$messaginginapp_release(p0);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.core.WrapperInlineView
// ============================================================
package io.customer.messaginginapp.ui.core;

public abstract class WrapperInlineView extends BaseInlineInAppMessageView {
    public WrapperInlineView(Context p0) {
        p0.getClass();
        new WrapperInlineView(p0, 0, 0, 0, 14, 0);
        return;
    }

    public WrapperInlineView(Context p0, AttributeSet p1) {
        p0.getClass();
        new WrapperInlineView(p0, p1, 0, 0, 12, 0);
        return;
    }

    public WrapperInlineView(Context p0, AttributeSet p1, int p2) {
        p0.getClass();
        new WrapperInlineView(p0, p1, p2, 0, 8, 0);
        return;
    }

    public WrapperInlineView(Context p0, AttributeSet p1, int p2, int p3) {
        p0.getClass();
        new BaseInlineInAppMessageView(p0, p1, p2, p3);
        return;
    }

    public WrapperInlineView(Context p0, AttributeSet p1, int p2, int p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_5;
      L_5:
        if (if-eqz(p5)) goto L_b;
      L_b:
        if (if-eqz(p4)) goto L_10;
      L_10:
        new WrapperInlineView(p0, 0, 0, 0);
        return;
    }

    public final void initializeView() {
        new FrameLayout$LayoutParams(-1, -2);
        View.setLayoutParams(new FrameLayout$LayoutParams(..));
        BaseInlineInAppMessageView.configureView();
        return;
    }

    public void onLoadingFinished() {
        BaseInlineInAppMessageView.getPlatformDelegate();
        WrapperPlatformDelegate.sendLoadingStateEvent(WrapperStateEvent.LoadingFinished);
        return;
    }

    public void onLoadingStarted() {
        BaseInlineInAppMessageView.getPlatformDelegate();
        WrapperPlatformDelegate.sendLoadingStateEvent(WrapperStateEvent.LoadingStarted);
        return;
    }

    public void onNoMessageToDisplay() {
        BaseInlineInAppMessageView.getPlatformDelegate();
        WrapperPlatformDelegate.sendLoadingStateEvent(WrapperStateEvent.NoMessageToDisplay);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.core.BaseInlineInAppMessageView$lifecycleObserver$1
// ============================================================
package io.customer.messaginginapp.ui.core;

public final class BaseInlineInAppMessageView$lifecycleObserver$1 {
    final BaseInlineInAppMessageView this$0;

    public BaseInlineInAppMessageView$lifecycleObserver$1(BaseInlineInAppMessageView p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public void onCreate(ec3 p0) {
        p0.getClass();
        DefaultLifecycleObserver.onCreate(p0);
        this$0.onViewOwnerCreated();
        return;
    }

    public void onDestroy(ec3 p0) {
        p0.getClass();
        DefaultLifecycleObserver.onDestroy(p0);
        this$0.onViewOwnerDestroyed();
        return;
    }

}

