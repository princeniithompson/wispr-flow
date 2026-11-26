// Package bundle: com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation (14 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation.CustomerCenterAnimationType
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation;

public final class CustomerCenterAnimationType extends Enum {
    private static final CustomerCenterAnimationType[] $VALUES;
    public static final CustomerCenterAnimationType SLIDE_HORIZONTAL;

    private static final CustomerCenterAnimationType[] $values() {
        return v0;
    }

    static <clinit>() {
        new CustomerCenterAnimationType("SLIDE_HORIZONTAL", 0);
        SLIDE_HORIZONTAL = new CustomerCenterAnimationType(..);
        CustomerCenterAnimationType.$values();
        $VALUES = CustomerCenterAnimationType.$values(..);
        return;
    }

    private CustomerCenterAnimationType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static CustomerCenterAnimationType valueOf(String p0) {
        Enum.valueOf(CustomerCenterAnimationType.class, p0);
        return Enum.valueOf(..);
    }

    public static CustomerCenterAnimationType[] values() {
        CustomerCenterAnimationType.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation.CustomerCenterAnimations
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation;

public final class CustomerCenterAnimations {
    public static final int $stable;
    public static final CustomerCenterAnimations INSTANCE;

    static <clinit>() {
        new CustomerCenterAnimations();
        INSTANCE = new CustomerCenterAnimations(..);
        return;
    }

    private CustomerCenterAnimations() {
        new Object();
        return;
    }

    public final g getTransitionForNavigation(CustomerCenterDestination p0, CustomerCenterDestination p1, CustomerCenterNavigationState p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p2.isBackwardTransition(p0, p1);
        if (if-eqz(CustomerCenterNavigationState.isBackwardTransition(..))) goto L_21;
        i.k(CustomerCenterAnimations$getTransitionForNavigation$1.INSTANCE);
        i.m(CustomerCenterAnimations$getTransitionForNavigation$2.INSTANCE);
        new g(i.k(..), i.m(..));
        return new g(..);
      L_21:
        i.k(CustomerCenterAnimations$getTransitionForNavigation$3.INSTANCE);
        i.m(CustomerCenterAnimations$getTransitionForNavigation$4.INSTANCE);
        new g(i.k(..), i.m(..));
        return new g(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation.CustomerCenterDestination
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation;

public abstract class CustomerCenterDestination {
    public static final int $stable;
    private final CustomerCenterAnimationType animationType;

    private CustomerCenterDestination() {
        new Object();
        animationType = CustomerCenterAnimationType.SLIDE_HORIZONTAL;
        return;
    }

    public CustomerCenterDestination(DefaultConstructorMarker p0) {
        new CustomerCenterDestination();
        return;
    }

    public final CustomerCenterAnimationType getAnimationType() {
        return animationType;
    }

    public abstract String getTitle() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation.CustomerCenterNavigationState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation;

public final class CustomerCenterNavigationState {
    public static final int $stable;
    private final Deque backStack;
    private final String managementScreenTitle;
    private final boolean showingActivePurchasesScreen;

    public CustomerCenterNavigationState(boolean p0, String p1, Deque p2) {
        p2.getClass();
        new Object();
        showingActivePurchasesScreen = p0;
        managementScreenTitle = p1;
        backStack = p2;
        return;
    }

    public CustomerCenterNavigationState(boolean p0, String p1, Deque p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_11;
        new ArrayDeque();
        new CustomerCenterDestination$Main(p0, p1);
        new ArrayDeque(..).push(new CustomerCenterDestination$Main(..));
      L_11:
        new CustomerCenterNavigationState(p0, p1, new ArrayDeque(..));
        return;
    }

    private final boolean component1() {
        return showingActivePurchasesScreen;
    }

    private final String component2() {
        return managementScreenTitle;
    }

    public static CustomerCenterNavigationState copy$default(CustomerCenterNavigationState p0, boolean p1, String p2, Deque p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(showingActivePurchasesScreen, managementScreenTitle, backStack);
        return CustomerCenterNavigationState.copy(..);
    }

    public final Deque component3() {
        return backStack;
    }

    public final CustomerCenterNavigationState copy(boolean p0, String p1, Deque p2) {
        p2.getClass();
        new CustomerCenterNavigationState(p0, p1, p2);
        return new CustomerCenterNavigationState(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(showingActivePurchasesScreen, showingActivePurchasesScreen)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(managementScreenTitle, managementScreenTitle);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(backStack, backStack);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        return 1;
    }

    public final Deque getBackStack() {
        return backStack;
    }

    public final boolean getCanNavigateBack() {
        backStack.size();
        if (if-le(Deque.size(..), 1)) goto L_a;
        return 1;
      L_a:
        return 0;
    }

    public final CustomerCenterDestination getCurrentDestination() {
        backStack.peek();
        if (if-nez(Deque.peek(..))) goto L_13;
        new CustomerCenterDestination$Main(showingActivePurchasesScreen, managementScreenTitle);
      L_13:
        return new CustomerCenterDestination$Main(..);
    }

    public int hashCode() {
        Boolean.hashCode(showingActivePurchasesScreen);
        if (if-nez(managementScreenTitle)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        backStack.hashCode();
        return Object.hashCode(..);
    }

    public final boolean isBackwardTransition(CustomerCenterDestination p0, CustomerCenterDestination p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(v0)) goto L_10;
        if (if-nez(v0)) goto L_10;
        return 1;
      L_10:
        CollectionsKt.n0(backStack);
        CollectionsKt.n0(..).indexOf(p0);
        CollectionsKt.n0(..).indexOf(p1);
        if (if-eq(List.indexOf(..), -1)) goto L_29;
        if (if-ne(List.indexOf(..), -1)) goto L_25;
      L_25:
        if (if-le(List.indexOf(..), List.indexOf(..))) goto L_28;
        return 1;
      L_28:
        return 0;
      L_29:
        new StringBuilder("One of the destinations (");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(" [");
        new StringBuilder(..).append(List.indexOf(..));
        new StringBuilder(..).append("], ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append(" [");
        new StringBuilder(..).append(List.indexOf(..));
        new StringBuilder(..).append("]) is not in the back stack. Assuming forward transition.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.e(StringBuilder.toString(..));
        return 0;
    }

    public final CustomerCenterNavigationState pop() {
        CustomerCenterNavigationState.getCanNavigateBack();
        if (if-eqz(CustomerCenterNavigationState.getCanNavigateBack(..))) goto L_1a;
        new ArrayDeque(backStack);
        new ArrayDeque(..).pop();
        CustomerCenterNavigationState.copy$default(this, 0, 0, new ArrayDeque(..), 3, 0);
        return CustomerCenterNavigationState.copy$default(..);
      L_1a:
        return CustomerCenterNavigationState.copy$default(..);
    }

    public final CustomerCenterNavigationState popToMain() {
        new ArrayDeque(backStack);
      L_7:
        new ArrayDeque(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_19;
        new ArrayDeque(..).peek();
        if (if-nez(ArrayDeque.peek(..))) goto L_19;
        new ArrayDeque(..).pop();
      L_19:
        new ArrayDeque(..).isEmpty();
        if (if-eqz(ArrayDeque.isEmpty(..))) goto L_27;
        Logger.INSTANCE.e("Could not find Main destination in the back stack. Returning unchanged state.");
        return this;
      L_27:
        CustomerCenterNavigationState.copy$default(this, 0, 0, new ArrayDeque(..), 3, 0);
        return CustomerCenterNavigationState.copy$default(..);
    }

    public final CustomerCenterNavigationState push(CustomerCenterDestination p0) {
        p0.getClass();
        new ArrayDeque(backStack);
        new ArrayDeque(..).push(p0);
        CustomerCenterNavigationState.copy$default(this, 0, 0, new ArrayDeque(..), 3, 0);
        return CustomerCenterNavigationState.copy$default(..);
    }

    public String toString() {
        new StringBuilder("CustomerCenterNavigationState(showingActivePurchasesScreen=");
        new StringBuilder(..).append(showingActivePurchasesScreen);
        new StringBuilder(..).append(", managementScreenTitle=");
        new StringBuilder(..).append(managementScreenTitle);
        new StringBuilder(..).append(", backStack=");
        new StringBuilder(..).append(backStack);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation.CustomerCenterAnimations$getTransitionForNavigation$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation;

final class CustomerCenterAnimations$getTransitionForNavigation$1 extends Lambda {
    public static final CustomerCenterAnimations$getTransitionForNavigation$1 INSTANCE;

    static <clinit>() {
        new CustomerCenterAnimations$getTransitionForNavigation$1();
        INSTANCE = new CustomerCenterAnimations$getTransitionForNavigation$1(..);
        return;
    }

    public CustomerCenterAnimations$getTransitionForNavigation$1() {
        new Lambda(1);
        return;
    }

    public final Integer invoke(int p0) {
        Integer.valueOf(this);
        return Integer.valueOf(..);
    }

    public Object invoke(Object p0) {
        p0.intValue();
        CustomerCenterAnimations$getTransitionForNavigation$1.invoke(Number.intValue(..));
        return CustomerCenterAnimations$getTransitionForNavigation$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation.CustomerCenterAnimations$getTransitionForNavigation$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation;

final class CustomerCenterAnimations$getTransitionForNavigation$2 extends Lambda {
    public static final CustomerCenterAnimations$getTransitionForNavigation$2 INSTANCE;

    static <clinit>() {
        new CustomerCenterAnimations$getTransitionForNavigation$2();
        INSTANCE = new CustomerCenterAnimations$getTransitionForNavigation$2(..);
        return;
    }

    public CustomerCenterAnimations$getTransitionForNavigation$2() {
        new Lambda(1);
        return;
    }

    public final Integer invoke(int p0) {
        Integer.valueOf(p0);
        return Integer.valueOf(..);
    }

    public Object invoke(Object p0) {
        p0.intValue();
        CustomerCenterAnimations$getTransitionForNavigation$2.invoke(Number.intValue(..));
        return CustomerCenterAnimations$getTransitionForNavigation$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation.CustomerCenterAnimations$getTransitionForNavigation$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation;

final class CustomerCenterAnimations$getTransitionForNavigation$3 extends Lambda {
    public static final CustomerCenterAnimations$getTransitionForNavigation$3 INSTANCE;

    static <clinit>() {
        new CustomerCenterAnimations$getTransitionForNavigation$3();
        INSTANCE = new CustomerCenterAnimations$getTransitionForNavigation$3(..);
        return;
    }

    public CustomerCenterAnimations$getTransitionForNavigation$3() {
        new Lambda(1);
        return;
    }

    public final Integer invoke(int p0) {
        Integer.valueOf(p0);
        return Integer.valueOf(..);
    }

    public Object invoke(Object p0) {
        p0.intValue();
        CustomerCenterAnimations$getTransitionForNavigation$3.invoke(Number.intValue(..));
        return CustomerCenterAnimations$getTransitionForNavigation$3.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation.CustomerCenterAnimations$getTransitionForNavigation$4
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation;

final class CustomerCenterAnimations$getTransitionForNavigation$4 extends Lambda {
    public static final CustomerCenterAnimations$getTransitionForNavigation$4 INSTANCE;

    static <clinit>() {
        new CustomerCenterAnimations$getTransitionForNavigation$4();
        INSTANCE = new CustomerCenterAnimations$getTransitionForNavigation$4(..);
        return;
    }

    public CustomerCenterAnimations$getTransitionForNavigation$4() {
        new Lambda(1);
        return;
    }

    public final Integer invoke(int p0) {
        Integer.valueOf(this);
        return Integer.valueOf(..);
    }

    public Object invoke(Object p0) {
        p0.intValue();
        CustomerCenterAnimations$getTransitionForNavigation$4.invoke(Number.intValue(..));
        return CustomerCenterAnimations$getTransitionForNavigation$4.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation.CustomerCenterDestination$CreateSupportTicket
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation;

public final class CustomerCenterDestination$CreateSupportTicket extends CustomerCenterDestination {
    public static final int $stable;
    private final CreateSupportTicketData data;
    private final String title;

    public CustomerCenterDestination$CreateSupportTicket(CreateSupportTicketData p0, String p1) {
        p0.getClass();
        p1.getClass();
        new CustomerCenterDestination(0);
        data = p0;
        title = p1;
        return;
    }

    public static CustomerCenterDestination$CreateSupportTicket copy$default(CustomerCenterDestination$CreateSupportTicket p0, CreateSupportTicketData p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(data, title);
        return CustomerCenterDestination$CreateSupportTicket.copy(..);
    }

    public final CreateSupportTicketData component1() {
        return data;
    }

    public final String component2() {
        return title;
    }

    public final CustomerCenterDestination$CreateSupportTicket copy(CreateSupportTicketData p0, String p1) {
        p0.getClass();
        p1.getClass();
        new CustomerCenterDestination$CreateSupportTicket(p0, p1);
        return new CustomerCenterDestination$CreateSupportTicket(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(data, data);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(title, title);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final CreateSupportTicketData getData() {
        return data;
    }

    public String getTitle() {
        return title;
    }

    public int hashCode() {
        data.hashCode();
        title.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CreateSupportTicket(data=");
        new StringBuilder(..).append(data);
        new StringBuilder(..).append(", title=");
        sx2.r(new StringBuilder(..), title, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation.CustomerCenterDestination$FeedbackSurvey
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation;

public final class CustomerCenterDestination$FeedbackSurvey extends CustomerCenterDestination {
    public static final int $stable;
    private final FeedbackSurveyData data;
    private final String title;

    public CustomerCenterDestination$FeedbackSurvey(FeedbackSurveyData p0, String p1) {
        p0.getClass();
        p1.getClass();
        new CustomerCenterDestination(0);
        data = p0;
        title = p1;
        return;
    }

    public static CustomerCenterDestination$FeedbackSurvey copy$default(CustomerCenterDestination$FeedbackSurvey p0, FeedbackSurveyData p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(data, title);
        return CustomerCenterDestination$FeedbackSurvey.copy(..);
    }

    public final FeedbackSurveyData component1() {
        return data;
    }

    public final String component2() {
        return title;
    }

    public final CustomerCenterDestination$FeedbackSurvey copy(FeedbackSurveyData p0, String p1) {
        p0.getClass();
        p1.getClass();
        new CustomerCenterDestination$FeedbackSurvey(p0, p1);
        return new CustomerCenterDestination$FeedbackSurvey(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(data, data);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(title, title);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final FeedbackSurveyData getData() {
        return data;
    }

    public String getTitle() {
        return title;
    }

    public int hashCode() {
        data.hashCode();
        title.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("FeedbackSurvey(data=");
        new StringBuilder(..).append(data);
        new StringBuilder(..).append(", title=");
        sx2.r(new StringBuilder(..), title, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation.CustomerCenterDestination$Main
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation;

public final class CustomerCenterDestination$Main extends CustomerCenterDestination {
    public static final int $stable;
    private final String managementScreenTitle;
    private final boolean showingActivePurchasesScreen;
    private final String title;

    public CustomerCenterDestination$Main(boolean p0, String p1) {
        new CustomerCenterDestination(0);
        showingActivePurchasesScreen = p0;
        managementScreenTitle = p1;
        if (if-eqz(p0)) goto L_b;
      L_b:
      L_c:
        title = 0;
        return;
    }

    private final boolean component1() {
        return showingActivePurchasesScreen;
    }

    private final String component2() {
        return managementScreenTitle;
    }

    public static CustomerCenterDestination$Main copy$default(CustomerCenterDestination$Main p0, boolean p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(showingActivePurchasesScreen, managementScreenTitle);
        return CustomerCenterDestination$Main.copy(..);
    }

    public final CustomerCenterDestination$Main copy(boolean p0, String p1) {
        new CustomerCenterDestination$Main(p0, p1);
        return new CustomerCenterDestination$Main(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(showingActivePurchasesScreen, showingActivePurchasesScreen)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(managementScreenTitle, managementScreenTitle);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public String getTitle() {
        return title;
    }

    public int hashCode() {
        Boolean.hashCode(showingActivePurchasesScreen);
        if (if-nez(managementScreenTitle)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Main(showingActivePurchasesScreen=");
        new StringBuilder(..).append(showingActivePurchasesScreen);
        new StringBuilder(..).append(", managementScreenTitle=");
        sx2.r(new StringBuilder(..), managementScreenTitle, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation.CustomerCenterDestination$PromotionalOffer
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation;

public final class CustomerCenterDestination$PromotionalOffer extends CustomerCenterDestination {
    public static final int $stable;
    private final PromotionalOfferData data;
    private final PurchaseInformation purchaseInformation;
    private final String title;

    public CustomerCenterDestination$PromotionalOffer(PromotionalOfferData p0, PurchaseInformation p1) {
        p0.getClass();
        new CustomerCenterDestination(0);
        data = p0;
        purchaseInformation = p1;
        return;
    }

    public static CustomerCenterDestination$PromotionalOffer copy$default(CustomerCenterDestination$PromotionalOffer p0, PromotionalOfferData p1, PurchaseInformation p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(data, purchaseInformation);
        return CustomerCenterDestination$PromotionalOffer.copy(..);
    }

    public final PromotionalOfferData component1() {
        return data;
    }

    public final PurchaseInformation component2() {
        return purchaseInformation;
    }

    public final CustomerCenterDestination$PromotionalOffer copy(PromotionalOfferData p0, PurchaseInformation p1) {
        p0.getClass();
        new CustomerCenterDestination$PromotionalOffer(p0, p1);
        return new CustomerCenterDestination$PromotionalOffer(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(data, data);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(purchaseInformation, purchaseInformation);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final PromotionalOfferData getData() {
        return data;
    }

    public final PurchaseInformation getPurchaseInformation() {
        return purchaseInformation;
    }

    public String getTitle() {
        return title;
    }

    public int hashCode() {
        data.hashCode();
        if (if-nez(purchaseInformation)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return PromotionalOfferData.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PromotionalOffer(data=");
        new StringBuilder(..).append(data);
        new StringBuilder(..).append(", purchaseInformation=");
        new StringBuilder(..).append(purchaseInformation);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation.CustomerCenterDestination$SelectedPurchaseDetail
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation;

public final class CustomerCenterDestination$SelectedPurchaseDetail extends CustomerCenterDestination {
    public static final int $stable;
    private final PurchaseInformation purchaseInformation;
    private final String title;

    public CustomerCenterDestination$SelectedPurchaseDetail(PurchaseInformation p0, String p1) {
        p0.getClass();
        p1.getClass();
        new CustomerCenterDestination(0);
        purchaseInformation = p0;
        title = p1;
        return;
    }

    public static CustomerCenterDestination$SelectedPurchaseDetail copy$default(CustomerCenterDestination$SelectedPurchaseDetail p0, PurchaseInformation p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(purchaseInformation, title);
        return CustomerCenterDestination$SelectedPurchaseDetail.copy(..);
    }

    public final PurchaseInformation component1() {
        return purchaseInformation;
    }

    public final String component2() {
        return title;
    }

    public final CustomerCenterDestination$SelectedPurchaseDetail copy(PurchaseInformation p0, String p1) {
        p0.getClass();
        p1.getClass();
        new CustomerCenterDestination$SelectedPurchaseDetail(p0, p1);
        return new CustomerCenterDestination$SelectedPurchaseDetail(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(purchaseInformation, purchaseInformation);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(title, title);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final PurchaseInformation getPurchaseInformation() {
        return purchaseInformation;
    }

    public String getTitle() {
        return title;
    }

    public int hashCode() {
        purchaseInformation.hashCode();
        title.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("SelectedPurchaseDetail(purchaseInformation=");
        new StringBuilder(..).append(purchaseInformation);
        new StringBuilder(..).append(", title=");
        sx2.r(new StringBuilder(..), title, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation.CustomerCenterDestination$VirtualCurrencyBalances
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation;

public final class CustomerCenterDestination$VirtualCurrencyBalances extends CustomerCenterDestination {
    public static final int $stable;
    private final String title;

    public CustomerCenterDestination$VirtualCurrencyBalances(String p0) {
        new CustomerCenterDestination(0);
        title = p0;
        return;
    }

    public static CustomerCenterDestination$VirtualCurrencyBalances copy$default(CustomerCenterDestination$VirtualCurrencyBalances p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(title);
        return CustomerCenterDestination$VirtualCurrencyBalances.copy(..);
    }

    public final String component1() {
        return title;
    }

    public final CustomerCenterDestination$VirtualCurrencyBalances copy(String p0) {
        new CustomerCenterDestination$VirtualCurrencyBalances(p0);
        return new CustomerCenterDestination$VirtualCurrencyBalances(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(title, title);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public String getTitle() {
        return title;
    }

    public int hashCode() {
        if (if-nez(title)) goto L_6;
        return 0;
      L_6:
        0.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("VirtualCurrencyBalances(title=");
        sx2.r(new StringBuilder(..), title, 41);
        return sx2.r(..);
    }

}

