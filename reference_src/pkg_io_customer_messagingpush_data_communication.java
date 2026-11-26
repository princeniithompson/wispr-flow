// Package bundle: io.customer.messagingpush.data.communication (2 classes)

// ============================================================
// CLASS: io.customer.messagingpush.data.communication.CustomerIOPushNotificationCallback
// ============================================================
package io.customer.messagingpush.data.communication;

public abstract class CustomerIOPushNotificationCallback {
    public abstract Unit onNotificationClicked(CustomerIOParsedPushPayload p0, Context p1) {
        // native or abstract
    }

    public abstract void onNotificationComposed(CustomerIOParsedPushPayload p0, z34 p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.data.communication.CustomerIOPushNotificationCallback$DefaultImpls
// ============================================================
package io.customer.messagingpush.data.communication;

public final class CustomerIOPushNotificationCallback$DefaultImpls {
    public static Unit onNotificationClicked(CustomerIOPushNotificationCallback p0, CustomerIOParsedPushPayload p1, Context p2) {
        p1.getClass();
        p2.getClass();
        return 0;
    }

    public static void onNotificationComposed(CustomerIOPushNotificationCallback p0, CustomerIOParsedPushPayload p1, z34 p2) {
        p1.getClass();
        p2.getClass();
        return;
    }

}

