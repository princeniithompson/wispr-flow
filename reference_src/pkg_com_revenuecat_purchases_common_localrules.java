// Package bundle: com.revenuecat.purchases.common.localrules (33 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.DeviceDimensionProvider
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class DeviceDimensionProvider {
    public static final DeviceDimensionProvider$Companion Companion = null;
    public static final String KEY_APP_VERSION = "appVersion";
    public static final String KEY_LOCALE = "locale";
    public static final String KEY_PLATFORM = "platform";
    public static final String KEY_PLATFORM_VERSION = "platformVersion";
    public static final String KEY_SDK_VERSION = "sdkVersion";
    private final String fallbackLanguageTag;
    private final Map fixedDimensions;
    private final LocaleProvider localeProvider;
    private final RulesDimensionNamespace namespace;

    static <clinit>() {
        new DeviceDimensionProvider$Companion(0);
        Companion = new DeviceDimensionProvider$Companion(..);
        return;
    }

    public DeviceDimensionProvider(AppConfig p0, LocaleProvider p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        localeProvider = p1;
        namespace = RulesDimensionNamespace.Device;
        p0.getVersionName();
        new RulesDimensionValue$StringValue(AppConfig.getVersionName(..));
        new Pair("appVersion", new RulesDimensionValue$StringValue(..));
        p0.getStore();
        StorePlatformKt.getPlatformName(AppConfig.getStore(..));
        new RulesDimensionValue$StringValue(StorePlatformKt.getPlatformName(..));
        new Pair("platform", new RulesDimensionValue$StringValue(..));
        new RulesDimensionValue$IntValue(Build$VERSION.SDK_INT, v3);
        new Pair("platformVersion", new RulesDimensionValue$IntValue(..));
        new RulesDimensionValue$StringValue("10.19.1");
        new Pair("sdkVersion", new RulesDimensionValue$StringValue(..));
        c.f(Pair.<init>(..));
        fixedDimensions = c.f(..);
        p0.getLanguageTag();
        fallbackLanguageTag = AppConfig.getLanguageTag(..);
        return;
    }

    private final String currentLocale() {
        localeProvider.getCurrentLocalesLanguageTags();
        StringsKt.c0(LocaleProvider.getCurrentLocalesLanguageTags(..), 44);
        StringsKt.c0(..).length();
        if (if-nez(String.length(..))) goto L_14;
      L_14:
        fallbackLanguageTag.toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        String.toLowerCase(..).replace(45, 95);
        String.replace(..).getClass();
        return String.replace(..);
    }

    public Object dimensions(Date p0, nv0 p1) {
        DeviceDimensionProvider.currentLocale();
        new RulesDimensionValue$StringValue(DeviceDimensionProvider.currentLocale(..));
        new Pair("locale", new RulesDimensionValue$StringValue(..));
        c.k(new Pair(..), fixedDimensions);
        new LinkedHashMap();
        c.k(..).entrySet();
        Map.entrySet(..).iterator();
      L_23:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_49;
        Set.iterator(..).next();
        Iterator.next(..).getValue();
        DeviceDimensionProvider$Companion.access$getHasValue(DeviceDimensionProvider.Companion, Map$Entry.getValue(..));
        if (if-eqz(DeviceDimensionProvider$Companion.access$getHasValue(..))) goto L_23;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_49:
        return new LinkedHashMap(..);
    }

    public RulesDimensionNamespace getNamespace() {
        return namespace;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.LocalRule
// ============================================================
package com.revenuecat.purchases.common.localrules;

public abstract class LocalRule {
    public abstract String getPredicate() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.LocalRulesEvaluationException
// ============================================================
package com.revenuecat.purchases.common.localrules;

public abstract class LocalRulesEvaluationException extends Exception {
    private LocalRulesEvaluationException(String p0) {
        new Exception(p0);
        return;
    }

    public LocalRulesEvaluationException(String p0, DefaultConstructorMarker p1) {
        new LocalRulesEvaluationException(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.LocalRulesEvaluator
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class LocalRulesEvaluator {
    private final RulesDimensionResolver dimensionResolver;

    public LocalRulesEvaluator(List p0, DateProvider p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        new RulesDimensionResolver(p0, p1);
        dimensionResolver = new RulesDimensionResolver(..);
        return;
    }

    public LocalRulesEvaluator(List p0, DateProvider p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_9;
        new DefaultDateProvider();
      L_9:
        new LocalRulesEvaluator(p0, new DefaultDateProvider(..));
        return;
    }

    public static Object match-0E7RQCE$default(LocalRulesEvaluator p0, List p1, Map p2, nv0 p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_8;
        c.c();
      L_8:
        p0.match-0E7RQCE(p1, c.c(..), p3);
        return LocalRulesEvaluator.match-0E7RQCE(..);
    }

    public static Object match-BWLJW6A$default(LocalRulesEvaluator p0, List p1, Map p2, Function2 p3, nv0 p4, int p5, Object p6) {
        if (if-eqz(p5)) goto L_8;
        c.c();
      L_8:
        p0.match-BWLJW6A(p1, c.c(..), p3, p4);
        return LocalRulesEvaluator.match-BWLJW6A(..);
    }

    public final Object match-0E7RQCE(List p0, Map p1, nv0 p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new LocalRulesEvaluator$match$1(this, p2);
      L_18:
        if (if-eqz(label)) goto L_32;
        if (if-ne(label, 1)) goto L_2c;
        b.b(result);
        return d;
      L_2c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_32:
        b.b(result);
        new LocalRulesEvaluator$match$2(0);
        label = 1;
        LocalRulesEvaluator.match-BWLJW6A(p0, p1, new LocalRulesEvaluator$match$2(..), new LocalRulesEvaluator$match$1(..));
        if (if-ne(LocalRulesEvaluator.match-BWLJW6A(..), CoroutineSingletons.d)) goto L_43;
        return CoroutineSingletons.d;
      L_43:
        return LocalRulesEvaluator.match-BWLJW6A(..);
    }

    public final Object match-BWLJW6A(List p0, Map p1, Function2 p2, nv0 p3) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new LocalRulesEvaluator$match$3(this, p3);
      L_18:
        if (if-eqz(label)) goto L_5a;
        if (if-eq(label, 1)) goto L_48;
        if (if-ne(label, 2)) goto L_42;
        b.b(result);
      L_42:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_48:
        b.b(result);
      L_5a:
        b.b(result);
        L$0.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_66;
        return 0;
      L_66:
        L$0 = L$0;
        L$1 = L$1;
        label = L$1;
        dimensionResolver.snapshot-gIAlu-s(L$4, new LocalRulesEvaluator$match$3(..));
        if (if-ne(RulesDimensionResolver.snapshot-gIAlu-s(..), CoroutineSingletons.d)) goto L_75;
      L_75:
        Result.b(RulesDimensionResolver.snapshot-gIAlu-s(..));
        if (if-nez(Result.b(..))) goto L_f9;
        new Object();
        L$0.iterator();
      L_8c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_e9;
        Iterable.iterator(..).next();
        L$0 = L$1;
        L$1 = RulesDimensionResolver.snapshot-gIAlu-s(..);
        L$2 = new Object(..);
        L$3 = Iterable.iterator(..);
        L$4 = Iterator.next(..);
        I$0 = Iterator.hasNext(..);
        I$1 = 0;
        label = 2;
        L$1.invoke(Iterator.next(..), new LocalRulesEvaluator$match$3(..));
        if (if-ne(Function2.invoke(..), CoroutineSingletons.d)) goto L_af;
      L_ae:
        return CoroutineSingletons.d;
      L_af:
        Result.b(d);
        if (if-nez(Result.b(..))) goto L_e4;
        RulesDimensionSnapshot.getValues();
        RulesEngine.INSTANCE.evaluate-gIAlu-s(d, RulesDimensionSnapshot.getValues(..));
        Result.b(RulesEngine.evaluate-gIAlu-s(..));
        if (if-nez(Result.b(..))) goto L_cc;
      L_cc:
        if (if-nez(d)) goto L_d7;
        new LocalRulesEvaluationException$PredicateEvaluation(0, Result.b(..));
        d = new LocalRulesEvaluationException$PredicateEvaluation(..);
      L_d7:
      L_d9:
        Boolean.FALSE.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_e2;
        return Iterator.next(..);
      L_e2:
      L_e4:
        b.a(Result.b(..));
        return b.a(..);
      L_e9:
        if (if-eqz(d)) goto L_f6;
        b.a(d);
        return b.a(..);
      L_f6:
        return 0;
      L_f9:
        new LocalRulesEvaluationException$DimensionResolution(Iterator.next(..));
        b.a(new LocalRulesEvaluationException$DimensionResolution(..));
        return b.a(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.RulesDimensionNamespace
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class RulesDimensionNamespace extends Enum {
    private static final RulesDimensionNamespace[] $VALUES;
    public static final RulesDimensionNamespace Custom;
    public static final RulesDimensionNamespace Device;
    public static final RulesDimensionNamespace Store;
    public static final RulesDimensionNamespace SubscriberAttributes;
    private final String key;

    private static final RulesDimensionNamespace[] $values() {
        return v0;
    }

    static <clinit>() {
        new RulesDimensionNamespace("Custom", 0, "custom");
        Custom = new RulesDimensionNamespace(..);
        new RulesDimensionNamespace("Device", 1, "device");
        Device = new RulesDimensionNamespace(..);
        new RulesDimensionNamespace("Store", 2, "store");
        Store = new RulesDimensionNamespace(..);
        new RulesDimensionNamespace("SubscriberAttributes", 3, "subscriberAttributes");
        SubscriberAttributes = new RulesDimensionNamespace(..);
        RulesDimensionNamespace.$values();
        $VALUES = RulesDimensionNamespace.$values(..);
        return;
    }

    private RulesDimensionNamespace(String p0, int p1, String p2) {
        new Enum(p0, p1);
        key = p2;
        return;
    }

    public static RulesDimensionNamespace valueOf(String p0) {
        Enum.valueOf(RulesDimensionNamespace.class, p0);
        return Enum.valueOf(..);
    }

    public static RulesDimensionNamespace[] values() {
        RulesDimensionNamespace.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getKey() {
        return key;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.RulesDimensionProvider
// ============================================================
package com.revenuecat.purchases.common.localrules;

public abstract class RulesDimensionProvider {
    public abstract Object dimensions(Date p0, nv0 p1) {
        // native or abstract
    }

    public abstract RulesDimensionNamespace getNamespace() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.RulesDimensionResolutionException
// ============================================================
package com.revenuecat.purchases.common.localrules;

public abstract class RulesDimensionResolutionException extends Exception {
    private RulesDimensionResolutionException(String p0) {
        new Exception(p0);
        return;
    }

    public RulesDimensionResolutionException(String p0, DefaultConstructorMarker p1) {
        new RulesDimensionResolutionException(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.RulesDimensionResolver
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class RulesDimensionResolver {
    private final DateProvider dateProvider;
    private final List providers;

    public RulesDimensionResolver(List p0, DateProvider p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        providers = p0;
        dateProvider = p1;
        return;
    }

    public RulesDimensionResolver(List p0, DateProvider p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_9;
        new DefaultDateProvider();
      L_9:
        new RulesDimensionResolver(p0, new DefaultDateProvider(..));
        return;
    }

    public static Object snapshot-gIAlu-s$default(RulesDimensionResolver p0, Map p1, nv0 p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_8;
        c.c();
      L_8:
        p0.snapshot-gIAlu-s(c.c(..), p2);
        return RulesDimensionResolver.snapshot-gIAlu-s(..);
    }

    public final Object snapshot-gIAlu-s(Map p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new RulesDimensionResolver$snapshot$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_44;
        if (if-ne(label, 1)) goto L_3d;
        b.b(result);
      L_3d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_44:
        b.b(result);
        dateProvider.getNow();
        new LinkedHashMap();
        providers.iterator();
      L_5c:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_b2;
        List.iterator(..).next();
        L$0 = L$3;
        L$1 = DateProvider.getNow(..);
        L$2 = new LinkedHashMap(..);
        L$3 = List.iterator(..);
        L$4 = Iterator.next(..);
        label = 1;
        Iterator.next(..).dimensions(DateProvider.getNow(..), new RulesDimensionResolver$snapshot$1(..));
        if (if-ne(RulesDimensionProvider.dimensions(..), CoroutineSingletons.d)) goto L_7b;
        return CoroutineSingletons.d;
      L_7b:
      L_7f:
        Iterator.next(..).getNamespace();
        RulesDimensionResolverKt.access$addDimensions(new LinkedHashMap(..), RulesDimensionProvider.getNamespace(..), RulesDimensionProvider.dimensions(..));
        if (if-eqz(RulesDimensionResolverKt.access$addDimensions(..))) goto L_92;
        b.a(RulesDimensionResolverKt.access$addDimensions(..));
        return b.a(..);
      L_92:
      L_96:
        RulesDimensionProvider.getNamespace();
        Result.e.getMessage();
        if (if-nez(Throwable.getMessage(..))) goto L_a8;
        Result.e.toString();
      L_a8:
        new RulesDimensionResolutionException$ProviderFailed(RulesDimensionProvider.getNamespace(..), Object.toString(..));
        b.a(new RulesDimensionResolutionException$ProviderFailed(..));
        return b.a(..);
        throw b.a(..);
      L_b2:
        RulesDimensionResolverKt.access$addDimensions(new LinkedHashMap(..), RulesDimensionNamespace.Custom, b.a(..));
        if (if-eqz(RulesDimensionResolverKt.access$addDimensions(..))) goto L_c1;
        b.a(RulesDimensionResolverKt.access$addDimensions(..));
        return b.a(..);
      L_c1:
        new LinkedHashMap(..).size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        new LinkedHashMap(..).entrySet();
        Map.entrySet(..).iterator();
      L_da:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_f9;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new Value$ObjectValue(Map$Entry.getValue(..));
        new LinkedHashMap(..).put(Map$Entry.getKey(..), new Value$ObjectValue(..));
      L_f9:
        new RulesDimensionSnapshot(new LinkedHashMap(..), DateProvider.getNow(..));
        return new RulesDimensionSnapshot(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.RulesDimensionResolverKt
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class RulesDimensionResolverKt {
    private static final char DIMENSION_PATH_SEPARATOR = '.';

    public static final RulesDimensionResolutionException$ConflictingDimension access$addDimensions(Map p0, RulesDimensionNamespace p1, Map p2) {
        RulesDimensionResolverKt.addDimensions(p0, p1, p2);
        return RulesDimensionResolverKt.addDimensions(..);
    }

    private static final RulesDimensionResolutionException$ConflictingDimension addDimensions(Map p0, RulesDimensionNamespace p1, Map p2) {
        RulesDimensionResolverKt.filterReachable(p2, p1);
        Map.isEmpty();
        if (if-eqz(Map.isEmpty(..))) goto L_c;
        return 0;
      L_c:
        p1.getKey();
        p0.get(RulesDimensionNamespace.getKey(..));
        if (if-nez(Map.get(..))) goto L_1e;
        new LinkedHashMap();
        p0.put(RulesDimensionNamespace.getKey(..), new LinkedHashMap(..));
      L_1e:
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_28:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6c;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).containsKey(Map$Entry.getKey(..));
        if (if-eqz(Map.containsKey(..))) goto L_64;
        new StringBuilder();
        p1.getKey();
        new StringBuilder(..).append(RulesDimensionNamespace.getKey(..));
        new StringBuilder(..).append(46);
        new StringBuilder(..).append(Map$Entry.getKey(..));
        new StringBuilder(..).toString();
        new RulesDimensionResolutionException$ConflictingDimension(StringBuilder.toString(..));
        return new RulesDimensionResolutionException$ConflictingDimension(..);
      L_64:
        RulesDimensionResolverKt.getAsRulesEngineValue(new StringBuilder(..));
        new LinkedHashMap(..).put(Map$Entry.getKey(..), RulesDimensionResolverKt.getAsRulesEngineValue(..));
      L_6c:
        return 0;
    }

    private static final Map filterReachable(Map p0, RulesDimensionNamespace p1) {
        new LinkedHashMap();
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_d:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_7d;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).length();
        if (if-lez(String.length(..))) goto L_2f;
        StringsKt.G(Map$Entry.getKey(..), 46);
        if (if-nez(StringsKt.G(..))) goto L_2f;
      L_2f:
      L_30:
        if (if-nez(0)) goto L_6f;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_6f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("Ignoring dimension '");
        p1.getKey();
        new StringBuilder(..).append(RulesDimensionNamespace.getKey(..));
        new StringBuilder(..).append(46);
        new StringBuilder(..).append(Map$Entry.getKey(..));
        new StringBuilder(..).append("': a dimension name can't be empty or contain '.'.");
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_6f:
        if (if-eqz(0)) goto L_d;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_7d:
        return new LinkedHashMap(..);
    }

    private static final Value getAsRulesEngineValue(RulesDimensionValue p0) {
        if (if-eqz(v0)) goto L_10;
        p0.getValue();
        new Value$StringValue(RulesDimensionValue$StringValue.getValue(..));
        return new Value$StringValue(..);
      L_10:
        if (if-eqz(new Value$StringValue(..))) goto L_20;
        RulesDimensionValue$BoolValue.getValue();
        new Value$BoolValue(RulesDimensionValue$BoolValue.getValue(..));
        return new Value$BoolValue(..);
      L_20:
        if (if-eqz(new Value$BoolValue(..))) goto L_30;
        RulesDimensionValue$IntValue.getValue();
        new Value$IntValue(RulesDimensionValue$IntValue.getValue(..), v2);
        return new Value$IntValue(..);
      L_30:
        if (if-eqz(new Value$IntValue(..))) goto L_40;
        RulesDimensionValue$DoubleValue.getValue();
        new Value$FloatValue(RulesDimensionValue$DoubleValue.getValue(..), v2);
        return new Value$FloatValue(..);
      L_40:
        if (if-eqz(new Value$FloatValue(..))) goto L_54;
        RulesDimensionValue$DateValue.getValue();
        Date.getTime();
        new Value$IntValue(Date.getTime(..), v2);
        return new Value$IntValue(..);
      L_54:
        if (if-eqz(new Value$IntValue(..))) goto L_bd;
        RulesDimensionValue$ObjectListValue.getValue();
        ok0.p(RulesDimensionValue$ObjectListValue.getValue(..), 10);
        new ArrayList(ok0.p(..));
        Iterable.iterator();
      L_6d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_b7;
        Iterable.iterator(..).next();
        Iterator.next(..).size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        Iterator.next(..).entrySet();
        Map.entrySet(..).iterator();
      L_90:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_ae;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        RulesDimensionResolverKt.getAsRulesEngineValue(Map$Entry.getValue(..));
        new LinkedHashMap(..).put(Map$Entry.getKey(..), RulesDimensionResolverKt.getAsRulesEngineValue(..));
      L_ae:
        new Value$ObjectValue(new LinkedHashMap(..));
        new ArrayList(..).add(new Value$ObjectValue(..));
      L_b7:
        new Value$ArrayValue(new ArrayList(..));
        return new Value$ArrayValue(..);
      L_bd:
        if (if-eqz(new ArrayList(..))) goto L_102;
        new Value$ArrayValue(..).getValue();
        Map.size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_de:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_fc;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        RulesDimensionResolverKt.getAsRulesEngineValue(Map$Entry.getValue(..));
        new LinkedHashMap(..).put(Map$Entry.getKey(..), RulesDimensionResolverKt.getAsRulesEngineValue(..));
      L_fc:
        new Value$ObjectValue(new LinkedHashMap(..));
        return new Value$ObjectValue(..);
      L_102:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.RulesDimensionSnapshot
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class RulesDimensionSnapshot {
    private final Date evaluationDate;
    private final Map values;

    public RulesDimensionSnapshot(Map p0, Date p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        values = p0;
        evaluationDate = p1;
        return;
    }

    public static RulesDimensionSnapshot copy$default(RulesDimensionSnapshot p0, Map p1, Date p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(values, evaluationDate);
        return RulesDimensionSnapshot.copy(..);
    }

    public final Map component1() {
        return values;
    }

    public final Date component2() {
        return evaluationDate;
    }

    public final RulesDimensionSnapshot copy(Map p0, Date p1) {
        p0.getClass();
        p1.getClass();
        new RulesDimensionSnapshot(p0, p1);
        return new RulesDimensionSnapshot(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(values, values);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(evaluationDate, evaluationDate);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final Date getEvaluationDate() {
        return evaluationDate;
    }

    public final Map getValues() {
        return values;
    }

    public int hashCode() {
        Object.hashCode();
        evaluationDate.hashCode();
        return Date.hashCode(..);
    }

    public String toString() {
        new StringBuilder("RulesDimensionSnapshot(values=");
        new StringBuilder(..).append(values);
        new StringBuilder(..).append(", evaluationDate=");
        new StringBuilder(..).append(evaluationDate);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.RulesDimensionValue
// ============================================================
package com.revenuecat.purchases.common.localrules;

public abstract class RulesDimensionValue {
    private RulesDimensionValue() {
        new Object();
        return;
    }

    public RulesDimensionValue(DefaultConstructorMarker p0) {
        new RulesDimensionValue();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.RulesEngineLoggerBridge
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class RulesEngineLoggerBridge {
    public static final RulesEngineLoggerBridge INSTANCE = null;
    private static final String LOG_PREFIX = "Rules engine: ";

    static <clinit>() {
        new RulesEngineLoggerBridge();
        INSTANCE = new RulesEngineLoggerBridge(..);
        return;
    }

    private RulesEngineLoggerBridge() {
        new Object();
        return;
    }

    public void log(String p0) {
        p0.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_31;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Rules engine: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_31:
        return;
    }

    public void warn(String p0) {
        p0.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_31;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        new StringBuilder("Rules engine: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_31:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.StoreDimensionProvider
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class StoreDimensionProvider {
    public static final StoreDimensionProvider$Companion Companion = null;
    public static final String KEY_COUNTRY = "country";
    private final RulesDimensionNamespace namespace;
    private final Function1 storefrontCountryCode;

    static <clinit>() {
        new StoreDimensionProvider$Companion(0);
        Companion = new StoreDimensionProvider$Companion(..);
        return;
    }

    public StoreDimensionProvider(Function1 p0) {
        p0.getClass();
        new Object();
        storefrontCountryCode = p0;
        namespace = RulesDimensionNamespace.Store;
        return;
    }

    private final String asAlpha3CountryCodeOrNull(String p0) {
        new Locale$Builder();
        new Locale$Builder(..).setRegion(p0);
        Locale$Builder.setRegion(..).build();
        Locale$Builder.build(..).getISO3Country();
        Locale.getISO3Country(..).length();
        if (if-nez(CharSequence.length(..))) goto L_19;
        return 0;
      L_19:
        return Locale.getISO3Country(..);
        return 0;
    }

    public Object dimensions(Date p0, nv0 p1) {
        if (if-eqz(p0)) goto L_13;
        if (if-eqz(v2)) goto L_13;
        label = label;
      L_13:
        new StoreDimensionProvider$dimensions$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_36;
        if (if-ne(label, 1)) goto L_2f;
        b.b(result);
      L_2f:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_36:
        b.b(result);
        L$0 = 0;
        label = 1;
        storefrontCountryCode.invoke(new StoreDimensionProvider$dimensions$1(..));
        if (if-ne(Function1.invoke(..), CoroutineSingletons.d)) goto L_46;
        return CoroutineSingletons.d;
      L_46:
        if (if-eqz(Function1.invoke(..))) goto L_9e;
        Function1.invoke(..).length();
        if (if-nez(CharSequence.length(..))) goto L_51;
      L_51:
        0.asAlpha3CountryCodeOrNull(Function1.invoke(..));
        if (if-nez(StoreDimensionProvider.asAlpha3CountryCodeOrNull(..))) goto L_8d;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_88;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("Ignoring store country '");
        new StringBuilder(..).append(Function1.invoke(..));
        new StringBuilder(..).append("': it has no ISO 3166-1 alpha-3 equivalent.");
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_88:
        c.c();
        return c.c(..);
      L_8d:
        new RulesDimensionValue$StringValue(c.c(..));
        new Pair("country", new RulesDimensionValue$StringValue(..));
        um3.b(new Pair(..));
        return um3.b(..);
      L_9e:
        c.c();
        return c.c(..);
      L_a3:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("The store country is unavailable, so store dimensions can't be evaluated: ");
        new StringBuilder(..).append(c.c(..));
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_cf:
        c.c();
        return c.c(..);
        throw c.c(..);
    }

    public RulesDimensionNamespace getNamespace() {
        return namespace;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.SubscriberAttributesDimensionProvider
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class SubscriberAttributesDimensionProvider {
    public static final SubscriberAttributesDimensionProvider$Companion Companion = null;
    public static final String KEY_EVALUATED_AT = "evaluatedAt";
    public static final String KEY_UPDATED_AT = "updatedAt";
    public static final String KEY_VALUE = "value";
    private final RulesDimensionNamespace namespace;
    private final Function0 storedAttributes;

    static <clinit>() {
        new SubscriberAttributesDimensionProvider$Companion(0);
        Companion = new SubscriberAttributesDimensionProvider$Companion(..);
        return;
    }

    public SubscriberAttributesDimensionProvider(Function0 p0) {
        p0.getClass();
        new Object();
        storedAttributes = p0;
        namespace = RulesDimensionNamespace.SubscriberAttributes;
        return;
    }

    private final Pair dimension(SubscriberAttribute p0, Date p1) {
        p0.getValue();
        if (if-eqz(SubscriberAttribute.getValue(..))) goto L_55;
        SubscriberAttribute.getValue(..).length();
        if (if-lez(CharSequence.length(..))) goto L_e;
      L_e:
      L_f:
        if (if-nez(0)) goto L_12;
      L_12:
        p0.getKey();
        SubscriberAttribute.getKey(..).getBackendKey();
        new RulesDimensionValue$StringValue(0);
        new Pair("value", new RulesDimensionValue$StringValue(..));
        p0.getSetTime();
        new RulesDimensionValue$DateValue(SubscriberAttribute.getSetTime(..));
        new Pair("updatedAt", new RulesDimensionValue$DateValue(..));
        new RulesDimensionValue$DateValue(p1);
        new Pair("evaluatedAt", new RulesDimensionValue$DateValue(..));
        c.f(Pair.<init>(..));
        new RulesDimensionValue$ObjectValue(c.f(..));
        new Pair(SubscriberAttributeKey.getBackendKey(..), new RulesDimensionValue$ObjectValue(..));
        return new Pair(..);
      L_55:
        return SubscriberAttributeKey.getBackendKey(..);
    }

    public Object dimensions(Date p0, nv0 p1) {
        storedAttributes.invoke();
        Function0.invoke(..).values();
        new ArrayList();
        Map.values(..).iterator();
      L_17:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        Iterable.iterator(..).next();
        SubscriberAttributesDimensionProvider.dimension(Iterator.next(..), p0);
        if (if-eqz(SubscriberAttributesDimensionProvider.dimension(..))) goto L_17;
        new ArrayList(..).add(SubscriberAttributesDimensionProvider.dimension(..));
      L_2d:
        c.o(new ArrayList(..));
        return c.o(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_61;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("The subscriber attributes are unavailable, so they can't be evaluated: ");
        new StringBuilder(..).append(c.o(..));
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_61:
        c.c();
        return c.c(..);
    }

    public RulesDimensionNamespace getNamespace() {
        return namespace;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.DeviceDimensionProvider$Companion
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class DeviceDimensionProvider$Companion {
    private DeviceDimensionProvider$Companion() {
        new Object();
        return;
    }

    public DeviceDimensionProvider$Companion(DefaultConstructorMarker p0) {
        new DeviceDimensionProvider$Companion();
        return;
    }

    public static final boolean access$getHasValue(DeviceDimensionProvider$Companion p0, RulesDimensionValue p1) {
        p0.getHasValue(p1);
        return DeviceDimensionProvider$Companion.getHasValue(..);
    }

    private final boolean getHasValue(RulesDimensionValue p0) {
        if (if-eqz(this)) goto L_13;
        p0.getValue();
        CharSequence.length();
        if (if-lez(CharSequence.length(..))) goto L_11;
      L_11:
        return 0;
      L_13:
        return 1;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.LocalRulesEvaluationException$DimensionResolution
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class LocalRulesEvaluationException$DimensionResolution extends LocalRulesEvaluationException {
    private final Throwable reason;

    public LocalRulesEvaluationException$DimensionResolution(Throwable p0) {
        p0.getClass();
        new StringBuilder("dimensions could not be collected: ");
        p0.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        new LocalRulesEvaluationException(StringBuilder.toString(..), 0);
        reason = p0;
        return;
    }

    public static LocalRulesEvaluationException$DimensionResolution copy$default(LocalRulesEvaluationException$DimensionResolution p0, Throwable p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(reason);
        return LocalRulesEvaluationException$DimensionResolution.copy(..);
    }

    public final Throwable component1() {
        return reason;
    }

    public final LocalRulesEvaluationException$DimensionResolution copy(Throwable p0) {
        p0.getClass();
        new LocalRulesEvaluationException$DimensionResolution(p0);
        return new LocalRulesEvaluationException$DimensionResolution(..);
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

    public final Throwable getReason() {
        return reason;
    }

    public int hashCode() {
        reason.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("DimensionResolution(reason=");
        new StringBuilder(..).append(reason);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.LocalRulesEvaluationException$PredicateEvaluation
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class LocalRulesEvaluationException$PredicateEvaluation extends LocalRulesEvaluationException {
    private final Throwable error;
    private final int ruleIndex;

    public LocalRulesEvaluationException$PredicateEvaluation(int p0, Throwable p1) {
        p1.getClass();
        new StringBuilder("rule at index ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(" could not be evaluated: ");
        p1.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        new LocalRulesEvaluationException(StringBuilder.toString(..), 0);
        ruleIndex = p0;
        error = p1;
        return;
    }

    public static LocalRulesEvaluationException$PredicateEvaluation copy$default(LocalRulesEvaluationException$PredicateEvaluation p0, int p1, Throwable p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(ruleIndex, error);
        return LocalRulesEvaluationException$PredicateEvaluation.copy(..);
    }

    public final int component1() {
        return ruleIndex;
    }

    public final Throwable component2() {
        return error;
    }

    public final LocalRulesEvaluationException$PredicateEvaluation copy(int p0, Throwable p1) {
        p1.getClass();
        new LocalRulesEvaluationException$PredicateEvaluation(p0, p1);
        return new LocalRulesEvaluationException$PredicateEvaluation(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(ruleIndex, ruleIndex)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(error, error);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final Throwable getError() {
        return error;
    }

    public final int getRuleIndex() {
        return ruleIndex;
    }

    public int hashCode() {
        Integer.hashCode(ruleIndex);
        error.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PredicateEvaluation(ruleIndex=");
        new StringBuilder(..).append(ruleIndex);
        new StringBuilder(..).append(", error=");
        new StringBuilder(..).append(error);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.LocalRulesEvaluator$match$1
// ============================================================
package com.revenuecat.purchases.common.localrules;

final class LocalRulesEvaluator$match$1 extends ContinuationImpl {
    int label;
    Object result;
    final LocalRulesEvaluator this$0;

    public LocalRulesEvaluator$match$1(LocalRulesEvaluator p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.match-0E7RQCE(0, 0, this);
        if (if-ne(LocalRulesEvaluator.match-0E7RQCE(..), CoroutineSingletons.d)) goto L_15;
        return LocalRulesEvaluator.match-0E7RQCE(..);
      L_15:
        Result.a(LocalRulesEvaluator.match-0E7RQCE(..));
        return Result.a(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.LocalRulesEvaluator$match$2
// ============================================================
package com.revenuecat.purchases.common.localrules;

final class LocalRulesEvaluator$match$2 extends SuspendLambda {
    Object L$0;
    int label;

    public LocalRulesEvaluator$match$2(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new LocalRulesEvaluator$match$2(p1);
        L$0 = p0;
        return new LocalRulesEvaluator$match$2(..);
    }

    public final Object invoke(LocalRule p0, nv0 p1) {
        LocalRulesEvaluator$match$2.create(p0, p1);
        LocalRulesEvaluator$match$2.invokeSuspend(Unit.a);
        return LocalRulesEvaluator$match$2.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        LocalRulesEvaluator$match$2.invoke(p0, p1);
        return LocalRulesEvaluator$match$2.invoke(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_18;
        b.b(p0);
        L$0.getPredicate();
        Result.a(LocalRule.getPredicate(..));
        return Result.a(..);
      L_18:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.LocalRulesEvaluator$match$3
// ============================================================
package com.revenuecat.purchases.common.localrules;

final class LocalRulesEvaluator$match$3 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    Object result;
    final LocalRulesEvaluator this$0;

    public LocalRulesEvaluator$match$3(LocalRulesEvaluator p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.match-BWLJW6A(0, 0, 0, this);
        if (if-ne(LocalRulesEvaluator.match-BWLJW6A(..), CoroutineSingletons.d)) goto L_15;
        return LocalRulesEvaluator.match-BWLJW6A(..);
      L_15:
        Result.a(LocalRulesEvaluator.match-BWLJW6A(..));
        return Result.a(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.RulesDimensionResolutionException$ConflictingDimension
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class RulesDimensionResolutionException$ConflictingDimension extends RulesDimensionResolutionException {
    private final String path;

    public RulesDimensionResolutionException$ConflictingDimension(String p0) {
        p0.getClass();
        new StringBuilder("two dimension providers supplied '");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(39);
        new StringBuilder(..).toString();
        new RulesDimensionResolutionException(StringBuilder.toString(..), 0);
        path = p0;
        return;
    }

    public static RulesDimensionResolutionException$ConflictingDimension copy$default(RulesDimensionResolutionException$ConflictingDimension p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(path);
        return RulesDimensionResolutionException$ConflictingDimension.copy(..);
    }

    public final String component1() {
        return path;
    }

    public final RulesDimensionResolutionException$ConflictingDimension copy(String p0) {
        p0.getClass();
        new RulesDimensionResolutionException$ConflictingDimension(p0);
        return new RulesDimensionResolutionException$ConflictingDimension(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(path, path);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getPath() {
        return path;
    }

    public int hashCode() {
        path.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ConflictingDimension(path=");
        sx2.r(new StringBuilder(..), path, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.RulesDimensionResolutionException$ProviderFailed
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class RulesDimensionResolutionException$ProviderFailed extends RulesDimensionResolutionException {
    private final RulesDimensionNamespace namespace;
    private final String reason;

    public RulesDimensionResolutionException$ProviderFailed(RulesDimensionNamespace p0, String p1) {
        p0.getClass();
        p1.getClass();
        new StringBuilder("dimension provider '");
        p0.getKey();
        new StringBuilder(..).append(RulesDimensionNamespace.getKey(..));
        new StringBuilder(..).append("' failed: ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).toString();
        new RulesDimensionResolutionException(StringBuilder.toString(..), 0);
        namespace = p0;
        reason = p1;
        return;
    }

    public static RulesDimensionResolutionException$ProviderFailed copy$default(RulesDimensionResolutionException$ProviderFailed p0, RulesDimensionNamespace p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(namespace, reason);
        return RulesDimensionResolutionException$ProviderFailed.copy(..);
    }

    public final RulesDimensionNamespace component1() {
        return namespace;
    }

    public final String component2() {
        return reason;
    }

    public final RulesDimensionResolutionException$ProviderFailed copy(RulesDimensionNamespace p0, String p1) {
        p0.getClass();
        p1.getClass();
        new RulesDimensionResolutionException$ProviderFailed(p0, p1);
        return new RulesDimensionResolutionException$ProviderFailed(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(namespace, namespace)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(reason, reason);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final RulesDimensionNamespace getNamespace() {
        return namespace;
    }

    public final String getReason() {
        return reason;
    }

    public int hashCode() {
        namespace.hashCode();
        reason.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ProviderFailed(namespace=");
        new StringBuilder(..).append(namespace);
        new StringBuilder(..).append(", reason=");
        sx2.r(new StringBuilder(..), reason, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.RulesDimensionResolver$snapshot$1
// ============================================================
package com.revenuecat.purchases.common.localrules;

final class RulesDimensionResolver$snapshot$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    Object result;
    final RulesDimensionResolver this$0;

    public RulesDimensionResolver$snapshot$1(RulesDimensionResolver p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.snapshot-gIAlu-s(0, this);
        if (if-ne(RulesDimensionResolver.snapshot-gIAlu-s(..), CoroutineSingletons.d)) goto L_15;
        return RulesDimensionResolver.snapshot-gIAlu-s(..);
      L_15:
        Result.a(RulesDimensionResolver.snapshot-gIAlu-s(..));
        return Result.a(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.RulesDimensionValue$BoolValue
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class RulesDimensionValue$BoolValue extends RulesDimensionValue {
    private final boolean value;

    public RulesDimensionValue$BoolValue(boolean p0) {
        new RulesDimensionValue(0);
        value = p0;
        return;
    }

    public static RulesDimensionValue$BoolValue copy$default(RulesDimensionValue$BoolValue p0, boolean p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(value);
        return RulesDimensionValue$BoolValue.copy(..);
    }

    public final boolean component1() {
        return value;
    }

    public final RulesDimensionValue$BoolValue copy(boolean p0) {
        new RulesDimensionValue$BoolValue(p0);
        return new RulesDimensionValue$BoolValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(value, value)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public final boolean getValue() {
        return value;
    }

    public int hashCode() {
        Boolean.hashCode(value);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("BoolValue(value=");
        sx2.s(new StringBuilder(..), value, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.RulesDimensionValue$DateValue
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class RulesDimensionValue$DateValue extends RulesDimensionValue {
    private final Date value;

    public RulesDimensionValue$DateValue(Date p0) {
        p0.getClass();
        new RulesDimensionValue(0);
        value = p0;
        return;
    }

    public static RulesDimensionValue$DateValue copy$default(RulesDimensionValue$DateValue p0, Date p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(value);
        return RulesDimensionValue$DateValue.copy(..);
    }

    public final Date component1() {
        return value;
    }

    public final RulesDimensionValue$DateValue copy(Date p0) {
        p0.getClass();
        new RulesDimensionValue$DateValue(p0);
        return new RulesDimensionValue$DateValue(..);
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

    public final Date getValue() {
        return value;
    }

    public int hashCode() {
        Date.hashCode();
        return Date.hashCode(..);
    }

    public String toString() {
        new StringBuilder("DateValue(value=");
        new StringBuilder(..).append(value);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.RulesDimensionValue$DoubleValue
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class RulesDimensionValue$DoubleValue extends RulesDimensionValue {
    private final double value;

    public RulesDimensionValue$DoubleValue(double p0) {
        new RulesDimensionValue(0);
        value = p0;
        return;
    }

    public static RulesDimensionValue$DoubleValue copy$default(RulesDimensionValue$DoubleValue p0, double p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(value, v2);
        return RulesDimensionValue$DoubleValue.copy(..);
    }

    public final double component1() {
        return value;
    }

    public final RulesDimensionValue$DoubleValue copy(double p0) {
        new RulesDimensionValue$DoubleValue(p0, v2);
        return new RulesDimensionValue$DoubleValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Double.compare(value, v4, value, p0);
        if (if-eqz(Double.compare(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final double getValue() {
        return value;
    }

    public int hashCode() {
        Double.hashCode(value, v1);
        return Double.hashCode(..);
    }

    public String toString() {
        new StringBuilder("DoubleValue(value=");
        new StringBuilder(..).append(value, v2);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.RulesDimensionValue$IntValue
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class RulesDimensionValue$IntValue extends RulesDimensionValue {
    private final long value;

    public RulesDimensionValue$IntValue(long p0) {
        new RulesDimensionValue(0);
        value = p0;
        return;
    }

    public static RulesDimensionValue$IntValue copy$default(RulesDimensionValue$IntValue p0, long p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(value, v2);
        return RulesDimensionValue$IntValue.copy(..);
    }

    public final long component1() {
        return value;
    }

    public final RulesDimensionValue$IntValue copy(long p0) {
        new RulesDimensionValue$IntValue(p0, v2);
        return new RulesDimensionValue$IntValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eqz(value)) goto L_15;
        return 0;
      L_15:
        return 1;
    }

    public final long getValue() {
        return value;
    }

    public int hashCode() {
        Long.hashCode(value, v1);
        return Long.hashCode(..);
    }

    public String toString() {
        new StringBuilder("IntValue(value=");
        new StringBuilder(..).append(value, v2);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.RulesDimensionValue$ObjectListValue
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class RulesDimensionValue$ObjectListValue extends RulesDimensionValue {
    private final List value;

    public RulesDimensionValue$ObjectListValue(List p0) {
        p0.getClass();
        new RulesDimensionValue(0);
        value = p0;
        return;
    }

    public static RulesDimensionValue$ObjectListValue copy$default(RulesDimensionValue$ObjectListValue p0, List p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(value);
        return RulesDimensionValue$ObjectListValue.copy(..);
    }

    public final List component1() {
        return value;
    }

    public final RulesDimensionValue$ObjectListValue copy(List p0) {
        p0.getClass();
        new RulesDimensionValue$ObjectListValue(p0);
        return new RulesDimensionValue$ObjectListValue(..);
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

    public final List getValue() {
        return value;
    }

    public int hashCode() {
        Object.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ObjectListValue(value=");
        db0.q(new StringBuilder(..), value, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.RulesDimensionValue$ObjectValue
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class RulesDimensionValue$ObjectValue extends RulesDimensionValue {
    private final Map value;

    public RulesDimensionValue$ObjectValue(Map p0) {
        p0.getClass();
        new RulesDimensionValue(0);
        value = p0;
        return;
    }

    public static RulesDimensionValue$ObjectValue copy$default(RulesDimensionValue$ObjectValue p0, Map p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(value);
        return RulesDimensionValue$ObjectValue.copy(..);
    }

    public final Map component1() {
        return value;
    }

    public final RulesDimensionValue$ObjectValue copy(Map p0) {
        p0.getClass();
        new RulesDimensionValue$ObjectValue(p0);
        return new RulesDimensionValue$ObjectValue(..);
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

    public final Map getValue() {
        return value;
    }

    public int hashCode() {
        Object.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ObjectValue(value=");
        xp5.o(new StringBuilder(..), value, 41);
        return xp5.o(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.RulesDimensionValue$StringValue
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class RulesDimensionValue$StringValue extends RulesDimensionValue {
    private final String value;

    public RulesDimensionValue$StringValue(String p0) {
        p0.getClass();
        new RulesDimensionValue(0);
        value = p0;
        return;
    }

    public static RulesDimensionValue$StringValue copy$default(RulesDimensionValue$StringValue p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(value);
        return RulesDimensionValue$StringValue.copy(..);
    }

    public final String component1() {
        return value;
    }

    public final RulesDimensionValue$StringValue copy(String p0) {
        p0.getClass();
        new RulesDimensionValue$StringValue(p0);
        return new RulesDimensionValue$StringValue(..);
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

    public final String getValue() {
        return value;
    }

    public int hashCode() {
        String.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("StringValue(value=");
        sx2.r(new StringBuilder(..), value, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.StoreDimensionProvider$Companion
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class StoreDimensionProvider$Companion {
    private StoreDimensionProvider$Companion() {
        new Object();
        return;
    }

    public StoreDimensionProvider$Companion(DefaultConstructorMarker p0) {
        new StoreDimensionProvider$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.StoreDimensionProvider$dimensions$1
// ============================================================
package com.revenuecat.purchases.common.localrules;

final class StoreDimensionProvider$dimensions$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final StoreDimensionProvider this$0;

    public StoreDimensionProvider$dimensions$1(StoreDimensionProvider p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.dimensions(0, this);
        return StoreDimensionProvider.dimensions(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.localrules.SubscriberAttributesDimensionProvider$Companion
// ============================================================
package com.revenuecat.purchases.common.localrules;

public final class SubscriberAttributesDimensionProvider$Companion {
    private SubscriberAttributesDimensionProvider$Companion() {
        new Object();
        return;
    }

    public SubscriberAttributesDimensionProvider$Companion(DefaultConstructorMarker p0) {
        new SubscriberAttributesDimensionProvider$Companion();
        return;
    }

}

