// Package bundle: io.customer.messaginginapp.store (3 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.store.InAppPreferenceStore
// ============================================================
package io.customer.messaginginapp.store;

public abstract class InAppPreferenceStore {
    public abstract void clearAll() {
        // native or abstract
    }

    public abstract void clearAllAnonymousData() {
        // native or abstract
    }

    public abstract void clearAnonymousTracking(String p0) {
        // native or abstract
    }

    public abstract void clearInboxMessageOpenedStatus(String p0) {
        // native or abstract
    }

    public abstract String getAnonymousMessages() {
        // native or abstract
    }

    public abstract long getAnonymousNextShowTime(String p0) {
        // native or abstract
    }

    public abstract int getAnonymousTimesShown(String p0) {
        // native or abstract
    }

    public abstract Boolean getInboxMessageOpenedStatus(String p0) {
        // native or abstract
    }

    public abstract String getNetworkResponse(String p0) {
        // native or abstract
    }

    public abstract void incrementAnonymousTimesShown(String p0) {
        // native or abstract
    }

    public abstract boolean isAnonymousDismissed(String p0) {
        // native or abstract
    }

    public abstract boolean isAnonymousInDelayPeriod(String p0) {
        // native or abstract
    }

    public abstract boolean isAnonymousMessagesExpired() {
        // native or abstract
    }

    public abstract void saveAnonymousMessages(String p0, long p1) {
        // native or abstract
    }

    public abstract void saveInboxMessageOpenedStatus(String p0, boolean p1) {
        // native or abstract
    }

    public abstract void saveNetworkResponse(String p0, String p1) {
        // native or abstract
    }

    public abstract void setAnonymousDismissed(String p0, boolean p1) {
        // native or abstract
    }

    public abstract void setAnonymousNextShowTime(String p0, long p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.store.InAppPreferenceStoreImpl
// ============================================================
package io.customer.messaginginapp.store;

public final class InAppPreferenceStoreImpl extends PreferenceStore {
    private static final String ANONYMOUS_DISMISSED_PREFIX = "broadcast_dismissed_";
    private static final String ANONYMOUS_MESSAGES_EXPIRY_KEY = "broadcast_messages_expiry";
    private static final String ANONYMOUS_MESSAGES_KEY = "broadcast_messages";
    private static final String ANONYMOUS_NEXT_SHOW_TIME_PREFIX = "broadcast_next_show_time_";
    private static final String ANONYMOUS_TIMES_SHOWN_PREFIX = "broadcast_times_shown_";
    public static final InAppPreferenceStoreImpl$Companion Companion = null;
    private static final String INBOX_MESSAGE_OPENED_PREFIX = "inbox_message_opened_";
    private final y63 prefsName$delegate;

    static <clinit>() {
        new InAppPreferenceStoreImpl$Companion(0);
        Companion = new InAppPreferenceStoreImpl$Companion(..);
        return;
    }

    public InAppPreferenceStoreImpl(Context p0) {
        p0.getClass();
        new PreferenceStore(p0);
        new s4(11);
        e = p0;
        VarHandle.storeStoreFence();
        a.b(new s4(..));
        prefsName$delegate = a.b(..);
        return;
    }

    public static String a(Context p0) {
        InAppPreferenceStoreImpl.prefsName_delegate$lambda$0(p0);
        return InAppPreferenceStoreImpl.prefsName_delegate$lambda$0(..);
    }

    private final void clearAnonymousMessages() {
        PreferenceStore.getPrefs();
        PreferenceStore.getPrefs(..).edit();
        SharedPreferences.edit(..).remove("broadcast_messages");
        SharedPreferences.edit(..).remove("broadcast_messages_expiry");
        SharedPreferences.edit(..).apply();
        return;
    }

    private final long getAnonymousMessagesExpiry() {
        PreferenceStore.getPrefs();
        PreferenceStore.getPrefs(..).getLong("broadcast_messages_expiry", 0L, v1);
        Long.valueOf(SharedPreferences.getLong(..), v3);
        b.a(Long.valueOf(..));
      L_1a:
        if (if-eqz(Result.e)) goto L_1f;
      L_1f:
        if (if-eqz(0)) goto L_27;
        0.longValue();
      L_27:
        return Long.longValue(..);
    }

    private final String getAnonymousMessagesRaw() {
        PreferenceStore.getPrefs();
        PreferenceStore.getPrefs(..).getString("broadcast_messages", 0);
        b.a(SharedPreferences.getString(..));
      L_15:
        if (if-eqz(Result.e)) goto L_1a;
      L_1a:
      L_1b:
        return b.a(..);
    }

    private static final String prefsName_delegate$lambda$0(Context p0) {
        p0.getPackageName();
        db0.i("io.customer.sdk.inApp.", Context.getPackageName(..));
        return db0.i(..);
    }

    public void clearAllAnonymousData() {
        PreferenceStore.getPrefs();
        PreferenceStore.getPrefs(..).edit();
        SharedPreferences.edit(..).remove("broadcast_messages");
        SharedPreferences.edit(..).remove("broadcast_messages_expiry");
        SharedPreferences.edit(..).apply();
        return;
    }

    public void clearAnonymousTracking(String p0) {
        p0.getClass();
        PreferenceStore.getPrefs();
        PreferenceStore.getPrefs(..).edit();
        new StringBuilder("broadcast_times_shown_");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        SharedPreferences.edit(..).remove(StringBuilder.toString(..));
        new StringBuilder("broadcast_dismissed_");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        SharedPreferences.edit(..).remove(StringBuilder.toString(..));
        new StringBuilder("broadcast_next_show_time_");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        SharedPreferences.edit(..).remove(StringBuilder.toString(..));
        SharedPreferences.edit(..).apply();
        return;
    }

    public void clearInboxMessageOpenedStatus(String p0) {
        p0.getClass();
        PreferenceStore.getPrefs();
        PreferenceStore.getPrefs(..).edit();
        new StringBuilder("inbox_message_opened_");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        SharedPreferences.edit(..).remove(StringBuilder.toString(..));
        SharedPreferences.edit(..).apply();
        return;
    }

    public String getAnonymousMessages() {
        InAppPreferenceStoreImpl.isAnonymousMessagesExpired();
        if (if-eqz(InAppPreferenceStoreImpl.isAnonymousMessagesExpired(..))) goto L_b;
        InAppPreferenceStoreImpl.clearAnonymousMessages();
        return 0;
      L_b:
        0.getAnonymousMessagesRaw();
        return InAppPreferenceStoreImpl.getAnonymousMessagesRaw(..);
    }

    public long getAnonymousNextShowTime(String p0) {
        p0.getClass();
        PreferenceStore.getPrefs();
        "broadcast_next_show_time_".concat(p0);
        PreferenceStore.getPrefs(..).getLong(String.concat(..), 0L, v2);
        Long.valueOf(SharedPreferences.getLong(..), String.concat(..));
        b.a(Long.valueOf(..));
      L_21:
        if (if-eqz(Result.e)) goto L_26;
      L_26:
        if (if-eqz(0)) goto L_2e;
        0.longValue();
      L_2e:
        return Long.longValue(..);
    }

    public int getAnonymousTimesShown(String p0) {
        p0.getClass();
        PreferenceStore.getPrefs();
        "broadcast_times_shown_".concat(p0);
        PreferenceStore.getPrefs(..).getInt(String.concat(..), 0);
        Integer.valueOf(SharedPreferences.getInt(..));
        b.a(Integer.valueOf(..));
      L_20:
        if (if-eqz(Result.e)) goto L_25;
      L_25:
        if (if-eqz(0)) goto L_2d;
        0.intValue();
      L_2d:
        return Integer.intValue(..);
    }

    public Boolean getInboxMessageOpenedStatus(String p0) {
        p0.getClass();
        PreferenceStore.getPrefs();
        "inbox_message_opened_".concat(p0);
        PreferenceStore.getPrefs(..).contains(String.concat(..));
        if (if-eqz(SharedPreferences.contains(..))) goto L_26;
        "inbox_message_opened_".concat(p0);
        PreferenceStore.getPrefs(..).getBoolean(String.concat(..), 0);
        Boolean.valueOf(SharedPreferences.getBoolean(..));
      L_26:
      L_28:
        b.a(0);
      L_2e:
        if (if-eqz(Result.e)) goto L_33;
      L_33:
      L_34:
        return b.a(..);
    }

    public String getNetworkResponse(String p0) {
        p0.getClass();
        PreferenceStore.getPrefs();
        PreferenceStore.getPrefs(..).getString(p0, 0);
        b.a(SharedPreferences.getString(..));
      L_16:
        if (if-eqz(Result.e)) goto L_1b;
      L_1b:
      L_1c:
        return b.a(..);
    }

    public String getPrefsName() {
        prefsName$delegate.getValue();
        return y63.getValue(..);
    }

    public void incrementAnonymousTimesShown(String p0) {
        p0.getClass();
        PreferenceStore.getPrefs();
        PreferenceStore.getPrefs(..).edit();
        InAppPreferenceStoreImpl.getAnonymousTimesShown(p0);
        db0.i("broadcast_times_shown_", p0);
        SharedPreferences.edit(..).putInt(db0.i(..), InAppPreferenceStoreImpl.getAnonymousTimesShown(..));
        SharedPreferences.edit(..).apply();
        return;
    }

    public boolean isAnonymousDismissed(String p0) {
        p0.getClass();
        PreferenceStore.getPrefs();
        "broadcast_dismissed_".concat(p0);
        PreferenceStore.getPrefs(..).getBoolean(String.concat(..), 0);
        Boolean.valueOf(SharedPreferences.getBoolean(..));
        b.a(Boolean.valueOf(..));
      L_20:
        if (if-eqz(Result.e)) goto L_25;
      L_25:
        if (if-eqz(0)) goto L_2d;
        0.booleanValue();
      L_2d:
        return Boolean.booleanValue(..);
    }

    public boolean isAnonymousInDelayPeriod(String p0) {
        p0.getClass();
        InAppPreferenceStoreImpl.getAnonymousNextShowTime(p0);
        if (if-lez(0L)) goto L_17;
        System.currentTimeMillis();
        if (if-gez(InAppPreferenceStoreImpl.getAnonymousNextShowTime(..))) goto L_17;
        return 1;
      L_17:
        return 0;
    }

    public boolean isAnonymousMessagesExpired() {
        PreferenceStore.getPrefs();
        PreferenceStore.getPrefs(..).getLong("broadcast_messages_expiry", 0L, v3);
        if (if-lez(PreferenceStore.getPrefs(..))) goto L_1f;
        System.currentTimeMillis();
        if (if-lez(PreferenceStore.getPrefs(..))) goto L_1f;
      L_1f:
      L_20:
        Boolean.valueOf(0);
      L_25:
        b.a(Boolean.valueOf(..));
      L_2b:
        if (if-eqz(Result.e)) goto L_30;
      L_30:
        if (if-eqz(0)) goto L_38;
        0.booleanValue();
      L_38:
        return Boolean.booleanValue(..);
    }

    public void saveAnonymousMessages(String p0, long p1) {
        p0.getClass();
        PreferenceStore.getPrefs();
        PreferenceStore.getPrefs(..).edit();
        SharedPreferences.edit(..).putString("broadcast_messages", p0);
        SharedPreferences.edit(..).putLong("broadcast_messages_expiry", p1, v4);
        SharedPreferences.edit(..).apply();
        return;
    }

    public void saveInboxMessageOpenedStatus(String p0, boolean p1) {
        p0.getClass();
        PreferenceStore.getPrefs();
        PreferenceStore.getPrefs(..).edit();
        new StringBuilder("inbox_message_opened_");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        SharedPreferences.edit(..).putBoolean(StringBuilder.toString(..), p1);
        SharedPreferences.edit(..).apply();
        return;
    }

    public void saveNetworkResponse(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        PreferenceStore.getPrefs();
        PreferenceStore.getPrefs(..).edit();
        SharedPreferences.edit(..).putString(p0, p1);
        SharedPreferences.edit(..).apply();
        return;
    }

    public void setAnonymousDismissed(String p0, boolean p1) {
        p0.getClass();
        PreferenceStore.getPrefs();
        PreferenceStore.getPrefs(..).edit();
        if (if-eqz(p1)) goto L_20;
        new StringBuilder("broadcast_dismissed_");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        SharedPreferences.edit(..).putBoolean(StringBuilder.toString(..), 1);
      L_20:
        new StringBuilder("broadcast_dismissed_");
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).toString();
        SharedPreferences.edit(..).remove(StringBuilder.toString(..));
      L_2f:
        SharedPreferences.edit(..).apply();
        return;
    }

    public void setAnonymousNextShowTime(String p0, long p1) {
        p0.getClass();
        PreferenceStore.getPrefs();
        PreferenceStore.getPrefs(..).edit();
        new StringBuilder("broadcast_next_show_time_");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        SharedPreferences.edit(..).putLong(StringBuilder.toString(..), p1, v5);
        SharedPreferences.edit(..).apply();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.store.InAppPreferenceStoreImpl$Companion
// ============================================================
package io.customer.messaginginapp.store;

public final class InAppPreferenceStoreImpl$Companion {
    private InAppPreferenceStoreImpl$Companion() {
        new Object();
        return;
    }

    public InAppPreferenceStoreImpl$Companion(DefaultConstructorMarker p0) {
        new InAppPreferenceStoreImpl$Companion();
        return;
    }

}

