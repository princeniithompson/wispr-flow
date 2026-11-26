// Package bundle: io.customer.messaginginapp.ui.bridge (17 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.ui.bridge.AndroidInAppPlatformDelegate
// ============================================================
package io.customer.messaginginapp.ui.bridge;

public class AndroidInAppPlatformDelegate {
    private final View view;

    public AndroidInAppPlatformDelegate(View p0) {
        p0.getClass();
        new Object();
        view = p0;
        return;
    }

    private final Context getContext() {
        View.getContext();
        View.getContext(..).getClass();
        return View.getContext(..);
    }

    public static void getDefaultAnimDuration$annotations() {
        return;
    }

    public void animateViewSize(Double p0, Double p1, Long p2, Function0 p3, Function0 p4) {
        if (if-eqz(p0)) goto L_12;
        p0.doubleValue();
        AndroidInAppPlatformDelegate.dpToPx(Number.doubleValue(..), v3);
        Integer.valueOf(AndroidInAppPlatformDelegate.dpToPx(..));
      L_12:
      L_13:
        if (if-eqz(p1)) goto L_21;
        p1.doubleValue();
        AndroidInAppPlatformDelegate.dpToPx(Number.doubleValue(..), Number.doubleValue(..));
        Integer.valueOf(AndroidInAppPlatformDelegate.dpToPx(..));
      L_21:
        if (if-eqz(p2)) goto L_2d;
        p2.longValue();
      L_28:
      L_2d:
        AndroidInAppPlatformDelegate.getDefaultAnimDuration();
      L_32:
        InAppMessageViewExtensionsKt.animateViewSize(view, 0, Integer.valueOf(..), Long.longValue(..), v4, p3, p4);
        return;
    }

    public int dpToPx(double p0) {
        AndroidInAppPlatformDelegate.getContext();
        Context.getResources();
        Context.getResources(..).getDisplayMetrics();
        gn3.a(p0, v4);
        return gn3.a(..);
    }

    public final long getDefaultAnimDuration() {
        View.getResources();
        View.getResources(..).getInteger(0x10e0000);
        return 0x10e0000;
    }

    public final View getView() {
        return view;
    }

    public void openUrl(String p0, boolean p1) {
        p0.getClass();
        new Intent("android.intent.action.VIEW");
        Uri.parse(p0);
        new Intent(..).setData(Uri.parse(..));
        if (if-eqz(p1)) goto L_18;
        new Intent(..).setFlags(0x34000000);
      L_18:
        AndroidInAppPlatformDelegate.getContext();
        Context.startActivity(new Intent(..), 0);
        return;
    }

    public URI parseJavaURI(String p0) {
        p0.getClass();
        new URI(p0);
        return new URI(..);
    }

    public Map parsePropertiesFromJson(String p0) {
        p0.getClass();
        Base64.decode(p0, 0);
        Base64.decode(..).getClass();
        StandardCharsets.UTF_8.getClass();
        new String(Base64.decode(..), StandardCharsets.UTF_8);
        new HashMap();
        new a();
        new HashMap(..).getClass();
        new a(..).d(Object.getClass(..), new String(..));
        a.d(..).getClass();
        return a.d(..);
    }

    public UrlQuerySanitizerWrapper sanitizeUrlQuery(String p0) {
        p0.getClass();
        new AndroidUrlQuerySanitizer(p0);
        return new AndroidUrlQuerySanitizer(..);
    }

    public boolean shouldDestroyWithOwner() {
        View.getContext();
        if (if-eqz(View.getContext(..))) goto L_f;
        InAppMessageViewExtensionsKt.findActivity$default(View.getContext(..), 0, 1, 0);
      L_f:
        if (if-eqz(InAppMessageViewExtensionsKt.findActivity$default(..))) goto L_17;
        Activity.isChangingConfigurations();
        return Activity.isChangingConfigurations(..);
      L_17:
        return 1;
    }

    public void startActivity(Intent p0) {
        p0.getClass();
        AndroidInAppPlatformDelegate.getContext();
        Context.startActivity(p0);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.bridge.AndroidUrlQuerySanitizer
// ============================================================
package io.customer.messaginginapp.ui.bridge;

public final class AndroidUrlQuerySanitizer {
    private final UrlQuerySanitizer sanitizer;

    public AndroidUrlQuerySanitizer(String p0) {
        p0.getClass();
        new Object();
        new UrlQuerySanitizer(p0);
        sanitizer = new UrlQuerySanitizer(..);
        return;
    }

    public String getValue(String p0) {
        p0.getClass();
        sanitizer.getValue(p0);
        UrlQuerySanitizer.getValue(..).getClass();
        return UrlQuerySanitizer.getValue(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.bridge.EngineWebViewDelegate
// ============================================================
package io.customer.messaginginapp.ui.bridge;

public abstract class EngineWebViewDelegate {
    public abstract void bringToFront() {
        // native or abstract
    }

    public abstract EngineWebViewListener getListener() {
        // native or abstract
    }

    public abstract View getView() {
        // native or abstract
    }

    public abstract void releaseResources() {
        // native or abstract
    }

    public abstract void setAlpha(float p0) {
        // native or abstract
    }

    public abstract void setListener(EngineWebViewListener p0) {
        // native or abstract
    }

    public abstract void setup(EngineWebConfiguration p0) {
        // native or abstract
    }

    public abstract void stopLoading() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.bridge.InAppHostViewDelegate
// ============================================================
package io.customer.messaginginapp.ui.bridge;

public abstract class InAppHostViewDelegate {
    public abstract void addView(EngineWebViewDelegate p0) {
        // native or abstract
    }

    public abstract EngineWebViewDelegate createEngineWebViewInstance() {
        // native or abstract
    }

    public abstract boolean isVisible() {
        // native or abstract
    }

    public abstract void post(Function0 p0) {
        // native or abstract
    }

    public abstract void removeView(EngineWebViewDelegate p0) {
        // native or abstract
    }

    public abstract void setVisible(boolean p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.bridge.InAppHostViewDelegateImpl
// ============================================================
package io.customer.messaginginapp.ui.bridge;

public final class InAppHostViewDelegateImpl {
    private final ViewGroup view;

    public InAppHostViewDelegateImpl(ViewGroup p0) {
        p0.getClass();
        new Object();
        view = p0;
        return;
    }

    public static void a(Function0 p0) {
        InAppHostViewDelegateImpl.post$lambda$0(p0);
        return;
    }

    private static final void post$lambda$0(Function0 p0) {
        p0.invoke();
        return;
    }

    public void addView(EngineWebViewDelegate p0) {
        p0.getClass();
        p0.getView();
        ViewGroup.addView(EngineWebViewDelegate.getView(..));
        return;
    }

    public EngineWebViewDelegate createEngineWebViewInstance() {
        View.getContext();
        View.getContext(..).getClass();
        new EngineWebView(View.getContext(..), 0, 2, 0);
        return new EngineWebView(..);
    }

    public boolean isVisible() {
        View.getVisibility();
        if (if-nez(View.getVisibility(..))) goto L_a;
        return 1;
      L_a:
        return 0;
    }

    public void post(Function0 p0) {
        p0.getClass();
        new c9(13);
        e = p0;
        VarHandle.storeStoreFence();
        View.post(new c9(..));
        return;
    }

    public void removeView(EngineWebViewDelegate p0) {
        p0.getClass();
        p0.getView();
        ViewGroup.removeView(EngineWebViewDelegate.getView(..));
        return;
    }

    public void setVisible(boolean p0) {
        if (if-eqz(p0)) goto L_6;
      L_6:
      L_8:
        View.setVisibility(8);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.bridge.InAppMessageViewCallback
// ============================================================
package io.customer.messaginginapp.ui.bridge;

public abstract class InAppMessageViewCallback {
    public abstract void onViewSizeChanged(int p0, int p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.bridge.InAppPlatformDelegate
// ============================================================
package io.customer.messaginginapp.ui.bridge;

public abstract class InAppPlatformDelegate {
    public abstract void animateViewSize(Double p0, Double p1, Long p2, Function0 p3, Function0 p4) {
        // native or abstract
    }

    public abstract int dpToPx(double p0) {
        // native or abstract
    }

    public abstract void openUrl(String p0, boolean p1) {
        // native or abstract
    }

    public abstract URI parseJavaURI(String p0) {
        // native or abstract
    }

    public abstract Map parsePropertiesFromJson(String p0) {
        // native or abstract
    }

    public abstract UrlQuerySanitizerWrapper sanitizeUrlQuery(String p0) {
        // native or abstract
    }

    public abstract boolean shouldDestroyWithOwner() {
        // native or abstract
    }

    public abstract void startActivity(Intent p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.bridge.InlineInAppMessageViewCallback
// ============================================================
package io.customer.messaginginapp.ui.bridge;

public abstract class InlineInAppMessageViewCallback {
    public abstract void onLoadingFinished() {
        // native or abstract
    }

    public abstract void onLoadingStarted() {
        // native or abstract
    }

    public abstract void onNoMessageToDisplay() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.bridge.ModalInAppMessageViewCallback
// ============================================================
package io.customer.messaginginapp.ui.bridge;

public abstract class ModalInAppMessageViewCallback {
}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.bridge.UrlQuerySanitizerWrapper
// ============================================================
package io.customer.messaginginapp.ui.bridge;

public abstract class UrlQuerySanitizerWrapper {
    public abstract String getValue(String p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.bridge.WrapperPlatformDelegate
// ============================================================
package io.customer.messaginginapp.ui.bridge;

public abstract class WrapperPlatformDelegate extends AndroidInAppPlatformDelegate {
    public static final WrapperPlatformDelegate$Companion Companion = null;
    public static final String ON_SIZE_CHANGE = "onSizeChange";
    public static final String ON_STATE_CHANGE = "onStateChange";

    static <clinit>() {
        new WrapperPlatformDelegate$Companion(0);
        Companion = new WrapperPlatformDelegate$Companion(..);
        return;
    }

    public WrapperPlatformDelegate(View p0) {
        p0.getClass();
        new AndroidInAppPlatformDelegate(p0);
        return;
    }

    public static void a(Function0 p0) {
        WrapperPlatformDelegate.animateViewSize$lambda$4$lambda$3(p0);
        return;
    }

    private static final void animateViewSize$lambda$4$lambda$3(Function0 p0) {
        p0.invoke();
        return;
    }

    public void animateViewSize(Double p0, Double p1, Long p2, Function0 p3, Function0 p4) {
        if (if-eqz(p3)) goto L_5;
        p3.invoke();
      L_5:
        if (if-eqz(p2)) goto L_c;
        p2.longValue();
      L_c:
        AndroidInAppPlatformDelegate.getDefaultAnimDuration();
      L_10:
        new LinkedHashMap();
        if (if-eqz(p0)) goto L_32;
        p0.doubleValue();
        if (if-lez(Number.doubleValue(..))) goto L_22;
      L_22:
      L_23:
        if (if-eqz(0)) goto L_32;
        0.doubleValue();
        Double.valueOf(Number.doubleValue(..), v2);
        new LinkedHashMap(..).put("width", Double.valueOf(..));
      L_32:
        if (if-eqz(p1)) goto L_41;
        p1.doubleValue();
        Double.valueOf(Number.doubleValue(..), p1);
        new LinkedHashMap(..).put("height", Double.valueOf(..));
      L_41:
        Double.valueOf(Double.valueOf(..), "height");
        new LinkedHashMap(..).put("duration", Double.valueOf(..));
        WrapperPlatformDelegate.dispatchEvent("onSizeChange", new LinkedHashMap(..));
        if (if-eqz(p4)) goto L_65;
        AndroidInAppPlatformDelegate.getView();
        new c9(20);
        e = p4;
        VarHandle.storeStoreFence();
        View.postDelayed(new c9(..), AndroidInAppPlatformDelegate.getDefaultAnimDuration(..), p3);
      L_65:
        return;
    }

    public abstract void dispatchEvent(String p0, Map p1) {
        // native or abstract
    }

    public final void sendLoadingStateEvent(WrapperStateEvent p0) {
        p0.getClass();
        p0.name();
        new Pair("state", Enum.name(..));
        um3.b(new Pair(..));
        WrapperPlatformDelegate.dispatchEvent("onStateChange", um3.b(..));
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.bridge.WrapperStateEvent
// ============================================================
package io.customer.messaginginapp.ui.bridge;

public final class WrapperStateEvent extends Enum {
    private static final qm1 $ENTRIES;
    private static final WrapperStateEvent[] $VALUES;
    public static final WrapperStateEvent LoadingFinished;
    public static final WrapperStateEvent LoadingStarted;
    public static final WrapperStateEvent NoMessageToDisplay;

    private static final WrapperStateEvent[] $values() {
        return v0;
    }

    static <clinit>() {
        new WrapperStateEvent("LoadingStarted", 0);
        LoadingStarted = new WrapperStateEvent(..);
        new WrapperStateEvent("LoadingFinished", 1);
        LoadingFinished = new WrapperStateEvent(..);
        new WrapperStateEvent("NoMessageToDisplay", 2);
        NoMessageToDisplay = new WrapperStateEvent(..);
        WrapperStateEvent.$values();
        $VALUES = WrapperStateEvent.$values(..);
        a.a(WrapperStateEvent.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private WrapperStateEvent(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static qm1 getEntries() {
        return WrapperStateEvent.$ENTRIES;
    }

    public static WrapperStateEvent valueOf(String p0) {
        Enum.valueOf(WrapperStateEvent.class, p0);
        return Enum.valueOf(..);
    }

    public static WrapperStateEvent[] values() {
        WrapperStateEvent.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.bridge.InAppMessageViewCallback$DefaultImpls
// ============================================================
package io.customer.messaginginapp.ui.bridge;

public final class InAppMessageViewCallback$DefaultImpls {
    public static void onViewSizeChanged(InAppMessageViewCallback p0, int p1, int p2) {
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.bridge.InAppPlatformDelegate$DefaultImpls
// ============================================================
package io.customer.messaginginapp.ui.bridge;

public final class InAppPlatformDelegate$DefaultImpls {
    public static void animateViewSize$default(InAppPlatformDelegate p0, Double p1, Double p2, Long p3, Function0 p4, Function0 p5, int p6, Object p7) {
        if (if-nez(p7)) goto L_20;
        if (if-eqz(p7)) goto L_8;
      L_8:
        if (if-eqz(p7)) goto L_d;
      L_d:
        if (if-eqz(p7)) goto L_12;
      L_12:
        if (if-eqz(p7)) goto L_17;
      L_17:
        if (if-eqz(p6)) goto L_1c;
      L_1c:
        p0.animateViewSize(0, 0, 0, 0, 0);
        return;
      L_20:
        ts3.m("Super calls with default arguments not supported in this target, function: animateViewSize");
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.bridge.InlineInAppMessageViewCallback$DefaultImpls
// ============================================================
package io.customer.messaginginapp.ui.bridge;

public final class InlineInAppMessageViewCallback$DefaultImpls {
    public static void onViewSizeChanged(InlineInAppMessageViewCallback p0, int p1, int p2) {
        InAppMessageViewCallback$DefaultImpls.onViewSizeChanged(p0, p1, p2);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.bridge.ModalInAppMessageViewCallback$DefaultImpls
// ============================================================
package io.customer.messaginginapp.ui.bridge;

public final class ModalInAppMessageViewCallback$DefaultImpls {
    public static void onViewSizeChanged(ModalInAppMessageViewCallback p0, int p1, int p2) {
        InAppMessageViewCallback$DefaultImpls.onViewSizeChanged(p0, p1, p2);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.bridge.WrapperPlatformDelegate$Companion
// ============================================================
package io.customer.messaginginapp.ui.bridge;

public final class WrapperPlatformDelegate$Companion {
    private WrapperPlatformDelegate$Companion() {
        new Object();
        return;
    }

    public WrapperPlatformDelegate$Companion(DefaultConstructorMarker p0) {
        new WrapperPlatformDelegate$Companion();
        return;
    }

}

