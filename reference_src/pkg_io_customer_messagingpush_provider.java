// Package bundle: io.customer.messagingpush.provider (2 classes)

// ============================================================
// CLASS: io.customer.messagingpush.provider.DeviceTokenProvider
// ============================================================
package io.customer.messagingpush.provider;

public abstract class DeviceTokenProvider {
    public abstract void getCurrentToken(Function1 p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.provider.FCMTokenProviderImpl
// ============================================================
package io.customer.messagingpush.provider;

public final class FCMTokenProviderImpl {
    private final Context context;
    private final yw4 firebaseMessagingProvider;
    private final yw4 googleApiAvailabilityProvider;
    private final PushNotificationLogger pushLogger;

    public FCMTokenProviderImpl(Context p0, yw4 p1, yw4 p2, PushNotificationLogger p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        context = p0;
        googleApiAvailabilityProvider = p1;
        firebaseMessagingProvider = p2;
        pushLogger = p3;
        return;
    }

    public static void a(FCMTokenProviderImpl p0, Function1 p1, Task p2) {
        FCMTokenProviderImpl.getCurrentToken$lambda$0(p0, p1, p2);
        return;
    }

    private static final void getCurrentToken$lambda$0(FCMTokenProviderImpl p0, Function1 p1, Task p2) {
        p2.getClass();
        p2.isSuccessful();
        if (if-eqz(Task.isSuccessful(..))) goto L_1b;
        p2.getResult();
        Task.getResult(..).getClass();
        pushLogger.obtainingTokenSuccess(Task.getResult(..));
        p1.invoke(Task.getResult(..));
        return;
      L_1b:
        Task.getResult(..).getException();
        pushLogger.obtainingTokenFailed(Task.getException(..));
        p1.invoke(0);
        return;
    }

    private final boolean isValidForThisDevice() {
        googleApiAvailabilityProvider.get();
        yw4.get(..).b(t82.a, context);
        if (if-nez(t82.b(..))) goto L_1c;
        pushLogger.logGooglePlayServicesAvailable();
        return 1;
      L_1c:
        pushLogger.logGooglePlayServicesUnavailable(t82.b(..));
        return 0;
      L_20:
        pushLogger.logGooglePlayServicesAvailabilityCheckFailed(t82.b(..));
        return 0;
    }

    public void getCurrentToken(Function1 p0) {
        p0.getClass();
        pushLogger.obtainingTokenStarted();
        FCMTokenProviderImpl.isValidForThisDevice();
        if (if-nez(FCMTokenProviderImpl.isValidForThisDevice(..))) goto L_15;
        p0.invoke(0);
        return;
      L_15:
        firebaseMessagingProvider.get();
        yw4.get(..).getClass();
        new TaskCompletionSource();
        new st4(24);
        i = yw4.get(..);
        e = new TaskCompletionSource(..);
        VarHandle.storeStoreFence();
        f.execute(new st4(..));
        new TaskCompletionSource(..).getTask();
        new ln0(6);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        TaskCompletionSource.getTask(..).addOnCompleteListener(new ln0(..));
        Task.addOnCompleteListener(..).getClass();
        return;
      L_51:
        pushLogger.obtainingTokenFailed(Task.addOnCompleteListener(..));
        p0.invoke(0);
        return;
    }

}

