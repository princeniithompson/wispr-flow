# Wispr Flow — GO BIG A-TO-Z BLUEPRINT

## AI REBUILD & UPLOAD GUIDE
- **App Name**: Wispr Flow
- **Package Name**: `com.wispr.flowapp`
- **Version**: 2.8.7 (code 186)
- **SDK**: minSdk=33, targetSdk=37
- **APK Size**: 48.8 MB
- **App Classes Exported**: 6911 / 6911 (100% — ZERO CAPS)
- **Decoded XML Files**: 183
- **Text Assets**: 129
- **Binary Media / Fonts / Raw**: 59
- **Native Libraries (.so)**: 0
- **Export Truncated**: NO (100% complete A-to-Z)

### How to Rebuild This App in AI Studio, Gemini, or ChatGPT
1. **Best for AI Studio**: Unzip this Go Big bundle and push the `app/` + `gradle/` structure to GitHub, then import into AI Studio (or upload files from `decompiled/java/`, `app/src/main/res/`, and `AndroidManifest.xml`).
2. **Best for Chat without Token Crashes**: Use the files in `ai_parts/` (0 Java part(s), 0 Smali part(s)). Each part stays under ~1.5 MB (~375K tokens) so Gemini and ChatGPT will never fail with `exceeded the maximum number of tokens allowed`.
3. **Exact Logic & UI**: `decompiled/java/` has full constant-propagated pseudo-Java (no line caps), `decompiled/smali/` has exact Dalvik bytecode, and `app/src/main/res/` has decoded layouts, vector icons, strings, colors, and raw images/fonts.

## 1. RECONSTRUCTED GRADLE SETUP
### `settings.gradle.kts`
```kotlin
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}
rootProject.name = "Wispr Flow"
include(":app")
```

### `app/build.gradle.kts`
```kotlin
// Reconstructed from APK metadata, AndroidManifest.xml, and DEX library signatures.
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.kotlin.plugin.serialization")
}

android {
    namespace = "com.wispr.flowapp"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.wispr.flowapp"
        minSdk = 33
        targetSdk = 37
        versionCode = 186
        versionName = "2.8.7"
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
    implementation(platform("androidx.compose:compose-bom:2025.05.00"))
    implementation("androidx.activity:activity-compose:1.10.1")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("io.coil-kt.coil3:coil-compose:3.1.0")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.8.0")
}
```

## 2. ANDROID MANIFEST (DECODED)
```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:versionCode="186"
  android:versionName="2.8.7"
  android:compileSdkVersion="37"
  android:compileSdkVersionCodename="17"
  android:requiredSplitTypes="base__abi,base__density"
  android:splitTypes=""
  package="com.wispr.flowapp"
  platformBuildVersionCode="37"
  platformBuildVersionName="17">
  <uses-sdk
    android:minSdkVersion="33"
    android:targetSdkVersion="37">
  </uses-sdk>
  <uses-permission android:name="android.permission.SYSTEM_ALERT_WINDOW">
  </uses-permission>
  <uses-permission android:name="android.permission.POST_NOTIFICATIONS">
  </uses-permission>
  <uses-permission android:name="android.permission.RECORD_AUDIO">
  </uses-permission>
  <uses-permission android:name="android.permission.INTERNET">
  </uses-permission>
  <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE">
  </uses-permission>
  <uses-permission android:name="android.permission.VIBRATE">
  </uses-permission>
  <uses-permission android:name="android.permission.RECEIVE_BOOT_COMPLETED">
  </uses-permission>
  <uses-permission android:name="android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS">
  </uses-permission>
  <uses-permission android:name="android.permission.FOREGROUND_SERVICE">
  </uses-permission>
  <uses-permission android:name="android.permission.FOREGROUND_SERVICE_MICROPHONE">
  </uses-permission>
  <uses-permission android:name="android.permission.FOREGROUND_SERVICE_SPECIAL_USE">
  </uses-permission>
  <uses-feature
    android:name="android.hardware.sensor.accelerometer"
    android:required="true">
  </uses-feature>
  <queries>
    <package android:name="com.oneplus.security">
    </package>
    <package android:name="com.coloros.safecenter">
    </package>
    <package android:name="com.coloros.oppoguardelf">
    </package>
    <package android:name="com.oplus.battery">
    </package>
    <package android:name="com.oppo.safe">
    </package>
    <package android:name="com.miui.securitycenter">
    </package>
    <package android:name="com.miui.powerkeeper">
    </package>
    <package android:name="com.huawei.systemmanager">
    </package>
    <package android:name="com.iqoo.secure">
    </package>
    <package android:name="com.vivo.permissionmanager">
    </package>
    <package android:name="com.samsung.android.lool">
    </package>
    <package android:name="com.transsion.phonemanager">
    </package>
    <package android:name="com.itel.phonemaster">
    </package>
    <package android:name="com.transsion.security">
    </package>
    <intent>
      <action android:name="android.support.customtabs.action.CustomTabsService">
      </action>
    </intent>
    <intent>
      <action android:name="android.intent.action.VIEW">
      </action>
      <data android:scheme="http">
      </data>
    </intent>
    <intent>
      <action android:name="android.intent.action.VIEW">
      </action>
      <data android:scheme="https">
      </data>
    </intent>
    <intent>
      <action android:name="android.intent.action.VIEW">
      </action>
      <category android:name="android.intent.category.BROWSABLE">
      </category>
      <data android:scheme="https">
      </data>
    </intent>
    <intent>
      <action android:name="android.intent.action.VIEW">
      </action>
      <category android:name="android.intent.category.BROWSABLE">
      </category>
      <data android:scheme="http">
      </data>
    </intent>
    <intent>
      <action android:name="com.android.vending.billing.InAppBillingService.BIND">
      </action>
    </intent>
    <intent>
      <action android:name="com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND">
      </action>
    </intent>
    <intent>
      <action android:name="com.appsflyer.referrer.INSTALL_PROVIDER">
      </action>
    </intent>
    <package android:name="com.facebook.katana">
    </package>
    <package android:name="com.instagram.android">
    </package>
    <package android:name="com.facebook.lite">
    </package>
    <package android:name="com.samsung.android.mapsagent">
    </package>
  </queries>
  <uses-permission android:name="android.permission.WAKE_LOCK">
  </uses-permission>
  <uses-permission android:name="com.android.vending.BILLING">
  </uses-permission>
  <uses-permission android:name="com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE">
  </uses-permission>
  <uses-permission android:name="com.google.android.gms.permission.AD_ID">
  </uses-permission>
  <uses-permission android:name="com.google.android.c2dm.permission.RECEIVE">
  </uses-permission>
  <uses-permission android:name="android.permission.ACCESS_ADSERVICES_ATTRIBUTION">
  </uses-permission>
  <uses-permission android:name="android.permission.ACCESS_ADSERVICES_AD_ID">
  </uses-permission>
  <uses-permission android:name="com.samsung.android.mapsagent.permission.READ_APP_INFO">
  </uses-permission>
  <uses-permission android:name="com.huawei.appmarket.service.commondata.permission.GET_COMMON_DATA">
  </uses-permission>
  <permission
    android:name="com.wispr.flowapp.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION"
    android:protectionLevel="0x2">
  </permission>
  <uses-permission android:name="com.wispr.flowapp.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION">
  </uses-permission>
  <application
    android:theme="@style/Theme.FlowApp"
    android:label="@string/app_name"
    android:icon="@mipmap/ic_launcher"
    android:name="com.pairip.application.Application"
    android:allowBackup="true"
    android:supportsRtl="true"
    android:extractNativeLibs="false"
    android:fullBackupContent="@xml/backup_rules"
    android:networkSecurityConfig="@xml/network_security_config"
    android:roundIcon="@mipmap/ic_launcher_round"
    android:appComponentFactory="androidx.core.app.CoreComponentFactory"
    android:dataExtractionRules="@xml/data_extraction_rules"
    android:enableOnBackInvokedCallback="true">
    <activity
      android:theme="@style/Theme.FlowApp"
      android:name="com.wispr.flowapp.activity.MainActivity"
      android:exported="true"
      android:launchMode="2">
      <intent-filter>
        <action android:name="android.intent.action.VIEW">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
        <category android:name="android.intent.category.BROWSABLE">
        </category>
        <data
          android:scheme="wispr-flow"
          android:host="auth"
          android:pathPrefix="/google/success">
        </data>
        <data
          android:scheme="wispr-flow"
          android:host="auth"
          android:pathPrefix="/microsoft/success">
        </data>
        <data
          android:scheme="wispr-flow"
          android:host="auth"
          android:pathPrefix="/apple/success">
        </data>
        <data
          android:scheme="wispr-flow"
          android:host="auth"
          android:pathPrefix="/sso/success">
        </data>
        <data
          android:scheme="wispr-flow"
          android:host="auth"
          android:pathPrefix="/email/success">
        </data>
        <data android:path="/google/error">
        </data>
        <data android:path="/microsoft/error">
        </data>
        <data android:path="/apple/error">
        </data>
        <data android:path="/sso/error">
        </data>
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
        <category android:name="android.intent.category.BROWSABLE">
        </category>
        <data
          android:scheme="wispr-flow"
          android:host="open">
        </data>
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
        <category android:name="android.intent.category.BROWSABLE">
        </category>
        <data
          android:scheme="wispr-flow"
          android:host="linkedin"
          android:pathPrefix="/connect">
        </data>
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.MAIN">
        </action>
        <category android:name="android.intent.category.LAUNCHER">
        </category>
      </intent-filter>
    </activity>
    <activity-alias
      android:name="com.wispr.flowapp.activity.PlanPageEntryActivity"
      android:exported="false"
      android:targetActivity="com.wispr.flowapp.activity.MainActivity">
    </activity-alias>
    <activity
      android:theme="@0x01030011"
      android:name="com.wispr.flowapp.activity.SpeechPermissionActivity"
      android:exported="false"
      android:taskAffinity=".micpermissiongateway"
      android:excludeFromRecents="true">
    </activity>
    <activity
      android:theme="@style/Theme.FlowApp"
      android:name="com.wispr.flowapp.activity.AccessibilitySettingsPipActivity"
      android:exported="false"
      android:taskAffinity=".pip"
      android:excludeFromRecents="true"
      android:launchMode="1"
      android:configChanges="0xd80"
      android:resizeableActivity="true"
      android:supportsPictureInPicture="true">
    </activity>
    <activity
      android:theme="@style/Theme.FlowApp"
      android:name="com.wispr.flowapp.activity.AccessibilityShortcutInfoActivity"
      android:exported="false"
      android:launchMode="2">
    </activity>
    <activity
      android:theme="@0x01030010"
      android:name="com.wispr.flowapp.activity.PromptActivity"
      android:exported="false"
      android:taskAffinity=".micpermissionsheet"
      android:excludeFromRecents="true"
      android:launchMode="2"
      android:noHistory="true">
    </activity>
    <activity
      android:theme="@0x01030010"
      android:name="com.wispr.flowapp.activity.WordLimitSheetActivity"
      android:exported="false"
      android:taskAffinity=".wordlimitsheet"
      android:excludeFromRecents="true"
      android:launchMode="2"
      android:noHistory="true">
    </activity>
    <service
      android:name="com.wispr.flowapp.service.FlowService"
      android:enabled="true"
      android:exported="false"
      android:foregroundServiceType="0x40000080">
      <property
        android:name="android.app.PROPERTY_SPECIAL_USE_FGS_SUBTYPE"
        android:value="overlay-ui-host: keeps the Wispr Flow bubble visible while RECORD_AUDIO is revoked to allow re-grant">
      </property>
    </service>
    <service
      android:name="com.wispr.flowapp.service.FlowAccessibilityService"
      android:permission="android.permission.BIND_ACCESSIBILITY_SERVICE"
      android:enabled="true"
      android:exported="false"
      android:process=":accessibility"
      android:isAccessibilityTool="true">
      <intent-filter>
        <action android:name="android.accessibilityservice.AccessibilityService">
        </action>
      </intent-filter>
      <meta-data
        android:name="android.accessibilityservice"
        android:resource="@xml/accessibility_service_config">
      </meta-data>
    </service>
    <service
      android:name="com.wispr.flowapp.service.AccessibilityBridgeService"
      android:enabled="true"
      android:exported="false"
      android:process=":accessibility">
    </service>
    <service
      android:name="com.wispr.flowapp.service.FlowRecoveryJobService"
      android:permission="android.permission.BIND_JOB_SERVICE"
      android:exported="false">
    </service>
    <service
      android:name="com.wispr.flowapp.service.OnboardingService"
      android:enabled="true"
      android:exported="false">
      <intent-filter>
        <action android:name="com.wispr.flowapp.onboarding.ACTION_PERMISSION_GRANTED">
        </action>
        <data
          android:scheme="flow-app"
          android:host="onboard"
          android:pathPrefix="/permission">
        </data>
      </intent-filter>
    </service>
    <service
      android:name="com.wispr.flowapp.service.BatteryOptimizationMonitorService"
      android:enabled="true"
      android:exported="false">
    </service>
    <service
      android:name="com.wispr.flowapp.service.MainServiceWatchdog"
      android:enabled="true"
      android:exported="false">
    </service>
    <receiver
      android:name="com.wispr.flowapp.receiver.BootCompletedReceiver"
      android:enabled="true"
      android:exported="true">
      <intent-filter>
        <action android:name="android.intent.action.BOOT_COMPLETED">
        </action>
        <action android:name="android.intent.action.MY_PACKAGE_REPLACED">
        </action>
      </intent-filter>
    </receiver>
    <receiver
      android:name="com.wispr.flowapp.receiver.ScreenUnlockReceiver"
      android:enabled="false"
      android:exported="true">
      <intent-filter>
        <action android:name="android.intent.action.USER_PRESENT">
        </action>
      </intent-filter>
    </receiver>
    <meta-data
      android:name="io.sentry.dsn"
      android:value="">
    </meta-data>
    <service
      android:name="androidx.room.MultiInstanceInvalidationService"
      android:exported="false"
      android:directBootAware="true">
    </service>
    <activity
      android:theme="@0x01030010"
      android:name="io.customer.messagingpush.activity.NotificationClickReceiverActivity"
      android:exported="true"
      android:taskAffinity=""
      android:excludeFromRecents="true"
      android:launchMode="2"
      android:noHistory="true">
    </activity>
    <service
      android:name="io.customer.messagingpush.CustomerIOFirebaseMessagingService"
      android:exported="false">
      <intent-filter android:priority="-1">
        <action android:name="com.google.firebase.MESSAGING_EVENT">
        </action>
      </intent-filter>
    </service>
    <receiver
      android:name="io.customer.messagingpush.CustomerIOCloudMessagingReceiver"
      android:permission="com.google.android.c2dm.permission.SEND"
      android:exported="true">
      <intent-filter>
        <action android:name="com.google.android.c2dm.intent.RECEIVE">
        </action>
      </intent-filter>
    </receiver>
    <activity
      android:theme="@style/GistActivityTheme"
      android:name="io.customer.messaginginapp.gist.presentation.GistModalActivity"
      android:exported="false">
    </activity>
    <provider
      android:name="androidx.startup.InitializationProvider"
      android:exported="false"
      android:authorities="com.wispr.flowapp.androidx-startup">
      <meta-data
        android:name="androidx.work.WorkManagerInitializer"
        android:value="androidx.startup">
      </meta-data>
      <meta-data
        android:name="io.github.jan.supabase.auth.SupabaseInitializer"
        android:value="androidx.startup">
      </meta-data>
      <meta-data
        android:name="androidx.emoji2.text.EmojiCompatInitializer"
        android:value="androidx.startup">
      </meta-data>
      <meta-data
        android:name="androidx.lifecycle.ProcessLifecycleInitializer"
        android:value="androidx.startup">
      </meta-data>
      <meta-data
        android:name="okhttp3.internal.platform.PlatformInitializer"
        android:value="androidx.startup">
      </meta-data>
      <meta-data
        android:name="androidx.profileinstaller.ProfileInstallerInitializer"
        android:value="androidx.startup">
      </meta-data>
      <meta-data
        android:name="com.russhwolf.settings.SettingsInitializer"
        android:value="androidx.startup">
      </meta-data>
    </provider>
    <service
      android:name="androidx.work.impl.background.systemalarm.SystemAlarmService"
      android:enabled="@bool/enable_system_alarm_service_default"
      android:exported="false"
      android:directBootAware="false">
    </service>
    <service
      android:name="androidx.work.impl.background.systemjob.SystemJobService"
      android:permission="android.permission.BIND_JOB_SERVICE"
      android:enabled="@bool/enable_system_job_service_default"
      android:exported="true"
      android:directBootAware="false">
    </service>
    <service
      android:name="androidx.work.impl.foreground.SystemForegroundService"
      android:enabled="@bool/enable_system_foreground_service_default"
      android:exported="false"
      android:directBootAware="false">
    </service>
    <receiver
      android:name="androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver"
      android:enabled="true"
      android:exported="false"
      android:directBootAware="false">
    </receiver>
    <receiver
      android:name="androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy"
      android:enabled="false"
      android:exported="false"
      android:directBootAware="false">
      <intent-filter>
        <action android:name="android.intent.action.ACTION_POWER_CONNECTED">
        </action>
        <action android:name="android.intent.action.ACTION_POWER_DISCONNECTED">
        </action>
      </intent-filter>
    </receiver>
    <receiver
      android:name="androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy"
      android:enabled="false"
      android:exported="false"
      android:directBootAware="false">
      <intent-filter>
        <action android:name="android.intent.action.BATTERY_OKAY">
        </action>
        <action android:name="android.intent.action.BATTERY_LOW">
        </action>
      </intent-filter>
    </receiver>
    <receiver
      android:name="androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy"
      android:enabled="false"
      android:exported="false"
      android:directBootAware="false">
      <intent-filter>
        <action android:name="android.intent.action.DEVICE_STORAGE_LOW">
        </action>
        <action android:name="android.intent.action.DEVICE_STORAGE_OK">
        </action>
      </intent-filter>
    </receiver>
    <receiver
      android:name="androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy"
      android:enabled="false"
      android:exported="false"
      android:directBootAware="false">
      <intent-filter>
        <action android:name="android.net.conn.CONNECTIVITY_CHANGE">
        </action>
      </intent-filter>
    </receiver>
    <receiver
      android:name="androidx.work.impl.background.systemalarm.RescheduleReceiver"
      android:enabled="false"
      android:exported="false"
      android:directBootAware="false">
      <intent-filter>
        <action android:name="android.intent.action.BOOT_COMPLETED">
        </action>
        <action android:name="android.intent.action.TIME_SET">
        </action>
        <action android:name="android.intent.action.TIMEZONE_CHANGED">
        </action>
      </intent-filter>
    </receiver>
    <receiver
      android:name="androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver"
      android:enabled="@bool/enable_system_alarm_service_default"
      android:exported="false"
      android:directBootAware="false">
      <intent-filter>
        <action android:name="androidx.work.impl.background.systemalarm.UpdateProxies">
        </action>
      </intent-filter>
    </receiver>
    <receiver
      android:name="androidx.work.impl.diagnostics.DiagnosticsReceiver"
      android:permission="android.permission.DUMP"
      android:enabled="true"
      android:exported="true"
      android:directBootAware="false">
      <intent-filter>
        <action android:name="androidx.work.diagnostics.REQUEST_DIAGNOSTICS">
        </action>
      </intent-filter>
    </receiver>
    <activity
      android:name="com.revenuecat.purchases.ui.revenuecatui.activity.PaywallActivity"
      android:exported="false">
    </activity>
    <activity
      android:theme="@0x01030006"
      android:name="com.revenuecat.purchases.ui.revenuecatui.customercenter.CustomerCenterActivity"
      android:exported="false">
    </activity>
    <activity
      android:name="com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointWorkflowActivity"
      android:exported="false">
    </activity>
    <activity
      android:theme="@0x01030010"
      android:name="com.revenuecat.purchases.amazon.purchasing.ProxyAmazonBillingActivity"
      android:configChanges="0x5b0">
    </activity>
    <activity
      android:theme="@0x01030226"
      android:name="com.revenuecat.purchases.SimulatedStoreErrorDialogActivity"
      android:excludeFromRecents="true"
      android:configChanges="0x480">
    </activity>
    <provider
      android:name="io.sentry.android.core.SentryInitProvider"
      android:exported="false"
      android:authorities="com.wispr.flowapp.SentryInitProvider">
    </provider>
    <provider
      android:name="io.sentry.android.core.SentryPerformanceProvider"
      android:exported="false"
      android:authorities="com.wispr.flowapp.SentryPerformanceProvider"
      android:initOrder="200">
    </provider>
    <meta-data
      android:name="com.google.android.play.billingclient.version"
      android:value="8.3.0">
    </meta-data>
    <activity
      android:theme="@0x01030010"
      android:name="com.android.billingclient.api.ProxyBillingActivity"
      android:exported="false"
      android:configChanges="0x5b0">
    </activity>
    <activity
      android:theme="@0x01030010"
      android:name="com.android.billingclient.api.ProxyBillingActivityV2"
      android:exported="false"
      android:configChanges="0x5b0">
    </activity>
    <receiver
      android:name="com.google.android.gms.measurement.AppMeasurementReceiver"
      android:enabled="true"
      android:exported="false">
    </receiver>
    <service
      android:name="com.google.android.gms.measurement.AppMeasurementService"
      android:enabled="true"
      android:exported="false">
    </service>
    <service
      android:name="com.google.android.gms.measurement.AppMeasurementJobService"
      android:permission="android.permission.BIND_JOB_SERVICE"
      android:enabled="true"
      android:exported="false">
    </service>
    <receiver
      android:name="com.google.firebase.iid.FirebaseInstanceIdReceiver"
      android:permission="com.google.android.c2dm.permission.SEND"
      android:exported="true">
      <intent-filter>
        <action android:name="com.google.android.c2dm.intent.RECEIVE">
        </action>
      </intent-filter>
      <meta-data
        android:name="com.google.android.gms.cloudmessaging.FINISHED_AFTER_HANDLED"
        android:value="true">
      </meta-data>
    </receiver>
    <service
      android:name="com.google.firebase.messaging.FirebaseMessagingService"
      android:exported="false"
      android:directBootAware="true">
      <intent-filter android:priority="-500">
        <action android:name="com.google.firebase.MESSAGING_EVENT">
        </action>
      </intent-filter>
    </service>
    <service
      android:name="com.google.firebase.components.ComponentDiscoveryService"
      android:exported="false"
      android:directBootAware="true">
      <meta-data
        android:name="com.google.firebase.components:com.google.firebase.messaging.FirebaseMessagingKtxRegistrar"
        android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
      <meta-data
        android:name="com.google.firebase.components:com.google.firebase.messaging.FirebaseMessagingRegistrar"
        android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
      <meta-data
        android:name="com.google.firebase.components:com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar"
        android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
      <meta-data
        android:name="com.google.firebase.components:com.google.firebase.installations.FirebaseInstallationsKtxRegistrar"
        android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
      <meta-data
        android:name="com.google.firebase.components:com.google.firebase.installations.FirebaseInstallationsRegistrar"
        android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
      <meta-data
        android:name="com.google.firebase.components:com.google.firebase.ktx.FirebaseCommonLegacyRegistrar"
        android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
      <meta-data
        android:name="com.google.firebase.components:com.google.firebase.FirebaseCommonKtxRegistrar"
        android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
      <meta-data
        android:name="com.google.firebase.components:com.google.firebase.datatransport.TransportRegistrar"
        android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
    </service>
    <activity
      android:theme="@0x01030010"
      android:name="com.google.android.gms.common.api.GoogleApiActivity"
      android:exported="false">
    </activity>
    <provider
      android:name="com.google.firebase.provider.FirebaseInitProvider"
      android:exported="false"
      android:authorities="com.wispr.flowapp.firebaseinitprovider"
      android:initOrder="100"
      android:directBootAware="true">
    </provider>
    <uses-library
      android:name="android.ext.adservices"
      android:required="false">
    </uses-library>
    <uses-library
      android:name="androidx.window.extensions"
      android:required="false">
    </uses-library>
    <uses-library
      android:name="androidx.window.sidecar"
      android:required="false">
    </uses-library>
    <meta-data
      android:name="com.google.android.gms.version"
      android:value="@integer/google_play_services_version">
    </meta-data>
    <receiver
      android:name="androidx.profileinstaller.ProfileInstallReceiver"
      android:permission="android.permission.DUMP"
      android:enabled="true"
      android:exported="true"
      android:directBootAware="false">
      <intent-filter>
        <action android:name="androidx.profileinstaller.action.INSTALL_PROFILE">
        </action>
      </intent-filter>
      <intent-filter>
        <action android:name="androidx.profileinstaller.action.SKIP_FILE">
        </action>
      </intent-filter>
      <intent-filter>
        <action android:name="androidx.profileinstaller.action.SAVE_PROFILE">
        </action>
      </intent-filter>
      <intent-filter>
        <action android:name="androidx.profileinstaller.action.BENCHMARK_OPERATION">
        </action>
      </intent-filter>
    </receiver>
    <service
      android:name="com.google.android.datatransport.runtime.backends.TransportBackendDiscovery"
      android:exported="false">
      <meta-data
        android:name="backend:com.google.android.datatransport.cct.CctBackendFactory"
        android:value="cct">
      </meta-data>
    </service>
    <service
      android:name="com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService"
      android:permission="android.permission.BIND_JOB_SERVICE"
      android:exported="false">
    </service>
    <receiver
      android:name="com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver"
      android:exported="false">
    </receiver>
    <activity
      android:theme="@style/Theme.PlayCore.Transparent"
      android:name="com.google.android.play.core.common.PlayCoreDialogWrapperActivity"
      android:exported="false"
      android:stateNotNeeded="true">
    </activity>
    <meta-data
      android:name="io.sentry.gradle-plugin-integrations"
      android:value="AppStartInstrumentation,ComposeInstrumentation,DatabaseInstrumentation,FileIOInstrumentation,LogcatInstrumentation,OkHttpInstrumentation">
    </meta-data>
    <activity
      android:name="com.pairip.licensecheck.LicenseActivity"
      android:exported="false">
    </activity>
    <meta-data
      android:name="com.android.vending.splits.required"
      android:value="true">
    </meta-data>
    <meta-data
      android:name="com.android.stamp.source"
      android:value="https://play.google.com/store">
    </meta-data>
    <meta-data
      android:name="com.android.stamp.type"
      android:value="STAMP_TYPE_DISTRIBUTION_APK">
    </meta-data>
    <meta-data
      android:name="com.android.vending.splits"
      android:resource="@xml/splits0">
    </meta-data>
    <meta-data
      android:name="com.android.vending.derived.apk.id"
      android:value="2">
    </meta-data>
  </application>
  <uses-permission android:name="com.android.vending.CHECK_LICENSE">
  </uses-permission>
</manifest>

```

## 3. ALL APP RESOURCES (resources.arsc — ZERO CAPS)
### Strings (432)
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <string name="ok">OK</string>
    <string name="accessibility_ghost_card_action_autostart">Open autostart settings</string>
    <string name="accessibility_ghost_card_action_fix">Fix in Settings</string>
    <string name="accessibility_ghost_card_action_update">Update app</string>
    <string name="accessibility_ghost_card_body">Turn Wispr Flow off and on again in Accessibility settings to keep dictating.</string>
    <string name="accessibility_ghost_card_body_autostart">Allow Wispr Flow to autostart, then turn it off and on again in Accessibility settings.</string>
    <string name="accessibility_ghost_card_body_update">An update is ready. Installing it restarts Wispr Flow and fixes this.</string>
    <string name="accessibility_ghost_card_title">Wispr Flow stopped</string>
    <string name="accessibility_ghost_fgs_text">Dictation stopped. Turn Wispr Flow off and on again in Accessibility settings.</string>
    <string name="accessibility_ghost_guide_step_autostart">Allow Wispr Flow to autostart in your device settings</string>
    <string name="accessibility_ghost_guide_step_off">Turn Wispr Flow off in Accessibility settings</string>
    <string name="accessibility_ghost_guide_step_on">Turn Wispr Flow on again</string>
    <string name="accessibility_ghost_guide_title">Restart Wispr Flow</string>
    <string name="accessibility_ghost_notification_action_fix">Fix in Settings</string>
    <string name="accessibility_ghost_notification_action_open">Open app</string>
    <string name="accessibility_ghost_notification_action_update">Update app</string>
    <string name="accessibility_ghost_notification_body">Turn Wispr Flow off and on again in Accessibility settings.</string>
    <string name="accessibility_ghost_notification_title">Wispr Flow stopped</string>
    <string name="accessibility_ghost_toast">Wispr Flow stopped. Turn it off and on again in Accessibility settings.</string>
    <string name="accessibility_recovery_notification_body">Re-enable accessibility for Wispr Flow to keep working.</string>
    <string name="accessibility_recovery_notification_title">Wispr Flow needs attention</string>
    <string name="accessibility_recovery_regrant_toast">Re-enable accessibility for Wispr Flow to keep working.</string>
    <string name="accessibility_recovery_unresponsive_notification_body">Tap to restart Wispr Flow.</string>
    <string name="accessibility_recovery_unresponsive_notification_title">Flow isn\'t responding</string>
    <string name="accessibility_recovery_unresponsive_toast">Wispr Flow isn\'t responding. Open the app to restart it.</string>
    <string name="accessibility_repair_permission_action_label">Repair accessibility</string>
    <string name="accessibility_repair_permission_description">Flow Bubble disconnected. Tap to re-grant accessibility.</string>
    <string name="accessibility_repair_rebinding_description">Flow Bubble is reconnecting. Dictation paused.</string>
    <string name="accessibility_repair_restored_toast">Flow Bubble reconnected.</string>
    <string name="accessibility_repair_unresponsive_action_label">Restart Flow</string>
    <string name="accessibility_repair_unresponsive_description">Flow isn\'t responding. Tap to restart.</string>
    <string name="account_manage_plan">Manage plan</string>
    <string name="account_plan_name" formatted="false">Flow %1$s</string>
    <string name="account_plan_name_enterprise">Enterprise</string>
    <string name="account_plan_name_growth">Growth</string>
    <string name="account_plan_name_pro">Pro</string>
    <string name="account_plan_name_pro_trial">Pro Trial</string>
    <string name="account_plan_name_student">Student</string>
    <string name="account_stat_words" formatted="false">������ %1$s words</string>
    <string name="account_stat_wpm" formatted="false">������ %1$d WPM</string>
    <string name="all_plans">All plans</string>
    <string name="annual">Annual</string>
    <string name="app_name">Wispr Flow</string>
    <string name="auth_action_cancel">Cancel</string>
    <string name="auth_action_try_again">Try again</string>
    <string name="auth_action_use_another_method">Use another sign-in method</string>
    <string name="auth_failed_access_denied">Sign-in was canceled before it finished.</string>
    <string name="auth_failed_email_unverified">This account doesn\'t have a verified email address. Verify it with your account provider, or use another sign-in method.</string>
    <string name="auth_failed_invalid_grant">This sign-in expired or was already used.</string>
    <string name="auth_failed_organization_selection_required">Your account belongs to more than one organization. Use another sign-in method, or contact your administrator.</string>
    <string name="auth_failed_server_error">Something went wrong on our end. Try again in a few minutes.</string>
    <string name="auth_failed_sso_not_configured">SSO isn\'t available for this email. Try another sign-in method, or contact your administrator if your company uses SSO.</string>
    <string name="auth_failed_sso_required">Your organization requires SSO. Sign in with SSO instead.</string>
    <string name="auth_failed_title" formatted="false">Couldn\'t sign in with %1$s</string>
    <string name="auth_failed_unknown">Something went wrong while signing you in.</string>
    <string name="auth_otp_code_field_description">6-digit verification code</string>
    <string name="auth_otp_resend">Resend code</string>
    <string name="auth_otp_resend_failed">Couldn\'t send a new code. Please try again.</string>
    <string name="auth_otp_resend_limit_reached">Still no code? Check your spam folder, or go back and sign in again.</string>
    <string name="auth_otp_resend_rate_limited">Too many requests. Please wait before asking for another code.</string>
    <string name="auth_otp_resend_sending">Sending…</string>
    <string name="auth_otp_resend_sent">We sent you a new code.</string>
    <string name="auth_otp_resend_sign_in_again">This code can\'t be resent. Go back and sign in again.</string>
    <string name="auth_otp_subtitle">We sent a 6-digit code to:</string>
    <string name="auth_otp_title">Enter your code</string>
    <string name="auth_otp_verify">Verify</string>
    <string name="auth_provider_apple">Apple</string>
    <string name="auth_provider_email">email</string>
    <string name="auth_provider_google">Google</string>
    <string name="auth_provider_microsoft">Microsoft</string>
    <string name="auth_provider_sso">SSO</string>
    <string name="auth_resume_message" formatted="false">We lost track of your %1$s sign-in. Pick up where you left off.</string>
    <string name="auth_resume_title">Finish signing in</string>
    <string name="auth_waiting_message">Complete sign-in in your browser, then come back here.</string>
    <string name="auth_waiting_title" formatted="false">Waiting for %1$s</string>
    <string name="bimonthly">2 month</string>
    <string name="cannot_open_link">Link invalid. Could not be opened.</string>
    <string name="common_open_on_phone">Open on phone</string>
    <string name="common_signin_button_text">Sign in</string>
    <string name="common_signin_button_text_long">Sign in with Google</string>
    <string name="compact_count_millions" formatted="false">%1$sM</string>
    <string name="compact_count_thousands" formatted="false">%1$sk</string>
    <string name="continue_cta">Continue</string>
    <string name="default_offer_details_with_intro_offer">Start your {{ sub_offer_duration }} trial, then {{ total_price_and_per_month }}.</string>
    <string name="default_popup_window_title">Pop-Up Window</string>
    <string name="dictation_limit_notification_body">Flow supports up to 5 minutes per session</string>
    <string name="dictation_limit_notification_title">Session ended</string>
    <string name="dictation_limit_toast">Session ended, 5-minute limit reached</string>
    <string name="dictation_warning_toast">1 minute left before you reach the 5-minute limit.</string>
    <string name="dictionary_add">Add</string>
    <string name="dictionary_add_word">Add word</string>
    <string name="dictionary_add_word_failed">Failed to add word. Please try again.</string>
    <string name="dictionary_cancel">Cancel</string>
    <string name="dictionary_delete">Delete</string>
    <string name="dictionary_delete_confirm_action">Delete</string>
    <string name="dictionary_delete_confirm_message" formatted="false">Are you sure you want to delete \"%1$s\"?</string>
    <string name="dictionary_delete_word_failed">Failed to delete word. Please try again.</string>
    <string name="dictionary_edit">Edit</string>
    <string name="dictionary_edit_word">Edit word</string>
    <string name="dictionary_empty_state">Your dictionary words show up here.</string>
    <string name="dictionary_empty_team">Your team\'s shared words will show up here.</string>
    <string name="dictionary_enter_word">Enter a word</string>
    <string name="dictionary_error">Something went wrong. Please try again.</string>
    <string name="dictionary_filter_all">All</string>
    <string name="dictionary_filter_personal">Personal</string>
    <string name="dictionary_filter_shared_with_team">Shared with team</string>
    <string name="dictionary_no_results">No words match your search</string>
    <string name="dictionary_retry">Retry</string>
    <string name="dictionary_save">Save</string>
    <string name="dictionary_search_hint">Search</string>
    <string name="dictionary_update_word_failed">Failed to update word. Please try again.</string>
    <string name="dictionary_validation_empty">Please enter a word</string>
    <string name="dictionary_validation_exists">This word already exists</string>
    <string name="dictionary_validation_exists_as_snippet">This word is already used as a snippet</string>
    <string name="dictionary_validation_too_long">Word is too long (max 60 characters)</string>
    <string name="dismiss_content_description">Dismiss</string>
    <string name="drawer_no_words_remaining">No words remaining.</string>
    <string name="drawer_unlimited_cta">Get unlimited words</string>
    <string name="drawer_upgrade_now">Upgrade now</string>
    <string name="drawer_word_count_unavailable_content_description">Word usage unavailable</string>
    <string name="education_card_subtitle_resize_bubble">Too big? Too small? Settings → Bubble size → choose bigger or smaller</string>
    <string name="education_card_subtitle_snooze_bubble">In the way? Drag the Bubble down in any text field to snooze it</string>
    <string name="education_card_subtitle_start_dictating">Open any app → any text box → tap Flow Bubble → speak</string>
    <string name="education_card_title_resize_bubble">Resize the Bubble</string>
    <string name="education_card_title_snooze_bubble">Snooze the Bubble</string>
    <string name="education_card_title_start_dictating">Start dictating!</string>
    <string name="exo_controls_cc_disabled_description">Enable subtitles</string>
    <string name="exo_controls_cc_enabled_description">Disable subtitles</string>
    <string name="exo_controls_fullscreen_enter_description">Enter fullscreen</string>
    <string name="exo_controls_fullscreen_exit_description">Exit fullscreen</string>
    <string name="exo_controls_hide">Hide player controls</string>
    <string name="exo_controls_next_description">Next</string>
    <string name="exo_controls_overflow_hide_description">Hide additional settings</string>
    <string name="exo_controls_overflow_show_description">Show additional settings</string>
    <string name="exo_controls_pause_description">Pause</string>
    <string name="exo_controls_play_description">Play</string>
    <string name="exo_controls_playback_speed">Speed</string>
    <string name="exo_controls_previous_description">Previous</string>
    <string name="exo_controls_repeat_all_description">Current mode: Repeat all. Toggle repeat mode.</string>
    <string name="exo_controls_repeat_off_description">Current mode: Repeat none. Toggle repeat mode.</string>
    <string name="exo_controls_repeat_one_description">Current mode: Repeat one. Toggle repeat mode.</string>
    <string name="exo_controls_settings_description">Settings</string>
    <string name="exo_controls_show">Show player controls</string>
    <string name="exo_controls_shuffle_off_description">Enable shuffle mode</string>
    <string name="exo_controls_shuffle_on_description">Disable shuffle mode</string>
    <string name="exo_controls_time_placeholder">00:00:00</string>
    <string name="exo_controls_vr_description">VR mode</string>
    <string name="exo_item_list" formatted="false">%1$s, %2$s</string>
    <string name="exo_track_bitrate" formatted="false">%1$.2f Mbps</string>
    <string name="exo_track_mono">Mono</string>
    <string name="exo_track_resolution" formatted="false">%1$d × %2$d</string>
    <string name="exo_track_role_alternate">Alternate</string>
    <string name="exo_track_role_closed_captions">CC</string>
    <string name="exo_track_role_commentary">Commentary</string>
    <string name="exo_track_role_supplementary">Supplementary</string>
    <string name="exo_track_selection_auto">Auto</string>
    <string name="exo_track_selection_none">None</string>
    <string name="exo_track_selection_title_audio">Audio</string>
    <string name="exo_track_stereo">Stereo</string>
    <string name="exo_track_surround">Surround sound</string>
    <string name="exo_track_surround_5_point_1">5.1 surround sound</string>
    <string name="exo_track_surround_7_point_1">7.1 surround sound</string>
    <string name="exo_track_unknown">Unknown</string>
    <string name="exo_track_unknown_name" formatted="false">Unknown (%1$s)</string>
    <string name="fcm_fallback_notification_channel_label">Miscellaneous</string>
    <string name="feedback_attach">Attach</string>
    <string name="feedback_attachment_content_description">Selected image</string>
    <string name="feedback_attachment_preparing">Preparing your image…</string>
    <string name="feedback_attachment_remove">Remove image</string>
    <string name="feedback_attachment_too_large">Image too large. Max size is 10MB.</string>
    <string name="feedback_attachment_unreadable">Could not read image. Please try again.</string>
    <string name="feedback_attachment_unsupported_format">Image format not supported. Please use PNG, JPEG, BMP, or WebP.</string>
    <string name="feedback_previous_sending_feedback">Still sending your last feedback message.</string>
    <string name="feedback_previous_sending_report">Still sending your last issue report.</string>
    <string name="feedback_report_issue_hint">Tell us what went wrong.\nWhat happened, and when?</string>
    <string name="feedback_request_type_account_management">Account management</string>
    <string name="feedback_request_type_billing">Billing</string>
    <string name="feedback_request_type_issue">Issue</string>
    <string name="feedback_request_type_placeholder">Request type</string>
    <string name="feedback_share_feedback_hint">Tell us what\'s on your mind.\nWhat\'s working? What\'s not?</string>
    <string name="feedback_tab_report_issue">Report an issue</string>
    <string name="feedback_tab_share_feedback">Share feedback</string>
    <string name="flow_bubble_nothing_to_copy_toast">Nothing to copy</string>
    <string name="flow_bubble_offline_toast">No internet. Try again later.</string>
    <string name="gcm_defaultsenderid">548289653288</string>
    <string name="google_api_key">AIzaSyAq7pKOVKeVzD_uQrstbLBaHewrqn24H1M</string>
    <string name="google_app_id">1:548289653288:android:7c596cfd67f018c47be31d</string>
    <string name="google_storage_bucket">wispr-flow-54087.firebasestorage.app</string>
    <string name="input_service_description">Accessibility Permission Required\n\nWispr Flow needs access to your device\'s accessibility features to insert your voice dictations directly into other apps. \n\nWe limit what we access \nWispr Flow uses information like the app/website you’re in to format your dictations as emails or messages, and appears if a text field is active. We do not appear in sensitive fields, such as credit card forms or password fields. Wispr Flow may use limited data for crash logging, diagnostics, app performance and use personal or device identifiers for addressing issues. \n\nWe respect your privacy \n\nYou can control whether your data is used to improve models. If opted out, no transcription data will be used to evaluate, train, or improve AI models. \n\nWhy Wispr Flow needs this: \nWispr Flow inserts your voice dictations directly into emails, messages, documents, and other apps. To insert text accurately, we need permission to access your screen. \n\nWhat Wispr Flow accesses: \n• The text visible on your screen and the layout of text fields(to detect where to insert your voice) \n• The name and URL of apps and websites you\'re using (to understand context e.g. if you\'re in Gmail, we format as an email) \n• Information about the input field, to prevent Wispr Flow from appearing in sensitive applications such as banking apps and password fields \n\nHow we protect your data: \n• Wispr Flow does NOT insert text into passwords or credit card fields \n• Wispr Flow does NOT appear in banking apps or password managers \n• You can control whether your data is used to improve models. If opted out, no transcription data will be used to evaluate, train, or improve AI models. \n• You can turn this off anytime in Settings</string>
    <string name="input_service_label">Effortless voice dictation</string>
    <string name="ip_allowlist_blocked_retry">Retry</string>
    <string name="ip_allowlist_blocked_sign_out">Sign Out</string>
    <string name="ip_allowlist_blocked_subtitle_generic">Your admin only allows Wispr on approved networks. Switch networks or contact your admin.</string>
    <string name="ip_allowlist_blocked_title">Your network isn\'t allowed</string>
    <string name="language_selector_add_more">Add more</string>
    <string name="language_selector_done">Done</string>
    <string name="language_selector_edit_title">Select languages</string>
    <string name="language_selector_empty_state">No languages selected.\nTap Add more to get started.</string>
    <string name="language_selector_next">Next</string>
    <string name="language_selector_onboarding_description">Flow works in 100+ languages</string>
    <string name="language_selector_onboarding_description_empty">Tap Add more to select your preferred languages.</string>
    <string name="language_selector_onboarding_title">Select your languages</string>
    <string name="language_selector_save">Save</string>
    <string name="language_selector_search_hint">Search languages</string>
    <string name="language_selector_suggested_header">Suggested for you</string>
    <string name="language_selector_suggestion_add" formatted="false">Add %1$s</string>
    <string name="language_selector_title">Languages</string>
    <string name="lifetime">Lifetime</string>
    <string name="linkedin_close_content_description">Close</string>
    <string name="linkedin_connect_cta">Connect LinkedIn</string>
    <string name="linkedin_connect_footnote">Wispr Flow appears under Connected apps on LinkedIn. You can remove it anytime.</string>
    <string name="linkedin_connect_subtitle">Let your network see the tools you use — takes less than a minute.</string>
    <string name="linkedin_connect_title">Add Wispr Flow to your LinkedIn profile</string>
    <string name="linkedin_connecting_cta">Connecting…</string>
    <string name="linkedin_connecting_subtitle">Opening LinkedIn so you can authorize Wispr Flow</string>
    <string name="linkedin_connecting_title">Connecting to LinkedIn…</string>
    <string name="linkedin_settings_description_connected">Connected — tap to disconnect</string>
    <string name="linkedin_settings_description_failed">Couldn\'t connect — tap to retry</string>
    <string name="linkedin_settings_description_not_connected">Showcase Wispr Flow under Connected apps on your LinkedIn profile</string>
    <string name="linkedin_settings_title">Add Wispr Flow to LinkedIn</string>
    <string name="linkedin_success_cta">View on LinkedIn</string>
    <string name="linkedin_success_done">Done</string>
    <string name="linkedin_success_subtitle">Wispr Flow is on your LinkedIn profile under Connected apps.</string>
    <string name="linkedin_success_title">You\'re connected to LinkedIn!</string>
    <string name="linkedin_toast_connect_cancelled">LinkedIn connection cancelled</string>
    <string name="linkedin_toast_connect_failed">Couldn\'t connect to LinkedIn. Please try again.</string>
    <string name="linkedin_toast_disconnect_failed">Couldn\'t disconnect LinkedIn. Please try again.</string>
    <string name="linkedin_toast_disconnected">Removed from your LinkedIn profile</string>
    <string name="m3c_bottom_sheet_collapse_description">Collapse bottom sheet</string>
    <string name="m3c_bottom_sheet_dismiss_description">Dismiss bottom sheet</string>
    <string name="m3c_bottom_sheet_drag_handle_description">Drag handle</string>
    <string name="m3c_bottom_sheet_expand_description">Expand bottom sheet</string>
    <string name="m3c_bottom_sheet_pane_title">Bottom Sheet</string>
    <string name="m3c_dialog">Dialog</string>
    <string name="m3c_snackbar_pane_title">Alert</string>
    <string name="make_flow_sound_like_you_button">Start now</string>
    <string name="make_flow_sound_like_you_description">Flow adapts to how you write in different apps</string>
    <string name="make_flow_sound_like_you_title">Make Flow sound like you</string>
    <string name="mic_prompt_card_description">To use Flow, allow the app to use Microphone via Settings</string>
    <string name="mic_prompt_card_title">We can\'t hear you</string>
    <string name="mic_prompt_go_to_settings">Go to Settings</string>
    <string name="mic_prompt_sheet_title">Oops, something isn\'t right</string>
    <string name="monthly">Monthly</string>
    <string name="no_browser_cannot_open_link">No browser installed. Link could not be opened.</string>
    <string name="notetaker_banner_info_body">Transcribe and summarize meetings with Wispr Notetaker. Coming soon to Android.</string>
    <string name="notetaker_banner_info_title">Notetaker is ready</string>
    <string name="notetaker_banner_try_desktop_body">Wispr Notetaker can transcribe and summarize your meetings. Coming soon to Android.</string>
    <string name="notetaker_banner_try_desktop_title">Notetaker is available</string>
    <string name="obscured_touch_blocked_toast">Another app is showing over Wispr Flow, so taps here are blocked. Pause screen dimmers or other overlays and try again.</string>
    <string name="onboarding_about_yourself_title">What do you do\nfor work?</string>
    <string name="onboarding_other_role_label">Your role</string>
    <string name="onboarding_other_role_placeholder">Enter your role</string>
    <string name="onboarding_role_change">Change</string>
    <string name="onboarding_role_consultant">Consultant</string>
    <string name="onboarding_role_creator">Creator</string>
    <string name="onboarding_role_customer_support">Customer Support</string>
    <string name="onboarding_role_data_analyst">Data Analysis</string>
    <string name="onboarding_role_developer">Developer</string>
    <string name="onboarding_role_educator">Educator</string>
    <string name="onboarding_role_founder">Founder/CEO</string>
    <string name="onboarding_role_healthcare">Healthcare</string>
    <string name="onboarding_role_label">Role</string>
    <string name="onboarding_role_legal">Legal</string>
    <string name="onboarding_role_marketing">Marketing</string>
    <string name="onboarding_role_operations">Operations</string>
    <string name="onboarding_role_other">Other</string>
    <string name="onboarding_role_picker_title">Choose your role</string>
    <string name="onboarding_role_placeholder">Choose your role</string>
    <string name="onboarding_role_product">Product</string>
    <string name="onboarding_role_real_estate">Real Estate</string>
    <string name="onboarding_role_recruiting">Recruiting</string>
    <string name="onboarding_role_sales">Sales</string>
    <string name="onboarding_role_search_hint">Search roles</string>
    <string name="onboarding_role_student">Student</string>
    <string name="onboarding_role_type_director">Director</string>
    <string name="onboarding_role_type_executive">Executive</string>
    <string name="onboarding_role_type_freelancer">Freelancer</string>
    <string name="onboarding_role_type_individual_contributor">Individual contributor</string>
    <string name="onboarding_role_type_label">Tell us more</string>
    <string name="onboarding_role_type_manager">Manager</string>
    <string name="onboarding_role_type_other">Other</string>
    <string name="onboarding_role_type_placeholder">Choose your role type</string>
    <string name="onboarding_role_type_sheet_title">Tell us more</string>
    <string name="onboarding_role_writer">Writer</string>
    <string name="onboarding_selected_content_description">Selected</string>
    <string name="onboarding_work_answers_back">Back</string>
    <string name="onboarding_work_answers_next">Next</string>
    <string name="onboarding_work_answers_retry">Try again</string>
    <string name="onboarding_work_answers_save_failed">We couldn\'t save your answer. Check your connection and try again.</string>
    <string name="onboarding_work_environment_no">No</string>
    <string name="onboarding_work_environment_no_description">Mostly private, quiet spaces</string>
    <string name="onboarding_work_environment_sometimes">Sometimes</string>
    <string name="onboarding_work_environment_sometimes_description">Mix of private and public spaces</string>
    <string name="onboarding_work_environment_subtitle">We\'ll give you tips based on\nyour environment.</string>
    <string name="onboarding_work_environment_title">Do you work next\nto other people?</string>
    <string name="onboarding_work_environment_yes">Yes</string>
    <string name="onboarding_work_environment_yes_description">Mostly working around others</string>
    <string name="package_discount" formatted="false">%1$d%% off</string>
    <string name="paywall_suppressed_toast">Your plan is up to date.</string>
    <string name="paywall_unavailable_toast">Couldn\'t load plans. Please try again.</string>
    <string name="pip_accessibility_guide_description">Guide showing how to enable Wispr Flow in Android accessibility settings</string>
    <string name="placeholder_coming_soon">Coming\nsoon</string>
    <string name="placeholder_working_on_this">We\'re working\non this</string>
    <string name="plan_action_cancel">Cancel plan</string>
    <string name="plan_action_contact_sales">Contact sales</string>
    <string name="plan_action_explore">Explore plan</string>
    <string name="plan_action_manage_app_store">Manage your plan in the App Store on your iPhone or iPad</string>
    <string name="plan_action_manage_desktop">Go to the desktop app to manage plan</string>
    <string name="plan_action_manage_elsewhere">Manage your plan on the device you purchased it on</string>
    <string name="plan_action_manage_play_link">Manage your Google Play subscription</string>
    <string name="plan_action_resubscribe">Resubscribe on Google Play</string>
    <string name="plan_detail_billed_annually" formatted="false">Billed annually on %1$s</string>
    <string name="plan_detail_billed_monthly" formatted="false">Billed monthly on %1$s</string>
    <string name="plan_detail_ends" formatted="false">Ends on %1$s</string>
    <string name="plan_detail_expires" formatted="false">Expires on %1$s</string>
    <string name="plan_detail_renews" formatted="false">Renews on %1$s</string>
    <string name="plan_detail_trial_ends" formatted="false">Trial ends on %1$s</string>
    <string name="plan_footer_support_link">Contact us</string>
    <string name="plan_footer_support_prefix">Need support?</string>
    <string name="plan_footer_website_link">website</string>
    <string name="plan_footer_website_prefix">Looking for a growth or enterprise plan?\nGo to our</string>
    <string name="plan_heading_enterprise">Enterprise</string>
    <string name="plan_heading_free">Free</string>
    <string name="plan_heading_growth">Growth</string>
    <string name="plan_heading_pro">Pro</string>
    <string name="plan_heading_student">Student</string>
    <string name="plan_heading_unknown">Your plan</string>
    <string name="plan_label_current">Current plan</string>
    <string name="plan_label_error_compact">Error</string>
    <string name="plan_label_upgrade">Upgrade</string>
    <string name="plan_play_open_failed_toast">Couldn\'t open Google Play. Try again.</string>
    <string name="plan_price_free">Free</string>
    <string name="plan_price_per_month" formatted="false">%1$s/month</string>
    <string name="plan_price_per_year" formatted="false">%1$s/year</string>
    <string name="plan_price_starts_at_monthly" formatted="false">Starts at %1$s/month</string>
    <string name="plan_pricing_retry">Try again</string>
    <string name="plan_pricing_unavailable">Pricing unavailable</string>
    <string name="plan_screen_title">Plans</string>
    <string name="plan_verify_failed_toast">Couldn\'t verify your plan. Try again.</string>
    <string name="privacy">Privacy</string>
    <string name="privacy_policy">Privacy policy</string>
    <string name="project_id">wispr-flow-54087</string>
    <string name="quarter">3 month</string>
    <string name="report_transcription_hint">Describe what you expected instead.</string>
    <string name="report_transcription_previous_sending">Still sending your last report for this transcription.</string>
    <string name="report_transcription_title">Report transcription</string>
    <string name="restore">Restore</string>
    <string name="restore_purchases">Restore purchases</string>
    <string name="retry_in_flight_toast">Still retrying your last dictation. Try again in a moment.</string>
    <string name="revenuecatui_purchase">Purchase</string>
    <string name="review_notification_text">We’d love your help with one thing</string>
    <string name="review_notification_title">Enjoying Flow?</string>
    <string name="search_menu_title">Search</string>
    <string name="semester">6 month</string>
    <string name="settings_upgrade_description">Get unlimited words, new features, and more</string>
    <string name="settings_upgrade_title">Upgrade to Pro</string>
    <string name="snippet_add">Add snippet</string>
    <string name="snippet_add_button">Add</string>
    <string name="snippet_add_failed">Failed to add snippet. Please try again.</string>
    <string name="snippet_cancel">Cancel</string>
    <string name="snippet_delete">Delete</string>
    <string name="snippet_delete_confirm_action">Delete</string>
    <string name="snippet_delete_confirm_message" formatted="false">Are you sure you want to delete \"%1$s\"?</string>
    <string name="snippet_delete_failed">Failed to delete snippet. Please try again.</string>
    <string name="snippet_edit">Edit snippet</string>
    <string name="snippet_empty_state">Your Snippets show up here.</string>
    <string name="snippet_empty_team">Your team\'s shared Snippets will show up here.</string>
    <string name="snippet_enter_expansion">Expansion</string>
    <string name="snippet_enter_snippet">Snippet</string>
    <string name="snippet_error">Something went wrong. Please try again.</string>
    <string name="snippet_filter_all">All</string>
    <string name="snippet_filter_personal">Personal</string>
    <string name="snippet_filter_shared_with_team">Shared with team</string>
    <string name="snippet_no_results">No Snippets match your search</string>
    <string name="snippet_retry">Retry</string>
    <string name="snippet_save">Save</string>
    <string name="snippet_search_hint">Search</string>
    <string name="snippet_update_failed">Failed to update snippet. Please try again.</string>
    <string name="snippet_validation_empty">Please enter a snippet</string>
    <string name="snippet_validation_exists">This snippet already exists</string>
    <string name="snippet_validation_exists_as_dictionary_word">This is already in your dictionary</string>
    <string name="snippet_validation_expansion_empty">Please enter an expansion</string>
    <string name="snippet_validation_too_long">Snippet is too long (max 60 characters)</string>
    <string name="style_casual_subtitle">Caps + Less punctuation</string>
    <string name="style_casual_title">Casual</string>
    <string name="style_default_subtitle">Standard formatting</string>
    <string name="style_default_title">Default</string>
    <string name="style_excited_subtitle">Caps + Exclamation marks</string>
    <string name="style_excited_title">Excited!</string>
    <string name="style_formal_subtitle">Caps + Punctuation</string>
    <string name="style_formal_title">Formal.</string>
    <string name="style_very_casual_subtitle">No caps + No punctuation</string>
    <string name="style_very_casual_title">very casual</string>
    <string name="styles_apps_consumer_messengers">This style applies in consumer messengers</string>
    <string name="styles_apps_email">This style applies in all major email apps</string>
    <string name="styles_apps_other">This style applies in all other apps</string>
    <string name="styles_apps_workplace_messengers">This style applies in workplace messengers</string>
    <string name="styles_cancel">Cancel</string>
    <string name="styles_category_style" formatted="false">%1$s Style</string>
    <string name="styles_english_only">Styles currently apply in English only</string>
    <string name="styles_error">Something went wrong. Please try again.</string>
    <string name="styles_how_do_you_write">How do you write your\n</string>
    <string name="styles_next">Next</string>
    <string name="styles_personalize_subtitle">Choose how Flow formats your dictations in different apps</string>
    <string name="styles_personalize_title">Let\'s personalize\nFlow to</string>
    <string name="styles_personalize_title_you">you</string>
    <string name="styles_retry">Retry</string>
    <string name="styles_save">Save</string>
    <string name="styles_start_personalization">Start Personalization</string>
    <string name="styles_step_save_failed">Could not save your selection. Please try again.</string>
    <string name="support_send">Send</string>
    <string name="support_sending">Sending…</string>
    <string name="support_submission_error_attachment">Couldn\'t read your image, so nothing was sent.</string>
    <string name="support_submission_error_feedback">Couldn\'t send your feedback. Please try again.</string>
    <string name="support_submission_error_report">Couldn\'t send your report. Please try again.</string>
    <string name="support_submission_error_transcript_sync">Couldn\'t sync that transcription, so your report wasn\'t sent.</string>
    <string name="support_submission_error_transcription">Couldn\'t send your transcription report. Please try again.</string>
    <string name="support_submission_success_feedback">Your feedback was sent.</string>
    <string name="support_submission_success_report">Your report was sent.</string>
    <string name="support_submission_success_transcription">Your transcription report was sent.</string>
    <string name="terms">Terms</string>
    <string name="terms_and_conditions">Terms and conditions</string>
    <string name="weekly">Weekly</string>
    <string name="word_limit_approaching">You\'re approaching your weekly free limit</string>
    <string name="word_limit_cta_unlimited">Get unlimited words</string>
    <string name="word_limit_free_usage">Your free usage this week</string>
    <string name="word_limit_hard_cap_body">You\'ve hit your weekly word limit. Upgrade to continue using Flow.</string>
    <string name="word_limit_no_words_title">No words remaining</string>
    <string name="word_limit_reached">You have reached your weekly limit.</string>
    <string name="word_limit_sheet_glyph">!</string>
    <string name="word_limit_soft_body">Flow will slow down until next week.</string>
    <string name="word_limit_warning_body">Flow will slow down once you reach your limit.</string>
</resources>
```

### Colors (47)
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="bright_foreground_disabled_material_dark">#80FFFFFF</color>
    <color name="bright_foreground_disabled_material_light">#80000000</color>
    <color name="button_material_dark">#FF5A595B</color>
    <color name="button_material_light">#FFD6D7D7</color>
    <color name="dim_foreground_disabled_material_dark">#80BEBEBE</color>
    <color name="dim_foreground_disabled_material_light">#80323232</color>
    <color name="dim_foreground_material_dark">#FFBEBEBE</color>
    <color name="dim_foreground_material_light">#FF323232</color>
    <color name="error_color_material_dark">#FFFF7043</color>
    <color name="error_color_material_light">#FFFF5722</color>
    <color name="exo_black_opacity_60">#98000000</color>
    <color name="exo_black_opacity_70">#B3000000</color>
    <color name="exo_bottom_bar_background">#B0000000</color>
    <color name="exo_edit_mode_background_color">#FFF4F3F0</color>
    <color name="exo_styled_error_message_background">#80808080</color>
    <color name="exo_white">#FFFFFFFF</color>
    <color name="exo_white_opacity_70">#B3FFFFFF</color>
    <color name="highlighted_text_material_dark">#6680CBC4</color>
    <color name="highlighted_text_material_light">#66009688</color>
    <color name="material_blue_grey_800">#FF37474F</color>
    <color name="material_blue_grey_900">#FF263238</color>
    <color name="material_blue_grey_950">#FF21272B</color>
    <color name="material_deep_teal_200">#FF80CBC4</color>
    <color name="material_deep_teal_500">#FF008577</color>
    <color name="material_grey_100">#FFF5F5F5</color>
    <color name="material_grey_300">#FFE0E0E0</color>
    <color name="material_grey_50">#FFFAFAFA</color>
    <color name="material_grey_600">#FF757575</color>
    <color name="material_grey_800">#FF424242</color>
    <color name="material_grey_850">#FF303030</color>
    <color name="material_grey_900">#FF212121</color>
    <color name="notification_icon_bg_color">#FF9E9E9E</color>
    <color name="primary_text_default_material_dark">#FFFFFFFF</color>
    <color name="primary_text_default_material_light">#DE000000</color>
    <color name="primary_text_disabled_material_dark">#4DFFFFFF</color>
    <color name="primary_text_disabled_material_light">#39000000</color>
    <color name="ripple_material_dark">#33FFFFFF</color>
    <color name="ripple_material_light">#1F000000</color>
    <color name="secondary_text_default_material_dark">#B3FFFFFF</color>
    <color name="secondary_text_default_material_light">#8A000000</color>
    <color name="secondary_text_disabled_material_dark">#36FFFFFF</color>
    <color name="secondary_text_disabled_material_light">#24000000</color>
    <color name="showreel_fallback_swash_stroke">#FFFFFFEB</color>
    <color name="switch_thumb_disabled_material_dark">#FF616161</color>
    <color name="switch_thumb_disabled_material_light">#FFBDBDBD</color>
    <color name="switch_thumb_normal_material_dark">#FFBDBDBD</color>
    <color name="switch_thumb_normal_material_light">#FFF1F1F1</color>
</resources>
```

### Dimens (57)
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <dimen name="compat_button_inset_horizontal_material">4.0dp</dimen>
    <dimen name="compat_button_inset_vertical_material">6.0dp</dimen>
    <dimen name="compat_button_padding_horizontal_material">8.0dp</dimen>
    <dimen name="compat_button_padding_vertical_material">4.0dp</dimen>
    <dimen name="compat_control_corner_material">2.0dp</dimen>
    <dimen name="compat_notification_large_icon_max_height">320.0dp</dimen>
    <dimen name="compat_notification_large_icon_max_width">320.0dp</dimen>
    <dimen name="exo_error_message_height">32.0dp</dimen>
    <dimen name="exo_error_message_margin_bottom">64.0dp</dimen>
    <dimen name="exo_error_message_text_padding_horizontal">12.0dp</dimen>
    <dimen name="exo_error_message_text_padding_vertical">4.0dp</dimen>
    <dimen name="exo_error_message_text_size">14.0sp</dimen>
    <dimen name="exo_icon_horizontal_margin">5.0dp</dimen>
    <dimen name="exo_icon_padding">2.0dp</dimen>
    <dimen name="exo_icon_padding_bottom">18.0dp</dimen>
    <dimen name="exo_icon_size">52.0dp</dimen>
    <dimen name="exo_icon_text_size">9.0dp</dimen>
    <dimen name="exo_setting_width">150.0dp</dimen>
    <dimen name="exo_settings_height">52.0dp</dimen>
    <dimen name="exo_settings_icon_size">24.0dp</dimen>
    <dimen name="exo_settings_main_text_size">14.0sp</dimen>
    <dimen name="exo_settings_offset">8.0dp</dimen>
    <dimen name="exo_settings_sub_text_size">12.0sp</dimen>
    <dimen name="exo_small_icon_height">48.0dp</dimen>
    <dimen name="exo_small_icon_horizontal_margin">2.0dp</dimen>
    <dimen name="exo_small_icon_padding_horizontal">12.0dp</dimen>
    <dimen name="exo_small_icon_padding_vertical">12.0dp</dimen>
    <dimen name="exo_small_icon_width">48.0dp</dimen>
    <dimen name="exo_styled_bottom_bar_height">60.0dp</dimen>
    <dimen name="exo_styled_bottom_bar_margin_top">10.0dp</dimen>
    <dimen name="exo_styled_bottom_bar_time_padding">10.0dp</dimen>
    <dimen name="exo_styled_controls_padding">24.0dp</dimen>
    <dimen name="exo_styled_minimal_controls_margin_bottom">4.0dp</dimen>
    <dimen name="exo_styled_progress_bar_height">2.0dp</dimen>
    <dimen name="exo_styled_progress_layout_height">48.0dp</dimen>
    <dimen name="exo_styled_progress_margin_bottom">52.0dp</dimen>
    <dimen name="fastscroll_default_thickness">8.0dp</dimen>
    <dimen name="fastscroll_margin">0.0dp</dimen>
    <dimen name="fastscroll_minimum_range">50.0dp</dimen>
    <dimen name="item_touch_helper_max_drag_scroll_per_frame">20.0dp</dimen>
    <dimen name="item_touch_helper_swipe_escape_max_velocity">800.0dp</dimen>
    <dimen name="item_touch_helper_swipe_escape_velocity">120.0dp</dimen>
    <dimen name="notification_action_icon_size">32.0dp</dimen>
    <dimen name="notification_action_text_size">13.0sp</dimen>
    <dimen name="notification_big_circle_margin">12.0dp</dimen>
    <dimen name="notification_content_margin_start">0.0dp</dimen>
    <dimen name="notification_large_icon_height">64.0dp</dimen>
    <dimen name="notification_large_icon_width">64.0dp</dimen>
    <dimen name="notification_main_column_padding_top">0.0dp</dimen>
    <dimen name="notification_media_narrow_margin">12.0dp</dimen>
    <dimen name="notification_right_icon_size">16.0dp</dimen>
    <dimen name="notification_right_side_padding_top">4.0dp</dimen>
    <dimen name="notification_small_icon_background_padding">3.0dp</dimen>
    <dimen name="notification_small_icon_size_as_large">24.0dp</dimen>
    <dimen name="notification_subtext_size">13.0sp</dimen>
    <dimen name="notification_top_pad">10.0dp</dimen>
    <dimen name="notification_top_pad_large_text">5.0dp</dimen>
</resources>
```

### Drawables & Mipmaps (215)
- add -> res/drawable/add.xml
- android -> res/drawable/android.xml
- apple -> res/drawable/apple.xml
- attach_money -> res/drawable/attach_money.xml
- attachment -> res/drawable/attachment.xml
- bar_chart -> res/drawable/bar_chart.xml
- bg_accessibility_permission -> res/drawable/bg_accessibility_permission.png
- bg_accessibility_shortcut_enabled -> res/drawable/bg_accessibility_shortcut_enabled.png
- bg_battery_consequence_bubble -> res/drawable/bg_battery_consequence_bubble.png
- bg_display_over_other_apps -> res/drawable/bg_display_over_other_apps.png
- bg_onboarding_visibility_swash -> res/drawable/bg_onboarding_visibility_swash.xml
- bg_placeholder_onboarding -> res/drawable/bg_placeholder_onboarding.png
- bg_showreel_fallback_swash -> res/drawable/bg_showreel_fallback_swash.xml
- bookmark -> res/drawable/bookmark.xml
- bookmark_no_fill -> res/drawable/bookmark_no_fill.xml
- btn_checkbox_checked_mtrl -> res/drawable/btn_checkbox_checked_mtrl.xml
- btn_checkbox_checked_to_unchecked_mtrl_animation -> res/drawable/btn_checkbox_checked_to_unchecked_mtrl_animation.xml
- btn_checkbox_unchecked_mtrl -> res/drawable/btn_checkbox_unchecked_mtrl.xml
- btn_checkbox_unchecked_to_checked_mtrl_animation -> res/drawable/btn_checkbox_unchecked_to_checked_mtrl_animation.xml
- btn_radio_off_mtrl -> res/drawable/btn_radio_off_mtrl.xml
- btn_radio_off_to_on_mtrl_animation -> res/drawable/btn_radio_off_to_on_mtrl_animation.xml
- btn_radio_on_mtrl -> res/drawable/btn_radio_on_mtrl.xml
- btn_radio_on_to_off_mtrl_animation -> res/drawable/btn_radio_on_to_off_mtrl_animation.xml
- calendar_today -> res/drawable/calendar_today.xml
- chat_bubble -> res/drawable/chat_bubble.xml
- check_circle -> res/drawable/check_circle.xml
- close -> res/drawable/close.xml
- collapse -> res/drawable/collapse.xml
- compare -> res/drawable/compare.xml
- default_background -> res/drawable/default_background.jpg
- download -> res/drawable/download.xml
- edit -> res/drawable/edit.xml
- education_card_resize_bubble_thumbnail -> res/drawable/education_card_resize_bubble_thumbnail.jpg
- education_card_snooze_bubble_thumbnail -> res/drawable/education_card_snooze_bubble_thumbnail.jpg
- education_card_start_dictating_thumbnail -> res/drawable/education_card_start_dictating_thumbnail.jpg
- email -> res/drawable/email.xml
- error -> res/drawable/error.xml
- exo_rounded_rectangle -> res/drawable/exo_rounded_rectangle.xml
- exo_styled_controls_audiotrack
- exo_styled_controls_check
- exo_styled_controls_fastforward
- exo_styled_controls_fullscreen_enter
- exo_styled_controls_fullscreen_exit
- exo_styled_controls_next
- exo_styled_controls_overflow_hide
- exo_styled_controls_overflow_show
- exo_styled_controls_pause
- exo_styled_controls_play
- exo_styled_controls_previous
- exo_styled_controls_repeat_all
- exo_styled_controls_repeat_off
- exo_styled_controls_repeat_one
- exo_styled_controls_rewind
- exo_styled_controls_settings
- exo_styled_controls_shuffle_off
- exo_styled_controls_shuffle_on
- exo_styled_controls_speed
- exo_styled_controls_subtitle_off
- exo_styled_controls_subtitle_on
- exo_styled_controls_vr
- experiments -> res/drawable/experiments.xml
- extension -> res/drawable/extension.xml
- file_copy -> res/drawable/file_copy.xml
- filter_list -> res/drawable/filter_list.xml
- folder -> res/drawable/folder.xml
- globe -> res/drawable/globe.xml
- help -> res/drawable/help.xml
- ic_account -> res/drawable/ic_account.xml
- ic_alert_triangle -> res/drawable/ic_alert_triangle.xml
- ic_app_chatgpt -> res/drawable/ic_app_chatgpt.jpg
- ic_app_docs -> res/drawable/ic_app_docs.png
- ic_arrow_back -> res/drawable/ic_arrow_back.xml
- ic_attach -> res/drawable/ic_attach.xml
- ic_auth_apple -> res/drawable/ic_auth_apple.xml
- ic_auth_google -> res/drawable/ic_auth_google.xml
- ic_background -> res/drawable/ic_background.xml
- ic_bar -> res/drawable/ic_bar.xml
- ic_bar_active_paste -> res/drawable/ic_bar_active_paste.xml
- ic_bar_active_polish -> res/drawable/ic_bar_active_polish.xml
- ic_bar_dictation_cancel -> res/drawable/ic_bar_dictation_cancel.xml
- ic_bar_dictation_done -> res/drawable/ic_bar_dictation_done.xml
- ic_bar_dictation_loader -> res/drawable/ic_bar_dictation_loader.xml
- ic_bar_idle -> res/drawable/ic_bar_idle.xml
- ic_bar_menu -> res/drawable/ic_bar_menu.xml
- ic_bar_mic -> res/drawable/ic_bar_mic.xml
- ic_bar_recording -> res/drawable/ic_bar_recording.xml
- ic_bar_wispr -> res/drawable/ic_bar_wispr.xml
- ic_bug -> res/drawable/ic_bug.xml
- ic_check -> res/drawable/ic_check.xml
- ic_check_complete -> res/drawable/ic_check_complete.png
- ic_chevron_right -> res/drawable/ic_chevron_right.xml
- ic_clear -> res/drawable/ic_clear.xml
- ic_clipboard -> res/drawable/ic_clipboard.xml
- ic_close -> res/drawable/ic_close.xml
- ic_copy -> res/drawable/ic_copy.xml
- ic_delete -> res/drawable/ic_delete.xml
- ic_down -> res/drawable/ic_down.xml
- ic_exit -> res/drawable/ic_exit.xml
- ic_external_link -> res/drawable/ic_external_link.xml
- ic_feedback -> res/drawable/ic_feedback.xml
- ic_font -> res/drawable/ic_font.xml
- ic_hide_flow_bubble -> res/drawable/ic_hide_flow_bubble.xml
- ic_high_priority -> res/drawable/ic_high_priority.xml
- ic_how_to_use_flow -> res/drawable/ic_how_to_use_flow.xml
- ic_item_selected -> res/drawable/ic_item_selected.xml
- ic_kebab_menu -> res/drawable/ic_kebab_menu.xml
- ic_launcher_background -> res/drawable/ic_launcher_background.xml
- ic_launcher_foreground -> res/drawable/ic_launcher_foreground.xml
- ic_loader -> res/drawable/ic_loader.xml
- ic_lock_privacy -> res/drawable/ic_lock_privacy.xml
- ic_log_out -> res/drawable/ic_log_out.xml
- ic_menu -> res/drawable/ic_menu.xml
- ic_mic -> res/drawable/ic_mic.xml
- ic_mic_sm -> res/drawable/ic_mic_sm.xml
- ic_minimize -> res/drawable/ic_minimize.xml
- ic_mood -> res/drawable/ic_mood.xml
- ic_nav_dict -> res/drawable/ic_nav_dict.xml
- ic_nav_dict_selected -> res/drawable/ic_nav_dict_selected.xml
- ic_nav_dictionary -> res/drawable/ic_nav_dictionary.xml
- ic_nav_home -> res/drawable/ic_nav_home.xml
- ic_nav_home_selected -> res/drawable/ic_nav_home_selected.xml
- ic_nav_icon -> res/drawable/ic_nav_icon.xml
- ic_nav_icon_selected -> res/drawable/ic_nav_icon_selected.xml
- ic_nav_snippets -> res/drawable/ic_nav_snippets.xml
- ic_nav_style -> res/drawable/ic_nav_style.xml
- ic_no_mic -> res/drawable/ic_no_mic.png
- ic_notification -> res/drawable/ic_notification.xml
- ic_obfuscated -> res/drawable/ic_obfuscated.xml
- ic_onboarding_notifications -> res/drawable/ic_onboarding_notifications.xml
- ic_overflow -> res/drawable/ic_overflow.xml
- ic_privacy_lock -> res/drawable/ic_privacy_lock.xml
- ic_report -> res/drawable/ic_report.xml
- ic_restart_onboarding -> res/drawable/ic_restart_onboarding.xml
- ic_retry -> res/drawable/ic_retry.xml
- ic_retry_bubble -> res/drawable/ic_retry_bubble.xml
- ic_sb_account -> res/drawable/ic_sb_account.xml
- ic_sb_feedback -> res/drawable/ic_sb_feedback.xml
- ic_sb_report -> res/drawable/ic_sb_report.xml
- ic_sb_settings -> res/drawable/ic_sb_settings.xml
- ic_search -> res/drawable/ic_search.xml
- ic_send -> res/drawable/ic_send.xml
- ic_settings -> res/drawable/ic_settings.xml
- ic_snooze -> res/drawable/ic_snooze.xml
- ic_social_discord -> res/drawable/ic_social_discord.xml
- ic_social_facebook -> res/drawable/ic_social_facebook.xml
- ic_social_instagram -> res/drawable/ic_social_instagram.xml
- ic_social_linkedin -> res/drawable/ic_social_linkedin.xml
- ic_social_reddit -> res/drawable/ic_social_reddit.xml
- ic_social_threads -> res/drawable/ic_social_threads.xml
- ic_social_tiktok -> res/drawable/ic_social_tiktok.xml
- ic_social_twitter -> res/drawable/ic_social_twitter.xml
- ic_sparkle_bordered -> res/drawable/ic_sparkle_bordered.png
- ic_star_burst -> res/drawable/ic_star_burst.xml
- ic_star_burst2 -> res/drawable/ic_star_burst2.xml
- ic_star_burst3 -> res/drawable/ic_star_burst3.xml
- ic_star_burst4 -> res/drawable/ic_star_burst4.xml
- ic_tap -> res/drawable/ic_tap.xml
- ic_test -> res/drawable/ic_test.xml
- ic_waveform -> res/drawable/ic_waveform.xml
- ic_wispr_logo_text -> res/drawable/ic_wispr_logo_text.png
- ic_wispr_medium -> res/drawable/ic_wispr_medium.xml
- img_playstore_review_nudge -> res/drawable/img_playstore_review_nudge.xml
- insert_drive_file -> res/drawable/insert_drive_file.xml
- launch -> res/drawable/launch.xml
- layers -> res/drawable/layers.xml
- line_chart -> res/drawable/line_chart.xml
- lock -> res/drawable/lock.xml
- notification_action_background -> res/drawable-v21/notification_action_background.xml
- notification_bg -> res/drawable/notification_bg.xml
- notification_bg_low -> res/drawable/notification_bg_low.xml
- notification_icon_background -> res/drawable/notification_icon_background.xml
- notification_template_icon_bg
- notification_template_icon_low_bg
- notification_tile_bg -> res/drawable/notification_tile_bg.xml
- notifications -> res/drawable/notifications.xml
- person -> res/drawable/person.xml
- phone -> res/drawable/phone.xml
- pip_accessibility_guide -> res/drawable/pip_accessibility_guide.xml
- play_circle -> res/drawable/play_circle.xml
- remove_red_eye -> res/drawable/remove_red_eye.xml
- search -> res/drawable/search.xml
- share -> res/drawable/share.xml
- smartphone -> res/drawable/smartphone.xml
- stacked_bar -> res/drawable/stacked_bar.xml
- stars -> res/drawable/stars.xml
- subtract -> res/drawable/subtract.xml
- test_level_drawable -> res/drawable/test_level_drawable.xml
- tick -> res/drawable/tick.xml
- transfer -> res/drawable/transfer.xml
- two_way_arrows -> res/drawable/two_way_arrows.xml
- vpn_key -> res/drawable/vpn_key.xml
- warning -> res/drawable/warning.xml
- ic_app_chat -> res/drawable-xxhdpi-v4/ic_app_chat.png
- ic_app_gmail -> res/drawable-xxhdpi-v4/ic_app_gmail.png
- ic_app_mail -> res/drawable-xxhdpi-v4/ic_app_mail.png
- ic_app_messages -> res/drawable-xxhdpi-v4/ic_app_messages.png
- ic_app_notes -> res/drawable-xxhdpi-v4/ic_app_notes.jpg
- ic_app_outlook -> res/drawable-xxhdpi-v4/ic_app_outlook.png
- ic_app_slack -> res/drawable-xxhdpi-v4/ic_app_slack.png
- ic_app_teams -> res/drawable-xxhdpi-v4/ic_app_teams.png
- ic_app_telegram -> res/drawable-xxhdpi-v4/ic_app_telegram.png
- ic_app_whatsapp -> res/drawable-xxhdpi-v4/ic_app_whatsapp.png
- img_keyboard_with_textfield -> res/drawable-xxhdpi-v4/img_keyboard_with_textfield.png
- ic_launcher -> res/mipmap-mdpi-v4/ic_launcher.webp
- ic_launcher_round -> res/mipmap-mdpi-v4/ic_launcher_round.webp
- ic_launcher -> res/mipmap-hdpi-v4/ic_launcher.webp
- ic_launcher_round -> res/mipmap-hdpi-v4/ic_launcher_round.webp
- ic_launcher -> res/mipmap-xhdpi-v4/ic_launcher.webp
- ic_launcher_round -> res/mipmap-xhdpi-v4/ic_launcher_round.webp
- ic_launcher -> res/mipmap-xxhdpi-v4/ic_launcher.webp
- ic_launcher_round -> res/mipmap-xxhdpi-v4/ic_launcher_round.webp
- ic_launcher -> res/mipmap-xxxhdpi-v4/ic_launcher.webp
- ic_launcher_round -> res/mipmap-xxxhdpi-v4/ic_launcher_round.webp
- ic_launcher -> res/mipmap-anydpi-v21/ic_launcher.xml
- ic_launcher_round -> res/mipmap-anydpi-v21/ic_launcher_round.xml

### Fonts (5)
- eb_garamond_italic_variable_font_wght -> res/font/eb_garamond_italic_variable_font_wght.ttf
- eb_garamond_variable_font_wght -> res/font/eb_garamond_variable_font_wght.ttf
- figtree_italic_variable_font_wght -> res/font/figtree_italic_variable_font_wght.ttf
- figtree_variable_font_wght -> res/font/figtree_variable_font_wght.ttf
- roboto_medium_numbers -> res/font/roboto_medium_numbers.ttf

## 4. DECODED XML & TEXT ASSET INDEX
- `app/src/main/res/anim-v21/fragment_fast_out_extra_slow_in.xml`
- `app/src/main/res/animator/fragment_close_enter.xml`
- `app/src/main/res/animator/fragment_close_exit.xml`
- `app/src/main/res/animator/fragment_fade_enter.xml`
- `app/src/main/res/animator/fragment_fade_exit.xml`
- `app/src/main/res/animator/fragment_open_enter.xml`
- `app/src/main/res/animator/fragment_open_exit.xml`
- `app/src/main/res/color/common_google_signin_btn_text_dark.xml`
- `app/src/main/res/color/common_google_signin_btn_text_light.xml`
- `app/src/main/res/color/common_google_signin_btn_tint.xml`
- `app/src/main/res/color/switch_thumb_material_dark.xml`
- `app/src/main/res/color/switch_thumb_material_light.xml`
- `app/src/main/res/drawable/add.xml`
- `app/src/main/res/drawable/android.xml`
- `app/src/main/res/drawable/apple.xml`
- `app/src/main/res/drawable/attach_money.xml`
- `app/src/main/res/drawable/attachment.xml`
- `app/src/main/res/drawable/bar_chart.xml`
- `app/src/main/res/drawable/bg_onboarding_visibility_swash.xml`
- `app/src/main/res/drawable/bg_showreel_fallback_swash.xml`
- `app/src/main/res/drawable/bookmark.xml`
- `app/src/main/res/drawable/bookmark_no_fill.xml`
- `app/src/main/res/drawable/calendar_today.xml`
- `app/src/main/res/drawable/chat_bubble.xml`
- `app/src/main/res/drawable/check_circle.xml`
- `app/src/main/res/drawable/close.xml`
- `app/src/main/res/drawable/collapse.xml`
- `app/src/main/res/drawable/common_google_signin_btn_icon_dark.xml`
- `app/src/main/res/drawable/common_google_signin_btn_icon_dark_focused.xml`
- `app/src/main/res/drawable/common_google_signin_btn_icon_dark_normal.xml`
- `app/src/main/res/drawable/common_google_signin_btn_icon_disabled.xml`
- `app/src/main/res/drawable/common_google_signin_btn_icon_light.xml`
- `app/src/main/res/drawable/common_google_signin_btn_icon_light_focused.xml`
- `app/src/main/res/drawable/common_google_signin_btn_icon_light_normal.xml`
- `app/src/main/res/drawable/common_google_signin_btn_text_dark.xml`
- `app/src/main/res/drawable/common_google_signin_btn_text_dark_focused.xml`
- `app/src/main/res/drawable/common_google_signin_btn_text_dark_normal.xml`
- `app/src/main/res/drawable/common_google_signin_btn_text_disabled.xml`
- `app/src/main/res/drawable/common_google_signin_btn_text_light.xml`
- `app/src/main/res/drawable/common_google_signin_btn_text_light_focused.xml`
- `app/src/main/res/drawable/common_google_signin_btn_text_light_normal.xml`
- `app/src/main/res/drawable/compare.xml`
- `app/src/main/res/drawable/download.xml`
- `app/src/main/res/drawable/edit.xml`
- `app/src/main/res/drawable/email.xml`
- `app/src/main/res/drawable/error.xml`
- `app/src/main/res/drawable/exo_rounded_rectangle.xml`
- `app/src/main/res/drawable/experiments.xml`
- `app/src/main/res/drawable/extension.xml`
- `app/src/main/res/drawable/file_copy.xml`
- `app/src/main/res/drawable/filter_list.xml`
- `app/src/main/res/drawable/folder.xml`
- `app/src/main/res/drawable/globe.xml`
- `app/src/main/res/drawable/help.xml`
- `app/src/main/res/drawable/ic_account.xml`
- `app/src/main/res/drawable/ic_alert_triangle.xml`
- `app/src/main/res/drawable/ic_arrow_back.xml`
- `app/src/main/res/drawable/ic_attach.xml`
- `app/src/main/res/drawable/ic_auth_apple.xml`
- `app/src/main/res/drawable/ic_auth_google.xml`
- `app/src/main/res/drawable/ic_background.xml`
- `app/src/main/res/drawable/ic_bar.xml`
- `app/src/main/res/drawable/ic_bar_active_paste.xml`
- `app/src/main/res/drawable/ic_bar_active_polish.xml`
- `app/src/main/res/drawable/ic_bar_dictation_cancel.xml`
- `app/src/main/res/drawable/ic_bar_dictation_done.xml`
- `app/src/main/res/drawable/ic_bar_dictation_loader.xml`
- `app/src/main/res/drawable/ic_bar_idle.xml`
- `app/src/main/res/drawable/ic_bar_menu.xml`
- `app/src/main/res/drawable/ic_bar_mic.xml`
- `app/src/main/res/drawable/ic_bar_recording.xml`
- `app/src/main/res/drawable/ic_bar_wispr.xml`
- `app/src/main/res/drawable/ic_bug.xml`
- `app/src/main/res/drawable/ic_check.xml`
- `app/src/main/res/drawable/ic_chevron_right.xml`
- `app/src/main/res/drawable/ic_clear.xml`
- `app/src/main/res/drawable/ic_clipboard.xml`
- `app/src/main/res/drawable/ic_close.xml`
- `app/src/main/res/drawable/ic_copy.xml`
- `app/src/main/res/drawable/ic_delete.xml`
- `app/src/main/res/drawable/ic_down.xml`
- `app/src/main/res/drawable/ic_exit.xml`
- `app/src/main/res/drawable/ic_external_link.xml`
- `app/src/main/res/drawable/ic_feedback.xml`
- `app/src/main/res/drawable/ic_font.xml`
- `app/src/main/res/drawable/ic_hide_flow_bubble.xml`
- `app/src/main/res/drawable/ic_high_priority.xml`
- `app/src/main/res/drawable/ic_how_to_use_flow.xml`
- `app/src/main/res/drawable/ic_item_selected.xml`
- `app/src/main/res/drawable/ic_kebab_menu.xml`
- `app/src/main/res/drawable/ic_launcher_background.xml`
- `app/src/main/res/drawable/ic_launcher_foreground.xml`
- `app/src/main/res/drawable/ic_loader.xml`
- `app/src/main/res/drawable/ic_lock_privacy.xml`
- `app/src/main/res/drawable/ic_log_out.xml`
- `app/src/main/res/drawable/ic_menu.xml`
- `app/src/main/res/drawable/ic_mic.xml`
- `app/src/main/res/drawable/ic_mic_sm.xml`
- `app/src/main/res/drawable/ic_minimize.xml`
- `app/src/main/res/drawable/ic_mood.xml`
- `app/src/main/res/drawable/ic_nav_dict.xml`
- `app/src/main/res/drawable/ic_nav_dict_selected.xml`
- `app/src/main/res/drawable/ic_nav_dictionary.xml`
- `app/src/main/res/drawable/ic_nav_home.xml`
- `app/src/main/res/drawable/ic_nav_home_selected.xml`
- `app/src/main/res/drawable/ic_nav_icon.xml`
- `app/src/main/res/drawable/ic_nav_icon_selected.xml`
- `app/src/main/res/drawable/ic_nav_snippets.xml`
- `app/src/main/res/drawable/ic_nav_style.xml`
- `app/src/main/res/drawable/ic_notification.xml`
- `app/src/main/res/drawable/ic_obfuscated.xml`
- `app/src/main/res/drawable/ic_onboarding_notifications.xml`
- `app/src/main/res/drawable/ic_overflow.xml`
- `app/src/main/res/drawable/ic_privacy_lock.xml`
- `app/src/main/res/drawable/ic_report.xml`
- `app/src/main/res/drawable/ic_restart_onboarding.xml`
- `app/src/main/res/drawable/ic_retry.xml`
- `app/src/main/res/drawable/ic_retry_bubble.xml`
- `app/src/main/res/drawable/ic_sb_account.xml`
- `app/src/main/res/drawable/ic_sb_feedback.xml`
- `app/src/main/res/drawable/ic_sb_report.xml`
- `app/src/main/res/drawable/ic_sb_settings.xml`
- `app/src/main/res/drawable/ic_search.xml`
- `app/src/main/res/drawable/ic_send.xml`
- `app/src/main/res/drawable/ic_settings.xml`
- `app/src/main/res/drawable/ic_snooze.xml`
- `app/src/main/res/drawable/ic_social_discord.xml`
- `app/src/main/res/drawable/ic_social_facebook.xml`
- `app/src/main/res/drawable/ic_social_instagram.xml`
- `app/src/main/res/drawable/ic_social_linkedin.xml`
- `app/src/main/res/drawable/ic_social_reddit.xml`
- `app/src/main/res/drawable/ic_social_threads.xml`
- `app/src/main/res/drawable/ic_social_tiktok.xml`
- `app/src/main/res/drawable/ic_social_twitter.xml`
- `app/src/main/res/drawable/ic_star_burst.xml`
- `app/src/main/res/drawable/ic_star_burst2.xml`
- `app/src/main/res/drawable/ic_star_burst3.xml`
- `app/src/main/res/drawable/ic_star_burst4.xml`
- `app/src/main/res/drawable/ic_tap.xml`
- `app/src/main/res/drawable/ic_test.xml`
- `app/src/main/res/drawable/ic_waveform.xml`
- `app/src/main/res/drawable/ic_wispr_medium.xml`
- `app/src/main/res/drawable/img_playstore_review_nudge.xml`
- `app/src/main/res/drawable/insert_drive_file.xml`
- `app/src/main/res/drawable/launch.xml`
- `app/src/main/res/drawable/layers.xml`
- `app/src/main/res/drawable/line_chart.xml`
- `app/src/main/res/drawable/lock.xml`
- `app/src/main/res/drawable/notifications.xml`
- `app/src/main/res/drawable/person.xml`
- `app/src/main/res/drawable/phone.xml`
- `app/src/main/res/drawable/pip_accessibility_guide.xml`
- `app/src/main/res/drawable/play_circle.xml`
- `app/src/main/res/drawable/remove_red_eye.xml`
- `app/src/main/res/drawable/search.xml`
- `app/src/main/res/drawable/share.xml`
- `app/src/main/res/drawable/smartphone.xml`
- `app/src/main/res/drawable/stacked_bar.xml`
- `app/src/main/res/drawable/stars.xml`
- `app/src/main/res/drawable/subtract.xml`
- `app/src/main/res/drawable/test_level_drawable.xml`
- `app/src/main/res/drawable/tick.xml`
- `app/src/main/res/drawable/transfer.xml`
- `app/src/main/res/drawable/two_way_arrows.xml`
- `app/src/main/res/drawable/vpn_key.xml`
- `app/src/main/res/drawable/warning.xml`
- `app/src/main/res/layout-v23/exo_player_control_ffwd_button.xml`
- `app/src/main/res/layout-v23/exo_player_control_rewind_button.xml`
- `app/src/main/res/layout/activity_gist.xml`
- `app/src/main/res/layout/exo_player_control_view.xml`
- `app/src/main/res/layout/exo_player_view.xml`
- `app/src/main/res/layout/exo_styled_settings_list.xml`
- `app/src/main/res/layout/exo_styled_settings_list_item.xml`
- `app/src/main/res/layout/exo_styled_sub_settings_list_item.xml`
- `app/src/main/res/mipmap-anydpi-v21/ic_launcher.xml`
- `app/src/main/res/mipmap-anydpi-v21/ic_launcher_round.xml`
- `app/src/main/res/xml/accessibility_service_config.xml`
- `app/src/main/res/xml/appsflyer_backup_rules.xml`
- `app/src/main/res/xml/appsflyer_data_extraction_rules.xml`
- `app/src/main/res/xml/backup_rules.xml`
- `app/src/main/res/xml/data_extraction_rules.xml`
- `app/src/main/res/xml/network_security_config.xml`
- `app/src/main/res/xml/splits0.xml`
- `app/src/main/META-INF/NOTICE.md`
- `app/src/main/META-INF/androidx.activity_activity-compose.version`
- `app/src/main/META-INF/androidx.activity_activity-ktx.version`
- `app/src/main/META-INF/androidx.activity_activity.version`
- `app/src/main/META-INF/androidx.annotation_annotation-experimental.version`
- `app/src/main/META-INF/androidx.appcompat_appcompat-resources.version`
- `app/src/main/META-INF/androidx.appcompat_appcompat.version`
- `app/src/main/META-INF/androidx.arch.core_core-runtime.version`
- `app/src/main/META-INF/androidx.autofill_autofill.version`
- `app/src/main/META-INF/androidx.browser_browser.version`
- `app/src/main/META-INF/androidx.compose.animation_animation-core.version`
- `app/src/main/META-INF/androidx.compose.animation_animation-graphics.version`
- `app/src/main/META-INF/androidx.compose.animation_animation.version`
- `app/src/main/META-INF/androidx.compose.foundation_foundation-layout.version`
- `app/src/main/META-INF/androidx.compose.foundation_foundation.version`
- `app/src/main/META-INF/androidx.compose.material3.adaptive_adaptive-layout.version`
- `app/src/main/META-INF/androidx.compose.material3.adaptive_adaptive-navigation.version`
- `app/src/main/META-INF/androidx.compose.material3.adaptive_adaptive-navigation3.version`
- `app/src/main/META-INF/androidx.compose.material3.adaptive_adaptive.version`
- `app/src/main/META-INF/androidx.compose.material3_material3.version`
- `app/src/main/META-INF/androidx.compose.material_material-icons-core.version`
- `app/src/main/META-INF/androidx.compose.material_material-ripple.version`
- `app/src/main/META-INF/androidx.compose.material_material.version`
- `app/src/main/META-INF/androidx.compose.runtime_runtime-annotation.version`
- `app/src/main/META-INF/androidx.compose.runtime_runtime-retain.version`
- `app/src/main/META-INF/androidx.compose.runtime_runtime-saveable.version`
- `app/src/main/META-INF/androidx.compose.runtime_runtime.version`
- `app/src/main/META-INF/androidx.compose.ui_ui-geometry.version`
- `app/src/main/META-INF/androidx.compose.ui_ui-graphics.version`
- `app/src/main/META-INF/androidx.compose.ui_ui-text-google-fonts.version`
- `app/src/main/META-INF/androidx.compose.ui_ui-text.version`
- `app/src/main/META-INF/androidx.compose.ui_ui-tooling-preview.version`
- `app/src/main/META-INF/androidx.compose.ui_ui-unit.version`
- `app/src/main/META-INF/androidx.compose.ui_ui-util.version`
- `app/src/main/META-INF/androidx.compose.ui_ui.version`
- `app/src/main/META-INF/androidx.constraintlayout_constraintlayout-compose.version`
- `app/src/main/META-INF/androidx.core_core-ktx.version`
- `app/src/main/META-INF/androidx.core_core-viewtree.version`
- `app/src/main/META-INF/androidx.core_core.version`
- `app/src/main/META-INF/androidx.cursoradapter_cursoradapter.version`
- `app/src/main/META-INF/androidx.customview_customview-poolingcontainer.version`
- `app/src/main/META-INF/androidx.customview_customview.version`
- `app/src/main/META-INF/androidx.databinding_viewbinding.version`
- `app/src/main/META-INF/androidx.documentfile_documentfile.version`
- `app/src/main/META-INF/androidx.drawerlayout_drawerlayout.version`
- `app/src/main/META-INF/androidx.dynamicanimation_dynamicanimation.version`
- `app/src/main/META-INF/androidx.emoji2_emoji2-views-helper.version`
- `app/src/main/META-INF/androidx.emoji2_emoji2.version`
- `app/src/main/META-INF/androidx.exifinterface_exifinterface.version`
- `app/src/main/META-INF/androidx.fragment_fragment-ktx.version`
- `app/src/main/META-INF/androidx.fragment_fragment.version`
- `app/src/main/META-INF/androidx.graphics_graphics-path.version`
- `app/src/main/META-INF/androidx.hilt_hilt-lifecycle-viewmodel-compose.version`
- `app/src/main/META-INF/androidx.hilt_hilt-lifecycle-viewmodel.version`
- `app/src/main/META-INF/androidx.hilt_hilt-navigation-compose.version`
- `app/src/main/META-INF/androidx.interpolator_interpolator.version`
- `app/src/main/META-INF/androidx.legacy_legacy-support-core-utils.version`
- `app/src/main/META-INF/androidx.lifecycle_lifecycle-livedata-core-ktx.version`
- `app/src/main/META-INF/androidx.lifecycle_lifecycle-livedata-core.version`
- `app/src/main/META-INF/androidx.lifecycle_lifecycle-livedata.version`
- `app/src/main/META-INF/androidx.lifecycle_lifecycle-process.version`
- `app/src/main/META-INF/androidx.lifecycle_lifecycle-runtime-compose.version`
- `app/src/main/META-INF/androidx.lifecycle_lifecycle-runtime-ktx.version`
- `app/src/main/META-INF/androidx.lifecycle_lifecycle-runtime.version`
- `app/src/main/META-INF/androidx.lifecycle_lifecycle-service.version`
- `app/src/main/META-INF/androidx.lifecycle_lifecycle-viewmodel-compose.version`
- `app/src/main/META-INF/androidx.lifecycle_lifecycle-viewmodel-ktx.version`
- `app/src/main/META-INF/androidx.lifecycle_lifecycle-viewmodel-navigation3.version`
- `app/src/main/META-INF/androidx.lifecycle_lifecycle-viewmodel-savedstate.version`
- `app/src/main/META-INF/androidx.lifecycle_lifecycle-viewmodel.version`
- `app/src/main/META-INF/androidx.loader_loader.version`
- `app/src/main/META-INF/androidx.localbroadcastmanager_localbroadcastmanager.version`
- `app/src/main/META-INF/androidx.media_media.version`
- `app/src/main/META-INF/androidx.navigation3_navigation3-runtime.version`
- `app/src/main/META-INF/androidx.navigation3_navigation3-ui.version`
- `app/src/main/META-INF/androidx.navigation_navigation-common.version`
- `app/src/main/META-INF/androidx.navigation_navigation-compose.version`
- `app/src/main/META-INF/androidx.navigation_navigation-runtime.version`
- `app/src/main/META-INF/androidx.navigationevent_navigationevent-compose.version`
- `app/src/main/META-INF/androidx.navigationevent_navigationevent.version`
- `app/src/main/META-INF/androidx.paging_paging-common.version`
- `app/src/main/META-INF/androidx.paging_paging-compose.version`
- `app/src/main/META-INF/androidx.print_print.version`
- `app/src/main/META-INF/androidx.privacysandbox.ads_ads-adservices-java.version`
- `app/src/main/META-INF/androidx.privacysandbox.ads_ads-adservices.version`
- `app/src/main/META-INF/androidx.profileinstaller_profileinstaller.version`
- `app/src/main/META-INF/androidx.recyclerview_recyclerview.version`
- `app/src/main/META-INF/androidx.room_room-ktx.version`
- `app/src/main/META-INF/androidx.room_room-paging.version`
- `app/src/main/META-INF/androidx.room_room-runtime.version`
- `app/src/main/META-INF/androidx.savedstate_savedstate-compose.version`
- `app/src/main/META-INF/androidx.savedstate_savedstate-ktx.version`
- `app/src/main/META-INF/androidx.savedstate_savedstate.version`
- `app/src/main/META-INF/androidx.sqlite_sqlite-framework.version`
- `app/src/main/META-INF/androidx.sqlite_sqlite.version`
- `app/src/main/META-INF/androidx.startup_startup-runtime.version`
- `app/src/main/META-INF/androidx.tracing_tracing-ktx.version`
- `app/src/main/META-INF/androidx.tracing_tracing.version`
- `app/src/main/META-INF/androidx.transition_transition.version`
- `app/src/main/META-INF/androidx.vectordrawable_vectordrawable-animated.version`
- `app/src/main/META-INF/androidx.vectordrawable_vectordrawable.version`
- `app/src/main/META-INF/androidx.versionedparcelable_versionedparcelable.version`
- `app/src/main/META-INF/androidx.viewpager_viewpager.version`
- `app/src/main/META-INF/androidx.webkit_webkit.version`
- `app/src/main/META-INF/androidx.window_window-core.version`
- `app/src/main/META-INF/androidx.window_window.version`
- `app/src/main/META-INF/androidx.work_work-runtime-ktx.version`
- `app/src/main/META-INF/androidx.work_work-runtime.version`
- `app/src/main/META-INF/androidx/annotation/annotation/LICENSE.txt`
- `app/src/main/META-INF/androidx/collection/collection-ktx/LICENSE.txt`
- `app/src/main/META-INF/androidx/collection/collection/LICENSE.txt`
- `app/src/main/META-INF/androidx/constraintlayout/constraintlayout-core/LICENSE.txt`
- `app/src/main/META-INF/androidx/lifecycle/lifecycle-common-java8/LICENSE.txt`
- `app/src/main/META-INF/androidx/lifecycle/lifecycle-common/LICENSE.txt`
- `app/src/main/META-INF/androidx/room/room-common/LICENSE.txt`
- `app/src/main/META-INF/com.google.dagger_dagger-lint-aar.version`
- `app/src/main/META-INF/com.google.dagger_dagger.version`
- `app/src/main/META-INF/com.google.dagger_hilt-android.version`
- `app/src/main/META-INF/com.google.dagger_hilt-core.version`
- `app/src/main/META-INF/com/android/build/gradle/app-metadata.properties`
- `app/src/main/META-INF/com/posthog/posthog-android/verification.properties`
- `app/src/main/META-INF/io/sentry/sentry-android-replay/verification.properties`
- `app/src/main/META-INF/kotlinx_coroutines_android.version`
- `app/src/main/META-INF/kotlinx_coroutines_core.version`
- `app/src/main/META-INF/kotlinx_coroutines_play_services.version`
- `app/src/main/META-INF/kotlinx_coroutines_slf4j.version`
- `app/src/main/META-INF/native-image/io.sentry/sentry/native-image.properties`
- `app/src/main/assets/sentry-debug-meta.properties`
- `app/src/main/assets/sentry-external-modules.txt`

## 5. DETECTED LIBRARIES, NATIVE LIBS & CERTIFICATES
- androidx.activity_activity-compose = 1.12.0
- androidx.activity_activity-ktx = 1.12.0
- androidx.activity_activity = 1.12.0
- androidx.annotation_annotation-experimental = 1.5.1
- androidx.appcompat_appcompat-resources = 1.7.1
- androidx.appcompat_appcompat = 1.7.1
- androidx.arch.core_core-runtime = task ':arch:core:core-runtime:writeVersionFile' property 'version'
- androidx.autofill_autofill = 1.0.0
- androidx.browser_browser = 1.9.0
- androidx.compose.animation_animation-core = 1.10.0
- androidx.compose.animation_animation-graphics = 1.10.0
- androidx.compose.animation_animation = 1.10.0
- androidx.compose.foundation_foundation-layout = 1.10.0
- androidx.compose.foundation_foundation = 1.10.0
- androidx.compose.material3.adaptive_adaptive-layout = 1.3.0-alpha05
- androidx.compose.material3.adaptive_adaptive-navigation = 1.3.0-alpha05
- androidx.compose.material3.adaptive_adaptive-navigation3 = 1.3.0-alpha05
- androidx.compose.material3.adaptive_adaptive = 1.3.0-alpha05
- androidx.compose.material3_material3 = 1.4.0
- androidx.compose.material_material-icons-core = 1.7.8
- androidx.compose.material_material-ripple = 1.9.4
- androidx.compose.material_material = 1.9.4
- androidx.compose.runtime_runtime-annotation = 1.10.0
- androidx.compose.runtime_runtime-retain = 1.10.0
- androidx.compose.runtime_runtime-saveable = 1.10.0
- androidx.compose.runtime_runtime = 1.10.0
- androidx.compose.ui_ui-geometry = 1.10.0
- androidx.compose.ui_ui-graphics = 1.10.0
- androidx.compose.ui_ui-text-google-fonts = 1.10.0
- androidx.compose.ui_ui-text = 1.10.0
- androidx.compose.ui_ui-tooling-preview = 1.10.0
- androidx.compose.ui_ui-unit = 1.10.0
- androidx.compose.ui_ui-util = 1.10.0
- androidx.compose.ui_ui = 1.10.0
- androidx.constraintlayout_constraintlayout-compose = 1.1.0
- androidx.core_core-ktx = 1.17.0
- androidx.core_core-viewtree = 1.0.0
- androidx.core_core = 1.17.0
- androidx.cursoradapter_cursoradapter = 1.0.0
- androidx.customview_customview-poolingcontainer = 1.0.0
- androidx.customview_customview = 1.0.0
- androidx.databinding_viewbinding = 8.9.3
- androidx.documentfile_documentfile = 1.0.0
- androidx.drawerlayout_drawerlayout = 1.0.0
- androidx.dynamicanimation_dynamicanimation = 1.0.0
- androidx.emoji2_emoji2-views-helper = 1.4.0
- androidx.emoji2_emoji2 = 1.4.0
- androidx.exifinterface_exifinterface = 1.4.1
- androidx.fragment_fragment-ktx = 1.6.1
- androidx.fragment_fragment = 1.6.1
- androidx.graphics_graphics-path = 1.0.1
- androidx.hilt_hilt-lifecycle-viewmodel-compose = 1.3.0
- androidx.hilt_hilt-lifecycle-viewmodel = 1.3.0
- androidx.hilt_hilt-navigation-compose = 1.3.0
- androidx.interpolator_interpolator = 1.0.0
- androidx.legacy_legacy-support-core-utils = 1.0.0
- androidx.lifecycle_lifecycle-livedata-core-ktx = 2.10.0
- androidx.lifecycle_lifecycle-livedata-core = 2.10.0
- androidx.lifecycle_lifecycle-livedata = 2.10.0
- androidx.lifecycle_lifecycle-process = 2.10.0
- androidx.lifecycle_lifecycle-runtime-compose = 2.10.0
- androidx.lifecycle_lifecycle-runtime-ktx = 2.10.0
- androidx.lifecycle_lifecycle-runtime = 2.10.0
- androidx.lifecycle_lifecycle-service = 2.10.0
- androidx.lifecycle_lifecycle-viewmodel-compose = 2.10.0
- androidx.lifecycle_lifecycle-viewmodel-ktx = 2.10.0
- androidx.lifecycle_lifecycle-viewmodel-navigation3 = 2.10.0
- androidx.lifecycle_lifecycle-viewmodel-savedstate = 2.10.0
- androidx.lifecycle_lifecycle-viewmodel = 2.10.0
- androidx.loader_loader = 1.0.0
- androidx.localbroadcastmanager_localbroadcastmanager = 1.0.0
- androidx.media_media = 1.7.0
- androidx.navigation3_navigation3-runtime = 1.0.0
- androidx.navigation3_navigation3-ui = 1.0.0
- androidx.navigation_navigation-common = 2.9.0
- androidx.navigation_navigation-compose = 2.9.0
- androidx.navigation_navigation-runtime = 2.9.0
- androidx.navigationevent_navigationevent-compose = 1.0.0
- androidx.navigationevent_navigationevent = 1.0.0
- androidx.paging_paging-common = 3.3.6
- androidx.paging_paging-compose = 3.3.6
- androidx.print_print = 1.0.0
- androidx.privacysandbox.ads_ads-adservices-java = 1.1.0-beta11
- androidx.privacysandbox.ads_ads-adservices = 1.1.0-beta11
- androidx.profileinstaller_profileinstaller = 1.4.1
- androidx.recyclerview_recyclerview = 1.3.0
- androidx.room_room-ktx = 2.7.1
- androidx.room_room-paging = 2.7.1
- androidx.room_room-runtime = 2.7.1
- androidx.savedstate_savedstate-compose = 1.4.0
- androidx.savedstate_savedstate-ktx = 1.4.0
- androidx.savedstate_savedstate = 1.4.0
- androidx.sqlite_sqlite-framework = 2.5.0
- androidx.sqlite_sqlite = 2.5.0
- androidx.startup_startup-runtime = 1.2.0
- androidx.tracing_tracing-ktx = 1.2.0
- androidx.tracing_tracing = 1.2.0
- androidx.transition_transition = 1.6.0
- androidx.vectordrawable_vectordrawable-animated = 1.2.0
- androidx.vectordrawable_vectordrawable = 1.2.0
- androidx.versionedparcelable_versionedparcelable = 1.1.1
- androidx.viewpager_viewpager = 1.0.0
- androidx.webkit_webkit = 1.16.0
- androidx.window_window-core = 1.5.0
- androidx.window_window = 1.5.0
- androidx.work_work-runtime-ktx = 2.10.5
- androidx.work_work-runtime = 2.10.5
- com.google.dagger_dagger-lint-aar = 2.59.2
- com.google.dagger_dagger = 2.59.2
- com.google.dagger_hilt-android = 2.59.2
- com.google.dagger_hilt-core = 2.59.2
- com/android/build/gradle/app-metadata.properties = appMetadataVersion=1.1 | androidGradlePluginVersion=9.1.1
- kotlinx_coroutines_android = 1.10.2
- kotlinx_coroutines_core = 1.10.2
- kotlinx_coroutines_play_services = 1.10.2
- kotlinx_coroutines_slf4j = 1.10.2
- androidx.compose.* (1277 classes)
- com.google.* (780 classes)
- kotlin.reflect.* (603 classes)
- kotlinx.coroutines.* (407 classes)
- io.ktor.* (182 classes)
- androidx.paging.* (110 classes)
- androidx.room.* (85 classes)
- org.chromium.* (65 classes)
- androidx.work.* (62 classes)
- androidx.media3.* (53 classes)
- androidx.lifecycle.* (47 classes)
- kotlinx.serialization.* (31 classes)
- kotlin.jvm.* (29 classes)
- com.squareup.* (26 classes)
- coil.compose.* (25 classes)
- androidx.constraintlayout.* (23 classes)
- kotlin.coroutines.* (23 classes)
- android.support.* (22 classes)
- kotlin.text.* (20 classes)
- androidx.appcompat.* (19 classes)
- kotlin.* (19 classes)
- coil3.network.* (16 classes)
- kotlin.collections.* (16 classes)
- androidx.collection.* (15 classes)
- androidx.window.* (15 classes)
- androidx.core.* (14 classes)
- coil3.compose.* (13 classes)
- androidx.fragment.* (12 classes)
- coil3.intercept.* (11 classes)
- coil.* (10 classes)
- coil.intercept.* (10 classes)
- androidx.media.* (9 classes)
- kotlin.time.* (9 classes)
- org.slf4j.* (9 classes)
- androidx.privacysandbox.* (8 classes)
- coil.decode.* (8 classes)
- kotlin.io.* (8 classes)
- androidx.concurrent.* (7 classes)
- androidx.navigation3.* (7 classes)
- retrofit2.* (7 classes)
- androidx.profileinstaller.* (5 classes)
- androidx.recyclerview.* (5 classes)
- coil3.* (5 classes)
- okhttp3.internal.* (5 classes)
- coil.disk.* (4 classes)
- coil.network.* (4 classes)
- coil.util.* (4 classes)
- coil3.decode.* (4 classes)
- coil3.gif.* (4 classes)
- kotlin.sequences.* (4 classes)
- androidx.sqlite.* (3 classes)
- coil.fetch.* (3 classes)
- kotlin.enums.* (3 classes)
- kotlin.random.* (3 classes)
- okhttp3.* (3 classes)
- androidx.annotation.* (2 classes)
- androidx.graphics.* (2 classes)
- androidx.startup.* (2 classes)
- androidx.versionedparcelable.* (2 classes)
- coil.request.* (2 classes)
- coil.size.* (2 classes)
- coil3.disk.* (2 classes)
- coil3.request.* (2 classes)
- coil3.size.* (2 classes)
- coil3.util.* (2 classes)
- kotlin.ranges.* (2 classes)
- kotlin.uuid.* (2 classes)
- okio.* (2 classes)
- org.jetbrains.* (2 classes)
- android.media.* (1 classes)
- android.text.* (1 classes)
- android.window.* (1 classes)
- androidx.emoji2.* (1 classes)
- androidx.webkit.* (1 classes)
- okhttp3.logging.* (1 classes)
- Cert [PackageManager] CN=Android,OU=Android,O=Google Inc.,L=Mountain View,ST=California,C=US | SHA256withRSA | SHA-256: 0F:0F:93:D2:94:C4:79:CC:D0:DD:CE:1B:AD:23:2A:F5:64:0C:1F:AA:A4:68:61:28:69:C2:20:8D:77:14:C4:32

## 6. URLS, ENDPOINTS, PROMPTS & KEY STRINGS
- `https://api.revenuecat.com/force-server-failure`
- `https://api.revenuecat.com/`
- `https://play.google.com/store/account/subscriptions`
- `https://api-diagnostics.revenuecat.com/`
- `https://api-paywalls.revenuecat.com/`
- `https://a.revenue.cat/`
- `https://api-production.8-lives-cat.io/`
- `https://api.rc-backup.com/`
- `https://`
- `https://10c5f75b382811eb6d270aeedc8a4d53@o4506267787395072.ingest.us.sentry.io/4510613839216640`
- `https://engine.api.dev.gist.build`
- `https://consumer.dev.inapp.customer.io`
- `https://renderer.gist.build/3.0`
- `https://realtime.cloud.dev.gist.build/api/v3/sse`
- `http://engine.api.local.gist.build:82`
- `http://queue.api.local.gist.build:86`
- `https://engine.api.gist.build`
- `https://consumer.inapp.customer.io`
- `https://realtime.inapp.customer.io/api/v3/sse`
- `https://code.gist.build`
- `http://10.0.2.2:8969/stream`
- `http://localhost:8969/stream`
- `https://docs.sentry.io/platforms/android/troubleshooting/mixed-versions`
- `https://docs.sentry.io/platforms/java/troubleshooting/mixed-versions`
- `https://www.revenuecat.com/docs/customer-center-faq`
- `https://assets.pawwalls.com`
- `https://test-web-billing.revenuecat.com?rc_package=`
- `https://revenuecat.com/tos`
- `https://revenuecat.com/privacy`
- `https://assets.pawwalls.com/1172568_1774614615_69db5d9d.webp`
- `https://icons.pawwalls.com/icons`
- `https://assets.pawwalls.com/1172568_1774614837_7df8aa27.webp`
- `https://example.com`
- `https://preview`
- `https://assets.pawwalls.com/icon.jpg`
- `https://play.google.com/store/account/subscriptions?sku=`
- `https://www.revenuecat.com/docs/tools/paywalls`
- `https://www.revenuecat.com/docs/offerings/overview`
- `https://www.revenuecat.com/docs/offerings/products-overview`
- `https://www.revenuecat.com/docs/tools/paywalls/creating-paywalls/variables`
- `http://schemas.android.com/apk/res/android`
- `http://schemas.android.com/apk/res-auto`
- `content://`
- `content://com.facebook.katana.provider.InstallReferrerProvider/`
- `content://com.facebook.lite.provider.InstallReferrerProvider/`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.huawei.appmarket.commondata/item/5`
- `content://com.instagram.contentprovider.InstallReferrerProvider/`
- `content://com.samsung.android.mapsagent.providers.apptracking/info`
- `forwardError(Lcom/android/billingclient/api/BillingResult;)V`
- `google_app_measurement.db`
- `google_app_measurement_local.db`
- `http://ns.adobe.com/xap/1.0/`
- `http://ns.adobe.com/xap/1.0/��`
- `http://www.w3.org/ns/ttml#parameter`
- `https://%sadrevenue.%s/api/v2/generic/v6.17.6/android?app_id=`
- `https://%sapp.%s`
- `https://%sars.%s/api/v2/android/validate_subscription?app_id=`
- `https://%sars.%s/api/v2/android/validate_subscription_v2?app_id=`
- `https://%sattr.%s/api/v`
- `https://%scdn-%ssettings.%s/android/v1/%s/settings`
- `https://%scdn-%stestsettings.%s/android/v1/%s/settings`
- `https://%sconversions.%s/api/v`
- `https://%sdlsdk.%s/v1.0/android/`
- `https://%sgcdsdk.%s/install_data/v5.0/`
- `https://%simpression.%s`
- `https://%sinapps.%s/api/v`
- `https://%slaunches.%s/api/v`
- `https://%smonitorsdk.%s/api/remote-debug/v2.0?app_id=`
- `https://%smonitorsdk.%s/remote-debug/exception-manager`
- `https://%sonelink.%s/shortlink-sdk/v2`
- `https://%spia.%s/api/v1.0/pia-android-event?app_id=`
- `https://%sregister.%s/api/v`
- `https://%ssdk-services.%s/validate-android-signature`
- `https://%svalidate-and-log.%s/api/v4.0/android/one_time_purchase/validateAndLog?app_id=`
- `https://%svalidate-and-log.%s/api/v4.0/android/subscription/validateAndLog?app_id=`
- `https://%svalidate.%s/api/v`
- `https://%sviap.%s/api/v1/android/validate_purchase?app_id=`
- `https://%sviap.%s/api/v1/android/validate_purchase_v2?app_id=`
- `https://aomedia.org/emsg/ID3`
- `https://api.wisprflow.ai`
- `https://app-measurement.com/a`
- `https://app-measurement.com/s/d`
- `https://developer.apple.com/streaming/emsg-id3`
- `https://dodjkfqhwrzqjwkfnthl.supabase.co`
- `https://eu-assets.i.posthog.com`
- `https://eu.i.posthog.com`
- `https://firebaseinstallations.googleapis.com/v1/`
- `https://github.com/google/gson/blob/main/Troubleshooting.md#`
- `https://google.com/search?`
- `https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps`
- `https://privacy-sandbox.appsflyersdk.com/api/trigger`
- `https://us-assets.i.posthog.com`
- `https://us.i.posthog.com`
- `https://www.google.com`
- `https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=`
- `rc_secure_backup.json`
- `rc_secure_no_backup.json`
- `remote_config.json`
- `api/v1/access`
- `api/v1/analytics-registry/change-sets/{change_set_id}/mark-implemented`
- `api/v1/analytics-registry/events`
- `api/v1/analytics-registry/global-properties`
- `api/v1/analytics-registry/publish`
- `api/v1/analytics-registry/publish/preview`
- `api/v1/analytics/track`
- `api/v1/analytics/user-metadata`
- `api/v1/analytics/user-metadata/query`
- `api/v1/attribution/paywall-viewed`
- `api/v1/auth/sessions/migrate`
- `api/v1/automations/actions/gmail/send`
- `api/v1/automations/add-calendar`
- `api/v1/automations/send-email`
- `api/v1/automations/sync`
- `api/v1/calendar/events/batch`
- `api/v1/calendar/events/{external_id}/notetaker-controls`
- `api/v1/calendar/events/{external_id}/notetaker-policy`
- `api/v1/calendar/events/{external_id}/preread`
- `api/v1/calendar/notetaker-notices`
- `api/v1/calendar/notetaker-policy/sync`
- `api/v1/calendar/preread/feedback`
- `api/v1/calendar/prereads/agentic_sync`
- `api/v1/calendar/resync`
- `api/v1/calendar/sync`
- `api/v1/connectors`
- `api/v1/connectors/authorization-attempts`
- `api/v1/connectors/authorization-attempts/{attempt_id}`
- `api/v1/connectors/connect`
- `api/v1/connectors/connection/{connection_id}/status`
- `api/v1/connectors/connections`
- `api/v1/connectors/connections/{slot_id}/reconnect`
- `api/v1/connectors/disconnect`
- `api/v1/connectors/list_calendar_events`
- `api/v1/connectors/raw_connect`
- `api/v1/contacts`
- `api/v1/contacts/batch`
- `api/v1/contacts/search`
- `api/v1/contacts/{contact_id}`
- `api/v1/context`
- `api/v1/cost-centers/{cost_center_id}`
- `api/v1/cost-centers/{cost_center_id}/billing`
- `api/v1/cost-centers/{cost_center_id}/break-away-preview`
- `api/v1/cost-centers/{cost_center_id}/seat-changes`
- `api/v1/cost-centers/{cost_center_id}/self-serve-checkout`
- `api/v1/cost-centers/{cost_center_id}/teams`
- `api/v1/dash/api`
- `api/v1/dash/chrome_extension/client_key`
- `api/v1/dash/client_api`
- `api/v1/dash/generate_access_token`
- `api/v1/dash/revoke_token`
- `api/v1/dash/warmup_dash`
- `api/v1/dash/webflow_demo/generate_token`
- `api/v1/data-export`
- `api/v1/data-export/cancel`
- `api/v1/data-export/download`
- `api/v1/dictionary/admin/shared`
- `api/v1/dictionary/admin/shared/{word_id}/approve`
- `api/v1/dictionary/admin/shared/{word_id}/reject`
- `api/v1/dictionary/personal`
- `api/v1/dictionary/shared`
- `api/v1/dictionary/team`
- `api/v1/dictionary/team/bulk`
- `api/v1/dictionary/team/update`
- `api/v1/dictionary/team/{word_id}`
- `api/v1/enterprise`
- `api/v1/enterprise/api-keys/widget-token`
- `api/v1/enterprise/audit-log-streaming/retention`
- `api/v1/enterprise/audit-log-streaming/setup`
- `api/v1/enterprise/audit-log-streaming/status`
- `api/v1/enterprise/audit-logs`
- `api/v1/enterprise/audit-logs/workos`
- `api/v1/enterprise/audit-logs/workos/portal-link`
- `api/v1/enterprise/check-eligibility`
- `api/v1/enterprise/consent/confirm`
- `api/v1/enterprise/consent/notice/claim`
- `api/v1/enterprise/consent/notice/confirm`
- `api/v1/enterprise/consent/notice/release`
- `api/v1/enterprise/contact-admin`
- `api/v1/enterprise/create`
- `api/v1/enterprise/domain-info`
- `api/v1/enterprise/domain-status`
- `api/v1/enterprise/domains/verifications`
- `api/v1/enterprise/domains/{domain_id}/capture-policy`
- `api/v1/enterprise/domains/{domain_id}/check-verification`
- `api/v1/enterprise/domains/{domain_id}/initiate-verification`
- `api/v1/enterprise/hipaa-baa`
- `api/v1/enterprise/insights/desktop-apps`
- `api/v1/enterprise/insights/filter-options`
- `api/v1/enterprise/insights/filter-options/users`
- `api/v1/enterprise/insights/impact`
- `api/v1/enterprise/insights/team-members`
- `api/v1/enterprise/insights/words-dictated`
- `api/v1/enterprise/insights/words-dictated/export`
- `api/v1/enterprise/invitations`
- `api/v1/enterprise/invitations/accept`
- `api/v1/enterprise/invitations/bulk`
- `api/v1/enterprise/invitations/bulk/support`
- `api/v1/enterprise/invitations/my`
- `api/v1/enterprise/invitations/resend`
- `api/v1/enterprise/invitations/{email}`
- `api/v1/enterprise/invitations/{email}/support`
- `api/v1/enterprise/invite-link`
- `api/v1/enterprise/invite-link/accept`
- `api/v1/enterprise/join-requests`
- `api/v1/enterprise/join-requests/accept`
- `api/v1/enterprise/join-requests/bulk-accept`
- `api/v1/enterprise/join-requests/delete`
- `api/v1/enterprise/join-requests/my`
- `api/v1/enterprise/members`
- `api/v1/enterprise/members/count`
- `api/v1/enterprise/members/table`
- `api/v1/enterprise/members/{user_id}`
- `api/v1/enterprise/members/{user_id}/notetaker-data-erasure`
- `api/v1/enterprise/members/{user_id}/support`
- `api/v1/enterprise/my-current-ip`
- `api/v1/enterprise/my-seat-info`
- `api/v1/enterprise/next-invoice`
- `api/v1/enterprise/notetaker/early-access`
- `api/v1/enterprise/notification-preferences`
- `api/v1/enterprise/rejoin`
- `api/v1/enterprise/scim`
- `api/v1/enterprise/seat-requests`
- `api/v1/enterprise/seat-requests/me`
- `api/v1/enterprise/seat-requests/{request_id}/dismiss`
- `api/v1/enterprise/self-invite`
- `api/v1/enterprise/settings`
- `api/v1/enterprise/sso`
- `api/v1/enterprise/sso/connect`
- `api/v1/enterprise/workos/webhook`
- `api/v1/enterprise/{enterprise_id}/cost-centers`
- `api/v1/enterprise/{enterprise_id}/teams`
- `api/v1/entitlements`
- `api/v1/flow_lens/upload`
- `api/v1/folders`
- `api/v1/folders/grant-targets`
- `api/v1/folders/meeting-rule-domain`
- `api/v1/folders/meeting-rules`
- `api/v1/folders/{folder_id}`
- `api/v1/folders/{folder_id}/grants`
- `api/v1/folders/{folder_id}/grants/{grant_id}`
- `api/v1/folders/{folder_id}/meeting-rules`
- `api/v1/folders/{folder_id}/meeting-rules/domain`
- `api/v1/folders/{folder_id}/meeting-rules/series`
- `api/v1/folders/{folder_id}/meetings`
- `api/v1/folders/{folder_id}/meetings/{meeting_id}`
- `api/v1/folders/{folder_id}/members`
- `api/v1/folders/{folder_id}/members/leave`
- `api/v1/folders/{folder_id}/members/{user_id}`
- `api/v1/incidents/status`
- `api/v1/insights`
- `api/v1/insights/desktop-corrections-backfill`
- `api/v1/insights/heatmap`
- `api/v1/instruct_history/upload`
- `api/v1/internal/add-enterprise-domain`
- `api/v1/internal/billing-configs`
- `api/v1/internal/billing-configs/create`
- `api/v1/internal/billing-configs/{config_id}`
- `api/v1/internal/billing-ops/commit`
- `api/v1/internal/billing-ops/cost-centers/{enterprise_id}`
- `api/v1/internal/billing-ops/invoices/{cost_center_id}`
- `api/v1/internal/billing-ops/operations`
- `api/v1/internal/billing-ops/preview`
- `api/v1/internal/blocked-domains`
- `api/v1/internal/blocked-domains/create`
- `api/v1/internal/blocked-domains/{blocked_domain_id}`
- `api/v1/internal/cost-centers/preview-provision`
- `api/v1/internal/cost-centers/provision`
- `api/v1/internal/domains/{domain_id}/check-verification`
- `api/v1/internal/domains/{domain_id}/initiate-verification`
- `api/v1/internal/domains/{domain_id}/verification-status`
- `api/v1/internal/enterprise/{enterprise_id}`
- `api/v1/internal/enterprises`
- `api/v1/internal/enterprises/create`
- `api/v1/internal/enterprises/create-pilot`
- `api/v1/internal/enterprises/create-sales-led`
- `api/v1/internal/enterprises/create-sales-led-custom-billing`
- `api/v1/internal/enterprises/pilots`
- `api/v1/internal/enterprises/sync-all-directory-users`
- `api/v1/internal/enterprises/{enterprise_id}/disband`
- `api/v1/internal/enterprises/{enterprise_id}/domains/{domain_id}/toggle-deleted`
- `api/v1/internal/enterprises/{enterprise_id}/gates`
- `api/v1/internal/enterprises/{enterprise_id}/members`
- `api/v1/internal/enterprises/{enterprise_id}/members/remove`
- `api/v1/internal/enterprises/{enterprise_id}/members/remove/upload`
- `api/v1/internal/enterprises/{enterprise_id}/members/superadmin`
- `api/v1/internal/enterprises/{enterprise_id}/members/update-role`
- `api/v1/internal/enterprises/{enterprise_id}/members/update-role-bulk`
- `api/v1/internal/enterprises/{enterprise_id}/members/upload`
- `api/v1/internal/enterprises/{enterprise_id}/name`
- `api/v1/internal/enterprises/{enterprise_id}/notetaker-entitlements`
- `api/v1/internal/enterprises/{enterprise_id}/pending-invoice`
- `api/v1/internal/enterprises/{enterprise_id}/preserve-seats`
- `api/v1/internal/enterprises/{enterprise_id}/public-api-access`
- `api/v1/internal/enterprises/{enterprise_id}/reactivate-pilot`
- `api/v1/internal/enterprises/{enterprise_id}/revoke-sales-owned-access`
- `api/v1/internal/enterprises/{enterprise_id}/send-invoice`
- `api/v1/internal/enterprises/{enterprise_id}/settings`
- `api/v1/internal/enterprises/{enterprise_id}/sync-directory-users`
- `api/v1/internal/enterprises/{enterprise_id}/sync-directory-users/preview`
- `api/v1/internal/enterprises/{enterprise_id}/sync-workos`
- `api/v1/internal/enterprises/{enterprise_id}/update-pilot-end`
- `api/v1/internal/enterprises/{enterprise_id}/workos-directory-id`
- `api/v1/internal/enterprises/{enterprise_id}/workos-directory-status`
- `api/v1/internal/extensions/bundle`
- `api/v1/internal/marketing/flow-state/generate`
- `api/v1/internal/marketing/flow-state/generate-send`
- `api/v1/internal/marketing/flow-state/jobs/{job_id}`
- `api/v1/internal/marketing/flow-state/months/{reporting_month}`
- `api/v1/internal/marketing/flow-state/preview`
- `api/v1/internal/marketing/flow-state/send`
- `api/v1/internal/marketing/weekly-stats/batch/run`
- `api/v1/internal/marketing/weekly-stats/batch/runs/latest`
- `api/v1/internal/marketing/weekly-stats/batch/runs/{run_id}`
- `api/v1/internal/marketing/weekly-stats/batch/trigger-requests/{request_id}`
- `api/v1/internal/marketing/weekly-stats/generate`
- `api/v1/internal/marketing/weekly-stats/preview`
- `api/v1/internal/marketing/weekly-stats/send-test`
- `api/v1/internal/meeting-reports/observability`
- `api/v1/internal/meeting-reports/observability/cohorts`
- `api/v1/internal/meeting-reports/observability/groups`
- `api/v1/internal/meeting-reports/observability/reports`
- `api/v1/internal/meeting-speaker-labels/observability`
- `api/v1/internal/meeting-speaker-labels/observability/cohorts`
- `api/v1/internal/meeting-speaker-labels/observability/meetings`
- `api/v1/internal/meeting-speaker-labels/observability/trend`
- `api/v1/internal/meeting-speaker-labels/summary-chips`
- `api/v1/internal/meeting-speaker-labels/summary-chips/cohorts`
- `api/v1/internal/meeting-speaker-labels/summary-chips/trend`
- `api/v1/internal/meeting-summary-feedback`
- `api/v1/internal/meeting-summary-feedback/stats`
- `api/v1/internal/meeting-summary-feedback/{feedback_id}`
- `api/v1/internal/meeting-summary-feedback/{feedback_id}/audio-url`
- `api/v1/internal/meetings/attribution/ground-truth/leaderboard`
- `api/v1/internal/meetings/attribution/relabeler/inventory`
- `api/v1/internal/meetings/attribution/turn-preference/results`
- `api/v1/internal/meetings/{meeting_id}/attribution/audio-url`
- `api/v1/internal/meetings/{meeting_id}/attribution/ground-truth`
- `api/v1/internal/meetings/{meeting_id}/attribution/ground-truth/finalize`
- `api/v1/internal/meetings/{meeting_id}/attribution/ground-truth/raw`
- `api/v1/internal/meetings/{meeting_id}/attribution/gt-keywords`
- `api/v1/internal/meetings/{meeting_id}/attribution/gt-prefill`
- `api/v1/internal/meetings/{meeting_id}/attribution/gt/export`
- `api/v1/internal/meetings/{meeting_id}/attribution/jobs`
- `api/v1/internal/meetings/{meeting_id}/attribution/jobs/{source_job_id}/rerun`
- `api/v1/internal/meetings/{meeting_id}/attribution/live`
- `api/v1/internal/meetings/{meeting_id}/attribution/live-speaker-replay`
- `api/v1/internal/meetings/{meeting_id}/attribution/live-timing`
- `api/v1/internal/meetings/{meeting_id}/attribution/live-timing/run`
- `api/v1/internal/meetings/{meeting_id}/attribution/provider-artifacts`
- `api/v1/internal/meetings/{meeting_id}/attribution/refined`
- `api/v1/internal/meetings/{meeting_id}/attribution/refined-raw`
- `api/v1/internal/meetings/{meeting_id}/attribution/relabeler`
- `api/v1/internal/meetings/{meeting_id}/attribution/relabeler/replay`
- `api/v1/internal/meetings/{meeting_id}/attribution/shipped`
- `api/v1/internal/meetings/{meeting_id}/attribution/speaker-consensus/preview`
- `api/v1/internal/meetings/{meeting_id}/attribution/speaker-map`
- `api/v1/internal/meetings/{meeting_id}/attribution/speaker-observations`
- `api/v1/internal/meetings/{meeting_id}/attribution/turn-preference`
- `api/v1/internal/memory/list`
- `api/v1/internal/memory/search`
- `api/v1/internal/preread-feedback`
- `api/v1/internal/preread-feedback/rating-stats`
- `api/v1/internal/preread-feedback/stats`
- `api/v1/internal/preread-feedback/{feedback_id}`
- `api/v1/internal/promo/campaigns`
- `api/v1/internal/promo/campaigns/{campaign_id}`
- `api/v1/internal/promo/campaigns/{campaign_id}/codes`
- `api/v1/internal/promo/campaigns/{campaign_id}/codes/export`
- `api/v1/internal/promo/codes/{code_id}`
- `api/v1/internal/promo/redemptions`
- `api/v1/internal/public-domains`
- `api/v1/internal/referral/apply`
- `api/v1/internal/summary-quality/stats`
- `api/v1/internal/university-domains`
- `api/v1/internal/users/lookup`
- `api/v1/internal/users/stripe-customer-id`
- `api/v1/internal/users/trial-end`
- `api/v1/internal/users/trial-end/bulk`
- `api/v1/keyboard_telemetry/ingest`
- `api/v1/learned-preferences`
- `api/v1/learned-preferences/generate`
- `api/v1/learned-preferences/prompt`
- `api/v1/linkedin/connect`
- `api/v1/linkedin/disconnect`
- `api/v1/linkedin/status`
- `api/v1/me/active-cost-center`
- `api/v1/meeting-import/fireflies/catalog`
- `api/v1/meeting-import/fireflies/connect`
- `api/v1/meeting-import/fireflies/connection`
- `api/v1/meeting-import/fireflies/disconnect`
- `api/v1/meeting-import/fireflies/runs`
- `api/v1/meeting-import/fireflies/runs/{run_id}`
- `api/v1/meeting-import/fireflies/runs/{run_id}/cancel`
- `api/v1/meeting-import/zoom/catalog`
- `api/v1/meeting-import/zoom/connect`
- `api/v1/meeting-import/zoom/connection`
- `api/v1/meeting-import/zoom/disconnect`
- `api/v1/meeting-import/zoom/runs`
- `api/v1/meeting-import/zoom/runs/{run_id}`
- `api/v1/meeting-import/zoom/runs/{run_id}/cancel`
- `api/v1/meetings/shared`
- `api/v1/meetings/shared/batch`
- `api/v1/meetings/shared/{slug}`
- `api/v1/meetings/shared/{slug}/share`
- `api/v1/meetings/shared/{slug}/transcript`
- `api/v1/meetings/sync`
- `api/v1/meetings/weekly-quota`
- `api/v1/meetings/{meeting_id}`
- `api/v1/meetings/{meeting_id}/candidate-summary`
- `api/v1/meetings/{meeting_id}/folder-suggestion`
- `api/v1/meetings/{meeting_id}/live-transcript/upload-url`
- `api/v1/meetings/{meeting_id}/participants`
- `api/v1/meetings/{meeting_id}/people`
- `api/v1/meetings/{meeting_id}/quick-summary`
- `api/v1/meetings/{meeting_id}/recording-state`
- `api/v1/meetings/{meeting_id}/refined-transcript`
- `api/v1/meetings/{meeting_id}/share`
- `api/v1/meetings/{meeting_id}/share/recipients`
- `api/v1/meetings/{meeting_id}/share/recipients/{email}`
- `api/v1/meetings/{meeting_id}/speaker-contact`
- `api/v1/meetings/{meeting_id}/speaker-observations/upload-url`
- `api/v1/meetings/{meeting_id}/status`
- `api/v1/meetings/{meeting_id}/summary-feedback`
- `api/v1/meetings/{meeting_id}/summary-feedback/{feedback_id}`
- `api/v1/meetings/{meeting_id}/transcript-corrections`
- `api/v1/meetings/{meeting_id}/transcript-speakers`
- `api/v1/meetings/{meeting_id}/transcript-speakers/split`
- `api/v1/meetings/{meeting_id}/upload-url`
- `api/v1/memory/context`
- `api/v1/memory/health`
- `api/v1/memory/ingest`
- `api/v1/memory/list`
- `api/v1/memory/search`
- `api/v1/notes/sync`
- `api/v1/notetaker-chats`
- `api/v1/notetaker-chats/upload`
- `api/v1/notetaker-chats/{chat_id}`
- `api/v1/notetaker-chats/{chat_id}/messages`
- `api/v1/notification`
- `api/v1/notification/archive`
- `api/v1/notification/archive_all`
- `api/v1/notification/create`
- `api/v1/notification/internal/announce`
- `api/v1/notification/internal/create`
- `api/v1/notification/internal/{notification_id}`
- `api/v1/notification/send-ios`
- `api/v1/payment/cancel`
- `api/v1/payment/create-bank-transfer-invoice`
- `api/v1/payment/create-checkout-session`
- `api/v1/payment/create-promotion-code`
- `api/v1/payment/create_enterprise_checkout_session`
- `api/v1/payment/currency/by-country-code`
- `api/v1/payment/customer-portal`
- `api/v1/payment/enterprise-portal`
- `api/v1/payment/enterprise/switch-plan`
- `api/v1/payment/error`
- `api/v1/payment/metadata-webhook`
- `api/v1/payment/migrate-subscription`
- `api/v1/payment/pricing/by-currency`
- `api/v1/payment/pricing/by-ip`
- `api/v1/payment/revenuecat/webhook`
- `api/v1/payment/subscription`
- `api/v1/payment/subscription-watch/start`
- `api/v1/payment/subscription-watch/stream`
- `api/v1/payment/success`
- `api/v1/payment/support/switch-plan`
- `api/v1/payment/switch-plan`
- `api/v1/payment/webhook`
- `api/v1/platform/organizations`
- `api/v1/platform/organizations/{organization_id}`
- `api/v1/platform/organizations/{organization_id}/api_keys`
- `api/v1/platform/organizations/{organization_id}/api_keys/{api_key_id}`
- `api/v1/platform/organizations/{organization_id}/billing/credits`
- `api/v1/platform/organizations/{organization_id}/billing/invoice/current`
- `api/v1/platform/organizations/{organization_id}/billing/usage`
- `api/v1/platform/organizations/{organization_id}/invitations`
- `api/v1/platform/organizations/{organization_id}/invitations/{email}`
- `api/v1/platform/organizations/{organization_id}/playground`
- `api/v1/platform/organizations/{organization_id}/users`
- `api/v1/platform/organizations/{organization_id}/users/{email}`
- `api/v1/polish/upload`
- `api/v1/promos/android_waitlist/phone_number`
- `api/v1/promos/android_waitlist/verify_social_share`
- `api/v1/promos/android_waitlist_rank`
- `api/v1/promos/campaign/apply`
- `api/v1/promos/campaign/pending`
- `api/v1/promos/campaign/validate`
- `api/v1/referral/`
- `api/v1/referral/apply`
- `api/v1/referral/credits`
- `api/v1/referral/download-link`
- `api/v1/referral/refer`
- `api/v1/referral/regenerate`
- `api/v1/referral/self-refer`
- `api/v1/referral/student-challenge/leaderboard`
- `api/v1/referral/{user_id}`
- `api/v1/rooms/{room_id}`
- `api/v1/sandbox-user/create-and-signin`
- `api/v1/sandbox-user/destroy`
- `api/v1/skills`
- `api/v1/skills/{skill_id}`
- `api/v1/skills/{skill_id}/share`
- `api/v1/sms/handle-incoming-sms`
- `api/v1/sms/user-sms`
- `api/v1/support/account-deletions/lookup`
- `api/v1/support/account-deletions/{request_id}`
- `api/v1/support/account-deletions/{request_id}/retry`
- `api/v1/support/attio-sync`
- `api/v1/support/cancel-subscription`
- `api/v1/support/feedback`
- `api/v1/support/image-feedback`
- `api/v1/support/instruct-feedback`
- `api/v1/support/nps/feedback`
- `api/v1/support/nps/score`
- `api/v1/support/pre-login-feedback`
- `api/v1/support/pylon-feedback`
- `api/v1/support/slack/{platform}`
- `api/v1/support/sync-individual-mobile-subscription`
- `api/v1/support/sync-individual-stripe-subscription`
- `api/v1/support/update-pylon-account`
- `api/v1/support/update-pylon-enterprise-account`
- `api/v1/support/usage-data-erasure`
- `api/v1/support/usage-data-erasure/self`
- `api/v1/support/users`
- `api/v1/support/users/deletion/{request_id}`
- `api/v1/support/users/{email}`
- `api/v1/support/validate-user`
- `api/v1/sync/check`
- `api/v1/sync/ws/admin/test-publish`
- `api/v1/sync/ws/client-schema`
- `api/v1/sync/ws/meeting/nudge-schema`
- `api/v1/sync/ws/schema`
- `api/v1/teams/{team_id}`
- `api/v1/teams/{team_id}/cost-center`
- `api/v1/teams/{team_id}/join`
- `api/v1/teams/{team_id}/members`
- `api/v1/todos/sync`
- `api/v1/tracking/events`
- `api/v1/transform/apply`
- `api/v1/transform/apply/dynamic`
- `api/v1/transform/apply/dynamic/stream`
- `api/v1/transform/apply/stream`
- `api/v1/transform/apply/suggestion`
- `api/v1/transform/apply/suggestion/stream`
- `api/v1/transform/suggestions`
- `api/v1/transform/transforms-voice-prompts`
- `api/v1/typing-test/leaderboard`
- `api/v1/typing-test/passage`
- `api/v1/typing-test/submit-score`
- `api/v1/unread-shares`
- `api/v1/unread-shares/announced`
- `api/v1/unread-shares/read`
- `api/v1/user/appsflyer-id`
- `api/v1/user/claim_trial_extension`
- `api/v1/user/dictionary`
- `api/v1/user/dictionary/{word_id}`
- `api/v1/user/export_data`
- `api/v1/user/hipaa-baa`
- `api/v1/user/mcp_connection`
- `api/v1/user/onboarding-answers`
- `api/v1/user/onboarding_complete`
- `api/v1/user/preferences`
- `api/v1/user/profile`
- `api/v1/user/register_device`
- `api/v1/user/registered_devices`
- `api/v1/user/student_status`
- `api/v1/user/trial_status`
- `api/v1/user/update_student_status`
- `api/v1/user/user-id`
- `api/v1/user/user_stats`
- `api/v1/user_context`
- `api/v1/user_voice_preferences`
- `api/v1/user_voice_preferences/upload`
- `api/v1/voice-actions/realtime/client-schema`
- `api/v1/voice-actions/realtime/schema`
- `api/v1/weekly-word-limits/enroll`
- `api/v1/wispr-memory/artifacts`
- `api/v1/wispr-memory/blame`
- `api/v1/wispr-memory/checkout`
- `api/v1/wispr-memory/commits`
- `api/v1/wispr-memory/debug/curator`
- `api/v1/wispr-memory/debug/dreamer`
- `api/v1/wispr-memory/debug/reset`
- `api/v1/wispr-memory/debug/sources/{source}`
- `api/v1/wispr-memory/events`
- `api/v1/wispr-memory/events/{event_id}/explain`
- `api/v1/wispr-memory/file`
- `api/v1/wispr-memory/grep`
- `api/v1/wispr-memory/onboarding`
- `api/v1/wispr-memory/onboarding/start`
- `api/v1/wispr-memory/runs`
- `api/v1/wispr-memory/runs/{run_id}`
- `api/v1/wispr-memory/runs/{run_id}/diff`
- `api/v1/wispr-memory/search`
- `api/v1/wispr-memory/tree`
- `api/v1/wispr-memory/versions`
- `api/v1/wispr-memory/versions/{version}`
- `http://localhost`
- `https://api.workos.com`
- `https://api.workos.com/`
- `https://auth-api.wisprflow.com`
- `https://auth-api.wisprflow.com/`
- `trace.json`
- `/api/v1/logs/message/{messageId}`
- `/api/v1/logs/queue/{queueId}`
- `/api/v1/messages/{queueId}`
- `/api/v4/users`
- `You may not unsubscribe from a store listener while the reducer
is executing. See 
https://www.reduxkotlin.org/api/store#subscribelistener-storesubscriber
for more details.`
- `breadcrumbs.json`
- `content://media/external/images/media/1`
- `contexts.json`
- `dist.json`
- `environment.json`
- `exoplayer_internal.db`
- `extras.json`
- `fingerprint.json`
- `http://`
- `http://crbug.com/483041824 Replaced by onResult.`
- `https://customer-ccg1kh0vweuwc0m4.cloudflarestream.com/3f5399eea4931682b0cbe1f1cfee49d6/manifest/video.m3u8`
- `https://customer-ccg1kh0vweuwc0m4.cloudflarestream.com/5fba2129b14abb8efa37d3fe80c7e802/manifest/video.m3u8`
- `https://customer-ccg1kh0vweuwc0m4.cloudflarestream.com/bd64b7c8fe4178decc18e9acd5d35e45/manifest/video.m3u8`
- `https://docs.wisprflow.ai/articles/8858845757-setup-wispr-flow-on-android-android-settings`
- `https://inference-info.wisprflow.com/dictation_url.txt`
- `https://play.google.com/store/account/subscriptions?`
- `https://play.google.com/store/apps/details?id=com.wispr.flowapp`
- `https://wisprflow.ai/privacy-policy`
- `https://wisprflow.ai/talk-to-sales`
- `https://wisprflow.ai/teams`
- `https://wisprflow.ai/terms-of-service`
- `https://www.linkedin.com/in/me/`
- `inventory.json`
- `level.json`
- `previous_session.json`
- `proguard-uuid.json`
- `release.json`
- `replay-error-sample-rate.json`
- `replay.json`
- `request.json`
- `sdk-version.json`
- `session.json`
- `tags.json`
- `transaction.json`
- `transcribe(Lflow_api/v1/RequestOuterClass$Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;`
- `user.json`
- `view-hierarchy.json`
- "Check that Google Play is enabled on your device and that you're using an up-to-date version before opening the app. If the problem persists try reinstalling the app."
- "Couldn't show the error dialog."
- "Paywall intent unexpectedly cancelled."
- "Paywall intent is not provided."
- "Failed to gracefully clear task="
- "Couldn't process license activity correctly."
- "Connecting to the background licensing service..."
- "Connecting to the main licensing service..."
- "Could not bind with the licensing service:"
- "Not allowed to bind with the licensing service:"
- "Cannot check license with null context."
- "Skipping license check in isolated process."
- "Request to licensing service sent."
- "Sending request to licensing service..."
- "Licensing service could not process request."
- "Error when calling licensing service."
- "Licensing service process died."
- "Background licensing service does not support full license check."
- "Skipping trial status check in isolated process."
- "Error while checking license:"
- "Error when getting interface descriptor."
- "Error while reporting license check:"
- "Retry #%d. License check failed with error '%s'. Next try in %ds..."
- "Retry limit reached for:"
- "Repeated license check is rescheduled."
- "Local install check bypassed due to old SDK version."
- "Local install check bypassed due to package manager not found."
- "Local install check bypassed due to install source info not found."
- "Local install check failed due to wrong installer."
- "Local install check passed due to system app."
- "Local install check bypassed due to app package info not found."
- "Could not obtain package info for local installer check."
- "License check succeeded."
- "Unexpected response code %d received."
- "Request package name invalid."
- "Repeated license check is scheduled in %d ms..."
- "Cannot trigger trial end with null context."
- "Skipping trial end in isolated process."
- "Trial end trigger throttled. Ignoring request (sent %d ms ago)."
- "Trial end event triggered; initiating full license check."
- "Connected to the licensing service."
- "Ignoring service disconnection in REPEATED_CHECK_REQUIRED state."
- "Unexpectedly disconnected from the licensing service."
- "Licensing service unexpectedly disconnected."
- "Request to licensing reporting service sent."
- "Sending request to license reporting service..."
- "Error sending request to license reporting service."
- "Failed to unbind from licensing service."
- "GetType is not supported"
- "Could not create key specification from the public key"
- "Could not decode public key"
- "%s algorithm not found on device"
- "Invalid repeated check payload"
- "Package name doesn't match."
- "Response must be signed with RS256 algorithm."
- "Signature verification failed."
- "Could not base64 decode returned signature"
- "Could not parse returned signature."
- "Could not sign data with the public key"
- "Could not find %s algorithm on the device"
- "Time to retry must be positive."
- "Duration to retry must be positive."
- "Context must not be null."
- "Using a Test Store API key.\nThe Test Store is for development only. Never use a Test Store API key in production. Our SDK will crash if using it in production. Test Store purchases are simulated, do not use Google Play or Amazon store, and generate no revenue. Apps submitted with a Test Store API key will be rejected during App Review."
- "The specified API Key is not recognized.\nEnsure that you are using the public app-specific API key, which should look like 'goog_1a2b3c4d5e6f7h', 'amzn_1a2b3c4d5e6f7h', or 'galx_1a2b3c4d5e6f7h'.\nSee https://rev.cat/auth for more details."
- "Looks like you're using a legacy API key.\nThis is still supported, but it's recommended to migrate to using platform-specific API key, which should look like 'goog_1a2b3c4d5e6f7h', 'amzn_1a2b3c4d5e6f7h', or 'galx_1a2b3c4d5e6f7h'.\nSee https://rev.cat/auth for more details."
- "Looks like you're using an Amazon API key but have configured the SDK for the Galaxy Store.\nEither use a Galaxy Store API key which should look like 'galx_1a2b3c4d5e6f7h' or configure the SDK to use Amazon.\nSee https://rev.cat/auth for more details."
- "Looks like you're using a Galaxy Store API key but have configured the SDK for the Amazon App Store.\nEither use an Amazon API key which should look like 'amzn_1a2b3c4d5e6f7h' or configure the SDK to use the Galaxy Store.\nSee https://rev.cat/auth for more details."
- "Looks like you're using a Google API key but have configured the SDK for the Galaxy Store.\nEither use a Galaxy Store API key which should look like 'galx_1a2b3c4d5e6f7h' or configure the SDK to use the Play Store.\nSee https://rev.cat/auth for more details."
- "Looks like you're using a Galaxy Store API key but have configured the SDK for the Google Play Store.\nEither use a Google API key which should look like 'goog_1a2b3c4d5e6f7h' or configure the SDK to use the Galaxy Store.\nSee https://rev.cat/auth for more details."
- "Looks like you're using a Google API key but have configured the SDK for the Amazon app store.\nEither use an Amazon API key which should look like 'amzn_1a2b3c4d5e6f7h' or configure the SDK to use Google.\nSee https://rev.cat/auth for more details."
- "Looks like you're using an Amazon API key but have configured the SDK for the Google play store.\nEither use a Google API key which should look like 'goog_1a2b3c4d5e6f7h' or configure the SDK to use Amazon.\nSee https://rev.cat/auth for more details."
- "Couldn't configure SDK. Incompatible store ("
- "Make sure purchases-galaxy is added as dependency"
- "Make sure purchases-amazon is added as dependency"
- ", allExpirationDatesByProduct="
- ", allPurchaseDatesByProduct="
- "call to 'resume' before 'invoke' with coroutine"
- "CustomVariableDefinition can only be deserialized from JSON"
- "Serialization of CustomVariableDefinition is not implemented as it is not needed."
- "<CustomerInfo\n latestExpirationDate:"
- ",\nnonSubscriptionTransactions:"
- ", hadUnsyncedPurchasesBefore="
- "Requested a cached CustomerInfo but it's not available."
- "Retrieving customer info with policy: %s"
- ", customEntitlementComputation="
- ", applyObfuscatedAccountIdToSubscriptionChanges="
- ", usesRemoteConfigAPISources="
- "', productPlanIdentifier='"
- ", unsubscribeDetectedAt="
- ", billingIssueDetectedAt="
- "Forced connection failure for"
- "Error building BillingFlowParams which is required to perform purchases in the Play store. This is due to an issue in Google's Billing Client library. Please check https://errors.rev.cat/no-core-library-desugaring for more info and to fix this issue."
- "Collection contains no element matching the predicate."
- ", presentedOfferingContext="
- "Reward verification granted an entitlement; refreshing CustomerInfo (transactionId="
- "Reward verification could not refresh CustomerInfo after an entitlement grant (transactionId="
- "). The grant persists server-side and will sync on a later fetch."
- "Super calls with default arguments not supported in this target, function: copy"
- ", underlyingErrorMessage="
- "Unknown error. Check the underlying error for more details."
- "There was a problem with the store."
- "The device or user is not allowed to make the purchase."
- "One or more of the arguments provided are invalid."
- "The product is not available for purchase."
- "This product is already active for the user."
- "There is already another active subscriber using the same receipt."
- "The receipt is not valid."
- "Error performing request."
- "There was a credentials issue. Check the underlying error for more details."
- "Received unexpected response from the backend."
- "The app user ID is not valid."
- "The operation is already in progress."
- "There was an unknown backend error."
- "Apple Subscription Key is invalid or not present. In order to provide subscription offers, you must first generate a subscription key. Please see https://docs.revenuecat.com/docs/ios-subscription-offers for more info."
- "The User is ineligible for that action."
- "App does not have sufficient permissions to make purchases."
- "One or more of the attributes sent could not be saved."
- "Called logOut but the current user is anonymous."
- "There is an issue with your configuration. Check the underlying error for more details."
- "There was a problem with the operation. Looks like we don't support that yet. Check the underlying error for more details."
- "A request for subscriber attributes returned none."
- "There was a problem related to the customer info."
- "Request failed signature verification. Please see https://rev.cat/trusted-entitlements for more info."
- "Purchase failure simulated successfully in Test Store."
- "‼️ Using device-protected storage. Make sure to *always* configure Purchases with a Context object created using `createDeviceProtectedStorageContext()` to avoid undefined behavior.\nSee https://developer.android.com/reference/android/content/Context#createDeviceProtectedStorageContext() for more info."
- "Diagnostics are only supported on Android N or newer."
- "Error creating signature verifier:"
- ". Disabling signature verification."
- "Trying to configure Purchases while the device is locked. If you need to support this scenario, ensure you *always* configure Purchases with a Context created with `createDeviceProtectedStorageContext()` to avoid undefined behavior.\nSee https://developer.android.com/reference/android/content/Context#createDeviceProtectedStorageContext() for more info."
- "Test Store API key used in release build:"
- ". Please configure the Play Store/Amazon app on the RevenueCat dashboard and use its corresponding API key before releasing. Visit https://rev.cat/sdk-test-store to learn more."
- "Needs an application context."
- "API key must be set. Get this from the RevenueCat web app"
- "Purchases requires INTERNET permission."
- "Fetching fresh offerings"
- "Fresh offerings fetch rate limit reached:"
- "seconds. Fetch not triggered."
- "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product."
- "Using incorrect oldProductId:"
- ". The productId should not contain the basePlanId. Using productId:"
- "Making a purchase with add-ons is only supported on the Play Store."
- "Passing a basePlanId in oldProductId (%s) during a DEFERRED product change is not recommended. The basePlanId will be stripped automatically."
- "UI config is unavailable."
- "UI config cannot be fetched in UI preview mode."
- "UI config is not enabled."
- "Workflows are not enabled."
- "Workflows cannot be fetched in UI preview mode."
- "Locale unchanged, no fresh fetch needed"
- "Locale changed, attempting to fetch fresh offerings"
- "switchUser called with the same appUserID as the current user %s. This has no effect."
- ", purchaseCallbacksByProductId="
- ", deprecatedProductChangeCallback="
- ", firstTimeInForeground="
- "Invalid StoreReplacementMode name:"
- "Invalid GoogleReplacementMode name:"
- "Unknown ReplacementMode type:"
- "Failed to load PurchasesService implementations."
- "threw during initialize."
- "SimulatedStoreErrorDialogActivity was launched incorrectly. This activity is only meant to be launched internally by the SDK."
- "This app is using a test API key:"
- ".\n\nTo prepare for release, update your RevenueCat settings to use a production key.\n\nFor more info, visit the RevenueCat dashboard.\n\nThe app will close now to protect the security of test purchases."
- "SubscriptionInfo {\n                purchaseDate:"
- ",\n                originalPurchaseDate:"
- ",\n                expiresDate:"
- ",\n                store:"
- ",\n                isSandbox:"
- ",\n                unsubscribeDetectedAt:"
- ",\n                billingIssuesDetectedAt:"
- ",\n                gracePeriodExpiresDate:"
- ",\n                ownershipType:"
- ",\n                periodType:"
- ",\n                refundedAt:"
- ",\n                storeTransactionId:"
- ",\n                isActive:"
- ",\n                willRenew:"
- ",\n                price:"
- ",\n                productPlanIdentifier:"
- ",\n                displayName:"
- ",\n                autoResumeDate:"
- ",\n                managementURL:"
- ",\n                requestDate:"
- ",\n                productIdentifier:"
- "Vending CustomerInfo from cache."
- "No cached CustomerInfo, fetching from network."
- "CustomerInfo updated from network."
- "Error fetching customer data: %s."
- "CustomerInfo updated from syncing pending purchases."
- "CustomerInfo cache is stale, updating from network in background."
- "CustomerInfo cache is stale, updating from network in foreground."
- "Invalid CustomerInfo original source deserializing from cache"
- "CustomerInfo updated, sending to listener."
- "Sending latest CustomerInfo to listener."
- ", offeringIdsByPlacement="
- "No pending purchases to sync"
- "Skipping automatic synchronization."
- "Updating pending purchase queue"
- "Purchase of type %s with hash %s"
- "Store product found for transaction:"
- "An empty list of add-ons was provided. Will proceed with purchasing the base product."
- "Purchases instance already set with the same configuration. Ignoring duplicate call."
- "Purchases instance already set. Did you mean to configure two Purchases objects?"
- "There is no singleton instance. Make sure you configure Purchases before trying to get the default instance. More info here: https://errors.rev.cat/configuring-sdk"
- "canMakePayments requires the Google Play Store. Skipping any checks and returning true."
- "Initial App User ID - %s"
- "Purchases configured with response verification: %s"
- "Billing connected with country code: %s"
- "Callback has already been called when checking if device can make payments."
- "Exception received when checking if device can make payments: \n%s."
- "BillingClient has returned more than once when checking if device can make payments with result: %s."
- "Invalidating CustomerInfo cache."
- "Fresh offerings fetch completed successfully"
- "Fresh offerings fetch failed:"
- "Found existing purchase for SKU: %s"
- "allowSharingPlayStoreAccount is set to false and restorePurchases has been called. This will 'alias' any app user id's sharing the same receipt. Are you sure you want to do this? More info here: https://errors.rev.cat/allowsSharingPlayStoreAccount"
- "Restoring purchases not available in test store. Returning current CustomerInfo."
- "Error restoring purchase: %s. Error: %s"
- "No purchases found to restore. This will happen if the user does not have any active subscriptions or unconsumed one-time products.Please make sure you're using the correct Store account (Google/Amazon) and that you have configured your one-time products correctly as either consumables (that can be purchased multiple times) or non-consumables (that can only be purchased one by each user) in the RevenueCat dashboard. This will return the current CustomerInfo."
- "No management URL found for current subscription"
- "Cannot open subscription management URL:"
- "Automatic syncing of purchases has been disabled. \nRevenueCat won’t observe the new purchases from the store, and it will not sync any purchase \nautomatically. Call syncPurchases whenever a new transaction is completed so the \nreceipt is sent to RevenueCat’s backend. Consumables disappear from the receipt \nafter the transaction is finished, so make sure purchases are synced before \nfinishing any consumable transaction, otherwise RevenueCat won’t register the \npurchase."
- "Product change started: %s"
- "finishTransactions is set to false and a purchase has been started. Are you sure you want to do this? More info here: https://errors.rev.cat/finishTransactions"
- "Purchase started - product: %s"
- "Syncing purchase with token %s, for store user ID %s"
- "Error syncing purchase %s for store user ID %s. Error: %s"
- "Skipping syncing purchase %s for store user ID %s. It has already been posted"
- "Sync attributes and offerings rate limit reached: %d per %d seconds. Returning offerings from cache"
- "Syncing purchases not available in test store. Returning current CustomerInfo."
- "Synced purchases successfully"
- "Error syncing purchases. Error: %s"
- "Error syncing purchases %s. Error: %s"
- ", functionCompatibilityMap="
- ", rewardVerificationEnabled="
- "Failed to schedule the next reward verification poll attempt."
- "Reward verification poll result="
- "Reward verification poll transient error, retrying:"
- "Reward verification poll start transactionId="
- "Reward verification poll attempt"
- "Reward verification was rejected by AdMob server-side verification (reason:"
- "Reward verification was rejected by AdMob server-side verification."
- "Reward verification was cancelled before it could complete."
- "Reward verification timed out: the AdMob server-side verification (SSV) callback was not received in time. Possible causes: SSV is not enabled/configured for this ad unit in the AdMob Dashboard, the SSV callback URL is misconfigured in the AdMob Dashboard, AdMob delayed delivering the callback, or RevenueCat failed to process the SSV webhook."
- "Reward verification timed out after repeated transient errors while polling — typically unstable device network connectivity. The reward couldn't be verified."
- "Reward verification stopped after an unrecoverable error:"
- ". This is unexpected; if it persists, contact RevenueCat support with the error above."
- "Reward verification stopped after the server returned a status this SDK version doesn't recognize. Update to the latest SDK version; if you're already on the latest, contact RevenueCat support."
- "Purchase for a %s purchase must be a %s."
- "Caching term skus for receipts: \\n %s"
- "Failed to get purchase updates."
- "Failed to get user data. Make sure sandbox mode is enabled if using App Tester. https://rev.cat/enter-amazon-sandbox"
- "Error fetching purchase history. All receipts are invalid."
- "Couldn't fetch information for the following receipts: \\n %s"
- "There was an error fetching receipt information: %s"
- "Couldn't find sku for token %s"
- "Failed to get purchase updates. There was an Amazon store problem."
- "Failed to make purchase. User already owns SKU."
- "Failed to make purchase. This error normally means that the purchase was cancelled"
- "Failed to make purchase. Arguments are invalid. \\n Intent: %s"
- "Failed to make purchase. SKU is invalid"
- "Failed to make purchase. Call is not supported"
- "Failed to make purchase. There was an Amazon store problem."
- "Timeout error trying to get Amazon product data for SKUs: %s. Please check that the SKUs are correct."
- "Timeout error trying to get Amazon user data."
- "Failed to get purchase updates. Call is not supported."
- "Failed to get user data. Call is not supported."
- "Failed to get LWA Consent Status from user data. It was null."
- "Failed to get marketplace from user data. It was null."
- "Failed to get user data. There was an Amazon store problem."
- "Products request finished with result %s"
- "Unavailable products: %s"
- "Amazon doesn't support product changes"
- "Product %s is missing a price. This is common if you're trying to load a product SKU instead of a subscription term SKU. Make sure you configure the subscription term SKUs in the RevenueCat dashboard."
- "Purchase request finished: \\n %s"
- "Received receipt data: \\n %s"
- "Requesting Amazon products with identifiers: %s"
- "Retrieved productData: %s"
- "User data request finished with result %s"
- "Getting User data from cache"
- "Attempting to interact with the Amazon App Store while RevenueCat is configured not to complete purchases won't do anything. (See AmazonConfiguration.Builder.purchasesAreCompletedBy().) Please use syncAmazonPurchase to send purchases to RevenueCat instead."
- "Couldn't get Amazon receipt data from RevenueCat backend. Error:"
- "Amazon receipt data response is missing termSku. Response:"
- "Querying Purchase with %s and type %s"
- "Couldn't find existing purchase for SKU: %s"
- "Error connecting to billing client to get LWA consent status: %s"
- "Error obtaining LWA Consent Status in Amazon: %s"
- "Received receipt data: \n %s"
- "Error connecting to billing client to get store country: %s"
- "Error obtaining storefront in Amazon: %s"
- "Couldn't fetch information for the following receipts: \n %s"
- "Caching term skus for receipts: \n %s"
- "Couldn't get Amazon advertising identifier. Message: %s"
- "Couldn't fetch product data, since it's not supported."
- "Error when fetching product data."
- "Exception in onProductDataResponse"
- "Exception in onPurchaseResponse"
- "Exception in onPurchaseUpdatesResponse"
- "Exception in onUserDataResponse"
- "No RequestId coming from ProxyAmazonBillingActivity"
- "Purchase request finished: \n %s"
- "Failed to make purchase. Arguments are invalid. \n Intent: %s"
- "RevenueCatBackupAgent: Initiating backup"
- "RevenueCatBackupAgent: Initiating restoration"
- "Block store: Not storing user id since there is one already present."
- "Block store: Not storing user id since block store is already full."
- "Block store: Storing UserID:"
- "key cannot be null or empty"
- "Keys cannot be set to null"
- "Cannot find Blockstore at runtime. Disabling automatic backups."
- "Aliasing Blockstore user ID:"
- "Failed to alias Block store user ID:"
- ". Any purchases on previous anonymous user will not be recovered."
- "Failed to retrieve Block store data. Will not recover userId. Error:"
- "Tried to clear Block store cached UserID but failed:"
- "DeleteBytesRequest cannot be null"
- "Block store cached UserID cleared if any"
- "Failed to store user Id in Block store:"
- "Failed to retrieve Block store data. Will not store userId. Error:"
- "UI config could not be fetched for checkpoint '"
- "UI config is unavailable for checkpoint '"
- "The audiences for checkpoint '"
- "' could not be evaluated:"
- "The checkpoints configuration is disabled for this app."
- "The rules for checkpoint '"
- "Checkpoints are not available: required configuration components are missing."
- "Offerings could not be fetched for checkpoint '"
- "No rule for checkpoint '"
- "' was not found in offerings"
- "Checkpoint resolved to offering '"
- "the offering step has no valid offering identifier"
- "its initial step was not found"
- "an offering step cannot be mixed with other steps"
- "a UI workflow cannot contain offering steps"
- "Workflow offering metadata could not be fetched for checkpoint '"
- "no offering is mapped to it in the workflows topic"
- "Checkpoint resolved to workflow '"
- "' is not configured in the dashboard."
- "The matched checkpoint rule for workflow '"
- "Remote config changed while resolving checkpoint '"
- "Remote config kept changing while resolving checkpoint '"
- "Simulated error: checkpoint workflow not presentable."
- ", showInAppMessagesAutomatically="
- ", apiKeyValidationResult="
- "Request already scheduled without jitter delay, adding callbacks to unjittered request with key: %s"
- "Request already scheduled with jitter delay, adding existing callbacks to unjittered request with key: %s"
- "Same call already in progress, adding to callbacks map with key: %s"
- "No fallback base URL configured for remote config."
- "Error encoding paywall event request"
- "Enqueuing operation in closed dispatcher."
- "Super calls with default arguments not supported in this target, function: makePurchaseAsync"
- "Super calls with default arguments not supported in this target, function: startConnection"
- "' is invalid and will be ignored. Keys must start with a letter and contain only letters, numbers, and underscores."
- "Error deserializing subscription information. The input is not a SubscriptionInfo"
- "Error deserializing subscription information"
- "Super calls with default arguments not supported in this target, function: enqueue"
- "Exception running command:"
- "Entitlement %s is no longer active (expired %s) and it's outside grace period window (last updated %s)"
- "In some devices, there seems to be an error when trying to parse the error response. Original error message:"
- "FileHelper: file not found when trying to read:"
- "FileHelper: error removing first lines from file:"
- "FileHelper: file not found when trying to remove first lines from file:"
- "HTTP response:\\n  status code:"
- "Forcing server error for request to"
- "Faking response for request to"
- "API request started: %s %s"
- "API request completed with status: %s %s %s"
- "HTTP Response payload is null"
- "RequestResponseListener error:"
- "Verification: Request to '%s' failed verification."
- "Request to fallback URL was handled by load shedder, which should never happen. Defaulting to fallback source."
- "Super calls with default arguments not supported in this target, function: createOfferings"
- "Skipping paywall components data with unexpected shape for offering"
- "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty"
- "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or Play Store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty"
- "Error deserializing paywall data"
- "Error deserializing ui_config"
- "Error while parsing targeting - skipping"
- "Error parsing web checkout URL:"
- "Failed to migrate preference with key due to type casting:"
- "Purchases is being configured using a proxy for RevenueCat"
- "Expected an RC Container Format payload for remote config."
- "Error parsing expired redemption token response:"
- "Unable to start a network connection due to a network configuration issue: %s"
- "We were expecting to be able to return a cached response, but we can't find it. Retrying call with a new ETag"
- "Retrying request %s using fallback URL %s"
- "Retrying request %s using next API source host %s"
- "Building offerings response with %d products"
- "Unknown preference type for key"
- "Starting shared preferences migration from legacy to RevenueCat-specific preferences"
- "RevenueCat keys to migrate:"
- "Finished shared preferences migration from legacy to RevenueCat-specific preferences"
- "Failed to parse remote config metadata for audience '"
- "Audience rules must be a JSON object."
- "Audience rules can only be deserialized from JSON."
- "Audience rules can only be serialized to JSON."
- "Super calls with default arguments not supported in this target, function: addSuccessfullyPostedToken"
- "Error parsing cached product entitlement mapping: %s"
- "Getting storefront from cache was null."
- "Setting storefront cache to %s"
- ", paywallPostReceiptData="
- ", purchasesAreCompletedBy="
- "Purchase data already cached for token:"
- "Local transaction metadata cache updated"
- "Failed to serialize local transaction metadata"
- "Cleared local transaction metadata for"
- "No transaction metadata found to clear from local cache."
- "Failed to deserialize transaction metadata for key:"
- "Failed to deserialize local transaction metadata. Clearing cache."
- "Checking if cache is stale AppInBackground %s"
- "Saving token %s with hash %s"
- "Tokens in cache before saving %s"
- "Cleaning previously sent tokens"
- "Couldn't decode cached VirtualCurrencies. Error: %s"
- "Tokens already posted: %s"
- "Skipping malformed checkpoint rule:"
- "Skipping malformed checkpoint rules: expected an array."
- "Checkpoint rules can only be deserialized from JSON."
- "Remote config is disabled (4xx); checkpoint '"
- "The checkpoint_rules topic is not committed; checkpoint '"
- "' is published, but its rules could not be read."
- "The checkpoint_rules topic carries no item for '"
- "'; it is not configured."
- "Failed to parse remote config blob for item '"
- "Event store size limit reached. Clearing oldest events to free up space."
- "Reached maximum number of flush batches (10). Stopping flush."
- "Flush in progress. Queuing priority flush."
- "Priority flush rate limited. Skipping."
- "Starting priority flush."
- ", rewardVirtualCurrencyCode="
- ", rewardVirtualCurrencyAmount="
- ", destinationContextName="
- ", originPackageIdentifier="
- ", destinationPackageIdentifier="
- ", defaultPackageIdentifier="
- ", originProductIdentifier="
- ", destinationProductIdentifier="
- ", defaultProductIdentifier="
- ", currentPackageIdentifier="
- ", resultingPackageIdentifier="
- ", currentProductIdentifier="
- ", resultingProductIdentifier="
- "Flush already in progress."
- "No legacy events to sync. Skipping legacy flush."
- "Legacy event flush: posting"
- "Legacy event flush: success."
- "Legacy event flush error:"
- "Backend event not implemented for:"
- "': a dimension name can't be empty or contain '.'."
- "Ignoring store country '"
- "': it has no ISO 3166-1 alpha-3 equivalent."
- "The store country is unavailable, so store dimensions can't be evaluated:"
- "The subscriber attributes are unavailable, so they can't be evaluated:"
- "dimensions could not be collected:"
- "two dimension providers supplied '"
- "JSONException when building Offerings object. Message: %s"
- "There's a problem with your configuration. None of the products registered in the RevenueCat dashboard could be found.\nMore information: https://rev.cat/why-are-offerings-empty"
- "There's a problem with your configuration. None of the products registered in the RevenueCat dashboard could be fetched from the Play Store.\nMore information: https://rev.cat/why-are-offerings-empty"
- "Offerings object created with %d offerings"
- "Could not find ProductDetails for %s \nThere is a problem with your configuration in the RevenueCat dashboard. More info here: https://errors.rev.cat/configuring-products"
- "Could not find ProductDetails for %s \nThere is a problem with your configuration in Play Store Developer Console. More info here: https://errors.rev.cat/configuring-products"
- "Offerings cache was invalidated during fetch; skipping stale cache write."
- "Start Offerings update from network."
- "Error fetching offerings. Using disk cache."
- "No cached Offerings, fetching from network"
- "Unexpected cache status for fetch:"
- "Latest Offerings requested, fetching from network"
- "Error fetching offerings - %s"
- "Offerings cache is stale, updating from network in foreground"
- "Vending Offerings from cache"
- "Offerings cache is stale, updating from network in background"
- "Offline entitlements not enabled in this version."
- "Already calculating offline customer info for %s."
- "Resetting offline customer info cache."
- "Product entitlement mappings are stale. Updating."
- "Product entitlement mapping is required for offline entitlements. Skipping offline customer info calculation."
- "Offline entitlements are not supported for one time purchases. Found one time purchases. See for more info: https://rev.cat/offline-entitlements"
- "Error computing offline CustomerInfo. Will return original error. Creation error: %s"
- "Using offline computed customer info. In this state EntitlementInfo's isSandbox will always be false. Additionally, the expiration date may be inaccurate. Once the transactions are synced with our backend, these values will be automatically corrected."
- "Successfully updated product entitlement mappings."
- "Error updating product entitlement mappings. Error: %s."
- "ConfigItem must be a JSON object, but was:"
- "ConfigItem can only be deserialized from JSON."
- "ConfigItem can only be serialized to JSON."
- "Operation is not supported for read-only collection"
- "Remote config blob source unhealthy for '"
- "falling over to the next source."
- "Could not resolve host for remote config blob URL"
- "Unexpected failure downloading remote config blob '"
- "Timed out downloading remote config blob '"
- "Failed to download remote config blob '"
- "downloading remote config blob '"
- "failed content-address verification."
- "Downloaded and stored remote config blob '"
- "Refusing to download remote config blob with malformed ref '"
- "Failed to delete unreferenced remote config blob '"
- "Failed to read remote config blob '"
- "Refusing to write remote config blob with malformed ref '"
- "Failed to persist remote config blob '"
- "Failed to deserialize remote config from disk."
- "Failed to read remote config from disk."
- "Failed to serialize remote config for disk persistence."
- "Failed to persist remote config to disk."
- "Failed to clear remote config from disk."
- "Cold remote config read waiting on the refresh already in progress."
- "Cold remote config read requesting an on-demand sync."
- "Cold remote config read skipped on-demand sync (disabled="
- "' not committed yet; awaiting config."
- "Remote config disabled (4xx); skipping topic read '"
- "Reading remote config topic '"
- "Stored inlined remote config blob '"
- "Skipping remote config blob '"
- "': could not decode or verify its content."
- "Main remote config request failed with no cached config; trying the fallback endpoint."
- "Remote config response carried no X-RevenueCat-Request-Time header. Keeping the previous refresh time; the server cannot see how fresh this client's configuration is."
- "Remote config unchanged (204 Not Modified)."
- "Refreshing remote config (domain="
- "Remote config disabled (4xx); skipping merged read for topic '"
- "No item keys requested for merged remote config read in topic '"
- "Could not resolve remote config blob(s) for"
- "requested item(s) in topic '"
- "Remote config blob for item '"
- "Received remote config: active topics="
- "Persisted remote config (domain="
- "Skipping remote config blob sync: failed to persist the configuration."
- "Remote config is disabled for this session (4xx). Skipping refresh."
- "Remote config refresh already in progress. Skipping."
- "Remote config refresh was attempted recently. Skipping stale-gated refresh."
- "Remote config disabled (4xx); skipping read of item '"
- "Reading remote config blob (topic='"
- "' is missing or has no blob ref; returning null."
- "' from remote config blob '"
- "' downloaded but read back null."
- "Failed to resolve remote config blob '"
- "Committed remote configuration is still fresh; skipping the"
- "Found remote config sources sharing the same URL with conflicting priority/weight ("
- "). Keeping the highest-priority one (lowest priority number), tie-broken by weight."
- "remote config blob(s) for prefetch."
- "prefetch blob(s) for topic '"
- "' changed during prefetch wait; re-awaiting."
- "Failed to decode remote config response. Keeping the cached configuration."
- "Failed to parse remote config response. Keeping the cached configuration."
- "Disabling remote config for this session after receiving a 4xx response. Error:"
- "Failed to decode merged remote config blobs from topic '"
- ", billingIssuesDetectedAt="
- ", gracePeriodExpiresDate="
- ", productPlanIdentifier="
- "Failed to write secure store to"
- "Super calls with default arguments not supported in this target, function: modifyItem"
- "Super calls with default arguments not supported in this target, function: saveItem"
- "Failed to load secure store from"
- "Given public key's length is not 32."
- "Can not use Ed25519 in FIPS-mode."
- "Error verifying intermediate key."
- "Intermediate key expired at"
- ", intermediateKeyExpiration="
- ", intermediateKeySignature="
- "Failed signature verification for request with path"
- "Forcing signing error for request with path:"
- "Verification: Request to '%s' requires a signature but none provided."
- "Verification: Request to '%s' requires a request time but none provided."
- "Verification: Request to '%s' requires a body or etag but none provided."
- "Verification: Request to '%s' provided an intermediate key that did not verify correctly. Reason %s"
- "Verification: Request to '%s' verified successfully."
- "Verification: Request to '%s' has signature with wrong size. '%s'"
- "Invalid signature size. Expected"
- "Failed to load ui_config; skipping workflow asset prewarm."
- "Failed to prewarm assets for workflow '"
- "Failed to load ui_config for workflow '"
- "before getOfferings; proceeding without it."
- "Remote config has no ui_config to resolve before getOfferings."
- "Remote config is disabled for this session; skipping ui_config readiness before getOfferings."
- "ui_config was superseded by a newer config commit before getOfferings; the next read re-resolves it."
- "' resolved, but its UI config is unavailable."
- "' is unavailable from remote config."
- ", componentsLocalizations="
- ", defaultLocaleIdentifier="
- ", zeroDecimalPlaceCountries="
- ", automaticallyScaleFontSize="
- "Failed to parse workflow '"
- "Workflows topic unavailable (remote config disabled) resolving offering '"
- "Workflows topic unavailable resolving offering '"
- "Duplicate offering_identifier '"
- "No workflow found for offering '"
- "Failed to pre-download workflow assets"
- ", lastPublishedAppVersion="
- "Issue deserializing CustomerCenter HelpPath. Ignoring. Error:"
- "Can be deserialized only by JSON"
- "Super calls with default arguments not supported in this target, function: invoke"
- "Unknown CustomerCenter ScreenType:"
- ", buttonBackgroundColor="
- ", crossProductPromotions="
- "Please enter a valid email address"
- "Failed to send, please try again."
- "It doesn't look like you've purchased any in-app currencies."
- "See all in-app currencies"
- "Next billing date: {{ date }}"
- "Last charge: {{ price }}"
- "Your next charge is {{ price }} on {{ date }}."
- "Try {{ sub_offer_duration }} for free, then {{ discounted_recurring_payment_price_per_period }} for {{ discounted_recurring_payment_cycles }} periods, and {{ price }} thereafter"
- "{{ discounted_recurring_payment_price_per_period }} for {{ discounted_recurring_payment_cycles }} periods, then {{ price }}"
- "Try {{ sub_offer_duration }} for free, then {{ sub_offer_price_2 }} during {{ sub_offer_duration_2 }}, and {{ price }} thereafter"
- "Try {{ sub_offer_duration }} for free, then {{ sub_offer_duration_2 }} for {{ sub_offer_price_2 }}, and {{ price }} thereafter"
- "{{ sub_offer_price }} during {{ sub_offer_duration }}, then {{ price }}"
- "{{ sub_offer_duration }} for {{ sub_offer_price }}, then {{ price }}"
- "First {{ sub_offer_duration }} free, then {{ price }}"
- "You have an active subscription that was purchased on the web. You can manage your subscription using the button below."
- "Your active lifetime subscription"
- "You've been granted a subscription that doesn't renew"
- "Manage your subscription"
- "We could not find any purchases with your account. If you think this is an error, please contact support."
- "We restored your past purchases and applied them to your account."
- "Let's take a look! We're going to check your account for missing purchases."
- "You have an active subscription from the Amazon Appstore. You can manage your subscription in the Amazon Appstore app."
- "You have an active subscription from the Google Play Store"
- "You can manage your subscription by using the App Store app on an Apple device."
- "Please contact support to manage your subscription."
- "Downloading the latest version of the app may help solve the problem."
- "Please describe your issue or question."
- "This subscription has expired."
- "This is your subscription with the earliest billing date."
- "This is your subscription with the earliest expiration date."
- "Refund granted successfully!"
- "An error occurred while processing the refund request. Please try again."
- "We can try checking your Apple account for any previous purchases"
- ", shouldWarnCustomerToUpdate="
- ", displayVirtualCurrencies="
- "Redemption token is missing web redemption deep link. Ignoring."
- "Unrecognized deep link host:"
- "Starting web purchase redemption."
- "Successfully redeemed web purchase. Updating customer info."
- "Error redeeming web purchase:"
- "Failed to find GalaxyBillingWrapper constructor. Please ensure that you've declared a dependency on the purchases-galaxy module."
- "Failed to create GalaxyBillingWrapper"
- "GalaxyBillingWrapper does not implement BillingAbstract"
- "Product id must be provided."
- "Serialized doc id must be provided for first party products."
- "Product list must be set to a non empty list."
- "All products should be of the same product type."
- "Product list cannot be empty."
- "Error while building QueryProductDetailsParams in Billing client:"
- "Error while building QueryProductDetailsParams in Billing client"
- "Product type must be set"
- "Got unidentified replacement mode"
- "Please provide Old SKU purchase information(token/id) or original external transaction id, not both."
- "Old SKU purchase information(token/id) or original external transaction id must be provided."
- "UNKNOWN_SUB_RESPONSE_CODE ("
- "offerToken can not be empty"
- "BillingWrapper is not attached to a listener"
- "Google Play In-app Billing API version is less than 3"
- "Billing is not available in this device. Make sure there's an account configured in Play Store. Reopen the Play Store or clean its caches if this keeps happening. Original error message: %s"
- "Billing is not available in this device. %s"
- "Unexpected error while starting the billing connection"
- "There was a SecurityException when connecting to BillingClient. This has been reported to occur on some devices in unknown circumstances. See issuetracker: https://issuetracker.google.com/issues/457463701"
- "Type of product not recognized."
- "Billing client: Initiating getting country code."
- "Error updating purchases."
- "Error: onPurchasesUpdated received an OK BillingResult with a Null purchases list."
- "Tried to show in-app messages without specifying any types. Please add what types of in-app message you want to display."
- "UNKNOWN_BILLING_RESPONSE_CODE ("
- "Acknowledging purchase with token %s"
- "Not consuming in-app purchase according to server configuration. This is expected for non-consumable products. The user won't be able to purchase this product again."
- "Consuming purchase with token %s"
- "Ending connection for %s"
- "BillingWrapper purchases updated: %s"
- "Activity passed into launchBillingFlow has a null intent, which may cause a crash. See https://github.com/RevenueCat/purchases-android/issues/381 for more information."
- "Failed to launch billing intent. %s"
- "Moving from old SKU %s to sku %s"
- "Billing Service disconnected for %s"
- "Billing Service Setup finished for %s"
- "Billing Service Setup finished with error code: %s"
- "BillingWrapper purchases failed to update: %s"
- "Starting connection for %s"
- "There was an IllegalStateException when connecting to BillingClient. This has been reported to occur on Samsung devices in unknown circumstances.\nException: %s"
- "Requesting products from the store with identifiers: %s"
- "Querying purchase history for type %s"
- "BillingClient connection retry already scheduled. Ignoring"
- "Retrying BillingClient connection after backoff of %s milliseconds."
- "Error connecting to billing client to display in-app messages: %s"
- "Unexpected billing code: %s"
- "Subscription status was updated from in-app message."
- "No Google Play in-app message was available."
- "Activity is null, not showing Google Play in-app message."
- "Activity is finishing, not showing Google Play in-app message."
- "Activity is destroyed, not showing Google Play in-app message."
- "Activity is not attached to a window, not showing Google Play in-app message."
- "Error showing Google Play in-app message: %s"
- "Billing is disconnected and purchase methods won't work. Stacktrace: %s"
- "Error finding a price for %s."
- "Google Advertising ID is all zeros, ignoring. Make sure you've added the 'com.google.android.gms.permission.AD_ID' permission in your AndroidManifest file."
- "GooglePlayServices is not installed. Couldn't get advertising identifier. Message: %s"
- "TimeoutException when getting advertising identifier. Message: %s"
- "IOException when getting advertising identifier. Message: %s"
- "NullPointerException when getting advertising identifier. Message: %s"
- "NoSuchMethodError when getting advertising identifier. com.google.android.gms.ads library is not available."
- "Error acknowledging purchase"
- "Billing client disconnected stack trace snapshot"
- "Super calls with default arguments not supported in this target, function: processResult"
- "Super calls with default arguments not supported in this target, function: run"
- "Error consuming purchase"
- "Error getting billing config"
- "Billing config is null even though Google return OK result"
- "Error when fetching products"
- ", diagnosticsTrackerIfEnabled="
- "Error receiving purchase history"
- "Error when querying purchases of type"
- "Error when querying purchases"
- "Purchase token must be set"
- "Couldn't acknowledge purchase after restoring it, this most likely means the subscription has expired already or the product has already been acknowledged."
- "Billing is unavailable. Will retry with backoff. App is in background: %s"
- "Billing Service disconnected"
- "Couldn't consume purchase after restoring it, this most likely means the product has already been consumed."
- "BillingClient getBillingConfigAsync has returned more than once, with result: %s."
- "productId list is empty, skipping queryProductDetailsAsync call"
- "Products request finished for %s"
- "Retrieved productDetailsList: %s"
- "Product not found: %s - Product Type: %s, Reason: %s, Serialized doc ID: %s"
- "Missing productDetails: %s"
- "BillingClient queryProductDetails has returned more than once, with result: %s. More info here: https://rev.cat/google-duplicated-listener-timeouts"
- "Invalid product type passed to %s."
- "BillingClient queryPurchaseHistory has returned more than once, with result: %s. More info here: https://rev.cat/google-duplicated-listener-timeouts"
- "Purchase history is empty."
- "Purchase history retrieved %s"
- "BillingClient queryPurchases has returned more than once, with result: %s."
- "Detected unverified cached CustomerInfo but verification is enabled. Invalidating Etag cache."
- "Error logging in: appUserID can't be null, empty or blank"
- "Operation not supported in UI preview mode"
- "Successfully aliased old user ID %s to current user ID %s."
- "Configuring with UI preview mode user ID"
- "Identifying with empty App User ID will be treated as anonymous."
- "Identifying App User ID: %s"
- "Setting new anonymous App User ID - %s"
- "Logging in from %s -> %s"
- "Logged in successfully as %s. Created: %s"
- "Called logOut but the current user is anonymous"
- ", renewalCommitmentPaymentsCount="
- ", presentedOfferingIdentifier="
- "Unknown period unit trying to get value in days:"
- "Unknown period unit trying to get value in months:"
- "Unknown period unit trying to get value in weeks:"
- "Unknown period unit trying to get value in years:"
- "Super calls with default arguments not supported in this target, function: formattedPricePerMonth"
- "Super calls with default arguments not supported in this target, function: pricePerDay"
- "Super calls with default arguments not supported in this target, function: pricePerMonth"
- "Super calls with default arguments not supported in this target, function: pricePerWeek"
- "Super calls with default arguments not supported in this target, function: pricePerYear"
- ", legacyPlayBackendName="
- ", googleReplacementMode="
- ", subscriptionOptionIdForProductIDs="
- ", freeTrialPricingPhase="
- ", introPricePricingPhase="
- "Array contains no element matching the predicate."
- "Unable to create cache directory for remote fonts:"
- "Remote fonts cache path exists but is not a directory:"
- "Font downloaded successfully from"
- "Downloaded font file is corrupt for"
- "Error downloading font from"
- "Cached font files missing for"
- "Paywalls V2 web_view warming failed."
- "Prebooting the WebView engine for a paywall web_view component."
- "Paywalls V2 WebView preboot failed."
- "Paywall image warming failed."
- "Paywalls V2 web_view bundle(s):"
- "Clearing cached paywall purchase initiated event."
- "Caching paywall purchase initiated event."
- "Font download already in progress for"
- "Error downloading remote font from"
- "Failed to download font for"
- "Cannot download font: cache directory is not available"
- "Failed to load a PaywallAssetWarmer implementation."
- "No PaywallAssetWarmer found, so paywall asset warming is off (no RevenueCatUI dependency, or META-INF/services stripped by packaging)."
- ", blurredBackgroundImage="
- ", displayRestorePurchases="
- ", callToActionBackground="
- ", callToActionForeground="
- ", callToActionSecondaryBackground="
- ", tierControlBackground="
- ", tierControlForeground="
- ", tierControlSelectedBackground="
- ", tierControlSelectedForeground="
- ", callToActionWithIntroOffer="
- ", callToActionWithMultipleIntroOffers="
- ", offerDetailsWithIntroOffer="
- ", offerDetailsWithMultipleIntroOffers="
- "`url` cannot be null when `destination` is `url`."
- "`url` cannot be null when `destination` is `terms`."
- "`url` cannot be null when `destination` is `privacy_policy`."
- "`destination` cannot be null when `action` is `navigate_to`."
- "Expected font_size to be a JsonPrimitive"
- "Expected font_size to be part of a JSON object"
- "Serialization is not implemented as it is not (yet) needed."
- "No fallback provided for web_view with unsupported protocol_version:"
- "web_view protocol_version is missing or malformed:"
- "No fallback provided for unknown type:"
- "Can only deserialize PaywallComponent from JSON, got:"
- ", downgradeReplacementMode="
- "Serialization is not implemented because it is not needed."
- "State condition value must not be null"
- "Missing offering context information"
- "PaywallEvent.Data only supports JSON deserialization"
- ", exitOfferingIdentifier="
- ". Cannot download font. Please try to re-upload your font in the RevenueCat dashboard."
- "Font family is empty for"
- ". Cannot validate downloaded font. Please try to re-upload your font in the RevenueCat dashboard."
- "unexpected JSONTokener output of type"
- "failed to parse predicate JSON:"
- "operator 'rc.entries' expected object or array, got"
- "operator 'rc.fromEntries' expected a two-element [key, value] entry, got"
- "operator 'rc.fromEntries' expected array, got"
- "operator 'rc.length' expected string or array, got"
- "operator 'rc.semverCompare' expects 2 arguments, got"
- "operator 'rc.split' expected a non-empty string separator, got"
- "operator 'rc.split' expected a string to split, got"
- "operator 'rc.split' expects 2 arguments, got"
- "operator 'rc.semverCompare' could not parse version '"
- "operator 'rc.semverCompare' expected version strings, got"
- "extra arg(s); expected [path] or [path, default]"
- "operator 'missing_some': second argument must be array-like, got"
- "operator 'missing_some' expects 2 arguments, got"
- "operator '*' requires at least 1 argument"
- "This is a test purchase and should only be used during development. In production, use a Google/Amazon API key from RevenueCat."
- "SimulatedStoreBillingAbstract: consumeAndSave - no-op for test store"
- "SimulatedStoreBillingAbstract: Ending connection"
- "SimulatedStoreBillingAbstract: findPurchaseInPurchaseHistory for product:"
- "No active purchase found for product:"
- "SimulatedStoreBillingAbstract: getStorefront - returning US by default"
- "SimulatedStoreBillingAbstract: makePurchaseAsync for product:"
- "Purchasing data is not a valid SimulatedStorePurchasingData:"
- "SimulatedStoreBillingAbstract: Starting connection"
- "SimulatedStoreBillingAbstract: queryAllPurchases - returning empty list"
- "SimulatedStoreBillingAbstract: queryProductDetailsAsync for products:"
- "SimulatedStoreBillingAbstract: queryPurchases - returning empty map"
- "SimulatedStoreBillingAbstract: showInAppMessagesIfNeeded - no-op for test store"
- "Base price is required for test subscription products"
- "No purchase option found for product"
- "[Test store] Performing test purchase. This purchase won't appear in production."
- "[Test store] Purchase failure simulated successfully in Test Store."
- "Simulated error successfully."
- "Purchase cancelled by user"
- "Failed to copy temp file to final file:"
- "Downloading remote file from"
- "when downloading file at:"
- "Failed to fetch file from remote source:"
- "Checksum validation failed for"
- "Failed to save cached file:"
- "Super calls with default arguments not supported in this target, function: generateOrGetCachedFileURL"
- "Super calls with default arguments not supported in this target, function: getFile"
- "Super calls with default arguments not supported in this target, function: generateLocalFilesystemURI"
- "Super calls with default arguments not supported in this target, function: saveData"
- "Failed to create cache directory for"
- "Error when syncing subscriber attributes. App User ID: %s, Error: %s"
- "Subscriber attributes synced successfully for App User ID: %s"
- "Copying unsynced subscriber attributes from user %s to user %s"
- "Deleting subscriber attributes for %s from cache"
- "Deleting old synced subscriber attributes that don't belong to %s"
- "GooglePlayServicesRepairableException when getting advertising identifier. Message: %s"
- "Marking the following attributes as synced for App User ID: %s"
- "No subscriber attributes to synchronize."
- "There were some subscriber attributes errors: %s"
- "Found %d unsynced attributes for App User ID: %s"
- "There's more than one sku in the PurchaseHistoryRecord, but only one will be used."
- "There was an IllegalStateException when connecting to BillingClient. This has been reported to occur on Samsung devices in unknown circumstances.\\nException: %s"
- "Looks like you're using an Amazon API key but have configured the SDK for the Galaxy Store.\\nEither use a Galaxy Store API key which should look like 'galx_1a2b3c4d5e6f7h' or configure the SDK to use Amazon.\\nSee https://rev.cat/auth for more details."
- "Looks like you're using an Amazon API key but have configured the SDK for the Google play store.\\nEither use a Google API key which should look like 'goog_1a2b3c4d5e6f7h' or configure the SDK to use Amazon.\\nSee https://rev.cat/auth for more details."
- "Automatic syncing of purchases has been disabled. \\nRevenueCat won’t observe the new purchases from the store, and it will not sync any purchase \\nautomatically. Call syncPurchases whenever a new transaction is completed so the \\nreceipt is sent to RevenueCat’s backend. Consumables disappear from the receipt \\nafter the transaction is finished, so make sure purchases are synced before \\nfinishing any consumable transaction, otherwise RevenueCat won’t register the \\npurchase."
- "Looks like you're using a Galaxy Store API key but have configured the SDK for the Amazon App Store.\\nEither use an Amazon API key which should look like 'amzn_1a2b3c4d5e6f7h' or configure the SDK to use the Galaxy Store.\\nSee https://rev.cat/auth for more details."
- "Looks like you're using a Galaxy Store API key but have configured the SDK for the Google Play Store.\\nEither use a Google API key which should look like 'goog_1a2b3c4d5e6f7h' or configure the SDK to use the Galaxy Store.\\nSee https://rev.cat/auth for more details."
- "Looks like you're using a Google API key but have configured the SDK for the Amazon app store.\\nEither use an Amazon API key which should look like 'amzn_1a2b3c4d5e6f7h' or configure the SDK to use Google.\\nSee https://rev.cat/auth for more details."
- "Looks like you're using a Google API key but have configured the SDK for the Galaxy Store.\\nEither use a Galaxy Store API key which should look like 'galx_1a2b3c4d5e6f7h' or configure the SDK to use the Play Store.\\nSee https://rev.cat/auth for more details."
- "The specified API Key is not recognized.\\nEnsure that you are using the public app-specific API key, which should look like 'goog_1a2b3c4d5e6f7h', 'amzn_1a2b3c4d5e6f7h', or 'galx_1a2b3c4d5e6f7h'.\\nSee https://rev.cat/auth for more details."
- "Looks like you're using a legacy API key.\\nThis is still supported, but it's recommended to migrate to using platform-specific API key, which should look like 'goog_1a2b3c4d5e6f7h', 'amzn_1a2b3c4d5e6f7h', or 'galx_1a2b3c4d5e6f7h'.\\nSee https://rev.cat/auth for more details."
- "Using a Test Store API key.\\nThe Test Store is for development only. Never use a Test Store API key in production. Our SDK will crash if using it in production. Test Store purchases are simulated, do not use Google Play or Amazon store, and generate no revenue. Apps submitted with a Test Store API key will be rejected during App Review."
- "We can't find the cached response, but call has already been retried. Returning result from backend: %s"
- "Could not find ProductDetails for %s \\nThere is a problem with your configuration in Play Store Developer Console. More info here: https://errors.rev.cat/configuring-products"
- "Could not find ProductDetails for %s \\nThere is a problem with your configuration in the RevenueCat dashboard. More info here: https://errors.rev.cat/configuring-products"
- "There's a problem with your configuration. None of the products registered in the RevenueCat dashboard could be fetched from the Play Store.\\nMore information: https://rev.cat/why-are-offerings-empty"
- "There's a problem with your configuration. None of the products registered in the RevenueCat dashboard could be found.\\nMore information: https://rev.cat/why-are-offerings-empty"
- "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or Play Store.\\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\\nMore information: https://rev.cat/why-are-offerings-empty"
- "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard.\\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\\nMore information: https://rev.cat/why-are-offerings-empty"
- "You have configured the SDK with"
- "API key, but there are no"
- "products registered in the RevenueCat dashboard for your offerings."
- "You have configured the SDK with an API key from a store that has no products registered in the RevenueCat dashboard for your offerings."
- "If you don't want to use the offerings system, you can safely ignore this message. To configure offerings and their products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty"
- "Error acknowledging purchase. Will retry next queryPurchases. %s"
- "Skipping updating pending purchase queue since BillingClient is not connected yet."
- "Error consuming purchase. Will retry next queryPurchases. %s"
- "Error finding existing purchase for SKU: %s"
- "Exception received when checking if device can make payments: \\n%s."
- "Internal SDK error -- invalid callback type passed to startProductChange."
- "StoreProduct for a %s purchase must be a %s."
- "There was an error trying to upgrade. BillingResponseCode: %s"
- "Error when querying inapps. %s"
- "Error when querying subscriptions. %s"
- "Invalidating VirtualCurrencies cache."
- "There are no cached VirtualCurrencies."
- "Vending VirtualCurrencies from cache."
- "VirtualCurrencies cache is stale, updating from network."
- "VirtualCurrencies updated from the network."
- "Attempt to update VirtualCurrencies from network failed. Error: %s"
- "Error parsing event from file:"
- "Failed to delete events file in"
- "Mismatching time zone indicator:"
- "Invalid time zone indicator '"
- "Generated by Android Extensions automatically"
- "can't obtain ISO3 language code ("
- "). Falling back to language."
- "OfferingImagePreDownloader won't pre-download images"
- "OfferingImagePreDownloader: starting image download"
- "Error deserializing paywall components data for '"
- "Add-ons are currently only supported for Google subscriptions."
- "Multi-line purchases cannot contain more than 50 products (1 base + 49 add-ons)."
- "Multi-line purchases cannot contain multiple purchases for the same product. Multiple instances for the product"
- "All items in a multi-line purchase must have the same billing period."
- "Super calls with default arguments not supported in this target, function: createConnection"
- "This serializer can be used only with JSON format"
- "Serialization is not supported"
- "Only JSON decoding is supported"
- "Serialization of Map<String, Any> is not supported"
- "Closing accessibility PiP because permission is enabled ("
- "Requested onboarding accessibility PiP: entered="
- "PiP first-frame timeout; entering PiP without a rendered frame"
- "PiP hard-cap reached; opening accessibility settings so the user is not stranded"
- "PiP callback delayed; opening accessibility settings via fallback"
- "Failed to open accessibility settings from PiP"
- "AccessibilitySettingsPipActivity PiP changed: isInPiP="
- "PiP unsupported; opening accessibility settings directly"
- "The Wispr Flow accessibility shortcut is not required for the app to function.\n\nWe recommend keeping it disabled and enabling the \"Use Wispr Flow\" option."
- "Opening dedicated accessibility PiP activity"
- "#activity #auth? #onboard?: new intent received action="
- "Word-limit sheet launch failed for"
- "Destructive migration ran: transcription_history dropped and recreated at version"
- "; local dictation history and un-uploaded rows were lost."
- "Opened at schema version"
- "Warning, low storage. Wispr Flow may run out space during long dictations."
- "AppsFlyer dev key is empty, skipping initialization"
- "Boot detected, delaying AppsFlyer start by"
- "Device has incomplete Configuration API - may experience font rendering issues"
- "Error checking Configuration compatibility"
- "Sentry integrated. This is a test!!!"
- "hold: bindService returned false"
- "hold: bindService threw:"
- "hold: isServiceAttached read failed:"
- "hold: unbindService failed:"
- "Accessibility process died (DeathRecipient)"
- "null bindings (enabledInSettings="
- "reconnect policy read failed; using backoff:"
- "bindService returned false for AccessibilityBridgeService ("
- "Binding to AccessibilityBridgeService"
- "Stale onAccessibilityServiceDestroyed — bridge has rebound to a fresh service; ignoring"
- "FlowAccessibilityService destroyed (callback) — unbinding and reconnecting"
- "onRemoteServiceDestroyed must be called on the Main thread"
- "Failed to register callback:"
- ", isRestrictedBankingApp="
- ", boundsIndependentHash="
- ", axInsertionVerificationEnabled="
- ", surroundingTextNullFallbackEnabled="
- ", genericActionSetTextFallbackEnabled="
- ", insertionExperimentVariant="
- ", imeReacquireSystemSurfacesEnabled="
- ", imeReacquireInCallUiEnabled="
- ", tickTimeNudgeReadOnly="
- "hold: attach stub read failed:"
- "Scheduling reconnect attempt"
- "onBindingDied — rebinding"
- "onNullBinding — accessibility service not yet connected, retrying"
- "onServiceConnected with null binder — accessibility service not ready"
- "Failed to link DeathRecipient:"
- "Connected to accessibility process (deathLinked="
- "Failed to register callback on connect:"
- "onServiceDisconnected — accessibility process died"
- "onServiceDisconnected: no DeathRecipient — handling reconnect here"
- "Health check ping timed out after 1000ms"
- "Health check ping timed out but bridge has rebound; ignoring"
- "Health check failed but bridge has rebound; ignoring:"
- "#auth: auth deep link for"
- "#auth: missing tokens in auth deep link"
- "#auth: ignoring replayed auth deep link"
- "#auth: auth error link refused ("
- "#linkedin: connect callback success"
- "#linkedin: connect callback error reason="
- "#linkedin: connect callback with no outcome segment, ignoring"
- "#deeplink: marketing redirect segments="
- "#auth: no data in the intent"
- "#auth: ignoring the auth link a restored activity relaunched with"
- "#auth: unhandled deeplink"
- "Disabled transition requires a resolved permission change"
- "ghost update tap dropped: channel trySend failed (closed="
- "review-nudge tap dropped: channel trySend failed (closed="
- "in-app update start refused: no ghost surface offers it"
- "Cannot create a mutable snapshot of an read-only snapshot"
- "#auth post-login FlowService start was not issued — see startFlowServiceIfPermitted logs"
- "Your session has expired. Please sign in again."
- "Onboarding reset. Please revoke permissions in Settings to fully reset."
- "#auth client setup starting for successful"
- "AccessibilityRecoveryNotifier: analytics emit failed"
- "Super calls with default arguments not supported in this target, function: emitImpression"
- "Super calls with default arguments not supported in this target, function: postGhostConfirmedRecovery"
- "Alerts when Wispr Flow's accessibility service needs to be (re-)enabled"
- "AccessibilityRecoveryNotifier: failed to cancel ghost prompt"
- "AccessibilityRecoveryNotifier: failed to post ghost recovery prompt"
- "AccessibilityRecoveryNotifier: failed to post recovery prompt"
- "AccessibilityRecoveryNotifier: failed to post unresponsive recovery prompt"
- "Occasional prompts to rate or give feedback on Wispr Flow"
- "ReviewNudgeNotifier: isChannelBlocked check failed"
- "ReviewNudgeNotifier: failed to post review nudge"
- "Weekly word limit and subscription updates"
- "WordLimitNotifier: failed to post"
- "WordLimitNotifier: failed to reconcile"
- "ReviewNudgeNotifier: cancel failed"
- "Uncaught exception in WordLimitNotificationCoordinator scope"
- "Boot reconcile: a11yEnabled="
- "Requested FlowService start after boot/update"
- "Failed to start FlowService (security):"
- "Failed to start FlowService (background-start restricted):"
- "Wispr Flow needs attention"
- "Accessibility service was turned off. Tap to re-enable."
- "Screen unlocked, FlowService not running — evaluating recovery"
- "FlowService recovery start issued on screen unlock"
- "Recovery start failed (security):"
- "Recovery start failed (background restriction):"
- "ghost telemetry emit failed ("
- "ghost telemetry emit failed (android.accessibility.ghost_episode):"
- "ghost telemetry emit failed (accessibility_ghost_episode):"
- "ghost telemetry emit failed (android.accessibility.ghost_recovery_ms):"
- "switch-off metric emit failed:"
- "drainPendingEmits failed:"
- "pending-day array parse failed:"
- "pending-liveness array parse failed:"
- "device-snapshot persist failed:"
- "pending-liveness persist failed:"
- "reconcileOnStart failed:"
- "pending-day persist failed:"
- "audio sharing telemetry emit failed:"
- "auth signal telemetry emit failed:"
- "auth storage telemetry emit failed:"
- "daily rollup emit failed ("
- "daily rollup emit failed (bubble_visibility_daily_by_app):"
- "daily rollup emit failed (bubble_visibility_daily):"
- "daily rollup emit failed (app_downtime):"
- "daily rollup emit failed (app_liveness_session):"
- ", overlayPermissionGranted="
- ", batteryOptimisationExempt="
- "journey log emit failed:"
- "Sentry: finishing dictation.lifecycle transactionId="
- "telemetry gate read failed, defaulting to disabled:"
- "session_unended emit failed:"
- "Tracing error in onAudioAfterCommit:"
- "Tracing error in onAudioIntegrity:"
- "Tracing error in onAudioSilenceDetected:"
- "Bubble visibility outcome"
- "Tracing error in onContextCaptureDropped:"
- "Tracing error in onDictationAttempted:"
- "Tracing error in onDictationRejected:"
- "Sentry: dictation.lifecycle transactionId="
- "Sentry: dictation.lifecycle transaction started"
- "Dictation stopped for transcription"
- "Dictation completed successfully"
- "Tracing error in onEarlyMicDiscarded:"
- "Tracing error in onGestureSuppressed:"
- "Tracing error in onHeadSilence:"
- "Tracing error in onHttpFallbackOutcome:"
- "Tracing error in onMicAcquisitionOutcome:"
- "Clipboard paste fallback"
- "Tracing error in onServerStatus:"
- "Sentry: service.lifecycle transactionId="
- "Sentry: service.lifecycle transaction started"
- "Sentry: finishing service.lifecycle transactionId="
- "Sentry: service.lifecycle transaction finished (reason="
- "Tracing error in onSignInGateEval:"
- "Tracing error in onStreamAbandoned:"
- "Tracing error in onStreamDegraded:"
- "Tracing error in onTapToMicLatency:"
- "Tracing error in onTextInsertionOutcome:"
- "file transcribe telemetry emit failed:"
- ", isPowerSaveAtRecovery="
- ", batteryOptExemptAtRecovery="
- "mic permission sheet telemetry emit failed:"
- "tls telemetry emit failed:"
- "lifecycle transition failed:"
- "appUpdateInfo failed: reason="
- "startUpdateFlowForResult threw"
- "unregisterListener threw"
- "appUpdateInfo threw before start"
- "Unexpected error accessing fontWeightAdjustment"
- "fontWeightAdjustment field does not exist in Configuration class"
- "Cannot access fontWeightAdjustment field"
- "fontWeightAdjustment field not found on API"
- "but missing Configuration.fontWeightAdjustment"
- "Unexpected error resetting fontWeightAdjustment"
- "Cannot reset fontWeightAdjustment: field does not exist"
- "Cannot reset fontWeightAdjustment: field not accessible"
- "Cannot reset fontWeightAdjustment: field not found on API"
- "In-app message clicked with deliveryId:"
- "Error occurred on message:"
- "In-app message shown with deliveryId"
- "ModuleMessagingInApp not initialized"
- "GistModelActivity Message Shown:"
- "GistModelActivity onCreate:"
- "Displaying modal for message:"
- "GistModalActivity onCreate: ModuleMessagingInApp not initialized"
- "GistModelActivity finish"
- "GistModelActivity finish: binding not initialized, finishing immediately"
- "GistModelActivity onDestroy"
- "GistModelActivity Size changed:"
- "GistSdk skipping polling - SSE is active (sseEnabled="
- "GistSdk starting polling (sseEnabled="
- "Activity paused, stopping polling"
- "GistSdk Activity resumed"
- "SSE enabled for identified user, stopping polling"
- "User identified with SSE enabled, stopping polling"
- "Current anonymous id is already set to:"
- ", ignoring new anonymous id"
- "Setting anonymous id to:"
- "Current user id is already set to:"
- "GistModelActivity finish animation completed"
- "GistModelActivity Message Animation Completed:"
- "Error while creating EngineWebView:"
- "EngineWebView onLifecyclePaused"
- "EngineWebView onLifecycleResumed"
- "Resuming timeout timer after lifecycle resume"
- "Cleaning up EngineWebView"
- "EngineWebView is still attached to parent, skipping cleanup"
- "Removing WebView from parent before cleanup"
- "Detaching JavaScript interface from EngineWebView"
- "Stopping EngineWebView loading"
- "Error while releasing resources:"
- "Engine render for message:"
- "Rendering message with URL:"
- "Lifecycle owner not found, attaching interface to WebView manually"
- "Received event from WebView:"
- "JavaScript execution result:"
- "// Post the JSON message to the current frame's listeners\n                        // Ensures internal JavaScript communication via window.addEventListener('message') remains functional\n                        window.postMessage("
- ", '*');\n                        \n                        // Override window.parent.postMessage to route messages to the native Android interface\n                        // This is necessary only for legacy message because WebView can only attach one native interface \n                        // and we have already added it as appInterface.\n                        window.parent.postMessage = function(message) {\n                            window.appInterface.postMessage(JSON.stringify(message));\n                        }"
- "Message global timeout, cancelling display."
- "Error parsing in-app overlay color"
- "ModalMessageParser: Message is null or empty"
- "Required value was null."
- "ModalMessageParser: Failed to parse modal message with error:"
- "Error notifying inbox listener:"
- "Unhandled action received:"
- "Store: state changes after action:"
- "Store: no state changes after action"
- "Anonymous message dismissed:"
- "Failed to mark anonymous message as dismissed:"
- "Persistent message dismissed, logging view for message:"
- "Fetching in-app messages after message dismissal"
- "Message dismissed, not logging view for message:"
- "Anonymous message displayed:"
- "Message shown, logging view for message:"
- "Persistent message shown, not logging view for message:"
- "A message is already being shown or cancelled"
- "Store: state before reducer:"
- "Skipping inbox message update for"
- "- message not found in state"
- "- already in desired state (opened="
- "No message matched the criteria."
- "because route does not match current route:"
- "application/json; charset=utf-8"
- "Creating new notification channel id:"
- "Deep link handled by host app callback implementation"
- "Deep link handled by internal host app navigation"
- "Deep link handled by opening default host app"
- "Deep link handled by external app"
- "Deep link was not handled"
- "Failed to handle push click:"
- "Checking Google Play Service availability check failed with error: :"
- "Google Play Services is available for this device"
- "Google Play Services is NOT available for this device with result:"
- "Handling push notification deep link with payload:"
- "Notification channel importance level invalid:"
- "Intent is null, cannot process notification click"
- "Notification channel already exists id:"
- "Received message but auto tracking is disabled"
- "Received CIO push message"
- "Received duplicate message with deliveryId:"
- "Push message received is empty"
- "Received new message with deliveryId:"
- "Received non CIO push message, ignoring message"
- "- Received notification for message:"
- "Received message with empty deliveryId"
- "Showing notification for message:"
- "Tracking push message delivered with deliveryId:"
- "Tracking push message opened with payload:"
- "Failed to get device token with error:"
- "Getting current device token from Firebase messaging on app launch"
- "Got current device token:"
- "Payload is null, cannot handle notification intent"
- "No supporting application found for link received in push notification:"
- "No supporting activity found in host app for link received in push notification"
- "Failed to create default settings for SettingsSessionManager. You might have to provide a custom settings instance or a custom session manager. Learn more at https://github.com/supabase-community/supabase-kt/wiki/Session-Saving"
- "Session expired. Refreshing session..."
- "Couldn't reach Supabase. Either the address doesn't exist or the network might not be on. Retrying in"
- "Couldn't refresh session due to an internal server error. Retrying in"
- "Couldn't refresh session. The refresh token may have been revoked. Clearing session (Status code"
- ", auto refresh is set to"
- "Session saved to storage (no auto refresh)"
- "Session imported successfully."
- "Session is under the threshold date. Refreshing session..."
- "Session saved to storage (auto refresh enabled)"
- "Session imported successfully. Starting auto refresh..."
- "Initializing Auth plugin..."
- "Session not found. This can happen if the user was logged out or deleted."
- "Setting session status to"
- "Stopping auto refresh for current session"
- "Couldn't decode payload as"
- "No access token available"
- "Trying to re-load session from storage..."
- "Cancelling auto refresh because app is switching to the background"
- "Received session not found api error. Clearing session..."
- "Loading session from storage..."
- "Successfully loaded session from storage!"
- "No session found in storage."
- "Session expired while trying to refresh the session. Updating status..."
- "No session found, not starting auto refresh"
- "Session found, auto refresh started"
- "The size must be greater than 0"
- "Attempted to add null object to queue"
- "VM already shutting down"
- "enableShutdownHook is disabled."
- "SpotlightIntegration enabled."
- "SpotlightIntegration is not enabled. BeforeEnvelopeCallback is already set or spotlight is not enabled."
- "default UncaughtExceptionHandler class='"
- "Attempt to register a UncaughtExceptionHandlerIntegration twice."
- "UncaughtExceptionHandlerIntegration enabled: %s"
- "UncaughtExceptionHandlerIntegration installed."
- "UncaughtExceptionHandlerIntegration removed."
- "Found no UncaughtExceptionHandler to remove."
- "Cycle detected in UncaughtExceptionHandler chain while removing handler."
- "Uncaught exception received."
- "Timed out waiting to flush event to disk before crashing. Event: %s"
- "Error sending uncaught exception to Sentry."
- "Invoking inner uncaught exception handler."
- "Event was cached so not applying data relevant to the current app execution/version: %s"
- "Cache dir is not set, not moving the previous session."
- "Session tracking is disabled, bailing from previous session mover."
- "Unable to decode baggage key value pair %s"
- "Unable to decode baggage header %s"
- "Not adding baggage value %s as the total number of list members would exceed the maximum of %s."
- "Not adding baggage value %s as the total header value length would exceed the maximum of %s."
- "Unable to encode baggage key value pair (key=%s,value=%s)."
- "Error when serializing Date"
- "Error when serializing TimeZone"
- "Failed serializing unknown object."
- "Only using filter string for String comparison as it could not be parsed as regex: %s"
- "Missing required field \"span_id\""
- "Missing required field \"trace_id\""
- "Error when deserializing SentryLevel"
- "Missing required field \""
- "Missing required field \"event_id\""
- "Missing required field \"items\""
- "Missing required field \"value\""
- "Missing required field \"name\""
- "Missing required field \"type\""
- "Missing required field \"timestamp\""
- "Missing required field \"level\""
- "Missing required field \"body\""
- "Error when deserializing ProfileLifecycle:"
- "Unsupported rrweb event type %s"
- "Unsupported rrweb incremental snapshot type %s"
- "parentSpanId is required"
- "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan."
- "Dropping idle transaction %s because it has no child spans"
- "Instance is disabled and this 'configureScope' call is a no-op."
- "Error in the 'configureScope' callback."
- "The transaction is already finished. Status %s cannot be set"
- "The transaction is already finished. Description %s cannot be set"
- "The transaction is already finished. Throwable cannot be set"
- "The transaction is already finished. Data %s cannot be set"
- "Failed to schedule finish timer"
- "No timestamp set for breadcrumb"
- "Failed to parse Sentry Proxy port:"
- "envelopeCache is required"
- "transportGate is required"
- "The span is already finished. Measurement %s cannot be set"
- "Screenshot is 0 bytes, not attaching the image."
- "Compressing bitmap failed."
- "Failed to serialize profiling trace data"
- "Profiling trace file is empty"
- "Dropping profiling trace data, because the file '"
- "Could not serialize serializable"
- "Couldn't attach the attachment"
- ".\nPlease check that either bytes, serializable, path or provider is set."
- "Duplicate Exception detected. Event %s will be discarded."
- "Event deduplication is disabled."
- "Event %s has been dropped due to multi-threaded deduplication"
- "Could not serialize replay recording"
- "Error in the 'TracesSamplerCallback' callback."
- "SentryOptions is required."
- "throwable cannot be null"
- "Release is not set on SentryOptions. Session could not be started"
- "The BeforeBreadcrumbCallback callback threw an exception. Exception details will be added to the breadcrumb."
- "Breadcrumb was dropped by beforeBreadcrumb"
- "transactionName is required"
- "Failed to serialize profile chunk"
- "Profile conversion failed"
- "No ProfileConverter available, dropping chunk."
- "Dropping profile chunk, because the file '"
- "Dropping attachment with filename '%s', because the size of the passed bytes with %d bytes is bigger than the maximum allowed attachment size of %d bytes."
- "ISerializer is required."
- "stop collecting performance info for"
- "stop collecting all performance info for transactions"
- "No collector found. Performance stats will not be captured during transactions."
- "stop collecting performance info for transactions %s (%s)"
- "Serialization task failed"
- "Failed to add breadcrumb to file queue"
- "Breadcrumb data is not serializable."
- "Error retrieving Choreographer instance. Slow and frozen frames will not be reported."
- "Envelope sent to spotlight: %d"
- "An exception occurred while submitting the envelope to the Sentry server."
- "SentryOptions are required to send envelopes."
- "An exception occurred while creating the connection to spotlight."
- "ShutdownHookIntegration installed."
- "Scopes requires a DSN to be instantiated. Considering using the NoOpScopes if no DSN is available."
- "Instance is disabled and this 'close' call is a no-op."
- "Failed to close the integration {}."
- "Failed to submit executor service shutdown task during restart. Shutting down synchronously."
- "Error while closing the Scopes."
- "Instance is disabled and this 'flush' call is a no-op."
- "Error in the 'client.flush'."
- "Instance is disabled and this 'getSpan' call is a no-op."
- "Instance is disabled and this 'setUser' call is a no-op."
- "Instance is disabled and this 'setTag' call is a no-op."
- "setTag called with null parameter."
- "Instance is disabled and this 'endSession' call is a no-op."
- "Instance is disabled and this 'startSession' call is a no-op."
- "Session could not be started."
- "Instance is disabled and this 'addBreadcrumb' call is a no-op."
- "addBreadcrumb called with null parameter."
- "Instance is disabled and this 'captureEnvelope' call is a no-op."
- "Error while capturing envelope."
- "Instance is disabled and this 'getTransaction' call is a no-op."
- "profilingContinuousData is required"
- "Instance is disabled and this 'captureTransaction' call is a no-op."
- "Error while capturing profile chunk with id:"
- "Instance is disabled and this 'captureReplay' call is a no-op."
- "Error while capturing replay"
- "Instance is disabled and this 'captureMessage' call is a no-op."
- "Error while capturing message:"
- "Instance is disabled and this 'captureEvent' call is a no-op."
- "Error while capturing event with id:"
- "Instance is disabled and this 'startTransaction' returns a no-op."
- "Returning no-op for span origin %s as the SDK has been configured to ignore it"
- "Returning no-op for instrumenter %s as the SDK has been configured to use instrumenter %s"
- "Tracing is disabled and this 'startTransaction' returns a no-op."
- "Instance is disabled and this 'captureException' call is a no-op."
- "captureException called with null parameter."
- "Error while capturing exception:"
- "Transaction %s was dropped due to sampling decision."
- "Error while capturing transaction with id:"
- "Transaction: %s is not finished and this 'captureTransaction' call is a no-op."
- "Started processing cached files from %s"
- "Cache dir %s is null or is not a directory."
- "Processing %d items from cache dir %s"
- "File '%s' has already been processed so it will not be processed again."
- "DirectoryProcessor, rate limiting active."
- "Finished processing cached files from %s"
- "Prewarm task rejected from"
- "Exception while awaiting on lock."
- "No cached dir path is defined in options."
- "SentryOptions is required"
- "No outbox dir path is defined in options."
- "No cache dir path is defined in options."
- ", formTitle='Report a Bug', submitButtonLabel='Send Bug Report', cancelButtonLabel='Cancel', nameLabel='Name', namePlaceholder='Your Name', emailLabel='Email', emailPlaceholder='your.email@example.org', isRequiredLabel=' (Required)', messageLabel='Description', messagePlaceholder='What's the bug? What did you expect?'}"
- "Failed to clear breadcrumbs from file queue"
- "Tracing is disabled and app start profiling will not start."
- "Unable to create app start profiling config file."
- "Invalid DSN: No public key provided."
- "Invalid DSN: A Project Id is required."
- "string: %s could not calculate its hash"
- "SHA-1 isn't available to calculate the hash."
- "Profiling lifecycle is set to TRACE but tracing is disabled. Profiling will not be started automatically."
- "is not valid. Use values between 0.0 and 1.0."
- "is not valid. Use null to disable or values between 0.0 and 1.0."
- "is not valid. Use null to disable or values >= 0.0 and <= 1.0."
- "Failed to deserialize object in map."
- "Error when deserializing millis timestamp format."
- "Error deserializing unknown key: %s"
- "Current token is not an object"
- "Failed to deserialize object in list."
- "Envelope reader is required."
- "File '%s' should be ignored."
- "Stream from path %s resulted in a null envelope."
- "Error processing envelope."
- "Invalid sample rate parsed from TraceContext: %s"
- "Unable to parse sample rate from TraceContext: %s"
- "Processing Envelope with %d item(s)"
- "Timed out waiting for event id submission: %s"
- "Item %d is being captured."
- "Item %d of has a different event id (%s) to the envelope header (%s)"
- "Item %d of type %s returned null by the parser."
- "%s item %d is being captured."
- "Timed out waiting for item type submission: %s"
- "Envelope had a failed capture at item %d. No more items will be sent."
- "integration is required."
- "The Sentry SDK has been configured with mixed versions. Expected %s to match core SDK version %s but was %s"
- "Envelope has invalid data following an item."
- "Invalid length for item at index '"
- "Invalid envelope. Item at index '"
- "'. has no header delimiter."
- "Envelope header is null."
- "Envelope contains no header."
- "Error in the 'OptionsConfiguration.configure' callback."
- "You are running Android. Please, use SentryAndroid.init."
- "Sentry has been already initialized. Previous configuration will be overwritten."
- "Failed to call the executor. Lazy fields will not be loaded. Did you call Sentry.close()?"
- "Failed to move previous session."
- "Failed to register the integration"
- "Failed to notify options observers."
- "Failed to finalize previous session."
- "Failed to call the executor. App start profiling config will not be changed. Did you call Sentry.close()?"
- "Using openTelemetryMode %s"
- "This init call has been ignored due to priority being too low."
- "Initializing SDK with DSN: '%s'"
- "cacheDirPath is null, returning NoOpEnvelopeCache"
- "Failed to call the executor. Old profiles will not be deleted. Did you call Sentry.close()?"
- "Build tool found: %s, version %s"
- "Distribution org slug found: %s"
- "Distribution project slug found: %s"
- "Distribution org auth token found"
- "Distribution build configuration found: %s"
- "Creating a fallback directory for profiling failed in"
- "No continuous profiler provider found, using NoOpContinuousProfiler"
- "Failed to load continuous profiler provider, using NoOpContinuousProfiler"
- "Could not load profiler, profiling will be disabled. If you are using Spring or Spring Boot with the OTEL Agent profiler init will be retried."
- "Failed to create default profiling traces directory"
- "No profile converter provider found, using NoOpProfileConverter"
- "Failed to load profile converter provider, using NoOpProfileConverter"
- "Could not load profile converter. If you are using Spring or Spring Boot with the OTEL Agent, profile converter init will be retried."
- "Continuous profiler is enabled %s mode: %s"
- "openTelemetryMode has been inferred from AUTO to AGENT"
- "openTelemetryMode has been inferred from AUTO to AGENTLESS"
- "openTelemetryMode has been inferred from AUTO to AGENTLESS_SPRING"
- "Failed to load Sentry configuration from classpath resource: %s"
- "Skipping setting %s as ignored-exception-for-type. Reason: %s does not extend Throwable"
- "Skipping setting %s as ignored-exception-for-type. Reason: %s class is not found"
- "DSN is required. Use empty string or set enabled to false in SentryOptions to disable SDK."
- "after trying to capture it"
- "Failed to delete '%s' %s"
- "File not deleted since retry was marked. %s."
- "File '%s' doesn't match extension expected."
- "File '%s' cannot be deleted so it will not be processed."
- "Failed to deserialize cached envelope %s"
- "Timed out waiting for envelope submission."
- "Failed to capture cached envelope %s"
- "I/O on file '%s' failed."
- "File '%s' cannot be found."
- "Error deserializing envelope."
- "The SentryEnvelope object is required."
- "Failed to create envelope item. Dropping it."
- "Error when deserializing"
- "Crash marker file has %s timestamp."
- "Error converting the crash timestamp."
- "Error reading the crash marker file."
- "Cache dir is not set, not finalizing the previous session."
- "Session tracking is disabled, bailing from previous session finalizer."
- "Timed out waiting to flush previous session to its own file in session finalizer."
- "Current session is not ended, we'd need to end it."
- "Crash marker file exists, last Session is gonna be Crashed."
- "Failed to delete the crash marker file. %s."
- "Error processing previous session."
- "Failed to delete the previous session file."
- "^[ \\t]*([0-9a-f]{32})-([0-9a-f]{16})(-[01])?[ \\t]*$"
- "FragmentLifecycleIntegration installed."
- "FragmentLifecycleIntegration removed."
- "Timeout waiting for Sentry NDK library to load"
- "Thread interrupted while waiting for NDK libs to be loaded"
- "DSN is required for sentry-ndk"
- "outbox path is required for sentry-ndk"
- "Scope sync setUser has an error."
- "Scope sync setTag(%s) has an error."
- "Scope sync addBreadcrumb has an error."
- "Scope sync setTrace failed."
- "Scope sync removeTag(%s) has an error."
- "Replay id is not set, not capturing for event"
- "Failed to submit task ReplayIntegration.finalize_previous_replay to executor"
- "Session replay is disabled, no sample rate specified"
- "Session replay is already being recorded, not starting a new one"
- "Session replay is not started, full session was not sampled and onErrorSampleRate is not specified"
- "Failed to post the capture runnable, main looper is shutting down."
- "Failed to delete replay frame: %s"
- "SentryOptions.cacheDirPath is not set, session replay is no-op"
- "No ongoing segment found for replay: %s"
- "No frames found for replay: %s, deleting the replay"
- "Incorrect segment values found for replay: %s, deleting the replay"
- "Capturing screenshot, isCapturing: %s"
- "ScreenshotRecorder is paused, not capturing screenshot"
- "Capturing screenshot, contentChanged: %s, lastCaptureSuccessful: %s"
- "Window is invalid, not capturing screenshot"
- "Failed to capture replay recording"
- "Root view is invalid, not capturing screenshot"
- "Not capturing frames, recording is not running."
- "Failed to capture a frame"
- "Posting the capture runnable again, frame rate is"
- "Resuming the capture runnable."
- "Failed to post the capture runnable, main looper is not ready."
- "Root view does not have a phone window, skipping."
- "Failed to execute task CaptureStrategy.runInBackground"
- "Not capturing replay for crashed event, will be captured on next launch"
- "Replay wasn't sampled by onErrorSampleRate, not capturing for event"
- "Not converting to session mode, because the process is about to terminate"
- "Recorder config is not set, not creating segment for task:"
- "No captured frames, skipping generating a video segment"
- "Unable to decode bitmap and encode it into a video, skipping frame"
- "Generated a video with no frames, not capturing a replay segment"
- "Segment timestamp is not set, not recording frame"
- "Not capturing segment, because the app is terminating, will be captured on next launch"
- "Recorder config is not set, not capturing a segment"
- "Session replay deadline exceeded (1h), stopping recording"
- "Replay is already running in 'session' mode, not capturing for event"
- "Failed to delete replay segment: %s"
- "Error dispatching touch event"
- "Window is invalid, not tracking gestures"
- "Window was null in stopGestureTracking"
- "Canvas Strategy already closed, skipping picture render"
- "Canvas Strategy already closed, skipping pixel copy request"
- "Canvas Strategy: picture render failed"
- "CanvasStrategy is closed, ignoring capture result"
- "Canvas Strategy: PixelCopy failed with code"
- "Canvas Strategy: failed to post runnable"
- "PixelCopyStrategy is closed, skipping masking"
- "PixelCopyStrategy is closed, not capturing screenshot"
- "[Encoder]: sending EOS to encoder"
- "[Encoder]: no output available, spinning to await EOS"
- "[Encoder]: encoder output format changed:"
- "[Encoder]: unexpected result from encoder.dequeueOutputBuffer:"
- "[Encoder]: ignoring BUFFER_FLAG_CODEC_CONFIG"
- "[Encoder]: reached end of stream unexpectedly"
- "[Encoder]: end of stream reached"
- "Failed to properly release video encoder"
- "Encoder doesn't support the provided bitRate:"
- ", the value will be clamped to the closest one"
- "Could not retrieve MediaCodec info"
- "Error retrieving semantics information from Compose tree. Most likely you're using\nan unsupported version of androidx.compose.ui:ui. The supported\nversion range is 1.5.0 - 1.8.0.\nIf you're using a newer version, please open a github issue with the version\nyou're using, so we can add support for it."
- "INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)"
- "Backpressure monitor reschedule task rejected"
- "Health check positive, reverting to normal sampling."
- "Health check negative, downsampling with a factor of %d"
- "Cache dir is not set, cannot delete from scope cache"
- "Deleting %s from scope cache"
- "Cache dir is not set, cannot read from scope cache"
- "Error reading entity from scope cache: %s"
- "Cache dir is not set, cannot store in scope cache"
- "Error persisting entity: %s"
- "Discarding envelope from cache: %s"
- "Envelope was not cached or could not be deleted: %s"
- "The directory for caching files is inaccessible.: %s"
- "Previous session file already exists, deleting it."
- "Unable to delete previous session file: %s"
- "Moving current session to previous session."
- "Unable to move current session to previous session."
- "Error moving current session to previous session."
- "Failed to deserialize the envelope."
- "Failed to deserialize the session."
- "Timed out waiting for previous session to flush."
- "Overwriting session to offline storage: %s"
- "Error writing Session to offline storage: %s"
- "Error while reading cached envelope from file"
- "Envelope file '%s' disappeared while converting all cached files to envelopes."
- "Cache folder if full (respecting maxSize). Rotating files"
- "File can't be deleted: %s"
- "Session %s has 2 times the init flag."
- "Failed to create new envelope item for the session %s"
- "Failed to serialize the new envelope to the disk."
- "Current envelope doesn't exist."
- "Previous session is not ended, we'd need to end it."
- "Abnormal exit happened before previous session start, not ending the session."
- "Native crash exit happened before previous session start, not ending the session."
- "No previous session file to end."
- "Item of type %s returned null by the parser."
- "Current envelope has a different envelope type %s"
- "Current envelope %s is empty"
- "Crash marker file exists, crashedLastRun will return true."
- "Not adding Envelope to offline storage because it already exists: %s"
- "Adding Envelope to offline storage: %s"
- "Overwriting envelope to offline storage: %s"
- "Error writing Envelope %s to offline storage"
- "Error writing the crash marker file to the disk"
- "Unable to read serialized breadcrumbs from QueueFile"
- "Serialization task could not be scheduled"
- "No elements in EmptyIterator!"
- "Error reading entity from scope cache"
- "Copied insufficient number of bytes!"
- "Cannot remove more elements ("
- ") than present in queue ("
- "Cannot remove negative ("
- "File is corrupt; length stored in header ("
- "File is truncated. Expected length:"
- "Error when deserializing TimeZone"
- "Missing required field \"message\""
- "Missing required field \"version\""
- "Missing required field \"result\""
- "Missing required field \"flag\""
- "The application context is required."
- "Failed to parse form data:"
- "Reading file failed, because size located at '%s' with %d bytes is bigger than the maximum allowed size of %d bytes."
- "failed, because can't read the file."
- "failed, because it's not a file."
- "Not initializing Sentry because mixed SDK versions have been detected."
- "Sentry SDK has detected a mix of versions. This is not supported and likely leads to crashes. Please always use the same version of all SDK modules (dependencies). See"
- "Error traversing Compose tree. Most likely you're using an unsupported version of\nandroidx.compose.ui:ui. The minimum supported version is 1.5.0. If it's a newer\nversion, please open a github issue with the version you're using, so we can add\nsupport for it."
- "Truncated exception stack frames of event %s"
- "Truncated thread stack frames for event %s"
- "[Failed to decode bytes,"
- "timestamp is not ISO format"
- "timestamp is not millis format"
- "Exception while awaiting for flush in BlockingFlushHint"
- "Failed to load (UnsatisfiedLinkError)"
- "SentryEnvelopeHeader is required."
- "SentryEnvelope items are required."
- "Unable to record lost event."
- "Error getting Proguard UUIDs."
- "Debug Meta Data Properties loaded from %s"
- "Unable to restore counts from previous client report."
- "Unable to parse lost logs envelope item."
- "Unable to parse lost metrics envelope item."
- "Unable to record lost envelope item."
- "Attaching client report to envelope."
- "Unable to attach client report to envelope."
- "Unable to record lost envelope."
- "Numeric values must be finite, but was"
- "Unable to detect modules via manifest files."
- "Extracted %d modules from resources."
- "Error extracting modules."
- "Access to resources failed."
- "Access to resources denied."
- "Instance is disabled and this 'metrics' call is a no-op."
- "Sentry Metrics is disabled and this 'metrics' call is a no-op."
- "Error while capturing metrics event"
- "Instance is disabled and this 'logger' call is a no-op."
- "Sentry Log is disabled and this 'logger' call is a no-op."
- "Error while running log through String.format"
- "Error while capturing log event"
- "Failed to flush log events"
- "Logs batch processor flush task rejected"
- "Failed to flush metrics events"
- "Capturing metrics failed."
- "Metrics batch processor flush task rejected"
- "Failed to read http response body for Network Details:"
- "HTTP Client Error with status code:"
- "traceContext is required"
- "String representation of SentryId has either 32 (UUID no dashes) or 36 characters long (completed UUID). Received:"
- "Marking envelope submission result: %s"
- "The transport failed to send the envelope with response code"
- "Disk flush envelope fired"
- "Not firing envelope flush as there's an ongoing transaction"
- "Sending the event failed."
- "Envelope submission failed"
- "Failed to shutdown the async connection async sender  within"
- "ms. Trying to force it now."
- "Thread interrupted while closing the connection."
- "Failed to wait till idle"
- "Captured Envelope is already cached"
- "%d envelope items will be dropped due rate limiting."
- "Envelope discarded due all items rate limited."
- "Disk flush envelope fired due to rate limit"
- "Failed to obtain error message while analyzing send failure."
- "Envelope sent successfully."
- "Request failed, API returned %s"
- "Error reading and logging the response stream"
- "Submit rejected by thread pool executor"
- "Could not calculate size of serializable"
- "Expected END_ARRAY but was"
- "Expected END_OBJECT but was"
- "Expected a string but was"
- "Unterminated escape sequence"
- "Expected a boolean but was"
- "Expected a double but was"
- "JSON forbids NaN and infinities:"
- "Expected BEGIN_ARRAY but was"
- "Expected BEGIN_OBJECT but was"
- "Use JsonReader.setLenient(true) to accept malformed JSON"
- "JSON must have only one top-level value."
- "SentryAndroidOptions is required"
- "ActivityBreadcrumbsIntegration enabled: %s"
- "ActivityBreadcrumbIntegration installed."
- "ActivityBreadcrumbsIntegration removed."
- "Failed to call the executor. Time to full display span will not be finished automatically. Did you call Sentry.close()?"
- "ActivityLifecycleIntegration installed."
- "ActivityLifecycleIntegration removed."
- "AnrIntegration enabled: %s"
- "Cache dir is not set, unable to process ANRs"
- "Failed to start ANR processor."
- "AnrV2Integration installed."
- "AnrV2Integration removed."
- "AppComponentsBreadcrumbsIntegration enabled: %s"
- "AppComponentsBreadcrumbsIntegration installed."
- "ComponentCallbacks2 is not available."
- "It was not possible to unregisterComponentCallbacks"
- "AppComponentsBreadcrumbsIntegration removed."
- "Failed to submit app components breadcrumb task"
- "enableSessionTracking enabled: %s"
- "enableAppLifecycleBreadcrumbs enabled: %s"
- "AppLifecycleIntegration installed."
- "AppLifecycleIntegration removed."
- "Null given as a path to EnvelopeFileObserverIntegration. Nothing will be registered."
- "Registering EnvelopeFileObserverIntegration for path: %s"
- "Failed to start EnvelopeFileObserverIntegration on executor thread."
- "EnvelopeFileObserverIntegration removed."
- "EnvelopeFileObserverIntegration installed."
- "Failed to initialize EnvelopeFileObserverIntegration."
- "NdkIntegration enabled: %s"
- "NdkIntegration installed."
- "Failed to initialize SentryNdk."
- "Failed to invoke the SentryNdk.init method."
- "Failed to close SentryNdk."
- "Failed to invoke the SentryNdk.close method."
- "NetworkBreadcrumbsIntegration enabled: %s"
- "BuildInfoProvider is required"
- "SentryDateProvider is required"
- "NetworkBreadcrumbsIntegration installed."
- "NetworkBreadcrumbsIntegration not installed."
- "attachScreenshot is disabled."
- "Activity window is null, not taking screenshot."
- "DecorView is null, not taking screenshot."
- "Root view is null, not taking screenshot."
- "Taking screenshot using PixelCopy failed."
- "Taking screenshot failed."
- "View's width and height is zeroed, not taking screenshot."
- "Activity isn't valid, not taking screenshot."
- "Startup Crash marker exists, blocking flush."
- "Synchronous send timed out, continuing in the background."
- "SendCachedEnvelopeIntegration installed."
- "Failed to call the executor. Cached events will not be sent"
- "Failed to call the executor. Cached events will not be sent. Did you call Sentry.close()?"
- "An applicationId is required to fulfill the manifest placeholder."
- "App. Context from ContentProvider is null"
- "Failed to read auto-init from android manifest metadata."
- "App start profiling was not sampled. It will not start."
- "App start continuous profiling started."
- "App start profiling started."
- "Unable to deserialize the SentryAppStartProfilingOptions. App start profiling will not start."
- "Profiling is not enabled. App start profiling will not start."
- "Error reading app start profiling config file."
- "App start profiling config file not found."
- "SystemEventsBreadcrumbsIntegration enabled: %s"
- "SystemEventsBreadcrumbsIntegration removed."
- "Failed to start SystemEventsBreadcrumbsIntegration on executor thread."
- "TombstoneIntegration enabled: %s"
- "Cache dir is not set, unable to process Tombstones"
- "Failed to start tombstone processor."
- "TombstoneIntegration installed."
- "TombstoneIntegration removed."
- "UserInteractionIntegration enabled: %s"
- "UserInteractionIntegration installed."
- "androidx.core is not available, UserInteractionIntegration won't be installed"
- "UserInteractionIntegration removed."
- "Window was null in startTracking"
- "Window was null in stopTracking"
- "attachViewHierarchy is disabled."
- "Missing activity for view hierarchy snapshot."
- "Missing window for view hierarchy snapshot."
- "Missing decor view for view hierarchy snapshot."
- "Failed to process view hierarchy."
- "AppState failed to get Lifecycle and could not install lifecycle observer."
- "AppState could not register lifecycle observer"
- "androidx.lifecycle is not available, some features might not be properly working,e.g. Session Tracking, Network and System Events breadcrumbs, etc."
- "Failed to create breadcrumbs queue"
- "Transaction '%s' won't be bound to the Scope since there's one already in there."
- "The context is required."
- "Could not generate distinct Id."
- "cacheDirPath must not be null"
- "Device info caching task rejected."
- "options.getFrameMetricsCollector is required"
- "Error getting installationId."
- "The event is not Backfillable, but has been passed to BackfillingEventProcessor, skipping."
- "Thread must be provided."
- "Error getting DisplayMetrics."
- "The event is Backfillable, but should not be enriched, skipping."
- "Not capturing replay for ANR %s due to not being sampled."
- "Error parsing replay sample rate."
- "Failed to parse release from scope cache: %s"
- "Error getting split apks info."
- "Error getting side loaded info."
- "%s key of the %s action threw an error."
- "No tombstone InputStream available for ApplicationExitInfo from %s"
- "Failed to parse tombstone from %s: %s"
- "Failed to parse ANR thread dump"
- "Failed to read ANR thread dump"
- "Not reporting ANR event as there was no thread dump for the ANR %s"
- "Sentry Android SDK failed to parse system thread dump for this ANR. We recommend enabling [SentryOptions.isAttachAnrThreadDump] option to attach the thread dump as plain text and report this issue on GitHub."
- "Timed out waiting to flush %s event to disk. Event: %s"
- "Failed to retrieve ActivityManager."
- "No records in historical exit reasons."
- "Timed out waiting to flush previous session to its own file."
- "No %ss have been found in the historical exit reasons list."
- "Latest %s happened too long ago, returning early."
- "Latest %s has already been reported, returning early."
- "%s happened too long ago %s."
- "%s has already been reported %s."
- "SDK is rate limited. Stopping profiler."
- "Profiler was not started due to sampling decision."
- "Profiler is already running."
- "Disabling profiling because no profiling traces dir path is defined in options."
- "Disabling profiling because trace rate is set to %d"
- "Device is offline. Stopping profiler."
- "Failed to schedule profiling chunk finish. Did you call Sentry.close()?"
- "An error occurred while collecting a profile chunk, and it won't be sent."
- "Failed to send profile chunks."
- "Profile chunk finished. Starting a new one."
- "The ILogger object is required."
- "Android SDK built for x86"
- "Error checking whether application is running in an emulator."
- "Unable to read /proc/self/stat file. Disabling cpu collection."
- "Error parsing /proc/self/stat file."
- "The options object is required."
- "DSN is required. Use empty string to disable SDK."
- "Sentry enabled flag set to false or DSN is empty: disabling sentry-android"
- "Retrieving configuration from AndroidManifest.xml"
- "Failed to read configuration from android manifest metadata."
- "Error getting device family."
- "Error getting MemoryInfo."
- "Error getting package info."
- "Failed to retrieve device info"
- "Failed to retrieve os system"
- "Failed to submit log flush in onBackground()"
- "Exception while attempting to read kernel information"
- "The BuildInfoProvider is required."
- "The Runtime is required."
- "Error when trying to check if root file %s exists."
- "Error when trying to check if SU exists."
- "SU isn't found on this Device."
- "%s package isn't installed."
- "Error getting device battery level."
- "Error getting device charging state."
- "No device orientation available (ORIENTATION_SQUARE|ORIENTATION_UNDEFINED)"
- "Error getting device orientation."
- "Error getting the device's boot time."
- "Error getting battery temperature."
- "Failed to submit metrics flush in onBackground()"
- "Outbox path is null, the startup crash marker file does not exist"
- "Failed to delete the startup crash marker file. %s."
- "Error reading/deleting the startup crash marker file on the disk"
- "onEvent fired for EnvelopeFileObserver with event type %d on path: %s for file %s."
- "ActivityLifecycle, FragmentLifecycle and UserInteraction Integrations need an Application class to be installed."
- "TracesFilesDirPath is required"
- "SentryFrameMetricsCollector is required"
- "Error while stopping profiling:"
- "Trace file does not exists"
- "Disabling profiling because intervaUs is set to %d"
- "Profiling has already started..."
- "Failed to call the executor. Profiling will not be automatically finished. Did you call Sentry.close()?"
- "Unable to start a profile:"
- "NetworkCapabilities is required"
- "The ISentryExecutorService is required."
- "Transaction %s (%s) finished."
- "Transaction %s (%s) finished, but was not currently being profiled. Skipping"
- "Profiling is disabled in options."
- "A profile is already running. This profile will be ignored."
- "SystemEventsBreadcrumbsIntegration installed."
- "Failed to initialize SystemEventsBreadcrumbsIntegration."
- "SendCachedEnvelopeIntegration, not trying to send after closing."
- "SendCachedEnvelopeIntegration, no connection."
- "SendCachedEnvelopeIntegration, rate limiting active."
- "SendCachedEnvelopeIntegration factory is null."
- "Failed trying to send cached events."
- "Failed to initialize Sentry's SDK"
- "Fatal error during SentryAndroid.init(...)"
- "Cache dir path should be set for getting"
- "marker does not exist. %s."
- "Startup Crash detected %d milliseconds after SDK init. Writing a startup crash marker file to disk."
- "Outbox path is null, the startup crash marker file will not be written"
- "Error writing the startup crash marker file to the disk"
- "Writing last reported %s marker with timestamp %d"
- "Cache dir path is null, the"
- "marker will not be written"
- ". No breadcrumb captured."
- "Activity is null, no transaction captured."
- "UiElement.tag can't be null"
- "already has an ongoing transaction assigned. Rescheduling finish"
- "Unable to find scroll target. No breadcrumb captured."
- "Unable to find click target. No breadcrumb captured."
- "Unable to define scroll type. No breadcrumb captured."
- "\"(.*)\" (.*) ?prio=(\\d+)\\s+tid=(\\d+)\\s*(.*)"
- "\"(.*)\" (.*) ?sysTid=(\\d+)"
- "*(?:native: )?#(\\d+) \\S+ ([0-9a-fA-F]+)\\s+((.*?)(?:\\s+\\(deleted\\))?(?:\\s+\\(offset (.*?)\\))?)(?:\\s+\\((?:\\?\\?\\?|(.*?)(?:\\+(\\d+))?)\\))?(?:\\s+\\(BuildId: (.*?)\\))?"
- "*at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\((.*):([\\d-]+)\\)"
- "*at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\(Native method\\)"
- "*- locked \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)"
- "*- sleeping on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)"
- "*- waiting on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)"
- "*- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)"
- "*- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)(?: held by thread (\\d+))"
- "*- waiting to lock an unknown object"
- "Internal error while parsing thread dump."
- "No thread id in the dump, skipping thread."
- "Can't get the number of an unknown enum value."
- "����������ȈȈ\n<��"
- "��\n��\n\n������ȈȈ\t\nဉ��"
- "������ȈȈȈȈ\tȚ\nဉ��Ȉ22ဉ"
- "ConnectivityManager is null and cannot check network status"
- "No permission (ACCESS_NETWORK_STATE) to check network status."
- "NetworkInfo is null, there's no active network."
- "Could not retrieve Connection Status"
- "Network is null and cannot check network status"
- "NetworkCapabilities is null and cannot check network type"
- "Failed to retrieve network info"
- "AndroidConnectionStatusProvider submit failed"
- "unregisterNetworkCallback failed"
- "Network callback unregistered"
- "Failed to update connection status cache"
- "Network callback registered successfully"
- "registerDefaultNetworkCallback failed"
- "Failed to register network callback"
- "PixelCopyStrategy is closed, ignoring capture result"
- "Failed to capture replay recording: %d"
- "Failed to determine view hierarchy, not capturing"
- "Failed to remove frameMetricsAvailableListener"
- "Failed to add frameMetricsAvailableListener"
- "Error during frames measurements."
- "Unable to get the frame timestamp from the choreographer:"
- "Check for previous purchases"
- "Before you cancel, please consider accepting this one time offer"
- "Before you cancel, please consider accepting this offer"
- "We can try checking your account for any previous purchases"
- ", localizedPricingPhasesDescription="
- ", restorePurchasesState="
- ", noActiveScreenOffering="
- ", showSupportTicketSuccessSnackbar="
- "Mock implementation for previews only"
- "Super calls with default arguments not supported in this target, function: closePaywall"
- "Super calls with default arguments not supported in this target, function: handlePackagePurchase"
- "Super calls with default arguments not supported in this target, function: trackComponentInteraction"
- "Displaying default template due to validation errors."
- "' has no screen_id in workflow '"
- "' not found in workflow '"
- "' has no offering_id in workflow '"
- "' not found for screen '"
- "Unexpected state trying to create event data:"
- "Null paywall revision trying to create event data"
- "Invalid preferred locale format:"
- "Unexpected state trying to purchase package:"
- "Performing product change from"
- "Unsupported purchase completion type:"
- "Dismissing paywall after purchase"
- "Purchase cancelled listener.onPurchasePackageInitiated returned false"
- "myAppPurchaseLogic expected to be null when purchases.purchasesAreCompletedBy is .REVENUECAT. \nmyAppPurchaseLogic.performPurchase will not be executed."
- "myAppPurchaseLogic must not be null when purchases.purchasesAreCompletedBy is PurchasesAreCompletedBy.MY_APP"
- "Ignoring purchase request as no package is selected"
- "Restore purchases successful:"
- "Dismissing paywall after restore since display condition has not been met"
- "Restore Purchases Initiated… waiting for listener.onRestoreInitiated to proceed."
- "Restore Purchases gate complete. The SDK **"
- "** attempt to restore purchases."
- "myAppPurchaseLogic expected be null when purchases.purchasesAreCompletedBy is .REVENUECAT.\nmyAppPurchaseLogic.performRestore will not be executed."
- "Error restoring purchases:"
- "Paywalls: injectedWorkflow set without a concrete Offering (use setOffering); workflow screens may fail to resolve their packages."
- "Paywalls: Workflows unavailable for offering '"
- "' after a remote config disable. Falling back to the offerings-provided paywall."
- "Paywalls: Workflows topic unavailable for offering '"
- "' (transient failure). Falling back to the default paywall."
- "Paywalls: Exit offering '"
- "' not found in available offerings."
- "Paywalls: Failed to fetch offerings for exit offer preloading:"
- "Workflow singleStepFallbackId '"
- "Paywall event data is null, not tracking event"
- "Paywall event data is null, not tracking purchase error event"
- "Paywall event data is null, not tracking purchase initiated event"
- "You do not have a current offering configured in the RevenueCat dashboard."
- "myAppPurchaseLogic is null, but is required when purchases.purchasesAreCompletedBy is .MY_APP. App purchases will not be successful."
- "Ignoring purchase or restore because there already is an action in progress"
- "Paywalls: Close paywall initiated"
- "Web checkout URL can only be constructed for loaded Components paywalls"
- "Cannot navigate back to step '"
- "navigateBack returned null after canNavigateBack was true — this is a bug"
- "Cannot navigate to step '"
- "triggerAction returned null after peekTriggerStep succeeded — this is a bug"
- "Activity is null, not initiating package purchase"
- "Unexpected state trying to select package:"
- "Paywall event data is null, not tracking paywall component interaction"
- "Paywall event data is null, not tracking exit offer event"
- "), Google handles base plan change automatically"
- "Error determining product change info:"
- "Super calls with default arguments not supported in this target, function: awaitCustomerInfo"
- "Paywall transitioned to error state:"
- "No element of the collection was transformed to a non-null value."
- "Could not find a visible default package for tab"
- ". Using the first visible package instead."
- ", templateConfiguration="
- ", shouldDisplayDismissButton="
- ", triggeringWorkflowStepId="
- ", offeringsForExitOfferLookup="
- "No localization found for"
- "has no available products and will be removed from the paywall."
- "None of the tiers have any available products."
- "No localized tier name found for"
- "No packages found for ids"
- "Could not find localized string for variable key:"
- "Could not process value for variable '"
- "'. Please check that the product for that package matches the requirements for that variable. Defaulting to empty string."
- "' looks like it might be intended as a custom variable. Use 'custom.<variable_name>' or '$custom.<variable_name>' syntax instead."
- "' appears to be malformed. Expected format: 'custom.<variable_name>' or '$custom.<variable_name>'."
- "' was not provided and has no default value. Defaulting to empty string."
- "' is not supported and no backwards compatible replacement found."
- "' is not supported. Using backward compatible '"
- "' is not supported. Using backwards compatible '"
- ", discountRelativeToMostExpensivePerMonth="
- ", showZeroDecimalPlacePrices="
- "Start your {{ sub_offer_duration }} trial, then {{ total_price_and_per_month }}."
- "Can't purchase mock view model"
- "Call to action for _better_ conversion."
- "Lorem ipsum is simply dummy text of the ~printing and~ typesetting industry."
- "Subscribe for {{ sub_price_per_month }}/mo"
- "{{ total_price_and_per_month }}"
- "{{ total_price_and_per_month }} after {{ sub_offer_duration }} trial"
- "Custom Lifetime (App name)"
- "Ignite your _child_'s curiosity"
- "Get access to **all our educational content** trusted by thousands of parents."
- "Subscribe for _only_ {{ sub_price_per_month }}"
- "Purchase for _only_ {{ sub_price_per_month }} per month"
- "*Just* {{ sub_price_per_month }} per month"
- "Start your {{ sub_offer_duration }} trial, then {{ sub_price_per_month }} per month"
- "Call to **action** for _better_ conversion."
- "**Lorem ipsum** is simply ~dummy~ text of the _printing_ and *typesetting* industry."
- "Subscribe for {{ price_per_period }}"
- "Start your {{ sub_offer_duration }} free trial"
- "Un lorem ipsum en español que es más largo para mostrar un subtítulo multilinea."
- "Suscribete for {{ price_per_period }}"
- "Empieza tu prueba gratuita de {{ sub_offer_duration }}"
- "{{ total_price_and_per_month }} con {{ sub_offer_duration }} de prueba"
- "**Full** access to ~~100~~ 1000+ workouts plus free meal plan worth _{{ price }}_."
- "Get a reminder about when your trial is about to end."
- "You'll automatically get subscribed. Cancel anytime before if you didn't love our app."
- "How your free trial works"
- "Start your {{ sub_offer_duration }} free"
- "Only {{ price_per_period }}"
- "First {{ sub_offer_duration }} free, then\n{{ price }} per year ({{ sub_price_per_month }} per month)"
- "Acceso completo a más de 1000 entrenamientos más un plan de comidas gratuito valorado en {{ price }}."
- "Recibirás un recordatorio cuando tu prueba esté a punto de finalizar."
- "Serás suscrito automáticamente. Cancela en cualquier momento antes si no te encanta nuestra aplicación."
- "Cómo funciona tu prueba gratuita"
- "{{ total_price_and_per_month }} después de {{ sub_offer_duration }} de prueba"
- "Includes {{ sub_offer_duration }} **free** trial"
- "{{ sub_duration_in_months }}"
- "Advanced nutritional recipes"
- "Personalized support from our Chef"
- "Unlimited receipt collections"
- "Spice Up Your Kitchen - Go Pro for Exclusive Benefits!"
- "Free for {{ sub_offer_duration }}, then {{ total_price_and_per_month }}"
- "Get started with our Basic plan"
- "Access to all 150 of our cinematic LUTs"
- "NAME OVERRIDE {{ sub_period }}"
- "DETAIL OVERRIDE {{ total_price_and_per_month }}"
- "BADGE OVERRIDE {{ sub_relative_discount }}"
- "Custom design tools and transition effects"
- "100+ exclusive templates"
- "Master the art of video editing"
- "Access to 10 cinematic LUTs"
- "Access to 30 cinematic LUTs"
- "Pro fonts and transition effects"
- "Get started with our Standard plan"
- "Missing required view with ID:"
- "Cleaned up tracking data for expired anonymous message:"
- "Cleared all anonymous message storage and tracking data"
- "Error parsing stored anonymous messages:"
- "No user token available for anonymous message management"
- "Marking anonymous message"
- "Could not find anonymous message details for"
- "is set to ignore dismiss"
- "Marked anonymous message"
- "as dismissed and will not show again"
- "as permanently dismissed (count=1)"
- "times, no delay restriction"
- "anonymous messages to local store"
- "No anonymous messages in server response - clearing local storage as anonymous messages have expired"
- "Failed to fetch messages:"
- "No messages found for user with response code:"
- "Received null response body for successful fetch"
- "in-app messages for user"
- "eligible anonymous messages"
- "invalid inbox message(s)"
- "Polling interval changed to:"
- "Super calls with default arguments not supported in this target, function: fetchMessagesForUser"
- "Error fetching messages:"
- "Failed to delete inbox message"
- "Failed to update inbox message"
- "Logging view for message:"
- "Failed to log message view:"
- "Skipping anonymous message frequency parsing due to missing count or delay for messageId="
- "Problem processing route rule message regex:"
- "App backgrounded, stopping connection"
- "App foregrounded with SSE enabled and user identified, starting connection"
- "App foregrounded but SSE not used (sseEnabled="
- "Connection already active (state:"
- "Connection attempt failed -"
- "Connection established successfully"
- "User became anonymous, disabling SSE and falling back to polling"
- "User became identified, enabling SSE connection"
- "Establishing connection for user:"
- "Failed to parse messages:"
- "Failed to send connection closed event"
- "Failed to send connection opened event:"
- "Failed to send error event:"
- "Max retries reached - falling back to polling"
- "invalid inbox message(s) from SSE"
- "Flow cancelled, cleaning up"
- "Heartbeat event has no data, using default timeout"
- "Error parsing heartbeat timeout:"
- "Failed to parse heartbeat timeout - invalid JSON:"
- "Heartbeat timer cancelled"
- "Heartbeat timer expired after"
- "Heartbeat timer expired - triggering retry logic"
- "Heartbeat timer resetting"
- "Heartbeat timer starting with"
- ") - falling back to polling"
- "Failed to parse messages - invalid JSON:"
- "Cannot establish connection: no user token available"
- "Non-retryable error - falling back to polling ("
- "Received empty or blank message data"
- "Received empty messages event"
- "Received event with no type or data"
- "App still foregrounded after reset, restarting connection"
- "Retrying connection (attempt"
- "SSE disabled while foregrounded, stopping connection"
- "SSE flag enabled but user is anonymous - using polling instead"
- "SSE enabled while foregrounded and user identified, starting connection"
- "while backgrounded - will apply when foregrounded"
- "Timeout flow collector error:"
- "Try display next message after dismissal"
- "TTL exceeded - reconnecting"
- "User identification changed - isIdentified:"
- "An internal error occurred."
- "Unexpected null bundle received!"
- "Got onActivityResult with wrong requestCode:"
- "Activity finished with resultCode"
- "and billing's responseCode:"
- "Got null data with resultCode"
- "Launching Play Store billing flow"
- "Got exception while trying to start a purchase flow."
- "Launching Play Store billing flow from savedInstanceState"
- "Launching Play Store billing dialog"
- "Skipping API source with malformed url"
- "Could not determine device connectivity, assuming online:"
- ", isLoadShedderResponse="
- "Failed to read ETag payload from disk."
- "Failed to create ETag payload directory:"
- "Failed to persist ETag payload to disk."
- "Super calls with default arguments not supported in this target, function: getPath"
- "Failed to parse payload as JSON:"
- ", productInfoByProductId="
- "RC element checksum verification failed."
- "Malformed entitlement reward expires_at '"
- "Malformed entitlement reward payload:"
- "Unexpected reward verification reward payload shape:"
- "Unsupported reward verification reward type:"
- "Malformed virtual_currency reward payload:"
- "Unknown reward verification status:"
- ", defaultPurchaseOptionId="
- "Device appears to be offline; not failing over from"
- "is healthy despite the request failing; not failing over."
- "Failed to delete the legacy ETag preferences file."
- "RC Container header flags non-zero (0x"
- "); ignoring unknown flags."
- "Invalid magic bytes. Expected ASCII \"RC\"."
- "RC element reserved bits non-zero (0x"
- "); ignoring unknown reserved bits."
- "Missing config element (element 0)."
- "Buffer too small for header: need at least 8 bytes, got"
- "Truncated element header: need 32 bytes, got"
- "Failed to gzip-decode element."
- "Unsupported content encoding id"
- "successfully finished in"
- "linkToDeath on attach listener failed:"
- "onBind: hold-mode bind, returning attach stub"
- "onBind: FlowAccessibilityService not yet connected, returning null"
- "onBind: returning FlowAccessibilityService binder"
- "onRebind: main process reconnected"
- "onUnbind: main process disconnected"
- "ghost episode ended (recovered="
- "AccessibilityRegrantMonitor: isAccessibilityEnabled threw:"
- "AccessibilityRegrantMonitor: onBoundListChanged threw"
- "AccessibilityRegrantMonitor: accessibility enabled — triggering recovery"
- "AccessibilityRegrantMonitor: onRegrant threw"
- "AccessibilityRegrantMonitor started"
- "AccessibilityRegrantMonitor: failed to register listener:"
- "AccessibilityRegrantMonitor: failed to remove listener:"
- "AccessibilityRegrantMonitor stopped"
- "AccessibilityWatchdog: cold-start timeout but bubble not yet eligible — ignoring"
- "AccessibilityWatchdog: cold-start timeout but recovery surfacing disabled — ignoring"
- "AccessibilityWatchdog: bind restored after"
- "AccessibilityWatchdog: loss observed but bubble not yet eligible — ignoring"
- "AccessibilityWatchdog: isAccessibilityServiceEnabled threw — assuming enabled"
- "AccessibilityWatchdog: loss observed during a confirmed ghost — keeping the current kind"
- "AccessibilityWatchdog: isAccessibilityServiceEnabled threw on"
- "AccessibilityWatchdog: onPermissionRevoked callback threw"
- "AccessibilityWatchdog: onServiceUnresponsive callback threw"
- "AccessibilityWatchdog: onGhostEngage callback threw"
- "AccessibilityWatchdog: no framework rebind within grace window (reason="
- "ownAccessibilityPids failed:"
- "ghost receiver registration failed:"
- "Failed to bring MainActivity to front:"
- "Failed to launch Battery Details intent"
- "Battery optimization already exempt at start — no monitoring needed"
- "Task removed — stopping monitor service"
- "bubble visibility emit failed:"
- "BubbleVisibilityArbiter.start marker replay failed:"
- "Your device paused Wispr Flow's accessibility service. Tap to re-enable."
- "Soft revoke detected — posted recovery notification"
- "onAccessibilitySoftRevokeDetected: failed to post notification:"
- "Failed to dispatch onAccessibilityServiceDestroyed:"
- "FlowAccessibilityService destroyed"
- "Failed to forward focus transition:"
- "FlowAccessibilityService connected"
- "Failed to forward typing event:"
- "Failed to forward shake event:"
- "recovery job outcome emit failed:"
- "recovery job start threw:"
- "recovery job run failed:"
- "Dictation start superseded"
- "Accessibility service stopped (reason="
- "captureBubbleWindowSnapshot failed:"
- "startForeground failed (type="
- "temporary counter increment:"
- "Accessibility service unexpectedly terminated ("
- "Keeps Wispr Flow running for voice dictation"
- "Voice dictation is ready"
- "Reported :accessibility exit: reason="
- "Notifications about dictation session time limits"
- "HTTP file transcription failed type="
- "setupUI: SecurityException adding"
- "Framework crash suppressed in accessibility process:"
- "Accessibility service flags application failed"
- "Unknown analytics event type:"
- "Unknown analytics event type from accessibility process:"
- "Accessibility serviceInfo write failed:"
- "Your text is now ready, you can paste it or find it in your History."
- "Connection lost during processing, no text received"
- "You can now retry transcribing your audio or start a new dictation."
- "RepairBubbleTapped/AccessibilityRepairTapped emit failed:"
- "Failed to launch accessibility repair deep link:"
- "ServiceUnresponsive RepairBubbleTapped emit failed:"
- "ServiceUnresponsive reconnectNow failed:"
- "Failed to paste text. It is still on your clipboard."
- "handleRecordingToggled: status="
- "Ignoring recording toggle during an error-card retry"
- "Ignoring recording toggle during Processing state"
- "#gRPC last text insertion: length="
- "Overlay permission not granted"
- "BootServiceStartOutcome emit failed"
- "BootServiceStartOutcome (job) emit failed"
- "ScreenUnlockStartOutcome emit failed"
- "TaskRemovedDrained emit failed"
- "Failed to register screenUnlockReceiver:"
- "We saved your audio, transcription will work once you are back online."
- "onAccessibilityServiceConnected: failed to cancel recovery notification:"
- "Accessibility service disconnected via IPC bridge"
- "Duplicate text insertion prevented by secondary verification on attempt"
- "startForeground refused (type="
- "insertTextAndVerify failed:"
- "insertTextAndVerify succeeded on retry attempt"
- "Text insertion verification failed: text not found in field after commitText"
- "Review nudge notification not posted; slot left for retry"
- "AccessibilityRegrantMonitor reconnectNow failed"
- "ghost foreground notification refresh failed:"
- "Previous service instance was NOT cleanly shut down — OS likely killed the process"
- "Failed to process exit reasons:"
- "Failed to query process exit reasons:"
- "Context awareness capture failed:"
- "Flow screen container created:"
- "setupUI: snooze overlay already added:"
- "setupUI: failed to add snooze overlay (bad token):"
- "setupUI: flow screen already added:"
- "setupUI: failed to add flow screen (bad token):"
- "showOverlay: bubble not yet eligible (onboarding incomplete), skipping"
- "Text copied to clipboard"
- "visibility watchdog disabled by feature flag"
- "stopActiveDictation: recorder stop failed"
- "Early-mic stopRecording during discard failed:"
- "Early-mic capture delete failed:"
- "stopServiceCompletely error:"
- "FlowAccessibilityService destroyed (callback from :accessibility process)"
- "AccessibilityServiceDestroyedCallback emit failed:"
- "Analytics payload too large ("
- "Screen geometry changed:"
- "onDestroy called, wasInitialized="
- "Wispr Flow is missing a system permission. Open the app to fix this."
- "ACTION_REPAIR_ACCESSIBILITY reconnectNow failed:"
- "onTaskRemoved: app swiped from recents"
- "recordTaskRemoved failed:"
- "onTrimMemory: failed to persist clean-shutdown marker:"
- "Watchdog re-issued ACTION_SHOW to FlowService"
- "Snooze overlay hidden (wasVisible="
- "Snooze refused: bubble is in Repair state"
- "Snooze is unavailable while accessibility needs attention."
- "Wispr Flow is snoozed for 10 min.\nShake your phone to bring it back."
- "Clearing stale SnoozeStateHolder (no active timer on this instance)"
- "AccessibilityWatchdog: escalating Rebinding →"
- "User returned to app — launching Battery Details screen"
- "Battery optimization exemption granted — returning to MainActivity"
- "Polling timeout reached after 300000ms — stopping monitor service"
- "onOpportunityOpened failed:"
- "onRenderConfirmed failed:"
- "Callback binder died — cleared"
- "registerCallback: linkToDeath failed:"
- "Callback registered from main process"
- "Callback unregistered from main process"
- "handleFallbackResult first-attempt call passed null isHoldToDictate — retry analytics will default to POPO"
- "AccessibilityHealthTransition emit failed"
- "IPC bridge reconnecting (attempt"
- "Flow Bubble is disabled inside banking apps."
- "Deferred termination-telemetry refresh failed:"
- "Accessibility exit reasons unattributable (processName null/blank)"
- "Accessibility exit reports dropped: the pre-setup analytics buffer is full"
- "Failed to emit accessibility exit reports:"
- "Cancel during Processing: dismissing dictation"
- "flow screen (showOverlay)"
- "showOverlay: addView IllegalArgumentException:"
- "showOverlay: addView IllegalStateException:"
- "startDictationStream called while not Idle, status="
- "Failed to transition to Initializing, aborting"
- "Early mic start threw SecurityException:"
- "VoiceRecorder audio chunk flow is not available"
- "startDictationStream failed:"
- "Recording/streaming failed:"
- "Unknown audio streaming error"
- "Failed to connect gRPC stream:"
- "gRPC connect exceeded 8000ms with mic hot, cancelling"
- "Streaming transcription exception:"
- "Streaming transcription error:"
- "Post-mic context resolution failed:"
- "Dictation initialization exceeded 8000ms with no mic, cancelling"
- "visibility watchdog: recovery suppressed — bubble not yet eligible"
- "visibility watchdog recovery triggered"
- "visibility watchdog: state="
- "Stop handler: failed Listening→Processing, aborting"
- "Stop handler: dictation already cancelled (status="
- "Commit timeout after 4000ms"
- "Stop handler: stream result landed before the HTTP fallback, skipping the upload"
- "Stop handler: stream result landed during the HTTP fallback, dropping the fallback copy"
- "Error stopping recording during cancel:"
- "Watchdog start metric failed"
- "Failed to start MainServiceWatchdog"
- "Watchdog start refused in background; retried when FlowService is foreground"
- "Watchdog: failed to respawn FlowService (accessibility revoked)"
- "Watchdog: failed to respawn FlowService (background-start restriction)"
- "Snooze cancelled: bubble entered Repair state"
- "Tracking diagnostics entry:"
- "Error tracking diagnostics entry:"
- "Diagnostics file is big enough to sync. Syncing it."
- "Already syncing diagnostics file."
- "Error syncing diagnostics file:"
- "Error deleting diagnostics file:"
- "Synced diagnostics file successfully."
- ". Will retry the next time the SDK is initialized"
- ". This was the final attempt (3). Deleting diagnostics file without posting."
- ". Deleting diagnostics file without retrying."
- "Diagnostics file is too big. Deleting it."
- "Remote config is disabled (4xx); there is no ui_config to resolve."
- "carries no ui_config part"
- "The ui_config topic carries"
- ", but they could not be resolved into a UiConfig."
- "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
- "Web checkout URL cannot be found, not launching web checkout."
- "Auto-dismissing paywall after launching web checkout."
- "Ignoring button click with unknown open method for URL: '"
- "'. This is a bug in the SDK."
- ", dismissRequestWithExitOffering="
- ", injectedWorkflowUiConfig="
- "Invalid rc-paywall-preview link: Bad offering_id parameter"
- "Invalid rc-paywall-preview link: Bad paywall_id parameter"
- ". Supported types are: String, Int, Long, Double, Float, Boolean."
- "Unsupported custom variable type:"
- "State is not loaded while transitioning animation. This may happen if state changes from being loaded to a different state. This should not happen."
- "Customer Center is not yet implemented on Android."
- "Attempting to show paywall for offering"
- ", but cannot locate a published offering with that id"
- "Attempting to show paywall"
- ", but it does not match the paywall associated with"
- "Activity is no longer usable; skipping paywall presentation"
- "Error fetching offerings for paywall preview:"
- "PaywallActivity was launched incorrectly. Please use PaywallActivityLauncher, or Paywall/PaywallDialog/PaywallFooter composables to display the Paywall."
- "PaywallActivity was recreated after process death causing PurchaseLogic and/or PaywallListener to be lost. Finishing activity."
- ", offeringIdAndPresentedOfferingContext="
- ", wasLaunchedThroughSDK="
- ", nonSerializableArgsKey="
- "Not displaying paywall because activity/fragment is finishing or has finished."
- "PaywallActivity returned null result"
- "PaywallActivityLaunchIfNeededOptions requires either requiredEntitlementIdentifier or shouldDisplayBlock to be set. Use PaywallActivityLaunchOptions for unconditional launches."
- "Dropping invalid checkpoint identifier '"
- "'. Identifiers must start with a letter, contain only ASCII letters, numbers, underscores, and hyphens, and be no more than 255 characters."
- "' no longer exists. Closing the checkpoint workflow."
- "Failed to present checkpoint workflow:"
- "Another checkpoint workflow is already being presented."
- "Cannot present checkpoint workflow: no started Activity found."
- "✓ Access more trend charts"
- "✓ Create custom categories"
- "✓ Get a special premium icon"
- "✓ Receive our love and gratitude for your support"
- "Try 7 days free, then $19.98/year. Cancel anytime."
- "Unlock Your Smartest Study Routine"
- "Header with ZLayer image + text"
- "This should be centered above the footer"
- "Centered body with footer"
- "Direct image as background, no header"
- "AI-powered flashcards, smart scheduling, and progress tracking."
- "Subscribe to Pro for just {{ product.price_per_period_abbreviated }}"
- "Header with direct hero image"
- "Header with nested stack containing image"
- "Header with no ZStack and no image"
- "AI-generated Study Plans"
- "Header with text only (no hero image)"
- "The footer below is taller than half the screen."
- "Footer taller than half the screen"
- "✓ Premium feature number"
- "Transparent overlapping footer"
- "' not found in stepStates — rendering nothing"
- "Unexpected WindowWidthSizeClass: '"
- "'. Falling back to COMPACT."
- "{{ count_days_without_zero }}d {{ count_hours_without_zero }}h {{ count_minutes_without_zero }}m {{ count_seconds_without_zero }}s"
- "Received negative padding/margin value(s) (top="
- "). Negative padding/margin is not supported on Android; clamping to 0."
- ", matchHeightConstraintsFirst="
- "Could not find a font resource named `"
- "`. Assuming it's an OEM system font. If it isn't, make sure the font exists in the `res/font` folder. See for more info: https://developer.android.com/develop/ui/views/text-and-emoji/fonts-in-xml"
- "' was not found in the font config. Try re-adding it in the Paywall editor."
- "Failed to load downloaded font from"
- "). Falling back to default typeface."
- "Expected font to be LocalFileFont, but was"
- ". Falling back to default typeface."
- "AsyncImagePainter failed to load. Will try again disabling cache"
- "There should be a divider below this text."
- "There should be a divider above this text."
- "invalid weight; must be greater than zero"
- "There should be a divider to the right of this text."
- "There should be a divider to the left of this text."
- "width and height must be >= 0"
- ", countdownStackComponentStyle="
- ", endStackComponentStyle="
- ", fallbackStackComponentStyle="
- ", ignoreTopWindowInsets="
- ", applyBottomWindowInsets="
- ", applyHorizontalWindowInsets="
- "Sheet destination reached convertDestination without a stack."
- "Unknown purchase button method. Defaulting to purchasing current/default package."
- ", componentInteractionValue="
- ", enclosingTabsComponentName="
- ", enclosingTabsOrderedTabIds="
- ", enclosingTabContextNamesById="
- ", enclosingTabsDefaultTabIndexForInteraction="
- "Do not allow people to dim your shine because they are blinded. Tell them to put some sunglasses on."
- "Hello, **bold**, *italic* or _italic2_ with ~strikethrough~, ~~strikethrough2~~ and `monospace`. Click [here](https://revenuecat.com)"
- "Description of what you get today if you subscribe with multiple lines to check wrapping"
- "We'll remind you that your trial is ending soon"
- "You'll be charged. You can cancel anytime before."
- "couldn't find reference for"
- "Could not attach media surface:"
- "Could not release media player:"
- "Could not release media surface:"
- "Could not set media surface:"
- "TextureVideoView: Could not post surface detach to worker thread. Released provided surface locally."
- "TextureVideoView: Timed out waiting for surface detach on worker thread. Surface release will complete asynchronously on the worker thread."
- "TextureVideoView: Interrupted while waiting for surface detach. Surface release will complete asynchronously on the worker thread."
- ", selectedPackageInfoProvider="
- ", selectedTabIndexProvider="
- ", selectedOfferEligibilityProvider="
- ", customVariablesProvider="
- "Could not pause media player:"
- "TextureVideoView: Preparing media player without a surface.Audio may play before video is attached."
- "Could not prepare media player:"
- "Could not seek media player:"
- "Could not set looping mode:"
- "TextureVideoView: Looping was set before media player initialization. Value cached for prepare."
- "Could not start media player:"
- "Paywalls V2 web_view load failed terminally, removing the component:"
- "blocked main-frame navigation to '"
- "render process gone (didCrash="
- "Paywalls V2 web_view warming the http cache for '"
- "Paywalls V2 web_view could not be prewarmed:"
- "Paywalls V2 web_view cache warm stalled; moving on to the next URL."
- "Paywalls V2 web_view not prewarmed: URL must be https with no '{{' markers: '"
- "Paywalls V2 web_view already warmed or warming this URL; skipping."
- "Paywalls V2 WebView startup failed:"
- "Paywalls V2 WebView startup could not be triggered:"
- "Paywalls V2 web_view could not use an isolated profile; using the default."
- "document.documentElement.style.webkitTapHighlightColor = 'transparent';"
- "Failed to disable webkit tap highlight:"
- "Failed to install web_view autoplay video reveal:"
- "Paywalls V2 web_view could not install the gesture-ownership probe; drag arbitration will use native scrollability only."
- "Paywalls V2 web_view gesture probe listener already removed."
- "Dropping outbound web view message: current origin does not match the resolved component origin."
- "if (typeof window.__rcWebComponentsReceive === 'function') { window.__rcWebComponentsReceive("
- "Dropping inbound web view message: channel is not open."
- "Dropping inbound web view message: request frame is missing an id."
- "Dropping inbound web view message: unsupported message type '"
- "Unsupported protocol_version"
- "Paywalls V2 web_view handshake complete, channel open (componentId='"
- "Dropping inbound web view message: source origin is not the resolved component origin or the frame is not the main frame."
- "Dropping inbound web view message: not a valid transport envelope."
- "Dropping inbound web view message: unexpected envelope kind '"
- "Dropping inbound web view message: resize component id does not match."
- "Paywalls V2 web_view expected origin is not a valid origin; the bridge cannot verify message provenance and will reject all messages."
- "Paywalls V2 web_view secure messaging is unsupported on this System WebView (missing WEB_MESSAGE_LISTENER); falling back."
- "Paywalls V2 web_view could not install the secure message listener; falling back."
- "Paywalls V2 web_view cache warming released on trim (level"
- "Paywalls V2 WebView startup complete (UI thread time:"
- "Paywalls V2 web_view not rendered: URL must be https with no '{{' markers: '"
- "Paywalls V2 web_view not rendered: componentId is blank."
- "Paywalls V2 web_view could not be created:"
- "Paywalls V2 web_view could not start its load:"
- "Paywalls V2 web_view console ["
- "7 day trial, then $3.99/mo"
- "7 days for free, then $1.99 for your first month, and just $4.99/mo thereafter."
- "7 days for free, then $1.99 for your first month, and just $3.99/mo thereafter."
- "extensions must not be null"
- "Provided min size should be larger than zero."
- ", placeholderFadeTransitionSpec="
- ", contentFadeTransitionSpec="
- ", disabledCheckedThumbColor="
- ", disabledCheckedTrackColor="
- ", disabledCheckedBorderColor="
- ", disabledCheckedIconColor="
- ", disabledUncheckedThumbColor="
- ", disabledUncheckedTrackColor="
- ", disabledUncheckedBorderColor="
- ", disabledUncheckedIconColor="
- "Hello from my bottom sheet"
- "It's beautiful, isn't it?"
- "Hello from my main content"
- "Error loading local image: '"
- "Error loading image from '"
- "Image failed to load. Will try again disabling cache"
- "Error loading placeholder image"
- "CustomerCenterActivity was launched incorrectly. Please use ShowCustomerCenter activity result contract, CustomerCenter composable, or CustomerCenterView to display the Customer Center."
- "Manage subscription subtitle"
- "One of the destinations ("
- "]) is not in the back stack. Assuming forward transition."
- "Could not find Main destination in the back stack. Returning unchanged state."
- ", managementScreenTitle="
- "Super calls with default arguments not supported in this target, function: loadAndDisplayPromotionalOffer"
- "Super calls with default arguments not supported in this target, function: openURL"
- "Could not find product, loading without product information:"
- "Active product is not from Google, loading without product information:"
- "No promotional offer configured for product"
- "Could not find discount of product ("
- ") for active subscription"
- "No product or management URL available for cancel path"
- "Successfully launched paywall for offering:"
- "Showing paywall for offering:"
- "Invalid argument for paywall:"
- "Security error launching paywall:"
- "PaywallActivity not found:"
- "Failed to resolve NO_ACTIVE screen offering:"
- "Error refreshing Customer Center data, keeping existing state"
- "Could not find subscription information"
- "Restore Purchases Initiated… waiting for"
- "Error opening manage subscriptions"
- "Expected GoogleStoreProduct for Play Store cancellation"
- "Support request details..."
- "User not eligible for promo with id '"
- "'. Check eligibility configuration in the dashboard, and make sure the user has an active/expired subscription for the product with id '"
- "Activity is null when accepting promotional offer"
- "Couldn't perform purchase"
- "Refreshing Customer Center after returning from manage subscriptions"
- "Error restoring purchases"
- "No management screen available in the customer center config data"
- "Creating support ticket - email:"
- "Support ticket created successfully"
- "Support ticket creation returned false"
- "Error creating support ticket"
- "Failed to get current offering:"
- "Falling back to current offering:"
- "No offering available for paywall presentation"
- "1 month for $7.99, then $9.99/mth"
- "Monthly long subscription name that overflows"
- "I'm having an issue with my subscription."
- "Failed to generate blueGreen preview icon"
- "Failed to generate purpleOrange preview icon"
- "Failed to generate redGreen preview icon"
- "One or more icons were not recognized: %s"
- "Template name is not recognized: %s"
- "There were some errors validating variables in the paywall strings. The unrecognized variables are: %s"
- "Displaying default template because paywall is missing for offering '%s'. If you expected to see a v2 Paywall, make sure it is published."
- "Displaying default template because paywall tiers are missing for offering '%s'."
- "There are required tier configurations missing for: '%s'."
- "Paywalls V2 does not support footer modes. Falling back to legacy fallback paywall."
- "Aliased color '%s' has an aliased value '%s', which is not allowed."
- "All localizations for locale '%s' are missing."
- "All variable localizations for locale '%s' are missing."
- "Aliased color '%s' does not exist."
- "Aliased font '%s' does not exist."
- "Missing image localization for property with id: '%s', for locale: '%s'."
- "Missing image localization for property with id: '%s'"
- "The Paywall references a package with id '%s', but Offering '%s' does not contain such a package. It has these packages instead: [%s]. Either add the missing package to the Offering or remove it from the Paywall."
- "Missing string localization for property with id: '%s', for locale: '%s'."
- "Missing string localization for property with id: '%s'"
- "Missing video localization for property with id: '%s', for locale: '%s'."
- "Missing video localization for property with id: '%s'"
- "This paywall's root component is hidden because it contains unsupported properties: %s"
- "Encountered a Tab Control component that is not in any tab."
- "Tabs component has no tabs configured."
- "This SDK version does not support this background type: %s"
- "Workflow button '%s' has no component id and will not respond to taps."
- "Package button action in progress alpha"
- "Package button selected color:"
- "Failed to load app icon bitmap."
- "Missing images for tier(s):"
- "Unsupported paywall rule encountered. Rendering paywall without conditional overrides."
- "Error deserializing paywall components data. Falling back to default paywall."
- "getCachedFontFileOrStartDownload called before Purchases is configured. Returning null."
- "Error parsing XML font family with resource ID"
- "` offering has no configured paywalls. Set one up in the RevenueCat Dashboard to begin."
- "We could not detect any offerings. Set one up in the RevenueCat Dashboard to begin."
- "We could not fetch any products:"
- "Your paywall is missing a localization. Add a localization in the RevenueCat Dashboard to begin."
- "Your paywall is missing any tiers. Add some tiers in the RevenueCat Dashboard to begin."
- "is missing a localization. Add a localization in the RevenueCat Dashboard to begin."
- "is missing a name. Add a name in the RevenueCat Dashboard to continue."
- "` does not exist for this version of the SDK. Please make sure to update your SDK to the latest version and try again."
- "The following variables are not recognized:"
- ". Please check the docs for a list of valid variables."
- "The following icon names are not valid:"
- ". Please check `PaywallIcon` for the list of valid icon names."
- "Paywall validation failed with message:"
- "Could not fetch products"
- "Tier is missing localization"
- "product has no subscription options"
- "offer not found in available options"
- ". Falling back to default option."
- "Result was unsuccessful:"
- ", pendingTransactionsForPrepaidPlansEnabled="
- "Skipping Purchases reconfiguration, configuration is unchanged."
- "Purchases already configured with different parameters; not reconfiguring."
- "Height must be positive, received"
- "Error fetching customer info to display paywall"
- "Displaying paywall according to display logic"
- "Not displaying paywall according to display logic"
- ", initialSelectedTabIndex="
- ", mainStackHasHeroImage="
- "The configuration is not MultiTier"
- "CompatComposeView: Destroying lifecycle owner since destroy() was called."
- "Attaching a previously-detached view to a window. Resetting state"
- "Initialized CustomerCenterView"
- "CompatComposeView: Attempted to add a LifecycleObserver when no LifecycleOwner is set."
- "CompatComposeView: Attempted to remove LifecycleObserver when no LifecycleOwner is set."
- "Styleable not found for PaywallView"
- "Font given for PaywallView not found"
- "No trigger found for componentId '"
- "No trigger action found for actionId '"
- "Unknown workflow trigger action type for actionId '"
- "Super calls with default arguments not supported in this target, function: animateViewSize"
- "Dismissing from system action:"
- "Listener handling action:"
- "System action not handled:"
- "EngineWebView already attached, skipping"
- "EngineWebView already detached, skipping"
- "Error loading engine for message:"
- "Detaching and cleaning up EngineWebView"
- "Dismissing inline message:"
- "Displaying inline message:"
- "Current message is the same as new message, no need to embed again:"
- "View recreated, embedding inline message again:"
- "View owner destroyed, dismissing inline message view for elementId="
- "Clearing resources for empty messageId"
- "Super calls with default arguments not supported in this target, function: threadSafe"
- "Super calls with default arguments not supported in this target, function: threadSafeWithNotification"
- "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
- ") exceeded while searching for Activity from Context"

## 7. BINARY MEDIA, FONTS & RAW ASSETS (59)
- `assets/PublicSuffixDatabase.list` (129 KB)
- `assets/com/appsflyer/internal/28445207a6f5af97c-` (6 KB)
- `assets/com/appsflyer/internal/2b7867f15e66c02ea-` (7 KB)
- `assets/com/appsflyer/internal/d1bb394ba89138f2d-` (3 KB)
- `assets/com/appsflyer/internal/eebc3677933725bab-` (13 KB)
- `assets/dexopt/baseline.prof` (18 KB)
- `assets/dexopt/baseline.profm` (2 KB)
- `res/drawable-xxhdpi-v4/ic_app_chat.png` (13 KB)
- `res/drawable-xxhdpi-v4/ic_app_gmail.png` (12 KB)
- `res/drawable-xxhdpi-v4/ic_app_mail.png` (25 KB)
- `res/drawable-xxhdpi-v4/ic_app_messages.png` (15 KB)
- `res/drawable-xxhdpi-v4/ic_app_notes.jpg` (5 KB)
- `res/drawable-xxhdpi-v4/ic_app_outlook.png` (16 KB)
- `res/drawable-xxhdpi-v4/ic_app_slack.png` (15 KB)
- `res/drawable-xxhdpi-v4/ic_app_teams.png` (15 KB)
- `res/drawable-xxhdpi-v4/ic_app_telegram.png` (12 KB)
- `res/drawable-xxhdpi-v4/ic_app_whatsapp.png` (8 KB)
- `res/drawable-xxhdpi-v4/img_keyboard_with_textfield.png` (116 KB)
- `res/drawable/bg_accessibility_permission.png` (43 KB)
- `res/drawable/bg_accessibility_shortcut_enabled.png` (89 KB)
- `res/drawable/bg_battery_consequence_bubble.png` (15 KB)
- `res/drawable/bg_display_over_other_apps.png` (39 KB)
- `res/drawable/bg_placeholder_onboarding.png` (5 KB)
- `res/drawable/default_background.jpg` (103 KB)
- `res/drawable/education_card_resize_bubble_thumbnail.jpg` (38 KB)
- `res/drawable/education_card_snooze_bubble_thumbnail.jpg` (40 KB)
- `res/drawable/education_card_start_dictating_thumbnail.jpg` (9 KB)
- `res/drawable/ic_app_chatgpt.jpg` (21 KB)
- `res/drawable/ic_app_docs.png` (7 KB)
- `res/drawable/ic_check_complete.png` (704 B)
- `res/drawable/ic_no_mic.png` (1 KB)
- `res/drawable/ic_sparkle_bordered.png` (12 KB)
- `res/drawable/ic_wispr_logo_text.png` (13 KB)
- `res/font/eb_garamond_italic_variable_font_wght.ttf` (794 KB)
- `res/font/eb_garamond_variable_font_wght.ttf` (914 KB)
- `res/font/figtree_italic_variable_font_wght.ttf` (60 KB)
- `res/font/figtree_variable_font_wght.ttf` (60 KB)
- `res/font/roboto_medium_numbers.ttf` (3 KB)
- `res/mipmap-hdpi-v4/ic_launcher.webp` (1 KB)
- `res/mipmap-hdpi-v4/ic_launcher_round.webp` (2 KB)
- `res/mipmap-mdpi-v4/ic_launcher.webp` (982 B)
- `res/mipmap-mdpi-v4/ic_launcher_round.webp` (1 KB)
- `res/mipmap-xhdpi-v4/ic_launcher.webp` (1 KB)
- `res/mipmap-xhdpi-v4/ic_launcher_round.webp` (3 KB)
- `res/mipmap-xxhdpi-v4/ic_launcher.webp` (2 KB)
- `res/mipmap-xxhdpi-v4/ic_launcher_round.webp` (5 KB)
- `res/mipmap-xxxhdpi-v4/ic_launcher.webp` (3 KB)
- `res/mipmap-xxxhdpi-v4/ic_launcher_round.webp` (7 KB)
- `res/raw/bg_apps_loop.gif` (2.6 MB)
- `res/raw/dictation_start.wav` (71 KB)
- `res/raw/dictation_stop.wav` (85 KB)
- `res/raw/vid_flow_appear.mp4` (2.2 MB)
- `res/raw/vid_how_flow_works.mp4` (1.1 MB)
- `res/raw/vid_linkedin_integration.mp4` (1.2 MB)
- `res/raw/vid_pip_access_perm.mp4` (3.5 MB)
- `res/raw/vid_showreel.mp4` (1.8 MB)
- `res/raw/vid_value_prop_1.mp4` (2.9 MB)
- `res/raw/vid_value_prop_2.mp4` (1.0 MB)
- `res/raw/vid_value_prop_3.mp4` (2.5 MB)

## 8. COMPLETE APP PACKAGE & CLASS MAP
- **com.pairip.application** (1): Application
- **com.pairip.licensecheck** (18): ILicenseV2ResultListener, LicenseActivity, LicenseCheckException, LicenseClient, LicenseClient-IA, LicenseContentProvider, LicenseResponseHelper, RepeatedCheckMetadata, TrialClient, TrialStatus, ILicenseV2ResultListener$Stub, LicenseActivity$ActivityType, LicenseClient$1, LicenseClient$2, LicenseClient$DelayedTaskExecutor, LicenseClient$DelayedTaskExecutorImpl, LicenseClient$ImmediateTaskExecutor, LicenseClient$LicenseCheckState
- **com.revenuecat.purchases** (492): APIKeyValidator, APIKeyValidatorKt, AmazonLWAConsentStatus, AppLifecycleHandler, AttributionFetcherFactory, BillingFactory, CacheFetchPolicy, ColorAlias, ComparableData, CoroutinesExtensionsCommonKt, CoroutinesExtensionsKt, CreateSupportTicketResult, CustomVariableDefinitionSerializer, CustomerInfo, CustomerInfoDataResult, CustomerInfoHelper, CustomerInfoOriginalSource, CustomerInfoUpdateHandler, DangerousSettings, DebugEvent, DebugEventListener, DebugEventName, EntitlementInfo, EntitlementInfos, EntitlementVerificationMode, ErrorsKt, ExperimentalPreviewRevenueCatPurchasesAPI, FontAlias, ForceServerErrorStrategy, ForcedFailureUrlConnectionFactory, IntentExtensionsKt, InternalRevenueCatAPI, JsonTools, LifecycleDelegate, ListenerConversionsCommonKt, ListenerConversionsKt, LogHandler, LogLevel, NoCoreLibraryDesugaringException, NoCoreLibraryDesugaringExceptionKt, Offering, OfferingParserFactory, Offerings, OfferingsComparableData, OfferingsKt, OwnershipType, Package, PackageType, PeriodType, PostPendingTransactionsHelper, PostReceiptHelper, PostReceiptInitiationSource, PostTransactionWithProductDetailsHelper, PresentedOfferingContext, PresentedOfferingContextSerializer, ProductType, PurchaseParams, PurchaseResult, Purchases, PurchasesAreCompletedBy, PurchasesAreCompletedByKt, PurchasesCallbackTypesKt, PurchasesConfiguration, PurchasesError, PurchasesErrorCode, PurchasesException, PurchasesFactory, PurchasesOrchestrator, PurchasesService, PurchasesServiceDispatcher, PurchasesServices, PurchasesState, PurchasesStateCache, PurchasesStateProvider, PurchasesTransactionException, ReplacementMode, ReplacementModeKt, ReplacementModeSerializer, RewardVerificationError, RewardVerificationException, RewardVerificationPollStatus, ServiceLoaderDispatcher, SimulatedStoreErrorDialogActivity, Store, StoreSerializer, SubscriptionInfo, SyncPendingPurchaseResult, SyncPurchasesHelper, TargetingContextSerializer, TrackedEventListener, UiConfig, VerificationResult, VerifiedReward, WebPurchaseRedemption, a, APIKeyValidator$APIKeyPlatform, APIKeyValidator$ValidationResult, CacheFetchPolicy$Companion, ColorAlias$$serializer, ColorAlias$Companion, CoroutinesExtensionsCommonKt$awaitCanMakePayments$2$1, CoroutinesExtensionsCommonKt$awaitGetProducts$2$1, CoroutinesExtensionsCommonKt$awaitGetProducts$2$2, CoroutinesExtensionsCommonKt$awaitGetProductsResult$1, CoroutinesExtensionsCommonKt$awaitGetProductsResult$2$1, CoroutinesExtensionsCommonKt$awaitGetProductsResult$2$2, CoroutinesExtensionsCommonKt$awaitOfferings$2$1, CoroutinesExtensionsCommonKt$awaitOfferings$2$2, CoroutinesExtensionsCommonKt$awaitOfferingsResult$1, CoroutinesExtensionsCommonKt$awaitOfferingsResult$2$1, CoroutinesExtensionsCommonKt$awaitOfferingsResult$2$2, CoroutinesExtensionsCommonKt$awaitPurchase$2$1, CoroutinesExtensionsCommonKt$awaitPurchase$2$2, CoroutinesExtensionsCommonKt$awaitPurchaseResult$1, CoroutinesExtensionsCommonKt$awaitPurchaseResult$2$1, CoroutinesExtensionsCommonKt$awaitPurchaseResult$2$2, CoroutinesExtensionsCommonKt$awaitRestore$2$1, CoroutinesExtensionsCommonKt$awaitRestore$2$2, CoroutinesExtensionsCommonKt$awaitRestoreResult$1, CoroutinesExtensionsCommonKt$awaitRestoreResult$2$1, CoroutinesExtensionsCommonKt$awaitRestoreResult$2$2, CoroutinesExtensionsCommonKt$awaitStorefrontCountryCode$2$1, CoroutinesExtensionsCommonKt$awaitStorefrontCountryCode$2$2, CoroutinesExtensionsKt$awaitCreateSupportTicket$2$1, CoroutinesExtensionsKt$awaitCreateSupportTicket$2$2, CoroutinesExtensionsKt$awaitCustomerCenterConfigData$2$1, CoroutinesExtensionsKt$awaitCustomerInfo$2$1, CoroutinesExtensionsKt$awaitCustomerInfo$2$2, CoroutinesExtensionsKt$awaitGetRewardVerificationResult$2$1, CoroutinesExtensionsKt$awaitGetVirtualCurrencies$2$1, CoroutinesExtensionsKt$awaitGetVirtualCurrencies$2$2, CoroutinesExtensionsKt$awaitLogIn$2$1, CoroutinesExtensionsKt$awaitLogIn$2$2, CoroutinesExtensionsKt$awaitLogOut$2$1, CoroutinesExtensionsKt$awaitLogOut$2$2, CoroutinesExtensionsKt$awaitPollRewardVerification$3, CoroutinesExtensionsKt$awaitSetAppstackAttributionParams$2$1, CoroutinesExtensionsKt$awaitSetAppstackAttributionParams$2$2, CoroutinesExtensionsKt$awaitShowManageSubscriptions$2$1, CoroutinesExtensionsKt$awaitStorefrontLocale$2$1, CoroutinesExtensionsKt$awaitStorefrontLocale$2$2, CoroutinesExtensionsKt$awaitSyncAttributesAndOfferingsIfNeeded$2$1, CoroutinesExtensionsKt$awaitSyncAttributesAndOfferingsIfNeeded$2$2, CoroutinesExtensionsKt$awaitSyncPurchases$2$1, CoroutinesExtensionsKt$awaitSyncPurchases$2$2, CoroutinesExtensionsKt$getAmazonLWAConsentStatus$2$1, CoroutinesExtensionsKt$getAmazonLWAConsentStatus$2$2, CustomVariableDefinitionSerializer$descriptor$1, CustomerInfo$Creator, CustomerInfo$activeSubscriptions$2, CustomerInfo$allPurchasedProductIds$2, CustomerInfo$allPurchasedSkus$2, CustomerInfo$latestExpirationDate$2, CustomerInfo$latestExpirationDate$2$invoke$$inlined$sortedBy$1, CustomerInfo$nonSubscriptionTransactions$2, CustomerInfo$nonSubscriptionTransactions$2$invoke$$inlined$sortedBy$1, CustomerInfo$subscriptionsByProductIdentifier$2, CustomerInfoHelper$Companion, CustomerInfoHelper$getCustomerInfoCacheOnly$$inlined$log$1, CustomerInfoHelper$getCustomerInfoCacheOnly$2, CustomerInfoHelper$getCustomerInfoCacheOnly$3, CustomerInfoHelper$getCustomerInfoCachedOrFetched$$inlined$log$1, CustomerInfoHelper$getCustomerInfoCachedOrFetched$$inlined$log$2, CustomerInfoHelper$getCustomerInfoCachedOrFetched$2, CustomerInfoHelper$getCustomerInfoFetchOnly$1, CustomerInfoHelper$getCustomerInfoFetchOnly$1$2, CustomerInfoHelper$getCustomerInfoFetchOnly$1$invoke$$inlined$log$1, CustomerInfoHelper$getCustomerInfoFetchOnly$2, CustomerInfoHelper$getCustomerInfoFetchOnly$2$2, CustomerInfoHelper$getCustomerInfoFetchOnly$2$2$1, CustomerInfoHelper$getCustomerInfoFetchOnly$2$3, CustomerInfoHelper$getCustomerInfoFetchOnly$2$3$1, CustomerInfoHelper$getCustomerInfoFetchOnly$2$4, CustomerInfoHelper$postPendingPurchasesAndFetchCustomerInfo$1, CustomerInfoHelper$postPendingPurchasesAndFetchCustomerInfo$1$2, CustomerInfoHelper$postPendingPurchasesAndFetchCustomerInfo$1$3, CustomerInfoHelper$postPendingPurchasesAndFetchCustomerInfo$1$4, CustomerInfoHelper$postPendingPurchasesAndFetchCustomerInfo$1$5, CustomerInfoHelper$postPendingPurchasesAndFetchCustomerInfo$1$invoke$$inlined$log$1, CustomerInfoHelper$retrieveCustomerInfo$1$1, CustomerInfoHelper$retrieveCustomerInfo$callbackWithDiagnostics$1, CustomerInfoHelper$updateCachedCustomerInfoIfStale$$inlined$log$1, CustomerInfoOriginalSource$Companion, CustomerInfoUpdateHandler$afterSetListener$$inlined$log$1, CustomerInfoUpdateHandler$notifyListeners$2$4, CustomerInfoUpdateHandler$notifyListeners$lambda$5$$inlined$log$1, CustomerInfoUpdateHandler$notifyListeners$lambda$5$$inlined$log$2, DangerousSettings$Companion, DangerousSettings$Creator, EntitlementInfo$Creator, EntitlementInfos$Creator, EntitlementVerificationMode$Companion, FontAlias$$serializer, FontAlias$Companion, ForceServerErrorStrategy$Companion, ForceServerErrorStrategy$DefaultImpls, JsonTools$json$1, ListenerConversionsCommonKt$ON_ERROR_STUB$1, ListenerConversionsCommonKt$ON_PURCHASE_ERROR_STUB$1, ListenerConversionsCommonKt$getStoreProductsCallback$1, ListenerConversionsCommonKt$getStorefrontCountryCodeWith$1, ListenerConversionsCommonKt$purchaseCompletedCallback$1, ListenerConversionsCommonKt$receiveCustomerInfoCallback$1, ListenerConversionsCommonKt$receiveOfferingsCallback$1, ListenerConversionsKt$getAmazonLWAConsentStatusListener$1, ListenerConversionsKt$getCustomerCenterConfigDataListener$1, ListenerConversionsKt$getStorefrontLocaleWith$1, ListenerConversionsKt$getVirtualCurrenciesCallback$1, ListenerConversionsKt$logInSuccessListener$1, ListenerConversionsKt$productChangeCompletedListener$1, ListenerConversionsKt$syncAttributesAndOfferingsListener$1, ListenerConversionsKt$syncPurchasesListener$1, LogLevel$Companion, Offering$PaywallComponents, Offering$PaywallComponents$1, Offering$annual$2, Offering$lifetime$2, Offering$monthly$2, Offering$sixMonth$2, Offering$threeMonth$2, Offering$twoMonth$2, Offering$weekly$2, OfferingParserFactory$createOfferingParser$1, Offerings$Placements, Offerings$Targeting, OwnershipType$Companion, OwnershipType$Companion$1, PeriodType$Companion, PeriodType$Companion$1, PostPendingTransactionsHelper$postTransactionsWithCompletion$$inlined$log$1, PostPendingTransactionsHelper$postTransactionsWithCompletion$2, PostPendingTransactionsHelper$postTransactionsWithCompletion$3, PostPendingTransactionsHelper$syncPendingPurchaseQueue$$inlined$log$1, PostPendingTransactionsHelper$syncPendingPurchaseQueue$$inlined$log$2, PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$1, PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$1$2, PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$1$2$1, PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$1$2$2, PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$1$2$3, PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$1$3, PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$1$3$1, PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$1$3$1$invoke$$inlined$log$1, PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$1$3$2, PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$1$3$3, PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$1$4, PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$1$4$1, PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$1$4$1$invoke$$inlined$log$1, PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$1$4$2, PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$1$4$3, PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$1$invoke$lambda$1$$inlined$log$1, PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$2, PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$2$invoke$$inlined$log$1, PostReceiptHelper$CachedDataToPost, PostReceiptHelper$calculateOfflineCustomerInfo$1, PostReceiptHelper$calculateOfflineCustomerInfo$2, PostReceiptHelper$performPostReceipt$1, PostReceiptHelper$performPostReceipt$1$1, PostReceiptHelper$performPostReceipt$1$2, PostReceiptHelper$postRemainingCachedTransactionMetadata$1$1, PostReceiptHelper$postRemainingCachedTransactionMetadata$1$2, PostReceiptHelper$postTokenWithoutConsuming$1, PostReceiptHelper$postTokenWithoutConsuming$2, PostReceiptHelper$postTokenWithoutConsuming$2$1, PostReceiptHelper$postTokenWithoutConsuming$2$2, PostReceiptHelper$postTransactionAndConsumeIfNeeded$1, PostReceiptHelper$postTransactionAndConsumeIfNeeded$2, PostReceiptHelper$postTransactionAndConsumeIfNeeded$2$1, PostReceiptHelper$postTransactionAndConsumeIfNeeded$2$2, PostReceiptHelper$useOfflineEntitlementsCustomerInfoIfNeeded$1, PostReceiptInitiationSource$Companion, PostReceiptInitiationSource$Companion$1, PostTransactionWithProductDetailsHelper$postTransactions$1$1, PostTransactionWithProductDetailsHelper$postTransactions$1$2, PresentedOfferingContext$Creator, PresentedOfferingContext$TargetingContext, PresentedOfferingContext$TargetingContext$Creator, PresentedOfferingContextSerializer$descriptor$1, PurchaseParams$Builder, PurchaseParams$Builder$attachSubscriptionAddOns$lambda$14$$inlined$log$1, Purchases$Companion, Purchases$Companion$canMakePayments$$inlined$log$1, Purchases$pollRewardVerification$1, Purchases$pollRewardVerification$2, Purchases$pollRewardVerification$3, Purchases$refreshCustomerInfoAfterEntitlementGrant$1, PurchasesConfiguration$Builder, PurchasesError$Companion, PurchasesError$Creator, PurchasesFactory$Companion, PurchasesFactory$LowPriorityThreadFactory, PurchasesFactory$createEventsManager$1, PurchasesFactory$createPurchases$1$localRulesEvaluator$1, PurchasesFactory$createPurchases$1$localRulesEvaluator$2, PurchasesFactory$createPurchases$1$offeringParser$1, PurchasesFactory$createPurchases$1$remoteConfigManager$1, PurchasesFactory$createPurchases$1$workflowsConfigProvider$1$1, PurchasesFactory$createPurchases$1$workflowsConfigProvider$1$2, PurchasesFactory$createPurchases$1$workflowsConfigProvider$1$3$1, PurchasesFactory$createPurchases$lambda$15$$inlined$log$1, PurchasesFactory$createPurchases$lambda$15$$inlined$log$2, PurchasesFactory$createPurchases$lambda$15$$inlined$log$3, PurchasesFactory$createPurchases$lambda$15$$inlined$log$4, PurchasesFactory$createPurchases$lambda$15$$inlined$log$5, PurchasesOrchestrator$1, PurchasesOrchestrator$2, PurchasesOrchestrator$3, PurchasesOrchestrator$3$onConnected$1, PurchasesOrchestrator$3$onConnected$2, PurchasesOrchestrator$4, PurchasesOrchestrator$6, PurchasesOrchestrator$Companion, PurchasesOrchestrator$Companion$canMakePayments$2$1, PurchasesOrchestrator$Companion$canMakePayments$2$1$onBillingServiceDisconnected$lambda$6$$inlined$log$1, PurchasesOrchestrator$Companion$canMakePayments$2$1$onBillingServiceDisconnected$lambda$6$$inlined$log$2, PurchasesOrchestrator$Companion$canMakePayments$2$1$onBillingServiceDisconnected$lambda$6$$inlined$log$3, PurchasesOrchestrator$Companion$canMakePayments$2$1$onBillingServiceDisconnected$lambda$6$$inlined$log$4, PurchasesOrchestrator$Companion$canMakePayments$2$1$onBillingSetupFinished$lambda$3$$inlined$log$1, PurchasesOrchestrator$Companion$canMakePayments$2$1$onBillingSetupFinished$lambda$3$$inlined$log$2, PurchasesOrchestrator$clearInMemoryCacheAndFetchOfferingsWithRateLimit$2, PurchasesOrchestrator$close$2, PurchasesOrchestrator$collectDeviceIdentifiers$$inlined$log$1, PurchasesOrchestrator$createCallbackWithDiagnosticsIfNeeded$1, PurchasesOrchestrator$dispatch$1, PurchasesOrchestrator$getAmazonLWAConsentStatus$1, PurchasesOrchestrator$getAmazonLWAConsentStatus$2, PurchasesOrchestrator$getCustomerCenterConfig$1, PurchasesOrchestrator$getCustomerCenterConfig$2, PurchasesOrchestrator$getOfferings$1, PurchasesOrchestrator$getOfferings$2, PurchasesOrchestrator$getProductChangeCompletedCallbacks$onError$1, PurchasesOrchestrator$getProductChangeCompletedCallbacks$onSuccess$1, PurchasesOrchestrator$getProductChangeCompletedCallbacks$onSuccess$1$1$1, PurchasesOrchestrator$getProducts$1, PurchasesOrchestrator$getProductsOfTypes$1$1, PurchasesOrchestrator$getProductsOfTypes$1$1$1, PurchasesOrchestrator$getProductsOfTypes$1$2, PurchasesOrchestrator$getProductsOfTypes$1$2$1, PurchasesOrchestrator$getPurchaseCompletedCallbacks$onError$1, PurchasesOrchestrator$getPurchaseCompletedCallbacks$onSuccess$1, PurchasesOrchestrator$getPurchaseCompletedCallbacks$onSuccess$1$1, PurchasesOrchestrator$getPurchaseCompletedCallbacks$onSuccess$1$1$1$1, PurchasesOrchestrator$getPurchasesUpdatedListener$1, PurchasesOrchestrator$getRewardVerificationResult$1, PurchasesOrchestrator$getRewardVerificationResult$2, PurchasesOrchestrator$getStorefrontCountryCode$2$1, PurchasesOrchestrator$getStorefrontCountryCode$2$2, PurchasesOrchestrator$getStorefrontLocale$1, PurchasesOrchestrator$getUiConfig$1, PurchasesOrchestrator$invalidateCustomerInfoCache$$inlined$log$1, PurchasesOrchestrator$lifecycleHandler$2, PurchasesOrchestrator$logIn$2$1, PurchasesOrchestrator$logIn$2$1$1, PurchasesOrchestrator$logIn$2$1$1$1, PurchasesOrchestrator$logIn$2$1$2, PurchasesOrchestrator$logIn$2$1$2$1, PurchasesOrchestrator$logIn$3, PurchasesOrchestrator$logIn$3$1, PurchasesOrchestrator$logIn$4, PurchasesOrchestrator$logIn$4$1, PurchasesOrchestrator$logOut$1, PurchasesOrchestrator$onAppBackgrounded$$inlined$log$1, PurchasesOrchestrator$onAppForegrounded$$inlined$log$1, PurchasesOrchestrator$onAppForegrounded$3, PurchasesOrchestrator$onAppForegrounded$3$2, PurchasesOrchestrator$onAppForegrounded$3$invoke$$inlined$log$1, PurchasesOrchestrator$overridePreferredUILocale$4, PurchasesOrchestrator$purchase$1, PurchasesOrchestrator$replaceOldPurchaseWithNewProduct$3, PurchasesOrchestrator$replaceOldPurchaseWithNewProduct$3$invoke$$inlined$log$1, PurchasesOrchestrator$replaceOldPurchaseWithNewProduct$4, PurchasesOrchestrator$replaceOldPurchaseWithNewProduct$4$invoke$$inlined$log$1, PurchasesOrchestrator$resolveWorkflow$1, PurchasesOrchestrator$restorePurchases$$inlined$log$1, PurchasesOrchestrator$restorePurchases$$inlined$log$2, PurchasesOrchestrator$restorePurchases$$inlined$log$3, PurchasesOrchestrator$restorePurchases$4, PurchasesOrchestrator$restorePurchases$4$1, PurchasesOrchestrator$restorePurchases$4$1$3$1$1, PurchasesOrchestrator$restorePurchases$4$1$3$1$1$2, PurchasesOrchestrator$restorePurchases$4$1$3$1$1$invoke$$inlined$log$1, PurchasesOrchestrator$restorePurchases$4$1$3$1$2, PurchasesOrchestrator$restorePurchases$4$1$3$1$2$2, PurchasesOrchestrator$restorePurchases$4$1$3$1$2$invoke$$inlined$log$1, PurchasesOrchestrator$restorePurchases$4$1$invoke$$inlined$log$1, PurchasesOrchestrator$restorePurchases$4$1$invoke$$inlined$sortedBy$1, PurchasesOrchestrator$restorePurchases$4$2, PurchasesOrchestrator$restorePurchases$4$2$1, PurchasesOrchestrator$restorePurchases$callbackWithTracking$1, PurchasesOrchestrator$setAd$$inlined$log$1, PurchasesOrchestrator$setAdGroup$$inlined$log$1, PurchasesOrchestrator$setAdjustID$$inlined$log$1, PurchasesOrchestrator$setAirbridgeDeviceID$$inlined$log$1, PurchasesOrchestrator$setAirshipChannelID$$inlined$log$1, PurchasesOrchestrator$setAppsFlyerConversionData$$inlined$log$1, PurchasesOrchestrator$setAppsflyerID$$inlined$log$1, PurchasesOrchestrator$setAppstackAttributionParams$$inlined$log$1, PurchasesOrchestrator$setAttributes$$inlined$log$1, PurchasesOrchestrator$setCampaign$$inlined$log$1, PurchasesOrchestrator$setCleverTapID$$inlined$log$1, PurchasesOrchestrator$setCreative$$inlined$log$1, PurchasesOrchestrator$setDisplayName$$inlined$log$1, PurchasesOrchestrator$setEmail$$inlined$log$1, PurchasesOrchestrator$setFBAnonymousID$$inlined$log$1, PurchasesOrchestrator$setFirebaseAppInstanceID$$inlined$log$1, PurchasesOrchestrator$setKeyword$$inlined$log$1, PurchasesOrchestrator$setKochavaDeviceID$$inlined$log$1, PurchasesOrchestrator$setMediaSource$$inlined$log$1, PurchasesOrchestrator$setMixpanelDistinctID$$inlined$log$1, PurchasesOrchestrator$setMparticleID$$inlined$log$1, PurchasesOrchestrator$setOnesignalID$$inlined$log$1, PurchasesOrchestrator$setOnesignalUserID$$inlined$log$1, PurchasesOrchestrator$setPhoneNumber$$inlined$log$1, PurchasesOrchestrator$setPostHogUserId$$inlined$log$1, PurchasesOrchestrator$setPushToken$$inlined$log$1, PurchasesOrchestrator$setSingularDeviceID$$inlined$log$1, PurchasesOrchestrator$setSolarEngineAccountId$$inlined$log$1, PurchasesOrchestrator$setSolarEngineDistinctId$$inlined$log$1, PurchasesOrchestrator$setSolarEngineVisitorId$$inlined$log$1, PurchasesOrchestrator$setTenjinAnalyticsInstallationID$$inlined$log$1, PurchasesOrchestrator$showInAppMessagesIfNeeded$1, PurchasesOrchestrator$showManageSubscriptions$1, PurchasesOrchestrator$special$$inlined$log$1, PurchasesOrchestrator$startProductChange$$inlined$log$1, PurchasesOrchestrator$startProductChange$lambda$96$$inlined$log$1, PurchasesOrchestrator$startPurchase$$inlined$log$1, PurchasesOrchestrator$startPurchase$lambda$85$$inlined$log$1, PurchasesOrchestrator$syncAmazonPurchase$$inlined$log$1, PurchasesOrchestrator$syncAmazonPurchase$4, PurchasesOrchestrator$syncAmazonPurchase$4$1, PurchasesOrchestrator$syncAmazonPurchase$4$1$invoke$$inlined$log$1, PurchasesOrchestrator$syncAmazonPurchase$4$2, PurchasesOrchestrator$syncAmazonPurchase$4$2$invoke$$inlined$log$1, PurchasesOrchestrator$syncAmazonPurchase$5, PurchasesOrchestrator$syncAmazonPurchase$5$invoke$$inlined$log$1, PurchasesOrchestrator$syncAmazonPurchase$lambda$14$$inlined$log$1, PurchasesOrchestrator$syncAttributesAndOfferingsIfNeeded$$inlined$log$1, PurchasesOrchestrator$syncAttributesAndOfferingsIfNeeded$2, PurchasesOrchestrator$syncAttributesAndOfferingsIfNeeded$receiveOfferingsCallback$1, PurchasesOrchestrator$syncPurchases$$inlined$log$1, PurchasesOrchestrator$syncPurchases$2, PurchasesOrchestrator$syncPurchases$3, PurchasesOrchestrator$syncPurchases$4, ReplacementMode$DefaultImpls, ReplacementModeSerializer$descriptor$1, RewardVerificationPollStatus$Failed, RewardVerificationPollStatus$PENDING, RewardVerificationPollStatus$UNKNOWN, RewardVerificationPollStatus$Verified, SimulatedStoreErrorDialogActivity$Companion, Store$Companion, StoreSerializer$1, SyncPendingPurchaseResult$AutoSyncDisabled, SyncPendingPurchaseResult$Error, SyncPendingPurchaseResult$NoPendingPurchasesToSync, SyncPendingPurchaseResult$Success, SyncPurchasesHelper$retrieveCustomerInfo$1, SyncPurchasesHelper$syncPurchases$$inlined$log$1, SyncPurchasesHelper$syncPurchases$2, SyncPurchasesHelper$syncPurchases$2$1$1, SyncPurchasesHelper$syncPurchases$2$1$1$invoke$$inlined$log$1, SyncPurchasesHelper$syncPurchases$2$1$2, SyncPurchasesHelper$syncPurchases$2$1$2$invoke$$inlined$log$1, SyncPurchasesHelper$syncPurchases$3, SyncPurchasesHelper$syncPurchases$3$invoke$$inlined$log$1, SyncPurchasesHelper$syncPurchases$handleError$1, SyncPurchasesHelper$syncPurchases$handleSuccess$1, TargetingContextSerializer$descriptor$1, UiConfig$$serializer, UiConfig$AppConfig, UiConfig$AppConfig$$serializer, UiConfig$AppConfig$Companion, UiConfig$AppConfig$FontsConfig, UiConfig$AppConfig$FontsConfig$$serializer, UiConfig$AppConfig$FontsConfig$Companion, UiConfig$AppConfig$FontsConfig$FontInfo, UiConfig$AppConfig$FontsConfig$FontInfo$Companion, UiConfig$AppConfig$FontsConfig$FontInfo$GoogleFonts, UiConfig$AppConfig$FontsConfig$FontInfo$GoogleFonts$$serializer, UiConfig$AppConfig$FontsConfig$FontInfo$GoogleFonts$Companion, UiConfig$AppConfig$FontsConfig$FontInfo$Name, UiConfig$AppConfig$FontsConfig$FontInfo$Name$$serializer, UiConfig$AppConfig$FontsConfig$FontInfo$Name$Companion, UiConfig$Companion, UiConfig$CustomVariableDefinition, UiConfig$CustomVariableDefinition$Companion, UiConfig$VariableConfig, UiConfig$VariableConfig$$serializer, UiConfig$VariableConfig$Companion, VerifiedReward$Entitlement, VerifiedReward$NoReward, VerifiedReward$UnsupportedReward, VerifiedReward$VirtualCurrency
- **com.revenuecat.purchases.ads.events** (14): AdCaptureMethod, AdEvent, AdEventType, AdTracker, AdEvent$DefaultImpls, AdEvent$Displayed, AdEvent$FailedToLoad, AdEvent$Loaded, AdEvent$Open, AdEvent$Revenue, AdEvent$RewardEarnedUnverified, AdEvent$RewardFailedToVerify, AdEvent$RewardGranted, AdEvent$RewardVerified
- **com.revenuecat.purchases.ads.events.types** (21): AdDisplayedData, AdFailedToLoadData, AdFormat, AdLoadedData, AdMediatorName, AdOpenedData, AdRevenueData, AdRevenuePrecision, AdRewardEarnedUnverifiedData, AdRewardFailedToVerifyData, AdRewardFailureReason, AdRewardGrantedData, AdRewardVerifiedData, AdFormat$Companion, AdMediatorName$Companion, AdRevenuePrecision$Companion, AdRewardFailureReason$BackendError, AdRewardFailureReason$Cancelled, AdRewardFailureReason$NetworkError, AdRewardFailureReason$Timeout, AdRewardFailureReason$Unknown
- **com.revenuecat.purchases.ads.rewardverification** (42): Outcome, OutcomeKt, Poller, RewardVerificationFetcher, RewardVerificationPollLauncher, RewardVerificationResult, RewardVerificationRetryKt, RewardVerificationToken, RewardedAdTrackingMetadata, VerifiedReward, Outcome$Failed, Outcome$Failed$BackendRejected, Outcome$Failed$Cancelled, Outcome$Failed$ExhaustedWhilePending, Outcome$Failed$ExhaustedWhileTransientErroring, Outcome$Failed$TerminalError, Outcome$Failed$UnexpectedResponse, Outcome$Verified, Poller$Step, Poller$Step$RetryPending, Poller$Step$RetryTransientError, Poller$Step$RetryUnknown, Poller$Step$Terminal, Poller$awaitBackoff$1, Poller$defaultJitterSeconds$1, Poller$fetchStep$1, Poller$poll$1, Poller$poll$2, Poller$poll$3, Poller$pollOutcome$1, RewardVerificationFetcher$Companion, RewardVerificationFetcher$Companion$default$1, RewardVerificationPollLauncher$launch$1, RewardVerificationPollLauncher$launch$1$1, RewardVerificationResult$Companion, RewardVerificationResult$Storage, RewardVerificationResult$Storage$Failed, RewardVerificationResult$Storage$Verified, VerifiedReward$Entitlement, VerifiedReward$NoReward, VerifiedReward$UnsupportedReward, VerifiedReward$VirtualCurrency
- **com.revenuecat.purchases.amazon** (62): AmazonBackend, AmazonBackendKt, AmazonBilling, AmazonBillingKt, AmazonCache, AmazonCacheKt, AmazonOfferingParser, AmazonPurchasingData, AmazonStoreProduct, AmazonStoreProductKt, AmazonStrings, ComparableData, DefaultPurchasingServiceProvider, ErrorsKt, ISO3166Alpha2ToISO42170Converter, ProductTypeConversionsKt, PurchasingServiceProvider, StoreProductConversionsKt, StoreTransactionConversionsKt, AmazonBackend$getAmazonReceiptData$call$1, AmazonBackend$getAmazonReceiptData$call$1$1, AmazonBackend$getAmazonReceiptData$call$1$2, AmazonBilling$consumeAndSave$1, AmazonBilling$findPurchaseInPurchaseHistory$$inlined$log$1, AmazonBilling$findPurchaseInPurchaseHistory$2, AmazonBilling$getAmazonLWAConsentStatus$1, AmazonBilling$getAmazonLWAConsentStatus$1$1, AmazonBilling$getAmazonLWAConsentStatus$1$2, AmazonBilling$getMissingSkusForReceipts$1$1, AmazonBilling$getMissingSkusForReceipts$1$1$invoke$$inlined$log$1, AmazonBilling$getMissingSkusForReceipts$1$2, AmazonBilling$getMissingSkusForReceipts$1$2$invoke$$inlined$log$1, AmazonBilling$getStorefront$1, AmazonBilling$getStorefront$1$1, AmazonBilling$getStorefront$1$2, AmazonBilling$handleReceipt$1, AmazonBilling$handleReceipt$2, AmazonBilling$logErrorsIfAny$$inlined$log$1, AmazonBilling$makePurchaseAsync$$inlined$log$1, AmazonBilling$makePurchaseAsync$2, AmazonBilling$makePurchaseAsync$2$1, AmazonBilling$makePurchaseAsync$2$2, AmazonBilling$normalizePurchaseData$2, AmazonBilling$normalizePurchaseData$2$invoke$$inlined$log$1, AmazonBilling$normalizePurchaseData$3, AmazonBilling$queryAllPurchases$1, AmazonBilling$queryProductDetailsAsync$1, AmazonBilling$queryProductDetailsAsync$1$1, AmazonBilling$queryProductDetailsAsync$1$1$1, AmazonBilling$queryProductDetailsAsync$1$1$2, AmazonBilling$queryPurchases$1, AmazonBilling$queryPurchases$1$1, AmazonBilling$queryPurchases$1$1$1, AmazonBilling$queryPurchases$1$2, AmazonBilling$shouldFinishTransactions$$inlined$log$1, AmazonBilling$toMapOfReceiptHashesToRestoredPurchases$lambda$5$$inlined$log$1, AmazonCache$amazonPostedTokensKey$2, AmazonCache$cacheSkusByToken$$inlined$log$1, AmazonOfferingParser$1, AmazonPurchasingData$Product, DefaultPurchasingServiceProvider$Creator, StoreProductConversionsKt$toStoreProduct$$inlined$log$1
- **com.revenuecat.purchases.amazon.attribution** (2): AmazonDeviceIdentifiersFetcher, AmazonDeviceIdentifiersFetcher$getDeviceIdentifiers$$inlined$log$1
- **com.revenuecat.purchases.amazon.handler** (21): ProductDataHandler, PurchaseHandler, PurchaseUpdatesHandler, PurchaseUpdatesHandlerKt, UserDataHandler, ProductDataHandler$Companion, ProductDataHandler$Request, ProductDataHandler$getProductData$$inlined$log$1, ProductDataHandler$handleSuccessfulProductDataResponse$$inlined$log$1, ProductDataHandler$handleSuccessfulProductDataResponse$$inlined$log$2, ProductDataHandler$onProductDataResponse$$inlined$log$1, ProductDataHandler$onProductDataResponse$$inlined$log$2, PurchaseHandler$PurchaseRequest, PurchaseHandler$createRequestIdResultReceiver$1, PurchaseHandler$onPurchaseResponse$$inlined$log$1, PurchaseHandler$purchase$$inlined$log$1, PurchaseUpdatesHandler$onPurchaseUpdatesResponse$$inlined$log$1, UserDataHandler$Companion, UserDataHandler$Request, UserDataHandler$getUserData$lambda$4$$inlined$log$1, UserDataHandler$onUserDataResponse$$inlined$log$1
- **com.revenuecat.purchases.amazon.listener** (8): ProductDataResponseListener, PurchaseResponseListener, PurchaseUpdatesResponseListener, UserDataResponseListener, ProductDataResponseListener$DefaultImpls, PurchaseResponseListener$DefaultImpls, PurchaseUpdatesResponseListener$DefaultImpls, UserDataResponseListener$DefaultImpls
- **com.revenuecat.purchases.amazon.purchasing** (5): ProxyAmazonBillingActivity, ProxyAmazonBillingActivityBroadcastReceiver, ProxyAmazonBillingDelegate, ProxyAmazonBillingActivity$Companion, ProxyAmazonBillingActivityBroadcastReceiver$Companion
- **com.revenuecat.purchases.backup** (3): RevenueCatBackupAgent, RevenueCatBackupAgentKt, RevenueCatBackupAgent$Companion
- **com.revenuecat.purchases.blockstore** (13): BlockstoreHelper, a, BlockstoreHelper$Companion, BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$1, BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion$1, BlockstoreHelper$clearUserIdBackupIfNeeded$1, BlockstoreHelper$clearUserIdBackupIfNeeded$1$1, BlockstoreHelper$getBlockstoreData$2$1, BlockstoreHelper$getBlockstoreData$2$2, BlockstoreHelper$sam$com_google_android_gms_tasks_OnSuccessListener$0, BlockstoreHelper$storeUserIdIfNeeded$1, BlockstoreHelper$storeUserIdIfNeeded$6$1, BlockstoreHelper$storeUserIdIfNeeded$6$2
- **com.revenuecat.purchases.checkpoints** (17): CheckpointEvent, CheckpointResolution, CheckpointWorkflowResolver, CheckpointWorkflowResolverImpl, CheckpointResolution$MatchedOffering, CheckpointResolution$MatchedWorkflow, CheckpointResolution$NoAction, CheckpointResolution$NoAction$Reason, CheckpointWorkflowResolverImpl$AudienceUnavailableException, CheckpointWorkflowResolverImpl$Companion, CheckpointWorkflowResolverImpl$attemptResolve$1, CheckpointWorkflowResolverImpl$attemptResolve$matchResult$1, CheckpointWorkflowResolverImpl$loadOffering$1, CheckpointWorkflowResolverImpl$resolve$1, CheckpointWorkflowResolverImpl$resolveOfferingRule$1, CheckpointWorkflowResolverImpl$resolveRule$1, CheckpointWorkflowResolverImpl$resolveUiRule$1
- **com.revenuecat.purchases.common** (109): AppConfig, Backend, BackendErrorCode, BackendHelper, BackendHelperKt, BackendKt, BackgroundAwareCallbackCacheKey, BillingAbstract, BillingAbstractKt, CancellableContinuationExtensionsKt, Config, Constants, CustomVariableKeyValidator, CustomerInfoFactory, DateProvider, DefaultDateProvider, DefaultLocaleProvider, DefaultLogHandler, Delay, Dispatcher, DispatcherConstants, DurationExtensionsKt, EntitlementInfoFactoriesKt, ErrorsKt, FileHelper, GetOfferingsErrorHandlingBehavior, GetRemoteConfigErrorHandlingBehavior, GoogleOfferingParser, GooglePlatformProductId, HTTPClient, HTTPResponseOriginalSource, HTTPResponseOriginalSourceKt, IntExtensionsKt, JsonProvider, LocaleProvider, LogIntent, LogUtilsKt, LogWrapperKt, OfferingParser, OfferingParserKt, PlatformInfo, PlatformProductId, PostReceiptErrorHandlingBehavior, PurchaseExtensionsKt, ReceiptInfo, ReceiptInfoKt, ReplaceProductInfo, RequestResponseListener, SharedConstants, SharedPreferencesManager, StorePlatformKt, SubscriberAttributeError, UtilsKt, AppConfig$Companion, AppConfig$baseURL$lambda$1$$inlined$log$1, Backend$Companion, Backend$Companion$json$1, Backend$aliasUsers$call$1, Backend$getCustomerCenterConfig$call$1, Backend$getCustomerInfo$call$1, Backend$getOfferings$call$1, Backend$getProductEntitlementMapping$call$1, Backend$getRemoteConfig$call$1, Backend$getRemoteConfigFallback$call$1, Backend$getRewardVerificationResult$call$1, Backend$getVirtualCurrencies$call$1, Backend$getWebBillingProducts$call$1, Backend$logIn$call$1, Backend$postCreateSupportTicket$call$1, Backend$postDiagnostics$call$1, Backend$postEvents$call$1, Backend$postReceiptData$call$1, Backend$postRedeemWebPurchase$call$1, BackendErrorCode$Companion, BackendHelper$performRequest$1, BillingAbstract$PurchasesUpdatedListener, BillingAbstract$StateListener, Delay$Companion, Dispatcher$AsyncCall, Dispatcher$Companion, FileHelper$readFilePerLines$1, FileHelper$removeFirstLinesFromFile$1, GoogleOfferingParser$1, HTTPClient$AttemptOutcome, HTTPClient$AttemptOutcome$Completed, HTTPClient$AttemptOutcome$DefaultImpls, HTTPClient$AttemptOutcome$Failed, HTTPClient$Companion, HTTPClient$getInputStream$$inlined$log$1, HTTPClient$performAttempt$1, HTTPClient$performRequest$$inlined$log$1, HTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1, HTTPClient$sourceToRetryOn$lambda$8$$inlined$log$1, JsonProvider$Companion, JsonProvider$Companion$defaultJson$1, LogUtilsKt$errorLog$$inlined$log$1, LogUtilsKt$errorLog$$inlined$log$2, LogWrapperKt$log$fullMessageBuilder$1, OfferingParser$1, OfferingParser$createOfferings$$inlined$log$1, OfferingParser$createPaywallComponents$2, ReceiptInfo$$serializer, ReceiptInfo$Companion, SharedPreferencesManager$1, SharedPreferencesManager$Companion, SharedPreferencesManager$migratePreferenceValue$$inlined$log$1, SharedPreferencesManager$performMigration$$inlined$log$1, SharedPreferencesManager$performMigration$$inlined$log$2, SharedPreferencesManager$performMigration$$inlined$log$3
- **com.revenuecat.purchases.common.audiences** (6): Audience, AudiencesConfigProvider, JsonObjectStringSerializer, Audience$$serializer, Audience$Companion, AudiencesConfigProvider$getAudience$1
- **com.revenuecat.purchases.common.caching** (39): DateExtensionsKt, DeviceCache, DeviceCacheKt, InMemoryCachedObject, LocalTransactionMetadata, LocalTransactionMetadataStore, TokenCacheEntry, WorkflowMetadata, DateExtensionsKt$isCacheStale$1, DateExtensionsKt$isCacheStale$lambda$1$$inlined$log$1, DeviceCache$Companion, DeviceCache$addSuccessfullyPostedToken$$inlined$log$1, DeviceCache$addSuccessfullyPostedToken$$inlined$log$2, DeviceCache$apiKeyPrefix$2, DeviceCache$appUserIDCacheKey$2, DeviceCache$cleanPreviouslySentTokens$$inlined$log$1, DeviceCache$customerInfoCachesLastUpdatedCacheBaseKey$2, DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$1, DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$2, DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$3, DeviceCache$getPreviouslySentHashedTokens$lambda$21$$inlined$log$1, DeviceCache$legacyAppUserIDCacheKey$2, DeviceCache$legacyTokensCacheKey$2, DeviceCache$loadTokenMapFromPreferences$$inlined$log$1, DeviceCache$offeringsResponseCacheKey$2, DeviceCache$productEntitlementMappingCacheKey$2, DeviceCache$productEntitlementMappingLastUpdatedCacheKey$2, DeviceCache$saveTokenMap$$inlined$log$1, DeviceCache$storefrontCacheKey$2, DeviceCache$tokensCacheKey$2, DeviceCache$virtualCurrenciesCacheBaseKey$2, DeviceCache$virtualCurrenciesLastUpdatedCacheBaseKey$2, LocalTransactionMetadata$$serializer, LocalTransactionMetadata$Companion, LocalTransactionMetadataStore$Companion, TokenCacheEntry$$serializer, TokenCacheEntry$Companion, WorkflowMetadata$$serializer, WorkflowMetadata$Companion
- **com.revenuecat.purchases.common.checkpoints** (19): CheckpointResponse, CheckpointResponseKt, CheckpointRule, CheckpointRulesResolution, CheckpointRulesSerializer, CheckpointsConfigProvider, CheckpointResponse$$serializer, CheckpointResponse$Companion, CheckpointRule$$serializer, CheckpointRule$Companion, CheckpointRulesResolution$Disabled, CheckpointRulesResolution$Found, CheckpointRulesResolution$NotConfigured, CheckpointRulesResolution$Unavailable, CheckpointsConfigProvider$attemptRead$1, CheckpointsConfigProvider$classifyUnresolved$1, CheckpointsConfigProvider$readCheckpoint$$inlined$blobData$1, CheckpointsConfigProvider$readCheckpoint$1, CheckpointsConfigProvider$resolveCheckpoint$1
- **com.revenuecat.purchases.common.events** (83): BackendEvent, BackendStoredEvent, BackendStoredEventKt, EventsManager, EventsRequest, FeatureEvent, BackendEvent$Ad, BackendEvent$Ad$$serializer, BackendEvent$Ad$Companion, BackendEvent$Checkpoint, BackendEvent$Checkpoint$$serializer, BackendEvent$Checkpoint$Companion, BackendEvent$Companion, BackendEvent$Companion$1, BackendEvent$CustomPaywall, BackendEvent$CustomPaywall$$serializer, BackendEvent$CustomPaywall$Companion, BackendEvent$CustomPaywallPresentedOfferingContextData, BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer, BackendEvent$CustomPaywallPresentedOfferingContextData$Companion, BackendEvent$CustomerCenter, BackendEvent$CustomerCenter$$serializer, BackendEvent$CustomerCenter$Companion, BackendEvent$Paywalls, BackendEvent$Paywalls$$serializer, BackendEvent$Paywalls$Companion, BackendEvent$PresentedOfferingContextData, BackendEvent$PresentedOfferingContextData$$serializer, BackendEvent$PresentedOfferingContextData$Companion, BackendEvent$Workflows, BackendEvent$Workflows$$serializer, BackendEvent$Workflows$Companion, BackendEvent$Workflows$Context, BackendEvent$Workflows$Context$$serializer, BackendEvent$Workflows$Context$Companion, BackendEvent$Workflows$Properties, BackendEvent$Workflows$Properties$$serializer, BackendEvent$Workflows$Properties$Companion, BackendStoredEvent$Ad, BackendStoredEvent$Ad$$serializer, BackendStoredEvent$Ad$Companion, BackendStoredEvent$Checkpoint, BackendStoredEvent$Checkpoint$$serializer, BackendStoredEvent$Checkpoint$Companion, BackendStoredEvent$Companion, BackendStoredEvent$Companion$1, BackendStoredEvent$CustomPaywall, BackendStoredEvent$CustomPaywall$$serializer, BackendStoredEvent$CustomPaywall$Companion, BackendStoredEvent$CustomerCenter, BackendStoredEvent$CustomerCenter$$serializer, BackendStoredEvent$CustomerCenter$Companion, BackendStoredEvent$Paywalls, BackendStoredEvent$Paywalls$$serializer, BackendStoredEvent$Paywalls$Companion, BackendStoredEvent$Workflows, BackendStoredEvent$Workflows$$serializer, BackendStoredEvent$Workflows$Companion, EventsManager$Companion, EventsManager$Companion$adEvents$1, EventsManager$Companion$adEvents$2, EventsManager$Companion$backendEvents$1, EventsManager$Companion$backendEvents$2, EventsManager$Companion$json$1, EventsManager$Companion$paywalls$1, EventsManager$Companion$paywalls$2, EventsManager$debugEventListener$callback$1$1, EventsManager$flushEvents$1, EventsManager$flushLegacyEvents$1, EventsManager$flushLegacyEvents$1$4, EventsManager$flushLegacyEvents$1$4$2, EventsManager$flushLegacyEvents$1$5, EventsManager$flushLegacyEvents$1$5$2, EventsManager$flushNextBatch$5, EventsManager$flushNextBatch$5$2, EventsManager$flushNextBatch$6, EventsManager$flushNextBatch$6$3, EventsManager$getLegacyPaywallsStoredEvents$1, EventsManager$getStoredEvents$1, EventsManager$track$1, EventsRequest$$serializer, EventsRequest$Companion, FeatureEvent$DefaultImpls
- **com.revenuecat.purchases.common.localrules** (33): DeviceDimensionProvider, LocalRule, LocalRulesEvaluationException, LocalRulesEvaluator, RulesDimensionNamespace, RulesDimensionProvider, RulesDimensionResolutionException, RulesDimensionResolver, RulesDimensionResolverKt, RulesDimensionSnapshot, RulesDimensionValue, RulesEngineLoggerBridge, StoreDimensionProvider, SubscriberAttributesDimensionProvider, DeviceDimensionProvider$Companion, LocalRulesEvaluationException$DimensionResolution, LocalRulesEvaluationException$PredicateEvaluation, LocalRulesEvaluator$match$1, LocalRulesEvaluator$match$2, LocalRulesEvaluator$match$3, RulesDimensionResolutionException$ConflictingDimension, RulesDimensionResolutionException$ProviderFailed, RulesDimensionResolver$snapshot$1, RulesDimensionValue$BoolValue, RulesDimensionValue$DateValue, RulesDimensionValue$DoubleValue, RulesDimensionValue$IntValue, RulesDimensionValue$ObjectListValue, RulesDimensionValue$ObjectValue, RulesDimensionValue$StringValue, StoreDimensionProvider$Companion, StoreDimensionProvider$dimensions$1, SubscriberAttributesDimensionProvider$Companion
- **com.revenuecat.purchases.common.offerings** (37): OfferingsCache, OfferingsFactory, OfferingsManager, OfferingsResultData, a, b, OfferingsFactory$createOfferings$$inlined$log$1, OfferingsFactory$createOfferings$1, OfferingsFactory$createOfferings$1$invoke$$inlined$log$1, OfferingsFactory$createOfferings$1$invoke$lambda$3$$inlined$log$1, OfferingsFactory$createOfferings$2, OfferingsFactory$getStoreProductsById$1, OfferingsFactory$getStoreProductsById$1$1$1, OfferingsFactory$getStoreProductsById$1$1$2, OfferingsFactory$getStoreProductsById$2, OfferingsManager$createAndCacheOfferings$1, OfferingsManager$createAndCacheOfferings$2, OfferingsManager$createAndCacheOfferings$2$dispatchSuccess$1, OfferingsManager$createAndCacheOfferings$2$dispatchSuccess$1$1, OfferingsManager$createAndCacheOfferings$2$invoke$$inlined$log$1, OfferingsManager$createTrackedOfferingsCallbacks$onErrorWithTracking$1, OfferingsManager$createTrackedOfferingsCallbacks$onSuccessWithTracking$1, OfferingsManager$fetchAndCacheOfferings$$inlined$log$1, OfferingsManager$fetchAndCacheOfferings$1, OfferingsManager$fetchAndCacheOfferings$3, OfferingsManager$fetchAndCacheOfferings$4, OfferingsManager$fetchOfferingsFromNetwork$$inlined$log$1, OfferingsManager$fetchOfferingsFromNetwork$2, OfferingsManager$fetchOfferingsFromNetwork$3, OfferingsManager$getOfferings$1, OfferingsManager$handleErrorFetchingOfferings$$inlined$log$1, OfferingsManager$handleErrorFetchingOfferings$2, OfferingsManager$onAppForeground$$inlined$log$1, OfferingsManager$vendCachedOfferingsAndMaybeRefresh$$inlined$log$1, OfferingsManager$vendCachedOfferingsAndMaybeRefresh$$inlined$log$2, OfferingsManager$vendCachedOfferingsAndMaybeRefresh$dispatchSuccess$1, OfferingsManager$vendCachedOfferingsAndMaybeRefresh$dispatchSuccess$1$1
- **com.revenuecat.purchases.common.offlineentitlements** (15): OfflineCustomerInfoCalculator, OfflineEntitlementsManager, OfflineEntitlementsManagerKt, ProductEntitlementMapping, PurchasedProduct, PurchasedProductsFetcher, OfflineCustomerInfoCalculator$computeOfflineCustomerInfo$1, OfflineCustomerInfoCalculator$computeOfflineCustomerInfo$2, OfflineEntitlementsManager$calculateAndCacheOfflineCustomerInfo$2, OfflineEntitlementsManager$calculateAndCacheOfflineCustomerInfo$3, OfflineEntitlementsManager$updateProductEntitlementMappingCacheIfStale$2, OfflineEntitlementsManager$updateProductEntitlementMappingCacheIfStale$3, ProductEntitlementMapping$Companion, ProductEntitlementMapping$Mapping, PurchasedProductsFetcher$queryActiveProducts$1
- **com.revenuecat.purchases.common.remoteconfig** (84): ConfigItemSerializer, ConfigTopic, ConfigTopicSerializer, DefaultRemoteConfigSourceProvider, GenerationGuardedCache, PersistedRemoteConfigurationState, RemoteConfigBlobFetcher, RemoteConfigBlobFetcherKt, RemoteConfigBlobStore, RemoteConfigCommitListener, RemoteConfigDiskCache, RemoteConfigFetchContext, RemoteConfigManager, RemoteConfigManagerKt, RemoteConfigSource, RemoteConfigSourceHandle, RemoteConfigSourceProvider, RemoteConfigTopic, RemoteConfigTopicStore, RemoteConfigUtils, RemoteConfiguration, RemoteConfigurationKt, SourceFailover, WeightedSource, WeightedSourceSelector, ConfigTopic$Companion, ConfigTopic$Companion$canonicalize$$inlined$sortedBy$1, ConfigTopic$Companion$sha256Hex$1, ConfigTopic$contentHash$2, DefaultRemoteConfigSourceProvider$Companion, PersistedRemoteConfigurationState$$serializer, PersistedRemoteConfigurationState$Companion, RemoteConfigBlobFetcher$1$1, RemoteConfigBlobFetcher$Companion, RemoteConfigBlobFetcher$DownloadOutcome, RemoteConfigBlobFetcher$PendingDownload, RemoteConfigBlobFetcher$Priority, RemoteConfigBlobFetcher$ensureDownloaded$4, RemoteConfigBlobFetcher$ensureDownloaded$4$1$1, RemoteConfigBlobFetcher$prefetch$1, RemoteConfigBlobFetcher$runWorker$1, RemoteConfigBlobFetcher$special$$inlined$compareByDescending$1, RemoteConfigBlobFetcher$special$$inlined$thenBy$1, RemoteConfigBlobStore$Companion, RemoteConfigBlobStore$loadedRefs$1$scanned$2, RemoteConfigBlobStore$loadedRefs$1$scanned$3, RemoteConfigCommitListener$DefaultImpls, RemoteConfigDiskCache$Companion, RemoteConfigManager$1, RemoteConfigManager$2, RemoteConfigManager$Companion, RemoteConfigManager$awaitConfigForRead$1, RemoteConfigManager$awaitInFlightRefresh$1, RemoteConfigManager$awaitTopicAndPrefetchBlobsReady$2, RemoteConfigManager$blobData$2, RemoteConfigManager$blobData$4, RemoteConfigManager$committedItem$1, RemoteConfigManager$committedTopic$1, RemoteConfigManager$committedTopicAfterInFlightRefresh$2, RemoteConfigManager$committedTopicOrNull$2, RemoteConfigManager$fetchFromFallback$2, RemoteConfigManager$fetchFromFallback$2$1, RemoteConfigManager$fetchFromFallback$3, RemoteConfigManager$handleMainRefreshSuccess$2, RemoteConfigManager$handleNotModified$2, RemoteConfigManager$handleRefreshError$$inlined$log$1, RemoteConfigManager$issueConfigRequest$3, RemoteConfigManager$issueConfigRequest$4, RemoteConfigManager$mergeItemsBlobData$2, RemoteConfigManager$mergeItemsBlobData$4, RemoteConfigManager$mergedBlobObject$1, RemoteConfigManager$mergedBlobObject$resolved$1, RemoteConfigManager$mergedBlobObject$resolved$1$1$1, RemoteConfigManager$persist$1$changed$1, RemoteConfigManager$resolveBlobBytes$1, RemoteConfigManager$topic$2, RemoteConfigSourceHandle$Purpose, RemoteConfigSourceProvider$DefaultImpls, RemoteConfiguration$$serializer, RemoteConfiguration$Companion, RemoteConfiguration$ConfigItem, RemoteConfiguration$ConfigItem$Companion, WeightedSourceSelector$Companion, WeightedSourceSelector$Companion$computeOrder$$inlined$sortedBy$1
- **com.revenuecat.purchases.common.responses** (9): CustomerInfoResponseJsonKeys, EntitlementsResponseJsonKeys, ProductResponseJsonKeys, SubscriptionInfoResponse, SubscriptionInfoResponse$$serializer, SubscriptionInfoResponse$Companion, SubscriptionInfoResponse$PriceResponse, SubscriptionInfoResponse$PriceResponse$$serializer, SubscriptionInfoResponse$PriceResponse$Companion
- **com.revenuecat.purchases.common.security** (10): EncryptedItemStorage, SecureItemAttributes, SecureItemStorage, SecureStorageException, EncryptedItemStorage$Companion, EncryptedItemStorage$Companion$create$1, EncryptedItemStorage$Companion$create$2, EncryptedItemStorage$Companion$create$key$1, EncryptedItemStorage$Partition, SecureItemStorage$DefaultImpls
- **com.revenuecat.purchases.common.subscriberattributes** (42): DeviceIdentifiersFetcher, ReservedSubscriberAttribute, SpecialSubscriberAttributesKt, SubscriberAttributeKey, SubscriberAttributeKey$AttributionIds, SubscriberAttributeKey$AttributionIds$Adjust, SubscriberAttributeKey$AttributionIds$Airbridge, SubscriberAttributeKey$AttributionIds$AppsFlyer, SubscriberAttributeKey$AttributionIds$Appstack, SubscriberAttributeKey$AttributionIds$CleverTap, SubscriberAttributeKey$AttributionIds$Facebook, SubscriberAttributeKey$AttributionIds$Kochava, SubscriberAttributeKey$AttributionIds$Mparticle, SubscriberAttributeKey$AttributionIds$Singular, SubscriberAttributeKey$AttributionIds$SolarEngineAccountId, SubscriberAttributeKey$AttributionIds$SolarEngineDistinctId, SubscriberAttributeKey$AttributionIds$SolarEngineVisitorId, SubscriberAttributeKey$CampaignParameters, SubscriberAttributeKey$CampaignParameters$Ad, SubscriberAttributeKey$CampaignParameters$AdGroup, SubscriberAttributeKey$CampaignParameters$Campaign, SubscriberAttributeKey$CampaignParameters$Creative, SubscriberAttributeKey$CampaignParameters$Keyword, SubscriberAttributeKey$CampaignParameters$MediaSource, SubscriberAttributeKey$Custom, SubscriberAttributeKey$DeviceIdentifiers, SubscriberAttributeKey$DeviceIdentifiers$AmazonAdID, SubscriberAttributeKey$DeviceIdentifiers$DeviceVersion, SubscriberAttributeKey$DeviceIdentifiers$GPSAdID, SubscriberAttributeKey$DeviceIdentifiers$IP, SubscriberAttributeKey$DisplayName, SubscriberAttributeKey$Email, SubscriberAttributeKey$FCMTokens, SubscriberAttributeKey$IntegrationIds, SubscriberAttributeKey$IntegrationIds$Airship, SubscriberAttributeKey$IntegrationIds$FirebaseAppInstanceId, SubscriberAttributeKey$IntegrationIds$MixpanelDistinctId, SubscriberAttributeKey$IntegrationIds$OneSignal, SubscriberAttributeKey$IntegrationIds$OneSignalUserId, SubscriberAttributeKey$IntegrationIds$PostHogUserId, SubscriberAttributeKey$IntegrationIds$TenjinAnalyticsInstallationId, SubscriberAttributeKey$PhoneNumber
- **com.revenuecat.purchases.common.verification** (20): DefaultSignatureVerifier, IntermediateSignatureHelper, InvalidSignatureSizeException, Signature, SignatureKt, SignatureVerificationException, SignatureVerificationMode, SignatureVerifier, SigningManager, DefaultSignatureVerifier$Companion, Signature$Companion, Signature$Component, Signature$Component$Companion, SignatureVerificationMode$Companion, SignatureVerificationMode$Disabled, SignatureVerificationMode$Enforced, SignatureVerificationMode$Informational, SigningManager$Companion, SigningManager$Parameters, SigningManager$getPostParamsForSigningHeaderIfNeeded$header$1
- **com.revenuecat.purchases.common.workflows** (70): PublishedWorkflow, WorkflowAssetPrewarmer, WorkflowExitOffer, WorkflowJsonParser, WorkflowManager, WorkflowResolution, WorkflowScreen, WorkflowScreenOrderKt, WorkflowScreenType, WorkflowStep, WorkflowTrigger, WorkflowTriggerAction, WorkflowTriggerActionSerializer, WorkflowTriggerType, WorkflowTriggerTypeDeserializer, WorkflowsConfigProvider, PublishedWorkflow$$serializer, PublishedWorkflow$Companion, WorkflowAssetPrewarmer$loadUiConfig$1, WorkflowAssetPrewarmer$onWorkflowLoaded$1, WorkflowManager$awaitBestEffort$1, WorkflowManager$getWorkflow$1, WorkflowManager$getWorkflowBody$1, WorkflowManager$loadUiConfig$1, WorkflowManager$onPaywallConfigReady$1, WorkflowManager$onPaywallConfigReady$readiness$1$1, WorkflowManager$onPaywallConfigReady$readiness$1$1$1, WorkflowManager$onPaywallConfigReady$readiness$1$1$2, WorkflowManager$onPaywallConfigReady$readiness$1$2$1, WorkflowManager$prewarmWorkflowAssets$1, WorkflowManager$readyUiConfig$1, WorkflowResolution$Disabled, WorkflowResolution$Found, WorkflowResolution$NoWorkflow, WorkflowResolution$Unavailable, WorkflowScreen$$serializer, WorkflowScreen$Companion, WorkflowStep$$serializer, WorkflowStep$Companion, WorkflowTrigger$$serializer, WorkflowTrigger$Companion, WorkflowTriggerAction$Companion, WorkflowTriggerAction$Step, WorkflowTriggerAction$Step$$serializer, WorkflowTriggerAction$Step$Companion, WorkflowTriggerAction$Unknown, WorkflowTriggerAction$Unknown$1, WorkflowTriggerActionSerializer$1, WorkflowTriggerActionSerializer$2, WorkflowTriggerType$Companion, WorkflowsConfigProvider$1, WorkflowsConfigProvider$2, WorkflowsConfigProvider$Cached, WorkflowsConfigProvider$Companion, WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1, WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1$1, WorkflowsConfigProvider$getWorkflow$1, WorkflowsConfigProvider$offeringIdByWorkflowId$1, WorkflowsConfigProvider$onConfigCommitted$1, WorkflowsConfigProvider$resolveWorkflow$1, WorkflowsConfigProvider$resolveWorkflowBody$1, WorkflowsConfigProvider$resolveWorkflowBytes$1, WorkflowsConfigProvider$resolveWorkflowBytes$2, WorkflowsConfigProvider$warm$1, WorkflowsConfigProvider$warm$4, WorkflowsConfigProvider$warm$workflows$1, WorkflowsConfigProvider$warm$workflows$1$1$1, WorkflowsConfigProvider$warm$workflows$2$1$1, WorkflowsConfigProvider$warmAsync$1, WorkflowsConfigProvider$workflowIdForOfferingId$1
- **com.revenuecat.purchases.common.workflows.events** (15): WorkflowEvent, WorkflowEvent$Close, WorkflowEvent$Close$$serializer, WorkflowEvent$Close$Companion, WorkflowEvent$Companion, WorkflowEvent$Companion$1, WorkflowEvent$CreationData, WorkflowEvent$CreationData$$serializer, WorkflowEvent$CreationData$Companion, WorkflowEvent$StepCompleted, WorkflowEvent$StepCompleted$$serializer, WorkflowEvent$StepCompleted$Companion, WorkflowEvent$StepStarted, WorkflowEvent$StepStarted$$serializer, WorkflowEvent$StepStarted$Companion
- **com.revenuecat.purchases.customercenter** (85): CustomActionData, CustomerCenterConfigData, CustomerCenterConfigDataKt, CustomerCenterListener, CustomerCenterManagementOption, CustomerCenterRoot, HelpPathsSerializer, Resumable, ScreenMapSerializer, ScreenOfferingExtensionsKt, CustomerCenterConfigData$$serializer, CustomerCenterConfigData$Appearance, CustomerCenterConfigData$Appearance$$serializer, CustomerCenterConfigData$Appearance$ColorInformation, CustomerCenterConfigData$Appearance$ColorInformation$$serializer, CustomerCenterConfigData$Appearance$ColorInformation$Companion, CustomerCenterConfigData$Appearance$Companion, CustomerCenterConfigData$Companion, CustomerCenterConfigData$HelpPath, CustomerCenterConfigData$HelpPath$$serializer, CustomerCenterConfigData$HelpPath$Companion, CustomerCenterConfigData$HelpPath$OpenMethod, CustomerCenterConfigData$HelpPath$OpenMethod$Companion, CustomerCenterConfigData$HelpPath$OpenMethod$Companion$1, CustomerCenterConfigData$HelpPath$PathDetail, CustomerCenterConfigData$HelpPath$PathDetail$Companion, CustomerCenterConfigData$HelpPath$PathDetail$Companion$1, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Companion, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$$serializer, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option$Companion, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$Companion, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$$serializer, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$CrossProductPromotion$Companion, CustomerCenterConfigData$HelpPath$PathType, CustomerCenterConfigData$HelpPath$PathType$Companion, CustomerCenterConfigData$HelpPath$PathType$Companion$1, CustomerCenterConfigData$Localization, CustomerCenterConfigData$Localization$$serializer, CustomerCenterConfigData$Localization$CommonLocalizedString, CustomerCenterConfigData$Localization$CommonLocalizedString$Companion, CustomerCenterConfigData$Localization$CommonLocalizedString$Companion$1, CustomerCenterConfigData$Localization$Companion, CustomerCenterConfigData$Localization$VariableName, CustomerCenterConfigData$Localization$VariableName$Companion, CustomerCenterConfigData$Localization$VariableName$Companion$valueMap$2, CustomerCenterConfigData$Screen, CustomerCenterConfigData$Screen$$serializer, CustomerCenterConfigData$Screen$Companion, CustomerCenterConfigData$Screen$ScreenType, CustomerCenterConfigData$Screen$ScreenType$Companion, CustomerCenterConfigData$Screen$ScreenType$Companion$1, CustomerCenterConfigData$ScreenOffering, CustomerCenterConfigData$ScreenOffering$$serializer, CustomerCenterConfigData$ScreenOffering$Companion, CustomerCenterConfigData$ScreenOffering$ScreenOfferingType, CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion, CustomerCenterConfigData$ScreenOffering$ScreenOfferingType$Companion$1, CustomerCenterConfigData$Support, CustomerCenterConfigData$Support$$serializer, CustomerCenterConfigData$Support$Companion, CustomerCenterConfigData$Support$SupportTickets, CustomerCenterConfigData$Support$SupportTickets$$serializer, CustomerCenterConfigData$Support$SupportTickets$Companion, CustomerCenterConfigData$Support$SupportTickets$CustomerDetails, CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer, CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$Companion, CustomerCenterConfigData$Support$SupportTickets$CustomerType, CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion, CustomerCenterConfigData$Support$SupportTickets$CustomerType$Companion$1, CustomerCenterListener$DefaultImpls, CustomerCenterManagementOption$Cancel, CustomerCenterManagementOption$CustomAction, CustomerCenterManagementOption$CustomUrl, CustomerCenterManagementOption$MissingPurchase, CustomerCenterRoot$$serializer, CustomerCenterRoot$Companion, Resumable$DefaultImpls, ScreenOfferingExtensionsKt$resolveOffering$1, ScreenOfferingExtensionsKt$resolveOffering$2
- **com.revenuecat.purchases.customercenter.events** (13): CustomerCenterDisplayMode, CustomerCenterEventType, CustomerCenterImpressionEvent, CustomerCenterSurveyOptionChosenEvent, CustomerCenterDisplayMode$Companion, CustomerCenterDisplayMode$Companion$1, CustomerCenterEventType$Companion, CustomerCenterEventType$Companion$1, CustomerCenterImpressionEvent$CreationData, CustomerCenterImpressionEvent$Data, CustomerCenterSurveyOptionChosenEvent$Companion, CustomerCenterSurveyOptionChosenEvent$CreationData, CustomerCenterSurveyOptionChosenEvent$Data
- **com.revenuecat.purchases.deeplinks** (4): DeepLinkParser, WebPurchaseRedemptionHelper, WebPurchaseRedemptionHelper$dispatchResult$1, WebPurchaseRedemptionHelper$handleRedeemWebPurchase$2
- **com.revenuecat.purchases.galaxy** (8): GalaxyBillingMode, GalaxyBillingWrapperFactory, GalaxyOfferingParser, GalaxyBillingMode$Companion, GalaxyBillingMode$Companion$ALWAYS_FAIL$1, GalaxyBillingMode$Companion$PRODUCTION$1, GalaxyBillingMode$Companion$TEST$1, GalaxyOfferingParser$1
- **com.revenuecat.purchases.galaxy.attribution** (1): GalaxyDeviceIdentifiersFetcher
- **com.revenuecat.purchases.google** (92): BillingClientParamBuildersKt, BillingFlowParamsExtensionsKt, BillingResponse, BillingResultExtensionsBillingIndependentKt, BillingResultExtensionsKt, BillingWrapper, BillingWrapperKt, ErrorsKt, PricingPhaseConversionsKt, ProductTypeConversionsKt, PurchaseContext, PurchaseStateConversionsKt, QueryProductDetailsParamsBuilderException, StoreProductConversionsKt, StoreTransactionConversionsKt, SubscriptionOptionConversionsKt, a, BillingResponse$BillingUnavailable, BillingResponse$Companion, BillingResponse$DeveloperError, BillingResponse$Error, BillingResponse$FeatureNotSupported, BillingResponse$ItemAlreadyOwned, BillingResponse$ItemNotOwned, BillingResponse$ItemUnavailable, BillingResponse$NetworkError, BillingResponse$OK, BillingResponse$ServiceDisconnected, BillingResponse$ServiceUnavailable, BillingResponse$Unknown, BillingResponse$UserCanceled, BillingWrapper$ClientFactory, BillingWrapper$Companion, BillingWrapper$acknowledge$$inlined$log$1, BillingWrapper$acknowledge$2, BillingWrapper$acknowledge$3, BillingWrapper$acknowledge$4, BillingWrapper$consumeAndSave$$inlined$log$1, BillingWrapper$consumeAndSave$addToken$1, BillingWrapper$consumePurchase$$inlined$log$1, BillingWrapper$consumePurchase$2, BillingWrapper$consumePurchase$3, BillingWrapper$consumePurchase$4, BillingWrapper$endConnection$lambda$16$lambda$15$lambda$14$$inlined$log$1, BillingWrapper$findPurchaseInPurchaseHistory$$inlined$log$1, BillingWrapper$findPurchaseInPurchaseHistory$2$1, BillingWrapper$findPurchaseInPurchaseHistory$2$2, BillingWrapper$findPurchaseInPurchaseHistory$2$3, BillingWrapper$getPurchaseType$1, BillingWrapper$getPurchaseType$1$1, BillingWrapper$getStoreTransaction$$inlined$log$1, BillingWrapper$getStoreTransaction$2$2, BillingWrapper$getStorefront$2, BillingWrapper$getStorefront$3, BillingWrapper$getStorefront$4, BillingWrapper$launchBillingFlow$$inlined$log$1, BillingWrapper$launchBillingFlow$2, BillingWrapper$launchBillingFlow$2$invoke$lambda$2$$inlined$log$1, BillingWrapper$makePurchaseAsync$$inlined$log$1, BillingWrapper$makePurchaseAsync$$inlined$log$2, BillingWrapper$makePurchaseAsync$4, BillingWrapper$onBillingServiceDisconnected$$inlined$log$1, BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$1, BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$2, BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$3, BillingWrapper$onPurchasesUpdated$$inlined$log$1, BillingWrapper$onPurchasesUpdated$1$1, BillingWrapper$onPurchasesUpdated$2$2$1, BillingWrapper$performStartConnection$$inlined$log$1, BillingWrapper$performStartConnection$$inlined$log$2, BillingWrapper$queryAllPurchases$1, BillingWrapper$queryAllPurchases$1$1, BillingWrapper$queryProductDetailsAsync$$inlined$log$1, BillingWrapper$queryProductDetailsAsync$useCase$1, BillingWrapper$queryProductDetailsAsync$useCase$2, BillingWrapper$queryPurchaseHistoryAsync$$inlined$log$1, BillingWrapper$queryPurchaseHistoryAsync$2, BillingWrapper$queryPurchaseHistoryAsync$3, BillingWrapper$queryPurchaseType$1, BillingWrapper$queryPurchaseType$2, BillingWrapper$queryPurchaseType$3, BillingWrapper$queryPurchaseType$4, BillingWrapper$queryPurchases$$inlined$log$1, BillingWrapper$queryPurchases$2, BillingWrapper$queryPurchases$3, BillingWrapper$retryBillingServiceConnectionWithExponentialBackoff$$inlined$log$1, BillingWrapper$retryBillingServiceConnectionWithExponentialBackoff$$inlined$log$2, BillingWrapper$showInAppMessagesIfNeeded$2, BillingWrapper$showInAppMessagesIfNeeded$2$2, BillingWrapper$withConnectedClient$$inlined$log$1, StoreProductConversionsKt$toStoreProducts$lambda$10$$inlined$log$1, StoreProductConversionsKt$toStoreProducts$lambda$10$lambda$7$$inlined$log$1
- **com.revenuecat.purchases.google.attribution** (8): GoogleDeviceIdentifiersFetcher, GoogleDeviceIdentifiersFetcher$getAdvertisingID$$inlined$log$1, GoogleDeviceIdentifiersFetcher$getAdvertisingID$$inlined$log$2, GoogleDeviceIdentifiersFetcher$getAdvertisingID$$inlined$log$3, GoogleDeviceIdentifiersFetcher$getAdvertisingID$$inlined$log$4, GoogleDeviceIdentifiersFetcher$getAdvertisingID$$inlined$log$5, GoogleDeviceIdentifiersFetcher$getAdvertisingID$$inlined$log$6, GoogleDeviceIdentifiersFetcher$getAdvertisingID$$inlined$log$7
- **com.revenuecat.purchases.google.usecase** (56): AcknowledgePurchaseUseCase, AcknowledgePurchaseUseCaseParams, BillingClientUseCase, BillingClientUseCaseKt, ConsumePurchaseUseCase, ConsumePurchaseUseCaseParams, GetBillingConfigUseCase, GetBillingConfigUseCaseParams, QueryProductDetailsUseCase, QueryProductDetailsUseCaseParams, QueryPurchaseHistoryUseCase, QueryPurchaseHistoryUseCaseParams, QueryPurchasesByTypeUseCase, QueryPurchasesByTypeUseCaseParams, QueryPurchasesUseCase, QueryPurchasesUseCaseParams, UseCaseParams, a, b, c, AcknowledgePurchaseUseCase$executeAsync$1, AcknowledgePurchaseUseCase$executeAsync$1$1$1, AcknowledgePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$1, AcknowledgePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$2, BillingClientUseCase$backoffOrErrorIfServiceUnavailable$$inlined$log$1, BillingClientUseCase$forwardError$$inlined$log$1, BillingClientUseCase$processResult$$inlined$log$1, BillingClientUseCase$processResult$1, BillingClientUseCase$processResult$2, BillingClientUseCase$run$1, BillingClientUseCase$withConnectedClient$$inlined$log$1, ConsumePurchaseUseCase$executeAsync$1, ConsumePurchaseUseCase$executeAsync$1$1$1, ConsumePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$1, ConsumePurchaseUseCase$executeAsync$1$1$1$invoke$$inlined$log$2, GetBillingConfigUseCase$executeAsync$1, GetBillingConfigUseCase$executeAsync$1$invoke$lambda$1$$inlined$log$1, QueryProductDetailsUseCase$executeAsync$$inlined$log$1, QueryProductDetailsUseCase$executeAsync$2, QueryProductDetailsUseCase$onOk$$inlined$log$1, QueryProductDetailsUseCase$onOk$$inlined$log$2, QueryProductDetailsUseCase$onOk$2$1, QueryProductDetailsUseCase$onOk$4$1$1, QueryProductDetailsUseCase$onOk$lambda$12$$inlined$log$1, QueryProductDetailsUseCase$onOk$lambda$6$$inlined$log$1, QueryProductDetailsUseCase$onOk$lambda$9$$inlined$log$1, QueryProductDetailsUseCase$queryProductDetailsAsyncEnsuringOneResponse$lambda$14$$inlined$log$1, QueryPurchaseHistoryUseCase$executeAsync$1, QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$$inlined$log$1, QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$$inlined$log$2, QueryPurchaseHistoryUseCase$executeAsync$1$invoke$lambda$7$lambda$6$lambda$3$$inlined$log$1, QueryPurchasesByTypeUseCase$executeAsync$1, QueryPurchasesByTypeUseCase$queryPurchasesAsyncWithTrackingEnsuringOneResponse$lambda$2$$inlined$log$1, QueryPurchasesUseCase$executeAsync$1, QueryPurchasesUseCase$executeAsync$1$1, QueryPurchasesUseCase$executeAsync$1$1$1
- **com.revenuecat.purchases.identity** (17): IdentityManager, IdentityManager$Companion, IdentityManager$aliasCurrentUserIdTo$2$1, IdentityManager$aliasCurrentUserIdTo$2$1$invoke$lambda$1$$inlined$log$1, IdentityManager$aliasCurrentUserIdTo$2$2, IdentityManager$configure$$inlined$log$1, IdentityManager$configure$$inlined$log$2, IdentityManager$configure$$inlined$log$3, IdentityManager$configure$2, IdentityManager$generateRandomID$lambda$12$$inlined$log$1, IdentityManager$logIn$$inlined$log$1, IdentityManager$logIn$4, IdentityManager$logIn$4$1, IdentityManager$logIn$4$1$invoke$lambda$1$$inlined$log$1, IdentityManager$logOut$$inlined$log$1, IdentityManager$logOut$3, IdentityManager$logOut$3$invoke$$inlined$log$1
- **com.revenuecat.purchases.interfaces** (27): Callback, GetAmazonLWAConsentStatusCallback, GetCustomerCenterConfigCallback, GetRewardVerificationResultCallback, GetStoreProductsCallback, GetStorefrontCallback, GetStorefrontLocaleCallback, GetVirtualCurrenciesCallback, LogInCallback, ManageSubscriptionsCallback, PollRewardVerificationCallback, ProductChangeCallback, PurchaseCallback, PurchaseErrorCallback, ReceiveCustomerInfoCallback, ReceiveOfferingsCallback, RedeemWebPurchaseListener, StorefrontProvider, SyncAttributesAndOfferingsCallback, SyncPurchasesCallback, UpdatedCustomerInfoListener, RedeemWebPurchaseListener$Result, RedeemWebPurchaseListener$Result$Error, RedeemWebPurchaseListener$Result$Expired, RedeemWebPurchaseListener$Result$InvalidToken, RedeemWebPurchaseListener$Result$PurchaseBelongsToOtherUser, RedeemWebPurchaseListener$Result$Success
- **com.revenuecat.purchases.models** (66): BillingFeature, Checksum, ChecksumKt, ComparableData, GoogleInstallmentsInfo, GooglePurchasingData, GoogleReplacementMode, GoogleStoreProduct, GoogleStoreProductKt, GoogleSubscriptionOption, InAppMessageType, InstallmentsInfo, OfferPaymentMode, Period, PeriodConstants, PeriodKt, PeriodSerializer, Price, PriceSerializer, PricingPhase, PricingPhaseSerializer, PurchaseState, PurchaseType, PurchasingData, RawDataContainer, RecurrenceMode, RecurrenceModeKt, RecurrenceModeSerializer, StoreProduct, StoreReplacementMode, StoreReplacementModeConversionsKt, StoreReplacementModeMapping, StoreTransaction, SubscriptionOption, SubscriptionOptions, SubscriptionOptionsKt, TestStoreProduct, TestSubscriptionOption, Transaction, Checksum$$serializer, Checksum$Algorithm, Checksum$Algorithm$Companion, Checksum$Algorithm$Companion$1, Checksum$ChecksumValidationException, Checksum$Companion, ChecksumKt$toHexString$1, GooglePurchasingData$InAppProduct, GooglePurchasingData$Subscription, GoogleReplacementMode$CREATOR, Period$Creator, Period$Factory, Period$Unit, PeriodKt$toPeriod$1$toInt$1, PeriodSerializer$descriptor$1, Price$Creator, PriceSerializer$descriptor$1, PricingPhase$Creator, PricingPhaseSerializer$descriptor$1, RecurrenceModeSerializer$descriptor$1, StoreProduct$DefaultImpls, StoreReplacementMode$Companion, StoreReplacementMode$Creator, StoreTransaction$Creator, SubscriptionOption$DefaultImpls, SubscriptionOptions$Companion, Transaction$Creator
- **com.revenuecat.purchases.paywalls** (46): ColorUtilsKt, DownloadedFont, DownloadedFontFamily, EmptyStringToNullSerializer, FontLoader, OfferingFontPreDownloader, PaywallAssetWarmer, PaywallAssetWarming, PaywallColor, PaywallColorKt, PaywallData, PaywallPresentedCache, FontLoader$cacheDirectory$2, FontLoader$getCachedFontFamilyOrStartDownload$4$1, FontLoader$startFontDownload$1, PaywallAssetWarming$1, PaywallAssetWarming$Companion, PaywallAssetWarming$mainHandler$2, PaywallAssetWarming$warmer$2, PaywallColor$Serializer, PaywallData$$serializer, PaywallData$Companion, PaywallData$Configuration, PaywallData$Configuration$$serializer, PaywallData$Configuration$ColorInformation, PaywallData$Configuration$ColorInformation$$serializer, PaywallData$Configuration$ColorInformation$Companion, PaywallData$Configuration$Colors, PaywallData$Configuration$Colors$$serializer, PaywallData$Configuration$Colors$Companion, PaywallData$Configuration$Companion, PaywallData$Configuration$Images, PaywallData$Configuration$Images$$serializer, PaywallData$Configuration$Images$Companion, PaywallData$Configuration$Tier, PaywallData$Configuration$Tier$$serializer, PaywallData$Configuration$Tier$Companion, PaywallData$LocalizedConfiguration, PaywallData$LocalizedConfiguration$$serializer, PaywallData$LocalizedConfiguration$Companion, PaywallData$LocalizedConfiguration$Feature, PaywallData$LocalizedConfiguration$Feature$$serializer, PaywallData$LocalizedConfiguration$Feature$Companion, PaywallData$LocalizedConfiguration$OfferOverride, PaywallData$LocalizedConfiguration$OfferOverride$$serializer, PaywallData$LocalizedConfiguration$OfferOverride$Companion
- **com.revenuecat.purchases.paywalls.components** (239): ActionDeserializer, ActionSerializer, ActionSurrogate, ActionTypeSurrogate, ActionTypeSurrogateDeserializer, AnimationTypeSerializer, ButtonComponent, CarouselComponent, CarouselPageControlPositionDeserializer, CarouselTransitionTypeDeserializer, CountdownComponent, DestinationSurrogate, DestinationSurrogateDeserializer, DisplacementStrategyDeserializer, FallbackHeaderComponent, FontSizeSerializer, HeaderComponent, IconComponent, ImageComponent, PackageComponent, PartialCarouselComponent, PartialComponent, PartialIconComponent, PartialImageComponent, PartialPackageComponent, PartialStackComponent, PartialTabsComponent, PartialTextComponent, PartialTimelineComponent, PartialTimelineComponentItem, PartialVideoComponent, PartialWebViewComponent, PaywallAnimation, PaywallComponent, PaywallComponentSerializer, PaywallTransition, PurchaseButtonComponent, PurchaseButtonMethodDeserializer, StackComponent, StackOverflowDeserializer, StickyFooterComponent, TabControlButtonComponent, TabControlComponent, TabControlToggleComponent, TabsComponent, TextComponent, TimelineComponent, TimelineIconAlignmentDeserializer, TransitionTypeSerializer, UrlMethodDeserializer, UrlSurrogate, VideoComponent, WebViewComponent, ActionSurrogate$$serializer, ActionSurrogate$Companion, ActionTypeSurrogate$Companion, AnimationTypeSerializer$1, ButtonComponent$$serializer, ButtonComponent$Action, ButtonComponent$Action$CloseWorkflow, ButtonComponent$Action$CloseWorkflow$1, ButtonComponent$Action$Companion, ButtonComponent$Action$NavigateBack, ButtonComponent$Action$NavigateBack$1, ButtonComponent$Action$NavigateTo, ButtonComponent$Action$NavigateTo$$serializer, ButtonComponent$Action$NavigateTo$Companion, ButtonComponent$Action$RestorePurchases, ButtonComponent$Action$RestorePurchases$1, ButtonComponent$Action$Unknown, ButtonComponent$Action$Unknown$1, ButtonComponent$Action$WorkflowTrigger, ButtonComponent$Action$WorkflowTrigger$1, ButtonComponent$Companion, ButtonComponent$Destination, ButtonComponent$Destination$Companion, ButtonComponent$Destination$CustomerCenter, ButtonComponent$Destination$CustomerCenter$1, ButtonComponent$Destination$PrivacyPolicy, ButtonComponent$Destination$PrivacyPolicy$$serializer, ButtonComponent$Destination$PrivacyPolicy$Companion, ButtonComponent$Destination$Sheet, ButtonComponent$Destination$Sheet$$serializer, ButtonComponent$Destination$Sheet$Companion, ButtonComponent$Destination$Terms, ButtonComponent$Destination$Terms$$serializer, ButtonComponent$Destination$Terms$Companion, ButtonComponent$Destination$Unknown, ButtonComponent$Destination$Unknown$1, ButtonComponent$Destination$Url, ButtonComponent$Destination$Url$$serializer, ButtonComponent$Destination$Url$Companion, ButtonComponent$UrlMethod, ButtonComponent$UrlMethod$Companion, CarouselComponent$$serializer, CarouselComponent$AutoAdvancePages, CarouselComponent$AutoAdvancePages$$serializer, CarouselComponent$AutoAdvancePages$Companion, CarouselComponent$AutoAdvancePages$TransitionType, CarouselComponent$AutoAdvancePages$TransitionType$Companion, CarouselComponent$Companion, CarouselComponent$PageControl, CarouselComponent$PageControl$$serializer, CarouselComponent$PageControl$Companion, CarouselComponent$PageControl$Indicator, CarouselComponent$PageControl$Indicator$$serializer, CarouselComponent$PageControl$Indicator$Companion, CarouselComponent$PageControl$Position, CarouselComponent$PageControl$Position$Companion, CountdownComponent$$serializer, CountdownComponent$Companion, CountdownComponent$CountFrom, CountdownComponent$CountFrom$Companion, CountdownComponent$CountFrom$Companion$1, CountdownComponent$CountdownStyle, CountdownComponent$CountdownStyle$$serializer, CountdownComponent$CountdownStyle$Companion, DestinationSurrogate$Companion, DisplacementStrategyDeserializer$1, FallbackHeaderComponent$1, HeaderComponent$$serializer, HeaderComponent$Companion, IconComponent$$serializer, IconComponent$Companion, IconComponent$Formats, IconComponent$Formats$$serializer, IconComponent$Formats$Companion, IconComponent$IconBackground, IconComponent$IconBackground$$serializer, IconComponent$IconBackground$Companion, ImageComponent$$serializer, ImageComponent$Companion, PackageComponent$$serializer, PackageComponent$Companion, PartialCarouselComponent$$serializer, PartialCarouselComponent$Companion, PartialIconComponent$$serializer, PartialIconComponent$Companion, PartialImageComponent$$serializer, PartialImageComponent$Companion, PartialPackageComponent$$serializer, PartialPackageComponent$Companion, PartialStackComponent$$serializer, PartialStackComponent$Companion, PartialTabsComponent$$serializer, PartialTabsComponent$Companion, PartialTextComponent$$serializer, PartialTextComponent$Companion, PartialTimelineComponent$$serializer, PartialTimelineComponent$Companion, PartialTimelineComponentItem$$serializer, PartialTimelineComponentItem$Companion, PartialVideoComponent$$serializer, PartialVideoComponent$Companion, PartialWebViewComponent$$serializer, PartialWebViewComponent$Companion, PaywallAnimation$$serializer, PaywallAnimation$AnimationType, PaywallAnimation$AnimationType$Companion, PaywallAnimation$Companion, PaywallComponent$Companion, PaywallComponentSerializer$descriptor$1, PaywallTransition$$serializer, PaywallTransition$Companion, PaywallTransition$DisplacementStrategy, PaywallTransition$DisplacementStrategy$Companion, PaywallTransition$TransitionType, PaywallTransition$TransitionType$Companion, PurchaseButtonComponent$$serializer, PurchaseButtonComponent$Action, PurchaseButtonComponent$Action$Companion, PurchaseButtonComponent$Companion, PurchaseButtonComponent$CustomUrl, PurchaseButtonComponent$CustomUrl$$serializer, PurchaseButtonComponent$CustomUrl$Companion, PurchaseButtonComponent$Method, PurchaseButtonComponent$Method$Companion, PurchaseButtonComponent$Method$CustomWebCheckout, PurchaseButtonComponent$Method$CustomWebCheckout$$serializer, PurchaseButtonComponent$Method$CustomWebCheckout$Companion, PurchaseButtonComponent$Method$InAppCheckout, PurchaseButtonComponent$Method$InAppCheckout$1, PurchaseButtonComponent$Method$Unknown, PurchaseButtonComponent$Method$Unknown$1, PurchaseButtonComponent$Method$WebCheckout, PurchaseButtonComponent$Method$WebCheckout$$serializer, PurchaseButtonComponent$Method$WebCheckout$Companion, PurchaseButtonComponent$Method$WebProductSelection, PurchaseButtonComponent$Method$WebProductSelection$$serializer, PurchaseButtonComponent$Method$WebProductSelection$Companion, PurchaseButtonMethodDeserializer$1, PurchaseButtonMethodDeserializer$2, PurchaseButtonMethodDeserializer$3, PurchaseButtonMethodDeserializer$4, PurchaseButtonMethodDeserializer$5, StackComponent$$serializer, StackComponent$Companion, StackComponent$Overflow, StackComponent$Overflow$Companion, StickyFooterComponent$$serializer, StickyFooterComponent$Companion, TabControlButtonComponent$$serializer, TabControlButtonComponent$Companion, TabControlComponent$1, TabControlToggleComponent$$serializer, TabControlToggleComponent$Companion, TabsComponent$$serializer, TabsComponent$Companion, TabsComponent$Tab, TabsComponent$Tab$$serializer, TabsComponent$Tab$Companion, TabsComponent$TabControl, TabsComponent$TabControl$Buttons, TabsComponent$TabControl$Buttons$$serializer, TabsComponent$TabControl$Buttons$Companion, TabsComponent$TabControl$Companion, TabsComponent$TabControl$Toggle, TabsComponent$TabControl$Toggle$$serializer, TabsComponent$TabControl$Toggle$Companion, TextComponent$$serializer, TextComponent$Companion, TimelineComponent$$serializer, TimelineComponent$Companion, TimelineComponent$Connector, TimelineComponent$Connector$$serializer, TimelineComponent$Connector$Companion, TimelineComponent$IconAlignment, TimelineComponent$IconAlignment$Companion, TimelineComponent$Item, TimelineComponent$Item$$serializer, TimelineComponent$Item$Companion, TimelineIconAlignmentDeserializer$1, TransitionTypeSerializer$1, UrlSurrogate$$serializer, UrlSurrogate$Companion, VideoComponent$$serializer, VideoComponent$Companion, WebViewComponent$$serializer, WebViewComponent$Companion
- **com.revenuecat.purchases.paywalls.components.common** (139): Background, BackgroundDeserializer, ComponentOverride, ComponentsConfig, ConditionSerializer, ExitOffer, ExitOffers, LocaleId, LocalizationData, LocalizationDataSerializer, LocalizationKey, LocalizedVariableLocalizationKeyMapSerializer, PaywallComponentsConfig, PaywallComponentsData, ProductChangeConfig, ProductChangeConfigSerializer, PromoOfferConfig, ResilientPromoOfferConfigSerializer, StateDeclaration, StateDeclarationMapSerializer, StateUpdate, StateUpdateSerializer, StateUpdateValue, ValueTypeSerializer, VariableLocalizationKey, VariableLocalizationKeyMapSerializer, Background$Color, Background$Color$$serializer, Background$Color$Companion, Background$Companion, Background$Image, Background$Image$$serializer, Background$Image$Companion, Background$Unknown, Background$Unknown$$serializer, Background$Unknown$Companion, Background$Video, Background$Video$$serializer, Background$Video$Companion, BackgroundDeserializer$1, BackgroundDeserializer$2, BackgroundDeserializer$3, BackgroundDeserializer$4, ComponentOverride$$serializer, ComponentOverride$ArrayOperator, ComponentOverride$ArrayOperator$Companion, ComponentOverride$ArrayOperator$Companion$1, ComponentOverride$Companion, ComponentOverride$Condition, ComponentOverride$Condition$Compact, ComponentOverride$Condition$Compact$1, ComponentOverride$Condition$Companion, ComponentOverride$Condition$DefaultImpls, ComponentOverride$Condition$Expanded, ComponentOverride$Condition$Expanded$1, ComponentOverride$Condition$IntroOffer, ComponentOverride$Condition$IntroOffer$1, ComponentOverride$Condition$IntroOfferRule, ComponentOverride$Condition$IntroOfferRule$$serializer, ComponentOverride$Condition$IntroOfferRule$Companion, ComponentOverride$Condition$Medium, ComponentOverride$Condition$Medium$1, ComponentOverride$Condition$MultiplePhaseOffers, ComponentOverride$Condition$MultiplePhaseOffers$1, ComponentOverride$Condition$PromoOffer, ComponentOverride$Condition$PromoOffer$1, ComponentOverride$Condition$PromoOfferRule, ComponentOverride$Condition$PromoOfferRule$$serializer, ComponentOverride$Condition$PromoOfferRule$Companion, ComponentOverride$Condition$Selected, ComponentOverride$Condition$Selected$1, ComponentOverride$Condition$SelectedPackage, ComponentOverride$Condition$SelectedPackage$$serializer, ComponentOverride$Condition$SelectedPackage$Companion, ComponentOverride$Condition$State, ComponentOverride$Condition$State$$serializer, ComponentOverride$Condition$State$Companion, ComponentOverride$Condition$Unsupported, ComponentOverride$Condition$Unsupported$1, ComponentOverride$Condition$Variable, ComponentOverride$Condition$Variable$$serializer, ComponentOverride$Condition$Variable$Companion, ComponentOverride$EqualityOperator, ComponentOverride$EqualityOperator$Companion, ComponentOverride$EqualityOperator$Companion$1, ComponentsConfig$$serializer, ComponentsConfig$Companion, ConditionSerializer$1, ConditionSerializer$10, ConditionSerializer$11, ConditionSerializer$12, ConditionSerializer$13, ConditionSerializer$2, ConditionSerializer$3, ConditionSerializer$4, ConditionSerializer$5, ConditionSerializer$6, ConditionSerializer$7, ConditionSerializer$8, ConditionSerializer$9, ExitOffer$$serializer, ExitOffer$Companion, ExitOffers$$serializer, ExitOffers$Companion, LocaleId$$serializer, LocaleId$Companion, LocalizationData$Companion, LocalizationData$Image, LocalizationData$Image$$serializer, LocalizationData$Image$Companion, LocalizationData$Text, LocalizationData$Text$$serializer, LocalizationData$Text$Companion, LocalizationData$Video, LocalizationData$Video$$serializer, LocalizationData$Video$Companion, LocalizationKey$$serializer, LocalizationKey$Companion, PaywallComponentsConfig$$serializer, PaywallComponentsConfig$Companion, PaywallComponentsData$$serializer, PaywallComponentsData$Companion, ProductChangeConfig$$serializer, ProductChangeConfig$Companion, PromoOfferConfig$$serializer, PromoOfferConfig$Companion, StateDeclaration$$serializer, StateDeclaration$Companion, StateDeclaration$ValueType, StateDeclaration$ValueType$Companion, StateUpdate$Companion, StateUpdate$Set, StateUpdate$Unsupported, StateUpdateValue$Companion, StateUpdateValue$Literal, StateUpdateValue$PayloadReference, VariableLocalizationKey$Companion, VariableLocalizationKey$Companion$1, VariableLocalizationKeyMapSerializer$deserialize$1
- **com.revenuecat.purchases.paywalls.components.common.serializers** (5): DowngradeReplacementModeDeserializer, StoreReplacementModeDeserializer, UpgradeReplacementModeDeserializer, DowngradeReplacementModeDeserializer$1, UpgradeReplacementModeDeserializer$1
- **com.revenuecat.purchases.paywalls.components.properties** (143): Badge, BadgeStyleSerializer, Border, ColorInfo, ColorScheme, CornerRadiuses, CornerRadiusesSerializer, Dimension, FitMode, FitModeDeserializer, FlexDistribution, FlexDistributionDeserializer, FontSize, FontStyle, FontStyleDeserializer, FontWeight, FontWeightDeserializer, HorizontalAlignment, HorizontalAlignmentDeserializer, ImageUrls, MaskShape, MaskShapeDeserializer, Padding, RgbaStringArgbColorIntDeserializer, Shadow, Shape, ShapeDeserializer, Size, SizeConstraint, SizeConstraintDeserializer, ThemeImageUrls, ThemeVideoUrls, TwoDimensionalAlignment, TwoDimensionalAlignmentDeserializer, VerticalAlignment, VerticalAlignmentDeserializer, VideoUrls, Badge$$serializer, Badge$Companion, Badge$Style, Badge$Style$Companion, BadgeStyleSerializer$1, Border$$serializer, Border$Companion, ColorInfo$Alias, ColorInfo$Alias$$serializer, ColorInfo$Alias$Companion, ColorInfo$Companion, ColorInfo$Gradient, ColorInfo$Gradient$Linear, ColorInfo$Gradient$Linear$$serializer, ColorInfo$Gradient$Linear$Companion, ColorInfo$Gradient$Point, ColorInfo$Gradient$Point$$serializer, ColorInfo$Gradient$Point$Companion, ColorInfo$Gradient$Radial, ColorInfo$Gradient$Radial$$serializer, ColorInfo$Gradient$Radial$Companion, ColorInfo$Hex, ColorInfo$Hex$$serializer, ColorInfo$Hex$Companion, ColorScheme$$serializer, ColorScheme$Companion, CornerRadiuses$Companion, CornerRadiuses$Dp, CornerRadiuses$Dp$$serializer, CornerRadiuses$Dp$Companion, CornerRadiuses$Percentage, CornerRadiuses$Percentage$$serializer, CornerRadiuses$Percentage$Companion, Dimension$Companion, Dimension$Horizontal, Dimension$Horizontal$$serializer, Dimension$Horizontal$Companion, Dimension$Vertical, Dimension$Vertical$$serializer, Dimension$Vertical$Companion, Dimension$ZLayer, Dimension$ZLayer$$serializer, Dimension$ZLayer$Companion, FitMode$Companion, FlexDistribution$Companion, FontSize$Companion, FontSize$Companion$1, FontStyle$Companion, FontStyleDeserializer$1, FontWeight$Companion, FontWeightDeserializer$1, HorizontalAlignment$Companion, ImageUrls$$serializer, ImageUrls$Companion, MaskShape$Circle, MaskShape$Circle$1, MaskShape$Companion, MaskShape$Concave, MaskShape$Concave$1, MaskShape$Convex, MaskShape$Convex$1, MaskShape$Rectangle, MaskShape$Rectangle$$serializer, MaskShape$Rectangle$Companion, MaskShapeDeserializer$1, MaskShapeDeserializer$2, MaskShapeDeserializer$3, MaskShapeDeserializer$4, MaskShapeDeserializer$5, Padding$$serializer, Padding$Companion, Shadow$$serializer, Shadow$Companion, Shape$Companion, Shape$DefaultImpls, Shape$Pill, Shape$Pill$1, Shape$Rectangle, Shape$Rectangle$$serializer, Shape$Rectangle$Companion, ShapeDeserializer$1, ShapeDeserializer$2, ShapeDeserializer$3, Size$$serializer, Size$Companion, SizeConstraint$Companion, SizeConstraint$Fill, SizeConstraint$Fill$1, SizeConstraint$Fit, SizeConstraint$Fit$$serializer, SizeConstraint$Fit$Companion, SizeConstraint$Fixed, SizeConstraint$Fixed$$serializer, SizeConstraint$Fixed$Companion, SizeConstraintDeserializer$1, SizeConstraintDeserializer$2, SizeConstraintDeserializer$3, SizeConstraintDeserializer$4, ThemeImageUrls$$serializer, ThemeImageUrls$Companion, ThemeVideoUrls$$serializer, ThemeVideoUrls$Companion, TwoDimensionalAlignment$Companion, VerticalAlignment$Companion, VideoUrls$$serializer, VideoUrls$Companion
- **com.revenuecat.purchases.paywalls.events** (35): BackendPaywallComponentFields, CustomPaywallEvent, CustomPaywallImpressionParams, ExitOfferType, PaywallComponentInteractionData, PaywallComponentType, PaywallEvent, PaywallEventDataSerializer, PaywallEventKt, PaywallEventType, PaywallPostReceiptData, PaywallStoredEvent, CustomPaywallEvent$Impression, CustomPaywallEvent$Impression$CreationData, CustomPaywallEvent$Impression$Data, ExitOfferType$Companion, ExitOfferType$Companion$1, PaywallComponentInteractionData$$serializer, PaywallComponentInteractionData$Companion, PaywallComponentType$Companion, PaywallComponentType$Companion$1, PaywallEvent$$serializer, PaywallEvent$Companion, PaywallEvent$CreationData, PaywallEvent$CreationData$$serializer, PaywallEvent$CreationData$Companion, PaywallEvent$Data, PaywallEvent$Data$Companion, PaywallEventDataSerializer$descriptor$1, PaywallEventType$Companion, PaywallEventType$Companion$1, PaywallPostReceiptData$$serializer, PaywallPostReceiptData$Companion, PaywallStoredEvent$$serializer, PaywallStoredEvent$Companion
- **com.revenuecat.purchases.paywalls.fonts** (2): DownloadableFontInfo, DownloadableFontInfoKt
- **com.revenuecat.purchases.rules** (23): Evaluator, PrintLogger, RulesEngine, RulesEngineLogger, Scope, Value, ValueJson, ValueKt, RulesEngine$EvaluationException, RulesEngine$EvaluationException$Parse, RulesEngine$EvaluationException$TypeMismatch, RulesEngine$EvaluationException$Unknown, RulesEngine$EvaluationException$UnresolvedVariable, RulesEngine$EvaluationException$UnsupportedOperator, Value$ArrayValue, Value$BoolValue, Value$FloatValue, Value$IntValue, Value$Null, Value$ObjectValue, Value$StringValue, Value$Undefined, ValueKt$jsArrayJoin$1
- **com.revenuecat.purchases.rules.customoperators** (10): CaseOperators, CustomOperators, EntriesOperators, LengthOperator, RootVarOperator, SemanticVersion, SemverOperator, SemverOperatorKt, SplitOperator, SemanticVersion$Companion
- **com.revenuecat.purchases.rules.operators** (14): AccessorOperators, ArithmeticOperators, ComparisonOperators, EqualityOperators, IterationOperators, LogicOperators, MinMaxOperators, MiscOperators, Operators, StringArrayOperators, ComparisonOperators$Comparator, MinMaxOperators$opMax$1, MinMaxOperators$opMin$1, StringArrayOperators$opCat$1
- **com.revenuecat.purchases.simulatedstore** (9): SimulatedStoreBillingWrapper, SimulatedStoreOfferingParser, SimulatedStoreProductConverter, SimulatedStorePurchasingData, SimulatedStoreBillingWrapper$queryProductDetailsAsync$2, SimulatedStoreBillingWrapper$showPurchaseDialog$1, SimulatedStoreBillingWrapper$showPurchaseDialog$2, SimulatedStoreBillingWrapper$showPurchaseDialog$3, SimulatedStoreOfferingParser$1
- **com.revenuecat.purchases.storage** (20): DefaultFileCache, DefaultFileRepository, FileRepository, KeyedDeferredValueStore, LocalFileCache, DefaultFileCache$Companion, DefaultFileCache$cacheDir$2, DefaultFileRepository$CacheKey, DefaultFileRepository$Error, DefaultFileRepository$Error$ChecksumValidationFailed, DefaultFileRepository$Error$FailedToCreateCacheDirectory, DefaultFileRepository$Error$FailedToFetchFileFromRemoteSource, DefaultFileRepository$Error$FailedToSaveCachedFile, DefaultFileRepository$generateOrGetCachedFileURL$2, DefaultFileRepository$generateOrGetCachedFileURL$2$1, DefaultFileRepository$prefetch$1, FileRepository$DefaultImpls, KeyedDeferredValueStore$1, KeyedDeferredValueStore$forgettingFailure$1$1, LocalFileCache$DefaultImpls
- **com.revenuecat.purchases.strings** (15): AttributionStrings, BillingStrings, ConfigureStrings, CustomerInfoStrings, Emojis, IdentityStrings, NetworkStrings, OfferingStrings, OfferingStringsKt, OfflineEntitlementsStrings, PurchaseStrings, ReceiptStrings, RestoreStrings, SyncAttributesAndOfferingsStrings, VirtualCurrencyStrings
- **com.revenuecat.purchases.subscriberattributes** (26): BackendHelpersKt, SubscriberAttribute, SubscriberAttributeKt, SubscriberAttributesFactoriesKt, SubscriberAttributesManager, SubscriberAttributesPoster, a, SubscriberAttributesFactoriesKt$buildSubscriberAttributesMap$1, SubscriberAttributesFactoriesKt$buildSubscriberAttributesMapPerUser$1, SubscriberAttributesManager$ObtainDeviceIdentifiersObservable, SubscriberAttributesManager$ObtainDeviceIdentifiersObservable$waitUntilIdle$1, SubscriberAttributesManager$collectDeviceIdentifiers$1, SubscriberAttributesManager$getDeviceIdentifiers$1, SubscriberAttributesManager$getUnsyncedSubscriberAttributes$1, SubscriberAttributesManager$markAsSynced$$inlined$log$1, SubscriberAttributesManager$markAsSynced$$inlined$log$2, SubscriberAttributesManager$setAttributionID$1, SubscriberAttributesManager$setAttributionID$setAttributes$1, SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1, SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$1, SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$1$invoke$$inlined$log$1, SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$2, SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$2$invoke$$inlined$log$1, SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$invoke$$inlined$log$1, SubscriberAttributesPoster$postSubscriberAttributes$1, SubscriberAttributesPoster$postSubscriberAttributes$2
- **com.revenuecat.purchases.subscriberattributes.caching** (8): CachingHelpersKt, SubscriberAttributesCache, SubscriberAttributesCacheKt, SubscriberAttributesMigrationExtensionsKt, SubscriberAttributesCache$clearAllSubscriberAttributesFromUser$$inlined$log$1, SubscriberAttributesCache$deleteSyncedSubscriberAttributesForOtherUsers$$inlined$log$1, SubscriberAttributesCache$filterUnsynced$lambda$10$$inlined$log$1, SubscriberAttributesCache$subscriberAttributesCacheKey$2
- **com.revenuecat.purchases.utils** (65): AlertDialogHelper, AndroidVersionUtilsKt, CurrentActivityTracker, CustomActivityLifecycleHandler, DateActive, DateHelper, DefaultAlertDialogHelper, DefaultIsDebugBuildProvider, DefaultTimestampProvider, DefaultUrlConnection, DefaultUrlConnectionFactory, DoubleExtensionsKt, EntitlementInfoHelper, Event, EventsFileHelper, FileExtensionsKt, IsDebugBuildProvider, Iso8601Utils, JSONArrayExtensionsKt, JSONObjectExtensionsKt, JSONObjectParceler, JsonElementExtensionsKt, LocaleExtensionsKt, MapExtensionsKt, OfferingImagePreDownloader, OfferingVideoPredownloader, OfferingVideoPredownloaderKt, OfferingWebViewPrewarmer, PaywallComponentAssets, PaywallComponentAssetsKt, PaywallComponentFilterExtensionKt, PreviewOfferingParser, PrewarmTargetOfferingsKt, PriceExtensionsKt, PriceFactory, PurchaseParamsValidator, RateLimiter, Result, SerializationException, TimestampProvider, UrlConnection, UrlConnectionFactory, UrlConnectionFactoryKt, CurrentActivityTracker$onActivityStarted$1, CurrentActivityTracker$onActivityStopped$1, CustomActivityLifecycleHandler$DefaultImpls, DateHelper$Companion, EventsFileHelper$Companion, EventsFileHelper$clear$1, EventsFileHelper$readFile$1, EventsFileHelper$readFile$1$1, EventsFileHelper$readFileAsJson$1, EventsFileHelper$readFileAsJson$1$1, JSONObjectExtensionsKt$toMap$1, PaywallComponentAssetsKt$findImageUris$1, PaywallComponentAssetsKt$findImageUris$2, PaywallComponentAssetsKt$findImageUris$3, PaywallComponentAssetsKt$findImageUris$4, PaywallComponentAssetsKt$findImageUris$5, PaywallComponentFilterExtensionKt$flatten$1, PurchaseParamsValidator$Companion, PurchaseParamsValidator$validateAddOnProducts$$inlined$log$1, Result$Error, Result$Success, UrlConnectionFactory$DefaultImpls
- **com.revenuecat.purchases.utils.serializers** (13): DateSerializer, EmptyObjectToNullSerializer, EnumDeserializerWithDefault, GoogleListSerializer, ISO8601DateSerializer, JsonObjectToMapSerializer, JsonObjectToMapSerializerKt, OptionalURLSerializer, SealedDeserializerWithDefault, URLSerializer, UUIDSerializer, EnumDeserializerWithDefault$1, SealedDeserializerWithDefault$descriptor$1
- **com.revenuecat.purchases.virtualcurrencies** (20): VirtualCurrencies, VirtualCurrenciesFactory, VirtualCurrency, VirtualCurrencyManager, VirtualCurrencies$$serializer, VirtualCurrencies$Companion, VirtualCurrencies$Creator, VirtualCurrency$$serializer, VirtualCurrency$Companion, VirtualCurrency$Creator, VirtualCurrencyManager$cachedVirtualCurrencies$$inlined$log$1, VirtualCurrencyManager$fetchCachedVirtualCurrencies$$inlined$log$1, VirtualCurrencyManager$fetchVirtualCurrenciesFromBackend$1, VirtualCurrencyManager$fetchVirtualCurrenciesFromBackend$2, VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1, VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1$onError$$inlined$log$1, VirtualCurrencyManager$handleVirtualCurrenciesRequestResult$1$onReceived$$inlined$log$1, VirtualCurrencyManager$invalidateVirtualCurrenciesCache$$inlined$log$1, VirtualCurrencyManager$virtualCurrencies$$inlined$log$1, VirtualCurrencyManager$virtualCurrencies$$inlined$log$2
- **com.russhwolf.settings** (1): SettingsInitializer
- **com.russhwolf.settings.coroutines** (4): a, SuspendSettingsWrapper$getStringOrNull$2, SuspendSettingsWrapper$putString$2, SuspendSettingsWrapper$remove$2
- **com.wispr.flowapp** (8): MainApplication, MainApplication$onCreate$1, MainApplication$onCreate$2, MainApplication$onCreate$3, MainApplication$onCreate$4$4, MainApplication$onCreate$4$4$1, MainApplication$onCreate$4$4$2, MainApplication$onCreate$4$6$1
- **com.wispr.flowapp.activity** (72): AccessibilitySettingsPipActivity, AccessibilitySettingsPipActivity_GeneratedInjector, AccessibilitySettingsPipActivity_MembersInjector, AccessibilityShortcutInfoActivity, Hilt_AccessibilitySettingsPipActivity, Hilt_MainActivity, Hilt_PromptActivity, Hilt_WordLimitSheetActivity, MainActivity, MainActivity_GeneratedInjector, PipAccessibilityDelayGate, PipAccessibilityDelayGate_Factory, PipDelayResolution, PromptActivity, PromptActivityKt, PromptActivity_GeneratedInjector, PromptViewModel, PromptViewModel_Factory, PromptViewModel_HiltModules, PromptViewModel_HiltModules_BindsModule_Binds_LazyMapKey, PromptViewModel_HiltModules_KeyModule_ProvideFactory, PromptViewModel_HiltModules_KeyModule_Provide_LazyMapKey, SpeechPermissionActivity, TranslucentSheetActivity, WordLimitSheetActivity, WordLimitSheetActivityKt, WordLimitSheetActivity_GeneratedInjector, WordLimitSheetLaunch, WordLimitSheetLaunchKt, WordLimitSheetViewModel, WordLimitSheetViewModel_Factory, WordLimitSheetViewModel_HiltModules, WordLimitSheetViewModel_HiltModules_BindsModule_Binds_LazyMapKey, WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory, WordLimitSheetViewModel_HiltModules_KeyModule_Provide_LazyMapKey, AccessibilitySettingsPipActivity$Companion, AccessibilitySettingsPipActivity$OpenResult, AccessibilitySettingsPipActivity$PipContentMode, AccessibilitySettingsPipActivity$accessibilitySettingsObserver$1, AccessibilitySettingsPipActivity$firstFrameListener$1, AccessibilitySettingsPipActivity$installBackHandler$1, AccessibilitySettingsPipActivity$onVideoPlayerBoundCallback$1, AccessibilitySettingsPipActivity$onVideoPlayerReleasedCallback$1, Hilt_AccessibilitySettingsPipActivity$1, Hilt_MainActivity$1, Hilt_PromptActivity$1, Hilt_WordLimitSheetActivity$1, MainActivity$Companion, PipAccessibilityDelayGate$Companion, PromptViewModel_HiltModules$BindsModule, PromptViewModel_HiltModules$KeyModule, PromptViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder, WordLimitSheetActivity$onCreate$1, WordLimitSheetActivity$onCreate$1$1, WordLimitSheetActivity$onCreate$1$1$2, WordLimitSheetActivity$onCreate$1$1$invokeSuspend$$inlined$flatMapLatest$1, WordLimitSheetLaunch$Args, WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1, WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$1, WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$2, WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$2$1, WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2, WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$1, WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$2, WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$2$1, WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1, WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$1, WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$2, WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$2$1, WordLimitSheetViewModel_HiltModules$BindsModule, WordLimitSheetViewModel_HiltModules$KeyModule, WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder
- **com.wispr.flowapp.analytics** (11): AccessibilityServiceTerminationTelemetry, AccessibilityServiceTerminationTelemetryKt, InstallSourceTelemetry, RecentPaymentAppTracker, SwitchOffContext, AccessibilityServiceTerminationTelemetry$LastAppContext, AccessibilityServiceTerminationTelemetry$LastAppContext$Companion, AccessibilityServiceTerminationTelemetry$PermissionChange, AccessibilityServiceTerminationTelemetry$Prefs, AccessibilityServiceTerminationTelemetry$RecentExitReason, RecentPaymentAppTracker$Companion
- **com.wispr.flowapp.coordinator** (2): a, OnboardingSignOutResetCoordinator$start$1
- **com.wispr.flowapp.di** (11): DatabaseModule, DatabaseModule_ProvideDictionaryWordDaoFactory, DatabaseModule_ProvideSnippetsDaoFactory, DatabaseModule_ProvideStyleDaoFactory, DatabaseModule_ProvideTranscriptionDatabaseFactory, DatabaseModule_ProvideTranscriptionHistoryDaoFactory, PlanOverrideModule, ReviewNudgeModule, ReviewNudgeModule_ProvideReviewNudgeNotificationDismisserFactory, SubscriptionModule, DatabaseModule$transcriptionDbCallback$1
- **com.wispr.flowapp.extensions** (5): ActivityExtensionsKt, ApplicationExtensionsKt, SentryExtensionKt, StringExtensionsKt, ActivityExtensionsKt$testSentryCrash$listener$1
- **com.wispr.flowapp.ipc** (61): AccessibilityAnalyticsEventType, AccessibilityAttachHold, AccessibilityCallbackDispatcher, AccessibilityServiceBridge, AccessibilityStateSnapshot, BridgeReconnectPolicy, FieldSnapshotResult, IAccessibilityAttachBridge, IAccessibilityAttachListener, IAccessibilityCallback, IFlowAccessibilityService, InsertTextResult, InsertionFlagPusher, InsertionFlagSnapshot, IpcLatencyTracker, NearestTextResult, PasteTextOutcomeWire, PendingCallbackReport, a, b, AccessibilityAttachHold$1, AccessibilityAttachHold$Callbacks, AccessibilityAttachHold$Companion, AccessibilityAttachHold$Companion$stubListener$1, AccessibilityAttachHold$connection$1, AccessibilityCallbackDispatcher$Listener, AccessibilityServiceBridge$Companion, AccessibilityServiceBridge$ConnectionState, AccessibilityServiceBridge$ConnectionState$Connected, AccessibilityServiceBridge$ConnectionState$Disconnected, AccessibilityServiceBridge$ConnectionState$Reconnecting, AccessibilityServiceBridge$ipcCall$2, AccessibilityServiceBridge$reconnectNow$1, AccessibilityServiceBridge$scheduleReconnect$1$1, AccessibilityServiceBridge$serviceConnection$1, AccessibilityServiceBridge$startHealthChecks$1, AccessibilityServiceBridge$startHealthChecks$1$pingResult$1, AccessibilityServiceBridge$startLatencyFlushIfNeeded$1, AccessibilityStateSnapshot$Companion, AccessibilityStateSnapshot$Creator, FieldSnapshotResult$Companion, FieldSnapshotResult$Creator, IAccessibilityAttachBridge$Default, IAccessibilityAttachBridge$Stub, IAccessibilityAttachBridge$Stub$Proxy, IAccessibilityAttachListener$Default, IAccessibilityAttachListener$Stub, IAccessibilityAttachListener$Stub$Proxy, IAccessibilityCallback$Default, IAccessibilityCallback$Stub, IAccessibilityCallback$Stub$Proxy, IFlowAccessibilityService$Default, IFlowAccessibilityService$Stub, IFlowAccessibilityService$Stub$Proxy, IFlowAccessibilityService$_Parcel, InsertTextResult$Creator, IpcLatencyTracker$Companion, IpcLatencyTracker$MethodState, IpcLatencyTracker$Snapshot, NearestTextResult$Companion, NearestTextResult$Creator
- **com.wispr.flowapp.navigation** (149): AppNavInteractor, AppNavInteractor_Factory, AppNavScreenKt, AppNavViewModel, AppNavViewModel_Factory, AppNavViewModel_HiltModules, AppNavViewModel_HiltModules_BindsModule_Binds_LazyMapKey, AppNavViewModel_HiltModules_KeyModule_ProvideFactory, AppNavViewModel_HiltModules_KeyModule_Provide_LazyMapKey, AppRoute, AuthLinkRoute, AuthLinkRoutingKt, BackStackExtensionsKt, MarketingDeepLinkRoutingKt, PlanPageIntents, PlanPageRequest, a, AppNavScreenKt$AppNavScreen$$inlined$entryProvider$default$1, AppNavScreenKt$AppNavScreen$11$1, AppNavScreenKt$AppNavScreen$12$1, AppNavScreenKt$AppNavScreen$12$1$started$1, AppNavScreenKt$AppNavScreen$12$1$started$1$1, AppNavScreenKt$AppNavScreen$13$1, AppNavScreenKt$AppNavScreen$13$1$1, AppNavScreenKt$AppNavScreen$14$1, AppNavScreenKt$AppNavScreen$15$1, AppNavScreenKt$AppNavScreen$15$1$1, AppNavScreenKt$AppNavScreen$16$1, AppNavScreenKt$AppNavScreen$17$1, AppNavScreenKt$AppNavScreen$20$14$5$1$1, AppNavScreenKt$AppNavScreen$20$27$1$1, AppNavScreenKt$AppNavScreen$20$28$1$1, AppNavScreenKt$AppNavScreen$20$28$2$1, AppNavScreenKt$AppNavScreen$20$28$2$1$1, AppNavScreenKt$AppNavScreen$4$1, AppNavScreenKt$AppNavScreen$5$1, AppNavScreenKt$AppNavScreen$5$1$1, AppNavScreenKt$AppNavScreen$6$1, AppNavScreenKt$AppNavScreen$7$1, AppNavScreenKt$AppNavScreen$7$1$1, AppNavScreenKt$AppNavScreen$8$1, AppNavScreenKt$AppNavScreen$8$1$1, AppNavScreenKt$AppNavScreen$9$1, AppNavScreenKt$AppNavScreen$lambda$29$0$$inlined$onDispose$1, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$1, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$10, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$11, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$12, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$13, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$14, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$15, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$16, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$17, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$18, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$19, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$2, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$20, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$21, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$22, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$23, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$24, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$25, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$26, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$27, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$28, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$29, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$3, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$30, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$31, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$4, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$5, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$6, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$7, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$8, AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$9, AppNavViewModel$1, AppNavViewModel$1$1, AppNavViewModel$Companion, AppNavViewModel$handleAuthDeepLink$2, AppNavViewModel$handleAuthDeepLink$route$4, AppNavViewModel$handleAuthDeepLink$route$5, AppNavViewModel$signOut$1, AppNavViewModel_HiltModules$BindsModule, AppNavViewModel_HiltModules$KeyModule, AppNavViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder, AppRoute$AuthRoute, AppRoute$AuthRoute$AuthRecoveryRoute, AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute, AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer, AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$Companion, AppRoute$AuthRoute$Companion, AppRoute$AuthRoute$EducateWhatIsFlowRoute, AppRoute$AuthRoute$EmailRoute, AppRoute$AuthRoute$EmailSignInRoute, AppRoute$AuthRoute$EmailSignInRoute$$serializer, AppRoute$AuthRoute$EmailSignInRoute$Companion, AppRoute$AuthRoute$EmailSignUpRoute, AppRoute$AuthRoute$EmailSignUpRoute$$serializer, AppRoute$AuthRoute$EmailSignUpRoute$Companion, AppRoute$AuthRoute$ExistingProviderRoute, AppRoute$AuthRoute$ExistingProviderRoute$$serializer, AppRoute$AuthRoute$ExistingProviderRoute$Companion, AppRoute$AuthRoute$IpAllowlistBlockedRoute, AppRoute$AuthRoute$SignUpRoute, AppRoute$AuthRoute$SsoRoute, AppRoute$AuthRoute$ValuePropRoute, AppRoute$AuthRoute$VerificationRoute, AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute, AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer, AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$Companion, AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute, AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer, AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$Companion, AppRoute$Companion, AppRoute$ForceUpdateRoute, AppRoute$SignedInRoute, AppRoute$SignedInRoute$AccessibilityLegalRoute, AppRoute$SignedInRoute$AccessibilityPermissionRoute, AppRoute$SignedInRoute$AccountRoute, AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute, AppRoute$SignedInRoute$BubbleOpacityRoute, AppRoute$SignedInRoute$BubbleSizeRoute, AppRoute$SignedInRoute$Companion, AppRoute$SignedInRoute$DashboardRoute, AppRoute$SignedInRoute$DashboardRoute$$serializer, AppRoute$SignedInRoute$DashboardRoute$Companion, AppRoute$SignedInRoute$FeedbackReportRoute, AppRoute$SignedInRoute$FeedbackReportRoute$$serializer, AppRoute$SignedInRoute$FeedbackReportRoute$Companion, AppRoute$SignedInRoute$LanguagesRoute, AppRoute$SignedInRoute$LinkedInConnectRoute, AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer, AppRoute$SignedInRoute$LinkedInConnectRoute$Companion, AppRoute$SignedInRoute$OnboardingRoute, AppRoute$SignedInRoute$PersonalizationStepRoute, AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer, AppRoute$SignedInRoute$PersonalizationStepRoute$Companion, AppRoute$SignedInRoute$PlanRoute, AppRoute$SignedInRoute$PlanRoute$$serializer, AppRoute$SignedInRoute$PlanRoute$Companion, AppRoute$SignedInRoute$ReportTranscriptionRoute, AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer, AppRoute$SignedInRoute$ReportTranscriptionRoute$Companion, AppRoute$SignedInRoute$SettingsRoute, AppRoute$SignedInRoute$StylePersonalizationRoute, AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute, AppRoute$SplashRoute, ComposableSingletons$AppNavScreenKt, PlanPageRequest$Creator
- **com.wispr.flowapp.notification** (36): AccessibilityRecoveryNotifier, AccessibilityStatusNotification, GhostNotificationPolicy, NotificationBand, ReviewNudgeNotifier, WordLimitNotificationCoordinator, WordLimitNotificationCoordinator_Factory, WordLimitNotifier, WordLimitNotifier_Factory, AccessibilityRecoveryNotifier$Companion, NotificationBand$Companion, ReviewNudgeNotifier$Companion, WordLimitNotificationCoordinator$Companion, WordLimitNotificationCoordinator$ForegroundPlan, WordLimitNotificationCoordinator$special$$inlined$CoroutineExceptionHandler$1, WordLimitNotificationCoordinator$start$1, WordLimitNotificationCoordinator$start$1$2, WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1, WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$1, WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$2, WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$2$1, WordLimitNotificationCoordinator$start$2, WordLimitNotificationCoordinator$start$2$1, WordLimitNotificationCoordinator$start$3, WordLimitNotificationCoordinator$start$3$1, WordLimitNotificationCoordinator$start$4, WordLimitNotificationCoordinator$start$4$1, WordLimitNotificationCoordinator$start$5, WordLimitNotificationCoordinator$start$5$1, WordLimitNotifier$Companion, WordLimitNotifier$Kind, WordLimitNotifier$Kind$Companion, WordLimitNotifier$Kind$LimitReached, WordLimitNotifier$Kind$SoftLimit, WordLimitNotifier$Kind$Warning, WordLimitNotifier$PostPlan
- **com.wispr.flowapp.receiver** (6): BootCompletedReceiver, ScreenUnlockReceiver, BootCompletedReceiver$BootCompletedReceiverEntryPoint, BootCompletedReceiver$Companion, ScreenUnlockReceiver$Companion, ScreenUnlockReceiver$ScreenUnlockReceiverEntryPoint
- **com.wispr.flowapp.sentry** (141): AccessibilityGhostMetrics, AccessibilityServiceLifecycleDiagnostics, AccessibilitySwitchOffMetrics, AppLivenessCoordinator, AttemptStamp, AudioAfterCommit, AudioAfterCommitKt, AudioSharingMetrics, AuthSignalMetrics, AuthStorageMetrics, BoundIntegral, BubbleAppCounters, BubbleAppRow, BubbleAttachFailureKind, BubbleDeviceCounters, BubbleFailBucket, BubbleMissReason, BubbleOpportunity, BubbleOpportunityResult, BubbleSurfaceClassifier, BubbleVisibilityDailyArm, BubbleVisibilityDailyMetrics, BubbleVisibilityDailySampling, BubbleVisibilityDailyStore, BubbleVisibilityDailyStoreKt, BubbleVisibilityMetrics, BubbleVisibilityOutcome, BubbleWindowSnapshot, CaptureGap, DailySnapshot, DeviceStateProbe, DeviceStateSnapshot, DictationAttempt, DictationAttemptRegistry, DictationCancellationReason, DictationFailureReason, DictationGestureSuppressionReason, DictationJourneyLog, DictationLifecycleEvent, DictationMetrics, DictationRejectionReason, DictationTracer, DictationTracerKt, DictationTracingContractKt, DowntimeRecord, ErrorSource, EventDeduplicator, FileTranscribeMetrics, FinalErrorReason, GhostEpisodePhase, GhostEpisodeTags, GhostIntegral, JourneyContext, JourneyNode, JourneyOutcome, LivenessSessionRecord, MicPermissionSheetTelemetry, PasteTextMetrics, SentryIdentity, SentryIdentityHolder, SentryIdentityHolderKt, SentryStandardTagsKt, SentryTagContext, SentryTransactionManager, SentryUserManager, SentryUserManager_Factory, SessionInfo, SpanExtensionsKt, TelemetryArms, TelemetryGate, TelemetryGateSnapshot, TelemetryStormCap, TemporaryErrorCardCounters, TemporaryInsertionCounters, TerminalBooking, TextInsertionMetrics, TlsMetrics, TracingFallbackReason, TransactionHandle, a, b, c, d, e, AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot, AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination, AppLivenessCoordinator$CompletedDay, AppLivenessCoordinator$lifecycleObserver$1, AppLivenessCoordinator$lifecycleObserver$1$onStart$1, AppLivenessCoordinator$lifecycleObserver$1$onStop$1, AppLivenessCoordinator$onFlagsLoaded$1, AppLivenessCoordinator$onServiceBoundChanged$1, AppLivenessCoordinator$requestFlush$1, AppLivenessCoordinator$start$1, AppLivenessCoordinator$start$2, AudioAfterCommit$Companion, AuthStorageMetrics$Group, BubbleAppCounters$Companion, BubbleVisibilityDailyStore$keptAppKeys$$inlined$sortedByDescending$1, BubbleVisibilityDailyStore$keptAppKeys$$inlined$sortedByDescending$2, CaptureGap$Companion, DeviceStateProbe$RecoveryPower, DictationAttemptRegistry$BookedTerminal, DictationAttemptRegistry$Transition, DictationJourneyLog$NodeGroup, DictationTracer$Companion, DictationTracer$DictationCorrelation, DictationTracer$finishDictationSession$1, DictationTracer$onBubbleVisibilityOutcome$1, DictationTracer$onDictationCancelled$1, DictationTracer$onDictationFailure$1, DictationTracer$onDictationStarted$1, DictationTracer$onDictationStopped$1, DictationTracer$onDictationSuccess$1, DictationTracer$onFocusCleared$1, DictationTracer$onInsertTextError$1, DictationTracer$onPasteError$1, DictationTracer$onPostSubmissionError$1, DictationTracer$onServiceCreated$1, DictationTracer$onServiceDestroyed$1, DictationTracer$onTextFieldFocused$1, DictationTracer$onTranscriptionError$1, DowntimeRecord$LastState, DowntimeRecord$ShutdownKind, EventDeduplicator$Companion, LivenessSessionRecord$Companion, MicPermissionSheetTelemetry$Stage, SentryTransactionManager$Companion, SentryTransactionManager$finishTransaction$1, SentryTransactionManager$startTransaction$1, SentryTransactionManager$transaction$1, SentryUserManager$Companion, SentryUserManager$start$1, SentryUserManager$start$1$1, SentryUserManager$start$1$2, SpanExtensionsKt$withChildSpan$1, TelemetryGate$Companion, TelemetryGate$Companion$DENY_ALL$1, TelemetryGateSnapshot$Companion, TelemetryStormCap$1, TelemetryStormCap$Window
- **com.wispr.flowapp.update** (15): InAppUpdateGate, InAppUpdateGateKt, InAppUpdateGate_Factory, InAppUpdateState, UnavailableReason, UpdateGateDecision, InAppUpdateState$Available, InAppUpdateState$DefaultImpls, InAppUpdateState$Downloaded, InAppUpdateState$Downloading, InAppUpdateState$Failed, InAppUpdateState$Unavailable, InAppUpdateState$Unknown, UpdateGateDecision$Check, UpdateGateDecision$Completion
- **com.wispr.flowapp.util** (6): ConfigurationCompat, FontScaleTags, HandlerMainScheduler, MainScheduler, SingleJobSlot, MainScheduler$Companion
- **io.customer.messaginginapp** (7): MessagingInAppModuleConfig, ModuleMessagingInApp, MessagingInAppModuleConfig$Builder, ModuleMessagingInApp$Companion, ModuleMessagingInApp$setupHooks$$inlined$subscribe$1, ModuleMessagingInApp$setupHooks$$inlined$subscribe$2, ModuleMessagingInApp$setupHooks$$inlined$subscribe$3
- **io.customer.messaginginapp.di** (1): DIGraphMessagingInAppKt
- **io.customer.messaginginapp.gist** (5): GistEnvironment, GistEnvironmentEndpoints, GistEnvironment$DEV, GistEnvironment$LOCAL, GistEnvironment$PROD
- **io.customer.messaginginapp.gist.presentation** (20): GistListener, GistModalActivity, GistProvider, GistSdk, SseLifecycleManager, GistModalActivity$Companion, GistModalActivity$finish$lambda$5$$inlined$doOnEnd$1, GistModalActivity$onMessageShown$lambda$7$$inlined$doOnEnd$1, GistModalActivity$prepareActivity$1, GistModalActivity$setupBackPressedCallback$onBackPressedCallback$1, GistSdk$fetchInAppMessages$$inlined$timer$1, GistSdk$subscribeToEvents$1, GistSdk$subscribeToEvents$1$3, GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1, GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1$2, GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1$2$1, GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2, GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2$2, GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2$2$1, SseLifecycleManager$lifecycleObserver$1
- **io.customer.messaginginapp.gist.presentation.engine** (10): EngineWebEvent, EngineWebMessage, EngineWebView, EngineWebViewClientInterceptor, EngineWebViewInterface, EngineWebViewListener, EngineWebView$Companion, EngineWebView$setup$1$2, EngineWebView$setupTimeout$1, EngineWebViewInterface$Companion
- **io.customer.messaginginapp.gist.utilities** (10): ElapsedTimer, MessageOverlayColorParser, ModalAnimationUtil, ModalMessageExtras, ModalMessageGsonParser, ModalMessageParser, ModalMessageParserDefault, ModalMessageParser$Companion, ModalMessageParser$JsonParser, ModalMessageParserDefault$parseExtras$2
- **io.customer.messaginginapp.inbox** (6): NotificationInbox, NotificationInboxChangeListener, NotificationInbox$ListenerRegistration, NotificationInbox$fetchMessagesWithCallback$1, NotificationInbox$filterMessagesByTopic$$inlined$sortedByDescending$1, NotificationInbox$notifyAllListeners$1
- **io.customer.messaginginapp.state** (47): InAppMessageReducerKt, InAppMessagingAction, InAppMessagingActionKt, InAppMessagingManager, InAppMessagingMiddlewaresKt, InAppMessagingState, InAppMessagingStateExtensionsKt, InlineMessageState, ModalMessageState, QueuedInlineMessagesState, InAppMessagingAction$ClearMessageQueue, InAppMessagingAction$DismissMessage, InAppMessagingAction$DisplayMessage, InAppMessagingAction$EmbedMessages, InAppMessagingAction$EngineAction, InAppMessagingAction$EngineAction$MessageLoadingFailed, InAppMessagingAction$EngineAction$Tap, InAppMessagingAction$InboxAction, InAppMessagingAction$InboxAction$DeleteMessage, InAppMessagingAction$InboxAction$TrackClicked, InAppMessagingAction$InboxAction$UpdateOpened, InAppMessagingAction$Initialize, InAppMessagingAction$LoadMessage, InAppMessagingAction$ProcessInboxMessages, InAppMessagingAction$ProcessMessageQueue, InAppMessagingAction$ReportError, InAppMessagingAction$Reset, InAppMessagingAction$SetAnonymousIdentifier, InAppMessagingAction$SetPageRoute, InAppMessagingAction$SetPollingInterval, InAppMessagingAction$SetSseEnabled, InAppMessagingAction$SetUserIdentifier, InAppMessagingManager$subscribeToAttribute$2, InAppMessagingManager$subscribeToAttribute$2$2, InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1, InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1$2, InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1$2$1, InAppMessagingManager$subscribeToState$2, InAppMessagingManager$subscribeToState$2$1, InAppMessagingMiddlewaresKt$processMessages$lambda$14$$inlined$compareBy$1, InlineMessageState$Dismissed, InlineMessageState$Embedded, InlineMessageState$ReadyToEmbed, ModalMessageState$Dismissed, ModalMessageState$Displayed, ModalMessageState$Initial, ModalMessageState$Loading
- **io.customer.messaginginapp.store** (3): InAppPreferenceStore, InAppPreferenceStoreImpl, InAppPreferenceStoreImpl$Companion
- **io.customer.messaginginapp.type** (5): InAppEventListener, InAppMessage, InAppMessageKt, InlineMessageActionListener, InAppMessage$Companion
- **io.customer.messagingpush** (22): AsyncPushDeliveryTracker, CustomerIOCloudMessagingReceiver, CustomerIOFirebaseMessagingService, CustomerIOPushNotificationHandler, MessagingPushModuleConfig, ModuleMessagingPushFCM, PushDeliveryTracker, PushDeliveryTrackerImpl, AsyncPushDeliveryTracker$trackMetric$1, CustomerIOFirebaseMessagingService$Companion, CustomerIOPushNotificationHandler$Companion, CustomerIOPushNotificationHandler$addImage$1, CustomerIOPushNotificationHandler$addImage$1$1, MessagingPushModuleConfig$Builder, MessagingPushModuleConfig$Companion, ModuleMessagingPushFCM$Companion, ModuleMessagingPushFCM$subscribeToLifecycleEvents$1, ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$2, ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1, ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1$2, ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1$2$1, PushDeliveryTrackerImpl$trackMetric$1
- **io.customer.messagingpush.activity** (2): NotificationClickReceiverActivity, NotificationClickReceiverActivity$Companion
- **io.customer.messagingpush.config** (1): PushClickBehavior
- **io.customer.messagingpush.di** (1): DiGraphMessagingPushKt
- **io.customer.messagingpush.extensions** (3): ApplicationInfoExtensionsKt, ContextExtensionsKt, StringExtensionsKt
- **io.customer.messagingpush.logger** (2): PushNotificationLogger, PushNotificationLogger$Companion
- **io.customer.messagingpush.processor** (8): PushDeliveryMetricsBackgroundScheduler, PushDeliveryMetricsBackgroundSchedulerKt, PushDeliveryMetricsWorker, PushMessageProcessor, PushMessageProcessorImpl, PushDeliveryMetricsBackgroundScheduler$Companion, PushDeliveryMetricsWorker$doWork$1, PushMessageProcessor$Companion
- **io.customer.messagingpush.provider** (2): DeviceTokenProvider, FCMTokenProviderImpl
- **io.customer.messagingpush.util** (8): AndroidVersionChecker, DeepLinkUtil, DeepLinkUtilImpl, NotificationChannelCreator, PushTrackingUtil, PushTrackingUtilImpl, NotificationChannelCreator$Companion, PushTrackingUtil$Companion
- **io.github.jan.supabase.auth** (34): FlowType, SignOutScope, SupabaseInitializer, a, b, c, d, e, f, g, AccessTokenKt$resolveAccessToken$1, Auth$importAuthToken$1, AuthImpl$checkErrorCodes$1, AuthImpl$clearSession$1, AuthImpl$handleExpiredSession$1, AuthImpl$importSession$1, AuthImpl$init$2, AuthImpl$loadFromStorage$1, AuthImpl$parseErrorResponse$1, AuthImpl$preparePKCEIfEnabled$1, AuthImpl$recreateSessionJob$1, AuthImpl$recreateSessionJob$1$1, AuthImpl$recreateSessionJob$1$2, AuthImpl$recreateSessionJob$1$3, AuthImpl$refreshSession$1, AuthImpl$tryImportingSession$1, AuthImpl$updateUser$1, AuthenticatedSupabaseApi$rawRequest$1, AuthenticatedSupabaseApiKt$authenticatedSupabaseApi$2, AuthenticatedSupabaseApiKt$authenticatedSupabaseApi$3, SettingsSessionManager$loadSession$1, SetupPlatformKt$addLifecycleCallbacks$1, SetupPlatformKt$addLifecycleCallbacks$1$1$onStart$2, SetupPlatformKt$addLifecycleCallbacks$1$1$onStop$2
- **io.github.jan.supabase.auth.exception** (4): AuthErrorCode, AuthRestException, AuthSessionMissingException, AuthWeakPasswordException
- **io.github.jan.supabase.exceptions** (6): BadRequestRestException, HttpRequestException, RestException, SupabaseEncodingException, UnauthorizedRestException, UnknownRestException
- **io.github.jan.supabase.logging** (1): LogLevel
- **io.sentry** (226): CircularFifoQueue, DataCategory, DisabledQueue, InitPriority, Instrumenter, ProfileLifecycle, ScopeBindingMode, ScopeType, ScreenshotStrategyType, SentryAttributeType, SentryItemType, SentryLevel, SentryLogLevel, SentryOpenTelemetryMode, ShutdownHookIntegration, SpanStatus, SpotlightIntegration, SynchronizedCollection, SynchronizedQueue, UncaughtExceptionHandlerIntegration, a, a0, a1, a2, a3, a4, a5, a6, b, b0, b1, b2, b3, b4, b5, b6, c, c0, c1, c2, c3, c4, c5, c6, d, d0, d1, d2, d3, d4, d5, d6, e, e0, e1, e2, e3, e4, e5, e6, f, f0, f1, f2, f3, f4, f5, f6, g, g0, g1, g2, g3, g4, g5, g6, h, h0, h1, h2, h3, h4, h5, h6, i, i0, i1, i2, i3, i4, i5, i6, j, j0, j1, j2, j3, j4, j5, j6, k, k0, k1, k2, k3, k4, k5, k6, l, l0, l1, l2, l3, l4, l5, l6, m, m0, m1, m2, m3, m4, m5, m6, n, n0, n1, n2, n3, n4, n5, n6, o, o0, o1, o2, o3, o4, o5, o6, p, p0, p1, p2, p3, p4, p5, p6, q, q0, q1, q2, q3, q4, q5, q6, r, r0, r1, r2, r3, r4, r5, r6, s, s0, s1, s2, s3, s4, s5, t, t0, t1, t2, t3, t4, t5, u, u0, u1, u2, u3, u4, u5, v, v0, v1, v2, v3, v4, v5, w, w0, w1, w2, w3, w4, w5, x, x0, x1, x2, x3, x4, x5, y, y0, y1, y2, y3, y4, y5, z, z0, z1, z2, z3, z4, z5, IConnectionStatusProvider$ConnectionStatus, MeasurementUnit$Duration, SentryOptions$RequestSize, SentryReplayEvent$ReplayType, SentryReplayOptions$SentryReplayQuality, Session$State
- **io.sentry.android.fragment** (5): FragmentLifecycleIntegration, FragmentLifecycleState, a, b, c
- **io.sentry.android.ndk** (4): SentryNdk, a, b, c
- **io.sentry.android.replay** (47): ReplayIntegration, ReplayState, a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, DefaultReplayBreadcrumbConverter$Companion$snakecasePattern$2, DefaultReplayBreadcrumbConverter$httpNetworkDetails$1, DefaultReplayBreadcrumbConverter$snakeToCamelCase$1, ReplayCache$ongoingSegmentFile$2, ReplayCache$persistSegmentValues$1$2, ReplayCache$replayCacheDir$2, ReplayCache$rotate$1$1, ReplayIntegration$captureReplay$1, ReplayIntegration$onScreenshotRecorded$2, ReplayIntegration$random$2, ReplayIntegration$replayExecutor$2, ReplayIntegration$rootViewsSpy$2, RootViewsSpy$Companion$install$1$1$1, RootViewsSpy$delegatingViewList$1, RootViewsSpy$listeners$1, SentryReplayModifiers$SentryPrivacy$1, WindowManagerSpy$mViewsField$2, WindowManagerSpy$windowManagerClass$2, WindowManagerSpy$windowManagerInstance$2, WindowRecorder$onRootViewsChanged$1$1, WindowSpy$decorViewClass$2, WindowSpy$windowField$2
- **io.sentry.android.replay.capture** (27): a, b, c, d, e, f, g, h, i, j, k, l, BaseCaptureStrategy$persistingExecutor$2, BaseCaptureStrategy$special$$inlined$persistableAtomic$default$1$2, BaseCaptureStrategy$special$$inlined$persistableAtomic$default$2$2, BaseCaptureStrategy$special$$inlined$persistableAtomic$default$3$2, BaseCaptureStrategy$special$$inlined$persistableAtomicNullable$default$1$2, BaseCaptureStrategy$special$$inlined$persistableAtomicNullable$default$2$2, BaseCaptureStrategy$special$$inlined$persistableAtomicNullable$default$3$2, BufferCaptureStrategy$captureReplay$2, BufferCaptureStrategy$onConfigurationChanged$1, BufferCaptureStrategy$pause$1, BufferCaptureStrategy$rotate$1, CaptureStrategy$Companion$buildReplay$4, SessionCaptureStrategy$onConfigurationChanged$1, SessionCaptureStrategy$pause$1, SessionCaptureStrategy$stop$1
- **io.sentry.android.replay.gestures** (3): a, b, GestureRecorder$onRootViewsChanged$1$1
- **io.sentry.android.replay.screenshot** (13): a, b, c, d, e, f, g, CanvasStrategy$prescaledMatrix$2, PixelCopyStrategy$capture$1$1$1, PixelCopyStrategy$maskingPaint$2, PixelCopyStrategy$prescaledMatrix$2, PixelCopyStrategy$singlePixelBitmap$2, PixelCopyStrategy$singlePixelBitmapCanvas$2
- **io.sentry.android.replay.util** (7): a, b, c, d, e, f, SystemProperties$Property
- **io.sentry.android.replay.video** (5): a, b, c, SimpleVideoEncoder$hasExynosCodec$2, SimpleVideoEncoder$mediaFormat$2
- **io.sentry.android.replay.viewhierarchy** (6): a, b, c, d, e, ComposeViewHierarchyNode$getSemanticsConfigurationMethod$2
- **io.sentry.android.sqlite** (18): a, b, c, d, e, SentryCrossProcessCursor$fillWindow$1, SentryCrossProcessCursor$getCount$1, SentryCrossProcessCursor$onMove$1, SentrySupportSQLiteDatabase$execSQL$1, SentrySupportSQLiteDatabase$execSQL$2, SentrySupportSQLiteDatabase$query$1, SentrySupportSQLiteDatabase$query$3, SentrySupportSQLiteDatabase$query$4, SentrySupportSQLiteOpenHelper$sentryReadableDatabase$2, SentrySupportSQLiteOpenHelper$sentryWritableDatabase$2, SentrySupportSQLiteStatement$execute$1, SentrySupportSQLiteStatement$executeInsert$1, SentrySupportSQLiteStatement$executeUpdateDelete$1
- **io.sentry.backpressure** (3): a, b, c
- **io.sentry.cache** (6): a, b, c, d, e, f
- **io.sentry.cache.tape** (7): a, b, c, d, e, f, g
- **io.sentry.clientreport** (6): DiscardReason, a, b, c, d, e
- **io.sentry.compose** (1): a
- **io.sentry.compose.gestures** (1): ComposeGestureTargetLocator
- **io.sentry.compose.viewhierarchy** (1): ComposeViewHierarchyExporter
- **io.sentry.config** (5): a, b, c, d, e
- **io.sentry.exception** (3): ExceptionMechanismException, SentryEnvelopeException, SentryHttpClientException
- **io.sentry.featureflags** (3): a, b, c
- **io.sentry.hints** (12): EventDropReason, a, b, c, d, e, f, g, h, i, j, k
- **io.sentry.instrumentation.file** (5): a, b, c, d, e
- **io.sentry.internal** (1): a
- **io.sentry.internal.debugmeta** (3): a, b, c
- **io.sentry.internal.gestures** (3): a, b, UiElement$Type
- **io.sentry.internal.modules** (6): a, b, c, d, e, f
- **io.sentry.logger** (7): a, b, c, d, e, f, g
- **io.sentry.metrics** (6): a, b, c, d, e, f
- **io.sentry.ndk** (5): DebugImage, NativeScope, NdkHandlerStrategy, NdkOptions, SentryNdk
- **io.sentry.okhttp** (23): a, b, c, d, e, SentryOkHttpEventListener$2, SentryOkHttpEventListener$callFailed$1, SentryOkHttpEventListener$connectFailed$1, SentryOkHttpEventListener$dnsEnd$1, SentryOkHttpEventListener$dnsEnd$1$1, SentryOkHttpEventListener$proxySelectEnd$1, SentryOkHttpEventListener$proxySelectEnd$1$1, SentryOkHttpEventListener$requestBodyEnd$1, SentryOkHttpEventListener$requestFailed$1, SentryOkHttpEventListener$requestFailed$2, SentryOkHttpEventListener$responseBodyEnd$1, SentryOkHttpEventListener$responseFailed$1, SentryOkHttpEventListener$responseFailed$2, SentryOkHttpEventListener$responseHeadersEnd$1, SentryOkHttpInterceptor$sendBreadcrumb$1, SentryOkHttpInterceptor$sendBreadcrumb$2, SentryOkHttpUtils$captureClientError$sentryRequest$1$1, SentryOkHttpUtils$captureClientError$sentryResponse$1$1
- **io.sentry.profilemeasurements** (2): a, b
- **io.sentry.profiling** (2): a, b
- **io.sentry.protocol** (38): DebugImage, TransactionNameSource, a, a0, b, b0, c, c0, d, d0, e, e0, f, f0, g, g0, h, h0, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z, Device$DeviceOrientation, SentryStackTrace$InstructionAddressAdjustment
- **io.sentry.protocol.profiling** (3): a, b, c
- **io.sentry.rrweb** (13): RRWebEventType, a, b, c, d, e, f, g, h, i, j, RRWebIncrementalSnapshotEvent$IncrementalSource, RRWebInteractionEvent$InteractionType
- **io.sentry.transport** (20): a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, ReusableCountLatch$Sync
- **io.sentry.util** (13): AutoClosableReentrantLock, Random, a, b, c, d, e, f, g, h, i, j, k
- **io.sentry.util.runtime** (2): a, b
- **io.sentry.util.thread** (3): a, b, c
- **io.sentry.vendor** (1): a
- **io.sentry.vendor.gson.internal.bind.util** (1): a
- **io.sentry.vendor.gson.stream** (4): JsonToken, MalformedJsonException, a, b
- **com.revenuecat.purchases.ui.revenuecatui.customercenter.theme** (3): CustomerCenterPreviewThemeKt, CustomerCenterPreviewThemeKt$CustomerCenterPreviewTheme$1$1, CustomerCenterPreviewThemeKt$CustomerCenterPreviewTheme$2
- **io.customer.messaginginapp.ui.core** (3): BaseInlineInAppMessageView, WrapperInlineView, BaseInlineInAppMessageView$lifecycleObserver$1
- **io.sentry.android.core** (81): ActivityBreadcrumbsIntegration, ActivityLifecycleIntegration, AnrV2Integration, AppComponentsBreadcrumbsIntegration, AppLifecycleIntegration, ApplicationNotResponding, EnvelopeFileObserverIntegration, NdkHandlerStrategy, NdkIntegration, NetworkBreadcrumbsIntegration, ScreenshotEventProcessor, SendCachedEnvelopeIntegration, SentryAndroidOptions, SentryInitProvider, SentryPerformanceProvider, SystemEventsBreadcrumbsIntegration, TombstoneIntegration, UserInteractionIntegration, ViewHierarchyEventProcessor, a, a0, a1, b, b0, b1, c, c0, c1, d, d0, d1, e, e0, e1, f, f0, f1, g, g0, g1, h, h0, i, i0, j, j0, k, k0, l, l0, m, m0, n, n0, o, o0, p, p0, q, q0, r, r0, s, s0, t, t0, u, u0, v, v0, w, w0, x, x0, y, y0, z, z0, AnrV2Integration$ParseResult$Type, AppState$LifecycleObserver$1, EnvelopeFileObserverIntegration$OutboxEnvelopeFileObserverIntegration
- **io.sentry.android.core.cache** (2): a, b
- **io.sentry.android.core.internal.gestures** (9): a, b, c, d, e, f, g, h, SentryGestureListener$GestureType
- **io.sentry.android.core.internal.threaddump** (3): a, b, c
- **io.sentry.android.core.internal.tombstone** (59): a, a0, b, b0, c, c0, d, d0, e, e0, f, f0, g, g0, h, h0, i, i0, j, j0, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z, TombstoneProtos$Architecture, TombstoneProtos$ArmMTEMetadata, TombstoneProtos$BacktraceFrame, TombstoneProtos$Cause, TombstoneProtos$Cause$DetailsCase, TombstoneProtos$CrashDetail, TombstoneProtos$FD, TombstoneProtos$HeapObject, TombstoneProtos$LogBuffer, TombstoneProtos$LogMessage, TombstoneProtos$MemoryDump, TombstoneProtos$MemoryDump$MetadataCase, TombstoneProtos$MemoryError, TombstoneProtos$MemoryError$LocationCase, TombstoneProtos$MemoryError$Tool, TombstoneProtos$MemoryError$Type, TombstoneProtos$MemoryMapping, TombstoneProtos$Register, TombstoneProtos$Signal, TombstoneProtos$StackHistoryBuffer, TombstoneProtos$StackHistoryBufferEntry, TombstoneProtos$Thread, TombstoneProtos$Tombstone
- **io.sentry.android.core.internal.util** (14): a, b, c, d, e, f, g, h, i, j, k, l, m, n
- **io.sentry.android.core.performance** (7): a, b, c, d, e, f, AppStartMetrics$AppStartType
- **com.revenuecat.purchases.data** (1): LogInResult
- **com.revenuecat.purchases.ui.revenuecatui.customercenter.data** (22): CreateSupportTicketData, CustomerCenterConfigDataExtensionsKt, CustomerCenterConfigTestData, CustomerCenterState, ExpirationOrRenewal, FeedbackSurveyData, PathUtils, PriceDetails, PromotionalOfferData, PurchaseInformation, PurchaseInformationKt, CustomerCenterState$Error, CustomerCenterState$Loading, CustomerCenterState$NavigationButtonType, CustomerCenterState$NotLoaded, CustomerCenterState$Success, ExpirationOrRenewal$Expiration, ExpirationOrRenewal$Renewal, PathUtils$sortPathsByButtonPriority$$inlined$sortedBy$1, PriceDetails$Free, PriceDetails$Paid, PriceDetails$Unknown
- **com.revenuecat.purchases.ui.revenuecatui.data** (70): MockPurchasesType, PaywallState, PaywallStateKt, PaywallStateStore, PaywallStateStoreKt, PaywallViewModel, PaywallViewModelFactory, PaywallViewModelImpl, ProductChangeCalculator, ProductChangeInfo, PurchasesImpl, PurchasesType, WorkflowPaywallUiState, WorkflowPendingTransition, PaywallState$Error, PaywallState$Loaded, PaywallState$Loaded$Components, PaywallState$Loaded$Components$AvailablePackages, PaywallState$Loaded$Components$AvailablePackages$Info, PaywallState$Loaded$Components$SelectedPackageInfo, PaywallState$Loaded$Components$availableStorefrontCountryLocalesByLanguage$2, PaywallState$Loaded$Components$currencyLocale$2, PaywallState$Loaded$Components$locale$2, PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$2, PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$4, PaywallState$Loaded$Components$mostExpensivePricePerMonthMicros$5, PaywallState$Loaded$Components$selectedOfferEligibility$2, PaywallState$Loaded$Components$selectedPackageInfo$2, PaywallState$Loaded$Legacy, PaywallState$Loading, PaywallViewModel$DefaultImpls, PaywallViewModelImpl$ExitOfferData, PaywallViewModelImpl$ExitOfferData$Configured, PaywallViewModelImpl$ExitOfferData$DefaultImpls, PaywallViewModelImpl$ExitOfferData$Loading, PaywallViewModelImpl$ExitOfferData$Unavailable, PaywallViewModelImpl$PaywallPresentationFingerprint, PaywallViewModelImpl$ReloadedOffering, PaywallViewModelImpl$ResolvedOfferingSelection, PaywallViewModelImpl$WorkflowOutcome, PaywallViewModelImpl$WorkflowOutcome$Fallback, PaywallViewModelImpl$WorkflowOutcome$Presented, PaywallViewModelImpl$WorkflowStepEntryReason, PaywallViewModelImpl$calculateState$2, PaywallViewModelImpl$handlePackagePurchase$2, PaywallViewModelImpl$handleRestorePurchases$2, PaywallViewModelImpl$performPurchase$1, PaywallViewModelImpl$performPurchase$shouldResume$1$1, PaywallViewModelImpl$performRestore$1, PaywallViewModelImpl$performRestore$customRestoreHandler$1$1, PaywallViewModelImpl$performRestore$shouldResume$1$1, PaywallViewModelImpl$preWarmWorkflowStepCache$1, PaywallViewModelImpl$preWarmWorkflowStepCache$1$computed$1, PaywallViewModelImpl$presentWorkflow$2, PaywallViewModelImpl$presentWorkflow$2$offeringsDeferred$1, PaywallViewModelImpl$presentWorkflow$2$uiConfigDeferred$1, PaywallViewModelImpl$presentWorkflow$2$workflowDeferred$1, PaywallViewModelImpl$presentWorkflowOrResolveFallback$1, PaywallViewModelImpl$purchaseSelectedPackage$1, PaywallViewModelImpl$reloadOfferingAfterConfigDisabled$1, PaywallViewModelImpl$resolveOfferingSelection$1, PaywallViewModelImpl$restorePurchases$1, PaywallViewModelImpl$runExclusiveAction$2, PaywallViewModelImpl$updateState$1, PaywallViewModelImpl$updateStateFromOffering$1, ProductChangeCalculator$Companion, ProductChangeCalculator$calculateProductChange$1, ProductChangeCalculator$calculateProductChangeInfo$1, PurchasesImpl$awaitGetProduct$1, PurchasesType$DefaultImpls
- **com.revenuecat.purchases.ui.revenuecatui.data.processed** (56): ColorsFactory, PackageConfigurationFactory, PackageConfigurationType, PackagePeriodExtensionsKt, PaywallTemplate, PeriodExtensionsKt, PricingPhaseExtensionsKt, ProcessedLocalizedConfiguration, TemplateConfiguration, TemplateConfigurationFactory, VariableDataProvider, VariableDataProviderKt, VariableProcessor, VariableProcessorV2, PaywallTemplate$Companion, PricingPhaseExtensionsKt$productOfferPeriodInDays$1, PricingPhaseExtensionsKt$productOfferPeriodInMonths$1, PricingPhaseExtensionsKt$productOfferPeriodInWeeks$1, PricingPhaseExtensionsKt$productOfferPeriodInYears$1, PricingPhaseExtensionsKt$productOfferPricePerDay$1, PricingPhaseExtensionsKt$productOfferPricePerMonth$1, PricingPhaseExtensionsKt$productOfferPricePerWeek$1, PricingPhaseExtensionsKt$productOfferPricePerYear$1, ProcessedLocalizedConfiguration$Companion, TemplateConfiguration$Colors, TemplateConfiguration$Images, TemplateConfiguration$PackageConfiguration, TemplateConfiguration$PackageConfiguration$MultiPackage, TemplateConfiguration$PackageConfiguration$MultiTier, TemplateConfiguration$PackageConfiguration$Multiple, TemplateConfiguration$PackageConfiguration$Single, TemplateConfiguration$PackageInfo, TemplateConfiguration$TierInfo, VariableProcessor$PackageContext, VariableProcessor$VariableName, VariableProcessor$VariableName$Companion, VariableProcessor$VariableName$Companion$valueMap$2, VariableProcessor$processVariables$resultString$1, VariableProcessor$validateVariables$1, VariableProcessorV2$Function, VariableProcessorV2$Function$Companion, VariableProcessorV2$Function$Companion$valuesByIdentifier$2, VariableProcessorV2$Variable, VariableProcessorV2$Variable$Companion, VariableProcessorV2$Variable$Companion$valuesByIdentifier$2, VariableProcessorV2$getValue$14, VariableProcessorV2$getValue$15, VariableProcessorV2$getValue$16, VariableProcessorV2$getValue$17, VariableProcessorV2$getValue$18, VariableProcessorV2$getValue$19, VariableProcessorV2$getValue$20, VariableProcessorV2$getValue$21, VariableProcessorV2$getValue$22, VariableProcessorV2$getValue$9, VariableProcessorV2$processVariables$1
- **com.revenuecat.purchases.ui.revenuecatui.data.testdata** (10): MockResourceProvider, MockViewModel, TestData, MockViewModel$Companion, MockViewModel$_state$1, MockViewModel$awaitSimulateActionInProgress$1, MockViewModel$simulateActionInProgress$1, TestData$Components, TestData$Constants, TestData$Packages
- **com.revenuecat.purchases.ui.revenuecatui.data.testdata.templates** (7): Template1TestDataKt, Template2TestDataKt, Template3TestDataKt, Template4TestDataKt, Template5TestDataKt, Template7CustomPackagesTestDataKt, Template7TestDataKt
- **io.customer.messaginginapp.databinding** (1): ActivityGistBinding
- **io.customer.messaginginapp.gist.data** (5): AnonymousMessageManager, AnonymousMessageManagerImpl, NetworkUtilities, AnonymousMessageManagerImpl$Companion, NetworkUtilities$Companion
- **io.customer.messaginginapp.gist.data.listeners** (10): GistQueue, GistQueueService, Queue, GistQueueService$DefaultImpls, Queue$Companion, Queue$createGistQueueService$$inlined$-addInterceptor$1, Queue$fetchUserMessages$1, Queue$logDeleted$1, Queue$logOpenedStatus$1, Queue$logView$1
- **io.customer.messaginginapp.gist.data.model** (7): BroadcastFrequency, BroadcastProperties, GistProperties, InboxMessage, Message, MessageKt, MessagePosition
- **io.customer.messaginginapp.gist.data.model.adapters** (4): Iso8601DateAdapter, Iso8601DateAdapter$Companion, Iso8601DateAdapter$Companion$formatterWithMillis$1, Iso8601DateAdapter$Companion$formatterWithoutMillis$1
- **io.customer.messaginginapp.gist.data.model.engine** (1): EngineWebConfiguration
- **io.customer.messaginginapp.gist.data.model.response** (4): InboxMessageExtensionsKt, InboxMessageFactory, InboxMessageResponse, QueueMessagesResponse
- **io.customer.messaginginapp.gist.data.sse** (53): ConnectionClosedEvent, ConnectionFailedEvent, ConnectionOpenEvent, HeartbeatTimeoutEvent, HeartbeatTimer, InAppSseLogger, RetryDecision, ServerEvent, SseConnectionManager, SseConnectionState, SseDataParser, SseError, SseErrorKt, SseEvent, SseRetryHelper, SseService, a, HeartbeatTimer$reset$1, HeartbeatTimer$startTimer$1, HeartbeatTimer$startTimer$2$timerJob$1, InAppSseLogger$Companion, RetryDecision$MaxRetriesReached, RetryDecision$RetryNotPossible, RetryDecision$RetryNow, ServerEvent$Companion, SseConnectionManager$Companion, SseConnectionManager$cleanupForReconnect$1, SseConnectionManager$establishConnection$2, SseConnectionManager$executeConnectionAttempt$1, SseConnectionManager$handleCompleteFailure$1, SseConnectionManager$handleConnectionFailure$1, SseConnectionManager$handleServerEvent$1, SseConnectionManager$handleSseEvent$1, SseConnectionManager$setupSuccessfulConnection$1, SseConnectionManager$startConnection$1, SseConnectionManager$startConnection$1$1$1, SseConnectionManager$stopConnection$1, SseConnectionManager$subscribeToFlows$1, SseConnectionManager$subscribeToFlows$1$1, SseConnectionManager$subscribeToFlows$2, SseConnectionManager$subscribeToFlows$2$1, SseConnectionManager$updateConnectionState$1, SseError$NetworkError, SseError$ServerError, SseError$TimeoutError, SseError$UnknownError, SseRetryHelper$Companion, SseRetryHelper$attemptRetry$1, SseRetryHelper$attemptRetry$job$1, SseRetryHelper$resetRetryState$1, SseService$connectSse$1, SseService$connectSse$1$currentEventSource$1, SseService$createSseHttpClient$$inlined$-addInterceptor$1
- **io.customer.messagingpush.data.communication** (2): CustomerIOPushNotificationCallback, CustomerIOPushNotificationCallback$DefaultImpls
- **io.customer.messagingpush.data.model** (2): CustomerIOParsedPushPayload, CustomerIOParsedPushPayload$CREATOR
- **com.android.billingclient.api** (3): ProxyBillingActivity, ProxyBillingActivityV2, Purchase
- **com.revenuecat.purchases.ads.events.networking** (3): AdEventsRequest, AdEventsRequest$$serializer, AdEventsRequest$Companion
- **com.revenuecat.purchases.api** (1): BuildConfig
- **com.revenuecat.purchases.common.networking** (91): APISourceFailover, ConnectionErrorReason, DeviceConnectivityChecker, ETagCacheMetadata, ETagData, ETagManager, ETagPayloadStore, Endpoint, HTTPRequest, HTTPResult, HTTPTimeoutManager, MapConverter, NullPointerReadingErrorStreamException, PostReceiptProductInfo, PostReceiptResponse, PostReceiptResponseKt, RCContainer, RCContainerFormatException, RCContentEncoding, RCElement, RCHTTPStatusCodes, RewardVerificationResponse, SourceHealthChecker, WebBillingPhase, WebBillingPrice, WebBillingProductResponse, WebBillingProductsResponse, WebBillingPurchaseOption, APISourceFailover$FailureDecision, APISourceFailover$FailureDecision$DeviceOffline, APISourceFailover$FailureDecision$RetryNextSource, APISourceFailover$FailureDecision$SourceHealthy, APISourceFailover$FailureDecision$SourcesExhausted, APISourceFailover$ResolvedSource, APISourceFailover$onRequestFailure$$inlined$log$1, APISourceFailover$onRequestFailure$$inlined$log$2, ConnectionErrorReason$Companion, ETagCacheMetadata$Companion, ETagManager$1, ETagManager$Companion, ETagManager$getHTTPResultFromCacheOrBackend$lambda$3$$inlined$log$1, ETagPayloadStore$Companion, Endpoint$AliasUsers, Endpoint$GetAmazonReceipt, Endpoint$GetCustomerCenterConfig, Endpoint$GetCustomerInfo, Endpoint$GetOfferings, Endpoint$GetProductEntitlementMapping, Endpoint$GetRemoteConfig, Endpoint$GetRemoteConfigFallback, Endpoint$GetRewardVerification, Endpoint$GetVirtualCurrencies, Endpoint$LogIn, Endpoint$PostAttributes, Endpoint$PostCreateSupportTicket, Endpoint$PostDiagnostics, Endpoint$PostEvents, Endpoint$PostReceipt, Endpoint$PostRedeemWebPurchase, Endpoint$WebBillingGetProducts, Endpoint$WebBillingGetProducts$getPath$1, HTTPRequest$Companion, HTTPResult$Companion, HTTPResult$Origin, HTTPResult$Payload, HTTPResult$Payload$DefaultImpls, HTTPResult$Payload$RCFormat, HTTPResult$Payload$Text, HTTPResult$body$2, HTTPTimeoutManager$Companion, HTTPTimeoutManager$RequestResult, RCContainer$Companion, RCContainer$Companion$parse$1, RCContainer$Companion$parse$2, RCContentEncoding$Companion, RCElement$Companion, RewardVerificationResponse$$serializer, RewardVerificationResponse$Companion, SourceHealthChecker$CachedResult, SourceHealthChecker$Companion, SourceHealthChecker$PendingCheck, WebBillingPhase$$serializer, WebBillingPhase$Companion, WebBillingPrice$$serializer, WebBillingPrice$Companion, WebBillingProductResponse$$serializer, WebBillingProductResponse$Companion, WebBillingProductsResponse$$serializer, WebBillingProductsResponse$Companion, WebBillingPurchaseOption$$serializer, WebBillingPurchaseOption$Companion
- **io.github.jan.supabase.network** (4): a, b, KtorSupabaseHttpClient$request$1, SupabaseApi$rawRequest$1
- **io.sentry.util.network** (5): a, b, c, d, NetworkBody$NetworkBodyWarning
- **com.wispr.flowapp.service** (319): AccessibilityAttachRegistry, AccessibilityBridgeService, AccessibilityGhostRecovery, AccessibilityRegrantMonitor, AccessibilityWatchdog, AndroidGhostDeviceState, AndroidGhostEventSources, BatteryOptimizationMonitorService, BatteryOptimizationMonitorService_GeneratedInjector, BatteryOptimizationMonitorService_MembersInjector, BubbleOpportunityMarkerStore, BubbleOverlayContainer, BubbleVisibilityArbiter, BubbleVisibilityDecision, DictationStartGate, FgsAttemptSite, FgsRefusalKind, FgsStartRefusal, FlowAccessibilityService, FlowAccessibilityServiceKt, FlowRecoveryJobScheduler, FlowRecoveryJobService, FlowRecoveryJobService_GeneratedInjector, FlowRecoveryJobService_MembersInjector, FlowService, FlowServiceKt, FlowService_GeneratedInjector, FlowService_MembersInjector, FreshAttachDecision, GhostDeviceState, GhostEventSources, GhostJobHooks, GhostRecoveryPlatformKt, GhostRetryPolicy, GhostRetrySource, GhostSurfaces, Hilt_BatteryOptimizationMonitorService, Hilt_FlowRecoveryJobService, Hilt_FlowService, Hilt_MainServiceWatchdog, Hilt_OnboardingService, InsertionExperimentLatch, LiveSessionIdKt, MainServiceWatchdog, MainServiceWatchdog_GeneratedInjector, MainServiceWatchdog_MembersInjector, OnboardingService, OnboardingService_GeneratedInjector, OverlaySoundPlayer, SnoozeOverlayManager, a, AccessibilityAttachRegistry$stub$1, AccessibilityBridgeService$Companion, AccessibilityGhostRecovery$Companion, AccessibilityGhostRecovery$EpisodeSummary, AccessibilityGhostRecovery$State, AccessibilityGhostRecovery$holdCallbacks$1, AccessibilityGhostRecovery$onHoldTimeout$1, AccessibilityGhostRecovery$start$1, AccessibilityGhostRecovery$start$2, AccessibilityGhostRecovery$startSlowLoop$1, AccessibilityWatchdog$Companion, AccessibilityWatchdog$scheduleColdStartTimer$1, AccessibilityWatchdog$scheduleEscalationIfRebinding$1, AccessibilityWatchdog$schedulePostUpdateTimer$1, AccessibilityWatchdog$start$1, AndroidGhostDeviceState$Companion, AndroidGhostEventSources$register$r$1, BatteryOptimizationMonitorService$Companion, BatteryOptimizationMonitorService$processLifecycleObserver$1, BatteryOptimizationMonitorService$startExemptionPolling$1, BubbleOpportunityMarkerStore$Companion, BubbleOpportunityMarkerStore$consumeAsync$1, BubbleOpportunityMarkerStore$publish$1, BubbleVisibilityArbiter$1, BubbleVisibilityArbiter$Companion, BubbleVisibilityArbiter$CounterSink, BubbleVisibilityArbiter$Emitter, BubbleVisibilityArbiter$MarkerStore, BubbleVisibilityArbiter$OpenOpportunity, BubbleVisibilityArbiter$onAddViewFailed$1, BubbleVisibilityArbiter$onOpportunityOpened$1, BubbleVisibilityArbiter$onOpportunityOpened$1$6, BubbleVisibilityArbiter$onRenderConfirmed$1, BubbleVisibilityArbiter$start$1$1, BubbleVisibilityDecision$Result, BubbleVisibilityDecision$Trigger, DictationStartGate$Decision, DictationStartGate$Decision$Block, DictationStartGate$Decision$MicPrompt, DictationStartGate$Decision$NotSignedIn, DictationStartGate$Decision$SoftLimit, DictationStartGate$Decision$Start, DictationStartGate$Decision$Warn, FlowAccessibilityService$Companion, FlowAccessibilityService$binder$1, FlowAccessibilityService$binder$1$cancelPendingVerification$1, FlowAccessibilityService$binder$1$captureFieldSnapshot$$inlined$dispatchOnMainAndAwait$1, FlowAccessibilityService$binder$1$extractNearestTexts$$inlined$dispatchOnMainAndAwait$1, FlowAccessibilityService$binder$1$insertText$$inlined$dispatchOnMainAndAwait$1, FlowAccessibilityService$binder$1$refreshBrowserUrl$1, FlowAccessibilityService$binder$1$registerCallback$recipient$1$1$1, FlowAccessibilityService$binder$1$requestFocusReEvaluation$1, FlowAccessibilityService$binder$1$setDictationActive$1, FlowAccessibilityService$binder$1$setInsertionExperimentVariant$1, FlowAccessibilityService$binder$1$startShakeDetection$1, FlowAccessibilityService$binder$1$stopShakeDetection$1, FlowAccessibilityService$dispatchOnMainAndAwait$1, FlowAccessibilityService$dispatchOnMainAndAwait$1$1, FlowAccessibilityService$dispatchOnMainAndAwait$job$1, FlowRecoveryJobService$Companion, FlowService$BridgeInsertion, FlowService$BridgeInsertionOutcome, FlowService$BubbleOpportunityRef, FlowService$Companion, FlowService$ConnectivityNotificationType, FlowService$GhostJobHooksImpl, FlowService$GhostSurfacesImpl, FlowService$PasteMetricsContext, FlowService$abandonIfSupersededStart$1, FlowService$armOrCancelErrorAutoDismiss$1, FlowService$attemptTranscribeAndFormat$1, FlowService$captureContextViaBridge$2, FlowService$configureSentryLogBridge$1, FlowService$countAudioAfterCommit$1, FlowService$countAudioAfterCommit$1$bytes$1, FlowService$dismissAndCleanup$1, FlowService$emitAudioAfterCommit$1, FlowService$emitAudioIntegrity$1, FlowService$emitDictationAttempted$1, FlowService$emitDictationCancelled$1, FlowService$emitDictationRejected$1, FlowService$emitGestureSuppressed$1, FlowService$emitMicAcquisition$1, FlowService$guardedFileTranscription$1, FlowService$handleConnectionLostDuringProcessing$1, FlowService$handleConnectionLostDuringProcessing$2, FlowService$handleDictationTimeLimitReached$1, FlowService$handleDictationTimeLimitReached$2$1, FlowService$handleFallbackResult$1, FlowService$handleFallbackResult$2, FlowService$handlePasteFromClipboard$1, FlowService$handleRecordingToggled$1, FlowService$handleRecordingToggled$1$1, FlowService$handleRecordingToggled$1$1$1, FlowService$handleRetryTranscription$1, FlowService$handleStartDictationFromError$1, FlowService$handleTranscribeResult$1, FlowService$handleTranscribeResult$2, FlowService$handleTranscribeResult$5, FlowService$handleTranscribeResult$runUseCaseCall$2$1, FlowService$handleTranscribeResult$runUseCaseCall$3$1, FlowService$handleTranscribeResult$runUseCaseCall$4, FlowService$initializeServiceComponents$1, FlowService$initializeServiceComponents$12, FlowService$initializeServiceComponents$12$1, FlowService$initializeServiceComponents$13, FlowService$initializeServiceComponents$13$1, FlowService$initializeServiceComponents$14, FlowService$initializeServiceComponents$15, FlowService$initializeServiceComponents$15$2, FlowService$initializeServiceComponents$15$2$1, FlowService$initializeServiceComponents$15$invokeSuspend$$inlined$filter$1, FlowService$initializeServiceComponents$15$invokeSuspend$$inlined$filter$1$1, FlowService$initializeServiceComponents$15$invokeSuspend$$inlined$filter$1$2, FlowService$initializeServiceComponents$15$invokeSuspend$$inlined$filter$1$2$1, FlowService$initializeServiceComponents$16, FlowService$initializeServiceComponents$16$1, FlowService$initializeServiceComponents$2, FlowService$initializeServiceComponents$4, FlowService$initializeServiceComponents$4$1, FlowService$initializeServiceComponents$5, FlowService$initializeServiceComponents$5$1, FlowService$initializeServiceComponents$5$1$1, FlowService$initializeServiceComponents$7, FlowService$insertTextViaAccessibility$1, FlowService$moveToAudioSavedError$1, FlowService$onCreate$29, FlowService$onCreate$30, FlowService$onCreate$32, FlowService$onCreate$34, FlowService$onCreate$34$1, FlowService$onCreate$36$1, FlowService$onCreate$36$1$binding$1, FlowService$onCreate$39, FlowService$onCreate$39$1, FlowService$onCreate$4, FlowService$onCreate$40, FlowService$onCreate$40$1, FlowService$onCreate$41, FlowService$onCreate$6$1, FlowService$onDestroy$2, FlowService$onDestroy$2$1, FlowService$onFocusStateChanged$1, FlowService$onInsertTextFailedAnalytics$1, FlowService$onShakeTriggered$1, FlowService$onShakeTriggered$1$2, FlowService$onTypingDetected$1, FlowService$persistLastAccessibilityAppContext$1, FlowService$preStartGate$1, FlowService$prepareDictationStart$1, FlowService$prepareDictationStart$1$1, FlowService$prepareDictationStart$2, FlowService$recentPaymentAppTracker$1, FlowService$recentPaymentAppTracker$2, FlowService$reportProcessExitReasons$3, FlowService$reportProcessExitReasons$4, FlowService$resolveAndSendDictationContext$1, FlowService$resolveAndSendDictationContext$2, FlowService$runRetryTranscription$2, FlowService$runRetryTranscription$2$1, FlowService$runTranscribeAndFormat$2, FlowService$screenUnlockReceiver$1, FlowService$setupUI$10, FlowService$setupUI$10$2, FlowService$setupUI$10$invokeSuspend$$inlined$map$1, FlowService$setupUI$10$invokeSuspend$$inlined$map$1$1, FlowService$setupUI$10$invokeSuspend$$inlined$map$1$2, FlowService$setupUI$10$invokeSuspend$$inlined$map$1$2$1, FlowService$setupUI$11, FlowService$setupUI$11$1, FlowService$setupUI$12$1$1$1$10$1$1, FlowService$setupUI$7, FlowService$setupUI$7$1, FlowService$setupUI$7$2, FlowService$setupUI$8, FlowService$setupUI$8$2, FlowService$setupUI$8$invokeSuspend$$inlined$map$1, FlowService$setupUI$8$invokeSuspend$$inlined$map$1$1, FlowService$setupUI$8$invokeSuspend$$inlined$map$1$2, FlowService$setupUI$8$invokeSuspend$$inlined$map$1$2$1, FlowService$setupUI$9, FlowService$setupUI$9$1, FlowService$showOverlay$1$1, FlowService$startBubbleVisibilityArbiter$arbiter$4, FlowService$startBubbleVisibilityArbiter$arbiter$4$onOutcome$1, FlowService$startBubbleVisibilityArbiter$arbiter$5, FlowService$startConnectivityObserver$1, FlowService$startConnectivityObserver$1$1, FlowService$startConnectivityObserver$1$1$emit$1, FlowService$startDictationStream$1, FlowService$startDictationStream$1$1, FlowService$startDictationStream$1$10, FlowService$startDictationStream$1$10$1, FlowService$startDictationStream$1$10$2, FlowService$startDictationStream$1$10$2$6, FlowService$startDictationStream$1$10$2$7, FlowService$startDictationStream$1$11, FlowService$startDictationStream$1$11$1, FlowService$startDictationStream$1$12, FlowService$startDictationStream$1$13$1, FlowService$startDictationStream$1$14, FlowService$startDictationStream$1$15, FlowService$startDictationStream$1$2, FlowService$startDictationStream$1$3, FlowService$startDictationStream$1$8, FlowService$startDictationStream$1$9, FlowService$startDictationStream$1$contextDeferred$1, FlowService$startDictationStream$1$contextDeferred$1$1, FlowService$startDictationStream$1$file$1$1, FlowService$startDictationStream$1$snapshotDeferred$1, FlowService$startDictationStream$1$snapshotDeferred$1$1, FlowService$startDictationTimeLimitTimer$1, FlowService$startDictationTimeLimitTimer$2, FlowService$startInitWatchdog$armed$1, FlowService$startStorageErrorCollector$1, FlowService$startStorageErrorCollector$1$1, FlowService$startStorageErrorCollector$1$1$1, FlowService$startVisibilityWatchdog$1, FlowService$stopActiveDictation$2, FlowService$stopAndDiscardEarlyMicCapture$1, FlowService$stopAndDiscardEarlyMicCapture$2, FlowService$stopAndDiscardEarlyMicCapture$3, FlowService$stopAndDiscardEarlyMicCapture$partial$1, FlowService$stopDictationStream$1, FlowService$stopDictationStream$2, FlowService$stopDictationStream$2$1, FlowService$stopDictationStream$2$3, FlowService$stopDictationStream$2$5, FlowService$stopDictationStream$2$completed$1, FlowService$stopDictationStream$3, FlowService$switchOffContextProps$1, FlowService$telemetryGate$1, FlowService$transitionToIdleAndReveal$1, FlowService$transitionToIdleAndReveal$2, FreshAttachDecision$Decision, FreshAttachDecision$Decision$AlreadyAttached, FreshAttachDecision$Decision$Kill, FreshAttachDecision$Decision$NotGhost, FreshAttachDecision$Decision$Wait, GhostJobHooks$None, GhostRecoveryPlatformKt$foregroundStartObserver$1, GhostRetryPolicy$Input, GhostSurfaces$None, InsertionExperimentLatch$Companion, InsertionExperimentLatch$Latched, InsertionExperimentLatch$Latched$Companion, MainServiceWatchdog$Companion, MainServiceWatchdog$maybeRespawnMainService$3, MainServiceWatchdog$onCreate$$inlined$filter$1, MainServiceWatchdog$onCreate$$inlined$filter$1$1, MainServiceWatchdog$onCreate$$inlined$filter$1$2, MainServiceWatchdog$onCreate$$inlined$filter$1$2$1, MainServiceWatchdog$onCreate$2, OnboardingService$Companion, OnboardingService$startMonitoring$1, OnboardingService$startMonitoring$2, SnoozeOverlayManager$ViewTreeOwner, SnoozeOverlayManager$hideSnoozeOverlay$1, SnoozeOverlayManager$onDragStart$1, SnoozeOverlayManager$onDragStart$2, SnoozeOverlayManager$onDragStart$2$1, SnoozeOverlayManager$startSnooze$1, SnoozeOverlayManager$startSnooze$2, SnoozeOverlayManager$startSnooze$3, SnoozeOverlayManager$startSnooze$3$invokeSuspend$$inlined$filter$1, SnoozeOverlayManager$startSnooze$3$invokeSuspend$$inlined$filter$1$1, SnoozeOverlayManager$startSnooze$3$invokeSuspend$$inlined$filter$1$2, SnoozeOverlayManager$startSnooze$3$invokeSuspend$$inlined$filter$1$2$1
- **com.revenuecat.purchases.common.diagnostics** (22): DiagnosticsEntry, DiagnosticsEntryName, DiagnosticsEventTrackerListener, DiagnosticsFileHelper, DiagnosticsHelper, DiagnosticsSynchronizer, DiagnosticsTracker, DiagnosticsTrackerKt, DiagnosticsEntry$Companion, DiagnosticsFileHelper$Companion, DiagnosticsHelper$1, DiagnosticsHelper$Companion, DiagnosticsSynchronizer$Companion, DiagnosticsSynchronizer$getEventsToSync$1, DiagnosticsSynchronizer$syncDiagnosticsFileIfBigEnough$1, DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1, DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1$3, DiagnosticsSynchronizer$syncDiagnosticsFileIfNeeded$1$4, DiagnosticsTracker$CacheStatus, DiagnosticsTracker$Companion, DiagnosticsTracker$checkAndClearDiagnosticsFileIfTooBig$1, DiagnosticsTracker$trackEvent$1
- **com.revenuecat.purchases.common.uiconfig** (16): UiConfigProvider, UiConfigResolution, UiConfigProvider$Companion, UiConfigProvider$classifyUnresolved$1, UiConfigProvider$getUiConfig$1, UiConfigProvider$onConfigCommitted$1, UiConfigProvider$resolve$$inlined$mergeItemsBlobData$1, UiConfigProvider$resolve$1, UiConfigProvider$resolveUiConfig$1, UiConfigProvider$warm$1, UiConfigProvider$warmAsync$1, UiConfigResolution$Disabled, UiConfigResolution$Found, UiConfigResolution$NotConfigured, UiConfigResolution$Superseded, UiConfigResolution$Unavailable
- **com.revenuecat.purchases.ui.revenuecatui** (119): BuildConfig, CustomVariableValue, ExperimentalPreviewRevenueCatUIPurchasesAPI, InternalPaywallKt, LoadingPaywallConstants, LoadingPaywallKt, LoadingViewModel, OfferingSelection, PaywallDialogKt, PaywallDialogOptions, PaywallFooterKt, PaywallKt, PaywallListener, PaywallMode, PaywallModeKt, PaywallOptions, PaywallOptionsKt, PaywallPreviewPresenter, PaywallPreviewPresenterKt, PaywallPurchaseLogic, PaywallPurchaseLogicParams, PaywallPurchaseLogicWithCallback, PreviewLinkParams, ProductChange, PurchaseLogic, PurchaseLogicResult, PurchaseLogicWithCallback, PurchasesPaywallPreviewExtensionsKt, UIConstant, CustomVariableValue$Boolean, CustomVariableValue$Boolean$Creator, CustomVariableValue$Companion, CustomVariableValue$Number, CustomVariableValue$Number$Creator, CustomVariableValue$String, CustomVariableValue$String$Creator, CustomVariableValue$stringValue$1, CustomVariableValue$stringValue$2, CustomVariableValue$stringValue$3, InternalPaywallKt$InternalPaywall$1$1, InternalPaywallKt$InternalPaywall$1$1$invoke$$inlined$onDispose$1, InternalPaywallKt$InternalPaywall$2$1, InternalPaywallKt$InternalPaywall$3$1, InternalPaywallKt$InternalPaywall$4, InternalPaywallKt$InternalPaywall$4$1, InternalPaywallKt$InternalPaywall$4$1$1$1, InternalPaywallKt$InternalPaywall$5, InternalPaywallKt$InternalPaywall$5$1, InternalPaywallKt$InternalPaywall$6, InternalPaywallKt$InternalPaywall$6$1$1, InternalPaywallKt$InternalPaywall$6$2, InternalPaywallKt$InternalPaywall$6$2$1, InternalPaywallKt$InternalPaywall$6$2$1$1$1, InternalPaywallKt$InternalPaywall$7, InternalPaywallKt$InternalPaywall$8$1, InternalPaywallKt$InternalPaywall$8$errorDialog$1, InternalPaywallKt$InternalPaywall$8$errorDialog$1$1$1, InternalPaywallKt$InternalPaywall$9, InternalPaywallKt$LoadedPaywall$1$1, InternalPaywallKt$LoadedPaywall$2$1$1, InternalPaywallKt$LoadedPaywall$2$2$1, InternalPaywallKt$LoadedPaywall$2$3$1, InternalPaywallKt$LoadedPaywall$2$4$1, InternalPaywallKt$LoadedPaywall$3, InternalPaywallKt$LoadedPaywall$4$1, InternalPaywallKt$LoadedPaywall$4$2$1, InternalPaywallKt$LoadedPaywall$5, InternalPaywallKt$NotifyingUriHandler$1, InternalPaywallKt$NotifyingUriHandler$notifyingUriHandler$1$1, InternalPaywallKt$PaywallFontScaling$1, InternalPaywallKt$PaywallFontScaling$2, InternalPaywallKt$TemplatePaywall$1, InternalPaywallKt$rememberPaywallActionHandler$1$1, InternalPaywallKt$screenModeBackground$1, InternalPaywallKt$screenModeBackground$2, LoadingPaywallKt$LoadingPaywall$2, LoadingPaywallKt$LoadingPaywall$3$1, LoadingPaywallKt$LoadingPaywall$4, LoadingPaywallKt$LoadingPaywallPreview$1, LoadingPaywallKt$LoadingPaywallPreview$2, OfferingSelection$IdAndPresentedOfferingContext, OfferingSelection$IdAndPresentedOfferingContext$Creator, OfferingSelection$None, OfferingSelection$OfferingType, PaywallDialogKt$PaywallDialog$1$1, PaywallDialogKt$PaywallDialog$1$1$1, PaywallDialogKt$PaywallDialog$2$1, PaywallDialogKt$PaywallDialog$3$1, PaywallDialogKt$PaywallDialog$4$1$1, PaywallDialogKt$PaywallDialog$5, PaywallDialogKt$PaywallDialog$dismissDialog$1$1, PaywallDialogKt$PaywallDialog$shouldDisplayDialog$2$1, PaywallDialogKt$PaywallDialogContent$1$1, PaywallDialogKt$PaywallDialogContent$2$1, PaywallDialogKt$PaywallDialogContent$3, PaywallDialogKt$PaywallDialogContent$4, PaywallDialogKt$PaywallDialogContent$paywallOptions$1$1, PaywallDialogKt$PaywallDialogContent$paywallOptions$1$2, PaywallDialogOptions$Builder, PaywallFooterKt$OriginalTemplatePaywallFooter$3, PaywallFooterKt$OriginalTemplatePaywallFooter$paywallComposable$1, PaywallFooterKt$PaywallFooter$1, PaywallKt$Paywall$1, PaywallListener$DefaultImpls, PaywallMode$Companion, PaywallOptions$Builder, PaywallOptions$Companion, PaywallPreviewPresenter$1, PaywallPreviewPresenter$handle$1, PaywallPurchaseLogicParams$Builder, PaywallPurchaseLogicWithCallback$performPurchase$2$1, PaywallPurchaseLogicWithCallback$performRestore$2$1, PurchaseLogic$DefaultImpls, PurchaseLogicResult$Cancellation, PurchaseLogicResult$Error, PurchaseLogicResult$Success, PurchaseLogicWithCallback$performPurchase$2$1, PurchaseLogicWithCallback$performRestore$2$1, PurchasesPaywallPreviewExtensionsKt$presentPaywall$1
- **com.revenuecat.purchases.ui.revenuecatui.activity** (37): PaywallActivity, PaywallActivityArgs, PaywallActivityArgsKt, PaywallActivityLaunchIfNeededOptions, PaywallActivityLaunchOptions, PaywallActivityLauncher, PaywallActivityNonSerializableArgs, PaywallActivityNonSerializableArgsStore, PaywallContract, PaywallDisplayCallback, PaywallResult, PaywallResultHandler, PaywallActivity$Companion, PaywallActivity$getFontProvider$1, PaywallActivity$onCreate$1, PaywallActivity$onCreate$1$1, PaywallActivity$onCreate$1$1$1, PaywallActivity$onCreate$1$1$1$1$1$1, PaywallActivity$onCreate$1$1$1$1$paywallOptions$1$1, PaywallActivity$onCreate$1$1$1$1$paywallOptions$2$1, PaywallActivity$onCreate$compositeListener$1, PaywallActivityArgs$Creator, PaywallActivityLaunchIfNeededOptions$Builder, PaywallActivityLaunchOptions$Builder, PaywallActivityLauncher$launchIfNeeded$1, PaywallActivityLauncher$launchIfNeeded$2, PaywallActivityLauncher$launchIfNeeded$3, PaywallActivityLauncher$launchIfNeededWithOptions$1, PaywallActivityLauncher$wrappedHandler$1, PaywallResult$Cancelled, PaywallResult$Cancelled$Creator, PaywallResult$Error, PaywallResult$Error$Creator, PaywallResult$Purchased, PaywallResult$Purchased$Creator, PaywallResult$Restored, PaywallResult$Restored$Creator
- **com.revenuecat.purchases.ui.revenuecatui.checkpoints** (43): CheckpointCompletedContext, CheckpointContext, CheckpointHitContext, CheckpointIdentifierValidator, CheckpointListener, CheckpointParams, CheckpointParamsDsl, CheckpointParamsKt, CheckpointPaywallOutcome, CheckpointPresentation, CheckpointResult, CheckpointWorkflowActivity, CheckpointsExtensionsKt, CheckpointsManager, CheckpointsManagerKt, CheckpointListener$DefaultImpls, CheckpointParams$Builder, CheckpointParams$CustomVariablesBuilder, CheckpointParamsKt$asRulesDimensionValue$1, CheckpointParamsKt$asRulesDimensionValue$2, CheckpointParamsKt$asRulesDimensionValue$3, CheckpointPaywallOutcome$Dismissed, CheckpointPaywallOutcome$Error, CheckpointPaywallOutcome$Purchased, CheckpointPaywallOutcome$Restored, CheckpointPaywallOutcome$WebCheckoutOpened, CheckpointResult$NoAction, CheckpointResult$NoAction$Reason, CheckpointResult$NoAction$Reason$Companion, CheckpointResult$PaywallPresented, CheckpointResult$ReceivedOffering, CheckpointWorkflowActivity$Companion, CheckpointWorkflowActivity$onCreate$1, CheckpointWorkflowActivity$onCreate$options$1, CheckpointWorkflowActivity$outcomeListener$1, CheckpointsManager$PendingCall, CheckpointsManager$checkpoint$2, CheckpointsManager$checkpoint$2$customVariables$1, CheckpointsManager$onPresentationStarted$1, CheckpointsManager$present$1, CheckpointsManager$presentation$1, CheckpointsManager$recordOutcome$1, CheckpointsManager$take$1
- **com.revenuecat.purchases.ui.revenuecatui.components** (171): ComponentViewKt, ComponentViewState, ConditionContext, LoadedPaywallComponentsKt, LoadedPaywallComponentsPreviewsKt, LoadedWorkflowPaywallKt, LocalizedTextPartial, PaywallAction, PresentedCarouselPartial, PresentedIconPartial, PresentedImagePartial, PresentedOverride, PresentedPackagePartial, PresentedPartial, PresentedPartialKt, PresentedStackPartial, PresentedTabsPartial, PresentedTimelineItemPartial, PresentedTimelinePartial, PresentedVideoPartial, PresentedWebViewPartial, PreviewHelpersKt, ScreenCondition, SensibleDefaults, TransitionViewKt, ViewWithVideoBackgroundKt, WithOptionalBackgroundOverlayKt, WorkflowHeaderPresentation, WorkflowHeaderStepInfo, WorkflowHeaderTransitionRole, WorkflowTransitionAnimation, WorkflowTransitionState, WorkflowTransitionStateKt, ComponentViewKt$ComponentView$2, ConditionContext$1, LoadedPaywallComponentsKt$LoadedPaywallComponents$2, LoadedPaywallComponentsKt$LoadedPaywallComponents$2$1$1, LoadedPaywallComponentsKt$LoadedPaywallComponents$2$2$1, LoadedPaywallComponentsKt$LoadedPaywallComponents$2$3, LoadedPaywallComponentsKt$LoadedPaywallComponents$2$3$1$1, LoadedPaywallComponentsKt$LoadedPaywallComponents$2$3$2$1, LoadedPaywallComponentsKt$LoadedPaywallComponents$2$3$3$1, LoadedPaywallComponentsKt$LoadedPaywallComponents$3, LoadedPaywallComponentsKt$LoadedPaywallComponents$onClick$1$1, LoadedPaywallComponentsKt$LoadedPaywallComponents_BottomSheet_FitSize_Preview$2, LoadedPaywallComponentsKt$LoadedPaywallComponents_BottomSheet_FitSize_Preview$3, LoadedPaywallComponentsKt$LoadedPaywallComponents_BottomSheet_FitSize_Preview$4, LoadedPaywallComponentsKt$LoadedPaywallComponents_BottomSheet_NullSize_Preview$2, LoadedPaywallComponentsKt$LoadedPaywallComponents_BottomSheet_NullSize_Preview$3, LoadedPaywallComponentsKt$LoadedPaywallComponents_BottomSheet_NullSize_Preview$4, LoadedPaywallComponentsKt$LoadedPaywallComponents_Preview$1, LoadedPaywallComponentsKt$LoadedPaywallComponents_Preview$2, LoadedPaywallComponentsKt$LoadedPaywallComponents_Preview_Bless$1, LoadedPaywallComponentsKt$LoadedPaywallComponents_Preview_Bless$2, LoadedPaywallComponentsKt$LoadedPaywallComponents_Preview_Bless$state$1, LoadedPaywallComponentsKt$OverlayLayout$1$1, LoadedPaywallComponentsKt$OverlayLayout$1$1$1, LoadedPaywallComponentsKt$OverlayLayout$2, LoadedPaywallComponentsKt$PaywallComponentsScaffold$2, LoadedPaywallComponentsKt$PaywallComponentsScaffold$2$1, LoadedPaywallComponentsKt$PaywallComponentsScaffold$2$1$1, LoadedPaywallComponentsKt$PaywallComponentsScaffold$2$1$2, LoadedPaywallComponentsKt$PaywallComponentsScaffold$3, LoadedPaywallComponentsKt$footerBottomPadding$1, LoadedPaywallComponentsKt$footerBottomPadding$1$1, LoadedPaywallComponentsKt$handleClick$2, LoadedPaywallComponentsKt$headerTopPadding$1, LoadedPaywallComponentsKt$headerTopPadding$1$1, LoadedPaywallComponentsKt$previewHelloWorldPaywallState$1, LoadedPaywallComponentsKt$show$1, LoadedPaywallComponentsKt$show$1$1, LoadedPaywallComponentsKt$show$1$2, LoadedPaywallComponentsKt$show$1$3$1, LoadedPaywallComponentsKt$show$2, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Header_ZLayer_Preview$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Header_ZLayer_Preview$1$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Header_ZLayer_Preview$2, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Header_ZLayer_Preview$state$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_CenteredBodyFooter$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_CenteredBodyFooter$2, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_CenteredBodyFooter$state$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_DirectImageAsBackground$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_DirectImageAsBackground$1$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_DirectImageAsBackground$2, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_DirectImageAsBackground$state$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_HeaderDirectHeroImage$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_HeaderDirectHeroImage$1$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_HeaderDirectHeroImage$2, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_HeaderDirectHeroImage$state$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_HeaderNestedStackWithImage$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_HeaderNestedStackWithImage$1$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_HeaderNestedStackWithImage$2, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_HeaderNestedStackWithImage$state$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_HeaderNoZStackNoImage$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_HeaderNoZStackNoImage$1$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_HeaderNoZStackNoImage$2, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_HeaderNoZStackNoImage$state$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_HeaderTextOnly$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_HeaderTextOnly$1$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_HeaderTextOnly$2, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_HeaderTextOnly$state$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_LargeFooter$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_LargeFooter$2, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_LargeFooter$state$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_TransparentFooter$1, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_TransparentFooter$2, LoadedPaywallComponentsPreviewsKt$LoadedPaywallComponents_Preview_TransparentFooter$state$1, LoadedWorkflowPaywallKt$LoadedWorkflowPaywall$1, LoadedWorkflowPaywallKt$LoadedWorkflowPaywall$2, LoadedWorkflowPaywallKt$LoadedWorkflowPaywall$currentState$1$1, LoadedWorkflowPaywallKt$LoadedWorkflowPaywall$headerComposable$1$1, LoadedWorkflowPaywallKt$LoadedWorkflowPaywall$headerOnClick$1$1, LoadedWorkflowPaywallKt$LoadedWorkflowPaywall$onClick$1$1, LoadedWorkflowPaywallKt$WorkflowStepContent$1$1, LoadedWorkflowPaywallKt$WorkflowStepContent$1$1$1, LoadedWorkflowPaywallKt$WorkflowStepContent$1$1$1$1$1, LoadedWorkflowPaywallKt$WorkflowStepContent$1$1$1$2$1, LoadedWorkflowPaywallKt$WorkflowStepContent$1$1$1$3$1, LoadedWorkflowPaywallKt$WorkflowStepContent$2, LoadedWorkflowPaywallKt$WorkflowStepContent$onClick$1$1, LoadedWorkflowPaywallKt$WorkflowStepsContent$2, LoadedWorkflowPaywallKt$workflowHeaderFade$1, LoadedWorkflowPaywallKt$workflowHeaderFade$1$1, LoadedWorkflowPaywallKt$workflowHeaderFade$1$1$1, LocalizedTextPartial$Companion, PaywallAction$External, PaywallAction$External$CloseWorkflow, PaywallAction$External$LaunchWebCheckout, PaywallAction$External$LaunchWebCheckout$ParamBehavior, PaywallAction$External$LaunchWebCheckout$ParamBehavior$Append, PaywallAction$External$LaunchWebCheckout$ParamBehavior$DoNotAppend, PaywallAction$External$NavigateBack, PaywallAction$External$NavigateTo, PaywallAction$External$NavigateTo$Destination, PaywallAction$External$NavigateTo$Destination$CustomerCenter, PaywallAction$External$NavigateTo$Destination$Url, PaywallAction$External$PurchasePackage, PaywallAction$External$RestorePurchases, PaywallAction$External$WorkflowTrigger, PaywallAction$Internal, PaywallAction$Internal$NavigateTo, PaywallAction$Internal$NavigateTo$Destination, PaywallAction$Internal$NavigateTo$Destination$Sheet, PresentedCarouselPartial$Companion, PresentedIconPartial$Companion, PresentedImagePartial$Companion, PresentedPackagePartial$Companion, PresentedStackPartial$Companion, PresentedTabsPartial$Companion, PresentedTimelineItemPartial$Companion, PresentedVideoPartial$Companion, PreviewHelpersKt$previewEmptyState$1, PreviewHelpersKt$previewImageLoader$1$1$1, ScreenCondition$Companion, TransitionViewKt$AnimatedVisibility$1$1, TransitionViewKt$AnimatedVisibility$2, TransitionViewKt$AnimatedVisibility$3, TransitionViewKt$TransitionView$1$2, TransitionViewKt$TransitionView$2, TransitionViewKt$TransitionView$3, TransitionViewKt$enterTransition$1, TransitionViewKt$hidden$1, TransitionViewKt$hidden$1$1, ViewWithVideoBackgroundKt$ViewWithVideoBackground$2, WithOptionalBackgroundOverlayKt$WithOptionalBackgroundOverlay$1, WithOptionalBackgroundOverlayKt$WithOptionalBackgroundOverlay$3, WorkflowTransitionAnimation$SlideInOut, WorkflowTransitionState$Companion, WorkflowTransitionState$SlideInOut, WorkflowTransitionStateKt$rememberWorkflowTransitionState$1$1, WorkflowTransitionStateKt$workflowTransition$1
- **com.revenuecat.purchases.ui.revenuecatui.components.button** (21): ButtonComponentInteraction, ButtonComponentInteractionKt, ButtonComponentState, ButtonComponentStateKt, ButtonComponentViewKt, ButtonComponentState$action$2, ButtonComponentStateKt$rememberButtonComponentState$1$1, ButtonComponentViewKt$ButtonComponentView$2, ButtonComponentViewKt$ButtonComponentView$3, ButtonComponentViewKt$ButtonComponentView$3$1$1, ButtonComponentViewKt$ButtonComponentView$3$1$2$1, ButtonComponentViewKt$ButtonComponentView$3$1$2$1$1, ButtonComponentViewKt$ButtonComponentView$3$2$1, ButtonComponentViewKt$ButtonComponentView$3$2$1$1, ButtonComponentViewKt$ButtonComponentView$3$contentAlpha$2$1, ButtonComponentViewKt$ButtonComponentView$3$progressAlpha$2$1, ButtonComponentViewKt$ButtonComponentView$4, ButtonComponentViewKt$ButtonComponentView_Preview_Default$1, ButtonComponentViewKt$ButtonComponentView_Preview_Default$2, ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$1, ButtonComponentViewKt$ButtonComponentView_Preview_Narrow$2
- **com.revenuecat.purchases.ui.revenuecatui.components.carousel** (57): CarouselComponentState, CarouselComponentStateKt, CarouselComponentViewKt, ProgrammaticPageTrackingFlag, CarouselComponentState$1, CarouselComponentState$autoAdvance$2, CarouselComponentState$background$2, CarouselComponentState$border$2, CarouselComponentState$initialPageIndex$2, CarouselComponentState$loop$2, CarouselComponentState$margin$2, CarouselComponentState$padding$2, CarouselComponentState$pageAlignment$2, CarouselComponentState$pageControl$2, CarouselComponentState$pagePeek$2, CarouselComponentState$pageSpacing$2, CarouselComponentState$pages$2, CarouselComponentState$presentedPartial$2, CarouselComponentState$shadow$2, CarouselComponentState$shape$2, CarouselComponentState$size$2, CarouselComponentState$visible$2, CarouselComponentStateKt$rememberUpdatedCarouselComponentState$1$1, CarouselComponentStateKt$rememberUpdatedCarouselComponentState$2$1, CarouselComponentStateKt$rememberUpdatedCarouselComponentState$3$1, CarouselComponentStateKt$rememberUpdatedCarouselComponentState$4$1, CarouselComponentViewKt$CarouselComponentView$2, CarouselComponentViewKt$CarouselComponentView$4$1, CarouselComponentViewKt$CarouselComponentView$4$1$1, CarouselComponentViewKt$CarouselComponentView$4$1$2, CarouselComponentViewKt$CarouselComponentView$5$1, CarouselComponentViewKt$CarouselComponentView$6$1, CarouselComponentViewKt$CarouselComponentView$7$1, CarouselComponentViewKt$CarouselComponentView$8$1$1, CarouselComponentViewKt$CarouselComponentView$8$2, CarouselComponentViewKt$CarouselComponentView$8$pageControl$1, CarouselComponentViewKt$CarouselComponentView$9, CarouselComponentViewKt$CarouselComponentView$pagerState$1$1, CarouselComponentViewKt$CarouselComponentView_Loop_Preview$1$1, CarouselComponentViewKt$CarouselComponentView_Loop_Preview$2, CarouselComponentViewKt$CarouselComponentView_Preview$1$1, CarouselComponentViewKt$CarouselComponentView_Preview$2, CarouselComponentViewKt$CarouselComponentView_Top_Preview$1$1, CarouselComponentViewKt$CarouselComponentView_Top_Preview$2, CarouselComponentViewKt$EnableAutoAdvance$1$1, CarouselComponentViewKt$EnableAutoAdvance$2, CarouselComponentViewKt$Indicator$1$1, CarouselComponentViewKt$Indicator$2, CarouselComponentViewKt$Indicator$progress$2$1, CarouselComponentViewKt$Indicator$targetHeight$2$1, CarouselComponentViewKt$Indicator$targetStrokeWidth$2$1, CarouselComponentViewKt$Indicator$targetWidth$2$1, CarouselComponentViewKt$PagerIndicator$1$1, CarouselComponentViewKt$PagerIndicator$2$1, CarouselComponentViewKt$PagerIndicator$3$1, CarouselComponentViewKt$PagerIndicator$5, CarouselComponentViewKt$PagerIndicator$composeShape$2$1
- **com.revenuecat.purchases.ui.revenuecatui.components.countdown** (16): CountdownComponentStateKt, CountdownComponentViewKt, CountdownState, CountdownTime, CountdownComponentStateKt$rememberCountdownState$1$1, CountdownComponentStateKt$rememberCountdownState$1$1$1, CountdownComponentStateKt$rememberCountdownState$1$1$1$2, CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1, CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1$2, CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1$2$1, CountdownComponentViewKt$CountdownComponentView$2, CountdownComponentViewKt$CountdownComponentView_Preview_Running$1, CountdownComponentViewKt$CountdownComponentView_Preview_Running$2, CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$1, CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$2, CountdownTime$Companion
- **com.revenuecat.purchases.ui.revenuecatui.components.header** (2): HeaderComponentViewKt, HeaderComponentViewKt$HeaderComponentView$1
- **com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent** (39): IconComponentState, IconComponentStateKt, IconComponentViewKt, ComposableSingletons$IconComponentViewKt, ComposableSingletons$IconComponentViewKt$lambda-1$1, ComposableSingletons$IconComponentViewKt$lambda-2$1, IconComponentState$1, IconComponentState$2, IconComponentState$backgroundColorStyles$2, IconComponentState$baseUrl$2, IconComponentState$border$2, IconComponentState$formats$2, IconComponentState$iconBackground$2, IconComponentState$iconName$2, IconComponentState$margin$2, IconComponentState$padding$2, IconComponentState$presentedPartial$2, IconComponentState$presentedPartial$2$1, IconComponentState$shadow$2, IconComponentState$shape$2, IconComponentState$size$2, IconComponentState$sizePlusMargin$2, IconComponentState$tintColor$2, IconComponentState$url$2, IconComponentState$visible$2, IconComponentStateKt$rememberUpdatedIconComponentState$1$1, IconComponentStateKt$rememberUpdatedIconComponentState$2$1, IconComponentStateKt$rememberUpdatedIconComponentState$3$1, IconComponentStateKt$rememberUpdatedIconComponentState$4$1, IconComponentStateKt$rememberUpdatedIconComponentState$5$1, IconComponentViewKt$IconComponentView$1, IconComponentViewKt$IconComponentView$2$1$1, IconComponentViewKt$IconComponentView$2$2$1, IconComponentViewKt$IconComponentView$2$3$1, IconComponentViewKt$IconComponentView$3, IconComponentViewKt$IconComponentView$colorFilter$2$1, IconComponentViewKt$IconComponentView$composeShape$2$1, IconComponentViewKt$IconComponentView_Margin_Preview$1, IconComponentViewKt$IconComponentView_Preview$1
- **com.revenuecat.purchases.ui.revenuecatui.components.image** (57): ImageComponentState, ImageComponentStateKt, ImageComponentViewKt, MaskShapeProvider, PreviewParameters, PreviewParametersProvider, ImageComponentState$1, ImageComponentState$2, ImageComponentState$aspectRatio$2, ImageComponentState$border$2, ImageComponentState$contentScale$2, ImageComponentState$imageAspectRatio$2, ImageComponentState$imageUrls$2, ImageComponentState$margin$2, ImageComponentState$marginAdjustedAspectRatio$2, ImageComponentState$overlay$2, ImageComponentState$padding$2, ImageComponentState$presentedPartial$2, ImageComponentState$presentedPartial$2$1, ImageComponentState$shadow$2, ImageComponentState$shape$2, ImageComponentState$size$2, ImageComponentState$sizePlusMargin$2, ImageComponentState$themeImageUrls$2, ImageComponentState$visible$2, ImageComponentStateKt$rememberUpdatedImageComponentState$1$1, ImageComponentStateKt$rememberUpdatedImageComponentState$2$1, ImageComponentStateKt$rememberUpdatedImageComponentState$3$1, ImageComponentStateKt$rememberUpdatedImageComponentState$4$1, ImageComponentStateKt$rememberUpdatedImageComponentState$5$1, ImageComponentStateKt$rememberUpdatedImageComponentState$6$1, ImageComponentViewKt$ImageComponentView$1, ImageComponentViewKt$ImageComponentView$2$1, ImageComponentViewKt$ImageComponentView$3$1, ImageComponentViewKt$ImageComponentView$4$1, ImageComponentViewKt$ImageComponentView$4$2, ImageComponentViewKt$ImageComponentView$5, ImageComponentViewKt$ImageComponentView$composeShape$2$1, ImageComponentViewKt$ImageComponentView_Bigger_Container_Fill_Fit_FitModeFill_Preview$1, ImageComponentViewKt$ImageComponentView_Bigger_Container_Fill_Fit_FitModeFill_Preview$2, ImageComponentViewKt$ImageComponentView_Bigger_Container_Fit_Fill_FitModeFill_Preview$1, ImageComponentViewKt$ImageComponentView_Bigger_Container_Fit_Fill_FitModeFill_Preview$2, ImageComponentViewKt$ImageComponentView_Preview$1, ImageComponentViewKt$ImageComponentView_Preview$2, ImageComponentViewKt$ImageComponentView_Preview_FixedFixedFitMargin$1, ImageComponentViewKt$ImageComponentView_Preview_FixedFixedFitMargin$2, ImageComponentViewKt$ImageComponentView_Preview_LinearGradient$1, ImageComponentViewKt$ImageComponentView_Preview_LinearGradient$2, ImageComponentViewKt$ImageComponentView_Preview_Margin_Padding$1, ImageComponentViewKt$ImageComponentView_Preview_Margin_Padding$2, ImageComponentViewKt$ImageComponentView_Preview_MaskShape$1, ImageComponentViewKt$ImageComponentView_Preview_MaskShape$2, ImageComponentViewKt$ImageComponentView_Preview_RadialGradient$1, ImageComponentViewKt$ImageComponentView_Preview_RadialGradient$2, ImageComponentViewKt$ImageComponentView_Preview_SmallerContainer$1, ImageComponentViewKt$ImageComponentView_Preview_SmallerContainer$2, ImageComponentViewKt$previewImageLoader$1$1$1
- **com.revenuecat.purchases.ui.revenuecatui.components.ktx** (12): AlignmentKt, ColorSchemeKt, DistributionKt, FitModeKt, FontKt, LocalizationKt, PaddingKt, ShapeKt, SizeKt, ThemeImageUrlsKt, ShapeKt$toShape$1, ShapeKt$toShape$2
- **com.revenuecat.purchases.ui.revenuecatui.components.modifier** (36): AspectRatio, AspectRatioKt, BackgroundKt, BorderKt, OverlayKt, ScrollableKt, ShadowKt, SizeKt, BackgroundKt$drawImageBehind$1, BorderKt$Border_Preview_LinearGradient$1, BorderKt$Border_Preview_LinearGradientCircle$1, BorderKt$Border_Preview_LinearGradientSquare$1, BorderKt$Border_Preview_RadialGradient$1, BorderKt$Border_Preview_RadialGradientCircle$1, BorderKt$Border_Preview_RadialGradientSquare$1, BorderKt$Border_Preview_Solid$1, BorderKt$Border_Preview_SolidCircle$1, BorderKt$Border_Preview_SolidThin$1, OverlayKt$overlay$1, OverlayKt$overlay$1$1, OverlayKt$underlay$1, ShadowKt$Shadow_Preview_Circle$2, ShadowKt$Shadow_Preview_CircleAlpha$2, ShadowKt$Shadow_Preview_Gradient_CustomShape$2, ShadowKt$Shadow_Preview_Margin$2, ShadowKt$Shadow_Preview_Square$2, ShadowKt$Shadow_Preview_SquareAlpha$2, ShadowKt$shadow$1, SizeKt$Size_Preview$2, SizeKt$Size_Preview_FillFill$1, SizeKt$Size_Preview_FillFit$1, SizeKt$Size_Preview_FitFill$1, SizeKt$Size_Preview_FitFit$1, SizeKt$Size_Preview_FixedFixed$1, SizeKt$Size_Preview_HorizontalAlignment$2, SizeKt$Size_Preview_VerticalAlignment$2
- **com.revenuecat.purchases.ui.revenuecatui.components.pkg** (14): PackageComponentState, PackageComponentStateKt, PackageComponentViewKt, PackageComponentState$1, PackageComponentState$presentedPartial$2, PackageComponentState$visible$2, PackageComponentStateKt$rememberUpdatedPackageComponentState$1$1, PackageComponentStateKt$rememberUpdatedPackageComponentState$2$1, PackageComponentStateKt$rememberUpdatedPackageComponentState$3$1, PackageComponentStateKt$rememberUpdatedPackageComponentState$4$1, PackageComponentViewKt$PackageComponentView$2, PackageComponentViewKt$PackageComponentView$3$1, PackageComponentViewKt$PackageComponentView$4$1, PackageComponentViewKt$PackageComponentView$5
- **com.revenuecat.purchases.ui.revenuecatui.components.properties** (51): BackgroundStyle, BackgroundStyleKt, BackgroundStyles, BorderStyle, BorderStyleKt, BorderStyles, ColorStyle, ColorStyleKt, ColorStyles, DegreesProvider, FileTypefaceLoader, FontSpec, FontSpecKt, GradientBrush, LocalFileFont, LocalFileFontKt, LocalFileFontTypefaceLoader, RadialGradient, RelativeLinearGradient, ShadowStyle, ShadowStyleKt, ShadowStyles, BackgroundStyle$Color, BackgroundStyle$Image, BackgroundStyle$Video, BackgroundStyleKt$Background_Preview_ColorGradientLinear$1, BackgroundStyleKt$Background_Preview_ColorGradientRadial$1, BackgroundStyleKt$Background_Preview_ColorHex$1, BackgroundStyleKt$rememberAsyncImagePainter$1$1, BackgroundStyles$Color, BackgroundStyles$Image, BackgroundStyles$Video, ColorStyle$Gradient, ColorStyle$Solid, ColorStyleKt$LinearGradient_Preview_Rectangle$1, ColorStyleKt$LinearGradient_Preview_Rectangle_OrangeCyan$1, ColorStyleKt$LinearGradient_Preview_Rectangle_RedBlue$1, ColorStyleKt$LinearGradient_Preview_Rectangle_Template014Button$1, ColorStyleKt$LinearGradient_Preview_Square$1, ColorStyleKt$LinearGradient_Preview_Square_BluePink$1, ColorStyleKt$LinearGradient_Preview_SquaresDegrees$2, ColorStyleKt$RadialGradient_Preview$2, FontSpec$Asset, FontSpec$Downloaded, FontSpec$Generic, FontSpec$Generic$Monospace, FontSpec$Generic$SansSerif, FontSpec$Generic$Serif, FontSpec$Google, FontSpec$Resource, FontSpec$System
- **com.revenuecat.purchases.ui.revenuecatui.components.stack** (145): BadgeAlignmentProvider, DistributionProvider, HorizontalStackKt, HorizontalStackScope, HorizontalStackScopeImpl, StackComponentState, StackComponentStateKt, StackComponentViewKt, VerticalStackKt, VerticalStackScope, VerticalStackScopeImpl, ComposableSingletons$HorizontalStackKt, ComposableSingletons$HorizontalStackKt$lambda-1$1, ComposableSingletons$VerticalStackKt, ComposableSingletons$VerticalStackKt$lambda-1$1, DistributionProvider$values$1, HorizontalStackKt$HorizontalStack$1$edgeSpacerIfNeeded$1, HorizontalStackKt$HorizontalStack$1$fillSpaceSpacer$1, HorizontalStackKt$HorizontalStack$2, HorizontalStackScopeImpl$items$2, StackComponentState$1, StackComponentState$2, StackComponentState$background$2, StackComponentState$badge$2, StackComponentState$border$2, StackComponentState$dimension$2, StackComponentState$margin$2, StackComponentState$padding$2, StackComponentState$presentedPartial$2, StackComponentState$presentedPartial$2$1, StackComponentState$scrollOrientation$2, StackComponentState$shadow$2, StackComponentState$shape$2, StackComponentState$size$2, StackComponentState$spacing$2, StackComponentState$visible$2, StackComponentStateKt$rememberUpdatedStackComponentState$1$1, StackComponentStateKt$rememberUpdatedStackComponentState$2$1, StackComponentStateKt$rememberUpdatedStackComponentState$3$1, StackComponentStateKt$rememberUpdatedStackComponentState$4$1, StackComponentStateKt$rememberUpdatedStackComponentState$5$1, StackComponentViewKt$MainStackComponent$1, StackComponentViewKt$MainStackComponent$1$1$1, StackComponentViewKt$MainStackComponent$1$2$1, StackComponentViewKt$MainStackComponent$2$1$1, StackComponentViewKt$MainStackComponent$2$2$1, StackComponentViewKt$MainStackComponent$3$1, StackComponentViewKt$MainStackComponent$4$1, StackComponentViewKt$MainStackComponent$5$1, StackComponentViewKt$MainStackComponent$5$2, StackComponentViewKt$MainStackComponent$6$1, StackComponentViewKt$MainStackComponent$7, StackComponentViewKt$MainStackComponent$borderModifier$1$1, StackComponentViewKt$MainStackComponent$composeShape$2$1, StackComponentViewKt$MainStackComponent$outerShapeModifier$1$1, StackComponentViewKt$MainStackComponent$outerShapeModifier$1$2, StackComponentViewKt$MainStackComponent$stack$1, StackComponentViewKt$MainStackComponent$stack$1$1, StackComponentViewKt$MainStackComponent$stack$1$2$1, StackComponentViewKt$MainStackComponent$stack$1$3$1, StackComponentViewKt$MainStackComponent$stack$1$3$1$1, StackComponentViewKt$MainStackComponent$stack$1$3$1$1$1$1, StackComponentViewKt$MainStackComponent$stack$1$3$1$1$2$1, StackComponentViewKt$MainStackComponent$stack$1$4, StackComponentViewKt$MainStackComponent$stack$1$5$1, StackComponentViewKt$MainStackComponent$stack$1$6$1, StackComponentViewKt$MainStackComponent$stack$1$6$1$1, StackComponentViewKt$MainStackComponent$stack$1$6$1$1$1$1, StackComponentViewKt$MainStackComponent$stack$1$6$1$1$2$1, StackComponentViewKt$MainStackComponent$stack$1$7, StackComponentViewKt$MainStackComponent$stack$1$8$1$1$1, StackComponentViewKt$MainStackComponent$stack$1$8$1$2$1, StackComponentViewKt$OverlaidBadge$1$1, StackComponentViewKt$OverlaidBadge$1$1$1, StackComponentViewKt$OverlaidBadge$2, StackComponentViewKt$OverlaidBadge$3, StackComponentViewKt$StackComponentView$2, StackComponentViewKt$StackComponentView$3, StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$1$1, StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$2, StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$1, StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$2, StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$3, StackComponentViewKt$StackComponentView_Preview_ContentAlpha$1, StackComponentViewKt$StackComponentView_Preview_ContentAlpha$2, StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$1, StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$2, StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$1, StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$2, StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$1, StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$2, StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$1, StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$2, StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$1, StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$2, StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$1$1, StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$2, StackComponentViewKt$StackComponentView_Preview_Horizontal$1$1, StackComponentViewKt$StackComponentView_Preview_Horizontal$2, StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$1, StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$2, StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$1$1, StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$2, StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$1$1, StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$2, StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$1, StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$2, StackComponentViewKt$StackComponentView_Preview_Nested_Badge$1$1, StackComponentViewKt$StackComponentView_Preview_Nested_Badge$2, StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$1$1, StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$2, StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$1$1, StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$2, StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$1$1, StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$2, StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$1$1, StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$2, StackComponentViewKt$StackComponentView_Preview_Vertical$1$1, StackComponentViewKt$StackComponentView_Preview_Vertical$2, StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$1, StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$2, StackComponentViewKt$StackComponentView_Preview_VerticalDivider$1$1, StackComponentViewKt$StackComponentView_Preview_VerticalDivider$2, StackComponentViewKt$StackComponentView_Preview_ZLayer$1$1, StackComponentViewKt$StackComponentView_Preview_ZLayer$2, StackComponentViewKt$StackWithLongEdgeToEdgeBadge$1$1, StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1, StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$1, StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1, StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$1, StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$2, StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$3, StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$badgeMeasurable$1, StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$stackMeasurable$1, StackComponentViewKt$StackWithLongEdgeToEdgeBadge$3, StackComponentViewKt$StackWithLongEdgeToEdgeBadge$composeShape$2$1, StackComponentViewKt$StackWithOverlaidBadge$2, StackComponentViewKt$StackWithShortEdgeToEdgeBadge$1, StackComponentViewKt$StackWithShortEdgeToEdgeBadge$2, StackComponentViewKt$headerOrInsetsTopPadding$1, StackComponentViewKt$headerOrInsetsTopPadding$1$1, VerticalStackKt$VerticalStack$1$edgeSpacerIfNeeded$1, VerticalStackKt$VerticalStack$1$fillSpaceSpacer$1, VerticalStackKt$VerticalStack$2, VerticalStackScopeImpl$items$2
- **com.revenuecat.purchases.ui.revenuecatui.components.state** (5): PackageAwareDelegate, PackageContext, PackageAwareDelegate$isSelected$2, PackageAwareDelegate$offerEligibility$2, PackageContext$DefaultImpls
- **com.revenuecat.purchases.ui.revenuecatui.components.stickyfooter** (2): StickyFooterComponentViewKt, StickyFooterComponentViewKt$StickyFooterComponentView$2
- **com.revenuecat.purchases.ui.revenuecatui.components.style** (76): BadgeStyle, BadgeStyleKt, ButtonComponentStyle, CarouselComponentStyle, ComponentStyle, CountdownComponentStyle, HeaderComponentStyle, IconComponentStyle, IconComponentStyleKt, ImageComponentStyle, PackageComponentStyle, StackComponentStyle, StickyFooterComponentStyle, StyleFactory, TabControlButtonComponentStyle, TabControlStyle, TabControlToggleComponentStyle, TabsComponentStyle, TextComponentStyle, TimelineComponentStyle, VideoComponentStyle, WebViewComponentStyle, ButtonComponentStyle$Action, ButtonComponentStyle$Action$CloseWorkflow, ButtonComponentStyle$Action$CustomWebCheckout, ButtonComponentStyle$Action$DefaultImpls, ButtonComponentStyle$Action$NavigateBack, ButtonComponentStyle$Action$NavigateTo, ButtonComponentStyle$Action$NavigateTo$Destination, ButtonComponentStyle$Action$NavigateTo$Destination$CustomerCenter, ButtonComponentStyle$Action$NavigateTo$Destination$Sheet, ButtonComponentStyle$Action$NavigateTo$Destination$Url, ButtonComponentStyle$Action$NoOp, ButtonComponentStyle$Action$PurchasePackage, ButtonComponentStyle$Action$RestorePurchases, ButtonComponentStyle$Action$WebCheckout, ButtonComponentStyle$Action$WebProductSelection, ButtonComponentStyle$Action$WorkflowTrigger, CarouselComponentStyle$IndicatorStyles, CarouselComponentStyle$PageControlStyles, IconComponentStyle$Background, StyleFactory$Companion, StyleFactory$StyleFactoryScope, StyleFactory$StyleFactoryScope$WindowInsetsState, StyleFactory$StyleFactoryScope$WithCount, StyleFactory$StyleResult, StyleFactory$createCarouselComponentStyle$1, StyleFactory$createCountdownComponentStyle$1, StyleFactory$createHeaderComponentStyle$1, StyleFactory$createIconComponentStyle$1, StyleFactory$createImageComponentStyle$1, StyleFactory$createPackageComponentStyle$1$1, StyleFactory$createPackageComponentStyle$1$1$1, StyleFactory$createPackageComponentStyle$1$presentedOverridesResult$1, StyleFactory$createStackComponentStyle$1, StyleFactory$createStackComponentStyle$1$1, StyleFactory$createStackComponentStyle$6, StyleFactory$createStickyFooterComponentStyle$1, StyleFactory$createTabControlButtonComponentStyle$1, StyleFactory$createTabsComponentStyle$1, StyleFactory$createTabsComponentStyle$1$1$5, StyleFactory$createTabsComponentStyleTab$1, StyleFactory$createTabsComponentStyleTab$1$1, StyleFactory$createTabsComponentStyleTab$1$1$1, StyleFactory$createTabsComponentStyleTabControl$1, StyleFactory$createTabsComponentStyleTabs$1$1, StyleFactory$createTextComponentStyle$1, StyleFactory$createTimelineComponentItemStyle$1, StyleFactory$createTimelineComponentStyle$1, StyleFactory$createVideoComponentStyle$1, StyleFactory$createWebViewComponentStyle$1, TabControlStyle$Buttons, TabControlStyle$Toggle, TabsComponentStyle$Tab, TimelineComponentStyle$ConnectorStyle, TimelineComponentStyle$ItemStyle
- **com.revenuecat.purchases.ui.revenuecatui.components.tabs** (37): CheckedPreviewProvider, TabControlButtonViewKt, TabControlToggleViewKt, TabsComponentState, TabsComponentStateKt, TabsComponentViewKt, TabControlButtonViewKt$TabControlButtonView$2, TabControlButtonViewKt$TabControlButtonView$3$1, TabControlButtonViewKt$TabControlButtonView$4, TabControlToggleViewKt$TabControlToggleView$2$1, TabControlToggleViewKt$TabControlToggleView$3, TabControlToggleViewKt$TabControlToggleView$checked$2$1, TabControlToggleViewKt$TabControlToggleView_Gradient_Preview$1, TabControlToggleViewKt$TabControlToggleView_Preview$1, TabsComponentState$1, TabsComponentState$background$2, TabsComponentState$border$2, TabsComponentState$margin$2, TabsComponentState$offerEligibility$2, TabsComponentState$padding$2, TabsComponentState$presentedPartial$2, TabsComponentState$shadow$2, TabsComponentState$shape$2, TabsComponentState$size$2, TabsComponentState$visible$2, TabsComponentStateKt$rememberUpdatedTabsComponentState$1$1, TabsComponentStateKt$rememberUpdatedTabsComponentState$2$1, TabsComponentViewKt$TabsComponentView$2$1, TabsComponentViewKt$TabsComponentView$3, TabsComponentViewKt$TabsComponentView$4$1, TabsComponentViewKt$TabsComponentView$5$1, TabsComponentViewKt$TabsComponentView$6$1, TabsComponentViewKt$TabsComponentView$7, TabsComponentViewKt$TabsComponentView$8, TabsComponentViewKt$TabsComponentView$9, TabsComponentViewKt$TabsComponentView_Preview$1, TabsComponentViewKt$TabsComponentView_Preview$2
- **com.revenuecat.purchases.ui.revenuecatui.components.text** (49): TextComponentState, TextComponentStateKt, TextComponentViewKt, ComposableSingletons$TextComponentViewKt, ComposableSingletons$TextComponentViewKt$lambda-1$1, ComposableSingletons$TextComponentViewKt$lambda-2$1, TextComponentState$1, TextComponentState$2, TextComponentState$applicablePackage$2, TextComponentState$backgroundColor$2, TextComponentState$color$2, TextComponentState$fontFamily$2, TextComponentState$fontSize$2, TextComponentState$fontSpec$2, TextComponentState$fontWeight$2, TextComponentState$horizontalAlignment$2, TextComponentState$localeId$2, TextComponentState$localizedVariableKeys$2, TextComponentState$margin$2, TextComponentState$padding$2, TextComponentState$presentedPartial$2, TextComponentState$presentedPartial$2$1, TextComponentState$size$2, TextComponentState$subscriptionOption$2, TextComponentState$text$2, TextComponentState$textAlign$2, TextComponentState$visible$2, TextComponentStateKt$rememberUpdatedTextComponentState$1$1, TextComponentStateKt$rememberUpdatedTextComponentState$2$1, TextComponentStateKt$rememberUpdatedTextComponentState$3$1, TextComponentStateKt$rememberUpdatedTextComponentState$4$1, TextComponentStateKt$rememberUpdatedTextComponentState$5$1, TextComponentStateKt$rememberUpdatedTextComponentState$6$1, TextComponentViewKt$TextComponentView$2, TextComponentViewKt$TextComponentView$2$1, TextComponentViewKt$TextComponentView$3, TextComponentViewKt$TextComponentView$trackingUriHandler$1$1, TextComponentViewKt$TextComponentView_Preview_Customizations$1, TextComponentViewKt$TextComponentView_Preview_Default$1, TextComponentViewKt$TextComponentView_Preview_FontSize$1, TextComponentViewKt$TextComponentView_Preview_HeadingXlExtraBold$1, TextComponentViewKt$TextComponentView_Preview_HorizontalAlignment$1, TextComponentViewKt$TextComponentView_Preview_LinearGradient$1, TextComponentViewKt$TextComponentView_Preview_Markdown$1, TextComponentViewKt$TextComponentView_Preview_MonospaceFont$1, TextComponentViewKt$TextComponentView_Preview_RadialGradient$1, TextComponentViewKt$TextComponentView_Preview_SansSerifFont$1, TextComponentViewKt$TextComponentView_Preview_SerifFont$1, TextComponentViewKt$rememberProcessedText$processedText$2$1
- **com.revenuecat.purchases.ui.revenuecatui.components.timeline** (54): SizeConstraintParameterProvider, SizeParameterProvider, TimelineComponentState, TimelineComponentStateKt, TimelineComponentViewKt, ComposableSingletons$TimelineComponentViewKt, ComposableSingletons$TimelineComponentViewKt$lambda-1$1, ComposableSingletons$TimelineComponentViewKt$lambda-2$1, ComposableSingletons$TimelineComponentViewKt$lambda-3$1, TimelineComponentState$1, TimelineComponentState$ItemState, TimelineComponentState$ItemState$1, TimelineComponentState$ItemState$connector$2, TimelineComponentState$ItemState$description$2, TimelineComponentState$ItemState$icon$2, TimelineComponentState$ItemState$presentedPartial$2, TimelineComponentState$ItemState$title$2, TimelineComponentState$ItemState$visible$2, TimelineComponentState$columnGutter$2, TimelineComponentState$iconAlignment$2, TimelineComponentState$itemSpacing$2, TimelineComponentState$items$2, TimelineComponentState$margin$2, TimelineComponentState$padding$2, TimelineComponentState$presentedPartial$2, TimelineComponentState$size$2, TimelineComponentState$textSpacing$2, TimelineComponentState$visible$2, TimelineComponentStateKt$rememberUpdatedTimelineComponentState$1$1, TimelineComponentStateKt$rememberUpdatedTimelineComponentState$2$1, TimelineComponentStateKt$rememberUpdatedTimelineComponentState$3$1, TimelineComponentStateKt$rememberUpdatedTimelineComponentState$4$1, TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$1, TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$1$1, TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$2, TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$2$1, TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$3, TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$4, TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$5, TimelineComponentViewKt$TimelineComponentView$1, TimelineComponentViewKt$TimelineComponentView$2$1$1, TimelineComponentViewKt$TimelineComponentView$2$2$1, TimelineComponentViewKt$TimelineComponentView$2$4$1, TimelineComponentViewKt$TimelineComponentView$2$5$1$1, TimelineComponentViewKt$TimelineComponentView$2$6$1$1, TimelineComponentViewKt$TimelineComponentView$2$biggestIconWidth$2$1, TimelineComponentViewKt$TimelineComponentView$3, TimelineComponentViewKt$TimelineComponentView_Align_TitleAndDescription_Preview$1, TimelineComponentViewKt$TimelineComponentView_Align_Title_Preview$1, TimelineComponentViewKt$TimelineComponentView_Connector_Margin_Preview$1, TimelineComponentViewKt$TimelineComponentView_Size_Preview$1, TimelineComponentViewKt$TimelineComponentView_Size_Preview$2, TimelineComponentViewKt$TimelineComponentView_TextSize_Preview$1, TimelineComponentViewKt$TimelineComponentView_TextSize_Preview$2
- **com.revenuecat.purchases.ui.revenuecatui.components.video** (80): MediaPlayerThreadOwner, TextureVideoView, VideoComponentState, VideoComponentStateKt, VideoComponentViewKt, VideoPlaybackState, VideoViewKt, a, b, c, d, e, f, MediaPlayerThreadOwner$1, MediaPlayerThreadOwner$Companion, MediaPlayerThreadOwner$PendingPlaybackState, MediaPlayerThreadOwner$PlaybackSnapshot, MediaPlayerThreadOwner$pause$1, MediaPlayerThreadOwner$positionTicker$1, MediaPlayerThreadOwner$prepare$1, MediaPlayerThreadOwner$safely$1, MediaPlayerThreadOwner$seekTo$1, MediaPlayerThreadOwner$setLooping$1, MediaPlayerThreadOwner$setSurface$1, MediaPlayerThreadOwner$start$1, TextureVideoView$1, TextureVideoView$PlaybackState, TextureVideoView$ScaleType, TextureVideoView$prepareIfNeeded$1, TextureVideoView$prepareIfNeeded$2, VideoComponentState$1, VideoComponentState$aspectRatio$2, VideoComponentState$border$2, VideoComponentState$contentScale$2, VideoComponentState$fallbackAspectRatio$2, VideoComponentState$fallbackImageUrls$2, VideoComponentState$fallbackUrls$2, VideoComponentState$imageAspectRatio$2, VideoComponentState$margin$2, VideoComponentState$marginAdjustedAspectRatio$2, VideoComponentState$overlay$2, VideoComponentState$padding$2, VideoComponentState$presentedPartial$2, VideoComponentState$shadow$2, VideoComponentState$shape$2, VideoComponentState$size$2, VideoComponentState$sizePlusMargin$2, VideoComponentState$themeVideoUrls$2, VideoComponentState$videoAspectRatio$2, VideoComponentState$videoUrls$2, VideoComponentState$visible$2, VideoComponentStateKt$rememberUpdatedVideoComponentState$1$1, VideoComponentStateKt$rememberUpdatedVideoComponentState$2$1, VideoComponentStateKt$rememberUpdatedVideoComponentState$3$1, VideoComponentStateKt$rememberUpdatedVideoComponentState$4$1, VideoComponentStateKt$rememberUpdatedVideoComponentState$5$1, VideoComponentViewKt$VideoComponentView$1, VideoComponentViewKt$VideoComponentView$2$1, VideoComponentViewKt$VideoComponentView$3$1, VideoComponentViewKt$VideoComponentView$4$1, VideoComponentViewKt$VideoComponentView$5$1, VideoComponentViewKt$VideoComponentView$5$2, VideoComponentViewKt$VideoComponentView$5$3$1, VideoComponentViewKt$VideoComponentView$6, VideoComponentViewKt$VideoComponentView$composeShape$2$1, VideoComponentViewKt$cacheVideo$1, VideoComponentViewKt$rememberVideoContentState$1$1, VideoComponentViewKt$rememberVideoContentState$1$1$1, VideoComponentViewKt$rememberVideoContentState$1$1$3$1, VideoComponentViewKt$rememberVideoContentState$videoUrl$1$1, VideoPlaybackState$Creator, VideoViewKt$Video$1$1, VideoViewKt$Video$2$1, VideoViewKt$Video$2$1$invoke$$inlined$onDispose$1, VideoViewKt$Video$3$1$1, VideoViewKt$Video$3$2$1, VideoViewKt$Video$3$3$1, VideoViewKt$Video$4, VideoViewKt$Video$savedState$1, VideoViewKt$VideoView$1
- **com.revenuecat.purchases.ui.revenuecatui.components.webview** (69): ConfiguredPaywallWebView, PaywallWebView, PaywallWebViewClient, PaywallWebViewKt, PaywallWebViewPrewarmer, PaywallWebViewStartUp, WebViewBridgeHolder, WebViewComponentState, WebViewComponentStateKt, WebViewComponentViewKt, WebViewEnvelope, WebViewGestureOwnershipProbeKt, WebViewIdentity, WebViewJavaScriptBridge, WebViewMessageType, WebViewOriginsKt, WebViewUrlResolver, a, PaywallWebView$canScrollHorizontallyReference$1, PaywallWebView$canScrollVerticallyReference$1, PaywallWebViewPrewarmer$Companion, PaywallWebViewPrewarmer$InFlightWarm, PaywallWebViewPrewarmer$begin$view$1, PaywallWebViewPrewarmer$begin$view$2, PaywallWebViewPrewarmer$startAvailable$1, PaywallWebViewPrewarmer$trimCallbacks$1, PaywallWebViewStartUp$requestStartUp$1, WebViewComponentState$1, WebViewComponentState$2, WebViewComponentState$presentedPartial$2, WebViewComponentState$presentedPartial$2$1, WebViewComponentState$visible$2, WebViewComponentStateKt$rememberUpdatedWebViewComponentState$1$1, WebViewComponentStateKt$rememberUpdatedWebViewComponentState$2$1, WebViewComponentStateKt$rememberUpdatedWebViewComponentState$3$1, WebViewComponentStateKt$rememberUpdatedWebViewComponentState$4$1, WebViewComponentStateKt$rememberUpdatedWebViewComponentState$5$1, WebViewComponentViewKt$WebViewComponentView$1, WebViewComponentViewKt$WebViewComponentView$2$1, WebViewComponentViewKt$WebViewComponentView$3, WebViewComponentViewKt$WebViewComponentView$4, WebViewComponentViewKt$WebViewComponentView$5$1, WebViewComponentViewKt$WebViewComponentView$6$1, WebViewComponentViewKt$WebViewComponentView$7$1, WebViewComponentViewKt$WebViewComponentView$7$1$configured$1, WebViewComponentViewKt$WebViewComponentView$7$1$onContentResize$1, WebViewComponentViewKt$WebViewComponentView$7$1$onDocumentReset$1, WebViewComponentViewKt$WebViewComponentView$7$1$onLoadFailed$1, WebViewComponentViewKt$WebViewComponentView$8$1, WebViewComponentViewKt$WebViewComponentView$9, WebViewComponentViewKt$configure$1, WebViewComponentViewKt$createPaywallWebView$1, WebViewComponentViewKt$createPaywallWebView$2, WebViewComponentViewKt$createPaywallWebView$3, WebViewComponentViewKt$createPaywallWebView$4$1, WebViewComponentViewKt$createPaywallWebView$4$2, WebViewComponentViewKt$createPaywallWebView$4$bridge$1, WebViewComponentViewKt$createWarmingWebView$1$1, WebViewEnvelope$$serializer, WebViewEnvelope$Companion, WebViewEnvelope$Companion$json$1, WebViewEnvelope$Kind, WebViewEnvelope$Kind$Companion, WebViewEnvelope$Kind$Companion$1, WebViewJavaScriptBridge$1, WebViewJavaScriptBridge$2, WebViewJavaScriptBridge$3, WebViewJavaScriptBridge$Companion, WebViewJavaScriptBridge$webMessageListener$1$1
- **com.revenuecat.purchases.ui.revenuecatui.composables** (185): AdaptiveComposableKt, AppIconKt, AutoResizedTextKt, BackgroundUIConstants, CloseButtonKt, ColorSchemeKeyTokens, ConsistentPackageContentViewKt, DialogSizingConstants, DisableTouchesComposableKt, ErrorDialogKt, Fade, FooterConstants, FooterKt, IconImageKt, ImageSource, InsetSpacersKt, IntroEligibilityStateViewKt, MarkdownKt, OfferDetailsKt, OfferEligibility, PaywallBackgroundKt, PaywallIconKt, PaywallIconName, Placeholder, PlaceholderDefaults, PlaceholderElement, PlaceholderHighlight, PlaceholderKt, PlaceholderNode, PurchaseButtonKt, RemoteImageKt, RevenueCatDialogScaffoldKt, ShapeKeyTokens, SimpleBottomSheetScaffoldKt, SimpleSheetState, SwitchColors, SwitchDefaults, SwitchKt, SwitchTokens, ThumbElement, ThumbNode, TierSwitcherKt, TierSwitcherUIConstants, AdaptiveComposableKt$AdaptiveComposable$1$1, AdaptiveComposableKt$AdaptiveComposable$2$1$1$1$1, AdaptiveComposableKt$AdaptiveComposable$2$1$1$1$1$1, AdaptiveComposableKt$AdaptiveComposable$2$selectedIndex$2$1, AdaptiveComposableKt$AdaptiveComposable$3, AppIconKt$AppIcon$1, AutoResizedTextKt$AutoResizedText$1$1, AutoResizedTextKt$AutoResizedText$2$1, AutoResizedTextKt$AutoResizedText$3, CloseButtonKt$CloseButton$1$1, CloseButtonKt$CloseButton$2, ComposableSingletons$ErrorDialogKt, ComposableSingletons$ErrorDialogKt$lambda-1$1, ComposableSingletons$ErrorDialogKt$lambda-2$1, ComposableSingletons$SimpleBottomSheetScaffoldKt, ComposableSingletons$SimpleBottomSheetScaffoldKt$lambda-1$1, ComposableSingletons$SimpleBottomSheetScaffoldKt$lambda-2$1, ComposableSingletons$SimpleBottomSheetScaffoldKt$lambda-3$1, ConsistentPackageContentViewKt$ConsistentPackageContentView$1, ConsistentPackageContentViewKt$ConsistentPackageContentView$3, DisableTouchesComposableKt$DisableTouchesComposable$1$1, DisableTouchesComposableKt$DisableTouchesComposable$1$1$1, DisableTouchesComposableKt$DisableTouchesComposable$2, ErrorDialogKt$ErrorDialog$1, ErrorDialogKt$ErrorDialog$2, ErrorDialogKt$ErrorDialog$3, FooterKt$Button$1$1$1, FooterKt$Button$1$2$1, FooterKt$Button$1$3, FooterKt$Button$1$3$1, FooterKt$Button$1$3$2$1, FooterKt$Button$1$3$3$1, FooterKt$Button$2, FooterKt$Footer$2, FooterKt$Footer$3$1$1, FooterKt$Footer$3$2$1, FooterKt$Footer$3$3$1$1, FooterKt$Footer$3$4$1$1, FooterKt$Footer$4, FooterKt$FooterPreview$1, FooterKt$Separator$2, FooterKt$openURL$1, IconImageKt$IconImage$2, IconImageKt$IconImagePreview$1, ImageSource$Local, ImageSource$Remote, InsetSpacersKt$StatusBarSpacer$1, InsetSpacersKt$SystemBarsSpacer$1, IntroEligibilityStateViewKt$IntroEligibilityPreviewBothTextsEligibleMultipleOffers$1, IntroEligibilityStateViewKt$IntroEligibilityPreviewBothTextsEligibleSingleOffer$1, IntroEligibilityStateViewKt$IntroEligibilityPreviewBothTextsIneligible$1, IntroEligibilityStateViewKt$IntroEligibilityPreviewNoOffer$1, IntroEligibilityStateViewKt$IntroEligibilityStateView$1, IntroEligibilityStateViewKt$IntroEligibilityStateView$2, MarkdownKt$MDBlockChildren$1, MarkdownKt$MDBlockQuote$1$1, MarkdownKt$MDBlockQuote$3, MarkdownKt$MDBulletList$1, MarkdownKt$MDBulletList$2, MarkdownKt$MDDocument$1, MarkdownKt$MDFencedCodeBlock$2, MarkdownKt$MDHeading$2, MarkdownKt$MDHeading$overriddenStyle$1, MarkdownKt$MDListItems$2, MarkdownKt$MDOrderedList$1, MarkdownKt$MDOrderedList$2, MarkdownKt$MDParagraph$2, MarkdownKt$Markdown$2, MarkdownKt$MarkdownText$1, MarkdownKt$MarkdownText$2, OfferDetailsKt$OfferDetails$1, OfferDetailsKt$OfferDetails$3, OfferEligibility$Ineligible, OfferEligibility$IntroOfferMultiple, OfferEligibility$IntroOfferSingle, OfferEligibility$PromoOfferIneligible, OfferEligibility$PromoOfferMultiple, OfferEligibility$PromoOfferSingle, PaywallBackgroundKt$PaywallBackground$1, PaywallBackgroundKt$PaywallBackground$modifier$1, PaywallIconKt$PaywallIcon$1, PaywallIconKt$PaywallIconPreview$1$1, PaywallIconKt$PaywallIconPreview$1$1$1, PaywallIconKt$PaywallIconPreview$2, PaywallIconName$Companion, Placeholder$1, Placeholder$2, Placeholder$startAnimation$1, Placeholder$stopAnimation$1, PlaceholderDefaults$fadeAnimationSpec$2, PlaceholderKt$placeholder$1, PlaceholderKt$placeholder$2, PlaceholderKt$rememberPlaceholder$1, PlaceholderKt$rememberPlaceholder$2, PlaceholderKt$rememberPlaceholder$3$1, PurchaseButtonKt$LoadingSpinner$1, PurchaseButtonKt$LoadingSpinner$2, PurchaseButtonKt$PurchaseButton$1, PurchaseButtonKt$PurchaseButton$2, PurchaseButtonKt$PurchaseButton$3$1$1, PurchaseButtonKt$PurchaseButton$3$2$1, PurchaseButtonKt$PurchaseButton$3$3, PurchaseButtonKt$PurchaseButton$3$3$1, PurchaseButtonKt$PurchaseButton$3$3$2$1, PurchaseButtonKt$PurchaseButton$4, PurchaseButtonKt$PurchaseButtonPreview$1, RemoteImageKt$AsyncImage$1$1, RemoteImageKt$AsyncImage$2, RemoteImageKt$Image$1, RemoteImageKt$Image$2$1, RemoteImageKt$Image$3, RemoteImageKt$Image$placeholder$1$1, RemoteImageKt$ImageForPreviews$1, RemoteImageKt$LocalImage$1, RemoteImageKt$RemoteImage$2, RevenueCatDialogScaffoldKt$RevenueCatDialogScaffold$1, RevenueCatDialogScaffoldKt$RevenueCatDialogScaffold$1$1, RevenueCatDialogScaffoldKt$RevenueCatDialogScaffold$1$1$1$1, RevenueCatDialogScaffoldKt$RevenueCatDialogScaffold$2, SimpleBottomSheetScaffoldKt$Scrim$1$1, SimpleBottomSheetScaffoldKt$Scrim$1$1$2, SimpleBottomSheetScaffoldKt$Scrim$2, SimpleBottomSheetScaffoldKt$SimpleBottomSheetScaffold$1$1$1, SimpleBottomSheetScaffoldKt$SimpleBottomSheetScaffold$1$2, SimpleBottomSheetScaffoldKt$SimpleBottomSheetScaffold$1$3, SimpleBottomSheetScaffoldKt$SimpleBottomSheetScaffold$1$4, SimpleBottomSheetScaffoldKt$SimpleBottomSheetScaffold$1$5, SimpleBottomSheetScaffoldKt$SimpleBottomSheetScaffold$1$5$1$1, SimpleBottomSheetScaffoldKt$SimpleBottomSheetScaffold$2, SimpleBottomSheetScaffoldKt$SimpleBottomSheetScaffold_Preview$1, SwitchKt$Switch$1, SwitchKt$SwitchImpl$2, ThumbNode$measure$1, ThumbNode$measure$2, ThumbNode$measure$3, ThumbNode$onAttach$1, ThumbNode$onAttach$1$1, TierSwitcherKt$SelectedTierView$2, TierSwitcherKt$TierSwitcher$1$1, TierSwitcherKt$TierSwitcher$2$1$1, TierSwitcherKt$TierSwitcher$2$2$1$2$1, TierSwitcherKt$TierSwitcher$3
- **com.revenuecat.purchases.ui.revenuecatui.customercenter** (74): CustomerCenterActivity, CustomerCenterConstants, CustomerCenterKt, CustomerCenterOptions, CustomerCenterScaffoldConfig, CustomerCenterUIConstants, InternalCustomerCenterKt, ScaffoldConfigData, ScreenOfferingExtensionsKt, ShowCustomerCenter, a, CustomerCenterActivity$Companion, CustomerCenterActivity$onCreate$1, CustomerCenterActivity$onCreate$1$1, CustomerCenterActivity$onCreate$1$1$1$1, CustomerCenterConstants$Card, CustomerCenterConstants$Layout, CustomerCenterConstants$Management, CustomerCenterKt$CustomerCenter$1, CustomerCenterKt$CustomerCenter$2, CustomerCenterOptions$Builder, InternalCustomerCenterKt$CustomerCenterErrorPreview$1, InternalCustomerCenterKt$CustomerCenterErrorPreview$2, InternalCustomerCenterKt$CustomerCenterLoaded$1$1, InternalCustomerCenterKt$CustomerCenterLoaded$2$1$1, InternalCustomerCenterKt$CustomerCenterLoaded$3, InternalCustomerCenterKt$CustomerCenterLoadedPreview$2, InternalCustomerCenterKt$CustomerCenterLoadedPreview$3, InternalCustomerCenterKt$CustomerCenterLoadingPreview$1, InternalCustomerCenterKt$CustomerCenterLoadingPreview$2, InternalCustomerCenterKt$CustomerCenterMultiplePurchasesPreview$3, InternalCustomerCenterKt$CustomerCenterMultiplePurchasesPreview$4, InternalCustomerCenterKt$CustomerCenterNavHost$1$1, InternalCustomerCenterKt$CustomerCenterNavHost$2, InternalCustomerCenterKt$CustomerCenterNavHost$2$1$1, InternalCustomerCenterKt$CustomerCenterNavHost$2$2$1, InternalCustomerCenterKt$CustomerCenterNavHost$3$1, InternalCustomerCenterKt$CustomerCenterNavHost$4$1, InternalCustomerCenterKt$CustomerCenterNavHost$5$1$1, InternalCustomerCenterKt$CustomerCenterNavHost$6, InternalCustomerCenterKt$CustomerCenterNavigationIcon$1$1, InternalCustomerCenterKt$CustomerCenterNavigationIcon$2, InternalCustomerCenterKt$CustomerCenterNavigationIcon$3, InternalCustomerCenterKt$CustomerCenterNoActiveScreenPreview$1, InternalCustomerCenterKt$CustomerCenterNoActiveScreenPreview$2, InternalCustomerCenterKt$CustomerCenterScaffold$1, InternalCustomerCenterKt$CustomerCenterScaffold$2, InternalCustomerCenterKt$CustomerCenterScaffold$3, InternalCustomerCenterKt$CustomerCenterScaffold$4, InternalCustomerCenterKt$CustomerCenterTopBar$1, InternalCustomerCenterKt$CustomerCenterTopBar$2, InternalCustomerCenterKt$CustomerCenterTopBar$3, InternalCustomerCenterKt$CustomerCenterTopBar$4, InternalCustomerCenterKt$CustomerCenterTopBar$5, InternalCustomerCenterKt$InternalCustomerCenter$1$1, InternalCustomerCenterKt$InternalCustomerCenter$10, InternalCustomerCenterKt$InternalCustomerCenter$2$1, InternalCustomerCenterKt$InternalCustomerCenter$3$1, InternalCustomerCenterKt$InternalCustomerCenter$4$1, InternalCustomerCenterKt$InternalCustomerCenter$4$1$invoke$$inlined$onDispose$1, InternalCustomerCenterKt$InternalCustomerCenter$5$1, InternalCustomerCenterKt$InternalCustomerCenter$6$1$1, InternalCustomerCenterKt$InternalCustomerCenter$7$1, InternalCustomerCenterKt$InternalCustomerCenter$7$1$1, InternalCustomerCenterKt$InternalCustomerCenter$7$1$2, InternalCustomerCenterKt$InternalCustomerCenter$7$1$3, InternalCustomerCenterKt$InternalCustomerCenter$8, InternalCustomerCenterKt$InternalCustomerCenter$9, InternalCustomerCenterKt$InternalCustomerCenter$9$1, InternalCustomerCenterKt$MainScreenContent$1$1$1, InternalCustomerCenterKt$MainScreenContent$5, InternalCustomerCenterKt$createColorScheme$1$accentColor$1, InternalCustomerCenterKt$createColorScheme$1$backgroundColor$1, ScreenOfferingExtensionsKt$resolveOfferingSuspend$1
- **com.revenuecat.purchases.ui.revenuecatui.customercenter.actions** (15): CustomerCenterAction, CustomerCenterAction$ContactSupport, CustomerCenterAction$CustomActionSelected, CustomerCenterAction$DismissPromotionalOffer, CustomerCenterAction$DismissRestoreDialog, CustomerCenterAction$DismissSupportTicketSuccessSnackbar, CustomerCenterAction$NavigationButtonPressed, CustomerCenterAction$OpenURL, CustomerCenterAction$PathButtonPressed, CustomerCenterAction$PerformRestore, CustomerCenterAction$PurchasePromotionalOffer, CustomerCenterAction$SelectPurchase, CustomerCenterAction$ShowPaywall, CustomerCenterAction$ShowSupportTicketCreation, CustomerCenterAction$ShowVirtualCurrencyBalances
- **com.revenuecat.purchases.ui.revenuecatui.customercenter.composables** (17): SettingsButtonConfig, SettingsButtonKt, SettingsButtonStyle, SettingsButtonKt$ButtonContent$1, SettingsButtonKt$SettingsButton$1, SettingsButtonKt$SettingsButton$2, SettingsButtonKt$SettingsButton$3, SettingsButtonKt$SettingsButtonDisabled_Preview$1, SettingsButtonKt$SettingsButtonDisabled_Preview$2, SettingsButtonKt$SettingsButtonLoading_Preview$1, SettingsButtonKt$SettingsButtonLoading_Preview$2, SettingsButtonKt$SettingsButtonOutlinedLoading_Preview$1, SettingsButtonKt$SettingsButtonOutlinedLoading_Preview$2, SettingsButtonKt$SettingsButtonOutlined_Preview$1, SettingsButtonKt$SettingsButtonOutlined_Preview$2, SettingsButtonKt$SettingsButton_Preview$1, SettingsButtonKt$SettingsButton_Preview$2
- **com.revenuecat.purchases.ui.revenuecatui.customercenter.dialogs** (33): RestorePurchasesDialogKt, RestorePurchasesState, ComposableSingletons$RestorePurchasesDialogKt, ComposableSingletons$RestorePurchasesDialogKt$lambda-1$1, ComposableSingletons$RestorePurchasesDialogKt$lambda-2$1, RestorePurchasesDialogKt$PurchasesNotFoundDialog$1, RestorePurchasesDialogKt$PurchasesNotFoundDialog$1$1, RestorePurchasesDialogKt$PurchasesNotFoundDialog$2, RestorePurchasesDialogKt$PurchasesNotFoundDialog$2$1, RestorePurchasesDialogKt$PurchasesNotFoundDialog$3, RestorePurchasesDialogKt$PurchasesNotFoundDialog$4, RestorePurchasesDialogKt$PurchasesNotFoundDialog$5, RestorePurchasesDialogKt$PurchasesRecoveredDialog$1, RestorePurchasesDialogKt$PurchasesRecoveredDialog$1$1, RestorePurchasesDialogKt$PurchasesRecoveredDialog$2, RestorePurchasesDialogKt$PurchasesRecoveredDialog$3, RestorePurchasesDialogKt$PurchasesRecoveredDialog$4, RestorePurchasesDialogKt$RestorePurchasesDialog$2, RestorePurchasesDialogKt$RestorePurchasesDialogNotFoundPreview$1, RestorePurchasesDialogKt$RestorePurchasesDialogNotFoundPreview$2, RestorePurchasesDialogKt$RestorePurchasesDialogNotFoundPreview$3, RestorePurchasesDialogKt$RestorePurchasesDialogNotFoundPreview$4, RestorePurchasesDialogKt$RestorePurchasesDialogRecoveredPreview$1, RestorePurchasesDialogKt$RestorePurchasesDialogRecoveredPreview$2, RestorePurchasesDialogKt$RestorePurchasesDialogRecoveredPreview$3, RestorePurchasesDialogKt$RestorePurchasesDialogRecoveredPreview$4, RestorePurchasesDialogKt$RestorePurchasesDialogRestoringPreview$1, RestorePurchasesDialogKt$RestorePurchasesDialogRestoringPreview$2, RestorePurchasesDialogKt$RestorePurchasesDialogRestoringPreview$3, RestorePurchasesDialogKt$RestorePurchasesDialogRestoringPreview$4, RestorePurchasesDialogKt$RestoringDialog$1, RestorePurchasesDialogKt$RestoringDialog$2, RestorePurchasesDialogKt$RestoringDialog$3
- **com.revenuecat.purchases.ui.revenuecatui.customercenter.extensions** (2): SubscriptionOptionExtensionsKt, SubscriptionOptionExtensionsKt$replaceVariables$1
- **com.revenuecat.purchases.ui.revenuecatui.customercenter.navigation** (14): CustomerCenterAnimationType, CustomerCenterAnimations, CustomerCenterDestination, CustomerCenterNavigationState, CustomerCenterAnimations$getTransitionForNavigation$1, CustomerCenterAnimations$getTransitionForNavigation$2, CustomerCenterAnimations$getTransitionForNavigation$3, CustomerCenterAnimations$getTransitionForNavigation$4, CustomerCenterDestination$CreateSupportTicket, CustomerCenterDestination$FeedbackSurvey, CustomerCenterDestination$Main, CustomerCenterDestination$PromotionalOffer, CustomerCenterDestination$SelectedPurchaseDetail, CustomerCenterDestination$VirtualCurrencyBalances
- **com.revenuecat.purchases.ui.revenuecatui.customercenter.viewmodel** (35): CustomerCenterViewModel, CustomerCenterViewModelFactory, CustomerCenterViewModelImpl, TransactionDetails, VirtualCurrencyBalancesScreenViewModel, VirtualCurrencyBalancesScreenViewModelFactory, CustomerCenterViewModel$DefaultImpls, CustomerCenterViewModelImpl$Companion, CustomerCenterViewModelImpl$createPurchaseInformation$1, CustomerCenterViewModelImpl$findActiveTransactions$$inlined$sortedBy$1, CustomerCenterViewModelImpl$findTargetProduct$1, CustomerCenterViewModelImpl$getPromotionalSubscriptionOption$1, CustomerCenterViewModelImpl$handleSupportTicketSubmit$1, CustomerCenterViewModelImpl$launchRefreshIfPossible$1, CustomerCenterViewModelImpl$loadAndDisplayPromotionalOffer$1, CustomerCenterViewModelImpl$loadCustomerCenter$2, CustomerCenterViewModelImpl$loadPurchases$1, CustomerCenterViewModelImpl$onAcceptedPromotionalOffer$1, CustomerCenterViewModelImpl$pathButtonPressed$1$1, CustomerCenterViewModelImpl$pathButtonPressed$1$1$1$1, CustomerCenterViewModelImpl$pathButtonPressed$2, CustomerCenterViewModelImpl$restorePurchases$1, CustomerCenterViewModelImpl$shouldResumeRestorePurchases$1, CustomerCenterViewModelImpl$shouldResumeRestorePurchases$shouldResume$1$1, CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$1, CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$2, CustomerCenterViewModelImpl$showCreateSupportTicket$1$createSupportTicketDestination$3, CustomerCenterViewModelImpl$state$1, CustomerCenterViewModelImpl$tryFallbackToCurrentOffering$1, CustomerCenterViewModelImpl$tryFallbackToCurrentOffering$2, TransactionDetails$NonSubscription, TransactionDetails$Subscription, VirtualCurrencyBalancesScreenViewModel$Companion, VirtualCurrencyBalancesScreenViewModel$viewState$1, VirtualCurrencyBalancesScreenViewModel$viewState$1$invokeSuspend$$inlined$sortedByDescending$1
- **com.revenuecat.purchases.ui.revenuecatui.customercenter.views** (198): BadgeInfo, ButtonPosition, CreateSupportTicketViewKt, CustomerCenterErrorViewKt, CustomerCenterLoadingViewKt, DescriptionInputState, EmailInputState, FeedbackSurveyViewKt, LoadingViewConstants, ManageSubscriptionsButtonsViewKt, NoActiveUserManagementViewKt, PromotionalOfferScreenKt, PurchaseInformationCardViewKt, PurchaseInformationProvider, PurchaseStatus, PurchaseStatusBadgeKt, RelevantPurchasesListViewKt, SelectedPurchaseDetailViewKt, VirtualCurrenciesListViewKt, VirtualCurrencyBalancesScreenKt, VirtualCurrencyBalancesScreenViewState, ComposableSingletons$CreateSupportTicketViewKt, ComposableSingletons$CreateSupportTicketViewKt$lambda-1$1, ComposableSingletons$CustomerCenterErrorViewKt, ComposableSingletons$CustomerCenterErrorViewKt$lambda-1$1, ComposableSingletons$CustomerCenterLoadingViewKt, ComposableSingletons$CustomerCenterLoadingViewKt$lambda-1$1, ComposableSingletons$VirtualCurrencyBalancesScreenKt, ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-1$1, ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-2$1, ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-3$1, ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-3$1$invoke$$inlined$sortedByDescending$1, ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-4$1, ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-4$1$invoke$$inlined$sortedByDescending$1, ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-5$1, ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-6$1, CreateSupportTicketViewKt$CreateSupportTicketContent$2, CreateSupportTicketViewKt$CreateSupportTicketView$1$1$1, CreateSupportTicketViewKt$CreateSupportTicketView$1$2$1, CreateSupportTicketViewKt$CreateSupportTicketView$1$3$1, CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1, CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1$1, CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1$2, CreateSupportTicketViewKt$CreateSupportTicketView$1$5$1, CreateSupportTicketViewKt$CreateSupportTicketView$2, CreateSupportTicketViewKt$CreateSupportTicketView$description$2$1, CreateSupportTicketViewKt$CreateSupportTicketView$email$2$1, CreateSupportTicketViewKt$CreateSupportTicketView$emailDirty$2, CreateSupportTicketViewKt$CreateSupportTicketView$emailHasFocus$2, CreateSupportTicketViewKt$CreateSupportTicketView$hasError$2, CreateSupportTicketViewKt$CreateSupportTicketView$isSubmitting$2, CreateSupportTicketViewKt$CreateSupportTicketView_Preview$1, CreateSupportTicketViewKt$CreateSupportTicketView_Preview$2, CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$1, CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$2, CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$3, CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$1, CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$2, CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$1, CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$2, CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$3, CreateSupportTicketViewKt$DescriptionInputField$1$1, CreateSupportTicketViewKt$DescriptionInputField$2, CreateSupportTicketViewKt$DescriptionInputField$3, CreateSupportTicketViewKt$DescriptionInputField$4, CreateSupportTicketViewKt$EmailInputField$1, CreateSupportTicketViewKt$EmailInputField$2$1, CreateSupportTicketViewKt$EmailInputField$3$1, CreateSupportTicketViewKt$EmailInputField$4, CreateSupportTicketViewKt$EmailInputField$5, CreateSupportTicketViewKt$EmailInputField$6, CreateSupportTicketViewKt$ErrorSnackbar$1$1, CreateSupportTicketViewKt$ErrorSnackbar$2, CreateSupportTicketViewKt$SubmitTicketButton$1, CustomerCenterErrorViewKt$CustomerCenterErrorView$1, CustomerCenterErrorViewKt$CustomerCenterErrorViewPreview$1, CustomerCenterLoadingViewKt$CustomerCenterLoadingView$2, CustomerCenterLoadingViewKt$CustomerCenterLoadingViewPreview$1, CustomerCenterLoadingViewKt$LoadingButtonsPlaceholder$2, CustomerCenterLoadingViewKt$LoadingCardPlaceholder$1, CustomerCenterLoadingViewKt$LoadingCardPlaceholder$2, CustomerCenterLoadingViewKt$LoadingCardTitleRow$2, DescriptionInputState$1, FeedbackSurveyViewKt$FeedbackSurveyButtonsView$1$1$1$1, FeedbackSurveyViewKt$FeedbackSurveyButtonsView$1$1$2, FeedbackSurveyViewKt$FeedbackSurveyButtonsView$2, FeedbackSurveyViewKt$FeedbackSurveyPreview$2, FeedbackSurveyViewKt$FeedbackSurveyPreview$3, FeedbackSurveyViewKt$FeedbackSurveyView$1$1$1, FeedbackSurveyViewKt$FeedbackSurveyView$2, ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$1$1$1, ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$2$1, ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$3$1, ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$2, NoActiveUserManagementViewKt$ContentUnavailableView$1, NoActiveUserManagementViewKt$ContentUnavailableView$2, NoActiveUserManagementViewKt$NoActiveUserManagementView$1$1$1$1, NoActiveUserManagementViewKt$NoActiveUserManagementView$2, NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$1, NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$1$1$1, NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$2, NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$1, NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$1$1$1, NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$2, PromotionalOfferScreenKt$PromotionalOfferScreen$1$1$1, PromotionalOfferScreenKt$PromotionalOfferScreen$1$2, PromotionalOfferScreenKt$PromotionalOfferScreen$1$3$1, PromotionalOfferScreenKt$PromotionalOfferScreen$1$4, PromotionalOfferScreenKt$PromotionalOfferScreen$2, PromotionalOfferScreenKt$PromotionalOfferScreen$buttonBackgroundColor$1, PromotionalOfferScreenKt$PromotionalOfferScreen$buttonTextColor$1, PromotionalOfferScreenKt$PromotionalOfferScreen$textColor$1, PromotionalOfferScreenKt$PromotionalOfferViewPreview$1, PromotionalOfferScreenKt$PromotionalOfferViewPreview$2, PromotionalOfferScreenKt$PromotionalOfferViewPreview$3, PurchaseInformationCardViewKt$PurchaseInformationCardView$1, PurchaseInformationCardViewKt$PurchaseInformationCardView$1$1$1, PurchaseInformationCardViewKt$PurchaseInformationCardView$1$1$1$1, PurchaseInformationCardViewKt$PurchaseInformationCardView$2, PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$1, PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$1$1, PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$2, PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$1, PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$1$1, PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$2, PurchaseStatusBadgeKt$PurchaseStatusBadge$1, PurchaseStatusBadgeKt$PurchaseStatusBadge$2, PurchaseStatusBadgeKt$PurchaseStatusBadge$3, RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1, RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1$1$1, RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1$1$2, RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$2, RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1, RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1$1$1, RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1$1$2, RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$2, RelevantPurchasesListViewKt$PurchaseListSection$1$1$1, RelevantPurchasesListViewKt$PurchaseListSection$2, RelevantPurchasesListViewKt$RelevantPurchasesListView$2, RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1, RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1$1$1, RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1$1$2, RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$2, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1$1$1, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1$1$2, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$2, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1$1$1, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1$1$2, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$2, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1$1$1, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1$1$2, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$2, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1$1$1, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1$1$2, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$2, SelectedPurchaseDetailViewKt$SelectedPurchaseDetailView$2, SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$1, SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$1$1, SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$2, VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$1, VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$1$1$1, VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$2, VirtualCurrenciesListViewKt$VirtualCurrenciesListView$$inlined$sortedByDescending$1, VirtualCurrenciesListViewKt$VirtualCurrenciesListView$1, VirtualCurrenciesListViewKt$VirtualCurrenciesListView$3, VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$1, VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$1$1, VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$2, VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$1, VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$1$1, VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$2, VirtualCurrenciesListViewKt$VirtualCurrencyRow$1, VirtualCurrenciesListViewKt$VirtualCurrencyRow$2, VirtualCurrenciesListViewKt$VirtualCurrencyRow$textColor$1, VirtualCurrencyBalancesScreenKt$EmptyStateView$2, VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1, VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$1, VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$2, VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$4, VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$5, VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$1, VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$2, VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$3, VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$2, VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$textColor$1, VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreen$1, VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenErrorPreview$1, VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoaded0VCsPreview$1, VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoaded4VCsPreview$1, VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoadedVCsPreview$1, VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoadingPreview$1, VirtualCurrencyBalancesScreenViewState$Error, VirtualCurrencyBalancesScreenViewState$Loaded, VirtualCurrencyBalancesScreenViewState$Loading
- **com.revenuecat.purchases.ui.revenuecatui.defaultpaywall** (41): DefaultPaywallPreviewOverrides, DefaultPaywallPreviewsKt, DefaultPaywallViewKt, DefaultPaywallWarningKt, DefaultProductCellKt, DualColorImageGenerator, ReadableContentWidth, ComposableSingletons$DefaultPaywallViewKt, ComposableSingletons$DefaultPaywallViewKt$lambda-1$1, ComposableSingletons$DefaultPaywallViewKt$lambda-2$1, ComposableSingletons$DefaultPaywallViewKt$lambda-3$1, DefaultPaywallPreviewsKt$DefaultPaywallBlueGreenPreview$1, DefaultPaywallPreviewsKt$DefaultPaywallPreview$1, DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$1, DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$2, DefaultPaywallPreviewsKt$DefaultPaywallPreview$1$3, DefaultPaywallPreviewsKt$DefaultPaywallPreview$2, DefaultPaywallPreviewsKt$DefaultPaywallPurpleOrangePreview$1, DefaultPaywallPreviewsKt$DefaultPaywallRedGreenPreview$1, DefaultPaywallPreviewsKt$DefaultPaywallWarningLocalizationPreview$1, DefaultPaywallPreviewsKt$DefaultPaywallWarningNoPaywallPreview$1, DefaultPaywallViewKt$AppIconSection$2, DefaultPaywallViewKt$DefaultPaywallFooter$2, DefaultPaywallViewKt$DefaultPaywallView$1$1, DefaultPaywallViewKt$DefaultPaywallView$1$1$bitmap$1, DefaultPaywallViewKt$DefaultPaywallView$2$1, DefaultPaywallViewKt$DefaultPaywallView$2$2, DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1, DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$1, DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$2$1$1, DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$1, DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$2, DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$3, DefaultPaywallViewKt$DefaultPaywallView$2$2$1$1$2$1$invoke$$inlined$items$default$4, DefaultPaywallViewKt$DefaultPaywallView$3, DefaultPaywallWarningKt$DefaultPaywallWarning$1, DefaultProductCellKt$DefaultProductCell$2, DualColorImageGenerator$PreviewAppIcon, DualColorImageGenerator$blueGreen$2, DualColorImageGenerator$purpleOrange$2, DualColorImageGenerator$redGreen$2
- **com.revenuecat.purchases.ui.revenuecatui.errors** (23): PackageConfigurationError, PaywallValidationError, PaywallValidationError$AliasedColorIsAlias, PaywallValidationError$AllLocalizationsMissing, PaywallValidationError$AllVariableLocalizationsMissing, PaywallValidationError$InvalidIcons, PaywallValidationError$InvalidModeForComponentsPaywall, PaywallValidationError$InvalidTemplate, PaywallValidationError$InvalidVariables, PaywallValidationError$MissingColorAlias, PaywallValidationError$MissingFontAlias, PaywallValidationError$MissingImageLocalization, PaywallValidationError$MissingPackage, PaywallValidationError$MissingPaywall, PaywallValidationError$MissingStringLocalization, PaywallValidationError$MissingTierConfigurations, PaywallValidationError$MissingTiers, PaywallValidationError$MissingVideoLocalization, PaywallValidationError$RootComponentUnsupportedProperties, PaywallValidationError$TabControlNotInTab, PaywallValidationError$TabsComponentWithoutTabs, PaywallValidationError$UnsupportedBackgroundType, PaywallValidationError$WorkflowButtonMissingComponentId
- **com.revenuecat.purchases.ui.revenuecatui.extensions** (21): AnimationsKt, IntSizeExtensionsKt, ModifierExtensionsKt, OverflowExtensionsKt, PackageExtensionsKt, PaddingValuesKt, PageControlExtensionsKt, PaywallDataExtensionsKt, PeriodExtensionsKt, PriceExtensionsKt, SizeConstraintExtensionsKt, TypographyExtensionsKt, UrisKt, ModifierExtensionsKt$trackMainAxisUnbounded$1, ModifierExtensionsKt$trackMainAxisUnbounded$1$1, PaywallDataExtensionsKt$DefaultPaywallFooterCondensedPreview$1, PaywallDataExtensionsKt$DefaultPaywallFooterCondensedPreview$2, PaywallDataExtensionsKt$DefaultPaywallFooterPreview$1, PaywallDataExtensionsKt$DefaultPaywallFooterPreview$2, PaywallDataExtensionsKt$DefaultPaywallPreview$1, PaywallDataExtensionsKt$DefaultPaywallPreview$2
- **com.revenuecat.purchases.ui.revenuecatui.fonts** (19): CustomFontProvider, CustomParcelizableFontProvider, FontProvider, FontWeightParceler, GoogleFontProvider, ParcelizableFontProvider, PaywallFont, PaywallFontFamily, PaywallThemeKt, TypographyType, GoogleFontProvider$Creator, PaywallFont$AssetFont, PaywallFont$AssetFont$Creator, PaywallFont$GoogleFont, PaywallFont$GoogleFont$Creator, PaywallFont$ResourceFont, PaywallFont$ResourceFont$Creator, PaywallFontFamily$Creator, PaywallThemeKt$PaywallTheme$1
- **com.revenuecat.purchases.ui.revenuecatui.helpers** (70): AppStyleExtractor, CancellableContinuationExtensionsKt, CarouselPageChangeInteraction, ColorComputationHelpersKt, ColorExtractionConstants, ContextExtensionsKt, HelperFunctionsKt, ImagePreviewsKt, LocaleHelpersKt, Logger, NonEmptyList, NonEmptyListKt, NonEmptyMap, NonEmptyMapKt, NonEmptySet, NonEmptySetKt, OfferingToStateMapperKt, PaywallComponentInteractionFactoriesKt, PaywallComponentInteractionTracker, PaywallLegacyComponentInteraction, PaywallProductIdentifierKt, PaywallResourceProvider, PaywallResourceProviderKt, PaywallValidationResult, PaywallWarning, PromoOfferResolver, ResolvedOffer, ResourceProvider, Result, ResultKt, SdkConfigurationState, SdkConfigurationStateKt, TestTag, WebCheckoutUrlResolverKt, WindowHelperKt, AppStyleExtractor$extractProminentColors$$inlined$sortedByDescending$1, AppStyleExtractor$getProminentColorsFromBitmap$2, HelperFunctionsKt$LocalActivity$1, HelperFunctionsKt$shouldDisplayBlockForEntitlementIdentifier$1, HelperFunctionsKt$shouldDisplayPaywall$2$1, HelperFunctionsKt$shouldDisplayPaywall$3, HelperFunctionsKt$shouldDisplayPaywall$4, ImagePreviewsKt$LocalPreviewImageLoader$1, ImagePreviewsKt$ProvidePreviewImageLoader$1, NonEmptyListKt$toNonEmptyListOrNull$$inlined$Iterable$1, NonEmptyMapKt$toNonEmptyMapOrNull$1, NonEmptySetKt$toNonEmptySetOrNull$$inlined$Iterable$1, PaywallLegacyComponentInteraction$Value, PaywallValidationResult$Components, PaywallValidationResult$Legacy, PaywallWarning$Companion, PaywallWarning$InvalidIcons, PaywallWarning$InvalidTemplate, PaywallWarning$InvalidVariables, PaywallWarning$MissingLocalization, PaywallWarning$MissingTier, PaywallWarning$MissingTierName, PaywallWarning$MissingTiers, PaywallWarning$NoOffering, PaywallWarning$NoPaywall, PaywallWarning$NoProducts, PaywallWarning$Other, ResolvedOffer$ConfiguredOffer, ResolvedOffer$NoConfiguration, ResolvedOffer$OfferNotFound, ResourceProvider$Companion, Result$Error, Result$Success, SdkConfigurationState$Companion, SdkConfigurationState$Creator
- **com.revenuecat.purchases.ui.revenuecatui.icons** (10): ArrowBackKt, CalendarMonthKt, CheckCircleKt, CircleOutlinedKt, CloseKt, CurrencyExchangeKt, InfoKt, KeyboardArrowRightKt, UniversalCurrencyAltKt, WarningKt
- **com.revenuecat.purchases.ui.revenuecatui.paywalls** (3): PaywallAssetWarmerImpl, PaywallImageLoader, PaywallImageLoader$get$1
- **com.revenuecat.purchases.ui.revenuecatui.strings** (1): PaywallValidationErrorStrings
- **com.revenuecat.purchases.ui.revenuecatui.templates** (161): Template1Kt, Template1UIConstants, Template2Kt, Template2UIConstants, Template3Kt, Template3UIConstants, Template4Kt, Template4UIConstants, Template5Kt, Template5UIConstants, Template7Kt, Template7UIConstants, TemplatePackageRowInteractionKt, ComposableSingletons$Template1Kt, ComposableSingletons$Template1Kt$lambda-1$1, ComposableSingletons$Template2Kt, ComposableSingletons$Template2Kt$lambda-1$1, ComposableSingletons$Template4Kt, ComposableSingletons$Template4Kt$lambda-1$1, ComposableSingletons$Template5Kt, ComposableSingletons$Template5Kt$lambda-1$1, ComposableSingletons$Template7Kt, ComposableSingletons$Template7Kt$lambda-1$1, Template1Kt$CircleMask$2, Template1Kt$CircleMask$clipShape$1, Template1Kt$CircleMaskPreview$2, Template1Kt$HeaderImage$1$1, Template1Kt$HeaderImage$1$1$1, Template1Kt$HeaderImage$1$1$2$1, Template1Kt$HeaderImage$2, Template1Kt$Template1$2, Template1Kt$Template1CondensedFooterPaywallPreview$1, Template1Kt$Template1CondensedFooterPaywallPreview$2, Template1Kt$Template1FooterPaywallPreview$1, Template1Kt$Template1FooterPaywallPreview$2, Template1Kt$Template1MainContent$2, Template1Kt$Template1NoFooterPaywallPreview$1, Template1Kt$Template1NoFooterPaywallPreview$2, Template1Kt$Template1PaywallPreview$1, Template1Kt$Template1PaywallPreview$2, Template2Kt$AnimatedPackages$1$1, Template2Kt$AnimatedPackages$1$2, Template2Kt$AnimatedPackages$2, Template2Kt$CheckmarkBox$2, Template2Kt$IconImage$1, Template2Kt$SelectPackageButton$1$1, Template2Kt$SelectPackageButton$2$1, Template2Kt$SelectPackageButton$3, Template2Kt$SelectPackageButton$4, Template2Kt$Subtitle$1, Template2Kt$Template2$1$1$1$1, Template2Kt$Template2$2, Template2Kt$Template2LandscapeContent$2, Template2Kt$Template2PaywallFooterCondensedPreview$1, Template2Kt$Template2PaywallFooterCondensedPreview$2, Template2Kt$Template2PaywallFooterPreview$1, Template2Kt$Template2PaywallFooterPreview$2, Template2Kt$Template2PaywallPreview$1, Template2Kt$Template2PaywallPreview$2, Template2Kt$Template2PortraitContent$1$1, Template2Kt$Template2PortraitContent$3, Template2Kt$Title$1, Template3Kt$Feature$1, Template3Kt$Feature$3, Template3Kt$Features$1, Template3Kt$Features$3, Template3Kt$Icon$1, Template3Kt$LandscapeContent$2, Template3Kt$PortraitContent$2, Template3Kt$Template3$2, Template3Kt$Template3CondensedFooterPreview$1, Template3Kt$Template3CondensedFooterPreview$2, Template3Kt$Template3FooterPreview$1, Template3Kt$Template3FooterPreview$2, Template3Kt$Template3Preview$1, Template3Kt$Template3Preview$2, Template3Kt$Title$1, Template4Kt$CheckmarkBox$1$1, Template4Kt$CheckmarkBox$2, Template4Kt$DiscountRelativeToMostExpensivePerMonth$1, Template4Kt$DiscountRelativeToMostExpensivePerMonth$2, Template4Kt$OfferName$3, Template4Kt$Packages$1, Template4Kt$Packages$2, Template4Kt$SelectPackageButton$1, Template4Kt$SelectPackageButton$2$1$2$1, Template4Kt$SelectPackageButton$2$1$3$1, Template4Kt$SelectPackageButton$2$1$4, Template4Kt$SelectPackageButton$3, Template4Kt$SelectPackageButtonContent$2, Template4Kt$Template4$1$1$1, Template4Kt$Template4$1$2$1, Template4Kt$Template4$2, Template4Kt$Template4MainContent$1$1$1, Template4Kt$Template4MainContent$1$1$2, Template4Kt$Template4MainContent$1$2$1, Template4Kt$Template4MainContent$2, Template4Kt$Template4PaywallFooterCondensedPreview$1, Template4Kt$Template4PaywallFooterCondensedPreview$2, Template4Kt$Template4PaywallFooterPreview$1, Template4Kt$Template4PaywallFooterPreview$2, Template4Kt$Template4PaywallPreview$1, Template4Kt$Template4PaywallPreview$2, Template5Kt$AnimatedPackages$1$1, Template5Kt$AnimatedPackages$1$2, Template5Kt$AnimatedPackages$2, Template5Kt$CheckmarkBox$2, Template5Kt$DiscountBanner$1, Template5Kt$DiscountBanner$3, Template5Kt$DiscountBanner$text$1, Template5Kt$Feature$1, Template5Kt$Feature$3, Template5Kt$Features$2, Template5Kt$HeaderImage$2, Template5Kt$SelectPackageButton$1$1, Template5Kt$SelectPackageButton$2$1, Template5Kt$SelectPackageButton$3, Template5Kt$SelectPackageButton$4, Template5Kt$Template5$1$1$1, Template5Kt$Template5$2, Template5Kt$Template5LandscapeContent$2, Template5Kt$Template5PaywallFooterCondensedPreview$1, Template5Kt$Template5PaywallFooterCondensedPreview$2, Template5Kt$Template5PaywallFooterPreview$1, Template5Kt$Template5PaywallFooterPreview$2, Template5Kt$Template5PaywallPreview$1, Template5Kt$Template5PaywallPreview$2, Template5Kt$Template5PortraitContent$1$1, Template5Kt$Template5PortraitContent$3, Template5Kt$Title$1, Template7Kt$AnimatedPackages$1$1, Template7Kt$AnimatedPackages$1$2, Template7Kt$AnimatedPackages$2, Template7Kt$CheckmarkBox$2, Template7Kt$DiscountBanner$1, Template7Kt$DiscountBanner$3, Template7Kt$DiscountBanner$text$1, Template7Kt$Feature$1, Template7Kt$Feature$3, Template7Kt$Features$1, Template7Kt$Features$2, Template7Kt$HeaderImage$2, Template7Kt$SelectPackageButton$1$1, Template7Kt$SelectPackageButton$2$1, Template7Kt$SelectPackageButton$3, Template7Kt$SelectPackageButton$4, Template7Kt$Template7$2$1$1, Template7Kt$Template7$3, Template7Kt$Template7$onTierSelected$1$1, Template7Kt$Template7LandscapeContent$1$2$1$1, Template7Kt$Template7LandscapeContent$2, Template7Kt$Template7PaywallFooterCondensedPreview$1, Template7Kt$Template7PaywallFooterCondensedPreview$2, Template7Kt$Template7PaywallFooterPreview$1, Template7Kt$Template7PaywallFooterPreview$2, Template7Kt$Template7PaywallPreview$1, Template7Kt$Template7PaywallPreview$2, Template7Kt$Template7PortraitContent$1$1, Template7Kt$Template7PortraitContent$2$1$1, Template7Kt$Template7PortraitContent$3, Template7Kt$Title$1
- **com.revenuecat.purchases.ui.revenuecatui.utils** (13): DateFormatter, DefaultDateFormatter, FontFamilyXmlParser, ParsedFont, PreviewDataCreatorsKt, PreviewPurchasingData, Resumable, URIExtensionsKt, URLOpener, URLOpeningMethod, PreviewDataCreatorsKt$previewSubscriptionOption$1, Resumable$DefaultImpls, URLOpener$openURL$1
- **com.revenuecat.purchases.ui.revenuecatui.views** (28): CompatComposeView, CustomerCenterView, OriginalTemplatePaywallFooterView, PaywallFooterView, PaywallView, PaywallViewAttributesReader, RevenueCatThemeKt, CompatComposeView$Companion, CompatComposeView$ViewLifecycleOwner, CompatComposeView$ViewLifecycleOwner$1$1, CompatComposeView$lifecycle$1, CompatComposeView$lifecycleObserver$1, CustomerCenterView$Content$1, CustomerCenterView$Content$1$1$1, CustomerCenterView$internalListener$1, OriginalTemplatePaywallFooterView$init$1, OriginalTemplatePaywallFooterView$init$2, OriginalTemplatePaywallFooterView$init$2$Content$1, OriginalTemplatePaywallFooterView$internalListener$1, OriginalTemplatePaywallFooterView$paywallOptionsState$1, PaywallView$Content$1, PaywallView$init$1, PaywallView$internalListener$1, PaywallView$paywallOptionsState$1, PaywallViewAttributesReader$Companion, PaywallViewAttributesReader$Companion$Attributes, PaywallViewAttributesReader$PaywallViewAttributes, RevenueCatThemeKt$RevenueCatTheme$1
- **com.revenuecat.purchases.ui.revenuecatui.workflow** (3): NavigationDirection, WorkflowNavigator, WorkflowScreenMapper
- **io.customer.messaginginapp.ui** (2): InlineInAppMessageView, ModalInAppMessageView
- **io.customer.messaginginapp.ui.bridge** (17): AndroidInAppPlatformDelegate, AndroidUrlQuerySanitizer, EngineWebViewDelegate, InAppHostViewDelegate, InAppHostViewDelegateImpl, InAppMessageViewCallback, InAppPlatformDelegate, InlineInAppMessageViewCallback, ModalInAppMessageViewCallback, UrlQuerySanitizerWrapper, WrapperPlatformDelegate, WrapperStateEvent, InAppMessageViewCallback$DefaultImpls, InAppPlatformDelegate$DefaultImpls, InlineInAppMessageViewCallback$DefaultImpls, ModalInAppMessageViewCallback$DefaultImpls, WrapperPlatformDelegate$Companion
- **io.customer.messaginginapp.ui.controller** (7): InAppMessageViewController, InlineInAppMessageViewController, ModalInAppMessageViewController, ThreadSafeController, ThreadSafeProperty, VolatileProperty, VolatilePropertyWithNotification
- **io.customer.messaginginapp.ui.extensions** (2): InAppMessageViewExtensionsKt, InAppMessageViewExtensionsKt$animateViewSize$5$1

