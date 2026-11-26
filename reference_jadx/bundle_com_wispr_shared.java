
// ===== FILE: com/wispr/shared/Platform_androidKt.java =====
package com.wispr.shared;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, m14736d2 = {"platform", "", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes.dex */
public final class Platform_androidKt {
    public static final String platform() {
        return "Android";
    }
}

// ===== FILE: com/wispr/shared/SharedBuildConfig.java =====
package com.wispr.shared;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0014\u0010\u0018\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0014\u0010\u001a\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0014\u0010\u001c\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0014\u0010\u001e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0014\u0010 \u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0014\u0010\"\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0014\u0010$\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0014\u0010&\u001a\u00020'X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006*"}, m14736d2 = {"Lcom/wispr/shared/SharedBuildConfig;", "", "<init>", "()V", "postHogApiKey", "", "getPostHogApiKey", "()Ljava/lang/String;", "postHogHost", "getPostHogHost", "customerIoCdpApiKey", "getCustomerIoCdpApiKey", "customerIoSiteId", "getCustomerIoSiteId", "revenueCatApiKey", "getRevenueCatApiKey", "baseUrl", "getBaseUrl", "supabaseKey", "getSupabaseKey", "supabaseUrl", "getSupabaseUrl", "basetenModelId", "getBasetenModelId", "llmApiEndpoint", "getLlmApiEndpoint", "workosClientId", "getWorkosClientId", "webBaseUrl", "getWebBaseUrl", "workosIssuers", "getWorkosIssuers", "supabaseIssuers", "getSupabaseIssuers", "versionCode", "getVersionCode", "versionName", "getVersionName", "DEBUG", "", "getDEBUG", "()Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes.dex */
public final class SharedBuildConfig {
    private static final boolean DEBUG = false;
    public static final SharedBuildConfig INSTANCE = new SharedBuildConfig();
    private static final String postHogApiKey = "phc_yV8yhSiAUoblWb3L5ju54QEk6Y3u2rA3xV4Dep1yIDC";
    private static final String postHogHost = "https://us.i.posthog.com";
    private static final String customerIoCdpApiKey = "a503eef2106636342d79";
    private static final String customerIoSiteId = "4f306a6abedd39af83c9";
    private static final String revenueCatApiKey = "goog_GYFlhLDUKlgiAoqnHzlICtioLeB";
    private static final String baseUrl = "https://api.wisprflow.ai";
    private static final String supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImRvZGprZnFod3J6cWp3a2ZudGhsIiwicm9sZSI6ImFub24iLCJpYXQiOjE3MTk4ODQzMDcsImV4cCI6MjAzNTQ2MDMwN30.h6EeQ_6kqFeznH25icVUX0Szn9__kc8HoSXAsxxBWG8";
    private static final String supabaseUrl = "https://dodjkfqhwrzqjwkfnthl.supabase.co";
    private static final String basetenModelId = "v31pl413";
    private static final String llmApiEndpoint = "/llm/api";
    private static final String workosClientId = "client_01JEQ2G2M8BTPMXB7GS1WJA4X5";
    private static final String webBaseUrl = "";
    private static final String workosIssuers = "";
    private static final String supabaseIssuers = "";
    private static final String versionCode = "186";
    private static final String versionName = "2.8.7";

    private SharedBuildConfig() {
    }

    public final String getBaseUrl() {
        return baseUrl;
    }

    public final String getBasetenModelId() {
        return basetenModelId;
    }

    public final String getCustomerIoCdpApiKey() {
        return customerIoCdpApiKey;
    }

    public final String getCustomerIoSiteId() {
        return customerIoSiteId;
    }

    public final boolean getDEBUG() {
        return DEBUG;
    }

    public final String getLlmApiEndpoint() {
        return llmApiEndpoint;
    }

    public final String getPostHogApiKey() {
        return postHogApiKey;
    }

    public final String getPostHogHost() {
        return postHogHost;
    }

    public final String getRevenueCatApiKey() {
        return revenueCatApiKey;
    }

    public final String getSupabaseIssuers() {
        return supabaseIssuers;
    }

    public final String getSupabaseKey() {
        return supabaseKey;
    }

    public final String getSupabaseUrl() {
        return supabaseUrl;
    }

    public final String getVersionCode() {
        return versionCode;
    }

    public final String getVersionName() {
        return versionName;
    }

    public final String getWebBaseUrl() {
        return webBaseUrl;
    }

    public final String getWorkosClientId() {
        return workosClientId;
    }

    public final String getWorkosIssuers() {
        return workosIssuers;
    }
}
