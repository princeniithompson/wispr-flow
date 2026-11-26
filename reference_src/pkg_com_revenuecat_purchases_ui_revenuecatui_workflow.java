// Package bundle: com.revenuecat.purchases.ui.revenuecatui.workflow (3 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.workflow.NavigationDirection
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.workflow;

public final class NavigationDirection extends Enum {
    private static final NavigationDirection[] $VALUES;
    public static final NavigationDirection BACKWARD;
    public static final NavigationDirection FORWARD;

    private static final NavigationDirection[] $values() {
        return v0;
    }

    static <clinit>() {
        new NavigationDirection("FORWARD", 0);
        FORWARD = new NavigationDirection(..);
        new NavigationDirection("BACKWARD", 1);
        BACKWARD = new NavigationDirection(..);
        NavigationDirection.$values();
        $VALUES = NavigationDirection.$values(..);
        return;
    }

    private NavigationDirection(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static NavigationDirection valueOf(String p0) {
        Enum.valueOf(NavigationDirection.class, p0);
        return Enum.valueOf(..);
    }

    public static NavigationDirection[] values() {
        NavigationDirection.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.workflow.WorkflowNavigator
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.workflow;

public final class WorkflowNavigator {
    public static final int $stable = 8;
    private final cp backStack;
    private String currentStepId;
    private final PublishedWorkflow workflow;

    public WorkflowNavigator(PublishedWorkflow p0) {
        p0.getClass();
        new Object();
        workflow = p0;
        p0.getInitialStepId();
        currentStepId = PublishedWorkflow.getInitialStepId(..);
        new cp();
        backStack = new cp(..);
        return;
    }

    public final List getBackStackSnapshot() {
        CollectionsKt.n0(backStack);
        return CollectionsKt.n0(..);
    }

    public final boolean getCanNavigateBack() {
        backStack.isEmpty();
        return Collection.isEmpty(..);
    }

    public final WorkflowStep getCurrentStep() {
        workflow.getSteps();
        PublishedWorkflow.getSteps(..).get(currentStepId);
        return Map.get(..);
    }

    public final WorkflowStep getPeekBackStep() {
        backStack.h();
        if (if-eqz(cp.h(..))) goto L_17;
        workflow.getSteps();
        PublishedWorkflow.getSteps(..).get(cp.h(..));
        return Map.get(..);
      L_17:
        return 0;
    }

    public final WorkflowStep navigateBack() {
        backStack.isEmpty();
        if (if-eqz(cp.isEmpty(..))) goto L_a;
        return 0;
      L_a:
        backStack.removeLast();
        currentStepId = cp.removeLast(..);
        workflow.getSteps();
        PublishedWorkflow.getSteps(..).get(cp.removeLast(..));
        return Map.get(..);
    }

    public final WorkflowStep peekTriggerStep(String p0, WorkflowTriggerType p1) {
        p0.getClass();
        p1.getClass();
        WorkflowNavigator.getCurrentStep();
        if (if-nez(WorkflowNavigator.getCurrentStep(..))) goto L_e;
        return 0;
      L_e:
        WorkflowNavigator.getCurrentStep(..).getTriggers();
        WorkflowStep.getTriggers(..).iterator();
      L_16:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_34;
        Iterable.iterator(..).next();
        Iterator.next(..).getComponentId();
        Intrinsics.c(WorkflowTrigger.getComponentId(..), p0);
        if (if-eqz(Intrinsics.c(..))) goto L_16;
        Iterator.next(..).getType();
        if (if-ne(WorkflowTrigger.getType(..), p1)) goto L_16;
      L_34:
      L_35:
        if (if-nez(0)) goto L_3a;
        return 0;
      L_3a:
        WorkflowNavigator.getCurrentStep(..).getTriggerActions();
        0.getActionId();
        WorkflowStep.getTriggerActions(..).get(WorkflowTrigger.getActionId(..));
        if (if-nez(Map.get(..))) goto L_4b;
        return 0;
      L_4b:
        if (if-nez(WorkflowTrigger.getActionId(..))) goto L_50;
        return 0;
      L_50:
        workflow.getSteps();
        Map.get(..).getStepId();
        PublishedWorkflow.getSteps(..).get(WorkflowTriggerAction$Step.getStepId(..));
        return Map.get(..);
    }

    public final WorkflowStep triggerAction(String p0, WorkflowTriggerType p1) {
        p0.getClass();
        p1.getClass();
        WorkflowNavigator.getCurrentStep();
        if (if-nez(WorkflowNavigator.getCurrentStep(..))) goto L_e;
        return 0;
      L_e:
        WorkflowNavigator.getCurrentStep(..).getTriggers();
        WorkflowStep.getTriggers(..).iterator();
      L_16:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_34;
        Iterable.iterator(..).next();
        Iterator.next(..).getComponentId();
        Intrinsics.c(WorkflowTrigger.getComponentId(..), p0);
        if (if-eqz(Intrinsics.c(..))) goto L_16;
        Iterator.next(..).getType();
        if (if-ne(WorkflowTrigger.getType(..), p1)) goto L_16;
      L_34:
      L_35:
        if (if-nez(0)) goto L_66;
        new StringBuilder("No trigger found for componentId '");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append("' and type '");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append("' in step '");
        WorkflowNavigator.getCurrentStep(..).getId();
        new StringBuilder(..).append(WorkflowStep.getId(..));
        new StringBuilder(..).append(39);
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        return 0;
      L_66:
        WorkflowNavigator.getCurrentStep(..).getTriggerActions();
        new StringBuilder(..).getActionId();
        WorkflowStep.getTriggerActions(..).get(WorkflowTrigger.getActionId(..));
        if (if-nez(Map.get(..))) goto L_9b;
        new StringBuilder("No trigger action found for actionId '");
        new StringBuilder(..).getActionId();
        new StringBuilder(..).append(WorkflowTrigger.getActionId(..));
        new StringBuilder(..).append("' in step '");
        WorkflowNavigator.getCurrentStep(..).getId();
        new StringBuilder(..).append(WorkflowStep.getId(..));
        new StringBuilder(..).append(39);
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        return 0;
      L_9b:
        if (if-nez(WorkflowStep.getId(..))) goto L_bc;
        new StringBuilder("Unknown workflow trigger action type for actionId '");
        new StringBuilder(..).getActionId();
        new StringBuilder(..).append(WorkflowTrigger.getActionId(..));
        new StringBuilder(..).append("' — ignoring");
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        return 0;
      L_bc:
        StringBuilder.toString(..).getStepId();
        workflow.getSteps();
        PublishedWorkflow.getSteps(..).get(WorkflowTriggerAction$Step.getStepId(..));
        if (if-nez(Map.get(..))) goto L_ee;
        g.l("Step '", WorkflowTriggerAction$Step.getStepId(..), "' not found in workflow '");
        workflow.getId();
        g.l(..).append(PublishedWorkflow.getId(..));
        g.l(..).append(39);
        g.l(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        return 0;
      L_ee:
        backStack.addLast(currentStepId);
        currentStepId = g.l(..);
        return Logger.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.workflow.WorkflowScreenMapper
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.workflow;

public final class WorkflowScreenMapper {
    public static final int $stable;
    public static final WorkflowScreenMapper INSTANCE;

    static <clinit>() {
        new WorkflowScreenMapper();
        INSTANCE = new WorkflowScreenMapper(..);
        return;
    }

    private WorkflowScreenMapper() {
        new Object();
        return;
    }

    public final Offering$PaywallComponents toPaywallComponents(WorkflowScreen p0, String p1, UiConfig p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        WorkflowScreenMapper.toPaywallComponentsData(p0, p1);
        new Offering$PaywallComponents(p2, WorkflowScreenMapper.toPaywallComponentsData(..));
        return new Offering$PaywallComponents(..);
    }

    public final PaywallComponentsData toPaywallComponentsData(WorkflowScreen p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.getTemplateName();
        p0.getAssetBaseURL();
        p0.getComponentsConfig();
        p0.getComponentsLocalizations();
        p0.getDefaultLocaleIdentifier-uqtKvyA();
        p0.getRevision();
        p0.getZeroDecimalPlaceCountries();
        p0.getExitOffers();
        p0.getProductChangeConfig();
        p0.getAutomaticallyScaleFontSize();
        p0.getStateDeclarations();
        new PaywallComponentsData(p1, WorkflowScreen.getTemplateName(..), WorkflowScreen.getAssetBaseURL(..), WorkflowScreen.getComponentsConfig(..), WorkflowScreen.getComponentsLocalizations(..), WorkflowScreen.getDefaultLocaleIdentifier-uqtKvyA(..), WorkflowScreen.getRevision(..), WorkflowScreen.getZeroDecimalPlaceCountries(..), WorkflowScreen.getExitOffers(..), WorkflowScreen.getProductChangeConfig(..), WorkflowScreen.getAutomaticallyScaleFontSize(..), WorkflowScreen.getStateDeclarations(..), 0);
        return new PaywallComponentsData(..);
    }

}

