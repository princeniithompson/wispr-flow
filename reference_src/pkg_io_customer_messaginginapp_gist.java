// Package bundle: io.customer.messaginginapp.gist (5 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.gist.GistEnvironment
// ============================================================
package io.customer.messaginginapp.gist;

public abstract class GistEnvironment extends Enum {
    private static final qm1 $ENTRIES;
    private static final GistEnvironment[] $VALUES;
    public static final GistEnvironment DEV;
    public static final GistEnvironment LOCAL;
    public static final GistEnvironment PROD;

    private static final GistEnvironment[] $values() {
        return v0;
    }

    static <clinit>() {
        new GistEnvironment$DEV("DEV", 0);
        DEV = new GistEnvironment$DEV(..);
        new GistEnvironment$LOCAL("LOCAL", 1);
        LOCAL = new GistEnvironment$LOCAL(..);
        new GistEnvironment$PROD("PROD", 2);
        PROD = new GistEnvironment$PROD(..);
        GistEnvironment.$values();
        $VALUES = GistEnvironment.$values(..);
        a.a(GistEnvironment.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private GistEnvironment(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public GistEnvironment(String p0, int p1, DefaultConstructorMarker p2) {
        new GistEnvironment(p0, p1);
        return;
    }

    public static qm1 getEntries() {
        return GistEnvironment.$ENTRIES;
    }

    public static GistEnvironment valueOf(String p0) {
        Enum.valueOf(GistEnvironment.class, p0);
        return Enum.valueOf(..);
    }

    public static GistEnvironment[] values() {
        GistEnvironment.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.GistEnvironmentEndpoints
// ============================================================
package io.customer.messaginginapp.gist;

public abstract class GistEnvironmentEndpoints {
    public abstract String getEngineApiUrl() {
        // native or abstract
    }

    public abstract String getGistQueueApiUrl() {
        // native or abstract
    }

    public abstract String getGistRendererUrl() {
        // native or abstract
    }

    public abstract String getSseApiUrl() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.GistEnvironment$DEV
// ============================================================
package io.customer.messaginginapp.gist;

final class GistEnvironment$DEV extends GistEnvironment {
    public GistEnvironment$DEV(String p0, int p1) {
        new GistEnvironment(p0, p1, 0);
        return;
    }

    public String getEngineApiUrl() {
        return "https://engine.api.dev.gist.build";
    }

    public String getGistQueueApiUrl() {
        return "https://consumer.dev.inapp.customer.io";
    }

    public String getGistRendererUrl() {
        return "https://renderer.gist.build/3.0";
    }

    public String getSseApiUrl() {
        return "https://realtime.cloud.dev.gist.build/api/v3/sse";
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.GistEnvironment$LOCAL
// ============================================================
package io.customer.messaginginapp.gist;

final class GistEnvironment$LOCAL extends GistEnvironment {
    public GistEnvironment$LOCAL(String p0, int p1) {
        new GistEnvironment(p0, p1, 0);
        return;
    }

    public String getEngineApiUrl() {
        return "http://engine.api.local.gist.build:82";
    }

    public String getGistQueueApiUrl() {
        return "http://queue.api.local.gist.build:86";
    }

    public String getGistRendererUrl() {
        return "https://renderer.gist.build/3.0";
    }

    public String getSseApiUrl() {
        return "https://realtime.cloud.dev.gist.build/api/v3/sse";
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.GistEnvironment$PROD
// ============================================================
package io.customer.messaginginapp.gist;

final class GistEnvironment$PROD extends GistEnvironment {
    public GistEnvironment$PROD(String p0, int p1) {
        new GistEnvironment(p0, p1, 0);
        return;
    }

    public String getEngineApiUrl() {
        return "https://engine.api.gist.build";
    }

    public String getGistQueueApiUrl() {
        return "https://consumer.inapp.customer.io";
    }

    public String getGistRendererUrl() {
        return "https://renderer.gist.build/3.0";
    }

    public String getSseApiUrl() {
        return "https://realtime.inapp.customer.io/api/v3/sse";
    }

}

