
// ===== FILE: com/wispr/flow/openapi/apis/AccessApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.AccessResponse;
import kotlin.Metadata;
import p000.n55;
import p000.nv0;
import p000.t62;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/AccessApi;", "", "Ln55;", "Lcom/wispr/flow/openapi/models/AccessResponse;", "getAccess", "(Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface AccessApi {
    @t62("api/v1/access")
    Object getAccess(nv0<? super n55<AccessResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/AnalyticsApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.TrackEventRequest;
import com.wispr.flow.openapi.models.UserMetadataListResponse;
import com.wispr.flow.openapi.models.UserMetadataQueryRequest;
import com.wispr.flow.openapi.models.UserMetadataRequest;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.n81;
import p000.nv0;
import p000.s30;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\b\b\u0001\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/AnalyticsApi;", "", "Lcom/wispr/flow/openapi/models/UserMetadataRequest;", "userMetadataRequest", "Ln55;", "ingestUserMetadataEndpoint", "(Lcom/wispr/flow/openapi/models/UserMetadataRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UserMetadataQueryRequest;", "userMetadataQueryRequest", "Lcom/wispr/flow/openapi/models/UserMetadataListResponse;", "queryUserMetadataEndpoint", "(Lcom/wispr/flow/openapi/models/UserMetadataQueryRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/TrackEventRequest;", "trackEventRequest", "trackEventEndpoint", "(Lcom/wispr/flow/openapi/models/TrackEventRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface AnalyticsApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/analytics/user-metadata")
    Object ingestUserMetadataEndpoint(@s30 UserMetadataRequest userMetadataRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/analytics/user-metadata/query")
    Object queryUserMetadataEndpoint(@s30 UserMetadataQueryRequest userMetadataQueryRequest, nv0<? super n55<UserMetadataListResponse>> nv0Var);

    @n81
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/analytics/track")
    Object trackEventEndpoint(@s30 TrackEventRequest trackEventRequest, nv0<? super n55<Object>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/AnalyticsRegistryApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.AnalyticsEventResponse;
import com.wispr.flow.openapi.models.BatchSaveRequest;
import com.wispr.flow.openapi.models.BatchSaveResponse;
import com.wispr.flow.openapi.models.ChangeSetResponse;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import p000.kc4;
import p000.kh4;
import p000.lc4;
import p000.mb2;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H§@¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000b0\u0004H§@¢\u0006\u0004\b\f\u0010\nJ,\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u000e\u001a\u00020\r2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000fH§@¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004H§@¢\u0006\u0004\b\u0014\u0010\nJ\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b\u0015\u0010\nJ \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\b\b\u0001\u0010\u0016\u001a\u00020\u0001H§@¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/AnalyticsRegistryApi;", "", "Lcom/wispr/flow/openapi/models/BatchSaveRequest;", "batchSaveRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/BatchSaveResponse;", "batchSaveEvents", "(Lcom/wispr/flow/openapi/models/BatchSaveRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AnalyticsEventResponse;", "getGlobalProperties", "(Lnv0;)Ljava/lang/Object;", "", "listEvents", "Ljava/util/UUID;", "changeSetId", "", "xWebhookSecret", "markImplemented", "(Ljava/util/UUID;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ChangeSetResponse;", "publish", "publishPreview", CustomerIOPushNotificationHandler.BODY_KEY, "saveGlobalProperties", "(Ljava/lang/Object;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface AnalyticsRegistryApi {
    static /* synthetic */ Object markImplemented$default(AnalyticsRegistryApi analyticsRegistryApi, UUID uuid, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: markImplemented");
            return null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return analyticsRegistryApi.markImplemented(uuid, str, nv0Var);
    }

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/analytics-registry/events")
    Object batchSaveEvents(@s30 BatchSaveRequest batchSaveRequest, nv0<? super n55<BatchSaveResponse>> nv0Var);

    @t62("api/v1/analytics-registry/global-properties")
    Object getGlobalProperties(nv0<? super n55<AnalyticsEventResponse>> nv0Var);

    @t62("api/v1/analytics-registry/events")
    Object listEvents(nv0<? super n55<List<AnalyticsEventResponse>>> nv0Var);

    @lc4("api/v1/analytics-registry/change-sets/{change_set_id}/mark-implemented")
    Object markImplemented(@kh4("change_set_id") UUID uuid, @mb2("X-Webhook-Secret") String str, nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/analytics-registry/publish")
    Object publish(nv0<? super n55<ChangeSetResponse>> nv0Var);

    @t62("api/v1/analytics-registry/publish/preview")
    Object publishPreview(nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/analytics-registry/global-properties")
    Object saveGlobalProperties(@s30 Object obj, nv0<? super n55<AnalyticsEventResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/AttributionTrackingApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.AttributionTrackingResponse;
import com.wispr.flow.openapi.models.PaywallViewedRequest;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/AttributionTrackingApi;", "", "Lcom/wispr/flow/openapi/models/PaywallViewedRequest;", "paywallViewedRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/AttributionTrackingResponse;", "trackPaywallViewed", "(Lcom/wispr/flow/openapi/models/PaywallViewedRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface AttributionTrackingApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/attribution/paywall-viewed")
    Object trackPaywallViewed(@s30 PaywallViewedRequest paywallViewedRequest, nv0<? super n55<AttributionTrackingResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/AuthenticationApi.java =====
package com.wispr.flow.openapi.apis;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.flow.openapi.models.AddToWaitlistRequest;
import com.wispr.flow.openapi.models.CreateUserRequest;
import com.wispr.flow.openapi.models.DeviceAuthResponse;
import com.wispr.flow.openapi.models.DeviceCodeCompleteRequest;
import com.wispr.flow.openapi.models.RawEmailSignupRequest;
import com.wispr.flow.openapi.models.RequestResetPasswordCaptchaRequest;
import com.wispr.flow.openapi.models.RequestResetPasswordRequest;
import com.wispr.flow.openapi.models.ResendVerificationEmailCaptchaRequest;
import com.wispr.flow.openapi.models.ResendVerificationEmailRequest;
import com.wispr.flow.openapi.models.ResetPasswordRequest;
import com.wispr.flow.openapi.models.ResetPasswordWorkosRequest;
import com.wispr.flow.openapi.models.SigninWithEmailCaptchaRequest;
import com.wispr.flow.openapi.models.SigninWithEmailRequest;
import com.wispr.flow.openapi.models.SigninWithEmailResponse;
import com.wispr.flow.openapi.models.SignupUserRequest;
import com.wispr.flow.openapi.models.SignupWithEmailCaptchaRequest;
import com.wispr.flow.openapi.models.SignupWithEmailRequest;
import com.wispr.flow.openapi.models.UserStatusResponse;
import com.wispr.flow.openapi.models.VerifyEmailOtpRequest;
import com.wispr.flow.openapi.models.WorkOSSessionMigrateResponse;
import java.util.UUID;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000bH§@¢\u0006\u0004\b\r\u0010\u000eJ:\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0004\b\u0014\u0010\u0013J\"\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0004\b\u0015\u0010\u0013J\"\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0004\b\u0016\u0010\u0013J\"\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0004\b\u0017\u0010\u0013J\"\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0004\b\u0018\u0010\u0013J\"\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0004\b\u0019\u0010\u0013J.\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0004\b\u001b\u0010\u001cJ\"\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0004\b\u001d\u0010\u0013J \u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u001f\u001a\u00020\u001eH§@¢\u0006\u0004\b \u0010!J \u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010#\u001a\u00020\"H§@¢\u0006\u0004\b$\u0010%J \u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00042\b\b\u0001\u0010'\u001a\u00020&H§@¢\u0006\u0004\b)\u0010*J \u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010'\u001a\u00020&H§@¢\u0006\u0004\b+\u0010*J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H§@¢\u0006\u0004\b,\u0010\bJ \u0010.\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010-\u001a\u00020\tH§@¢\u0006\u0004\b.\u0010\u0013J.\u0010/\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000bH§@¢\u0006\u0004\b/\u0010\u000eJ:\u00100\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0004\b0\u0010\u0011J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b1\u0010\bJ.\u00102\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000bH§@¢\u0006\u0004\b2\u0010\u000eJ:\u00103\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0004\b3\u0010\u0011J\u0016\u00105\u001a\b\u0012\u0004\u0012\u0002040\u0004H§@¢\u0006\u0004\b5\u0010\bJ \u00108\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u00107\u001a\u000206H§@¢\u0006\u0004\b8\u00109J \u0010<\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010;\u001a\u00020:H§@¢\u0006\u0004\b<\u0010=J \u0010@\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010?\u001a\u00020>H§@¢\u0006\u0004\b@\u0010AJ \u0010D\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010C\u001a\u00020BH§@¢\u0006\u0004\bD\u0010EJ \u0010H\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010G\u001a\u00020FH§@¢\u0006\u0004\bH\u0010IJ\u0016\u0010J\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H§@¢\u0006\u0004\bJ\u0010\bJ \u0010M\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010L\u001a\u00020KH§@¢\u0006\u0004\bM\u0010NJ \u0010R\u001a\b\u0012\u0004\u0012\u00020Q0\u00042\b\b\u0001\u0010P\u001a\u00020OH§@¢\u0006\u0004\bR\u0010SJ \u0010V\u001a\b\u0012\u0004\u0012\u00020Q0\u00042\b\b\u0001\u0010U\u001a\u00020TH§@¢\u0006\u0004\bV\u0010WJ \u0010Z\u001a\b\u0012\u0004\u0012\u00020Q0\u00042\b\b\u0001\u0010Y\u001a\u00020XH§@¢\u0006\u0004\bZ\u0010[J \u0010^\u001a\b\u0012\u0004\u0012\u00020Q0\u00042\b\b\u0001\u0010]\u001a\u00020\\H§@¢\u0006\u0004\b^\u0010_J,\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010a\u001a\u00020`2\n\b\u0003\u0010b\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0004\bc\u0010dJ \u0010g\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010f\u001a\u00020eH§@¢\u0006\u0004\bg\u0010hJ.\u0010i\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000bH§@¢\u0006\u0004\bi\u0010\u000eJF\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0004\bj\u0010kJ \u0010m\u001a\b\u0012\u0004\u0012\u00020l0\u00042\b\b\u0001\u0010\u001a\u001a\u00020\tH§@¢\u0006\u0004\bm\u0010\u0013J \u0010n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u001a\u001a\u00020\tH§@¢\u0006\u0004\bn\u0010\u0013J \u0010q\u001a\b\u0012\u0004\u0012\u00020Q0\u00042\b\b\u0001\u0010p\u001a\u00020oH§@¢\u0006\u0004\bq\u0010rJ\u0016\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\bs\u0010\bJ\u0016\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\bt\u0010\b¨\u0006uÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/AuthenticationApi;", "", "Lcom/wispr/flow/openapi/models/AddToWaitlistRequest;", "addToWaitlistRequest", "Ln55;", "addToWaitlist", "(Lcom/wispr/flow/openapi/models/AddToWaitlistRequest;Lnv0;)Ljava/lang/Object;", "appleAppSiteAssociation", "(Lnv0;)Ljava/lang/Object;", "", "source", "", "isPlatformUser", "appleCallback", "(Ljava/lang/String;Ljava/lang/Boolean;Lnv0;)Ljava/lang/Object;", "client", "appleSignIn", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "authkitAppleCallback", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "authkitAppleSignIn", "authkitGoogleCallback", "authkitGoogleSignIn", "authkitMicrosoftCallback", "authkitMicrosoftSignIn", "authkitSsoCallback", CustomerIoInteractor.TRAIT_EMAIL, "authkitSsoSignIn", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "confirmEmail", "Lcom/wispr/flow/openapi/models/CreateUserRequest;", "createUserRequest", "createUser", "(Lcom/wispr/flow/openapi/models/CreateUserRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/DeviceCodeCompleteRequest;", "deviceCodeCompleteRequest", "deviceComplete", "(Lcom/wispr/flow/openapi/models/DeviceCodeCompleteRequest;Lnv0;)Ljava/lang/Object;", "Ljava/util/UUID;", "deviceCode", "Lcom/wispr/flow/openapi/models/DeviceAuthResponse;", "devicePoll", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "deviceStream", "emailCallback", "userId", "emailVerificationStatus", "googleCallback", "googleSignIn", "health", "microsoftCallback", "microsoftSignIn", "Lcom/wispr/flow/openapi/models/WorkOSSessionMigrateResponse;", "migrateWorkosSession", "Lcom/wispr/flow/openapi/models/RequestResetPasswordRequest;", "requestResetPasswordRequest", "requestResetPassword", "(Lcom/wispr/flow/openapi/models/RequestResetPasswordRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/RequestResetPasswordCaptchaRequest;", "requestResetPasswordCaptchaRequest", "requestResetPasswordCaptcha", "(Lcom/wispr/flow/openapi/models/RequestResetPasswordCaptchaRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ResendVerificationEmailRequest;", "resendVerificationEmailRequest", "resendVerificationEmail", "(Lcom/wispr/flow/openapi/models/ResendVerificationEmailRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ResendVerificationEmailCaptchaRequest;", "resendVerificationEmailCaptchaRequest", "resendVerificationEmailCaptcha", "(Lcom/wispr/flow/openapi/models/ResendVerificationEmailCaptchaRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ResetPasswordRequest;", "resetPasswordRequest", "resetPassword", "(Lcom/wispr/flow/openapi/models/ResetPasswordRequest;Lnv0;)Ljava/lang/Object;", "resetPasswordCallback", "Lcom/wispr/flow/openapi/models/ResetPasswordWorkosRequest;", "resetPasswordWorkosRequest", "resetPasswordWorkos", "(Lcom/wispr/flow/openapi/models/ResetPasswordWorkosRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SigninWithEmailRequest;", "signinWithEmailRequest", "Lcom/wispr/flow/openapi/models/SigninWithEmailResponse;", "signInWithEmail", "(Lcom/wispr/flow/openapi/models/SigninWithEmailRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SigninWithEmailCaptchaRequest;", "signinWithEmailCaptchaRequest", "signInWithEmailCaptcha", "(Lcom/wispr/flow/openapi/models/SigninWithEmailCaptchaRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SignupWithEmailRequest;", "signupWithEmailRequest", "signUpWithEmail", "(Lcom/wispr/flow/openapi/models/SignupWithEmailRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SignupWithEmailCaptchaRequest;", "signupWithEmailCaptchaRequest", "signUpWithEmailCaptcha", "(Lcom/wispr/flow/openapi/models/SignupWithEmailCaptchaRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SignupUserRequest;", "signupUserRequest", "trialPromo", "signup", "(Lcom/wispr/flow/openapi/models/SignupUserRequest;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/RawEmailSignupRequest;", "rawEmailSignupRequest", "signupRawEmail", "(Lcom/wispr/flow/openapi/models/RawEmailSignupRequest;Lnv0;)Ljava/lang/Object;", "ssoCallback", "ssoSignIn", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UserStatusResponse;", "userStatus", "validateEmail", "Lcom/wispr/flow/openapi/models/VerifyEmailOtpRequest;", "verifyEmailOtpRequest", "verifyEmailOtp", "(Lcom/wispr/flow/openapi/models/VerifyEmailOtpRequest;Lnv0;)Ljava/lang/Object;", DiagnosticsEntry.VERSION_KEY, "warmup", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface AuthenticationApi {
    static /* synthetic */ Object appleCallback$default(AuthenticationApi authenticationApi, String str, Boolean bool, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: appleCallback");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            bool = Boolean.FALSE;
        }
        return authenticationApi.appleCallback(str, bool, nv0Var);
    }

    static /* synthetic */ Object appleSignIn$default(AuthenticationApi authenticationApi, String str, Boolean bool, String str2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: appleSignIn");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return authenticationApi.appleSignIn(str, bool, str2, nv0Var);
    }

    static /* synthetic */ Object authkitAppleCallback$default(AuthenticationApi authenticationApi, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: authkitAppleCallback");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return authenticationApi.authkitAppleCallback(str, nv0Var);
    }

    static /* synthetic */ Object authkitAppleSignIn$default(AuthenticationApi authenticationApi, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: authkitAppleSignIn");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return authenticationApi.authkitAppleSignIn(str, nv0Var);
    }

    static /* synthetic */ Object authkitGoogleCallback$default(AuthenticationApi authenticationApi, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: authkitGoogleCallback");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return authenticationApi.authkitGoogleCallback(str, nv0Var);
    }

    static /* synthetic */ Object authkitGoogleSignIn$default(AuthenticationApi authenticationApi, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: authkitGoogleSignIn");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return authenticationApi.authkitGoogleSignIn(str, nv0Var);
    }

    static /* synthetic */ Object authkitMicrosoftCallback$default(AuthenticationApi authenticationApi, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: authkitMicrosoftCallback");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return authenticationApi.authkitMicrosoftCallback(str, nv0Var);
    }

    static /* synthetic */ Object authkitMicrosoftSignIn$default(AuthenticationApi authenticationApi, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: authkitMicrosoftSignIn");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return authenticationApi.authkitMicrosoftSignIn(str, nv0Var);
    }

    static /* synthetic */ Object authkitSsoCallback$default(AuthenticationApi authenticationApi, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: authkitSsoCallback");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return authenticationApi.authkitSsoCallback(str, nv0Var);
    }

    static /* synthetic */ Object authkitSsoSignIn$default(AuthenticationApi authenticationApi, String str, String str2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: authkitSsoSignIn");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return authenticationApi.authkitSsoSignIn(str, str2, nv0Var);
    }

    static /* synthetic */ Object confirmEmail$default(AuthenticationApi authenticationApi, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: confirmEmail");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return authenticationApi.confirmEmail(str, nv0Var);
    }

    static /* synthetic */ Object googleCallback$default(AuthenticationApi authenticationApi, String str, Boolean bool, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: googleCallback");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            bool = Boolean.FALSE;
        }
        return authenticationApi.googleCallback(str, bool, nv0Var);
    }

    static /* synthetic */ Object googleSignIn$default(AuthenticationApi authenticationApi, String str, Boolean bool, String str2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: googleSignIn");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return authenticationApi.googleSignIn(str, bool, str2, nv0Var);
    }

    static /* synthetic */ Object microsoftCallback$default(AuthenticationApi authenticationApi, String str, Boolean bool, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: microsoftCallback");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            bool = Boolean.FALSE;
        }
        return authenticationApi.microsoftCallback(str, bool, nv0Var);
    }

    static /* synthetic */ Object microsoftSignIn$default(AuthenticationApi authenticationApi, String str, Boolean bool, String str2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: microsoftSignIn");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return authenticationApi.microsoftSignIn(str, bool, str2, nv0Var);
    }

    static /* synthetic */ Object signup$default(AuthenticationApi authenticationApi, SignupUserRequest signupUserRequest, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: signup");
            return null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return authenticationApi.signup(signupUserRequest, str, nv0Var);
    }

    static /* synthetic */ Object ssoCallback$default(AuthenticationApi authenticationApi, String str, Boolean bool, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: ssoCallback");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            bool = Boolean.FALSE;
        }
        return authenticationApi.ssoCallback(str, bool, nv0Var);
    }

    static /* synthetic */ Object ssoSignIn$default(AuthenticationApi authenticationApi, String str, String str2, Boolean bool, String str3, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: ssoSignIn");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        return authenticationApi.ssoSignIn(str, str2, bool, str3, nv0Var);
    }

    @xb2({"Content-Type: application/json"})
    @lc4("add_to_waitlist")
    Object addToWaitlist(@s30 AddToWaitlistRequest addToWaitlistRequest, nv0<? super n55<Object>> nv0Var);

    @t62(".well-known/apple-app-site-association")
    Object appleAppSiteAssociation(nv0<? super n55<Object>> nv0Var);

    @t62("apple/login")
    Object appleCallback(@qx4("source") String str, @qx4("is_platform_user") Boolean bool, nv0<? super n55<String>> nv0Var);

    @t62("apple/sign_in")
    Object appleSignIn(@qx4("source") String str, @qx4("is_platform_user") Boolean bool, @qx4("client") String str2, nv0<? super n55<Object>> nv0Var);

    @t62("authkit/apple/callback")
    Object authkitAppleCallback(@qx4("source") String str, nv0<? super n55<String>> nv0Var);

    @t62("authkit/apple/sign_in")
    Object authkitAppleSignIn(@qx4("source") String str, nv0<? super n55<Object>> nv0Var);

    @t62("authkit/google/callback")
    Object authkitGoogleCallback(@qx4("source") String str, nv0<? super n55<String>> nv0Var);

    @t62("authkit/google/sign_in")
    Object authkitGoogleSignIn(@qx4("source") String str, nv0<? super n55<Object>> nv0Var);

    @t62("authkit/microsoft/callback")
    Object authkitMicrosoftCallback(@qx4("source") String str, nv0<? super n55<String>> nv0Var);

    @t62("authkit/microsoft/sign_in")
    Object authkitMicrosoftSignIn(@qx4("source") String str, nv0<? super n55<Object>> nv0Var);

    @t62("authkit/sso/callback")
    Object authkitSsoCallback(@qx4("source") String str, nv0<? super n55<String>> nv0Var);

    @t62("authkit/sso/sign_in")
    Object authkitSsoSignIn(@qx4("source") String str, @qx4("email") String str2, nv0<? super n55<Object>> nv0Var);

    @t62("confirm_raw_email")
    Object confirmEmail(@qx4("email") String str, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("email/create-user")
    Object createUser(@s30 CreateUserRequest createUserRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("device/complete")
    Object deviceComplete(@s30 DeviceCodeCompleteRequest deviceCodeCompleteRequest, nv0<? super n55<Object>> nv0Var);

    @t62("device/poll")
    Object devicePoll(@qx4("device_code") UUID uuid, nv0<? super n55<DeviceAuthResponse>> nv0Var);

    @t62("device/stream")
    Object deviceStream(@qx4("device_code") UUID uuid, nv0<? super n55<Object>> nv0Var);

    @t62("email/login")
    Object emailCallback(nv0<? super n55<String>> nv0Var);

    @t62("email_verification_status")
    Object emailVerificationStatus(@qx4("user_id") String str, nv0<? super n55<Object>> nv0Var);

    @t62("google/login")
    Object googleCallback(@qx4("source") String str, @qx4("is_platform_user") Boolean bool, nv0<? super n55<String>> nv0Var);

    @t62("google/sign_in")
    Object googleSignIn(@qx4("source") String str, @qx4("is_platform_user") Boolean bool, @qx4("client") String str2, nv0<? super n55<Object>> nv0Var);

    @t62("health")
    Object health(nv0<? super n55<Object>> nv0Var);

    @t62("microsoft/login")
    Object microsoftCallback(@qx4("source") String str, @qx4("is_platform_user") Boolean bool, nv0<? super n55<String>> nv0Var);

    @t62("microsoft/sign_in")
    Object microsoftSignIn(@qx4("source") String str, @qx4("is_platform_user") Boolean bool, @qx4("client") String str2, nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/auth/sessions/migrate")
    Object migrateWorkosSession(nv0<? super n55<WorkOSSessionMigrateResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("email/request-reset-password")
    Object requestResetPassword(@s30 RequestResetPasswordRequest requestResetPasswordRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("email/request-reset-password-captcha")
    Object requestResetPasswordCaptcha(@s30 RequestResetPasswordCaptchaRequest requestResetPasswordCaptchaRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("email/resend-verification-email")
    Object resendVerificationEmail(@s30 ResendVerificationEmailRequest resendVerificationEmailRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("email/resend-verification-email-captcha")
    Object resendVerificationEmailCaptcha(@s30 ResendVerificationEmailCaptchaRequest resendVerificationEmailCaptchaRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("email/reset-password")
    Object resetPassword(@s30 ResetPasswordRequest resetPasswordRequest, nv0<? super n55<Object>> nv0Var);

    @t62("email/reset-password-callback")
    Object resetPasswordCallback(nv0<? super n55<String>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("email/reset-password-workos")
    Object resetPasswordWorkos(@s30 ResetPasswordWorkosRequest resetPasswordWorkosRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("email/signin")
    Object signInWithEmail(@s30 SigninWithEmailRequest signinWithEmailRequest, nv0<? super n55<SigninWithEmailResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("email/signin-captcha")
    Object signInWithEmailCaptcha(@s30 SigninWithEmailCaptchaRequest signinWithEmailCaptchaRequest, nv0<? super n55<SigninWithEmailResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("email/signup")
    Object signUpWithEmail(@s30 SignupWithEmailRequest signupWithEmailRequest, nv0<? super n55<SigninWithEmailResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("email/signup-captcha")
    Object signUpWithEmailCaptcha(@s30 SignupWithEmailCaptchaRequest signupWithEmailCaptchaRequest, nv0<? super n55<SigninWithEmailResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("signup")
    Object signup(@s30 SignupUserRequest signupUserRequest, @qx4("trial_promo") String str, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("signup_raw_email")
    Object signupRawEmail(@s30 RawEmailSignupRequest rawEmailSignupRequest, nv0<? super n55<Object>> nv0Var);

    @t62("sso/callback")
    Object ssoCallback(@qx4("source") String str, @qx4("is_platform_user") Boolean bool, nv0<? super n55<String>> nv0Var);

    @t62("sso/sign_in")
    Object ssoSignIn(@qx4("source") String str, @qx4("email") String str2, @qx4("is_platform_user") Boolean bool, @qx4("client") String str3, nv0<? super n55<Object>> nv0Var);

    @t62("user_status")
    Object userStatus(@qx4("email") String str, nv0<? super n55<UserStatusResponse>> nv0Var);

    @t62("email/validate")
    Object validateEmail(@qx4("email") String str, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("email/verify-email-otp")
    Object verifyEmailOtp(@s30 VerifyEmailOtpRequest verifyEmailOtpRequest, nv0<? super n55<SigninWithEmailResponse>> nv0Var);

    @t62(DiagnosticsEntry.VERSION_KEY)
    Object version(nv0<? super n55<Object>> nv0Var);

    @t62("warmup")
    Object warmup(nv0<? super n55<Object>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/AutomationsApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.AddCalendarEventResponse;
import com.wispr.flow.openapi.models.AutomationAddCalendarRequest;
import com.wispr.flow.openapi.models.AutomationGmailSendActionRequest;
import com.wispr.flow.openapi.models.AutomationSendEmailRequest;
import com.wispr.flow.openapi.models.AutomationSyncRequest;
import com.wispr.flow.openapi.models.AutomationSyncResponse;
import com.wispr.flow.openapi.models.ConnectorActionResponse;
import com.wispr.flow.openapi.models.SendEmailResponse;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\b\b\u0001\u0010\u000e\u001a\u00020\rH§@¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/AutomationsApi;", "", "Lcom/wispr/flow/openapi/models/AutomationAddCalendarRequest;", "automationAddCalendarRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/AddCalendarEventResponse;", "addCalendarEvent", "(Lcom/wispr/flow/openapi/models/AutomationAddCalendarRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AutomationSendEmailRequest;", "automationSendEmailRequest", "Lcom/wispr/flow/openapi/models/SendEmailResponse;", "sendEmail", "(Lcom/wispr/flow/openapi/models/AutomationSendEmailRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AutomationGmailSendActionRequest;", "automationGmailSendActionRequest", "Lcom/wispr/flow/openapi/models/ConnectorActionResponse;", "sendGmailActionRoute", "(Lcom/wispr/flow/openapi/models/AutomationGmailSendActionRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AutomationSyncRequest;", "automationSyncRequest", "Lcom/wispr/flow/openapi/models/AutomationSyncResponse;", "syncAutomations", "(Lcom/wispr/flow/openapi/models/AutomationSyncRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface AutomationsApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/automations/add-calendar")
    Object addCalendarEvent(@s30 AutomationAddCalendarRequest automationAddCalendarRequest, nv0<? super n55<AddCalendarEventResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/automations/send-email")
    Object sendEmail(@s30 AutomationSendEmailRequest automationSendEmailRequest, nv0<? super n55<SendEmailResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/automations/actions/gmail/send")
    Object sendGmailActionRoute(@s30 AutomationGmailSendActionRequest automationGmailSendActionRequest, nv0<? super n55<ConnectorActionResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/automations/sync")
    Object syncAutomations(@s30 AutomationSyncRequest automationSyncRequest, nv0<? super n55<AutomationSyncResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/CalendarApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.AgenticPrereadSyncResponse;
import com.wispr.flow.openapi.models.CalendarEventBatchResponse;
import com.wispr.flow.openapi.models.CalendarEventDTO;
import com.wispr.flow.openapi.models.NotetakerControlsRequest;
import com.wispr.flow.openapi.models.NotetakerNoticeRequest;
import com.wispr.flow.openapi.models.NotetakerNoticeResponse;
import com.wispr.flow.openapi.models.NotetakerPolicyResponse;
import com.wispr.flow.openapi.models.NotetakerPolicySyncResponse;
import com.wispr.flow.openapi.models.PrereadFeedbackRequest;
import com.wispr.flow.openapi.models.PrereadResponse;
import com.wispr.flow.openapi.models.ResyncResponse;
import com.wispr.flow.openapi.models.SyncResponse;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.Unit;
import p000.kc4;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J8\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\f\u0010\rJ \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\b\b\u0001\u0010\u000e\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0010\u0010\u0007J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004H§@¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00042\b\b\u0001\u0010\u0015\u001a\u00020\u0014H§@¢\u0006\u0004\b\u0017\u0010\u0018J.\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00042\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u001d\u0010\u001eJF\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00042\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\bH§@¢\u0006\u0004\b\"\u0010#J.\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00042\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b%\u0010\u001eJ*\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010'\u001a\u00020&H§@¢\u0006\u0004\b)\u0010*J \u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u00042\b\b\u0001\u0010,\u001a\u00020+H§@¢\u0006\u0004\b.\u0010/¨\u00060À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/CalendarApi;", "", "", "externalId", "Ln55;", "Lcom/wispr/flow/openapi/models/NotetakerPolicyResponse;", "getEventNotetakerPolicy", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "", "useAgenticPreread", "trigger", "Lcom/wispr/flow/openapi/models/PrereadResponse;", "getEventPreread", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "ids", "Lcom/wispr/flow/openapi/models/CalendarEventBatchResponse;", "getEventsBatch", "Lcom/wispr/flow/openapi/models/ResyncResponse;", "manualResync", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/PrereadFeedbackRequest;", "prereadFeedbackRequest", "", "submitEventPrereadFeedback", "(Lcom/wispr/flow/openapi/models/PrereadFeedbackRequest;Lnv0;)Ljava/lang/Object;", "Ljava/time/OffsetDateTime;", "since", "cursor", "Lcom/wispr/flow/openapi/models/AgenticPrereadSyncResponse;", "syncAgenticPrereads", "(Ljava/time/OffsetDateTime;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "launch", "includeRecent", "Lcom/wispr/flow/openapi/models/SyncResponse;", "syncCalendar", "(Ljava/time/OffsetDateTime;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/NotetakerPolicySyncResponse;", "syncNotetakerPolicy", "Lcom/wispr/flow/openapi/models/NotetakerControlsRequest;", "notetakerControlsRequest", "Lcom/wispr/flow/openapi/models/CalendarEventDTO;", "updateEventNotetakerControls", "(Ljava/lang/String;Lcom/wispr/flow/openapi/models/NotetakerControlsRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/NotetakerNoticeRequest;", "notetakerNoticeRequest", "Lcom/wispr/flow/openapi/models/NotetakerNoticeResponse;", "writeNotetakerNotices", "(Lcom/wispr/flow/openapi/models/NotetakerNoticeRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface CalendarApi {
    static /* synthetic */ Object getEventPreread$default(CalendarApi calendarApi, String str, Boolean bool, String str2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getEventPreread");
            return null;
        }
        if ((i & 2) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return calendarApi.getEventPreread(str, bool, str2, nv0Var);
    }

    static /* synthetic */ Object syncAgenticPrereads$default(CalendarApi calendarApi, OffsetDateTime offsetDateTime, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: syncAgenticPrereads");
            return null;
        }
        if ((i & 1) != 0) {
            offsetDateTime = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return calendarApi.syncAgenticPrereads(offsetDateTime, str, nv0Var);
    }

    static /* synthetic */ Object syncCalendar$default(CalendarApi calendarApi, OffsetDateTime offsetDateTime, String str, Boolean bool, Boolean bool2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: syncCalendar");
            return null;
        }
        if ((i & 1) != 0) {
            offsetDateTime = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i & 8) != 0) {
            bool2 = Boolean.FALSE;
        }
        return calendarApi.syncCalendar(offsetDateTime, str, bool, bool2, nv0Var);
    }

    static /* synthetic */ Object syncNotetakerPolicy$default(CalendarApi calendarApi, OffsetDateTime offsetDateTime, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: syncNotetakerPolicy");
            return null;
        }
        if ((i & 1) != 0) {
            offsetDateTime = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return calendarApi.syncNotetakerPolicy(offsetDateTime, str, nv0Var);
    }

    @t62("api/v1/calendar/events/{external_id}/notetaker-policy")
    Object getEventNotetakerPolicy(@kh4("external_id") String str, nv0<? super n55<NotetakerPolicyResponse>> nv0Var);

    @t62("api/v1/calendar/events/{external_id}/preread")
    Object getEventPreread(@kh4("external_id") String str, @qx4("useAgenticPreread") Boolean bool, @qx4("trigger") String str2, nv0<? super n55<PrereadResponse>> nv0Var);

    @t62("api/v1/calendar/events/batch")
    Object getEventsBatch(@qx4("ids") String str, nv0<? super n55<CalendarEventBatchResponse>> nv0Var);

    @lc4("api/v1/calendar/resync")
    Object manualResync(nv0<? super n55<ResyncResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/calendar/preread/feedback")
    Object submitEventPrereadFeedback(@s30 PrereadFeedbackRequest prereadFeedbackRequest, nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/calendar/prereads/agentic_sync")
    Object syncAgenticPrereads(@qx4("since") OffsetDateTime offsetDateTime, @qx4("cursor") String str, nv0<? super n55<AgenticPrereadSyncResponse>> nv0Var);

    @t62("api/v1/calendar/sync")
    Object syncCalendar(@qx4("since") OffsetDateTime offsetDateTime, @qx4("cursor") String str, @qx4("launch") Boolean bool, @qx4("include_recent") Boolean bool2, nv0<? super n55<SyncResponse>> nv0Var);

    @t62("api/v1/calendar/notetaker-policy/sync")
    Object syncNotetakerPolicy(@qx4("since") OffsetDateTime offsetDateTime, @qx4("cursor") String str, nv0<? super n55<NotetakerPolicySyncResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/calendar/events/{external_id}/notetaker-controls")
    Object updateEventNotetakerControls(@kh4("external_id") String str, @s30 NotetakerControlsRequest notetakerControlsRequest, nv0<? super n55<CalendarEventDTO>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/calendar/notetaker-notices")
    Object writeNotetakerNotices(@s30 NotetakerNoticeRequest notetakerNoticeRequest, nv0<? super n55<NotetakerNoticeResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/ConnectorsApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.CalendarConnectionCatalogResponse;
import com.wispr.flow.openapi.models.CalendarOAuthAttemptCreateRequest;
import com.wispr.flow.openapi.models.CalendarOAuthAttemptInitiationResponse;
import com.wispr.flow.openapi.models.CalendarOAuthAttemptStatusResponse;
import com.wispr.flow.openapi.models.ConnectionStatusResponse;
import com.wispr.flow.openapi.models.ConnectorsResponse;
import com.wispr.flow.openapi.models.DisconnectRequest;
import com.wispr.flow.openapi.models.DisconnectResponse;
import com.wispr.flow.openapi.models.InitiateConnectionRequest;
import com.wispr.flow.openapi.models.InitiateConnectionResponse;
import com.wispr.flow.openapi.models.ListCalendarEventsRequest;
import com.wispr.flow.openapi.models.ListCalendarEventsResponse;
import com.wispr.flow.openapi.models.RawInitiateConnectionRequest;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.xb2;
import p000.yu2;

@Metadata(m14735d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001/J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00042\b\b\u0001\u0010\u0011\u001a\u00020\b2\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004H§@¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00042\b\b\u0001\u0010\u001b\u001a\u00020\u001aH§@¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00042\b\b\u0001\u0010 \u001a\u00020\u001fH§@¢\u0006\u0004\b\"\u0010#J \u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00042\b\b\u0001\u0010%\u001a\u00020$H§@¢\u0006\u0004\b'\u0010(J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u0004H§@¢\u0006\u0004\b*\u0010\u0019J \u0010-\u001a\b\u0012\u0004\u0012\u00020!0\u00042\b\b\u0001\u0010,\u001a\u00020+H§@¢\u0006\u0004\b-\u0010.¨\u00060À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/ConnectorsApi;", "", "Lcom/wispr/flow/openapi/models/CalendarOAuthAttemptCreateRequest;", "calendarOAuthAttemptCreateRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/CalendarOAuthAttemptInitiationResponse;", "createCalendarAuthorizationAttempt", "(Lcom/wispr/flow/openapi/models/CalendarOAuthAttemptCreateRequest;Lnv0;)Ljava/lang/Object;", "Ljava/util/UUID;", "slotId", "createCalendarReconnectAttempt", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/DisconnectRequest;", "disconnectRequest", "Lcom/wispr/flow/openapi/models/DisconnectResponse;", "disconnect", "(Lcom/wispr/flow/openapi/models/DisconnectRequest;Lnv0;)Ljava/lang/Object;", "attemptId", "Lcom/wispr/flow/openapi/apis/ConnectorsApi$ProviderGetCalendarAuthorizationAttemptStatus;", "provider", "Lcom/wispr/flow/openapi/models/CalendarOAuthAttemptStatusResponse;", "getCalendarAuthorizationAttemptStatus", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/apis/ConnectorsApi$ProviderGetCalendarAuthorizationAttemptStatus;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CalendarConnectionCatalogResponse;", "getCalendarConnectionCatalog", "(Lnv0;)Ljava/lang/Object;", "", "connectionId", "Lcom/wispr/flow/openapi/models/ConnectionStatusResponse;", "getConnectionStatus", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/InitiateConnectionRequest;", "initiateConnectionRequest", "Lcom/wispr/flow/openapi/models/InitiateConnectionResponse;", "initiateConnection", "(Lcom/wispr/flow/openapi/models/InitiateConnectionRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ListCalendarEventsRequest;", "listCalendarEventsRequest", "Lcom/wispr/flow/openapi/models/ListCalendarEventsResponse;", "listCalendarEvents", "(Lcom/wispr/flow/openapi/models/ListCalendarEventsRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ConnectorsResponse;", "listConnectors", "Lcom/wispr/flow/openapi/models/RawInitiateConnectionRequest;", "rawInitiateConnectionRequest", "rawInitiateConnection", "(Lcom/wispr/flow/openapi/models/RawInitiateConnectionRequest;Lnv0;)Ljava/lang/Object;", "ProviderGetCalendarAuthorizationAttemptStatus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface ConnectorsApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/ConnectorsApi$ProviderGetCalendarAuthorizationAttemptStatus;", "", "Calendar", "Outlook", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ProviderGetCalendarAuthorizationAttemptStatus {

        @yu2(name = "calendar")
        public static final ProviderGetCalendarAuthorizationAttemptStatus Calendar;

        @yu2(name = "outlook")
        public static final ProviderGetCalendarAuthorizationAttemptStatus Outlook;

        /* renamed from: e */
        public static final /* synthetic */ ProviderGetCalendarAuthorizationAttemptStatus[] f13006e;

        /* renamed from: d */
        public final String f13007d;

        static {
            ProviderGetCalendarAuthorizationAttemptStatus providerGetCalendarAuthorizationAttemptStatus = new ProviderGetCalendarAuthorizationAttemptStatus("Calendar", 0, "calendar");
            Calendar = providerGetCalendarAuthorizationAttemptStatus;
            ProviderGetCalendarAuthorizationAttemptStatus providerGetCalendarAuthorizationAttemptStatus2 = new ProviderGetCalendarAuthorizationAttemptStatus("Outlook", 1, "outlook");
            Outlook = providerGetCalendarAuthorizationAttemptStatus2;
            ProviderGetCalendarAuthorizationAttemptStatus[] providerGetCalendarAuthorizationAttemptStatusArr = {providerGetCalendarAuthorizationAttemptStatus, providerGetCalendarAuthorizationAttemptStatus2};
            f13006e = providerGetCalendarAuthorizationAttemptStatusArr;
            AbstractC3261a.m14855a(providerGetCalendarAuthorizationAttemptStatusArr);
        }

        public ProviderGetCalendarAuthorizationAttemptStatus(String str, int i, String str2) {
            this.f13007d = str2;
        }

        public static ProviderGetCalendarAuthorizationAttemptStatus valueOf(String str) {
            return (ProviderGetCalendarAuthorizationAttemptStatus) Enum.valueOf(ProviderGetCalendarAuthorizationAttemptStatus.class, str);
        }

        public static ProviderGetCalendarAuthorizationAttemptStatus[] values() {
            return (ProviderGetCalendarAuthorizationAttemptStatus[]) f13006e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13007d.toString();
        }
    }

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/connectors/authorization-attempts")
    Object createCalendarAuthorizationAttempt(@s30 CalendarOAuthAttemptCreateRequest calendarOAuthAttemptCreateRequest, nv0<? super n55<CalendarOAuthAttemptInitiationResponse>> nv0Var);

    @lc4("api/v1/connectors/connections/{slot_id}/reconnect")
    Object createCalendarReconnectAttempt(@kh4("slot_id") UUID uuid, nv0<? super n55<CalendarOAuthAttemptInitiationResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/connectors/disconnect")
    Object disconnect(@s30 DisconnectRequest disconnectRequest, nv0<? super n55<DisconnectResponse>> nv0Var);

    @t62("api/v1/connectors/authorization-attempts/{attempt_id}")
    Object getCalendarAuthorizationAttemptStatus(@kh4("attempt_id") UUID uuid, @qx4("provider") ProviderGetCalendarAuthorizationAttemptStatus providerGetCalendarAuthorizationAttemptStatus, nv0<? super n55<CalendarOAuthAttemptStatusResponse>> nv0Var);

    @t62("api/v1/connectors/connections")
    Object getCalendarConnectionCatalog(nv0<? super n55<CalendarConnectionCatalogResponse>> nv0Var);

    @t62("api/v1/connectors/connection/{connection_id}/status")
    Object getConnectionStatus(@kh4("connection_id") String str, nv0<? super n55<ConnectionStatusResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/connectors/connect")
    Object initiateConnection(@s30 InitiateConnectionRequest initiateConnectionRequest, nv0<? super n55<InitiateConnectionResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/connectors/list_calendar_events")
    Object listCalendarEvents(@s30 ListCalendarEventsRequest listCalendarEventsRequest, nv0<? super n55<ListCalendarEventsResponse>> nv0Var);

    @t62("api/v1/connectors")
    Object listConnectors(nv0<? super n55<ConnectorsResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/connectors/raw_connect")
    Object rawInitiateConnection(@s30 RawInitiateConnectionRequest rawInitiateConnectionRequest, nv0<? super n55<InitiateConnectionResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/ContactsApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.ContactBatchRequest;
import com.wispr.flow.openapi.models.ContactBatchResponse;
import com.wispr.flow.openapi.models.ContactCreateRequest;
import com.wispr.flow.openapi.models.ContactDetailResponse;
import com.wispr.flow.openapi.models.ContactResponse;
import com.wispr.flow.openapi.models.ContactSearchResponse;
import com.wispr.flow.openapi.models.ContactUpdateRequest;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import p000.kc4;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u000e\u0010\fJ \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00042\b\b\u0001\u0010\u0010\u001a\u00020\u000fH§@¢\u0006\u0004\b\u0012\u0010\u0013JF\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00042\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00162\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\bH§@¢\u0006\u0004\b\u001b\u0010\u001cJ*\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u001e\u001a\u00020\u001dH§@¢\u0006\u0004\b\u001f\u0010 ¨\u0006!À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/ContactsApi;", "", "Lcom/wispr/flow/openapi/models/ContactCreateRequest;", "contactCreateRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/ContactResponse;", "createContact", "(Lcom/wispr/flow/openapi/models/ContactCreateRequest;Lnv0;)Ljava/lang/Object;", "Ljava/util/UUID;", "contactId", "", "deleteContact", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ContactDetailResponse;", "getContact", "Lcom/wispr/flow/openapi/models/ContactBatchRequest;", "contactBatchRequest", "Lcom/wispr/flow/openapi/models/ContactBatchResponse;", "getContactsBatch", "(Lcom/wispr/flow/openapi/models/ContactBatchRequest;Lnv0;)Ljava/lang/Object;", "", "query", "", "limit", "offset", "meetingId", "Lcom/wispr/flow/openapi/models/ContactSearchResponse;", "searchContacts", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ContactUpdateRequest;", "contactUpdateRequest", "updateContact", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/ContactUpdateRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface ContactsApi {
    static /* synthetic */ Object searchContacts$default(ContactsApi contactsApi, String str, Integer num, Integer num2, UUID uuid, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: searchContacts");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            num = 25;
        }
        if ((i & 4) != 0) {
            num2 = 0;
        }
        if ((i & 8) != 0) {
            uuid = null;
        }
        return contactsApi.searchContacts(str, num, num2, uuid, nv0Var);
    }

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/contacts")
    Object createContact(@s30 ContactCreateRequest contactCreateRequest, nv0<? super n55<ContactResponse>> nv0Var);

    @yx0("api/v1/contacts/{contact_id}")
    Object deleteContact(@kh4("contact_id") UUID uuid, nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/contacts/{contact_id}")
    Object getContact(@kh4("contact_id") UUID uuid, nv0<? super n55<ContactDetailResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/contacts/batch")
    Object getContactsBatch(@s30 ContactBatchRequest contactBatchRequest, nv0<? super n55<ContactBatchResponse>> nv0Var);

    @t62("api/v1/contacts/search")
    Object searchContacts(@qx4("query") String str, @qx4("limit") Integer num, @qx4("offset") Integer num2, @qx4("meeting_id") UUID uuid, nv0<? super n55<ContactSearchResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/contacts/{contact_id}")
    Object updateContact(@kh4("contact_id") UUID uuid, @s30 ContactUpdateRequest contactUpdateRequest, nv0<? super n55<ContactResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/ContextApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.ContextResponse;
import com.wispr.flow.openapi.models.UpdateContextRequest;
import kotlin.Metadata;
import kotlin.Unit;
import p000.mc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.t62;
import p000.xb2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H§@¢\u0006\u0004\b\u0007\u0010\u0005J \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00022\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/ContextApi;", "", "Ln55;", "", "deleteContext", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ContextResponse;", "getContext", "Lcom/wispr/flow/openapi/models/UpdateContextRequest;", "updateContextRequest", "updateContext", "(Lcom/wispr/flow/openapi/models/UpdateContextRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface ContextApi {
    @yx0("api/v1/context")
    Object deleteContext(nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/context")
    Object getContext(nv0<? super n55<ContextResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @mc4("api/v1/context")
    Object updateContext(@s30 UpdateContextRequest updateContextRequest, nv0<? super n55<ContextResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/CostCentersApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.BreakAwayPreview;
import com.wispr.flow.openapi.models.ChangeCostCenterSeatsRequest;
import com.wispr.flow.openapi.models.ChangeCostCenterSeatsResponse;
import com.wispr.flow.openapi.models.CheckoutUrlResponse;
import com.wispr.flow.openapi.models.CostCenterDetailResponse;
import com.wispr.flow.openapi.models.CostCenterListResponse;
import com.wispr.flow.openapi.models.OpenSelfServeCheckoutRequest;
import com.wispr.flow.openapi.models.UpdateCostCenterRequest;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import p000.kc4;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.t62;
import p000.xb2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\tJ \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0001\u0010\n\u001a\u00020\u0002H§@¢\u0006\u0004\b\f\u0010\rJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000f\u0010\rJ \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0011\u0010\rJ \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0013\u0010\rJ \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0014\u0010\rJ \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\b\b\u0001\u0010\n\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0016\u0010\rJ*\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u0017H§@¢\u0006\u0004\b\u0019\u0010\u001aJ*\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u001c\u001a\u00020\u001bH§@¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001fÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/CostCentersApi;", "", "Ljava/util/UUID;", "costCenterId", "Lcom/wispr/flow/openapi/models/ChangeCostCenterSeatsRequest;", "changeCostCenterSeatsRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/ChangeCostCenterSeatsResponse;", "changeCostCenterSeats", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/ChangeCostCenterSeatsRequest;Lnv0;)Ljava/lang/Object;", "enterpriseId", "Lcom/wispr/flow/openapi/models/CostCenterDetailResponse;", "createCostCenter", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CheckoutUrlResponse;", "createCostCenterBilling", "", "deleteCostCenter", "Lcom/wispr/flow/openapi/models/BreakAwayPreview;", "getBreakAwayPreview", "getCostCenter", "Lcom/wispr/flow/openapi/models/CostCenterListResponse;", "listCostCenters", "Lcom/wispr/flow/openapi/models/OpenSelfServeCheckoutRequest;", "openSelfServeCheckoutRequest", "openCostCenterSelfServeCheckout", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/OpenSelfServeCheckoutRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateCostCenterRequest;", "updateCostCenterRequest", "updateCostCenter", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdateCostCenterRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface CostCentersApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/cost-centers/{cost_center_id}/seat-changes")
    Object changeCostCenterSeats(@kh4("cost_center_id") UUID uuid, @s30 ChangeCostCenterSeatsRequest changeCostCenterSeatsRequest, nv0<? super n55<ChangeCostCenterSeatsResponse>> nv0Var);

    @lc4("api/v1/enterprise/{enterprise_id}/cost-centers")
    Object createCostCenter(@kh4("enterprise_id") UUID uuid, nv0<? super n55<CostCenterDetailResponse>> nv0Var);

    @lc4("api/v1/cost-centers/{cost_center_id}/billing")
    Object createCostCenterBilling(@kh4("cost_center_id") UUID uuid, nv0<? super n55<CheckoutUrlResponse>> nv0Var);

    @yx0("api/v1/cost-centers/{cost_center_id}")
    Object deleteCostCenter(@kh4("cost_center_id") UUID uuid, nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/cost-centers/{cost_center_id}/break-away-preview")
    Object getBreakAwayPreview(@kh4("cost_center_id") UUID uuid, nv0<? super n55<BreakAwayPreview>> nv0Var);

    @t62("api/v1/cost-centers/{cost_center_id}")
    Object getCostCenter(@kh4("cost_center_id") UUID uuid, nv0<? super n55<CostCenterDetailResponse>> nv0Var);

    @t62("api/v1/enterprise/{enterprise_id}/cost-centers")
    Object listCostCenters(@kh4("enterprise_id") UUID uuid, nv0<? super n55<CostCenterListResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/cost-centers/{cost_center_id}/self-serve-checkout")
    Object openCostCenterSelfServeCheckout(@kh4("cost_center_id") UUID uuid, @s30 OpenSelfServeCheckoutRequest openSelfServeCheckoutRequest, nv0<? super n55<CheckoutUrlResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/cost-centers/{cost_center_id}")
    Object updateCostCenter(@kh4("cost_center_id") UUID uuid, @s30 UpdateCostCenterRequest updateCostCenterRequest, nv0<? super n55<CostCenterDetailResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/DashApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.ChromeExtensionClientKeyRequest;
import com.wispr.flow.openapi.models.ChromeExtensionClientKeyResponse;
import com.wispr.flow.openapi.models.RevokeTokenRequest;
import com.wispr.flow.openapi.models.TokenRequest;
import com.wispr.flow.openapi.models.TokenResponse;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.t62;
import p000.xb2;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\b\u001a\u00020\u0001H§@¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\b\b\u0001\u0010\u000e\u001a\u00020\rH§@¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\b\b\u0001\u0010\u000e\u001a\u00020\rH§@¢\u0006\u0004\b\u0012\u0010\u0011J \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0014\u001a\u00020\u0013H§@¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b\u0017\u0010\f¨\u0006\u0018À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/DashApi;", "", "Lcom/wispr/flow/openapi/models/ChromeExtensionClientKeyRequest;", "chromeExtensionClientKeyRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/ChromeExtensionClientKeyResponse;", "chromeExtensionClientKey", "(Lcom/wispr/flow/openapi/models/ChromeExtensionClientKeyRequest;Lnv0;)Ljava/lang/Object;", CustomerIOPushNotificationHandler.BODY_KEY, "clientApi", "(Ljava/lang/Object;Lnv0;)Ljava/lang/Object;", "dashApi", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/TokenRequest;", "tokenRequest", "Lcom/wispr/flow/openapi/models/TokenResponse;", "generateAccessToken", "(Lcom/wispr/flow/openapi/models/TokenRequest;Lnv0;)Ljava/lang/Object;", "generateWebflowToken", "Lcom/wispr/flow/openapi/models/RevokeTokenRequest;", "revokeTokenRequest", "revokeUserToken", "(Lcom/wispr/flow/openapi/models/RevokeTokenRequest;Lnv0;)Ljava/lang/Object;", "warmupDash", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface DashApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/dash/chrome_extension/client_key")
    Object chromeExtensionClientKey(@s30 ChromeExtensionClientKeyRequest chromeExtensionClientKeyRequest, nv0<? super n55<ChromeExtensionClientKeyResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/dash/client_api")
    Object clientApi(@s30 Object obj, nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/dash/api")
    Object dashApi(nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/dash/generate_access_token")
    Object generateAccessToken(@s30 TokenRequest tokenRequest, nv0<? super n55<TokenResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/dash/webflow_demo/generate_token")
    Object generateWebflowToken(@s30 TokenRequest tokenRequest, nv0<? super n55<TokenResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/dash/revoke_token")
    Object revokeUserToken(@s30 RevokeTokenRequest revokeTokenRequest, nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/dash/warmup_dash")
    Object warmupDash(nv0<? super n55<Object>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/DataExportApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.DataExportStartRequest;
import com.wispr.flow.openapi.models.DataExportStatusResponse;
import kotlin.Metadata;
import kotlin.Unit;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H§@¢\u0006\u0004\b\u0007\u0010\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\b\u0010\u0005J\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/DataExportApi;", "", "Ln55;", "Lcom/wispr/flow/openapi/models/DataExportStatusResponse;", "cancelDataExport", "(Lnv0;)Ljava/lang/Object;", "", "downloadDataExport", "getDataExportStatus", "Lcom/wispr/flow/openapi/models/DataExportStartRequest;", "dataExportStartRequest", "requestDataExport", "(Lcom/wispr/flow/openapi/models/DataExportStartRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface DataExportApi {
    static /* synthetic */ Object requestDataExport$default(DataExportApi dataExportApi, DataExportStartRequest dataExportStartRequest, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: requestDataExport");
            return null;
        }
        if ((i & 1) != 0) {
            dataExportStartRequest = null;
        }
        return dataExportApi.requestDataExport(dataExportStartRequest, nv0Var);
    }

    @lc4("api/v1/data-export/cancel")
    Object cancelDataExport(nv0<? super n55<DataExportStatusResponse>> nv0Var);

    @t62("api/v1/data-export/download")
    Object downloadDataExport(nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/data-export")
    Object getDataExportStatus(nv0<? super n55<DataExportStatusResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/data-export")
    Object requestDataExport(@s30 DataExportStartRequest dataExportStartRequest, nv0<? super n55<DataExportStatusResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/DefaultApi.java =====
package com.wispr.flow.openapi.apis;

import java.util.Map;
import kotlin.Metadata;
import p000.n55;
import p000.nv0;
import p000.t62;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\"\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/DefaultApi;", "", "Ln55;", "", "", "readRootGet", "(Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface DefaultApi {
    @t62("")
    Object readRootGet(nv0<? super n55<Map<String, String>>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/DictionaryApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.AdminSharedDictionaryResponse;
import com.wispr.flow.openapi.models.BulkCreateTeamDictionaryResult;
import com.wispr.flow.openapi.models.CreateTeamDictionaryItem;
import com.wispr.flow.openapi.models.CreateTeamDictionaryResult;
import com.wispr.flow.openapi.models.DictionaryItem;
import com.wispr.flow.openapi.models.SharedDictionaryItem;
import com.wispr.flow.openapi.models.SharedEntryDecisionResponse;
import com.wispr.flow.openapi.models.UpdateTeamDictionaryItem;
import com.wispr.flowapp.sentry.AudioAfterCommit;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;
import p000.yu2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001)J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH§@¢\u0006\u0004\b\f\u0010\rJ \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\n\u0010\u000fJ \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0010\u0010\u0007JR\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00042\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00152\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0018H§@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b\u001d\u0010\u001eJ\u001c\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\b0\u0004H§@¢\u0006\u0004\b \u0010\u001eJ\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b!\u0010\u001eJ \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\"\u0010\u0007J&\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\u000e\b\u0001\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\bH§@¢\u0006\u0004\b%\u0010\rJ \u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010'\u001a\u00020&H§@¢\u0006\u0004\b'\u0010(¨\u0006*À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/DictionaryApi;", "", "Ljava/util/UUID;", "wordId", "Ln55;", "Lcom/wispr/flow/openapi/models/SharedEntryDecisionResponse;", "approveSharedEntry", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "", "Lcom/wispr/flow/openapi/models/CreateTeamDictionaryItem;", "createTeamDictionaryItem", "Lcom/wispr/flow/openapi/models/BulkCreateTeamDictionaryResult;", "bulkCreateTeamDictionaryItems", "(Ljava/util/List;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CreateTeamDictionaryResult;", "(Lcom/wispr/flow/openapi/models/CreateTeamDictionaryItem;Lnv0;)Ljava/lang/Object;", "deleteTeamDictionaryItem", "", "isSnippet", "", "search", "", "limit", "offset", "Lcom/wispr/flow/openapi/apis/DictionaryApi$StatusGetAdminSharedDictionary;", "status", "Lcom/wispr/flow/openapi/models/AdminSharedDictionaryResponse;", "getAdminSharedDictionary", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/wispr/flow/openapi/apis/DictionaryApi$StatusGetAdminSharedDictionary;Lnv0;)Ljava/lang/Object;", "getPersonalDictionary", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SharedDictionaryItem;", "getSharedDictionary", "getTeamDictionary", "rejectSharedEntry", "Lcom/wispr/flow/openapi/models/DictionaryItem;", "dictionaryItem", "updatePersonalDictionary", "Lcom/wispr/flow/openapi/models/UpdateTeamDictionaryItem;", "updateTeamDictionaryItem", "(Lcom/wispr/flow/openapi/models/UpdateTeamDictionaryItem;Lnv0;)Ljava/lang/Object;", "StatusGetAdminSharedDictionary", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface DictionaryApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/DictionaryApi$StatusGetAdminSharedDictionary;", "", "Pending", "Approved", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class StatusGetAdminSharedDictionary {

        @yu2(name = "approved")
        public static final StatusGetAdminSharedDictionary Approved;

        @yu2(name = AudioAfterCommit.SPLIT_PENDING)
        public static final StatusGetAdminSharedDictionary Pending;

        /* renamed from: e */
        public static final /* synthetic */ StatusGetAdminSharedDictionary[] f13008e;

        /* renamed from: d */
        public final String f13009d;

        static {
            StatusGetAdminSharedDictionary statusGetAdminSharedDictionary = new StatusGetAdminSharedDictionary("Pending", 0, AudioAfterCommit.SPLIT_PENDING);
            Pending = statusGetAdminSharedDictionary;
            StatusGetAdminSharedDictionary statusGetAdminSharedDictionary2 = new StatusGetAdminSharedDictionary("Approved", 1, "approved");
            Approved = statusGetAdminSharedDictionary2;
            StatusGetAdminSharedDictionary[] statusGetAdminSharedDictionaryArr = {statusGetAdminSharedDictionary, statusGetAdminSharedDictionary2};
            f13008e = statusGetAdminSharedDictionaryArr;
            AbstractC3261a.m14855a(statusGetAdminSharedDictionaryArr);
        }

        public StatusGetAdminSharedDictionary(String str, int i, String str2) {
            this.f13009d = str2;
        }

        public static StatusGetAdminSharedDictionary valueOf(String str) {
            return (StatusGetAdminSharedDictionary) Enum.valueOf(StatusGetAdminSharedDictionary.class, str);
        }

        public static StatusGetAdminSharedDictionary[] values() {
            return (StatusGetAdminSharedDictionary[]) f13008e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13009d.toString();
        }
    }

    static /* synthetic */ Object getAdminSharedDictionary$default(DictionaryApi dictionaryApi, Boolean bool, String str, Integer num, Integer num2, StatusGetAdminSharedDictionary statusGetAdminSharedDictionary, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getAdminSharedDictionary");
            return null;
        }
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            num = 25;
        }
        if ((i & 8) != 0) {
            num2 = 0;
        }
        if ((i & 16) != 0) {
            statusGetAdminSharedDictionary = null;
        }
        return dictionaryApi.getAdminSharedDictionary(bool, str, num, num2, statusGetAdminSharedDictionary, nv0Var);
    }

    @lc4("api/v1/dictionary/admin/shared/{word_id}/approve")
    Object approveSharedEntry(@kh4("word_id") UUID uuid, nv0<? super n55<SharedEntryDecisionResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/dictionary/team/bulk")
    Object bulkCreateTeamDictionaryItems(@s30 List<CreateTeamDictionaryItem> list, nv0<? super n55<BulkCreateTeamDictionaryResult>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/dictionary/team")
    Object createTeamDictionaryItem(@s30 CreateTeamDictionaryItem createTeamDictionaryItem, nv0<? super n55<CreateTeamDictionaryResult>> nv0Var);

    @yx0("api/v1/dictionary/team/{word_id}")
    Object deleteTeamDictionaryItem(@kh4("word_id") UUID uuid, nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/dictionary/admin/shared")
    Object getAdminSharedDictionary(@qx4("is_snippet") Boolean bool, @qx4("search") String str, @qx4("limit") Integer num, @qx4("offset") Integer num2, @qx4("status") StatusGetAdminSharedDictionary statusGetAdminSharedDictionary, nv0<? super n55<AdminSharedDictionaryResponse>> nv0Var);

    @t62("api/v1/dictionary/personal")
    Object getPersonalDictionary(nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/dictionary/shared")
    Object getSharedDictionary(nv0<? super n55<List<SharedDictionaryItem>>> nv0Var);

    @t62("api/v1/dictionary/team")
    Object getTeamDictionary(nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/dictionary/admin/shared/{word_id}/reject")
    Object rejectSharedEntry(@kh4("word_id") UUID uuid, nv0<? super n55<SharedEntryDecisionResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/dictionary/personal")
    Object updatePersonalDictionary(@s30 List<DictionaryItem> list, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/dictionary/team/update")
    Object updateTeamDictionaryItem(@s30 UpdateTeamDictionaryItem updateTeamDictionaryItem, nv0<? super n55<Object>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/EmailAuthenticationApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.flow.openapi.models.EmailVerificationStatusResponse;
import com.wispr.flow.openapi.models.RequestResetPasswordRequest;
import com.wispr.flow.openapi.models.ResendVerificationEmailRequest;
import com.wispr.flow.openapi.models.SigninWithEmailRequest;
import com.wispr.flow.openapi.models.SigninWithEmailResponse;
import com.wispr.flow.openapi.models.SignupWithEmailCaptchaRequest;
import com.wispr.flow.openapi.models.SignupWithEmailRequest;
import com.wispr.flow.openapi.models.UserStatusResponse;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\rH§@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\u0010H§@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0015\u0010\u0007J \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\t\u001a\u00020\u0016H§@¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\t\u001a\u00020\u0019H§@¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001cÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/EmailAuthenticationApi;", "", "", CustomerIoInteractor.TRAIT_EMAIL, "Ln55;", "Lcom/wispr/flow/openapi/models/UserStatusResponse;", "getUserStatus", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SigninWithEmailRequest;", "request", "Lcom/wispr/flow/openapi/models/SigninWithEmailResponse;", "signInWithEmail", "(Lcom/wispr/flow/openapi/models/SigninWithEmailRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SignupWithEmailRequest;", "signUpWithEmail", "(Lcom/wispr/flow/openapi/models/SignupWithEmailRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SignupWithEmailCaptchaRequest;", "signUpWithEmailCaptcha", "(Lcom/wispr/flow/openapi/models/SignupWithEmailCaptchaRequest;Lnv0;)Ljava/lang/Object;", "userId", "Lcom/wispr/flow/openapi/models/EmailVerificationStatusResponse;", "getEmailVerificationStatus", "Lcom/wispr/flow/openapi/models/RequestResetPasswordRequest;", "requestResetPassword", "(Lcom/wispr/flow/openapi/models/RequestResetPasswordRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ResendVerificationEmailRequest;", "resendVerificationEmail", "(Lcom/wispr/flow/openapi/models/ResendVerificationEmailRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface EmailAuthenticationApi {
    @t62("email_verification_status")
    Object getEmailVerificationStatus(@qx4("user_id") String str, nv0<? super n55<EmailVerificationStatusResponse>> nv0Var);

    @t62("user_status")
    Object getUserStatus(@qx4("email") String str, nv0<? super n55<UserStatusResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("email/request-reset-password")
    Object requestResetPassword(@s30 RequestResetPasswordRequest requestResetPasswordRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("email/resend-verification-email")
    Object resendVerificationEmail(@s30 ResendVerificationEmailRequest resendVerificationEmailRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("email/signin")
    Object signInWithEmail(@s30 SigninWithEmailRequest signinWithEmailRequest, nv0<? super n55<SigninWithEmailResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("email/signup")
    Object signUpWithEmail(@s30 SignupWithEmailRequest signupWithEmailRequest, nv0<? super n55<SigninWithEmailResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("email/signup-captcha")
    Object signUpWithEmailCaptcha(@s30 SignupWithEmailCaptchaRequest signupWithEmailCaptchaRequest, nv0<? super n55<SigninWithEmailResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/EnterpriseApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.data.onboarding.OnboardingAnswerKeys;
import com.wispr.flow.openapi.models.AcceptEnterpriseInviteRequest;
import com.wispr.flow.openapi.models.AcceptJoinRequestRequest;
import com.wispr.flow.openapi.models.AcceptTeamInviteLinkRequest;
import com.wispr.flow.openapi.models.AdminNotetakerErasureRequest;
import com.wispr.flow.openapi.models.AdminNotificationPreferencesResponse;
import com.wispr.flow.openapi.models.AuditAction;
import com.wispr.flow.openapi.models.AuditLogStreamingPortalLinkResponse;
import com.wispr.flow.openapi.models.AuditLogStreamingStatusResponse;
import com.wispr.flow.openapi.models.AuditLogTableResponse;
import com.wispr.flow.openapi.models.AuditLogsPortalLinkResponse;
import com.wispr.flow.openapi.models.BulkAcceptJoinRequestRequest;
import com.wispr.flow.openapi.models.BulkInviteRequest;
import com.wispr.flow.openapi.models.BulkInviteResponse;
import com.wispr.flow.openapi.models.CheckEnterpriseEligibilityRequest;
import com.wispr.flow.openapi.models.ConsentConfirmRequest;
import com.wispr.flow.openapi.models.ConsentConfirmResponse;
import com.wispr.flow.openapi.models.ConsentNoticeClaimResponse;
import com.wispr.flow.openapi.models.ConsentNoticeConfirmResponse;
import com.wispr.flow.openapi.models.ConsentNoticeReleaseResponse;
import com.wispr.flow.openapi.models.ConsentNoticeRequest;
import com.wispr.flow.openapi.models.ContactAdminRequest;
import com.wispr.flow.openapi.models.ContactAdminResponse;
import com.wispr.flow.openapi.models.CreateEnterpriseRequestNew;
import com.wispr.flow.openapi.models.DeleteJoinRequestRequest;
import com.wispr.flow.openapi.models.DomainVerificationInitiateResponse;
import com.wispr.flow.openapi.models.DomainVerificationStatus;
import com.wispr.flow.openapi.models.EnterpriseAPIKeysWidgetTokenResponse;
import com.wispr.flow.openapi.models.EnterpriseMemberDetailResponse;
import com.wispr.flow.openapi.models.EnterpriseMembersCountResponse;
import com.wispr.flow.openapi.models.EnterpriseMembersTableResponse;
import com.wispr.flow.openapi.models.ErasureStartResponse;
import com.wispr.flow.openapi.models.ErasureStatusResponse;
import com.wispr.flow.openapi.models.InviteRequest;
import com.wispr.flow.openapi.models.InviteResponse;
import com.wispr.flow.openapi.models.InvitesResponse;
import com.wispr.flow.openapi.models.JoinRequest;
import com.wispr.flow.openapi.models.ListDomainVerificationsResponse;
import com.wispr.flow.openapi.models.MembersResponse;
import com.wispr.flow.openapi.models.MyCurrentIpResponse;
import com.wispr.flow.openapi.models.MySeatRequestResponse;
import com.wispr.flow.openapi.models.PendingSeatRequestsResponse;
import com.wispr.flow.openapi.models.ResendInvitationsRequest;
import com.wispr.flow.openapi.models.ResendInvitationsResponse;
import com.wispr.flow.openapi.models.RevokeInvitationRequest;
import com.wispr.flow.openapi.models.SeatRequestResponse;
import com.wispr.flow.openapi.models.SelfInviteRequest;
import com.wispr.flow.openapi.models.SelfInviteResponse;
import com.wispr.flow.openapi.models.SignHipaaBaaRequest;
import com.wispr.flow.openapi.models.TeamInviteLinkResponse;
import com.wispr.flow.openapi.models.UpdateAdminNotificationPreferencesRequest;
import com.wispr.flow.openapi.models.UpdateAuditLogRetentionRequest;
import com.wispr.flow.openapi.models.UpdateDomainCapturePolicyRequest;
import com.wispr.flow.openapi.models.UpdateEnterpriseRequest;
import com.wispr.flow.openapi.models.UpdateEnterpriseSettingsRequest;
import com.wispr.flow.openapi.models.UpdateMemberRoleRequest;
import com.wispr.flow.openapi.models.WorkosAuditLogTableResponse;
import com.wispr.payment.repository.PaymentRepository;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.AbstractC3261a;
import p000.kc4;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;
import p000.y13;
import p000.yu2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000ð\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001:\bÔ\u0001Õ\u0001Ö\u0001×\u0001J \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\t\u0010\nJ \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\f\u001a\u00020\u000bH§@¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0010\u001a\u00020\u000fH§@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00042\b\b\u0001\u0010\u0014\u001a\u00020\u0013H§@¢\u0006\u0004\b\u0016\u0010\u0017J*\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u00042\b\b\u0001\u0010\u0019\u001a\u00020\u00182\b\b\u0001\u0010\u0014\u001a\u00020\u0013H§@¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00042\b\b\u0001\u0010\u001c\u001a\u00020\u0018H§@¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010!\u001a\u00020 H§@¢\u0006\u0004\b\"\u0010#J \u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00042\b\b\u0001\u0010%\u001a\u00020$H§@¢\u0006\u0004\b'\u0010(J \u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00042\b\b\u0001\u0010*\u001a\u00020)H§@¢\u0006\u0004\b,\u0010-J \u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u00042\b\b\u0001\u0010%\u001a\u00020$H§@¢\u0006\u0004\b/\u0010(J\u0016\u00100\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b0\u00101J \u00105\u001a\b\u0012\u0004\u0012\u0002040\u00042\b\b\u0001\u00103\u001a\u000202H§@¢\u0006\u0004\b5\u00106J\u0016\u00108\u001a\b\u0012\u0004\u0012\u0002070\u0004H§@¢\u0006\u0004\b8\u00101J\u0016\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u0004H§@¢\u0006\u0004\b:\u00101J \u0010=\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010<\u001a\u00020;H§@¢\u0006\u0004\b=\u0010>J \u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u00042\b\b\u0001\u0010?\u001a\u00020\u0018H§@¢\u0006\u0004\bA\u0010\u001fJ\u0016\u0010B\u001a\b\u0012\u0004\u0012\u00020@0\u0004H§@¢\u0006\u0004\bB\u00101J\u0016\u0010D\u001a\b\u0012\u0004\u0012\u00020C0\u0004H§@¢\u0006\u0004\bD\u00101J|\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0\u00042\n\b\u0003\u0010F\u001a\u0004\u0018\u00010E2\n\b\u0003\u0010G\u001a\u0004\u0018\u00010E2\u0010\b\u0003\u0010J\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010H2\n\b\u0003\u0010L\u001a\u0004\u0018\u00010K2\n\b\u0003\u0010M\u001a\u0004\u0018\u00010K2\n\b\u0003\u0010O\u001a\u0004\u0018\u00010N2\n\b\u0003\u0010P\u001a\u0004\u0018\u00010N2\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0018H§@¢\u0006\u0004\bR\u0010SJ\u0016\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\bT\u00101J\u0016\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\bU\u00101J\u0016\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\bV\u00101J\u0016\u0010X\u001a\b\u0012\u0004\u0012\u00020W0\u0004H§@¢\u0006\u0004\bX\u00101J\u001c\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Y0H0\u0004H§@¢\u0006\u0004\bZ\u00101J \u0010]\u001a\b\u0012\u0004\u0012\u00020\\0\u00042\b\b\u0001\u0010[\u001a\u00020KH§@¢\u0006\u0004\b]\u0010^J \u0010`\u001a\b\u0012\u0004\u0012\u00020_0\u00042\b\b\u0001\u0010[\u001a\u00020\u0018H§@¢\u0006\u0004\b`\u0010\u001fJ\u0016\u0010b\u001a\b\u0012\u0004\u0012\u00020a0\u0004H§@¢\u0006\u0004\bb\u00101J\u0016\u0010d\u001a\b\u0012\u0004\u0012\u00020c0\u0004H§@¢\u0006\u0004\bd\u00101J\u0082\u0001\u0010p\u001a\b\u0012\u0004\u0012\u00020o0\u00042\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0003\u0010e\u001a\u0004\u0018\u00010K2\n\b\u0003\u0010g\u001a\u0004\u0018\u00010f2\n\b\u0003\u0010h\u001a\u0004\u0018\u00010\u00182\n\b\u0003\u0010j\u001a\u0004\u0018\u00010i2\n\b\u0003\u0010l\u001a\u0004\u0018\u00010k2\n\b\u0003\u0010O\u001a\u0004\u0018\u00010N2\n\b\u0003\u0010P\u001a\u0004\u0018\u00010N2\n\b\u0003\u0010n\u001a\u0004\u0018\u00010mH§@¢\u0006\u0004\bp\u0010qJ\u0016\u0010s\u001a\b\u0012\u0004\u0012\u00020r0\u0004H§@¢\u0006\u0004\bs\u00101J\u0016\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\bt\u00101J\u001c\u0010u\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Y0H0\u0004H§@¢\u0006\u0004\bu\u00101J\u0016\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\bv\u00101J\u0016\u0010x\u001a\b\u0012\u0004\u0012\u00020w0\u0004H§@¢\u0006\u0004\bx\u00101J\u0016\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\by\u00101J\u0016\u0010{\u001a\b\u0012\u0004\u0012\u00020z0\u0004H§@¢\u0006\u0004\b{\u00101J\u0016\u0010}\u001a\b\u0012\u0004\u0012\u00020|0\u0004H§@¢\u0006\u0004\b}\u00101J\\\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u00042\n\b\u0003\u0010F\u001a\u0004\u0018\u00010E2\n\b\u0003\u0010G\u001a\u0004\u0018\u00010E2\u0010\b\u0003\u0010J\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010H2\n\b\u0003\u0010\u007f\u001a\u0004\u0018\u00010~2\n\b\u0003\u0010O\u001a\u0004\u0018\u00010NH§@¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J#\u0010\u0084\u0001\u001a\t\u0012\u0005\u0012\u00030\u0083\u00010\u00042\b\b\u0001\u0010\u001c\u001a\u00020\u0018H§@¢\u0006\u0005\b\u0084\u0001\u0010\u001fJ&\u0010\u0088\u0001\u001a\t\u0012\u0005\u0012\u00030\u0087\u00010\u00042\n\b\u0001\u0010\u0086\u0001\u001a\u00030\u0085\u0001H§@¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0019\u0010\u008b\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010\u0004H§@¢\u0006\u0005\b\u008b\u0001\u00101J\u0019\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010\u0004H§@¢\u0006\u0005\b\u008d\u0001\u00101J%\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\n\b\u0001\u0010\u008f\u0001\u001a\u00030\u008e\u0001H§@¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0018\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0005\b\u0092\u0001\u00101J#\u0010\u0094\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010\u00042\b\b\u0001\u0010%\u001a\u00020$H§@¢\u0006\u0005\b\u0094\u0001\u0010(J\"\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010[\u001a\u00020\u0018H§@¢\u0006\u0005\b\u0095\u0001\u0010\u001fJ-\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010[\u001a\u00020\u00182\b\b\u0001\u0010\u0019\u001a\u00020\u0018H§@¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0019\u0010\u0099\u0001\u001a\t\u0012\u0005\u0012\u00030\u0098\u00010\u0004H§@¢\u0006\u0005\b\u0099\u0001\u00101J&\u0010\u009d\u0001\u001a\t\u0012\u0005\u0012\u00030\u009c\u00010\u00042\n\b\u0001\u0010\u009b\u0001\u001a\u00030\u009a\u0001H§@¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0018\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0005\b\u009f\u0001\u00101J0\u0010£\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\t\b\u0001\u0010 \u0001\u001a\u00020K2\n\b\u0001\u0010¢\u0001\u001a\u00030¡\u0001H§@¢\u0006\u0006\b£\u0001\u0010¤\u0001J.\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\t\b\u0001\u0010 \u0001\u001a\u00020K2\b\b\u0001\u0010\u0019\u001a\u00020\u0018H§@¢\u0006\u0006\b¥\u0001\u0010¦\u0001J&\u0010ª\u0001\u001a\t\u0012\u0005\u0012\u00030©\u00010\u00042\n\b\u0001\u0010¨\u0001\u001a\u00030§\u0001H§@¢\u0006\u0006\bª\u0001\u0010«\u0001J\u0019\u0010\u00ad\u0001\u001a\t\u0012\u0005\u0012\u00030¬\u00010\u0004H§@¢\u0006\u0005\b\u00ad\u0001\u00101J\u0018\u0010®\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0005\b®\u0001\u00101J\u0018\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0005\b¯\u0001\u00101J%\u0010²\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\n\b\u0001\u0010±\u0001\u001a\u00030°\u0001H§@¢\u0006\u0006\b²\u0001\u0010³\u0001J0\u0010·\u0001\u001a\t\u0012\u0005\u0012\u00030¶\u00010\u00042\b\b\u0001\u0010[\u001a\u00020\u00182\n\b\u0001\u0010µ\u0001\u001a\u00030´\u0001H§@¢\u0006\u0006\b·\u0001\u0010¸\u0001J%\u0010»\u0001\u001a\b\u0012\u0004\u0012\u00020C0\u00042\n\b\u0001\u0010º\u0001\u001a\u00030¹\u0001H§@¢\u0006\u0006\b»\u0001\u0010¼\u0001J/\u0010¿\u0001\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00042\b\b\u0001\u0010\u001c\u001a\u00020\u00182\n\b\u0001\u0010¾\u0001\u001a\u00030½\u0001H§@¢\u0006\u0006\b¿\u0001\u0010À\u0001J%\u0010Ã\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\n\b\u0001\u0010Â\u0001\u001a\u00030Á\u0001H§@¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J%\u0010Ç\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\n\b\u0001\u0010Æ\u0001\u001a\u00030Å\u0001H§@¢\u0006\u0006\bÇ\u0001\u0010È\u0001J/\u0010Ë\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010[\u001a\u00020\u00182\n\b\u0001\u0010Ê\u0001\u001a\u00030É\u0001H§@¢\u0006\u0006\bË\u0001\u0010Ì\u0001J9\u0010Í\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010[\u001a\u00020\u00182\b\b\u0001\u0010\u0019\u001a\u00020\u00182\n\b\u0001\u0010Ê\u0001\u001a\u00030É\u0001H§@¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J%\u0010Ñ\u0001\u001a\b\u0012\u0004\u0012\u00020z0\u00042\n\b\u0001\u0010Ð\u0001\u001a\u00030Ï\u0001H§@¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J\u0018\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0005\bÓ\u0001\u00101¨\u0006Ø\u0001À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/EnterpriseApi;", "", "Lcom/wispr/flow/openapi/models/AcceptEnterpriseInviteRequest;", "acceptEnterpriseInviteRequest", "Ln55;", "acceptEnterpriseInvite", "(Lcom/wispr/flow/openapi/models/AcceptEnterpriseInviteRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AcceptJoinRequestRequest;", "acceptJoinRequestRequest", "acceptJoinRequest", "(Lcom/wispr/flow/openapi/models/AcceptJoinRequestRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AcceptTeamInviteLinkRequest;", "acceptTeamInviteLinkRequest", "acceptTeamInviteLink", "(Lcom/wispr/flow/openapi/models/AcceptTeamInviteLinkRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/BulkAcceptJoinRequestRequest;", "bulkAcceptJoinRequestRequest", "bulkAcceptJoinRequest", "(Lcom/wispr/flow/openapi/models/BulkAcceptJoinRequestRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/BulkInviteRequest;", "bulkInviteRequest", "Lcom/wispr/flow/openapi/models/BulkInviteResponse;", "bulkInviteUsers", "(Lcom/wispr/flow/openapi/models/BulkInviteRequest;Lnv0;)Ljava/lang/Object;", "Ljava/util/UUID;", "enterpriseId", "bulkInviteUsersSupport", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/BulkInviteRequest;Lnv0;)Ljava/lang/Object;", "domainId", "Lcom/wispr/flow/openapi/models/DomainVerificationStatus;", "checkDomainVerification", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CheckEnterpriseEligibilityRequest;", "checkEnterpriseEligibilityRequest", "checkEnterpriseEligibility", "(Lcom/wispr/flow/openapi/models/CheckEnterpriseEligibilityRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ConsentNoticeRequest;", "consentNoticeRequest", "Lcom/wispr/flow/openapi/models/ConsentNoticeClaimResponse;", "claimConsentNotice", "(Lcom/wispr/flow/openapi/models/ConsentNoticeRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ConsentConfirmRequest;", "consentConfirmRequest", "Lcom/wispr/flow/openapi/models/ConsentConfirmResponse;", "confirmConsent", "(Lcom/wispr/flow/openapi/models/ConsentConfirmRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ConsentNoticeConfirmResponse;", "confirmConsentNotice", "connectSso", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ContactAdminRequest;", "contactAdminRequest", "Lcom/wispr/flow/openapi/models/ContactAdminResponse;", "contactAdmin", "(Lcom/wispr/flow/openapi/models/ContactAdminRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AuditLogsPortalLinkResponse;", "createAuditLogsPortalLink", "Lcom/wispr/flow/openapi/models/EnterpriseAPIKeysWidgetTokenResponse;", "createEnterpriseApiKeysWidgetToken", "Lcom/wispr/flow/openapi/models/CreateEnterpriseRequestNew;", "createEnterpriseRequestNew", "createEnterpriseNew", "(Lcom/wispr/flow/openapi/models/CreateEnterpriseRequestNew;Lnv0;)Ljava/lang/Object;", "requestId", "", "dismissSeatRequest", "enableNotetakerEarlyAccess", "Lcom/wispr/flow/openapi/models/AuditLogStreamingStatusResponse;", "getAuditLogStreamingStatus", "Ljava/time/LocalDate;", "start", "end", "", "Lcom/wispr/flow/openapi/models/AuditAction;", "eventTypes", "", "actorUserId", "targetUserId", "", "limit", "offset", "Lcom/wispr/flow/openapi/models/AuditLogTableResponse;", "getAuditLogs", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "getDomainInfo", "getDomainStatus", "getEnterprise", "Lcom/wispr/flow/openapi/models/InvitesResponse;", "getInvitations", "Lcom/wispr/flow/openapi/models/JoinRequest;", "getJoinRequests", "userId", "Lcom/wispr/flow/openapi/models/EnterpriseMemberDetailResponse;", "getMemberDetail", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ErasureStatusResponse;", "getMemberNotetakerErasureStatus", "Lcom/wispr/flow/openapi/models/MembersResponse;", "getMembers", "Lcom/wispr/flow/openapi/models/EnterpriseMembersCountResponse;", "getMembersCount", "search", "Lcom/wispr/flow/openapi/apis/EnterpriseApi$StatusGetMembersTable;", "status", "teamId", "Lcom/wispr/flow/openapi/apis/EnterpriseApi$SortByGetMembersTable;", "sortBy", "Lcom/wispr/flow/openapi/apis/EnterpriseApi$SortDirGetMembersTable;", "sortDir", "Lcom/wispr/flow/openapi/apis/EnterpriseApi$WordsWindowGetMembersTable;", "wordsWindow", "Lcom/wispr/flow/openapi/models/EnterpriseMembersTableResponse;", "getMembersTable", "(Ljava/util/UUID;Ljava/lang/String;Lcom/wispr/flow/openapi/apis/EnterpriseApi$StatusGetMembersTable;Ljava/util/UUID;Lcom/wispr/flow/openapi/apis/EnterpriseApi$SortByGetMembersTable;Lcom/wispr/flow/openapi/apis/EnterpriseApi$SortDirGetMembersTable;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/wispr/flow/openapi/apis/EnterpriseApi$WordsWindowGetMembersTable;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MyCurrentIpResponse;", "getMyCurrentIp", "getMyInvitations", "getMyJoinRequests", "getMySeatInfo", "Lcom/wispr/flow/openapi/models/MySeatRequestResponse;", "getMySeatRequest", "getNextInvoice", "Lcom/wispr/flow/openapi/models/AdminNotificationPreferencesResponse;", "getNotificationPreferences", "Lcom/wispr/flow/openapi/models/TeamInviteLinkResponse;", "getTeamInviteLink", "Ljava/time/OffsetDateTime;", "before", "Lcom/wispr/flow/openapi/models/WorkosAuditLogTableResponse;", "getWorkosAuditEvents", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;Ljava/time/OffsetDateTime;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/DomainVerificationInitiateResponse;", "initiateDomainVerification", "Lcom/wispr/flow/openapi/models/InviteRequest;", "inviteRequest", "Lcom/wispr/flow/openapi/models/InviteResponse;", "inviteUser", "(Lcom/wispr/flow/openapi/models/InviteRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ListDomainVerificationsResponse;", "listDomainVerifications", "Lcom/wispr/flow/openapi/models/PendingSeatRequestsResponse;", "listPendingSeatRequests", "Lcom/wispr/flow/openapi/models/DeleteJoinRequestRequest;", "deleteJoinRequestRequest", "rejectJoinRequest", "(Lcom/wispr/flow/openapi/models/DeleteJoinRequestRequest;Lnv0;)Ljava/lang/Object;", "rejoin", "Lcom/wispr/flow/openapi/models/ConsentNoticeReleaseResponse;", "releaseConsentNotice", "removeMember", "removeMemberSupport", "(Ljava/util/UUID;Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SeatRequestResponse;", "requestFullSeat", "Lcom/wispr/flow/openapi/models/ResendInvitationsRequest;", "resendInvitationsRequest", "Lcom/wispr/flow/openapi/models/ResendInvitationsResponse;", "resendInvitations", "(Lcom/wispr/flow/openapi/models/ResendInvitationsRequest;Lnv0;)Ljava/lang/Object;", "revokeEnterpriseHipaaBaa", CustomerIoInteractor.TRAIT_EMAIL, "Lcom/wispr/flow/openapi/models/RevokeInvitationRequest;", "revokeInvitationRequest", "revokeInvitation", "(Ljava/lang/String;Lcom/wispr/flow/openapi/models/RevokeInvitationRequest;Lnv0;)Ljava/lang/Object;", "revokeInvitationSupport", "(Ljava/lang/String;Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SelfInviteRequest;", "selfInviteRequest", "Lcom/wispr/flow/openapi/models/SelfInviteResponse;", "selfInvite", "(Lcom/wispr/flow/openapi/models/SelfInviteRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AuditLogStreamingPortalLinkResponse;", "setupAuditLogStreaming", "setupScim", "setupSso", "Lcom/wispr/flow/openapi/models/SignHipaaBaaRequest;", "signHipaaBaaRequest", "signEnterpriseHipaaBaa", "(Lcom/wispr/flow/openapi/models/SignHipaaBaaRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AdminNotetakerErasureRequest;", "adminNotetakerErasureRequest", "Lcom/wispr/flow/openapi/models/ErasureStartResponse;", "startMemberNotetakerErasure", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/AdminNotetakerErasureRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateAuditLogRetentionRequest;", "updateAuditLogRetentionRequest", "updateAuditLogStreamingRetention", "(Lcom/wispr/flow/openapi/models/UpdateAuditLogRetentionRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateDomainCapturePolicyRequest;", "updateDomainCapturePolicyRequest", "updateDomainCapturePolicy", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdateDomainCapturePolicyRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateEnterpriseRequest;", "updateEnterpriseRequest", "updateEnterprise", "(Lcom/wispr/flow/openapi/models/UpdateEnterpriseRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateEnterpriseSettingsRequest;", "updateEnterpriseSettingsRequest", "updateEnterpriseSettings", "(Lcom/wispr/flow/openapi/models/UpdateEnterpriseSettingsRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateMemberRoleRequest;", "updateMemberRoleRequest", "updateMemberRole", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdateMemberRoleRequest;Lnv0;)Ljava/lang/Object;", "updateMemberRoleSupport", "(Ljava/util/UUID;Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdateMemberRoleRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateAdminNotificationPreferencesRequest;", "updateAdminNotificationPreferencesRequest", "updateNotificationPreferences", "(Lcom/wispr/flow/openapi/models/UpdateAdminNotificationPreferencesRequest;Lnv0;)Ljava/lang/Object;", "workosWebhook", "StatusGetMembersTable", "SortByGetMembersTable", "SortDirGetMembersTable", "WordsWindowGetMembersTable", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface EnterpriseApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/EnterpriseApi$SortByGetMembersTable;", "", "Name", "Email", "Status", "Team", "Role", "TotalWords", "Wpm", "LastUsedAt", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class SortByGetMembersTable {

        @yu2(name = CustomerIoInteractor.TRAIT_EMAIL)
        public static final SortByGetMembersTable Email;

        @yu2(name = "lastUsedAt")
        public static final SortByGetMembersTable LastUsedAt;

        @yu2(name = "name")
        public static final SortByGetMembersTable Name;

        @yu2(name = OnboardingAnswerKeys.ROLE)
        public static final SortByGetMembersTable Role;

        @yu2(name = "status")
        public static final SortByGetMembersTable Status;

        @yu2(name = "team")
        public static final SortByGetMembersTable Team;

        @yu2(name = "totalWords")
        public static final SortByGetMembersTable TotalWords;

        @yu2(name = "wpm")
        public static final SortByGetMembersTable Wpm;

        /* renamed from: e */
        public static final /* synthetic */ SortByGetMembersTable[] f13010e;

        /* renamed from: d */
        public final String f13011d;

        static {
            SortByGetMembersTable sortByGetMembersTable = new SortByGetMembersTable("Name", 0, "name");
            Name = sortByGetMembersTable;
            SortByGetMembersTable sortByGetMembersTable2 = new SortByGetMembersTable("Email", 1, CustomerIoInteractor.TRAIT_EMAIL);
            Email = sortByGetMembersTable2;
            SortByGetMembersTable sortByGetMembersTable3 = new SortByGetMembersTable("Status", 2, "status");
            Status = sortByGetMembersTable3;
            SortByGetMembersTable sortByGetMembersTable4 = new SortByGetMembersTable("Team", 3, "team");
            Team = sortByGetMembersTable4;
            SortByGetMembersTable sortByGetMembersTable5 = new SortByGetMembersTable("Role", 4, OnboardingAnswerKeys.ROLE);
            Role = sortByGetMembersTable5;
            SortByGetMembersTable sortByGetMembersTable6 = new SortByGetMembersTable("TotalWords", 5, "totalWords");
            TotalWords = sortByGetMembersTable6;
            SortByGetMembersTable sortByGetMembersTable7 = new SortByGetMembersTable("Wpm", 6, "wpm");
            Wpm = sortByGetMembersTable7;
            SortByGetMembersTable sortByGetMembersTable8 = new SortByGetMembersTable("LastUsedAt", 7, "lastUsedAt");
            LastUsedAt = sortByGetMembersTable8;
            SortByGetMembersTable[] sortByGetMembersTableArr = {sortByGetMembersTable, sortByGetMembersTable2, sortByGetMembersTable3, sortByGetMembersTable4, sortByGetMembersTable5, sortByGetMembersTable6, sortByGetMembersTable7, sortByGetMembersTable8};
            f13010e = sortByGetMembersTableArr;
            AbstractC3261a.m14855a(sortByGetMembersTableArr);
        }

        public SortByGetMembersTable(String str, int i, String str2) {
            this.f13011d = str2;
        }

        public static SortByGetMembersTable valueOf(String str) {
            return (SortByGetMembersTable) Enum.valueOf(SortByGetMembersTable.class, str);
        }

        public static SortByGetMembersTable[] values() {
            return (SortByGetMembersTable[]) f13010e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13011d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/EnterpriseApi$SortDirGetMembersTable;", "", "Asc", "Desc", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class SortDirGetMembersTable {

        @yu2(name = "asc")
        public static final SortDirGetMembersTable Asc;

        @yu2(name = "desc")
        public static final SortDirGetMembersTable Desc;

        /* renamed from: e */
        public static final /* synthetic */ SortDirGetMembersTable[] f13012e;

        /* renamed from: d */
        public final String f13013d;

        static {
            SortDirGetMembersTable sortDirGetMembersTable = new SortDirGetMembersTable("Asc", 0, "asc");
            Asc = sortDirGetMembersTable;
            SortDirGetMembersTable sortDirGetMembersTable2 = new SortDirGetMembersTable("Desc", 1, "desc");
            Desc = sortDirGetMembersTable2;
            SortDirGetMembersTable[] sortDirGetMembersTableArr = {sortDirGetMembersTable, sortDirGetMembersTable2};
            f13012e = sortDirGetMembersTableArr;
            AbstractC3261a.m14855a(sortDirGetMembersTableArr);
        }

        public SortDirGetMembersTable(String str, int i, String str2) {
            this.f13013d = str2;
        }

        public static SortDirGetMembersTable valueOf(String str) {
            return (SortDirGetMembersTable) Enum.valueOf(SortDirGetMembersTable.class, str);
        }

        public static SortDirGetMembersTable[] values() {
            return (SortDirGetMembersTable[]) f13012e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13013d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/EnterpriseApi$StatusGetMembersTable;", "", "Active", "Trialing", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class StatusGetMembersTable {

        @yu2(name = "active")
        public static final StatusGetMembersTable Active;

        @yu2(name = PaymentRepository.STATUS_TRIALING)
        public static final StatusGetMembersTable Trialing;

        /* renamed from: e */
        public static final /* synthetic */ StatusGetMembersTable[] f13014e;

        /* renamed from: d */
        public final String f13015d;

        static {
            StatusGetMembersTable statusGetMembersTable = new StatusGetMembersTable("Active", 0, "active");
            Active = statusGetMembersTable;
            StatusGetMembersTable statusGetMembersTable2 = new StatusGetMembersTable("Trialing", 1, PaymentRepository.STATUS_TRIALING);
            Trialing = statusGetMembersTable2;
            StatusGetMembersTable[] statusGetMembersTableArr = {statusGetMembersTable, statusGetMembersTable2};
            f13014e = statusGetMembersTableArr;
            AbstractC3261a.m14855a(statusGetMembersTableArr);
        }

        public StatusGetMembersTable(String str, int i, String str2) {
            this.f13015d = str2;
        }

        public static StatusGetMembersTable valueOf(String str) {
            return (StatusGetMembersTable) Enum.valueOf(StatusGetMembersTable.class, str);
        }

        public static StatusGetMembersTable[] values() {
            return (StatusGetMembersTable[]) f13014e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13015d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/EnterpriseApi$WordsWindowGetMembersTable;", "", "AllTime", "Last7Days", "Last30Days", "ThisMonth", "LastMonth", "ThisYear", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class WordsWindowGetMembersTable {

        @yu2(name = "all_time")
        public static final WordsWindowGetMembersTable AllTime;

        @yu2(name = "last_30_days")
        public static final WordsWindowGetMembersTable Last30Days;

        @yu2(name = "last_7_days")
        public static final WordsWindowGetMembersTable Last7Days;

        @yu2(name = "last_month")
        public static final WordsWindowGetMembersTable LastMonth;

        @yu2(name = "this_month")
        public static final WordsWindowGetMembersTable ThisMonth;

        @yu2(name = "this_year")
        public static final WordsWindowGetMembersTable ThisYear;

        /* renamed from: e */
        public static final /* synthetic */ WordsWindowGetMembersTable[] f13016e;

        /* renamed from: d */
        public final String f13017d;

        static {
            WordsWindowGetMembersTable wordsWindowGetMembersTable = new WordsWindowGetMembersTable("AllTime", 0, "all_time");
            AllTime = wordsWindowGetMembersTable;
            WordsWindowGetMembersTable wordsWindowGetMembersTable2 = new WordsWindowGetMembersTable("Last7Days", 1, "last_7_days");
            Last7Days = wordsWindowGetMembersTable2;
            WordsWindowGetMembersTable wordsWindowGetMembersTable3 = new WordsWindowGetMembersTable("Last30Days", 2, "last_30_days");
            Last30Days = wordsWindowGetMembersTable3;
            WordsWindowGetMembersTable wordsWindowGetMembersTable4 = new WordsWindowGetMembersTable("ThisMonth", 3, "this_month");
            ThisMonth = wordsWindowGetMembersTable4;
            WordsWindowGetMembersTable wordsWindowGetMembersTable5 = new WordsWindowGetMembersTable("LastMonth", 4, "last_month");
            LastMonth = wordsWindowGetMembersTable5;
            WordsWindowGetMembersTable wordsWindowGetMembersTable6 = new WordsWindowGetMembersTable("ThisYear", 5, "this_year");
            ThisYear = wordsWindowGetMembersTable6;
            WordsWindowGetMembersTable[] wordsWindowGetMembersTableArr = {wordsWindowGetMembersTable, wordsWindowGetMembersTable2, wordsWindowGetMembersTable3, wordsWindowGetMembersTable4, wordsWindowGetMembersTable5, wordsWindowGetMembersTable6};
            f13016e = wordsWindowGetMembersTableArr;
            AbstractC3261a.m14855a(wordsWindowGetMembersTableArr);
        }

        public WordsWindowGetMembersTable(String str, int i, String str2) {
            this.f13017d = str2;
        }

        public static WordsWindowGetMembersTable valueOf(String str) {
            return (WordsWindowGetMembersTable) Enum.valueOf(WordsWindowGetMembersTable.class, str);
        }

        public static WordsWindowGetMembersTable[] values() {
            return (WordsWindowGetMembersTable[]) f13016e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13017d.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getAuditLogs$default(EnterpriseApi enterpriseApi, LocalDate localDate, LocalDate localDate2, List list, String str, String str2, Integer num, Integer num2, UUID uuid, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getAuditLogs");
            return null;
        }
        if ((i & 1) != 0) {
            localDate = null;
        }
        if ((i & 2) != 0) {
            localDate2 = null;
        }
        if ((i & 4) != 0) {
            list = null;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            num = 50;
        }
        if ((i & 64) != 0) {
            num2 = 0;
        }
        if ((i & 128) != 0) {
            uuid = null;
        }
        return enterpriseApi.getAuditLogs(localDate, localDate2, list, str, str2, num, num2, uuid, nv0Var);
    }

    static /* synthetic */ Object getMembersTable$default(EnterpriseApi enterpriseApi, UUID uuid, String str, StatusGetMembersTable statusGetMembersTable, UUID uuid2, SortByGetMembersTable sortByGetMembersTable, SortDirGetMembersTable sortDirGetMembersTable, Integer num, Integer num2, WordsWindowGetMembersTable wordsWindowGetMembersTable, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getMembersTable");
            return null;
        }
        if ((i & 1) != 0) {
            uuid = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            statusGetMembersTable = null;
        }
        if ((i & 8) != 0) {
            uuid2 = null;
        }
        if ((i & 16) != 0) {
            sortByGetMembersTable = SortByGetMembersTable.TotalWords;
        }
        if ((i & 32) != 0) {
            sortDirGetMembersTable = SortDirGetMembersTable.Desc;
        }
        if ((i & 64) != 0) {
            num = 25;
        }
        if ((i & 128) != 0) {
            num2 = 0;
        }
        if ((i & y13.f42929j) != 0) {
            wordsWindowGetMembersTable = WordsWindowGetMembersTable.AllTime;
        }
        return enterpriseApi.getMembersTable(uuid, str, statusGetMembersTable, uuid2, sortByGetMembersTable, sortDirGetMembersTable, num, num2, wordsWindowGetMembersTable, nv0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getWorkosAuditEvents$default(EnterpriseApi enterpriseApi, LocalDate localDate, LocalDate localDate2, List list, OffsetDateTime offsetDateTime, Integer num, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getWorkosAuditEvents");
            return null;
        }
        if ((i & 1) != 0) {
            localDate = null;
        }
        if ((i & 2) != 0) {
            localDate2 = null;
        }
        if ((i & 4) != 0) {
            list = null;
        }
        if ((i & 8) != 0) {
            offsetDateTime = null;
        }
        if ((i & 16) != 0) {
            num = 100;
        }
        return enterpriseApi.getWorkosAuditEvents(localDate, localDate2, list, offsetDateTime, num, nv0Var);
    }

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/invitations/accept")
    Object acceptEnterpriseInvite(@s30 AcceptEnterpriseInviteRequest acceptEnterpriseInviteRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/join-requests/accept")
    Object acceptJoinRequest(@s30 AcceptJoinRequestRequest acceptJoinRequestRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/invite-link/accept")
    Object acceptTeamInviteLink(@s30 AcceptTeamInviteLinkRequest acceptTeamInviteLinkRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/join-requests/bulk-accept")
    Object bulkAcceptJoinRequest(@s30 BulkAcceptJoinRequestRequest bulkAcceptJoinRequestRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/invitations/bulk")
    Object bulkInviteUsers(@s30 BulkInviteRequest bulkInviteRequest, nv0<? super n55<BulkInviteResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/invitations/bulk/support")
    Object bulkInviteUsersSupport(@qx4("enterprise_id") UUID uuid, @s30 BulkInviteRequest bulkInviteRequest, nv0<? super n55<BulkInviteResponse>> nv0Var);

    @lc4("api/v1/enterprise/domains/{domain_id}/check-verification")
    Object checkDomainVerification(@kh4("domain_id") UUID uuid, nv0<? super n55<DomainVerificationStatus>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/check-eligibility")
    Object checkEnterpriseEligibility(@s30 CheckEnterpriseEligibilityRequest checkEnterpriseEligibilityRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/consent/notice/claim")
    Object claimConsentNotice(@s30 ConsentNoticeRequest consentNoticeRequest, nv0<? super n55<ConsentNoticeClaimResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/consent/confirm")
    Object confirmConsent(@s30 ConsentConfirmRequest consentConfirmRequest, nv0<? super n55<ConsentConfirmResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/consent/notice/confirm")
    Object confirmConsentNotice(@s30 ConsentNoticeRequest consentNoticeRequest, nv0<? super n55<ConsentNoticeConfirmResponse>> nv0Var);

    @t62("api/v1/enterprise/sso/connect")
    Object connectSso(nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/contact-admin")
    Object contactAdmin(@s30 ContactAdminRequest contactAdminRequest, nv0<? super n55<ContactAdminResponse>> nv0Var);

    @lc4("api/v1/enterprise/audit-logs/workos/portal-link")
    Object createAuditLogsPortalLink(nv0<? super n55<AuditLogsPortalLinkResponse>> nv0Var);

    @lc4("api/v1/enterprise/api-keys/widget-token")
    Object createEnterpriseApiKeysWidgetToken(nv0<? super n55<EnterpriseAPIKeysWidgetTokenResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/create")
    Object createEnterpriseNew(@s30 CreateEnterpriseRequestNew createEnterpriseRequestNew, nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/enterprise/seat-requests/{request_id}/dismiss")
    Object dismissSeatRequest(@kh4("request_id") UUID uuid, nv0<? super n55<Unit>> nv0Var);

    @lc4("api/v1/enterprise/notetaker/early-access")
    Object enableNotetakerEarlyAccess(nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/enterprise/audit-log-streaming/status")
    Object getAuditLogStreamingStatus(nv0<? super n55<AuditLogStreamingStatusResponse>> nv0Var);

    @t62("api/v1/enterprise/audit-logs")
    Object getAuditLogs(@qx4("start") LocalDate localDate, @qx4("end") LocalDate localDate2, @qx4("event_types") List<AuditAction> list, @qx4("actor_user_id") String str, @qx4("target_user_id") String str2, @qx4("limit") Integer num, @qx4("offset") Integer num2, @qx4("enterprise_id") UUID uuid, nv0<? super n55<AuditLogTableResponse>> nv0Var);

    @t62("api/v1/enterprise/domain-info")
    Object getDomainInfo(nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/enterprise/domain-status")
    Object getDomainStatus(nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/enterprise")
    Object getEnterprise(nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/enterprise/invitations")
    Object getInvitations(nv0<? super n55<InvitesResponse>> nv0Var);

    @t62("api/v1/enterprise/join-requests")
    Object getJoinRequests(nv0<? super n55<List<JoinRequest>>> nv0Var);

    @t62("api/v1/enterprise/members/{user_id}")
    Object getMemberDetail(@kh4("user_id") String str, nv0<? super n55<EnterpriseMemberDetailResponse>> nv0Var);

    @t62("api/v1/enterprise/members/{user_id}/notetaker-data-erasure")
    Object getMemberNotetakerErasureStatus(@kh4("user_id") UUID uuid, nv0<? super n55<ErasureStatusResponse>> nv0Var);

    @t62("api/v1/enterprise/members")
    Object getMembers(nv0<? super n55<MembersResponse>> nv0Var);

    @t62("api/v1/enterprise/members/count")
    Object getMembersCount(nv0<? super n55<EnterpriseMembersCountResponse>> nv0Var);

    @t62("api/v1/enterprise/members/table")
    Object getMembersTable(@qx4("enterprise_id") UUID uuid, @qx4("search") String str, @qx4("status") StatusGetMembersTable statusGetMembersTable, @qx4("team_id") UUID uuid2, @qx4("sort_by") SortByGetMembersTable sortByGetMembersTable, @qx4("sort_dir") SortDirGetMembersTable sortDirGetMembersTable, @qx4("limit") Integer num, @qx4("offset") Integer num2, @qx4("words_window") WordsWindowGetMembersTable wordsWindowGetMembersTable, nv0<? super n55<EnterpriseMembersTableResponse>> nv0Var);

    @t62("api/v1/enterprise/my-current-ip")
    Object getMyCurrentIp(nv0<? super n55<MyCurrentIpResponse>> nv0Var);

    @t62("api/v1/enterprise/invitations/my")
    Object getMyInvitations(nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/enterprise/join-requests/my")
    Object getMyJoinRequests(nv0<? super n55<List<JoinRequest>>> nv0Var);

    @t62("api/v1/enterprise/my-seat-info")
    Object getMySeatInfo(nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/enterprise/seat-requests/me")
    Object getMySeatRequest(nv0<? super n55<MySeatRequestResponse>> nv0Var);

    @t62("api/v1/enterprise/next-invoice")
    Object getNextInvoice(nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/enterprise/notification-preferences")
    Object getNotificationPreferences(nv0<? super n55<AdminNotificationPreferencesResponse>> nv0Var);

    @t62("api/v1/enterprise/invite-link")
    Object getTeamInviteLink(nv0<? super n55<TeamInviteLinkResponse>> nv0Var);

    @t62("api/v1/enterprise/audit-logs/workos")
    Object getWorkosAuditEvents(@qx4("start") LocalDate localDate, @qx4("end") LocalDate localDate2, @qx4("event_types") List<AuditAction> list, @qx4("before") OffsetDateTime offsetDateTime, @qx4("limit") Integer num, nv0<? super n55<WorkosAuditLogTableResponse>> nv0Var);

    @lc4("api/v1/enterprise/domains/{domain_id}/initiate-verification")
    Object initiateDomainVerification(@kh4("domain_id") UUID uuid, nv0<? super n55<DomainVerificationInitiateResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/invitations")
    Object inviteUser(@s30 InviteRequest inviteRequest, nv0<? super n55<InviteResponse>> nv0Var);

    @t62("api/v1/enterprise/domains/verifications")
    Object listDomainVerifications(nv0<? super n55<ListDomainVerificationsResponse>> nv0Var);

    @t62("api/v1/enterprise/seat-requests")
    Object listPendingSeatRequests(nv0<? super n55<PendingSeatRequestsResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/join-requests/delete")
    Object rejectJoinRequest(@s30 DeleteJoinRequestRequest deleteJoinRequestRequest, nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/enterprise/rejoin")
    Object rejoin(nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/consent/notice/release")
    Object releaseConsentNotice(@s30 ConsentNoticeRequest consentNoticeRequest, nv0<? super n55<ConsentNoticeReleaseResponse>> nv0Var);

    @yx0("api/v1/enterprise/members/{user_id}")
    Object removeMember(@kh4("user_id") UUID uuid, nv0<? super n55<Object>> nv0Var);

    @yx0("api/v1/enterprise/members/{user_id}/support")
    Object removeMemberSupport(@kh4("user_id") UUID uuid, @qx4("enterprise_id") UUID uuid2, nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/enterprise/seat-requests")
    Object requestFullSeat(nv0<? super n55<SeatRequestResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/invitations/resend")
    Object resendInvitations(@s30 ResendInvitationsRequest resendInvitationsRequest, nv0<? super n55<ResendInvitationsResponse>> nv0Var);

    @yx0("api/v1/enterprise/hipaa-baa")
    Object revokeEnterpriseHipaaBaa(nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @yx0("api/v1/enterprise/invitations/{email}")
    Object revokeInvitation(@kh4("email") String str, @s30 RevokeInvitationRequest revokeInvitationRequest, nv0<? super n55<Object>> nv0Var);

    @yx0("api/v1/enterprise/invitations/{email}/support")
    Object revokeInvitationSupport(@kh4("email") String str, @qx4("enterprise_id") UUID uuid, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/self-invite")
    Object selfInvite(@s30 SelfInviteRequest selfInviteRequest, nv0<? super n55<SelfInviteResponse>> nv0Var);

    @lc4("api/v1/enterprise/audit-log-streaming/setup")
    Object setupAuditLogStreaming(nv0<? super n55<AuditLogStreamingPortalLinkResponse>> nv0Var);

    @t62("api/v1/enterprise/scim")
    Object setupScim(nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/enterprise/sso")
    Object setupSso(nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/hipaa-baa")
    Object signEnterpriseHipaaBaa(@s30 SignHipaaBaaRequest signHipaaBaaRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/enterprise/members/{user_id}/notetaker-data-erasure")
    Object startMemberNotetakerErasure(@kh4("user_id") UUID uuid, @s30 AdminNotetakerErasureRequest adminNotetakerErasureRequest, nv0<? super n55<ErasureStartResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/enterprise/audit-log-streaming/retention")
    Object updateAuditLogStreamingRetention(@s30 UpdateAuditLogRetentionRequest updateAuditLogRetentionRequest, nv0<? super n55<AuditLogStreamingStatusResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/enterprise/domains/{domain_id}/capture-policy")
    Object updateDomainCapturePolicy(@kh4("domain_id") UUID uuid, @s30 UpdateDomainCapturePolicyRequest updateDomainCapturePolicyRequest, nv0<? super n55<DomainVerificationStatus>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/enterprise")
    Object updateEnterprise(@s30 UpdateEnterpriseRequest updateEnterpriseRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/enterprise/settings")
    Object updateEnterpriseSettings(@s30 UpdateEnterpriseSettingsRequest updateEnterpriseSettingsRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/enterprise/members/{user_id}")
    Object updateMemberRole(@kh4("user_id") UUID uuid, @s30 UpdateMemberRoleRequest updateMemberRoleRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/enterprise/members/{user_id}/support")
    Object updateMemberRoleSupport(@kh4("user_id") UUID uuid, @qx4("enterprise_id") UUID uuid2, @s30 UpdateMemberRoleRequest updateMemberRoleRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/enterprise/notification-preferences")
    Object updateNotificationPreferences(@s30 UpdateAdminNotificationPreferencesRequest updateAdminNotificationPreferencesRequest, nv0<? super n55<AdminNotificationPreferencesResponse>> nv0Var);

    @lc4("api/v1/enterprise/workos/webhook")
    Object workosWebhook(nv0<? super n55<Object>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/EntitlementsApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.UserEntitlementsResponse;
import kotlin.Metadata;
import p000.n55;
import p000.nv0;
import p000.t62;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/EntitlementsApi;", "", "Ln55;", "Lcom/wispr/flow/openapi/models/UserEntitlementsResponse;", "getUserEntitlements", "(Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface EntitlementsApi {
    @t62("api/v1/entitlements")
    Object getUserEntitlements(nv0<? super n55<UserEntitlementsResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/FlowLensApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.UploadFlowLensHistoryRequest;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/FlowLensApi;", "", "Lcom/wispr/flow/openapi/models/UploadFlowLensHistoryRequest;", "uploadFlowLensHistoryRequest", "Ln55;", "uploadFlowLens", "(Lcom/wispr/flow/openapi/models/UploadFlowLensHistoryRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface FlowLensApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/flow_lens/upload")
    Object uploadFlowLens(@s30 UploadFlowLensHistoryRequest uploadFlowLensHistoryRequest, nv0<? super n55<Object>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/FoldersApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.AddFolderGrantRequest;
import com.wispr.flow.openapi.models.AddFolderGrantResponse;
import com.wispr.flow.openapi.models.AddFolderMeetingRequest;
import com.wispr.flow.openapi.models.AddFolderMeetingResponse;
import com.wispr.flow.openapi.models.AddFolderMembersRequest;
import com.wispr.flow.openapi.models.AddFolderMembersResponse;
import com.wispr.flow.openapi.models.CreateDomainRuleRequest;
import com.wispr.flow.openapi.models.CreateDomainRuleResponse;
import com.wispr.flow.openapi.models.CreateFolderRequest;
import com.wispr.flow.openapi.models.CreateFolderResponse;
import com.wispr.flow.openapi.models.CreateMeetingRuleRequest;
import com.wispr.flow.openapi.models.CreateMeetingRuleResponse;
import com.wispr.flow.openapi.models.CreateSeriesRuleRequest;
import com.wispr.flow.openapi.models.CreateSeriesRuleResponse;
import com.wispr.flow.openapi.models.FolderGrantTargetsResponse;
import com.wispr.flow.openapi.models.FolderListResponse;
import com.wispr.flow.openapi.models.FolderMeetingListResponse;
import com.wispr.flow.openapi.models.FolderMemberListResponse;
import com.wispr.flow.openapi.models.MeetingRuleDomainResponse;
import com.wispr.flow.openapi.models.MeetingRuleListResponse;
import com.wispr.flow.openapi.models.RemoveFolderMeetingResponse;
import com.wispr.flow.openapi.models.UpdateFolderRequest;
import com.wispr.flow.openapi.models.UpdateFolderResponse;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.AbstractC3261a;
import p000.kc4;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;
import p000.yu2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001VJ*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\tJ*\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u000b\u001a\u00020\nH§@¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0010\u001a\u00020\u000fH§@¢\u0006\u0004\b\u0012\u0010\u0013J*\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0015\u001a\u00020\u0014H§@¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00062\b\b\u0001\u0010\u001a\u001a\u00020\u0019H§@¢\u0006\u0004\b\u001c\u0010\u001dJ*\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u001f\u001a\u00020\u001eH§@¢\u0006\u0004\b!\u0010\"J*\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010$\u001a\u00020#H§@¢\u0006\u0004\b&\u0010'J \u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b)\u0010*J4\u0010/\u001a\b\u0012\u0004\u0012\u00020(0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010,\u001a\u00020+2\b\b\u0001\u0010.\u001a\u00020-H§@¢\u0006\u0004\b/\u00100J \u00103\u001a\b\u0012\u0004\u0012\u0002020\u00062\b\b\u0001\u00101\u001a\u00020\u0002H§@¢\u0006\u0004\b3\u0010*J \u00104\u001a\b\u0012\u0004\u0012\u00020(0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b4\u0010*J\u0016\u00106\u001a\b\u0012\u0004\u0012\u0002050\u0006H§@¢\u0006\u0004\b6\u00107JD\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u00109\u001a\u0004\u0018\u0001082\n\b\u0003\u0010:\u001a\u0004\u0018\u00010-2\n\b\u0003\u0010<\u001a\u0004\u0018\u00010;H§@¢\u0006\u0004\b>\u0010?J \u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\bA\u0010*J\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00020B0\u0006H§@¢\u0006\u0004\bC\u00107J4\u0010G\u001a\b\u0012\u0004\u0012\u00020F0\u00062\n\b\u0003\u0010.\u001a\u0004\u0018\u00010-2\u0010\b\u0003\u0010E\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010DH§@¢\u0006\u0004\bG\u0010HJ*\u0010J\u001a\b\u0012\u0004\u0012\u00020(0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010I\u001a\u00020\u0002H§@¢\u0006\u0004\bJ\u0010KJ*\u0010M\u001a\b\u0012\u0004\u0012\u00020L0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u00101\u001a\u00020\u0002H§@¢\u0006\u0004\bM\u0010KJ*\u0010O\u001a\b\u0012\u0004\u0012\u00020(0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010N\u001a\u00020-H§@¢\u0006\u0004\bO\u0010PJ*\u0010T\u001a\b\u0012\u0004\u0012\u00020S0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010R\u001a\u00020QH§@¢\u0006\u0004\bT\u0010U¨\u0006WÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/FoldersApi;", "", "Ljava/util/UUID;", "folderId", "Lcom/wispr/flow/openapi/models/AddFolderGrantRequest;", "addFolderGrantRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/AddFolderGrantResponse;", "addFolderGrant", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/AddFolderGrantRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AddFolderMeetingRequest;", "addFolderMeetingRequest", "Lcom/wispr/flow/openapi/models/AddFolderMeetingResponse;", "addFolderMeeting", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/AddFolderMeetingRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AddFolderMembersRequest;", "addFolderMembersRequest", "Lcom/wispr/flow/openapi/models/AddFolderMembersResponse;", "addFolderMembers", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/AddFolderMembersRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CreateDomainRuleRequest;", "createDomainRuleRequest", "Lcom/wispr/flow/openapi/models/CreateDomainRuleResponse;", "createDomainRule", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/CreateDomainRuleRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CreateFolderRequest;", "createFolderRequest", "Lcom/wispr/flow/openapi/models/CreateFolderResponse;", "createFolder", "(Lcom/wispr/flow/openapi/models/CreateFolderRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CreateMeetingRuleRequest;", "createMeetingRuleRequest", "Lcom/wispr/flow/openapi/models/CreateMeetingRuleResponse;", "createMeetingRule", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/CreateMeetingRuleRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CreateSeriesRuleRequest;", "createSeriesRuleRequest", "Lcom/wispr/flow/openapi/models/CreateSeriesRuleResponse;", "createSeriesRule", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/CreateSeriesRuleRequest;Lnv0;)Ljava/lang/Object;", "", "deleteFolder", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/apis/FoldersApi$KindDeleteMeetingRule;", "kind", "", "matchValue", "deleteMeetingRule", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/apis/FoldersApi$KindDeleteMeetingRule;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "meetingId", "Lcom/wispr/flow/openapi/models/MeetingRuleDomainResponse;", "getMeetingRuleDomain", "leaveFolder", "Lcom/wispr/flow/openapi/models/FolderGrantTargetsResponse;", "listFolderGrantTargets", "(Lnv0;)Ljava/lang/Object;", "", "limit", "cursor", "", "supportsNameChips", "Lcom/wispr/flow/openapi/models/FolderMeetingListResponse;", "listFolderMeetings", "(Ljava/util/UUID;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/FolderMemberListResponse;", "listFolderMembers", "Lcom/wispr/flow/openapi/models/FolderListResponse;", "listFolders", "", "kinds", "Lcom/wispr/flow/openapi/models/MeetingRuleListResponse;", "listMeetingRules", "(Ljava/lang/String;Ljava/util/List;Lnv0;)Ljava/lang/Object;", "grantId", "removeFolderGrant", "(Ljava/util/UUID;Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/RemoveFolderMeetingResponse;", "removeFolderMeeting", "userId", "removeFolderMember", "(Ljava/util/UUID;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateFolderRequest;", "updateFolderRequest", "Lcom/wispr/flow/openapi/models/UpdateFolderResponse;", "updateFolder", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdateFolderRequest;Lnv0;)Ljava/lang/Object;", "KindDeleteMeetingRule", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface FoldersApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/FoldersApi$KindDeleteMeetingRule;", "", "CalendarEvent", "RecurringSeries", "AttendeeDomain", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class KindDeleteMeetingRule {

        @yu2(name = "attendee_domain")
        public static final KindDeleteMeetingRule AttendeeDomain;

        @yu2(name = "calendar_event")
        public static final KindDeleteMeetingRule CalendarEvent;

        @yu2(name = "recurring_series")
        public static final KindDeleteMeetingRule RecurringSeries;

        /* renamed from: e */
        public static final /* synthetic */ KindDeleteMeetingRule[] f13018e;

        /* renamed from: d */
        public final String f13019d;

        static {
            KindDeleteMeetingRule kindDeleteMeetingRule = new KindDeleteMeetingRule("CalendarEvent", 0, "calendar_event");
            CalendarEvent = kindDeleteMeetingRule;
            KindDeleteMeetingRule kindDeleteMeetingRule2 = new KindDeleteMeetingRule("RecurringSeries", 1, "recurring_series");
            RecurringSeries = kindDeleteMeetingRule2;
            KindDeleteMeetingRule kindDeleteMeetingRule3 = new KindDeleteMeetingRule("AttendeeDomain", 2, "attendee_domain");
            AttendeeDomain = kindDeleteMeetingRule3;
            KindDeleteMeetingRule[] kindDeleteMeetingRuleArr = {kindDeleteMeetingRule, kindDeleteMeetingRule2, kindDeleteMeetingRule3};
            f13018e = kindDeleteMeetingRuleArr;
            AbstractC3261a.m14855a(kindDeleteMeetingRuleArr);
        }

        public KindDeleteMeetingRule(String str, int i, String str2) {
            this.f13019d = str2;
        }

        public static KindDeleteMeetingRule valueOf(String str) {
            return (KindDeleteMeetingRule) Enum.valueOf(KindDeleteMeetingRule.class, str);
        }

        public static KindDeleteMeetingRule[] values() {
            return (KindDeleteMeetingRule[]) f13018e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13019d.toString();
        }
    }

    static /* synthetic */ Object listFolderMeetings$default(FoldersApi foldersApi, UUID uuid, Integer num, String str, Boolean bool, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: listFolderMeetings");
            return null;
        }
        if ((i & 2) != 0) {
            num = 20;
        }
        Integer num2 = num;
        String str2 = (i & 4) != 0 ? null : str;
        if ((i & 8) != 0) {
            bool = Boolean.FALSE;
        }
        return foldersApi.listFolderMeetings(uuid, num2, str2, bool, nv0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object listMeetingRules$default(FoldersApi foldersApi, String str, List list, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: listMeetingRules");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            list = null;
        }
        return foldersApi.listMeetingRules(str, list, nv0Var);
    }

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/folders/{folder_id}/grants")
    Object addFolderGrant(@kh4("folder_id") UUID uuid, @s30 AddFolderGrantRequest addFolderGrantRequest, nv0<? super n55<AddFolderGrantResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/folders/{folder_id}/meetings")
    Object addFolderMeeting(@kh4("folder_id") UUID uuid, @s30 AddFolderMeetingRequest addFolderMeetingRequest, nv0<? super n55<AddFolderMeetingResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/folders/{folder_id}/members")
    Object addFolderMembers(@kh4("folder_id") UUID uuid, @s30 AddFolderMembersRequest addFolderMembersRequest, nv0<? super n55<AddFolderMembersResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/folders/{folder_id}/meeting-rules/domain")
    Object createDomainRule(@kh4("folder_id") UUID uuid, @s30 CreateDomainRuleRequest createDomainRuleRequest, nv0<? super n55<CreateDomainRuleResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/folders")
    Object createFolder(@s30 CreateFolderRequest createFolderRequest, nv0<? super n55<CreateFolderResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/folders/{folder_id}/meeting-rules")
    Object createMeetingRule(@kh4("folder_id") UUID uuid, @s30 CreateMeetingRuleRequest createMeetingRuleRequest, nv0<? super n55<CreateMeetingRuleResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/folders/{folder_id}/meeting-rules/series")
    Object createSeriesRule(@kh4("folder_id") UUID uuid, @s30 CreateSeriesRuleRequest createSeriesRuleRequest, nv0<? super n55<CreateSeriesRuleResponse>> nv0Var);

    @yx0("api/v1/folders/{folder_id}")
    Object deleteFolder(@kh4("folder_id") UUID uuid, nv0<? super n55<Unit>> nv0Var);

    @yx0("api/v1/folders/{folder_id}/meeting-rules")
    Object deleteMeetingRule(@kh4("folder_id") UUID uuid, @qx4("kind") KindDeleteMeetingRule kindDeleteMeetingRule, @qx4("match_value") String str, nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/folders/meeting-rule-domain")
    Object getMeetingRuleDomain(@qx4("meeting_id") UUID uuid, nv0<? super n55<MeetingRuleDomainResponse>> nv0Var);

    @lc4("api/v1/folders/{folder_id}/members/leave")
    Object leaveFolder(@kh4("folder_id") UUID uuid, nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/folders/grant-targets")
    Object listFolderGrantTargets(nv0<? super n55<FolderGrantTargetsResponse>> nv0Var);

    @t62("api/v1/folders/{folder_id}/meetings")
    Object listFolderMeetings(@kh4("folder_id") UUID uuid, @qx4("limit") Integer num, @qx4("cursor") String str, @qx4("supports_name_chips") Boolean bool, nv0<? super n55<FolderMeetingListResponse>> nv0Var);

    @t62("api/v1/folders/{folder_id}/members")
    Object listFolderMembers(@kh4("folder_id") UUID uuid, nv0<? super n55<FolderMemberListResponse>> nv0Var);

    @t62("api/v1/folders")
    Object listFolders(nv0<? super n55<FolderListResponse>> nv0Var);

    @t62("api/v1/folders/meeting-rules")
    Object listMeetingRules(@qx4("match_value") String str, @qx4("kinds") List<String> list, nv0<? super n55<MeetingRuleListResponse>> nv0Var);

    @yx0("api/v1/folders/{folder_id}/grants/{grant_id}")
    Object removeFolderGrant(@kh4("folder_id") UUID uuid, @kh4("grant_id") UUID uuid2, nv0<? super n55<Unit>> nv0Var);

    @yx0("api/v1/folders/{folder_id}/meetings/{meeting_id}")
    Object removeFolderMeeting(@kh4("folder_id") UUID uuid, @kh4("meeting_id") UUID uuid2, nv0<? super n55<RemoveFolderMeetingResponse>> nv0Var);

    @yx0("api/v1/folders/{folder_id}/members/{user_id}")
    Object removeFolderMember(@kh4("folder_id") UUID uuid, @kh4("user_id") String str, nv0<? super n55<Unit>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/folders/{folder_id}")
    Object updateFolder(@kh4("folder_id") UUID uuid, @s30 UpdateFolderRequest updateFolderRequest, nv0<? super n55<UpdateFolderResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/GeoApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.GeoResponse;
import java.util.List;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.t62;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002H§@¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0004J\u001c\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0002H§@¢\u0006\u0004\b\t\u0010\u0004J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002H§@¢\u0006\u0004\b\n\u0010\u0004¨\u0006\u000bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/GeoApi;", "", "Ln55;", "getBase10Server", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/GeoResponse;", "getGeo", "", "", "getGrpcServerList", "postBase10Server", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface GeoApi {
    @t62("geo/base10")
    Object getBase10Server(nv0<? super n55<Object>> nv0Var);

    @t62("geo")
    Object getGeo(nv0<? super n55<GeoResponse>> nv0Var);

    @t62("geo/base10/grpc-servers")
    Object getGrpcServerList(nv0<? super n55<List<String>>> nv0Var);

    @lc4("geo/base10")
    Object postBase10Server(nv0<? super n55<Object>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/HistoryApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.AttributionPlatform;
import com.wispr.flow.openapi.models.ContextStatsResponse;
import com.wispr.flow.openapi.models.EnterprisePodiumsResponse;
import com.wispr.flow.openapi.models.EnterpriseSortBy;
import com.wispr.flow.openapi.models.EnterpriseSortOrder;
import com.wispr.flow.openapi.models.EnterpriseUsageOmit;
import com.wispr.flow.openapi.models.EnterpriseUsageResponse;
import com.wispr.flow.openapi.models.EnterpriseWeeklyRanksResponse;
import com.wispr.flow.openapi.models.HistoryFeedbackRequest;
import com.wispr.flow.openapi.models.OverwriteHistoryStatsRequest;
import com.wispr.flow.openapi.models.UploadHistoryRequest;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H§@¢\u0006\u0004\b\b\u0010\tJd\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00042\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\b\u0003\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H§@¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0004H§@¢\u0006\u0004\b\u001a\u0010\tJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0004H§@¢\u0006\u0004\b\u001c\u0010\tJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b\u001d\u0010\tJ \u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u001f\u001a\u00020\u001eH§@¢\u0006\u0004\b \u0010!J,\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010#\u001a\u00020\"2\n\b\u0003\u0010%\u001a\u0004\u0018\u00010$H§@¢\u0006\u0004\b&\u0010'J \u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010(\u001a\u00020\u000eH§@¢\u0006\u0004\b)\u0010*¨\u0006+À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/HistoryApi;", "", "Lcom/wispr/flow/openapi/models/HistoryFeedbackRequest;", "historyFeedbackRequest", "Ln55;", "feedbackHistory", "(Lcom/wispr/flow/openapi/models/HistoryFeedbackRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ContextStatsResponse;", "getContextStats", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/EnterpriseSortBy;", "sortBy", "Lcom/wispr/flow/openapi/models/EnterpriseSortOrder;", "order", "", "offset", "limit", "", "sortNearUser", "", "Lcom/wispr/flow/openapi/models/EnterpriseUsageOmit;", "omit", "Lcom/wispr/flow/openapi/models/EnterpriseUsageResponse;", "getEnterpriseHistoryStats", "(Lcom/wispr/flow/openapi/models/EnterpriseSortBy;Lcom/wispr/flow/openapi/models/EnterpriseSortOrder;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/EnterprisePodiumsResponse;", "getEnterprisePodiums", "Lcom/wispr/flow/openapi/models/EnterpriseWeeklyRanksResponse;", "getEnterpriseWeeklyRanks", "getHistoryStats", "Lcom/wispr/flow/openapi/models/OverwriteHistoryStatsRequest;", "overwriteHistoryStatsRequest", "overwriteHistoryStats", "(Lcom/wispr/flow/openapi/models/OverwriteHistoryStatsRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UploadHistoryRequest;", "uploadHistoryRequest", "Lcom/wispr/flow/openapi/models/AttributionPlatform;", "platform", "uploadHistory", "(Lcom/wispr/flow/openapi/models/UploadHistoryRequest;Lcom/wispr/flow/openapi/models/AttributionPlatform;Lnv0;)Ljava/lang/Object;", "wordsThisWeek", "writeMobileWordsThisWeek", "(ILnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface HistoryApi {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getEnterpriseHistoryStats$default(HistoryApi historyApi, EnterpriseSortBy enterpriseSortBy, EnterpriseSortOrder enterpriseSortOrder, Integer num, Integer num2, String str, List list, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getEnterpriseHistoryStats");
            return null;
        }
        if ((i & 1) != 0) {
            enterpriseSortBy = null;
        }
        if ((i & 2) != 0) {
            enterpriseSortOrder = null;
        }
        if ((i & 4) != 0) {
            num = 0;
        }
        if ((i & 8) != 0) {
            num2 = null;
        }
        if ((i & 16) != 0) {
            str = null;
        }
        if ((i & 32) != 0) {
            list = new ArrayList();
        }
        return historyApi.getEnterpriseHistoryStats(enterpriseSortBy, enterpriseSortOrder, num, num2, str, list, nv0Var);
    }

    static /* synthetic */ Object uploadHistory$default(HistoryApi historyApi, UploadHistoryRequest uploadHistoryRequest, AttributionPlatform attributionPlatform, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: uploadHistory");
            return null;
        }
        if ((i & 2) != 0) {
            attributionPlatform = null;
        }
        return historyApi.uploadHistory(uploadHistoryRequest, attributionPlatform, nv0Var);
    }

    @xb2({"Content-Type: application/json"})
    @lc4("history/report")
    Object feedbackHistory(@s30 HistoryFeedbackRequest historyFeedbackRequest, nv0<? super n55<Object>> nv0Var);

    @t62("history/context-stats")
    Object getContextStats(nv0<? super n55<ContextStatsResponse>> nv0Var);

    @t62("history/stats/enterprise")
    Object getEnterpriseHistoryStats(@qx4("sort_by") EnterpriseSortBy enterpriseSortBy, @qx4("order") EnterpriseSortOrder enterpriseSortOrder, @qx4("offset") Integer num, @qx4("limit") Integer num2, @qx4("sort_near_user") String str, @qx4("omit") List<EnterpriseUsageOmit> list, nv0<? super n55<EnterpriseUsageResponse>> nv0Var);

    @t62("history/stats/enterprise/podiums")
    Object getEnterprisePodiums(nv0<? super n55<EnterprisePodiumsResponse>> nv0Var);

    @t62("history/stats/enterprise/weekly-ranks")
    Object getEnterpriseWeeklyRanks(nv0<? super n55<EnterpriseWeeklyRanksResponse>> nv0Var);

    @t62("history/stats")
    Object getHistoryStats(nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("history/stats")
    Object overwriteHistoryStats(@s30 OverwriteHistoryStatsRequest overwriteHistoryStatsRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("history/upload")
    Object uploadHistory(@s30 UploadHistoryRequest uploadHistoryRequest, @qx4("platform") AttributionPlatform attributionPlatform, nv0<? super n55<Object>> nv0Var);

    @lc4("history/mobile-words-this-week")
    Object writeMobileWordsThisWeek(@qx4("words_this_week") int i, nv0<? super n55<Object>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/IncidentsApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.IncidentStatusResponse;
import kotlin.Metadata;
import p000.n55;
import p000.nv0;
import p000.t62;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/IncidentsApi;", "", "Ln55;", "Lcom/wispr/flow/openapi/models/IncidentStatusResponse;", "getIncidentStatus", "(Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface IncidentsApi {
    @t62("api/v1/incidents/status")
    Object getIncidentStatus(nv0<? super n55<IncidentStatusResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/InsightsApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.HeatmapResponse;
import com.wispr.flow.openapi.models.InsightsResponse;
import com.wispr.flow.openapi.models.StatsBackfillRequest;
import java.time.LocalDate;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J.\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004H§@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/InsightsApi;", "", "Lcom/wispr/flow/openapi/models/StatsBackfillRequest;", "statsBackfillRequest", "Ln55;", "desktopCorrectionsBackfill", "(Lcom/wispr/flow/openapi/models/StatsBackfillRequest;Lnv0;)Ljava/lang/Object;", "Ljava/time/LocalDate;", "since", "until", "Lcom/wispr/flow/openapi/models/HeatmapResponse;", "getHeatmap", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/InsightsResponse;", "getInsights", "(Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface InsightsApi {
    static /* synthetic */ Object getHeatmap$default(InsightsApi insightsApi, LocalDate localDate, LocalDate localDate2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getHeatmap");
            return null;
        }
        if ((i & 1) != 0) {
            localDate = null;
        }
        if ((i & 2) != 0) {
            localDate2 = null;
        }
        return insightsApi.getHeatmap(localDate, localDate2, nv0Var);
    }

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/insights/desktop-corrections-backfill")
    Object desktopCorrectionsBackfill(@s30 StatsBackfillRequest statsBackfillRequest, nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/insights/heatmap")
    Object getHeatmap(@qx4("since") LocalDate localDate, @qx4("until") LocalDate localDate2, nv0<? super n55<HeatmapResponse>> nv0Var);

    @t62("api/v1/insights")
    Object getInsights(nv0<? super n55<InsightsResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/InstructHistoryApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.UploadInstructHistoryRequest;
import com.wispr.flow.openapi.models.UploadInstructHistoryResponse;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/InstructHistoryApi;", "", "Lcom/wispr/flow/openapi/models/UploadInstructHistoryRequest;", "uploadInstructHistoryRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/UploadInstructHistoryResponse;", "uploadInstructHistory", "(Lcom/wispr/flow/openapi/models/UploadInstructHistoryRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface InstructHistoryApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/instruct_history/upload")
    Object uploadInstructHistory(@s30 UploadInstructHistoryRequest uploadInstructHistoryRequest, nv0<? super n55<UploadInstructHistoryResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/InternalApi.java =====
package com.wispr.flow.openapi.apis;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.data.onboarding.OnboardingAnswerKeys;
import com.wispr.flow.openapi.models.AddBlockedDomainRequest;
import com.wispr.flow.openapi.models.AddBlockedDomainResponse;
import com.wispr.flow.openapi.models.AddEnterpriseDomainRequest;
import com.wispr.flow.openapi.models.AddEnterpriseDomainResponse;
import com.wispr.flow.openapi.models.AddUsersToEnterpriseRequest;
import com.wispr.flow.openapi.models.AddUsersToEnterpriseResponse;
import com.wispr.flow.openapi.models.AdminApplyReferralRequest;
import com.wispr.flow.openapi.models.AdminApplyReferralResponse;
import com.wispr.flow.openapi.models.AdminMemoryListRequest;
import com.wispr.flow.openapi.models.AdminMemoryListResponse;
import com.wispr.flow.openapi.models.AdminMemorySearchRequest;
import com.wispr.flow.openapi.models.AdminMemorySearchResponse;
import com.wispr.flow.openapi.models.AdminUpdateStripeCustomerIdRequest;
import com.wispr.flow.openapi.models.AdminUpdateStripeCustomerIdResponse;
import com.wispr.flow.openapi.models.AdminUserLookupResponse;
import com.wispr.flow.openapi.models.AllEnterprisesResponse;
import com.wispr.flow.openapi.models.BlockedDomainsListResponse;
import com.wispr.flow.openapi.models.BulkProvisionUserTrialEndRequest;
import com.wispr.flow.openapi.models.BulkUpdateUserTrialEndRequest;
import com.wispr.flow.openapi.models.BulkUpdateUserTrialEndResponse;
import com.wispr.flow.openapi.models.CampaignListItem;
import com.wispr.flow.openapi.models.CampaignListResponse;
import com.wispr.flow.openapi.models.CodeListItem;
import com.wispr.flow.openapi.models.CodeListResponse;
import com.wispr.flow.openapi.models.CommitRequest;
import com.wispr.flow.openapi.models.CommitResponse;
import com.wispr.flow.openapi.models.ConsensusPreviewRequest;
import com.wispr.flow.openapi.models.ConsensusPreviewResponse;
import com.wispr.flow.openapi.models.CreateCampaignRequest;
import com.wispr.flow.openapi.models.CreateCodesRequest;
import com.wispr.flow.openapi.models.CreateCodesResponse;
import com.wispr.flow.openapi.models.CreateEnterpriseFromAdminRequest;
import com.wispr.flow.openapi.models.CreateEnterprisePilotRequest;
import com.wispr.flow.openapi.models.CreateSalesLedEnterpriseCustomBillingRequest;
import com.wispr.flow.openapi.models.CreateSalesLedEnterpriseRequest;
import com.wispr.flow.openapi.models.CreateSalesLedEnterpriseResponse;
import com.wispr.flow.openapi.models.DirectorySyncPreview;
import com.wispr.flow.openapi.models.DirectorySyncStartedResponse;
import com.wispr.flow.openapi.models.DisbandEnterpriseRequest;
import com.wispr.flow.openapi.models.DisbandEnterpriseResponse;
import com.wispr.flow.openapi.models.DomainVerificationInitiateResponse;
import com.wispr.flow.openapi.models.DomainVerificationStatus;
import com.wispr.flow.openapi.models.EnterpriseBillingConfigCreate;
import com.wispr.flow.openapi.models.EnterpriseBillingConfigListResponse;
import com.wispr.flow.openapi.models.EnterpriseBillingConfigResponse;
import com.wispr.flow.openapi.models.EnterpriseBillingConfigUpdate;
import com.wispr.flow.openapi.models.EnterpriseDetailsResponse;
import com.wispr.flow.openapi.models.EnterpriseMembersResponse;
import com.wispr.flow.openapi.models.EnterprisePilotsResponse;
import com.wispr.flow.openapi.models.EnterpriseRole;
import com.wispr.flow.openapi.models.ExtensionBundleResponse;
import com.wispr.flow.openapi.models.FlowStateMonthSummaryResponse;
import com.wispr.flow.openapi.models.FlowStatePreviewRequest;
import com.wispr.flow.openapi.models.FlowStateProfilePreviewResponse;
import com.wispr.flow.openapi.models.GenerateAndSendFlowStateRequest;
import com.wispr.flow.openapi.models.GenerateFlowStateRequest;
import com.wispr.flow.openapi.models.InternalCostCenterProvisionPreviewResponse;
import com.wispr.flow.openapi.models.InternalCostCenterProvisionRequest;
import com.wispr.flow.openapi.models.InternalCostCenterProvisionResponse;
import com.wispr.flow.openapi.models.ListCostCentersResponse;
import com.wispr.flow.openapi.models.ListOperationsResponse;
import com.wispr.flow.openapi.models.ListRecentInvoicesResponse;
import com.wispr.flow.openapi.models.LiveSpeakerReplayResponse;
import com.wispr.flow.openapi.models.LiveTimingRunResponse;
import com.wispr.flow.openapi.models.LiveTimingWindowResponse;
import com.wispr.flow.openapi.models.MarketingJobResponse;
import com.wispr.flow.openapi.models.MarketingJobStatusResponse;
import com.wispr.flow.openapi.models.MeetingAttributionGtDiscardResponse;
import com.wispr.flow.openapi.models.MeetingAttributionGtDocumentResponse;
import com.wispr.flow.openapi.models.MeetingAttributionGtExportResponse;
import com.wispr.flow.openapi.models.MeetingAttributionGtFinalizeRequest;
import com.wispr.flow.openapi.models.MeetingAttributionGtFinalizeResponse;
import com.wispr.flow.openapi.models.MeetingAttributionGtKeywordsRequest;
import com.wispr.flow.openapi.models.MeetingAttributionGtKeywordsResponse;
import com.wispr.flow.openapi.models.MeetingAttributionGtLeaderboardResponse;
import com.wispr.flow.openapi.models.MeetingAttributionGtPrefillResponse;
import com.wispr.flow.openapi.models.MeetingAttributionGtSaveRequest;
import com.wispr.flow.openapi.models.MeetingAttributionGtSaveResponse;
import com.wispr.flow.openapi.models.MeetingAttributionJobRerunRequest;
import com.wispr.flow.openapi.models.MeetingAttributionJobRerunResponse;
import com.wispr.flow.openapi.models.MeetingAttributionJobsResponse;
import com.wispr.flow.openapi.models.MeetingAttributionTurnPreferenceResponse;
import com.wispr.flow.openapi.models.MeetingAttributionTurnPreferenceResultsResponse;
import com.wispr.flow.openapi.models.MeetingAttributionTurnPreferenceVotesRequest;
import com.wispr.flow.openapi.models.MeetingAudioUrlResponse;
import com.wispr.flow.openapi.models.MeetingSpeakerMapResponse;
import com.wispr.flow.openapi.models.PendingInvoiceResponse;
import com.wispr.flow.openapi.models.PreviewRequest;
import com.wispr.flow.openapi.models.PreviewResponse;
import com.wispr.flow.openapi.models.ProviderArtifactsResponse;
import com.wispr.flow.openapi.models.PublicAPIPolicy;
import com.wispr.flow.openapi.models.PublicDomainsListResponse;
import com.wispr.flow.openapi.models.ReactivateEnterprisePilotRequest;
import com.wispr.flow.openapi.models.RedemptionListResponse;
import com.wispr.flow.openapi.models.RelabelerComparisonResponse;
import com.wispr.flow.openapi.models.RelabelerInventoryResponse;
import com.wispr.flow.openapi.models.RelabelerReplayResponse;
import com.wispr.flow.openapi.models.RemoveUsersFromEnterpriseRequest;
import com.wispr.flow.openapi.models.RemoveUsersFromEnterpriseResponse;
import com.wispr.flow.openapi.models.RevokeSalesOwnedAccessResponse;
import com.wispr.flow.openapi.models.SendFlowStateRequest;
import com.wispr.flow.openapi.models.SendInvoiceRequest;
import com.wispr.flow.openapi.models.SendInvoiceResponse;
import com.wispr.flow.openapi.models.SetEnterpriseSuperadminRequest;
import com.wispr.flow.openapi.models.SetEnterpriseSuperadminResponse;
import com.wispr.flow.openapi.models.ShippedAttributionResponse;
import com.wispr.flow.openapi.models.SyncDomainsToWorkosResponse;
import com.wispr.flow.openapi.models.ToggleDomainDeletedRequest;
import com.wispr.flow.openapi.models.ToggleDomainDeletedResponse;
import com.wispr.flow.openapi.models.UniversityDomainsListResponse;
import com.wispr.flow.openapi.models.UpdateCampaignRequest;
import com.wispr.flow.openapi.models.UpdateEnterpriseGatesRequest;
import com.wispr.flow.openapi.models.UpdateEnterpriseNameRequest;
import com.wispr.flow.openapi.models.UpdateEnterpriseNameResponse;
import com.wispr.flow.openapi.models.UpdateEnterpriseSettingsRequest;
import com.wispr.flow.openapi.models.UpdateNotetakerEntitlementsRequest;
import com.wispr.flow.openapi.models.UpdateNotetakerEntitlementsResponse;
import com.wispr.flow.openapi.models.UpdatePilotEndRequest;
import com.wispr.flow.openapi.models.UpdatePilotEndResponse;
import com.wispr.flow.openapi.models.UpdatePreserveContractedSeatsRequest;
import com.wispr.flow.openapi.models.UpdatePublicAPIPolicyRequest;
import com.wispr.flow.openapi.models.UpdateUserTrialEndRequest;
import com.wispr.flow.openapi.models.UpdateUserTrialEndResponse;
import com.wispr.flow.openapi.models.UpdateUsersRoleRequest;
import com.wispr.flow.openapi.models.UpdateUsersRoleResponse;
import com.wispr.flow.openapi.models.UpdateWorkosDirectoryIdRequest;
import com.wispr.flow.openapi.models.WeeklyStatsBatchLatestRunResponse;
import com.wispr.flow.openapi.models.WeeklyStatsBatchRunStatusResponse;
import com.wispr.flow.openapi.models.WeeklyStatsBatchTriggerAcceptedResponse;
import com.wispr.flow.openapi.models.WeeklyStatsBatchTriggerRequestBody;
import com.wispr.flow.openapi.models.WeeklyStatsBatchTriggerStatusResponse;
import com.wispr.flow.openapi.models.WeeklyStatsGenerateRequest;
import com.wispr.flow.openapi.models.WeeklyStatsGenerateResponse;
import com.wispr.flow.openapi.models.WeeklyStatsPreviewRequest;
import com.wispr.flow.openapi.models.WeeklyStatsPreviewResponse;
import com.wispr.flow.openapi.models.WeeklyStatsSendTestRequest;
import com.wispr.flow.openapi.models.WeeklyStatsSendTestResponse;
import com.wispr.flow.openapi.models.WorkosDirectoryStatusResponse;
import com.wispr.p010ui.accessibility.KeepAliveFirstTextInserter;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.AbstractC3261a;
import p000.gh4;
import p000.jx3;
import p000.kc4;
import p000.kh4;
import p000.lc4;
import p000.lx3;
import p000.mc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;
import p000.yu2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000Ä\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001:\n»\u0003¼\u0003½\u0003¾\u0003¿\u0003J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\nH§@¢\u0006\u0004\b\r\u0010\u000eJB\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0013H§@¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00042\b\b\u0001\u0010\u0018\u001a\u00020\u0017H§@¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00042\b\b\u0001\u0010\u001d\u001a\u00020\u001cH§@¢\u0006\u0004\b\u001f\u0010 J \u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00042\b\b\u0001\u0010\"\u001a\u00020!H§@¢\u0006\u0004\b$\u0010%J \u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00042\b\b\u0001\u0010'\u001a\u00020&H§@¢\u0006\u0004\b)\u0010*J \u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u00042\b\b\u0001\u0010,\u001a\u00020+H§@¢\u0006\u0004\b.\u0010/J \u00103\u001a\b\u0012\u0004\u0012\u0002020\u00042\b\b\u0001\u00101\u001a\u000200H§@¢\u0006\u0004\b3\u00104J \u00105\u001a\b\u0012\u0004\u0012\u0002020\u00042\b\b\u0001\u00101\u001a\u000200H§@¢\u0006\u0004\b5\u00104J \u00109\u001a\b\u0012\u0004\u0012\u0002080\u00042\b\b\u0001\u00107\u001a\u000206H§@¢\u0006\u0004\b9\u0010:J \u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00042\b\b\u0001\u0010<\u001a\u00020;H§@¢\u0006\u0004\b>\u0010?J \u0010B\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010A\u001a\u00020@H§@¢\u0006\u0004\bB\u0010CJ \u0010G\u001a\b\u0012\u0004\u0012\u00020F0\u00042\b\b\u0001\u0010E\u001a\u00020DH§@¢\u0006\u0004\bG\u0010HJ*\u0010M\u001a\b\u0012\u0004\u0012\u00020L0\u00042\b\b\u0001\u0010I\u001a\u00020\b2\b\b\u0001\u0010K\u001a\u00020JH§@¢\u0006\u0004\bM\u0010NJ \u0010R\u001a\b\u0012\u0004\u0012\u00020Q0\u00042\b\b\u0001\u0010P\u001a\u00020OH§@¢\u0006\u0004\bR\u0010SJ \u0010V\u001a\b\u0012\u0004\u0012\u00020Q0\u00042\b\b\u0001\u0010U\u001a\u00020TH§@¢\u0006\u0004\bV\u0010WJ \u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010X\u001a\u00020\bH§@¢\u0006\u0004\bY\u0010ZJ \u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010[\u001a\u00020\bH§@¢\u0006\u0004\b\\\u0010ZJ*\u0010a\u001a\b\u0012\u0004\u0012\u00020`0\u00042\b\b\u0001\u0010]\u001a\u00020\b2\b\b\u0001\u0010_\u001a\u00020^H§@¢\u0006\u0004\ba\u0010bJ \u0010e\u001a\b\u0012\u0004\u0012\u00020d0\u00042\b\b\u0001\u0010c\u001a\u00020!H§@¢\u0006\u0004\be\u0010%J \u0010f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010I\u001a\u00020\bH§@¢\u0006\u0004\bf\u0010ZJ*\u0010j\u001a\b\u0012\u0004\u0012\u00020i0\u00042\b\b\u0001\u0010]\u001a\u00020\b2\b\b\u0001\u0010h\u001a\u00020gH§@¢\u0006\u0004\bj\u0010kJ \u0010o\u001a\b\u0012\u0004\u0012\u00020n0\u00042\b\b\u0001\u0010m\u001a\u00020lH§@¢\u0006\u0004\bo\u0010pJ \u0010s\u001a\b\u0012\u0004\u0012\u00020n0\u00042\b\b\u0001\u0010r\u001a\u00020qH§@¢\u0006\u0004\bs\u0010tJ \u0010x\u001a\b\u0012\u0004\u0012\u00020w0\u00042\b\b\u0001\u0010v\u001a\u00020uH§@¢\u0006\u0004\bx\u0010yJ\u0016\u0010{\u001a\b\u0012\u0004\u0012\u00020z0\u0004H§@¢\u0006\u0004\b{\u0010|J \u0010~\u001a\b\u0012\u0004\u0012\u00020}0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b~\u0010ZJr\u0010\u0087\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\n\b\u0003\u0010\u007f\u001a\u0004\u0018\u00010^2\u000b\b\u0003\u0010\u0080\u0001\u001a\u0004\u0018\u00010^2\u000b\b\u0003\u0010\u0081\u0001\u001a\u0004\u0018\u00010!2\f\b\u0003\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u00012\f\b\u0003\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0013H§@¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J$\u0010\u008b\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010\u00042\t\b\u0001\u0010\u0089\u0001\u001a\u00020\bH§@¢\u0006\u0005\b\u008b\u0001\u0010ZJ&\u0010\u008f\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010\u00042\n\b\u0001\u0010\u008d\u0001\u001a\u00030\u008c\u0001H§@¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J1\u0010\u0095\u0001\u001a\t\u0012\u0005\u0012\u00030\u0094\u00010\u00042\n\b\u0001\u0010\u0092\u0001\u001a\u00030\u0091\u00012\t\b\u0001\u0010\u0093\u0001\u001a\u00020\u0011H§@¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J>\u0010\u0099\u0001\u001a\t\u0012\u0005\u0012\u00030\u0098\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\b2\u000b\b\u0003\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00112\u000b\b\u0003\u0010\u0089\u0001\u001a\u0004\u0018\u00010\bH§@¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J#\u0010\u009c\u0001\u001a\t\u0012\u0005\u0012\u00030\u009b\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\bH§@¢\u0006\u0005\b\u009c\u0001\u0010ZJ\u0019\u0010\u009e\u0001\u001a\t\u0012\u0005\u0012\u00030\u009d\u00010\u0004H§@¢\u0006\u0005\b\u009e\u0001\u0010|J:\u0010¢\u0001\u001a\t\u0012\u0005\u0012\u00030¡\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\b2\t\b\u0001\u0010\u009f\u0001\u001a\u00020!2\t\b\u0001\u0010 \u0001\u001a\u00020!H§@¢\u0006\u0006\b¢\u0001\u0010£\u0001J#\u0010¥\u0001\u001a\t\u0012\u0005\u0012\u00030¤\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\bH§@¢\u0006\u0005\b¥\u0001\u0010ZJ#\u0010§\u0001\u001a\t\u0012\u0005\u0012\u00030¦\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\bH§@¢\u0006\u0005\b§\u0001\u0010ZJ#\u0010©\u0001\u001a\t\u0012\u0005\u0012\u00030¨\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\bH§@¢\u0006\u0005\b©\u0001\u0010ZJ#\u0010ª\u0001\u001a\t\u0012\u0005\u0012\u00030¡\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\bH§@¢\u0006\u0005\bª\u0001\u0010ZJ1\u0010\u00ad\u0001\u001a\t\u0012\u0005\u0012\u00030¬\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\b2\u000b\b\u0003\u0010«\u0001\u001a\u0004\u0018\u00010!H§@¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J1\u0010¯\u0001\u001a\t\u0012\u0005\u0012\u00030¡\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\b2\u000b\b\u0003\u0010\u0089\u0001\u001a\u0004\u0018\u00010\bH§@¢\u0006\u0006\b¯\u0001\u0010°\u0001J#\u0010±\u0001\u001a\t\u0012\u0005\u0012\u00030¡\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\bH§@¢\u0006\u0005\b±\u0001\u0010ZJ#\u0010³\u0001\u001a\t\u0012\u0005\u0012\u00030²\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\bH§@¢\u0006\u0005\b³\u0001\u0010ZJ1\u0010¶\u0001\u001a\t\u0012\u0005\u0012\u00030µ\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\b2\u000b\b\u0003\u0010´\u0001\u001a\u0004\u0018\u00010!H§@¢\u0006\u0006\b¶\u0001\u0010®\u0001J1\u0010¸\u0001\u001a\t\u0012\u0005\u0012\u00030·\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\b2\u000b\b\u0003\u0010\u0089\u0001\u001a\u0004\u0018\u00010\bH§@¢\u0006\u0006\b¸\u0001\u0010°\u0001J#\u0010¹\u0001\u001a\t\u0012\u0005\u0012\u00030¡\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\bH§@¢\u0006\u0005\b¹\u0001\u0010ZJ#\u0010»\u0001\u001a\t\u0012\u0005\u0012\u00030º\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\bH§@¢\u0006\u0005\b»\u0001\u0010ZJ\u0019\u0010½\u0001\u001a\t\u0012\u0005\u0012\u00030¼\u00010\u0004H§@¢\u0006\u0005\b½\u0001\u0010|J2\u0010Á\u0001\u001a\t\u0012\u0005\u0012\u00030À\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\b2\f\b\u0003\u0010¿\u0001\u001a\u0005\u0018\u00010¾\u0001H§@¢\u0006\u0006\bÁ\u0001\u0010Â\u0001JX\u0010È\u0001\u001a\t\u0012\u0005\u0012\u00030Ç\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\b2\u000b\b\u0003\u0010Ã\u0001\u001a\u0004\u0018\u00010\b2\u000b\b\u0003\u0010Ä\u0001\u001a\u0004\u0018\u00010^2\u000b\b\u0003\u0010Å\u0001\u001a\u0004\u0018\u00010^2\u000b\b\u0003\u0010Æ\u0001\u001a\u0004\u0018\u00010^H§@¢\u0006\u0006\bÈ\u0001\u0010É\u0001J#\u0010Ë\u0001\u001a\t\u0012\u0005\u0012\u00030Ê\u00010\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0005\bË\u0001\u0010ZJ\"\u0010Ì\u0001\u001a\b\u0012\u0004\u0012\u00020F0\u00042\b\b\u0001\u0010I\u001a\u00020\bH§@¢\u0006\u0005\bÌ\u0001\u0010ZJ#\u0010Î\u0001\u001a\t\u0012\u0005\u0012\u00030Í\u00010\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0005\bÎ\u0001\u0010ZJ\u0019\u0010Ð\u0001\u001a\t\u0012\u0005\u0012\u00030Ï\u00010\u0004H§@¢\u0006\u0005\bÐ\u0001\u0010|J\u0019\u0010Ò\u0001\u001a\t\u0012\u0005\u0012\u00030Ñ\u00010\u0004H§@¢\u0006\u0005\bÒ\u0001\u0010|J$\u0010Õ\u0001\u001a\t\u0012\u0005\u0012\u00030Ô\u00010\u00042\t\b\u0001\u0010Ó\u0001\u001a\u00020\bH§@¢\u0006\u0005\bÕ\u0001\u0010ZJ$\u0010Ø\u0001\u001a\t\u0012\u0005\u0012\u00030×\u00010\u00042\t\b\u0001\u0010Ö\u0001\u001a\u00020\bH§@¢\u0006\u0005\bØ\u0001\u0010ZJ#\u0010Ú\u0001\u001a\t\u0012\u0005\u0012\u00030Ù\u00010\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0005\bÚ\u0001\u0010ZJ&\u0010Þ\u0001\u001a\t\u0012\u0005\u0012\u00030Ý\u00010\u00042\n\b\u0001\u0010Ü\u0001\u001a\u00030Û\u0001H§@¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J&\u0010â\u0001\u001a\t\u0012\u0005\u0012\u00030Ý\u00010\u00042\n\b\u0001\u0010á\u0001\u001a\u00030à\u0001H§@¢\u0006\u0006\bâ\u0001\u0010ã\u0001J$\u0010æ\u0001\u001a\t\u0012\u0005\u0012\u00030å\u00010\u00042\t\b\u0001\u0010ä\u0001\u001a\u00020\bH§@¢\u0006\u0005\bæ\u0001\u0010ZJ%\u0010é\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\n\b\u0001\u0010è\u0001\u001a\u00030ç\u0001H§@¢\u0006\u0006\bé\u0001\u0010ê\u0001J0\u0010î\u0001\u001a\t\u0012\u0005\u0012\u00030í\u00010\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\n\b\u0001\u0010ì\u0001\u001a\u00030ë\u0001H§@¢\u0006\u0006\bî\u0001\u0010ï\u0001J$\u0010ð\u0001\u001a\t\u0012\u0005\u0012\u00030å\u00010\u00042\t\b\u0001\u0010ä\u0001\u001a\u00020\bH§@¢\u0006\u0005\bð\u0001\u0010ZJ$\u0010ò\u0001\u001a\t\u0012\u0005\u0012\u00030ñ\u00010\u00042\t\b\u0001\u0010ä\u0001\u001a\u00020\bH§@¢\u0006\u0005\bò\u0001\u0010ZJ&\u0010ö\u0001\u001a\t\u0012\u0005\u0012\u00030õ\u00010\u00042\n\b\u0001\u0010ô\u0001\u001a\u00030ó\u0001H§@¢\u0006\u0006\bö\u0001\u0010÷\u0001J&\u0010ø\u0001\u001a\t\u0012\u0005\u0012\u00030õ\u00010\u00042\n\b\u0001\u0010ô\u0001\u001a\u00030ó\u0001H§@¢\u0006\u0006\bø\u0001\u0010÷\u0001J&\u0010ú\u0001\u001a\t\u0012\u0005\u0012\u00030ù\u00010\u00042\n\b\u0001\u0010ô\u0001\u001a\u00030ó\u0001H§@¢\u0006\u0006\bú\u0001\u0010÷\u0001J&\u0010û\u0001\u001a\t\u0012\u0005\u0012\u00030ù\u00010\u00042\n\b\u0001\u0010ô\u0001\u001a\u00030ó\u0001H§@¢\u0006\u0006\bû\u0001\u0010÷\u0001J/\u0010þ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\n\b\u0001\u0010ý\u0001\u001a\u00030ü\u0001H§@¢\u0006\u0006\bþ\u0001\u0010ÿ\u0001J/\u0010\u0082\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\n\b\u0001\u0010\u0081\u0002\u001a\u00030\u0080\u0002H§@¢\u0006\u0006\b\u0082\u0002\u0010\u0083\u0002J&\u0010\u0087\u0002\u001a\t\u0012\u0005\u0012\u00030\u0086\u00020\u00042\n\b\u0001\u0010\u0085\u0002\u001a\u00030\u0084\u0002H§@¢\u0006\u0006\b\u0087\u0002\u0010\u0088\u0002J\u0019\u0010\u008a\u0002\u001a\t\u0012\u0005\u0012\u00030\u0089\u00020\u0004H§@¢\u0006\u0005\b\u008a\u0002\u0010|J#\u0010\u008c\u0002\u001a\t\u0012\u0005\u0012\u00030\u008b\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0005\b\u008c\u0002\u0010ZJ#\u0010\u008d\u0002\u001a\t\u0012\u0005\u0012\u00030\u008b\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0005\b\u008d\u0002\u0010ZJA\u0010\u0091\u0002\u001a\t\u0012\u0005\u0012\u00030\u0090\u00020\u00042\n\b\u0003\u0010\u007f\u001a\u0004\u0018\u00010^2\u000b\b\u0003\u0010\u0080\u0001\u001a\u0004\u0018\u00010^2\f\b\u0003\u0010\u008f\u0002\u001a\u0005\u0018\u00010\u008e\u0002H§@¢\u0006\u0006\b\u0091\u0002\u0010\u0092\u0002JA\u0010\u0096\u0002\u001a\t\u0012\u0005\u0012\u00030\u0095\u00020\u00042\u000b\b\u0003\u0010\u0093\u0002\u001a\u0004\u0018\u00010!2\f\b\u0003\u0010\u0094\u0002\u001a\u0005\u0018\u00010\u0091\u00012\n\b\u0003\u0010\u007f\u001a\u0004\u0018\u00010^H§@¢\u0006\u0006\b\u0096\u0002\u0010\u0097\u0002J\u0019\u0010\u0099\u0002\u001a\t\u0012\u0005\u0012\u00030\u0098\u00020\u0004H§@¢\u0006\u0005\b\u0099\u0002\u0010|J\u0019\u0010\u009a\u0002\u001a\t\u0012\u0005\u0012\u00030\u0098\u00020\u0004H§@¢\u0006\u0005\b\u009a\u0002\u0010|J3\u0010\u009c\u0002\u001a\t\u0012\u0005\u0012\u00030\u009b\u00020\u00042\n\b\u0003\u0010\u007f\u001a\u0004\u0018\u00010^2\u000b\b\u0003\u0010\u0080\u0001\u001a\u0004\u0018\u00010^H§@¢\u0006\u0006\b\u009c\u0002\u0010\u009d\u0002J=\u0010\u009f\u0002\u001a\t\u0012\u0005\u0012\u00030\u009e\u00020\u00042\b\b\u0001\u0010I\u001a\u00020\b2\n\b\u0003\u0010\u007f\u001a\u0004\u0018\u00010^2\u000b\b\u0003\u0010\u0080\u0001\u001a\u0004\u0018\u00010^H§@¢\u0006\u0006\b\u009f\u0002\u0010 \u0002J?\u0010¢\u0002\u001a\t\u0012\u0005\u0012\u00030¡\u00020\u00042\n\b\u0003\u0010\u007f\u001a\u0004\u0018\u00010^2\u000b\b\u0003\u0010\u0080\u0001\u001a\u0004\u0018\u00010^2\n\b\u0003\u0010I\u001a\u0004\u0018\u00010\bH§@¢\u0006\u0006\b¢\u0002\u0010£\u0002J$\u0010¦\u0002\u001a\t\u0012\u0005\u0012\u00030¥\u00020\u00042\t\b\u0001\u0010¤\u0002\u001a\u00020\bH§@¢\u0006\u0005\b¦\u0002\u0010ZJ$\u0010§\u0002\u001a\t\u0012\u0005\u0012\u00030¥\u00020\u00042\t\b\u0001\u0010¤\u0002\u001a\u00020\bH§@¢\u0006\u0005\b§\u0002\u0010ZJ0\u0010«\u0002\u001a\t\u0012\u0005\u0012\u00030ª\u00020\u00042\b\b\u0001\u0010]\u001a\u00020\b2\n\b\u0001\u0010©\u0002\u001a\u00030¨\u0002H§@¢\u0006\u0006\b«\u0002\u0010¬\u0002J&\u0010°\u0002\u001a\t\u0012\u0005\u0012\u00030¯\u00020\u00042\n\b\u0001\u0010®\u0002\u001a\u00030\u00ad\u0002H§@¢\u0006\u0006\b°\u0002\u0010±\u0002J#\u0010³\u0002\u001a\t\u0012\u0005\u0012\u00030²\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0005\b³\u0002\u0010ZJ&\u0010·\u0002\u001a\t\u0012\u0005\u0012\u00030¶\u00020\u00042\n\b\u0001\u0010µ\u0002\u001a\u00030´\u0002H§@¢\u0006\u0006\b·\u0002\u0010¸\u0002J0\u0010¼\u0002\u001a\t\u0012\u0005\u0012\u00030»\u00020\u00042\b\b\u0001\u0010]\u001a\u00020\b2\n\b\u0001\u0010º\u0002\u001a\u00030¹\u0002H§@¢\u0006\u0006\b¼\u0002\u0010½\u0002J&\u0010Á\u0002\u001a\t\u0012\u0005\u0012\u00030À\u00020\u00042\n\b\u0001\u0010¿\u0002\u001a\u00030¾\u0002H§@¢\u0006\u0006\bÁ\u0002\u0010Â\u0002J&\u0010Ã\u0002\u001a\t\u0012\u0005\u0012\u00030¯\u00020\u00042\n\b\u0001\u0010®\u0002\u001a\u00030\u00ad\u0002H§@¢\u0006\u0006\bÃ\u0002\u0010±\u0002J0\u0010Æ\u0002\u001a\t\u0012\u0005\u0012\u00030Í\u00010\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\n\b\u0001\u0010Å\u0002\u001a\u00030Ä\u0002H§@¢\u0006\u0006\bÆ\u0002\u0010Ç\u0002J/\u0010Ê\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\n\b\u0001\u0010É\u0002\u001a\u00030È\u0002H§@¢\u0006\u0006\bÊ\u0002\u0010Ë\u0002J0\u0010Ï\u0002\u001a\t\u0012\u0005\u0012\u00030Î\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\n\b\u0001\u0010Í\u0002\u001a\u00030Ì\u0002H§@¢\u0006\u0006\bÏ\u0002\u0010Ð\u0002J.\u0010Ñ\u0002\u001a\t\u0012\u0005\u0012\u00030Î\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000fH§@¢\u0006\u0006\bÑ\u0002\u0010Ò\u0002J#\u0010Ô\u0002\u001a\t\u0012\u0005\u0012\u00030Ó\u00020\u00042\b\b\u0001\u0010]\u001a\u00020\bH§@¢\u0006\u0005\bÔ\u0002\u0010ZJ#\u0010Ö\u0002\u001a\t\u0012\u0005\u0012\u00030Õ\u00020\u00042\b\b\u0001\u0010]\u001a\u00020\bH§@¢\u0006\u0005\bÖ\u0002\u0010ZJ;\u0010Û\u0002\u001a\t\u0012\u0005\u0012\u00030Ú\u00020\u00042\b\b\u0001\u0010]\u001a\u00020\b2\t\b\u0001\u0010×\u0002\u001a\u00020\b2\n\b\u0001\u0010Ù\u0002\u001a\u00030Ø\u0002H§@¢\u0006\u0006\bÛ\u0002\u0010Ü\u0002J#\u0010Þ\u0002\u001a\t\u0012\u0005\u0012\u00030Ý\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0005\bÞ\u0002\u0010ZJ0\u0010â\u0002\u001a\t\u0012\u0005\u0012\u00030á\u00020\u00042\b\b\u0001\u0010]\u001a\u00020\b2\n\b\u0001\u0010à\u0002\u001a\u00030ß\u0002H§@¢\u0006\u0006\bâ\u0002\u0010ã\u0002J0\u0010æ\u0002\u001a\t\u0012\u0005\u0012\u00030º\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\b2\n\b\u0001\u0010å\u0002\u001a\u00030ä\u0002H§@¢\u0006\u0006\bæ\u0002\u0010ç\u0002J>\u0010é\u0002\u001a\t\u0012\u0005\u0012\u00030è\u00020\u00042\t\b\u0001\u0010\u0081\u0001\u001a\u00020!2\n\b\u0003\u0010\u007f\u001a\u0004\u0018\u00010^2\u000b\b\u0003\u0010\u0080\u0001\u001a\u0004\u0018\u00010^H§@¢\u0006\u0006\bé\u0002\u0010ê\u0002J0\u0010î\u0002\u001a\t\u0012\u0005\u0012\u00030í\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\n\b\u0001\u0010ì\u0002\u001a\u00030ë\u0002H§@¢\u0006\u0006\bî\u0002\u0010ï\u0002J%\u0010ò\u0002\u001a\b\u0012\u0004\u0012\u00020n0\u00042\n\b\u0001\u0010ñ\u0002\u001a\u00030ð\u0002H§@¢\u0006\u0006\bò\u0002\u0010ó\u0002J&\u0010÷\u0002\u001a\t\u0012\u0005\u0012\u00030ö\u00020\u00042\n\b\u0001\u0010õ\u0002\u001a\u00030ô\u0002H§@¢\u0006\u0006\b÷\u0002\u0010ø\u0002J0\u0010ü\u0002\u001a\t\u0012\u0005\u0012\u00030û\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\n\b\u0001\u0010ú\u0002\u001a\u00030ù\u0002H§@¢\u0006\u0006\bü\u0002\u0010ý\u0002J2\u0010ÿ\u0002\u001a\t\u0012\u0005\u0012\u00030À\u00010\u00042\b\b\u0001\u0010]\u001a\u00020\b2\f\b\u0003\u0010¿\u0001\u001a\u0005\u0018\u00010þ\u0002H§@¢\u0006\u0006\bÿ\u0002\u0010\u0080\u0003J\u0019\u0010\u0082\u0003\u001a\t\u0012\u0005\u0012\u00030\u0081\u00030\u0004H§@¢\u0006\u0005\b\u0082\u0003\u0010|J#\u0010\u0083\u0003\u001a\t\u0012\u0005\u0012\u00030\u0081\u00030\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0005\b\u0083\u0003\u0010ZJ#\u0010\u0085\u0003\u001a\t\u0012\u0005\u0012\u00030\u0084\u00030\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0005\b\u0085\u0003\u0010ZJ;\u0010\u0089\u0003\u001a\t\u0012\u0005\u0012\u00030\u0088\u00030\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\t\b\u0001\u0010ä\u0001\u001a\u00020\b2\n\b\u0001\u0010\u0087\u0003\u001a\u00030\u0086\u0003H§@¢\u0006\u0006\b\u0089\u0003\u0010\u008a\u0003J0\u0010\u008e\u0003\u001a\t\u0012\u0005\u0012\u00030\u008d\u00030\u00042\t\b\u0001\u0010\u008b\u0003\u001a\u00020\b2\t\b\u0001\u0010\u008c\u0003\u001a\u00020\u0011H§@¢\u0006\u0006\b\u008e\u0003\u0010\u008f\u0003J&\u0010\u0093\u0003\u001a\t\u0012\u0005\u0012\u00030\u0092\u00030\u00042\n\b\u0001\u0010\u0091\u0003\u001a\u00030\u0090\u0003H§@¢\u0006\u0006\b\u0093\u0003\u0010\u0094\u0003J/\u0010\u0097\u0003\u001a\b\u0012\u0004\u0012\u0002080\u00042\b\b\u0001\u0010X\u001a\u00020\b2\n\b\u0001\u0010\u0096\u0003\u001a\u00030\u0095\u0003H§@¢\u0006\u0006\b\u0097\u0003\u0010\u0098\u0003J0\u0010\u009c\u0003\u001a\t\u0012\u0005\u0012\u00030\u009b\u00030\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\n\b\u0001\u0010\u009a\u0003\u001a\u00030\u0099\u0003H§@¢\u0006\u0006\b\u009c\u0003\u0010\u009d\u0003J0\u0010¡\u0003\u001a\t\u0012\u0005\u0012\u00030 \u00030\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\n\b\u0001\u0010\u009f\u0003\u001a\u00030\u009e\u0003H§@¢\u0006\u0006\b¡\u0003\u0010¢\u0003J0\u0010¦\u0003\u001a\t\u0012\u0005\u0012\u00030¥\u00030\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\n\b\u0001\u0010¤\u0003\u001a\u00030£\u0003H§@¢\u0006\u0006\b¦\u0003\u0010§\u0003J/\u0010ª\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\n\b\u0001\u0010©\u0003\u001a\u00030¨\u0003H§@¢\u0006\u0006\bª\u0003\u0010«\u0003J/\u0010®\u0003\u001a\b\u0012\u0004\u0012\u00020F0\u00042\b\b\u0001\u0010I\u001a\u00020\b2\n\b\u0001\u0010\u00ad\u0003\u001a\u00030¬\u0003H§@¢\u0006\u0006\b®\u0003\u0010¯\u0003J0\u0010³\u0003\u001a\t\u0012\u0005\u0012\u00030²\u00030\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\n\b\u0001\u0010±\u0003\u001a\u00030°\u0003H§@¢\u0006\u0006\b³\u0003\u0010´\u0003J8\u0010µ\u0003\u001a\t\u0012\u0005\u0012\u00030²\u00030\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0014\u001a\u00020\u00132\b\b\u0001\u0010\u0010\u001a\u00020\u000fH§@¢\u0006\u0006\bµ\u0003\u0010¶\u0003J/\u0010¹\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\n\b\u0001\u0010¸\u0003\u001a\u00030·\u0003H§@¢\u0006\u0006\b¹\u0003\u0010º\u0003¨\u0006À\u0003À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/InternalApi;", "", "Lcom/wispr/flow/openapi/models/AddEnterpriseDomainRequest;", "addEnterpriseDomainRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/AddEnterpriseDomainResponse;", "addEnterpriseDomain", "(Lcom/wispr/flow/openapi/models/AddEnterpriseDomainRequest;Lnv0;)Ljava/lang/Object;", "Ljava/util/UUID;", "enterpriseId", "Lcom/wispr/flow/openapi/models/AddUsersToEnterpriseRequest;", "addUsersToEnterpriseRequest", "Lcom/wispr/flow/openapi/models/AddUsersToEnterpriseResponse;", "addUsersToEnterprise", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/AddUsersToEnterpriseRequest;Lnv0;)Ljava/lang/Object;", "Llx3;", "file", "", "createMissingUsers", "Lcom/wispr/flow/openapi/models/EnterpriseRole;", OnboardingAnswerKeys.ROLE, "addUsersToEnterpriseFileUpload", "(Ljava/util/UUID;Llx3;Ljava/lang/Boolean;Lcom/wispr/flow/openapi/models/EnterpriseRole;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AdminApplyReferralRequest;", "adminApplyReferralRequest", "Lcom/wispr/flow/openapi/models/AdminApplyReferralResponse;", "adminApplyReferral", "(Lcom/wispr/flow/openapi/models/AdminApplyReferralRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AdminMemoryListRequest;", "adminMemoryListRequest", "Lcom/wispr/flow/openapi/models/AdminMemoryListResponse;", "adminListUserMemories", "(Lcom/wispr/flow/openapi/models/AdminMemoryListRequest;Lnv0;)Ljava/lang/Object;", "", "q", "Lcom/wispr/flow/openapi/models/AdminUserLookupResponse;", "adminLookupUser", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AdminMemorySearchRequest;", "adminMemorySearchRequest", "Lcom/wispr/flow/openapi/models/AdminMemorySearchResponse;", "adminSearchUserMemories", "(Lcom/wispr/flow/openapi/models/AdminMemorySearchRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AdminUpdateStripeCustomerIdRequest;", "adminUpdateStripeCustomerIdRequest", "Lcom/wispr/flow/openapi/models/AdminUpdateStripeCustomerIdResponse;", "adminUpdateStripeCustomerId", "(Lcom/wispr/flow/openapi/models/AdminUpdateStripeCustomerIdRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CommitRequest;", "commitRequest", "Lcom/wispr/flow/openapi/models/CommitResponse;", KeepAliveFirstTextInserter.STEP_COMMIT, "(Lcom/wispr/flow/openapi/models/CommitRequest;Lnv0;)Ljava/lang/Object;", "commit_0", "Lcom/wispr/flow/openapi/models/EnterpriseBillingConfigCreate;", "enterpriseBillingConfigCreate", "Lcom/wispr/flow/openapi/models/EnterpriseBillingConfigResponse;", "createBillingConfig", "(Lcom/wispr/flow/openapi/models/EnterpriseBillingConfigCreate;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AddBlockedDomainRequest;", "addBlockedDomainRequest", "Lcom/wispr/flow/openapi/models/AddBlockedDomainResponse;", "createBlockedDomain", "(Lcom/wispr/flow/openapi/models/AddBlockedDomainRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CreateEnterprisePilotRequest;", "createEnterprisePilotRequest", "createEnterprisePilot", "(Lcom/wispr/flow/openapi/models/CreateEnterprisePilotRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CreateCampaignRequest;", "createCampaignRequest", "Lcom/wispr/flow/openapi/models/CampaignListItem;", "createPromoCampaign", "(Lcom/wispr/flow/openapi/models/CreateCampaignRequest;Lnv0;)Ljava/lang/Object;", "campaignId", "Lcom/wispr/flow/openapi/models/CreateCodesRequest;", "createCodesRequest", "Lcom/wispr/flow/openapi/models/CreateCodesResponse;", "createPromoCodes", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/CreateCodesRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CreateSalesLedEnterpriseRequest;", "createSalesLedEnterpriseRequest", "Lcom/wispr/flow/openapi/models/CreateSalesLedEnterpriseResponse;", "createSalesLedEnterprise", "(Lcom/wispr/flow/openapi/models/CreateSalesLedEnterpriseRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CreateSalesLedEnterpriseCustomBillingRequest;", "createSalesLedEnterpriseCustomBillingRequest", "createSalesLedEnterpriseCustomBilling", "(Lcom/wispr/flow/openapi/models/CreateSalesLedEnterpriseCustomBillingRequest;Lnv0;)Ljava/lang/Object;", "configId", "deleteBillingConfig", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "blockedDomainId", "deleteBlockedDomain", "meetingId", "", "expectedVersion", "Lcom/wispr/flow/openapi/models/MeetingAttributionGtDiscardResponse;", "discardMeetingAttributionGroundTruth", "(Ljava/util/UUID;ILnv0;)Ljava/lang/Object;", DiagnosticsEntry.VERSION_KEY, "Lcom/wispr/flow/openapi/models/ExtensionBundleResponse;", "downloadExtensionBundle", "exportPromoCodesCsv", "Lcom/wispr/flow/openapi/models/MeetingAttributionGtFinalizeRequest;", "meetingAttributionGtFinalizeRequest", "Lcom/wispr/flow/openapi/models/MeetingAttributionGtFinalizeResponse;", "finalizeMeetingAttributionGroundTruth", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/MeetingAttributionGtFinalizeRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/GenerateAndSendFlowStateRequest;", "generateAndSendFlowStateRequest", "Lcom/wispr/flow/openapi/models/MarketingJobResponse;", "generateAndSendFlowStateEmails", "(Lcom/wispr/flow/openapi/models/GenerateAndSendFlowStateRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/GenerateFlowStateRequest;", "generateFlowStateRequest", "generateFlowStateProfiles", "(Lcom/wispr/flow/openapi/models/GenerateFlowStateRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/WeeklyStatsGenerateRequest;", "weeklyStatsGenerateRequest", "Lcom/wispr/flow/openapi/models/WeeklyStatsGenerateResponse;", "generateWeeklyStats", "(Lcom/wispr/flow/openapi/models/WeeklyStatsGenerateRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/BlockedDomainsListResponse;", "getBlockedDomains", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/EnterpriseDetailsResponse;", "getEnterpriseDetails", "limit", "offset", "search", "Lcom/wispr/flow/openapi/apis/InternalApi$SortByGetEnterpriseMembers;", "sortBy", "Lcom/wispr/flow/openapi/apis/InternalApi$SortDirGetEnterpriseMembers;", "sortDir", "Lcom/wispr/flow/openapi/models/EnterpriseMembersResponse;", "getEnterpriseMembers", "(Ljava/util/UUID;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/wispr/flow/openapi/apis/InternalApi$SortByGetEnterpriseMembers;Lcom/wispr/flow/openapi/apis/InternalApi$SortDirGetEnterpriseMembers;Lcom/wispr/flow/openapi/models/EnterpriseRole;Lnv0;)Ljava/lang/Object;", "jobId", "Lcom/wispr/flow/openapi/models/MarketingJobStatusResponse;", "getFlowStateJob", "Ljava/time/LocalDate;", "reportingMonth", "Lcom/wispr/flow/openapi/models/FlowStateMonthSummaryResponse;", "getFlowStateMonthSummary", "(Ljava/time/LocalDate;Lnv0;)Ljava/lang/Object;", "Ljava/time/OffsetDateTime;", "snapshotAt", "dryRun", "Lcom/wispr/flow/openapi/models/WeeklyStatsBatchLatestRunResponse;", "getLatestWeeklyStatsBatchRun", "(Ljava/time/OffsetDateTime;ZLnv0;)Ljava/lang/Object;", "download", "Lcom/wispr/flow/openapi/models/MeetingAudioUrlResponse;", "getMeetingAttributionAudioUrl", "(Ljava/util/UUID;Ljava/lang/Boolean;Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MeetingAttributionGtDocumentResponse;", "getMeetingAttributionGroundTruth", "Lcom/wispr/flow/openapi/models/MeetingAttributionGtLeaderboardResponse;", "getMeetingAttributionGroundTruthLeaderboard", "expectedPrefillVersion", "expectedRawSha256", "", "getMeetingAttributionGroundTruthRaw", "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MeetingAttributionGtExportResponse;", "getMeetingAttributionGtExport", "Lcom/wispr/flow/openapi/models/MeetingAttributionGtPrefillResponse;", "getMeetingAttributionGtPrefill", "Lcom/wispr/flow/openapi/models/MeetingAttributionJobsResponse;", "getMeetingAttributionJobs", "getMeetingAttributionLive", "expectedRevision", "Lcom/wispr/flow/openapi/models/ProviderArtifactsResponse;", "getMeetingAttributionProviderArtifacts", "(Ljava/util/UUID;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "getMeetingAttributionRefined", "(Ljava/util/UUID;Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "getMeetingAttributionRefinedRaw", "Lcom/wispr/flow/openapi/models/RelabelerComparisonResponse;", "getMeetingAttributionRelabeler", "revision", "Lcom/wispr/flow/openapi/models/ShippedAttributionResponse;", "getMeetingAttributionShipped", "Lcom/wispr/flow/openapi/models/MeetingSpeakerMapResponse;", "getMeetingAttributionSpeakerMap", "getMeetingAttributionSpeakerObservations", "Lcom/wispr/flow/openapi/models/MeetingAttributionTurnPreferenceResponse;", "getMeetingAttributionTurnPreference", "Lcom/wispr/flow/openapi/models/MeetingAttributionTurnPreferenceResultsResponse;", "getMeetingAttributionTurnPreferenceResults", "Lcom/wispr/flow/openapi/apis/InternalApi$ProviderGetMeetingLiveTimingRun;", "provider", "Lcom/wispr/flow/openapi/models/LiveTimingRunResponse;", "getMeetingLiveTimingRun", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/apis/InternalApi$ProviderGetMeetingLiveTimingRun;Lnv0;)Ljava/lang/Object;", "socketId", "startMs", "windowMs", "startBatch", "Lcom/wispr/flow/openapi/models/LiveTimingWindowResponse;", "getMeetingLiveTimingWindow", "(Ljava/util/UUID;Ljava/util/UUID;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/PendingInvoiceResponse;", "getPendingInvoice", "getPromoCampaign", "Lcom/wispr/flow/openapi/models/PublicAPIPolicy;", "getPublicApiAccess", "Lcom/wispr/flow/openapi/models/PublicDomainsListResponse;", "getPublicDomains", "Lcom/wispr/flow/openapi/models/UniversityDomainsListResponse;", "getUniversityDomains", "runId", "Lcom/wispr/flow/openapi/models/WeeklyStatsBatchRunStatusResponse;", "getWeeklyStatsBatchRun", "requestId", "Lcom/wispr/flow/openapi/models/WeeklyStatsBatchTriggerStatusResponse;", "getWeeklyStatsBatchTriggerRequest", "Lcom/wispr/flow/openapi/models/WorkosDirectoryStatusResponse;", "getWorkosDirectoryStatus", "Lcom/wispr/flow/openapi/models/BulkProvisionUserTrialEndRequest;", "bulkProvisionUserTrialEndRequest", "Lcom/wispr/flow/openapi/models/BulkUpdateUserTrialEndResponse;", "internalBulkProvisionUserTrialEnd", "(Lcom/wispr/flow/openapi/models/BulkProvisionUserTrialEndRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/BulkUpdateUserTrialEndRequest;", "bulkUpdateUserTrialEndRequest", "internalBulkUpdateUserTrialEnd", "(Lcom/wispr/flow/openapi/models/BulkUpdateUserTrialEndRequest;Lnv0;)Ljava/lang/Object;", "domainId", "Lcom/wispr/flow/openapi/models/DomainVerificationStatus;", "internalCheckDomainVerification", "Lcom/wispr/flow/openapi/models/CreateEnterpriseFromAdminRequest;", "createEnterpriseFromAdminRequest", "internalCreateEnterprise", "(Lcom/wispr/flow/openapi/models/CreateEnterpriseFromAdminRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/DisbandEnterpriseRequest;", "disbandEnterpriseRequest", "Lcom/wispr/flow/openapi/models/DisbandEnterpriseResponse;", "internalDisbandEnterprise", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/DisbandEnterpriseRequest;Lnv0;)Ljava/lang/Object;", "internalGetDomainVerificationStatus", "Lcom/wispr/flow/openapi/models/DomainVerificationInitiateResponse;", "internalInitiateDomainVerification", "Lcom/wispr/flow/openapi/models/InternalCostCenterProvisionRequest;", "internalCostCenterProvisionRequest", "Lcom/wispr/flow/openapi/models/InternalCostCenterProvisionPreviewResponse;", "internalPreviewCostCenterProvision", "(Lcom/wispr/flow/openapi/models/InternalCostCenterProvisionRequest;Lnv0;)Ljava/lang/Object;", "internalPreviewCostCenterProvision_0", "Lcom/wispr/flow/openapi/models/InternalCostCenterProvisionResponse;", "internalProvisionCostCenter", "internalProvisionCostCenter_0", "Lcom/wispr/flow/openapi/models/UpdateEnterpriseGatesRequest;", "updateEnterpriseGatesRequest", "internalUpdateEnterpriseGates", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdateEnterpriseGatesRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateEnterpriseSettingsRequest;", "updateEnterpriseSettingsRequest", "internalUpdateEnterpriseSettings", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdateEnterpriseSettingsRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateUserTrialEndRequest;", "updateUserTrialEndRequest", "Lcom/wispr/flow/openapi/models/UpdateUserTrialEndResponse;", "internalUpdateUserTrialEnd", "(Lcom/wispr/flow/openapi/models/UpdateUserTrialEndRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/EnterpriseBillingConfigListResponse;", "listBillingConfigs", "Lcom/wispr/flow/openapi/models/ListCostCentersResponse;", "listCostCentersForEnterprise", "listCostCentersForEnterprise_0", "Lcom/wispr/flow/openapi/apis/InternalApi$StatusListEnterprisePilots;", "status", "Lcom/wispr/flow/openapi/models/EnterprisePilotsResponse;", "listEnterprisePilots", "(Ljava/lang/Integer;Ljava/lang/Integer;Lcom/wispr/flow/openapi/apis/InternalApi$StatusListEnterprisePilots;Lnv0;)Ljava/lang/Object;", "cursor", "cutoff", "Lcom/wispr/flow/openapi/models/RelabelerInventoryResponse;", "listMeetingRelabelerInventory", "(Ljava/lang/String;Ljava/time/OffsetDateTime;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ListOperationsResponse;", "listOperations", "listOperations_0", "Lcom/wispr/flow/openapi/models/CampaignListResponse;", "listPromoCampaigns", "(Ljava/lang/Integer;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CodeListResponse;", "listPromoCodes", "(Ljava/util/UUID;Ljava/lang/Integer;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/RedemptionListResponse;", "listPromoRedemptions", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "costCenterId", "Lcom/wispr/flow/openapi/models/ListRecentInvoicesResponse;", "listRecentInvoicesForCostCenter", "listRecentInvoicesForCostCenter_0", "Lcom/wispr/flow/openapi/models/MeetingAttributionGtKeywordsRequest;", "meetingAttributionGtKeywordsRequest", "Lcom/wispr/flow/openapi/models/MeetingAttributionGtKeywordsResponse;", "postMeetingAttributionGtKeywords", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/MeetingAttributionGtKeywordsRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/PreviewRequest;", "previewRequest", "Lcom/wispr/flow/openapi/models/PreviewResponse;", "preview", "(Lcom/wispr/flow/openapi/models/PreviewRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/DirectorySyncPreview;", "previewEnterpriseDirectoryUsers", "Lcom/wispr/flow/openapi/models/FlowStatePreviewRequest;", "flowStatePreviewRequest", "Lcom/wispr/flow/openapi/models/FlowStateProfilePreviewResponse;", "previewFlowStateProfiles", "(Lcom/wispr/flow/openapi/models/FlowStatePreviewRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ConsensusPreviewRequest;", "consensusPreviewRequest", "Lcom/wispr/flow/openapi/models/ConsensusPreviewResponse;", "previewMeetingSpeakerConsensus", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/ConsensusPreviewRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/WeeklyStatsPreviewRequest;", "weeklyStatsPreviewRequest", "Lcom/wispr/flow/openapi/models/WeeklyStatsPreviewResponse;", "previewWeeklyStats", "(Lcom/wispr/flow/openapi/models/WeeklyStatsPreviewRequest;Lnv0;)Ljava/lang/Object;", "preview_0", "Lcom/wispr/flow/openapi/models/UpdatePublicAPIPolicyRequest;", "updatePublicAPIPolicyRequest", "putPublicApiAccess", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdatePublicAPIPolicyRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ReactivateEnterprisePilotRequest;", "reactivateEnterprisePilotRequest", "reactivateEnterprisePilot", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/ReactivateEnterprisePilotRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/RemoveUsersFromEnterpriseRequest;", "removeUsersFromEnterpriseRequest", "Lcom/wispr/flow/openapi/models/RemoveUsersFromEnterpriseResponse;", "removeUsersFromEnterprise", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/RemoveUsersFromEnterpriseRequest;Lnv0;)Ljava/lang/Object;", "removeUsersFromEnterpriseFileUpload", "(Ljava/util/UUID;Llx3;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/RelabelerReplayResponse;", "replayMeetingAttributionRelabeler", "Lcom/wispr/flow/openapi/models/LiveSpeakerReplayResponse;", "replayMeetingLiveSpeakers", "sourceJobId", "Lcom/wispr/flow/openapi/models/MeetingAttributionJobRerunRequest;", "meetingAttributionJobRerunRequest", "Lcom/wispr/flow/openapi/models/MeetingAttributionJobRerunResponse;", "rerunMeetingAttributionJob", "(Ljava/util/UUID;Ljava/util/UUID;Lcom/wispr/flow/openapi/models/MeetingAttributionJobRerunRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/RevokeSalesOwnedAccessResponse;", "revokeSalesOwnedAccess", "Lcom/wispr/flow/openapi/models/MeetingAttributionGtSaveRequest;", "meetingAttributionGtSaveRequest", "Lcom/wispr/flow/openapi/models/MeetingAttributionGtSaveResponse;", "saveMeetingAttributionGroundTruth", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/MeetingAttributionGtSaveRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MeetingAttributionTurnPreferenceVotesRequest;", "meetingAttributionTurnPreferenceVotesRequest", "saveMeetingAttributionTurnPreference", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/MeetingAttributionTurnPreferenceVotesRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AllEnterprisesResponse;", "searchEnterprises", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SendInvoiceRequest;", "sendInvoiceRequest", "Lcom/wispr/flow/openapi/models/SendInvoiceResponse;", "sendEnterpriseInvoice", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/SendInvoiceRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SendFlowStateRequest;", "sendFlowStateRequest", "sendFlowStateEmails", "(Lcom/wispr/flow/openapi/models/SendFlowStateRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/WeeklyStatsSendTestRequest;", "weeklyStatsSendTestRequest", "Lcom/wispr/flow/openapi/models/WeeklyStatsSendTestResponse;", "sendTestWeeklyStats", "(Lcom/wispr/flow/openapi/models/WeeklyStatsSendTestRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SetEnterpriseSuperadminRequest;", "setEnterpriseSuperadminRequest", "Lcom/wispr/flow/openapi/models/SetEnterpriseSuperadminResponse;", "setEnterpriseSuperadmin", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/SetEnterpriseSuperadminRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/apis/InternalApi$ProviderStartMeetingLiveTimingRun;", "startMeetingLiveTimingRun", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/apis/InternalApi$ProviderStartMeetingLiveTimingRun;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/DirectorySyncStartedResponse;", "syncAllEnterpriseDirectoryUsers", "syncEnterpriseDirectoryUsers", "Lcom/wispr/flow/openapi/models/SyncDomainsToWorkosResponse;", "syncEnterpriseDomainsToWorkos", "Lcom/wispr/flow/openapi/models/ToggleDomainDeletedRequest;", "toggleDomainDeletedRequest", "Lcom/wispr/flow/openapi/models/ToggleDomainDeletedResponse;", "toggleDomainDeleted", "(Ljava/util/UUID;Ljava/util/UUID;Lcom/wispr/flow/openapi/models/ToggleDomainDeletedRequest;Lnv0;)Ljava/lang/Object;", "codeId", "isActive", "Lcom/wispr/flow/openapi/models/CodeListItem;", "togglePromoCodeActive", "(Ljava/util/UUID;ZLnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/WeeklyStatsBatchTriggerRequestBody;", "weeklyStatsBatchTriggerRequestBody", "Lcom/wispr/flow/openapi/models/WeeklyStatsBatchTriggerAcceptedResponse;", "triggerWeeklyStatsBatchRun", "(Lcom/wispr/flow/openapi/models/WeeklyStatsBatchTriggerRequestBody;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/EnterpriseBillingConfigUpdate;", "enterpriseBillingConfigUpdate", "updateBillingConfig", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/EnterpriseBillingConfigUpdate;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateEnterpriseNameRequest;", "updateEnterpriseNameRequest", "Lcom/wispr/flow/openapi/models/UpdateEnterpriseNameResponse;", "updateEnterpriseName", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdateEnterpriseNameRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdatePilotEndRequest;", "updatePilotEndRequest", "Lcom/wispr/flow/openapi/models/UpdatePilotEndResponse;", "updateEnterprisePilotEnd", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdatePilotEndRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateNotetakerEntitlementsRequest;", "updateNotetakerEntitlementsRequest", "Lcom/wispr/flow/openapi/models/UpdateNotetakerEntitlementsResponse;", "updateNotetakerEntitlements", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdateNotetakerEntitlementsRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdatePreserveContractedSeatsRequest;", "updatePreserveContractedSeatsRequest", "updatePreserveContractedSeats", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdatePreserveContractedSeatsRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateCampaignRequest;", "updateCampaignRequest", "updatePromoCampaign", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdateCampaignRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateUsersRoleRequest;", "updateUsersRoleRequest", "Lcom/wispr/flow/openapi/models/UpdateUsersRoleResponse;", "updateUserEnterpriseRole", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdateUsersRoleRequest;Lnv0;)Ljava/lang/Object;", "updateUserRolesFileUpload", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/EnterpriseRole;Llx3;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateWorkosDirectoryIdRequest;", "updateWorkosDirectoryIdRequest", "updateWorkosDirectoryId", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdateWorkosDirectoryIdRequest;Lnv0;)Ljava/lang/Object;", "SortByGetEnterpriseMembers", "SortDirGetEnterpriseMembers", "ProviderGetMeetingLiveTimingRun", "StatusListEnterprisePilots", "ProviderStartMeetingLiveTimingRun", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface InternalApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/InternalApi$ProviderGetMeetingLiveTimingRun;", "", "Soniox", "Muse", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ProviderGetMeetingLiveTimingRun {

        @yu2(name = "muse")
        public static final ProviderGetMeetingLiveTimingRun Muse;

        @yu2(name = "soniox")
        public static final ProviderGetMeetingLiveTimingRun Soniox;

        /* renamed from: e */
        public static final /* synthetic */ ProviderGetMeetingLiveTimingRun[] f13020e;

        /* renamed from: d */
        public final String f13021d;

        static {
            ProviderGetMeetingLiveTimingRun providerGetMeetingLiveTimingRun = new ProviderGetMeetingLiveTimingRun("Soniox", 0, "soniox");
            Soniox = providerGetMeetingLiveTimingRun;
            ProviderGetMeetingLiveTimingRun providerGetMeetingLiveTimingRun2 = new ProviderGetMeetingLiveTimingRun("Muse", 1, "muse");
            Muse = providerGetMeetingLiveTimingRun2;
            ProviderGetMeetingLiveTimingRun[] providerGetMeetingLiveTimingRunArr = {providerGetMeetingLiveTimingRun, providerGetMeetingLiveTimingRun2};
            f13020e = providerGetMeetingLiveTimingRunArr;
            AbstractC3261a.m14855a(providerGetMeetingLiveTimingRunArr);
        }

        public ProviderGetMeetingLiveTimingRun(String str, int i, String str2) {
            this.f13021d = str2;
        }

        public static ProviderGetMeetingLiveTimingRun valueOf(String str) {
            return (ProviderGetMeetingLiveTimingRun) Enum.valueOf(ProviderGetMeetingLiveTimingRun.class, str);
        }

        public static ProviderGetMeetingLiveTimingRun[] values() {
            return (ProviderGetMeetingLiveTimingRun[]) f13020e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13021d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/InternalApi$ProviderStartMeetingLiveTimingRun;", "", "Soniox", "Muse", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ProviderStartMeetingLiveTimingRun {

        @yu2(name = "muse")
        public static final ProviderStartMeetingLiveTimingRun Muse;

        @yu2(name = "soniox")
        public static final ProviderStartMeetingLiveTimingRun Soniox;

        /* renamed from: e */
        public static final /* synthetic */ ProviderStartMeetingLiveTimingRun[] f13022e;

        /* renamed from: d */
        public final String f13023d;

        static {
            ProviderStartMeetingLiveTimingRun providerStartMeetingLiveTimingRun = new ProviderStartMeetingLiveTimingRun("Soniox", 0, "soniox");
            Soniox = providerStartMeetingLiveTimingRun;
            ProviderStartMeetingLiveTimingRun providerStartMeetingLiveTimingRun2 = new ProviderStartMeetingLiveTimingRun("Muse", 1, "muse");
            Muse = providerStartMeetingLiveTimingRun2;
            ProviderStartMeetingLiveTimingRun[] providerStartMeetingLiveTimingRunArr = {providerStartMeetingLiveTimingRun, providerStartMeetingLiveTimingRun2};
            f13022e = providerStartMeetingLiveTimingRunArr;
            AbstractC3261a.m14855a(providerStartMeetingLiveTimingRunArr);
        }

        public ProviderStartMeetingLiveTimingRun(String str, int i, String str2) {
            this.f13023d = str2;
        }

        public static ProviderStartMeetingLiveTimingRun valueOf(String str) {
            return (ProviderStartMeetingLiveTimingRun) Enum.valueOf(ProviderStartMeetingLiveTimingRun.class, str);
        }

        public static ProviderStartMeetingLiveTimingRun[] values() {
            return (ProviderStartMeetingLiveTimingRun[]) f13022e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13023d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/InternalApi$SortByGetEnterpriseMembers;", "", "Name", "Email", "JoinedAt", "Role", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class SortByGetEnterpriseMembers {

        @yu2(name = CustomerIoInteractor.TRAIT_EMAIL)
        public static final SortByGetEnterpriseMembers Email;

        @yu2(name = "joinedAt")
        public static final SortByGetEnterpriseMembers JoinedAt;

        @yu2(name = "name")
        public static final SortByGetEnterpriseMembers Name;

        @yu2(name = OnboardingAnswerKeys.ROLE)
        public static final SortByGetEnterpriseMembers Role;

        /* renamed from: e */
        public static final /* synthetic */ SortByGetEnterpriseMembers[] f13024e;

        /* renamed from: d */
        public final String f13025d;

        static {
            SortByGetEnterpriseMembers sortByGetEnterpriseMembers = new SortByGetEnterpriseMembers("Name", 0, "name");
            Name = sortByGetEnterpriseMembers;
            SortByGetEnterpriseMembers sortByGetEnterpriseMembers2 = new SortByGetEnterpriseMembers("Email", 1, CustomerIoInteractor.TRAIT_EMAIL);
            Email = sortByGetEnterpriseMembers2;
            SortByGetEnterpriseMembers sortByGetEnterpriseMembers3 = new SortByGetEnterpriseMembers("JoinedAt", 2, "joinedAt");
            JoinedAt = sortByGetEnterpriseMembers3;
            SortByGetEnterpriseMembers sortByGetEnterpriseMembers4 = new SortByGetEnterpriseMembers("Role", 3, OnboardingAnswerKeys.ROLE);
            Role = sortByGetEnterpriseMembers4;
            SortByGetEnterpriseMembers[] sortByGetEnterpriseMembersArr = {sortByGetEnterpriseMembers, sortByGetEnterpriseMembers2, sortByGetEnterpriseMembers3, sortByGetEnterpriseMembers4};
            f13024e = sortByGetEnterpriseMembersArr;
            AbstractC3261a.m14855a(sortByGetEnterpriseMembersArr);
        }

        public SortByGetEnterpriseMembers(String str, int i, String str2) {
            this.f13025d = str2;
        }

        public static SortByGetEnterpriseMembers valueOf(String str) {
            return (SortByGetEnterpriseMembers) Enum.valueOf(SortByGetEnterpriseMembers.class, str);
        }

        public static SortByGetEnterpriseMembers[] values() {
            return (SortByGetEnterpriseMembers[]) f13024e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13025d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/InternalApi$SortDirGetEnterpriseMembers;", "", "Asc", "Desc", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class SortDirGetEnterpriseMembers {

        @yu2(name = "asc")
        public static final SortDirGetEnterpriseMembers Asc;

        @yu2(name = "desc")
        public static final SortDirGetEnterpriseMembers Desc;

        /* renamed from: e */
        public static final /* synthetic */ SortDirGetEnterpriseMembers[] f13026e;

        /* renamed from: d */
        public final String f13027d;

        static {
            SortDirGetEnterpriseMembers sortDirGetEnterpriseMembers = new SortDirGetEnterpriseMembers("Asc", 0, "asc");
            Asc = sortDirGetEnterpriseMembers;
            SortDirGetEnterpriseMembers sortDirGetEnterpriseMembers2 = new SortDirGetEnterpriseMembers("Desc", 1, "desc");
            Desc = sortDirGetEnterpriseMembers2;
            SortDirGetEnterpriseMembers[] sortDirGetEnterpriseMembersArr = {sortDirGetEnterpriseMembers, sortDirGetEnterpriseMembers2};
            f13026e = sortDirGetEnterpriseMembersArr;
            AbstractC3261a.m14855a(sortDirGetEnterpriseMembersArr);
        }

        public SortDirGetEnterpriseMembers(String str, int i, String str2) {
            this.f13027d = str2;
        }

        public static SortDirGetEnterpriseMembers valueOf(String str) {
            return (SortDirGetEnterpriseMembers) Enum.valueOf(SortDirGetEnterpriseMembers.class, str);
        }

        public static SortDirGetEnterpriseMembers[] values() {
            return (SortDirGetEnterpriseMembers[]) f13026e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13027d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/InternalApi$StatusListEnterprisePilots;", "", "Active", "Expired", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class StatusListEnterprisePilots {

        @yu2(name = "active")
        public static final StatusListEnterprisePilots Active;

        @yu2(name = "expired")
        public static final StatusListEnterprisePilots Expired;

        /* renamed from: e */
        public static final /* synthetic */ StatusListEnterprisePilots[] f13028e;

        /* renamed from: d */
        public final String f13029d;

        static {
            StatusListEnterprisePilots statusListEnterprisePilots = new StatusListEnterprisePilots("Active", 0, "active");
            Active = statusListEnterprisePilots;
            StatusListEnterprisePilots statusListEnterprisePilots2 = new StatusListEnterprisePilots("Expired", 1, "expired");
            Expired = statusListEnterprisePilots2;
            StatusListEnterprisePilots[] statusListEnterprisePilotsArr = {statusListEnterprisePilots, statusListEnterprisePilots2};
            f13028e = statusListEnterprisePilotsArr;
            AbstractC3261a.m14855a(statusListEnterprisePilotsArr);
        }

        public StatusListEnterprisePilots(String str, int i, String str2) {
            this.f13029d = str2;
        }

        public static StatusListEnterprisePilots valueOf(String str) {
            return (StatusListEnterprisePilots) Enum.valueOf(StatusListEnterprisePilots.class, str);
        }

        public static StatusListEnterprisePilots[] values() {
            return (StatusListEnterprisePilots[]) f13028e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13029d.toString();
        }
    }

    static /* synthetic */ Object addUsersToEnterpriseFileUpload$default(InternalApi internalApi, UUID uuid, lx3 lx3Var, Boolean bool, EnterpriseRole enterpriseRole, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: addUsersToEnterpriseFileUpload");
            return null;
        }
        if ((i & 4) != 0) {
            bool = Boolean.FALSE;
        }
        return internalApi.addUsersToEnterpriseFileUpload(uuid, lx3Var, bool, (i & 8) != 0 ? null : enterpriseRole, nv0Var);
    }

    static /* synthetic */ Object getEnterpriseMembers$default(InternalApi internalApi, UUID uuid, Integer num, Integer num2, String str, SortByGetEnterpriseMembers sortByGetEnterpriseMembers, SortDirGetEnterpriseMembers sortDirGetEnterpriseMembers, EnterpriseRole enterpriseRole, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getEnterpriseMembers");
            return null;
        }
        if ((i & 2) != 0) {
            num = 100;
        }
        Integer num3 = num;
        if ((i & 4) != 0) {
            num2 = 0;
        }
        return internalApi.getEnterpriseMembers(uuid, num3, num2, (i & 8) != 0 ? null : str, (i & 16) != 0 ? SortByGetEnterpriseMembers.Name : sortByGetEnterpriseMembers, (i & 32) != 0 ? SortDirGetEnterpriseMembers.Asc : sortDirGetEnterpriseMembers, (i & 64) != 0 ? null : enterpriseRole, nv0Var);
    }

    static /* synthetic */ Object getMeetingAttributionAudioUrl$default(InternalApi internalApi, UUID uuid, Boolean bool, UUID uuid2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getMeetingAttributionAudioUrl");
            return null;
        }
        if ((i & 2) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i & 4) != 0) {
            uuid2 = null;
        }
        return internalApi.getMeetingAttributionAudioUrl(uuid, bool, uuid2, nv0Var);
    }

    static /* synthetic */ Object getMeetingAttributionProviderArtifacts$default(InternalApi internalApi, UUID uuid, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getMeetingAttributionProviderArtifacts");
            return null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return internalApi.getMeetingAttributionProviderArtifacts(uuid, str, nv0Var);
    }

    static /* synthetic */ Object getMeetingAttributionRefined$default(InternalApi internalApi, UUID uuid, UUID uuid2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getMeetingAttributionRefined");
            return null;
        }
        if ((i & 2) != 0) {
            uuid2 = null;
        }
        return internalApi.getMeetingAttributionRefined(uuid, uuid2, nv0Var);
    }

    static /* synthetic */ Object getMeetingAttributionShipped$default(InternalApi internalApi, UUID uuid, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getMeetingAttributionShipped");
            return null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return internalApi.getMeetingAttributionShipped(uuid, str, nv0Var);
    }

    static /* synthetic */ Object getMeetingAttributionSpeakerMap$default(InternalApi internalApi, UUID uuid, UUID uuid2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getMeetingAttributionSpeakerMap");
            return null;
        }
        if ((i & 2) != 0) {
            uuid2 = null;
        }
        return internalApi.getMeetingAttributionSpeakerMap(uuid, uuid2, nv0Var);
    }

    static /* synthetic */ Object getMeetingLiveTimingRun$default(InternalApi internalApi, UUID uuid, ProviderGetMeetingLiveTimingRun providerGetMeetingLiveTimingRun, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getMeetingLiveTimingRun");
            return null;
        }
        if ((i & 2) != 0) {
            providerGetMeetingLiveTimingRun = ProviderGetMeetingLiveTimingRun.Soniox;
        }
        return internalApi.getMeetingLiveTimingRun(uuid, providerGetMeetingLiveTimingRun, nv0Var);
    }

    static /* synthetic */ Object getMeetingLiveTimingWindow$default(InternalApi internalApi, UUID uuid, UUID uuid2, Integer num, Integer num2, Integer num3, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getMeetingLiveTimingWindow");
            return null;
        }
        if ((i & 2) != 0) {
            uuid2 = null;
        }
        if ((i & 4) != 0) {
            num = 0;
        }
        if ((i & 8) != 0) {
            num2 = 60000;
        }
        if ((i & 16) != 0) {
            num3 = null;
        }
        return internalApi.getMeetingLiveTimingWindow(uuid, uuid2, num, num2, num3, nv0Var);
    }

    static /* synthetic */ Object listEnterprisePilots$default(InternalApi internalApi, Integer num, Integer num2, StatusListEnterprisePilots statusListEnterprisePilots, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: listEnterprisePilots");
            return null;
        }
        if ((i & 1) != 0) {
            num = 20;
        }
        if ((i & 2) != 0) {
            num2 = 0;
        }
        if ((i & 4) != 0) {
            statusListEnterprisePilots = null;
        }
        return internalApi.listEnterprisePilots(num, num2, statusListEnterprisePilots, nv0Var);
    }

    static /* synthetic */ Object listMeetingRelabelerInventory$default(InternalApi internalApi, String str, OffsetDateTime offsetDateTime, Integer num, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: listMeetingRelabelerInventory");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            offsetDateTime = null;
        }
        if ((i & 4) != 0) {
            num = 100;
        }
        return internalApi.listMeetingRelabelerInventory(str, offsetDateTime, num, nv0Var);
    }

    static /* synthetic */ Object listPromoCampaigns$default(InternalApi internalApi, Integer num, Integer num2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: listPromoCampaigns");
            return null;
        }
        if ((i & 1) != 0) {
            num = 50;
        }
        if ((i & 2) != 0) {
            num2 = 0;
        }
        return internalApi.listPromoCampaigns(num, num2, nv0Var);
    }

    static /* synthetic */ Object listPromoCodes$default(InternalApi internalApi, UUID uuid, Integer num, Integer num2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: listPromoCodes");
            return null;
        }
        if ((i & 2) != 0) {
            num = 50;
        }
        if ((i & 4) != 0) {
            num2 = 0;
        }
        return internalApi.listPromoCodes(uuid, num, num2, nv0Var);
    }

    static /* synthetic */ Object listPromoRedemptions$default(InternalApi internalApi, Integer num, Integer num2, UUID uuid, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: listPromoRedemptions");
            return null;
        }
        if ((i & 1) != 0) {
            num = 50;
        }
        if ((i & 2) != 0) {
            num2 = 0;
        }
        if ((i & 4) != 0) {
            uuid = null;
        }
        return internalApi.listPromoRedemptions(num, num2, uuid, nv0Var);
    }

    static /* synthetic */ Object searchEnterprises$default(InternalApi internalApi, String str, Integer num, Integer num2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: searchEnterprises");
            return null;
        }
        if ((i & 2) != 0) {
            num = 50;
        }
        if ((i & 4) != 0) {
            num2 = 0;
        }
        return internalApi.searchEnterprises(str, num, num2, nv0Var);
    }

    static /* synthetic */ Object startMeetingLiveTimingRun$default(InternalApi internalApi, UUID uuid, ProviderStartMeetingLiveTimingRun providerStartMeetingLiveTimingRun, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: startMeetingLiveTimingRun");
            return null;
        }
        if ((i & 2) != 0) {
            providerStartMeetingLiveTimingRun = ProviderStartMeetingLiveTimingRun.Soniox;
        }
        return internalApi.startMeetingLiveTimingRun(uuid, providerStartMeetingLiveTimingRun, nv0Var);
    }

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/add-enterprise-domain")
    Object addEnterpriseDomain(@s30 AddEnterpriseDomainRequest addEnterpriseDomainRequest, nv0<? super n55<AddEnterpriseDomainResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/enterprises/{enterprise_id}/members")
    Object addUsersToEnterprise(@kh4("enterprise_id") UUID uuid, @s30 AddUsersToEnterpriseRequest addUsersToEnterpriseRequest, nv0<? super n55<AddUsersToEnterpriseResponse>> nv0Var);

    @jx3
    @lc4("api/v1/internal/enterprises/{enterprise_id}/members/upload")
    Object addUsersToEnterpriseFileUpload(@kh4("enterprise_id") UUID uuid, @gh4 lx3 lx3Var, @qx4("create_missing_users") Boolean bool, @qx4("role") EnterpriseRole enterpriseRole, nv0<? super n55<AddUsersToEnterpriseResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/referral/apply")
    Object adminApplyReferral(@s30 AdminApplyReferralRequest adminApplyReferralRequest, nv0<? super n55<AdminApplyReferralResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/memory/list")
    Object adminListUserMemories(@s30 AdminMemoryListRequest adminMemoryListRequest, nv0<? super n55<AdminMemoryListResponse>> nv0Var);

    @t62("api/v1/internal/users/lookup")
    Object adminLookupUser(@qx4("q") String str, nv0<? super n55<AdminUserLookupResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/memory/search")
    Object adminSearchUserMemories(@s30 AdminMemorySearchRequest adminMemorySearchRequest, nv0<? super n55<AdminMemorySearchResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/users/stripe-customer-id")
    Object adminUpdateStripeCustomerId(@s30 AdminUpdateStripeCustomerIdRequest adminUpdateStripeCustomerIdRequest, nv0<? super n55<AdminUpdateStripeCustomerIdResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/billing-ops/commit")
    Object commit(@s30 CommitRequest commitRequest, nv0<? super n55<CommitResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/billing-ops/commit")
    Object commit_0(@s30 CommitRequest commitRequest, nv0<? super n55<CommitResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/billing-configs/create")
    Object createBillingConfig(@s30 EnterpriseBillingConfigCreate enterpriseBillingConfigCreate, nv0<? super n55<EnterpriseBillingConfigResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/blocked-domains/create")
    Object createBlockedDomain(@s30 AddBlockedDomainRequest addBlockedDomainRequest, nv0<? super n55<AddBlockedDomainResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/enterprises/create-pilot")
    Object createEnterprisePilot(@s30 CreateEnterprisePilotRequest createEnterprisePilotRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/promo/campaigns")
    Object createPromoCampaign(@s30 CreateCampaignRequest createCampaignRequest, nv0<? super n55<CampaignListItem>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/promo/campaigns/{campaign_id}/codes")
    Object createPromoCodes(@kh4("campaign_id") UUID uuid, @s30 CreateCodesRequest createCodesRequest, nv0<? super n55<CreateCodesResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/enterprises/create-sales-led")
    Object createSalesLedEnterprise(@s30 CreateSalesLedEnterpriseRequest createSalesLedEnterpriseRequest, nv0<? super n55<CreateSalesLedEnterpriseResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/enterprises/create-sales-led-custom-billing")
    Object createSalesLedEnterpriseCustomBilling(@s30 CreateSalesLedEnterpriseCustomBillingRequest createSalesLedEnterpriseCustomBillingRequest, nv0<? super n55<CreateSalesLedEnterpriseResponse>> nv0Var);

    @yx0("api/v1/internal/billing-configs/{config_id}")
    Object deleteBillingConfig(@kh4("config_id") UUID uuid, nv0<? super n55<Object>> nv0Var);

    @yx0("api/v1/internal/blocked-domains/{blocked_domain_id}")
    Object deleteBlockedDomain(@kh4("blocked_domain_id") UUID uuid, nv0<? super n55<Object>> nv0Var);

    @yx0("api/v1/internal/meetings/{meeting_id}/attribution/ground-truth")
    Object discardMeetingAttributionGroundTruth(@kh4("meeting_id") UUID uuid, @qx4("expected_version") int i, nv0<? super n55<MeetingAttributionGtDiscardResponse>> nv0Var);

    @t62("api/v1/internal/extensions/bundle")
    Object downloadExtensionBundle(@qx4("version") String str, nv0<? super n55<ExtensionBundleResponse>> nv0Var);

    @t62("api/v1/internal/promo/campaigns/{campaign_id}/codes/export")
    Object exportPromoCodesCsv(@kh4("campaign_id") UUID uuid, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/meetings/{meeting_id}/attribution/ground-truth/finalize")
    Object finalizeMeetingAttributionGroundTruth(@kh4("meeting_id") UUID uuid, @s30 MeetingAttributionGtFinalizeRequest meetingAttributionGtFinalizeRequest, nv0<? super n55<MeetingAttributionGtFinalizeResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/marketing/flow-state/generate-send")
    Object generateAndSendFlowStateEmails(@s30 GenerateAndSendFlowStateRequest generateAndSendFlowStateRequest, nv0<? super n55<MarketingJobResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/marketing/flow-state/generate")
    Object generateFlowStateProfiles(@s30 GenerateFlowStateRequest generateFlowStateRequest, nv0<? super n55<MarketingJobResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/marketing/weekly-stats/generate")
    Object generateWeeklyStats(@s30 WeeklyStatsGenerateRequest weeklyStatsGenerateRequest, nv0<? super n55<WeeklyStatsGenerateResponse>> nv0Var);

    @t62("api/v1/internal/blocked-domains")
    Object getBlockedDomains(nv0<? super n55<BlockedDomainsListResponse>> nv0Var);

    @t62("api/v1/internal/enterprise/{enterprise_id}")
    Object getEnterpriseDetails(@kh4("enterprise_id") UUID uuid, nv0<? super n55<EnterpriseDetailsResponse>> nv0Var);

    @t62("api/v1/internal/enterprises/{enterprise_id}/members")
    Object getEnterpriseMembers(@kh4("enterprise_id") UUID uuid, @qx4("limit") Integer num, @qx4("offset") Integer num2, @qx4("search") String str, @qx4("sort_by") SortByGetEnterpriseMembers sortByGetEnterpriseMembers, @qx4("sort_dir") SortDirGetEnterpriseMembers sortDirGetEnterpriseMembers, @qx4("role") EnterpriseRole enterpriseRole, nv0<? super n55<EnterpriseMembersResponse>> nv0Var);

    @t62("api/v1/internal/marketing/flow-state/jobs/{job_id}")
    Object getFlowStateJob(@kh4("job_id") UUID uuid, nv0<? super n55<MarketingJobStatusResponse>> nv0Var);

    @t62("api/v1/internal/marketing/flow-state/months/{reporting_month}")
    Object getFlowStateMonthSummary(@kh4("reporting_month") LocalDate localDate, nv0<? super n55<FlowStateMonthSummaryResponse>> nv0Var);

    @t62("api/v1/internal/marketing/weekly-stats/batch/runs/latest")
    Object getLatestWeeklyStatsBatchRun(@qx4("snapshot_at") OffsetDateTime offsetDateTime, @qx4("dry_run") boolean z, nv0<? super n55<WeeklyStatsBatchLatestRunResponse>> nv0Var);

    @t62("api/v1/internal/meetings/{meeting_id}/attribution/audio-url")
    Object getMeetingAttributionAudioUrl(@kh4("meeting_id") UUID uuid, @qx4("download") Boolean bool, @qx4("job_id") UUID uuid2, nv0<? super n55<MeetingAudioUrlResponse>> nv0Var);

    @t62("api/v1/internal/meetings/{meeting_id}/attribution/ground-truth")
    Object getMeetingAttributionGroundTruth(@kh4("meeting_id") UUID uuid, nv0<? super n55<MeetingAttributionGtDocumentResponse>> nv0Var);

    @t62("api/v1/internal/meetings/attribution/ground-truth/leaderboard")
    Object getMeetingAttributionGroundTruthLeaderboard(nv0<? super n55<MeetingAttributionGtLeaderboardResponse>> nv0Var);

    @t62("api/v1/internal/meetings/{meeting_id}/attribution/ground-truth/raw")
    Object getMeetingAttributionGroundTruthRaw(@kh4("meeting_id") UUID uuid, @qx4("expected_prefill_version") String str, @qx4("expected_raw_sha256") String str2, nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/internal/meetings/{meeting_id}/attribution/gt/export")
    Object getMeetingAttributionGtExport(@kh4("meeting_id") UUID uuid, nv0<? super n55<MeetingAttributionGtExportResponse>> nv0Var);

    @t62("api/v1/internal/meetings/{meeting_id}/attribution/gt-prefill")
    Object getMeetingAttributionGtPrefill(@kh4("meeting_id") UUID uuid, nv0<? super n55<MeetingAttributionGtPrefillResponse>> nv0Var);

    @t62("api/v1/internal/meetings/{meeting_id}/attribution/jobs")
    Object getMeetingAttributionJobs(@kh4("meeting_id") UUID uuid, nv0<? super n55<MeetingAttributionJobsResponse>> nv0Var);

    @t62("api/v1/internal/meetings/{meeting_id}/attribution/live")
    Object getMeetingAttributionLive(@kh4("meeting_id") UUID uuid, nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/internal/meetings/{meeting_id}/attribution/provider-artifacts")
    Object getMeetingAttributionProviderArtifacts(@kh4("meeting_id") UUID uuid, @qx4("expected_revision") String str, nv0<? super n55<ProviderArtifactsResponse>> nv0Var);

    @t62("api/v1/internal/meetings/{meeting_id}/attribution/refined")
    Object getMeetingAttributionRefined(@kh4("meeting_id") UUID uuid, @qx4("job_id") UUID uuid2, nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/internal/meetings/{meeting_id}/attribution/refined-raw")
    Object getMeetingAttributionRefinedRaw(@kh4("meeting_id") UUID uuid, nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/internal/meetings/{meeting_id}/attribution/relabeler")
    Object getMeetingAttributionRelabeler(@kh4("meeting_id") UUID uuid, nv0<? super n55<RelabelerComparisonResponse>> nv0Var);

    @t62("api/v1/internal/meetings/{meeting_id}/attribution/shipped")
    Object getMeetingAttributionShipped(@kh4("meeting_id") UUID uuid, @qx4("revision") String str, nv0<? super n55<ShippedAttributionResponse>> nv0Var);

    @t62("api/v1/internal/meetings/{meeting_id}/attribution/speaker-map")
    Object getMeetingAttributionSpeakerMap(@kh4("meeting_id") UUID uuid, @qx4("job_id") UUID uuid2, nv0<? super n55<MeetingSpeakerMapResponse>> nv0Var);

    @t62("api/v1/internal/meetings/{meeting_id}/attribution/speaker-observations")
    Object getMeetingAttributionSpeakerObservations(@kh4("meeting_id") UUID uuid, nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/internal/meetings/{meeting_id}/attribution/turn-preference")
    Object getMeetingAttributionTurnPreference(@kh4("meeting_id") UUID uuid, nv0<? super n55<MeetingAttributionTurnPreferenceResponse>> nv0Var);

    @t62("api/v1/internal/meetings/attribution/turn-preference/results")
    Object getMeetingAttributionTurnPreferenceResults(nv0<? super n55<MeetingAttributionTurnPreferenceResultsResponse>> nv0Var);

    @t62("api/v1/internal/meetings/{meeting_id}/attribution/live-timing/run")
    Object getMeetingLiveTimingRun(@kh4("meeting_id") UUID uuid, @qx4("provider") ProviderGetMeetingLiveTimingRun providerGetMeetingLiveTimingRun, nv0<? super n55<LiveTimingRunResponse>> nv0Var);

    @t62("api/v1/internal/meetings/{meeting_id}/attribution/live-timing")
    Object getMeetingLiveTimingWindow(@kh4("meeting_id") UUID uuid, @qx4("socket_id") UUID uuid2, @qx4("start_ms") Integer num, @qx4("window_ms") Integer num2, @qx4("start_batch") Integer num3, nv0<? super n55<LiveTimingWindowResponse>> nv0Var);

    @t62("api/v1/internal/enterprises/{enterprise_id}/pending-invoice")
    Object getPendingInvoice(@kh4("enterprise_id") UUID uuid, nv0<? super n55<PendingInvoiceResponse>> nv0Var);

    @t62("api/v1/internal/promo/campaigns/{campaign_id}")
    Object getPromoCampaign(@kh4("campaign_id") UUID uuid, nv0<? super n55<CampaignListItem>> nv0Var);

    @t62("api/v1/internal/enterprises/{enterprise_id}/public-api-access")
    Object getPublicApiAccess(@kh4("enterprise_id") UUID uuid, nv0<? super n55<PublicAPIPolicy>> nv0Var);

    @t62("api/v1/internal/public-domains")
    Object getPublicDomains(nv0<? super n55<PublicDomainsListResponse>> nv0Var);

    @t62("api/v1/internal/university-domains")
    Object getUniversityDomains(nv0<? super n55<UniversityDomainsListResponse>> nv0Var);

    @t62("api/v1/internal/marketing/weekly-stats/batch/runs/{run_id}")
    Object getWeeklyStatsBatchRun(@kh4("run_id") UUID uuid, nv0<? super n55<WeeklyStatsBatchRunStatusResponse>> nv0Var);

    @t62("api/v1/internal/marketing/weekly-stats/batch/trigger-requests/{request_id}")
    Object getWeeklyStatsBatchTriggerRequest(@kh4("request_id") UUID uuid, nv0<? super n55<WeeklyStatsBatchTriggerStatusResponse>> nv0Var);

    @t62("api/v1/internal/enterprises/{enterprise_id}/workos-directory-status")
    Object getWorkosDirectoryStatus(@kh4("enterprise_id") UUID uuid, nv0<? super n55<WorkosDirectoryStatusResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/users/trial-end/bulk")
    Object internalBulkProvisionUserTrialEnd(@s30 BulkProvisionUserTrialEndRequest bulkProvisionUserTrialEndRequest, nv0<? super n55<BulkUpdateUserTrialEndResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/internal/users/trial-end/bulk")
    Object internalBulkUpdateUserTrialEnd(@s30 BulkUpdateUserTrialEndRequest bulkUpdateUserTrialEndRequest, nv0<? super n55<BulkUpdateUserTrialEndResponse>> nv0Var);

    @lc4("api/v1/internal/domains/{domain_id}/check-verification")
    Object internalCheckDomainVerification(@kh4("domain_id") UUID uuid, nv0<? super n55<DomainVerificationStatus>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/enterprises/create")
    Object internalCreateEnterprise(@s30 CreateEnterpriseFromAdminRequest createEnterpriseFromAdminRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/enterprises/{enterprise_id}/disband")
    Object internalDisbandEnterprise(@kh4("enterprise_id") UUID uuid, @s30 DisbandEnterpriseRequest disbandEnterpriseRequest, nv0<? super n55<DisbandEnterpriseResponse>> nv0Var);

    @t62("api/v1/internal/domains/{domain_id}/verification-status")
    Object internalGetDomainVerificationStatus(@kh4("domain_id") UUID uuid, nv0<? super n55<DomainVerificationStatus>> nv0Var);

    @lc4("api/v1/internal/domains/{domain_id}/initiate-verification")
    Object internalInitiateDomainVerification(@kh4("domain_id") UUID uuid, nv0<? super n55<DomainVerificationInitiateResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/cost-centers/preview-provision")
    Object internalPreviewCostCenterProvision(@s30 InternalCostCenterProvisionRequest internalCostCenterProvisionRequest, nv0<? super n55<InternalCostCenterProvisionPreviewResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/cost-centers/preview-provision")
    Object internalPreviewCostCenterProvision_0(@s30 InternalCostCenterProvisionRequest internalCostCenterProvisionRequest, nv0<? super n55<InternalCostCenterProvisionPreviewResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/cost-centers/provision")
    Object internalProvisionCostCenter(@s30 InternalCostCenterProvisionRequest internalCostCenterProvisionRequest, nv0<? super n55<InternalCostCenterProvisionResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/cost-centers/provision")
    Object internalProvisionCostCenter_0(@s30 InternalCostCenterProvisionRequest internalCostCenterProvisionRequest, nv0<? super n55<InternalCostCenterProvisionResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/internal/enterprises/{enterprise_id}/gates")
    Object internalUpdateEnterpriseGates(@kh4("enterprise_id") UUID uuid, @s30 UpdateEnterpriseGatesRequest updateEnterpriseGatesRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/internal/enterprises/{enterprise_id}/settings")
    Object internalUpdateEnterpriseSettings(@kh4("enterprise_id") UUID uuid, @s30 UpdateEnterpriseSettingsRequest updateEnterpriseSettingsRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/internal/users/trial-end")
    Object internalUpdateUserTrialEnd(@s30 UpdateUserTrialEndRequest updateUserTrialEndRequest, nv0<? super n55<UpdateUserTrialEndResponse>> nv0Var);

    @t62("api/v1/internal/billing-configs")
    Object listBillingConfigs(nv0<? super n55<EnterpriseBillingConfigListResponse>> nv0Var);

    @t62("api/v1/internal/billing-ops/cost-centers/{enterprise_id}")
    Object listCostCentersForEnterprise(@kh4("enterprise_id") UUID uuid, nv0<? super n55<ListCostCentersResponse>> nv0Var);

    @t62("api/v1/internal/billing-ops/cost-centers/{enterprise_id}")
    Object listCostCentersForEnterprise_0(@kh4("enterprise_id") UUID uuid, nv0<? super n55<ListCostCentersResponse>> nv0Var);

    @t62("api/v1/internal/enterprises/pilots")
    Object listEnterprisePilots(@qx4("limit") Integer num, @qx4("offset") Integer num2, @qx4("status") StatusListEnterprisePilots statusListEnterprisePilots, nv0<? super n55<EnterprisePilotsResponse>> nv0Var);

    @t62("api/v1/internal/meetings/attribution/relabeler/inventory")
    Object listMeetingRelabelerInventory(@qx4("cursor") String str, @qx4("cutoff") OffsetDateTime offsetDateTime, @qx4("limit") Integer num, nv0<? super n55<RelabelerInventoryResponse>> nv0Var);

    @t62("api/v1/internal/billing-ops/operations")
    Object listOperations(nv0<? super n55<ListOperationsResponse>> nv0Var);

    @t62("api/v1/internal/billing-ops/operations")
    Object listOperations_0(nv0<? super n55<ListOperationsResponse>> nv0Var);

    @t62("api/v1/internal/promo/campaigns")
    Object listPromoCampaigns(@qx4("limit") Integer num, @qx4("offset") Integer num2, nv0<? super n55<CampaignListResponse>> nv0Var);

    @t62("api/v1/internal/promo/campaigns/{campaign_id}/codes")
    Object listPromoCodes(@kh4("campaign_id") UUID uuid, @qx4("limit") Integer num, @qx4("offset") Integer num2, nv0<? super n55<CodeListResponse>> nv0Var);

    @t62("api/v1/internal/promo/redemptions")
    Object listPromoRedemptions(@qx4("limit") Integer num, @qx4("offset") Integer num2, @qx4("campaign_id") UUID uuid, nv0<? super n55<RedemptionListResponse>> nv0Var);

    @t62("api/v1/internal/billing-ops/invoices/{cost_center_id}")
    Object listRecentInvoicesForCostCenter(@kh4("cost_center_id") UUID uuid, nv0<? super n55<ListRecentInvoicesResponse>> nv0Var);

    @t62("api/v1/internal/billing-ops/invoices/{cost_center_id}")
    Object listRecentInvoicesForCostCenter_0(@kh4("cost_center_id") UUID uuid, nv0<? super n55<ListRecentInvoicesResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/meetings/{meeting_id}/attribution/gt-keywords")
    Object postMeetingAttributionGtKeywords(@kh4("meeting_id") UUID uuid, @s30 MeetingAttributionGtKeywordsRequest meetingAttributionGtKeywordsRequest, nv0<? super n55<MeetingAttributionGtKeywordsResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/billing-ops/preview")
    Object preview(@s30 PreviewRequest previewRequest, nv0<? super n55<PreviewResponse>> nv0Var);

    @t62("api/v1/internal/enterprises/{enterprise_id}/sync-directory-users/preview")
    Object previewEnterpriseDirectoryUsers(@kh4("enterprise_id") UUID uuid, nv0<? super n55<DirectorySyncPreview>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/marketing/flow-state/preview")
    Object previewFlowStateProfiles(@s30 FlowStatePreviewRequest flowStatePreviewRequest, nv0<? super n55<FlowStateProfilePreviewResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/meetings/{meeting_id}/attribution/speaker-consensus/preview")
    Object previewMeetingSpeakerConsensus(@kh4("meeting_id") UUID uuid, @s30 ConsensusPreviewRequest consensusPreviewRequest, nv0<? super n55<ConsensusPreviewResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/marketing/weekly-stats/preview")
    Object previewWeeklyStats(@s30 WeeklyStatsPreviewRequest weeklyStatsPreviewRequest, nv0<? super n55<WeeklyStatsPreviewResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/billing-ops/preview")
    Object preview_0(@s30 PreviewRequest previewRequest, nv0<? super n55<PreviewResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @mc4("api/v1/internal/enterprises/{enterprise_id}/public-api-access")
    Object putPublicApiAccess(@kh4("enterprise_id") UUID uuid, @s30 UpdatePublicAPIPolicyRequest updatePublicAPIPolicyRequest, nv0<? super n55<PublicAPIPolicy>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/enterprises/{enterprise_id}/reactivate-pilot")
    Object reactivateEnterprisePilot(@kh4("enterprise_id") UUID uuid, @s30 ReactivateEnterprisePilotRequest reactivateEnterprisePilotRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/enterprises/{enterprise_id}/members/remove")
    Object removeUsersFromEnterprise(@kh4("enterprise_id") UUID uuid, @s30 RemoveUsersFromEnterpriseRequest removeUsersFromEnterpriseRequest, nv0<? super n55<RemoveUsersFromEnterpriseResponse>> nv0Var);

    @jx3
    @lc4("api/v1/internal/enterprises/{enterprise_id}/members/remove/upload")
    Object removeUsersFromEnterpriseFileUpload(@kh4("enterprise_id") UUID uuid, @gh4 lx3 lx3Var, nv0<? super n55<RemoveUsersFromEnterpriseResponse>> nv0Var);

    @lc4("api/v1/internal/meetings/{meeting_id}/attribution/relabeler/replay")
    Object replayMeetingAttributionRelabeler(@kh4("meeting_id") UUID uuid, nv0<? super n55<RelabelerReplayResponse>> nv0Var);

    @lc4("api/v1/internal/meetings/{meeting_id}/attribution/live-speaker-replay")
    Object replayMeetingLiveSpeakers(@kh4("meeting_id") UUID uuid, nv0<? super n55<LiveSpeakerReplayResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/meetings/{meeting_id}/attribution/jobs/{source_job_id}/rerun")
    Object rerunMeetingAttributionJob(@kh4("meeting_id") UUID uuid, @kh4("source_job_id") UUID uuid2, @s30 MeetingAttributionJobRerunRequest meetingAttributionJobRerunRequest, nv0<? super n55<MeetingAttributionJobRerunResponse>> nv0Var);

    @lc4("api/v1/internal/enterprises/{enterprise_id}/revoke-sales-owned-access")
    Object revokeSalesOwnedAccess(@kh4("enterprise_id") UUID uuid, nv0<? super n55<RevokeSalesOwnedAccessResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @mc4("api/v1/internal/meetings/{meeting_id}/attribution/ground-truth")
    Object saveMeetingAttributionGroundTruth(@kh4("meeting_id") UUID uuid, @s30 MeetingAttributionGtSaveRequest meetingAttributionGtSaveRequest, nv0<? super n55<MeetingAttributionGtSaveResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/meetings/{meeting_id}/attribution/turn-preference")
    Object saveMeetingAttributionTurnPreference(@kh4("meeting_id") UUID uuid, @s30 MeetingAttributionTurnPreferenceVotesRequest meetingAttributionTurnPreferenceVotesRequest, nv0<? super n55<MeetingAttributionTurnPreferenceResponse>> nv0Var);

    @t62("api/v1/internal/enterprises")
    Object searchEnterprises(@qx4("search") String str, @qx4("limit") Integer num, @qx4("offset") Integer num2, nv0<? super n55<AllEnterprisesResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/enterprises/{enterprise_id}/send-invoice")
    Object sendEnterpriseInvoice(@kh4("enterprise_id") UUID uuid, @s30 SendInvoiceRequest sendInvoiceRequest, nv0<? super n55<SendInvoiceResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/marketing/flow-state/send")
    Object sendFlowStateEmails(@s30 SendFlowStateRequest sendFlowStateRequest, nv0<? super n55<MarketingJobResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/marketing/weekly-stats/send-test")
    Object sendTestWeeklyStats(@s30 WeeklyStatsSendTestRequest weeklyStatsSendTestRequest, nv0<? super n55<WeeklyStatsSendTestResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/enterprises/{enterprise_id}/members/superadmin")
    Object setEnterpriseSuperadmin(@kh4("enterprise_id") UUID uuid, @s30 SetEnterpriseSuperadminRequest setEnterpriseSuperadminRequest, nv0<? super n55<SetEnterpriseSuperadminResponse>> nv0Var);

    @lc4("api/v1/internal/meetings/{meeting_id}/attribution/live-timing/run")
    Object startMeetingLiveTimingRun(@kh4("meeting_id") UUID uuid, @qx4("provider") ProviderStartMeetingLiveTimingRun providerStartMeetingLiveTimingRun, nv0<? super n55<LiveTimingRunResponse>> nv0Var);

    @lc4("api/v1/internal/enterprises/sync-all-directory-users")
    Object syncAllEnterpriseDirectoryUsers(nv0<? super n55<DirectorySyncStartedResponse>> nv0Var);

    @lc4("api/v1/internal/enterprises/{enterprise_id}/sync-directory-users")
    Object syncEnterpriseDirectoryUsers(@kh4("enterprise_id") UUID uuid, nv0<? super n55<DirectorySyncStartedResponse>> nv0Var);

    @lc4("api/v1/internal/enterprises/{enterprise_id}/sync-workos")
    Object syncEnterpriseDomainsToWorkos(@kh4("enterprise_id") UUID uuid, nv0<? super n55<SyncDomainsToWorkosResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/internal/enterprises/{enterprise_id}/domains/{domain_id}/toggle-deleted")
    Object toggleDomainDeleted(@kh4("enterprise_id") UUID uuid, @kh4("domain_id") UUID uuid2, @s30 ToggleDomainDeletedRequest toggleDomainDeletedRequest, nv0<? super n55<ToggleDomainDeletedResponse>> nv0Var);

    @kc4("api/v1/internal/promo/codes/{code_id}")
    Object togglePromoCodeActive(@kh4("code_id") UUID uuid, @qx4("is_active") boolean z, nv0<? super n55<CodeListItem>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/marketing/weekly-stats/batch/run")
    Object triggerWeeklyStatsBatchRun(@s30 WeeklyStatsBatchTriggerRequestBody weeklyStatsBatchTriggerRequestBody, nv0<? super n55<WeeklyStatsBatchTriggerAcceptedResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/internal/billing-configs/{config_id}")
    Object updateBillingConfig(@kh4("config_id") UUID uuid, @s30 EnterpriseBillingConfigUpdate enterpriseBillingConfigUpdate, nv0<? super n55<EnterpriseBillingConfigResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/internal/enterprises/{enterprise_id}/name")
    Object updateEnterpriseName(@kh4("enterprise_id") UUID uuid, @s30 UpdateEnterpriseNameRequest updateEnterpriseNameRequest, nv0<? super n55<UpdateEnterpriseNameResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/internal/enterprises/{enterprise_id}/update-pilot-end")
    Object updateEnterprisePilotEnd(@kh4("enterprise_id") UUID uuid, @s30 UpdatePilotEndRequest updatePilotEndRequest, nv0<? super n55<UpdatePilotEndResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/internal/enterprises/{enterprise_id}/notetaker-entitlements")
    Object updateNotetakerEntitlements(@kh4("enterprise_id") UUID uuid, @s30 UpdateNotetakerEntitlementsRequest updateNotetakerEntitlementsRequest, nv0<? super n55<UpdateNotetakerEntitlementsResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/internal/enterprises/{enterprise_id}/preserve-seats")
    Object updatePreserveContractedSeats(@kh4("enterprise_id") UUID uuid, @s30 UpdatePreserveContractedSeatsRequest updatePreserveContractedSeatsRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/internal/promo/campaigns/{campaign_id}")
    Object updatePromoCampaign(@kh4("campaign_id") UUID uuid, @s30 UpdateCampaignRequest updateCampaignRequest, nv0<? super n55<CampaignListItem>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/internal/enterprises/{enterprise_id}/members/update-role")
    Object updateUserEnterpriseRole(@kh4("enterprise_id") UUID uuid, @s30 UpdateUsersRoleRequest updateUsersRoleRequest, nv0<? super n55<UpdateUsersRoleResponse>> nv0Var);

    @jx3
    @lc4("api/v1/internal/enterprises/{enterprise_id}/members/update-role-bulk")
    Object updateUserRolesFileUpload(@kh4("enterprise_id") UUID uuid, @qx4("role") EnterpriseRole enterpriseRole, @gh4 lx3 lx3Var, nv0<? super n55<UpdateUsersRoleResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/internal/enterprises/{enterprise_id}/workos-directory-id")
    Object updateWorkosDirectoryId(@kh4("enterprise_id") UUID uuid, @s30 UpdateWorkosDirectoryIdRequest updateWorkosDirectoryIdRequest, nv0<? super n55<Object>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/InternalMarketingApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.FlowStateMonthSummaryResponse;
import com.wispr.flow.openapi.models.FlowStatePreviewRequest;
import com.wispr.flow.openapi.models.FlowStateProfilePreviewResponse;
import com.wispr.flow.openapi.models.GenerateAndSendFlowStateRequest;
import com.wispr.flow.openapi.models.GenerateFlowStateRequest;
import com.wispr.flow.openapi.models.MarketingJobResponse;
import com.wispr.flow.openapi.models.MarketingJobStatusResponse;
import com.wispr.flow.openapi.models.SendFlowStateRequest;
import com.wispr.flow.openapi.models.WeeklyStatsBatchLatestRunResponse;
import com.wispr.flow.openapi.models.WeeklyStatsBatchRunStatusResponse;
import com.wispr.flow.openapi.models.WeeklyStatsBatchTriggerAcceptedResponse;
import com.wispr.flow.openapi.models.WeeklyStatsBatchTriggerRequestBody;
import com.wispr.flow.openapi.models.WeeklyStatsBatchTriggerStatusResponse;
import com.wispr.flow.openapi.models.WeeklyStatsGenerateRequest;
import com.wispr.flow.openapi.models.WeeklyStatsGenerateResponse;
import com.wispr.flow.openapi.models.WeeklyStatsPreviewRequest;
import com.wispr.flow.openapi.models.WeeklyStatsPreviewResponse;
import com.wispr.flow.openapi.models.WeeklyStatsSendTestRequest;
import com.wispr.flow.openapi.models.WeeklyStatsSendTestResponse;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;
import kotlin.Metadata;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u0011H§@¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00042\b\b\u0001\u0010\u0017\u001a\u00020\u0016H§@¢\u0006\u0004\b\u0019\u0010\u001aJ*\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00042\b\b\u0001\u0010\u001c\u001a\u00020\u001b2\b\b\u0001\u0010\u001e\u001a\u00020\u001dH§@¢\u0006\u0004\b \u0010!J \u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00042\b\b\u0001\u0010\"\u001a\u00020\u0011H§@¢\u0006\u0004\b$\u0010\u0015J \u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00042\b\b\u0001\u0010%\u001a\u00020\u0011H§@¢\u0006\u0004\b'\u0010\u0015J \u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u00042\b\b\u0001\u0010)\u001a\u00020(H§@¢\u0006\u0004\b+\u0010,J \u00100\u001a\b\u0012\u0004\u0012\u00020/0\u00042\b\b\u0001\u0010.\u001a\u00020-H§@¢\u0006\u0004\b0\u00101J \u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u00103\u001a\u000202H§@¢\u0006\u0004\b4\u00105J \u00109\u001a\b\u0012\u0004\u0012\u0002080\u00042\b\b\u0001\u00107\u001a\u000206H§@¢\u0006\u0004\b9\u0010:J \u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00042\b\b\u0001\u0010<\u001a\u00020;H§@¢\u0006\u0004\b>\u0010?¨\u0006@À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/InternalMarketingApi;", "", "Lcom/wispr/flow/openapi/models/GenerateAndSendFlowStateRequest;", "generateAndSendFlowStateRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/MarketingJobResponse;", "generateAndSendFlowStateEmails", "(Lcom/wispr/flow/openapi/models/GenerateAndSendFlowStateRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/GenerateFlowStateRequest;", "generateFlowStateRequest", "generateFlowStateProfiles", "(Lcom/wispr/flow/openapi/models/GenerateFlowStateRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/WeeklyStatsGenerateRequest;", "weeklyStatsGenerateRequest", "Lcom/wispr/flow/openapi/models/WeeklyStatsGenerateResponse;", "generateWeeklyStats", "(Lcom/wispr/flow/openapi/models/WeeklyStatsGenerateRequest;Lnv0;)Ljava/lang/Object;", "Ljava/util/UUID;", "jobId", "Lcom/wispr/flow/openapi/models/MarketingJobStatusResponse;", "getFlowStateJob", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "Ljava/time/LocalDate;", "reportingMonth", "Lcom/wispr/flow/openapi/models/FlowStateMonthSummaryResponse;", "getFlowStateMonthSummary", "(Ljava/time/LocalDate;Lnv0;)Ljava/lang/Object;", "Ljava/time/OffsetDateTime;", "snapshotAt", "", "dryRun", "Lcom/wispr/flow/openapi/models/WeeklyStatsBatchLatestRunResponse;", "getLatestWeeklyStatsBatchRun", "(Ljava/time/OffsetDateTime;ZLnv0;)Ljava/lang/Object;", "runId", "Lcom/wispr/flow/openapi/models/WeeklyStatsBatchRunStatusResponse;", "getWeeklyStatsBatchRun", "requestId", "Lcom/wispr/flow/openapi/models/WeeklyStatsBatchTriggerStatusResponse;", "getWeeklyStatsBatchTriggerRequest", "Lcom/wispr/flow/openapi/models/FlowStatePreviewRequest;", "flowStatePreviewRequest", "Lcom/wispr/flow/openapi/models/FlowStateProfilePreviewResponse;", "previewFlowStateProfiles", "(Lcom/wispr/flow/openapi/models/FlowStatePreviewRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/WeeklyStatsPreviewRequest;", "weeklyStatsPreviewRequest", "Lcom/wispr/flow/openapi/models/WeeklyStatsPreviewResponse;", "previewWeeklyStats", "(Lcom/wispr/flow/openapi/models/WeeklyStatsPreviewRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SendFlowStateRequest;", "sendFlowStateRequest", "sendFlowStateEmails", "(Lcom/wispr/flow/openapi/models/SendFlowStateRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/WeeklyStatsSendTestRequest;", "weeklyStatsSendTestRequest", "Lcom/wispr/flow/openapi/models/WeeklyStatsSendTestResponse;", "sendTestWeeklyStats", "(Lcom/wispr/flow/openapi/models/WeeklyStatsSendTestRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/WeeklyStatsBatchTriggerRequestBody;", "weeklyStatsBatchTriggerRequestBody", "Lcom/wispr/flow/openapi/models/WeeklyStatsBatchTriggerAcceptedResponse;", "triggerWeeklyStatsBatchRun", "(Lcom/wispr/flow/openapi/models/WeeklyStatsBatchTriggerRequestBody;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface InternalMarketingApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/marketing/flow-state/generate-send")
    Object generateAndSendFlowStateEmails(@s30 GenerateAndSendFlowStateRequest generateAndSendFlowStateRequest, nv0<? super n55<MarketingJobResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/marketing/flow-state/generate")
    Object generateFlowStateProfiles(@s30 GenerateFlowStateRequest generateFlowStateRequest, nv0<? super n55<MarketingJobResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/marketing/weekly-stats/generate")
    Object generateWeeklyStats(@s30 WeeklyStatsGenerateRequest weeklyStatsGenerateRequest, nv0<? super n55<WeeklyStatsGenerateResponse>> nv0Var);

    @t62("api/v1/internal/marketing/flow-state/jobs/{job_id}")
    Object getFlowStateJob(@kh4("job_id") UUID uuid, nv0<? super n55<MarketingJobStatusResponse>> nv0Var);

    @t62("api/v1/internal/marketing/flow-state/months/{reporting_month}")
    Object getFlowStateMonthSummary(@kh4("reporting_month") LocalDate localDate, nv0<? super n55<FlowStateMonthSummaryResponse>> nv0Var);

    @t62("api/v1/internal/marketing/weekly-stats/batch/runs/latest")
    Object getLatestWeeklyStatsBatchRun(@qx4("snapshot_at") OffsetDateTime offsetDateTime, @qx4("dry_run") boolean z, nv0<? super n55<WeeklyStatsBatchLatestRunResponse>> nv0Var);

    @t62("api/v1/internal/marketing/weekly-stats/batch/runs/{run_id}")
    Object getWeeklyStatsBatchRun(@kh4("run_id") UUID uuid, nv0<? super n55<WeeklyStatsBatchRunStatusResponse>> nv0Var);

    @t62("api/v1/internal/marketing/weekly-stats/batch/trigger-requests/{request_id}")
    Object getWeeklyStatsBatchTriggerRequest(@kh4("request_id") UUID uuid, nv0<? super n55<WeeklyStatsBatchTriggerStatusResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/marketing/flow-state/preview")
    Object previewFlowStateProfiles(@s30 FlowStatePreviewRequest flowStatePreviewRequest, nv0<? super n55<FlowStateProfilePreviewResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/marketing/weekly-stats/preview")
    Object previewWeeklyStats(@s30 WeeklyStatsPreviewRequest weeklyStatsPreviewRequest, nv0<? super n55<WeeklyStatsPreviewResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/marketing/flow-state/send")
    Object sendFlowStateEmails(@s30 SendFlowStateRequest sendFlowStateRequest, nv0<? super n55<MarketingJobResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/marketing/weekly-stats/send-test")
    Object sendTestWeeklyStats(@s30 WeeklyStatsSendTestRequest weeklyStatsSendTestRequest, nv0<? super n55<WeeklyStatsSendTestResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/internal/marketing/weekly-stats/batch/run")
    Object triggerWeeklyStatsBatchRun(@s30 WeeklyStatsBatchTriggerRequestBody weeklyStatsBatchTriggerRequestBody, nv0<? super n55<WeeklyStatsBatchTriggerAcceptedResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/KeyboardTelemetryApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.KbTouchBatch;
import com.wispr.flow.openapi.models.KbTouchIngestResponse;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/KeyboardTelemetryApi;", "", "Lcom/wispr/flow/openapi/models/KbTouchBatch;", "kbTouchBatch", "Ln55;", "Lcom/wispr/flow/openapi/models/KbTouchIngestResponse;", "ingestKeyboardTelemetry", "(Lcom/wispr/flow/openapi/models/KbTouchBatch;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface KeyboardTelemetryApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/keyboard_telemetry/ingest")
    Object ingestKeyboardTelemetry(@s30 KbTouchBatch kbTouchBatch, nv0<? super n55<KbTouchIngestResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/LLMApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.AsrAudioChunksRequest;
import com.wispr.flow.openapi.models.BodyAsrLlmAsrPost;
import com.wispr.flow.openapi.models.BodyFlowApiLlmApiPost;
import com.wispr.flow.openapi.models.CheckSensibilityRequest;
import com.wispr.flow.openapi.models.CheckSensibilityResponse;
import com.wispr.flow.openapi.models.ClassifyIntentRequest;
import com.wispr.flow.openapi.models.ClassifyIntentResponse;
import com.wispr.flow.openapi.models.CommandModeRequest;
import com.wispr.flow.openapi.models.CommandModeRouteRequest;
import com.wispr.flow.openapi.models.CompletionRequest;
import com.wispr.flow.openapi.models.DetectFormalityRequest;
import com.wispr.flow.openapi.models.DetectFormalityResponse;
import com.wispr.flow.openapi.models.ExtractASRWordsRequest;
import com.wispr.flow.openapi.models.ExtractEditedWordsRequest;
import com.wispr.flow.openapi.models.ExtractEditedWordsResponse;
import com.wispr.flow.openapi.models.FlowResponseRequest;
import com.wispr.flow.openapi.models.FlowState2025Response;
import com.wispr.flow.openapi.models.FormattingRequest;
import com.wispr.flow.openapi.models.HistoryRowsRequest;
import com.wispr.flow.openapi.models.InstructModeRequest;
import com.wispr.flow.openapi.models.InstructModeResponse;
import com.wispr.flow.openapi.models.NonEnglishFormattingRequest;
import com.wispr.flow.openapi.models.OCRRequest;
import com.wispr.flow.openapi.models.PolishTextRequest;
import com.wispr.flow.openapi.models.PolishTextResponse;
import com.wispr.flow.openapi.models.VoiceProfileRequest;
import com.wispr.flow.openapi.models.VoiceProfileResponse;
import com.wispr.flow.openapi.models.WisprAgentRequest;
import com.wispr.flow.openapi.models.WisprAgentTurnCancelResponse;
import com.wispr.review.ReviewNudgeRepository;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;
import p000.yu2;

@Metadata(m14735d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001lJ \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u000e\u0010\u000fJ,\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\b\b\u0001\u0010\u0011\u001a\u00020\u00102\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0010H§@¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00042\b\b\u0001\u0010\u0017\u001a\u00020\u0016H§@¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00042\b\b\u0001\u0010\u001c\u001a\u00020\u001bH§@¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010!\u001a\u00020 H§@¢\u0006\u0004\b\"\u0010#J \u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010%\u001a\u00020$H§@¢\u0006\u0004\b&\u0010'J \u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010)\u001a\u00020(H§@¢\u0006\u0004\b*\u0010+J \u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u00042\b\b\u0001\u0010-\u001a\u00020,H§@¢\u0006\u0004\b/\u00100J \u00104\u001a\b\u0012\u0004\u0012\u0002030\u00042\b\b\u0001\u00102\u001a\u000201H§@¢\u0006\u0004\b4\u00105J \u00109\u001a\b\u0012\u0004\u0012\u0002080\u00042\b\b\u0001\u00107\u001a\u000206H§@¢\u0006\u0004\b9\u0010:J \u0010<\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010;\u001a\u00020\u0001H§@¢\u0006\u0004\b<\u0010=J \u0010@\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010?\u001a\u00020>H§@¢\u0006\u0004\b@\u0010AJ \u0010E\u001a\b\u0012\u0004\u0012\u00020D0\u00042\b\b\u0001\u0010C\u001a\u00020BH§@¢\u0006\u0004\bE\u0010FJ\u0016\u0010G\u001a\b\u0012\u0004\u0012\u00020.0\u0004H§@¢\u0006\u0004\bG\u0010HJ\u0016\u0010I\u001a\b\u0012\u0004\u0012\u0002030\u0004H§@¢\u0006\u0004\bI\u0010HJ\"\u0010L\u001a\b\u0012\u0004\u0012\u0002030\u00042\n\b\u0003\u0010K\u001a\u0004\u0018\u00010JH§@¢\u0006\u0004\bL\u0010MJ \u0010P\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010O\u001a\u00020NH§@¢\u0006\u0004\bP\u0010QJ \u0010T\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010S\u001a\u00020RH§@¢\u0006\u0004\bT\u0010UJ \u0010X\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010W\u001a\u00020VH§@¢\u0006\u0004\bX\u0010YJ \u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010[\u001a\u00020ZH§@¢\u0006\u0004\b\\\u0010]J \u0010a\u001a\b\u0012\u0004\u0012\u00020`0\u00042\b\b\u0001\u0010_\u001a\u00020^H§@¢\u0006\u0004\ba\u0010bJ \u0010e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010d\u001a\u00020cH§@¢\u0006\u0004\be\u0010fJ \u0010j\u001a\b\u0012\u0004\u0012\u00020i0\u00042\b\b\u0001\u0010h\u001a\u00020gH§@¢\u0006\u0004\bj\u0010k¨\u0006mÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/LLMApi;", "", "Lcom/wispr/flow/openapi/models/WisprAgentRequest;", "wisprAgentRequest", "Ln55;", "", "agentResponse", "(Lcom/wispr/flow/openapi/models/WisprAgentRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/BodyAsrLlmAsrPost;", "bodyAsrLlmAsrPost", "asr", "(Lcom/wispr/flow/openapi/models/BodyAsrLlmAsrPost;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AsrAudioChunksRequest;", "asrAudioChunksRequest", "asrAudioChunks", "(Lcom/wispr/flow/openapi/models/AsrAudioChunksRequest;Lnv0;)Ljava/lang/Object;", "Ljava/util/UUID;", "turnId", "assistantMessageId", "Lcom/wispr/flow/openapi/models/WisprAgentTurnCancelResponse;", "cancelAgentTurn", "(Ljava/util/UUID;Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CheckSensibilityRequest;", "checkSensibilityRequest", "Lcom/wispr/flow/openapi/models/CheckSensibilityResponse;", "checkSensibility", "(Lcom/wispr/flow/openapi/models/CheckSensibilityRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ClassifyIntentRequest;", "classifyIntentRequest", "Lcom/wispr/flow/openapi/models/ClassifyIntentResponse;", "classifyIntent", "(Lcom/wispr/flow/openapi/models/ClassifyIntentRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CommandModeRequest;", "commandModeRequest", "commandMode", "(Lcom/wispr/flow/openapi/models/CommandModeRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CommandModeRouteRequest;", "commandModeRouteRequest", "commandModeRoute", "(Lcom/wispr/flow/openapi/models/CommandModeRouteRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CompletionRequest;", "completionRequest", "completion", "(Lcom/wispr/flow/openapi/models/CompletionRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/HistoryRowsRequest;", "historyRowsRequest", "Lcom/wispr/flow/openapi/models/FlowState2025Response;", "createFlowState2025", "(Lcom/wispr/flow/openapi/models/HistoryRowsRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/VoiceProfileRequest;", "voiceProfileRequest", "Lcom/wispr/flow/openapi/models/VoiceProfileResponse;", "createVoiceProfile", "(Lcom/wispr/flow/openapi/models/VoiceProfileRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/DetectFormalityRequest;", "detectFormalityRequest", "Lcom/wispr/flow/openapi/models/DetectFormalityResponse;", "detectFormality", "(Lcom/wispr/flow/openapi/models/DetectFormalityRequest;Lnv0;)Ljava/lang/Object;", CustomerIOPushNotificationHandler.BODY_KEY, "dictation", "(Ljava/lang/Object;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ExtractASRWordsRequest;", "extractASRWordsRequest", "extractAsrWords", "(Lcom/wispr/flow/openapi/models/ExtractASRWordsRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ExtractEditedWordsRequest;", "extractEditedWordsRequest", "Lcom/wispr/flow/openapi/models/ExtractEditedWordsResponse;", "extractEditedWords", "(Lcom/wispr/flow/openapi/models/ExtractEditedWordsRequest;Lnv0;)Ljava/lang/Object;", "fetchFlowState2025", "(Lnv0;)Ljava/lang/Object;", "fetchLatestVoiceProfile", "Lcom/wispr/flow/openapi/apis/LLMApi$WordCountMilestoneFetchVoiceProfile;", "wordCountMilestone", "fetchVoiceProfile", "(Lcom/wispr/flow/openapi/apis/LLMApi$WordCountMilestoneFetchVoiceProfile;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/BodyFlowApiLlmApiPost;", "bodyFlowApiLlmApiPost", "flowApi", "(Lcom/wispr/flow/openapi/models/BodyFlowApiLlmApiPost;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/FlowResponseRequest;", "flowResponseRequest", "flowResponse", "(Lcom/wispr/flow/openapi/models/FlowResponseRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/NonEnglishFormattingRequest;", "nonEnglishFormattingRequest", "formatNonEnglishEndpoint", "(Lcom/wispr/flow/openapi/models/NonEnglishFormattingRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/FormattingRequest;", "formattingRequest", "formatting", "(Lcom/wispr/flow/openapi/models/FormattingRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/InstructModeRequest;", "instructModeRequest", "Lcom/wispr/flow/openapi/models/InstructModeResponse;", "instructMode", "(Lcom/wispr/flow/openapi/models/InstructModeRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/OCRRequest;", "ocRRequest", "ocr", "(Lcom/wispr/flow/openapi/models/OCRRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/PolishTextRequest;", "polishTextRequest", "Lcom/wispr/flow/openapi/models/PolishTextResponse;", "polishText", "(Lcom/wispr/flow/openapi/models/PolishTextRequest;Lnv0;)Ljava/lang/Object;", "WordCountMilestoneFetchVoiceProfile", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface LLMApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/LLMApi$WordCountMilestoneFetchVoiceProfile;", "", "_2000", "_12000", "_37000", "_87000", "_162000", "_262000", "_362000", "_462000", "_562000", "_662000", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class WordCountMilestoneFetchVoiceProfile {

        @yu2(name = "12000")
        public static final WordCountMilestoneFetchVoiceProfile _12000;

        @yu2(name = "162000")
        public static final WordCountMilestoneFetchVoiceProfile _162000;

        @yu2(name = "2000")
        public static final WordCountMilestoneFetchVoiceProfile _2000;

        @yu2(name = "262000")
        public static final WordCountMilestoneFetchVoiceProfile _262000;

        @yu2(name = "362000")
        public static final WordCountMilestoneFetchVoiceProfile _362000;

        @yu2(name = "37000")
        public static final WordCountMilestoneFetchVoiceProfile _37000;

        @yu2(name = "462000")
        public static final WordCountMilestoneFetchVoiceProfile _462000;

        @yu2(name = "562000")
        public static final WordCountMilestoneFetchVoiceProfile _562000;

        @yu2(name = "662000")
        public static final WordCountMilestoneFetchVoiceProfile _662000;

        @yu2(name = "87000")
        public static final WordCountMilestoneFetchVoiceProfile _87000;

        /* renamed from: e */
        public static final /* synthetic */ WordCountMilestoneFetchVoiceProfile[] f13030e;

        /* renamed from: d */
        public final int f13031d;

        static {
            WordCountMilestoneFetchVoiceProfile wordCountMilestoneFetchVoiceProfile = new WordCountMilestoneFetchVoiceProfile("_2000", 0, ReviewNudgeRepository.FEEDBACK_MAX_LENGTH);
            _2000 = wordCountMilestoneFetchVoiceProfile;
            WordCountMilestoneFetchVoiceProfile wordCountMilestoneFetchVoiceProfile2 = new WordCountMilestoneFetchVoiceProfile("_12000", 1, 12000);
            _12000 = wordCountMilestoneFetchVoiceProfile2;
            WordCountMilestoneFetchVoiceProfile wordCountMilestoneFetchVoiceProfile3 = new WordCountMilestoneFetchVoiceProfile("_37000", 2, 37000);
            _37000 = wordCountMilestoneFetchVoiceProfile3;
            WordCountMilestoneFetchVoiceProfile wordCountMilestoneFetchVoiceProfile4 = new WordCountMilestoneFetchVoiceProfile("_87000", 3, 87000);
            _87000 = wordCountMilestoneFetchVoiceProfile4;
            WordCountMilestoneFetchVoiceProfile wordCountMilestoneFetchVoiceProfile5 = new WordCountMilestoneFetchVoiceProfile("_162000", 4, 162000);
            _162000 = wordCountMilestoneFetchVoiceProfile5;
            WordCountMilestoneFetchVoiceProfile wordCountMilestoneFetchVoiceProfile6 = new WordCountMilestoneFetchVoiceProfile("_262000", 5, 262000);
            _262000 = wordCountMilestoneFetchVoiceProfile6;
            WordCountMilestoneFetchVoiceProfile wordCountMilestoneFetchVoiceProfile7 = new WordCountMilestoneFetchVoiceProfile("_362000", 6, 362000);
            _362000 = wordCountMilestoneFetchVoiceProfile7;
            WordCountMilestoneFetchVoiceProfile wordCountMilestoneFetchVoiceProfile8 = new WordCountMilestoneFetchVoiceProfile("_462000", 7, 462000);
            _462000 = wordCountMilestoneFetchVoiceProfile8;
            WordCountMilestoneFetchVoiceProfile wordCountMilestoneFetchVoiceProfile9 = new WordCountMilestoneFetchVoiceProfile("_562000", 8, 562000);
            _562000 = wordCountMilestoneFetchVoiceProfile9;
            WordCountMilestoneFetchVoiceProfile wordCountMilestoneFetchVoiceProfile10 = new WordCountMilestoneFetchVoiceProfile("_662000", 9, 662000);
            _662000 = wordCountMilestoneFetchVoiceProfile10;
            WordCountMilestoneFetchVoiceProfile[] wordCountMilestoneFetchVoiceProfileArr = {wordCountMilestoneFetchVoiceProfile, wordCountMilestoneFetchVoiceProfile2, wordCountMilestoneFetchVoiceProfile3, wordCountMilestoneFetchVoiceProfile4, wordCountMilestoneFetchVoiceProfile5, wordCountMilestoneFetchVoiceProfile6, wordCountMilestoneFetchVoiceProfile7, wordCountMilestoneFetchVoiceProfile8, wordCountMilestoneFetchVoiceProfile9, wordCountMilestoneFetchVoiceProfile10};
            f13030e = wordCountMilestoneFetchVoiceProfileArr;
            AbstractC3261a.m14855a(wordCountMilestoneFetchVoiceProfileArr);
        }

        public WordCountMilestoneFetchVoiceProfile(String str, int i, int i2) {
            this.f13031d = i2;
        }

        public static WordCountMilestoneFetchVoiceProfile valueOf(String str) {
            return (WordCountMilestoneFetchVoiceProfile) Enum.valueOf(WordCountMilestoneFetchVoiceProfile.class, str);
        }

        public static WordCountMilestoneFetchVoiceProfile[] values() {
            return (WordCountMilestoneFetchVoiceProfile[]) f13030e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return String.valueOf(this.f13031d);
        }
    }

    static /* synthetic */ Object cancelAgentTurn$default(LLMApi lLMApi, UUID uuid, UUID uuid2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: cancelAgentTurn");
            return null;
        }
        if ((i & 2) != 0) {
            uuid2 = null;
        }
        return lLMApi.cancelAgentTurn(uuid, uuid2, nv0Var);
    }

    static /* synthetic */ Object fetchVoiceProfile$default(LLMApi lLMApi, WordCountMilestoneFetchVoiceProfile wordCountMilestoneFetchVoiceProfile, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: fetchVoiceProfile");
            return null;
        }
        if ((i & 1) != 0) {
            wordCountMilestoneFetchVoiceProfile = null;
        }
        return lLMApi.fetchVoiceProfile(wordCountMilestoneFetchVoiceProfile, nv0Var);
    }

    @xb2({"Content-Type: application/json"})
    @lc4("llm/agent_response")
    Object agentResponse(@s30 WisprAgentRequest wisprAgentRequest, nv0<? super n55<String>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/asr")
    Object asr(@s30 BodyAsrLlmAsrPost bodyAsrLlmAsrPost, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/asr_audio_chunks")
    Object asrAudioChunks(@s30 AsrAudioChunksRequest asrAudioChunksRequest, nv0<? super n55<Object>> nv0Var);

    @lc4("llm/agent_turns/{turn_id}/cancel")
    Object cancelAgentTurn(@kh4("turn_id") UUID uuid, @qx4("assistant_message_id") UUID uuid2, nv0<? super n55<WisprAgentTurnCancelResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/check_sensibility")
    Object checkSensibility(@s30 CheckSensibilityRequest checkSensibilityRequest, nv0<? super n55<CheckSensibilityResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/classify_intent")
    Object classifyIntent(@s30 ClassifyIntentRequest classifyIntentRequest, nv0<? super n55<ClassifyIntentResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/command_mode")
    Object commandMode(@s30 CommandModeRequest commandModeRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/command_mode_route")
    Object commandModeRoute(@s30 CommandModeRouteRequest commandModeRouteRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/completion")
    Object completion(@s30 CompletionRequest completionRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/flow_state_2025")
    Object createFlowState2025(@s30 HistoryRowsRequest historyRowsRequest, nv0<? super n55<FlowState2025Response>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/voice_profile")
    Object createVoiceProfile(@s30 VoiceProfileRequest voiceProfileRequest, nv0<? super n55<VoiceProfileResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/detect_formality")
    Object detectFormality(@s30 DetectFormalityRequest detectFormalityRequest, nv0<? super n55<DetectFormalityResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/dictation")
    Object dictation(@s30 Object obj, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/extract_asr_words")
    Object extractAsrWords(@s30 ExtractASRWordsRequest extractASRWordsRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/extract_edited_words")
    Object extractEditedWords(@s30 ExtractEditedWordsRequest extractEditedWordsRequest, nv0<? super n55<ExtractEditedWordsResponse>> nv0Var);

    @t62("llm/flow_state_2025")
    Object fetchFlowState2025(nv0<? super n55<FlowState2025Response>> nv0Var);

    @t62("llm/voice_profile/latest")
    Object fetchLatestVoiceProfile(nv0<? super n55<VoiceProfileResponse>> nv0Var);

    @t62("llm/voice_profile")
    Object fetchVoiceProfile(@qx4("word_count_milestone") WordCountMilestoneFetchVoiceProfile wordCountMilestoneFetchVoiceProfile, nv0<? super n55<VoiceProfileResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/api")
    Object flowApi(@s30 BodyFlowApiLlmApiPost bodyFlowApiLlmApiPost, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/chat")
    Object flowResponse(@s30 FlowResponseRequest flowResponseRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/format_non_english")
    Object formatNonEnglishEndpoint(@s30 NonEnglishFormattingRequest nonEnglishFormattingRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/formatting")
    Object formatting(@s30 FormattingRequest formattingRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/instruct_mode")
    Object instructMode(@s30 InstructModeRequest instructModeRequest, nv0<? super n55<InstructModeResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/ocr")
    Object ocr(@s30 OCRRequest oCRRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("llm/polish_text")
    Object polishText(@s30 PolishTextRequest polishTextRequest, nv0<? super n55<PolishTextResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/LearnedPreferencesApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.DisconnectResponse;
import com.wispr.flow.openapi.models.LearnedPreferenceSource;
import com.wispr.flow.openapi.models.LearnedPreferencesPromptResponse;
import com.wispr.flow.openapi.models.LearnedPreferencesResponse;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.t62;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\t\u0010\u0007J \u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\n\u0010\u0007J \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\f\u0010\u0007¨\u0006\rÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/LearnedPreferencesApi;", "", "Lcom/wispr/flow/openapi/models/LearnedPreferenceSource;", "source", "Ln55;", "Lcom/wispr/flow/openapi/models/DisconnectResponse;", "disconnectLearnedPreferences", "(Lcom/wispr/flow/openapi/models/LearnedPreferenceSource;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/LearnedPreferencesResponse;", "generateLearnedPreferences", "getLearnedPreferences", "Lcom/wispr/flow/openapi/models/LearnedPreferencesPromptResponse;", "getLearnedPreferencesPrompt", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface LearnedPreferencesApi {
    @yx0("api/v1/learned-preferences")
    Object disconnectLearnedPreferences(@qx4("source") LearnedPreferenceSource learnedPreferenceSource, nv0<? super n55<DisconnectResponse>> nv0Var);

    @lc4("api/v1/learned-preferences/generate")
    Object generateLearnedPreferences(@qx4("source") LearnedPreferenceSource learnedPreferenceSource, nv0<? super n55<LearnedPreferencesResponse>> nv0Var);

    @t62("api/v1/learned-preferences")
    Object getLearnedPreferences(@qx4("source") LearnedPreferenceSource learnedPreferenceSource, nv0<? super n55<LearnedPreferencesResponse>> nv0Var);

    @t62("api/v1/learned-preferences/prompt")
    Object getLearnedPreferencesPrompt(@qx4("source") LearnedPreferenceSource learnedPreferenceSource, nv0<? super n55<LearnedPreferencesPromptResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/LinkedInApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.LinkedInDisconnectResponse;
import com.wispr.flow.openapi.models.LinkedInStatusResponse;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.t62;
import p000.ts3;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J.\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H§@¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005H§@¢\u0006\u0004\b\f\u0010\n¨\u0006\rÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/LinkedInApi;", "", "", "source", "platform", "Ln55;", "linkedinConnect", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/LinkedInDisconnectResponse;", "linkedinDisconnect", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/LinkedInStatusResponse;", "linkedinStatus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface LinkedInApi {
    static /* synthetic */ Object linkedinConnect$default(LinkedInApi linkedInApi, String str, String str2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: linkedinConnect");
            return null;
        }
        if ((i & 1) != 0) {
            str = "unknown";
        }
        if ((i & 2) != 0) {
            str2 = "desktop";
        }
        return linkedInApi.linkedinConnect(str, str2, nv0Var);
    }

    @t62("api/v1/linkedin/connect")
    Object linkedinConnect(@qx4("source") String str, @qx4("platform") String str2, nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/linkedin/disconnect")
    Object linkedinDisconnect(nv0<? super n55<LinkedInDisconnectResponse>> nv0Var);

    @t62("api/v1/linkedin/status")
    Object linkedinStatus(nv0<? super n55<LinkedInStatusResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/MarketingApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.MicQuizEmailRequest;
import com.wispr.flow.openapi.models.MicQuizV2EmailRequest;
import com.wispr.flow.openapi.models.OnboardingWebhookRequest;
import kotlin.Metadata;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J.\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\b\u0010\u0007J*\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H§@¢\u0006\u0004\b\t\u0010\u0007J \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0001\u0010\u000b\u001a\u00020\nH§@¢\u0006\u0004\b\f\u0010\rJ \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u000eH§@¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MarketingApi;", "", "", "page", "subpage", "Ln55;", "marketingRedirectBase", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "marketingRedirectPage", "marketingRedirectPageSubpage", "Lcom/wispr/flow/openapi/models/OnboardingWebhookRequest;", "onboardingWebhookRequest", "onboardingWebhook", "(Lcom/wispr/flow/openapi/models/OnboardingWebhookRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MicQuizEmailRequest;", "micQuizEmailRequest", "sendMicQuizResultsEmail", "(Lcom/wispr/flow/openapi/models/MicQuizEmailRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MicQuizV2EmailRequest;", "micQuizV2EmailRequest", "sendMicQuizV2ResultsEmail", "(Lcom/wispr/flow/openapi/models/MicQuizV2EmailRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface MarketingApi {
    static /* synthetic */ Object marketingRedirectBase$default(MarketingApi marketingApi, String str, String str2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: marketingRedirectBase");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return marketingApi.marketingRedirectBase(str, str2, nv0Var);
    }

    static /* synthetic */ Object marketingRedirectPage$default(MarketingApi marketingApi, String str, String str2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: marketingRedirectPage");
            return null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return marketingApi.marketingRedirectPage(str, str2, nv0Var);
    }

    @t62("marketing/redirect/")
    Object marketingRedirectBase(@qx4("page") String str, @qx4("subpage") String str2, nv0<? super n55<String>> nv0Var);

    @t62("marketing/redirect/{page}")
    Object marketingRedirectPage(@kh4("page") String str, @qx4("subpage") String str2, nv0<? super n55<String>> nv0Var);

    @t62("marketing/redirect/{page}/{subpage}")
    Object marketingRedirectPageSubpage(@kh4("page") String str, @kh4("subpage") String str2, nv0<? super n55<String>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("marketing/onboarding-webhook")
    Object onboardingWebhook(@s30 OnboardingWebhookRequest onboardingWebhookRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("marketing/mic-quiz/email-results")
    Object sendMicQuizResultsEmail(@s30 MicQuizEmailRequest micQuizEmailRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("marketing/mic-quiz/email-results-v2")
    Object sendMicQuizV2ResultsEmail(@s30 MicQuizV2EmailRequest micQuizV2EmailRequest, nv0<? super n55<Object>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/MeetingImportApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.DisconnectResponse;
import com.wispr.flow.openapi.models.FirefliesCatalogResponse;
import com.wispr.flow.openapi.models.FirefliesConnectRequest;
import com.wispr.flow.openapi.models.FirefliesConnectionResponse;
import com.wispr.flow.openapi.models.InitiateConnectionResponse;
import com.wispr.flow.openapi.models.MeetingImportRunCreateRequest;
import com.wispr.flow.openapi.models.MeetingImportRunResponse;
import com.wispr.flow.openapi.models.ZoomCatalogResponse;
import com.wispr.flow.openapi.models.ZoomConnectionResponse;
import java.time.LocalDate;
import java.util.UUID;
import kotlin.Metadata;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\b\u0010\u0007J \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\r\u0010\fJ \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\b\b\u0001\u0010\u000f\u001a\u00020\u000eH§@¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004H§@¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004H§@¢\u0006\u0004\b\u0017\u0010\u0015J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004H§@¢\u0006\u0004\b\u0018\u0010\u0015J\"\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00042\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0019H§@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004H§@¢\u0006\u0004\b\u001e\u0010\u0015J \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u001f\u0010\u0007J\"\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00042\n\b\u0003\u0010!\u001a\u0004\u0018\u00010 H§@¢\u0006\u0004\b#\u0010$J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u0004H§@¢\u0006\u0004\b&\u0010\u0015J \u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b'\u0010\u0007¨\u0006(À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingImportApi;", "", "Ljava/util/UUID;", "runId", "Ln55;", "Lcom/wispr/flow/openapi/models/MeetingImportRunResponse;", "cancelFirefliesImportRun", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "cancelZoomImportRun", "Lcom/wispr/flow/openapi/models/MeetingImportRunCreateRequest;", "meetingImportRunCreateRequest", "confirmFirefliesImportRun", "(Lcom/wispr/flow/openapi/models/MeetingImportRunCreateRequest;Lnv0;)Ljava/lang/Object;", "confirmZoomImportRun", "Lcom/wispr/flow/openapi/models/FirefliesConnectRequest;", "firefliesConnectRequest", "Lcom/wispr/flow/openapi/models/FirefliesConnectionResponse;", "connectFirefliesAccount", "(Lcom/wispr/flow/openapi/models/FirefliesConnectRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/InitiateConnectionResponse;", "connectZoom", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/DisconnectResponse;", "disconnectFirefliesAccount", "disconnectZoomAccount", "", "skip", "Lcom/wispr/flow/openapi/models/FirefliesCatalogResponse;", "getFirefliesCatalog", "(Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "getFirefliesConnection", "getFirefliesImportRun", "Ljava/time/LocalDate;", "before", "Lcom/wispr/flow/openapi/models/ZoomCatalogResponse;", "getZoomCatalog", "(Ljava/time/LocalDate;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ZoomConnectionResponse;", "getZoomConnection", "getZoomImportRun", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface MeetingImportApi {
    static /* synthetic */ Object getFirefliesCatalog$default(MeetingImportApi meetingImportApi, Integer num, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getFirefliesCatalog");
            return null;
        }
        if ((i & 1) != 0) {
            num = 0;
        }
        return meetingImportApi.getFirefliesCatalog(num, nv0Var);
    }

    static /* synthetic */ Object getZoomCatalog$default(MeetingImportApi meetingImportApi, LocalDate localDate, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getZoomCatalog");
            return null;
        }
        if ((i & 1) != 0) {
            localDate = null;
        }
        return meetingImportApi.getZoomCatalog(localDate, nv0Var);
    }

    @lc4("api/v1/meeting-import/fireflies/runs/{run_id}/cancel")
    Object cancelFirefliesImportRun(@kh4("run_id") UUID uuid, nv0<? super n55<MeetingImportRunResponse>> nv0Var);

    @lc4("api/v1/meeting-import/zoom/runs/{run_id}/cancel")
    Object cancelZoomImportRun(@kh4("run_id") UUID uuid, nv0<? super n55<MeetingImportRunResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/meeting-import/fireflies/runs")
    Object confirmFirefliesImportRun(@s30 MeetingImportRunCreateRequest meetingImportRunCreateRequest, nv0<? super n55<MeetingImportRunResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/meeting-import/zoom/runs")
    Object confirmZoomImportRun(@s30 MeetingImportRunCreateRequest meetingImportRunCreateRequest, nv0<? super n55<MeetingImportRunResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/meeting-import/fireflies/connect")
    Object connectFirefliesAccount(@s30 FirefliesConnectRequest firefliesConnectRequest, nv0<? super n55<FirefliesConnectionResponse>> nv0Var);

    @lc4("api/v1/meeting-import/zoom/connect")
    Object connectZoom(nv0<? super n55<InitiateConnectionResponse>> nv0Var);

    @lc4("api/v1/meeting-import/fireflies/disconnect")
    Object disconnectFirefliesAccount(nv0<? super n55<DisconnectResponse>> nv0Var);

    @lc4("api/v1/meeting-import/zoom/disconnect")
    Object disconnectZoomAccount(nv0<? super n55<DisconnectResponse>> nv0Var);

    @t62("api/v1/meeting-import/fireflies/catalog")
    Object getFirefliesCatalog(@qx4("skip") Integer num, nv0<? super n55<FirefliesCatalogResponse>> nv0Var);

    @t62("api/v1/meeting-import/fireflies/connection")
    Object getFirefliesConnection(nv0<? super n55<FirefliesConnectionResponse>> nv0Var);

    @t62("api/v1/meeting-import/fireflies/runs/{run_id}")
    Object getFirefliesImportRun(@kh4("run_id") UUID uuid, nv0<? super n55<MeetingImportRunResponse>> nv0Var);

    @t62("api/v1/meeting-import/zoom/catalog")
    Object getZoomCatalog(@qx4("before") LocalDate localDate, nv0<? super n55<ZoomCatalogResponse>> nv0Var);

    @t62("api/v1/meeting-import/zoom/connection")
    Object getZoomConnection(nv0<? super n55<ZoomConnectionResponse>> nv0Var);

    @t62("api/v1/meeting-import/zoom/runs/{run_id}")
    Object getZoomImportRun(@kh4("run_id") UUID uuid, nv0<? super n55<MeetingImportRunResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/MeetingObservabilityApi.java =====
package com.wispr.flow.openapi.apis;

import com.appsflyer.AppsFlyerProperties;
import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.flow.openapi.models.MeetingSpeakerLabelMeetings;
import com.wispr.flow.openapi.models.ObservationCohorts;
import com.wispr.flow.openapi.models.ObservationGroupedTrend;
import com.wispr.flow.openapi.models.ObservationOverview;
import com.wispr.flow.openapi.models.SummaryChipCohorts;
import com.wispr.flow.openapi.models.SummaryChipGroupedTrend;
import com.wispr.flow.openapi.models.SummaryChipOverview;
import com.wispr.flow.openapi.models.SummaryChipSource;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import java.time.OffsetDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.C3958zu;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.t62;
import p000.ts3;
import p000.y13;
import p000.yu2;

@Metadata(m14735d1 = {"\u0000\u008c\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\bF\bf\u0018\u00002\u00020\u0001:ztuvwxyz{|}~\u007f\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001\u008a\u0001\u008b\u0001\u008c\u0001\u008d\u0001\u008e\u0001\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001\u0096\u0001\u0097\u0001\u0098\u0001\u0099\u0001\u009a\u0001\u009b\u0001\u009c\u0001\u009d\u0001\u009e\u0001\u009f\u0001 \u0001¡\u0001¢\u0001£\u0001¤\u0001¥\u0001¦\u0001§\u0001¨\u0001©\u0001ª\u0001«\u0001¬\u0001\u00ad\u0001®\u0001¯\u0001°\u0001±\u0001²\u0001³\u0001´\u0001µ\u0001¶\u0001JÄ\u0001\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00172\u0010\b\u0003\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001aH§@¢\u0006\u0004\b\u001e\u0010\u001fJÎ\u0001\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u001c2\b\b\u0001\u0010!\u001a\u00020 2\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\"2\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010#2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010$2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010%2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010&2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010'2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010(2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010)2\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010*2\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00172\u0010\b\u0003\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001aH§@¢\u0006\u0004\b,\u0010-Jô\u0001\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\u001c2\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010.2\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010/2\n\b\u0003\u0010\n\u001a\u0004\u0018\u0001002\n\b\u0003\u0010\f\u001a\u0004\u0018\u0001012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u0001022\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u0001032\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u0001042\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u0001052\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u0001062\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00172\u0010\b\u0003\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001a2\n\b\u0003\u00108\u001a\u0004\u0018\u0001072\n\b\u0003\u00109\u001a\u0004\u0018\u00010\u00172\n\b\u0003\u0010;\u001a\u0004\u0018\u00010:2\n\b\u0003\u0010=\u001a\u0004\u0018\u00010<H§@¢\u0006\u0004\b?\u0010@JÔ\u0001\u0010K\u001a\b\u0012\u0004\u0012\u00020J0\u001c2\u000e\b\u0001\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a2\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010A2\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010B2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010C2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010D2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010E2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010F2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010G2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010H2\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010I2\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00172\u0010\b\u0003\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001aH§@¢\u0006\u0004\bK\u0010LJÚ\u0001\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0\u001c2\b\b\u0001\u0010!\u001a\u00020M2\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010N2\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010O2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010P2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010Q2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010R2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010S2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010T2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010U2\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010V2\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00172\u0010\b\u0003\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001a2\n\b\u0003\u0010X\u001a\u0004\u0018\u00010WH§@¢\u0006\u0004\bZ\u0010[JÐ\u0001\u0010f\u001a\b\u0012\u0004\u0012\u00020e0\u001c2\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\\2\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010]2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010^2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010_2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010`2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010a2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010b2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010c2\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010d2\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00172\u0010\b\u0003\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001a2\n\b\u0003\u0010X\u001a\u0004\u0018\u00010WH§@¢\u0006\u0004\bf\u0010gJà\u0001\u0010r\u001a\b\u0012\u0004\u0012\u00020q0\u001c2\u000e\b\u0001\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a2\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010h2\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010i2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010j2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010k2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010l2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010m2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010n2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010o2\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010p2\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00172\u0010\b\u0003\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001a2\n\b\u0003\u0010X\u001a\u0004\u0018\u00010WH§@¢\u0006\u0004\br\u0010s¨\u0006·\u0001À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi;", "", "Ljava/time/OffsetDateTime;", "startAt", "endAt", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetMeetingObservability;", "platform", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetMeetingObservability;", "os", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetMeetingObservability;", "client", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetMeetingObservability;", "calendarEvent", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetMeetingObservability;", "participantSource", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetMeetingObservability;", "participantBucket", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetMeetingObservability;", "userMeetingBucket", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetMeetingObservability;", "axBucket", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetMeetingObservability;", "recordingLengthBucket", "", "backendVersion", DeviceDimensionProvider.KEY_APP_VERSION, "", "negate", "Ln55;", "Lcom/wispr/flow/openapi/models/ObservationOverview;", "getMeetingObservability", "(Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetMeetingObservability;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetMeetingObservability;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetMeetingObservability;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetMeetingObservability;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetMeetingObservability;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetMeetingObservability;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetMeetingObservability;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetMeetingObservability;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetMeetingObservability;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$GroupByGetMeetingObservabilityCohorts;", "groupBy", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetMeetingObservabilityCohorts;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetMeetingObservabilityCohorts;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetMeetingObservabilityCohorts;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetMeetingObservabilityCohorts;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetMeetingObservabilityCohorts;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetMeetingObservabilityCohorts;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetMeetingObservabilityCohorts;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetMeetingObservabilityCohorts;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetMeetingObservabilityCohorts;", "Lcom/wispr/flow/openapi/models/ObservationCohorts;", "getMeetingObservabilityCohorts", "(Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$GroupByGetMeetingObservabilityCohorts;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetMeetingObservabilityCohorts;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetMeetingObservabilityCohorts;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetMeetingObservabilityCohorts;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetMeetingObservabilityCohorts;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetMeetingObservabilityCohorts;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetMeetingObservabilityCohorts;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetMeetingObservabilityCohorts;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetMeetingObservabilityCohorts;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetMeetingObservabilityCohorts;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetMeetingObservabilityMeetings;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetMeetingObservabilityMeetings;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetMeetingObservabilityMeetings;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetMeetingObservabilityMeetings;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetMeetingObservabilityMeetings;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetMeetingObservabilityMeetings;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetMeetingObservabilityMeetings;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetMeetingObservabilityMeetings;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetMeetingObservabilityMeetings;", "", "limit", "cursor", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$LabelSourceGetMeetingObservabilityMeetings;", "labelSource", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$LabelRuleGetMeetingObservabilityMeetings;", "labelRule", "Lcom/wispr/flow/openapi/models/MeetingSpeakerLabelMeetings;", "getMeetingObservabilityMeetings", "(Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetMeetingObservabilityMeetings;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetMeetingObservabilityMeetings;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetMeetingObservabilityMeetings;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetMeetingObservabilityMeetings;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetMeetingObservabilityMeetings;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetMeetingObservabilityMeetings;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetMeetingObservabilityMeetings;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetMeetingObservabilityMeetings;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetMeetingObservabilityMeetings;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$LabelSourceGetMeetingObservabilityMeetings;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$LabelRuleGetMeetingObservabilityMeetings;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetMeetingObservabilityTrend;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetMeetingObservabilityTrend;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetMeetingObservabilityTrend;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetMeetingObservabilityTrend;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetMeetingObservabilityTrend;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetMeetingObservabilityTrend;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetMeetingObservabilityTrend;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetMeetingObservabilityTrend;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetMeetingObservabilityTrend;", "Lcom/wispr/flow/openapi/models/ObservationGroupedTrend;", "getMeetingObservabilityTrend", "(Ljava/util/List;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetMeetingObservabilityTrend;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetMeetingObservabilityTrend;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetMeetingObservabilityTrend;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetMeetingObservabilityTrend;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetMeetingObservabilityTrend;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetMeetingObservabilityTrend;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetMeetingObservabilityTrend;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetMeetingObservabilityTrend;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetMeetingObservabilityTrend;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$GroupByGetSummaryChipCohorts;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetSummaryChipCohorts;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetSummaryChipCohorts;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetSummaryChipCohorts;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetSummaryChipCohorts;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetSummaryChipCohorts;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetSummaryChipCohorts;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetSummaryChipCohorts;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetSummaryChipCohorts;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetSummaryChipCohorts;", "Lcom/wispr/flow/openapi/models/SummaryChipSource;", "source", "Lcom/wispr/flow/openapi/models/SummaryChipCohorts;", "getSummaryChipCohorts", "(Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$GroupByGetSummaryChipCohorts;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetSummaryChipCohorts;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetSummaryChipCohorts;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetSummaryChipCohorts;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetSummaryChipCohorts;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetSummaryChipCohorts;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetSummaryChipCohorts;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetSummaryChipCohorts;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetSummaryChipCohorts;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetSummaryChipCohorts;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/wispr/flow/openapi/models/SummaryChipSource;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetSummaryChipObservability;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetSummaryChipObservability;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetSummaryChipObservability;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetSummaryChipObservability;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetSummaryChipObservability;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetSummaryChipObservability;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetSummaryChipObservability;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetSummaryChipObservability;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetSummaryChipObservability;", "Lcom/wispr/flow/openapi/models/SummaryChipOverview;", "getSummaryChipObservability", "(Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetSummaryChipObservability;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetSummaryChipObservability;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetSummaryChipObservability;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetSummaryChipObservability;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetSummaryChipObservability;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetSummaryChipObservability;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetSummaryChipObservability;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetSummaryChipObservability;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetSummaryChipObservability;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/wispr/flow/openapi/models/SummaryChipSource;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetSummaryChipTrend;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetSummaryChipTrend;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetSummaryChipTrend;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetSummaryChipTrend;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetSummaryChipTrend;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetSummaryChipTrend;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetSummaryChipTrend;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetSummaryChipTrend;", "Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetSummaryChipTrend;", "Lcom/wispr/flow/openapi/models/SummaryChipGroupedTrend;", "getSummaryChipTrend", "(Ljava/util/List;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetSummaryChipTrend;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetSummaryChipTrend;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetSummaryChipTrend;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetSummaryChipTrend;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetSummaryChipTrend;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetSummaryChipTrend;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetSummaryChipTrend;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetSummaryChipTrend;Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetSummaryChipTrend;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/wispr/flow/openapi/models/SummaryChipSource;Lnv0;)Ljava/lang/Object;", "PlatformGetMeetingObservability", "OsGetMeetingObservability", "ClientGetMeetingObservability", "CalendarEventGetMeetingObservability", "ParticipantSourceGetMeetingObservability", "ParticipantBucketGetMeetingObservability", "UserMeetingBucketGetMeetingObservability", "AxBucketGetMeetingObservability", "RecordingLengthBucketGetMeetingObservability", "GroupByGetMeetingObservabilityCohorts", "PlatformGetMeetingObservabilityCohorts", "OsGetMeetingObservabilityCohorts", "ClientGetMeetingObservabilityCohorts", "CalendarEventGetMeetingObservabilityCohorts", "ParticipantSourceGetMeetingObservabilityCohorts", "ParticipantBucketGetMeetingObservabilityCohorts", "UserMeetingBucketGetMeetingObservabilityCohorts", "AxBucketGetMeetingObservabilityCohorts", "RecordingLengthBucketGetMeetingObservabilityCohorts", "PlatformGetMeetingObservabilityMeetings", "OsGetMeetingObservabilityMeetings", "ClientGetMeetingObservabilityMeetings", "CalendarEventGetMeetingObservabilityMeetings", "ParticipantSourceGetMeetingObservabilityMeetings", "ParticipantBucketGetMeetingObservabilityMeetings", "UserMeetingBucketGetMeetingObservabilityMeetings", "AxBucketGetMeetingObservabilityMeetings", "RecordingLengthBucketGetMeetingObservabilityMeetings", "LabelSourceGetMeetingObservabilityMeetings", "LabelRuleGetMeetingObservabilityMeetings", "PlatformGetMeetingObservabilityTrend", "OsGetMeetingObservabilityTrend", "ClientGetMeetingObservabilityTrend", "CalendarEventGetMeetingObservabilityTrend", "ParticipantSourceGetMeetingObservabilityTrend", "ParticipantBucketGetMeetingObservabilityTrend", "UserMeetingBucketGetMeetingObservabilityTrend", "AxBucketGetMeetingObservabilityTrend", "RecordingLengthBucketGetMeetingObservabilityTrend", "GroupByGetSummaryChipCohorts", "PlatformGetSummaryChipCohorts", "OsGetSummaryChipCohorts", "ClientGetSummaryChipCohorts", "CalendarEventGetSummaryChipCohorts", "ParticipantSourceGetSummaryChipCohorts", "ParticipantBucketGetSummaryChipCohorts", "UserMeetingBucketGetSummaryChipCohorts", "AxBucketGetSummaryChipCohorts", "RecordingLengthBucketGetSummaryChipCohorts", "PlatformGetSummaryChipObservability", "OsGetSummaryChipObservability", "ClientGetSummaryChipObservability", "CalendarEventGetSummaryChipObservability", "ParticipantSourceGetSummaryChipObservability", "ParticipantBucketGetSummaryChipObservability", "UserMeetingBucketGetSummaryChipObservability", "AxBucketGetSummaryChipObservability", "RecordingLengthBucketGetSummaryChipObservability", "PlatformGetSummaryChipTrend", "OsGetSummaryChipTrend", "ClientGetSummaryChipTrend", "CalendarEventGetSummaryChipTrend", "ParticipantSourceGetSummaryChipTrend", "ParticipantBucketGetSummaryChipTrend", "UserMeetingBucketGetSummaryChipTrend", "AxBucketGetSummaryChipTrend", "RecordingLengthBucketGetSummaryChipTrend", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface MeetingObservabilityApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetMeetingObservability;", "", "Unknown", "NotApplicable", "_0", "_0Minus25", "_25Minus50", "_50Minus75", "_75Minus100", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class AxBucketGetMeetingObservability {

        @yu2(name = "not_applicable")
        public static final AxBucketGetMeetingObservability NotApplicable;

        @yu2(name = "unknown")
        public static final AxBucketGetMeetingObservability Unknown;

        /* renamed from: _0 */
        @yu2(name = "0")
        public static final AxBucketGetMeetingObservability f13032_0;

        @yu2(name = "0-25")
        public static final AxBucketGetMeetingObservability _0Minus25;

        @yu2(name = "25-50")
        public static final AxBucketGetMeetingObservability _25Minus50;

        @yu2(name = "50-75")
        public static final AxBucketGetMeetingObservability _50Minus75;

        @yu2(name = "75-100")
        public static final AxBucketGetMeetingObservability _75Minus100;

        /* renamed from: e */
        public static final /* synthetic */ AxBucketGetMeetingObservability[] f13033e;

        /* renamed from: d */
        public final String f13034d;

        static {
            AxBucketGetMeetingObservability axBucketGetMeetingObservability = new AxBucketGetMeetingObservability("Unknown", 0, "unknown");
            Unknown = axBucketGetMeetingObservability;
            AxBucketGetMeetingObservability axBucketGetMeetingObservability2 = new AxBucketGetMeetingObservability("NotApplicable", 1, "not_applicable");
            NotApplicable = axBucketGetMeetingObservability2;
            AxBucketGetMeetingObservability axBucketGetMeetingObservability3 = new AxBucketGetMeetingObservability("_0", 2, "0");
            f13032_0 = axBucketGetMeetingObservability3;
            AxBucketGetMeetingObservability axBucketGetMeetingObservability4 = new AxBucketGetMeetingObservability("_0Minus25", 3, "0-25");
            _0Minus25 = axBucketGetMeetingObservability4;
            AxBucketGetMeetingObservability axBucketGetMeetingObservability5 = new AxBucketGetMeetingObservability("_25Minus50", 4, "25-50");
            _25Minus50 = axBucketGetMeetingObservability5;
            AxBucketGetMeetingObservability axBucketGetMeetingObservability6 = new AxBucketGetMeetingObservability("_50Minus75", 5, "50-75");
            _50Minus75 = axBucketGetMeetingObservability6;
            AxBucketGetMeetingObservability axBucketGetMeetingObservability7 = new AxBucketGetMeetingObservability("_75Minus100", 6, "75-100");
            _75Minus100 = axBucketGetMeetingObservability7;
            AxBucketGetMeetingObservability[] axBucketGetMeetingObservabilityArr = {axBucketGetMeetingObservability, axBucketGetMeetingObservability2, axBucketGetMeetingObservability3, axBucketGetMeetingObservability4, axBucketGetMeetingObservability5, axBucketGetMeetingObservability6, axBucketGetMeetingObservability7};
            f13033e = axBucketGetMeetingObservabilityArr;
            AbstractC3261a.m14855a(axBucketGetMeetingObservabilityArr);
        }

        public AxBucketGetMeetingObservability(String str, int i, String str2) {
            this.f13034d = str2;
        }

        public static AxBucketGetMeetingObservability valueOf(String str) {
            return (AxBucketGetMeetingObservability) Enum.valueOf(AxBucketGetMeetingObservability.class, str);
        }

        public static AxBucketGetMeetingObservability[] values() {
            return (AxBucketGetMeetingObservability[]) f13033e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13034d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetMeetingObservabilityCohorts;", "", "Unknown", "NotApplicable", "_0", "_0Minus25", "_25Minus50", "_50Minus75", "_75Minus100", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class AxBucketGetMeetingObservabilityCohorts {

        @yu2(name = "not_applicable")
        public static final AxBucketGetMeetingObservabilityCohorts NotApplicable;

        @yu2(name = "unknown")
        public static final AxBucketGetMeetingObservabilityCohorts Unknown;

        /* renamed from: _0 */
        @yu2(name = "0")
        public static final AxBucketGetMeetingObservabilityCohorts f13035_0;

        @yu2(name = "0-25")
        public static final AxBucketGetMeetingObservabilityCohorts _0Minus25;

        @yu2(name = "25-50")
        public static final AxBucketGetMeetingObservabilityCohorts _25Minus50;

        @yu2(name = "50-75")
        public static final AxBucketGetMeetingObservabilityCohorts _50Minus75;

        @yu2(name = "75-100")
        public static final AxBucketGetMeetingObservabilityCohorts _75Minus100;

        /* renamed from: e */
        public static final /* synthetic */ AxBucketGetMeetingObservabilityCohorts[] f13036e;

        /* renamed from: d */
        public final String f13037d;

        static {
            AxBucketGetMeetingObservabilityCohorts axBucketGetMeetingObservabilityCohorts = new AxBucketGetMeetingObservabilityCohorts("Unknown", 0, "unknown");
            Unknown = axBucketGetMeetingObservabilityCohorts;
            AxBucketGetMeetingObservabilityCohorts axBucketGetMeetingObservabilityCohorts2 = new AxBucketGetMeetingObservabilityCohorts("NotApplicable", 1, "not_applicable");
            NotApplicable = axBucketGetMeetingObservabilityCohorts2;
            AxBucketGetMeetingObservabilityCohorts axBucketGetMeetingObservabilityCohorts3 = new AxBucketGetMeetingObservabilityCohorts("_0", 2, "0");
            f13035_0 = axBucketGetMeetingObservabilityCohorts3;
            AxBucketGetMeetingObservabilityCohorts axBucketGetMeetingObservabilityCohorts4 = new AxBucketGetMeetingObservabilityCohorts("_0Minus25", 3, "0-25");
            _0Minus25 = axBucketGetMeetingObservabilityCohorts4;
            AxBucketGetMeetingObservabilityCohorts axBucketGetMeetingObservabilityCohorts5 = new AxBucketGetMeetingObservabilityCohorts("_25Minus50", 4, "25-50");
            _25Minus50 = axBucketGetMeetingObservabilityCohorts5;
            AxBucketGetMeetingObservabilityCohorts axBucketGetMeetingObservabilityCohorts6 = new AxBucketGetMeetingObservabilityCohorts("_50Minus75", 5, "50-75");
            _50Minus75 = axBucketGetMeetingObservabilityCohorts6;
            AxBucketGetMeetingObservabilityCohorts axBucketGetMeetingObservabilityCohorts7 = new AxBucketGetMeetingObservabilityCohorts("_75Minus100", 6, "75-100");
            _75Minus100 = axBucketGetMeetingObservabilityCohorts7;
            AxBucketGetMeetingObservabilityCohorts[] axBucketGetMeetingObservabilityCohortsArr = {axBucketGetMeetingObservabilityCohorts, axBucketGetMeetingObservabilityCohorts2, axBucketGetMeetingObservabilityCohorts3, axBucketGetMeetingObservabilityCohorts4, axBucketGetMeetingObservabilityCohorts5, axBucketGetMeetingObservabilityCohorts6, axBucketGetMeetingObservabilityCohorts7};
            f13036e = axBucketGetMeetingObservabilityCohortsArr;
            AbstractC3261a.m14855a(axBucketGetMeetingObservabilityCohortsArr);
        }

        public AxBucketGetMeetingObservabilityCohorts(String str, int i, String str2) {
            this.f13037d = str2;
        }

        public static AxBucketGetMeetingObservabilityCohorts valueOf(String str) {
            return (AxBucketGetMeetingObservabilityCohorts) Enum.valueOf(AxBucketGetMeetingObservabilityCohorts.class, str);
        }

        public static AxBucketGetMeetingObservabilityCohorts[] values() {
            return (AxBucketGetMeetingObservabilityCohorts[]) f13036e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13037d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetMeetingObservabilityMeetings;", "", "Unknown", "NotApplicable", "_0", "_0Minus25", "_25Minus50", "_50Minus75", "_75Minus100", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class AxBucketGetMeetingObservabilityMeetings {

        @yu2(name = "not_applicable")
        public static final AxBucketGetMeetingObservabilityMeetings NotApplicable;

        @yu2(name = "unknown")
        public static final AxBucketGetMeetingObservabilityMeetings Unknown;

        /* renamed from: _0 */
        @yu2(name = "0")
        public static final AxBucketGetMeetingObservabilityMeetings f13038_0;

        @yu2(name = "0-25")
        public static final AxBucketGetMeetingObservabilityMeetings _0Minus25;

        @yu2(name = "25-50")
        public static final AxBucketGetMeetingObservabilityMeetings _25Minus50;

        @yu2(name = "50-75")
        public static final AxBucketGetMeetingObservabilityMeetings _50Minus75;

        @yu2(name = "75-100")
        public static final AxBucketGetMeetingObservabilityMeetings _75Minus100;

        /* renamed from: e */
        public static final /* synthetic */ AxBucketGetMeetingObservabilityMeetings[] f13039e;

        /* renamed from: d */
        public final String f13040d;

        static {
            AxBucketGetMeetingObservabilityMeetings axBucketGetMeetingObservabilityMeetings = new AxBucketGetMeetingObservabilityMeetings("Unknown", 0, "unknown");
            Unknown = axBucketGetMeetingObservabilityMeetings;
            AxBucketGetMeetingObservabilityMeetings axBucketGetMeetingObservabilityMeetings2 = new AxBucketGetMeetingObservabilityMeetings("NotApplicable", 1, "not_applicable");
            NotApplicable = axBucketGetMeetingObservabilityMeetings2;
            AxBucketGetMeetingObservabilityMeetings axBucketGetMeetingObservabilityMeetings3 = new AxBucketGetMeetingObservabilityMeetings("_0", 2, "0");
            f13038_0 = axBucketGetMeetingObservabilityMeetings3;
            AxBucketGetMeetingObservabilityMeetings axBucketGetMeetingObservabilityMeetings4 = new AxBucketGetMeetingObservabilityMeetings("_0Minus25", 3, "0-25");
            _0Minus25 = axBucketGetMeetingObservabilityMeetings4;
            AxBucketGetMeetingObservabilityMeetings axBucketGetMeetingObservabilityMeetings5 = new AxBucketGetMeetingObservabilityMeetings("_25Minus50", 4, "25-50");
            _25Minus50 = axBucketGetMeetingObservabilityMeetings5;
            AxBucketGetMeetingObservabilityMeetings axBucketGetMeetingObservabilityMeetings6 = new AxBucketGetMeetingObservabilityMeetings("_50Minus75", 5, "50-75");
            _50Minus75 = axBucketGetMeetingObservabilityMeetings6;
            AxBucketGetMeetingObservabilityMeetings axBucketGetMeetingObservabilityMeetings7 = new AxBucketGetMeetingObservabilityMeetings("_75Minus100", 6, "75-100");
            _75Minus100 = axBucketGetMeetingObservabilityMeetings7;
            AxBucketGetMeetingObservabilityMeetings[] axBucketGetMeetingObservabilityMeetingsArr = {axBucketGetMeetingObservabilityMeetings, axBucketGetMeetingObservabilityMeetings2, axBucketGetMeetingObservabilityMeetings3, axBucketGetMeetingObservabilityMeetings4, axBucketGetMeetingObservabilityMeetings5, axBucketGetMeetingObservabilityMeetings6, axBucketGetMeetingObservabilityMeetings7};
            f13039e = axBucketGetMeetingObservabilityMeetingsArr;
            AbstractC3261a.m14855a(axBucketGetMeetingObservabilityMeetingsArr);
        }

        public AxBucketGetMeetingObservabilityMeetings(String str, int i, String str2) {
            this.f13040d = str2;
        }

        public static AxBucketGetMeetingObservabilityMeetings valueOf(String str) {
            return (AxBucketGetMeetingObservabilityMeetings) Enum.valueOf(AxBucketGetMeetingObservabilityMeetings.class, str);
        }

        public static AxBucketGetMeetingObservabilityMeetings[] values() {
            return (AxBucketGetMeetingObservabilityMeetings[]) f13039e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13040d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetMeetingObservabilityTrend;", "", "Unknown", "NotApplicable", "_0", "_0Minus25", "_25Minus50", "_50Minus75", "_75Minus100", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class AxBucketGetMeetingObservabilityTrend {

        @yu2(name = "not_applicable")
        public static final AxBucketGetMeetingObservabilityTrend NotApplicable;

        @yu2(name = "unknown")
        public static final AxBucketGetMeetingObservabilityTrend Unknown;

        /* renamed from: _0 */
        @yu2(name = "0")
        public static final AxBucketGetMeetingObservabilityTrend f13041_0;

        @yu2(name = "0-25")
        public static final AxBucketGetMeetingObservabilityTrend _0Minus25;

        @yu2(name = "25-50")
        public static final AxBucketGetMeetingObservabilityTrend _25Minus50;

        @yu2(name = "50-75")
        public static final AxBucketGetMeetingObservabilityTrend _50Minus75;

        @yu2(name = "75-100")
        public static final AxBucketGetMeetingObservabilityTrend _75Minus100;

        /* renamed from: e */
        public static final /* synthetic */ AxBucketGetMeetingObservabilityTrend[] f13042e;

        /* renamed from: d */
        public final String f13043d;

        static {
            AxBucketGetMeetingObservabilityTrend axBucketGetMeetingObservabilityTrend = new AxBucketGetMeetingObservabilityTrend("Unknown", 0, "unknown");
            Unknown = axBucketGetMeetingObservabilityTrend;
            AxBucketGetMeetingObservabilityTrend axBucketGetMeetingObservabilityTrend2 = new AxBucketGetMeetingObservabilityTrend("NotApplicable", 1, "not_applicable");
            NotApplicable = axBucketGetMeetingObservabilityTrend2;
            AxBucketGetMeetingObservabilityTrend axBucketGetMeetingObservabilityTrend3 = new AxBucketGetMeetingObservabilityTrend("_0", 2, "0");
            f13041_0 = axBucketGetMeetingObservabilityTrend3;
            AxBucketGetMeetingObservabilityTrend axBucketGetMeetingObservabilityTrend4 = new AxBucketGetMeetingObservabilityTrend("_0Minus25", 3, "0-25");
            _0Minus25 = axBucketGetMeetingObservabilityTrend4;
            AxBucketGetMeetingObservabilityTrend axBucketGetMeetingObservabilityTrend5 = new AxBucketGetMeetingObservabilityTrend("_25Minus50", 4, "25-50");
            _25Minus50 = axBucketGetMeetingObservabilityTrend5;
            AxBucketGetMeetingObservabilityTrend axBucketGetMeetingObservabilityTrend6 = new AxBucketGetMeetingObservabilityTrend("_50Minus75", 5, "50-75");
            _50Minus75 = axBucketGetMeetingObservabilityTrend6;
            AxBucketGetMeetingObservabilityTrend axBucketGetMeetingObservabilityTrend7 = new AxBucketGetMeetingObservabilityTrend("_75Minus100", 6, "75-100");
            _75Minus100 = axBucketGetMeetingObservabilityTrend7;
            AxBucketGetMeetingObservabilityTrend[] axBucketGetMeetingObservabilityTrendArr = {axBucketGetMeetingObservabilityTrend, axBucketGetMeetingObservabilityTrend2, axBucketGetMeetingObservabilityTrend3, axBucketGetMeetingObservabilityTrend4, axBucketGetMeetingObservabilityTrend5, axBucketGetMeetingObservabilityTrend6, axBucketGetMeetingObservabilityTrend7};
            f13042e = axBucketGetMeetingObservabilityTrendArr;
            AbstractC3261a.m14855a(axBucketGetMeetingObservabilityTrendArr);
        }

        public AxBucketGetMeetingObservabilityTrend(String str, int i, String str2) {
            this.f13043d = str2;
        }

        public static AxBucketGetMeetingObservabilityTrend valueOf(String str) {
            return (AxBucketGetMeetingObservabilityTrend) Enum.valueOf(AxBucketGetMeetingObservabilityTrend.class, str);
        }

        public static AxBucketGetMeetingObservabilityTrend[] values() {
            return (AxBucketGetMeetingObservabilityTrend[]) f13042e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13043d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetSummaryChipCohorts;", "", "Unknown", "NotApplicable", "_0", "_0Minus25", "_25Minus50", "_50Minus75", "_75Minus100", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class AxBucketGetSummaryChipCohorts {

        @yu2(name = "not_applicable")
        public static final AxBucketGetSummaryChipCohorts NotApplicable;

        @yu2(name = "unknown")
        public static final AxBucketGetSummaryChipCohorts Unknown;

        /* renamed from: _0 */
        @yu2(name = "0")
        public static final AxBucketGetSummaryChipCohorts f13044_0;

        @yu2(name = "0-25")
        public static final AxBucketGetSummaryChipCohorts _0Minus25;

        @yu2(name = "25-50")
        public static final AxBucketGetSummaryChipCohorts _25Minus50;

        @yu2(name = "50-75")
        public static final AxBucketGetSummaryChipCohorts _50Minus75;

        @yu2(name = "75-100")
        public static final AxBucketGetSummaryChipCohorts _75Minus100;

        /* renamed from: e */
        public static final /* synthetic */ AxBucketGetSummaryChipCohorts[] f13045e;

        /* renamed from: d */
        public final String f13046d;

        static {
            AxBucketGetSummaryChipCohorts axBucketGetSummaryChipCohorts = new AxBucketGetSummaryChipCohorts("Unknown", 0, "unknown");
            Unknown = axBucketGetSummaryChipCohorts;
            AxBucketGetSummaryChipCohorts axBucketGetSummaryChipCohorts2 = new AxBucketGetSummaryChipCohorts("NotApplicable", 1, "not_applicable");
            NotApplicable = axBucketGetSummaryChipCohorts2;
            AxBucketGetSummaryChipCohorts axBucketGetSummaryChipCohorts3 = new AxBucketGetSummaryChipCohorts("_0", 2, "0");
            f13044_0 = axBucketGetSummaryChipCohorts3;
            AxBucketGetSummaryChipCohorts axBucketGetSummaryChipCohorts4 = new AxBucketGetSummaryChipCohorts("_0Minus25", 3, "0-25");
            _0Minus25 = axBucketGetSummaryChipCohorts4;
            AxBucketGetSummaryChipCohorts axBucketGetSummaryChipCohorts5 = new AxBucketGetSummaryChipCohorts("_25Minus50", 4, "25-50");
            _25Minus50 = axBucketGetSummaryChipCohorts5;
            AxBucketGetSummaryChipCohorts axBucketGetSummaryChipCohorts6 = new AxBucketGetSummaryChipCohorts("_50Minus75", 5, "50-75");
            _50Minus75 = axBucketGetSummaryChipCohorts6;
            AxBucketGetSummaryChipCohorts axBucketGetSummaryChipCohorts7 = new AxBucketGetSummaryChipCohorts("_75Minus100", 6, "75-100");
            _75Minus100 = axBucketGetSummaryChipCohorts7;
            AxBucketGetSummaryChipCohorts[] axBucketGetSummaryChipCohortsArr = {axBucketGetSummaryChipCohorts, axBucketGetSummaryChipCohorts2, axBucketGetSummaryChipCohorts3, axBucketGetSummaryChipCohorts4, axBucketGetSummaryChipCohorts5, axBucketGetSummaryChipCohorts6, axBucketGetSummaryChipCohorts7};
            f13045e = axBucketGetSummaryChipCohortsArr;
            AbstractC3261a.m14855a(axBucketGetSummaryChipCohortsArr);
        }

        public AxBucketGetSummaryChipCohorts(String str, int i, String str2) {
            this.f13046d = str2;
        }

        public static AxBucketGetSummaryChipCohorts valueOf(String str) {
            return (AxBucketGetSummaryChipCohorts) Enum.valueOf(AxBucketGetSummaryChipCohorts.class, str);
        }

        public static AxBucketGetSummaryChipCohorts[] values() {
            return (AxBucketGetSummaryChipCohorts[]) f13045e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13046d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetSummaryChipObservability;", "", "Unknown", "NotApplicable", "_0", "_0Minus25", "_25Minus50", "_50Minus75", "_75Minus100", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class AxBucketGetSummaryChipObservability {

        @yu2(name = "not_applicable")
        public static final AxBucketGetSummaryChipObservability NotApplicable;

        @yu2(name = "unknown")
        public static final AxBucketGetSummaryChipObservability Unknown;

        /* renamed from: _0 */
        @yu2(name = "0")
        public static final AxBucketGetSummaryChipObservability f13047_0;

        @yu2(name = "0-25")
        public static final AxBucketGetSummaryChipObservability _0Minus25;

        @yu2(name = "25-50")
        public static final AxBucketGetSummaryChipObservability _25Minus50;

        @yu2(name = "50-75")
        public static final AxBucketGetSummaryChipObservability _50Minus75;

        @yu2(name = "75-100")
        public static final AxBucketGetSummaryChipObservability _75Minus100;

        /* renamed from: e */
        public static final /* synthetic */ AxBucketGetSummaryChipObservability[] f13048e;

        /* renamed from: d */
        public final String f13049d;

        static {
            AxBucketGetSummaryChipObservability axBucketGetSummaryChipObservability = new AxBucketGetSummaryChipObservability("Unknown", 0, "unknown");
            Unknown = axBucketGetSummaryChipObservability;
            AxBucketGetSummaryChipObservability axBucketGetSummaryChipObservability2 = new AxBucketGetSummaryChipObservability("NotApplicable", 1, "not_applicable");
            NotApplicable = axBucketGetSummaryChipObservability2;
            AxBucketGetSummaryChipObservability axBucketGetSummaryChipObservability3 = new AxBucketGetSummaryChipObservability("_0", 2, "0");
            f13047_0 = axBucketGetSummaryChipObservability3;
            AxBucketGetSummaryChipObservability axBucketGetSummaryChipObservability4 = new AxBucketGetSummaryChipObservability("_0Minus25", 3, "0-25");
            _0Minus25 = axBucketGetSummaryChipObservability4;
            AxBucketGetSummaryChipObservability axBucketGetSummaryChipObservability5 = new AxBucketGetSummaryChipObservability("_25Minus50", 4, "25-50");
            _25Minus50 = axBucketGetSummaryChipObservability5;
            AxBucketGetSummaryChipObservability axBucketGetSummaryChipObservability6 = new AxBucketGetSummaryChipObservability("_50Minus75", 5, "50-75");
            _50Minus75 = axBucketGetSummaryChipObservability6;
            AxBucketGetSummaryChipObservability axBucketGetSummaryChipObservability7 = new AxBucketGetSummaryChipObservability("_75Minus100", 6, "75-100");
            _75Minus100 = axBucketGetSummaryChipObservability7;
            AxBucketGetSummaryChipObservability[] axBucketGetSummaryChipObservabilityArr = {axBucketGetSummaryChipObservability, axBucketGetSummaryChipObservability2, axBucketGetSummaryChipObservability3, axBucketGetSummaryChipObservability4, axBucketGetSummaryChipObservability5, axBucketGetSummaryChipObservability6, axBucketGetSummaryChipObservability7};
            f13048e = axBucketGetSummaryChipObservabilityArr;
            AbstractC3261a.m14855a(axBucketGetSummaryChipObservabilityArr);
        }

        public AxBucketGetSummaryChipObservability(String str, int i, String str2) {
            this.f13049d = str2;
        }

        public static AxBucketGetSummaryChipObservability valueOf(String str) {
            return (AxBucketGetSummaryChipObservability) Enum.valueOf(AxBucketGetSummaryChipObservability.class, str);
        }

        public static AxBucketGetSummaryChipObservability[] values() {
            return (AxBucketGetSummaryChipObservability[]) f13048e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13049d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$AxBucketGetSummaryChipTrend;", "", "Unknown", "NotApplicable", "_0", "_0Minus25", "_25Minus50", "_50Minus75", "_75Minus100", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class AxBucketGetSummaryChipTrend {

        @yu2(name = "not_applicable")
        public static final AxBucketGetSummaryChipTrend NotApplicable;

        @yu2(name = "unknown")
        public static final AxBucketGetSummaryChipTrend Unknown;

        /* renamed from: _0 */
        @yu2(name = "0")
        public static final AxBucketGetSummaryChipTrend f13050_0;

        @yu2(name = "0-25")
        public static final AxBucketGetSummaryChipTrend _0Minus25;

        @yu2(name = "25-50")
        public static final AxBucketGetSummaryChipTrend _25Minus50;

        @yu2(name = "50-75")
        public static final AxBucketGetSummaryChipTrend _50Minus75;

        @yu2(name = "75-100")
        public static final AxBucketGetSummaryChipTrend _75Minus100;

        /* renamed from: e */
        public static final /* synthetic */ AxBucketGetSummaryChipTrend[] f13051e;

        /* renamed from: d */
        public final String f13052d;

        static {
            AxBucketGetSummaryChipTrend axBucketGetSummaryChipTrend = new AxBucketGetSummaryChipTrend("Unknown", 0, "unknown");
            Unknown = axBucketGetSummaryChipTrend;
            AxBucketGetSummaryChipTrend axBucketGetSummaryChipTrend2 = new AxBucketGetSummaryChipTrend("NotApplicable", 1, "not_applicable");
            NotApplicable = axBucketGetSummaryChipTrend2;
            AxBucketGetSummaryChipTrend axBucketGetSummaryChipTrend3 = new AxBucketGetSummaryChipTrend("_0", 2, "0");
            f13050_0 = axBucketGetSummaryChipTrend3;
            AxBucketGetSummaryChipTrend axBucketGetSummaryChipTrend4 = new AxBucketGetSummaryChipTrend("_0Minus25", 3, "0-25");
            _0Minus25 = axBucketGetSummaryChipTrend4;
            AxBucketGetSummaryChipTrend axBucketGetSummaryChipTrend5 = new AxBucketGetSummaryChipTrend("_25Minus50", 4, "25-50");
            _25Minus50 = axBucketGetSummaryChipTrend5;
            AxBucketGetSummaryChipTrend axBucketGetSummaryChipTrend6 = new AxBucketGetSummaryChipTrend("_50Minus75", 5, "50-75");
            _50Minus75 = axBucketGetSummaryChipTrend6;
            AxBucketGetSummaryChipTrend axBucketGetSummaryChipTrend7 = new AxBucketGetSummaryChipTrend("_75Minus100", 6, "75-100");
            _75Minus100 = axBucketGetSummaryChipTrend7;
            AxBucketGetSummaryChipTrend[] axBucketGetSummaryChipTrendArr = {axBucketGetSummaryChipTrend, axBucketGetSummaryChipTrend2, axBucketGetSummaryChipTrend3, axBucketGetSummaryChipTrend4, axBucketGetSummaryChipTrend5, axBucketGetSummaryChipTrend6, axBucketGetSummaryChipTrend7};
            f13051e = axBucketGetSummaryChipTrendArr;
            AbstractC3261a.m14855a(axBucketGetSummaryChipTrendArr);
        }

        public AxBucketGetSummaryChipTrend(String str, int i, String str2) {
            this.f13052d = str2;
        }

        public static AxBucketGetSummaryChipTrend valueOf(String str) {
            return (AxBucketGetSummaryChipTrend) Enum.valueOf(AxBucketGetSummaryChipTrend.class, str);
        }

        public static AxBucketGetSummaryChipTrend[] values() {
            return (AxBucketGetSummaryChipTrend[]) f13051e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13052d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetMeetingObservability;", "", "None", "Google", "Outlook", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class CalendarEventGetMeetingObservability {

        @yu2(name = C3958zu.f44745b)
        public static final CalendarEventGetMeetingObservability Google;

        @yu2(name = "none")
        public static final CalendarEventGetMeetingObservability None;

        @yu2(name = "outlook")
        public static final CalendarEventGetMeetingObservability Outlook;

        @yu2(name = "unknown")
        public static final CalendarEventGetMeetingObservability Unknown;

        /* renamed from: e */
        public static final /* synthetic */ CalendarEventGetMeetingObservability[] f13053e;

        /* renamed from: d */
        public final String f13054d;

        static {
            CalendarEventGetMeetingObservability calendarEventGetMeetingObservability = new CalendarEventGetMeetingObservability("None", 0, "none");
            None = calendarEventGetMeetingObservability;
            CalendarEventGetMeetingObservability calendarEventGetMeetingObservability2 = new CalendarEventGetMeetingObservability("Google", 1, C3958zu.f44745b);
            Google = calendarEventGetMeetingObservability2;
            CalendarEventGetMeetingObservability calendarEventGetMeetingObservability3 = new CalendarEventGetMeetingObservability("Outlook", 2, "outlook");
            Outlook = calendarEventGetMeetingObservability3;
            CalendarEventGetMeetingObservability calendarEventGetMeetingObservability4 = new CalendarEventGetMeetingObservability("Unknown", 3, "unknown");
            Unknown = calendarEventGetMeetingObservability4;
            CalendarEventGetMeetingObservability[] calendarEventGetMeetingObservabilityArr = {calendarEventGetMeetingObservability, calendarEventGetMeetingObservability2, calendarEventGetMeetingObservability3, calendarEventGetMeetingObservability4};
            f13053e = calendarEventGetMeetingObservabilityArr;
            AbstractC3261a.m14855a(calendarEventGetMeetingObservabilityArr);
        }

        public CalendarEventGetMeetingObservability(String str, int i, String str2) {
            this.f13054d = str2;
        }

        public static CalendarEventGetMeetingObservability valueOf(String str) {
            return (CalendarEventGetMeetingObservability) Enum.valueOf(CalendarEventGetMeetingObservability.class, str);
        }

        public static CalendarEventGetMeetingObservability[] values() {
            return (CalendarEventGetMeetingObservability[]) f13053e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13054d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetMeetingObservabilityCohorts;", "", "None", "Google", "Outlook", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class CalendarEventGetMeetingObservabilityCohorts {

        @yu2(name = C3958zu.f44745b)
        public static final CalendarEventGetMeetingObservabilityCohorts Google;

        @yu2(name = "none")
        public static final CalendarEventGetMeetingObservabilityCohorts None;

        @yu2(name = "outlook")
        public static final CalendarEventGetMeetingObservabilityCohorts Outlook;

        @yu2(name = "unknown")
        public static final CalendarEventGetMeetingObservabilityCohorts Unknown;

        /* renamed from: e */
        public static final /* synthetic */ CalendarEventGetMeetingObservabilityCohorts[] f13055e;

        /* renamed from: d */
        public final String f13056d;

        static {
            CalendarEventGetMeetingObservabilityCohorts calendarEventGetMeetingObservabilityCohorts = new CalendarEventGetMeetingObservabilityCohorts("None", 0, "none");
            None = calendarEventGetMeetingObservabilityCohorts;
            CalendarEventGetMeetingObservabilityCohorts calendarEventGetMeetingObservabilityCohorts2 = new CalendarEventGetMeetingObservabilityCohorts("Google", 1, C3958zu.f44745b);
            Google = calendarEventGetMeetingObservabilityCohorts2;
            CalendarEventGetMeetingObservabilityCohorts calendarEventGetMeetingObservabilityCohorts3 = new CalendarEventGetMeetingObservabilityCohorts("Outlook", 2, "outlook");
            Outlook = calendarEventGetMeetingObservabilityCohorts3;
            CalendarEventGetMeetingObservabilityCohorts calendarEventGetMeetingObservabilityCohorts4 = new CalendarEventGetMeetingObservabilityCohorts("Unknown", 3, "unknown");
            Unknown = calendarEventGetMeetingObservabilityCohorts4;
            CalendarEventGetMeetingObservabilityCohorts[] calendarEventGetMeetingObservabilityCohortsArr = {calendarEventGetMeetingObservabilityCohorts, calendarEventGetMeetingObservabilityCohorts2, calendarEventGetMeetingObservabilityCohorts3, calendarEventGetMeetingObservabilityCohorts4};
            f13055e = calendarEventGetMeetingObservabilityCohortsArr;
            AbstractC3261a.m14855a(calendarEventGetMeetingObservabilityCohortsArr);
        }

        public CalendarEventGetMeetingObservabilityCohorts(String str, int i, String str2) {
            this.f13056d = str2;
        }

        public static CalendarEventGetMeetingObservabilityCohorts valueOf(String str) {
            return (CalendarEventGetMeetingObservabilityCohorts) Enum.valueOf(CalendarEventGetMeetingObservabilityCohorts.class, str);
        }

        public static CalendarEventGetMeetingObservabilityCohorts[] values() {
            return (CalendarEventGetMeetingObservabilityCohorts[]) f13055e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13056d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetMeetingObservabilityMeetings;", "", "None", "Google", "Outlook", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class CalendarEventGetMeetingObservabilityMeetings {

        @yu2(name = C3958zu.f44745b)
        public static final CalendarEventGetMeetingObservabilityMeetings Google;

        @yu2(name = "none")
        public static final CalendarEventGetMeetingObservabilityMeetings None;

        @yu2(name = "outlook")
        public static final CalendarEventGetMeetingObservabilityMeetings Outlook;

        @yu2(name = "unknown")
        public static final CalendarEventGetMeetingObservabilityMeetings Unknown;

        /* renamed from: e */
        public static final /* synthetic */ CalendarEventGetMeetingObservabilityMeetings[] f13057e;

        /* renamed from: d */
        public final String f13058d;

        static {
            CalendarEventGetMeetingObservabilityMeetings calendarEventGetMeetingObservabilityMeetings = new CalendarEventGetMeetingObservabilityMeetings("None", 0, "none");
            None = calendarEventGetMeetingObservabilityMeetings;
            CalendarEventGetMeetingObservabilityMeetings calendarEventGetMeetingObservabilityMeetings2 = new CalendarEventGetMeetingObservabilityMeetings("Google", 1, C3958zu.f44745b);
            Google = calendarEventGetMeetingObservabilityMeetings2;
            CalendarEventGetMeetingObservabilityMeetings calendarEventGetMeetingObservabilityMeetings3 = new CalendarEventGetMeetingObservabilityMeetings("Outlook", 2, "outlook");
            Outlook = calendarEventGetMeetingObservabilityMeetings3;
            CalendarEventGetMeetingObservabilityMeetings calendarEventGetMeetingObservabilityMeetings4 = new CalendarEventGetMeetingObservabilityMeetings("Unknown", 3, "unknown");
            Unknown = calendarEventGetMeetingObservabilityMeetings4;
            CalendarEventGetMeetingObservabilityMeetings[] calendarEventGetMeetingObservabilityMeetingsArr = {calendarEventGetMeetingObservabilityMeetings, calendarEventGetMeetingObservabilityMeetings2, calendarEventGetMeetingObservabilityMeetings3, calendarEventGetMeetingObservabilityMeetings4};
            f13057e = calendarEventGetMeetingObservabilityMeetingsArr;
            AbstractC3261a.m14855a(calendarEventGetMeetingObservabilityMeetingsArr);
        }

        public CalendarEventGetMeetingObservabilityMeetings(String str, int i, String str2) {
            this.f13058d = str2;
        }

        public static CalendarEventGetMeetingObservabilityMeetings valueOf(String str) {
            return (CalendarEventGetMeetingObservabilityMeetings) Enum.valueOf(CalendarEventGetMeetingObservabilityMeetings.class, str);
        }

        public static CalendarEventGetMeetingObservabilityMeetings[] values() {
            return (CalendarEventGetMeetingObservabilityMeetings[]) f13057e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13058d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetMeetingObservabilityTrend;", "", "None", "Google", "Outlook", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class CalendarEventGetMeetingObservabilityTrend {

        @yu2(name = C3958zu.f44745b)
        public static final CalendarEventGetMeetingObservabilityTrend Google;

        @yu2(name = "none")
        public static final CalendarEventGetMeetingObservabilityTrend None;

        @yu2(name = "outlook")
        public static final CalendarEventGetMeetingObservabilityTrend Outlook;

        @yu2(name = "unknown")
        public static final CalendarEventGetMeetingObservabilityTrend Unknown;

        /* renamed from: e */
        public static final /* synthetic */ CalendarEventGetMeetingObservabilityTrend[] f13059e;

        /* renamed from: d */
        public final String f13060d;

        static {
            CalendarEventGetMeetingObservabilityTrend calendarEventGetMeetingObservabilityTrend = new CalendarEventGetMeetingObservabilityTrend("None", 0, "none");
            None = calendarEventGetMeetingObservabilityTrend;
            CalendarEventGetMeetingObservabilityTrend calendarEventGetMeetingObservabilityTrend2 = new CalendarEventGetMeetingObservabilityTrend("Google", 1, C3958zu.f44745b);
            Google = calendarEventGetMeetingObservabilityTrend2;
            CalendarEventGetMeetingObservabilityTrend calendarEventGetMeetingObservabilityTrend3 = new CalendarEventGetMeetingObservabilityTrend("Outlook", 2, "outlook");
            Outlook = calendarEventGetMeetingObservabilityTrend3;
            CalendarEventGetMeetingObservabilityTrend calendarEventGetMeetingObservabilityTrend4 = new CalendarEventGetMeetingObservabilityTrend("Unknown", 3, "unknown");
            Unknown = calendarEventGetMeetingObservabilityTrend4;
            CalendarEventGetMeetingObservabilityTrend[] calendarEventGetMeetingObservabilityTrendArr = {calendarEventGetMeetingObservabilityTrend, calendarEventGetMeetingObservabilityTrend2, calendarEventGetMeetingObservabilityTrend3, calendarEventGetMeetingObservabilityTrend4};
            f13059e = calendarEventGetMeetingObservabilityTrendArr;
            AbstractC3261a.m14855a(calendarEventGetMeetingObservabilityTrendArr);
        }

        public CalendarEventGetMeetingObservabilityTrend(String str, int i, String str2) {
            this.f13060d = str2;
        }

        public static CalendarEventGetMeetingObservabilityTrend valueOf(String str) {
            return (CalendarEventGetMeetingObservabilityTrend) Enum.valueOf(CalendarEventGetMeetingObservabilityTrend.class, str);
        }

        public static CalendarEventGetMeetingObservabilityTrend[] values() {
            return (CalendarEventGetMeetingObservabilityTrend[]) f13059e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13060d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetSummaryChipCohorts;", "", "None", "Google", "Outlook", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class CalendarEventGetSummaryChipCohorts {

        @yu2(name = C3958zu.f44745b)
        public static final CalendarEventGetSummaryChipCohorts Google;

        @yu2(name = "none")
        public static final CalendarEventGetSummaryChipCohorts None;

        @yu2(name = "outlook")
        public static final CalendarEventGetSummaryChipCohorts Outlook;

        @yu2(name = "unknown")
        public static final CalendarEventGetSummaryChipCohorts Unknown;

        /* renamed from: e */
        public static final /* synthetic */ CalendarEventGetSummaryChipCohorts[] f13061e;

        /* renamed from: d */
        public final String f13062d;

        static {
            CalendarEventGetSummaryChipCohorts calendarEventGetSummaryChipCohorts = new CalendarEventGetSummaryChipCohorts("None", 0, "none");
            None = calendarEventGetSummaryChipCohorts;
            CalendarEventGetSummaryChipCohorts calendarEventGetSummaryChipCohorts2 = new CalendarEventGetSummaryChipCohorts("Google", 1, C3958zu.f44745b);
            Google = calendarEventGetSummaryChipCohorts2;
            CalendarEventGetSummaryChipCohorts calendarEventGetSummaryChipCohorts3 = new CalendarEventGetSummaryChipCohorts("Outlook", 2, "outlook");
            Outlook = calendarEventGetSummaryChipCohorts3;
            CalendarEventGetSummaryChipCohorts calendarEventGetSummaryChipCohorts4 = new CalendarEventGetSummaryChipCohorts("Unknown", 3, "unknown");
            Unknown = calendarEventGetSummaryChipCohorts4;
            CalendarEventGetSummaryChipCohorts[] calendarEventGetSummaryChipCohortsArr = {calendarEventGetSummaryChipCohorts, calendarEventGetSummaryChipCohorts2, calendarEventGetSummaryChipCohorts3, calendarEventGetSummaryChipCohorts4};
            f13061e = calendarEventGetSummaryChipCohortsArr;
            AbstractC3261a.m14855a(calendarEventGetSummaryChipCohortsArr);
        }

        public CalendarEventGetSummaryChipCohorts(String str, int i, String str2) {
            this.f13062d = str2;
        }

        public static CalendarEventGetSummaryChipCohorts valueOf(String str) {
            return (CalendarEventGetSummaryChipCohorts) Enum.valueOf(CalendarEventGetSummaryChipCohorts.class, str);
        }

        public static CalendarEventGetSummaryChipCohorts[] values() {
            return (CalendarEventGetSummaryChipCohorts[]) f13061e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13062d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetSummaryChipObservability;", "", "None", "Google", "Outlook", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class CalendarEventGetSummaryChipObservability {

        @yu2(name = C3958zu.f44745b)
        public static final CalendarEventGetSummaryChipObservability Google;

        @yu2(name = "none")
        public static final CalendarEventGetSummaryChipObservability None;

        @yu2(name = "outlook")
        public static final CalendarEventGetSummaryChipObservability Outlook;

        @yu2(name = "unknown")
        public static final CalendarEventGetSummaryChipObservability Unknown;

        /* renamed from: e */
        public static final /* synthetic */ CalendarEventGetSummaryChipObservability[] f13063e;

        /* renamed from: d */
        public final String f13064d;

        static {
            CalendarEventGetSummaryChipObservability calendarEventGetSummaryChipObservability = new CalendarEventGetSummaryChipObservability("None", 0, "none");
            None = calendarEventGetSummaryChipObservability;
            CalendarEventGetSummaryChipObservability calendarEventGetSummaryChipObservability2 = new CalendarEventGetSummaryChipObservability("Google", 1, C3958zu.f44745b);
            Google = calendarEventGetSummaryChipObservability2;
            CalendarEventGetSummaryChipObservability calendarEventGetSummaryChipObservability3 = new CalendarEventGetSummaryChipObservability("Outlook", 2, "outlook");
            Outlook = calendarEventGetSummaryChipObservability3;
            CalendarEventGetSummaryChipObservability calendarEventGetSummaryChipObservability4 = new CalendarEventGetSummaryChipObservability("Unknown", 3, "unknown");
            Unknown = calendarEventGetSummaryChipObservability4;
            CalendarEventGetSummaryChipObservability[] calendarEventGetSummaryChipObservabilityArr = {calendarEventGetSummaryChipObservability, calendarEventGetSummaryChipObservability2, calendarEventGetSummaryChipObservability3, calendarEventGetSummaryChipObservability4};
            f13063e = calendarEventGetSummaryChipObservabilityArr;
            AbstractC3261a.m14855a(calendarEventGetSummaryChipObservabilityArr);
        }

        public CalendarEventGetSummaryChipObservability(String str, int i, String str2) {
            this.f13064d = str2;
        }

        public static CalendarEventGetSummaryChipObservability valueOf(String str) {
            return (CalendarEventGetSummaryChipObservability) Enum.valueOf(CalendarEventGetSummaryChipObservability.class, str);
        }

        public static CalendarEventGetSummaryChipObservability[] values() {
            return (CalendarEventGetSummaryChipObservability[]) f13063e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13064d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$CalendarEventGetSummaryChipTrend;", "", "None", "Google", "Outlook", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class CalendarEventGetSummaryChipTrend {

        @yu2(name = C3958zu.f44745b)
        public static final CalendarEventGetSummaryChipTrend Google;

        @yu2(name = "none")
        public static final CalendarEventGetSummaryChipTrend None;

        @yu2(name = "outlook")
        public static final CalendarEventGetSummaryChipTrend Outlook;

        @yu2(name = "unknown")
        public static final CalendarEventGetSummaryChipTrend Unknown;

        /* renamed from: e */
        public static final /* synthetic */ CalendarEventGetSummaryChipTrend[] f13065e;

        /* renamed from: d */
        public final String f13066d;

        static {
            CalendarEventGetSummaryChipTrend calendarEventGetSummaryChipTrend = new CalendarEventGetSummaryChipTrend("None", 0, "none");
            None = calendarEventGetSummaryChipTrend;
            CalendarEventGetSummaryChipTrend calendarEventGetSummaryChipTrend2 = new CalendarEventGetSummaryChipTrend("Google", 1, C3958zu.f44745b);
            Google = calendarEventGetSummaryChipTrend2;
            CalendarEventGetSummaryChipTrend calendarEventGetSummaryChipTrend3 = new CalendarEventGetSummaryChipTrend("Outlook", 2, "outlook");
            Outlook = calendarEventGetSummaryChipTrend3;
            CalendarEventGetSummaryChipTrend calendarEventGetSummaryChipTrend4 = new CalendarEventGetSummaryChipTrend("Unknown", 3, "unknown");
            Unknown = calendarEventGetSummaryChipTrend4;
            CalendarEventGetSummaryChipTrend[] calendarEventGetSummaryChipTrendArr = {calendarEventGetSummaryChipTrend, calendarEventGetSummaryChipTrend2, calendarEventGetSummaryChipTrend3, calendarEventGetSummaryChipTrend4};
            f13065e = calendarEventGetSummaryChipTrendArr;
            AbstractC3261a.m14855a(calendarEventGetSummaryChipTrendArr);
        }

        public CalendarEventGetSummaryChipTrend(String str, int i, String str2) {
            this.f13066d = str2;
        }

        public static CalendarEventGetSummaryChipTrend valueOf(String str) {
            return (CalendarEventGetSummaryChipTrend) Enum.valueOf(CalendarEventGetSummaryChipTrend.class, str);
        }

        public static CalendarEventGetSummaryChipTrend[] values() {
            return (CalendarEventGetSummaryChipTrend[]) f13065e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13066d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetMeetingObservability;", "", "Chrome", "Edge", "Brave", "Arc", "Comet", "Dia", "Native", "Other", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ClientGetMeetingObservability {

        @yu2(name = "arc")
        public static final ClientGetMeetingObservability Arc;

        @yu2(name = "brave")
        public static final ClientGetMeetingObservability Brave;

        @yu2(name = "chrome")
        public static final ClientGetMeetingObservability Chrome;

        @yu2(name = "comet")
        public static final ClientGetMeetingObservability Comet;

        @yu2(name = "dia")
        public static final ClientGetMeetingObservability Dia;

        @yu2(name = "edge")
        public static final ClientGetMeetingObservability Edge;

        @yu2(name = "native")
        public static final ClientGetMeetingObservability Native;

        @yu2(name = "other")
        public static final ClientGetMeetingObservability Other;

        @yu2(name = "unknown")
        public static final ClientGetMeetingObservability Unknown;

        /* renamed from: e */
        public static final /* synthetic */ ClientGetMeetingObservability[] f13067e;

        /* renamed from: d */
        public final String f13068d;

        static {
            ClientGetMeetingObservability clientGetMeetingObservability = new ClientGetMeetingObservability("Chrome", 0, "chrome");
            Chrome = clientGetMeetingObservability;
            ClientGetMeetingObservability clientGetMeetingObservability2 = new ClientGetMeetingObservability("Edge", 1, "edge");
            Edge = clientGetMeetingObservability2;
            ClientGetMeetingObservability clientGetMeetingObservability3 = new ClientGetMeetingObservability("Brave", 2, "brave");
            Brave = clientGetMeetingObservability3;
            ClientGetMeetingObservability clientGetMeetingObservability4 = new ClientGetMeetingObservability("Arc", 3, "arc");
            Arc = clientGetMeetingObservability4;
            ClientGetMeetingObservability clientGetMeetingObservability5 = new ClientGetMeetingObservability("Comet", 4, "comet");
            Comet = clientGetMeetingObservability5;
            ClientGetMeetingObservability clientGetMeetingObservability6 = new ClientGetMeetingObservability("Dia", 5, "dia");
            Dia = clientGetMeetingObservability6;
            ClientGetMeetingObservability clientGetMeetingObservability7 = new ClientGetMeetingObservability("Native", 6, "native");
            Native = clientGetMeetingObservability7;
            ClientGetMeetingObservability clientGetMeetingObservability8 = new ClientGetMeetingObservability("Other", 7, "other");
            Other = clientGetMeetingObservability8;
            ClientGetMeetingObservability clientGetMeetingObservability9 = new ClientGetMeetingObservability("Unknown", 8, "unknown");
            Unknown = clientGetMeetingObservability9;
            ClientGetMeetingObservability[] clientGetMeetingObservabilityArr = {clientGetMeetingObservability, clientGetMeetingObservability2, clientGetMeetingObservability3, clientGetMeetingObservability4, clientGetMeetingObservability5, clientGetMeetingObservability6, clientGetMeetingObservability7, clientGetMeetingObservability8, clientGetMeetingObservability9};
            f13067e = clientGetMeetingObservabilityArr;
            AbstractC3261a.m14855a(clientGetMeetingObservabilityArr);
        }

        public ClientGetMeetingObservability(String str, int i, String str2) {
            this.f13068d = str2;
        }

        public static ClientGetMeetingObservability valueOf(String str) {
            return (ClientGetMeetingObservability) Enum.valueOf(ClientGetMeetingObservability.class, str);
        }

        public static ClientGetMeetingObservability[] values() {
            return (ClientGetMeetingObservability[]) f13067e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13068d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetMeetingObservabilityCohorts;", "", "Chrome", "Edge", "Brave", "Arc", "Comet", "Dia", "Native", "Other", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ClientGetMeetingObservabilityCohorts {

        @yu2(name = "arc")
        public static final ClientGetMeetingObservabilityCohorts Arc;

        @yu2(name = "brave")
        public static final ClientGetMeetingObservabilityCohorts Brave;

        @yu2(name = "chrome")
        public static final ClientGetMeetingObservabilityCohorts Chrome;

        @yu2(name = "comet")
        public static final ClientGetMeetingObservabilityCohorts Comet;

        @yu2(name = "dia")
        public static final ClientGetMeetingObservabilityCohorts Dia;

        @yu2(name = "edge")
        public static final ClientGetMeetingObservabilityCohorts Edge;

        @yu2(name = "native")
        public static final ClientGetMeetingObservabilityCohorts Native;

        @yu2(name = "other")
        public static final ClientGetMeetingObservabilityCohorts Other;

        @yu2(name = "unknown")
        public static final ClientGetMeetingObservabilityCohorts Unknown;

        /* renamed from: e */
        public static final /* synthetic */ ClientGetMeetingObservabilityCohorts[] f13069e;

        /* renamed from: d */
        public final String f13070d;

        static {
            ClientGetMeetingObservabilityCohorts clientGetMeetingObservabilityCohorts = new ClientGetMeetingObservabilityCohorts("Chrome", 0, "chrome");
            Chrome = clientGetMeetingObservabilityCohorts;
            ClientGetMeetingObservabilityCohorts clientGetMeetingObservabilityCohorts2 = new ClientGetMeetingObservabilityCohorts("Edge", 1, "edge");
            Edge = clientGetMeetingObservabilityCohorts2;
            ClientGetMeetingObservabilityCohorts clientGetMeetingObservabilityCohorts3 = new ClientGetMeetingObservabilityCohorts("Brave", 2, "brave");
            Brave = clientGetMeetingObservabilityCohorts3;
            ClientGetMeetingObservabilityCohorts clientGetMeetingObservabilityCohorts4 = new ClientGetMeetingObservabilityCohorts("Arc", 3, "arc");
            Arc = clientGetMeetingObservabilityCohorts4;
            ClientGetMeetingObservabilityCohorts clientGetMeetingObservabilityCohorts5 = new ClientGetMeetingObservabilityCohorts("Comet", 4, "comet");
            Comet = clientGetMeetingObservabilityCohorts5;
            ClientGetMeetingObservabilityCohorts clientGetMeetingObservabilityCohorts6 = new ClientGetMeetingObservabilityCohorts("Dia", 5, "dia");
            Dia = clientGetMeetingObservabilityCohorts6;
            ClientGetMeetingObservabilityCohorts clientGetMeetingObservabilityCohorts7 = new ClientGetMeetingObservabilityCohorts("Native", 6, "native");
            Native = clientGetMeetingObservabilityCohorts7;
            ClientGetMeetingObservabilityCohorts clientGetMeetingObservabilityCohorts8 = new ClientGetMeetingObservabilityCohorts("Other", 7, "other");
            Other = clientGetMeetingObservabilityCohorts8;
            ClientGetMeetingObservabilityCohorts clientGetMeetingObservabilityCohorts9 = new ClientGetMeetingObservabilityCohorts("Unknown", 8, "unknown");
            Unknown = clientGetMeetingObservabilityCohorts9;
            ClientGetMeetingObservabilityCohorts[] clientGetMeetingObservabilityCohortsArr = {clientGetMeetingObservabilityCohorts, clientGetMeetingObservabilityCohorts2, clientGetMeetingObservabilityCohorts3, clientGetMeetingObservabilityCohorts4, clientGetMeetingObservabilityCohorts5, clientGetMeetingObservabilityCohorts6, clientGetMeetingObservabilityCohorts7, clientGetMeetingObservabilityCohorts8, clientGetMeetingObservabilityCohorts9};
            f13069e = clientGetMeetingObservabilityCohortsArr;
            AbstractC3261a.m14855a(clientGetMeetingObservabilityCohortsArr);
        }

        public ClientGetMeetingObservabilityCohorts(String str, int i, String str2) {
            this.f13070d = str2;
        }

        public static ClientGetMeetingObservabilityCohorts valueOf(String str) {
            return (ClientGetMeetingObservabilityCohorts) Enum.valueOf(ClientGetMeetingObservabilityCohorts.class, str);
        }

        public static ClientGetMeetingObservabilityCohorts[] values() {
            return (ClientGetMeetingObservabilityCohorts[]) f13069e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13070d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetMeetingObservabilityMeetings;", "", "Chrome", "Edge", "Brave", "Arc", "Comet", "Dia", "Native", "Other", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ClientGetMeetingObservabilityMeetings {

        @yu2(name = "arc")
        public static final ClientGetMeetingObservabilityMeetings Arc;

        @yu2(name = "brave")
        public static final ClientGetMeetingObservabilityMeetings Brave;

        @yu2(name = "chrome")
        public static final ClientGetMeetingObservabilityMeetings Chrome;

        @yu2(name = "comet")
        public static final ClientGetMeetingObservabilityMeetings Comet;

        @yu2(name = "dia")
        public static final ClientGetMeetingObservabilityMeetings Dia;

        @yu2(name = "edge")
        public static final ClientGetMeetingObservabilityMeetings Edge;

        @yu2(name = "native")
        public static final ClientGetMeetingObservabilityMeetings Native;

        @yu2(name = "other")
        public static final ClientGetMeetingObservabilityMeetings Other;

        @yu2(name = "unknown")
        public static final ClientGetMeetingObservabilityMeetings Unknown;

        /* renamed from: e */
        public static final /* synthetic */ ClientGetMeetingObservabilityMeetings[] f13071e;

        /* renamed from: d */
        public final String f13072d;

        static {
            ClientGetMeetingObservabilityMeetings clientGetMeetingObservabilityMeetings = new ClientGetMeetingObservabilityMeetings("Chrome", 0, "chrome");
            Chrome = clientGetMeetingObservabilityMeetings;
            ClientGetMeetingObservabilityMeetings clientGetMeetingObservabilityMeetings2 = new ClientGetMeetingObservabilityMeetings("Edge", 1, "edge");
            Edge = clientGetMeetingObservabilityMeetings2;
            ClientGetMeetingObservabilityMeetings clientGetMeetingObservabilityMeetings3 = new ClientGetMeetingObservabilityMeetings("Brave", 2, "brave");
            Brave = clientGetMeetingObservabilityMeetings3;
            ClientGetMeetingObservabilityMeetings clientGetMeetingObservabilityMeetings4 = new ClientGetMeetingObservabilityMeetings("Arc", 3, "arc");
            Arc = clientGetMeetingObservabilityMeetings4;
            ClientGetMeetingObservabilityMeetings clientGetMeetingObservabilityMeetings5 = new ClientGetMeetingObservabilityMeetings("Comet", 4, "comet");
            Comet = clientGetMeetingObservabilityMeetings5;
            ClientGetMeetingObservabilityMeetings clientGetMeetingObservabilityMeetings6 = new ClientGetMeetingObservabilityMeetings("Dia", 5, "dia");
            Dia = clientGetMeetingObservabilityMeetings6;
            ClientGetMeetingObservabilityMeetings clientGetMeetingObservabilityMeetings7 = new ClientGetMeetingObservabilityMeetings("Native", 6, "native");
            Native = clientGetMeetingObservabilityMeetings7;
            ClientGetMeetingObservabilityMeetings clientGetMeetingObservabilityMeetings8 = new ClientGetMeetingObservabilityMeetings("Other", 7, "other");
            Other = clientGetMeetingObservabilityMeetings8;
            ClientGetMeetingObservabilityMeetings clientGetMeetingObservabilityMeetings9 = new ClientGetMeetingObservabilityMeetings("Unknown", 8, "unknown");
            Unknown = clientGetMeetingObservabilityMeetings9;
            ClientGetMeetingObservabilityMeetings[] clientGetMeetingObservabilityMeetingsArr = {clientGetMeetingObservabilityMeetings, clientGetMeetingObservabilityMeetings2, clientGetMeetingObservabilityMeetings3, clientGetMeetingObservabilityMeetings4, clientGetMeetingObservabilityMeetings5, clientGetMeetingObservabilityMeetings6, clientGetMeetingObservabilityMeetings7, clientGetMeetingObservabilityMeetings8, clientGetMeetingObservabilityMeetings9};
            f13071e = clientGetMeetingObservabilityMeetingsArr;
            AbstractC3261a.m14855a(clientGetMeetingObservabilityMeetingsArr);
        }

        public ClientGetMeetingObservabilityMeetings(String str, int i, String str2) {
            this.f13072d = str2;
        }

        public static ClientGetMeetingObservabilityMeetings valueOf(String str) {
            return (ClientGetMeetingObservabilityMeetings) Enum.valueOf(ClientGetMeetingObservabilityMeetings.class, str);
        }

        public static ClientGetMeetingObservabilityMeetings[] values() {
            return (ClientGetMeetingObservabilityMeetings[]) f13071e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13072d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetMeetingObservabilityTrend;", "", "Chrome", "Edge", "Brave", "Arc", "Comet", "Dia", "Native", "Other", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ClientGetMeetingObservabilityTrend {

        @yu2(name = "arc")
        public static final ClientGetMeetingObservabilityTrend Arc;

        @yu2(name = "brave")
        public static final ClientGetMeetingObservabilityTrend Brave;

        @yu2(name = "chrome")
        public static final ClientGetMeetingObservabilityTrend Chrome;

        @yu2(name = "comet")
        public static final ClientGetMeetingObservabilityTrend Comet;

        @yu2(name = "dia")
        public static final ClientGetMeetingObservabilityTrend Dia;

        @yu2(name = "edge")
        public static final ClientGetMeetingObservabilityTrend Edge;

        @yu2(name = "native")
        public static final ClientGetMeetingObservabilityTrend Native;

        @yu2(name = "other")
        public static final ClientGetMeetingObservabilityTrend Other;

        @yu2(name = "unknown")
        public static final ClientGetMeetingObservabilityTrend Unknown;

        /* renamed from: e */
        public static final /* synthetic */ ClientGetMeetingObservabilityTrend[] f13073e;

        /* renamed from: d */
        public final String f13074d;

        static {
            ClientGetMeetingObservabilityTrend clientGetMeetingObservabilityTrend = new ClientGetMeetingObservabilityTrend("Chrome", 0, "chrome");
            Chrome = clientGetMeetingObservabilityTrend;
            ClientGetMeetingObservabilityTrend clientGetMeetingObservabilityTrend2 = new ClientGetMeetingObservabilityTrend("Edge", 1, "edge");
            Edge = clientGetMeetingObservabilityTrend2;
            ClientGetMeetingObservabilityTrend clientGetMeetingObservabilityTrend3 = new ClientGetMeetingObservabilityTrend("Brave", 2, "brave");
            Brave = clientGetMeetingObservabilityTrend3;
            ClientGetMeetingObservabilityTrend clientGetMeetingObservabilityTrend4 = new ClientGetMeetingObservabilityTrend("Arc", 3, "arc");
            Arc = clientGetMeetingObservabilityTrend4;
            ClientGetMeetingObservabilityTrend clientGetMeetingObservabilityTrend5 = new ClientGetMeetingObservabilityTrend("Comet", 4, "comet");
            Comet = clientGetMeetingObservabilityTrend5;
            ClientGetMeetingObservabilityTrend clientGetMeetingObservabilityTrend6 = new ClientGetMeetingObservabilityTrend("Dia", 5, "dia");
            Dia = clientGetMeetingObservabilityTrend6;
            ClientGetMeetingObservabilityTrend clientGetMeetingObservabilityTrend7 = new ClientGetMeetingObservabilityTrend("Native", 6, "native");
            Native = clientGetMeetingObservabilityTrend7;
            ClientGetMeetingObservabilityTrend clientGetMeetingObservabilityTrend8 = new ClientGetMeetingObservabilityTrend("Other", 7, "other");
            Other = clientGetMeetingObservabilityTrend8;
            ClientGetMeetingObservabilityTrend clientGetMeetingObservabilityTrend9 = new ClientGetMeetingObservabilityTrend("Unknown", 8, "unknown");
            Unknown = clientGetMeetingObservabilityTrend9;
            ClientGetMeetingObservabilityTrend[] clientGetMeetingObservabilityTrendArr = {clientGetMeetingObservabilityTrend, clientGetMeetingObservabilityTrend2, clientGetMeetingObservabilityTrend3, clientGetMeetingObservabilityTrend4, clientGetMeetingObservabilityTrend5, clientGetMeetingObservabilityTrend6, clientGetMeetingObservabilityTrend7, clientGetMeetingObservabilityTrend8, clientGetMeetingObservabilityTrend9};
            f13073e = clientGetMeetingObservabilityTrendArr;
            AbstractC3261a.m14855a(clientGetMeetingObservabilityTrendArr);
        }

        public ClientGetMeetingObservabilityTrend(String str, int i, String str2) {
            this.f13074d = str2;
        }

        public static ClientGetMeetingObservabilityTrend valueOf(String str) {
            return (ClientGetMeetingObservabilityTrend) Enum.valueOf(ClientGetMeetingObservabilityTrend.class, str);
        }

        public static ClientGetMeetingObservabilityTrend[] values() {
            return (ClientGetMeetingObservabilityTrend[]) f13073e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13074d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetSummaryChipCohorts;", "", "Chrome", "Edge", "Brave", "Arc", "Comet", "Dia", "Native", "Other", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ClientGetSummaryChipCohorts {

        @yu2(name = "arc")
        public static final ClientGetSummaryChipCohorts Arc;

        @yu2(name = "brave")
        public static final ClientGetSummaryChipCohorts Brave;

        @yu2(name = "chrome")
        public static final ClientGetSummaryChipCohorts Chrome;

        @yu2(name = "comet")
        public static final ClientGetSummaryChipCohorts Comet;

        @yu2(name = "dia")
        public static final ClientGetSummaryChipCohorts Dia;

        @yu2(name = "edge")
        public static final ClientGetSummaryChipCohorts Edge;

        @yu2(name = "native")
        public static final ClientGetSummaryChipCohorts Native;

        @yu2(name = "other")
        public static final ClientGetSummaryChipCohorts Other;

        @yu2(name = "unknown")
        public static final ClientGetSummaryChipCohorts Unknown;

        /* renamed from: e */
        public static final /* synthetic */ ClientGetSummaryChipCohorts[] f13075e;

        /* renamed from: d */
        public final String f13076d;

        static {
            ClientGetSummaryChipCohorts clientGetSummaryChipCohorts = new ClientGetSummaryChipCohorts("Chrome", 0, "chrome");
            Chrome = clientGetSummaryChipCohorts;
            ClientGetSummaryChipCohorts clientGetSummaryChipCohorts2 = new ClientGetSummaryChipCohorts("Edge", 1, "edge");
            Edge = clientGetSummaryChipCohorts2;
            ClientGetSummaryChipCohorts clientGetSummaryChipCohorts3 = new ClientGetSummaryChipCohorts("Brave", 2, "brave");
            Brave = clientGetSummaryChipCohorts3;
            ClientGetSummaryChipCohorts clientGetSummaryChipCohorts4 = new ClientGetSummaryChipCohorts("Arc", 3, "arc");
            Arc = clientGetSummaryChipCohorts4;
            ClientGetSummaryChipCohorts clientGetSummaryChipCohorts5 = new ClientGetSummaryChipCohorts("Comet", 4, "comet");
            Comet = clientGetSummaryChipCohorts5;
            ClientGetSummaryChipCohorts clientGetSummaryChipCohorts6 = new ClientGetSummaryChipCohorts("Dia", 5, "dia");
            Dia = clientGetSummaryChipCohorts6;
            ClientGetSummaryChipCohorts clientGetSummaryChipCohorts7 = new ClientGetSummaryChipCohorts("Native", 6, "native");
            Native = clientGetSummaryChipCohorts7;
            ClientGetSummaryChipCohorts clientGetSummaryChipCohorts8 = new ClientGetSummaryChipCohorts("Other", 7, "other");
            Other = clientGetSummaryChipCohorts8;
            ClientGetSummaryChipCohorts clientGetSummaryChipCohorts9 = new ClientGetSummaryChipCohorts("Unknown", 8, "unknown");
            Unknown = clientGetSummaryChipCohorts9;
            ClientGetSummaryChipCohorts[] clientGetSummaryChipCohortsArr = {clientGetSummaryChipCohorts, clientGetSummaryChipCohorts2, clientGetSummaryChipCohorts3, clientGetSummaryChipCohorts4, clientGetSummaryChipCohorts5, clientGetSummaryChipCohorts6, clientGetSummaryChipCohorts7, clientGetSummaryChipCohorts8, clientGetSummaryChipCohorts9};
            f13075e = clientGetSummaryChipCohortsArr;
            AbstractC3261a.m14855a(clientGetSummaryChipCohortsArr);
        }

        public ClientGetSummaryChipCohorts(String str, int i, String str2) {
            this.f13076d = str2;
        }

        public static ClientGetSummaryChipCohorts valueOf(String str) {
            return (ClientGetSummaryChipCohorts) Enum.valueOf(ClientGetSummaryChipCohorts.class, str);
        }

        public static ClientGetSummaryChipCohorts[] values() {
            return (ClientGetSummaryChipCohorts[]) f13075e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13076d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetSummaryChipObservability;", "", "Chrome", "Edge", "Brave", "Arc", "Comet", "Dia", "Native", "Other", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ClientGetSummaryChipObservability {

        @yu2(name = "arc")
        public static final ClientGetSummaryChipObservability Arc;

        @yu2(name = "brave")
        public static final ClientGetSummaryChipObservability Brave;

        @yu2(name = "chrome")
        public static final ClientGetSummaryChipObservability Chrome;

        @yu2(name = "comet")
        public static final ClientGetSummaryChipObservability Comet;

        @yu2(name = "dia")
        public static final ClientGetSummaryChipObservability Dia;

        @yu2(name = "edge")
        public static final ClientGetSummaryChipObservability Edge;

        @yu2(name = "native")
        public static final ClientGetSummaryChipObservability Native;

        @yu2(name = "other")
        public static final ClientGetSummaryChipObservability Other;

        @yu2(name = "unknown")
        public static final ClientGetSummaryChipObservability Unknown;

        /* renamed from: e */
        public static final /* synthetic */ ClientGetSummaryChipObservability[] f13077e;

        /* renamed from: d */
        public final String f13078d;

        static {
            ClientGetSummaryChipObservability clientGetSummaryChipObservability = new ClientGetSummaryChipObservability("Chrome", 0, "chrome");
            Chrome = clientGetSummaryChipObservability;
            ClientGetSummaryChipObservability clientGetSummaryChipObservability2 = new ClientGetSummaryChipObservability("Edge", 1, "edge");
            Edge = clientGetSummaryChipObservability2;
            ClientGetSummaryChipObservability clientGetSummaryChipObservability3 = new ClientGetSummaryChipObservability("Brave", 2, "brave");
            Brave = clientGetSummaryChipObservability3;
            ClientGetSummaryChipObservability clientGetSummaryChipObservability4 = new ClientGetSummaryChipObservability("Arc", 3, "arc");
            Arc = clientGetSummaryChipObservability4;
            ClientGetSummaryChipObservability clientGetSummaryChipObservability5 = new ClientGetSummaryChipObservability("Comet", 4, "comet");
            Comet = clientGetSummaryChipObservability5;
            ClientGetSummaryChipObservability clientGetSummaryChipObservability6 = new ClientGetSummaryChipObservability("Dia", 5, "dia");
            Dia = clientGetSummaryChipObservability6;
            ClientGetSummaryChipObservability clientGetSummaryChipObservability7 = new ClientGetSummaryChipObservability("Native", 6, "native");
            Native = clientGetSummaryChipObservability7;
            ClientGetSummaryChipObservability clientGetSummaryChipObservability8 = new ClientGetSummaryChipObservability("Other", 7, "other");
            Other = clientGetSummaryChipObservability8;
            ClientGetSummaryChipObservability clientGetSummaryChipObservability9 = new ClientGetSummaryChipObservability("Unknown", 8, "unknown");
            Unknown = clientGetSummaryChipObservability9;
            ClientGetSummaryChipObservability[] clientGetSummaryChipObservabilityArr = {clientGetSummaryChipObservability, clientGetSummaryChipObservability2, clientGetSummaryChipObservability3, clientGetSummaryChipObservability4, clientGetSummaryChipObservability5, clientGetSummaryChipObservability6, clientGetSummaryChipObservability7, clientGetSummaryChipObservability8, clientGetSummaryChipObservability9};
            f13077e = clientGetSummaryChipObservabilityArr;
            AbstractC3261a.m14855a(clientGetSummaryChipObservabilityArr);
        }

        public ClientGetSummaryChipObservability(String str, int i, String str2) {
            this.f13078d = str2;
        }

        public static ClientGetSummaryChipObservability valueOf(String str) {
            return (ClientGetSummaryChipObservability) Enum.valueOf(ClientGetSummaryChipObservability.class, str);
        }

        public static ClientGetSummaryChipObservability[] values() {
            return (ClientGetSummaryChipObservability[]) f13077e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13078d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ClientGetSummaryChipTrend;", "", "Chrome", "Edge", "Brave", "Arc", "Comet", "Dia", "Native", "Other", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ClientGetSummaryChipTrend {

        @yu2(name = "arc")
        public static final ClientGetSummaryChipTrend Arc;

        @yu2(name = "brave")
        public static final ClientGetSummaryChipTrend Brave;

        @yu2(name = "chrome")
        public static final ClientGetSummaryChipTrend Chrome;

        @yu2(name = "comet")
        public static final ClientGetSummaryChipTrend Comet;

        @yu2(name = "dia")
        public static final ClientGetSummaryChipTrend Dia;

        @yu2(name = "edge")
        public static final ClientGetSummaryChipTrend Edge;

        @yu2(name = "native")
        public static final ClientGetSummaryChipTrend Native;

        @yu2(name = "other")
        public static final ClientGetSummaryChipTrend Other;

        @yu2(name = "unknown")
        public static final ClientGetSummaryChipTrend Unknown;

        /* renamed from: e */
        public static final /* synthetic */ ClientGetSummaryChipTrend[] f13079e;

        /* renamed from: d */
        public final String f13080d;

        static {
            ClientGetSummaryChipTrend clientGetSummaryChipTrend = new ClientGetSummaryChipTrend("Chrome", 0, "chrome");
            Chrome = clientGetSummaryChipTrend;
            ClientGetSummaryChipTrend clientGetSummaryChipTrend2 = new ClientGetSummaryChipTrend("Edge", 1, "edge");
            Edge = clientGetSummaryChipTrend2;
            ClientGetSummaryChipTrend clientGetSummaryChipTrend3 = new ClientGetSummaryChipTrend("Brave", 2, "brave");
            Brave = clientGetSummaryChipTrend3;
            ClientGetSummaryChipTrend clientGetSummaryChipTrend4 = new ClientGetSummaryChipTrend("Arc", 3, "arc");
            Arc = clientGetSummaryChipTrend4;
            ClientGetSummaryChipTrend clientGetSummaryChipTrend5 = new ClientGetSummaryChipTrend("Comet", 4, "comet");
            Comet = clientGetSummaryChipTrend5;
            ClientGetSummaryChipTrend clientGetSummaryChipTrend6 = new ClientGetSummaryChipTrend("Dia", 5, "dia");
            Dia = clientGetSummaryChipTrend6;
            ClientGetSummaryChipTrend clientGetSummaryChipTrend7 = new ClientGetSummaryChipTrend("Native", 6, "native");
            Native = clientGetSummaryChipTrend7;
            ClientGetSummaryChipTrend clientGetSummaryChipTrend8 = new ClientGetSummaryChipTrend("Other", 7, "other");
            Other = clientGetSummaryChipTrend8;
            ClientGetSummaryChipTrend clientGetSummaryChipTrend9 = new ClientGetSummaryChipTrend("Unknown", 8, "unknown");
            Unknown = clientGetSummaryChipTrend9;
            ClientGetSummaryChipTrend[] clientGetSummaryChipTrendArr = {clientGetSummaryChipTrend, clientGetSummaryChipTrend2, clientGetSummaryChipTrend3, clientGetSummaryChipTrend4, clientGetSummaryChipTrend5, clientGetSummaryChipTrend6, clientGetSummaryChipTrend7, clientGetSummaryChipTrend8, clientGetSummaryChipTrend9};
            f13079e = clientGetSummaryChipTrendArr;
            AbstractC3261a.m14855a(clientGetSummaryChipTrendArr);
        }

        public ClientGetSummaryChipTrend(String str, int i, String str2) {
            this.f13080d = str2;
        }

        public static ClientGetSummaryChipTrend valueOf(String str) {
            return (ClientGetSummaryChipTrend) Enum.valueOf(ClientGetSummaryChipTrend.class, str);
        }

        public static ClientGetSummaryChipTrend[] values() {
            return (ClientGetSummaryChipTrend[]) f13079e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13080d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$GroupByGetMeetingObservabilityCohorts;", "", "Platform", "Os", "Client", "CalendarEvent", "ParticipantBucket", "UserMeetingBucket", "AxBucket", "RecordingLengthBucket", "BackendVersion", "AppVersion", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class GroupByGetMeetingObservabilityCohorts {

        @yu2(name = "app_version")
        public static final GroupByGetMeetingObservabilityCohorts AppVersion;

        @yu2(name = "ax_bucket")
        public static final GroupByGetMeetingObservabilityCohorts AxBucket;

        @yu2(name = "backend_version")
        public static final GroupByGetMeetingObservabilityCohorts BackendVersion;

        @yu2(name = "calendar_event")
        public static final GroupByGetMeetingObservabilityCohorts CalendarEvent;

        @yu2(name = "client")
        public static final GroupByGetMeetingObservabilityCohorts Client;

        /* renamed from: Os */
        @yu2(name = "os")
        public static final GroupByGetMeetingObservabilityCohorts f13081Os;

        @yu2(name = "participant_bucket")
        public static final GroupByGetMeetingObservabilityCohorts ParticipantBucket;

        @yu2(name = "platform")
        public static final GroupByGetMeetingObservabilityCohorts Platform;

        @yu2(name = "recording_length_bucket")
        public static final GroupByGetMeetingObservabilityCohorts RecordingLengthBucket;

        @yu2(name = "user_meeting_bucket")
        public static final GroupByGetMeetingObservabilityCohorts UserMeetingBucket;

        /* renamed from: e */
        public static final /* synthetic */ GroupByGetMeetingObservabilityCohorts[] f13082e;

        /* renamed from: d */
        public final String f13083d;

        static {
            GroupByGetMeetingObservabilityCohorts groupByGetMeetingObservabilityCohorts = new GroupByGetMeetingObservabilityCohorts("Platform", 0, "platform");
            Platform = groupByGetMeetingObservabilityCohorts;
            GroupByGetMeetingObservabilityCohorts groupByGetMeetingObservabilityCohorts2 = new GroupByGetMeetingObservabilityCohorts("Os", 1, "os");
            f13081Os = groupByGetMeetingObservabilityCohorts2;
            GroupByGetMeetingObservabilityCohorts groupByGetMeetingObservabilityCohorts3 = new GroupByGetMeetingObservabilityCohorts("Client", 2, "client");
            Client = groupByGetMeetingObservabilityCohorts3;
            GroupByGetMeetingObservabilityCohorts groupByGetMeetingObservabilityCohorts4 = new GroupByGetMeetingObservabilityCohorts("CalendarEvent", 3, "calendar_event");
            CalendarEvent = groupByGetMeetingObservabilityCohorts4;
            GroupByGetMeetingObservabilityCohorts groupByGetMeetingObservabilityCohorts5 = new GroupByGetMeetingObservabilityCohorts("ParticipantBucket", 4, "participant_bucket");
            ParticipantBucket = groupByGetMeetingObservabilityCohorts5;
            GroupByGetMeetingObservabilityCohorts groupByGetMeetingObservabilityCohorts6 = new GroupByGetMeetingObservabilityCohorts("UserMeetingBucket", 5, "user_meeting_bucket");
            UserMeetingBucket = groupByGetMeetingObservabilityCohorts6;
            GroupByGetMeetingObservabilityCohorts groupByGetMeetingObservabilityCohorts7 = new GroupByGetMeetingObservabilityCohorts("AxBucket", 6, "ax_bucket");
            AxBucket = groupByGetMeetingObservabilityCohorts7;
            GroupByGetMeetingObservabilityCohorts groupByGetMeetingObservabilityCohorts8 = new GroupByGetMeetingObservabilityCohorts("RecordingLengthBucket", 7, "recording_length_bucket");
            RecordingLengthBucket = groupByGetMeetingObservabilityCohorts8;
            GroupByGetMeetingObservabilityCohorts groupByGetMeetingObservabilityCohorts9 = new GroupByGetMeetingObservabilityCohorts("BackendVersion", 8, "backend_version");
            BackendVersion = groupByGetMeetingObservabilityCohorts9;
            GroupByGetMeetingObservabilityCohorts groupByGetMeetingObservabilityCohorts10 = new GroupByGetMeetingObservabilityCohorts("AppVersion", 9, "app_version");
            AppVersion = groupByGetMeetingObservabilityCohorts10;
            GroupByGetMeetingObservabilityCohorts[] groupByGetMeetingObservabilityCohortsArr = {groupByGetMeetingObservabilityCohorts, groupByGetMeetingObservabilityCohorts2, groupByGetMeetingObservabilityCohorts3, groupByGetMeetingObservabilityCohorts4, groupByGetMeetingObservabilityCohorts5, groupByGetMeetingObservabilityCohorts6, groupByGetMeetingObservabilityCohorts7, groupByGetMeetingObservabilityCohorts8, groupByGetMeetingObservabilityCohorts9, groupByGetMeetingObservabilityCohorts10};
            f13082e = groupByGetMeetingObservabilityCohortsArr;
            AbstractC3261a.m14855a(groupByGetMeetingObservabilityCohortsArr);
        }

        public GroupByGetMeetingObservabilityCohorts(String str, int i, String str2) {
            this.f13083d = str2;
        }

        public static GroupByGetMeetingObservabilityCohorts valueOf(String str) {
            return (GroupByGetMeetingObservabilityCohorts) Enum.valueOf(GroupByGetMeetingObservabilityCohorts.class, str);
        }

        public static GroupByGetMeetingObservabilityCohorts[] values() {
            return (GroupByGetMeetingObservabilityCohorts[]) f13082e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13083d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$GroupByGetSummaryChipCohorts;", "", "Platform", "Os", "Client", "CalendarEvent", "ParticipantBucket", "UserMeetingBucket", "AxBucket", "RecordingLengthBucket", "BackendVersion", "AppVersion", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class GroupByGetSummaryChipCohorts {

        @yu2(name = "app_version")
        public static final GroupByGetSummaryChipCohorts AppVersion;

        @yu2(name = "ax_bucket")
        public static final GroupByGetSummaryChipCohorts AxBucket;

        @yu2(name = "backend_version")
        public static final GroupByGetSummaryChipCohorts BackendVersion;

        @yu2(name = "calendar_event")
        public static final GroupByGetSummaryChipCohorts CalendarEvent;

        @yu2(name = "client")
        public static final GroupByGetSummaryChipCohorts Client;

        /* renamed from: Os */
        @yu2(name = "os")
        public static final GroupByGetSummaryChipCohorts f13084Os;

        @yu2(name = "participant_bucket")
        public static final GroupByGetSummaryChipCohorts ParticipantBucket;

        @yu2(name = "platform")
        public static final GroupByGetSummaryChipCohorts Platform;

        @yu2(name = "recording_length_bucket")
        public static final GroupByGetSummaryChipCohorts RecordingLengthBucket;

        @yu2(name = "user_meeting_bucket")
        public static final GroupByGetSummaryChipCohorts UserMeetingBucket;

        /* renamed from: e */
        public static final /* synthetic */ GroupByGetSummaryChipCohorts[] f13085e;

        /* renamed from: d */
        public final String f13086d;

        static {
            GroupByGetSummaryChipCohorts groupByGetSummaryChipCohorts = new GroupByGetSummaryChipCohorts("Platform", 0, "platform");
            Platform = groupByGetSummaryChipCohorts;
            GroupByGetSummaryChipCohorts groupByGetSummaryChipCohorts2 = new GroupByGetSummaryChipCohorts("Os", 1, "os");
            f13084Os = groupByGetSummaryChipCohorts2;
            GroupByGetSummaryChipCohorts groupByGetSummaryChipCohorts3 = new GroupByGetSummaryChipCohorts("Client", 2, "client");
            Client = groupByGetSummaryChipCohorts3;
            GroupByGetSummaryChipCohorts groupByGetSummaryChipCohorts4 = new GroupByGetSummaryChipCohorts("CalendarEvent", 3, "calendar_event");
            CalendarEvent = groupByGetSummaryChipCohorts4;
            GroupByGetSummaryChipCohorts groupByGetSummaryChipCohorts5 = new GroupByGetSummaryChipCohorts("ParticipantBucket", 4, "participant_bucket");
            ParticipantBucket = groupByGetSummaryChipCohorts5;
            GroupByGetSummaryChipCohorts groupByGetSummaryChipCohorts6 = new GroupByGetSummaryChipCohorts("UserMeetingBucket", 5, "user_meeting_bucket");
            UserMeetingBucket = groupByGetSummaryChipCohorts6;
            GroupByGetSummaryChipCohorts groupByGetSummaryChipCohorts7 = new GroupByGetSummaryChipCohorts("AxBucket", 6, "ax_bucket");
            AxBucket = groupByGetSummaryChipCohorts7;
            GroupByGetSummaryChipCohorts groupByGetSummaryChipCohorts8 = new GroupByGetSummaryChipCohorts("RecordingLengthBucket", 7, "recording_length_bucket");
            RecordingLengthBucket = groupByGetSummaryChipCohorts8;
            GroupByGetSummaryChipCohorts groupByGetSummaryChipCohorts9 = new GroupByGetSummaryChipCohorts("BackendVersion", 8, "backend_version");
            BackendVersion = groupByGetSummaryChipCohorts9;
            GroupByGetSummaryChipCohorts groupByGetSummaryChipCohorts10 = new GroupByGetSummaryChipCohorts("AppVersion", 9, "app_version");
            AppVersion = groupByGetSummaryChipCohorts10;
            GroupByGetSummaryChipCohorts[] groupByGetSummaryChipCohortsArr = {groupByGetSummaryChipCohorts, groupByGetSummaryChipCohorts2, groupByGetSummaryChipCohorts3, groupByGetSummaryChipCohorts4, groupByGetSummaryChipCohorts5, groupByGetSummaryChipCohorts6, groupByGetSummaryChipCohorts7, groupByGetSummaryChipCohorts8, groupByGetSummaryChipCohorts9, groupByGetSummaryChipCohorts10};
            f13085e = groupByGetSummaryChipCohortsArr;
            AbstractC3261a.m14855a(groupByGetSummaryChipCohortsArr);
        }

        public GroupByGetSummaryChipCohorts(String str, int i, String str2) {
            this.f13086d = str2;
        }

        public static GroupByGetSummaryChipCohorts valueOf(String str) {
            return (GroupByGetSummaryChipCohorts) Enum.valueOf(GroupByGetSummaryChipCohorts.class, str);
        }

        public static GroupByGetSummaryChipCohorts[] values() {
            return (GroupByGetSummaryChipCohorts[]) f13085e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13086d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$LabelRuleGetMeetingObservabilityMeetings;", "", "Dom", "DomContested", "Rescue", "MicContentOwner", "MicSoleSpeakerOwner", "SystemContentAttendee", "PairedSoleAttendee", "RosterCalendar", "RosterOther", "NamingLinkCalendar", "NamingLinkOther", "NamingCreated", "Prior", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class LabelRuleGetMeetingObservabilityMeetings {

        @yu2(name = "dom")
        public static final LabelRuleGetMeetingObservabilityMeetings Dom;

        @yu2(name = "dom_contested")
        public static final LabelRuleGetMeetingObservabilityMeetings DomContested;

        @yu2(name = "mic_content_owner")
        public static final LabelRuleGetMeetingObservabilityMeetings MicContentOwner;

        @yu2(name = "mic_sole_speaker_owner")
        public static final LabelRuleGetMeetingObservabilityMeetings MicSoleSpeakerOwner;

        @yu2(name = "naming_created")
        public static final LabelRuleGetMeetingObservabilityMeetings NamingCreated;

        @yu2(name = "naming_link_calendar")
        public static final LabelRuleGetMeetingObservabilityMeetings NamingLinkCalendar;

        @yu2(name = "naming_link_other")
        public static final LabelRuleGetMeetingObservabilityMeetings NamingLinkOther;

        @yu2(name = "paired_sole_attendee")
        public static final LabelRuleGetMeetingObservabilityMeetings PairedSoleAttendee;

        @yu2(name = "prior")
        public static final LabelRuleGetMeetingObservabilityMeetings Prior;

        @yu2(name = "rescue")
        public static final LabelRuleGetMeetingObservabilityMeetings Rescue;

        @yu2(name = "roster_calendar")
        public static final LabelRuleGetMeetingObservabilityMeetings RosterCalendar;

        @yu2(name = "roster_other")
        public static final LabelRuleGetMeetingObservabilityMeetings RosterOther;

        @yu2(name = "system_content_attendee")
        public static final LabelRuleGetMeetingObservabilityMeetings SystemContentAttendee;

        @yu2(name = "unknown")
        public static final LabelRuleGetMeetingObservabilityMeetings Unknown;

        /* renamed from: e */
        public static final /* synthetic */ LabelRuleGetMeetingObservabilityMeetings[] f13087e;

        /* renamed from: d */
        public final String f13088d;

        static {
            LabelRuleGetMeetingObservabilityMeetings labelRuleGetMeetingObservabilityMeetings = new LabelRuleGetMeetingObservabilityMeetings("Dom", 0, "dom");
            Dom = labelRuleGetMeetingObservabilityMeetings;
            LabelRuleGetMeetingObservabilityMeetings labelRuleGetMeetingObservabilityMeetings2 = new LabelRuleGetMeetingObservabilityMeetings("DomContested", 1, "dom_contested");
            DomContested = labelRuleGetMeetingObservabilityMeetings2;
            LabelRuleGetMeetingObservabilityMeetings labelRuleGetMeetingObservabilityMeetings3 = new LabelRuleGetMeetingObservabilityMeetings("Rescue", 2, "rescue");
            Rescue = labelRuleGetMeetingObservabilityMeetings3;
            LabelRuleGetMeetingObservabilityMeetings labelRuleGetMeetingObservabilityMeetings4 = new LabelRuleGetMeetingObservabilityMeetings("MicContentOwner", 3, "mic_content_owner");
            MicContentOwner = labelRuleGetMeetingObservabilityMeetings4;
            LabelRuleGetMeetingObservabilityMeetings labelRuleGetMeetingObservabilityMeetings5 = new LabelRuleGetMeetingObservabilityMeetings("MicSoleSpeakerOwner", 4, "mic_sole_speaker_owner");
            MicSoleSpeakerOwner = labelRuleGetMeetingObservabilityMeetings5;
            LabelRuleGetMeetingObservabilityMeetings labelRuleGetMeetingObservabilityMeetings6 = new LabelRuleGetMeetingObservabilityMeetings("SystemContentAttendee", 5, "system_content_attendee");
            SystemContentAttendee = labelRuleGetMeetingObservabilityMeetings6;
            LabelRuleGetMeetingObservabilityMeetings labelRuleGetMeetingObservabilityMeetings7 = new LabelRuleGetMeetingObservabilityMeetings("PairedSoleAttendee", 6, "paired_sole_attendee");
            PairedSoleAttendee = labelRuleGetMeetingObservabilityMeetings7;
            LabelRuleGetMeetingObservabilityMeetings labelRuleGetMeetingObservabilityMeetings8 = new LabelRuleGetMeetingObservabilityMeetings("RosterCalendar", 7, "roster_calendar");
            RosterCalendar = labelRuleGetMeetingObservabilityMeetings8;
            LabelRuleGetMeetingObservabilityMeetings labelRuleGetMeetingObservabilityMeetings9 = new LabelRuleGetMeetingObservabilityMeetings("RosterOther", 8, "roster_other");
            RosterOther = labelRuleGetMeetingObservabilityMeetings9;
            LabelRuleGetMeetingObservabilityMeetings labelRuleGetMeetingObservabilityMeetings10 = new LabelRuleGetMeetingObservabilityMeetings("NamingLinkCalendar", 9, "naming_link_calendar");
            NamingLinkCalendar = labelRuleGetMeetingObservabilityMeetings10;
            LabelRuleGetMeetingObservabilityMeetings labelRuleGetMeetingObservabilityMeetings11 = new LabelRuleGetMeetingObservabilityMeetings("NamingLinkOther", 10, "naming_link_other");
            NamingLinkOther = labelRuleGetMeetingObservabilityMeetings11;
            LabelRuleGetMeetingObservabilityMeetings labelRuleGetMeetingObservabilityMeetings12 = new LabelRuleGetMeetingObservabilityMeetings("NamingCreated", 11, "naming_created");
            NamingCreated = labelRuleGetMeetingObservabilityMeetings12;
            LabelRuleGetMeetingObservabilityMeetings labelRuleGetMeetingObservabilityMeetings13 = new LabelRuleGetMeetingObservabilityMeetings("Prior", 12, "prior");
            Prior = labelRuleGetMeetingObservabilityMeetings13;
            LabelRuleGetMeetingObservabilityMeetings labelRuleGetMeetingObservabilityMeetings14 = new LabelRuleGetMeetingObservabilityMeetings("Unknown", 13, "unknown");
            Unknown = labelRuleGetMeetingObservabilityMeetings14;
            LabelRuleGetMeetingObservabilityMeetings[] labelRuleGetMeetingObservabilityMeetingsArr = {labelRuleGetMeetingObservabilityMeetings, labelRuleGetMeetingObservabilityMeetings2, labelRuleGetMeetingObservabilityMeetings3, labelRuleGetMeetingObservabilityMeetings4, labelRuleGetMeetingObservabilityMeetings5, labelRuleGetMeetingObservabilityMeetings6, labelRuleGetMeetingObservabilityMeetings7, labelRuleGetMeetingObservabilityMeetings8, labelRuleGetMeetingObservabilityMeetings9, labelRuleGetMeetingObservabilityMeetings10, labelRuleGetMeetingObservabilityMeetings11, labelRuleGetMeetingObservabilityMeetings12, labelRuleGetMeetingObservabilityMeetings13, labelRuleGetMeetingObservabilityMeetings14};
            f13087e = labelRuleGetMeetingObservabilityMeetingsArr;
            AbstractC3261a.m14855a(labelRuleGetMeetingObservabilityMeetingsArr);
        }

        public LabelRuleGetMeetingObservabilityMeetings(String str, int i, String str2) {
            this.f13088d = str2;
        }

        public static LabelRuleGetMeetingObservabilityMeetings valueOf(String str) {
            return (LabelRuleGetMeetingObservabilityMeetings) Enum.valueOf(LabelRuleGetMeetingObservabilityMeetings.class, str);
        }

        public static LabelRuleGetMeetingObservabilityMeetings[] values() {
            return (LabelRuleGetMeetingObservabilityMeetings[]) f13087e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13088d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$LabelSourceGetMeetingObservabilityMeetings;", "", "Ax", "Channel", "Llm", "Unnamed", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class LabelSourceGetMeetingObservabilityMeetings {

        /* renamed from: Ax */
        @yu2(name = "ax")
        public static final LabelSourceGetMeetingObservabilityMeetings f13089Ax;

        @yu2(name = AppsFlyerProperties.CHANNEL)
        public static final LabelSourceGetMeetingObservabilityMeetings Channel;

        @yu2(name = "llm")
        public static final LabelSourceGetMeetingObservabilityMeetings Llm;

        @yu2(name = "unnamed")
        public static final LabelSourceGetMeetingObservabilityMeetings Unnamed;

        /* renamed from: e */
        public static final /* synthetic */ LabelSourceGetMeetingObservabilityMeetings[] f13090e;

        /* renamed from: d */
        public final String f13091d;

        static {
            LabelSourceGetMeetingObservabilityMeetings labelSourceGetMeetingObservabilityMeetings = new LabelSourceGetMeetingObservabilityMeetings("Ax", 0, "ax");
            f13089Ax = labelSourceGetMeetingObservabilityMeetings;
            LabelSourceGetMeetingObservabilityMeetings labelSourceGetMeetingObservabilityMeetings2 = new LabelSourceGetMeetingObservabilityMeetings("Channel", 1, AppsFlyerProperties.CHANNEL);
            Channel = labelSourceGetMeetingObservabilityMeetings2;
            LabelSourceGetMeetingObservabilityMeetings labelSourceGetMeetingObservabilityMeetings3 = new LabelSourceGetMeetingObservabilityMeetings("Llm", 2, "llm");
            Llm = labelSourceGetMeetingObservabilityMeetings3;
            LabelSourceGetMeetingObservabilityMeetings labelSourceGetMeetingObservabilityMeetings4 = new LabelSourceGetMeetingObservabilityMeetings("Unnamed", 3, "unnamed");
            Unnamed = labelSourceGetMeetingObservabilityMeetings4;
            LabelSourceGetMeetingObservabilityMeetings[] labelSourceGetMeetingObservabilityMeetingsArr = {labelSourceGetMeetingObservabilityMeetings, labelSourceGetMeetingObservabilityMeetings2, labelSourceGetMeetingObservabilityMeetings3, labelSourceGetMeetingObservabilityMeetings4};
            f13090e = labelSourceGetMeetingObservabilityMeetingsArr;
            AbstractC3261a.m14855a(labelSourceGetMeetingObservabilityMeetingsArr);
        }

        public LabelSourceGetMeetingObservabilityMeetings(String str, int i, String str2) {
            this.f13091d = str2;
        }

        public static LabelSourceGetMeetingObservabilityMeetings valueOf(String str) {
            return (LabelSourceGetMeetingObservabilityMeetings) Enum.valueOf(LabelSourceGetMeetingObservabilityMeetings.class, str);
        }

        public static LabelSourceGetMeetingObservabilityMeetings[] values() {
            return (LabelSourceGetMeetingObservabilityMeetings[]) f13090e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13091d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetMeetingObservability;", "", "Macos", "Windows", "Ios", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class OsGetMeetingObservability {

        @yu2(name = "ios")
        public static final OsGetMeetingObservability Ios;

        @yu2(name = "macos")
        public static final OsGetMeetingObservability Macos;

        @yu2(name = "unknown")
        public static final OsGetMeetingObservability Unknown;

        @yu2(name = "windows")
        public static final OsGetMeetingObservability Windows;

        /* renamed from: e */
        public static final /* synthetic */ OsGetMeetingObservability[] f13092e;

        /* renamed from: d */
        public final String f13093d;

        static {
            OsGetMeetingObservability osGetMeetingObservability = new OsGetMeetingObservability("Macos", 0, "macos");
            Macos = osGetMeetingObservability;
            OsGetMeetingObservability osGetMeetingObservability2 = new OsGetMeetingObservability("Windows", 1, "windows");
            Windows = osGetMeetingObservability2;
            OsGetMeetingObservability osGetMeetingObservability3 = new OsGetMeetingObservability("Ios", 2, "ios");
            Ios = osGetMeetingObservability3;
            OsGetMeetingObservability osGetMeetingObservability4 = new OsGetMeetingObservability("Unknown", 3, "unknown");
            Unknown = osGetMeetingObservability4;
            OsGetMeetingObservability[] osGetMeetingObservabilityArr = {osGetMeetingObservability, osGetMeetingObservability2, osGetMeetingObservability3, osGetMeetingObservability4};
            f13092e = osGetMeetingObservabilityArr;
            AbstractC3261a.m14855a(osGetMeetingObservabilityArr);
        }

        public OsGetMeetingObservability(String str, int i, String str2) {
            this.f13093d = str2;
        }

        public static OsGetMeetingObservability valueOf(String str) {
            return (OsGetMeetingObservability) Enum.valueOf(OsGetMeetingObservability.class, str);
        }

        public static OsGetMeetingObservability[] values() {
            return (OsGetMeetingObservability[]) f13092e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13093d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetMeetingObservabilityCohorts;", "", "Macos", "Windows", "Ios", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class OsGetMeetingObservabilityCohorts {

        @yu2(name = "ios")
        public static final OsGetMeetingObservabilityCohorts Ios;

        @yu2(name = "macos")
        public static final OsGetMeetingObservabilityCohorts Macos;

        @yu2(name = "unknown")
        public static final OsGetMeetingObservabilityCohorts Unknown;

        @yu2(name = "windows")
        public static final OsGetMeetingObservabilityCohorts Windows;

        /* renamed from: e */
        public static final /* synthetic */ OsGetMeetingObservabilityCohorts[] f13094e;

        /* renamed from: d */
        public final String f13095d;

        static {
            OsGetMeetingObservabilityCohorts osGetMeetingObservabilityCohorts = new OsGetMeetingObservabilityCohorts("Macos", 0, "macos");
            Macos = osGetMeetingObservabilityCohorts;
            OsGetMeetingObservabilityCohorts osGetMeetingObservabilityCohorts2 = new OsGetMeetingObservabilityCohorts("Windows", 1, "windows");
            Windows = osGetMeetingObservabilityCohorts2;
            OsGetMeetingObservabilityCohorts osGetMeetingObservabilityCohorts3 = new OsGetMeetingObservabilityCohorts("Ios", 2, "ios");
            Ios = osGetMeetingObservabilityCohorts3;
            OsGetMeetingObservabilityCohorts osGetMeetingObservabilityCohorts4 = new OsGetMeetingObservabilityCohorts("Unknown", 3, "unknown");
            Unknown = osGetMeetingObservabilityCohorts4;
            OsGetMeetingObservabilityCohorts[] osGetMeetingObservabilityCohortsArr = {osGetMeetingObservabilityCohorts, osGetMeetingObservabilityCohorts2, osGetMeetingObservabilityCohorts3, osGetMeetingObservabilityCohorts4};
            f13094e = osGetMeetingObservabilityCohortsArr;
            AbstractC3261a.m14855a(osGetMeetingObservabilityCohortsArr);
        }

        public OsGetMeetingObservabilityCohorts(String str, int i, String str2) {
            this.f13095d = str2;
        }

        public static OsGetMeetingObservabilityCohorts valueOf(String str) {
            return (OsGetMeetingObservabilityCohorts) Enum.valueOf(OsGetMeetingObservabilityCohorts.class, str);
        }

        public static OsGetMeetingObservabilityCohorts[] values() {
            return (OsGetMeetingObservabilityCohorts[]) f13094e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13095d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetMeetingObservabilityMeetings;", "", "Macos", "Windows", "Ios", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class OsGetMeetingObservabilityMeetings {

        @yu2(name = "ios")
        public static final OsGetMeetingObservabilityMeetings Ios;

        @yu2(name = "macos")
        public static final OsGetMeetingObservabilityMeetings Macos;

        @yu2(name = "unknown")
        public static final OsGetMeetingObservabilityMeetings Unknown;

        @yu2(name = "windows")
        public static final OsGetMeetingObservabilityMeetings Windows;

        /* renamed from: e */
        public static final /* synthetic */ OsGetMeetingObservabilityMeetings[] f13096e;

        /* renamed from: d */
        public final String f13097d;

        static {
            OsGetMeetingObservabilityMeetings osGetMeetingObservabilityMeetings = new OsGetMeetingObservabilityMeetings("Macos", 0, "macos");
            Macos = osGetMeetingObservabilityMeetings;
            OsGetMeetingObservabilityMeetings osGetMeetingObservabilityMeetings2 = new OsGetMeetingObservabilityMeetings("Windows", 1, "windows");
            Windows = osGetMeetingObservabilityMeetings2;
            OsGetMeetingObservabilityMeetings osGetMeetingObservabilityMeetings3 = new OsGetMeetingObservabilityMeetings("Ios", 2, "ios");
            Ios = osGetMeetingObservabilityMeetings3;
            OsGetMeetingObservabilityMeetings osGetMeetingObservabilityMeetings4 = new OsGetMeetingObservabilityMeetings("Unknown", 3, "unknown");
            Unknown = osGetMeetingObservabilityMeetings4;
            OsGetMeetingObservabilityMeetings[] osGetMeetingObservabilityMeetingsArr = {osGetMeetingObservabilityMeetings, osGetMeetingObservabilityMeetings2, osGetMeetingObservabilityMeetings3, osGetMeetingObservabilityMeetings4};
            f13096e = osGetMeetingObservabilityMeetingsArr;
            AbstractC3261a.m14855a(osGetMeetingObservabilityMeetingsArr);
        }

        public OsGetMeetingObservabilityMeetings(String str, int i, String str2) {
            this.f13097d = str2;
        }

        public static OsGetMeetingObservabilityMeetings valueOf(String str) {
            return (OsGetMeetingObservabilityMeetings) Enum.valueOf(OsGetMeetingObservabilityMeetings.class, str);
        }

        public static OsGetMeetingObservabilityMeetings[] values() {
            return (OsGetMeetingObservabilityMeetings[]) f13096e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13097d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetMeetingObservabilityTrend;", "", "Macos", "Windows", "Ios", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class OsGetMeetingObservabilityTrend {

        @yu2(name = "ios")
        public static final OsGetMeetingObservabilityTrend Ios;

        @yu2(name = "macos")
        public static final OsGetMeetingObservabilityTrend Macos;

        @yu2(name = "unknown")
        public static final OsGetMeetingObservabilityTrend Unknown;

        @yu2(name = "windows")
        public static final OsGetMeetingObservabilityTrend Windows;

        /* renamed from: e */
        public static final /* synthetic */ OsGetMeetingObservabilityTrend[] f13098e;

        /* renamed from: d */
        public final String f13099d;

        static {
            OsGetMeetingObservabilityTrend osGetMeetingObservabilityTrend = new OsGetMeetingObservabilityTrend("Macos", 0, "macos");
            Macos = osGetMeetingObservabilityTrend;
            OsGetMeetingObservabilityTrend osGetMeetingObservabilityTrend2 = new OsGetMeetingObservabilityTrend("Windows", 1, "windows");
            Windows = osGetMeetingObservabilityTrend2;
            OsGetMeetingObservabilityTrend osGetMeetingObservabilityTrend3 = new OsGetMeetingObservabilityTrend("Ios", 2, "ios");
            Ios = osGetMeetingObservabilityTrend3;
            OsGetMeetingObservabilityTrend osGetMeetingObservabilityTrend4 = new OsGetMeetingObservabilityTrend("Unknown", 3, "unknown");
            Unknown = osGetMeetingObservabilityTrend4;
            OsGetMeetingObservabilityTrend[] osGetMeetingObservabilityTrendArr = {osGetMeetingObservabilityTrend, osGetMeetingObservabilityTrend2, osGetMeetingObservabilityTrend3, osGetMeetingObservabilityTrend4};
            f13098e = osGetMeetingObservabilityTrendArr;
            AbstractC3261a.m14855a(osGetMeetingObservabilityTrendArr);
        }

        public OsGetMeetingObservabilityTrend(String str, int i, String str2) {
            this.f13099d = str2;
        }

        public static OsGetMeetingObservabilityTrend valueOf(String str) {
            return (OsGetMeetingObservabilityTrend) Enum.valueOf(OsGetMeetingObservabilityTrend.class, str);
        }

        public static OsGetMeetingObservabilityTrend[] values() {
            return (OsGetMeetingObservabilityTrend[]) f13098e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13099d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetSummaryChipCohorts;", "", "Macos", "Windows", "Ios", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class OsGetSummaryChipCohorts {

        @yu2(name = "ios")
        public static final OsGetSummaryChipCohorts Ios;

        @yu2(name = "macos")
        public static final OsGetSummaryChipCohorts Macos;

        @yu2(name = "unknown")
        public static final OsGetSummaryChipCohorts Unknown;

        @yu2(name = "windows")
        public static final OsGetSummaryChipCohorts Windows;

        /* renamed from: e */
        public static final /* synthetic */ OsGetSummaryChipCohorts[] f13100e;

        /* renamed from: d */
        public final String f13101d;

        static {
            OsGetSummaryChipCohorts osGetSummaryChipCohorts = new OsGetSummaryChipCohorts("Macos", 0, "macos");
            Macos = osGetSummaryChipCohorts;
            OsGetSummaryChipCohorts osGetSummaryChipCohorts2 = new OsGetSummaryChipCohorts("Windows", 1, "windows");
            Windows = osGetSummaryChipCohorts2;
            OsGetSummaryChipCohorts osGetSummaryChipCohorts3 = new OsGetSummaryChipCohorts("Ios", 2, "ios");
            Ios = osGetSummaryChipCohorts3;
            OsGetSummaryChipCohorts osGetSummaryChipCohorts4 = new OsGetSummaryChipCohorts("Unknown", 3, "unknown");
            Unknown = osGetSummaryChipCohorts4;
            OsGetSummaryChipCohorts[] osGetSummaryChipCohortsArr = {osGetSummaryChipCohorts, osGetSummaryChipCohorts2, osGetSummaryChipCohorts3, osGetSummaryChipCohorts4};
            f13100e = osGetSummaryChipCohortsArr;
            AbstractC3261a.m14855a(osGetSummaryChipCohortsArr);
        }

        public OsGetSummaryChipCohorts(String str, int i, String str2) {
            this.f13101d = str2;
        }

        public static OsGetSummaryChipCohorts valueOf(String str) {
            return (OsGetSummaryChipCohorts) Enum.valueOf(OsGetSummaryChipCohorts.class, str);
        }

        public static OsGetSummaryChipCohorts[] values() {
            return (OsGetSummaryChipCohorts[]) f13100e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13101d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetSummaryChipObservability;", "", "Macos", "Windows", "Ios", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class OsGetSummaryChipObservability {

        @yu2(name = "ios")
        public static final OsGetSummaryChipObservability Ios;

        @yu2(name = "macos")
        public static final OsGetSummaryChipObservability Macos;

        @yu2(name = "unknown")
        public static final OsGetSummaryChipObservability Unknown;

        @yu2(name = "windows")
        public static final OsGetSummaryChipObservability Windows;

        /* renamed from: e */
        public static final /* synthetic */ OsGetSummaryChipObservability[] f13102e;

        /* renamed from: d */
        public final String f13103d;

        static {
            OsGetSummaryChipObservability osGetSummaryChipObservability = new OsGetSummaryChipObservability("Macos", 0, "macos");
            Macos = osGetSummaryChipObservability;
            OsGetSummaryChipObservability osGetSummaryChipObservability2 = new OsGetSummaryChipObservability("Windows", 1, "windows");
            Windows = osGetSummaryChipObservability2;
            OsGetSummaryChipObservability osGetSummaryChipObservability3 = new OsGetSummaryChipObservability("Ios", 2, "ios");
            Ios = osGetSummaryChipObservability3;
            OsGetSummaryChipObservability osGetSummaryChipObservability4 = new OsGetSummaryChipObservability("Unknown", 3, "unknown");
            Unknown = osGetSummaryChipObservability4;
            OsGetSummaryChipObservability[] osGetSummaryChipObservabilityArr = {osGetSummaryChipObservability, osGetSummaryChipObservability2, osGetSummaryChipObservability3, osGetSummaryChipObservability4};
            f13102e = osGetSummaryChipObservabilityArr;
            AbstractC3261a.m14855a(osGetSummaryChipObservabilityArr);
        }

        public OsGetSummaryChipObservability(String str, int i, String str2) {
            this.f13103d = str2;
        }

        public static OsGetSummaryChipObservability valueOf(String str) {
            return (OsGetSummaryChipObservability) Enum.valueOf(OsGetSummaryChipObservability.class, str);
        }

        public static OsGetSummaryChipObservability[] values() {
            return (OsGetSummaryChipObservability[]) f13102e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13103d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$OsGetSummaryChipTrend;", "", "Macos", "Windows", "Ios", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class OsGetSummaryChipTrend {

        @yu2(name = "ios")
        public static final OsGetSummaryChipTrend Ios;

        @yu2(name = "macos")
        public static final OsGetSummaryChipTrend Macos;

        @yu2(name = "unknown")
        public static final OsGetSummaryChipTrend Unknown;

        @yu2(name = "windows")
        public static final OsGetSummaryChipTrend Windows;

        /* renamed from: e */
        public static final /* synthetic */ OsGetSummaryChipTrend[] f13104e;

        /* renamed from: d */
        public final String f13105d;

        static {
            OsGetSummaryChipTrend osGetSummaryChipTrend = new OsGetSummaryChipTrend("Macos", 0, "macos");
            Macos = osGetSummaryChipTrend;
            OsGetSummaryChipTrend osGetSummaryChipTrend2 = new OsGetSummaryChipTrend("Windows", 1, "windows");
            Windows = osGetSummaryChipTrend2;
            OsGetSummaryChipTrend osGetSummaryChipTrend3 = new OsGetSummaryChipTrend("Ios", 2, "ios");
            Ios = osGetSummaryChipTrend3;
            OsGetSummaryChipTrend osGetSummaryChipTrend4 = new OsGetSummaryChipTrend("Unknown", 3, "unknown");
            Unknown = osGetSummaryChipTrend4;
            OsGetSummaryChipTrend[] osGetSummaryChipTrendArr = {osGetSummaryChipTrend, osGetSummaryChipTrend2, osGetSummaryChipTrend3, osGetSummaryChipTrend4};
            f13104e = osGetSummaryChipTrendArr;
            AbstractC3261a.m14855a(osGetSummaryChipTrendArr);
        }

        public OsGetSummaryChipTrend(String str, int i, String str2) {
            this.f13105d = str2;
        }

        public static OsGetSummaryChipTrend valueOf(String str) {
            return (OsGetSummaryChipTrend) Enum.valueOf(OsGetSummaryChipTrend.class, str);
        }

        public static OsGetSummaryChipTrend[] values() {
            return (OsGetSummaryChipTrend[]) f13104e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13105d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetMeetingObservability;", "", "Unknown", "_0", "_1", "_2", "_3Minus5", "_6Minus12", "_13Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ParticipantBucketGetMeetingObservability {

        @yu2(name = "unknown")
        public static final ParticipantBucketGetMeetingObservability Unknown;

        /* renamed from: _0 */
        @yu2(name = "0")
        public static final ParticipantBucketGetMeetingObservability f13106_0;

        /* renamed from: _1 */
        @yu2(name = "1")
        public static final ParticipantBucketGetMeetingObservability f13107_1;

        @yu2(name = "13+")
        public static final ParticipantBucketGetMeetingObservability _13Plus;

        /* renamed from: _2 */
        @yu2(name = "2")
        public static final ParticipantBucketGetMeetingObservability f13108_2;

        @yu2(name = "3-5")
        public static final ParticipantBucketGetMeetingObservability _3Minus5;

        @yu2(name = "6-12")
        public static final ParticipantBucketGetMeetingObservability _6Minus12;

        /* renamed from: e */
        public static final /* synthetic */ ParticipantBucketGetMeetingObservability[] f13109e;

        /* renamed from: d */
        public final String f13110d;

        static {
            ParticipantBucketGetMeetingObservability participantBucketGetMeetingObservability = new ParticipantBucketGetMeetingObservability("Unknown", 0, "unknown");
            Unknown = participantBucketGetMeetingObservability;
            ParticipantBucketGetMeetingObservability participantBucketGetMeetingObservability2 = new ParticipantBucketGetMeetingObservability("_0", 1, "0");
            f13106_0 = participantBucketGetMeetingObservability2;
            ParticipantBucketGetMeetingObservability participantBucketGetMeetingObservability3 = new ParticipantBucketGetMeetingObservability("_1", 2, "1");
            f13107_1 = participantBucketGetMeetingObservability3;
            ParticipantBucketGetMeetingObservability participantBucketGetMeetingObservability4 = new ParticipantBucketGetMeetingObservability("_2", 3, "2");
            f13108_2 = participantBucketGetMeetingObservability4;
            ParticipantBucketGetMeetingObservability participantBucketGetMeetingObservability5 = new ParticipantBucketGetMeetingObservability("_3Minus5", 4, "3-5");
            _3Minus5 = participantBucketGetMeetingObservability5;
            ParticipantBucketGetMeetingObservability participantBucketGetMeetingObservability6 = new ParticipantBucketGetMeetingObservability("_6Minus12", 5, "6-12");
            _6Minus12 = participantBucketGetMeetingObservability6;
            ParticipantBucketGetMeetingObservability participantBucketGetMeetingObservability7 = new ParticipantBucketGetMeetingObservability("_13Plus", 6, "13+");
            _13Plus = participantBucketGetMeetingObservability7;
            ParticipantBucketGetMeetingObservability[] participantBucketGetMeetingObservabilityArr = {participantBucketGetMeetingObservability, participantBucketGetMeetingObservability2, participantBucketGetMeetingObservability3, participantBucketGetMeetingObservability4, participantBucketGetMeetingObservability5, participantBucketGetMeetingObservability6, participantBucketGetMeetingObservability7};
            f13109e = participantBucketGetMeetingObservabilityArr;
            AbstractC3261a.m14855a(participantBucketGetMeetingObservabilityArr);
        }

        public ParticipantBucketGetMeetingObservability(String str, int i, String str2) {
            this.f13110d = str2;
        }

        public static ParticipantBucketGetMeetingObservability valueOf(String str) {
            return (ParticipantBucketGetMeetingObservability) Enum.valueOf(ParticipantBucketGetMeetingObservability.class, str);
        }

        public static ParticipantBucketGetMeetingObservability[] values() {
            return (ParticipantBucketGetMeetingObservability[]) f13109e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13110d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetMeetingObservabilityCohorts;", "", "Unknown", "_0", "_1", "_2", "_3Minus5", "_6Minus12", "_13Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ParticipantBucketGetMeetingObservabilityCohorts {

        @yu2(name = "unknown")
        public static final ParticipantBucketGetMeetingObservabilityCohorts Unknown;

        /* renamed from: _0 */
        @yu2(name = "0")
        public static final ParticipantBucketGetMeetingObservabilityCohorts f13111_0;

        /* renamed from: _1 */
        @yu2(name = "1")
        public static final ParticipantBucketGetMeetingObservabilityCohorts f13112_1;

        @yu2(name = "13+")
        public static final ParticipantBucketGetMeetingObservabilityCohorts _13Plus;

        /* renamed from: _2 */
        @yu2(name = "2")
        public static final ParticipantBucketGetMeetingObservabilityCohorts f13113_2;

        @yu2(name = "3-5")
        public static final ParticipantBucketGetMeetingObservabilityCohorts _3Minus5;

        @yu2(name = "6-12")
        public static final ParticipantBucketGetMeetingObservabilityCohorts _6Minus12;

        /* renamed from: e */
        public static final /* synthetic */ ParticipantBucketGetMeetingObservabilityCohorts[] f13114e;

        /* renamed from: d */
        public final String f13115d;

        static {
            ParticipantBucketGetMeetingObservabilityCohorts participantBucketGetMeetingObservabilityCohorts = new ParticipantBucketGetMeetingObservabilityCohorts("Unknown", 0, "unknown");
            Unknown = participantBucketGetMeetingObservabilityCohorts;
            ParticipantBucketGetMeetingObservabilityCohorts participantBucketGetMeetingObservabilityCohorts2 = new ParticipantBucketGetMeetingObservabilityCohorts("_0", 1, "0");
            f13111_0 = participantBucketGetMeetingObservabilityCohorts2;
            ParticipantBucketGetMeetingObservabilityCohorts participantBucketGetMeetingObservabilityCohorts3 = new ParticipantBucketGetMeetingObservabilityCohorts("_1", 2, "1");
            f13112_1 = participantBucketGetMeetingObservabilityCohorts3;
            ParticipantBucketGetMeetingObservabilityCohorts participantBucketGetMeetingObservabilityCohorts4 = new ParticipantBucketGetMeetingObservabilityCohorts("_2", 3, "2");
            f13113_2 = participantBucketGetMeetingObservabilityCohorts4;
            ParticipantBucketGetMeetingObservabilityCohorts participantBucketGetMeetingObservabilityCohorts5 = new ParticipantBucketGetMeetingObservabilityCohorts("_3Minus5", 4, "3-5");
            _3Minus5 = participantBucketGetMeetingObservabilityCohorts5;
            ParticipantBucketGetMeetingObservabilityCohorts participantBucketGetMeetingObservabilityCohorts6 = new ParticipantBucketGetMeetingObservabilityCohorts("_6Minus12", 5, "6-12");
            _6Minus12 = participantBucketGetMeetingObservabilityCohorts6;
            ParticipantBucketGetMeetingObservabilityCohorts participantBucketGetMeetingObservabilityCohorts7 = new ParticipantBucketGetMeetingObservabilityCohorts("_13Plus", 6, "13+");
            _13Plus = participantBucketGetMeetingObservabilityCohorts7;
            ParticipantBucketGetMeetingObservabilityCohorts[] participantBucketGetMeetingObservabilityCohortsArr = {participantBucketGetMeetingObservabilityCohorts, participantBucketGetMeetingObservabilityCohorts2, participantBucketGetMeetingObservabilityCohorts3, participantBucketGetMeetingObservabilityCohorts4, participantBucketGetMeetingObservabilityCohorts5, participantBucketGetMeetingObservabilityCohorts6, participantBucketGetMeetingObservabilityCohorts7};
            f13114e = participantBucketGetMeetingObservabilityCohortsArr;
            AbstractC3261a.m14855a(participantBucketGetMeetingObservabilityCohortsArr);
        }

        public ParticipantBucketGetMeetingObservabilityCohorts(String str, int i, String str2) {
            this.f13115d = str2;
        }

        public static ParticipantBucketGetMeetingObservabilityCohorts valueOf(String str) {
            return (ParticipantBucketGetMeetingObservabilityCohorts) Enum.valueOf(ParticipantBucketGetMeetingObservabilityCohorts.class, str);
        }

        public static ParticipantBucketGetMeetingObservabilityCohorts[] values() {
            return (ParticipantBucketGetMeetingObservabilityCohorts[]) f13114e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13115d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetMeetingObservabilityMeetings;", "", "Unknown", "_0", "_1", "_2", "_3Minus5", "_6Minus12", "_13Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ParticipantBucketGetMeetingObservabilityMeetings {

        @yu2(name = "unknown")
        public static final ParticipantBucketGetMeetingObservabilityMeetings Unknown;

        /* renamed from: _0 */
        @yu2(name = "0")
        public static final ParticipantBucketGetMeetingObservabilityMeetings f13116_0;

        /* renamed from: _1 */
        @yu2(name = "1")
        public static final ParticipantBucketGetMeetingObservabilityMeetings f13117_1;

        @yu2(name = "13+")
        public static final ParticipantBucketGetMeetingObservabilityMeetings _13Plus;

        /* renamed from: _2 */
        @yu2(name = "2")
        public static final ParticipantBucketGetMeetingObservabilityMeetings f13118_2;

        @yu2(name = "3-5")
        public static final ParticipantBucketGetMeetingObservabilityMeetings _3Minus5;

        @yu2(name = "6-12")
        public static final ParticipantBucketGetMeetingObservabilityMeetings _6Minus12;

        /* renamed from: e */
        public static final /* synthetic */ ParticipantBucketGetMeetingObservabilityMeetings[] f13119e;

        /* renamed from: d */
        public final String f13120d;

        static {
            ParticipantBucketGetMeetingObservabilityMeetings participantBucketGetMeetingObservabilityMeetings = new ParticipantBucketGetMeetingObservabilityMeetings("Unknown", 0, "unknown");
            Unknown = participantBucketGetMeetingObservabilityMeetings;
            ParticipantBucketGetMeetingObservabilityMeetings participantBucketGetMeetingObservabilityMeetings2 = new ParticipantBucketGetMeetingObservabilityMeetings("_0", 1, "0");
            f13116_0 = participantBucketGetMeetingObservabilityMeetings2;
            ParticipantBucketGetMeetingObservabilityMeetings participantBucketGetMeetingObservabilityMeetings3 = new ParticipantBucketGetMeetingObservabilityMeetings("_1", 2, "1");
            f13117_1 = participantBucketGetMeetingObservabilityMeetings3;
            ParticipantBucketGetMeetingObservabilityMeetings participantBucketGetMeetingObservabilityMeetings4 = new ParticipantBucketGetMeetingObservabilityMeetings("_2", 3, "2");
            f13118_2 = participantBucketGetMeetingObservabilityMeetings4;
            ParticipantBucketGetMeetingObservabilityMeetings participantBucketGetMeetingObservabilityMeetings5 = new ParticipantBucketGetMeetingObservabilityMeetings("_3Minus5", 4, "3-5");
            _3Minus5 = participantBucketGetMeetingObservabilityMeetings5;
            ParticipantBucketGetMeetingObservabilityMeetings participantBucketGetMeetingObservabilityMeetings6 = new ParticipantBucketGetMeetingObservabilityMeetings("_6Minus12", 5, "6-12");
            _6Minus12 = participantBucketGetMeetingObservabilityMeetings6;
            ParticipantBucketGetMeetingObservabilityMeetings participantBucketGetMeetingObservabilityMeetings7 = new ParticipantBucketGetMeetingObservabilityMeetings("_13Plus", 6, "13+");
            _13Plus = participantBucketGetMeetingObservabilityMeetings7;
            ParticipantBucketGetMeetingObservabilityMeetings[] participantBucketGetMeetingObservabilityMeetingsArr = {participantBucketGetMeetingObservabilityMeetings, participantBucketGetMeetingObservabilityMeetings2, participantBucketGetMeetingObservabilityMeetings3, participantBucketGetMeetingObservabilityMeetings4, participantBucketGetMeetingObservabilityMeetings5, participantBucketGetMeetingObservabilityMeetings6, participantBucketGetMeetingObservabilityMeetings7};
            f13119e = participantBucketGetMeetingObservabilityMeetingsArr;
            AbstractC3261a.m14855a(participantBucketGetMeetingObservabilityMeetingsArr);
        }

        public ParticipantBucketGetMeetingObservabilityMeetings(String str, int i, String str2) {
            this.f13120d = str2;
        }

        public static ParticipantBucketGetMeetingObservabilityMeetings valueOf(String str) {
            return (ParticipantBucketGetMeetingObservabilityMeetings) Enum.valueOf(ParticipantBucketGetMeetingObservabilityMeetings.class, str);
        }

        public static ParticipantBucketGetMeetingObservabilityMeetings[] values() {
            return (ParticipantBucketGetMeetingObservabilityMeetings[]) f13119e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13120d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetMeetingObservabilityTrend;", "", "Unknown", "_0", "_1", "_2", "_3Minus5", "_6Minus12", "_13Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ParticipantBucketGetMeetingObservabilityTrend {

        @yu2(name = "unknown")
        public static final ParticipantBucketGetMeetingObservabilityTrend Unknown;

        /* renamed from: _0 */
        @yu2(name = "0")
        public static final ParticipantBucketGetMeetingObservabilityTrend f13121_0;

        /* renamed from: _1 */
        @yu2(name = "1")
        public static final ParticipantBucketGetMeetingObservabilityTrend f13122_1;

        @yu2(name = "13+")
        public static final ParticipantBucketGetMeetingObservabilityTrend _13Plus;

        /* renamed from: _2 */
        @yu2(name = "2")
        public static final ParticipantBucketGetMeetingObservabilityTrend f13123_2;

        @yu2(name = "3-5")
        public static final ParticipantBucketGetMeetingObservabilityTrend _3Minus5;

        @yu2(name = "6-12")
        public static final ParticipantBucketGetMeetingObservabilityTrend _6Minus12;

        /* renamed from: e */
        public static final /* synthetic */ ParticipantBucketGetMeetingObservabilityTrend[] f13124e;

        /* renamed from: d */
        public final String f13125d;

        static {
            ParticipantBucketGetMeetingObservabilityTrend participantBucketGetMeetingObservabilityTrend = new ParticipantBucketGetMeetingObservabilityTrend("Unknown", 0, "unknown");
            Unknown = participantBucketGetMeetingObservabilityTrend;
            ParticipantBucketGetMeetingObservabilityTrend participantBucketGetMeetingObservabilityTrend2 = new ParticipantBucketGetMeetingObservabilityTrend("_0", 1, "0");
            f13121_0 = participantBucketGetMeetingObservabilityTrend2;
            ParticipantBucketGetMeetingObservabilityTrend participantBucketGetMeetingObservabilityTrend3 = new ParticipantBucketGetMeetingObservabilityTrend("_1", 2, "1");
            f13122_1 = participantBucketGetMeetingObservabilityTrend3;
            ParticipantBucketGetMeetingObservabilityTrend participantBucketGetMeetingObservabilityTrend4 = new ParticipantBucketGetMeetingObservabilityTrend("_2", 3, "2");
            f13123_2 = participantBucketGetMeetingObservabilityTrend4;
            ParticipantBucketGetMeetingObservabilityTrend participantBucketGetMeetingObservabilityTrend5 = new ParticipantBucketGetMeetingObservabilityTrend("_3Minus5", 4, "3-5");
            _3Minus5 = participantBucketGetMeetingObservabilityTrend5;
            ParticipantBucketGetMeetingObservabilityTrend participantBucketGetMeetingObservabilityTrend6 = new ParticipantBucketGetMeetingObservabilityTrend("_6Minus12", 5, "6-12");
            _6Minus12 = participantBucketGetMeetingObservabilityTrend6;
            ParticipantBucketGetMeetingObservabilityTrend participantBucketGetMeetingObservabilityTrend7 = new ParticipantBucketGetMeetingObservabilityTrend("_13Plus", 6, "13+");
            _13Plus = participantBucketGetMeetingObservabilityTrend7;
            ParticipantBucketGetMeetingObservabilityTrend[] participantBucketGetMeetingObservabilityTrendArr = {participantBucketGetMeetingObservabilityTrend, participantBucketGetMeetingObservabilityTrend2, participantBucketGetMeetingObservabilityTrend3, participantBucketGetMeetingObservabilityTrend4, participantBucketGetMeetingObservabilityTrend5, participantBucketGetMeetingObservabilityTrend6, participantBucketGetMeetingObservabilityTrend7};
            f13124e = participantBucketGetMeetingObservabilityTrendArr;
            AbstractC3261a.m14855a(participantBucketGetMeetingObservabilityTrendArr);
        }

        public ParticipantBucketGetMeetingObservabilityTrend(String str, int i, String str2) {
            this.f13125d = str2;
        }

        public static ParticipantBucketGetMeetingObservabilityTrend valueOf(String str) {
            return (ParticipantBucketGetMeetingObservabilityTrend) Enum.valueOf(ParticipantBucketGetMeetingObservabilityTrend.class, str);
        }

        public static ParticipantBucketGetMeetingObservabilityTrend[] values() {
            return (ParticipantBucketGetMeetingObservabilityTrend[]) f13124e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13125d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetSummaryChipCohorts;", "", "Unknown", "_0", "_1", "_2", "_3Minus5", "_6Minus12", "_13Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ParticipantBucketGetSummaryChipCohorts {

        @yu2(name = "unknown")
        public static final ParticipantBucketGetSummaryChipCohorts Unknown;

        /* renamed from: _0 */
        @yu2(name = "0")
        public static final ParticipantBucketGetSummaryChipCohorts f13126_0;

        /* renamed from: _1 */
        @yu2(name = "1")
        public static final ParticipantBucketGetSummaryChipCohorts f13127_1;

        @yu2(name = "13+")
        public static final ParticipantBucketGetSummaryChipCohorts _13Plus;

        /* renamed from: _2 */
        @yu2(name = "2")
        public static final ParticipantBucketGetSummaryChipCohorts f13128_2;

        @yu2(name = "3-5")
        public static final ParticipantBucketGetSummaryChipCohorts _3Minus5;

        @yu2(name = "6-12")
        public static final ParticipantBucketGetSummaryChipCohorts _6Minus12;

        /* renamed from: e */
        public static final /* synthetic */ ParticipantBucketGetSummaryChipCohorts[] f13129e;

        /* renamed from: d */
        public final String f13130d;

        static {
            ParticipantBucketGetSummaryChipCohorts participantBucketGetSummaryChipCohorts = new ParticipantBucketGetSummaryChipCohorts("Unknown", 0, "unknown");
            Unknown = participantBucketGetSummaryChipCohorts;
            ParticipantBucketGetSummaryChipCohorts participantBucketGetSummaryChipCohorts2 = new ParticipantBucketGetSummaryChipCohorts("_0", 1, "0");
            f13126_0 = participantBucketGetSummaryChipCohorts2;
            ParticipantBucketGetSummaryChipCohorts participantBucketGetSummaryChipCohorts3 = new ParticipantBucketGetSummaryChipCohorts("_1", 2, "1");
            f13127_1 = participantBucketGetSummaryChipCohorts3;
            ParticipantBucketGetSummaryChipCohorts participantBucketGetSummaryChipCohorts4 = new ParticipantBucketGetSummaryChipCohorts("_2", 3, "2");
            f13128_2 = participantBucketGetSummaryChipCohorts4;
            ParticipantBucketGetSummaryChipCohorts participantBucketGetSummaryChipCohorts5 = new ParticipantBucketGetSummaryChipCohorts("_3Minus5", 4, "3-5");
            _3Minus5 = participantBucketGetSummaryChipCohorts5;
            ParticipantBucketGetSummaryChipCohorts participantBucketGetSummaryChipCohorts6 = new ParticipantBucketGetSummaryChipCohorts("_6Minus12", 5, "6-12");
            _6Minus12 = participantBucketGetSummaryChipCohorts6;
            ParticipantBucketGetSummaryChipCohorts participantBucketGetSummaryChipCohorts7 = new ParticipantBucketGetSummaryChipCohorts("_13Plus", 6, "13+");
            _13Plus = participantBucketGetSummaryChipCohorts7;
            ParticipantBucketGetSummaryChipCohorts[] participantBucketGetSummaryChipCohortsArr = {participantBucketGetSummaryChipCohorts, participantBucketGetSummaryChipCohorts2, participantBucketGetSummaryChipCohorts3, participantBucketGetSummaryChipCohorts4, participantBucketGetSummaryChipCohorts5, participantBucketGetSummaryChipCohorts6, participantBucketGetSummaryChipCohorts7};
            f13129e = participantBucketGetSummaryChipCohortsArr;
            AbstractC3261a.m14855a(participantBucketGetSummaryChipCohortsArr);
        }

        public ParticipantBucketGetSummaryChipCohorts(String str, int i, String str2) {
            this.f13130d = str2;
        }

        public static ParticipantBucketGetSummaryChipCohorts valueOf(String str) {
            return (ParticipantBucketGetSummaryChipCohorts) Enum.valueOf(ParticipantBucketGetSummaryChipCohorts.class, str);
        }

        public static ParticipantBucketGetSummaryChipCohorts[] values() {
            return (ParticipantBucketGetSummaryChipCohorts[]) f13129e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13130d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetSummaryChipObservability;", "", "Unknown", "_0", "_1", "_2", "_3Minus5", "_6Minus12", "_13Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ParticipantBucketGetSummaryChipObservability {

        @yu2(name = "unknown")
        public static final ParticipantBucketGetSummaryChipObservability Unknown;

        /* renamed from: _0 */
        @yu2(name = "0")
        public static final ParticipantBucketGetSummaryChipObservability f13131_0;

        /* renamed from: _1 */
        @yu2(name = "1")
        public static final ParticipantBucketGetSummaryChipObservability f13132_1;

        @yu2(name = "13+")
        public static final ParticipantBucketGetSummaryChipObservability _13Plus;

        /* renamed from: _2 */
        @yu2(name = "2")
        public static final ParticipantBucketGetSummaryChipObservability f13133_2;

        @yu2(name = "3-5")
        public static final ParticipantBucketGetSummaryChipObservability _3Minus5;

        @yu2(name = "6-12")
        public static final ParticipantBucketGetSummaryChipObservability _6Minus12;

        /* renamed from: e */
        public static final /* synthetic */ ParticipantBucketGetSummaryChipObservability[] f13134e;

        /* renamed from: d */
        public final String f13135d;

        static {
            ParticipantBucketGetSummaryChipObservability participantBucketGetSummaryChipObservability = new ParticipantBucketGetSummaryChipObservability("Unknown", 0, "unknown");
            Unknown = participantBucketGetSummaryChipObservability;
            ParticipantBucketGetSummaryChipObservability participantBucketGetSummaryChipObservability2 = new ParticipantBucketGetSummaryChipObservability("_0", 1, "0");
            f13131_0 = participantBucketGetSummaryChipObservability2;
            ParticipantBucketGetSummaryChipObservability participantBucketGetSummaryChipObservability3 = new ParticipantBucketGetSummaryChipObservability("_1", 2, "1");
            f13132_1 = participantBucketGetSummaryChipObservability3;
            ParticipantBucketGetSummaryChipObservability participantBucketGetSummaryChipObservability4 = new ParticipantBucketGetSummaryChipObservability("_2", 3, "2");
            f13133_2 = participantBucketGetSummaryChipObservability4;
            ParticipantBucketGetSummaryChipObservability participantBucketGetSummaryChipObservability5 = new ParticipantBucketGetSummaryChipObservability("_3Minus5", 4, "3-5");
            _3Minus5 = participantBucketGetSummaryChipObservability5;
            ParticipantBucketGetSummaryChipObservability participantBucketGetSummaryChipObservability6 = new ParticipantBucketGetSummaryChipObservability("_6Minus12", 5, "6-12");
            _6Minus12 = participantBucketGetSummaryChipObservability6;
            ParticipantBucketGetSummaryChipObservability participantBucketGetSummaryChipObservability7 = new ParticipantBucketGetSummaryChipObservability("_13Plus", 6, "13+");
            _13Plus = participantBucketGetSummaryChipObservability7;
            ParticipantBucketGetSummaryChipObservability[] participantBucketGetSummaryChipObservabilityArr = {participantBucketGetSummaryChipObservability, participantBucketGetSummaryChipObservability2, participantBucketGetSummaryChipObservability3, participantBucketGetSummaryChipObservability4, participantBucketGetSummaryChipObservability5, participantBucketGetSummaryChipObservability6, participantBucketGetSummaryChipObservability7};
            f13134e = participantBucketGetSummaryChipObservabilityArr;
            AbstractC3261a.m14855a(participantBucketGetSummaryChipObservabilityArr);
        }

        public ParticipantBucketGetSummaryChipObservability(String str, int i, String str2) {
            this.f13135d = str2;
        }

        public static ParticipantBucketGetSummaryChipObservability valueOf(String str) {
            return (ParticipantBucketGetSummaryChipObservability) Enum.valueOf(ParticipantBucketGetSummaryChipObservability.class, str);
        }

        public static ParticipantBucketGetSummaryChipObservability[] values() {
            return (ParticipantBucketGetSummaryChipObservability[]) f13134e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13135d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantBucketGetSummaryChipTrend;", "", "Unknown", "_0", "_1", "_2", "_3Minus5", "_6Minus12", "_13Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ParticipantBucketGetSummaryChipTrend {

        @yu2(name = "unknown")
        public static final ParticipantBucketGetSummaryChipTrend Unknown;

        /* renamed from: _0 */
        @yu2(name = "0")
        public static final ParticipantBucketGetSummaryChipTrend f13136_0;

        /* renamed from: _1 */
        @yu2(name = "1")
        public static final ParticipantBucketGetSummaryChipTrend f13137_1;

        @yu2(name = "13+")
        public static final ParticipantBucketGetSummaryChipTrend _13Plus;

        /* renamed from: _2 */
        @yu2(name = "2")
        public static final ParticipantBucketGetSummaryChipTrend f13138_2;

        @yu2(name = "3-5")
        public static final ParticipantBucketGetSummaryChipTrend _3Minus5;

        @yu2(name = "6-12")
        public static final ParticipantBucketGetSummaryChipTrend _6Minus12;

        /* renamed from: e */
        public static final /* synthetic */ ParticipantBucketGetSummaryChipTrend[] f13139e;

        /* renamed from: d */
        public final String f13140d;

        static {
            ParticipantBucketGetSummaryChipTrend participantBucketGetSummaryChipTrend = new ParticipantBucketGetSummaryChipTrend("Unknown", 0, "unknown");
            Unknown = participantBucketGetSummaryChipTrend;
            ParticipantBucketGetSummaryChipTrend participantBucketGetSummaryChipTrend2 = new ParticipantBucketGetSummaryChipTrend("_0", 1, "0");
            f13136_0 = participantBucketGetSummaryChipTrend2;
            ParticipantBucketGetSummaryChipTrend participantBucketGetSummaryChipTrend3 = new ParticipantBucketGetSummaryChipTrend("_1", 2, "1");
            f13137_1 = participantBucketGetSummaryChipTrend3;
            ParticipantBucketGetSummaryChipTrend participantBucketGetSummaryChipTrend4 = new ParticipantBucketGetSummaryChipTrend("_2", 3, "2");
            f13138_2 = participantBucketGetSummaryChipTrend4;
            ParticipantBucketGetSummaryChipTrend participantBucketGetSummaryChipTrend5 = new ParticipantBucketGetSummaryChipTrend("_3Minus5", 4, "3-5");
            _3Minus5 = participantBucketGetSummaryChipTrend5;
            ParticipantBucketGetSummaryChipTrend participantBucketGetSummaryChipTrend6 = new ParticipantBucketGetSummaryChipTrend("_6Minus12", 5, "6-12");
            _6Minus12 = participantBucketGetSummaryChipTrend6;
            ParticipantBucketGetSummaryChipTrend participantBucketGetSummaryChipTrend7 = new ParticipantBucketGetSummaryChipTrend("_13Plus", 6, "13+");
            _13Plus = participantBucketGetSummaryChipTrend7;
            ParticipantBucketGetSummaryChipTrend[] participantBucketGetSummaryChipTrendArr = {participantBucketGetSummaryChipTrend, participantBucketGetSummaryChipTrend2, participantBucketGetSummaryChipTrend3, participantBucketGetSummaryChipTrend4, participantBucketGetSummaryChipTrend5, participantBucketGetSummaryChipTrend6, participantBucketGetSummaryChipTrend7};
            f13139e = participantBucketGetSummaryChipTrendArr;
            AbstractC3261a.m14855a(participantBucketGetSummaryChipTrendArr);
        }

        public ParticipantBucketGetSummaryChipTrend(String str, int i, String str2) {
            this.f13140d = str2;
        }

        public static ParticipantBucketGetSummaryChipTrend valueOf(String str) {
            return (ParticipantBucketGetSummaryChipTrend) Enum.valueOf(ParticipantBucketGetSummaryChipTrend.class, str);
        }

        public static ParticipantBucketGetSummaryChipTrend[] values() {
            return (ParticipantBucketGetSummaryChipTrend[]) f13139e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13140d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetMeetingObservability;", "", "Canonical", "Invited", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ParticipantSourceGetMeetingObservability {

        @yu2(name = "canonical")
        public static final ParticipantSourceGetMeetingObservability Canonical;

        @yu2(name = "invited")
        public static final ParticipantSourceGetMeetingObservability Invited;

        /* renamed from: e */
        public static final /* synthetic */ ParticipantSourceGetMeetingObservability[] f13141e;

        /* renamed from: d */
        public final String f13142d;

        static {
            ParticipantSourceGetMeetingObservability participantSourceGetMeetingObservability = new ParticipantSourceGetMeetingObservability("Canonical", 0, "canonical");
            Canonical = participantSourceGetMeetingObservability;
            ParticipantSourceGetMeetingObservability participantSourceGetMeetingObservability2 = new ParticipantSourceGetMeetingObservability("Invited", 1, "invited");
            Invited = participantSourceGetMeetingObservability2;
            ParticipantSourceGetMeetingObservability[] participantSourceGetMeetingObservabilityArr = {participantSourceGetMeetingObservability, participantSourceGetMeetingObservability2};
            f13141e = participantSourceGetMeetingObservabilityArr;
            AbstractC3261a.m14855a(participantSourceGetMeetingObservabilityArr);
        }

        public ParticipantSourceGetMeetingObservability(String str, int i, String str2) {
            this.f13142d = str2;
        }

        public static ParticipantSourceGetMeetingObservability valueOf(String str) {
            return (ParticipantSourceGetMeetingObservability) Enum.valueOf(ParticipantSourceGetMeetingObservability.class, str);
        }

        public static ParticipantSourceGetMeetingObservability[] values() {
            return (ParticipantSourceGetMeetingObservability[]) f13141e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13142d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetMeetingObservabilityCohorts;", "", "Canonical", "Invited", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ParticipantSourceGetMeetingObservabilityCohorts {

        @yu2(name = "canonical")
        public static final ParticipantSourceGetMeetingObservabilityCohorts Canonical;

        @yu2(name = "invited")
        public static final ParticipantSourceGetMeetingObservabilityCohorts Invited;

        /* renamed from: e */
        public static final /* synthetic */ ParticipantSourceGetMeetingObservabilityCohorts[] f13143e;

        /* renamed from: d */
        public final String f13144d;

        static {
            ParticipantSourceGetMeetingObservabilityCohorts participantSourceGetMeetingObservabilityCohorts = new ParticipantSourceGetMeetingObservabilityCohorts("Canonical", 0, "canonical");
            Canonical = participantSourceGetMeetingObservabilityCohorts;
            ParticipantSourceGetMeetingObservabilityCohorts participantSourceGetMeetingObservabilityCohorts2 = new ParticipantSourceGetMeetingObservabilityCohorts("Invited", 1, "invited");
            Invited = participantSourceGetMeetingObservabilityCohorts2;
            ParticipantSourceGetMeetingObservabilityCohorts[] participantSourceGetMeetingObservabilityCohortsArr = {participantSourceGetMeetingObservabilityCohorts, participantSourceGetMeetingObservabilityCohorts2};
            f13143e = participantSourceGetMeetingObservabilityCohortsArr;
            AbstractC3261a.m14855a(participantSourceGetMeetingObservabilityCohortsArr);
        }

        public ParticipantSourceGetMeetingObservabilityCohorts(String str, int i, String str2) {
            this.f13144d = str2;
        }

        public static ParticipantSourceGetMeetingObservabilityCohorts valueOf(String str) {
            return (ParticipantSourceGetMeetingObservabilityCohorts) Enum.valueOf(ParticipantSourceGetMeetingObservabilityCohorts.class, str);
        }

        public static ParticipantSourceGetMeetingObservabilityCohorts[] values() {
            return (ParticipantSourceGetMeetingObservabilityCohorts[]) f13143e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13144d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetMeetingObservabilityMeetings;", "", "Canonical", "Invited", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ParticipantSourceGetMeetingObservabilityMeetings {

        @yu2(name = "canonical")
        public static final ParticipantSourceGetMeetingObservabilityMeetings Canonical;

        @yu2(name = "invited")
        public static final ParticipantSourceGetMeetingObservabilityMeetings Invited;

        /* renamed from: e */
        public static final /* synthetic */ ParticipantSourceGetMeetingObservabilityMeetings[] f13145e;

        /* renamed from: d */
        public final String f13146d;

        static {
            ParticipantSourceGetMeetingObservabilityMeetings participantSourceGetMeetingObservabilityMeetings = new ParticipantSourceGetMeetingObservabilityMeetings("Canonical", 0, "canonical");
            Canonical = participantSourceGetMeetingObservabilityMeetings;
            ParticipantSourceGetMeetingObservabilityMeetings participantSourceGetMeetingObservabilityMeetings2 = new ParticipantSourceGetMeetingObservabilityMeetings("Invited", 1, "invited");
            Invited = participantSourceGetMeetingObservabilityMeetings2;
            ParticipantSourceGetMeetingObservabilityMeetings[] participantSourceGetMeetingObservabilityMeetingsArr = {participantSourceGetMeetingObservabilityMeetings, participantSourceGetMeetingObservabilityMeetings2};
            f13145e = participantSourceGetMeetingObservabilityMeetingsArr;
            AbstractC3261a.m14855a(participantSourceGetMeetingObservabilityMeetingsArr);
        }

        public ParticipantSourceGetMeetingObservabilityMeetings(String str, int i, String str2) {
            this.f13146d = str2;
        }

        public static ParticipantSourceGetMeetingObservabilityMeetings valueOf(String str) {
            return (ParticipantSourceGetMeetingObservabilityMeetings) Enum.valueOf(ParticipantSourceGetMeetingObservabilityMeetings.class, str);
        }

        public static ParticipantSourceGetMeetingObservabilityMeetings[] values() {
            return (ParticipantSourceGetMeetingObservabilityMeetings[]) f13145e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13146d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetMeetingObservabilityTrend;", "", "Canonical", "Invited", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ParticipantSourceGetMeetingObservabilityTrend {

        @yu2(name = "canonical")
        public static final ParticipantSourceGetMeetingObservabilityTrend Canonical;

        @yu2(name = "invited")
        public static final ParticipantSourceGetMeetingObservabilityTrend Invited;

        /* renamed from: e */
        public static final /* synthetic */ ParticipantSourceGetMeetingObservabilityTrend[] f13147e;

        /* renamed from: d */
        public final String f13148d;

        static {
            ParticipantSourceGetMeetingObservabilityTrend participantSourceGetMeetingObservabilityTrend = new ParticipantSourceGetMeetingObservabilityTrend("Canonical", 0, "canonical");
            Canonical = participantSourceGetMeetingObservabilityTrend;
            ParticipantSourceGetMeetingObservabilityTrend participantSourceGetMeetingObservabilityTrend2 = new ParticipantSourceGetMeetingObservabilityTrend("Invited", 1, "invited");
            Invited = participantSourceGetMeetingObservabilityTrend2;
            ParticipantSourceGetMeetingObservabilityTrend[] participantSourceGetMeetingObservabilityTrendArr = {participantSourceGetMeetingObservabilityTrend, participantSourceGetMeetingObservabilityTrend2};
            f13147e = participantSourceGetMeetingObservabilityTrendArr;
            AbstractC3261a.m14855a(participantSourceGetMeetingObservabilityTrendArr);
        }

        public ParticipantSourceGetMeetingObservabilityTrend(String str, int i, String str2) {
            this.f13148d = str2;
        }

        public static ParticipantSourceGetMeetingObservabilityTrend valueOf(String str) {
            return (ParticipantSourceGetMeetingObservabilityTrend) Enum.valueOf(ParticipantSourceGetMeetingObservabilityTrend.class, str);
        }

        public static ParticipantSourceGetMeetingObservabilityTrend[] values() {
            return (ParticipantSourceGetMeetingObservabilityTrend[]) f13147e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13148d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetSummaryChipCohorts;", "", "Canonical", "Invited", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ParticipantSourceGetSummaryChipCohorts {

        @yu2(name = "canonical")
        public static final ParticipantSourceGetSummaryChipCohorts Canonical;

        @yu2(name = "invited")
        public static final ParticipantSourceGetSummaryChipCohorts Invited;

        /* renamed from: e */
        public static final /* synthetic */ ParticipantSourceGetSummaryChipCohorts[] f13149e;

        /* renamed from: d */
        public final String f13150d;

        static {
            ParticipantSourceGetSummaryChipCohorts participantSourceGetSummaryChipCohorts = new ParticipantSourceGetSummaryChipCohorts("Canonical", 0, "canonical");
            Canonical = participantSourceGetSummaryChipCohorts;
            ParticipantSourceGetSummaryChipCohorts participantSourceGetSummaryChipCohorts2 = new ParticipantSourceGetSummaryChipCohorts("Invited", 1, "invited");
            Invited = participantSourceGetSummaryChipCohorts2;
            ParticipantSourceGetSummaryChipCohorts[] participantSourceGetSummaryChipCohortsArr = {participantSourceGetSummaryChipCohorts, participantSourceGetSummaryChipCohorts2};
            f13149e = participantSourceGetSummaryChipCohortsArr;
            AbstractC3261a.m14855a(participantSourceGetSummaryChipCohortsArr);
        }

        public ParticipantSourceGetSummaryChipCohorts(String str, int i, String str2) {
            this.f13150d = str2;
        }

        public static ParticipantSourceGetSummaryChipCohorts valueOf(String str) {
            return (ParticipantSourceGetSummaryChipCohorts) Enum.valueOf(ParticipantSourceGetSummaryChipCohorts.class, str);
        }

        public static ParticipantSourceGetSummaryChipCohorts[] values() {
            return (ParticipantSourceGetSummaryChipCohorts[]) f13149e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13150d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetSummaryChipObservability;", "", "Canonical", "Invited", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ParticipantSourceGetSummaryChipObservability {

        @yu2(name = "canonical")
        public static final ParticipantSourceGetSummaryChipObservability Canonical;

        @yu2(name = "invited")
        public static final ParticipantSourceGetSummaryChipObservability Invited;

        /* renamed from: e */
        public static final /* synthetic */ ParticipantSourceGetSummaryChipObservability[] f13151e;

        /* renamed from: d */
        public final String f13152d;

        static {
            ParticipantSourceGetSummaryChipObservability participantSourceGetSummaryChipObservability = new ParticipantSourceGetSummaryChipObservability("Canonical", 0, "canonical");
            Canonical = participantSourceGetSummaryChipObservability;
            ParticipantSourceGetSummaryChipObservability participantSourceGetSummaryChipObservability2 = new ParticipantSourceGetSummaryChipObservability("Invited", 1, "invited");
            Invited = participantSourceGetSummaryChipObservability2;
            ParticipantSourceGetSummaryChipObservability[] participantSourceGetSummaryChipObservabilityArr = {participantSourceGetSummaryChipObservability, participantSourceGetSummaryChipObservability2};
            f13151e = participantSourceGetSummaryChipObservabilityArr;
            AbstractC3261a.m14855a(participantSourceGetSummaryChipObservabilityArr);
        }

        public ParticipantSourceGetSummaryChipObservability(String str, int i, String str2) {
            this.f13152d = str2;
        }

        public static ParticipantSourceGetSummaryChipObservability valueOf(String str) {
            return (ParticipantSourceGetSummaryChipObservability) Enum.valueOf(ParticipantSourceGetSummaryChipObservability.class, str);
        }

        public static ParticipantSourceGetSummaryChipObservability[] values() {
            return (ParticipantSourceGetSummaryChipObservability[]) f13151e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13152d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$ParticipantSourceGetSummaryChipTrend;", "", "Canonical", "Invited", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ParticipantSourceGetSummaryChipTrend {

        @yu2(name = "canonical")
        public static final ParticipantSourceGetSummaryChipTrend Canonical;

        @yu2(name = "invited")
        public static final ParticipantSourceGetSummaryChipTrend Invited;

        /* renamed from: e */
        public static final /* synthetic */ ParticipantSourceGetSummaryChipTrend[] f13153e;

        /* renamed from: d */
        public final String f13154d;

        static {
            ParticipantSourceGetSummaryChipTrend participantSourceGetSummaryChipTrend = new ParticipantSourceGetSummaryChipTrend("Canonical", 0, "canonical");
            Canonical = participantSourceGetSummaryChipTrend;
            ParticipantSourceGetSummaryChipTrend participantSourceGetSummaryChipTrend2 = new ParticipantSourceGetSummaryChipTrend("Invited", 1, "invited");
            Invited = participantSourceGetSummaryChipTrend2;
            ParticipantSourceGetSummaryChipTrend[] participantSourceGetSummaryChipTrendArr = {participantSourceGetSummaryChipTrend, participantSourceGetSummaryChipTrend2};
            f13153e = participantSourceGetSummaryChipTrendArr;
            AbstractC3261a.m14855a(participantSourceGetSummaryChipTrendArr);
        }

        public ParticipantSourceGetSummaryChipTrend(String str, int i, String str2) {
            this.f13154d = str2;
        }

        public static ParticipantSourceGetSummaryChipTrend valueOf(String str) {
            return (ParticipantSourceGetSummaryChipTrend) Enum.valueOf(ParticipantSourceGetSummaryChipTrend.class, str);
        }

        public static ParticipantSourceGetSummaryChipTrend[] values() {
            return (ParticipantSourceGetSummaryChipTrend[]) f13153e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13154d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetMeetingObservability;", "", "GoogleMeet", "Teams", "Zoom", "Slack", "InPerson", "Other", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class PlatformGetMeetingObservability {

        @yu2(name = "google_meet")
        public static final PlatformGetMeetingObservability GoogleMeet;

        @yu2(name = "in_person")
        public static final PlatformGetMeetingObservability InPerson;

        @yu2(name = "other")
        public static final PlatformGetMeetingObservability Other;

        @yu2(name = "slack")
        public static final PlatformGetMeetingObservability Slack;

        @yu2(name = "teams")
        public static final PlatformGetMeetingObservability Teams;

        @yu2(name = "unknown")
        public static final PlatformGetMeetingObservability Unknown;

        @yu2(name = "zoom")
        public static final PlatformGetMeetingObservability Zoom;

        /* renamed from: e */
        public static final /* synthetic */ PlatformGetMeetingObservability[] f13155e;

        /* renamed from: d */
        public final String f13156d;

        static {
            PlatformGetMeetingObservability platformGetMeetingObservability = new PlatformGetMeetingObservability("GoogleMeet", 0, "google_meet");
            GoogleMeet = platformGetMeetingObservability;
            PlatformGetMeetingObservability platformGetMeetingObservability2 = new PlatformGetMeetingObservability("Teams", 1, "teams");
            Teams = platformGetMeetingObservability2;
            PlatformGetMeetingObservability platformGetMeetingObservability3 = new PlatformGetMeetingObservability("Zoom", 2, "zoom");
            Zoom = platformGetMeetingObservability3;
            PlatformGetMeetingObservability platformGetMeetingObservability4 = new PlatformGetMeetingObservability("Slack", 3, "slack");
            Slack = platformGetMeetingObservability4;
            PlatformGetMeetingObservability platformGetMeetingObservability5 = new PlatformGetMeetingObservability("InPerson", 4, "in_person");
            InPerson = platformGetMeetingObservability5;
            PlatformGetMeetingObservability platformGetMeetingObservability6 = new PlatformGetMeetingObservability("Other", 5, "other");
            Other = platformGetMeetingObservability6;
            PlatformGetMeetingObservability platformGetMeetingObservability7 = new PlatformGetMeetingObservability("Unknown", 6, "unknown");
            Unknown = platformGetMeetingObservability7;
            PlatformGetMeetingObservability[] platformGetMeetingObservabilityArr = {platformGetMeetingObservability, platformGetMeetingObservability2, platformGetMeetingObservability3, platformGetMeetingObservability4, platformGetMeetingObservability5, platformGetMeetingObservability6, platformGetMeetingObservability7};
            f13155e = platformGetMeetingObservabilityArr;
            AbstractC3261a.m14855a(platformGetMeetingObservabilityArr);
        }

        public PlatformGetMeetingObservability(String str, int i, String str2) {
            this.f13156d = str2;
        }

        public static PlatformGetMeetingObservability valueOf(String str) {
            return (PlatformGetMeetingObservability) Enum.valueOf(PlatformGetMeetingObservability.class, str);
        }

        public static PlatformGetMeetingObservability[] values() {
            return (PlatformGetMeetingObservability[]) f13155e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13156d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetMeetingObservabilityCohorts;", "", "GoogleMeet", "Teams", "Zoom", "Slack", "InPerson", "Other", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class PlatformGetMeetingObservabilityCohorts {

        @yu2(name = "google_meet")
        public static final PlatformGetMeetingObservabilityCohorts GoogleMeet;

        @yu2(name = "in_person")
        public static final PlatformGetMeetingObservabilityCohorts InPerson;

        @yu2(name = "other")
        public static final PlatformGetMeetingObservabilityCohorts Other;

        @yu2(name = "slack")
        public static final PlatformGetMeetingObservabilityCohorts Slack;

        @yu2(name = "teams")
        public static final PlatformGetMeetingObservabilityCohorts Teams;

        @yu2(name = "unknown")
        public static final PlatformGetMeetingObservabilityCohorts Unknown;

        @yu2(name = "zoom")
        public static final PlatformGetMeetingObservabilityCohorts Zoom;

        /* renamed from: e */
        public static final /* synthetic */ PlatformGetMeetingObservabilityCohorts[] f13157e;

        /* renamed from: d */
        public final String f13158d;

        static {
            PlatformGetMeetingObservabilityCohorts platformGetMeetingObservabilityCohorts = new PlatformGetMeetingObservabilityCohorts("GoogleMeet", 0, "google_meet");
            GoogleMeet = platformGetMeetingObservabilityCohorts;
            PlatformGetMeetingObservabilityCohorts platformGetMeetingObservabilityCohorts2 = new PlatformGetMeetingObservabilityCohorts("Teams", 1, "teams");
            Teams = platformGetMeetingObservabilityCohorts2;
            PlatformGetMeetingObservabilityCohorts platformGetMeetingObservabilityCohorts3 = new PlatformGetMeetingObservabilityCohorts("Zoom", 2, "zoom");
            Zoom = platformGetMeetingObservabilityCohorts3;
            PlatformGetMeetingObservabilityCohorts platformGetMeetingObservabilityCohorts4 = new PlatformGetMeetingObservabilityCohorts("Slack", 3, "slack");
            Slack = platformGetMeetingObservabilityCohorts4;
            PlatformGetMeetingObservabilityCohorts platformGetMeetingObservabilityCohorts5 = new PlatformGetMeetingObservabilityCohorts("InPerson", 4, "in_person");
            InPerson = platformGetMeetingObservabilityCohorts5;
            PlatformGetMeetingObservabilityCohorts platformGetMeetingObservabilityCohorts6 = new PlatformGetMeetingObservabilityCohorts("Other", 5, "other");
            Other = platformGetMeetingObservabilityCohorts6;
            PlatformGetMeetingObservabilityCohorts platformGetMeetingObservabilityCohorts7 = new PlatformGetMeetingObservabilityCohorts("Unknown", 6, "unknown");
            Unknown = platformGetMeetingObservabilityCohorts7;
            PlatformGetMeetingObservabilityCohorts[] platformGetMeetingObservabilityCohortsArr = {platformGetMeetingObservabilityCohorts, platformGetMeetingObservabilityCohorts2, platformGetMeetingObservabilityCohorts3, platformGetMeetingObservabilityCohorts4, platformGetMeetingObservabilityCohorts5, platformGetMeetingObservabilityCohorts6, platformGetMeetingObservabilityCohorts7};
            f13157e = platformGetMeetingObservabilityCohortsArr;
            AbstractC3261a.m14855a(platformGetMeetingObservabilityCohortsArr);
        }

        public PlatformGetMeetingObservabilityCohorts(String str, int i, String str2) {
            this.f13158d = str2;
        }

        public static PlatformGetMeetingObservabilityCohorts valueOf(String str) {
            return (PlatformGetMeetingObservabilityCohorts) Enum.valueOf(PlatformGetMeetingObservabilityCohorts.class, str);
        }

        public static PlatformGetMeetingObservabilityCohorts[] values() {
            return (PlatformGetMeetingObservabilityCohorts[]) f13157e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13158d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetMeetingObservabilityMeetings;", "", "GoogleMeet", "Teams", "Zoom", "Slack", "InPerson", "Other", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class PlatformGetMeetingObservabilityMeetings {

        @yu2(name = "google_meet")
        public static final PlatformGetMeetingObservabilityMeetings GoogleMeet;

        @yu2(name = "in_person")
        public static final PlatformGetMeetingObservabilityMeetings InPerson;

        @yu2(name = "other")
        public static final PlatformGetMeetingObservabilityMeetings Other;

        @yu2(name = "slack")
        public static final PlatformGetMeetingObservabilityMeetings Slack;

        @yu2(name = "teams")
        public static final PlatformGetMeetingObservabilityMeetings Teams;

        @yu2(name = "unknown")
        public static final PlatformGetMeetingObservabilityMeetings Unknown;

        @yu2(name = "zoom")
        public static final PlatformGetMeetingObservabilityMeetings Zoom;

        /* renamed from: e */
        public static final /* synthetic */ PlatformGetMeetingObservabilityMeetings[] f13159e;

        /* renamed from: d */
        public final String f13160d;

        static {
            PlatformGetMeetingObservabilityMeetings platformGetMeetingObservabilityMeetings = new PlatformGetMeetingObservabilityMeetings("GoogleMeet", 0, "google_meet");
            GoogleMeet = platformGetMeetingObservabilityMeetings;
            PlatformGetMeetingObservabilityMeetings platformGetMeetingObservabilityMeetings2 = new PlatformGetMeetingObservabilityMeetings("Teams", 1, "teams");
            Teams = platformGetMeetingObservabilityMeetings2;
            PlatformGetMeetingObservabilityMeetings platformGetMeetingObservabilityMeetings3 = new PlatformGetMeetingObservabilityMeetings("Zoom", 2, "zoom");
            Zoom = platformGetMeetingObservabilityMeetings3;
            PlatformGetMeetingObservabilityMeetings platformGetMeetingObservabilityMeetings4 = new PlatformGetMeetingObservabilityMeetings("Slack", 3, "slack");
            Slack = platformGetMeetingObservabilityMeetings4;
            PlatformGetMeetingObservabilityMeetings platformGetMeetingObservabilityMeetings5 = new PlatformGetMeetingObservabilityMeetings("InPerson", 4, "in_person");
            InPerson = platformGetMeetingObservabilityMeetings5;
            PlatformGetMeetingObservabilityMeetings platformGetMeetingObservabilityMeetings6 = new PlatformGetMeetingObservabilityMeetings("Other", 5, "other");
            Other = platformGetMeetingObservabilityMeetings6;
            PlatformGetMeetingObservabilityMeetings platformGetMeetingObservabilityMeetings7 = new PlatformGetMeetingObservabilityMeetings("Unknown", 6, "unknown");
            Unknown = platformGetMeetingObservabilityMeetings7;
            PlatformGetMeetingObservabilityMeetings[] platformGetMeetingObservabilityMeetingsArr = {platformGetMeetingObservabilityMeetings, platformGetMeetingObservabilityMeetings2, platformGetMeetingObservabilityMeetings3, platformGetMeetingObservabilityMeetings4, platformGetMeetingObservabilityMeetings5, platformGetMeetingObservabilityMeetings6, platformGetMeetingObservabilityMeetings7};
            f13159e = platformGetMeetingObservabilityMeetingsArr;
            AbstractC3261a.m14855a(platformGetMeetingObservabilityMeetingsArr);
        }

        public PlatformGetMeetingObservabilityMeetings(String str, int i, String str2) {
            this.f13160d = str2;
        }

        public static PlatformGetMeetingObservabilityMeetings valueOf(String str) {
            return (PlatformGetMeetingObservabilityMeetings) Enum.valueOf(PlatformGetMeetingObservabilityMeetings.class, str);
        }

        public static PlatformGetMeetingObservabilityMeetings[] values() {
            return (PlatformGetMeetingObservabilityMeetings[]) f13159e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13160d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetMeetingObservabilityTrend;", "", "GoogleMeet", "Teams", "Zoom", "Slack", "InPerson", "Other", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class PlatformGetMeetingObservabilityTrend {

        @yu2(name = "google_meet")
        public static final PlatformGetMeetingObservabilityTrend GoogleMeet;

        @yu2(name = "in_person")
        public static final PlatformGetMeetingObservabilityTrend InPerson;

        @yu2(name = "other")
        public static final PlatformGetMeetingObservabilityTrend Other;

        @yu2(name = "slack")
        public static final PlatformGetMeetingObservabilityTrend Slack;

        @yu2(name = "teams")
        public static final PlatformGetMeetingObservabilityTrend Teams;

        @yu2(name = "unknown")
        public static final PlatformGetMeetingObservabilityTrend Unknown;

        @yu2(name = "zoom")
        public static final PlatformGetMeetingObservabilityTrend Zoom;

        /* renamed from: e */
        public static final /* synthetic */ PlatformGetMeetingObservabilityTrend[] f13161e;

        /* renamed from: d */
        public final String f13162d;

        static {
            PlatformGetMeetingObservabilityTrend platformGetMeetingObservabilityTrend = new PlatformGetMeetingObservabilityTrend("GoogleMeet", 0, "google_meet");
            GoogleMeet = platformGetMeetingObservabilityTrend;
            PlatformGetMeetingObservabilityTrend platformGetMeetingObservabilityTrend2 = new PlatformGetMeetingObservabilityTrend("Teams", 1, "teams");
            Teams = platformGetMeetingObservabilityTrend2;
            PlatformGetMeetingObservabilityTrend platformGetMeetingObservabilityTrend3 = new PlatformGetMeetingObservabilityTrend("Zoom", 2, "zoom");
            Zoom = platformGetMeetingObservabilityTrend3;
            PlatformGetMeetingObservabilityTrend platformGetMeetingObservabilityTrend4 = new PlatformGetMeetingObservabilityTrend("Slack", 3, "slack");
            Slack = platformGetMeetingObservabilityTrend4;
            PlatformGetMeetingObservabilityTrend platformGetMeetingObservabilityTrend5 = new PlatformGetMeetingObservabilityTrend("InPerson", 4, "in_person");
            InPerson = platformGetMeetingObservabilityTrend5;
            PlatformGetMeetingObservabilityTrend platformGetMeetingObservabilityTrend6 = new PlatformGetMeetingObservabilityTrend("Other", 5, "other");
            Other = platformGetMeetingObservabilityTrend6;
            PlatformGetMeetingObservabilityTrend platformGetMeetingObservabilityTrend7 = new PlatformGetMeetingObservabilityTrend("Unknown", 6, "unknown");
            Unknown = platformGetMeetingObservabilityTrend7;
            PlatformGetMeetingObservabilityTrend[] platformGetMeetingObservabilityTrendArr = {platformGetMeetingObservabilityTrend, platformGetMeetingObservabilityTrend2, platformGetMeetingObservabilityTrend3, platformGetMeetingObservabilityTrend4, platformGetMeetingObservabilityTrend5, platformGetMeetingObservabilityTrend6, platformGetMeetingObservabilityTrend7};
            f13161e = platformGetMeetingObservabilityTrendArr;
            AbstractC3261a.m14855a(platformGetMeetingObservabilityTrendArr);
        }

        public PlatformGetMeetingObservabilityTrend(String str, int i, String str2) {
            this.f13162d = str2;
        }

        public static PlatformGetMeetingObservabilityTrend valueOf(String str) {
            return (PlatformGetMeetingObservabilityTrend) Enum.valueOf(PlatformGetMeetingObservabilityTrend.class, str);
        }

        public static PlatformGetMeetingObservabilityTrend[] values() {
            return (PlatformGetMeetingObservabilityTrend[]) f13161e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13162d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetSummaryChipCohorts;", "", "GoogleMeet", "Teams", "Zoom", "Slack", "InPerson", "Other", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class PlatformGetSummaryChipCohorts {

        @yu2(name = "google_meet")
        public static final PlatformGetSummaryChipCohorts GoogleMeet;

        @yu2(name = "in_person")
        public static final PlatformGetSummaryChipCohorts InPerson;

        @yu2(name = "other")
        public static final PlatformGetSummaryChipCohorts Other;

        @yu2(name = "slack")
        public static final PlatformGetSummaryChipCohorts Slack;

        @yu2(name = "teams")
        public static final PlatformGetSummaryChipCohorts Teams;

        @yu2(name = "unknown")
        public static final PlatformGetSummaryChipCohorts Unknown;

        @yu2(name = "zoom")
        public static final PlatformGetSummaryChipCohorts Zoom;

        /* renamed from: e */
        public static final /* synthetic */ PlatformGetSummaryChipCohorts[] f13163e;

        /* renamed from: d */
        public final String f13164d;

        static {
            PlatformGetSummaryChipCohorts platformGetSummaryChipCohorts = new PlatformGetSummaryChipCohorts("GoogleMeet", 0, "google_meet");
            GoogleMeet = platformGetSummaryChipCohorts;
            PlatformGetSummaryChipCohorts platformGetSummaryChipCohorts2 = new PlatformGetSummaryChipCohorts("Teams", 1, "teams");
            Teams = platformGetSummaryChipCohorts2;
            PlatformGetSummaryChipCohorts platformGetSummaryChipCohorts3 = new PlatformGetSummaryChipCohorts("Zoom", 2, "zoom");
            Zoom = platformGetSummaryChipCohorts3;
            PlatformGetSummaryChipCohorts platformGetSummaryChipCohorts4 = new PlatformGetSummaryChipCohorts("Slack", 3, "slack");
            Slack = platformGetSummaryChipCohorts4;
            PlatformGetSummaryChipCohorts platformGetSummaryChipCohorts5 = new PlatformGetSummaryChipCohorts("InPerson", 4, "in_person");
            InPerson = platformGetSummaryChipCohorts5;
            PlatformGetSummaryChipCohorts platformGetSummaryChipCohorts6 = new PlatformGetSummaryChipCohorts("Other", 5, "other");
            Other = platformGetSummaryChipCohorts6;
            PlatformGetSummaryChipCohorts platformGetSummaryChipCohorts7 = new PlatformGetSummaryChipCohorts("Unknown", 6, "unknown");
            Unknown = platformGetSummaryChipCohorts7;
            PlatformGetSummaryChipCohorts[] platformGetSummaryChipCohortsArr = {platformGetSummaryChipCohorts, platformGetSummaryChipCohorts2, platformGetSummaryChipCohorts3, platformGetSummaryChipCohorts4, platformGetSummaryChipCohorts5, platformGetSummaryChipCohorts6, platformGetSummaryChipCohorts7};
            f13163e = platformGetSummaryChipCohortsArr;
            AbstractC3261a.m14855a(platformGetSummaryChipCohortsArr);
        }

        public PlatformGetSummaryChipCohorts(String str, int i, String str2) {
            this.f13164d = str2;
        }

        public static PlatformGetSummaryChipCohorts valueOf(String str) {
            return (PlatformGetSummaryChipCohorts) Enum.valueOf(PlatformGetSummaryChipCohorts.class, str);
        }

        public static PlatformGetSummaryChipCohorts[] values() {
            return (PlatformGetSummaryChipCohorts[]) f13163e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13164d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetSummaryChipObservability;", "", "GoogleMeet", "Teams", "Zoom", "Slack", "InPerson", "Other", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class PlatformGetSummaryChipObservability {

        @yu2(name = "google_meet")
        public static final PlatformGetSummaryChipObservability GoogleMeet;

        @yu2(name = "in_person")
        public static final PlatformGetSummaryChipObservability InPerson;

        @yu2(name = "other")
        public static final PlatformGetSummaryChipObservability Other;

        @yu2(name = "slack")
        public static final PlatformGetSummaryChipObservability Slack;

        @yu2(name = "teams")
        public static final PlatformGetSummaryChipObservability Teams;

        @yu2(name = "unknown")
        public static final PlatformGetSummaryChipObservability Unknown;

        @yu2(name = "zoom")
        public static final PlatformGetSummaryChipObservability Zoom;

        /* renamed from: e */
        public static final /* synthetic */ PlatformGetSummaryChipObservability[] f13165e;

        /* renamed from: d */
        public final String f13166d;

        static {
            PlatformGetSummaryChipObservability platformGetSummaryChipObservability = new PlatformGetSummaryChipObservability("GoogleMeet", 0, "google_meet");
            GoogleMeet = platformGetSummaryChipObservability;
            PlatformGetSummaryChipObservability platformGetSummaryChipObservability2 = new PlatformGetSummaryChipObservability("Teams", 1, "teams");
            Teams = platformGetSummaryChipObservability2;
            PlatformGetSummaryChipObservability platformGetSummaryChipObservability3 = new PlatformGetSummaryChipObservability("Zoom", 2, "zoom");
            Zoom = platformGetSummaryChipObservability3;
            PlatformGetSummaryChipObservability platformGetSummaryChipObservability4 = new PlatformGetSummaryChipObservability("Slack", 3, "slack");
            Slack = platformGetSummaryChipObservability4;
            PlatformGetSummaryChipObservability platformGetSummaryChipObservability5 = new PlatformGetSummaryChipObservability("InPerson", 4, "in_person");
            InPerson = platformGetSummaryChipObservability5;
            PlatformGetSummaryChipObservability platformGetSummaryChipObservability6 = new PlatformGetSummaryChipObservability("Other", 5, "other");
            Other = platformGetSummaryChipObservability6;
            PlatformGetSummaryChipObservability platformGetSummaryChipObservability7 = new PlatformGetSummaryChipObservability("Unknown", 6, "unknown");
            Unknown = platformGetSummaryChipObservability7;
            PlatformGetSummaryChipObservability[] platformGetSummaryChipObservabilityArr = {platformGetSummaryChipObservability, platformGetSummaryChipObservability2, platformGetSummaryChipObservability3, platformGetSummaryChipObservability4, platformGetSummaryChipObservability5, platformGetSummaryChipObservability6, platformGetSummaryChipObservability7};
            f13165e = platformGetSummaryChipObservabilityArr;
            AbstractC3261a.m14855a(platformGetSummaryChipObservabilityArr);
        }

        public PlatformGetSummaryChipObservability(String str, int i, String str2) {
            this.f13166d = str2;
        }

        public static PlatformGetSummaryChipObservability valueOf(String str) {
            return (PlatformGetSummaryChipObservability) Enum.valueOf(PlatformGetSummaryChipObservability.class, str);
        }

        public static PlatformGetSummaryChipObservability[] values() {
            return (PlatformGetSummaryChipObservability[]) f13165e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13166d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$PlatformGetSummaryChipTrend;", "", "GoogleMeet", "Teams", "Zoom", "Slack", "InPerson", "Other", "Unknown", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class PlatformGetSummaryChipTrend {

        @yu2(name = "google_meet")
        public static final PlatformGetSummaryChipTrend GoogleMeet;

        @yu2(name = "in_person")
        public static final PlatformGetSummaryChipTrend InPerson;

        @yu2(name = "other")
        public static final PlatformGetSummaryChipTrend Other;

        @yu2(name = "slack")
        public static final PlatformGetSummaryChipTrend Slack;

        @yu2(name = "teams")
        public static final PlatformGetSummaryChipTrend Teams;

        @yu2(name = "unknown")
        public static final PlatformGetSummaryChipTrend Unknown;

        @yu2(name = "zoom")
        public static final PlatformGetSummaryChipTrend Zoom;

        /* renamed from: e */
        public static final /* synthetic */ PlatformGetSummaryChipTrend[] f13167e;

        /* renamed from: d */
        public final String f13168d;

        static {
            PlatformGetSummaryChipTrend platformGetSummaryChipTrend = new PlatformGetSummaryChipTrend("GoogleMeet", 0, "google_meet");
            GoogleMeet = platformGetSummaryChipTrend;
            PlatformGetSummaryChipTrend platformGetSummaryChipTrend2 = new PlatformGetSummaryChipTrend("Teams", 1, "teams");
            Teams = platformGetSummaryChipTrend2;
            PlatformGetSummaryChipTrend platformGetSummaryChipTrend3 = new PlatformGetSummaryChipTrend("Zoom", 2, "zoom");
            Zoom = platformGetSummaryChipTrend3;
            PlatformGetSummaryChipTrend platformGetSummaryChipTrend4 = new PlatformGetSummaryChipTrend("Slack", 3, "slack");
            Slack = platformGetSummaryChipTrend4;
            PlatformGetSummaryChipTrend platformGetSummaryChipTrend5 = new PlatformGetSummaryChipTrend("InPerson", 4, "in_person");
            InPerson = platformGetSummaryChipTrend5;
            PlatformGetSummaryChipTrend platformGetSummaryChipTrend6 = new PlatformGetSummaryChipTrend("Other", 5, "other");
            Other = platformGetSummaryChipTrend6;
            PlatformGetSummaryChipTrend platformGetSummaryChipTrend7 = new PlatformGetSummaryChipTrend("Unknown", 6, "unknown");
            Unknown = platformGetSummaryChipTrend7;
            PlatformGetSummaryChipTrend[] platformGetSummaryChipTrendArr = {platformGetSummaryChipTrend, platformGetSummaryChipTrend2, platformGetSummaryChipTrend3, platformGetSummaryChipTrend4, platformGetSummaryChipTrend5, platformGetSummaryChipTrend6, platformGetSummaryChipTrend7};
            f13167e = platformGetSummaryChipTrendArr;
            AbstractC3261a.m14855a(platformGetSummaryChipTrendArr);
        }

        public PlatformGetSummaryChipTrend(String str, int i, String str2) {
            this.f13168d = str2;
        }

        public static PlatformGetSummaryChipTrend valueOf(String str) {
            return (PlatformGetSummaryChipTrend) Enum.valueOf(PlatformGetSummaryChipTrend.class, str);
        }

        public static PlatformGetSummaryChipTrend[] values() {
            return (PlatformGetSummaryChipTrend[]) f13167e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13168d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetMeetingObservability;", "", "Unknown", "_0Minus5", "_5Minus15", "_15Minus30", "_30Minus60", "_60Minus90", "_90Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class RecordingLengthBucketGetMeetingObservability {

        @yu2(name = "unknown")
        public static final RecordingLengthBucketGetMeetingObservability Unknown;

        @yu2(name = "0-5")
        public static final RecordingLengthBucketGetMeetingObservability _0Minus5;

        @yu2(name = "15-30")
        public static final RecordingLengthBucketGetMeetingObservability _15Minus30;

        @yu2(name = "30-60")
        public static final RecordingLengthBucketGetMeetingObservability _30Minus60;

        @yu2(name = "5-15")
        public static final RecordingLengthBucketGetMeetingObservability _5Minus15;

        @yu2(name = "60-90")
        public static final RecordingLengthBucketGetMeetingObservability _60Minus90;

        @yu2(name = "90+")
        public static final RecordingLengthBucketGetMeetingObservability _90Plus;

        /* renamed from: e */
        public static final /* synthetic */ RecordingLengthBucketGetMeetingObservability[] f13169e;

        /* renamed from: d */
        public final String f13170d;

        static {
            RecordingLengthBucketGetMeetingObservability recordingLengthBucketGetMeetingObservability = new RecordingLengthBucketGetMeetingObservability("Unknown", 0, "unknown");
            Unknown = recordingLengthBucketGetMeetingObservability;
            RecordingLengthBucketGetMeetingObservability recordingLengthBucketGetMeetingObservability2 = new RecordingLengthBucketGetMeetingObservability("_0Minus5", 1, "0-5");
            _0Minus5 = recordingLengthBucketGetMeetingObservability2;
            RecordingLengthBucketGetMeetingObservability recordingLengthBucketGetMeetingObservability3 = new RecordingLengthBucketGetMeetingObservability("_5Minus15", 2, "5-15");
            _5Minus15 = recordingLengthBucketGetMeetingObservability3;
            RecordingLengthBucketGetMeetingObservability recordingLengthBucketGetMeetingObservability4 = new RecordingLengthBucketGetMeetingObservability("_15Minus30", 3, "15-30");
            _15Minus30 = recordingLengthBucketGetMeetingObservability4;
            RecordingLengthBucketGetMeetingObservability recordingLengthBucketGetMeetingObservability5 = new RecordingLengthBucketGetMeetingObservability("_30Minus60", 4, "30-60");
            _30Minus60 = recordingLengthBucketGetMeetingObservability5;
            RecordingLengthBucketGetMeetingObservability recordingLengthBucketGetMeetingObservability6 = new RecordingLengthBucketGetMeetingObservability("_60Minus90", 5, "60-90");
            _60Minus90 = recordingLengthBucketGetMeetingObservability6;
            RecordingLengthBucketGetMeetingObservability recordingLengthBucketGetMeetingObservability7 = new RecordingLengthBucketGetMeetingObservability("_90Plus", 6, "90+");
            _90Plus = recordingLengthBucketGetMeetingObservability7;
            RecordingLengthBucketGetMeetingObservability[] recordingLengthBucketGetMeetingObservabilityArr = {recordingLengthBucketGetMeetingObservability, recordingLengthBucketGetMeetingObservability2, recordingLengthBucketGetMeetingObservability3, recordingLengthBucketGetMeetingObservability4, recordingLengthBucketGetMeetingObservability5, recordingLengthBucketGetMeetingObservability6, recordingLengthBucketGetMeetingObservability7};
            f13169e = recordingLengthBucketGetMeetingObservabilityArr;
            AbstractC3261a.m14855a(recordingLengthBucketGetMeetingObservabilityArr);
        }

        public RecordingLengthBucketGetMeetingObservability(String str, int i, String str2) {
            this.f13170d = str2;
        }

        public static RecordingLengthBucketGetMeetingObservability valueOf(String str) {
            return (RecordingLengthBucketGetMeetingObservability) Enum.valueOf(RecordingLengthBucketGetMeetingObservability.class, str);
        }

        public static RecordingLengthBucketGetMeetingObservability[] values() {
            return (RecordingLengthBucketGetMeetingObservability[]) f13169e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13170d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetMeetingObservabilityCohorts;", "", "Unknown", "_0Minus5", "_5Minus15", "_15Minus30", "_30Minus60", "_60Minus90", "_90Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class RecordingLengthBucketGetMeetingObservabilityCohorts {

        @yu2(name = "unknown")
        public static final RecordingLengthBucketGetMeetingObservabilityCohorts Unknown;

        @yu2(name = "0-5")
        public static final RecordingLengthBucketGetMeetingObservabilityCohorts _0Minus5;

        @yu2(name = "15-30")
        public static final RecordingLengthBucketGetMeetingObservabilityCohorts _15Minus30;

        @yu2(name = "30-60")
        public static final RecordingLengthBucketGetMeetingObservabilityCohorts _30Minus60;

        @yu2(name = "5-15")
        public static final RecordingLengthBucketGetMeetingObservabilityCohorts _5Minus15;

        @yu2(name = "60-90")
        public static final RecordingLengthBucketGetMeetingObservabilityCohorts _60Minus90;

        @yu2(name = "90+")
        public static final RecordingLengthBucketGetMeetingObservabilityCohorts _90Plus;

        /* renamed from: e */
        public static final /* synthetic */ RecordingLengthBucketGetMeetingObservabilityCohorts[] f13171e;

        /* renamed from: d */
        public final String f13172d;

        static {
            RecordingLengthBucketGetMeetingObservabilityCohorts recordingLengthBucketGetMeetingObservabilityCohorts = new RecordingLengthBucketGetMeetingObservabilityCohorts("Unknown", 0, "unknown");
            Unknown = recordingLengthBucketGetMeetingObservabilityCohorts;
            RecordingLengthBucketGetMeetingObservabilityCohorts recordingLengthBucketGetMeetingObservabilityCohorts2 = new RecordingLengthBucketGetMeetingObservabilityCohorts("_0Minus5", 1, "0-5");
            _0Minus5 = recordingLengthBucketGetMeetingObservabilityCohorts2;
            RecordingLengthBucketGetMeetingObservabilityCohorts recordingLengthBucketGetMeetingObservabilityCohorts3 = new RecordingLengthBucketGetMeetingObservabilityCohorts("_5Minus15", 2, "5-15");
            _5Minus15 = recordingLengthBucketGetMeetingObservabilityCohorts3;
            RecordingLengthBucketGetMeetingObservabilityCohorts recordingLengthBucketGetMeetingObservabilityCohorts4 = new RecordingLengthBucketGetMeetingObservabilityCohorts("_15Minus30", 3, "15-30");
            _15Minus30 = recordingLengthBucketGetMeetingObservabilityCohorts4;
            RecordingLengthBucketGetMeetingObservabilityCohorts recordingLengthBucketGetMeetingObservabilityCohorts5 = new RecordingLengthBucketGetMeetingObservabilityCohorts("_30Minus60", 4, "30-60");
            _30Minus60 = recordingLengthBucketGetMeetingObservabilityCohorts5;
            RecordingLengthBucketGetMeetingObservabilityCohorts recordingLengthBucketGetMeetingObservabilityCohorts6 = new RecordingLengthBucketGetMeetingObservabilityCohorts("_60Minus90", 5, "60-90");
            _60Minus90 = recordingLengthBucketGetMeetingObservabilityCohorts6;
            RecordingLengthBucketGetMeetingObservabilityCohorts recordingLengthBucketGetMeetingObservabilityCohorts7 = new RecordingLengthBucketGetMeetingObservabilityCohorts("_90Plus", 6, "90+");
            _90Plus = recordingLengthBucketGetMeetingObservabilityCohorts7;
            RecordingLengthBucketGetMeetingObservabilityCohorts[] recordingLengthBucketGetMeetingObservabilityCohortsArr = {recordingLengthBucketGetMeetingObservabilityCohorts, recordingLengthBucketGetMeetingObservabilityCohorts2, recordingLengthBucketGetMeetingObservabilityCohorts3, recordingLengthBucketGetMeetingObservabilityCohorts4, recordingLengthBucketGetMeetingObservabilityCohorts5, recordingLengthBucketGetMeetingObservabilityCohorts6, recordingLengthBucketGetMeetingObservabilityCohorts7};
            f13171e = recordingLengthBucketGetMeetingObservabilityCohortsArr;
            AbstractC3261a.m14855a(recordingLengthBucketGetMeetingObservabilityCohortsArr);
        }

        public RecordingLengthBucketGetMeetingObservabilityCohorts(String str, int i, String str2) {
            this.f13172d = str2;
        }

        public static RecordingLengthBucketGetMeetingObservabilityCohorts valueOf(String str) {
            return (RecordingLengthBucketGetMeetingObservabilityCohorts) Enum.valueOf(RecordingLengthBucketGetMeetingObservabilityCohorts.class, str);
        }

        public static RecordingLengthBucketGetMeetingObservabilityCohorts[] values() {
            return (RecordingLengthBucketGetMeetingObservabilityCohorts[]) f13171e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13172d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetMeetingObservabilityMeetings;", "", "Unknown", "_0Minus5", "_5Minus15", "_15Minus30", "_30Minus60", "_60Minus90", "_90Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class RecordingLengthBucketGetMeetingObservabilityMeetings {

        @yu2(name = "unknown")
        public static final RecordingLengthBucketGetMeetingObservabilityMeetings Unknown;

        @yu2(name = "0-5")
        public static final RecordingLengthBucketGetMeetingObservabilityMeetings _0Minus5;

        @yu2(name = "15-30")
        public static final RecordingLengthBucketGetMeetingObservabilityMeetings _15Minus30;

        @yu2(name = "30-60")
        public static final RecordingLengthBucketGetMeetingObservabilityMeetings _30Minus60;

        @yu2(name = "5-15")
        public static final RecordingLengthBucketGetMeetingObservabilityMeetings _5Minus15;

        @yu2(name = "60-90")
        public static final RecordingLengthBucketGetMeetingObservabilityMeetings _60Minus90;

        @yu2(name = "90+")
        public static final RecordingLengthBucketGetMeetingObservabilityMeetings _90Plus;

        /* renamed from: e */
        public static final /* synthetic */ RecordingLengthBucketGetMeetingObservabilityMeetings[] f13173e;

        /* renamed from: d */
        public final String f13174d;

        static {
            RecordingLengthBucketGetMeetingObservabilityMeetings recordingLengthBucketGetMeetingObservabilityMeetings = new RecordingLengthBucketGetMeetingObservabilityMeetings("Unknown", 0, "unknown");
            Unknown = recordingLengthBucketGetMeetingObservabilityMeetings;
            RecordingLengthBucketGetMeetingObservabilityMeetings recordingLengthBucketGetMeetingObservabilityMeetings2 = new RecordingLengthBucketGetMeetingObservabilityMeetings("_0Minus5", 1, "0-5");
            _0Minus5 = recordingLengthBucketGetMeetingObservabilityMeetings2;
            RecordingLengthBucketGetMeetingObservabilityMeetings recordingLengthBucketGetMeetingObservabilityMeetings3 = new RecordingLengthBucketGetMeetingObservabilityMeetings("_5Minus15", 2, "5-15");
            _5Minus15 = recordingLengthBucketGetMeetingObservabilityMeetings3;
            RecordingLengthBucketGetMeetingObservabilityMeetings recordingLengthBucketGetMeetingObservabilityMeetings4 = new RecordingLengthBucketGetMeetingObservabilityMeetings("_15Minus30", 3, "15-30");
            _15Minus30 = recordingLengthBucketGetMeetingObservabilityMeetings4;
            RecordingLengthBucketGetMeetingObservabilityMeetings recordingLengthBucketGetMeetingObservabilityMeetings5 = new RecordingLengthBucketGetMeetingObservabilityMeetings("_30Minus60", 4, "30-60");
            _30Minus60 = recordingLengthBucketGetMeetingObservabilityMeetings5;
            RecordingLengthBucketGetMeetingObservabilityMeetings recordingLengthBucketGetMeetingObservabilityMeetings6 = new RecordingLengthBucketGetMeetingObservabilityMeetings("_60Minus90", 5, "60-90");
            _60Minus90 = recordingLengthBucketGetMeetingObservabilityMeetings6;
            RecordingLengthBucketGetMeetingObservabilityMeetings recordingLengthBucketGetMeetingObservabilityMeetings7 = new RecordingLengthBucketGetMeetingObservabilityMeetings("_90Plus", 6, "90+");
            _90Plus = recordingLengthBucketGetMeetingObservabilityMeetings7;
            RecordingLengthBucketGetMeetingObservabilityMeetings[] recordingLengthBucketGetMeetingObservabilityMeetingsArr = {recordingLengthBucketGetMeetingObservabilityMeetings, recordingLengthBucketGetMeetingObservabilityMeetings2, recordingLengthBucketGetMeetingObservabilityMeetings3, recordingLengthBucketGetMeetingObservabilityMeetings4, recordingLengthBucketGetMeetingObservabilityMeetings5, recordingLengthBucketGetMeetingObservabilityMeetings6, recordingLengthBucketGetMeetingObservabilityMeetings7};
            f13173e = recordingLengthBucketGetMeetingObservabilityMeetingsArr;
            AbstractC3261a.m14855a(recordingLengthBucketGetMeetingObservabilityMeetingsArr);
        }

        public RecordingLengthBucketGetMeetingObservabilityMeetings(String str, int i, String str2) {
            this.f13174d = str2;
        }

        public static RecordingLengthBucketGetMeetingObservabilityMeetings valueOf(String str) {
            return (RecordingLengthBucketGetMeetingObservabilityMeetings) Enum.valueOf(RecordingLengthBucketGetMeetingObservabilityMeetings.class, str);
        }

        public static RecordingLengthBucketGetMeetingObservabilityMeetings[] values() {
            return (RecordingLengthBucketGetMeetingObservabilityMeetings[]) f13173e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13174d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetMeetingObservabilityTrend;", "", "Unknown", "_0Minus5", "_5Minus15", "_15Minus30", "_30Minus60", "_60Minus90", "_90Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class RecordingLengthBucketGetMeetingObservabilityTrend {

        @yu2(name = "unknown")
        public static final RecordingLengthBucketGetMeetingObservabilityTrend Unknown;

        @yu2(name = "0-5")
        public static final RecordingLengthBucketGetMeetingObservabilityTrend _0Minus5;

        @yu2(name = "15-30")
        public static final RecordingLengthBucketGetMeetingObservabilityTrend _15Minus30;

        @yu2(name = "30-60")
        public static final RecordingLengthBucketGetMeetingObservabilityTrend _30Minus60;

        @yu2(name = "5-15")
        public static final RecordingLengthBucketGetMeetingObservabilityTrend _5Minus15;

        @yu2(name = "60-90")
        public static final RecordingLengthBucketGetMeetingObservabilityTrend _60Minus90;

        @yu2(name = "90+")
        public static final RecordingLengthBucketGetMeetingObservabilityTrend _90Plus;

        /* renamed from: e */
        public static final /* synthetic */ RecordingLengthBucketGetMeetingObservabilityTrend[] f13175e;

        /* renamed from: d */
        public final String f13176d;

        static {
            RecordingLengthBucketGetMeetingObservabilityTrend recordingLengthBucketGetMeetingObservabilityTrend = new RecordingLengthBucketGetMeetingObservabilityTrend("Unknown", 0, "unknown");
            Unknown = recordingLengthBucketGetMeetingObservabilityTrend;
            RecordingLengthBucketGetMeetingObservabilityTrend recordingLengthBucketGetMeetingObservabilityTrend2 = new RecordingLengthBucketGetMeetingObservabilityTrend("_0Minus5", 1, "0-5");
            _0Minus5 = recordingLengthBucketGetMeetingObservabilityTrend2;
            RecordingLengthBucketGetMeetingObservabilityTrend recordingLengthBucketGetMeetingObservabilityTrend3 = new RecordingLengthBucketGetMeetingObservabilityTrend("_5Minus15", 2, "5-15");
            _5Minus15 = recordingLengthBucketGetMeetingObservabilityTrend3;
            RecordingLengthBucketGetMeetingObservabilityTrend recordingLengthBucketGetMeetingObservabilityTrend4 = new RecordingLengthBucketGetMeetingObservabilityTrend("_15Minus30", 3, "15-30");
            _15Minus30 = recordingLengthBucketGetMeetingObservabilityTrend4;
            RecordingLengthBucketGetMeetingObservabilityTrend recordingLengthBucketGetMeetingObservabilityTrend5 = new RecordingLengthBucketGetMeetingObservabilityTrend("_30Minus60", 4, "30-60");
            _30Minus60 = recordingLengthBucketGetMeetingObservabilityTrend5;
            RecordingLengthBucketGetMeetingObservabilityTrend recordingLengthBucketGetMeetingObservabilityTrend6 = new RecordingLengthBucketGetMeetingObservabilityTrend("_60Minus90", 5, "60-90");
            _60Minus90 = recordingLengthBucketGetMeetingObservabilityTrend6;
            RecordingLengthBucketGetMeetingObservabilityTrend recordingLengthBucketGetMeetingObservabilityTrend7 = new RecordingLengthBucketGetMeetingObservabilityTrend("_90Plus", 6, "90+");
            _90Plus = recordingLengthBucketGetMeetingObservabilityTrend7;
            RecordingLengthBucketGetMeetingObservabilityTrend[] recordingLengthBucketGetMeetingObservabilityTrendArr = {recordingLengthBucketGetMeetingObservabilityTrend, recordingLengthBucketGetMeetingObservabilityTrend2, recordingLengthBucketGetMeetingObservabilityTrend3, recordingLengthBucketGetMeetingObservabilityTrend4, recordingLengthBucketGetMeetingObservabilityTrend5, recordingLengthBucketGetMeetingObservabilityTrend6, recordingLengthBucketGetMeetingObservabilityTrend7};
            f13175e = recordingLengthBucketGetMeetingObservabilityTrendArr;
            AbstractC3261a.m14855a(recordingLengthBucketGetMeetingObservabilityTrendArr);
        }

        public RecordingLengthBucketGetMeetingObservabilityTrend(String str, int i, String str2) {
            this.f13176d = str2;
        }

        public static RecordingLengthBucketGetMeetingObservabilityTrend valueOf(String str) {
            return (RecordingLengthBucketGetMeetingObservabilityTrend) Enum.valueOf(RecordingLengthBucketGetMeetingObservabilityTrend.class, str);
        }

        public static RecordingLengthBucketGetMeetingObservabilityTrend[] values() {
            return (RecordingLengthBucketGetMeetingObservabilityTrend[]) f13175e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13176d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetSummaryChipCohorts;", "", "Unknown", "_0Minus5", "_5Minus15", "_15Minus30", "_30Minus60", "_60Minus90", "_90Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class RecordingLengthBucketGetSummaryChipCohorts {

        @yu2(name = "unknown")
        public static final RecordingLengthBucketGetSummaryChipCohorts Unknown;

        @yu2(name = "0-5")
        public static final RecordingLengthBucketGetSummaryChipCohorts _0Minus5;

        @yu2(name = "15-30")
        public static final RecordingLengthBucketGetSummaryChipCohorts _15Minus30;

        @yu2(name = "30-60")
        public static final RecordingLengthBucketGetSummaryChipCohorts _30Minus60;

        @yu2(name = "5-15")
        public static final RecordingLengthBucketGetSummaryChipCohorts _5Minus15;

        @yu2(name = "60-90")
        public static final RecordingLengthBucketGetSummaryChipCohorts _60Minus90;

        @yu2(name = "90+")
        public static final RecordingLengthBucketGetSummaryChipCohorts _90Plus;

        /* renamed from: e */
        public static final /* synthetic */ RecordingLengthBucketGetSummaryChipCohorts[] f13177e;

        /* renamed from: d */
        public final String f13178d;

        static {
            RecordingLengthBucketGetSummaryChipCohorts recordingLengthBucketGetSummaryChipCohorts = new RecordingLengthBucketGetSummaryChipCohorts("Unknown", 0, "unknown");
            Unknown = recordingLengthBucketGetSummaryChipCohorts;
            RecordingLengthBucketGetSummaryChipCohorts recordingLengthBucketGetSummaryChipCohorts2 = new RecordingLengthBucketGetSummaryChipCohorts("_0Minus5", 1, "0-5");
            _0Minus5 = recordingLengthBucketGetSummaryChipCohorts2;
            RecordingLengthBucketGetSummaryChipCohorts recordingLengthBucketGetSummaryChipCohorts3 = new RecordingLengthBucketGetSummaryChipCohorts("_5Minus15", 2, "5-15");
            _5Minus15 = recordingLengthBucketGetSummaryChipCohorts3;
            RecordingLengthBucketGetSummaryChipCohorts recordingLengthBucketGetSummaryChipCohorts4 = new RecordingLengthBucketGetSummaryChipCohorts("_15Minus30", 3, "15-30");
            _15Minus30 = recordingLengthBucketGetSummaryChipCohorts4;
            RecordingLengthBucketGetSummaryChipCohorts recordingLengthBucketGetSummaryChipCohorts5 = new RecordingLengthBucketGetSummaryChipCohorts("_30Minus60", 4, "30-60");
            _30Minus60 = recordingLengthBucketGetSummaryChipCohorts5;
            RecordingLengthBucketGetSummaryChipCohorts recordingLengthBucketGetSummaryChipCohorts6 = new RecordingLengthBucketGetSummaryChipCohorts("_60Minus90", 5, "60-90");
            _60Minus90 = recordingLengthBucketGetSummaryChipCohorts6;
            RecordingLengthBucketGetSummaryChipCohorts recordingLengthBucketGetSummaryChipCohorts7 = new RecordingLengthBucketGetSummaryChipCohorts("_90Plus", 6, "90+");
            _90Plus = recordingLengthBucketGetSummaryChipCohorts7;
            RecordingLengthBucketGetSummaryChipCohorts[] recordingLengthBucketGetSummaryChipCohortsArr = {recordingLengthBucketGetSummaryChipCohorts, recordingLengthBucketGetSummaryChipCohorts2, recordingLengthBucketGetSummaryChipCohorts3, recordingLengthBucketGetSummaryChipCohorts4, recordingLengthBucketGetSummaryChipCohorts5, recordingLengthBucketGetSummaryChipCohorts6, recordingLengthBucketGetSummaryChipCohorts7};
            f13177e = recordingLengthBucketGetSummaryChipCohortsArr;
            AbstractC3261a.m14855a(recordingLengthBucketGetSummaryChipCohortsArr);
        }

        public RecordingLengthBucketGetSummaryChipCohorts(String str, int i, String str2) {
            this.f13178d = str2;
        }

        public static RecordingLengthBucketGetSummaryChipCohorts valueOf(String str) {
            return (RecordingLengthBucketGetSummaryChipCohorts) Enum.valueOf(RecordingLengthBucketGetSummaryChipCohorts.class, str);
        }

        public static RecordingLengthBucketGetSummaryChipCohorts[] values() {
            return (RecordingLengthBucketGetSummaryChipCohorts[]) f13177e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13178d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetSummaryChipObservability;", "", "Unknown", "_0Minus5", "_5Minus15", "_15Minus30", "_30Minus60", "_60Minus90", "_90Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class RecordingLengthBucketGetSummaryChipObservability {

        @yu2(name = "unknown")
        public static final RecordingLengthBucketGetSummaryChipObservability Unknown;

        @yu2(name = "0-5")
        public static final RecordingLengthBucketGetSummaryChipObservability _0Minus5;

        @yu2(name = "15-30")
        public static final RecordingLengthBucketGetSummaryChipObservability _15Minus30;

        @yu2(name = "30-60")
        public static final RecordingLengthBucketGetSummaryChipObservability _30Minus60;

        @yu2(name = "5-15")
        public static final RecordingLengthBucketGetSummaryChipObservability _5Minus15;

        @yu2(name = "60-90")
        public static final RecordingLengthBucketGetSummaryChipObservability _60Minus90;

        @yu2(name = "90+")
        public static final RecordingLengthBucketGetSummaryChipObservability _90Plus;

        /* renamed from: e */
        public static final /* synthetic */ RecordingLengthBucketGetSummaryChipObservability[] f13179e;

        /* renamed from: d */
        public final String f13180d;

        static {
            RecordingLengthBucketGetSummaryChipObservability recordingLengthBucketGetSummaryChipObservability = new RecordingLengthBucketGetSummaryChipObservability("Unknown", 0, "unknown");
            Unknown = recordingLengthBucketGetSummaryChipObservability;
            RecordingLengthBucketGetSummaryChipObservability recordingLengthBucketGetSummaryChipObservability2 = new RecordingLengthBucketGetSummaryChipObservability("_0Minus5", 1, "0-5");
            _0Minus5 = recordingLengthBucketGetSummaryChipObservability2;
            RecordingLengthBucketGetSummaryChipObservability recordingLengthBucketGetSummaryChipObservability3 = new RecordingLengthBucketGetSummaryChipObservability("_5Minus15", 2, "5-15");
            _5Minus15 = recordingLengthBucketGetSummaryChipObservability3;
            RecordingLengthBucketGetSummaryChipObservability recordingLengthBucketGetSummaryChipObservability4 = new RecordingLengthBucketGetSummaryChipObservability("_15Minus30", 3, "15-30");
            _15Minus30 = recordingLengthBucketGetSummaryChipObservability4;
            RecordingLengthBucketGetSummaryChipObservability recordingLengthBucketGetSummaryChipObservability5 = new RecordingLengthBucketGetSummaryChipObservability("_30Minus60", 4, "30-60");
            _30Minus60 = recordingLengthBucketGetSummaryChipObservability5;
            RecordingLengthBucketGetSummaryChipObservability recordingLengthBucketGetSummaryChipObservability6 = new RecordingLengthBucketGetSummaryChipObservability("_60Minus90", 5, "60-90");
            _60Minus90 = recordingLengthBucketGetSummaryChipObservability6;
            RecordingLengthBucketGetSummaryChipObservability recordingLengthBucketGetSummaryChipObservability7 = new RecordingLengthBucketGetSummaryChipObservability("_90Plus", 6, "90+");
            _90Plus = recordingLengthBucketGetSummaryChipObservability7;
            RecordingLengthBucketGetSummaryChipObservability[] recordingLengthBucketGetSummaryChipObservabilityArr = {recordingLengthBucketGetSummaryChipObservability, recordingLengthBucketGetSummaryChipObservability2, recordingLengthBucketGetSummaryChipObservability3, recordingLengthBucketGetSummaryChipObservability4, recordingLengthBucketGetSummaryChipObservability5, recordingLengthBucketGetSummaryChipObservability6, recordingLengthBucketGetSummaryChipObservability7};
            f13179e = recordingLengthBucketGetSummaryChipObservabilityArr;
            AbstractC3261a.m14855a(recordingLengthBucketGetSummaryChipObservabilityArr);
        }

        public RecordingLengthBucketGetSummaryChipObservability(String str, int i, String str2) {
            this.f13180d = str2;
        }

        public static RecordingLengthBucketGetSummaryChipObservability valueOf(String str) {
            return (RecordingLengthBucketGetSummaryChipObservability) Enum.valueOf(RecordingLengthBucketGetSummaryChipObservability.class, str);
        }

        public static RecordingLengthBucketGetSummaryChipObservability[] values() {
            return (RecordingLengthBucketGetSummaryChipObservability[]) f13179e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13180d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$RecordingLengthBucketGetSummaryChipTrend;", "", "Unknown", "_0Minus5", "_5Minus15", "_15Minus30", "_30Minus60", "_60Minus90", "_90Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class RecordingLengthBucketGetSummaryChipTrend {

        @yu2(name = "unknown")
        public static final RecordingLengthBucketGetSummaryChipTrend Unknown;

        @yu2(name = "0-5")
        public static final RecordingLengthBucketGetSummaryChipTrend _0Minus5;

        @yu2(name = "15-30")
        public static final RecordingLengthBucketGetSummaryChipTrend _15Minus30;

        @yu2(name = "30-60")
        public static final RecordingLengthBucketGetSummaryChipTrend _30Minus60;

        @yu2(name = "5-15")
        public static final RecordingLengthBucketGetSummaryChipTrend _5Minus15;

        @yu2(name = "60-90")
        public static final RecordingLengthBucketGetSummaryChipTrend _60Minus90;

        @yu2(name = "90+")
        public static final RecordingLengthBucketGetSummaryChipTrend _90Plus;

        /* renamed from: e */
        public static final /* synthetic */ RecordingLengthBucketGetSummaryChipTrend[] f13181e;

        /* renamed from: d */
        public final String f13182d;

        static {
            RecordingLengthBucketGetSummaryChipTrend recordingLengthBucketGetSummaryChipTrend = new RecordingLengthBucketGetSummaryChipTrend("Unknown", 0, "unknown");
            Unknown = recordingLengthBucketGetSummaryChipTrend;
            RecordingLengthBucketGetSummaryChipTrend recordingLengthBucketGetSummaryChipTrend2 = new RecordingLengthBucketGetSummaryChipTrend("_0Minus5", 1, "0-5");
            _0Minus5 = recordingLengthBucketGetSummaryChipTrend2;
            RecordingLengthBucketGetSummaryChipTrend recordingLengthBucketGetSummaryChipTrend3 = new RecordingLengthBucketGetSummaryChipTrend("_5Minus15", 2, "5-15");
            _5Minus15 = recordingLengthBucketGetSummaryChipTrend3;
            RecordingLengthBucketGetSummaryChipTrend recordingLengthBucketGetSummaryChipTrend4 = new RecordingLengthBucketGetSummaryChipTrend("_15Minus30", 3, "15-30");
            _15Minus30 = recordingLengthBucketGetSummaryChipTrend4;
            RecordingLengthBucketGetSummaryChipTrend recordingLengthBucketGetSummaryChipTrend5 = new RecordingLengthBucketGetSummaryChipTrend("_30Minus60", 4, "30-60");
            _30Minus60 = recordingLengthBucketGetSummaryChipTrend5;
            RecordingLengthBucketGetSummaryChipTrend recordingLengthBucketGetSummaryChipTrend6 = new RecordingLengthBucketGetSummaryChipTrend("_60Minus90", 5, "60-90");
            _60Minus90 = recordingLengthBucketGetSummaryChipTrend6;
            RecordingLengthBucketGetSummaryChipTrend recordingLengthBucketGetSummaryChipTrend7 = new RecordingLengthBucketGetSummaryChipTrend("_90Plus", 6, "90+");
            _90Plus = recordingLengthBucketGetSummaryChipTrend7;
            RecordingLengthBucketGetSummaryChipTrend[] recordingLengthBucketGetSummaryChipTrendArr = {recordingLengthBucketGetSummaryChipTrend, recordingLengthBucketGetSummaryChipTrend2, recordingLengthBucketGetSummaryChipTrend3, recordingLengthBucketGetSummaryChipTrend4, recordingLengthBucketGetSummaryChipTrend5, recordingLengthBucketGetSummaryChipTrend6, recordingLengthBucketGetSummaryChipTrend7};
            f13181e = recordingLengthBucketGetSummaryChipTrendArr;
            AbstractC3261a.m14855a(recordingLengthBucketGetSummaryChipTrendArr);
        }

        public RecordingLengthBucketGetSummaryChipTrend(String str, int i, String str2) {
            this.f13182d = str2;
        }

        public static RecordingLengthBucketGetSummaryChipTrend valueOf(String str) {
            return (RecordingLengthBucketGetSummaryChipTrend) Enum.valueOf(RecordingLengthBucketGetSummaryChipTrend.class, str);
        }

        public static RecordingLengthBucketGetSummaryChipTrend[] values() {
            return (RecordingLengthBucketGetSummaryChipTrend[]) f13181e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13182d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetMeetingObservability;", "", "Unknown", "_1", "_2Minus3", "_4Minus8", "_9Minus20", "_21Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class UserMeetingBucketGetMeetingObservability {

        @yu2(name = "unknown")
        public static final UserMeetingBucketGetMeetingObservability Unknown;

        /* renamed from: _1 */
        @yu2(name = "1")
        public static final UserMeetingBucketGetMeetingObservability f13183_1;

        @yu2(name = "21+")
        public static final UserMeetingBucketGetMeetingObservability _21Plus;

        @yu2(name = "2-3")
        public static final UserMeetingBucketGetMeetingObservability _2Minus3;

        @yu2(name = "4-8")
        public static final UserMeetingBucketGetMeetingObservability _4Minus8;

        @yu2(name = "9-20")
        public static final UserMeetingBucketGetMeetingObservability _9Minus20;

        /* renamed from: e */
        public static final /* synthetic */ UserMeetingBucketGetMeetingObservability[] f13184e;

        /* renamed from: d */
        public final String f13185d;

        static {
            UserMeetingBucketGetMeetingObservability userMeetingBucketGetMeetingObservability = new UserMeetingBucketGetMeetingObservability("Unknown", 0, "unknown");
            Unknown = userMeetingBucketGetMeetingObservability;
            UserMeetingBucketGetMeetingObservability userMeetingBucketGetMeetingObservability2 = new UserMeetingBucketGetMeetingObservability("_1", 1, "1");
            f13183_1 = userMeetingBucketGetMeetingObservability2;
            UserMeetingBucketGetMeetingObservability userMeetingBucketGetMeetingObservability3 = new UserMeetingBucketGetMeetingObservability("_2Minus3", 2, "2-3");
            _2Minus3 = userMeetingBucketGetMeetingObservability3;
            UserMeetingBucketGetMeetingObservability userMeetingBucketGetMeetingObservability4 = new UserMeetingBucketGetMeetingObservability("_4Minus8", 3, "4-8");
            _4Minus8 = userMeetingBucketGetMeetingObservability4;
            UserMeetingBucketGetMeetingObservability userMeetingBucketGetMeetingObservability5 = new UserMeetingBucketGetMeetingObservability("_9Minus20", 4, "9-20");
            _9Minus20 = userMeetingBucketGetMeetingObservability5;
            UserMeetingBucketGetMeetingObservability userMeetingBucketGetMeetingObservability6 = new UserMeetingBucketGetMeetingObservability("_21Plus", 5, "21+");
            _21Plus = userMeetingBucketGetMeetingObservability6;
            UserMeetingBucketGetMeetingObservability[] userMeetingBucketGetMeetingObservabilityArr = {userMeetingBucketGetMeetingObservability, userMeetingBucketGetMeetingObservability2, userMeetingBucketGetMeetingObservability3, userMeetingBucketGetMeetingObservability4, userMeetingBucketGetMeetingObservability5, userMeetingBucketGetMeetingObservability6};
            f13184e = userMeetingBucketGetMeetingObservabilityArr;
            AbstractC3261a.m14855a(userMeetingBucketGetMeetingObservabilityArr);
        }

        public UserMeetingBucketGetMeetingObservability(String str, int i, String str2) {
            this.f13185d = str2;
        }

        public static UserMeetingBucketGetMeetingObservability valueOf(String str) {
            return (UserMeetingBucketGetMeetingObservability) Enum.valueOf(UserMeetingBucketGetMeetingObservability.class, str);
        }

        public static UserMeetingBucketGetMeetingObservability[] values() {
            return (UserMeetingBucketGetMeetingObservability[]) f13184e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13185d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetMeetingObservabilityCohorts;", "", "Unknown", "_1", "_2Minus3", "_4Minus8", "_9Minus20", "_21Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class UserMeetingBucketGetMeetingObservabilityCohorts {

        @yu2(name = "unknown")
        public static final UserMeetingBucketGetMeetingObservabilityCohorts Unknown;

        /* renamed from: _1 */
        @yu2(name = "1")
        public static final UserMeetingBucketGetMeetingObservabilityCohorts f13186_1;

        @yu2(name = "21+")
        public static final UserMeetingBucketGetMeetingObservabilityCohorts _21Plus;

        @yu2(name = "2-3")
        public static final UserMeetingBucketGetMeetingObservabilityCohorts _2Minus3;

        @yu2(name = "4-8")
        public static final UserMeetingBucketGetMeetingObservabilityCohorts _4Minus8;

        @yu2(name = "9-20")
        public static final UserMeetingBucketGetMeetingObservabilityCohorts _9Minus20;

        /* renamed from: e */
        public static final /* synthetic */ UserMeetingBucketGetMeetingObservabilityCohorts[] f13187e;

        /* renamed from: d */
        public final String f13188d;

        static {
            UserMeetingBucketGetMeetingObservabilityCohorts userMeetingBucketGetMeetingObservabilityCohorts = new UserMeetingBucketGetMeetingObservabilityCohorts("Unknown", 0, "unknown");
            Unknown = userMeetingBucketGetMeetingObservabilityCohorts;
            UserMeetingBucketGetMeetingObservabilityCohorts userMeetingBucketGetMeetingObservabilityCohorts2 = new UserMeetingBucketGetMeetingObservabilityCohorts("_1", 1, "1");
            f13186_1 = userMeetingBucketGetMeetingObservabilityCohorts2;
            UserMeetingBucketGetMeetingObservabilityCohorts userMeetingBucketGetMeetingObservabilityCohorts3 = new UserMeetingBucketGetMeetingObservabilityCohorts("_2Minus3", 2, "2-3");
            _2Minus3 = userMeetingBucketGetMeetingObservabilityCohorts3;
            UserMeetingBucketGetMeetingObservabilityCohorts userMeetingBucketGetMeetingObservabilityCohorts4 = new UserMeetingBucketGetMeetingObservabilityCohorts("_4Minus8", 3, "4-8");
            _4Minus8 = userMeetingBucketGetMeetingObservabilityCohorts4;
            UserMeetingBucketGetMeetingObservabilityCohorts userMeetingBucketGetMeetingObservabilityCohorts5 = new UserMeetingBucketGetMeetingObservabilityCohorts("_9Minus20", 4, "9-20");
            _9Minus20 = userMeetingBucketGetMeetingObservabilityCohorts5;
            UserMeetingBucketGetMeetingObservabilityCohorts userMeetingBucketGetMeetingObservabilityCohorts6 = new UserMeetingBucketGetMeetingObservabilityCohorts("_21Plus", 5, "21+");
            _21Plus = userMeetingBucketGetMeetingObservabilityCohorts6;
            UserMeetingBucketGetMeetingObservabilityCohorts[] userMeetingBucketGetMeetingObservabilityCohortsArr = {userMeetingBucketGetMeetingObservabilityCohorts, userMeetingBucketGetMeetingObservabilityCohorts2, userMeetingBucketGetMeetingObservabilityCohorts3, userMeetingBucketGetMeetingObservabilityCohorts4, userMeetingBucketGetMeetingObservabilityCohorts5, userMeetingBucketGetMeetingObservabilityCohorts6};
            f13187e = userMeetingBucketGetMeetingObservabilityCohortsArr;
            AbstractC3261a.m14855a(userMeetingBucketGetMeetingObservabilityCohortsArr);
        }

        public UserMeetingBucketGetMeetingObservabilityCohorts(String str, int i, String str2) {
            this.f13188d = str2;
        }

        public static UserMeetingBucketGetMeetingObservabilityCohorts valueOf(String str) {
            return (UserMeetingBucketGetMeetingObservabilityCohorts) Enum.valueOf(UserMeetingBucketGetMeetingObservabilityCohorts.class, str);
        }

        public static UserMeetingBucketGetMeetingObservabilityCohorts[] values() {
            return (UserMeetingBucketGetMeetingObservabilityCohorts[]) f13187e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13188d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetMeetingObservabilityMeetings;", "", "Unknown", "_1", "_2Minus3", "_4Minus8", "_9Minus20", "_21Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class UserMeetingBucketGetMeetingObservabilityMeetings {

        @yu2(name = "unknown")
        public static final UserMeetingBucketGetMeetingObservabilityMeetings Unknown;

        /* renamed from: _1 */
        @yu2(name = "1")
        public static final UserMeetingBucketGetMeetingObservabilityMeetings f13189_1;

        @yu2(name = "21+")
        public static final UserMeetingBucketGetMeetingObservabilityMeetings _21Plus;

        @yu2(name = "2-3")
        public static final UserMeetingBucketGetMeetingObservabilityMeetings _2Minus3;

        @yu2(name = "4-8")
        public static final UserMeetingBucketGetMeetingObservabilityMeetings _4Minus8;

        @yu2(name = "9-20")
        public static final UserMeetingBucketGetMeetingObservabilityMeetings _9Minus20;

        /* renamed from: e */
        public static final /* synthetic */ UserMeetingBucketGetMeetingObservabilityMeetings[] f13190e;

        /* renamed from: d */
        public final String f13191d;

        static {
            UserMeetingBucketGetMeetingObservabilityMeetings userMeetingBucketGetMeetingObservabilityMeetings = new UserMeetingBucketGetMeetingObservabilityMeetings("Unknown", 0, "unknown");
            Unknown = userMeetingBucketGetMeetingObservabilityMeetings;
            UserMeetingBucketGetMeetingObservabilityMeetings userMeetingBucketGetMeetingObservabilityMeetings2 = new UserMeetingBucketGetMeetingObservabilityMeetings("_1", 1, "1");
            f13189_1 = userMeetingBucketGetMeetingObservabilityMeetings2;
            UserMeetingBucketGetMeetingObservabilityMeetings userMeetingBucketGetMeetingObservabilityMeetings3 = new UserMeetingBucketGetMeetingObservabilityMeetings("_2Minus3", 2, "2-3");
            _2Minus3 = userMeetingBucketGetMeetingObservabilityMeetings3;
            UserMeetingBucketGetMeetingObservabilityMeetings userMeetingBucketGetMeetingObservabilityMeetings4 = new UserMeetingBucketGetMeetingObservabilityMeetings("_4Minus8", 3, "4-8");
            _4Minus8 = userMeetingBucketGetMeetingObservabilityMeetings4;
            UserMeetingBucketGetMeetingObservabilityMeetings userMeetingBucketGetMeetingObservabilityMeetings5 = new UserMeetingBucketGetMeetingObservabilityMeetings("_9Minus20", 4, "9-20");
            _9Minus20 = userMeetingBucketGetMeetingObservabilityMeetings5;
            UserMeetingBucketGetMeetingObservabilityMeetings userMeetingBucketGetMeetingObservabilityMeetings6 = new UserMeetingBucketGetMeetingObservabilityMeetings("_21Plus", 5, "21+");
            _21Plus = userMeetingBucketGetMeetingObservabilityMeetings6;
            UserMeetingBucketGetMeetingObservabilityMeetings[] userMeetingBucketGetMeetingObservabilityMeetingsArr = {userMeetingBucketGetMeetingObservabilityMeetings, userMeetingBucketGetMeetingObservabilityMeetings2, userMeetingBucketGetMeetingObservabilityMeetings3, userMeetingBucketGetMeetingObservabilityMeetings4, userMeetingBucketGetMeetingObservabilityMeetings5, userMeetingBucketGetMeetingObservabilityMeetings6};
            f13190e = userMeetingBucketGetMeetingObservabilityMeetingsArr;
            AbstractC3261a.m14855a(userMeetingBucketGetMeetingObservabilityMeetingsArr);
        }

        public UserMeetingBucketGetMeetingObservabilityMeetings(String str, int i, String str2) {
            this.f13191d = str2;
        }

        public static UserMeetingBucketGetMeetingObservabilityMeetings valueOf(String str) {
            return (UserMeetingBucketGetMeetingObservabilityMeetings) Enum.valueOf(UserMeetingBucketGetMeetingObservabilityMeetings.class, str);
        }

        public static UserMeetingBucketGetMeetingObservabilityMeetings[] values() {
            return (UserMeetingBucketGetMeetingObservabilityMeetings[]) f13190e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13191d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetMeetingObservabilityTrend;", "", "Unknown", "_1", "_2Minus3", "_4Minus8", "_9Minus20", "_21Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class UserMeetingBucketGetMeetingObservabilityTrend {

        @yu2(name = "unknown")
        public static final UserMeetingBucketGetMeetingObservabilityTrend Unknown;

        /* renamed from: _1 */
        @yu2(name = "1")
        public static final UserMeetingBucketGetMeetingObservabilityTrend f13192_1;

        @yu2(name = "21+")
        public static final UserMeetingBucketGetMeetingObservabilityTrend _21Plus;

        @yu2(name = "2-3")
        public static final UserMeetingBucketGetMeetingObservabilityTrend _2Minus3;

        @yu2(name = "4-8")
        public static final UserMeetingBucketGetMeetingObservabilityTrend _4Minus8;

        @yu2(name = "9-20")
        public static final UserMeetingBucketGetMeetingObservabilityTrend _9Minus20;

        /* renamed from: e */
        public static final /* synthetic */ UserMeetingBucketGetMeetingObservabilityTrend[] f13193e;

        /* renamed from: d */
        public final String f13194d;

        static {
            UserMeetingBucketGetMeetingObservabilityTrend userMeetingBucketGetMeetingObservabilityTrend = new UserMeetingBucketGetMeetingObservabilityTrend("Unknown", 0, "unknown");
            Unknown = userMeetingBucketGetMeetingObservabilityTrend;
            UserMeetingBucketGetMeetingObservabilityTrend userMeetingBucketGetMeetingObservabilityTrend2 = new UserMeetingBucketGetMeetingObservabilityTrend("_1", 1, "1");
            f13192_1 = userMeetingBucketGetMeetingObservabilityTrend2;
            UserMeetingBucketGetMeetingObservabilityTrend userMeetingBucketGetMeetingObservabilityTrend3 = new UserMeetingBucketGetMeetingObservabilityTrend("_2Minus3", 2, "2-3");
            _2Minus3 = userMeetingBucketGetMeetingObservabilityTrend3;
            UserMeetingBucketGetMeetingObservabilityTrend userMeetingBucketGetMeetingObservabilityTrend4 = new UserMeetingBucketGetMeetingObservabilityTrend("_4Minus8", 3, "4-8");
            _4Minus8 = userMeetingBucketGetMeetingObservabilityTrend4;
            UserMeetingBucketGetMeetingObservabilityTrend userMeetingBucketGetMeetingObservabilityTrend5 = new UserMeetingBucketGetMeetingObservabilityTrend("_9Minus20", 4, "9-20");
            _9Minus20 = userMeetingBucketGetMeetingObservabilityTrend5;
            UserMeetingBucketGetMeetingObservabilityTrend userMeetingBucketGetMeetingObservabilityTrend6 = new UserMeetingBucketGetMeetingObservabilityTrend("_21Plus", 5, "21+");
            _21Plus = userMeetingBucketGetMeetingObservabilityTrend6;
            UserMeetingBucketGetMeetingObservabilityTrend[] userMeetingBucketGetMeetingObservabilityTrendArr = {userMeetingBucketGetMeetingObservabilityTrend, userMeetingBucketGetMeetingObservabilityTrend2, userMeetingBucketGetMeetingObservabilityTrend3, userMeetingBucketGetMeetingObservabilityTrend4, userMeetingBucketGetMeetingObservabilityTrend5, userMeetingBucketGetMeetingObservabilityTrend6};
            f13193e = userMeetingBucketGetMeetingObservabilityTrendArr;
            AbstractC3261a.m14855a(userMeetingBucketGetMeetingObservabilityTrendArr);
        }

        public UserMeetingBucketGetMeetingObservabilityTrend(String str, int i, String str2) {
            this.f13194d = str2;
        }

        public static UserMeetingBucketGetMeetingObservabilityTrend valueOf(String str) {
            return (UserMeetingBucketGetMeetingObservabilityTrend) Enum.valueOf(UserMeetingBucketGetMeetingObservabilityTrend.class, str);
        }

        public static UserMeetingBucketGetMeetingObservabilityTrend[] values() {
            return (UserMeetingBucketGetMeetingObservabilityTrend[]) f13193e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13194d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetSummaryChipCohorts;", "", "Unknown", "_1", "_2Minus3", "_4Minus8", "_9Minus20", "_21Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class UserMeetingBucketGetSummaryChipCohorts {

        @yu2(name = "unknown")
        public static final UserMeetingBucketGetSummaryChipCohorts Unknown;

        /* renamed from: _1 */
        @yu2(name = "1")
        public static final UserMeetingBucketGetSummaryChipCohorts f13195_1;

        @yu2(name = "21+")
        public static final UserMeetingBucketGetSummaryChipCohorts _21Plus;

        @yu2(name = "2-3")
        public static final UserMeetingBucketGetSummaryChipCohorts _2Minus3;

        @yu2(name = "4-8")
        public static final UserMeetingBucketGetSummaryChipCohorts _4Minus8;

        @yu2(name = "9-20")
        public static final UserMeetingBucketGetSummaryChipCohorts _9Minus20;

        /* renamed from: e */
        public static final /* synthetic */ UserMeetingBucketGetSummaryChipCohorts[] f13196e;

        /* renamed from: d */
        public final String f13197d;

        static {
            UserMeetingBucketGetSummaryChipCohorts userMeetingBucketGetSummaryChipCohorts = new UserMeetingBucketGetSummaryChipCohorts("Unknown", 0, "unknown");
            Unknown = userMeetingBucketGetSummaryChipCohorts;
            UserMeetingBucketGetSummaryChipCohorts userMeetingBucketGetSummaryChipCohorts2 = new UserMeetingBucketGetSummaryChipCohorts("_1", 1, "1");
            f13195_1 = userMeetingBucketGetSummaryChipCohorts2;
            UserMeetingBucketGetSummaryChipCohorts userMeetingBucketGetSummaryChipCohorts3 = new UserMeetingBucketGetSummaryChipCohorts("_2Minus3", 2, "2-3");
            _2Minus3 = userMeetingBucketGetSummaryChipCohorts3;
            UserMeetingBucketGetSummaryChipCohorts userMeetingBucketGetSummaryChipCohorts4 = new UserMeetingBucketGetSummaryChipCohorts("_4Minus8", 3, "4-8");
            _4Minus8 = userMeetingBucketGetSummaryChipCohorts4;
            UserMeetingBucketGetSummaryChipCohorts userMeetingBucketGetSummaryChipCohorts5 = new UserMeetingBucketGetSummaryChipCohorts("_9Minus20", 4, "9-20");
            _9Minus20 = userMeetingBucketGetSummaryChipCohorts5;
            UserMeetingBucketGetSummaryChipCohorts userMeetingBucketGetSummaryChipCohorts6 = new UserMeetingBucketGetSummaryChipCohorts("_21Plus", 5, "21+");
            _21Plus = userMeetingBucketGetSummaryChipCohorts6;
            UserMeetingBucketGetSummaryChipCohorts[] userMeetingBucketGetSummaryChipCohortsArr = {userMeetingBucketGetSummaryChipCohorts, userMeetingBucketGetSummaryChipCohorts2, userMeetingBucketGetSummaryChipCohorts3, userMeetingBucketGetSummaryChipCohorts4, userMeetingBucketGetSummaryChipCohorts5, userMeetingBucketGetSummaryChipCohorts6};
            f13196e = userMeetingBucketGetSummaryChipCohortsArr;
            AbstractC3261a.m14855a(userMeetingBucketGetSummaryChipCohortsArr);
        }

        public UserMeetingBucketGetSummaryChipCohorts(String str, int i, String str2) {
            this.f13197d = str2;
        }

        public static UserMeetingBucketGetSummaryChipCohorts valueOf(String str) {
            return (UserMeetingBucketGetSummaryChipCohorts) Enum.valueOf(UserMeetingBucketGetSummaryChipCohorts.class, str);
        }

        public static UserMeetingBucketGetSummaryChipCohorts[] values() {
            return (UserMeetingBucketGetSummaryChipCohorts[]) f13196e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13197d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetSummaryChipObservability;", "", "Unknown", "_1", "_2Minus3", "_4Minus8", "_9Minus20", "_21Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class UserMeetingBucketGetSummaryChipObservability {

        @yu2(name = "unknown")
        public static final UserMeetingBucketGetSummaryChipObservability Unknown;

        /* renamed from: _1 */
        @yu2(name = "1")
        public static final UserMeetingBucketGetSummaryChipObservability f13198_1;

        @yu2(name = "21+")
        public static final UserMeetingBucketGetSummaryChipObservability _21Plus;

        @yu2(name = "2-3")
        public static final UserMeetingBucketGetSummaryChipObservability _2Minus3;

        @yu2(name = "4-8")
        public static final UserMeetingBucketGetSummaryChipObservability _4Minus8;

        @yu2(name = "9-20")
        public static final UserMeetingBucketGetSummaryChipObservability _9Minus20;

        /* renamed from: e */
        public static final /* synthetic */ UserMeetingBucketGetSummaryChipObservability[] f13199e;

        /* renamed from: d */
        public final String f13200d;

        static {
            UserMeetingBucketGetSummaryChipObservability userMeetingBucketGetSummaryChipObservability = new UserMeetingBucketGetSummaryChipObservability("Unknown", 0, "unknown");
            Unknown = userMeetingBucketGetSummaryChipObservability;
            UserMeetingBucketGetSummaryChipObservability userMeetingBucketGetSummaryChipObservability2 = new UserMeetingBucketGetSummaryChipObservability("_1", 1, "1");
            f13198_1 = userMeetingBucketGetSummaryChipObservability2;
            UserMeetingBucketGetSummaryChipObservability userMeetingBucketGetSummaryChipObservability3 = new UserMeetingBucketGetSummaryChipObservability("_2Minus3", 2, "2-3");
            _2Minus3 = userMeetingBucketGetSummaryChipObservability3;
            UserMeetingBucketGetSummaryChipObservability userMeetingBucketGetSummaryChipObservability4 = new UserMeetingBucketGetSummaryChipObservability("_4Minus8", 3, "4-8");
            _4Minus8 = userMeetingBucketGetSummaryChipObservability4;
            UserMeetingBucketGetSummaryChipObservability userMeetingBucketGetSummaryChipObservability5 = new UserMeetingBucketGetSummaryChipObservability("_9Minus20", 4, "9-20");
            _9Minus20 = userMeetingBucketGetSummaryChipObservability5;
            UserMeetingBucketGetSummaryChipObservability userMeetingBucketGetSummaryChipObservability6 = new UserMeetingBucketGetSummaryChipObservability("_21Plus", 5, "21+");
            _21Plus = userMeetingBucketGetSummaryChipObservability6;
            UserMeetingBucketGetSummaryChipObservability[] userMeetingBucketGetSummaryChipObservabilityArr = {userMeetingBucketGetSummaryChipObservability, userMeetingBucketGetSummaryChipObservability2, userMeetingBucketGetSummaryChipObservability3, userMeetingBucketGetSummaryChipObservability4, userMeetingBucketGetSummaryChipObservability5, userMeetingBucketGetSummaryChipObservability6};
            f13199e = userMeetingBucketGetSummaryChipObservabilityArr;
            AbstractC3261a.m14855a(userMeetingBucketGetSummaryChipObservabilityArr);
        }

        public UserMeetingBucketGetSummaryChipObservability(String str, int i, String str2) {
            this.f13200d = str2;
        }

        public static UserMeetingBucketGetSummaryChipObservability valueOf(String str) {
            return (UserMeetingBucketGetSummaryChipObservability) Enum.valueOf(UserMeetingBucketGetSummaryChipObservability.class, str);
        }

        public static UserMeetingBucketGetSummaryChipObservability[] values() {
            return (UserMeetingBucketGetSummaryChipObservability[]) f13199e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13200d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingObservabilityApi$UserMeetingBucketGetSummaryChipTrend;", "", "Unknown", "_1", "_2Minus3", "_4Minus8", "_9Minus20", "_21Plus", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class UserMeetingBucketGetSummaryChipTrend {

        @yu2(name = "unknown")
        public static final UserMeetingBucketGetSummaryChipTrend Unknown;

        /* renamed from: _1 */
        @yu2(name = "1")
        public static final UserMeetingBucketGetSummaryChipTrend f13201_1;

        @yu2(name = "21+")
        public static final UserMeetingBucketGetSummaryChipTrend _21Plus;

        @yu2(name = "2-3")
        public static final UserMeetingBucketGetSummaryChipTrend _2Minus3;

        @yu2(name = "4-8")
        public static final UserMeetingBucketGetSummaryChipTrend _4Minus8;

        @yu2(name = "9-20")
        public static final UserMeetingBucketGetSummaryChipTrend _9Minus20;

        /* renamed from: e */
        public static final /* synthetic */ UserMeetingBucketGetSummaryChipTrend[] f13202e;

        /* renamed from: d */
        public final String f13203d;

        static {
            UserMeetingBucketGetSummaryChipTrend userMeetingBucketGetSummaryChipTrend = new UserMeetingBucketGetSummaryChipTrend("Unknown", 0, "unknown");
            Unknown = userMeetingBucketGetSummaryChipTrend;
            UserMeetingBucketGetSummaryChipTrend userMeetingBucketGetSummaryChipTrend2 = new UserMeetingBucketGetSummaryChipTrend("_1", 1, "1");
            f13201_1 = userMeetingBucketGetSummaryChipTrend2;
            UserMeetingBucketGetSummaryChipTrend userMeetingBucketGetSummaryChipTrend3 = new UserMeetingBucketGetSummaryChipTrend("_2Minus3", 2, "2-3");
            _2Minus3 = userMeetingBucketGetSummaryChipTrend3;
            UserMeetingBucketGetSummaryChipTrend userMeetingBucketGetSummaryChipTrend4 = new UserMeetingBucketGetSummaryChipTrend("_4Minus8", 3, "4-8");
            _4Minus8 = userMeetingBucketGetSummaryChipTrend4;
            UserMeetingBucketGetSummaryChipTrend userMeetingBucketGetSummaryChipTrend5 = new UserMeetingBucketGetSummaryChipTrend("_9Minus20", 4, "9-20");
            _9Minus20 = userMeetingBucketGetSummaryChipTrend5;
            UserMeetingBucketGetSummaryChipTrend userMeetingBucketGetSummaryChipTrend6 = new UserMeetingBucketGetSummaryChipTrend("_21Plus", 5, "21+");
            _21Plus = userMeetingBucketGetSummaryChipTrend6;
            UserMeetingBucketGetSummaryChipTrend[] userMeetingBucketGetSummaryChipTrendArr = {userMeetingBucketGetSummaryChipTrend, userMeetingBucketGetSummaryChipTrend2, userMeetingBucketGetSummaryChipTrend3, userMeetingBucketGetSummaryChipTrend4, userMeetingBucketGetSummaryChipTrend5, userMeetingBucketGetSummaryChipTrend6};
            f13202e = userMeetingBucketGetSummaryChipTrendArr;
            AbstractC3261a.m14855a(userMeetingBucketGetSummaryChipTrendArr);
        }

        public UserMeetingBucketGetSummaryChipTrend(String str, int i, String str2) {
            this.f13203d = str2;
        }

        public static UserMeetingBucketGetSummaryChipTrend valueOf(String str) {
            return (UserMeetingBucketGetSummaryChipTrend) Enum.valueOf(UserMeetingBucketGetSummaryChipTrend.class, str);
        }

        public static UserMeetingBucketGetSummaryChipTrend[] values() {
            return (UserMeetingBucketGetSummaryChipTrend[]) f13202e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13203d.toString();
        }
    }

    static /* synthetic */ Object getMeetingObservability$default(MeetingObservabilityApi meetingObservabilityApi, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2, PlatformGetMeetingObservability platformGetMeetingObservability, OsGetMeetingObservability osGetMeetingObservability, ClientGetMeetingObservability clientGetMeetingObservability, CalendarEventGetMeetingObservability calendarEventGetMeetingObservability, ParticipantSourceGetMeetingObservability participantSourceGetMeetingObservability, ParticipantBucketGetMeetingObservability participantBucketGetMeetingObservability, UserMeetingBucketGetMeetingObservability userMeetingBucketGetMeetingObservability, AxBucketGetMeetingObservability axBucketGetMeetingObservability, RecordingLengthBucketGetMeetingObservability recordingLengthBucketGetMeetingObservability, String str, String str2, List list, nv0 nv0Var, int i, Object obj) {
        if (obj == null) {
            return meetingObservabilityApi.getMeetingObservability((i & 1) != 0 ? null : offsetDateTime, (i & 2) != 0 ? null : offsetDateTime2, (i & 4) != 0 ? null : platformGetMeetingObservability, (i & 8) != 0 ? null : osGetMeetingObservability, (i & 16) != 0 ? null : clientGetMeetingObservability, (i & 32) != 0 ? null : calendarEventGetMeetingObservability, (i & 64) != 0 ? ParticipantSourceGetMeetingObservability.Canonical : participantSourceGetMeetingObservability, (i & 128) != 0 ? null : participantBucketGetMeetingObservability, (i & y13.f42929j) != 0 ? null : userMeetingBucketGetMeetingObservability, (i & 512) != 0 ? null : axBucketGetMeetingObservability, (i & 1024) != 0 ? null : recordingLengthBucketGetMeetingObservability, (i & 2048) != 0 ? null : str, (i & 4096) != 0 ? null : str2, (i & 8192) != 0 ? null : list, nv0Var);
        }
        ts3.m19572m("Super calls with default arguments not supported in this target, function: getMeetingObservability");
        return null;
    }

    static /* synthetic */ Object getMeetingObservabilityCohorts$default(MeetingObservabilityApi meetingObservabilityApi, GroupByGetMeetingObservabilityCohorts groupByGetMeetingObservabilityCohorts, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2, PlatformGetMeetingObservabilityCohorts platformGetMeetingObservabilityCohorts, OsGetMeetingObservabilityCohorts osGetMeetingObservabilityCohorts, ClientGetMeetingObservabilityCohorts clientGetMeetingObservabilityCohorts, CalendarEventGetMeetingObservabilityCohorts calendarEventGetMeetingObservabilityCohorts, ParticipantSourceGetMeetingObservabilityCohorts participantSourceGetMeetingObservabilityCohorts, ParticipantBucketGetMeetingObservabilityCohorts participantBucketGetMeetingObservabilityCohorts, UserMeetingBucketGetMeetingObservabilityCohorts userMeetingBucketGetMeetingObservabilityCohorts, AxBucketGetMeetingObservabilityCohorts axBucketGetMeetingObservabilityCohorts, RecordingLengthBucketGetMeetingObservabilityCohorts recordingLengthBucketGetMeetingObservabilityCohorts, String str, String str2, List list, nv0 nv0Var, int i, Object obj) {
        if (obj == null) {
            return meetingObservabilityApi.getMeetingObservabilityCohorts(groupByGetMeetingObservabilityCohorts, (i & 2) != 0 ? null : offsetDateTime, (i & 4) != 0 ? null : offsetDateTime2, (i & 8) != 0 ? null : platformGetMeetingObservabilityCohorts, (i & 16) != 0 ? null : osGetMeetingObservabilityCohorts, (i & 32) != 0 ? null : clientGetMeetingObservabilityCohorts, (i & 64) != 0 ? null : calendarEventGetMeetingObservabilityCohorts, (i & 128) != 0 ? ParticipantSourceGetMeetingObservabilityCohorts.Canonical : participantSourceGetMeetingObservabilityCohorts, (i & y13.f42929j) != 0 ? null : participantBucketGetMeetingObservabilityCohorts, (i & 512) != 0 ? null : userMeetingBucketGetMeetingObservabilityCohorts, (i & 1024) != 0 ? null : axBucketGetMeetingObservabilityCohorts, (i & 2048) != 0 ? null : recordingLengthBucketGetMeetingObservabilityCohorts, (i & 4096) != 0 ? null : str, (i & 8192) != 0 ? null : str2, (i & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? null : list, nv0Var);
        }
        ts3.m19572m("Super calls with default arguments not supported in this target, function: getMeetingObservabilityCohorts");
        return null;
    }

    static /* synthetic */ Object getMeetingObservabilityMeetings$default(MeetingObservabilityApi meetingObservabilityApi, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2, PlatformGetMeetingObservabilityMeetings platformGetMeetingObservabilityMeetings, OsGetMeetingObservabilityMeetings osGetMeetingObservabilityMeetings, ClientGetMeetingObservabilityMeetings clientGetMeetingObservabilityMeetings, CalendarEventGetMeetingObservabilityMeetings calendarEventGetMeetingObservabilityMeetings, ParticipantSourceGetMeetingObservabilityMeetings participantSourceGetMeetingObservabilityMeetings, ParticipantBucketGetMeetingObservabilityMeetings participantBucketGetMeetingObservabilityMeetings, UserMeetingBucketGetMeetingObservabilityMeetings userMeetingBucketGetMeetingObservabilityMeetings, AxBucketGetMeetingObservabilityMeetings axBucketGetMeetingObservabilityMeetings, RecordingLengthBucketGetMeetingObservabilityMeetings recordingLengthBucketGetMeetingObservabilityMeetings, String str, String str2, List list, Integer num, String str3, LabelSourceGetMeetingObservabilityMeetings labelSourceGetMeetingObservabilityMeetings, LabelRuleGetMeetingObservabilityMeetings labelRuleGetMeetingObservabilityMeetings, nv0 nv0Var, int i, Object obj) {
        if (obj == null) {
            return meetingObservabilityApi.getMeetingObservabilityMeetings((i & 1) != 0 ? null : offsetDateTime, (i & 2) != 0 ? null : offsetDateTime2, (i & 4) != 0 ? null : platformGetMeetingObservabilityMeetings, (i & 8) != 0 ? null : osGetMeetingObservabilityMeetings, (i & 16) != 0 ? null : clientGetMeetingObservabilityMeetings, (i & 32) != 0 ? null : calendarEventGetMeetingObservabilityMeetings, (i & 64) != 0 ? ParticipantSourceGetMeetingObservabilityMeetings.Canonical : participantSourceGetMeetingObservabilityMeetings, (i & 128) != 0 ? null : participantBucketGetMeetingObservabilityMeetings, (i & y13.f42929j) != 0 ? null : userMeetingBucketGetMeetingObservabilityMeetings, (i & 512) != 0 ? null : axBucketGetMeetingObservabilityMeetings, (i & 1024) != 0 ? null : recordingLengthBucketGetMeetingObservabilityMeetings, (i & 2048) != 0 ? null : str, (i & 4096) != 0 ? null : str2, (i & 8192) != 0 ? null : list, (i & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? 50 : num, (32768 & i) != 0 ? null : str3, (65536 & i) != 0 ? null : labelSourceGetMeetingObservabilityMeetings, (i & 131072) != 0 ? null : labelRuleGetMeetingObservabilityMeetings, nv0Var);
        }
        ts3.m19572m("Super calls with default arguments not supported in this target, function: getMeetingObservabilityMeetings");
        return null;
    }

    static /* synthetic */ Object getMeetingObservabilityTrend$default(MeetingObservabilityApi meetingObservabilityApi, List list, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2, PlatformGetMeetingObservabilityTrend platformGetMeetingObservabilityTrend, OsGetMeetingObservabilityTrend osGetMeetingObservabilityTrend, ClientGetMeetingObservabilityTrend clientGetMeetingObservabilityTrend, CalendarEventGetMeetingObservabilityTrend calendarEventGetMeetingObservabilityTrend, ParticipantSourceGetMeetingObservabilityTrend participantSourceGetMeetingObservabilityTrend, ParticipantBucketGetMeetingObservabilityTrend participantBucketGetMeetingObservabilityTrend, UserMeetingBucketGetMeetingObservabilityTrend userMeetingBucketGetMeetingObservabilityTrend, AxBucketGetMeetingObservabilityTrend axBucketGetMeetingObservabilityTrend, RecordingLengthBucketGetMeetingObservabilityTrend recordingLengthBucketGetMeetingObservabilityTrend, String str, String str2, List list2, nv0 nv0Var, int i, Object obj) {
        if (obj == null) {
            return meetingObservabilityApi.getMeetingObservabilityTrend(list, (i & 2) != 0 ? null : offsetDateTime, (i & 4) != 0 ? null : offsetDateTime2, (i & 8) != 0 ? null : platformGetMeetingObservabilityTrend, (i & 16) != 0 ? null : osGetMeetingObservabilityTrend, (i & 32) != 0 ? null : clientGetMeetingObservabilityTrend, (i & 64) != 0 ? null : calendarEventGetMeetingObservabilityTrend, (i & 128) != 0 ? ParticipantSourceGetMeetingObservabilityTrend.Canonical : participantSourceGetMeetingObservabilityTrend, (i & y13.f42929j) != 0 ? null : participantBucketGetMeetingObservabilityTrend, (i & 512) != 0 ? null : userMeetingBucketGetMeetingObservabilityTrend, (i & 1024) != 0 ? null : axBucketGetMeetingObservabilityTrend, (i & 2048) != 0 ? null : recordingLengthBucketGetMeetingObservabilityTrend, (i & 4096) != 0 ? null : str, (i & 8192) != 0 ? null : str2, (i & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? null : list2, nv0Var);
        }
        ts3.m19572m("Super calls with default arguments not supported in this target, function: getMeetingObservabilityTrend");
        return null;
    }

    static /* synthetic */ Object getSummaryChipCohorts$default(MeetingObservabilityApi meetingObservabilityApi, GroupByGetSummaryChipCohorts groupByGetSummaryChipCohorts, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2, PlatformGetSummaryChipCohorts platformGetSummaryChipCohorts, OsGetSummaryChipCohorts osGetSummaryChipCohorts, ClientGetSummaryChipCohorts clientGetSummaryChipCohorts, CalendarEventGetSummaryChipCohorts calendarEventGetSummaryChipCohorts, ParticipantSourceGetSummaryChipCohorts participantSourceGetSummaryChipCohorts, ParticipantBucketGetSummaryChipCohorts participantBucketGetSummaryChipCohorts, UserMeetingBucketGetSummaryChipCohorts userMeetingBucketGetSummaryChipCohorts, AxBucketGetSummaryChipCohorts axBucketGetSummaryChipCohorts, RecordingLengthBucketGetSummaryChipCohorts recordingLengthBucketGetSummaryChipCohorts, String str, String str2, List list, SummaryChipSource summaryChipSource, nv0 nv0Var, int i, Object obj) {
        if (obj == null) {
            return meetingObservabilityApi.getSummaryChipCohorts(groupByGetSummaryChipCohorts, (i & 2) != 0 ? null : offsetDateTime, (i & 4) != 0 ? null : offsetDateTime2, (i & 8) != 0 ? null : platformGetSummaryChipCohorts, (i & 16) != 0 ? null : osGetSummaryChipCohorts, (i & 32) != 0 ? null : clientGetSummaryChipCohorts, (i & 64) != 0 ? null : calendarEventGetSummaryChipCohorts, (i & 128) != 0 ? ParticipantSourceGetSummaryChipCohorts.Canonical : participantSourceGetSummaryChipCohorts, (i & y13.f42929j) != 0 ? null : participantBucketGetSummaryChipCohorts, (i & 512) != 0 ? null : userMeetingBucketGetSummaryChipCohorts, (i & 1024) != 0 ? null : axBucketGetSummaryChipCohorts, (i & 2048) != 0 ? null : recordingLengthBucketGetSummaryChipCohorts, (i & 4096) != 0 ? null : str, (i & 8192) != 0 ? null : str2, (i & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? null : list, (i & 32768) != 0 ? null : summaryChipSource, nv0Var);
        }
        ts3.m19572m("Super calls with default arguments not supported in this target, function: getSummaryChipCohorts");
        return null;
    }

    static /* synthetic */ Object getSummaryChipObservability$default(MeetingObservabilityApi meetingObservabilityApi, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2, PlatformGetSummaryChipObservability platformGetSummaryChipObservability, OsGetSummaryChipObservability osGetSummaryChipObservability, ClientGetSummaryChipObservability clientGetSummaryChipObservability, CalendarEventGetSummaryChipObservability calendarEventGetSummaryChipObservability, ParticipantSourceGetSummaryChipObservability participantSourceGetSummaryChipObservability, ParticipantBucketGetSummaryChipObservability participantBucketGetSummaryChipObservability, UserMeetingBucketGetSummaryChipObservability userMeetingBucketGetSummaryChipObservability, AxBucketGetSummaryChipObservability axBucketGetSummaryChipObservability, RecordingLengthBucketGetSummaryChipObservability recordingLengthBucketGetSummaryChipObservability, String str, String str2, List list, SummaryChipSource summaryChipSource, nv0 nv0Var, int i, Object obj) {
        if (obj == null) {
            return meetingObservabilityApi.getSummaryChipObservability((i & 1) != 0 ? null : offsetDateTime, (i & 2) != 0 ? null : offsetDateTime2, (i & 4) != 0 ? null : platformGetSummaryChipObservability, (i & 8) != 0 ? null : osGetSummaryChipObservability, (i & 16) != 0 ? null : clientGetSummaryChipObservability, (i & 32) != 0 ? null : calendarEventGetSummaryChipObservability, (i & 64) != 0 ? ParticipantSourceGetSummaryChipObservability.Canonical : participantSourceGetSummaryChipObservability, (i & 128) != 0 ? null : participantBucketGetSummaryChipObservability, (i & y13.f42929j) != 0 ? null : userMeetingBucketGetSummaryChipObservability, (i & 512) != 0 ? null : axBucketGetSummaryChipObservability, (i & 1024) != 0 ? null : recordingLengthBucketGetSummaryChipObservability, (i & 2048) != 0 ? null : str, (i & 4096) != 0 ? null : str2, (i & 8192) != 0 ? null : list, (i & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? null : summaryChipSource, nv0Var);
        }
        ts3.m19572m("Super calls with default arguments not supported in this target, function: getSummaryChipObservability");
        return null;
    }

    static /* synthetic */ Object getSummaryChipTrend$default(MeetingObservabilityApi meetingObservabilityApi, List list, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2, PlatformGetSummaryChipTrend platformGetSummaryChipTrend, OsGetSummaryChipTrend osGetSummaryChipTrend, ClientGetSummaryChipTrend clientGetSummaryChipTrend, CalendarEventGetSummaryChipTrend calendarEventGetSummaryChipTrend, ParticipantSourceGetSummaryChipTrend participantSourceGetSummaryChipTrend, ParticipantBucketGetSummaryChipTrend participantBucketGetSummaryChipTrend, UserMeetingBucketGetSummaryChipTrend userMeetingBucketGetSummaryChipTrend, AxBucketGetSummaryChipTrend axBucketGetSummaryChipTrend, RecordingLengthBucketGetSummaryChipTrend recordingLengthBucketGetSummaryChipTrend, String str, String str2, List list2, SummaryChipSource summaryChipSource, nv0 nv0Var, int i, Object obj) {
        if (obj == null) {
            return meetingObservabilityApi.getSummaryChipTrend(list, (i & 2) != 0 ? null : offsetDateTime, (i & 4) != 0 ? null : offsetDateTime2, (i & 8) != 0 ? null : platformGetSummaryChipTrend, (i & 16) != 0 ? null : osGetSummaryChipTrend, (i & 32) != 0 ? null : clientGetSummaryChipTrend, (i & 64) != 0 ? null : calendarEventGetSummaryChipTrend, (i & 128) != 0 ? ParticipantSourceGetSummaryChipTrend.Canonical : participantSourceGetSummaryChipTrend, (i & y13.f42929j) != 0 ? null : participantBucketGetSummaryChipTrend, (i & 512) != 0 ? null : userMeetingBucketGetSummaryChipTrend, (i & 1024) != 0 ? null : axBucketGetSummaryChipTrend, (i & 2048) != 0 ? null : recordingLengthBucketGetSummaryChipTrend, (i & 4096) != 0 ? null : str, (i & 8192) != 0 ? null : str2, (i & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? null : list2, (i & 32768) != 0 ? null : summaryChipSource, nv0Var);
        }
        ts3.m19572m("Super calls with default arguments not supported in this target, function: getSummaryChipTrend");
        return null;
    }

    @t62("api/v1/internal/meeting-speaker-labels/observability")
    Object getMeetingObservability(@qx4("start_at") OffsetDateTime offsetDateTime, @qx4("end_at") OffsetDateTime offsetDateTime2, @qx4("platform") PlatformGetMeetingObservability platformGetMeetingObservability, @qx4("os") OsGetMeetingObservability osGetMeetingObservability, @qx4("client") ClientGetMeetingObservability clientGetMeetingObservability, @qx4("calendar_event") CalendarEventGetMeetingObservability calendarEventGetMeetingObservability, @qx4("participant_source") ParticipantSourceGetMeetingObservability participantSourceGetMeetingObservability, @qx4("participant_bucket") ParticipantBucketGetMeetingObservability participantBucketGetMeetingObservability, @qx4("user_meeting_bucket") UserMeetingBucketGetMeetingObservability userMeetingBucketGetMeetingObservability, @qx4("ax_bucket") AxBucketGetMeetingObservability axBucketGetMeetingObservability, @qx4("recording_length_bucket") RecordingLengthBucketGetMeetingObservability recordingLengthBucketGetMeetingObservability, @qx4("backend_version") String str, @qx4("app_version") String str2, @qx4("negate") List<String> list, nv0<? super n55<ObservationOverview>> nv0Var);

    @t62("api/v1/internal/meeting-speaker-labels/observability/cohorts")
    Object getMeetingObservabilityCohorts(@qx4("group_by") GroupByGetMeetingObservabilityCohorts groupByGetMeetingObservabilityCohorts, @qx4("start_at") OffsetDateTime offsetDateTime, @qx4("end_at") OffsetDateTime offsetDateTime2, @qx4("platform") PlatformGetMeetingObservabilityCohorts platformGetMeetingObservabilityCohorts, @qx4("os") OsGetMeetingObservabilityCohorts osGetMeetingObservabilityCohorts, @qx4("client") ClientGetMeetingObservabilityCohorts clientGetMeetingObservabilityCohorts, @qx4("calendar_event") CalendarEventGetMeetingObservabilityCohorts calendarEventGetMeetingObservabilityCohorts, @qx4("participant_source") ParticipantSourceGetMeetingObservabilityCohorts participantSourceGetMeetingObservabilityCohorts, @qx4("participant_bucket") ParticipantBucketGetMeetingObservabilityCohorts participantBucketGetMeetingObservabilityCohorts, @qx4("user_meeting_bucket") UserMeetingBucketGetMeetingObservabilityCohorts userMeetingBucketGetMeetingObservabilityCohorts, @qx4("ax_bucket") AxBucketGetMeetingObservabilityCohorts axBucketGetMeetingObservabilityCohorts, @qx4("recording_length_bucket") RecordingLengthBucketGetMeetingObservabilityCohorts recordingLengthBucketGetMeetingObservabilityCohorts, @qx4("backend_version") String str, @qx4("app_version") String str2, @qx4("negate") List<String> list, nv0<? super n55<ObservationCohorts>> nv0Var);

    @t62("api/v1/internal/meeting-speaker-labels/observability/meetings")
    Object getMeetingObservabilityMeetings(@qx4("start_at") OffsetDateTime offsetDateTime, @qx4("end_at") OffsetDateTime offsetDateTime2, @qx4("platform") PlatformGetMeetingObservabilityMeetings platformGetMeetingObservabilityMeetings, @qx4("os") OsGetMeetingObservabilityMeetings osGetMeetingObservabilityMeetings, @qx4("client") ClientGetMeetingObservabilityMeetings clientGetMeetingObservabilityMeetings, @qx4("calendar_event") CalendarEventGetMeetingObservabilityMeetings calendarEventGetMeetingObservabilityMeetings, @qx4("participant_source") ParticipantSourceGetMeetingObservabilityMeetings participantSourceGetMeetingObservabilityMeetings, @qx4("participant_bucket") ParticipantBucketGetMeetingObservabilityMeetings participantBucketGetMeetingObservabilityMeetings, @qx4("user_meeting_bucket") UserMeetingBucketGetMeetingObservabilityMeetings userMeetingBucketGetMeetingObservabilityMeetings, @qx4("ax_bucket") AxBucketGetMeetingObservabilityMeetings axBucketGetMeetingObservabilityMeetings, @qx4("recording_length_bucket") RecordingLengthBucketGetMeetingObservabilityMeetings recordingLengthBucketGetMeetingObservabilityMeetings, @qx4("backend_version") String str, @qx4("app_version") String str2, @qx4("negate") List<String> list, @qx4("limit") Integer num, @qx4("cursor") String str3, @qx4("label_source") LabelSourceGetMeetingObservabilityMeetings labelSourceGetMeetingObservabilityMeetings, @qx4("label_rule") LabelRuleGetMeetingObservabilityMeetings labelRuleGetMeetingObservabilityMeetings, nv0<? super n55<MeetingSpeakerLabelMeetings>> nv0Var);

    @t62("api/v1/internal/meeting-speaker-labels/observability/trend")
    Object getMeetingObservabilityTrend(@qx4("group_by") List<String> list, @qx4("start_at") OffsetDateTime offsetDateTime, @qx4("end_at") OffsetDateTime offsetDateTime2, @qx4("platform") PlatformGetMeetingObservabilityTrend platformGetMeetingObservabilityTrend, @qx4("os") OsGetMeetingObservabilityTrend osGetMeetingObservabilityTrend, @qx4("client") ClientGetMeetingObservabilityTrend clientGetMeetingObservabilityTrend, @qx4("calendar_event") CalendarEventGetMeetingObservabilityTrend calendarEventGetMeetingObservabilityTrend, @qx4("participant_source") ParticipantSourceGetMeetingObservabilityTrend participantSourceGetMeetingObservabilityTrend, @qx4("participant_bucket") ParticipantBucketGetMeetingObservabilityTrend participantBucketGetMeetingObservabilityTrend, @qx4("user_meeting_bucket") UserMeetingBucketGetMeetingObservabilityTrend userMeetingBucketGetMeetingObservabilityTrend, @qx4("ax_bucket") AxBucketGetMeetingObservabilityTrend axBucketGetMeetingObservabilityTrend, @qx4("recording_length_bucket") RecordingLengthBucketGetMeetingObservabilityTrend recordingLengthBucketGetMeetingObservabilityTrend, @qx4("backend_version") String str, @qx4("app_version") String str2, @qx4("negate") List<String> list2, nv0<? super n55<ObservationGroupedTrend>> nv0Var);

    @t62("api/v1/internal/meeting-speaker-labels/summary-chips/cohorts")
    Object getSummaryChipCohorts(@qx4("group_by") GroupByGetSummaryChipCohorts groupByGetSummaryChipCohorts, @qx4("start_at") OffsetDateTime offsetDateTime, @qx4("end_at") OffsetDateTime offsetDateTime2, @qx4("platform") PlatformGetSummaryChipCohorts platformGetSummaryChipCohorts, @qx4("os") OsGetSummaryChipCohorts osGetSummaryChipCohorts, @qx4("client") ClientGetSummaryChipCohorts clientGetSummaryChipCohorts, @qx4("calendar_event") CalendarEventGetSummaryChipCohorts calendarEventGetSummaryChipCohorts, @qx4("participant_source") ParticipantSourceGetSummaryChipCohorts participantSourceGetSummaryChipCohorts, @qx4("participant_bucket") ParticipantBucketGetSummaryChipCohorts participantBucketGetSummaryChipCohorts, @qx4("user_meeting_bucket") UserMeetingBucketGetSummaryChipCohorts userMeetingBucketGetSummaryChipCohorts, @qx4("ax_bucket") AxBucketGetSummaryChipCohorts axBucketGetSummaryChipCohorts, @qx4("recording_length_bucket") RecordingLengthBucketGetSummaryChipCohorts recordingLengthBucketGetSummaryChipCohorts, @qx4("backend_version") String str, @qx4("app_version") String str2, @qx4("negate") List<String> list, @qx4("source") SummaryChipSource summaryChipSource, nv0<? super n55<SummaryChipCohorts>> nv0Var);

    @t62("api/v1/internal/meeting-speaker-labels/summary-chips")
    Object getSummaryChipObservability(@qx4("start_at") OffsetDateTime offsetDateTime, @qx4("end_at") OffsetDateTime offsetDateTime2, @qx4("platform") PlatformGetSummaryChipObservability platformGetSummaryChipObservability, @qx4("os") OsGetSummaryChipObservability osGetSummaryChipObservability, @qx4("client") ClientGetSummaryChipObservability clientGetSummaryChipObservability, @qx4("calendar_event") CalendarEventGetSummaryChipObservability calendarEventGetSummaryChipObservability, @qx4("participant_source") ParticipantSourceGetSummaryChipObservability participantSourceGetSummaryChipObservability, @qx4("participant_bucket") ParticipantBucketGetSummaryChipObservability participantBucketGetSummaryChipObservability, @qx4("user_meeting_bucket") UserMeetingBucketGetSummaryChipObservability userMeetingBucketGetSummaryChipObservability, @qx4("ax_bucket") AxBucketGetSummaryChipObservability axBucketGetSummaryChipObservability, @qx4("recording_length_bucket") RecordingLengthBucketGetSummaryChipObservability recordingLengthBucketGetSummaryChipObservability, @qx4("backend_version") String str, @qx4("app_version") String str2, @qx4("negate") List<String> list, @qx4("source") SummaryChipSource summaryChipSource, nv0<? super n55<SummaryChipOverview>> nv0Var);

    @t62("api/v1/internal/meeting-speaker-labels/summary-chips/trend")
    Object getSummaryChipTrend(@qx4("group_by") List<String> list, @qx4("start_at") OffsetDateTime offsetDateTime, @qx4("end_at") OffsetDateTime offsetDateTime2, @qx4("platform") PlatformGetSummaryChipTrend platformGetSummaryChipTrend, @qx4("os") OsGetSummaryChipTrend osGetSummaryChipTrend, @qx4("client") ClientGetSummaryChipTrend clientGetSummaryChipTrend, @qx4("calendar_event") CalendarEventGetSummaryChipTrend calendarEventGetSummaryChipTrend, @qx4("participant_source") ParticipantSourceGetSummaryChipTrend participantSourceGetSummaryChipTrend, @qx4("participant_bucket") ParticipantBucketGetSummaryChipTrend participantBucketGetSummaryChipTrend, @qx4("user_meeting_bucket") UserMeetingBucketGetSummaryChipTrend userMeetingBucketGetSummaryChipTrend, @qx4("ax_bucket") AxBucketGetSummaryChipTrend axBucketGetSummaryChipTrend, @qx4("recording_length_bucket") RecordingLengthBucketGetSummaryChipTrend recordingLengthBucketGetSummaryChipTrend, @qx4("backend_version") String str, @qx4("app_version") String str2, @qx4("negate") List<String> list2, @qx4("source") SummaryChipSource summaryChipSource, nv0<? super n55<SummaryChipGroupedTrend>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/MeetingPeopleApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.MeetingParticipantsResponse;
import com.wispr.flow.openapi.models.MeetingPeopleRequest;
import com.wispr.flow.openapi.models.MeetingPeopleResponse;
import java.util.UUID;
import kotlin.Metadata;
import p000.kh4;
import p000.lc4;
import p000.mb2;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\b\u0010\tJ*\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u000b\u001a\u00020\nH§@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingPeopleApi;", "", "Ljava/util/UUID;", "meetingId", "", "xSupportsHistoryLock", "Ln55;", "Lcom/wispr/flow/openapi/models/MeetingParticipantsResponse;", "getMeetingParticipants", "(Ljava/util/UUID;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MeetingPeopleRequest;", "meetingPeopleRequest", "Lcom/wispr/flow/openapi/models/MeetingPeopleResponse;", "searchMeetingPeople", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/MeetingPeopleRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface MeetingPeopleApi {
    static /* synthetic */ Object getMeetingParticipants$default(MeetingPeopleApi meetingPeopleApi, UUID uuid, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getMeetingParticipants");
            return null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return meetingPeopleApi.getMeetingParticipants(uuid, str, nv0Var);
    }

    @t62("api/v1/meetings/{meeting_id}/participants")
    Object getMeetingParticipants(@kh4("meeting_id") UUID uuid, @mb2("x-supports-history-lock") String str, nv0<? super n55<MeetingParticipantsResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/meetings/{meeting_id}/people")
    Object searchMeetingPeople(@kh4("meeting_id") UUID uuid, @s30 MeetingPeopleRequest meetingPeopleRequest, nv0<? super n55<MeetingPeopleResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/MeetingReportsObservabilityApi.java =====
package com.wispr.flow.openapi.apis;

import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.flow.openapi.models.MeetingReportItems;
import com.wispr.flow.openapi.models.ReportCohorts;
import com.wispr.flow.openapi.models.ReportGroups;
import com.wispr.flow.openapi.models.ReportOverview;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.t62;
import p000.ts3;
import p000.y13;
import p000.yu2;

@Metadata(m14735d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001:\t./0123456Jâ\u0001\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0004\b\u001b\u0010\u001cJÊ\u0001\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00192\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u001d2\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u001e2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0004\b \u0010!JÖ\u0001\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00192\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\"2\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010#2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010%\u001a\u0004\u0018\u00010$H§@¢\u0006\u0004\b'\u0010(JÊ\u0001\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00192\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010)2\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010*2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0004\b,\u0010-¨\u00067À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi;", "", "Ljava/time/OffsetDateTime;", "startAt", "endAt", "Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$SeverityGetMeetingReports;", "severity", "", "signature", "outputDeviceFamily", "outputDevice", "micDevice", "meetingPlatform", DeviceDimensionProvider.KEY_APP_VERSION, "knownIssue", "jobStatus", "reportCategory", "Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$ReportTypeGetMeetingReports;", "reportType", "", "wisprUser", "search", "", "limit", "cursor", "Ln55;", "Lcom/wispr/flow/openapi/models/MeetingReportItems;", "getMeetingReports", "(Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$SeverityGetMeetingReports;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$ReportTypeGetMeetingReports;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$SeverityGetMeetingReportsCohorts;", "Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$ReportTypeGetMeetingReportsCohorts;", "Lcom/wispr/flow/openapi/models/ReportCohorts;", "getMeetingReportsCohorts", "(Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$SeverityGetMeetingReportsCohorts;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$ReportTypeGetMeetingReportsCohorts;Ljava/lang/Boolean;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$SeverityGetMeetingReportsGroups;", "Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$ReportTypeGetMeetingReportsGroups;", "Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$GroupByGetMeetingReportsGroups;", "groupBy", "Lcom/wispr/flow/openapi/models/ReportGroups;", "getMeetingReportsGroups", "(Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$SeverityGetMeetingReportsGroups;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$ReportTypeGetMeetingReportsGroups;Ljava/lang/Boolean;Ljava/lang/String;Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$GroupByGetMeetingReportsGroups;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$SeverityGetMeetingReportsOverview;", "Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$ReportTypeGetMeetingReportsOverview;", "Lcom/wispr/flow/openapi/models/ReportOverview;", "getMeetingReportsOverview", "(Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$SeverityGetMeetingReportsOverview;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$ReportTypeGetMeetingReportsOverview;Ljava/lang/Boolean;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "SeverityGetMeetingReports", "ReportTypeGetMeetingReports", "SeverityGetMeetingReportsCohorts", "ReportTypeGetMeetingReportsCohorts", "SeverityGetMeetingReportsGroups", "ReportTypeGetMeetingReportsGroups", "GroupByGetMeetingReportsGroups", "SeverityGetMeetingReportsOverview", "ReportTypeGetMeetingReportsOverview", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface MeetingReportsObservabilityApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$GroupByGetMeetingReportsGroups;", "", "Signature", "OutputDeviceFamily", "OutputDevice", "MicDevice", "MeetingPlatform", "AppVersion", "KnownIssue", "JobStatus", "ReportCategory", "ReportType", "Severity", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class GroupByGetMeetingReportsGroups {

        @yu2(name = "app_version")
        public static final GroupByGetMeetingReportsGroups AppVersion;

        @yu2(name = "job_status")
        public static final GroupByGetMeetingReportsGroups JobStatus;

        @yu2(name = "known_issue")
        public static final GroupByGetMeetingReportsGroups KnownIssue;

        @yu2(name = "meeting_platform")
        public static final GroupByGetMeetingReportsGroups MeetingPlatform;

        @yu2(name = "mic_device")
        public static final GroupByGetMeetingReportsGroups MicDevice;

        @yu2(name = "output_device")
        public static final GroupByGetMeetingReportsGroups OutputDevice;

        @yu2(name = "output_device_family")
        public static final GroupByGetMeetingReportsGroups OutputDeviceFamily;

        @yu2(name = "report_category")
        public static final GroupByGetMeetingReportsGroups ReportCategory;

        @yu2(name = "report_type")
        public static final GroupByGetMeetingReportsGroups ReportType;

        @yu2(name = "severity")
        public static final GroupByGetMeetingReportsGroups Severity;

        @yu2(name = "signature")
        public static final GroupByGetMeetingReportsGroups Signature;

        /* renamed from: e */
        public static final /* synthetic */ GroupByGetMeetingReportsGroups[] f13204e;

        /* renamed from: d */
        public final String f13205d;

        static {
            GroupByGetMeetingReportsGroups groupByGetMeetingReportsGroups = new GroupByGetMeetingReportsGroups("Signature", 0, "signature");
            Signature = groupByGetMeetingReportsGroups;
            GroupByGetMeetingReportsGroups groupByGetMeetingReportsGroups2 = new GroupByGetMeetingReportsGroups("OutputDeviceFamily", 1, "output_device_family");
            OutputDeviceFamily = groupByGetMeetingReportsGroups2;
            GroupByGetMeetingReportsGroups groupByGetMeetingReportsGroups3 = new GroupByGetMeetingReportsGroups("OutputDevice", 2, "output_device");
            OutputDevice = groupByGetMeetingReportsGroups3;
            GroupByGetMeetingReportsGroups groupByGetMeetingReportsGroups4 = new GroupByGetMeetingReportsGroups("MicDevice", 3, "mic_device");
            MicDevice = groupByGetMeetingReportsGroups4;
            GroupByGetMeetingReportsGroups groupByGetMeetingReportsGroups5 = new GroupByGetMeetingReportsGroups("MeetingPlatform", 4, "meeting_platform");
            MeetingPlatform = groupByGetMeetingReportsGroups5;
            GroupByGetMeetingReportsGroups groupByGetMeetingReportsGroups6 = new GroupByGetMeetingReportsGroups("AppVersion", 5, "app_version");
            AppVersion = groupByGetMeetingReportsGroups6;
            GroupByGetMeetingReportsGroups groupByGetMeetingReportsGroups7 = new GroupByGetMeetingReportsGroups("KnownIssue", 6, "known_issue");
            KnownIssue = groupByGetMeetingReportsGroups7;
            GroupByGetMeetingReportsGroups groupByGetMeetingReportsGroups8 = new GroupByGetMeetingReportsGroups("JobStatus", 7, "job_status");
            JobStatus = groupByGetMeetingReportsGroups8;
            GroupByGetMeetingReportsGroups groupByGetMeetingReportsGroups9 = new GroupByGetMeetingReportsGroups("ReportCategory", 8, "report_category");
            ReportCategory = groupByGetMeetingReportsGroups9;
            GroupByGetMeetingReportsGroups groupByGetMeetingReportsGroups10 = new GroupByGetMeetingReportsGroups("ReportType", 9, "report_type");
            ReportType = groupByGetMeetingReportsGroups10;
            GroupByGetMeetingReportsGroups groupByGetMeetingReportsGroups11 = new GroupByGetMeetingReportsGroups("Severity", 10, "severity");
            Severity = groupByGetMeetingReportsGroups11;
            GroupByGetMeetingReportsGroups[] groupByGetMeetingReportsGroupsArr = {groupByGetMeetingReportsGroups, groupByGetMeetingReportsGroups2, groupByGetMeetingReportsGroups3, groupByGetMeetingReportsGroups4, groupByGetMeetingReportsGroups5, groupByGetMeetingReportsGroups6, groupByGetMeetingReportsGroups7, groupByGetMeetingReportsGroups8, groupByGetMeetingReportsGroups9, groupByGetMeetingReportsGroups10, groupByGetMeetingReportsGroups11};
            f13204e = groupByGetMeetingReportsGroupsArr;
            AbstractC3261a.m14855a(groupByGetMeetingReportsGroupsArr);
        }

        public GroupByGetMeetingReportsGroups(String str, int i, String str2) {
            this.f13205d = str2;
        }

        public static GroupByGetMeetingReportsGroups valueOf(String str) {
            return (GroupByGetMeetingReportsGroups) Enum.valueOf(GroupByGetMeetingReportsGroups.class, str);
        }

        public static GroupByGetMeetingReportsGroups[] values() {
            return (GroupByGetMeetingReportsGroups[]) f13204e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13205d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$ReportTypeGetMeetingReports;", "", "Meeting", "Inline", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ReportTypeGetMeetingReports {

        @yu2(name = "inline")
        public static final ReportTypeGetMeetingReports Inline;

        @yu2(name = "meeting")
        public static final ReportTypeGetMeetingReports Meeting;

        /* renamed from: e */
        public static final /* synthetic */ ReportTypeGetMeetingReports[] f13206e;

        /* renamed from: d */
        public final String f13207d;

        static {
            ReportTypeGetMeetingReports reportTypeGetMeetingReports = new ReportTypeGetMeetingReports("Meeting", 0, "meeting");
            Meeting = reportTypeGetMeetingReports;
            ReportTypeGetMeetingReports reportTypeGetMeetingReports2 = new ReportTypeGetMeetingReports("Inline", 1, "inline");
            Inline = reportTypeGetMeetingReports2;
            ReportTypeGetMeetingReports[] reportTypeGetMeetingReportsArr = {reportTypeGetMeetingReports, reportTypeGetMeetingReports2};
            f13206e = reportTypeGetMeetingReportsArr;
            AbstractC3261a.m14855a(reportTypeGetMeetingReportsArr);
        }

        public ReportTypeGetMeetingReports(String str, int i, String str2) {
            this.f13207d = str2;
        }

        public static ReportTypeGetMeetingReports valueOf(String str) {
            return (ReportTypeGetMeetingReports) Enum.valueOf(ReportTypeGetMeetingReports.class, str);
        }

        public static ReportTypeGetMeetingReports[] values() {
            return (ReportTypeGetMeetingReports[]) f13206e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13207d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$ReportTypeGetMeetingReportsCohorts;", "", "Meeting", "Inline", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ReportTypeGetMeetingReportsCohorts {

        @yu2(name = "inline")
        public static final ReportTypeGetMeetingReportsCohorts Inline;

        @yu2(name = "meeting")
        public static final ReportTypeGetMeetingReportsCohorts Meeting;

        /* renamed from: e */
        public static final /* synthetic */ ReportTypeGetMeetingReportsCohorts[] f13208e;

        /* renamed from: d */
        public final String f13209d;

        static {
            ReportTypeGetMeetingReportsCohorts reportTypeGetMeetingReportsCohorts = new ReportTypeGetMeetingReportsCohorts("Meeting", 0, "meeting");
            Meeting = reportTypeGetMeetingReportsCohorts;
            ReportTypeGetMeetingReportsCohorts reportTypeGetMeetingReportsCohorts2 = new ReportTypeGetMeetingReportsCohorts("Inline", 1, "inline");
            Inline = reportTypeGetMeetingReportsCohorts2;
            ReportTypeGetMeetingReportsCohorts[] reportTypeGetMeetingReportsCohortsArr = {reportTypeGetMeetingReportsCohorts, reportTypeGetMeetingReportsCohorts2};
            f13208e = reportTypeGetMeetingReportsCohortsArr;
            AbstractC3261a.m14855a(reportTypeGetMeetingReportsCohortsArr);
        }

        public ReportTypeGetMeetingReportsCohorts(String str, int i, String str2) {
            this.f13209d = str2;
        }

        public static ReportTypeGetMeetingReportsCohorts valueOf(String str) {
            return (ReportTypeGetMeetingReportsCohorts) Enum.valueOf(ReportTypeGetMeetingReportsCohorts.class, str);
        }

        public static ReportTypeGetMeetingReportsCohorts[] values() {
            return (ReportTypeGetMeetingReportsCohorts[]) f13208e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13209d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$ReportTypeGetMeetingReportsGroups;", "", "Meeting", "Inline", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ReportTypeGetMeetingReportsGroups {

        @yu2(name = "inline")
        public static final ReportTypeGetMeetingReportsGroups Inline;

        @yu2(name = "meeting")
        public static final ReportTypeGetMeetingReportsGroups Meeting;

        /* renamed from: e */
        public static final /* synthetic */ ReportTypeGetMeetingReportsGroups[] f13210e;

        /* renamed from: d */
        public final String f13211d;

        static {
            ReportTypeGetMeetingReportsGroups reportTypeGetMeetingReportsGroups = new ReportTypeGetMeetingReportsGroups("Meeting", 0, "meeting");
            Meeting = reportTypeGetMeetingReportsGroups;
            ReportTypeGetMeetingReportsGroups reportTypeGetMeetingReportsGroups2 = new ReportTypeGetMeetingReportsGroups("Inline", 1, "inline");
            Inline = reportTypeGetMeetingReportsGroups2;
            ReportTypeGetMeetingReportsGroups[] reportTypeGetMeetingReportsGroupsArr = {reportTypeGetMeetingReportsGroups, reportTypeGetMeetingReportsGroups2};
            f13210e = reportTypeGetMeetingReportsGroupsArr;
            AbstractC3261a.m14855a(reportTypeGetMeetingReportsGroupsArr);
        }

        public ReportTypeGetMeetingReportsGroups(String str, int i, String str2) {
            this.f13211d = str2;
        }

        public static ReportTypeGetMeetingReportsGroups valueOf(String str) {
            return (ReportTypeGetMeetingReportsGroups) Enum.valueOf(ReportTypeGetMeetingReportsGroups.class, str);
        }

        public static ReportTypeGetMeetingReportsGroups[] values() {
            return (ReportTypeGetMeetingReportsGroups[]) f13210e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13211d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$ReportTypeGetMeetingReportsOverview;", "", "Meeting", "Inline", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ReportTypeGetMeetingReportsOverview {

        @yu2(name = "inline")
        public static final ReportTypeGetMeetingReportsOverview Inline;

        @yu2(name = "meeting")
        public static final ReportTypeGetMeetingReportsOverview Meeting;

        /* renamed from: e */
        public static final /* synthetic */ ReportTypeGetMeetingReportsOverview[] f13212e;

        /* renamed from: d */
        public final String f13213d;

        static {
            ReportTypeGetMeetingReportsOverview reportTypeGetMeetingReportsOverview = new ReportTypeGetMeetingReportsOverview("Meeting", 0, "meeting");
            Meeting = reportTypeGetMeetingReportsOverview;
            ReportTypeGetMeetingReportsOverview reportTypeGetMeetingReportsOverview2 = new ReportTypeGetMeetingReportsOverview("Inline", 1, "inline");
            Inline = reportTypeGetMeetingReportsOverview2;
            ReportTypeGetMeetingReportsOverview[] reportTypeGetMeetingReportsOverviewArr = {reportTypeGetMeetingReportsOverview, reportTypeGetMeetingReportsOverview2};
            f13212e = reportTypeGetMeetingReportsOverviewArr;
            AbstractC3261a.m14855a(reportTypeGetMeetingReportsOverviewArr);
        }

        public ReportTypeGetMeetingReportsOverview(String str, int i, String str2) {
            this.f13213d = str2;
        }

        public static ReportTypeGetMeetingReportsOverview valueOf(String str) {
            return (ReportTypeGetMeetingReportsOverview) Enum.valueOf(ReportTypeGetMeetingReportsOverview.class, str);
        }

        public static ReportTypeGetMeetingReportsOverview[] values() {
            return (ReportTypeGetMeetingReportsOverview[]) f13212e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13213d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$SeverityGetMeetingReports;", "", "S0", "S1", "S2", "S3", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class SeverityGetMeetingReports {

        /* renamed from: S0 */
        @yu2(name = "s0")
        public static final SeverityGetMeetingReports f13214S0;

        /* renamed from: S1 */
        @yu2(name = "s1")
        public static final SeverityGetMeetingReports f13215S1;

        /* renamed from: S2 */
        @yu2(name = "s2")
        public static final SeverityGetMeetingReports f13216S2;

        /* renamed from: S3 */
        @yu2(name = "s3")
        public static final SeverityGetMeetingReports f13217S3;

        /* renamed from: e */
        public static final /* synthetic */ SeverityGetMeetingReports[] f13218e;

        /* renamed from: d */
        public final String f13219d;

        static {
            SeverityGetMeetingReports severityGetMeetingReports = new SeverityGetMeetingReports("S0", 0, "s0");
            f13214S0 = severityGetMeetingReports;
            SeverityGetMeetingReports severityGetMeetingReports2 = new SeverityGetMeetingReports("S1", 1, "s1");
            f13215S1 = severityGetMeetingReports2;
            SeverityGetMeetingReports severityGetMeetingReports3 = new SeverityGetMeetingReports("S2", 2, "s2");
            f13216S2 = severityGetMeetingReports3;
            SeverityGetMeetingReports severityGetMeetingReports4 = new SeverityGetMeetingReports("S3", 3, "s3");
            f13217S3 = severityGetMeetingReports4;
            SeverityGetMeetingReports[] severityGetMeetingReportsArr = {severityGetMeetingReports, severityGetMeetingReports2, severityGetMeetingReports3, severityGetMeetingReports4};
            f13218e = severityGetMeetingReportsArr;
            AbstractC3261a.m14855a(severityGetMeetingReportsArr);
        }

        public SeverityGetMeetingReports(String str, int i, String str2) {
            this.f13219d = str2;
        }

        public static SeverityGetMeetingReports valueOf(String str) {
            return (SeverityGetMeetingReports) Enum.valueOf(SeverityGetMeetingReports.class, str);
        }

        public static SeverityGetMeetingReports[] values() {
            return (SeverityGetMeetingReports[]) f13218e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13219d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$SeverityGetMeetingReportsCohorts;", "", "S0", "S1", "S2", "S3", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class SeverityGetMeetingReportsCohorts {

        /* renamed from: S0 */
        @yu2(name = "s0")
        public static final SeverityGetMeetingReportsCohorts f13220S0;

        /* renamed from: S1 */
        @yu2(name = "s1")
        public static final SeverityGetMeetingReportsCohorts f13221S1;

        /* renamed from: S2 */
        @yu2(name = "s2")
        public static final SeverityGetMeetingReportsCohorts f13222S2;

        /* renamed from: S3 */
        @yu2(name = "s3")
        public static final SeverityGetMeetingReportsCohorts f13223S3;

        /* renamed from: e */
        public static final /* synthetic */ SeverityGetMeetingReportsCohorts[] f13224e;

        /* renamed from: d */
        public final String f13225d;

        static {
            SeverityGetMeetingReportsCohorts severityGetMeetingReportsCohorts = new SeverityGetMeetingReportsCohorts("S0", 0, "s0");
            f13220S0 = severityGetMeetingReportsCohorts;
            SeverityGetMeetingReportsCohorts severityGetMeetingReportsCohorts2 = new SeverityGetMeetingReportsCohorts("S1", 1, "s1");
            f13221S1 = severityGetMeetingReportsCohorts2;
            SeverityGetMeetingReportsCohorts severityGetMeetingReportsCohorts3 = new SeverityGetMeetingReportsCohorts("S2", 2, "s2");
            f13222S2 = severityGetMeetingReportsCohorts3;
            SeverityGetMeetingReportsCohorts severityGetMeetingReportsCohorts4 = new SeverityGetMeetingReportsCohorts("S3", 3, "s3");
            f13223S3 = severityGetMeetingReportsCohorts4;
            SeverityGetMeetingReportsCohorts[] severityGetMeetingReportsCohortsArr = {severityGetMeetingReportsCohorts, severityGetMeetingReportsCohorts2, severityGetMeetingReportsCohorts3, severityGetMeetingReportsCohorts4};
            f13224e = severityGetMeetingReportsCohortsArr;
            AbstractC3261a.m14855a(severityGetMeetingReportsCohortsArr);
        }

        public SeverityGetMeetingReportsCohorts(String str, int i, String str2) {
            this.f13225d = str2;
        }

        public static SeverityGetMeetingReportsCohorts valueOf(String str) {
            return (SeverityGetMeetingReportsCohorts) Enum.valueOf(SeverityGetMeetingReportsCohorts.class, str);
        }

        public static SeverityGetMeetingReportsCohorts[] values() {
            return (SeverityGetMeetingReportsCohorts[]) f13224e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13225d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$SeverityGetMeetingReportsGroups;", "", "S0", "S1", "S2", "S3", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class SeverityGetMeetingReportsGroups {

        /* renamed from: S0 */
        @yu2(name = "s0")
        public static final SeverityGetMeetingReportsGroups f13226S0;

        /* renamed from: S1 */
        @yu2(name = "s1")
        public static final SeverityGetMeetingReportsGroups f13227S1;

        /* renamed from: S2 */
        @yu2(name = "s2")
        public static final SeverityGetMeetingReportsGroups f13228S2;

        /* renamed from: S3 */
        @yu2(name = "s3")
        public static final SeverityGetMeetingReportsGroups f13229S3;

        /* renamed from: e */
        public static final /* synthetic */ SeverityGetMeetingReportsGroups[] f13230e;

        /* renamed from: d */
        public final String f13231d;

        static {
            SeverityGetMeetingReportsGroups severityGetMeetingReportsGroups = new SeverityGetMeetingReportsGroups("S0", 0, "s0");
            f13226S0 = severityGetMeetingReportsGroups;
            SeverityGetMeetingReportsGroups severityGetMeetingReportsGroups2 = new SeverityGetMeetingReportsGroups("S1", 1, "s1");
            f13227S1 = severityGetMeetingReportsGroups2;
            SeverityGetMeetingReportsGroups severityGetMeetingReportsGroups3 = new SeverityGetMeetingReportsGroups("S2", 2, "s2");
            f13228S2 = severityGetMeetingReportsGroups3;
            SeverityGetMeetingReportsGroups severityGetMeetingReportsGroups4 = new SeverityGetMeetingReportsGroups("S3", 3, "s3");
            f13229S3 = severityGetMeetingReportsGroups4;
            SeverityGetMeetingReportsGroups[] severityGetMeetingReportsGroupsArr = {severityGetMeetingReportsGroups, severityGetMeetingReportsGroups2, severityGetMeetingReportsGroups3, severityGetMeetingReportsGroups4};
            f13230e = severityGetMeetingReportsGroupsArr;
            AbstractC3261a.m14855a(severityGetMeetingReportsGroupsArr);
        }

        public SeverityGetMeetingReportsGroups(String str, int i, String str2) {
            this.f13231d = str2;
        }

        public static SeverityGetMeetingReportsGroups valueOf(String str) {
            return (SeverityGetMeetingReportsGroups) Enum.valueOf(SeverityGetMeetingReportsGroups.class, str);
        }

        public static SeverityGetMeetingReportsGroups[] values() {
            return (SeverityGetMeetingReportsGroups[]) f13230e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13231d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingReportsObservabilityApi$SeverityGetMeetingReportsOverview;", "", "S0", "S1", "S2", "S3", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class SeverityGetMeetingReportsOverview {

        /* renamed from: S0 */
        @yu2(name = "s0")
        public static final SeverityGetMeetingReportsOverview f13232S0;

        /* renamed from: S1 */
        @yu2(name = "s1")
        public static final SeverityGetMeetingReportsOverview f13233S1;

        /* renamed from: S2 */
        @yu2(name = "s2")
        public static final SeverityGetMeetingReportsOverview f13234S2;

        /* renamed from: S3 */
        @yu2(name = "s3")
        public static final SeverityGetMeetingReportsOverview f13235S3;

        /* renamed from: e */
        public static final /* synthetic */ SeverityGetMeetingReportsOverview[] f13236e;

        /* renamed from: d */
        public final String f13237d;

        static {
            SeverityGetMeetingReportsOverview severityGetMeetingReportsOverview = new SeverityGetMeetingReportsOverview("S0", 0, "s0");
            f13232S0 = severityGetMeetingReportsOverview;
            SeverityGetMeetingReportsOverview severityGetMeetingReportsOverview2 = new SeverityGetMeetingReportsOverview("S1", 1, "s1");
            f13233S1 = severityGetMeetingReportsOverview2;
            SeverityGetMeetingReportsOverview severityGetMeetingReportsOverview3 = new SeverityGetMeetingReportsOverview("S2", 2, "s2");
            f13234S2 = severityGetMeetingReportsOverview3;
            SeverityGetMeetingReportsOverview severityGetMeetingReportsOverview4 = new SeverityGetMeetingReportsOverview("S3", 3, "s3");
            f13235S3 = severityGetMeetingReportsOverview4;
            SeverityGetMeetingReportsOverview[] severityGetMeetingReportsOverviewArr = {severityGetMeetingReportsOverview, severityGetMeetingReportsOverview2, severityGetMeetingReportsOverview3, severityGetMeetingReportsOverview4};
            f13236e = severityGetMeetingReportsOverviewArr;
            AbstractC3261a.m14855a(severityGetMeetingReportsOverviewArr);
        }

        public SeverityGetMeetingReportsOverview(String str, int i, String str2) {
            this.f13237d = str2;
        }

        public static SeverityGetMeetingReportsOverview valueOf(String str) {
            return (SeverityGetMeetingReportsOverview) Enum.valueOf(SeverityGetMeetingReportsOverview.class, str);
        }

        public static SeverityGetMeetingReportsOverview[] values() {
            return (SeverityGetMeetingReportsOverview[]) f13236e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13237d.toString();
        }
    }

    static /* synthetic */ Object getMeetingReports$default(MeetingReportsObservabilityApi meetingReportsObservabilityApi, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2, SeverityGetMeetingReports severityGetMeetingReports, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, ReportTypeGetMeetingReports reportTypeGetMeetingReports, Boolean bool, String str10, Integer num, String str11, nv0 nv0Var, int i, Object obj) {
        if (obj == null) {
            return meetingReportsObservabilityApi.getMeetingReports((i & 1) != 0 ? null : offsetDateTime, (i & 2) != 0 ? null : offsetDateTime2, (i & 4) != 0 ? null : severityGetMeetingReports, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & y13.f42929j) != 0 ? null : str6, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? null : str9, (i & 4096) != 0 ? null : reportTypeGetMeetingReports, (i & 8192) != 0 ? null : bool, (i & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? null : str10, (32768 & i) != 0 ? 25 : num, (i & ETagPayloadStore.CHUNK_CHARS) != 0 ? null : str11, nv0Var);
        }
        ts3.m19572m("Super calls with default arguments not supported in this target, function: getMeetingReports");
        return null;
    }

    static /* synthetic */ Object getMeetingReportsCohorts$default(MeetingReportsObservabilityApi meetingReportsObservabilityApi, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2, SeverityGetMeetingReportsCohorts severityGetMeetingReportsCohorts, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, ReportTypeGetMeetingReportsCohorts reportTypeGetMeetingReportsCohorts, Boolean bool, String str10, nv0 nv0Var, int i, Object obj) {
        if (obj == null) {
            return meetingReportsObservabilityApi.getMeetingReportsCohorts((i & 1) != 0 ? null : offsetDateTime, (i & 2) != 0 ? null : offsetDateTime2, (i & 4) != 0 ? null : severityGetMeetingReportsCohorts, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & y13.f42929j) != 0 ? null : str6, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? null : str9, (i & 4096) != 0 ? null : reportTypeGetMeetingReportsCohorts, (i & 8192) != 0 ? null : bool, (i & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? null : str10, nv0Var);
        }
        ts3.m19572m("Super calls with default arguments not supported in this target, function: getMeetingReportsCohorts");
        return null;
    }

    static /* synthetic */ Object getMeetingReportsGroups$default(MeetingReportsObservabilityApi meetingReportsObservabilityApi, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2, SeverityGetMeetingReportsGroups severityGetMeetingReportsGroups, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, ReportTypeGetMeetingReportsGroups reportTypeGetMeetingReportsGroups, Boolean bool, String str10, GroupByGetMeetingReportsGroups groupByGetMeetingReportsGroups, nv0 nv0Var, int i, Object obj) {
        if (obj == null) {
            return meetingReportsObservabilityApi.getMeetingReportsGroups((i & 1) != 0 ? null : offsetDateTime, (i & 2) != 0 ? null : offsetDateTime2, (i & 4) != 0 ? null : severityGetMeetingReportsGroups, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & y13.f42929j) != 0 ? null : str6, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? null : str9, (i & 4096) != 0 ? null : reportTypeGetMeetingReportsGroups, (i & 8192) != 0 ? null : bool, (i & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? null : str10, (i & 32768) != 0 ? GroupByGetMeetingReportsGroups.Signature : groupByGetMeetingReportsGroups, nv0Var);
        }
        ts3.m19572m("Super calls with default arguments not supported in this target, function: getMeetingReportsGroups");
        return null;
    }

    static /* synthetic */ Object getMeetingReportsOverview$default(MeetingReportsObservabilityApi meetingReportsObservabilityApi, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2, SeverityGetMeetingReportsOverview severityGetMeetingReportsOverview, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, ReportTypeGetMeetingReportsOverview reportTypeGetMeetingReportsOverview, Boolean bool, String str10, nv0 nv0Var, int i, Object obj) {
        if (obj == null) {
            return meetingReportsObservabilityApi.getMeetingReportsOverview((i & 1) != 0 ? null : offsetDateTime, (i & 2) != 0 ? null : offsetDateTime2, (i & 4) != 0 ? null : severityGetMeetingReportsOverview, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & y13.f42929j) != 0 ? null : str6, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? null : str9, (i & 4096) != 0 ? null : reportTypeGetMeetingReportsOverview, (i & 8192) != 0 ? null : bool, (i & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? null : str10, nv0Var);
        }
        ts3.m19572m("Super calls with default arguments not supported in this target, function: getMeetingReportsOverview");
        return null;
    }

    @t62("api/v1/internal/meeting-reports/observability/reports")
    Object getMeetingReports(@qx4("start_at") OffsetDateTime offsetDateTime, @qx4("end_at") OffsetDateTime offsetDateTime2, @qx4("severity") SeverityGetMeetingReports severityGetMeetingReports, @qx4("signature") String str, @qx4("output_device_family") String str2, @qx4("output_device") String str3, @qx4("mic_device") String str4, @qx4("meeting_platform") String str5, @qx4("app_version") String str6, @qx4("known_issue") String str7, @qx4("job_status") String str8, @qx4("report_category") String str9, @qx4("report_type") ReportTypeGetMeetingReports reportTypeGetMeetingReports, @qx4("wispr_user") Boolean bool, @qx4("search") String str10, @qx4("limit") Integer num, @qx4("cursor") String str11, nv0<? super n55<MeetingReportItems>> nv0Var);

    @t62("api/v1/internal/meeting-reports/observability/cohorts")
    Object getMeetingReportsCohorts(@qx4("start_at") OffsetDateTime offsetDateTime, @qx4("end_at") OffsetDateTime offsetDateTime2, @qx4("severity") SeverityGetMeetingReportsCohorts severityGetMeetingReportsCohorts, @qx4("signature") String str, @qx4("output_device_family") String str2, @qx4("output_device") String str3, @qx4("mic_device") String str4, @qx4("meeting_platform") String str5, @qx4("app_version") String str6, @qx4("known_issue") String str7, @qx4("job_status") String str8, @qx4("report_category") String str9, @qx4("report_type") ReportTypeGetMeetingReportsCohorts reportTypeGetMeetingReportsCohorts, @qx4("wispr_user") Boolean bool, @qx4("search") String str10, nv0<? super n55<ReportCohorts>> nv0Var);

    @t62("api/v1/internal/meeting-reports/observability/groups")
    Object getMeetingReportsGroups(@qx4("start_at") OffsetDateTime offsetDateTime, @qx4("end_at") OffsetDateTime offsetDateTime2, @qx4("severity") SeverityGetMeetingReportsGroups severityGetMeetingReportsGroups, @qx4("signature") String str, @qx4("output_device_family") String str2, @qx4("output_device") String str3, @qx4("mic_device") String str4, @qx4("meeting_platform") String str5, @qx4("app_version") String str6, @qx4("known_issue") String str7, @qx4("job_status") String str8, @qx4("report_category") String str9, @qx4("report_type") ReportTypeGetMeetingReportsGroups reportTypeGetMeetingReportsGroups, @qx4("wispr_user") Boolean bool, @qx4("search") String str10, @qx4("group_by") GroupByGetMeetingReportsGroups groupByGetMeetingReportsGroups, nv0<? super n55<ReportGroups>> nv0Var);

    @t62("api/v1/internal/meeting-reports/observability")
    Object getMeetingReportsOverview(@qx4("start_at") OffsetDateTime offsetDateTime, @qx4("end_at") OffsetDateTime offsetDateTime2, @qx4("severity") SeverityGetMeetingReportsOverview severityGetMeetingReportsOverview, @qx4("signature") String str, @qx4("output_device_family") String str2, @qx4("output_device") String str3, @qx4("mic_device") String str4, @qx4("meeting_platform") String str5, @qx4("app_version") String str6, @qx4("known_issue") String str7, @qx4("job_status") String str8, @qx4("report_category") String str9, @qx4("report_type") ReportTypeGetMeetingReportsOverview reportTypeGetMeetingReportsOverview, @qx4("wispr_user") Boolean bool, @qx4("search") String str10, nv0<? super n55<ReportOverview>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/MeetingShareApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.flow.openapi.models.AddRecipientsRequest;
import com.wispr.flow.openapi.models.AddRecipientsResponse;
import com.wispr.flow.openapi.models.ShareStateResponse;
import com.wispr.flow.openapi.models.SharedNoteListResponse;
import com.wispr.flow.openapi.models.SharedNoteResponse;
import com.wispr.flow.openapi.models.SharedNoteShareStateResponse;
import com.wispr.flow.openapi.models.SharedNoteTranscriptResponse;
import com.wispr.flow.openapi.models.SharedNotesBatchRequest;
import com.wispr.flow.openapi.models.SharedNotesBatchResponse;
import com.wispr.flow.openapi.models.UpsertShareRequest;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import p000.kh4;
import p000.lc4;
import p000.mb2;
import p000.mc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J6\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\f\u001a\u00020\u0006H§@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0011\u0010\u0012J,\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\b\b\u0001\u0010\u0013\u001a\u00020\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\b2\b\b\u0001\u0010\u0013\u001a\u00020\u0006H§@¢\u0006\u0004\b\u0018\u0010\u0019J:\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\b2\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0004\b \u0010!JD\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\b2\b\b\u0001\u0010\u0013\u001a\u00020\u00062\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u001d2\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0004\b$\u0010%J \u0010)\u001a\b\u0012\u0004\u0012\u00020(0\b2\b\b\u0001\u0010'\u001a\u00020&H§@¢\u0006\u0004\b)\u0010*J6\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010,\u001a\u00020+2\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0004\b-\u0010.¨\u0006/À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingShareApi;", "", "Ljava/util/UUID;", "meetingId", "Lcom/wispr/flow/openapi/models/AddRecipientsRequest;", "addRecipientsRequest", "", "xSupportsHistoryLock", "Ln55;", "Lcom/wispr/flow/openapi/models/AddRecipientsResponse;", "addMeetingShareRecipients", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/AddRecipientsRequest;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", CustomerIoInteractor.TRAIT_EMAIL, "", "deleteMeetingShareRecipient", "(Ljava/util/UUID;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ShareStateResponse;", "getMeetingShareState", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "slug", "Lcom/wispr/flow/openapi/models/SharedNoteTranscriptResponse;", "getSharedMeetingNoteTranscript", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SharedNoteShareStateResponse;", "getSharedNoteShareState", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "", "limit", "cursor", "", "supportsNameChips", "Lcom/wispr/flow/openapi/models/SharedNoteListResponse;", "listSharedMeetingNotes", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lnv0;)Ljava/lang/Object;", "includeActionItems", "Lcom/wispr/flow/openapi/models/SharedNoteResponse;", "resolveSharedMeetingNote", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SharedNotesBatchRequest;", "sharedNotesBatchRequest", "Lcom/wispr/flow/openapi/models/SharedNotesBatchResponse;", "resolveSharedMeetingNotesBatch", "(Lcom/wispr/flow/openapi/models/SharedNotesBatchRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpsertShareRequest;", "upsertShareRequest", "upsertMeetingShare", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpsertShareRequest;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface MeetingShareApi {
    static /* synthetic */ Object addMeetingShareRecipients$default(MeetingShareApi meetingShareApi, UUID uuid, AddRecipientsRequest addRecipientsRequest, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: addMeetingShareRecipients");
            return null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return meetingShareApi.addMeetingShareRecipients(uuid, addRecipientsRequest, str, nv0Var);
    }

    static /* synthetic */ Object getSharedMeetingNoteTranscript$default(MeetingShareApi meetingShareApi, String str, String str2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getSharedMeetingNoteTranscript");
            return null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return meetingShareApi.getSharedMeetingNoteTranscript(str, str2, nv0Var);
    }

    static /* synthetic */ Object listSharedMeetingNotes$default(MeetingShareApi meetingShareApi, Integer num, String str, Boolean bool, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: listSharedMeetingNotes");
            return null;
        }
        if ((i & 1) != 0) {
            num = 10;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            bool = Boolean.FALSE;
        }
        return meetingShareApi.listSharedMeetingNotes(num, str, bool, nv0Var);
    }

    static /* synthetic */ Object resolveSharedMeetingNote$default(MeetingShareApi meetingShareApi, String str, Boolean bool, Boolean bool2, String str2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: resolveSharedMeetingNote");
            return null;
        }
        if ((i & 2) != 0) {
            bool = Boolean.FALSE;
        }
        Boolean bool3 = bool;
        if ((i & 4) != 0) {
            bool2 = Boolean.FALSE;
        }
        return meetingShareApi.resolveSharedMeetingNote(str, bool3, bool2, (i & 8) != 0 ? null : str2, nv0Var);
    }

    static /* synthetic */ Object upsertMeetingShare$default(MeetingShareApi meetingShareApi, UUID uuid, UpsertShareRequest upsertShareRequest, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: upsertMeetingShare");
            return null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return meetingShareApi.upsertMeetingShare(uuid, upsertShareRequest, str, nv0Var);
    }

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/meetings/{meeting_id}/share/recipients")
    Object addMeetingShareRecipients(@kh4("meeting_id") UUID uuid, @s30 AddRecipientsRequest addRecipientsRequest, @mb2("x-supports-history-lock") String str, nv0<? super n55<AddRecipientsResponse>> nv0Var);

    @yx0("api/v1/meetings/{meeting_id}/share/recipients/{email}")
    Object deleteMeetingShareRecipient(@kh4("meeting_id") UUID uuid, @kh4("email") String str, nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/meetings/{meeting_id}/share")
    Object getMeetingShareState(@kh4("meeting_id") UUID uuid, nv0<? super n55<ShareStateResponse>> nv0Var);

    @t62("api/v1/meetings/shared/{slug}/transcript")
    Object getSharedMeetingNoteTranscript(@kh4("slug") String str, @mb2("x-supports-history-lock") String str2, nv0<? super n55<SharedNoteTranscriptResponse>> nv0Var);

    @t62("api/v1/meetings/shared/{slug}/share")
    Object getSharedNoteShareState(@kh4("slug") String str, nv0<? super n55<SharedNoteShareStateResponse>> nv0Var);

    @t62("api/v1/meetings/shared")
    Object listSharedMeetingNotes(@qx4("limit") Integer num, @qx4("cursor") String str, @qx4("supports_name_chips") Boolean bool, nv0<? super n55<SharedNoteListResponse>> nv0Var);

    @t62("api/v1/meetings/shared/{slug}")
    Object resolveSharedMeetingNote(@kh4("slug") String str, @qx4("supports_name_chips") Boolean bool, @qx4("include_action_items") Boolean bool2, @mb2("x-supports-history-lock") String str2, nv0<? super n55<SharedNoteResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/meetings/shared/batch")
    Object resolveSharedMeetingNotesBatch(@s30 SharedNotesBatchRequest sharedNotesBatchRequest, nv0<? super n55<SharedNotesBatchResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @mc4("api/v1/meetings/{meeting_id}/share")
    Object upsertMeetingShare(@kh4("meeting_id") UUID uuid, @s30 UpsertShareRequest upsertShareRequest, @mb2("x-supports-history-lock") String str, nv0<? super n55<ShareStateResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/MeetingSummaryFeedbackAdminApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.SummaryFeedbackAdminAudioUrl;
import com.wispr.flow.openapi.models.SummaryFeedbackAdminDetail;
import com.wispr.flow.openapi.models.SummaryFeedbackAdminList;
import com.wispr.flow.openapi.models.SummaryFeedbackAdminStats;
import com.wispr.flow.openapi.models.SummaryFeedbackRating;
import java.time.OffsetDateTime;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.t62;
import p000.ts3;
import p000.yu2;

@Metadata(m14735d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u001dJ \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\t\u0010\u0007JN\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\n2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u000fH§@¢\u0006\u0004\b\u0013\u0010\u0014Jj\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00042\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u000fH§@¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001eÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingSummaryFeedbackAdminApi;", "", "Ljava/util/UUID;", "feedbackId", "Ln55;", "Lcom/wispr/flow/openapi/models/SummaryFeedbackAdminAudioUrl;", "createSummaryFeedbackAudioUrl", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SummaryFeedbackAdminDetail;", "getSummaryFeedbackAdminDetail", "Ljava/time/OffsetDateTime;", "since", "until", "Lcom/wispr/flow/openapi/apis/MeetingSummaryFeedbackAdminApi$BucketGetSummaryFeedbackAdminStats;", "bucket", "", "promptVersion", "summaryModel", "Lcom/wispr/flow/openapi/models/SummaryFeedbackAdminStats;", "getSummaryFeedbackAdminStats", "(Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lcom/wispr/flow/openapi/apis/MeetingSummaryFeedbackAdminApi$BucketGetSummaryFeedbackAdminStats;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SummaryFeedbackRating;", "rating", "", "limit", "cursor", "Lcom/wispr/flow/openapi/models/SummaryFeedbackAdminList;", "listSummaryFeedbackAdmin", "(Lcom/wispr/flow/openapi/models/SummaryFeedbackRating;Ljava/lang/String;Ljava/lang/String;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Ljava/lang/Integer;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "BucketGetSummaryFeedbackAdminStats", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface MeetingSummaryFeedbackAdminApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingSummaryFeedbackAdminApi$BucketGetSummaryFeedbackAdminStats;", "", "Day", "Week", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class BucketGetSummaryFeedbackAdminStats {

        @yu2(name = "day")
        public static final BucketGetSummaryFeedbackAdminStats Day;

        @yu2(name = "week")
        public static final BucketGetSummaryFeedbackAdminStats Week;

        /* renamed from: e */
        public static final /* synthetic */ BucketGetSummaryFeedbackAdminStats[] f13238e;

        /* renamed from: d */
        public final String f13239d;

        static {
            BucketGetSummaryFeedbackAdminStats bucketGetSummaryFeedbackAdminStats = new BucketGetSummaryFeedbackAdminStats("Day", 0, "day");
            Day = bucketGetSummaryFeedbackAdminStats;
            BucketGetSummaryFeedbackAdminStats bucketGetSummaryFeedbackAdminStats2 = new BucketGetSummaryFeedbackAdminStats("Week", 1, "week");
            Week = bucketGetSummaryFeedbackAdminStats2;
            BucketGetSummaryFeedbackAdminStats[] bucketGetSummaryFeedbackAdminStatsArr = {bucketGetSummaryFeedbackAdminStats, bucketGetSummaryFeedbackAdminStats2};
            f13238e = bucketGetSummaryFeedbackAdminStatsArr;
            AbstractC3261a.m14855a(bucketGetSummaryFeedbackAdminStatsArr);
        }

        public BucketGetSummaryFeedbackAdminStats(String str, int i, String str2) {
            this.f13239d = str2;
        }

        public static BucketGetSummaryFeedbackAdminStats valueOf(String str) {
            return (BucketGetSummaryFeedbackAdminStats) Enum.valueOf(BucketGetSummaryFeedbackAdminStats.class, str);
        }

        public static BucketGetSummaryFeedbackAdminStats[] values() {
            return (BucketGetSummaryFeedbackAdminStats[]) f13238e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13239d.toString();
        }
    }

    static /* synthetic */ Object getSummaryFeedbackAdminStats$default(MeetingSummaryFeedbackAdminApi meetingSummaryFeedbackAdminApi, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2, BucketGetSummaryFeedbackAdminStats bucketGetSummaryFeedbackAdminStats, String str, String str2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getSummaryFeedbackAdminStats");
            return null;
        }
        if ((i & 4) != 0) {
            bucketGetSummaryFeedbackAdminStats = BucketGetSummaryFeedbackAdminStats.Day;
        }
        return meetingSummaryFeedbackAdminApi.getSummaryFeedbackAdminStats(offsetDateTime, offsetDateTime2, bucketGetSummaryFeedbackAdminStats, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, nv0Var);
    }

    static /* synthetic */ Object listSummaryFeedbackAdmin$default(MeetingSummaryFeedbackAdminApi meetingSummaryFeedbackAdminApi, SummaryFeedbackRating summaryFeedbackRating, String str, String str2, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2, Integer num, String str3, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: listSummaryFeedbackAdmin");
            return null;
        }
        if ((i & 1) != 0) {
            summaryFeedbackRating = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            offsetDateTime = null;
        }
        if ((i & 16) != 0) {
            offsetDateTime2 = null;
        }
        if ((i & 32) != 0) {
            num = 50;
        }
        if ((i & 64) != 0) {
            str3 = null;
        }
        return meetingSummaryFeedbackAdminApi.listSummaryFeedbackAdmin(summaryFeedbackRating, str, str2, offsetDateTime, offsetDateTime2, num, str3, nv0Var);
    }

    @lc4("api/v1/internal/meeting-summary-feedback/{feedback_id}/audio-url")
    Object createSummaryFeedbackAudioUrl(@kh4("feedback_id") UUID uuid, nv0<? super n55<SummaryFeedbackAdminAudioUrl>> nv0Var);

    @t62("api/v1/internal/meeting-summary-feedback/{feedback_id}")
    Object getSummaryFeedbackAdminDetail(@kh4("feedback_id") UUID uuid, nv0<? super n55<SummaryFeedbackAdminDetail>> nv0Var);

    @t62("api/v1/internal/meeting-summary-feedback/stats")
    Object getSummaryFeedbackAdminStats(@qx4("since") OffsetDateTime offsetDateTime, @qx4("until") OffsetDateTime offsetDateTime2, @qx4("bucket") BucketGetSummaryFeedbackAdminStats bucketGetSummaryFeedbackAdminStats, @qx4("promptVersion") String str, @qx4("summaryModel") String str2, nv0<? super n55<SummaryFeedbackAdminStats>> nv0Var);

    @t62("api/v1/internal/meeting-summary-feedback")
    Object listSummaryFeedbackAdmin(@qx4("rating") SummaryFeedbackRating summaryFeedbackRating, @qx4("promptVersion") String str, @qx4("summaryModel") String str2, @qx4("since") OffsetDateTime offsetDateTime, @qx4("until") OffsetDateTime offsetDateTime2, @qx4("limit") Integer num, @qx4("cursor") String str3, nv0<? super n55<SummaryFeedbackAdminList>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/MeetingSummaryFeedbackApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.MeetingSummaryFeedbackRequest;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.xb2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\tJ*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingSummaryFeedbackApi;", "", "Ljava/util/UUID;", "meetingId", "Lcom/wispr/flow/openapi/models/MeetingSummaryFeedbackRequest;", "meetingSummaryFeedbackRequest", "Ln55;", "", "submitSummaryFeedback", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/MeetingSummaryFeedbackRequest;Lnv0;)Ljava/lang/Object;", "feedbackId", "withdrawSummaryFeedback", "(Ljava/util/UUID;Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface MeetingSummaryFeedbackApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/meetings/{meeting_id}/summary-feedback")
    Object submitSummaryFeedback(@kh4("meeting_id") UUID uuid, @s30 MeetingSummaryFeedbackRequest meetingSummaryFeedbackRequest, nv0<? super n55<Unit>> nv0Var);

    @yx0("api/v1/meetings/{meeting_id}/summary-feedback/{feedback_id}")
    Object withdrawSummaryFeedback(@kh4("meeting_id") UUID uuid, @kh4("feedback_id") UUID uuid2, nv0<? super n55<Unit>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/MeetingsApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.flow.openapi.models.LiveTranscriptUploadUrlRequest;
import com.wispr.flow.openapi.models.MeetingFolderSuggestionRequest;
import com.wispr.flow.openapi.models.MeetingFolderSuggestionResponse;
import com.wispr.flow.openapi.models.MeetingQuickSummaryRequest;
import com.wispr.flow.openapi.models.MeetingQuickSummaryResponse;
import com.wispr.flow.openapi.models.MeetingRecordingStateRequest;
import com.wispr.flow.openapi.models.MeetingRecordingStateResponse;
import com.wispr.flow.openapi.models.MeetingRefinedTranscriptUrlResponse;
import com.wispr.flow.openapi.models.MeetingSpeakerContactAssignmentRequest;
import com.wispr.flow.openapi.models.MeetingStatusResponse;
import com.wispr.flow.openapi.models.MeetingSyncRequest;
import com.wispr.flow.openapi.models.MeetingSyncResponse;
import com.wispr.flow.openapi.models.MeetingTranscriptSpeakerReassignmentRequest;
import com.wispr.flow.openapi.models.MeetingTranscriptSpeakerReassignmentResponse;
import com.wispr.flow.openapi.models.MeetingTranscriptSpeakerSplitRequest;
import com.wispr.flow.openapi.models.MeetingTranscriptSpeakerSplitResponse;
import com.wispr.flow.openapi.models.MeetingUploadUrlRequest;
import com.wispr.flow.openapi.models.MeetingUploadUrlResponse;
import com.wispr.flow.openapi.models.NotetakerWeeklyQuotaResponse;
import com.wispr.flow.openapi.models.RefineJobStatus;
import com.wispr.flow.openapi.models.SpeakerMap;
import com.wispr.flow.openapi.models.SpeakerObservationsUploadUrlRequest;
import com.wispr.flow.openapi.models.TranscriptCorrections;
import com.wispr.flow.openapi.models.UpdateTranscriptCorrectionRequest;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import p000.kc4;
import p000.kh4;
import p000.lc4;
import p000.mb2;
import p000.mc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J6\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0004\b\n\u0010\u000bJ8\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0012\u001a\u00020\u0011H§@¢\u0006\u0004\b\u0014\u0010\u0015J*\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0017\u001a\u00020\u0016H§@¢\u0006\u0004\b\u0019\u0010\u001aJ*\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u001c\u001a\u00020\u001bH§@¢\u0006\u0004\b\u001e\u0010\u001fJ*\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010!\u001a\u00020 H§@¢\u0006\u0004\b\"\u0010#J*\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010%\u001a\u00020$H§@¢\u0006\u0004\b&\u0010'J \u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b(\u0010)J6\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010+\u001a\u00020*2\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0004\b-\u0010.J\u0016\u00100\u001a\b\u0012\u0004\u0012\u00020/0\bH§@¢\u0006\u0004\b0\u00101J,\u00103\u001a\b\u0012\u0004\u0012\u0002020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0004\b3\u00104J,\u00106\u001a\b\u0012\u0004\u0012\u0002050\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0004\b6\u00104J6\u0010:\u001a\b\u0012\u0004\u0012\u0002090\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u00108\u001a\u0002072\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0004\b:\u0010;J*\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010=\u001a\u00020<H§@¢\u0006\u0004\b?\u0010@J6\u0010D\u001a\b\u0012\u0004\u0012\u00020C0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010B\u001a\u00020A2\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0004\bD\u0010EJ,\u0010K\u001a\b\u0012\u0004\u0012\u00020J0\b2\b\b\u0001\u0010G\u001a\u00020F2\n\b\u0003\u0010I\u001a\u0004\u0018\u00010HH§@¢\u0006\u0004\bK\u0010LJ6\u0010O\u001a\b\u0012\u0004\u0012\u0002050\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010N\u001a\u00020M2\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0004\bO\u0010P¨\u0006QÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MeetingsApi;", "", "Ljava/util/UUID;", "meetingId", "Lcom/wispr/flow/openapi/models/MeetingSpeakerContactAssignmentRequest;", "meetingSpeakerContactAssignmentRequest", "", "xSupportsHistoryLock", "Ln55;", "Lcom/wispr/flow/openapi/models/SpeakerMap;", "assignSpeakerContact", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/MeetingSpeakerContactAssignmentRequest;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", AuthSignalTelemetry.C1705a.OUTCOME, "candidatePosition", "", "clearCandidateSummary", "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/LiveTranscriptUploadUrlRequest;", "liveTranscriptUploadUrlRequest", "Lcom/wispr/flow/openapi/models/MeetingUploadUrlResponse;", "createLiveTranscriptUploadUrl", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/LiveTranscriptUploadUrlRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MeetingFolderSuggestionRequest;", "meetingFolderSuggestionRequest", "Lcom/wispr/flow/openapi/models/MeetingFolderSuggestionResponse;", "createMeetingFolderSuggestion", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/MeetingFolderSuggestionRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MeetingQuickSummaryRequest;", "meetingQuickSummaryRequest", "Lcom/wispr/flow/openapi/models/MeetingQuickSummaryResponse;", "createMeetingQuickSummary", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/MeetingQuickSummaryRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MeetingUploadUrlRequest;", "meetingUploadUrlRequest", "createMeetingUploadUrl", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/MeetingUploadUrlRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SpeakerObservationsUploadUrlRequest;", "speakerObservationsUploadUrlRequest", "createSpeakerObservationsUploadUrl", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/SpeakerObservationsUploadUrlRequest;Lnv0;)Ljava/lang/Object;", "deleteMeeting", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/RefineJobStatus;", "clientStatus", "Lcom/wispr/flow/openapi/models/MeetingStatusResponse;", "getMeetingStatus", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/RefineJobStatus;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/NotetakerWeeklyQuotaResponse;", "getNotetakerWeeklyQuota", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MeetingRefinedTranscriptUrlResponse;", "getRefinedTranscriptDownloadUrl", "(Ljava/util/UUID;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/TranscriptCorrections;", "getTranscriptCorrections", "Lcom/wispr/flow/openapi/models/MeetingTranscriptSpeakerReassignmentRequest;", "meetingTranscriptSpeakerReassignmentRequest", "Lcom/wispr/flow/openapi/models/MeetingTranscriptSpeakerReassignmentResponse;", "reassignMeetingTranscriptSpeakers", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/MeetingTranscriptSpeakerReassignmentRequest;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MeetingRecordingStateRequest;", "meetingRecordingStateRequest", "Lcom/wispr/flow/openapi/models/MeetingRecordingStateResponse;", "reportRecordingState", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/MeetingRecordingStateRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MeetingTranscriptSpeakerSplitRequest;", "meetingTranscriptSpeakerSplitRequest", "Lcom/wispr/flow/openapi/models/MeetingTranscriptSpeakerSplitResponse;", "splitMeetingTranscriptSpeaker", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/MeetingTranscriptSpeakerSplitRequest;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MeetingSyncRequest;", "meetingSyncRequest", "", "contentLength", "Lcom/wispr/flow/openapi/models/MeetingSyncResponse;", "syncMeetings", "(Lcom/wispr/flow/openapi/models/MeetingSyncRequest;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateTranscriptCorrectionRequest;", "updateTranscriptCorrectionRequest", "updateTranscriptCorrection", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdateTranscriptCorrectionRequest;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface MeetingsApi {
    static /* synthetic */ Object assignSpeakerContact$default(MeetingsApi meetingsApi, UUID uuid, MeetingSpeakerContactAssignmentRequest meetingSpeakerContactAssignmentRequest, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: assignSpeakerContact");
            return null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return meetingsApi.assignSpeakerContact(uuid, meetingSpeakerContactAssignmentRequest, str, nv0Var);
    }

    static /* synthetic */ Object clearCandidateSummary$default(MeetingsApi meetingsApi, UUID uuid, String str, String str2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: clearCandidateSummary");
            return null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return meetingsApi.clearCandidateSummary(uuid, str, str2, nv0Var);
    }

    static /* synthetic */ Object getMeetingStatus$default(MeetingsApi meetingsApi, UUID uuid, RefineJobStatus refineJobStatus, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getMeetingStatus");
            return null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return meetingsApi.getMeetingStatus(uuid, refineJobStatus, str, nv0Var);
    }

    static /* synthetic */ Object getRefinedTranscriptDownloadUrl$default(MeetingsApi meetingsApi, UUID uuid, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getRefinedTranscriptDownloadUrl");
            return null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return meetingsApi.getRefinedTranscriptDownloadUrl(uuid, str, nv0Var);
    }

    static /* synthetic */ Object getTranscriptCorrections$default(MeetingsApi meetingsApi, UUID uuid, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getTranscriptCorrections");
            return null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return meetingsApi.getTranscriptCorrections(uuid, str, nv0Var);
    }

    static /* synthetic */ Object reassignMeetingTranscriptSpeakers$default(MeetingsApi meetingsApi, UUID uuid, MeetingTranscriptSpeakerReassignmentRequest meetingTranscriptSpeakerReassignmentRequest, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: reassignMeetingTranscriptSpeakers");
            return null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return meetingsApi.reassignMeetingTranscriptSpeakers(uuid, meetingTranscriptSpeakerReassignmentRequest, str, nv0Var);
    }

    static /* synthetic */ Object splitMeetingTranscriptSpeaker$default(MeetingsApi meetingsApi, UUID uuid, MeetingTranscriptSpeakerSplitRequest meetingTranscriptSpeakerSplitRequest, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: splitMeetingTranscriptSpeaker");
            return null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return meetingsApi.splitMeetingTranscriptSpeaker(uuid, meetingTranscriptSpeakerSplitRequest, str, nv0Var);
    }

    static /* synthetic */ Object syncMeetings$default(MeetingsApi meetingsApi, MeetingSyncRequest meetingSyncRequest, Integer num, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: syncMeetings");
            return null;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        return meetingsApi.syncMeetings(meetingSyncRequest, num, nv0Var);
    }

    static /* synthetic */ Object updateTranscriptCorrection$default(MeetingsApi meetingsApi, UUID uuid, UpdateTranscriptCorrectionRequest updateTranscriptCorrectionRequest, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: updateTranscriptCorrection");
            return null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return meetingsApi.updateTranscriptCorrection(uuid, updateTranscriptCorrectionRequest, str, nv0Var);
    }

    @xb2({"Content-Type: application/json"})
    @mc4("api/v1/meetings/{meeting_id}/speaker-contact")
    Object assignSpeakerContact(@kh4("meeting_id") UUID uuid, @s30 MeetingSpeakerContactAssignmentRequest meetingSpeakerContactAssignmentRequest, @mb2("x-supports-history-lock") String str, nv0<? super n55<SpeakerMap>> nv0Var);

    @yx0("api/v1/meetings/{meeting_id}/candidate-summary")
    Object clearCandidateSummary(@kh4("meeting_id") UUID uuid, @qx4("outcome") String str, @qx4("candidate_position") String str2, nv0<? super n55<Unit>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/meetings/{meeting_id}/live-transcript/upload-url")
    Object createLiveTranscriptUploadUrl(@kh4("meeting_id") UUID uuid, @s30 LiveTranscriptUploadUrlRequest liveTranscriptUploadUrlRequest, nv0<? super n55<MeetingUploadUrlResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/meetings/{meeting_id}/folder-suggestion")
    Object createMeetingFolderSuggestion(@kh4("meeting_id") UUID uuid, @s30 MeetingFolderSuggestionRequest meetingFolderSuggestionRequest, nv0<? super n55<MeetingFolderSuggestionResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/meetings/{meeting_id}/quick-summary")
    Object createMeetingQuickSummary(@kh4("meeting_id") UUID uuid, @s30 MeetingQuickSummaryRequest meetingQuickSummaryRequest, nv0<? super n55<MeetingQuickSummaryResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/meetings/{meeting_id}/upload-url")
    Object createMeetingUploadUrl(@kh4("meeting_id") UUID uuid, @s30 MeetingUploadUrlRequest meetingUploadUrlRequest, nv0<? super n55<MeetingUploadUrlResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/meetings/{meeting_id}/speaker-observations/upload-url")
    Object createSpeakerObservationsUploadUrl(@kh4("meeting_id") UUID uuid, @s30 SpeakerObservationsUploadUrlRequest speakerObservationsUploadUrlRequest, nv0<? super n55<MeetingUploadUrlResponse>> nv0Var);

    @yx0("api/v1/meetings/{meeting_id}")
    Object deleteMeeting(@kh4("meeting_id") UUID uuid, nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/meetings/{meeting_id}/status")
    Object getMeetingStatus(@kh4("meeting_id") UUID uuid, @qx4("client_status") RefineJobStatus refineJobStatus, @mb2("x-supports-history-lock") String str, nv0<? super n55<MeetingStatusResponse>> nv0Var);

    @t62("api/v1/meetings/weekly-quota")
    Object getNotetakerWeeklyQuota(nv0<? super n55<NotetakerWeeklyQuotaResponse>> nv0Var);

    @t62("api/v1/meetings/{meeting_id}/refined-transcript")
    Object getRefinedTranscriptDownloadUrl(@kh4("meeting_id") UUID uuid, @mb2("x-supports-history-lock") String str, nv0<? super n55<MeetingRefinedTranscriptUrlResponse>> nv0Var);

    @t62("api/v1/meetings/{meeting_id}/transcript-corrections")
    Object getTranscriptCorrections(@kh4("meeting_id") UUID uuid, @mb2("x-supports-history-lock") String str, nv0<? super n55<TranscriptCorrections>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/meetings/{meeting_id}/transcript-speakers")
    Object reassignMeetingTranscriptSpeakers(@kh4("meeting_id") UUID uuid, @s30 MeetingTranscriptSpeakerReassignmentRequest meetingTranscriptSpeakerReassignmentRequest, @mb2("x-supports-history-lock") String str, nv0<? super n55<MeetingTranscriptSpeakerReassignmentResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @mc4("api/v1/meetings/{meeting_id}/recording-state")
    Object reportRecordingState(@kh4("meeting_id") UUID uuid, @s30 MeetingRecordingStateRequest meetingRecordingStateRequest, nv0<? super n55<MeetingRecordingStateResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/meetings/{meeting_id}/transcript-speakers/split")
    Object splitMeetingTranscriptSpeaker(@kh4("meeting_id") UUID uuid, @s30 MeetingTranscriptSpeakerSplitRequest meetingTranscriptSpeakerSplitRequest, @mb2("x-supports-history-lock") String str, nv0<? super n55<MeetingTranscriptSpeakerSplitResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/meetings/sync")
    Object syncMeetings(@s30 MeetingSyncRequest meetingSyncRequest, @mb2("content-length") Integer num, nv0<? super n55<MeetingSyncResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @mc4("api/v1/meetings/{meeting_id}/transcript-corrections")
    Object updateTranscriptCorrection(@kh4("meeting_id") UUID uuid, @s30 UpdateTranscriptCorrectionRequest updateTranscriptCorrectionRequest, @mb2("x-supports-history-lock") String str, nv0<? super n55<TranscriptCorrections>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/MemoryApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.MemoryContextRequest;
import com.wispr.flow.openapi.models.MemoryContextResponse;
import com.wispr.flow.openapi.models.MemoryHealthResponse;
import com.wispr.flow.openapi.models.MemoryIngestRequest;
import com.wispr.flow.openapi.models.MemoryIngestResponse;
import com.wispr.flow.openapi.models.MemoryListResponse;
import com.wispr.flow.openapi.models.MemorySearchRequest;
import com.wispr.flow.openapi.models.MemorySearchResponse;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\bH§@¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00042\b\b\u0001\u0010\u0010\u001a\u00020\u000fH§@¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004H§@¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00042\b\b\u0001\u0010\u0018\u001a\u00020\u0017H§@¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001cÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/MemoryApi;", "", "Lcom/wispr/flow/openapi/models/MemoryIngestRequest;", "memoryIngestRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/MemoryIngestResponse;", "ingestMemory", "(Lcom/wispr/flow/openapi/models/MemoryIngestRequest;Lnv0;)Ljava/lang/Object;", "", "limitEpisodes", "maxFacts", "maxNodes", "Lcom/wispr/flow/openapi/models/MemoryListResponse;", "listMemory", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MemoryContextRequest;", "memoryContextRequest", "Lcom/wispr/flow/openapi/models/MemoryContextResponse;", "memoryContext", "(Lcom/wispr/flow/openapi/models/MemoryContextRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MemoryHealthResponse;", "memoryHealth", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MemorySearchRequest;", "memorySearchRequest", "Lcom/wispr/flow/openapi/models/MemorySearchResponse;", "searchMemory", "(Lcom/wispr/flow/openapi/models/MemorySearchRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface MemoryApi {
    static /* synthetic */ Object listMemory$default(MemoryApi memoryApi, Integer num, Integer num2, Integer num3, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: listMemory");
            return null;
        }
        if ((i & 1) != 0) {
            num = 100;
        }
        if ((i & 2) != 0) {
            num2 = 50;
        }
        if ((i & 4) != 0) {
            num3 = 50;
        }
        return memoryApi.listMemory(num, num2, num3, nv0Var);
    }

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/memory/ingest")
    Object ingestMemory(@s30 MemoryIngestRequest memoryIngestRequest, nv0<? super n55<MemoryIngestResponse>> nv0Var);

    @t62("api/v1/memory/list")
    Object listMemory(@qx4("limit_episodes") Integer num, @qx4("max_facts") Integer num2, @qx4("max_nodes") Integer num3, nv0<? super n55<MemoryListResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/memory/context")
    Object memoryContext(@s30 MemoryContextRequest memoryContextRequest, nv0<? super n55<MemoryContextResponse>> nv0Var);

    @t62("api/v1/memory/health")
    Object memoryHealth(nv0<? super n55<MemoryHealthResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/memory/search")
    Object searchMemory(@s30 MemorySearchRequest memorySearchRequest, nv0<? super n55<MemorySearchResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/NotesApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.NoteSyncRequest;
import com.wispr.flow.openapi.models.NoteSyncResponse;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/NotesApi;", "", "Lcom/wispr/flow/openapi/models/NoteSyncRequest;", "noteSyncRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/NoteSyncResponse;", "syncNotes", "(Lcom/wispr/flow/openapi/models/NoteSyncRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface NotesApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/notes/sync")
    Object syncNotes(@s30 NoteSyncRequest noteSyncRequest, nv0<? super n55<NoteSyncResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/NotetakerChatsApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.ListNotetakerChatMessagesResponse;
import com.wispr.flow.openapi.models.ListNotetakerChatsResponse;
import com.wispr.flow.openapi.models.NotetakerChatScope;
import com.wispr.flow.openapi.models.UploadNotetakerChatsRequest;
import com.wispr.flow.openapi.models.UploadNotetakerChatsResponse;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import p000.kh4;
import p000.lc4;
import p000.mb2;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007JP\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\bH§@¢\u0006\u0004\b\u000f\u0010\u0010JR\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00042\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\bH§@¢\u0006\u0004\b\u0015\u0010\u0016J,\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00042\b\b\u0001\u0010\u0018\u001a\u00020\u00172\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\bH§@¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001cÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/NotetakerChatsApi;", "", "Ljava/util/UUID;", "chatId", "Ln55;", "", "deleteNotetakerChat", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "", "cursor", "", "limit", "after", "xSupportsHistoryLock", "Lcom/wispr/flow/openapi/models/ListNotetakerChatMessagesResponse;", "listNotetakerChatMessages", "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/NotetakerChatScope;", "scope", "meetingId", "Lcom/wispr/flow/openapi/models/ListNotetakerChatsResponse;", "listNotetakerChats", "(Lcom/wispr/flow/openapi/models/NotetakerChatScope;Ljava/util/UUID;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UploadNotetakerChatsRequest;", "uploadNotetakerChatsRequest", "Lcom/wispr/flow/openapi/models/UploadNotetakerChatsResponse;", "uploadNotetakerChats", "(Lcom/wispr/flow/openapi/models/UploadNotetakerChatsRequest;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface NotetakerChatsApi {
    static /* synthetic */ Object listNotetakerChatMessages$default(NotetakerChatsApi notetakerChatsApi, UUID uuid, String str, Integer num, Integer num2, String str2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: listNotetakerChatMessages");
            return null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            num = 100;
        }
        if ((i & 8) != 0) {
            num2 = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        return notetakerChatsApi.listNotetakerChatMessages(uuid, str, num, num2, str2, nv0Var);
    }

    static /* synthetic */ Object listNotetakerChats$default(NotetakerChatsApi notetakerChatsApi, NotetakerChatScope notetakerChatScope, UUID uuid, String str, Integer num, String str2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: listNotetakerChats");
            return null;
        }
        if ((i & 1) != 0) {
            notetakerChatScope = null;
        }
        if ((i & 2) != 0) {
            uuid = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            num = 50;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        return notetakerChatsApi.listNotetakerChats(notetakerChatScope, uuid, str, num, str2, nv0Var);
    }

    static /* synthetic */ Object uploadNotetakerChats$default(NotetakerChatsApi notetakerChatsApi, UploadNotetakerChatsRequest uploadNotetakerChatsRequest, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: uploadNotetakerChats");
            return null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return notetakerChatsApi.uploadNotetakerChats(uploadNotetakerChatsRequest, str, nv0Var);
    }

    @yx0("api/v1/notetaker-chats/{chat_id}")
    Object deleteNotetakerChat(@kh4("chat_id") UUID uuid, nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/notetaker-chats/{chat_id}/messages")
    Object listNotetakerChatMessages(@kh4("chat_id") UUID uuid, @qx4("cursor") String str, @qx4("limit") Integer num, @qx4("after") Integer num2, @mb2("x-supports-history-lock") String str2, nv0<? super n55<ListNotetakerChatMessagesResponse>> nv0Var);

    @t62("api/v1/notetaker-chats")
    Object listNotetakerChats(@qx4("scope") NotetakerChatScope notetakerChatScope, @qx4("meeting_id") UUID uuid, @qx4("cursor") String str, @qx4("limit") Integer num, @mb2("x-supports-history-lock") String str2, nv0<? super n55<ListNotetakerChatsResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/notetaker-chats/upload")
    Object uploadNotetakerChats(@s30 UploadNotetakerChatsRequest uploadNotetakerChatsRequest, @mb2("x-supports-history-lock") String str, nv0<? super n55<UploadNotetakerChatsResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/NotificationApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.ArchiveNotificationRequest;
import com.wispr.flow.openapi.models.BulkAnnouncementCreateRequest;
import com.wispr.flow.openapi.models.InternalNotificationCreateRequest;
import com.wispr.flow.openapi.models.NotificationCreateRequest;
import com.wispr.flow.openapi.models.NotificationListResponse;
import com.wispr.flow.openapi.models.NotificationPlatformType;
import com.wispr.flow.openapi.models.NotificationResponse;
import com.wispr.flow.openapi.models.SendSMSRequest;
import java.util.UUID;
import kotlin.Metadata;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002H§@¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\b\b\u0001\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\b\b\u0001\u0010\u000e\u001a\u00020\rH§@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00022\b\b\u0001\u0010\u0012\u001a\u00020\u0011H§@¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\b\b\u0001\u0010\u0017\u001a\u00020\u0016H§@¢\u0006\u0004\b\u0018\u0010\u0019JR\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00022\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0003\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010 H§@¢\u0006\u0004\b$\u0010%J \u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\b\b\u0001\u0010'\u001a\u00020&H§@¢\u0006\u0004\b(\u0010)¨\u0006*À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/NotificationApi;", "", "Ln55;", "archiveAllNotifications", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ArchiveNotificationRequest;", "archiveNotificationRequest", "archiveNotification", "(Lcom/wispr/flow/openapi/models/ArchiveNotificationRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/BulkAnnouncementCreateRequest;", "bulkAnnouncementCreateRequest", "createAnnouncement", "(Lcom/wispr/flow/openapi/models/BulkAnnouncementCreateRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/InternalNotificationCreateRequest;", "internalNotificationCreateRequest", "createInternalNotification", "(Lcom/wispr/flow/openapi/models/InternalNotificationCreateRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/NotificationCreateRequest;", "notificationCreateRequest", "Lcom/wispr/flow/openapi/models/NotificationResponse;", "createNotification", "(Lcom/wispr/flow/openapi/models/NotificationCreateRequest;Lnv0;)Ljava/lang/Object;", "Ljava/util/UUID;", "notificationId", "deleteNotification", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "", "isArchived", "Lcom/wispr/flow/openapi/models/NotificationPlatformType;", "platform", "", "lastNotificationReadTime", "", "limit", "offset", "Lcom/wispr/flow/openapi/models/NotificationListResponse;", "getNotifications", "(Ljava/lang/Boolean;Lcom/wispr/flow/openapi/models/NotificationPlatformType;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SendSMSRequest;", "sendSMSRequest", "sendIosDownloadLink", "(Lcom/wispr/flow/openapi/models/SendSMSRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface NotificationApi {
    static /* synthetic */ Object getNotifications$default(NotificationApi notificationApi, Boolean bool, NotificationPlatformType notificationPlatformType, String str, Integer num, Integer num2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getNotifications");
            return null;
        }
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 2) != 0) {
            notificationPlatformType = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            num = 10;
        }
        if ((i & 16) != 0) {
            num2 = 0;
        }
        return notificationApi.getNotifications(bool, notificationPlatformType, str, num, num2, nv0Var);
    }

    @lc4("api/v1/notification/archive_all")
    Object archiveAllNotifications(nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/notification/archive")
    Object archiveNotification(@s30 ArchiveNotificationRequest archiveNotificationRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/notification/internal/announce")
    Object createAnnouncement(@s30 BulkAnnouncementCreateRequest bulkAnnouncementCreateRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/notification/internal/create")
    Object createInternalNotification(@s30 InternalNotificationCreateRequest internalNotificationCreateRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/notification/create")
    Object createNotification(@s30 NotificationCreateRequest notificationCreateRequest, nv0<? super n55<NotificationResponse>> nv0Var);

    @yx0("api/v1/notification/internal/{notification_id}")
    Object deleteNotification(@kh4("notification_id") UUID uuid, nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/notification")
    Object getNotifications(@qx4("is_archived") Boolean bool, @qx4("platform") NotificationPlatformType notificationPlatformType, @qx4("last_notification_read_time") String str, @qx4("limit") Integer num, @qx4("offset") Integer num2, nv0<? super n55<NotificationListResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/notification/send-ios")
    Object sendIosDownloadLink(@s30 SendSMSRequest sendSMSRequest, nv0<? super n55<Object>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/PaymentsApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.flow.openapi.models.CreateEnterpriseCheckoutRequest;
import com.wispr.flow.openapi.models.Currency;
import com.wispr.flow.openapi.models.CurrencyPricingResponse;
import com.wispr.flow.openapi.models.EUCountry;
import com.wispr.flow.openapi.models.PricingByIpResponse;
import com.wispr.flow.openapi.models.StripeProductOption;
import com.wispr.flow.openapi.models.SubscriptionWatchStartResponse;
import com.wispr.flow.openapi.models.SwitchEnterprisePlanRequest;
import com.wispr.flow.openapi.models.SwitchPlanRequest;
import com.wispr.flowapp.navigation.AppNavViewModel;
import io.customer.messaginginapp.gist.data.NetworkUtilities;
import java.util.UUID;
import kotlin.Metadata;
import p000.lc4;
import p000.mb2;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;
import p000.y13;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b\u0007\u0010\bJ8\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\n\u001a\u00020\t2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\fH§@¢\u0006\u0004\b\u000e\u0010\u000fJ¤\u0001\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\n\u001a\u00020\t2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0080\u0001\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u001e\u001a\u00020\u001d2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u001f2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b \u0010!J6\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\"\u001a\u00020\u00022\b\b\u0001\u0010#\u001a\u00020\u00022\n\b\u0003\u0010%\u001a\u0004\u0018\u00010$H§@¢\u0006\u0004\b&\u0010'J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b(\u0010\bJ\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b)\u0010\bJ\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b*\u0010\bJ \u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010+\u001a\u00020\u0002H§@¢\u0006\u0004\b,\u0010\u0006J\"\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\n\b\u0003\u0010-\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b.\u0010\u0006J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b/\u0010\bJ*\u00103\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u00100\u001a\u00020\u001f2\b\b\u0001\u00102\u001a\u000201H§@¢\u0006\u0004\b3\u00104J \u00106\u001a\b\u0012\u0004\u0012\u0002050\u00042\b\b\u0001\u0010\u000b\u001a\u00020\u001fH§@¢\u0006\u0004\b6\u00107J\"\u00109\u001a\b\u0012\u0004\u0012\u0002080\u00042\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b9\u0010\u0006J\u0016\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b:\u0010\bJ\u0016\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u0004H§@¢\u0006\u0004\b<\u0010\bJ \u0010>\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0001\u0010=\u001a\u00020\u0002H§@¢\u0006\u0004\b>\u0010\u0006J \u0010?\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b?\u0010\u0006J \u0010B\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010A\u001a\u00020@H§@¢\u0006\u0004\bB\u0010CJ \u0010F\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010E\u001a\u00020DH§@¢\u0006\u0004\bF\u0010GJ*\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010#\u001a\u00020\u00022\b\b\u0001\u0010E\u001a\u00020DH§@¢\u0006\u0004\bH\u0010IJ\u0016\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\bJ\u0010\b¨\u0006KÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/PaymentsApi;", "", "", NetworkUtilities.SSE_SESSION_ID_PARAM, "Ln55;", "cancel", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "cancelSubscription", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/StripeProductOption;", CustomerIoInteractor.TRAIT_PLAN, "currency", "Lcom/wispr/flow/openapi/models/EUCountry;", "country", "createBankTransferInvoice", "(Lcom/wispr/flow/openapi/models/StripeProductOption;Ljava/lang/String;Lcom/wispr/flow/openapi/models/EUCountry;Lnv0;)Ljava/lang/Object;", "", "customRedirect", "promoCode", "variant", "ga4ClientId", "platform", "fbp", "fbc", "utmSource", "utmMedium", "utmCampaign", "createCheckoutSession", "(Lcom/wispr/flow/openapi/models/StripeProductOption;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CreateEnterpriseCheckoutRequest;", "createEnterpriseCheckoutRequest", "Lcom/wispr/flow/openapi/models/Currency;", "createEnterpriseCheckoutSession", "(Lcom/wispr/flow/openapi/models/CreateEnterpriseCheckoutRequest;Lcom/wispr/flow/openapi/models/Currency;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "couponCode", CustomerIoInteractor.TRAIT_EMAIL, "", "expiresInDays", "createPromotionCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "customerPortal", "enterprisePortal", AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT, "countryCode", "getCurrencyByCountryCode", "deviceId", "getSubscriptionDetails", "metadataWebhookReceived", "targetCurrency", "Ljava/util/UUID;", "userId", "migrateSubscription", "(Lcom/wispr/flow/openapi/models/Currency;Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CurrencyPricingResponse;", "pricingByCurrency", "(Lcom/wispr/flow/openapi/models/Currency;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/PricingByIpResponse;", "pricingByIp", "revenuecatWebhookReceived", "Lcom/wispr/flow/openapi/models/SubscriptionWatchStartResponse;", "subscriptionWatchStart", "xBillingWatchToken", "subscriptionWatchStream", "success", "Lcom/wispr/flow/openapi/models/SwitchEnterprisePlanRequest;", "switchEnterprisePlanRequest", "switchEnterprisePlan", "(Lcom/wispr/flow/openapi/models/SwitchEnterprisePlanRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SwitchPlanRequest;", "switchPlanRequest", "switchPlan", "(Lcom/wispr/flow/openapi/models/SwitchPlanRequest;Lnv0;)Ljava/lang/Object;", "switchSupportPlan", "(Ljava/lang/String;Lcom/wispr/flow/openapi/models/SwitchPlanRequest;Lnv0;)Ljava/lang/Object;", "webhookReceived", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface PaymentsApi {
    static /* synthetic */ Object createBankTransferInvoice$default(PaymentsApi paymentsApi, StripeProductOption stripeProductOption, String str, EUCountry eUCountry, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: createBankTransferInvoice");
            return null;
        }
        if ((i & 2) != 0) {
            str = "usd";
        }
        if ((i & 4) != 0) {
            eUCountry = null;
        }
        return paymentsApi.createBankTransferInvoice(stripeProductOption, str, eUCountry, nv0Var);
    }

    static /* synthetic */ Object createCheckoutSession$default(PaymentsApi paymentsApi, StripeProductOption stripeProductOption, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, nv0 nv0Var, int i, Object obj) {
        if (obj == null) {
            return paymentsApi.createCheckoutSession(stripeProductOption, (i & 2) != 0 ? Boolean.FALSE : bool, (i & 4) != 0 ? null : str, (i & 8) != 0 ? "usd" : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & y13.f42929j) != 0 ? null : str7, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : str9, (i & 2048) != 0 ? null : str10, nv0Var);
        }
        ts3.m19572m("Super calls with default arguments not supported in this target, function: createCheckoutSession");
        return null;
    }

    static /* synthetic */ Object createEnterpriseCheckoutSession$default(PaymentsApi paymentsApi, CreateEnterpriseCheckoutRequest createEnterpriseCheckoutRequest, Currency currency, String str, String str2, String str3, String str4, String str5, String str6, String str7, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: createEnterpriseCheckoutSession");
            return null;
        }
        if ((i & 2) != 0) {
            currency = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            str4 = null;
        }
        if ((i & 64) != 0) {
            str5 = null;
        }
        if ((i & 128) != 0) {
            str6 = null;
        }
        if ((i & y13.f42929j) != 0) {
            str7 = null;
        }
        return paymentsApi.createEnterpriseCheckoutSession(createEnterpriseCheckoutRequest, currency, str, str2, str3, str4, str5, str6, str7, nv0Var);
    }

    static /* synthetic */ Object createPromotionCode$default(PaymentsApi paymentsApi, String str, String str2, Integer num, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: createPromotionCode");
            return null;
        }
        if ((i & 4) != 0) {
            num = 30;
        }
        return paymentsApi.createPromotionCode(str, str2, num, nv0Var);
    }

    static /* synthetic */ Object getSubscriptionDetails$default(PaymentsApi paymentsApi, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getSubscriptionDetails");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return paymentsApi.getSubscriptionDetails(str, nv0Var);
    }

    static /* synthetic */ Object pricingByIp$default(PaymentsApi paymentsApi, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: pricingByIp");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return paymentsApi.pricingByIp(str, nv0Var);
    }

    @t62("api/v1/payment/cancel")
    Object cancel(@qx4("session_id") String str, nv0<? super n55<Object>> nv0Var);

    @yx0("api/v1/payment/subscription")
    Object cancelSubscription(nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/payment/create-bank-transfer-invoice")
    Object createBankTransferInvoice(@qx4("plan") StripeProductOption stripeProductOption, @qx4("currency") String str, @qx4("country") EUCountry eUCountry, nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/payment/create-checkout-session")
    Object createCheckoutSession(@qx4("plan") StripeProductOption stripeProductOption, @qx4("custom_redirect") Boolean bool, @qx4("promo_code") String str, @qx4("currency") String str2, @qx4("variant") String str3, @qx4("ga4_client_id") String str4, @qx4("platform") String str5, @qx4("fbp") String str6, @qx4("fbc") String str7, @qx4("utm_source") String str8, @qx4("utm_medium") String str9, @qx4("utm_campaign") String str10, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/payment/create_enterprise_checkout_session")
    Object createEnterpriseCheckoutSession(@s30 CreateEnterpriseCheckoutRequest createEnterpriseCheckoutRequest, @qx4("currency") Currency currency, @qx4("ga4_client_id") String str, @qx4("platform") String str2, @qx4("fbp") String str3, @qx4("fbc") String str4, @qx4("utm_source") String str5, @qx4("utm_medium") String str6, @qx4("utm_campaign") String str7, nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/payment/create-promotion-code")
    Object createPromotionCode(@qx4("coupon_code") String str, @qx4("email") String str2, @qx4("expires_in_days") Integer num, nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/payment/customer-portal")
    Object customerPortal(nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/payment/enterprise-portal")
    Object enterprisePortal(nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/payment/error")
    Object error(nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/payment/currency/by-country-code")
    Object getCurrencyByCountryCode(@qx4("country_code") String str, nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/payment/subscription")
    Object getSubscriptionDetails(@qx4("device_id") String str, nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/payment/metadata-webhook")
    Object metadataWebhookReceived(nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/payment/migrate-subscription")
    Object migrateSubscription(@qx4("target_currency") Currency currency, @qx4("user_id") UUID uuid, nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/payment/pricing/by-currency")
    Object pricingByCurrency(@qx4("currency") Currency currency, nv0<? super n55<CurrencyPricingResponse>> nv0Var);

    @t62("api/v1/payment/pricing/by-ip")
    Object pricingByIp(@qx4("variant") String str, nv0<? super n55<PricingByIpResponse>> nv0Var);

    @lc4("api/v1/payment/revenuecat/webhook")
    Object revenuecatWebhookReceived(nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/payment/subscription-watch/start")
    Object subscriptionWatchStart(nv0<? super n55<SubscriptionWatchStartResponse>> nv0Var);

    @t62("api/v1/payment/subscription-watch/stream")
    Object subscriptionWatchStream(@mb2("X-Billing-Watch-Token") String str, nv0<? super n55<String>> nv0Var);

    @t62("api/v1/payment/success")
    Object success(@qx4("session_id") String str, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/payment/enterprise/switch-plan")
    Object switchEnterprisePlan(@s30 SwitchEnterprisePlanRequest switchEnterprisePlanRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/payment/switch-plan")
    Object switchPlan(@s30 SwitchPlanRequest switchPlanRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/payment/support/switch-plan")
    Object switchSupportPlan(@qx4("email") String str, @s30 SwitchPlanRequest switchPlanRequest, nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/payment/webhook")
    Object webhookReceived(nv0<? super n55<Object>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/PlatformApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.flow.openapi.models.C1812x3986509e;
import com.wispr.flow.openapi.models.CreateAPIKeyRequest;
import com.wispr.flow.openapi.models.CreateOrgRequest;
import com.wispr.flow.openapi.models.CreateUserInviteRequest;
import com.wispr.flow.openapi.models.UpdateAPIKeyRequest;
import com.wispr.flow.openapi.models.UpdateOrgRequest;
import com.wispr.flow.openapi.models.UpdateRoleRequest;
import java.util.UUID;
import kotlin.Metadata;
import p000.kc4;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J*\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u000e\u001a\u00020\rH§@¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0011\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0012\u0010\u0013J*\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0015\u001a\u00020\u0014H§@¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u001a\u0010\u0019J \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u001b\u0010\u0019J \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u001c\u0010\u0019J \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u001d\u0010\u0019J \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u001e\u0010\u0019J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H§@¢\u0006\u0004\b\u001f\u0010 J \u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b!\u0010\u0019J*\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010#\u001a\u00020\"H§@¢\u0006\u0004\b$\u0010%J*\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0015\u001a\u00020\u0014H§@¢\u0006\u0004\b&\u0010\u0017J6\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0011\u001a\u00020\u00022\n\b\u0003\u0010(\u001a\u0004\u0018\u00010'H§@¢\u0006\u0004\b)\u0010*J*\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010,\u001a\u00020+H§@¢\u0006\u0004\b-\u0010.J4\u00101\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u00100\u001a\u00020/H§@¢\u0006\u0004\b1\u00102¨\u00063À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/PlatformApi;", "", "Ljava/util/UUID;", "organizationId", "Lcom/wispr/flow/openapi/models/CreateAPIKeyRequest;", "createAPIKeyRequest", "Ln55;", "createApiKey", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/CreateAPIKeyRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CreateOrgRequest;", "createOrgRequest", "createOrganization", "(Lcom/wispr/flow/openapi/models/CreateOrgRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CreateUserInviteRequest;", "createUserInviteRequest", "createUserInvitation", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/CreateUserInviteRequest;Lnv0;)Ljava/lang/Object;", "apiKeyId", "deleteApiKey", "(Ljava/util/UUID;Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "", CustomerIoInteractor.TRAIT_EMAIL, "deleteUserInvitation", "(Ljava/util/UUID;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "getActiveInvoice", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "getCredits", "getOrganization", "getUsage", "getUserInvitations", "listApiKeys", "listOrganizations", "(Lnv0;)Ljava/lang/Object;", "listUsers", "Lcom/wispr/flow/openapi/models/BodyPlaygroundApiV1PlatformOrganizationsOrganizationIdPlaygroundPost;", "bodyPlaygroundApiV1PlatformOrganizationsOrganizationIdPlaygroundPost", "playground", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/BodyPlaygroundApiV1PlatformOrganizationsOrganizationIdPlaygroundPost;Lnv0;)Ljava/lang/Object;", "removeUser", "Lcom/wispr/flow/openapi/models/UpdateAPIKeyRequest;", "updateAPIKeyRequest", "updateApiKey", "(Ljava/util/UUID;Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdateAPIKeyRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateOrgRequest;", "updateOrgRequest", "updateOrganization", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdateOrgRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateRoleRequest;", "updateRoleRequest", "updateUserRole", "(Ljava/util/UUID;Ljava/lang/String;Lcom/wispr/flow/openapi/models/UpdateRoleRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface PlatformApi {
    static /* synthetic */ Object updateApiKey$default(PlatformApi platformApi, UUID uuid, UUID uuid2, UpdateAPIKeyRequest updateAPIKeyRequest, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: updateApiKey");
            return null;
        }
        if ((i & 4) != 0) {
            updateAPIKeyRequest = null;
        }
        return platformApi.updateApiKey(uuid, uuid2, updateAPIKeyRequest, nv0Var);
    }

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/platform/organizations/{organization_id}/api_keys")
    Object createApiKey(@kh4("organization_id") UUID uuid, @s30 CreateAPIKeyRequest createAPIKeyRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/platform/organizations")
    Object createOrganization(@s30 CreateOrgRequest createOrgRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/platform/organizations/{organization_id}/invitations")
    Object createUserInvitation(@kh4("organization_id") UUID uuid, @s30 CreateUserInviteRequest createUserInviteRequest, nv0<? super n55<Object>> nv0Var);

    @yx0("api/v1/platform/organizations/{organization_id}/api_keys/{api_key_id}")
    Object deleteApiKey(@kh4("organization_id") UUID uuid, @kh4("api_key_id") UUID uuid2, nv0<? super n55<Object>> nv0Var);

    @yx0("api/v1/platform/organizations/{organization_id}/invitations/{email}")
    Object deleteUserInvitation(@kh4("organization_id") UUID uuid, @kh4("email") String str, nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/platform/organizations/{organization_id}/billing/invoice/current")
    Object getActiveInvoice(@kh4("organization_id") UUID uuid, nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/platform/organizations/{organization_id}/billing/credits")
    Object getCredits(@kh4("organization_id") UUID uuid, nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/platform/organizations/{organization_id}")
    Object getOrganization(@kh4("organization_id") UUID uuid, nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/platform/organizations/{organization_id}/billing/usage")
    Object getUsage(@kh4("organization_id") UUID uuid, nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/platform/organizations/{organization_id}/invitations")
    Object getUserInvitations(@kh4("organization_id") UUID uuid, nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/platform/organizations/{organization_id}/api_keys")
    Object listApiKeys(@kh4("organization_id") UUID uuid, nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/platform/organizations")
    Object listOrganizations(nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/platform/organizations/{organization_id}/users")
    Object listUsers(@kh4("organization_id") UUID uuid, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/platform/organizations/{organization_id}/playground")
    Object playground(@kh4("organization_id") UUID uuid, @s30 C1812x3986509e c1812x3986509e, nv0<? super n55<Object>> nv0Var);

    @yx0("api/v1/platform/organizations/{organization_id}/users/{email}")
    Object removeUser(@kh4("organization_id") UUID uuid, @kh4("email") String str, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/platform/organizations/{organization_id}/api_keys/{api_key_id}")
    Object updateApiKey(@kh4("organization_id") UUID uuid, @kh4("api_key_id") UUID uuid2, @s30 UpdateAPIKeyRequest updateAPIKeyRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/platform/organizations/{organization_id}")
    Object updateOrganization(@kh4("organization_id") UUID uuid, @s30 UpdateOrgRequest updateOrgRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/platform/organizations/{organization_id}/users/{email}")
    Object updateUserRole(@kh4("organization_id") UUID uuid, @kh4("email") String str, @s30 UpdateRoleRequest updateRoleRequest, nv0<? super n55<Object>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/PolishApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.UploadPolishRequest;
import com.wispr.flow.openapi.models.UploadPolishResponse;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/PolishApi;", "", "Lcom/wispr/flow/openapi/models/UploadPolishRequest;", "uploadPolishRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/UploadPolishResponse;", "uploadPolish", "(Lcom/wispr/flow/openapi/models/UploadPolishRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface PolishApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/polish/upload")
    Object uploadPolish(@s30 UploadPolishRequest uploadPolishRequest, nv0<? super n55<UploadPolishResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/PrereadFeedbackAdminApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.PrereadFeedbackDetail;
import com.wispr.flow.openapi.models.PrereadFeedbackList;
import com.wispr.flow.openapi.models.PrereadFeedbackRatingStats;
import com.wispr.flow.openapi.models.PrereadFeedbackStats;
import java.time.OffsetDateTime;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.kh4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.t62;
import p000.ts3;
import p000.yu2;

@Metadata(m14735d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001:\f+,-./0123456J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007Jf\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0013H§@¢\u0006\u0004\b\u0016\u0010\u0017Jf\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u001a2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u001b2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u001c2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0004\b\u001f\u0010 Jv\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00042\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010!2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\"2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010#2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010%\u001a\u0004\u0018\u00010$2\n\b\u0003\u0010'\u001a\u0004\u0018\u00010&2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0013H§@¢\u0006\u0004\b)\u0010*¨\u00067À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi;", "", "Ljava/util/UUID;", "feedbackId", "Ln55;", "Lcom/wispr/flow/openapi/models/PrereadFeedbackDetail;", "getPrereadFeedbackDetail", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "Ljava/time/OffsetDateTime;", "since", "until", "Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$SourceGetPrereadFeedbackRatingStats;", "source", "Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$RatingGetPrereadFeedbackRatingStats;", "rating", "Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$ModelGetPrereadFeedbackRatingStats;", "model", "Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$BucketGetPrereadFeedbackRatingStats;", "bucket", "", "matchedOnly", "Lcom/wispr/flow/openapi/models/PrereadFeedbackRatingStats;", "getPrereadFeedbackRatingStats", "(Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$SourceGetPrereadFeedbackRatingStats;Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$RatingGetPrereadFeedbackRatingStats;Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$ModelGetPrereadFeedbackRatingStats;Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$BucketGetPrereadFeedbackRatingStats;Ljava/lang/Boolean;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$ScopeGetPrereadFeedbackStats;", "scope", "Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$SourceGetPrereadFeedbackStats;", "Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$RatingGetPrereadFeedbackStats;", "Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$ModelGetPrereadFeedbackStats;", "Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$BucketGetPrereadFeedbackStats;", "Lcom/wispr/flow/openapi/models/PrereadFeedbackStats;", "getPrereadFeedbackStats", "(Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$ScopeGetPrereadFeedbackStats;Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$SourceGetPrereadFeedbackStats;Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$RatingGetPrereadFeedbackStats;Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$ModelGetPrereadFeedbackStats;Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$BucketGetPrereadFeedbackStats;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$SourceListPrereadFeedback;", "Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$RatingListPrereadFeedback;", "Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$ModelListPrereadFeedback;", "", "cursor", "", "limit", "Lcom/wispr/flow/openapi/models/PrereadFeedbackList;", "listPrereadFeedback", "(Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$SourceListPrereadFeedback;Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$RatingListPrereadFeedback;Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$ModelListPrereadFeedback;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Lnv0;)Ljava/lang/Object;", "SourceGetPrereadFeedbackRatingStats", "RatingGetPrereadFeedbackRatingStats", "ModelGetPrereadFeedbackRatingStats", "BucketGetPrereadFeedbackRatingStats", "ScopeGetPrereadFeedbackStats", "SourceGetPrereadFeedbackStats", "RatingGetPrereadFeedbackStats", "ModelGetPrereadFeedbackStats", "BucketGetPrereadFeedbackStats", "SourceListPrereadFeedback", "RatingListPrereadFeedback", "ModelListPrereadFeedback", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface PrereadFeedbackAdminApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$BucketGetPrereadFeedbackRatingStats;", "", "Day", "Week", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class BucketGetPrereadFeedbackRatingStats {

        @yu2(name = "day")
        public static final BucketGetPrereadFeedbackRatingStats Day;

        @yu2(name = "week")
        public static final BucketGetPrereadFeedbackRatingStats Week;

        /* renamed from: e */
        public static final /* synthetic */ BucketGetPrereadFeedbackRatingStats[] f13240e;

        /* renamed from: d */
        public final String f13241d;

        static {
            BucketGetPrereadFeedbackRatingStats bucketGetPrereadFeedbackRatingStats = new BucketGetPrereadFeedbackRatingStats("Day", 0, "day");
            Day = bucketGetPrereadFeedbackRatingStats;
            BucketGetPrereadFeedbackRatingStats bucketGetPrereadFeedbackRatingStats2 = new BucketGetPrereadFeedbackRatingStats("Week", 1, "week");
            Week = bucketGetPrereadFeedbackRatingStats2;
            BucketGetPrereadFeedbackRatingStats[] bucketGetPrereadFeedbackRatingStatsArr = {bucketGetPrereadFeedbackRatingStats, bucketGetPrereadFeedbackRatingStats2};
            f13240e = bucketGetPrereadFeedbackRatingStatsArr;
            AbstractC3261a.m14855a(bucketGetPrereadFeedbackRatingStatsArr);
        }

        public BucketGetPrereadFeedbackRatingStats(String str, int i, String str2) {
            this.f13241d = str2;
        }

        public static BucketGetPrereadFeedbackRatingStats valueOf(String str) {
            return (BucketGetPrereadFeedbackRatingStats) Enum.valueOf(BucketGetPrereadFeedbackRatingStats.class, str);
        }

        public static BucketGetPrereadFeedbackRatingStats[] values() {
            return (BucketGetPrereadFeedbackRatingStats[]) f13240e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13241d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$BucketGetPrereadFeedbackStats;", "", "Day", "Week", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class BucketGetPrereadFeedbackStats {

        @yu2(name = "day")
        public static final BucketGetPrereadFeedbackStats Day;

        @yu2(name = "week")
        public static final BucketGetPrereadFeedbackStats Week;

        /* renamed from: e */
        public static final /* synthetic */ BucketGetPrereadFeedbackStats[] f13242e;

        /* renamed from: d */
        public final String f13243d;

        static {
            BucketGetPrereadFeedbackStats bucketGetPrereadFeedbackStats = new BucketGetPrereadFeedbackStats("Day", 0, "day");
            Day = bucketGetPrereadFeedbackStats;
            BucketGetPrereadFeedbackStats bucketGetPrereadFeedbackStats2 = new BucketGetPrereadFeedbackStats("Week", 1, "week");
            Week = bucketGetPrereadFeedbackStats2;
            BucketGetPrereadFeedbackStats[] bucketGetPrereadFeedbackStatsArr = {bucketGetPrereadFeedbackStats, bucketGetPrereadFeedbackStats2};
            f13242e = bucketGetPrereadFeedbackStatsArr;
            AbstractC3261a.m14855a(bucketGetPrereadFeedbackStatsArr);
        }

        public BucketGetPrereadFeedbackStats(String str, int i, String str2) {
            this.f13243d = str2;
        }

        public static BucketGetPrereadFeedbackStats valueOf(String str) {
            return (BucketGetPrereadFeedbackStats) Enum.valueOf(BucketGetPrereadFeedbackStats.class, str);
        }

        public static BucketGetPrereadFeedbackStats[] values() {
            return (BucketGetPrereadFeedbackStats[]) f13242e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13243d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$ModelGetPrereadFeedbackRatingStats;", "", "Luna", "Claude", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ModelGetPrereadFeedbackRatingStats {

        @yu2(name = "claude")
        public static final ModelGetPrereadFeedbackRatingStats Claude;

        @yu2(name = "luna")
        public static final ModelGetPrereadFeedbackRatingStats Luna;

        /* renamed from: e */
        public static final /* synthetic */ ModelGetPrereadFeedbackRatingStats[] f13244e;

        /* renamed from: d */
        public final String f13245d;

        static {
            ModelGetPrereadFeedbackRatingStats modelGetPrereadFeedbackRatingStats = new ModelGetPrereadFeedbackRatingStats("Luna", 0, "luna");
            Luna = modelGetPrereadFeedbackRatingStats;
            ModelGetPrereadFeedbackRatingStats modelGetPrereadFeedbackRatingStats2 = new ModelGetPrereadFeedbackRatingStats("Claude", 1, "claude");
            Claude = modelGetPrereadFeedbackRatingStats2;
            ModelGetPrereadFeedbackRatingStats[] modelGetPrereadFeedbackRatingStatsArr = {modelGetPrereadFeedbackRatingStats, modelGetPrereadFeedbackRatingStats2};
            f13244e = modelGetPrereadFeedbackRatingStatsArr;
            AbstractC3261a.m14855a(modelGetPrereadFeedbackRatingStatsArr);
        }

        public ModelGetPrereadFeedbackRatingStats(String str, int i, String str2) {
            this.f13245d = str2;
        }

        public static ModelGetPrereadFeedbackRatingStats valueOf(String str) {
            return (ModelGetPrereadFeedbackRatingStats) Enum.valueOf(ModelGetPrereadFeedbackRatingStats.class, str);
        }

        public static ModelGetPrereadFeedbackRatingStats[] values() {
            return (ModelGetPrereadFeedbackRatingStats[]) f13244e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13245d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$ModelGetPrereadFeedbackStats;", "", "Luna", "Claude", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ModelGetPrereadFeedbackStats {

        @yu2(name = "claude")
        public static final ModelGetPrereadFeedbackStats Claude;

        @yu2(name = "luna")
        public static final ModelGetPrereadFeedbackStats Luna;

        /* renamed from: e */
        public static final /* synthetic */ ModelGetPrereadFeedbackStats[] f13246e;

        /* renamed from: d */
        public final String f13247d;

        static {
            ModelGetPrereadFeedbackStats modelGetPrereadFeedbackStats = new ModelGetPrereadFeedbackStats("Luna", 0, "luna");
            Luna = modelGetPrereadFeedbackStats;
            ModelGetPrereadFeedbackStats modelGetPrereadFeedbackStats2 = new ModelGetPrereadFeedbackStats("Claude", 1, "claude");
            Claude = modelGetPrereadFeedbackStats2;
            ModelGetPrereadFeedbackStats[] modelGetPrereadFeedbackStatsArr = {modelGetPrereadFeedbackStats, modelGetPrereadFeedbackStats2};
            f13246e = modelGetPrereadFeedbackStatsArr;
            AbstractC3261a.m14855a(modelGetPrereadFeedbackStatsArr);
        }

        public ModelGetPrereadFeedbackStats(String str, int i, String str2) {
            this.f13247d = str2;
        }

        public static ModelGetPrereadFeedbackStats valueOf(String str) {
            return (ModelGetPrereadFeedbackStats) Enum.valueOf(ModelGetPrereadFeedbackStats.class, str);
        }

        public static ModelGetPrereadFeedbackStats[] values() {
            return (ModelGetPrereadFeedbackStats[]) f13246e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13247d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$ModelListPrereadFeedback;", "", "Luna", "Claude", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ModelListPrereadFeedback {

        @yu2(name = "claude")
        public static final ModelListPrereadFeedback Claude;

        @yu2(name = "luna")
        public static final ModelListPrereadFeedback Luna;

        /* renamed from: e */
        public static final /* synthetic */ ModelListPrereadFeedback[] f13248e;

        /* renamed from: d */
        public final String f13249d;

        static {
            ModelListPrereadFeedback modelListPrereadFeedback = new ModelListPrereadFeedback("Luna", 0, "luna");
            Luna = modelListPrereadFeedback;
            ModelListPrereadFeedback modelListPrereadFeedback2 = new ModelListPrereadFeedback("Claude", 1, "claude");
            Claude = modelListPrereadFeedback2;
            ModelListPrereadFeedback[] modelListPrereadFeedbackArr = {modelListPrereadFeedback, modelListPrereadFeedback2};
            f13248e = modelListPrereadFeedbackArr;
            AbstractC3261a.m14855a(modelListPrereadFeedbackArr);
        }

        public ModelListPrereadFeedback(String str, int i, String str2) {
            this.f13249d = str2;
        }

        public static ModelListPrereadFeedback valueOf(String str) {
            return (ModelListPrereadFeedback) Enum.valueOf(ModelListPrereadFeedback.class, str);
        }

        public static ModelListPrereadFeedback[] values() {
            return (ModelListPrereadFeedback[]) f13248e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13249d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$RatingGetPrereadFeedbackRatingStats;", "", "Up", "Down", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class RatingGetPrereadFeedbackRatingStats {

        @yu2(name = "down")
        public static final RatingGetPrereadFeedbackRatingStats Down;

        /* renamed from: Up */
        @yu2(name = "up")
        public static final RatingGetPrereadFeedbackRatingStats f13250Up;

        /* renamed from: e */
        public static final /* synthetic */ RatingGetPrereadFeedbackRatingStats[] f13251e;

        /* renamed from: d */
        public final String f13252d;

        static {
            RatingGetPrereadFeedbackRatingStats ratingGetPrereadFeedbackRatingStats = new RatingGetPrereadFeedbackRatingStats("Up", 0, "up");
            f13250Up = ratingGetPrereadFeedbackRatingStats;
            RatingGetPrereadFeedbackRatingStats ratingGetPrereadFeedbackRatingStats2 = new RatingGetPrereadFeedbackRatingStats("Down", 1, "down");
            Down = ratingGetPrereadFeedbackRatingStats2;
            RatingGetPrereadFeedbackRatingStats[] ratingGetPrereadFeedbackRatingStatsArr = {ratingGetPrereadFeedbackRatingStats, ratingGetPrereadFeedbackRatingStats2};
            f13251e = ratingGetPrereadFeedbackRatingStatsArr;
            AbstractC3261a.m14855a(ratingGetPrereadFeedbackRatingStatsArr);
        }

        public RatingGetPrereadFeedbackRatingStats(String str, int i, String str2) {
            this.f13252d = str2;
        }

        public static RatingGetPrereadFeedbackRatingStats valueOf(String str) {
            return (RatingGetPrereadFeedbackRatingStats) Enum.valueOf(RatingGetPrereadFeedbackRatingStats.class, str);
        }

        public static RatingGetPrereadFeedbackRatingStats[] values() {
            return (RatingGetPrereadFeedbackRatingStats[]) f13251e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13252d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$RatingGetPrereadFeedbackStats;", "", "Up", "Down", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class RatingGetPrereadFeedbackStats {

        @yu2(name = "down")
        public static final RatingGetPrereadFeedbackStats Down;

        /* renamed from: Up */
        @yu2(name = "up")
        public static final RatingGetPrereadFeedbackStats f13253Up;

        /* renamed from: e */
        public static final /* synthetic */ RatingGetPrereadFeedbackStats[] f13254e;

        /* renamed from: d */
        public final String f13255d;

        static {
            RatingGetPrereadFeedbackStats ratingGetPrereadFeedbackStats = new RatingGetPrereadFeedbackStats("Up", 0, "up");
            f13253Up = ratingGetPrereadFeedbackStats;
            RatingGetPrereadFeedbackStats ratingGetPrereadFeedbackStats2 = new RatingGetPrereadFeedbackStats("Down", 1, "down");
            Down = ratingGetPrereadFeedbackStats2;
            RatingGetPrereadFeedbackStats[] ratingGetPrereadFeedbackStatsArr = {ratingGetPrereadFeedbackStats, ratingGetPrereadFeedbackStats2};
            f13254e = ratingGetPrereadFeedbackStatsArr;
            AbstractC3261a.m14855a(ratingGetPrereadFeedbackStatsArr);
        }

        public RatingGetPrereadFeedbackStats(String str, int i, String str2) {
            this.f13255d = str2;
        }

        public static RatingGetPrereadFeedbackStats valueOf(String str) {
            return (RatingGetPrereadFeedbackStats) Enum.valueOf(RatingGetPrereadFeedbackStats.class, str);
        }

        public static RatingGetPrereadFeedbackStats[] values() {
            return (RatingGetPrereadFeedbackStats[]) f13254e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13255d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$RatingListPrereadFeedback;", "", "Up", "Down", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class RatingListPrereadFeedback {

        @yu2(name = "down")
        public static final RatingListPrereadFeedback Down;

        /* renamed from: Up */
        @yu2(name = "up")
        public static final RatingListPrereadFeedback f13256Up;

        /* renamed from: e */
        public static final /* synthetic */ RatingListPrereadFeedback[] f13257e;

        /* renamed from: d */
        public final String f13258d;

        static {
            RatingListPrereadFeedback ratingListPrereadFeedback = new RatingListPrereadFeedback("Up", 0, "up");
            f13256Up = ratingListPrereadFeedback;
            RatingListPrereadFeedback ratingListPrereadFeedback2 = new RatingListPrereadFeedback("Down", 1, "down");
            Down = ratingListPrereadFeedback2;
            RatingListPrereadFeedback[] ratingListPrereadFeedbackArr = {ratingListPrereadFeedback, ratingListPrereadFeedback2};
            f13257e = ratingListPrereadFeedbackArr;
            AbstractC3261a.m14855a(ratingListPrereadFeedbackArr);
        }

        public RatingListPrereadFeedback(String str, int i, String str2) {
            this.f13258d = str2;
        }

        public static RatingListPrereadFeedback valueOf(String str) {
            return (RatingListPrereadFeedback) Enum.valueOf(RatingListPrereadFeedback.class, str);
        }

        public static RatingListPrereadFeedback[] values() {
            return (RatingListPrereadFeedback[]) f13257e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13258d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$ScopeGetPrereadFeedbackStats;", "", "All", "Reported", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ScopeGetPrereadFeedbackStats {

        @yu2(name = "all")
        public static final ScopeGetPrereadFeedbackStats All;

        @yu2(name = "reported")
        public static final ScopeGetPrereadFeedbackStats Reported;

        /* renamed from: e */
        public static final /* synthetic */ ScopeGetPrereadFeedbackStats[] f13259e;

        /* renamed from: d */
        public final String f13260d;

        static {
            ScopeGetPrereadFeedbackStats scopeGetPrereadFeedbackStats = new ScopeGetPrereadFeedbackStats("All", 0, "all");
            All = scopeGetPrereadFeedbackStats;
            ScopeGetPrereadFeedbackStats scopeGetPrereadFeedbackStats2 = new ScopeGetPrereadFeedbackStats("Reported", 1, "reported");
            Reported = scopeGetPrereadFeedbackStats2;
            ScopeGetPrereadFeedbackStats[] scopeGetPrereadFeedbackStatsArr = {scopeGetPrereadFeedbackStats, scopeGetPrereadFeedbackStats2};
            f13259e = scopeGetPrereadFeedbackStatsArr;
            AbstractC3261a.m14855a(scopeGetPrereadFeedbackStatsArr);
        }

        public ScopeGetPrereadFeedbackStats(String str, int i, String str2) {
            this.f13260d = str2;
        }

        public static ScopeGetPrereadFeedbackStats valueOf(String str) {
            return (ScopeGetPrereadFeedbackStats) Enum.valueOf(ScopeGetPrereadFeedbackStats.class, str);
        }

        public static ScopeGetPrereadFeedbackStats[] values() {
            return (ScopeGetPrereadFeedbackStats[]) f13259e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13260d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$SourceGetPrereadFeedbackRatingStats;", "", "Internal", "External", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class SourceGetPrereadFeedbackRatingStats {

        @yu2(name = "external")
        public static final SourceGetPrereadFeedbackRatingStats External;

        @yu2(name = "internal")
        public static final SourceGetPrereadFeedbackRatingStats Internal;

        /* renamed from: e */
        public static final /* synthetic */ SourceGetPrereadFeedbackRatingStats[] f13261e;

        /* renamed from: d */
        public final String f13262d;

        static {
            SourceGetPrereadFeedbackRatingStats sourceGetPrereadFeedbackRatingStats = new SourceGetPrereadFeedbackRatingStats("Internal", 0, "internal");
            Internal = sourceGetPrereadFeedbackRatingStats;
            SourceGetPrereadFeedbackRatingStats sourceGetPrereadFeedbackRatingStats2 = new SourceGetPrereadFeedbackRatingStats("External", 1, "external");
            External = sourceGetPrereadFeedbackRatingStats2;
            SourceGetPrereadFeedbackRatingStats[] sourceGetPrereadFeedbackRatingStatsArr = {sourceGetPrereadFeedbackRatingStats, sourceGetPrereadFeedbackRatingStats2};
            f13261e = sourceGetPrereadFeedbackRatingStatsArr;
            AbstractC3261a.m14855a(sourceGetPrereadFeedbackRatingStatsArr);
        }

        public SourceGetPrereadFeedbackRatingStats(String str, int i, String str2) {
            this.f13262d = str2;
        }

        public static SourceGetPrereadFeedbackRatingStats valueOf(String str) {
            return (SourceGetPrereadFeedbackRatingStats) Enum.valueOf(SourceGetPrereadFeedbackRatingStats.class, str);
        }

        public static SourceGetPrereadFeedbackRatingStats[] values() {
            return (SourceGetPrereadFeedbackRatingStats[]) f13261e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13262d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$SourceGetPrereadFeedbackStats;", "", "Internal", "External", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class SourceGetPrereadFeedbackStats {

        @yu2(name = "external")
        public static final SourceGetPrereadFeedbackStats External;

        @yu2(name = "internal")
        public static final SourceGetPrereadFeedbackStats Internal;

        /* renamed from: e */
        public static final /* synthetic */ SourceGetPrereadFeedbackStats[] f13263e;

        /* renamed from: d */
        public final String f13264d;

        static {
            SourceGetPrereadFeedbackStats sourceGetPrereadFeedbackStats = new SourceGetPrereadFeedbackStats("Internal", 0, "internal");
            Internal = sourceGetPrereadFeedbackStats;
            SourceGetPrereadFeedbackStats sourceGetPrereadFeedbackStats2 = new SourceGetPrereadFeedbackStats("External", 1, "external");
            External = sourceGetPrereadFeedbackStats2;
            SourceGetPrereadFeedbackStats[] sourceGetPrereadFeedbackStatsArr = {sourceGetPrereadFeedbackStats, sourceGetPrereadFeedbackStats2};
            f13263e = sourceGetPrereadFeedbackStatsArr;
            AbstractC3261a.m14855a(sourceGetPrereadFeedbackStatsArr);
        }

        public SourceGetPrereadFeedbackStats(String str, int i, String str2) {
            this.f13264d = str2;
        }

        public static SourceGetPrereadFeedbackStats valueOf(String str) {
            return (SourceGetPrereadFeedbackStats) Enum.valueOf(SourceGetPrereadFeedbackStats.class, str);
        }

        public static SourceGetPrereadFeedbackStats[] values() {
            return (SourceGetPrereadFeedbackStats[]) f13263e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13264d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/PrereadFeedbackAdminApi$SourceListPrereadFeedback;", "", "Internal", "External", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class SourceListPrereadFeedback {

        @yu2(name = "external")
        public static final SourceListPrereadFeedback External;

        @yu2(name = "internal")
        public static final SourceListPrereadFeedback Internal;

        /* renamed from: e */
        public static final /* synthetic */ SourceListPrereadFeedback[] f13265e;

        /* renamed from: d */
        public final String f13266d;

        static {
            SourceListPrereadFeedback sourceListPrereadFeedback = new SourceListPrereadFeedback("Internal", 0, "internal");
            Internal = sourceListPrereadFeedback;
            SourceListPrereadFeedback sourceListPrereadFeedback2 = new SourceListPrereadFeedback("External", 1, "external");
            External = sourceListPrereadFeedback2;
            SourceListPrereadFeedback[] sourceListPrereadFeedbackArr = {sourceListPrereadFeedback, sourceListPrereadFeedback2};
            f13265e = sourceListPrereadFeedbackArr;
            AbstractC3261a.m14855a(sourceListPrereadFeedbackArr);
        }

        public SourceListPrereadFeedback(String str, int i, String str2) {
            this.f13266d = str2;
        }

        public static SourceListPrereadFeedback valueOf(String str) {
            return (SourceListPrereadFeedback) Enum.valueOf(SourceListPrereadFeedback.class, str);
        }

        public static SourceListPrereadFeedback[] values() {
            return (SourceListPrereadFeedback[]) f13265e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13266d.toString();
        }
    }

    static /* synthetic */ Object getPrereadFeedbackRatingStats$default(PrereadFeedbackAdminApi prereadFeedbackAdminApi, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2, SourceGetPrereadFeedbackRatingStats sourceGetPrereadFeedbackRatingStats, RatingGetPrereadFeedbackRatingStats ratingGetPrereadFeedbackRatingStats, ModelGetPrereadFeedbackRatingStats modelGetPrereadFeedbackRatingStats, BucketGetPrereadFeedbackRatingStats bucketGetPrereadFeedbackRatingStats, Boolean bool, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getPrereadFeedbackRatingStats");
            return null;
        }
        if ((i & 4) != 0) {
            sourceGetPrereadFeedbackRatingStats = null;
        }
        if ((i & 8) != 0) {
            ratingGetPrereadFeedbackRatingStats = null;
        }
        if ((i & 16) != 0) {
            modelGetPrereadFeedbackRatingStats = null;
        }
        if ((i & 32) != 0) {
            bucketGetPrereadFeedbackRatingStats = BucketGetPrereadFeedbackRatingStats.Day;
        }
        if ((i & 64) != 0) {
            bool = Boolean.FALSE;
        }
        return prereadFeedbackAdminApi.getPrereadFeedbackRatingStats(offsetDateTime, offsetDateTime2, sourceGetPrereadFeedbackRatingStats, ratingGetPrereadFeedbackRatingStats, modelGetPrereadFeedbackRatingStats, bucketGetPrereadFeedbackRatingStats, bool, nv0Var);
    }

    static /* synthetic */ Object getPrereadFeedbackStats$default(PrereadFeedbackAdminApi prereadFeedbackAdminApi, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2, ScopeGetPrereadFeedbackStats scopeGetPrereadFeedbackStats, SourceGetPrereadFeedbackStats sourceGetPrereadFeedbackStats, RatingGetPrereadFeedbackStats ratingGetPrereadFeedbackStats, ModelGetPrereadFeedbackStats modelGetPrereadFeedbackStats, BucketGetPrereadFeedbackStats bucketGetPrereadFeedbackStats, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getPrereadFeedbackStats");
            return null;
        }
        if ((i & 4) != 0) {
            scopeGetPrereadFeedbackStats = ScopeGetPrereadFeedbackStats.All;
        }
        return prereadFeedbackAdminApi.getPrereadFeedbackStats(offsetDateTime, offsetDateTime2, scopeGetPrereadFeedbackStats, (i & 8) != 0 ? null : sourceGetPrereadFeedbackStats, (i & 16) != 0 ? null : ratingGetPrereadFeedbackStats, (i & 32) != 0 ? null : modelGetPrereadFeedbackStats, (i & 64) != 0 ? BucketGetPrereadFeedbackStats.Day : bucketGetPrereadFeedbackStats, nv0Var);
    }

    static /* synthetic */ Object listPrereadFeedback$default(PrereadFeedbackAdminApi prereadFeedbackAdminApi, SourceListPrereadFeedback sourceListPrereadFeedback, RatingListPrereadFeedback ratingListPrereadFeedback, ModelListPrereadFeedback modelListPrereadFeedback, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2, String str, Integer num, Boolean bool, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: listPrereadFeedback");
            return null;
        }
        if ((i & 1) != 0) {
            sourceListPrereadFeedback = null;
        }
        if ((i & 2) != 0) {
            ratingListPrereadFeedback = null;
        }
        if ((i & 4) != 0) {
            modelListPrereadFeedback = null;
        }
        if ((i & 8) != 0) {
            offsetDateTime = null;
        }
        if ((i & 16) != 0) {
            offsetDateTime2 = null;
        }
        if ((i & 32) != 0) {
            str = null;
        }
        if ((i & 64) != 0) {
            num = 50;
        }
        if ((i & 128) != 0) {
            bool = Boolean.FALSE;
        }
        return prereadFeedbackAdminApi.listPrereadFeedback(sourceListPrereadFeedback, ratingListPrereadFeedback, modelListPrereadFeedback, offsetDateTime, offsetDateTime2, str, num, bool, nv0Var);
    }

    @t62("api/v1/internal/preread-feedback/{feedback_id}")
    Object getPrereadFeedbackDetail(@kh4("feedback_id") UUID uuid, nv0<? super n55<PrereadFeedbackDetail>> nv0Var);

    @t62("api/v1/internal/preread-feedback/rating-stats")
    Object getPrereadFeedbackRatingStats(@qx4("since") OffsetDateTime offsetDateTime, @qx4("until") OffsetDateTime offsetDateTime2, @qx4("source") SourceGetPrereadFeedbackRatingStats sourceGetPrereadFeedbackRatingStats, @qx4("rating") RatingGetPrereadFeedbackRatingStats ratingGetPrereadFeedbackRatingStats, @qx4("model") ModelGetPrereadFeedbackRatingStats modelGetPrereadFeedbackRatingStats, @qx4("bucket") BucketGetPrereadFeedbackRatingStats bucketGetPrereadFeedbackRatingStats, @qx4("matched_only") Boolean bool, nv0<? super n55<PrereadFeedbackRatingStats>> nv0Var);

    @t62("api/v1/internal/preread-feedback/stats")
    Object getPrereadFeedbackStats(@qx4("since") OffsetDateTime offsetDateTime, @qx4("until") OffsetDateTime offsetDateTime2, @qx4("scope") ScopeGetPrereadFeedbackStats scopeGetPrereadFeedbackStats, @qx4("source") SourceGetPrereadFeedbackStats sourceGetPrereadFeedbackStats, @qx4("rating") RatingGetPrereadFeedbackStats ratingGetPrereadFeedbackStats, @qx4("model") ModelGetPrereadFeedbackStats modelGetPrereadFeedbackStats, @qx4("bucket") BucketGetPrereadFeedbackStats bucketGetPrereadFeedbackStats, nv0<? super n55<PrereadFeedbackStats>> nv0Var);

    @t62("api/v1/internal/preread-feedback")
    Object listPrereadFeedback(@qx4("source") SourceListPrereadFeedback sourceListPrereadFeedback, @qx4("rating") RatingListPrereadFeedback ratingListPrereadFeedback, @qx4("model") ModelListPrereadFeedback modelListPrereadFeedback, @qx4("since") OffsetDateTime offsetDateTime, @qx4("until") OffsetDateTime offsetDateTime2, @qx4("cursor") String str, @qx4("limit") Integer num, @qx4("matched_only") Boolean bool, nv0<? super n55<PrereadFeedbackList>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/PromotionsApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.AndroidWaitlistRankResponse;
import com.wispr.flow.openapi.models.ApplyPromoCodeRequest;
import com.wispr.flow.openapi.models.BoostActionResponse;
import com.wispr.flow.openapi.models.CampaignPromoDetails;
import com.wispr.flow.openapi.models.PhoneNumberSubmitRequest;
import kotlin.Metadata;
import p000.gh4;
import p000.jx3;
import p000.lc4;
import p000.lx3;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H§@¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0004\b\u000b\u0010\nJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u0011H§@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010\u0016\u001a\u00020\u0015H§@¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/PromotionsApi;", "", "Lcom/wispr/flow/openapi/models/ApplyPromoCodeRequest;", "applyPromoCodeRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/CampaignPromoDetails;", "applyPromoCode", "(Lcom/wispr/flow/openapi/models/ApplyPromoCodeRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/AndroidWaitlistRankResponse;", "getAndroidWaitlistRank", "(Lnv0;)Ljava/lang/Object;", "getPendingPromo", "Lcom/wispr/flow/openapi/models/PhoneNumberSubmitRequest;", "phoneNumberSubmitRequest", "Lcom/wispr/flow/openapi/models/BoostActionResponse;", "submitPhoneNumber", "(Lcom/wispr/flow/openapi/models/PhoneNumberSubmitRequest;Lnv0;)Ljava/lang/Object;", "", "code", "validatePromoCode", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Llx3;", "screenshot", "verifySocialShare", "(Llx3;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface PromotionsApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/promos/campaign/apply")
    Object applyPromoCode(@s30 ApplyPromoCodeRequest applyPromoCodeRequest, nv0<? super n55<CampaignPromoDetails>> nv0Var);

    @t62("api/v1/promos/android_waitlist_rank")
    Object getAndroidWaitlistRank(nv0<? super n55<AndroidWaitlistRankResponse>> nv0Var);

    @t62("api/v1/promos/campaign/pending")
    Object getPendingPromo(nv0<? super n55<CampaignPromoDetails>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/promos/android_waitlist/phone_number")
    Object submitPhoneNumber(@s30 PhoneNumberSubmitRequest phoneNumberSubmitRequest, nv0<? super n55<BoostActionResponse>> nv0Var);

    @t62("api/v1/promos/campaign/validate")
    Object validatePromoCode(@qx4("code") String str, nv0<? super n55<CampaignPromoDetails>> nv0Var);

    @jx3
    @lc4("api/v1/promos/android_waitlist/verify_social_share")
    Object verifySocialShare(@gh4 lx3 lx3Var, nv0<? super n55<BoostActionResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/ReferralApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.ApplyReferralCodeRequest;
import com.wispr.flow.openapi.models.DirectDownloadLinkRequest;
import com.wispr.flow.openapi.models.ReferEmailsRequest;
import com.wispr.flow.openapi.models.ReferralCodeResponse;
import com.wispr.flow.openapi.models.ReferralInfoResponse;
import com.wispr.flow.openapi.models.SelfReferRequest;
import com.wispr.flow.openapi.models.StudentChallengeLeaderboardResponse;
import kotlin.Metadata;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.n81;
import p000.nv0;
import p000.s30;
import p000.t62;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\b\b\u0001\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0004H§@¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004H§@¢\u0006\u0004\b\u0010\u0010\u000eJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H§@¢\u0006\u0004\b\u0011\u0010\u000eJ \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H§@¢\u0006\u0004\b\u0016\u0010\u000eJ \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0018\u001a\u00020\u0017H§@¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u001c\u001a\u00020\u001bH§@¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001fÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/ReferralApi;", "", "Lcom/wispr/flow/openapi/models/ApplyReferralCodeRequest;", "applyReferralCodeRequest", "Ln55;", "applyReferralCode", "(Lcom/wispr/flow/openapi/models/ApplyReferralCodeRequest;Lnv0;)Ljava/lang/Object;", "", "userId", "Lcom/wispr/flow/openapi/models/ReferralCodeResponse;", "getReferralCode", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ReferralInfoResponse;", "getReferralsInfo", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/StudentChallengeLeaderboardResponse;", "getStudentChallengeLeaderboard", "getTotalCredits", "Lcom/wispr/flow/openapi/models/ReferEmailsRequest;", "referEmailsRequest", "referEmails", "(Lcom/wispr/flow/openapi/models/ReferEmailsRequest;Lnv0;)Ljava/lang/Object;", "regenerateReferralCode", "Lcom/wispr/flow/openapi/models/DirectDownloadLinkRequest;", "directDownloadLinkRequest", "sendDownloadLink", "(Lcom/wispr/flow/openapi/models/DirectDownloadLinkRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SelfReferRequest;", "selfReferRequest", "sendGenericDownloadEmail", "(Lcom/wispr/flow/openapi/models/SelfReferRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface ReferralApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/referral/apply")
    Object applyReferralCode(@s30 ApplyReferralCodeRequest applyReferralCodeRequest, nv0<? super n55<Object>> nv0Var);

    @n81
    @t62("api/v1/referral/{user_id}")
    Object getReferralCode(@kh4("user_id") String str, nv0<? super n55<ReferralCodeResponse>> nv0Var);

    @t62("api/v1/referral/")
    Object getReferralsInfo(nv0<? super n55<ReferralInfoResponse>> nv0Var);

    @t62("api/v1/referral/student-challenge/leaderboard")
    Object getStudentChallengeLeaderboard(nv0<? super n55<StudentChallengeLeaderboardResponse>> nv0Var);

    @t62("api/v1/referral/credits")
    Object getTotalCredits(nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/referral/refer")
    Object referEmails(@s30 ReferEmailsRequest referEmailsRequest, nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/referral/regenerate")
    Object regenerateReferralCode(nv0<? super n55<ReferralCodeResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/referral/download-link")
    Object sendDownloadLink(@s30 DirectDownloadLinkRequest directDownloadLinkRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/referral/self-refer")
    Object sendGenericDownloadEmail(@s30 SelfReferRequest selfReferRequest, nv0<? super n55<Object>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/RoomsApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.RoomResponse;
import com.wispr.flow.openapi.models.RoomUpdateRequest;
import java.util.UUID;
import kotlin.Metadata;
import p000.kc4;
import p000.kh4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/RoomsApi;", "", "Ljava/util/UUID;", "roomId", "Lcom/wispr/flow/openapi/models/RoomUpdateRequest;", "roomUpdateRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/RoomResponse;", "updateRoom", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/RoomUpdateRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface RoomsApi {
    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/rooms/{room_id}")
    Object updateRoom(@kh4("room_id") UUID uuid, @s30 RoomUpdateRequest roomUpdateRequest, nv0<? super n55<RoomResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/SMSApi.java =====
package com.wispr.flow.openapi.apis;

import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.t62;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002H§@¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/SMSApi;", "", "Ln55;", "checkUserHasSmsEvents", "(Lnv0;)Ljava/lang/Object;", "handleIncomingSms", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface SMSApi {
    @t62("api/v1/sms/user-sms")
    Object checkUserHasSmsEvents(nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/sms/handle-incoming-sms")
    Object handleIncomingSms(nv0<? super n55<Object>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/SandboxUserApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.CreateSandboxUserRequest;
import com.wispr.flow.openapi.models.CreateSandboxUserResponse;
import com.wispr.flow.openapi.models.GdprRequestAcceptedResponse;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.xb2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H§@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/SandboxUserApi;", "", "Lcom/wispr/flow/openapi/models/CreateSandboxUserRequest;", "createSandboxUserRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/CreateSandboxUserResponse;", "createAndSigninSandboxUser", "(Lcom/wispr/flow/openapi/models/CreateSandboxUserRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/GdprRequestAcceptedResponse;", "destroySandboxUser", "(Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface SandboxUserApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/sandbox-user/create-and-signin")
    Object createAndSigninSandboxUser(@s30 CreateSandboxUserRequest createSandboxUserRequest, nv0<? super n55<CreateSandboxUserResponse>> nv0Var);

    @yx0("api/v1/sandbox-user/destroy")
    Object destroySandboxUser(nv0<? super n55<GdprRequestAcceptedResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/SkillsApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.CreateSkillRequest;
import com.wispr.flow.openapi.models.ListSkillsResponse;
import com.wispr.flow.openapi.models.ShareSkillRequest;
import com.wispr.flow.openapi.models.Skill;
import com.wispr.flow.openapi.models.UpdateSkillRequest;
import kotlin.Metadata;
import kotlin.Unit;
import p000.kc4;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.t62;
import p000.xb2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004H§@¢\u0006\u0004\b\u000e\u0010\u000fJ*\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0011\u001a\u00020\u0010H§@¢\u0006\u0004\b\u0012\u0010\u0013J*\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0015\u001a\u00020\u0014H§@¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/SkillsApi;", "", "Lcom/wispr/flow/openapi/models/CreateSkillRequest;", "createSkillRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/Skill;", "createSkill", "(Lcom/wispr/flow/openapi/models/CreateSkillRequest;Lnv0;)Ljava/lang/Object;", "", "skillId", "", "deleteSkill", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ListSkillsResponse;", "listSkills", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ShareSkillRequest;", "shareSkillRequest", "shareSkill", "(Ljava/lang/String;Lcom/wispr/flow/openapi/models/ShareSkillRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateSkillRequest;", "updateSkillRequest", "updateSkill", "(Ljava/lang/String;Lcom/wispr/flow/openapi/models/UpdateSkillRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface SkillsApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/skills")
    Object createSkill(@s30 CreateSkillRequest createSkillRequest, nv0<? super n55<Skill>> nv0Var);

    @yx0("api/v1/skills/{skill_id}")
    Object deleteSkill(@kh4("skill_id") String str, nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/skills")
    Object listSkills(nv0<? super n55<ListSkillsResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/skills/{skill_id}/share")
    Object shareSkill(@kh4("skill_id") String str, @s30 ShareSkillRequest shareSkillRequest, nv0<? super n55<Skill>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/skills/{skill_id}")
    Object updateSkill(@kh4("skill_id") String str, @s30 UpdateSkillRequest updateSkillRequest, nv0<? super n55<Skill>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/SummaryQualityAdminApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.SummaryQualityStats;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.t62;
import p000.ts3;
import p000.yu2;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u000eJN\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000fÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/SummaryQualityAdminApi;", "", "Ljava/time/OffsetDateTime;", "since", "until", "Lcom/wispr/flow/openapi/apis/SummaryQualityAdminApi$BucketGetSummaryQualityStats;", "bucket", "", "promptVersion", "summaryModel", "Ln55;", "Lcom/wispr/flow/openapi/models/SummaryQualityStats;", "getSummaryQualityStats", "(Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lcom/wispr/flow/openapi/apis/SummaryQualityAdminApi$BucketGetSummaryQualityStats;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "BucketGetSummaryQualityStats", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface SummaryQualityAdminApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/SummaryQualityAdminApi$BucketGetSummaryQualityStats;", "", "Day", "Week", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class BucketGetSummaryQualityStats {

        @yu2(name = "day")
        public static final BucketGetSummaryQualityStats Day;

        @yu2(name = "week")
        public static final BucketGetSummaryQualityStats Week;

        /* renamed from: e */
        public static final /* synthetic */ BucketGetSummaryQualityStats[] f13267e;

        /* renamed from: d */
        public final String f13268d;

        static {
            BucketGetSummaryQualityStats bucketGetSummaryQualityStats = new BucketGetSummaryQualityStats("Day", 0, "day");
            Day = bucketGetSummaryQualityStats;
            BucketGetSummaryQualityStats bucketGetSummaryQualityStats2 = new BucketGetSummaryQualityStats("Week", 1, "week");
            Week = bucketGetSummaryQualityStats2;
            BucketGetSummaryQualityStats[] bucketGetSummaryQualityStatsArr = {bucketGetSummaryQualityStats, bucketGetSummaryQualityStats2};
            f13267e = bucketGetSummaryQualityStatsArr;
            AbstractC3261a.m14855a(bucketGetSummaryQualityStatsArr);
        }

        public BucketGetSummaryQualityStats(String str, int i, String str2) {
            this.f13268d = str2;
        }

        public static BucketGetSummaryQualityStats valueOf(String str) {
            return (BucketGetSummaryQualityStats) Enum.valueOf(BucketGetSummaryQualityStats.class, str);
        }

        public static BucketGetSummaryQualityStats[] values() {
            return (BucketGetSummaryQualityStats[]) f13267e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13268d.toString();
        }
    }

    static /* synthetic */ Object getSummaryQualityStats$default(SummaryQualityAdminApi summaryQualityAdminApi, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2, BucketGetSummaryQualityStats bucketGetSummaryQualityStats, String str, String str2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getSummaryQualityStats");
            return null;
        }
        if ((i & 4) != 0) {
            bucketGetSummaryQualityStats = BucketGetSummaryQualityStats.Day;
        }
        return summaryQualityAdminApi.getSummaryQualityStats(offsetDateTime, offsetDateTime2, bucketGetSummaryQualityStats, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, nv0Var);
    }

    @t62("api/v1/internal/summary-quality/stats")
    Object getSummaryQualityStats(@qx4("since") OffsetDateTime offsetDateTime, @qx4("until") OffsetDateTime offsetDateTime2, @qx4("bucket") BucketGetSummaryQualityStats bucketGetSummaryQualityStats, @qx4("promptVersion") String str, @qx4("summaryModel") String str2, nv0<? super n55<SummaryQualityStats>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/SupportApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.flow.openapi.models.CancelSubscriptionRequest;
import com.wispr.flow.openapi.models.DataCategory;
import com.wispr.flow.openapi.models.ErasureStartRequest;
import com.wispr.flow.openapi.models.ErasureStartResponse;
import com.wispr.flow.openapi.models.ErasureStatusResponse;
import com.wispr.flow.openapi.models.GdprRequestAcceptedResponse;
import com.wispr.flow.openapi.models.GdprRequestLookupByEmailRequest;
import com.wispr.flow.openapi.models.GdprRequestRetryRequest;
import com.wispr.flow.openapi.models.GdprRequestStartRequest;
import com.wispr.flow.openapi.models.GdprRequestStatusResponse;
import com.wispr.flow.openapi.models.ImageType;
import com.wispr.flow.openapi.models.InstructFeedbackRequest;
import com.wispr.flow.openapi.models.NPSFeedbackRequest;
import com.wispr.flow.openapi.models.NPSScoreRequest;
import com.wispr.flow.openapi.models.PreLoginFeedbackRequest;
import com.wispr.flow.openapi.models.PylonAccountUpdateRequest;
import com.wispr.flow.openapi.models.PylonEnterpriseRefreshRequest;
import com.wispr.flow.openapi.models.PylonEnterpriseRefreshResponse;
import com.wispr.flow.openapi.models.SelfErasureStartRequest;
import com.wispr.flow.openapi.models.SrcCommonConstantsPlatform;
import com.wispr.flow.openapi.models.SupportFeedbackRequest;
import com.wispr.flow.openapi.models.SyncMobileSubscriptionRequest;
import com.wispr.flow.openapi.models.SyncSubscriptionRequest;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.gh4;
import p000.jx3;
import p000.kh4;
import p000.lc4;
import p000.lx3;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;
import p000.yu2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0001tJ,\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\u0007\u0010\bJP\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\n\u001a\u00020\t2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000fH§@¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006H§@¢\u0006\u0004\b\u0014\u0010\u0015JZ\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0016\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\t2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000fH§@¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u001a\u001a\u00020\u0019H§@¢\u0006\u0004\b\u001b\u0010\u001cJ \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00062\b\b\u0001\u0010\u001d\u001a\u00020\u0002H§@¢\u0006\u0004\b\u001f\u0010 J \u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00062\b\b\u0001\u0010\u001d\u001a\u00020\u0002H§@¢\u0006\u0004\b!\u0010 J(\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u00062\u0010\b\u0003\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"H§@¢\u0006\u0004\b&\u0010'J@\u0010*\u001a\b\u0012\u0004\u0012\u00020%0\u00062\n\b\u0003\u0010(\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\t2\u0010\b\u0003\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"H§@¢\u0006\u0004\b*\u0010+J \u0010.\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00062\b\b\u0001\u0010-\u001a\u00020,H§@¢\u0006\u0004\b.\u0010/J \u00102\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u00101\u001a\u000200H§@¢\u0006\u0004\b2\u00103J*\u00106\u001a\b\u0012\u0004\u0012\u00020\u00130\u00062\b\b\u0001\u0010\u001d\u001a\u00020\u00022\b\b\u0001\u00105\u001a\u000204H§@¢\u0006\u0004\b6\u00107Jt\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\n\b\u0003\u00108\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u00109\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010:\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010;\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010<\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010=\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010?\u001a\u0004\u0018\u00010>H§@¢\u0006\u0004\b@\u0010AJ \u0010D\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010C\u001a\u00020BH§@¢\u0006\u0004\bD\u0010EJ \u0010I\u001a\b\u0012\u0004\u0012\u00020H0\u00062\b\b\u0001\u0010G\u001a\u00020FH§@¢\u0006\u0004\bI\u0010JJ \u0010M\u001a\b\u0012\u0004\u0012\u00020H0\u00062\b\b\u0001\u0010L\u001a\u00020KH§@¢\u0006\u0004\bM\u0010NJ \u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010P\u001a\u00020OH§@¢\u0006\u0004\bQ\u0010RJ \u0010U\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010T\u001a\u00020SH§@¢\u0006\u0004\bU\u0010VJ \u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010X\u001a\u00020WH§@¢\u0006\u0004\bY\u0010ZJ,\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00130\u00062\b\b\u0001\u0010)\u001a\u00020\t2\n\b\u0003\u0010\\\u001a\u0004\u0018\u00010[H§@¢\u0006\u0004\b]\u0010^J \u0010a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010`\u001a\u00020_H§@¢\u0006\u0004\ba\u0010bJ \u0010e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010d\u001a\u00020cH§@¢\u0006\u0004\be\u0010fJ:\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010h\u001a\u0004\u0018\u00010g2\n\b\u0003\u0010j\u001a\u0004\u0018\u00010iH§@¢\u0006\u0004\bk\u0010lJ \u0010p\u001a\b\u0012\u0004\u0012\u00020o0\u00062\b\b\u0001\u0010n\u001a\u00020mH§@¢\u0006\u0004\bp\u0010qJ \u0010r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0001\u0010)\u001a\u00020\tH§@¢\u0006\u0004\br\u0010s¨\u0006uÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/SupportApi;", "", "Ljava/util/UUID;", "enterpriseId", "Lcom/wispr/flow/openapi/apis/SupportApi$TypeOfSyncAttioSync;", "typeOfSync", "Ln55;", "attioSync", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/apis/SupportApi$TypeOfSyncAttioSync;Lnv0;)Ljava/lang/Object;", "", CustomerIOPushNotificationHandler.BODY_KEY, "Llx3;", "attachments", "subject", "comment", "Lcom/wispr/flow/openapi/models/SrcCommonConstantsPlatform;", "platform", "createPylonFeedback", "(Ljava/lang/String;Llx3;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/flow/openapi/models/SrcCommonConstantsPlatform;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/GdprRequestAcceptedResponse;", "deleteUser", "(Lnv0;)Ljava/lang/Object;", "to", "frontappFeedback", "(Ljava/lang/String;Ljava/lang/String;Llx3;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/flow/openapi/models/SrcCommonConstantsPlatform;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SupportFeedbackRequest;", "supportFeedbackRequest", "frontappFeedbackWithImage", "(Lcom/wispr/flow/openapi/models/SupportFeedbackRequest;Lnv0;)Ljava/lang/Object;", "requestId", "Lcom/wispr/flow/openapi/models/GdprRequestStatusResponse;", "getAccountDeletionStatus", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "getOwnAccountDeletionStatus", "", "Lcom/wispr/flow/openapi/models/DataCategory;", "categories", "Lcom/wispr/flow/openapi/models/ErasureStatusResponse;", "getOwnUsageDataErasureStatus", "(Ljava/util/List;Lnv0;)Ljava/lang/Object;", "userId", CustomerIoInteractor.TRAIT_EMAIL, "getUsageDataErasureStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/GdprRequestLookupByEmailRequest;", "gdprRequestLookupByEmailRequest", "lookupAccountDeletion", "(Lcom/wispr/flow/openapi/models/GdprRequestLookupByEmailRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/PreLoginFeedbackRequest;", "preLoginFeedbackRequest", "preLoginFeedback", "(Lcom/wispr/flow/openapi/models/PreLoginFeedbackRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/GdprRequestRetryRequest;", "gdprRequestRetryRequest", "retryAccountDeletion", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/GdprRequestRetryRequest;Lnv0;)Ljava/lang/Object;", "audio", "asrText", "formattedText", "feedback", "logs", "imageData", "Lcom/wispr/flow/openapi/models/ImageType;", "imageType", "sendFeedbackSlack", "(Lcom/wispr/flow/openapi/models/SrcCommonConstantsPlatform;Llx3;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/flow/openapi/models/ImageType;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/InstructFeedbackRequest;", "instructFeedbackRequest", "sendInstructFeedback", "(Lcom/wispr/flow/openapi/models/InstructFeedbackRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SelfErasureStartRequest;", "selfErasureStartRequest", "Lcom/wispr/flow/openapi/models/ErasureStartResponse;", "startOwnUsageDataErasure", "(Lcom/wispr/flow/openapi/models/SelfErasureStartRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ErasureStartRequest;", "erasureStartRequest", "startUsageDataErasure", "(Lcom/wispr/flow/openapi/models/ErasureStartRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/NPSFeedbackRequest;", "npSFeedbackRequest", "submitNpsFeedback", "(Lcom/wispr/flow/openapi/models/NPSFeedbackRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/NPSScoreRequest;", "npSScoreRequest", "submitNpsScore", "(Lcom/wispr/flow/openapi/models/NPSScoreRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CancelSubscriptionRequest;", "cancelSubscriptionRequest", "supportCancelSubscription", "(Lcom/wispr/flow/openapi/models/CancelSubscriptionRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/GdprRequestStartRequest;", "gdprRequestStartRequest", "supportDeleteUser", "(Ljava/lang/String;Lcom/wispr/flow/openapi/models/GdprRequestStartRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SyncMobileSubscriptionRequest;", "syncMobileSubscriptionRequest", "syncIndividualMobileSubscription", "(Lcom/wispr/flow/openapi/models/SyncMobileSubscriptionRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SyncSubscriptionRequest;", "syncSubscriptionRequest", "syncIndividualStripeSubscription", "(Lcom/wispr/flow/openapi/models/SyncSubscriptionRequest;Lnv0;)Ljava/lang/Object;", "", "reenableIfDisabled", "Lcom/wispr/flow/openapi/models/PylonAccountUpdateRequest;", "pylonAccountUpdateRequest", "updatePylonAccount", "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/wispr/flow/openapi/models/PylonAccountUpdateRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/PylonEnterpriseRefreshRequest;", "pylonEnterpriseRefreshRequest", "Lcom/wispr/flow/openapi/models/PylonEnterpriseRefreshResponse;", "updatePylonEnterpriseAccount", "(Lcom/wispr/flow/openapi/models/PylonEnterpriseRefreshRequest;Lnv0;)Ljava/lang/Object;", "validateUser", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "TypeOfSyncAttioSync", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface SupportApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/SupportApi$TypeOfSyncAttioSync;", "", "Workspace", "Users", "Invoices", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class TypeOfSyncAttioSync {

        @yu2(name = "invoices")
        public static final TypeOfSyncAttioSync Invoices;

        @yu2(name = "users")
        public static final TypeOfSyncAttioSync Users;

        @yu2(name = "workspace")
        public static final TypeOfSyncAttioSync Workspace;

        /* renamed from: e */
        public static final /* synthetic */ TypeOfSyncAttioSync[] f13269e;

        /* renamed from: d */
        public final String f13270d;

        static {
            TypeOfSyncAttioSync typeOfSyncAttioSync = new TypeOfSyncAttioSync("Workspace", 0, "workspace");
            Workspace = typeOfSyncAttioSync;
            TypeOfSyncAttioSync typeOfSyncAttioSync2 = new TypeOfSyncAttioSync("Users", 1, "users");
            Users = typeOfSyncAttioSync2;
            TypeOfSyncAttioSync typeOfSyncAttioSync3 = new TypeOfSyncAttioSync("Invoices", 2, "invoices");
            Invoices = typeOfSyncAttioSync3;
            TypeOfSyncAttioSync[] typeOfSyncAttioSyncArr = {typeOfSyncAttioSync, typeOfSyncAttioSync2, typeOfSyncAttioSync3};
            f13269e = typeOfSyncAttioSyncArr;
            AbstractC3261a.m14855a(typeOfSyncAttioSyncArr);
        }

        public TypeOfSyncAttioSync(String str, int i, String str2) {
            this.f13270d = str2;
        }

        public static TypeOfSyncAttioSync valueOf(String str) {
            return (TypeOfSyncAttioSync) Enum.valueOf(TypeOfSyncAttioSync.class, str);
        }

        public static TypeOfSyncAttioSync[] values() {
            return (TypeOfSyncAttioSync[]) f13269e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13270d.toString();
        }
    }

    static /* synthetic */ Object attioSync$default(SupportApi supportApi, UUID uuid, TypeOfSyncAttioSync typeOfSyncAttioSync, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: attioSync");
            return null;
        }
        if ((i & 2) != 0) {
            typeOfSyncAttioSync = TypeOfSyncAttioSync.Workspace;
        }
        return supportApi.attioSync(uuid, typeOfSyncAttioSync, nv0Var);
    }

    static /* synthetic */ Object createPylonFeedback$default(SupportApi supportApi, String str, lx3 lx3Var, String str2, String str3, SrcCommonConstantsPlatform srcCommonConstantsPlatform, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: createPylonFeedback");
            return null;
        }
        if ((i & 2) != 0) {
            lx3Var = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            srcCommonConstantsPlatform = null;
        }
        return supportApi.createPylonFeedback(str, lx3Var, str2, str3, srcCommonConstantsPlatform, nv0Var);
    }

    static /* synthetic */ Object frontappFeedback$default(SupportApi supportApi, String str, String str2, lx3 lx3Var, String str3, String str4, SrcCommonConstantsPlatform srcCommonConstantsPlatform, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: frontappFeedback");
            return null;
        }
        if ((i & 4) != 0) {
            lx3Var = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            srcCommonConstantsPlatform = null;
        }
        return supportApi.frontappFeedback(str, str2, lx3Var, str3, str4, srcCommonConstantsPlatform, nv0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getOwnUsageDataErasureStatus$default(SupportApi supportApi, List list, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getOwnUsageDataErasureStatus");
            return null;
        }
        if ((i & 1) != 0) {
            list = null;
        }
        return supportApi.getOwnUsageDataErasureStatus(list, nv0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getUsageDataErasureStatus$default(SupportApi supportApi, String str, String str2, List list, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getUsageDataErasureStatus");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            list = null;
        }
        return supportApi.getUsageDataErasureStatus(str, str2, list, nv0Var);
    }

    static /* synthetic */ Object sendFeedbackSlack$default(SupportApi supportApi, SrcCommonConstantsPlatform srcCommonConstantsPlatform, lx3 lx3Var, String str, String str2, String str3, String str4, String str5, ImageType imageType, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: sendFeedbackSlack");
            return null;
        }
        if ((i & 2) != 0) {
            lx3Var = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            str4 = null;
        }
        if ((i & 64) != 0) {
            str5 = null;
        }
        if ((i & 128) != 0) {
            imageType = null;
        }
        return supportApi.sendFeedbackSlack(srcCommonConstantsPlatform, lx3Var, str, str2, str3, str4, str5, imageType, nv0Var);
    }

    static /* synthetic */ Object supportDeleteUser$default(SupportApi supportApi, String str, GdprRequestStartRequest gdprRequestStartRequest, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: supportDeleteUser");
            return null;
        }
        if ((i & 2) != 0) {
            gdprRequestStartRequest = null;
        }
        return supportApi.supportDeleteUser(str, gdprRequestStartRequest, nv0Var);
    }

    static /* synthetic */ Object updatePylonAccount$default(SupportApi supportApi, String str, Boolean bool, PylonAccountUpdateRequest pylonAccountUpdateRequest, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: updatePylonAccount");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            bool = Boolean.TRUE;
        }
        if ((i & 4) != 0) {
            pylonAccountUpdateRequest = null;
        }
        return supportApi.updatePylonAccount(str, bool, pylonAccountUpdateRequest, nv0Var);
    }

    @lc4("api/v1/support/attio-sync")
    Object attioSync(@qx4("enterprise_id") UUID uuid, @qx4("type_of_sync") TypeOfSyncAttioSync typeOfSyncAttioSync, nv0<? super n55<Object>> nv0Var);

    @jx3
    @lc4("api/v1/support/pylon-feedback")
    Object createPylonFeedback(@gh4("body") String str, @gh4 lx3 lx3Var, @gh4("subject") String str2, @gh4("comment") String str3, @gh4("platform") SrcCommonConstantsPlatform srcCommonConstantsPlatform, nv0<? super n55<Object>> nv0Var);

    @yx0("api/v1/support/users")
    Object deleteUser(nv0<? super n55<GdprRequestAcceptedResponse>> nv0Var);

    @jx3
    @lc4("api/v1/support/feedback")
    Object frontappFeedback(@gh4("to") String str, @gh4("body") String str2, @gh4 lx3 lx3Var, @gh4("subject") String str3, @gh4("comment") String str4, @gh4("platform") SrcCommonConstantsPlatform srcCommonConstantsPlatform, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/support/image-feedback")
    Object frontappFeedbackWithImage(@s30 SupportFeedbackRequest supportFeedbackRequest, nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/support/account-deletions/{request_id}")
    Object getAccountDeletionStatus(@kh4("request_id") UUID uuid, nv0<? super n55<GdprRequestStatusResponse>> nv0Var);

    @t62("api/v1/support/users/deletion/{request_id}")
    Object getOwnAccountDeletionStatus(@kh4("request_id") UUID uuid, nv0<? super n55<GdprRequestStatusResponse>> nv0Var);

    @t62("api/v1/support/usage-data-erasure/self")
    Object getOwnUsageDataErasureStatus(@qx4("categories") List<DataCategory> list, nv0<? super n55<ErasureStatusResponse>> nv0Var);

    @t62("api/v1/support/usage-data-erasure")
    Object getUsageDataErasureStatus(@qx4("user_id") String str, @qx4("email") String str2, @qx4("categories") List<DataCategory> list, nv0<? super n55<ErasureStatusResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/support/account-deletions/lookup")
    Object lookupAccountDeletion(@s30 GdprRequestLookupByEmailRequest gdprRequestLookupByEmailRequest, nv0<? super n55<GdprRequestStatusResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/support/pre-login-feedback")
    Object preLoginFeedback(@s30 PreLoginFeedbackRequest preLoginFeedbackRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/support/account-deletions/{request_id}/retry")
    Object retryAccountDeletion(@kh4("request_id") UUID uuid, @s30 GdprRequestRetryRequest gdprRequestRetryRequest, nv0<? super n55<GdprRequestAcceptedResponse>> nv0Var);

    @jx3
    @lc4("api/v1/support/slack/{platform}")
    Object sendFeedbackSlack(@kh4("platform") SrcCommonConstantsPlatform srcCommonConstantsPlatform, @gh4 lx3 lx3Var, @gh4("asr_text") String str, @gh4("formatted_text") String str2, @gh4("feedback") String str3, @gh4("logs") String str4, @gh4("image_data") String str5, @gh4("image_type") ImageType imageType, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/support/instruct-feedback")
    Object sendInstructFeedback(@s30 InstructFeedbackRequest instructFeedbackRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/support/usage-data-erasure/self")
    Object startOwnUsageDataErasure(@s30 SelfErasureStartRequest selfErasureStartRequest, nv0<? super n55<ErasureStartResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/support/usage-data-erasure")
    Object startUsageDataErasure(@s30 ErasureStartRequest erasureStartRequest, nv0<? super n55<ErasureStartResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/support/nps/feedback")
    Object submitNpsFeedback(@s30 NPSFeedbackRequest nPSFeedbackRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/support/nps/score")
    Object submitNpsScore(@s30 NPSScoreRequest nPSScoreRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/support/cancel-subscription")
    Object supportCancelSubscription(@s30 CancelSubscriptionRequest cancelSubscriptionRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @yx0("api/v1/support/users/{email}")
    Object supportDeleteUser(@kh4("email") String str, @s30 GdprRequestStartRequest gdprRequestStartRequest, nv0<? super n55<GdprRequestAcceptedResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/support/sync-individual-mobile-subscription")
    Object syncIndividualMobileSubscription(@s30 SyncMobileSubscriptionRequest syncMobileSubscriptionRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/support/sync-individual-stripe-subscription")
    Object syncIndividualStripeSubscription(@s30 SyncSubscriptionRequest syncSubscriptionRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/support/update-pylon-account")
    Object updatePylonAccount(@qx4("email") String str, @qx4("reenable_if_disabled") Boolean bool, @s30 PylonAccountUpdateRequest pylonAccountUpdateRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/support/update-pylon-enterprise-account")
    Object updatePylonEnterpriseAccount(@s30 PylonEnterpriseRefreshRequest pylonEnterpriseRefreshRequest, nv0<? super n55<PylonEnterpriseRefreshResponse>> nv0Var);

    @t62("api/v1/support/validate-user")
    Object validateUser(@qx4("email") String str, nv0<? super n55<Object>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/SyncApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.SyncCheckResponse;
import kotlin.Metadata;
import p000.n55;
import p000.nv0;
import p000.t62;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/SyncApi;", "", "Ln55;", "Lcom/wispr/flow/openapi/models/SyncCheckResponse;", "checkSync", "(Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface SyncApi {
    @t62("api/v1/sync/check")
    Object checkSync(nv0<? super n55<SyncCheckResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/SyncWSApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.AdminTestPublishRequest;
import com.wispr.flow.openapi.models.AdminTestPublishResponse;
import com.wispr.flow.openapi.models.MeetingNudgeSchema;
import com.wispr.flow.openapi.models.SyncClientFrameEnvelope;
import com.wispr.flow.openapi.models.SyncEventEnvelope;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006H§@¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0006H§@¢\u0006\u0004\b\u000e\u0010\fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006H§@¢\u0006\u0004\b\u0010\u0010\f¨\u0006\u0011À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/SyncWSApi;", "", "Lcom/wispr/flow/openapi/models/AdminTestPublishRequest;", "adminTestPublishRequest", "", "burst", "Ln55;", "Lcom/wispr/flow/openapi/models/AdminTestPublishResponse;", "adminTestPublish", "(Lcom/wispr/flow/openapi/models/AdminTestPublishRequest;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MeetingNudgeSchema;", "meetingNudgeSchema", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SyncClientFrameEnvelope;", "syncWsClientSchema", "Lcom/wispr/flow/openapi/models/SyncEventEnvelope;", "syncWsSchema", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface SyncWSApi {
    static /* synthetic */ Object adminTestPublish$default(SyncWSApi syncWSApi, AdminTestPublishRequest adminTestPublishRequest, Integer num, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: adminTestPublish");
            return null;
        }
        if ((i & 2) != 0) {
            num = 1;
        }
        return syncWSApi.adminTestPublish(adminTestPublishRequest, num, nv0Var);
    }

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/sync/ws/admin/test-publish")
    Object adminTestPublish(@s30 AdminTestPublishRequest adminTestPublishRequest, @qx4("burst") Integer num, nv0<? super n55<AdminTestPublishResponse>> nv0Var);

    @t62("api/v1/sync/ws/meeting/nudge-schema")
    Object meetingNudgeSchema(nv0<? super n55<MeetingNudgeSchema>> nv0Var);

    @t62("api/v1/sync/ws/client-schema")
    Object syncWsClientSchema(nv0<? super n55<SyncClientFrameEnvelope>> nv0Var);

    @t62("api/v1/sync/ws/schema")
    Object syncWsSchema(nv0<? super n55<SyncEventEnvelope>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/TeamInsightsApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.DesktopAppsResponse;
import com.wispr.flow.openapi.models.FilterOptionsResponse;
import com.wispr.flow.openapi.models.ImpactResponse;
import com.wispr.flow.openapi.models.TeamMembersResponse;
import com.wispr.flow.openapi.models.UserFilterOptionsResponse;
import com.wispr.flow.openapi.models.WordsDictatedResponse;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s55;
import p000.t62;
import p000.ts3;
import p000.y13;
import p000.yu2;

@Metadata(m14735d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0005/0123J\u0098\u0001\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0003\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u000eH§@¢\u0006\u0004\b\u0012\u0010\u0013J\u0086\u0001\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0014H§@¢\u0006\u0004\b\u0016\u0010\u0017J,\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0092\u0001\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0004\b\u001f\u0010 J\u0086\u0001\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010!H§@¢\u0006\u0004\b#\u0010$J \u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b&\u0010'JD\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010(\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010*\u001a\u0004\u0018\u00010)2\n\b\u0003\u0010+\u001a\u0004\u0018\u00010)H§@¢\u0006\u0004\b-\u0010.¨\u00064À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/TeamInsightsApi;", "", "Ljava/util/UUID;", "enterpriseId", "Ljava/time/LocalDate;", "startDate", "endDate", "teamId", "", "", "userIds", "appKeys", "appCategories", "columns", "Lcom/wispr/flow/openapi/apis/TeamInsightsApi$ComparisonModeExportWordsDictated;", "comparisonMode", "Ln55;", "Ls55;", "exportWordsDictated", "(Ljava/util/UUID;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/UUID;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/wispr/flow/openapi/apis/TeamInsightsApi$ComparisonModeExportWordsDictated;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/apis/TeamInsightsApi$ComparisonModeGetDesktopApps;", "Lcom/wispr/flow/openapi/models/DesktopAppsResponse;", "getDesktopApps", "(Ljava/util/UUID;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/UUID;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/wispr/flow/openapi/apis/TeamInsightsApi$ComparisonModeGetDesktopApps;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ImpactResponse;", "getImpact", "(Ljava/util/UUID;Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/apis/TeamInsightsApi$ModeGetTeamMembers;", "mode", "Lcom/wispr/flow/openapi/apis/TeamInsightsApi$ComparisonModeGetTeamMembers;", "Lcom/wispr/flow/openapi/models/TeamMembersResponse;", "getTeamMembers", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/apis/TeamInsightsApi$ModeGetTeamMembers;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/UUID;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/wispr/flow/openapi/apis/TeamInsightsApi$ComparisonModeGetTeamMembers;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/apis/TeamInsightsApi$ComparisonModeGetWordsDictated;", "Lcom/wispr/flow/openapi/models/WordsDictatedResponse;", "getWordsDictated", "(Ljava/util/UUID;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/UUID;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/wispr/flow/openapi/apis/TeamInsightsApi$ComparisonModeGetWordsDictated;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/FilterOptionsResponse;", "listFilterOptions", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "q", "", "limit", "offset", "Lcom/wispr/flow/openapi/models/UserFilterOptionsResponse;", "listUserFilterOptions", "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "ComparisonModeExportWordsDictated", "ComparisonModeGetDesktopApps", "ModeGetTeamMembers", "ComparisonModeGetTeamMembers", "ComparisonModeGetWordsDictated", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface TeamInsightsApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/TeamInsightsApi$ComparisonModeExportWordsDictated;", "", "Rolling", "Calendar", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ComparisonModeExportWordsDictated {

        @yu2(name = "calendar")
        public static final ComparisonModeExportWordsDictated Calendar;

        @yu2(name = "rolling")
        public static final ComparisonModeExportWordsDictated Rolling;

        /* renamed from: e */
        public static final /* synthetic */ ComparisonModeExportWordsDictated[] f13271e;

        /* renamed from: d */
        public final String f13272d;

        static {
            ComparisonModeExportWordsDictated comparisonModeExportWordsDictated = new ComparisonModeExportWordsDictated("Rolling", 0, "rolling");
            Rolling = comparisonModeExportWordsDictated;
            ComparisonModeExportWordsDictated comparisonModeExportWordsDictated2 = new ComparisonModeExportWordsDictated("Calendar", 1, "calendar");
            Calendar = comparisonModeExportWordsDictated2;
            ComparisonModeExportWordsDictated[] comparisonModeExportWordsDictatedArr = {comparisonModeExportWordsDictated, comparisonModeExportWordsDictated2};
            f13271e = comparisonModeExportWordsDictatedArr;
            AbstractC3261a.m14855a(comparisonModeExportWordsDictatedArr);
        }

        public ComparisonModeExportWordsDictated(String str, int i, String str2) {
            this.f13272d = str2;
        }

        public static ComparisonModeExportWordsDictated valueOf(String str) {
            return (ComparisonModeExportWordsDictated) Enum.valueOf(ComparisonModeExportWordsDictated.class, str);
        }

        public static ComparisonModeExportWordsDictated[] values() {
            return (ComparisonModeExportWordsDictated[]) f13271e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13272d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/TeamInsightsApi$ComparisonModeGetDesktopApps;", "", "Rolling", "Calendar", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ComparisonModeGetDesktopApps {

        @yu2(name = "calendar")
        public static final ComparisonModeGetDesktopApps Calendar;

        @yu2(name = "rolling")
        public static final ComparisonModeGetDesktopApps Rolling;

        /* renamed from: e */
        public static final /* synthetic */ ComparisonModeGetDesktopApps[] f13273e;

        /* renamed from: d */
        public final String f13274d;

        static {
            ComparisonModeGetDesktopApps comparisonModeGetDesktopApps = new ComparisonModeGetDesktopApps("Rolling", 0, "rolling");
            Rolling = comparisonModeGetDesktopApps;
            ComparisonModeGetDesktopApps comparisonModeGetDesktopApps2 = new ComparisonModeGetDesktopApps("Calendar", 1, "calendar");
            Calendar = comparisonModeGetDesktopApps2;
            ComparisonModeGetDesktopApps[] comparisonModeGetDesktopAppsArr = {comparisonModeGetDesktopApps, comparisonModeGetDesktopApps2};
            f13273e = comparisonModeGetDesktopAppsArr;
            AbstractC3261a.m14855a(comparisonModeGetDesktopAppsArr);
        }

        public ComparisonModeGetDesktopApps(String str, int i, String str2) {
            this.f13274d = str2;
        }

        public static ComparisonModeGetDesktopApps valueOf(String str) {
            return (ComparisonModeGetDesktopApps) Enum.valueOf(ComparisonModeGetDesktopApps.class, str);
        }

        public static ComparisonModeGetDesktopApps[] values() {
            return (ComparisonModeGetDesktopApps[]) f13273e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13274d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/TeamInsightsApi$ComparisonModeGetTeamMembers;", "", "Rolling", "Calendar", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ComparisonModeGetTeamMembers {

        @yu2(name = "calendar")
        public static final ComparisonModeGetTeamMembers Calendar;

        @yu2(name = "rolling")
        public static final ComparisonModeGetTeamMembers Rolling;

        /* renamed from: e */
        public static final /* synthetic */ ComparisonModeGetTeamMembers[] f13275e;

        /* renamed from: d */
        public final String f13276d;

        static {
            ComparisonModeGetTeamMembers comparisonModeGetTeamMembers = new ComparisonModeGetTeamMembers("Rolling", 0, "rolling");
            Rolling = comparisonModeGetTeamMembers;
            ComparisonModeGetTeamMembers comparisonModeGetTeamMembers2 = new ComparisonModeGetTeamMembers("Calendar", 1, "calendar");
            Calendar = comparisonModeGetTeamMembers2;
            ComparisonModeGetTeamMembers[] comparisonModeGetTeamMembersArr = {comparisonModeGetTeamMembers, comparisonModeGetTeamMembers2};
            f13275e = comparisonModeGetTeamMembersArr;
            AbstractC3261a.m14855a(comparisonModeGetTeamMembersArr);
        }

        public ComparisonModeGetTeamMembers(String str, int i, String str2) {
            this.f13276d = str2;
        }

        public static ComparisonModeGetTeamMembers valueOf(String str) {
            return (ComparisonModeGetTeamMembers) Enum.valueOf(ComparisonModeGetTeamMembers.class, str);
        }

        public static ComparisonModeGetTeamMembers[] values() {
            return (ComparisonModeGetTeamMembers[]) f13275e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13276d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/TeamInsightsApi$ComparisonModeGetWordsDictated;", "", "Rolling", "Calendar", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ComparisonModeGetWordsDictated {

        @yu2(name = "calendar")
        public static final ComparisonModeGetWordsDictated Calendar;

        @yu2(name = "rolling")
        public static final ComparisonModeGetWordsDictated Rolling;

        /* renamed from: e */
        public static final /* synthetic */ ComparisonModeGetWordsDictated[] f13277e;

        /* renamed from: d */
        public final String f13278d;

        static {
            ComparisonModeGetWordsDictated comparisonModeGetWordsDictated = new ComparisonModeGetWordsDictated("Rolling", 0, "rolling");
            Rolling = comparisonModeGetWordsDictated;
            ComparisonModeGetWordsDictated comparisonModeGetWordsDictated2 = new ComparisonModeGetWordsDictated("Calendar", 1, "calendar");
            Calendar = comparisonModeGetWordsDictated2;
            ComparisonModeGetWordsDictated[] comparisonModeGetWordsDictatedArr = {comparisonModeGetWordsDictated, comparisonModeGetWordsDictated2};
            f13277e = comparisonModeGetWordsDictatedArr;
            AbstractC3261a.m14855a(comparisonModeGetWordsDictatedArr);
        }

        public ComparisonModeGetWordsDictated(String str, int i, String str2) {
            this.f13278d = str2;
        }

        public static ComparisonModeGetWordsDictated valueOf(String str) {
            return (ComparisonModeGetWordsDictated) Enum.valueOf(ComparisonModeGetWordsDictated.class, str);
        }

        public static ComparisonModeGetWordsDictated[] values() {
            return (ComparisonModeGetWordsDictated[]) f13277e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13278d.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/TeamInsightsApi$ModeGetTeamMembers;", "", "Daily", "Weekly", "Monthly", "Inactive", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ModeGetTeamMembers {

        @yu2(name = "daily")
        public static final ModeGetTeamMembers Daily;

        @yu2(name = "inactive")
        public static final ModeGetTeamMembers Inactive;

        @yu2(name = "monthly")
        public static final ModeGetTeamMembers Monthly;

        @yu2(name = "weekly")
        public static final ModeGetTeamMembers Weekly;

        /* renamed from: e */
        public static final /* synthetic */ ModeGetTeamMembers[] f13279e;

        /* renamed from: d */
        public final String f13280d;

        static {
            ModeGetTeamMembers modeGetTeamMembers = new ModeGetTeamMembers("Daily", 0, "daily");
            Daily = modeGetTeamMembers;
            ModeGetTeamMembers modeGetTeamMembers2 = new ModeGetTeamMembers("Weekly", 1, "weekly");
            Weekly = modeGetTeamMembers2;
            ModeGetTeamMembers modeGetTeamMembers3 = new ModeGetTeamMembers("Monthly", 2, "monthly");
            Monthly = modeGetTeamMembers3;
            ModeGetTeamMembers modeGetTeamMembers4 = new ModeGetTeamMembers("Inactive", 3, "inactive");
            Inactive = modeGetTeamMembers4;
            ModeGetTeamMembers[] modeGetTeamMembersArr = {modeGetTeamMembers, modeGetTeamMembers2, modeGetTeamMembers3, modeGetTeamMembers4};
            f13279e = modeGetTeamMembersArr;
            AbstractC3261a.m14855a(modeGetTeamMembersArr);
        }

        public ModeGetTeamMembers(String str, int i, String str2) {
            this.f13280d = str2;
        }

        public static ModeGetTeamMembers valueOf(String str) {
            return (ModeGetTeamMembers) Enum.valueOf(ModeGetTeamMembers.class, str);
        }

        public static ModeGetTeamMembers[] values() {
            return (ModeGetTeamMembers[]) f13279e.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f13280d.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object exportWordsDictated$default(TeamInsightsApi teamInsightsApi, UUID uuid, LocalDate localDate, LocalDate localDate2, UUID uuid2, List list, List list2, List list3, List list4, ComparisonModeExportWordsDictated comparisonModeExportWordsDictated, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: exportWordsDictated");
            return null;
        }
        if ((i & 2) != 0) {
            localDate = null;
        }
        if ((i & 4) != 0) {
            localDate2 = null;
        }
        if ((i & 8) != 0) {
            uuid2 = null;
        }
        if ((i & 16) != 0) {
            list = null;
        }
        if ((i & 32) != 0) {
            list2 = null;
        }
        if ((i & 64) != 0) {
            list3 = null;
        }
        if ((i & 128) != 0) {
            list4 = null;
        }
        if ((i & y13.f42929j) != 0) {
            comparisonModeExportWordsDictated = null;
        }
        return teamInsightsApi.exportWordsDictated(uuid, localDate, localDate2, uuid2, list, list2, list3, list4, comparisonModeExportWordsDictated, nv0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getDesktopApps$default(TeamInsightsApi teamInsightsApi, UUID uuid, LocalDate localDate, LocalDate localDate2, UUID uuid2, List list, List list2, List list3, ComparisonModeGetDesktopApps comparisonModeGetDesktopApps, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getDesktopApps");
            return null;
        }
        if ((i & 2) != 0) {
            localDate = null;
        }
        if ((i & 4) != 0) {
            localDate2 = null;
        }
        if ((i & 8) != 0) {
            uuid2 = null;
        }
        if ((i & 16) != 0) {
            list = null;
        }
        if ((i & 32) != 0) {
            list2 = null;
        }
        if ((i & 64) != 0) {
            list3 = null;
        }
        if ((i & 128) != 0) {
            comparisonModeGetDesktopApps = null;
        }
        return teamInsightsApi.getDesktopApps(uuid, localDate, localDate2, uuid2, list, list2, list3, comparisonModeGetDesktopApps, nv0Var);
    }

    static /* synthetic */ Object getImpact$default(TeamInsightsApi teamInsightsApi, UUID uuid, UUID uuid2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getImpact");
            return null;
        }
        if ((i & 2) != 0) {
            uuid2 = null;
        }
        return teamInsightsApi.getImpact(uuid, uuid2, nv0Var);
    }

    static /* synthetic */ Object getTeamMembers$default(TeamInsightsApi teamInsightsApi, UUID uuid, ModeGetTeamMembers modeGetTeamMembers, LocalDate localDate, LocalDate localDate2, UUID uuid2, List list, List list2, List list3, ComparisonModeGetTeamMembers comparisonModeGetTeamMembers, nv0 nv0Var, int i, Object obj) {
        ComparisonModeGetTeamMembers comparisonModeGetTeamMembers2;
        TeamInsightsApi teamInsightsApi2;
        UUID uuid3;
        nv0 nv0Var2;
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getTeamMembers");
            return null;
        }
        if ((i & 2) != 0) {
            modeGetTeamMembers = ModeGetTeamMembers.Weekly;
        }
        ModeGetTeamMembers modeGetTeamMembers2 = modeGetTeamMembers;
        LocalDate localDate3 = (i & 4) != 0 ? null : localDate;
        LocalDate localDate4 = (i & 8) != 0 ? null : localDate2;
        UUID uuid4 = (i & 16) != 0 ? null : uuid2;
        List list4 = (i & 32) != 0 ? null : list;
        List list5 = (i & 64) != 0 ? null : list2;
        List list6 = (i & 128) != 0 ? null : list3;
        if ((i & y13.f42929j) != 0) {
            comparisonModeGetTeamMembers2 = null;
            teamInsightsApi2 = teamInsightsApi;
            nv0Var2 = nv0Var;
            uuid3 = uuid;
        } else {
            comparisonModeGetTeamMembers2 = comparisonModeGetTeamMembers;
            teamInsightsApi2 = teamInsightsApi;
            uuid3 = uuid;
            nv0Var2 = nv0Var;
        }
        return teamInsightsApi2.getTeamMembers(uuid3, modeGetTeamMembers2, localDate3, localDate4, uuid4, list4, list5, list6, comparisonModeGetTeamMembers2, nv0Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getWordsDictated$default(TeamInsightsApi teamInsightsApi, UUID uuid, LocalDate localDate, LocalDate localDate2, UUID uuid2, List list, List list2, List list3, ComparisonModeGetWordsDictated comparisonModeGetWordsDictated, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getWordsDictated");
            return null;
        }
        if ((i & 2) != 0) {
            localDate = null;
        }
        if ((i & 4) != 0) {
            localDate2 = null;
        }
        if ((i & 8) != 0) {
            uuid2 = null;
        }
        if ((i & 16) != 0) {
            list = null;
        }
        if ((i & 32) != 0) {
            list2 = null;
        }
        if ((i & 64) != 0) {
            list3 = null;
        }
        if ((i & 128) != 0) {
            comparisonModeGetWordsDictated = null;
        }
        return teamInsightsApi.getWordsDictated(uuid, localDate, localDate2, uuid2, list, list2, list3, comparisonModeGetWordsDictated, nv0Var);
    }

    static /* synthetic */ Object listUserFilterOptions$default(TeamInsightsApi teamInsightsApi, UUID uuid, String str, Integer num, Integer num2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: listUserFilterOptions");
            return null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            num = 50;
        }
        if ((i & 8) != 0) {
            num2 = 0;
        }
        return teamInsightsApi.listUserFilterOptions(uuid, str, num, num2, nv0Var);
    }

    @t62("api/v1/enterprise/insights/words-dictated/export")
    Object exportWordsDictated(@qx4("enterprise_id") UUID uuid, @qx4("start_date") LocalDate localDate, @qx4("end_date") LocalDate localDate2, @qx4("team_id") UUID uuid2, @qx4("user_ids") List<String> list, @qx4("app_keys") List<String> list2, @qx4("app_categories") List<String> list3, @qx4("columns") List<String> list4, @qx4("comparison_mode") ComparisonModeExportWordsDictated comparisonModeExportWordsDictated, nv0<? super n55<s55>> nv0Var);

    @t62("api/v1/enterprise/insights/desktop-apps")
    Object getDesktopApps(@qx4("enterprise_id") UUID uuid, @qx4("start_date") LocalDate localDate, @qx4("end_date") LocalDate localDate2, @qx4("team_id") UUID uuid2, @qx4("user_ids") List<String> list, @qx4("app_keys") List<String> list2, @qx4("app_categories") List<String> list3, @qx4("comparison_mode") ComparisonModeGetDesktopApps comparisonModeGetDesktopApps, nv0<? super n55<DesktopAppsResponse>> nv0Var);

    @t62("api/v1/enterprise/insights/impact")
    Object getImpact(@qx4("enterprise_id") UUID uuid, @qx4("team_id") UUID uuid2, nv0<? super n55<ImpactResponse>> nv0Var);

    @t62("api/v1/enterprise/insights/team-members")
    Object getTeamMembers(@qx4("enterprise_id") UUID uuid, @qx4("mode") ModeGetTeamMembers modeGetTeamMembers, @qx4("start_date") LocalDate localDate, @qx4("end_date") LocalDate localDate2, @qx4("team_id") UUID uuid2, @qx4("user_ids") List<String> list, @qx4("app_keys") List<String> list2, @qx4("app_categories") List<String> list3, @qx4("comparison_mode") ComparisonModeGetTeamMembers comparisonModeGetTeamMembers, nv0<? super n55<TeamMembersResponse>> nv0Var);

    @t62("api/v1/enterprise/insights/words-dictated")
    Object getWordsDictated(@qx4("enterprise_id") UUID uuid, @qx4("start_date") LocalDate localDate, @qx4("end_date") LocalDate localDate2, @qx4("team_id") UUID uuid2, @qx4("user_ids") List<String> list, @qx4("app_keys") List<String> list2, @qx4("app_categories") List<String> list3, @qx4("comparison_mode") ComparisonModeGetWordsDictated comparisonModeGetWordsDictated, nv0<? super n55<WordsDictatedResponse>> nv0Var);

    @t62("api/v1/enterprise/insights/filter-options")
    Object listFilterOptions(@qx4("enterprise_id") UUID uuid, nv0<? super n55<FilterOptionsResponse>> nv0Var);

    @t62("api/v1/enterprise/insights/filter-options/users")
    Object listUserFilterOptions(@qx4("enterprise_id") UUID uuid, @qx4("q") String str, @qx4("limit") Integer num, @qx4("offset") Integer num2, nv0<? super n55<UserFilterOptionsResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/TeamsApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.ActiveCostCenterResponse;
import com.wispr.flow.openapi.models.CreateTeamRequest;
import com.wispr.flow.openapi.models.MoveMemberRequest;
import com.wispr.flow.openapi.models.MoveTeamToCostCenterRequest;
import com.wispr.flow.openapi.models.TeamListResponse;
import com.wispr.flow.openapi.models.TeamResponse;
import com.wispr.flow.openapi.models.UpdateTeamRequest;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import p000.kc4;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.t62;
import p000.xb2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\tJ \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0001\u0010\n\u001a\u00020\u0002H§@¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006H§@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\n\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0011\u0010\rJ \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\n\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0012\u0010\rJ \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00062\b\b\u0001\u0010\u0013\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0015\u0010\rJ*\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\n\u001a\u00020\u00022\b\b\u0001\u0010\u0017\u001a\u00020\u0016H§@¢\u0006\u0004\b\u0018\u0010\u0019J*\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\n\u001a\u00020\u00022\b\b\u0001\u0010\u001b\u001a\u00020\u001aH§@¢\u0006\u0004\b\u001c\u0010\u001dJ*\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\n\u001a\u00020\u00022\b\b\u0001\u0010\u001f\u001a\u00020\u001eH§@¢\u0006\u0004\b \u0010!¨\u0006\"À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/TeamsApi;", "", "Ljava/util/UUID;", "costCenterId", "Lcom/wispr/flow/openapi/models/CreateTeamRequest;", "createTeamRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/TeamResponse;", "createTeam", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/CreateTeamRequest;Lnv0;)Ljava/lang/Object;", "teamId", "", "disbandTeam", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/ActiveCostCenterResponse;", "getActiveCostCenterForCaller", "(Lnv0;)Ljava/lang/Object;", "getTeam", "joinTeam", "enterpriseId", "Lcom/wispr/flow/openapi/models/TeamListResponse;", "listTeams", "Lcom/wispr/flow/openapi/models/MoveMemberRequest;", "moveMemberRequest", "moveMemberToTeam", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/MoveMemberRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/MoveTeamToCostCenterRequest;", "moveTeamToCostCenterRequest", "moveTeamToCostCenter", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/MoveTeamToCostCenterRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UpdateTeamRequest;", "updateTeamRequest", "updateTeam", "(Ljava/util/UUID;Lcom/wispr/flow/openapi/models/UpdateTeamRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface TeamsApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/cost-centers/{cost_center_id}/teams")
    Object createTeam(@kh4("cost_center_id") UUID uuid, @s30 CreateTeamRequest createTeamRequest, nv0<? super n55<TeamResponse>> nv0Var);

    @yx0("api/v1/teams/{team_id}")
    Object disbandTeam(@kh4("team_id") UUID uuid, nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/me/active-cost-center")
    Object getActiveCostCenterForCaller(nv0<? super n55<ActiveCostCenterResponse>> nv0Var);

    @t62("api/v1/teams/{team_id}")
    Object getTeam(@kh4("team_id") UUID uuid, nv0<? super n55<TeamResponse>> nv0Var);

    @lc4("api/v1/teams/{team_id}/join")
    Object joinTeam(@kh4("team_id") UUID uuid, nv0<? super n55<TeamResponse>> nv0Var);

    @t62("api/v1/enterprise/{enterprise_id}/teams")
    Object listTeams(@kh4("enterprise_id") UUID uuid, nv0<? super n55<TeamListResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/teams/{team_id}/members")
    Object moveMemberToTeam(@kh4("team_id") UUID uuid, @s30 MoveMemberRequest moveMemberRequest, nv0<? super n55<TeamResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/teams/{team_id}/cost-center")
    Object moveTeamToCostCenter(@kh4("team_id") UUID uuid, @s30 MoveTeamToCostCenterRequest moveTeamToCostCenterRequest, nv0<? super n55<TeamResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @kc4("api/v1/teams/{team_id}")
    Object updateTeam(@kh4("team_id") UUID uuid, @s30 UpdateTeamRequest updateTeamRequest, nv0<? super n55<TeamResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/TodosApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.TodoSyncRequest;
import com.wispr.flow.openapi.models.TodoSyncResponse;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/TodosApi;", "", "Lcom/wispr/flow/openapi/models/TodoSyncRequest;", "todoSyncRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/TodoSyncResponse;", "syncTodos", "(Lcom/wispr/flow/openapi/models/TodoSyncRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface TodosApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/todos/sync")
    Object syncTodos(@s30 TodoSyncRequest todoSyncRequest, nv0<? super n55<TodoSyncResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/TrackingApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.TrackingEventRequest;
import com.wispr.flow.openapi.models.TrackingEventResponse;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/TrackingApi;", "", "Lcom/wispr/flow/openapi/models/TrackingEventRequest;", "trackingEventRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/TrackingEventResponse;", "trackEvent", "(Lcom/wispr/flow/openapi/models/TrackingEventRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface TrackingApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/tracking/events")
    Object trackEvent(@s30 TrackingEventRequest trackingEventRequest, nv0<? super n55<TrackingEventResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/TransformApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.TransformApplyDynamicRequest;
import com.wispr.flow.openapi.models.TransformApplyDynamicResponse;
import com.wispr.flow.openapi.models.TransformApplyRequest;
import com.wispr.flow.openapi.models.TransformApplyResponse;
import com.wispr.flow.openapi.models.TransformApplySuggestionRequest;
import com.wispr.flow.openapi.models.TransformApplySuggestionResponse;
import com.wispr.flow.openapi.models.TransformSuggestionsRequest;
import com.wispr.flow.openapi.models.TransformSuggestionsResponse;
import com.wispr.flow.openapi.models.VoiceProfilePromptsResponse;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.t62;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u000e\u0010\fJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000f\u0010\u0007J \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\b\b\u0001\u0010\u0011\u001a\u00020\u0010H§@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\b\b\u0001\u0010\u0011\u001a\u00020\u0010H§@¢\u0006\u0004\b\u0015\u0010\u0014J \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00042\b\b\u0001\u0010\u0017\u001a\u00020\u0016H§@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0004H§@¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001eÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/TransformApi;", "", "Lcom/wispr/flow/openapi/models/TransformApplyRequest;", "transformApplyRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/TransformApplyResponse;", "applyTransform", "(Lcom/wispr/flow/openapi/models/TransformApplyRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/TransformApplyDynamicRequest;", "transformApplyDynamicRequest", "Lcom/wispr/flow/openapi/models/TransformApplyDynamicResponse;", "applyTransformDynamic", "(Lcom/wispr/flow/openapi/models/TransformApplyDynamicRequest;Lnv0;)Ljava/lang/Object;", "", "applyTransformDynamicStream", "applyTransformStream", "Lcom/wispr/flow/openapi/models/TransformApplySuggestionRequest;", "transformApplySuggestionRequest", "Lcom/wispr/flow/openapi/models/TransformApplySuggestionResponse;", "applyTransformSuggestion", "(Lcom/wispr/flow/openapi/models/TransformApplySuggestionRequest;Lnv0;)Ljava/lang/Object;", "applyTransformSuggestionStream", "Lcom/wispr/flow/openapi/models/TransformSuggestionsRequest;", "transformSuggestionsRequest", "Lcom/wispr/flow/openapi/models/TransformSuggestionsResponse;", "getSuggestions", "(Lcom/wispr/flow/openapi/models/TransformSuggestionsRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/VoiceProfilePromptsResponse;", "transformsVoicePrompts", "(Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface TransformApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/transform/apply")
    Object applyTransform(@s30 TransformApplyRequest transformApplyRequest, nv0<? super n55<TransformApplyResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/transform/apply/dynamic")
    Object applyTransformDynamic(@s30 TransformApplyDynamicRequest transformApplyDynamicRequest, nv0<? super n55<TransformApplyDynamicResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/transform/apply/dynamic/stream")
    Object applyTransformDynamicStream(@s30 TransformApplyDynamicRequest transformApplyDynamicRequest, nv0<? super n55<String>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/transform/apply/stream")
    Object applyTransformStream(@s30 TransformApplyRequest transformApplyRequest, nv0<? super n55<String>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/transform/apply/suggestion")
    Object applyTransformSuggestion(@s30 TransformApplySuggestionRequest transformApplySuggestionRequest, nv0<? super n55<TransformApplySuggestionResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/transform/apply/suggestion/stream")
    Object applyTransformSuggestionStream(@s30 TransformApplySuggestionRequest transformApplySuggestionRequest, nv0<? super n55<String>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/transform/suggestions")
    Object getSuggestions(@s30 TransformSuggestionsRequest transformSuggestionsRequest, nv0<? super n55<TransformSuggestionsResponse>> nv0Var);

    @t62("api/v1/transform/transforms-voice-prompts")
    Object transformsVoicePrompts(nv0<? super n55<VoiceProfilePromptsResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/TypingTestApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.flow.openapi.models.LeaderboardResponse;
import com.wispr.flow.openapi.models.PassageResponse;
import com.wispr.flow.openapi.models.SubmitScoreRequest;
import com.wispr.flow.openapi.models.TypingTestResponse;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J.\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\b\u0010\tJ\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\f\u0010\rJ \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\b\b\u0001\u0010\u000f\u001a\u00020\u000eH§@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/TypingTestApi;", "", "", "limit", "", CustomerIoInteractor.TRAIT_EMAIL, "Ln55;", "Lcom/wispr/flow/openapi/models/LeaderboardResponse;", "getLeaderboard", "(Ljava/lang/Integer;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "language", "Lcom/wispr/flow/openapi/models/PassageResponse;", "getPassage", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SubmitScoreRequest;", "submitScoreRequest", "Lcom/wispr/flow/openapi/models/TypingTestResponse;", "submitScore", "(Lcom/wispr/flow/openapi/models/SubmitScoreRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface TypingTestApi {
    static /* synthetic */ Object getLeaderboard$default(TypingTestApi typingTestApi, Integer num, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getLeaderboard");
            return null;
        }
        if ((i & 1) != 0) {
            num = 3;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return typingTestApi.getLeaderboard(num, str, nv0Var);
    }

    static /* synthetic */ Object getPassage$default(TypingTestApi typingTestApi, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getPassage");
            return null;
        }
        if ((i & 1) != 0) {
            str = "en";
        }
        return typingTestApi.getPassage(str, nv0Var);
    }

    @t62("api/v1/typing-test/leaderboard")
    Object getLeaderboard(@qx4("limit") Integer num, @qx4("email") String str, nv0<? super n55<LeaderboardResponse>> nv0Var);

    @t62("api/v1/typing-test/passage")
    Object getPassage(@qx4("language") String str, nv0<? super n55<PassageResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/typing-test/submit-score")
    Object submitScore(@s30 SubmitScoreRequest submitScoreRequest, nv0<? super n55<TypingTestResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/UnreadSharesApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.UnreadSharesResponse;
import com.wispr.flow.openapi.models.UnreadSharesUpdateRequest;
import kotlin.Metadata;
import kotlin.Unit;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\"\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\r\u0010\f¨\u0006\u000eÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/UnreadSharesApi;", "", "", "limit", "Ln55;", "Lcom/wispr/flow/openapi/models/UnreadSharesResponse;", "listUnreadShares", "(Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UnreadSharesUpdateRequest;", "unreadSharesUpdateRequest", "", "markUnreadSharesAnnounced", "(Lcom/wispr/flow/openapi/models/UnreadSharesUpdateRequest;Lnv0;)Ljava/lang/Object;", "markUnreadSharesRead", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface UnreadSharesApi {
    static /* synthetic */ Object listUnreadShares$default(UnreadSharesApi unreadSharesApi, Integer num, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: listUnreadShares");
            return null;
        }
        if ((i & 1) != 0) {
            num = 50;
        }
        return unreadSharesApi.listUnreadShares(num, nv0Var);
    }

    @t62("api/v1/unread-shares")
    Object listUnreadShares(@qx4("limit") Integer num, nv0<? super n55<UnreadSharesResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/unread-shares/announced")
    Object markUnreadSharesAnnounced(@s30 UnreadSharesUpdateRequest unreadSharesUpdateRequest, nv0<? super n55<Unit>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/unread-shares/read")
    Object markUnreadSharesRead(@s30 UnreadSharesUpdateRequest unreadSharesUpdateRequest, nv0<? super n55<Unit>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/UserContextApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.UpdateUserContextRequest;
import com.wispr.flow.openapi.models.UserContextResponse;
import kotlin.Metadata;
import kotlin.Unit;
import p000.mc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.t62;
import p000.xb2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H§@¢\u0006\u0004\b\u0007\u0010\u0005J \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00022\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/UserContextApi;", "", "Ln55;", "", "deleteUserContext", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UserContextResponse;", "getUserContext", "Lcom/wispr/flow/openapi/models/UpdateUserContextRequest;", "updateUserContextRequest", "updateUserContext", "(Lcom/wispr/flow/openapi/models/UpdateUserContextRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface UserContextApi {
    @yx0("api/v1/user_context")
    Object deleteUserContext(nv0<? super n55<Unit>> nv0Var);

    @t62("api/v1/user_context")
    Object getUserContext(nv0<? super n55<UserContextResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @mc4("api/v1/user_context")
    Object updateUserContext(@s30 UpdateUserContextRequest updateUserContextRequest, nv0<? super n55<UserContextResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/UserManagementApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.flow.openapi.models.BodyUpdateStudentStatusApiV1UserUpdateStudentStatusPost;
import com.wispr.flow.openapi.models.DictionaryItemOld;
import com.wispr.flow.openapi.models.McpConnectionStatusResponse;
import com.wispr.flow.openapi.models.OnboardingAnswersResponse;
import com.wispr.flow.openapi.models.RegisterDeviceRequest;
import com.wispr.flow.openapi.models.SaveAppsFlyerIdentityRequest;
import com.wispr.flow.openapi.models.SavedOnboardingAnswersResponse;
import com.wispr.flow.openapi.models.SignHipaaBaaRequest;
import com.wispr.flow.openapi.models.SubmitOnboardingAnswersRequest;
import com.wispr.flow.openapi.models.TrialVariant;
import com.wispr.flow.openapi.models.UserPreference;
import com.wispr.flow.openapi.models.UserProfile;
import com.wispr.flow.openapi.models.UserProfileResponse;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import p000.kh4;
import p000.lc4;
import p000.mc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;
import p000.yx0;

@Metadata(m14735d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002H§@¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0004J \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\b\u0010\tJ \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\b\b\u0001\u0010\u000b\u001a\u00020\nH§@¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002H§@¢\u0006\u0004\b\u000e\u0010\u0004J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002H§@¢\u0006\u0004\b\u0010\u0010\u0004J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002H§@¢\u0006\u0004\b\u0012\u0010\u0004J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002H§@¢\u0006\u0004\b\u0013\u0010\u0004J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002H§@¢\u0006\u0004\b\u0014\u0010\u0004J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002H§@¢\u0006\u0004\b\u0015\u0010\u0004J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002H§@¢\u0006\u0004\b\u0016\u0010\u0004J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002H§@¢\u0006\u0004\b\u0017\u0010\u0004J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002H§@¢\u0006\u0004\b\u0018\u0010\u0004J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0002H§@¢\u0006\u0004\b\u001a\u0010\u0004J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002H§@¢\u0006\u0004\b\u001b\u0010\u0004Jv\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\nH§@¢\u0006\u0004\b%\u0010&J \u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\b\b\u0001\u0010(\u001a\u00020'H§@¢\u0006\u0004\b)\u0010*J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002H§@¢\u0006\u0004\b+\u0010\u0004J \u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u00022\b\b\u0001\u0010-\u001a\u00020,H§@¢\u0006\u0004\b/\u00100J \u00104\u001a\b\u0012\u0004\u0012\u0002030\u00022\b\b\u0001\u00102\u001a\u000201H§@¢\u0006\u0004\b4\u00105J \u00108\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\b\b\u0001\u00107\u001a\u000206H§@¢\u0006\u0004\b8\u00109J \u0010<\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\b\b\u0001\u0010;\u001a\u00020:H§@¢\u0006\u0004\b<\u0010=J&\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\u000e\b\u0001\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>H§@¢\u0006\u0004\bA\u0010BJ \u0010E\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\b\b\u0001\u0010D\u001a\u00020CH§@¢\u0006\u0004\bE\u0010FJ \u0010I\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\b\b\u0001\u0010H\u001a\u00020GH§@¢\u0006\u0004\bI\u0010J¨\u0006KÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/UserManagementApi;", "", "Ln55;", "claimTrialExtension", "(Lnv0;)Ljava/lang/Object;", "deleteUserDictionary", "Ljava/util/UUID;", "wordId", "deleteWordInDictionary", "(Ljava/util/UUID;Lnv0;)Ljava/lang/Object;", "", CustomerIoInteractor.TRAIT_EMAIL, "exportUserData", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "getHipaaBaaStatus", "Lcom/wispr/flow/openapi/models/McpConnectionStatusResponse;", "getMcpConnection", "Lcom/wispr/flow/openapi/models/SavedOnboardingAnswersResponse;", "getOnboardingAnswers", "getRegisteredDevices", "getStudentStatus", "getTrialStatus", "getUserDictionary", "getUserId", "getUserPreference", "Lcom/wispr/flow/openapi/models/UserProfileResponse;", "getUserProfile", "getUserStats", "platform", "Lcom/wispr/flow/openapi/models/TrialVariant;", "trialVariant", "ga4ClientId", "fbp", "fbc", "utmSource", "utmMedium", "utmCampaign", "onboardingComplete", "(Ljava/lang/String;Lcom/wispr/flow/openapi/models/TrialVariant;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/RegisterDeviceRequest;", "registerDeviceRequest", "registerDevice", "(Lcom/wispr/flow/openapi/models/RegisterDeviceRequest;Lnv0;)Ljava/lang/Object;", "revokeHipaaBaa", "Lcom/wispr/flow/openapi/models/SaveAppsFlyerIdentityRequest;", "saveAppsFlyerIdentityRequest", "", "saveAppsflyerIdentity", "(Lcom/wispr/flow/openapi/models/SaveAppsFlyerIdentityRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SubmitOnboardingAnswersRequest;", "submitOnboardingAnswersRequest", "Lcom/wispr/flow/openapi/models/OnboardingAnswersResponse;", "saveOnboardingAnswers", "(Lcom/wispr/flow/openapi/models/SubmitOnboardingAnswersRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/SignHipaaBaaRequest;", "signHipaaBaaRequest", "signHipaaBaa", "(Lcom/wispr/flow/openapi/models/SignHipaaBaaRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/BodyUpdateStudentStatusApiV1UserUpdateStudentStatusPost;", "bodyUpdateStudentStatusApiV1UserUpdateStudentStatusPost", "updateStudentStatus", "(Lcom/wispr/flow/openapi/models/BodyUpdateStudentStatusApiV1UserUpdateStudentStatusPost;Lnv0;)Ljava/lang/Object;", "", "Lcom/wispr/flow/openapi/models/DictionaryItemOld;", "dictionaryItemOld", "updateUserDictionary", "(Ljava/util/List;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UserPreference;", "userPreference", "updateUserPreference", "(Lcom/wispr/flow/openapi/models/UserPreference;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UserProfile;", "userProfile", "updateUserProfile", "(Lcom/wispr/flow/openapi/models/UserProfile;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface UserManagementApi {
    static /* synthetic */ Object onboardingComplete$default(UserManagementApi userManagementApi, String str, TrialVariant trialVariant, String str2, String str3, String str4, String str5, String str6, String str7, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: onboardingComplete");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            trialVariant = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            str5 = null;
        }
        if ((i & 64) != 0) {
            str6 = null;
        }
        if ((i & 128) != 0) {
            str7 = null;
        }
        return userManagementApi.onboardingComplete(str, trialVariant, str2, str3, str4, str5, str6, str7, nv0Var);
    }

    @lc4("api/v1/user/claim_trial_extension")
    Object claimTrialExtension(nv0<? super n55<Object>> nv0Var);

    @yx0("api/v1/user/dictionary")
    Object deleteUserDictionary(nv0<? super n55<Object>> nv0Var);

    @yx0("api/v1/user/dictionary/{word_id}")
    Object deleteWordInDictionary(@kh4("word_id") UUID uuid, nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/user/export_data")
    Object exportUserData(@qx4("email") String str, nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/user/hipaa-baa")
    Object getHipaaBaaStatus(nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/user/mcp_connection")
    Object getMcpConnection(nv0<? super n55<McpConnectionStatusResponse>> nv0Var);

    @t62("api/v1/user/onboarding-answers")
    Object getOnboardingAnswers(nv0<? super n55<SavedOnboardingAnswersResponse>> nv0Var);

    @t62("api/v1/user/registered_devices")
    Object getRegisteredDevices(nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/user/student_status")
    Object getStudentStatus(nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/user/trial_status")
    Object getTrialStatus(nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/user/dictionary")
    Object getUserDictionary(nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/user/user-id")
    Object getUserId(nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/user/preferences")
    Object getUserPreference(nv0<? super n55<Object>> nv0Var);

    @t62("api/v1/user/profile")
    Object getUserProfile(nv0<? super n55<UserProfileResponse>> nv0Var);

    @t62("api/v1/user/user_stats")
    Object getUserStats(nv0<? super n55<Object>> nv0Var);

    @lc4("api/v1/user/onboarding_complete")
    Object onboardingComplete(@qx4("platform") String str, @qx4("trial_variant") TrialVariant trialVariant, @qx4("ga4_client_id") String str2, @qx4("fbp") String str3, @qx4("fbc") String str4, @qx4("utm_source") String str5, @qx4("utm_medium") String str6, @qx4("utm_campaign") String str7, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/user/register_device")
    Object registerDevice(@s30 RegisterDeviceRequest registerDeviceRequest, nv0<? super n55<Object>> nv0Var);

    @yx0("api/v1/user/hipaa-baa")
    Object revokeHipaaBaa(nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @mc4("api/v1/user/appsflyer-id")
    Object saveAppsflyerIdentity(@s30 SaveAppsFlyerIdentityRequest saveAppsFlyerIdentityRequest, nv0<? super n55<Unit>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/user/onboarding-answers")
    Object saveOnboardingAnswers(@s30 SubmitOnboardingAnswersRequest submitOnboardingAnswersRequest, nv0<? super n55<OnboardingAnswersResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/user/hipaa-baa")
    Object signHipaaBaa(@s30 SignHipaaBaaRequest signHipaaBaaRequest, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/user/update_student_status")
    Object updateStudentStatus(@s30 BodyUpdateStudentStatusApiV1UserUpdateStudentStatusPost bodyUpdateStudentStatusApiV1UserUpdateStudentStatusPost, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/user/dictionary")
    Object updateUserDictionary(@s30 List<DictionaryItemOld> list, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/user/preferences")
    Object updateUserPreference(@s30 UserPreference userPreference, nv0<? super n55<Object>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @mc4("api/v1/user/profile")
    Object updateUserProfile(@s30 UserProfile userProfile, nv0<? super n55<Object>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/UserVoicePreferencesApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.ListUserVoicePreferencesResponse;
import com.wispr.flow.openapi.models.UploadUserVoicePreferencesRequest;
import com.wispr.flow.openapi.models.UploadUserVoicePreferencesResponse;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.t62;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/UserVoicePreferencesApi;", "", "Ln55;", "Lcom/wispr/flow/openapi/models/ListUserVoicePreferencesResponse;", "listUserVoicePreferences", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UploadUserVoicePreferencesRequest;", "uploadUserVoicePreferencesRequest", "Lcom/wispr/flow/openapi/models/UploadUserVoicePreferencesResponse;", "uploadUserVoicePreferences", "(Lcom/wispr/flow/openapi/models/UploadUserVoicePreferencesRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface UserVoicePreferencesApi {
    @t62("api/v1/user_voice_preferences")
    Object listUserVoicePreferences(nv0<? super n55<ListUserVoicePreferencesResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/user_voice_preferences/upload")
    Object uploadUserVoicePreferences(@s30 UploadUserVoicePreferencesRequest uploadUserVoicePreferencesRequest, nv0<? super n55<UploadUserVoicePreferencesResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/VoiceActionsApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.VoiceActionsClientFrameEnvelope;
import com.wispr.flow.openapi.models.VoiceActionsServerFrameEnvelope;
import kotlin.Metadata;
import p000.n55;
import p000.nv0;
import p000.t62;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H§@¢\u0006\u0004\b\u0007\u0010\u0005¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/VoiceActionsApi;", "", "Ln55;", "Lcom/wispr/flow/openapi/models/VoiceActionsClientFrameEnvelope;", "voiceActionsRealtimeClientSchema", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/VoiceActionsServerFrameEnvelope;", "voiceActionsRealtimeSchema", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface VoiceActionsApi {
    @t62("api/v1/voice-actions/realtime/client-schema")
    Object voiceActionsRealtimeClientSchema(nv0<? super n55<VoiceActionsClientFrameEnvelope>> nv0Var);

    @t62("api/v1/voice-actions/realtime/schema")
    Object voiceActionsRealtimeSchema(nv0<? super n55<VoiceActionsServerFrameEnvelope>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/WeeklyWordLimitsApi.java =====
package com.wispr.flow.openapi.apis;

import com.wispr.flow.openapi.models.WeeklyWordLimitsEnrollRequest;
import com.wispr.flow.openapi.models.WeeklyWordLimitsEnrollResponse;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/WeeklyWordLimitsApi;", "", "Lcom/wispr/flow/openapi/models/WeeklyWordLimitsEnrollRequest;", "weeklyWordLimitsEnrollRequest", "Ln55;", "Lcom/wispr/flow/openapi/models/WeeklyWordLimitsEnrollResponse;", "enrollWeeklyWordLimits", "(Lcom/wispr/flow/openapi/models/WeeklyWordLimitsEnrollRequest;Lnv0;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface WeeklyWordLimitsApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/weekly-word-limits/enroll")
    Object enrollWeeklyWordLimits(@s30 WeeklyWordLimitsEnrollRequest weeklyWordLimitsEnrollRequest, nv0<? super n55<WeeklyWordLimitsEnrollResponse>> nv0Var);
}

// ===== FILE: com/wispr/flow/openapi/apis/WisprMemoryApi.java =====
package com.wispr.flow.openapi.apis;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.flow.openapi.models.CheckoutRequest;
import com.wispr.flow.openapi.models.CheckoutResponse;
import com.wispr.flow.openapi.models.EventExplanation;
import com.wispr.flow.openapi.models.EventPage;
import com.wispr.flow.openapi.models.GrepRequest;
import com.wispr.flow.openapi.models.GrepResponse;
import com.wispr.flow.openapi.models.MemoryCommitRequest;
import com.wispr.flow.openapi.models.MemoryCommitResponse;
import com.wispr.flow.openapi.models.WisprMemoryArtifactsResponse;
import com.wispr.flow.openapi.models.WisprMemoryBlameResponse;
import com.wispr.flow.openapi.models.WisprMemoryDreamKickRequest;
import com.wispr.flow.openapi.models.WisprMemoryFileResponse;
import com.wispr.flow.openapi.models.WisprMemoryFileVersionResponse;
import com.wispr.flow.openapi.models.WisprMemoryKickResponse;
import com.wispr.flow.openapi.models.WisprMemoryOnboardingResponse;
import com.wispr.flow.openapi.models.WisprMemoryResetResponse;
import com.wispr.flow.openapi.models.WisprMemoryRunDetailResponse;
import com.wispr.flow.openapi.models.WisprMemoryRunDiffResponse;
import com.wispr.flow.openapi.models.WisprMemoryRunsResponse;
import com.wispr.flow.openapi.models.WisprMemorySearchRequest;
import com.wispr.flow.openapi.models.WisprMemorySearchResponse;
import com.wispr.flow.openapi.models.WisprMemorySourceKickRequest;
import com.wispr.flow.openapi.models.WisprMemoryTreeResponse;
import com.wispr.flow.openapi.models.WisprMemoryVersionsResponse;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import p000.kh4;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.qx4;
import p000.s30;
import p000.t62;
import p000.ts3;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\t\u0010\u0007J*\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004H§@¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0014\u0010\u0007J*\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0016\u0010\u0017J\"\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00042\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u001a\u0010\u0007J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0004H§@¢\u0006\u0004\b\u001c\u0010\u0011J \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00042\b\b\u0001\u0010\u001e\u001a\u00020\u001dH§@¢\u0006\u0004\b\u001f\u0010 J,\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00042\b\b\u0001\u0010!\u001a\u00020\u00022\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\"H§@¢\u0006\u0004\b$\u0010%Jd\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u00042\n\b\u0003\u0010&\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010(\u001a\u0004\u0018\u00010\u00022\u0010\b\u0003\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010)2\n\b\u0003\u0010,\u001a\u0004\u0018\u00010+2\n\b\u0003\u0010-\u001a\u0004\u0018\u00010+H§@¢\u0006\u0004\b/\u00100J8\u00103\u001a\b\u0012\u0004\u0012\u0002020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u00101\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\nH§@¢\u0006\u0004\b3\u00104J.\u00106\u001a\b\u0012\u0004\u0012\u0002050\u00042\n\b\u0003\u0010&\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\nH§@¢\u0006\u0004\b6\u00107J \u0010;\u001a\b\u0012\u0004\u0012\u00020:0\u00042\b\b\u0001\u00109\u001a\u000208H§@¢\u0006\u0004\b;\u0010<J \u0010=\u001a\b\u0012\u0004\u0012\u00020:0\u00042\b\b\u0001\u00109\u001a\u000208H§@¢\u0006\u0004\b=\u0010<J \u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u00042\b\b\u0001\u0010?\u001a\u00020>H§@¢\u0006\u0004\bA\u0010BJ \u0010C\u001a\b\u0012\u0004\u0012\u00020@0\u00042\b\b\u0001\u0010?\u001a\u00020>H§@¢\u0006\u0004\bC\u0010BJ:\u0010G\u001a\b\u0012\u0004\u0012\u00020F0\u00042\n\b\u0003\u0010E\u001a\u0004\u0018\u00010D2\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\bG\u0010HJ:\u0010I\u001a\b\u0012\u0004\u0012\u00020F0\u00042\n\b\u0003\u0010E\u001a\u0004\u0018\u00010D2\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\bI\u0010HJ*\u0010M\u001a\b\u0012\u0004\u0012\u00020L0\u00042\b\b\u0001\u0010J\u001a\u00020D2\b\b\u0001\u0010K\u001a\u00020\u0002H§@¢\u0006\u0004\bM\u0010NJ*\u0010O\u001a\b\u0012\u0004\u0012\u00020L0\u00042\b\b\u0001\u0010J\u001a\u00020D2\b\b\u0001\u0010K\u001a\u00020\u0002H§@¢\u0006\u0004\bO\u0010NJ \u0010S\u001a\b\u0012\u0004\u0012\u00020R0\u00042\b\b\u0001\u0010Q\u001a\u00020PH§@¢\u0006\u0004\bS\u0010TJ \u0010U\u001a\b\u0012\u0004\u0012\u00020R0\u00042\b\b\u0001\u0010Q\u001a\u00020PH§@¢\u0006\u0004\bU\u0010TJ\u0016\u0010W\u001a\b\u0012\u0004\u0012\u00020V0\u0004H§@¢\u0006\u0004\bW\u0010\u0011J \u0010[\u001a\b\u0012\u0004\u0012\u00020Z0\u00042\b\b\u0001\u0010Y\u001a\u00020XH§@¢\u0006\u0004\b[\u0010\\J\u0016\u0010]\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004H§@¢\u0006\u0004\b]\u0010\u0011¨\u0006^À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flow/openapi/apis/WisprMemoryApi;", "", "", "path", "Ln55;", "Lcom/wispr/flow/openapi/models/WisprMemoryBlameResponse;", "getWisprMemoryBlame", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/WisprMemoryFileResponse;", "getWisprMemoryFile", "", DiagnosticsEntry.VERSION_KEY, "Lcom/wispr/flow/openapi/models/WisprMemoryFileVersionResponse;", "getWisprMemoryFileVersion", "(ILjava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/WisprMemoryOnboardingResponse;", "getWisprMemoryOnboarding", "(Lnv0;)Ljava/lang/Object;", "runId", "Lcom/wispr/flow/openapi/models/WisprMemoryRunDetailResponse;", "getWisprMemoryRun", "Lcom/wispr/flow/openapi/models/WisprMemoryRunDiffResponse;", "getWisprMemoryRunDiff", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "prefix", "Lcom/wispr/flow/openapi/models/WisprMemoryTreeResponse;", "getWisprMemoryTree", "Lcom/wispr/flow/openapi/models/WisprMemoryKickResponse;", "kickOwnWisprMemoryCurator", "Lcom/wispr/flow/openapi/models/WisprMemoryDreamKickRequest;", "wisprMemoryDreamKickRequest", "kickOwnWisprMemoryDreamer", "(Lcom/wispr/flow/openapi/models/WisprMemoryDreamKickRequest;Lnv0;)Ljava/lang/Object;", "source", "Lcom/wispr/flow/openapi/models/WisprMemorySourceKickRequest;", "wisprMemorySourceKickRequest", "kickOwnWisprMemorySource", "(Ljava/lang/String;Lcom/wispr/flow/openapi/models/WisprMemorySourceKickRequest;Lnv0;)Ljava/lang/Object;", "cursor", "limit", "query", "", "kind", "Ljava/time/OffsetDateTime;", "lastSeenAfter", "lastSeenBefore", "Lcom/wispr/flow/openapi/models/WisprMemoryArtifactsResponse;", "listWisprMemoryArtifacts", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lnv0;)Ljava/lang/Object;", "before", "Lcom/wispr/flow/openapi/models/WisprMemoryVersionsResponse;", "listWisprMemoryFileVersions", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/WisprMemoryRunsResponse;", "listWisprMemoryRuns", "(Ljava/lang/String;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/CheckoutRequest;", "checkoutRequest", "Lcom/wispr/flow/openapi/models/CheckoutResponse;", "memoryWorkbenchCheckout", "(Lcom/wispr/flow/openapi/models/CheckoutRequest;Lnv0;)Ljava/lang/Object;", "memoryWorkbenchCheckout_0", "Lcom/wispr/flow/openapi/models/MemoryCommitRequest;", "memoryCommitRequest", "Lcom/wispr/flow/openapi/models/MemoryCommitResponse;", "memoryWorkbenchCommit", "(Lcom/wispr/flow/openapi/models/MemoryCommitRequest;Lnv0;)Ljava/lang/Object;", "memoryWorkbenchCommit_0", "Ljava/util/UUID;", "after", "Lcom/wispr/flow/openapi/models/EventPage;", "memoryWorkbenchEvents", "(Ljava/util/UUID;Ljava/lang/Integer;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "memoryWorkbenchEvents_0", "eventId", "agent", "Lcom/wispr/flow/openapi/models/EventExplanation;", "memoryWorkbenchExplain", "(Ljava/util/UUID;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "memoryWorkbenchExplain_0", "Lcom/wispr/flow/openapi/models/GrepRequest;", "grepRequest", "Lcom/wispr/flow/openapi/models/GrepResponse;", "memoryWorkbenchGrep", "(Lcom/wispr/flow/openapi/models/GrepRequest;Lnv0;)Ljava/lang/Object;", "memoryWorkbenchGrep_0", "Lcom/wispr/flow/openapi/models/WisprMemoryResetResponse;", "resetOwnWisprMemory", "Lcom/wispr/flow/openapi/models/WisprMemorySearchRequest;", "wisprMemorySearchRequest", "Lcom/wispr/flow/openapi/models/WisprMemorySearchResponse;", "searchWisprMemory", "(Lcom/wispr/flow/openapi/models/WisprMemorySearchRequest;Lnv0;)Ljava/lang/Object;", "startWisprMemoryOnboarding", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface WisprMemoryApi {
    static /* synthetic */ Object getWisprMemoryTree$default(WisprMemoryApi wisprMemoryApi, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getWisprMemoryTree");
            return null;
        }
        if ((i & 1) != 0) {
            str = "";
        }
        return wisprMemoryApi.getWisprMemoryTree(str, nv0Var);
    }

    static /* synthetic */ Object kickOwnWisprMemorySource$default(WisprMemoryApi wisprMemoryApi, String str, WisprMemorySourceKickRequest wisprMemorySourceKickRequest, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: kickOwnWisprMemorySource");
            return null;
        }
        if ((i & 2) != 0) {
            wisprMemorySourceKickRequest = null;
        }
        return wisprMemoryApi.kickOwnWisprMemorySource(str, wisprMemorySourceKickRequest, nv0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object listWisprMemoryArtifacts$default(WisprMemoryApi wisprMemoryApi, String str, Integer num, String str2, List list, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: listWisprMemoryArtifacts");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            num = 50;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            list = null;
        }
        if ((i & 16) != 0) {
            offsetDateTime = null;
        }
        if ((i & 32) != 0) {
            offsetDateTime2 = null;
        }
        return wisprMemoryApi.listWisprMemoryArtifacts(str, num, str2, list, offsetDateTime, offsetDateTime2, nv0Var);
    }

    static /* synthetic */ Object listWisprMemoryFileVersions$default(WisprMemoryApi wisprMemoryApi, String str, Integer num, Integer num2, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: listWisprMemoryFileVersions");
            return null;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = 50;
        }
        return wisprMemoryApi.listWisprMemoryFileVersions(str, num, num2, nv0Var);
    }

    static /* synthetic */ Object listWisprMemoryRuns$default(WisprMemoryApi wisprMemoryApi, String str, Integer num, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: listWisprMemoryRuns");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            num = 50;
        }
        return wisprMemoryApi.listWisprMemoryRuns(str, num, nv0Var);
    }

    static /* synthetic */ Object memoryWorkbenchEvents$default(WisprMemoryApi wisprMemoryApi, UUID uuid, Integer num, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: memoryWorkbenchEvents");
            return null;
        }
        if ((i & 1) != 0) {
            uuid = null;
        }
        if ((i & 2) != 0) {
            num = 50;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return wisprMemoryApi.memoryWorkbenchEvents(uuid, num, str, nv0Var);
    }

    static /* synthetic */ Object memoryWorkbenchEvents_0$default(WisprMemoryApi wisprMemoryApi, UUID uuid, Integer num, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: memoryWorkbenchEvents_0");
            return null;
        }
        if ((i & 1) != 0) {
            uuid = null;
        }
        if ((i & 2) != 0) {
            num = 50;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return wisprMemoryApi.memoryWorkbenchEvents_0(uuid, num, str, nv0Var);
    }

    @t62("api/v1/wispr-memory/blame")
    Object getWisprMemoryBlame(@qx4("path") String str, nv0<? super n55<WisprMemoryBlameResponse>> nv0Var);

    @t62("api/v1/wispr-memory/file")
    Object getWisprMemoryFile(@qx4("path") String str, nv0<? super n55<WisprMemoryFileResponse>> nv0Var);

    @t62("api/v1/wispr-memory/versions/{version}")
    Object getWisprMemoryFileVersion(@kh4("version") int i, @qx4("path") String str, nv0<? super n55<WisprMemoryFileVersionResponse>> nv0Var);

    @t62("api/v1/wispr-memory/onboarding")
    Object getWisprMemoryOnboarding(nv0<? super n55<WisprMemoryOnboardingResponse>> nv0Var);

    @t62("api/v1/wispr-memory/runs/{run_id}")
    Object getWisprMemoryRun(@kh4("run_id") String str, nv0<? super n55<WisprMemoryRunDetailResponse>> nv0Var);

    @t62("api/v1/wispr-memory/runs/{run_id}/diff")
    Object getWisprMemoryRunDiff(@kh4("run_id") String str, @qx4("path") String str2, nv0<? super n55<WisprMemoryRunDiffResponse>> nv0Var);

    @t62("api/v1/wispr-memory/tree")
    Object getWisprMemoryTree(@qx4("prefix") String str, nv0<? super n55<WisprMemoryTreeResponse>> nv0Var);

    @lc4("api/v1/wispr-memory/debug/curator")
    Object kickOwnWisprMemoryCurator(nv0<? super n55<WisprMemoryKickResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/wispr-memory/debug/dreamer")
    Object kickOwnWisprMemoryDreamer(@s30 WisprMemoryDreamKickRequest wisprMemoryDreamKickRequest, nv0<? super n55<WisprMemoryKickResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/wispr-memory/debug/sources/{source}")
    Object kickOwnWisprMemorySource(@kh4("source") String str, @s30 WisprMemorySourceKickRequest wisprMemorySourceKickRequest, nv0<? super n55<WisprMemoryKickResponse>> nv0Var);

    @t62("api/v1/wispr-memory/artifacts")
    Object listWisprMemoryArtifacts(@qx4("cursor") String str, @qx4("limit") Integer num, @qx4("query") String str2, @qx4("kind") List<String> list, @qx4("last_seen_after") OffsetDateTime offsetDateTime, @qx4("last_seen_before") OffsetDateTime offsetDateTime2, nv0<? super n55<WisprMemoryArtifactsResponse>> nv0Var);

    @t62("api/v1/wispr-memory/versions")
    Object listWisprMemoryFileVersions(@qx4("path") String str, @qx4("before") Integer num, @qx4("limit") Integer num2, nv0<? super n55<WisprMemoryVersionsResponse>> nv0Var);

    @t62("api/v1/wispr-memory/runs")
    Object listWisprMemoryRuns(@qx4("cursor") String str, @qx4("limit") Integer num, nv0<? super n55<WisprMemoryRunsResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/wispr-memory/checkout")
    Object memoryWorkbenchCheckout(@s30 CheckoutRequest checkoutRequest, nv0<? super n55<CheckoutResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/wispr-memory/checkout")
    Object memoryWorkbenchCheckout_0(@s30 CheckoutRequest checkoutRequest, nv0<? super n55<CheckoutResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/wispr-memory/commits")
    Object memoryWorkbenchCommit(@s30 MemoryCommitRequest memoryCommitRequest, nv0<? super n55<MemoryCommitResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/wispr-memory/commits")
    Object memoryWorkbenchCommit_0(@s30 MemoryCommitRequest memoryCommitRequest, nv0<? super n55<MemoryCommitResponse>> nv0Var);

    @t62("api/v1/wispr-memory/events")
    Object memoryWorkbenchEvents(@qx4("after") UUID uuid, @qx4("limit") Integer num, @qx4("run_id") String str, nv0<? super n55<EventPage>> nv0Var);

    @t62("api/v1/wispr-memory/events")
    Object memoryWorkbenchEvents_0(@qx4("after") UUID uuid, @qx4("limit") Integer num, @qx4("run_id") String str, nv0<? super n55<EventPage>> nv0Var);

    @t62("api/v1/wispr-memory/events/{event_id}/explain")
    Object memoryWorkbenchExplain(@kh4("event_id") UUID uuid, @qx4("agent") String str, nv0<? super n55<EventExplanation>> nv0Var);

    @t62("api/v1/wispr-memory/events/{event_id}/explain")
    Object memoryWorkbenchExplain_0(@kh4("event_id") UUID uuid, @qx4("agent") String str, nv0<? super n55<EventExplanation>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/wispr-memory/grep")
    Object memoryWorkbenchGrep(@s30 GrepRequest grepRequest, nv0<? super n55<GrepResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/wispr-memory/grep")
    Object memoryWorkbenchGrep_0(@s30 GrepRequest grepRequest, nv0<? super n55<GrepResponse>> nv0Var);

    @lc4("api/v1/wispr-memory/debug/reset")
    Object resetOwnWisprMemory(nv0<? super n55<WisprMemoryResetResponse>> nv0Var);

    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/wispr-memory/search")
    Object searchWisprMemory(@s30 WisprMemorySearchRequest wisprMemorySearchRequest, nv0<? super n55<WisprMemorySearchResponse>> nv0Var);

    @lc4("api/v1/wispr-memory/onboarding/start")
    Object startWisprMemoryOnboarding(nv0<? super n55<WisprMemoryOnboardingResponse>> nv0Var);
}
