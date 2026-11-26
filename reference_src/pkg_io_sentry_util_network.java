// Package bundle: io.sentry.util.network (5 classes)

// ============================================================
// CLASS: io.sentry.util.network.AppClass_598 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.util.network.AppClass_598
package io.sentry.util.network;

public abstract class AppClass_598 /* orig: a */ {
    public static final int[] a;

    static <clinit>() {
        JsonToken.values();
        a = JsonToken.values(..);
        JsonToken.BEGIN_OBJECT.ordinal();
        JsonToken.BEGIN_ARRAY.ordinal();
        JsonToken.STRING.ordinal();
        JsonToken.NUMBER.ordinal();
        JsonToken.BOOLEAN.ordinal();
        JsonToken.NULL.ordinal();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.util.network.AppClass_599 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.util.network.AppClass_599
package io.sentry.util.network;

public abstract class AppClass_599 /* orig: b */ {
    public abstract c a(Object p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.util.network.AppClass_600 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.util.network.AppClass_600
package io.sentry.util.network;

public abstract class AppClass_600 /* orig: c */ {
    public abstract LinkedHashMap a(Object p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.util.network.AppClass_601 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.util.network.AppClass_601
package io.sentry.util.network;

public final class AppClass_601 /* orig: d */ {
    public String a;
    public Integer b;
    public Long c;
    public Long d;
    public k e;
    public k f;

    public final String toString() {
        new StringBuilder("NetworkRequestData{method='");
        new StringBuilder(..).append(a);
        new StringBuilder(..).append("', statusCode=");
        new StringBuilder(..).append(b);
        new StringBuilder(..).append(", requestBodySize=");
        new StringBuilder(..).append(c);
        new StringBuilder(..).append(", responseBodySize=");
        new StringBuilder(..).append(d);
        new StringBuilder(..).append(", request=");
        new StringBuilder(..).append(e);
        new StringBuilder(..).append(", response=");
        new StringBuilder(..).append(f);
        new StringBuilder(..).append(125);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.sentry.util.network.NetworkBody$NetworkBodyWarning
// ============================================================
package io.sentry.util.network;

public final class NetworkBody$NetworkBodyWarning extends Enum {
    private static final NetworkBody$NetworkBodyWarning[] $VALUES;
    public static final NetworkBody$NetworkBodyWarning BODY_PARSE_ERROR;
    public static final NetworkBody$NetworkBodyWarning INVALID_JSON;
    public static final NetworkBody$NetworkBodyWarning JSON_TRUNCATED;
    public static final NetworkBody$NetworkBodyWarning TEXT_TRUNCATED;
    private final String value;

    private static NetworkBody$NetworkBodyWarning[] $values() {
        return v0;
    }

    static <clinit>() {
        new NetworkBody$NetworkBodyWarning("JSON_TRUNCATED", 0, "JSON_TRUNCATED");
        JSON_TRUNCATED = new NetworkBody$NetworkBodyWarning(..);
        new NetworkBody$NetworkBodyWarning("TEXT_TRUNCATED", 1, "TEXT_TRUNCATED");
        TEXT_TRUNCATED = new NetworkBody$NetworkBodyWarning(..);
        new NetworkBody$NetworkBodyWarning("INVALID_JSON", 2, "INVALID_JSON");
        INVALID_JSON = new NetworkBody$NetworkBodyWarning(..);
        new NetworkBody$NetworkBodyWarning("BODY_PARSE_ERROR", 3, "BODY_PARSE_ERROR");
        BODY_PARSE_ERROR = new NetworkBody$NetworkBodyWarning(..);
        NetworkBody$NetworkBodyWarning.$values();
        $VALUES = NetworkBody$NetworkBodyWarning.$values(..);
        return;
    }

    private NetworkBody$NetworkBodyWarning(String p0, int p1, String p2) {
        new Enum(p0, p1);
        value = p2;
        return;
    }

    public static NetworkBody$NetworkBodyWarning valueOf(String p0) {
        Enum.valueOf(NetworkBody$NetworkBodyWarning.class, p0);
        return Enum.valueOf(..);
    }

    public static NetworkBody$NetworkBodyWarning[] values() {
        NetworkBody$NetworkBodyWarning[].clone();
        return NetworkBody$NetworkBodyWarning[].clone(..);
    }

    public String getValue() {
        return value;
    }

}

