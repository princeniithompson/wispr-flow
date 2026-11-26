// Package bundle: com.revenuecat.purchases.data (1 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.data.LogInResult
// ============================================================
package com.revenuecat.purchases.data;

public final class LogInResult {
    private final boolean created;
    private final CustomerInfo customerInfo;

    public LogInResult(CustomerInfo p0, boolean p1) {
        p0.getClass();
        new Object();
        customerInfo = p0;
        created = p1;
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
        if (if-eq(created, created)) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final boolean getCreated() {
        return created;
    }

    public final CustomerInfo getCustomerInfo() {
        return customerInfo;
    }

    public int hashCode() {
        customerInfo.hashCode();
        Boolean.hashCode(created);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("LogInResult(customerInfo=");
        new StringBuilder(..).append(customerInfo);
        new StringBuilder(..).append(", created=");
        sx2.s(new StringBuilder(..), created, 41);
        return sx2.s(..);
    }

}

