// Package bundle: io.customer.messaginginapp.type (5 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.type.InAppEventListener
// ============================================================
package io.customer.messaginginapp.type;

public abstract class InAppEventListener {
    public abstract void errorWithMessage(InAppMessage p0) {
        // native or abstract
    }

    public abstract void messageActionTaken(InAppMessage p0, String p1, String p2) {
        // native or abstract
    }

    public abstract void messageDismissed(InAppMessage p0) {
        // native or abstract
    }

    public abstract void messageShown(InAppMessage p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.type.InAppMessage
// ============================================================
package io.customer.messaginginapp.type;

public final class InAppMessage {
    public static final InAppMessage$Companion Companion;
    private final String deliveryId;
    private final String messageId;
    private final String queueId;

    static <clinit>() {
        new InAppMessage$Companion(0);
        Companion = new InAppMessage$Companion(..);
        return;
    }

    public InAppMessage(String p0, String p1, String p2) {
        p0.getClass();
        new Object();
        messageId = p0;
        queueId = p1;
        deliveryId = p2;
        return;
    }

    public static InAppMessage copy$default(InAppMessage p0, String p1, String p2, String p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(messageId, queueId, deliveryId);
        return InAppMessage.copy(..);
    }

    public final String component1() {
        return messageId;
    }

    public final String component2() {
        return queueId;
    }

    public final String component3() {
        return deliveryId;
    }

    public final InAppMessage copy(String p0, String p1, String p2) {
        p0.getClass();
        new InAppMessage(p0, p1, p2);
        return new InAppMessage(..);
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
        Intrinsics.c(queueId, queueId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(deliveryId, deliveryId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final String getDeliveryId() {
        return deliveryId;
    }

    public final String getMessageId() {
        return messageId;
    }

    public final String getQueueId() {
        return queueId;
    }

    public int hashCode() {
        messageId.hashCode();
        if (if-nez(queueId)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        if (if-nez(deliveryId)) goto L_1b;
      L_1b:
        deliveryId.hashCode();
      L_1f:
        return String.hashCode(..);
    }

    public String toString() {
        g.m("InAppMessage(messageId=", messageId, ", queueId=", queueId, ", deliveryId=");
        db0.o(g.m(..), deliveryId, ")");
        return db0.o(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.type.InAppMessageKt
// ============================================================
package io.customer.messaginginapp.type;

public final class InAppMessageKt {
    public static final Message getMessage(InAppMessage p0) {
        p0.getClass();
        p0.getMessageId();
        p0.getQueueId();
        p0.getDeliveryId();
        new Pair("campaignId", InAppMessage.getDeliveryId(..));
        um3.b(new Pair(..));
        new Pair("gist", um3.b(..));
        um3.b(new Pair(..));
        new Message(InAppMessage.getMessageId(..), 0, InAppMessage.getQueueId(..), um3.b(..), 2, 0);
        return new Message(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.type.InlineMessageActionListener
// ============================================================
package io.customer.messaginginapp.type;

public abstract class InlineMessageActionListener {
    public abstract void onActionClick(InAppMessage p0, String p1, String p2) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.type.InAppMessage$Companion
// ============================================================
package io.customer.messaginginapp.type;

public final class InAppMessage$Companion {
    private InAppMessage$Companion() {
        new Object();
        return;
    }

    public InAppMessage$Companion(DefaultConstructorMarker p0) {
        new InAppMessage$Companion();
        return;
    }

    public final InAppMessage getFromGistMessage$messaginginapp_release(Message p0) {
        p0.getClass();
        p0.getGistProperties();
        Message.getGistProperties(..).getCampaignId();
        p0.getMessageId();
        p0.getQueueId();
        new InAppMessage(Message.getMessageId(..), Message.getQueueId(..), GistProperties.getCampaignId(..));
        return new InAppMessage(..);
    }

}

