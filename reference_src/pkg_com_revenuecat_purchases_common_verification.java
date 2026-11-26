// Package bundle: com.revenuecat.purchases.common.verification (20 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.DefaultSignatureVerifier
// ============================================================
package com.revenuecat.purchases.common.verification;

public final class DefaultSignatureVerifier {
    public static final DefaultSignatureVerifier$Companion Companion = null;
    private static final String DEFAULT_PUBLIC_KEY = "UC1upXWg5QVmyOSwozp755xLqquBKjjU+di6U8QhMlM=";
    private final yi1 verifier;

    static <clinit>() {
        new DefaultSignatureVerifier$Companion(0);
        Companion = new DefaultSignatureVerifier$Companion(..);
        return;
    }

    public DefaultSignatureVerifier(String p0) {
        p0.getClass();
        Base64.decode(p0, 0);
        Base64.decode(..).getClass();
        new DefaultSignatureVerifier(Base64.decode(..));
        return;
    }

    public DefaultSignatureVerifier(String p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_6;
      L_6:
        new DefaultSignatureVerifier("UC1upXWg5QVmyOSwozp755xLqquBKjjU+di6U8QhMlM=");
        return;
    }

    public DefaultSignatureVerifier(byte[] p0) {
        p0.getClass();
        new Object();
        new Object();
        TinkFipsUtil$AlgorithmFipsCompatibility.b();
        if (if-eqz(TinkFipsUtil$AlgorithmFipsCompatibility.b(..))) goto L_38;
        if (if-ne(TinkFipsUtil$AlgorithmFipsCompatibility.b(..), 32)) goto L_31;
        new Object();
        a = v3;
        System.arraycopy(p0, 0, v3, 0, TinkFipsUtil$AlgorithmFipsCompatibility.b(..));
        VarHandle.storeStoreFence();
        a = new Object(..);
        VarHandle.storeStoreFence();
        verifier = new Object(..);
        return;
      L_31:
        ra0.j("Given public key's length is not 32.");
        throw 0;
      L_38:
        new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
        new IllegalStateException(new GeneralSecurityException(..));
        throw new IllegalStateException(..);
    }

    public boolean verify(byte[] p0, byte[] p1) {
        p0.getClass();
        p1.getClass();
        yi1.a(p0, p1);
        return 1;
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.IntermediateSignatureHelper
// ============================================================
package com.revenuecat.purchases.common.verification;

public final class IntermediateSignatureHelper {
    private final SignatureVerifier rootSignatureVerifier;

    public IntermediateSignatureHelper(SignatureVerifier p0) {
        p0.getClass();
        new Object();
        rootSignatureVerifier = p0;
        return;
    }

    private final Date getIntermediateKeyExpirationDate(byte[] p0) {
        IntExtensionsKt.fromLittleEndianBytes(op2.a, p0);
        dd0.k0(IntExtensionsKt.fromLittleEndianBytes(..), DurationUnit.B);
        xh1.e(dd0.k0(..), DurationUnit.B);
        new Date(xh1.e(..), DurationUnit.B);
        return new Date(..);
    }

    public final Result createIntermediateKeyVerifierIfVerified(Signature p0) {
        p0.getClass();
        p0.getIntermediateKeyExpiration();
        p0.getIntermediateKey();
        vp.p(Signature.getIntermediateKeyExpiration(..), Signature.getIntermediateKey(..));
        p0.getIntermediateKeySignature();
        rootSignatureVerifier.verify(Signature.getIntermediateKeySignature(..), vp.p(..));
        if (if-nez(SignatureVerifier.verify(..))) goto L_2a;
        new PurchasesError(PurchasesErrorCode.SignatureVerificationError, "Error verifying intermediate key.");
        new Result$Error(new PurchasesError(..));
        return new Result$Error(..);
      L_2a:
        new PurchasesError(..).getIntermediateKeyExpiration();
        new Result$Error(..).getIntermediateKeyExpirationDate(Signature.getIntermediateKeyExpiration(..));
        new Date();
        Date.before(new Date(..));
        if (if-eqz(Date.before(..))) goto L_58;
        new StringBuilder("Intermediate key expired at ");
        new StringBuilder(..).append(IntermediateSignatureHelper.getIntermediateKeyExpirationDate(..));
        new StringBuilder(..).toString();
        new PurchasesError(PurchasesErrorCode.SignatureVerificationError, StringBuilder.toString(..));
        new Result$Error(new PurchasesError(..));
        return new Result$Error(..);
      L_58:
        new Result$Error(..).getIntermediateKey();
        new DefaultSignatureVerifier(Signature.getIntermediateKey(..));
        new Result$Success(new DefaultSignatureVerifier(..));
        return new Result$Success(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.InvalidSignatureSizeException
// ============================================================
package com.revenuecat.purchases.common.verification;

public final class InvalidSignatureSizeException extends Exception {
    public InvalidSignatureSizeException(String p0) {
        p0.getClass();
        new Exception(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.Signature
// ============================================================
package com.revenuecat.purchases.common.verification;

public final class Signature {
    public static final Signature$Companion Companion;
    private final byte[] intermediateKey;
    private final byte[] intermediateKeyExpiration;
    private final byte[] intermediateKeySignature;
    private final byte[] payload;
    private final byte[] salt;

    static <clinit>() {
        new Signature$Companion(0);
        Companion = new Signature$Companion(..);
        return;
    }

    public Signature(byte[] p0, byte[] p1, byte[] p2, byte[] p3, byte[] p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new Object();
        intermediateKey = p0;
        intermediateKeyExpiration = p1;
        intermediateKeySignature = p2;
        salt = p3;
        payload = p4;
        return;
    }

    public static Signature copy$default(Signature p0, byte[] p1, byte[] p2, byte[] p3, byte[] p4, byte[] p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_c;
      L_c:
        if (if-eqz(p7)) goto L_12;
      L_12:
        if (if-eqz(p7)) goto L_18;
      L_18:
        if (if-eqz(p6)) goto L_1e;
      L_1e:
        p0.copy(intermediateKey, intermediateKeyExpiration, intermediateKeySignature, salt, payload);
        return Signature.copy(..);
    }

    public final byte[] component1() {
        return intermediateKey;
    }

    public final byte[] component2() {
        return intermediateKeyExpiration;
    }

    public final byte[] component3() {
        return intermediateKeySignature;
    }

    public final byte[] component4() {
        return salt;
    }

    public final byte[] component5() {
        return payload;
    }

    public final Signature copy(byte[] p0, byte[] p1, byte[] p2, byte[] p3, byte[] p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new Signature(p0, p1, p2, p3, p4);
        return new Signature(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_b;
        p0.getClass();
      L_b:
      L_c:
        Signature.class.equals(0);
        if (if-nez(Object.equals(..))) goto L_16;
        return 0;
      L_16:
        p0.getClass();
        Arrays.equals(intermediateKey, intermediateKey);
        if (if-nez(Arrays.equals(..))) goto L_26;
        return 0;
      L_26:
        Arrays.equals(intermediateKeyExpiration, intermediateKeyExpiration);
        if (if-nez(Arrays.equals(..))) goto L_31;
        return 0;
      L_31:
        Arrays.equals(intermediateKeySignature, intermediateKeySignature);
        if (if-nez(Arrays.equals(..))) goto L_3c;
        return 0;
      L_3c:
        Arrays.equals(salt, salt);
        if (if-nez(Arrays.equals(..))) goto L_47;
        return 0;
      L_47:
        Arrays.equals(payload, payload);
        if (if-nez(Arrays.equals(..))) goto L_52;
        return 0;
      L_52:
        return 1;
    }

    public final byte[] getIntermediateKey() {
        return intermediateKey;
    }

    public final byte[] getIntermediateKeyExpiration() {
        return intermediateKeyExpiration;
    }

    public final byte[] getIntermediateKeySignature() {
        return intermediateKeySignature;
    }

    public final byte[] getPayload() {
        return payload;
    }

    public final byte[] getSalt() {
        return salt;
    }

    public int hashCode() {
        Arrays.hashCode(intermediateKey);
        Arrays.hashCode(intermediateKeyExpiration);
        Arrays.hashCode(intermediateKeySignature);
        Arrays.hashCode(salt);
        Arrays.hashCode(payload);
        return Arrays.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Signature(intermediateKey=");
        Arrays.toString(intermediateKey);
        new StringBuilder(..).append(Arrays.toString(..));
        new StringBuilder(..).append(", intermediateKeyExpiration=");
        Arrays.toString(intermediateKeyExpiration);
        new StringBuilder(..).append(Arrays.toString(..));
        new StringBuilder(..).append(", intermediateKeySignature=");
        Arrays.toString(intermediateKeySignature);
        new StringBuilder(..).append(Arrays.toString(..));
        new StringBuilder(..).append(", salt=");
        Arrays.toString(salt);
        new StringBuilder(..).append(Arrays.toString(..));
        new StringBuilder(..).append(", payload=");
        Arrays.toString(payload);
        new StringBuilder(..).append(Arrays.toString(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.SignatureKt
// ============================================================
package com.revenuecat.purchases.common.verification;

public final class SignatureKt {
    public static final byte[] access$copyOf(byte[] p0, Signature$Component p1) {
        SignatureKt.copyOf(p0, p1);
        return SignatureKt.copyOf(..);
    }

    private static final byte[] copyOf(byte[] p0, Signature$Component p1) {
        p1.getStartByte();
        p1.getEndByte();
        vp.k(p0, Signature$Component.getStartByte(..), Signature$Component.getEndByte(..));
        return vp.k(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.SignatureVerificationException
// ============================================================
package com.revenuecat.purchases.common.verification;

public final class SignatureVerificationException extends Exception {
    public SignatureVerificationException(String p0) {
        p0.getClass();
        new StringBuilder("Failed signature verification for request with path ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        new Exception(StringBuilder.toString(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.SignatureVerificationMode
// ============================================================
package com.revenuecat.purchases.common.verification;

public abstract class SignatureVerificationMode {
    public static final SignatureVerificationMode$Companion Companion;

    static <clinit>() {
        new SignatureVerificationMode$Companion(0);
        Companion = new SignatureVerificationMode$Companion(..);
        return;
    }

    private SignatureVerificationMode() {
        new Object();
        return;
    }

    public SignatureVerificationMode(DefaultConstructorMarker p0) {
        new SignatureVerificationMode();
        return;
    }

    public IntermediateSignatureHelper getIntermediateSignatureHelper() {
        if (if-eqz(v0)) goto L_6;
        return 0;
      L_6:
        if (if-eqz(v0)) goto L_11;
        0.getIntermediateSignatureHelper();
        return SignatureVerificationMode$Informational.getIntermediateSignatureHelper(..);
      L_11:
        if (if-eqz(v0)) goto L_1c;
        SignatureVerificationMode$Enforced.getIntermediateSignatureHelper();
        return SignatureVerificationMode$Enforced.getIntermediateSignatureHelper(..);
      L_1c:
        ra0.d();
        return 0;
    }

    public final boolean getShouldVerify() {
        Object.equals(SignatureVerificationMode$Disabled.INSTANCE);
        if (if-eqz(Object.equals(..))) goto L_a;
        return 0;
      L_a:
        if (if-eqz(Object.equals(..))) goto L_11;
      L_11:
      L_13:
        if (if-eqz(1)) goto L_16;
        return 1;
      L_16:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.SignatureVerifier
// ============================================================
package com.revenuecat.purchases.common.verification;

public abstract class SignatureVerifier {
    public abstract boolean verify(byte[] p0, byte[] p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.SigningManager
// ============================================================
package com.revenuecat.purchases.common.verification;

public final class SigningManager {
    private static final SigningManager$Companion Companion = null;
    public static final int NONCE_BYTES_SIZE = 12;
    public static final String POST_PARAMS_ALGORITHM = "sha256";
    public static final byte POST_PARAMS_SEPARATOR;
    private final String apiKey;
    private final AppConfig appConfig;
    private final SignatureVerificationMode signatureVerificationMode;

    static <clinit>() {
        new SigningManager$Companion(0);
        Companion = new SigningManager$Companion(..);
        return;
    }

    public SigningManager(SignatureVerificationMode p0, AppConfig p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        signatureVerificationMode = p0;
        appConfig = p1;
        apiKey = p2;
        return;
    }

    public final String createRandomNonce() {
        new SecureRandom();
        new SecureRandom(..).nextBytes(12);
        Base64.encode(12, 0);
        Base64.encode(..).getClass();
        new String(Base64.encode(..), Charsets.UTF_8);
        StringsKt.h0(new String(..));
        StringsKt.h0(..).toString();
        return Object.toString(..);
    }

    public final String getPostParamsForSigningHeaderIfNeeded(Endpoint p0, List p1) {
        p0.getClass();
        if (if-eqz(p1)) goto L_a6;
        p1.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_e;
      L_e:
        SigningManager.shouldVerifyEndpoint(p0);
        if (if-eqz(SigningManager.shouldVerifyEndpoint(..))) goto L_a6;
        MessageDigest.getInstance("SHA-256");
        ok0.p(p1, 10);
        new ArrayList(ok0.p(..));
        p1.iterator();
      L_2b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5b;
        Iterable.iterator(..).next();
        if (if-ltz(0)) goto L_57;
        if (if-lez(0)) goto L_40;
        MessageDigest.getInstance(..).update(0);
      L_40:
        e.getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        MessageDigest.getInstance(..).update(String.getBytes(..));
        new ArrayList(..).add(Unit.a);
      L_57:
        b.o();
        throw 0;
      L_5b:
        MessageDigest.getInstance(..).digest();
        MessageDigest.digest(..).getClass();
      L_65:
        if (if-ge(0, new ArrayList(..))) goto L_83;
        Byte.valueOf(Iterable.iterator(..));
        Arrays.copyOf(v1, 1);
        String.format("%02x", Arrays.copyOf(..));
        "".concat(String.format(..));
      L_83:
        CollectionsKt.S(p1, ",", 0, 0, SigningManager$getPostParamsForSigningHeaderIfNeeded$header$1.INSTANCE, 30);
        b.j(v9);
        CollectionsKt.S(b.j(..), ":", 0, 0, 0, 62);
        return CollectionsKt.S(..);
      L_a6:
        return b.j(..);
    }

    public final SignatureVerificationMode getSignatureVerificationMode() {
        return signatureVerificationMode;
    }

    public final boolean shouldVerifyEndpoint(Endpoint p0) {
        p0.getClass();
        p0.getSupportsSignatureVerification();
        if (if-eqz(Endpoint.getSupportsSignatureVerification(..))) goto L_13;
        signatureVerificationMode.getShouldVerify();
        if (if-eqz(SignatureVerificationMode.getShouldVerify(..))) goto L_13;
        return 1;
      L_13:
        return 0;
    }

    public final VerificationResult verifyResponse(String p0, String p1, String p2, byte[] p3, String p4, String p5, String p6) {
        p0.getClass();
        appConfig.getForceSigningErrors();
        if (if-eqz(AppConfig.getForceSigningErrors(..))) goto L_40;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("Forcing signing error for request with path: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_3d:
        return VerificationResult.FAILED;
      L_40:
        signatureVerificationMode.getIntermediateSignatureHelper();
        if (if-nez(SignatureVerificationMode.getIntermediateSignatureHelper(..))) goto L_4b;
        return VerificationResult.NOT_REQUESTED;
      L_4b:
        if (if-nez(LogWrapperKt.getCurrentLogHandler(..))) goto L_69;
        LogWrapperKt.getCurrentLogHandler();
        Arrays.copyOf(v0, 1);
        String.format("Verification: Request to '%s' requires a signature but none provided.", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), 0);
        return VerificationResult.FAILED;
      L_69:
        if (if-nez(p4)) goto L_83;
        LogWrapperKt.getCurrentLogHandler();
        Arrays.copyOf(v0, 1);
        String.format("Verification: Request to '%s' requires a request time but none provided.", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), 0);
        return VerificationResult.FAILED;
      L_83:
        if (if-nez(p3)) goto L_9f;
        if (if-nez(p5)) goto L_9f;
        LogWrapperKt.getCurrentLogHandler();
        Arrays.copyOf(v0, 1);
        String.format("Verification: Request to '%s' requires a body or etag but none provided.", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), 0);
        return VerificationResult.FAILED;
      L_9f:
        Signature.Companion.fromString$purchases_defaultsRelease(String.format(..));
        IntermediateSignatureHelper.createIntermediateKeyVerifierIfVerified(Signature$Companion.fromString$purchases_defaultsRelease(..));
        if (if-eqz("Verification: Request to '%s' requires a body or etag but none provided.")) goto L_d2;
        LogWrapperKt.getCurrentLogHandler();
        Result$Error.getValue();
        Result$Error.getValue(..).getUnderlyingErrorMessage();
        Arrays.copyOf(v0, 2);
        String.format("Verification: Request to '%s' provided an intermediate key that did not verify correctly. Reason %s", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), 0);
        return VerificationResult.FAILED;
      L_d2:
        if (if-eqz("Verification: Request to '%s' provided an intermediate key that did not verify correctly. Reason %s")) goto L_149;
        String.format(..).getValue();
        Signature.getSalt();
        new SigningManager$Parameters(Signature.getSalt(..), apiKey, p2, p0, p6, p4, p5, p3);
        Signature.getPayload();
        new SigningManager$Parameters(..).toSignatureToVerify();
        Result$Success.getValue(..).verify(Signature.getPayload(..), SigningManager$Parameters.toSignatureToVerify(..));
        if (if-eqz(SignatureVerifier.verify(..))) goto L_131;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_12e;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        Arrays.copyOf(v1, 1);
        String.format("Verification: Request to '%s' verified successfully.", Arrays.copyOf(..));
        LogHandler.v(db0.g(..), String.format(..));
      L_12e:
        return VerificationResult.VERIFIED;
      L_131:
        LogWrapperKt.getCurrentLogHandler();
        Arrays.copyOf(v0, 1);
        String.format("Verification: Request to '%s' failed verification.", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), 0);
        return VerificationResult.FAILED;
      L_149:
        ra0.d();
        return 0;
        LogWrapperKt.getCurrentLogHandler();
        String.format(..).getMessage();
        Arrays.copyOf(v15, "Verification: Request to '%s' verified successfully.");
        String.format("Verification: Request to '%s' has signature with wrong size. '%s'", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), 0);
        return VerificationResult.FAILED;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.DefaultSignatureVerifier$Companion
// ============================================================
package com.revenuecat.purchases.common.verification;

public final class DefaultSignatureVerifier$Companion {
    private DefaultSignatureVerifier$Companion() {
        new Object();
        return;
    }

    public DefaultSignatureVerifier$Companion(DefaultConstructorMarker p0) {
        new DefaultSignatureVerifier$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.Signature$Companion
// ============================================================
package com.revenuecat.purchases.common.verification;

public final class Signature$Companion {
    private Signature$Companion() {
        new Object();
        return;
    }

    public Signature$Companion(DefaultConstructorMarker p0) {
        new Signature$Companion();
        return;
    }

    public final Signature fromString$purchases_defaultsRelease(String p0) {
        p0.getClass();
        Base64.decode(p0, 0);
        Signature$Component.Companion.getTotalSize();
        if (if-ne(v0, Signature$Component$Companion.getTotalSize(..))) goto L_35;
        SignatureKt.access$copyOf(Base64.decode(..), Signature$Component.INTERMEDIATE_KEY);
        SignatureKt.access$copyOf(Base64.decode(..), Signature$Component.INTERMEDIATE_KEY_EXPIRATION);
        SignatureKt.access$copyOf(Base64.decode(..), Signature$Component.INTERMEDIATE_KEY_SIGNATURE);
        SignatureKt.access$copyOf(Base64.decode(..), Signature$Component.SALT);
        SignatureKt.access$copyOf(Base64.decode(..), Signature$Component.PAYLOAD);
        new Signature(SignatureKt.access$copyOf(..), SignatureKt.access$copyOf(..), SignatureKt.access$copyOf(..), SignatureKt.access$copyOf(..), SignatureKt.access$copyOf(..));
        return new Signature(..);
      L_35:
        sx2.u(Signature$Component.PAYLOAD, "Invalid signature size. Expected ", ", got ");
        db0.m(sx2.u(..), Base64.decode(..), " bytes");
        new InvalidSignatureSizeException(db0.m(..));
        throw new InvalidSignatureSizeException(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.Signature$Component
// ============================================================
package com.revenuecat.purchases.common.verification;

public final class Signature$Component extends Enum {
    private static final Signature$Component[] $VALUES;
    public static final Signature$Component$Companion Companion;
    public static final Signature$Component INTERMEDIATE_KEY;
    public static final Signature$Component INTERMEDIATE_KEY_EXPIRATION;
    public static final Signature$Component INTERMEDIATE_KEY_SIGNATURE;
    public static final Signature$Component PAYLOAD;
    public static final Signature$Component SALT;
    private final int size;

    private static final Signature$Component[] $values() {
        return v0;
    }

    static <clinit>() {
        new Signature$Component("INTERMEDIATE_KEY", 0, 32);
        INTERMEDIATE_KEY = new Signature$Component(..);
        new Signature$Component("INTERMEDIATE_KEY_EXPIRATION", 1, 4);
        INTERMEDIATE_KEY_EXPIRATION = new Signature$Component(..);
        new Signature$Component("INTERMEDIATE_KEY_SIGNATURE", 2, 64);
        INTERMEDIATE_KEY_SIGNATURE = new Signature$Component(..);
        new Signature$Component("SALT", 3, 16);
        SALT = new Signature$Component(..);
        new Signature$Component("PAYLOAD", 4, 64);
        PAYLOAD = new Signature$Component(..);
        Signature$Component.$values();
        $VALUES = Signature$Component.$values(..);
        new Signature$Component$Companion(0);
        Companion = new Signature$Component$Companion(..);
        return;
    }

    private Signature$Component(String p0, int p1, int p2) {
        new Enum(p0, p1);
        size = p2;
        return;
    }

    public static Signature$Component valueOf(String p0) {
        Enum.valueOf(Signature$Component.class, p0);
        return Enum.valueOf(..);
    }

    public static Signature$Component[] values() {
        Signature$Component.$VALUES.clone();
        return Object.clone(..);
    }

    public final int getEndByte() {
        Signature$Component.getStartByte();
        return Signature$Component.getStartByte(..);
    }

    public final int getSize() {
        return size;
    }

    public final int getStartByte() {
        Signature$Component.values();
        Enum.ordinal();
        vp.l(Signature$Component.values(..), 0, Enum.ordinal(..));
      L_f:
        if (if-ge(0, Signature$Component.values(..))) goto L_1b;
      L_1b:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.Signature$Component$Companion
// ============================================================
package com.revenuecat.purchases.common.verification;

public final class Signature$Component$Companion {
    private Signature$Component$Companion() {
        new Object();
        return;
    }

    public Signature$Component$Companion(DefaultConstructorMarker p0) {
        new Signature$Component$Companion();
        return;
    }

    public final int getTotalSize() {
        Signature$Component.values();
      L_7:
        if (if-ge(0, v0)) goto L_13;
        Signature$Component.getSize();
      L_13:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.SignatureVerificationMode$Companion
// ============================================================
package com.revenuecat.purchases.common.verification;

public final class SignatureVerificationMode$Companion {
    private SignatureVerificationMode$Companion() {
        new Object();
        return;
    }

    public SignatureVerificationMode$Companion(DefaultConstructorMarker p0) {
        new SignatureVerificationMode$Companion();
        return;
    }

    public static final IntermediateSignatureHelper access$createIntermediateSignatureHelper(SignatureVerificationMode$Companion p0) {
        p0.createIntermediateSignatureHelper();
        return SignatureVerificationMode$Companion.createIntermediateSignatureHelper(..);
    }

    private final IntermediateSignatureHelper createIntermediateSignatureHelper() {
        new DefaultSignatureVerifier(0, 1, 0);
        new IntermediateSignatureHelper(new DefaultSignatureVerifier(..));
        return new IntermediateSignatureHelper(..);
    }

    public static SignatureVerificationMode fromEntitlementVerificationMode$default(SignatureVerificationMode$Companion p0, EntitlementVerificationMode p1, SignatureVerifier p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        p0.fromEntitlementVerificationMode(p1, 0);
        return SignatureVerificationMode$Companion.fromEntitlementVerificationMode(..);
    }

    public final SignatureVerificationMode fromEntitlementVerificationMode(EntitlementVerificationMode p0, SignatureVerifier p1) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(SignatureVerificationMode$Companion$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_28;
        if (if-ne(SignatureVerificationMode$Companion$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_24;
        if (if-nez(p1)) goto L_1d;
        new DefaultSignatureVerifier(0, 1, 0);
      L_1d:
        new IntermediateSignatureHelper(new DefaultSignatureVerifier(..));
        new SignatureVerificationMode$Informational(new IntermediateSignatureHelper(..));
        return new SignatureVerificationMode$Informational(..);
      L_24:
        ra0.d();
        return 0;
      L_28:
        return SignatureVerificationMode$Disabled.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.SignatureVerificationMode$Disabled
// ============================================================
package com.revenuecat.purchases.common.verification;

public final class SignatureVerificationMode$Disabled extends SignatureVerificationMode {
    public static final SignatureVerificationMode$Disabled INSTANCE;

    static <clinit>() {
        new SignatureVerificationMode$Disabled();
        INSTANCE = new SignatureVerificationMode$Disabled(..);
        return;
    }

    private SignatureVerificationMode$Disabled() {
        new SignatureVerificationMode(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.SignatureVerificationMode$Enforced
// ============================================================
package com.revenuecat.purchases.common.verification;

public final class SignatureVerificationMode$Enforced extends SignatureVerificationMode {
    private final IntermediateSignatureHelper intermediateSignatureHelper;

    public SignatureVerificationMode$Enforced() {
        new SignatureVerificationMode$Enforced(0, 1, 0);
        return;
    }

    public SignatureVerificationMode$Enforced(IntermediateSignatureHelper p0) {
        p0.getClass();
        new SignatureVerificationMode(0);
        intermediateSignatureHelper = p0;
        return;
    }

    public SignatureVerificationMode$Enforced(IntermediateSignatureHelper p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_a;
        SignatureVerificationMode$Companion.access$createIntermediateSignatureHelper(SignatureVerificationMode.Companion);
      L_a:
        new SignatureVerificationMode$Enforced(SignatureVerificationMode$Companion.access$createIntermediateSignatureHelper(..));
        return;
    }

    public static SignatureVerificationMode$Enforced copy$default(SignatureVerificationMode$Enforced p0, IntermediateSignatureHelper p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(intermediateSignatureHelper);
        return SignatureVerificationMode$Enforced.copy(..);
    }

    public final IntermediateSignatureHelper component1() {
        return intermediateSignatureHelper;
    }

    public final SignatureVerificationMode$Enforced copy(IntermediateSignatureHelper p0) {
        p0.getClass();
        new SignatureVerificationMode$Enforced(p0);
        return new SignatureVerificationMode$Enforced(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(intermediateSignatureHelper, intermediateSignatureHelper);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public IntermediateSignatureHelper getIntermediateSignatureHelper() {
        return intermediateSignatureHelper;
    }

    public int hashCode() {
        intermediateSignatureHelper.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Enforced(intermediateSignatureHelper=");
        new StringBuilder(..).append(intermediateSignatureHelper);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.SignatureVerificationMode$Informational
// ============================================================
package com.revenuecat.purchases.common.verification;

public final class SignatureVerificationMode$Informational extends SignatureVerificationMode {
    private final IntermediateSignatureHelper intermediateSignatureHelper;

    public SignatureVerificationMode$Informational() {
        new SignatureVerificationMode$Informational(0, 1, 0);
        return;
    }

    public SignatureVerificationMode$Informational(IntermediateSignatureHelper p0) {
        p0.getClass();
        new SignatureVerificationMode(0);
        intermediateSignatureHelper = p0;
        return;
    }

    public SignatureVerificationMode$Informational(IntermediateSignatureHelper p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_a;
        SignatureVerificationMode$Companion.access$createIntermediateSignatureHelper(SignatureVerificationMode.Companion);
      L_a:
        new SignatureVerificationMode$Informational(SignatureVerificationMode$Companion.access$createIntermediateSignatureHelper(..));
        return;
    }

    public static SignatureVerificationMode$Informational copy$default(SignatureVerificationMode$Informational p0, IntermediateSignatureHelper p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(intermediateSignatureHelper);
        return SignatureVerificationMode$Informational.copy(..);
    }

    public final IntermediateSignatureHelper component1() {
        return intermediateSignatureHelper;
    }

    public final SignatureVerificationMode$Informational copy(IntermediateSignatureHelper p0) {
        p0.getClass();
        new SignatureVerificationMode$Informational(p0);
        return new SignatureVerificationMode$Informational(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(intermediateSignatureHelper, intermediateSignatureHelper);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public IntermediateSignatureHelper getIntermediateSignatureHelper() {
        return intermediateSignatureHelper;
    }

    public int hashCode() {
        intermediateSignatureHelper.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Informational(intermediateSignatureHelper=");
        new StringBuilder(..).append(intermediateSignatureHelper);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.SigningManager$Companion
// ============================================================
package com.revenuecat.purchases.common.verification;

final class SigningManager$Companion {
    private SigningManager$Companion() {
        new Object();
        return;
    }

    public SigningManager$Companion(DefaultConstructorMarker p0) {
        new SigningManager$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.SigningManager$Parameters
// ============================================================
package com.revenuecat.purchases.common.verification;

final class SigningManager$Parameters {
    private final String apiKey;
    private final byte[] body;
    private final String eTag;
    private final String nonce;
    private final String postParamsHashHeader;
    private final String requestTime;
    private final byte[] salt;
    private final String urlPath;

    public SigningManager$Parameters(byte[] p0, String p1, String p2, String p3, String p4, String p5, String p6, byte[] p7) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p5.getClass();
        new Object();
        salt = p0;
        apiKey = p1;
        nonce = p2;
        urlPath = p3;
        postParamsHashHeader = p4;
        requestTime = p5;
        eTag = p6;
        body = p7;
        return;
    }

    public static SigningManager$Parameters copy$default(SigningManager$Parameters p0, byte[] p1, String p2, String p3, String p4, String p5, String p6, String p7, byte[] p8, int p9, Object p10) {
        if (if-eqz(p10)) goto L_6;
      L_6:
        if (if-eqz(p10)) goto L_c;
      L_c:
        if (if-eqz(p10)) goto L_12;
      L_12:
        if (if-eqz(p10)) goto L_18;
      L_18:
        if (if-eqz(p10)) goto L_1e;
      L_1e:
        if (if-eqz(p10)) goto L_24;
      L_24:
        if (if-eqz(p10)) goto L_2a;
      L_2a:
        if (if-eqz(p9)) goto L_30;
      L_30:
        p0.copy(salt, apiKey, nonce, urlPath, postParamsHashHeader, requestTime, eTag, body);
        return SigningManager$Parameters.copy(..);
    }

    public final byte[] component1() {
        return salt;
    }

    public final String component2() {
        return apiKey;
    }

    public final String component3() {
        return nonce;
    }

    public final String component4() {
        return urlPath;
    }

    public final String component5() {
        return postParamsHashHeader;
    }

    public final String component6() {
        return requestTime;
    }

    public final String component7() {
        return eTag;
    }

    public final byte[] component8() {
        return body;
    }

    public final SigningManager$Parameters copy(byte[] p0, String p1, String p2, String p3, String p4, String p5, String p6, byte[] p7) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p5.getClass();
        new SigningManager$Parameters(p0, p1, p2, p3, p4, p5, p6, p7);
        return new SigningManager$Parameters(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_b;
        p0.getClass();
      L_b:
      L_c:
        SigningManager$Parameters.class.equals(0);
        if (if-nez(Object.equals(..))) goto L_16;
        return 0;
      L_16:
        p0.getClass();
        Arrays.equals(salt, salt);
        if (if-nez(Arrays.equals(..))) goto L_26;
        return 0;
      L_26:
        Intrinsics.c(apiKey, apiKey);
        if (if-nez(Intrinsics.c(..))) goto L_31;
        return 0;
      L_31:
        Intrinsics.c(nonce, nonce);
        if (if-nez(Intrinsics.c(..))) goto L_3c;
        return 0;
      L_3c:
        Intrinsics.c(urlPath, urlPath);
        if (if-nez(Intrinsics.c(..))) goto L_47;
        return 0;
      L_47:
        Intrinsics.c(postParamsHashHeader, postParamsHashHeader);
        if (if-nez(Intrinsics.c(..))) goto L_52;
        return 0;
      L_52:
        Intrinsics.c(requestTime, requestTime);
        if (if-nez(Intrinsics.c(..))) goto L_5d;
        return 0;
      L_5d:
        Intrinsics.c(eTag, eTag);
        if (if-nez(Intrinsics.c(..))) goto L_68;
        return 0;
      L_68:
        if (if-eqz(body)) goto L_78;
        if (if-nez(body)) goto L_71;
        return 0;
      L_71:
        Arrays.equals(body, body);
        if (if-nez(Arrays.equals(..))) goto L_7b;
        return 0;
      L_78:
        if (if-eqz(body)) goto L_7b;
        return 0;
      L_7b:
        return 1;
    }

    public final String getApiKey() {
        return apiKey;
    }

    public final byte[] getBody() {
        return body;
    }

    public final String getETag() {
        return eTag;
    }

    public final String getNonce() {
        return nonce;
    }

    public final String getPostParamsHashHeader() {
        return postParamsHashHeader;
    }

    public final String getRequestTime() {
        return requestTime;
    }

    public final byte[] getSalt() {
        return salt;
    }

    public final String getUrlPath() {
        return urlPath;
    }

    public int hashCode() {
        Arrays.hashCode(salt);
        xp5.f(Arrays.hashCode(..), apiKey, 31);
        if (if-eqz(nonce)) goto L_19;
        nonce.hashCode();
      L_19:
      L_1a:
        xp5.f(xp5.f(..), urlPath, 31);
        if (if-eqz(postParamsHashHeader)) goto L_2b;
        postParamsHashHeader.hashCode();
      L_2b:
      L_2c:
        xp5.f(xp5.f(..), requestTime, 31);
        if (if-eqz(eTag)) goto L_3d;
        eTag.hashCode();
      L_3d:
      L_3e:
        if (if-eqz(body)) goto L_48;
        Arrays.hashCode(body);
      L_48:
        return xp5.f(..);
    }

    public final byte[] toSignatureToVerify() {
        apiKey.getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        vp.p(salt, String.getBytes(..));
        if (if-eqz(nonce)) goto L_1b;
        Base64.decode(nonce, 0);
      L_1b:
      L_1c:
        if (if-nez(0)) goto L_20;
      L_20:
        vp.p(vp.p(..), 0);
        urlPath.getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        vp.p(vp.p(..), String.getBytes(..));
        if (if-eqz(postParamsHashHeader)) goto L_3e;
        postParamsHashHeader.getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        if (if-nez(String.getBytes(..))) goto L_40;
      L_3e:
      L_40:
        vp.p(vp.p(..), String.getBytes(..));
        requestTime.getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        vp.p(vp.p(..), String.getBytes(..));
        if (if-eqz(eTag)) goto L_5e;
        eTag.getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        if (if-nez(String.getBytes(..))) goto L_60;
      L_5e:
      L_60:
        vp.p(vp.p(..), String.getBytes(..));
        if (if-nez(body)) goto L_6a;
      L_6a:
        vp.p(vp.p(..), body);
        return vp.p(..);
    }

    public String toString() {
        new StringBuilder("Parameters(salt=");
        Arrays.toString(salt);
        new StringBuilder(..).append(Arrays.toString(..));
        new StringBuilder(..).append(", apiKey=");
        new StringBuilder(..).append(apiKey);
        new StringBuilder(..).append(", nonce=");
        new StringBuilder(..).append(nonce);
        new StringBuilder(..).append(", urlPath=");
        new StringBuilder(..).append(urlPath);
        new StringBuilder(..).append(", postParamsHashHeader=");
        new StringBuilder(..).append(postParamsHashHeader);
        new StringBuilder(..).append(", requestTime=");
        new StringBuilder(..).append(requestTime);
        new StringBuilder(..).append(", eTag=");
        new StringBuilder(..).append(eTag);
        new StringBuilder(..).append(", body=");
        Arrays.toString(body);
        new StringBuilder(..).append(Arrays.toString(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.verification.SigningManager$getPostParamsForSigningHeaderIfNeeded$header$1
// ============================================================
package com.revenuecat.purchases.common.verification;

final class SigningManager$getPostParamsForSigningHeaderIfNeeded$header$1 extends Lambda {
    public static final SigningManager$getPostParamsForSigningHeaderIfNeeded$header$1 INSTANCE;

    static <clinit>() {
        new SigningManager$getPostParamsForSigningHeaderIfNeeded$header$1();
        INSTANCE = new SigningManager$getPostParamsForSigningHeaderIfNeeded$header$1(..);
        return;
    }

    public SigningManager$getPostParamsForSigningHeaderIfNeeded$header$1() {
        new Lambda(1);
        return;
    }

    public final CharSequence invoke(Pair p0) {
        p0.getClass();
        return d;
    }

    public Object invoke(Object p0) {
        SigningManager$getPostParamsForSigningHeaderIfNeeded$header$1.invoke(p0);
        return SigningManager$getPostParamsForSigningHeaderIfNeeded$header$1.invoke(..);
    }

}

