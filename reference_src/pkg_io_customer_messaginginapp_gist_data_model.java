// Package bundle: io.customer.messaginginapp.gist.data.model (7 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.model.BroadcastFrequency
// ============================================================
package io.customer.messaginginapp.gist.data.model;

public final class BroadcastFrequency {
    private final int count;
    private final int delay;
    private final boolean ignoreDismiss;

    public BroadcastFrequency(int p0, int p1, boolean p2) {
        new Object();
        count = p0;
        delay = p1;
        ignoreDismiss = p2;
        return;
    }

    public BroadcastFrequency(int p0, int p1, boolean p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        new BroadcastFrequency(p0, p1, 0);
        return;
    }

    public static BroadcastFrequency copy$default(BroadcastFrequency p0, int p1, int p2, boolean p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(count, delay, ignoreDismiss);
        return BroadcastFrequency.copy(..);
    }

    public final int component1() {
        return count;
    }

    public final int component2() {
        return delay;
    }

    public final boolean component3() {
        return ignoreDismiss;
    }

    public final BroadcastFrequency copy(int p0, int p1, boolean p2) {
        new BroadcastFrequency(p0, p1, p2);
        return new BroadcastFrequency(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(count, count)) goto L_13;
        return 0;
      L_13:
        if (if-eq(delay, delay)) goto L_1a;
        return 0;
      L_1a:
        if (if-eq(ignoreDismiss, ignoreDismiss)) goto L_21;
        return 0;
      L_21:
        return 1;
    }

    public final int getCount() {
        return count;
    }

    public final int getDelay() {
        return delay;
    }

    public final boolean getIgnoreDismiss() {
        return ignoreDismiss;
    }

    public int hashCode() {
        Integer.hashCode(count);
        sx2.a(delay, Integer.hashCode(..), 31);
        Boolean.hashCode(ignoreDismiss);
        return Boolean.hashCode(..);
    }

    public String toString() {
        sx2.x("BroadcastFrequency(count=", count, delay, ", delay=", ", ignoreDismiss=");
        g.k(sx2.x(..), ignoreDismiss, ")");
        return g.k(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.model.BroadcastProperties
// ============================================================
package io.customer.messaginginapp.gist.data.model;

public final class BroadcastProperties {
    private final BroadcastFrequency frequency;

    public BroadcastProperties(BroadcastFrequency p0) {
        p0.getClass();
        new Object();
        frequency = p0;
        return;
    }

    public static BroadcastProperties copy$default(BroadcastProperties p0, BroadcastFrequency p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(frequency);
        return BroadcastProperties.copy(..);
    }

    public final BroadcastFrequency component1() {
        return frequency;
    }

    public final BroadcastProperties copy(BroadcastFrequency p0) {
        p0.getClass();
        new BroadcastProperties(p0);
        return new BroadcastProperties(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(frequency, frequency);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final BroadcastFrequency getFrequency() {
        return frequency;
    }

    public int hashCode() {
        frequency.hashCode();
        return BroadcastFrequency.hashCode(..);
    }

    public String toString() {
        new StringBuilder("BroadcastProperties(frequency=");
        new StringBuilder(..).append(frequency);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.model.GistProperties
// ============================================================
package io.customer.messaginginapp.gist.data.model;

public final class GistProperties {
    private final BroadcastProperties broadcast;
    private final String campaignId;
    private final String elementId;
    private final String overlayColor;
    private final boolean persistent;
    private final MessagePosition position;
    private final String routeRule;

    public GistProperties(String p0, String p1, String p2, MessagePosition p3, boolean p4, String p5, BroadcastProperties p6) {
        p3.getClass();
        new Object();
        routeRule = p0;
        elementId = p1;
        campaignId = p2;
        position = p3;
        persistent = p4;
        overlayColor = p5;
        broadcast = p6;
        return;
    }

    public static GistProperties copy$default(GistProperties p0, String p1, String p2, String p3, MessagePosition p4, boolean p5, String p6, BroadcastProperties p7, int p8, Object p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_c;
      L_c:
        if (if-eqz(p9)) goto L_12;
      L_12:
        if (if-eqz(p9)) goto L_18;
      L_18:
        if (if-eqz(p9)) goto L_1e;
      L_1e:
        if (if-eqz(p9)) goto L_24;
      L_24:
        if (if-eqz(p8)) goto L_2a;
      L_2a:
        p0.copy(routeRule, elementId, campaignId, position, persistent, overlayColor, broadcast);
        return GistProperties.copy(..);
    }

    public final String component1() {
        return routeRule;
    }

    public final String component2() {
        return elementId;
    }

    public final String component3() {
        return campaignId;
    }

    public final MessagePosition component4() {
        return position;
    }

    public final boolean component5() {
        return persistent;
    }

    public final String component6() {
        return overlayColor;
    }

    public final BroadcastProperties component7() {
        return broadcast;
    }

    public final GistProperties copy(String p0, String p1, String p2, MessagePosition p3, boolean p4, String p5, BroadcastProperties p6) {
        p3.getClass();
        new GistProperties(p0, p1, p2, p3, p4, p5, p6);
        return new GistProperties(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(routeRule, routeRule);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(elementId, elementId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(campaignId, campaignId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        if (if-eq(position, position)) goto L_34;
        return 0;
      L_34:
        if (if-eq(persistent, persistent)) goto L_3b;
        return 0;
      L_3b:
        Intrinsics.c(overlayColor, overlayColor);
        if (if-nez(Intrinsics.c(..))) goto L_46;
        return 0;
      L_46:
        Intrinsics.c(broadcast, broadcast);
        if (if-nez(Intrinsics.c(..))) goto L_51;
        return 0;
      L_51:
        return 1;
    }

    public final BroadcastProperties getBroadcast() {
        return broadcast;
    }

    public final String getCampaignId() {
        return campaignId;
    }

    public final String getElementId() {
        return elementId;
    }

    public final String getOverlayColor() {
        return overlayColor;
    }

    public final boolean getPersistent() {
        return persistent;
    }

    public final MessagePosition getPosition() {
        return position;
    }

    public final String getRouteRule() {
        return routeRule;
    }

    public int hashCode() {
        if (if-nez(routeRule)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(elementId)) goto L_14;
      L_14:
        0.hashCode();
      L_18:
        if (if-nez(campaignId)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        position.hashCode();
        xp5.e(Object.hashCode(..), 31, persistent);
        if (if-nez(overlayColor)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(broadcast)) goto L_45;
      L_45:
        broadcast.hashCode();
      L_49:
        return xp5.e(..);
    }

    public String toString() {
        g.m("GistProperties(routeRule=", routeRule, ", elementId=", elementId, ", campaignId=");
        g.m(..).append(campaignId);
        g.m(..).append(", position=");
        g.m(..).append(position);
        g.m(..).append(", persistent=");
        g.m(..).append(persistent);
        g.m(..).append(", overlayColor=");
        g.m(..).append(overlayColor);
        g.m(..).append(", broadcast=");
        g.m(..).append(broadcast);
        g.m(..).append(")");
        g.m(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.model.InboxMessage
// ============================================================
package io.customer.messaginginapp.gist.data.model;

public final class InboxMessage {
    private final String deliveryId;
    private final Date expiry;
    private final boolean opened;
    private final Integer priority;
    private final Map properties;
    private final String queueId;
    private final Date sentAt;
    private final List topics;
    private final String type;

    public InboxMessage(String p0, String p1, Date p2, Date p3, List p4, String p5, boolean p6, Integer p7, Map p8) {
        p0.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p8.getClass();
        new Object();
        queueId = p0;
        deliveryId = p1;
        expiry = p2;
        sentAt = p3;
        topics = p4;
        type = p5;
        opened = p6;
        priority = p7;
        properties = p8;
        return;
    }

    public static InboxMessage copy$default(InboxMessage p0, String p1, String p2, Date p3, Date p4, List p5, String p6, boolean p7, Integer p8, Map p9, int p10, Object p11) {
        if (if-eqz(p11)) goto L_6;
      L_6:
        if (if-eqz(p11)) goto L_c;
      L_c:
        if (if-eqz(p11)) goto L_12;
      L_12:
        if (if-eqz(p11)) goto L_18;
      L_18:
        if (if-eqz(p11)) goto L_1e;
      L_1e:
        if (if-eqz(p11)) goto L_24;
      L_24:
        if (if-eqz(p11)) goto L_2a;
      L_2a:
        if (if-eqz(p11)) goto L_30;
      L_30:
        if (if-eqz(p10)) goto L_36;
      L_36:
        p0.copy(queueId, deliveryId, expiry, sentAt, topics, type, opened, priority, properties);
        return InboxMessage.copy(..);
    }

    public final String component1() {
        return queueId;
    }

    public final String component2() {
        return deliveryId;
    }

    public final Date component3() {
        return expiry;
    }

    public final Date component4() {
        return sentAt;
    }

    public final List component5() {
        return topics;
    }

    public final String component6() {
        return type;
    }

    public final boolean component7() {
        return opened;
    }

    public final Integer component8() {
        return priority;
    }

    public final Map component9() {
        return properties;
    }

    public final InboxMessage copy(String p0, String p1, Date p2, Date p3, List p4, String p5, boolean p6, Integer p7, Map p8) {
        p0.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p8.getClass();
        new InboxMessage(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return new InboxMessage(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(queueId, queueId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(deliveryId, deliveryId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(expiry, expiry);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(sentAt, sentAt);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(topics, topics);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(type, type);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        if (if-eq(opened, opened)) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(priority, priority);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        Intrinsics.c(properties, properties);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        return 0;
      L_6b:
        return 1;
    }

    public final String getDeliveryId() {
        return deliveryId;
    }

    public final Date getExpiry() {
        return expiry;
    }

    public final boolean getOpened() {
        return opened;
    }

    public final Integer getPriority() {
        return priority;
    }

    public final Map getProperties() {
        return properties;
    }

    public final String getQueueId() {
        return queueId;
    }

    public final Date getSentAt() {
        return sentAt;
    }

    public final List getTopics() {
        return topics;
    }

    public final String getType() {
        return type;
    }

    public int hashCode() {
        queueId.hashCode();
        if (if-nez(deliveryId)) goto L_10;
      L_10:
        0.hashCode();
      L_14:
        if (if-nez(expiry)) goto L_1c;
      L_1c:
        0.hashCode();
      L_20:
        sentAt.hashCode();
        xp5.d(Date.hashCode(..), 31, topics);
        xp5.f(xp5.d(..), type, 31);
        xp5.e(xp5.f(..), 31, opened);
        if (if-nez(priority)) goto L_41;
      L_41:
        priority.hashCode();
      L_45:
        properties.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        g.m("InboxMessage(queueId=", queueId, ", deliveryId=", deliveryId, ", expiry=");
        g.m(..).append(expiry);
        g.m(..).append(", sentAt=");
        g.m(..).append(sentAt);
        g.m(..).append(", topics=");
        g.m(..).append(topics);
        g.m(..).append(", type=");
        g.m(..).append(type);
        g.m(..).append(", opened=");
        g.m(..).append(opened);
        g.m(..).append(", priority=");
        g.m(..).append(priority);
        g.m(..).append(", properties=");
        g.m(..).append(properties);
        g.m(..).append(")");
        g.m(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.model.Message
// ============================================================
package io.customer.messaginginapp.gist.data.model;

public final class Message {
    private final String instanceId;
    private final String messageId;
    private final Integer priority;
    private final Map properties;
    private final String queueId;

    public Message() {
        new Message(0, 0, 0, 0, 15, 0);
        return;
    }

    public Message(String p0, Integer p1, String p2, Map p3) {
        p0.getClass();
        new Object();
        messageId = p0;
        priority = p1;
        queueId = p2;
        properties = p3;
        db0.f();
        instanceId = db0.f(..);
        return;
    }

    public Message(String p0, Integer p1, String p2, Map p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p5)) goto L_11;
      L_11:
        if (if-eqz(p4)) goto L_16;
      L_16:
        new Message("", 0, 0, 0);
        return;
    }

    private final GistProperties convertToGistProperties() {
        if (if-eqz(properties)) goto L_10;
        properties.get("gist");
      L_10:
      L_11:
        if (if-eqz("gist")) goto L_18;
      L_18:
      L_19:
        if (if-eqz(0)) goto L_127;
        0.get("routeRuleAndroid");
        if (if-eqz(Map.get(..))) goto L_27;
      L_27:
      L_28:
        0.get("campaignId");
        if (if-eqz(Map.get(..))) goto L_33;
      L_33:
      L_34:
        0.get("elementId");
        if (if-eqz(Map.get(..))) goto L_3f;
      L_3f:
      L_40:
        0.get("position");
        if (if-eqz(Map.get(..))) goto L_57;
        Map.get(..).toUpperCase(Locale.ROOT);
        String.toUpperCase(..).getClass();
        MessagePosition.valueOf(String.toUpperCase(..));
      L_57:
        0.get("persistent");
        if (if-eqz(Map.get(..))) goto L_6e;
        if (if-eqz(v9)) goto L_66;
      L_66:
      L_67:
        if (if-eqz(0)) goto L_6e;
        0.booleanValue();
      L_6e:
      L_6f:
        0.get("overlayColor");
        if (if-eqz(Map.get(..))) goto L_82;
        if (if-eqz(v10)) goto L_7e;
      L_7e:
      L_7f:
        if (if-eqz(0)) goto L_82;
      L_82:
      L_83:
        0.get("broadcast");
        if (if-eqz(Map.get(..))) goto L_11d;
        if (if-eqz("broadcast")) goto L_92;
      L_92:
      L_93:
        if (if-eqz(0)) goto L_11d;
        0.get("frequency");
        if (if-eqz(Map.get(..))) goto L_11d;
        if (if-eqz("frequency")) goto L_a4;
      L_a4:
      L_a5:
        if (if-eqz(0)) goto L_11d;
        0.get("count");
        if (if-eqz(v11)) goto L_b4;
      L_b4:
      L_b5:
        if (if-eqz(0)) goto L_c0;
        0.intValue();
        Integer.valueOf(Number.intValue(..));
      L_c0:
      L_c1:
        0.get("delay");
        if (if-eqz(v12)) goto L_ce;
      L_ce:
      L_cf:
        if (if-eqz(0)) goto L_da;
        0.intValue();
        Integer.valueOf(Number.intValue(..));
      L_da:
      L_db:
        0.get("ignoreDismiss");
        if (if-eqz("ignoreDismiss")) goto L_e8;
      L_e8:
      L_e9:
        if (if-eqz(0)) goto L_ef;
        0.booleanValue();
      L_ef:
        if (if-eqz(0)) goto L_107;
        if (if-nez(0)) goto L_f4;
      L_f4:
        0.intValue();
        0.intValue();
        new BroadcastFrequency(Integer.intValue(..), Integer.intValue(..), Boolean.booleanValue(..));
        new BroadcastProperties(new BroadcastFrequency(..));
      L_107:
        SDKComponent.INSTANCE.getLogger();
        sx2.p("Skipping anonymous message frequency parsing due to missing count or delay for messageId=", messageId, " queueId=", queueId);
        Logger$DefaultImpls.debug$default(SDKComponent.getLogger(..), sx2.p(..), new BroadcastProperties(..), 2, new BroadcastProperties(..));
      L_11d:
      L_125:
      L_127:
      L_130:
        new GistProperties(new BroadcastProperties(..), new BroadcastProperties(..), new BroadcastProperties(..), MessagePosition.valueOf(..), 2, new BroadcastProperties(..), new BroadcastProperties(..));
        return new GistProperties(..);
    }

    public static Message copy$default(Message p0, String p1, Integer p2, String p3, Map p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(messageId, priority, queueId, properties);
        return Message.copy(..);
    }

    public final String component1() {
        return messageId;
    }

    public final Integer component2() {
        return priority;
    }

    public final String component3() {
        return queueId;
    }

    public final Map component4() {
        return properties;
    }

    public final Message copy(String p0, Integer p1, String p2, Map p3) {
        p0.getClass();
        new Message(p0, p1, p2, p3);
        return new Message(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(messageId, messageId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(priority, priority);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(queueId, queueId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(properties, properties);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        return 1;
    }

    public final String getEmbeddedElementId() {
        Message.getGistProperties();
        Message.getGistProperties(..).getElementId();
        return GistProperties.getElementId(..);
    }

    public final GistProperties getGistProperties() {
        Message.convertToGistProperties();
        return Message.convertToGistProperties(..);
    }

    public final String getInstanceId() {
        return instanceId;
    }

    public final String getMessageId() {
        return messageId;
    }

    public final Integer getPriority() {
        return priority;
    }

    public final Map getProperties() {
        return properties;
    }

    public final String getQueueId() {
        return queueId;
    }

    public int hashCode() {
        messageId.hashCode();
        if (if-nez(priority)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        if (if-nez(queueId)) goto L_1c;
      L_1c:
        0.hashCode();
      L_20:
        if (if-nez(properties)) goto L_28;
      L_28:
        properties.hashCode();
      L_2c:
        return String.hashCode(..);
    }

    public final boolean isEmbedded() {
        Message.getEmbeddedElementId();
        if (if-eqz(Message.getEmbeddedElementId(..))) goto L_8;
        return 1;
      L_8:
        return 0;
    }

    public String toString() {
        Message.getGistProperties();
        g.m("Message(messageId=", messageId, ", instanceId=", instanceId, ", priority=");
        g.m(..).append(priority);
        g.m(..).append(", queueId=");
        g.m(..).append(queueId);
        g.m(..).append(", properties=");
        g.m(..).append(Message.getGistProperties(..));
        g.m(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.model.MessageKt
// ============================================================
package io.customer.messaginginapp.gist.data.model;

public final class MessageKt {
    public static final boolean isMessageAnonymous(Message p0) {
        p0.getClass();
        p0.getGistProperties();
        Message.getGistProperties(..).getBroadcast();
        if (if-eqz(GistProperties.getBroadcast(..))) goto L_f;
        return 1;
      L_f:
        return 0;
    }

    public static final boolean isShowAlwaysAnonymous(Message p0) {
        p0.getClass();
        MessageKt.isMessageAnonymous(p0);
        if (if-nez(MessageKt.isMessageAnonymous(..))) goto L_b;
        return 0;
      L_b:
        p0.getGistProperties();
        Message.getGistProperties(..).getBroadcast();
        GistProperties.getBroadcast(..).getClass();
        GistProperties.getBroadcast(..).getFrequency();
        BroadcastProperties.getFrequency(..).getDelay();
        if (if-nez(BroadcastFrequency.getDelay(..))) goto L_28;
        BroadcastProperties.getFrequency(..).getCount();
        if (if-nez(BroadcastFrequency.getCount(..))) goto L_28;
        return 1;
      L_28:
        return 0;
    }

    public static final boolean matchesRoute(Message p0, String p1) {
        p0.getClass();
        p0.getGistProperties();
        Message.getGistProperties(..).getRouteRule();
        if (if-nez(GistProperties.getRouteRule(..))) goto L_f;
        return 1;
      L_f:
        if (if-nez(p1)) goto L_13;
        return 0;
      L_13:
        new Regex(1);
        new Regex(..).e(p1);
        Boolean.valueOf(Regex.e(..));
        b.a(Boolean.valueOf(..));
      L_2a:
        if (if-eqz(Result.e)) goto L_40;
        SDKComponent.INSTANCE.getLogger();
        String.concat(1);
        Logger$DefaultImpls.debug$default(SDKComponent.getLogger(..), String.concat(..), 0, 2, 0);
      L_40:
        if (if-eqz(2)) goto L_45;
      L_45:
        Boolean.FALSE.booleanValue();
      L_4b:
        return Boolean.booleanValue(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.model.MessagePosition
// ============================================================
package io.customer.messaginginapp.gist.data.model;

public final class MessagePosition extends Enum {
    private static final qm1 $ENTRIES;
    private static final MessagePosition[] $VALUES;
    public static final MessagePosition BOTTOM;
    public static final MessagePosition CENTER;
    public static final MessagePosition TOP;
    private final String position;

    private static final MessagePosition[] $values() {
        return v0;
    }

    static <clinit>() {
        new MessagePosition("TOP", 0, "top");
        TOP = new MessagePosition(..);
        new MessagePosition("CENTER", 1, "center");
        CENTER = new MessagePosition(..);
        new MessagePosition("BOTTOM", 2, "bottom");
        BOTTOM = new MessagePosition(..);
        MessagePosition.$values();
        $VALUES = MessagePosition.$values(..);
        a.a(MessagePosition.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private MessagePosition(String p0, int p1, String p2) {
        new Enum(p0, p1);
        position = p2;
        return;
    }

    public static qm1 getEntries() {
        return MessagePosition.$ENTRIES;
    }

    public static MessagePosition valueOf(String p0) {
        Enum.valueOf(MessagePosition.class, p0);
        return Enum.valueOf(..);
    }

    public static MessagePosition[] values() {
        MessagePosition.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getPosition() {
        return position;
    }

}

