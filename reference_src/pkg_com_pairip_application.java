// Package bundle: com.pairip.application (1 classes)

// ============================================================
// CLASS: com.pairip.application.Application
// ============================================================
package com.pairip.application;

public class Application extends MainApplication {
    public Application() {
        new MainApplication();
        return;
    }

    protected void attachBaseContext(Context p0) {
        LicenseClient.checkLicense(p0);
        Application.attachBaseContext(p0);
        return;
    }

}

