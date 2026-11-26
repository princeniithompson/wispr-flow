// Package bundle: io.customer.messaginginapp.ui (2 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.ui.InlineInAppMessageView
// ============================================================
package io.customer.messaginginapp.ui;

public final class InlineInAppMessageView extends BaseInlineInAppMessageView {
    private final AndroidInAppPlatformDelegate platformDelegate;
    private final ProgressBar progressIndicator;

    public InlineInAppMessageView(Context p0) {
        p0.getClass();
        new InlineInAppMessageView(p0, 0, 0, 0, 14, 0);
        return;
    }

    public InlineInAppMessageView(Context p0, AttributeSet p1) {
        p0.getClass();
        new InlineInAppMessageView(p0, p1, 0, 0, 12, 0);
        return;
    }

    public InlineInAppMessageView(Context p0, AttributeSet p1, int p2) {
        p0.getClass();
        new InlineInAppMessageView(p0, p1, p2, 0, 8, 0);
        return;
    }

    public InlineInAppMessageView(Context p0, AttributeSet p1, int p2, int p3) {
        p0.getClass();
        new BaseInlineInAppMessageView(p0, p1, p2, p3);
        new AndroidInAppPlatformDelegate(new BaseInlineInAppMessageView(..));
        platformDelegate = new AndroidInAppPlatformDelegate(..);
        new ProgressBar(p0);
        progressIndicator = new ProgressBar(..);
        InAppMessageViewExtensionsKt.resolveThemeColor(new BaseInlineInAppMessageView(..), 16843818, 0xFF888888);
        p0.obtainStyledAttributes(p1, R$styleable.InlineInAppMessageView);
        Context.obtainStyledAttributes(..).getClass();
        new BaseInlineInAppMessageView(..).getController$messaginginapp_release();
        Context.obtainStyledAttributes(..).getString(R$styleable.InlineInAppMessageView_elementId);
        InlineInAppMessageViewController.setElementId$messaginginapp_release(TypedArray.getString(..));
        Context.obtainStyledAttributes(..).hasValue(R$styleable.InlineInAppMessageView_progressTint);
        if (if-eqz(TypedArray.hasValue(..))) goto L_45;
        Context.obtainStyledAttributes(..).getColor(R$styleable.InlineInAppMessageView_progressTint, InAppMessageViewExtensionsKt.resolveThemeColor(..));
      L_45:
        Context.obtainStyledAttributes(..).recycle();
        new BaseInlineInAppMessageView(..).setupProgressIndicator(TypedArray.getColor(..));
        new BaseInlineInAppMessageView(..).configureView();
        return;
      L_4f:
        Context.obtainStyledAttributes(..).recycle();
        throw new BaseInlineInAppMessageView(..);
    }

    public InlineInAppMessageView(Context p0, AttributeSet p1, int p2, int p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_5;
      L_5:
        if (if-eqz(p5)) goto L_b;
      L_b:
        if (if-eqz(p4)) goto L_10;
      L_10:
        new InlineInAppMessageView(p0, 0, 0, 0);
        return;
    }

    public static Unit b(InlineInAppMessageView p0) {
        InlineInAppMessageView.onLoadingStarted$lambda$4(p0);
        return InlineInAppMessageView.onLoadingStarted$lambda$4(..);
    }

    private static final Unit onLoadingStarted$lambda$4(InlineInAppMessageView p0) {
        progressIndicator.setVisibility(0);
        progressIndicator.bringToFront();
        return Unit.a;
    }

    private final void setupProgressIndicator(int p0) {
        progressIndicator.setIndeterminate(1);
        new FrameLayout$LayoutParams(-2, -2, 17);
        progressIndicator.setLayoutParams(new FrameLayout$LayoutParams(..));
        progressIndicator.getIndeterminateDrawable();
        if (if-eqz(ProgressBar.getIndeterminateDrawable(..))) goto L_2d;
        Drawable.mutate();
        if (if-eqz(Drawable.mutate(..))) goto L_2d;
        Drawable.mutate(..).setTint(p0);
        b.a(p0);
      L_2d:
        progressIndicator.setVisibility(8);
        ViewGroup.addView(progressIndicator);
        return;
    }

    public AndroidInAppPlatformDelegate getPlatformDelegate() {
        return platformDelegate;
    }

    public InAppPlatformDelegate getPlatformDelegate() {
        InlineInAppMessageView.getPlatformDelegate();
        return InlineInAppMessageView.getPlatformDelegate(..);
    }

    public void onLoadingFinished() {
        progressIndicator.setVisibility(8);
        return;
    }

    public void onLoadingStarted() {
        InlineInAppMessageView.getPlatformDelegate();
        Double.valueOf(Color(0x40480000), v2);
        Long.valueOf(100L, v4);
        new cd2(6);
        e = this;
        VarHandle.storeStoreFence();
        InAppPlatformDelegate$DefaultImpls.animateViewSize$default(InlineInAppMessageView.getPlatformDelegate(..), 0, Double.valueOf(..), Long.valueOf(..), new cd2(..), 0, 17, 0);
        return;
    }

    public void onNoMessageToDisplay() {
        progressIndicator.setVisibility(8);
        return;
    }

    public final void setProgressTint(int p0) {
        progressIndicator.getIndeterminateDrawable();
        if (if-eqz(ProgressBar.getIndeterminateDrawable(..))) goto L_13;
        Drawable.mutate();
        if (if-eqz(Drawable.mutate(..))) goto L_13;
        Drawable.mutate(..).setTint(p0);
      L_13:
        return;
        b.a(Drawable.mutate(..));
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.ModalInAppMessageView
// ============================================================
package io.customer.messaginginapp.ui;

public final class ModalInAppMessageView extends FrameLayout {
    private final ModalInAppMessageViewController controller;

    public ModalInAppMessageView(Context p0) {
        p0.getClass();
        new ModalInAppMessageView(p0, 0, 0, 0, 14, 0);
        return;
    }

    public ModalInAppMessageView(Context p0, AttributeSet p1) {
        p0.getClass();
        new ModalInAppMessageView(p0, p1, 0, 0, 12, 0);
        return;
    }

    public ModalInAppMessageView(Context p0, AttributeSet p1, int p2) {
        p0.getClass();
        new ModalInAppMessageView(p0, p1, p2, 0, 8, 0);
        return;
    }

    public ModalInAppMessageView(Context p0, AttributeSet p1, int p2, int p3) {
        p0.getClass();
        new FrameLayout(p0, p1, p2, p3);
        new InAppHostViewDelegateImpl(new FrameLayout(..));
        new AndroidInAppPlatformDelegate(new FrameLayout(..));
        new ModalInAppMessageViewController(new InAppHostViewDelegateImpl(..), new AndroidInAppPlatformDelegate(..));
        controller = new ModalInAppMessageViewController(..);
        return;
    }

    public ModalInAppMessageView(Context p0, AttributeSet p1, int p2, int p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_5;
      L_5:
        if (if-eqz(p5)) goto L_b;
      L_b:
        if (if-eqz(p4)) goto L_10;
      L_10:
        new ModalInAppMessageView(p0, 0, 0, 0);
        return;
    }

    public final void setViewCallback$messaginginapp_release(ModalInAppMessageViewCallback p0) {
        p0.getClass();
        controller.setViewCallback(p0);
        return;
    }

    public final void setup$messaginginapp_release(Message p0) {
        p0.getClass();
        controller.loadMessage$messaginginapp_release(p0);
        return;
    }

    public final void stopLoading$messaginginapp_release() {
        controller.stopLoading$messaginginapp_release();
        return;
    }

}

