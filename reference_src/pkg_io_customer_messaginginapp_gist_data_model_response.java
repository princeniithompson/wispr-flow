// Package bundle: io.customer.messaginginapp.gist.data.model.response (4 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.model.response.InboxMessageExtensionsKt
// ============================================================
package io.customer.messaginginapp.gist.data.model.response;

public final class InboxMessageExtensionsKt {
    public static final String toLogString(InboxMessage p0) {
        p0.getClass();
        p0.getQueueId();
        p0.getDeliveryId();
        new StringBuilder();
        new StringBuilder(..).append(InboxMessage.getQueueId(..));
        new StringBuilder(..).append(" (deliveryId: ");
        new StringBuilder(..).append(InboxMessage.getDeliveryId(..));
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.model.response.InboxMessageFactory
// ============================================================
package io.customer.messaginginapp.gist.data.model.response;

public final class InboxMessageFactory {
    public static final InboxMessageFactory INSTANCE;

    static <clinit>() {
        new InboxMessageFactory();
        INSTANCE = new InboxMessageFactory(..);
        return;
    }

    private InboxMessageFactory() {
        new Object();
        return;
    }

    public final InboxMessage fromMap(Map p0) {
        p0.getClass();
        p0.get("properties");
        if (if-eqz(v1)) goto L_11;
      L_11:
      L_12:
        if (if-nez(0)) goto L_18;
        c.c();
      L_18:
        p0.get("queueId");
        if (if-eqz(v1)) goto L_27;
      L_27:
      L_28:
        p0.get("deliveryId");
        if (if-eqz(v1)) goto L_36;
      L_36:
      L_37:
        p0.get("expiry");
        if (if-eqz(v1)) goto L_44;
      L_44:
      L_45:
        if (if-eqz(0)) goto L_52;
        0.longValue();
        new Date(Number.longValue(..), v1);
      L_52:
      L_53:
        p0.get("sentAt");
        if (if-eqz(v1)) goto L_60;
      L_60:
      L_61:
        if (if-eqz(0)) goto L_6e;
        0.longValue();
        new Date(Number.longValue(..), v1);
      L_6e:
      L_6f:
        p0.get("topics");
        if (if-eqz(v1)) goto L_7c;
      L_7c:
      L_7d:
        if (if-eqz(0)) goto L_a2;
        new ArrayList();
        0.iterator();
      L_88:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_a0;
        Iterable.iterator(..).next();
        if (if-eqz(v8)) goto L_99;
      L_99:
      L_9a:
        if (if-eqz(0)) goto L_88;
        new ArrayList(..).add(0);
      L_a0:
      L_a2:
      L_a3:
        p0.get("type");
        if (if-eqz(new ArrayList(..))) goto L_b1;
      L_b1:
      L_b2:
        p0.get("opened");
        if (if-eqz(new ArrayList(..))) goto L_c0;
      L_c0:
      L_c1:
        p0.get("priority");
        if (if-eqz("priority")) goto L_ce;
      L_ce:
      L_cf:
        if (if-eqz(0)) goto L_d9;
        0.intValue();
        Integer.valueOf(Number.intValue(..));
      L_d9:
        new InboxMessageResponse(0, 0, 0, 0, 0, 0, 0, Integer.valueOf(..), c.c(..));
        InboxMessageFactory.fromResponse$messaginginapp_release(new InboxMessageResponse(..));
        return InboxMessageFactory.fromResponse$messaginginapp_release(..);
    }

    public final InboxMessage fromResponse$messaginginapp_release(InboxMessageResponse p0) {
        p0.getClass();
        p0.getQueueId();
        if (if-eqz(InboxMessageResponse.getQueueId(..))) goto L_55;
        p0.getSentAt();
        if (if-nez(InboxMessageResponse.getSentAt(..))) goto L_10;
      L_10:
        p0.getQueueId();
        p0.getDeliveryId();
        p0.getExpiry();
        p0.getSentAt();
        p0.getTopics();
        if (if-nez(InboxMessageResponse.getTopics(..))) goto L_2a;
      L_2a:
        p0.getType();
        if (if-nez(InboxMessageResponse.getType(..))) goto L_33;
      L_33:
        p0.getOpened();
        if (if-eqz(InboxMessageResponse.getOpened(..))) goto L_40;
        InboxMessageResponse.getOpened(..).booleanValue();
      L_3e:
      L_40:
      L_42:
        p0.getPriority();
        p0.getProperties();
        if (if-nez(InboxMessageResponse.getProperties(..))) goto L_50;
        c.c();
      L_50:
        new InboxMessage(InboxMessageResponse.getQueueId(..), InboxMessageResponse.getDeliveryId(..), InboxMessageResponse.getExpiry(..), InboxMessageResponse.getSentAt(..), EmptyList.d, "", Boolean.booleanValue(..), InboxMessageResponse.getPriority(..), c.c(..));
        return new InboxMessage(..);
      L_55:
        return 0;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.model.response.InboxMessageResponse
// ============================================================
package io.customer.messaginginapp.gist.data.model.response;

public final class InboxMessageResponse {
    private final String deliveryId;
    private final Date expiry;
    private final Boolean opened;
    private final Integer priority;
    private final Map properties;
    private final String queueId;
    private final Date sentAt;
    private final List topics;
    private final String type;

    public InboxMessageResponse() {
        new InboxMessageResponse(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public InboxMessageResponse(String p0, String p1, Date p2, Date p3, List p4, String p5, Boolean p6, Integer p7, Map p8) {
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

    public InboxMessageResponse(String p0, String p1, Date p2, Date p3, List p4, String p5, Boolean p6, Integer p7, Map p8, int p9, DefaultConstructorMarker p10) {
        if (if-eqz(p10)) goto L_6;
      L_6:
        if (if-eqz(p10)) goto L_b;
      L_b:
        if (if-eqz(p10)) goto L_10;
      L_10:
        if (if-eqz(p10)) goto L_15;
      L_15:
        if (if-eqz(p10)) goto L_1a;
      L_1a:
        if (if-eqz(p10)) goto L_1f;
      L_1f:
        if (if-eqz(p10)) goto L_24;
      L_24:
        if (if-eqz(p10)) goto L_29;
      L_29:
        if (if-eqz(p9)) goto L_2e;
      L_2e:
        new InboxMessageResponse(0, 0, 0, 0, 0, 0, 0, 0, 0);
        return;
    }

    public static InboxMessageResponse copy$default(InboxMessageResponse p0, String p1, String p2, Date p3, Date p4, List p5, String p6, Boolean p7, Integer p8, Map p9, int p10, Object p11) {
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
        return InboxMessageResponse.copy(..);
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

    public final Boolean component7() {
        return opened;
    }

    public final Integer component8() {
        return priority;
    }

    public final Map component9() {
        return properties;
    }

    public final InboxMessageResponse copy(String p0, String p1, Date p2, Date p3, List p4, String p5, Boolean p6, Integer p7, Map p8) {
        new InboxMessageResponse(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return new InboxMessageResponse(..);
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
        Intrinsics.c(opened, opened);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(priority, priority);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        Intrinsics.c(properties, properties);
        if (if-nez(Intrinsics.c(..))) goto L_6f;
        return 0;
      L_6f:
        return 1;
    }

    public final String getDeliveryId() {
        return deliveryId;
    }

    public final Date getExpiry() {
        return expiry;
    }

    public final Boolean getOpened() {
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
        if (if-nez(queueId)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(deliveryId)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(expiry)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(sentAt)) goto L_2d;
      L_2d:
        0.hashCode();
      L_31:
        if (if-nez(topics)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(type)) goto L_47;
      L_47:
        0.hashCode();
      L_4b:
        if (if-nez(opened)) goto L_54;
      L_54:
        0.hashCode();
      L_58:
        if (if-nez(priority)) goto L_61;
      L_61:
        0.hashCode();
      L_65:
        if (if-nez(properties)) goto L_6d;
      L_6d:
        properties.hashCode();
      L_71:
        return String.hashCode(..);
    }

    public String toString() {
        g.m("InboxMessageResponse(queueId=", queueId, ", deliveryId=", deliveryId, ", expiry=");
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
// CLASS: io.customer.messaginginapp.gist.data.model.response.QueueMessagesResponse
// ============================================================
package io.customer.messaginginapp.gist.data.model.response;

public final class QueueMessagesResponse {
    private final List inAppMessages;
    private final List inboxMessages;

    public QueueMessagesResponse() {
        new QueueMessagesResponse(0, 0, 3, 0);
        return;
    }

    public QueueMessagesResponse(List p0, List p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        inAppMessages = p0;
        inboxMessages = p1;
        return;
    }

    public QueueMessagesResponse(List p0, List p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        if (if-eqz(p2)) goto L_c;
      L_c:
        new QueueMessagesResponse(EmptyList.d, EmptyList.d);
        return;
    }

    public static QueueMessagesResponse copy$default(QueueMessagesResponse p0, List p1, List p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(inAppMessages, inboxMessages);
        return QueueMessagesResponse.copy(..);
    }

    public final List component1() {
        return inAppMessages;
    }

    public final List component2() {
        return inboxMessages;
    }

    public final QueueMessagesResponse copy(List p0, List p1) {
        p0.getClass();
        p1.getClass();
        new QueueMessagesResponse(p0, p1);
        return new QueueMessagesResponse(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(inAppMessages, inAppMessages);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(inboxMessages, inboxMessages);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final List getInAppMessages() {
        return inAppMessages;
    }

    public final List getInboxMessages() {
        return inboxMessages;
    }

    public int hashCode() {
        inAppMessages.hashCode();
        inboxMessages.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("QueueMessagesResponse(inAppMessages=");
        new StringBuilder(..).append(inAppMessages);
        new StringBuilder(..).append(", inboxMessages=");
        new StringBuilder(..).append(inboxMessages);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}

