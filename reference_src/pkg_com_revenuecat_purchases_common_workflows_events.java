// Package bundle: com.revenuecat.purchases.common.workflows.events (15 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.events.WorkflowEvent
// ============================================================
package com.revenuecat.purchases.common.workflows.events;

public abstract class WorkflowEvent {
    private static final y63 $cachedSerializer$delegate;
    public static final WorkflowEvent$Companion Companion;

    static <clinit>() {
        new WorkflowEvent$Companion(0);
        Companion = new WorkflowEvent$Companion(..);
        a.a(LazyThreadSafetyMode.e, WorkflowEvent$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private WorkflowEvent() {
        new Object();
        return;
    }

    public WorkflowEvent(int p0, ih5 p1) {
        new Object();
        return;
    }

    public WorkflowEvent(DefaultConstructorMarker p0) {
        new WorkflowEvent();
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return WorkflowEvent.$cachedSerializer$delegate;
    }

    public static final void write$Self(WorkflowEvent p0, lp0 p1, SerialDescriptor p2) {
        return;
    }

    public abstract WorkflowEvent$CreationData getCreationData() {
        // native or abstract
    }

    public abstract String getStepId() {
        // native or abstract
    }

    public abstract String getTraceId() {
        // native or abstract
    }

    public abstract String getWorkflowId() {
        // native or abstract
    }

    public boolean isPriorityEvent() {
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.events.WorkflowEvent$Close
// ============================================================
package com.revenuecat.purchases.common.workflows.events;

public final class WorkflowEvent$Close extends WorkflowEvent {
    public static final WorkflowEvent$Close$Companion Companion;
    private final WorkflowEvent$CreationData creationData;
    private final Boolean isFirstStep;
    private final Boolean isLastStep;
    private final String stepId;
    private final String traceId;
    private final String workflowId;

    static <clinit>() {
        new WorkflowEvent$Close$Companion(0);
        Companion = new WorkflowEvent$Close$Companion(..);
        return;
    }

    public WorkflowEvent$Close(int p0, WorkflowEvent$CreationData p1, String p2, String p3, String p4, Boolean p5, Boolean p6, ih5 p7) {
        if (if-ne(15, v0)) goto L_25;
        new WorkflowEvent(p0, p7);
        creationData = p1;
        workflowId = p2;
        stepId = p3;
        traceId = p4;
        if (if-nez(p1)) goto L_19;
        isFirstStep = 0;
      L_19:
        isFirstStep = p5;
      L_1b:
        if (if-nez(p0)) goto L_22;
        isLastStep = 0;
        return;
      L_22:
        isLastStep = p6;
        return;
      L_25:
        WorkflowEvent$Close$$serializer.getDescriptor();
        de4.H(p0, 15, WorkflowEvent$Close$$serializer.getDescriptor(..));
        throw 0;
    }

    public WorkflowEvent$Close(WorkflowEvent$CreationData p0, String p1, String p2, String p3, Boolean p4, Boolean p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new WorkflowEvent(0);
        creationData = p0;
        workflowId = p1;
        stepId = p2;
        traceId = p3;
        isFirstStep = p4;
        isLastStep = p5;
        return;
    }

    public WorkflowEvent$Close(WorkflowEvent$CreationData p0, String p1, String p2, String p3, Boolean p4, Boolean p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_b;
      L_b:
        new WorkflowEvent$Close(p0, p1, p2, p3, 0, 0);
        return;
    }

    public static WorkflowEvent$Close copy$default(WorkflowEvent$Close p0, WorkflowEvent$CreationData p1, String p2, String p3, String p4, Boolean p5, Boolean p6, int p7, Object p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p8)) goto L_c;
      L_c:
        if (if-eqz(p8)) goto L_12;
      L_12:
        if (if-eqz(p8)) goto L_18;
      L_18:
        if (if-eqz(p8)) goto L_1e;
      L_1e:
        if (if-eqz(p7)) goto L_24;
      L_24:
        p0.copy(creationData, workflowId, stepId, traceId, isFirstStep, isLastStep);
        return WorkflowEvent$Close.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(WorkflowEvent$Close p0, lp0 p1, SerialDescriptor p2) {
        WorkflowEvent.write$Self(p0, p1, p2);
        p0.getCreationData();
        p1.V(p2, 0, WorkflowEvent$CreationData$$serializer.INSTANCE, WorkflowEvent$Close.getCreationData(..));
        p0.getWorkflowId();
        p1.U(p2, 1, WorkflowEvent$Close.getWorkflowId(..));
        p0.getStepId();
        p1.U(p2, 2, WorkflowEvent$Close.getStepId(..));
        p0.getTraceId();
        p1.U(p2, 3, WorkflowEvent$Close.getTraceId(..));
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2c;
      L_2c:
        if (if-eqz(isFirstStep)) goto L_38;
      L_30:
        p1.A(p2, 4, z30.a, isFirstStep);
      L_38:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_3f;
      L_3f:
        if (if-eqz(isLastStep)) goto L_4b;
      L_43:
        p1.A(p2, 5, z30.a, isLastStep);
      L_4b:
        return;
    }

    public final WorkflowEvent$CreationData component1() {
        return creationData;
    }

    public final String component2() {
        return workflowId;
    }

    public final String component3() {
        return stepId;
    }

    public final String component4() {
        return traceId;
    }

    public final Boolean component5() {
        return isFirstStep;
    }

    public final Boolean component6() {
        return isLastStep;
    }

    public final WorkflowEvent$Close copy(WorkflowEvent$CreationData p0, String p1, String p2, String p3, Boolean p4, Boolean p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new WorkflowEvent$Close(p0, p1, p2, p3, p4, p5);
        return new WorkflowEvent$Close(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(creationData, creationData);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(workflowId, workflowId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(stepId, stepId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(traceId, traceId);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(isFirstStep, isFirstStep);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(isLastStep, isLastStep);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        return 1;
    }

    public WorkflowEvent$CreationData getCreationData() {
        return creationData;
    }

    public String getStepId() {
        return stepId;
    }

    public String getTraceId() {
        return traceId;
    }

    public String getWorkflowId() {
        return workflowId;
    }

    public int hashCode() {
        creationData.hashCode();
        xp5.f(WorkflowEvent$CreationData.hashCode(..), workflowId, 31);
        xp5.f(xp5.f(..), stepId, 31);
        xp5.f(xp5.f(..), traceId, 31);
        if (if-nez(isFirstStep)) goto L_22;
      L_22:
        0.hashCode();
      L_26:
        if (if-nez(isLastStep)) goto L_2d;
      L_2d:
        isLastStep.hashCode();
      L_31:
        return xp5.f(..);
    }

    public final Boolean isFirstStep() {
        return isFirstStep;
    }

    public final Boolean isLastStep() {
        return isLastStep;
    }

    public String toString() {
        new StringBuilder("Close(creationData=");
        new StringBuilder(..).append(creationData);
        new StringBuilder(..).append(", workflowId=");
        new StringBuilder(..).append(workflowId);
        new StringBuilder(..).append(", stepId=");
        new StringBuilder(..).append(stepId);
        new StringBuilder(..).append(", traceId=");
        new StringBuilder(..).append(traceId);
        new StringBuilder(..).append(", isFirstStep=");
        new StringBuilder(..).append(isFirstStep);
        new StringBuilder(..).append(", isLastStep=");
        new StringBuilder(..).append(isLastStep);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.events.WorkflowEvent$Close$$serializer
// ============================================================
package com.revenuecat.purchases.common.workflows.events;

public final class WorkflowEvent$Close$$serializer {
    public static final WorkflowEvent$Close$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new WorkflowEvent$Close$$serializer();
        INSTANCE = new WorkflowEvent$Close$$serializer(..);
        new PluginGeneratedSerialDescriptor("workflow_close", new WorkflowEvent$Close$$serializer(..), 6);
        PluginGeneratedSerialDescriptor.j("creationData", 0);
        PluginGeneratedSerialDescriptor.j("workflowId", 0);
        PluginGeneratedSerialDescriptor.j("stepId", 0);
        PluginGeneratedSerialDescriptor.j("traceId", 0);
        PluginGeneratedSerialDescriptor.j("isFirstStep", 1);
        PluginGeneratedSerialDescriptor.j("isLastStep", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private WorkflowEvent$Close$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(z30.a);
        np3.H(z30.a);
        return 6;
    }

    public WorkflowEvent$Close deserialize(Decoder p0) {
        p0.getClass();
        WorkflowEvent$Close$$serializer.getDescriptor();
        p0.a(WorkflowEvent$Close$$serializer.getDescriptor(..));
      L_16:
        if (if-eqz(1)) goto L_62;
        Decoder.a(..).u(WorkflowEvent$Close$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(WorkflowEvent$Close$$serializer.getDescriptor(..), 5, z30.a, 0);
        Decoder.a(..).a0(WorkflowEvent$Close$$serializer.getDescriptor(..), 4, z30.a, 0);
        Decoder.a(..).r(WorkflowEvent$Close$$serializer.getDescriptor(..), 3);
        Decoder.a(..).r(WorkflowEvent$Close$$serializer.getDescriptor(..), 2);
        Decoder.a(..).r(WorkflowEvent$Close$$serializer.getDescriptor(..), 1);
        Decoder.a(..).c0(WorkflowEvent$Close$$serializer.getDescriptor(..), 0, WorkflowEvent$CreationData$$serializer.INSTANCE, 0);
      L_62:
        Decoder.a(..).b(WorkflowEvent$Close$$serializer.getDescriptor(..));
        new WorkflowEvent$Close(0, kp0.c0(..), kp0.r(..), kp0.r(..), kp0.r(..), kp0.a0(..), kp0.a0(..), 0);
        return new WorkflowEvent$Close(..);
    }

    public Object deserialize(Decoder p0) {
        WorkflowEvent$Close$$serializer.deserialize(p0);
        return WorkflowEvent$Close$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return WorkflowEvent$Close$$serializer.descriptor;
    }

    public void serialize(Encoder p0, WorkflowEvent$Close p1) {
        p0.getClass();
        p1.getClass();
        WorkflowEvent$Close$$serializer.getDescriptor();
        p0.a(WorkflowEvent$Close$$serializer.getDescriptor(..));
        WorkflowEvent$Close.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), WorkflowEvent$Close$$serializer.getDescriptor(..));
        Encoder.a(..).b(WorkflowEvent$Close$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        WorkflowEvent$Close$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.events.WorkflowEvent$Close$Companion
// ============================================================
package com.revenuecat.purchases.common.workflows.events;

public final class WorkflowEvent$Close$Companion {
    private WorkflowEvent$Close$Companion() {
        new Object();
        return;
    }

    public WorkflowEvent$Close$Companion(DefaultConstructorMarker p0) {
        new WorkflowEvent$Close$Companion();
        return;
    }

    public final KSerializer serializer() {
        return WorkflowEvent$Close$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.events.WorkflowEvent$Companion
// ============================================================
package com.revenuecat.purchases.common.workflows.events;

public final class WorkflowEvent$Companion {
    private WorkflowEvent$Companion() {
        new Object();
        return;
    }

    public WorkflowEvent$Companion(DefaultConstructorMarker p0) {
        new WorkflowEvent$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        WorkflowEvent.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        WorkflowEvent$Companion.get$cachedSerializer();
        return WorkflowEvent$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.events.WorkflowEvent$Companion$1
// ============================================================
package com.revenuecat.purchases.common.workflows.events;

final class WorkflowEvent$Companion$1 extends Lambda {
    public static final WorkflowEvent$Companion$1 INSTANCE;

    static <clinit>() {
        new WorkflowEvent$Companion$1();
        INSTANCE = new WorkflowEvent$Companion$1(..);
        return;
    }

    public WorkflowEvent$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        WorkflowEvent$Companion$1.invoke();
        return WorkflowEvent$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        f35.a.getOrCreateKotlinClass(WorkflowEvent.class);
        f35.a.getOrCreateKotlinClass(WorkflowEvent$Close.class);
        f35.a.getOrCreateKotlinClass(WorkflowEvent$StepCompleted.class);
        f35.a.getOrCreateKotlinClass(WorkflowEvent$StepStarted.class);
        new ke5("com.revenuecat.purchases.common.workflows.events.WorkflowEvent", g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), 3, 2);
        return new ke5(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.events.WorkflowEvent$CreationData
// ============================================================
package com.revenuecat.purchases.common.workflows.events;

public final class WorkflowEvent$CreationData {
    public static final WorkflowEvent$CreationData$Companion Companion;
    private final Date date;
    private final UUID id;

    static <clinit>() {
        new WorkflowEvent$CreationData$Companion(0);
        Companion = new WorkflowEvent$CreationData$Companion(..);
        return;
    }

    public WorkflowEvent$CreationData(int p0, UUID p1, Date p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        id = p1;
        date = p2;
        return;
      L_d:
        WorkflowEvent$CreationData$$serializer.getDescriptor();
        de4.H(p0, 3, WorkflowEvent$CreationData$$serializer.getDescriptor(..));
        throw 0;
    }

    public WorkflowEvent$CreationData(UUID p0, Date p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        id = p0;
        date = p1;
        return;
    }

    public static WorkflowEvent$CreationData copy$default(WorkflowEvent$CreationData p0, UUID p1, Date p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(id, date);
        return WorkflowEvent$CreationData.copy(..);
    }

    public static void getDate$annotations() {
        return;
    }

    public static void getId$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(WorkflowEvent$CreationData p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, UUIDSerializer.INSTANCE, id);
        p1.V(p2, 1, DateSerializer.INSTANCE, date);
        return;
    }

    public final UUID component1() {
        return id;
    }

    public final Date component2() {
        return date;
    }

    public final WorkflowEvent$CreationData copy(UUID p0, Date p1) {
        p0.getClass();
        p1.getClass();
        new WorkflowEvent$CreationData(p0, p1);
        return new WorkflowEvent$CreationData(..);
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
        Intrinsics.c(date, date);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final Date getDate() {
        return date;
    }

    public final UUID getId() {
        return id;
    }

    public int hashCode() {
        id.hashCode();
        date.hashCode();
        return Date.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CreationData(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", date=");
        new StringBuilder(..).append(date);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.events.WorkflowEvent$CreationData$$serializer
// ============================================================
package com.revenuecat.purchases.common.workflows.events;

public final class WorkflowEvent$CreationData$$serializer {
    public static final WorkflowEvent$CreationData$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new WorkflowEvent$CreationData$$serializer();
        INSTANCE = new WorkflowEvent$CreationData$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.workflows.events.WorkflowEvent.CreationData", new WorkflowEvent$CreationData$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("id", 0);
        PluginGeneratedSerialDescriptor.j("date", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private WorkflowEvent$CreationData$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public WorkflowEvent$CreationData deserialize(Decoder p0) {
        p0.getClass();
        WorkflowEvent$CreationData$$serializer.getDescriptor();
        p0.a(WorkflowEvent$CreationData$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_3b;
        Decoder.a(..).u(WorkflowEvent$CreationData$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_39;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).c0(WorkflowEvent$CreationData$$serializer.getDescriptor(..), 1, DateSerializer.INSTANCE, 0);
      L_2a:
        l61.f(DateSerializer.INSTANCE);
        return 0;
      L_2e:
        Decoder.a(..).c0(WorkflowEvent$CreationData$$serializer.getDescriptor(..), 0, UUIDSerializer.INSTANCE, 0);
      L_39:
      L_3b:
        Decoder.a(..).b(WorkflowEvent$CreationData$$serializer.getDescriptor(..));
        new WorkflowEvent$CreationData(0, kp0.c0(..), kp0.c0(..), 0);
        return new WorkflowEvent$CreationData(..);
    }

    public Object deserialize(Decoder p0) {
        WorkflowEvent$CreationData$$serializer.deserialize(p0);
        return WorkflowEvent$CreationData$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return WorkflowEvent$CreationData$$serializer.descriptor;
    }

    public void serialize(Encoder p0, WorkflowEvent$CreationData p1) {
        p0.getClass();
        p1.getClass();
        WorkflowEvent$CreationData$$serializer.getDescriptor();
        p0.a(WorkflowEvent$CreationData$$serializer.getDescriptor(..));
        WorkflowEvent$CreationData.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), WorkflowEvent$CreationData$$serializer.getDescriptor(..));
        Encoder.a(..).b(WorkflowEvent$CreationData$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        WorkflowEvent$CreationData$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.events.WorkflowEvent$CreationData$Companion
// ============================================================
package com.revenuecat.purchases.common.workflows.events;

public final class WorkflowEvent$CreationData$Companion {
    private WorkflowEvent$CreationData$Companion() {
        new Object();
        return;
    }

    public WorkflowEvent$CreationData$Companion(DefaultConstructorMarker p0) {
        new WorkflowEvent$CreationData$Companion();
        return;
    }

    public final KSerializer serializer() {
        return WorkflowEvent$CreationData$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.events.WorkflowEvent$StepCompleted
// ============================================================
package com.revenuecat.purchases.common.workflows.events;

public final class WorkflowEvent$StepCompleted extends WorkflowEvent {
    public static final WorkflowEvent$StepCompleted$Companion Companion;
    private final WorkflowEvent$CreationData creationData;
    private final Boolean isFirstStep;
    private final Boolean isLastStep;
    private final String stepId;
    private final String toStepId;
    private final String traceId;
    private final String workflowId;

    static <clinit>() {
        new WorkflowEvent$StepCompleted$Companion(0);
        Companion = new WorkflowEvent$StepCompleted$Companion(..);
        return;
    }

    public WorkflowEvent$StepCompleted(int p0, WorkflowEvent$CreationData p1, String p2, String p3, String p4, String p5, Boolean p6, Boolean p7, ih5 p8) {
        if (if-ne(15, v0)) goto L_2e;
        new WorkflowEvent(p0, p8);
        creationData = p1;
        workflowId = p2;
        stepId = p3;
        traceId = p4;
        if (if-nez(p1)) goto L_19;
        toStepId = 0;
      L_19:
        toStepId = p5;
      L_1b:
        if (if-nez(p1)) goto L_22;
        isFirstStep = 0;
      L_22:
        isFirstStep = p6;
      L_24:
        if (if-nez(p0)) goto L_2b;
        isLastStep = 0;
        return;
      L_2b:
        isLastStep = p7;
        return;
      L_2e:
        WorkflowEvent$StepCompleted$$serializer.getDescriptor();
        de4.H(p0, 15, WorkflowEvent$StepCompleted$$serializer.getDescriptor(..));
        throw 0;
    }

    public WorkflowEvent$StepCompleted(WorkflowEvent$CreationData p0, String p1, String p2, String p3, String p4, Boolean p5, Boolean p6) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new WorkflowEvent(0);
        creationData = p0;
        workflowId = p1;
        stepId = p2;
        traceId = p3;
        toStepId = p4;
        isFirstStep = p5;
        isLastStep = p6;
        return;
    }

    public WorkflowEvent$StepCompleted(WorkflowEvent$CreationData p0, String p1, String p2, String p3, String p4, Boolean p5, Boolean p6, int p7, DefaultConstructorMarker p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p8)) goto L_b;
      L_b:
        if (if-eqz(p7)) goto L_10;
      L_10:
        new WorkflowEvent$StepCompleted(p0, p1, p2, p3, 0, 0, 0);
        return;
    }

    public static WorkflowEvent$StepCompleted copy$default(WorkflowEvent$StepCompleted p0, WorkflowEvent$CreationData p1, String p2, String p3, String p4, String p5, Boolean p6, Boolean p7, int p8, Object p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_c;
      L_c:
        if (if-eqz(p9)) goto L_12;
      L_12:
        if (if-eqz(p9)) goto L_18;
      L_18:
        if (if-eqz(p9)) goto L_1e;
      L_1e:
        if (if-eqz(p9)) goto L_24;
      L_24:
        if (if-eqz(p8)) goto L_2a;
      L_2a:
        p0.copy(creationData, workflowId, stepId, traceId, toStepId, isFirstStep, isLastStep);
        return WorkflowEvent$StepCompleted.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(WorkflowEvent$StepCompleted p0, lp0 p1, SerialDescriptor p2) {
        WorkflowEvent.write$Self(p0, p1, p2);
        p0.getCreationData();
        p1.V(p2, 0, WorkflowEvent$CreationData$$serializer.INSTANCE, WorkflowEvent$StepCompleted.getCreationData(..));
        p0.getWorkflowId();
        p1.U(p2, 1, WorkflowEvent$StepCompleted.getWorkflowId(..));
        p0.getStepId();
        p1.U(p2, 2, WorkflowEvent$StepCompleted.getStepId(..));
        p0.getTraceId();
        p1.U(p2, 3, WorkflowEvent$StepCompleted.getTraceId(..));
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2c;
      L_2c:
        if (if-eqz(toStepId)) goto L_38;
      L_30:
        p1.A(p2, 4, bw5.a, toStepId);
      L_38:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_3f;
      L_3f:
        if (if-eqz(isFirstStep)) goto L_4b;
      L_43:
        p1.A(p2, 5, z30.a, isFirstStep);
      L_4b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_52;
      L_52:
        if (if-eqz(isLastStep)) goto L_5e;
      L_56:
        p1.A(p2, 6, z30.a, isLastStep);
      L_5e:
        return;
    }

    public final WorkflowEvent$CreationData component1() {
        return creationData;
    }

    public final String component2() {
        return workflowId;
    }

    public final String component3() {
        return stepId;
    }

    public final String component4() {
        return traceId;
    }

    public final String component5() {
        return toStepId;
    }

    public final Boolean component6() {
        return isFirstStep;
    }

    public final Boolean component7() {
        return isLastStep;
    }

    public final WorkflowEvent$StepCompleted copy(WorkflowEvent$CreationData p0, String p1, String p2, String p3, String p4, Boolean p5, Boolean p6) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new WorkflowEvent$StepCompleted(p0, p1, p2, p3, p4, p5, p6);
        return new WorkflowEvent$StepCompleted(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(creationData, creationData);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(workflowId, workflowId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(stepId, stepId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(traceId, traceId);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(toStepId, toStepId);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(isFirstStep, isFirstStep);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(isLastStep, isLastStep);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        return 1;
    }

    public WorkflowEvent$CreationData getCreationData() {
        return creationData;
    }

    public String getStepId() {
        return stepId;
    }

    public final String getToStepId() {
        return toStepId;
    }

    public String getTraceId() {
        return traceId;
    }

    public String getWorkflowId() {
        return workflowId;
    }

    public int hashCode() {
        creationData.hashCode();
        xp5.f(WorkflowEvent$CreationData.hashCode(..), workflowId, 31);
        xp5.f(xp5.f(..), stepId, 31);
        xp5.f(xp5.f(..), traceId, 31);
        if (if-nez(toStepId)) goto L_22;
      L_22:
        0.hashCode();
      L_26:
        if (if-nez(isFirstStep)) goto L_2e;
      L_2e:
        0.hashCode();
      L_32:
        if (if-nez(isLastStep)) goto L_39;
      L_39:
        isLastStep.hashCode();
      L_3d:
        return xp5.f(..);
    }

    public final Boolean isFirstStep() {
        return isFirstStep;
    }

    public final Boolean isLastStep() {
        return isLastStep;
    }

    public String toString() {
        new StringBuilder("StepCompleted(creationData=");
        new StringBuilder(..).append(creationData);
        new StringBuilder(..).append(", workflowId=");
        new StringBuilder(..).append(workflowId);
        new StringBuilder(..).append(", stepId=");
        new StringBuilder(..).append(stepId);
        new StringBuilder(..).append(", traceId=");
        new StringBuilder(..).append(traceId);
        new StringBuilder(..).append(", toStepId=");
        new StringBuilder(..).append(toStepId);
        new StringBuilder(..).append(", isFirstStep=");
        new StringBuilder(..).append(isFirstStep);
        new StringBuilder(..).append(", isLastStep=");
        new StringBuilder(..).append(isLastStep);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.events.WorkflowEvent$StepCompleted$$serializer
// ============================================================
package com.revenuecat.purchases.common.workflows.events;

public final class WorkflowEvent$StepCompleted$$serializer {
    public static final WorkflowEvent$StepCompleted$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new WorkflowEvent$StepCompleted$$serializer();
        INSTANCE = new WorkflowEvent$StepCompleted$$serializer(..);
        new PluginGeneratedSerialDescriptor("workflow_step_completed", new WorkflowEvent$StepCompleted$$serializer(..), 7);
        PluginGeneratedSerialDescriptor.j("creationData", 0);
        PluginGeneratedSerialDescriptor.j("workflowId", 0);
        PluginGeneratedSerialDescriptor.j("stepId", 0);
        PluginGeneratedSerialDescriptor.j("traceId", 0);
        PluginGeneratedSerialDescriptor.j("toStepId", 1);
        PluginGeneratedSerialDescriptor.j("isFirstStep", 1);
        PluginGeneratedSerialDescriptor.j("isLastStep", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private WorkflowEvent$StepCompleted$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(bw5.a);
        np3.H(z30.a);
        np3.H(z30.a);
        return 7;
    }

    public WorkflowEvent$StepCompleted deserialize(Decoder p0) {
        p0.getClass();
        WorkflowEvent$StepCompleted$$serializer.getDescriptor();
        p0.a(WorkflowEvent$StepCompleted$$serializer.getDescriptor(..));
      L_17:
        if (if-eqz(1)) goto L_70;
        Decoder.a(..).u(WorkflowEvent$StepCompleted$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(WorkflowEvent$StepCompleted$$serializer.getDescriptor(..), 6, z30.a, 0);
        Decoder.a(..).a0(WorkflowEvent$StepCompleted$$serializer.getDescriptor(..), 5, z30.a, 0);
        Decoder.a(..).a0(WorkflowEvent$StepCompleted$$serializer.getDescriptor(..), 4, bw5.a, 0);
        Decoder.a(..).r(WorkflowEvent$StepCompleted$$serializer.getDescriptor(..), 3);
        Decoder.a(..).r(WorkflowEvent$StepCompleted$$serializer.getDescriptor(..), 2);
        Decoder.a(..).r(WorkflowEvent$StepCompleted$$serializer.getDescriptor(..), 1);
        Decoder.a(..).c0(WorkflowEvent$StepCompleted$$serializer.getDescriptor(..), 0, WorkflowEvent$CreationData$$serializer.INSTANCE, 0);
      L_70:
        Decoder.a(..).b(WorkflowEvent$StepCompleted$$serializer.getDescriptor(..));
        new WorkflowEvent$StepCompleted(0, kp0.c0(..), kp0.r(..), kp0.r(..), kp0.r(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new WorkflowEvent$StepCompleted(..);
    }

    public Object deserialize(Decoder p0) {
        WorkflowEvent$StepCompleted$$serializer.deserialize(p0);
        return WorkflowEvent$StepCompleted$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return WorkflowEvent$StepCompleted$$serializer.descriptor;
    }

    public void serialize(Encoder p0, WorkflowEvent$StepCompleted p1) {
        p0.getClass();
        p1.getClass();
        WorkflowEvent$StepCompleted$$serializer.getDescriptor();
        p0.a(WorkflowEvent$StepCompleted$$serializer.getDescriptor(..));
        WorkflowEvent$StepCompleted.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), WorkflowEvent$StepCompleted$$serializer.getDescriptor(..));
        Encoder.a(..).b(WorkflowEvent$StepCompleted$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        WorkflowEvent$StepCompleted$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.events.WorkflowEvent$StepCompleted$Companion
// ============================================================
package com.revenuecat.purchases.common.workflows.events;

public final class WorkflowEvent$StepCompleted$Companion {
    private WorkflowEvent$StepCompleted$Companion() {
        new Object();
        return;
    }

    public WorkflowEvent$StepCompleted$Companion(DefaultConstructorMarker p0) {
        new WorkflowEvent$StepCompleted$Companion();
        return;
    }

    public final KSerializer serializer() {
        return WorkflowEvent$StepCompleted$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.events.WorkflowEvent$StepStarted
// ============================================================
package com.revenuecat.purchases.common.workflows.events;

public final class WorkflowEvent$StepStarted extends WorkflowEvent {
    public static final WorkflowEvent$StepStarted$Companion Companion;
    private final WorkflowEvent$CreationData creationData;
    private final String entryReason;
    private final String fromStepId;
    private final Boolean isFirstStep;
    private final Boolean isLastStep;
    private final String stepId;
    private final String traceId;
    private final String workflowId;

    static <clinit>() {
        new WorkflowEvent$StepStarted$Companion(0);
        Companion = new WorkflowEvent$StepStarted$Companion(..);
        return;
    }

    public WorkflowEvent$StepStarted(int p0, WorkflowEvent$CreationData p1, String p2, String p3, String p4, String p5, String p6, Boolean p7, Boolean p8, ih5 p9) {
        if (if-ne(15, v0)) goto L_37;
        new WorkflowEvent(p0, p9);
        creationData = p1;
        workflowId = p2;
        stepId = p3;
        traceId = p4;
        if (if-nez(p1)) goto L_19;
        fromStepId = 0;
      L_19:
        fromStepId = p5;
      L_1b:
        if (if-nez(p1)) goto L_22;
        entryReason = 0;
      L_22:
        entryReason = p6;
      L_24:
        if (if-nez(p1)) goto L_2b;
        isFirstStep = 0;
      L_2b:
        isFirstStep = p7;
      L_2d:
        if (if-nez(p0)) goto L_34;
        isLastStep = 0;
        return;
      L_34:
        isLastStep = p8;
        return;
      L_37:
        WorkflowEvent$StepStarted$$serializer.getDescriptor();
        de4.H(p0, 15, WorkflowEvent$StepStarted$$serializer.getDescriptor(..));
        throw 0;
    }

    public WorkflowEvent$StepStarted(WorkflowEvent$CreationData p0, String p1, String p2, String p3, String p4, String p5, Boolean p6, Boolean p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new WorkflowEvent(0);
        creationData = p0;
        workflowId = p1;
        stepId = p2;
        traceId = p3;
        fromStepId = p4;
        entryReason = p5;
        isFirstStep = p6;
        isLastStep = p7;
        return;
    }

    public WorkflowEvent$StepStarted(WorkflowEvent$CreationData p0, String p1, String p2, String p3, String p4, String p5, Boolean p6, Boolean p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_b;
      L_b:
        if (if-eqz(p9)) goto L_10;
      L_10:
        if (if-eqz(p8)) goto L_15;
      L_15:
        new WorkflowEvent$StepStarted(p0, p1, p2, p3, 0, 0, 0, 0);
        return;
    }

    public static WorkflowEvent$StepStarted copy$default(WorkflowEvent$StepStarted p0, WorkflowEvent$CreationData p1, String p2, String p3, String p4, String p5, String p6, Boolean p7, Boolean p8, int p9, Object p10) {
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
        p0.copy(creationData, workflowId, stepId, traceId, fromStepId, entryReason, isFirstStep, isLastStep);
        return WorkflowEvent$StepStarted.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(WorkflowEvent$StepStarted p0, lp0 p1, SerialDescriptor p2) {
        WorkflowEvent.write$Self(p0, p1, p2);
        p0.getCreationData();
        p1.V(p2, 0, WorkflowEvent$CreationData$$serializer.INSTANCE, WorkflowEvent$StepStarted.getCreationData(..));
        p0.getWorkflowId();
        p1.U(p2, 1, WorkflowEvent$StepStarted.getWorkflowId(..));
        p0.getStepId();
        p1.U(p2, 2, WorkflowEvent$StepStarted.getStepId(..));
        p0.getTraceId();
        p1.U(p2, 3, WorkflowEvent$StepStarted.getTraceId(..));
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2c;
      L_2c:
        if (if-eqz(fromStepId)) goto L_38;
      L_30:
        p1.A(p2, 4, bw5.a, fromStepId);
      L_38:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_3f;
      L_3f:
        if (if-eqz(entryReason)) goto L_4b;
      L_43:
        p1.A(p2, 5, bw5.a, entryReason);
      L_4b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_52;
      L_52:
        if (if-eqz(isFirstStep)) goto L_5e;
      L_56:
        p1.A(p2, 6, z30.a, isFirstStep);
      L_5e:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_65;
      L_65:
        if (if-eqz(isLastStep)) goto L_71;
      L_69:
        p1.A(p2, 7, z30.a, isLastStep);
      L_71:
        return;
    }

    public final WorkflowEvent$CreationData component1() {
        return creationData;
    }

    public final String component2() {
        return workflowId;
    }

    public final String component3() {
        return stepId;
    }

    public final String component4() {
        return traceId;
    }

    public final String component5() {
        return fromStepId;
    }

    public final String component6() {
        return entryReason;
    }

    public final Boolean component7() {
        return isFirstStep;
    }

    public final Boolean component8() {
        return isLastStep;
    }

    public final WorkflowEvent$StepStarted copy(WorkflowEvent$CreationData p0, String p1, String p2, String p3, String p4, String p5, Boolean p6, Boolean p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new WorkflowEvent$StepStarted(p0, p1, p2, p3, p4, p5, p6, p7);
        return new WorkflowEvent$StepStarted(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(creationData, creationData);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(workflowId, workflowId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(stepId, stepId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(traceId, traceId);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(fromStepId, fromStepId);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(entryReason, entryReason);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(isFirstStep, isFirstStep);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(isLastStep, isLastStep);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        return 1;
    }

    public WorkflowEvent$CreationData getCreationData() {
        return creationData;
    }

    public final String getEntryReason() {
        return entryReason;
    }

    public final String getFromStepId() {
        return fromStepId;
    }

    public String getStepId() {
        return stepId;
    }

    public String getTraceId() {
        return traceId;
    }

    public String getWorkflowId() {
        return workflowId;
    }

    public int hashCode() {
        creationData.hashCode();
        xp5.f(WorkflowEvent$CreationData.hashCode(..), workflowId, 31);
        xp5.f(xp5.f(..), stepId, 31);
        xp5.f(xp5.f(..), traceId, 31);
        if (if-nez(fromStepId)) goto L_22;
      L_22:
        0.hashCode();
      L_26:
        if (if-nez(entryReason)) goto L_2e;
      L_2e:
        0.hashCode();
      L_32:
        if (if-nez(isFirstStep)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(isLastStep)) goto L_45;
      L_45:
        isLastStep.hashCode();
      L_49:
        return xp5.f(..);
    }

    public final Boolean isFirstStep() {
        return isFirstStep;
    }

    public final Boolean isLastStep() {
        return isLastStep;
    }

    public String toString() {
        new StringBuilder("StepStarted(creationData=");
        new StringBuilder(..).append(creationData);
        new StringBuilder(..).append(", workflowId=");
        new StringBuilder(..).append(workflowId);
        new StringBuilder(..).append(", stepId=");
        new StringBuilder(..).append(stepId);
        new StringBuilder(..).append(", traceId=");
        new StringBuilder(..).append(traceId);
        new StringBuilder(..).append(", fromStepId=");
        new StringBuilder(..).append(fromStepId);
        new StringBuilder(..).append(", entryReason=");
        new StringBuilder(..).append(entryReason);
        new StringBuilder(..).append(", isFirstStep=");
        new StringBuilder(..).append(isFirstStep);
        new StringBuilder(..).append(", isLastStep=");
        new StringBuilder(..).append(isLastStep);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.events.WorkflowEvent$StepStarted$$serializer
// ============================================================
package com.revenuecat.purchases.common.workflows.events;

public final class WorkflowEvent$StepStarted$$serializer {
    public static final WorkflowEvent$StepStarted$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new WorkflowEvent$StepStarted$$serializer();
        INSTANCE = new WorkflowEvent$StepStarted$$serializer(..);
        new PluginGeneratedSerialDescriptor("workflow_step_started", new WorkflowEvent$StepStarted$$serializer(..), 8);
        PluginGeneratedSerialDescriptor.j("creationData", 0);
        PluginGeneratedSerialDescriptor.j("workflowId", 0);
        PluginGeneratedSerialDescriptor.j("stepId", 0);
        PluginGeneratedSerialDescriptor.j("traceId", 0);
        PluginGeneratedSerialDescriptor.j("fromStepId", 1);
        PluginGeneratedSerialDescriptor.j("entryReason", 1);
        PluginGeneratedSerialDescriptor.j("isFirstStep", 1);
        PluginGeneratedSerialDescriptor.j("isLastStep", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private WorkflowEvent$StepStarted$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(z30.a);
        np3.H(z30.a);
        return 8;
    }

    public WorkflowEvent$StepStarted deserialize(Decoder p0) {
        p0.getClass();
        WorkflowEvent$StepStarted$$serializer.getDescriptor();
        p0.a(WorkflowEvent$StepStarted$$serializer.getDescriptor(..));
      L_1a:
        if (if-eqz(1)) goto L_81;
        Decoder.a(..).u(WorkflowEvent$StepStarted$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(WorkflowEvent$StepStarted$$serializer.getDescriptor(..), 7, z30.a, 0);
      L_33:
        Decoder.a(..).a0(WorkflowEvent$StepStarted$$serializer.getDescriptor(..), 6, z30.a, 0);
        Decoder.a(..).a0(WorkflowEvent$StepStarted$$serializer.getDescriptor(..), 5, bw5.a, 0);
        Decoder.a(..).a0(WorkflowEvent$StepStarted$$serializer.getDescriptor(..), 4, bw5.a, 0);
        Decoder.a(..).r(WorkflowEvent$StepStarted$$serializer.getDescriptor(..), 3);
        Decoder.a(..).r(WorkflowEvent$StepStarted$$serializer.getDescriptor(..), 2);
        Decoder.a(..).r(WorkflowEvent$StepStarted$$serializer.getDescriptor(..), 1);
        Decoder.a(..).c0(WorkflowEvent$StepStarted$$serializer.getDescriptor(..), 0, WorkflowEvent$CreationData$$serializer.INSTANCE, 0);
      L_81:
        Decoder.a(..).b(WorkflowEvent$StepStarted$$serializer.getDescriptor(..));
        new WorkflowEvent$StepStarted(0, kp0.c0(..), kp0.r(..), kp0.r(..), kp0.r(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new WorkflowEvent$StepStarted(..);
    }

    public Object deserialize(Decoder p0) {
        WorkflowEvent$StepStarted$$serializer.deserialize(p0);
        return WorkflowEvent$StepStarted$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return WorkflowEvent$StepStarted$$serializer.descriptor;
    }

    public void serialize(Encoder p0, WorkflowEvent$StepStarted p1) {
        p0.getClass();
        p1.getClass();
        WorkflowEvent$StepStarted$$serializer.getDescriptor();
        p0.a(WorkflowEvent$StepStarted$$serializer.getDescriptor(..));
        WorkflowEvent$StepStarted.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), WorkflowEvent$StepStarted$$serializer.getDescriptor(..));
        Encoder.a(..).b(WorkflowEvent$StepStarted$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        WorkflowEvent$StepStarted$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.events.WorkflowEvent$StepStarted$Companion
// ============================================================
package com.revenuecat.purchases.common.workflows.events;

public final class WorkflowEvent$StepStarted$Companion {
    private WorkflowEvent$StepStarted$Companion() {
        new Object();
        return;
    }

    public WorkflowEvent$StepStarted$Companion(DefaultConstructorMarker p0) {
        new WorkflowEvent$StepStarted$Companion();
        return;
    }

    public final KSerializer serializer() {
        return WorkflowEvent$StepStarted$$serializer.INSTANCE;
    }

}

