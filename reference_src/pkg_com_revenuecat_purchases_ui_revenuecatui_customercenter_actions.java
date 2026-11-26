// Package bundle: com.revenuecat.purchases.ui.revenuecatui.customercenter.actions (15 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.actions.CustomerCenterAction
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.actions;

public abstract class CustomerCenterAction {
    public static final int $stable;

    private CustomerCenterAction() {
        new Object();
        return;
    }

    public CustomerCenterAction(DefaultConstructorMarker p0) {
        new CustomerCenterAction();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.actions.CustomerCenterAction$ContactSupport
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.actions;

public final class CustomerCenterAction$ContactSupport extends CustomerCenterAction {
    public static final int $stable;
    private final String email;

    public CustomerCenterAction$ContactSupport(String p0) {
        p0.getClass();
        new CustomerCenterAction(0);
        email = p0;
        return;
    }

    public static CustomerCenterAction$ContactSupport copy$default(CustomerCenterAction$ContactSupport p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(email);
        return CustomerCenterAction$ContactSupport.copy(..);
    }

    public final String component1() {
        return email;
    }

    public final CustomerCenterAction$ContactSupport copy(String p0) {
        p0.getClass();
        new CustomerCenterAction$ContactSupport(p0);
        return new CustomerCenterAction$ContactSupport(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(email, email);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getEmail() {
        return email;
    }

    public int hashCode() {
        email.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ContactSupport(email=");
        sx2.r(new StringBuilder(..), email, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.actions.CustomerCenterAction$CustomActionSelected
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.actions;

public final class CustomerCenterAction$CustomActionSelected extends CustomerCenterAction {
    public static final int $stable = 8;
    private final CustomActionData customActionData;

    public CustomerCenterAction$CustomActionSelected(CustomActionData p0) {
        p0.getClass();
        new CustomerCenterAction(0);
        customActionData = p0;
        return;
    }

    public static CustomerCenterAction$CustomActionSelected copy$default(CustomerCenterAction$CustomActionSelected p0, CustomActionData p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(customActionData);
        return CustomerCenterAction$CustomActionSelected.copy(..);
    }

    public final CustomActionData component1() {
        return customActionData;
    }

    public final CustomerCenterAction$CustomActionSelected copy(CustomActionData p0) {
        p0.getClass();
        new CustomerCenterAction$CustomActionSelected(p0);
        return new CustomerCenterAction$CustomActionSelected(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(customActionData, customActionData);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final CustomActionData getCustomActionData() {
        return customActionData;
    }

    public int hashCode() {
        customActionData.hashCode();
        return CustomActionData.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CustomActionSelected(customActionData=");
        new StringBuilder(..).append(customActionData);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.actions.CustomerCenterAction$DismissPromotionalOffer
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.actions;

public final class CustomerCenterAction$DismissPromotionalOffer extends CustomerCenterAction {
    public static final int $stable = 8;
    private final CustomerCenterConfigData$HelpPath originalPath;

    public CustomerCenterAction$DismissPromotionalOffer(CustomerCenterConfigData$HelpPath p0) {
        p0.getClass();
        new CustomerCenterAction(0);
        originalPath = p0;
        return;
    }

    public static CustomerCenterAction$DismissPromotionalOffer copy$default(CustomerCenterAction$DismissPromotionalOffer p0, CustomerCenterConfigData$HelpPath p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(originalPath);
        return CustomerCenterAction$DismissPromotionalOffer.copy(..);
    }

    public final CustomerCenterConfigData$HelpPath component1() {
        return originalPath;
    }

    public final CustomerCenterAction$DismissPromotionalOffer copy(CustomerCenterConfigData$HelpPath p0) {
        p0.getClass();
        new CustomerCenterAction$DismissPromotionalOffer(p0);
        return new CustomerCenterAction$DismissPromotionalOffer(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(originalPath, originalPath);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final CustomerCenterConfigData$HelpPath getOriginalPath() {
        return originalPath;
    }

    public int hashCode() {
        originalPath.hashCode();
        return CustomerCenterConfigData$HelpPath.hashCode(..);
    }

    public String toString() {
        new StringBuilder("DismissPromotionalOffer(originalPath=");
        new StringBuilder(..).append(originalPath);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.actions.CustomerCenterAction$DismissRestoreDialog
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.actions;

public final class CustomerCenterAction$DismissRestoreDialog extends CustomerCenterAction {
    public static final int $stable;
    public static final CustomerCenterAction$DismissRestoreDialog INSTANCE;

    static <clinit>() {
        new CustomerCenterAction$DismissRestoreDialog();
        INSTANCE = new CustomerCenterAction$DismissRestoreDialog(..);
        return;
    }

    private CustomerCenterAction$DismissRestoreDialog() {
        new CustomerCenterAction(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.actions.CustomerCenterAction$DismissSupportTicketSuccessSnackbar
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.actions;

public final class CustomerCenterAction$DismissSupportTicketSuccessSnackbar extends CustomerCenterAction {
    public static final int $stable;
    public static final CustomerCenterAction$DismissSupportTicketSuccessSnackbar INSTANCE;

    static <clinit>() {
        new CustomerCenterAction$DismissSupportTicketSuccessSnackbar();
        INSTANCE = new CustomerCenterAction$DismissSupportTicketSuccessSnackbar(..);
        return;
    }

    private CustomerCenterAction$DismissSupportTicketSuccessSnackbar() {
        new CustomerCenterAction(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.actions.CustomerCenterAction$NavigationButtonPressed
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.actions;

public final class CustomerCenterAction$NavigationButtonPressed extends CustomerCenterAction {
    public static final int $stable;
    public static final CustomerCenterAction$NavigationButtonPressed INSTANCE;

    static <clinit>() {
        new CustomerCenterAction$NavigationButtonPressed();
        INSTANCE = new CustomerCenterAction$NavigationButtonPressed(..);
        return;
    }

    private CustomerCenterAction$NavigationButtonPressed() {
        new CustomerCenterAction(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.actions.CustomerCenterAction$OpenURL
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.actions;

public final class CustomerCenterAction$OpenURL extends CustomerCenterAction {
    public static final int $stable;
    private final String url;

    public CustomerCenterAction$OpenURL(String p0) {
        p0.getClass();
        new CustomerCenterAction(0);
        url = p0;
        return;
    }

    public static CustomerCenterAction$OpenURL copy$default(CustomerCenterAction$OpenURL p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(url);
        return CustomerCenterAction$OpenURL.copy(..);
    }

    public final String component1() {
        return url;
    }

    public final CustomerCenterAction$OpenURL copy(String p0) {
        p0.getClass();
        new CustomerCenterAction$OpenURL(p0);
        return new CustomerCenterAction$OpenURL(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(url, url);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getUrl() {
        return url;
    }

    public int hashCode() {
        url.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("OpenURL(url=");
        sx2.r(new StringBuilder(..), url, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.actions.CustomerCenterAction$PathButtonPressed
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.actions;

public final class CustomerCenterAction$PathButtonPressed extends CustomerCenterAction {
    public static final int $stable = 8;
    private final CustomerCenterConfigData$HelpPath path;
    private final PurchaseInformation purchaseInformation;

    public CustomerCenterAction$PathButtonPressed(CustomerCenterConfigData$HelpPath p0, PurchaseInformation p1) {
        p0.getClass();
        new CustomerCenterAction(0);
        path = p0;
        purchaseInformation = p1;
        return;
    }

    public static CustomerCenterAction$PathButtonPressed copy$default(CustomerCenterAction$PathButtonPressed p0, CustomerCenterConfigData$HelpPath p1, PurchaseInformation p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(path, purchaseInformation);
        return CustomerCenterAction$PathButtonPressed.copy(..);
    }

    public final CustomerCenterConfigData$HelpPath component1() {
        return path;
    }

    public final PurchaseInformation component2() {
        return purchaseInformation;
    }

    public final CustomerCenterAction$PathButtonPressed copy(CustomerCenterConfigData$HelpPath p0, PurchaseInformation p1) {
        p0.getClass();
        new CustomerCenterAction$PathButtonPressed(p0, p1);
        return new CustomerCenterAction$PathButtonPressed(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(path, path);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(purchaseInformation, purchaseInformation);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final CustomerCenterConfigData$HelpPath getPath() {
        return path;
    }

    public final PurchaseInformation getPurchaseInformation() {
        return purchaseInformation;
    }

    public int hashCode() {
        path.hashCode();
        if (if-nez(purchaseInformation)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return CustomerCenterConfigData$HelpPath.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PathButtonPressed(path=");
        new StringBuilder(..).append(path);
        new StringBuilder(..).append(", purchaseInformation=");
        new StringBuilder(..).append(purchaseInformation);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.actions.CustomerCenterAction$PerformRestore
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.actions;

public final class CustomerCenterAction$PerformRestore extends CustomerCenterAction {
    public static final int $stable;
    public static final CustomerCenterAction$PerformRestore INSTANCE;

    static <clinit>() {
        new CustomerCenterAction$PerformRestore();
        INSTANCE = new CustomerCenterAction$PerformRestore(..);
        return;
    }

    private CustomerCenterAction$PerformRestore() {
        new CustomerCenterAction(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.actions.CustomerCenterAction$PurchasePromotionalOffer
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.actions;

public final class CustomerCenterAction$PurchasePromotionalOffer extends CustomerCenterAction {
    public static final int $stable = 8;
    private final SubscriptionOption subscriptionOption;

    public CustomerCenterAction$PurchasePromotionalOffer(SubscriptionOption p0) {
        p0.getClass();
        new CustomerCenterAction(0);
        subscriptionOption = p0;
        return;
    }

    public static CustomerCenterAction$PurchasePromotionalOffer copy$default(CustomerCenterAction$PurchasePromotionalOffer p0, SubscriptionOption p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(subscriptionOption);
        return CustomerCenterAction$PurchasePromotionalOffer.copy(..);
    }

    public final SubscriptionOption component1() {
        return subscriptionOption;
    }

    public final CustomerCenterAction$PurchasePromotionalOffer copy(SubscriptionOption p0) {
        p0.getClass();
        new CustomerCenterAction$PurchasePromotionalOffer(p0);
        return new CustomerCenterAction$PurchasePromotionalOffer(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(subscriptionOption, subscriptionOption);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final SubscriptionOption getSubscriptionOption() {
        return subscriptionOption;
    }

    public int hashCode() {
        subscriptionOption.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PurchasePromotionalOffer(subscriptionOption=");
        new StringBuilder(..).append(subscriptionOption);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.actions.CustomerCenterAction$SelectPurchase
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.actions;

public final class CustomerCenterAction$SelectPurchase extends CustomerCenterAction {
    public static final int $stable = 8;
    private final PurchaseInformation purchase;

    public CustomerCenterAction$SelectPurchase(PurchaseInformation p0) {
        p0.getClass();
        new CustomerCenterAction(0);
        purchase = p0;
        return;
    }

    public static CustomerCenterAction$SelectPurchase copy$default(CustomerCenterAction$SelectPurchase p0, PurchaseInformation p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(purchase);
        return CustomerCenterAction$SelectPurchase.copy(..);
    }

    public final PurchaseInformation component1() {
        return purchase;
    }

    public final CustomerCenterAction$SelectPurchase copy(PurchaseInformation p0) {
        p0.getClass();
        new CustomerCenterAction$SelectPurchase(p0);
        return new CustomerCenterAction$SelectPurchase(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(purchase, purchase);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final PurchaseInformation getPurchase() {
        return purchase;
    }

    public int hashCode() {
        purchase.hashCode();
        return PurchaseInformation.hashCode(..);
    }

    public String toString() {
        new StringBuilder("SelectPurchase(purchase=");
        new StringBuilder(..).append(purchase);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.actions.CustomerCenterAction$ShowPaywall
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.actions;

public final class CustomerCenterAction$ShowPaywall extends CustomerCenterAction {
    public static final int $stable;
    public static final CustomerCenterAction$ShowPaywall INSTANCE;

    static <clinit>() {
        new CustomerCenterAction$ShowPaywall();
        INSTANCE = new CustomerCenterAction$ShowPaywall(..);
        return;
    }

    private CustomerCenterAction$ShowPaywall() {
        new CustomerCenterAction(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.actions.CustomerCenterAction$ShowSupportTicketCreation
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.actions;

public final class CustomerCenterAction$ShowSupportTicketCreation extends CustomerCenterAction {
    public static final int $stable;
    public static final CustomerCenterAction$ShowSupportTicketCreation INSTANCE;

    static <clinit>() {
        new CustomerCenterAction$ShowSupportTicketCreation();
        INSTANCE = new CustomerCenterAction$ShowSupportTicketCreation(..);
        return;
    }

    private CustomerCenterAction$ShowSupportTicketCreation() {
        new CustomerCenterAction(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.actions.CustomerCenterAction$ShowVirtualCurrencyBalances
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.actions;

public final class CustomerCenterAction$ShowVirtualCurrencyBalances extends CustomerCenterAction {
    public static final int $stable;
    public static final CustomerCenterAction$ShowVirtualCurrencyBalances INSTANCE;

    static <clinit>() {
        new CustomerCenterAction$ShowVirtualCurrencyBalances();
        INSTANCE = new CustomerCenterAction$ShowVirtualCurrencyBalances(..);
        return;
    }

    private CustomerCenterAction$ShowVirtualCurrencyBalances() {
        new CustomerCenterAction(0);
        return;
    }

}

