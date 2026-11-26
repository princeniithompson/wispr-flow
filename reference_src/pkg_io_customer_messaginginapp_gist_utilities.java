// Package bundle: io.customer.messaginginapp.gist.utilities (10 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.gist.utilities.ElapsedTimer
// ============================================================
package io.customer.messaginginapp.gist.utilities;

public final class ElapsedTimer {
    private final Logger logger;
    private long startTime;
    private String title;

    public ElapsedTimer() {
        new Object();
        title = "";
        SDKComponent.INSTANCE.getLogger();
        logger = SDKComponent.getLogger(..);
        return;
    }

    public final void end() {
        if (if-lez(startTime)) goto L_3c;
        System.currentTimeMillis();
        new StringBuilder("Timer ended for ");
        new StringBuilder(..).append(title);
        new StringBuilder(..).append(" in ");
        new StringBuilder(..).append(System.currentTimeMillis(..), v1);
        new StringBuilder(..).append(" seconds");
        new StringBuilder(..).toString();
        Logger$DefaultImpls.debug$default(logger, StringBuilder.toString(..), 0, 2, 0);
        startTime = 0L;
      L_3c:
        return;
    }

    public final void start(String p0) {
        p0.getClass();
        title = p0;
        System.currentTimeMillis();
        startTime = System.currentTimeMillis(..);
        db0.i("Timer started for ", p0);
        Logger$DefaultImpls.debug$default(logger, db0.i(..), 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.utilities.MessageOverlayColorParser
// ============================================================
package io.customer.messaginginapp.gist.utilities;

public final class MessageOverlayColorParser {
    public static final MessageOverlayColorParser INSTANCE;

    static <clinit>() {
        new MessageOverlayColorParser();
        INSTANCE = new MessageOverlayColorParser(..);
        return;
    }

    private MessageOverlayColorParser() {
        new Object();
        return;
    }

    private final boolean doesNotHaveExpectedColorCharCount(String p0) {
        p0.length();
        if (if-eq(String.length(..), 6)) goto L_11;
        p0.length();
        if (if-eq(String.length(..), 8)) goto L_11;
        return 1;
      L_11:
        return 0;
    }

    public final String parseColor(String p0) {
        if (if-nez(p0)) goto L_3;
      L_3:
        StringsKt.R(p0, "#");
        MessageOverlayColorParser.doesNotHaveExpectedColorCharCount(StringsKt.R(..));
        if (if-eqz(MessageOverlayColorParser.doesNotHaveExpectedColorCharCount(..))) goto L_11;
      L_f:
        return 0;
      L_11:
        StringsKt.R(..).substring(0, 2);
        StringsKt.R(..).substring(2, 4);
        StringsKt.R(..).substring(4, 6);
        StringsKt.R(..).length();
        if (if-ne(String.length(..), 8)) goto L_2e;
        StringsKt.R(..).substring(6, 8);
      L_2e:
      L_30:
        db0.k("#", "", String.substring(..), String.substring(..), String.substring(..));
        return db0.k(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.utilities.ModalAnimationUtil
// ============================================================
package io.customer.messaginginapp.gist.utilities;

public final class ModalAnimationUtil {
    private static final long ALPHA_ANIMATION_DURATION = 150L;
    private static final long COLOR_ANIMATION_DURATION = 100L;
    public static final String FALLBACK_COLOR_STRING = "#33000000";
    public static final ModalAnimationUtil INSTANCE = null;
    private static final long TRANSLATION_ANIMATION_DURATION = 150L;
    private static final Logger logger;

    static <clinit>() {
        new ModalAnimationUtil();
        INSTANCE = new ModalAnimationUtil(..);
        SDKComponent.INSTANCE.getLogger();
        logger = SDKComponent.getLogger(..);
        return;
    }

    private ModalAnimationUtil() {
        new Object();
        return;
    }

    private final AnimatorSet createEnterAnimation(View p0, String p1, float p2) {
        ObjectAnimator.ofFloat(p0, View.TRANSLATION_Y, v2);
        ObjectAnimator.ofFloat(..).setDuration(150L, v6);
        ObjectAnimator.ofFloat(p0, View.ALPHA, v7);
        ObjectAnimator.ofFloat(..).setDuration(150L, v6);
        new AnimatorSet();
        new AnimatorSet(..).playTogether(v6);
        p0.setAlpha(0);
        ModalAnimationUtil.parseColorSafely(p1);
        ObjectAnimator.ofArgb(p0, "backgroundColor", v8);
        ObjectAnimator.ofArgb(..).setDuration(100L, "backgroundColor");
        ObjectAnimator.ofArgb(..).setStartDelay(0L, "backgroundColor");
        new AnimatorSet();
        new AnimatorSet(..).play(ObjectAnimator.ofArgb(..));
        new AnimatorSet();
        new AnimatorSet(..).playSequentially("backgroundColor");
        return new AnimatorSet(..);
    }

    private final AnimatorSet createExitAnimation(View p0, float p1) {
        ModalAnimationUtil.extractBackgroundColor(p0);
        ModalAnimationUtil.parseColorSafely(ModalAnimationUtil.extractBackgroundColor(..));
        ObjectAnimator.ofArgb(p0, "backgroundColor", v7);
        ObjectAnimator.ofArgb(..).setDuration(100L, v2);
        ObjectAnimator.ofArgb(..).setStartDelay(0L, v2);
        new AnimatorSet();
        new AnimatorSet(..).play(ObjectAnimator.ofArgb(..));
        ObjectAnimator.ofFloat(p0, View.TRANSLATION_Y, v3);
        ObjectAnimator.ofFloat(..).setDuration(150L, v6);
        ObjectAnimator.ofFloat(p0, View.ALPHA, v3);
        ObjectAnimator.ofFloat(..).setDuration(150L, v6);
        new AnimatorSet();
        new AnimatorSet(..).playTogether(v3);
        new AnimatorSet();
        new AnimatorSet(..).playSequentially(ObjectAnimator.ofFloat(..));
        return new AnimatorSet(..);
    }

    private final String extractBackgroundColor(View p0) {
        p0.getBackground();
        if (if-eqz(p0)) goto L_22;
        View.getBackground(..).getColor();
        Integer.valueOf(ColorDrawable.getColor(..));
        Arrays.copyOf(v0, 1);
        String.format("#%08X", Arrays.copyOf(..));
        return String.format(..);
      L_22:
        return "#33000000";
    }

    private final int parseColorSafely(String p0) {
        Color.parseColor(p0);
        return Color.parseColor(..);
        Throwable.getMessage();
        if (if-nez(Throwable.getMessage(..))) goto L_11;
      L_11:
        Logger$DefaultImpls.error$default(ModalAnimationUtil.logger, "Error parsing in-app overlay color", 0, 0, 6, 0);
        Color.parseColor("#33000000");
        return Color.parseColor(..);
    }

    public final AnimatorSet createAnimationSetInFromBottom(View p0, String p1) {
        p0.getClass();
        p1.getClass();
        ModalAnimationUtil.createEnterAnimation(p0, p1, 100.0f);
        return ModalAnimationUtil.createEnterAnimation(..);
    }

    public final AnimatorSet createAnimationSetInFromTop(View p0, String p1) {
        p0.getClass();
        p1.getClass();
        ModalAnimationUtil.createEnterAnimation(p0, p1, -100.0f);
        return ModalAnimationUtil.createEnterAnimation(..);
    }

    public final AnimatorSet createAnimationSetOutToBottom(View p0) {
        p0.getClass();
        ModalAnimationUtil.createExitAnimation(p0, 100.0f);
        return ModalAnimationUtil.createExitAnimation(..);
    }

    public final AnimatorSet createAnimationSetOutToTop(View p0) {
        p0.getClass();
        ModalAnimationUtil.createExitAnimation(p0, -100.0f);
        return ModalAnimationUtil.createExitAnimation(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.utilities.ModalMessageExtras
// ============================================================
package io.customer.messaginginapp.gist.utilities;

public final class ModalMessageExtras {
    private final Message message;
    private final MessagePosition messagePosition;

    public ModalMessageExtras(Message p0, MessagePosition p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        message = p0;
        messagePosition = p1;
        return;
    }

    public static ModalMessageExtras copy$default(ModalMessageExtras p0, Message p1, MessagePosition p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(message, messagePosition);
        return ModalMessageExtras.copy(..);
    }

    public final Message component1() {
        return message;
    }

    public final MessagePosition component2() {
        return messagePosition;
    }

    public final ModalMessageExtras copy(Message p0, MessagePosition p1) {
        p0.getClass();
        p1.getClass();
        new ModalMessageExtras(p0, p1);
        return new ModalMessageExtras(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(messagePosition, messagePosition)) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final Message getMessage() {
        return message;
    }

    public final MessagePosition getMessagePosition() {
        return messagePosition;
    }

    public int hashCode() {
        message.hashCode();
        messagePosition.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ModalMessageExtras(message=");
        new StringBuilder(..).append(message);
        new StringBuilder(..).append(", messagePosition=");
        new StringBuilder(..).append(messagePosition);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.utilities.ModalMessageGsonParser
// ============================================================
package io.customer.messaginginapp.gist.utilities;

public final class ModalMessageGsonParser {
    private final a gson;

    public ModalMessageGsonParser(a p0) {
        p0.getClass();
        new Object();
        gson = p0;
        return;
    }

    public Message parseMessageFromJson(String p0) {
        p0.getClass();
        gson.d(Message.class, p0);
        return a.d(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.utilities.ModalMessageParser
// ============================================================
package io.customer.messaginginapp.gist.utilities;

public abstract class ModalMessageParser {
    public static final ModalMessageParser$Companion Companion = null;
    public static final String EXTRA_IN_APP_MESSAGE = "GIST_MESSAGE";
    public static final String EXTRA_IN_APP_MODAL_POSITION = "GIST_MODAL_POSITION";

    static <clinit>() {
        Companion = ModalMessageParser$Companion.$$INSTANCE;
        return;
    }

    public abstract Object parseExtras(Intent p0, nv0 p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.utilities.ModalMessageParserDefault
// ============================================================
package io.customer.messaginginapp.gist.utilities;

public final class ModalMessageParserDefault {
    private final DispatchersProvider dispatchersProvider;
    private final Logger logger;
    private final ModalMessageParser$JsonParser parser;

    public ModalMessageParserDefault(Logger p0, DispatchersProvider p1, ModalMessageParser$JsonParser p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        logger = p0;
        dispatchersProvider = p1;
        parser = p2;
        return;
    }

    public static final Logger access$getLogger$p(ModalMessageParserDefault p0) {
        return logger;
    }

    public static final ModalMessageParser$JsonParser access$getParser$p(ModalMessageParserDefault p0) {
        return parser;
    }

    public Object parseExtras(Intent p0, nv0 p1) {
        p0.getStringExtra("GIST_MESSAGE");
        if (if-eqz(Intent.getStringExtra(..))) goto L_20;
        Intent.getStringExtra(..).length();
        if (if-nez(CharSequence.length(..))) goto L_10;
      L_10:
        dispatchersProvider.getBackground();
        new ModalMessageParserDefault$parseExtras$2(this, Intent.getStringExtra(..), p0, 0);
        BuildersKt.g(DispatchersProvider.getBackground(..), new ModalMessageParserDefault$parseExtras$2(..), p1);
        return BuildersKt.g(..);
      L_20:
        Logger$DefaultImpls.error$default(logger, "ModalMessageParser: Message is null or empty", 0, 0, 6, 0);
        return 0;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.utilities.ModalMessageParser$Companion
// ============================================================
package io.customer.messaginginapp.gist.utilities;

public final class ModalMessageParser$Companion {
    static final ModalMessageParser$Companion $$INSTANCE = null;
    public static final String EXTRA_IN_APP_MESSAGE = "GIST_MESSAGE";
    public static final String EXTRA_IN_APP_MODAL_POSITION = "GIST_MODAL_POSITION";

    static <clinit>() {
        new ModalMessageParser$Companion();
        $$INSTANCE = new ModalMessageParser$Companion(..);
        return;
    }

    private ModalMessageParser$Companion() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.utilities.ModalMessageParser$JsonParser
// ============================================================
package io.customer.messaginginapp.gist.utilities;

public abstract class ModalMessageParser$JsonParser {
    public abstract Message parseMessageFromJson(String p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.utilities.ModalMessageParserDefault$parseExtras$2
// ============================================================
package io.customer.messaginginapp.gist.utilities;

final class ModalMessageParserDefault$parseExtras$2 extends SuspendLambda {
    final Intent $intent;
    final String $rawMessage;
    int label;
    final ModalMessageParserDefault this$0;

    public ModalMessageParserDefault$parseExtras$2(ModalMessageParserDefault p0, String p1, Intent p2, nv0 p3) {
        this$0 = p0;
        $rawMessage = p1;
        $intent = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new ModalMessageParserDefault$parseExtras$2(this$0, $rawMessage, $intent, p1);
        return new ModalMessageParserDefault$parseExtras$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        ModalMessageParserDefault$parseExtras$2.invoke(p0, p1);
        return ModalMessageParserDefault$parseExtras$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        ModalMessageParserDefault$parseExtras$2.create(p0, p1);
        ModalMessageParserDefault$parseExtras$2.invokeSuspend(Unit.a);
        return ModalMessageParserDefault$parseExtras$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_61;
        b.b(p0);
        ModalMessageParserDefault.access$getParser$p(this$0);
        ModalMessageParser$JsonParser.parseMessageFromJson($rawMessage);
        if (if-eqz(ModalMessageParser$JsonParser.parseMessageFromJson(..))) goto L_41;
        $intent.getStringExtra("GIST_MODAL_POSITION");
        if (if-nez(Intent.getStringExtra(..))) goto L_2e;
        Message.getGistProperties();
        Message.getGistProperties(..).getPosition();
      L_2e:
        GistProperties.getPosition(..).toUpperCase(Locale.ROOT);
        String.toUpperCase(..).getClass();
        MessagePosition.valueOf(String.toUpperCase(..));
      L_3b:
        new ModalMessageExtras(GistProperties.getPosition(..), MessagePosition.valueOf(..));
        return new ModalMessageExtras(..);
      L_41:
        new IllegalArgumentException("Required value was null.");
        throw new IllegalArgumentException(..);
      L_49:
        ModalMessageParserDefault.access$getLogger$p(this$0);
        "Required value was null.".getMessage();
        db0.i("ModalMessageParser: Failed to parse modal message with error: ", Throwable.getMessage(..));
        Logger$DefaultImpls.error$default(ModalMessageParserDefault.access$getLogger$p(..), db0.i(..), 0, 0, 6, 0);
        return 0;
      L_61:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}

