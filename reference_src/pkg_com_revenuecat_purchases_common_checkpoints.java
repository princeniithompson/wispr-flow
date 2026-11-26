// Package bundle: com.revenuecat.purchases.common.checkpoints (19 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointResponse
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

public final class CheckpointResponse {
    public static final CheckpointResponse$Companion Companion;
    private final List rules;

    static <clinit>() {
        new CheckpointResponse$Companion(0);
        Companion = new CheckpointResponse$Companion(..);
        return;
    }

    public CheckpointResponse() {
        new CheckpointResponse(0, 1, 0);
        return;
    }

    public CheckpointResponse(int p0, List p1, ih5 p2) {
        new Object();
        if (if-nez(p0)) goto L_c;
        rules = EmptyList.d;
        return;
      L_c:
        rules = p1;
        return;
    }

    public CheckpointResponse(List p0) {
        p0.getClass();
        new Object();
        rules = p0;
        return;
    }

    public CheckpointResponse(List p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_6;
      L_6:
        new CheckpointResponse(EmptyList.d);
        return;
    }

    public static CheckpointResponse copy$default(CheckpointResponse p0, List p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(rules);
        return CheckpointResponse.copy(..);
    }

    public static void getRules$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CheckpointResponse p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        Intrinsics.c(rules, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_19;
      L_11:
        p1.V(p2, 0, CheckpointRulesSerializer.INSTANCE, rules);
      L_19:
        return;
    }

    public final List component1() {
        return rules;
    }

    public final CheckpointResponse copy(List p0) {
        p0.getClass();
        new CheckpointResponse(p0);
        return new CheckpointResponse(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(rules, rules);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final List getRules() {
        return rules;
    }

    public int hashCode() {
        rules.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CheckpointResponse(rules=");
        db0.q(new StringBuilder(..), rules, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointResponseKt
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

public final class CheckpointResponseKt {
    private static final KSerializer checkpointRuleListSerializer;

    static <clinit>() {
        CheckpointRule.Companion.serializer();
        Object.getClass();
        new ep(CheckpointRule$Companion.serializer(..), 0);
        checkpointRuleListSerializer = new ep(..);
        return;
    }

    public static final KSerializer access$getCheckpointRuleListSerializer$p() {
        return CheckpointResponseKt.checkpointRuleListSerializer;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointRule
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

public final class CheckpointRule {
    public static final CheckpointRule$Companion Companion;
    private final String audienceId;
    private final String id;
    private final String workflowId;

    static <clinit>() {
        new CheckpointRule$Companion(0);
        Companion = new CheckpointRule$Companion(..);
        return;
    }

    public CheckpointRule(int p0, String p1, String p2, String p3, ih5 p4) {
        if (if-ne(6, p4)) goto L_17;
        new Object();
        if (if-nez(p0)) goto L_10;
        id = 0;
      L_10:
        id = p1;
      L_12:
        audienceId = p2;
        workflowId = p3;
        return;
      L_17:
        CheckpointRule$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 6, CheckpointRule$$serializer.getDescriptor(..));
        throw 0;
    }

    public CheckpointRule(String p0, String p1, String p2) {
        p1.getClass();
        p2.getClass();
        new Object();
        id = p0;
        audienceId = p1;
        workflowId = p2;
        return;
    }

    public CheckpointRule(String p0, String p1, String p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        new CheckpointRule(0, p1, p2);
        return;
    }

    public static CheckpointRule copy$default(CheckpointRule p0, String p1, String p2, String p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(id, audienceId, workflowId);
        return CheckpointRule.copy(..);
    }

    public static void getAudienceId$annotations() {
        return;
    }

    public static void getWorkflowId$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CheckpointRule p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(id)) goto L_13;
      L_b:
        p1.A(p2, 0, bw5.a, id);
      L_13:
        p1.U(p2, 1, audienceId);
        p1.U(p2, 2, workflowId);
        return;
    }

    public final String component1() {
        return id;
    }

    public final String component2() {
        return audienceId;
    }

    public final String component3() {
        return workflowId;
    }

    public final CheckpointRule copy(String p0, String p1, String p2) {
        p1.getClass();
        p2.getClass();
        new CheckpointRule(p0, p1, p2);
        return new CheckpointRule(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(id, id);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(audienceId, audienceId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(workflowId, workflowId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final String getAudienceId() {
        return audienceId;
    }

    public final String getId() {
        return id;
    }

    public final String getWorkflowId() {
        return workflowId;
    }

    public int hashCode() {
        if (if-nez(id)) goto L_6;
      L_6:
        0.hashCode();
      L_a:
        xp5.f(String.hashCode(..), audienceId, 31);
        workflowId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CheckpointRule(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", audienceId=");
        new StringBuilder(..).append(audienceId);
        new StringBuilder(..).append(", workflowId=");
        sx2.r(new StringBuilder(..), workflowId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointRulesResolution
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

public abstract class CheckpointRulesResolution {
    private CheckpointRulesResolution() {
        new Object();
        return;
    }

    public CheckpointRulesResolution(DefaultConstructorMarker p0) {
        new CheckpointRulesResolution();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointRulesSerializer
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

public final class CheckpointRulesSerializer {
    public static final CheckpointRulesSerializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new CheckpointRulesSerializer();
        INSTANCE = new CheckpointRulesSerializer(..);
        CheckpointResponseKt.access$getCheckpointRuleListSerializer$p();
        kh5.getDescriptor();
        descriptor = kh5.getDescriptor(..);
        return;
    }

    private CheckpointRulesSerializer() {
        new Object();
        return;
    }

    private final CheckpointRule decodeRule(qv2 p0, b p1) {
        p0.d();
        qv2.d(..).getClass();
        CheckpointRule.Companion.serializer();
        qv2.d(..).a(CheckpointRule$Companion.serializer(..), p1);
        CheckpointRulesSerializer.validateRule(xu2.a(..));
        return CheckpointRulesSerializer.validateRule(..);
        CheckpointRulesSerializer.skipRule("invalid structure");
        return CheckpointRulesSerializer.skipRule(..);
    }

    private final CheckpointRule skipRule(String p0) {
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_33;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("Skipping malformed checkpoint rule: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(46);
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_33:
        return 0;
    }

    private final CheckpointRule validateRule(CheckpointRule p0) {
        p0.getAudienceId();
        CheckpointRule.getAudienceId(..).length();
        if (if-nez(CharSequence.length(..))) goto L_d;
      L_d:
        p0.getWorkflowId();
        CheckpointRule.getWorkflowId(..).length();
        if (if-nez(CharSequence.length(..))) goto L_1a;
      L_1a:
      L_1b:
        if (if-nez(0)) goto L_1e;
        return p0;
      L_1e:
        CheckpointRulesSerializer.skipRule(0);
        return CheckpointRulesSerializer.skipRule(..);
    }

    public Object deserialize(Decoder p0) {
        CheckpointRulesSerializer.deserialize(p0);
        return CheckpointRulesSerializer.deserialize(..);
    }

    public List deserialize(Decoder p0) {
        p0.getClass();
        if (if-eqz(this)) goto L_a;
      L_a:
      L_b:
        if (if-eqz(0)) goto L_70;
        0.k();
        Intrinsics.c(qv2.k(..), JsonNull.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_1c;
        return EmptyList.d;
      L_1c:
        if (if-eqz(Intrinsics.c(..))) goto L_44;
        new ArrayList();
        EmptyList.d.iterator();
      L_2b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_43;
        Iterable.iterator(..).next();
        CheckpointRulesSerializer.INSTANCE.decodeRule(0, Iterator.next(..));
        if (if-eqz(CheckpointRulesSerializer.decodeRule(..))) goto L_2b;
        new ArrayList(..).add(CheckpointRulesSerializer.decodeRule(..));
      L_43:
        return new ArrayList(..);
      L_44:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_6d;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.w(StringBuilder.toString(..), "Skipping malformed checkpoint rules: expected an array.");
      L_6d:
        return EmptyList.d;
      L_70:
        new IllegalArgumentException("Checkpoint rules can only be deserialized from JSON.");
        throw new IllegalArgumentException(..);
    }

    public SerialDescriptor getDescriptor() {
        return CheckpointRulesSerializer.descriptor;
    }

    public void serialize(Encoder p0, Object p1) {
        CheckpointRulesSerializer.serialize(p0, p1);
        return;
    }

    public void serialize(Encoder p0, List p1) {
        p0.getClass();
        p1.getClass();
        CheckpointResponseKt.access$getCheckpointRuleListSerializer$p();
        kh5.serialize(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointsConfigProvider
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

public final class CheckpointsConfigProvider {
    private final RemoteConfigManager manager;

    public CheckpointsConfigProvider(RemoteConfigManager p0) {
        p0.getClass();
        new Object();
        manager = p0;
        return;
    }

    public static final Object access$attemptRead(CheckpointsConfigProvider p0, String p1, nv0 p2) {
        p0.attemptRead(p1, p2);
        return CheckpointsConfigProvider.attemptRead(..);
    }

    public static final Object access$classifyUnresolved(CheckpointsConfigProvider p0, String p1, nv0 p2) {
        p0.classifyUnresolved(p1, p2);
        return CheckpointsConfigProvider.classifyUnresolved(..);
    }

    public static final Object access$readCheckpoint(CheckpointsConfigProvider p0, String p1, int p2, nv0 p3) {
        p0.readCheckpoint(p1, p2, p3);
        return CheckpointsConfigProvider.readCheckpoint(..);
    }

    private final Object attemptRead(String p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new CheckpointsConfigProvider$attemptRead$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_38;
        if (if-ne(label, 1)) goto L_32;
        b.b(result);
      L_32:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_38:
        b.b(I$0);
        manager.getConfigGeneration();
        L$0 = "call to 'resume' before 'invoke' with coroutine";
        I$0 = RemoteConfigManager.getConfigGeneration(..);
        label = 1;
        CheckpointsConfigProvider.readCheckpoint(result, RemoteConfigManager.getConfigGeneration(..), new CheckpointsConfigProvider$attemptRead$1(..));
        if (if-ne(CheckpointsConfigProvider.readCheckpoint(..), CoroutineSingletons.d)) goto L_4e;
        return CoroutineSingletons.d;
      L_4e:
        manager.getConfigGeneration();
        if (if-ne(RemoteConfigManager.getConfigGeneration(..), RemoteConfigManager.getConfigGeneration(..))) goto L_59;
        return CheckpointsConfigProvider.readCheckpoint(..);
      L_59:
        return 0;
    }

    private final Object classifyUnresolved(String p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new CheckpointsConfigProvider$classifyUnresolved$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_35;
        if (if-ne(label, 1)) goto L_2e;
        b.b(result);
      L_2e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_35:
        b.b(result);
        manager.isDisabled();
        if (if-eqz(RemoteConfigManager.isDisabled(..))) goto L_74;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_71;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Remote config is disabled (4xx); checkpoint '");
        new StringBuilder(..).append(L$0);
        new StringBuilder(..).append("' cannot be resolved.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_71:
        return CheckpointRulesResolution$Disabled.INSTANCE;
      L_74:
        L$0 = StringBuilder.toString(..);
        label = 1;
        manager.committedTopicOrNull(RemoteConfigTopic.CheckpointRules, new StringBuilder(..));
        if (if-ne(RemoteConfigManager.committedTopicOrNull(..), "Remote config is disabled (4xx); checkpoint '")) goto L_83;
        return "Remote config is disabled (4xx); checkpoint '";
      L_83:
        if (if-nez(RemoteConfigManager.committedTopicOrNull(..))) goto L_bb;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_b8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("The checkpoint_rules topic is not committed; checkpoint '");
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append("' is unknown.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_b8:
        return CheckpointRulesResolution$Unavailable.INSTANCE;
      L_bb:
        ConfigTopic.containsKey(StringBuilder.toString(..));
        if (if-eqz(ConfigTopic.containsKey(..))) goto L_f5;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_f2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Checkpoint '");
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append("' is published, but its rules could not be read.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_f2:
        return CheckpointRulesResolution$Unavailable.INSTANCE;
      L_f5:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_126;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("The checkpoint_rules topic carries no item for '");
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append("'; it is not configured.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_126:
        return CheckpointRulesResolution$NotConfigured.INSTANCE;
    }

    private final Object readCheckpoint(String p0, int p1, nv0 p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new CheckpointsConfigProvider$readCheckpoint$1(this, p2);
      L_18:
        if (if-eqz(label)) goto L_40;
        if (if-eq(label, 1)) goto L_31;
        if (if-ne(label, 2)) goto L_2b;
        b.b(result);
        return result;
      L_2b:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_31:
        b.b(result);
      L_40:
        b.b(result);
        new CheckpointsConfigProvider$readCheckpoint$$inlined$blobData$1(L$1);
        L$0 = L$0;
        L$1 = L$1;
        I$0 = I$0;
        label = 1;
        manager.blobData(RemoteConfigTopic.CheckpointRules, L$1, new CheckpointsConfigProvider$readCheckpoint$$inlined$blobData$1(..), new CheckpointsConfigProvider$readCheckpoint$1(..));
        if (if-ne(RemoteConfigManager.blobData(..), CoroutineSingletons.d)) goto L_5b;
      L_5b:
        if (if-eqz(RemoteConfigManager.blobData(..))) goto L_65;
        new CheckpointRulesResolution$Found(RemoteConfigManager.blobData(..), I$0);
        return new CheckpointRulesResolution$Found(..);
      L_65:
        L$0 = 0;
        L$1 = 0;
        label = 2;
        CheckpointsConfigProvider.classifyUnresolved(L$1, new CheckpointsConfigProvider$readCheckpoint$1(..));
        if (if-ne(CheckpointsConfigProvider.classifyUnresolved(..), CoroutineSingletons.d)) goto L_72;
      L_71:
        return CoroutineSingletons.d;
      L_72:
        return CheckpointsConfigProvider.classifyUnresolved(..);
    }

    public final boolean isCurrent(CheckpointRulesResolution$Found p0) {
        p0.getClass();
        manager.getConfigGeneration();
        p0.getConfigGeneration();
        if (if-ne(RemoteConfigManager.getConfigGeneration(..), CheckpointRulesResolution$Found.getConfigGeneration(..))) goto L_11;
        return 1;
      L_11:
        return 0;
    }

    public final Object resolveCheckpoint(String p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new CheckpointsConfigProvider$resolveCheckpoint$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_3e;
        if (if-eq(label, 1)) goto L_31;
        if (if-ne(label, 2)) goto L_2b;
        b.b(result);
      L_2b:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_31:
        b.b(result);
      L_3e:
        b.b(result);
        L$0 = L$0;
        L$1 = L$1;
        label = 1;
        L$0.attemptRead(L$1, new CheckpointsConfigProvider$resolveCheckpoint$1(..));
        if (if-ne(CheckpointsConfigProvider.attemptRead(..), CoroutineSingletons.d)) goto L_4e;
      L_4e:
        if (if-eqz(CheckpointsConfigProvider.attemptRead(..))) goto L_53;
        return CheckpointsConfigProvider.attemptRead(..);
      L_53:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_86;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Remote config changed while resolving checkpoint '");
        new StringBuilder(..).append(L$1);
        new StringBuilder(..).append("'; reading it again.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_86:
        L$0 = 0;
        L$1 = 0;
        label = 2;
        L$0.attemptRead(L$1, new CheckpointsConfigProvider$resolveCheckpoint$1(..));
        if (if-ne(CheckpointsConfigProvider.attemptRead(..), CoroutineSingletons.d)) goto L_93;
      L_92:
        return CoroutineSingletons.d;
      L_93:
        if (if-nez(CheckpointsConfigProvider.attemptRead(..))) goto L_9a;
        return CheckpointRulesResolution$Unavailable.INSTANCE;
      L_9a:
        return CheckpointsConfigProvider.attemptRead(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointResponse$$serializer
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

public final class CheckpointResponse$$serializer {
    public static final CheckpointResponse$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CheckpointResponse$$serializer();
        INSTANCE = new CheckpointResponse$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.checkpoints.CheckpointResponse", new CheckpointResponse$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("rules", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CheckpointResponse$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public CheckpointResponse deserialize(Decoder p0) {
        p0.getClass();
        CheckpointResponse$$serializer.getDescriptor();
        p0.a(CheckpointResponse$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(CheckpointResponse$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).c0(CheckpointResponse$$serializer.getDescriptor(..), 0, CheckpointRulesSerializer.INSTANCE, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(CheckpointResponse$$serializer.getDescriptor(..));
        new CheckpointResponse(1, kp0.c0(..), 0);
        return new CheckpointResponse(..);
    }

    public Object deserialize(Decoder p0) {
        CheckpointResponse$$serializer.deserialize(p0);
        return CheckpointResponse$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CheckpointResponse$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CheckpointResponse p1) {
        p0.getClass();
        p1.getClass();
        CheckpointResponse$$serializer.getDescriptor();
        p0.a(CheckpointResponse$$serializer.getDescriptor(..));
        CheckpointResponse.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CheckpointResponse$$serializer.getDescriptor(..));
        Encoder.a(..).b(CheckpointResponse$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CheckpointResponse$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointResponse$Companion
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

public final class CheckpointResponse$Companion {
    private CheckpointResponse$Companion() {
        new Object();
        return;
    }

    public CheckpointResponse$Companion(DefaultConstructorMarker p0) {
        new CheckpointResponse$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CheckpointResponse$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointRule$$serializer
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

public final class CheckpointRule$$serializer {
    public static final CheckpointRule$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CheckpointRule$$serializer();
        INSTANCE = new CheckpointRule$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.checkpoints.CheckpointRule", new CheckpointRule$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("id", 1);
        PluginGeneratedSerialDescriptor.j("audience_id", 0);
        PluginGeneratedSerialDescriptor.j("workflow_id", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CheckpointRule$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(bw5.a);
        return 3;
    }

    public CheckpointRule deserialize(Decoder p0) {
        p0.getClass();
        CheckpointRule$$serializer.getDescriptor();
        p0.a(CheckpointRule$$serializer.getDescriptor(..));
      L_13:
        if (if-eqz(1)) goto L_43;
        Decoder.a(..).u(CheckpointRule$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_41;
        if (if-eqz(kp0.u(..))) goto L_35;
        if (if-eq(kp0.u(..), 1)) goto L_2e;
        if (if-ne(kp0.u(..), 2)) goto L_2a;
        Decoder.a(..).r(CheckpointRule$$serializer.getDescriptor(..), 2);
      L_2a:
        l61.f(kp0.u(..));
        return 0;
      L_2e:
        Decoder.a(..).r(CheckpointRule$$serializer.getDescriptor(..), 1);
      L_35:
        Decoder.a(..).a0(CheckpointRule$$serializer.getDescriptor(..), 0, bw5.a, 0);
      L_41:
      L_43:
        Decoder.a(..).b(CheckpointRule$$serializer.getDescriptor(..));
        new CheckpointRule(0, kp0.a0(..), kp0.r(..), kp0.r(..), 0);
        return new CheckpointRule(..);
    }

    public Object deserialize(Decoder p0) {
        CheckpointRule$$serializer.deserialize(p0);
        return CheckpointRule$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CheckpointRule$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CheckpointRule p1) {
        p0.getClass();
        p1.getClass();
        CheckpointRule$$serializer.getDescriptor();
        p0.a(CheckpointRule$$serializer.getDescriptor(..));
        CheckpointRule.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CheckpointRule$$serializer.getDescriptor(..));
        Encoder.a(..).b(CheckpointRule$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CheckpointRule$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointRule$Companion
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

public final class CheckpointRule$Companion {
    private CheckpointRule$Companion() {
        new Object();
        return;
    }

    public CheckpointRule$Companion(DefaultConstructorMarker p0) {
        new CheckpointRule$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CheckpointRule$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointRulesResolution$Disabled
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

public final class CheckpointRulesResolution$Disabled extends CheckpointRulesResolution {
    public static final CheckpointRulesResolution$Disabled INSTANCE;

    static <clinit>() {
        new CheckpointRulesResolution$Disabled();
        INSTANCE = new CheckpointRulesResolution$Disabled(..);
        return;
    }

    private CheckpointRulesResolution$Disabled() {
        new CheckpointRulesResolution(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointRulesResolution$Found
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

public final class CheckpointRulesResolution$Found extends CheckpointRulesResolution {
    private final CheckpointResponse checkpoint;
    private final int configGeneration;

    public CheckpointRulesResolution$Found(CheckpointResponse p0, int p1) {
        p0.getClass();
        new CheckpointRulesResolution(0);
        checkpoint = p0;
        configGeneration = p1;
        return;
    }

    public static CheckpointRulesResolution$Found copy$default(CheckpointRulesResolution$Found p0, CheckpointResponse p1, int p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(checkpoint, configGeneration);
        return CheckpointRulesResolution$Found.copy(..);
    }

    public final CheckpointResponse component1() {
        return checkpoint;
    }

    public final int component2() {
        return configGeneration;
    }

    public final CheckpointRulesResolution$Found copy(CheckpointResponse p0, int p1) {
        p0.getClass();
        new CheckpointRulesResolution$Found(p0, p1);
        return new CheckpointRulesResolution$Found(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(checkpoint, checkpoint);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(configGeneration, configGeneration)) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final CheckpointResponse getCheckpoint() {
        return checkpoint;
    }

    public final int getConfigGeneration() {
        return configGeneration;
    }

    public int hashCode() {
        checkpoint.hashCode();
        Integer.hashCode(configGeneration);
        return Integer.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Found(checkpoint=");
        new StringBuilder(..).append(checkpoint);
        new StringBuilder(..).append(", configGeneration=");
        db0.l(new StringBuilder(..), configGeneration, 41);
        return db0.l(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointRulesResolution$NotConfigured
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

public final class CheckpointRulesResolution$NotConfigured extends CheckpointRulesResolution {
    public static final CheckpointRulesResolution$NotConfigured INSTANCE;

    static <clinit>() {
        new CheckpointRulesResolution$NotConfigured();
        INSTANCE = new CheckpointRulesResolution$NotConfigured(..);
        return;
    }

    private CheckpointRulesResolution$NotConfigured() {
        new CheckpointRulesResolution(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointRulesResolution$Unavailable
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

public final class CheckpointRulesResolution$Unavailable extends CheckpointRulesResolution {
    public static final CheckpointRulesResolution$Unavailable INSTANCE;

    static <clinit>() {
        new CheckpointRulesResolution$Unavailable();
        INSTANCE = new CheckpointRulesResolution$Unavailable(..);
        return;
    }

    private CheckpointRulesResolution$Unavailable() {
        new CheckpointRulesResolution(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointsConfigProvider$attemptRead$1
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

final class CheckpointsConfigProvider$attemptRead$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    Object result;
    final CheckpointsConfigProvider this$0;

    public CheckpointsConfigProvider$attemptRead$1(CheckpointsConfigProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        CheckpointsConfigProvider.access$attemptRead(this$0, 0, this);
        return CheckpointsConfigProvider.access$attemptRead(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointsConfigProvider$classifyUnresolved$1
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

final class CheckpointsConfigProvider$classifyUnresolved$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final CheckpointsConfigProvider this$0;

    public CheckpointsConfigProvider$classifyUnresolved$1(CheckpointsConfigProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        CheckpointsConfigProvider.access$classifyUnresolved(this$0, 0, this);
        return CheckpointsConfigProvider.access$classifyUnresolved(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointsConfigProvider$readCheckpoint$$inlined$blobData$1
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

public final class CheckpointsConfigProvider$readCheckpoint$$inlined$blobData$1 extends Lambda {
    final String $itemKey;

    public CheckpointsConfigProvider$readCheckpoint$$inlined$blobData$1(String p0) {
        $itemKey = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        CheckpointsConfigProvider$readCheckpoint$$inlined$blobData$1.invoke(p0);
        return CheckpointsConfigProvider$readCheckpoint$$inlined$blobData$1.invoke(..);
    }

    public final Object invoke(byte[] p0) {
        p0.getClass();
        JsonTools.INSTANCE.getJson();
        d.k(p0);
        JsonTools.getJson(..).getClass();
        CheckpointResponse.Companion.serializer();
        JsonTools.getJson(..).b(d.k(..), CheckpointResponse$Companion.serializer(..));
        return xu2.b(..);
        LogWrapperKt.getCurrentLogHandler();
        db0.j("Failed to parse remote config blob for item '", $itemKey, "' as JSON.");
        LogHandler.e("[Purchases] - ERROR", db0.j(..), d.k(..));
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointsConfigProvider$readCheckpoint$1
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

final class CheckpointsConfigProvider$readCheckpoint$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final CheckpointsConfigProvider this$0;

    public CheckpointsConfigProvider$readCheckpoint$1(CheckpointsConfigProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        CheckpointsConfigProvider.access$readCheckpoint(this$0, 0, 0, this);
        return CheckpointsConfigProvider.access$readCheckpoint(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.checkpoints.CheckpointsConfigProvider$resolveCheckpoint$1
// ============================================================
package com.revenuecat.purchases.common.checkpoints;

final class CheckpointsConfigProvider$resolveCheckpoint$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final CheckpointsConfigProvider this$0;

    public CheckpointsConfigProvider$resolveCheckpoint$1(CheckpointsConfigProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.resolveCheckpoint(0, this);
        return CheckpointsConfigProvider.resolveCheckpoint(..);
    }

}

