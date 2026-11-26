// Package bundle: com.revenuecat.purchases.ui.revenuecatui.checkpoints (43 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointCompletedContext
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointCompletedContext extends CheckpointContext {
    public static final int $stable = 8;
    private final Map customVariables;
    private final String identifier;
    private final CheckpointResult result;

    public CheckpointCompletedContext(String p0, Map p1, CheckpointResult p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new CheckpointContext();
        identifier = p0;
        customVariables = p1;
        result = p2;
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
        Intrinsics.c(customVariables, customVariables);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(result, result);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public Map getCustomVariables() {
        return customVariables;
    }

    public String getIdentifier() {
        return identifier;
    }

    public final CheckpointResult getResult() {
        return result;
    }

    public int hashCode() {
        identifier.hashCode();
        xp5.h(customVariables, String.hashCode(..), 31);
        result.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CheckpointCompletedContext(identifier=");
        new StringBuilder(..).append(identifier);
        new StringBuilder(..).append(", customVariables=");
        new StringBuilder(..).append(customVariables);
        new StringBuilder(..).append(", result=");
        new StringBuilder(..).append(result);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointContext
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public abstract class CheckpointContext {
    public static final int $stable;

    public CheckpointContext() {
        new Object();
        return;
    }

    public abstract Map getCustomVariables() {
        // native or abstract
    }

    public abstract String getIdentifier() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointHitContext
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointHitContext extends CheckpointContext {
    public static final int $stable = 8;
    private final Map customVariables;
    private final String identifier;

    public CheckpointHitContext(String p0, Map p1) {
        p0.getClass();
        p1.getClass();
        new CheckpointContext();
        identifier = p0;
        customVariables = p1;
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
        Intrinsics.c(customVariables, customVariables);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public Map getCustomVariables() {
        return customVariables;
    }

    public String getIdentifier() {
        return identifier;
    }

    public int hashCode() {
        identifier.hashCode();
        customVariables.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CheckpointHitContext(identifier=");
        new StringBuilder(..).append(identifier);
        new StringBuilder(..).append(", customVariables=");
        xp5.o(new StringBuilder(..), customVariables, 41);
        return xp5.o(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointIdentifierValidator
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointIdentifierValidator {
    public static final int $stable = 0;
    public static final CheckpointIdentifierValidator INSTANCE = null;
    private static final int MAX_IDENTIFIER_LENGTH = 255;

    static <clinit>() {
        new CheckpointIdentifierValidator();
        INSTANCE = new CheckpointIdentifierValidator(..);
        return;
    }

    private CheckpointIdentifierValidator() {
        new Object();
        return;
    }

    private final boolean isAllowedCharacter(char p0) {
        CheckpointIdentifierValidator.isAsciiLetter(p0);
        if (if-nez(CheckpointIdentifierValidator.isAsciiLetter(..))) goto L_1a;
        if (if-gt(48, p0)) goto L_f;
        if (if-ge(p0, 58)) goto L_f;
      L_f:
        if (if-eq(p0, 95)) goto L_1a;
        if (if-ne(p0, 45)) goto L_18;
      L_18:
        return 0;
      L_1a:
        return 1;
    }

    private final boolean isAsciiLetter(char p0) {
        if (if-gt(97, p0)) goto L_9;
        if (if-ge(p0, 123)) goto L_9;
      L_9:
        if (if-gt(65, p0)) goto L_13;
        if (if-ge(p0, 91)) goto L_13;
      L_11:
        return 1;
      L_13:
        return 0;
    }

    public final String invalidIdentifierLogMessage(String p0) {
        p0.getClass();
        new StringBuilder("Dropping invalid checkpoint identifier '");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append("'. Identifiers must start with a letter, contain only ASCII letters, numbers, underscores, and hyphens, and be no more than 255 characters.");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public final boolean isValid(String p0) {
        p0.getClass();
        p0.length();
        if (if-gt(String.length(..), 255)) goto L_45;
        p0.length();
        if (if-nez(String.length(..))) goto L_14;
      L_14:
        p0.charAt(0);
        Character.valueOf(String.charAt(..));
      L_1c:
        if (if-eqz(Character.valueOf(..))) goto L_45;
        Character.valueOf(..).charValue();
        CheckpointIdentifierValidator.isAsciiLetter(Character.charValue(..));
        if (if-ne(CheckpointIdentifierValidator.isAsciiLetter(..), 1)) goto L_45;
        pw5.A(1, p0);
      L_2e:
        pw5.A(..).length();
        if (if-ge(0, String.length(..))) goto L_44;
        pw5.A(..).charAt(0);
        CheckpointIdentifierValidator.isAllowedCharacter(String.charAt(..));
        if (if-nez(CheckpointIdentifierValidator.isAllowedCharacter(..))) goto L_41;
      L_41:
      L_44:
        return 1;
      L_45:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointListener
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public abstract class CheckpointListener {
    public static void access$onCheckpointCompleted$jd(CheckpointListener p0, CheckpointCompletedContext p1) {
        p0.onCheckpointCompleted(p1);
        return;
    }

    public static void access$onCheckpointHit$jd(CheckpointListener p0, CheckpointHitContext p1) {
        p0.onCheckpointHit(p1);
        return;
    }

    public void onCheckpointCompleted(CheckpointCompletedContext p0) {
        p0.getClass();
        return;
    }

    public void onCheckpointHit(CheckpointHitContext p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointParams
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointParams {
    public static final int $stable = 8;
    private final Map customVariables;

    private CheckpointParams(Map p0) {
        new Object();
        CustomVariableKeyValidator.INSTANCE.validateAndFilter(p0);
        customVariables = CustomVariableKeyValidator.validateAndFilter(..);
        return;
    }

    public CheckpointParams(Map p0, DefaultConstructorMarker p1) {
        new CheckpointParams(p0);
        return;
    }

    public boolean equals(Object p0) {
        if (if-eqz(v0)) goto L_12;
        Intrinsics.c(customVariables, customVariables);
        if (if-eqz(Intrinsics.c(..))) goto L_12;
        return 1;
      L_12:
        return 0;
    }

    public final Map getCustomVariables() {
        return customVariables;
    }

    public int hashCode() {
        customVariables.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CheckpointParams(customVariables=");
        xp5.o(new StringBuilder(..), customVariables, 41);
        return xp5.o(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointParamsDsl
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public abstract class CheckpointParamsDsl {
}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointParamsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointParamsKt {
    public static final CheckpointParams CheckpointParams(Function1 p0) {
        p0.getClass();
        new CheckpointParams$Builder();
        p0.invoke(new CheckpointParams$Builder(..));
        new CheckpointParams$Builder(..).build();
        return CheckpointParams$Builder.build(..);
    }

    public static final RulesDimensionValue getAsRulesDimensionValue(CustomVariableValue p0) {
        p0.getClass();
        p0.map$revenuecatui_defaultsRelease(CheckpointParamsKt$asRulesDimensionValue$1.INSTANCE, CheckpointParamsKt$asRulesDimensionValue$2.INSTANCE, CheckpointParamsKt$asRulesDimensionValue$3.INSTANCE);
        return CustomVariableValue.map$revenuecatui_defaultsRelease(..);
    }

    public static void getAsRulesDimensionValue$annotations(CustomVariableValue p0) {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointPaywallOutcome
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public abstract class CheckpointPaywallOutcome {
    public static final int $stable;

    public CheckpointPaywallOutcome() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointPresentation
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointPresentation {
    public static final int $stable = 8;
    private final Map customVariables;
    private final CheckpointResolution$MatchedWorkflow resolution;

    public CheckpointPresentation(CheckpointResolution$MatchedWorkflow p0, Map p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        resolution = p0;
        customVariables = p1;
        return;
    }

    public final Map getCustomVariables() {
        return customVariables;
    }

    public final CheckpointResolution$MatchedWorkflow getResolution() {
        return resolution;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointResult
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public abstract class CheckpointResult {
    public static final int $stable;

    public CheckpointResult() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointWorkflowActivity
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointWorkflowActivity extends en0 {
    public static final int $stable = 0;
    public static final CheckpointWorkflowActivity$Companion Companion = null;
    public static final String EXTRA_CALL_ID = "checkpoint_call_id";
    private String callId;
    private CheckpointsManager manager;
    private final CheckpointWorkflowActivity$outcomeListener$1 outcomeListener;

    static <clinit>() {
        new CheckpointWorkflowActivity$Companion(0);
        Companion = new CheckpointWorkflowActivity$Companion(..);
        $stable = 8;
        return;
    }

    public CheckpointWorkflowActivity() {
        new en0();
        new CheckpointWorkflowActivity$outcomeListener$1(new en0(..));
        outcomeListener = new CheckpointWorkflowActivity$outcomeListener$1(..);
        return;
    }

    public static final void access$recordOutcome(CheckpointWorkflowActivity p0, CheckpointPaywallOutcome p1) {
        p0.recordOutcome(p1);
        return;
    }

    private final void recordOutcome(CheckpointPaywallOutcome p0) {
        if (if-eqz(callId)) goto L_b;
        if (if-eqz(manager)) goto L_b;
        manager.recordOutcome(callId, p0);
      L_b:
        return;
    }

    public void onCreate(Bundle p0) {
        Activity.requestWindowFeature(1);
        en0.onCreate(p0);
        Activity.getIntent();
        Activity.getIntent(..).getStringExtra("checkpoint_call_id");
        callId = Intent.getStringExtra(..);
        Purchases.Companion.isConfigured();
        if (if-eqz(Purchases$Companion.isConfigured(..))) goto L_25;
        Purchases.Companion.getSharedInstance();
        CheckpointsExtensionsKt.getCheckpointsManager(Purchases$Companion.getSharedInstance(..));
      L_25:
      L_26:
        manager = 0;
        if (if-eqz(Intent.getStringExtra(..))) goto L_30;
        if (if-eqz(0)) goto L_30;
        0.presentation(Intent.getStringExtra(..));
      L_30:
        if (if-eqz(Intent.getStringExtra(..))) goto L_7b;
        if (if-eqz(0)) goto L_7b;
        if (if-nez(CheckpointsManager.presentation(..))) goto L_37;
      L_37:
        0.onPresentationStarted(Intent.getStringExtra(..), this);
        CheckpointsManager.presentation(..).getResolution();
        new CheckpointWorkflowActivity$onCreate$options$1(this);
        new PaywallOptions$Builder(new CheckpointWorkflowActivity$onCreate$options$1(..));
        CheckpointResolution$MatchedWorkflow.getWorkflow();
        CheckpointResolution$MatchedWorkflow.getOffering();
        CheckpointResolution$MatchedWorkflow.getUiConfig();
        new PaywallOptions$Builder(..).injectedWorkflow(CheckpointResolution$MatchedWorkflow.getWorkflow(..), CheckpointResolution$MatchedWorkflow.getOffering(..), CheckpointResolution$MatchedWorkflow.getUiConfig(..));
        CheckpointsManager.presentation(..).getCustomVariables();
        PaywallOptions$Builder.setCustomVariables(CheckpointPresentation.getCustomVariables(..));
        PaywallOptions$Builder.setListener(outcomeListener);
        PaywallOptions$Builder.build();
        new CheckpointWorkflowActivity$onCreate$1(PaywallOptions$Builder.build(..));
        new a(1, 1061187392, new CheckpointWorkflowActivity$onCreate$1(..));
        fn0.a(this, new a(..));
        return;
      L_7b:
        new StringBuilder("Checkpoint call '");
        new StringBuilder(..).append(new a(..));
        new StringBuilder(..).append("' no longer exists. Closing the checkpoint workflow.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        Activity.finish();
        return;
    }

    public void onDestroy() {
        if (if-eqz(callId)) goto L_f;
        if (if-eqz(manager)) goto L_f;
        Activity.isChangingConfigurations();
        manager.onActivityDestroyed(callId, Activity.isChangingConfigurations(..));
      L_f:
        Activity.onDestroy();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointsExtensionsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointsExtensionsKt {
    public static final Object awaitCheckpoint(Purchases p0, String p1, CheckpointParams p2, nv0 p3) {
        CheckpointsExtensionsKt.getCheckpointsManager(p0);
        CheckpointsManager.checkpoint(p0, p1, p2, p3);
        return CheckpointsManager.checkpoint(..);
    }

    public static Object awaitCheckpoint$default(Purchases p0, String p1, CheckpointParams p2, nv0 p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        CheckpointsExtensionsKt.awaitCheckpoint(p0, p1, 0, p3);
        return CheckpointsExtensionsKt.awaitCheckpoint(..);
    }

    public static final CheckpointListener getCheckpointListener(Purchases p0) {
        p0.getClass();
        CheckpointsExtensionsKt.getCheckpointsManager(p0);
        CheckpointsManager.getCheckpointListener();
        return CheckpointsManager.getCheckpointListener(..);
    }

    public static void getCheckpointListener$annotations(Purchases p0) {
        return;
    }

    public static final CheckpointsManager getCheckpointsManager(Purchases p0) {
        p0.getClass();
        p0.getCheckpointManagerSlot();
        if (if-eqz(v1)) goto L_11;
      L_11:
      L_12:
        if (if-nez(0)) goto L_1c;
        new CheckpointsManager();
        p0.setCheckpointManagerSlot(new CheckpointsManager(..));
      L_1c:
        return new CheckpointsManager(..);
      L_1e:
        throw new CheckpointsManager(..);
    }

    public static final void setCheckpointListener(Purchases p0, CheckpointListener p1) {
        p0.getClass();
        CheckpointsExtensionsKt.getCheckpointsManager(p0);
        CheckpointsManager.setCheckpointListener(p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointsManager
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointsManager {
    public static final int $stable = 8;
    private CheckpointListener checkpointListener;
    private CheckpointsManager$PendingCall pendingCall;

    public CheckpointsManager() {
        new Object();
        return;
    }

    private final void abandon(String p0) {
        CheckpointsManager.take(p0);
        if (if-eqz(CheckpointsManager.take(..))) goto L_17;
        CheckpointsManager.take(..).getActivity();
        if (if-eqz(CheckpointsManager$PendingCall.getActivity(..))) goto L_17;
        Reference.get();
        if (if-eqz(Reference.get(..))) goto L_17;
        Reference.get(..).finish();
      L_17:
        return;
    }

    public static final Object access$present(CheckpointsManager p0, Purchases p1, CheckpointResolution$MatchedWorkflow p2, Map p3, nv0 p4) {
        p0.present(p1, p2, p3, p4);
        return CheckpointsManager.present(..);
    }

    public static final void access$setPendingCall$p(CheckpointsManager p0, CheckpointsManager$PendingCall p1) {
        pendingCall = p1;
        return;
    }

    private final Object present(Purchases p0, CheckpointResolution$MatchedWorkflow p1, Map p2, nv0 p3) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new CheckpointsManager$present$1(this, p3);
      L_18:
        if (if-eqz(label)) goto L_3f;
        if (if-ne(label, 1)) goto L_39;
        b.b(result);
        return result;
      L_39:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_3f:
        b.b(L$0);
        L$0.getCurrentActivity();
        if (if-eqz(Purchases.getCurrentActivity(..))) goto L_c4;
        db0.f();
        CompletableDeferredKt.a();
        new CheckpointsManager$PendingCall(db0.f(..), p1, p2, CompletableDeferredKt.a(..));
        if (if-nez(pendingCall)) goto L_5c;
      L_5c:
      L_5d:
        if (if-eqz(0)) goto L_64;
        pendingCall = new CheckpointsManager$PendingCall(..);
      L_64:
        if (if-eqz(0)) goto L_b7;
        new Intent(Purchases.getCurrentActivity(..), CheckpointWorkflowActivity.class);
        CheckpointsManager$PendingCall.getCallId();
        new Intent(..).putExtra("checkpoint_call_id", CheckpointsManager$PendingCall.getCallId(..));
        Purchases.getCurrentActivity(..).startActivity(Intent.putExtra(..));
        CheckpointsManager$PendingCall.getPaywallFinished();
        L$0 = "call to 'resume' before 'invoke' with coroutine";
        L$1 = new CheckpointsManager$PendingCall(..);
        label = 1;
        Deferred.q0(new CheckpointsManager$present$1(..));
        if (if-ne(Deferred.q0(..), CoroutineSingletons.d)) goto L_8c;
        return CoroutineSingletons.d;
      L_8c:
        return Deferred.q0(..);
      L_91:
        CheckpointsManager$PendingCall.getCallId();
        Deferred.q0(..).abandon(CheckpointsManager$PendingCall.getCallId(..));
        new StringBuilder("Failed to present checkpoint workflow: ");
        new StringBuilder(..).append(Intent.putExtra(..));
        new StringBuilder(..).toString();
        Deferred.q0(..).presentationError(PurchasesErrorCode.ConfigurationError, StringBuilder.toString(..));
        l61.b();
        return 0;
      L_af:
        CheckpointsManager$PendingCall.getCallId();
        Deferred.q0(..).abandon(CheckpointsManager$PendingCall.getCallId(..));
        throw StringBuilder.toString(..);
      L_b7:
        Deferred.q0(..).presentationError(PurchasesErrorCode.OperationAlreadyInProgressError, "Another checkpoint workflow is already being presented.");
        l61.b();
        return 0;
      L_c2:
        throw PurchasesErrorCode.OperationAlreadyInProgressError;
      L_c4:
        Deferred.q0(..).presentationError(PurchasesErrorCode.ConfigurationError, "Cannot present checkpoint workflow: no started Activity found.");
        l61.b();
        return 0;
    }

    private final Void presentationError(PurchasesErrorCode p0, String p1) {
        new PurchasesError(p0, p1);
        new PurchasesError(..).toString();
        Logger.INSTANCE.e(PurchasesError.toString(..));
        new PurchasesException(new PurchasesError(..));
        throw new PurchasesException(..);
    }

    private final CheckpointsManager$PendingCall take(String p0) {
        new CheckpointsManager$take$1(this);
        CheckpointsManager.withPendingCall(p0, new CheckpointsManager$take$1(..));
        return CheckpointsManager.withPendingCall(..);
    }

    private final Object withPendingCall(String p0, Function1 p1) {
        if (if-eqz(pendingCall)) goto L_1b;
        pendingCall.getCallId();
        Intrinsics.c(CheckpointsManager$PendingCall.getCallId(..), p0);
        if (if-eqz(Intrinsics.c(..))) goto L_11;
      L_11:
      L_12:
        if (if-eqz(0)) goto L_1b;
        p1.invoke(0);
      L_1b:
        return Function1.invoke(..);
      L_1d:
        throw Intrinsics.c(..);
    }

    public final Object checkpoint(Purchases p0, String p1, CheckpointParams p2, nv0 p3) {
        new CheckpointsManager$checkpoint$2(p2, this, p1, p0, 0);
        BuildersKt.g(MainDispatcherLoader.a, new CheckpointsManager$checkpoint$2(..), p3);
        return BuildersKt.g(..);
    }

    public final CheckpointListener getCheckpointListener() {
        return checkpointListener;
        throw checkpointListener;
    }

    public final void onActivityDestroyed(String p0, boolean p1) {
        p0.getClass();
        if (if-eqz(p1)) goto L_6;
      L_6:
        CheckpointsManager.take(p0);
        if (if-nez(CheckpointsManager.take(..))) goto L_d;
      L_c:
        return;
      L_d:
        CheckpointsManager.take(..).getPaywallFinished();
        CheckpointsManager.take(..).getOutcome();
        CompletableDeferred.O(CheckpointsManager$PendingCall.getOutcome(..));
        return;
    }

    public final void onPresentationStarted(String p0, Activity p1) {
        p0.getClass();
        p1.getClass();
        new CheckpointsManager$onPresentationStarted$1(p1);
        CheckpointsManager.withPendingCall(p0, new CheckpointsManager$onPresentationStarted$1(..));
        return;
    }

    public final CheckpointPresentation presentation(String p0) {
        p0.getClass();
        CheckpointsManager.withPendingCall(p0, CheckpointsManager$presentation$1.INSTANCE);
        return CheckpointsManager.withPendingCall(..);
    }

    public final void recordOutcome(String p0, CheckpointPaywallOutcome p1) {
        p0.getClass();
        p1.getClass();
        new CheckpointsManager$recordOutcome$1(p1);
        CheckpointsManager.withPendingCall(p0, new CheckpointsManager$recordOutcome$1(..));
        return;
    }

    public final void setCheckpointListener(CheckpointListener p0) {
        checkpointListener = p0;
        return;
        throw p0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointsManagerKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointsManagerKt {
    public static final CheckpointResult$NoAction$Reason access$toResultReason(CheckpointResolution$NoAction$Reason p0) {
        CheckpointsManagerKt.toResultReason(p0);
        return CheckpointsManagerKt.toResultReason(..);
    }

    private static final CheckpointResult$NoAction$Reason toResultReason(CheckpointResolution$NoAction$Reason p0) {
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_1c;
        if (if-eq(Enum.ordinal(..), 2)) goto L_19;
        if (if-ne(Enum.ordinal(..), 3)) goto L_14;
        return CheckpointResult$NoAction$Reason.UNKNOWN_CHECKPOINT;
      L_14:
        ra0.d();
        return 0;
      L_19:
        return CheckpointResult$NoAction$Reason.CONFIGURATION_UNAVAILABLE;
      L_1c:
        return CheckpointResult$NoAction$Reason.NO_MATCH;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointListener$DefaultImpls
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointListener$DefaultImpls {
    public static void onCheckpointCompleted(CheckpointListener p0, CheckpointCompletedContext p1) {
        p1.getClass();
        CheckpointListener.access$onCheckpointCompleted$jd(p0, p1);
        return;
    }

    public static void onCheckpointHit(CheckpointListener p0, CheckpointHitContext p1) {
        p1.getClass();
        CheckpointListener.access$onCheckpointHit$jd(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointParams$Builder
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointParams$Builder {
    public static final int $stable = 8;
    private Map customVariables;

    public CheckpointParams$Builder() {
        new Object();
        c.c();
        customVariables = c.c(..);
        return;
    }

    public final CheckpointParams build() {
        new CheckpointParams(customVariables, 0);
        return new CheckpointParams(..);
    }

    public final CheckpointParams$Builder customVariables(Function1 p0) {
        p0.getClass();
        new CheckpointParams$CustomVariablesBuilder();
        p0.invoke(new CheckpointParams$CustomVariablesBuilder(..));
        CheckpointParams$CustomVariablesBuilder.build();
        customVariables = CheckpointParams$CustomVariablesBuilder.build(..);
        return this;
    }

    public final CheckpointParams$Builder setCustomVariables(Map p0) {
        p0.getClass();
        customVariables = p0;
        return this;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointParams$CustomVariablesBuilder
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointParams$CustomVariablesBuilder {
    public static final int $stable = 8;
    private final Map customVariables;

    public CheckpointParams$CustomVariablesBuilder() {
        new Object();
        new LinkedHashMap();
        customVariables = new LinkedHashMap(..);
        return;
    }

    public final CheckpointParams$CustomVariablesBuilder add(String p0, double p1) {
        p0.getClass();
        new CustomVariableValue$Number(p1, v4);
        CheckpointParams$CustomVariablesBuilder.add(p0, new CustomVariableValue$Number(..));
        return CheckpointParams$CustomVariablesBuilder.add(..);
    }

    public final CheckpointParams$CustomVariablesBuilder add(String p0, float p1) {
        p0.getClass();
        new CustomVariableValue$Number(p1);
        CheckpointParams$CustomVariablesBuilder.add(p0, new CustomVariableValue$Number(..));
        return CheckpointParams$CustomVariablesBuilder.add(..);
    }

    public final CheckpointParams$CustomVariablesBuilder add(String p0, int p1) {
        p0.getClass();
        new CustomVariableValue$Number(p1);
        CheckpointParams$CustomVariablesBuilder.add(p0, new CustomVariableValue$Number(..));
        return CheckpointParams$CustomVariablesBuilder.add(..);
    }

    public final CheckpointParams$CustomVariablesBuilder add(String p0, long p1) {
        p0.getClass();
        new CustomVariableValue$Number(p1, v4);
        CheckpointParams$CustomVariablesBuilder.add(p0, new CustomVariableValue$Number(..));
        return CheckpointParams$CustomVariablesBuilder.add(..);
    }

    public final CheckpointParams$CustomVariablesBuilder add(String p0, CustomVariableValue p1) {
        p0.getClass();
        p1.getClass();
        customVariables.put(p0, p1);
        return this;
    }

    public final CheckpointParams$CustomVariablesBuilder add(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new CustomVariableValue$String(p1);
        CheckpointParams$CustomVariablesBuilder.add(p0, new CustomVariableValue$String(..));
        return CheckpointParams$CustomVariablesBuilder.add(..);
    }

    public final CheckpointParams$CustomVariablesBuilder add(String p0, boolean p1) {
        p0.getClass();
        new CustomVariableValue$Boolean(p1);
        CheckpointParams$CustomVariablesBuilder.add(p0, new CustomVariableValue$Boolean(..));
        return CheckpointParams$CustomVariablesBuilder.add(..);
    }

    public final Map build() {
        c.p(customVariables);
        return c.p(..);
    }

    public final void to(String p0, double p1) {
        p0.getClass();
        CheckpointParams$CustomVariablesBuilder.add(p0, p1, v3);
        return;
    }

    public final void to(String p0, float p1) {
        p0.getClass();
        CheckpointParams$CustomVariablesBuilder.add(p0, p1);
        return;
    }

    public final void to(String p0, int p1) {
        p0.getClass();
        CheckpointParams$CustomVariablesBuilder.add(p0, p1);
        return;
    }

    public final void to(String p0, long p1) {
        p0.getClass();
        CheckpointParams$CustomVariablesBuilder.add(p0, p1, v3);
        return;
    }

    public final void to(String p0, CustomVariableValue p1) {
        p0.getClass();
        p1.getClass();
        CheckpointParams$CustomVariablesBuilder.add(p0, p1);
        return;
    }

    public final void to(String p0, Object p1) {
        p0.getClass();
        db0.h(p1, "Unsupported custom variable type: ");
        new UnsupportedOperationException(db0.h(..));
        throw new UnsupportedOperationException(..);
    }

    public final void to(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        CheckpointParams$CustomVariablesBuilder.add(p0, p1);
        return;
    }

    public final void to(String p0, boolean p1) {
        p0.getClass();
        CheckpointParams$CustomVariablesBuilder.add(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointParamsKt$asRulesDimensionValue$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

final class CheckpointParamsKt$asRulesDimensionValue$1 extends Lambda {
    public static final CheckpointParamsKt$asRulesDimensionValue$1 INSTANCE;

    static <clinit>() {
        new CheckpointParamsKt$asRulesDimensionValue$1();
        INSTANCE = new CheckpointParamsKt$asRulesDimensionValue$1(..);
        return;
    }

    public CheckpointParamsKt$asRulesDimensionValue$1() {
        new Lambda(1);
        return;
    }

    public final RulesDimensionValue invoke(String p0) {
        p0.getClass();
        new RulesDimensionValue$StringValue(p0);
        return new RulesDimensionValue$StringValue(..);
    }

    public Object invoke(Object p0) {
        CheckpointParamsKt$asRulesDimensionValue$1.invoke(p0);
        return CheckpointParamsKt$asRulesDimensionValue$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointParamsKt$asRulesDimensionValue$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

final class CheckpointParamsKt$asRulesDimensionValue$2 extends Lambda {
    public static final CheckpointParamsKt$asRulesDimensionValue$2 INSTANCE;

    static <clinit>() {
        new CheckpointParamsKt$asRulesDimensionValue$2();
        INSTANCE = new CheckpointParamsKt$asRulesDimensionValue$2(..);
        return;
    }

    public CheckpointParamsKt$asRulesDimensionValue$2() {
        new Lambda(1);
        return;
    }

    public final RulesDimensionValue invoke(double p0) {
        new RulesDimensionValue$DoubleValue(p0, v2);
        return new RulesDimensionValue$DoubleValue(..);
    }

    public Object invoke(Object p0) {
        p0.doubleValue();
        CheckpointParamsKt$asRulesDimensionValue$2.invoke(Number.doubleValue(..), v1);
        return CheckpointParamsKt$asRulesDimensionValue$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointParamsKt$asRulesDimensionValue$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

final class CheckpointParamsKt$asRulesDimensionValue$3 extends Lambda {
    public static final CheckpointParamsKt$asRulesDimensionValue$3 INSTANCE;

    static <clinit>() {
        new CheckpointParamsKt$asRulesDimensionValue$3();
        INSTANCE = new CheckpointParamsKt$asRulesDimensionValue$3(..);
        return;
    }

    public CheckpointParamsKt$asRulesDimensionValue$3() {
        new Lambda(1);
        return;
    }

    public final RulesDimensionValue invoke(boolean p0) {
        new RulesDimensionValue$BoolValue(p0);
        return new RulesDimensionValue$BoolValue(..);
    }

    public Object invoke(Object p0) {
        p0.booleanValue();
        CheckpointParamsKt$asRulesDimensionValue$3.invoke(Boolean.booleanValue(..));
        return CheckpointParamsKt$asRulesDimensionValue$3.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointPaywallOutcome$Dismissed
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointPaywallOutcome$Dismissed extends CheckpointPaywallOutcome {
    public static final int $stable;
    public static final CheckpointPaywallOutcome$Dismissed INSTANCE;

    static <clinit>() {
        new CheckpointPaywallOutcome$Dismissed();
        INSTANCE = new CheckpointPaywallOutcome$Dismissed(..);
        return;
    }

    private CheckpointPaywallOutcome$Dismissed() {
        new CheckpointPaywallOutcome();
        return;
    }

    public String toString() {
        return "Dismissed";
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointPaywallOutcome$Error
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointPaywallOutcome$Error extends CheckpointPaywallOutcome {
    public static final int $stable;
    private final PurchasesError error;

    public CheckpointPaywallOutcome$Error(PurchasesError p0) {
        p0.getClass();
        new CheckpointPaywallOutcome();
        error = p0;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(error, error);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final PurchasesError getError() {
        return error;
    }

    public int hashCode() {
        error.hashCode();
        return PurchasesError.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Error(error=");
        new StringBuilder(..).append(error);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointPaywallOutcome$Purchased
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointPaywallOutcome$Purchased extends CheckpointPaywallOutcome {
    public static final int $stable = 8;
    private final CustomerInfo customerInfo;
    private final StoreTransaction storeTransaction;

    public CheckpointPaywallOutcome$Purchased(CustomerInfo p0, StoreTransaction p1) {
        p0.getClass();
        p1.getClass();
        new CheckpointPaywallOutcome();
        customerInfo = p0;
        storeTransaction = p1;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(customerInfo, customerInfo);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(storeTransaction, storeTransaction);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final CustomerInfo getCustomerInfo() {
        return customerInfo;
    }

    public final StoreTransaction getStoreTransaction() {
        return storeTransaction;
    }

    public int hashCode() {
        customerInfo.hashCode();
        storeTransaction.hashCode();
        return StoreTransaction.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Purchased(customerInfo=");
        new StringBuilder(..).append(customerInfo);
        new StringBuilder(..).append(", storeTransaction=");
        new StringBuilder(..).append(storeTransaction);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointPaywallOutcome$Restored
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointPaywallOutcome$Restored extends CheckpointPaywallOutcome {
    public static final int $stable = 8;
    private final CustomerInfo customerInfo;

    public CheckpointPaywallOutcome$Restored(CustomerInfo p0) {
        p0.getClass();
        new CheckpointPaywallOutcome();
        customerInfo = p0;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(customerInfo, customerInfo);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final CustomerInfo getCustomerInfo() {
        return customerInfo;
    }

    public int hashCode() {
        customerInfo.hashCode();
        return CustomerInfo.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Restored(customerInfo=");
        new StringBuilder(..).append(customerInfo);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointPaywallOutcome$WebCheckoutOpened
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointPaywallOutcome$WebCheckoutOpened extends CheckpointPaywallOutcome {
    public static final int $stable;
    public static final CheckpointPaywallOutcome$WebCheckoutOpened INSTANCE;

    static <clinit>() {
        new CheckpointPaywallOutcome$WebCheckoutOpened();
        INSTANCE = new CheckpointPaywallOutcome$WebCheckoutOpened(..);
        return;
    }

    private CheckpointPaywallOutcome$WebCheckoutOpened() {
        new CheckpointPaywallOutcome();
        return;
    }

    public String toString() {
        return "WebCheckoutOpened";
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointResult$NoAction
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointResult$NoAction extends CheckpointResult {
    public static final int $stable;
    private final CheckpointResult$NoAction$Reason reason;

    public CheckpointResult$NoAction(CheckpointResult$NoAction$Reason p0) {
        p0.getClass();
        new CheckpointResult();
        reason = p0;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(reason, reason);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final CheckpointResult$NoAction$Reason getReason() {
        return reason;
    }

    public int hashCode() {
        reason.hashCode();
        return CheckpointResult$NoAction$Reason.hashCode(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointResult$NoAction$Reason
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointResult$NoAction$Reason {
    public static final int $stable;
    public static final CheckpointResult$NoAction$Reason CONFIGURATION_UNAVAILABLE;
    public static final CheckpointResult$NoAction$Reason$Companion Companion;
    public static final CheckpointResult$NoAction$Reason FREQUENCY_CAPPED;
    public static final CheckpointResult$NoAction$Reason HOLDOUT;
    public static final CheckpointResult$NoAction$Reason INVALID_CHECKPOINT_IDENTIFIER;
    public static final CheckpointResult$NoAction$Reason NO_MATCH;
    public static final CheckpointResult$NoAction$Reason UNKNOWN_CHECKPOINT;
    private final String value;

    static <clinit>() {
        new CheckpointResult$NoAction$Reason$Companion(0);
        Companion = new CheckpointResult$NoAction$Reason$Companion(..);
        new CheckpointResult$NoAction$Reason("NO_MATCH");
        NO_MATCH = new CheckpointResult$NoAction$Reason(..);
        new CheckpointResult$NoAction$Reason("HOLDOUT");
        HOLDOUT = new CheckpointResult$NoAction$Reason(..);
        new CheckpointResult$NoAction$Reason("FREQUENCY_CAPPED");
        FREQUENCY_CAPPED = new CheckpointResult$NoAction$Reason(..);
        new CheckpointResult$NoAction$Reason("CONFIGURATION_UNAVAILABLE");
        CONFIGURATION_UNAVAILABLE = new CheckpointResult$NoAction$Reason(..);
        new CheckpointResult$NoAction$Reason("UNKNOWN_CHECKPOINT");
        UNKNOWN_CHECKPOINT = new CheckpointResult$NoAction$Reason(..);
        new CheckpointResult$NoAction$Reason("INVALID_CHECKPOINT_IDENTIFIER");
        INVALID_CHECKPOINT_IDENTIFIER = new CheckpointResult$NoAction$Reason(..);
        return;
    }

    public CheckpointResult$NoAction$Reason(String p0) {
        p0.getClass();
        new Object();
        value = p0;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(value, value);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getValue$revenuecatui_defaultsRelease() {
        return value;
    }

    public int hashCode() {
        String.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointResult$NoAction$Reason$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointResult$NoAction$Reason$Companion {
    private CheckpointResult$NoAction$Reason$Companion() {
        new Object();
        return;
    }

    public CheckpointResult$NoAction$Reason$Companion(DefaultConstructorMarker p0) {
        new CheckpointResult$NoAction$Reason$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointResult$PaywallPresented
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointResult$PaywallPresented extends CheckpointResult {
    public static final int $stable;
    private final CheckpointPaywallOutcome paywallOutcome;

    public CheckpointResult$PaywallPresented(CheckpointPaywallOutcome p0) {
        p0.getClass();
        new CheckpointResult();
        paywallOutcome = p0;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(paywallOutcome, paywallOutcome);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final CheckpointPaywallOutcome getPaywallOutcome() {
        return paywallOutcome;
    }

    public int hashCode() {
        paywallOutcome.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PaywallPresented(paywallOutcome=");
        new StringBuilder(..).append(paywallOutcome);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointResult$ReceivedOffering
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointResult$ReceivedOffering extends CheckpointResult {
    public static final int $stable = 8;
    private final Offering offering;

    public CheckpointResult$ReceivedOffering(Offering p0) {
        p0.getClass();
        new CheckpointResult();
        offering = p0;
        return;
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
        new StringBuilder("ReceivedOffering(offering=");
        new StringBuilder(..).append(offering);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointWorkflowActivity$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointWorkflowActivity$Companion {
    private CheckpointWorkflowActivity$Companion() {
        new Object();
        return;
    }

    public CheckpointWorkflowActivity$Companion(DefaultConstructorMarker p0) {
        new CheckpointWorkflowActivity$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointWorkflowActivity$onCreate$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

final class CheckpointWorkflowActivity$onCreate$1 extends Lambda {
    final PaywallOptions $options;

    public CheckpointWorkflowActivity$onCreate$1(PaywallOptions p0) {
        $options = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CheckpointWorkflowActivity$onCreate$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        PaywallKt.Paywall($options, p0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointWorkflowActivity$onCreate$options$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

final class CheckpointWorkflowActivity$onCreate$options$1 extends FunctionReferenceImpl {
    public CheckpointWorkflowActivity$onCreate$options$1(Object p0) {
        new FunctionReference(0, p0, CheckpointWorkflowActivity.class, "finish", "finish()V", 0);
        return;
    }

    public Object invoke() {
        CheckpointWorkflowActivity$onCreate$options$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        receiver.finish();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointWorkflowActivity$outcomeListener$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

public final class CheckpointWorkflowActivity$outcomeListener$1 {
    final CheckpointWorkflowActivity this$0;

    public CheckpointWorkflowActivity$outcomeListener$1(CheckpointWorkflowActivity p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public void onPurchaseCompleted(CustomerInfo p0, StoreTransaction p1) {
        p0.getClass();
        p1.getClass();
        new CheckpointPaywallOutcome$Purchased(p0, p1);
        CheckpointWorkflowActivity.access$recordOutcome(this$0, new CheckpointPaywallOutcome$Purchased(..));
        return;
    }

    public void onPurchaseError(PurchasesError p0) {
        p0.getClass();
        p0.getCode();
        if (if-eq(PurchasesError.getCode(..), PurchasesErrorCode.PurchaseCancelledError)) goto L_15;
        new CheckpointPaywallOutcome$Error(p0);
        CheckpointWorkflowActivity.access$recordOutcome(this$0, new CheckpointPaywallOutcome$Error(..));
      L_15:
        return;
    }

    public void onRestoreCompleted(CustomerInfo p0) {
        p0.getClass();
        new CheckpointPaywallOutcome$Restored(p0);
        CheckpointWorkflowActivity.access$recordOutcome(this$0, new CheckpointPaywallOutcome$Restored(..));
        return;
    }

    public void onRestoreError(PurchasesError p0) {
        p0.getClass();
        new CheckpointPaywallOutcome$Error(p0);
        CheckpointWorkflowActivity.access$recordOutcome(this$0, new CheckpointPaywallOutcome$Error(..));
        return;
    }

    public void onWebCheckoutOpened() {
        CheckpointWorkflowActivity.access$recordOutcome(this$0, CheckpointPaywallOutcome$WebCheckoutOpened.INSTANCE);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointsManager$PendingCall
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

final class CheckpointsManager$PendingCall {
    private WeakReference activity;
    private final String callId;
    private final Map customVariables;
    private CheckpointPaywallOutcome outcome;
    private final CompletableDeferred paywallFinished;
    private final CheckpointResolution$MatchedWorkflow resolution;

    public CheckpointsManager$PendingCall(String p0, CheckpointResolution$MatchedWorkflow p1, Map p2, CompletableDeferred p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        callId = p0;
        resolution = p1;
        customVariables = p2;
        paywallFinished = p3;
        outcome = CheckpointPaywallOutcome$Dismissed.INSTANCE;
        return;
    }

    public final WeakReference getActivity() {
        return activity;
    }

    public final String getCallId() {
        return callId;
    }

    public final Map getCustomVariables() {
        return customVariables;
    }

    public final CheckpointPaywallOutcome getOutcome() {
        return outcome;
    }

    public final CompletableDeferred getPaywallFinished() {
        return paywallFinished;
    }

    public final CheckpointResolution$MatchedWorkflow getResolution() {
        return resolution;
    }

    public final void setActivity(WeakReference p0) {
        activity = p0;
        return;
    }

    public final void setOutcome(CheckpointPaywallOutcome p0) {
        p0.getClass();
        outcome = p0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointsManager$checkpoint$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

final class CheckpointsManager$checkpoint$2 extends SuspendLambda {
    final String $identifier;
    final CheckpointParams $params;
    final Purchases $purchases;
    Object L$0;
    int label;
    final CheckpointsManager this$0;

    public CheckpointsManager$checkpoint$2(CheckpointParams p0, CheckpointsManager p1, String p2, Purchases p3, nv0 p4) {
        $params = p0;
        this$0 = p1;
        $identifier = p2;
        $purchases = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CheckpointsManager$checkpoint$2($params, this$0, $identifier, $purchases, p1);
        return new CheckpointsManager$checkpoint$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        CheckpointsManager$checkpoint$2.invoke(p0, p1);
        return CheckpointsManager$checkpoint$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        CheckpointsManager$checkpoint$2.create(p0, p1);
        CheckpointsManager$checkpoint$2.invokeSuspend(Unit.a);
        return CheckpointsManager$checkpoint$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_25;
        if (if-eq(label, 1)) goto L_1c;
        if (if-ne(label, 2)) goto L_16;
        b.b(p0);
      L_16:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_1c:
        b.b(p0);
      L_25:
        b.b(p0);
        if (if-nez($params)) goto L_32;
        CheckpointParamsKt.CheckpointParams(CheckpointsManager$checkpoint$2$customVariables$1.INSTANCE);
      L_32:
        CheckpointParams.getCustomVariables();
        this$0.getCheckpointListener();
        if (if-eqz(CheckpointsManager.getCheckpointListener(..))) goto L_48;
        new CheckpointHitContext($identifier, CheckpointParams.getCustomVariables(..));
        CheckpointListener.onCheckpointHit(new CheckpointHitContext(..));
      L_48:
        CheckpointIdentifierValidator.isValid($identifier);
        if (if-nez(CheckpointIdentifierValidator.isValid(..))) goto L_77;
        CheckpointIdentifierValidator.invalidIdentifierLogMessage($identifier);
        Logger.INSTANCE.e(CheckpointIdentifierValidator.invalidIdentifierLogMessage(..));
        new CheckpointResult$NoAction(CheckpointResult$NoAction$Reason.INVALID_CHECKPOINT_IDENTIFIER);
        this$0.getCheckpointListener();
        if (if-eqz(CheckpointsManager.getCheckpointListener(..))) goto L_76;
        new CheckpointCompletedContext($identifier, CheckpointParams.getCustomVariables(..), new CheckpointResult$NoAction(..));
        CheckpointListener.onCheckpointCompleted(new CheckpointCompletedContext(..));
      L_76:
        return new CheckpointResult$NoAction(..);
      L_77:
        Map.size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_92:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_b0;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        CheckpointParamsKt.getAsRulesDimensionValue(Map$Entry.getValue(..));
        new LinkedHashMap(..).put(Map$Entry.getKey(..), CheckpointParamsKt.getAsRulesDimensionValue(..));
      L_b0:
        L$0 = CheckpointParams.getCustomVariables(..);
        label = 1;
        $purchases.resolveCheckpoint($identifier, new LinkedHashMap(..), $identifier);
        if (if-ne(Purchases.resolveCheckpoint(..), new CheckpointResult$NoAction(..))) goto L_bb;
      L_bb:
      L_be:
        if (if-eqz(1)) goto L_d0;
        Purchases.resolveCheckpoint(..).getOffering();
        new CheckpointResult$ReceivedOffering(CheckpointResolution$MatchedOffering.getOffering(..));
      L_d0:
        if (if-eqz(1)) goto L_f1;
        L$0 = CheckpointParams.getCustomVariables(..);
        label = 2;
        CheckpointsManager.access$present(this$0, $purchases, CheckpointResolution$MatchedOffering.getOffering(..), CheckpointParams.getCustomVariables(..), $identifier);
        if (if-ne(CheckpointsManager.access$present(..), new CheckpointResult$ReceivedOffering(..))) goto L_e5;
      L_e4:
        return new CheckpointResult$ReceivedOffering(..);
      L_e5:
      L_e6:
        new CheckpointResult$PaywallPresented(CheckpointsManager.access$present(..));
      L_f1:
        if (if-eqz(new CheckpointResult$PaywallPresented(..))) goto L_117;
        CheckpointResolution$NoAction.getReason();
        CheckpointsManagerKt.access$toResultReason(CheckpointResolution$NoAction.getReason(..));
        new CheckpointResult$NoAction(CheckpointsManagerKt.access$toResultReason(..));
      L_104:
        this$0.getCheckpointListener();
        if (if-eqz(CheckpointsManager.getCheckpointListener(..))) goto L_116;
        new CheckpointCompletedContext($identifier, CheckpointParams.getCustomVariables(..), new CheckpointResult$NoAction(..));
        CheckpointListener.onCheckpointCompleted(new CheckpointCompletedContext(..));
      L_116:
        return new CheckpointResult$NoAction(..);
      L_117:
        ra0.d();
        return new CheckpointCompletedContext(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointsManager$checkpoint$2$customVariables$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

final class CheckpointsManager$checkpoint$2$customVariables$1 extends Lambda {
    public static final CheckpointsManager$checkpoint$2$customVariables$1 INSTANCE;

    static <clinit>() {
        new CheckpointsManager$checkpoint$2$customVariables$1();
        INSTANCE = new CheckpointsManager$checkpoint$2$customVariables$1(..);
        return;
    }

    public CheckpointsManager$checkpoint$2$customVariables$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        CheckpointsManager$checkpoint$2$customVariables$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CheckpointParams$Builder p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointsManager$onPresentationStarted$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

final class CheckpointsManager$onPresentationStarted$1 extends Lambda {
    final Activity $activity;

    public CheckpointsManager$onPresentationStarted$1(Activity p0) {
        $activity = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        CheckpointsManager$onPresentationStarted$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CheckpointsManager$PendingCall p0) {
        p0.getClass();
        new WeakReference($activity);
        p0.setActivity(new WeakReference(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointsManager$present$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

final class CheckpointsManager$present$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final CheckpointsManager this$0;

    public CheckpointsManager$present$1(CheckpointsManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        CheckpointsManager.access$present(this$0, 0, 0, 0, this);
        return CheckpointsManager.access$present(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointsManager$presentation$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

final class CheckpointsManager$presentation$1 extends Lambda {
    public static final CheckpointsManager$presentation$1 INSTANCE;

    static <clinit>() {
        new CheckpointsManager$presentation$1();
        INSTANCE = new CheckpointsManager$presentation$1(..);
        return;
    }

    public CheckpointsManager$presentation$1() {
        new Lambda(1);
        return;
    }

    public final CheckpointPresentation invoke(CheckpointsManager$PendingCall p0) {
        p0.getClass();
        p0.getResolution();
        p0.getCustomVariables();
        new CheckpointPresentation(CheckpointsManager$PendingCall.getResolution(..), CheckpointsManager$PendingCall.getCustomVariables(..));
        return new CheckpointPresentation(..);
    }

    public Object invoke(Object p0) {
        CheckpointsManager$presentation$1.invoke(p0);
        return CheckpointsManager$presentation$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointsManager$recordOutcome$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

final class CheckpointsManager$recordOutcome$1 extends Lambda {
    final CheckpointPaywallOutcome $outcome;

    public CheckpointsManager$recordOutcome$1(CheckpointPaywallOutcome p0) {
        $outcome = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        CheckpointsManager$recordOutcome$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CheckpointsManager$PendingCall p0) {
        p0.getClass();
        p0.setOutcome($outcome);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.checkpoints.CheckpointsManager$take$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.checkpoints;

final class CheckpointsManager$take$1 extends Lambda {
    final CheckpointsManager this$0;

    public CheckpointsManager$take$1(CheckpointsManager p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public final CheckpointsManager$PendingCall invoke(CheckpointsManager$PendingCall p0) {
        p0.getClass();
        CheckpointsManager.access$setPendingCall$p(this$0, 0);
        return p0;
    }

    public Object invoke(Object p0) {
        CheckpointsManager$take$1.invoke(p0);
        return CheckpointsManager$take$1.invoke(..);
    }

}

