// Package bundle: com.revenuecat.purchases.rules.operators (14 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.rules.operators.AccessorOperators
// ============================================================
package com.revenuecat.purchases.rules.operators;

public final class AccessorOperators {
    public static final AccessorOperators INSTANCE;

    static <clinit>() {
        new AccessorOperators();
        INSTANCE = new AccessorOperators(..);
        return;
    }

    private AccessorOperators() {
        new Object();
        return;
    }

    private final boolean isMissing(Value p0) {
        if (if-nez(p0)) goto L_5;
      L_5:
        p0.equals(Value$Null.INSTANCE);
      L_b:
        if (if-eqz(Object.equals(..))) goto L_e;
        return 1;
      L_e:
        if (if-eqz(Object.equals(..))) goto L_20;
        p0.getValue();
        Value$StringValue.getValue(..).length();
        if (if-nez(CharSequence.length(..))) goto L_20;
        return 1;
      L_20:
        return 0;
    }

    private final List jsDotSplit(String p0) {
        p0.length();
        if (if-nez(CharSequence.length(..))) goto L_d;
        a.c("");
        return a.c(..);
      L_d:
        new ArrayList();
        p0.length();
      L_18:
        if (if-ge(0, CharSequence.length(..))) goto L_2e;
        p0.charAt(0);
        if (if-ne(String.charAt(..), 46)) goto L_2b;
        p0.substring(0, 0);
        new ArrayList(..).add(String.substring(..));
      L_2b:
      L_2e:
        p0.substring(String.substring(..));
        new ArrayList(..).add(String.substring(..));
        return new ArrayList(..);
    }

    private final String keyAsPath(Value p0) {
        if (if-nez(this)) goto L_e;
        if (if-eqz(this)) goto L_9;
      L_9:
        ValueKt.jsString(p0);
        return ValueKt.jsString(..);
      L_e:
        return 0;
    }

    private final Value lookupPath(Value p0, String p1) {
        AccessorOperators.jsDotSplit(p1);
        AccessorOperators.jsDotSplit(..).iterator();
      L_8:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_51;
        List.iterator(..).next();
        if (if-eqz(v0)) goto L_28;
        p0.getEntries();
        Value$ObjectValue.getEntries(..).get(Iterator.next(..));
        if (if-nez(Map.get(..))) goto L_8;
        return 0;
      L_28:
        if (if-eqz(v0)) goto L_50;
        StringsKt.toIntOrNull(Iterator.next(..));
        if (if-eqz(StringsKt.toIntOrNull(..))) goto L_50;
        StringsKt.toIntOrNull(..).intValue();
        if (if-ltz(Integer.intValue(..))) goto L_50;
        Map.get(..).getItems();
        Value$ArrayValue.getItems(..).size();
        if (if-lt(Integer.intValue(..), List.size(..))) goto L_45;
      L_45:
        Map.get(..).getItems();
        Value$ArrayValue.getItems(..).get(Integer.intValue(..));
      L_50:
        return 0;
      L_51:
        return List.get(..);
    }

    private final Value lookupVar(Value p0, String p1) {
        p1.length();
        if (if-nez(CharSequence.length(..))) goto L_7;
        return p0;
      L_7:
        AccessorOperators.lookupPath(p0, p1);
        return AccessorOperators.lookupPath(..);
    }

    private final Pair parseVarArrayArgs(List p0, String p1) {
        CollectionsKt.firstOrNull(p0);
        AccessorOperators.pathSegment(CollectionsKt.firstOrNull(..));
        p0.size();
        if (if-lt(List.size(..), 2)) goto L_19;
        p0.get(1);
      L_19:
      L_1a:
        p0.size();
        if (if-le(List.size(..), 2)) goto L_40;
        RulesEngine.INSTANCE.getLogger$purchases_defaultsRelease();
        db0.s(p1, ": ignoring ");
        p0.size();
        db0.s(..).append(List.size(..));
        db0.s(..).append(" extra arg(s); expected [path] or [path, default]");
        db0.s(..).toString();
        RulesEngineLogger.warn(StringBuilder.toString(..));
      L_40:
        new Pair(AccessorOperators.pathSegment(..), 0);
        return new Pair(..);
    }

    private final String pathSegment(Value p0) {
        if (if-nez(p0)) goto L_5;
      L_5:
        p0.equals(Value$Null.INSTANCE);
      L_b:
        if (if-eqz(Object.equals(..))) goto L_e;
      L_e:
        Intrinsics.c(p0, Value$Undefined.INSTANCE);
      L_14:
        if (if-eqz(Intrinsics.c(..))) goto L_19;
        return "";
      L_19:
        ValueKt.jsString(p0);
        return ValueKt.jsString(..);
    }

    private final Pair resolveVarArgs(Value p0, Scope p1, String p2) {
        if (if-eqz(v0)) goto L_34;
        p0.getItems();
        ok0.p(Value$ArrayValue.getItems(..), 10);
        new ArrayList(ok0.p(..));
        Value$ArrayValue.getItems(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2f;
        Iterable.iterator(..).next();
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(Iterator.next(..), p1);
        new ArrayList(..).add(Evaluator.evaluateValue$purchases_defaultsRelease(..));
      L_2f:
        AccessorOperators.parseVarArrayArgs(new ArrayList(..), p2);
        return AccessorOperators.parseVarArrayArgs(..);
      L_34:
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(Iterable.iterator(..), p1);
        AccessorOperators.pathSegment(Evaluator.evaluateValue$purchases_defaultsRelease(..));
        new Pair(AccessorOperators.pathSegment(..), 0);
        return new Pair(..);
    }

    private final Value varLookup(Value p0, String p1) {
        AccessorOperators.lookupVar(p0, p1);
        if (if-nez(AccessorOperators.lookupVar(..))) goto L_8;
      L_8:
        return Value$Null.INSTANCE;
    }

    public final Value opMissing(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(v0)) goto L_35;
        p0.getItems();
        ok0.p(Value$ArrayValue.getItems(..), 10);
        new ArrayList(ok0.p(..));
        Value$ArrayValue.getItems(..).iterator();
      L_1f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3f;
        Iterable.iterator(..).next();
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(Iterator.next(..), p1);
        new ArrayList(..).add(Evaluator.evaluateValue$purchases_defaultsRelease(..));
      L_35:
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(Iterable.iterator(..), p1);
        a.c(Evaluator.evaluateValue$purchases_defaultsRelease(..));
      L_3f:
        CollectionsKt.firstOrNull(a.c(..));
        if (if-eqz(Evaluator.evaluateValue$purchases_defaultsRelease(..))) goto L_4f;
        CollectionsKt.firstOrNull(..).getItems();
      L_4f:
        new ArrayList();
        Value$ArrayValue.getItems(..).iterator();
      L_58:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_82;
        List.iterator(..).next();
        AccessorOperators.keyAsPath(Iterator.next(..));
        if (if-nez(AccessorOperators.keyAsPath(..))) goto L_6b;
      L_6b:
        p1.getCurrent();
        AccessorOperators.varLookup(Scope.getCurrent(..), AccessorOperators.keyAsPath(..));
        AccessorOperators.isMissing(AccessorOperators.varLookup(..));
        if (if-eqz(AccessorOperators.isMissing(..))) goto L_58;
        new Value$StringValue(AccessorOperators.keyAsPath(..));
        new ArrayList(..).add(new Value$StringValue(..));
      L_82:
        new Value$ArrayValue(new ArrayList(..));
        return new Value$ArrayValue(..);
    }

    public final Value opMissingSome(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.evalArgs(p0, p1);
        Operators.evalArgs(..).size();
        if (if-ne(List.size(..), 2)) goto L_ad;
        Operators.evalArgs(..).get(0);
        Operators.evalArgs(..).get(1);
        if (if-eqz(v2)) goto L_3a;
        List.get(..).getItems();
        List.get(..).getItems();
        Value$ArrayValue.getItems(..).size();
        Long.valueOf(v4, v5);
      L_3a:
        if (if-eqz(v2)) goto L_5b;
        Long.valueOf(..).getValue();
        new Value$StringValue(Value$StringValue.getValue(..));
        a.c(new Value$StringValue(..));
        Long.valueOf(..).getValue();
        Value$StringValue.getValue(..).length();
        Long.valueOf(v4, v5);
      L_5b:
        Intrinsics.c(Long.valueOf(..), Value$Null.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_64;
      L_64:
        Intrinsics.c(Long.valueOf(..), Value$Undefined.INSTANCE);
      L_6a:
        if (if-eqz(Intrinsics.c(..))) goto L_a7;
      L_6f:
        ValueKt.jsToNumber(List.get(..));
        new Value$ArrayValue(EmptyList.d);
        AccessorOperators.opMissing(new Value$ArrayValue(..), p1);
        if (if-eqz(p1)) goto L_83;
      L_83:
        if (if-eqz(AccessorOperators.opMissing(..))) goto L_91;
        AccessorOperators.opMissing(..).getItems();
        if (if-eqz(Value$ArrayValue.getItems(..))) goto L_91;
        Value$ArrayValue.getItems(..).size();
      L_91:
      L_93:
        if (if-eqz(0)) goto L_a6;
        0.longValue();
        if (if-ltz(Long.longValue(..))) goto L_a6;
        new Value$ArrayValue(EmptyList.d);
      L_a6:
        return new Value$ArrayValue(..);
      L_a7:
        ra0.i(EmptyList.d, "operator 'missing_some': second argument must be array-like, got ");
        return AccessorOperators.opMissing(..);
      L_ad:
        EmptyList.d.size();
        new StringBuilder("operator 'missing_some' expects 2 arguments, got ");
        new StringBuilder(..).append(List.size(..));
        new StringBuilder(..).toString();
        new RulesEngine$EvaluationException$TypeMismatch(StringBuilder.toString(..));
        throw new RulesEngine$EvaluationException$TypeMismatch(..);
    }

    public final Value opVar(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        p1.getCurrent();
        AccessorOperators.resolveVar(p0, Scope.getCurrent(..), p1, "var");
        return AccessorOperators.resolveVar(..);
    }

    public final Value resolveVar(Value p0, Value p1, Scope p2, String p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        AccessorOperators.resolveVarArgs(p0, p2, p3);
        AccessorOperators.lookupVar(p1, d);
        if (if-eqz(AccessorOperators.lookupVar(..))) goto L_1f;
        return AccessorOperators.lookupVar(..);
      L_1f:
        if (if-eqz(AccessorOperators.lookupVar(..))) goto L_26;
        return Value$Null.INSTANCE;
      L_26:
        if (if-eqz(e)) goto L_29;
        return e;
      L_29:
        new RulesEngine$EvaluationException$UnresolvedVariable(d);
        throw new RulesEngine$EvaluationException$UnresolvedVariable(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.operators.ArithmeticOperators
// ============================================================
package com.revenuecat.purchases.rules.operators;

public final class ArithmeticOperators {
    public static final ArithmeticOperators INSTANCE;

    static <clinit>() {
        new ArithmeticOperators();
        INSTANCE = new ArithmeticOperators(..);
        return;
    }

    private ArithmeticOperators() {
        new Object();
        return;
    }

    private final double asDouble(Value p0) {
        p0.toNumberOrNull$purchases_defaultsRelease();
        if (if-eqz(Value.toNumberOrNull$purchases_defaultsRelease(..))) goto L_b;
        Double.doubleValue();
        return Double.doubleValue(..);
      L_b:
        return Color(0x7FF80000);
    }

    private final Pair evalDivisorPair(Value p0, Scope p1) {
        Operators.INSTANCE.evalArgs(p0, p1);
        CollectionsKt.firstOrNull(Operators.evalArgs(..));
        if (if-eqz(CollectionsKt.firstOrNull(..))) goto L_15;
        ArithmeticOperators.asDouble(CollectionsKt.firstOrNull(..));
      L_15:
      L_16:
        Operators.evalArgs(..).size();
        if (if-lt(List.size(..), 2)) goto L_28;
        Operators.evalArgs(..).get(1);
        ArithmeticOperators.asDouble(List.get(..));
      L_28:
        Double.valueOf(Color(0x7FF80000), v3);
        Double.valueOf(ArithmeticOperators.asDouble(..), v1);
        new Pair(Double.valueOf(..), Double.valueOf(..));
        return new Pair(..);
    }

    public final Value opAdd(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.evalArgs(p0, p1);
        Operators.evalArgs(..).iterator();
      L_12:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_24;
        Iterable.iterator(..).next();
        ValueKt.jsParseFloat(Iterator.next(..));
      L_24:
        new Value$FloatValue(0L, p1);
        return new Value$FloatValue(..);
    }

    public final Value opDiv(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        ArithmeticOperators.evalDivisorPair(p0, p1);
        d.doubleValue();
        e.doubleValue();
        new Value$FloatValue(Number.doubleValue(..), p1);
        return new Value$FloatValue(..);
    }

    public final Value opMod(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        ArithmeticOperators.evalDivisorPair(p0, p1);
        d.doubleValue();
        e.doubleValue();
        new Value$FloatValue(Number.doubleValue(..), p1);
        return new Value$FloatValue(..);
    }

    public final Value opMul(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.evalArgs(p0, p1);
        CollectionsKt.firstOrNull(Operators.evalArgs(..));
        if (if-eqz(CollectionsKt.firstOrNull(..))) goto L_40;
        Operators.evalArgs(..).size();
        if (if-gt(List.size(..), 1)) goto L_1c;
        return CollectionsKt.firstOrNull(..);
      L_1c:
        CollectionsKt.I(1, Operators.evalArgs(..));
        ValueKt.jsParseFloat(CollectionsKt.firstOrNull(..));
        CollectionsKt.I(..).iterator();
      L_28:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3a;
        Iterable.iterator(..).next();
        ValueKt.jsParseFloat(Iterator.next(..));
      L_3a:
        new Value$FloatValue(ValueKt.jsParseFloat(..), List.size(..));
        return new Value$FloatValue(..);
      L_40:
        new RulesEngine$EvaluationException$TypeMismatch("operator '*' requires at least 1 argument");
        throw new RulesEngine$EvaluationException$TypeMismatch(..);
    }

    public final Value opSub(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.evalArgs(p0, p1);
        CollectionsKt.firstOrNull(Operators.evalArgs(..));
        if (if-eqz(CollectionsKt.firstOrNull(..))) goto L_19;
        ArithmeticOperators.asDouble(CollectionsKt.firstOrNull(..));
      L_19:
      L_1b:
        Operators.evalArgs(..).size();
        if (if-lt(List.size(..), 2)) goto L_34;
        Operators.evalArgs(..).get(1);
        ArithmeticOperators.asDouble(List.get(..));
        new Value$FloatValue(Color(0x7FF80000), v1);
        return new Value$FloatValue(..);
      L_34:
        new Value$FloatValue(List.get(..), new Value$FloatValue(..));
        return new Value$FloatValue(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.operators.ComparisonOperators
// ============================================================
package com.revenuecat.purchases.rules.operators;

public final class ComparisonOperators {
    private static final int BETWEEN_OPERAND_COUNT = 3;
    private static final int BINARY_OPERAND_COUNT = 2;
    public static final ComparisonOperators INSTANCE = null;
    private static final int MID_OPERAND_INDEX = 1;
    private static final int RHS_OPERAND_INDEX = 2;

    static <clinit>() {
        new ComparisonOperators();
        INSTANCE = new ComparisonOperators(..);
        return;
    }

    private ComparisonOperators() {
        new Object();
        return;
    }

    private final double asDouble(Value p0) {
        if (if-eqz(p0)) goto L_d;
        p0.toNumberOrNull$purchases_defaultsRelease();
        if (if-eqz(Value.toNumberOrNull$purchases_defaultsRelease(..))) goto L_d;
        Double.doubleValue();
        return Double.doubleValue(..);
      L_d:
        return Color(0x7FF80000);
    }

    private final boolean compare(Value p0, Value p1, ComparisonOperators$Comparator p2) {
        if (if-eqz(p0)) goto L_33;
        if (if-nez(p1)) goto L_5;
      L_5:
        ComparisonOperators.toPrimitiveForComparison(p0);
        ComparisonOperators.toPrimitiveForComparison(p1);
        if (if-eqz(v0)) goto L_26;
        if (if-eqz(v0)) goto L_26;
        Value$StringValue.getValue();
        Value$StringValue.getValue();
        p2.apply(Value$StringValue.getValue(..), Value$StringValue.getValue(..));
        return ComparisonOperators$Comparator.apply(..);
      L_26:
        ComparisonOperators.asDouble(Value$StringValue.getValue(..));
        ComparisonOperators.asDouble(ComparisonOperators.toPrimitiveForComparison(..));
        p2.apply(ComparisonOperators.asDouble(..), v1, ComparisonOperators.asDouble(..), Value$StringValue.getValue(..));
        return ComparisonOperators$Comparator.apply(..);
      L_33:
        ComparisonOperators.asDouble(Value$StringValue.getValue(..));
        ComparisonOperators.asDouble(ComparisonOperators.toPrimitiveForComparison(..));
        p2.apply(ComparisonOperators.asDouble(..), v1, ComparisonOperators.asDouble(..), Value$StringValue.getValue(..));
        return ComparisonOperators$Comparator.apply(..);
    }

    private final Value evalBinary(Value p0, Scope p1, ComparisonOperators$Comparator p2) {
        Operators.INSTANCE.evalArgs(p0, p1);
        CollectionsKt.firstOrNull(Operators.evalArgs(..));
        Operators.evalArgs(..).size();
        if (if-lt(List.size(..), 2)) goto L_1b;
        Operators.evalArgs(..).get(1);
      L_1b:
      L_1c:
        ComparisonOperators.compare(CollectionsKt.firstOrNull(..), 0, p2);
        new Value$BoolValue(ComparisonOperators.compare(..));
        return new Value$BoolValue(..);
    }

    private final Value evalChain(Value p0, Scope p1, ComparisonOperators$Comparator p2) {
        Operators.INSTANCE.evalArgs(p0, p1);
        CollectionsKt.firstOrNull(Operators.evalArgs(..));
        Operators.evalArgs(..).size();
        if (if-lt(List.size(..), 2)) goto L_1b;
        Operators.evalArgs(..).get(1);
      L_1b:
      L_1c:
        Operators.evalArgs(..).size();
        if (if-lt(List.size(..), 3)) goto L_3d;
        Operators.evalArgs(..).get(2);
        ComparisonOperators.compare(CollectionsKt.firstOrNull(..), 0, p2);
        if (if-eqz(ComparisonOperators.compare(..))) goto L_38;
        ComparisonOperators.compare(0, List.get(..), p2);
        if (if-eqz(ComparisonOperators.compare(..))) goto L_38;
      L_38:
      L_39:
        new Value$BoolValue(0);
        return new Value$BoolValue(..);
      L_3d:
        ComparisonOperators.compare(..).compare(ComparisonOperators.compare(..), 0, p2);
        new Value$BoolValue(ComparisonOperators.compare(..));
        return new Value$BoolValue(..);
    }

    private final Value toPrimitiveForComparison(Value p0) {
        if (if-eqz(this)) goto L_7;
      L_7:
        Intrinsics.c(p0, Value$Null.INSTANCE);
      L_d:
        if (if-eqz(Intrinsics.c(..))) goto L_11;
      L_11:
        Intrinsics.c(p0, Value$Undefined.INSTANCE);
      L_17:
        if (if-eqz(Intrinsics.c(..))) goto L_1b;
      L_1b:
      L_1d:
        if (if-eqz(1)) goto L_21;
      L_21:
      L_23:
        if (if-eqz(1)) goto L_27;
      L_27:
      L_29:
        if (if-eqz(1)) goto L_2c;
        return p0;
      L_2c:
        if (if-eqz(1)) goto L_31;
      L_31:
      L_33:
        if (if-eqz(1)) goto L_3f;
        ValueKt.jsString(p0);
        new Value$StringValue(ValueKt.jsString(..));
        return new Value$StringValue(..);
      L_3f:
        ra0.d();
        return 0;
    }

    public final Value opGe(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        ComparisonOperators.evalBinary(p0, p1, ComparisonOperators$Comparator.GREATER_OR_EQUAL);
        return ComparisonOperators.evalBinary(..);
    }

    public final Value opGt(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        ComparisonOperators.evalBinary(p0, p1, ComparisonOperators$Comparator.GREATER);
        return ComparisonOperators.evalBinary(..);
    }

    public final Value opLe(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        ComparisonOperators.evalChain(p0, p1, ComparisonOperators$Comparator.LESS_OR_EQUAL);
        return ComparisonOperators.evalChain(..);
    }

    public final Value opLt(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        ComparisonOperators.evalChain(p0, p1, ComparisonOperators$Comparator.LESS);
        return ComparisonOperators.evalChain(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.operators.EqualityOperators
// ============================================================
package com.revenuecat.purchases.rules.operators;

public final class EqualityOperators {
    public static final EqualityOperators INSTANCE;

    static <clinit>() {
        new EqualityOperators();
        INSTANCE = new EqualityOperators(..);
        return;
    }

    private EqualityOperators() {
        new Object();
        return;
    }

    public final Value opLooseEq(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.evalTwo(p0, p1);
        ValueKt.looseEq(d, e);
        new Value$BoolValue(ValueKt.looseEq(..));
        return new Value$BoolValue(..);
    }

    public final Value opLooseNe(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.evalTwo(p0, p1);
        ValueKt.looseEq(d, e);
        new Value$BoolValue(ValueKt.looseEq(..));
        return new Value$BoolValue(..);
    }

    public final Value opStrictEq(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.evalTwo(p0, p1);
        ValueKt.strictEq(d, e);
        new Value$BoolValue(ValueKt.strictEq(..));
        return new Value$BoolValue(..);
    }

    public final Value opStrictNe(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.evalTwo(p0, p1);
        ValueKt.strictEq(d, e);
        new Value$BoolValue(ValueKt.strictEq(..));
        return new Value$BoolValue(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.operators.IterationOperators
// ============================================================
package com.revenuecat.purchases.rules.operators;

public final class IterationOperators {
    public static final IterationOperators INSTANCE;

    static <clinit>() {
        new IterationOperators();
        INSTANCE = new IterationOperators(..);
        return;
    }

    private IterationOperators() {
        new Object();
        return;
    }

    private final Pair parseIterationArgs(Value p0, Scope p1) {
        Operators.INSTANCE.argsAsList(p0);
        CollectionsKt.P(0, Operators.argsAsList(..));
        if (if-nez(CollectionsKt.P(..))) goto L_11;
      L_11:
        CollectionsKt.P(1, Operators.argsAsList(..));
        if (if-nez(CollectionsKt.P(..))) goto L_1c;
      L_1c:
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(Value$Null.INSTANCE, p1);
        if (if-eqz(p1)) goto L_2a;
      L_2a:
      L_2b:
        if (if-eqz(0)) goto L_31;
        0.getItems();
      L_31:
        new Pair(Value$ArrayValue.getItems(..), Value$Undefined.INSTANCE);
        return new Pair(..);
    }

    public final Value opAll(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        IterationOperators.parseIterationArgs(p0, p1);
        if (if-eqz(d)) goto L_47;
        d.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_1b;
      L_1b:
        if (if-eqz(d)) goto L_24;
        d.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_24;
      L_24:
        d.iterator();
      L_28:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_45;
        Iterable.iterator(..).next();
        p1.scoped(Iterator.next(..));
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(e, Scope.scoped(..));
        Value.isTruthy$purchases_defaultsRelease();
        if (if-nez(Value.isTruthy$purchases_defaultsRelease(..))) goto L_28;
      L_45:
      L_47:
      L_48:
        new Value$BoolValue(0);
        return new Value$BoolValue(..);
    }

    public final Value opFilter(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        IterationOperators.parseIterationArgs(p0, p1);
        if (if-eqz(d)) goto L_3e;
        new ArrayList();
        d.iterator();
      L_1d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_40;
        Iterable.iterator(..).next();
        p1.scoped(Iterator.next(..));
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(e, Scope.scoped(..));
        Value.isTruthy$purchases_defaultsRelease();
        if (if-eqz(Value.isTruthy$purchases_defaultsRelease(..))) goto L_1d;
        new ArrayList(..).add(Iterator.next(..));
      L_3e:
      L_40:
        new Value$ArrayValue(EmptyList.d);
        return new Value$ArrayValue(..);
    }

    public final Value opMap(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        IterationOperators.parseIterationArgs(p0, p1);
        if (if-eqz(d)) goto L_3d;
        ok0.p(d, 10);
        new ArrayList(ok0.p(..));
        d.iterator();
      L_23:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3f;
        Iterable.iterator(..).next();
        p1.scoped(Iterator.next(..));
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(e, Scope.scoped(..));
        new ArrayList(..).add(Evaluator.evaluateValue$purchases_defaultsRelease(..));
      L_3d:
      L_3f:
        new Value$ArrayValue(EmptyList.d);
        return new Value$ArrayValue(..);
    }

    public final Value opNone(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        IterationOperators.parseIterationArgs(p0, p1);
        if (if-eqz(d)) goto L_3d;
        d.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_1c;
      L_1c:
        d.iterator();
      L_20:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3d;
        Iterable.iterator(..).next();
        p1.scoped(Iterator.next(..));
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(e, Scope.scoped(..));
        Value.isTruthy$purchases_defaultsRelease();
        if (if-eqz(Value.isTruthy$purchases_defaultsRelease(..))) goto L_20;
      L_3d:
        new Value$BoolValue(0);
        return new Value$BoolValue(..);
    }

    public final Value opReduce(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.argsAsList(p0);
        CollectionsKt.P(0, Operators.argsAsList(..));
        if (if-nez(CollectionsKt.P(..))) goto L_17;
      L_17:
        CollectionsKt.P(1, Operators.argsAsList(..));
        if (if-nez(CollectionsKt.P(..))) goto L_22;
      L_22:
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(Value$Null.INSTANCE, p1);
        CollectionsKt.P(2, Operators.argsAsList(..));
        if (if-eqz(CollectionsKt.P(..))) goto L_37;
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(CollectionsKt.P(..), p1);
        if (if-nez(Evaluator.evaluateValue$purchases_defaultsRelease(..))) goto L_39;
      L_37:
      L_39:
        if (if-eqz(Evaluator.INSTANCE)) goto L_40;
      L_40:
      L_41:
        if (if-eqz(0)) goto L_80;
        0.getItems();
        if (if-nez(Value$ArrayValue.getItems(..))) goto L_4a;
      L_4a:
        Value$ArrayValue.getItems(..).iterator();
      L_4e:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_80;
        List.iterator(..).next();
        new Pair("current", Iterator.next(..));
        new Pair("accumulator", Value$Null.INSTANCE);
        c.f(Pair.<init>(..));
        new Value$ObjectValue(c.f(..));
        p1.scoped(new Value$ObjectValue(..));
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(Value$Undefined.INSTANCE, Scope.scoped(..));
      L_80:
        return Evaluator.evaluateValue$purchases_defaultsRelease(..);
    }

    public final Value opSome(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        IterationOperators.parseIterationArgs(p0, p1);
        if (if-eqz(d)) goto L_3d;
        d.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_1c;
      L_1c:
        d.iterator();
      L_20:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3d;
        Iterable.iterator(..).next();
        p1.scoped(Iterator.next(..));
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(e, Scope.scoped(..));
        Value.isTruthy$purchases_defaultsRelease();
        if (if-eqz(Value.isTruthy$purchases_defaultsRelease(..))) goto L_20;
      L_3d:
        new Value$BoolValue(1);
        return new Value$BoolValue(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.operators.LogicOperators
// ============================================================
package com.revenuecat.purchases.rules.operators;

public final class LogicOperators {
    public static final LogicOperators INSTANCE;

    static <clinit>() {
        new LogicOperators();
        INSTANCE = new LogicOperators(..);
        return;
    }

    private LogicOperators() {
        new Object();
        return;
    }

    public final Value opAnd(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.argsAsList(p0);
        Operators.argsAsList(..).iterator();
      L_12:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2a;
        List.iterator(..).next();
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(Iterator.next(..), p1);
        Value.isTruthy$purchases_defaultsRelease();
        if (if-nez(Value.isTruthy$purchases_defaultsRelease(..))) goto L_12;
      L_2a:
        return Evaluator.evaluateValue$purchases_defaultsRelease(..);
    }

    public final Value opIf(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.argsAsList(p0);
      L_d:
        Operators.argsAsList(..).size();
        if (if-ge(v0, List.size(..))) goto L_35;
        Operators.argsAsList(..).get(0);
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(List.get(..), p1);
        Value.isTruthy$purchases_defaultsRelease();
        if (if-eqz(Value.isTruthy$purchases_defaultsRelease(..))) goto L_32;
        Operators.argsAsList(..).get(v0);
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(List.get(..), p1);
        return Evaluator.evaluateValue$purchases_defaultsRelease(..);
      L_32:
      L_35:
        List.size();
        if (if-ge(0, List.size(..))) goto L_48;
        List.get(0);
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(List.get(..), p1);
        return Evaluator.evaluateValue$purchases_defaultsRelease(..);
      L_48:
        return Value$Null.INSTANCE;
    }

    public final Value opNot(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.firstArgEvaluated(p0, p1);
        Operators.firstArgEvaluated(..).isTruthy$purchases_defaultsRelease();
        new Value$BoolValue(Value.isTruthy$purchases_defaultsRelease(..));
        return new Value$BoolValue(..);
    }

    public final Value opNotNot(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.firstArgEvaluated(p0, p1);
        Operators.firstArgEvaluated(..).isTruthy$purchases_defaultsRelease();
        new Value$BoolValue(Value.isTruthy$purchases_defaultsRelease(..));
        return new Value$BoolValue(..);
    }

    public final Value opOr(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.argsAsList(p0);
        Operators.argsAsList(..).iterator();
      L_12:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2a;
        List.iterator(..).next();
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(Iterator.next(..), p1);
        Value.isTruthy$purchases_defaultsRelease();
        if (if-eqz(Value.isTruthy$purchases_defaultsRelease(..))) goto L_12;
      L_2a:
        return Evaluator.evaluateValue$purchases_defaultsRelease(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.operators.MinMaxOperators
// ============================================================
package com.revenuecat.purchases.rules.operators;

public final class MinMaxOperators {
    public static final MinMaxOperators INSTANCE;

    static <clinit>() {
        new MinMaxOperators();
        INSTANCE = new MinMaxOperators(..);
        return;
    }

    private MinMaxOperators() {
        new Object();
        return;
    }

    private final Value reduceExtremum(Value p0, Scope p1, double p2, Function2 p3) {
        Operators.INSTANCE.evalArgs(p0, p1);
        Operators.evalArgs(..).iterator();
      L_a:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_47;
        Iterable.iterator(..).next();
        Iterator.next(..).toNumberOrNull$purchases_defaultsRelease();
        if (if-eqz(Value.toNumberOrNull$purchases_defaultsRelease(..))) goto L_23;
        Double.doubleValue();
      L_23:
      L_24:
        Double.isNaN(p2, v7);
        if (if-nez(Double.isNaN(..))) goto L_45;
        Double.isNaN(Color(0x7FF80000), p1);
        if (if-eqz(Double.isNaN(..))) goto L_31;
      L_31:
        Double.valueOf(p2, v7);
        Double.valueOf(Color(0x7FF80000), p1);
        p3.invoke(Double.valueOf(..), Double.valueOf(..));
        Function2.invoke(..).doubleValue();
      L_45:
      L_47:
        new Value$FloatValue(Color(0x7FF80000), v7);
        return new Value$FloatValue(..);
    }

    public final Value opMax(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        MinMaxOperators.reduceExtremum(p0, p1, Color(0xFFF00000), v4, MinMaxOperators$opMax$1.INSTANCE);
        return MinMaxOperators.reduceExtremum(..);
    }

    public final Value opMin(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        MinMaxOperators.reduceExtremum(p0, p1, Color(0x7FF00000), v4, MinMaxOperators$opMin$1.INSTANCE);
        return MinMaxOperators.reduceExtremum(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.operators.MiscOperators
// ============================================================
package com.revenuecat.purchases.rules.operators;

public final class MiscOperators {
    public static final MiscOperators INSTANCE;

    static <clinit>() {
        new MiscOperators();
        INSTANCE = new MiscOperators(..);
        return;
    }

    private MiscOperators() {
        new Object();
        return;
    }

    public final Value opLog(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.evalArgs(p0, p1);
        CollectionsKt.firstOrNull(Operators.evalArgs(..));
        if (if-nez(CollectionsKt.firstOrNull(..))) goto L_16;
      L_16:
        RulesEngine.INSTANCE.getLogger$purchases_defaultsRelease();
        ValueKt.jsString(Value$Undefined.INSTANCE);
        RulesEngineLogger.log(ValueKt.jsString(..));
        return Value$Undefined.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.operators.Operators
// ============================================================
package com.revenuecat.purchases.rules.operators;

public final class Operators {
    public static final Operators INSTANCE;

    static <clinit>() {
        new Operators();
        INSTANCE = new Operators(..);
        return;
    }

    private Operators() {
        new Object();
        return;
    }

    public final List argsAsList(Value p0) {
        p0.getClass();
        if (if-eqz(this)) goto L_e;
        p0.getItems();
        return Value$ArrayValue.getItems(..);
      L_e:
        a.c(p0);
        return a.c(..);
    }

    public final int clampedInt(double p0) {
        Double.isNaN(p0, v4);
        if (if-eqz(Double.isNaN(..))) goto L_8;
        return 0;
      L_8:
        if (if-ltz(0)) goto L_15;
        return 0x7FFFFFFF;
      L_15:
        if (if-gtz(0x7FFFFFFF)) goto L_1e;
        return 0x80000000;
      L_1e:
        return 0x80000000;
    }

    public final Value dispatch(String p0, Value p1, Scope p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.hashCode();
        p0.equals("missing");
        if (if-nez(String.equals(..))) goto L_1c;
      L_1c:
        AccessorOperators.INSTANCE.opMissing(p1, p2);
        return AccessorOperators.opMissing(..);
        p0.equals("merge");
        if (if-nez(String.equals(..))) goto L_2d;
      L_2d:
        StringArrayOperators.INSTANCE.opMerge(p1, p2);
        return StringArrayOperators.opMerge(..);
        p0.equals("some");
        if (if-nez(String.equals(..))) goto L_3e;
      L_3e:
        IterationOperators.INSTANCE.opSome(p1, p2);
        return IterationOperators.opSome(..);
        p0.equals("none");
        if (if-nez(String.equals(..))) goto L_4f;
      L_4f:
        IterationOperators.INSTANCE.opNone(p1, p2);
        return IterationOperators.opNone(..);
        p0.equals("var");
        if (if-nez(String.equals(..))) goto L_60;
      L_60:
        AccessorOperators.INSTANCE.opVar(p1, p2);
        return AccessorOperators.opVar(..);
        p0.equals("min");
        if (if-nez(String.equals(..))) goto L_71;
      L_71:
        MinMaxOperators.INSTANCE.opMin(p1, p2);
        return MinMaxOperators.opMin(..);
        p0.equals("max");
        if (if-nez(String.equals(..))) goto L_82;
      L_82:
        MinMaxOperators.INSTANCE.opMax(p1, p2);
        return MinMaxOperators.opMax(..);
        p0.equals("map");
        if (if-nez(String.equals(..))) goto L_93;
      L_93:
        IterationOperators.INSTANCE.opMap(p1, p2);
        return IterationOperators.opMap(..);
        p0.equals("log");
        if (if-nez(String.equals(..))) goto L_a4;
      L_a4:
        MiscOperators.INSTANCE.opLog(p1, p2);
        return MiscOperators.opLog(..);
        p0.equals("cat");
        if (if-nez(String.equals(..))) goto L_b5;
      L_b5:
        StringArrayOperators.INSTANCE.opCat(p1, p2);
        return StringArrayOperators.opCat(..);
        p0.equals("and");
        if (if-nez(String.equals(..))) goto L_c6;
      L_c6:
        LogicOperators.INSTANCE.opAnd(p1, p2);
        return LogicOperators.opAnd(..);
        p0.equals("all");
        if (if-nez(String.equals(..))) goto L_d7;
      L_d7:
        IterationOperators.INSTANCE.opAll(p1, p2);
        return IterationOperators.opAll(..);
        p0.equals("===");
        if (if-nez(String.equals(..))) goto L_e8;
      L_e8:
        EqualityOperators.INSTANCE.opStrictEq(p1, p2);
        return EqualityOperators.opStrictEq(..);
        p0.equals("!==");
        if (if-nez(String.equals(..))) goto L_f9;
      L_f9:
        EqualityOperators.INSTANCE.opStrictNe(p1, p2);
        return EqualityOperators.opStrictNe(..);
        p0.equals("or");
        if (if-nez(String.equals(..))) goto L_10a;
      L_10a:
        LogicOperators.INSTANCE.opOr(p1, p2);
        return LogicOperators.opOr(..);
        p0.equals("in");
        if (if-nez(String.equals(..))) goto L_11b;
      L_11b:
        StringArrayOperators.INSTANCE.opIn(p1, p2);
        return StringArrayOperators.opIn(..);
        p0.equals("if");
        if (if-nez(String.equals(..))) goto L_12c;
      L_12c:
        LogicOperators.INSTANCE.opIf(p1, p2);
        return LogicOperators.opIf(..);
        p0.equals(">=");
        if (if-nez(String.equals(..))) goto L_13d;
      L_13d:
        ComparisonOperators.INSTANCE.opGe(p1, p2);
        return ComparisonOperators.opGe(..);
        p0.equals("==");
        if (if-nez(String.equals(..))) goto L_14e;
      L_14e:
        EqualityOperators.INSTANCE.opLooseEq(p1, p2);
        return EqualityOperators.opLooseEq(..);
        p0.equals("<=");
        if (if-nez(String.equals(..))) goto L_15f;
      L_15f:
        ComparisonOperators.INSTANCE.opLe(p1, p2);
        return ComparisonOperators.opLe(..);
        p0.equals("!=");
        if (if-nez(String.equals(..))) goto L_170;
      L_170:
        EqualityOperators.INSTANCE.opLooseNe(p1, p2);
        return EqualityOperators.opLooseNe(..);
        p0.equals("!!");
        if (if-nez(String.equals(..))) goto L_181;
      L_181:
        LogicOperators.INSTANCE.opNotNot(p1, p2);
        return LogicOperators.opNotNot(..);
        p0.equals(">");
        if (if-nez(String.equals(..))) goto L_192;
      L_192:
        ComparisonOperators.INSTANCE.opGt(p1, p2);
        return ComparisonOperators.opGt(..);
        p0.equals("<");
        if (if-nez(String.equals(..))) goto L_1a3;
      L_1a3:
        ComparisonOperators.INSTANCE.opLt(p1, p2);
        return ComparisonOperators.opLt(..);
        p0.equals("/");
        if (if-nez(String.equals(..))) goto L_1b4;
      L_1b4:
        ArithmeticOperators.INSTANCE.opDiv(p1, p2);
        return ArithmeticOperators.opDiv(..);
        p0.equals("-");
        if (if-nez(String.equals(..))) goto L_1c5;
      L_1c5:
        ArithmeticOperators.INSTANCE.opSub(p1, p2);
        return ArithmeticOperators.opSub(..);
        p0.equals("+");
        if (if-nez(String.equals(..))) goto L_1d6;
      L_1d6:
        ArithmeticOperators.INSTANCE.opAdd(p1, p2);
        return ArithmeticOperators.opAdd(..);
        p0.equals("*");
        if (if-nez(String.equals(..))) goto L_1e6;
      L_1e6:
        ArithmeticOperators.INSTANCE.opMul(p1, p2);
        return ArithmeticOperators.opMul(..);
        p0.equals("%");
        if (if-nez(String.equals(..))) goto L_1f6;
      L_1f6:
        ArithmeticOperators.INSTANCE.opMod(p1, p2);
        return ArithmeticOperators.opMod(..);
        p0.equals("!");
        if (if-nez(String.equals(..))) goto L_206;
      L_206:
        LogicOperators.INSTANCE.opNot(p1, p2);
        return LogicOperators.opNot(..);
        p0.equals("substr");
        if (if-nez(String.equals(..))) goto L_216;
      L_216:
        StringArrayOperators.INSTANCE.opSubstr(p1, p2);
        return StringArrayOperators.opSubstr(..);
        p0.equals("reduce");
        if (if-nez(String.equals(..))) goto L_226;
      L_226:
        IterationOperators.INSTANCE.opReduce(p1, p2);
        return IterationOperators.opReduce(..);
        p0.equals("missing_some");
        if (if-nez(String.equals(..))) goto L_236;
      L_236:
        AccessorOperators.INSTANCE.opMissingSome(p1, p2);
        return AccessorOperators.opMissingSome(..);
        p0.equals("filter");
        if (if-nez(String.equals(..))) goto L_24c;
      L_245:
        CustomOperators.INSTANCE.dispatch(p0, p1, p2);
        return CustomOperators.dispatch(..);
      L_24c:
        IterationOperators.INSTANCE.opFilter(p1, p2);
        return IterationOperators.opFilter(..);
    }

    public final List evalArgs(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.argsAsList(p0);
        ok0.p(Operators.argsAsList(..), 10);
        new ArrayList(ok0.p(..));
        Operators.argsAsList(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2f;
        Iterable.iterator(..).next();
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(Iterator.next(..), p1);
        new ArrayList(..).add(Evaluator.evaluateValue$purchases_defaultsRelease(..));
      L_2f:
        return new ArrayList(..);
    }

    public final Pair evalTwo(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.evalArgs(p0, p1);
        CollectionsKt.firstOrNull(Operators.evalArgs(..));
        if (if-nez(CollectionsKt.firstOrNull(..))) goto L_14;
      L_14:
        Operators.evalArgs(..).size();
        if (if-lt(List.size(..), 2)) goto L_23;
        Operators.evalArgs(..).get(1);
      L_23:
      L_25:
        new Pair(Value$Undefined.INSTANCE, Value$Undefined.INSTANCE);
        return new Pair(..);
    }

    public final Value firstArgEvaluated(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.argsAsList(p0);
        CollectionsKt.firstOrNull(Operators.argsAsList(..));
        if (if-nez(CollectionsKt.firstOrNull(..))) goto L_14;
      L_14:
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(Value$Null.INSTANCE, p1);
        return Evaluator.evaluateValue$purchases_defaultsRelease(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.operators.StringArrayOperators
// ============================================================
package com.revenuecat.purchases.rules.operators;

public final class StringArrayOperators {
    private static final int BINARY_OPERAND_COUNT = 2;
    public static final StringArrayOperators INSTANCE = null;
    private static final int LENGTH_OPERAND_INDEX = 2;
    private static final int START_OPERAND_INDEX = 1;
    private static final int TERNARY_OPERAND_COUNT = 3;

    static <clinit>() {
        new StringArrayOperators();
        INSTANCE = new StringArrayOperators(..);
        return;
    }

    private StringArrayOperators() {
        new Object();
        return;
    }

    private final int[] toCodePointArray(String p0) {
        new ArrayList();
      L_6:
        p0.length();
        if (if-ge(0, String.length(..))) goto L_1d;
        p0.codePointAt(0);
        Integer.valueOf(String.codePointAt(..));
        new ArrayList(..).add(Integer.valueOf(..));
        Character.charCount(String.codePointAt(..));
      L_1d:
        CollectionsKt.m0(new ArrayList(..));
        return CollectionsKt.m0(..);
    }

    private final String toStringFromCodePoints(int[] p0, int p1, int p2) {
        new StringBuilder();
      L_5:
        if (if-ge(p1, p2)) goto L_f;
        new StringBuilder(..).appendCodePoint(v0);
      L_f:
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public final Value opCat(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.evalArgs(p0, p1);
        CollectionsKt.S(Operators.evalArgs(..), "", 0, 0, StringArrayOperators$opCat$1.INSTANCE, 30);
        new Value$StringValue(CollectionsKt.S(..));
        return new Value$StringValue(..);
    }

    public final Value opIn(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.evalArgs(p0, p1);
        CollectionsKt.firstOrNull(Operators.evalArgs(..));
        if (if-nez(CollectionsKt.firstOrNull(..))) goto L_16;
      L_16:
        Operators.evalArgs(..).size();
        if (if-lt(List.size(..), 2)) goto L_25;
        Operators.evalArgs(..).get(1);
      L_25:
      L_27:
        if (if-eqz(List.size(..))) goto L_47;
        Value$Null.INSTANCE.getValue();
        Value$StringValue.getValue(..).length();
        if (if-nez(String.length(..))) goto L_3a;
      L_38:
      L_3a:
        Value$Null.INSTANCE.getValue();
        ValueKt.jsString(Value$Null.INSTANCE);
        StringsKt.F(Value$StringValue.getValue(..), ValueKt.jsString(..), 0);
      L_47:
        if (if-eqz(String.length(..))) goto L_38;
        Value$StringValue.getValue(..).getItems();
        if (if-eqz(Value$ArrayValue.getItems(..))) goto L_5a;
        Value$ArrayValue.getItems(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_5a;
      L_5a:
        Value$ArrayValue.getItems(..).iterator();
      L_5e:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_38;
        Iterable.iterator(..).next();
        ValueKt.strictEq(ValueKt.jsString(..), Iterator.next(..));
        if (if-eqz(ValueKt.strictEq(..))) goto L_5e;
      L_70:
        new Value$BoolValue(StringsKt.F(..));
        return new Value$BoolValue(..);
    }

    public final Value opMerge(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.evalArgs(p0, p1);
        new ArrayList();
        Operators.evalArgs(..).iterator();
      L_15:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_33;
        List.iterator(..).next();
        if (if-eqz(v0)) goto L_2f;
        Iterator.next(..).getItems();
        sk0.t(Value$ArrayValue.getItems(..), new ArrayList(..));
      L_2f:
        new ArrayList(..).add(Value$ArrayValue.getItems(..));
      L_33:
        new Value$ArrayValue(new ArrayList(..));
        return new Value$ArrayValue(..);
    }

    public final Value opSubstr(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Operators.INSTANCE.evalArgs(p0, p1);
        CollectionsKt.firstOrNull(Operators.evalArgs(..));
        if (if-nez(CollectionsKt.firstOrNull(..))) goto L_16;
      L_16:
        Operators.evalArgs(..).size();
        if (if-lt(List.size(..), 2)) goto L_25;
        Operators.evalArgs(..).get(1);
      L_25:
      L_27:
        Operators.evalArgs(..).size();
        if (if-lt(List.size(..), 3)) goto L_35;
        Operators.evalArgs(..).get(2);
      L_35:
      L_36:
        ValueKt.jsString(Value$Undefined.INSTANCE);
        StringArrayOperators.toCodePointArray(ValueKt.jsString(..));
        Value$Null.INSTANCE.toNumberOrNull$purchases_defaultsRelease();
        if (if-eqz(Value.toNumberOrNull$purchases_defaultsRelease(..))) goto L_4c;
        Double.doubleValue();
      L_4c:
      L_4d:
        Operators.INSTANCE.clampedInt(0L, v6);
        if (if-gez(Operators.clampedInt(..))) goto L_59;
        if (if-gez(Operators.clampedInt(..))) goto L_5c;
      L_59:
        if (if-le(0, 2)) goto L_5c;
      L_5c:
        if (if-eqz(0)) goto L_7f;
        0.toNumberOrNull$purchases_defaultsRelease();
        if (if-eqz(Value.toNumberOrNull$purchases_defaultsRelease(..))) goto L_6a;
        Double.doubleValue();
      L_6a:
        Operators.INSTANCE.clampedInt(Double.doubleValue(..), 3);
        if (if-gez(Operators.clampedInt(..))) goto L_74;
        if (if-gez(v6)) goto L_78;
      L_74:
        if (if-le(Operators.clampedInt(..), v6)) goto L_77;
      L_77:
      L_78:
      L_79:
        StringArrayOperators.toStringFromCodePoints(StringArrayOperators.toCodePointArray(..), 2, Operators.clampedInt(..));
      L_7f:
        StringArrayOperators.toStringFromCodePoints(StringArrayOperators.toCodePointArray(..), 2, 2);
      L_83:
        new Value$StringValue(StringArrayOperators.toStringFromCodePoints(..));
        return new Value$StringValue(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.operators.ComparisonOperators$Comparator
// ============================================================
package com.revenuecat.purchases.rules.operators;

final class ComparisonOperators$Comparator extends Enum {
    private static final ComparisonOperators$Comparator[] $VALUES;
    public static final ComparisonOperators$Comparator GREATER;
    public static final ComparisonOperators$Comparator GREATER_OR_EQUAL;
    public static final ComparisonOperators$Comparator LESS;
    public static final ComparisonOperators$Comparator LESS_OR_EQUAL;

    private static final ComparisonOperators$Comparator[] $values() {
        return v0;
    }

    static <clinit>() {
        new ComparisonOperators$Comparator("LESS", 0);
        LESS = new ComparisonOperators$Comparator(..);
        new ComparisonOperators$Comparator("LESS_OR_EQUAL", 1);
        LESS_OR_EQUAL = new ComparisonOperators$Comparator(..);
        new ComparisonOperators$Comparator("GREATER", 2);
        GREATER = new ComparisonOperators$Comparator(..);
        new ComparisonOperators$Comparator("GREATER_OR_EQUAL", 3);
        GREATER_OR_EQUAL = new ComparisonOperators$Comparator(..);
        ComparisonOperators$Comparator.$values();
        $VALUES = ComparisonOperators$Comparator.$values(..);
        return;
    }

    private ComparisonOperators$Comparator(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static ComparisonOperators$Comparator valueOf(String p0) {
        Enum.valueOf(ComparisonOperators$Comparator.class, p0);
        return Enum.valueOf(..);
    }

    public static ComparisonOperators$Comparator[] values() {
        Object.clone();
        return Object.clone(..);
    }

    public final boolean apply(double p0, double p1) {
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_2c;
        if (if-eq(Enum.ordinal(..), 2)) goto L_26;
        if (if-eq(Enum.ordinal(..), 3)) goto L_20;
        if (if-ne(Enum.ordinal(..), 4)) goto L_1b;
        if (if-ltz(Enum.ordinal(..))) goto L_1a;
        return 1;
      L_1a:
        return 0;
      L_1b:
        ra0.d();
        return 0;
      L_20:
        if (if-lez(0)) goto L_25;
        return 1;
      L_25:
        return 0;
      L_26:
        if (if-gtz(0)) goto L_2b;
        return 1;
      L_2b:
        return 0;
      L_2c:
        if (if-gez(0)) goto L_31;
        return 1;
      L_31:
        return 0;
    }

    public final boolean apply(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_38;
        if (if-eq(Enum.ordinal(..), 2)) goto L_30;
        if (if-eq(Enum.ordinal(..), 3)) goto L_28;
        if (if-ne(Enum.ordinal(..), 4)) goto L_23;
        p0.compareTo(p1);
        if (if-ltz(String.compareTo(..))) goto L_22;
        return 1;
      L_22:
        return 0;
      L_23:
        ra0.d();
        return 0;
      L_28:
        p0.compareTo(p1);
        if (if-lez(String.compareTo(..))) goto L_2f;
        return 1;
      L_2f:
        return 0;
      L_30:
        p0.compareTo(p1);
        if (if-gtz(String.compareTo(..))) goto L_37;
        return 1;
      L_37:
        return 0;
      L_38:
        p0.compareTo(p1);
        if (if-gez(String.compareTo(..))) goto L_3f;
        return 1;
      L_3f:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.operators.MinMaxOperators$opMax$1
// ============================================================
package com.revenuecat.purchases.rules.operators;

final class MinMaxOperators$opMax$1 extends Lambda {
    public static final MinMaxOperators$opMax$1 INSTANCE;

    static <clinit>() {
        new MinMaxOperators$opMax$1();
        INSTANCE = new MinMaxOperators$opMax$1(..);
        return;
    }

    public MinMaxOperators$opMax$1() {
        new Lambda(2);
        return;
    }

    public final Double invoke(double p0, double p1) {
        Math.max(p0, v2, p1, v4);
        Double.valueOf(Math.max(..), p0);
        return Double.valueOf(..);
    }

    public Object invoke(Object p0, Object p1) {
        p0.doubleValue();
        p1.doubleValue();
        MinMaxOperators$opMax$1.invoke(Number.doubleValue(..), v1, Number.doubleValue(..), p1);
        return MinMaxOperators$opMax$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.operators.MinMaxOperators$opMin$1
// ============================================================
package com.revenuecat.purchases.rules.operators;

final class MinMaxOperators$opMin$1 extends Lambda {
    public static final MinMaxOperators$opMin$1 INSTANCE;

    static <clinit>() {
        new MinMaxOperators$opMin$1();
        INSTANCE = new MinMaxOperators$opMin$1(..);
        return;
    }

    public MinMaxOperators$opMin$1() {
        new Lambda(2);
        return;
    }

    public final Double invoke(double p0, double p1) {
        Math.min(p0, v2, p1, v4);
        Double.valueOf(Math.min(..), p0);
        return Double.valueOf(..);
    }

    public Object invoke(Object p0, Object p1) {
        p0.doubleValue();
        p1.doubleValue();
        MinMaxOperators$opMin$1.invoke(Number.doubleValue(..), v1, Number.doubleValue(..), p1);
        return MinMaxOperators$opMin$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.operators.StringArrayOperators$opCat$1
// ============================================================
package com.revenuecat.purchases.rules.operators;

final class StringArrayOperators$opCat$1 extends Lambda {
    public static final StringArrayOperators$opCat$1 INSTANCE;

    static <clinit>() {
        new StringArrayOperators$opCat$1();
        INSTANCE = new StringArrayOperators$opCat$1(..);
        return;
    }

    public StringArrayOperators$opCat$1() {
        new Lambda(1);
        return;
    }

    public final CharSequence invoke(Value p0) {
        p0.getClass();
        ValueKt.jsArrayElementString(p0);
        return ValueKt.jsArrayElementString(..);
    }

    public Object invoke(Object p0) {
        StringArrayOperators$opCat$1.invoke(p0);
        return StringArrayOperators$opCat$1.invoke(..);
    }

}

