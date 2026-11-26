// Package bundle: com.revenuecat.purchases.checkpoints (17 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.checkpoints.CheckpointEvent
// ============================================================
package com.revenuecat.purchases.checkpoints;

public final class CheckpointEvent {
    private final UUID id;
    private final String identifier;
    private final Date timestamp;

    public CheckpointEvent(String p0, UUID p1, Date p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        identifier = p0;
        id = p1;
        timestamp = p2;
        return;
    }

    public CheckpointEvent(String p0, UUID p1, Date p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_b;
        UUID.randomUUID();
        UUID.randomUUID(..).getClass();
      L_b:
        if (if-eqz(p3)) goto L_14;
        new Date();
      L_14:
        new CheckpointEvent(p0, UUID.randomUUID(..), new Date(..));
        return;
    }

    public static CheckpointEvent copy$default(CheckpointEvent p0, String p1, UUID p2, Date p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(identifier, id, timestamp);
        return CheckpointEvent.copy(..);
    }

    public final String component1() {
        return identifier;
    }

    public final UUID component2() {
        return id;
    }

    public final Date component3() {
        return timestamp;
    }

    public final CheckpointEvent copy(String p0, UUID p1, Date p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new CheckpointEvent(p0, p1, p2);
        return new CheckpointEvent(..);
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
        Intrinsics.c(id, id);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(timestamp, timestamp);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final UUID getId() {
        return id;
    }

    public final String getIdentifier() {
        return identifier;
    }

    public final Date getTimestamp() {
        return timestamp;
    }

    public int hashCode() {
        identifier.hashCode();
        db0.b(id, String.hashCode(..), 31);
        timestamp.hashCode();
        return Date.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CheckpointEvent(identifier=");
        new StringBuilder(..).append(identifier);
        new StringBuilder(..).append(", id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", timestamp=");
        new StringBuilder(..).append(timestamp);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.checkpoints.CheckpointResolution
// ============================================================
package com.revenuecat.purchases.checkpoints;

public abstract class CheckpointResolution {
    private CheckpointResolution() {
        new Object();
        return;
    }

    public CheckpointResolution(DefaultConstructorMarker p0) {
        new CheckpointResolution();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.checkpoints.CheckpointWorkflowResolver
// ============================================================
package com.revenuecat.purchases.checkpoints;

public abstract class CheckpointWorkflowResolver {
    public abstract Object resolve(String p0, Map p1, nv0 p2) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.checkpoints.CheckpointWorkflowResolverImpl
// ============================================================
package com.revenuecat.purchases.checkpoints;

public final class CheckpointWorkflowResolverImpl {
    private static final CheckpointWorkflowResolverImpl$Companion Companion = null;
    public static final String OFFERING_IDENTIFIER_PARAM = "offering_identifier";
    public static final String OFFERING_STEP_TYPE = "offering";
    public static final String SIMULATED_ERROR_CHECKPOINT_ID = "error_checkpoint";
    private final AudiencesConfigProvider audiencesConfigProvider;
    private final CheckpointsConfigProvider checkpointsConfigProvider;
    private final Function1 getOfferings;
    private final LocalRulesEvaluator localRulesEvaluator;
    private final UiConfigProvider uiConfigProvider;
    private final WorkflowManager workflowManager;

    static <clinit>() {
        new CheckpointWorkflowResolverImpl$Companion(0);
        Companion = new CheckpointWorkflowResolverImpl$Companion(..);
        return;
    }

    public CheckpointWorkflowResolverImpl(WorkflowManager p0, UiConfigProvider p1, CheckpointsConfigProvider p2, AudiencesConfigProvider p3, LocalRulesEvaluator p4, Function1 p5) {
        p4.getClass();
        p5.getClass();
        new Object();
        workflowManager = p0;
        uiConfigProvider = p1;
        checkpointsConfigProvider = p2;
        audiencesConfigProvider = p3;
        localRulesEvaluator = p4;
        getOfferings = p5;
        return;
    }

    public static final Object access$attemptResolve(CheckpointWorkflowResolverImpl p0, String p1, Map p2, nv0 p3) {
        p0.attemptResolve(p1, p2, p3);
        return CheckpointWorkflowResolverImpl.attemptResolve(..);
    }

    public static final AudiencesConfigProvider access$getAudiencesConfigProvider$p(CheckpointWorkflowResolverImpl p0) {
        return audiencesConfigProvider;
    }

    public static final Object access$loadOffering(CheckpointWorkflowResolverImpl p0, String p1, String p2, nv0 p3) {
        p0.loadOffering(p1, p2, p3);
        return CheckpointWorkflowResolverImpl.loadOffering(..);
    }

    public static final Object access$resolveOfferingRule(CheckpointWorkflowResolverImpl p0, String p1, CheckpointRule p2, WorkflowStep p3, nv0 p4) {
        p0.resolveOfferingRule(p1, p2, p3, p4);
        return CheckpointWorkflowResolverImpl.resolveOfferingRule(..);
    }

    public static final Object access$resolveRule(CheckpointWorkflowResolverImpl p0, String p1, WorkflowManager p2, CheckpointRule p3, UiConfig p4, nv0 p5) {
        p0.resolveRule(p1, p2, p3, p4, p5);
        return CheckpointWorkflowResolverImpl.resolveRule(..);
    }

    public static final Object access$resolveUiRule(CheckpointWorkflowResolverImpl p0, String p1, WorkflowManager p2, CheckpointRule p3, PublishedWorkflow p4, UiConfig p5, nv0 p6) {
        p0.resolveUiRule(p1, p2, p3, p4, p5, p6);
        return CheckpointWorkflowResolverImpl.resolveUiRule(..);
    }

    private final Object attemptResolve(String p0, Map p1, nv0 p2) {
        if (if-eqz(v0)) goto L_14;
        if (if-eqz(v3)) goto L_14;
        label = label;
      L_12:
      L_14:
        new CheckpointWorkflowResolverImpl$attemptResolve$1(this, p2);
      L_1a:
        if (if-eqz(label)) goto L_88;
        if (if-eq(label, 1)) goto L_76;
        if (if-eq(label, 2)) goto L_5e;
        if (if-eq(label, 3)) goto L_44;
        if (if-ne(label, 4)) goto L_3e;
        b.b(result);
      L_3e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_44:
        b.b(result);
      L_5b:
      L_5e:
        b.b(L$0);
      L_76:
        b.b(d);
      L_88:
        b.b(d);
        if (if-eqz(workflowManager)) goto L_1a7;
        if (if-eqz(uiConfigProvider)) goto L_1a7;
        if (if-eqz(checkpointsConfigProvider)) goto L_1a7;
        if (if-nez(audiencesConfigProvider)) goto L_9d;
      L_9d:
        L$0 = L$0;
        L$1 = L$1;
        L$2 = L$2;
        label = 1;
        checkpointsConfigProvider.resolveCheckpoint(L$1, p2);
        if (if-ne(CheckpointsConfigProvider.resolveCheckpoint(..), CoroutineSingletons.d)) goto L_ad;
      L_ad:
        if (if-eqz(audiencesConfigProvider)) goto L_172;
        CheckpointRulesResolution$Found.getCheckpoint();
        CheckpointResponse.getRules();
        CustomVariableKeyValidator.INSTANCE.validateAndFilter(L$2);
        new CheckpointWorkflowResolverImpl$attemptResolve$matchResult$1(L$0, 0);
        L$0 = L$0;
        L$1 = L$1;
        L$2 = CheckpointsConfigProvider.resolveCheckpoint(..);
        label = 2;
        localRulesEvaluator.match-BWLJW6A(CheckpointResponse.getRules(..), CustomVariableKeyValidator.validateAndFilter(..), new CheckpointWorkflowResolverImpl$attemptResolve$matchResult$1(..), p2);
        if (if-ne(LocalRulesEvaluator.match-BWLJW6A(..), CoroutineSingletons.d)) goto L_da;
      L_da:
      L_de:
        Result.b(LocalRulesEvaluator.match-BWLJW6A(..));
        if (if-nez(Result.b(..))) goto L_15a;
        checkpointsConfigProvider.isCurrent(CheckpointsConfigProvider.resolveCheckpoint(..));
        if (if-nez(CheckpointsConfigProvider.isCurrent(..))) goto L_ef;
        return 0;
      L_ef:
        if (if-nez(LocalRulesEvaluator.match-BWLJW6A(..))) goto L_f6;
        L$0.noMatch(L$1);
        return CheckpointWorkflowResolverImpl.noMatch(..);
      L_f6:
        L$0 = CheckpointWorkflowResolverImpl.noMatch(..);
        L$1 = L$1;
        L$2 = CheckpointsConfigProvider.resolveCheckpoint(..);
        L$3 = LocalRulesEvaluator.match-BWLJW6A(..);
        label = L$0;
        uiConfigProvider.getUiConfig(p2);
        if (if-ne(UiConfigProvider.getUiConfig(..), CoroutineSingletons.d)) goto L_109;
      L_109:
      L_10c:
      L_10f:
      L_117:
        LogWrapperKt.getCurrentLogHandler();
        db0.j("UI config could not be fetched for checkpoint '", L$1, "'.");
        LogHandler.e("[Purchases] - ERROR", db0.j(..), UiConfigProvider.getUiConfig(..));
      L_128:
        if (if-nez(0)) goto L_135;
        db0.j("UI config is unavailable for checkpoint '", L$1, "'.");
        CheckpointWorkflowResolverImpl.configurationUnavailable(db0.j(..));
        return CheckpointWorkflowResolverImpl.configurationUnavailable(..);
      L_135:
        L$0 = CheckpointsConfigProvider.resolveCheckpoint(..);
        L$1 = CheckpointWorkflowResolverImpl.configurationUnavailable(..);
        L$2 = 0;
        L$3 = 0;
        label = 4;
        CheckpointWorkflowResolverImpl.resolveRule(L$1, workflowManager, db0.j(..), 0, p2);
        if (if-ne(CheckpointWorkflowResolverImpl.resolveRule(..), CoroutineSingletons.d)) goto L_14a;
      L_149:
        return CoroutineSingletons.d;
      L_14a:
      L_14b:
        checkpointsConfigProvider.isCurrent(CheckpointWorkflowResolverImpl.configurationUnavailable(..));
        if (if-eqz(CheckpointsConfigProvider.isCurrent(..))) goto L_156;
      L_156:
        return CheckpointWorkflowResolverImpl.resolveRule(..);
        throw LogWrapperKt.getCurrentLogHandler(..);
      L_15a:
        g.l("The audiences for checkpoint '", L$1, "' could not be evaluated: ");
        Throwable.getMessage();
        g.l(..).append(Throwable.getMessage(..));
        g.l(..).toString();
        CheckpointWorkflowResolverImpl.configurationUnavailable(StringBuilder.toString(..));
        return CheckpointWorkflowResolverImpl.configurationUnavailable(..);
      L_172:
        Intrinsics.c("' could not be evaluated: ", CheckpointRulesResolution$NotConfigured.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_17f;
        CheckpointWorkflowResolverImpl.unknownCheckpoint(StringBuilder.toString(..));
        return CheckpointWorkflowResolverImpl.unknownCheckpoint(..);
      L_17f:
        Intrinsics.c("' could not be evaluated: ", CheckpointRulesResolution$Disabled.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_18e;
        CheckpointWorkflowResolverImpl.configurationUnavailable("The checkpoints configuration is disabled for this app.");
        return CheckpointWorkflowResolverImpl.configurationUnavailable(..);
      L_18e:
        Intrinsics.c("' could not be evaluated: ", CheckpointRulesResolution$Unavailable.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_1a3;
        db0.j("The rules for checkpoint '", "The checkpoints configuration is disabled for this app.", "' could not be read.");
        CheckpointWorkflowResolverImpl.configurationUnavailable(db0.j(..));
        return CheckpointWorkflowResolverImpl.configurationUnavailable(..);
      L_1a3:
        ra0.d();
        return CheckpointWorkflowResolverImpl.resolveRule(..);
      L_1a7:
        CheckpointWorkflowResolverImpl.configurationUnavailable("Checkpoints are not available: required configuration components are missing.");
        return CheckpointWorkflowResolverImpl.configurationUnavailable(..);
    }

    private final CheckpointResolution$NoAction configurationUnavailable(String p0) {
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", p0, 0);
        new CheckpointResolution$NoAction(CheckpointResolution$NoAction$Reason.CONFIGURATION_UNAVAILABLE);
        return new CheckpointResolution$NoAction(..);
    }

    private final Object loadOffering(String p0, String p1, nv0 p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new CheckpointWorkflowResolverImpl$loadOffering$1(this, p2);
      L_18:
        if (if-eqz(label)) goto L_3a;
        if (if-ne(label, 1)) goto L_34;
        b.b(result);
      L_34:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_3a:
        b.b(result);
        L$0 = L$0;
        L$1 = L$1;
        label = 1;
        getOfferings.invoke(new CheckpointWorkflowResolverImpl$loadOffering$1(..));
        if (if-ne(Function1.invoke(..), CoroutineSingletons.d)) goto L_4c;
        return CoroutineSingletons.d;
      L_4c:
        Function1.invoke(..).getAll();
        Offerings.getAll(..).get(L$1);
        return Map.get(..);
      L_59:
        LogWrapperKt.getCurrentLogHandler();
        g.l("Offerings could not be fetched for checkpoint '", L$0, "': ");
        Map.get(..).getError();
        g.l(..).append(PurchasesException.getError(..));
        g.l(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
        return 0;
    }

    private final CheckpointResolution$NoAction noMatch(String p0) {
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_33;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        new StringBuilder("No rule for checkpoint '");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append("' matched.");
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_33:
        new CheckpointResolution$NoAction(CheckpointResolution$NoAction$Reason.NO_MATCH);
        return new CheckpointResolution$NoAction(..);
    }

    private final Object resolveOfferingRule(String p0, CheckpointRule p1, WorkflowStep p2, nv0 p3) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new CheckpointWorkflowResolverImpl$resolveOfferingRule$1(this, p3);
      L_18:
        if (if-eqz(label)) goto L_3d;
        if (if-ne(label, 1)) goto L_37;
        b.b(result);
      L_37:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return L$2;
      L_3d:
        b.b(result);
        p2.getParamValues();
        WorkflowStep.getParamValues(..).get("offering_identifier");
        if (if-eqz("offering_identifier")) goto L_51;
      L_51:
      L_52:
        if (if-eqz(L$2)) goto L_d6;
        L$2.b();
        if (if-eqz(d.b(..))) goto L_5b;
      L_5b:
      L_5c:
        if (if-eqz(L$2)) goto L_d6;
        L$2.a();
        if (if-eqz(d.a(..))) goto L_d6;
        StringsKt.N(d.a(..));
        if (if-nez(StringsKt.N(..))) goto L_6b;
      L_6b:
        if (if-eqz(d.a(..))) goto L_d6;
        L$0 = "call to 'resume' before 'invoke' with coroutine";
        L$1 = L$1;
        L$2 = d.a(..);
        label = 1;
        CheckpointWorkflowResolverImpl.loadOffering(L$0, d.a(..), new CheckpointWorkflowResolverImpl$resolveOfferingRule$1(..));
        if (if-ne(CheckpointWorkflowResolverImpl.loadOffering(..), CoroutineSingletons.d)) goto L_7c;
        return CoroutineSingletons.d;
      L_7c:
        if (if-nez(CheckpointWorkflowResolverImpl.loadOffering(..))) goto L_8d;
        db0.j("offering '", d.a(..), "' was not found in offerings");
        CheckpointWorkflowResolverImpl.unservableRule(L$1, db0.j(..));
        return CheckpointWorkflowResolverImpl.unservableRule(..);
      L_8d:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        new StringBuilder("Checkpoint resolved to offering '");
        Offering.getIdentifier();
        new StringBuilder(..).append(Offering.getIdentifier(..));
        new StringBuilder(..).append("' from workflow '");
        L$1.getWorkflowId();
        new StringBuilder(..).append(CheckpointRule.getWorkflowId(..));
        new StringBuilder(..).append(39);
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_d0:
        new CheckpointResolution$MatchedOffering(CheckpointWorkflowResolverImpl.loadOffering(..));
        return new CheckpointResolution$MatchedOffering(..);
      L_d6:
        CheckpointWorkflowResolverImpl.unservableRule(StringBuilder.toString(..), "the offering step has no valid offering identifier");
        return CheckpointWorkflowResolverImpl.unservableRule(..);
    }

    private final Object resolveRule(String p0, WorkflowManager p1, CheckpointRule p2, UiConfig p3, nv0 p4) {
        if (if-eqz(v0)) goto L_14;
        if (if-eqz(v3)) goto L_14;
        label = label;
      L_12:
      L_14:
        new CheckpointWorkflowResolverImpl$resolveRule$1(this, p4);
      L_1a:
        if (if-eqz(label)) goto L_5c;
        if (if-eq(label, 1)) goto L_3a;
        if (if-eq(label, 2)) goto L_36;
        if (if-ne(label, 3)) goto L_30;
        b.b(result);
        return result;
      L_30:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_36:
        b.b(result);
        return result;
      L_3a:
        b.b(result);
      L_55:
      L_5c:
        b.b(result);
        L$3.getWorkflowId();
        L$0 = L$0;
        L$1 = CoroutineSingletons.d;
        L$2 = L$2;
        L$3 = L$3;
        L$4 = L$4;
        label = 1;
        L$2.getWorkflowBody(CheckpointRule.getWorkflowId(..), p4);
        if (if-ne(WorkflowManager.getWorkflowBody(..), CoroutineSingletons.d)) goto L_55;
      L_77:
        WorkflowManager.getWorkflowBody(..).getSteps();
        WorkflowManager.getWorkflowBody(..).getInitialStepId();
        PublishedWorkflow.getSteps(..).get(PublishedWorkflow.getInitialStepId(..));
        if (if-nez(Map.get(..))) goto L_90;
        L$0.unservableRule(L$3, "its initial step was not found");
        return CheckpointWorkflowResolverImpl.unservableRule(..);
      L_90:
        WorkflowStep.getType();
        Intrinsics.c(WorkflowStep.getType(..), "offering");
        if (if-eqz(Intrinsics.c(..))) goto L_c1;
        WorkflowManager.getWorkflowBody(..).getSteps();
        PublishedWorkflow.getSteps(..).size();
        if (if-eq(Map.size(..), 1)) goto L_ad;
        L$0.unservableRule(L$3, "an offering step cannot be mixed with other steps");
        return CheckpointWorkflowResolverImpl.unservableRule(..);
      L_ad:
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = 0;
        L$4 = 0;
        label = 2;
        L$0.resolveOfferingRule(CoroutineSingletons.d, L$3, CheckpointWorkflowResolverImpl.unservableRule(..), p4);
        if (if-ne(CheckpointWorkflowResolverImpl.resolveOfferingRule(..), CoroutineSingletons.d)) goto L_c0;
      L_c0:
        return CheckpointWorkflowResolverImpl.resolveOfferingRule(..);
      L_c1:
        WorkflowManager.getWorkflowBody(..).getSteps();
        PublishedWorkflow.getSteps(..).values();
        if (if-eqz(Intrinsics.c(..))) goto L_d9;
        Map.values(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_d9;
      L_d9:
        Map.values(..).iterator();
      L_dd:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_fa;
        Iterable.iterator(..).next();
        Iterator.next(..).getType();
        Intrinsics.c(WorkflowStep.getType(..), "offering");
        if (if-eqz(Intrinsics.c(..))) goto L_dd;
        L$0.unservableRule(L$3, "a UI workflow cannot contain offering steps");
        return CheckpointWorkflowResolverImpl.unservableRule(..);
      L_fa:
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = 0;
        L$4 = 0;
        label = 3;
        L$0.resolveUiRule(CoroutineSingletons.d, Map.size(..), L$3, WorkflowManager.getWorkflowBody(..), L$4, p4);
        if (if-ne(CheckpointWorkflowResolverImpl.resolveUiRule(..), CoroutineSingletons.d)) goto L_111;
      L_110:
        return CoroutineSingletons.d;
      L_111:
        return CheckpointWorkflowResolverImpl.resolveUiRule(..);
      L_116:
        new StringBuilder("it could not be loaded: ");
        CoroutineSingletons.d.getError();
        new StringBuilder(..).append(PurchasesException.getError(..));
        new StringBuilder(..).toString();
        L$0.unservableRule(L$3, StringBuilder.toString(..));
        return CheckpointWorkflowResolverImpl.unservableRule(..);
    }

    private final Object resolveUiRule(String p0, WorkflowManager p1, CheckpointRule p2, PublishedWorkflow p3, UiConfig p4, nv0 p5) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new CheckpointWorkflowResolverImpl$resolveUiRule$1(this, p5);
      L_18:
        if (if-eqz(label)) goto L_6d;
        if (if-eq(label, 1)) goto L_4a;
        if (if-ne(label, 2)) goto L_44;
        b.b(result);
      L_44:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_4a:
        b.b(result);
      L_6d:
        b.b(result);
        L$0 = L$0;
        L$1 = L$1;
        L$2 = L$2;
        L$3 = L$3;
        L$4 = L$4;
        L$5 = L$5;
        label = 1;
        L$2.offeringIdByWorkflowId(new CheckpointWorkflowResolverImpl$resolveUiRule$1(..));
        if (if-ne(WorkflowManager.offeringIdByWorkflowId(..), CoroutineSingletons.d)) goto L_85;
      L_85:
        L$3.getWorkflowId();
        Map.get(CheckpointRule.getWorkflowId(..));
      L_96:
        LogWrapperKt.getCurrentLogHandler();
        db0.j("Workflow offering metadata could not be fetched for checkpoint '", L$1, "'.");
        LogHandler.e("[Purchases] - ERROR", db0.j(..), Map.get(..));
      L_aa:
        if (if-nez(Map.get(..))) goto L_b3;
        L$0.unservableRule(L$3, "no offering is mapped to it in the workflows topic");
        return CheckpointWorkflowResolverImpl.unservableRule(..);
      L_b3:
        L$0 = CheckpointWorkflowResolverImpl.unservableRule(..);
        L$1 = L$4;
        L$2 = L$3;
        L$3 = L$2;
        L$4 = L$5;
        L$5 = Map.get(..);
        label = 2;
        CheckpointWorkflowResolverImpl.loadOffering("no offering is mapped to it in the workflows topic", Map.get(..), new CheckpointWorkflowResolverImpl$resolveUiRule$1(..));
        if (if-ne(CheckpointWorkflowResolverImpl.loadOffering(..), CoroutineSingletons.d)) goto L_c8;
      L_c7:
        return CoroutineSingletons.d;
      L_c8:
      L_cb:
        if (if-nez(CheckpointWorkflowResolverImpl.loadOffering(..))) goto L_dc;
        db0.j("offering '", Map.get(..), "' was not found in offerings");
        CheckpointWorkflowResolverImpl.unservableRule(L$3, db0.j(..));
        return CheckpointWorkflowResolverImpl.unservableRule(..);
      L_dc:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_11f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        new StringBuilder("Checkpoint resolved to workflow '");
        L$3.getWorkflowId();
        new StringBuilder(..).append(CheckpointRule.getWorkflowId(..));
        new StringBuilder(..).append("' (offering: ");
        Offering.getIdentifier();
        new StringBuilder(..).append(Offering.getIdentifier(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_11f:
        L$4.prewarmWorkflowAssets("' was not found in offerings", "offering '");
        new CheckpointResolution$MatchedWorkflow("' was not found in offerings", "offering '", CheckpointWorkflowResolverImpl.loadOffering(..));
        return new CheckpointResolution$MatchedWorkflow(..);
        throw new CheckpointResolution$MatchedWorkflow(..);
    }

    private final CheckpointResolution$NoAction unknownCheckpoint(String p0) {
        LogWrapperKt.getCurrentLogHandler();
        db0.j("Checkpoint '", p0, "' is not configured in the dashboard.");
        LogHandler.e("[Purchases] - ERROR", db0.j(..), 0);
        new CheckpointResolution$NoAction(CheckpointResolution$NoAction$Reason.UNKNOWN_CHECKPOINT);
        return new CheckpointResolution$NoAction(..);
    }

    private final CheckpointResolution$NoAction unservableRule(CheckpointRule p0, String p1) {
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("The matched checkpoint rule for workflow '");
        p0.getWorkflowId();
        new StringBuilder(..).append(CheckpointRule.getWorkflowId(..));
        new StringBuilder(..).append("' can't be served: ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append(46);
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_3f:
        new CheckpointResolution$NoAction(CheckpointResolution$NoAction$Reason.CONFIGURATION_UNAVAILABLE);
        return new CheckpointResolution$NoAction(..);
    }

    public Object resolve(String p0, Map p1, nv0 p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new CheckpointWorkflowResolverImpl$resolve$1(this, p2);
      L_18:
        if (if-eqz(label)) goto L_4c;
        if (if-eq(label, 1)) goto L_3a;
        if (if-ne(label, 2)) goto L_34;
        b.b(result);
      L_34:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_3a:
        b.b(result);
      L_4c:
        b.b(result);
        Intrinsics.c(L$1, "error_checkpoint");
        if (if-nez(Intrinsics.c(..))) goto L_c2;
        L$0 = L$0;
        L$1 = L$1;
        L$2 = L$2;
        label = 1;
        L$0.attemptResolve(L$1, L$2, new CheckpointWorkflowResolverImpl$resolve$1(..));
        if (if-ne(CheckpointWorkflowResolverImpl.attemptResolve(..), CoroutineSingletons.d)) goto L_66;
      L_66:
        if (if-eqz(CheckpointWorkflowResolverImpl.attemptResolve(..))) goto L_6b;
        return CheckpointWorkflowResolverImpl.attemptResolve(..);
      L_6b:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_9e;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Remote config changed while resolving checkpoint '");
        new StringBuilder(..).append(L$1);
        new StringBuilder(..).append("'; resolving it again.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_9e:
        L$0 = L$0;
        L$1 = L$1;
        L$2 = 0;
        label = 2;
        L$0.attemptResolve(L$1, L$2, new CheckpointWorkflowResolverImpl$resolve$1(..));
        if (if-ne(CheckpointWorkflowResolverImpl.attemptResolve(..), CoroutineSingletons.d)) goto L_ad;
      L_ac:
        return CoroutineSingletons.d;
      L_ad:
      L_b0:
        if (if-nez(CheckpointWorkflowResolverImpl.attemptResolve(..))) goto L_c1;
        db0.j("Remote config kept changing while resolving checkpoint '", L$1, "'.");
        L$0.configurationUnavailable(db0.j(..));
        return CheckpointWorkflowResolverImpl.configurationUnavailable(..);
      L_c1:
        return "'.";
      L_c2:
        new PurchasesError(PurchasesErrorCode.ConfigurationError, "Simulated error: checkpoint workflow not presentable.");
        LogUtilsKt.errorLog(new PurchasesError(..));
        new PurchasesException(new PurchasesError(..));
        throw new PurchasesException(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.checkpoints.CheckpointResolution$MatchedOffering
// ============================================================
package com.revenuecat.purchases.checkpoints;

public final class CheckpointResolution$MatchedOffering extends CheckpointResolution {
    private final Offering offering;

    public CheckpointResolution$MatchedOffering(Offering p0) {
        p0.getClass();
        new CheckpointResolution(0);
        offering = p0;
        return;
    }

    public static CheckpointResolution$MatchedOffering copy$default(CheckpointResolution$MatchedOffering p0, Offering p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(offering);
        return CheckpointResolution$MatchedOffering.copy(..);
    }

    public final Offering component1() {
        return offering;
    }

    public final CheckpointResolution$MatchedOffering copy(Offering p0) {
        p0.getClass();
        new CheckpointResolution$MatchedOffering(p0);
        return new CheckpointResolution$MatchedOffering(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(offering, offering);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Offering getOffering() {
        return offering;
    }

    public int hashCode() {
        offering.hashCode();
        return Offering.hashCode(..);
    }

    public String toString() {
        new StringBuilder("MatchedOffering(offering=");
        new StringBuilder(..).append(offering);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.checkpoints.CheckpointResolution$MatchedWorkflow
// ============================================================
package com.revenuecat.purchases.checkpoints;

public final class CheckpointResolution$MatchedWorkflow extends CheckpointResolution {
    private final Offering offering;
    private final UiConfig uiConfig;
    private final PublishedWorkflow workflow;

    public CheckpointResolution$MatchedWorkflow(PublishedWorkflow p0, UiConfig p1, Offering p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new CheckpointResolution(0);
        workflow = p0;
        uiConfig = p1;
        offering = p2;
        return;
    }

    public static CheckpointResolution$MatchedWorkflow copy$default(CheckpointResolution$MatchedWorkflow p0, PublishedWorkflow p1, UiConfig p2, Offering p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(workflow, uiConfig, offering);
        return CheckpointResolution$MatchedWorkflow.copy(..);
    }

    public final PublishedWorkflow component1() {
        return workflow;
    }

    public final UiConfig component2() {
        return uiConfig;
    }

    public final Offering component3() {
        return offering;
    }

    public final CheckpointResolution$MatchedWorkflow copy(PublishedWorkflow p0, UiConfig p1, Offering p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new CheckpointResolution$MatchedWorkflow(p0, p1, p2);
        return new CheckpointResolution$MatchedWorkflow(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(workflow, workflow);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(uiConfig, uiConfig);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(offering, offering);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final Offering getOffering() {
        return offering;
    }

    public final UiConfig getUiConfig() {
        return uiConfig;
    }

    public final PublishedWorkflow getWorkflow() {
        return workflow;
    }

    public int hashCode() {
        workflow.hashCode();
        uiConfig.hashCode();
        offering.hashCode();
        return Offering.hashCode(..);
    }

    public String toString() {
        new StringBuilder("MatchedWorkflow(workflow=");
        new StringBuilder(..).append(workflow);
        new StringBuilder(..).append(", uiConfig=");
        new StringBuilder(..).append(uiConfig);
        new StringBuilder(..).append(", offering=");
        new StringBuilder(..).append(offering);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.checkpoints.CheckpointResolution$NoAction
// ============================================================
package com.revenuecat.purchases.checkpoints;

public final class CheckpointResolution$NoAction extends CheckpointResolution {
    private final CheckpointResolution$NoAction$Reason reason;

    public CheckpointResolution$NoAction(CheckpointResolution$NoAction$Reason p0) {
        p0.getClass();
        new CheckpointResolution(0);
        reason = p0;
        return;
    }

    public static CheckpointResolution$NoAction copy$default(CheckpointResolution$NoAction p0, CheckpointResolution$NoAction$Reason p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(reason);
        return CheckpointResolution$NoAction.copy(..);
    }

    public final CheckpointResolution$NoAction$Reason component1() {
        return reason;
    }

    public final CheckpointResolution$NoAction copy(CheckpointResolution$NoAction$Reason p0) {
        p0.getClass();
        new CheckpointResolution$NoAction(p0);
        return new CheckpointResolution$NoAction(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(reason, reason)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public final CheckpointResolution$NoAction$Reason getReason() {
        return reason;
    }

    public int hashCode() {
        reason.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("NoAction(reason=");
        new StringBuilder(..).append(reason);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.checkpoints.CheckpointResolution$NoAction$Reason
// ============================================================
package com.revenuecat.purchases.checkpoints;

public final class CheckpointResolution$NoAction$Reason extends Enum {
    private static final CheckpointResolution$NoAction$Reason[] $VALUES;
    public static final CheckpointResolution$NoAction$Reason CONFIGURATION_UNAVAILABLE;
    public static final CheckpointResolution$NoAction$Reason NO_MATCH;
    public static final CheckpointResolution$NoAction$Reason UNKNOWN_CHECKPOINT;

    private static final CheckpointResolution$NoAction$Reason[] $values() {
        return v0;
    }

    static <clinit>() {
        new CheckpointResolution$NoAction$Reason("NO_MATCH", 0);
        NO_MATCH = new CheckpointResolution$NoAction$Reason(..);
        new CheckpointResolution$NoAction$Reason("CONFIGURATION_UNAVAILABLE", 1);
        CONFIGURATION_UNAVAILABLE = new CheckpointResolution$NoAction$Reason(..);
        new CheckpointResolution$NoAction$Reason("UNKNOWN_CHECKPOINT", 2);
        UNKNOWN_CHECKPOINT = new CheckpointResolution$NoAction$Reason(..);
        CheckpointResolution$NoAction$Reason.$values();
        $VALUES = CheckpointResolution$NoAction$Reason.$values(..);
        return;
    }

    private CheckpointResolution$NoAction$Reason(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static CheckpointResolution$NoAction$Reason valueOf(String p0) {
        Enum.valueOf(CheckpointResolution$NoAction$Reason.class, p0);
        return Enum.valueOf(..);
    }

    public static CheckpointResolution$NoAction$Reason[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.checkpoints.CheckpointWorkflowResolverImpl$AudienceUnavailableException
// ============================================================
package com.revenuecat.purchases.checkpoints;

final class CheckpointWorkflowResolverImpl$AudienceUnavailableException extends Exception {
    public CheckpointWorkflowResolverImpl$AudienceUnavailableException(String p0) {
        p0.getClass();
        new StringBuilder("audience '");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append("' could not be read");
        new StringBuilder(..).toString();
        new Exception(StringBuilder.toString(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.checkpoints.CheckpointWorkflowResolverImpl$Companion
// ============================================================
package com.revenuecat.purchases.checkpoints;

final class CheckpointWorkflowResolverImpl$Companion {
    private CheckpointWorkflowResolverImpl$Companion() {
        new Object();
        return;
    }

    public CheckpointWorkflowResolverImpl$Companion(DefaultConstructorMarker p0) {
        new CheckpointWorkflowResolverImpl$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.checkpoints.CheckpointWorkflowResolverImpl$attemptResolve$1
// ============================================================
package com.revenuecat.purchases.checkpoints;

final class CheckpointWorkflowResolverImpl$attemptResolve$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;
    final CheckpointWorkflowResolverImpl this$0;

    public CheckpointWorkflowResolverImpl$attemptResolve$1(CheckpointWorkflowResolverImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        CheckpointWorkflowResolverImpl.access$attemptResolve(this$0, 0, 0, this);
        return CheckpointWorkflowResolverImpl.access$attemptResolve(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.checkpoints.CheckpointWorkflowResolverImpl$attemptResolve$matchResult$1
// ============================================================
package com.revenuecat.purchases.checkpoints;

final class CheckpointWorkflowResolverImpl$attemptResolve$matchResult$1 extends SuspendLambda {
    Object L$0;
    int label;
    final CheckpointWorkflowResolverImpl this$0;

    public CheckpointWorkflowResolverImpl$attemptResolve$matchResult$1(CheckpointWorkflowResolverImpl p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CheckpointWorkflowResolverImpl$attemptResolve$matchResult$1(this$0, p1);
        L$0 = p0;
        return new CheckpointWorkflowResolverImpl$attemptResolve$matchResult$1(..);
    }

    public final Object invoke(CheckpointRule p0, nv0 p1) {
        CheckpointWorkflowResolverImpl$attemptResolve$matchResult$1.create(p0, p1);
        CheckpointWorkflowResolverImpl$attemptResolve$matchResult$1.invokeSuspend(Unit.a);
        return CheckpointWorkflowResolverImpl$attemptResolve$matchResult$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        CheckpointWorkflowResolverImpl$attemptResolve$matchResult$1.invoke(p0, p1);
        return CheckpointWorkflowResolverImpl$attemptResolve$matchResult$1.invoke(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_18;
        if (if-ne(label, 1)) goto L_11;
        b.b(p0);
      L_11:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_18:
        b.b(p0);
        CheckpointWorkflowResolverImpl.access$getAudiencesConfigProvider$p(this$0);
        L$0.getAudienceId();
        L$0 = L$0;
        label = 1;
        AudiencesConfigProvider.getAudience(CheckpointRule.getAudienceId(..), 0);
        if (if-ne(AudiencesConfigProvider.getAudience(..), CoroutineSingletons.d)) goto L_34;
        return CoroutineSingletons.d;
      L_34:
      L_37:
        if (if-eqz(AudiencesConfigProvider.getAudience(..))) goto L_42;
        Audience.getRules();
      L_42:
        Audience.getRules(..).getAudienceId();
        new CheckpointWorkflowResolverImpl$AudienceUnavailableException(CheckpointRule.getAudienceId(..));
        b.a(new CheckpointWorkflowResolverImpl$AudienceUnavailableException(..));
      L_51:
        Result.a(b.a(..));
        return Result.a(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.checkpoints.CheckpointWorkflowResolverImpl$loadOffering$1
// ============================================================
package com.revenuecat.purchases.checkpoints;

final class CheckpointWorkflowResolverImpl$loadOffering$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final CheckpointWorkflowResolverImpl this$0;

    public CheckpointWorkflowResolverImpl$loadOffering$1(CheckpointWorkflowResolverImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        CheckpointWorkflowResolverImpl.access$loadOffering(this$0, 0, 0, this);
        return CheckpointWorkflowResolverImpl.access$loadOffering(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.checkpoints.CheckpointWorkflowResolverImpl$resolve$1
// ============================================================
package com.revenuecat.purchases.checkpoints;

final class CheckpointWorkflowResolverImpl$resolve$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final CheckpointWorkflowResolverImpl this$0;

    public CheckpointWorkflowResolverImpl$resolve$1(CheckpointWorkflowResolverImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.resolve(0, 0, this);
        return CheckpointWorkflowResolverImpl.resolve(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.checkpoints.CheckpointWorkflowResolverImpl$resolveOfferingRule$1
// ============================================================
package com.revenuecat.purchases.checkpoints;

final class CheckpointWorkflowResolverImpl$resolveOfferingRule$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final CheckpointWorkflowResolverImpl this$0;

    public CheckpointWorkflowResolverImpl$resolveOfferingRule$1(CheckpointWorkflowResolverImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        CheckpointWorkflowResolverImpl.access$resolveOfferingRule(this$0, 0, 0, 0, this);
        return CheckpointWorkflowResolverImpl.access$resolveOfferingRule(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.checkpoints.CheckpointWorkflowResolverImpl$resolveRule$1
// ============================================================
package com.revenuecat.purchases.checkpoints;

final class CheckpointWorkflowResolverImpl$resolveRule$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    Object result;
    final CheckpointWorkflowResolverImpl this$0;

    public CheckpointWorkflowResolverImpl$resolveRule$1(CheckpointWorkflowResolverImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        CheckpointWorkflowResolverImpl.access$resolveRule(this$0, 0, 0, 0, 0, this);
        return CheckpointWorkflowResolverImpl.access$resolveRule(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.checkpoints.CheckpointWorkflowResolverImpl$resolveUiRule$1
// ============================================================
package com.revenuecat.purchases.checkpoints;

final class CheckpointWorkflowResolverImpl$resolveUiRule$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    Object result;
    final CheckpointWorkflowResolverImpl this$0;

    public CheckpointWorkflowResolverImpl$resolveUiRule$1(CheckpointWorkflowResolverImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        CheckpointWorkflowResolverImpl.access$resolveUiRule(this$0, 0, 0, 0, 0, 0, this);
        return CheckpointWorkflowResolverImpl.access$resolveUiRule(..);
    }

}

