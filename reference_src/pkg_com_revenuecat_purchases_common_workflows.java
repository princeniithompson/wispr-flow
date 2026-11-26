// Package bundle: com.revenuecat.purchases.common.workflows (70 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.PublishedWorkflow
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class PublishedWorkflow {
    private static final KSerializer[] $childSerializers;
    public static final PublishedWorkflow$Companion Companion;
    private final String displayName;
    private final String hash;
    private final String id;
    private final String initialStepId;
    private final Map metadata;
    private final Map screens;
    private final String singleStepFallbackId;
    private final Map steps;

    static <clinit>() {
        new PublishedWorkflow$Companion(0);
        Companion = new PublishedWorkflow$Companion(..);
        new kb2(bw5.a, WorkflowStep$$serializer.INSTANCE, 1);
        new kb2(bw5.a, WorkflowScreen$$serializer.INSTANCE, 1);
        $childSerializers = 8;
        return;
    }

    public PublishedWorkflow(int p0, String p1, String p2, String p3, Map p4, Map p5, Map p6, String p7, String p8, ih5 p9) {
        if (if-ne(31, p9)) goto L_34;
        new Object();
        id = p1;
        displayName = p2;
        initialStepId = p3;
        steps = p4;
        screens = p5;
        if (if-nez(p1)) goto L_1f;
        c.c();
        metadata = c.c(..);
      L_1f:
        metadata = p6;
      L_21:
        if (if-nez(c.c(..))) goto L_28;
        hash = 0;
      L_28:
        hash = p7;
      L_2a:
        if (if-nez(p0)) goto L_31;
        singleStepFallbackId = 0;
        return;
      L_31:
        singleStepFallbackId = p8;
        return;
      L_34:
        PublishedWorkflow$$serializer.getDescriptor();
        de4.H(p0, 31, PublishedWorkflow$$serializer.getDescriptor(..));
        throw 0;
    }

    public PublishedWorkflow(String p0, String p1, String p2, Map p3, Map p4, Map p5, String p6, String p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new Object();
        id = p0;
        displayName = p1;
        initialStepId = p2;
        steps = p3;
        screens = p4;
        metadata = p5;
        hash = p6;
        singleStepFallbackId = p7;
        return;
    }

    public PublishedWorkflow(String p0, String p1, String p2, Map p3, Map p4, Map p5, String p6, String p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(v1)) goto L_c;
        c.c();
      L_c:
      L_e:
        if (if-eqz(c.c(..))) goto L_15;
      L_15:
      L_17:
        if (if-eqz(p8)) goto L_24;
      L_24:
      L_2d:
        new PublishedWorkflow(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return PublishedWorkflow.$childSerializers;
    }

    public static PublishedWorkflow copy$default(PublishedWorkflow p0, String p1, String p2, String p3, Map p4, Map p5, Map p6, String p7, String p8, int p9, Object p10) {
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
        p0.copy(id, displayName, initialStepId, steps, screens, metadata, hash, singleStepFallbackId);
        return PublishedWorkflow.copy(..);
    }

    public static void getDismissExitOffer$annotations() {
        return;
    }

    public static void getDisplayName$annotations() {
        return;
    }

    public static void getInitialStepId$annotations() {
        return;
    }

    public static void getMetadata$annotations() {
        return;
    }

    public static void getSingleStepFallbackId$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PublishedWorkflow p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, id);
        p1.U(p2, 1, displayName);
        p1.U(p2, 2, initialStepId);
        p1.V(p2, 3, initialStepId, steps);
        p1.V(p2, 4, PublishedWorkflow.$childSerializers, screens);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2f;
      L_2f:
        c.c();
        Intrinsics.c(metadata, c.c(..));
        if (if-nez(Intrinsics.c(..))) goto L_43;
      L_3b:
        p1.V(p2, 5, JsonObjectToMapSerializer.INSTANCE, metadata);
      L_43:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_4a;
      L_4a:
        if (if-eqz(hash)) goto L_56;
      L_4e:
        p1.A(p2, 6, bw5.a, hash);
      L_56:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_5d;
      L_5d:
        if (if-eqz(singleStepFallbackId)) goto L_69;
      L_61:
        p1.A(p2, 7, bw5.a, singleStepFallbackId);
      L_69:
        return;
    }

    public final String component1() {
        return id;
    }

    public final String component2() {
        return displayName;
    }

    public final String component3() {
        return initialStepId;
    }

    public final Map component4() {
        return steps;
    }

    public final Map component5() {
        return screens;
    }

    public final Map component6() {
        return metadata;
    }

    public final String component7() {
        return hash;
    }

    public final String component8() {
        return singleStepFallbackId;
    }

    public final PublishedWorkflow copy(String p0, String p1, String p2, Map p3, Map p4, Map p5, String p6, String p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new PublishedWorkflow(p0, p1, p2, p3, p4, p5, p6, p7);
        return new PublishedWorkflow(..);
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
        Intrinsics.c(displayName, displayName);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(initialStepId, initialStepId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(steps, steps);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(screens, screens);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(metadata, metadata);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(hash, hash);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(singleStepFallbackId, singleStepFallbackId);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        return 1;
    }

    public final WorkflowExitOffer getDismissExitOffer() {
        if (if-nez(singleStepFallbackId)) goto L_6;
        return 0;
      L_6:
        steps.get(singleStepFallbackId);
        if (if-nez(Map.get(..))) goto L_11;
        return 0;
      L_11:
        Map.get(..).getScreenId();
        if (if-nez(WorkflowStep.getScreenId(..))) goto L_18;
        return 0;
      L_18:
        screens.get(WorkflowStep.getScreenId(..));
        if (if-eqz(Map.get(..))) goto L_3e;
        Map.get(..).getExitOffers();
        if (if-eqz(WorkflowScreen.getExitOffers(..))) goto L_3e;
        WorkflowScreen.getExitOffers(..).getDismiss();
        if (if-eqz(ExitOffers.getDismiss(..))) goto L_3e;
        ExitOffers.getDismiss(..).getOfferingId();
        if (if-nez(ExitOffer.getOfferingId(..))) goto L_35;
      L_35:
        Map.get(..).getId();
        new WorkflowExitOffer(ExitOffer.getOfferingId(..), WorkflowStep.getId(..));
      L_3e:
        return new WorkflowExitOffer(..);
    }

    public final String getDisplayName() {
        return displayName;
    }

    public final String getHash() {
        return hash;
    }

    public final String getId() {
        return id;
    }

    public final String getInitialStepId() {
        return initialStepId;
    }

    public final Map getMetadata() {
        return metadata;
    }

    public final Map getScreens() {
        return screens;
    }

    public final String getSingleStepFallbackId() {
        return singleStepFallbackId;
    }

    public final Map getSteps() {
        return steps;
    }

    public int hashCode() {
        id.hashCode();
        xp5.f(String.hashCode(..), displayName, 31);
        xp5.f(xp5.f(..), initialStepId, 31);
        xp5.h(steps, xp5.f(..), 31);
        xp5.h(screens, xp5.h(..), 31);
        xp5.h(metadata, xp5.h(..), 31);
        if (if-nez(hash)) goto L_2e;
      L_2e:
        0.hashCode();
      L_32:
        if (if-nez(singleStepFallbackId)) goto L_39;
      L_39:
        singleStepFallbackId.hashCode();
      L_3d:
        return xp5.h(..);
    }

    public String toString() {
        new StringBuilder("PublishedWorkflow(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", displayName=");
        new StringBuilder(..).append(displayName);
        new StringBuilder(..).append(", initialStepId=");
        new StringBuilder(..).append(initialStepId);
        new StringBuilder(..).append(", steps=");
        new StringBuilder(..).append(steps);
        new StringBuilder(..).append(", screens=");
        new StringBuilder(..).append(screens);
        new StringBuilder(..).append(", metadata=");
        new StringBuilder(..).append(metadata);
        new StringBuilder(..).append(", hash=");
        new StringBuilder(..).append(hash);
        new StringBuilder(..).append(", singleStepFallbackId=");
        sx2.r(new StringBuilder(..), singleStepFallbackId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowAssetPrewarmer
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowAssetPrewarmer {
    private final PaywallAssetWarming assetWarming;
    private final OfferingFontPreDownloader offeringFontPreDownloader;
    private final UiConfigProvider uiConfigProvider;
    private final Set warmedWorkflowIds;

    public WorkflowAssetPrewarmer(UiConfigProvider p0, PaywallAssetWarming p1, OfferingFontPreDownloader p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        uiConfigProvider = p0;
        assetWarming = p1;
        offeringFontPreDownloader = p2;
        new LinkedHashSet();
        warmedWorkflowIds = new LinkedHashSet(..);
        return;
    }

    public static final Object access$loadUiConfig(WorkflowAssetPrewarmer p0, nv0 p1) {
        p0.loadUiConfig(p1);
        return WorkflowAssetPrewarmer.loadUiConfig(..);
    }

    private final Object loadUiConfig(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WorkflowAssetPrewarmer$loadUiConfig$1(this, p0);
      L_18:
        if (if-eqz(label)) goto L_30;
        if (if-ne(label, 1)) goto L_2a;
        b.b(result);
      L_2a:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_30:
        b.b(result);
        label = 1;
        uiConfigProvider.getUiConfig(new WorkflowAssetPrewarmer$loadUiConfig$1(..));
        if (if-ne(UiConfigProvider.getUiConfig(..), CoroutineSingletons.d)) goto L_3e;
        return CoroutineSingletons.d;
      L_3e:
        return UiConfigProvider.getUiConfig(..);
      L_41:
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Failed to load ui_config; skipping workflow asset prewarm.", uiConfigProvider);
        return 0;
        throw uiConfigProvider;
    }

    public final Object onWorkflowLoaded(String p0, Function2 p1, nv0 p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WorkflowAssetPrewarmer$onWorkflowLoaded$1(this, p2);
      L_18:
        if (if-eqz(label)) goto L_51;
        if (if-eq(label, 1)) goto L_3f;
        if (if-ne(label, 2)) goto L_38;
        b.b(result);
      L_38:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_3f:
        b.b(result);
      L_51:
        b.b(result);
        warmedWorkflowIds.contains(L$1);
        if (if-eqz(Set.contains(..))) goto L_63;
        return Unit.a;
      L_63:
        L$0 = Unit.a;
        L$1 = L$1;
        L$2 = L$2;
        label = 1;
        Unit.a.loadUiConfig(new WorkflowAssetPrewarmer$onWorkflowLoaded$1(..));
        if (if-ne(WorkflowAssetPrewarmer.loadUiConfig(..), CoroutineSingletons.d)) goto L_72;
      L_72:
        if (if-nez(WorkflowAssetPrewarmer.loadUiConfig(..))) goto L_79;
        return Unit.a;
      L_79:
        L$0 = Unit.a;
        L$1 = L$1;
        L$2 = WorkflowAssetPrewarmer.loadUiConfig(..);
        label = 2;
        L$2.invoke(L$1, new WorkflowAssetPrewarmer$onWorkflowLoaded$1(..));
        if (if-ne(Function2.invoke(..), CoroutineSingletons.d)) goto L_88;
      L_87:
        return CoroutineSingletons.d;
      L_88:
      L_8c:
        if (if-eqz(Function2.invoke(..))) goto L_a5;
        Unit.a.preDownloadWorkflowAssets(Function2.invoke(..), WorkflowAssetPrewarmer.loadUiConfig(..));
      L_94:
        LogWrapperKt.getCurrentLogHandler();
        db0.j("Failed to prewarm assets for workflow '", L$1, "'.");
        LogHandler.e("[Purchases] - ERROR", db0.j(..), WorkflowAssetPrewarmer.loadUiConfig(..));
      L_a5:
        return Unit.a;
        throw Unit.a;
        throw Unit.a;
    }

    public final void preDownloadWorkflowAssets(PublishedWorkflow p0, UiConfig p1) {
        p0.getClass();
        p1.getClass();
        p0.getId();
        warmedWorkflowIds.add(PublishedWorkflow.getId(..));
        if (if-nez(Set.add(..))) goto L_17;
        return;
      L_17:
        assetWarming.isAvailable();
        if (if-eqz(PaywallAssetWarming.isAvailable(..))) goto L_97;
        WorkflowScreenOrderKt.screensInVisitOrder(p0);
        ok0.p(WorkflowScreenOrderKt.screensInVisitOrder(..), 10);
        new ArrayList(ok0.p(..));
        Iterable.iterator();
      L_33:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4f;
        Iterable.iterator(..).next();
        Iterator.next(..).getComponentsConfig();
        ComponentsConfig.getBase();
        PaywallComponentAssetsKt.collectAssets(ComponentsConfig.getBase(..));
        new ArrayList(..).add(PaywallComponentAssetsKt.collectAssets(..));
      L_4f:
        new LinkedHashSet();
        new ArrayList(..).iterator();
      L_5a:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_70;
        ArrayList.iterator(..).next();
        Iterator.next(..).getImageUris();
        sk0.t(PaywallComponentAssets.getImageUris(..), new LinkedHashSet(..));
      L_70:
        assetWarming.warmImages(new LinkedHashSet(..));
        new LinkedHashSet();
        new ArrayList(..).iterator();
      L_7e:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_94;
        ArrayList.iterator(..).next();
        Iterator.next(..).getWebViewUrls();
        sk0.t(PaywallComponentAssets.getWebViewUrls(..), new LinkedHashSet(..));
      L_94:
        assetWarming.warmWebViewUrls(new LinkedHashSet(..));
      L_97:
        p1.getApp();
        UiConfig.getApp(..).getFonts();
        UiConfig$AppConfig.getFonts(..).values();
        offeringFontPreDownloader.preDownloadFontsIfNeeded(Map.values(..));
        return;
        throw offeringFontPreDownloader;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowExitOffer
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowExitOffer {
    private final String offeringId;
    private final String stepId;

    public WorkflowExitOffer(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        offeringId = p0;
        stepId = p1;
        return;
    }

    public static WorkflowExitOffer copy$default(WorkflowExitOffer p0, String p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(offeringId, stepId);
        return WorkflowExitOffer.copy(..);
    }

    public final String component1() {
        return offeringId;
    }

    public final String component2() {
        return stepId;
    }

    public final WorkflowExitOffer copy(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new WorkflowExitOffer(p0, p1);
        return new WorkflowExitOffer(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(offeringId, offeringId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(stepId, stepId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getOfferingId() {
        return offeringId;
    }

    public final String getStepId() {
        return stepId;
    }

    public int hashCode() {
        offeringId.hashCode();
        stepId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WorkflowExitOffer(offeringId=");
        new StringBuilder(..).append(offeringId);
        new StringBuilder(..).append(", stepId=");
        sx2.r(new StringBuilder(..), stepId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowJsonParser
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowJsonParser {
    public static final WorkflowJsonParser INSTANCE;

    static <clinit>() {
        new WorkflowJsonParser();
        INSTANCE = new WorkflowJsonParser(..);
        return;
    }

    private WorkflowJsonParser() {
        new Object();
        return;
    }

    public final PublishedWorkflow parsePublishedWorkflow(String p0) {
        p0.getClass();
        JsonTools.INSTANCE.getJson();
        JsonTools.getJson(..).getClass();
        PublishedWorkflow.Companion.serializer();
        JsonTools.getJson(..).b(p0, PublishedWorkflow$Companion.serializer(..));
        return xu2.b(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowManager
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowManager {
    private Deferred inFlightReadiness;
    private final Object readinessLock;
    private final CoroutineScope scope;
    private final UiConfigProvider uiConfigProvider;
    private final WorkflowAssetPrewarmer workflowAssetPrewarmer;
    private final WorkflowsConfigProvider workflowsConfigProvider;

    public WorkflowManager(WorkflowsConfigProvider p0, UiConfigProvider p1, WorkflowAssetPrewarmer p2, CoroutineScope p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        workflowsConfigProvider = p0;
        uiConfigProvider = p1;
        workflowAssetPrewarmer = p2;
        scope = p3;
        new Object();
        readinessLock = new Object(..);
        return;
    }

    public WorkflowManager(WorkflowsConfigProvider p0, UiConfigProvider p1, WorkflowAssetPrewarmer p2, CoroutineScope p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p4)) goto L_16;
        SupervisorKt.b();
        e.c(SupervisorKt.b(..), DefaultIoScheduler.e);
        CoroutineScopeKt.a(e.c(..));
      L_16:
        new WorkflowManager(p0, p1, p2, CoroutineScopeKt.a(..));
        return;
    }

    public static final Object access$awaitBestEffort(WorkflowManager p0, String p1, Function1 p2, nv0 p3) {
        p0.awaitBestEffort(p1, p2, p3);
        return WorkflowManager.awaitBestEffort(..);
    }

    public static final Deferred access$getInFlightReadiness$p(WorkflowManager p0) {
        return inFlightReadiness;
    }

    public static final Object access$getReadinessLock$p(WorkflowManager p0) {
        return readinessLock;
    }

    public static final WorkflowAssetPrewarmer access$getWorkflowAssetPrewarmer$p(WorkflowManager p0) {
        return workflowAssetPrewarmer;
    }

    public static final WorkflowsConfigProvider access$getWorkflowsConfigProvider$p(WorkflowManager p0) {
        return workflowsConfigProvider;
    }

    public static final Object access$loadUiConfig(WorkflowManager p0, String p1, nv0 p2) {
        p0.loadUiConfig(p1, p2);
        return WorkflowManager.loadUiConfig(..);
    }

    public static final Object access$readyUiConfig(WorkflowManager p0, nv0 p1) {
        p0.readyUiConfig(p1);
        return WorkflowManager.readyUiConfig(..);
    }

    public static final void access$setInFlightReadiness$p(WorkflowManager p0, Deferred p1) {
        inFlightReadiness = p1;
        return;
    }

    private final Object awaitBestEffort(String p0, Function1 p1, nv0 p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WorkflowManager$awaitBestEffort$1(this, p2);
      L_18:
        if (if-eqz(label)) goto L_39;
        if (if-ne(label, 1)) goto L_32;
        b.b(result);
      L_32:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_39:
        b.b(result);
        L$0 = 0;
        L$1 = L$1;
        label = 1;
        p1.invoke(new WorkflowManager$awaitBestEffort$1(..));
        if (if-ne(Function1.invoke(..), CoroutineSingletons.d)) goto L_56;
        return CoroutineSingletons.d;
      L_49:
        LogWrapperKt.getCurrentLogHandler();
        Function1.invoke(..).readinessFailureMessage(L$1);
        LogHandler.e("[Purchases] - ERROR", WorkflowManager.readinessFailureMessage(..), p1);
      L_56:
        return Unit.a;
        throw Unit.a;
    }

    private final Object loadUiConfig(String p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WorkflowManager$loadUiConfig$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_35;
        if (if-ne(label, 1)) goto L_2f;
        b.b(result);
      L_2f:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_35:
        b.b(result);
        L$0 = L$0;
        label = 1;
        uiConfigProvider.getUiConfig(new WorkflowManager$loadUiConfig$1(..));
        if (if-ne(UiConfigProvider.getUiConfig(..), CoroutineSingletons.d)) goto L_45;
        return CoroutineSingletons.d;
      L_45:
        return UiConfigProvider.getUiConfig(..);
      L_48:
        LogWrapperKt.getCurrentLogHandler();
        db0.j("Failed to load ui_config for workflow '", L$0, "'.");
        LogHandler.e("[Purchases] - ERROR", db0.j(..), uiConfigProvider);
        return 0;
        throw uiConfigProvider;
    }

    private final String readinessFailureMessage(String p0) {
        db0.j("Failed to ready ", p0, " before getOfferings; proceeding without it.");
        return db0.j(..);
    }

    private final Object readyUiConfig(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WorkflowManager$readyUiConfig$1(this, p0);
      L_18:
        if (if-eqz(label)) goto L_32;
        if (if-ne(label, 1)) goto L_2c;
        b.b(result);
      L_2c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_32:
        b.b(result);
        L$0 = "call to 'resume' before 'invoke' with coroutine";
        label = 1;
        uiConfigProvider.resolveUiConfig(new WorkflowManager$readyUiConfig$1(..));
        if (if-ne(UiConfigProvider.resolveUiConfig(..), CoroutineSingletons.d)) goto L_42;
        return CoroutineSingletons.d;
      L_42:
        if (if-nez(new WorkflowManager$readyUiConfig$1(..))) goto L_e6;
        Intrinsics.c(UiConfigProvider.resolveUiConfig(..), UiConfigResolution$NotConfigured.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_7a;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_e6;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "Remote config has no ui_config to resolve before getOfferings.");
      L_7a:
        Intrinsics.c(LogWrapperKt.getCurrentLogHandler(..), UiConfigResolution$Disabled.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_9f;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_e6;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Remote config is disabled for this session; skipping ui_config readiness before getOfferings.");
      L_9f:
        Intrinsics.c(LogWrapperKt.getCurrentLogHandler(..), UiConfigResolution$Superseded.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_cf;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_e6;
        new StringBuilder("Remote config is disabled for this session; skipping ui_config readiness before getOfferings.");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "ui_config was superseded by a newer config commit before getOfferings; the next read re-resolves it.");
      L_cf:
        Intrinsics.c(LogWrapperKt.getCurrentLogHandler(..), UiConfigResolution$Unavailable.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_e6;
        LogWrapperKt.getCurrentLogHandler();
        StringBuilder.toString(..).readinessFailureMessage("ui_config");
        LogHandler.e("[Purchases] - ERROR", WorkflowManager.readinessFailureMessage(..), 0);
      L_e6:
        return Unit.a;
    }

    public final void close() {
        CoroutineScopeKt.b(scope, 0);
        return;
    }

    public final Object getWorkflow(String p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WorkflowManager$getWorkflow$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_5c;
        if (if-eq(label, 1)) goto L_4f;
        if (if-eq(label, 2)) goto L_40;
        if (if-ne(label, 3)) goto L_39;
        b.b(result);
      L_39:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_40:
        b.b(result);
      L_4f:
        b.b(result);
      L_5c:
        b.b(result);
        L$0 = L$0;
        L$1 = L$1;
        label = 1;
        workflowsConfigProvider.workflowIdForOfferingId(L$1, L$0);
        if (if-ne(WorkflowsConfigProvider.workflowIdForOfferingId(..), CoroutineSingletons.d)) goto L_6e;
      L_6e:
        if (if-nez(WorkflowsConfigProvider.workflowIdForOfferingId(..))) goto L_73;
      L_73:
      L_74:
        L$0 = L$0;
        L$1 = WorkflowsConfigProvider.workflowIdForOfferingId(..);
        label = 2;
        L$0.getWorkflowBody(WorkflowsConfigProvider.workflowIdForOfferingId(..), L$0);
        if (if-ne(WorkflowManager.getWorkflowBody(..), CoroutineSingletons.d)) goto L_81;
      L_81:
        L$0 = L$0;
        L$1 = WorkflowsConfigProvider.workflowIdForOfferingId(..);
        L$2 = WorkflowManager.getWorkflowBody(..);
        label = 3;
        L$0.loadUiConfig(WorkflowsConfigProvider.workflowIdForOfferingId(..), L$0);
        if (if-ne(WorkflowManager.loadUiConfig(..), CoroutineSingletons.d)) goto L_92;
      L_91:
        return CoroutineSingletons.d;
      L_92:
      L_96:
        if (if-eqz(WorkflowManager.loadUiConfig(..))) goto L_9e;
        L$0.prewarmWorkflowAssets(WorkflowManager.getWorkflowBody(..), WorkflowManager.loadUiConfig(..));
        return WorkflowManager.getWorkflowBody(..);
      L_9e:
        db0.j("Workflow '", WorkflowsConfigProvider.workflowIdForOfferingId(..), "' resolved, but its UI config is unavailable.");
        new PurchasesError(PurchasesErrorCode.UnknownError, db0.j(..));
        new PurchasesException(new PurchasesError(..));
        throw new PurchasesException(..);
    }

    public final Object getWorkflowBody(String p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WorkflowManager$getWorkflowBody$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_33;
        if (if-ne(label, 1)) goto L_2c;
        b.b(result);
      L_2c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_33:
        b.b(result);
        L$0 = L$0;
        label = 1;
        workflowsConfigProvider.getWorkflow(L$0, new WorkflowManager$getWorkflowBody$1(..));
        if (if-ne(WorkflowsConfigProvider.getWorkflow(..), CoroutineSingletons.d)) goto L_43;
        return CoroutineSingletons.d;
      L_43:
        if (if-eqz(WorkflowsConfigProvider.getWorkflow(..))) goto L_48;
        return WorkflowsConfigProvider.getWorkflow(..);
      L_48:
        db0.j("Workflow '", L$0, "' is unavailable from remote config.");
        new PurchasesError(PurchasesErrorCode.UnknownError, db0.j(..));
        new PurchasesException(new PurchasesError(..));
        throw new PurchasesException(..);
    }

    public final Object offeringIdByWorkflowId(nv0 p0) {
        workflowsConfigProvider.offeringIdByWorkflowId(p0);
        return WorkflowsConfigProvider.offeringIdByWorkflowId(..);
    }

    public final void onPaywallConfigReady(Function0 p0) {
        p0.getClass();
        workflowsConfigProvider.prewarmOfferingAssets();
        uiConfigProvider.isWarm();
        if (if-eqz(UiConfigProvider.isWarm(..))) goto L_1c;
        workflowsConfigProvider.isWarmForCurrentOffering();
        if (if-eqz(WorkflowsConfigProvider.isWarmForCurrentOffering(..))) goto L_1c;
        p0.invoke();
        return;
      L_1c:
        if (if-nez(inFlightReadiness)) goto L_40;
        new WorkflowManager$onPaywallConfigReady$readiness$1$1(this, 0);
        BuildersKt.b(scope, 0, new WorkflowManager$onPaywallConfigReady$readiness$1$1(..), 3);
        inFlightReadiness = BuildersKt.b(..);
        new WorkflowManager$onPaywallConfigReady$readiness$1$2$1(this, BuildersKt.b(..));
        BuildersKt.b(..).K(new WorkflowManager$onPaywallConfigReady$readiness$1$2$1(..));
      L_40:
        new WorkflowManager$onPaywallConfigReady$1(BuildersKt.b(..), p0, 0);
        BuildersKt.d(scope, 0, 0, new WorkflowManager$onPaywallConfigReady$1(..), 3);
        return;
      L_4c:
        throw scope;
    }

    public final void prewarmWorkflowAssets(PublishedWorkflow p0, UiConfig p1) {
        p0.getClass();
        p1.getClass();
        new WorkflowManager$prewarmWorkflowAssets$1(this, p0, p1, 0);
        BuildersKt.d(scope, 0, 0, new WorkflowManager$prewarmWorkflowAssets$1(..), 3);
        return;
    }

    public final Object resolveWorkflow(String p0, nv0 p1) {
        workflowsConfigProvider.resolveWorkflow(p0, p1);
        return WorkflowsConfigProvider.resolveWorkflow(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowResolution
// ============================================================
package com.revenuecat.purchases.common.workflows;

public abstract class WorkflowResolution {
    private WorkflowResolution() {
        new Object();
        return;
    }

    public WorkflowResolution(DefaultConstructorMarker p0) {
        new WorkflowResolution();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowScreen
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowScreen {
    private static final KSerializer[] $childSerializers;
    public static final WorkflowScreen$Companion Companion;
    private final URL assetBaseURL;
    private final boolean automaticallyScaleFontSize;
    private final ComponentsConfig componentsConfig;
    private final Map componentsLocalizations;
    private final c config;
    private final String defaultLocaleIdentifier;
    private final ExitOffers exitOffers;
    private final String name;
    private final String offeringIdentifier;
    private final ProductChangeConfig productChangeConfig;
    private final int revision;
    private final Map stateDeclarations;
    private final String templateName;
    private final List zeroDecimalPlaceCountries;

    static <clinit>() {
        new WorkflowScreen$Companion(0);
        Companion = new WorkflowScreen$Companion(..);
        LocalizationData.Companion.serializer();
        new kb2(LocalizationKey$$serializer.INSTANCE, LocalizationData$Companion.serializer(..), 1);
        new kb2(LocaleId$$serializer.INSTANCE, new kb2(..), 1);
        $childSerializers = 14;
        return;
    }

    private WorkflowScreen(int p0, String p1, String p2, int p3, URL p4, ComponentsConfig p5, Map p6, String p7, c p8, String p9, List p10, ExitOffers p11, ProductChangeConfig p12, boolean p13, Map p14, ih5 p15) {
        if (if-ne(122, v0)) goto L_7a;
        new Object();
        if (if-nez(v0)) goto L_11;
        name = 0;
      L_11:
        name = p1;
      L_13:
        templateName = p2;
        if (if-nez(p1)) goto L_1d;
        revision = 0;
      L_1d:
        revision = p3;
      L_1f:
        assetBaseURL = p4;
        componentsConfig = p5;
        componentsLocalizations = p6;
        defaultLocaleIdentifier = p7;
        if (if-nez(0)) goto L_39;
        c.c();
        new Object();
        d = c.c(..);
        config = new Object(..);
      L_39:
        config = p8;
      L_3b:
        if (if-nez(new Object(..))) goto L_42;
        offeringIdentifier = 0;
      L_42:
        offeringIdentifier = p9;
      L_44:
        if (if-nez(new Object(..))) goto L_4d;
        zeroDecimalPlaceCountries = EmptyList.d;
      L_4d:
        zeroDecimalPlaceCountries = p10;
      L_4f:
        if (if-nez(EmptyList.d)) goto L_56;
        exitOffers = 0;
      L_56:
        exitOffers = p11;
      L_58:
        if (if-nez(EmptyList.d)) goto L_5f;
        productChangeConfig = 0;
      L_5f:
        productChangeConfig = p12;
      L_63:
        if (if-nez(p12)) goto L_6b;
      L_68:
        automaticallyScaleFontSize = 1;
      L_6b:
      L_6e:
        if (if-nez(p0)) goto L_75;
        stateDeclarations = 0;
        return;
      L_75:
        stateDeclarations = p14;
        return;
      L_7a:
        WorkflowScreen$$serializer.INSTANCE.getDescriptor();
        de4.H(p14, 122, WorkflowScreen$$serializer.getDescriptor(..));
        throw 0;
    }

    public WorkflowScreen(int p0, String p1, String p2, int p3, URL p4, ComponentsConfig p5, Map p6, String p7, c p8, String p9, List p10, ExitOffers p11, ProductChangeConfig p12, boolean p13, Map p14, ih5 p15, DefaultConstructorMarker p16) {
        new WorkflowScreen(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    private WorkflowScreen(String p0, String p1, int p2, URL p3, ComponentsConfig p4, Map p5, String p6, c p7, String p8, List p9, ExitOffers p10, ProductChangeConfig p11, boolean p12, Map p13) {
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        p9.getClass();
        new Object();
        name = p0;
        templateName = p1;
        revision = p2;
        assetBaseURL = p3;
        componentsConfig = p4;
        componentsLocalizations = p5;
        defaultLocaleIdentifier = p6;
        config = p7;
        offeringIdentifier = p8;
        zeroDecimalPlaceCountries = p9;
        exitOffers = p10;
        productChangeConfig = p11;
        automaticallyScaleFontSize = p12;
        stateDeclarations = p13;
        return;
    }

    public WorkflowScreen(String p0, String p1, int p2, URL p3, ComponentsConfig p4, Map p5, String p6, c p7, String p8, List p9, ExitOffers p10, ProductChangeConfig p11, boolean p12, Map p13, int p14, DefaultConstructorMarker p15) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(v1)) goto L_12;
      L_12:
      L_14:
        if (if-eqz(0)) goto L_25;
        c.c();
        new Object();
        d = c.c(..);
      L_25:
      L_27:
        if (if-eqz(new Object(..))) goto L_2d;
      L_2d:
      L_2f:
        if (if-eqz(new Object(..))) goto L_37;
      L_37:
      L_39:
        if (if-eqz(EmptyList.d)) goto L_3f;
      L_3f:
      L_41:
        if (if-eqz(EmptyList.d)) goto L_47;
      L_47:
      L_49:
        if (if-eqz(EmptyList.d)) goto L_51;
      L_51:
      L_53:
        if (if-eqz(p14)) goto L_5a;
      L_5a:
      L_5c:
        new WorkflowScreen(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, 0);
        return;
    }

    public WorkflowScreen(String p0, String p1, int p2, URL p3, ComponentsConfig p4, Map p5, String p6, c p7, String p8, List p9, ExitOffers p10, ProductChangeConfig p11, boolean p12, Map p13, DefaultConstructorMarker p14) {
        new WorkflowScreen(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return WorkflowScreen.$childSerializers;
    }

    public static WorkflowScreen copy-lZK2qHg$default(WorkflowScreen p0, String p1, String p2, int p3, URL p4, ComponentsConfig p5, Map p6, String p7, c p8, String p9, List p10, ExitOffers p11, ProductChangeConfig p12, boolean p13, Map p14, int p15, Object p16) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_a:
        if (if-eqz(v2)) goto L_11;
      L_11:
      L_13:
        if (if-eqz(v3)) goto L_1a;
      L_1a:
      L_1c:
        if (if-eqz(v4)) goto L_23;
      L_23:
      L_25:
        if (if-eqz(v5)) goto L_2c;
      L_2c:
      L_2e:
        if (if-eqz(v6)) goto L_35;
      L_35:
      L_37:
        if (if-eqz(v7)) goto L_3e;
      L_3e:
      L_40:
        if (if-eqz(v8)) goto L_47;
      L_47:
      L_49:
        if (if-eqz(v9)) goto L_50;
      L_50:
      L_52:
        if (if-eqz(v10)) goto L_59;
      L_59:
      L_5b:
        if (if-eqz(v11)) goto L_62;
      L_62:
      L_64:
        if (if-eqz(v12)) goto L_6b;
      L_6b:
      L_6d:
        if (if-eqz(v13)) goto L_74;
      L_74:
      L_76:
        if (if-eqz(p15)) goto L_9a;
      L_7e:
      L_9a:
      L_9d:
        p0.copy-lZK2qHg(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p13);
        return WorkflowScreen.copy-lZK2qHg(..);
    }

    public static void getAssetBaseURL$annotations() {
        return;
    }

    public static void getAutomaticallyScaleFontSize$annotations() {
        return;
    }

    public static void getComponentsConfig$annotations() {
        return;
    }

    public static void getComponentsLocalizations$annotations() {
        return;
    }

    public static void getConfig$annotations() {
        return;
    }

    public static void getDefaultLocaleIdentifier-uqtKvyA$annotations() {
        return;
    }

    public static void getExitOffers$annotations() {
        return;
    }

    public static void getOfferingIdentifier$annotations() {
        return;
    }

    public static void getProductChangeConfig$annotations() {
        return;
    }

    public static void getStateDeclarations$annotations() {
        return;
    }

    public static void getTemplateName$annotations() {
        return;
    }

    public static void getZeroDecimalPlaceCountries$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(WorkflowScreen p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_9;
      L_9:
        if (if-eqz(name)) goto L_15;
      L_d:
        p1.A(p2, 0, bw5.a, name);
      L_15:
        p1.U(p2, 1, templateName);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_22;
      L_22:
        if (if-eqz(revision)) goto L_2c;
      L_26:
        p1.N(2, revision, p2);
      L_2c:
        p1.V(p2, 3, URLSerializer.INSTANCE, assetBaseURL);
        p1.V(p2, 4, ComponentsConfig$$serializer.INSTANCE, componentsConfig);
        p1.V(p2, 5, WorkflowScreen.$childSerializers, componentsLocalizations);
        LocaleId.box-impl(defaultLocaleIdentifier);
        p1.V(p2, 6, LocaleId$$serializer.INSTANCE, LocaleId.box-impl(..));
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_59;
      L_59:
        c.c();
        new Object();
        d = c.c(..);
        Intrinsics.c(config, new Object(..));
        if (if-nez(Intrinsics.c(..))) goto L_74;
      L_6c:
        p1.V(p2, 7, mw2.a, config);
      L_74:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7b;
      L_7b:
        if (if-eqz(offeringIdentifier)) goto L_88;
      L_7f:
        p1.A(p2, 8, bw5.a, offeringIdentifier);
      L_88:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_8f;
      L_8f:
        Intrinsics.c(zeroDecimalPlaceCountries, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_a2;
      L_99:
        p1.V(p2, 9, GoogleListSerializer.INSTANCE, zeroDecimalPlaceCountries);
      L_a2:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_a9;
      L_a9:
        if (if-eqz(exitOffers)) goto L_b6;
      L_ad:
        p1.A(p2, 10, ExitOffers$$serializer.INSTANCE, exitOffers);
      L_b6:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_bd;
      L_bd:
        if (if-eqz(productChangeConfig)) goto L_ca;
      L_c1:
        p1.A(p2, 11, ProductChangeConfigSerializer.INSTANCE, productChangeConfig);
      L_ca:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_d1;
      L_d1:
        if (if-eq(automaticallyScaleFontSize, 1)) goto L_dc;
      L_d5:
        p1.T(p2, 12, automaticallyScaleFontSize);
      L_dc:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_e3;
      L_e3:
        if (if-eqz(stateDeclarations)) goto L_f0;
      L_e7:
        p1.A(p2, 13, StateDeclarationMapSerializer.INSTANCE, stateDeclarations);
      L_f0:
        return;
    }

    public final String component1() {
        return name;
    }

    public final List component10() {
        return zeroDecimalPlaceCountries;
    }

    public final ExitOffers component11() {
        return exitOffers;
    }

    public final ProductChangeConfig component12() {
        return productChangeConfig;
    }

    public final boolean component13() {
        return automaticallyScaleFontSize;
    }

    public final Map component14() {
        return stateDeclarations;
    }

    public final String component2() {
        return templateName;
    }

    public final int component3() {
        return revision;
    }

    public final URL component4() {
        return assetBaseURL;
    }

    public final ComponentsConfig component5() {
        return componentsConfig;
    }

    public final Map component6() {
        return componentsLocalizations;
    }

    public final String component7-uqtKvyA() {
        return defaultLocaleIdentifier;
    }

    public final c component8() {
        return config;
    }

    public final String component9() {
        return offeringIdentifier;
    }

    public final WorkflowScreen copy-lZK2qHg(String p0, String p1, int p2, URL p3, ComponentsConfig p4, Map p5, String p6, c p7, String p8, List p9, ExitOffers p10, ProductChangeConfig p11, boolean p12, Map p13) {
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        p9.getClass();
        new WorkflowScreen(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, 0);
        return new WorkflowScreen(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(templateName, templateName);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(revision, revision)) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(assetBaseURL, assetBaseURL);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(componentsConfig, componentsConfig);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(componentsLocalizations, componentsLocalizations);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        LocaleId.equals-impl0(defaultLocaleIdentifier, defaultLocaleIdentifier);
        if (if-nez(LocaleId.equals-impl0(..))) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(config, config);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        Intrinsics.c(offeringIdentifier, offeringIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        return 0;
      L_6b:
        Intrinsics.c(zeroDecimalPlaceCountries, zeroDecimalPlaceCountries);
        if (if-nez(Intrinsics.c(..))) goto L_76;
        return 0;
      L_76:
        Intrinsics.c(exitOffers, exitOffers);
        if (if-nez(Intrinsics.c(..))) goto L_81;
        return 0;
      L_81:
        Intrinsics.c(productChangeConfig, productChangeConfig);
        if (if-nez(Intrinsics.c(..))) goto L_8c;
        return 0;
      L_8c:
        if (if-eq(automaticallyScaleFontSize, automaticallyScaleFontSize)) goto L_93;
        return 0;
      L_93:
        Intrinsics.c(stateDeclarations, stateDeclarations);
        if (if-nez(Intrinsics.c(..))) goto L_9e;
        return 0;
      L_9e:
        return 1;
    }

    public final URL getAssetBaseURL() {
        return assetBaseURL;
    }

    public final boolean getAutomaticallyScaleFontSize() {
        return automaticallyScaleFontSize;
    }

    public final ComponentsConfig getComponentsConfig() {
        return componentsConfig;
    }

    public final Map getComponentsLocalizations() {
        return componentsLocalizations;
    }

    public final c getConfig() {
        return config;
    }

    public final String getDefaultLocaleIdentifier-uqtKvyA() {
        return defaultLocaleIdentifier;
    }

    public final ExitOffers getExitOffers() {
        return exitOffers;
    }

    public final String getName() {
        return name;
    }

    public final String getOfferingIdentifier() {
        return offeringIdentifier;
    }

    public final ProductChangeConfig getProductChangeConfig() {
        return productChangeConfig;
    }

    public final int getRevision() {
        return revision;
    }

    public final Map getStateDeclarations() {
        return stateDeclarations;
    }

    public final String getTemplateName() {
        return templateName;
    }

    public final List getZeroDecimalPlaceCountries() {
        return zeroDecimalPlaceCountries;
    }

    public int hashCode() {
        if (if-nez(name)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        xp5.f(String.hashCode(..), templateName, 31);
        sx2.a(revision, xp5.f(..), 31);
        assetBaseURL.hashCode();
        componentsConfig.hashCode();
        xp5.h(componentsLocalizations, ComponentsConfig.hashCode(..), 31);
        LocaleId.hashCode-impl(defaultLocaleIdentifier);
        xp5.h(d, LocaleId.hashCode-impl(..), 31);
        if (if-nez(offeringIdentifier)) goto L_46;
      L_46:
        0.hashCode();
      L_4a:
        xp5.d(xp5.h(..), 31, zeroDecimalPlaceCountries);
        if (if-nez(exitOffers)) goto L_58;
      L_58:
        0.hashCode();
      L_5c:
        if (if-nez(productChangeConfig)) goto L_64;
      L_64:
        0.hashCode();
      L_68:
        xp5.e(xp5.d(..), 31, automaticallyScaleFontSize);
        if (if-nez(stateDeclarations)) goto L_75;
      L_75:
        stateDeclarations.hashCode();
      L_79:
        return xp5.e(..);
    }

    public String toString() {
        new StringBuilder("WorkflowScreen(name=");
        new StringBuilder(..).append(name);
        new StringBuilder(..).append(", templateName=");
        new StringBuilder(..).append(templateName);
        new StringBuilder(..).append(", revision=");
        new StringBuilder(..).append(revision);
        new StringBuilder(..).append(", assetBaseURL=");
        new StringBuilder(..).append(assetBaseURL);
        new StringBuilder(..).append(", componentsConfig=");
        new StringBuilder(..).append(componentsConfig);
        new StringBuilder(..).append(", componentsLocalizations=");
        new StringBuilder(..).append(componentsLocalizations);
        new StringBuilder(..).append(", defaultLocaleIdentifier=");
        LocaleId.toString-impl(defaultLocaleIdentifier);
        new StringBuilder(..).append(LocaleId.toString-impl(..));
        new StringBuilder(..).append(", config=");
        new StringBuilder(..).append(config);
        new StringBuilder(..).append(", offeringIdentifier=");
        new StringBuilder(..).append(offeringIdentifier);
        new StringBuilder(..).append(", zeroDecimalPlaceCountries=");
        new StringBuilder(..).append(zeroDecimalPlaceCountries);
        new StringBuilder(..).append(", exitOffers=");
        new StringBuilder(..).append(exitOffers);
        new StringBuilder(..).append(", productChangeConfig=");
        new StringBuilder(..).append(productChangeConfig);
        new StringBuilder(..).append(", automaticallyScaleFontSize=");
        new StringBuilder(..).append(automaticallyScaleFontSize);
        new StringBuilder(..).append(", stateDeclarations=");
        xp5.o(new StringBuilder(..), stateDeclarations, 41);
        return xp5.o(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowScreenOrderKt
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowScreenOrderKt {
    private static final List nextStepIds(WorkflowStep p0) {
        p0.getTriggers();
        ok0.p(WorkflowStep.getTriggers(..), 10);
        new ArrayList(ok0.p(..));
        WorkflowStep.getTriggers(..).iterator();
      L_13:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_27;
        Iterable.iterator(..).next();
        Iterator.next(..).getActionId();
        new ArrayList(..).add(WorkflowTrigger.getActionId(..));
      L_27:
        p0.getTriggerActions();
        WorkflowStep.getTriggerActions(..).keySet();
        CollectionsKt.Z(Map.keySet(..), new ArrayList(..));
        new ArrayList();
        CollectionsKt.Z(..).iterator();
      L_3e:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_67;
        ArrayList.iterator(..).next();
        p0.getTriggerActions();
        WorkflowStep.getTriggerActions(..).get(Iterator.next(..));
        if (if-eqz(WorkflowStep.getTriggerActions(..))) goto L_5a;
      L_5a:
      L_5b:
        if (if-eqz(0)) goto L_61;
        0.getStepId();
      L_61:
        if (if-eqz(WorkflowTriggerAction$Step.getStepId(..))) goto L_3e;
        new ArrayList(..).add(WorkflowTriggerAction$Step.getStepId(..));
      L_67:
        return new ArrayList(..);
    }

    public static final List screensInVisitOrder(PublishedWorkflow p0) {
        p0.getClass();
        p0.getInitialStepId();
        p0.getSingleStepFallbackId();
        nj5.d(v0);
        CollectionsKt.p0(nj5.d(..));
        new cp(nj5.d(..));
        new LinkedHashSet();
      L_21:
        new cp(..).isEmpty();
        if (if-nez(cp.isEmpty(..))) goto L_5f;
        p0.getSteps();
        new cp(..).removeFirst();
        PublishedWorkflow.getSteps(..).get(cp.removeFirst(..));
        if (if-nez(Map.get(..))) goto L_38;
      L_38:
        Map.get(..).getScreenId();
        if (if-eqz(WorkflowStep.getScreenId(..))) goto L_41;
        new LinkedHashSet(..).add(WorkflowStep.getScreenId(..));
      L_41:
        WorkflowScreenOrderKt.nextStepIds(Map.get(..));
        Iterable.iterator();
      L_49:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_21;
        Iterable.iterator(..).next();
        CollectionsKt.p0(..).add(Iterator.next(..));
        if (if-eqz(Set.add(..))) goto L_49;
        new cp(..).addLast(Iterator.next(..));
      L_5f:
        p0.getScreens();
        PublishedWorkflow.getScreens(..).keySet();
        oj5.h(new LinkedHashSet(..), Map.keySet(..));
        new ArrayList();
        oj5.h(..).iterator();
      L_76:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_92;
        Iterable.iterator(..).next();
        p0.getScreens();
        PublishedWorkflow.getScreens(..).get(Iterator.next(..));
        if (if-eqz(Map.get(..))) goto L_76;
        new ArrayList(..).add(Map.get(..));
      L_92:
        return new ArrayList(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowScreenType
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowScreenType {
    public static final WorkflowScreenType INSTANCE = null;
    public static final String METADATA_KEY = "screen_type";
    public static final String PAYWALL = "paywall";

    static <clinit>() {
        new WorkflowScreenType();
        INSTANCE = new WorkflowScreenType(..);
        return;
    }

    private WorkflowScreenType() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowStep
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowStep {
    private static final KSerializer[] $childSerializers;
    public static final WorkflowStep$Companion Companion;
    private final String id;
    private final b metadata;
    private final Map outputs;
    private final Map paramValues;
    private final String screenId;
    private final Map triggerActions;
    private final List triggers;
    private final String type;

    static <clinit>() {
        new WorkflowStep$Companion(0);
        Companion = new WorkflowStep$Companion(..);
        new kb2(bw5.a, xv2.a, 1);
        new ep(WorkflowTrigger$$serializer.INSTANCE, 0);
        new kb2(bw5.a, xv2.a, 1);
        new kb2(bw5.a, WorkflowTriggerActionSerializer.INSTANCE, 1);
        $childSerializers = 8;
        return;
    }

    public WorkflowStep(int p0, String p1, String p2, String p3, Map p4, List p5, Map p6, Map p7, b p8, ih5 p9) {
        if (if-ne(3, p9)) goto L_52;
        new Object();
        id = p1;
        type = p2;
        if (if-nez(p1)) goto L_14;
        screenId = 0;
      L_14:
        screenId = p3;
      L_16:
        if (if-nez(p1)) goto L_21;
        c.c();
        paramValues = c.c(..);
      L_21:
        paramValues = p4;
      L_23:
        if (if-nez(c.c(..))) goto L_2c;
        triggers = EmptyList.d;
      L_2c:
        triggers = p5;
      L_2e:
        if (if-nez(EmptyList.d)) goto L_39;
        c.c();
        outputs = c.c(..);
      L_39:
        outputs = p6;
      L_3b:
        if (if-nez(c.c(..))) goto L_46;
        c.c();
        triggerActions = c.c(..);
      L_46:
        triggerActions = p7;
      L_48:
        if (if-nez(p0)) goto L_4f;
        metadata = 0;
        return;
      L_4f:
        metadata = p8;
        return;
      L_52:
        WorkflowStep$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 3, WorkflowStep$$serializer.getDescriptor(..));
        throw 0;
    }

    public WorkflowStep(String p0, String p1, String p2, Map p3, List p4, Map p5, Map p6, b p7) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        new Object();
        id = p0;
        type = p1;
        screenId = p2;
        paramValues = p3;
        triggers = p4;
        outputs = p5;
        triggerActions = p6;
        metadata = p7;
        return;
    }

    public WorkflowStep(String p0, String p1, String p2, Map p3, List p4, Map p5, Map p6, b p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_e;
        c.c();
      L_e:
        if (if-eqz(p9)) goto L_14;
      L_14:
        if (if-eqz(p9)) goto L_1c;
        c.c();
      L_1c:
        if (if-eqz(p9)) goto L_24;
        c.c();
      L_24:
        if (if-eqz(p8)) goto L_29;
      L_29:
        new WorkflowStep(p0, p1, 0, c.c(..), EmptyList.d, c.c(..), c.c(..), 0);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return WorkflowStep.$childSerializers;
    }

    public static WorkflowStep copy$default(WorkflowStep p0, String p1, String p2, String p3, Map p4, List p5, Map p6, Map p7, b p8, int p9, Object p10) {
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
        p0.copy(id, type, screenId, paramValues, triggers, outputs, triggerActions, metadata);
        return WorkflowStep.copy(..);
    }

    public static void getParamValues$annotations() {
        return;
    }

    public static void getScreenId$annotations() {
        return;
    }

    public static void getStepScreenType$annotations() {
        return;
    }

    public static void getTriggerActions$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(WorkflowStep p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, id);
        p1.U(p2, 1, type);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_15;
      L_15:
        if (if-eqz(screenId)) goto L_21;
      L_19:
        p1.A(p2, 2, bw5.a, screenId);
      L_21:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_28;
      L_28:
        c.c();
        Intrinsics.c(paramValues, c.c(..));
        if (if-nez(Intrinsics.c(..))) goto L_3e;
      L_34:
        p1.V(p2, 3, c.c(..), paramValues);
      L_3e:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_45;
      L_45:
        Intrinsics.c(triggers, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_59;
      L_4f:
        p1.V(p2, 4, EmptyList.d, triggers);
      L_59:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_60;
      L_60:
        c.c();
        Intrinsics.c(outputs, c.c(..));
        if (if-nez(Intrinsics.c(..))) goto L_76;
      L_6c:
        p1.V(p2, 5, c.c(..), outputs);
      L_76:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7d;
      L_7d:
        c.c();
        Intrinsics.c(triggerActions, c.c(..));
        if (if-nez(Intrinsics.c(..))) goto L_93;
      L_89:
        p1.V(p2, 6, WorkflowStep.$childSerializers, triggerActions);
      L_93:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_9a;
      L_9a:
        if (if-eqz(metadata)) goto L_a6;
      L_9e:
        p1.A(p2, 7, xv2.a, metadata);
      L_a6:
        return;
    }

    public final String component1() {
        return id;
    }

    public final String component2() {
        return type;
    }

    public final String component3() {
        return screenId;
    }

    public final Map component4() {
        return paramValues;
    }

    public final List component5() {
        return triggers;
    }

    public final Map component6() {
        return outputs;
    }

    public final Map component7() {
        return triggerActions;
    }

    public final b component8() {
        return metadata;
    }

    public final WorkflowStep copy(String p0, String p1, String p2, Map p3, List p4, Map p5, Map p6, b p7) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        new WorkflowStep(p0, p1, p2, p3, p4, p5, p6, p7);
        return new WorkflowStep(..);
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
        Intrinsics.c(type, type);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(screenId, screenId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(paramValues, paramValues);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(triggers, triggers);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(outputs, outputs);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(triggerActions, triggerActions);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(metadata, metadata);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        return 1;
    }

    public final String getId() {
        return id;
    }

    public final b getMetadata() {
        return metadata;
    }

    public final Map getOutputs() {
        return outputs;
    }

    public final Map getParamValues() {
        return paramValues;
    }

    public final String getScreenId() {
        return screenId;
    }

    public final List getStepScreenType() {
        if (if-eqz(v0)) goto L_a;
      L_a:
      L_b:
        if (if-nez(0)) goto L_e;
      L_e:
        0.get("screen_type");
        if (if-eqz("screen_type")) goto L_1b;
      L_1b:
      L_1c:
        if (if-nez(0)) goto L_1f;
      L_1e:
        return 0;
      L_1f:
        new ArrayList();
        d.iterator();
      L_2a:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_56;
        List.iterator(..).next();
        if (if-eqz(v3)) goto L_3d;
      L_3d:
      L_3e:
        if (if-eqz(0)) goto L_4f;
        0.b();
        if (if-eqz(d.b(..))) goto L_47;
      L_47:
      L_48:
        if (if-eqz(0)) goto L_4f;
        0.a();
      L_4f:
      L_50:
        if (if-eqz(0)) goto L_2a;
        new ArrayList(..).add(0);
      L_56:
        return new ArrayList(..);
    }

    public final Map getTriggerActions() {
        return triggerActions;
    }

    public final List getTriggers() {
        return triggers;
    }

    public final String getType() {
        return type;
    }

    public int hashCode() {
        id.hashCode();
        xp5.f(String.hashCode(..), type, 31);
        if (if-nez(screenId)) goto L_16;
      L_16:
        0.hashCode();
      L_1a:
        xp5.h(paramValues, xp5.f(..), 31);
        xp5.d(xp5.h(..), 31, triggers);
        xp5.h(outputs, xp5.d(..), 31);
        xp5.h(triggerActions, xp5.h(..), 31);
        if (if-nez(metadata)) goto L_39;
      L_39:
        metadata.hashCode();
      L_3d:
        return xp5.h(..);
    }

    public String toString() {
        new StringBuilder("WorkflowStep(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", screenId=");
        new StringBuilder(..).append(screenId);
        new StringBuilder(..).append(", paramValues=");
        new StringBuilder(..).append(paramValues);
        new StringBuilder(..).append(", triggers=");
        new StringBuilder(..).append(triggers);
        new StringBuilder(..).append(", outputs=");
        new StringBuilder(..).append(outputs);
        new StringBuilder(..).append(", triggerActions=");
        new StringBuilder(..).append(triggerActions);
        new StringBuilder(..).append(", metadata=");
        new StringBuilder(..).append(metadata);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowTrigger
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowTrigger {
    public static final WorkflowTrigger$Companion Companion;
    private final String actionId;
    private final String componentId;
    private final String name;
    private final WorkflowTriggerType type;

    static <clinit>() {
        new WorkflowTrigger$Companion(0);
        Companion = new WorkflowTrigger$Companion(..);
        return;
    }

    public WorkflowTrigger(int p0, String p1, WorkflowTriggerType p2, String p3, String p4, ih5 p5) {
        if (if-ne(15, p5)) goto L_12;
        new Object();
        name = p1;
        type = p2;
        actionId = p3;
        componentId = p4;
        return;
      L_12:
        WorkflowTrigger$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 15, WorkflowTrigger$$serializer.getDescriptor(..));
        throw 0;
    }

    public WorkflowTrigger(String p0, WorkflowTriggerType p1, String p2, String p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        name = p0;
        type = p1;
        actionId = p2;
        componentId = p3;
        return;
    }

    public static WorkflowTrigger copy$default(WorkflowTrigger p0, String p1, WorkflowTriggerType p2, String p3, String p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(name, type, actionId, componentId);
        return WorkflowTrigger.copy(..);
    }

    public static void getActionId$annotations() {
        return;
    }

    public static void getComponentId$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(WorkflowTrigger p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, name);
        p1.V(p2, 1, WorkflowTriggerTypeDeserializer.INSTANCE, type);
        p1.U(p2, 2, actionId);
        p1.U(p2, 3, componentId);
        return;
    }

    public final String component1() {
        return name;
    }

    public final WorkflowTriggerType component2() {
        return type;
    }

    public final String component3() {
        return actionId;
    }

    public final String component4() {
        return componentId;
    }

    public final WorkflowTrigger copy(String p0, WorkflowTriggerType p1, String p2, String p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new WorkflowTrigger(p0, p1, p2, p3);
        return new WorkflowTrigger(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(type, type)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(actionId, actionId);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(componentId, componentId);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        return 1;
    }

    public final String getActionId() {
        return actionId;
    }

    public final String getComponentId() {
        return componentId;
    }

    public final String getName() {
        return name;
    }

    public final WorkflowTriggerType getType() {
        return type;
    }

    public int hashCode() {
        name.hashCode();
        type.hashCode();
        xp5.f(Object.hashCode(..), actionId, 31);
        componentId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WorkflowTrigger(name=");
        new StringBuilder(..).append(name);
        new StringBuilder(..).append(", type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", actionId=");
        new StringBuilder(..).append(actionId);
        new StringBuilder(..).append(", componentId=");
        sx2.r(new StringBuilder(..), componentId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowTriggerAction
// ============================================================
package com.revenuecat.purchases.common.workflows;

public abstract class WorkflowTriggerAction {
    public static final WorkflowTriggerAction$Companion Companion;

    static <clinit>() {
        new WorkflowTriggerAction$Companion(0);
        Companion = new WorkflowTriggerAction$Companion(..);
        return;
    }

    private WorkflowTriggerAction() {
        new Object();
        return;
    }

    public WorkflowTriggerAction(DefaultConstructorMarker p0) {
        new WorkflowTriggerAction();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowTriggerActionSerializer
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowTriggerActionSerializer extends SealedDeserializerWithDefault {
    public static final WorkflowTriggerActionSerializer INSTANCE;

    static <clinit>() {
        new WorkflowTriggerActionSerializer();
        INSTANCE = new WorkflowTriggerActionSerializer(..);
        return;
    }

    private WorkflowTriggerActionSerializer() {
        new Pair("step", WorkflowTriggerActionSerializer$1.INSTANCE);
        um3.b(new Pair(..));
        new SealedDeserializerWithDefault("WorkflowTriggerAction", um3.b(..), WorkflowTriggerActionSerializer$2.INSTANCE, 0, 8, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowTriggerType
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowTriggerType extends Enum {
    private static final WorkflowTriggerType[] $VALUES;
    public static final WorkflowTriggerType$Companion Companion;
    public static final WorkflowTriggerType ON_PRESS;
    public static final WorkflowTriggerType UNKNOWN;

    private static final WorkflowTriggerType[] $values() {
        return v0;
    }

    static <clinit>() {
        new WorkflowTriggerType("ON_PRESS", 0);
        ON_PRESS = new WorkflowTriggerType(..);
        new WorkflowTriggerType("UNKNOWN", 1);
        UNKNOWN = new WorkflowTriggerType(..);
        WorkflowTriggerType.$values();
        $VALUES = WorkflowTriggerType.$values(..);
        new WorkflowTriggerType$Companion(0);
        Companion = new WorkflowTriggerType$Companion(..);
        return;
    }

    private WorkflowTriggerType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static WorkflowTriggerType valueOf(String p0) {
        Enum.valueOf(WorkflowTriggerType.class, p0);
        return Enum.valueOf(..);
    }

    public static WorkflowTriggerType[] values() {
        WorkflowTriggerType.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowTriggerTypeDeserializer
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowTriggerTypeDeserializer extends EnumDeserializerWithDefault {
    public static final WorkflowTriggerTypeDeserializer INSTANCE;

    static <clinit>() {
        new WorkflowTriggerTypeDeserializer();
        INSTANCE = new WorkflowTriggerTypeDeserializer(..);
        return;
    }

    private WorkflowTriggerTypeDeserializer() {
        new EnumDeserializerWithDefault(WorkflowTriggerType.UNKNOWN, 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowsConfigProvider {
    private static final WorkflowsConfigProvider$Companion Companion = null;
    private static final String KEY_OFFERING_IDENTIFIER = "offering_identifier";
    private final GenerationGuardedCache cache;
    private final Function0 currentOfferingIdProvider;
    private final RemoteConfigManager manager;
    private final u52 onWorkflowLoaded;
    private final Function0 prewarmOfferingIdsProvider;
    private final CoroutineScope scope;

    static <clinit>() {
        new WorkflowsConfigProvider$Companion(0);
        Companion = new WorkflowsConfigProvider$Companion(..);
        return;
    }

    public WorkflowsConfigProvider(RemoteConfigManager p0, Function0 p1, Function0 p2, u52 p3, CoroutineScope p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p4.getClass();
        new Object();
        manager = p0;
        currentOfferingIdProvider = p1;
        prewarmOfferingIdsProvider = p2;
        onWorkflowLoaded = p3;
        scope = p4;
        new GenerationGuardedCache();
        cache = new GenerationGuardedCache(..);
        return;
    }

    public WorkflowsConfigProvider(RemoteConfigManager p0, Function0 p1, Function0 p2, u52 p3, CoroutineScope p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(WorkflowsConfigProvider$1.INSTANCE)) goto L_10;
        new WorkflowsConfigProvider$2(WorkflowsConfigProvider$1.INSTANCE);
      L_10:
        if (if-eqz(WorkflowsConfigProvider$1.INSTANCE)) goto L_16;
      L_16:
        if (if-eqz(WorkflowsConfigProvider$1.INSTANCE)) goto L_2d;
        SupervisorKt.b();
        e.c(SupervisorKt.b(..), DefaultIoScheduler.e);
        CoroutineScopeKt.a(e.c(..));
      L_2d:
        new WorkflowsConfigProvider(p0, WorkflowsConfigProvider$1.INSTANCE, new WorkflowsConfigProvider$2(..), 0, CoroutineScopeKt.a(..));
        return;
    }

    public static final PublishedWorkflow access$decodeWorkflow(WorkflowsConfigProvider p0, String p1, byte[] p2) {
        p0.decodeWorkflow(p1, p2);
        return WorkflowsConfigProvider.decodeWorkflow(..);
    }

    public static final Object access$resolveWorkflowBody(WorkflowsConfigProvider p0, String p1, nv0 p2) {
        p0.resolveWorkflowBody(p1, p2);
        return WorkflowsConfigProvider.resolveWorkflowBody(..);
    }

    public static final Object access$resolveWorkflowBytes(WorkflowsConfigProvider p0, String p1, nv0 p2) {
        p0.resolveWorkflowBytes(p1, p2);
        return WorkflowsConfigProvider.resolveWorkflowBytes(..);
    }

    private final void announceWorkflowsToPrewarm(Map p0) {
        if (if-nez(onWorkflowLoaded)) goto L_5;
      L_5:
        if (if-eqz(p0)) goto L_31;
        prewarmOfferingIdsProvider.invoke();
        new LinkedHashSet();
        Function0.invoke(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_32;
        Iterable.iterator(..).next();
        p0.get(Iterator.next(..));
        if (if-eqz(Map.get(..))) goto L_19;
        new LinkedHashSet(..).add(Map.get(..));
      L_31:
      L_32:
        if (if-eqz(0)) goto L_57;
        0.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_3b;
      L_3b:
        0.iterator();
      L_3f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_57;
        Iterable.iterator(..).next();
        new WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1(onWorkflowLoaded, Iterator.next(..), this, 0);
        BuildersKt.d(scope, 0, 0, new WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1(..), 3);
      L_57:
        return;
    }

    private final PublishedWorkflow decodeWorkflow(String p0, byte[] p1) {
        d.k(p1);
        WorkflowJsonParser.INSTANCE.parsePublishedWorkflow(d.k(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_57;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        new StringBuilder("Parsed workflow '");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append("' (");
        PublishedWorkflow.getSteps();
        PublishedWorkflow.getSteps(..).size();
        new StringBuilder(..).append(Map.size(..));
        new StringBuilder(..).append(" step(s))");
        new StringBuilder(..).toString();
        LogHandler.d(StringBuilder.toString(..), StringBuilder.toString(..));
        return WorkflowJsonParser.parsePublishedWorkflow(..);
      L_57:
        return WorkflowJsonParser.parsePublishedWorkflow(..);
      L_58:
        LogWrapperKt.getCurrentLogHandler();
        db0.j("Failed to parse workflow '", p0, "' body.");
        LogHandler.e("[Purchases] - ERROR", db0.j(..), StringBuilder.toString(..));
        return 0;
    }

    private final boolean isWarmAtOrAbove(int p0) {
        cache.isAtOrAbove(p0);
        if (if-eqz(GenerationGuardedCache.isAtOrAbove(..))) goto L_10;
        WorkflowsConfigProvider.isWarmForCurrentOffering();
        if (if-eqz(WorkflowsConfigProvider.isWarmForCurrentOffering(..))) goto L_10;
        return 1;
      L_10:
        return 0;
    }

    private final Object resolveWorkflowBody(String p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WorkflowsConfigProvider$resolveWorkflowBody$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_37;
        if (if-ne(label, 1)) goto L_31;
        b.b(result);
      L_31:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_37:
        b.b(result);
        L$0 = "call to 'resume' before 'invoke' with coroutine";
        L$1 = L$1;
        label = 1;
        WorkflowsConfigProvider.resolveWorkflowBytes(L$1, new WorkflowsConfigProvider$resolveWorkflowBody$1(..));
        if (if-ne(WorkflowsConfigProvider.resolveWorkflowBytes(..), CoroutineSingletons.d)) goto L_47;
        return CoroutineSingletons.d;
      L_47:
        if (if-nez(WorkflowsConfigProvider.resolveWorkflowBytes(..))) goto L_4c;
        return 0;
      L_4c:
        WorkflowsConfigProvider.decodeWorkflow(L$1, WorkflowsConfigProvider.resolveWorkflowBytes(..));
        return WorkflowsConfigProvider.decodeWorkflow(..);
    }

    private final Object resolveWorkflowBytes(String p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WorkflowsConfigProvider$resolveWorkflowBytes$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_37;
        if (if-ne(label, 1)) goto L_31;
        b.b(result);
      L_31:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_37:
        b.b(result);
        L$0 = "call to 'resume' before 'invoke' with coroutine";
        L$1 = L$1;
        label = 1;
        manager.blobData(RemoteConfigTopic.Workflows, L$1, WorkflowsConfigProvider$resolveWorkflowBytes$2.INSTANCE, new WorkflowsConfigProvider$resolveWorkflowBytes$1(..));
        if (if-ne(RemoteConfigManager.blobData(..), CoroutineSingletons.d)) goto L_4d;
        return CoroutineSingletons.d;
      L_4d:
        if (if-nez(RemoteConfigManager.blobData(..))) goto L_63;
        LogWrapperKt.getCurrentLogHandler();
        db0.j("Workflow '", L$1, "' is unavailable from remote config.");
        LogHandler.e("[Purchases] - ERROR", db0.j(..), 0);
        return 0;
      L_63:
        return "[Purchases] - ERROR";
    }

    public final Object awaitReady(nv0 p0) {
        manager.awaitTopicAndPrefetchBlobsReady(RemoteConfigTopic.Workflows, p0);
        if (if-ne(RemoteConfigManager.awaitTopicAndPrefetchBlobsReady(..), CoroutineSingletons.d)) goto L_d;
        return RemoteConfigManager.awaitTopicAndPrefetchBlobsReady(..);
      L_d:
        return Unit.a;
    }

    public final void close() {
        CoroutineScopeKt.b(scope, 0);
        return;
    }

    public final Object getWorkflow(String p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WorkflowsConfigProvider$getWorkflow$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_3c;
        if (if-ne(label, 1)) goto L_36;
        b.b(result);
      L_36:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_3c:
        b.b(I$0);
        cache.getCached();
        if (if-eqz(GenerationGuardedCache.getCached(..))) goto L_5c;
        GenerationGuardedCache.getCached(..).getWorkflows();
        if (if-eqz(WorkflowsConfigProvider$Cached.getWorkflows(..))) goto L_5c;
        Map.get(L$1);
        if (if-eqz(Map.get(..))) goto L_5c;
        Map.get(..).getValue();
        return y63.getValue(..);
      L_5c:
        manager.getConfigGeneration();
        L$0 = y63.getValue(..);
        L$1 = L$1;
        I$0 = RemoteConfigManager.getConfigGeneration(..);
        label = 1;
        y63.getValue(..).resolveWorkflowBody(L$1, result);
        if (if-ne(WorkflowsConfigProvider.resolveWorkflowBody(..), CoroutineSingletons.d)) goto L_71;
        return CoroutineSingletons.d;
      L_71:
        if (if-nez(WorkflowsConfigProvider.resolveWorkflowBody(..))) goto L_76;
        return 0;
      L_76:
        cache.isCurrent(RemoteConfigManager.getConfigGeneration(..));
        if (if-eqz(GenerationGuardedCache.isCurrent(..))) goto L_7f;
        return WorkflowsConfigProvider.resolveWorkflowBody(..);
      L_7f:
        cache.getCached();
        if (if-eqz(GenerationGuardedCache.getCached(..))) goto L_9e;
        GenerationGuardedCache.getCached(..).getWorkflows();
        if (if-eqz(WorkflowsConfigProvider$Cached.getWorkflows(..))) goto L_9e;
        Map.get(L$1);
        if (if-eqz(Map.get(..))) goto L_9e;
        Map.get(..).getValue();
        return y63.getValue(..);
      L_9e:
        return 0;
    }

    public final boolean isWarmForCurrentOffering() {
        cache.getCached();
        if (if-nez(GenerationGuardedCache.getCached(..))) goto L_c;
        return 0;
      L_c:
        currentOfferingIdProvider.invoke();
        if (if-eqz(Function0.invoke(..))) goto L_21;
        GenerationGuardedCache.getCached(..).getOfferingToWorkflowId();
        Map.get(Function0.invoke(..));
      L_21:
      L_22:
        if (if-eqz(0)) goto L_30;
        GenerationGuardedCache.getCached(..).getWorkflows();
        Map.containsKey(0);
        if (if-eqz(Map.containsKey(..))) goto L_2f;
      L_2f:
        return 0;
      L_30:
        return 1;
    }

    public final Object offeringIdByWorkflowId(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WorkflowsConfigProvider$offeringIdByWorkflowId$1(this, p0);
      L_18:
        if (if-eqz(label)) goto L_2e;
        if (if-ne(label, 1)) goto L_28;
        b.b(result);
      L_28:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_2e:
        b.b(result);
        label = 1;
        manager.topic(RemoteConfigTopic.Workflows, new WorkflowsConfigProvider$offeringIdByWorkflowId$1(..));
        if (if-ne(RemoteConfigManager.topic(..), CoroutineSingletons.d)) goto L_3e;
        return CoroutineSingletons.d;
      L_3e:
        if (if-eqz(RemoteConfigManager.topic(..))) goto L_86;
        new ArrayList();
        RemoteConfigManager.topic(..).entrySet();
        Map.entrySet(..).iterator();
      L_4f:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_82;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).getMetadata();
        WorkflowsConfigProvider$Companion.access$stringOrNull(WorkflowsConfigProvider.Companion, RemoteConfiguration$ConfigItem.getMetadata(..), "offering_identifier");
        if (if-eqz(WorkflowsConfigProvider$Companion.access$stringOrNull(..))) goto L_7b;
        new Pair(Map$Entry.getKey(..), WorkflowsConfigProvider$Companion.access$stringOrNull(..));
      L_7b:
      L_7c:
        if (if-eqz(0)) goto L_4f;
        new ArrayList(..).add(0);
      L_82:
        c.o(new ArrayList(..));
      L_86:
        if (if-nez(c.o(..))) goto L_8d;
        c.c();
        return c.c(..);
      L_8d:
        return c.o(..);
    }

    public void onConfigCommitted(int p0) {
        new WorkflowsConfigProvider$onConfigCommitted$1(this, p0, 0);
        BuildersKt.d(scope, 0, 0, new WorkflowsConfigProvider$onConfigCommitted$1(..), 3);
        return;
    }

    public void onConfigInvalidated(int p0) {
        cache.invalidate(p0);
        return;
    }

    public final void prewarmOfferingAssets() {
        cache.getCached();
        if (if-eqz(GenerationGuardedCache.getCached(..))) goto L_f;
        GenerationGuardedCache.getCached(..).getOfferingToWorkflowId();
      L_f:
      L_10:
        WorkflowsConfigProvider.announceWorkflowsToPrewarm(0);
        return;
    }

    public final Object resolveWorkflow(String p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WorkflowsConfigProvider$resolveWorkflow$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_3c;
        if (if-ne(label, 1)) goto L_36;
        b.b(result);
      L_36:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_3c:
        b.b(I$0);
        manager.isDisabled();
        if (if-eqz(RemoteConfigManager.isDisabled(..))) goto L_4a;
        return WorkflowResolution$Disabled.INSTANCE;
      L_4a:
        cache.getCached();
        if (if-eqz(GenerationGuardedCache.getCached(..))) goto L_69;
        GenerationGuardedCache.getCached(..).getOfferingToWorkflowId();
        Map.get(L$1);
        if (if-eqz(Map.get(..))) goto L_66;
        new WorkflowResolution$Found(Map.get(..));
        return new WorkflowResolution$Found(..);
      L_66:
        return WorkflowResolution$NoWorkflow.INSTANCE;
      L_69:
        manager.getConfigGeneration();
        L$0 = WorkflowResolution$NoWorkflow.INSTANCE;
        L$1 = new WorkflowResolution$Found(..);
        I$0 = RemoteConfigManager.getConfigGeneration(..);
        label = 1;
        manager.topic(RemoteConfigTopic.Workflows, result);
        if (if-ne(RemoteConfigManager.topic(..), CoroutineSingletons.d)) goto L_82;
        return CoroutineSingletons.d;
      L_82:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        if (if-nez(RemoteConfigManager.topic(..))) goto L_a6;
      L_a6:
        new StringBuilder("has ");
        RemoteConfigManager.topic(..).size();
        new StringBuilder(..).append(ConfigTopic.size(..));
        new StringBuilder(..).append(" item(s)");
        new StringBuilder(..).toString();
      L_bd:
        "workflows topic ".concat(StringBuilder.toString(..));
        LogHandler.v(db0.g(..), String.concat(..));
      L_c6:
        if (if-nez(RemoteConfigManager.topic(..))) goto L_12e;
        manager.isDisabled();
        if (if-eqz(RemoteConfigManager.isDisabled(..))) goto L_100;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_fd;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Workflows topic unavailable (remote config disabled) resolving offering '");
        new StringBuilder(..).append(new WorkflowResolution$Found(..));
        new StringBuilder(..).append(39);
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_fd:
        return WorkflowResolution$Disabled.INSTANCE;
      L_100:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo("Workflows topic unavailable (remote config disabled) resolving offering '");
        if (if-gtz(Enum.compareTo(..))) goto L_12b;
        new StringBuilder("[Purchases] - ");
        db0.g("Workflows topic unavailable (remote config disabled) resolving offering '", new StringBuilder(..));
        new StringBuilder("Workflows topic unavailable resolving offering '");
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append(39);
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_12b:
        return WorkflowResolution$Unavailable.INSTANCE;
      L_12e:
        new StringBuilder(..).entrySet();
        new ArrayList();
        ConfigTopic.entrySet(..).iterator();
      L_13d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_166;
        Iterable.iterator(..).next();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).getMetadata();
        WorkflowsConfigProvider$Companion.access$stringOrNull(WorkflowsConfigProvider.Companion, RemoteConfiguration$ConfigItem.getMetadata(..), "offering_identifier");
        Intrinsics.c(WorkflowsConfigProvider$Companion.access$stringOrNull(..), StringBuilder.toString(..));
        if (if-eqz(Intrinsics.c(..))) goto L_13d;
        new ArrayList(..).add(Iterator.next(..));
      L_166:
        new ArrayList(..).size();
        if (if-le(List.size(..), 1)) goto L_1be;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1be;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        g.l("Duplicate offering_identifier '", StringBuilder.toString(..), "' in workflows topic: ");
        ok0.p(new ArrayList(..), 10);
        new ArrayList(ok0.p(..));
        new ArrayList(..).iterator();
      L_19e:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1b4;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        new ArrayList(..).add(Map$Entry.getKey(..));
      L_1b4:
        g.l(..).append(new ArrayList(..));
        g.l(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_1be:
        CollectionsKt.V(new ArrayList(..));
        if (if-eqz(CollectionsKt.V(..))) goto L_1cd;
        CollectionsKt.V(..).getKey();
      L_1cd:
      L_1ce:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_20e;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        if (if-eqz(0)) goto L_205;
        new StringBuilder("Resolved offering '");
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append("' to workflow '");
        new StringBuilder(..).append(0);
        new StringBuilder(..).append(39);
        new StringBuilder(..).toString();
      L_205:
        xp5.i(StringBuilder.toString(..), "No workflow found for offering '", StringBuilder.toString(..));
      L_20b:
        LogHandler.v(db0.g(..), xp5.i(..));
      L_20e:
        cache.isCurrent(db0.g(..));
        if (if-eqz(GenerationGuardedCache.isCurrent(..))) goto L_218;
      L_218:
        cache.getCached();
        if (if-eqz(GenerationGuardedCache.getCached(..))) goto L_22f;
        GenerationGuardedCache.getCached(..).getOfferingToWorkflowId();
        if (if-eqz(WorkflowsConfigProvider$Cached.getOfferingToWorkflowId(..))) goto L_22f;
        Map.get(StringBuilder.toString(..));
      L_22f:
        if (if-eqz(Map.get(..))) goto L_237;
        new WorkflowResolution$Found(Map.get(..));
        return new WorkflowResolution$Found(..);
      L_237:
        return WorkflowResolution$NoWorkflow.INSTANCE;
    }

    public final Object warm(int p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WorkflowsConfigProvider$warm$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_46;
        if (if-eq(label, 1)) goto L_3c;
        if (if-ne(label, 2)) goto L_36;
        b.b(result);
      L_36:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_3c:
        b.b(result);
      L_46:
        b.b(result);
        L$0.isWarmAtOrAbove(I$0);
        if (if-eqz(WorkflowsConfigProvider.isWarmAtOrAbove(..))) goto L_52;
        return Unit.a;
      L_52:
        L$0 = Unit.a;
        I$0 = I$0;
        label = 1;
        manager.committedTopicOrNull(RemoteConfigTopic.Workflows, L$0);
        if (if-ne(RemoteConfigManager.committedTopicOrNull(..), CoroutineSingletons.d)) goto L_63;
      L_63:
        if (if-nez(RemoteConfigManager.committedTopicOrNull(..))) goto L_6a;
        return Unit.a;
      L_6a:
        new LinkedHashMap();
        currentOfferingIdProvider.invoke();
        new ArrayList();
        ConfigTopic.entrySet();
        ConfigTopic.entrySet(..).iterator();
      L_86:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_c1;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).getMetadata();
        WorkflowsConfigProvider$Companion.access$stringOrNull(WorkflowsConfigProvider.Companion, RemoteConfiguration$ConfigItem.getMetadata(..), "offering_identifier");
        if (if-eqz(WorkflowsConfigProvider$Companion.access$stringOrNull(..))) goto L_af;
        new LinkedHashMap(..).put(WorkflowsConfigProvider$Companion.access$stringOrNull(..), Map$Entry.getKey(..));
      L_af:
        Map$Entry.getValue(..).getPrefetch();
        if (if-nez(RemoteConfiguration$ConfigItem.getPrefetch(..))) goto L_bd;
        if (if-eqz(WorkflowsConfigProvider$Companion.access$stringOrNull(..))) goto L_86;
        Object.equals(Function0.invoke(..));
        if (if-eqz(Object.equals(..))) goto L_86;
      L_bd:
        new ArrayList(..).add(Map$Entry.getKey(..));
      L_c1:
        new WorkflowsConfigProvider$warm$workflows$1(new ArrayList(..), Unit.a, 0);
        L$0 = Unit.a;
        L$1 = new LinkedHashMap(..);
        I$0 = I$0;
        label = 2;
        CoroutineScopeKt.c(new WorkflowsConfigProvider$warm$workflows$1(..), L$0);
        if (if-ne(CoroutineScopeKt.c(..), CoroutineSingletons.d)) goto L_d5;
      L_d4:
        return CoroutineSingletons.d;
      L_d5:
      L_d8:
        new ArrayList();
        CoroutineScopeKt.c(..).iterator();
      L_e3:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_111;
        Iterable.iterator(..).next();
        if (if-eqz(e)) goto L_10a;
        new WorkflowsConfigProvider$warm$workflows$2$1$1(Unit.a, d, e);
        a.a(LazyThreadSafetyMode.d, new WorkflowsConfigProvider$warm$workflows$2$1$1(..));
        new Pair(d, a.a(..));
      L_10a:
      L_10b:
        if (if-eqz(0)) goto L_e3;
        new ArrayList(..).add(0);
      L_111:
        c.o(new ArrayList(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_158;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Warmed workflows cache: ");
        c.o(..).size();
        new StringBuilder(..).append(Map.size(..));
        new StringBuilder(..).append(" eligible workflow(s), ");
        new LinkedHashMap(..).size();
        new StringBuilder(..).append(AbstractMap.size(..));
        new StringBuilder(..).append(" offering mapping(s).");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_158:
        new WorkflowsConfigProvider$Cached(c.o(..), new LinkedHashMap(..));
        cache.store(I$0, new WorkflowsConfigProvider$Cached(..));
        Unit.a.announceWorkflowsToPrewarm(new LinkedHashMap(..));
        return Unit.a;
    }

    public final Object warm(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WorkflowsConfigProvider$warm$4(this, p0);
      L_18:
        if (if-eqz(label)) goto L_39;
        if (if-eq(label, 1)) goto L_31;
        if (if-ne(label, 2)) goto L_2b;
        b.b(result);
      L_2b:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_31:
        b.b(result);
      L_39:
        b.b(result);
        L$0 = L$0;
        label = 1;
        L$0.awaitReady(new WorkflowsConfigProvider$warm$4(..));
        if (if-ne(WorkflowsConfigProvider.awaitReady(..), CoroutineSingletons.d)) goto L_47;
      L_47:
        manager.getConfigGeneration();
        L$0 = 0;
        label = 2;
        L$0.warm(RemoteConfigManager.getConfigGeneration(..), new WorkflowsConfigProvider$warm$4(..));
        if (if-ne(WorkflowsConfigProvider.warm(..), CoroutineSingletons.d)) goto L_58;
      L_57:
        return CoroutineSingletons.d;
      L_58:
        return Unit.a;
    }

    public final void warmAsync(int p0) {
        new WorkflowsConfigProvider$warmAsync$1(this, p0, 0);
        BuildersKt.d(scope, 0, 0, new WorkflowsConfigProvider$warmAsync$1(..), 3);
        return;
    }

    public final Object workflowIdForOfferingId(String p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WorkflowsConfigProvider$workflowIdForOfferingId$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_2e;
        if (if-ne(label, 1)) goto L_28;
        b.b(result);
      L_28:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_2e:
        b.b(result);
        label = 1;
        WorkflowsConfigProvider.resolveWorkflow(p0, new WorkflowsConfigProvider$workflowIdForOfferingId$1(..));
        if (if-ne(WorkflowsConfigProvider.resolveWorkflow(..), CoroutineSingletons.d)) goto L_3a;
        return CoroutineSingletons.d;
      L_3a:
        if (if-eqz("call to 'resume' before 'invoke' with coroutine")) goto L_41;
      L_41:
      L_42:
        if (if-eqz(0)) goto L_49;
        0.getWorkflowId();
        return WorkflowResolution$Found.getWorkflowId(..);
      L_49:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.PublishedWorkflow$$serializer
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class PublishedWorkflow$$serializer {
    public static final PublishedWorkflow$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PublishedWorkflow$$serializer();
        INSTANCE = new PublishedWorkflow$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.workflows.PublishedWorkflow", new PublishedWorkflow$$serializer(..), 8);
        PluginGeneratedSerialDescriptor.j("id", 0);
        PluginGeneratedSerialDescriptor.j("display_name", 0);
        PluginGeneratedSerialDescriptor.j("initial_step_id", 0);
        PluginGeneratedSerialDescriptor.j("steps", 0);
        PluginGeneratedSerialDescriptor.j("screens", 0);
        PluginGeneratedSerialDescriptor.j("metadata", 1);
        PluginGeneratedSerialDescriptor.j("hash", 1);
        PluginGeneratedSerialDescriptor.j("single_step_fallback_id", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PublishedWorkflow$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        PublishedWorkflow.access$get$childSerializers$cp();
        np3.H(bw5.a);
        np3.H(bw5.a);
        return 8;
    }

    public PublishedWorkflow deserialize(Decoder p0) {
        p0.getClass();
        PublishedWorkflow$$serializer.getDescriptor();
        p0.a(PublishedWorkflow$$serializer.getDescriptor(..));
        PublishedWorkflow.access$get$childSerializers$cp();
      L_1d:
        if (if-eqz(1)) goto L_8a;
        Decoder.a(..).u(PublishedWorkflow$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(PublishedWorkflow$$serializer.getDescriptor(..), 7, bw5.a, 0);
      L_36:
        Decoder.a(..).a0(PublishedWorkflow$$serializer.getDescriptor(..), 6, bw5.a, 0);
        Decoder.a(..).c0(PublishedWorkflow$$serializer.getDescriptor(..), 5, JsonObjectToMapSerializer.INSTANCE, 0);
        Decoder.a(..).c0(PublishedWorkflow$$serializer.getDescriptor(..), 4, 5, 0);
        Decoder.a(..).c0(PublishedWorkflow$$serializer.getDescriptor(..), 3, 5, 0);
        Decoder.a(..).r(PublishedWorkflow$$serializer.getDescriptor(..), 2);
        Decoder.a(..).r(PublishedWorkflow$$serializer.getDescriptor(..), 1);
        Decoder.a(..).r(PublishedWorkflow$$serializer.getDescriptor(..), 0);
      L_8a:
        Decoder.a(..).b(PublishedWorkflow$$serializer.getDescriptor(..));
        new PublishedWorkflow(0, kp0.r(..), kp0.r(..), kp0.r(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), 0);
        return new PublishedWorkflow(..);
    }

    public Object deserialize(Decoder p0) {
        PublishedWorkflow$$serializer.deserialize(p0);
        return PublishedWorkflow$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PublishedWorkflow$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PublishedWorkflow p1) {
        p0.getClass();
        p1.getClass();
        PublishedWorkflow$$serializer.getDescriptor();
        p0.a(PublishedWorkflow$$serializer.getDescriptor(..));
        PublishedWorkflow.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PublishedWorkflow$$serializer.getDescriptor(..));
        Encoder.a(..).b(PublishedWorkflow$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PublishedWorkflow$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.PublishedWorkflow$Companion
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class PublishedWorkflow$Companion {
    private PublishedWorkflow$Companion() {
        new Object();
        return;
    }

    public PublishedWorkflow$Companion(DefaultConstructorMarker p0) {
        new PublishedWorkflow$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PublishedWorkflow$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowAssetPrewarmer$loadUiConfig$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowAssetPrewarmer$loadUiConfig$1 extends ContinuationImpl {
    int label;
    Object result;
    final WorkflowAssetPrewarmer this$0;

    public WorkflowAssetPrewarmer$loadUiConfig$1(WorkflowAssetPrewarmer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        WorkflowAssetPrewarmer.access$loadUiConfig(this$0, this);
        return WorkflowAssetPrewarmer.access$loadUiConfig(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowAssetPrewarmer$onWorkflowLoaded$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowAssetPrewarmer$onWorkflowLoaded$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final WorkflowAssetPrewarmer this$0;

    public WorkflowAssetPrewarmer$onWorkflowLoaded$1(WorkflowAssetPrewarmer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.onWorkflowLoaded(0, 0, this);
        return WorkflowAssetPrewarmer.onWorkflowLoaded(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowManager$awaitBestEffort$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowManager$awaitBestEffort$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final WorkflowManager this$0;

    public WorkflowManager$awaitBestEffort$1(WorkflowManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        WorkflowManager.access$awaitBestEffort(this$0, 0, 0, this);
        return WorkflowManager.access$awaitBestEffort(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowManager$getWorkflow$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowManager$getWorkflow$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final WorkflowManager this$0;

    public WorkflowManager$getWorkflow$1(WorkflowManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.getWorkflow(0, this);
        return WorkflowManager.getWorkflow(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowManager$getWorkflowBody$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowManager$getWorkflowBody$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final WorkflowManager this$0;

    public WorkflowManager$getWorkflowBody$1(WorkflowManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.getWorkflowBody(0, this);
        return WorkflowManager.getWorkflowBody(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowManager$loadUiConfig$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowManager$loadUiConfig$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final WorkflowManager this$0;

    public WorkflowManager$loadUiConfig$1(WorkflowManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        WorkflowManager.access$loadUiConfig(this$0, 0, this);
        return WorkflowManager.access$loadUiConfig(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowManager$onPaywallConfigReady$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowManager$onPaywallConfigReady$1 extends SuspendLambda {
    final Function0 $onComplete;
    final Deferred $readiness;
    int label;

    public WorkflowManager$onPaywallConfigReady$1(Deferred p0, Function0 p1, nv0 p2) {
        $readiness = p0;
        $onComplete = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new WorkflowManager$onPaywallConfigReady$1($readiness, $onComplete, p1);
        return new WorkflowManager$onPaywallConfigReady$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        WorkflowManager$onPaywallConfigReady$1.invoke(p0, p1);
        return WorkflowManager$onPaywallConfigReady$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        WorkflowManager$onPaywallConfigReady$1.create(p0, p1);
        WorkflowManager$onPaywallConfigReady$1.invokeSuspend(Unit.a);
        return WorkflowManager$onPaywallConfigReady$1.invokeSuspend(..);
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
        $readiness.q0(0);
        if (if-ne(Deferred.q0(..), CoroutineSingletons.d)) goto L_22;
        return CoroutineSingletons.d;
      L_22:
        $onComplete.invoke();
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowManager$onPaywallConfigReady$readiness$1$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowManager$onPaywallConfigReady$readiness$1$1 extends SuspendLambda {
    int label;
    final WorkflowManager this$0;

    public WorkflowManager$onPaywallConfigReady$readiness$1$1(WorkflowManager p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new WorkflowManager$onPaywallConfigReady$readiness$1$1(this$0, p1);
        return new WorkflowManager$onPaywallConfigReady$readiness$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        WorkflowManager$onPaywallConfigReady$readiness$1$1.invoke(p0, p1);
        return WorkflowManager$onPaywallConfigReady$readiness$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        WorkflowManager$onPaywallConfigReady$readiness$1$1.create(p0, p1);
        WorkflowManager$onPaywallConfigReady$readiness$1$1.invokeSuspend(Unit.a);
        return WorkflowManager$onPaywallConfigReady$readiness$1$1.invokeSuspend(..);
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
        new WorkflowManager$onPaywallConfigReady$readiness$1$1$1(this$0, 0);
        label = 1;
        WorkflowManager.access$awaitBestEffort(this$0, "ui_config", new WorkflowManager$onPaywallConfigReady$readiness$1$1$1(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(WorkflowManager.access$awaitBestEffort(..), CoroutineSingletons.d)) goto L_30;
      L_30:
        new WorkflowManager$onPaywallConfigReady$readiness$1$1$2(this$0, 0);
        label = 2;
        WorkflowManager.access$awaitBestEffort(this$0, "workflows", new WorkflowManager$onPaywallConfigReady$readiness$1$1$2(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(WorkflowManager.access$awaitBestEffort(..), CoroutineSingletons.d)) goto L_42;
      L_41:
        return CoroutineSingletons.d;
      L_42:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowManager$onPaywallConfigReady$readiness$1$1$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowManager$onPaywallConfigReady$readiness$1$1$1 extends SuspendLambda {
    int label;
    final WorkflowManager this$0;

    public WorkflowManager$onPaywallConfigReady$readiness$1$1$1(WorkflowManager p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(1, p1);
        return;
    }

    public final nv0 create(nv0 p0) {
        new WorkflowManager$onPaywallConfigReady$readiness$1$1$1(this$0, p0);
        return new WorkflowManager$onPaywallConfigReady$readiness$1$1$1(..);
    }

    public Object invoke(Object p0) {
        WorkflowManager$onPaywallConfigReady$readiness$1$1$1.invoke(p0);
        return WorkflowManager$onPaywallConfigReady$readiness$1$1$1.invoke(..);
    }

    public final Object invoke(nv0 p0) {
        WorkflowManager$onPaywallConfigReady$readiness$1$1$1.create(p0);
        WorkflowManager$onPaywallConfigReady$readiness$1$1$1.invokeSuspend(Unit.a);
        return WorkflowManager$onPaywallConfigReady$readiness$1$1$1.invokeSuspend(..);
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
        WorkflowManager.access$readyUiConfig(this$0, 0);
        if (if-ne(WorkflowManager.access$readyUiConfig(..), CoroutineSingletons.d)) goto L_22;
        return CoroutineSingletons.d;
      L_22:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowManager$onPaywallConfigReady$readiness$1$1$2
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowManager$onPaywallConfigReady$readiness$1$1$2 extends SuspendLambda {
    int label;
    final WorkflowManager this$0;

    public WorkflowManager$onPaywallConfigReady$readiness$1$1$2(WorkflowManager p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(1, p1);
        return;
    }

    public final nv0 create(nv0 p0) {
        new WorkflowManager$onPaywallConfigReady$readiness$1$1$2(this$0, p0);
        return new WorkflowManager$onPaywallConfigReady$readiness$1$1$2(..);
    }

    public Object invoke(Object p0) {
        WorkflowManager$onPaywallConfigReady$readiness$1$1$2.invoke(p0);
        return WorkflowManager$onPaywallConfigReady$readiness$1$1$2.invoke(..);
    }

    public final Object invoke(nv0 p0) {
        WorkflowManager$onPaywallConfigReady$readiness$1$1$2.create(p0);
        WorkflowManager$onPaywallConfigReady$readiness$1$1$2.invokeSuspend(Unit.a);
        return WorkflowManager$onPaywallConfigReady$readiness$1$1$2.invokeSuspend(..);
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
        WorkflowManager.access$getWorkflowsConfigProvider$p(this$0);
        label = 1;
        WorkflowsConfigProvider.warm(0);
        if (if-ne(WorkflowsConfigProvider.warm(..), CoroutineSingletons.d)) goto L_26;
        return CoroutineSingletons.d;
      L_26:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowManager$onPaywallConfigReady$readiness$1$2$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowManager$onPaywallConfigReady$readiness$1$2$1 extends Lambda {
    final Deferred $deferred;
    final WorkflowManager this$0;

    public WorkflowManager$onPaywallConfigReady$readiness$1$2$1(WorkflowManager p0, Deferred p1) {
        this$0 = p0;
        $deferred = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        WorkflowManager$onPaywallConfigReady$readiness$1$2$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Throwable p0) {
        WorkflowManager.access$getReadinessLock$p(this$0);
        WorkflowManager.access$getInFlightReadiness$p(this$0);
        if (if-ne(WorkflowManager.access$getInFlightReadiness$p(..), $deferred)) goto L_18;
        WorkflowManager.access$setInFlightReadiness$p(this$0, 0);
      L_18:
        return;
      L_1a:
        throw 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowManager$prewarmWorkflowAssets$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowManager$prewarmWorkflowAssets$1 extends SuspendLambda {
    final UiConfig $uiConfig;
    final PublishedWorkflow $workflow;
    private Object L$0;
    int label;
    final WorkflowManager this$0;

    public WorkflowManager$prewarmWorkflowAssets$1(WorkflowManager p0, PublishedWorkflow p1, UiConfig p2, nv0 p3) {
        this$0 = p0;
        $workflow = p1;
        $uiConfig = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new WorkflowManager$prewarmWorkflowAssets$1(this$0, $workflow, $uiConfig, p1);
        L$0 = p0;
        return new WorkflowManager$prewarmWorkflowAssets$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        WorkflowManager$prewarmWorkflowAssets$1.invoke(p0, p1);
        return WorkflowManager$prewarmWorkflowAssets$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        WorkflowManager$prewarmWorkflowAssets$1.create(p0, p1);
        WorkflowManager$prewarmWorkflowAssets$1.invokeSuspend(Unit.a);
        return WorkflowManager$prewarmWorkflowAssets$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_3a;
        b.b(p0);
        WorkflowManager.access$getWorkflowAssetPrewarmer$p(this$0);
        WorkflowAssetPrewarmer.preDownloadWorkflowAssets($workflow, $uiConfig);
        b.a(Unit.a);
      L_26:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_37;
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Failed to pre-download workflow assets", Result.b(..));
      L_37:
        return Unit.a;
      L_3a:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowManager$readyUiConfig$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowManager$readyUiConfig$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final WorkflowManager this$0;

    public WorkflowManager$readyUiConfig$1(WorkflowManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        WorkflowManager.access$readyUiConfig(this$0, this);
        return WorkflowManager.access$readyUiConfig(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowResolution$Disabled
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowResolution$Disabled extends WorkflowResolution {
    public static final WorkflowResolution$Disabled INSTANCE;

    static <clinit>() {
        new WorkflowResolution$Disabled();
        INSTANCE = new WorkflowResolution$Disabled(..);
        return;
    }

    private WorkflowResolution$Disabled() {
        new WorkflowResolution(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowResolution$Found
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowResolution$Found extends WorkflowResolution {
    private final String workflowId;

    public WorkflowResolution$Found(String p0) {
        p0.getClass();
        new WorkflowResolution(0);
        workflowId = p0;
        return;
    }

    public static WorkflowResolution$Found copy$default(WorkflowResolution$Found p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(workflowId);
        return WorkflowResolution$Found.copy(..);
    }

    public final String component1() {
        return workflowId;
    }

    public final WorkflowResolution$Found copy(String p0) {
        p0.getClass();
        new WorkflowResolution$Found(p0);
        return new WorkflowResolution$Found(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(workflowId, workflowId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getWorkflowId() {
        return workflowId;
    }

    public int hashCode() {
        workflowId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Found(workflowId=");
        sx2.r(new StringBuilder(..), workflowId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowResolution$NoWorkflow
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowResolution$NoWorkflow extends WorkflowResolution {
    public static final WorkflowResolution$NoWorkflow INSTANCE;

    static <clinit>() {
        new WorkflowResolution$NoWorkflow();
        INSTANCE = new WorkflowResolution$NoWorkflow(..);
        return;
    }

    private WorkflowResolution$NoWorkflow() {
        new WorkflowResolution(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowResolution$Unavailable
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowResolution$Unavailable extends WorkflowResolution {
    public static final WorkflowResolution$Unavailable INSTANCE;

    static <clinit>() {
        new WorkflowResolution$Unavailable();
        INSTANCE = new WorkflowResolution$Unavailable(..);
        return;
    }

    private WorkflowResolution$Unavailable() {
        new WorkflowResolution(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowScreen$$serializer
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowScreen$$serializer {
    public static final WorkflowScreen$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new WorkflowScreen$$serializer();
        INSTANCE = new WorkflowScreen$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.workflows.WorkflowScreen", new WorkflowScreen$$serializer(..), 14);
        PluginGeneratedSerialDescriptor.j("name", 1);
        PluginGeneratedSerialDescriptor.j("template_name", 0);
        PluginGeneratedSerialDescriptor.j("revision", 1);
        PluginGeneratedSerialDescriptor.j("asset_base_url", 0);
        PluginGeneratedSerialDescriptor.j("components_config", 0);
        PluginGeneratedSerialDescriptor.j("components_localizations", 0);
        PluginGeneratedSerialDescriptor.j("default_locale", 0);
        PluginGeneratedSerialDescriptor.j("config", 1);
        PluginGeneratedSerialDescriptor.j("offering_identifier", 1);
        PluginGeneratedSerialDescriptor.j("zero_decimal_place_countries", 1);
        PluginGeneratedSerialDescriptor.j("exit_offers", 1);
        PluginGeneratedSerialDescriptor.j("play_store_product_change_mode", 1);
        PluginGeneratedSerialDescriptor.j("automatically_scale_font_size", 1);
        PluginGeneratedSerialDescriptor.j("state_declarations", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private WorkflowScreen$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        WorkflowScreen.access$get$childSerializers$cp();
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(ExitOffers$$serializer.INSTANCE);
        np3.H(ProductChangeConfigSerializer.INSTANCE);
        np3.H(StateDeclarationMapSerializer.INSTANCE);
        return 14;
    }

    public WorkflowScreen deserialize(Decoder p0) {
        p0.getClass();
        WorkflowScreen$$serializer.getDescriptor();
        p0.a(WorkflowScreen$$serializer.getDescriptor(..));
        WorkflowScreen.access$get$childSerializers$cp();
      L_26:
        if (if-eqz(1)) goto L_140;
        Decoder.a(..).u(WorkflowScreen$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(WorkflowScreen$$serializer.getDescriptor(..), 13, StateDeclarationMapSerializer.INSTANCE, 0);
      L_44:
        Decoder.a(..).W(WorkflowScreen$$serializer.getDescriptor(..), 12);
      L_55:
        Decoder.a(..).a0(WorkflowScreen$$serializer.getDescriptor(..), 11, ProductChangeConfigSerializer.INSTANCE, 0);
        Decoder.a(..).a0(WorkflowScreen$$serializer.getDescriptor(..), 10, ExitOffers$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(WorkflowScreen$$serializer.getDescriptor(..), 9, GoogleListSerializer.INSTANCE, 0);
        Decoder.a(..).a0(WorkflowScreen$$serializer.getDescriptor(..), 8, bw5.a, 0);
        Decoder.a(..).c0(WorkflowScreen$$serializer.getDescriptor(..), 7, mw2.a, 0);
        if (if-eqz(0)) goto L_be;
        LocaleId.box-impl(0);
      L_be:
      L_c0:
        Decoder.a(..).c0(WorkflowScreen$$serializer.getDescriptor(..), 6, LocaleId$$serializer.INSTANCE, 0);
        if (if-eqz(kp0.c0(..))) goto L_cf;
        kp0.c0(..).unbox-impl();
      L_cf:
      L_d1:
        Decoder.a(..).c0(WorkflowScreen$$serializer.getDescriptor(..), 5, 0, 0);
        Decoder.a(..).c0(WorkflowScreen$$serializer.getDescriptor(..), 4, ComponentsConfig$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(WorkflowScreen$$serializer.getDescriptor(..), 3, URLSerializer.INSTANCE, 0);
        Decoder.a(..).n(WorkflowScreen$$serializer.getDescriptor(..), 2);
        Decoder.a(..).r(WorkflowScreen$$serializer.getDescriptor(..), 1);
        Decoder.a(..).a0(WorkflowScreen$$serializer.getDescriptor(..), 0, bw5.a, 0);
      L_140:
        Decoder.a(..).b(WorkflowScreen$$serializer.getDescriptor(..));
        new WorkflowScreen(0, kp0.a0(..), kp0.r(..), kp0.n(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), 0, kp0.c0(..), kp0.a0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.W(..), kp0.a0(..));
        return new WorkflowScreen(..);
    }

    public Object deserialize(Decoder p0) {
        WorkflowScreen$$serializer.deserialize(p0);
        return WorkflowScreen$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return WorkflowScreen$$serializer.descriptor;
    }

    public void serialize(Encoder p0, WorkflowScreen p1) {
        p0.getClass();
        p1.getClass();
        WorkflowScreen$$serializer.getDescriptor();
        p0.a(WorkflowScreen$$serializer.getDescriptor(..));
        WorkflowScreen.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), WorkflowScreen$$serializer.getDescriptor(..));
        Encoder.a(..).b(WorkflowScreen$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        WorkflowScreen$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowScreen$Companion
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowScreen$Companion {
    private WorkflowScreen$Companion() {
        new Object();
        return;
    }

    public WorkflowScreen$Companion(DefaultConstructorMarker p0) {
        new WorkflowScreen$Companion();
        return;
    }

    public final KSerializer serializer() {
        return WorkflowScreen$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowStep$$serializer
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowStep$$serializer {
    public static final WorkflowStep$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new WorkflowStep$$serializer();
        INSTANCE = new WorkflowStep$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.workflows.WorkflowStep", new WorkflowStep$$serializer(..), 8);
        PluginGeneratedSerialDescriptor.j("id", 0);
        PluginGeneratedSerialDescriptor.j("type", 0);
        PluginGeneratedSerialDescriptor.j("screen_id", 1);
        PluginGeneratedSerialDescriptor.j("param_values", 1);
        PluginGeneratedSerialDescriptor.j("triggers", 1);
        PluginGeneratedSerialDescriptor.j("outputs", 1);
        PluginGeneratedSerialDescriptor.j("trigger_actions", 1);
        PluginGeneratedSerialDescriptor.j("metadata", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private WorkflowStep$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        WorkflowStep.access$get$childSerializers$cp();
        np3.H(bw5.a);
        np3.H(xv2.a);
        return 8;
    }

    public WorkflowStep deserialize(Decoder p0) {
        p0.getClass();
        WorkflowStep$$serializer.getDescriptor();
        p0.a(WorkflowStep$$serializer.getDescriptor(..));
        WorkflowStep.access$get$childSerializers$cp();
      L_1d:
        if (if-eqz(1)) goto L_93;
        Decoder.a(..).u(WorkflowStep$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(WorkflowStep$$serializer.getDescriptor(..), 7, xv2.a, 0);
      L_36:
        Decoder.a(..).c0(WorkflowStep$$serializer.getDescriptor(..), 6, 0, 0);
        Decoder.a(..).c0(WorkflowStep$$serializer.getDescriptor(..), 5, 0, 0);
        Decoder.a(..).c0(WorkflowStep$$serializer.getDescriptor(..), 4, 0, 0);
        Decoder.a(..).c0(WorkflowStep$$serializer.getDescriptor(..), 3, 0, 0);
        Decoder.a(..).a0(WorkflowStep$$serializer.getDescriptor(..), 2, bw5.a, 0);
        Decoder.a(..).r(WorkflowStep$$serializer.getDescriptor(..), 1);
        Decoder.a(..).r(WorkflowStep$$serializer.getDescriptor(..), 0);
      L_93:
        Decoder.a(..).b(WorkflowStep$$serializer.getDescriptor(..));
        new WorkflowStep(0, kp0.r(..), kp0.r(..), kp0.a0(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), 0);
        return new WorkflowStep(..);
    }

    public Object deserialize(Decoder p0) {
        WorkflowStep$$serializer.deserialize(p0);
        return WorkflowStep$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return WorkflowStep$$serializer.descriptor;
    }

    public void serialize(Encoder p0, WorkflowStep p1) {
        p0.getClass();
        p1.getClass();
        WorkflowStep$$serializer.getDescriptor();
        p0.a(WorkflowStep$$serializer.getDescriptor(..));
        WorkflowStep.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), WorkflowStep$$serializer.getDescriptor(..));
        Encoder.a(..).b(WorkflowStep$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        WorkflowStep$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowStep$Companion
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowStep$Companion {
    private WorkflowStep$Companion() {
        new Object();
        return;
    }

    public WorkflowStep$Companion(DefaultConstructorMarker p0) {
        new WorkflowStep$Companion();
        return;
    }

    public final KSerializer serializer() {
        return WorkflowStep$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowTrigger$$serializer
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowTrigger$$serializer {
    public static final WorkflowTrigger$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new WorkflowTrigger$$serializer();
        INSTANCE = new WorkflowTrigger$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.workflows.WorkflowTrigger", new WorkflowTrigger$$serializer(..), 4);
        PluginGeneratedSerialDescriptor.j("name", 0);
        PluginGeneratedSerialDescriptor.j("type", 0);
        PluginGeneratedSerialDescriptor.j("action_id", 0);
        PluginGeneratedSerialDescriptor.j("component_id", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private WorkflowTrigger$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 4;
    }

    public WorkflowTrigger deserialize(Decoder p0) {
        p0.getClass();
        WorkflowTrigger$$serializer.getDescriptor();
        p0.a(WorkflowTrigger$$serializer.getDescriptor(..));
      L_14:
        if (if-eqz(1)) goto L_4e;
        Decoder.a(..).u(WorkflowTrigger$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_4c;
        if (if-eqz(kp0.u(..))) goto L_45;
        if (if-eq(kp0.u(..), 1)) goto L_39;
        if (if-eq(kp0.u(..), 2)) goto L_32;
        if (if-ne(kp0.u(..), 3)) goto L_2e;
        Decoder.a(..).r(WorkflowTrigger$$serializer.getDescriptor(..), 3);
      L_2e:
        l61.f(kp0.u(..));
        return 0;
      L_32:
        Decoder.a(..).r(WorkflowTrigger$$serializer.getDescriptor(..), 2);
      L_39:
        Decoder.a(..).c0(WorkflowTrigger$$serializer.getDescriptor(..), 1, WorkflowTriggerTypeDeserializer.INSTANCE, 0);
      L_45:
        Decoder.a(..).r(WorkflowTrigger$$serializer.getDescriptor(..), 0);
      L_4c:
      L_4e:
        Decoder.a(..).b(WorkflowTrigger$$serializer.getDescriptor(..));
        new WorkflowTrigger(0, kp0.r(..), kp0.c0(..), kp0.r(..), kp0.r(..), 0);
        return new WorkflowTrigger(..);
    }

    public Object deserialize(Decoder p0) {
        WorkflowTrigger$$serializer.deserialize(p0);
        return WorkflowTrigger$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return WorkflowTrigger$$serializer.descriptor;
    }

    public void serialize(Encoder p0, WorkflowTrigger p1) {
        p0.getClass();
        p1.getClass();
        WorkflowTrigger$$serializer.getDescriptor();
        p0.a(WorkflowTrigger$$serializer.getDescriptor(..));
        WorkflowTrigger.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), WorkflowTrigger$$serializer.getDescriptor(..));
        Encoder.a(..).b(WorkflowTrigger$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        WorkflowTrigger$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowTrigger$Companion
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowTrigger$Companion {
    private WorkflowTrigger$Companion() {
        new Object();
        return;
    }

    public WorkflowTrigger$Companion(DefaultConstructorMarker p0) {
        new WorkflowTrigger$Companion();
        return;
    }

    public final KSerializer serializer() {
        return WorkflowTrigger$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowTriggerAction$Companion
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowTriggerAction$Companion {
    private WorkflowTriggerAction$Companion() {
        new Object();
        return;
    }

    public WorkflowTriggerAction$Companion(DefaultConstructorMarker p0) {
        new WorkflowTriggerAction$Companion();
        return;
    }

    public final KSerializer serializer() {
        return WorkflowTriggerActionSerializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowTriggerAction$Step
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowTriggerAction$Step extends WorkflowTriggerAction {
    public static final WorkflowTriggerAction$Step$Companion Companion;
    private final String stepId;

    static <clinit>() {
        new WorkflowTriggerAction$Step$Companion(0);
        Companion = new WorkflowTriggerAction$Step$Companion(..);
        return;
    }

    public WorkflowTriggerAction$Step(int p0, String p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_c;
        new WorkflowTriggerAction(0);
        stepId = p1;
        return;
      L_c:
        WorkflowTriggerAction$Step$$serializer.getDescriptor();
        de4.H(p0, 1, WorkflowTriggerAction$Step$$serializer.getDescriptor(..));
        throw 0;
    }

    public WorkflowTriggerAction$Step(String p0) {
        p0.getClass();
        new WorkflowTriggerAction(0);
        stepId = p0;
        return;
    }

    public static WorkflowTriggerAction$Step copy$default(WorkflowTriggerAction$Step p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(stepId);
        return WorkflowTriggerAction$Step.copy(..);
    }

    public static void getStepId$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(WorkflowTriggerAction$Step p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, stepId);
        return;
    }

    public final String component1() {
        return stepId;
    }

    public final WorkflowTriggerAction$Step copy(String p0) {
        p0.getClass();
        new WorkflowTriggerAction$Step(p0);
        return new WorkflowTriggerAction$Step(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(stepId, stepId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getStepId() {
        return stepId;
    }

    public int hashCode() {
        stepId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Step(stepId=");
        sx2.r(new StringBuilder(..), stepId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowTriggerAction$Step$$serializer
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowTriggerAction$Step$$serializer {
    public static final WorkflowTriggerAction$Step$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new WorkflowTriggerAction$Step$$serializer();
        INSTANCE = new WorkflowTriggerAction$Step$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.workflows.WorkflowTriggerAction.Step", new WorkflowTriggerAction$Step$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("step_id", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private WorkflowTriggerAction$Step$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public WorkflowTriggerAction$Step deserialize(Decoder p0) {
        p0.getClass();
        WorkflowTriggerAction$Step$$serializer.getDescriptor();
        p0.a(WorkflowTriggerAction$Step$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_28;
        Decoder.a(..).u(WorkflowTriggerAction$Step$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_26;
        if (if-nez(kp0.u(..))) goto L_22;
        Decoder.a(..).r(WorkflowTriggerAction$Step$$serializer.getDescriptor(..), 0);
      L_22:
        l61.f(kp0.u(..));
        return 0;
      L_26:
      L_28:
        Decoder.a(..).b(WorkflowTriggerAction$Step$$serializer.getDescriptor(..));
        new WorkflowTriggerAction$Step(1, kp0.r(..), 0);
        return new WorkflowTriggerAction$Step(..);
    }

    public Object deserialize(Decoder p0) {
        WorkflowTriggerAction$Step$$serializer.deserialize(p0);
        return WorkflowTriggerAction$Step$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return WorkflowTriggerAction$Step$$serializer.descriptor;
    }

    public void serialize(Encoder p0, WorkflowTriggerAction$Step p1) {
        p0.getClass();
        p1.getClass();
        WorkflowTriggerAction$Step$$serializer.getDescriptor();
        p0.a(WorkflowTriggerAction$Step$$serializer.getDescriptor(..));
        WorkflowTriggerAction$Step.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), WorkflowTriggerAction$Step$$serializer.getDescriptor(..));
        Encoder.a(..).b(WorkflowTriggerAction$Step$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        WorkflowTriggerAction$Step$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowTriggerAction$Step$Companion
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowTriggerAction$Step$Companion {
    private WorkflowTriggerAction$Step$Companion() {
        new Object();
        return;
    }

    public WorkflowTriggerAction$Step$Companion(DefaultConstructorMarker p0) {
        new WorkflowTriggerAction$Step$Companion();
        return;
    }

    public final KSerializer serializer() {
        return WorkflowTriggerAction$Step$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowTriggerAction$Unknown
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowTriggerAction$Unknown extends WorkflowTriggerAction {
    private static final y63 $cachedSerializer$delegate;
    public static final WorkflowTriggerAction$Unknown INSTANCE;

    static <clinit>() {
        new WorkflowTriggerAction$Unknown();
        INSTANCE = new WorkflowTriggerAction$Unknown(..);
        a.a(LazyThreadSafetyMode.e, WorkflowTriggerAction$Unknown$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private WorkflowTriggerAction$Unknown() {
        new WorkflowTriggerAction(0);
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        WorkflowTriggerAction$Unknown.get$cachedSerializer();
        return WorkflowTriggerAction$Unknown.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowTriggerAction$Unknown$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowTriggerAction$Unknown$1 extends Lambda {
    public static final WorkflowTriggerAction$Unknown$1 INSTANCE;

    static <clinit>() {
        new WorkflowTriggerAction$Unknown$1();
        INSTANCE = new WorkflowTriggerAction$Unknown$1(..);
        return;
    }

    public WorkflowTriggerAction$Unknown$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        WorkflowTriggerAction$Unknown$1.invoke();
        return WorkflowTriggerAction$Unknown$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.common.workflows.WorkflowTriggerAction.Unknown", WorkflowTriggerAction$Unknown.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowTriggerActionSerializer$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowTriggerActionSerializer$1 extends Lambda {
    public static final WorkflowTriggerActionSerializer$1 INSTANCE;

    static <clinit>() {
        new WorkflowTriggerActionSerializer$1();
        INSTANCE = new WorkflowTriggerActionSerializer$1(..);
        return;
    }

    public WorkflowTriggerActionSerializer$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        WorkflowTriggerActionSerializer$1.invoke();
        return WorkflowTriggerActionSerializer$1.invoke(..);
    }

    public final KSerializer invoke() {
        WorkflowTriggerAction$Step.Companion.serializer();
        return WorkflowTriggerAction$Step$Companion.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowTriggerActionSerializer$2
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowTriggerActionSerializer$2 extends Lambda {
    public static final WorkflowTriggerActionSerializer$2 INSTANCE;

    static <clinit>() {
        new WorkflowTriggerActionSerializer$2();
        INSTANCE = new WorkflowTriggerActionSerializer$2(..);
        return;
    }

    public WorkflowTriggerActionSerializer$2() {
        new Lambda(1);
        return;
    }

    public final WorkflowTriggerAction invoke(String p0) {
        p0.getClass();
        return WorkflowTriggerAction$Unknown.INSTANCE;
    }

    public Object invoke(Object p0) {
        WorkflowTriggerActionSerializer$2.invoke(p0);
        return WorkflowTriggerActionSerializer$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowTriggerType$Companion
// ============================================================
package com.revenuecat.purchases.common.workflows;

public final class WorkflowTriggerType$Companion {
    private WorkflowTriggerType$Companion() {
        new Object();
        return;
    }

    public WorkflowTriggerType$Companion(DefaultConstructorMarker p0) {
        new WorkflowTriggerType$Companion();
        return;
    }

    public final KSerializer serializer() {
        return WorkflowTriggerTypeDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$1 extends Lambda {
    public static final WorkflowsConfigProvider$1 INSTANCE;

    static <clinit>() {
        new WorkflowsConfigProvider$1();
        INSTANCE = new WorkflowsConfigProvider$1(..);
        return;
    }

    public WorkflowsConfigProvider$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        WorkflowsConfigProvider$1.invoke();
        return WorkflowsConfigProvider$1.invoke(..);
    }

    public final Void invoke() {
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$2
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$2 extends Lambda {
    final Function0 $currentOfferingIdProvider;

    public WorkflowsConfigProvider$2(Function0 p0) {
        $currentOfferingIdProvider = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        WorkflowsConfigProvider$2.invoke();
        return WorkflowsConfigProvider$2.invoke(..);
    }

    public final Set invoke() {
        $currentOfferingIdProvider.invoke();
        if (if-eqz(Function0.invoke(..))) goto L_d;
        mj5.b(Function0.invoke(..));
        return mj5.b(..);
      L_d:
        return EmptySet.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$Cached
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$Cached {
    private final Map offeringToWorkflowId;
    private final Map workflows;

    public WorkflowsConfigProvider$Cached(Map p0, Map p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        workflows = p0;
        offeringToWorkflowId = p1;
        return;
    }

    public final Map getOfferingToWorkflowId() {
        return offeringToWorkflowId;
    }

    public final Map getWorkflows() {
        return workflows;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$Companion
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$Companion {
    private WorkflowsConfigProvider$Companion() {
        new Object();
        return;
    }

    public WorkflowsConfigProvider$Companion(DefaultConstructorMarker p0) {
        new WorkflowsConfigProvider$Companion();
        return;
    }

    public static final String access$stringOrNull(WorkflowsConfigProvider$Companion p0, c p1, String p2) {
        p0.stringOrNull(p1, p2);
        return WorkflowsConfigProvider$Companion.stringOrNull(..);
    }

    private final String stringOrNull(c p0, String p1) {
        p0.get(p1);
        if (if-eqz(p0)) goto L_c;
      L_c:
      L_d:
        if (if-eqz(0)) goto L_1e;
        0.b();
        if (if-eqz(d.b(..))) goto L_16;
      L_16:
      L_17:
        if (if-eqz(0)) goto L_1e;
        0.a();
        return d.a(..);
      L_1e:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1 extends SuspendLambda {
    final u52 $notify;
    final String $workflowId;
    int label;
    final WorkflowsConfigProvider this$0;

    public WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1(u52 p0, String p1, WorkflowsConfigProvider p2, nv0 p3) {
        $notify = p0;
        $workflowId = p1;
        this$0 = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1($notify, $workflowId, this$0, p1);
        return new WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1.invoke(p0, p1);
        return WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1.create(p0, p1);
        WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1.invokeSuspend(Unit.a);
        return WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1.invokeSuspend(..);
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
        new WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1$1(this$0);
        label = 1;
        $notify.invoke($workflowId, new WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1$1(..), 0);
        if (if-ne(u52.invoke(..), CoroutineSingletons.d)) goto L_2b;
        return CoroutineSingletons.d;
      L_2b:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1$1 extends FunctionReferenceImpl {
    public WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1$1(Object p0) {
        new FunctionReference(2, p0, WorkflowsConfigProvider.class, "resolveWorkflowBody", "resolveWorkflowBody(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1$1.invoke(p0, p1);
        return WorkflowsConfigProvider$announceWorkflowsToPrewarm$1$1$1.invoke(..);
    }

    public final Object invoke(String p0, nv0 p1) {
        WorkflowsConfigProvider.access$resolveWorkflowBody(receiver, p0, p1);
        return WorkflowsConfigProvider.access$resolveWorkflowBody(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$getWorkflow$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$getWorkflow$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final WorkflowsConfigProvider this$0;

    public WorkflowsConfigProvider$getWorkflow$1(WorkflowsConfigProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.getWorkflow(0, this);
        return WorkflowsConfigProvider.getWorkflow(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$offeringIdByWorkflowId$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$offeringIdByWorkflowId$1 extends ContinuationImpl {
    int label;
    Object result;
    final WorkflowsConfigProvider this$0;

    public WorkflowsConfigProvider$offeringIdByWorkflowId$1(WorkflowsConfigProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.offeringIdByWorkflowId(this);
        return WorkflowsConfigProvider.offeringIdByWorkflowId(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$onConfigCommitted$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$onConfigCommitted$1 extends SuspendLambda {
    final int $generation;
    int label;
    final WorkflowsConfigProvider this$0;

    public WorkflowsConfigProvider$onConfigCommitted$1(WorkflowsConfigProvider p0, int p1, nv0 p2) {
        this$0 = p0;
        $generation = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new WorkflowsConfigProvider$onConfigCommitted$1(this$0, $generation, p1);
        return new WorkflowsConfigProvider$onConfigCommitted$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        WorkflowsConfigProvider$onConfigCommitted$1.invoke(p0, p1);
        return WorkflowsConfigProvider$onConfigCommitted$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        WorkflowsConfigProvider$onConfigCommitted$1.create(p0, p1);
        WorkflowsConfigProvider$onConfigCommitted$1.invokeSuspend(Unit.a);
        return WorkflowsConfigProvider$onConfigCommitted$1.invokeSuspend(..);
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
        this$0.warm($generation, 0);
        if (if-ne(WorkflowsConfigProvider.warm(..), CoroutineSingletons.d)) goto L_24;
        return CoroutineSingletons.d;
      L_24:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$resolveWorkflow$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$resolveWorkflow$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final WorkflowsConfigProvider this$0;

    public WorkflowsConfigProvider$resolveWorkflow$1(WorkflowsConfigProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.resolveWorkflow(0, this);
        return WorkflowsConfigProvider.resolveWorkflow(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$resolveWorkflowBody$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$resolveWorkflowBody$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final WorkflowsConfigProvider this$0;

    public WorkflowsConfigProvider$resolveWorkflowBody$1(WorkflowsConfigProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        WorkflowsConfigProvider.access$resolveWorkflowBody(this$0, 0, this);
        return WorkflowsConfigProvider.access$resolveWorkflowBody(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$resolveWorkflowBytes$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$resolveWorkflowBytes$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final WorkflowsConfigProvider this$0;

    public WorkflowsConfigProvider$resolveWorkflowBytes$1(WorkflowsConfigProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        WorkflowsConfigProvider.access$resolveWorkflowBytes(this$0, 0, this);
        return WorkflowsConfigProvider.access$resolveWorkflowBytes(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$resolveWorkflowBytes$2
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$resolveWorkflowBytes$2 extends Lambda {
    public static final WorkflowsConfigProvider$resolveWorkflowBytes$2 INSTANCE;

    static <clinit>() {
        new WorkflowsConfigProvider$resolveWorkflowBytes$2();
        INSTANCE = new WorkflowsConfigProvider$resolveWorkflowBytes$2(..);
        return;
    }

    public WorkflowsConfigProvider$resolveWorkflowBytes$2() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        WorkflowsConfigProvider$resolveWorkflowBytes$2.invoke(p0);
        return WorkflowsConfigProvider$resolveWorkflowBytes$2.invoke(..);
    }

    public final byte[] invoke(byte[] p0) {
        p0.getClass();
        return p0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$warm$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$warm$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final WorkflowsConfigProvider this$0;

    public WorkflowsConfigProvider$warm$1(WorkflowsConfigProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.warm(0, this);
        return WorkflowsConfigProvider.warm(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$warm$4
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$warm$4 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final WorkflowsConfigProvider this$0;

    public WorkflowsConfigProvider$warm$4(WorkflowsConfigProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.warm(this);
        return WorkflowsConfigProvider.warm(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$warm$workflows$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$warm$workflows$1 extends SuspendLambda {
    final List $eligibleIds;
    private Object L$0;
    int label;
    final WorkflowsConfigProvider this$0;

    public WorkflowsConfigProvider$warm$workflows$1(List p0, WorkflowsConfigProvider p1, nv0 p2) {
        $eligibleIds = p0;
        this$0 = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new WorkflowsConfigProvider$warm$workflows$1($eligibleIds, this$0, p1);
        L$0 = p0;
        return new WorkflowsConfigProvider$warm$workflows$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        WorkflowsConfigProvider$warm$workflows$1.invoke(p0, p1);
        return WorkflowsConfigProvider$warm$workflows$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        WorkflowsConfigProvider$warm$workflows$1.create(p0, p1);
        WorkflowsConfigProvider$warm$workflows$1.invokeSuspend(Unit.a);
        return WorkflowsConfigProvider$warm$workflows$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_e;
        b.b(p0);
        return p0;
      L_e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        $eligibleIds.getClass();
        CollectionsKt.p0($eligibleIds);
        CollectionsKt.n0(CollectionsKt.p0(..));
        ok0.p(CollectionsKt.n0(..), 10);
        new ArrayList(ok0.p(..));
        CollectionsKt.n0(..).iterator();
      L_39:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_53;
        Iterable.iterator(..).next();
        new WorkflowsConfigProvider$warm$workflows$1$1$1(Iterator.next(..), this$0, 0);
        BuildersKt.b(L$0, 0, new WorkflowsConfigProvider$warm$workflows$1$1$1(..), 3);
        new ArrayList(..).add(BuildersKt.b(..));
      L_53:
        label = 1;
        AwaitKt.a(new ArrayList(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(AwaitKt.a(..), CoroutineSingletons.d)) goto L_5c;
        return CoroutineSingletons.d;
      L_5c:
        return AwaitKt.a(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$warm$workflows$1$1$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$warm$workflows$1$1$1 extends SuspendLambda {
    final String $id;
    Object L$0;
    int label;
    final WorkflowsConfigProvider this$0;

    public WorkflowsConfigProvider$warm$workflows$1$1$1(String p0, WorkflowsConfigProvider p1, nv0 p2) {
        $id = p0;
        this$0 = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new WorkflowsConfigProvider$warm$workflows$1$1$1($id, this$0, p1);
        return new WorkflowsConfigProvider$warm$workflows$1$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        WorkflowsConfigProvider$warm$workflows$1$1$1.invoke(p0, p1);
        return WorkflowsConfigProvider$warm$workflows$1$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        WorkflowsConfigProvider$warm$workflows$1$1$1.create(p0, p1);
        WorkflowsConfigProvider$warm$workflows$1$1$1.invokeSuspend(Unit.a);
        return WorkflowsConfigProvider$warm$workflows$1$1$1.invokeSuspend(..);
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
        L$0 = $id;
        label = 1;
        WorkflowsConfigProvider.access$resolveWorkflowBytes(this$0, $id, 0);
        if (if-ne(WorkflowsConfigProvider.access$resolveWorkflowBytes(..), CoroutineSingletons.d)) goto L_2a;
        return CoroutineSingletons.d;
      L_2a:
      L_2d:
        new Pair($id, WorkflowsConfigProvider.access$resolveWorkflowBytes(..));
        return new Pair(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$warm$workflows$2$1$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$warm$workflows$2$1$1 extends Lambda {
    final String $id;
    final byte[] $it;
    final WorkflowsConfigProvider this$0;

    public WorkflowsConfigProvider$warm$workflows$2$1$1(WorkflowsConfigProvider p0, String p1, byte[] p2) {
        this$0 = p0;
        $id = p1;
        $it = p2;
        new Lambda(0);
        return;
    }

    public final PublishedWorkflow invoke() {
        WorkflowsConfigProvider.access$decodeWorkflow(this$0, $id, $it);
        return WorkflowsConfigProvider.access$decodeWorkflow(..);
    }

    public Object invoke() {
        WorkflowsConfigProvider$warm$workflows$2$1$1.invoke();
        return WorkflowsConfigProvider$warm$workflows$2$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$warmAsync$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$warmAsync$1 extends SuspendLambda {
    final int $generation;
    int label;
    final WorkflowsConfigProvider this$0;

    public WorkflowsConfigProvider$warmAsync$1(WorkflowsConfigProvider p0, int p1, nv0 p2) {
        this$0 = p0;
        $generation = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new WorkflowsConfigProvider$warmAsync$1(this$0, $generation, p1);
        return new WorkflowsConfigProvider$warmAsync$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        WorkflowsConfigProvider$warmAsync$1.invoke(p0, p1);
        return WorkflowsConfigProvider$warmAsync$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        WorkflowsConfigProvider$warmAsync$1.create(p0, p1);
        WorkflowsConfigProvider$warmAsync$1.invokeSuspend(Unit.a);
        return WorkflowsConfigProvider$warmAsync$1.invokeSuspend(..);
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
        this$0.warm($generation, 0);
        if (if-ne(WorkflowsConfigProvider.warm(..), CoroutineSingletons.d)) goto L_24;
        return CoroutineSingletons.d;
      L_24:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.workflows.WorkflowsConfigProvider$workflowIdForOfferingId$1
// ============================================================
package com.revenuecat.purchases.common.workflows;

final class WorkflowsConfigProvider$workflowIdForOfferingId$1 extends ContinuationImpl {
    int label;
    Object result;
    final WorkflowsConfigProvider this$0;

    public WorkflowsConfigProvider$workflowIdForOfferingId$1(WorkflowsConfigProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.workflowIdForOfferingId(0, this);
        return WorkflowsConfigProvider.workflowIdForOfferingId(..);
    }

}

