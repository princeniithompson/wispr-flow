// Package bundle: io.customer.messaginginapp.ui.extensions (2 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.ui.extensions.InAppMessageViewExtensionsKt
// ============================================================
package io.customer.messaginginapp.ui.extensions;

public final class InAppMessageViewExtensionsKt {
    public static void a(View p0, ValueAnimator p1) {
        InAppMessageViewExtensionsKt.animateViewSize$lambda$9$lambda$8$lambda$7(p0, p1);
        return;
    }

    public static final void animateViewSize(View p0, Integer p1, Integer p2, long p3, Function0 p4, Function0 p5) {
        p0.getClass();
        new ArrayList();
        if (if-eqz(p1)) goto L_3e;
        p1.intValue();
        p0.getWidth();
        if (if-eq(Number.intValue(..), View.getWidth(..))) goto L_17;
      L_17:
      L_18:
        if (if-eqz(0)) goto L_3e;
        0.intValue();
        p0.getWidth();
        ValueAnimator.ofInt(v2);
        ValueAnimator.ofInt(..).setDuration(p3, v9);
        new em2(0);
        b = p0;
        VarHandle.storeStoreFence();
        ValueAnimator.ofInt(..).addUpdateListener(new em2(..));
        new ArrayList(..).add(ValueAnimator.ofInt(..));
      L_3e:
        if (if-eqz(p2)) goto L_71;
        p2.intValue();
        p0.getHeight();
        if (if-eq(Number.intValue(..), View.getHeight(..))) goto L_4b;
      L_4b:
        if (if-eqz(p2)) goto L_71;
        p2.intValue();
        p0.getHeight();
        ValueAnimator.ofInt(v1);
        ValueAnimator.ofInt(..).setDuration(p3, v9);
        new em2(1);
        b = p0;
        VarHandle.storeStoreFence();
        ValueAnimator.ofInt(..).addUpdateListener(new em2(..));
        new ArrayList(..).add(ValueAnimator.ofInt(..));
      L_71:
        new ArrayList(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_82;
        if (if-eqz(p4)) goto L_7c;
        p4.invoke();
      L_7c:
        if (if-eqz(p5)) goto L_81;
        p5.invoke();
      L_81:
        return;
      L_82:
        new AnimatorSet();
        new AnimatorSet(..).setDuration(p3, v9);
        new AnimatorSet(..).playTogether(new ArrayList(..));
        new InAppMessageViewExtensionsKt$animateViewSize$5$1(p4, p0, p5, p1, p2);
        new AnimatorSet(..).addListener(new InAppMessageViewExtensionsKt$animateViewSize$5$1(..));
        new AnimatorSet(..).start();
        return;
    }

    public static void animateViewSize$default(View p0, Integer p1, Integer p2, long p3, Function0 p4, Function0 p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        if (if-eqz(p7)) goto L_1a;
        p0.getResources();
        View.getResources(..).getInteger(0x10e0000);
      L_1a:
        if (if-eqz(p7)) goto L_1f;
      L_1f:
        if (if-eqz(p6)) goto L_24;
      L_24:
        InAppMessageViewExtensionsKt.animateViewSize(p0, 0, 0, Resources.getInteger(..), 0x10e0000, 0, 0);
        return;
    }

    private static final void animateViewSize$lambda$4$lambda$3$lambda$2(View p0, ValueAnimator p1) {
        p1.getClass();
        p0.getLayoutParams();
        if (if-eqz(View.getLayoutParams(..))) goto L_1c;
        p1.getAnimatedValue();
        ValueAnimator.getAnimatedValue(..).getClass();
        ValueAnimator.getAnimatedValue(..).intValue();
        width = Integer.intValue(..);
        p0.setLayoutParams(View.getLayoutParams(..));
        return;
      L_1c:
        jl0.d("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        return;
    }

    private static final void animateViewSize$lambda$9$lambda$8$lambda$7(View p0, ValueAnimator p1) {
        p1.getClass();
        p0.getLayoutParams();
        if (if-eqz(View.getLayoutParams(..))) goto L_1c;
        p1.getAnimatedValue();
        ValueAnimator.getAnimatedValue(..).getClass();
        ValueAnimator.getAnimatedValue(..).intValue();
        height = Integer.intValue(..);
        p0.setLayoutParams(View.getLayoutParams(..));
        return;
      L_1c:
        jl0.d("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        return;
    }

    public static void b(View p0, ValueAnimator p1) {
        InAppMessageViewExtensionsKt.animateViewSize$lambda$4$lambda$3$lambda$2(p0, p1);
        return;
    }

    public static final Activity findActivity(Context p0, int p1) {
        p0.getClass();
      L_5:
        if (if-eqz(v2)) goto L_c;
        return p0;
      L_c:
        if (if-eqz(v2)) goto L_3e;
        p0.getBaseContext();
        ContextWrapper.getBaseContext(..).getClass();
        if (if-gtz(p1)) goto L_5;
        SDKComponent.INSTANCE.getLogger();
        new StringBuilder("Max depth (");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append(") exceeded while searching for Activity from Context ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        Logger$DefaultImpls.debug$default(SDKComponent.getLogger(..), StringBuilder.toString(..), 0, 2, 0);
      L_3e:
        return 0;
    }

    public static Activity findActivity$default(Context p0, int p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        InAppMessageViewExtensionsKt.findActivity(p0, 5);
        return InAppMessageViewExtensionsKt.findActivity(..);
    }

    public static final int resolveThemeColor(View p0, int p1, int p2) {
        p0.getClass();
        new TypedValue();
        p0.getContext();
        View.getContext(..).getTheme();
        Context.getTheme(..).resolveAttribute(p1, new TypedValue(..), 1);
        if (if-eqz(Resources$Theme.resolveAttribute(..))) goto L_1a;
        return data;
      L_1a:
        return p2;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.extensions.InAppMessageViewExtensionsKt$animateViewSize$5$1
// ============================================================
package io.customer.messaginginapp.ui.extensions;

public final class InAppMessageViewExtensionsKt$animateViewSize$5$1 extends AnimatorListenerAdapter {
    final Integer $heightInPx;
    final Function0 $onEnd;
    final Function0 $onStart;
    final View $this_animateViewSize;
    final Integer $widthInPx;

    public InAppMessageViewExtensionsKt$animateViewSize$5$1(Function0 p0, View p1, Function0 p2, Integer p3, Integer p4) {
        $onStart = p0;
        $this_animateViewSize = p1;
        $onEnd = p2;
        $widthInPx = p3;
        $heightInPx = p4;
        new AnimatorListenerAdapter();
        return;
    }

    public void onAnimationEnd(Animator p0) {
        p0.getClass();
        AnimatorListenerAdapter.onAnimationEnd(p0);
        $this_animateViewSize.getLayoutParams();
        if (if-eqz(View.getLayoutParams(..))) goto L_2d;
        if (if-eqz($widthInPx)) goto L_1a;
        $widthInPx.intValue();
        width = Number.intValue(..);
      L_1a:
        if (if-eqz($heightInPx)) goto L_22;
        $heightInPx.intValue();
        height = Number.intValue(..);
      L_22:
        $this_animateViewSize.setLayoutParams(View.getLayoutParams(..));
        if (if-eqz($onEnd)) goto L_2c;
        $onEnd.invoke();
      L_2c:
        return;
      L_2d:
        jl0.d("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        return;
    }

    public void onAnimationStart(Animator p0) {
        p0.getClass();
        AnimatorListenerAdapter.onAnimationStart(p0);
        if (if-eqz($onStart)) goto L_d;
        $onStart.invoke();
      L_d:
        return;
    }

}

