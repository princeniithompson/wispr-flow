// Package bundle: com.revenuecat.purchases.common.uiconfig (16 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.common.uiconfig.UiConfigProvider
// ============================================================
package com.revenuecat.purchases.common.uiconfig;

public final class UiConfigProvider {
    private static final UiConfigProvider$Companion Companion;
    private static final List ITEM_KEYS;
    private final GenerationGuardedCache cache;
    private final RemoteConfigManager manager;
    private final CoroutineScope scope;

    static <clinit>() {
        new UiConfigProvider$Companion(0);
        Companion = new UiConfigProvider$Companion(..);
        b.j(UiConfigProvider$Companion.<init>(..));
        ITEM_KEYS = b.j(..);
        return;
    }

    public UiConfigProvider(RemoteConfigManager p0, CoroutineScope p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        manager = p0;
        scope = p1;
        new GenerationGuardedCache();
        cache = new GenerationGuardedCache(..);
        return;
    }

    public UiConfigProvider(RemoteConfigManager p0, CoroutineScope p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_16;
        SupervisorKt.b();
        e.c(SupervisorKt.b(..), DefaultIoScheduler.e);
        CoroutineScopeKt.a(e.c(..));
      L_16:
        new UiConfigProvider(p0, CoroutineScopeKt.a(..));
        return;
    }

    public static final Object access$classifyUnresolved(UiConfigProvider p0, nv0 p1) {
        p0.classifyUnresolved(p1);
        return UiConfigProvider.classifyUnresolved(..);
    }

    public static final Object access$resolve(UiConfigProvider p0, nv0 p1) {
        p0.resolve(p1);
        return UiConfigProvider.resolve(..);
    }

    private final Object classifyUnresolved(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new UiConfigProvider$classifyUnresolved$1(this, p0);
      L_18:
        if (if-eqz(label)) goto L_30;
        if (if-ne(label, 1)) goto L_29;
        b.b(result);
      L_29:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_30:
        b.b(result);
        manager.isDisabled();
        if (if-eqz(RemoteConfigManager.isDisabled(..))) goto L_65;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_62;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "Remote config is disabled (4xx); there is no ui_config to resolve.");
      L_62:
        return UiConfigResolution$Disabled.INSTANCE;
      L_65:
        label = 1;
        manager.committedTopicOrNull(RemoteConfigTopic.UiConfig, "Remote config is disabled (4xx); there is no ui_config to resolve.");
        if (if-ne(RemoteConfigManager.committedTopicOrNull(..), CoroutineSingletons.d)) goto L_72;
        return CoroutineSingletons.d;
      L_72:
        new ArrayList();
        UiConfigProvider.ITEM_KEYS.iterator();
      L_7f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_98;
        Iterable.iterator(..).next();
        if (if-eqz(RemoteConfigManager.committedTopicOrNull(..))) goto L_7f;
        ConfigTopic.containsKey(Iterator.next(..));
        if (if-ne(ConfigTopic.containsKey(..), 1)) goto L_7f;
        new ArrayList(..).add(Iterator.next(..));
      L_98:
        new ArrayList(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_d9;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_d6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        if (if-nez(RemoteConfigManager.committedTopicOrNull(..))) goto L_be;
      L_be:
      L_c0:
        new StringBuilder("The ui_config topic ");
        new StringBuilder(..).append("carries no ui_config part");
        new StringBuilder(..).append("; nothing to resolve.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_d6:
        return UiConfigResolution$NotConfigured.INSTANCE;
      L_d9:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_124;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("The ui_config topic carries ");
        List.size();
        new StringBuilder(..).append(List.size(..));
        new StringBuilder(..).append(" of ");
        UiConfigProvider.ITEM_KEYS.size();
        new StringBuilder(..).append(List.size(..));
        new StringBuilder(..).append(" part(s) ");
        new StringBuilder(..).append(LogWrapperKt.getCurrentLogHandler(..));
        new StringBuilder(..).append(", but they could not be resolved into a UiConfig.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_124:
        return UiConfigResolution$Unavailable.INSTANCE;
    }

    private final Object resolve(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new UiConfigProvider$resolve$1(this, p0);
      L_18:
        if (if-eqz(label)) goto L_44;
        if (if-eq(label, 1)) goto L_3c;
        if (if-eq(label, 2)) goto L_34;
        if (if-ne(label, 3)) goto L_2e;
        b.b(result);
        return result;
      L_2e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_34:
        b.b(result);
      L_3c:
        b.b(result);
      L_44:
        b.b(result);
        manager.isDisabled();
        if (if-eqz(RemoteConfigManager.isDisabled(..))) goto L_50;
        return 0;
      L_50:
        L$0 = L$0;
        label = 1;
        manager.topic(RemoteConfigTopic.UiConfig, new UiConfigProvider$resolve$1(..));
        if (if-ne(RemoteConfigManager.topic(..), CoroutineSingletons.d)) goto L_60;
      L_60:
        if (if-eqz(RemoteConfigManager.topic(..))) goto L_97;
        if (if-eqz(UiConfigProvider.ITEM_KEYS)) goto L_6f;
        UiConfigProvider.ITEM_KEYS.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_6f;
      L_6f:
        UiConfigProvider.ITEM_KEYS.iterator();
      L_73:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_86;
        Iterable.iterator(..).next();
        RemoteConfigManager.topic(..).containsKey(Iterator.next(..));
        if (if-eqz(ConfigTopic.containsKey(..))) goto L_73;
      L_86:
        L$0 = L$0;
        label = 2;
        manager.committedTopicAfterInFlightRefresh(RemoteConfigTopic.UiConfig, new UiConfigProvider$resolve$1(..));
        if (if-ne(RemoteConfigManager.committedTopicAfterInFlightRefresh(..), CoroutineSingletons.d)) goto L_95;
      L_95:
      L_97:
        if (if-eqz(RemoteConfigManager.committedTopicAfterInFlightRefresh(..))) goto L_d1;
        if (if-eqz(UiConfigProvider.ITEM_KEYS)) goto L_a4;
        UiConfigProvider.ITEM_KEYS.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_a4;
      L_a4:
        UiConfigProvider.ITEM_KEYS.iterator();
      L_a8:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_d1;
        Iterable.iterator(..).next();
        ConfigTopic.containsKey(Iterator.next(..));
        if (if-eqz(ConfigTopic.containsKey(..))) goto L_a8;
        new UiConfigProvider$resolve$$inlined$mergeItemsBlobData$1(RemoteConfigTopic.UiConfig);
        L$0 = 0;
        label = 3;
        manager.mergeItemsBlobData(RemoteConfigTopic.UiConfig, UiConfigProvider.ITEM_KEYS, new UiConfigProvider$resolve$$inlined$mergeItemsBlobData$1(..), new UiConfigProvider$resolve$1(..));
        if (if-ne(RemoteConfigManager.mergeItemsBlobData(..), CoroutineSingletons.d)) goto L_d0;
      L_cf:
        return CoroutineSingletons.d;
      L_d0:
        return RemoteConfigManager.mergeItemsBlobData(..);
      L_d1:
        return 0;
    }

    public final void close() {
        CoroutineScopeKt.b(scope, 0);
        return;
    }

    public final Object getUiConfig(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new UiConfigProvider$getUiConfig$1(this, p0);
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
        UiConfigProvider.resolveUiConfig(new UiConfigProvider$getUiConfig$1(..));
        if (if-ne(UiConfigProvider.resolveUiConfig(..), CoroutineSingletons.d)) goto L_3a;
        return CoroutineSingletons.d;
      L_3a:
        if (if-eqz("call to 'resume' before 'invoke' with coroutine")) goto L_41;
      L_41:
      L_42:
        if (if-eqz(0)) goto L_49;
        0.getUiConfig();
        return UiConfigResolution$Found.getUiConfig(..);
      L_49:
        return 0;
    }

    public final boolean isWarm() {
        cache.isWarm();
        return GenerationGuardedCache.isWarm(..);
    }

    public void onConfigCommitted(int p0) {
        new UiConfigProvider$onConfigCommitted$1(this, p0, 0);
        BuildersKt.d(scope, 0, 0, new UiConfigProvider$onConfigCommitted$1(..), 3);
        return;
    }

    public void onConfigInvalidated(int p0) {
        cache.invalidate(p0);
        return;
    }

    public final Object resolveUiConfig(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new UiConfigProvider$resolveUiConfig$1(this, p0);
      L_18:
        if (if-eqz(label)) goto L_3f;
        if (if-eq(label, 1)) goto L_31;
        if (if-ne(label, 2)) goto L_2b;
        b.b(result);
        return result;
      L_2b:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_31:
        b.b(result);
      L_3f:
        b.b(I$0);
        cache.getCached();
        if (if-eqz(GenerationGuardedCache.getCached(..))) goto L_52;
        new UiConfigResolution$Found(GenerationGuardedCache.getCached(..));
        return new UiConfigResolution$Found(..);
      L_52:
        manager.getConfigGeneration();
        L$0 = new UiConfigResolution$Found(..);
        I$0 = RemoteConfigManager.getConfigGeneration(..);
        label = 1;
        new UiConfigResolution$Found(..).resolve(new UiConfigProvider$resolveUiConfig$1(..));
        if (if-ne(UiConfigProvider.resolve(..), CoroutineSingletons.d)) goto L_65;
      L_65:
        if (if-eqz(UiConfigProvider.resolve(..))) goto L_6e;
        cache.store(RemoteConfigManager.getConfigGeneration(..), UiConfigProvider.resolve(..));
      L_6e:
        cache.getCached();
        if (if-eqz(GenerationGuardedCache.getCached(..))) goto L_7e;
        new UiConfigResolution$Found(GenerationGuardedCache.getCached(..));
        return new UiConfigResolution$Found(..);
      L_7e:
        if (if-eqz(UiConfigProvider.resolve(..))) goto L_83;
        return UiConfigResolution$Superseded.INSTANCE;
      L_83:
        L$0 = 0;
        label = 2;
        UiConfigProvider.classifyUnresolved(new UiConfigProvider$resolveUiConfig$1(..));
        if (if-ne(UiConfigProvider.classifyUnresolved(..), CoroutineSingletons.d)) goto L_8e;
      L_8d:
        return CoroutineSingletons.d;
      L_8e:
        return UiConfigProvider.classifyUnresolved(..);
    }

    public final Object warm(int p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new UiConfigProvider$warm$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_41;
        if (if-eq(label, 1)) goto L_37;
        if (if-ne(label, 2)) goto L_30;
        b.b(result);
      L_30:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_37:
        b.b(result);
      L_41:
        b.b(result);
        cache.isWarmAtOrAbove(I$0);
        if (if-eqz(GenerationGuardedCache.isWarmAtOrAbove(..))) goto L_4f;
        return Unit.a;
      L_4f:
        L$0 = Unit.a;
        I$0 = I$0;
        label = 1;
        manager.committedTopicOrNull(RemoteConfigTopic.UiConfig, new UiConfigProvider$warm$1(..));
        if (if-ne(RemoteConfigManager.committedTopicOrNull(..), CoroutineSingletons.d)) goto L_60;
      L_60:
        if (if-nez(RemoteConfigManager.committedTopicOrNull(..))) goto L_65;
        return Unit.a;
      L_65:
        L$0 = Unit.a;
        I$0 = I$0;
        label = 2;
        Unit.a.resolve(new UiConfigProvider$warm$1(..));
        if (if-ne(UiConfigProvider.resolve(..), CoroutineSingletons.d)) goto L_72;
      L_71:
        return CoroutineSingletons.d;
      L_72:
      L_75:
        if (if-nez(UiConfigProvider.resolve(..))) goto L_7f;
        cache.invalidate(I$0);
      L_7f:
        cache.store(I$0, UiConfigProvider.resolve(..));
      L_84:
        return Unit.a;
    }

    public final Object warm(nv0 p0) {
        manager.getConfigGeneration();
        UiConfigProvider.warm(RemoteConfigManager.getConfigGeneration(..), p0);
        if (if-ne(UiConfigProvider.warm(..), CoroutineSingletons.d)) goto L_f;
        return UiConfigProvider.warm(..);
      L_f:
        return Unit.a;
    }

    public final void warmAsync(int p0) {
        new UiConfigProvider$warmAsync$1(this, p0, 0);
        BuildersKt.d(scope, 0, 0, new UiConfigProvider$warmAsync$1(..), 3);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.uiconfig.UiConfigResolution
// ============================================================
package com.revenuecat.purchases.common.uiconfig;

public abstract class UiConfigResolution {
}


// ============================================================
// CLASS: com.revenuecat.purchases.common.uiconfig.UiConfigProvider$Companion
// ============================================================
package com.revenuecat.purchases.common.uiconfig;

final class UiConfigProvider$Companion {
    private UiConfigProvider$Companion() {
        new Object();
        return;
    }

    public UiConfigProvider$Companion(DefaultConstructorMarker p0) {
        new UiConfigProvider$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.uiconfig.UiConfigProvider$classifyUnresolved$1
// ============================================================
package com.revenuecat.purchases.common.uiconfig;

final class UiConfigProvider$classifyUnresolved$1 extends ContinuationImpl {
    int label;
    Object result;
    final UiConfigProvider this$0;

    public UiConfigProvider$classifyUnresolved$1(UiConfigProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        UiConfigProvider.access$classifyUnresolved(this$0, this);
        return UiConfigProvider.access$classifyUnresolved(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.uiconfig.UiConfigProvider$getUiConfig$1
// ============================================================
package com.revenuecat.purchases.common.uiconfig;

final class UiConfigProvider$getUiConfig$1 extends ContinuationImpl {
    int label;
    Object result;
    final UiConfigProvider this$0;

    public UiConfigProvider$getUiConfig$1(UiConfigProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.getUiConfig(this);
        return UiConfigProvider.getUiConfig(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.uiconfig.UiConfigProvider$onConfigCommitted$1
// ============================================================
package com.revenuecat.purchases.common.uiconfig;

final class UiConfigProvider$onConfigCommitted$1 extends SuspendLambda {
    final int $generation;
    int label;
    final UiConfigProvider this$0;

    public UiConfigProvider$onConfigCommitted$1(UiConfigProvider p0, int p1, nv0 p2) {
        this$0 = p0;
        $generation = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new UiConfigProvider$onConfigCommitted$1(this$0, $generation, p1);
        return new UiConfigProvider$onConfigCommitted$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        UiConfigProvider$onConfigCommitted$1.invoke(p0, p1);
        return UiConfigProvider$onConfigCommitted$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        UiConfigProvider$onConfigCommitted$1.create(p0, p1);
        UiConfigProvider$onConfigCommitted$1.invokeSuspend(Unit.a);
        return UiConfigProvider$onConfigCommitted$1.invokeSuspend(..);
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
        if (if-ne(UiConfigProvider.warm(..), CoroutineSingletons.d)) goto L_24;
        return CoroutineSingletons.d;
      L_24:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.uiconfig.UiConfigProvider$resolve$$inlined$mergeItemsBlobData$1
// ============================================================
package com.revenuecat.purchases.common.uiconfig;

public final class UiConfigProvider$resolve$$inlined$mergeItemsBlobData$1 extends Lambda {
    final RemoteConfigTopic $topic;

    public UiConfigProvider$resolve$$inlined$mergeItemsBlobData$1(RemoteConfigTopic p0) {
        $topic = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        UiConfigProvider$resolve$$inlined$mergeItemsBlobData$1.invoke(p0);
        return UiConfigProvider$resolve$$inlined$mergeItemsBlobData$1.invoke(..);
    }

    public final Object invoke(c p0) {
        p0.getClass();
        JsonTools.INSTANCE.getJson();
        JsonTools.getJson(..).getClass();
        UiConfig.Companion.serializer();
        JsonTools.getJson(..).a(UiConfig$Companion.serializer(..), p0);
        return xu2.a(..);
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Failed to decode merged remote config blobs from topic '");
        $topic.getWireName();
        new StringBuilder(..).append(RemoteConfigTopic.getWireName(..));
        new StringBuilder(..).append("' as JSON.");
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), p0);
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.uiconfig.UiConfigProvider$resolve$1
// ============================================================
package com.revenuecat.purchases.common.uiconfig;

final class UiConfigProvider$resolve$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final UiConfigProvider this$0;

    public UiConfigProvider$resolve$1(UiConfigProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        UiConfigProvider.access$resolve(this$0, this);
        return UiConfigProvider.access$resolve(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.uiconfig.UiConfigProvider$resolveUiConfig$1
// ============================================================
package com.revenuecat.purchases.common.uiconfig;

final class UiConfigProvider$resolveUiConfig$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    Object result;
    final UiConfigProvider this$0;

    public UiConfigProvider$resolveUiConfig$1(UiConfigProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.resolveUiConfig(this);
        return UiConfigProvider.resolveUiConfig(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.uiconfig.UiConfigProvider$warm$1
// ============================================================
package com.revenuecat.purchases.common.uiconfig;

final class UiConfigProvider$warm$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    Object result;
    final UiConfigProvider this$0;

    public UiConfigProvider$warm$1(UiConfigProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.warm(0, this);
        return UiConfigProvider.warm(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.uiconfig.UiConfigProvider$warmAsync$1
// ============================================================
package com.revenuecat.purchases.common.uiconfig;

final class UiConfigProvider$warmAsync$1 extends SuspendLambda {
    final int $generation;
    int label;
    final UiConfigProvider this$0;

    public UiConfigProvider$warmAsync$1(UiConfigProvider p0, int p1, nv0 p2) {
        this$0 = p0;
        $generation = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new UiConfigProvider$warmAsync$1(this$0, $generation, p1);
        return new UiConfigProvider$warmAsync$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        UiConfigProvider$warmAsync$1.invoke(p0, p1);
        return UiConfigProvider$warmAsync$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        UiConfigProvider$warmAsync$1.create(p0, p1);
        UiConfigProvider$warmAsync$1.invokeSuspend(Unit.a);
        return UiConfigProvider$warmAsync$1.invokeSuspend(..);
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
        if (if-ne(UiConfigProvider.warm(..), CoroutineSingletons.d)) goto L_24;
        return CoroutineSingletons.d;
      L_24:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.uiconfig.UiConfigResolution$Disabled
// ============================================================
package com.revenuecat.purchases.common.uiconfig;

public final class UiConfigResolution$Disabled {
    public static final UiConfigResolution$Disabled INSTANCE;

    static <clinit>() {
        new UiConfigResolution$Disabled();
        INSTANCE = new UiConfigResolution$Disabled(..);
        return;
    }

    private UiConfigResolution$Disabled() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.uiconfig.UiConfigResolution$Found
// ============================================================
package com.revenuecat.purchases.common.uiconfig;

public final class UiConfigResolution$Found {
    private final UiConfig uiConfig;

    public UiConfigResolution$Found(UiConfig p0) {
        p0.getClass();
        new Object();
        uiConfig = p0;
        return;
    }

    public static UiConfigResolution$Found copy$default(UiConfigResolution$Found p0, UiConfig p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(uiConfig);
        return UiConfigResolution$Found.copy(..);
    }

    public final UiConfig component1() {
        return uiConfig;
    }

    public final UiConfigResolution$Found copy(UiConfig p0) {
        p0.getClass();
        new UiConfigResolution$Found(p0);
        return new UiConfigResolution$Found(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(uiConfig, uiConfig);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final UiConfig getUiConfig() {
        return uiConfig;
    }

    public int hashCode() {
        uiConfig.hashCode();
        return UiConfig.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Found(uiConfig=");
        new StringBuilder(..).append(uiConfig);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.uiconfig.UiConfigResolution$NotConfigured
// ============================================================
package com.revenuecat.purchases.common.uiconfig;

public final class UiConfigResolution$NotConfigured {
    public static final UiConfigResolution$NotConfigured INSTANCE;

    static <clinit>() {
        new UiConfigResolution$NotConfigured();
        INSTANCE = new UiConfigResolution$NotConfigured(..);
        return;
    }

    private UiConfigResolution$NotConfigured() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.uiconfig.UiConfigResolution$Superseded
// ============================================================
package com.revenuecat.purchases.common.uiconfig;

public final class UiConfigResolution$Superseded {
    public static final UiConfigResolution$Superseded INSTANCE;

    static <clinit>() {
        new UiConfigResolution$Superseded();
        INSTANCE = new UiConfigResolution$Superseded(..);
        return;
    }

    private UiConfigResolution$Superseded() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.uiconfig.UiConfigResolution$Unavailable
// ============================================================
package com.revenuecat.purchases.common.uiconfig;

public final class UiConfigResolution$Unavailable {
    public static final UiConfigResolution$Unavailable INSTANCE;

    static <clinit>() {
        new UiConfigResolution$Unavailable();
        INSTANCE = new UiConfigResolution$Unavailable(..);
        return;
    }

    private UiConfigResolution$Unavailable() {
        new Object();
        return;
    }

}

