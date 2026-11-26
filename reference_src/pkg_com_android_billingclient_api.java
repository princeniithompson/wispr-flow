// Package bundle: com.android.billingclient.api (3 classes)

// ============================================================
// CLASS: com.android.billingclient.api.ProxyBillingActivity
// ============================================================
package com.android.billingclient.api;

public class ProxyBillingActivity extends Activity {
    public boolean A;
    public ResultReceiver d;
    public boolean e;
    public boolean i;
    public int v;
    public long w;

    public ProxyBillingActivity() {
        new Activity();
        return;
    }

    public static zzjd a(int p0, Intent p1) {
        if (if-nez(p1)) goto L_1c;
        if (if-eq(p0, -1)) goto L_19;
        if (if-eqz(p0)) goto L_16;
        if (if-eq(p0, 3)) goto L_13;
        if (if-eq(p0, 4)) goto L_10;
        return zzjd.R1;
      L_10:
        return zzjd.Q1;
      L_13:
        return zzjd.P1;
      L_16:
        return zzjd.O1;
      L_19:
        return zzjd.N1;
      L_1c:
        4.getExtras();
        if (if-nez(Intent.getExtras(..))) goto L_25;
        return zzjd.a0;
      L_25:
        if (if-ne(zzjd.a0, 5)) goto L_2b;
        return zzjd.n2;
      L_2b:
        return zzjd.e;
    }

    public final Intent b(zzjd p0, long p1) {
        ProxyBillingActivity.c();
        ProxyBillingActivity.c(..).putExtra("RESPONSE_CODE", 6);
        ProxyBillingActivity.c(..).putExtra("DEBUG_MESSAGE", "An internal error occurred.");
        h20.a();
        a = 6;
        c = "An internal error occurred.";
        h20.a(..).a();
        e57.b(p0, 2, h.a(..), 0, zzjk.e);
        e57.b(..).b();
        ProxyBillingActivity.c(..).putExtra("FAILURE_LOGGING_PAYLOAD", h.b(..));
        ProxyBillingActivity.c(..).putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        ProxyBillingActivity.c(..).putExtra("billingClientTransactionId", p1, v8);
        ProxyBillingActivity.c(..).putExtra("wasServiceAutoReconnected", A);
        return ProxyBillingActivity.c(..);
    }

    public final Intent c() {
        new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        Context.getApplicationContext();
        Context.getApplicationContext(..).getPackageName();
        new Intent(..).setPackage(Context.getPackageName(..));
        return new Intent(..);
    }

    public final void onActivityResult(int p0, int p1, Intent p2) {
        Activity.onActivityResult(p0, p1, p2);
        if (if-eq(p0, 100)) goto L_5f;
        if (if-ne(p0, 110)) goto L_15;
        if (if-nez(p2)) goto L_13;
      L_11:
      L_13:
      L_15:
        if (if-ne(p0, 101)) goto L_47;
        if (if-nez(p2)) goto L_22;
        a.i("ProxyBillingActivity", "Got null intent!");
      L_20:
      L_22:
        p2.getExtras();
        if (if-nez(Intent.getExtras(..))) goto L_30;
        a.i("ProxyBillingActivity", "Unexpected null bundle received!");
      L_30:
        "Unexpected null bundle received!".getInt("IN_APP_MESSAGE_RESPONSE_CODE", 0);
      L_36:
        if (if-eqz(d)) goto L_113;
        if (if-nez(p2)) goto L_3e;
      L_3e:
        0.getExtras();
      L_42:
        d.send(BaseBundle.getInt(..), Intent.getExtras(..));
      L_47:
        new StringBuilder("Got onActivityResult with wrong requestCode: ");
        new StringBuilder(..).append(BaseBundle.getInt(..));
        new StringBuilder(..).append("; skipping...");
        new StringBuilder(..).toString();
        a.i("ProxyBillingActivity", StringBuilder.toString(..));
      L_5f:
        if (if-nez("Got onActivityResult with wrong requestCode: ")) goto L_13;
      L_62:
        a.e("Got onActivityResult with wrong requestCode: ", "ProxyBillingActivity");
        if (if-ne(new StringBuilder(..), -1)) goto L_6e;
        if (if-eqz(a)) goto L_88;
      L_6e:
        new StringBuilder("Activity finished with resultCode ");
        new StringBuilder(..).append(-1);
        new StringBuilder(..).append(" and billing's responseCode: ");
        new StringBuilder(..).append(a);
        new StringBuilder(..).toString();
        a.i("ProxyBillingActivity", StringBuilder.toString(..));
      L_88:
        if (if-eq(1, 1)) goto L_a1;
        new StringBuilder("Got null data with resultCode ");
        new StringBuilder(..).append(-1);
        new StringBuilder(..).append("!");
        new StringBuilder(..).toString();
        a.i("ProxyBillingActivity", StringBuilder.toString(..));
      L_a1:
        Intent.getExtras();
        if (if-nez(Intent.getExtras(..))) goto L_ac;
        a.i("ProxyBillingActivity", "Got null bundle!");
      L_ac:
        ProxyBillingActivity.a(-1, "Got onActivityResult with wrong requestCode: ");
        ProxyBillingActivity.a(..).equals(zzjd.e);
        if (if-nez(Object.equals(..))) goto L_c3;
        ProxyBillingActivity.a(-1, "Got onActivityResult with wrong requestCode: ");
        ProxyBillingActivity.b(ProxyBillingActivity.a(..), w, StringBuilder.toString(..));
      L_c3:
        Intent.getExtras();
        Intent.getExtras(..).getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
        if (if-eqz(BaseBundle.getString(..))) goto L_ed;
        new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
        Context.getApplicationContext();
        Context.getApplicationContext(..).getPackageName();
        new Intent(..).setPackage(Context.getPackageName(..));
        new Intent(..).putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", BaseBundle.getString(..));
        new Intent(..).putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
      L_ed:
        ProxyBillingActivity.c();
        new Intent(..).getExtras();
        ProxyBillingActivity.c(..).putExtras(Intent.getExtras(..));
        ProxyBillingActivity.c(..).putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
      L_fb:
        ProxyBillingActivity.c(..).putExtra("billingClientTransactionId", w, "INTENT_SOURCE");
        ProxyBillingActivity.c(..).putExtra("wasServiceAutoReconnected", A);
      L_109:
        if (if-ne(StringBuilder.toString(..), 110)) goto L_110;
        ProxyBillingActivity.c(..).putExtra("IS_FIRST_PARTY_PURCHASE", 1);
      L_110:
        Context.sendBroadcast(ProxyBillingActivity.c(..));
      L_113:
        e = 0;
        Activity.finish();
        return;
    }

    public final void onCreate(Bundle p0) {
        Activity.onCreate(p0);
        if (if-nez(p0)) goto L_db;
        a.h("ProxyBillingActivity", "Launching Play Store billing flow");
        v = 100;
        Activity.getIntent();
        Activity.getIntent(..).hasExtra("BUY_INTENT");
        if (if-eqz(Intent.hasExtra(..))) goto L_4c;
        Activity.getIntent();
        Activity.getIntent(..).getParcelableExtra("BUY_INTENT");
        Activity.getIntent();
        Activity.getIntent(..).hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT");
        if (if-eqz(Intent.hasExtra(..))) goto L_74;
        Activity.getIntent();
        Activity.getIntent(..).getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", 0);
        if (if-eqz(Intent.getBooleanExtra(..))) goto L_74;
        i = 1;
        v = 110;
      L_4c:
        Activity.getIntent();
        Activity.getIntent(..).hasExtra("IN_APP_MESSAGE_INTENT");
        if (if-eqz(Intent.hasExtra(..))) goto L_73;
        Activity.getIntent();
        Activity.getIntent(..).getParcelableExtra("IN_APP_MESSAGE_INTENT");
        Activity.getIntent();
        Activity.getIntent(..).getParcelableExtra("in_app_message_result_receiver");
        d = Intent.getParcelableExtra(..);
        v = 101;
      L_73:
      L_74:
        Activity.getIntent();
        Activity.getIntent(..).hasExtra("billingClientTransactionId");
        if (if-eqz(Intent.hasExtra(..))) goto L_8a;
        Activity.getIntent();
        Activity.getIntent(..).getLongExtra("billingClientTransactionId", 0L, "IS_FLOW_FROM_FIRST_PARTY_CLIENT");
        w = Intent.getLongExtra(..);
      L_8a:
        Activity.getIntent();
        Activity.getIntent(..).hasExtra("wasServiceAutoReconnected");
        if (if-eqz(Intent.hasExtra(..))) goto L_9e;
        Activity.getIntent();
        Activity.getIntent(..).getBooleanExtra("wasServiceAutoReconnected", 0);
        A = Intent.getBooleanExtra(..);
      L_9e:
        e = 1;
        0.getIntentSender();
        new Intent();
        Activity.startIntentSenderForResult(PendingIntent.getIntentSender(..), v, new Intent(..), 0, 0, 0);
        return;
        a.j("ProxyBillingActivity", "Got exception while trying to start a purchase flow.", 0);
        if (if-eqz(d)) goto L_c1;
        d.send(0, 0);
      L_c1:
        ProxyBillingActivity.b(zzjd.l2, w, v);
        if (if-eqz(i)) goto L_d2;
        ProxyBillingActivity.b(..).putExtra("IS_FIRST_PARTY_PURCHASE", 1);
      L_d2:
        Context.sendBroadcast(ProxyBillingActivity.b(..));
      L_d5:
        e = 0;
        Activity.finish();
        return;
      L_db:
        a.h("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
        p0.getBoolean("send_cancelled_broadcast_if_finished", 0);
        e = BaseBundle.getBoolean(..);
        p0.containsKey(v);
        if (if-eqz(BaseBundle.containsKey(..))) goto L_f6;
        p0.getParcelable(v);
        d = Bundle.getParcelable(..);
      L_f6:
        p0.getBoolean(new Intent(..), 0);
        i = BaseBundle.getBoolean(..);
        p0.getInt("activity_code", "IS_FIRST_PARTY_PURCHASE");
        v = BaseBundle.getInt(..);
        p0.containsKey(0);
        if (if-eqz(BaseBundle.containsKey(..))) goto L_110;
        p0.getLong(0);
        w = BaseBundle.getLong(..);
      L_110:
        p0.containsKey(0);
        if (if-eqz(BaseBundle.containsKey(..))) goto L_11c;
        p0.getBoolean(0);
        A = BaseBundle.getBoolean(..);
      L_11c:
        return;
    }

    public final void onDestroy() {
        Activity.onDestroy();
        Activity.isFinishing();
        if (if-nez(Activity.isFinishing(..))) goto L_a;
      L_a:
        if (if-eqz(e)) goto L_43;
        ProxyBillingActivity.c();
        ProxyBillingActivity.c(..).putExtra("RESPONSE_CODE", 1);
        ProxyBillingActivity.c(..).putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
        if (if-eqz(i)) goto L_28;
        ProxyBillingActivity.c(..).putExtra("IS_FIRST_PARTY_PURCHASE", 1);
      L_28:
        if (if-eq(v, 110)) goto L_32;
        if (if-ne(v, 100)) goto L_40;
      L_32:
        ProxyBillingActivity.c(..).putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        ProxyBillingActivity.c(..).putExtra("billingClientTransactionId", w, "LAUNCH_BILLING_FLOW");
      L_40:
        Context.sendBroadcast(ProxyBillingActivity.c(..));
      L_43:
        return;
    }

    public final void onSaveInstanceState(Bundle p0) {
        Activity.onSaveInstanceState(p0);
        if (if-eqz(d)) goto L_c;
        p0.putParcelable("in_app_message_result_receiver", d);
      L_c:
        p0.putBoolean("send_cancelled_broadcast_if_finished", e);
        p0.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", i);
        p0.putInt("activity_code", v);
        p0.putLong("billingClientTransactionId", w, "activity_code");
        p0.putBoolean("wasServiceAutoReconnected", A);
        return;
    }

}


// ============================================================
// CLASS: com.android.billingclient.api.ProxyBillingActivityV2
// ============================================================
package com.android.billingclient.api;

public class ProxyBillingActivityV2 extends en0 {
    public ResultReceiver A;
    public ResultReceiver B;
    public ResultReceiver L;
    public l8 d;
    public l8 e;
    public l8 i;
    public l8 v;
    public ResultReceiver w;

    public ProxyBillingActivityV2() {
        new en0();
        return;
    }

    public final void onCreate(Bundle p0) {
        en0.onCreate(p0);
        new k8(4);
        new e67(0);
        e = this;
        VarHandle.storeStoreFence();
        en0.registerForActivityResult(new k8(..), new e67(..));
        d = en0.registerForActivityResult(..);
        new k8(4);
        new bn6(6);
        e = this;
        VarHandle.storeStoreFence();
        en0.registerForActivityResult(new k8(..), new bn6(..));
        e = en0.registerForActivityResult(..);
        new k8(4);
        new nz6(2);
        e = this;
        VarHandle.storeStoreFence();
        en0.registerForActivityResult(new k8(..), new nz6(..));
        i = en0.registerForActivityResult(..);
        new k8(4);
        new e67(1);
        e = this;
        VarHandle.storeStoreFence();
        en0.registerForActivityResult(new k8(..), new e67(..));
        v = en0.registerForActivityResult(..);
        if (if-nez(p0)) goto L_14a;
        a.h("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        Activity.getIntent();
        Activity.getIntent(..).hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
        if (if-eqz(Intent.hasExtra(..))) goto L_a5;
        Activity.getIntent();
        Activity.getIntent(..).getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
        Activity.getIntent();
        Activity.getIntent(..).getParcelableExtra("alternative_billing_only_dialog_result_receiver");
        w = Intent.getParcelableExtra(..);
        Intent.getParcelableExtra(..).getClass();
        Intent.getParcelableExtra(..).getIntentSender();
        PendingIntent.getIntentSender(..).getClass();
        new jq2(PendingIntent.getIntentSender(..), 0, 0, 0);
        d.a(new jq2(..));
        return;
      L_a5:
        d.getIntent();
        Activity.getIntent(..).hasExtra("external_payment_dialog_pending_intent");
        if (if-eqz(Intent.hasExtra(..))) goto L_dc;
        d.getIntent();
        Activity.getIntent(..).getParcelableExtra("external_payment_dialog_pending_intent");
        d.getIntent();
        Activity.getIntent(..).getParcelableExtra("external_payment_dialog_result_receiver");
        A = Intent.getParcelableExtra(..);
        Intent.getParcelableExtra(..).getClass();
        Intent.getParcelableExtra(..).getIntentSender();
        PendingIntent.getIntentSender(..).getClass();
        new jq2(PendingIntent.getIntentSender(..), 0, 0, 0);
        e.a(new jq2(..));
        return;
      L_dc:
        e.getIntent();
        Activity.getIntent(..).hasExtra("external_offer_flow_pending_intent");
        if (if-eqz(Intent.hasExtra(..))) goto L_113;
        e.getIntent();
        Activity.getIntent(..).getParcelableExtra("external_offer_flow_pending_intent");
        e.getIntent();
        Activity.getIntent(..).getParcelableExtra("external_offer_flow_result_receiver");
        B = Intent.getParcelableExtra(..);
        Intent.getParcelableExtra(..).getClass();
        Intent.getParcelableExtra(..).getIntentSender();
        PendingIntent.getIntentSender(..).getClass();
        new jq2(PendingIntent.getIntentSender(..), 0, 0, 0);
        i.a(new jq2(..));
        return;
      L_113:
        i.getIntent();
        Activity.getIntent(..).hasExtra("launch_external_link_flow_pending_intent");
        if (if-eqz(Intent.hasExtra(..))) goto L_182;
        i.getIntent();
        Activity.getIntent(..).getParcelableExtra("launch_external_link_flow_pending_intent");
        i.getIntent();
        Activity.getIntent(..).getParcelableExtra(new jq2(..));
        L = Intent.getParcelableExtra(..);
        Intent.getParcelableExtra(..).getClass();
        Intent.getParcelableExtra(..).getIntentSender();
        PendingIntent.getIntentSender(..).getClass();
        new jq2(PendingIntent.getIntentSender(..), 0, 0, 0);
        l8.a(new jq2(..));
        return;
      L_14a:
        PendingIntent.getIntentSender(..).containsKey("external_payment_dialog_pending_intent");
        if (if-eqz(BaseBundle.containsKey(..))) goto L_158;
        PendingIntent.getIntentSender(..).getParcelable("external_payment_dialog_pending_intent");
        w = Bundle.getParcelable(..);
      L_158:
        PendingIntent.getIntentSender(..).containsKey("external_offer_flow_pending_intent");
        if (if-eqz(BaseBundle.containsKey(..))) goto L_166;
        PendingIntent.getIntentSender(..).getParcelable("external_offer_flow_pending_intent");
        A = Bundle.getParcelable(..);
      L_166:
        PendingIntent.getIntentSender(..).containsKey(Activity.getIntent(..));
        if (if-eqz(BaseBundle.containsKey(..))) goto L_174;
        PendingIntent.getIntentSender(..).getParcelable(Activity.getIntent(..));
        B = Bundle.getParcelable(..);
      L_174:
        PendingIntent.getIntentSender(..).containsKey(new jq2(..));
        if (if-eqz(BaseBundle.containsKey(..))) goto L_182;
        PendingIntent.getIntentSender(..).getParcelable(new jq2(..));
        L = Bundle.getParcelable(..);
      L_182:
        return;
    }

    public final void onSaveInstanceState(Bundle p0) {
        en0.onSaveInstanceState(p0);
        if (if-eqz(w)) goto L_c;
        p0.putParcelable("alternative_billing_only_dialog_result_receiver", w);
      L_c:
        if (if-eqz(A)) goto L_15;
        p0.putParcelable("external_payment_dialog_result_receiver", A);
      L_15:
        if (if-eqz(B)) goto L_1e;
        p0.putParcelable("external_offer_flow_result_receiver", B);
      L_1e:
        if (if-eqz(L)) goto L_27;
        p0.putParcelable("launch_external_link_result_receiver", L);
      L_27:
        return;
    }

}


// ============================================================
// CLASS: com.android.billingclient.api.Purchase
// ============================================================
package com.android.billingclient.api;

public final class Purchase {
    public final String a;
    public final String b;
    public final JSONObject c;

    public Purchase(String p0, String p1) {
        new Object();
        a = p0;
        b = p1;
        new JSONObject(p0);
        c = new JSONObject(..);
        return;
    }

    public final ArrayList a() {
        new ArrayList();
        c.has("productIds");
        if (if-eqz(JSONObject.has(..))) goto L_26;
        c.optJSONArray("productIds");
        if (if-eqz(JSONObject.optJSONArray(..))) goto L_35;
      L_16:
        JSONObject.optJSONArray(..).length();
        if (if-ge(0, JSONArray.length(..))) goto L_35;
        JSONObject.optJSONArray(..).optString(0);
        new ArrayList(..).add(JSONArray.optString(..));
      L_26:
        JSONObject.optJSONArray(..).has("productId");
        if (if-eqz(JSONObject.has(..))) goto L_35;
        JSONObject.optJSONArray(..).optString("productId");
        new ArrayList(..).add(JSONObject.optString(..));
      L_35:
        return new ArrayList(..);
    }

    public final String b() {
        c.optString("purchaseToken");
        c.optString("token", JSONObject.optString(..));
        return JSONObject.optString(..);
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        TextUtils.equals(a, a);
        if (if-eqz(TextUtils.equals(..))) goto L_21;
        TextUtils.equals(b, b);
        if (if-eqz(TextUtils.equals(..))) goto L_21;
        return 1;
      L_21:
        return 0;
    }

    public final int hashCode() {
        a.hashCode();
        return String.hashCode(..);
    }

    public final String toString() {
        String.valueOf(a);
        "Purchase. Json: ".concat(String.valueOf(..));
        return String.concat(..);
    }

}

