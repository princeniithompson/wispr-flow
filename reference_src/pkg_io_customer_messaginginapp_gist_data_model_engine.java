// Package bundle: io.customer.messaginginapp.gist.data.model.engine (1 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.model.engine.EngineWebConfiguration
// ============================================================
package io.customer.messaginginapp.gist.data.model.engine;

public final class EngineWebConfiguration {
    private final Map customAttributes;
    private final String dataCenter;
    private final String endpoint;
    private final String instanceId;
    private final boolean livePreview;
    private final String messageId;
    private final Map properties;
    private final String siteId;

    public EngineWebConfiguration(String p0, String p1, String p2, String p3, String p4, boolean p5, Map p6, Map p7) {
        g.A(p0, p1, p2, p3, p4);
        new Object();
        siteId = p0;
        dataCenter = p1;
        messageId = p2;
        instanceId = p3;
        endpoint = p4;
        livePreview = p5;
        properties = p6;
        customAttributes = p7;
        return;
    }

    public EngineWebConfiguration(String p0, String p1, String p2, String p3, String p4, boolean p5, Map p6, Map p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(0)) goto L_12;
      L_12:
      L_14:
        if (if-eqz(p8)) goto L_21;
      L_21:
      L_2a:
        new EngineWebConfiguration(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static EngineWebConfiguration copy$default(EngineWebConfiguration p0, String p1, String p2, String p3, String p4, String p5, boolean p6, Map p7, Map p8, int p9, Object p10) {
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
        p0.copy(siteId, dataCenter, messageId, instanceId, endpoint, livePreview, properties, customAttributes);
        return EngineWebConfiguration.copy(..);
    }

    public final String component1() {
        return siteId;
    }

    public final String component2() {
        return dataCenter;
    }

    public final String component3() {
        return messageId;
    }

    public final String component4() {
        return instanceId;
    }

    public final String component5() {
        return endpoint;
    }

    public final boolean component6() {
        return livePreview;
    }

    public final Map component7() {
        return properties;
    }

    public final Map component8() {
        return customAttributes;
    }

    public final EngineWebConfiguration copy(String p0, String p1, String p2, String p3, String p4, boolean p5, Map p6, Map p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new EngineWebConfiguration(p0, p1, p2, p3, p4, p5, p6, p7);
        return new EngineWebConfiguration(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(siteId, siteId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(dataCenter, dataCenter);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(messageId, messageId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(instanceId, instanceId);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(endpoint, endpoint);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        if (if-eq(livePreview, livePreview)) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(properties, properties);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(customAttributes, customAttributes);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        return 1;
    }

    public final Map getCustomAttributes() {
        return customAttributes;
    }

    public final String getDataCenter() {
        return dataCenter;
    }

    public final String getEndpoint() {
        return endpoint;
    }

    public final String getInstanceId() {
        return instanceId;
    }

    public final boolean getLivePreview() {
        return livePreview;
    }

    public final String getMessageId() {
        return messageId;
    }

    public final Map getProperties() {
        return properties;
    }

    public final String getSiteId() {
        return siteId;
    }

    public int hashCode() {
        siteId.hashCode();
        xp5.f(String.hashCode(..), dataCenter, 31);
        xp5.f(xp5.f(..), messageId, 31);
        xp5.f(xp5.f(..), instanceId, 31);
        xp5.f(xp5.f(..), endpoint, 31);
        xp5.e(xp5.f(..), 31, livePreview);
        if (if-nez(properties)) goto L_2e;
      L_2e:
        0.hashCode();
      L_32:
        if (if-nez(customAttributes)) goto L_39;
      L_39:
        customAttributes.hashCode();
      L_3d:
        return xp5.e(..);
    }

    public String toString() {
        g.m("EngineWebConfiguration(siteId=", siteId, ", dataCenter=", dataCenter, ", messageId=");
        xp5.x(g.m(..), messageId, ", instanceId=", instanceId, ", endpoint=");
        xp5.y(g.m(..), endpoint, ", livePreview=", livePreview, ", properties=");
        g.m(..).append(properties);
        g.m(..).append(", customAttributes=");
        g.m(..).append(customAttributes);
        g.m(..).append(")");
        g.m(..).toString();
        return StringBuilder.toString(..);
    }

}

