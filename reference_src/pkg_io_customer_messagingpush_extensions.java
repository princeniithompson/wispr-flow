// Package bundle: io.customer.messagingpush.extensions (3 classes)

// ============================================================
// CLASS: io.customer.messagingpush.extensions.ApplicationInfoExtensionsKt
// ============================================================
package io.customer.messagingpush.extensions;

public final class ApplicationInfoExtensionsKt {
    private static final int RESOURCE_ID_NULL;

    public static final Integer getMetaDataResource(Bundle p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.getInt(p1, ApplicationInfoExtensionsKt.RESOURCE_ID_NULL);
        Integer.valueOf(BaseBundle.getInt(..));
        Integer.valueOf(..).intValue();
        if (if-ne(Number.intValue(..), ApplicationInfoExtensionsKt.RESOURCE_ID_NULL)) goto L_17;
      L_17:
        return 0;
    }

    public static final String getMetaDataString(Bundle p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.getString(p1, 0);
        if (if-eqz(BaseBundle.getString(..))) goto L_15;
        StringsKt.N(BaseBundle.getString(..));
        if (if-eqz(StringsKt.N(..))) goto L_14;
      L_14:
        return BaseBundle.getString(..);
      L_15:
        return 0;
    }

    public static final Parcelable parcelable(Bundle p0, String p1) {
        p0.getClass();
        p1.getClass();
        if (if-le(Build$VERSION.SDK_INT, 33)) goto L_11;
        Intrinsics.h();
        throw 0;
      L_11:
        p0.getParcelable(p1);
        Intrinsics.h();
        throw 0;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.extensions.ContextExtensionsKt
// ============================================================
package io.customer.messagingpush.extensions;

public final class ContextExtensionsKt {
    public static final Integer getColorOrNull(Context p0, int p1) {
        p0.getClass();
        p0.getColor(p1);
        Integer.valueOf(Context.getColor(..));
        return Integer.valueOf(..);
        SDKComponent.INSTANCE.getLogger();
        Throwable.getMessage();
        new StringBuilder("Invalid resource ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append(", ");
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        Logger$DefaultImpls.error$default(SDKComponent.getLogger(..), StringBuilder.toString(..), 0, 0, 6, 0);
        return 0;
    }

    public static final Integer getDrawableByName(Context p0, String p1) {
        p0.getClass();
        if (if-eqz(p1)) goto L_29;
        StringsKt.N(p1);
        if (if-eqz(StringsKt.N(..))) goto L_d;
      L_d:
        p0.getResources();
        if (if-eqz(Context.getResources(..))) goto L_29;
        p0.getPackageName();
        Context.getResources(..).getIdentifier(p1, "drawable", Context.getPackageName(..));
        Integer.valueOf(Resources.getIdentifier(..));
        Integer.valueOf(..).intValue();
        if (if-nez(Number.intValue(..))) goto L_28;
        return 0;
      L_28:
        return Integer.valueOf(..);
      L_29:
        return 0;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.extensions.StringExtensionsKt
// ============================================================
package io.customer.messagingpush.extensions;

public final class StringExtensionsKt {
    public static final Integer toColorOrNull(String p0) {
        p0.getClass();
        Color.parseColor(p0);
        Integer.valueOf(Color.parseColor(..));
        return Integer.valueOf(..);
        SDKComponent.INSTANCE.getLogger();
        Color.parseColor(..).getMessage();
        sx2.p("Invalid color string ", Integer.valueOf(..), ", ", Throwable.getMessage(..));
        Logger$DefaultImpls.error$default(SDKComponent.getLogger(..), sx2.p(..), 0, 0, 6, 0);
        return 0;
    }

}

