// Package bundle: com.revenuecat.purchases.ads.rewardverification (42 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Outcome
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public abstract class Outcome {
}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.OutcomeKt
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class OutcomeKt {
    public static final RewardVerificationResult toResult(Outcome p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_18;
        p0.getReward();
        p0.getMoreRewards();
        RewardVerificationResult.Companion.verified(Outcome$Verified.getReward(..), Outcome$Verified.getMoreRewards(..));
        return RewardVerificationResult$Companion.verified(..);
      L_18:
        if (if-eqz(RewardVerificationResult$Companion.verified(..))) goto L_1f;
        return RewardVerificationResult.failed;
      L_1f:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Poller
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class Poller {
    private static final String BACKOFF_SCHEDULING_FAILED_DESCRIPTION = "Failed to schedule the next reward verification poll attempt.";
    private static final double DEFAULT_JITTER_LOWER_BOUND_SECONDS = 0.75;
    private static final double DEFAULT_JITTER_UPPER_BOUND_SECONDS = 1.25;
    private static final int DEFAULT_MAX_ATTEMPTS = 10;
    public static final Poller INSTANCE = null;
    private static final double MILLIS_PER_SECOND = 1000.0;
    private static final Function0 defaultJitterSeconds;

    static <clinit>() {
        new Poller();
        INSTANCE = new Poller(..);
        defaultJitterSeconds = Poller$defaultJitterSeconds$1.INSTANCE;
        return;
    }

    private Poller() {
        new Object();
        return;
    }

    public static final Object access$awaitBackoff(Poller p0, Function2 p1, Function0 p2, nv0 p3) {
        p0.awaitBackoff(p1, p2, p3);
        return Poller.awaitBackoff(..);
    }

    public static final Object access$fetchStep(Poller p0, String p1, RewardVerificationFetcher p2, nv0 p3) {
        p0.fetchStep(p1, p2, p3);
        return Poller.fetchStep(..);
    }

    public static final void access$logFailureToLogcat(Poller p0, String p1, boolean p2) {
        p0.logFailureToLogcat(p1, p2);
        return;
    }

    public static final Object access$pollOutcome(Poller p0, String p1, RewardVerificationFetcher p2, Function2 p3, Function0 p4, int p5, nv0 p6) {
        p0.pollOutcome(p1, p2, p3, p4, p5, p6);
        return Poller.pollOutcome(..);
    }

    private final Object awaitBackoff(Function2 p0, Function0 p1, nv0 p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new Poller$awaitBackoff$1(this, p2);
      L_18:
        if (if-eqz(label)) goto L_2e;
        if (if-ne(label, 1)) goto L_27;
        b.b(result);
      L_27:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_2e:
        b.b(0);
        p1.invoke();
        label = 1;
        p0.invoke(Function0.invoke(..), new Poller$awaitBackoff$1(..));
        if (if-ne(Function2.invoke(..), CoroutineSingletons.d)) goto L_3f;
        return CoroutineSingletons.d;
      L_3f:
        Boolean.valueOf(0);
        return Boolean.valueOf(..);
        throw Boolean.valueOf(..);
    }

    private final String describeForLog(PurchasesException p0) {
        p0.getUnderlyingErrorMessage();
        if (if-eqz(PurchasesException.getUnderlyingErrorMessage(..))) goto L_e;
        StringsKt.N(PurchasesException.getUnderlyingErrorMessage(..));
        if (if-nez(StringsKt.N(..))) goto L_e;
      L_e:
      L_f:
        if (if-eqz(0)) goto L_2f;
        new StringBuilder();
        p0.getMessage();
        new StringBuilder(..).append(PurchasesException.getMessage(..));
        new StringBuilder(..).append(" (");
        new StringBuilder(..).append(0);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
      L_2f:
        " (".getMessage();
        return PurchasesException.getMessage(..);
    }

    private final String describeForLog(Exception p0) {
        p0.getMessage();
        if (if-eqz(Throwable.getMessage(..))) goto L_12;
        StringsKt.N(Throwable.getMessage(..));
        if (if-nez(StringsKt.N(..))) goto L_d;
      L_d:
      L_e:
        if (if-nez(0)) goto L_11;
      L_11:
        return 0;
      L_12:
        p0.getClass();
        Object.getClass(..).getSimpleName();
        return Class.getSimpleName(..);
    }

    private final Object fetchStep(String p0, RewardVerificationFetcher p1, nv0 p2) {
        if (if-eqz(v1)) goto L_15;
        if (if-eqz(v4)) goto L_15;
        label = label;
      L_15:
        new Poller$fetchStep$1(this, p2);
      L_1a:
        if (if-eqz(label)) goto L_43;
        if (if-ne(label, 1)) goto L_3c;
        b.b(result);
      L_3c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_43:
        b.b(result);
        L$0 = 0;
        L$1 = L$1;
        label = 1;
        p1.fetch(L$1, new Poller$fetchStep$1(..));
        if (if-ne(RewardVerificationFetcher.fetch(..), CoroutineSingletons.d)) goto L_53;
        return CoroutineSingletons.d;
      L_53:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_92;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        new StringBuilder("Reward verification poll result=");
        Poller.INSTANCE.logDescription(RewardVerificationFetcher.fetch(..));
        new StringBuilder(..).append(Poller.logDescription(..));
        new StringBuilder(..).append(" transactionId=");
        new StringBuilder(..).append(L$1);
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), StringBuilder.toString(..));
      L_92:
        if (if-eqz(StringBuilder.toString(..))) goto L_d7;
        RewardVerificationFetcher.fetch(..).getReward();
        0.toAdMobReward(RewardVerificationPollStatus$Verified.getReward(..));
        RewardVerificationFetcher.fetch(..).getMoreRewards();
        ok0.p(RewardVerificationPollStatus$Verified.getMoreRewards(..), 10);
        new ArrayList(ok0.p(..));
        Iterable.iterator();
      L_b6:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_cc;
        Iterable.iterator(..).next();
        Poller.INSTANCE.toAdMobReward(Iterator.next(..));
        new ArrayList(..).add(Poller.toAdMobReward(..));
      L_cc:
        new Outcome$Verified(Poller.toAdMobReward(..), new ArrayList(..));
        new Poller$Step$Terminal(new Outcome$Verified(..));
        return new Poller$Step$Terminal(..);
      L_d7:
        if (if-eqz(new Poller$Step$Terminal(..))) goto L_f3;
        new Outcome$Verified(..).getMessage();
        new Outcome$Verified(..).getFailureReason();
        new Outcome$Failed$BackendRejected(RewardVerificationPollStatus$Failed.getMessage(..), RewardVerificationPollStatus$Failed.getFailureReason(..));
        new Poller$Step$Terminal(new Outcome$Failed$BackendRejected(..));
        return new Poller$Step$Terminal(..);
      L_f3:
        Intrinsics.c(RewardVerificationPollStatus$Failed.getFailureReason(..), RewardVerificationPollStatus$PENDING.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_fe;
        return Poller$Step$RetryPending.INSTANCE;
      L_fe:
        Intrinsics.c(RewardVerificationPollStatus$Failed.getFailureReason(..), RewardVerificationPollStatus$UNKNOWN.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_109;
        return Poller$Step$RetryUnknown.INSTANCE;
      L_109:
        new RuntimeException();
        throw new RuntimeException(..);
      L_10f:
        Poller$Step$RetryUnknown.INSTANCE.describeForLog(L$1);
        new Outcome$Failed$TerminalError(Poller.describeForLog(..));
        new Poller$Step$Terminal(new Outcome$Failed$TerminalError(..));
      L_11e:
        Poller.describeForLog(..).isTransientPollingError(new Poller$Step$Terminal(..));
        if (if-eqz(Poller.isTransientPollingError(..))) goto L_15e;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_15a;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Reward verification poll transient error, retrying: ");
        new Poller$Step$Terminal(..).getCode();
        new StringBuilder(..).append(PurchasesException.getCode(..));
        new StringBuilder(..).append(" transactionId=");
        new StringBuilder(..).append(L$1);
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_15a:
      L_15e:
        Poller.describeForLog(Poller$Step$RetryTransientError.INSTANCE);
        new Outcome$Failed$TerminalError(Poller.describeForLog(..));
        new Poller$Step$Terminal(new Outcome$Failed$TerminalError(..));
      L_16d:
        return new Poller$Step$Terminal(..);
        throw Poller.describeForLog(..);
    }

    private final boolean isTransientPollingError(PurchasesException p0) {
        p0.getCode();
        if (if-eq(PurchasesException.getCode(..), PurchasesErrorCode.NetworkError)) goto L_17;
        if (if-eqz(PurchasesException.getCode(..))) goto L_15;
        p0.isServerError();
        if (if-eqz(RewardVerificationException.isServerError(..))) goto L_15;
      L_15:
        return 0;
      L_17:
        return 1;
    }

    private final String logDescription(RewardVerificationPollStatus p0) {
        if (if-eqz(this)) goto L_1e;
        new StringBuilder("verified(reward=");
        p0.getReward();
        new StringBuilder(..).append(RewardVerificationPollStatus$Verified.getReward(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
      L_1e:
        Intrinsics.c(41, RewardVerificationPollStatus$PENDING.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_29;
        return "pending";
      L_29:
        if (if-eqz("pending")) goto L_30;
        return "failed";
      L_30:
        Intrinsics.c(41, RewardVerificationPollStatus$UNKNOWN.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_3b;
        return "unknown";
      L_3b:
        ra0.d();
        return 0;
    }

    private final void logFailureToLogcat(String p0, boolean p1) {
        if (if-eqz(p1)) goto L_d;
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", p0, 0);
        return;
      L_d:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_34;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.w(StringBuilder.toString(..), p0);
      L_34:
        return;
    }

    public static Object poll$default(Poller p0, String p1, RewardVerificationFetcher p2, Function2 p3, Function0 p4, int p5, Function2 p6, nv0 p7, int p8, Object p9) {
        if (if-eqz(v0)) goto L_a;
        RewardVerificationFetcher.Companion.getDefault();
      L_a:
        if (if-eqz(RewardVerificationFetcher$Companion.getDefault(..))) goto L_15;
        new Poller$poll$2(0);
      L_15:
        if (if-eqz(0)) goto L_1c;
      L_1c:
        if (if-eqz(0)) goto L_23;
      L_23:
        if (if-eqz(0)) goto L_2d;
        new Poller$poll$3(p0);
      L_2d:
        p0.poll(p1, RewardVerificationFetcher$Companion.getDefault(..), new Poller$poll$2(..), Poller.defaultJitterSeconds, 10, new Poller$poll$3(..), p7);
        return Poller.poll(..);
    }

    private final Object pollOutcome(String p0, RewardVerificationFetcher p1, Function2 p2, Function0 p3, int p4, nv0 p5) {
        if (if-eqz(v1)) goto L_17;
        if (if-eqz(v4)) goto L_17;
        label = label;
      L_17:
        new Poller$pollOutcome$1(this, p5);
      L_1e:
        if (if-eqz(label)) goto L_89;
        if (if-eq(label, 1)) goto L_60;
        if (if-ne(label, 2)) goto L_5a;
        b.b(result);
      L_5a:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return I$0;
      L_60:
        b.b("call to 'resume' before 'invoke' with coroutine");
      L_89:
        b.b("call to 'resume' before 'invoke' with coroutine");
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_c5;
        new StringBuilder(result);
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        new StringBuilder("Reward verification poll start transactionId=");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(" maxAttempts=");
        new StringBuilder(..).append(p4);
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_c5:
      L_c9:
        new Object();
      L_d9:
        if (if-nez(I$0)) goto L_221;
        if (if-ge(d, p4)) goto L_221;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_124;
        new StringBuilder(result);
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Reward verification poll attempt ");
        new StringBuilder(..).append(d);
        new StringBuilder(..).append(47);
        new StringBuilder(..).append(p4);
        new StringBuilder(..).append(" transactionId=");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_124:
      L_126:
        if (if-lez(d)) goto L_180;
        L$0 = I$2;
        L$1 = p0;
        L$2 = p1;
        L$3 = p2;
        L$4 = p3;
        L$5 = I$0;
        L$6 = new Object(..);
        I$0 = p4;
        I$1 = 0;
        I$2 = 0;
        label = 1;
        I$2.awaitBackoff(p2, p3, new Poller$pollOutcome$1(..));
        if (if-ne(Poller.awaitBackoff(..), CoroutineSingletons.d)) goto L_14a;
      L_14a:
      L_157:
        Poller.awaitBackoff(..).booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_175;
        new Outcome$Failed$TerminalError("Failed to schedule the next reward verification poll attempt.");
      L_175:
      L_180:
      L_18e:
        L$0 = I$2;
        L$1 = 0;
        L$2 = 2;
        L$3 = p2;
        L$4 = p3;
        L$5 = 0;
        L$6 = new Outcome$Failed$TerminalError(..);
        I$0 = p0;
        I$1 = p4;
        I$2 = I$2;
        label = 2;
        I$2.fetchStep(0, 2, new Poller$pollOutcome$1(..));
        if (if-ne(Poller.fetchStep(..), CoroutineSingletons.d)) goto L_1ac;
      L_1ab:
        return CoroutineSingletons.d;
      L_1ac:
        if (if-eqz(LogWrapperKt.getCurrentLogHandler(..))) goto L_1c6;
        Poller.fetchStep(..).getOutcome();
      L_1c2:
      L_1c6:
        Intrinsics.c(new Outcome$Failed$TerminalError(..), Poller$Step$RetryPending.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_1db;
      L_1db:
        Intrinsics.c(0, Poller$Step$RetryTransientError.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_1f0;
      L_1f0:
        Intrinsics.c(0, Poller$Step$RetryUnknown.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_204;
      L_204:
      L_210:
        d = d;
      L_221:
        if (if-eqz(Poller$Step$Terminal.getOutcome(..))) goto L_224;
        return Poller$Step$Terminal.getOutcome(..);
      L_224:
        if (if-eqz(p4)) goto L_229;
        return Outcome$Failed$UnexpectedResponse.INSTANCE;
      L_229:
        if (if-eqz(1)) goto L_22e;
        return Outcome$Failed$ExhaustedWhileTransientErroring.INSTANCE;
      L_22e:
        return Outcome$Failed$ExhaustedWhilePending.INSTANCE;
    }

    private final VerifiedReward toAdMobReward(VerifiedReward p0) {
        if (if-eqz(this)) goto L_14;
        p0.getCode();
        p0.getAmount();
        new VerifiedReward$VirtualCurrency(VerifiedReward$VirtualCurrency.getCode(..), VerifiedReward$VirtualCurrency.getAmount(..));
        return new VerifiedReward$VirtualCurrency(..);
      L_14:
        if (if-eqz(new VerifiedReward$VirtualCurrency(..))) goto L_28;
        VerifiedReward$Entitlement.getIdentifier();
        VerifiedReward$Entitlement.getExpiresAt();
        new VerifiedReward$Entitlement(VerifiedReward$Entitlement.getIdentifier(..), VerifiedReward$Entitlement.getExpiresAt(..));
        return new VerifiedReward$Entitlement(..);
      L_28:
        Intrinsics.c(VerifiedReward$Entitlement.getExpiresAt(..), VerifiedReward$NoReward.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_33;
        return VerifiedReward$NoReward.INSTANCE;
      L_33:
        Intrinsics.c(VerifiedReward$Entitlement.getExpiresAt(..), VerifiedReward$UnsupportedReward.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_3e;
        return VerifiedReward$UnsupportedReward.INSTANCE;
      L_3e:
        ra0.d();
        return 0;
    }

    public final Object poll(String p0, RewardVerificationFetcher p1, Function2 p2, Function0 p3, int p4, Function2 p5, nv0 p6) {
        if (if-eqz(v0)) goto L_14;
        if (if-eqz(v3)) goto L_14;
        label = label;
      L_12:
      L_14:
        new Poller$poll$1(this, p6);
      L_1a:
        if (if-eqz(label)) goto L_35;
        if (if-ne(label, 1)) goto L_2e;
        b.b(result);
      L_2e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_35:
        b.b(result);
        L$0 = L$0;
        label = 1;
        0.pollOutcome(p0, p1, p2, p3, p4, p6);
        if (if-ne(Poller.pollOutcome(..), CoroutineSingletons.d)) goto L_49;
        return CoroutineSingletons.d;
      L_49:
        if (if-eqz(0)) goto L_61;
        Poller.pollOutcome(..).getLogMessage();
        Poller.pollOutcome(..).isUnexpected();
        Boolean.valueOf(Outcome$Failed.isUnexpected(..));
        L$0.invoke(Outcome$Failed.getLogMessage(..), Boolean.valueOf(..));
      L_61:
        return Poller.pollOutcome(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.RewardVerificationFetcher
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public abstract class RewardVerificationFetcher {
    public static final RewardVerificationFetcher$Companion Companion;

    static <clinit>() {
        Companion = RewardVerificationFetcher$Companion.$$INSTANCE;
        return;
    }

    public abstract Object fetch(String p0, nv0 p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.RewardVerificationPollLauncher
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class RewardVerificationPollLauncher {
    private final CoroutineScope scope;

    public RewardVerificationPollLauncher() {
        new RewardVerificationPollLauncher(0, 1, 0);
        return;
    }

    public RewardVerificationPollLauncher(CoroutineScope p0) {
        p0.getClass();
        new Object();
        scope = p0;
        return;
    }

    public RewardVerificationPollLauncher(CoroutineScope p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_16;
        SupervisorKt.b();
        e.c(SupervisorKt.b(..), DefaultIoScheduler.e);
        CoroutineScopeKt.a(e.c(..));
      L_16:
        new RewardVerificationPollLauncher(CoroutineScopeKt.a(..));
        return;
    }

    public final void close() {
        CoroutineScopeKt.b(scope, 0);
        return;
    }

    public final void launch(Function1 p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        new RewardVerificationPollLauncher$launch$1(p0, p1, 0);
        BuildersKt.d(scope, 0, 0, new RewardVerificationPollLauncher$launch$1(..), 3);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.RewardVerificationResult
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class RewardVerificationResult {
    public static final RewardVerificationResult$Companion Companion;
    public static final RewardVerificationResult failed;
    private final RewardVerificationResult$Storage storage;

    static <clinit>() {
        new RewardVerificationResult$Companion(0);
        Companion = new RewardVerificationResult$Companion(..);
        new RewardVerificationResult(RewardVerificationResult$Storage$Failed.INSTANCE);
        failed = new RewardVerificationResult(..);
        return;
    }

    private RewardVerificationResult(RewardVerificationResult$Storage p0) {
        new Object();
        storage = p0;
        return;
    }

    public RewardVerificationResult(RewardVerificationResult$Storage p0, DefaultConstructorMarker p1) {
        new RewardVerificationResult(p0);
        return;
    }

    public static final RewardVerificationResult verified(VerifiedReward p0) {
        RewardVerificationResult.Companion.verified(p0);
        return RewardVerificationResult$Companion.verified(..);
    }

    public static final RewardVerificationResult verified(VerifiedReward p0, List p1) {
        RewardVerificationResult.Companion.verified(p0, p1);
        return RewardVerificationResult$Companion.verified(..);
    }

    public final boolean getFailed() {
        return storage;
    }

    public final List getMoreRewards() {
        if (if-eqz(v0)) goto L_9;
      L_9:
      L_a:
        if (if-eqz(0)) goto L_14;
        0.getMoreRewards();
        if (if-nez(RewardVerificationResult$Storage$Verified.getMoreRewards(..))) goto L_13;
      L_13:
        return RewardVerificationResult$Storage$Verified.getMoreRewards(..);
      L_14:
        return EmptyList.d;
    }

    public final VerifiedReward getVerifiedReward() {
        if (if-eqz(v0)) goto L_a;
      L_a:
      L_b:
        if (if-eqz(0)) goto L_12;
        0.getReward();
        return RewardVerificationResult$Storage$Verified.getReward(..);
      L_12:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.RewardVerificationRetryKt
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class RewardVerificationRetryKt {
    public static final long ENTITLEMENT_REFRESH_RETRY_DELAY_MS = 300L;

    public static final Object rewardVerificationRetryDelay(nv0 p0) {
        DelayKt.b(300L, v1, p0);
        if (if-ne(DelayKt.b(..), CoroutineSingletons.d)) goto L_b;
        return DelayKt.b(..);
      L_b:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.RewardVerificationToken
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class RewardVerificationToken {
    private final String appUserID;
    private final String clientTransactionId;
    private final String customData;

    public RewardVerificationToken(String p0, String p1, String p2) {
        xp5.w(p0, p1, p2);
        new Object();
        customData = p0;
        clientTransactionId = p1;
        appUserID = p2;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(customData, customData);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(clientTransactionId, clientTransactionId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(appUserID, appUserID);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final String getAppUserID() {
        return appUserID;
    }

    public final String getClientTransactionId() {
        return clientTransactionId;
    }

    public final String getCustomData() {
        return customData;
    }

    public int hashCode() {
        customData.hashCode();
        xp5.f(String.hashCode(..), clientTransactionId, 31);
        appUserID.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("RewardVerificationToken(customData=");
        new StringBuilder(..).append(customData);
        new StringBuilder(..).append(", clientTransactionId=");
        new StringBuilder(..).append(clientTransactionId);
        new StringBuilder(..).append(", appUserID=");
        sx2.r(new StringBuilder(..), appUserID, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.RewardedAdTrackingMetadata
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class RewardedAdTrackingMetadata {
    private final String adFormat;
    private final String adUnitId;
    private final String impressionId;
    private final String mediatorName;
    private final String networkName;
    private final String placement;

    private RewardedAdTrackingMetadata(String p0, String p1, String p2, String p3, String p4, String p5) {
        g.z(p1, p2, p4, p5);
        new Object();
        networkName = p0;
        mediatorName = p1;
        adFormat = p2;
        placement = p3;
        adUnitId = p4;
        impressionId = p5;
        return;
    }

    public RewardedAdTrackingMetadata(String p0, String p1, String p2, String p3, String p4, String p5, DefaultConstructorMarker p6) {
        new RewardedAdTrackingMetadata(p0, p1, p2, p3, p4, p5);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(networkName, networkName);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        AdMediatorName.equals-impl0(mediatorName, mediatorName);
        if (if-nez(AdMediatorName.equals-impl0(..))) goto L_22;
        return 0;
      L_22:
        AdFormat.equals-impl0(adFormat, adFormat);
        if (if-nez(AdFormat.equals-impl0(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(placement, placement);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(adUnitId, adUnitId);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(impressionId, impressionId);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        return 1;
    }

    public final String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public final String getAdUnitId() {
        return adUnitId;
    }

    public final String getImpressionId() {
        return impressionId;
    }

    public final String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public final String getNetworkName() {
        return networkName;
    }

    public final String getPlacement() {
        return placement;
    }

    public int hashCode() {
        if (if-nez(networkName)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        AdMediatorName.hashCode-impl(mediatorName);
        AdFormat.hashCode-impl(adFormat);
        if (if-nez(placement)) goto L_23;
      L_23:
        placement.hashCode();
      L_27:
        xp5.f(AdFormat.hashCode-impl(..), adUnitId, 31);
        impressionId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("RewardedAdTrackingMetadata(networkName=");
        new StringBuilder(..).append(networkName);
        new StringBuilder(..).append(", mediatorName=");
        AdMediatorName.toString-impl(mediatorName);
        new StringBuilder(..).append(AdMediatorName.toString-impl(..));
        new StringBuilder(..).append(", adFormat=");
        AdFormat.toString-impl(adFormat);
        new StringBuilder(..).append(AdFormat.toString-impl(..));
        new StringBuilder(..).append(", placement=");
        new StringBuilder(..).append(placement);
        new StringBuilder(..).append(", adUnitId=");
        new StringBuilder(..).append(adUnitId);
        new StringBuilder(..).append(", impressionId=");
        sx2.r(new StringBuilder(..), impressionId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.VerifiedReward
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public abstract class VerifiedReward {
}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Outcome$Failed
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public abstract class Outcome$Failed {
    public abstract String getLogMessage() {
        // native or abstract
    }

    public abstract AdRewardFailureReason getTrackingFailureReason() {
        // native or abstract
    }

    public abstract boolean isUnexpected() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Outcome$Failed$BackendRejected
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class Outcome$Failed$BackendRejected {
    private final String backendMessage;
    private final String failureReason;

    public Outcome$Failed$BackendRejected(String p0, String p1) {
        new Object();
        backendMessage = p0;
        failureReason = p1;
        return;
    }

    public Outcome$Failed$BackendRejected(String p0, String p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new Outcome$Failed$BackendRejected(p0, 0);
        return;
    }

    public String getLogMessage() {
        if (if-eqz(backendMessage)) goto L_11;
        StringsKt.N(backendMessage);
        if (if-nez(StringsKt.N(..))) goto L_c;
      L_c:
      L_d:
        if (if-nez(0)) goto L_10;
      L_10:
        return 0;
      L_11:
        if (if-eqz(failureReason)) goto L_27;
        StringsKt.N(failureReason);
        if (if-nez(StringsKt.N(..))) goto L_1c;
      L_1c:
        if (if-eqz(failureReason)) goto L_27;
        db0.j("Reward verification was rejected by AdMob server-side verification (reason: ", failureReason, ").");
        return db0.j(..);
      L_27:
        return "Reward verification was rejected by AdMob server-side verification.";
    }

    public AdRewardFailureReason getTrackingFailureReason() {
        new AdRewardFailureReason$BackendError(failureReason);
        return new AdRewardFailureReason$BackendError(..);
    }

    public boolean isUnexpected() {
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Outcome$Failed$Cancelled
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class Outcome$Failed$Cancelled {
    public static final Outcome$Failed$Cancelled INSTANCE;

    static <clinit>() {
        new Outcome$Failed$Cancelled();
        INSTANCE = new Outcome$Failed$Cancelled(..);
        return;
    }

    private Outcome$Failed$Cancelled() {
        new Object();
        return;
    }

    public String getLogMessage() {
        return "Reward verification was cancelled before it could complete.";
    }

    public AdRewardFailureReason getTrackingFailureReason() {
        return AdRewardFailureReason$Cancelled.INSTANCE;
    }

    public boolean isUnexpected() {
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Outcome$Failed$ExhaustedWhilePending
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class Outcome$Failed$ExhaustedWhilePending {
    public static final Outcome$Failed$ExhaustedWhilePending INSTANCE;

    static <clinit>() {
        new Outcome$Failed$ExhaustedWhilePending();
        INSTANCE = new Outcome$Failed$ExhaustedWhilePending(..);
        return;
    }

    private Outcome$Failed$ExhaustedWhilePending() {
        new Object();
        return;
    }

    public String getLogMessage() {
        return "Reward verification timed out: the AdMob server-side verification (SSV) callback was not received in time. Possible causes: SSV is not enabled/configured for this ad unit in the AdMob Dashboard, the SSV callback URL is misconfigured in the AdMob Dashboard, AdMob delayed delivering the callback, or RevenueCat failed to process the SSV webhook.";
    }

    public AdRewardFailureReason getTrackingFailureReason() {
        return AdRewardFailureReason$Timeout.INSTANCE;
    }

    public boolean isUnexpected() {
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Outcome$Failed$ExhaustedWhileTransientErroring
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class Outcome$Failed$ExhaustedWhileTransientErroring {
    public static final Outcome$Failed$ExhaustedWhileTransientErroring INSTANCE;

    static <clinit>() {
        new Outcome$Failed$ExhaustedWhileTransientErroring();
        INSTANCE = new Outcome$Failed$ExhaustedWhileTransientErroring(..);
        return;
    }

    private Outcome$Failed$ExhaustedWhileTransientErroring() {
        new Object();
        return;
    }

    public String getLogMessage() {
        return "Reward verification timed out after repeated transient errors while polling — typically unstable device network connectivity. The reward couldn't be verified.";
    }

    public AdRewardFailureReason getTrackingFailureReason() {
        return AdRewardFailureReason$NetworkError.INSTANCE;
    }

    public boolean isUnexpected() {
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Outcome$Failed$TerminalError
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class Outcome$Failed$TerminalError {
    private final String error;

    public Outcome$Failed$TerminalError(String p0) {
        p0.getClass();
        new Object();
        error = p0;
        return;
    }

    public String getLogMessage() {
        new StringBuilder("Reward verification stopped after an unrecoverable error: ");
        db0.o(new StringBuilder(..), error, ". This is unexpected; if it persists, contact RevenueCat support with the error above.");
        return db0.o(..);
    }

    public AdRewardFailureReason getTrackingFailureReason() {
        return AdRewardFailureReason$Unknown.INSTANCE;
    }

    public boolean isUnexpected() {
        return 1;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Outcome$Failed$UnexpectedResponse
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class Outcome$Failed$UnexpectedResponse {
    public static final Outcome$Failed$UnexpectedResponse INSTANCE;

    static <clinit>() {
        new Outcome$Failed$UnexpectedResponse();
        INSTANCE = new Outcome$Failed$UnexpectedResponse(..);
        return;
    }

    private Outcome$Failed$UnexpectedResponse() {
        new Object();
        return;
    }

    public String getLogMessage() {
        return "Reward verification stopped after the server returned a status this SDK version doesn't recognize. Update to the latest SDK version; if you're already on the latest, contact RevenueCat support.";
    }

    public AdRewardFailureReason getTrackingFailureReason() {
        return AdRewardFailureReason$Unknown.INSTANCE;
    }

    public boolean isUnexpected() {
        return 1;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Outcome$Verified
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class Outcome$Verified {
    private final List moreRewards;
    private final VerifiedReward reward;

    public Outcome$Verified(VerifiedReward p0, List p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        reward = p0;
        moreRewards = p1;
        return;
    }

    public final List getMoreRewards() {
        return moreRewards;
    }

    public final VerifiedReward getReward() {
        return reward;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Poller$Step
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

abstract class Poller$Step {
}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Poller$Step$RetryPending
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class Poller$Step$RetryPending {
    public static final Poller$Step$RetryPending INSTANCE;

    static <clinit>() {
        new Poller$Step$RetryPending();
        INSTANCE = new Poller$Step$RetryPending(..);
        return;
    }

    private Poller$Step$RetryPending() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Poller$Step$RetryTransientError
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class Poller$Step$RetryTransientError {
    public static final Poller$Step$RetryTransientError INSTANCE;

    static <clinit>() {
        new Poller$Step$RetryTransientError();
        INSTANCE = new Poller$Step$RetryTransientError(..);
        return;
    }

    private Poller$Step$RetryTransientError() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Poller$Step$RetryUnknown
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class Poller$Step$RetryUnknown {
    public static final Poller$Step$RetryUnknown INSTANCE;

    static <clinit>() {
        new Poller$Step$RetryUnknown();
        INSTANCE = new Poller$Step$RetryUnknown(..);
        return;
    }

    private Poller$Step$RetryUnknown() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Poller$Step$Terminal
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class Poller$Step$Terminal {
    private final Outcome outcome;

    public Poller$Step$Terminal(Outcome p0) {
        p0.getClass();
        new Object();
        outcome = p0;
        return;
    }

    public final Outcome getOutcome() {
        return outcome;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Poller$awaitBackoff$1
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

final class Poller$awaitBackoff$1 extends ContinuationImpl {
    int label;
    Object result;
    final Poller this$0;

    public Poller$awaitBackoff$1(Poller p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        Poller.access$awaitBackoff(this$0, 0, 0, this);
        return Poller.access$awaitBackoff(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Poller$defaultJitterSeconds$1
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

final class Poller$defaultJitterSeconds$1 extends Lambda {
    public static final Poller$defaultJitterSeconds$1 INSTANCE;

    static <clinit>() {
        new Poller$defaultJitterSeconds$1();
        INSTANCE = new Poller$defaultJitterSeconds$1(..);
        return;
    }

    public Poller$defaultJitterSeconds$1() {
        new Lambda(0);
        return;
    }

    public final Double invoke() {
        Random.d.getClass();
        Random.e.getClass();
        Double.isInfinite(Color(0x3FE00000), v1);
        if (if-eqz(Double.isInfinite(..))) goto L_39;
        Math.abs(Color(0x3FE80000), v4);
        if (if-gtz(Double.isInfinite(..))) goto L_39;
        Math.abs(Color(0x3FF40000), v6);
        if (if-gtz(Double.isInfinite(..))) goto L_39;
        Random.e.h();
        x1.h(..).nextDouble();
      L_39:
        x1.h(..).h();
        x1.h(..).nextDouble();
      L_43:
        if (if-ltz(x1.h(..))) goto L_4d;
        Math.nextAfter(Color(0x3FF40000), v6, Color(0xFFF00000), v1);
      L_4d:
        Double.valueOf(Math.nextAfter(..), v4);
        return Double.valueOf(..);
    }

    public Object invoke() {
        Poller$defaultJitterSeconds$1.invoke();
        return Poller$defaultJitterSeconds$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Poller$fetchStep$1
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

final class Poller$fetchStep$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final Poller this$0;

    public Poller$fetchStep$1(Poller p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        Poller.access$fetchStep(this$0, 0, 0, this);
        return Poller.access$fetchStep(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Poller$poll$1
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

final class Poller$poll$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final Poller this$0;

    public Poller$poll$1(Poller p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.poll(0, 0, 0, 0, 0, 0, this);
        return Poller.poll(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Poller$poll$2
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

final class Poller$poll$2 extends SuspendLambda {
    double D$0;
    int label;

    public Poller$poll$2(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new Poller$poll$2(p1);
        p0.doubleValue();
        D$0 = Number.doubleValue(..);
        return new Poller$poll$2(..);
    }

    public final Object invoke(double p0, nv0 p1) {
        Double.valueOf(p0, v2);
        Poller$poll$2.create(Double.valueOf(..), p1);
        Poller$poll$2.create(..).invokeSuspend(Unit.a);
        return Poller$poll$2.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        p0.doubleValue();
        Poller$poll$2.invoke(Number.doubleValue(..), v1, p1);
        return Poller$poll$2.invoke(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_d;
        b.b(p0);
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        label = 1;
        DelayKt.b(D$0, v4, 0);
        if (if-ne(DelayKt.b(..), CoroutineSingletons.d)) goto L_29;
        return CoroutineSingletons.d;
      L_29:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Poller$poll$3
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

final class Poller$poll$3 extends FunctionReferenceImpl {
    public Poller$poll$3(Object p0) {
        new FunctionReference(2, p0, Poller.class, "logFailureToLogcat", "logFailureToLogcat(Ljava/lang/String;Z)V", 0);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.booleanValue();
        Poller$poll$3.invoke(p0, Boolean.booleanValue(..));
        return Unit.a;
    }

    public final void invoke(String p0, boolean p1) {
        p0.getClass();
        Poller.access$logFailureToLogcat(receiver, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.Poller$pollOutcome$1
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

final class Poller$pollOutcome$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    Object result;
    final Poller this$0;

    public Poller$pollOutcome$1(Poller p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        Poller.access$pollOutcome(this$0, 0, 0, 0, 0, 0, this);
        return Poller.access$pollOutcome(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.RewardVerificationFetcher$Companion
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class RewardVerificationFetcher$Companion {
    static final RewardVerificationFetcher$Companion $$INSTANCE;
    private static final RewardVerificationFetcher default;

    static <clinit>() {
        new RewardVerificationFetcher$Companion();
        $$INSTANCE = new RewardVerificationFetcher$Companion(..);
        default = RewardVerificationFetcher$Companion$default$1.INSTANCE;
        return;
    }

    private RewardVerificationFetcher$Companion() {
        new Object();
        return;
    }

    public final RewardVerificationFetcher getDefault() {
        return RewardVerificationFetcher$Companion.default;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.RewardVerificationFetcher$Companion$default$1
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

final class RewardVerificationFetcher$Companion$default$1 {
    public static final RewardVerificationFetcher$Companion$default$1 INSTANCE;

    static <clinit>() {
        new RewardVerificationFetcher$Companion$default$1();
        INSTANCE = new RewardVerificationFetcher$Companion$default$1(..);
        return;
    }

    public RewardVerificationFetcher$Companion$default$1() {
        new Object();
        return;
    }

    public final Object fetch(String p0, nv0 p1) {
        Purchases.Companion.getSharedInstance();
        CoroutinesExtensionsKt.awaitGetRewardVerificationResult(Purchases$Companion.getSharedInstance(..), p0, p1);
        return CoroutinesExtensionsKt.awaitGetRewardVerificationResult(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.RewardVerificationPollLauncher$launch$1
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

final class RewardVerificationPollLauncher$launch$1 extends SuspendLambda {
    final Function1 $onCompleted;
    final Function1 $poll;
    int label;

    public RewardVerificationPollLauncher$launch$1(Function1 p0, Function1 p1, nv0 p2) {
        $poll = p0;
        $onCompleted = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new RewardVerificationPollLauncher$launch$1($poll, $onCompleted, p1);
        return new RewardVerificationPollLauncher$launch$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        RewardVerificationPollLauncher$launch$1.invoke(p0, p1);
        return RewardVerificationPollLauncher$launch$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        RewardVerificationPollLauncher$launch$1.create(p0, p1);
        RewardVerificationPollLauncher$launch$1.invokeSuspend(Unit.a);
        return RewardVerificationPollLauncher$launch$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_1b;
        if (if-eq(label, 1)) goto L_17;
        if (if-ne(label, 2)) goto L_11;
        b.b(p0);
      L_11:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_17:
        b.b(p0);
      L_1b:
        b.b(p0);
        label = 1;
        $poll.invoke("call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Function1.invoke(..), CoroutineSingletons.d)) goto L_29;
      L_29:
        new RewardVerificationPollLauncher$launch$1$1($onCompleted, Function1.invoke(..), 0);
        label = 2;
        BuildersKt.g(MainDispatcherLoader.a, new RewardVerificationPollLauncher$launch$1$1(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(BuildersKt.g(..), CoroutineSingletons.d)) goto L_3f;
      L_3e:
        return CoroutineSingletons.d;
      L_3f:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.RewardVerificationPollLauncher$launch$1$1
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

final class RewardVerificationPollLauncher$launch$1$1 extends SuspendLambda {
    final Function1 $onCompleted;
    final RewardVerificationResult $result;
    int label;

    public RewardVerificationPollLauncher$launch$1$1(Function1 p0, RewardVerificationResult p1, nv0 p2) {
        $onCompleted = p0;
        $result = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new RewardVerificationPollLauncher$launch$1$1($onCompleted, $result, p1);
        return new RewardVerificationPollLauncher$launch$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        RewardVerificationPollLauncher$launch$1$1.invoke(p0, p1);
        return RewardVerificationPollLauncher$launch$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        RewardVerificationPollLauncher$launch$1$1.create(p0, p1);
        RewardVerificationPollLauncher$launch$1$1.invokeSuspend(Unit.a);
        return RewardVerificationPollLauncher$launch$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_13;
        b.b(p0);
        $onCompleted.invoke($result);
        return Unit.a;
      L_13:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.RewardVerificationResult$Companion
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class RewardVerificationResult$Companion {
    private RewardVerificationResult$Companion() {
        new Object();
        return;
    }

    public RewardVerificationResult$Companion(DefaultConstructorMarker p0) {
        new RewardVerificationResult$Companion();
        return;
    }

    public static RewardVerificationResult verified$default(RewardVerificationResult$Companion p0, VerifiedReward p1, List p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        p0.verified(p1, EmptyList.d);
        return RewardVerificationResult$Companion.verified(..);
    }

    public final RewardVerificationResult verified(VerifiedReward p0) {
        p0.getClass();
        RewardVerificationResult$Companion.verified$default(this, p0, 0, 2, 0);
        return RewardVerificationResult$Companion.verified$default(..);
    }

    public final RewardVerificationResult verified(VerifiedReward p0, List p1) {
        p0.getClass();
        p1.getClass();
        new RewardVerificationResult$Storage$Verified(p0, p1);
        new RewardVerificationResult(new RewardVerificationResult$Storage$Verified(..), 0);
        return new RewardVerificationResult(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.RewardVerificationResult$Storage
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

abstract class RewardVerificationResult$Storage {
}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.RewardVerificationResult$Storage$Failed
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class RewardVerificationResult$Storage$Failed {
    public static final RewardVerificationResult$Storage$Failed INSTANCE;

    static <clinit>() {
        new RewardVerificationResult$Storage$Failed();
        INSTANCE = new RewardVerificationResult$Storage$Failed(..);
        return;
    }

    private RewardVerificationResult$Storage$Failed() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.RewardVerificationResult$Storage$Verified
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class RewardVerificationResult$Storage$Verified {
    private final List moreRewards;
    private final VerifiedReward reward;

    public RewardVerificationResult$Storage$Verified(VerifiedReward p0, List p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        reward = p0;
        moreRewards = p1;
        return;
    }

    public final List getMoreRewards() {
        return moreRewards;
    }

    public final VerifiedReward getReward() {
        return reward;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.VerifiedReward$Entitlement
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class VerifiedReward$Entitlement {
    private final Date expiresAt;
    private final String identifier;

    public VerifiedReward$Entitlement(String p0, Date p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        identifier = p0;
        expiresAt = p1;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(identifier, identifier);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(expiresAt, expiresAt);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final Date getExpiresAt() {
        return expiresAt;
    }

    public final String getIdentifier() {
        return identifier;
    }

    public int hashCode() {
        identifier.hashCode();
        expiresAt.hashCode();
        return Date.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Entitlement(identifier=");
        new StringBuilder(..).append(identifier);
        new StringBuilder(..).append(", expiresAt=");
        new StringBuilder(..).append(expiresAt);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.VerifiedReward$NoReward
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class VerifiedReward$NoReward {
    public static final VerifiedReward$NoReward INSTANCE;

    static <clinit>() {
        new VerifiedReward$NoReward();
        INSTANCE = new VerifiedReward$NoReward(..);
        return;
    }

    private VerifiedReward$NoReward() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.VerifiedReward$UnsupportedReward
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class VerifiedReward$UnsupportedReward {
    public static final VerifiedReward$UnsupportedReward INSTANCE;

    static <clinit>() {
        new VerifiedReward$UnsupportedReward();
        INSTANCE = new VerifiedReward$UnsupportedReward(..);
        return;
    }

    private VerifiedReward$UnsupportedReward() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.rewardverification.VerifiedReward$VirtualCurrency
// ============================================================
package com.revenuecat.purchases.ads.rewardverification;

public final class VerifiedReward$VirtualCurrency {
    private final int amount;
    private final String code;

    public VerifiedReward$VirtualCurrency(String p0, int p1) {
        p0.getClass();
        new Object();
        code = p0;
        amount = p1;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(code, code);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(amount, amount)) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final int getAmount() {
        return amount;
    }

    public final String getCode() {
        return code;
    }

    public int hashCode() {
        code.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("VirtualCurrency(code=");
        new StringBuilder(..).append(code);
        new StringBuilder(..).append(", amount=");
        db0.l(new StringBuilder(..), amount, 41);
        return db0.l(..);
    }

}

