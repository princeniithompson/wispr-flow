// Package bundle: com.revenuecat.purchases.rules (23 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.rules.Evaluator
// ============================================================
package com.revenuecat.purchases.rules;

public final class Evaluator {
    public static final Evaluator INSTANCE;

    static <clinit>() {
        new Evaluator();
        INSTANCE = new Evaluator(..);
        return;
    }

    private Evaluator() {
        new Object();
        return;
    }

    public final boolean evaluate(Value p0, Map p1) {
        p0.getClass();
        p1.getClass();
        new Value$ObjectValue(p1);
        new Scope(new Value$ObjectValue(..));
        Evaluator.evaluateValue$purchases_defaultsRelease(p0, new Scope(..));
        Value.isTruthy$purchases_defaultsRelease();
        return Value.isTruthy$purchases_defaultsRelease(..);
    }

    public final Value evaluateValue$purchases_defaultsRelease(Value p0, Scope p1) {
        p0.getClass();
        p1.getClass();
        Intrinsics.c(p0, Value$Null.INSTANCE);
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
        if (if-eqz(1)) goto L_2d;
      L_2d:
      L_2f:
        if (if-eqz(1)) goto L_32;
      L_32:
        if (if-eqz(1)) goto L_67;
        p0.getItems();
        ok0.p(Value$ArrayValue.getItems(..), 10);
        new ArrayList(ok0.p(..));
        Value$ArrayValue.getItems(..).iterator();
      L_4b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_61;
        Iterable.iterator(..).next();
        Evaluator.INSTANCE.evaluateValue$purchases_defaultsRelease(Iterator.next(..), p1);
        new ArrayList(..).add(Evaluator.evaluateValue$purchases_defaultsRelease(..));
      L_61:
        new Value$ArrayValue(new ArrayList(..));
        return new Value$ArrayValue(..);
      L_67:
        if (if-eqz(new Value$ArrayValue(..))) goto L_98;
        new ArrayList(..).getEntries();
        Value$ObjectValue.getEntries(..).size();
        if (if-ne(Map.size(..), Evaluator.evaluateValue$purchases_defaultsRelease(..))) goto L_97;
        Value$ObjectValue.getEntries(..).entrySet();
        CollectionsKt.M(Map.entrySet(..));
        CollectionsKt.M(..).getKey();
        CollectionsKt.M(..).getValue();
        Operators.INSTANCE.dispatch(Map$Entry.getKey(..), Map$Entry.getValue(..), p1);
        return Operators.dispatch(..);
      L_97:
        return Map$Entry.getKey(..);
      L_98:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.PrintLogger
// ============================================================
package com.revenuecat.purchases.rules;

public final class PrintLogger {
    public static final PrintLogger INSTANCE;

    static <clinit>() {
        new PrintLogger();
        INSTANCE = new PrintLogger(..);
        return;
    }

    private PrintLogger() {
        new Object();
        return;
    }

    public void log(String p0) {
        p0.getClass();
        System.out.println(p0);
        return;
    }

    public void warn(String p0) {
        p0.getClass();
        System.err.println(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.RulesEngine
// ============================================================
package com.revenuecat.purchases.rules;

public final class RulesEngine {
    public static final RulesEngine INSTANCE;
    private static RulesEngineLogger _logger;

    static <clinit>() {
        new RulesEngine();
        INSTANCE = new RulesEngine(..);
        _logger = PrintLogger.INSTANCE;
        return;
    }

    private RulesEngine() {
        new Object();
        return;
    }

    public final Object evaluate-gIAlu-s(String p0, Map p1) {
        p0.getClass();
        p1.getClass();
        ValueJson.INSTANCE.parse(p0);
        Evaluator.INSTANCE.evaluate(ValueJson.parse(..), p1);
        Boolean.valueOf(Evaluator.evaluate(..));
        return Boolean.valueOf(..);
        Boolean.valueOf(..).getMessage();
        if (if-nez(Throwable.getMessage(..))) goto L_26;
      L_26:
        new RulesEngine$EvaluationException$Unknown("unknown error");
        b.a(new RulesEngine$EvaluationException$Unknown(..));
        b.a(b.a(..));
      L_35:
        return b.a(..);
    }

    public final RulesEngineLogger getLogger$purchases_defaultsRelease() {
        return RulesEngine._logger;
    }

    public final void setLogger(RulesEngineLogger p0) {
        p0.getClass();
        _logger = p0;
        return;
        throw p0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.RulesEngineLogger
// ============================================================
package com.revenuecat.purchases.rules;

public abstract class RulesEngineLogger {
    public abstract void log(String p0) {
        // native or abstract
    }

    public abstract void warn(String p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.Scope
// ============================================================
package com.revenuecat.purchases.rules;

public final class Scope {
    private final Value current;
    private final Value root;

    public Scope(Value p0) {
        p0.getClass();
        new Scope(p0, p0);
        return;
    }

    private Scope(Value p0, Value p1) {
        new Object();
        current = p0;
        root = p1;
        return;
    }

    public final Value getCurrent() {
        return current;
    }

    public final Value getRoot() {
        return root;
    }

    public final Scope scoped(Value p0) {
        p0.getClass();
        new Scope(p0, root);
        return new Scope(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.Value
// ============================================================
package com.revenuecat.purchases.rules;

public abstract class Value {
    private Value() {
        new Object();
        return;
    }

    public Value(DefaultConstructorMarker p0) {
        new Value();
        return;
    }

    public final boolean isTruthy$purchases_defaultsRelease() {
        Object.equals(Value$Null.INSTANCE);
        if (if-eqz(Object.equals(..))) goto L_b;
      L_b:
        Object.equals(Value$Undefined.INSTANCE);
      L_11:
        if (if-eqz(Object.equals(..))) goto L_15;
        return 0;
      L_15:
        if (if-eqz(Object.equals(..))) goto L_20;
        Value$BoolValue.getValue();
        return Value$BoolValue.getValue(..);
      L_20:
        if (if-eqz(Object.equals(..))) goto L_32;
        Value$BoolValue.getValue(..).getValue();
        if (if-eqz(Value$BoolValue.getValue(..))) goto L_31;
        return 1;
      L_31:
        return 0;
      L_32:
        if (if-eqz(Object.equals(..))) goto L_53;
        Value$BoolValue.getValue(..).getValue();
        if (if-nez(Object.equals(..))) goto L_44;
      L_44:
      L_45:
        if (if-nez(0)) goto L_52;
        Value$BoolValue.getValue(..).getValue();
        Double.isNaN(Value$FloatValue.getValue(..), v4);
        if (if-nez(Double.isNaN(..))) goto L_52;
        return 1;
      L_52:
        return 0;
      L_53:
        if (if-eqz(0)) goto L_65;
        Double.isNaN(..).getValue();
        Value$StringValue.getValue(..).length();
        if (if-lez(CharSequence.length(..))) goto L_64;
        return 1;
      L_64:
        return 0;
      L_65:
        if (if-eqz(0)) goto L_77;
        CharSequence.length(..).getItems();
        Value$ArrayValue.getItems(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_76;
        return 1;
      L_76:
        return 0;
      L_77:
        if (if-eqz(Collection.isEmpty(..))) goto L_7c;
        return 1;
      L_7c:
        ra0.d();
        return 0;
    }

    public final Double toNumberOrNull$purchases_defaultsRelease() {
        Double.valueOf(0L, v1);
        Object.equals(Value$Null.INSTANCE);
        if (if-eqz(Object.equals(..))) goto L_f;
        return Double.valueOf(..);
      L_f:
        Object.equals(Value$Undefined.INSTANCE);
        if (if-eqz(Object.equals(..))) goto L_19;
        return 0;
      L_19:
        if (if-eqz(Object.equals(..))) goto L_2c;
        Value$BoolValue.getValue();
        if (if-eqz(Value$BoolValue.getValue(..))) goto L_27;
      L_27:
        Double.valueOf(Color(0x3FF00000), v1);
        return Double.valueOf(..);
      L_2c:
        if (if-eqz(Color(0x3FF00000))) goto L_3c;
        Double.valueOf(..).getValue();
        Double.valueOf(Value$IntValue.getValue(..), v1);
        return Double.valueOf(..);
      L_3c:
        if (if-eqz(Value$IntValue.getValue(..))) goto L_4b;
        Double.valueOf(..).getValue();
        Double.valueOf(Value$FloatValue.getValue(..), v1);
        return Double.valueOf(..);
      L_4b:
        if (if-eqz(Value$FloatValue.getValue(..))) goto L_69;
        Double.valueOf(..).getValue();
        StringsKt.h0(Value$StringValue.getValue(..));
        StringsKt.h0(..).toString();
        Object.toString(..).length();
        if (if-nez(CharSequence.length(..))) goto L_64;
        return Double.valueOf(..);
      L_64:
        c.f(Object.toString(..));
        return c.f(..);
      L_69:
        if (if-eqz(CharSequence.length(..))) goto L_70;
      L_70:
      L_72:
        if (if-eqz(1)) goto L_90;
        ValueKt.jsString(c.f(..));
        StringsKt.h0(ValueKt.jsString(..));
        StringsKt.h0(..).toString();
        Object.toString(..).length();
        if (if-nez(CharSequence.length(..))) goto L_87;
      L_87:
      L_88:
        if (if-eqz(0)) goto L_8b;
        return Double.valueOf(..);
      L_8b:
        c.f(Object.toString(..));
        return c.f(..);
      L_90:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.ValueJson
// ============================================================
package com.revenuecat.purchases.rules;

public final class ValueJson {
    public static final ValueJson INSTANCE;

    static <clinit>() {
        new ValueJson();
        INSTANCE = new ValueJson(..);
        return;
    }

    private ValueJson() {
        new Object();
        return;
    }

    private final Value convert(Object p0) {
        if (if-nez(p0)) goto L_5;
      L_5:
        p0.equals(JSONObject.NULL);
      L_b:
        if (if-eqz(Object.equals(..))) goto L_10;
        return Value$Null.INSTANCE;
      L_10:
        if (if-eqz(Object.equals(..))) goto L_20;
        p0.booleanValue();
        new Value$BoolValue(Boolean.booleanValue(..));
        return new Value$BoolValue(..);
      L_20:
        if (if-eqz(Object.equals(..))) goto L_31;
        Boolean.booleanValue(..).intValue();
        new Value$IntValue(1, Object.equals(..));
        return new Value$IntValue(..);
      L_31:
        if (if-eqz(Object.equals(..))) goto L_41;
        Number.intValue(..).longValue();
        new Value$IntValue(Number.longValue(..), Object.equals(..));
        return new Value$IntValue(..);
      L_41:
        if (if-eqz(Object.equals(..))) goto L_51;
        Number.intValue(..).doubleValue();
        new Value$FloatValue(Number.doubleValue(..), Object.equals(..));
        return new Value$FloatValue(..);
      L_51:
        if (if-eqz(Object.equals(..))) goto L_62;
        Number.intValue(..).floatValue();
        new Value$FloatValue(Number.doubleValue(..), Object.equals(..));
        return new Value$FloatValue(..);
      L_62:
        if (if-eqz(Object.equals(..))) goto L_82;
        Number.floatValue(..).scale();
        if (if-lez(BigDecimal.scale(..))) goto L_78;
        Number.floatValue(..).doubleValue();
        new Value$FloatValue(BigDecimal.doubleValue(..), Object.equals(..));
        return new Value$FloatValue(..);
      L_78:
        Number.floatValue(..).longValue();
        new Value$IntValue(BigDecimal.longValue(..), Object.equals(..));
        return new Value$IntValue(..);
      L_82:
        if (if-eqz(Object.equals(..))) goto L_aa;
        Number.floatValue(..).longValue();
        Number.floatValue(..).doubleValue();
        if (if-nez(new Value$IntValue(..))) goto L_97;
      L_97:
      L_98:
        if (if-eqz(0)) goto L_a0;
        new Value$IntValue(Number.longValue(..), v4);
        return new Value$IntValue(..);
      L_a0:
        Number.floatValue(..).doubleValue();
        new Value$FloatValue(Number.doubleValue(..), Object.equals(..));
        return new Value$FloatValue(..);
      L_aa:
        if (if-eqz(Number.doubleValue(..))) goto L_b6;
        new Value$StringValue(Number.floatValue(..));
        return new Value$StringValue(..);
      L_b6:
        if (if-eqz(Number.doubleValue(..))) goto L_f4;
        Number.floatValue(..).length();
        ny4.m(0, JSONArray.length(..));
        ok0.p(ny4.m(..), 10);
        new ArrayList(ok0.p(..));
        ny4.m(..).iterator();
      L_d3:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_ee;
        Iterable.iterator(..).nextInt();
        Number.floatValue(..).opt(rp2.nextInt(..));
        ValueJson.INSTANCE.convert(JSONArray.opt(..));
        new ArrayList(..).add(ValueJson.convert(..));
      L_ee:
        new Value$ArrayValue(new ArrayList(..));
        return new Value$ArrayValue(..);
      L_f4:
        if (if-eqz(new ArrayList(..))) goto L_124;
        new LinkedHashMap();
        Number.floatValue(..).keys();
      L_103:
        JSONObject.keys(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_11e;
        JSONObject.keys(..).next();
        Iterator.next(..).getClass();
        Number.floatValue(..).opt(Iterator.next(..));
        new Value$ArrayValue(..).convert(JSONObject.opt(..));
        new LinkedHashMap(..).put(Iterator.next(..), ValueJson.convert(..));
      L_11e:
        new Value$ObjectValue(new LinkedHashMap(..));
        return new Value$ObjectValue(..);
      L_124:
        Number.floatValue(..).getClass();
        f35.a.getOrCreateKotlinClass(Object.getClass(..));
        g35.getOrCreateKotlinClass(..).getQualifiedName();
        new StringBuilder("unexpected JSONTokener output of type ");
        new StringBuilder(..).append(nz2.getQualifiedName(..));
        new StringBuilder(..).toString();
        new RulesEngine$EvaluationException$Parse(StringBuilder.toString(..));
        throw new RulesEngine$EvaluationException$Parse(..);
    }

    public final Value parse(String p0) {
        p0.getClass();
        new JSONTokener(p0);
        new JSONTokener(..).nextValue();
        ValueJson.convert(JSONTokener.nextValue(..));
        return ValueJson.convert(..);
        ValueJson.convert(..).getMessage();
        if (if-nez(Throwable.getMessage(..))) goto L_1c;
      L_1c:
        new RulesEngine$EvaluationException$Parse("unknown JSON error");
        throw new RulesEngine$EvaluationException$Parse(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.ValueKt
// ============================================================
package com.revenuecat.purchases.rules;

public final class ValueKt {
    private static final String JS_OBJECT_STRING = "[object Object]";
    private static final Regex NUMERIC_PREFIX_REGEX;

    static <clinit>() {
        new Regex("^[+-]?(\\d+\\.?\\d*|\\.\\d+)([eE][+-]?\\d+)?");
        NUMERIC_PREFIX_REGEX = new Regex(..);
        return;
    }

    public static final String jsArrayElementString(Value p0) {
        p0.getClass();
        if (if-nez(v0)) goto L_11;
        if (if-eqz(v0)) goto L_c;
      L_c:
        ValueKt.jsString(p0);
        return ValueKt.jsString(..);
      L_11:
        return "";
    }

    private static final String jsArrayJoin(List p0) {
        CollectionsKt.S(p0, ",", 0, 0, ValueKt$jsArrayJoin$1.INSTANCE, 30);
        return CollectionsKt.S(..);
    }

    private static final String jsNumberString(double p0) {
        Double.isNaN(p0, v5);
        if (if-eqz(Double.isNaN(..))) goto L_9;
        return "NaN";
      L_9:
        Double.isInfinite("NaN", v5);
        if (if-eqz(Double.isInfinite(..))) goto L_1b;
        if (if-lez("NaN")) goto L_18;
        return "Infinity";
      L_18:
        return "-Infinity";
      L_1b:
        if (if-nez(v2)) goto L_26;
        String.valueOf(0L, v1);
        return String.valueOf(..);
      L_26:
        String.valueOf(String.valueOf(..), v5);
        return String.valueOf(..);
    }

    public static final double jsParseFloat(Value p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_f;
        p0.getValue();
        return Value$IntValue.getValue(..);
      L_f:
        if (if-eqz(Value$IntValue.getValue(..))) goto L_1a;
        p0.getValue();
        return Value$FloatValue.getValue(..);
      L_1a:
        ValueKt.jsString(p0);
        ValueKt.parseFloatPrefix(ValueKt.jsString(..));
        return ValueKt.parseFloatPrefix(..);
    }

    public static final String jsString(Value p0) {
        p0.getClass();
        Intrinsics.c(p0, Value$Null.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_e;
        return "null";
      L_e:
        Intrinsics.c("null", Value$Undefined.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_19;
        return "undefined";
      L_19:
        if (if-eqz(Intrinsics.c(..))) goto L_2b;
        "undefined".getValue();
        if (if-eqz(Value$BoolValue.getValue(..))) goto L_28;
        return "true";
      L_28:
        return "false";
      L_2b:
        if (if-eqz(Intrinsics.c(..))) goto L_3a;
        "false".getValue();
        String.valueOf(Value$IntValue.getValue(..), v1);
        return String.valueOf(..);
      L_3a:
        if (if-eqz(Value$IntValue.getValue(..))) goto L_49;
        String.valueOf(..).getValue();
        ValueKt.jsNumberString(Value$FloatValue.getValue(..), v1);
        return ValueKt.jsNumberString(..);
      L_49:
        if (if-eqz(Value$FloatValue.getValue(..))) goto L_54;
        ValueKt.jsNumberString(..).getValue();
        return Value$StringValue.getValue(..);
      L_54:
        if (if-eqz(Value$FloatValue.getValue(..))) goto L_63;
        Value$StringValue.getValue(..).getItems();
        ValueKt.jsArrayJoin(Value$ArrayValue.getItems(..));
        return ValueKt.jsArrayJoin(..);
      L_63:
        if (if-eqz(ValueKt.jsArrayJoin(..))) goto L_6a;
        return "[object Object]";
      L_6a:
        ra0.d();
        return 0;
    }

    public static final double jsToNumber(Value p0) {
        p0.getClass();
        Intrinsics.c(p0, Value$Null.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_e;
        return 0L;
      L_e:
        Intrinsics.c(p0, Value$Undefined.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_19;
        return Color(0x7FF80000);
      L_19:
        if (if-eqz(Intrinsics.c(..))) goto L_29;
        p0.getValue();
        if (if-eqz(Value$BoolValue.getValue(..))) goto L_28;
        return Color(0x3FF00000);
      L_28:
        return 0L;
      L_29:
        if (if-eqz(Color(0x3FF00000))) goto L_35;
        Value$BoolValue.getValue(..).getValue();
        return Value$IntValue.getValue(..);
      L_35:
        if (if-eqz(Value$IntValue.getValue(..))) goto L_40;
        Value$BoolValue.getValue(..).getValue();
        return Value$FloatValue.getValue(..);
      L_40:
        if (if-eqz(Value$FloatValue.getValue(..))) goto L_65;
        Value$BoolValue.getValue(..).getValue();
        StringsKt.h0(Value$StringValue.getValue(..));
        StringsKt.h0(..).toString();
        Object.toString(..).length();
        if (if-nez(CharSequence.length(..))) goto L_59;
        return 0L;
      L_59:
        c.f(Object.toString(..));
        if (if-eqz(c.f(..))) goto L_64;
        c.f(..).doubleValue();
        return Double.doubleValue(..);
      L_64:
        return Color(0x7FF80000);
      L_65:
        if (if-eqz(Double.doubleValue(..))) goto L_6b;
      L_6b:
      L_6d:
        if (if-eqz(1)) goto L_70;
        return Color(0x7FF80000);
      L_70:
        ra0.d();
        return 0L;
    }

    public static final boolean looseEq(Value p0, Value p1) {
        p0.getClass();
        p1.getClass();
        if (if-nez(v0)) goto L_13e;
        if (if-eqz(v3)) goto L_12;
      L_12:
        if (if-eqz(v0)) goto L_1b;
        if (if-eqz(v3)) goto L_1b;
        return 1;
      L_1b:
        if (if-nez(v0)) goto L_13d;
        if (if-eqz(v0)) goto L_23;
      L_23:
        if (if-eqz(v0)) goto L_3b;
        if (if-eqz(v0)) goto L_3b;
        p0.getValue();
        p1.getValue();
        if (if-ne(Value$BoolValue.getValue(..), Value$BoolValue.getValue(..))) goto L_3a;
        return 1;
      L_3a:
        return 0;
      L_3b:
        if (if-eqz(v0)) goto L_54;
        if (if-eqz(v0)) goto L_54;
        Value$BoolValue.getValue(..).getValue();
        Value$BoolValue.getValue(..).getValue();
        Intrinsics.c(Value$StringValue.getValue(..), Value$StringValue.getValue(..));
        return Intrinsics.c(..);
      L_54:
        if (if-eqz(v0)) goto L_6e;
        if (if-eqz(v3)) goto L_6e;
        Intrinsics.c(..).getValue();
        Value$StringValue.getValue(..).getValue();
        if (if-nez(Value$IntValue.getValue(..))) goto L_6d;
        return 1;
      L_6d:
        return 0;
      L_6e:
        if (if-eqz(Value$IntValue.getValue(..))) goto L_88;
        if (if-eqz(v4)) goto L_88;
        Value$IntValue.getValue(..).getValue();
        Value$StringValue.getValue(..).getValue();
        if (if-nez(Value$FloatValue.getValue(..))) goto L_87;
        return 1;
      L_87:
        return 0;
      L_88:
        if (if-eqz(v0)) goto L_a1;
        if (if-eqz(v0)) goto L_a1;
        Value$FloatValue.getValue(..).getValue();
        Value$StringValue.getValue(..).getValue();
        if (if-nez(Value$FloatValue.getValue(..))) goto L_a0;
        return 1;
      L_a0:
        return 0;
      L_a1:
        if (if-eqz(Value$IntValue.getValue(..))) goto L_ba;
        if (if-eqz(v0)) goto L_ba;
        Value$FloatValue.getValue(..).getValue();
        Value$StringValue.getValue(..).getValue();
        if (if-nez(Value$IntValue.getValue(..))) goto L_b9;
        return 1;
      L_b9:
        return 0;
      L_ba:
        if (if-eqz(v0)) goto L_c3;
        if (if-eqz(Value$FloatValue.getValue(..))) goto L_c3;
        return 0;
      L_c3:
        if (if-eqz(Value$FloatValue.getValue(..))) goto L_cc;
        if (if-eqz(v4)) goto L_cc;
        return 0;
      L_cc:
        if (if-eqz(v0)) goto L_d3;
        if (if-eqz(v4)) goto L_d3;
        return 0;
      L_d3:
        if (if-eqz(Value$FloatValue.getValue(..))) goto L_da;
        if (if-eqz(v4)) goto L_da;
        return 0;
      L_da:
        if (if-eqz(v0)) goto L_f0;
        Value$IntValue.getValue(..).getItems();
        ValueKt.jsArrayJoin(Value$ArrayValue.getItems(..));
        new Value$StringValue(ValueKt.jsArrayJoin(..));
        ValueKt.looseEq(new Value$StringValue(..), Value$StringValue.getValue(..));
        return ValueKt.looseEq(..);
      L_f0:
        if (if-eqz(new Value$StringValue(..))) goto L_108;
        Value$StringValue.getValue(..).getItems();
        ValueKt.jsArrayJoin(Value$ArrayValue.getItems(..));
        new Value$StringValue(ValueKt.jsArrayJoin(..));
        ValueKt.looseEq(ValueKt.looseEq(..), new Value$StringValue(..));
        return ValueKt.looseEq(..);
      L_108:
        if (if-eqz(Value$FloatValue.getValue(..))) goto L_116;
        new Value$StringValue("[object Object]");
        ValueKt.looseEq(new Value$StringValue(..), ValueKt.jsArrayJoin(..));
        return ValueKt.looseEq(..);
      L_116:
        if (if-eqz(Value$FloatValue.getValue(..))) goto L_124;
        new Value$StringValue("[object Object]");
        ValueKt.looseEq(ValueKt.looseEq(..), new Value$StringValue(..));
        return ValueKt.looseEq(..);
      L_124:
        ValueKt.looseEq(..).toNumberOrNull$purchases_defaultsRelease();
        if (if-eqz(Value.toNumberOrNull$purchases_defaultsRelease(..))) goto L_13d;
        Double.doubleValue();
        new Value$StringValue(..).toNumberOrNull$purchases_defaultsRelease();
        if (if-eqz(Value.toNumberOrNull$purchases_defaultsRelease(..))) goto L_13d;
        Double.doubleValue();
        if (if-nez(Double.doubleValue(..))) goto L_13d;
        return 1;
      L_13d:
        return 0;
      L_13e:
        if (if-nez("[object Object]")) goto L_147;
        if (if-eqz(Double.doubleValue(..))) goto L_145;
      L_145:
      L_147:
      L_148:
        if (if-nez("[object Object]")) goto L_153;
        if (if-eqz(new Value$StringValue(..))) goto L_151;
      L_151:
      L_153:
      L_154:
        if (if-eqz(1)) goto L_159;
        if (if-eqz(1)) goto L_159;
        return 1;
      L_159:
        return 0;
    }

    private static final double parseFloatPrefix(String p0) {
        p0.length();
      L_6:
        if (if-ge(0, String.length(..))) goto L_1e;
        p0.charAt(0);
        CharsKt.b(String.charAt(..));
        if (if-nez(CharsKt.b(..))) goto L_1b;
        p0.length();
        p0.subSequence(0, String.length(..));
      L_1b:
      L_1e:
      L_20:
        "".toString();
        Object.toString(..).length();
        if (if-nez(String.length(..))) goto L_2b;
      L_2b:
        d.t(Object.toString(..), "Infinity", 0);
        if (if-eqz(d.t(..))) goto L_34;
      L_34:
        d.t(Object.toString(..), "-Infinity", 0);
        if (if-eqz(d.t(..))) goto L_3f;
        return Color(0xFFF00000);
      L_3f:
        d.t(Object.toString(..), "+Infinity", 0);
        if (if-eqz(d.t(..))) goto L_4a;
      L_47:
        return Color(0x7FF00000);
      L_4a:
        Regex.a(ValueKt.NUMERIC_PREFIX_REGEX, Object.toString(..));
        if (if-nez(Regex.a(..))) goto L_53;
      L_53:
        Regex.a(..).c();
        if (if-eqz(d)) goto L_5c;
      L_5c:
        Regex.a(..).getValue();
        c.f(cn3.getValue(..));
        if (if-eqz(c.f(..))) goto L_6b;
        c.f(..).doubleValue();
        return Double.doubleValue(..);
      L_6b:
        return Color(0x7FF80000);
    }

    public static final boolean strictEq(Value p0, Value p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(v0)) goto L_10;
        if (if-eqz(v0)) goto L_10;
        return 1;
      L_10:
        if (if-eqz(v0)) goto L_19;
        if (if-eqz(v0)) goto L_19;
        return 1;
      L_19:
        if (if-eqz(v0)) goto L_32;
        if (if-eqz(v0)) goto L_32;
        p0.getValue();
        p1.getValue();
        if (if-ne(Value$BoolValue.getValue(..), Value$BoolValue.getValue(..))) goto L_31;
        return 1;
      L_31:
        return 0;
      L_32:
        if (if-eqz(v0)) goto L_4c;
        if (if-eqz(v3)) goto L_4c;
        Value$BoolValue.getValue(..).getValue();
        Value$BoolValue.getValue(..).getValue();
        if (if-nez(Value$IntValue.getValue(..))) goto L_4b;
        return 1;
      L_4b:
        return 0;
      L_4c:
        if (if-eqz(Value$IntValue.getValue(..))) goto L_66;
        if (if-eqz(v4)) goto L_66;
        Value$IntValue.getValue(..).getValue();
        Value$BoolValue.getValue(..).getValue();
        if (if-nez(Value$FloatValue.getValue(..))) goto L_65;
        return 1;
      L_65:
        return 0;
      L_66:
        if (if-eqz(v0)) goto L_7f;
        if (if-eqz(v0)) goto L_7f;
        Value$FloatValue.getValue(..).getValue();
        Value$BoolValue.getValue(..).getValue();
        if (if-nez(Value$FloatValue.getValue(..))) goto L_7e;
        return 1;
      L_7e:
        return 0;
      L_7f:
        if (if-eqz(Value$IntValue.getValue(..))) goto L_98;
        if (if-eqz(v0)) goto L_98;
        Value$FloatValue.getValue(..).getValue();
        Value$BoolValue.getValue(..).getValue();
        if (if-nez(Value$IntValue.getValue(..))) goto L_97;
        return 1;
      L_97:
        return 0;
      L_98:
        if (if-eqz(v0)) goto L_b1;
        if (if-eqz(v0)) goto L_b1;
        Value$IntValue.getValue(..).getValue();
        Value$BoolValue.getValue(..).getValue();
        Intrinsics.c(Value$StringValue.getValue(..), Value$StringValue.getValue(..));
        return Intrinsics.c(..);
      L_b1:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.RulesEngine$EvaluationException
// ============================================================
package com.revenuecat.purchases.rules;

public abstract class RulesEngine$EvaluationException extends Exception {
    private RulesEngine$EvaluationException(String p0) {
        new Exception(p0);
        return;
    }

    public RulesEngine$EvaluationException(String p0, DefaultConstructorMarker p1) {
        new RulesEngine$EvaluationException(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.RulesEngine$EvaluationException$Parse
// ============================================================
package com.revenuecat.purchases.rules;

public final class RulesEngine$EvaluationException$Parse extends RulesEngine$EvaluationException {
    private final String reason;

    public RulesEngine$EvaluationException$Parse(String p0) {
        p0.getClass();
        new StringBuilder("failed to parse predicate JSON: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        new RulesEngine$EvaluationException(StringBuilder.toString(..), 0);
        reason = p0;
        return;
    }

    public static RulesEngine$EvaluationException$Parse copy$default(RulesEngine$EvaluationException$Parse p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(reason);
        return RulesEngine$EvaluationException$Parse.copy(..);
    }

    public final String component1() {
        return reason;
    }

    public final RulesEngine$EvaluationException$Parse copy(String p0) {
        p0.getClass();
        new RulesEngine$EvaluationException$Parse(p0);
        return new RulesEngine$EvaluationException$Parse(..);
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

    public final String getReason() {
        return reason;
    }

    public int hashCode() {
        reason.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Parse(reason=");
        sx2.r(new StringBuilder(..), reason, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.RulesEngine$EvaluationException$TypeMismatch
// ============================================================
package com.revenuecat.purchases.rules;

public final class RulesEngine$EvaluationException$TypeMismatch extends RulesEngine$EvaluationException {
    private final String detail;

    public RulesEngine$EvaluationException$TypeMismatch(String p0) {
        p0.getClass();
        new StringBuilder("type mismatch: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        new RulesEngine$EvaluationException(StringBuilder.toString(..), 0);
        detail = p0;
        return;
    }

    public static RulesEngine$EvaluationException$TypeMismatch copy$default(RulesEngine$EvaluationException$TypeMismatch p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(detail);
        return RulesEngine$EvaluationException$TypeMismatch.copy(..);
    }

    public final String component1() {
        return detail;
    }

    public final RulesEngine$EvaluationException$TypeMismatch copy(String p0) {
        p0.getClass();
        new RulesEngine$EvaluationException$TypeMismatch(p0);
        return new RulesEngine$EvaluationException$TypeMismatch(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(detail, detail);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getDetail() {
        return detail;
    }

    public int hashCode() {
        detail.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("TypeMismatch(detail=");
        sx2.r(new StringBuilder(..), detail, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.RulesEngine$EvaluationException$Unknown
// ============================================================
package com.revenuecat.purchases.rules;

public final class RulesEngine$EvaluationException$Unknown extends RulesEngine$EvaluationException {
    private final String reason;

    public RulesEngine$EvaluationException$Unknown(String p0) {
        p0.getClass();
        new StringBuilder("unknown error: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        new RulesEngine$EvaluationException(StringBuilder.toString(..), 0);
        reason = p0;
        return;
    }

    public static RulesEngine$EvaluationException$Unknown copy$default(RulesEngine$EvaluationException$Unknown p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(reason);
        return RulesEngine$EvaluationException$Unknown.copy(..);
    }

    public final String component1() {
        return reason;
    }

    public final RulesEngine$EvaluationException$Unknown copy(String p0) {
        p0.getClass();
        new RulesEngine$EvaluationException$Unknown(p0);
        return new RulesEngine$EvaluationException$Unknown(..);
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

    public final String getReason() {
        return reason;
    }

    public int hashCode() {
        reason.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Unknown(reason=");
        sx2.r(new StringBuilder(..), reason, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.RulesEngine$EvaluationException$UnresolvedVariable
// ============================================================
package com.revenuecat.purchases.rules;

public final class RulesEngine$EvaluationException$UnresolvedVariable extends RulesEngine$EvaluationException {
    private final String path;

    public RulesEngine$EvaluationException$UnresolvedVariable(String p0) {
        p0.getClass();
        new StringBuilder("unresolved variable: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        new RulesEngine$EvaluationException(StringBuilder.toString(..), 0);
        path = p0;
        return;
    }

    public static RulesEngine$EvaluationException$UnresolvedVariable copy$default(RulesEngine$EvaluationException$UnresolvedVariable p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(path);
        return RulesEngine$EvaluationException$UnresolvedVariable.copy(..);
    }

    public final String component1() {
        return path;
    }

    public final RulesEngine$EvaluationException$UnresolvedVariable copy(String p0) {
        p0.getClass();
        new RulesEngine$EvaluationException$UnresolvedVariable(p0);
        return new RulesEngine$EvaluationException$UnresolvedVariable(..);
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
        new StringBuilder("UnresolvedVariable(path=");
        sx2.r(new StringBuilder(..), path, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.RulesEngine$EvaluationException$UnsupportedOperator
// ============================================================
package com.revenuecat.purchases.rules;

public final class RulesEngine$EvaluationException$UnsupportedOperator extends RulesEngine$EvaluationException {
    private final String name;

    public RulesEngine$EvaluationException$UnsupportedOperator(String p0) {
        p0.getClass();
        new StringBuilder("unsupported operator: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        new RulesEngine$EvaluationException(StringBuilder.toString(..), 0);
        name = p0;
        return;
    }

    public static RulesEngine$EvaluationException$UnsupportedOperator copy$default(RulesEngine$EvaluationException$UnsupportedOperator p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(name);
        return RulesEngine$EvaluationException$UnsupportedOperator.copy(..);
    }

    public final String component1() {
        return name;
    }

    public final RulesEngine$EvaluationException$UnsupportedOperator copy(String p0) {
        p0.getClass();
        new RulesEngine$EvaluationException$UnsupportedOperator(p0);
        return new RulesEngine$EvaluationException$UnsupportedOperator(..);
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
        return 1;
    }

    public final String getName() {
        return name;
    }

    public int hashCode() {
        name.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("UnsupportedOperator(name=");
        sx2.r(new StringBuilder(..), name, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.Value$ArrayValue
// ============================================================
package com.revenuecat.purchases.rules;

public final class Value$ArrayValue extends Value {
    private final List items;

    public Value$ArrayValue(List p0) {
        p0.getClass();
        new Value(0);
        items = p0;
        return;
    }

    public static Value$ArrayValue copy$default(Value$ArrayValue p0, List p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(items);
        return Value$ArrayValue.copy(..);
    }

    public final List component1() {
        return items;
    }

    public final Value$ArrayValue copy(List p0) {
        p0.getClass();
        new Value$ArrayValue(p0);
        return new Value$ArrayValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(items, items);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final List getItems() {
        return items;
    }

    public int hashCode() {
        items.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ArrayValue(items=");
        db0.q(new StringBuilder(..), items, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.Value$BoolValue
// ============================================================
package com.revenuecat.purchases.rules;

public final class Value$BoolValue extends Value {
    private final boolean value;

    public Value$BoolValue(boolean p0) {
        new Value(0);
        value = p0;
        return;
    }

    public static Value$BoolValue copy$default(Value$BoolValue p0, boolean p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(value);
        return Value$BoolValue.copy(..);
    }

    public final boolean component1() {
        return value;
    }

    public final Value$BoolValue copy(boolean p0) {
        new Value$BoolValue(p0);
        return new Value$BoolValue(..);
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
// CLASS: com.revenuecat.purchases.rules.Value$FloatValue
// ============================================================
package com.revenuecat.purchases.rules;

public final class Value$FloatValue extends Value {
    private final double value;

    public Value$FloatValue(double p0) {
        new Value(0);
        value = p0;
        return;
    }

    public static Value$FloatValue copy$default(Value$FloatValue p0, double p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(value, v2);
        return Value$FloatValue.copy(..);
    }

    public final double component1() {
        return value;
    }

    public final Value$FloatValue copy(double p0) {
        new Value$FloatValue(p0, v2);
        return new Value$FloatValue(..);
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
        new StringBuilder("FloatValue(value=");
        new StringBuilder(..).append(value, v2);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.Value$IntValue
// ============================================================
package com.revenuecat.purchases.rules;

public final class Value$IntValue extends Value {
    private final long value;

    public Value$IntValue(long p0) {
        new Value(0);
        value = p0;
        return;
    }

    public static Value$IntValue copy$default(Value$IntValue p0, long p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(value, v2);
        return Value$IntValue.copy(..);
    }

    public final long component1() {
        return value;
    }

    public final Value$IntValue copy(long p0) {
        new Value$IntValue(p0, v2);
        return new Value$IntValue(..);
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
// CLASS: com.revenuecat.purchases.rules.Value$Null
// ============================================================
package com.revenuecat.purchases.rules;

public final class Value$Null extends Value {
    public static final Value$Null INSTANCE;

    static <clinit>() {
        new Value$Null();
        INSTANCE = new Value$Null(..);
        return;
    }

    private Value$Null() {
        new Value(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.Value$ObjectValue
// ============================================================
package com.revenuecat.purchases.rules;

public final class Value$ObjectValue extends Value {
    private final Map entries;

    public Value$ObjectValue(Map p0) {
        p0.getClass();
        new Value(0);
        entries = p0;
        return;
    }

    public static Value$ObjectValue copy$default(Value$ObjectValue p0, Map p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(entries);
        return Value$ObjectValue.copy(..);
    }

    public final Map component1() {
        return entries;
    }

    public final Value$ObjectValue copy(Map p0) {
        p0.getClass();
        new Value$ObjectValue(p0);
        return new Value$ObjectValue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(entries, entries);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Map getEntries() {
        return entries;
    }

    public int hashCode() {
        entries.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ObjectValue(entries=");
        xp5.o(new StringBuilder(..), entries, 41);
        return xp5.o(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.Value$StringValue
// ============================================================
package com.revenuecat.purchases.rules;

public final class Value$StringValue extends Value {
    private final String value;

    public Value$StringValue(String p0) {
        p0.getClass();
        new Value(0);
        value = p0;
        return;
    }

    public static Value$StringValue copy$default(Value$StringValue p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(value);
        return Value$StringValue.copy(..);
    }

    public final String component1() {
        return value;
    }

    public final Value$StringValue copy(String p0) {
        p0.getClass();
        new Value$StringValue(p0);
        return new Value$StringValue(..);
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
// CLASS: com.revenuecat.purchases.rules.Value$Undefined
// ============================================================
package com.revenuecat.purchases.rules;

public final class Value$Undefined extends Value {
    public static final Value$Undefined INSTANCE;

    static <clinit>() {
        new Value$Undefined();
        INSTANCE = new Value$Undefined(..);
        return;
    }

    private Value$Undefined() {
        new Value(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.rules.ValueKt$jsArrayJoin$1
// ============================================================
package com.revenuecat.purchases.rules;

final class ValueKt$jsArrayJoin$1 extends Lambda {
    public static final ValueKt$jsArrayJoin$1 INSTANCE;

    static <clinit>() {
        new ValueKt$jsArrayJoin$1();
        INSTANCE = new ValueKt$jsArrayJoin$1(..);
        return;
    }

    public ValueKt$jsArrayJoin$1() {
        new Lambda(1);
        return;
    }

    public final CharSequence invoke(Value p0) {
        p0.getClass();
        ValueKt.jsArrayElementString(p0);
        return ValueKt.jsArrayElementString(..);
    }

    public Object invoke(Object p0) {
        ValueKt$jsArrayJoin$1.invoke(p0);
        return ValueKt$jsArrayJoin$1.invoke(..);
    }

}

