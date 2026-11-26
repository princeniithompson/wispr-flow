// Package bundle: com.revenuecat.purchases.backup (3 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.backup.RevenueCatBackupAgent
// ============================================================
package com.revenuecat.purchases.backup;

public final class RevenueCatBackupAgent extends BackupAgentHelper {
    public static final RevenueCatBackupAgent$Companion Companion = null;
    public static final String REVENUECAT_PREFS_FILE_NAME = "com_revenuecat_purchases_preferences";

    static <clinit>() {
        new RevenueCatBackupAgent$Companion(0);
        Companion = new RevenueCatBackupAgent$Companion(..);
        return;
    }

    public RevenueCatBackupAgent() {
        new BackupAgentHelper();
        return;
    }

    public void onBackup(ParcelFileDescriptor p0, BackupDataOutput p1, ParcelFileDescriptor p2) {
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "RevenueCatBackupAgent: Initiating backup");
      L_1e:
        BackupAgentHelper.onBackup(p0, p1, p2);
        return;
    }

    public void onCreate() {
        new SharedPreferencesBackupHelper(this, v1);
        BackupAgentHelper.addHelper("revenuecat_prefs_backup", new SharedPreferencesBackupHelper(..));
        return;
    }

    public void onRestore(BackupDataInput p0, long p1, ParcelFileDescriptor p2) {
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "RevenueCatBackupAgent: Initiating restoration");
      L_1e:
        BackupAgent.onRestore(p0, p1, v7, p2);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.backup.RevenueCatBackupAgentKt
// ============================================================
package com.revenuecat.purchases.backup;

public final class RevenueCatBackupAgentKt {
    private static final String REVENUECAT_PREFS_BACKUP_KEY = "revenuecat_prefs_backup";

}


// ============================================================
// CLASS: com.revenuecat.purchases.backup.RevenueCatBackupAgent$Companion
// ============================================================
package com.revenuecat.purchases.backup;

public final class RevenueCatBackupAgent$Companion {
    private RevenueCatBackupAgent$Companion() {
        new Object();
        return;
    }

    public RevenueCatBackupAgent$Companion(DefaultConstructorMarker p0) {
        new RevenueCatBackupAgent$Companion();
        return;
    }

}

