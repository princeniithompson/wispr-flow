// Package bundle: com.revenuecat.purchases.rules.customoperators (10 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.rules.customoperators.CaseOperators
// ============================================================
package com.revenuecat.purchases.rules.customoperators;

public final class CaseOperators {
    public static final CaseOperators INSTANCE;

    static <clinit>() {
        new CaseOperators();
        INSTANCE = new CaseOperators(..);
        return;
    }

    private CaseOperators() {
        new Object();
        return;
    }

    private final String stringArgument(Value p0, Scope p1, String p2) {
        Operators.INSTANCE.firstArgEvaluated(p0, p1);
        if (if-eqz(p0)) goto L_11;
        Operators.firstArgEvaluated(..).getValue();
        return Value$StringValue.getValue(..);
      L_11:
        new StringBuilder("operator '");
        new StringBuilder(..).append(p2);
        new StringBuilder(..).append("' expected string, got ");
        new StringBuilder(..).append(Value$StringValue.getValue(..));
        new StringBuilder(..).toString();
        new RulesEngine$EvaluationException$TypeMismatch(StringBuilder.toString(..));
        throw new RulesEngine$EvaluationException$TypeMismatch(..);
    }

    public final Value opLower(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        CaseOperators.stringArgument(p0, p1, "rc.lower");
        CaseOperators.stringArgument(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        new Value$StringValue(String.toLowerCase(..));
        return new Value$StringValue(..);
    }

    public final Value opUpper(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        CaseOperators.stringArgument(p0, p1, "rc.upper");
        CaseOperators.stringArgument(..).toUpperCase(Locale.ROOT);
        String.toUpperCase(..).getClass();
        new Value$StringValue(String.toUpperCase(..));
        return new Value$StringValue(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.customoperators.CustomOperators
// ============================================================
package com.revenuecat.purchases.rules.customoperators;

public final class CustomOperators {
    public static final CustomOperators INSTANCE;

    static <clinit>() {
        new CustomOperators();
        INSTANCE = new CustomOperators(..);
        return;
    }

    private CustomOperators() {
        new Object();
        return;
    }

    public final Value dispatch(String p0, Value p1, Scope p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.hashCode();
        p0.equals("rc.length");
        if (if-eqz(String.equals(..))) goto L_8a;
        LengthOperator.INSTANCE.opLength(p1, p2);
        return LengthOperator.opLength(..);
        p0.equals("rc.entries");
        if (if-eqz(String.equals(..))) goto L_8a;
        EntriesOperators.INSTANCE.opEntries(p1, p2);
        return EntriesOperators.opEntries(..);
        p0.equals("rc.semverCompare");
        if (if-eqz(String.equals(..))) goto L_8a;
        SemverOperator.INSTANCE.opSemverCompare(p1, p2);
        return SemverOperator.opSemverCompare(..);
        p0.equals("rc.rootVar");
        if (if-eqz(String.equals(..))) goto L_8a;
        RootVarOperator.INSTANCE.opRootVar(p1, p2);
        return RootVarOperator.opRootVar(..);
        p0.equals("rc.upper");
        if (if-eqz(String.equals(..))) goto L_8a;
        CaseOperators.INSTANCE.opUpper(p1, p2);
        return CaseOperators.opUpper(..);
        p0.equals("rc.split");
        if (if-eqz(String.equals(..))) goto L_8a;
        SplitOperator.INSTANCE.opSplit(p1, p2);
        return SplitOperator.opSplit(..);
        p0.equals("rc.lower");
        if (if-eqz(String.equals(..))) goto L_8a;
        CaseOperators.INSTANCE.opLower(p1, p2);
        return CaseOperators.opLower(..);
        p0.equals("rc.fromEntries");
        if (if-eqz(String.equals(..))) goto L_8a;
        EntriesOperators.INSTANCE.opFromEntries(p1, p2);
        return EntriesOperators.opFromEntries(..);
      L_8a:
        new RulesEngine$EvaluationException$UnsupportedOperator(p0);
        throw new RulesEngine$EvaluationException$UnsupportedOperator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.customoperators.EntriesOperators
// ============================================================
package com.revenuecat.purchases.rules.customoperators;

public final class EntriesOperators {
    public static final EntriesOperators INSTANCE;

    static <clinit>() {
        new EntriesOperators();
        INSTANCE = new EntriesOperators(..);
        return;
    }

    private EntriesOperators() {
        new Object();
        return;
    }

    public final Value opEntries(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.firstArgEvaluated(p0, p1);
        if (if-eqz(p0)) goto L_6a;
        Operators.firstArgEvaluated(..).getEntries();
        Value$ObjectValue.getEntries(..).keySet();
        CollectionsKt.h0(Map.keySet(..));
        ok0.p(CollectionsKt.h0(..), 10);
        new ArrayList(ok0.p(..));
        CollectionsKt.h0(..).iterator();
      L_32:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_64;
        Iterable.iterator(..).next();
        new Value$StringValue(Iterator.next(..));
        Operators.firstArgEvaluated(..).getEntries();
        Value$ObjectValue.getEntries(..).get(Iterator.next(..));
        if (if-nez(Map.get(..))) goto L_53;
      L_53:
        b.j(Value$ObjectValue.getEntries(..));
        new Value$ArrayValue(b.j(..));
        new ArrayList(..).add(new Value$ArrayValue(..));
      L_64:
        new Value$ArrayValue(new ArrayList(..));
        return new Value$ArrayValue(..);
      L_6a:
        if (if-eqz(Iterable.iterator(..))) goto L_ba;
        new Value$ArrayValue(..).getItems();
        ok0.p(Value$ArrayValue.getItems(..), b.j(..));
        new ArrayList(ok0.p(..));
        Value$ArrayValue.getItems(..).iterator();
      L_83:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_b4;
        Iterable.iterator(..).next();
        if (if-ltz(0)) goto L_b0;
        String.valueOf(0);
        new Value$StringValue(String.valueOf(..));
        b.j(String.valueOf(..));
        new Value$ArrayValue(b.j(..));
        new ArrayList(..).add(new Value$ArrayValue(..));
      L_b0:
        b.o();
        throw 0;
      L_b4:
        new Value$ArrayValue(new ArrayList(..));
        return new Value$ArrayValue(..);
      L_ba:
        ra0.i(new Value$ArrayValue(..), "operator 'rc.entries' expected object or array, got ");
        return 0;
    }

    public final Value opFromEntries(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.firstArgEvaluated(p0, p1);
        if (if-eqz(p0)) goto L_66;
        new LinkedHashMap();
        Operators.firstArgEvaluated(..).getItems();
        Value$ArrayValue.getItems(..).iterator();
      L_20:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_60;
        List.iterator(..).next();
        if (if-eqz(v1)) goto L_5a;
        Iterator.next(..).getItems();
        Value$ArrayValue.getItems(..).size();
        if (if-ne(List.size(..), 2)) goto L_5a;
        Iterator.next(..).getItems();
        Value$ArrayValue.getItems(..).get(0);
        ValueKt.jsString(List.get(..));
        Iterator.next(..).getItems();
        Value$ArrayValue.getItems(..).get(1);
        new LinkedHashMap(..).put(ValueKt.jsString(..), List.get(..));
      L_5a:
        ra0.i(ValueKt.jsString(..), "operator 'rc.fromEntries' expected a two-element [key, value] entry, got ");
        return 0;
      L_60:
        new Value$ObjectValue(new LinkedHashMap(..));
        return new Value$ObjectValue(..);
      L_66:
        ra0.i(new Value$ObjectValue(..), "operator 'rc.fromEntries' expected array, got ");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.customoperators.LengthOperator
// ============================================================
package com.revenuecat.purchases.rules.customoperators;

public final class LengthOperator {
    public static final LengthOperator INSTANCE;

    static <clinit>() {
        new LengthOperator();
        INSTANCE = new LengthOperator(..);
        return;
    }

    private LengthOperator() {
        new Object();
        return;
    }

    public final Value opLength(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.firstArgEvaluated(p0, p1);
        if (if-eqz(p0)) goto L_21;
        Operators.firstArgEvaluated(..).getValue();
        Value$StringValue.getValue(..).length();
        new Value$IntValue(v0, v1);
        return new Value$IntValue(..);
      L_21:
        if (if-eqz(new Value$IntValue(..))) goto L_36;
        String.length(..).getItems();
        Value$ArrayValue.getItems(..).size();
        new Value$IntValue(v0, v1);
        return new Value$IntValue(..);
      L_36:
        ra0.i(List.size(..), "operator 'rc.length' expected string or array, got ");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.customoperators.RootVarOperator
// ============================================================
package com.revenuecat.purchases.rules.customoperators;

public final class RootVarOperator {
    public static final RootVarOperator INSTANCE;

    static <clinit>() {
        new RootVarOperator();
        INSTANCE = new RootVarOperator(..);
        return;
    }

    private RootVarOperator() {
        new Object();
        return;
    }

    public final Value opRootVar(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        p1.getRoot();
        AccessorOperators.INSTANCE.resolveVar(p0, Scope.getRoot(..), p1, "rc.rootVar");
        return AccessorOperators.resolveVar(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.customoperators.SemanticVersion
// ============================================================
package com.revenuecat.purchases.rules.customoperators;

final class SemanticVersion {
    public static final SemanticVersion$Companion Companion;
    private final List core;
    private final List prerelease;

    static <clinit>() {
        new SemanticVersion$Companion(0);
        Companion = new SemanticVersion$Companion(..);
        return;
    }

    public SemanticVersion(List p0, List p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        core = p0;
        prerelease = p1;
        return;
    }

    public final int compare(SemanticVersion p0) {
        p0.getClass();
        CollectionsKt.s0(core, core);
        CollectionsKt.s0(..).iterator();
      L_f:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_32;
        ArrayList.iterator(..).next();
        d.longValue();
        e.longValue();
        if (if-eqz(e)) goto L_f;
        if (if-gez(e)) goto L_4c;
      L_32:
        prerelease.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_44;
        prerelease.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_44;
        return 0;
      L_44:
        prerelease.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_4e;
      L_4c:
        return 1;
      L_4e:
        prerelease.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_58;
      L_56:
        return -1;
      L_58:
        SemanticVersion$Companion.access$comparePrerelease(SemanticVersion.Companion, prerelease, prerelease);
        return SemanticVersion$Companion.access$comparePrerelease(..);
    }

    public final List getCore() {
        return core;
    }

    public final List getPrerelease() {
        return prerelease;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.customoperators.SemverOperator
// ============================================================
package com.revenuecat.purchases.rules.customoperators;

public final class SemverOperator {
    private static final int ARGUMENT_COUNT = 2;
    public static final SemverOperator INSTANCE;

    static <clinit>() {
        new SemverOperator();
        INSTANCE = new SemverOperator(..);
        return;
    }

    private SemverOperator() {
        new Object();
        return;
    }

    public final Value opSemverCompare(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.evalArgs(p0, p1);
        Operators.evalArgs(..).size();
        if (if-ne(List.size(..), 2)) goto L_36;
        Operators.evalArgs(..).get(0);
        SemanticVersion.Companion.parse(List.get(..));
        Operators.evalArgs(..).get(1);
        SemanticVersion.Companion.parse(List.get(..));
        SemanticVersion$Companion.parse(..).compare(SemanticVersion$Companion.parse(..));
        new Value$IntValue(1, v1);
        return new Value$IntValue(..);
      L_36:
        SemanticVersion.compare(..).size();
        new StringBuilder("operator 'rc.semverCompare' expects 2 arguments, got ");
        new StringBuilder(..).append(List.size(..));
        new StringBuilder(..).toString();
        new RulesEngine$EvaluationException$TypeMismatch(StringBuilder.toString(..));
        throw new RulesEngine$EvaluationException$TypeMismatch(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.customoperators.SemverOperatorKt
// ============================================================
package com.revenuecat.purchases.rules.customoperators;

public final class SemverOperatorKt {
    private static final int CORE_COMPONENTS = 3;
    private static final String OPERATOR_NAME = "rc.semverCompare";

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.customoperators.SplitOperator
// ============================================================
package com.revenuecat.purchases.rules.customoperators;

public final class SplitOperator {
    private static final int ARGUMENT_COUNT = 2;
    public static final SplitOperator INSTANCE;

    static <clinit>() {
        new SplitOperator();
        INSTANCE = new SplitOperator(..);
        return;
    }

    private SplitOperator() {
        new Object();
        return;
    }

    public final Value opSplit(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.evalArgs(p0, p1);
        Operators.evalArgs(..).size();
        if (if-ne(List.size(..), 2)) goto L_80;
        Operators.evalArgs(..).get(0);
        if (if-eqz(v0)) goto L_7a;
        Operators.evalArgs(..).get(1);
        if (if-eqz(1)) goto L_74;
        List.get(..).getValue();
        Value$StringValue.getValue(..).length();
        if (if-eqz(String.length(..))) goto L_74;
        List.get(..).getValue();
        List.get(..).getValue();
        StringsKt.V(Value$StringValue.getValue(..), v5, 0, 6);
        ok0.p(StringsKt.V(..), 10);
        new ArrayList(ok0.p(..));
        StringsKt.V(..).iterator();
      L_59:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6e;
        Iterable.iterator(..).next();
        new Value$StringValue(Iterator.next(..));
        new ArrayList(..).add(new Value$StringValue(..));
      L_6e:
        new Value$ArrayValue(new ArrayList(..));
        return new Value$ArrayValue(..);
      L_74:
        ra0.i(new Value$ArrayValue(..), "operator 'rc.split' expected a non-empty string separator, got ");
        return 0;
      L_7a:
        ra0.i(Iterator.next(..), "operator 'rc.split' expected a string to split, got ");
        return 0;
      L_80:
        List.size();
        new StringBuilder("operator 'rc.split' expects 2 arguments, got ");
        new StringBuilder(..).append(List.size(..));
        new StringBuilder(..).toString();
        new RulesEngine$EvaluationException$TypeMismatch(StringBuilder.toString(..));
        throw new RulesEngine$EvaluationException$TypeMismatch(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.customoperators.SemanticVersion$Companion
// ============================================================
package com.revenuecat.purchases.rules.customoperators;

public final class SemanticVersion$Companion {
    private SemanticVersion$Companion() {
        new Object();
        return;
    }

    public SemanticVersion$Companion(DefaultConstructorMarker p0) {
        new SemanticVersion$Companion();
        return;
    }

    public static final int access$comparePrerelease(SemanticVersion$Companion p0, List p1, List p2) {
        p0.comparePrerelease(p1, p2);
        return SemanticVersion$Companion.comparePrerelease(..);
    }

    private final int compareIdentifiers(String p0, String p1) {
        SemanticVersion$Companion.numericIdentifier(p0);
        SemanticVersion$Companion.numericIdentifier(p1);
        if (if-eqz(SemanticVersion$Companion.numericIdentifier(..))) goto L_24;
        if (if-eqz(SemanticVersion$Companion.numericIdentifier(..))) goto L_24;
        Object.equals(SemanticVersion$Companion.numericIdentifier(..));
        if (if-eqz(Object.equals(..))) goto L_16;
        return 0;
      L_16:
        Long.longValue();
        Long.longValue();
        if (if-gez(SemanticVersion$Companion.numericIdentifier(..))) goto L_23;
        return -1;
      L_23:
        return 1;
      L_24:
        if (if-eqz(Long.longValue(..))) goto L_27;
        return -1;
      L_27:
        if (if-eqz(SemanticVersion$Companion.numericIdentifier(..))) goto L_2a;
        return 1;
      L_2a:
        Intrinsics.c(Long.longValue(..), p1);
        if (if-eqz(Intrinsics.c(..))) goto L_31;
        return 0;
      L_31:
        Long.longValue(..).compareTo(p1);
        if (if-gez(String.compareTo(..))) goto L_38;
        return -1;
      L_38:
        return 1;
    }

    private final int comparePrerelease(List p0, List p1) {
        CollectionsKt.s0(p0, p1);
        CollectionsKt.s0(..).iterator();
      L_8:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_25;
        ArrayList.iterator(..).next();
        SemanticVersion.Companion.compareIdentifiers(d, e);
        if (if-eqz(SemanticVersion$Companion.compareIdentifiers(..))) goto L_8;
        return SemanticVersion$Companion.compareIdentifiers(..);
      L_25:
        p0.size();
        p1.size();
        if (if-ne(List.size(..), List.size(..))) goto L_31;
        return 0;
      L_31:
        p0.size();
        p1.size();
        if (if-ge(List.size(..), List.size(..))) goto L_3d;
        return -1;
      L_3d:
        return 1;
    }

    private final RulesEngine$EvaluationException$TypeMismatch invalid(String p0) {
        xp5.i(39, "operator 'rc.semverCompare' could not parse version '", p0);
        new RulesEngine$EvaluationException$TypeMismatch(xp5.i(..));
        return new RulesEngine$EvaluationException$TypeMismatch(..);
    }

    private final boolean isIdentifierCharacter(char p0) {
        if (if-gt(97, p0)) goto L_9;
        if (if-ge(p0, 123)) goto L_9;
      L_9:
        if (if-gt(65, p0)) goto L_12;
        if (if-ge(p0, 91)) goto L_12;
      L_12:
        if (if-gt(48, p0)) goto L_1b;
        if (if-ge(p0, 58)) goto L_1b;
      L_1b:
        if (if-ne(p0, 45)) goto L_21;
      L_1f:
        return 1;
      L_21:
        return 0;
    }

    private final Long numericIdentifier(String p0) {
        p0.length();
        if (if-nez(CharSequence.length(..))) goto L_7;
      L_7:
      L_8:
        p0.length();
        if (if-ge(0, CharSequence.length(..))) goto L_1f;
        p0.charAt(0);
        if (if-gt(48, CharSequence.charAt(..))) goto L_1d;
        if (if-ge(CharSequence.charAt(..), 58)) goto L_1d;
      L_1d:
        return 0;
      L_1f:
        StringsKt.g0(p0);
        return StringsKt.g0(..);
    }

    private final List parseCore(String p0, String p1) {
        StringsKt.V(p0, v0, 0, 6);
        StringsKt.V(..).isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_62;
        StringsKt.V(..).size();
        if (if-gt(List.size(..), 3)) goto L_62;
        ok0.p(StringsKt.V(..), 10);
        new ArrayList(ok0.p(..));
        StringsKt.V(..).iterator();
      L_28:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_45;
        Iterable.iterator(..).next();
        SemanticVersion.Companion.numericIdentifier(Iterator.next(..));
        if (if-eqz(SemanticVersion$Companion.numericIdentifier(..))) goto L_40;
        new ArrayList(..).add(SemanticVersion$Companion.numericIdentifier(..));
      L_40:
        SemanticVersion.Companion.invalid(p1);
        throw SemanticVersion$Companion.invalid(..);
      L_45:
        ArrayList.size();
        new ArrayList(3);
      L_4f:
        if (if-ge(0, 3)) goto L_5d;
        Long.valueOf(0L, v4);
        new ArrayList(..).add(Long.valueOf(..));
      L_5d:
        CollectionsKt.Z(new ArrayList(..), SemanticVersion$Companion.invalid(..));
        return CollectionsKt.Z(..);
      L_62:
        CollectionsKt.Z(..).invalid(Long.valueOf(..));
        throw SemanticVersion$Companion.invalid(..);
    }

    private final List parsePrerelease(String p0, String p1) {
        if (if-nez(p0)) goto L_5;
        return EmptyList.d;
      L_5:
        StringsKt.V(p0, v5, 0, 6);
        ok0.p(StringsKt.V(..), 10);
        new ArrayList(ok0.p(..));
        StringsKt.V(..).iterator();
      L_20:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_53;
        Iterable.iterator(..).next();
        Iterator.next(..).length();
        if (if-eqz(String.length(..))) goto L_4c;
      L_35:
        Iterator.next(..).length();
        if (if-ge(0, String.length(..))) goto L_48;
        Iterator.next(..).charAt(0);
        SemanticVersion.Companion.isIdentifierCharacter(String.charAt(..));
        if (if-eqz(SemanticVersion$Companion.isIdentifierCharacter(..))) goto L_4c;
      L_48:
        new ArrayList(..).add(Iterator.next(..));
      L_4c:
        SemanticVersion.Companion.invalid(p1);
        throw SemanticVersion$Companion.invalid(..);
      L_53:
        return new ArrayList(..);
    }

    public final SemanticVersion parse(Value p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_3a;
        p0.getValue();
        StringsKt.c0(Value$StringValue.getValue(..), 43);
        StringsKt.K(StringsKt.c0(..), 45, 0, 6);
        if (if-gez(StringsKt.K(..))) goto L_1f;
      L_1f:
        StringsKt.c0(..).substring(0, StringsKt.K(..));
        StringsKt.c0(..).substring(StringsKt.K(..));
      L_2c:
        SemanticVersion$Companion.parseCore(String.substring(..), Value$StringValue.getValue(..));
        SemanticVersion$Companion.parsePrerelease(String.substring(..), Value$StringValue.getValue(..));
        new SemanticVersion(SemanticVersion$Companion.parseCore(..), SemanticVersion$Companion.parsePrerelease(..));
        return new SemanticVersion(..);
      L_3a:
        ra0.i(Value$StringValue.getValue(..), "operator 'rc.semverCompare' expected version strings, got ");
        return String.substring(..);
    }

}

