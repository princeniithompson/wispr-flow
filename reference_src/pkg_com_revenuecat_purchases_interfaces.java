// Package bundle: com.revenuecat.purchases.interfaces (27 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.Callback
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class Callback {
    public abstract void onReceived(Object p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.GetAmazonLWAConsentStatusCallback
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class GetAmazonLWAConsentStatusCallback {
    public abstract void onError(PurchasesError p0) {
        // native or abstract
    }

    public abstract void onSuccess(AmazonLWAConsentStatus p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.GetCustomerCenterConfigCallback
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class GetCustomerCenterConfigCallback {
    public abstract void onError(PurchasesError p0) {
        // native or abstract
    }

    public abstract void onSuccess(CustomerCenterConfigData p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.GetRewardVerificationResultCallback
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class GetRewardVerificationResultCallback {
    public abstract void onError(RewardVerificationError p0) {
        // native or abstract
    }

    public abstract void onReceived(RewardVerificationPollStatus p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.GetStoreProductsCallback
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class GetStoreProductsCallback {
    public abstract void onError(PurchasesError p0) {
        // native or abstract
    }

    public abstract void onReceived(List p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.GetStorefrontCallback
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class GetStorefrontCallback {
    public abstract void onError(PurchasesError p0) {
        // native or abstract
    }

    public abstract void onReceived(String p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.GetStorefrontLocaleCallback
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class GetStorefrontLocaleCallback {
    public abstract void onError(PurchasesError p0) {
        // native or abstract
    }

    public abstract void onReceived(Locale p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.GetVirtualCurrenciesCallback
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class GetVirtualCurrenciesCallback {
    public abstract void onError(PurchasesError p0) {
        // native or abstract
    }

    public abstract void onReceived(VirtualCurrencies p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.LogInCallback
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class LogInCallback {
    public abstract void onError(PurchasesError p0) {
        // native or abstract
    }

    public abstract void onReceived(CustomerInfo p0, boolean p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.ManageSubscriptionsCallback
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class ManageSubscriptionsCallback {
    public abstract void onError(PurchasesError p0) {
        // native or abstract
    }

    public abstract void onSuccess() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.PollRewardVerificationCallback
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class PollRewardVerificationCallback {
    public abstract void onCompleted(RewardVerificationResult p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.ProductChangeCallback
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class ProductChangeCallback {
    public abstract void onCompleted(StoreTransaction p0, CustomerInfo p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.PurchaseCallback
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class PurchaseCallback {
    public abstract void onCompleted(StoreTransaction p0, CustomerInfo p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.PurchaseErrorCallback
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class PurchaseErrorCallback {
    public abstract void onError(PurchasesError p0, boolean p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.ReceiveCustomerInfoCallback
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class ReceiveCustomerInfoCallback {
    public abstract void onError(PurchasesError p0) {
        // native or abstract
    }

    public abstract void onReceived(CustomerInfo p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.ReceiveOfferingsCallback
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class ReceiveOfferingsCallback {
    public abstract void onError(PurchasesError p0) {
        // native or abstract
    }

    public abstract void onReceived(Offerings p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.RedeemWebPurchaseListener
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class RedeemWebPurchaseListener {
    public abstract void handleResult(RedeemWebPurchaseListener$Result p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.StorefrontProvider
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class StorefrontProvider {
    public abstract String getStorefront() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.SyncAttributesAndOfferingsCallback
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class SyncAttributesAndOfferingsCallback {
    public abstract void onError(PurchasesError p0) {
        // native or abstract
    }

    public abstract void onSuccess(Offerings p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.SyncPurchasesCallback
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class SyncPurchasesCallback {
    public abstract void onError(PurchasesError p0) {
        // native or abstract
    }

    public abstract void onSuccess(CustomerInfo p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.UpdatedCustomerInfoListener
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class UpdatedCustomerInfoListener {
    public abstract void onReceived(CustomerInfo p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.RedeemWebPurchaseListener$Result
// ============================================================
package com.revenuecat.purchases.interfaces;

public abstract class RedeemWebPurchaseListener$Result {
    private RedeemWebPurchaseListener$Result() {
        new Object();
        return;
    }

    public RedeemWebPurchaseListener$Result(DefaultConstructorMarker p0) {
        new RedeemWebPurchaseListener$Result();
        return;
    }

    public final boolean isSuccess() {
        if (if-eqz(v0)) goto L_6;
        return 1;
      L_6:
        if (if-eqz(v0)) goto L_c;
        return 0;
      L_c:
        1.equals(RedeemWebPurchaseListener$Result$InvalidToken.INSTANCE);
        if (if-eqz(Object.equals(..))) goto L_15;
        return 0;
      L_15:
        if (if-eqz(Object.equals(..))) goto L_1a;
        return 0;
      L_1a:
        1.equals(RedeemWebPurchaseListener$Result$PurchaseBelongsToOtherUser.INSTANCE);
        if (if-eqz(Object.equals(..))) goto L_23;
        return 0;
      L_23:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.RedeemWebPurchaseListener$Result$Error
// ============================================================
package com.revenuecat.purchases.interfaces;

public final class RedeemWebPurchaseListener$Result$Error extends RedeemWebPurchaseListener$Result {
    private final PurchasesError error;

    public RedeemWebPurchaseListener$Result$Error(PurchasesError p0) {
        p0.getClass();
        new RedeemWebPurchaseListener$Result(0);
        error = p0;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(error, error);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final PurchasesError getError() {
        return error;
    }

    public int hashCode() {
        error.hashCode();
        return PurchasesError.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Error(error=");
        new StringBuilder(..).append(error);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.RedeemWebPurchaseListener$Result$Expired
// ============================================================
package com.revenuecat.purchases.interfaces;

public final class RedeemWebPurchaseListener$Result$Expired extends RedeemWebPurchaseListener$Result {
    private final String obfuscatedEmail;

    public RedeemWebPurchaseListener$Result$Expired(String p0) {
        p0.getClass();
        new RedeemWebPurchaseListener$Result(0);
        obfuscatedEmail = p0;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(obfuscatedEmail, obfuscatedEmail);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getObfuscatedEmail() {
        return obfuscatedEmail;
    }

    public int hashCode() {
        obfuscatedEmail.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Expired(obfuscatedEmail=");
        sx2.r(new StringBuilder(..), obfuscatedEmail, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.RedeemWebPurchaseListener$Result$InvalidToken
// ============================================================
package com.revenuecat.purchases.interfaces;

public final class RedeemWebPurchaseListener$Result$InvalidToken extends RedeemWebPurchaseListener$Result {
    public static final RedeemWebPurchaseListener$Result$InvalidToken INSTANCE;

    static <clinit>() {
        new RedeemWebPurchaseListener$Result$InvalidToken();
        INSTANCE = new RedeemWebPurchaseListener$Result$InvalidToken(..);
        return;
    }

    private RedeemWebPurchaseListener$Result$InvalidToken() {
        new RedeemWebPurchaseListener$Result(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.RedeemWebPurchaseListener$Result$PurchaseBelongsToOtherUser
// ============================================================
package com.revenuecat.purchases.interfaces;

public final class RedeemWebPurchaseListener$Result$PurchaseBelongsToOtherUser extends RedeemWebPurchaseListener$Result {
    public static final RedeemWebPurchaseListener$Result$PurchaseBelongsToOtherUser INSTANCE;

    static <clinit>() {
        new RedeemWebPurchaseListener$Result$PurchaseBelongsToOtherUser();
        INSTANCE = new RedeemWebPurchaseListener$Result$PurchaseBelongsToOtherUser(..);
        return;
    }

    private RedeemWebPurchaseListener$Result$PurchaseBelongsToOtherUser() {
        new RedeemWebPurchaseListener$Result(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.interfaces.RedeemWebPurchaseListener$Result$Success
// ============================================================
package com.revenuecat.purchases.interfaces;

public final class RedeemWebPurchaseListener$Result$Success extends RedeemWebPurchaseListener$Result {
    private final CustomerInfo customerInfo;

    public RedeemWebPurchaseListener$Result$Success(CustomerInfo p0) {
        p0.getClass();
        new RedeemWebPurchaseListener$Result(0);
        customerInfo = p0;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(customerInfo, customerInfo);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final CustomerInfo getCustomerInfo() {
        return customerInfo;
    }

    public int hashCode() {
        customerInfo.hashCode();
        return CustomerInfo.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Success(customerInfo=");
        new StringBuilder(..).append(customerInfo);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}

