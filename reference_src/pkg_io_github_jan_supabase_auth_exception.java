// Package bundle: io.github.jan.supabase.auth.exception (4 classes)

// ============================================================
// CLASS: io.github.jan.supabase.auth.exception.AuthErrorCode
// ============================================================
package io.github.jan.supabase.auth.exception;

public final class AuthErrorCode extends Enum {
    public static final w86 e;
    public static final AuthErrorCode[] i;
    public static final qm1 v;
    public final String d;

    static <clinit>() {
        new AuthErrorCode("UnexpectedFailure", 0, "unexpected_failure");
        new AuthErrorCode("ValidationFailed", 1, "validation_failed");
        new AuthErrorCode("BadJson", 2, "bad_json");
        new AuthErrorCode("EmailExists", 3, "email_exists");
        new AuthErrorCode("PhoneExists", 4, "phone_exists");
        new AuthErrorCode("BadJwt", 5, "bad_jwt");
        new AuthErrorCode("NotAdmin", 6, "not_admin");
        new AuthErrorCode("NoAuthorization", 7, "no_authorization");
        new AuthErrorCode("UserNotFound", 8, "user_not_found");
        new AuthErrorCode("SessionNotFound", 9, "session_not_found");
        new AuthErrorCode("SessionExpired", 10, "session_expired");
        new AuthErrorCode("RefreshTokenNotFound", 11, "refresh_token_not_found");
        new AuthErrorCode("RefreshTokenAlreadyUsed", 12, "refresh_token_already_used");
        new AuthErrorCode("FlowStateNotFound", 13, "flow_state_not_found");
        new AuthErrorCode("FlowStateExpired", 14, "flow_state_expired");
        new AuthErrorCode("SignupDisabled", 15, "signup_disabled");
        new AuthErrorCode("UserBanned", 16, "user_banned");
        new AuthErrorCode("ProviderEmailNeedsVerification", 17, "provider_email_needs_verification");
        new AuthErrorCode("InviteNotFound", 18, "invite_not_found");
        new AuthErrorCode("BadOauthState", 19, "bad_oauth_state");
        new AuthErrorCode("BadOauthCallback", 20, "bad_oauth_callback");
        new AuthErrorCode("OauthProviderNotSupported", 21, "oauth_provider_not_supported");
        new AuthErrorCode("UnexpectedAudience", 22, "unexpected_audience");
        new AuthErrorCode("SingleIdentityNotDeletable", 23, "single_identity_not_deletable");
        new AuthErrorCode("EmailConflictIdentityNotDeletable", 24, "email_conflict_identity_not_deletable");
        new AuthErrorCode("IdentityAlreadyExists", 25, "identity_already_exists");
        new AuthErrorCode("EmailProviderDisabled", 26, "email_provider_disabled");
        new AuthErrorCode("PhoneProviderDisabled", 27, "phone_provider_disabled");
        new AuthErrorCode("TooManyEnrolledMfaFactors", 28, "too_many_enrolled_mfa_factors");
        new AuthErrorCode("MfaFactorNameConflict", 29, "mfa_factor_name_conflict");
        new AuthErrorCode("MfaFactorNotFound", 30, "mfa_factor_not_found");
        new AuthErrorCode("MfaIpAddressMismatch", 31, "mfa_ip_address_mismatch");
        new AuthErrorCode("MfaChallengeExpired", 32, "mfa_challenge_expired");
        new AuthErrorCode("MfaVerificationFailed", 33, "mfa_verification_failed");
        new AuthErrorCode("MfaVerificationRejected", 34, "mfa_verification_rejected");
        new AuthErrorCode("InsufficientAal", 35, "insufficient_aal");
        new AuthErrorCode("CaptchaFailed", 36, "captcha_failed");
        new AuthErrorCode("SamlProviderDisabled", 37, "saml_provider_disabled");
        new AuthErrorCode("ManualLinkingDisabled", 38, "manual_linking_disabled");
        new AuthErrorCode("SmsSendFailed", 39, "sms_send_failed");
        new AuthErrorCode("EmailNotConfirmed", 40, "email_not_confirmed");
        new AuthErrorCode("PhoneNotConfirmed", 41, "phone_not_confirmed");
        new AuthErrorCode("ReauthNonceMissing", 42, "reauth_nonce_missing");
        new AuthErrorCode("SamlRelayStateNotFound", 43, "saml_relay_state_not_found");
        new AuthErrorCode("SamlRelayStateExpired", 44, "saml_relay_state_expired");
        new AuthErrorCode("SamlIdpNotFound", 45, "saml_idp_not_found");
        new AuthErrorCode("SamlAssertionNoUserId", 46, "saml_assertion_no_user_id");
        new AuthErrorCode("SamlAssertionNoEmail", 47, "saml_assertion_no_email");
        new AuthErrorCode("UserAlreadyExists", 48, "user_already_exists");
        new AuthErrorCode("SsoProviderNotFound", 49, "sso_provider_not_found");
        new AuthErrorCode("SamlMetadataFetchFailed", 50, "saml_metadata_fetch_failed");
        new AuthErrorCode("SamlIdpAlreadyExists", 51, "saml_idp_already_exists");
        new AuthErrorCode("SsoDomainAlreadyExists", 52, "sso_domain_already_exists");
        new AuthErrorCode("SamlEntityIdMismatch", 53, "saml_entity_id_mismatch");
        new AuthErrorCode("Conflict", 54, "conflict");
        new AuthErrorCode("ProviderDisabled", 55, "provider_disabled");
        new AuthErrorCode("UserSsoManaged", 56, "user_sso_managed");
        new AuthErrorCode("ReauthenticationNeeded", 57, "reauthentication_needed");
        new AuthErrorCode("SamePassword", 58, "same_password");
        new AuthErrorCode("ReauthenticationNotValid", 59, "reauthentication_not_valid");
        new AuthErrorCode("OtpExpired", 60, "otp_expired");
        new AuthErrorCode("OtpDisabled", 61, "otp_disabled");
        new AuthErrorCode("IdentityNotFound", 62, "identity_not_found");
        new AuthErrorCode("WeakPassword", 63, "weak_password");
        new AuthErrorCode("OverRequestRateLimit", 64, "over_request_rate_limit");
        new AuthErrorCode("OverEmailSendRateLimit", 65, "over_email_send_rate_limit");
        new AuthErrorCode("OverSmsSendRateLimit", 66, "over_sms_send_rate_limit");
        new AuthErrorCode("BadCodeVerifier", 67, "bad_code_verifier");
        new AuthErrorCode("InvalidCredentials", 68, "invalid_credentials");
        new AuthErrorCode("EmailAddressNotAuthorized", 69, "email_address_not_authorized");
        new AuthErrorCode("AnonymousProviderDisabled", 70, "anonymous_provider_disabled");
        new AuthErrorCode("HookTimeout", 71, "hook_timeout");
        new AuthErrorCode("HookTimeoutAfterRetry", 72, "hook_timeout_after_retry");
        new AuthErrorCode("HookPayloadOverSizeLimit", 73, "hook_payload_over_size_limit");
        new AuthErrorCode("HookPayloadInvalidContentType", 74, "hook_payload_invalid_content_type");
        new AuthErrorCode("RequestTimeout", 75, "request_timeout");
        new AuthErrorCode("MfaPhoneEnrollDisabled", 76, "mfa_phone_enroll_not_enabled");
        new AuthErrorCode("MfaPhoneVerifyDisabled", 77, "mfa_phone_verify_not_enabled");
        new AuthErrorCode("MfaTotpEnrollDisabled", 78, "mfa_totp_enroll_not_enabled");
        new AuthErrorCode("MfaTotpVerifyDisabled", 79, "mfa_totp_verify_not_enabled");
        new AuthErrorCode("MfaWebAuthnEnrollDisabled", 80, "mfa_webauthn_enroll_not_enabled");
        new AuthErrorCode("MfaWebAuthnVerifyDisabled", 81, "mfa_webauthn_verify_not_enabled");
        new AuthErrorCode("MfaVerifiedFactorExists", 82, "mfa_verified_factor_exists");
        new AuthErrorCode("EmailAddressInvalid", 83, "email_address_invalid");
        new AuthErrorCode("Web3ProviderDisabled", 84, "web3_provider_disabled");
        new AuthErrorCode("Web3UnsupportedChain", 85, "web3_unsupported_chain");
        i = AuthErrorCode.<init>(..);
        a.a(AuthErrorCode.<init>(..));
        v = a.a(..);
        new w86(16);
        e = new w86(..);
        return;
    }

    public AuthErrorCode(String p0, int p1, String p2) {
        new Enum(p0, p1);
        d = p2;
        return;
    }

    public static AuthErrorCode valueOf(String p0) {
        Enum.valueOf(AuthErrorCode.class, p0);
        return Enum.valueOf(..);
    }

    public static AuthErrorCode[] values() {
        AuthErrorCode.i.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.exception.AuthRestException
// ============================================================
package io.github.jan.supabase.auth.exception;

public class AuthRestException extends RestException {
    public AuthRestException(String p0, String p1, a31 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new StringBuilder();
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append(": ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        new RestException(p0, StringBuilder.toString(..), p2);
        AuthErrorCode.e.getClass();
        AuthErrorCode.v.iterator();
      L_2d:
        c1.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_43;
        c1.iterator(..).next();
        d.equals(p0);
        if (if-eqz(Object.equals(..))) goto L_2d;
      L_43:
      L_44:
        return;
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.exception.AuthSessionMissingException
// ============================================================
package io.github.jan.supabase.auth.exception;

public final class AuthSessionMissingException extends AuthRestException {
}


// ============================================================
// CLASS: io.github.jan.supabase.auth.exception.AuthWeakPasswordException
// ============================================================
package io.github.jan.supabase.auth.exception;

public final class AuthWeakPasswordException extends AuthRestException {
}

