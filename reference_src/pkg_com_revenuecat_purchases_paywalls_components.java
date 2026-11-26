// Package bundle: com.revenuecat.purchases.paywalls.components (239 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ActionDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class ActionDeserializer extends EnumDeserializerWithDefault {
    public static final ActionDeserializer INSTANCE;

    static <clinit>() {
        new ActionDeserializer();
        INSTANCE = new ActionDeserializer(..);
        return;
    }

    private ActionDeserializer() {
        new EnumDeserializerWithDefault(PurchaseButtonComponent$Action.IN_APP_CHECKOUT, 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ActionSerializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class ActionSerializer {
    public static final ActionSerializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new ActionSerializer();
        INSTANCE = new ActionSerializer(..);
        ActionSurrogate.Companion.serializer();
        kh5.getDescriptor();
        descriptor = kh5.getDescriptor(..);
        return;
    }

    private ActionSerializer() {
        new Object();
        return;
    }

    public ButtonComponent$Action deserialize(Decoder p0) {
        p0.getClass();
        ActionSurrogate.Companion.serializer();
        p0.v(ActionSurrogate$Companion.serializer(..));
        Decoder.v(..).toAction();
        return ActionSurrogate.toAction(..);
    }

    public Object deserialize(Decoder p0) {
        ActionSerializer.deserialize(p0);
        return ActionSerializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ActionSerializer.descriptor;
    }

    public void serialize(Encoder p0, ButtonComponent$Action p1) {
        p0.getClass();
        p1.getClass();
        new ActionSurrogate(p1);
        ActionSurrogate.Companion.serializer();
        p0.Q(ActionSurrogate$Companion.serializer(..), new ActionSurrogate(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ActionSerializer.serialize(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ActionSurrogate
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class ActionSurrogate {
    public static final ActionSurrogate$Companion Companion;
    private final DestinationSurrogate destination;
    private final ButtonComponent$Destination$Sheet sheet;
    private final ActionTypeSurrogate type;
    private final UrlSurrogate url;

    static <clinit>() {
        new ActionSurrogate$Companion(0);
        Companion = new ActionSurrogate$Companion(..);
        return;
    }

    public ActionSurrogate(int p0, ActionTypeSurrogate p1, DestinationSurrogate p2, UrlSurrogate p3, ButtonComponent$Destination$Sheet p4, ih5 p5) {
        if (if-ne(1, p5)) goto L_27;
        new Object();
        type = p1;
        if (if-nez(p1)) goto L_12;
        destination = 0;
      L_12:
        destination = p2;
      L_14:
        if (if-nez(p1)) goto L_1b;
        url = 0;
      L_1b:
        url = p3;
      L_1d:
        if (if-nez(p0)) goto L_24;
        sheet = 0;
        return;
      L_24:
        sheet = p4;
        return;
      L_27:
        ActionSurrogate$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 1, ActionSurrogate$$serializer.getDescriptor(..));
        throw 0;
    }

    public ActionSurrogate(ActionTypeSurrogate p0, DestinationSurrogate p1, UrlSurrogate p2, ButtonComponent$Destination$Sheet p3) {
        p0.getClass();
        new Object();
        type = p0;
        destination = p1;
        url = p2;
        sheet = p3;
        return;
    }

    public ActionSurrogate(ActionTypeSurrogate p0, DestinationSurrogate p1, UrlSurrogate p2, ButtonComponent$Destination$Sheet p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_b;
      L_b:
        if (if-eqz(p4)) goto L_10;
      L_10:
        new ActionSurrogate(p0, 0, 0, 0);
        return;
    }

    public ActionSurrogate(ButtonComponent$Action p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_b;
      L_b:
        if (if-eqz(ActionTypeSurrogate.unknown)) goto L_12;
      L_12:
        if (if-eqz(ActionTypeSurrogate.navigate_back)) goto L_19;
      L_19:
        if (if-eqz(ActionTypeSurrogate.navigate_to)) goto L_20;
      L_20:
        if (if-eqz(ActionTypeSurrogate.restore_purchases)) goto L_27;
      L_27:
        if (if-eqz(ActionTypeSurrogate.workflow)) goto L_178;
      L_2d:
        if (if-eqz(v0)) goto L_32;
      L_32:
      L_34:
        if (if-eqz(1)) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(1)) goto L_3e;
      L_3e:
      L_40:
        if (if-eqz(1)) goto L_44;
      L_44:
      L_46:
        if (if-eqz(1)) goto L_4a;
      L_4a:
        if (if-eqz(0)) goto L_174;
        p0.getDestination();
        if (if-eqz(v5)) goto L_5c;
      L_5c:
        if (if-eqz(v5)) goto L_63;
      L_63:
        if (if-eqz(v5)) goto L_6a;
      L_6a:
        if (if-eqz(v5)) goto L_71;
      L_71:
        if (if-eqz(v5)) goto L_78;
      L_78:
        if (if-eqz(DestinationSurrogate.sheet)) goto L_170;
      L_7e:
        if (if-eqz(v0)) goto L_82;
      L_82:
      L_84:
        if (if-eqz(1)) goto L_88;
      L_88:
      L_8a:
        if (if-eqz(1)) goto L_8e;
      L_8e:
      L_90:
        if (if-eqz(1)) goto L_94;
      L_94:
      L_96:
        if (if-eqz(1)) goto L_9b;
      L_98:
      L_9b:
        if (if-eqz(1)) goto L_16c;
        p0.getDestination();
        if (if-eqz(v7)) goto L_ac;
      L_ac:
      L_ae:
        if (if-eqz(1)) goto L_b2;
      L_b2:
      L_b4:
        if (if-eqz(1)) goto L_b7;
      L_b7:
        if (if-eqz(1)) goto L_d5;
        p0.getDestination();
        ButtonComponent$Destination$PrivacyPolicy.getUrlLid-z7Tp-4o();
        p0.getDestination();
        ButtonComponent$Destination$PrivacyPolicy.getMethod();
        new UrlSurrogate(ButtonComponent$Destination$PrivacyPolicy.getUrlLid-z7Tp-4o(..), ButtonComponent$Destination$PrivacyPolicy.getMethod(..), 0);
      L_d5:
        if (if-eqz(ButtonComponent$Destination$PrivacyPolicy.getUrlLid-z7Tp-4o(..))) goto L_f3;
        ButtonComponent$Action$NavigateTo.getDestination();
        ButtonComponent$Destination$Terms.getUrlLid-z7Tp-4o();
        ButtonComponent$Action$NavigateTo.getDestination();
        ButtonComponent$Destination$Terms.getMethod();
        new UrlSurrogate(ButtonComponent$Destination$Terms.getUrlLid-z7Tp-4o(..), ButtonComponent$Destination$Terms.getMethod(..), 0);
      L_f3:
        if (if-eqz(new UrlSurrogate(..))) goto L_168;
        ButtonComponent$Action$NavigateTo.getDestination();
        ButtonComponent$Destination$Url.getUrlLid-z7Tp-4o();
        ButtonComponent$Action$NavigateTo.getDestination();
        ButtonComponent$Destination$Url.getMethod();
        new UrlSurrogate(ButtonComponent$Destination$Url.getUrlLid-z7Tp-4o(..), ButtonComponent$Destination$Url.getMethod(..), 0);
      L_110:
        if (if-eqz(v0)) goto L_114;
      L_114:
      L_116:
        if (if-eqz(1)) goto L_11a;
      L_11a:
      L_11c:
        if (if-eqz(1)) goto L_120;
      L_120:
      L_122:
        if (if-eqz(1)) goto L_126;
      L_126:
      L_128:
        if (if-eqz(1)) goto L_12b;
      L_12b:
        if (if-eqz(1)) goto L_164;
        p0.getDestination();
        if (if-eqz(ButtonComponent$Destination$Url.getMethod(..))) goto L_13b;
      L_13b:
      L_13d:
        if (if-eqz(1)) goto L_141;
      L_141:
      L_143:
        if (if-eqz(1)) goto L_147;
      L_147:
      L_149:
        if (if-eqz(1)) goto L_14c;
      L_14c:
      L_14e:
        if (if-eqz(1)) goto L_151;
      L_151:
        if (if-eqz(ButtonComponent$Action$NavigateTo.getDestination(..))) goto L_160;
        p0.getDestination();
      L_15c:
        new ActionSurrogate(ActionTypeSurrogate.close_workflow, DestinationSurrogate.unknown, new UrlSurrogate(..), ButtonComponent$Action$NavigateTo.getDestination(..));
        return;
      L_160:
        ra0.d();
        throw ButtonComponent$Action$NavigateTo.getDestination(..);
      L_164:
        ra0.d();
        throw ButtonComponent$Action$NavigateTo.getDestination(..);
      L_168:
        ra0.d();
        throw ButtonComponent$Action$NavigateTo.getDestination(..);
      L_16c:
        ra0.d();
        throw ButtonComponent$Action$NavigateTo.getDestination(..);
      L_170:
        ra0.d();
        throw ButtonComponent$Action$NavigateTo.getDestination(..);
      L_174:
        ra0.d();
        throw ButtonComponent$Action$NavigateTo.getDestination(..);
      L_178:
        ra0.d();
        throw ButtonComponent$Action$NavigateTo.getDestination(..);
    }

    private final ButtonComponent$Destination toDestination() {
        if (if-nez(destination)) goto L_6;
      L_6:
        -1.ordinal();
      L_e:
        ra0.d();
        return 0;
        return ButtonComponent$Destination$Unknown.INSTANCE;
        if (if-nez(sheet)) goto L_2b;
        new ButtonComponent$Destination$Sheet(0, 0, 0, 0, 0, 31, 0);
        return new ButtonComponent$Destination$Sheet(..);
      L_2b:
        return sheet;
        if (if-eqz(url)) goto L_42;
        url.getUrl_lid-z7Tp-4o();
        url.getMethod();
        new ButtonComponent$Destination$Url(UrlSurrogate.getUrl_lid-z7Tp-4o(..), UrlSurrogate.getMethod(..), 0);
        return new ButtonComponent$Destination$Url(..);
      L_42:
        ra0.p("`url` cannot be null when `destination` is `url`.");
        return 0;
        if (if-eqz(url)) goto L_5e;
        url.getUrl_lid-z7Tp-4o();
        url.getMethod();
        new ButtonComponent$Destination$Terms(UrlSurrogate.getUrl_lid-z7Tp-4o(..), UrlSurrogate.getMethod(..), 0);
        return new ButtonComponent$Destination$Terms(..);
      L_5e:
        ra0.p("`url` cannot be null when `destination` is `terms`.");
        return 0;
        if (if-eqz(url)) goto L_7a;
        url.getUrl_lid-z7Tp-4o();
        url.getMethod();
        new ButtonComponent$Destination$PrivacyPolicy(UrlSurrogate.getUrl_lid-z7Tp-4o(..), UrlSurrogate.getMethod(..), 0);
        return new ButtonComponent$Destination$PrivacyPolicy(..);
      L_7a:
        ra0.p("`url` cannot be null when `destination` is `privacy_policy`.");
        return 0;
        return ButtonComponent$Destination$CustomerCenter.INSTANCE;
        ra0.p("`destination` cannot be null when `action` is `navigate_to`.");
        return 0;
    }

    public static final void write$Self$purchases_defaultsRelease(ActionSurrogate p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ActionTypeSurrogateDeserializer.INSTANCE, type);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f;
      L_f:
        if (if-eqz(destination)) goto L_1b;
      L_13:
        p1.A(p2, 1, DestinationSurrogateDeserializer.INSTANCE, destination);
      L_1b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_22;
      L_22:
        if (if-eqz(url)) goto L_2e;
      L_26:
        p1.A(p2, 2, UrlSurrogate$$serializer.INSTANCE, url);
      L_2e:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_35;
      L_35:
        if (if-eqz(sheet)) goto L_41;
      L_39:
        p1.A(p2, 3, ButtonComponent$Destination$Sheet$$serializer.INSTANCE, sheet);
      L_41:
        return;
    }

    public final DestinationSurrogate getDestination() {
        return destination;
    }

    public final ButtonComponent$Destination$Sheet getSheet() {
        return sheet;
    }

    public final ActionTypeSurrogate getType() {
        return type;
    }

    public final UrlSurrogate getUrl() {
        return url;
    }

    public final ButtonComponent$Action toAction() {
        type.ordinal();
        ra0.d();
        return 0;
        0.toDestination();
        new ButtonComponent$Action$NavigateTo(ActionSurrogate.toDestination(..));
        return new ButtonComponent$Action$NavigateTo(..);
        return ButtonComponent$Action$CloseWorkflow.INSTANCE;
        return ButtonComponent$Action$WorkflowTrigger.INSTANCE;
        return ButtonComponent$Action$NavigateBack.INSTANCE;
        return ButtonComponent$Action$RestorePurchases.INSTANCE;
        return ButtonComponent$Action$Unknown.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ActionTypeSurrogate
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class ActionTypeSurrogate extends Enum {
    private static final ActionTypeSurrogate[] $VALUES;
    public static final ActionTypeSurrogate$Companion Companion;
    public static final ActionTypeSurrogate close_workflow;
    public static final ActionTypeSurrogate navigate_back;
    public static final ActionTypeSurrogate navigate_to;
    public static final ActionTypeSurrogate restore_purchases;
    public static final ActionTypeSurrogate unknown;
    public static final ActionTypeSurrogate workflow;

    private static final ActionTypeSurrogate[] $values() {
        return v0;
    }

    static <clinit>() {
        new ActionTypeSurrogate("restore_purchases", 0);
        restore_purchases = new ActionTypeSurrogate(..);
        new ActionTypeSurrogate("navigate_back", 1);
        navigate_back = new ActionTypeSurrogate(..);
        new ActionTypeSurrogate("navigate_to", 2);
        navigate_to = new ActionTypeSurrogate(..);
        new ActionTypeSurrogate("workflow", 3);
        workflow = new ActionTypeSurrogate(..);
        new ActionTypeSurrogate("close_workflow", 4);
        close_workflow = new ActionTypeSurrogate(..);
        new ActionTypeSurrogate("unknown", 5);
        unknown = new ActionTypeSurrogate(..);
        ActionTypeSurrogate.$values();
        $VALUES = ActionTypeSurrogate.$values(..);
        new ActionTypeSurrogate$Companion(0);
        Companion = new ActionTypeSurrogate$Companion(..);
        return;
    }

    private ActionTypeSurrogate(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static ActionTypeSurrogate valueOf(String p0) {
        Enum.valueOf(ActionTypeSurrogate.class, p0);
        return Enum.valueOf(..);
    }

    public static ActionTypeSurrogate[] values() {
        ActionTypeSurrogate.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ActionTypeSurrogateDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class ActionTypeSurrogateDeserializer extends EnumDeserializerWithDefault {
    public static final ActionTypeSurrogateDeserializer INSTANCE;

    static <clinit>() {
        new ActionTypeSurrogateDeserializer();
        INSTANCE = new ActionTypeSurrogateDeserializer(..);
        return;
    }

    private ActionTypeSurrogateDeserializer() {
        new EnumDeserializerWithDefault(ActionTypeSurrogate.unknown, 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.AnimationTypeSerializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class AnimationTypeSerializer extends EnumDeserializerWithDefault {
    public static final AnimationTypeSerializer INSTANCE;

    static <clinit>() {
        new AnimationTypeSerializer();
        INSTANCE = new AnimationTypeSerializer(..);
        return;
    }

    private AnimationTypeSerializer() {
        new EnumDeserializerWithDefault(PaywallAnimation$AnimationType.EASE_IN_OUT, AnimationTypeSerializer$1.INSTANCE);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent {
    private static final KSerializer[] $childSerializers;
    public static final ButtonComponent$Companion Companion;
    private final ButtonComponent$Action action;
    private final String id;
    private final String name;
    private final StackComponent stack;
    private final List stateUpdates;
    private final PaywallTransition transition;

    static <clinit>() {
        new ButtonComponent$Companion(0);
        Companion = new ButtonComponent$Companion(..);
        new ep(StateUpdateSerializer.INSTANCE, 0);
        $childSerializers = 6;
        return;
    }

    public ButtonComponent(int p0, ButtonComponent$Action p1, StackComponent p2, PaywallTransition p3, String p4, String p5, List p6, ih5 p7) {
        if (if-ne(3, p7)) goto L_32;
        new Object();
        action = p1;
        stack = p2;
        if (if-nez(p1)) goto L_14;
        transition = 0;
      L_14:
        transition = p3;
      L_16:
        if (if-nez(p1)) goto L_1d;
        name = 0;
      L_1d:
        name = p4;
      L_1f:
        if (if-nez(p1)) goto L_26;
        id = 0;
      L_26:
        id = p5;
      L_28:
        if (if-nez(p0)) goto L_2f;
        stateUpdates = 0;
        return;
      L_2f:
        stateUpdates = p6;
        return;
      L_32:
        ButtonComponent$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 3, ButtonComponent$$serializer.getDescriptor(..));
        throw 0;
    }

    public ButtonComponent(ButtonComponent$Action p0, StackComponent p1, PaywallTransition p2, String p3, String p4, List p5) {
        p0.getClass();
        p1.getClass();
        new Object();
        action = p0;
        stack = p1;
        transition = p2;
        name = p3;
        id = p4;
        stateUpdates = p5;
        return;
    }

    public ButtonComponent(ButtonComponent$Action p0, StackComponent p1, PaywallTransition p2, String p3, String p4, List p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        if (if-eqz(p7)) goto L_10;
      L_10:
        if (if-eqz(p6)) goto L_15;
      L_15:
        new ButtonComponent(p0, p1, 0, 0, 0, 0);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return ButtonComponent.$childSerializers;
    }

    public static void getStateUpdates$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(ButtonComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ActionSerializer.INSTANCE, action);
        p1.V(p2, 1, StackComponent$$serializer.INSTANCE, stack);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_19;
      L_19:
        if (if-eqz(transition)) goto L_25;
      L_1d:
        p1.A(p2, 2, PaywallTransition$$serializer.INSTANCE, transition);
      L_25:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2c;
      L_2c:
        if (if-eqz(name)) goto L_38;
      L_30:
        p1.A(p2, 3, bw5.a, name);
      L_38:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_3f;
      L_3f:
        if (if-eqz(id)) goto L_4b;
      L_43:
        p1.A(p2, 4, bw5.a, id);
      L_4b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_52;
      L_52:
        if (if-eqz(stateUpdates)) goto L_60;
      L_56:
        p1.A(p2, 5, ButtonComponent.$childSerializers, stateUpdates);
      L_60:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(action, action);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(stack, stack);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(transition, transition);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(id, id);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(stateUpdates, stateUpdates);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        return 1;
    }

    public final ButtonComponent$Action getAction() {
        return action;
    }

    public final String getId() {
        return id;
    }

    public final String getName() {
        return name;
    }

    public final StackComponent getStack() {
        return stack;
    }

    public final List getStateUpdates() {
        return stateUpdates;
    }

    public final PaywallTransition getTransition() {
        return transition;
    }

    public int hashCode() {
        action.hashCode();
        stack.hashCode();
        if (if-nez(transition)) goto L_18;
      L_18:
        0.hashCode();
      L_1c:
        if (if-nez(name)) goto L_25;
      L_25:
        0.hashCode();
      L_29:
        if (if-nez(id)) goto L_32;
      L_32:
        0.hashCode();
      L_36:
        if (if-nez(stateUpdates)) goto L_3e;
      L_3e:
        stateUpdates.hashCode();
      L_42:
        return StackComponent.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ButtonComponent(action=");
        new StringBuilder(..).append(action);
        new StringBuilder(..).append(", stack=");
        new StringBuilder(..).append(stack);
        new StringBuilder(..).append(", transition=");
        new StringBuilder(..).append(transition);
        new StringBuilder(..).append(", name=");
        new StringBuilder(..).append(name);
        new StringBuilder(..).append(", id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", stateUpdates=");
        db0.q(new StringBuilder(..), stateUpdates, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CarouselComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CarouselComponent {
    private static final KSerializer[] $childSerializers;
    public static final CarouselComponent$Companion Companion;
    private final CarouselComponent$AutoAdvancePages autoAdvance;
    private final Background background;
    private final ColorScheme backgroundColor;
    private final Border border;
    private final Integer initialPageIndex;
    private final Boolean loop;
    private final Padding margin;
    private final String name;
    private final List overrides;
    private final Padding padding;
    private final VerticalAlignment pageAlignment;
    private final CarouselComponent$PageControl pageControl;
    private final Integer pagePeek;
    private final Float pageSpacing;
    private final List pages;
    private final Shadow shadow;
    private final Shape shape;
    private final Size size;
    private final List stateUpdates;
    private final Boolean visible;

    static <clinit>() {
        new CarouselComponent$Companion(0);
        Companion = new CarouselComponent$Companion(..);
        new ep(StackComponent$$serializer.INSTANCE, 0);
        ComponentOverride.Companion.serializer(PartialCarouselComponent$$serializer.INSTANCE);
        new ep(ComponentOverride$Companion.serializer(..), 0);
        new ep(StateUpdateSerializer.INSTANCE, 0);
        $childSerializers = 20;
        return;
    }

    public CarouselComponent(int p0, List p1, Boolean p2, Integer p3, VerticalAlignment p4, Size p5, Integer p6, Float p7, ColorScheme p8, Background p9, Padding p10, Padding p11, Shape p12, Border p13, Shadow p14, CarouselComponent$PageControl p15, Boolean p16, CarouselComponent$AutoAdvancePages p17, List p18, String p19, List p20, ih5 p21) {
        if (if-ne(9, v0)) goto L_e6;
        new Object();
        pages = p1;
        if (if-nez(p1)) goto L_13;
        visible = 0;
      L_13:
        visible = p2;
      L_15:
        if (if-nez(p1)) goto L_1c;
        initialPageIndex = 0;
      L_1c:
        initialPageIndex = p3;
      L_1e:
        pageAlignment = p4;
        if (if-nez(p1)) goto L_37;
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        size = new Size(..);
      L_37:
        size = p5;
      L_39:
        if (if-nez(new Size(..))) goto L_40;
        pagePeek = 0;
      L_40:
        pagePeek = p6;
      L_42:
        if (if-nez(new Size(..))) goto L_49;
        pageSpacing = 0;
      L_49:
        pageSpacing = p7;
      L_4b:
        if (if-nez(new Size(..))) goto L_52;
        backgroundColor = 0;
      L_52:
        backgroundColor = p8;
      L_54:
        if (if-nez(new Size(..))) goto L_5b;
        background = 0;
      L_5b:
        background = p9;
      L_5d:
        if (if-nez(new Size(..))) goto L_6a;
        Padding.Companion.getZero();
        padding = Padding$Companion.getZero(..);
      L_6a:
        padding = p10;
      L_6c:
        if (if-nez(Padding$Companion.getZero(..))) goto L_79;
        Padding.Companion.getZero();
        margin = Padding$Companion.getZero(..);
      L_79:
        margin = p11;
      L_7b:
        if (if-nez(Padding$Companion.getZero(..))) goto L_82;
        shape = 0;
      L_82:
        shape = p12;
      L_86:
        if (if-nez(p12)) goto L_8d;
        border = 0;
      L_8d:
        border = p13;
      L_91:
        if (if-nez(p13)) goto L_98;
        shadow = 0;
      L_98:
        shadow = p14;
      L_9c:
        if (if-nez(p14)) goto L_a3;
        pageControl = 0;
      L_a3:
        pageControl = p15;
      L_a7:
        if (if-nez(32768)) goto L_b0;
        loop = 0;
      L_b0:
        loop = p16;
      L_b4:
        if (if-nez(0x10000)) goto L_bc;
        autoAdvance = 0;
      L_bc:
        autoAdvance = p17;
      L_c0:
        if (if-nez(0x20000)) goto L_ca;
      L_c7:
        overrides = EmptyList.d;
      L_ca:
      L_cd:
        if (if-nez(0x40000)) goto L_d5;
        name = 0;
      L_d5:
        name = p19;
      L_d9:
        if (if-nez(p0)) goto L_e1;
        stateUpdates = 0;
        return;
      L_e1:
        stateUpdates = p20;
        return;
      L_e6:
        CarouselComponent$$serializer.getDescriptor();
        de4.H(p20, 9, CarouselComponent$$serializer.getDescriptor(..));
        throw 0;
    }

    public CarouselComponent(List p0, Boolean p1, Integer p2, VerticalAlignment p3, Size p4, Integer p5, Float p6, ColorScheme p7, Background p8, Padding p9, Padding p10, Shape p11, Border p12, Shadow p13, CarouselComponent$PageControl p14, Boolean p15, CarouselComponent$AutoAdvancePages p16, List p17, String p18, List p19) {
        p0.getClass();
        p3.getClass();
        p4.getClass();
        p9.getClass();
        p10.getClass();
        p17.getClass();
        new Object();
        pages = p0;
        visible = p1;
        initialPageIndex = p2;
        pageAlignment = p3;
        size = p4;
        pagePeek = p5;
        pageSpacing = p6;
        backgroundColor = p7;
        background = p8;
        padding = p9;
        margin = p10;
        shape = p11;
        border = p12;
        shadow = p13;
        pageControl = p14;
        loop = p15;
        autoAdvance = p16;
        overrides = p17;
        name = p18;
        stateUpdates = p19;
        return;
    }

    public CarouselComponent(List p0, Boolean p1, Integer p2, VerticalAlignment p3, Size p4, Integer p5, Float p6, ColorScheme p7, Background p8, Padding p9, Padding p10, Shape p11, Border p12, Shadow p13, CarouselComponent$PageControl p14, Boolean p15, CarouselComponent$AutoAdvancePages p16, List p17, String p18, List p19, int p20, DefaultConstructorMarker p21) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(v1)) goto L_11;
      L_11:
      L_13:
        if (if-eqz(v1)) goto L_29;
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
      L_29:
      L_2b:
        if (if-eqz(new Size(..))) goto L_31;
      L_31:
      L_33:
        if (if-eqz(new Size(..))) goto L_39;
      L_39:
      L_3b:
        if (if-eqz(new Size(..))) goto L_41;
      L_41:
      L_43:
        if (if-eqz(new Size(..))) goto L_49;
      L_49:
      L_4b:
        if (if-eqz(new Size(..))) goto L_57;
        Padding.Companion.getZero();
      L_57:
      L_59:
        if (if-eqz(Padding$Companion.getZero(..))) goto L_65;
        Padding.Companion.getZero();
      L_65:
      L_67:
        if (if-eqz(Padding$Companion.getZero(..))) goto L_6d;
      L_6d:
      L_6f:
        if (if-eqz(Padding$Companion.getZero(..))) goto L_76;
      L_76:
      L_78:
        if (if-eqz(Padding$Companion.getZero(..))) goto L_7f;
      L_7f:
      L_81:
        if (if-eqz(Padding$Companion.getZero(..))) goto L_88;
      L_88:
      L_8a:
        if (if-eqz(32768)) goto L_93;
      L_93:
      L_95:
        if (if-eqz(0x10000)) goto L_9d;
      L_9d:
      L_9f:
        if (if-eqz(0x20000)) goto L_a9;
      L_a9:
      L_ab:
        if (if-eqz(0x40000)) goto L_b3;
      L_b3:
      L_b5:
        if (if-eqz(p20)) goto L_c3;
      L_bc:
      L_c3:
      L_c6:
        new CarouselComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return CarouselComponent.$childSerializers;
    }

    public static void getAutoAdvance$annotations() {
        return;
    }

    public static void getBackgroundColor$annotations() {
        return;
    }

    public static void getInitialPageIndex$annotations() {
        return;
    }

    public static void getPageAlignment$annotations() {
        return;
    }

    public static void getPageControl$annotations() {
        return;
    }

    public static void getPagePeek$annotations() {
        return;
    }

    public static void getPageSpacing$annotations() {
        return;
    }

    public static void getStateUpdates$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CarouselComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, v2, pages);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_14;
      L_14:
        if (if-eqz(visible)) goto L_1f;
      L_18:
        p1.A(p2, 1, z30.a, visible);
      L_1f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_26;
      L_26:
        if (if-eqz(initialPageIndex)) goto L_32;
      L_2a:
        p1.A(p2, 2, cq2.a, initialPageIndex);
      L_32:
        p1.V(p2, 3, VerticalAlignmentDeserializer.INSTANCE, pageAlignment);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_41;
      L_41:
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        Intrinsics.c(size, new Size(..));
        if (if-nez(Intrinsics.c(..))) goto L_61;
      L_59:
        p1.V(p2, 4, Size$$serializer.INSTANCE, size);
      L_61:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_68;
      L_68:
        if (if-eqz(pagePeek)) goto L_74;
      L_6c:
        p1.A(p2, 5, cq2.a, pagePeek);
      L_74:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7b;
      L_7b:
        if (if-eqz(pageSpacing)) goto L_87;
      L_7f:
        p1.A(p2, 6, lx1.a, pageSpacing);
      L_87:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_8e;
      L_8e:
        if (if-eqz(backgroundColor)) goto L_9a;
      L_92:
        p1.A(p2, 7, ColorScheme$$serializer.INSTANCE, backgroundColor);
      L_9a:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_a1;
      L_a1:
        if (if-eqz(background)) goto L_ae;
      L_a5:
        p1.A(p2, 8, BackgroundDeserializer.INSTANCE, background);
      L_ae:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_b5;
      L_b5:
        Padding.Companion.getZero();
        Intrinsics.c(padding, Padding$Companion.getZero(..));
        if (if-nez(Intrinsics.c(..))) goto L_cc;
      L_c3:
        p1.V(p2, 9, Padding$$serializer.INSTANCE, padding);
      L_cc:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_d3;
      L_d3:
        Padding.Companion.getZero();
        Intrinsics.c(margin, Padding$Companion.getZero(..));
        if (if-nez(Intrinsics.c(..))) goto L_ea;
      L_e1:
        p1.V(p2, 10, Padding$$serializer.INSTANCE, margin);
      L_ea:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f1;
      L_f1:
        if (if-eqz(shape)) goto L_fe;
      L_f5:
        p1.A(p2, 11, ShapeDeserializer.INSTANCE, shape);
      L_fe:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_105;
      L_105:
        if (if-eqz(border)) goto L_112;
      L_109:
        p1.A(p2, 12, Border$$serializer.INSTANCE, border);
      L_112:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_119;
      L_119:
        if (if-eqz(shadow)) goto L_126;
      L_11d:
        p1.A(p2, 13, Shadow$$serializer.INSTANCE, shadow);
      L_126:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_12d;
      L_12d:
        if (if-eqz(pageControl)) goto L_13a;
      L_131:
        p1.A(p2, 14, CarouselComponent$PageControl$$serializer.INSTANCE, pageControl);
      L_13a:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_141;
      L_141:
        if (if-eqz(loop)) goto L_14e;
      L_145:
        p1.A(p2, 15, z30.a, loop);
      L_14e:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_155;
      L_155:
        if (if-eqz(autoAdvance)) goto L_162;
      L_159:
        p1.A(p2, 16, CarouselComponent$AutoAdvancePages$$serializer.INSTANCE, autoAdvance);
      L_162:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_169;
      L_169:
        Intrinsics.c(overrides, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_17e;
      L_173:
        p1.V(p2, 17, EmptyList.d, overrides);
      L_17e:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_185;
      L_185:
        if (if-eqz(name)) goto L_192;
      L_189:
        p1.A(p2, 18, bw5.a, name);
      L_192:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_199;
      L_199:
        if (if-eqz(stateUpdates)) goto L_1a8;
      L_19d:
        p1.A(p2, 19, CarouselComponent.$childSerializers, stateUpdates);
      L_1a8:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(pages, pages);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(initialPageIndex, initialPageIndex);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        if (if-eq(pageAlignment, pageAlignment)) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(pagePeek, pagePeek);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(pageSpacing, pageSpacing);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(backgroundColor, backgroundColor);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        Intrinsics.c(background, background);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        return 0;
      L_6b:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_76;
        return 0;
      L_76:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_81;
        return 0;
      L_81:
        Intrinsics.c(shape, shape);
        if (if-nez(Intrinsics.c(..))) goto L_8c;
        return 0;
      L_8c:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_97;
        return 0;
      L_97:
        Intrinsics.c(shadow, shadow);
        if (if-nez(Intrinsics.c(..))) goto L_a2;
        return 0;
      L_a2:
        Intrinsics.c(pageControl, pageControl);
        if (if-nez(Intrinsics.c(..))) goto L_ad;
        return 0;
      L_ad:
        Intrinsics.c(loop, loop);
        if (if-nez(Intrinsics.c(..))) goto L_b8;
        return 0;
      L_b8:
        Intrinsics.c(autoAdvance, autoAdvance);
        if (if-nez(Intrinsics.c(..))) goto L_c3;
        return 0;
      L_c3:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_ce;
        return 0;
      L_ce:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_d9;
        return 0;
      L_d9:
        Intrinsics.c(stateUpdates, stateUpdates);
        if (if-nez(Intrinsics.c(..))) goto L_e4;
        return 0;
      L_e4:
        return 1;
    }

    public final CarouselComponent$AutoAdvancePages getAutoAdvance() {
        return autoAdvance;
    }

    public final Background getBackground() {
        return background;
    }

    public final ColorScheme getBackgroundColor() {
        return backgroundColor;
    }

    public final Border getBorder() {
        return border;
    }

    public final Integer getInitialPageIndex() {
        return initialPageIndex;
    }

    public final Boolean getLoop() {
        return loop;
    }

    public final Padding getMargin() {
        return margin;
    }

    public final String getName() {
        return name;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final Padding getPadding() {
        return padding;
    }

    public final VerticalAlignment getPageAlignment() {
        return pageAlignment;
    }

    public final CarouselComponent$PageControl getPageControl() {
        return pageControl;
    }

    public final Integer getPagePeek() {
        return pagePeek;
    }

    public final Float getPageSpacing() {
        return pageSpacing;
    }

    public final List getPages() {
        return pages;
    }

    public final Shadow getShadow() {
        return shadow;
    }

    public final Shape getShape() {
        return shape;
    }

    public final Size getSize() {
        return size;
    }

    public final List getStateUpdates() {
        return stateUpdates;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        pages.hashCode();
        if (if-nez(visible)) goto L_10;
      L_10:
        0.hashCode();
      L_14:
        if (if-nez(initialPageIndex)) goto L_1c;
      L_1c:
        0.hashCode();
      L_20:
        pageAlignment.hashCode();
        size.hashCode();
        if (if-nez(pagePeek)) goto L_38;
      L_38:
        0.hashCode();
      L_3c:
        if (if-nez(pageSpacing)) goto L_44;
      L_44:
        0.hashCode();
      L_48:
        if (if-nez(backgroundColor)) goto L_50;
      L_50:
        0.hashCode();
      L_54:
        if (if-nez(background)) goto L_5c;
      L_5c:
        0.hashCode();
      L_60:
        padding.hashCode();
        margin.hashCode();
        if (if-nez(shape)) goto L_78;
      L_78:
        0.hashCode();
      L_7c:
        if (if-nez(border)) goto L_84;
      L_84:
        0.hashCode();
      L_88:
        if (if-nez(shadow)) goto L_90;
      L_90:
        0.hashCode();
      L_94:
        if (if-nez(pageControl)) goto L_9c;
      L_9c:
        0.hashCode();
      L_a0:
        if (if-nez(loop)) goto L_a8;
      L_a8:
        0.hashCode();
      L_ac:
        if (if-nez(autoAdvance)) goto L_b4;
      L_b4:
        0.hashCode();
      L_b8:
        xp5.d(Padding.hashCode(..), 31, overrides);
        if (if-nez(name)) goto L_c6;
      L_c6:
        0.hashCode();
      L_ca:
        if (if-nez(stateUpdates)) goto L_d1;
      L_d1:
        stateUpdates.hashCode();
      L_d5:
        return xp5.d(..);
    }

    public String toString() {
        new StringBuilder("CarouselComponent(pages=");
        new StringBuilder(..).append(pages);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", initialPageIndex=");
        new StringBuilder(..).append(initialPageIndex);
        new StringBuilder(..).append(", pageAlignment=");
        new StringBuilder(..).append(pageAlignment);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", pagePeek=");
        new StringBuilder(..).append(pagePeek);
        new StringBuilder(..).append(", pageSpacing=");
        new StringBuilder(..).append(pageSpacing);
        new StringBuilder(..).append(", backgroundColor=");
        new StringBuilder(..).append(backgroundColor);
        new StringBuilder(..).append(", background=");
        new StringBuilder(..).append(background);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", shape=");
        new StringBuilder(..).append(shape);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", shadow=");
        new StringBuilder(..).append(shadow);
        new StringBuilder(..).append(", pageControl=");
        new StringBuilder(..).append(pageControl);
        new StringBuilder(..).append(", loop=");
        new StringBuilder(..).append(loop);
        new StringBuilder(..).append(", autoAdvance=");
        new StringBuilder(..).append(autoAdvance);
        new StringBuilder(..).append(", overrides=");
        new StringBuilder(..).append(overrides);
        new StringBuilder(..).append(", name=");
        new StringBuilder(..).append(name);
        new StringBuilder(..).append(", stateUpdates=");
        db0.q(new StringBuilder(..), stateUpdates, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CarouselPageControlPositionDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CarouselPageControlPositionDeserializer extends EnumDeserializerWithDefault {
    public static final CarouselPageControlPositionDeserializer INSTANCE;

    static <clinit>() {
        new CarouselPageControlPositionDeserializer();
        INSTANCE = new CarouselPageControlPositionDeserializer(..);
        return;
    }

    private CarouselPageControlPositionDeserializer() {
        new EnumDeserializerWithDefault(CarouselComponent$PageControl$Position.BOTTOM, 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CarouselTransitionTypeDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CarouselTransitionTypeDeserializer extends EnumDeserializerWithDefault {
    public static final CarouselTransitionTypeDeserializer INSTANCE;

    static <clinit>() {
        new CarouselTransitionTypeDeserializer();
        INSTANCE = new CarouselTransitionTypeDeserializer(..);
        return;
    }

    private CarouselTransitionTypeDeserializer() {
        new EnumDeserializerWithDefault(CarouselComponent$AutoAdvancePages$TransitionType.SLIDE, 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CountdownComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CountdownComponent {
    private static final KSerializer[] $childSerializers;
    public static final CountdownComponent$Companion Companion;
    private final CountdownComponent$CountFrom countFrom;
    private final StackComponent countdownStack;
    private final StackComponent endStack;
    private final StackComponent fallback;
    private final CountdownComponent$CountdownStyle style;

    static <clinit>() {
        new CountdownComponent$Companion(0);
        Companion = new CountdownComponent$Companion(..);
        CountdownComponent$CountFrom$Companion.serializer();
        $childSerializers = 5;
        return;
    }

    public CountdownComponent(int p0, CountdownComponent$CountdownStyle p1, CountdownComponent$CountFrom p2, StackComponent p3, StackComponent p4, StackComponent p5, ih5 p6) {
        if (if-ne(5, p6)) goto L_2b;
        new Object();
        style = p1;
        if (if-nez(p1)) goto L_14;
        countFrom = CountdownComponent$CountFrom.DAYS;
      L_14:
        countFrom = p2;
      L_16:
        countdownStack = p3;
        if (if-nez(CountdownComponent$CountFrom.DAYS)) goto L_1f;
        endStack = 0;
      L_1f:
        endStack = p4;
      L_21:
        if (if-nez(p0)) goto L_28;
        fallback = 0;
        return;
      L_28:
        fallback = p5;
        return;
      L_2b:
        CountdownComponent$$serializer.getDescriptor();
        de4.H(p0, 5, CountdownComponent$$serializer.getDescriptor(..));
        throw 0;
    }

    public CountdownComponent(CountdownComponent$CountdownStyle p0, CountdownComponent$CountFrom p1, StackComponent p2, StackComponent p3, StackComponent p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        style = p0;
        countFrom = p1;
        countdownStack = p2;
        endStack = p3;
        fallback = p4;
        return;
    }

    public CountdownComponent(CountdownComponent$CountdownStyle p0, CountdownComponent$CountFrom p1, StackComponent p2, StackComponent p3, StackComponent p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(CountdownComponent$CountFrom.DAYS)) goto L_e;
      L_e:
      L_f:
        if (if-eqz(CountdownComponent$CountFrom.DAYS)) goto L_18;
      L_14:
      L_18:
      L_1a:
        new CountdownComponent(p0, CountdownComponent$CountFrom.DAYS, p2, p3, p4);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return CountdownComponent.$childSerializers;
    }

    public static void getCountFrom$annotations() {
        return;
    }

    public static void getCountdownStack$annotations() {
        return;
    }

    public static void getEndStack$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CountdownComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, CountdownComponent$CountdownStyle$$serializer.INSTANCE, style);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_11;
      L_11:
        if (if-eq(countFrom, CountdownComponent$CountFrom.DAYS)) goto L_21;
      L_17:
        p1.V(p2, 1, CountdownComponent.$childSerializers, countFrom);
      L_21:
        p1.V(p2, 2, StackComponent$$serializer.INSTANCE, countdownStack);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_30;
      L_30:
        if (if-eqz(endStack)) goto L_3a;
      L_34:
        p1.A(p2, 3, StackComponent$$serializer.INSTANCE, endStack);
      L_3a:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_41;
      L_41:
        if (if-eqz(fallback)) goto L_4b;
      L_45:
        p1.A(p2, 4, StackComponent$$serializer.INSTANCE, fallback);
      L_4b:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(style, style);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(countFrom, countFrom)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(countdownStack, countdownStack);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(endStack, endStack);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(fallback, fallback);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        return 1;
    }

    public final CountdownComponent$CountFrom getCountFrom() {
        return countFrom;
    }

    public final StackComponent getCountdownStack() {
        return countdownStack;
    }

    public final StackComponent getEndStack() {
        return endStack;
    }

    public final StackComponent getFallback() {
        return fallback;
    }

    public final CountdownComponent$CountdownStyle getStyle() {
        return style;
    }

    public int hashCode() {
        style.hashCode();
        countFrom.hashCode();
        countdownStack.hashCode();
        if (if-nez(endStack)) goto L_21;
      L_21:
        0.hashCode();
      L_25:
        if (if-nez(fallback)) goto L_2d;
      L_2d:
        fallback.hashCode();
      L_31:
        return StackComponent.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CountdownComponent(style=");
        new StringBuilder(..).append(style);
        new StringBuilder(..).append(", countFrom=");
        new StringBuilder(..).append(countFrom);
        new StringBuilder(..).append(", countdownStack=");
        new StringBuilder(..).append(countdownStack);
        new StringBuilder(..).append(", endStack=");
        new StringBuilder(..).append(endStack);
        new StringBuilder(..).append(", fallback=");
        new StringBuilder(..).append(fallback);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.DestinationSurrogate
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class DestinationSurrogate extends Enum {
    private static final DestinationSurrogate[] $VALUES;
    public static final DestinationSurrogate$Companion Companion;
    public static final DestinationSurrogate customer_center;
    public static final DestinationSurrogate privacy_policy;
    public static final DestinationSurrogate sheet;
    public static final DestinationSurrogate terms;
    public static final DestinationSurrogate unknown;
    public static final DestinationSurrogate url;

    private static final DestinationSurrogate[] $values() {
        return v0;
    }

    static <clinit>() {
        new DestinationSurrogate("customer_center", 0);
        customer_center = new DestinationSurrogate(..);
        new DestinationSurrogate("privacy_policy", 1);
        privacy_policy = new DestinationSurrogate(..);
        new DestinationSurrogate("terms", 2);
        terms = new DestinationSurrogate(..);
        new DestinationSurrogate("url", 3);
        url = new DestinationSurrogate(..);
        new DestinationSurrogate("sheet", 4);
        sheet = new DestinationSurrogate(..);
        new DestinationSurrogate("unknown", 5);
        unknown = new DestinationSurrogate(..);
        DestinationSurrogate.$values();
        $VALUES = DestinationSurrogate.$values(..);
        new DestinationSurrogate$Companion(0);
        Companion = new DestinationSurrogate$Companion(..);
        return;
    }

    private DestinationSurrogate(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static DestinationSurrogate valueOf(String p0) {
        Enum.valueOf(DestinationSurrogate.class, p0);
        return Enum.valueOf(..);
    }

    public static DestinationSurrogate[] values() {
        DestinationSurrogate.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.DestinationSurrogateDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class DestinationSurrogateDeserializer extends EnumDeserializerWithDefault {
    public static final DestinationSurrogateDeserializer INSTANCE;

    static <clinit>() {
        new DestinationSurrogateDeserializer();
        INSTANCE = new DestinationSurrogateDeserializer(..);
        return;
    }

    private DestinationSurrogateDeserializer() {
        new EnumDeserializerWithDefault(DestinationSurrogate.unknown, 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.DisplacementStrategyDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class DisplacementStrategyDeserializer extends EnumDeserializerWithDefault {
    public static final DisplacementStrategyDeserializer INSTANCE;

    static <clinit>() {
        new DisplacementStrategyDeserializer();
        INSTANCE = new DisplacementStrategyDeserializer(..);
        return;
    }

    private DisplacementStrategyDeserializer() {
        new EnumDeserializerWithDefault(PaywallTransition$DisplacementStrategy.GREEDY, DisplacementStrategyDeserializer$1.INSTANCE);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.FallbackHeaderComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class FallbackHeaderComponent {
    private static final y63 $cachedSerializer$delegate;
    public static final FallbackHeaderComponent INSTANCE;

    static <clinit>() {
        new FallbackHeaderComponent();
        INSTANCE = new FallbackHeaderComponent(..);
        a.a(LazyThreadSafetyMode.e, FallbackHeaderComponent$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private FallbackHeaderComponent() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        FallbackHeaderComponent.get$cachedSerializer();
        return FallbackHeaderComponent.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.FontSizeSerializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class FontSizeSerializer {
    public static final FontSizeSerializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new FontSizeSerializer();
        INSTANCE = new FontSizeSerializer(..);
        vb4.c("FontSize", at4.g);
        descriptor = vb4.c(..);
        return;
    }

    private FontSizeSerializer() {
        new Object();
        return;
    }

    public Integer deserialize(Decoder p0) {
        p0.getClass();
        if (if-eqz(this)) goto L_b;
      L_b:
      L_c:
        if (if-eqz(0)) goto L_f1;
        0.k();
        if (if-eqz(0)) goto L_19;
      L_19:
        if (if-eqz(qv2.k(..))) goto L_e9;
        qv2.k(..).b();
        if (if-eqz(d.b(..))) goto L_ab;
        qv2.k(..).a();
        d.a(..).hashCode();
        d.a(..).equals("heading_xs");
        if (if-eqz(String.equals(..))) goto L_9f;
        16.equals("heading_xl");
        if (if-eqz(String.equals(..))) goto L_9f;
        34.equals("heading_xxl");
        if (if-eqz(String.equals(..))) goto L_9f;
        40.equals("body_xl");
        if (if-eqz(String.equals(..))) goto L_9f;
        18.equals("heading_s");
        if (if-eqz(String.equals(..))) goto L_9f;
        20.equals("heading_m");
        if (if-eqz(String.equals(..))) goto L_9f;
        24.equals("heading_l");
        if (if-eqz(String.equals(..))) goto L_9f;
        28.equals("body_s");
        if (if-eqz(String.equals(..))) goto L_9f;
        13.equals("body_m");
        if (if-eqz(String.equals(..))) goto L_9f;
        15.equals("body_l");
        if (if-eqz(String.equals(..))) goto L_9f;
      L_9f:
        "Unknown font size name: ".concat(17);
        new IllegalArgumentException(String.concat(..));
        throw new IllegalArgumentException(..);
      L_ab:
        vv2.k("Unknown font size name: ");
        if (if-gtz(-2147483648L)) goto L_c3;
        if (if-gtz(2147483647L)) goto L_c3;
      L_be:
        Integer.valueOf(vv2.k(..));
        return Integer.valueOf(..);
      L_c3:
        "Unknown font size name: ".a();
        new StringBuilder();
        new StringBuilder(..).append(d.a(..));
        new StringBuilder(..).append(" is not an Int");
        new StringBuilder(..).toString();
        new NumberFormatException(StringBuilder.toString(..));
        throw new NumberFormatException(..);
        new NumberFormatException(..).getMessage();
        new NumberFormatException(Throwable.getMessage(..));
        throw new NumberFormatException(..);
      L_e9:
        new IllegalArgumentException("Expected font_size to be a JsonPrimitive");
        throw new IllegalArgumentException(..);
      L_f1:
        new IllegalArgumentException("Expected font_size to be part of a JSON object");
        throw new IllegalArgumentException(..);
    }

    public Object deserialize(Decoder p0) {
        FontSizeSerializer.deserialize(p0);
        return FontSizeSerializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return FontSizeSerializer.descriptor;
    }

    public void serialize(Encoder p0, int p1) {
        p0.getClass();
        new IllegalStateException("Serialization is not implemented as it is not (yet) needed.");
        throw new IllegalStateException(..);
    }

    public void serialize(Encoder p0, Object p1) {
        p1.intValue();
        FontSizeSerializer.serialize(p0, Number.intValue(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.HeaderComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class HeaderComponent {
    public static final HeaderComponent$Companion Companion;
    private final StackComponent stack;

    static <clinit>() {
        new HeaderComponent$Companion(0);
        Companion = new HeaderComponent$Companion(..);
        return;
    }

    public HeaderComponent(int p0, StackComponent p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        stack = p1;
        return;
      L_b:
        HeaderComponent$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 1, HeaderComponent$$serializer.getDescriptor(..));
        throw 0;
    }

    public HeaderComponent(StackComponent p0) {
        p0.getClass();
        new Object();
        stack = p0;
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(HeaderComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, StackComponent$$serializer.INSTANCE, stack);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(stack, stack);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final StackComponent getStack() {
        return stack;
    }

    public int hashCode() {
        stack.hashCode();
        return StackComponent.hashCode(..);
    }

    public String toString() {
        new StringBuilder("HeaderComponent(stack=");
        new StringBuilder(..).append(stack);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.IconComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class IconComponent {
    private static final KSerializer[] $childSerializers;
    public static final IconComponent$Companion Companion;
    private final String baseUrl;
    private final ColorScheme color;
    private final IconComponent$Formats formats;
    private final IconComponent$IconBackground iconBackground;
    private final String iconName;
    private final Padding margin;
    private final List overrides;
    private final Padding padding;
    private final Size size;
    private final Boolean visible;

    static <clinit>() {
        new IconComponent$Companion(0);
        Companion = new IconComponent$Companion(..);
        ComponentOverride.Companion.serializer(PartialIconComponent$$serializer.INSTANCE);
        new ep(ComponentOverride$Companion.serializer(..), 0);
        $childSerializers = 10;
        return;
    }

    public IconComponent(int p0, String p1, String p2, IconComponent$Formats p3, Boolean p4, Size p5, ColorScheme p6, Padding p7, Padding p8, IconComponent$IconBackground p9, List p10, ih5 p11) {
        if (if-ne(7, p11)) goto L_6a;
        new Object();
        baseUrl = p1;
        iconName = p2;
        formats = p3;
        if (if-nez(p1)) goto L_16;
        visible = 0;
      L_16:
        visible = p4;
      L_18:
        if (if-nez(p1)) goto L_2c;
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
        size = new Size(..);
      L_2c:
        size = p5;
      L_2e:
        if (if-nez(new Size(..))) goto L_35;
        color = 0;
      L_35:
        color = p6;
      L_37:
        if (if-nez(new Size(..))) goto L_44;
        Padding.Companion.getZero();
        padding = Padding$Companion.getZero(..);
      L_44:
        padding = p7;
      L_46:
        if (if-nez(Padding$Companion.getZero(..))) goto L_53;
        Padding.Companion.getZero();
        margin = Padding$Companion.getZero(..);
      L_53:
        margin = p8;
      L_55:
        if (if-nez(Padding$Companion.getZero(..))) goto L_5c;
        iconBackground = 0;
      L_5c:
        iconBackground = p9;
      L_5e:
        if (if-nez(p0)) goto L_67;
        overrides = EmptyList.d;
        return;
      L_67:
        overrides = p10;
        return;
      L_6a:
        IconComponent$$serializer.INSTANCE.getDescriptor();
        de4.H(EmptyList.d, 7, IconComponent$$serializer.getDescriptor(..));
        throw 0;
    }

    public IconComponent(String p0, String p1, IconComponent$Formats p2, Boolean p3, Size p4, ColorScheme p5, Padding p6, Padding p7, IconComponent$IconBackground p8, List p9) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p4.getClass();
        p6.getClass();
        p7.getClass();
        p9.getClass();
        new Object();
        baseUrl = p0;
        iconName = p1;
        formats = p2;
        visible = p3;
        size = p4;
        color = p5;
        padding = p6;
        margin = p7;
        iconBackground = p8;
        overrides = p9;
        return;
    }

    public IconComponent(String p0, String p1, IconComponent$Formats p2, Boolean p3, Size p4, ColorScheme p5, Padding p6, Padding p7, IconComponent$IconBackground p8, List p9, int p10, DefaultConstructorMarker p11) {
        if (if-eqz(p11)) goto L_6;
      L_6:
        if (if-eqz(p11)) goto L_17;
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
      L_17:
        if (if-eqz(SizeConstraint$Fill.INSTANCE)) goto L_1c;
      L_1c:
        if (if-eqz(SizeConstraint$Fill.INSTANCE)) goto L_26;
        Padding.Companion.getZero();
      L_26:
        if (if-eqz(SizeConstraint$Fill.INSTANCE)) goto L_30;
        Padding.Companion.getZero();
      L_30:
        if (if-eqz(SizeConstraint$Fill.INSTANCE)) goto L_35;
      L_35:
        if (if-eqz(p10)) goto L_3b;
      L_3b:
        new IconComponent(p0, p1, p2, 0, new Size(..), 0, Padding$Companion.getZero(..), Padding$Companion.getZero(..), 0, EmptyList.d);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return IconComponent.$childSerializers;
    }

    public static void getBaseUrl$annotations() {
        return;
    }

    public static void getIconBackground$annotations() {
        return;
    }

    public static void getIconName$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(IconComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, baseUrl);
        p1.U(p2, 1, iconName);
        p1.V(p2, 2, IconComponent$Formats$$serializer.INSTANCE, formats);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1d;
      L_1d:
        if (if-eqz(visible)) goto L_29;
      L_21:
        p1.A(p2, 3, z30.a, visible);
      L_29:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_30;
      L_30:
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
        Intrinsics.c(size, new Size(..));
        if (if-nez(Intrinsics.c(..))) goto L_4d;
      L_45:
        p1.V(p2, 4, Size$$serializer.INSTANCE, size);
      L_4d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_54;
      L_54:
        if (if-eqz(color)) goto L_60;
      L_58:
        p1.A(p2, 5, ColorScheme$$serializer.INSTANCE, color);
      L_60:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_67;
      L_67:
        Padding.Companion.getZero();
        Intrinsics.c(padding, Padding$Companion.getZero(..));
        if (if-nez(Intrinsics.c(..))) goto L_7d;
      L_75:
        p1.V(p2, 6, Padding$$serializer.INSTANCE, padding);
      L_7d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_84;
      L_84:
        Padding.Companion.getZero();
        Intrinsics.c(margin, Padding$Companion.getZero(..));
        if (if-nez(Intrinsics.c(..))) goto L_9a;
      L_92:
        p1.V(p2, 7, Padding$$serializer.INSTANCE, margin);
      L_9a:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_a1;
      L_a1:
        if (if-eqz(iconBackground)) goto L_ae;
      L_a5:
        p1.A(p2, 8, IconComponent$IconBackground$$serializer.INSTANCE, iconBackground);
      L_ae:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_b5;
      L_b5:
        Intrinsics.c(overrides, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_ca;
      L_bf:
        p1.V(p2, 9, IconComponent.$childSerializers, overrides);
      L_ca:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(baseUrl, baseUrl);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(iconName, iconName);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(formats, formats);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(color, color);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        Intrinsics.c(iconBackground, iconBackground);
        if (if-nez(Intrinsics.c(..))) goto L_6f;
        return 0;
      L_6f:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_7a;
        return 0;
      L_7a:
        return 1;
    }

    public final String getBaseUrl() {
        return baseUrl;
    }

    public final ColorScheme getColor() {
        return color;
    }

    public final IconComponent$Formats getFormats() {
        return formats;
    }

    public final IconComponent$IconBackground getIconBackground() {
        return iconBackground;
    }

    public final String getIconName() {
        return iconName;
    }

    public final Padding getMargin() {
        return margin;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final Padding getPadding() {
        return padding;
    }

    public final Size getSize() {
        return size;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        baseUrl.hashCode();
        xp5.f(String.hashCode(..), iconName, 31);
        formats.hashCode();
        if (if-nez(visible)) goto L_1e;
      L_1e:
        0.hashCode();
      L_22:
        size.hashCode();
        if (if-nez(color)) goto L_32;
      L_32:
        0.hashCode();
      L_36:
        padding.hashCode();
        margin.hashCode();
        if (if-nez(iconBackground)) goto L_4d;
      L_4d:
        iconBackground.hashCode();
      L_51:
        overrides.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("IconComponent(baseUrl=");
        new StringBuilder(..).append(baseUrl);
        new StringBuilder(..).append(", iconName=");
        new StringBuilder(..).append(iconName);
        new StringBuilder(..).append(", formats=");
        new StringBuilder(..).append(formats);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", color=");
        new StringBuilder(..).append(color);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", iconBackground=");
        new StringBuilder(..).append(iconBackground);
        new StringBuilder(..).append(", overrides=");
        db0.q(new StringBuilder(..), overrides, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ImageComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ImageComponent {
    private static final KSerializer[] $childSerializers;
    public static final ImageComponent$Companion Companion;
    private final Border border;
    private final ColorScheme colorOverlay;
    private final FitMode fitMode;
    private final Padding margin;
    private final MaskShape maskShape;
    private final String overrideSourceLid;
    private final List overrides;
    private final Padding padding;
    private final Shadow shadow;
    private final Size size;
    private final ThemeImageUrls source;
    private final Boolean visible;

    static <clinit>() {
        new ImageComponent$Companion(0);
        Companion = new ImageComponent$Companion(..);
        ComponentOverride.Companion.serializer(PartialImageComponent$$serializer.INSTANCE);
        new ep(ComponentOverride$Companion.serializer(..), 0);
        $childSerializers = 12;
        return;
    }

    private ImageComponent(int p0, ThemeImageUrls p1, Boolean p2, Size p3, String p4, MaskShape p5, ColorScheme p6, FitMode p7, Padding p8, Padding p9, Border p10, Shadow p11, List p12, ih5 p13) {
        if (if-ne(1, v0)) goto L_8b;
        new Object();
        source = p1;
        if (if-nez(p1)) goto L_12;
        visible = 0;
      L_12:
        visible = p2;
      L_14:
        if (if-nez(p1)) goto L_27;
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
        size = new Size(..);
      L_27:
        size = new SizeConstraint$Fit(..);
      L_29:
        if (if-nez(new Size(..))) goto L_30;
        overrideSourceLid = 0;
      L_30:
        overrideSourceLid = p4;
      L_32:
        if (if-nez(new Size(..))) goto L_39;
        maskShape = 0;
      L_39:
        maskShape = p5;
      L_3b:
        if (if-nez(new Size(..))) goto L_42;
        colorOverlay = 0;
      L_42:
        colorOverlay = p6;
      L_44:
        if (if-nez(new Size(..))) goto L_4d;
        fitMode = FitMode.FIT;
      L_4d:
        fitMode = p7;
      L_4f:
        if (if-nez(FitMode.FIT)) goto L_5c;
        Padding.Companion.getZero();
        padding = Padding$Companion.getZero(..);
      L_5c:
        padding = p8;
      L_5e:
        if (if-nez(Padding$Companion.getZero(..))) goto L_6b;
        Padding.Companion.getZero();
        margin = Padding$Companion.getZero(..);
      L_6b:
        margin = p9;
      L_6d:
        if (if-nez(Padding$Companion.getZero(..))) goto L_74;
        border = 0;
      L_74:
        border = p10;
      L_76:
        if (if-nez(Padding$Companion.getZero(..))) goto L_7d;
        shadow = 0;
      L_7d:
        shadow = p11;
      L_7f:
        if (if-nez(p0)) goto L_88;
      L_85:
        overrides = EmptyList.d;
        return;
      L_88:
      L_8b:
        ImageComponent$$serializer.INSTANCE.getDescriptor();
        de4.H(p12, 1, ImageComponent$$serializer.getDescriptor(..));
        throw 0;
    }

    public ImageComponent(int p0, ThemeImageUrls p1, Boolean p2, Size p3, String p4, MaskShape p5, ColorScheme p6, FitMode p7, Padding p8, Padding p9, Border p10, Shadow p11, List p12, ih5 p13, DefaultConstructorMarker p14) {
        new ImageComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    private ImageComponent(ThemeImageUrls p0, Boolean p1, Size p2, String p3, MaskShape p4, ColorScheme p5, FitMode p6, Padding p7, Padding p8, Border p9, Shadow p10, List p11) {
        p0.getClass();
        p2.getClass();
        p6.getClass();
        p7.getClass();
        p8.getClass();
        p11.getClass();
        new Object();
        source = p0;
        visible = p1;
        size = p2;
        overrideSourceLid = p3;
        maskShape = p4;
        colorOverlay = p5;
        fitMode = p6;
        padding = p7;
        margin = p8;
        border = p9;
        shadow = p10;
        overrides = p11;
        return;
    }

    public ImageComponent(ThemeImageUrls p0, Boolean p1, Size p2, String p3, MaskShape p4, ColorScheme p5, FitMode p6, Padding p7, Padding p8, Border p9, Shadow p10, List p11, int p12, DefaultConstructorMarker p13) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(v1)) goto L_1e;
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
      L_1e:
      L_20:
        if (if-eqz(new Size(..))) goto L_26;
      L_26:
      L_28:
        if (if-eqz(new Size(..))) goto L_2e;
      L_2e:
      L_30:
        if (if-eqz(new Size(..))) goto L_36;
      L_36:
      L_38:
        if (if-eqz(new Size(..))) goto L_40;
      L_40:
      L_42:
        if (if-eqz(FitMode.FIT)) goto L_4e;
        Padding.Companion.getZero();
      L_4e:
      L_50:
        if (if-eqz(Padding$Companion.getZero(..))) goto L_5c;
        Padding.Companion.getZero();
      L_5c:
      L_5e:
        if (if-eqz(Padding$Companion.getZero(..))) goto L_64;
      L_64:
      L_66:
        if (if-eqz(Padding$Companion.getZero(..))) goto L_6c;
      L_6c:
      L_6e:
        if (if-eqz(p12)) goto L_76;
      L_76:
      L_78:
        new ImageComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, 0);
        return;
    }

    public ImageComponent(ThemeImageUrls p0, Boolean p1, Size p2, String p3, MaskShape p4, ColorScheme p5, FitMode p6, Padding p7, Padding p8, Border p9, Shadow p10, List p11, DefaultConstructorMarker p12) {
        new ImageComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return ImageComponent.$childSerializers;
    }

    public static void getColorOverlay$annotations() {
        return;
    }

    public static void getFitMode$annotations() {
        return;
    }

    public static void getMaskShape$annotations() {
        return;
    }

    public static void getOverrideSourceLid-sa7TU9Q$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(ImageComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ThemeImageUrls$$serializer.INSTANCE, source);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_12;
      L_12:
        if (if-eqz(visible)) goto L_1d;
      L_16:
        p1.A(p2, 1, z30.a, visible);
      L_1d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_25;
      L_25:
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
        Intrinsics.c(size, new Size(..));
        if (if-nez(Intrinsics.c(..))) goto L_41;
      L_39:
        p1.V(p2, 2, Size$$serializer.INSTANCE, size);
      L_41:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_48;
      L_48:
        if (if-eqz(overrideSourceLid)) goto L_5a;
      L_4c:
        if (if-eqz(overrideSourceLid)) goto L_56;
        LocalizationKey.box-impl(overrideSourceLid);
      L_56:
        p1.A(p2, 3, LocalizationKey$$serializer.INSTANCE, LocalizationKey.box-impl(..));
      L_5a:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_61;
      L_61:
        if (if-eqz(maskShape)) goto L_6d;
      L_65:
        p1.A(p2, 4, MaskShapeDeserializer.INSTANCE, maskShape);
      L_6d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_74;
      L_74:
        if (if-eqz(colorOverlay)) goto L_80;
      L_78:
        p1.A(p2, 5, ColorScheme$$serializer.INSTANCE, colorOverlay);
      L_80:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_87;
      L_87:
        if (if-eq(fitMode, FitMode.FIT)) goto L_95;
      L_8d:
        p1.V(p2, 6, FitModeDeserializer.INSTANCE, fitMode);
      L_95:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_9c;
      L_9c:
        Padding.Companion.getZero();
        Intrinsics.c(padding, Padding$Companion.getZero(..));
        if (if-nez(Intrinsics.c(..))) goto L_b2;
      L_aa:
        p1.V(p2, 7, Padding$$serializer.INSTANCE, padding);
      L_b2:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_b9;
      L_b9:
        Padding.Companion.getZero();
        Intrinsics.c(margin, Padding$Companion.getZero(..));
        if (if-nez(Intrinsics.c(..))) goto L_d0;
      L_c7:
        p1.V(p2, 8, Padding$$serializer.INSTANCE, margin);
      L_d0:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_d7;
      L_d7:
        if (if-eqz(border)) goto L_e4;
      L_db:
        p1.A(p2, 9, Border$$serializer.INSTANCE, border);
      L_e4:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_eb;
      L_eb:
        if (if-eqz(shadow)) goto L_f8;
      L_ef:
        p1.A(p2, 10, Shadow$$serializer.INSTANCE, shadow);
      L_f8:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_ff;
      L_ff:
        Intrinsics.c(overrides, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_114;
      L_109:
        p1.V(p2, 11, ImageComponent.$childSerializers, overrides);
      L_114:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(source, source);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        if (if-nez(overrideSourceLid)) goto L_39;
        if (if-nez(overrideSourceLid)) goto L_37;
      L_37:
      L_39:
        if (if-nez(overrideSourceLid)) goto L_3c;
      L_3c:
        LocalizationKey.equals-impl0(0, overrideSourceLid);
      L_40:
        if (if-nez(LocalizationKey.equals-impl0(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(maskShape, maskShape);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(colorOverlay, colorOverlay);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        if (if-eq(fitMode, fitMode)) goto L_60;
        return 0;
      L_60:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        return 0;
      L_6b:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_76;
        return 0;
      L_76:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_81;
        return 0;
      L_81:
        Intrinsics.c(shadow, shadow);
        if (if-nez(Intrinsics.c(..))) goto L_8c;
        return 0;
      L_8c:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_97;
        return 0;
      L_97:
        return 1;
    }

    public final Border getBorder() {
        return border;
    }

    public final ColorScheme getColorOverlay() {
        return colorOverlay;
    }

    public final FitMode getFitMode() {
        return fitMode;
    }

    public final Padding getMargin() {
        return margin;
    }

    public final MaskShape getMaskShape() {
        return maskShape;
    }

    public final String getOverrideSourceLid-sa7TU9Q() {
        return overrideSourceLid;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final Padding getPadding() {
        return padding;
    }

    public final Shadow getShadow() {
        return shadow;
    }

    public final Size getSize() {
        return size;
    }

    public final ThemeImageUrls getSource() {
        return source;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        source.hashCode();
        if (if-nez(visible)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        size.hashCode();
        if (if-nez(overrideSourceLid)) goto L_25;
      L_25:
        LocalizationKey.hashCode-impl(0);
      L_29:
        if (if-nez(maskShape)) goto L_32;
      L_32:
        0.hashCode();
      L_36:
        if (if-nez(colorOverlay)) goto L_3f;
      L_3f:
        0.hashCode();
      L_43:
        fitMode.hashCode();
        padding.hashCode();
        margin.hashCode();
        if (if-nez(border)) goto L_67;
      L_67:
        0.hashCode();
      L_6b:
        if (if-nez(shadow)) goto L_73;
      L_73:
        shadow.hashCode();
      L_77:
        overrides.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ImageComponent(source=");
        new StringBuilder(..).append(source);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", overrideSourceLid=");
        if (if-nez(overrideSourceLid)) goto L_2c;
      L_2c:
        LocalizationKey.toString-impl("null");
      L_30:
        new StringBuilder(..).append(LocalizationKey.toString-impl(..));
        new StringBuilder(..).append(", maskShape=");
        new StringBuilder(..).append(maskShape);
        new StringBuilder(..).append(", colorOverlay=");
        new StringBuilder(..).append(colorOverlay);
        new StringBuilder(..).append(", fitMode=");
        new StringBuilder(..).append(fitMode);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", shadow=");
        new StringBuilder(..).append(shadow);
        new StringBuilder(..).append(", overrides=");
        db0.q(new StringBuilder(..), overrides, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PackageComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PackageComponent {
    private static final KSerializer[] $childSerializers;
    public static final PackageComponent$Companion Companion;
    private final boolean isSelectedByDefault;
    private final String name;
    private final List overrides;
    private final String packageId;
    private final PromoOfferConfig playStoreOffer;
    private final StackComponent stack;
    private final Boolean visible;

    static <clinit>() {
        new PackageComponent$Companion(0);
        Companion = new PackageComponent$Companion(..);
        ComponentOverride.Companion.serializer(PartialPackageComponent$$serializer.INSTANCE);
        new ep(ComponentOverride$Companion.serializer(..), 0);
        $childSerializers = 7;
        return;
    }

    public PackageComponent(int p0, String p1, boolean p2, StackComponent p3, PromoOfferConfig p4, String p5, Boolean p6, List p7, ih5 p8) {
        if (if-ne(7, p8)) goto L_36;
        new Object();
        packageId = p1;
        isSelectedByDefault = p2;
        stack = p3;
        if (if-nez(p1)) goto L_16;
        playStoreOffer = 0;
      L_16:
        playStoreOffer = p4;
      L_18:
        if (if-nez(p1)) goto L_1f;
        name = 0;
      L_1f:
        name = p5;
      L_21:
        if (if-nez(p1)) goto L_28;
        visible = 0;
      L_28:
        visible = p6;
      L_2a:
        if (if-nez(p0)) goto L_33;
        overrides = EmptyList.d;
        return;
      L_33:
        overrides = p7;
        return;
      L_36:
        PackageComponent$$serializer.getDescriptor();
        de4.H(EmptyList.d, 7, PackageComponent$$serializer.getDescriptor(..));
        throw 0;
    }

    public PackageComponent(String p0, boolean p1, StackComponent p2, PromoOfferConfig p3, String p4, Boolean p5, List p6) {
        p0.getClass();
        p2.getClass();
        p6.getClass();
        new Object();
        packageId = p0;
        isSelectedByDefault = p1;
        stack = p2;
        playStoreOffer = p3;
        name = p4;
        visible = p5;
        overrides = p6;
        return;
    }

    public PackageComponent(String p0, boolean p1, StackComponent p2, PromoOfferConfig p3, String p4, Boolean p5, List p6, int p7, DefaultConstructorMarker p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p8)) goto L_b;
      L_b:
        if (if-eqz(p8)) goto L_10;
      L_10:
        if (if-eqz(p7)) goto L_16;
      L_16:
        new PackageComponent(p0, p1, p2, 0, 0, 0, EmptyList.d);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return PackageComponent.$childSerializers;
    }

    public static void getName$annotations() {
        return;
    }

    public static void getPackageId$annotations() {
        return;
    }

    public static void getPlayStoreOffer$annotations() {
        return;
    }

    public static void isSelectedByDefault$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PackageComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, packageId);
        p1.T(p2, 1, isSelectedByDefault);
        p1.V(p2, 2, StackComponent$$serializer.INSTANCE, stack);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1d;
      L_1d:
        if (if-eqz(playStoreOffer)) goto L_29;
      L_21:
        p1.A(p2, 3, ResilientPromoOfferConfigSerializer.INSTANCE, playStoreOffer);
      L_29:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_30;
      L_30:
        if (if-eqz(name)) goto L_3c;
      L_34:
        p1.A(p2, 4, bw5.a, name);
      L_3c:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_43;
      L_43:
        if (if-eqz(visible)) goto L_4f;
      L_47:
        p1.A(p2, 5, z30.a, visible);
      L_4f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_56;
      L_56:
        Intrinsics.c(overrides, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_6a;
      L_60:
        p1.V(p2, 6, PackageComponent.$childSerializers, overrides);
      L_6a:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(packageId, packageId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(isSelectedByDefault, isSelectedByDefault)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(stack, stack);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(playStoreOffer, playStoreOffer);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        return 1;
    }

    public final String getName() {
        return name;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final String getPackageId() {
        return packageId;
    }

    public final PromoOfferConfig getPlayStoreOffer() {
        return playStoreOffer;
    }

    public final StackComponent getStack() {
        return stack;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        packageId.hashCode();
        xp5.e(String.hashCode(..), 31, isSelectedByDefault);
        stack.hashCode();
        if (if-nez(playStoreOffer)) goto L_1e;
      L_1e:
        0.hashCode();
      L_22:
        if (if-nez(name)) goto L_2a;
      L_2a:
        0.hashCode();
      L_2e:
        if (if-nez(visible)) goto L_35;
      L_35:
        Object.hashCode();
      L_39:
        overrides.hashCode();
        return Object.hashCode(..);
    }

    public final boolean isSelectedByDefault() {
        return isSelectedByDefault;
    }

    public String toString() {
        new StringBuilder("PackageComponent(packageId=");
        new StringBuilder(..).append(packageId);
        new StringBuilder(..).append(", isSelectedByDefault=");
        new StringBuilder(..).append(isSelectedByDefault);
        new StringBuilder(..).append(", stack=");
        new StringBuilder(..).append(stack);
        new StringBuilder(..).append(", playStoreOffer=");
        new StringBuilder(..).append(playStoreOffer);
        new StringBuilder(..).append(", name=");
        new StringBuilder(..).append(name);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", overrides=");
        db0.q(new StringBuilder(..), overrides, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialCarouselComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialCarouselComponent {
    public static final PartialCarouselComponent$Companion Companion;
    private final CarouselComponent$AutoAdvancePages autoAdvance;
    private final Background background;
    private final ColorScheme backgroundColor;
    private final Border border;
    private final Integer initialPageIndex;
    private final Boolean loop;
    private final Padding margin;
    private final Padding padding;
    private final VerticalAlignment pageAlignment;
    private final CarouselComponent$PageControl pageControl;
    private final Integer pagePeek;
    private final Float pageSpacing;
    private final Shadow shadow;
    private final Shape shape;
    private final Size size;
    private final Boolean visible;

    static <clinit>() {
        new PartialCarouselComponent$Companion(0);
        Companion = new PartialCarouselComponent$Companion(..);
        return;
    }

    public PartialCarouselComponent() {
        new PartialCarouselComponent(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        return;
    }

    public PartialCarouselComponent(int p0, Boolean p1, Integer p2, VerticalAlignment p3, Size p4, Integer p5, Float p6, ColorScheme p7, Background p8, Padding p9, Padding p10, Shape p11, Border p12, Shadow p13, CarouselComponent$PageControl p14, Boolean p15, CarouselComponent$AutoAdvancePages p16, ih5 p17) {
        new Object();
        if (if-nez(v0)) goto L_b;
        visible = 0;
      L_b:
        visible = p1;
      L_d:
        if (if-nez(p1)) goto L_14;
        initialPageIndex = 0;
      L_14:
        initialPageIndex = p2;
      L_16:
        if (if-nez(p1)) goto L_1d;
        pageAlignment = 0;
      L_1d:
        pageAlignment = p3;
      L_1f:
        if (if-nez(p1)) goto L_26;
        size = 0;
      L_26:
        size = p4;
      L_28:
        if (if-nez(p1)) goto L_2f;
        pagePeek = 0;
      L_2f:
        pagePeek = p5;
      L_31:
        if (if-nez(p1)) goto L_38;
        pageSpacing = 0;
      L_38:
        pageSpacing = p6;
      L_3a:
        if (if-nez(p1)) goto L_41;
        backgroundColor = 0;
      L_41:
        backgroundColor = p7;
      L_43:
        if (if-nez(p1)) goto L_4a;
        background = 0;
      L_4a:
        background = p8;
      L_4c:
        if (if-nez(p1)) goto L_53;
        padding = 0;
      L_53:
        padding = p9;
      L_55:
        if (if-nez(p1)) goto L_5c;
        margin = 0;
      L_5c:
        margin = p10;
      L_5e:
        if (if-nez(p1)) goto L_65;
        shape = 0;
      L_65:
        shape = p11;
      L_67:
        if (if-nez(p1)) goto L_6e;
        border = 0;
      L_6e:
        border = p12;
      L_70:
        if (if-nez(p1)) goto L_77;
        shadow = 0;
      L_77:
        shadow = p13;
      L_7b:
        if (if-nez(p13)) goto L_82;
        pageControl = 0;
      L_82:
        pageControl = p14;
      L_86:
        if (if-nez(p14)) goto L_8d;
        loop = 0;
      L_8d:
        loop = p15;
      L_91:
        if (if-nez(p0)) goto L_9a;
        autoAdvance = 0;
        return;
      L_9a:
        autoAdvance = p16;
        return;
    }

    public PartialCarouselComponent(Boolean p0, Integer p1, VerticalAlignment p2, Size p3, Integer p4, Float p5, ColorScheme p6, Background p7, Padding p8, Padding p9, Shape p10, Border p11, Shadow p12, CarouselComponent$PageControl p13, Boolean p14, CarouselComponent$AutoAdvancePages p15) {
        new Object();
        visible = p0;
        initialPageIndex = p1;
        pageAlignment = p2;
        size = p3;
        pagePeek = p4;
        pageSpacing = p5;
        backgroundColor = p6;
        background = p7;
        padding = p8;
        margin = p9;
        shape = p10;
        border = p11;
        shadow = p12;
        pageControl = p13;
        loop = p14;
        autoAdvance = p15;
        return;
    }

    public PartialCarouselComponent(Boolean p0, Integer p1, VerticalAlignment p2, Size p3, Integer p4, Float p5, ColorScheme p6, Background p7, Padding p8, Padding p9, Shape p10, Border p11, Shadow p12, CarouselComponent$PageControl p13, Boolean p14, CarouselComponent$AutoAdvancePages p15, int p16, DefaultConstructorMarker p17) {
        if (if-eqz(v1)) goto L_8;
      L_8:
      L_a:
        if (if-eqz(v3)) goto L_10;
      L_10:
      L_12:
        if (if-eqz(v4)) goto L_18;
      L_18:
      L_1a:
        if (if-eqz(v5)) goto L_20;
      L_20:
      L_22:
        if (if-eqz(v6)) goto L_28;
      L_28:
      L_2a:
        if (if-eqz(v7)) goto L_30;
      L_30:
      L_32:
        if (if-eqz(v8)) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(v9)) goto L_40;
      L_40:
      L_42:
        if (if-eqz(v10)) goto L_48;
      L_48:
      L_4a:
        if (if-eqz(v11)) goto L_50;
      L_50:
      L_52:
        if (if-eqz(v12)) goto L_58;
      L_58:
      L_5a:
        if (if-eqz(v13)) goto L_60;
      L_60:
      L_62:
        if (if-eqz(v14)) goto L_68;
      L_68:
      L_6a:
        if (if-eqz(v15)) goto L_70;
      L_70:
      L_72:
        if (if-eqz(v2)) goto L_78;
      L_78:
      L_7a:
        if (if-eqz(p16)) goto L_a4;
      L_83:
      L_a4:
      L_a7:
        new PartialCarouselComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static void getAutoAdvance$annotations() {
        return;
    }

    public static void getBackgroundColor$annotations() {
        return;
    }

    public static void getInitialPageIndex$annotations() {
        return;
    }

    public static void getPageAlignment$annotations() {
        return;
    }

    public static void getPageControl$annotations() {
        return;
    }

    public static void getPagePeek$annotations() {
        return;
    }

    public static void getPageSpacing$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PartialCarouselComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(visible)) goto L_13;
      L_b:
        p1.A(p2, 0, z30.a, visible);
      L_13:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1a;
      L_1a:
        if (if-eqz(initialPageIndex)) goto L_26;
      L_1e:
        p1.A(p2, 1, cq2.a, initialPageIndex);
      L_26:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2d;
      L_2d:
        if (if-eqz(pageAlignment)) goto L_39;
      L_31:
        p1.A(p2, 2, VerticalAlignmentDeserializer.INSTANCE, pageAlignment);
      L_39:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_40;
      L_40:
        if (if-eqz(size)) goto L_4c;
      L_44:
        p1.A(p2, 3, Size$$serializer.INSTANCE, size);
      L_4c:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_53;
      L_53:
        if (if-eqz(pagePeek)) goto L_5f;
      L_57:
        p1.A(p2, 4, cq2.a, pagePeek);
      L_5f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_66;
      L_66:
        if (if-eqz(pageSpacing)) goto L_72;
      L_6a:
        p1.A(p2, 5, lx1.a, pageSpacing);
      L_72:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_79;
      L_79:
        if (if-eqz(backgroundColor)) goto L_85;
      L_7d:
        p1.A(p2, 6, ColorScheme$$serializer.INSTANCE, backgroundColor);
      L_85:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_8c;
      L_8c:
        if (if-eqz(background)) goto L_98;
      L_90:
        p1.A(p2, 7, BackgroundDeserializer.INSTANCE, background);
      L_98:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_9f;
      L_9f:
        if (if-eqz(padding)) goto L_ac;
      L_a3:
        p1.A(p2, 8, Padding$$serializer.INSTANCE, padding);
      L_ac:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_b3;
      L_b3:
        if (if-eqz(margin)) goto L_c0;
      L_b7:
        p1.A(p2, 9, Padding$$serializer.INSTANCE, margin);
      L_c0:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_c7;
      L_c7:
        if (if-eqz(shape)) goto L_d4;
      L_cb:
        p1.A(p2, 10, ShapeDeserializer.INSTANCE, shape);
      L_d4:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_db;
      L_db:
        if (if-eqz(border)) goto L_e8;
      L_df:
        p1.A(p2, 11, Border$$serializer.INSTANCE, border);
      L_e8:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_ef;
      L_ef:
        if (if-eqz(shadow)) goto L_fc;
      L_f3:
        p1.A(p2, 12, Shadow$$serializer.INSTANCE, shadow);
      L_fc:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_103;
      L_103:
        if (if-eqz(pageControl)) goto L_110;
      L_107:
        p1.A(p2, 13, CarouselComponent$PageControl$$serializer.INSTANCE, pageControl);
      L_110:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_117;
      L_117:
        if (if-eqz(loop)) goto L_124;
      L_11b:
        p1.A(p2, 14, z30.a, loop);
      L_124:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_12b;
      L_12b:
        if (if-eqz(autoAdvance)) goto L_138;
      L_12f:
        p1.A(p2, 15, CarouselComponent$AutoAdvancePages$$serializer.INSTANCE, autoAdvance);
      L_138:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(initialPageIndex, initialPageIndex);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(pageAlignment, pageAlignment)) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(pagePeek, pagePeek);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(pageSpacing, pageSpacing);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(backgroundColor, backgroundColor);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(background, background);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        return 0;
      L_6b:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_76;
        return 0;
      L_76:
        Intrinsics.c(shape, shape);
        if (if-nez(Intrinsics.c(..))) goto L_81;
        return 0;
      L_81:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_8c;
        return 0;
      L_8c:
        Intrinsics.c(shadow, shadow);
        if (if-nez(Intrinsics.c(..))) goto L_97;
        return 0;
      L_97:
        Intrinsics.c(pageControl, pageControl);
        if (if-nez(Intrinsics.c(..))) goto L_a2;
        return 0;
      L_a2:
        Intrinsics.c(loop, loop);
        if (if-nez(Intrinsics.c(..))) goto L_ad;
        return 0;
      L_ad:
        Intrinsics.c(autoAdvance, autoAdvance);
        if (if-nez(Intrinsics.c(..))) goto L_b8;
        return 0;
      L_b8:
        return 1;
    }

    public final CarouselComponent$AutoAdvancePages getAutoAdvance() {
        return autoAdvance;
    }

    public final Background getBackground() {
        return background;
    }

    public final ColorScheme getBackgroundColor() {
        return backgroundColor;
    }

    public final Border getBorder() {
        return border;
    }

    public final Integer getInitialPageIndex() {
        return initialPageIndex;
    }

    public final Boolean getLoop() {
        return loop;
    }

    public final Padding getMargin() {
        return margin;
    }

    public final Padding getPadding() {
        return padding;
    }

    public final VerticalAlignment getPageAlignment() {
        return pageAlignment;
    }

    public final CarouselComponent$PageControl getPageControl() {
        return pageControl;
    }

    public final Integer getPagePeek() {
        return pagePeek;
    }

    public final Float getPageSpacing() {
        return pageSpacing;
    }

    public final Shadow getShadow() {
        return shadow;
    }

    public final Shape getShape() {
        return shape;
    }

    public final Size getSize() {
        return size;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        if (if-nez(visible)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(initialPageIndex)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(pageAlignment)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(size)) goto L_2d;
      L_2d:
        0.hashCode();
      L_31:
        if (if-nez(pagePeek)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(pageSpacing)) goto L_47;
      L_47:
        0.hashCode();
      L_4b:
        if (if-nez(backgroundColor)) goto L_54;
      L_54:
        0.hashCode();
      L_58:
        if (if-nez(background)) goto L_61;
      L_61:
        0.hashCode();
      L_65:
        if (if-nez(padding)) goto L_6e;
      L_6e:
        0.hashCode();
      L_72:
        if (if-nez(margin)) goto L_7b;
      L_7b:
        0.hashCode();
      L_7f:
        if (if-nez(shape)) goto L_88;
      L_88:
        0.hashCode();
      L_8c:
        if (if-nez(border)) goto L_95;
      L_95:
        0.hashCode();
      L_99:
        if (if-nez(shadow)) goto L_a2;
      L_a2:
        0.hashCode();
      L_a6:
        if (if-nez(pageControl)) goto L_af;
      L_af:
        0.hashCode();
      L_b3:
        if (if-nez(loop)) goto L_bc;
      L_bc:
        0.hashCode();
      L_c0:
        if (if-nez(autoAdvance)) goto L_c8;
      L_c8:
        autoAdvance.hashCode();
      L_cc:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PartialCarouselComponent(visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", initialPageIndex=");
        new StringBuilder(..).append(initialPageIndex);
        new StringBuilder(..).append(", pageAlignment=");
        new StringBuilder(..).append(pageAlignment);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", pagePeek=");
        new StringBuilder(..).append(pagePeek);
        new StringBuilder(..).append(", pageSpacing=");
        new StringBuilder(..).append(pageSpacing);
        new StringBuilder(..).append(", backgroundColor=");
        new StringBuilder(..).append(backgroundColor);
        new StringBuilder(..).append(", background=");
        new StringBuilder(..).append(background);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", shape=");
        new StringBuilder(..).append(shape);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", shadow=");
        new StringBuilder(..).append(shadow);
        new StringBuilder(..).append(", pageControl=");
        new StringBuilder(..).append(pageControl);
        new StringBuilder(..).append(", loop=");
        new StringBuilder(..).append(loop);
        new StringBuilder(..).append(", autoAdvance=");
        new StringBuilder(..).append(autoAdvance);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public abstract class PartialComponent {
}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialIconComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialIconComponent {
    public static final PartialIconComponent$Companion Companion;
    private final String baseUrl;
    private final ColorScheme color;
    private final IconComponent$Formats formats;
    private final IconComponent$IconBackground iconBackground;
    private final String iconName;
    private final Padding margin;
    private final Padding padding;
    private final Size size;
    private final Boolean visible;

    static <clinit>() {
        new PartialIconComponent$Companion(0);
        Companion = new PartialIconComponent$Companion(..);
        return;
    }

    public PartialIconComponent() {
        new PartialIconComponent(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public PartialIconComponent(int p0, Boolean p1, String p2, String p3, IconComponent$Formats p4, Size p5, ColorScheme p6, Padding p7, Padding p8, IconComponent$IconBackground p9, ih5 p10) {
        new Object();
        if (if-nez(p10)) goto L_9;
      L_9:
        visible = Boolean.TRUE;
        if (if-nez(Boolean.TRUE)) goto L_13;
        baseUrl = 0;
      L_13:
        baseUrl = p2;
      L_15:
        if (if-nez(Boolean.TRUE)) goto L_1c;
        iconName = 0;
      L_1c:
        iconName = p3;
      L_1e:
        if (if-nez(Boolean.TRUE)) goto L_25;
        formats = 0;
      L_25:
        formats = p4;
      L_27:
        if (if-nez(Boolean.TRUE)) goto L_2e;
        size = 0;
      L_2e:
        size = p5;
      L_30:
        if (if-nez(Boolean.TRUE)) goto L_37;
        color = 0;
      L_37:
        color = p6;
      L_39:
        if (if-nez(Boolean.TRUE)) goto L_40;
        padding = 0;
      L_40:
        padding = p7;
      L_42:
        if (if-nez(Boolean.TRUE)) goto L_49;
        margin = 0;
      L_49:
        margin = p8;
      L_4b:
        if (if-nez(p0)) goto L_52;
        iconBackground = 0;
        return;
      L_52:
        iconBackground = p9;
        return;
    }

    public PartialIconComponent(Boolean p0, String p1, String p2, IconComponent$Formats p3, Size p4, ColorScheme p5, Padding p6, Padding p7, IconComponent$IconBackground p8) {
        new Object();
        visible = p0;
        baseUrl = p1;
        iconName = p2;
        formats = p3;
        size = p4;
        color = p5;
        padding = p6;
        margin = p7;
        iconBackground = p8;
        return;
    }

    public PartialIconComponent(Boolean p0, String p1, String p2, IconComponent$Formats p3, Size p4, ColorScheme p5, Padding p6, Padding p7, IconComponent$IconBackground p8, int p9, DefaultConstructorMarker p10) {
        if (if-eqz(p10)) goto L_6;
      L_6:
        if (if-eqz(p10)) goto L_c;
      L_c:
        if (if-eqz(p10)) goto L_11;
      L_11:
        if (if-eqz(p10)) goto L_16;
      L_16:
        if (if-eqz(p10)) goto L_1b;
      L_1b:
        if (if-eqz(p10)) goto L_20;
      L_20:
        if (if-eqz(p10)) goto L_25;
      L_25:
        if (if-eqz(p10)) goto L_2a;
      L_2a:
        if (if-eqz(p9)) goto L_39;
      L_39:
      L_43:
        new PartialIconComponent(Boolean.TRUE, this, Boolean.TRUE, 0, 0, 0, 0, 0, 0);
        return;
    }

    public static void getBaseUrl$annotations() {
        return;
    }

    public static void getIconBackground$annotations() {
        return;
    }

    public static void getIconName$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PartialIconComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        Intrinsics.c(visible, Boolean.TRUE);
        if (if-nez(Intrinsics.c(..))) goto L_19;
      L_11:
        p1.A(p2, 0, z30.a, visible);
      L_19:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_20;
      L_20:
        if (if-eqz(baseUrl)) goto L_2c;
      L_24:
        p1.A(p2, 1, bw5.a, baseUrl);
      L_2c:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_33;
      L_33:
        if (if-eqz(iconName)) goto L_3f;
      L_37:
        p1.A(p2, 2, bw5.a, iconName);
      L_3f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_46;
      L_46:
        if (if-eqz(formats)) goto L_52;
      L_4a:
        p1.A(p2, 3, IconComponent$Formats$$serializer.INSTANCE, formats);
      L_52:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_59;
      L_59:
        if (if-eqz(size)) goto L_65;
      L_5d:
        p1.A(p2, 4, Size$$serializer.INSTANCE, size);
      L_65:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_6c;
      L_6c:
        if (if-eqz(color)) goto L_78;
      L_70:
        p1.A(p2, 5, ColorScheme$$serializer.INSTANCE, color);
      L_78:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7f;
      L_7f:
        if (if-eqz(padding)) goto L_8b;
      L_83:
        p1.A(p2, 6, Padding$$serializer.INSTANCE, padding);
      L_8b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_92;
      L_92:
        if (if-eqz(margin)) goto L_9e;
      L_96:
        p1.A(p2, 7, Padding$$serializer.INSTANCE, margin);
      L_9e:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_a5;
      L_a5:
        if (if-eqz(iconBackground)) goto L_b2;
      L_a9:
        p1.A(p2, 8, IconComponent$IconBackground$$serializer.INSTANCE, iconBackground);
      L_b2:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(baseUrl, baseUrl);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(iconName, iconName);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(formats, formats);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(color, color);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        Intrinsics.c(iconBackground, iconBackground);
        if (if-nez(Intrinsics.c(..))) goto L_6f;
        return 0;
      L_6f:
        return 1;
    }

    public final String getBaseUrl() {
        return baseUrl;
    }

    public final ColorScheme getColor() {
        return color;
    }

    public final IconComponent$Formats getFormats() {
        return formats;
    }

    public final IconComponent$IconBackground getIconBackground() {
        return iconBackground;
    }

    public final String getIconName() {
        return iconName;
    }

    public final Padding getMargin() {
        return margin;
    }

    public final Padding getPadding() {
        return padding;
    }

    public final Size getSize() {
        return size;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        if (if-nez(visible)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(baseUrl)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(iconName)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(formats)) goto L_2d;
      L_2d:
        0.hashCode();
      L_31:
        if (if-nez(size)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(color)) goto L_47;
      L_47:
        0.hashCode();
      L_4b:
        if (if-nez(padding)) goto L_54;
      L_54:
        0.hashCode();
      L_58:
        if (if-nez(margin)) goto L_61;
      L_61:
        0.hashCode();
      L_65:
        if (if-nez(iconBackground)) goto L_6d;
      L_6d:
        iconBackground.hashCode();
      L_71:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PartialIconComponent(visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", baseUrl=");
        new StringBuilder(..).append(baseUrl);
        new StringBuilder(..).append(", iconName=");
        new StringBuilder(..).append(iconName);
        new StringBuilder(..).append(", formats=");
        new StringBuilder(..).append(formats);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", color=");
        new StringBuilder(..).append(color);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", iconBackground=");
        new StringBuilder(..).append(iconBackground);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialImageComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialImageComponent {
    public static final PartialImageComponent$Companion Companion;
    private final Border border;
    private final ColorScheme colorOverlay;
    private final FitMode fitMode;
    private final Padding margin;
    private final MaskShape maskShape;
    private final String overrideSourceLid;
    private final Padding padding;
    private final Shadow shadow;
    private final Size size;
    private final ThemeImageUrls source;
    private final Boolean visible;

    static <clinit>() {
        new PartialImageComponent$Companion(0);
        Companion = new PartialImageComponent$Companion(..);
        return;
    }

    private PartialImageComponent(int p0, Boolean p1, ThemeImageUrls p2, Size p3, String p4, FitMode p5, MaskShape p6, ColorScheme p7, Padding p8, Padding p9, Border p10, Shadow p11, ih5 p12) {
        new Object();
        if (if-nez(p12)) goto L_9;
      L_9:
        visible = Boolean.TRUE;
        if (if-nez(Boolean.TRUE)) goto L_13;
        source = 0;
      L_13:
        source = p2;
      L_15:
        if (if-nez(Boolean.TRUE)) goto L_1c;
        size = 0;
      L_1c:
        size = p3;
      L_1e:
        if (if-nez(Boolean.TRUE)) goto L_25;
        overrideSourceLid = 0;
      L_25:
        overrideSourceLid = p4;
      L_27:
        if (if-nez(Boolean.TRUE)) goto L_2e;
        fitMode = 0;
      L_2e:
        fitMode = p5;
      L_30:
        if (if-nez(Boolean.TRUE)) goto L_37;
        maskShape = 0;
      L_37:
        maskShape = p6;
      L_39:
        if (if-nez(Boolean.TRUE)) goto L_40;
        colorOverlay = 0;
      L_40:
        colorOverlay = p7;
      L_42:
        if (if-nez(Boolean.TRUE)) goto L_49;
        padding = 0;
      L_49:
        padding = p8;
      L_4b:
        if (if-nez(Boolean.TRUE)) goto L_52;
        margin = 0;
      L_52:
        margin = p9;
      L_54:
        if (if-nez(Boolean.TRUE)) goto L_5b;
        border = 0;
      L_5b:
        border = p10;
      L_5d:
        if (if-nez(p0)) goto L_64;
        shadow = 0;
        return;
      L_64:
        shadow = p11;
        return;
    }

    public PartialImageComponent(int p0, Boolean p1, ThemeImageUrls p2, Size p3, String p4, FitMode p5, MaskShape p6, ColorScheme p7, Padding p8, Padding p9, Border p10, Shadow p11, ih5 p12, DefaultConstructorMarker p13) {
        new PartialImageComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return;
    }

    private PartialImageComponent(Boolean p0, ThemeImageUrls p1, Size p2, String p3, FitMode p4, MaskShape p5, ColorScheme p6, Padding p7, Padding p8, Border p9, Shadow p10) {
        new Object();
        visible = p0;
        source = p1;
        size = p2;
        overrideSourceLid = p3;
        fitMode = p4;
        maskShape = p5;
        colorOverlay = p6;
        padding = p7;
        margin = p8;
        border = p9;
        shadow = p10;
        return;
    }

    public PartialImageComponent(Boolean p0, ThemeImageUrls p1, Size p2, String p3, FitMode p4, MaskShape p5, ColorScheme p6, Padding p7, Padding p8, Border p9, Shadow p10, int p11, DefaultConstructorMarker p12) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_a:
        if (if-eqz(v2)) goto L_11;
      L_11:
      L_12:
        if (if-eqz(v4)) goto L_18;
      L_18:
      L_19:
        if (if-eqz(v5)) goto L_1f;
      L_1f:
      L_21:
        if (if-eqz(v6)) goto L_27;
      L_27:
      L_29:
        if (if-eqz(v7)) goto L_2f;
      L_2f:
      L_31:
        if (if-eqz(v8)) goto L_37;
      L_37:
      L_39:
        if (if-eqz(v9)) goto L_3f;
      L_3f:
      L_41:
        if (if-eqz(v10)) goto L_47;
      L_47:
      L_49:
        if (if-eqz(v11)) goto L_4f;
      L_4f:
      L_51:
        if (if-eqz(p11)) goto L_56;
      L_56:
      L_58:
        new PartialImageComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, 0);
        return;
    }

    public PartialImageComponent(Boolean p0, ThemeImageUrls p1, Size p2, String p3, FitMode p4, MaskShape p5, ColorScheme p6, Padding p7, Padding p8, Border p9, Shadow p10, DefaultConstructorMarker p11) {
        new PartialImageComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static void getColorOverlay$annotations() {
        return;
    }

    public static void getFitMode$annotations() {
        return;
    }

    public static void getMaskShape$annotations() {
        return;
    }

    public static void getOverrideSourceLid-sa7TU9Q$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PartialImageComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        Intrinsics.c(visible, Boolean.TRUE);
        if (if-nez(Intrinsics.c(..))) goto L_19;
      L_11:
        p1.A(p2, 0, z30.a, visible);
      L_19:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_20;
      L_20:
        if (if-eqz(source)) goto L_2c;
      L_24:
        p1.A(p2, 1, ThemeImageUrls$$serializer.INSTANCE, source);
      L_2c:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_33;
      L_33:
        if (if-eqz(size)) goto L_3f;
      L_37:
        p1.A(p2, 2, Size$$serializer.INSTANCE, size);
      L_3f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_46;
      L_46:
        if (if-eqz(overrideSourceLid)) goto L_5a;
      L_4a:
        if (if-eqz(overrideSourceLid)) goto L_55;
        LocalizationKey.box-impl(overrideSourceLid);
      L_55:
      L_56:
        p1.A(p2, 3, LocalizationKey$$serializer.INSTANCE, 0);
      L_5a:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_61;
      L_61:
        if (if-eqz(fitMode)) goto L_6d;
      L_65:
        p1.A(p2, 4, FitModeDeserializer.INSTANCE, fitMode);
      L_6d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_74;
      L_74:
        if (if-eqz(maskShape)) goto L_80;
      L_78:
        p1.A(p2, 5, MaskShapeDeserializer.INSTANCE, maskShape);
      L_80:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_87;
      L_87:
        if (if-eqz(colorOverlay)) goto L_93;
      L_8b:
        p1.A(p2, 6, ColorScheme$$serializer.INSTANCE, colorOverlay);
      L_93:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_9a;
      L_9a:
        if (if-eqz(padding)) goto L_a6;
      L_9e:
        p1.A(p2, 7, Padding$$serializer.INSTANCE, padding);
      L_a6:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_ad;
      L_ad:
        if (if-eqz(margin)) goto L_ba;
      L_b1:
        p1.A(p2, 8, Padding$$serializer.INSTANCE, margin);
      L_ba:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_c1;
      L_c1:
        if (if-eqz(border)) goto L_ce;
      L_c5:
        p1.A(p2, 9, Border$$serializer.INSTANCE, border);
      L_ce:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_d5;
      L_d5:
        if (if-eqz(shadow)) goto L_e2;
      L_d9:
        p1.A(p2, 10, Shadow$$serializer.INSTANCE, shadow);
      L_e2:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(source, source);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        if (if-nez(overrideSourceLid)) goto L_39;
        if (if-nez(overrideSourceLid)) goto L_37;
      L_37:
      L_39:
        if (if-nez(overrideSourceLid)) goto L_3c;
      L_3c:
        LocalizationKey.equals-impl0(0, overrideSourceLid);
      L_40:
        if (if-nez(LocalizationKey.equals-impl0(..))) goto L_43;
        return 0;
      L_43:
        if (if-eq(fitMode, fitMode)) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(maskShape, maskShape);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(colorOverlay, colorOverlay);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        return 0;
      L_6b:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_76;
        return 0;
      L_76:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_81;
        return 0;
      L_81:
        Intrinsics.c(shadow, shadow);
        if (if-nez(Intrinsics.c(..))) goto L_8c;
        return 0;
      L_8c:
        return 1;
    }

    public final Border getBorder() {
        return border;
    }

    public final ColorScheme getColorOverlay() {
        return colorOverlay;
    }

    public final FitMode getFitMode() {
        return fitMode;
    }

    public final Padding getMargin() {
        return margin;
    }

    public final MaskShape getMaskShape() {
        return maskShape;
    }

    public final String getOverrideSourceLid-sa7TU9Q() {
        return overrideSourceLid;
    }

    public final Padding getPadding() {
        return padding;
    }

    public final Shadow getShadow() {
        return shadow;
    }

    public final Size getSize() {
        return size;
    }

    public final ThemeImageUrls getSource() {
        return source;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        if (if-nez(visible)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(source)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(size)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(overrideSourceLid)) goto L_2d;
      L_2d:
        LocalizationKey.hashCode-impl(0);
      L_31:
        if (if-nez(fitMode)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(maskShape)) goto L_47;
      L_47:
        0.hashCode();
      L_4b:
        if (if-nez(colorOverlay)) goto L_54;
      L_54:
        0.hashCode();
      L_58:
        if (if-nez(padding)) goto L_61;
      L_61:
        0.hashCode();
      L_65:
        if (if-nez(margin)) goto L_6e;
      L_6e:
        0.hashCode();
      L_72:
        if (if-nez(border)) goto L_7b;
      L_7b:
        0.hashCode();
      L_7f:
        if (if-nez(shadow)) goto L_87;
      L_87:
        shadow.hashCode();
      L_8b:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PartialImageComponent(visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", source=");
        new StringBuilder(..).append(source);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", overrideSourceLid=");
        if (if-nez(overrideSourceLid)) goto L_2c;
      L_2c:
        LocalizationKey.toString-impl("null");
      L_30:
        new StringBuilder(..).append(LocalizationKey.toString-impl(..));
        new StringBuilder(..).append(", fitMode=");
        new StringBuilder(..).append(fitMode);
        new StringBuilder(..).append(", maskShape=");
        new StringBuilder(..).append(maskShape);
        new StringBuilder(..).append(", colorOverlay=");
        new StringBuilder(..).append(colorOverlay);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", shadow=");
        new StringBuilder(..).append(shadow);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialPackageComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialPackageComponent {
    public static final PartialPackageComponent$Companion Companion;
    private final Boolean visible;

    static <clinit>() {
        new PartialPackageComponent$Companion(0);
        Companion = new PartialPackageComponent$Companion(..);
        return;
    }

    public PartialPackageComponent() {
        new PartialPackageComponent(0, 1, 0);
        return;
    }

    public PartialPackageComponent(int p0, Boolean p1, ih5 p2) {
        new Object();
        if (if-nez(p0)) goto L_b;
        visible = 0;
        return;
      L_b:
        visible = p1;
        return;
    }

    public PartialPackageComponent(Boolean p0) {
        new Object();
        visible = p0;
        return;
    }

    public PartialPackageComponent(Boolean p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_5;
      L_5:
        new PartialPackageComponent(0);
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PartialPackageComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(visible)) goto L_13;
      L_b:
        p1.A(p2, 0, z30.a, visible);
      L_13:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        if (if-nez(visible)) goto L_6;
        return 0;
      L_6:
        0.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PartialPackageComponent(visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialStackComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialStackComponent {
    private static final KSerializer[] $childSerializers;
    public static final PartialStackComponent$Companion Companion;
    private final Background background;
    private final ColorScheme backgroundColor;
    private final Badge badge;
    private final Border border;
    private final Dimension dimension;
    private final Padding margin;
    private final String name;
    private final StackComponent$Overflow overflow;
    private final Padding padding;
    private final Shadow shadow;
    private final Shape shape;
    private final Size size;
    private final Float spacing;
    private final Boolean visible;

    static <clinit>() {
        new PartialStackComponent$Companion(0);
        Companion = new PartialStackComponent$Companion(..);
        f35.a.getOrCreateKotlinClass(Dimension.class);
        f35.a.getOrCreateKotlinClass(Dimension$Horizontal.class);
        f35.a.getOrCreateKotlinClass(Dimension$Vertical.class);
        f35.a.getOrCreateKotlinClass(Dimension$ZLayer.class);
        new ke5("com.revenuecat.purchases.paywalls.components.properties.Dimension", g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), v7);
        $childSerializers = 14;
        return;
    }

    public PartialStackComponent() {
        new PartialStackComponent(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383);
        return;
    }

    public PartialStackComponent(int p0, Boolean p1, Dimension p2, Size p3, Float p4, ColorScheme p5, Background p6, Padding p7, Padding p8, Shape p9, Border p10, Shadow p11, Badge p12, StackComponent$Overflow p13, String p14, ih5 p15) {
        new Object();
        if (if-nez(v0)) goto L_9;
      L_9:
        visible = Boolean.TRUE;
        if (if-nez(Boolean.TRUE)) goto L_13;
        dimension = 0;
      L_13:
        dimension = p2;
      L_15:
        if (if-nez(Boolean.TRUE)) goto L_1c;
        size = 0;
      L_1c:
        size = p3;
      L_1e:
        if (if-nez(Boolean.TRUE)) goto L_25;
        spacing = 0;
      L_25:
        spacing = p4;
      L_27:
        if (if-nez(Boolean.TRUE)) goto L_2e;
        backgroundColor = 0;
      L_2e:
        backgroundColor = p5;
      L_30:
        if (if-nez(Boolean.TRUE)) goto L_37;
        background = 0;
      L_37:
        background = p6;
      L_39:
        if (if-nez(Boolean.TRUE)) goto L_40;
        padding = 0;
      L_40:
        padding = p7;
      L_42:
        if (if-nez(Boolean.TRUE)) goto L_49;
        margin = 0;
      L_49:
        margin = p8;
      L_4b:
        if (if-nez(Boolean.TRUE)) goto L_52;
        shape = 0;
      L_52:
        shape = p9;
      L_54:
        if (if-nez(Boolean.TRUE)) goto L_5b;
        border = 0;
      L_5b:
        border = p10;
      L_5d:
        if (if-nez(Boolean.TRUE)) goto L_64;
        shadow = 0;
      L_64:
        shadow = p11;
      L_66:
        if (if-nez(Boolean.TRUE)) goto L_6d;
        badge = 0;
      L_6d:
        badge = p12;
      L_6f:
        if (if-nez(Boolean.TRUE)) goto L_76;
        overflow = 0;
      L_76:
        overflow = p13;
      L_78:
        if (if-nez(p0)) goto L_7f;
        name = 0;
        return;
      L_7f:
        name = p14;
        return;
    }

    public PartialStackComponent(Boolean p0, Dimension p1, Size p2, Float p3, ColorScheme p4, Background p5, Padding p6, Padding p7, Shape p8, Border p9, Shadow p10, Badge p11, StackComponent$Overflow p12, String p13) {
        new Object();
        visible = p0;
        dimension = p1;
        size = p2;
        spacing = p3;
        backgroundColor = p4;
        background = p5;
        padding = p6;
        margin = p7;
        shape = p8;
        border = p9;
        shadow = p10;
        badge = p11;
        overflow = p12;
        name = p13;
        return;
    }

    public PartialStackComponent(Boolean p0, Dimension p1, Size p2, Float p3, ColorScheme p4, Background p5, Padding p6, Padding p7, Shape p8, Border p9, Shadow p10, Badge p11, StackComponent$Overflow p12, String p13, int p14, DefaultConstructorMarker p15) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(v2)) goto L_12;
      L_12:
      L_14:
        if (if-eqz(v4)) goto L_1a;
      L_1a:
      L_1c:
        if (if-eqz(v5)) goto L_22;
      L_22:
      L_24:
        if (if-eqz(v6)) goto L_2a;
      L_2a:
      L_2c:
        if (if-eqz(v7)) goto L_32;
      L_32:
      L_34:
        if (if-eqz(v8)) goto L_3a;
      L_3a:
      L_3c:
        if (if-eqz(v9)) goto L_42;
      L_42:
      L_44:
        if (if-eqz(v10)) goto L_4a;
      L_4a:
      L_4c:
        if (if-eqz(v11)) goto L_52;
      L_52:
      L_54:
        if (if-eqz(v12)) goto L_5a;
      L_5a:
      L_5c:
        if (if-eqz(v13)) goto L_62;
      L_62:
      L_64:
        if (if-eqz(v14)) goto L_6a;
      L_6a:
      L_6c:
        if (if-eqz(p14)) goto L_8f;
      L_72:
      L_8f:
      L_92:
        new PartialStackComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p12);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return PartialStackComponent.$childSerializers;
    }

    public static void getBackgroundColor$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PartialStackComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_9;
      L_9:
        Intrinsics.c(visible, Boolean.TRUE);
        if (if-nez(Intrinsics.c(..))) goto L_1b;
      L_13:
        p1.A(p2, 0, z30.a, visible);
      L_1b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_22;
      L_22:
        if (if-eqz(dimension)) goto L_30;
      L_26:
        p1.A(p2, 1, PartialStackComponent.$childSerializers, dimension);
      L_30:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_37;
      L_37:
        if (if-eqz(size)) goto L_43;
      L_3b:
        p1.A(p2, 2, Size$$serializer.INSTANCE, size);
      L_43:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_4a;
      L_4a:
        if (if-eqz(spacing)) goto L_56;
      L_4e:
        p1.A(p2, 3, lx1.a, spacing);
      L_56:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_5d;
      L_5d:
        if (if-eqz(backgroundColor)) goto L_69;
      L_61:
        p1.A(p2, 4, ColorScheme$$serializer.INSTANCE, backgroundColor);
      L_69:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_70;
      L_70:
        if (if-eqz(background)) goto L_7c;
      L_74:
        p1.A(p2, 5, BackgroundDeserializer.INSTANCE, background);
      L_7c:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_83;
      L_83:
        if (if-eqz(padding)) goto L_8f;
      L_87:
        p1.A(p2, 6, Padding$$serializer.INSTANCE, padding);
      L_8f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_96;
      L_96:
        if (if-eqz(margin)) goto L_a2;
      L_9a:
        p1.A(p2, 7, Padding$$serializer.INSTANCE, margin);
      L_a2:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_a9;
      L_a9:
        if (if-eqz(shape)) goto L_b6;
      L_ad:
        p1.A(p2, 8, ShapeDeserializer.INSTANCE, shape);
      L_b6:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_bd;
      L_bd:
        if (if-eqz(border)) goto L_ca;
      L_c1:
        p1.A(p2, 9, Border$$serializer.INSTANCE, border);
      L_ca:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_d1;
      L_d1:
        if (if-eqz(shadow)) goto L_de;
      L_d5:
        p1.A(p2, 10, Shadow$$serializer.INSTANCE, shadow);
      L_de:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_e5;
      L_e5:
        if (if-eqz(badge)) goto L_f2;
      L_e9:
        p1.A(p2, 11, Badge$$serializer.INSTANCE, badge);
      L_f2:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f9;
      L_f9:
        if (if-eqz(overflow)) goto L_106;
      L_fd:
        p1.A(p2, 12, StackOverflowDeserializer.INSTANCE, overflow);
      L_106:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_10d;
      L_10d:
        if (if-eqz(name)) goto L_11a;
      L_111:
        p1.A(p2, 13, bw5.a, name);
      L_11a:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(dimension, dimension);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(spacing, spacing);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(backgroundColor, backgroundColor);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(background, background);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        Intrinsics.c(shape, shape);
        if (if-nez(Intrinsics.c(..))) goto L_6f;
        return 0;
      L_6f:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_7a;
        return 0;
      L_7a:
        Intrinsics.c(shadow, shadow);
        if (if-nez(Intrinsics.c(..))) goto L_85;
        return 0;
      L_85:
        Intrinsics.c(badge, badge);
        if (if-nez(Intrinsics.c(..))) goto L_90;
        return 0;
      L_90:
        if (if-eq(overflow, overflow)) goto L_97;
        return 0;
      L_97:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_a2;
        return 0;
      L_a2:
        return 1;
    }

    public final Background getBackground() {
        return background;
    }

    public final ColorScheme getBackgroundColor() {
        return backgroundColor;
    }

    public final Badge getBadge() {
        return badge;
    }

    public final Border getBorder() {
        return border;
    }

    public final Dimension getDimension() {
        return dimension;
    }

    public final Padding getMargin() {
        return margin;
    }

    public final String getName() {
        return name;
    }

    public final StackComponent$Overflow getOverflow() {
        return overflow;
    }

    public final Padding getPadding() {
        return padding;
    }

    public final Shadow getShadow() {
        return shadow;
    }

    public final Shape getShape() {
        return shape;
    }

    public final Size getSize() {
        return size;
    }

    public final Float getSpacing() {
        return spacing;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        if (if-nez(visible)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(dimension)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(size)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(spacing)) goto L_2d;
      L_2d:
        0.hashCode();
      L_31:
        if (if-nez(backgroundColor)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(background)) goto L_47;
      L_47:
        0.hashCode();
      L_4b:
        if (if-nez(padding)) goto L_54;
      L_54:
        0.hashCode();
      L_58:
        if (if-nez(margin)) goto L_61;
      L_61:
        0.hashCode();
      L_65:
        if (if-nez(shape)) goto L_6e;
      L_6e:
        0.hashCode();
      L_72:
        if (if-nez(border)) goto L_7b;
      L_7b:
        0.hashCode();
      L_7f:
        if (if-nez(shadow)) goto L_88;
      L_88:
        0.hashCode();
      L_8c:
        if (if-nez(badge)) goto L_95;
      L_95:
        0.hashCode();
      L_99:
        if (if-nez(overflow)) goto L_a2;
      L_a2:
        0.hashCode();
      L_a6:
        if (if-nez(name)) goto L_ae;
      L_ae:
        name.hashCode();
      L_b2:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PartialStackComponent(visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", dimension=");
        new StringBuilder(..).append(dimension);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", spacing=");
        new StringBuilder(..).append(spacing);
        new StringBuilder(..).append(", backgroundColor=");
        new StringBuilder(..).append(backgroundColor);
        new StringBuilder(..).append(", background=");
        new StringBuilder(..).append(background);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", shape=");
        new StringBuilder(..).append(shape);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", shadow=");
        new StringBuilder(..).append(shadow);
        new StringBuilder(..).append(", badge=");
        new StringBuilder(..).append(badge);
        new StringBuilder(..).append(", overflow=");
        new StringBuilder(..).append(overflow);
        new StringBuilder(..).append(", name=");
        sx2.r(new StringBuilder(..), name, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialTabsComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialTabsComponent {
    public static final PartialTabsComponent$Companion Companion;
    private final Background background;
    private final ColorScheme backgroundColor;
    private final Border border;
    private final Padding margin;
    private final Padding padding;
    private final Shadow shadow;
    private final Shape shape;
    private final Size size;
    private final Boolean visible;

    static <clinit>() {
        new PartialTabsComponent$Companion(0);
        Companion = new PartialTabsComponent$Companion(..);
        return;
    }

    public PartialTabsComponent() {
        new PartialTabsComponent(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public PartialTabsComponent(int p0, Boolean p1, Size p2, Padding p3, Padding p4, ColorScheme p5, Background p6, Shape p7, Border p8, Shadow p9, ih5 p10) {
        new Object();
        if (if-nez(p10)) goto L_9;
      L_9:
        visible = Boolean.TRUE;
        if (if-nez(Boolean.TRUE)) goto L_13;
        size = 0;
      L_13:
        size = p2;
      L_15:
        if (if-nez(Boolean.TRUE)) goto L_1c;
        padding = 0;
      L_1c:
        padding = p3;
      L_1e:
        if (if-nez(Boolean.TRUE)) goto L_25;
        margin = 0;
      L_25:
        margin = p4;
      L_27:
        if (if-nez(Boolean.TRUE)) goto L_2e;
        backgroundColor = 0;
      L_2e:
        backgroundColor = p5;
      L_30:
        if (if-nez(Boolean.TRUE)) goto L_37;
        background = 0;
      L_37:
        background = p6;
      L_39:
        if (if-nez(Boolean.TRUE)) goto L_40;
        shape = 0;
      L_40:
        shape = p7;
      L_42:
        if (if-nez(Boolean.TRUE)) goto L_49;
        border = 0;
      L_49:
        border = p8;
      L_4b:
        if (if-nez(p0)) goto L_52;
        shadow = 0;
        return;
      L_52:
        shadow = p9;
        return;
    }

    public PartialTabsComponent(Boolean p0, Size p1, Padding p2, Padding p3, ColorScheme p4, Background p5, Shape p6, Border p7, Shadow p8) {
        new Object();
        visible = p0;
        size = p1;
        padding = p2;
        margin = p3;
        backgroundColor = p4;
        background = p5;
        shape = p6;
        border = p7;
        shadow = p8;
        return;
    }

    public PartialTabsComponent(Boolean p0, Size p1, Padding p2, Padding p3, ColorScheme p4, Background p5, Shape p6, Border p7, Shadow p8, int p9, DefaultConstructorMarker p10) {
        if (if-eqz(p10)) goto L_6;
      L_6:
        if (if-eqz(p10)) goto L_c;
      L_c:
        if (if-eqz(p10)) goto L_11;
      L_11:
        if (if-eqz(p10)) goto L_16;
      L_16:
        if (if-eqz(p10)) goto L_1b;
      L_1b:
        if (if-eqz(p10)) goto L_20;
      L_20:
        if (if-eqz(p10)) goto L_25;
      L_25:
        if (if-eqz(p10)) goto L_2a;
      L_2a:
        if (if-eqz(p9)) goto L_39;
      L_39:
      L_43:
        new PartialTabsComponent(Boolean.TRUE, this, Boolean.TRUE, 0, 0, 0, 0, 0, 0);
        return;
    }

    public static void getBackgroundColor$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PartialTabsComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        Intrinsics.c(visible, Boolean.TRUE);
        if (if-nez(Intrinsics.c(..))) goto L_19;
      L_11:
        p1.A(p2, 0, z30.a, visible);
      L_19:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_20;
      L_20:
        if (if-eqz(size)) goto L_2c;
      L_24:
        p1.A(p2, 1, Size$$serializer.INSTANCE, size);
      L_2c:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_33;
      L_33:
        if (if-eqz(padding)) goto L_3f;
      L_37:
        p1.A(p2, 2, Padding$$serializer.INSTANCE, padding);
      L_3f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_46;
      L_46:
        if (if-eqz(margin)) goto L_52;
      L_4a:
        p1.A(p2, 3, Padding$$serializer.INSTANCE, margin);
      L_52:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_59;
      L_59:
        if (if-eqz(backgroundColor)) goto L_65;
      L_5d:
        p1.A(p2, 4, ColorScheme$$serializer.INSTANCE, backgroundColor);
      L_65:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_6c;
      L_6c:
        if (if-eqz(background)) goto L_78;
      L_70:
        p1.A(p2, 5, BackgroundDeserializer.INSTANCE, background);
      L_78:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7f;
      L_7f:
        if (if-eqz(shape)) goto L_8b;
      L_83:
        p1.A(p2, 6, ShapeDeserializer.INSTANCE, shape);
      L_8b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_92;
      L_92:
        if (if-eqz(border)) goto L_9e;
      L_96:
        p1.A(p2, 7, Border$$serializer.INSTANCE, border);
      L_9e:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_a5;
      L_a5:
        if (if-eqz(shadow)) goto L_b2;
      L_a9:
        p1.A(p2, 8, Shadow$$serializer.INSTANCE, shadow);
      L_b2:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(backgroundColor, backgroundColor);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(background, background);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(shape, shape);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        Intrinsics.c(shadow, shadow);
        if (if-nez(Intrinsics.c(..))) goto L_6f;
        return 0;
      L_6f:
        return 1;
    }

    public final Background getBackground() {
        return background;
    }

    public final ColorScheme getBackgroundColor() {
        return backgroundColor;
    }

    public final Border getBorder() {
        return border;
    }

    public final Padding getMargin() {
        return margin;
    }

    public final Padding getPadding() {
        return padding;
    }

    public final Shadow getShadow() {
        return shadow;
    }

    public final Shape getShape() {
        return shape;
    }

    public final Size getSize() {
        return size;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        if (if-nez(visible)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(size)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(padding)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(margin)) goto L_2d;
      L_2d:
        0.hashCode();
      L_31:
        if (if-nez(backgroundColor)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(background)) goto L_47;
      L_47:
        0.hashCode();
      L_4b:
        if (if-nez(shape)) goto L_54;
      L_54:
        0.hashCode();
      L_58:
        if (if-nez(border)) goto L_61;
      L_61:
        0.hashCode();
      L_65:
        if (if-nez(shadow)) goto L_6d;
      L_6d:
        shadow.hashCode();
      L_71:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PartialTabsComponent(visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", backgroundColor=");
        new StringBuilder(..).append(backgroundColor);
        new StringBuilder(..).append(", background=");
        new StringBuilder(..).append(background);
        new StringBuilder(..).append(", shape=");
        new StringBuilder(..).append(shape);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", shadow=");
        new StringBuilder(..).append(shadow);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialTextComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialTextComponent {
    public static final PartialTextComponent$Companion Companion;
    private final ColorScheme backgroundColor;
    private final ColorScheme color;
    private final String fontName;
    private final Integer fontSize;
    private final FontWeight fontWeight;
    private final Integer fontWeightInt;
    private final HorizontalAlignment horizontalAlignment;
    private final Padding margin;
    private final Padding padding;
    private final Size size;
    private final String text;
    private final Boolean visible;

    static <clinit>() {
        new PartialTextComponent$Companion(0);
        Companion = new PartialTextComponent$Companion(..);
        return;
    }

    private PartialTextComponent(int p0, Boolean p1, String p2, ColorScheme p3, ColorScheme p4, String p5, FontWeight p6, Integer p7, Integer p8, HorizontalAlignment p9, Size p10, Padding p11, Padding p12, ih5 p13) {
        new Object();
        if (if-nez(p13)) goto L_9;
      L_9:
        visible = Boolean.TRUE;
        if (if-nez(Boolean.TRUE)) goto L_13;
        text = 0;
      L_13:
        text = p2;
      L_15:
        if (if-nez(Boolean.TRUE)) goto L_1c;
        color = 0;
      L_1c:
        color = p3;
      L_1e:
        if (if-nez(Boolean.TRUE)) goto L_25;
        backgroundColor = 0;
      L_25:
        backgroundColor = p4;
      L_27:
        if (if-nez(Boolean.TRUE)) goto L_2e;
        fontName = 0;
      L_2e:
        fontName = p5;
      L_30:
        if (if-nez(Boolean.TRUE)) goto L_37;
        fontWeight = 0;
      L_37:
        fontWeight = p6;
      L_39:
        if (if-nez(Boolean.TRUE)) goto L_40;
        fontWeightInt = 0;
      L_40:
        fontWeightInt = p7;
      L_42:
        if (if-nez(Boolean.TRUE)) goto L_49;
        fontSize = 0;
      L_49:
        fontSize = p8;
      L_4b:
        if (if-nez(Boolean.TRUE)) goto L_52;
        horizontalAlignment = 0;
      L_52:
        horizontalAlignment = p9;
      L_54:
        if (if-nez(Boolean.TRUE)) goto L_5b;
        size = 0;
      L_5b:
        size = p10;
      L_5d:
        if (if-nez(Boolean.TRUE)) goto L_64;
        padding = 0;
      L_64:
        padding = p11;
      L_66:
        if (if-nez(p0)) goto L_6d;
        margin = 0;
        return;
      L_6d:
        margin = p12;
        return;
    }

    public PartialTextComponent(int p0, Boolean p1, String p2, ColorScheme p3, ColorScheme p4, String p5, FontWeight p6, Integer p7, Integer p8, HorizontalAlignment p9, Size p10, Padding p11, Padding p12, ih5 p13, DefaultConstructorMarker p14) {
        new PartialTextComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    private PartialTextComponent(Boolean p0, String p1, ColorScheme p2, ColorScheme p3, String p4, FontWeight p5, Integer p6, Integer p7, HorizontalAlignment p8, Size p9, Padding p10, Padding p11) {
        new Object();
        visible = p0;
        text = p1;
        color = p2;
        backgroundColor = p3;
        fontName = p4;
        fontWeight = p5;
        fontWeightInt = p6;
        fontSize = p7;
        horizontalAlignment = p8;
        size = p9;
        padding = p10;
        margin = p11;
        return;
    }

    public PartialTextComponent(Boolean p0, String p1, ColorScheme p2, ColorScheme p3, String p4, FontWeight p5, Integer p6, Integer p7, HorizontalAlignment p8, Size p9, Padding p10, Padding p11, int p12, DefaultConstructorMarker p13) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_a:
        if (if-eqz(v2)) goto L_11;
      L_11:
      L_12:
        if (if-eqz(v4)) goto L_18;
      L_18:
      L_1a:
        if (if-eqz(v5)) goto L_20;
      L_20:
      L_22:
        if (if-eqz(v6)) goto L_28;
      L_28:
      L_2a:
        if (if-eqz(v7)) goto L_30;
      L_30:
      L_32:
        if (if-eqz(v8)) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(v9)) goto L_40;
      L_40:
      L_42:
        if (if-eqz(v10)) goto L_48;
      L_48:
      L_4a:
        if (if-eqz(v11)) goto L_50;
      L_50:
      L_52:
        if (if-eqz(v12)) goto L_58;
      L_58:
      L_5a:
        if (if-eqz(p12)) goto L_5f;
      L_5f:
      L_61:
        new PartialTextComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, 0);
        return;
    }

    public PartialTextComponent(Boolean p0, String p1, ColorScheme p2, ColorScheme p3, String p4, FontWeight p5, Integer p6, Integer p7, HorizontalAlignment p8, Size p9, Padding p10, Padding p11, DefaultConstructorMarker p12) {
        new PartialTextComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public static void getBackgroundColor$annotations() {
        return;
    }

    public static void getFontName-ARcRonI$annotations() {
        return;
    }

    public static void getFontSize$annotations() {
        return;
    }

    public static void getFontWeight$annotations() {
        return;
    }

    public static void getFontWeightInt$annotations() {
        return;
    }

    public static void getHorizontalAlignment$annotations() {
        return;
    }

    public static void getText-sa7TU9Q$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PartialTextComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        Intrinsics.c(visible, Boolean.TRUE);
        if (if-nez(Intrinsics.c(..))) goto L_19;
      L_11:
        p1.A(p2, 0, z30.a, visible);
      L_19:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_21;
      L_21:
        if (if-eqz(text)) goto L_35;
      L_25:
        if (if-eqz(text)) goto L_30;
        LocalizationKey.box-impl(text);
      L_30:
      L_31:
        p1.A(p2, 1, LocalizationKey$$serializer.INSTANCE, 0);
      L_35:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_3c;
      L_3c:
        if (if-eqz(color)) goto L_48;
      L_40:
        p1.A(p2, 2, ColorScheme$$serializer.INSTANCE, color);
      L_48:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_4f;
      L_4f:
        if (if-eqz(backgroundColor)) goto L_5b;
      L_53:
        p1.A(p2, 3, ColorScheme$$serializer.INSTANCE, backgroundColor);
      L_5b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_62;
      L_62:
        if (if-eqz(fontName)) goto L_74;
      L_66:
        if (if-eqz(fontName)) goto L_70;
        FontAlias.box-impl(fontName);
      L_70:
        p1.A(p2, 4, FontAlias$$serializer.INSTANCE, FontAlias.box-impl(..));
      L_74:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7b;
      L_7b:
        if (if-eqz(fontWeight)) goto L_87;
      L_7f:
        p1.A(p2, 5, FontWeightDeserializer.INSTANCE, fontWeight);
      L_87:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_8e;
      L_8e:
        if (if-eqz(fontWeightInt)) goto L_9a;
      L_92:
        p1.A(p2, 6, cq2.a, fontWeightInt);
      L_9a:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_a1;
      L_a1:
        if (if-eqz(fontSize)) goto L_ad;
      L_a5:
        p1.A(p2, 7, FontSizeSerializer.INSTANCE, fontSize);
      L_ad:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_b4;
      L_b4:
        if (if-eqz(horizontalAlignment)) goto L_c1;
      L_b8:
        p1.A(p2, 8, HorizontalAlignmentDeserializer.INSTANCE, horizontalAlignment);
      L_c1:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_c8;
      L_c8:
        if (if-eqz(size)) goto L_d5;
      L_cc:
        p1.A(p2, 9, Size$$serializer.INSTANCE, size);
      L_d5:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_dc;
      L_dc:
        if (if-eqz(padding)) goto L_e9;
      L_e0:
        p1.A(p2, 10, Padding$$serializer.INSTANCE, padding);
      L_e9:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f0;
      L_f0:
        if (if-eqz(margin)) goto L_fd;
      L_f4:
        p1.A(p2, 11, Padding$$serializer.INSTANCE, margin);
      L_fd:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-nez(text)) goto L_23;
        if (if-nez(text)) goto L_21;
      L_21:
      L_23:
        if (if-nez(text)) goto L_26;
      L_26:
        LocalizationKey.equals-impl0(0, text);
      L_2a:
        if (if-nez(LocalizationKey.equals-impl0(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(color, color);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(backgroundColor, backgroundColor);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        if (if-nez(fontName)) goto L_4f;
        if (if-nez(fontName)) goto L_4d;
      L_4d:
      L_4f:
        if (if-nez(fontName)) goto L_52;
      L_52:
        FontAlias.equals-impl0(0, fontName);
      L_56:
        if (if-nez(FontAlias.equals-impl0(..))) goto L_59;
        return 0;
      L_59:
        if (if-eq(fontWeight, fontWeight)) goto L_60;
        return 0;
      L_60:
        Intrinsics.c(fontWeightInt, fontWeightInt);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        return 0;
      L_6b:
        Intrinsics.c(fontSize, fontSize);
        if (if-nez(Intrinsics.c(..))) goto L_76;
        return 0;
      L_76:
        if (if-eq(horizontalAlignment, horizontalAlignment)) goto L_7d;
        return 0;
      L_7d:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_88;
        return 0;
      L_88:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_93;
        return 0;
      L_93:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_9e;
        return 0;
      L_9e:
        return 1;
    }

    public final ColorScheme getBackgroundColor() {
        return backgroundColor;
    }

    public final ColorScheme getColor() {
        return color;
    }

    public final String getFontName-ARcRonI() {
        return fontName;
    }

    public final Integer getFontSize() {
        return fontSize;
    }

    public final FontWeight getFontWeight() {
        return fontWeight;
    }

    public final Integer getFontWeightInt() {
        return fontWeightInt;
    }

    public final HorizontalAlignment getHorizontalAlignment() {
        return horizontalAlignment;
    }

    public final Padding getMargin() {
        return margin;
    }

    public final Padding getPadding() {
        return padding;
    }

    public final Size getSize() {
        return size;
    }

    public final String getText-sa7TU9Q() {
        return text;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        if (if-nez(visible)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(text)) goto L_13;
      L_13:
        LocalizationKey.hashCode-impl(0);
      L_17:
        if (if-nez(color)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(backgroundColor)) goto L_2d;
      L_2d:
        0.hashCode();
      L_31:
        if (if-nez(fontName)) goto L_3a;
      L_3a:
        FontAlias.hashCode-impl(0);
      L_3e:
        if (if-nez(fontWeight)) goto L_47;
      L_47:
        0.hashCode();
      L_4b:
        if (if-nez(fontWeightInt)) goto L_54;
      L_54:
        0.hashCode();
      L_58:
        if (if-nez(fontSize)) goto L_61;
      L_61:
        0.hashCode();
      L_65:
        if (if-nez(horizontalAlignment)) goto L_6e;
      L_6e:
        0.hashCode();
      L_72:
        if (if-nez(size)) goto L_7b;
      L_7b:
        0.hashCode();
      L_7f:
        if (if-nez(padding)) goto L_88;
      L_88:
        0.hashCode();
      L_8c:
        if (if-nez(margin)) goto L_94;
      L_94:
        margin.hashCode();
      L_98:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PartialTextComponent(visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", text=");
        if (if-nez(text)) goto L_19;
      L_19:
        LocalizationKey.toString-impl("null");
      L_1d:
        new StringBuilder(..).append(LocalizationKey.toString-impl(..));
        new StringBuilder(..).append(", color=");
        new StringBuilder(..).append(color);
        new StringBuilder(..).append(", backgroundColor=");
        new StringBuilder(..).append(backgroundColor);
        new StringBuilder(..).append(", fontName=");
        if (if-nez(fontName)) goto L_3e;
      L_3e:
        FontAlias.toString-impl(fontName);
      L_42:
        new StringBuilder(..).append(FontAlias.toString-impl(..));
        new StringBuilder(..).append(", fontWeight=");
        new StringBuilder(..).append(fontWeight);
        new StringBuilder(..).append(", fontWeightInt=");
        new StringBuilder(..).append(fontWeightInt);
        new StringBuilder(..).append(", fontSize=");
        new StringBuilder(..).append(fontSize);
        new StringBuilder(..).append(", horizontalAlignment=");
        new StringBuilder(..).append(horizontalAlignment);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialTimelineComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialTimelineComponent {
    public static final PartialTimelineComponent$Companion Companion;
    private final Integer columnGutter;
    private final TimelineComponent$IconAlignment iconAlignment;
    private final Integer itemSpacing;
    private final Padding margin;
    private final Padding padding;
    private final Size size;
    private final Integer textSpacing;
    private final Boolean visible;

    static <clinit>() {
        new PartialTimelineComponent$Companion(0);
        Companion = new PartialTimelineComponent$Companion(..);
        return;
    }

    public PartialTimelineComponent() {
        new PartialTimelineComponent(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public PartialTimelineComponent(int p0, Boolean p1, Integer p2, Integer p3, Integer p4, TimelineComponent$IconAlignment p5, Size p6, Padding p7, Padding p8, ih5 p9) {
        new Object();
        if (if-nez(p9)) goto L_b;
        visible = 0;
      L_b:
        visible = p1;
      L_d:
        if (if-nez(p1)) goto L_14;
        itemSpacing = 0;
      L_14:
        itemSpacing = p2;
      L_16:
        if (if-nez(p1)) goto L_1d;
        textSpacing = 0;
      L_1d:
        textSpacing = p3;
      L_1f:
        if (if-nez(p1)) goto L_26;
        columnGutter = 0;
      L_26:
        columnGutter = p4;
      L_28:
        if (if-nez(p1)) goto L_2f;
        iconAlignment = 0;
      L_2f:
        iconAlignment = p5;
      L_31:
        if (if-nez(p1)) goto L_38;
        size = 0;
      L_38:
        size = p6;
      L_3a:
        if (if-nez(p1)) goto L_41;
        padding = 0;
      L_41:
        padding = p7;
      L_43:
        if (if-nez(p0)) goto L_4a;
        margin = 0;
        return;
      L_4a:
        margin = p8;
        return;
    }

    public PartialTimelineComponent(Boolean p0, Integer p1, Integer p2, Integer p3, TimelineComponent$IconAlignment p4, Size p5, Padding p6, Padding p7) {
        new Object();
        visible = p0;
        itemSpacing = p1;
        textSpacing = p2;
        columnGutter = p3;
        iconAlignment = p4;
        size = p5;
        padding = p6;
        margin = p7;
        return;
    }

    public PartialTimelineComponent(Boolean p0, Integer p1, Integer p2, Integer p3, TimelineComponent$IconAlignment p4, Size p5, Padding p6, Padding p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_b;
      L_b:
        if (if-eqz(p9)) goto L_10;
      L_10:
        if (if-eqz(p9)) goto L_15;
      L_15:
        if (if-eqz(p9)) goto L_1a;
      L_1a:
        if (if-eqz(p9)) goto L_1f;
      L_1f:
        if (if-eqz(p9)) goto L_24;
      L_24:
        if (if-eqz(p8)) goto L_29;
      L_29:
        new PartialTimelineComponent(0, 0, 0, 0, 0, 0, 0, 0);
        return;
    }

    public static void getColumnGutter$annotations() {
        return;
    }

    public static void getIconAlignment$annotations() {
        return;
    }

    public static void getItemSpacing$annotations() {
        return;
    }

    public static void getTextSpacing$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PartialTimelineComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(visible)) goto L_13;
      L_b:
        p1.A(p2, 0, z30.a, visible);
      L_13:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1a;
      L_1a:
        if (if-eqz(itemSpacing)) goto L_26;
      L_1e:
        p1.A(p2, 1, cq2.a, itemSpacing);
      L_26:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2d;
      L_2d:
        if (if-eqz(textSpacing)) goto L_39;
      L_31:
        p1.A(p2, 2, cq2.a, textSpacing);
      L_39:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_40;
      L_40:
        if (if-eqz(columnGutter)) goto L_4c;
      L_44:
        p1.A(p2, 3, cq2.a, columnGutter);
      L_4c:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_53;
      L_53:
        if (if-eqz(iconAlignment)) goto L_5f;
      L_57:
        p1.A(p2, 4, TimelineIconAlignmentDeserializer.INSTANCE, iconAlignment);
      L_5f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_66;
      L_66:
        if (if-eqz(size)) goto L_72;
      L_6a:
        p1.A(p2, 5, Size$$serializer.INSTANCE, size);
      L_72:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_79;
      L_79:
        if (if-eqz(padding)) goto L_85;
      L_7d:
        p1.A(p2, 6, Padding$$serializer.INSTANCE, padding);
      L_85:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_8c;
      L_8c:
        if (if-eqz(margin)) goto L_98;
      L_90:
        p1.A(p2, 7, Padding$$serializer.INSTANCE, margin);
      L_98:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(itemSpacing, itemSpacing);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(textSpacing, textSpacing);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(columnGutter, columnGutter);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        if (if-eq(iconAlignment, iconAlignment)) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        return 1;
    }

    public final Integer getColumnGutter() {
        return columnGutter;
    }

    public final TimelineComponent$IconAlignment getIconAlignment() {
        return iconAlignment;
    }

    public final Integer getItemSpacing() {
        return itemSpacing;
    }

    public final Padding getMargin() {
        return margin;
    }

    public final Padding getPadding() {
        return padding;
    }

    public final Size getSize() {
        return size;
    }

    public final Integer getTextSpacing() {
        return textSpacing;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        if (if-nez(visible)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(itemSpacing)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(textSpacing)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(columnGutter)) goto L_2d;
      L_2d:
        0.hashCode();
      L_31:
        if (if-nez(iconAlignment)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(size)) goto L_47;
      L_47:
        0.hashCode();
      L_4b:
        if (if-nez(padding)) goto L_54;
      L_54:
        0.hashCode();
      L_58:
        if (if-nez(margin)) goto L_60;
      L_60:
        margin.hashCode();
      L_64:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PartialTimelineComponent(visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", itemSpacing=");
        new StringBuilder(..).append(itemSpacing);
        new StringBuilder(..).append(", textSpacing=");
        new StringBuilder(..).append(textSpacing);
        new StringBuilder(..).append(", columnGutter=");
        new StringBuilder(..).append(columnGutter);
        new StringBuilder(..).append(", iconAlignment=");
        new StringBuilder(..).append(iconAlignment);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialTimelineComponentItem
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialTimelineComponentItem {
    public static final PartialTimelineComponentItem$Companion Companion;
    private final TimelineComponent$Connector connector;
    private final Boolean visible;

    static <clinit>() {
        new PartialTimelineComponentItem$Companion(0);
        Companion = new PartialTimelineComponentItem$Companion(..);
        return;
    }

    public PartialTimelineComponentItem() {
        new PartialTimelineComponentItem(0, 0, 3, 0);
        return;
    }

    public PartialTimelineComponentItem(int p0, Boolean p1, TimelineComponent$Connector p2, ih5 p3) {
        new Object();
        if (if-nez(p3)) goto L_b;
        visible = 0;
      L_b:
        visible = p1;
      L_d:
        if (if-nez(p0)) goto L_14;
        connector = 0;
        return;
      L_14:
        connector = p2;
        return;
    }

    public PartialTimelineComponentItem(Boolean p0, TimelineComponent$Connector p1) {
        new Object();
        visible = p0;
        connector = p1;
        return;
    }

    public PartialTimelineComponentItem(Boolean p0, TimelineComponent$Connector p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        if (if-eqz(p2)) goto L_b;
      L_b:
        new PartialTimelineComponentItem(0, 0);
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PartialTimelineComponentItem p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(visible)) goto L_13;
      L_b:
        p1.A(p2, 0, z30.a, visible);
      L_13:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1a;
      L_1a:
        if (if-eqz(connector)) goto L_26;
      L_1e:
        p1.A(p2, 1, TimelineComponent$Connector$$serializer.INSTANCE, connector);
      L_26:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(connector, connector);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final TimelineComponent$Connector getConnector() {
        return connector;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        if (if-nez(visible)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(connector)) goto L_12;
      L_12:
        connector.hashCode();
      L_16:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PartialTimelineComponentItem(visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", connector=");
        new StringBuilder(..).append(connector);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialVideoComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialVideoComponent {
    public static final PartialVideoComponent$Companion Companion;
    private final Boolean autoplay;
    private final Border border;
    private final ColorScheme colorOverlay;
    private final ThemeImageUrls fallbackSource;
    private final FitMode fitMode;
    private final Boolean loop;
    private final Padding margin;
    private final MaskShape maskShape;
    private final Boolean muteAudio;
    private final String overrideSourceLid;
    private final Padding padding;
    private final Shadow shadow;
    private final Boolean showControls;
    private final Size size;
    private final ThemeVideoUrls source;
    private final Boolean visible;

    static <clinit>() {
        new PartialVideoComponent$Companion(0);
        Companion = new PartialVideoComponent$Companion(..);
        return;
    }

    private PartialVideoComponent(int p0, ThemeVideoUrls p1, ThemeImageUrls p2, Boolean p3, Boolean p4, Boolean p5, Boolean p6, Boolean p7, Size p8, FitMode p9, MaskShape p10, ColorScheme p11, Padding p12, Padding p13, Border p14, Shadow p15, String p16, ih5 p17) {
        new Object();
        if (if-nez(v0)) goto L_b;
        source = 0;
      L_b:
        source = p1;
      L_d:
        if (if-nez(p1)) goto L_14;
        fallbackSource = 0;
      L_14:
        fallbackSource = p2;
      L_16:
        if (if-nez(p1)) goto L_1d;
        visible = 0;
      L_1d:
        visible = p3;
      L_1f:
        if (if-nez(p1)) goto L_26;
        showControls = 0;
      L_26:
        showControls = p4;
      L_28:
        if (if-nez(p1)) goto L_2f;
        autoplay = 0;
      L_2f:
        autoplay = p5;
      L_31:
        if (if-nez(p1)) goto L_38;
        loop = 0;
      L_38:
        loop = p6;
      L_3a:
        if (if-nez(p1)) goto L_41;
        muteAudio = 0;
      L_41:
        muteAudio = p7;
      L_43:
        if (if-nez(p1)) goto L_4a;
        size = 0;
      L_4a:
        size = p8;
      L_4c:
        if (if-nez(p1)) goto L_53;
        fitMode = 0;
      L_53:
        fitMode = p9;
      L_55:
        if (if-nez(p1)) goto L_5c;
        maskShape = 0;
      L_5c:
        maskShape = p10;
      L_5e:
        if (if-nez(p1)) goto L_65;
        colorOverlay = 0;
      L_65:
        colorOverlay = p11;
      L_67:
        if (if-nez(p1)) goto L_6e;
        padding = 0;
      L_6e:
        padding = p12;
      L_70:
        if (if-nez(p1)) goto L_77;
        margin = 0;
      L_77:
        margin = p13;
      L_7b:
        if (if-nez(p13)) goto L_82;
        border = 0;
      L_82:
        border = p14;
      L_86:
        if (if-nez(p14)) goto L_8d;
        shadow = 0;
      L_8d:
        shadow = p15;
      L_91:
        if (if-nez(p0)) goto L_9a;
        overrideSourceLid = 0;
        return;
      L_9a:
        overrideSourceLid = p16;
        return;
    }

    public PartialVideoComponent(int p0, ThemeVideoUrls p1, ThemeImageUrls p2, Boolean p3, Boolean p4, Boolean p5, Boolean p6, Boolean p7, Size p8, FitMode p9, MaskShape p10, ColorScheme p11, Padding p12, Padding p13, Border p14, Shadow p15, String p16, ih5 p17, DefaultConstructorMarker p18) {
        new PartialVideoComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    private PartialVideoComponent(ThemeVideoUrls p0, ThemeImageUrls p1, Boolean p2, Boolean p3, Boolean p4, Boolean p5, Boolean p6, Size p7, FitMode p8, MaskShape p9, ColorScheme p10, Padding p11, Padding p12, Border p13, Shadow p14, String p15) {
        new Object();
        source = p0;
        fallbackSource = p1;
        visible = p2;
        showControls = p3;
        autoplay = p4;
        loop = p5;
        muteAudio = p6;
        size = p7;
        fitMode = p8;
        maskShape = p9;
        colorOverlay = p10;
        padding = p11;
        margin = p12;
        border = p13;
        shadow = p14;
        overrideSourceLid = p15;
        return;
    }

    public PartialVideoComponent(ThemeVideoUrls p0, ThemeImageUrls p1, Boolean p2, Boolean p3, Boolean p4, Boolean p5, Boolean p6, Size p7, FitMode p8, MaskShape p9, ColorScheme p10, Padding p11, Padding p12, Border p13, Shadow p14, String p15, int p16, DefaultConstructorMarker p17) {
        if (if-eqz(v1)) goto L_8;
      L_8:
      L_a:
        if (if-eqz(v3)) goto L_10;
      L_10:
      L_12:
        if (if-eqz(v4)) goto L_18;
      L_18:
      L_1a:
        if (if-eqz(v5)) goto L_20;
      L_20:
      L_22:
        if (if-eqz(v6)) goto L_28;
      L_28:
      L_2a:
        if (if-eqz(v7)) goto L_30;
      L_30:
      L_32:
        if (if-eqz(v8)) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(v9)) goto L_40;
      L_40:
      L_42:
        if (if-eqz(v10)) goto L_48;
      L_48:
      L_4a:
        if (if-eqz(v11)) goto L_50;
      L_50:
      L_52:
        if (if-eqz(v12)) goto L_58;
      L_58:
      L_5a:
        if (if-eqz(v13)) goto L_60;
      L_60:
      L_62:
        if (if-eqz(v14)) goto L_68;
      L_68:
      L_6a:
        if (if-eqz(v15)) goto L_70;
      L_70:
      L_72:
        if (if-eqz(v2)) goto L_78;
      L_78:
      L_7a:
        if (if-eqz(p16)) goto L_83;
      L_83:
      L_85:
        new PartialVideoComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public PartialVideoComponent(ThemeVideoUrls p0, ThemeImageUrls p1, Boolean p2, Boolean p3, Boolean p4, Boolean p5, Boolean p6, Size p7, FitMode p8, MaskShape p9, ColorScheme p10, Padding p11, Padding p12, Border p13, Shadow p14, String p15, DefaultConstructorMarker p16) {
        new PartialVideoComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static void getAutoplay$annotations() {
        return;
    }

    public static void getColorOverlay$annotations() {
        return;
    }

    public static void getFallbackSource$annotations() {
        return;
    }

    public static void getFitMode$annotations() {
        return;
    }

    public static void getMaskShape$annotations() {
        return;
    }

    public static void getMuteAudio$annotations() {
        return;
    }

    public static void getOverrideSourceLid-sa7TU9Q$annotations() {
        return;
    }

    public static void getShowControls$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PartialVideoComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(source)) goto L_13;
      L_b:
        p1.A(p2, 0, ThemeVideoUrls$$serializer.INSTANCE, source);
      L_13:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1a;
      L_1a:
        if (if-eqz(fallbackSource)) goto L_26;
      L_1e:
        p1.A(p2, 1, ThemeImageUrls$$serializer.INSTANCE, fallbackSource);
      L_26:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2d;
      L_2d:
        if (if-eqz(visible)) goto L_39;
      L_31:
        p1.A(p2, 2, z30.a, visible);
      L_39:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_40;
      L_40:
        if (if-eqz(showControls)) goto L_4c;
      L_44:
        p1.A(p2, 3, z30.a, showControls);
      L_4c:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_53;
      L_53:
        if (if-eqz(autoplay)) goto L_5f;
      L_57:
        p1.A(p2, 4, z30.a, autoplay);
      L_5f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_66;
      L_66:
        if (if-eqz(loop)) goto L_72;
      L_6a:
        p1.A(p2, 5, z30.a, loop);
      L_72:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_79;
      L_79:
        if (if-eqz(muteAudio)) goto L_85;
      L_7d:
        p1.A(p2, 6, z30.a, muteAudio);
      L_85:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_8c;
      L_8c:
        if (if-eqz(size)) goto L_98;
      L_90:
        p1.A(p2, 7, Size$$serializer.INSTANCE, size);
      L_98:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_9f;
      L_9f:
        if (if-eqz(fitMode)) goto L_ac;
      L_a3:
        p1.A(p2, 8, FitModeDeserializer.INSTANCE, fitMode);
      L_ac:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_b3;
      L_b3:
        if (if-eqz(maskShape)) goto L_c0;
      L_b7:
        p1.A(p2, 9, MaskShapeDeserializer.INSTANCE, maskShape);
      L_c0:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_c7;
      L_c7:
        if (if-eqz(colorOverlay)) goto L_d4;
      L_cb:
        p1.A(p2, 10, ColorScheme$$serializer.INSTANCE, colorOverlay);
      L_d4:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_db;
      L_db:
        if (if-eqz(padding)) goto L_e8;
      L_df:
        p1.A(p2, 11, Padding$$serializer.INSTANCE, padding);
      L_e8:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_ef;
      L_ef:
        if (if-eqz(margin)) goto L_fc;
      L_f3:
        p1.A(p2, 12, Padding$$serializer.INSTANCE, margin);
      L_fc:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_103;
      L_103:
        if (if-eqz(border)) goto L_110;
      L_107:
        p1.A(p2, 13, Border$$serializer.INSTANCE, border);
      L_110:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_117;
      L_117:
        if (if-eqz(shadow)) goto L_124;
      L_11b:
        p1.A(p2, 14, Shadow$$serializer.INSTANCE, shadow);
      L_124:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_12b;
      L_12b:
        if (if-eqz(overrideSourceLid)) goto L_140;
      L_12f:
        if (if-eqz(overrideSourceLid)) goto L_13a;
        LocalizationKey.box-impl(overrideSourceLid);
      L_13a:
      L_13b:
        p1.A(p2, 15, LocalizationKey$$serializer.INSTANCE, 0);
      L_140:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(source, source);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(fallbackSource, fallbackSource);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(showControls, showControls);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(autoplay, autoplay);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(loop, loop);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(muteAudio, muteAudio);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        if (if-eq(fitMode, fitMode)) goto L_6b;
        return 0;
      L_6b:
        Intrinsics.c(maskShape, maskShape);
        if (if-nez(Intrinsics.c(..))) goto L_76;
        return 0;
      L_76:
        Intrinsics.c(colorOverlay, colorOverlay);
        if (if-nez(Intrinsics.c(..))) goto L_81;
        return 0;
      L_81:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_8c;
        return 0;
      L_8c:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_97;
        return 0;
      L_97:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_a2;
        return 0;
      L_a2:
        Intrinsics.c(shadow, shadow);
        if (if-nez(Intrinsics.c(..))) goto L_ad;
        return 0;
      L_ad:
        if (if-nez(overrideSourceLid)) goto L_b9;
        if (if-nez(overrideSourceLid)) goto L_b7;
      L_b7:
      L_b9:
        if (if-nez(overrideSourceLid)) goto L_bc;
      L_bc:
        LocalizationKey.equals-impl0(0, overrideSourceLid);
      L_c0:
        if (if-nez(LocalizationKey.equals-impl0(..))) goto L_c3;
        return 0;
      L_c3:
        return 1;
    }

    public final Boolean getAutoplay() {
        return autoplay;
    }

    public final Border getBorder() {
        return border;
    }

    public final ColorScheme getColorOverlay() {
        return colorOverlay;
    }

    public final ThemeImageUrls getFallbackSource() {
        return fallbackSource;
    }

    public final FitMode getFitMode() {
        return fitMode;
    }

    public final Boolean getLoop() {
        return loop;
    }

    public final Padding getMargin() {
        return margin;
    }

    public final MaskShape getMaskShape() {
        return maskShape;
    }

    public final Boolean getMuteAudio() {
        return muteAudio;
    }

    public final String getOverrideSourceLid-sa7TU9Q() {
        return overrideSourceLid;
    }

    public final Padding getPadding() {
        return padding;
    }

    public final Shadow getShadow() {
        return shadow;
    }

    public final Boolean getShowControls() {
        return showControls;
    }

    public final Size getSize() {
        return size;
    }

    public final ThemeVideoUrls getSource() {
        return source;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        if (if-nez(source)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(fallbackSource)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(visible)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(showControls)) goto L_2d;
      L_2d:
        0.hashCode();
      L_31:
        if (if-nez(autoplay)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(loop)) goto L_47;
      L_47:
        0.hashCode();
      L_4b:
        if (if-nez(muteAudio)) goto L_54;
      L_54:
        0.hashCode();
      L_58:
        if (if-nez(size)) goto L_61;
      L_61:
        0.hashCode();
      L_65:
        if (if-nez(fitMode)) goto L_6e;
      L_6e:
        0.hashCode();
      L_72:
        if (if-nez(maskShape)) goto L_7b;
      L_7b:
        0.hashCode();
      L_7f:
        if (if-nez(colorOverlay)) goto L_88;
      L_88:
        0.hashCode();
      L_8c:
        if (if-nez(padding)) goto L_95;
      L_95:
        0.hashCode();
      L_99:
        if (if-nez(margin)) goto L_a2;
      L_a2:
        0.hashCode();
      L_a6:
        if (if-nez(border)) goto L_af;
      L_af:
        0.hashCode();
      L_b3:
        if (if-nez(shadow)) goto L_bc;
      L_bc:
        0.hashCode();
      L_c0:
        if (if-nez(overrideSourceLid)) goto L_c8;
      L_c8:
        LocalizationKey.hashCode-impl(overrideSourceLid);
      L_cc:
        return ThemeVideoUrls.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PartialVideoComponent(source=");
        new StringBuilder(..).append(source);
        new StringBuilder(..).append(", fallbackSource=");
        new StringBuilder(..).append(fallbackSource);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", showControls=");
        new StringBuilder(..).append(showControls);
        new StringBuilder(..).append(", autoplay=");
        new StringBuilder(..).append(autoplay);
        new StringBuilder(..).append(", loop=");
        new StringBuilder(..).append(loop);
        new StringBuilder(..).append(", muteAudio=");
        new StringBuilder(..).append(muteAudio);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", fitMode=");
        new StringBuilder(..).append(fitMode);
        new StringBuilder(..).append(", maskShape=");
        new StringBuilder(..).append(maskShape);
        new StringBuilder(..).append(", colorOverlay=");
        new StringBuilder(..).append(colorOverlay);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", shadow=");
        new StringBuilder(..).append(shadow);
        new StringBuilder(..).append(", overrideSourceLid=");
        if (if-nez(overrideSourceLid)) goto L_a4;
      L_a4:
        LocalizationKey.toString-impl("null");
      L_a8:
        new StringBuilder(..).append(LocalizationKey.toString-impl(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialWebViewComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialWebViewComponent {
    public static final PartialWebViewComponent$Companion Companion;
    private final Boolean visible;

    static <clinit>() {
        new PartialWebViewComponent$Companion(0);
        Companion = new PartialWebViewComponent$Companion(..);
        return;
    }

    public PartialWebViewComponent() {
        new PartialWebViewComponent(0, 1, 0);
        return;
    }

    public PartialWebViewComponent(int p0, Boolean p1, ih5 p2) {
        new Object();
        if (if-nez(p0)) goto L_c;
        visible = Boolean.TRUE;
        return;
      L_c:
        visible = p1;
        return;
    }

    public PartialWebViewComponent(Boolean p0) {
        new Object();
        visible = p0;
        return;
    }

    public PartialWebViewComponent(Boolean p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_6;
      L_6:
        new PartialWebViewComponent(Boolean.TRUE);
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PartialWebViewComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        Intrinsics.c(visible, Boolean.TRUE);
        if (if-nez(Intrinsics.c(..))) goto L_19;
      L_11:
        p1.A(p2, 0, z30.a, visible);
      L_19:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        if (if-nez(visible)) goto L_6;
        return 0;
      L_6:
        0.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PartialWebViewComponent(visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PaywallAnimation
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PaywallAnimation {
    public static final PaywallAnimation$Companion Companion;
    private final int msDelay;
    private final int msDuration;
    private final PaywallAnimation$AnimationType type;

    static <clinit>() {
        new PaywallAnimation$Companion(0);
        Companion = new PaywallAnimation$Companion(..);
        return;
    }

    public PaywallAnimation(int p0, PaywallAnimation$AnimationType p1, int p2, int p3, ih5 p4) {
        if (if-ne(7, p4)) goto L_f;
        new Object();
        type = p1;
        msDelay = p2;
        msDuration = p3;
        return;
      L_f:
        PaywallAnimation$$serializer.getDescriptor();
        de4.H(p0, 7, PaywallAnimation$$serializer.getDescriptor(..));
        throw 0;
    }

    public PaywallAnimation(PaywallAnimation$AnimationType p0, int p1, int p2) {
        p0.getClass();
        new Object();
        type = p0;
        msDelay = p1;
        msDuration = p2;
        return;
    }

    public static void getMsDelay$annotations() {
        return;
    }

    public static void getMsDuration$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PaywallAnimation p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, AnimationTypeSerializer.INSTANCE, type);
        p1.N(1, msDelay, p2);
        p1.N(2, msDuration, p2);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(type, type)) goto L_13;
        return 0;
      L_13:
        if (if-eq(msDelay, msDelay)) goto L_1a;
        return 0;
      L_1a:
        if (if-eq(msDuration, msDuration)) goto L_21;
        return 0;
      L_21:
        return 1;
    }

    public final int getMsDelay() {
        return msDelay;
    }

    public final int getMsDuration() {
        return msDuration;
    }

    public final PaywallAnimation$AnimationType getType() {
        return type;
    }

    public int hashCode() {
        type.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PaywallAnimation(type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", msDelay=");
        new StringBuilder(..).append(msDelay);
        new StringBuilder(..).append(", msDuration=");
        db0.l(new StringBuilder(..), msDuration, 41);
        return db0.l(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PaywallComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public abstract class PaywallComponent {
    public static final PaywallComponent$Companion Companion;

    static <clinit>() {
        Companion = PaywallComponent$Companion.$$INSTANCE;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PaywallComponentSerializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PaywallComponentSerializer {
    private final SerialDescriptor descriptor;

    public PaywallComponentSerializer() {
        new Object();
        vb4.j("PaywallComponent", 0, PaywallComponentSerializer$descriptor$1.INSTANCE);
        descriptor = vb4.j(..);
        return;
    }

    private final PaywallComponent decodeFallback(qv2 p0, c p1, String p2) {
        p1.get("fallback");
        if (if-eqz(c.get(..))) goto L_2c;
        if (if-eqz(p1)) goto L_11;
      L_11:
      L_12:
        if (if-eqz(0)) goto L_2c;
        p0.d();
        qv2.d(..).getClass();
        PaywallComponent.Companion.serializer();
        qv2.d(..).a(PaywallComponent$Companion.serializer(..), 0);
        if (if-eqz(xu2.a(..))) goto L_2c;
        return xu2.a(..);
      L_2c:
        new IllegalArgumentException(p2);
        throw new IllegalArgumentException(..);
    }

    private final PaywallComponent decodeWebViewOrFallback(qv2 p0, c p1) {
        p1.get("protocol_version");
        if (if-eqz(v1)) goto L_11;
      L_11:
      L_12:
        if (if-eqz(0)) goto L_4b;
        0.b();
        if (if-nez(d.b(..))) goto L_1b;
      L_1b:
        if (if-eqz(0)) goto L_4b;
        vv2.f(0);
        if (if-eqz(vv2.f(..))) goto L_4b;
        Integer.intValue();
        if (if-ne(Integer.intValue(..), 1)) goto L_40;
        p0.d();
        qv2.d(..).getClass();
        WebViewComponent.Companion.serializer();
        qv2.d(..).a(WebViewComponent$Companion.serializer(..), p1);
        return xu2.a(..);
      L_40:
        xp5.j(Integer.intValue(..), "No fallback provided for web_view with unsupported protocol_version: ");
        xu2.a(..).decodeFallback(WebViewComponent$Companion.serializer(..), p1, xp5.j(..));
        return PaywallComponentSerializer.decodeFallback(..);
      L_4b:
        new StringBuilder("web_view protocol_version is missing or malformed: ");
        new StringBuilder(..).append(xp5.j(..));
        new StringBuilder(..).toString();
        new IllegalArgumentException(StringBuilder.toString(..));
        throw new IllegalArgumentException(..);
    }

    public PaywallComponent deserialize(Decoder p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_c;
      L_c:
      L_d:
        if (if-eqz(0)) goto L_277;
        0.k();
        vv2.h(qv2.k(..));
        c.get("type");
        if (if-eqz(c.get(..))) goto L_29;
        vv2.i(c.get(..));
        d.a();
      L_29:
        if (if-eqz(d.a(..))) goto L_26c;
        d.a(..).hashCode();
        d.a(..).equals("countdown");
        if (if-nez(String.equals(..))) goto L_3e;
      L_3e:
        0.d();
        qv2.d(..).getClass();
        CountdownComponent.Companion.serializer();
        qv2.d(..).a(CountdownComponent$Companion.serializer(..), vv2.h(..));
        return xu2.a(..);
        d.a(..).equals("tab_control_toggle");
        if (if-nez(String.equals(..))) goto L_5e;
      L_5e:
        qv2.d();
        qv2.d(..).getClass();
        TabControlToggleComponent.Companion.serializer();
        qv2.d(..).a(TabControlToggleComponent$Companion.serializer(..), vv2.h(..));
        return xu2.a(..);
        d.a(..).equals("tab_control_button");
        if (if-nez(String.equals(..))) goto L_7e;
      L_7e:
        qv2.d();
        qv2.d(..).getClass();
        TabControlButtonComponent.Companion.serializer();
        qv2.d(..).a(TabControlButtonComponent$Companion.serializer(..), vv2.h(..));
        return xu2.a(..);
        d.a(..).equals("video");
        if (if-nez(String.equals(..))) goto L_9e;
      L_9e:
        qv2.d();
        qv2.d(..).getClass();
        VideoComponent.Companion.serializer();
        qv2.d(..).a(VideoComponent$Companion.serializer(..), vv2.h(..));
        return xu2.a(..);
        d.a(..).equals("stack");
        if (if-nez(String.equals(..))) goto L_be;
      L_be:
        qv2.d();
        qv2.d(..).getClass();
        StackComponent.Companion.serializer();
        qv2.d(..).a(StackComponent$Companion.serializer(..), vv2.h(..));
        return xu2.a(..);
        d.a(..).equals("image");
        if (if-nez(String.equals(..))) goto L_de;
      L_de:
        qv2.d();
        qv2.d(..).getClass();
        ImageComponent.Companion.serializer();
        qv2.d(..).a(ImageComponent$Companion.serializer(..), vv2.h(..));
        return xu2.a(..);
        d.a(..).equals("text");
        if (if-nez(String.equals(..))) goto L_fe;
      L_fe:
        qv2.d();
        qv2.d(..).getClass();
        TextComponent.Companion.serializer();
        qv2.d(..).a(TextComponent$Companion.serializer(..), vv2.h(..));
        return xu2.a(..);
        d.a(..).equals("tabs");
        if (if-nez(String.equals(..))) goto L_11e;
      L_11e:
        qv2.d();
        qv2.d(..).getClass();
        TabsComponent.Companion.serializer();
        qv2.d(..).a(TabsComponent$Companion.serializer(..), vv2.h(..));
        return xu2.a(..);
        d.a(..).equals("icon");
        if (if-nez(String.equals(..))) goto L_13e;
      L_13e:
        qv2.d();
        qv2.d(..).getClass();
        IconComponent.Companion.serializer();
        qv2.d(..).a(IconComponent$Companion.serializer(..), vv2.h(..));
        return xu2.a(..);
        d.a(..).equals("carousel");
        if (if-nez(String.equals(..))) goto L_15e;
      L_15e:
        qv2.d();
        qv2.d(..).getClass();
        CarouselComponent.Companion.serializer();
        qv2.d(..).a(CarouselComponent$Companion.serializer(..), vv2.h(..));
        return xu2.a(..);
        d.a(..).equals("fallback_header");
        if (if-nez(String.equals(..))) goto L_17e;
      L_17e:
        return FallbackHeaderComponent.INSTANCE;
        d.a(..).equals("web_view");
        if (if-nez(String.equals(..))) goto L_18b;
      L_18b:
        FallbackHeaderComponent.INSTANCE.decodeWebViewOrFallback(CarouselComponent$Companion.serializer(..), vv2.h(..));
        return PaywallComponentSerializer.decodeWebViewOrFallback(..);
        d.a(..).equals("package");
        if (if-nez(String.equals(..))) goto L_19a;
      L_19a:
        qv2.d();
        qv2.d(..).getClass();
        PackageComponent.Companion.serializer();
        qv2.d(..).a(PackageComponent$Companion.serializer(..), vv2.h(..));
        return xu2.a(..);
        d.a(..).equals("header");
        if (if-nez(String.equals(..))) goto L_1ba;
      L_1ba:
        qv2.d();
        qv2.d(..).getClass();
        HeaderComponent.Companion.serializer();
        qv2.d(..).a(HeaderComponent$Companion.serializer(..), vv2.h(..));
        return xu2.a(..);
        d.a(..).equals("button");
        if (if-nez(String.equals(..))) goto L_1da;
      L_1da:
        qv2.d();
        qv2.d(..).getClass();
        ButtonComponent.Companion.serializer();
        qv2.d(..).a(ButtonComponent$Companion.serializer(..), vv2.h(..));
        return xu2.a(..);
        d.a(..).equals("purchase_button");
        if (if-nez(String.equals(..))) goto L_1f9;
      L_1f9:
        qv2.d();
        qv2.d(..).getClass();
        PurchaseButtonComponent.Companion.serializer();
        qv2.d(..).a(PurchaseButtonComponent$Companion.serializer(..), vv2.h(..));
        return xu2.a(..);
        d.a(..).equals("sticky_footer");
        if (if-nez(String.equals(..))) goto L_218;
      L_218:
        qv2.d();
        qv2.d(..).getClass();
        StickyFooterComponent.Companion.serializer();
        qv2.d(..).a(StickyFooterComponent$Companion.serializer(..), vv2.h(..));
        return xu2.a(..);
        d.a(..).equals("tab_control");
        if (if-nez(String.equals(..))) goto L_237;
      L_237:
        qv2.d();
        qv2.d(..).getClass();
        TabControlComponent.INSTANCE.serializer();
        qv2.d(..).a(TabControlComponent.serializer(..), vv2.h(..));
        return xu2.a(..);
        d.a(..).equals("timeline");
        if (if-nez(String.equals(..))) goto L_256;
      L_256:
        TabControlComponent.serializer(..).d();
        qv2.d(..).getClass();
        TimelineComponent.Companion.serializer();
        qv2.d(..).a(TimelineComponent$Companion.serializer(..), vv2.h(..));
        return xu2.a(..);
      L_26c:
        db0.i("No fallback provided for unknown type: ", d.a(..));
        xu2.a(..).decodeFallback(TimelineComponent$Companion.serializer(..), vv2.h(..), db0.i(..));
        return PaywallComponentSerializer.decodeFallback(..);
      L_277:
        new StringBuilder("Can only deserialize PaywallComponent from JSON, got: ");
        Object.getClass();
        sx2.m(f35.a, Object.getClass(..), new StringBuilder(..));
        new IllegalArgumentException(sx2.m(..));
        throw new IllegalArgumentException(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallComponentSerializer.deserialize(p0);
        return PaywallComponentSerializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public void serialize(Encoder p0, PaywallComponent p1) {
        p0.getClass();
        p1.getClass();
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallComponentSerializer.serialize(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PaywallTransition
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PaywallTransition {
    public static final PaywallTransition$Companion Companion;
    private final PaywallAnimation animation;
    private final PaywallTransition$DisplacementStrategy displacementStrategy;
    private final PaywallTransition$TransitionType type;

    static <clinit>() {
        new PaywallTransition$Companion(0);
        Companion = new PaywallTransition$Companion(..);
        return;
    }

    public PaywallTransition(int p0, PaywallTransition$TransitionType p1, PaywallTransition$DisplacementStrategy p2, PaywallAnimation p3, ih5 p4) {
        if (if-ne(2, p4)) goto L_1d;
        new Object();
        if (if-nez(p4)) goto L_f;
      L_f:
        type = PaywallTransition$TransitionType.FADE;
        displacementStrategy = p2;
        if (if-nez(p0)) goto L_1a;
        animation = 0;
        return;
      L_1a:
        animation = p3;
        return;
      L_1d:
        PaywallTransition$$serializer.getDescriptor();
        de4.H(p0, 2, PaywallTransition$$serializer.getDescriptor(..));
        throw 0;
    }

    public PaywallTransition(PaywallTransition$TransitionType p0, PaywallTransition$DisplacementStrategy p1, PaywallAnimation p2) {
        p0.getClass();
        p1.getClass();
        new Object();
        type = p0;
        displacementStrategy = p1;
        animation = p2;
        return;
    }

    public PaywallTransition(PaywallTransition$TransitionType p0, PaywallTransition$DisplacementStrategy p1, PaywallAnimation p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_b;
      L_b:
        new PaywallTransition(PaywallTransition$TransitionType.FADE, p1, 0);
        return;
    }

    public static void getDisplacementStrategy$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PaywallTransition p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eq(type, PaywallTransition$TransitionType.FADE)) goto L_15;
      L_d:
        p1.V(p2, 0, TransitionTypeSerializer.INSTANCE, type);
      L_15:
        p1.V(p2, 1, DisplacementStrategyDeserializer.INSTANCE, displacementStrategy);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_24;
      L_24:
        if (if-eqz(animation)) goto L_30;
      L_28:
        p1.A(p2, 2, PaywallAnimation$$serializer.INSTANCE, animation);
      L_30:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(type, type)) goto L_13;
        return 0;
      L_13:
        if (if-eq(displacementStrategy, displacementStrategy)) goto L_1a;
        return 0;
      L_1a:
        Intrinsics.c(animation, animation);
        if (if-nez(Intrinsics.c(..))) goto L_25;
        return 0;
      L_25:
        return 1;
    }

    public final PaywallAnimation getAnimation() {
        return animation;
    }

    public final PaywallTransition$DisplacementStrategy getDisplacementStrategy() {
        return displacementStrategy;
    }

    public final PaywallTransition$TransitionType getType() {
        return type;
    }

    public int hashCode() {
        type.hashCode();
        displacementStrategy.hashCode();
        if (if-nez(animation)) goto L_17;
      L_17:
        0.hashCode();
      L_1b:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PaywallTransition(type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", displacementStrategy=");
        new StringBuilder(..).append(displacementStrategy);
        new StringBuilder(..).append(", animation=");
        new StringBuilder(..).append(animation);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent {
    public static final PurchaseButtonComponent$Companion Companion;
    private final PurchaseButtonComponent$Action action;
    private final PurchaseButtonComponent$Method method;
    private final String name;
    private final StackComponent stack;

    static <clinit>() {
        new PurchaseButtonComponent$Companion(0);
        Companion = new PurchaseButtonComponent$Companion(..);
        return;
    }

    public PurchaseButtonComponent(int p0, StackComponent p1, PurchaseButtonComponent$Action p2, PurchaseButtonComponent$Method p3, String p4, ih5 p5) {
        if (if-ne(1, p5)) goto L_27;
        new Object();
        stack = p1;
        if (if-nez(p1)) goto L_12;
        action = 0;
      L_12:
        action = p2;
      L_14:
        if (if-nez(p1)) goto L_1b;
        method = 0;
      L_1b:
        method = p3;
      L_1d:
        if (if-nez(p0)) goto L_24;
        name = 0;
        return;
      L_24:
        name = p4;
        return;
      L_27:
        PurchaseButtonComponent$$serializer.getDescriptor();
        de4.H(p0, 1, PurchaseButtonComponent$$serializer.getDescriptor(..));
        throw 0;
    }

    public PurchaseButtonComponent(StackComponent p0, PurchaseButtonComponent$Action p1, PurchaseButtonComponent$Method p2, String p3) {
        p0.getClass();
        new Object();
        stack = p0;
        action = p1;
        method = p2;
        name = p3;
        return;
    }

    public PurchaseButtonComponent(StackComponent p0, PurchaseButtonComponent$Action p1, PurchaseButtonComponent$Method p2, String p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_b;
      L_b:
        if (if-eqz(p4)) goto L_10;
      L_10:
        new PurchaseButtonComponent(p0, 0, 0, 0);
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PurchaseButtonComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, StackComponent$$serializer.INSTANCE, stack);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f;
      L_f:
        if (if-eqz(action)) goto L_1b;
      L_13:
        p1.A(p2, 1, ActionDeserializer.INSTANCE, action);
      L_1b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_22;
      L_22:
        if (if-eqz(method)) goto L_2e;
      L_26:
        p1.A(p2, 2, PurchaseButtonMethodDeserializer.INSTANCE, method);
      L_2e:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_35;
      L_35:
        if (if-eqz(name)) goto L_41;
      L_39:
        p1.A(p2, 3, bw5.a, name);
      L_41:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(stack, stack);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(action, action)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(method, method);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        return 1;
    }

    public final PurchaseButtonComponent$Action getAction() {
        return action;
    }

    public final PurchaseButtonComponent$Method getMethod() {
        return method;
    }

    public final String getName() {
        return name;
    }

    public final StackComponent getStack() {
        return stack;
    }

    public int hashCode() {
        stack.hashCode();
        if (if-nez(action)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        if (if-nez(method)) goto L_1c;
      L_1c:
        0.hashCode();
      L_20:
        if (if-nez(name)) goto L_28;
      L_28:
        name.hashCode();
      L_2c:
        return StackComponent.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PurchaseButtonComponent(stack=");
        new StringBuilder(..).append(stack);
        new StringBuilder(..).append(", action=");
        new StringBuilder(..).append(action);
        new StringBuilder(..).append(", method=");
        new StringBuilder(..).append(method);
        new StringBuilder(..).append(", name=");
        sx2.r(new StringBuilder(..), name, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonMethodDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonMethodDeserializer extends SealedDeserializerWithDefault {
    public static final PurchaseButtonMethodDeserializer INSTANCE;

    static <clinit>() {
        new PurchaseButtonMethodDeserializer();
        INSTANCE = new PurchaseButtonMethodDeserializer(..);
        return;
    }

    private PurchaseButtonMethodDeserializer() {
        new Pair("in_app_checkout", PurchaseButtonMethodDeserializer$1.INSTANCE);
        new Pair("web_checkout", PurchaseButtonMethodDeserializer$2.INSTANCE);
        new Pair("web_product_selection", PurchaseButtonMethodDeserializer$3.INSTANCE);
        new Pair("custom_web_checkout", PurchaseButtonMethodDeserializer$4.INSTANCE);
        c.f(Pair.<init>(..));
        new SealedDeserializerWithDefault("Method", c.f(..), PurchaseButtonMethodDeserializer$5.INSTANCE, 0, 8, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.StackComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class StackComponent {
    private static final KSerializer[] $childSerializers;
    public static final StackComponent$Companion Companion;
    private final Background background;
    private final ColorScheme backgroundColor;
    private final Badge badge;
    private final Border border;
    private final List components;
    private final Dimension dimension;
    private final Padding margin;
    private final String name;
    private final StackComponent$Overflow overflow;
    private final List overrides;
    private final Padding padding;
    private final Shadow shadow;
    private final Shape shape;
    private final Size size;
    private final Float spacing;
    private final Boolean visible;

    static <clinit>() {
        new StackComponent$Companion(0);
        Companion = new StackComponent$Companion(..);
        new PaywallComponentSerializer();
        new ep(new PaywallComponentSerializer(..), 0);
        f35.a.getOrCreateKotlinClass(Dimension.class);
        f35.a.getOrCreateKotlinClass(Dimension$Horizontal.class);
        f35.a.getOrCreateKotlinClass(Dimension$Vertical.class);
        f35.a.getOrCreateKotlinClass(Dimension$ZLayer.class);
        new ke5("com.revenuecat.purchases.paywalls.components.properties.Dimension", g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), v9);
        ComponentOverride.Companion.serializer(PartialStackComponent$$serializer.INSTANCE);
        new ep(ComponentOverride$Companion.serializer(..), 0);
        $childSerializers = 16;
        return;
    }

    public StackComponent(int p0, List p1, Boolean p2, Dimension p3, Size p4, Float p5, ColorScheme p6, Background p7, Padding p8, Padding p9, Shape p10, Border p11, Shadow p12, Badge p13, StackComponent$Overflow p14, List p15, String p16, ih5 p17) {
        if (if-ne(1, v0)) goto L_c1;
        new Object();
        components = p1;
        if (if-nez(p1)) goto L_12;
        visible = 0;
      L_12:
        visible = p2;
      L_14:
        if (if-nez(p1)) goto L_24;
        new Dimension$Vertical(HorizontalAlignment.CENTER, FlexDistribution.START);
        dimension = new Dimension$Vertical(..);
      L_24:
        dimension = FlexDistribution.START;
      L_26:
        if (if-nez(new Dimension$Vertical(..))) goto L_39;
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
        size = new Size(..);
      L_39:
        size = p4;
      L_3b:
        if (if-nez(new Size(..))) goto L_42;
        spacing = 0;
      L_42:
        spacing = p5;
      L_44:
        if (if-nez(new Size(..))) goto L_4b;
        backgroundColor = 0;
      L_4b:
        backgroundColor = p6;
      L_4d:
        if (if-nez(new Size(..))) goto L_54;
        background = 0;
      L_54:
        background = p7;
      L_56:
        if (if-nez(new Size(..))) goto L_63;
        Padding.Companion.getZero();
        padding = Padding$Companion.getZero(..);
      L_63:
        padding = p8;
      L_65:
        if (if-nez(Padding$Companion.getZero(..))) goto L_72;
        Padding.Companion.getZero();
        margin = Padding$Companion.getZero(..);
      L_72:
        margin = p9;
      L_74:
        if (if-nez(Padding$Companion.getZero(..))) goto L_7b;
        shape = 0;
      L_7b:
        shape = p10;
      L_7d:
        if (if-nez(Padding$Companion.getZero(..))) goto L_84;
        border = 0;
      L_84:
        border = p11;
      L_86:
        if (if-nez(Padding$Companion.getZero(..))) goto L_8d;
        shadow = 0;
      L_8d:
        shadow = p12;
      L_91:
        if (if-nez(p12)) goto L_98;
        badge = 0;
      L_98:
        badge = p13;
      L_9c:
        if (if-nez(p13)) goto L_a3;
        overflow = 0;
      L_a3:
        overflow = p14;
      L_a7:
        if (if-nez(p14)) goto L_b0;
      L_ad:
        overrides = EmptyList.d;
      L_b0:
      L_b3:
        if (if-nez(p0)) goto L_bc;
        name = 0;
        return;
      L_bc:
        name = p16;
        return;
      L_c1:
        StackComponent$$serializer.INSTANCE.getDescriptor();
        de4.H(p16, 1, StackComponent$$serializer.getDescriptor(..));
        throw 0;
    }

    public StackComponent(List p0, Boolean p1, Dimension p2, Size p3, Float p4, ColorScheme p5, Background p6, Padding p7, Padding p8, Shape p9, Border p10, Shadow p11, Badge p12, StackComponent$Overflow p13, List p14, String p15) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p7.getClass();
        p8.getClass();
        p14.getClass();
        new Object();
        components = p0;
        visible = p1;
        dimension = p2;
        size = p3;
        spacing = p4;
        backgroundColor = p5;
        background = p6;
        padding = p7;
        margin = p8;
        shape = p9;
        border = p10;
        shadow = p11;
        badge = p12;
        overflow = p13;
        overrides = p14;
        name = p15;
        return;
    }

    public StackComponent(List p0, Boolean p1, Dimension p2, Size p3, Float p4, ColorScheme p5, Background p6, Padding p7, Padding p8, Shape p9, Border p10, Shadow p11, Badge p12, StackComponent$Overflow p13, List p14, String p15, int p16, DefaultConstructorMarker p17) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(v3)) goto L_19;
        new Dimension$Vertical(HorizontalAlignment.CENTER, FlexDistribution.START);
      L_19:
      L_1b:
        if (if-eqz(HorizontalAlignment.CENTER)) goto L_2d;
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
      L_2d:
      L_2f:
        if (if-eqz(SizeConstraint$Fill.INSTANCE)) goto L_35;
      L_35:
      L_37:
        if (if-eqz(new SizeConstraint$Fit(..))) goto L_3d;
      L_3d:
      L_3f:
        if (if-eqz(1)) goto L_45;
      L_45:
      L_47:
        if (if-eqz(v8)) goto L_52;
        Padding.Companion.getZero();
      L_52:
      L_54:
        if (if-eqz(v9)) goto L_5f;
        Padding.Companion.getZero();
      L_5f:
      L_61:
        if (if-eqz(v10)) goto L_67;
      L_67:
      L_69:
        if (if-eqz(v11)) goto L_6f;
      L_6f:
      L_71:
        if (if-eqz(v12)) goto L_77;
      L_77:
      L_79:
        if (if-eqz(v13)) goto L_7f;
      L_7f:
      L_81:
        if (if-eqz(v14)) goto L_87;
      L_87:
      L_89:
        if (if-eqz(v15)) goto L_90;
      L_90:
      L_92:
        if (if-eqz(p16)) goto L_bc;
      L_9b:
      L_bc:
      L_bf:
        new StackComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return StackComponent.$childSerializers;
    }

    public static void getBackgroundColor$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(StackComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, v2, components);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_14;
      L_14:
        if (if-eqz(visible)) goto L_1f;
      L_18:
        p1.A(p2, 1, z30.a, visible);
      L_1f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_26;
      L_26:
        new Dimension$Vertical(HorizontalAlignment.CENTER, FlexDistribution.START);
        Intrinsics.c(dimension, new Dimension$Vertical(..));
        if (if-nez(Intrinsics.c(..))) goto L_41;
      L_37:
        p1.V(p2, 2, new Dimension$Vertical(..), dimension);
      L_41:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_48;
      L_48:
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
        Intrinsics.c(size, new Size(..));
        if (if-nez(Intrinsics.c(..))) goto L_65;
      L_5d:
        p1.V(p2, 3, Size$$serializer.INSTANCE, size);
      L_65:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_6c;
      L_6c:
        if (if-eqz(spacing)) goto L_78;
      L_70:
        p1.A(p2, 4, lx1.a, spacing);
      L_78:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7f;
      L_7f:
        if (if-eqz(backgroundColor)) goto L_8b;
      L_83:
        p1.A(p2, 5, ColorScheme$$serializer.INSTANCE, backgroundColor);
      L_8b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_92;
      L_92:
        if (if-eqz(background)) goto L_9e;
      L_96:
        p1.A(p2, 6, BackgroundDeserializer.INSTANCE, background);
      L_9e:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_a5;
      L_a5:
        Padding.Companion.getZero();
        Intrinsics.c(padding, Padding$Companion.getZero(..));
        if (if-nez(Intrinsics.c(..))) goto L_bb;
      L_b3:
        p1.V(p2, 7, Padding$$serializer.INSTANCE, padding);
      L_bb:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_c2;
      L_c2:
        Padding.Companion.getZero();
        Intrinsics.c(margin, Padding$Companion.getZero(..));
        if (if-nez(Intrinsics.c(..))) goto L_d9;
      L_d0:
        p1.V(p2, 8, Padding$$serializer.INSTANCE, margin);
      L_d9:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_e0;
      L_e0:
        if (if-eqz(shape)) goto L_ed;
      L_e4:
        p1.A(p2, 9, ShapeDeserializer.INSTANCE, shape);
      L_ed:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f4;
      L_f4:
        if (if-eqz(border)) goto L_101;
      L_f8:
        p1.A(p2, 10, Border$$serializer.INSTANCE, border);
      L_101:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_108;
      L_108:
        if (if-eqz(shadow)) goto L_115;
      L_10c:
        p1.A(p2, 11, Shadow$$serializer.INSTANCE, shadow);
      L_115:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_11c;
      L_11c:
        if (if-eqz(badge)) goto L_129;
      L_120:
        p1.A(p2, 12, Badge$$serializer.INSTANCE, badge);
      L_129:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_130;
      L_130:
        if (if-eqz(overflow)) goto L_13d;
      L_134:
        p1.A(p2, 13, StackOverflowDeserializer.INSTANCE, overflow);
      L_13d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_144;
      L_144:
        Intrinsics.c(overrides, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_159;
      L_14e:
        p1.V(p2, 14, StackComponent.$childSerializers, overrides);
      L_159:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_160;
      L_160:
        if (if-eqz(name)) goto L_16d;
      L_164:
        p1.A(p2, 15, bw5.a, name);
      L_16d:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(components, components);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(dimension, dimension);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(spacing, spacing);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(backgroundColor, backgroundColor);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(background, background);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_6f;
        return 0;
      L_6f:
        Intrinsics.c(shape, shape);
        if (if-nez(Intrinsics.c(..))) goto L_7a;
        return 0;
      L_7a:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_85;
        return 0;
      L_85:
        Intrinsics.c(shadow, shadow);
        if (if-nez(Intrinsics.c(..))) goto L_90;
        return 0;
      L_90:
        Intrinsics.c(badge, badge);
        if (if-nez(Intrinsics.c(..))) goto L_9b;
        return 0;
      L_9b:
        if (if-eq(overflow, overflow)) goto L_a2;
        return 0;
      L_a2:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_ad;
        return 0;
      L_ad:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_b8;
        return 0;
      L_b8:
        return 1;
    }

    public final Background getBackground() {
        return background;
    }

    public final ColorScheme getBackgroundColor() {
        return backgroundColor;
    }

    public final Badge getBadge() {
        return badge;
    }

    public final Border getBorder() {
        return border;
    }

    public final List getComponents() {
        return components;
    }

    public final Dimension getDimension() {
        return dimension;
    }

    public final Padding getMargin() {
        return margin;
    }

    public final String getName() {
        return name;
    }

    public final StackComponent$Overflow getOverflow() {
        return overflow;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final Padding getPadding() {
        return padding;
    }

    public final Shadow getShadow() {
        return shadow;
    }

    public final Shape getShape() {
        return shape;
    }

    public final Size getSize() {
        return size;
    }

    public final Float getSpacing() {
        return spacing;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        components.hashCode();
        if (if-nez(visible)) goto L_10;
      L_10:
        0.hashCode();
      L_14:
        dimension.hashCode();
        size.hashCode();
        if (if-nez(spacing)) goto L_2c;
      L_2c:
        0.hashCode();
      L_30:
        if (if-nez(backgroundColor)) goto L_38;
      L_38:
        0.hashCode();
      L_3c:
        if (if-nez(background)) goto L_44;
      L_44:
        0.hashCode();
      L_48:
        padding.hashCode();
        margin.hashCode();
        if (if-nez(shape)) goto L_60;
      L_60:
        0.hashCode();
      L_64:
        if (if-nez(border)) goto L_6c;
      L_6c:
        0.hashCode();
      L_70:
        if (if-nez(shadow)) goto L_78;
      L_78:
        0.hashCode();
      L_7c:
        if (if-nez(badge)) goto L_84;
      L_84:
        0.hashCode();
      L_88:
        if (if-nez(overflow)) goto L_90;
      L_90:
        0.hashCode();
      L_94:
        xp5.d(Padding.hashCode(..), 31, overrides);
        if (if-nez(name)) goto L_a1;
      L_a1:
        name.hashCode();
      L_a5:
        return xp5.d(..);
    }

    public String toString() {
        new StringBuilder("StackComponent(components=");
        new StringBuilder(..).append(components);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", dimension=");
        new StringBuilder(..).append(dimension);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", spacing=");
        new StringBuilder(..).append(spacing);
        new StringBuilder(..).append(", backgroundColor=");
        new StringBuilder(..).append(backgroundColor);
        new StringBuilder(..).append(", background=");
        new StringBuilder(..).append(background);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", shape=");
        new StringBuilder(..).append(shape);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", shadow=");
        new StringBuilder(..).append(shadow);
        new StringBuilder(..).append(", badge=");
        new StringBuilder(..).append(badge);
        new StringBuilder(..).append(", overflow=");
        new StringBuilder(..).append(overflow);
        new StringBuilder(..).append(", overrides=");
        new StringBuilder(..).append(overrides);
        new StringBuilder(..).append(", name=");
        sx2.r(new StringBuilder(..), name, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.StackOverflowDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class StackOverflowDeserializer extends EnumDeserializerWithDefault {
    public static final StackOverflowDeserializer INSTANCE;

    static <clinit>() {
        new StackOverflowDeserializer();
        INSTANCE = new StackOverflowDeserializer(..);
        return;
    }

    private StackOverflowDeserializer() {
        new EnumDeserializerWithDefault(StackComponent$Overflow.NONE, 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.StickyFooterComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class StickyFooterComponent {
    public static final StickyFooterComponent$Companion Companion;
    private final StackComponent stack;

    static <clinit>() {
        new StickyFooterComponent$Companion(0);
        Companion = new StickyFooterComponent$Companion(..);
        return;
    }

    public StickyFooterComponent(int p0, StackComponent p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        stack = p1;
        return;
      L_b:
        StickyFooterComponent$$serializer.getDescriptor();
        de4.H(p0, 1, StickyFooterComponent$$serializer.getDescriptor(..));
        throw 0;
    }

    public StickyFooterComponent(StackComponent p0) {
        p0.getClass();
        new Object();
        stack = p0;
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(StickyFooterComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, StackComponent$$serializer.INSTANCE, stack);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(stack, stack);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final StackComponent getStack() {
        return stack;
    }

    public int hashCode() {
        stack.hashCode();
        return StackComponent.hashCode(..);
    }

    public String toString() {
        new StringBuilder("StickyFooterComponent(stack=");
        new StringBuilder(..).append(stack);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabControlButtonComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabControlButtonComponent {
    public static final TabControlButtonComponent$Companion Companion;
    private final String name;
    private final StackComponent stack;
    private final String tabId;
    private final int tabIndex;

    static <clinit>() {
        new TabControlButtonComponent$Companion(0);
        Companion = new TabControlButtonComponent$Companion(..);
        return;
    }

    public TabControlButtonComponent(int p0, int p1, String p2, StackComponent p3, String p4, ih5 p5) {
        if (if-ne(7, p5)) goto L_19;
        new Object();
        tabIndex = p1;
        tabId = p2;
        stack = p3;
        if (if-nez(p0)) goto L_16;
        name = 0;
        return;
      L_16:
        name = p4;
        return;
      L_19:
        TabControlButtonComponent$$serializer.getDescriptor();
        de4.H(p0, 7, TabControlButtonComponent$$serializer.getDescriptor(..));
        throw 0;
    }

    public TabControlButtonComponent(int p0, String p1, StackComponent p2, String p3) {
        p1.getClass();
        p2.getClass();
        new Object();
        tabIndex = p0;
        tabId = p1;
        stack = p2;
        name = p3;
        return;
    }

    public TabControlButtonComponent(int p0, String p1, StackComponent p2, String p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        new TabControlButtonComponent(p0, p1, p2, 0);
        return;
    }

    public static void getTabId$annotations() {
        return;
    }

    public static void getTabIndex$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(TabControlButtonComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.N(0, tabIndex, p2);
        p1.U(p2, 1, tabId);
        p1.V(p2, 2, StackComponent$$serializer.INSTANCE, stack);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1b;
      L_1b:
        if (if-eqz(name)) goto L_27;
      L_1f:
        p1.A(p2, 3, bw5.a, name);
      L_27:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(tabIndex, tabIndex)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(tabId, tabId);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(stack, stack);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        return 1;
    }

    public final String getName() {
        return name;
    }

    public final StackComponent getStack() {
        return stack;
    }

    public final String getTabId() {
        return tabId;
    }

    public final int getTabIndex() {
        return tabIndex;
    }

    public int hashCode() {
        xp5.f(tabIndex, tabId, 31);
        stack.hashCode();
        if (if-nez(name)) goto L_19;
      L_19:
        0.hashCode();
      L_1d:
        return StackComponent.hashCode(..);
    }

    public String toString() {
        new StringBuilder("TabControlButtonComponent(tabIndex=");
        new StringBuilder(..).append(tabIndex);
        new StringBuilder(..).append(", tabId=");
        new StringBuilder(..).append(tabId);
        new StringBuilder(..).append(", stack=");
        new StringBuilder(..).append(stack);
        new StringBuilder(..).append(", name=");
        sx2.r(new StringBuilder(..), name, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabControlComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabControlComponent {
    private static final y63 $cachedSerializer$delegate;
    public static final TabControlComponent INSTANCE;

    static <clinit>() {
        new TabControlComponent();
        INSTANCE = new TabControlComponent(..);
        a.a(LazyThreadSafetyMode.e, TabControlComponent$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private TabControlComponent() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        TabControlComponent.get$cachedSerializer();
        return TabControlComponent.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabControlToggleComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabControlToggleComponent {
    public static final TabControlToggleComponent$Companion Companion;
    private final boolean defaultValue;
    private final String name;
    private final ColorScheme thumbColorOff;
    private final ColorScheme thumbColorOn;
    private final ColorScheme trackColorOff;
    private final ColorScheme trackColorOn;

    static <clinit>() {
        new TabControlToggleComponent$Companion(0);
        Companion = new TabControlToggleComponent$Companion(..);
        return;
    }

    public TabControlToggleComponent(int p0, boolean p1, String p2, ColorScheme p3, ColorScheme p4, ColorScheme p5, ColorScheme p6, ih5 p7) {
        if (if-ne(61, p7)) goto L_1e;
        new Object();
        defaultValue = p1;
        if (if-nez(p0)) goto L_13;
        name = 0;
      L_13:
        name = p2;
      L_15:
        thumbColorOn = p3;
        thumbColorOff = p4;
        trackColorOn = p5;
        trackColorOff = p6;
        return;
      L_1e:
        TabControlToggleComponent$$serializer.getDescriptor();
        de4.H(p0, 61, TabControlToggleComponent$$serializer.getDescriptor(..));
        throw 0;
    }

    public TabControlToggleComponent(boolean p0, String p1, ColorScheme p2, ColorScheme p3, ColorScheme p4, ColorScheme p5) {
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new Object();
        defaultValue = p0;
        name = p1;
        thumbColorOn = p2;
        thumbColorOff = p3;
        trackColorOn = p4;
        trackColorOff = p5;
        return;
    }

    public TabControlToggleComponent(boolean p0, String p1, ColorScheme p2, ColorScheme p3, ColorScheme p4, ColorScheme p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p6)) goto L_5;
      L_5:
        new TabControlToggleComponent(p0, 0, p2, p3, p4, p5);
        return;
    }

    public static void getDefaultValue$annotations() {
        return;
    }

    public static void getThumbColorOff$annotations() {
        return;
    }

    public static void getThumbColorOn$annotations() {
        return;
    }

    public static void getTrackColorOff$annotations() {
        return;
    }

    public static void getTrackColorOn$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(TabControlToggleComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.T(p2, 0, defaultValue);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_d;
      L_d:
        if (if-eqz(name)) goto L_19;
      L_11:
        p1.A(p2, 1, bw5.a, name);
      L_19:
        p1.V(p2, 2, ColorScheme$$serializer.INSTANCE, thumbColorOn);
        p1.V(p2, 3, ColorScheme$$serializer.INSTANCE, thumbColorOff);
        p1.V(p2, 4, ColorScheme$$serializer.INSTANCE, trackColorOn);
        p1.V(p2, 5, ColorScheme$$serializer.INSTANCE, trackColorOff);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(defaultValue, defaultValue)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(thumbColorOn, thumbColorOn);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(thumbColorOff, thumbColorOff);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(trackColorOn, trackColorOn);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(trackColorOff, trackColorOff);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        return 1;
    }

    public final boolean getDefaultValue() {
        return defaultValue;
    }

    public final String getName() {
        return name;
    }

    public final ColorScheme getThumbColorOff() {
        return thumbColorOff;
    }

    public final ColorScheme getThumbColorOn() {
        return thumbColorOn;
    }

    public final ColorScheme getTrackColorOff() {
        return trackColorOff;
    }

    public final ColorScheme getTrackColorOn() {
        return trackColorOn;
    }

    public int hashCode() {
        Boolean.hashCode(defaultValue);
        if (if-nez(name)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        thumbColorOn.hashCode();
        thumbColorOff.hashCode();
        trackColorOn.hashCode();
        trackColorOff.hashCode();
        return ColorScheme.hashCode(..);
    }

    public String toString() {
        new StringBuilder("TabControlToggleComponent(defaultValue=");
        new StringBuilder(..).append(defaultValue);
        new StringBuilder(..).append(", name=");
        new StringBuilder(..).append(name);
        new StringBuilder(..).append(", thumbColorOn=");
        new StringBuilder(..).append(thumbColorOn);
        new StringBuilder(..).append(", thumbColorOff=");
        new StringBuilder(..).append(thumbColorOff);
        new StringBuilder(..).append(", trackColorOn=");
        new StringBuilder(..).append(trackColorOn);
        new StringBuilder(..).append(", trackColorOff=");
        new StringBuilder(..).append(trackColorOff);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabsComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabsComponent {
    private static final KSerializer[] $childSerializers;
    public static final TabsComponent$Companion Companion;
    private final Background background;
    private final ColorScheme backgroundColor;
    private final Border border;
    private final TabsComponent$TabControl control;
    private final String defaultTabId;
    private final Padding margin;
    private final String name;
    private final List overrides;
    private final Padding padding;
    private final Shadow shadow;
    private final Shape shape;
    private final Size size;
    private final List stateUpdates;
    private final List tabs;
    private final Boolean visible;

    static <clinit>() {
        new TabsComponent$Companion(0);
        Companion = new TabsComponent$Companion(..);
        f35.a.getOrCreateKotlinClass(TabsComponent$TabControl.class);
        f35.a.getOrCreateKotlinClass(TabsComponent$TabControl$Buttons.class);
        f35.a.getOrCreateKotlinClass(TabsComponent$TabControl$Toggle.class);
        new ke5("com.revenuecat.purchases.paywalls.components.TabsComponent.TabControl", g35.getOrCreateKotlinClass(..), TabsComponent$TabControl$Toggle.class, v6, v7);
        new ep(TabsComponent$Tab$$serializer.INSTANCE, 0);
        ComponentOverride.Companion.serializer(PartialTabsComponent$$serializer.INSTANCE);
        new ep(ComponentOverride$Companion.serializer(..), 0);
        new ep(StateUpdateSerializer.INSTANCE, 0);
        $childSerializers = 15;
        return;
    }

    public TabsComponent(int p0, String p1, Boolean p2, Size p3, Padding p4, Padding p5, ColorScheme p6, Background p7, Shape p8, Border p9, Shadow p10, TabsComponent$TabControl p11, List p12, String p13, List p14, List p15, ih5 p16) {
        if (if-ne(3072, v0)) goto L_a6;
        new Object();
        if (if-nez(v0)) goto L_11;
        name = 0;
      L_11:
        name = p1;
      L_13:
        if (if-nez(p1)) goto L_1a;
        visible = 0;
      L_1a:
        visible = p2;
      L_1c:
        if (if-nez(p1)) goto L_30;
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
        size = new Size(..);
      L_30:
        size = new SizeConstraint$Fit(..);
      L_32:
        if (if-nez(new Size(..))) goto L_3f;
        Padding.Companion.getZero();
        padding = Padding$Companion.getZero(..);
      L_3f:
        padding = p4;
      L_41:
        if (if-nez(Padding$Companion.getZero(..))) goto L_4e;
        Padding.Companion.getZero();
        margin = Padding$Companion.getZero(..);
      L_4e:
        margin = p5;
      L_50:
        if (if-nez(Padding$Companion.getZero(..))) goto L_57;
        backgroundColor = 0;
      L_57:
        backgroundColor = p6;
      L_59:
        if (if-nez(Padding$Companion.getZero(..))) goto L_60;
        background = 0;
      L_60:
        background = p7;
      L_62:
        if (if-nez(Padding$Companion.getZero(..))) goto L_69;
        shape = 0;
      L_69:
        shape = p8;
      L_6b:
        if (if-nez(Padding$Companion.getZero(..))) goto L_72;
        border = 0;
      L_72:
        border = p9;
      L_74:
        if (if-nez(Padding$Companion.getZero(..))) goto L_7b;
        shadow = 0;
      L_7b:
        shadow = p10;
      L_7d:
        control = p11;
        tabs = p12;
        if (if-nez(p12)) goto L_8a;
        defaultTabId = 0;
      L_8a:
        defaultTabId = p13;
      L_8e:
        if (if-nez(p13)) goto L_97;
      L_94:
        overrides = EmptyList.d;
      L_97:
      L_9a:
        if (if-nez(p0)) goto L_a1;
        stateUpdates = 0;
        return;
      L_a1:
        stateUpdates = p15;
        return;
      L_a6:
        TabsComponent$$serializer.INSTANCE.getDescriptor();
        de4.H(p15, 3072, TabsComponent$$serializer.getDescriptor(..));
        throw 0;
    }

    public TabsComponent(String p0, Boolean p1, Size p2, Padding p3, Padding p4, ColorScheme p5, Background p6, Shape p7, Border p8, Shadow p9, TabsComponent$TabControl p10, List p11, String p12, List p13, List p14) {
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p10.getClass();
        p11.getClass();
        p13.getClass();
        new Object();
        name = p0;
        visible = p1;
        size = p2;
        padding = p3;
        margin = p4;
        backgroundColor = p5;
        background = p6;
        shape = p7;
        border = p8;
        shadow = p9;
        control = p10;
        tabs = p11;
        defaultTabId = p12;
        overrides = p13;
        stateUpdates = p14;
        return;
    }

    public TabsComponent(String p0, Boolean p1, Size p2, Padding p3, Padding p4, ColorScheme p5, Background p6, Shape p7, Border p8, Shadow p9, TabsComponent$TabControl p10, List p11, String p12, List p13, List p14, int p15, DefaultConstructorMarker p16) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(v1)) goto L_11;
      L_11:
      L_13:
        if (if-eqz(v1)) goto L_26;
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
      L_26:
      L_28:
        if (if-eqz(new Size(..))) goto L_34;
        Padding.Companion.getZero();
      L_34:
      L_36:
        if (if-eqz(Padding$Companion.getZero(..))) goto L_42;
        Padding.Companion.getZero();
      L_42:
      L_44:
        if (if-eqz(Padding$Companion.getZero(..))) goto L_4a;
      L_4a:
      L_4c:
        if (if-eqz(Padding$Companion.getZero(..))) goto L_52;
      L_52:
      L_54:
        if (if-eqz(Padding$Companion.getZero(..))) goto L_5a;
      L_5a:
      L_5c:
        if (if-eqz(Padding$Companion.getZero(..))) goto L_62;
      L_62:
      L_64:
        if (if-eqz(Padding$Companion.getZero(..))) goto L_6a;
      L_6a:
      L_6c:
        if (if-eqz(Padding$Companion.getZero(..))) goto L_73;
      L_73:
      L_75:
        if (if-eqz(Padding$Companion.getZero(..))) goto L_7e;
      L_7e:
      L_80:
        if (if-eqz(p15)) goto L_8d;
      L_86:
      L_8d:
      L_90:
        new TabsComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return TabsComponent.$childSerializers;
    }

    public static void getBackgroundColor$annotations() {
        return;
    }

    public static void getDefaultTabId$annotations() {
        return;
    }

    public static void getStateUpdates$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(TabsComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_9;
      L_9:
        if (if-eqz(name)) goto L_15;
      L_d:
        p1.A(p2, 0, bw5.a, name);
      L_15:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1d;
      L_1d:
        if (if-eqz(visible)) goto L_28;
      L_21:
        p1.A(p2, 1, z30.a, visible);
      L_28:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2f;
      L_2f:
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
        Intrinsics.c(size, new Size(..));
        if (if-nez(Intrinsics.c(..))) goto L_4c;
      L_44:
        p1.V(p2, 2, Size$$serializer.INSTANCE, size);
      L_4c:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_53;
      L_53:
        Padding.Companion.getZero();
        Intrinsics.c(padding, Padding$Companion.getZero(..));
        if (if-nez(Intrinsics.c(..))) goto L_69;
      L_61:
        p1.V(p2, 3, Padding$$serializer.INSTANCE, padding);
      L_69:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_70;
      L_70:
        Padding.Companion.getZero();
        Intrinsics.c(margin, Padding$Companion.getZero(..));
        if (if-nez(Intrinsics.c(..))) goto L_86;
      L_7e:
        p1.V(p2, 4, Padding$$serializer.INSTANCE, margin);
      L_86:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_8d;
      L_8d:
        if (if-eqz(backgroundColor)) goto L_99;
      L_91:
        p1.A(p2, 5, ColorScheme$$serializer.INSTANCE, backgroundColor);
      L_99:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_a0;
      L_a0:
        if (if-eqz(background)) goto L_ac;
      L_a4:
        p1.A(p2, 6, BackgroundDeserializer.INSTANCE, background);
      L_ac:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_b3;
      L_b3:
        if (if-eqz(shape)) goto L_bf;
      L_b7:
        p1.A(p2, 7, ShapeDeserializer.INSTANCE, shape);
      L_bf:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_c6;
      L_c6:
        if (if-eqz(border)) goto L_d3;
      L_ca:
        p1.A(p2, 8, Border$$serializer.INSTANCE, border);
      L_d3:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_da;
      L_da:
        if (if-eqz(shadow)) goto L_e7;
      L_de:
        p1.A(p2, 9, Shadow$$serializer.INSTANCE, shadow);
      L_e7:
        p1.V(p2, 10, shadow, control);
        p1.V(p2, 11, shadow, tabs);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_104;
      L_104:
        if (if-eqz(defaultTabId)) goto L_111;
      L_108:
        p1.A(p2, 12, bw5.a, defaultTabId);
      L_111:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_118;
      L_118:
        Intrinsics.c(overrides, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_12d;
      L_122:
        p1.V(p2, 13, EmptyList.d, overrides);
      L_12d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_134;
      L_134:
        if (if-eqz(stateUpdates)) goto L_143;
      L_138:
        p1.A(p2, 14, TabsComponent.$childSerializers, stateUpdates);
      L_143:
        return;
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
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(backgroundColor, backgroundColor);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(background, background);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(shape, shape);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_6f;
        return 0;
      L_6f:
        Intrinsics.c(shadow, shadow);
        if (if-nez(Intrinsics.c(..))) goto L_7a;
        return 0;
      L_7a:
        Intrinsics.c(control, control);
        if (if-nez(Intrinsics.c(..))) goto L_85;
        return 0;
      L_85:
        Intrinsics.c(tabs, tabs);
        if (if-nez(Intrinsics.c(..))) goto L_90;
        return 0;
      L_90:
        Intrinsics.c(defaultTabId, defaultTabId);
        if (if-nez(Intrinsics.c(..))) goto L_9b;
        return 0;
      L_9b:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_a6;
        return 0;
      L_a6:
        Intrinsics.c(stateUpdates, stateUpdates);
        if (if-nez(Intrinsics.c(..))) goto L_b1;
        return 0;
      L_b1:
        return 1;
    }

    public final Background getBackground() {
        return background;
    }

    public final ColorScheme getBackgroundColor() {
        return backgroundColor;
    }

    public final Border getBorder() {
        return border;
    }

    public final TabsComponent$TabControl getControl() {
        return control;
    }

    public final String getDefaultTabId() {
        return defaultTabId;
    }

    public final Padding getMargin() {
        return margin;
    }

    public final String getName() {
        return name;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final Padding getPadding() {
        return padding;
    }

    public final Shadow getShadow() {
        return shadow;
    }

    public final Shape getShape() {
        return shape;
    }

    public final Size getSize() {
        return size;
    }

    public final List getStateUpdates() {
        return stateUpdates;
    }

    public final List getTabs() {
        return tabs;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        if (if-nez(name)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(visible)) goto L_14;
      L_14:
        0.hashCode();
      L_18:
        size.hashCode();
        padding.hashCode();
        margin.hashCode();
        if (if-nez(backgroundColor)) goto L_38;
      L_38:
        0.hashCode();
      L_3c:
        if (if-nez(background)) goto L_44;
      L_44:
        0.hashCode();
      L_48:
        if (if-nez(shape)) goto L_50;
      L_50:
        0.hashCode();
      L_54:
        if (if-nez(border)) goto L_5c;
      L_5c:
        0.hashCode();
      L_60:
        if (if-nez(shadow)) goto L_68;
      L_68:
        0.hashCode();
      L_6c:
        control.hashCode();
        xp5.d(Object.hashCode(..), 31, tabs);
        if (if-nez(defaultTabId)) goto L_82;
      L_82:
        0.hashCode();
      L_86:
        xp5.d(xp5.d(..), 31, overrides);
        if (if-nez(stateUpdates)) goto L_93;
      L_93:
        stateUpdates.hashCode();
      L_97:
        return xp5.d(..);
    }

    public String toString() {
        new StringBuilder("TabsComponent(name=");
        new StringBuilder(..).append(name);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", backgroundColor=");
        new StringBuilder(..).append(backgroundColor);
        new StringBuilder(..).append(", background=");
        new StringBuilder(..).append(background);
        new StringBuilder(..).append(", shape=");
        new StringBuilder(..).append(shape);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", shadow=");
        new StringBuilder(..).append(shadow);
        new StringBuilder(..).append(", control=");
        new StringBuilder(..).append(control);
        new StringBuilder(..).append(", tabs=");
        new StringBuilder(..).append(tabs);
        new StringBuilder(..).append(", defaultTabId=");
        new StringBuilder(..).append(defaultTabId);
        new StringBuilder(..).append(", overrides=");
        new StringBuilder(..).append(overrides);
        new StringBuilder(..).append(", stateUpdates=");
        db0.q(new StringBuilder(..), stateUpdates, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TextComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TextComponent {
    private static final KSerializer[] $childSerializers;
    public static final TextComponent$Companion Companion;
    private final ColorScheme backgroundColor;
    private final ColorScheme color;
    private final String fontName;
    private final int fontSize;
    private final FontWeight fontWeight;
    private final Integer fontWeightInt;
    private final HorizontalAlignment horizontalAlignment;
    private final Padding margin;
    private final String name;
    private final List overrides;
    private final Padding padding;
    private final Size size;
    private final String text;
    private final Boolean visible;

    static <clinit>() {
        new TextComponent$Companion(0);
        Companion = new TextComponent$Companion(..);
        ComponentOverride.Companion.serializer(PartialTextComponent$$serializer.INSTANCE);
        new ep(ComponentOverride$Companion.serializer(..), 0);
        $childSerializers = 14;
        return;
    }

    private TextComponent(int p0, String p1, ColorScheme p2, Boolean p3, ColorScheme p4, String p5, FontWeight p6, Integer p7, int p8, HorizontalAlignment p9, Size p10, Padding p11, Padding p12, List p13, String p14, ih5 p15) {
        if (if-ne(3, v0)) goto L_9f;
        new Object();
        text = p1;
        color = p2;
        if (if-nez(p1)) goto L_14;
        visible = 0;
      L_14:
        visible = p3;
      L_16:
        if (if-nez(p1)) goto L_1d;
        backgroundColor = 0;
      L_1d:
        backgroundColor = p4;
      L_1f:
        if (if-nez(p1)) goto L_26;
        fontName = 0;
      L_26:
        fontName = p5;
      L_28:
        if (if-nez(p1)) goto L_31;
        fontWeight = FontWeight.REGULAR;
      L_31:
        fontWeight = p6;
      L_33:
        if (if-nez(FontWeight.REGULAR)) goto L_3a;
        fontWeightInt = 0;
      L_3a:
        fontWeightInt = p7;
      L_3c:
        if (if-nez(FontWeight.REGULAR)) goto L_45;
        fontSize = 15;
      L_45:
        fontSize = p8;
      L_47:
        if (if-nez(15)) goto L_50;
        horizontalAlignment = HorizontalAlignment.CENTER;
      L_50:
        horizontalAlignment = p9;
      L_52:
        if (if-nez(HorizontalAlignment.CENTER)) goto L_66;
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
        size = new Size(..);
      L_66:
        size = p10;
      L_68:
        if (if-nez(new Size(..))) goto L_75;
        Padding.Companion.getZero();
        padding = Padding$Companion.getZero(..);
      L_75:
        padding = p11;
      L_77:
        if (if-nez(Padding$Companion.getZero(..))) goto L_84;
        Padding.Companion.getZero();
      L_81:
        margin = Padding$Companion.getZero(..);
      L_84:
      L_87:
        if (if-nez(p12)) goto L_90;
      L_8d:
        overrides = EmptyList.d;
      L_90:
      L_93:
        if (if-nez(p0)) goto L_9a;
        name = 0;
        return;
      L_9a:
        name = p14;
        return;
      L_9f:
        TextComponent$$serializer.INSTANCE.getDescriptor();
        de4.H(p14, 3, TextComponent$$serializer.getDescriptor(..));
        throw 0;
    }

    public TextComponent(int p0, String p1, ColorScheme p2, Boolean p3, ColorScheme p4, String p5, FontWeight p6, Integer p7, int p8, HorizontalAlignment p9, Size p10, Padding p11, Padding p12, List p13, String p14, ih5 p15, DefaultConstructorMarker p16) {
        new TextComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    private TextComponent(String p0, ColorScheme p1, Boolean p2, ColorScheme p3, String p4, FontWeight p5, Integer p6, int p7, HorizontalAlignment p8, Size p9, Padding p10, Padding p11, List p12, String p13) {
        p0.getClass();
        p1.getClass();
        p5.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        p11.getClass();
        p12.getClass();
        new Object();
        text = p0;
        color = p1;
        visible = p2;
        backgroundColor = p3;
        fontName = p4;
        fontWeight = p5;
        fontWeightInt = p6;
        fontSize = p7;
        horizontalAlignment = p8;
        size = p9;
        padding = p10;
        margin = p11;
        overrides = p12;
        name = p13;
        return;
    }

    public TextComponent(String p0, ColorScheme p1, Boolean p2, ColorScheme p3, String p4, FontWeight p5, Integer p6, int p7, HorizontalAlignment p8, Size p9, Padding p10, Padding p11, List p12, String p13, int p14, DefaultConstructorMarker p15) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(v1)) goto L_11;
      L_11:
      L_13:
        if (if-eqz(v1)) goto L_19;
      L_19:
      L_1b:
        if (if-eqz(v1)) goto L_23;
      L_23:
      L_25:
        if (if-eqz(FontWeight.REGULAR)) goto L_2b;
      L_2b:
      L_2d:
        if (if-eqz(FontWeight.REGULAR)) goto L_35;
      L_35:
      L_37:
        if (if-eqz(15)) goto L_3f;
      L_3f:
      L_41:
        if (if-eqz(HorizontalAlignment.CENTER)) goto L_54;
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
      L_54:
      L_56:
        if (if-eqz(new Size(..))) goto L_62;
        Padding.Companion.getZero();
      L_62:
      L_64:
        if (if-eqz(Padding$Companion.getZero(..))) goto L_70;
        Padding.Companion.getZero();
      L_70:
      L_72:
        if (if-eqz(Padding$Companion.getZero(..))) goto L_7b;
      L_7b:
      L_7d:
        if (if-eqz(p14)) goto L_84;
      L_84:
      L_86:
        new TextComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, 0);
        return;
    }

    public TextComponent(String p0, ColorScheme p1, Boolean p2, ColorScheme p3, String p4, FontWeight p5, Integer p6, int p7, HorizontalAlignment p8, Size p9, Padding p10, Padding p11, List p12, String p13, DefaultConstructorMarker p14) {
        new TextComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return TextComponent.$childSerializers;
    }

    public static void getBackgroundColor$annotations() {
        return;
    }

    public static void getFontName-ARcRonI$annotations() {
        return;
    }

    public static void getFontSize$annotations() {
        return;
    }

    public static void getFontWeight$annotations() {
        return;
    }

    public static void getFontWeightInt$annotations() {
        return;
    }

    public static void getHorizontalAlignment$annotations() {
        return;
    }

    public static void getText-z7Tp-4o$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(TextComponent p0, lp0 p1, SerialDescriptor p2) {
        LocalizationKey.box-impl(text);
        p1.V(p2, 0, LocalizationKey$$serializer.INSTANCE, LocalizationKey.box-impl(..));
        p1.V(p2, 1, ColorScheme$$serializer.INSTANCE, color);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1d;
      L_1d:
        if (if-eqz(visible)) goto L_29;
      L_21:
        p1.A(p2, 2, z30.a, visible);
      L_29:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_30;
      L_30:
        if (if-eqz(backgroundColor)) goto L_3a;
      L_34:
        p1.A(p2, 3, ColorScheme$$serializer.INSTANCE, backgroundColor);
      L_3a:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_42;
      L_42:
        if (if-eqz(fontName)) goto L_56;
      L_46:
        if (if-eqz(fontName)) goto L_51;
        FontAlias.box-impl(fontName);
      L_51:
      L_52:
        p1.A(p2, 4, FontAlias$$serializer.INSTANCE, 0);
      L_56:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_5d;
      L_5d:
        if (if-eq(fontWeight, FontWeight.REGULAR)) goto L_6b;
      L_63:
        p1.V(p2, 5, FontWeightDeserializer.INSTANCE, fontWeight);
      L_6b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_72;
      L_72:
        if (if-eqz(fontWeightInt)) goto L_7e;
      L_76:
        p1.A(p2, 6, cq2.a, fontWeightInt);
      L_7e:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_85;
      L_85:
        if (if-eq(fontSize, 15)) goto L_97;
      L_8b:
        Integer.valueOf(fontSize);
        p1.V(p2, 7, FontSizeSerializer.INSTANCE, Integer.valueOf(..));
      L_97:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_9e;
      L_9e:
        if (if-eq(horizontalAlignment, HorizontalAlignment.CENTER)) goto L_ad;
      L_a4:
        p1.V(p2, 8, HorizontalAlignmentDeserializer.INSTANCE, horizontalAlignment);
      L_ad:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_b4;
      L_b4:
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
        Intrinsics.c(size, new Size(..));
        if (if-nez(Intrinsics.c(..))) goto L_d1;
      L_c8:
        p1.V(p2, 9, Size$$serializer.INSTANCE, size);
      L_d1:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_d8;
      L_d8:
        Padding.Companion.getZero();
        Intrinsics.c(padding, Padding$Companion.getZero(..));
        if (if-nez(Intrinsics.c(..))) goto L_ef;
      L_e6:
        p1.V(p2, 10, Padding$$serializer.INSTANCE, padding);
      L_ef:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f6;
      L_f6:
        Padding.Companion.getZero();
        Intrinsics.c(margin, Padding$Companion.getZero(..));
        if (if-nez(Intrinsics.c(..))) goto L_10d;
      L_104:
        p1.V(p2, 11, Padding$$serializer.INSTANCE, margin);
      L_10d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_114;
      L_114:
        Intrinsics.c(overrides, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_129;
      L_11e:
        p1.V(p2, 12, TextComponent.$childSerializers, overrides);
      L_129:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_130;
      L_130:
        if (if-eqz(name)) goto L_13d;
      L_134:
        p1.A(p2, 13, bw5.a, name);
      L_13d:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        LocalizationKey.equals-impl0(text, text);
        if (if-nez(LocalizationKey.equals-impl0(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(color, color);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(backgroundColor, backgroundColor);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        if (if-nez(fontName)) goto L_44;
        if (if-nez(fontName)) goto L_42;
      L_42:
      L_44:
        if (if-nez(fontName)) goto L_47;
      L_47:
        FontAlias.equals-impl0(0, fontName);
      L_4b:
        if (if-nez(FontAlias.equals-impl0(..))) goto L_4e;
        return 0;
      L_4e:
        if (if-eq(fontWeight, fontWeight)) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(fontWeightInt, fontWeightInt);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        if (if-eq(fontSize, fontSize)) goto L_67;
        return 0;
      L_67:
        if (if-eq(horizontalAlignment, horizontalAlignment)) goto L_6e;
        return 0;
      L_6e:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_79;
        return 0;
      L_79:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_84;
        return 0;
      L_84:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_8f;
        return 0;
      L_8f:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_9a;
        return 0;
      L_9a:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_a5;
        return 0;
      L_a5:
        return 1;
    }

    public final ColorScheme getBackgroundColor() {
        return backgroundColor;
    }

    public final ColorScheme getColor() {
        return color;
    }

    public final String getFontName-ARcRonI() {
        return fontName;
    }

    public final int getFontSize() {
        return fontSize;
    }

    public final FontWeight getFontWeight() {
        return fontWeight;
    }

    public final Integer getFontWeightInt() {
        return fontWeightInt;
    }

    public final HorizontalAlignment getHorizontalAlignment() {
        return horizontalAlignment;
    }

    public final Padding getMargin() {
        return margin;
    }

    public final String getName() {
        return name;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final Padding getPadding() {
        return padding;
    }

    public final Size getSize() {
        return size;
    }

    public final String getText-z7Tp-4o() {
        return text;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        LocalizationKey.hashCode-impl(text);
        color.hashCode();
        if (if-nez(visible)) goto L_18;
      L_18:
        0.hashCode();
      L_1c:
        if (if-nez(backgroundColor)) goto L_24;
      L_24:
        0.hashCode();
      L_28:
        if (if-nez(fontName)) goto L_30;
      L_30:
        FontAlias.hashCode-impl(0);
      L_34:
        fontWeight.hashCode();
        if (if-nez(fontWeightInt)) goto L_44;
      L_44:
        0.hashCode();
      L_48:
        horizontalAlignment.hashCode();
        size.hashCode();
        padding.hashCode();
        margin.hashCode();
        xp5.d(Padding.hashCode(..), 31, overrides);
        if (if-nez(name)) goto L_79;
      L_79:
        name.hashCode();
      L_7d:
        return xp5.d(..);
    }

    public String toString() {
        new StringBuilder("TextComponent(text=");
        LocalizationKey.toString-impl(text);
        new StringBuilder(..).append(LocalizationKey.toString-impl(..));
        new StringBuilder(..).append(", color=");
        new StringBuilder(..).append(color);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", backgroundColor=");
        new StringBuilder(..).append(backgroundColor);
        new StringBuilder(..).append(", fontName=");
        if (if-nez(fontName)) goto L_3a;
      L_3a:
        FontAlias.toString-impl("null");
      L_3e:
        new StringBuilder(..).append(FontAlias.toString-impl(..));
        new StringBuilder(..).append(", fontWeight=");
        new StringBuilder(..).append(fontWeight);
        new StringBuilder(..).append(", fontWeightInt=");
        new StringBuilder(..).append(fontWeightInt);
        new StringBuilder(..).append(", fontSize=");
        new StringBuilder(..).append(fontSize);
        new StringBuilder(..).append(", horizontalAlignment=");
        new StringBuilder(..).append(horizontalAlignment);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", overrides=");
        new StringBuilder(..).append(overrides);
        new StringBuilder(..).append(", name=");
        sx2.r(new StringBuilder(..), name, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TimelineComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TimelineComponent {
    private static final KSerializer[] $childSerializers;
    public static final TimelineComponent$Companion Companion;
    private final int columnGutter;
    private final TimelineComponent$IconAlignment iconAlignment;
    private final int itemSpacing;
    private final List items;
    private final Padding margin;
    private final List overrides;
    private final Padding padding;
    private final Size size;
    private final int textSpacing;
    private final Boolean visible;

    static <clinit>() {
        new TimelineComponent$Companion(0);
        Companion = new TimelineComponent$Companion(..);
        new ep(TimelineComponent$Item$$serializer.INSTANCE, 0);
        ComponentOverride.Companion.serializer(PartialTimelineComponent$$serializer.INSTANCE);
        new ep(ComponentOverride$Companion.serializer(..), 0);
        $childSerializers = 10;
        return;
    }

    public TimelineComponent(int p0, int p1, int p2, int p3, TimelineComponent$IconAlignment p4, Boolean p5, Size p6, Padding p7, Padding p8, List p9, List p10, ih5 p11) {
        if (if-ne(15, p11)) goto L_66;
        new Object();
        itemSpacing = p1;
        textSpacing = p2;
        columnGutter = p3;
        iconAlignment = p4;
        if (if-nez(p1)) goto L_19;
        visible = 0;
      L_19:
        visible = p5;
      L_1b:
        if (if-nez(p1)) goto L_2f;
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
        size = new Size(..);
      L_2f:
        size = p6;
      L_31:
        if (if-nez(new Size(..))) goto L_3e;
        Padding.Companion.getZero();
        padding = Padding$Companion.getZero(..);
      L_3e:
        padding = p7;
      L_40:
        if (if-nez(Padding$Companion.getZero(..))) goto L_4d;
        Padding.Companion.getZero();
        margin = Padding$Companion.getZero(..);
      L_4d:
        margin = p8;
      L_4f:
        if (if-nez(Padding$Companion.getZero(..))) goto L_58;
        items = EmptyList.d;
      L_58:
        items = p9;
      L_5a:
        if (if-nez(p0)) goto L_63;
        overrides = EmptyList.d;
        return;
      L_63:
        overrides = p10;
        return;
      L_66:
        TimelineComponent$$serializer.getDescriptor();
        de4.H(EmptyList.d, 15, TimelineComponent$$serializer.getDescriptor(..));
        throw 0;
    }

    public TimelineComponent(int p0, int p1, int p2, TimelineComponent$IconAlignment p3, Boolean p4, Size p5, Padding p6, Padding p7, List p8, List p9) {
        p3.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        p8.getClass();
        p9.getClass();
        new Object();
        itemSpacing = p0;
        textSpacing = p1;
        columnGutter = p2;
        iconAlignment = p3;
        visible = p4;
        size = p5;
        padding = p6;
        margin = p7;
        items = p8;
        overrides = p9;
        return;
    }

    public TimelineComponent(int p0, int p1, int p2, TimelineComponent$IconAlignment p3, Boolean p4, Size p5, Padding p6, Padding p7, List p8, List p9, int p10, DefaultConstructorMarker p11) {
        if (if-eqz(p11)) goto L_6;
      L_6:
        if (if-eqz(p11)) goto L_17;
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
      L_17:
        if (if-eqz(SizeConstraint$Fill.INSTANCE)) goto L_21;
        Padding.Companion.getZero();
      L_21:
        if (if-eqz(SizeConstraint$Fill.INSTANCE)) goto L_2b;
        Padding.Companion.getZero();
      L_2b:
        if (if-eqz(SizeConstraint$Fill.INSTANCE)) goto L_31;
      L_31:
        if (if-eqz(p10)) goto L_37;
      L_37:
        new TimelineComponent(p0, p1, p2, p3, 0, new Size(..), Padding$Companion.getZero(..), Padding$Companion.getZero(..), EmptyList.d, EmptyList.d);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return TimelineComponent.$childSerializers;
    }

    public static void getColumnGutter$annotations() {
        return;
    }

    public static void getIconAlignment$annotations() {
        return;
    }

    public static void getItemSpacing$annotations() {
        return;
    }

    public static void getTextSpacing$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(TimelineComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.N(0, itemSpacing, p2);
        p1.N(1, textSpacing, p2);
        p1.N(2, columnGutter, p2);
        p1.V(p2, 3, TimelineIconAlignmentDeserializer.INSTANCE, iconAlignment);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_23;
      L_23:
        if (if-eqz(visible)) goto L_2f;
      L_27:
        p1.A(p2, 4, z30.a, visible);
      L_2f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_36;
      L_36:
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
        Intrinsics.c(size, new Size(..));
        if (if-nez(Intrinsics.c(..))) goto L_53;
      L_4b:
        p1.V(p2, 5, Size$$serializer.INSTANCE, size);
      L_53:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_5a;
      L_5a:
        Padding.Companion.getZero();
        Intrinsics.c(padding, Padding$Companion.getZero(..));
        if (if-nez(Intrinsics.c(..))) goto L_70;
      L_68:
        p1.V(p2, 6, Padding$$serializer.INSTANCE, padding);
      L_70:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_77;
      L_77:
        Padding.Companion.getZero();
        Intrinsics.c(margin, Padding$Companion.getZero(..));
        if (if-nez(Intrinsics.c(..))) goto L_8d;
      L_85:
        p1.V(p2, 7, Padding$$serializer.INSTANCE, margin);
      L_8d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_94;
      L_94:
        Intrinsics.c(items, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_a9;
      L_9e:
        p1.V(p2, 8, EmptyList.d, items);
      L_a9:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_b0;
      L_b0:
        Intrinsics.c(overrides, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_c5;
      L_ba:
        p1.V(p2, 9, TimelineComponent.$childSerializers, overrides);
      L_c5:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(itemSpacing, itemSpacing)) goto L_13;
        return 0;
      L_13:
        if (if-eq(textSpacing, textSpacing)) goto L_1a;
        return 0;
      L_1a:
        if (if-eq(columnGutter, columnGutter)) goto L_21;
        return 0;
      L_21:
        if (if-eq(iconAlignment, iconAlignment)) goto L_28;
        return 0;
      L_28:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_33;
        return 0;
      L_33:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_3e;
        return 0;
      L_3e:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_49;
        return 0;
      L_49:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_54;
        return 0;
      L_54:
        Intrinsics.c(items, items);
        if (if-nez(Intrinsics.c(..))) goto L_5f;
        return 0;
      L_5f:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_6a;
        return 0;
      L_6a:
        return 1;
    }

    public final int getColumnGutter() {
        return columnGutter;
    }

    public final TimelineComponent$IconAlignment getIconAlignment() {
        return iconAlignment;
    }

    public final int getItemSpacing() {
        return itemSpacing;
    }

    public final List getItems() {
        return items;
    }

    public final Padding getMargin() {
        return margin;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final Padding getPadding() {
        return padding;
    }

    public final Size getSize() {
        return size;
    }

    public final int getTextSpacing() {
        return textSpacing;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        iconAlignment.hashCode();
        if (if-nez(visible)) goto L_1b;
      L_1b:
        0.hashCode();
      L_1f:
        size.hashCode();
        padding.hashCode();
        margin.hashCode();
        xp5.d(Padding.hashCode(..), 31, items);
        overrides.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("TimelineComponent(itemSpacing=");
        new StringBuilder(..).append(itemSpacing);
        new StringBuilder(..).append(", textSpacing=");
        new StringBuilder(..).append(textSpacing);
        new StringBuilder(..).append(", columnGutter=");
        new StringBuilder(..).append(columnGutter);
        new StringBuilder(..).append(", iconAlignment=");
        new StringBuilder(..).append(iconAlignment);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", items=");
        new StringBuilder(..).append(items);
        new StringBuilder(..).append(", overrides=");
        db0.q(new StringBuilder(..), overrides, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TimelineIconAlignmentDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TimelineIconAlignmentDeserializer extends EnumDeserializerWithDefault {
    public static final TimelineIconAlignmentDeserializer INSTANCE;

    static <clinit>() {
        new TimelineIconAlignmentDeserializer();
        INSTANCE = new TimelineIconAlignmentDeserializer(..);
        return;
    }

    private TimelineIconAlignmentDeserializer() {
        new EnumDeserializerWithDefault(TimelineComponent$IconAlignment.Title, TimelineIconAlignmentDeserializer$1.INSTANCE);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TransitionTypeSerializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TransitionTypeSerializer extends EnumDeserializerWithDefault {
    public static final TransitionTypeSerializer INSTANCE;

    static <clinit>() {
        new TransitionTypeSerializer();
        INSTANCE = new TransitionTypeSerializer(..);
        return;
    }

    private TransitionTypeSerializer() {
        new EnumDeserializerWithDefault(PaywallTransition$TransitionType.FADE, TransitionTypeSerializer$1.INSTANCE);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.UrlMethodDeserializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class UrlMethodDeserializer extends EnumDeserializerWithDefault {
    public static final UrlMethodDeserializer INSTANCE;

    static <clinit>() {
        new UrlMethodDeserializer();
        INSTANCE = new UrlMethodDeserializer(..);
        return;
    }

    private UrlMethodDeserializer() {
        new EnumDeserializerWithDefault(ButtonComponent$UrlMethod.UNKNOWN, 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.UrlSurrogate
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class UrlSurrogate {
    public static final UrlSurrogate$Companion Companion;
    private final ButtonComponent$UrlMethod method;
    private final String url_lid;

    static <clinit>() {
        new UrlSurrogate$Companion(0);
        Companion = new UrlSurrogate$Companion(..);
        return;
    }

    private UrlSurrogate(int p0, String p1, ButtonComponent$UrlMethod p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        url_lid = p1;
        method = p2;
        return;
      L_d:
        UrlSurrogate$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 3, UrlSurrogate$$serializer.getDescriptor(..));
        throw 0;
    }

    public UrlSurrogate(int p0, String p1, ButtonComponent$UrlMethod p2, ih5 p3, DefaultConstructorMarker p4) {
        new UrlSurrogate(p0, p1, p2, p3);
        return;
    }

    private UrlSurrogate(String p0, ButtonComponent$UrlMethod p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        url_lid = p0;
        method = p1;
        return;
    }

    public UrlSurrogate(String p0, ButtonComponent$UrlMethod p1, DefaultConstructorMarker p2) {
        new UrlSurrogate(p0, p1);
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(UrlSurrogate p0, lp0 p1, SerialDescriptor p2) {
        LocalizationKey.box-impl(url_lid);
        p1.V(p2, 0, LocalizationKey$$serializer.INSTANCE, LocalizationKey.box-impl(..));
        p1.V(p2, 1, UrlMethodDeserializer.INSTANCE, method);
        return;
    }

    public final ButtonComponent$UrlMethod getMethod() {
        return method;
    }

    public final String getUrl_lid-z7Tp-4o() {
        return url_lid;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.VideoComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class VideoComponent {
    private static final KSerializer[] $childSerializers;
    public static final VideoComponent$Companion Companion;
    private final boolean autoplay;
    private final Border border;
    private final ColorScheme colorOverlay;
    private final ThemeImageUrls fallbackSource;
    private final FitMode fitMode;
    private final boolean loop;
    private final Padding margin;
    private final MaskShape maskShape;
    private final boolean muteAudio;
    private final String overrideSourceLid;
    private final List overrides;
    private final Padding padding;
    private final Shadow shadow;
    private final boolean showControls;
    private final Size size;
    private final ThemeVideoUrls source;
    private final Boolean visible;

    static <clinit>() {
        new VideoComponent$Companion(0);
        Companion = new VideoComponent$Companion(..);
        ComponentOverride.Companion.serializer(PartialVideoComponent$$serializer.INSTANCE);
        new ep(ComponentOverride$Companion.serializer(..), 0);
        $childSerializers = 17;
        return;
    }

    private VideoComponent(int p0, ThemeVideoUrls p1, ThemeImageUrls p2, Boolean p3, boolean p4, boolean p5, boolean p6, boolean p7, Size p8, FitMode p9, MaskShape p10, ColorScheme p11, Padding p12, Padding p13, Border p14, Shadow p15, List p16, String p17, ih5 p18) {
        if (if-ne(65535, v1)) goto L_42;
        new Object();
        source = p1;
        fallbackSource = p2;
        visible = p3;
        showControls = p4;
        autoplay = p5;
        loop = p6;
        muteAudio = p7;
        size = p8;
        fitMode = p9;
        maskShape = p10;
        colorOverlay = p11;
        padding = p12;
        margin = p13;
        border = p14;
        shadow = p15;
        overrides = p16;
        if (if-nez(p0)) goto L_3d;
        overrideSourceLid = 0;
        return;
      L_3d:
        overrideSourceLid = p17;
        return;
      L_42:
        VideoComponent$$serializer.INSTANCE.getDescriptor();
        de4.H(p17, 65535, VideoComponent$$serializer.getDescriptor(..));
        throw 0;
    }

    public VideoComponent(int p0, ThemeVideoUrls p1, ThemeImageUrls p2, Boolean p3, boolean p4, boolean p5, boolean p6, boolean p7, Size p8, FitMode p9, MaskShape p10, ColorScheme p11, Padding p12, Padding p13, Border p14, Shadow p15, List p16, String p17, ih5 p18, DefaultConstructorMarker p19) {
        new VideoComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    private VideoComponent(ThemeVideoUrls p0, ThemeImageUrls p1, Boolean p2, boolean p3, boolean p4, boolean p5, boolean p6, Size p7, FitMode p8, MaskShape p9, ColorScheme p10, Padding p11, Padding p12, Border p13, Shadow p14, List p15, String p16) {
        p0.getClass();
        p7.getClass();
        p8.getClass();
        new Object();
        source = p0;
        fallbackSource = p1;
        visible = p2;
        showControls = p3;
        autoplay = p4;
        loop = p5;
        muteAudio = p6;
        size = p7;
        fitMode = p8;
        maskShape = p9;
        colorOverlay = p10;
        padding = p11;
        margin = p12;
        border = p13;
        shadow = p14;
        overrides = p15;
        overrideSourceLid = p16;
        return;
    }

    public VideoComponent(ThemeVideoUrls p0, ThemeImageUrls p1, Boolean p2, boolean p3, boolean p4, boolean p5, boolean p6, Size p7, FitMode p8, MaskShape p9, ColorScheme p10, Padding p11, Padding p12, Border p13, Shadow p14, List p15, String p16, int p17, DefaultConstructorMarker p18) {
        if (if-eqz(0x10000)) goto L_a;
      L_a:
      L_c:
        new VideoComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public VideoComponent(ThemeVideoUrls p0, ThemeImageUrls p1, Boolean p2, boolean p3, boolean p4, boolean p5, boolean p6, Size p7, FitMode p8, MaskShape p9, ColorScheme p10, Padding p11, Padding p12, Border p13, Shadow p14, List p15, String p16, DefaultConstructorMarker p17) {
        new VideoComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return VideoComponent.$childSerializers;
    }

    public static void getAutoplay$annotations() {
        return;
    }

    public static void getColorOverlay$annotations() {
        return;
    }

    public static void getFallbackSource$annotations() {
        return;
    }

    public static void getFitMode$annotations() {
        return;
    }

    public static void getMaskShape$annotations() {
        return;
    }

    public static void getMuteAudio$annotations() {
        return;
    }

    public static void getOverrideSourceLid-sa7TU9Q$annotations() {
        return;
    }

    public static void getShowControls$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(VideoComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ThemeVideoUrls$$serializer.INSTANCE, source);
        p1.A(p2, 1, ThemeImageUrls$$serializer.INSTANCE, fallbackSource);
        p1.A(p2, 2, z30.a, visible);
        p1.T(p2, 3, showControls);
        p1.T(p2, 4, autoplay);
        p1.T(p2, 5, loop);
        p1.T(p2, 6, muteAudio);
        p1.V(p2, 7, Size$$serializer.INSTANCE, size);
        p1.V(p2, 8, FitModeDeserializer.INSTANCE, fitMode);
        p1.A(p2, 9, MaskShapeDeserializer.INSTANCE, maskShape);
        p1.A(p2, 10, ColorScheme$$serializer.INSTANCE, colorOverlay);
        p1.A(p2, 11, Padding$$serializer.INSTANCE, padding);
        p1.A(p2, 12, Padding$$serializer.INSTANCE, margin);
        p1.A(p2, 13, Border$$serializer.INSTANCE, border);
        p1.A(p2, 14, Shadow$$serializer.INSTANCE, shadow);
        p1.A(p2, 15, VideoComponent.$childSerializers, overrides);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_89;
      L_89:
        if (if-eqz(overrideSourceLid)) goto L_9e;
      L_8d:
        if (if-eqz(overrideSourceLid)) goto L_98;
        LocalizationKey.box-impl(overrideSourceLid);
      L_98:
      L_99:
        p1.A(p2, 16, LocalizationKey$$serializer.INSTANCE, 0);
      L_9e:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(source, source);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(fallbackSource, fallbackSource);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        if (if-eq(showControls, showControls)) goto L_34;
        return 0;
      L_34:
        if (if-eq(autoplay, autoplay)) goto L_3b;
        return 0;
      L_3b:
        if (if-eq(loop, loop)) goto L_42;
        return 0;
      L_42:
        if (if-eq(muteAudio, muteAudio)) goto L_49;
        return 0;
      L_49:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_54;
        return 0;
      L_54:
        if (if-eq(fitMode, fitMode)) goto L_5b;
        return 0;
      L_5b:
        Intrinsics.c(maskShape, maskShape);
        if (if-nez(Intrinsics.c(..))) goto L_66;
        return 0;
      L_66:
        Intrinsics.c(colorOverlay, colorOverlay);
        if (if-nez(Intrinsics.c(..))) goto L_71;
        return 0;
      L_71:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_7c;
        return 0;
      L_7c:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_87;
        return 0;
      L_87:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_92;
        return 0;
      L_92:
        Intrinsics.c(shadow, shadow);
        if (if-nez(Intrinsics.c(..))) goto L_9d;
        return 0;
      L_9d:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_a8;
        return 0;
      L_a8:
        if (if-nez(overrideSourceLid)) goto L_b4;
        if (if-nez(overrideSourceLid)) goto L_b2;
      L_b2:
      L_b4:
        if (if-nez(overrideSourceLid)) goto L_b7;
      L_b7:
        LocalizationKey.equals-impl0(0, overrideSourceLid);
      L_bb:
        if (if-nez(LocalizationKey.equals-impl0(..))) goto L_be;
        return 0;
      L_be:
        return 1;
    }

    public final boolean getAutoplay() {
        return autoplay;
    }

    public final Border getBorder() {
        return border;
    }

    public final ColorScheme getColorOverlay() {
        return colorOverlay;
    }

    public final ThemeImageUrls getFallbackSource() {
        return fallbackSource;
    }

    public final FitMode getFitMode() {
        return fitMode;
    }

    public final boolean getLoop() {
        return loop;
    }

    public final Padding getMargin() {
        return margin;
    }

    public final MaskShape getMaskShape() {
        return maskShape;
    }

    public final boolean getMuteAudio() {
        return muteAudio;
    }

    public final String getOverrideSourceLid-sa7TU9Q() {
        return overrideSourceLid;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final Padding getPadding() {
        return padding;
    }

    public final Shadow getShadow() {
        return shadow;
    }

    public final boolean getShowControls() {
        return showControls;
    }

    public final Size getSize() {
        return size;
    }

    public final ThemeVideoUrls getSource() {
        return source;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        source.hashCode();
        if (if-nez(fallbackSource)) goto L_10;
      L_10:
        0.hashCode();
      L_14:
        if (if-nez(visible)) goto L_1c;
      L_1c:
        0.hashCode();
      L_20:
        xp5.e(ThemeVideoUrls.hashCode(..), 31, showControls);
        xp5.e(xp5.e(..), 31, autoplay);
        xp5.e(xp5.e(..), 31, loop);
        xp5.e(xp5.e(..), 31, muteAudio);
        size.hashCode();
        fitMode.hashCode();
        if (if-nez(maskShape)) goto L_50;
      L_50:
        0.hashCode();
      L_54:
        if (if-nez(colorOverlay)) goto L_5c;
      L_5c:
        0.hashCode();
      L_60:
        if (if-nez(padding)) goto L_68;
      L_68:
        0.hashCode();
      L_6c:
        if (if-nez(margin)) goto L_74;
      L_74:
        0.hashCode();
      L_78:
        if (if-nez(border)) goto L_80;
      L_80:
        0.hashCode();
      L_84:
        if (if-nez(shadow)) goto L_8c;
      L_8c:
        0.hashCode();
      L_90:
        if (if-nez(overrides)) goto L_98;
      L_98:
        0.hashCode();
      L_9c:
        if (if-nez(overrideSourceLid)) goto L_a3;
      L_a3:
        LocalizationKey.hashCode-impl(overrideSourceLid);
      L_a7:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("VideoComponent(source=");
        new StringBuilder(..).append(source);
        new StringBuilder(..).append(", fallbackSource=");
        new StringBuilder(..).append(fallbackSource);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", showControls=");
        new StringBuilder(..).append(showControls);
        new StringBuilder(..).append(", autoplay=");
        new StringBuilder(..).append(autoplay);
        new StringBuilder(..).append(", loop=");
        new StringBuilder(..).append(loop);
        new StringBuilder(..).append(", muteAudio=");
        new StringBuilder(..).append(muteAudio);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", fitMode=");
        new StringBuilder(..).append(fitMode);
        new StringBuilder(..).append(", maskShape=");
        new StringBuilder(..).append(maskShape);
        new StringBuilder(..).append(", colorOverlay=");
        new StringBuilder(..).append(colorOverlay);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", shadow=");
        new StringBuilder(..).append(shadow);
        new StringBuilder(..).append(", overrides=");
        new StringBuilder(..).append(overrides);
        new StringBuilder(..).append(", overrideSourceLid=");
        if (if-nez(overrideSourceLid)) goto L_ae;
      L_ae:
        LocalizationKey.toString-impl("null");
      L_b2:
        new StringBuilder(..).append(LocalizationKey.toString-impl(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.WebViewComponent
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class WebViewComponent {
    private static final KSerializer[] $childSerializers = null;
    public static final WebViewComponent$Companion Companion = null;
    public static final int SUPPORTED_PROTOCOL_VERSION = 1;
    private final String id;
    private final String name;
    private final List overrides;
    private final int protocolVersion;
    private final Size size;
    private final String url;
    private final Boolean visible;

    static <clinit>() {
        new WebViewComponent$Companion(0);
        Companion = new WebViewComponent$Companion(..);
        ComponentOverride.Companion.serializer(PartialWebViewComponent$$serializer.INSTANCE);
        new ep(ComponentOverride$Companion.serializer(..), 0);
        $childSerializers = 7;
        return;
    }

    public WebViewComponent(int p0, String p1, String p2, String p3, Boolean p4, int p5, Size p6, List p7, ih5 p8) {
        if (if-ne(51, p8)) goto L_30;
        new Object();
        url = p1;
        id = p2;
        if (if-nez(p1)) goto L_15;
        name = 0;
      L_15:
        name = p3;
      L_17:
        if (if-nez(p1)) goto L_1e;
        visible = 0;
      L_1e:
        visible = p4;
      L_20:
        protocolVersion = p5;
        size = p6;
        if (if-nez(p0)) goto L_2d;
        overrides = EmptyList.d;
        return;
      L_2d:
        overrides = p7;
        return;
      L_30:
        WebViewComponent$$serializer.getDescriptor();
        de4.H(EmptyList.d, 51, WebViewComponent$$serializer.getDescriptor(..));
        throw 0;
    }

    public WebViewComponent(String p0, String p1, String p2, Boolean p3, int p4, Size p5, List p6) {
        p0.getClass();
        p1.getClass();
        p5.getClass();
        p6.getClass();
        new Object();
        url = p0;
        id = p1;
        name = p2;
        visible = p3;
        protocolVersion = p4;
        size = p5;
        overrides = p6;
        return;
    }

    public WebViewComponent(String p0, String p1, String p2, Boolean p3, int p4, Size p5, List p6, int p7, DefaultConstructorMarker p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p8)) goto L_b;
      L_b:
        if (if-eqz(p7)) goto L_11;
      L_11:
        new WebViewComponent(p0, p1, 0, 0, p4, p5, EmptyList.d);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return WebViewComponent.$childSerializers;
    }

    public static void getProtocolVersion$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(WebViewComponent p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, url);
        p1.U(p2, 1, id);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_15;
      L_15:
        if (if-eqz(name)) goto L_21;
      L_19:
        p1.A(p2, 2, bw5.a, name);
      L_21:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_28;
      L_28:
        if (if-eqz(visible)) goto L_34;
      L_2c:
        p1.A(p2, 3, z30.a, visible);
      L_34:
        p1.N(4, protocolVersion, p2);
        p1.V(p2, 5, Size$$serializer.INSTANCE, size);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_49;
      L_49:
        Intrinsics.c(overrides, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_5d;
      L_53:
        p1.V(p2, 6, WebViewComponent.$childSerializers, overrides);
      L_5d:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(url, url);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(id, id);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        if (if-eq(protocolVersion, protocolVersion)) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        return 1;
    }

    public final String getId() {
        return id;
    }

    public final String getName() {
        return name;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final int getProtocolVersion() {
        return protocolVersion;
    }

    public final Size getSize() {
        return size;
    }

    public final String getUrl() {
        return url;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        url.hashCode();
        xp5.f(String.hashCode(..), id, 31);
        if (if-nez(name)) goto L_16;
      L_16:
        0.hashCode();
      L_1a:
        if (if-nez(visible)) goto L_21;
      L_21:
        Object.hashCode();
      L_25:
        size.hashCode();
        overrides.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WebViewComponent(url=");
        new StringBuilder(..).append(url);
        new StringBuilder(..).append(", id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", name=");
        new StringBuilder(..).append(name);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", protocolVersion=");
        new StringBuilder(..).append(protocolVersion);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", overrides=");
        db0.q(new StringBuilder(..), overrides, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ActionSurrogate$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ActionSurrogate$$serializer {
    public static final ActionSurrogate$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ActionSurrogate$$serializer();
        INSTANCE = new ActionSurrogate$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.ActionSurrogate", new ActionSurrogate$$serializer(..), 4);
        PluginGeneratedSerialDescriptor.j("type", 0);
        PluginGeneratedSerialDescriptor.j("destination", 1);
        PluginGeneratedSerialDescriptor.j("url", 1);
        PluginGeneratedSerialDescriptor.j("sheet", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ActionSurrogate$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(DestinationSurrogateDeserializer.INSTANCE);
        np3.H(UrlSurrogate$$serializer.INSTANCE);
        np3.H(ButtonComponent$Destination$Sheet$$serializer.INSTANCE);
        return 4;
    }

    public ActionSurrogate deserialize(Decoder p0) {
        p0.getClass();
        ActionSurrogate$$serializer.getDescriptor();
        p0.a(ActionSurrogate$$serializer.getDescriptor(..));
      L_14:
        if (if-eqz(1)) goto L_5d;
        Decoder.a(..).u(ActionSurrogate$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_5b;
        if (if-eqz(kp0.u(..))) goto L_4f;
        if (if-eq(kp0.u(..), 1)) goto L_43;
        if (if-eq(kp0.u(..), 2)) goto L_37;
        if (if-ne(kp0.u(..), 3)) goto L_33;
        Decoder.a(..).a0(ActionSurrogate$$serializer.getDescriptor(..), 3, ButtonComponent$Destination$Sheet$$serializer.INSTANCE, 0);
      L_33:
        l61.f(kp0.a0(..));
        return 0;
      L_37:
        Decoder.a(..).a0(ActionSurrogate$$serializer.getDescriptor(..), 3, UrlSurrogate$$serializer.INSTANCE, 0);
      L_43:
        Decoder.a(..).a0(ActionSurrogate$$serializer.getDescriptor(..), 1, DestinationSurrogateDeserializer.INSTANCE, 0);
      L_4f:
        Decoder.a(..).c0(ActionSurrogate$$serializer.getDescriptor(..), 0, ActionTypeSurrogateDeserializer.INSTANCE, 0);
      L_5b:
      L_5d:
        Decoder.a(..).b(ActionSurrogate$$serializer.getDescriptor(..));
        new ActionSurrogate(0, kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new ActionSurrogate(..);
    }

    public Object deserialize(Decoder p0) {
        ActionSurrogate$$serializer.deserialize(p0);
        return ActionSurrogate$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ActionSurrogate$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ActionSurrogate p1) {
        p0.getClass();
        p1.getClass();
        ActionSurrogate$$serializer.getDescriptor();
        p0.a(ActionSurrogate$$serializer.getDescriptor(..));
        ActionSurrogate.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ActionSurrogate$$serializer.getDescriptor(..));
        Encoder.a(..).b(ActionSurrogate$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ActionSurrogate$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ActionSurrogate$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ActionSurrogate$Companion {
    private ActionSurrogate$Companion() {
        new Object();
        return;
    }

    public ActionSurrogate$Companion(DefaultConstructorMarker p0) {
        new ActionSurrogate$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ActionSurrogate$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ActionTypeSurrogate$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ActionTypeSurrogate$Companion {
    private ActionTypeSurrogate$Companion() {
        new Object();
        return;
    }

    public ActionTypeSurrogate$Companion(DefaultConstructorMarker p0) {
        new ActionTypeSurrogate$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ActionTypeSurrogateDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.AnimationTypeSerializer$1
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class AnimationTypeSerializer$1 extends Lambda {
    public static final AnimationTypeSerializer$1 INSTANCE;

    static <clinit>() {
        new AnimationTypeSerializer$1();
        INSTANCE = new AnimationTypeSerializer$1(..);
        return;
    }

    public AnimationTypeSerializer$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AnimationTypeSerializer$1.invoke(p0);
        return AnimationTypeSerializer$1.invoke(..);
    }

    public final String invoke(PaywallAnimation$AnimationType p0) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(AnimationTypeSerializer$1$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_25;
        if (if-eq(AnimationTypeSerializer$1$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_22;
        if (if-eq(AnimationTypeSerializer$1$WhenMappings.$EnumSwitchMapping$0, 3)) goto L_1f;
        if (if-ne(AnimationTypeSerializer$1$WhenMappings.$EnumSwitchMapping$0, 4)) goto L_1a;
        return "linear";
      L_1a:
        ra0.d();
        return 0;
      L_1f:
        return "ease_in_out";
      L_22:
        return "ease_out";
      L_25:
        return "ease_in";
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$$serializer {
    public static final ButtonComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ButtonComponent$$serializer();
        INSTANCE = new ButtonComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("button", new ButtonComponent$$serializer(..), 6);
        PluginGeneratedSerialDescriptor.j("action", 0);
        PluginGeneratedSerialDescriptor.j("stack", 0);
        PluginGeneratedSerialDescriptor.j("transition", 1);
        PluginGeneratedSerialDescriptor.j("name", 1);
        PluginGeneratedSerialDescriptor.j("id", 1);
        PluginGeneratedSerialDescriptor.j("state_updates", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ButtonComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        ButtonComponent.access$get$childSerializers$cp();
        np3.H(PaywallTransition$$serializer.INSTANCE);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(ButtonComponent.access$get$childSerializers$cp(..));
        return 6;
    }

    public ButtonComponent deserialize(Decoder p0) {
        p0.getClass();
        ButtonComponent$$serializer.getDescriptor();
        p0.a(ButtonComponent$$serializer.getDescriptor(..));
        ButtonComponent.access$get$childSerializers$cp();
      L_1a:
        if (if-eqz(1)) goto L_77;
        Decoder.a(..).u(ButtonComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(ButtonComponent$$serializer.getDescriptor(..), 5, v13, 0);
        Decoder.a(..).a0(ButtonComponent$$serializer.getDescriptor(..), 4, bw5.a, 0);
        Decoder.a(..).a0(ButtonComponent$$serializer.getDescriptor(..), 3, bw5.a, 0);
        Decoder.a(..).a0(ButtonComponent$$serializer.getDescriptor(..), 2, PaywallTransition$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(ButtonComponent$$serializer.getDescriptor(..), 1, StackComponent$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(ButtonComponent$$serializer.getDescriptor(..), 0, ActionSerializer.INSTANCE, 0);
      L_77:
        Decoder.a(..).b(ButtonComponent$$serializer.getDescriptor(..));
        new ButtonComponent(0, kp0.c0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new ButtonComponent(..);
    }

    public Object deserialize(Decoder p0) {
        ButtonComponent$$serializer.deserialize(p0);
        return ButtonComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ButtonComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ButtonComponent p1) {
        p0.getClass();
        p1.getClass();
        ButtonComponent$$serializer.getDescriptor();
        p0.a(ButtonComponent$$serializer.getDescriptor(..));
        ButtonComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ButtonComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(ButtonComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ButtonComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Action
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public abstract class ButtonComponent$Action {
    public static final ButtonComponent$Action$Companion Companion;

    static <clinit>() {
        Companion = ButtonComponent$Action$Companion.$$INSTANCE;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Action$CloseWorkflow
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Action$CloseWorkflow {
    private static final y63 $cachedSerializer$delegate;
    public static final ButtonComponent$Action$CloseWorkflow INSTANCE;

    static <clinit>() {
        new ButtonComponent$Action$CloseWorkflow();
        INSTANCE = new ButtonComponent$Action$CloseWorkflow(..);
        a.a(LazyThreadSafetyMode.e, ButtonComponent$Action$CloseWorkflow$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private ButtonComponent$Action$CloseWorkflow() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        ButtonComponent$Action$CloseWorkflow.get$cachedSerializer();
        return ButtonComponent$Action$CloseWorkflow.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Action$CloseWorkflow$1
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class ButtonComponent$Action$CloseWorkflow$1 extends Lambda {
    public static final ButtonComponent$Action$CloseWorkflow$1 INSTANCE;

    static <clinit>() {
        new ButtonComponent$Action$CloseWorkflow$1();
        INSTANCE = new ButtonComponent$Action$CloseWorkflow$1(..);
        return;
    }

    public ButtonComponent$Action$CloseWorkflow$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ButtonComponent$Action$CloseWorkflow$1.invoke();
        return ButtonComponent$Action$CloseWorkflow$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.ButtonComponent.Action.CloseWorkflow", ButtonComponent$Action$CloseWorkflow.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Action$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Action$Companion {
    static final ButtonComponent$Action$Companion $$INSTANCE;

    static <clinit>() {
        new ButtonComponent$Action$Companion();
        $$INSTANCE = new ButtonComponent$Action$Companion(..);
        return;
    }

    private ButtonComponent$Action$Companion() {
        new Object();
        return;
    }

    public final KSerializer serializer() {
        return ActionSerializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Action$NavigateBack
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Action$NavigateBack {
    private static final y63 $cachedSerializer$delegate;
    public static final ButtonComponent$Action$NavigateBack INSTANCE;

    static <clinit>() {
        new ButtonComponent$Action$NavigateBack();
        INSTANCE = new ButtonComponent$Action$NavigateBack(..);
        a.a(LazyThreadSafetyMode.e, ButtonComponent$Action$NavigateBack$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private ButtonComponent$Action$NavigateBack() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        ButtonComponent$Action$NavigateBack.get$cachedSerializer();
        return ButtonComponent$Action$NavigateBack.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Action$NavigateBack$1
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class ButtonComponent$Action$NavigateBack$1 extends Lambda {
    public static final ButtonComponent$Action$NavigateBack$1 INSTANCE;

    static <clinit>() {
        new ButtonComponent$Action$NavigateBack$1();
        INSTANCE = new ButtonComponent$Action$NavigateBack$1(..);
        return;
    }

    public ButtonComponent$Action$NavigateBack$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ButtonComponent$Action$NavigateBack$1.invoke();
        return ButtonComponent$Action$NavigateBack$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.ButtonComponent.Action.NavigateBack", ButtonComponent$Action$NavigateBack.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Action$NavigateTo
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Action$NavigateTo {
    private static final KSerializer[] $childSerializers;
    public static final ButtonComponent$Action$NavigateTo$Companion Companion;
    private final ButtonComponent$Destination destination;

    static <clinit>() {
        new ButtonComponent$Action$NavigateTo$Companion(0);
        Companion = new ButtonComponent$Action$NavigateTo$Companion(..);
        f35.a.getOrCreateKotlinClass(ButtonComponent$Destination.class);
        f35.a.getOrCreateKotlinClass(ButtonComponent$Destination$CustomerCenter.class);
        f35.a.getOrCreateKotlinClass(ButtonComponent$Destination$PrivacyPolicy.class);
        f35.a.getOrCreateKotlinClass(ButtonComponent$Destination$Sheet.class);
        f35.a.getOrCreateKotlinClass(ButtonComponent$Destination$Terms.class);
        f35.a.getOrCreateKotlinClass(ButtonComponent$Destination$Unknown.class);
        f35.a.getOrCreateKotlinClass(ButtonComponent$Destination$Url.class);
        new wm1("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.CustomerCenter", ButtonComponent$Destination$CustomerCenter.INSTANCE, v12);
        new wm1("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.Unknown", ButtonComponent$Destination$Unknown.INSTANCE, "com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.CustomerCenter");
        new ke5("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination", g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), 6, 5);
        $childSerializers = ButtonComponent$Destination$Url$$serializer.INSTANCE;
        return;
    }

    public ButtonComponent$Action$NavigateTo(int p0, ButtonComponent$Destination p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        destination = p1;
        return;
      L_b:
        ButtonComponent$Action$NavigateTo$$serializer.getDescriptor();
        de4.H(p0, 1, ButtonComponent$Action$NavigateTo$$serializer.getDescriptor(..));
        throw 0;
    }

    public ButtonComponent$Action$NavigateTo(ButtonComponent$Destination p0) {
        p0.getClass();
        new Object();
        destination = p0;
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return ButtonComponent$Action$NavigateTo.$childSerializers;
    }

    public static ButtonComponent$Action$NavigateTo copy$default(ButtonComponent$Action$NavigateTo p0, ButtonComponent$Destination p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(destination);
        return ButtonComponent$Action$NavigateTo.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(ButtonComponent$Action$NavigateTo p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ButtonComponent$Action$NavigateTo.$childSerializers, destination);
        return;
    }

    public final ButtonComponent$Destination component1() {
        return destination;
    }

    public final ButtonComponent$Action$NavigateTo copy(ButtonComponent$Destination p0) {
        p0.getClass();
        new ButtonComponent$Action$NavigateTo(p0);
        return new ButtonComponent$Action$NavigateTo(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(destination, destination);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final ButtonComponent$Destination getDestination() {
        return destination;
    }

    public int hashCode() {
        destination.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("NavigateTo(destination=");
        new StringBuilder(..).append(destination);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Action$NavigateTo$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Action$NavigateTo$$serializer {
    public static final ButtonComponent$Action$NavigateTo$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ButtonComponent$Action$NavigateTo$$serializer();
        INSTANCE = new ButtonComponent$Action$NavigateTo$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.ButtonComponent.Action.NavigateTo", new ButtonComponent$Action$NavigateTo$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("destination", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ButtonComponent$Action$NavigateTo$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        ButtonComponent$Action$NavigateTo.access$get$childSerializers$cp();
        return 1;
    }

    public ButtonComponent$Action$NavigateTo deserialize(Decoder p0) {
        p0.getClass();
        ButtonComponent$Action$NavigateTo$$serializer.getDescriptor();
        p0.a(ButtonComponent$Action$NavigateTo$$serializer.getDescriptor(..));
        ButtonComponent$Action$NavigateTo.access$get$childSerializers$cp();
      L_15:
        if (if-eqz(1)) goto L_33;
        Decoder.a(..).u(ButtonComponent$Action$NavigateTo$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_31;
        if (if-nez(kp0.u(..))) goto L_2d;
        Decoder.a(..).c0(ButtonComponent$Action$NavigateTo$$serializer.getDescriptor(..), 0, 0, 0);
      L_2d:
        l61.f(kp0.u(..));
        return 0;
      L_31:
      L_33:
        Decoder.a(..).b(ButtonComponent$Action$NavigateTo$$serializer.getDescriptor(..));
        new ButtonComponent$Action$NavigateTo(1, kp0.c0(..), 0);
        return new ButtonComponent$Action$NavigateTo(..);
    }

    public Object deserialize(Decoder p0) {
        ButtonComponent$Action$NavigateTo$$serializer.deserialize(p0);
        return ButtonComponent$Action$NavigateTo$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ButtonComponent$Action$NavigateTo$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ButtonComponent$Action$NavigateTo p1) {
        p0.getClass();
        p1.getClass();
        ButtonComponent$Action$NavigateTo$$serializer.getDescriptor();
        p0.a(ButtonComponent$Action$NavigateTo$$serializer.getDescriptor(..));
        ButtonComponent$Action$NavigateTo.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ButtonComponent$Action$NavigateTo$$serializer.getDescriptor(..));
        Encoder.a(..).b(ButtonComponent$Action$NavigateTo$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ButtonComponent$Action$NavigateTo$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Action$NavigateTo$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Action$NavigateTo$Companion {
    private ButtonComponent$Action$NavigateTo$Companion() {
        new Object();
        return;
    }

    public ButtonComponent$Action$NavigateTo$Companion(DefaultConstructorMarker p0) {
        new ButtonComponent$Action$NavigateTo$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ButtonComponent$Action$NavigateTo$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Action$RestorePurchases
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Action$RestorePurchases {
    private static final y63 $cachedSerializer$delegate;
    public static final ButtonComponent$Action$RestorePurchases INSTANCE;

    static <clinit>() {
        new ButtonComponent$Action$RestorePurchases();
        INSTANCE = new ButtonComponent$Action$RestorePurchases(..);
        a.a(LazyThreadSafetyMode.e, ButtonComponent$Action$RestorePurchases$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private ButtonComponent$Action$RestorePurchases() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        ButtonComponent$Action$RestorePurchases.get$cachedSerializer();
        return ButtonComponent$Action$RestorePurchases.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Action$RestorePurchases$1
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class ButtonComponent$Action$RestorePurchases$1 extends Lambda {
    public static final ButtonComponent$Action$RestorePurchases$1 INSTANCE;

    static <clinit>() {
        new ButtonComponent$Action$RestorePurchases$1();
        INSTANCE = new ButtonComponent$Action$RestorePurchases$1(..);
        return;
    }

    public ButtonComponent$Action$RestorePurchases$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ButtonComponent$Action$RestorePurchases$1.invoke();
        return ButtonComponent$Action$RestorePurchases$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.ButtonComponent.Action.RestorePurchases", ButtonComponent$Action$RestorePurchases.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Action$Unknown
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Action$Unknown {
    private static final y63 $cachedSerializer$delegate;
    public static final ButtonComponent$Action$Unknown INSTANCE;

    static <clinit>() {
        new ButtonComponent$Action$Unknown();
        INSTANCE = new ButtonComponent$Action$Unknown(..);
        a.a(LazyThreadSafetyMode.e, ButtonComponent$Action$Unknown$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private ButtonComponent$Action$Unknown() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        ButtonComponent$Action$Unknown.get$cachedSerializer();
        return ButtonComponent$Action$Unknown.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Action$Unknown$1
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class ButtonComponent$Action$Unknown$1 extends Lambda {
    public static final ButtonComponent$Action$Unknown$1 INSTANCE;

    static <clinit>() {
        new ButtonComponent$Action$Unknown$1();
        INSTANCE = new ButtonComponent$Action$Unknown$1(..);
        return;
    }

    public ButtonComponent$Action$Unknown$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ButtonComponent$Action$Unknown$1.invoke();
        return ButtonComponent$Action$Unknown$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.ButtonComponent.Action.Unknown", ButtonComponent$Action$Unknown.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Action$WorkflowTrigger
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Action$WorkflowTrigger {
    private static final y63 $cachedSerializer$delegate;
    public static final ButtonComponent$Action$WorkflowTrigger INSTANCE;

    static <clinit>() {
        new ButtonComponent$Action$WorkflowTrigger();
        INSTANCE = new ButtonComponent$Action$WorkflowTrigger(..);
        a.a(LazyThreadSafetyMode.e, ButtonComponent$Action$WorkflowTrigger$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private ButtonComponent$Action$WorkflowTrigger() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        ButtonComponent$Action$WorkflowTrigger.get$cachedSerializer();
        return ButtonComponent$Action$WorkflowTrigger.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Action$WorkflowTrigger$1
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class ButtonComponent$Action$WorkflowTrigger$1 extends Lambda {
    public static final ButtonComponent$Action$WorkflowTrigger$1 INSTANCE;

    static <clinit>() {
        new ButtonComponent$Action$WorkflowTrigger$1();
        INSTANCE = new ButtonComponent$Action$WorkflowTrigger$1(..);
        return;
    }

    public ButtonComponent$Action$WorkflowTrigger$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ButtonComponent$Action$WorkflowTrigger$1.invoke();
        return ButtonComponent$Action$WorkflowTrigger$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.ButtonComponent.Action.WorkflowTrigger", ButtonComponent$Action$WorkflowTrigger.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Companion {
    private ButtonComponent$Companion() {
        new Object();
        return;
    }

    public ButtonComponent$Companion(DefaultConstructorMarker p0) {
        new ButtonComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ButtonComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Destination
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public abstract class ButtonComponent$Destination {
    public static final ButtonComponent$Destination$Companion Companion;

    static <clinit>() {
        Companion = ButtonComponent$Destination$Companion.$$INSTANCE;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Destination$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Destination$Companion {
    static final ButtonComponent$Destination$Companion $$INSTANCE;

    static <clinit>() {
        new ButtonComponent$Destination$Companion();
        $$INSTANCE = new ButtonComponent$Destination$Companion(..);
        return;
    }

    private ButtonComponent$Destination$Companion() {
        new Object();
        return;
    }

    public final KSerializer serializer() {
        f35.a.getOrCreateKotlinClass(ButtonComponent$Destination.class);
        f35.a.getOrCreateKotlinClass(ButtonComponent$Destination$CustomerCenter.class);
        f35.a.getOrCreateKotlinClass(ButtonComponent$Destination$PrivacyPolicy.class);
        f35.a.getOrCreateKotlinClass(ButtonComponent$Destination$Sheet.class);
        f35.a.getOrCreateKotlinClass(ButtonComponent$Destination$Terms.class);
        f35.a.getOrCreateKotlinClass(ButtonComponent$Destination$Unknown.class);
        f35.a.getOrCreateKotlinClass(ButtonComponent$Destination$Url.class);
        new wm1("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.CustomerCenter", ButtonComponent$Destination$CustomerCenter.INSTANCE, v11);
        new wm1("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.Unknown", ButtonComponent$Destination$Unknown.INSTANCE, "com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.CustomerCenter");
        new ke5("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination", g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), 6, 4);
        return new ke5(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Destination$CustomerCenter
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Destination$CustomerCenter {
    private static final y63 $cachedSerializer$delegate;
    public static final ButtonComponent$Destination$CustomerCenter INSTANCE;

    static <clinit>() {
        new ButtonComponent$Destination$CustomerCenter();
        INSTANCE = new ButtonComponent$Destination$CustomerCenter(..);
        a.a(LazyThreadSafetyMode.e, ButtonComponent$Destination$CustomerCenter$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private ButtonComponent$Destination$CustomerCenter() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        ButtonComponent$Destination$CustomerCenter.get$cachedSerializer();
        return ButtonComponent$Destination$CustomerCenter.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Destination$CustomerCenter$1
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class ButtonComponent$Destination$CustomerCenter$1 extends Lambda {
    public static final ButtonComponent$Destination$CustomerCenter$1 INSTANCE;

    static <clinit>() {
        new ButtonComponent$Destination$CustomerCenter$1();
        INSTANCE = new ButtonComponent$Destination$CustomerCenter$1(..);
        return;
    }

    public ButtonComponent$Destination$CustomerCenter$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ButtonComponent$Destination$CustomerCenter$1.invoke();
        return ButtonComponent$Destination$CustomerCenter$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.CustomerCenter", ButtonComponent$Destination$CustomerCenter.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Destination$PrivacyPolicy
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Destination$PrivacyPolicy {
    public static final ButtonComponent$Destination$PrivacyPolicy$Companion Companion;
    private final ButtonComponent$UrlMethod method;
    private final String urlLid;

    static <clinit>() {
        new ButtonComponent$Destination$PrivacyPolicy$Companion(0);
        Companion = new ButtonComponent$Destination$PrivacyPolicy$Companion(..);
        return;
    }

    private ButtonComponent$Destination$PrivacyPolicy(int p0, String p1, ButtonComponent$UrlMethod p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        urlLid = p1;
        method = p2;
        return;
      L_d:
        ButtonComponent$Destination$PrivacyPolicy$$serializer.getDescriptor();
        de4.H(p0, 3, ButtonComponent$Destination$PrivacyPolicy$$serializer.getDescriptor(..));
        throw 0;
    }

    public ButtonComponent$Destination$PrivacyPolicy(int p0, String p1, ButtonComponent$UrlMethod p2, ih5 p3, DefaultConstructorMarker p4) {
        new ButtonComponent$Destination$PrivacyPolicy(p0, p1, p2, p3);
        return;
    }

    private ButtonComponent$Destination$PrivacyPolicy(String p0, ButtonComponent$UrlMethod p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        urlLid = p0;
        method = p1;
        return;
    }

    public ButtonComponent$Destination$PrivacyPolicy(String p0, ButtonComponent$UrlMethod p1, DefaultConstructorMarker p2) {
        new ButtonComponent$Destination$PrivacyPolicy(p0, p1);
        return;
    }

    public static ButtonComponent$Destination$PrivacyPolicy copy-26kQY28$default(ButtonComponent$Destination$PrivacyPolicy p0, String p1, ButtonComponent$UrlMethod p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy-26kQY28(urlLid, method);
        return ButtonComponent$Destination$PrivacyPolicy.copy-26kQY28(..);
    }

    public static final void write$Self$purchases_defaultsRelease(ButtonComponent$Destination$PrivacyPolicy p0, lp0 p1, SerialDescriptor p2) {
        LocalizationKey.box-impl(urlLid);
        p1.V(p2, 0, LocalizationKey$$serializer.INSTANCE, LocalizationKey.box-impl(..));
        p1.V(p2, 1, UrlMethodDeserializer.INSTANCE, method);
        return;
    }

    public final String component1-z7Tp-4o() {
        return urlLid;
    }

    public final ButtonComponent$UrlMethod component2() {
        return method;
    }

    public final ButtonComponent$Destination$PrivacyPolicy copy-26kQY28(String p0, ButtonComponent$UrlMethod p1) {
        p0.getClass();
        p1.getClass();
        new ButtonComponent$Destination$PrivacyPolicy(p0, p1, 0);
        return new ButtonComponent$Destination$PrivacyPolicy(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        LocalizationKey.equals-impl0(urlLid, urlLid);
        if (if-nez(LocalizationKey.equals-impl0(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(method, method)) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final ButtonComponent$UrlMethod getMethod() {
        return method;
    }

    public final String getUrlLid-z7Tp-4o() {
        return urlLid;
    }

    public int hashCode() {
        LocalizationKey.hashCode-impl(urlLid);
        method.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PrivacyPolicy(urlLid=");
        LocalizationKey.toString-impl(urlLid);
        new StringBuilder(..).append(LocalizationKey.toString-impl(..));
        new StringBuilder(..).append(", method=");
        new StringBuilder(..).append(method);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Destination$PrivacyPolicy$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Destination$PrivacyPolicy$$serializer {
    public static final ButtonComponent$Destination$PrivacyPolicy$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ButtonComponent$Destination$PrivacyPolicy$$serializer();
        INSTANCE = new ButtonComponent$Destination$PrivacyPolicy$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.PrivacyPolicy", new ButtonComponent$Destination$PrivacyPolicy$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("urlLid", 0);
        PluginGeneratedSerialDescriptor.j("method", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ButtonComponent$Destination$PrivacyPolicy$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public ButtonComponent$Destination$PrivacyPolicy deserialize(Decoder p0) {
        p0.getClass();
        ButtonComponent$Destination$PrivacyPolicy$$serializer.getDescriptor();
        p0.a(ButtonComponent$Destination$PrivacyPolicy$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_4d;
        Decoder.a(..).u(ButtonComponent$Destination$PrivacyPolicy$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_4b;
        if (if-eqz(kp0.u(..))) goto L_2f;
        if (if-ne(kp0.u(..), 1)) goto L_2b;
        Decoder.a(..).c0(ButtonComponent$Destination$PrivacyPolicy$$serializer.getDescriptor(..), 1, UrlMethodDeserializer.INSTANCE, 0);
      L_2b:
        l61.f(kp0.c0(..));
        return 0;
      L_2f:
        if (if-eqz(0)) goto L_38;
        LocalizationKey.box-impl(0);
      L_38:
      L_39:
        Decoder.a(..).c0(ButtonComponent$Destination$PrivacyPolicy$$serializer.getDescriptor(..), 0, LocalizationKey$$serializer.INSTANCE, 0);
        if (if-eqz(kp0.c0(..))) goto L_47;
        kp0.c0(..).unbox-impl();
      L_47:
      L_48:
      L_4b:
      L_4d:
        Decoder.a(..).b(ButtonComponent$Destination$PrivacyPolicy$$serializer.getDescriptor(..));
        new ButtonComponent$Destination$PrivacyPolicy(0, 0, kp0.c0(..), 0, 0);
        return new ButtonComponent$Destination$PrivacyPolicy(..);
    }

    public Object deserialize(Decoder p0) {
        ButtonComponent$Destination$PrivacyPolicy$$serializer.deserialize(p0);
        return ButtonComponent$Destination$PrivacyPolicy$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ButtonComponent$Destination$PrivacyPolicy$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ButtonComponent$Destination$PrivacyPolicy p1) {
        p0.getClass();
        p1.getClass();
        ButtonComponent$Destination$PrivacyPolicy$$serializer.getDescriptor();
        p0.a(ButtonComponent$Destination$PrivacyPolicy$$serializer.getDescriptor(..));
        ButtonComponent$Destination$PrivacyPolicy.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ButtonComponent$Destination$PrivacyPolicy$$serializer.getDescriptor(..));
        Encoder.a(..).b(ButtonComponent$Destination$PrivacyPolicy$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ButtonComponent$Destination$PrivacyPolicy$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Destination$PrivacyPolicy$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Destination$PrivacyPolicy$Companion {
    private ButtonComponent$Destination$PrivacyPolicy$Companion() {
        new Object();
        return;
    }

    public ButtonComponent$Destination$PrivacyPolicy$Companion(DefaultConstructorMarker p0) {
        new ButtonComponent$Destination$PrivacyPolicy$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ButtonComponent$Destination$PrivacyPolicy$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Destination$Sheet
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Destination$Sheet {
    public static final ButtonComponent$Destination$Sheet$Companion Companion;
    private final boolean backgroundBlur;
    private final String id;
    private final String name;
    private final Size size;
    private final StackComponent stack;

    static <clinit>() {
        new ButtonComponent$Destination$Sheet$Companion(0);
        Companion = new ButtonComponent$Destination$Sheet$Companion(..);
        return;
    }

    public ButtonComponent$Destination$Sheet() {
        new ButtonComponent$Destination$Sheet(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public ButtonComponent$Destination$Sheet(int p0, String p1, String p2, StackComponent p3, boolean p4, Size p5, ih5 p6) {
        new Object();
        if (if-nez(p6)) goto L_9;
      L_9:
        id = "";
        if (if-nez("")) goto L_13;
        name = 0;
      L_13:
        name = p2;
      L_15:
        if (if-nez("")) goto L_1c;
        stack = 0;
      L_1c:
        stack = p3;
      L_1e:
        if (if-nez("")) goto L_26;
        backgroundBlur = 0;
      L_26:
        backgroundBlur = p4;
      L_28:
        if (if-nez(p0)) goto L_2f;
        size = 0;
        return;
      L_2f:
        size = p5;
        return;
    }

    public ButtonComponent$Destination$Sheet(String p0, String p1, StackComponent p2, boolean p3, Size p4) {
        p0.getClass();
        new Object();
        id = p0;
        name = p1;
        stack = p2;
        backgroundBlur = p3;
        size = p4;
        return;
    }

    public ButtonComponent$Destination$Sheet(String p0, String p1, StackComponent p2, boolean p3, Size p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_11;
      L_11:
        if (if-eqz(p6)) goto L_16;
      L_16:
        if (if-eqz(p5)) goto L_21;
      L_21:
      L_27:
        new ButtonComponent$Destination$Sheet("", this, "", 0, 0);
        return;
    }

    public static ButtonComponent$Destination$Sheet copy$default(ButtonComponent$Destination$Sheet p0, String p1, String p2, StackComponent p3, boolean p4, Size p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_c;
      L_c:
        if (if-eqz(p7)) goto L_12;
      L_12:
        if (if-eqz(p7)) goto L_18;
      L_18:
        if (if-eqz(p6)) goto L_1e;
      L_1e:
        p0.copy(id, name, stack, backgroundBlur, size);
        return ButtonComponent$Destination$Sheet.copy(..);
    }

    public static void getBackgroundBlur$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(ButtonComponent$Destination$Sheet p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        Intrinsics.c(id, "");
        if (if-nez(Intrinsics.c(..))) goto L_17;
      L_11:
        p1.U(p2, 0, id);
      L_17:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1e;
      L_1e:
        if (if-eqz(name)) goto L_2a;
      L_22:
        p1.A(p2, 1, bw5.a, name);
      L_2a:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_31;
      L_31:
        if (if-eqz(stack)) goto L_3d;
      L_35:
        p1.A(p2, 2, StackComponent$$serializer.INSTANCE, stack);
      L_3d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_44;
      L_44:
        if (if-eqz(backgroundBlur)) goto L_4e;
      L_48:
        p1.T(p2, 3, backgroundBlur);
      L_4e:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_55;
      L_55:
        if (if-eqz(size)) goto L_61;
      L_59:
        p1.A(p2, 4, Size$$serializer.INSTANCE, size);
      L_61:
        return;
    }

    public final String component1() {
        return id;
    }

    public final String component2() {
        return name;
    }

    public final StackComponent component3() {
        return stack;
    }

    public final boolean component4() {
        return backgroundBlur;
    }

    public final Size component5() {
        return size;
    }

    public final ButtonComponent$Destination$Sheet copy(String p0, String p1, StackComponent p2, boolean p3, Size p4) {
        p0.getClass();
        new ButtonComponent$Destination$Sheet(p0, p1, p2, p3, p4);
        return new ButtonComponent$Destination$Sheet(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(id, id);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(stack, stack);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        if (if-eq(backgroundBlur, backgroundBlur)) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        return 1;
    }

    public final boolean getBackgroundBlur() {
        return backgroundBlur;
    }

    public final String getId() {
        return id;
    }

    public final String getName() {
        return name;
    }

    public final Size getSize() {
        return size;
    }

    public final StackComponent getStack() {
        return stack;
    }

    public int hashCode() {
        id.hashCode();
        if (if-nez(name)) goto L_10;
      L_10:
        0.hashCode();
      L_14:
        if (if-nez(stack)) goto L_1c;
      L_1c:
        0.hashCode();
      L_20:
        xp5.e(String.hashCode(..), 31, backgroundBlur);
        if (if-nez(size)) goto L_2d;
      L_2d:
        size.hashCode();
      L_31:
        return xp5.e(..);
    }

    public String toString() {
        new StringBuilder("Sheet(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", name=");
        new StringBuilder(..).append(name);
        new StringBuilder(..).append(", stack=");
        new StringBuilder(..).append(stack);
        new StringBuilder(..).append(", backgroundBlur=");
        new StringBuilder(..).append(backgroundBlur);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Destination$Sheet$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Destination$Sheet$$serializer {
    public static final ButtonComponent$Destination$Sheet$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ButtonComponent$Destination$Sheet$$serializer();
        INSTANCE = new ButtonComponent$Destination$Sheet$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.Sheet", new ButtonComponent$Destination$Sheet$$serializer(..), 5);
        PluginGeneratedSerialDescriptor.j("id", 1);
        PluginGeneratedSerialDescriptor.j("name", 1);
        PluginGeneratedSerialDescriptor.j("stack", 1);
        PluginGeneratedSerialDescriptor.j("background_blur", 1);
        PluginGeneratedSerialDescriptor.j("size", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ButtonComponent$Destination$Sheet$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(bw5.a);
        np3.H(StackComponent$$serializer.INSTANCE);
        np3.H(Size$$serializer.INSTANCE);
        return 5;
    }

    public ButtonComponent$Destination$Sheet deserialize(Decoder p0) {
        p0.getClass();
        ButtonComponent$Destination$Sheet$$serializer.getDescriptor();
        p0.a(ButtonComponent$Destination$Sheet$$serializer.getDescriptor(..));
      L_15:
        if (if-eqz(1)) goto L_63;
        Decoder.a(..).u(ButtonComponent$Destination$Sheet$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_61;
        if (if-eqz(kp0.u(..))) goto L_5a;
        if (if-eq(kp0.u(..), 1)) goto L_4e;
        if (if-eq(kp0.u(..), 2)) goto L_42;
        if (if-eq(kp0.u(..), 3)) goto L_3b;
        if (if-ne(kp0.u(..), 4)) goto L_37;
        Decoder.a(..).a0(ButtonComponent$Destination$Sheet$$serializer.getDescriptor(..), 4, Size$$serializer.INSTANCE, 0);
      L_37:
        l61.f(kp0.a0(..));
        return 0;
      L_3b:
        Decoder.a(..).W(ButtonComponent$Destination$Sheet$$serializer.getDescriptor(..), 4);
      L_42:
        Decoder.a(..).a0(ButtonComponent$Destination$Sheet$$serializer.getDescriptor(..), 4, StackComponent$$serializer.INSTANCE, 0);
      L_4e:
        Decoder.a(..).a0(ButtonComponent$Destination$Sheet$$serializer.getDescriptor(..), 1, bw5.a, 0);
      L_5a:
        Decoder.a(..).r(ButtonComponent$Destination$Sheet$$serializer.getDescriptor(..), 0);
      L_61:
      L_63:
        Decoder.a(..).b(ButtonComponent$Destination$Sheet$$serializer.getDescriptor(..));
        new ButtonComponent$Destination$Sheet(0, kp0.r(..), kp0.a0(..), kp0.a0(..), kp0.W(..), kp0.a0(..), 0);
        return new ButtonComponent$Destination$Sheet(..);
    }

    public Object deserialize(Decoder p0) {
        ButtonComponent$Destination$Sheet$$serializer.deserialize(p0);
        return ButtonComponent$Destination$Sheet$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ButtonComponent$Destination$Sheet$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ButtonComponent$Destination$Sheet p1) {
        p0.getClass();
        p1.getClass();
        ButtonComponent$Destination$Sheet$$serializer.getDescriptor();
        p0.a(ButtonComponent$Destination$Sheet$$serializer.getDescriptor(..));
        ButtonComponent$Destination$Sheet.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ButtonComponent$Destination$Sheet$$serializer.getDescriptor(..));
        Encoder.a(..).b(ButtonComponent$Destination$Sheet$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ButtonComponent$Destination$Sheet$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Destination$Sheet$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Destination$Sheet$Companion {
    private ButtonComponent$Destination$Sheet$Companion() {
        new Object();
        return;
    }

    public ButtonComponent$Destination$Sheet$Companion(DefaultConstructorMarker p0) {
        new ButtonComponent$Destination$Sheet$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ButtonComponent$Destination$Sheet$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Destination$Terms
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Destination$Terms {
    public static final ButtonComponent$Destination$Terms$Companion Companion;
    private final ButtonComponent$UrlMethod method;
    private final String urlLid;

    static <clinit>() {
        new ButtonComponent$Destination$Terms$Companion(0);
        Companion = new ButtonComponent$Destination$Terms$Companion(..);
        return;
    }

    private ButtonComponent$Destination$Terms(int p0, String p1, ButtonComponent$UrlMethod p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        urlLid = p1;
        method = p2;
        return;
      L_d:
        ButtonComponent$Destination$Terms$$serializer.getDescriptor();
        de4.H(p0, 3, ButtonComponent$Destination$Terms$$serializer.getDescriptor(..));
        throw 0;
    }

    public ButtonComponent$Destination$Terms(int p0, String p1, ButtonComponent$UrlMethod p2, ih5 p3, DefaultConstructorMarker p4) {
        new ButtonComponent$Destination$Terms(p0, p1, p2, p3);
        return;
    }

    private ButtonComponent$Destination$Terms(String p0, ButtonComponent$UrlMethod p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        urlLid = p0;
        method = p1;
        return;
    }

    public ButtonComponent$Destination$Terms(String p0, ButtonComponent$UrlMethod p1, DefaultConstructorMarker p2) {
        new ButtonComponent$Destination$Terms(p0, p1);
        return;
    }

    public static ButtonComponent$Destination$Terms copy-26kQY28$default(ButtonComponent$Destination$Terms p0, String p1, ButtonComponent$UrlMethod p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy-26kQY28(urlLid, method);
        return ButtonComponent$Destination$Terms.copy-26kQY28(..);
    }

    public static final void write$Self$purchases_defaultsRelease(ButtonComponent$Destination$Terms p0, lp0 p1, SerialDescriptor p2) {
        LocalizationKey.box-impl(urlLid);
        p1.V(p2, 0, LocalizationKey$$serializer.INSTANCE, LocalizationKey.box-impl(..));
        p1.V(p2, 1, UrlMethodDeserializer.INSTANCE, method);
        return;
    }

    public final String component1-z7Tp-4o() {
        return urlLid;
    }

    public final ButtonComponent$UrlMethod component2() {
        return method;
    }

    public final ButtonComponent$Destination$Terms copy-26kQY28(String p0, ButtonComponent$UrlMethod p1) {
        p0.getClass();
        p1.getClass();
        new ButtonComponent$Destination$Terms(p0, p1, 0);
        return new ButtonComponent$Destination$Terms(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        LocalizationKey.equals-impl0(urlLid, urlLid);
        if (if-nez(LocalizationKey.equals-impl0(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(method, method)) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final ButtonComponent$UrlMethod getMethod() {
        return method;
    }

    public final String getUrlLid-z7Tp-4o() {
        return urlLid;
    }

    public int hashCode() {
        LocalizationKey.hashCode-impl(urlLid);
        method.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Terms(urlLid=");
        LocalizationKey.toString-impl(urlLid);
        new StringBuilder(..).append(LocalizationKey.toString-impl(..));
        new StringBuilder(..).append(", method=");
        new StringBuilder(..).append(method);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Destination$Terms$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Destination$Terms$$serializer {
    public static final ButtonComponent$Destination$Terms$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ButtonComponent$Destination$Terms$$serializer();
        INSTANCE = new ButtonComponent$Destination$Terms$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.Terms", new ButtonComponent$Destination$Terms$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("urlLid", 0);
        PluginGeneratedSerialDescriptor.j("method", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ButtonComponent$Destination$Terms$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public ButtonComponent$Destination$Terms deserialize(Decoder p0) {
        p0.getClass();
        ButtonComponent$Destination$Terms$$serializer.getDescriptor();
        p0.a(ButtonComponent$Destination$Terms$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_4d;
        Decoder.a(..).u(ButtonComponent$Destination$Terms$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_4b;
        if (if-eqz(kp0.u(..))) goto L_2f;
        if (if-ne(kp0.u(..), 1)) goto L_2b;
        Decoder.a(..).c0(ButtonComponent$Destination$Terms$$serializer.getDescriptor(..), 1, UrlMethodDeserializer.INSTANCE, 0);
      L_2b:
        l61.f(kp0.c0(..));
        return 0;
      L_2f:
        if (if-eqz(0)) goto L_38;
        LocalizationKey.box-impl(0);
      L_38:
      L_39:
        Decoder.a(..).c0(ButtonComponent$Destination$Terms$$serializer.getDescriptor(..), 0, LocalizationKey$$serializer.INSTANCE, 0);
        if (if-eqz(kp0.c0(..))) goto L_47;
        kp0.c0(..).unbox-impl();
      L_47:
      L_48:
      L_4b:
      L_4d:
        Decoder.a(..).b(ButtonComponent$Destination$Terms$$serializer.getDescriptor(..));
        new ButtonComponent$Destination$Terms(0, 0, kp0.c0(..), 0, 0);
        return new ButtonComponent$Destination$Terms(..);
    }

    public Object deserialize(Decoder p0) {
        ButtonComponent$Destination$Terms$$serializer.deserialize(p0);
        return ButtonComponent$Destination$Terms$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ButtonComponent$Destination$Terms$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ButtonComponent$Destination$Terms p1) {
        p0.getClass();
        p1.getClass();
        ButtonComponent$Destination$Terms$$serializer.getDescriptor();
        p0.a(ButtonComponent$Destination$Terms$$serializer.getDescriptor(..));
        ButtonComponent$Destination$Terms.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ButtonComponent$Destination$Terms$$serializer.getDescriptor(..));
        Encoder.a(..).b(ButtonComponent$Destination$Terms$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ButtonComponent$Destination$Terms$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Destination$Terms$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Destination$Terms$Companion {
    private ButtonComponent$Destination$Terms$Companion() {
        new Object();
        return;
    }

    public ButtonComponent$Destination$Terms$Companion(DefaultConstructorMarker p0) {
        new ButtonComponent$Destination$Terms$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ButtonComponent$Destination$Terms$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Destination$Unknown
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Destination$Unknown {
    private static final y63 $cachedSerializer$delegate;
    public static final ButtonComponent$Destination$Unknown INSTANCE;

    static <clinit>() {
        new ButtonComponent$Destination$Unknown();
        INSTANCE = new ButtonComponent$Destination$Unknown(..);
        a.a(LazyThreadSafetyMode.e, ButtonComponent$Destination$Unknown$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private ButtonComponent$Destination$Unknown() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        ButtonComponent$Destination$Unknown.get$cachedSerializer();
        return ButtonComponent$Destination$Unknown.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Destination$Unknown$1
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class ButtonComponent$Destination$Unknown$1 extends Lambda {
    public static final ButtonComponent$Destination$Unknown$1 INSTANCE;

    static <clinit>() {
        new ButtonComponent$Destination$Unknown$1();
        INSTANCE = new ButtonComponent$Destination$Unknown$1(..);
        return;
    }

    public ButtonComponent$Destination$Unknown$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ButtonComponent$Destination$Unknown$1.invoke();
        return ButtonComponent$Destination$Unknown$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.Unknown", ButtonComponent$Destination$Unknown.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Destination$Url
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Destination$Url {
    public static final ButtonComponent$Destination$Url$Companion Companion;
    private final ButtonComponent$UrlMethod method;
    private final String urlLid;

    static <clinit>() {
        new ButtonComponent$Destination$Url$Companion(0);
        Companion = new ButtonComponent$Destination$Url$Companion(..);
        return;
    }

    private ButtonComponent$Destination$Url(int p0, String p1, ButtonComponent$UrlMethod p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        urlLid = p1;
        method = p2;
        return;
      L_d:
        ButtonComponent$Destination$Url$$serializer.getDescriptor();
        de4.H(p0, 3, ButtonComponent$Destination$Url$$serializer.getDescriptor(..));
        throw 0;
    }

    public ButtonComponent$Destination$Url(int p0, String p1, ButtonComponent$UrlMethod p2, ih5 p3, DefaultConstructorMarker p4) {
        new ButtonComponent$Destination$Url(p0, p1, p2, p3);
        return;
    }

    private ButtonComponent$Destination$Url(String p0, ButtonComponent$UrlMethod p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        urlLid = p0;
        method = p1;
        return;
    }

    public ButtonComponent$Destination$Url(String p0, ButtonComponent$UrlMethod p1, DefaultConstructorMarker p2) {
        new ButtonComponent$Destination$Url(p0, p1);
        return;
    }

    public static ButtonComponent$Destination$Url copy-26kQY28$default(ButtonComponent$Destination$Url p0, String p1, ButtonComponent$UrlMethod p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy-26kQY28(urlLid, method);
        return ButtonComponent$Destination$Url.copy-26kQY28(..);
    }

    public static final void write$Self$purchases_defaultsRelease(ButtonComponent$Destination$Url p0, lp0 p1, SerialDescriptor p2) {
        LocalizationKey.box-impl(urlLid);
        p1.V(p2, 0, LocalizationKey$$serializer.INSTANCE, LocalizationKey.box-impl(..));
        p1.V(p2, 1, UrlMethodDeserializer.INSTANCE, method);
        return;
    }

    public final String component1-z7Tp-4o() {
        return urlLid;
    }

    public final ButtonComponent$UrlMethod component2() {
        return method;
    }

    public final ButtonComponent$Destination$Url copy-26kQY28(String p0, ButtonComponent$UrlMethod p1) {
        p0.getClass();
        p1.getClass();
        new ButtonComponent$Destination$Url(p0, p1, 0);
        return new ButtonComponent$Destination$Url(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        LocalizationKey.equals-impl0(urlLid, urlLid);
        if (if-nez(LocalizationKey.equals-impl0(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(method, method)) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final ButtonComponent$UrlMethod getMethod() {
        return method;
    }

    public final String getUrlLid-z7Tp-4o() {
        return urlLid;
    }

    public int hashCode() {
        LocalizationKey.hashCode-impl(urlLid);
        method.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Url(urlLid=");
        LocalizationKey.toString-impl(urlLid);
        new StringBuilder(..).append(LocalizationKey.toString-impl(..));
        new StringBuilder(..).append(", method=");
        new StringBuilder(..).append(method);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Destination$Url$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Destination$Url$$serializer {
    public static final ButtonComponent$Destination$Url$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ButtonComponent$Destination$Url$$serializer();
        INSTANCE = new ButtonComponent$Destination$Url$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.Url", new ButtonComponent$Destination$Url$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("urlLid", 0);
        PluginGeneratedSerialDescriptor.j("method", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ButtonComponent$Destination$Url$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public ButtonComponent$Destination$Url deserialize(Decoder p0) {
        p0.getClass();
        ButtonComponent$Destination$Url$$serializer.getDescriptor();
        p0.a(ButtonComponent$Destination$Url$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_4d;
        Decoder.a(..).u(ButtonComponent$Destination$Url$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_4b;
        if (if-eqz(kp0.u(..))) goto L_2f;
        if (if-ne(kp0.u(..), 1)) goto L_2b;
        Decoder.a(..).c0(ButtonComponent$Destination$Url$$serializer.getDescriptor(..), 1, UrlMethodDeserializer.INSTANCE, 0);
      L_2b:
        l61.f(kp0.c0(..));
        return 0;
      L_2f:
        if (if-eqz(0)) goto L_38;
        LocalizationKey.box-impl(0);
      L_38:
      L_39:
        Decoder.a(..).c0(ButtonComponent$Destination$Url$$serializer.getDescriptor(..), 0, LocalizationKey$$serializer.INSTANCE, 0);
        if (if-eqz(kp0.c0(..))) goto L_47;
        kp0.c0(..).unbox-impl();
      L_47:
      L_48:
      L_4b:
      L_4d:
        Decoder.a(..).b(ButtonComponent$Destination$Url$$serializer.getDescriptor(..));
        new ButtonComponent$Destination$Url(0, 0, kp0.c0(..), 0, 0);
        return new ButtonComponent$Destination$Url(..);
    }

    public Object deserialize(Decoder p0) {
        ButtonComponent$Destination$Url$$serializer.deserialize(p0);
        return ButtonComponent$Destination$Url$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ButtonComponent$Destination$Url$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ButtonComponent$Destination$Url p1) {
        p0.getClass();
        p1.getClass();
        ButtonComponent$Destination$Url$$serializer.getDescriptor();
        p0.a(ButtonComponent$Destination$Url$$serializer.getDescriptor(..));
        ButtonComponent$Destination$Url.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ButtonComponent$Destination$Url$$serializer.getDescriptor(..));
        Encoder.a(..).b(ButtonComponent$Destination$Url$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ButtonComponent$Destination$Url$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$Destination$Url$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$Destination$Url$Companion {
    private ButtonComponent$Destination$Url$Companion() {
        new Object();
        return;
    }

    public ButtonComponent$Destination$Url$Companion(DefaultConstructorMarker p0) {
        new ButtonComponent$Destination$Url$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ButtonComponent$Destination$Url$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$UrlMethod
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$UrlMethod extends Enum {
    private static final ButtonComponent$UrlMethod[] $VALUES;
    public static final ButtonComponent$UrlMethod$Companion Companion;
    public static final ButtonComponent$UrlMethod DEEP_LINK;
    public static final ButtonComponent$UrlMethod EXTERNAL_BROWSER;
    public static final ButtonComponent$UrlMethod IN_APP_BROWSER;
    public static final ButtonComponent$UrlMethod UNKNOWN;

    private static final ButtonComponent$UrlMethod[] $values() {
        return v0;
    }

    static <clinit>() {
        new ButtonComponent$UrlMethod("IN_APP_BROWSER", 0);
        IN_APP_BROWSER = new ButtonComponent$UrlMethod(..);
        new ButtonComponent$UrlMethod("EXTERNAL_BROWSER", 1);
        EXTERNAL_BROWSER = new ButtonComponent$UrlMethod(..);
        new ButtonComponent$UrlMethod("DEEP_LINK", 2);
        DEEP_LINK = new ButtonComponent$UrlMethod(..);
        new ButtonComponent$UrlMethod("UNKNOWN", 3);
        UNKNOWN = new ButtonComponent$UrlMethod(..);
        ButtonComponent$UrlMethod.$values();
        $VALUES = ButtonComponent$UrlMethod.$values(..);
        new ButtonComponent$UrlMethod$Companion(0);
        Companion = new ButtonComponent$UrlMethod$Companion(..);
        return;
    }

    private ButtonComponent$UrlMethod(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static ButtonComponent$UrlMethod valueOf(String p0) {
        Enum.valueOf(ButtonComponent$UrlMethod.class, p0);
        return Enum.valueOf(..);
    }

    public static ButtonComponent$UrlMethod[] values() {
        ButtonComponent$UrlMethod.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ButtonComponent$UrlMethod$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ButtonComponent$UrlMethod$Companion {
    private ButtonComponent$UrlMethod$Companion() {
        new Object();
        return;
    }

    public ButtonComponent$UrlMethod$Companion(DefaultConstructorMarker p0) {
        new ButtonComponent$UrlMethod$Companion();
        return;
    }

    public final KSerializer serializer() {
        return UrlMethodDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CarouselComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CarouselComponent$$serializer {
    public static final CarouselComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CarouselComponent$$serializer();
        INSTANCE = new CarouselComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("carousel", new CarouselComponent$$serializer(..), 20);
        PluginGeneratedSerialDescriptor.j("pages", 0);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("initial_page_index", 1);
        PluginGeneratedSerialDescriptor.j("page_alignment", 0);
        PluginGeneratedSerialDescriptor.j("size", 1);
        PluginGeneratedSerialDescriptor.j("page_peek", 1);
        PluginGeneratedSerialDescriptor.j("page_spacing", 1);
        PluginGeneratedSerialDescriptor.j("background_color", 1);
        PluginGeneratedSerialDescriptor.j("background", 1);
        PluginGeneratedSerialDescriptor.j("padding", 1);
        PluginGeneratedSerialDescriptor.j("margin", 1);
        PluginGeneratedSerialDescriptor.j("shape", 1);
        PluginGeneratedSerialDescriptor.j("border", 1);
        PluginGeneratedSerialDescriptor.j("shadow", 1);
        PluginGeneratedSerialDescriptor.j("page_control", 1);
        PluginGeneratedSerialDescriptor.j("loop", 1);
        PluginGeneratedSerialDescriptor.j("auto_advance", 1);
        PluginGeneratedSerialDescriptor.j("overrides", 1);
        PluginGeneratedSerialDescriptor.j("name", 1);
        PluginGeneratedSerialDescriptor.j("state_updates", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CarouselComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        CarouselComponent.access$get$childSerializers$cp();
        np3.H(z30.a);
        np3.H(cq2.a);
        np3.H(cq2.a);
        np3.H(lx1.a);
        np3.H(ColorScheme$$serializer.INSTANCE);
        np3.H(BackgroundDeserializer.INSTANCE);
        np3.H(ShapeDeserializer.INSTANCE);
        np3.H(Border$$serializer.INSTANCE);
        np3.H(Shadow$$serializer.INSTANCE);
        np3.H(CarouselComponent$PageControl$$serializer.INSTANCE);
        np3.H(z30.a);
        np3.H(CarouselComponent$AutoAdvancePages$$serializer.INSTANCE);
        np3.H(bw5.a);
        np3.H(CarouselComponent.access$get$childSerializers$cp(..));
        return 20;
    }

    public CarouselComponent deserialize(Decoder p0) {
        p0.getClass();
        CarouselComponent$$serializer.getDescriptor();
        p0.a(CarouselComponent$$serializer.getDescriptor(..));
        CarouselComponent.access$get$childSerializers$cp();
      L_35:
        if (if-eqz(1)) goto L_21c;
        Decoder.a(..).u(CarouselComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(CarouselComponent$$serializer.getDescriptor(..), 19, v27, 0);
      L_57:
      L_58:
      L_5a:
        Decoder.a(..).a0(CarouselComponent$$serializer.getDescriptor(..), 18, bw5.a, 0);
        Decoder.a(..).c0(CarouselComponent$$serializer.getDescriptor(..), 17, 18, 0);
        Decoder.a(..).a0(CarouselComponent$$serializer.getDescriptor(..), 16, CarouselComponent$AutoAdvancePages$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(CarouselComponent$$serializer.getDescriptor(..), 15, z30.a, 0);
        Decoder.a(..).a0(CarouselComponent$$serializer.getDescriptor(..), 14, CarouselComponent$PageControl$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(CarouselComponent$$serializer.getDescriptor(..), 13, Shadow$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(CarouselComponent$$serializer.getDescriptor(..), 12, Border$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(CarouselComponent$$serializer.getDescriptor(..), 11, ShapeDeserializer.INSTANCE, 0);
        Decoder.a(..).c0(CarouselComponent$$serializer.getDescriptor(..), 10, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(CarouselComponent$$serializer.getDescriptor(..), 9, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(CarouselComponent$$serializer.getDescriptor(..), 8, BackgroundDeserializer.INSTANCE, Padding$$serializer.INSTANCE);
      L_12c:
        Decoder.a(..).a0(CarouselComponent$$serializer.getDescriptor(..), 7, ColorScheme$$serializer.INSTANCE, 9);
      L_145:
        Decoder.a(..).a0(CarouselComponent$$serializer.getDescriptor(..), 6, lx1.a, 0);
      L_15f:
        Decoder.a(..).a0(CarouselComponent$$serializer.getDescriptor(..), 5, cq2.a, 0);
        Decoder.a(..).c0(CarouselComponent$$serializer.getDescriptor(..), 4, Size$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(CarouselComponent$$serializer.getDescriptor(..), 3, VerticalAlignmentDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(CarouselComponent$$serializer.getDescriptor(..), 2, cq2.a, 0);
        Decoder.a(..).a0(CarouselComponent$$serializer.getDescriptor(..), 1, z30.a, 0);
        Decoder.a(..).c0(CarouselComponent$$serializer.getDescriptor(..), 0, kp0.a0(..), 0);
      L_201:
      L_21c:
        Decoder.a(..).b(CarouselComponent$$serializer.getDescriptor(..));
        new CarouselComponent(0, kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), 0, kp0.a0(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..));
        return new CarouselComponent(..);
    }

    public Object deserialize(Decoder p0) {
        CarouselComponent$$serializer.deserialize(p0);
        return CarouselComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CarouselComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CarouselComponent p1) {
        p0.getClass();
        p1.getClass();
        CarouselComponent$$serializer.getDescriptor();
        p0.a(CarouselComponent$$serializer.getDescriptor(..));
        CarouselComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CarouselComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(CarouselComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CarouselComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CarouselComponent$AutoAdvancePages
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CarouselComponent$AutoAdvancePages {
    public static final CarouselComponent$AutoAdvancePages$Companion Companion;
    private final int msTimePerPage;
    private final int msTransitionTime;
    private final CarouselComponent$AutoAdvancePages$TransitionType transitionType;

    static <clinit>() {
        new CarouselComponent$AutoAdvancePages$Companion(0);
        Companion = new CarouselComponent$AutoAdvancePages$Companion(..);
        return;
    }

    public CarouselComponent$AutoAdvancePages(int p0, int p1, int p2, CarouselComponent$AutoAdvancePages$TransitionType p3, ih5 p4) {
        if (if-ne(3, p4)) goto L_17;
        new Object();
        msTimePerPage = p1;
        msTransitionTime = p2;
        if (if-nez(p0)) goto L_14;
        transitionType = 0;
        return;
      L_14:
        transitionType = p3;
        return;
      L_17:
        CarouselComponent$AutoAdvancePages$$serializer.getDescriptor();
        de4.H(p0, 3, CarouselComponent$AutoAdvancePages$$serializer.getDescriptor(..));
        throw 0;
    }

    public CarouselComponent$AutoAdvancePages(int p0, int p1, CarouselComponent$AutoAdvancePages$TransitionType p2) {
        new Object();
        msTimePerPage = p0;
        msTransitionTime = p1;
        transitionType = p2;
        return;
    }

    public CarouselComponent$AutoAdvancePages(int p0, int p1, CarouselComponent$AutoAdvancePages$TransitionType p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        new CarouselComponent$AutoAdvancePages(p0, p1, 0);
        return;
    }

    public static void getMsTimePerPage$annotations() {
        return;
    }

    public static void getMsTransitionTime$annotations() {
        return;
    }

    public static void getTransitionType$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CarouselComponent$AutoAdvancePages p0, lp0 p1, SerialDescriptor p2) {
        p1.N(0, msTimePerPage, p2);
        p1.N(1, msTransitionTime, p2);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_13;
      L_13:
        if (if-eqz(transitionType)) goto L_1f;
      L_17:
        p1.A(p2, 2, CarouselTransitionTypeDeserializer.INSTANCE, transitionType);
      L_1f:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(msTimePerPage, msTimePerPage)) goto L_13;
        return 0;
      L_13:
        if (if-eq(msTransitionTime, msTransitionTime)) goto L_1a;
        return 0;
      L_1a:
        if (if-eq(transitionType, transitionType)) goto L_21;
        return 0;
      L_21:
        return 1;
    }

    public final int getMsTimePerPage() {
        return msTimePerPage;
    }

    public final int getMsTransitionTime() {
        return msTransitionTime;
    }

    public final CarouselComponent$AutoAdvancePages$TransitionType getTransitionType() {
        return transitionType;
    }

    public int hashCode() {
        if (if-nez(transitionType)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        return msTimePerPage;
    }

    public String toString() {
        new StringBuilder("AutoAdvancePages(msTimePerPage=");
        new StringBuilder(..).append(msTimePerPage);
        new StringBuilder(..).append(", msTransitionTime=");
        new StringBuilder(..).append(msTransitionTime);
        new StringBuilder(..).append(", transitionType=");
        new StringBuilder(..).append(transitionType);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CarouselComponent$AutoAdvancePages$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CarouselComponent$AutoAdvancePages$$serializer {
    public static final CarouselComponent$AutoAdvancePages$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CarouselComponent$AutoAdvancePages$$serializer();
        INSTANCE = new CarouselComponent$AutoAdvancePages$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.CarouselComponent.AutoAdvancePages", new CarouselComponent$AutoAdvancePages$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("ms_time_per_page", 0);
        PluginGeneratedSerialDescriptor.j("ms_transition_time", 0);
        PluginGeneratedSerialDescriptor.j("transition_type", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CarouselComponent$AutoAdvancePages$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(CarouselTransitionTypeDeserializer.INSTANCE);
        return 3;
    }

    public CarouselComponent$AutoAdvancePages deserialize(Decoder p0) {
        p0.getClass();
        CarouselComponent$AutoAdvancePages$$serializer.getDescriptor();
        p0.a(CarouselComponent$AutoAdvancePages$$serializer.getDescriptor(..));
      L_13:
        if (if-eqz(1)) goto L_43;
        Decoder.a(..).u(CarouselComponent$AutoAdvancePages$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_41;
        if (if-eqz(kp0.u(..))) goto L_3a;
        if (if-eq(kp0.u(..), 1)) goto L_33;
        if (if-ne(kp0.u(..), 2)) goto L_2f;
        Decoder.a(..).a0(CarouselComponent$AutoAdvancePages$$serializer.getDescriptor(..), 2, CarouselTransitionTypeDeserializer.INSTANCE, 0);
      L_2f:
        l61.f(kp0.a0(..));
        return 0;
      L_33:
        Decoder.a(..).n(CarouselComponent$AutoAdvancePages$$serializer.getDescriptor(..), 1);
      L_3a:
        Decoder.a(..).n(CarouselComponent$AutoAdvancePages$$serializer.getDescriptor(..), 0);
      L_41:
      L_43:
        Decoder.a(..).b(CarouselComponent$AutoAdvancePages$$serializer.getDescriptor(..));
        new CarouselComponent$AutoAdvancePages(0, kp0.n(..), kp0.n(..), kp0.a0(..), 0);
        return new CarouselComponent$AutoAdvancePages(..);
    }

    public Object deserialize(Decoder p0) {
        CarouselComponent$AutoAdvancePages$$serializer.deserialize(p0);
        return CarouselComponent$AutoAdvancePages$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CarouselComponent$AutoAdvancePages$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CarouselComponent$AutoAdvancePages p1) {
        p0.getClass();
        p1.getClass();
        CarouselComponent$AutoAdvancePages$$serializer.getDescriptor();
        p0.a(CarouselComponent$AutoAdvancePages$$serializer.getDescriptor(..));
        CarouselComponent$AutoAdvancePages.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CarouselComponent$AutoAdvancePages$$serializer.getDescriptor(..));
        Encoder.a(..).b(CarouselComponent$AutoAdvancePages$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CarouselComponent$AutoAdvancePages$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CarouselComponent$AutoAdvancePages$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CarouselComponent$AutoAdvancePages$Companion {
    private CarouselComponent$AutoAdvancePages$Companion() {
        new Object();
        return;
    }

    public CarouselComponent$AutoAdvancePages$Companion(DefaultConstructorMarker p0) {
        new CarouselComponent$AutoAdvancePages$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CarouselComponent$AutoAdvancePages$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CarouselComponent$AutoAdvancePages$TransitionType
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CarouselComponent$AutoAdvancePages$TransitionType extends Enum {
    private static final CarouselComponent$AutoAdvancePages$TransitionType[] $VALUES;
    public static final CarouselComponent$AutoAdvancePages$TransitionType$Companion Companion;
    public static final CarouselComponent$AutoAdvancePages$TransitionType FADE;
    public static final CarouselComponent$AutoAdvancePages$TransitionType SLIDE;

    private static final CarouselComponent$AutoAdvancePages$TransitionType[] $values() {
        return v0;
    }

    static <clinit>() {
        new CarouselComponent$AutoAdvancePages$TransitionType("FADE", 0);
        FADE = new CarouselComponent$AutoAdvancePages$TransitionType(..);
        new CarouselComponent$AutoAdvancePages$TransitionType("SLIDE", 1);
        SLIDE = new CarouselComponent$AutoAdvancePages$TransitionType(..);
        CarouselComponent$AutoAdvancePages$TransitionType.$values();
        $VALUES = CarouselComponent$AutoAdvancePages$TransitionType.$values(..);
        new CarouselComponent$AutoAdvancePages$TransitionType$Companion(0);
        Companion = new CarouselComponent$AutoAdvancePages$TransitionType$Companion(..);
        return;
    }

    private CarouselComponent$AutoAdvancePages$TransitionType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static CarouselComponent$AutoAdvancePages$TransitionType valueOf(String p0) {
        Enum.valueOf(CarouselComponent$AutoAdvancePages$TransitionType.class, p0);
        return Enum.valueOf(..);
    }

    public static CarouselComponent$AutoAdvancePages$TransitionType[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CarouselComponent$AutoAdvancePages$TransitionType$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CarouselComponent$AutoAdvancePages$TransitionType$Companion {
    private CarouselComponent$AutoAdvancePages$TransitionType$Companion() {
        new Object();
        return;
    }

    public CarouselComponent$AutoAdvancePages$TransitionType$Companion(DefaultConstructorMarker p0) {
        new CarouselComponent$AutoAdvancePages$TransitionType$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CarouselTransitionTypeDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CarouselComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CarouselComponent$Companion {
    private CarouselComponent$Companion() {
        new Object();
        return;
    }

    public CarouselComponent$Companion(DefaultConstructorMarker p0) {
        new CarouselComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CarouselComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CarouselComponent$PageControl
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CarouselComponent$PageControl {
    public static final CarouselComponent$PageControl$Companion Companion;
    private final CarouselComponent$PageControl$Indicator active;
    private final ColorScheme backgroundColor;
    private final Border border;
    private final CarouselComponent$PageControl$Indicator default;
    private final Padding margin;
    private final Padding padding;
    private final CarouselComponent$PageControl$Position position;
    private final Shadow shadow;
    private final Shape shape;
    private final Integer spacing;

    static <clinit>() {
        new CarouselComponent$PageControl$Companion(0);
        Companion = new CarouselComponent$PageControl$Companion(..);
        return;
    }

    public CarouselComponent$PageControl(int p0, CarouselComponent$PageControl$Position p1, Integer p2, Padding p3, Padding p4, ColorScheme p5, Shape p6, Border p7, Shadow p8, CarouselComponent$PageControl$Indicator p9, CarouselComponent$PageControl$Indicator p10, ih5 p11) {
        if (if-ne(769, p11)) goto L_5c;
        new Object();
        position = p1;
        if (if-nez(p1)) goto L_13;
        spacing = 0;
      L_13:
        spacing = p2;
      L_15:
        if (if-nez(p1)) goto L_22;
        Padding.Companion.getZero();
        padding = Padding$Companion.getZero(..);
      L_22:
        padding = p3;
      L_24:
        if (if-nez(Padding$Companion.getZero(..))) goto L_31;
        Padding.Companion.getZero();
        margin = Padding$Companion.getZero(..);
      L_31:
        margin = p4;
      L_33:
        if (if-nez(Padding$Companion.getZero(..))) goto L_3a;
        backgroundColor = 0;
      L_3a:
        backgroundColor = p5;
      L_3c:
        if (if-nez(Padding$Companion.getZero(..))) goto L_43;
        shape = 0;
      L_43:
        shape = p6;
      L_45:
        if (if-nez(Padding$Companion.getZero(..))) goto L_4c;
        border = 0;
      L_4c:
        border = p7;
      L_4e:
        if (if-nez(p0)) goto L_55;
        shadow = 0;
      L_55:
        shadow = p8;
      L_57:
        active = p9;
        default = p10;
        return;
      L_5c:
        CarouselComponent$PageControl$$serializer.getDescriptor();
        de4.H(p0, 769, CarouselComponent$PageControl$$serializer.getDescriptor(..));
        throw 0;
    }

    public CarouselComponent$PageControl(CarouselComponent$PageControl$Position p0, Integer p1, Padding p2, Padding p3, ColorScheme p4, Shape p5, Border p6, Shadow p7, CarouselComponent$PageControl$Indicator p8, CarouselComponent$PageControl$Indicator p9) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p8.getClass();
        p9.getClass();
        new Object();
        position = p0;
        spacing = p1;
        padding = p2;
        margin = p3;
        backgroundColor = p4;
        shape = p5;
        border = p6;
        shadow = p7;
        active = p8;
        default = p9;
        return;
    }

    public CarouselComponent$PageControl(CarouselComponent$PageControl$Position p0, Integer p1, Padding p2, Padding p3, ColorScheme p4, Shape p5, Border p6, Shadow p7, CarouselComponent$PageControl$Indicator p8, CarouselComponent$PageControl$Indicator p9, int p10, DefaultConstructorMarker p11) {
        if (if-eqz(p11)) goto L_6;
      L_6:
        if (if-eqz(p11)) goto L_10;
        Padding.Companion.getZero();
      L_10:
        if (if-eqz(p11)) goto L_1a;
        Padding.Companion.getZero();
      L_1a:
        if (if-eqz(p11)) goto L_1f;
      L_1f:
        if (if-eqz(p11)) goto L_24;
      L_24:
        if (if-eqz(p11)) goto L_29;
      L_29:
        if (if-eqz(p10)) goto L_2e;
      L_2e:
        new CarouselComponent$PageControl(p0, 0, Padding$Companion.getZero(..), Padding$Companion.getZero(..), 0, 0, 0, 0, p8, p9);
        return;
    }

    public static void getBackgroundColor$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CarouselComponent$PageControl p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, CarouselPageControlPositionDeserializer.INSTANCE, position);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f;
      L_f:
        if (if-eqz(spacing)) goto L_1b;
      L_13:
        p1.A(p2, 1, cq2.a, spacing);
      L_1b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_22;
      L_22:
        Padding.Companion.getZero();
        Intrinsics.c(padding, Padding$Companion.getZero(..));
        if (if-nez(Intrinsics.c(..))) goto L_38;
      L_30:
        p1.V(p2, 2, Padding$$serializer.INSTANCE, padding);
      L_38:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_3f;
      L_3f:
        Padding.Companion.getZero();
        Intrinsics.c(margin, Padding$Companion.getZero(..));
        if (if-nez(Intrinsics.c(..))) goto L_55;
      L_4d:
        p1.V(p2, 3, Padding$$serializer.INSTANCE, margin);
      L_55:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_5c;
      L_5c:
        if (if-eqz(backgroundColor)) goto L_68;
      L_60:
        p1.A(p2, 4, ColorScheme$$serializer.INSTANCE, backgroundColor);
      L_68:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_6f;
      L_6f:
        if (if-eqz(shape)) goto L_7b;
      L_73:
        p1.A(p2, 5, ShapeDeserializer.INSTANCE, shape);
      L_7b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_82;
      L_82:
        if (if-eqz(border)) goto L_8e;
      L_86:
        p1.A(p2, 6, Border$$serializer.INSTANCE, border);
      L_8e:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_95;
      L_95:
        if (if-eqz(shadow)) goto L_a1;
      L_99:
        p1.A(p2, 7, Shadow$$serializer.INSTANCE, shadow);
      L_a1:
        p1.V(p2, 8, CarouselComponent$PageControl$Indicator$$serializer.INSTANCE, active);
        p1.V(p2, 9, CarouselComponent$PageControl$Indicator$$serializer.INSTANCE, default);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(position, position)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(spacing, spacing);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(backgroundColor, backgroundColor);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(shape, shape);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(shadow, shadow);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        Intrinsics.c(active, active);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        return 0;
      L_6b:
        Intrinsics.c(default, default);
        if (if-nez(Intrinsics.c(..))) goto L_76;
        return 0;
      L_76:
        return 1;
    }

    public final CarouselComponent$PageControl$Indicator getActive() {
        return active;
    }

    public final ColorScheme getBackgroundColor() {
        return backgroundColor;
    }

    public final Border getBorder() {
        return border;
    }

    public final CarouselComponent$PageControl$Indicator getDefault() {
        return default;
    }

    public final Padding getMargin() {
        return margin;
    }

    public final Padding getPadding() {
        return padding;
    }

    public final CarouselComponent$PageControl$Position getPosition() {
        return position;
    }

    public final Shadow getShadow() {
        return shadow;
    }

    public final Shape getShape() {
        return shape;
    }

    public final Integer getSpacing() {
        return spacing;
    }

    public int hashCode() {
        position.hashCode();
        if (if-nez(spacing)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        padding.hashCode();
        margin.hashCode();
        if (if-nez(backgroundColor)) goto L_2e;
      L_2e:
        0.hashCode();
      L_32:
        if (if-nez(shape)) goto L_3b;
      L_3b:
        0.hashCode();
      L_3f:
        if (if-nez(border)) goto L_48;
      L_48:
        0.hashCode();
      L_4c:
        if (if-nez(shadow)) goto L_54;
      L_54:
        shadow.hashCode();
      L_58:
        active.hashCode();
        default.hashCode();
        return CarouselComponent$PageControl$Indicator.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PageControl(position=");
        new StringBuilder(..).append(position);
        new StringBuilder(..).append(", spacing=");
        new StringBuilder(..).append(spacing);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", backgroundColor=");
        new StringBuilder(..).append(backgroundColor);
        new StringBuilder(..).append(", shape=");
        new StringBuilder(..).append(shape);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", shadow=");
        new StringBuilder(..).append(shadow);
        new StringBuilder(..).append(", active=");
        new StringBuilder(..).append(active);
        new StringBuilder(..).append(", default=");
        new StringBuilder(..).append(default);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CarouselComponent$PageControl$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CarouselComponent$PageControl$$serializer {
    public static final CarouselComponent$PageControl$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CarouselComponent$PageControl$$serializer();
        INSTANCE = new CarouselComponent$PageControl$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.CarouselComponent.PageControl", new CarouselComponent$PageControl$$serializer(..), 10);
        PluginGeneratedSerialDescriptor.j("position", 0);
        PluginGeneratedSerialDescriptor.j("spacing", 1);
        PluginGeneratedSerialDescriptor.j("padding", 1);
        PluginGeneratedSerialDescriptor.j("margin", 1);
        PluginGeneratedSerialDescriptor.j("background_color", 1);
        PluginGeneratedSerialDescriptor.j("shape", 1);
        PluginGeneratedSerialDescriptor.j("border", 1);
        PluginGeneratedSerialDescriptor.j("shadow", 1);
        PluginGeneratedSerialDescriptor.j("active", 0);
        PluginGeneratedSerialDescriptor.j("default", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CarouselComponent$PageControl$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(cq2.a);
        np3.H(ColorScheme$$serializer.INSTANCE);
        np3.H(ShapeDeserializer.INSTANCE);
        np3.H(Border$$serializer.INSTANCE);
        np3.H(Shadow$$serializer.INSTANCE);
        return 10;
    }

    public CarouselComponent$PageControl deserialize(Decoder p0) {
        p0.getClass();
        CarouselComponent$PageControl$$serializer.getDescriptor();
        p0.a(CarouselComponent$PageControl$$serializer.getDescriptor(..));
      L_1b:
        if (if-eqz(1)) goto L_b3;
        Decoder.a(..).u(CarouselComponent$PageControl$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).c0(CarouselComponent$PageControl$$serializer.getDescriptor(..), 9, CarouselComponent$PageControl$Indicator$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(CarouselComponent$PageControl$$serializer.getDescriptor(..), 8, CarouselComponent$PageControl$Indicator$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(CarouselComponent$PageControl$$serializer.getDescriptor(..), 7, Shadow$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(CarouselComponent$PageControl$$serializer.getDescriptor(..), 6, Border$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(CarouselComponent$PageControl$$serializer.getDescriptor(..), 5, ShapeDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(CarouselComponent$PageControl$$serializer.getDescriptor(..), 4, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(CarouselComponent$PageControl$$serializer.getDescriptor(..), 3, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(CarouselComponent$PageControl$$serializer.getDescriptor(..), 2, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(CarouselComponent$PageControl$$serializer.getDescriptor(..), 1, cq2.a, 0);
        Decoder.a(..).c0(CarouselComponent$PageControl$$serializer.getDescriptor(..), 0, CarouselPageControlPositionDeserializer.INSTANCE, 0);
      L_b3:
        Decoder.a(..).b(CarouselComponent$PageControl$$serializer.getDescriptor(..));
        new CarouselComponent$PageControl(0, kp0.c0(..), kp0.a0(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.c0(..), kp0.c0(..), 0);
        return new CarouselComponent$PageControl(..);
    }

    public Object deserialize(Decoder p0) {
        CarouselComponent$PageControl$$serializer.deserialize(p0);
        return CarouselComponent$PageControl$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CarouselComponent$PageControl$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CarouselComponent$PageControl p1) {
        p0.getClass();
        p1.getClass();
        CarouselComponent$PageControl$$serializer.getDescriptor();
        p0.a(CarouselComponent$PageControl$$serializer.getDescriptor(..));
        CarouselComponent$PageControl.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CarouselComponent$PageControl$$serializer.getDescriptor(..));
        Encoder.a(..).b(CarouselComponent$PageControl$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CarouselComponent$PageControl$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CarouselComponent$PageControl$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CarouselComponent$PageControl$Companion {
    private CarouselComponent$PageControl$Companion() {
        new Object();
        return;
    }

    public CarouselComponent$PageControl$Companion(DefaultConstructorMarker p0) {
        new CarouselComponent$PageControl$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CarouselComponent$PageControl$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CarouselComponent$PageControl$Indicator
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CarouselComponent$PageControl$Indicator {
    public static final CarouselComponent$PageControl$Indicator$Companion Companion;
    private final ColorScheme color;
    private final int height;
    private final ColorScheme strokeColor;
    private final uh6 strokeWidth;
    private final int width;

    static <clinit>() {
        new CarouselComponent$PageControl$Indicator$Companion(0);
        Companion = new CarouselComponent$PageControl$Indicator$Companion(..);
        return;
    }

    private CarouselComponent$PageControl$Indicator(int p0, int p1, ColorScheme p2, ColorScheme p3, uh6 p4) {
        p2.getClass();
        new Object();
        width = p0;
        height = p1;
        color = p2;
        strokeColor = p3;
        strokeWidth = p4;
        return;
    }

    public CarouselComponent$PageControl$Indicator(int p0, int p1, ColorScheme p2, ColorScheme p3, uh6 p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_b;
      L_b:
        new CarouselComponent$PageControl$Indicator(p0, p1, p2, 0, 0, 0);
        return;
    }

    public CarouselComponent$PageControl$Indicator(int p0, int p1, ColorScheme p2, ColorScheme p3, uh6 p4, DefaultConstructorMarker p5) {
        new CarouselComponent$PageControl$Indicator(p0, p1, p2, p3, p4);
        return;
    }

    private CarouselComponent$PageControl$Indicator(int p0, uh6 p1, uh6 p2, ColorScheme p3, ColorScheme p4, uh6 p5, ih5 p6) {
        if (if-ne(7, p6)) goto L_26;
        new Object();
        width = d;
        height = d;
        color = p3;
        if (if-nez(d)) goto L_1a;
        strokeColor = 0;
      L_1a:
        strokeColor = p4;
      L_1c:
        if (if-nez(p0)) goto L_23;
        strokeWidth = 0;
        return;
      L_23:
        strokeWidth = p5;
        return;
      L_26:
        CarouselComponent$PageControl$Indicator$$serializer.getDescriptor();
        de4.H(p0, 7, CarouselComponent$PageControl$Indicator$$serializer.getDescriptor(..));
        throw 0;
    }

    public CarouselComponent$PageControl$Indicator(int p0, uh6 p1, uh6 p2, ColorScheme p3, ColorScheme p4, uh6 p5, ih5 p6, DefaultConstructorMarker p7) {
        new CarouselComponent$PageControl$Indicator(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static void getStrokeColor$annotations() {
        return;
    }

    public static void getStrokeWidth-0hXNFcg$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CarouselComponent$PageControl$Indicator p0, lp0 p1, SerialDescriptor p2) {
        uh6.b(width);
        p1.V(p2, 0, yh6.a, uh6.b(..));
        uh6.b(height);
        p1.V(p2, 1, yh6.a, uh6.b(..));
        p1.V(p2, 2, ColorScheme$$serializer.INSTANCE, color);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_25;
      L_25:
        if (if-eqz(strokeColor)) goto L_2f;
      L_29:
        p1.A(p2, 3, ColorScheme$$serializer.INSTANCE, strokeColor);
      L_2f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_36;
      L_36:
        if (if-eqz(strokeWidth)) goto L_40;
      L_3a:
        p1.A(p2, 4, yh6.a, strokeWidth);
      L_40:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(width, width)) goto L_13;
        return 0;
      L_13:
        if (if-eq(height, height)) goto L_1a;
        return 0;
      L_1a:
        Intrinsics.c(color, color);
        if (if-nez(Intrinsics.c(..))) goto L_25;
        return 0;
      L_25:
        Intrinsics.c(strokeColor, strokeColor);
        if (if-nez(Intrinsics.c(..))) goto L_30;
        return 0;
      L_30:
        Intrinsics.c(strokeWidth, strokeWidth);
        if (if-nez(Intrinsics.c(..))) goto L_3b;
        return 0;
      L_3b:
        return 1;
    }

    public final ColorScheme getColor() {
        return color;
    }

    public final int getHeight-pVg5ArA() {
        return height;
    }

    public final ColorScheme getStrokeColor() {
        return strokeColor;
    }

    public final uh6 getStrokeWidth-0hXNFcg() {
        return strokeWidth;
    }

    public final int getWidth-pVg5ArA() {
        return width;
    }

    public int hashCode() {
        color.hashCode();
        if (if-nez(strokeColor)) goto L_19;
      L_19:
        0.hashCode();
      L_1d:
        if (if-nez(strokeWidth)) goto L_25;
      L_25:
        Integer.hashCode(d);
      L_2b:
        return ColorScheme.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Indicator(width=");
        uh6.c(width);
        new StringBuilder(..).append(uh6.c(..));
        new StringBuilder(..).append(", height=");
        uh6.c(height);
        new StringBuilder(..).append(uh6.c(..));
        new StringBuilder(..).append(", color=");
        new StringBuilder(..).append(color);
        new StringBuilder(..).append(", strokeColor=");
        new StringBuilder(..).append(strokeColor);
        new StringBuilder(..).append(", strokeWidth=");
        new StringBuilder(..).append(strokeWidth);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CarouselComponent$PageControl$Indicator$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CarouselComponent$PageControl$Indicator$$serializer {
    public static final CarouselComponent$PageControl$Indicator$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CarouselComponent$PageControl$Indicator$$serializer();
        INSTANCE = new CarouselComponent$PageControl$Indicator$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.CarouselComponent.PageControl.Indicator", new CarouselComponent$PageControl$Indicator$$serializer(..), 5);
        PluginGeneratedSerialDescriptor.j("width", 0);
        PluginGeneratedSerialDescriptor.j("height", 0);
        PluginGeneratedSerialDescriptor.j("color", 0);
        PluginGeneratedSerialDescriptor.j("stroke_color", 1);
        PluginGeneratedSerialDescriptor.j("stroke_width", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CarouselComponent$PageControl$Indicator$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(ColorScheme$$serializer.INSTANCE);
        np3.H(yh6.a);
        return 5;
    }

    public CarouselComponent$PageControl$Indicator deserialize(Decoder p0) {
        p0.getClass();
        CarouselComponent$PageControl$Indicator$$serializer.getDescriptor();
        p0.a(CarouselComponent$PageControl$Indicator$$serializer.getDescriptor(..));
      L_15:
        if (if-eqz(1)) goto L_6d;
        Decoder.a(..).u(CarouselComponent$PageControl$Indicator$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_6b;
        if (if-eqz(kp0.u(..))) goto L_5f;
        if (if-eq(kp0.u(..), 1)) goto L_53;
        if (if-eq(kp0.u(..), 2)) goto L_47;
        if (if-eq(kp0.u(..), 3)) goto L_3b;
        if (if-ne(kp0.u(..), 4)) goto L_37;
        Decoder.a(..).a0(CarouselComponent$PageControl$Indicator$$serializer.getDescriptor(..), 4, yh6.a, 0);
      L_37:
        l61.f(kp0.a0(..));
        return 0;
      L_3b:
        Decoder.a(..).a0(CarouselComponent$PageControl$Indicator$$serializer.getDescriptor(..), 4, ColorScheme$$serializer.INSTANCE, 0);
      L_47:
        Decoder.a(..).c0(CarouselComponent$PageControl$Indicator$$serializer.getDescriptor(..), 4, ColorScheme$$serializer.INSTANCE, 0);
      L_53:
        Decoder.a(..).c0(CarouselComponent$PageControl$Indicator$$serializer.getDescriptor(..), 1, yh6.a, 0);
      L_5f:
        Decoder.a(..).c0(CarouselComponent$PageControl$Indicator$$serializer.getDescriptor(..), 0, yh6.a, 0);
      L_6b:
      L_6d:
        Decoder.a(..).b(CarouselComponent$PageControl$Indicator$$serializer.getDescriptor(..));
        new CarouselComponent$PageControl$Indicator(0, kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), 0, 0);
        return new CarouselComponent$PageControl$Indicator(..);
    }

    public Object deserialize(Decoder p0) {
        CarouselComponent$PageControl$Indicator$$serializer.deserialize(p0);
        return CarouselComponent$PageControl$Indicator$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CarouselComponent$PageControl$Indicator$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CarouselComponent$PageControl$Indicator p1) {
        p0.getClass();
        p1.getClass();
        CarouselComponent$PageControl$Indicator$$serializer.getDescriptor();
        p0.a(CarouselComponent$PageControl$Indicator$$serializer.getDescriptor(..));
        CarouselComponent$PageControl$Indicator.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CarouselComponent$PageControl$Indicator$$serializer.getDescriptor(..));
        Encoder.a(..).b(CarouselComponent$PageControl$Indicator$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CarouselComponent$PageControl$Indicator$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CarouselComponent$PageControl$Indicator$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CarouselComponent$PageControl$Indicator$Companion {
    private CarouselComponent$PageControl$Indicator$Companion() {
        new Object();
        return;
    }

    public CarouselComponent$PageControl$Indicator$Companion(DefaultConstructorMarker p0) {
        new CarouselComponent$PageControl$Indicator$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CarouselComponent$PageControl$Indicator$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CarouselComponent$PageControl$Position
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CarouselComponent$PageControl$Position extends Enum {
    private static final CarouselComponent$PageControl$Position[] $VALUES;
    public static final CarouselComponent$PageControl$Position BOTTOM;
    public static final CarouselComponent$PageControl$Position$Companion Companion;
    public static final CarouselComponent$PageControl$Position TOP;

    private static final CarouselComponent$PageControl$Position[] $values() {
        return v0;
    }

    static <clinit>() {
        new CarouselComponent$PageControl$Position("TOP", 0);
        TOP = new CarouselComponent$PageControl$Position(..);
        new CarouselComponent$PageControl$Position("BOTTOM", 1);
        BOTTOM = new CarouselComponent$PageControl$Position(..);
        CarouselComponent$PageControl$Position.$values();
        $VALUES = CarouselComponent$PageControl$Position.$values(..);
        new CarouselComponent$PageControl$Position$Companion(0);
        Companion = new CarouselComponent$PageControl$Position$Companion(..);
        return;
    }

    private CarouselComponent$PageControl$Position(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static CarouselComponent$PageControl$Position valueOf(String p0) {
        Enum.valueOf(CarouselComponent$PageControl$Position.class, p0);
        return Enum.valueOf(..);
    }

    public static CarouselComponent$PageControl$Position[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CarouselComponent$PageControl$Position$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CarouselComponent$PageControl$Position$Companion {
    private CarouselComponent$PageControl$Position$Companion() {
        new Object();
        return;
    }

    public CarouselComponent$PageControl$Position$Companion(DefaultConstructorMarker p0) {
        new CarouselComponent$PageControl$Position$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CarouselPageControlPositionDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CountdownComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CountdownComponent$$serializer {
    public static final CountdownComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CountdownComponent$$serializer();
        INSTANCE = new CountdownComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("countdown", new CountdownComponent$$serializer(..), 5);
        PluginGeneratedSerialDescriptor.j("style", 0);
        PluginGeneratedSerialDescriptor.j("count_from", 1);
        PluginGeneratedSerialDescriptor.j("countdown_stack", 0);
        PluginGeneratedSerialDescriptor.j("end_stack", 1);
        PluginGeneratedSerialDescriptor.j("fallback", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CountdownComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        CountdownComponent.access$get$childSerializers$cp();
        np3.H(StackComponent$$serializer.INSTANCE);
        np3.H(StackComponent$$serializer.INSTANCE);
        return 5;
    }

    public CountdownComponent deserialize(Decoder p0) {
        p0.getClass();
        CountdownComponent$$serializer.getDescriptor();
        p0.a(CountdownComponent$$serializer.getDescriptor(..));
        CountdownComponent.access$get$childSerializers$cp();
      L_19:
        if (if-eqz(1)) goto L_73;
        Decoder.a(..).u(CountdownComponent$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_71;
        if (if-eqz(kp0.u(..))) goto L_65;
        if (if-eq(kp0.u(..), 1)) goto L_57;
        if (if-eq(kp0.u(..), 2)) goto L_4b;
        if (if-eq(kp0.u(..), 3)) goto L_3f;
        if (if-ne(kp0.u(..), 4)) goto L_3b;
        Decoder.a(..).a0(CountdownComponent$$serializer.getDescriptor(..), 4, StackComponent$$serializer.INSTANCE, 0);
      L_3b:
        l61.f(kp0.a0(..));
        return 0;
      L_3f:
        Decoder.a(..).a0(CountdownComponent$$serializer.getDescriptor(..), 4, StackComponent$$serializer.INSTANCE, 0);
      L_4b:
        Decoder.a(..).c0(CountdownComponent$$serializer.getDescriptor(..), 4, StackComponent$$serializer.INSTANCE, 0);
      L_57:
        Decoder.a(..).c0(CountdownComponent$$serializer.getDescriptor(..), 1, kp0.c0(..), 0);
      L_65:
        Decoder.a(..).c0(CountdownComponent$$serializer.getDescriptor(..), 0, CountdownComponent$CountdownStyle$$serializer.INSTANCE, 0);
      L_71:
      L_73:
        Decoder.a(..).b(CountdownComponent$$serializer.getDescriptor(..));
        new CountdownComponent(0, kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), 0);
        return new CountdownComponent(..);
    }

    public Object deserialize(Decoder p0) {
        CountdownComponent$$serializer.deserialize(p0);
        return CountdownComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CountdownComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CountdownComponent p1) {
        p0.getClass();
        p1.getClass();
        CountdownComponent$$serializer.getDescriptor();
        p0.a(CountdownComponent$$serializer.getDescriptor(..));
        CountdownComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CountdownComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(CountdownComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CountdownComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CountdownComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CountdownComponent$Companion {
    private CountdownComponent$Companion() {
        new Object();
        return;
    }

    public CountdownComponent$Companion(DefaultConstructorMarker p0) {
        new CountdownComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CountdownComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CountdownComponent$CountFrom
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CountdownComponent$CountFrom extends Enum {
    private static final CountdownComponent$CountFrom[] $VALUES;
    private static final y63 $cachedSerializer$delegate;
    public static final CountdownComponent$CountFrom$Companion Companion;
    public static final CountdownComponent$CountFrom DAYS;
    public static final CountdownComponent$CountFrom HOURS;
    public static final CountdownComponent$CountFrom MINUTES;

    private static final CountdownComponent$CountFrom[] $values() {
        return v0;
    }

    static <clinit>() {
        new CountdownComponent$CountFrom("DAYS", 0);
        DAYS = new CountdownComponent$CountFrom(..);
        new CountdownComponent$CountFrom("HOURS", 1);
        HOURS = new CountdownComponent$CountFrom(..);
        new CountdownComponent$CountFrom("MINUTES", 2);
        MINUTES = new CountdownComponent$CountFrom(..);
        CountdownComponent$CountFrom.$values();
        $VALUES = CountdownComponent$CountFrom.$values(..);
        new CountdownComponent$CountFrom$Companion(0);
        Companion = new CountdownComponent$CountFrom$Companion(..);
        a.a(LazyThreadSafetyMode.e, CountdownComponent$CountFrom$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private CountdownComponent$CountFrom(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return CountdownComponent$CountFrom.$cachedSerializer$delegate;
    }

    public static CountdownComponent$CountFrom valueOf(String p0) {
        Enum.valueOf(CountdownComponent$CountFrom.class, p0);
        return Enum.valueOf(..);
    }

    public static CountdownComponent$CountFrom[] values() {
        CountdownComponent$CountFrom.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CountdownComponent$CountFrom$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CountdownComponent$CountFrom$Companion {
    private CountdownComponent$CountFrom$Companion() {
        new Object();
        return;
    }

    public CountdownComponent$CountFrom$Companion(DefaultConstructorMarker p0) {
        new CountdownComponent$CountFrom$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        CountdownComponent$CountFrom.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        CountdownComponent$CountFrom$Companion.get$cachedSerializer();
        return CountdownComponent$CountFrom$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CountdownComponent$CountFrom$Companion$1
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class CountdownComponent$CountFrom$Companion$1 extends Lambda {
    public static final CountdownComponent$CountFrom$Companion$1 INSTANCE;

    static <clinit>() {
        new CountdownComponent$CountFrom$Companion$1();
        INSTANCE = new CountdownComponent$CountFrom$Companion$1(..);
        return;
    }

    public CountdownComponent$CountFrom$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CountdownComponent$CountFrom$Companion$1.invoke();
        return CountdownComponent$CountFrom$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        CountdownComponent$CountFrom.values();
        db7.s("com.revenuecat.purchases.paywalls.components.CountdownComponent.CountFrom", CountdownComponent$CountFrom.values(..), v0, v1);
        return db7.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CountdownComponent$CountdownStyle
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CountdownComponent$CountdownStyle {
    public static final CountdownComponent$CountdownStyle$Companion Companion;
    private final Date date;
    private final String type;

    static <clinit>() {
        new CountdownComponent$CountdownStyle$Companion(0);
        Companion = new CountdownComponent$CountdownStyle$Companion(..);
        return;
    }

    public CountdownComponent$CountdownStyle(int p0, String p1, Date p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        type = p1;
        date = p2;
        return;
      L_d:
        CountdownComponent$CountdownStyle$$serializer.getDescriptor();
        de4.H(p0, 3, CountdownComponent$CountdownStyle$$serializer.getDescriptor(..));
        throw 0;
    }

    public CountdownComponent$CountdownStyle(String p0, Date p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        type = p0;
        date = p1;
        return;
    }

    public static void getDate$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(CountdownComponent$CountdownStyle p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, type);
        p1.V(p2, 1, ISO8601DateSerializer.INSTANCE, date);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(type, type);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(date, date);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final Date getDate() {
        return date;
    }

    public final String getType() {
        return type;
    }

    public int hashCode() {
        type.hashCode();
        date.hashCode();
        return Date.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CountdownStyle(type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", date=");
        new StringBuilder(..).append(date);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CountdownComponent$CountdownStyle$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CountdownComponent$CountdownStyle$$serializer {
    public static final CountdownComponent$CountdownStyle$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new CountdownComponent$CountdownStyle$$serializer();
        INSTANCE = new CountdownComponent$CountdownStyle$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.CountdownComponent.CountdownStyle", new CountdownComponent$CountdownStyle$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("type", 0);
        PluginGeneratedSerialDescriptor.j("date", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private CountdownComponent$CountdownStyle$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public CountdownComponent$CountdownStyle deserialize(Decoder p0) {
        p0.getClass();
        CountdownComponent$CountdownStyle$$serializer.getDescriptor();
        p0.a(CountdownComponent$CountdownStyle$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_37;
        Decoder.a(..).u(CountdownComponent$CountdownStyle$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_35;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).c0(CountdownComponent$CountdownStyle$$serializer.getDescriptor(..), 1, ISO8601DateSerializer.INSTANCE, 0);
      L_2a:
        l61.f(ISO8601DateSerializer.INSTANCE);
        return 0;
      L_2e:
        Decoder.a(..).r(CountdownComponent$CountdownStyle$$serializer.getDescriptor(..), 0);
      L_35:
      L_37:
        Decoder.a(..).b(CountdownComponent$CountdownStyle$$serializer.getDescriptor(..));
        new CountdownComponent$CountdownStyle(0, kp0.r(..), kp0.c0(..), 0);
        return new CountdownComponent$CountdownStyle(..);
    }

    public Object deserialize(Decoder p0) {
        CountdownComponent$CountdownStyle$$serializer.deserialize(p0);
        return CountdownComponent$CountdownStyle$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return CountdownComponent$CountdownStyle$$serializer.descriptor;
    }

    public void serialize(Encoder p0, CountdownComponent$CountdownStyle p1) {
        p0.getClass();
        p1.getClass();
        CountdownComponent$CountdownStyle$$serializer.getDescriptor();
        p0.a(CountdownComponent$CountdownStyle$$serializer.getDescriptor(..));
        CountdownComponent$CountdownStyle.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), CountdownComponent$CountdownStyle$$serializer.getDescriptor(..));
        Encoder.a(..).b(CountdownComponent$CountdownStyle$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        CountdownComponent$CountdownStyle$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.CountdownComponent$CountdownStyle$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class CountdownComponent$CountdownStyle$Companion {
    private CountdownComponent$CountdownStyle$Companion() {
        new Object();
        return;
    }

    public CountdownComponent$CountdownStyle$Companion(DefaultConstructorMarker p0) {
        new CountdownComponent$CountdownStyle$Companion();
        return;
    }

    public final KSerializer serializer() {
        return CountdownComponent$CountdownStyle$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.DestinationSurrogate$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class DestinationSurrogate$Companion {
    private DestinationSurrogate$Companion() {
        new Object();
        return;
    }

    public DestinationSurrogate$Companion(DefaultConstructorMarker p0) {
        new DestinationSurrogate$Companion();
        return;
    }

    public final KSerializer serializer() {
        return DestinationSurrogateDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.DisplacementStrategyDeserializer$1
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class DisplacementStrategyDeserializer$1 extends Lambda {
    public static final DisplacementStrategyDeserializer$1 INSTANCE;

    static <clinit>() {
        new DisplacementStrategyDeserializer$1();
        INSTANCE = new DisplacementStrategyDeserializer$1(..);
        return;
    }

    public DisplacementStrategyDeserializer$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        DisplacementStrategyDeserializer$1.invoke(p0);
        return DisplacementStrategyDeserializer$1.invoke(..);
    }

    public final String invoke(PaywallTransition$DisplacementStrategy p0) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(DisplacementStrategyDeserializer$1$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_19;
        if (if-ne(DisplacementStrategyDeserializer$1$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_14;
        return "lazy";
      L_14:
        ra0.d();
        return 0;
      L_19:
        return "greedy";
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.FallbackHeaderComponent$1
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class FallbackHeaderComponent$1 extends Lambda {
    public static final FallbackHeaderComponent$1 INSTANCE;

    static <clinit>() {
        new FallbackHeaderComponent$1();
        INSTANCE = new FallbackHeaderComponent$1(..);
        return;
    }

    public FallbackHeaderComponent$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        FallbackHeaderComponent$1.invoke();
        return FallbackHeaderComponent$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("fallback_header", FallbackHeaderComponent.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.HeaderComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class HeaderComponent$$serializer {
    public static final HeaderComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new HeaderComponent$$serializer();
        INSTANCE = new HeaderComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("header", new HeaderComponent$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("stack", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private HeaderComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public HeaderComponent deserialize(Decoder p0) {
        p0.getClass();
        HeaderComponent$$serializer.getDescriptor();
        p0.a(HeaderComponent$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(HeaderComponent$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).c0(HeaderComponent$$serializer.getDescriptor(..), 0, StackComponent$$serializer.INSTANCE, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(HeaderComponent$$serializer.getDescriptor(..));
        new HeaderComponent(1, kp0.c0(..), 0);
        return new HeaderComponent(..);
    }

    public Object deserialize(Decoder p0) {
        HeaderComponent$$serializer.deserialize(p0);
        return HeaderComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return HeaderComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, HeaderComponent p1) {
        p0.getClass();
        p1.getClass();
        HeaderComponent$$serializer.getDescriptor();
        p0.a(HeaderComponent$$serializer.getDescriptor(..));
        HeaderComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), HeaderComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(HeaderComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        HeaderComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.HeaderComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class HeaderComponent$Companion {
    private HeaderComponent$Companion() {
        new Object();
        return;
    }

    public HeaderComponent$Companion(DefaultConstructorMarker p0) {
        new HeaderComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return HeaderComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.IconComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class IconComponent$$serializer {
    public static final IconComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new IconComponent$$serializer();
        INSTANCE = new IconComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("icon", new IconComponent$$serializer(..), 10);
        PluginGeneratedSerialDescriptor.j("base_url", 0);
        PluginGeneratedSerialDescriptor.j("icon_name", 0);
        PluginGeneratedSerialDescriptor.j("formats", 0);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("size", 1);
        PluginGeneratedSerialDescriptor.j("color", 1);
        PluginGeneratedSerialDescriptor.j("padding", 1);
        PluginGeneratedSerialDescriptor.j("margin", 1);
        PluginGeneratedSerialDescriptor.j("icon_background", 1);
        PluginGeneratedSerialDescriptor.j("overrides", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private IconComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        IconComponent.access$get$childSerializers$cp();
        np3.H(z30.a);
        np3.H(ColorScheme$$serializer.INSTANCE);
        np3.H(IconComponent$IconBackground$$serializer.INSTANCE);
        return 10;
    }

    public IconComponent deserialize(Decoder p0) {
        p0.getClass();
        IconComponent$$serializer.getDescriptor();
        p0.a(IconComponent$$serializer.getDescriptor(..));
        IconComponent.access$get$childSerializers$cp();
      L_1f:
        if (if-eqz(1)) goto L_c9;
        Decoder.a(..).u(IconComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).c0(IconComponent$$serializer.getDescriptor(..), 9, v17, 0);
      L_3f:
        Decoder.a(..).a0(IconComponent$$serializer.getDescriptor(..), 8, IconComponent$IconBackground$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(IconComponent$$serializer.getDescriptor(..), 7, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(IconComponent$$serializer.getDescriptor(..), 6, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(IconComponent$$serializer.getDescriptor(..), 5, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(IconComponent$$serializer.getDescriptor(..), 4, Size$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(IconComponent$$serializer.getDescriptor(..), 3, z30.a, 0);
        Decoder.a(..).c0(IconComponent$$serializer.getDescriptor(..), 2, IconComponent$Formats$$serializer.INSTANCE, 0);
        Decoder.a(..).r(IconComponent$$serializer.getDescriptor(..), 1);
        Decoder.a(..).r(IconComponent$$serializer.getDescriptor(..), 0);
      L_c9:
        Decoder.a(..).b(IconComponent$$serializer.getDescriptor(..));
        new IconComponent(0, kp0.r(..), kp0.r(..), kp0.c0(..), kp0.a0(..), kp0.c0(..), kp0.a0(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), kp0.c0(..), 0);
        return new IconComponent(..);
    }

    public Object deserialize(Decoder p0) {
        IconComponent$$serializer.deserialize(p0);
        return IconComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return IconComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, IconComponent p1) {
        p0.getClass();
        p1.getClass();
        IconComponent$$serializer.getDescriptor();
        p0.a(IconComponent$$serializer.getDescriptor(..));
        IconComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), IconComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(IconComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        IconComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.IconComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class IconComponent$Companion {
    private IconComponent$Companion() {
        new Object();
        return;
    }

    public IconComponent$Companion(DefaultConstructorMarker p0) {
        new IconComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return IconComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.IconComponent$Formats
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class IconComponent$Formats {
    public static final IconComponent$Formats$Companion Companion;
    private final String webp;

    static <clinit>() {
        new IconComponent$Formats$Companion(0);
        Companion = new IconComponent$Formats$Companion(..);
        return;
    }

    public IconComponent$Formats(int p0, String p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        webp = p1;
        return;
      L_b:
        IconComponent$Formats$$serializer.getDescriptor();
        de4.H(p0, 1, IconComponent$Formats$$serializer.getDescriptor(..));
        throw 0;
    }

    public IconComponent$Formats(String p0) {
        p0.getClass();
        new Object();
        webp = p0;
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(IconComponent$Formats p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, webp);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(webp, webp);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getWebp() {
        return webp;
    }

    public int hashCode() {
        webp.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Formats(webp=");
        sx2.r(new StringBuilder(..), webp, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.IconComponent$Formats$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class IconComponent$Formats$$serializer {
    public static final IconComponent$Formats$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new IconComponent$Formats$$serializer();
        INSTANCE = new IconComponent$Formats$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.IconComponent.Formats", new IconComponent$Formats$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("webp", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private IconComponent$Formats$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public IconComponent$Formats deserialize(Decoder p0) {
        p0.getClass();
        IconComponent$Formats$$serializer.getDescriptor();
        p0.a(IconComponent$Formats$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_28;
        Decoder.a(..).u(IconComponent$Formats$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_26;
        if (if-nez(kp0.u(..))) goto L_22;
        Decoder.a(..).r(IconComponent$Formats$$serializer.getDescriptor(..), 0);
      L_22:
        l61.f(kp0.u(..));
        return 0;
      L_26:
      L_28:
        Decoder.a(..).b(IconComponent$Formats$$serializer.getDescriptor(..));
        new IconComponent$Formats(1, kp0.r(..), 0);
        return new IconComponent$Formats(..);
    }

    public Object deserialize(Decoder p0) {
        IconComponent$Formats$$serializer.deserialize(p0);
        return IconComponent$Formats$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return IconComponent$Formats$$serializer.descriptor;
    }

    public void serialize(Encoder p0, IconComponent$Formats p1) {
        p0.getClass();
        p1.getClass();
        IconComponent$Formats$$serializer.getDescriptor();
        p0.a(IconComponent$Formats$$serializer.getDescriptor(..));
        IconComponent$Formats.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), IconComponent$Formats$$serializer.getDescriptor(..));
        Encoder.a(..).b(IconComponent$Formats$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        IconComponent$Formats$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.IconComponent$Formats$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class IconComponent$Formats$Companion {
    private IconComponent$Formats$Companion() {
        new Object();
        return;
    }

    public IconComponent$Formats$Companion(DefaultConstructorMarker p0) {
        new IconComponent$Formats$Companion();
        return;
    }

    public final KSerializer serializer() {
        return IconComponent$Formats$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.IconComponent$IconBackground
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class IconComponent$IconBackground {
    public static final IconComponent$IconBackground$Companion Companion;
    private final Border border;
    private final ColorScheme color;
    private final Shadow shadow;
    private final MaskShape shape;

    static <clinit>() {
        new IconComponent$IconBackground$Companion(0);
        Companion = new IconComponent$IconBackground$Companion(..);
        return;
    }

    public IconComponent$IconBackground(int p0, ColorScheme p1, MaskShape p2, Border p3, Shadow p4, ih5 p5) {
        if (if-ne(3, p5)) goto L_20;
        new Object();
        color = p1;
        shape = p2;
        if (if-nez(p1)) goto L_14;
        border = 0;
      L_14:
        border = p3;
      L_16:
        if (if-nez(p0)) goto L_1d;
        shadow = 0;
        return;
      L_1d:
        shadow = p4;
        return;
      L_20:
        IconComponent$IconBackground$$serializer.getDescriptor();
        de4.H(p0, 3, IconComponent$IconBackground$$serializer.getDescriptor(..));
        throw 0;
    }

    public IconComponent$IconBackground(ColorScheme p0, MaskShape p1, Border p2, Shadow p3) {
        p0.getClass();
        p1.getClass();
        new Object();
        color = p0;
        shape = p1;
        border = p2;
        shadow = p3;
        return;
    }

    public IconComponent$IconBackground(ColorScheme p0, MaskShape p1, Border p2, Shadow p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p4)) goto L_b;
      L_b:
        new IconComponent$IconBackground(p0, p1, 0, 0);
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(IconComponent$IconBackground p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ColorScheme$$serializer.INSTANCE, color);
        p1.V(p2, 1, MaskShapeDeserializer.INSTANCE, shape);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_17;
      L_17:
        if (if-eqz(border)) goto L_23;
      L_1b:
        p1.A(p2, 2, Border$$serializer.INSTANCE, border);
      L_23:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2a;
      L_2a:
        if (if-eqz(shadow)) goto L_36;
      L_2e:
        p1.A(p2, 3, Shadow$$serializer.INSTANCE, shadow);
      L_36:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(color, color);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(shape, shape);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(shadow, shadow);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        return 1;
    }

    public final Border getBorder() {
        return border;
    }

    public final ColorScheme getColor() {
        return color;
    }

    public final Shadow getShadow() {
        return shadow;
    }

    public final MaskShape getShape() {
        return shape;
    }

    public int hashCode() {
        color.hashCode();
        shape.hashCode();
        if (if-nez(border)) goto L_18;
      L_18:
        0.hashCode();
      L_1c:
        if (if-nez(shadow)) goto L_24;
      L_24:
        shadow.hashCode();
      L_28:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("IconBackground(color=");
        new StringBuilder(..).append(color);
        new StringBuilder(..).append(", shape=");
        new StringBuilder(..).append(shape);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", shadow=");
        new StringBuilder(..).append(shadow);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.IconComponent$IconBackground$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class IconComponent$IconBackground$$serializer {
    public static final IconComponent$IconBackground$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new IconComponent$IconBackground$$serializer();
        INSTANCE = new IconComponent$IconBackground$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.IconComponent.IconBackground", new IconComponent$IconBackground$$serializer(..), 4);
        PluginGeneratedSerialDescriptor.j("color", 0);
        PluginGeneratedSerialDescriptor.j("shape", 0);
        PluginGeneratedSerialDescriptor.j("border", 1);
        PluginGeneratedSerialDescriptor.j("shadow", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private IconComponent$IconBackground$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(Border$$serializer.INSTANCE);
        np3.H(Shadow$$serializer.INSTANCE);
        return 4;
    }

    public IconComponent$IconBackground deserialize(Decoder p0) {
        p0.getClass();
        IconComponent$IconBackground$$serializer.getDescriptor();
        p0.a(IconComponent$IconBackground$$serializer.getDescriptor(..));
      L_14:
        if (if-eqz(1)) goto L_5d;
        Decoder.a(..).u(IconComponent$IconBackground$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_5b;
        if (if-eqz(kp0.u(..))) goto L_4f;
        if (if-eq(kp0.u(..), 1)) goto L_43;
        if (if-eq(kp0.u(..), 2)) goto L_37;
        if (if-ne(kp0.u(..), 3)) goto L_33;
        Decoder.a(..).a0(IconComponent$IconBackground$$serializer.getDescriptor(..), 3, Shadow$$serializer.INSTANCE, 0);
      L_33:
        l61.f(kp0.a0(..));
        return 0;
      L_37:
        Decoder.a(..).a0(IconComponent$IconBackground$$serializer.getDescriptor(..), 3, Border$$serializer.INSTANCE, 0);
      L_43:
        Decoder.a(..).c0(IconComponent$IconBackground$$serializer.getDescriptor(..), 1, MaskShapeDeserializer.INSTANCE, 0);
      L_4f:
        Decoder.a(..).c0(IconComponent$IconBackground$$serializer.getDescriptor(..), 0, ColorScheme$$serializer.INSTANCE, 0);
      L_5b:
      L_5d:
        Decoder.a(..).b(IconComponent$IconBackground$$serializer.getDescriptor(..));
        new IconComponent$IconBackground(0, kp0.c0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), 0);
        return new IconComponent$IconBackground(..);
    }

    public Object deserialize(Decoder p0) {
        IconComponent$IconBackground$$serializer.deserialize(p0);
        return IconComponent$IconBackground$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return IconComponent$IconBackground$$serializer.descriptor;
    }

    public void serialize(Encoder p0, IconComponent$IconBackground p1) {
        p0.getClass();
        p1.getClass();
        IconComponent$IconBackground$$serializer.getDescriptor();
        p0.a(IconComponent$IconBackground$$serializer.getDescriptor(..));
        IconComponent$IconBackground.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), IconComponent$IconBackground$$serializer.getDescriptor(..));
        Encoder.a(..).b(IconComponent$IconBackground$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        IconComponent$IconBackground$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.IconComponent$IconBackground$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class IconComponent$IconBackground$Companion {
    private IconComponent$IconBackground$Companion() {
        new Object();
        return;
    }

    public IconComponent$IconBackground$Companion(DefaultConstructorMarker p0) {
        new IconComponent$IconBackground$Companion();
        return;
    }

    public final KSerializer serializer() {
        return IconComponent$IconBackground$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ImageComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ImageComponent$$serializer {
    public static final ImageComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ImageComponent$$serializer();
        INSTANCE = new ImageComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("image", new ImageComponent$$serializer(..), 12);
        PluginGeneratedSerialDescriptor.j("source", 0);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("size", 1);
        PluginGeneratedSerialDescriptor.j("override_source_lid", 1);
        PluginGeneratedSerialDescriptor.j("mask_shape", 1);
        PluginGeneratedSerialDescriptor.j("color_overlay", 1);
        PluginGeneratedSerialDescriptor.j("fit_mode", 1);
        PluginGeneratedSerialDescriptor.j("padding", 1);
        PluginGeneratedSerialDescriptor.j("margin", 1);
        PluginGeneratedSerialDescriptor.j("border", 1);
        PluginGeneratedSerialDescriptor.j("shadow", 1);
        PluginGeneratedSerialDescriptor.j("overrides", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ImageComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        ImageComponent.access$get$childSerializers$cp();
        np3.H(z30.a);
        np3.H(LocalizationKey$$serializer.INSTANCE);
        np3.H(MaskShapeDeserializer.INSTANCE);
        np3.H(ColorScheme$$serializer.INSTANCE);
        np3.H(Border$$serializer.INSTANCE);
        np3.H(Shadow$$serializer.INSTANCE);
        return 12;
    }

    public ImageComponent deserialize(Decoder p0) {
        p0.getClass();
        ImageComponent$$serializer.getDescriptor();
        p0.a(ImageComponent$$serializer.getDescriptor(..));
        ImageComponent.access$get$childSerializers$cp();
      L_23:
        if (if-eqz(1)) goto L_132;
        Decoder.a(..).u(ImageComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).c0(ImageComponent$$serializer.getDescriptor(..), 11, v19, 0);
      L_44:
      L_46:
        Decoder.a(..).a0(ImageComponent$$serializer.getDescriptor(..), 10, Shadow$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(ImageComponent$$serializer.getDescriptor(..), 9, Border$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(ImageComponent$$serializer.getDescriptor(..), 8, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(ImageComponent$$serializer.getDescriptor(..), 7, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(ImageComponent$$serializer.getDescriptor(..), 6, FitModeDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(ImageComponent$$serializer.getDescriptor(..), 5, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(ImageComponent$$serializer.getDescriptor(..), 4, MaskShapeDeserializer.INSTANCE, 0);
        if (if-eqz(4)) goto L_cf;
        LocalizationKey.box-impl(4);
      L_cc:
      L_cf:
      L_d2:
        Decoder.a(..).a0(ImageComponent$$serializer.getDescriptor(..), 3, LocalizationKey$$serializer.INSTANCE, 0);
        if (if-eqz(kp0.a0(..))) goto L_e1;
        kp0.a0(..).unbox-impl();
      L_e1:
      L_e3:
      L_e5:
        Decoder.a(..).c0(ImageComponent$$serializer.getDescriptor(..), 2, Size$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(ImageComponent$$serializer.getDescriptor(..), 1, z30.a, 0);
        Decoder.a(..).c0(ImageComponent$$serializer.getDescriptor(..), 0, ThemeImageUrls$$serializer.INSTANCE, 0);
      L_132:
        Decoder.a(..).b(ImageComponent$$serializer.getDescriptor(..));
        new ImageComponent(0, kp0.c0(..), kp0.a0(..), kp0.c0(..), 0, kp0.a0(..), kp0.a0(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0, 0);
        return new ImageComponent(..);
    }

    public Object deserialize(Decoder p0) {
        ImageComponent$$serializer.deserialize(p0);
        return ImageComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ImageComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ImageComponent p1) {
        p0.getClass();
        p1.getClass();
        ImageComponent$$serializer.getDescriptor();
        p0.a(ImageComponent$$serializer.getDescriptor(..));
        ImageComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ImageComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(ImageComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ImageComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.ImageComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class ImageComponent$Companion {
    private ImageComponent$Companion() {
        new Object();
        return;
    }

    public ImageComponent$Companion(DefaultConstructorMarker p0) {
        new ImageComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ImageComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PackageComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PackageComponent$$serializer {
    public static final PackageComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PackageComponent$$serializer();
        INSTANCE = new PackageComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("package", new PackageComponent$$serializer(..), 7);
        PluginGeneratedSerialDescriptor.j("package_id", 0);
        PluginGeneratedSerialDescriptor.j("is_selected_by_default", 0);
        PluginGeneratedSerialDescriptor.j("stack", 0);
        PluginGeneratedSerialDescriptor.j("play_store_offer", 1);
        PluginGeneratedSerialDescriptor.j("name", 1);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("overrides", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PackageComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        PackageComponent.access$get$childSerializers$cp();
        np3.H(ResilientPromoOfferConfigSerializer.INSTANCE);
        np3.H(bw5.a);
        np3.H(z30.a);
        return 7;
    }

    public PackageComponent deserialize(Decoder p0) {
        p0.getClass();
        PackageComponent$$serializer.getDescriptor();
        p0.a(PackageComponent$$serializer.getDescriptor(..));
        PackageComponent.access$get$childSerializers$cp();
      L_1d:
        if (if-eqz(1)) goto L_80;
        Decoder.a(..).u(PackageComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).c0(PackageComponent$$serializer.getDescriptor(..), 6, v16, 0);
      L_3a:
        Decoder.a(..).a0(PackageComponent$$serializer.getDescriptor(..), 5, z30.a, 0);
        Decoder.a(..).a0(PackageComponent$$serializer.getDescriptor(..), 4, bw5.a, 0);
        Decoder.a(..).a0(PackageComponent$$serializer.getDescriptor(..), 3, ResilientPromoOfferConfigSerializer.INSTANCE, 0);
        Decoder.a(..).c0(PackageComponent$$serializer.getDescriptor(..), 2, StackComponent$$serializer.INSTANCE, 0);
        Decoder.a(..).W(PackageComponent$$serializer.getDescriptor(..), 1);
        Decoder.a(..).r(PackageComponent$$serializer.getDescriptor(..), 0);
      L_80:
        Decoder.a(..).b(PackageComponent$$serializer.getDescriptor(..));
        new PackageComponent(0, kp0.r(..), kp0.W(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.c0(..), 0);
        return new PackageComponent(..);
    }

    public Object deserialize(Decoder p0) {
        PackageComponent$$serializer.deserialize(p0);
        return PackageComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PackageComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PackageComponent p1) {
        p0.getClass();
        p1.getClass();
        PackageComponent$$serializer.getDescriptor();
        p0.a(PackageComponent$$serializer.getDescriptor(..));
        PackageComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PackageComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(PackageComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PackageComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PackageComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PackageComponent$Companion {
    private PackageComponent$Companion() {
        new Object();
        return;
    }

    public PackageComponent$Companion(DefaultConstructorMarker p0) {
        new PackageComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PackageComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialCarouselComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialCarouselComponent$$serializer {
    public static final PartialCarouselComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PartialCarouselComponent$$serializer();
        INSTANCE = new PartialCarouselComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.PartialCarouselComponent", new PartialCarouselComponent$$serializer(..), 16);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("initial_page_index", 1);
        PluginGeneratedSerialDescriptor.j("page_alignment", 1);
        PluginGeneratedSerialDescriptor.j("size", 1);
        PluginGeneratedSerialDescriptor.j("page_peek", 1);
        PluginGeneratedSerialDescriptor.j("page_spacing", 1);
        PluginGeneratedSerialDescriptor.j("background_color", 1);
        PluginGeneratedSerialDescriptor.j("background", 1);
        PluginGeneratedSerialDescriptor.j("padding", 1);
        PluginGeneratedSerialDescriptor.j("margin", 1);
        PluginGeneratedSerialDescriptor.j("shape", 1);
        PluginGeneratedSerialDescriptor.j("border", 1);
        PluginGeneratedSerialDescriptor.j("shadow", 1);
        PluginGeneratedSerialDescriptor.j("page_control", 1);
        PluginGeneratedSerialDescriptor.j("loop", 1);
        PluginGeneratedSerialDescriptor.j("auto_advance", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PartialCarouselComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(z30.a);
        np3.H(cq2.a);
        np3.H(VerticalAlignmentDeserializer.INSTANCE);
        np3.H(Size$$serializer.INSTANCE);
        np3.H(cq2.a);
        np3.H(lx1.a);
        np3.H(ColorScheme$$serializer.INSTANCE);
        np3.H(BackgroundDeserializer.INSTANCE);
        np3.H(Padding$$serializer.INSTANCE);
        np3.H(Padding$$serializer.INSTANCE);
        np3.H(ShapeDeserializer.INSTANCE);
        np3.H(Border$$serializer.INSTANCE);
        np3.H(Shadow$$serializer.INSTANCE);
        np3.H(CarouselComponent$PageControl$$serializer.INSTANCE);
        np3.H(z30.a);
        np3.H(CarouselComponent$AutoAdvancePages$$serializer.INSTANCE);
        return 16;
    }

    public PartialCarouselComponent deserialize(Decoder p0) {
        p0.getClass();
        PartialCarouselComponent$$serializer.getDescriptor();
        p0.a(PartialCarouselComponent$$serializer.getDescriptor(..));
      L_25:
        if (if-eqz(1)) goto L_194;
        Decoder.a(..).u(PartialCarouselComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(PartialCarouselComponent$$serializer.getDescriptor(..), 15, CarouselComponent$AutoAdvancePages$$serializer.INSTANCE, 0);
      L_44:
        Decoder.a(..).a0(PartialCarouselComponent$$serializer.getDescriptor(..), 14, z30.a, 0);
        Decoder.a(..).a0(PartialCarouselComponent$$serializer.getDescriptor(..), 13, CarouselComponent$PageControl$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialCarouselComponent$$serializer.getDescriptor(..), 12, Shadow$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialCarouselComponent$$serializer.getDescriptor(..), 11, Border$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialCarouselComponent$$serializer.getDescriptor(..), 10, ShapeDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialCarouselComponent$$serializer.getDescriptor(..), 9, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialCarouselComponent$$serializer.getDescriptor(..), 8, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialCarouselComponent$$serializer.getDescriptor(..), 7, BackgroundDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialCarouselComponent$$serializer.getDescriptor(..), 6, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialCarouselComponent$$serializer.getDescriptor(..), 5, lx1.a, 0);
        Decoder.a(..).a0(PartialCarouselComponent$$serializer.getDescriptor(..), 4, cq2.a, 5);
      L_10c:
        Decoder.a(..).a0(PartialCarouselComponent$$serializer.getDescriptor(..), 3, Size$$serializer.INSTANCE, kp0.a0(..));
      L_125:
        Decoder.a(..).a0(PartialCarouselComponent$$serializer.getDescriptor(..), 2, VerticalAlignmentDeserializer.INSTANCE, 0);
      L_13e:
        Decoder.a(..).a0(PartialCarouselComponent$$serializer.getDescriptor(..), 1, cq2.a, 0);
        Decoder.a(..).a0(PartialCarouselComponent$$serializer.getDescriptor(..), 0, z30.a, 0);
      L_17b:
      L_194:
        Decoder.a(..).b(PartialCarouselComponent$$serializer.getDescriptor(..));
        new PartialCarouselComponent(0, kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..));
        return new PartialCarouselComponent(..);
    }

    public Object deserialize(Decoder p0) {
        PartialCarouselComponent$$serializer.deserialize(p0);
        return PartialCarouselComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PartialCarouselComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PartialCarouselComponent p1) {
        p0.getClass();
        p1.getClass();
        PartialCarouselComponent$$serializer.getDescriptor();
        p0.a(PartialCarouselComponent$$serializer.getDescriptor(..));
        PartialCarouselComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PartialCarouselComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(PartialCarouselComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PartialCarouselComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialCarouselComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialCarouselComponent$Companion {
    private PartialCarouselComponent$Companion() {
        new Object();
        return;
    }

    public PartialCarouselComponent$Companion(DefaultConstructorMarker p0) {
        new PartialCarouselComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PartialCarouselComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialIconComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialIconComponent$$serializer {
    public static final PartialIconComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PartialIconComponent$$serializer();
        INSTANCE = new PartialIconComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.PartialIconComponent", new PartialIconComponent$$serializer(..), 9);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("base_url", 1);
        PluginGeneratedSerialDescriptor.j("icon_name", 1);
        PluginGeneratedSerialDescriptor.j("formats", 1);
        PluginGeneratedSerialDescriptor.j("size", 1);
        PluginGeneratedSerialDescriptor.j("color", 1);
        PluginGeneratedSerialDescriptor.j("padding", 1);
        PluginGeneratedSerialDescriptor.j("margin", 1);
        PluginGeneratedSerialDescriptor.j("icon_background", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PartialIconComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(z30.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(IconComponent$Formats$$serializer.INSTANCE);
        np3.H(Size$$serializer.INSTANCE);
        np3.H(ColorScheme$$serializer.INSTANCE);
        np3.H(Padding$$serializer.INSTANCE);
        np3.H(Padding$$serializer.INSTANCE);
        np3.H(IconComponent$IconBackground$$serializer.INSTANCE);
        return 9;
    }

    public PartialIconComponent deserialize(Decoder p0) {
        p0.getClass();
        PartialIconComponent$$serializer.getDescriptor();
        p0.a(PartialIconComponent$$serializer.getDescriptor(..));
      L_1a:
        if (if-eqz(1)) goto L_a0;
        Decoder.a(..).u(PartialIconComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(PartialIconComponent$$serializer.getDescriptor(..), 8, IconComponent$IconBackground$$serializer.INSTANCE, 0);
      L_34:
        Decoder.a(..).a0(PartialIconComponent$$serializer.getDescriptor(..), 7, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialIconComponent$$serializer.getDescriptor(..), 6, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialIconComponent$$serializer.getDescriptor(..), 5, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialIconComponent$$serializer.getDescriptor(..), 4, Size$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialIconComponent$$serializer.getDescriptor(..), 3, IconComponent$Formats$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialIconComponent$$serializer.getDescriptor(..), 2, bw5.a, 0);
        Decoder.a(..).a0(PartialIconComponent$$serializer.getDescriptor(..), 1, bw5.a, 0);
        Decoder.a(..).a0(PartialIconComponent$$serializer.getDescriptor(..), 0, z30.a, 0);
      L_a0:
        Decoder.a(..).b(PartialIconComponent$$serializer.getDescriptor(..));
        new PartialIconComponent(0, kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new PartialIconComponent(..);
    }

    public Object deserialize(Decoder p0) {
        PartialIconComponent$$serializer.deserialize(p0);
        return PartialIconComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PartialIconComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PartialIconComponent p1) {
        p0.getClass();
        p1.getClass();
        PartialIconComponent$$serializer.getDescriptor();
        p0.a(PartialIconComponent$$serializer.getDescriptor(..));
        PartialIconComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PartialIconComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(PartialIconComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PartialIconComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialIconComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialIconComponent$Companion {
    private PartialIconComponent$Companion() {
        new Object();
        return;
    }

    public PartialIconComponent$Companion(DefaultConstructorMarker p0) {
        new PartialIconComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PartialIconComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialImageComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialImageComponent$$serializer {
    public static final PartialImageComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PartialImageComponent$$serializer();
        INSTANCE = new PartialImageComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.PartialImageComponent", new PartialImageComponent$$serializer(..), 11);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("source", 1);
        PluginGeneratedSerialDescriptor.j("size", 1);
        PluginGeneratedSerialDescriptor.j("override_source_lid", 1);
        PluginGeneratedSerialDescriptor.j("fit_mode", 1);
        PluginGeneratedSerialDescriptor.j("mask_shape", 1);
        PluginGeneratedSerialDescriptor.j("color_overlay", 1);
        PluginGeneratedSerialDescriptor.j("padding", 1);
        PluginGeneratedSerialDescriptor.j("margin", 1);
        PluginGeneratedSerialDescriptor.j("border", 1);
        PluginGeneratedSerialDescriptor.j("shadow", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PartialImageComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(z30.a);
        np3.H(ThemeImageUrls$$serializer.INSTANCE);
        np3.H(Size$$serializer.INSTANCE);
        np3.H(LocalizationKey$$serializer.INSTANCE);
        np3.H(FitModeDeserializer.INSTANCE);
        np3.H(MaskShapeDeserializer.INSTANCE);
        np3.H(ColorScheme$$serializer.INSTANCE);
        np3.H(Padding$$serializer.INSTANCE);
        np3.H(Padding$$serializer.INSTANCE);
        np3.H(Border$$serializer.INSTANCE);
        np3.H(Shadow$$serializer.INSTANCE);
        return 11;
    }

    public PartialImageComponent deserialize(Decoder p0) {
        p0.getClass();
        PartialImageComponent$$serializer.getDescriptor();
        p0.a(PartialImageComponent$$serializer.getDescriptor(..));
      L_1c:
        if (if-eqz(1)) goto L_ec;
        Decoder.a(..).u(PartialImageComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(PartialImageComponent$$serializer.getDescriptor(..), 10, Shadow$$serializer.INSTANCE, 0);
      L_38:
        Decoder.a(..).a0(PartialImageComponent$$serializer.getDescriptor(..), 9, Border$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialImageComponent$$serializer.getDescriptor(..), 8, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialImageComponent$$serializer.getDescriptor(..), 7, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialImageComponent$$serializer.getDescriptor(..), 6, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialImageComponent$$serializer.getDescriptor(..), 5, MaskShapeDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialImageComponent$$serializer.getDescriptor(..), 4, FitModeDeserializer.INSTANCE, 0);
        if (if-eqz(0)) goto L_a2;
        LocalizationKey.box-impl(0);
      L_a2:
      L_a4:
        Decoder.a(..).a0(PartialImageComponent$$serializer.getDescriptor(..), 3, LocalizationKey$$serializer.INSTANCE, 0);
        if (if-eqz(kp0.a0(..))) goto L_b3;
        kp0.a0(..).unbox-impl();
      L_b3:
      L_b5:
        Decoder.a(..).a0(PartialImageComponent$$serializer.getDescriptor(..), 2, Size$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialImageComponent$$serializer.getDescriptor(..), 1, ThemeImageUrls$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialImageComponent$$serializer.getDescriptor(..), 0, z30.a, 0);
      L_ec:
        Decoder.a(..).b(PartialImageComponent$$serializer.getDescriptor(..));
        new PartialImageComponent(0, kp0.a0(..), kp0.a0(..), kp0.a0(..), 0, kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0, 0);
        return new PartialImageComponent(..);
    }

    public Object deserialize(Decoder p0) {
        PartialImageComponent$$serializer.deserialize(p0);
        return PartialImageComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PartialImageComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PartialImageComponent p1) {
        p0.getClass();
        p1.getClass();
        PartialImageComponent$$serializer.getDescriptor();
        p0.a(PartialImageComponent$$serializer.getDescriptor(..));
        PartialImageComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PartialImageComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(PartialImageComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PartialImageComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialImageComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialImageComponent$Companion {
    private PartialImageComponent$Companion() {
        new Object();
        return;
    }

    public PartialImageComponent$Companion(DefaultConstructorMarker p0) {
        new PartialImageComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PartialImageComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialPackageComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialPackageComponent$$serializer {
    public static final PartialPackageComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PartialPackageComponent$$serializer();
        INSTANCE = new PartialPackageComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.PartialPackageComponent", new PartialPackageComponent$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PartialPackageComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(z30.a);
        return 1;
    }

    public PartialPackageComponent deserialize(Decoder p0) {
        p0.getClass();
        PartialPackageComponent$$serializer.getDescriptor();
        p0.a(PartialPackageComponent$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(PartialPackageComponent$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).a0(PartialPackageComponent$$serializer.getDescriptor(..), 0, z30.a, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(PartialPackageComponent$$serializer.getDescriptor(..));
        new PartialPackageComponent(1, kp0.a0(..), 0);
        return new PartialPackageComponent(..);
    }

    public Object deserialize(Decoder p0) {
        PartialPackageComponent$$serializer.deserialize(p0);
        return PartialPackageComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PartialPackageComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PartialPackageComponent p1) {
        p0.getClass();
        p1.getClass();
        PartialPackageComponent$$serializer.getDescriptor();
        p0.a(PartialPackageComponent$$serializer.getDescriptor(..));
        PartialPackageComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PartialPackageComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(PartialPackageComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PartialPackageComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialPackageComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialPackageComponent$Companion {
    private PartialPackageComponent$Companion() {
        new Object();
        return;
    }

    public PartialPackageComponent$Companion(DefaultConstructorMarker p0) {
        new PartialPackageComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PartialPackageComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialStackComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialStackComponent$$serializer {
    public static final PartialStackComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PartialStackComponent$$serializer();
        INSTANCE = new PartialStackComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.PartialStackComponent", new PartialStackComponent$$serializer(..), 14);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("dimension", 1);
        PluginGeneratedSerialDescriptor.j("size", 1);
        PluginGeneratedSerialDescriptor.j("spacing", 1);
        PluginGeneratedSerialDescriptor.j("background_color", 1);
        PluginGeneratedSerialDescriptor.j("background", 1);
        PluginGeneratedSerialDescriptor.j("padding", 1);
        PluginGeneratedSerialDescriptor.j("margin", 1);
        PluginGeneratedSerialDescriptor.j("shape", 1);
        PluginGeneratedSerialDescriptor.j("border", 1);
        PluginGeneratedSerialDescriptor.j("shadow", 1);
        PluginGeneratedSerialDescriptor.j("badge", 1);
        PluginGeneratedSerialDescriptor.j("overflow", 1);
        PluginGeneratedSerialDescriptor.j("name", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PartialStackComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        PartialStackComponent.access$get$childSerializers$cp();
        np3.H(z30.a);
        np3.H(PartialStackComponent.access$get$childSerializers$cp(..));
        np3.H(Size$$serializer.INSTANCE);
        np3.H(lx1.a);
        np3.H(ColorScheme$$serializer.INSTANCE);
        np3.H(BackgroundDeserializer.INSTANCE);
        np3.H(Padding$$serializer.INSTANCE);
        np3.H(Padding$$serializer.INSTANCE);
        np3.H(ShapeDeserializer.INSTANCE);
        np3.H(Border$$serializer.INSTANCE);
        np3.H(Shadow$$serializer.INSTANCE);
        np3.H(Badge$$serializer.INSTANCE);
        np3.H(StackOverflowDeserializer.INSTANCE);
        np3.H(bw5.a);
        return 14;
    }

    public PartialStackComponent deserialize(Decoder p0) {
        p0.getClass();
        PartialStackComponent$$serializer.getDescriptor();
        p0.a(PartialStackComponent$$serializer.getDescriptor(..));
        PartialStackComponent.access$get$childSerializers$cp();
      L_29:
        if (if-eqz(1)) goto L_158;
        Decoder.a(..).u(PartialStackComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(PartialStackComponent$$serializer.getDescriptor(..), 13, bw5.a, 0);
      L_46:
        Decoder.a(..).a0(PartialStackComponent$$serializer.getDescriptor(..), 12, StackOverflowDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialStackComponent$$serializer.getDescriptor(..), 11, Badge$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialStackComponent$$serializer.getDescriptor(..), 10, Shadow$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialStackComponent$$serializer.getDescriptor(..), 9, Border$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialStackComponent$$serializer.getDescriptor(..), 8, ShapeDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialStackComponent$$serializer.getDescriptor(..), 7, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialStackComponent$$serializer.getDescriptor(..), 6, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialStackComponent$$serializer.getDescriptor(..), 5, BackgroundDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialStackComponent$$serializer.getDescriptor(..), 4, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialStackComponent$$serializer.getDescriptor(..), 3, lx1.a, 0);
        Decoder.a(..).a0(PartialStackComponent$$serializer.getDescriptor(..), 2, Size$$serializer.INSTANCE, 3);
      L_10d:
        Decoder.a(..).a0(PartialStackComponent$$serializer.getDescriptor(..), 1, kp0.a0(..), kp0.a0(..));
        Decoder.a(..).a0(PartialStackComponent$$serializer.getDescriptor(..), 0, z30.a, 0);
      L_142:
      L_158:
        Decoder.a(..).b(PartialStackComponent$$serializer.getDescriptor(..));
        new PartialStackComponent(0, kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0, kp0.a0(..), kp0.a0(..), kp0.a0(..));
        return new PartialStackComponent(..);
    }

    public Object deserialize(Decoder p0) {
        PartialStackComponent$$serializer.deserialize(p0);
        return PartialStackComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PartialStackComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PartialStackComponent p1) {
        p0.getClass();
        p1.getClass();
        PartialStackComponent$$serializer.getDescriptor();
        p0.a(PartialStackComponent$$serializer.getDescriptor(..));
        PartialStackComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PartialStackComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(PartialStackComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PartialStackComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialStackComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialStackComponent$Companion {
    private PartialStackComponent$Companion() {
        new Object();
        return;
    }

    public PartialStackComponent$Companion(DefaultConstructorMarker p0) {
        new PartialStackComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PartialStackComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialTabsComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialTabsComponent$$serializer {
    public static final PartialTabsComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PartialTabsComponent$$serializer();
        INSTANCE = new PartialTabsComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.PartialTabsComponent", new PartialTabsComponent$$serializer(..), 9);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("size", 1);
        PluginGeneratedSerialDescriptor.j("padding", 1);
        PluginGeneratedSerialDescriptor.j("margin", 1);
        PluginGeneratedSerialDescriptor.j("background_color", 1);
        PluginGeneratedSerialDescriptor.j("background", 1);
        PluginGeneratedSerialDescriptor.j("shape", 1);
        PluginGeneratedSerialDescriptor.j("border", 1);
        PluginGeneratedSerialDescriptor.j("shadow", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PartialTabsComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(z30.a);
        np3.H(Size$$serializer.INSTANCE);
        np3.H(Padding$$serializer.INSTANCE);
        np3.H(Padding$$serializer.INSTANCE);
        np3.H(ColorScheme$$serializer.INSTANCE);
        np3.H(BackgroundDeserializer.INSTANCE);
        np3.H(ShapeDeserializer.INSTANCE);
        np3.H(Border$$serializer.INSTANCE);
        np3.H(Shadow$$serializer.INSTANCE);
        return 9;
    }

    public PartialTabsComponent deserialize(Decoder p0) {
        p0.getClass();
        PartialTabsComponent$$serializer.getDescriptor();
        p0.a(PartialTabsComponent$$serializer.getDescriptor(..));
      L_1a:
        if (if-eqz(1)) goto L_a0;
        Decoder.a(..).u(PartialTabsComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(PartialTabsComponent$$serializer.getDescriptor(..), 8, Shadow$$serializer.INSTANCE, 0);
      L_34:
        Decoder.a(..).a0(PartialTabsComponent$$serializer.getDescriptor(..), 7, Border$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialTabsComponent$$serializer.getDescriptor(..), 6, ShapeDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialTabsComponent$$serializer.getDescriptor(..), 5, BackgroundDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialTabsComponent$$serializer.getDescriptor(..), 4, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialTabsComponent$$serializer.getDescriptor(..), 3, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialTabsComponent$$serializer.getDescriptor(..), 2, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialTabsComponent$$serializer.getDescriptor(..), 1, Size$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialTabsComponent$$serializer.getDescriptor(..), 0, z30.a, 0);
      L_a0:
        Decoder.a(..).b(PartialTabsComponent$$serializer.getDescriptor(..));
        new PartialTabsComponent(0, kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new PartialTabsComponent(..);
    }

    public Object deserialize(Decoder p0) {
        PartialTabsComponent$$serializer.deserialize(p0);
        return PartialTabsComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PartialTabsComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PartialTabsComponent p1) {
        p0.getClass();
        p1.getClass();
        PartialTabsComponent$$serializer.getDescriptor();
        p0.a(PartialTabsComponent$$serializer.getDescriptor(..));
        PartialTabsComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PartialTabsComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(PartialTabsComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PartialTabsComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialTabsComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialTabsComponent$Companion {
    private PartialTabsComponent$Companion() {
        new Object();
        return;
    }

    public PartialTabsComponent$Companion(DefaultConstructorMarker p0) {
        new PartialTabsComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PartialTabsComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialTextComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialTextComponent$$serializer {
    public static final PartialTextComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PartialTextComponent$$serializer();
        INSTANCE = new PartialTextComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.PartialTextComponent", new PartialTextComponent$$serializer(..), 12);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("text_lid", 1);
        PluginGeneratedSerialDescriptor.j("color", 1);
        PluginGeneratedSerialDescriptor.j("background_color", 1);
        PluginGeneratedSerialDescriptor.j("font_name", 1);
        PluginGeneratedSerialDescriptor.j("font_weight", 1);
        PluginGeneratedSerialDescriptor.j("font_weight_int", 1);
        PluginGeneratedSerialDescriptor.j("font_size", 1);
        PluginGeneratedSerialDescriptor.j("horizontal_alignment", 1);
        PluginGeneratedSerialDescriptor.j("size", 1);
        PluginGeneratedSerialDescriptor.j("padding", 1);
        PluginGeneratedSerialDescriptor.j("margin", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PartialTextComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(z30.a);
        np3.H(LocalizationKey$$serializer.INSTANCE);
        np3.H(ColorScheme$$serializer.INSTANCE);
        np3.H(ColorScheme$$serializer.INSTANCE);
        np3.H(FontAlias$$serializer.INSTANCE);
        np3.H(FontWeightDeserializer.INSTANCE);
        np3.H(cq2.a);
        np3.H(FontSizeSerializer.INSTANCE);
        np3.H(HorizontalAlignmentDeserializer.INSTANCE);
        np3.H(Size$$serializer.INSTANCE);
        np3.H(Padding$$serializer.INSTANCE);
        np3.H(Padding$$serializer.INSTANCE);
        return 12;
    }

    public PartialTextComponent deserialize(Decoder p0) {
        p0.getClass();
        PartialTextComponent$$serializer.getDescriptor();
        p0.a(PartialTextComponent$$serializer.getDescriptor(..));
      L_1d:
        if (if-eqz(1)) goto L_139;
        Decoder.a(..).u(PartialTextComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(PartialTextComponent$$serializer.getDescriptor(..), 11, Padding$$serializer.INSTANCE, 0);
      L_3a:
      L_3c:
        Decoder.a(..).a0(PartialTextComponent$$serializer.getDescriptor(..), 10, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialTextComponent$$serializer.getDescriptor(..), 9, Size$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialTextComponent$$serializer.getDescriptor(..), 8, HorizontalAlignmentDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialTextComponent$$serializer.getDescriptor(..), 7, FontSizeSerializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialTextComponent$$serializer.getDescriptor(..), 6, cq2.a, 0);
        Decoder.a(..).a0(PartialTextComponent$$serializer.getDescriptor(..), 5, FontWeightDeserializer.INSTANCE, 0);
        if (if-eqz(0)) goto L_b3;
        FontAlias.box-impl(0);
      L_b3:
      L_b5:
        Decoder.a(..).a0(PartialTextComponent$$serializer.getDescriptor(..), 4, FontAlias$$serializer.INSTANCE, 0);
        if (if-eqz(kp0.a0(..))) goto L_c4;
        kp0.a0(..).unbox-impl();
      L_c4:
      L_c6:
        Decoder.a(..).a0(PartialTextComponent$$serializer.getDescriptor(..), 3, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialTextComponent$$serializer.getDescriptor(..), 2, ColorScheme$$serializer.INSTANCE, 0);
        if (if-eqz(2)) goto L_fe;
        LocalizationKey.box-impl(2);
      L_fa:
      L_fe:
      L_101:
        Decoder.a(..).a0(PartialTextComponent$$serializer.getDescriptor(..), 1, LocalizationKey$$serializer.INSTANCE, 0);
        if (if-eqz(kp0.a0(..))) goto L_10f;
        kp0.a0(..).unbox-impl();
      L_10f:
      L_111:
      L_115:
        Decoder.a(..).a0(PartialTextComponent$$serializer.getDescriptor(..), 0, z30.a, 0);
      L_139:
        Decoder.a(..).b(PartialTextComponent$$serializer.getDescriptor(..));
        new PartialTextComponent(0, kp0.a0(..), 0, kp0.a0(..), kp0.a0(..), 0, kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 1, 0, 0);
        return new PartialTextComponent(..);
    }

    public Object deserialize(Decoder p0) {
        PartialTextComponent$$serializer.deserialize(p0);
        return PartialTextComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PartialTextComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PartialTextComponent p1) {
        p0.getClass();
        p1.getClass();
        PartialTextComponent$$serializer.getDescriptor();
        p0.a(PartialTextComponent$$serializer.getDescriptor(..));
        PartialTextComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PartialTextComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(PartialTextComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PartialTextComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialTextComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialTextComponent$Companion {
    private PartialTextComponent$Companion() {
        new Object();
        return;
    }

    public PartialTextComponent$Companion(DefaultConstructorMarker p0) {
        new PartialTextComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PartialTextComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialTimelineComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialTimelineComponent$$serializer {
    public static final PartialTimelineComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PartialTimelineComponent$$serializer();
        INSTANCE = new PartialTimelineComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.PartialTimelineComponent", new PartialTimelineComponent$$serializer(..), 8);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("item_spacing", 1);
        PluginGeneratedSerialDescriptor.j("text_spacing", 1);
        PluginGeneratedSerialDescriptor.j("column_gutter", 1);
        PluginGeneratedSerialDescriptor.j("icon_alignment", 1);
        PluginGeneratedSerialDescriptor.j("size", 1);
        PluginGeneratedSerialDescriptor.j("padding", 1);
        PluginGeneratedSerialDescriptor.j("margin", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PartialTimelineComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(z30.a);
        np3.H(cq2.a);
        np3.H(cq2.a);
        np3.H(cq2.a);
        np3.H(TimelineIconAlignmentDeserializer.INSTANCE);
        np3.H(Size$$serializer.INSTANCE);
        np3.H(Padding$$serializer.INSTANCE);
        np3.H(Padding$$serializer.INSTANCE);
        return 8;
    }

    public PartialTimelineComponent deserialize(Decoder p0) {
        p0.getClass();
        PartialTimelineComponent$$serializer.getDescriptor();
        p0.a(PartialTimelineComponent$$serializer.getDescriptor(..));
      L_1a:
        if (if-eqz(1)) goto L_90;
        Decoder.a(..).u(PartialTimelineComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(PartialTimelineComponent$$serializer.getDescriptor(..), 7, Padding$$serializer.INSTANCE, 0);
      L_33:
        Decoder.a(..).a0(PartialTimelineComponent$$serializer.getDescriptor(..), 6, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialTimelineComponent$$serializer.getDescriptor(..), 5, Size$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialTimelineComponent$$serializer.getDescriptor(..), 4, TimelineIconAlignmentDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialTimelineComponent$$serializer.getDescriptor(..), 3, cq2.a, 0);
        Decoder.a(..).a0(PartialTimelineComponent$$serializer.getDescriptor(..), 2, cq2.a, 0);
        Decoder.a(..).a0(PartialTimelineComponent$$serializer.getDescriptor(..), 1, cq2.a, 0);
        Decoder.a(..).a0(PartialTimelineComponent$$serializer.getDescriptor(..), 0, z30.a, 0);
      L_90:
        Decoder.a(..).b(PartialTimelineComponent$$serializer.getDescriptor(..));
        new PartialTimelineComponent(0, kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new PartialTimelineComponent(..);
    }

    public Object deserialize(Decoder p0) {
        PartialTimelineComponent$$serializer.deserialize(p0);
        return PartialTimelineComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PartialTimelineComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PartialTimelineComponent p1) {
        p0.getClass();
        p1.getClass();
        PartialTimelineComponent$$serializer.getDescriptor();
        p0.a(PartialTimelineComponent$$serializer.getDescriptor(..));
        PartialTimelineComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PartialTimelineComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(PartialTimelineComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PartialTimelineComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialTimelineComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialTimelineComponent$Companion {
    private PartialTimelineComponent$Companion() {
        new Object();
        return;
    }

    public PartialTimelineComponent$Companion(DefaultConstructorMarker p0) {
        new PartialTimelineComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PartialTimelineComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialTimelineComponentItem$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialTimelineComponentItem$$serializer {
    public static final PartialTimelineComponentItem$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PartialTimelineComponentItem$$serializer();
        INSTANCE = new PartialTimelineComponentItem$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.PartialTimelineComponentItem", new PartialTimelineComponentItem$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("connector", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PartialTimelineComponentItem$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(z30.a);
        np3.H(TimelineComponent$Connector$$serializer.INSTANCE);
        return 2;
    }

    public PartialTimelineComponentItem deserialize(Decoder p0) {
        p0.getClass();
        PartialTimelineComponentItem$$serializer.getDescriptor();
        p0.a(PartialTimelineComponentItem$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_3b;
        Decoder.a(..).u(PartialTimelineComponentItem$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_39;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).a0(PartialTimelineComponentItem$$serializer.getDescriptor(..), 1, TimelineComponent$Connector$$serializer.INSTANCE, 0);
      L_2a:
        l61.f(TimelineComponent$Connector$$serializer.INSTANCE);
        return 0;
      L_2e:
        Decoder.a(..).a0(PartialTimelineComponentItem$$serializer.getDescriptor(..), 0, z30.a, 0);
      L_39:
      L_3b:
        Decoder.a(..).b(PartialTimelineComponentItem$$serializer.getDescriptor(..));
        new PartialTimelineComponentItem(0, kp0.a0(..), kp0.a0(..), 0);
        return new PartialTimelineComponentItem(..);
    }

    public Object deserialize(Decoder p0) {
        PartialTimelineComponentItem$$serializer.deserialize(p0);
        return PartialTimelineComponentItem$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PartialTimelineComponentItem$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PartialTimelineComponentItem p1) {
        p0.getClass();
        p1.getClass();
        PartialTimelineComponentItem$$serializer.getDescriptor();
        p0.a(PartialTimelineComponentItem$$serializer.getDescriptor(..));
        PartialTimelineComponentItem.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PartialTimelineComponentItem$$serializer.getDescriptor(..));
        Encoder.a(..).b(PartialTimelineComponentItem$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PartialTimelineComponentItem$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialTimelineComponentItem$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialTimelineComponentItem$Companion {
    private PartialTimelineComponentItem$Companion() {
        new Object();
        return;
    }

    public PartialTimelineComponentItem$Companion(DefaultConstructorMarker p0) {
        new PartialTimelineComponentItem$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PartialTimelineComponentItem$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialVideoComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialVideoComponent$$serializer {
    public static final PartialVideoComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PartialVideoComponent$$serializer();
        INSTANCE = new PartialVideoComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.PartialVideoComponent", new PartialVideoComponent$$serializer(..), 16);
        PluginGeneratedSerialDescriptor.j("source", 1);
        PluginGeneratedSerialDescriptor.j("fallback_source", 1);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("show_controls", 1);
        PluginGeneratedSerialDescriptor.j("auto_play", 1);
        PluginGeneratedSerialDescriptor.j("loop", 1);
        PluginGeneratedSerialDescriptor.j("mute_audio", 1);
        PluginGeneratedSerialDescriptor.j("size", 1);
        PluginGeneratedSerialDescriptor.j("fit_mode", 1);
        PluginGeneratedSerialDescriptor.j("mask_shape", 1);
        PluginGeneratedSerialDescriptor.j("color_overlay", 1);
        PluginGeneratedSerialDescriptor.j("padding", 1);
        PluginGeneratedSerialDescriptor.j("margin", 1);
        PluginGeneratedSerialDescriptor.j("border", 1);
        PluginGeneratedSerialDescriptor.j("shadow", 1);
        PluginGeneratedSerialDescriptor.j("override_source_lid", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PartialVideoComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(ThemeVideoUrls$$serializer.INSTANCE);
        np3.H(ThemeImageUrls$$serializer.INSTANCE);
        np3.H(z30.a);
        np3.H(z30.a);
        np3.H(z30.a);
        np3.H(z30.a);
        np3.H(z30.a);
        np3.H(Size$$serializer.INSTANCE);
        np3.H(FitModeDeserializer.INSTANCE);
        np3.H(MaskShapeDeserializer.INSTANCE);
        np3.H(ColorScheme$$serializer.INSTANCE);
        np3.H(Padding$$serializer.INSTANCE);
        np3.H(Padding$$serializer.INSTANCE);
        np3.H(Border$$serializer.INSTANCE);
        np3.H(Shadow$$serializer.INSTANCE);
        np3.H(LocalizationKey$$serializer.INSTANCE);
        return 16;
    }

    public PartialVideoComponent deserialize(Decoder p0) {
        p0.getClass();
        PartialVideoComponent$$serializer.getDescriptor();
        p0.a(PartialVideoComponent$$serializer.getDescriptor(..));
      L_25:
        if (if-eqz(1)) goto L_1bf;
        Decoder.a(..).u(PartialVideoComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        if (if-eqz(0)) goto L_45;
        LocalizationKey.box-impl(0);
      L_42:
      L_45:
      L_4a:
        Decoder.a(..).a0(PartialVideoComponent$$serializer.getDescriptor(..), 15, LocalizationKey$$serializer.INSTANCE, 0);
        if (if-eqz(kp0.a0(..))) goto L_5b;
        kp0.a0(..).unbox-impl();
      L_5b:
      L_5d:
        Decoder.a(..).a0(PartialVideoComponent$$serializer.getDescriptor(..), 14, Shadow$$serializer.INSTANCE, 0);
      L_7a:
        Decoder.a(..).a0(PartialVideoComponent$$serializer.getDescriptor(..), 13, Border$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialVideoComponent$$serializer.getDescriptor(..), 12, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialVideoComponent$$serializer.getDescriptor(..), 11, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialVideoComponent$$serializer.getDescriptor(..), 10, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialVideoComponent$$serializer.getDescriptor(..), 9, MaskShapeDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialVideoComponent$$serializer.getDescriptor(..), 8, FitModeDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialVideoComponent$$serializer.getDescriptor(..), 7, Size$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialVideoComponent$$serializer.getDescriptor(..), 6, z30.a, 0);
        Decoder.a(..).a0(PartialVideoComponent$$serializer.getDescriptor(..), 5, z30.a, 0);
        Decoder.a(..).a0(PartialVideoComponent$$serializer.getDescriptor(..), 4, z30.a, 0);
        Decoder.a(..).a0(PartialVideoComponent$$serializer.getDescriptor(..), 3, z30.a, 4);
      L_157:
        Decoder.a(..).a0(PartialVideoComponent$$serializer.getDescriptor(..), 2, z30.a, kp0.a0(..));
      L_170:
        Decoder.a(..).a0(PartialVideoComponent$$serializer.getDescriptor(..), 1, ThemeImageUrls$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(PartialVideoComponent$$serializer.getDescriptor(..), 0, ThemeVideoUrls$$serializer.INSTANCE, 0);
      L_1a8:
      L_1bf:
        Decoder.a(..).b(PartialVideoComponent$$serializer.getDescriptor(..));
        new PartialVideoComponent(0, kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..));
        return new PartialVideoComponent(..);
    }

    public Object deserialize(Decoder p0) {
        PartialVideoComponent$$serializer.deserialize(p0);
        return PartialVideoComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PartialVideoComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PartialVideoComponent p1) {
        p0.getClass();
        p1.getClass();
        PartialVideoComponent$$serializer.getDescriptor();
        p0.a(PartialVideoComponent$$serializer.getDescriptor(..));
        PartialVideoComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PartialVideoComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(PartialVideoComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PartialVideoComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialVideoComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialVideoComponent$Companion {
    private PartialVideoComponent$Companion() {
        new Object();
        return;
    }

    public PartialVideoComponent$Companion(DefaultConstructorMarker p0) {
        new PartialVideoComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PartialVideoComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialWebViewComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialWebViewComponent$$serializer {
    public static final PartialWebViewComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PartialWebViewComponent$$serializer();
        INSTANCE = new PartialWebViewComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.PartialWebViewComponent", new PartialWebViewComponent$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PartialWebViewComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(z30.a);
        return 1;
    }

    public PartialWebViewComponent deserialize(Decoder p0) {
        p0.getClass();
        PartialWebViewComponent$$serializer.getDescriptor();
        p0.a(PartialWebViewComponent$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(PartialWebViewComponent$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).a0(PartialWebViewComponent$$serializer.getDescriptor(..), 0, z30.a, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(PartialWebViewComponent$$serializer.getDescriptor(..));
        new PartialWebViewComponent(1, kp0.a0(..), 0);
        return new PartialWebViewComponent(..);
    }

    public Object deserialize(Decoder p0) {
        PartialWebViewComponent$$serializer.deserialize(p0);
        return PartialWebViewComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PartialWebViewComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PartialWebViewComponent p1) {
        p0.getClass();
        p1.getClass();
        PartialWebViewComponent$$serializer.getDescriptor();
        p0.a(PartialWebViewComponent$$serializer.getDescriptor(..));
        PartialWebViewComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PartialWebViewComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(PartialWebViewComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PartialWebViewComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PartialWebViewComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PartialWebViewComponent$Companion {
    private PartialWebViewComponent$Companion() {
        new Object();
        return;
    }

    public PartialWebViewComponent$Companion(DefaultConstructorMarker p0) {
        new PartialWebViewComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PartialWebViewComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PaywallAnimation$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PaywallAnimation$$serializer {
    public static final PaywallAnimation$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PaywallAnimation$$serializer();
        INSTANCE = new PaywallAnimation$$serializer(..);
        new PluginGeneratedSerialDescriptor("animation", new PaywallAnimation$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("type", 0);
        PluginGeneratedSerialDescriptor.j("ms_delay", 0);
        PluginGeneratedSerialDescriptor.j("ms_duration", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PaywallAnimation$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 3;
    }

    public PaywallAnimation deserialize(Decoder p0) {
        p0.getClass();
        PaywallAnimation$$serializer.getDescriptor();
        p0.a(PaywallAnimation$$serializer.getDescriptor(..));
      L_13:
        if (if-eqz(1)) goto L_43;
        Decoder.a(..).u(PaywallAnimation$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_41;
        if (if-eqz(kp0.u(..))) goto L_35;
        if (if-eq(kp0.u(..), 1)) goto L_2e;
        if (if-ne(kp0.u(..), 2)) goto L_2a;
        Decoder.a(..).n(PaywallAnimation$$serializer.getDescriptor(..), 2);
      L_2a:
        l61.f(kp0.u(..));
        return 0;
      L_2e:
        Decoder.a(..).n(PaywallAnimation$$serializer.getDescriptor(..), 1);
      L_35:
        Decoder.a(..).c0(PaywallAnimation$$serializer.getDescriptor(..), 0, AnimationTypeSerializer.INSTANCE, 0);
      L_41:
      L_43:
        Decoder.a(..).b(PaywallAnimation$$serializer.getDescriptor(..));
        new PaywallAnimation(0, kp0.c0(..), kp0.n(..), kp0.n(..), 0);
        return new PaywallAnimation(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallAnimation$$serializer.deserialize(p0);
        return PaywallAnimation$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallAnimation$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallAnimation p1) {
        p0.getClass();
        p1.getClass();
        PaywallAnimation$$serializer.getDescriptor();
        p0.a(PaywallAnimation$$serializer.getDescriptor(..));
        PaywallAnimation.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PaywallAnimation$$serializer.getDescriptor(..));
        Encoder.a(..).b(PaywallAnimation$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallAnimation$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PaywallAnimation$AnimationType
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PaywallAnimation$AnimationType extends Enum {
    private static final PaywallAnimation$AnimationType[] $VALUES;
    public static final PaywallAnimation$AnimationType$Companion Companion;
    public static final PaywallAnimation$AnimationType EASE_IN;
    public static final PaywallAnimation$AnimationType EASE_IN_OUT;
    public static final PaywallAnimation$AnimationType EASE_OUT;
    public static final PaywallAnimation$AnimationType LINEAR;

    private static final PaywallAnimation$AnimationType[] $values() {
        return v0;
    }

    static <clinit>() {
        new PaywallAnimation$AnimationType("EASE_IN", 0);
        EASE_IN = new PaywallAnimation$AnimationType(..);
        new PaywallAnimation$AnimationType("EASE_OUT", 1);
        EASE_OUT = new PaywallAnimation$AnimationType(..);
        new PaywallAnimation$AnimationType("EASE_IN_OUT", 2);
        EASE_IN_OUT = new PaywallAnimation$AnimationType(..);
        new PaywallAnimation$AnimationType("LINEAR", 3);
        LINEAR = new PaywallAnimation$AnimationType(..);
        PaywallAnimation$AnimationType.$values();
        $VALUES = PaywallAnimation$AnimationType.$values(..);
        new PaywallAnimation$AnimationType$Companion(0);
        Companion = new PaywallAnimation$AnimationType$Companion(..);
        return;
    }

    private PaywallAnimation$AnimationType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static PaywallAnimation$AnimationType valueOf(String p0) {
        Enum.valueOf(PaywallAnimation$AnimationType.class, p0);
        return Enum.valueOf(..);
    }

    public static PaywallAnimation$AnimationType[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PaywallAnimation$AnimationType$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PaywallAnimation$AnimationType$Companion {
    private PaywallAnimation$AnimationType$Companion() {
        new Object();
        return;
    }

    public PaywallAnimation$AnimationType$Companion(DefaultConstructorMarker p0) {
        new PaywallAnimation$AnimationType$Companion();
        return;
    }

    public final KSerializer serializer() {
        return AnimationTypeSerializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PaywallAnimation$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PaywallAnimation$Companion {
    private PaywallAnimation$Companion() {
        new Object();
        return;
    }

    public PaywallAnimation$Companion(DefaultConstructorMarker p0) {
        new PaywallAnimation$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PaywallAnimation$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PaywallComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PaywallComponent$Companion {
    static final PaywallComponent$Companion $$INSTANCE;

    static <clinit>() {
        new PaywallComponent$Companion();
        $$INSTANCE = new PaywallComponent$Companion(..);
        return;
    }

    private PaywallComponent$Companion() {
        new Object();
        return;
    }

    public final KSerializer serializer() {
        new PaywallComponentSerializer();
        return new PaywallComponentSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PaywallComponentSerializer$descriptor$1
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class PaywallComponentSerializer$descriptor$1 extends Lambda {
    public static final PaywallComponentSerializer$descriptor$1 INSTANCE;

    static <clinit>() {
        new PaywallComponentSerializer$descriptor$1();
        INSTANCE = new PaywallComponentSerializer$descriptor$1(..);
        return;
    }

    public PaywallComponentSerializer$descriptor$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        PaywallComponentSerializer$descriptor$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(uh0 p0) {
        p0.getClass();
        np3.H0(yv5.a);
        p0.a("type", bw5.b, EmptyList.d);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PaywallTransition$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PaywallTransition$$serializer {
    public static final PaywallTransition$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PaywallTransition$$serializer();
        INSTANCE = new PaywallTransition$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.PaywallTransition", new PaywallTransition$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("type", 1);
        PluginGeneratedSerialDescriptor.j("displacement_strategy", 0);
        PluginGeneratedSerialDescriptor.j("animation", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PaywallTransition$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(PaywallAnimation$$serializer.INSTANCE);
        return 3;
    }

    public PaywallTransition deserialize(Decoder p0) {
        p0.getClass();
        PaywallTransition$$serializer.getDescriptor();
        p0.a(PaywallTransition$$serializer.getDescriptor(..));
      L_13:
        if (if-eqz(1)) goto L_4d;
        Decoder.a(..).u(PaywallTransition$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_4b;
        if (if-eqz(kp0.u(..))) goto L_3f;
        if (if-eq(kp0.u(..), 1)) goto L_33;
        if (if-ne(kp0.u(..), 2)) goto L_2f;
        Decoder.a(..).a0(PaywallTransition$$serializer.getDescriptor(..), 2, PaywallAnimation$$serializer.INSTANCE, 0);
      L_2f:
        l61.f(kp0.a0(..));
        return 0;
      L_33:
        Decoder.a(..).c0(PaywallTransition$$serializer.getDescriptor(..), 1, DisplacementStrategyDeserializer.INSTANCE, 0);
      L_3f:
        Decoder.a(..).c0(PaywallTransition$$serializer.getDescriptor(..), 0, TransitionTypeSerializer.INSTANCE, 0);
      L_4b:
      L_4d:
        Decoder.a(..).b(PaywallTransition$$serializer.getDescriptor(..));
        new PaywallTransition(0, kp0.c0(..), kp0.c0(..), kp0.a0(..), 0);
        return new PaywallTransition(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallTransition$$serializer.deserialize(p0);
        return PaywallTransition$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallTransition$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallTransition p1) {
        p0.getClass();
        p1.getClass();
        PaywallTransition$$serializer.getDescriptor();
        p0.a(PaywallTransition$$serializer.getDescriptor(..));
        PaywallTransition.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PaywallTransition$$serializer.getDescriptor(..));
        Encoder.a(..).b(PaywallTransition$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallTransition$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PaywallTransition$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PaywallTransition$Companion {
    private PaywallTransition$Companion() {
        new Object();
        return;
    }

    public PaywallTransition$Companion(DefaultConstructorMarker p0) {
        new PaywallTransition$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PaywallTransition$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PaywallTransition$DisplacementStrategy
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PaywallTransition$DisplacementStrategy extends Enum {
    private static final PaywallTransition$DisplacementStrategy[] $VALUES;
    public static final PaywallTransition$DisplacementStrategy$Companion Companion;
    public static final PaywallTransition$DisplacementStrategy GREEDY;
    public static final PaywallTransition$DisplacementStrategy LAZY;

    private static final PaywallTransition$DisplacementStrategy[] $values() {
        return v0;
    }

    static <clinit>() {
        new PaywallTransition$DisplacementStrategy("GREEDY", 0);
        GREEDY = new PaywallTransition$DisplacementStrategy(..);
        new PaywallTransition$DisplacementStrategy("LAZY", 1);
        LAZY = new PaywallTransition$DisplacementStrategy(..);
        PaywallTransition$DisplacementStrategy.$values();
        $VALUES = PaywallTransition$DisplacementStrategy.$values(..);
        new PaywallTransition$DisplacementStrategy$Companion(0);
        Companion = new PaywallTransition$DisplacementStrategy$Companion(..);
        return;
    }

    private PaywallTransition$DisplacementStrategy(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static PaywallTransition$DisplacementStrategy valueOf(String p0) {
        Enum.valueOf(PaywallTransition$DisplacementStrategy.class, p0);
        return Enum.valueOf(..);
    }

    public static PaywallTransition$DisplacementStrategy[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PaywallTransition$DisplacementStrategy$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PaywallTransition$DisplacementStrategy$Companion {
    private PaywallTransition$DisplacementStrategy$Companion() {
        new Object();
        return;
    }

    public PaywallTransition$DisplacementStrategy$Companion(DefaultConstructorMarker p0) {
        new PaywallTransition$DisplacementStrategy$Companion();
        return;
    }

    public final KSerializer serializer() {
        return DisplacementStrategyDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PaywallTransition$TransitionType
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PaywallTransition$TransitionType extends Enum {
    private static final PaywallTransition$TransitionType[] $VALUES;
    public static final PaywallTransition$TransitionType$Companion Companion;
    public static final PaywallTransition$TransitionType FADE;
    public static final PaywallTransition$TransitionType FADE_AND_SCALE;
    public static final PaywallTransition$TransitionType SCALE;
    public static final PaywallTransition$TransitionType SLIDE;

    private static final PaywallTransition$TransitionType[] $values() {
        return v0;
    }

    static <clinit>() {
        new PaywallTransition$TransitionType("FADE", 0);
        FADE = new PaywallTransition$TransitionType(..);
        new PaywallTransition$TransitionType("FADE_AND_SCALE", 1);
        FADE_AND_SCALE = new PaywallTransition$TransitionType(..);
        new PaywallTransition$TransitionType("SCALE", 2);
        SCALE = new PaywallTransition$TransitionType(..);
        new PaywallTransition$TransitionType("SLIDE", 3);
        SLIDE = new PaywallTransition$TransitionType(..);
        PaywallTransition$TransitionType.$values();
        $VALUES = PaywallTransition$TransitionType.$values(..);
        new PaywallTransition$TransitionType$Companion(0);
        Companion = new PaywallTransition$TransitionType$Companion(..);
        return;
    }

    private PaywallTransition$TransitionType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static PaywallTransition$TransitionType valueOf(String p0) {
        Enum.valueOf(PaywallTransition$TransitionType.class, p0);
        return Enum.valueOf(..);
    }

    public static PaywallTransition$TransitionType[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PaywallTransition$TransitionType$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PaywallTransition$TransitionType$Companion {
    private PaywallTransition$TransitionType$Companion() {
        new Object();
        return;
    }

    public PaywallTransition$TransitionType$Companion(DefaultConstructorMarker p0) {
        new PaywallTransition$TransitionType$Companion();
        return;
    }

    public final KSerializer serializer() {
        return TransitionTypeSerializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$$serializer {
    public static final PurchaseButtonComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PurchaseButtonComponent$$serializer();
        INSTANCE = new PurchaseButtonComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("purchase_button", new PurchaseButtonComponent$$serializer(..), 4);
        PluginGeneratedSerialDescriptor.j("stack", 0);
        PluginGeneratedSerialDescriptor.j("action", 1);
        PluginGeneratedSerialDescriptor.j("method", 1);
        PluginGeneratedSerialDescriptor.j("name", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PurchaseButtonComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(ActionDeserializer.INSTANCE);
        np3.H(PurchaseButtonMethodDeserializer.INSTANCE);
        np3.H(bw5.a);
        return 4;
    }

    public PurchaseButtonComponent deserialize(Decoder p0) {
        p0.getClass();
        PurchaseButtonComponent$$serializer.getDescriptor();
        p0.a(PurchaseButtonComponent$$serializer.getDescriptor(..));
      L_14:
        if (if-eqz(1)) goto L_5d;
        Decoder.a(..).u(PurchaseButtonComponent$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_5b;
        if (if-eqz(kp0.u(..))) goto L_4f;
        if (if-eq(kp0.u(..), 1)) goto L_43;
        if (if-eq(kp0.u(..), 2)) goto L_37;
        if (if-ne(kp0.u(..), 3)) goto L_33;
        Decoder.a(..).a0(PurchaseButtonComponent$$serializer.getDescriptor(..), 3, bw5.a, 0);
      L_33:
        l61.f(kp0.a0(..));
        return 0;
      L_37:
        Decoder.a(..).a0(PurchaseButtonComponent$$serializer.getDescriptor(..), 3, PurchaseButtonMethodDeserializer.INSTANCE, 0);
      L_43:
        Decoder.a(..).a0(PurchaseButtonComponent$$serializer.getDescriptor(..), 1, ActionDeserializer.INSTANCE, 0);
      L_4f:
        Decoder.a(..).c0(PurchaseButtonComponent$$serializer.getDescriptor(..), 0, StackComponent$$serializer.INSTANCE, 0);
      L_5b:
      L_5d:
        Decoder.a(..).b(PurchaseButtonComponent$$serializer.getDescriptor(..));
        new PurchaseButtonComponent(0, kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new PurchaseButtonComponent(..);
    }

    public Object deserialize(Decoder p0) {
        PurchaseButtonComponent$$serializer.deserialize(p0);
        return PurchaseButtonComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PurchaseButtonComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PurchaseButtonComponent p1) {
        p0.getClass();
        p1.getClass();
        PurchaseButtonComponent$$serializer.getDescriptor();
        p0.a(PurchaseButtonComponent$$serializer.getDescriptor(..));
        PurchaseButtonComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PurchaseButtonComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(PurchaseButtonComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PurchaseButtonComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$Action
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$Action extends Enum {
    private static final PurchaseButtonComponent$Action[] $VALUES;
    public static final PurchaseButtonComponent$Action$Companion Companion;
    public static final PurchaseButtonComponent$Action IN_APP_CHECKOUT;
    public static final PurchaseButtonComponent$Action WEB_CHECKOUT;
    public static final PurchaseButtonComponent$Action WEB_PRODUCT_SELECTION;

    private static final PurchaseButtonComponent$Action[] $values() {
        return v0;
    }

    static <clinit>() {
        new PurchaseButtonComponent$Action("IN_APP_CHECKOUT", 0);
        IN_APP_CHECKOUT = new PurchaseButtonComponent$Action(..);
        new PurchaseButtonComponent$Action("WEB_CHECKOUT", 1);
        WEB_CHECKOUT = new PurchaseButtonComponent$Action(..);
        new PurchaseButtonComponent$Action("WEB_PRODUCT_SELECTION", 2);
        WEB_PRODUCT_SELECTION = new PurchaseButtonComponent$Action(..);
        PurchaseButtonComponent$Action.$values();
        $VALUES = PurchaseButtonComponent$Action.$values(..);
        new PurchaseButtonComponent$Action$Companion(0);
        Companion = new PurchaseButtonComponent$Action$Companion(..);
        return;
    }

    private PurchaseButtonComponent$Action(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static PurchaseButtonComponent$Action valueOf(String p0) {
        Enum.valueOf(PurchaseButtonComponent$Action.class, p0);
        return Enum.valueOf(..);
    }

    public static PurchaseButtonComponent$Action[] values() {
        Object.clone();
        return Object.clone(..);
    }

    public final PurchaseButtonComponent$Method toMethod() {
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_23;
        if (if-eq(Enum.ordinal(..), 2)) goto L_1d;
        if (if-ne(Enum.ordinal(..), 3)) goto L_18;
        new PurchaseButtonComponent$Method$WebProductSelection(0, 0, 3, 0);
        return new PurchaseButtonComponent$Method$WebProductSelection(..);
      L_18:
        ra0.d();
        return 0;
      L_1d:
        new PurchaseButtonComponent$Method$WebCheckout(0, 0, 3, 0);
        return new PurchaseButtonComponent$Method$WebCheckout(..);
      L_23:
        return PurchaseButtonComponent$Method$InAppCheckout.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$Action$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$Action$Companion {
    private PurchaseButtonComponent$Action$Companion() {
        new Object();
        return;
    }

    public PurchaseButtonComponent$Action$Companion(DefaultConstructorMarker p0) {
        new PurchaseButtonComponent$Action$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ActionDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$Companion {
    private PurchaseButtonComponent$Companion() {
        new Object();
        return;
    }

    public PurchaseButtonComponent$Companion(DefaultConstructorMarker p0) {
        new PurchaseButtonComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PurchaseButtonComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$CustomUrl
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$CustomUrl {
    public static final PurchaseButtonComponent$CustomUrl$Companion Companion;
    private final String appUserIdParam;
    private final String envParam;
    private final String packageParam;
    private final String urlLid;

    static <clinit>() {
        new PurchaseButtonComponent$CustomUrl$Companion(0);
        Companion = new PurchaseButtonComponent$CustomUrl$Companion(..);
        return;
    }

    private PurchaseButtonComponent$CustomUrl(int p0, String p1, String p2, String p3, String p4, ih5 p5) {
        if (if-ne(1, p5)) goto L_27;
        new Object();
        urlLid = p1;
        if (if-nez(p1)) goto L_12;
        packageParam = 0;
      L_12:
        packageParam = p2;
      L_14:
        if (if-nez(p1)) goto L_1b;
        appUserIdParam = 0;
      L_1b:
        appUserIdParam = p3;
      L_1d:
        if (if-nez(p0)) goto L_24;
        envParam = 0;
        return;
      L_24:
        envParam = p4;
        return;
      L_27:
        PurchaseButtonComponent$CustomUrl$$serializer.getDescriptor();
        de4.H(p0, 1, PurchaseButtonComponent$CustomUrl$$serializer.getDescriptor(..));
        throw 0;
    }

    public PurchaseButtonComponent$CustomUrl(int p0, String p1, String p2, String p3, String p4, ih5 p5, DefaultConstructorMarker p6) {
        new PurchaseButtonComponent$CustomUrl(p0, p1, p2, p3, p4, p5);
        return;
    }

    private PurchaseButtonComponent$CustomUrl(String p0, String p1, String p2, String p3) {
        p0.getClass();
        new Object();
        urlLid = p0;
        packageParam = p1;
        appUserIdParam = p2;
        envParam = p3;
        return;
    }

    public PurchaseButtonComponent$CustomUrl(String p0, String p1, String p2, String p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_b;
      L_b:
        if (if-eqz(p4)) goto L_10;
      L_10:
        new PurchaseButtonComponent$CustomUrl(p0, 0, 0, 0, 0);
        return;
    }

    public PurchaseButtonComponent$CustomUrl(String p0, String p1, String p2, String p3, DefaultConstructorMarker p4) {
        new PurchaseButtonComponent$CustomUrl(p0, p1, p2, p3);
        return;
    }

    public static PurchaseButtonComponent$CustomUrl copy-MN4ShmA$default(PurchaseButtonComponent$CustomUrl p0, String p1, String p2, String p3, String p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy-MN4ShmA(urlLid, packageParam, appUserIdParam, envParam);
        return PurchaseButtonComponent$CustomUrl.copy-MN4ShmA(..);
    }

    public static void getAppUserIdParam$annotations() {
        return;
    }

    public static void getEnvParam$annotations() {
        return;
    }

    public static void getPackageParam$annotations() {
        return;
    }

    public static void getUrlLid-z7Tp-4o$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PurchaseButtonComponent$CustomUrl p0, lp0 p1, SerialDescriptor p2) {
        LocalizationKey.box-impl(urlLid);
        p1.V(p2, 0, LocalizationKey$$serializer.INSTANCE, LocalizationKey.box-impl(..));
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_13;
      L_13:
        if (if-eqz(packageParam)) goto L_1f;
      L_17:
        p1.A(p2, 1, bw5.a, packageParam);
      L_1f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_26;
      L_26:
        if (if-eqz(appUserIdParam)) goto L_32;
      L_2a:
        p1.A(p2, 2, bw5.a, appUserIdParam);
      L_32:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_39;
      L_39:
        if (if-eqz(envParam)) goto L_45;
      L_3d:
        p1.A(p2, 3, bw5.a, envParam);
      L_45:
        return;
    }

    public final String component1-z7Tp-4o() {
        return urlLid;
    }

    public final String component2() {
        return packageParam;
    }

    public final String component3() {
        return appUserIdParam;
    }

    public final String component4() {
        return envParam;
    }

    public final PurchaseButtonComponent$CustomUrl copy-MN4ShmA(String p0, String p1, String p2, String p3) {
        p0.getClass();
        new PurchaseButtonComponent$CustomUrl(p0, p1, p2, p3, 0);
        return new PurchaseButtonComponent$CustomUrl(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        LocalizationKey.equals-impl0(urlLid, urlLid);
        if (if-nez(LocalizationKey.equals-impl0(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(packageParam, packageParam);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(appUserIdParam, appUserIdParam);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(envParam, envParam);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        return 1;
    }

    public final String getAppUserIdParam() {
        return appUserIdParam;
    }

    public final String getEnvParam() {
        return envParam;
    }

    public final String getPackageParam() {
        return packageParam;
    }

    public final String getUrlLid-z7Tp-4o() {
        return urlLid;
    }

    public int hashCode() {
        LocalizationKey.hashCode-impl(urlLid);
        if (if-nez(packageParam)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        if (if-nez(appUserIdParam)) goto L_1c;
      L_1c:
        0.hashCode();
      L_20:
        if (if-nez(envParam)) goto L_28;
      L_28:
        envParam.hashCode();
      L_2c:
        return LocalizationKey.hashCode-impl(..);
    }

    public String toString() {
        new StringBuilder("CustomUrl(urlLid=");
        LocalizationKey.toString-impl(urlLid);
        new StringBuilder(..).append(LocalizationKey.toString-impl(..));
        new StringBuilder(..).append(", packageParam=");
        new StringBuilder(..).append(packageParam);
        new StringBuilder(..).append(", appUserIdParam=");
        new StringBuilder(..).append(appUserIdParam);
        new StringBuilder(..).append(", envParam=");
        sx2.r(new StringBuilder(..), envParam, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$CustomUrl$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$CustomUrl$$serializer {
    public static final PurchaseButtonComponent$CustomUrl$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PurchaseButtonComponent$CustomUrl$$serializer();
        INSTANCE = new PurchaseButtonComponent$CustomUrl$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent.CustomUrl", new PurchaseButtonComponent$CustomUrl$$serializer(..), 4);
        PluginGeneratedSerialDescriptor.j("url_lid", 0);
        PluginGeneratedSerialDescriptor.j("package_param", 1);
        PluginGeneratedSerialDescriptor.j("app_user_id_param", 1);
        PluginGeneratedSerialDescriptor.j("env_param", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PurchaseButtonComponent$CustomUrl$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        return 4;
    }

    public PurchaseButtonComponent$CustomUrl deserialize(Decoder p0) {
        p0.getClass();
        PurchaseButtonComponent$CustomUrl$$serializer.getDescriptor();
        p0.a(PurchaseButtonComponent$CustomUrl$$serializer.getDescriptor(..));
      L_14:
        if (if-eqz(1)) goto L_6d;
        Decoder.a(..).u(PurchaseButtonComponent$CustomUrl$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_6b;
        if (if-eqz(kp0.u(..))) goto L_4f;
        if (if-eq(kp0.u(..), 1)) goto L_43;
        if (if-eq(kp0.u(..), 2)) goto L_37;
        if (if-ne(kp0.u(..), 3)) goto L_33;
        Decoder.a(..).a0(PurchaseButtonComponent$CustomUrl$$serializer.getDescriptor(..), 3, bw5.a, 0);
      L_33:
        l61.f(kp0.a0(..));
        return 0;
      L_37:
        Decoder.a(..).a0(PurchaseButtonComponent$CustomUrl$$serializer.getDescriptor(..), 3, bw5.a, 0);
      L_43:
        Decoder.a(..).a0(PurchaseButtonComponent$CustomUrl$$serializer.getDescriptor(..), 1, bw5.a, 0);
      L_4f:
        if (if-eqz(0)) goto L_58;
        LocalizationKey.box-impl(0);
      L_58:
      L_59:
        Decoder.a(..).c0(PurchaseButtonComponent$CustomUrl$$serializer.getDescriptor(..), 0, LocalizationKey$$serializer.INSTANCE, 0);
        if (if-eqz(kp0.c0(..))) goto L_67;
        kp0.c0(..).unbox-impl();
      L_67:
      L_68:
      L_6b:
      L_6d:
        Decoder.a(..).b(PurchaseButtonComponent$CustomUrl$$serializer.getDescriptor(..));
        new PurchaseButtonComponent$CustomUrl(0, 0, kp0.a0(..), kp0.a0(..), kp0.a0(..), 0, 0);
        return new PurchaseButtonComponent$CustomUrl(..);
    }

    public Object deserialize(Decoder p0) {
        PurchaseButtonComponent$CustomUrl$$serializer.deserialize(p0);
        return PurchaseButtonComponent$CustomUrl$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PurchaseButtonComponent$CustomUrl$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PurchaseButtonComponent$CustomUrl p1) {
        p0.getClass();
        p1.getClass();
        PurchaseButtonComponent$CustomUrl$$serializer.getDescriptor();
        p0.a(PurchaseButtonComponent$CustomUrl$$serializer.getDescriptor(..));
        PurchaseButtonComponent$CustomUrl.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PurchaseButtonComponent$CustomUrl$$serializer.getDescriptor(..));
        Encoder.a(..).b(PurchaseButtonComponent$CustomUrl$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PurchaseButtonComponent$CustomUrl$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$CustomUrl$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$CustomUrl$Companion {
    private PurchaseButtonComponent$CustomUrl$Companion() {
        new Object();
        return;
    }

    public PurchaseButtonComponent$CustomUrl$Companion(DefaultConstructorMarker p0) {
        new PurchaseButtonComponent$CustomUrl$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PurchaseButtonComponent$CustomUrl$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$Method
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public abstract class PurchaseButtonComponent$Method {
    public static final PurchaseButtonComponent$Method$Companion Companion;

    static <clinit>() {
        Companion = PurchaseButtonComponent$Method$Companion.$$INSTANCE;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$Method$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$Method$Companion {
    static final PurchaseButtonComponent$Method$Companion $$INSTANCE;

    static <clinit>() {
        new PurchaseButtonComponent$Method$Companion();
        $$INSTANCE = new PurchaseButtonComponent$Method$Companion(..);
        return;
    }

    private PurchaseButtonComponent$Method$Companion() {
        new Object();
        return;
    }

    public final KSerializer serializer() {
        return PurchaseButtonMethodDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$Method$CustomWebCheckout
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$Method$CustomWebCheckout {
    public static final PurchaseButtonComponent$Method$CustomWebCheckout$Companion Companion;
    private final Boolean autoDismiss;
    private final PurchaseButtonComponent$CustomUrl customUrl;
    private final ButtonComponent$UrlMethod openMethod;

    static <clinit>() {
        new PurchaseButtonComponent$Method$CustomWebCheckout$Companion(0);
        Companion = new PurchaseButtonComponent$Method$CustomWebCheckout$Companion(..);
        return;
    }

    public PurchaseButtonComponent$Method$CustomWebCheckout(int p0, PurchaseButtonComponent$CustomUrl p1, Boolean p2, ButtonComponent$UrlMethod p3, ih5 p4) {
        if (if-ne(1, p4)) goto L_1e;
        new Object();
        customUrl = p1;
        if (if-nez(p1)) goto L_12;
        autoDismiss = 0;
      L_12:
        autoDismiss = p2;
      L_14:
        if (if-nez(p0)) goto L_1b;
        openMethod = 0;
        return;
      L_1b:
        openMethod = p3;
        return;
      L_1e:
        PurchaseButtonComponent$Method$CustomWebCheckout$$serializer.getDescriptor();
        de4.H(p0, 1, PurchaseButtonComponent$Method$CustomWebCheckout$$serializer.getDescriptor(..));
        throw 0;
    }

    public PurchaseButtonComponent$Method$CustomWebCheckout(PurchaseButtonComponent$CustomUrl p0, Boolean p1, ButtonComponent$UrlMethod p2) {
        p0.getClass();
        new Object();
        customUrl = p0;
        autoDismiss = p1;
        openMethod = p2;
        return;
    }

    public PurchaseButtonComponent$Method$CustomWebCheckout(PurchaseButtonComponent$CustomUrl p0, Boolean p1, ButtonComponent$UrlMethod p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_b;
      L_b:
        new PurchaseButtonComponent$Method$CustomWebCheckout(p0, 0, 0);
        return;
    }

    public static PurchaseButtonComponent$Method$CustomWebCheckout copy$default(PurchaseButtonComponent$Method$CustomWebCheckout p0, PurchaseButtonComponent$CustomUrl p1, Boolean p2, ButtonComponent$UrlMethod p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(customUrl, autoDismiss, openMethod);
        return PurchaseButtonComponent$Method$CustomWebCheckout.copy(..);
    }

    public static void getAutoDismiss$annotations() {
        return;
    }

    public static void getCustomUrl$annotations() {
        return;
    }

    public static void getOpenMethod$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PurchaseButtonComponent$Method$CustomWebCheckout p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, PurchaseButtonComponent$CustomUrl$$serializer.INSTANCE, customUrl);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f;
      L_f:
        if (if-eqz(autoDismiss)) goto L_1b;
      L_13:
        p1.A(p2, 1, z30.a, autoDismiss);
      L_1b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_22;
      L_22:
        if (if-eqz(openMethod)) goto L_2e;
      L_26:
        p1.A(p2, 2, UrlMethodDeserializer.INSTANCE, openMethod);
      L_2e:
        return;
    }

    public final PurchaseButtonComponent$CustomUrl component1() {
        return customUrl;
    }

    public final Boolean component2() {
        return autoDismiss;
    }

    public final ButtonComponent$UrlMethod component3() {
        return openMethod;
    }

    public final PurchaseButtonComponent$Method$CustomWebCheckout copy(PurchaseButtonComponent$CustomUrl p0, Boolean p1, ButtonComponent$UrlMethod p2) {
        p0.getClass();
        new PurchaseButtonComponent$Method$CustomWebCheckout(p0, p1, p2);
        return new PurchaseButtonComponent$Method$CustomWebCheckout(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(customUrl, customUrl);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(autoDismiss, autoDismiss);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(openMethod, openMethod)) goto L_29;
        return 0;
      L_29:
        return 1;
    }

    public final Boolean getAutoDismiss() {
        return autoDismiss;
    }

    public final PurchaseButtonComponent$CustomUrl getCustomUrl() {
        return customUrl;
    }

    public final ButtonComponent$UrlMethod getOpenMethod() {
        return openMethod;
    }

    public int hashCode() {
        customUrl.hashCode();
        if (if-nez(autoDismiss)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        if (if-nez(openMethod)) goto L_1b;
      L_1b:
        openMethod.hashCode();
      L_1f:
        return PurchaseButtonComponent$CustomUrl.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CustomWebCheckout(customUrl=");
        new StringBuilder(..).append(customUrl);
        new StringBuilder(..).append(", autoDismiss=");
        new StringBuilder(..).append(autoDismiss);
        new StringBuilder(..).append(", openMethod=");
        new StringBuilder(..).append(openMethod);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$Method$CustomWebCheckout$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$Method$CustomWebCheckout$$serializer {
    public static final PurchaseButtonComponent$Method$CustomWebCheckout$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PurchaseButtonComponent$Method$CustomWebCheckout$$serializer();
        INSTANCE = new PurchaseButtonComponent$Method$CustomWebCheckout$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent.Method.CustomWebCheckout", new PurchaseButtonComponent$Method$CustomWebCheckout$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("custom_url", 0);
        PluginGeneratedSerialDescriptor.j("auto_dismiss", 1);
        PluginGeneratedSerialDescriptor.j("open_method", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PurchaseButtonComponent$Method$CustomWebCheckout$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(z30.a);
        np3.H(UrlMethodDeserializer.INSTANCE);
        return 3;
    }

    public PurchaseButtonComponent$Method$CustomWebCheckout deserialize(Decoder p0) {
        p0.getClass();
        PurchaseButtonComponent$Method$CustomWebCheckout$$serializer.getDescriptor();
        p0.a(PurchaseButtonComponent$Method$CustomWebCheckout$$serializer.getDescriptor(..));
      L_13:
        if (if-eqz(1)) goto L_4d;
        Decoder.a(..).u(PurchaseButtonComponent$Method$CustomWebCheckout$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_4b;
        if (if-eqz(kp0.u(..))) goto L_3f;
        if (if-eq(kp0.u(..), 1)) goto L_33;
        if (if-ne(kp0.u(..), 2)) goto L_2f;
        Decoder.a(..).a0(PurchaseButtonComponent$Method$CustomWebCheckout$$serializer.getDescriptor(..), 2, UrlMethodDeserializer.INSTANCE, 0);
      L_2f:
        l61.f(kp0.a0(..));
        return 0;
      L_33:
        Decoder.a(..).a0(PurchaseButtonComponent$Method$CustomWebCheckout$$serializer.getDescriptor(..), 1, z30.a, 0);
      L_3f:
        Decoder.a(..).c0(PurchaseButtonComponent$Method$CustomWebCheckout$$serializer.getDescriptor(..), 0, PurchaseButtonComponent$CustomUrl$$serializer.INSTANCE, 0);
      L_4b:
      L_4d:
        Decoder.a(..).b(PurchaseButtonComponent$Method$CustomWebCheckout$$serializer.getDescriptor(..));
        new PurchaseButtonComponent$Method$CustomWebCheckout(0, kp0.c0(..), kp0.a0(..), kp0.a0(..), 0);
        return new PurchaseButtonComponent$Method$CustomWebCheckout(..);
    }

    public Object deserialize(Decoder p0) {
        PurchaseButtonComponent$Method$CustomWebCheckout$$serializer.deserialize(p0);
        return PurchaseButtonComponent$Method$CustomWebCheckout$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PurchaseButtonComponent$Method$CustomWebCheckout$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PurchaseButtonComponent$Method$CustomWebCheckout p1) {
        p0.getClass();
        p1.getClass();
        PurchaseButtonComponent$Method$CustomWebCheckout$$serializer.getDescriptor();
        p0.a(PurchaseButtonComponent$Method$CustomWebCheckout$$serializer.getDescriptor(..));
        PurchaseButtonComponent$Method$CustomWebCheckout.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PurchaseButtonComponent$Method$CustomWebCheckout$$serializer.getDescriptor(..));
        Encoder.a(..).b(PurchaseButtonComponent$Method$CustomWebCheckout$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PurchaseButtonComponent$Method$CustomWebCheckout$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$Method$CustomWebCheckout$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$Method$CustomWebCheckout$Companion {
    private PurchaseButtonComponent$Method$CustomWebCheckout$Companion() {
        new Object();
        return;
    }

    public PurchaseButtonComponent$Method$CustomWebCheckout$Companion(DefaultConstructorMarker p0) {
        new PurchaseButtonComponent$Method$CustomWebCheckout$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PurchaseButtonComponent$Method$CustomWebCheckout$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$Method$InAppCheckout
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$Method$InAppCheckout {
    private static final y63 $cachedSerializer$delegate;
    public static final PurchaseButtonComponent$Method$InAppCheckout INSTANCE;

    static <clinit>() {
        new PurchaseButtonComponent$Method$InAppCheckout();
        INSTANCE = new PurchaseButtonComponent$Method$InAppCheckout(..);
        a.a(LazyThreadSafetyMode.e, PurchaseButtonComponent$Method$InAppCheckout$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private PurchaseButtonComponent$Method$InAppCheckout() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        PurchaseButtonComponent$Method$InAppCheckout.get$cachedSerializer();
        return PurchaseButtonComponent$Method$InAppCheckout.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$Method$InAppCheckout$1
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class PurchaseButtonComponent$Method$InAppCheckout$1 extends Lambda {
    public static final PurchaseButtonComponent$Method$InAppCheckout$1 INSTANCE;

    static <clinit>() {
        new PurchaseButtonComponent$Method$InAppCheckout$1();
        INSTANCE = new PurchaseButtonComponent$Method$InAppCheckout$1(..);
        return;
    }

    public PurchaseButtonComponent$Method$InAppCheckout$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PurchaseButtonComponent$Method$InAppCheckout$1.invoke();
        return PurchaseButtonComponent$Method$InAppCheckout$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent.Method.InAppCheckout", PurchaseButtonComponent$Method$InAppCheckout.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$Method$Unknown
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$Method$Unknown {
    private static final y63 $cachedSerializer$delegate;
    public static final PurchaseButtonComponent$Method$Unknown INSTANCE;

    static <clinit>() {
        new PurchaseButtonComponent$Method$Unknown();
        INSTANCE = new PurchaseButtonComponent$Method$Unknown(..);
        a.a(LazyThreadSafetyMode.e, PurchaseButtonComponent$Method$Unknown$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private PurchaseButtonComponent$Method$Unknown() {
        new Object();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        PurchaseButtonComponent$Method$Unknown.get$cachedSerializer();
        return PurchaseButtonComponent$Method$Unknown.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$Method$Unknown$1
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class PurchaseButtonComponent$Method$Unknown$1 extends Lambda {
    public static final PurchaseButtonComponent$Method$Unknown$1 INSTANCE;

    static <clinit>() {
        new PurchaseButtonComponent$Method$Unknown$1();
        INSTANCE = new PurchaseButtonComponent$Method$Unknown$1(..);
        return;
    }

    public PurchaseButtonComponent$Method$Unknown$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PurchaseButtonComponent$Method$Unknown$1.invoke();
        return PurchaseButtonComponent$Method$Unknown$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent.Method.Unknown", PurchaseButtonComponent$Method$Unknown.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$Method$WebCheckout
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$Method$WebCheckout {
    public static final PurchaseButtonComponent$Method$WebCheckout$Companion Companion;
    private final Boolean autoDismiss;
    private final ButtonComponent$UrlMethod openMethod;

    static <clinit>() {
        new PurchaseButtonComponent$Method$WebCheckout$Companion(0);
        Companion = new PurchaseButtonComponent$Method$WebCheckout$Companion(..);
        return;
    }

    public PurchaseButtonComponent$Method$WebCheckout() {
        new PurchaseButtonComponent$Method$WebCheckout(0, 0, 3, 0);
        return;
    }

    public PurchaseButtonComponent$Method$WebCheckout(int p0, Boolean p1, ButtonComponent$UrlMethod p2, ih5 p3) {
        new Object();
        if (if-nez(p3)) goto L_b;
        autoDismiss = 0;
      L_b:
        autoDismiss = p1;
      L_d:
        if (if-nez(p0)) goto L_14;
        openMethod = 0;
        return;
      L_14:
        openMethod = p2;
        return;
    }

    public PurchaseButtonComponent$Method$WebCheckout(Boolean p0, ButtonComponent$UrlMethod p1) {
        new Object();
        autoDismiss = p0;
        openMethod = p1;
        return;
    }

    public PurchaseButtonComponent$Method$WebCheckout(Boolean p0, ButtonComponent$UrlMethod p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        if (if-eqz(p2)) goto L_b;
      L_b:
        new PurchaseButtonComponent$Method$WebCheckout(0, 0);
        return;
    }

    public static PurchaseButtonComponent$Method$WebCheckout copy$default(PurchaseButtonComponent$Method$WebCheckout p0, Boolean p1, ButtonComponent$UrlMethod p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(autoDismiss, openMethod);
        return PurchaseButtonComponent$Method$WebCheckout.copy(..);
    }

    public static void getAutoDismiss$annotations() {
        return;
    }

    public static void getOpenMethod$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PurchaseButtonComponent$Method$WebCheckout p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(autoDismiss)) goto L_13;
      L_b:
        p1.A(p2, 0, z30.a, autoDismiss);
      L_13:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1a;
      L_1a:
        if (if-eqz(openMethod)) goto L_26;
      L_1e:
        p1.A(p2, 1, UrlMethodDeserializer.INSTANCE, openMethod);
      L_26:
        return;
    }

    public final Boolean component1() {
        return autoDismiss;
    }

    public final ButtonComponent$UrlMethod component2() {
        return openMethod;
    }

    public final PurchaseButtonComponent$Method$WebCheckout copy(Boolean p0, ButtonComponent$UrlMethod p1) {
        new PurchaseButtonComponent$Method$WebCheckout(p0, p1);
        return new PurchaseButtonComponent$Method$WebCheckout(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(autoDismiss, autoDismiss);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(openMethod, openMethod)) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final Boolean getAutoDismiss() {
        return autoDismiss;
    }

    public final ButtonComponent$UrlMethod getOpenMethod() {
        return openMethod;
    }

    public int hashCode() {
        if (if-nez(autoDismiss)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(openMethod)) goto L_12;
      L_12:
        openMethod.hashCode();
      L_16:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WebCheckout(autoDismiss=");
        new StringBuilder(..).append(autoDismiss);
        new StringBuilder(..).append(", openMethod=");
        new StringBuilder(..).append(openMethod);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$Method$WebCheckout$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$Method$WebCheckout$$serializer {
    public static final PurchaseButtonComponent$Method$WebCheckout$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PurchaseButtonComponent$Method$WebCheckout$$serializer();
        INSTANCE = new PurchaseButtonComponent$Method$WebCheckout$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent.Method.WebCheckout", new PurchaseButtonComponent$Method$WebCheckout$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("auto_dismiss", 1);
        PluginGeneratedSerialDescriptor.j("open_method", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PurchaseButtonComponent$Method$WebCheckout$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(z30.a);
        np3.H(UrlMethodDeserializer.INSTANCE);
        return 2;
    }

    public PurchaseButtonComponent$Method$WebCheckout deserialize(Decoder p0) {
        p0.getClass();
        PurchaseButtonComponent$Method$WebCheckout$$serializer.getDescriptor();
        p0.a(PurchaseButtonComponent$Method$WebCheckout$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_3b;
        Decoder.a(..).u(PurchaseButtonComponent$Method$WebCheckout$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_39;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).a0(PurchaseButtonComponent$Method$WebCheckout$$serializer.getDescriptor(..), 1, UrlMethodDeserializer.INSTANCE, 0);
      L_2a:
        l61.f(UrlMethodDeserializer.INSTANCE);
        return 0;
      L_2e:
        Decoder.a(..).a0(PurchaseButtonComponent$Method$WebCheckout$$serializer.getDescriptor(..), 0, z30.a, 0);
      L_39:
      L_3b:
        Decoder.a(..).b(PurchaseButtonComponent$Method$WebCheckout$$serializer.getDescriptor(..));
        new PurchaseButtonComponent$Method$WebCheckout(0, kp0.a0(..), kp0.a0(..), 0);
        return new PurchaseButtonComponent$Method$WebCheckout(..);
    }

    public Object deserialize(Decoder p0) {
        PurchaseButtonComponent$Method$WebCheckout$$serializer.deserialize(p0);
        return PurchaseButtonComponent$Method$WebCheckout$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PurchaseButtonComponent$Method$WebCheckout$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PurchaseButtonComponent$Method$WebCheckout p1) {
        p0.getClass();
        p1.getClass();
        PurchaseButtonComponent$Method$WebCheckout$$serializer.getDescriptor();
        p0.a(PurchaseButtonComponent$Method$WebCheckout$$serializer.getDescriptor(..));
        PurchaseButtonComponent$Method$WebCheckout.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PurchaseButtonComponent$Method$WebCheckout$$serializer.getDescriptor(..));
        Encoder.a(..).b(PurchaseButtonComponent$Method$WebCheckout$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PurchaseButtonComponent$Method$WebCheckout$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$Method$WebCheckout$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$Method$WebCheckout$Companion {
    private PurchaseButtonComponent$Method$WebCheckout$Companion() {
        new Object();
        return;
    }

    public PurchaseButtonComponent$Method$WebCheckout$Companion(DefaultConstructorMarker p0) {
        new PurchaseButtonComponent$Method$WebCheckout$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PurchaseButtonComponent$Method$WebCheckout$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$Method$WebProductSelection
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$Method$WebProductSelection {
    public static final PurchaseButtonComponent$Method$WebProductSelection$Companion Companion;
    private final Boolean autoDismiss;
    private final ButtonComponent$UrlMethod openMethod;

    static <clinit>() {
        new PurchaseButtonComponent$Method$WebProductSelection$Companion(0);
        Companion = new PurchaseButtonComponent$Method$WebProductSelection$Companion(..);
        return;
    }

    public PurchaseButtonComponent$Method$WebProductSelection() {
        new PurchaseButtonComponent$Method$WebProductSelection(0, 0, 3, 0);
        return;
    }

    public PurchaseButtonComponent$Method$WebProductSelection(int p0, Boolean p1, ButtonComponent$UrlMethod p2, ih5 p3) {
        new Object();
        if (if-nez(p3)) goto L_b;
        autoDismiss = 0;
      L_b:
        autoDismiss = p1;
      L_d:
        if (if-nez(p0)) goto L_14;
        openMethod = 0;
        return;
      L_14:
        openMethod = p2;
        return;
    }

    public PurchaseButtonComponent$Method$WebProductSelection(Boolean p0, ButtonComponent$UrlMethod p1) {
        new Object();
        autoDismiss = p0;
        openMethod = p1;
        return;
    }

    public PurchaseButtonComponent$Method$WebProductSelection(Boolean p0, ButtonComponent$UrlMethod p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        if (if-eqz(p2)) goto L_b;
      L_b:
        new PurchaseButtonComponent$Method$WebProductSelection(0, 0);
        return;
    }

    public static PurchaseButtonComponent$Method$WebProductSelection copy$default(PurchaseButtonComponent$Method$WebProductSelection p0, Boolean p1, ButtonComponent$UrlMethod p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(autoDismiss, openMethod);
        return PurchaseButtonComponent$Method$WebProductSelection.copy(..);
    }

    public static void getAutoDismiss$annotations() {
        return;
    }

    public static void getOpenMethod$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PurchaseButtonComponent$Method$WebProductSelection p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(autoDismiss)) goto L_13;
      L_b:
        p1.A(p2, 0, z30.a, autoDismiss);
      L_13:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1a;
      L_1a:
        if (if-eqz(openMethod)) goto L_26;
      L_1e:
        p1.A(p2, 1, UrlMethodDeserializer.INSTANCE, openMethod);
      L_26:
        return;
    }

    public final Boolean component1() {
        return autoDismiss;
    }

    public final ButtonComponent$UrlMethod component2() {
        return openMethod;
    }

    public final PurchaseButtonComponent$Method$WebProductSelection copy(Boolean p0, ButtonComponent$UrlMethod p1) {
        new PurchaseButtonComponent$Method$WebProductSelection(p0, p1);
        return new PurchaseButtonComponent$Method$WebProductSelection(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(autoDismiss, autoDismiss);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(openMethod, openMethod)) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final Boolean getAutoDismiss() {
        return autoDismiss;
    }

    public final ButtonComponent$UrlMethod getOpenMethod() {
        return openMethod;
    }

    public int hashCode() {
        if (if-nez(autoDismiss)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(openMethod)) goto L_12;
      L_12:
        openMethod.hashCode();
      L_16:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WebProductSelection(autoDismiss=");
        new StringBuilder(..).append(autoDismiss);
        new StringBuilder(..).append(", openMethod=");
        new StringBuilder(..).append(openMethod);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$Method$WebProductSelection$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$Method$WebProductSelection$$serializer {
    public static final PurchaseButtonComponent$Method$WebProductSelection$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PurchaseButtonComponent$Method$WebProductSelection$$serializer();
        INSTANCE = new PurchaseButtonComponent$Method$WebProductSelection$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent.Method.WebProductSelection", new PurchaseButtonComponent$Method$WebProductSelection$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("auto_dismiss", 1);
        PluginGeneratedSerialDescriptor.j("open_method", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PurchaseButtonComponent$Method$WebProductSelection$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(z30.a);
        np3.H(UrlMethodDeserializer.INSTANCE);
        return 2;
    }

    public PurchaseButtonComponent$Method$WebProductSelection deserialize(Decoder p0) {
        p0.getClass();
        PurchaseButtonComponent$Method$WebProductSelection$$serializer.getDescriptor();
        p0.a(PurchaseButtonComponent$Method$WebProductSelection$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_3b;
        Decoder.a(..).u(PurchaseButtonComponent$Method$WebProductSelection$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_39;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).a0(PurchaseButtonComponent$Method$WebProductSelection$$serializer.getDescriptor(..), 1, UrlMethodDeserializer.INSTANCE, 0);
      L_2a:
        l61.f(UrlMethodDeserializer.INSTANCE);
        return 0;
      L_2e:
        Decoder.a(..).a0(PurchaseButtonComponent$Method$WebProductSelection$$serializer.getDescriptor(..), 0, z30.a, 0);
      L_39:
      L_3b:
        Decoder.a(..).b(PurchaseButtonComponent$Method$WebProductSelection$$serializer.getDescriptor(..));
        new PurchaseButtonComponent$Method$WebProductSelection(0, kp0.a0(..), kp0.a0(..), 0);
        return new PurchaseButtonComponent$Method$WebProductSelection(..);
    }

    public Object deserialize(Decoder p0) {
        PurchaseButtonComponent$Method$WebProductSelection$$serializer.deserialize(p0);
        return PurchaseButtonComponent$Method$WebProductSelection$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PurchaseButtonComponent$Method$WebProductSelection$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PurchaseButtonComponent$Method$WebProductSelection p1) {
        p0.getClass();
        p1.getClass();
        PurchaseButtonComponent$Method$WebProductSelection$$serializer.getDescriptor();
        p0.a(PurchaseButtonComponent$Method$WebProductSelection$$serializer.getDescriptor(..));
        PurchaseButtonComponent$Method$WebProductSelection.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PurchaseButtonComponent$Method$WebProductSelection$$serializer.getDescriptor(..));
        Encoder.a(..).b(PurchaseButtonComponent$Method$WebProductSelection$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PurchaseButtonComponent$Method$WebProductSelection$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent$Method$WebProductSelection$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class PurchaseButtonComponent$Method$WebProductSelection$Companion {
    private PurchaseButtonComponent$Method$WebProductSelection$Companion() {
        new Object();
        return;
    }

    public PurchaseButtonComponent$Method$WebProductSelection$Companion(DefaultConstructorMarker p0) {
        new PurchaseButtonComponent$Method$WebProductSelection$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PurchaseButtonComponent$Method$WebProductSelection$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonMethodDeserializer$1
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class PurchaseButtonMethodDeserializer$1 extends Lambda {
    public static final PurchaseButtonMethodDeserializer$1 INSTANCE;

    static <clinit>() {
        new PurchaseButtonMethodDeserializer$1();
        INSTANCE = new PurchaseButtonMethodDeserializer$1(..);
        return;
    }

    public PurchaseButtonMethodDeserializer$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PurchaseButtonMethodDeserializer$1.invoke();
        return PurchaseButtonMethodDeserializer$1.invoke(..);
    }

    public final KSerializer invoke() {
        PurchaseButtonComponent$Method$InAppCheckout.serializer();
        return PurchaseButtonComponent$Method$InAppCheckout.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonMethodDeserializer$2
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class PurchaseButtonMethodDeserializer$2 extends Lambda {
    public static final PurchaseButtonMethodDeserializer$2 INSTANCE;

    static <clinit>() {
        new PurchaseButtonMethodDeserializer$2();
        INSTANCE = new PurchaseButtonMethodDeserializer$2(..);
        return;
    }

    public PurchaseButtonMethodDeserializer$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PurchaseButtonMethodDeserializer$2.invoke();
        return PurchaseButtonMethodDeserializer$2.invoke(..);
    }

    public final KSerializer invoke() {
        PurchaseButtonComponent$Method$WebCheckout$Companion.serializer();
        return PurchaseButtonComponent$Method$WebCheckout$Companion.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonMethodDeserializer$3
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class PurchaseButtonMethodDeserializer$3 extends Lambda {
    public static final PurchaseButtonMethodDeserializer$3 INSTANCE;

    static <clinit>() {
        new PurchaseButtonMethodDeserializer$3();
        INSTANCE = new PurchaseButtonMethodDeserializer$3(..);
        return;
    }

    public PurchaseButtonMethodDeserializer$3() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PurchaseButtonMethodDeserializer$3.invoke();
        return PurchaseButtonMethodDeserializer$3.invoke(..);
    }

    public final KSerializer invoke() {
        PurchaseButtonComponent$Method$WebProductSelection$Companion.serializer();
        return PurchaseButtonComponent$Method$WebProductSelection$Companion.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonMethodDeserializer$4
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class PurchaseButtonMethodDeserializer$4 extends Lambda {
    public static final PurchaseButtonMethodDeserializer$4 INSTANCE;

    static <clinit>() {
        new PurchaseButtonMethodDeserializer$4();
        INSTANCE = new PurchaseButtonMethodDeserializer$4(..);
        return;
    }

    public PurchaseButtonMethodDeserializer$4() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PurchaseButtonMethodDeserializer$4.invoke();
        return PurchaseButtonMethodDeserializer$4.invoke(..);
    }

    public final KSerializer invoke() {
        PurchaseButtonComponent$Method$CustomWebCheckout$Companion.serializer();
        return PurchaseButtonComponent$Method$CustomWebCheckout$Companion.serializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.PurchaseButtonMethodDeserializer$5
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class PurchaseButtonMethodDeserializer$5 extends Lambda {
    public static final PurchaseButtonMethodDeserializer$5 INSTANCE;

    static <clinit>() {
        new PurchaseButtonMethodDeserializer$5();
        INSTANCE = new PurchaseButtonMethodDeserializer$5(..);
        return;
    }

    public PurchaseButtonMethodDeserializer$5() {
        new Lambda(1);
        return;
    }

    public final PurchaseButtonComponent$Method invoke(String p0) {
        p0.getClass();
        return PurchaseButtonComponent$Method$Unknown.INSTANCE;
    }

    public Object invoke(Object p0) {
        PurchaseButtonMethodDeserializer$5.invoke(p0);
        return PurchaseButtonMethodDeserializer$5.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.StackComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class StackComponent$$serializer {
    public static final StackComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new StackComponent$$serializer();
        INSTANCE = new StackComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("stack", new StackComponent$$serializer(..), 16);
        PluginGeneratedSerialDescriptor.j("components", 0);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("dimension", 1);
        PluginGeneratedSerialDescriptor.j("size", 1);
        PluginGeneratedSerialDescriptor.j("spacing", 1);
        PluginGeneratedSerialDescriptor.j("background_color", 1);
        PluginGeneratedSerialDescriptor.j("background", 1);
        PluginGeneratedSerialDescriptor.j("padding", 1);
        PluginGeneratedSerialDescriptor.j("margin", 1);
        PluginGeneratedSerialDescriptor.j("shape", 1);
        PluginGeneratedSerialDescriptor.j("border", 1);
        PluginGeneratedSerialDescriptor.j("shadow", 1);
        PluginGeneratedSerialDescriptor.j("badge", 1);
        PluginGeneratedSerialDescriptor.j("overflow", 1);
        PluginGeneratedSerialDescriptor.j("overrides", 1);
        PluginGeneratedSerialDescriptor.j("name", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private StackComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        StackComponent.access$get$childSerializers$cp();
        np3.H(z30.a);
        np3.H(lx1.a);
        np3.H(ColorScheme$$serializer.INSTANCE);
        np3.H(BackgroundDeserializer.INSTANCE);
        np3.H(ShapeDeserializer.INSTANCE);
        np3.H(Border$$serializer.INSTANCE);
        np3.H(Shadow$$serializer.INSTANCE);
        np3.H(Badge$$serializer.INSTANCE);
        np3.H(StackOverflowDeserializer.INSTANCE);
        np3.H(bw5.a);
        return 16;
    }

    public StackComponent deserialize(Decoder p0) {
        p0.getClass();
        StackComponent$$serializer.getDescriptor();
        p0.a(StackComponent$$serializer.getDescriptor(..));
        StackComponent.access$get$childSerializers$cp();
      L_2d:
        if (if-eqz(1)) goto L_1a3;
        Decoder.a(..).u(StackComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(StackComponent$$serializer.getDescriptor(..), 15, bw5.a, 0);
      L_4c:
        Decoder.a(..).c0(StackComponent$$serializer.getDescriptor(..), 14, 0, 0);
        Decoder.a(..).a0(StackComponent$$serializer.getDescriptor(..), 13, StackOverflowDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(StackComponent$$serializer.getDescriptor(..), 12, Badge$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(StackComponent$$serializer.getDescriptor(..), 11, Shadow$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(StackComponent$$serializer.getDescriptor(..), 10, Border$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(StackComponent$$serializer.getDescriptor(..), 9, ShapeDeserializer.INSTANCE, 0);
        Decoder.a(..).c0(StackComponent$$serializer.getDescriptor(..), 8, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(StackComponent$$serializer.getDescriptor(..), 7, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(StackComponent$$serializer.getDescriptor(..), 6, BackgroundDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(StackComponent$$serializer.getDescriptor(..), 5, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(StackComponent$$serializer.getDescriptor(..), 4, lx1.a, 5);
      L_115:
        Decoder.a(..).c0(StackComponent$$serializer.getDescriptor(..), 3, Size$$serializer.INSTANCE, kp0.a0(..));
      L_12e:
        Decoder.a(..).c0(StackComponent$$serializer.getDescriptor(..), 2, kp0.a0(..), 0);
      L_149:
        Decoder.a(..).a0(StackComponent$$serializer.getDescriptor(..), 1, z30.a, 0);
        Decoder.a(..).c0(StackComponent$$serializer.getDescriptor(..), 0, kp0.a0(..), 0);
      L_189:
      L_1a3:
        Decoder.a(..).b(StackComponent$$serializer.getDescriptor(..));
        new StackComponent(0, kp0.a0(..), kp0.a0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..));
        return new StackComponent(..);
    }

    public Object deserialize(Decoder p0) {
        StackComponent$$serializer.deserialize(p0);
        return StackComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return StackComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, StackComponent p1) {
        p0.getClass();
        p1.getClass();
        StackComponent$$serializer.getDescriptor();
        p0.a(StackComponent$$serializer.getDescriptor(..));
        StackComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), StackComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(StackComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        StackComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.StackComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class StackComponent$Companion {
    private StackComponent$Companion() {
        new Object();
        return;
    }

    public StackComponent$Companion(DefaultConstructorMarker p0) {
        new StackComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return StackComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.StackComponent$Overflow
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class StackComponent$Overflow extends Enum {
    private static final StackComponent$Overflow[] $VALUES;
    public static final StackComponent$Overflow$Companion Companion;
    public static final StackComponent$Overflow NONE;
    public static final StackComponent$Overflow SCROLL;

    private static final StackComponent$Overflow[] $values() {
        return v0;
    }

    static <clinit>() {
        new StackComponent$Overflow("NONE", 0);
        NONE = new StackComponent$Overflow(..);
        new StackComponent$Overflow("SCROLL", 1);
        SCROLL = new StackComponent$Overflow(..);
        StackComponent$Overflow.$values();
        $VALUES = StackComponent$Overflow.$values(..);
        new StackComponent$Overflow$Companion(0);
        Companion = new StackComponent$Overflow$Companion(..);
        return;
    }

    private StackComponent$Overflow(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static StackComponent$Overflow valueOf(String p0) {
        Enum.valueOf(StackComponent$Overflow.class, p0);
        return Enum.valueOf(..);
    }

    public static StackComponent$Overflow[] values() {
        StackComponent$Overflow.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.StackComponent$Overflow$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class StackComponent$Overflow$Companion {
    private StackComponent$Overflow$Companion() {
        new Object();
        return;
    }

    public StackComponent$Overflow$Companion(DefaultConstructorMarker p0) {
        new StackComponent$Overflow$Companion();
        return;
    }

    public final KSerializer serializer() {
        return StackOverflowDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.StickyFooterComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class StickyFooterComponent$$serializer {
    public static final StickyFooterComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new StickyFooterComponent$$serializer();
        INSTANCE = new StickyFooterComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("sticky_footer", new StickyFooterComponent$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("stack", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private StickyFooterComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public StickyFooterComponent deserialize(Decoder p0) {
        p0.getClass();
        StickyFooterComponent$$serializer.getDescriptor();
        p0.a(StickyFooterComponent$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(StickyFooterComponent$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).c0(StickyFooterComponent$$serializer.getDescriptor(..), 0, StackComponent$$serializer.INSTANCE, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(StickyFooterComponent$$serializer.getDescriptor(..));
        new StickyFooterComponent(1, kp0.c0(..), 0);
        return new StickyFooterComponent(..);
    }

    public Object deserialize(Decoder p0) {
        StickyFooterComponent$$serializer.deserialize(p0);
        return StickyFooterComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return StickyFooterComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, StickyFooterComponent p1) {
        p0.getClass();
        p1.getClass();
        StickyFooterComponent$$serializer.getDescriptor();
        p0.a(StickyFooterComponent$$serializer.getDescriptor(..));
        StickyFooterComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), StickyFooterComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(StickyFooterComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        StickyFooterComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.StickyFooterComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class StickyFooterComponent$Companion {
    private StickyFooterComponent$Companion() {
        new Object();
        return;
    }

    public StickyFooterComponent$Companion(DefaultConstructorMarker p0) {
        new StickyFooterComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return StickyFooterComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabControlButtonComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabControlButtonComponent$$serializer {
    public static final TabControlButtonComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new TabControlButtonComponent$$serializer();
        INSTANCE = new TabControlButtonComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("tab_control_button", new TabControlButtonComponent$$serializer(..), 4);
        PluginGeneratedSerialDescriptor.j("tab_index", 0);
        PluginGeneratedSerialDescriptor.j("tab_id", 0);
        PluginGeneratedSerialDescriptor.j("stack", 0);
        PluginGeneratedSerialDescriptor.j("name", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private TabControlButtonComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(bw5.a);
        return 4;
    }

    public TabControlButtonComponent deserialize(Decoder p0) {
        p0.getClass();
        TabControlButtonComponent$$serializer.getDescriptor();
        p0.a(TabControlButtonComponent$$serializer.getDescriptor(..));
      L_14:
        if (if-eqz(1)) goto L_53;
        Decoder.a(..).u(TabControlButtonComponent$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_51;
        if (if-eqz(kp0.u(..))) goto L_4a;
        if (if-eq(kp0.u(..), 1)) goto L_43;
        if (if-eq(kp0.u(..), 2)) goto L_37;
        if (if-ne(kp0.u(..), 3)) goto L_33;
        Decoder.a(..).a0(TabControlButtonComponent$$serializer.getDescriptor(..), 3, bw5.a, 0);
      L_33:
        l61.f(kp0.a0(..));
        return 0;
      L_37:
        Decoder.a(..).c0(TabControlButtonComponent$$serializer.getDescriptor(..), 3, StackComponent$$serializer.INSTANCE, 0);
      L_43:
        Decoder.a(..).r(TabControlButtonComponent$$serializer.getDescriptor(..), 1);
      L_4a:
        Decoder.a(..).n(TabControlButtonComponent$$serializer.getDescriptor(..), 0);
      L_51:
      L_53:
        Decoder.a(..).b(TabControlButtonComponent$$serializer.getDescriptor(..));
        new TabControlButtonComponent(0, kp0.n(..), kp0.r(..), kp0.c0(..), kp0.a0(..), 0);
        return new TabControlButtonComponent(..);
    }

    public Object deserialize(Decoder p0) {
        TabControlButtonComponent$$serializer.deserialize(p0);
        return TabControlButtonComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return TabControlButtonComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, TabControlButtonComponent p1) {
        p0.getClass();
        p1.getClass();
        TabControlButtonComponent$$serializer.getDescriptor();
        p0.a(TabControlButtonComponent$$serializer.getDescriptor(..));
        TabControlButtonComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), TabControlButtonComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(TabControlButtonComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        TabControlButtonComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabControlButtonComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabControlButtonComponent$Companion {
    private TabControlButtonComponent$Companion() {
        new Object();
        return;
    }

    public TabControlButtonComponent$Companion(DefaultConstructorMarker p0) {
        new TabControlButtonComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return TabControlButtonComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabControlComponent$1
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class TabControlComponent$1 extends Lambda {
    public static final TabControlComponent$1 INSTANCE;

    static <clinit>() {
        new TabControlComponent$1();
        INSTANCE = new TabControlComponent$1(..);
        return;
    }

    public TabControlComponent$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        TabControlComponent$1.invoke();
        return TabControlComponent$1.invoke(..);
    }

    public final KSerializer invoke() {
        new wm1("tab_control", TabControlComponent.INSTANCE, 0);
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabControlToggleComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabControlToggleComponent$$serializer {
    public static final TabControlToggleComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new TabControlToggleComponent$$serializer();
        INSTANCE = new TabControlToggleComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("tab_control_toggle", new TabControlToggleComponent$$serializer(..), 6);
        PluginGeneratedSerialDescriptor.j("default_value", 0);
        PluginGeneratedSerialDescriptor.j("name", 1);
        PluginGeneratedSerialDescriptor.j("thumb_color_on", 0);
        PluginGeneratedSerialDescriptor.j("thumb_color_off", 0);
        PluginGeneratedSerialDescriptor.j("track_color_on", 0);
        PluginGeneratedSerialDescriptor.j("track_color_off", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private TabControlToggleComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(bw5.a);
        return 6;
    }

    public TabControlToggleComponent deserialize(Decoder p0) {
        p0.getClass();
        TabControlToggleComponent$$serializer.getDescriptor();
        p0.a(TabControlToggleComponent$$serializer.getDescriptor(..));
      L_16:
        if (if-eqz(1)) goto L_6c;
        Decoder.a(..).u(TabControlToggleComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).c0(TabControlToggleComponent$$serializer.getDescriptor(..), 5, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(TabControlToggleComponent$$serializer.getDescriptor(..), 4, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(TabControlToggleComponent$$serializer.getDescriptor(..), 3, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(TabControlToggleComponent$$serializer.getDescriptor(..), 2, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(TabControlToggleComponent$$serializer.getDescriptor(..), 1, bw5.a, 0);
        Decoder.a(..).W(TabControlToggleComponent$$serializer.getDescriptor(..), 0);
      L_6c:
        Decoder.a(..).b(TabControlToggleComponent$$serializer.getDescriptor(..));
        new TabControlToggleComponent(0, kp0.W(..), kp0.a0(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), 0);
        return new TabControlToggleComponent(..);
    }

    public Object deserialize(Decoder p0) {
        TabControlToggleComponent$$serializer.deserialize(p0);
        return TabControlToggleComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return TabControlToggleComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, TabControlToggleComponent p1) {
        p0.getClass();
        p1.getClass();
        TabControlToggleComponent$$serializer.getDescriptor();
        p0.a(TabControlToggleComponent$$serializer.getDescriptor(..));
        TabControlToggleComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), TabControlToggleComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(TabControlToggleComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        TabControlToggleComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabControlToggleComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabControlToggleComponent$Companion {
    private TabControlToggleComponent$Companion() {
        new Object();
        return;
    }

    public TabControlToggleComponent$Companion(DefaultConstructorMarker p0) {
        new TabControlToggleComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return TabControlToggleComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabsComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabsComponent$$serializer {
    public static final TabsComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new TabsComponent$$serializer();
        INSTANCE = new TabsComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("tabs", new TabsComponent$$serializer(..), 15);
        PluginGeneratedSerialDescriptor.j("name", 1);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("size", 1);
        PluginGeneratedSerialDescriptor.j("padding", 1);
        PluginGeneratedSerialDescriptor.j("margin", 1);
        PluginGeneratedSerialDescriptor.j("background_color", 1);
        PluginGeneratedSerialDescriptor.j("background", 1);
        PluginGeneratedSerialDescriptor.j("shape", 1);
        PluginGeneratedSerialDescriptor.j("border", 1);
        PluginGeneratedSerialDescriptor.j("shadow", 1);
        PluginGeneratedSerialDescriptor.j("control", 0);
        PluginGeneratedSerialDescriptor.j("tabs", 0);
        PluginGeneratedSerialDescriptor.j("default_tab_id", 1);
        PluginGeneratedSerialDescriptor.j("overrides", 1);
        PluginGeneratedSerialDescriptor.j("state_updates", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private TabsComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        TabsComponent.access$get$childSerializers$cp();
        np3.H(bw5.a);
        np3.H(z30.a);
        np3.H(ColorScheme$$serializer.INSTANCE);
        np3.H(BackgroundDeserializer.INSTANCE);
        np3.H(ShapeDeserializer.INSTANCE);
        np3.H(Border$$serializer.INSTANCE);
        np3.H(Shadow$$serializer.INSTANCE);
        np3.H(bw5.a);
        np3.H(TabsComponent.access$get$childSerializers$cp(..));
        return 15;
    }

    public TabsComponent deserialize(Decoder p0) {
        p0.getClass();
        TabsComponent$$serializer.getDescriptor();
        p0.a(TabsComponent$$serializer.getDescriptor(..));
        TabsComponent.access$get$childSerializers$cp();
      L_29:
        if (if-eqz(1)) goto L_181;
        Decoder.a(..).u(TabsComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(TabsComponent$$serializer.getDescriptor(..), 14, v22, 0);
      L_4a:
      L_4c:
        Decoder.a(..).c0(TabsComponent$$serializer.getDescriptor(..), 13, 0, 0);
        Decoder.a(..).a0(TabsComponent$$serializer.getDescriptor(..), 12, bw5.a, 0);
        Decoder.a(..).c0(TabsComponent$$serializer.getDescriptor(..), 11, 12, 0);
        Decoder.a(..).c0(TabsComponent$$serializer.getDescriptor(..), 10, 12, 0);
        Decoder.a(..).a0(TabsComponent$$serializer.getDescriptor(..), 9, Shadow$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(TabsComponent$$serializer.getDescriptor(..), 8, Border$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(TabsComponent$$serializer.getDescriptor(..), 7, ShapeDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(TabsComponent$$serializer.getDescriptor(..), 6, BackgroundDeserializer.INSTANCE, 0);
        Decoder.a(..).a0(TabsComponent$$serializer.getDescriptor(..), 5, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(TabsComponent$$serializer.getDescriptor(..), 4, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(TabsComponent$$serializer.getDescriptor(..), 3, Padding$$serializer.INSTANCE, 4);
      L_118:
        Decoder.a(..).c0(TabsComponent$$serializer.getDescriptor(..), 2, Size$$serializer.INSTANCE, kp0.c0(..));
      L_131:
        Decoder.a(..).a0(TabsComponent$$serializer.getDescriptor(..), 1, z30.a, 0);
        Decoder.a(..).a0(TabsComponent$$serializer.getDescriptor(..), 0, bw5.a, 0);
      L_16a:
      L_181:
        Decoder.a(..).b(TabsComponent$$serializer.getDescriptor(..));
        new TabsComponent(0, kp0.c0(..), kp0.a0(..), kp0.c0(..), kp0.a0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.c0(..));
        return new TabsComponent(..);
    }

    public Object deserialize(Decoder p0) {
        TabsComponent$$serializer.deserialize(p0);
        return TabsComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return TabsComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, TabsComponent p1) {
        p0.getClass();
        p1.getClass();
        TabsComponent$$serializer.getDescriptor();
        p0.a(TabsComponent$$serializer.getDescriptor(..));
        TabsComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), TabsComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(TabsComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        TabsComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabsComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabsComponent$Companion {
    private TabsComponent$Companion() {
        new Object();
        return;
    }

    public TabsComponent$Companion(DefaultConstructorMarker p0) {
        new TabsComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return TabsComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabsComponent$Tab
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabsComponent$Tab {
    public static final TabsComponent$Tab$Companion Companion;
    private final String id;
    private final String name;
    private final StackComponent stack;

    static <clinit>() {
        new TabsComponent$Tab$Companion(0);
        Companion = new TabsComponent$Tab$Companion(..);
        return;
    }

    public TabsComponent$Tab(int p0, String p1, String p2, StackComponent p3, ih5 p4) {
        if (if-ne(5, p4)) goto L_17;
        new Object();
        id = p1;
        if (if-nez(p0)) goto L_12;
        name = 0;
      L_12:
        name = p2;
      L_14:
        stack = p3;
        return;
      L_17:
        TabsComponent$Tab$$serializer.getDescriptor();
        de4.H(p0, 5, TabsComponent$Tab$$serializer.getDescriptor(..));
        throw 0;
    }

    public TabsComponent$Tab(String p0, String p1, StackComponent p2) {
        p0.getClass();
        p2.getClass();
        new Object();
        id = p0;
        name = p1;
        stack = p2;
        return;
    }

    public TabsComponent$Tab(String p0, String p1, StackComponent p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        new TabsComponent$Tab(p0, 0, p2);
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(TabsComponent$Tab p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, id);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_d;
      L_d:
        if (if-eqz(name)) goto L_19;
      L_11:
        p1.A(p2, 1, bw5.a, name);
      L_19:
        p1.V(p2, 2, StackComponent$$serializer.INSTANCE, stack);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(id, id);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(stack, stack);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final String getId() {
        return id;
    }

    public final String getName() {
        return name;
    }

    public final StackComponent getStack() {
        return stack;
    }

    public int hashCode() {
        id.hashCode();
        if (if-nez(name)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        stack.hashCode();
        return StackComponent.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Tab(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", name=");
        new StringBuilder(..).append(name);
        new StringBuilder(..).append(", stack=");
        new StringBuilder(..).append(stack);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabsComponent$Tab$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabsComponent$Tab$$serializer {
    public static final TabsComponent$Tab$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new TabsComponent$Tab$$serializer();
        INSTANCE = new TabsComponent$Tab$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.TabsComponent.Tab", new TabsComponent$Tab$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("id", 0);
        PluginGeneratedSerialDescriptor.j("name", 1);
        PluginGeneratedSerialDescriptor.j("stack", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private TabsComponent$Tab$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(bw5.a);
        return 3;
    }

    public TabsComponent$Tab deserialize(Decoder p0) {
        p0.getClass();
        TabsComponent$Tab$$serializer.getDescriptor();
        p0.a(TabsComponent$Tab$$serializer.getDescriptor(..));
      L_13:
        if (if-eqz(1)) goto L_48;
        Decoder.a(..).u(TabsComponent$Tab$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_46;
        if (if-eqz(kp0.u(..))) goto L_3f;
        if (if-eq(kp0.u(..), 1)) goto L_33;
        if (if-ne(kp0.u(..), 2)) goto L_2f;
        Decoder.a(..).c0(TabsComponent$Tab$$serializer.getDescriptor(..), 2, StackComponent$$serializer.INSTANCE, 0);
      L_2f:
        l61.f(kp0.c0(..));
        return 0;
      L_33:
        Decoder.a(..).a0(TabsComponent$Tab$$serializer.getDescriptor(..), 1, bw5.a, 0);
      L_3f:
        Decoder.a(..).r(TabsComponent$Tab$$serializer.getDescriptor(..), 0);
      L_46:
      L_48:
        Decoder.a(..).b(TabsComponent$Tab$$serializer.getDescriptor(..));
        new TabsComponent$Tab(0, kp0.r(..), kp0.a0(..), kp0.c0(..), 0);
        return new TabsComponent$Tab(..);
    }

    public Object deserialize(Decoder p0) {
        TabsComponent$Tab$$serializer.deserialize(p0);
        return TabsComponent$Tab$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return TabsComponent$Tab$$serializer.descriptor;
    }

    public void serialize(Encoder p0, TabsComponent$Tab p1) {
        p0.getClass();
        p1.getClass();
        TabsComponent$Tab$$serializer.getDescriptor();
        p0.a(TabsComponent$Tab$$serializer.getDescriptor(..));
        TabsComponent$Tab.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), TabsComponent$Tab$$serializer.getDescriptor(..));
        Encoder.a(..).b(TabsComponent$Tab$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        TabsComponent$Tab$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabsComponent$Tab$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabsComponent$Tab$Companion {
    private TabsComponent$Tab$Companion() {
        new Object();
        return;
    }

    public TabsComponent$Tab$Companion(DefaultConstructorMarker p0) {
        new TabsComponent$Tab$Companion();
        return;
    }

    public final KSerializer serializer() {
        return TabsComponent$Tab$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabsComponent$TabControl
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public abstract class TabsComponent$TabControl {
    public static final TabsComponent$TabControl$Companion Companion;

    static <clinit>() {
        Companion = TabsComponent$TabControl$Companion.$$INSTANCE;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabsComponent$TabControl$Buttons
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabsComponent$TabControl$Buttons {
    public static final TabsComponent$TabControl$Buttons$Companion Companion;
    private final StackComponent stack;

    static <clinit>() {
        new TabsComponent$TabControl$Buttons$Companion(0);
        Companion = new TabsComponent$TabControl$Buttons$Companion(..);
        return;
    }

    public TabsComponent$TabControl$Buttons(int p0, StackComponent p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        stack = p1;
        return;
      L_b:
        TabsComponent$TabControl$Buttons$$serializer.getDescriptor();
        de4.H(p0, 1, TabsComponent$TabControl$Buttons$$serializer.getDescriptor(..));
        throw 0;
    }

    public TabsComponent$TabControl$Buttons(StackComponent p0) {
        p0.getClass();
        new Object();
        stack = p0;
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(TabsComponent$TabControl$Buttons p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, StackComponent$$serializer.INSTANCE, stack);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(stack, stack);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final StackComponent getStack() {
        return stack;
    }

    public int hashCode() {
        stack.hashCode();
        return StackComponent.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Buttons(stack=");
        new StringBuilder(..).append(stack);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabsComponent$TabControl$Buttons$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabsComponent$TabControl$Buttons$$serializer {
    public static final TabsComponent$TabControl$Buttons$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new TabsComponent$TabControl$Buttons$$serializer();
        INSTANCE = new TabsComponent$TabControl$Buttons$$serializer(..);
        new PluginGeneratedSerialDescriptor("buttons", new TabsComponent$TabControl$Buttons$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("stack", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private TabsComponent$TabControl$Buttons$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public TabsComponent$TabControl$Buttons deserialize(Decoder p0) {
        p0.getClass();
        TabsComponent$TabControl$Buttons$$serializer.getDescriptor();
        p0.a(TabsComponent$TabControl$Buttons$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(TabsComponent$TabControl$Buttons$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).c0(TabsComponent$TabControl$Buttons$$serializer.getDescriptor(..), 0, StackComponent$$serializer.INSTANCE, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(TabsComponent$TabControl$Buttons$$serializer.getDescriptor(..));
        new TabsComponent$TabControl$Buttons(1, kp0.c0(..), 0);
        return new TabsComponent$TabControl$Buttons(..);
    }

    public Object deserialize(Decoder p0) {
        TabsComponent$TabControl$Buttons$$serializer.deserialize(p0);
        return TabsComponent$TabControl$Buttons$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return TabsComponent$TabControl$Buttons$$serializer.descriptor;
    }

    public void serialize(Encoder p0, TabsComponent$TabControl$Buttons p1) {
        p0.getClass();
        p1.getClass();
        TabsComponent$TabControl$Buttons$$serializer.getDescriptor();
        p0.a(TabsComponent$TabControl$Buttons$$serializer.getDescriptor(..));
        TabsComponent$TabControl$Buttons.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), TabsComponent$TabControl$Buttons$$serializer.getDescriptor(..));
        Encoder.a(..).b(TabsComponent$TabControl$Buttons$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        TabsComponent$TabControl$Buttons$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabsComponent$TabControl$Buttons$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabsComponent$TabControl$Buttons$Companion {
    private TabsComponent$TabControl$Buttons$Companion() {
        new Object();
        return;
    }

    public TabsComponent$TabControl$Buttons$Companion(DefaultConstructorMarker p0) {
        new TabsComponent$TabControl$Buttons$Companion();
        return;
    }

    public final KSerializer serializer() {
        return TabsComponent$TabControl$Buttons$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabsComponent$TabControl$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabsComponent$TabControl$Companion {
    static final TabsComponent$TabControl$Companion $$INSTANCE;

    static <clinit>() {
        new TabsComponent$TabControl$Companion();
        $$INSTANCE = new TabsComponent$TabControl$Companion(..);
        return;
    }

    private TabsComponent$TabControl$Companion() {
        new Object();
        return;
    }

    public final KSerializer serializer() {
        f35.a.getOrCreateKotlinClass(TabsComponent$TabControl.class);
        f35.a.getOrCreateKotlinClass(TabsComponent$TabControl$Buttons.class);
        f35.a.getOrCreateKotlinClass(TabsComponent$TabControl$Toggle.class);
        new ke5("com.revenuecat.purchases.paywalls.components.TabsComponent.TabControl", g35.getOrCreateKotlinClass(..), 2, 2, 0);
        return new ke5(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabsComponent$TabControl$Toggle
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabsComponent$TabControl$Toggle {
    public static final TabsComponent$TabControl$Toggle$Companion Companion;
    private final StackComponent stack;

    static <clinit>() {
        new TabsComponent$TabControl$Toggle$Companion(0);
        Companion = new TabsComponent$TabControl$Toggle$Companion(..);
        return;
    }

    public TabsComponent$TabControl$Toggle(int p0, StackComponent p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        stack = p1;
        return;
      L_b:
        TabsComponent$TabControl$Toggle$$serializer.getDescriptor();
        de4.H(p0, 1, TabsComponent$TabControl$Toggle$$serializer.getDescriptor(..));
        throw 0;
    }

    public TabsComponent$TabControl$Toggle(StackComponent p0) {
        p0.getClass();
        new Object();
        stack = p0;
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(TabsComponent$TabControl$Toggle p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, StackComponent$$serializer.INSTANCE, stack);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(stack, stack);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final StackComponent getStack() {
        return stack;
    }

    public int hashCode() {
        stack.hashCode();
        return StackComponent.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Toggle(stack=");
        new StringBuilder(..).append(stack);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabsComponent$TabControl$Toggle$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabsComponent$TabControl$Toggle$$serializer {
    public static final TabsComponent$TabControl$Toggle$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new TabsComponent$TabControl$Toggle$$serializer();
        INSTANCE = new TabsComponent$TabControl$Toggle$$serializer(..);
        new PluginGeneratedSerialDescriptor("toggle", new TabsComponent$TabControl$Toggle$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("stack", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private TabsComponent$TabControl$Toggle$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public TabsComponent$TabControl$Toggle deserialize(Decoder p0) {
        p0.getClass();
        TabsComponent$TabControl$Toggle$$serializer.getDescriptor();
        p0.a(TabsComponent$TabControl$Toggle$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(TabsComponent$TabControl$Toggle$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).c0(TabsComponent$TabControl$Toggle$$serializer.getDescriptor(..), 0, StackComponent$$serializer.INSTANCE, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(TabsComponent$TabControl$Toggle$$serializer.getDescriptor(..));
        new TabsComponent$TabControl$Toggle(1, kp0.c0(..), 0);
        return new TabsComponent$TabControl$Toggle(..);
    }

    public Object deserialize(Decoder p0) {
        TabsComponent$TabControl$Toggle$$serializer.deserialize(p0);
        return TabsComponent$TabControl$Toggle$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return TabsComponent$TabControl$Toggle$$serializer.descriptor;
    }

    public void serialize(Encoder p0, TabsComponent$TabControl$Toggle p1) {
        p0.getClass();
        p1.getClass();
        TabsComponent$TabControl$Toggle$$serializer.getDescriptor();
        p0.a(TabsComponent$TabControl$Toggle$$serializer.getDescriptor(..));
        TabsComponent$TabControl$Toggle.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), TabsComponent$TabControl$Toggle$$serializer.getDescriptor(..));
        Encoder.a(..).b(TabsComponent$TabControl$Toggle$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        TabsComponent$TabControl$Toggle$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TabsComponent$TabControl$Toggle$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TabsComponent$TabControl$Toggle$Companion {
    private TabsComponent$TabControl$Toggle$Companion() {
        new Object();
        return;
    }

    public TabsComponent$TabControl$Toggle$Companion(DefaultConstructorMarker p0) {
        new TabsComponent$TabControl$Toggle$Companion();
        return;
    }

    public final KSerializer serializer() {
        return TabsComponent$TabControl$Toggle$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TextComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TextComponent$$serializer {
    public static final TextComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new TextComponent$$serializer();
        INSTANCE = new TextComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("text", new TextComponent$$serializer(..), 14);
        PluginGeneratedSerialDescriptor.j("text_lid", 0);
        PluginGeneratedSerialDescriptor.j("color", 0);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("background_color", 1);
        PluginGeneratedSerialDescriptor.j("font_name", 1);
        PluginGeneratedSerialDescriptor.j("font_weight", 1);
        PluginGeneratedSerialDescriptor.j("font_weight_int", 1);
        PluginGeneratedSerialDescriptor.j("font_size", 1);
        PluginGeneratedSerialDescriptor.j("horizontal_alignment", 1);
        PluginGeneratedSerialDescriptor.j("size", 1);
        PluginGeneratedSerialDescriptor.j("padding", 1);
        PluginGeneratedSerialDescriptor.j("margin", 1);
        PluginGeneratedSerialDescriptor.j("overrides", 1);
        PluginGeneratedSerialDescriptor.j("name", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private TextComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        TextComponent.access$get$childSerializers$cp();
        np3.H(z30.a);
        np3.H(ColorScheme$$serializer.INSTANCE);
        np3.H(FontAlias$$serializer.INSTANCE);
        np3.H(cq2.a);
        np3.H(bw5.a);
        return 14;
    }

    public TextComponent deserialize(Decoder p0) {
        p0.getClass();
        TextComponent$$serializer.getDescriptor();
        p0.a(TextComponent$$serializer.getDescriptor(..));
        TextComponent.access$get$childSerializers$cp();
      L_27:
        if (if-eqz(1)) goto L_17c;
        Decoder.a(..).u(TextComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(TextComponent$$serializer.getDescriptor(..), 13, bw5.a, 0);
      L_44:
        Decoder.a(..).c0(TextComponent$$serializer.getDescriptor(..), 12, 0, 0);
        Decoder.a(..).c0(TextComponent$$serializer.getDescriptor(..), 11, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(TextComponent$$serializer.getDescriptor(..), 10, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(TextComponent$$serializer.getDescriptor(..), 9, Size$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(TextComponent$$serializer.getDescriptor(..), 8, HorizontalAlignmentDeserializer.INSTANCE, 0);
        Integer.valueOf(0);
        Decoder.a(..).c0(TextComponent$$serializer.getDescriptor(..), 7, FontSizeSerializer.INSTANCE, Integer.valueOf(..));
        kp0.c0(..).intValue();
      L_bb:
      L_bd:
        Decoder.a(..).a0(TextComponent$$serializer.getDescriptor(..), 6, cq2.a, 0);
      L_d3:
        Decoder.a(..).c0(TextComponent$$serializer.getDescriptor(..), 5, FontWeightDeserializer.INSTANCE, 0);
        if (if-eqz(8)) goto L_f8;
        FontAlias.box-impl(8);
      L_f8:
      L_fa:
        Decoder.a(..).a0(TextComponent$$serializer.getDescriptor(..), 4, FontAlias$$serializer.INSTANCE, 0);
        if (if-eqz(kp0.a0(..))) goto L_109;
        kp0.a0(..).unbox-impl();
      L_109:
      L_10b:
        Decoder.a(..).a0(TextComponent$$serializer.getDescriptor(..), 3, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(TextComponent$$serializer.getDescriptor(..), 2, z30.a, 0);
        Decoder.a(..).c0(TextComponent$$serializer.getDescriptor(..), 1, ColorScheme$$serializer.INSTANCE, 0);
        if (if-eqz(1)) goto L_158;
        LocalizationKey.box-impl(1);
      L_156:
      L_158:
      L_15b:
        Decoder.a(..).c0(TextComponent$$serializer.getDescriptor(..), 0, LocalizationKey$$serializer.INSTANCE, 0);
        if (if-eqz(kp0.c0(..))) goto L_168;
        kp0.c0(..).unbox-impl();
      L_168:
      L_16a:
      L_17c:
        Decoder.a(..).b(TextComponent$$serializer.getDescriptor(..));
        new TextComponent(0, 0, kp0.c0(..), kp0.a0(..), kp0.a0(..), 0, kp0.c0(..), kp0.a0(..), Number.intValue(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), 0, kp0.a0(..));
        return new TextComponent(..);
    }

    public Object deserialize(Decoder p0) {
        TextComponent$$serializer.deserialize(p0);
        return TextComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return TextComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, TextComponent p1) {
        p0.getClass();
        p1.getClass();
        TextComponent$$serializer.getDescriptor();
        p0.a(TextComponent$$serializer.getDescriptor(..));
        TextComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), TextComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(TextComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        TextComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TextComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TextComponent$Companion {
    private TextComponent$Companion() {
        new Object();
        return;
    }

    public TextComponent$Companion(DefaultConstructorMarker p0) {
        new TextComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return TextComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TimelineComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TimelineComponent$$serializer {
    public static final TimelineComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new TimelineComponent$$serializer();
        INSTANCE = new TimelineComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("timeline", new TimelineComponent$$serializer(..), 10);
        PluginGeneratedSerialDescriptor.j("item_spacing", 0);
        PluginGeneratedSerialDescriptor.j("text_spacing", 0);
        PluginGeneratedSerialDescriptor.j("column_gutter", 0);
        PluginGeneratedSerialDescriptor.j("icon_alignment", 0);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("size", 1);
        PluginGeneratedSerialDescriptor.j("padding", 1);
        PluginGeneratedSerialDescriptor.j("margin", 1);
        PluginGeneratedSerialDescriptor.j("items", 1);
        PluginGeneratedSerialDescriptor.j("overrides", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private TimelineComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        TimelineComponent.access$get$childSerializers$cp();
        np3.H(z30.a);
        return 10;
    }

    public TimelineComponent deserialize(Decoder p0) {
        p0.getClass();
        TimelineComponent$$serializer.getDescriptor();
        p0.a(TimelineComponent$$serializer.getDescriptor(..));
        TimelineComponent.access$get$childSerializers$cp();
      L_1f:
        if (if-eqz(1)) goto L_c5;
        Decoder.a(..).u(TimelineComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).c0(TimelineComponent$$serializer.getDescriptor(..), 9, v17, 0);
      L_3f:
        Decoder.a(..).c0(TimelineComponent$$serializer.getDescriptor(..), 8, 9, 0);
        Decoder.a(..).c0(TimelineComponent$$serializer.getDescriptor(..), 7, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(TimelineComponent$$serializer.getDescriptor(..), 6, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(TimelineComponent$$serializer.getDescriptor(..), 5, Size$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(TimelineComponent$$serializer.getDescriptor(..), 4, z30.a, 0);
        Decoder.a(..).c0(TimelineComponent$$serializer.getDescriptor(..), 3, TimelineIconAlignmentDeserializer.INSTANCE, 0);
        Decoder.a(..).n(TimelineComponent$$serializer.getDescriptor(..), 2);
        Decoder.a(..).n(TimelineComponent$$serializer.getDescriptor(..), 1);
        Decoder.a(..).n(TimelineComponent$$serializer.getDescriptor(..), 0);
      L_c5:
        Decoder.a(..).b(TimelineComponent$$serializer.getDescriptor(..));
        new TimelineComponent(0, kp0.n(..), kp0.n(..), kp0.n(..), kp0.c0(..), kp0.a0(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), 0);
        return new TimelineComponent(..);
    }

    public Object deserialize(Decoder p0) {
        TimelineComponent$$serializer.deserialize(p0);
        return TimelineComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return TimelineComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, TimelineComponent p1) {
        p0.getClass();
        p1.getClass();
        TimelineComponent$$serializer.getDescriptor();
        p0.a(TimelineComponent$$serializer.getDescriptor(..));
        TimelineComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), TimelineComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(TimelineComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        TimelineComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TimelineComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TimelineComponent$Companion {
    private TimelineComponent$Companion() {
        new Object();
        return;
    }

    public TimelineComponent$Companion(DefaultConstructorMarker p0) {
        new TimelineComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return TimelineComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TimelineComponent$Connector
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TimelineComponent$Connector {
    public static final TimelineComponent$Connector$Companion Companion;
    private final ColorScheme color;
    private final Padding margin;
    private final int width;

    static <clinit>() {
        new TimelineComponent$Connector$Companion(0);
        Companion = new TimelineComponent$Connector$Companion(..);
        return;
    }

    public TimelineComponent$Connector(int p0, int p1, Padding p2, ColorScheme p3, ih5 p4) {
        if (if-ne(7, p4)) goto L_f;
        new Object();
        width = p1;
        margin = p2;
        color = p3;
        return;
      L_f:
        TimelineComponent$Connector$$serializer.getDescriptor();
        de4.H(p0, 7, TimelineComponent$Connector$$serializer.getDescriptor(..));
        throw 0;
    }

    public TimelineComponent$Connector(int p0, Padding p1, ColorScheme p2) {
        p1.getClass();
        p2.getClass();
        new Object();
        width = p0;
        margin = p1;
        color = p2;
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(TimelineComponent$Connector p0, lp0 p1, SerialDescriptor p2) {
        p1.N(0, width, p2);
        p1.V(p2, 1, Padding$$serializer.INSTANCE, margin);
        p1.V(p2, 2, ColorScheme$$serializer.INSTANCE, color);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(width, width)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(color, color);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        return 1;
    }

    public final ColorScheme getColor() {
        return color;
    }

    public final Padding getMargin() {
        return margin;
    }

    public final int getWidth() {
        return width;
    }

    public int hashCode() {
        margin.hashCode();
        color.hashCode();
        return ColorScheme.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Connector(width=");
        new StringBuilder(..).append(width);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", color=");
        new StringBuilder(..).append(color);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TimelineComponent$Connector$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TimelineComponent$Connector$$serializer {
    public static final TimelineComponent$Connector$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new TimelineComponent$Connector$$serializer();
        INSTANCE = new TimelineComponent$Connector$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.TimelineComponent.Connector", new TimelineComponent$Connector$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("width", 0);
        PluginGeneratedSerialDescriptor.j("margin", 0);
        PluginGeneratedSerialDescriptor.j("color", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private TimelineComponent$Connector$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 3;
    }

    public TimelineComponent$Connector deserialize(Decoder p0) {
        p0.getClass();
        TimelineComponent$Connector$$serializer.getDescriptor();
        p0.a(TimelineComponent$Connector$$serializer.getDescriptor(..));
      L_13:
        if (if-eqz(1)) goto L_48;
        Decoder.a(..).u(TimelineComponent$Connector$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_46;
        if (if-eqz(kp0.u(..))) goto L_3f;
        if (if-eq(kp0.u(..), 1)) goto L_33;
        if (if-ne(kp0.u(..), 2)) goto L_2f;
        Decoder.a(..).c0(TimelineComponent$Connector$$serializer.getDescriptor(..), 2, ColorScheme$$serializer.INSTANCE, 0);
      L_2f:
        l61.f(kp0.c0(..));
        return 0;
      L_33:
        Decoder.a(..).c0(TimelineComponent$Connector$$serializer.getDescriptor(..), 1, Padding$$serializer.INSTANCE, 0);
      L_3f:
        Decoder.a(..).n(TimelineComponent$Connector$$serializer.getDescriptor(..), 0);
      L_46:
      L_48:
        Decoder.a(..).b(TimelineComponent$Connector$$serializer.getDescriptor(..));
        new TimelineComponent$Connector(0, kp0.n(..), kp0.c0(..), kp0.c0(..), 0);
        return new TimelineComponent$Connector(..);
    }

    public Object deserialize(Decoder p0) {
        TimelineComponent$Connector$$serializer.deserialize(p0);
        return TimelineComponent$Connector$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return TimelineComponent$Connector$$serializer.descriptor;
    }

    public void serialize(Encoder p0, TimelineComponent$Connector p1) {
        p0.getClass();
        p1.getClass();
        TimelineComponent$Connector$$serializer.getDescriptor();
        p0.a(TimelineComponent$Connector$$serializer.getDescriptor(..));
        TimelineComponent$Connector.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), TimelineComponent$Connector$$serializer.getDescriptor(..));
        Encoder.a(..).b(TimelineComponent$Connector$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        TimelineComponent$Connector$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TimelineComponent$Connector$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TimelineComponent$Connector$Companion {
    private TimelineComponent$Connector$Companion() {
        new Object();
        return;
    }

    public TimelineComponent$Connector$Companion(DefaultConstructorMarker p0) {
        new TimelineComponent$Connector$Companion();
        return;
    }

    public final KSerializer serializer() {
        return TimelineComponent$Connector$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TimelineComponent$IconAlignment
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TimelineComponent$IconAlignment extends Enum {
    private static final TimelineComponent$IconAlignment[] $VALUES;
    public static final TimelineComponent$IconAlignment$Companion Companion;
    public static final TimelineComponent$IconAlignment Title;
    public static final TimelineComponent$IconAlignment TitleAndDescription;

    private static final TimelineComponent$IconAlignment[] $values() {
        return v0;
    }

    static <clinit>() {
        new TimelineComponent$IconAlignment("Title", 0);
        Title = new TimelineComponent$IconAlignment(..);
        new TimelineComponent$IconAlignment("TitleAndDescription", 1);
        TitleAndDescription = new TimelineComponent$IconAlignment(..);
        TimelineComponent$IconAlignment.$values();
        $VALUES = TimelineComponent$IconAlignment.$values(..);
        new TimelineComponent$IconAlignment$Companion(0);
        Companion = new TimelineComponent$IconAlignment$Companion(..);
        return;
    }

    private TimelineComponent$IconAlignment(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static TimelineComponent$IconAlignment valueOf(String p0) {
        Enum.valueOf(TimelineComponent$IconAlignment.class, p0);
        return Enum.valueOf(..);
    }

    public static TimelineComponent$IconAlignment[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TimelineComponent$IconAlignment$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TimelineComponent$IconAlignment$Companion {
    private TimelineComponent$IconAlignment$Companion() {
        new Object();
        return;
    }

    public TimelineComponent$IconAlignment$Companion(DefaultConstructorMarker p0) {
        new TimelineComponent$IconAlignment$Companion();
        return;
    }

    public final KSerializer serializer() {
        return TimelineIconAlignmentDeserializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TimelineComponent$Item
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TimelineComponent$Item {
    private static final KSerializer[] $childSerializers;
    public static final TimelineComponent$Item$Companion Companion;
    private final TimelineComponent$Connector connector;
    private final TextComponent description;
    private final IconComponent icon;
    private final List overrides;
    private final TextComponent title;
    private final Boolean visible;

    static <clinit>() {
        new TimelineComponent$Item$Companion(0);
        Companion = new TimelineComponent$Item$Companion(..);
        ComponentOverride.Companion.serializer(PartialTimelineComponentItem$$serializer.INSTANCE);
        new ep(ComponentOverride$Companion.serializer(..), 0);
        $childSerializers = 6;
        return;
    }

    public TimelineComponent$Item(int p0, TextComponent p1, Boolean p2, TextComponent p3, IconComponent p4, TimelineComponent$Connector p5, List p6, ih5 p7) {
        if (if-ne(9, p7)) goto L_35;
        new Object();
        title = p1;
        if (if-nez(p1)) goto L_13;
        visible = 0;
      L_13:
        visible = p2;
      L_15:
        if (if-nez(p1)) goto L_1c;
        description = 0;
      L_1c:
        description = p3;
      L_1e:
        icon = p4;
        if (if-nez(p1)) goto L_27;
        connector = 0;
      L_27:
        connector = p5;
      L_29:
        if (if-nez(p0)) goto L_32;
        overrides = EmptyList.d;
        return;
      L_32:
        overrides = p6;
        return;
      L_35:
        TimelineComponent$Item$$serializer.getDescriptor();
        de4.H(EmptyList.d, 9, TimelineComponent$Item$$serializer.getDescriptor(..));
        throw 0;
    }

    public TimelineComponent$Item(TextComponent p0, Boolean p1, TextComponent p2, IconComponent p3, TimelineComponent$Connector p4, List p5) {
        p0.getClass();
        p3.getClass();
        p5.getClass();
        new Object();
        title = p0;
        visible = p1;
        description = p2;
        icon = p3;
        connector = p4;
        overrides = p5;
        return;
    }

    public TimelineComponent$Item(TextComponent p0, Boolean p1, TextComponent p2, IconComponent p3, TimelineComponent$Connector p4, List p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        if (if-eqz(p7)) goto L_10;
      L_10:
        if (if-eqz(p6)) goto L_16;
      L_16:
        new TimelineComponent$Item(p0, 0, 0, p3, 0, EmptyList.d);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return TimelineComponent$Item.$childSerializers;
    }

    public static final void write$Self$purchases_defaultsRelease(TimelineComponent$Item p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, TextComponent$$serializer.INSTANCE, title);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_11;
      L_11:
        if (if-eqz(visible)) goto L_1d;
      L_15:
        p1.A(p2, 1, z30.a, visible);
      L_1d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_24;
      L_24:
        if (if-eqz(description)) goto L_2e;
      L_28:
        p1.A(p2, 2, TextComponent$$serializer.INSTANCE, description);
      L_2e:
        p1.V(p2, 3, IconComponent$$serializer.INSTANCE, icon);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_3d;
      L_3d:
        if (if-eqz(connector)) goto L_49;
      L_41:
        p1.A(p2, 4, TimelineComponent$Connector$$serializer.INSTANCE, connector);
      L_49:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_50;
      L_50:
        Intrinsics.c(overrides, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_64;
      L_5a:
        p1.V(p2, 5, TimelineComponent$Item.$childSerializers, overrides);
      L_64:
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(title, title);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(visible, visible);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(description, description);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(icon, icon);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(connector, connector);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        return 1;
    }

    public final TimelineComponent$Connector getConnector() {
        return connector;
    }

    public final TextComponent getDescription() {
        return description;
    }

    public final IconComponent getIcon() {
        return icon;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final TextComponent getTitle() {
        return title;
    }

    public final Boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        title.hashCode();
        if (if-nez(visible)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        if (if-nez(description)) goto L_1c;
      L_1c:
        0.hashCode();
      L_20:
        icon.hashCode();
        if (if-nez(connector)) goto L_31;
      L_31:
        connector.hashCode();
      L_35:
        overrides.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Item(title=");
        new StringBuilder(..).append(title);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", description=");
        new StringBuilder(..).append(description);
        new StringBuilder(..).append(", icon=");
        new StringBuilder(..).append(icon);
        new StringBuilder(..).append(", connector=");
        new StringBuilder(..).append(connector);
        new StringBuilder(..).append(", overrides=");
        db0.q(new StringBuilder(..), overrides, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TimelineComponent$Item$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TimelineComponent$Item$$serializer {
    public static final TimelineComponent$Item$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new TimelineComponent$Item$$serializer();
        INSTANCE = new TimelineComponent$Item$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.TimelineComponent.Item", new TimelineComponent$Item$$serializer(..), 6);
        PluginGeneratedSerialDescriptor.j("title", 0);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("description", 1);
        PluginGeneratedSerialDescriptor.j("icon", 0);
        PluginGeneratedSerialDescriptor.j("connector", 1);
        PluginGeneratedSerialDescriptor.j("overrides", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private TimelineComponent$Item$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        TimelineComponent$Item.access$get$childSerializers$cp();
        np3.H(z30.a);
        np3.H(TextComponent$$serializer.INSTANCE);
        np3.H(TimelineComponent$Connector$$serializer.INSTANCE);
        return 6;
    }

    public TimelineComponent$Item deserialize(Decoder p0) {
        p0.getClass();
        TimelineComponent$Item$$serializer.getDescriptor();
        p0.a(TimelineComponent$Item$$serializer.getDescriptor(..));
        TimelineComponent$Item.access$get$childSerializers$cp();
      L_1a:
        if (if-eqz(1)) goto L_77;
        Decoder.a(..).u(TimelineComponent$Item$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).c0(TimelineComponent$Item$$serializer.getDescriptor(..), 5, v13, 0);
        Decoder.a(..).a0(TimelineComponent$Item$$serializer.getDescriptor(..), 4, TimelineComponent$Connector$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(TimelineComponent$Item$$serializer.getDescriptor(..), 3, IconComponent$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(TimelineComponent$Item$$serializer.getDescriptor(..), 2, TextComponent$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(TimelineComponent$Item$$serializer.getDescriptor(..), 1, z30.a, 0);
        Decoder.a(..).c0(TimelineComponent$Item$$serializer.getDescriptor(..), 0, TextComponent$$serializer.INSTANCE, 0);
      L_77:
        Decoder.a(..).b(TimelineComponent$Item$$serializer.getDescriptor(..));
        new TimelineComponent$Item(0, kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.c0(..), kp0.a0(..), kp0.c0(..), 0);
        return new TimelineComponent$Item(..);
    }

    public Object deserialize(Decoder p0) {
        TimelineComponent$Item$$serializer.deserialize(p0);
        return TimelineComponent$Item$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return TimelineComponent$Item$$serializer.descriptor;
    }

    public void serialize(Encoder p0, TimelineComponent$Item p1) {
        p0.getClass();
        p1.getClass();
        TimelineComponent$Item$$serializer.getDescriptor();
        p0.a(TimelineComponent$Item$$serializer.getDescriptor(..));
        TimelineComponent$Item.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), TimelineComponent$Item$$serializer.getDescriptor(..));
        Encoder.a(..).b(TimelineComponent$Item$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        TimelineComponent$Item$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TimelineComponent$Item$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class TimelineComponent$Item$Companion {
    private TimelineComponent$Item$Companion() {
        new Object();
        return;
    }

    public TimelineComponent$Item$Companion(DefaultConstructorMarker p0) {
        new TimelineComponent$Item$Companion();
        return;
    }

    public final KSerializer serializer() {
        return TimelineComponent$Item$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TimelineIconAlignmentDeserializer$1
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class TimelineIconAlignmentDeserializer$1 extends Lambda {
    public static final TimelineIconAlignmentDeserializer$1 INSTANCE;

    static <clinit>() {
        new TimelineIconAlignmentDeserializer$1();
        INSTANCE = new TimelineIconAlignmentDeserializer$1(..);
        return;
    }

    public TimelineIconAlignmentDeserializer$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        TimelineIconAlignmentDeserializer$1.invoke(p0);
        return TimelineIconAlignmentDeserializer$1.invoke(..);
    }

    public final String invoke(TimelineComponent$IconAlignment p0) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(TimelineIconAlignmentDeserializer$1$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_19;
        if (if-ne(TimelineIconAlignmentDeserializer$1$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_14;
        return "title_and_description";
      L_14:
        ra0.d();
        return 0;
      L_19:
        return "title";
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.TransitionTypeSerializer$1
// ============================================================
package com.revenuecat.purchases.paywalls.components;

final class TransitionTypeSerializer$1 extends Lambda {
    public static final TransitionTypeSerializer$1 INSTANCE;

    static <clinit>() {
        new TransitionTypeSerializer$1();
        INSTANCE = new TransitionTypeSerializer$1(..);
        return;
    }

    public TransitionTypeSerializer$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        TransitionTypeSerializer$1.invoke(p0);
        return TransitionTypeSerializer$1.invoke(..);
    }

    public final String invoke(PaywallTransition$TransitionType p0) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(TransitionTypeSerializer$1$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_25;
        if (if-eq(TransitionTypeSerializer$1$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_22;
        if (if-eq(TransitionTypeSerializer$1$WhenMappings.$EnumSwitchMapping$0, 3)) goto L_1f;
        if (if-ne(TransitionTypeSerializer$1$WhenMappings.$EnumSwitchMapping$0, 4)) goto L_1a;
        return "slide";
      L_1a:
        ra0.d();
        return 0;
      L_1f:
        return "scale";
      L_22:
        return "fade_and_scale";
      L_25:
        return "fade";
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.UrlSurrogate$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class UrlSurrogate$$serializer {
    public static final UrlSurrogate$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new UrlSurrogate$$serializer();
        INSTANCE = new UrlSurrogate$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.components.UrlSurrogate", new UrlSurrogate$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("url_lid", 0);
        PluginGeneratedSerialDescriptor.j("method", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private UrlSurrogate$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public UrlSurrogate deserialize(Decoder p0) {
        p0.getClass();
        UrlSurrogate$$serializer.getDescriptor();
        p0.a(UrlSurrogate$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_4d;
        Decoder.a(..).u(UrlSurrogate$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_4b;
        if (if-eqz(kp0.u(..))) goto L_2f;
        if (if-ne(kp0.u(..), 1)) goto L_2b;
        Decoder.a(..).c0(UrlSurrogate$$serializer.getDescriptor(..), 1, UrlMethodDeserializer.INSTANCE, 0);
      L_2b:
        l61.f(kp0.c0(..));
        return 0;
      L_2f:
        if (if-eqz(0)) goto L_38;
        LocalizationKey.box-impl(0);
      L_38:
      L_39:
        Decoder.a(..).c0(UrlSurrogate$$serializer.getDescriptor(..), 0, LocalizationKey$$serializer.INSTANCE, 0);
        if (if-eqz(kp0.c0(..))) goto L_47;
        kp0.c0(..).unbox-impl();
      L_47:
      L_48:
      L_4b:
      L_4d:
        Decoder.a(..).b(UrlSurrogate$$serializer.getDescriptor(..));
        new UrlSurrogate(0, 0, kp0.c0(..), 0, 0);
        return new UrlSurrogate(..);
    }

    public Object deserialize(Decoder p0) {
        UrlSurrogate$$serializer.deserialize(p0);
        return UrlSurrogate$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return UrlSurrogate$$serializer.descriptor;
    }

    public void serialize(Encoder p0, UrlSurrogate p1) {
        p0.getClass();
        p1.getClass();
        UrlSurrogate$$serializer.getDescriptor();
        p0.a(UrlSurrogate$$serializer.getDescriptor(..));
        UrlSurrogate.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), UrlSurrogate$$serializer.getDescriptor(..));
        Encoder.a(..).b(UrlSurrogate$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        UrlSurrogate$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.UrlSurrogate$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class UrlSurrogate$Companion {
    private UrlSurrogate$Companion() {
        new Object();
        return;
    }

    public UrlSurrogate$Companion(DefaultConstructorMarker p0) {
        new UrlSurrogate$Companion();
        return;
    }

    public final KSerializer serializer() {
        return UrlSurrogate$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.VideoComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class VideoComponent$$serializer {
    public static final VideoComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new VideoComponent$$serializer();
        INSTANCE = new VideoComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("video", new VideoComponent$$serializer(..), 17);
        PluginGeneratedSerialDescriptor.j("source", 0);
        PluginGeneratedSerialDescriptor.j("fallback_source", 0);
        PluginGeneratedSerialDescriptor.j("visible", 0);
        PluginGeneratedSerialDescriptor.j("show_controls", 0);
        PluginGeneratedSerialDescriptor.j("auto_play", 0);
        PluginGeneratedSerialDescriptor.j("loop", 0);
        PluginGeneratedSerialDescriptor.j("mute_audio", 0);
        PluginGeneratedSerialDescriptor.j("size", 0);
        PluginGeneratedSerialDescriptor.j("fit_mode", 0);
        PluginGeneratedSerialDescriptor.j("mask_shape", 0);
        PluginGeneratedSerialDescriptor.j("color_overlay", 0);
        PluginGeneratedSerialDescriptor.j("padding", 0);
        PluginGeneratedSerialDescriptor.j("margin", 0);
        PluginGeneratedSerialDescriptor.j("border", 0);
        PluginGeneratedSerialDescriptor.j("shadow", 0);
        PluginGeneratedSerialDescriptor.j("overrides", 0);
        PluginGeneratedSerialDescriptor.j("override_source_lid", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private VideoComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        VideoComponent.access$get$childSerializers$cp();
        np3.H(ThemeImageUrls$$serializer.INSTANCE);
        np3.H(z30.a);
        np3.H(MaskShapeDeserializer.INSTANCE);
        np3.H(ColorScheme$$serializer.INSTANCE);
        np3.H(Padding$$serializer.INSTANCE);
        np3.H(Padding$$serializer.INSTANCE);
        np3.H(Border$$serializer.INSTANCE);
        np3.H(Shadow$$serializer.INSTANCE);
        np3.H(VideoComponent.access$get$childSerializers$cp(..));
        np3.H(LocalizationKey$$serializer.INSTANCE);
        return 17;
    }

    public VideoComponent deserialize(Decoder p0) {
        p0.getClass();
        VideoComponent$$serializer.getDescriptor();
        p0.a(VideoComponent$$serializer.getDescriptor(..));
        VideoComponent.access$get$childSerializers$cp();
      L_2d:
        if (if-eqz(1)) goto L_1ab;
        Decoder.a(..).u(VideoComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        if (if-eqz(0)) goto L_4d;
        LocalizationKey.box-impl(0);
      L_4a:
      L_4d:
      L_52:
        Decoder.a(..).a0(VideoComponent$$serializer.getDescriptor(..), 16, LocalizationKey$$serializer.INSTANCE, 0);
        if (if-eqz(kp0.a0(..))) goto L_63;
        kp0.a0(..).unbox-impl();
      L_63:
      L_65:
        Decoder.a(..).a0(VideoComponent$$serializer.getDescriptor(..), 15, LocalizationKey.box-impl(..), 0);
      L_85:
        Decoder.a(..).a0(VideoComponent$$serializer.getDescriptor(..), 14, Shadow$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(VideoComponent$$serializer.getDescriptor(..), 13, Border$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(VideoComponent$$serializer.getDescriptor(..), 12, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(VideoComponent$$serializer.getDescriptor(..), 11, Padding$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(VideoComponent$$serializer.getDescriptor(..), 10, ColorScheme$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(VideoComponent$$serializer.getDescriptor(..), 9, MaskShapeDeserializer.INSTANCE, 0);
        Decoder.a(..).c0(VideoComponent$$serializer.getDescriptor(..), 8, FitModeDeserializer.INSTANCE, 0);
        Decoder.a(..).c0(VideoComponent$$serializer.getDescriptor(..), 7, Size$$serializer.INSTANCE, 0);
        Decoder.a(..).W(VideoComponent$$serializer.getDescriptor(..), 6);
      L_135:
        Decoder.a(..).W(VideoComponent$$serializer.getDescriptor(..), 5);
        Decoder.a(..).W(VideoComponent$$serializer.getDescriptor(..), 4);
        Decoder.a(..).W(VideoComponent$$serializer.getDescriptor(..), 3);
        Decoder.a(..).a0(VideoComponent$$serializer.getDescriptor(..), 2, z30.a, 0);
        Decoder.a(..).a0(VideoComponent$$serializer.getDescriptor(..), 1, ThemeImageUrls$$serializer.INSTANCE, 0);
        Decoder.a(..).c0(VideoComponent$$serializer.getDescriptor(..), 0, ThemeVideoUrls$$serializer.INSTANCE, 1);
      L_1a2:
      L_1ab:
        Decoder.a(..).b(VideoComponent$$serializer.getDescriptor(..));
        new VideoComponent(0, kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.W(..), kp0.W(..), kp0.W(..), kp0.W(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..));
        return new VideoComponent(..);
    }

    public Object deserialize(Decoder p0) {
        VideoComponent$$serializer.deserialize(p0);
        return VideoComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return VideoComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, VideoComponent p1) {
        p0.getClass();
        p1.getClass();
        VideoComponent$$serializer.getDescriptor();
        p0.a(VideoComponent$$serializer.getDescriptor(..));
        VideoComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), VideoComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(VideoComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        VideoComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.VideoComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class VideoComponent$Companion {
    private VideoComponent$Companion() {
        new Object();
        return;
    }

    public VideoComponent$Companion(DefaultConstructorMarker p0) {
        new VideoComponent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return VideoComponent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.WebViewComponent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class WebViewComponent$$serializer {
    public static final WebViewComponent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new WebViewComponent$$serializer();
        INSTANCE = new WebViewComponent$$serializer(..);
        new PluginGeneratedSerialDescriptor("web_view", new WebViewComponent$$serializer(..), 7);
        PluginGeneratedSerialDescriptor.j("url", 0);
        PluginGeneratedSerialDescriptor.j("id", 0);
        PluginGeneratedSerialDescriptor.j("name", 1);
        PluginGeneratedSerialDescriptor.j("visible", 1);
        PluginGeneratedSerialDescriptor.j("protocol_version", 0);
        PluginGeneratedSerialDescriptor.j("size", 0);
        PluginGeneratedSerialDescriptor.j("overrides", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private WebViewComponent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        WebViewComponent.access$get$childSerializers$cp();
        np3.H(bw5.a);
        np3.H(z30.a);
        return 7;
    }

    public WebViewComponent deserialize(Decoder p0) {
        p0.getClass();
        WebViewComponent$$serializer.getDescriptor();
        p0.a(WebViewComponent$$serializer.getDescriptor(..));
        WebViewComponent.access$get$childSerializers$cp();
      L_1d:
        if (if-eqz(1)) goto L_7b;
        Decoder.a(..).u(WebViewComponent$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).c0(WebViewComponent$$serializer.getDescriptor(..), 6, v16, 0);
      L_3a:
        Decoder.a(..).c0(WebViewComponent$$serializer.getDescriptor(..), 5, Size$$serializer.INSTANCE, 0);
        Decoder.a(..).n(WebViewComponent$$serializer.getDescriptor(..), 4);
        Decoder.a(..).a0(WebViewComponent$$serializer.getDescriptor(..), 3, z30.a, 0);
        Decoder.a(..).a0(WebViewComponent$$serializer.getDescriptor(..), 2, bw5.a, 0);
        Decoder.a(..).r(WebViewComponent$$serializer.getDescriptor(..), 1);
        Decoder.a(..).r(WebViewComponent$$serializer.getDescriptor(..), 0);
      L_7b:
        Decoder.a(..).b(WebViewComponent$$serializer.getDescriptor(..));
        new WebViewComponent(0, kp0.r(..), kp0.r(..), kp0.a0(..), kp0.a0(..), kp0.n(..), kp0.c0(..), kp0.c0(..), 0);
        return new WebViewComponent(..);
    }

    public Object deserialize(Decoder p0) {
        WebViewComponent$$serializer.deserialize(p0);
        return WebViewComponent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return WebViewComponent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, WebViewComponent p1) {
        p0.getClass();
        p1.getClass();
        WebViewComponent$$serializer.getDescriptor();
        p0.a(WebViewComponent$$serializer.getDescriptor(..));
        WebViewComponent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), WebViewComponent$$serializer.getDescriptor(..));
        Encoder.a(..).b(WebViewComponent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        WebViewComponent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.components.WebViewComponent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.components;

public final class WebViewComponent$Companion {
    private WebViewComponent$Companion() {
        new Object();
        return;
    }

    public WebViewComponent$Companion(DefaultConstructorMarker p0) {
        new WebViewComponent$Companion();
        return;
    }

    public static void getSUPPORTED_PROTOCOL_VERSION$annotations() {
        return;
    }

    public final KSerializer serializer() {
        return WebViewComponent$$serializer.INSTANCE;
    }

}

