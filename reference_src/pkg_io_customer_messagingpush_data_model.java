// Package bundle: io.customer.messagingpush.data.model (2 classes)

// ============================================================
// CLASS: io.customer.messagingpush.data.model.CustomerIOParsedPushPayload
// ============================================================
package io.customer.messagingpush.data.model;

public final class CustomerIOParsedPushPayload {
    public static final CustomerIOParsedPushPayload$CREATOR CREATOR;
    private final String body;
    private final String cioDeliveryId;
    private final String cioDeliveryToken;
    private final String deepLink;
    private final Bundle extras;
    private final String title;

    static <clinit>() {
        new CustomerIOParsedPushPayload$CREATOR(0);
        CREATOR = new CustomerIOParsedPushPayload$CREATOR(..);
        return;
    }

    public CustomerIOParsedPushPayload(Bundle p0, String p1, String p2, String p3, String p4, String p5) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new Object();
        extras = p0;
        deepLink = p1;
        cioDeliveryId = p2;
        cioDeliveryToken = p3;
        title = p4;
        body = p5;
        return;
    }

    public CustomerIOParsedPushPayload(Parcel p0) {
        p0.getClass();
        Bundle.class.getClassLoader();
        p0.readBundle(Class.getClassLoader(..));
        if (if-nez(Parcel.readBundle(..))) goto L_14;
        new Bundle();
      L_14:
        p0.readString();
        p0.readString();
        if (if-nez(Parcel.readString(..))) goto L_23;
      L_23:
      L_24:
        p0.readString();
        if (if-nez(Parcel.readString(..))) goto L_2c;
      L_2c:
      L_2d:
        p0.readString();
        if (if-nez(Parcel.readString(..))) goto L_35;
      L_35:
      L_36:
        p0.readString();
        if (if-nez(Parcel.readString(..))) goto L_3f;
      L_3d:
      L_3f:
      L_41:
        new CustomerIOParsedPushPayload(new Bundle(..), Parcel.readString(..), Parcel.readString(..), Parcel.readString(..), Parcel.readString(..), Parcel.readString(..));
        return;
    }

    public static CustomerIOParsedPushPayload copy$default(CustomerIOParsedPushPayload p0, Bundle p1, String p2, String p3, String p4, String p5, String p6, int p7, Object p8) {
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
        p0.copy(extras, deepLink, cioDeliveryId, cioDeliveryToken, title, body);
        return CustomerIOParsedPushPayload.copy(..);
    }

    public final Bundle component1() {
        return extras;
    }

    public final String component2() {
        return deepLink;
    }

    public final String component3() {
        return cioDeliveryId;
    }

    public final String component4() {
        return cioDeliveryToken;
    }

    public final String component5() {
        return title;
    }

    public final String component6() {
        return body;
    }

    public final CustomerIOParsedPushPayload copy(Bundle p0, String p1, String p2, String p3, String p4, String p5) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new CustomerIOParsedPushPayload(p0, p1, p2, p3, p4, p5);
        return new CustomerIOParsedPushPayload(..);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(extras, extras);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(deepLink, deepLink);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(cioDeliveryId, cioDeliveryId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(cioDeliveryToken, cioDeliveryToken);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(title, title);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(body, body);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        return 1;
    }

    public final String getBody() {
        return body;
    }

    public final String getCioDeliveryId() {
        return cioDeliveryId;
    }

    public final String getCioDeliveryToken() {
        return cioDeliveryToken;
    }

    public final String getDeepLink() {
        return deepLink;
    }

    public final Bundle getExtras() {
        return extras;
    }

    public final String getTitle() {
        return title;
    }

    public int hashCode() {
        extras.hashCode();
        if (if-nez(deepLink)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        xp5.f(Object.hashCode(..), cioDeliveryId, 31);
        xp5.f(xp5.f(..), cioDeliveryToken, 31);
        xp5.f(xp5.f(..), title, 31);
        body.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CustomerIOParsedPushPayload(extras=");
        new StringBuilder(..).append(extras);
        new StringBuilder(..).append(", deepLink=");
        new StringBuilder(..).append(deepLink);
        new StringBuilder(..).append(", cioDeliveryId=");
        xp5.x(new StringBuilder(..), cioDeliveryId, ", cioDeliveryToken=", cioDeliveryToken, ", title=");
        db0.p(new StringBuilder(..), title, ", body=", body, ")");
        return db0.p(..);
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeBundle(extras);
        p0.writeString(deepLink);
        p0.writeString(cioDeliveryId);
        p0.writeString(cioDeliveryToken);
        p0.writeString(title);
        p0.writeString(body);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.data.model.CustomerIOParsedPushPayload$CREATOR
// ============================================================
package io.customer.messagingpush.data.model;

public final class CustomerIOParsedPushPayload$CREATOR {
    private CustomerIOParsedPushPayload$CREATOR() {
        new Object();
        return;
    }

    public CustomerIOParsedPushPayload$CREATOR(DefaultConstructorMarker p0) {
        new CustomerIOParsedPushPayload$CREATOR();
        return;
    }

    public CustomerIOParsedPushPayload createFromParcel(Parcel p0) {
        p0.getClass();
        new CustomerIOParsedPushPayload(p0);
        return new CustomerIOParsedPushPayload(..);
    }

    public Object createFromParcel(Parcel p0) {
        CustomerIOParsedPushPayload$CREATOR.createFromParcel(p0);
        return CustomerIOParsedPushPayload$CREATOR.createFromParcel(..);
    }

    public CustomerIOParsedPushPayload[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        CustomerIOParsedPushPayload$CREATOR.newArray(p0);
        return CustomerIOParsedPushPayload$CREATOR.newArray(..);
    }

}

