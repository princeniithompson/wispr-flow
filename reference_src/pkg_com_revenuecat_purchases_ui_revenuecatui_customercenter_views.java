// Package bundle: com.revenuecat.purchases.ui.revenuecatui.customercenter.views (198 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.BadgeInfo
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class BadgeInfo {
    private final h40 border;
    private final wk0 color;
    private final String text;
    private final wk0 textColor;

    private BadgeInfo(String p0, wk0 p1, h40 p2, wk0 p3) {
        new Object();
        text = p0;
        color = p1;
        border = p2;
        textColor = p3;
        return;
    }

    public BadgeInfo(String p0, wk0 p1, h40 p2, wk0 p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p4)) goto L_b;
      L_b:
        new BadgeInfo(p0, p1, 0, 0, 0);
        return;
    }

    public BadgeInfo(String p0, wk0 p1, h40 p2, wk0 p3, DefaultConstructorMarker p4) {
        new BadgeInfo(p0, p1, p2, p3);
        return;
    }

    public static BadgeInfo copy-yw5i9vo$default(BadgeInfo p0, String p1, wk0 p2, h40 p3, wk0 p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy-yw5i9vo(text, color, border, textColor);
        return BadgeInfo.copy-yw5i9vo(..);
    }

    public final String component1() {
        return text;
    }

    public final wk0 component2-QN2ZGVo() {
        return color;
    }

    public final h40 component3() {
        return border;
    }

    public final wk0 component4-QN2ZGVo() {
        return textColor;
    }

    public final BadgeInfo copy-yw5i9vo(String p0, wk0 p1, h40 p2, wk0 p3) {
        new BadgeInfo(p0, p1, p2, p3, 0);
        return new BadgeInfo(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(text, text);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(color, color);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(textColor, textColor);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        return 1;
    }

    public final h40 getBorder() {
        return border;
    }

    public final wk0 getColor-QN2ZGVo() {
        return color;
    }

    public final String getText() {
        return text;
    }

    public final wk0 getTextColor-QN2ZGVo() {
        return textColor;
    }

    public int hashCode() {
        if (if-nez(text)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(color)) goto L_13;
      L_13:
        Long.hashCode(a, v3);
      L_1b:
        if (if-nez(border)) goto L_24;
      L_24:
        0.hashCode();
      L_28:
        if (if-nez(textColor)) goto L_30;
      L_30:
        Long.hashCode(a, h40.hashCode(..));
      L_38:
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("BadgeInfo(text=");
        new StringBuilder(..).append(text);
        new StringBuilder(..).append(", color=");
        new StringBuilder(..).append(color);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", textColor=");
        new StringBuilder(..).append(textColor);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ButtonPosition
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class ButtonPosition extends Enum {
    private static final ButtonPosition[] $VALUES;
    public static final ButtonPosition FIRST;
    public static final ButtonPosition LAST;
    public static final ButtonPosition MIDDLE;
    public static final ButtonPosition SINGLE;

    private static final ButtonPosition[] $values() {
        return v0;
    }

    static <clinit>() {
        new ButtonPosition("SINGLE", 0);
        SINGLE = new ButtonPosition(..);
        new ButtonPosition("FIRST", 1);
        FIRST = new ButtonPosition(..);
        new ButtonPosition("MIDDLE", 2);
        MIDDLE = new ButtonPosition(..);
        new ButtonPosition("LAST", 3);
        LAST = new ButtonPosition(..);
        ButtonPosition.$values();
        $VALUES = ButtonPosition.$values(..);
        return;
    }

    private ButtonPosition(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static ButtonPosition valueOf(String p0) {
        Enum.valueOf(ButtonPosition.class, p0);
        return Enum.valueOf(..);
    }

    public static ButtonPosition[] values() {
        ButtonPosition.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class CreateSupportTicketViewKt {
    private static final int MAX_DESCRIPTION_LENGTH = 250;

    private static final void CreateSupportTicketContent(EmailInputState p0, DescriptionInputState p1, boolean p2, CustomerCenterConfigData$Localization p3, yo0 p4, int p5) {
        p4.g0(1823655295);
        if (if-nez(1823655295)) goto L_18;
        p4.f(p0);
        if (if-eqz(gp0.f(..))) goto L_15;
      L_15:
      L_16:
      L_18:
      L_19:
        if (if-nez(v0)) goto L_29;
        p4.f(p1);
        if (if-eqz(gp0.f(..))) goto L_26;
      L_26:
      L_28:
      L_29:
        if (if-nez(16)) goto L_39;
        p4.g(p2);
        if (if-eqz(gp0.g(..))) goto L_36;
      L_36:
      L_38:
      L_39:
        if (if-nez(128)) goto L_49;
        p4.h(p3);
        if (if-eqz(gp0.h(..))) goto L_46;
      L_46:
      L_48:
      L_49:
        if (if-ne(1024, 1170)) goto L_5d;
        p4.F();
        if (if-nez(gp0.F(..))) goto L_56;
      L_56:
        p4.Y();
      L_5d:
        CustomerCenterConstants$Layout.getSECTION_SPACING-D9Ej5fM();
        qa7.Q(b.c, CustomerCenterConstants$Layout.getSECTION_SPACING-D9Ej5fM(..));
        u26.P(p4);
        u26.R(qa7.Q(..), u26.P(..), 1, 1);
        ol0.a(wo.c, g26.T, p4, 0);
        np3.F(p4);
        p4.l();
        b.d(p4, u26.R(..));
        Object.getClass();
        p4.i0();
        if (if-eqz(S)) goto L_99;
        p4.k(d.b);
      L_99:
        p4.r0();
      L_9c:
        ha4.z(p4, ol0.a(..), d.g);
        ha4.z(p4, gp0.l(..), d.f);
        if (if-nez(S)) goto L_ba;
        p4.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_bd;
      L_ba:
        g.s(np3.F(..), p4, np3.F(..), d.j);
      L_bd:
        ha4.z(p4, b.d(..), d.d);
        p4.j(m.i);
        CreateSupportTicketViewKt.EmailInputField(p0, p2, gp0.j(..), p4, d.d);
        CustomerCenterConstants$Layout.getSECTION_TITLE_BOTTOM_PADDING-D9Ej5fM();
        b.g(xu3.d, CustomerCenterConstants$Layout.getSECTION_TITLE_BOTTOM_PADDING-D9Ej5fM(..));
        nf4.b(p4, b.g(..));
        CreateSupportTicketViewKt.DescriptionInputField(p1, p2, p4, b.g(..));
        CustomerCenterConstants$Layout.getSECTION_SPACING-D9Ej5fM();
        b.g(xu3.d, CustomerCenterConstants$Layout.getSECTION_SPACING-D9Ej5fM(..));
        nf4.b(p4, b.g(..));
        p0.getEmail();
        p1.getDescription();
        p1.getOnSubmit();
        CreateSupportTicketViewKt.SubmitTicketButton(EmailInputState.getEmail(..), DescriptionInputState.getDescription(..), p2, DescriptionInputState.getOnSubmit(..), p2, p4, Integer.valueOf(..));
        p4.q(1);
      L_114:
        p4.u();
        if (if-eqz(gp0.u(..))) goto L_123;
        new CreateSupportTicketViewKt$CreateSupportTicketContent$2(p0, p1, p2, p2, p5);
        d = new CreateSupportTicketViewKt$CreateSupportTicketContent$2(..);
      L_123:
        return;
    }

    public static final void CreateSupportTicketView(CreateSupportTicketData p0, CustomerCenterConfigData$Localization p1, av3 p2, String p3, String p4, yo0 p5, int p6, int p7) {
        p0.getClass();
        p1.getClass();
        p5.g0(-600550951);
        if (if-eqz(-600550951)) goto L_1c;
      L_1c:
        if (if-nez(p0)) goto L_2d;
        p5.f(p0);
        if (if-eqz(gp0.f(..))) goto L_2a;
      L_2a:
      L_2b:
      L_2d:
      L_30:
        if (if-eqz(v3)) goto L_39;
      L_36:
      L_39:
        if (if-nez(p1)) goto L_36;
        p5.h(p1);
        if (if-eqz(gp0.h(..))) goto L_48;
      L_48:
      L_4a:
      L_4b:
        if (if-eqz(16)) goto L_54;
      L_51:
      L_54:
        if (if-nez(p2)) goto L_51;
        p5.f(p2);
        if (if-eqz(gp0.f(..))) goto L_63;
      L_63:
      L_65:
      L_66:
        if (if-eqz(128)) goto L_71;
      L_6e:
      L_71:
        if (if-nez(p3)) goto L_6e;
        p5.f(p3);
        if (if-eqz(gp0.f(..))) goto L_7f;
      L_7f:
      L_81:
      L_82:
        if (if-eqz(1024)) goto L_8b;
      L_88:
      L_8b:
        if (if-nez(p4)) goto L_88;
        p5.f(p4);
        if (if-eqz(gp0.f(..))) goto L_9a;
      L_9a:
      L_9c:
      L_9d:
        if (if-ne(8192, 9362)) goto L_b2;
        p5.F();
        if (if-nez(gp0.F(..))) goto L_aa;
      L_aa:
        p5.Y();
      L_b2:
        if (if-eqz(p3)) goto L_b8;
      L_b8:
      L_b9:
        if (if-eqz(128)) goto L_bf;
      L_bf:
      L_c0:
        if (if-eqz(1024)) goto L_c3;
      L_c3:
      L_c4:
        p5.e0(-1778578414);
        if (if-ne(-1778578414, 2048)) goto L_d4;
      L_d4:
      L_d5:
        p5.Q();
        if (if-nez(0)) goto L_df;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_e7;
      L_df:
        new CreateSupportTicketViewKt$CreateSupportTicketView$email$2$1(p3);
        p5.o0(new CreateSupportTicketViewKt$CreateSupportTicketView$email$2$1(..));
      L_e7:
        p5.q(0);
        qa4.t(1024, 0, 0, new CreateSupportTicketViewKt$CreateSupportTicketView$email$2$1(..), p5, 0, 6);
        qa4.t(qa4.t(..), 0, 0, CreateSupportTicketViewKt$CreateSupportTicketView$emailDirty$2.INSTANCE, p5, 3072, 6);
        qa4.t(qa4.t(..), 0, 0, CreateSupportTicketViewKt$CreateSupportTicketView$emailHasFocus$2.INSTANCE, p5, 3072, 6);
        p5.e0(-1778571816);
        if (if-ne(57344, 16384)) goto L_138;
      L_138:
      L_139:
        p5.Q();
        if (if-nez(0)) goto L_141;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_149;
      L_141:
        new CreateSupportTicketViewKt$CreateSupportTicketView$description$2$1(p4);
        p5.o0(new CreateSupportTicketViewKt$CreateSupportTicketView$description$2$1(..));
      L_149:
        p5.q(0);
        qa4.t(qa4.t(..), 0, 0, new CreateSupportTicketViewKt$CreateSupportTicketView$description$2$1(..), p5, 0, 6);
        qa4.t(qa4.t(..), 0, 0, CreateSupportTicketViewKt$CreateSupportTicketView$isSubmitting$2.INSTANCE, p5, 3072, 6);
        qa4.t(qa4.t(..), 0, 0, CreateSupportTicketViewKt$CreateSupportTicketView$hasError$2.INSTANCE, p5, 3072, 6);
        p4.then(b.c);
        x40.d(g26.v, 0);
        np3.F(p5);
        p5.l();
        b.d(p5, av3.then(..));
        Object.getClass();
        p5.i0();
        if (if-eqz(S)) goto L_1a9;
        p5.k(d.b);
      L_1a9:
        p5.r0();
      L_1ac:
        ha4.z(p5, x40.d(..), d.g);
        ha4.z(p5, gp0.l(..), d.f);
        if (if-nez(S)) goto L_1ca;
        p5.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_1cd;
      L_1ca:
        g.s(np3.F(..), p5, np3.F(..), d.j);
      L_1cd:
        ha4.z(p5, b.d(..), d.d);
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$1(qa4.t(..));
        p5.e0(319076762);
        p5.f(qa4.t(..));
        p5.f(qa4.t(..));
        p5.Q();
        if (if-nez(gp0.f(..))) goto L_1f1;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1f9;
      L_1f1:
        new CreateSupportTicketViewKt$CreateSupportTicketView$1$1$1(qa4.t(..), qa4.t(..));
        p5.o0(new CreateSupportTicketViewKt$CreateSupportTicketView$1$1$1(..));
      L_1f9:
        p5.q(0);
        p5.e0(319081159);
        p5.f(qa4.t(..));
        p5.Q();
        if (if-nez(gp0.f(..))) goto L_215;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_21d;
      L_215:
        new CreateSupportTicketViewKt$CreateSupportTicketView$1$2$1(qa4.t(..));
        p5.o0(new CreateSupportTicketViewKt$CreateSupportTicketView$1$2$1(..));
      L_21d:
        p5.q(0);
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$3(qa4.t(..));
        if (if-eqz(CreateSupportTicketViewKt.CreateSupportTicketView$lambda$3(..))) goto L_23e;
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$5(qa4.t(..));
        if (if-nez(CreateSupportTicketViewKt.CreateSupportTicketView$lambda$5(..))) goto L_23e;
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$1(qa4.t(..));
        CreateSupportTicketViewKt.isValidEmail(CreateSupportTicketViewKt.CreateSupportTicketView$lambda$1(..));
        if (if-nez(CreateSupportTicketViewKt.isValidEmail(..))) goto L_23e;
      L_23e:
      L_240:
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$10(qa4.t(..));
        new EmailInputState(CreateSupportTicketViewKt.CreateSupportTicketView$lambda$1(..), new CreateSupportTicketViewKt$CreateSupportTicketView$1$1$1(..), new CreateSupportTicketViewKt$CreateSupportTicketView$1$2$1(..), 0, v27);
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$8(qa4.t(..));
        p5.e0(319090810);
        p5.f(qa4.t(..));
        p5.Q();
        if (if-nez(gp0.f(..))) goto L_265;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_26d;
      L_265:
        new CreateSupportTicketViewKt$CreateSupportTicketView$1$3$1(qa4.t(..));
        p5.o0(new CreateSupportTicketViewKt$CreateSupportTicketView$1$3$1(..));
      L_26d:
        p5.q(0);
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$10(qa4.t(..));
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$10(qa4.t(..));
        if (if-nez(CreateSupportTicketViewKt.CreateSupportTicketView$lambda$10(..))) goto L_296;
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$1(qa4.t(..));
        StringsKt.h0(CreateSupportTicketViewKt.CreateSupportTicketView$lambda$1(..));
        StringsKt.h0(..).toString();
        CreateSupportTicketViewKt.isValidEmail(Object.toString(..));
        if (if-eqz(CreateSupportTicketViewKt.isValidEmail(..))) goto L_296;
      L_296:
      L_298:
        p5.e0(319101044);
        p5.f(qa4.t(..));
        p5.f(qa4.t(..));
        if (if-ne(gp0.f(..), 4)) goto L_2b1;
      L_2b1:
      L_2b2:
        p5.f(qa4.t(..));
        p5.f(qa4.t(..));
        p5.Q();
        if (if-nez(gp0.f(..))) goto L_2cc;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_2c6;
      L_2c6:
      L_2cc:
        new CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1(p0, qa4.t(..), xu3.d, 0, qa4.t(..));
        p5.o0(new CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1(..));
      L_2e0:
        p5.q(0);
        new DescriptionInputState(CreateSupportTicketViewKt.CreateSupportTicketView$lambda$8(..), new CreateSupportTicketViewKt$CreateSupportTicketView$1$3$1(..), 0, 0, new CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1(..));
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$10(qa4.t(..));
        CreateSupportTicketViewKt.CreateSupportTicketContent(new EmailInputState(..), new DescriptionInputState(..), CreateSupportTicketViewKt.CreateSupportTicketView$lambda$10(..), p2, p5, qa4.t(..));
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$12(xu3.d);
        p5.e0(319121189);
        p5.f(xu3.d);
        p5.Q();
        if (if-nez(gp0.f(..))) goto L_319;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_321;
      L_319:
        new CreateSupportTicketViewKt$CreateSupportTicketView$1$5$1(xu3.d);
        p5.o0(new CreateSupportTicketViewKt$CreateSupportTicketView$1$5$1(..));
      L_321:
        p5.q(0);
        b50.a.a(qa4.t(..), g26.O);
        CreateSupportTicketViewKt.ErrorSnackbar(CreateSupportTicketViewKt.CreateSupportTicketView$lambda$12(..), new CreateSupportTicketViewKt$CreateSupportTicketView$1$5$1(..), p1, b50.a(..), p5, new CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1(..), 0);
        p5.q(1);
      L_344:
        p5.u();
        if (if-eqz(gp0.u(..))) goto L_357;
        new CreateSupportTicketViewKt$CreateSupportTicketView$2(p0, p1, p4, p3, p4, p6, p7);
        d = new CreateSupportTicketViewKt$CreateSupportTicketView$2(..);
      L_357:
        return;
    }

    private static final String CreateSupportTicketView$lambda$1(uy3 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final boolean CreateSupportTicketView$lambda$10(uy3 p0) {
        p0.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    private static final void CreateSupportTicketView$lambda$11(uy3 p0, boolean p1) {
        Boolean.valueOf(p1);
        p0.setValue(Boolean.valueOf(..));
        return;
    }

    private static final boolean CreateSupportTicketView$lambda$12(uy3 p0) {
        p0.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    private static final void CreateSupportTicketView$lambda$13(uy3 p0, boolean p1) {
        Boolean.valueOf(p1);
        p0.setValue(Boolean.valueOf(..));
        return;
    }

    private static final void CreateSupportTicketView$lambda$2(uy3 p0, String p1) {
        p0.setValue(p1);
        return;
    }

    private static final boolean CreateSupportTicketView$lambda$3(uy3 p0) {
        p0.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    private static final void CreateSupportTicketView$lambda$4(uy3 p0, boolean p1) {
        Boolean.valueOf(p1);
        p0.setValue(Boolean.valueOf(..));
        return;
    }

    private static final boolean CreateSupportTicketView$lambda$5(uy3 p0) {
        p0.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    private static final void CreateSupportTicketView$lambda$6(uy3 p0, boolean p1) {
        Boolean.valueOf(p1);
        p0.setValue(Boolean.valueOf(..));
        return;
    }

    private static final String CreateSupportTicketView$lambda$8(uy3 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final void CreateSupportTicketView$lambda$9(uy3 p0, String p1) {
        p0.setValue(p1);
        return;
    }

    private static final void CreateSupportTicketView_Preview(yo0 p0, int p1) {
        p0.g0(1094842373);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        new CreateSupportTicketData(CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$1.INSTANCE, CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$2.INSTANCE, CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$3.INSTANCE);
        new CreateSupportTicketViewKt$CreateSupportTicketView_Preview$1(new CreateSupportTicketData(..));
        i13.E(-1460784282, new CreateSupportTicketViewKt$CreateSupportTicketView_Preview$1(..), p0);
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(i13.E(..), p0, 6);
      L_30:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_3d;
        new CreateSupportTicketViewKt$CreateSupportTicketView_Preview$2(p1);
        d = new CreateSupportTicketViewKt$CreateSupportTicketView_Preview$2(..);
      L_3d:
        return;
    }

    private static final void CreateSupportTicketView_WithDataPreview(yo0 p0, int p1) {
        p0.g0(1452070229);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        new CreateSupportTicketData(CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$1.INSTANCE, CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$2.INSTANCE, CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$3.INSTANCE);
        new CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$1(new CreateSupportTicketData(..));
        i13.E(1169956790, new CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$1(..), p0);
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(i13.E(..), p0, 6);
      L_30:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_3d;
        new CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$2(p1);
        d = new CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$2(..);
      L_3d:
        return;
    }

    private static final void DescriptionInputField(DescriptionInputState p0, CustomerCenterConfigData$Localization p1, yo0 p2, int p3) {
        p2.g0(-202186622);
        if (if-nez(-202186622)) goto L_20;
        p2.f(p0);
        if (if-eqz(gp0.f(..))) goto L_1d;
      L_1d:
      L_1e:
      L_20:
      L_21:
        if (if-nez(v6)) goto L_31;
        p2.h(p1);
        if (if-eqz(gp0.h(..))) goto L_2e;
      L_2e:
      L_30:
      L_31:
        if (if-ne(16, 18)) goto L_45;
        p2.F();
        if (if-nez(gp0.F(..))) goto L_3e;
      L_3e:
        p2.Y();
      L_45:
        p0.getDescription();
        String.length();
        new StringBuilder();
        new StringBuilder(..).append(String.length(..));
        new StringBuilder(..).append(" / 250");
        new StringBuilder(..).toString();
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.CHARACTERS_REMAINING);
        d.r(CustomerCenterConfigData$Localization.commonLocalizedString(..), "{{ count }}", StringBuilder.toString(..));
        p0.getOnSubmit();
        h.k(DescriptionInputState.getOnSubmit(..), p2);
        p0.getDescription();
        p0.getOnDescriptionChange();
        p0.getEnabled();
        b.e(xu3.d, 1.0f);
        b.g(b.e(..), 200.0f);
        s.a(b.g(..), "description_field");
        new t13(0, 7, 119);
        p2.e0(248605445);
        if (if-ne(p3, 4)) goto L_a8;
      L_a8:
      L_a9:
        p2.f(h.k(..));
        p2.Q();
        if (if-nez(0)) goto L_b8;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_c0;
      L_b8:
        new CreateSupportTicketViewKt$DescriptionInputField$1$1(p0, h.k(..));
        p2.o0(new CreateSupportTicketViewKt$DescriptionInputField$1$1(..));
      L_c0:
        p2.q(0);
        new r13(new CreateSupportTicketViewKt$DescriptionInputField$1$1(..), 0, 62);
        new CreateSupportTicketViewKt$DescriptionInputField$2(p1);
        i13.E(870248988, new CreateSupportTicketViewKt$DescriptionInputField$2(..), p2);
        new CreateSupportTicketViewKt$DescriptionInputField$3(d.r(..));
        i13.E(-1857613335, new CreateSupportTicketViewKt$DescriptionInputField$3(..), p2);
        vb4.a(DescriptionInputState.getDescription(..), DescriptionInputState.getOnDescriptionChange(..), s.a(..), DescriptionInputState.getEnabled(..), 0, i13.E(..), 0, i13.E(..), 0, 0, new t13(..), new r13(..), 0, 10, 6, 0);
      L_108:
        p2.u();
        if (if-eqz(gp0.u(..))) goto L_115;
        new CreateSupportTicketViewKt$DescriptionInputField$4(p0, p1, p3);
        d = new CreateSupportTicketViewKt$DescriptionInputField$4(..);
      L_115:
        return;
    }

    private static final Function0 DescriptionInputField$lambda$23(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final void EmailInputField(EmailInputState p0, CustomerCenterConfigData$Localization p1, yz1 p2, yo0 p3, int p4) {
        p3.g0(449665849);
        if (if-nez(449665849)) goto L_22;
        p3.f(p0);
        if (if-eqz(gp0.f(..))) goto L_1f;
      L_1f:
      L_20:
      L_22:
      L_23:
        if (if-nez(v7)) goto L_33;
        p3.h(p1);
        if (if-eqz(gp0.h(..))) goto L_30;
      L_30:
      L_32:
      L_33:
        if (if-nez(16)) goto L_43;
        p3.h(p2);
        if (if-eqz(gp0.h(..))) goto L_40;
      L_40:
      L_42:
      L_43:
        if (if-ne(128, 146)) goto L_57;
        p3.F();
        if (if-nez(gp0.F(..))) goto L_50;
      L_50:
        p3.Y();
      L_57:
        p0.getEmail();
        p0.getOnEmailChange();
        p0.getShowError();
        p3.e0(464966584);
        p0.getShowError();
        if (if-eqz(EmailInputState.getShowError(..))) goto L_7e;
        new CreateSupportTicketViewKt$EmailInputField$1(p1);
        i13.E(-959949005, new CreateSupportTicketViewKt$EmailInputField$1(..), p3);
      L_7e:
      L_7f:
        p3.q(0);
        p0.getEnabled();
        b.e(xu3.d, 1.0f);
        p3.e0(464980338);
        if (if-ne(p4, 4)) goto L_9c;
      L_9c:
      L_9d:
        p3.Q();
        if (if-nez(0)) goto L_a7;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_af;
      L_a7:
        new CreateSupportTicketViewKt$EmailInputField$2$1(p0);
        p3.o0(new CreateSupportTicketViewKt$EmailInputField$2$1(..));
      L_af:
        p3.q(0);
        vr0.G(b.e(..), new CreateSupportTicketViewKt$EmailInputField$2$1(..));
        s.a(vr0.G(..), "email_field");
        new t13(6, 6, 115);
        p3.e0(464991337);
        p3.h(p2);
        p3.Q();
        if (if-nez(gp0.h(..))) goto L_d8;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_e0;
      L_d8:
        new CreateSupportTicketViewKt$EmailInputField$3$1(p2);
        p3.o0(new CreateSupportTicketViewKt$EmailInputField$3$1(..));
      L_e0:
        p3.q(0);
        new r13(0, new CreateSupportTicketViewKt$EmailInputField$3$1(..), 59);
        new CreateSupportTicketViewKt$EmailInputField$4(p1);
        i13.E(-664568609, new CreateSupportTicketViewKt$EmailInputField$4(..), p3);
        new CreateSupportTicketViewKt$EmailInputField$5(p1);
        i13.E(1544555872, new CreateSupportTicketViewKt$EmailInputField$5(..), p3);
        vb4.a(EmailInputState.getEmail(..), EmailInputState.getOnEmailChange(..), s.a(..), EmailInputState.getEnabled(..), 0, i13.E(..), i13.E(..), 0, EmailInputState.getShowError(..), 0, new t13(..), new r13(..), 1, 0, 0, 0);
      L_11e:
        p3.u();
        if (if-eqz(gp0.u(..))) goto L_12b;
        new CreateSupportTicketViewKt$EmailInputField$6(p0, p1, p2, p4);
        d = new CreateSupportTicketViewKt$EmailInputField$6(..);
      L_12b:
        return;
    }

    private static final void ErrorSnackbar(boolean p0, Function0 p1, CustomerCenterConfigData$Localization p2, av3 p3, yo0 p4, int p5, int p6) {
        p4.g0(-777272283);
        if (if-eqz(-777272283)) goto L_1a;
      L_1a:
        if (if-nez(-777272283)) goto L_2b;
        p4.g(p0);
        if (if-eqz(gp0.g(..))) goto L_28;
      L_28:
      L_29:
      L_2b:
      L_2c:
        if (if-eqz(v4)) goto L_33;
      L_33:
        if (if-nez(v4)) goto L_43;
        p4.h(p1);
        if (if-eqz(gp0.h(..))) goto L_40;
      L_40:
      L_42:
      L_43:
        if (if-eqz(16)) goto L_4a;
      L_4a:
        if (if-nez(16)) goto L_5a;
        p4.h(p2);
        if (if-eqz(gp0.h(..))) goto L_57;
      L_57:
      L_59:
      L_5a:
        if (if-eqz(128)) goto L_63;
      L_60:
      L_63:
        if (if-nez(p3)) goto L_60;
        p4.f(p3);
        if (if-eqz(gp0.f(..))) goto L_72;
      L_72:
      L_74:
      L_75:
        if (if-ne(1024, 1170)) goto L_88;
        p4.F();
        if (if-nez(gp0.F(..))) goto L_82;
      L_82:
        p4.Y();
      L_88:
        if (if-eqz(p3)) goto L_8d;
      L_8d:
      L_8e:
        p4.e0(1117747163);
        p4.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_a4;
        new g0();
        p4.o0(new g0(..));
      L_a4:
        p4.q(0);
        p2.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.SUPPORT_TICKET_FAILED);
        h.k(p1, p4);
        Boolean.valueOf(p0);
        p4.e0(1117756323);
        if (if-ne(p5, 4)) goto L_c5;
      L_c5:
      L_c6:
        p4.f(CustomerCenterConfigData$Localization.commonLocalizedString(..));
        p4.f(h.k(..));
        p4.Q();
        if (if-nez(0)) goto L_d8;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_e2;
      L_d8:
        new CreateSupportTicketViewKt$ErrorSnackbar$1$1(p0, new g0(..), CustomerCenterConfigData$Localization.commonLocalizedString(..), h.k(..), 0);
        p4.o0(new CreateSupportTicketViewKt$ErrorSnackbar$1$1(..));
      L_e2:
        p4.q(0);
        tj1.d(p4, Boolean.valueOf(..), new CreateSupportTicketViewKt$ErrorSnackbar$1$1(..));
        CustomerCenterConstants$Layout.getSECTION_SPACING-D9Ej5fM();
        qa7.Q(p3, CustomerCenterConstants$Layout.getSECTION_SPACING-D9Ej5fM(..));
        ComposableSingletons$CreateSupportTicketViewKt.getLambda-1$revenuecatui_defaultsRelease();
        b.g(new g0(..), qa7.Q(..), ComposableSingletons$CreateSupportTicketViewKt.getLambda-1$revenuecatui_defaultsRelease(..), p4, 390, 0);
      L_101:
        p4.u();
        if (if-eqz(gp0.u(..))) goto L_112;
        new CreateSupportTicketViewKt$ErrorSnackbar$2(p0, p1, p2, p3, p5, p6);
        d = new CreateSupportTicketViewKt$ErrorSnackbar$2(..);
      L_112:
        return;
    }

    private static final Function0 ErrorSnackbar$lambda$26(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final void SubmitTicketButton(String p0, String p1, boolean p2, Function0 p3, CustomerCenterConfigData$Localization p4, yo0 p5, int p6) {
        p5.g0(-1201248039);
        if (if-nez(-1201248039)) goto L_18;
        p5.f(p0);
        if (if-eqz(gp0.f(..))) goto L_15;
      L_15:
      L_16:
      L_18:
      L_19:
        if (if-nez(v0)) goto L_29;
        p5.f(p1);
        if (if-eqz(gp0.f(..))) goto L_26;
      L_26:
      L_28:
      L_29:
        if (if-nez(16)) goto L_39;
        p5.g(p2);
        if (if-eqz(gp0.g(..))) goto L_36;
      L_36:
      L_38:
      L_39:
        if (if-nez(128)) goto L_49;
        p5.h(p3);
        if (if-eqz(gp0.h(..))) goto L_46;
      L_46:
      L_48:
      L_49:
        if (if-nez(1024)) goto L_59;
        p5.h(p4);
        if (if-eqz(gp0.h(..))) goto L_56;
      L_56:
      L_58:
      L_59:
        if (if-ne(8192, 9362)) goto L_6b;
        p5.F();
        if (if-nez(gp0.F(..))) goto L_66;
      L_66:
        p5.Y();
      L_6b:
        if (if-nez(p2)) goto L_7d;
        CreateSupportTicketViewKt.isValidEmail(p0);
        if (if-eqz(CreateSupportTicketViewKt.isValidEmail(..))) goto L_7d;
        StringsKt.N(p1);
        if (if-nez(StringsKt.N(..))) goto L_7d;
      L_7d:
      L_7e:
        new SettingsButtonConfig(0, p2);
        p4.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.SUBMIT_TICKET);
        SettingsButtonKt.SettingsButton(CustomerCenterConfigData$Localization.commonLocalizedString(..), p3, new SettingsButtonConfig(..), 0, 0, p5, v6, 24);
      L_93:
        p5.u();
        if (if-eqz(gp0.u(..))) goto L_a5;
        new CreateSupportTicketViewKt$SubmitTicketButton$1(p0, p1, p2, p3, p4, p6);
        d = new CreateSupportTicketViewKt$SubmitTicketButton$1(..);
      L_a5:
        return;
    }

    public static final void access$CreateSupportTicketContent(EmailInputState p0, DescriptionInputState p1, boolean p2, CustomerCenterConfigData$Localization p3, yo0 p4, int p5) {
        CreateSupportTicketViewKt.CreateSupportTicketContent(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final String access$CreateSupportTicketView$lambda$1(uy3 p0) {
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$1(p0);
        return CreateSupportTicketViewKt.CreateSupportTicketView$lambda$1(..);
    }

    public static final void access$CreateSupportTicketView$lambda$11(uy3 p0, boolean p1) {
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$11(p0, p1);
        return;
    }

    public static final void access$CreateSupportTicketView$lambda$13(uy3 p0, boolean p1) {
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$13(p0, p1);
        return;
    }

    public static final void access$CreateSupportTicketView$lambda$2(uy3 p0, String p1) {
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$2(p0, p1);
        return;
    }

    public static final boolean access$CreateSupportTicketView$lambda$3(uy3 p0) {
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$3(p0);
        return CreateSupportTicketViewKt.CreateSupportTicketView$lambda$3(..);
    }

    public static final void access$CreateSupportTicketView$lambda$4(uy3 p0, boolean p1) {
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$4(p0, p1);
        return;
    }

    public static final void access$CreateSupportTicketView$lambda$6(uy3 p0, boolean p1) {
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$6(p0, p1);
        return;
    }

    public static final String access$CreateSupportTicketView$lambda$8(uy3 p0) {
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$8(p0);
        return CreateSupportTicketViewKt.CreateSupportTicketView$lambda$8(..);
    }

    public static final void access$CreateSupportTicketView$lambda$9(uy3 p0, String p1) {
        CreateSupportTicketViewKt.CreateSupportTicketView$lambda$9(p0, p1);
        return;
    }

    public static final void access$CreateSupportTicketView_Preview(yo0 p0, int p1) {
        CreateSupportTicketViewKt.CreateSupportTicketView_Preview(p0, p1);
        return;
    }

    public static final void access$CreateSupportTicketView_WithDataPreview(yo0 p0, int p1) {
        CreateSupportTicketViewKt.CreateSupportTicketView_WithDataPreview(p0, p1);
        return;
    }

    public static final void access$DescriptionInputField(DescriptionInputState p0, CustomerCenterConfigData$Localization p1, yo0 p2, int p3) {
        CreateSupportTicketViewKt.DescriptionInputField(p0, p1, p2, p3);
        return;
    }

    public static final Function0 access$DescriptionInputField$lambda$23(zt5 p0) {
        CreateSupportTicketViewKt.DescriptionInputField$lambda$23(p0);
        return CreateSupportTicketViewKt.DescriptionInputField$lambda$23(..);
    }

    public static final void access$EmailInputField(EmailInputState p0, CustomerCenterConfigData$Localization p1, yz1 p2, yo0 p3, int p4) {
        CreateSupportTicketViewKt.EmailInputField(p0, p1, p2, p3, p4);
        return;
    }

    public static final void access$ErrorSnackbar(boolean p0, Function0 p1, CustomerCenterConfigData$Localization p2, av3 p3, yo0 p4, int p5, int p6) {
        CreateSupportTicketViewKt.ErrorSnackbar(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final Function0 access$ErrorSnackbar$lambda$26(zt5 p0) {
        CreateSupportTicketViewKt.ErrorSnackbar$lambda$26(p0);
        return CreateSupportTicketViewKt.ErrorSnackbar$lambda$26(..);
    }

    public static final void access$SubmitTicketButton(String p0, String p1, boolean p2, Function0 p3, CustomerCenterConfigData$Localization p4, yo0 p5, int p6) {
        CreateSupportTicketViewKt.SubmitTicketButton(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    private static final boolean isValidEmail(String p0) {
        StringsKt.N(p0);
        if (if-nez(StringsKt.N(..))) goto L_14;
        Patterns.EMAIL_ADDRESS.matcher(p0);
        Pattern.matcher(..).matches();
        if (if-eqz(Matcher.matches(..))) goto L_14;
        return 1;
      L_14:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CustomerCenterErrorViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class CustomerCenterErrorViewKt {
    public static final void CustomerCenterErrorView(CustomerCenterState$Error p0, yo0 p1, int p2) {
        p0.getClass();
        p1.g0(2025779500);
        if (if-nez(2025779500)) goto L_21;
        p1.f(p0);
        if (if-eqz(gp0.f(..))) goto L_1e;
      L_1e:
      L_1f:
      L_21:
      L_22:
        if (if-ne(p2, 2)) goto L_33;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_2d;
      L_2d:
        p1.Y();
      L_33:
        new StringBuilder("Error: ");
        p0.getError();
        new StringBuilder(..).append(CustomerCenterState$Error.getError(..));
        new StringBuilder(..).toString();
        h76.b(StringBuilder.toString(..), 0, 0L, v5, 0L, v7, 0, 0L, v10, 0, 0L, v13, 0, 0, 0, 0);
      L_67:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_74;
        new CustomerCenterErrorViewKt$CustomerCenterErrorView$1(p0, p2);
        d = new CustomerCenterErrorViewKt$CustomerCenterErrorView$1(..);
      L_74:
        return;
    }

    public static final void CustomerCenterErrorViewPreview(yo0 p0, int p1) {
        p0.g0(-1988428436);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        ComposableSingletons$CustomerCenterErrorViewKt.getLambda-1$revenuecatui_defaultsRelease();
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(ComposableSingletons$CustomerCenterErrorViewKt.getLambda-1$revenuecatui_defaultsRelease(..), p0, 6);
      L_1f:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_2c;
        new CustomerCenterErrorViewKt$CustomerCenterErrorViewPreview$1(p1);
        d = new CustomerCenterErrorViewKt$CustomerCenterErrorViewPreview$1(..);
      L_2c:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CustomerCenterLoadingViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class CustomerCenterLoadingViewKt {
    public static final void CustomerCenterLoadingView(yo0 p0, int p1) {
        p0.g0(1909589276);
        if (if-nez(p1)) goto L_16;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_16:
        p0.j(gl0.a);
        wk0.c(1041865114, q, v1);
        PlaceholderDefaults.INSTANCE.getFadeAnimationSpec();
        new Fade(wk0.c(..), v1, PlaceholderDefaults.getFadeAnimationSpec(..), 0);
        CustomerCenterConstants$Layout.getHORIZONTAL_PADDING-D9Ej5fM();
        qa7.S(b.c, CustomerCenterConstants$Layout.getHORIZONTAL_PADDING-D9Ej5fM(..), 0, 2);
        ol0.a(wo.c, g26.T, p0, 48);
        np3.F(p0);
        p0.l();
        b.d(p0, qa7.S(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_69;
        p0.k(d.b);
      L_69:
        p0.r0();
      L_6c:
        ha4.z(p0, ol0.a(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_8a;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_8d;
      L_8a:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_8d:
        ha4.z(p0, b.d(..), d.d);
        CustomerCenterLoadingViewKt.LoadingCardPlaceholder-Iv8Zu3U(wk0.c(..), v1, new Fade(..), p0, 64);
        CustomerCenterConstants$Layout.getBUTTONS_TOP_PADDING-D9Ej5fM();
        b.g(xu3.d, CustomerCenterConstants$Layout.getBUTTONS_TOP_PADDING-D9Ej5fM(..));
        nf4.b(p0, b.g(..));
        CustomerCenterLoadingViewKt.LoadingButtonsPlaceholder-Iv8Zu3U(wk0.c(..), v1, new Fade(..), p0, 64);
        p0.q(1);
      L_ab:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_b8;
        new CustomerCenterLoadingViewKt$CustomerCenterLoadingView$2(p1);
        d = new CustomerCenterLoadingViewKt$CustomerCenterLoadingView$2(..);
      L_b8:
        return;
    }

    public static final void CustomerCenterLoadingViewPreview(yo0 p0, int p1) {
        p0.g0(1144543300);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        ComposableSingletons$CustomerCenterLoadingViewKt.getLambda-1$revenuecatui_defaultsRelease();
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(ComposableSingletons$CustomerCenterLoadingViewKt.getLambda-1$revenuecatui_defaultsRelease(..), p0, 6);
      L_1f:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_2c;
        new CustomerCenterLoadingViewKt$CustomerCenterLoadingViewPreview$1(p1);
        d = new CustomerCenterLoadingViewKt$CustomerCenterLoadingViewPreview$1(..);
      L_2c:
        return;
    }

    private static final void LoadingButtonsPlaceholder-Iv8Zu3U(long p0, Fade p1, yo0 p2, int p3) {
        p2.g0(-1444525897);
        if (if-nez(-1444525897)) goto L_20;
        p2.e(p0, v3);
        if (if-eqz(gp0.e(..))) goto L_1d;
      L_1d:
      L_1e:
      L_20:
      L_21:
        if (if-nez(v1)) goto L_3a;
        if (if-nez(v1)) goto L_2e;
        p2.f(p1);
      L_2e:
        p2.h(p1);
      L_32:
        if (if-eqz(gp0.h(..))) goto L_37;
      L_37:
      L_39:
      L_3a:
        if (if-ne(p3, 18)) goto L_4d;
        p2.F();
        if (if-nez(gp0.F(..))) goto L_48;
      L_48:
        p2.Y();
      L_4d:
        CustomerCenterConstants$Layout.getBUTTONS_SPACING-D9Ej5fM();
        wo.g(CustomerCenterConstants$Layout.getBUTTONS_SPACING-D9Ej5fM(..));
        ol0.a(wo.g(..), g26.T, p2, 6);
        np3.F(p2);
        p2.l();
        b.d(p2, xu3.d);
        Object.getClass();
        p2.i0();
        if (if-eqz(S)) goto L_7e;
        p2.k(d.b);
      L_7e:
        p2.r0();
      L_81:
        ha4.z(p2, ol0.a(..), d.g);
        ha4.z(p2, gp0.l(..), d.f);
        if (if-nez(S)) goto L_9f;
        p2.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_a2;
      L_9f:
        g.s(np3.F(..), p2, np3.F(..), d.j);
      L_a2:
        ha4.z(p2, b.d(..), d.d);
        p2.e0(-1444471500);
      L_af:
        if (if-ge(0, 2)) goto L_eb;
        b.e(xu3.d, 1.0f);
        LoadingViewConstants.INSTANCE.getBUTTON_HEIGHT-D9Ej5fM();
        b.b(b.e(..), 0, LoadingViewConstants.getBUTTON_HEIGHT-D9Ej5fM(..), 1);
        LoadingViewConstants.INSTANCE.getBUTTON_SHAPE();
        PlaceholderKt.placeholder-TgFrcIs(b.b(..), 1, p0, v3, LoadingViewConstants.getBUTTON_SHAPE(..), p1, 0, 0, p2, 57344, 48);
        x40.a(PlaceholderKt.placeholder-TgFrcIs(..), p2, 0);
      L_eb:
        p2.q(0);
        p2.q(1);
      L_f1:
        p2.u();
        if (if-eqz(gp0.u(..))) goto L_fe;
        new CustomerCenterLoadingViewKt$LoadingButtonsPlaceholder$2(p0, v3, p1, p3);
        d = new CustomerCenterLoadingViewKt$LoadingButtonsPlaceholder$2(..);
      L_fe:
        return;
    }

    private static final void LoadingCardPlaceholder-Iv8Zu3U(long p0, Fade p1, yo0 p2, int p3) {
        p2.g0(1798499628);
        if (if-nez(1798499628)) goto L_1f;
        p2.e(p0, v1);
        if (if-eqz(gp0.e(..))) goto L_1c;
      L_1c:
      L_1d:
      L_1f:
      L_20:
        if (if-nez(v5)) goto L_39;
        if (if-nez(v5)) goto L_2d;
        p2.f(p1);
      L_2d:
        p2.h(p1);
      L_31:
        if (if-eqz(gp0.h(..))) goto L_36;
      L_36:
      L_38:
      L_39:
        if (if-ne(p3, 18)) goto L_4a;
        p2.F();
        if (if-nez(gp0.F(..))) goto L_46;
      L_46:
        p2.Y();
      L_4a:
        b.e(xu3.d, 1.0f);
        CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM();
        f95.b(CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM(..));
        p2.j(gl0.a);
        gl0.i(gp0.j(..), 2.0f);
        new CustomerCenterLoadingViewKt$LoadingCardPlaceholder$1(p0, v1, p1);
        i13.E(1204625137, new CustomerCenterLoadingViewKt$LoadingCardPlaceholder$1(..), p2);
        xz5.a(b.e(..), f95.b(..), gl0.i(..), 2.0f, 0L, 1204625137, 0, 0, 0, i13.E(..), p2, 12582918, 120);
      L_83:
        p2.u();
        if (if-eqz(gp0.u(..))) goto L_90;
        new CustomerCenterLoadingViewKt$LoadingCardPlaceholder$2(p0, v1, p1, p3);
        d = new CustomerCenterLoadingViewKt$LoadingCardPlaceholder$2(..);
      L_90:
        return;
    }

    private static final void LoadingCardTitleRow-Iv8Zu3U(long p0, Fade p1, yo0 p2, int p3) {
        p2.g0(-1182560361);
        if (if-nez(-1182560361)) goto L_1f;
        p2.e(p0, v3);
        if (if-eqz(gp0.e(..))) goto L_1c;
      L_1c:
      L_1d:
      L_1f:
      L_20:
        if (if-nez(v1)) goto L_39;
        if (if-nez(v1)) goto L_2d;
        p2.f(p1);
      L_2d:
        p2.h(p1);
      L_31:
        if (if-eqz(gp0.h(..))) goto L_36;
      L_36:
      L_38:
      L_39:
        if (if-ne(16, 18)) goto L_4b;
        p2.F();
        if (if-nez(gp0.F(..))) goto L_46;
      L_46:
        p2.Y();
      L_4b:
        b.e(xu3.d, 1.0f);
        CustomerCenterConstants$Card.getTITLE_ROW_BOTTOM_PADDING-D9Ej5fM();
        qa7.U(b.e(..), 0, 0, 0, CustomerCenterConstants$Card.getTITLE_ROW_BOTTOM_PADDING-D9Ej5fM(..), 7);
        m95.a(wo.g, g26.Q, p2, 54);
        np3.F(p2);
        p2.l();
        b.d(p2, qa7.U(..));
        Object.getClass();
        p2.i0();
        if (if-eqz(S)) goto L_8b;
        p2.k(d.b);
      L_8b:
        p2.r0();
      L_8e:
        ha4.z(p2, m95.a(..), d.g);
        ha4.z(p2, gp0.l(..), d.f);
        if (if-nez(S)) goto L_ac;
        p2.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_af;
      L_ac:
        g.s(np3.F(..), p2, np3.F(..), d.j);
      L_af:
        ha4.z(p2, b.d(..), d.d);
        LoadingViewConstants.INSTANCE.getTITLE_WIDTH-D9Ej5fM();
        b.s(xu3.d, LoadingViewConstants.getTITLE_WIDTH-D9Ej5fM(..));
        LoadingViewConstants.INSTANCE.getTITLE_HEIGHT-D9Ej5fM();
        b.g(b.s(..), LoadingViewConstants.getTITLE_HEIGHT-D9Ej5fM(..));
        LoadingViewConstants.INSTANCE.getPLACEHOLDER_SHAPE();
        PlaceholderKt.placeholder-TgFrcIs(b.g(..), 1, p0, v3, LoadingViewConstants.getPLACEHOLDER_SHAPE(..), p1, 0, 0, p2, Integer.valueOf(..), 48);
        x40.a(PlaceholderKt.placeholder-TgFrcIs(..), p2, 0);
        LoadingViewConstants.INSTANCE.getBADGE_WIDTH-D9Ej5fM();
        b.s(xu3.d, LoadingViewConstants.getBADGE_WIDTH-D9Ej5fM(..));
        LoadingViewConstants.INSTANCE.getBADGE_HEIGHT-D9Ej5fM();
        b.g(b.s(..), LoadingViewConstants.getBADGE_HEIGHT-D9Ej5fM(..));
        LoadingViewConstants.INSTANCE.getBADGE_SHAPE();
        PlaceholderKt.placeholder-TgFrcIs(b.g(..), 1, p0, v3, LoadingViewConstants.getBADGE_SHAPE(..), p1, 0, 0, p2, Integer.valueOf(..), 48);
        x40.a(PlaceholderKt.placeholder-TgFrcIs(..), p2, 0);
        p2.q(1);
      L_10c:
        p2.u();
        if (if-eqz(gp0.u(..))) goto L_119;
        new CustomerCenterLoadingViewKt$LoadingCardTitleRow$2(p0, v3, p1, p3);
        d = new CustomerCenterLoadingViewKt$LoadingCardTitleRow$2(..);
      L_119:
        return;
    }

    public static final void access$LoadingButtonsPlaceholder-Iv8Zu3U(long p0, Fade p1, yo0 p2, int p3) {
        CustomerCenterLoadingViewKt.LoadingButtonsPlaceholder-Iv8Zu3U(p0, v1, p1, p2, p3);
        return;
    }

    public static final void access$LoadingCardPlaceholder-Iv8Zu3U(long p0, Fade p1, yo0 p2, int p3) {
        CustomerCenterLoadingViewKt.LoadingCardPlaceholder-Iv8Zu3U(p0, v1, p1, p2, p3);
        return;
    }

    public static final void access$LoadingCardTitleRow-Iv8Zu3U(long p0, Fade p1, yo0 p2, int p3) {
        CustomerCenterLoadingViewKt.LoadingCardTitleRow-Iv8Zu3U(p0, v1, p1, p2, p3);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.DescriptionInputState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class DescriptionInputState {
    private final String description;
    private final boolean enabled;
    private final Function1 onDescriptionChange;
    private final Function0 onSubmit;
    private final boolean showDone;

    public DescriptionInputState(String p0, Function1 p1, boolean p2, boolean p3, Function0 p4) {
        p0.getClass();
        p1.getClass();
        p4.getClass();
        new Object();
        description = p0;
        onDescriptionChange = p1;
        enabled = p2;
        showDone = p3;
        onSubmit = p4;
        return;
    }

    public DescriptionInputState(String p0, Function1 p1, boolean p2, boolean p3, Function0 p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_5;
      L_5:
        if (if-eqz(0)) goto L_c;
      L_c:
        new DescriptionInputState(p0, p1, p2, 0, DescriptionInputState$1.INSTANCE);
        return;
    }

    public static DescriptionInputState copy$default(DescriptionInputState p0, String p1, Function1 p2, boolean p3, boolean p4, Function0 p5, int p6, Object p7) {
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
        p0.copy(description, onDescriptionChange, enabled, showDone, onSubmit);
        return DescriptionInputState.copy(..);
    }

    public final String component1() {
        return description;
    }

    public final Function1 component2() {
        return onDescriptionChange;
    }

    public final boolean component3() {
        return enabled;
    }

    public final boolean component4() {
        return showDone;
    }

    public final Function0 component5() {
        return onSubmit;
    }

    public final DescriptionInputState copy(String p0, Function1 p1, boolean p2, boolean p3, Function0 p4) {
        p0.getClass();
        p1.getClass();
        p4.getClass();
        new DescriptionInputState(p0, p1, p2, p3, p4);
        return new DescriptionInputState(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(description, description);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(onDescriptionChange, onDescriptionChange);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(enabled, enabled)) goto L_29;
        return 0;
      L_29:
        if (if-eq(showDone, showDone)) goto L_30;
        return 0;
      L_30:
        Intrinsics.c(onSubmit, onSubmit);
        if (if-nez(Intrinsics.c(..))) goto L_3b;
        return 0;
      L_3b:
        return 1;
    }

    public final String getDescription() {
        return description;
    }

    public final boolean getEnabled() {
        return enabled;
    }

    public final Function1 getOnDescriptionChange() {
        return onDescriptionChange;
    }

    public final Function0 getOnSubmit() {
        return onSubmit;
    }

    public final boolean getShowDone() {
        return showDone;
    }

    public int hashCode() {
        description.hashCode();
        onDescriptionChange.hashCode();
        xp5.e(Object.hashCode(..), 31, enabled);
        xp5.e(xp5.e(..), 31, showDone);
        onSubmit.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("DescriptionInputState(description=");
        new StringBuilder(..).append(description);
        new StringBuilder(..).append(", onDescriptionChange=");
        new StringBuilder(..).append(onDescriptionChange);
        new StringBuilder(..).append(", enabled=");
        new StringBuilder(..).append(enabled);
        new StringBuilder(..).append(", showDone=");
        new StringBuilder(..).append(showDone);
        new StringBuilder(..).append(", onSubmit=");
        new StringBuilder(..).append(onSubmit);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.EmailInputState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class EmailInputState {
    private final String email;
    private final boolean enabled;
    private final Function1 onEmailChange;
    private final Function1 onFocusChanged;
    private final boolean showError;

    public EmailInputState(String p0, Function1 p1, Function1 p2, boolean p3, boolean p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        email = p0;
        onEmailChange = p1;
        onFocusChanged = p2;
        showError = p3;
        enabled = p4;
        return;
    }

    public static EmailInputState copy$default(EmailInputState p0, String p1, Function1 p2, Function1 p3, boolean p4, boolean p5, int p6, Object p7) {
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
        p0.copy(email, onEmailChange, onFocusChanged, showError, enabled);
        return EmailInputState.copy(..);
    }

    public final String component1() {
        return email;
    }

    public final Function1 component2() {
        return onEmailChange;
    }

    public final Function1 component3() {
        return onFocusChanged;
    }

    public final boolean component4() {
        return showError;
    }

    public final boolean component5() {
        return enabled;
    }

    public final EmailInputState copy(String p0, Function1 p1, Function1 p2, boolean p3, boolean p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new EmailInputState(p0, p1, p2, p3, p4);
        return new EmailInputState(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(email, email);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(onEmailChange, onEmailChange);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(onFocusChanged, onFocusChanged);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        if (if-eq(showError, showError)) goto L_34;
        return 0;
      L_34:
        if (if-eq(enabled, enabled)) goto L_3b;
        return 0;
      L_3b:
        return 1;
    }

    public final String getEmail() {
        return email;
    }

    public final boolean getEnabled() {
        return enabled;
    }

    public final Function1 getOnEmailChange() {
        return onEmailChange;
    }

    public final Function1 getOnFocusChanged() {
        return onFocusChanged;
    }

    public final boolean getShowError() {
        return showError;
    }

    public int hashCode() {
        email.hashCode();
        onEmailChange.hashCode();
        onFocusChanged.hashCode();
        xp5.e(Object.hashCode(..), 31, showError);
        Boolean.hashCode(enabled);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("EmailInputState(email=");
        new StringBuilder(..).append(email);
        new StringBuilder(..).append(", onEmailChange=");
        new StringBuilder(..).append(onEmailChange);
        new StringBuilder(..).append(", onFocusChanged=");
        new StringBuilder(..).append(onFocusChanged);
        new StringBuilder(..).append(", showError=");
        new StringBuilder(..).append(showError);
        new StringBuilder(..).append(", enabled=");
        sx2.s(new StringBuilder(..), enabled, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.FeedbackSurveyViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class FeedbackSurveyViewKt {
    public static final void FeedbackSurveyButtonsView(List p0, Function1 p1, String p2, av3 p3, yo0 p4, int p5, int p6) {
        p0.getClass();
        p1.getClass();
        p4.g0(-1555638088);
        if (if-eqz(-1555638088)) goto L_1f;
      L_1f:
        if (if-nez(-1555638088)) goto L_30;
        p4.h(p0);
        if (if-eqz(gp0.h(..))) goto L_2d;
      L_2d:
      L_2e:
      L_30:
      L_31:
        if (if-eqz(v4)) goto L_3a;
      L_3a:
        if (if-nez(v4)) goto L_49;
        p4.h(p1);
        if (if-eqz(gp0.h(..))) goto L_46;
      L_46:
      L_48:
      L_49:
        if (if-eqz(16)) goto L_50;
      L_50:
        if (if-nez(16)) goto L_60;
        p4.f(p2);
        if (if-eqz(gp0.f(..))) goto L_5d;
      L_5d:
      L_5f:
      L_60:
        if (if-eqz(128)) goto L_69;
      L_66:
      L_69:
        if (if-nez(p3)) goto L_66;
        p4.f(p3);
        if (if-eqz(gp0.f(..))) goto L_78;
      L_78:
      L_7a:
      L_7b:
        if (if-ne(1024, 1170)) goto L_8e;
        p4.F();
        if (if-nez(gp0.F(..))) goto L_88;
      L_88:
        p4.Y();
      L_8e:
        if (if-eqz(p3)) goto L_94;
      L_94:
      L_95:
        ol0.a(wo.c, g26.T, p4, 0);
        np3.F(p4);
        p4.l();
        b.d(p4, p3);
        Object.getClass();
        p4.i0();
        if (if-eqz(S)) goto L_bc;
        p4.k(d.b);
      L_bc:
        p4.r0();
      L_bf:
        ha4.z(p4, ol0.a(..), d.g);
        ha4.z(p4, gp0.l(..), d.f);
        if (if-nez(S)) goto L_dd;
        p4.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_e0;
      L_dd:
        g.s(np3.F(..), p4, np3.F(..), d.j);
      L_e0:
        ha4.z(p4, b.d(..), d.d);
        p4.e0(-1952033760);
        p0.iterator();
      L_ef:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_166;
        Iterable.iterator(..).next();
        if (if-nez(p2)) goto L_100;
      L_100:
      L_101:
        b.e(xu3.d, 1.0f);
        qa7.Q(b.e(..), 8.0f);
        p4.e0(1224801997);
        if (if-ne(1224801997, 32)) goto L_118;
      L_118:
      L_119:
        p4.h(Iterator.next(..));
        p4.Q();
        if (if-nez(0)) goto L_128;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_130;
      L_128:
        new FeedbackSurveyViewKt$FeedbackSurveyButtonsView$1$1$1$1(p1, Iterator.next(..));
        p4.o0(new FeedbackSurveyViewKt$FeedbackSurveyButtonsView$1$1$1$1(..));
      L_130:
        p4.q(0);
        new FeedbackSurveyViewKt$FeedbackSurveyButtonsView$1$1$2(p2, Iterator.next(..));
        i13.E(-611882050, new FeedbackSurveyViewKt$FeedbackSurveyButtonsView$1$1$2(..), p4);
        b.a(new FeedbackSurveyViewKt$FeedbackSurveyButtonsView$1$1$1$1(..), qa7.Q(..), 0, 0, 0, 0, 0, 0, i13.E(..), p4, 805306416, 504);
      L_166:
        p4.q(0);
        p4.q(0);
      L_16d:
        p4.u();
        if (if-eqz(gp0.u(..))) goto L_17c;
        new FeedbackSurveyViewKt$FeedbackSurveyButtonsView$2(p0, p1, p2, p3, p5, p6);
        d = new FeedbackSurveyViewKt$FeedbackSurveyButtonsView$2(..);
      L_17c:
        return;
    }

    public static final void FeedbackSurveyPreview(yo0 p0, int p1) {
        p0.g0(-1976778683);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getManagementScreen();
        if (if-eqz(CustomerCenterConfigData.getManagementScreen(..))) goto L_4a;
        CustomerCenterConfigData$Screen.getPaths();
        if (if-eqz(CustomerCenterConfigData$Screen.getPaths(..))) goto L_4a;
        Iterable.iterator();
      L_2e:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_44;
        Iterable.iterator(..).next();
        Iterator.next(..).getType();
        if (if-ne(CustomerCenterConfigData$HelpPath.getType(..), CustomerCenterConfigData$HelpPath$PathType.CANCEL)) goto L_2e;
      L_44:
        ag5.m("Collection contains no element matching the predicate.");
        return;
      L_4a:
        Iterator.next(..).getClass();
        Iterator.next(..).getFeedbackSurvey();
        Object.getClass();
        new FeedbackSurveyData(CustomerCenterConfigData$HelpPath.getFeedbackSurvey(..), FeedbackSurveyViewKt$FeedbackSurveyPreview$2.INSTANCE);
        FeedbackSurveyViewKt.FeedbackSurveyView(new FeedbackSurveyData(..), "Collection contains no element matching the predicate.", 0);
      L_5e:
        gp0.u();
        if (if-eqz(gp0.u(..))) goto L_6b;
        new FeedbackSurveyViewKt$FeedbackSurveyPreview$3(p1);
        d = new FeedbackSurveyViewKt$FeedbackSurveyPreview$3(..);
      L_6b:
        return;
    }

    public static final void FeedbackSurveyView(FeedbackSurveyData p0, yo0 p1, int p2) {
        p0.getClass();
        p1.g0(1091362999);
        if (if-nez(1091362999)) goto L_1c;
        p1.h(p0);
        if (if-eqz(gp0.h(..))) goto L_19;
      L_19:
      L_1a:
      L_1c:
      L_1d:
        if (if-ne(p2, 2)) goto L_2d;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_28;
      L_28:
        p1.Y();
      L_2d:
        p1.e0(125160704);
        p1.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_43;
        h.g(0);
        p1.o0(h.g(..));
      L_43:
        p1.q(0);
        p0.getFeedbackSurvey();
        x40.d(g26.v, 0);
        np3.F(p1);
        p1.l();
        b.d(p1, xu3.d);
        Object.getClass();
        p1.i0();
        if (if-eqz(S)) goto L_73;
        p1.k(d.b);
      L_73:
        p1.r0();
      L_76:
        ha4.z(p1, x40.d(..), d.g);
        ha4.z(p1, gp0.l(..), d.f);
        if (if-nez(S)) goto L_94;
        p1.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_97;
      L_94:
        g.s(np3.F(..), p1, np3.F(..), d.j);
      L_97:
        ha4.z(p1, b.d(..), d.d);
        CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey.getOptions();
        p1.e0(-250247028);
        p1.h(p0);
        p1.Q();
        if (if-nez(gp0.h(..))) goto L_b2;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_ba;
      L_b2:
        new FeedbackSurveyViewKt$FeedbackSurveyView$1$1$1(p0, h.g(..));
        p1.o0(new FeedbackSurveyViewKt$FeedbackSurveyView$1$1$1(..));
      L_ba:
        p1.q(0);
        FeedbackSurveyViewKt.FeedbackSurveyView$lambda$1(h.g(..));
        FeedbackSurveyViewKt.FeedbackSurveyButtonsView(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey.getOptions(..), new FeedbackSurveyViewKt$FeedbackSurveyView$1$1$1(..), FeedbackSurveyViewKt.FeedbackSurveyView$lambda$1(..), 0, p1, 0, 8);
        p1.q(1);
      L_d1:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_de;
        new FeedbackSurveyViewKt$FeedbackSurveyView$2(p0, p2);
        d = new FeedbackSurveyViewKt$FeedbackSurveyView$2(..);
      L_de:
        return;
    }

    private static final String FeedbackSurveyView$lambda$1(uy3 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final void FeedbackSurveyView$lambda$2(uy3 p0, String p1) {
        p0.setValue(p1);
        return;
    }

    public static final void access$FeedbackSurveyView$lambda$2(uy3 p0, String p1) {
        FeedbackSurveyViewKt.FeedbackSurveyView$lambda$2(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.LoadingViewConstants
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class LoadingViewConstants {
    private static final float BADGE_HEIGHT = 0.0f;
    private static final e95 BADGE_SHAPE = null;
    private static final float BADGE_WIDTH = 0.0f;
    private static final float BODY_HEIGHT = 0.0f;
    private static final float BUTTON_HEIGHT = 0.0f;
    private static final e95 BUTTON_SHAPE = null;
    public static final LoadingViewConstants INSTANCE = null;
    public static final float PLACEHOLDER_ALPHA = 0.15f;
    private static final e95 PLACEHOLDER_SHAPE;
    private static final float STORE_WIDTH;
    private static final float SUBTITLE_WIDTH;
    private static final float TITLE_HEIGHT;
    private static final float TITLE_WIDTH;

    static <clinit>() {
        new LoadingViewConstants();
        INSTANCE = new LoadingViewConstants(..);
        f95.b(4.0f);
        PLACEHOLDER_SHAPE = f95.b(..);
        TITLE_WIDTH = 180.0f;
        TITLE_HEIGHT = 20.0f;
        SUBTITLE_WIDTH = 220.0f;
        BODY_HEIGHT = 16.0f;
        STORE_WIDTH = 100.0f;
        BUTTON_HEIGHT = 48.0f;
        f95.b(24.0f);
        BUTTON_SHAPE = f95.b(..);
        BADGE_WIDTH = 60.0f;
        BADGE_HEIGHT = 22.0f;
        CustomerCenterConstants$Card.getBADGE_CORNER_SIZE-D9Ej5fM();
        f95.b(CustomerCenterConstants$Card.getBADGE_CORNER_SIZE-D9Ej5fM(..));
        BADGE_SHAPE = f95.b(..);
        return;
    }

    private LoadingViewConstants() {
        new Object();
        return;
    }

    public final float getBADGE_HEIGHT-D9Ej5fM() {
        return LoadingViewConstants.BADGE_HEIGHT;
    }

    public final e95 getBADGE_SHAPE() {
        return LoadingViewConstants.BADGE_SHAPE;
    }

    public final float getBADGE_WIDTH-D9Ej5fM() {
        return LoadingViewConstants.BADGE_WIDTH;
    }

    public final float getBODY_HEIGHT-D9Ej5fM() {
        return LoadingViewConstants.BODY_HEIGHT;
    }

    public final float getBUTTON_HEIGHT-D9Ej5fM() {
        return LoadingViewConstants.BUTTON_HEIGHT;
    }

    public final e95 getBUTTON_SHAPE() {
        return LoadingViewConstants.BUTTON_SHAPE;
    }

    public final e95 getPLACEHOLDER_SHAPE() {
        return LoadingViewConstants.PLACEHOLDER_SHAPE;
    }

    public final float getSTORE_WIDTH-D9Ej5fM() {
        return LoadingViewConstants.STORE_WIDTH;
    }

    public final float getSUBTITLE_WIDTH-D9Ej5fM() {
        return LoadingViewConstants.SUBTITLE_WIDTH;
    }

    public final float getTITLE_HEIGHT-D9Ej5fM() {
        return LoadingViewConstants.TITLE_HEIGHT;
    }

    public final float getTITLE_WIDTH-D9Ej5fM() {
        return LoadingViewConstants.TITLE_WIDTH;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ManageSubscriptionsButtonsViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class ManageSubscriptionsButtonsViewKt {
    public static final void ManageSubscriptionsButtonsView(PurchaseInformation p0, List p1, CustomerCenterConfigData$Localization p2, String p3, boolean p4, boolean p5, Function1 p6, yo0 p7, int p8, int p9) {
        p1.getClass();
        p2.getClass();
        p6.getClass();
        p7.g0(-2097060024);
        if (if-eqz(-2097060024)) goto L_27;
      L_27:
        if (if-nez(-2097060024)) goto L_36;
        p7.h(p0);
        if (if-eqz(gp0.h(..))) goto L_33;
      L_33:
      L_34:
      L_36:
      L_37:
        if (if-eqz(v6)) goto L_3e;
      L_3e:
        if (if-nez(v6)) goto L_4e;
        p7.h(p1);
        if (if-eqz(gp0.h(..))) goto L_4b;
      L_4b:
      L_4d:
      L_4e:
        if (if-eqz(16)) goto L_55;
      L_55:
        if (if-nez(16)) goto L_65;
        p7.h(p2);
        if (if-eqz(gp0.h(..))) goto L_62;
      L_62:
      L_64:
      L_65:
        if (if-eqz(128)) goto L_6c;
      L_6c:
        if (if-nez(128)) goto L_7c;
        p7.f(p3);
        if (if-eqz(gp0.f(..))) goto L_79;
      L_79:
      L_7b:
      L_7c:
        if (if-eqz(1024)) goto L_85;
      L_82:
      L_85:
        if (if-nez(p4)) goto L_82;
        p7.g(p4);
        if (if-eqz(gp0.g(..))) goto L_94;
      L_94:
      L_96:
      L_97:
        if (if-eqz(8192)) goto L_a1;
      L_9e:
      L_a1:
        if (if-nez(p5)) goto L_9e;
        p7.g(p5);
        if (if-eqz(gp0.g(..))) goto L_af;
      L_af:
      L_b1:
      L_b2:
        if (if-eqz(0x10000)) goto L_ba;
      L_ba:
        if (if-nez(0x10000)) goto L_ca;
        p7.h(p6);
        if (if-eqz(gp0.h(..))) goto L_c7;
      L_c7:
      L_c9:
      L_ca:
        if (if-ne(599187, 599186)) goto L_e2;
        p7.F();
        if (if-nez(gp0.F(..))) goto L_da;
      L_da:
        p7.Y();
      L_e2:
        if (if-eqz(p5)) goto L_e7;
      L_e7:
      L_e8:
        if (if-eqz(8192)) goto L_ed;
      L_ed:
      L_ef:
        CustomerCenterUIConstants.INSTANCE.getManagementViewHorizontalPadding-D9Ej5fM();
        qa7.S(xu3.d, CustomerCenterUIConstants.getManagementViewHorizontalPadding-D9Ej5fM(..), 0, p4);
        CustomerCenterConstants$Layout.getBUTTONS_TOP_PADDING-D9Ej5fM();
        CustomerCenterConstants$Layout.getBUTTONS_BOTTOM_PADDING-D9Ej5fM();
        qa7.U(qa7.S(..), 0, CustomerCenterConstants$Layout.getBUTTONS_TOP_PADDING-D9Ej5fM(..), 0, CustomerCenterConstants$Layout.getBUTTONS_BOTTOM_PADDING-D9Ej5fM(..), 5);
        CustomerCenterConstants$Layout.getBUTTONS_SPACING-D9Ej5fM();
        wo.g(CustomerCenterConstants$Layout.getBUTTONS_SPACING-D9Ej5fM(..));
        ol0.a(wo.g(..), g26.T, p7, 6);
        np3.F(p7);
        p7.l();
        b.d(p7, qa7.U(..));
        Object.getClass();
        p7.i0();
        if (if-eqz(S)) goto L_13d;
        p7.k(d.b);
      L_13d:
        p7.r0();
      L_140:
        ha4.z(p7, ol0.a(..), d.g);
        ha4.z(p7, gp0.l(..), d.f);
        if (if-nez(S)) goto L_15e;
        p7.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_161;
      L_15e:
        g.s(np3.F(..), p7, np3.F(..), d.j);
      L_161:
        ha4.z(p7, b.d(..), d.d);
        p7.e0(1437949818);
        PathUtils.INSTANCE.sortPathsByButtonPriority(p1);
        Iterable.iterator();
      L_176:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1db;
        Iterable.iterator(..).next();
        new CustomerCenterAction$PathButtonPressed(Iterator.next(..), p0);
        Iterator.next(..).getTitle();
        PathUtils.INSTANCE.getButtonStyleForPath(Iterator.next(..));
        new SettingsButtonConfig(0, 0, 3, 0);
        p7.e0(1763889156);
        if (if-ne(1763889156, 0x100000)) goto L_1ab;
      L_1ab:
      L_1ad:
        p7.h(new CustomerCenterAction$PathButtonPressed(..));
        p7.Q();
        if (if-nez(gp0.h(..))) goto L_1bb;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1c3;
      L_1bb:
        new ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$1$1$1(p6, new CustomerCenterAction$PathButtonPressed(..));
        p7.o0(new ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$1$1$1(..));
      L_1c3:
        p7.q(0);
        SettingsButtonKt.SettingsButton(CustomerCenterConfigData$HelpPath.getTitle(..), new ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$1$1$1(..), new SettingsButtonConfig(..), 0, PathUtils.getButtonStyleForPath(..), p7, 0, 8);
      L_1db:
        p7.q(0);
        if (if-eqz(p5)) goto L_22c;
        p7.e0(1627209368);
        p2.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.CONTACT_SUPPORT);
        new SettingsButtonConfig(0, 0, 3, 0);
        p7.e0(1437965378);
        if (if-ne(p8, 0x100000)) goto L_205;
      L_205:
      L_206:
        p7.Q();
        if (if-nez(0)) goto L_20e;
        if (if-ne(gp0.Q(..), new ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$1$1$1(..))) goto L_216;
      L_20e:
        new ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$2$1(p6);
        p7.o0(new ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$2$1(..));
      L_216:
        p7.q(0);
        SettingsButtonKt.SettingsButton(CustomerCenterConfigData$Localization.commonLocalizedString(..), new ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$2$1(..), new SettingsButtonConfig(..), 0, SettingsButtonStyle.OUTLINED, p7, 24576, 8);
        p7.q(0);
      L_22c:
        if (if-eqz(p4)) goto L_285;
        if (if-eqz(p3)) goto L_285;
        p7.e0(1627677685);
        p2.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.CONTACT_SUPPORT);
        new SettingsButtonConfig(0, 0, 3, 24576);
        p7.e0(1437980485);
        if (if-ne(1437980485, 0x100000)) goto L_255;
      L_255:
      L_256:
        if (if-ne(1, 2048)) goto L_25f;
      L_25f:
      L_260:
        p7.Q();
        if (if-nez(0)) goto L_269;
        if (if-ne(gp0.Q(..), new ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$2$1(..))) goto L_271;
      L_269:
        new ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$3$1(p6, p3);
        p7.o0(new ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$3$1(..));
      L_271:
        p7.q(0);
        SettingsButtonKt.SettingsButton(CustomerCenterConfigData$Localization.commonLocalizedString(..), new ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$3$1(..), new SettingsButtonConfig(..), 0, SettingsButtonStyle.OUTLINED, p7, 24576, 8);
        p7.q(0);
      L_285:
        p7.e0(1628084188);
        p7.q(0);
      L_290:
        p7.q(1);
      L_296:
        p7.u();
        if (if-eqz(gp0.u(..))) goto L_2a7;
        new ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$2(p0, p1, p2, p3, p4, p5, p6, p8, p9);
        d = new ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$2(..);
      L_2a7:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.NoActiveUserManagementViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class NoActiveUserManagementViewKt {
    private static final void ContentUnavailableView(String p0, String p1, av3 p2, yo0 p3, int p4, int p5) {
        p3.g0(-1625781673);
        if (if-eqz(-1625781673)) goto L_17;
      L_17:
        if (if-nez(-1625781673)) goto L_26;
        p3.f(p0);
        if (if-eqz(gp0.f(..))) goto L_23;
      L_23:
      L_24:
      L_26:
      L_27:
        if (if-eqz(v3)) goto L_2e;
      L_2e:
        if (if-nez(v3)) goto L_3e;
        p3.f(p1);
        if (if-eqz(gp0.f(..))) goto L_3b;
      L_3b:
      L_3d:
      L_3e:
        if (if-eqz(16)) goto L_47;
      L_44:
      L_47:
        if (if-nez(p2)) goto L_44;
        p3.f(p2);
        if (if-eqz(gp0.f(..))) goto L_56;
      L_56:
      L_58:
      L_59:
        if (if-ne(128, 146)) goto L_6b;
        p3.F();
        if (if-nez(gp0.F(..))) goto L_66;
      L_66:
        p3.Y();
      L_69:
      L_6b:
        if (if-eqz(p2)) goto L_70;
      L_70:
        CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM();
        f95.b(CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM(..));
        p3.j(gl0.a);
        gl0.i(gp0.j(..), 2.0f);
        p3.j(gl0.a);
        new NoActiveUserManagementViewKt$ContentUnavailableView$1(p0, p1);
        i13.E(-805166926, new NoActiveUserManagementViewKt$ContentUnavailableView$1(..), p3);
        xz5.a(xu3.d, f95.b(..), gl0.i(..), 2.0f, q, v10, 0, 0, 0, i13.E(..), p3, v16, 112);
      L_ad:
        p3.u();
        if (if-eqz(gp0.u(..))) goto L_bc;
        new NoActiveUserManagementViewKt$ContentUnavailableView$2(p0, p1, 0xc00000, p4, p5);
        d = new NoActiveUserManagementViewKt$ContentUnavailableView$2(..);
      L_bc:
        return;
    }

    public static final void NoActiveUserManagementView(CustomerCenterConfigData$Screen p0, String p1, CustomerCenterConfigData$Appearance p2, CustomerCenterConfigData$Localization p3, CustomerCenterConfigData$Support$SupportTickets p4, Offering p5, VirtualCurrencies p6, Function1 p7, yo0 p8, int p9, int p10) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p7.getClass();
        p8.g0(303819697);
        if (if-eqz(303819697)) goto L_2c;
      L_2c:
        if (if-nez(303819697)) goto L_3b;
        p8.h(p0);
        if (if-eqz(gp0.h(..))) goto L_38;
      L_38:
      L_39:
      L_3b:
      L_3c:
        if (if-eqz(v3)) goto L_45;
      L_45:
        if (if-nez(v3)) goto L_57;
        p8.f(p1);
        if (if-eqz(gp0.f(..))) goto L_54;
      L_54:
      L_56:
      L_57:
        if (if-eqz(16)) goto L_60;
      L_5d:
      L_60:
        if (if-nez(p2)) goto L_5d;
        p8.h(p2);
        if (if-eqz(gp0.h(..))) goto L_6f;
      L_6f:
      L_71:
      L_72:
        if (if-eqz(128)) goto L_79;
      L_79:
        if (if-nez(128)) goto L_89;
        p8.h(p3);
        if (if-eqz(gp0.h(..))) goto L_86;
      L_86:
      L_88:
      L_89:
        if (if-eqz(1024)) goto L_92;
      L_92:
        if (if-nez(1024)) goto L_a4;
        p8.h(p4);
        if (if-eqz(gp0.h(..))) goto L_a1;
      L_a1:
      L_a3:
      L_a4:
        if (if-eqz(8192)) goto L_ac;
      L_ac:
        if (if-nez(8192)) goto L_bc;
        p8.h(p5);
        if (if-eqz(gp0.h(..))) goto L_b9;
      L_b9:
      L_bb:
      L_bc:
        if (if-eqz(0x10000)) goto L_c6;
      L_c3:
      L_c6:
        if (if-nez(p6)) goto L_c3;
        p8.h(p6);
        if (if-eqz(gp0.h(..))) goto L_d4;
      L_d4:
      L_d6:
      L_d7:
        if (if-eqz(0x80000)) goto L_e1;
      L_de:
      L_e1:
        if (if-nez(0x80000)) goto L_de;
        p8.h(p7);
        if (if-eqz(gp0.h(..))) goto L_ee;
      L_ee:
      L_f0:
      L_f2:
        if (if-ne(4793491, 4793490)) goto L_108;
        p8.F();
        if (if-nez(gp0.F(..))) goto L_103;
      L_103:
        p8.Y();
      L_108:
        if (if-eqz(0x10000)) goto L_10b;
      L_10b:
        ol0.a(wo.c, g26.U, p8, 48);
        np3.F(p8);
        p8.l();
        b.d(p8, xu3.d);
        Object.getClass();
        p8.i0();
        if (if-eqz(S)) goto L_135;
        p8.k(d.b);
      L_135:
        p8.r0();
      L_138:
        ha4.z(p8, ol0.a(..), d.g);
        ha4.z(p8, gp0.l(..), d.f);
        if (if-nez(S)) goto L_156;
        p8.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_159;
      L_156:
        g.s(np3.F(..), p8, np3.F(..), d.j);
      L_159:
        ha4.z(p8, b.d(..), d.d);
        p0.getTitle();
        p0.getSubtitle();
        CustomerCenterUIConstants.INSTANCE.getManagementViewHorizontalPadding-D9Ej5fM();
        CustomerCenterUIConstants.INSTANCE.getManagementViewHorizontalPadding-D9Ej5fM();
        CustomerCenterUIConstants.INSTANCE.getManagementViewHorizontalPadding-D9Ej5fM();
        qa7.U(xu3.d, CustomerCenterUIConstants.getManagementViewHorizontalPadding-D9Ej5fM(..), CustomerCenterUIConstants.getManagementViewHorizontalPadding-D9Ej5fM(..), CustomerCenterUIConstants.getManagementViewHorizontalPadding-D9Ej5fM(..), 0, 8);
        NoActiveUserManagementViewKt.ContentUnavailableView(CustomerCenterConfigData$Screen.getTitle(..), CustomerCenterConfigData$Screen.getSubtitle(..), qa7.U(..), p8, 0, 0);
        p8.e0(-1999749722);
        if (if-nez(p5)) goto L_199;
      L_199:
        ScreenOfferingExtensionsKt.resolveButtonText(p0, p3);
        CustomerCenterUIConstants.INSTANCE.getManagementViewHorizontalPadding-D9Ej5fM();
        CustomerCenterUIConstants.INSTANCE.getManagementViewHorizontalPadding-D9Ej5fM();
        CustomerCenterUIConstants.INSTANCE.getManagementViewHorizontalPadding-D9Ej5fM();
        qa7.U(xu3.d, CustomerCenterUIConstants.getManagementViewHorizontalPadding-D9Ej5fM(..), CustomerCenterUIConstants.getManagementViewHorizontalPadding-D9Ej5fM(..), CustomerCenterUIConstants.getManagementViewHorizontalPadding-D9Ej5fM(..), 0, 8);
        new SettingsButtonConfig(0, 0, 3, 0);
        p8.e0(-1739883336);
        if (if-ne(0x1c00000, 0x800000)) goto L_1ce;
      L_1ce:
      L_1cf:
        p8.Q();
        if (if-nez(0)) goto L_1d9;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1e1;
      L_1d9:
        new NoActiveUserManagementViewKt$NoActiveUserManagementView$1$1$1$1(p7);
        p8.o0(new NoActiveUserManagementViewKt$NoActiveUserManagementView$1$1$1$1(..));
      L_1e1:
        p8.q(0);
        SettingsButtonKt.SettingsButton(ScreenOfferingExtensionsKt.resolveButtonText(..), new NoActiveUserManagementViewKt$NoActiveUserManagementView$1$1$1$1(..), new SettingsButtonConfig(..), qa7.U(..), SettingsButtonStyle.FILLED, p8, 24576, 0);
      L_1f4:
        p8.q(0);
        p8.e0(-1999731484);
        if (if-nez(0)) goto L_203;
      L_203:
        p8.e0(-1999730936);
        0.getAll();
        VirtualCurrencies.getAll(..).isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_249;
        CustomerCenterUIConstants.INSTANCE.getManagementViewHorizontalPadding-D9Ej5fM();
        CustomerCenterUIConstants.INSTANCE.getManagementViewHorizontalPadding-D9Ej5fM();
        CustomerCenterUIConstants.INSTANCE.getManagementViewHorizontalPadding-D9Ej5fM();
        qa7.U(xu3.d, CustomerCenterUIConstants.getManagementViewHorizontalPadding-D9Ej5fM(..), CustomerCenterUIConstants.getManagementViewHorizontalPadding-D9Ej5fM(..), CustomerCenterUIConstants.getManagementViewHorizontalPadding-D9Ej5fM(..), 0, 8);
        VirtualCurrenciesListViewKt.VirtualCurrenciesListView(0, p2, p3, p7, qa7.U(..), p8, new NoActiveUserManagementViewKt$NoActiveUserManagementView$1$1$1$1(..), 0);
      L_249:
      L_24c:
        p8.q(p7);
      L_24f:
        p8.q(p7);
        p0.getPaths();
        p4.getAllowCreation();
        if (if-eqz(CustomerCenterConfigData$Support$SupportTickets.getAllowCreation(..))) goto L_264;
        p4.allowsNonActiveCustomers();
        if (if-eqz(CustomerCenterConfigData$Support$SupportTickets.allowsNonActiveCustomers(..))) goto L_264;
      L_264:
      L_265:
        ManageSubscriptionsButtonsViewKt.ManageSubscriptionsButtonsView(0, CustomerCenterConfigData$Screen.getPaths(..), p3, p1, 1, p7, p7, p8, p7, 0);
        p8.q(1);
      L_287:
        p8.u();
        if (if-eqz(gp0.u(..))) goto L_2a3;
        new NoActiveUserManagementViewKt$NoActiveUserManagementView$2(p0, p1, p2, p3, p4, p5, qa7.U(..), p7, p9, p10);
        d = new NoActiveUserManagementViewKt$NoActiveUserManagementView$2(..);
      L_2a3:
        return;
    }

    private static final void NoActiveUserManagementView_Preview(yo0 p0, int p1) {
        p0.g0(109169625);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getScreens();
        Map.get(CustomerCenterConfigData$Screen$ScreenType.NO_ACTIVE);
        Map.get(..).getClass();
        new NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$1(Map.get(..), CustomerCenterConfigTestData.customerCenterData$default(..));
        i13.E(403847802, new NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$1(..), p0);
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(i13.E(..), p0, 6);
      L_3d:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_4a;
        new NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$2(p1);
        d = new NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$2(..);
      L_4a:
        return;
    }

    private static final void NoActiveUserManagementView_WithVCs_Preview(yo0 p0, int p1) {
        p0.g0(-1469396296);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getScreens();
        Map.get(CustomerCenterConfigData$Screen$ScreenType.NO_ACTIVE);
        Map.get(..).getClass();
        new NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$1(Map.get(..), CustomerCenterConfigTestData.customerCenterData$default(..));
        i13.E(-793311143, new NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$1(..), p0);
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(i13.E(..), p0, 6);
      L_3d:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_4a;
        new NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$2(p1);
        d = new NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$2(..);
      L_4a:
        return;
    }

    public static final void access$ContentUnavailableView(String p0, String p1, av3 p2, yo0 p3, int p4, int p5) {
        NoActiveUserManagementViewKt.ContentUnavailableView(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final void access$NoActiveUserManagementView_Preview(yo0 p0, int p1) {
        NoActiveUserManagementViewKt.NoActiveUserManagementView_Preview(p0, p1);
        return;
    }

    public static final void access$NoActiveUserManagementView_WithVCs_Preview(yo0 p0, int p1) {
        NoActiveUserManagementViewKt.NoActiveUserManagementView_WithVCs_Preview(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PromotionalOfferScreenKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class PromotionalOfferScreenKt {
    public static final void PromotionalOfferScreen(PromotionalOfferData p0, CustomerCenterConfigData$Appearance p1, CustomerCenterConfigData$Localization p2, Function1 p3, Function0 p4, av3 p5, yo0 p6, int p7, int p8) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p6.g0(-828652641);
        if (if-eqz(-828652641)) goto L_2d;
      L_2d:
        if (if-nez(-828652641)) goto L_3c;
        p6.h(p0);
        if (if-eqz(gp0.h(..))) goto L_39;
      L_39:
      L_3a:
      L_3c:
      L_3d:
        if (if-eqz(v8)) goto L_44;
      L_44:
        if (if-nez(v8)) goto L_54;
        p6.h(p1);
        if (if-eqz(gp0.h(..))) goto L_51;
      L_51:
      L_53:
      L_54:
        if (if-eqz(16)) goto L_5b;
      L_5b:
        if (if-nez(16)) goto L_6b;
        p6.h(p2);
        if (if-eqz(gp0.h(..))) goto L_68;
      L_68:
      L_6a:
      L_6b:
        if (if-eqz(128)) goto L_72;
      L_72:
        if (if-nez(128)) goto L_82;
        p6.h(p3);
        if (if-eqz(gp0.h(..))) goto L_7f;
      L_7f:
      L_81:
      L_82:
        if (if-eqz(1024)) goto L_89;
      L_89:
        if (if-nez(1024)) goto L_99;
        p6.h(p4);
        if (if-eqz(gp0.h(..))) goto L_96;
      L_96:
      L_98:
      L_99:
        if (if-eqz(8192)) goto L_a3;
      L_a0:
      L_a3:
        if (if-nez(p5)) goto L_a0;
        p6.f(p5);
        if (if-eqz(gp0.f(..))) goto L_b1;
      L_b1:
      L_b3:
      L_b4:
        if (if-ne(74899, 74898)) goto L_cb;
        p6.F();
        if (if-nez(gp0.F(..))) goto L_c4;
      L_c4:
        p6.Y();
      L_cb:
        if (if-eqz(8192)) goto L_d1;
      L_d1:
      L_d2:
        ls2.z(p6);
        CustomerCenterConfigDataExtensionsKt.getColorForTheme(p4, ls2.z(..), PromotionalOfferScreenKt$PromotionalOfferScreen$textColor$1.INSTANCE);
        CustomerCenterConfigDataExtensionsKt.getColorForTheme(p4, ls2.z(..), PromotionalOfferScreenKt$PromotionalOfferScreen$buttonBackgroundColor$1.INSTANCE);
        CustomerCenterConfigDataExtensionsKt.getColorForTheme(p4, ls2.z(..), PromotionalOfferScreenKt$PromotionalOfferScreen$buttonTextColor$1.INSTANCE);
        p5.then(b.c);
        qa7.S(av3.then(..), 24.0f, 0, p5);
        ol0.a(wo.c, g26.U, p6, 48);
        np3.F(p6);
        p6.l();
        b.d(p6, qa7.S(..));
        Object.getClass();
        p6.i0();
        if (if-eqz(S)) goto L_11f;
        p6.k(d.b);
      L_11f:
        p6.r0();
      L_122:
        ha4.z(p6, ol0.a(..), d.g);
        ha4.z(p6, gp0.l(..), d.f);
        if (if-nez(S)) goto L_140;
        p6.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_143;
      L_140:
        g.s(np3.F(..), p6, np3.F(..), d.j);
      L_143:
        ha4.z(p6, b.d(..), d.d);
        qa7.U(xu3.d, 0, 48.0f, 0, 16.0f, 5);
        b.o(qa7.U(..), 100.0f);
        AppIconKt.AppIcon(b.o(..), p6, 6, 0);
        p0.getConfiguredPromotionalOffer();
        CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer.getTitle();
        p6.j(fh6.a);
        p6.e0(-432614530);
        if (if-nez(CustomerCenterConfigDataExtensionsKt.getColorForTheme(..))) goto L_18b;
        p6.j(gl0.a);
      L_189:
      L_18b:
      L_190:
        p6.q(0);
        qa7.U(xu3.d, 0, 16.0f, 0, 0, 13);
        h76.b(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer.getTitle(..), qa7.U(..), a, 0, 0L, CustomerCenterConfigDataExtensionsKt.getColorForTheme(..), 0, 0L, CustomerCenterConfigDataExtensionsKt.getColorForTheme(..), 0, 0L, 13, 0, 0, 0, 0);
        p0.getConfiguredPromotionalOffer();
        CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer.getSubtitle();
        p6.j(fh6.a);
        p6.e0(-432605442);
        if (if-nez(CustomerCenterConfigDataExtensionsKt.getColorForTheme(..))) goto L_20a;
        p6.j(gl0.a);
      L_207:
      L_20a:
      L_20d:
        p6.q(0);
        qa7.U(xu3.d, 0, 16.0f, 0, 0, 13);
        h76.b(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer.getSubtitle(..), qa7.U(..), o, 0, 0L, CustomerCenterConfigDataExtensionsKt.getColorForTheme(..), 0, 0L, 16.0f, 0, 0L, 13, 0, 0, 0, 0);
        ColumnScopeInstance.a.c(xu3.d, 1.0f, 1);
        nf4.b(p6, ColumnScopeInstance.c(..));
        p6.e0(-432598884);
        if (if-ne(-432598884, 2048)) goto L_25b;
      L_25b:
      L_25c:
        p6.h(p0);
        p6.Q();
        if (if-nez(gp0.h(..))) goto L_26b;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_273;
      L_26b:
        new PromotionalOfferScreenKt$PromotionalOfferScreen$1$1$1(p3, p0);
        p6.o0(new PromotionalOfferScreenKt$PromotionalOfferScreen$1$1$1(..));
      L_273:
        p6.q(0);
        b.e(xu3.d, 1.0f);
        qa7.U(b.e(..), 0, 0, 0, 16.0f, 7);
        p6.e0(-432590203);
        if (if-nez(CustomerCenterConfigDataExtensionsKt.getColorForTheme(..))) goto L_2a1;
        p6.j(gl0.a);
      L_29f:
      L_2a1:
      L_2a4:
        p6.q(0);
        p6.e0(-432587295);
        if (if-nez(CustomerCenterConfigDataExtensionsKt.getColorForTheme(..))) goto L_2ba;
        p6.j(gl0.a);
      L_2ba:
      L_2bc:
        p6.q(0);
        i80.a(a, a, a, 0, p6, 12);
        new PromotionalOfferScreenKt$PromotionalOfferScreen$1$2(p0);
        i13.E(71715577, new PromotionalOfferScreenKt$PromotionalOfferScreen$1$2(..), p6);
        b.a(new PromotionalOfferScreenKt$PromotionalOfferScreen$1$1$1(..), qa7.U(..), 0, 0, i80.a(..), 0, 0, 0, i13.E(..), p6, 805306416, 492);
        p6.e0(-432577958);
        if (if-ne(p7, 16384)) goto L_302;
      L_302:
      L_303:
        p6.Q();
        if (if-nez(0)) goto L_30f;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_30c;
      L_30c:
      L_30f:
        new PromotionalOfferScreenKt$PromotionalOfferScreen$1$3$1(p4);
        p6.o0(new PromotionalOfferScreenKt$PromotionalOfferScreen$1$3$1(..));
      L_319:
        p6.q(0);
        b.e(xu3.d, 1.0f);
        qa7.U(b.e(..), 0, 0, 0, 16.0f, 7);
        new PromotionalOfferScreenKt$PromotionalOfferScreen$1$4(p2);
        i13.E(-257431476, new PromotionalOfferScreenKt$PromotionalOfferScreen$1$4(..), p6);
        b.i(new PromotionalOfferScreenKt$PromotionalOfferScreen$1$3$1(..), qa7.U(..), 0, 0, 0, 0, i13.E(..), p6, 805306416, 508);
        p6.q(1);
      L_354:
        p6.u();
        if (if-eqz(gp0.u(..))) goto L_368;
        new PromotionalOfferScreenKt$PromotionalOfferScreen$2(p0, p1, p2, p3, p4, p5, p7, p8);
        d = new PromotionalOfferScreenKt$PromotionalOfferScreen$2(..);
      L_368:
        return;
    }

    public static final void PromotionalOfferViewPreview(yo0 p0, int p1) {
        p0.g0(-552832253);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getManagementScreen();
        if (if-eqz(CustomerCenterConfigData.getManagementScreen(..))) goto L_4e;
        CustomerCenterConfigData$Screen.getPaths();
        if (if-eqz(CustomerCenterConfigData$Screen.getPaths(..))) goto L_4e;
        Iterable.iterator();
      L_33:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_48;
        Iterable.iterator(..).next();
        Iterator.next(..).getType();
        if (if-ne(CustomerCenterConfigData$HelpPath.getType(..), CustomerCenterConfigData$HelpPath$PathType.REFUND_REQUEST)) goto L_33;
      L_48:
        ag5.m("Collection contains no element matching the predicate.");
        return;
      L_4e:
      L_4f:
        0.getClass();
        0.getPromotionalOffer();
        Object.getClass();
        PreviewDataCreatorsKt.previewSubscriptionOption$default("rc-cancel-offer", "monthly", 0, 0, 0, 0, 60, 0);
        new CustomerCenterConfigData$HelpPath("1", "Check for previous purchases", CustomerCenterConfigData$HelpPath$PathType.MISSING_PURCHASE, 0, 0, 0, 0, 0, 248, 0);
        new PromotionalOfferData(CustomerCenterConfigData$HelpPath.getPromotionalOffer(..), PreviewDataCreatorsKt.previewSubscriptionOption$default(..), new CustomerCenterConfigData$HelpPath(..), "1 month for $7.99, then $9.99/mth");
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getAppearance();
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getLocalization();
        PromotionalOfferScreenKt.PromotionalOfferScreen(new PromotionalOfferData(..), CustomerCenterConfigData.getAppearance(..), CustomerCenterConfigData.getLocalization(..), PromotionalOfferScreenKt$PromotionalOfferViewPreview$1.INSTANCE, PromotionalOfferScreenKt$PromotionalOfferViewPreview$2.INSTANCE, 0, p0, 27648, 32);
      L_a1:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_ae;
        new PromotionalOfferScreenKt$PromotionalOfferViewPreview$3("Collection contains no element matching the predicate.");
        d = new PromotionalOfferScreenKt$PromotionalOfferViewPreview$3(..);
      L_ae:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PurchaseInformationCardViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class PurchaseInformationCardViewKt {
    public static final void PurchaseInformationCardView(PurchaseInformation p0, CustomerCenterConfigData$Localization p1, av3 p2, ButtonPosition p3, boolean p4, Function0 p5, yo0 p6, int p7, int p8) {
        p0.getClass();
        p1.getClass();
        p6.g0(-101507274);
        if (if-eqz(-101507274)) goto L_21;
      L_21:
        if (if-nez(-101507274)) goto L_30;
        p6.h(p0);
        if (if-eqz(gp0.h(..))) goto L_2d;
      L_2d:
      L_2e:
      L_30:
      L_31:
        if (if-eqz(v8)) goto L_38;
      L_38:
        if (if-nez(v8)) goto L_48;
        p6.h(p1);
        if (if-eqz(gp0.h(..))) goto L_45;
      L_45:
      L_47:
      L_48:
        if (if-eqz(16)) goto L_51;
      L_4e:
      L_51:
        if (if-nez(p2)) goto L_4e;
        p6.f(p2);
        if (if-eqz(gp0.f(..))) goto L_60;
      L_60:
      L_62:
      L_63:
        if (if-eqz(128)) goto L_6c;
      L_69:
      L_6c:
        if (if-nez(p3)) goto L_69;
        p6.f(p3);
        if (if-eqz(gp0.f(..))) goto L_7b;
      L_7b:
      L_7d:
      L_7e:
        if (if-eqz(1024)) goto L_87;
      L_84:
      L_87:
        if (if-nez(p4)) goto L_84;
        p6.g(p4);
        if (if-eqz(gp0.g(..))) goto L_96;
      L_96:
      L_98:
      L_99:
        if (if-eqz(8192)) goto L_a1;
      L_a1:
        if (if-nez(8192)) goto L_b1;
        p6.h(p5);
        if (if-eqz(gp0.h(..))) goto L_ae;
      L_ae:
      L_b0:
      L_b1:
        if (if-ne(74899, 74898)) goto L_cb;
        p6.F();
        if (if-nez(gp0.F(..))) goto L_c1;
      L_c1:
        p6.Y();
      L_cb:
        if (if-eqz(16)) goto L_d0;
      L_d0:
      L_d1:
        if (if-eqz(128)) goto L_d8;
      L_d8:
      L_da:
        if (if-eqz(1024)) goto L_de;
      L_de:
      L_df:
        p3.ordinal();
        if (if-eq(PurchaseInformationCardViewKt$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_12e;
        if (if-eq(PurchaseInformationCardViewKt$WhenMappings.$EnumSwitchMapping$0, p3)) goto L_117;
        if (if-eq(PurchaseInformationCardViewKt$WhenMappings.$EnumSwitchMapping$0, 3)) goto L_100;
        if (if-ne(PurchaseInformationCardViewKt$WhenMappings.$EnumSwitchMapping$0, p4)) goto L_fc;
        CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM();
        f95.b(CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM(..));
      L_fc:
        ra0.d();
        return;
      L_100:
        CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM();
        CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM();
        CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM();
        CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM();
        f95.c(CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM(..), CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM(..), CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM(..), CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM(..));
      L_117:
        CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM();
        CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM();
        CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM();
        CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM();
        f95.c(CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM(..), CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM(..), CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM(..), CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM(..));
      L_12e:
        CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM();
        f95.b(CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM(..));
      L_138:
        p6.j(gl0.a);
        gl0.i(gp0.j(..), 2.0f);
        p6.j(gl0.a);
        new PurchaseInformationCardViewKt$PurchaseInformationCardView$1(p5, p0, p1, p4);
        i13.E(-63636015, new PurchaseInformationCardViewKt$PurchaseInformationCardView$1(..), p6);
        xz5.a(p2, f95.b(..), gl0.i(..), 2.0f, q, p4, 0, 0, 0, i13.E(..), p6, v19, 112);
      L_173:
        p6.u();
        if (if-eqz(gp0.u(..))) goto L_182;
        new PurchaseInformationCardViewKt$PurchaseInformationCardView$2(p0, p1, p2, p3, p4, p5, p7, p8);
        d = new PurchaseInformationCardViewKt$PurchaseInformationCardView$2(..);
      L_182:
        return;
    }

    private static final void PurchaseInformationCardView_Preview(PurchaseInformation p0, yo0 p1, int p2) {
        p1.g0(-1729898988);
        if (if-nez(-1729898988)) goto L_18;
        p1.h(p0);
        if (if-eqz(gp0.h(..))) goto L_15;
      L_15:
      L_16:
      L_18:
      L_19:
        if (if-ne(p2, 2)) goto L_28;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_24;
      L_24:
        p1.Y();
      L_28:
        new PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$1(p0);
        i13.E(832472595, new PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$1(..), p1);
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(i13.E(..), p1, 6);
      L_38:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_45;
        new PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$2(p0, p2);
        d = new PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$2(..);
      L_45:
        return;
    }

    private static final void PurchaseInformationCardView_Preview_Scale2(PurchaseInformation p0, yo0 p1, int p2) {
        p1.g0(-1576933981);
        if (if-nez(-1576933981)) goto L_18;
        p1.h(p0);
        if (if-eqz(gp0.h(..))) goto L_15;
      L_15:
      L_16:
      L_18:
      L_19:
        if (if-ne(p2, 2)) goto L_28;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_24;
      L_24:
        p1.Y();
      L_28:
        new PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$1(p0);
        i13.E(184551620, new PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$1(..), p1);
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(i13.E(..), p1, 6);
      L_38:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_45;
        new PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$2(p0, p2);
        d = new PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$2(..);
      L_45:
        return;
    }

    public static final void access$PurchaseInformationCardView_Preview(PurchaseInformation p0, yo0 p1, int p2) {
        PurchaseInformationCardViewKt.PurchaseInformationCardView_Preview(p0, p1, p2);
        return;
    }

    public static final void access$PurchaseInformationCardView_Preview_Scale2(PurchaseInformation p0, yo0 p1, int p2) {
        PurchaseInformationCardViewKt.PurchaseInformationCardView_Preview_Scale2(p0, p1, p2);
        return;
    }

    public static final String access$getStoreText(Store p0, CustomerCenterConfigData$Localization p1) {
        PurchaseInformationCardViewKt.getStoreText(p0, p1);
        return PurchaseInformationCardViewKt.getStoreText(..);
    }

    public static final String access$getSubtitle(PurchaseInformation p0, CustomerCenterConfigData$Localization p1) {
        PurchaseInformationCardViewKt.getSubtitle(p0, p1);
        return PurchaseInformationCardViewKt.getSubtitle(..);
    }

    private static final String getPrice(PurchaseInformation p0, CustomerCenterConfigData$Localization p1) {
        p0.getPricePaid();
        if (if-eqz(v1)) goto L_13;
        p0.getPricePaid();
        PurchaseInformation.getPricePaid(..).getPrice();
        return PriceDetails$Paid.getPrice(..);
      L_13:
        Intrinsics.c(PurchaseInformation.getPricePaid(..), PriceDetails$Free.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_22;
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.FREE);
        return CustomerCenterConfigData$Localization.commonLocalizedString(..);
      L_22:
        Intrinsics.c(PurchaseInformation.getPricePaid(..), PriceDetails$Unknown.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_2c;
        return 0;
      L_2c:
        ra0.d();
        return 0;
    }

    private static final String getStoreText(Store p0, CustomerCenterConfigData$Localization p1) {
        p0.ordinal();
        ra0.d();
        return 0;
      L_2a:
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.APP_STORE);
        return CustomerCenterConfigData$Localization.commonLocalizedString(..);
    }

    private static final String getSubtitle(PurchaseInformation p0, CustomerCenterConfigData$Localization p1) {
        p0.getExpirationOrRenewal();
        if (if-eqz(v1)) goto L_17;
        p0.getExpirationOrRenewal();
        ExpirationOrRenewal$Expiration.getDate();
        p0.expirationString(ExpirationOrRenewal$Expiration.getDate(..), p1);
        return PurchaseInformation.expirationString(..);
      L_17:
        if (if-eqz(v1)) goto L_2a;
        PurchaseInformation.getExpirationOrRenewal();
        ExpirationOrRenewal$Renewal.getDate();
        PurchaseInformation.renewalString(ExpirationOrRenewal$Renewal.getDate(..), p1);
        return PurchaseInformation.renewalString(..);
      L_2a:
        if (if-nez(ExpirationOrRenewal$Renewal.getDate(..))) goto L_31;
        PurchaseInformationCardViewKt.getPrice(PurchaseInformation.renewalString(..), p1);
        return PurchaseInformationCardViewKt.getPrice(..);
      L_31:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PurchaseInformationProvider
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PurchaseInformationProvider {
    private final Sequence values;

    public PurchaseInformationProvider() {
        new Object();
        CustomerCenterConfigTestData.getPurchaseInformationMonthlyRenewing();
        CustomerCenterConfigTestData.getPurchaseInformationYearlyExpiring();
        CustomerCenterConfigTestData.getPurchaseInformationYearlyExpired();
        CustomerCenterConfigTestData.getPurchaseInformationFreeTrial();
        CustomerCenterConfigTestData.getPurchaseInformationPromotional();
        CustomerCenterConfigTestData.getPurchaseInformationLifetime();
        CustomerCenterConfigTestData.getPurchaseInformationMonthlyRenewing();
        PurchaseInformation.copy$default(CustomerCenterConfigTestData.getPurchaseInformationMonthlyRenewing(..), "Monthly long subscription name that overflows", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2046, 0);
        yp.r(v0);
        values = yp.r(..);
        return;
    }

    public int getCount() {
        vs4.getCount();
        return vs4.getCount(..);
    }

    public String getDisplayName(int p0) {
        return 0;
    }

    public Sequence getValues() {
        return values;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PurchaseStatus
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PurchaseStatus extends Enum {
    private static final PurchaseStatus[] $VALUES;
    public static final PurchaseStatus ACTIVE;
    public static final PurchaseStatus CANCELLED;
    public static final PurchaseStatus EXPIRED;
    public static final PurchaseStatus FREE_TRIAL;
    public static final PurchaseStatus FREE_TRIAL_CANCELLED;
    public static final PurchaseStatus LIFETIME;
    public static final PurchaseStatus NONE;

    private static final PurchaseStatus[] $values() {
        return v0;
    }

    static <clinit>() {
        new PurchaseStatus("EXPIRED", 0);
        EXPIRED = new PurchaseStatus(..);
        new PurchaseStatus("FREE_TRIAL_CANCELLED", 1);
        FREE_TRIAL_CANCELLED = new PurchaseStatus(..);
        new PurchaseStatus("CANCELLED", 2);
        CANCELLED = new PurchaseStatus(..);
        new PurchaseStatus("FREE_TRIAL", 3);
        FREE_TRIAL = new PurchaseStatus(..);
        new PurchaseStatus("LIFETIME", 4);
        LIFETIME = new PurchaseStatus(..);
        new PurchaseStatus("ACTIVE", 5);
        ACTIVE = new PurchaseStatus(..);
        new PurchaseStatus("NONE", 6);
        NONE = new PurchaseStatus(..);
        PurchaseStatus.$values();
        $VALUES = PurchaseStatus.$values(..);
        return;
    }

    private PurchaseStatus(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static PurchaseStatus valueOf(String p0) {
        Enum.valueOf(PurchaseStatus.class, p0);
        return Enum.valueOf(..);
    }

    public static PurchaseStatus[] values() {
        PurchaseStatus.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PurchaseStatusBadgeKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class PurchaseStatusBadgeKt {
    public static final void PurchaseStatusBadge(PurchaseInformation p0, CustomerCenterConfigData$Localization p1, yo0 p2, int p3) {
        p0.getClass();
        p1.getClass();
        p2.g0(256749794);
        if (if-nez(256749794)) goto L_25;
        p2.h(p0);
        if (if-eqz(gp0.h(..))) goto L_22;
      L_22:
      L_23:
      L_25:
      L_26:
        if (if-nez(v4)) goto L_36;
        p2.h(p1);
        if (if-eqz(gp0.h(..))) goto L_33;
      L_33:
      L_35:
      L_36:
        if (if-ne(16, 18)) goto L_47;
        p2.F();
        if (if-nez(gp0.F(..))) goto L_43;
      L_43:
        p2.Y();
      L_47:
        PurchaseStatusBadgeKt.determinePurchaseStatus(p0);
        PurchaseStatusBadgeKt.getBadgeInfo(PurchaseStatusBadgeKt.determinePurchaseStatus(..), p1, p2, p3);
        BadgeInfo.getText();
        if (if-eqz(BadgeInfo.getText(..))) goto L_98;
        BadgeInfo.getColor-QN2ZGVo();
        if (if-nez(BadgeInfo.getColor-QN2ZGVo(..))) goto L_5e;
      L_5e:
        CustomerCenterConstants$Card.getBADGE_CORNER_SIZE-D9Ej5fM();
        f95.b(CustomerCenterConstants$Card.getBADGE_CORNER_SIZE-D9Ej5fM(..));
        BadgeInfo.getColor-QN2ZGVo();
        BadgeInfo.getBorder();
        new PurchaseStatusBadgeKt$PurchaseStatusBadge$2(PurchaseStatusBadgeKt.getBadgeInfo(..));
        i13.E(1077364541, new PurchaseStatusBadgeKt$PurchaseStatusBadge$2(..), p2);
        xz5.a(0, f95.b(..), a, v6, 0L, v8, 0, 0, BadgeInfo.getBorder(..), i13.E(..), p2, 0xc00000, 57);
      L_8a:
        p2.u();
        if (if-eqz(gp0.u(..))) goto L_a5;
        new PurchaseStatusBadgeKt$PurchaseStatusBadge$3(p0, p1, p3);
        d = new PurchaseStatusBadgeKt$PurchaseStatusBadge$3(..);
        return;
      L_98:
        p2.u();
        if (if-eqz(gp0.u(..))) goto L_a5;
        new PurchaseStatusBadgeKt$PurchaseStatusBadge$1(p0, p1, p3);
        d = new PurchaseStatusBadgeKt$PurchaseStatusBadge$1(..);
      L_a5:
        return;
    }

    private static final PurchaseStatus determinePurchaseStatus(PurchaseInformation p0) {
        p0.isExpired();
        if (if-eqz(PurchaseInformation.isExpired(..))) goto L_9;
        return PurchaseStatus.EXPIRED;
      L_9:
        PurchaseStatus.EXPIRED.isCancelled();
        if (if-eqz(PurchaseInformation.isCancelled(..))) goto L_18;
        PurchaseStatus.EXPIRED.isTrial();
        if (if-eqz(PurchaseInformation.isTrial(..))) goto L_18;
        return PurchaseStatus.FREE_TRIAL_CANCELLED;
      L_18:
        PurchaseStatus.FREE_TRIAL_CANCELLED.isCancelled();
        if (if-eqz(PurchaseInformation.isCancelled(..))) goto L_29;
        PurchaseStatus.FREE_TRIAL_CANCELLED.getStore();
        if (if-eq(PurchaseInformation.getStore(..), Store.PROMOTIONAL)) goto L_29;
        return PurchaseStatus.CANCELLED;
      L_29:
        PurchaseStatus.CANCELLED.isTrial();
        if (if-eqz(PurchaseInformation.isTrial(..))) goto L_32;
        return PurchaseStatus.FREE_TRIAL;
      L_32:
        PurchaseStatus.FREE_TRIAL.isLifetime();
        if (if-eqz(PurchaseInformation.isLifetime(..))) goto L_3b;
        return PurchaseStatus.LIFETIME;
      L_3b:
        PurchaseStatus.LIFETIME.getExpirationOrRenewal();
        if (if-eqz(PurchaseInformation.getExpirationOrRenewal(..))) goto L_44;
        return PurchaseStatus.ACTIVE;
      L_44:
        return PurchaseStatus.NONE;
    }

    private static final BadgeInfo getBadgeInfo(PurchaseStatus p0, CustomerCenterConfigData$Localization p1, yo0 p2, int p3) {
        p2.e0(806722768);
        if (if-ne(p0, PurchaseStatus.EXPIRED)) goto L_29;
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.EXPIRED);
        dd0.d(438115104);
        wk0.a(dd0.d(..), p1);
        new BadgeInfo(CustomerCenterConfigData$Localization.commonLocalizedString(..), wk0.a(..), 0, 0, 12, 0);
      L_29:
        if (if-ne(dd0.d(..), PurchaseStatus.FREE_TRIAL_CANCELLED)) goto L_4b;
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.BADGE_FREE_TRIAL_CANCELLED);
        dd0.d(871519323);
        wk0.a(dd0.d(..), p1);
        new BadgeInfo(CustomerCenterConfigData$Localization.commonLocalizedString(..), wk0.a(..), 0, 0, 12, 0);
      L_48:
      L_4b:
        if (if-ne(dd0.d(..), PurchaseStatus.CANCELLED)) goto L_68;
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.BADGE_CANCELLED);
        dd0.d(new BadgeInfo(..));
        wk0.a(dd0.d(..), p1);
        new BadgeInfo(CustomerCenterConfigData$Localization.commonLocalizedString(..), wk0.a(..), 0, 0, 12, 0);
      L_68:
        if (if-ne(dd0.d(..), PurchaseStatus.FREE_TRIAL)) goto L_88;
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.BADGE_FREE_TRIAL);
        dd0.d(1542834780);
        wk0.a(dd0.d(..), p1);
        new BadgeInfo(CustomerCenterConfigData$Localization.commonLocalizedString(..), wk0.a(..), 0, 0, 12, 0);
      L_88:
        if (if-ne(dd0.d(..), PurchaseStatus.LIFETIME)) goto L_b9;
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.BADGE_LIFETIME);
        wk0.a(wk0.l, p1);
        p2.j(gl0.a);
        wk0.c(1049918177, q, p1);
        dd0.b(1.0f, wk0.c(..), p1);
        new BadgeInfo(CustomerCenterConfigData$Localization.commonLocalizedString(..), wk0.a(..), dd0.b(..), 0, 8, 0);
      L_b9:
        if (if-ne(wk0.c(..), PurchaseStatus.ACTIVE)) goto L_db;
        p1.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.ACTIVE);
        dd0.f(2568082563L, p1);
        wk0.a(dd0.f(..), p1);
        new BadgeInfo(CustomerCenterConfigData$Localization.commonLocalizedString(..), wk0.a(..), 0, 0, 12, 0);
      L_db:
        if (if-ne(dd0.f(..), PurchaseStatus.NONE)) goto L_f0;
        new BadgeInfo(0, 0, 0, 0, 12, 0);
      L_eb:
        p2.q(0);
        return new BadgeInfo(..);
      L_f0:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class RelevantPurchasesListViewKt {
    private static final void NoActiveSubscriptionsViewNoDescription_Preview(yo0 p0, int p1) {
        p0.g0(-611911312);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getScreens();
        Map.get(CustomerCenterConfigData$Screen$ScreenType.NO_ACTIVE);
        Map.get(..).getClass();
        CustomerCenterConfigData$Screen.copy$default(Map.get(..), 0, 0, 0, 0, 0, 27, 0);
        new RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1(CustomerCenterConfigData$Screen.copy$default(..), CustomerCenterConfigTestData.customerCenterData$default(..));
        i13.E(1539230767, new RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1(..), p0);
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(i13.E(..), p0, 6);
      L_4a:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_57;
        new RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$2(p1);
        d = new RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$2(..);
      L_57:
        return;
    }

    private static final void NoActiveSubscriptionsViewPreview(yo0 p0, int p1) {
        p0.g0(-1881756972);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getScreens();
        Map.get(CustomerCenterConfigData$Screen$ScreenType.NO_ACTIVE);
        Map.get(..).getClass();
        new RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1(Map.get(..), CustomerCenterConfigTestData.customerCenterData$default(..));
        i13.E(329820115, new RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1(..), p0);
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(i13.E(..), p0, 6);
      L_3d:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_4a;
        new RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$2(p1);
        d = new RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$2(..);
      L_4a:
        return;
    }

    private static final void PurchaseListSection(Set p0, CustomerCenterConfigData$Localization p1, int p2, Function1 p3, yo0 p4, int p5) {
        p4.g0(-1017442857);
        if (if-nez(-1017442857)) goto L_22;
        p4.h(p0);
        if (if-eqz(gp0.h(..))) goto L_1f;
      L_1f:
      L_20:
      L_22:
      L_23:
        if (if-nez(v6)) goto L_35;
        p4.h(p1);
        if (if-eqz(gp0.h(..))) goto L_32;
      L_32:
      L_34:
      L_35:
        if (if-nez(16)) goto L_45;
        p4.d(p2);
        if (if-eqz(gp0.d(..))) goto L_42;
      L_42:
      L_44:
      L_45:
        if (if-nez(128)) goto L_56;
        p4.h(p3);
        if (if-eqz(gp0.h(..))) goto L_53;
      L_53:
      L_55:
      L_56:
        if (if-ne(1024, 1170)) goto L_68;
        p4.F();
        if (if-nez(gp0.F(..))) goto L_63;
      L_63:
        p4.Y();
      L_68:
        p0.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_132;
        p0.iterator();
      L_7a:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_132;
        Iterable.iterator(..).next();
        if (if-ltz(0)) goto L_12c;
        p4.e0(-980519695);
        if (if-lez(0)) goto L_a1;
        CustomerCenterConstants$Layout.getITEMS_SPACING-D9Ej5fM();
        b.o(xu3.d, CustomerCenterConstants$Layout.getITEMS_SPACING-D9Ej5fM(..));
        nf4.b(p4, b.o(..));
      L_a1:
        p4.q(0);
        p0.size();
        if (if-ne(Set.size(..), 1)) goto L_ae;
      L_ae:
        if (if-nez(ButtonPosition.SINGLE)) goto L_b3;
      L_b3:
        p0.size();
        if (if-ne(ButtonPosition.FIRST, Set.size(..))) goto L_bd;
      L_bd:
      L_bf:
        b.e(xu3.d, 1.0f);
        CustomerCenterConstants$Layout.getHORIZONTAL_PADDING-D9Ej5fM();
        qa7.S(b.e(..), CustomerCenterConstants$Layout.getHORIZONTAL_PADDING-D9Ej5fM(..), 0, 2);
        if (if-ne(p2, 1)) goto L_d8;
      L_d8:
      L_d9:
        p4.e0(-980493404);
        if (if-le(p2, 1)) goto L_111;
        p4.e0(-917850771);
        if (if-ne(-917850771, 2048)) goto L_ec;
      L_ec:
      L_ed:
        p4.h(Iterator.next(..));
        p4.Q();
        if (if-nez(gp0.h(..))) goto L_fc;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_104;
      L_fc:
        new RelevantPurchasesListViewKt$PurchaseListSection$1$1$1(p3, Iterator.next(..));
        p4.o0(new RelevantPurchasesListViewKt$PurchaseListSection$1$1$1(..));
      L_104:
        p4.q(0);
      L_111:
      L_115:
        p4.q(0);
        PurchaseInformationCardViewKt.PurchaseInformationCardView(ButtonPosition.MIDDLE, p1, qa7.S(..), new RelevantPurchasesListViewKt$PurchaseListSection$1$1$1(..), 0, 0, p4, new RelevantPurchasesListViewKt$PurchaseListSection$1$1$1(..), 0);
      L_12c:
        b.o();
        throw 0;
      L_132:
        p4.u();
        if (if-eqz(gp0.u(..))) goto L_141;
        new RelevantPurchasesListViewKt$PurchaseListSection$2(p0, p1, p2, p3, p5);
        d = new RelevantPurchasesListViewKt$PurchaseListSection$2(..);
      L_141:
        return;
    }

    public static final void RelevantPurchasesListView(List p0, String p1, VirtualCurrencies p2, CustomerCenterConfigData$Appearance p3, CustomerCenterConfigData$Localization p4, CustomerCenterConfigData$Support$SupportTickets p5, Function1 p6, Function1 p7, av3 p8, List p9, yo0 p10, int p11, int p12) {
        p0.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        p10.g0(898239225);
        if (if-eqz(898239225)) goto L_2b;
      L_2b:
        if (if-nez(898239225)) goto L_3c;
        p10.h(p0);
        if (if-eqz(gp0.h(..))) goto L_39;
      L_39:
      L_3a:
      L_3c:
      L_3d:
        if (if-eqz(v2)) goto L_46;
      L_43:
      L_46:
        if (if-nez(p1)) goto L_43;
        p10.f(p1);
        if (if-eqz(gp0.f(..))) goto L_55;
      L_55:
      L_57:
      L_58:
        if (if-eqz(16)) goto L_5f;
      L_5f:
        if (if-nez(16)) goto L_6f;
        p10.h(p2);
        if (if-eqz(gp0.h(..))) goto L_6c;
      L_6c:
      L_6e:
      L_6f:
        if (if-eqz(128)) goto L_78;
      L_78:
        if (if-nez(128)) goto L_8a;
        p10.h(p3);
        if (if-eqz(gp0.h(..))) goto L_87;
      L_87:
      L_89:
      L_8a:
        if (if-eqz(1024)) goto L_93;
      L_93:
        if (if-nez(1024)) goto L_a5;
        p10.h(p4);
        if (if-eqz(gp0.h(..))) goto L_a2;
      L_a2:
      L_a4:
      L_a5:
        if (if-eqz(8192)) goto L_af;
      L_af:
        if (if-nez(8192)) goto L_c1;
        p10.h(p5);
        if (if-eqz(gp0.h(..))) goto L_be;
      L_be:
      L_c0:
      L_c1:
        if (if-eqz(0x10000)) goto L_cb;
      L_cb:
        if (if-nez(0x10000)) goto L_dd;
        p10.h(p6);
        if (if-eqz(gp0.h(..))) goto L_da;
      L_da:
      L_dc:
      L_dd:
        if (if-eqz(0x80000)) goto L_e7;
      L_e7:
        if (if-nez(0x80000)) goto L_f9;
        p10.h(p7);
        if (if-eqz(gp0.h(..))) goto L_f6;
      L_f6:
      L_f8:
      L_f9:
        if (if-eqz(0x400000)) goto L_103;
      L_100:
      L_103:
        if (if-nez(p8)) goto L_100;
        p10.f(p8);
        if (if-eqz(gp0.f(..))) goto L_111;
      L_111:
      L_113:
      L_114:
        if (if-eqz(0x2000000)) goto L_121;
      L_11e:
      L_121:
        if (if-nez(0x30000000)) goto L_11e;
        p10.h(p9);
        if (if-eqz(gp0.h(..))) goto L_130;
      L_130:
      L_132:
      L_135:
        if (if-ne(306783379, 306783378)) goto L_14e;
        p10.F();
        if (if-nez(gp0.F(..))) goto L_146;
      L_146:
        p10.Y();
      L_14e:
        if (if-eqz(0x400000)) goto L_154;
      L_154:
      L_155:
        if (if-eqz(p8)) goto L_15c;
      L_15c:
      L_15e:
        p8.then(b.c);
        u26.P(p10);
        u26.R(av3.then(..), u26.P(..), 1, 1);
        ol0.a(wo.c, g26.T, p10, 48);
        np3.F(p10);
        p10.l();
        b.d(p10, u26.R(..));
        Object.getClass();
        p10.i0();
        if (if-eqz(S)) goto L_197;
        p10.k(d.b);
      L_197:
        p10.r0();
      L_19a:
        ha4.z(p10, ol0.a(..), d.g);
        ha4.z(p10, gp0.l(..), d.f);
        if (if-nez(S)) goto L_1b8;
        p10.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_1bb;
      L_1b8:
        g.s(np3.F(..), p10, np3.F(..), d.j);
      L_1bb:
        ha4.z(p10, b.d(..), d.d);
        new ArrayList();
        p9.iterator();
      L_1c9:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1e0;
        Iterable.iterator(..).next();
        Iterator.next(..).isSubscription();
        if (if-eqz(PurchaseInformation.isSubscription(..))) goto L_1c9;
        new ArrayList(..).add(Iterator.next(..));
      L_1e0:
        CollectionsKt.q0(new ArrayList(..));
        CollectionsKt.q0(..).getClass();
        sk0.v(CollectionsKt.q0(..));
        sk0.v(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_1f9;
        CollectionsKt.n0(p9);
      L_1f9:
        new ArrayList();
        p9.iterator();
      L_202:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_216;
        Iterable.iterator(..).next();
        CollectionsKt.n0(..).contains(Iterator.next(..));
        if (if-nez(Collection.contains(..))) goto L_202;
        new ArrayList(..).add(Iterator.next(..));
      L_216:
      L_217:
        CollectionsKt.q0(new ArrayList(..));
        p9.size();
        RelevantPurchasesListViewKt.PurchaseListSection(CollectionsKt.q0(..), p4, List.size(..), p6, p10, Collection.contains(..));
        p10.e0(-669975493);
        CollectionsKt.q0(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_2b7;
        CustomerCenterConstants$Layout.getSECTION_SPACING-D9Ej5fM();
        b.o(xu3.d, CustomerCenterConstants$Layout.getSECTION_SPACING-D9Ej5fM(..));
        nf4.b(p10, b.o(..));
        p10.e0(-669971315);
        CollectionsKt.q0(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_2a5;
        p10.j(fh6.a);
        p10.j(gl0.a);
        CustomerCenterUIConstants.INSTANCE.getManagementViewHorizontalPadding-D9Ej5fM();
        CustomerCenterConstants$Layout.getSECTION_TITLE_BOTTOM_PADDING-D9Ej5fM();
        qa7.U(xu3.d, CustomerCenterUIConstants.getManagementViewHorizontalPadding-D9Ej5fM(..), 0, 0, CustomerCenterConstants$Layout.getSECTION_TITLE_BOTTOM_PADDING-D9Ej5fM(..), 6);
        h76.b("Purchases", qa7.U(..), q, xu3.d, 0L, 0, 0, 0L, 6, 0, 0L, v24, 0, 0, 0, 0);
      L_2a5:
      L_2a6:
        p10.q(0);
        p9.size();
        RelevantPurchasesListViewKt.PurchaseListSection(CollectionsKt.q0(..), p4, List.size(..), p6, p10, Collection.contains(..));
      L_2b7:
      L_2b9:
        p10.q(p4);
        p10.e0(-669946485);
        if (if-nez(p2)) goto L_2c6;
      L_2c6:
        p10.e0(-669945937);
        p2.getAll();
        VirtualCurrencies.getAll(..).isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_314;
        CustomerCenterConstants$Layout.getSECTION_SPACING-D9Ej5fM();
        b.o(qa7.U(..), CustomerCenterConstants$Layout.getSECTION_SPACING-D9Ej5fM(..));
        nf4.b(p10, b.o(..));
        b.e(qa7.U(..), 1.0f);
        CustomerCenterConstants$Layout.getHORIZONTAL_PADDING-D9Ej5fM();
        qa7.S(b.e(..), CustomerCenterConstants$Layout.getHORIZONTAL_PADDING-D9Ej5fM(..), 0, 2);
        VirtualCurrenciesListViewKt.VirtualCurrenciesListView(p2, p3, p4, p7, qa7.S(..), p10, List.size(..), 0);
      L_314:
      L_315:
        p10.q(p4);
      L_318:
        p10.q(p4);
        p9.size();
        if (if-ne(List.size(..), p4)) goto L_328;
        CollectionsKt.N(p9);
      L_328:
      L_329:
        p5.getAllowCreation();
        if (if-eqz(CustomerCenterConfigData$Support$SupportTickets.getAllowCreation(..))) goto L_337;
        p5.allowsActiveCustomers();
        if (if-eqz(CustomerCenterConfigData$Support$SupportTickets.allowsActiveCustomers(..))) goto L_337;
      L_337:
      L_338:
        p5.allowsActiveCustomers();
        ManageSubscriptionsButtonsViewKt.ManageSubscriptionsButtonsView(0, p9, p4, p1, CustomerCenterConfigData$Support$SupportTickets.allowsActiveCustomers(..), p4, p7, p10, CustomerCenterConfigData$Support$SupportTickets.allowsActiveCustomers(..), 0);
        p10.q(p4);
      L_365:
        p10.u();
        if (if-eqz(gp0.u(..))) goto L_382;
        new RelevantPurchasesListViewKt$RelevantPurchasesListView$2(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p11, p12);
        d = new RelevantPurchasesListViewKt$RelevantPurchasesListView$2(..);
      L_382:
        return;
    }

    private static final void RelevantPurchasesListViewPreview(yo0 p0, int p1) {
        p0.g0(-29475920);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getScreens();
        Map.get(CustomerCenterConfigData$Screen$ScreenType.MANAGEMENT);
        Map.get(..).getClass();
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1(Map.get(..), CustomerCenterConfigTestData.customerCenterData$default(..));
        i13.E(-2112866129, new RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1(..), p0);
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(i13.E(..), p0, 6);
      L_3d:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_4a;
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$2(p1);
        d = new RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$2(..);
      L_4a:
        return;
    }

    private static final void RelevantPurchasesListViewWithLifetimePurchasePreview(yo0 p0, int p1) {
        p0.g0(-1781255744);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getScreens();
        Map.get(CustomerCenterConfigData$Screen$ScreenType.MANAGEMENT);
        Map.get(..).getClass();
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1(Map.get(..), CustomerCenterConfigTestData.customerCenterData$default(..));
        i13.E(623687999, new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1(..), p0);
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(i13.E(..), p0, 6);
      L_3d:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_4a;
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$2(p1);
        d = new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$2(..);
      L_4a:
        return;
    }

    private static final void RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview(yo0 p0, int p1) {
        p0.g0(531462629);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getScreens();
        Map.get(CustomerCenterConfigData$Screen$ScreenType.MANAGEMENT);
        Map.get(..).getClass();
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1(Map.get(..), CustomerCenterConfigTestData.customerCenterData$default(..));
        i13.E(1494673350, new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1(..), p0);
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(i13.E(..), p0, 6);
      L_3d:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_4a;
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$2(p1);
        d = new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$2(..);
      L_4a:
        return;
    }

    private static final void RelevantPurchasesListViewWithMultiplePurchasesPreview(yo0 p0, int p1) {
        p0.g0(666289000);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getScreens();
        Map.get(CustomerCenterConfigData$Screen$ScreenType.MANAGEMENT);
        Map.get(..).getClass();
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1(Map.get(..), CustomerCenterConfigTestData.customerCenterData$default(..));
        i13.E(-2089866295, new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1(..), p0);
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(i13.E(..), p0, 6);
      L_3d:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_4a;
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$2(p1);
        d = new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$2(..);
      L_4a:
        return;
    }

    private static final void RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview(yo0 p0, int p1) {
        p0.g0(-577177921);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getScreens();
        Map.get(CustomerCenterConfigData$Screen$ScreenType.MANAGEMENT);
        Map.get(..).getClass();
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1(Map.get(..), CustomerCenterConfigTestData.customerCenterData$default(..));
        i13.E(1430822974, new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1(..), p0);
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(i13.E(..), p0, 6);
      L_3d:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_4a;
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$2(p1);
        d = new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$2(..);
      L_4a:
        return;
    }

    public static final void access$NoActiveSubscriptionsViewNoDescription_Preview(yo0 p0, int p1) {
        RelevantPurchasesListViewKt.NoActiveSubscriptionsViewNoDescription_Preview(p0, p1);
        return;
    }

    public static final void access$NoActiveSubscriptionsViewPreview(yo0 p0, int p1) {
        RelevantPurchasesListViewKt.NoActiveSubscriptionsViewPreview(p0, p1);
        return;
    }

    public static final void access$PurchaseListSection(Set p0, CustomerCenterConfigData$Localization p1, int p2, Function1 p3, yo0 p4, int p5) {
        RelevantPurchasesListViewKt.PurchaseListSection(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final void access$RelevantPurchasesListViewPreview(yo0 p0, int p1) {
        RelevantPurchasesListViewKt.RelevantPurchasesListViewPreview(p0, p1);
        return;
    }

    public static final void access$RelevantPurchasesListViewWithLifetimePurchasePreview(yo0 p0, int p1) {
        RelevantPurchasesListViewKt.RelevantPurchasesListViewWithLifetimePurchasePreview(p0, p1);
        return;
    }

    public static final void access$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview(yo0 p0, int p1) {
        RelevantPurchasesListViewKt.RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview(p0, p1);
        return;
    }

    public static final void access$RelevantPurchasesListViewWithMultiplePurchasesPreview(yo0 p0, int p1) {
        RelevantPurchasesListViewKt.RelevantPurchasesListViewWithMultiplePurchasesPreview(p0, p1);
        return;
    }

    public static final void access$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview(yo0 p0, int p1) {
        RelevantPurchasesListViewKt.RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.SelectedPurchaseDetailViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class SelectedPurchaseDetailViewKt {
    public static final void SelectedPurchaseDetailView(String p0, CustomerCenterConfigData$Localization p1, PurchaseInformation p2, List p3, av3 p4, Function1 p5, yo0 p6, int p7, int p8) {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p5.getClass();
        p6.g0(-1921516837);
        if (if-eqz(-1921516837)) goto L_22;
      L_22:
        if (if-nez(p0)) goto L_33;
        p6.f(p0);
        if (if-eqz(gp0.f(..))) goto L_30;
      L_30:
      L_31:
      L_33:
      L_36:
        if (if-eqz(v3)) goto L_3f;
      L_3f:
        if (if-nez(v3)) goto L_51;
        p6.h(p1);
        if (if-eqz(gp0.h(..))) goto L_4e;
      L_4e:
      L_50:
      L_51:
        if (if-eqz(16)) goto L_5a;
      L_5a:
        if (if-nez(16)) goto L_6c;
        p6.h(p2);
        if (if-eqz(gp0.h(..))) goto L_69;
      L_69:
      L_6b:
      L_6c:
        if (if-eqz(128)) goto L_75;
      L_75:
        if (if-nez(128)) goto L_87;
        p6.h(p3);
        if (if-eqz(gp0.h(..))) goto L_84;
      L_84:
      L_86:
      L_87:
        if (if-eqz(1024)) goto L_90;
      L_8d:
      L_90:
        if (if-nez(p4)) goto L_8d;
        p6.f(p4);
        if (if-eqz(gp0.f(..))) goto L_9f;
      L_9f:
      L_a1:
      L_a2:
        if (if-eqz(8192)) goto L_ac;
      L_a9:
      L_ac:
        if (if-nez(p5)) goto L_a9;
        p6.h(p5);
        if (if-eqz(gp0.h(..))) goto L_bb;
      L_bb:
      L_bd:
      L_be:
        if (if-ne(74899, 74898)) goto L_d3;
        p6.F();
        if (if-nez(gp0.F(..))) goto L_ce;
      L_ce:
        p6.Y();
      L_d3:
        if (if-eqz(1024)) goto L_d8;
      L_d8:
        xu3.d.then(b.c);
        u26.P(p6);
        u26.R(av3.then(..), u26.P(..), 1, 1);
        CustomerCenterConstants$Layout.getTOP_PADDING_AFTER_TOP_BAR-D9Ej5fM();
        qa7.U(u26.R(..), 0, CustomerCenterConstants$Layout.getTOP_PADDING_AFTER_TOP_BAR-D9Ej5fM(..), 0, 0, 13);
        ol0.a(wo.c, g26.U, p6, 48);
        np3.F(p6);
        p6.l();
        b.d(p6, qa7.U(..));
        Object.getClass();
        p6.i0();
        if (if-eqz(S)) goto L_121;
        p6.k(d.b);
      L_121:
        p6.r0();
      L_124:
        ha4.z(p6, ol0.a(..), d.g);
        ha4.z(p6, gp0.l(..), d.f);
        if (if-nez(S)) goto L_142;
        p6.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_145;
      L_142:
        g.s(np3.F(..), p6, np3.F(..), d.j);
      L_145:
        ha4.z(p6, b.d(..), d.d);
        b.e(xu3.d, 1.0f);
        CustomerCenterConstants$Layout.getHORIZONTAL_PADDING-D9Ej5fM();
        qa7.S(b.e(..), CustomerCenterConstants$Layout.getHORIZONTAL_PADDING-D9Ej5fM(..), 0, 2);
        PurchaseInformationCardViewKt.PurchaseInformationCardView(p2, p1, qa7.S(..), ButtonPosition.SINGLE, 1, 0, p6, gp0.l(..), 0);
        p2.getStore();
        if (if-eq(PurchaseInformation.getStore(..), Store.PLAY_STORE)) goto L_17a;
      L_17a:
      L_17b:
        ManageSubscriptionsButtonsViewKt.ManageSubscriptionsButtonsView(p2, p3, p1, p0, 0, 0, p5, p6, 0, 32);
        p6.q(1);
      L_19f:
        p6.u();
        if (if-eqz(gp0.u(..))) goto L_1b8;
        new SelectedPurchaseDetailViewKt$SelectedPurchaseDetailView$2(p0, p1, p2, p3, xu3.d, p5, p7, p8);
        d = new SelectedPurchaseDetailViewKt$SelectedPurchaseDetailView$2(..);
      L_1b8:
        return;
    }

    private static final void SelectedPurchaseDetailViewPreview(yo0 p0, int p1) {
        p0.g0(-1898383606);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getScreens();
        Map.get(CustomerCenterConfigData$Screen$ScreenType.MANAGEMENT);
        Map.get(..).getClass();
        CustomerCenterConfigTestData.getPurchaseInformationMonthlyRenewing();
        new SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$1(CustomerCenterConfigTestData.customerCenterData$default(..), CustomerCenterConfigTestData.getPurchaseInformationMonthlyRenewing(..), Map.get(..));
        i13.E(1713352777, new SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$1(..), p0);
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(i13.E(..), p0, 6);
      L_41:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_4e;
        new SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$2(p1);
        d = new SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$2(..);
      L_4e:
        return;
    }

    public static final void access$SelectedPurchaseDetailViewPreview(yo0 p0, int p1) {
        SelectedPurchaseDetailViewKt.SelectedPurchaseDetailViewPreview(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrenciesListViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class VirtualCurrenciesListViewKt {
    private static final int MAX_NUMBER_OF_ROWS = 4;

    private static final void ShowAllVirtualCurrenciesRow(CustomerCenterConfigData$Localization p0, Function1 p1, av3 p2, yo0 p3, int p4, int p5) {
        p3.g0(977423978);
        if (if-eqz(977423978)) goto L_17;
      L_17:
        if (if-nez(977423978)) goto L_26;
        p3.h(p0);
        if (if-eqz(gp0.h(..))) goto L_23;
      L_23:
      L_24:
      L_26:
      L_27:
        if (if-eqz(v3)) goto L_2e;
      L_2e:
        if (if-nez(v3)) goto L_3e;
        p3.h(p1);
        if (if-eqz(gp0.h(..))) goto L_3b;
      L_3b:
      L_3d:
      L_3e:
        if (if-eqz(16)) goto L_47;
      L_44:
      L_47:
        if (if-nez(p2)) goto L_44;
        p3.f(p2);
        if (if-eqz(gp0.f(..))) goto L_56;
      L_56:
      L_58:
      L_59:
        if (if-ne(p4, 146)) goto L_6b;
        p3.F();
        if (if-nez(gp0.F(..))) goto L_66;
      L_66:
        p3.Y();
      L_6b:
        if (if-eqz(p2)) goto L_70;
      L_70:
      L_71:
        b.e(p2, 1.0f);
        CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM();
        CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM();
        CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM();
        CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM();
        f95.c(CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM(..), CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM(..), CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM(..), CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM(..));
        p3.j(gl0.a);
        gl0.i(gp0.j(..), 2.0f);
        p3.j(gl0.a);
        new VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$1(p1, p0);
        i13.E(-906812433, new VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$1(..), p3);
        xz5.a(b.e(..), f95.c(..), gl0.i(..), 2.0f, q, v10, 0, 0, 0, i13.E(..), p3, 0xc00000, 112);
      L_ba:
        p3.u();
        if (if-eqz(gp0.u(..))) goto L_c9;
        new VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$2(p0, p1, p2, p4, p5);
        d = new VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$2(..);
      L_c9:
        return;
    }

    public static final void VirtualCurrenciesListView(VirtualCurrencies p0, CustomerCenterConfigData$Appearance p1, CustomerCenterConfigData$Localization p2, Function1 p3, av3 p4, yo0 p5, int p6, int p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p5.g0(882153333);
        if (if-eqz(882153333)) goto L_25;
      L_25:
        if (if-nez(p0)) goto L_36;
        p5.h(p0);
        if (if-eqz(gp0.h(..))) goto L_33;
      L_33:
      L_34:
      L_36:
      L_39:
        if (if-eqz(v4)) goto L_42;
      L_3f:
      L_42:
        if (if-nez(p1)) goto L_3f;
        p5.h(p1);
        if (if-eqz(gp0.h(..))) goto L_51;
      L_51:
      L_53:
      L_54:
        if (if-eqz(16)) goto L_5b;
      L_5b:
        if (if-nez(16)) goto L_6b;
        p5.h(p2);
        if (if-eqz(gp0.h(..))) goto L_68;
      L_68:
      L_6a:
      L_6b:
        if (if-eqz(128)) goto L_74;
      L_71:
      L_74:
        if (if-nez(p3)) goto L_71;
        p5.h(p3);
        if (if-eqz(gp0.h(..))) goto L_83;
      L_83:
      L_85:
      L_86:
        if (if-eqz(1024)) goto L_8f;
      L_8c:
      L_8f:
        if (if-nez(p4)) goto L_8c;
        p5.f(p4);
        if (if-eqz(gp0.f(..))) goto L_9e;
      L_9e:
      L_a0:
      L_a1:
        if (if-ne(8192, 9362)) goto L_b5;
        p5.F();
        if (if-nez(gp0.F(..))) goto L_ae;
      L_ae:
        p5.Y();
      L_b5:
        if (if-eqz(1024)) goto L_ba;
      L_ba:
        p0.getAll();
        VirtualCurrencies.getAll(..).isEmpty();
        if (if-eqz(Map.isEmpty(..))) goto L_d9;
        p4.u();
        if (if-eqz(gp0.u(..))) goto L_282;
        new VirtualCurrenciesListViewKt$VirtualCurrenciesListView$1(p0, p1, p5, p3, xu3.d, p6, p7);
        d = new VirtualCurrenciesListViewKt$VirtualCurrenciesListView$1(..);
        return;
      L_d9:
        p0.getAll();
        VirtualCurrencies.getAll(..).values();
        new VirtualCurrenciesListViewKt$VirtualCurrenciesListView$$inlined$sortedByDescending$1();
        CollectionsKt.i0(Map.values(..), new VirtualCurrenciesListViewKt$VirtualCurrenciesListView$$inlined$sortedByDescending$1(..));
        CollectionsKt.i0(..).size();
        if (if-gt(List.size(..), p0)) goto L_f7;
      L_f7:
        CollectionsKt.j0(CollectionsKt.i0(..), 3);
      L_fe:
        CollectionsKt.i0(..).size();
        if (if-le(List.size(..), p0)) goto L_109;
      L_109:
      L_10b:
        b.e(xu3.d, 1.0f);
        ol0.a(wo.c, g26.T, xu3.d, 48);
        np3.F(xu3.d);
        xu3.d.l();
        b.d(xu3.d, b.e(..));
        Object.getClass();
        xu3.d.i0();
        if (if-eqz(S)) goto L_139;
        xu3.d.k(d.b);
      L_139:
        xu3.d.r0();
      L_13c:
        ha4.z(xu3.d, ol0.a(..), d.g);
        ha4.z(xu3.d, gp0.l(..), d.f);
        if (if-nez(S)) goto L_15a;
        xu3.d.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_15d;
      L_15a:
        g.s(np3.F(..), xu3.d, np3.F(..), d.j);
      L_15d:
        ha4.z(xu3.d, b.d(..), d.d);
        p5.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.VIRTUAL_CURRENCY_BALANCES_SCREEN_HEADER);
        xu3.d.j(fh6.a);
        xu3.d.j(gl0.a);
        CustomerCenterConstants$Layout.getSECTION_TITLE_BOTTOM_PADDING-D9Ej5fM();
        qa7.U(xu3.d, 0, 0, 0, CustomerCenterConstants$Layout.getSECTION_TITLE_BOTTOM_PADDING-D9Ej5fM(..), 7);
        h76.b(CustomerCenterConfigData$Localization.commonLocalizedString(..), qa7.U(..), q, xu3.d, 0L, xu3.d, 0, 0L, q, 0, 0L, xu3.d, 0, 0, 0, 0);
        xu3.d.e0(1781897041);
        CollectionsKt.j0(..).iterator();
      L_1cf:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_238;
        Iterable.iterator(..).next();
        if (if-ltz(0)) goto L_233;
        xu3.d.e0(1781898119);
        if (if-lez(0)) goto L_1f9;
        CustomerCenterConstants$Layout.getITEMS_SPACING-D9Ej5fM();
        b.o(xu3.d, CustomerCenterConstants$Layout.getITEMS_SPACING-D9Ej5fM(..));
        nf4.b(xu3.d, b.o(..));
      L_1f7:
      L_1f9:
      L_1fc:
        xu3.d.q(0);
        CollectionsKt.j0(..).size();
        if (if-ne(List.size(..), 1)) goto L_20b;
      L_20b:
        if (if-nez(0)) goto L_210;
      L_210:
        CollectionsKt.j0(..).size();
        if (if-ne(0, List.size(..))) goto L_21c;
        if (if-nez(0)) goto L_21c;
      L_21c:
      L_21e:
        VirtualCurrenciesListViewKt.VirtualCurrencyRow(p1, p2, Iterator.next(..), ButtonPosition.MIDDLE, 0, xu3.d, 0, 16);
      L_233:
        b.o();
        throw 0;
      L_238:
        xu3.d.q(0);
        xu3.d.e0(1781922644);
        if (if-eqz(0)) goto L_261;
        CustomerCenterConstants$Layout.getITEMS_SPACING-D9Ej5fM();
        b.o(xu3.d, CustomerCenterConstants$Layout.getITEMS_SPACING-D9Ej5fM(..));
        nf4.b(xu3.d, b.o(..));
        VirtualCurrenciesListViewKt.ShowAllVirtualCurrenciesRow(p2, p3, 0, xu3.d, 0, 4);
      L_261:
        xu3.d.q(0);
        xu3.d.q(1);
      L_269:
        xu3.d.u();
        if (if-eqz(gp0.u(..))) goto L_282;
        new VirtualCurrenciesListViewKt$VirtualCurrenciesListView$3(p0, p1, p2, p3, xu3.d, p6, p7);
        d = new VirtualCurrenciesListViewKt$VirtualCurrenciesListView$3(..);
      L_282:
        return;
    }

    private static final void VirtualCurrenciesListView_4_VCs_Preview(yo0 p0, int p1) {
        p0.g0(1658158529);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        new VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$1(CustomerCenterConfigTestData.customerCenterData$default(..));
        i13.E(1130083298, new VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$1(..), p0);
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(i13.E(..), p0, 6);
      L_2e:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_3b;
        new VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$2(p1);
        d = new VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$2(..);
      L_3b:
        return;
    }

    private static final void VirtualCurrenciesListView_5_VCs_Preview(yo0 p0, int p1) {
        p0.g0(1017072386);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        new VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$1(CustomerCenterConfigTestData.customerCenterData$default(..));
        i13.E(488997155, new VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$1(..), p0);
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(i13.E(..), p0, 6);
      L_2e:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_3b;
        new VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$2(p1);
        d = new VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$2(..);
      L_3b:
        return;
    }

    public static final void VirtualCurrencyRow(CustomerCenterConfigData$Appearance p0, CustomerCenterConfigData$Localization p1, VirtualCurrency p2, ButtonPosition p3, av3 p4, yo0 p5, int p6, int p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p5.g0(-1795037180);
        if (if-eqz(-1795037180)) goto L_25;
      L_25:
        if (if-nez(-1795037180)) goto L_34;
        p5.h(p0);
        if (if-eqz(gp0.h(..))) goto L_31;
      L_31:
      L_32:
      L_34:
      L_35:
        if (if-eqz(v7)) goto L_3e;
      L_3b:
      L_3e:
        if (if-nez(p1)) goto L_3b;
        p5.h(p1);
        if (if-eqz(gp0.h(..))) goto L_4d;
      L_4d:
      L_4f:
      L_50:
        if (if-eqz(16)) goto L_57;
      L_57:
        if (if-nez(16)) goto L_67;
        p5.h(p2);
        if (if-eqz(gp0.h(..))) goto L_64;
      L_64:
      L_66:
      L_67:
        if (if-eqz(128)) goto L_70;
      L_6d:
      L_70:
        if (if-nez(p3)) goto L_6d;
        p5.f(p3);
        if (if-eqz(gp0.f(..))) goto L_7f;
      L_7f:
      L_81:
      L_82:
        if (if-eqz(1024)) goto L_8b;
      L_88:
      L_8b:
        if (if-nez(p4)) goto L_88;
        p5.f(p4);
        if (if-eqz(gp0.f(..))) goto L_9a;
      L_9a:
      L_9c:
      L_9d:
        if (if-ne(p6, 9362)) goto L_b2;
        p5.F();
        if (if-nez(gp0.F(..))) goto L_aa;
      L_aa:
        p5.Y();
      L_b2:
        if (if-eqz(1024)) goto L_b7;
      L_b7:
      L_b8:
        p2.getBalance();
        p5.e0(-328888874);
        p5.d(VirtualCurrency.getBalance(..));
        p5.Q();
        if (if-nez(gp0.d(..))) goto L_d0;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_f3;
      L_d0:
        NumberFormatter.with();
        p1.getLocale();
        LocaleHelpersKt.createLocaleFromString(CustomerCenterConfigData$Localization.getLocale(..));
        NumberFormatter.with(..).locale(LocaleHelpersKt.createLocaleFromString(..));
        p2.getBalance();
        Integer.valueOf(VirtualCurrency.getBalance(..));
        LocalizedNumberFormatter.format(Integer.valueOf(..));
        LocalizedNumberFormatter.format(..).toString();
        p5.o0(FormattedNumber.toString(..));
      L_f3:
        p5.q(0);
        FormattedNumber.toString(..).getClass();
        p3.ordinal();
        if (if-eq(VirtualCurrenciesListViewKt$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_14b;
        if (if-eq(VirtualCurrenciesListViewKt$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_134;
        if (if-eq(VirtualCurrenciesListViewKt$WhenMappings.$EnumSwitchMapping$0, 3)) goto L_11d;
        if (if-ne(VirtualCurrenciesListViewKt$WhenMappings.$EnumSwitchMapping$0, p4)) goto L_119;
        CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM();
        f95.b(CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM(..));
      L_119:
        ra0.d();
        return;
      L_11d:
        CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM();
        CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM();
        CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM();
        CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM();
        f95.c(CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM(..), CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM(..), CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM(..), CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM(..));
      L_134:
        CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM();
        CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM();
        CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM();
        CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM();
        f95.c(CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM(..), CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM(..), CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM(..), CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM(..));
      L_14b:
        CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM();
        f95.b(CustomerCenterConstants$Card.getROUNDED_CORNER_SIZE-D9Ej5fM(..));
      L_155:
        ls2.z(p5);
        CustomerCenterConfigDataExtensionsKt.getColorForTheme(p0, ls2.z(..), VirtualCurrenciesListViewKt$VirtualCurrencyRow$textColor$1.INSTANCE);
        p5.e0(-328845301);
        if (if-nez(CustomerCenterConfigDataExtensionsKt.getColorForTheme(..))) goto L_172;
        p5.j(gl0.a);
      L_172:
      L_174:
        p5.q(0);
        b.e(p4, 1.0f);
        p5.j(gl0.a);
        gl0.i(gp0.j(..), 2.0f);
        p5.j(gl0.a);
        new VirtualCurrenciesListViewKt$VirtualCurrencyRow$1(p2, a, CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM(..), FormattedNumber.toString(..));
        i13.E(-1744786209, new VirtualCurrenciesListViewKt$VirtualCurrencyRow$1(..), p5);
        xz5.a(b.e(..), f95.b(..), gl0.i(..), -1744786209, q, CustomerCenterConstants$Card.getMIDDLE_CORNER_SIZE-D9Ej5fM(..), 0, 0, 0, i13.E(..), p5, 0xc00000, 112);
      L_1b3:
        p5.u();
        if (if-eqz(gp0.u(..))) goto L_1c8;
        new VirtualCurrenciesListViewKt$VirtualCurrencyRow$2(p0, p1, p2, p3, p4, p6, p7);
        d = new VirtualCurrenciesListViewKt$VirtualCurrencyRow$2(..);
      L_1c8:
        return;
    }

    public static final void access$ShowAllVirtualCurrenciesRow(CustomerCenterConfigData$Localization p0, Function1 p1, av3 p2, yo0 p3, int p4, int p5) {
        VirtualCurrenciesListViewKt.ShowAllVirtualCurrenciesRow(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final void access$VirtualCurrenciesListView_4_VCs_Preview(yo0 p0, int p1) {
        VirtualCurrenciesListViewKt.VirtualCurrenciesListView_4_VCs_Preview(p0, p1);
        return;
    }

    public static final void access$VirtualCurrenciesListView_5_VCs_Preview(yo0 p0, int p1) {
        VirtualCurrenciesListViewKt.VirtualCurrenciesListView_5_VCs_Preview(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class VirtualCurrencyBalancesScreenKt {
    private static final void EmptyStateView(CustomerCenterConfigData$Localization p0, av3 p1, yo0 p2, int p3, int p4) {
        p2.g0(-34838374);
        if (if-eqz(-34838374)) goto L_17;
      L_17:
        if (if-nez(-34838374)) goto L_26;
        p2.h(p0);
        if (if-eqz(gp0.h(..))) goto L_23;
      L_23:
      L_24:
      L_26:
      L_27:
        if (if-eqz(v4)) goto L_30;
      L_2d:
      L_30:
        if (if-nez(p1)) goto L_2d;
        p2.f(p1);
        if (if-eqz(gp0.f(..))) goto L_3f;
      L_3f:
      L_41:
      L_42:
        if (if-ne(p3, 18)) goto L_54;
        p2.F();
        if (if-nez(gp0.F(..))) goto L_4f;
      L_4f:
        p2.Y();
      L_54:
        if (if-eqz(v4)) goto L_5a;
      L_5a:
      L_5b:
        b.e(p1, 1.0f);
        qa7.Q(b.e(..), 32.0f);
        ol0.a(wo.e, g26.U, p2, 54);
        np3.F(p2);
        p2.l();
        b.d(p2, qa7.Q(..));
        Object.getClass();
        p2.i0();
        if (if-eqz(S)) goto L_8f;
        p2.k(d.b);
      L_8f:
        p2.r0();
      L_92:
        ha4.z(p2, ol0.a(..), d.g);
        ha4.z(p2, gp0.l(..), d.f);
        if (if-nez(S)) goto L_b0;
        p2.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_b3;
      L_b0:
        g.s(np3.F(..), p2, np3.F(..), d.j);
      L_b3:
        ha4.z(p2, b.d(..), d.d);
        WarningKt.getWarning();
        p2.j(gl0.a);
        b.o(xu3.d, 48.0f);
        qj2.a(WarningKt.getWarning(..), 0, b.o(..), s, Integer.valueOf(..), p2, 432, 0);
        b.o(xu3.d, 16.0f);
        nf4.b(p2, b.o(..));
        p0.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.NO_VIRTUAL_CURRENCY_BALANCES_FOUND);
        p2.j(fh6.a);
        a36.a(3);
        h76.b(CustomerCenterConfigData$Localization.commonLocalizedString(..), 0, 0L, s, 0L, p2, 0, 0L, p1, a36.a(..), 0L, v14, 0, 0, 0, 0);
        p2.q(1);
      L_12a:
        p2.u();
        if (if-eqz(gp0.u(..))) goto L_137;
        new VirtualCurrencyBalancesScreenKt$EmptyStateView$2(p0, p1, p3, p4);
        d = new VirtualCurrencyBalancesScreenKt$EmptyStateView$2(..);
      L_137:
        return;
    }

    private static final void InternalVirtualCurrencyBalancesScreen(CustomerCenterConfigData$Appearance p0, CustomerCenterConfigData$Localization p1, VirtualCurrencyBalancesScreenViewState p2, av3 p3, yo0 p4, int p5, int p6) {
        p4.g0(1969482204);
        if (if-eqz(1969482204)) goto L_19;
      L_19:
        if (if-nez(1969482204)) goto L_28;
        p4.h(p0);
        if (if-eqz(gp0.h(..))) goto L_25;
      L_25:
      L_26:
      L_28:
      L_29:
        if (if-eqz(v4)) goto L_30;
      L_30:
        if (if-nez(v4)) goto L_40;
        p4.h(p1);
        if (if-eqz(gp0.h(..))) goto L_3d;
      L_3d:
      L_3f:
      L_40:
        if (if-eqz(16)) goto L_49;
      L_49:
        if (if-nez(16)) goto L_61;
        if (if-nez(16)) goto L_56;
        p4.f(p2);
      L_56:
        p4.h(p2);
      L_5a:
        if (if-eqz(gp0.h(..))) goto L_5e;
      L_5e:
      L_60:
      L_61:
        if (if-eqz(128)) goto L_6a;
      L_67:
      L_6a:
        if (if-nez(p3)) goto L_67;
        p4.f(p3);
        if (if-eqz(gp0.f(..))) goto L_79;
      L_79:
      L_7b:
      L_7c:
        if (if-ne(1024, 1170)) goto L_8e;
        p4.F();
        if (if-nez(gp0.F(..))) goto L_89;
      L_89:
        p4.Y();
      L_8e:
        if (if-eqz(p3)) goto L_93;
      L_93:
      L_94:
        ls2.z(p4);
        CustomerCenterConfigDataExtensionsKt.getColorForTheme(p0, ls2.z(..), VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$textColor$1.INSTANCE);
        p3.then(b.c);
        qa7.Q(av3.then(..), 16.0f);
        p4.e0(-186439756);
        if (if-eq(-186439756, 256)) goto L_c2;
        if (if-eqz(p5)) goto L_c0;
        p4.h(p2);
        if (if-eqz(gp0.h(..))) goto L_c0;
      L_c0:
      L_c2:
      L_c3:
        p4.h(p1);
        p4.f(CustomerCenterConfigDataExtensionsKt.getColorForTheme(..));
        p4.h(p0);
        p4.Q();
        if (if-nez(1)) goto L_dc;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_e4;
      L_dc:
        new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1(p2, p1, CustomerCenterConfigDataExtensionsKt.getColorForTheme(..), p0);
        p4.o0(new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1(..));
      L_e4:
        p4.q(0);
        zx6.c(qa7.Q(..), 0, 0, 0, 0, 0, 0, new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1(..), p4, 0, 254);
      L_f7:
        p4.u();
        if (if-eqz(gp0.u(..))) goto L_106;
        new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$2(p0, p1, p2, p3, p5, p6);
        d = new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$2(..);
      L_106:
        return;
    }

    public static final void VirtualCurrencyBalancesScreen(CustomerCenterConfigData$Appearance p0, CustomerCenterConfigData$Localization p1, av3 p2, VirtualCurrencyBalancesScreenViewModel p3, yo0 p4, int p5, int p6) {
        p0.getClass();
        p1.getClass();
        p4.g0(-1764738181);
        if (if-eqz(-1764738181)) goto L_19;
      L_19:
        if (if-nez(-1764738181)) goto L_28;
        p4.h(p0);
        if (if-eqz(gp0.h(..))) goto L_25;
      L_25:
      L_26:
      L_28:
      L_29:
        if (if-eqz(v1)) goto L_30;
      L_30:
        if (if-nez(v1)) goto L_40;
        p4.h(p1);
        if (if-eqz(gp0.h(..))) goto L_3d;
      L_3d:
      L_3f:
      L_40:
        if (if-eqz(16)) goto L_47;
      L_47:
        if (if-nez(v2)) goto L_57;
        p4.f(p2);
        if (if-eqz(gp0.f(..))) goto L_54;
      L_54:
      L_56:
      L_57:
        if (if-nez(128)) goto L_70;
        if (if-nez(128)) goto L_6a;
        p4.f(p3);
        if (if-eqz(gp0.f(..))) goto L_6c;
      L_6a:
      L_6c:
      L_6e:
      L_70:
      L_72:
        if (if-ne(1024, 1170)) goto L_85;
        p4.F();
        if (if-nez(gp0.F(..))) goto L_7f;
      L_7f:
        p4.Y();
      L_83:
      L_85:
        p4.a0();
        if (if-eqz(p2)) goto L_a0;
        p4.C();
        if (if-eqz(gp0.C(..))) goto L_95;
      L_95:
        p4.Y();
        if (if-eqz(16)) goto L_9e;
      L_9e:
      L_a0:
        if (if-eqz(16)) goto L_a4;
      L_a4:
        if (if-eqz(16)) goto L_9e;
        VirtualCurrencyBalancesScreenKt.getVirtualCurrencyBalancesScreenViewModel(0, 0, p4, 0, 3);
      L_b1:
        p4.r();
        VirtualCurrencyBalancesScreenViewModel.getViewState();
        a.b(VirtualCurrencyBalancesScreenViewModel.getViewState(..), p4, 0);
        VirtualCurrencyBalancesScreenKt.VirtualCurrencyBalancesScreen$lambda$0(a.b(..));
        VirtualCurrencyBalancesScreenKt.InternalVirtualCurrencyBalancesScreen(p0, p1, VirtualCurrencyBalancesScreenKt.VirtualCurrencyBalancesScreen$lambda$0(..), xu3.d, p4, v11, 0);
      L_cf:
        p4.u();
        if (if-eqz(gp0.u(..))) goto L_e0;
        new VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreen$1(p0, p1, xu3.d, 0, p5, p6);
        d = new VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreen$1(..);
      L_e0:
        return;
    }

    private static final VirtualCurrencyBalancesScreenViewState VirtualCurrencyBalancesScreen$lambda$0(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    public static final void VirtualCurrencyBalancesScreenErrorPreview(yo0 p0, int p1) {
        p0.g0(-508614020);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        ComposableSingletons$VirtualCurrencyBalancesScreenKt.getLambda-6$revenuecatui_defaultsRelease();
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(ComposableSingletons$VirtualCurrencyBalancesScreenKt.getLambda-6$revenuecatui_defaultsRelease(..), p0, 6);
      L_1f:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_2c;
        new VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenErrorPreview$1(p1);
        d = new VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenErrorPreview$1(..);
      L_2c:
        return;
    }

    public static final void VirtualCurrencyBalancesScreenLoaded0VCsPreview(yo0 p0, int p1) {
        p0.g0(800159975);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        ComposableSingletons$VirtualCurrencyBalancesScreenKt.getLambda-2$revenuecatui_defaultsRelease();
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(ComposableSingletons$VirtualCurrencyBalancesScreenKt.getLambda-2$revenuecatui_defaultsRelease(..), p0, 6);
      L_1f:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_2c;
        new VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoaded0VCsPreview$1(p1);
        d = new VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoaded0VCsPreview$1(..);
      L_2c:
        return;
    }

    public static final void VirtualCurrencyBalancesScreenLoaded4VCsPreview(yo0 p0, int p1) {
        p0.g0(1776254187);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        ComposableSingletons$VirtualCurrencyBalancesScreenKt.getLambda-3$revenuecatui_defaultsRelease();
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(ComposableSingletons$VirtualCurrencyBalancesScreenKt.getLambda-3$revenuecatui_defaultsRelease(..), p0, 6);
      L_1f:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_2c;
        new VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoaded4VCsPreview$1(p1);
        d = new VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoaded4VCsPreview$1(..);
      L_2c:
        return;
    }

    public static final void VirtualCurrencyBalancesScreenLoadedVCsPreview(yo0 p0, int p1) {
        p0.g0(-1774472093);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        ComposableSingletons$VirtualCurrencyBalancesScreenKt.getLambda-4$revenuecatui_defaultsRelease();
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(ComposableSingletons$VirtualCurrencyBalancesScreenKt.getLambda-4$revenuecatui_defaultsRelease(..), p0, 6);
      L_1f:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_2c;
        new VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoadedVCsPreview$1(p1);
        d = new VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoadedVCsPreview$1(..);
      L_2c:
        return;
    }

    public static final void VirtualCurrencyBalancesScreenLoadingPreview(yo0 p0, int p1) {
        p0.g0(126970760);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        ComposableSingletons$VirtualCurrencyBalancesScreenKt.getLambda-5$revenuecatui_defaultsRelease();
        CustomerCenterPreviewThemeKt.CustomerCenterPreviewTheme(ComposableSingletons$VirtualCurrencyBalancesScreenKt.getLambda-5$revenuecatui_defaultsRelease(..), p0, 6);
      L_1f:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_2c;
        new VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoadingPreview$1(p1);
        d = new VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoadingPreview$1(..);
      L_2c:
        return;
    }

    public static final void access$EmptyStateView(CustomerCenterConfigData$Localization p0, av3 p1, yo0 p2, int p3, int p4) {
        VirtualCurrencyBalancesScreenKt.EmptyStateView(p0, p1, p2, p3, p4);
        return;
    }

    public static final void access$InternalVirtualCurrencyBalancesScreen(CustomerCenterConfigData$Appearance p0, CustomerCenterConfigData$Localization p1, VirtualCurrencyBalancesScreenViewState p2, av3 p3, yo0 p4, int p5, int p6) {
        VirtualCurrencyBalancesScreenKt.InternalVirtualCurrencyBalancesScreen(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    private static final VirtualCurrencyBalancesScreenViewModel getVirtualCurrencyBalancesScreenViewModel(PurchasesType p0, VirtualCurrencyBalancesScreenViewModel p1, yo0 p2, int p3, int p4) {
        p2.e0(-1589946380);
        if (if-eqz(-1589946380)) goto L_14;
        new PurchasesImpl(0, 1, 0);
      L_14:
        if (if-eqz(1)) goto L_54;
        new VirtualCurrencyBalancesScreenViewModelFactory(new PurchasesImpl(..));
        p2.f0(1729797275);
        uh3.a(p2);
        if (if-eqz(uh3.a(..))) goto L_4e;
        if (if-eqz(1729797275)) goto L_37;
        uh3.a(..).getDefaultViewModelCreationExtras();
      L_35:
      L_37:
      L_3a:
        f35.a.getOrCreateKotlinClass(VirtualCurrencyBalancesScreenViewModel.class);
        qc4.A(g35.getOrCreateKotlinClass(..), uh3.a(..), 0, new VirtualCurrencyBalancesScreenViewModelFactory(..), ib2.getDefaultViewModelCreationExtras(..), p2);
        p2.q(0);
      L_4e:
        ra0.p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        return 0;
      L_54:
        p2.q(0);
        return qc4.A(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenViewState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public abstract class VirtualCurrencyBalancesScreenViewState {
}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ComposableSingletons$CreateSupportTicketViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class ComposableSingletons$CreateSupportTicketViewKt {
    public static final ComposableSingletons$CreateSupportTicketViewKt INSTANCE;
    public static u52 lambda-1;

    static <clinit>() {
        new ComposableSingletons$CreateSupportTicketViewKt();
        INSTANCE = new ComposableSingletons$CreateSupportTicketViewKt(..);
        new a(0, -1015639048, ComposableSingletons$CreateSupportTicketViewKt$lambda-1$1.INSTANCE);
        lambda-1 = new a(..);
        return;
    }

    public ComposableSingletons$CreateSupportTicketViewKt() {
        new Object();
        return;
    }

    public final u52 getLambda-1$revenuecatui_defaultsRelease() {
        return ComposableSingletons$CreateSupportTicketViewKt.lambda-1;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ComposableSingletons$CreateSupportTicketViewKt$lambda-1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class ComposableSingletons$CreateSupportTicketViewKt$lambda-1$1 extends Lambda {
    public static final ComposableSingletons$CreateSupportTicketViewKt$lambda-1$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$CreateSupportTicketViewKt$lambda-1$1();
        INSTANCE = new ComposableSingletons$CreateSupportTicketViewKt$lambda-1$1(..);
        return;
    }

    public ComposableSingletons$CreateSupportTicketViewKt$lambda-1$1() {
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        ComposableSingletons$CreateSupportTicketViewKt$lambda-1$1.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(uo5 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-nez(v0)) goto L_19;
        p1.f(p0);
        if (if-eqz(gp0.f(..))) goto L_15;
      L_15:
      L_16:
      L_19:
      L_1d:
        if (if-ne(v2, 18)) goto L_32;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_2e;
      L_2e:
        p1.Y();
        return;
      L_32:
        p1.j(gl0.a);
        p1.j(gl0.a);
        yd4.c(p0, 0, 0, y, v5, z, v7, 0L, v9, 0L, v11, 0L, v13, p1, v15, 462);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ComposableSingletons$CustomerCenterErrorViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class ComposableSingletons$CustomerCenterErrorViewKt {
    public static final ComposableSingletons$CustomerCenterErrorViewKt INSTANCE;
    public static Function2 lambda-1;

    static <clinit>() {
        new ComposableSingletons$CustomerCenterErrorViewKt();
        INSTANCE = new ComposableSingletons$CustomerCenterErrorViewKt(..);
        new a(0, -1516678677, ComposableSingletons$CustomerCenterErrorViewKt$lambda-1$1.INSTANCE);
        lambda-1 = new a(..);
        return;
    }

    public ComposableSingletons$CustomerCenterErrorViewKt() {
        new Object();
        return;
    }

    public final Function2 getLambda-1$revenuecatui_defaultsRelease() {
        return ComposableSingletons$CustomerCenterErrorViewKt.lambda-1;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ComposableSingletons$CustomerCenterErrorViewKt$lambda-1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class ComposableSingletons$CustomerCenterErrorViewKt$lambda-1$1 extends Lambda {
    public static final ComposableSingletons$CustomerCenterErrorViewKt$lambda-1$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$CustomerCenterErrorViewKt$lambda-1$1();
        INSTANCE = new ComposableSingletons$CustomerCenterErrorViewKt$lambda-1$1(..);
        return;
    }

    public ComposableSingletons$CustomerCenterErrorViewKt$lambda-1$1() {
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ComposableSingletons$CustomerCenterErrorViewKt$lambda-1$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(this, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        new PurchasesError(PurchasesErrorCode.UnknownError, "Mock error");
        new CustomerCenterState$Error(new PurchasesError(..));
        CustomerCenterErrorViewKt.CustomerCenterErrorView(new CustomerCenterState$Error(..), p0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ComposableSingletons$CustomerCenterLoadingViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class ComposableSingletons$CustomerCenterLoadingViewKt {
    public static final ComposableSingletons$CustomerCenterLoadingViewKt INSTANCE;
    public static Function2 lambda-1;

    static <clinit>() {
        new ComposableSingletons$CustomerCenterLoadingViewKt();
        INSTANCE = new ComposableSingletons$CustomerCenterLoadingViewKt(..);
        new a(0, -938846909, ComposableSingletons$CustomerCenterLoadingViewKt$lambda-1$1.INSTANCE);
        lambda-1 = new a(..);
        return;
    }

    public ComposableSingletons$CustomerCenterLoadingViewKt() {
        new Object();
        return;
    }

    public final Function2 getLambda-1$revenuecatui_defaultsRelease() {
        return ComposableSingletons$CustomerCenterLoadingViewKt.lambda-1;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ComposableSingletons$CustomerCenterLoadingViewKt$lambda-1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class ComposableSingletons$CustomerCenterLoadingViewKt$lambda-1$1 extends Lambda {
    public static final ComposableSingletons$CustomerCenterLoadingViewKt$lambda-1$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$CustomerCenterLoadingViewKt$lambda-1$1();
        INSTANCE = new ComposableSingletons$CustomerCenterLoadingViewKt$lambda-1$1(..);
        return;
    }

    public ComposableSingletons$CustomerCenterLoadingViewKt$lambda-1$1() {
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ComposableSingletons$CustomerCenterLoadingViewKt$lambda-1$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(this, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        CustomerCenterLoadingViewKt.CustomerCenterLoadingView(p0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ComposableSingletons$VirtualCurrencyBalancesScreenKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class ComposableSingletons$VirtualCurrencyBalancesScreenKt {
    public static final ComposableSingletons$VirtualCurrencyBalancesScreenKt INSTANCE;
    public static u52 lambda-1;
    public static Function2 lambda-2;
    public static Function2 lambda-3;
    public static Function2 lambda-4;
    public static Function2 lambda-5;
    public static Function2 lambda-6;

    static <clinit>() {
        new ComposableSingletons$VirtualCurrencyBalancesScreenKt();
        INSTANCE = new ComposableSingletons$VirtualCurrencyBalancesScreenKt(..);
        new a(0, -1342872368, ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-1$1.INSTANCE);
        lambda-1 = new a(..);
        new a(0, 1446237222, ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-2$1.INSTANCE);
        lambda-2 = new a(..);
        new a(0, -1872635862, ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-3$1.INSTANCE);
        lambda-3 = new a(..);
        new a(0, 1987147076, ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-4$1.INSTANCE);
        lambda-4 = new a(..);
        new a(0, -1907101527, ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-5$1.INSTANCE);
        lambda-5 = new a(..);
        new a(0, 669156317, ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-6$1.INSTANCE);
        lambda-6 = new a(..);
        return;
    }

    public ComposableSingletons$VirtualCurrencyBalancesScreenKt() {
        new Object();
        return;
    }

    public final u52 getLambda-1$revenuecatui_defaultsRelease() {
        return ComposableSingletons$VirtualCurrencyBalancesScreenKt.lambda-1;
    }

    public final Function2 getLambda-2$revenuecatui_defaultsRelease() {
        return ComposableSingletons$VirtualCurrencyBalancesScreenKt.lambda-2;
    }

    public final Function2 getLambda-3$revenuecatui_defaultsRelease() {
        return ComposableSingletons$VirtualCurrencyBalancesScreenKt.lambda-3;
    }

    public final Function2 getLambda-4$revenuecatui_defaultsRelease() {
        return ComposableSingletons$VirtualCurrencyBalancesScreenKt.lambda-4;
    }

    public final Function2 getLambda-5$revenuecatui_defaultsRelease() {
        return ComposableSingletons$VirtualCurrencyBalancesScreenKt.lambda-5;
    }

    public final Function2 getLambda-6$revenuecatui_defaultsRelease() {
        return ComposableSingletons$VirtualCurrencyBalancesScreenKt.lambda-6;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-1$1 extends Lambda {
    public static final ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-1$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-1$1();
        INSTANCE = new ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-1$1(..);
        return;
    }

    public ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-1$1() {
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-1$1.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(y73 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-ne(this, 16)) goto L_17;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_13;
      L_13:
        p1.Y();
        return;
      L_17:
        CustomerCenterLoadingViewKt.CustomerCenterLoadingView(p1, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-2$1 extends Lambda {
    public static final ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-2$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-2$1();
        INSTANCE = new ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-2$1(..);
        return;
    }

    public ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-2$1() {
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-2$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        CustomerCenterConfigTestData.getStandardAppearance();
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getLocalization();
        new VirtualCurrencyBalancesScreenViewState$Loaded(EmptyList.d);
        VirtualCurrencyBalancesScreenKt.access$InternalVirtualCurrencyBalancesScreen(CustomerCenterConfigTestData.getStandardAppearance(..), CustomerCenterConfigData.getLocalization(..), new VirtualCurrencyBalancesScreenViewState$Loaded(..), 0, p0, 0, 8);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-3$1 extends Lambda {
    public static final ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-3$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-3$1();
        INSTANCE = new ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-3$1(..);
        return;
    }

    public ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-3$1() {
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-3$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        CustomerCenterConfigTestData.getStandardAppearance();
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getLocalization();
        CustomerCenterConfigTestData.getFourVirtualCurrencies();
        VirtualCurrencies.getAll();
        VirtualCurrencies.getAll(..).values();
        new ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-3$1$invoke$$inlined$sortedByDescending$1();
        CollectionsKt.i0(Map.values(..), new ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-3$1$invoke$$inlined$sortedByDescending$1(..));
        new VirtualCurrencyBalancesScreenViewState$Loaded(CollectionsKt.i0(..));
        VirtualCurrencyBalancesScreenKt.access$InternalVirtualCurrencyBalancesScreen(CustomerCenterConfigTestData.getStandardAppearance(..), CustomerCenterConfigData.getLocalization(..), new VirtualCurrencyBalancesScreenViewState$Loaded(..), 0, p0, 0, 8);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-3$1$invoke$$inlined$sortedByDescending$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-3$1$invoke$$inlined$sortedByDescending$1 {
    public ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-3$1$invoke$$inlined$sortedByDescending$1() {
        new Object();
        return;
    }

    public final int compare(Object p0, Object p1) {
        p1.getBalance();
        Integer.valueOf(VirtualCurrency.getBalance(..));
        p0.getBalance();
        Integer.valueOf(VirtualCurrency.getBalance(..));
        Integer.valueOf(..).compareTo(Integer.valueOf(..));
        return Comparable.compareTo(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-4$1 extends Lambda {
    public static final ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-4$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-4$1();
        INSTANCE = new ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-4$1(..);
        return;
    }

    public ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-4$1() {
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-4$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        CustomerCenterConfigTestData.getStandardAppearance();
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getLocalization();
        CustomerCenterConfigTestData.getFiveVirtualCurrencies();
        VirtualCurrencies.getAll();
        VirtualCurrencies.getAll(..).values();
        new ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-4$1$invoke$$inlined$sortedByDescending$1();
        CollectionsKt.i0(Map.values(..), new ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-4$1$invoke$$inlined$sortedByDescending$1(..));
        new VirtualCurrencyBalancesScreenViewState$Loaded(CollectionsKt.i0(..));
        VirtualCurrencyBalancesScreenKt.access$InternalVirtualCurrencyBalancesScreen(CustomerCenterConfigTestData.getStandardAppearance(..), CustomerCenterConfigData.getLocalization(..), new VirtualCurrencyBalancesScreenViewState$Loaded(..), 0, p0, 0, 8);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-4$1$invoke$$inlined$sortedByDescending$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-4$1$invoke$$inlined$sortedByDescending$1 {
    public ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-4$1$invoke$$inlined$sortedByDescending$1() {
        new Object();
        return;
    }

    public final int compare(Object p0, Object p1) {
        p1.getBalance();
        Integer.valueOf(VirtualCurrency.getBalance(..));
        p0.getBalance();
        Integer.valueOf(VirtualCurrency.getBalance(..));
        Integer.valueOf(..).compareTo(Integer.valueOf(..));
        return Comparable.compareTo(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-5$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-5$1 extends Lambda {
    public static final ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-5$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-5$1();
        INSTANCE = new ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-5$1(..);
        return;
    }

    public ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-5$1() {
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-5$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        CustomerCenterConfigTestData.getStandardAppearance();
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getLocalization();
        VirtualCurrencyBalancesScreenKt.access$InternalVirtualCurrencyBalancesScreen(CustomerCenterConfigTestData.getStandardAppearance(..), CustomerCenterConfigData.getLocalization(..), VirtualCurrencyBalancesScreenViewState$Loading.INSTANCE, 0, p0, 384, 8);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-6$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-6$1 extends Lambda {
    public static final ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-6$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-6$1();
        INSTANCE = new ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-6$1(..);
        return;
    }

    public ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-6$1() {
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ComposableSingletons$VirtualCurrencyBalancesScreenKt$lambda-6$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        CustomerCenterConfigTestData.getStandardAppearance();
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getLocalization();
        new PurchasesError(PurchasesErrorCode.UnknownError, "Mock error");
        new VirtualCurrencyBalancesScreenViewState$Error(new PurchasesError(..));
        VirtualCurrencyBalancesScreenKt.access$InternalVirtualCurrencyBalancesScreen(CustomerCenterConfigTestData.getStandardAppearance(..), CustomerCenterConfigData.getLocalization(..), new VirtualCurrencyBalancesScreenViewState$Error(..), 0, p0, 0, 8);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketContent$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketContent$2 extends Lambda {
    final int $$changed;
    final DescriptionInputState $descriptionState;
    final EmailInputState $emailState;
    final boolean $isSubmitting;
    final CustomerCenterConfigData$Localization $localization;

    public CreateSupportTicketViewKt$CreateSupportTicketContent$2(EmailInputState p0, DescriptionInputState p1, boolean p2, CustomerCenterConfigData$Localization p3, int p4) {
        $emailState = p0;
        $descriptionState = p1;
        $isSubmitting = p2;
        $localization = p3;
        $$changed = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CreateSupportTicketViewKt$CreateSupportTicketContent$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CreateSupportTicketViewKt.access$CreateSupportTicketContent($emailState, $descriptionState, $isSubmitting, $localization, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView$1$1$1 extends Lambda {
    final uy3 $email$delegate;
    final uy3 $emailDirty$delegate;

    public CreateSupportTicketViewKt$CreateSupportTicketView$1$1$1(uy3 p0, uy3 p1) {
        $email$delegate = p0;
        $emailDirty$delegate = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        CreateSupportTicketViewKt$CreateSupportTicketView$1$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(String p0) {
        p0.getClass();
        CreateSupportTicketViewKt.access$CreateSupportTicketView$lambda$2($email$delegate, p0);
        CreateSupportTicketViewKt.access$CreateSupportTicketView$lambda$3($emailDirty$delegate);
        if (if-nez(CreateSupportTicketViewKt.access$CreateSupportTicketView$lambda$3(..))) goto L_16;
        CreateSupportTicketViewKt.access$CreateSupportTicketView$lambda$4($emailDirty$delegate, 1);
      L_16:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView$1$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView$1$2$1 extends Lambda {
    final uy3 $emailHasFocus$delegate;

    public CreateSupportTicketViewKt$CreateSupportTicketView$1$2$1(uy3 p0) {
        $emailHasFocus$delegate = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        p0.booleanValue();
        CreateSupportTicketViewKt$CreateSupportTicketView$1$2$1.invoke(Boolean.booleanValue(..));
        return Unit.a;
    }

    public final void invoke(boolean p0) {
        CreateSupportTicketViewKt.access$CreateSupportTicketView$lambda$6($emailHasFocus$delegate, p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView$1$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView$1$3$1 extends Lambda {
    final uy3 $description$delegate;

    public CreateSupportTicketViewKt$CreateSupportTicketView$1$3$1(uy3 p0) {
        $description$delegate = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        CreateSupportTicketViewKt$CreateSupportTicketView$1$3$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(String p0) {
        p0.getClass();
        p0.length();
        if (if-gt(String.length(..), 250)) goto L_10;
        CreateSupportTicketViewKt.access$CreateSupportTicketView$lambda$9($description$delegate, p0);
      L_10:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1 extends Lambda {
    final CreateSupportTicketData $data;
    final uy3 $description$delegate;
    final uy3 $email$delegate;
    final uy3 $hasError$delegate;
    final uy3 $isSubmitting$delegate;

    public CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1(CreateSupportTicketData p0, uy3 p1, uy3 p2, uy3 p3, uy3 p4) {
        $data = p0;
        $isSubmitting$delegate = p1;
        $hasError$delegate = p2;
        $email$delegate = p3;
        $description$delegate = p4;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        CreateSupportTicketViewKt.access$CreateSupportTicketView$lambda$11($isSubmitting$delegate, 1);
        CreateSupportTicketViewKt.access$CreateSupportTicketView$lambda$13($hasError$delegate, 0);
        $data.getOnSubmit();
        CreateSupportTicketViewKt.access$CreateSupportTicketView$lambda$1($email$delegate);
        StringsKt.h0(CreateSupportTicketViewKt.access$CreateSupportTicketView$lambda$1(..));
        StringsKt.h0(..).toString();
        CreateSupportTicketViewKt.access$CreateSupportTicketView$lambda$8($description$delegate);
        new CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1$2($isSubmitting$delegate, $hasError$delegate);
        v52.invoke(Object.toString(..), CreateSupportTicketViewKt.access$CreateSupportTicketView$lambda$8(..), CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1$1.INSTANCE, new CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1$2(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1$1 extends Lambda {
    public static final CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1$1 INSTANCE;

    static <clinit>() {
        new CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1$1();
        INSTANCE = new CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1$1(..);
        return;
    }

    public CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1$2 extends Lambda {
    final uy3 $hasError$delegate;
    final uy3 $isSubmitting$delegate;

    public CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1$2(uy3 p0, uy3 p1) {
        $isSubmitting$delegate = p0;
        $hasError$delegate = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CreateSupportTicketViewKt$CreateSupportTicketView$1$4$1$2.invoke();
        return Unit.a;
    }

    public final void invoke() {
        CreateSupportTicketViewKt.access$CreateSupportTicketView$lambda$11($isSubmitting$delegate, 0);
        CreateSupportTicketViewKt.access$CreateSupportTicketView$lambda$13($hasError$delegate, 1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView$1$5$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView$1$5$1 extends Lambda {
    final uy3 $hasError$delegate;

    public CreateSupportTicketViewKt$CreateSupportTicketView$1$5$1(uy3 p0) {
        $hasError$delegate = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CreateSupportTicketViewKt$CreateSupportTicketView$1$5$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        CreateSupportTicketViewKt.access$CreateSupportTicketView$lambda$13($hasError$delegate, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final CreateSupportTicketData $data;
    final String $initialDescription;
    final String $initialEmail;
    final CustomerCenterConfigData$Localization $localization;
    final av3 $modifier;

    public CreateSupportTicketViewKt$CreateSupportTicketView$2(CreateSupportTicketData p0, CustomerCenterConfigData$Localization p1, av3 p2, String p3, String p4, int p5, int p6) {
        $data = p0;
        $localization = p1;
        $modifier = p2;
        $initialEmail = p3;
        $initialDescription = p4;
        $$changed = p5;
        $$default = p6;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CreateSupportTicketViewKt$CreateSupportTicketView$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CreateSupportTicketViewKt.CreateSupportTicketView($data, $localization, $modifier, $initialEmail, $initialDescription, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView$description$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView$description$2$1 extends Lambda {
    final String $initialDescription;

    public CreateSupportTicketViewKt$CreateSupportTicketView$description$2$1(String p0) {
        $initialDescription = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CreateSupportTicketViewKt$CreateSupportTicketView$description$2$1.invoke();
        return CreateSupportTicketViewKt$CreateSupportTicketView$description$2$1.invoke(..);
    }

    public final uy3 invoke() {
        h.g($initialDescription);
        return h.g(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView$email$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView$email$2$1 extends Lambda {
    final String $initialEmail;

    public CreateSupportTicketViewKt$CreateSupportTicketView$email$2$1(String p0) {
        $initialEmail = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CreateSupportTicketViewKt$CreateSupportTicketView$email$2$1.invoke();
        return CreateSupportTicketViewKt$CreateSupportTicketView$email$2$1.invoke(..);
    }

    public final uy3 invoke() {
        h.g($initialEmail);
        return h.g(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView$emailDirty$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView$emailDirty$2 extends Lambda {
    public static final CreateSupportTicketViewKt$CreateSupportTicketView$emailDirty$2 INSTANCE;

    static <clinit>() {
        new CreateSupportTicketViewKt$CreateSupportTicketView$emailDirty$2();
        INSTANCE = new CreateSupportTicketViewKt$CreateSupportTicketView$emailDirty$2(..);
        return;
    }

    public CreateSupportTicketViewKt$CreateSupportTicketView$emailDirty$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CreateSupportTicketViewKt$CreateSupportTicketView$emailDirty$2.invoke();
        return CreateSupportTicketViewKt$CreateSupportTicketView$emailDirty$2.invoke(..);
    }

    public final uy3 invoke() {
        h.g(Boolean.FALSE);
        return h.g(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView$emailHasFocus$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView$emailHasFocus$2 extends Lambda {
    public static final CreateSupportTicketViewKt$CreateSupportTicketView$emailHasFocus$2 INSTANCE;

    static <clinit>() {
        new CreateSupportTicketViewKt$CreateSupportTicketView$emailHasFocus$2();
        INSTANCE = new CreateSupportTicketViewKt$CreateSupportTicketView$emailHasFocus$2(..);
        return;
    }

    public CreateSupportTicketViewKt$CreateSupportTicketView$emailHasFocus$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CreateSupportTicketViewKt$CreateSupportTicketView$emailHasFocus$2.invoke();
        return CreateSupportTicketViewKt$CreateSupportTicketView$emailHasFocus$2.invoke(..);
    }

    public final uy3 invoke() {
        h.g(Boolean.FALSE);
        return h.g(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView$hasError$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView$hasError$2 extends Lambda {
    public static final CreateSupportTicketViewKt$CreateSupportTicketView$hasError$2 INSTANCE;

    static <clinit>() {
        new CreateSupportTicketViewKt$CreateSupportTicketView$hasError$2();
        INSTANCE = new CreateSupportTicketViewKt$CreateSupportTicketView$hasError$2(..);
        return;
    }

    public CreateSupportTicketViewKt$CreateSupportTicketView$hasError$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CreateSupportTicketViewKt$CreateSupportTicketView$hasError$2.invoke();
        return CreateSupportTicketViewKt$CreateSupportTicketView$hasError$2.invoke(..);
    }

    public final uy3 invoke() {
        h.g(Boolean.FALSE);
        return h.g(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView$isSubmitting$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView$isSubmitting$2 extends Lambda {
    public static final CreateSupportTicketViewKt$CreateSupportTicketView$isSubmitting$2 INSTANCE;

    static <clinit>() {
        new CreateSupportTicketViewKt$CreateSupportTicketView$isSubmitting$2();
        INSTANCE = new CreateSupportTicketViewKt$CreateSupportTicketView$isSubmitting$2(..);
        return;
    }

    public CreateSupportTicketViewKt$CreateSupportTicketView$isSubmitting$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CreateSupportTicketViewKt$CreateSupportTicketView$isSubmitting$2.invoke();
        return CreateSupportTicketViewKt$CreateSupportTicketView$isSubmitting$2.invoke(..);
    }

    public final uy3 invoke() {
        h.g(Boolean.FALSE);
        return h.g(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView_Preview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView_Preview$1 extends Lambda {
    final CreateSupportTicketData $mockData;

    public CreateSupportTicketViewKt$CreateSupportTicketView_Preview$1(CreateSupportTicketData p0) {
        $mockData = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CreateSupportTicketViewKt$CreateSupportTicketView_Preview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        p0.j(gl0.a);
        nx3.q(b.c, n, p0, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_52;
        p0.k(d.b);
      L_52:
        p0.r0();
      L_55:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_73;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_76;
      L_73:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_76:
        ha4.z(p0, b.d(..), d.d);
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getLocalization();
        CreateSupportTicketViewKt.CreateSupportTicketView($mockData, CustomerCenterConfigData.getLocalization(..), 0, 0, 0, p0, 0, 28);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView_Preview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView_Preview$2 extends Lambda {
    final int $$changed;

    public CreateSupportTicketViewKt$CreateSupportTicketView_Preview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CreateSupportTicketViewKt$CreateSupportTicketView_Preview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CreateSupportTicketViewKt.access$CreateSupportTicketView_Preview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$1 extends Lambda {
    public static final CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$1 INSTANCE;

    static <clinit>() {
        new CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$1();
        INSTANCE = new CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$1(..);
        return;
    }

    public CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$1() {
        new Lambda(4);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2, Object p3) {
        CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$1.invoke(p0, p1, p2, p3);
        return Unit.a;
    }

    public final void invoke(String p0, String p1, Function0 p2, Function0 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$2 extends Lambda {
    public static final CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$2 INSTANCE;

    static <clinit>() {
        new CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$2();
        INSTANCE = new CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$2(..);
        return;
    }

    public CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$2.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$3 extends Lambda {
    public static final CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$3 INSTANCE;

    static <clinit>() {
        new CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$3();
        INSTANCE = new CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$3(..);
        return;
    }

    public CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$3() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CreateSupportTicketViewKt$CreateSupportTicketView_Preview$mockData$3.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$1 extends Lambda {
    final CreateSupportTicketData $mockData;

    public CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$1(CreateSupportTicketData p0) {
        $mockData = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        p0.j(gl0.a);
        nx3.q(b.c, n, p0, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_52;
        p0.k(d.b);
      L_52:
        p0.r0();
      L_55:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_73;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_76;
      L_73:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_76:
        ha4.z(p0, b.d(..), d.d);
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 3, 0);
        CustomerCenterConfigData.getLocalization();
        CreateSupportTicketViewKt.CreateSupportTicketView($mockData, CustomerCenterConfigData.getLocalization(..), 0, "user@example.com", "I'm having an issue with my subscription.", p0, 27648, 4);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$2 extends Lambda {
    final int $$changed;

    public CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CreateSupportTicketViewKt.access$CreateSupportTicketView_WithDataPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$1 extends Lambda {
    public static final CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$1 INSTANCE;

    static <clinit>() {
        new CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$1();
        INSTANCE = new CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$1(..);
        return;
    }

    public CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$1() {
        new Lambda(4);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2, Object p3) {
        CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$1.invoke(p0, p1, p2, p3);
        return Unit.a;
    }

    public final void invoke(String p0, String p1, Function0 p2, Function0 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$2 extends Lambda {
    public static final CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$2 INSTANCE;

    static <clinit>() {
        new CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$2();
        INSTANCE = new CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$2(..);
        return;
    }

    public CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$2.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$3 extends Lambda {
    public static final CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$3 INSTANCE;

    static <clinit>() {
        new CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$3();
        INSTANCE = new CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$3(..);
        return;
    }

    public CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$3() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CreateSupportTicketViewKt$CreateSupportTicketView_WithDataPreview$mockData$3.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$DescriptionInputField$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$DescriptionInputField$1$1 extends Lambda {
    final zt5 $currentOnSubmit$delegate;
    final DescriptionInputState $state;

    public CreateSupportTicketViewKt$DescriptionInputField$1$1(DescriptionInputState p0, zt5 p1) {
        $state = p0;
        $currentOnSubmit$delegate = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        CreateSupportTicketViewKt$DescriptionInputField$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(q13 p0) {
        p0.getClass();
        $state.getShowDone();
        if (if-eqz(DescriptionInputState.getShowDone(..))) goto L_20;
        $state.getDescription();
        StringsKt.N(DescriptionInputState.getDescription(..));
        if (if-nez(StringsKt.N(..))) goto L_20;
        CreateSupportTicketViewKt.access$DescriptionInputField$lambda$23($currentOnSubmit$delegate);
        Function0.invoke();
      L_20:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$DescriptionInputField$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$DescriptionInputField$2 extends Lambda {
    final CustomerCenterConfigData$Localization $localization;

    public CreateSupportTicketViewKt$DescriptionInputField$2(CustomerCenterConfigData$Localization p0) {
        $localization = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CreateSupportTicketViewKt$DescriptionInputField$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_f;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_12;
      L_f:
      L_12:
        gp0.Y();
        return;
      L_16:
        $localization.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.DESCRIPTION);
        h76.b(CustomerCenterConfigData$Localization.commonLocalizedString(..), 0, 0L, v5, 0L, v7, 0, 0L, v10, 0, 0L, v13, 0, 0, 0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$DescriptionInputField$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$DescriptionInputField$3 extends Lambda {
    final String $remainingCharsText;

    public CreateSupportTicketViewKt$DescriptionInputField$3(String p0) {
        $remainingCharsText = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CreateSupportTicketViewKt$DescriptionInputField$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_f;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_12;
      L_f:
      L_12:
        gp0.Y();
        return;
      L_16:
        p0.j(fh6.a);
        h76.b($remainingCharsText, 0, 0L, v3, 0L, v5, 0, 0L, v8, 0, 0L, v11, 0, 0, 0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$DescriptionInputField$4
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$DescriptionInputField$4 extends Lambda {
    final int $$changed;
    final CustomerCenterConfigData$Localization $localization;
    final DescriptionInputState $state;

    public CreateSupportTicketViewKt$DescriptionInputField$4(DescriptionInputState p0, CustomerCenterConfigData$Localization p1, int p2) {
        $state = p0;
        $localization = p1;
        $$changed = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CreateSupportTicketViewKt$DescriptionInputField$4.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CreateSupportTicketViewKt.access$DescriptionInputField($state, $localization, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$EmailInputField$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$EmailInputField$1 extends Lambda {
    final CustomerCenterConfigData$Localization $localization;

    public CreateSupportTicketViewKt$EmailInputField$1(CustomerCenterConfigData$Localization p0) {
        $localization = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CreateSupportTicketViewKt$EmailInputField$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_f;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_12;
      L_f:
      L_12:
        gp0.Y();
        return;
      L_16:
        $localization.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.INVALID_EMAIL_ERROR);
        h76.b(CustomerCenterConfigData$Localization.commonLocalizedString(..), 0, 0L, v5, 0L, v7, 0, 0L, v10, 0, 0L, v13, 0, 0, 0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$EmailInputField$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$EmailInputField$2$1 extends Lambda {
    final EmailInputState $state;

    public CreateSupportTicketViewKt$EmailInputField$2$1(EmailInputState p0) {
        $state = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        CreateSupportTicketViewKt$EmailInputField$2$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(k02 p0) {
        p0.getClass();
        $state.getOnFocusChanged();
        p0.b();
        Boolean.valueOf(FocusStateImpl.b(..));
        Function1.invoke(Boolean.valueOf(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$EmailInputField$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$EmailInputField$3$1 extends Lambda {
    final yz1 $focusManager;

    public CreateSupportTicketViewKt$EmailInputField$3$1(yz1 p0) {
        $focusManager = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        CreateSupportTicketViewKt$EmailInputField$3$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(q13 p0) {
        p0.getClass();
        $focusManager.i(6, 1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$EmailInputField$4
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$EmailInputField$4 extends Lambda {
    final CustomerCenterConfigData$Localization $localization;

    public CreateSupportTicketViewKt$EmailInputField$4(CustomerCenterConfigData$Localization p0) {
        $localization = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CreateSupportTicketViewKt$EmailInputField$4.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_f;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_12;
      L_f:
      L_12:
        gp0.Y();
        return;
      L_16:
        $localization.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.EMAIL);
        h76.b(CustomerCenterConfigData$Localization.commonLocalizedString(..), 0, 0L, v5, 0L, v7, 0, 0L, v10, 0, 0L, v13, 0, 0, 0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$EmailInputField$5
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$EmailInputField$5 extends Lambda {
    final CustomerCenterConfigData$Localization $localization;

    public CreateSupportTicketViewKt$EmailInputField$5(CustomerCenterConfigData$Localization p0) {
        $localization = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CreateSupportTicketViewKt$EmailInputField$5.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_f;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_12;
      L_f:
      L_12:
        gp0.Y();
        return;
      L_16:
        $localization.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.ENTER_EMAIL);
        h76.b(CustomerCenterConfigData$Localization.commonLocalizedString(..), 0, 0L, v5, 0L, v7, 0, 0L, v10, 0, 0L, v13, 0, 0, 0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$EmailInputField$6
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$EmailInputField$6 extends Lambda {
    final int $$changed;
    final yz1 $focusManager;
    final CustomerCenterConfigData$Localization $localization;
    final EmailInputState $state;

    public CreateSupportTicketViewKt$EmailInputField$6(EmailInputState p0, CustomerCenterConfigData$Localization p1, yz1 p2, int p3) {
        $state = p0;
        $localization = p1;
        $focusManager = p2;
        $$changed = p3;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CreateSupportTicketViewKt$EmailInputField$6.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CreateSupportTicketViewKt.access$EmailInputField($state, $localization, $focusManager, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$ErrorSnackbar$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$ErrorSnackbar$1$1 extends SuspendLambda {
    final zt5 $currentOnErrorShow$delegate;
    final String $errorMessage;
    final g0 $errorSnackbarHostState;
    final boolean $hasError;
    int label;

    public CreateSupportTicketViewKt$ErrorSnackbar$1$1(boolean p0, g0 p1, String p2, zt5 p3, nv0 p4) {
        $hasError = p0;
        $errorSnackbarHostState = p1;
        $errorMessage = p2;
        $currentOnErrorShow$delegate = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CreateSupportTicketViewKt$ErrorSnackbar$1$1($hasError, $errorSnackbarHostState, $errorMessage, $currentOnErrorShow$delegate, p1);
        return new CreateSupportTicketViewKt$ErrorSnackbar$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        CreateSupportTicketViewKt$ErrorSnackbar$1$1.invoke(p0, p1);
        return CreateSupportTicketViewKt$ErrorSnackbar$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        CreateSupportTicketViewKt$ErrorSnackbar$1$1.create(p0, p1);
        CreateSupportTicketViewKt$ErrorSnackbar$1$1.invokeSuspend(Unit.a);
        return CreateSupportTicketViewKt$ErrorSnackbar$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_d;
        b.b(p0);
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        if (if-eqz($hasError)) goto L_31;
        label = 1;
        g0.b($errorSnackbarHostState, $errorMessage, 0);
        if (if-ne(g0.b(..), CoroutineSingletons.d)) goto L_28;
        return CoroutineSingletons.d;
      L_28:
        CreateSupportTicketViewKt.access$ErrorSnackbar$lambda$26($currentOnErrorShow$delegate);
        Function0.invoke();
      L_31:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$ErrorSnackbar$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$ErrorSnackbar$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final boolean $hasError;
    final CustomerCenterConfigData$Localization $localization;
    final av3 $modifier;
    final Function0 $onErrorShow;

    public CreateSupportTicketViewKt$ErrorSnackbar$2(boolean p0, Function0 p1, CustomerCenterConfigData$Localization p2, av3 p3, int p4, int p5) {
        $hasError = p0;
        $onErrorShow = p1;
        $localization = p2;
        $modifier = p3;
        $$changed = p4;
        $$default = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CreateSupportTicketViewKt$ErrorSnackbar$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CreateSupportTicketViewKt.access$ErrorSnackbar($hasError, $onErrorShow, $localization, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CreateSupportTicketViewKt$SubmitTicketButton$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CreateSupportTicketViewKt$SubmitTicketButton$1 extends Lambda {
    final int $$changed;
    final String $description;
    final String $email;
    final boolean $isSubmitting;
    final CustomerCenterConfigData$Localization $localization;
    final Function0 $onSubmit;

    public CreateSupportTicketViewKt$SubmitTicketButton$1(String p0, String p1, boolean p2, Function0 p3, CustomerCenterConfigData$Localization p4, int p5) {
        $email = p0;
        $description = p1;
        $isSubmitting = p2;
        $onSubmit = p3;
        $localization = p4;
        $$changed = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CreateSupportTicketViewKt$SubmitTicketButton$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CreateSupportTicketViewKt.access$SubmitTicketButton($email, $description, $isSubmitting, $onSubmit, $localization, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CustomerCenterErrorViewKt$CustomerCenterErrorView$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CustomerCenterErrorViewKt$CustomerCenterErrorView$1 extends Lambda {
    final int $$changed;
    final CustomerCenterState$Error $state;

    public CustomerCenterErrorViewKt$CustomerCenterErrorView$1(CustomerCenterState$Error p0, int p1) {
        $state = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CustomerCenterErrorViewKt$CustomerCenterErrorView$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CustomerCenterErrorViewKt.CustomerCenterErrorView($state, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CustomerCenterErrorViewKt$CustomerCenterErrorViewPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CustomerCenterErrorViewKt$CustomerCenterErrorViewPreview$1 extends Lambda {
    final int $$changed;

    public CustomerCenterErrorViewKt$CustomerCenterErrorViewPreview$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CustomerCenterErrorViewKt$CustomerCenterErrorViewPreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CustomerCenterErrorViewKt.CustomerCenterErrorViewPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CustomerCenterLoadingViewKt$CustomerCenterLoadingView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CustomerCenterLoadingViewKt$CustomerCenterLoadingView$2 extends Lambda {
    final int $$changed;

    public CustomerCenterLoadingViewKt$CustomerCenterLoadingView$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CustomerCenterLoadingViewKt$CustomerCenterLoadingView$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CustomerCenterLoadingViewKt.CustomerCenterLoadingView(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CustomerCenterLoadingViewKt$CustomerCenterLoadingViewPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CustomerCenterLoadingViewKt$CustomerCenterLoadingViewPreview$1 extends Lambda {
    final int $$changed;

    public CustomerCenterLoadingViewKt$CustomerCenterLoadingViewPreview$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CustomerCenterLoadingViewKt$CustomerCenterLoadingViewPreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CustomerCenterLoadingViewKt.CustomerCenterLoadingViewPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CustomerCenterLoadingViewKt$LoadingButtonsPlaceholder$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CustomerCenterLoadingViewKt$LoadingButtonsPlaceholder$2 extends Lambda {
    final int $$changed;
    final Fade $fadeHighlight;
    final long $placeholderColor;

    public CustomerCenterLoadingViewKt$LoadingButtonsPlaceholder$2(long p0, Fade p1, int p2) {
        $placeholderColor = p0;
        $fadeHighlight = p1;
        $$changed = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CustomerCenterLoadingViewKt$LoadingButtonsPlaceholder$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CustomerCenterLoadingViewKt.access$LoadingButtonsPlaceholder-Iv8Zu3U($placeholderColor, v1, $fadeHighlight, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CustomerCenterLoadingViewKt$LoadingCardPlaceholder$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CustomerCenterLoadingViewKt$LoadingCardPlaceholder$1 extends Lambda {
    final Fade $fadeHighlight;
    final long $placeholderColor;

    public CustomerCenterLoadingViewKt$LoadingCardPlaceholder$1(long p0, Fade p1) {
        $placeholderColor = p0;
        $fadeHighlight = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CustomerCenterLoadingViewKt$LoadingCardPlaceholder$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        CustomerCenterConstants$Card.getCARD_PADDING-D9Ej5fM();
        qa7.Q(xu3.d, CustomerCenterConstants$Card.getCARD_PADDING-D9Ej5fM(..));
        ol0.a(wo.c, g26.T, p0, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, qa7.Q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_4d;
        p0.k(d.b);
      L_4d:
        p0.r0();
      L_50:
        ha4.z(p0, ol0.a(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_6e;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_71;
      L_6e:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_71:
        ha4.z(p0, b.d(..), d.d);
        CustomerCenterLoadingViewKt.access$LoadingCardTitleRow-Iv8Zu3U($placeholderColor, v3, $fadeHighlight, p0, 64);
        LoadingViewConstants.INSTANCE.getSUBTITLE_WIDTH-D9Ej5fM();
        b.s(xu3.d, LoadingViewConstants.getSUBTITLE_WIDTH-D9Ej5fM(..));
        LoadingViewConstants.INSTANCE.getBODY_HEIGHT-D9Ej5fM();
        b.g(b.s(..), LoadingViewConstants.getBODY_HEIGHT-D9Ej5fM(..));
        LoadingViewConstants.INSTANCE.getPLACEHOLDER_SHAPE();
        PlaceholderKt.placeholder-TgFrcIs(b.g(..), 1, $placeholderColor, v3, LoadingViewConstants.getPLACEHOLDER_SHAPE(..), $fadeHighlight, 0, 0, p0, 35894, 48);
        x40.a(PlaceholderKt.placeholder-TgFrcIs(..), p0, 0);
        b.g(xu3.d, 6.0f);
        nf4.b(p0, b.g(..));
        LoadingViewConstants.INSTANCE.getSTORE_WIDTH-D9Ej5fM();
        b.s(xu3.d, LoadingViewConstants.getSTORE_WIDTH-D9Ej5fM(..));
        LoadingViewConstants.INSTANCE.getBODY_HEIGHT-D9Ej5fM();
        b.g(b.s(..), LoadingViewConstants.getBODY_HEIGHT-D9Ej5fM(..));
        LoadingViewConstants.INSTANCE.getPLACEHOLDER_SHAPE();
        PlaceholderKt.placeholder-TgFrcIs(b.g(..), 1, $placeholderColor, v3, LoadingViewConstants.getPLACEHOLDER_SHAPE(..), $fadeHighlight, 0, 0, p0, 35894, 48);
        x40.a(PlaceholderKt.placeholder-TgFrcIs(..), p0, 0);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CustomerCenterLoadingViewKt$LoadingCardPlaceholder$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CustomerCenterLoadingViewKt$LoadingCardPlaceholder$2 extends Lambda {
    final int $$changed;
    final Fade $fadeHighlight;
    final long $placeholderColor;

    public CustomerCenterLoadingViewKt$LoadingCardPlaceholder$2(long p0, Fade p1, int p2) {
        $placeholderColor = p0;
        $fadeHighlight = p1;
        $$changed = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CustomerCenterLoadingViewKt$LoadingCardPlaceholder$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CustomerCenterLoadingViewKt.access$LoadingCardPlaceholder-Iv8Zu3U($placeholderColor, v1, $fadeHighlight, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.CustomerCenterLoadingViewKt$LoadingCardTitleRow$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class CustomerCenterLoadingViewKt$LoadingCardTitleRow$2 extends Lambda {
    final int $$changed;
    final Fade $fadeHighlight;
    final long $placeholderColor;

    public CustomerCenterLoadingViewKt$LoadingCardTitleRow$2(long p0, Fade p1, int p2) {
        $placeholderColor = p0;
        $fadeHighlight = p1;
        $$changed = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CustomerCenterLoadingViewKt$LoadingCardTitleRow$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CustomerCenterLoadingViewKt.access$LoadingCardTitleRow-Iv8Zu3U($placeholderColor, v1, $fadeHighlight, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.DescriptionInputState$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class DescriptionInputState$1 extends Lambda {
    public static final DescriptionInputState$1 INSTANCE;

    static <clinit>() {
        new DescriptionInputState$1();
        INSTANCE = new DescriptionInputState$1(..);
        return;
    }

    public DescriptionInputState$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DescriptionInputState$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.FeedbackSurveyViewKt$FeedbackSurveyButtonsView$1$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class FeedbackSurveyViewKt$FeedbackSurveyButtonsView$1$1$1$1 extends Lambda {
    final Function1 $onAnswerSubmit;
    final CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option $option;

    public FeedbackSurveyViewKt$FeedbackSurveyButtonsView$1$1$1$1(Function1 p0, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option p1) {
        $onAnswerSubmit = p0;
        $option = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        FeedbackSurveyViewKt$FeedbackSurveyButtonsView$1$1$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $onAnswerSubmit.invoke($option);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.FeedbackSurveyViewKt$FeedbackSurveyButtonsView$1$1$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class FeedbackSurveyViewKt$FeedbackSurveyButtonsView$1$1$2 extends Lambda {
    final String $loadingOption;
    final CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option $option;

    public FeedbackSurveyViewKt$FeedbackSurveyButtonsView$1$1$2(String p0, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option p1) {
        $loadingOption = p0;
        $option = p1;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        FeedbackSurveyViewKt$FeedbackSurveyButtonsView$1$1$2.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(o95 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-ne(v1, 16)) goto L_1a;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_16;
      L_16:
        p1.Y();
        return;
      L_1a:
        $option.getId();
        Intrinsics.c($loadingOption, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option.getId(..));
        if (if-eqz(Intrinsics.c(..))) goto L_44;
        p1.e0(1330910285);
        ku4.b(0, 0L, v5, 0, 0L, v8, 0, p1, 0, 31);
        p1.q(0);
        return;
      L_44:
        p1.e0(1330982422);
        $option.getTitle();
        h76.b(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option.getTitle(..), 0, 0L, v14, 0L, v16, 0, 0L, v19, 0, 0L, v22, 0, 0, 0, 0);
        p1.q(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.FeedbackSurveyViewKt$FeedbackSurveyButtonsView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class FeedbackSurveyViewKt$FeedbackSurveyButtonsView$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final String $loadingOption;
    final av3 $modifier;
    final Function1 $onAnswerSubmit;
    final List $options;

    public FeedbackSurveyViewKt$FeedbackSurveyButtonsView$2(List p0, Function1 p1, String p2, av3 p3, int p4, int p5) {
        $options = p0;
        $onAnswerSubmit = p1;
        $loadingOption = p2;
        $modifier = p3;
        $$changed = p4;
        $$default = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        FeedbackSurveyViewKt$FeedbackSurveyButtonsView$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        FeedbackSurveyViewKt.FeedbackSurveyButtonsView($options, $onAnswerSubmit, $loadingOption, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.FeedbackSurveyViewKt$FeedbackSurveyPreview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class FeedbackSurveyViewKt$FeedbackSurveyPreview$2 extends Lambda {
    public static final FeedbackSurveyViewKt$FeedbackSurveyPreview$2 INSTANCE;

    static <clinit>() {
        new FeedbackSurveyViewKt$FeedbackSurveyPreview$2();
        INSTANCE = new FeedbackSurveyViewKt$FeedbackSurveyPreview$2(..);
        return;
    }

    public FeedbackSurveyViewKt$FeedbackSurveyPreview$2() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        FeedbackSurveyViewKt$FeedbackSurveyPreview$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option p0) {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.FeedbackSurveyViewKt$FeedbackSurveyPreview$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class FeedbackSurveyViewKt$FeedbackSurveyPreview$3 extends Lambda {
    final int $$changed;

    public FeedbackSurveyViewKt$FeedbackSurveyPreview$3(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        FeedbackSurveyViewKt$FeedbackSurveyPreview$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        FeedbackSurveyViewKt.FeedbackSurveyPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.FeedbackSurveyViewKt$FeedbackSurveyView$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class FeedbackSurveyViewKt$FeedbackSurveyView$1$1$1 extends Lambda {
    final FeedbackSurveyData $data;
    final uy3 $loadingOption$delegate;

    public FeedbackSurveyViewKt$FeedbackSurveyView$1$1$1(FeedbackSurveyData p0, uy3 p1) {
        $data = p0;
        $loadingOption$delegate = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        FeedbackSurveyViewKt$FeedbackSurveyView$1$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option p0) {
        p0.getClass();
        p0.getId();
        FeedbackSurveyViewKt.access$FeedbackSurveyView$lambda$2($loadingOption$delegate, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$Option.getId(..));
        $data.getOnAnswerSubmitted();
        Function1.invoke(p0);
        FeedbackSurveyViewKt.access$FeedbackSurveyView$lambda$2($loadingOption$delegate, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.FeedbackSurveyViewKt$FeedbackSurveyView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class FeedbackSurveyViewKt$FeedbackSurveyView$2 extends Lambda {
    final int $$changed;
    final FeedbackSurveyData $data;

    public FeedbackSurveyViewKt$FeedbackSurveyView$2(FeedbackSurveyData p0, int p1) {
        $data = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        FeedbackSurveyViewKt$FeedbackSurveyView$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        FeedbackSurveyViewKt.FeedbackSurveyView($data, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$1$1$1 extends Lambda {
    final Function1 $onAction;
    final CustomerCenterAction$PathButtonPressed $pathButtonPressed;

    public ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$1$1$1(Function1 p0, CustomerCenterAction$PathButtonPressed p1) {
        $onAction = p0;
        $pathButtonPressed = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$1$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $onAction.invoke($pathButtonPressed);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$2$1 extends Lambda {
    final Function1 $onAction;

    public ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$2$1(Function1 p0) {
        $onAction = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$2$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $onAction.invoke(CustomerCenterAction$ShowSupportTicketCreation.INSTANCE);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$3$1 extends Lambda {
    final String $contactEmail;
    final Function1 $onAction;

    public ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$3$1(Function1 p0, String p1) {
        $onAction = p0;
        $contactEmail = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$1$3$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        new CustomerCenterAction$ContactSupport($contactEmail);
        $onAction.invoke(new CustomerCenterAction$ContactSupport(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final boolean $addContactButton;
    final boolean $addCreateTicketButton;
    final PurchaseInformation $associatedPurchaseInformation;
    final String $contactEmail;
    final CustomerCenterConfigData$Localization $localization;
    final Function1 $onAction;
    final List $supportedPaths;

    public ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$2(PurchaseInformation p0, List p1, CustomerCenterConfigData$Localization p2, String p3, boolean p4, boolean p5, Function1 p6, int p7, int p8) {
        $associatedPurchaseInformation = p0;
        $supportedPaths = p1;
        $localization = p2;
        $contactEmail = p3;
        $addContactButton = p4;
        $addCreateTicketButton = p5;
        $onAction = p6;
        $$changed = p7;
        $$default = p8;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ManageSubscriptionsButtonsViewKt$ManageSubscriptionsButtonsView$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ManageSubscriptionsButtonsViewKt.ManageSubscriptionsButtonsView($associatedPurchaseInformation, $supportedPaths, $localization, $contactEmail, $addContactButton, $addCreateTicketButton, $onAction, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.NoActiveUserManagementViewKt$ContentUnavailableView$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class NoActiveUserManagementViewKt$ContentUnavailableView$1 extends Lambda {
    final String $description;
    final String $title;

    public NoActiveUserManagementViewKt$ContentUnavailableView$1(String p0, String p1) {
        $title = p0;
        $description = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        NoActiveUserManagementViewKt$ContentUnavailableView$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v1, 2)) goto L_19;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
        return;
      L_19:
        b.e(xu3.d, 1.0f);
        CustomerCenterUIConstants.INSTANCE.getContentUnavailableViewPaddingVertical-D9Ej5fM();
        CustomerCenterUIConstants.INSTANCE.getContentUnavailableViewPaddingHorizontal-D9Ej5fM();
        qa7.R(b.e(..), CustomerCenterUIConstants.getContentUnavailableViewPaddingHorizontal-D9Ej5fM(..), CustomerCenterUIConstants.getContentUnavailableViewPaddingVertical-D9Ej5fM(..));
        ol0.a(wo.c, g26.U, p0, 48);
        np3.F(p0);
        p0.l();
        b.d(p0, qa7.R(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_5e;
        p0.k(d.b);
      L_5e:
        p0.r0();
      L_61:
        ha4.z(p0, ol0.a(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_7f;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_82;
      L_7f:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_82:
        ha4.z(p0, b.d(..), d.d);
        InfoKt.getInfo();
        p0.j(gl0.a);
        CustomerCenterUIConstants.INSTANCE.getContentUnavailableIconSize-D9Ej5fM();
        b.o(xu3.d, CustomerCenterUIConstants.getContentUnavailableIconSize-D9Ej5fM(..));
        qj2.a(InfoKt.getInfo(..), 0, b.o(..), q, Integer.valueOf(..), p0, 432, 0);
        p0.j(fh6.a);
        p0.j(gl0.a);
        CustomerCenterUIConstants.INSTANCE.getContentUnavailableViewPaddingText-D9Ej5fM();
        qa7.U(xu3.d, 0, CustomerCenterUIConstants.getContentUnavailableViewPaddingText-D9Ej5fM(..), 0, 0, 13);
        h76.b($title, qa7.U(..), q, qa7.U(..), 0L, 0, 0, 0L, xu3.d, 0, 0L, p0, 0, 0, 0, 0);
        p0.e0(-1018767756);
        if (if-nez($description)) goto L_10c;
      L_10c:
        p0.j(fh6.a);
        p0.j(gl0.a);
        CustomerCenterUIConstants.INSTANCE.getContentUnavailableViewPaddingText-D9Ej5fM();
        qa7.U(xu3.d, 0, CustomerCenterUIConstants.getContentUnavailableViewPaddingText-D9Ej5fM(..), 0, 0, 13);
        a36.a(3);
        h76.b($description, qa7.U(..), q, a36.a(..), 0L, 0, 0, 0L, q, a36.a(..), 0L, p0, 0, 0, 0, 0);
      L_15c:
        p0.q(0);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.NoActiveUserManagementViewKt$ContentUnavailableView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class NoActiveUserManagementViewKt$ContentUnavailableView$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final String $description;
    final av3 $modifier;
    final String $title;

    public NoActiveUserManagementViewKt$ContentUnavailableView$2(String p0, String p1, av3 p2, int p3, int p4) {
        $title = p0;
        $description = p1;
        $modifier = p2;
        $$changed = p3;
        $$default = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        NoActiveUserManagementViewKt$ContentUnavailableView$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        NoActiveUserManagementViewKt.access$ContentUnavailableView($title, $description, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.NoActiveUserManagementViewKt$NoActiveUserManagementView$1$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class NoActiveUserManagementViewKt$NoActiveUserManagementView$1$1$1$1 extends Lambda {
    final Function1 $onAction;

    public NoActiveUserManagementViewKt$NoActiveUserManagementView$1$1$1$1(Function1 p0) {
        $onAction = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        NoActiveUserManagementViewKt$NoActiveUserManagementView$1$1$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $onAction.invoke(CustomerCenterAction$ShowPaywall.INSTANCE);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.NoActiveUserManagementViewKt$NoActiveUserManagementView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class NoActiveUserManagementViewKt$NoActiveUserManagementView$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final CustomerCenterConfigData$Appearance $appearance;
    final String $contactEmail;
    final CustomerCenterConfigData$Localization $localization;
    final Offering $offering;
    final Function1 $onAction;
    final CustomerCenterConfigData$Screen $screen;
    final CustomerCenterConfigData$Support$SupportTickets $supportTickets;
    final VirtualCurrencies $virtualCurrencies;

    public NoActiveUserManagementViewKt$NoActiveUserManagementView$2(CustomerCenterConfigData$Screen p0, String p1, CustomerCenterConfigData$Appearance p2, CustomerCenterConfigData$Localization p3, CustomerCenterConfigData$Support$SupportTickets p4, Offering p5, VirtualCurrencies p6, Function1 p7, int p8, int p9) {
        $screen = p0;
        $contactEmail = p1;
        $appearance = p2;
        $localization = p3;
        $supportTickets = p4;
        $offering = p5;
        $virtualCurrencies = p6;
        $onAction = p7;
        $$changed = p8;
        $$default = p9;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        NoActiveUserManagementViewKt$NoActiveUserManagementView$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        NoActiveUserManagementViewKt.NoActiveUserManagementView($screen, $contactEmail, $appearance, $localization, $supportTickets, $offering, $virtualCurrencies, $onAction, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$1 extends Lambda {
    final CustomerCenterConfigData$Screen $noActiveScreen;
    final CustomerCenterConfigData $testData;

    public NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$1(CustomerCenterConfigData$Screen p0, CustomerCenterConfigData p1) {
        $noActiveScreen = p0;
        $testData = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        p0.j(gl0.a);
        nx3.q(b.c, n, p0, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_54;
        p0.k(d.b);
      L_54:
        p0.r0();
      L_57:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_75;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_78;
      L_75:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_78:
        ha4.z(p0, b.d(..), d.d);
        CustomerCenterConfigTestData.getStandardAppearance();
        $testData.getLocalization();
        $testData.getSupport();
        CustomerCenterConfigData$Support.getSupportTickets();
        NoActiveUserManagementViewKt.NoActiveUserManagementView($noActiveScreen, "support@example.com", CustomerCenterConfigTestData.getStandardAppearance(..), CustomerCenterConfigData.getLocalization(..), CustomerCenterConfigData$Support.getSupportTickets(..), 0, 0, NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$1$1$1.INSTANCE, p0, 12779568, 64);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$1$1$1 extends Lambda {
    public static final NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$1$1$1 INSTANCE;

    static <clinit>() {
        new NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$1$1$1();
        INSTANCE = new NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$1$1$1(..);
        return;
    }

    public NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$1$1$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$1$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterAction p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$2 extends Lambda {
    final int $$changed;

    public NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        NoActiveUserManagementViewKt$NoActiveUserManagementView_Preview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        NoActiveUserManagementViewKt.access$NoActiveUserManagementView_Preview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$1 extends Lambda {
    final CustomerCenterConfigData$Screen $noActiveScreen;
    final CustomerCenterConfigData $testData;

    public NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$1(CustomerCenterConfigData$Screen p0, CustomerCenterConfigData p1) {
        $noActiveScreen = p0;
        $testData = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        p0.j(gl0.a);
        nx3.q(b.c, n, p0, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_54;
        p0.k(d.b);
      L_54:
        p0.r0();
      L_57:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_75;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_78;
      L_75:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_78:
        ha4.z(p0, b.d(..), d.d);
        CustomerCenterConfigTestData.getStandardAppearance();
        $testData.getLocalization();
        $testData.getSupport();
        CustomerCenterConfigData$Support.getSupportTickets();
        CustomerCenterConfigTestData.getFiveVirtualCurrencies();
        NoActiveUserManagementViewKt.NoActiveUserManagementView($noActiveScreen, "support@example.com", CustomerCenterConfigTestData.getStandardAppearance(..), CustomerCenterConfigData.getLocalization(..), CustomerCenterConfigData$Support.getSupportTickets(..), 0, CustomerCenterConfigTestData.getFiveVirtualCurrencies(..), NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$1$1$1.INSTANCE, p0, 12779568, 0);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$1$1$1 extends Lambda {
    public static final NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$1$1$1 INSTANCE;

    static <clinit>() {
        new NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$1$1$1();
        INSTANCE = new NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$1$1$1(..);
        return;
    }

    public NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$1$1$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$1$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterAction p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$2 extends Lambda {
    final int $$changed;

    public NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        NoActiveUserManagementViewKt$NoActiveUserManagementView_WithVCs_Preview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        NoActiveUserManagementViewKt.access$NoActiveUserManagementView_WithVCs_Preview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PromotionalOfferScreenKt$PromotionalOfferScreen$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PromotionalOfferScreenKt$PromotionalOfferScreen$1$1$1 extends Lambda {
    final Function1 $onAccept;
    final PromotionalOfferData $promotionalOfferData;

    public PromotionalOfferScreenKt$PromotionalOfferScreen$1$1$1(Function1 p0, PromotionalOfferData p1) {
        $onAccept = p0;
        $promotionalOfferData = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PromotionalOfferScreenKt$PromotionalOfferScreen$1$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $promotionalOfferData.getSubscriptionOption();
        $onAccept.invoke(PromotionalOfferData.getSubscriptionOption(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PromotionalOfferScreenKt$PromotionalOfferScreen$1$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PromotionalOfferScreenKt$PromotionalOfferScreen$1$2 extends Lambda {
    final PromotionalOfferData $promotionalOfferData;

    public PromotionalOfferScreenKt$PromotionalOfferScreen$1$2(PromotionalOfferData p0) {
        $promotionalOfferData = p0;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        PromotionalOfferScreenKt$PromotionalOfferScreen$1$2.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(o95 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-ne(v0, 16)) goto L_13;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_16;
      L_13:
      L_16:
        gp0.Y();
        return;
      L_1a:
        $promotionalOfferData.getLocalizedPricingPhasesDescription();
        a36.a(3);
        h76.b(PromotionalOfferData.getLocalizedPricingPhasesDescription(..), 0, 0L, v4, 0L, v6, 0, 0L, v9, a36.a(..), 0L, v12, 0, 0, 0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PromotionalOfferScreenKt$PromotionalOfferScreen$1$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PromotionalOfferScreenKt$PromotionalOfferScreen$1$3$1 extends Lambda {
    final Function0 $onDismiss;

    public PromotionalOfferScreenKt$PromotionalOfferScreen$1$3$1(Function0 p0) {
        $onDismiss = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PromotionalOfferScreenKt$PromotionalOfferScreen$1$3$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $onDismiss.invoke();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PromotionalOfferScreenKt$PromotionalOfferScreen$1$4
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PromotionalOfferScreenKt$PromotionalOfferScreen$1$4 extends Lambda {
    final CustomerCenterConfigData$Localization $localization;

    public PromotionalOfferScreenKt$PromotionalOfferScreen$1$4(CustomerCenterConfigData$Localization p0) {
        $localization = p0;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        PromotionalOfferScreenKt$PromotionalOfferScreen$1$4.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(o95 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-ne(v0, 16)) goto L_13;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_16;
      L_13:
      L_16:
        gp0.Y();
        return;
      L_1a:
        $localization.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.NO_THANKS);
        a36.a(3);
        h76.b(CustomerCenterConfigData$Localization.commonLocalizedString(..), 0, 0L, v5, 0L, v7, 0, 0L, v10, a36.a(..), 0L, v13, 0, 0, 0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PromotionalOfferScreenKt$PromotionalOfferScreen$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PromotionalOfferScreenKt$PromotionalOfferScreen$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final CustomerCenterConfigData$Appearance $appearance;
    final CustomerCenterConfigData$Localization $localization;
    final av3 $modifier;
    final Function1 $onAccept;
    final Function0 $onDismiss;
    final PromotionalOfferData $promotionalOfferData;

    public PromotionalOfferScreenKt$PromotionalOfferScreen$2(PromotionalOfferData p0, CustomerCenterConfigData$Appearance p1, CustomerCenterConfigData$Localization p2, Function1 p3, Function0 p4, av3 p5, int p6, int p7) {
        $promotionalOfferData = p0;
        $appearance = p1;
        $localization = p2;
        $onAccept = p3;
        $onDismiss = p4;
        $modifier = p5;
        $$changed = p6;
        $$default = p7;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        PromotionalOfferScreenKt$PromotionalOfferScreen$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        PromotionalOfferScreenKt.PromotionalOfferScreen($promotionalOfferData, $appearance, $localization, $onAccept, $onDismiss, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PromotionalOfferScreenKt$PromotionalOfferScreen$buttonBackgroundColor$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PromotionalOfferScreenKt$PromotionalOfferScreen$buttonBackgroundColor$1 extends Lambda {
    public static final PromotionalOfferScreenKt$PromotionalOfferScreen$buttonBackgroundColor$1 INSTANCE;

    static <clinit>() {
        new PromotionalOfferScreenKt$PromotionalOfferScreen$buttonBackgroundColor$1();
        INSTANCE = new PromotionalOfferScreenKt$PromotionalOfferScreen$buttonBackgroundColor$1(..);
        return;
    }

    public PromotionalOfferScreenKt$PromotionalOfferScreen$buttonBackgroundColor$1() {
        new Lambda(1);
        return;
    }

    public final PaywallColor invoke(CustomerCenterConfigData$Appearance$ColorInformation p0) {
        p0.getClass();
        p0.getButtonBackgroundColor();
        return CustomerCenterConfigData$Appearance$ColorInformation.getButtonBackgroundColor(..);
    }

    public Object invoke(Object p0) {
        PromotionalOfferScreenKt$PromotionalOfferScreen$buttonBackgroundColor$1.invoke(p0);
        return PromotionalOfferScreenKt$PromotionalOfferScreen$buttonBackgroundColor$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PromotionalOfferScreenKt$PromotionalOfferScreen$buttonTextColor$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PromotionalOfferScreenKt$PromotionalOfferScreen$buttonTextColor$1 extends Lambda {
    public static final PromotionalOfferScreenKt$PromotionalOfferScreen$buttonTextColor$1 INSTANCE;

    static <clinit>() {
        new PromotionalOfferScreenKt$PromotionalOfferScreen$buttonTextColor$1();
        INSTANCE = new PromotionalOfferScreenKt$PromotionalOfferScreen$buttonTextColor$1(..);
        return;
    }

    public PromotionalOfferScreenKt$PromotionalOfferScreen$buttonTextColor$1() {
        new Lambda(1);
        return;
    }

    public final PaywallColor invoke(CustomerCenterConfigData$Appearance$ColorInformation p0) {
        p0.getClass();
        p0.getButtonTextColor();
        return CustomerCenterConfigData$Appearance$ColorInformation.getButtonTextColor(..);
    }

    public Object invoke(Object p0) {
        PromotionalOfferScreenKt$PromotionalOfferScreen$buttonTextColor$1.invoke(p0);
        return PromotionalOfferScreenKt$PromotionalOfferScreen$buttonTextColor$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PromotionalOfferScreenKt$PromotionalOfferScreen$textColor$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PromotionalOfferScreenKt$PromotionalOfferScreen$textColor$1 extends Lambda {
    public static final PromotionalOfferScreenKt$PromotionalOfferScreen$textColor$1 INSTANCE;

    static <clinit>() {
        new PromotionalOfferScreenKt$PromotionalOfferScreen$textColor$1();
        INSTANCE = new PromotionalOfferScreenKt$PromotionalOfferScreen$textColor$1(..);
        return;
    }

    public PromotionalOfferScreenKt$PromotionalOfferScreen$textColor$1() {
        new Lambda(1);
        return;
    }

    public final PaywallColor invoke(CustomerCenterConfigData$Appearance$ColorInformation p0) {
        p0.getClass();
        p0.getTextColor();
        return CustomerCenterConfigData$Appearance$ColorInformation.getTextColor(..);
    }

    public Object invoke(Object p0) {
        PromotionalOfferScreenKt$PromotionalOfferScreen$textColor$1.invoke(p0);
        return PromotionalOfferScreenKt$PromotionalOfferScreen$textColor$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PromotionalOfferScreenKt$PromotionalOfferViewPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PromotionalOfferScreenKt$PromotionalOfferViewPreview$1 extends Lambda {
    public static final PromotionalOfferScreenKt$PromotionalOfferViewPreview$1 INSTANCE;

    static <clinit>() {
        new PromotionalOfferScreenKt$PromotionalOfferViewPreview$1();
        INSTANCE = new PromotionalOfferScreenKt$PromotionalOfferViewPreview$1(..);
        return;
    }

    public PromotionalOfferScreenKt$PromotionalOfferViewPreview$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        PromotionalOfferScreenKt$PromotionalOfferViewPreview$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(SubscriptionOption p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PromotionalOfferScreenKt$PromotionalOfferViewPreview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PromotionalOfferScreenKt$PromotionalOfferViewPreview$2 extends Lambda {
    public static final PromotionalOfferScreenKt$PromotionalOfferViewPreview$2 INSTANCE;

    static <clinit>() {
        new PromotionalOfferScreenKt$PromotionalOfferViewPreview$2();
        INSTANCE = new PromotionalOfferScreenKt$PromotionalOfferViewPreview$2(..);
        return;
    }

    public PromotionalOfferScreenKt$PromotionalOfferViewPreview$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PromotionalOfferScreenKt$PromotionalOfferViewPreview$2.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PromotionalOfferScreenKt$PromotionalOfferViewPreview$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PromotionalOfferScreenKt$PromotionalOfferViewPreview$3 extends Lambda {
    final int $$changed;

    public PromotionalOfferScreenKt$PromotionalOfferViewPreview$3(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        PromotionalOfferScreenKt$PromotionalOfferViewPreview$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        PromotionalOfferScreenKt.PromotionalOfferViewPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PurchaseInformationCardViewKt$PurchaseInformationCardView$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PurchaseInformationCardViewKt$PurchaseInformationCardView$1 extends Lambda {
    final boolean $isDetailedView;
    final CustomerCenterConfigData$Localization $localization;
    final Function0 $onCardClick;
    final PurchaseInformation $purchaseInformation;

    public PurchaseInformationCardViewKt$PurchaseInformationCardView$1(Function0 p0, PurchaseInformation p1, CustomerCenterConfigData$Localization p2, boolean p3) {
        $onCardClick = p0;
        $purchaseInformation = p1;
        $localization = p2;
        $isDetailedView = p3;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        PurchaseInformationCardViewKt$PurchaseInformationCardView$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v1, 2)) goto L_16;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_12;
      L_12:
        p0.Y();
        return;
      L_16:
        p0.e0(672812244);
        p0.f($onCardClick);
        p0.Q();
        if (if-nez(gp0.f(..))) goto L_34;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_3c;
      L_34:
        new PurchaseInformationCardViewKt$PurchaseInformationCardView$1$1$1($onCardClick);
        p0.o0(new PurchaseInformationCardViewKt$PurchaseInformationCardView$1$1$1(..));
      L_3c:
        p0.q(0);
        ModifierExtensionsKt.applyIfNotNull(xu3.d, $onCardClick, new PurchaseInformationCardViewKt$PurchaseInformationCardView$1$1$1(..));
        CustomerCenterConstants$Card.getCARD_PADDING-D9Ej5fM();
        qa7.Q(ModifierExtensionsKt.applyIfNotNull(..), CustomerCenterConstants$Card.getCARD_PADDING-D9Ej5fM(..));
        ol0.a(wo.c, g26.T, p0, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, qa7.Q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_7e;
        p0.k(d.b);
      L_7e:
        p0.r0();
      L_81:
        ha4.z(p0, ol0.a(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_9f;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_a2;
      L_9f:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_a2:
        ha4.z(p0, b.d(..), d.d);
        b.e(xu3.d, 1.0f);
        CustomerCenterConstants$Card.getTITLE_ROW_BOTTOM_PADDING-D9Ej5fM();
        qa7.U(b.e(..), 0, 0, 0, CustomerCenterConstants$Card.getTITLE_ROW_BOTTOM_PADDING-D9Ej5fM(..), 7);
        m95.a(wo.g, g26.Q, p0, 54);
        np3.F(p0);
        p0.l();
        b.d(p0, qa7.U(..));
        p0.i0();
        if (if-eqz(S)) goto L_dc;
        p0.k(d.b);
      L_dc:
        p0.r0();
      L_df:
        ha4.z(p0, m95.a(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_f7;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_fa;
      L_f7:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_fa:
        ha4.z(p0, b.d(..), d.d);
        $purchaseInformation.getTitle();
        if (if-nez(PurchaseInformation.getTitle(..))) goto L_113;
        $purchaseInformation.getProduct();
        if (if-eqz(PurchaseInformation.getProduct(..))) goto L_10e;
        PurchaseInformation.getProduct(..).getTitle();
      L_10e:
      L_10f:
        if (if-nez(0)) goto L_113;
      L_113:
        p0.j(fh6.a);
        p0.j(gl0.a);
        new v63(1.0f, 1);
        h76.b("", new v63(..), q, $localization, 0L, p0, 0, 0L, d.b, 0, 0L, h, 0, 0, 0, 0);
        $purchaseInformation.isSubscription();
        if (if-nez(PurchaseInformation.isSubscription(..))) goto L_21c;
        if (if-nez($isDetailedView)) goto L_21c;
        p0.e0(-578963871);
        CustomerCenterConstants$Card.getBADGE_HORIZONTAL_PADDING-D9Ej5fM();
        wo.g(CustomerCenterConstants$Card.getBADGE_HORIZONTAL_PADDING-D9Ej5fM(..));
        m95.a(wo.g(..), g26.R, p0, 54);
        np3.F(p0);
        p0.l();
        b.d(p0, xu3.d);
        p0.i0();
        if (if-eqz(S)) goto L_1b6;
        p0.k(d.b);
      L_1b3:
      L_1b6:
        p0.r0();
      L_1ba:
        ha4.z(p0, m95.a(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_1d4;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_1d7;
      L_1d4:
      L_1d7:
      L_1da:
        g.s(np3.F(..), p0, np3.F(..), d.d);
      L_1de:
        ha4.z(p0, b.d(..), d.d);
        p0.e0(-1362156284);
        $purchaseInformation.isLifetime();
        if (if-eqz(PurchaseInformation.isLifetime(..))) goto L_1f6;
        PurchaseStatusBadgeKt.PurchaseStatusBadge($purchaseInformation, $localization, p0, 0);
      L_1f6:
      L_1fb:
        p0.q(0);
        KeyboardArrowRightKt.getKeyboardArrowRight();
        p0.j(gl0.a);
        qj2.a(KeyboardArrowRightKt.getKeyboardArrowRight(..), 0, 0, q, 0L, p0, 48, 4);
        p0.q(1);
        p0.q(0);
      L_21c:
        p0.e0(-1127028447);
        PurchaseStatusBadgeKt.PurchaseStatusBadge($purchaseInformation, $localization, p0, 0);
        p0.q(0);
      L_230:
        p0.q(1);
        PurchaseInformationCardViewKt.access$getSubtitle($purchaseInformation, $localization);
        p0.e0(-1189903813);
        if (if-nez(PurchaseInformationCardViewKt.access$getSubtitle(..))) goto L_24a;
      L_24a:
        p0.j(fh6.a);
        p0.j(gl0.a);
        wk0.c(1060320051, q, 4);
        h76.b(PurchaseInformationCardViewKt.access$getSubtitle(..), 0, wk0.c(..), k, 0L, p0, 0, 0L, 0, 0, 0L, fh6.a, 0, 0, 0, 0);
      L_2a3:
        p0.q(0);
        0.getStore();
        PurchaseInformationCardViewKt.access$getStoreText(PurchaseInformation.getStore(..), $localization);
        p0.j(fh6.a);
        p0.j(gl0.a);
        wk0.c(1060320051, q, wk0.c(..));
        h76.b(PurchaseInformationCardViewKt.access$getStoreText(..), 0, wk0.c(..), k, 0L, p0, 0, 0L, 0, 0, 0L, fh6.a, 0, 0, 0, 0);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PurchaseInformationCardViewKt$PurchaseInformationCardView$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PurchaseInformationCardViewKt$PurchaseInformationCardView$1$1$1 extends Lambda {
    final Function0 $onCardClick;

    public PurchaseInformationCardViewKt$PurchaseInformationCardView$1$1$1(Function0 p0) {
        $onCardClick = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, Function0 p1) {
        p0.getClass();
        p1.getClass();
        new PurchaseInformationCardViewKt$PurchaseInformationCardView$1$1$1$1($onCardClick);
        e.c(p0, new PurchaseInformationCardViewKt$PurchaseInformationCardView$1$1$1$1(..));
        return e.c(..);
    }

    public Object invoke(Object p0, Object p1) {
        PurchaseInformationCardViewKt$PurchaseInformationCardView$1$1$1.invoke(p0, p1);
        return PurchaseInformationCardViewKt$PurchaseInformationCardView$1$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PurchaseInformationCardViewKt$PurchaseInformationCardView$1$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PurchaseInformationCardViewKt$PurchaseInformationCardView$1$1$1$1 extends Lambda {
    final Function0 $onCardClick;

    public PurchaseInformationCardViewKt$PurchaseInformationCardView$1$1$1$1(Function0 p0) {
        $onCardClick = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PurchaseInformationCardViewKt$PurchaseInformationCardView$1$1$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        if (if-eqz($onCardClick)) goto L_7;
        $onCardClick.invoke();
      L_7:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PurchaseInformationCardViewKt$PurchaseInformationCardView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PurchaseInformationCardViewKt$PurchaseInformationCardView$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final boolean $isDetailedView;
    final CustomerCenterConfigData$Localization $localization;
    final av3 $modifier;
    final Function0 $onCardClick;
    final ButtonPosition $position;
    final PurchaseInformation $purchaseInformation;

    public PurchaseInformationCardViewKt$PurchaseInformationCardView$2(PurchaseInformation p0, CustomerCenterConfigData$Localization p1, av3 p2, ButtonPosition p3, boolean p4, Function0 p5, int p6, int p7) {
        $purchaseInformation = p0;
        $localization = p1;
        $modifier = p2;
        $position = p3;
        $isDetailedView = p4;
        $onCardClick = p5;
        $$changed = p6;
        $$default = p7;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        PurchaseInformationCardViewKt$PurchaseInformationCardView$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        PurchaseInformationCardViewKt.PurchaseInformationCardView($purchaseInformation, $localization, $modifier, $position, $isDetailedView, $onCardClick, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$1 extends Lambda {
    final PurchaseInformation $details;

    public PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$1(PurchaseInformation p0) {
        $details = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 2, 0);
        CustomerCenterConfigData.getLocalization();
        PurchaseInformationCardViewKt.PurchaseInformationCardView($details, CustomerCenterConfigData.getLocalization(..), 0, 0, 0, PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$1$1.INSTANCE, p0, 0x30000, 28);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$1$1 extends Lambda {
    public static final PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$1$1 INSTANCE;

    static <clinit>() {
        new PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$1$1();
        INSTANCE = new PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$1$1(..);
        return;
    }

    public PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$1$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$2 extends Lambda {
    final int $$changed;
    final PurchaseInformation $details;

    public PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$2(PurchaseInformation p0, int p1) {
        $details = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        PurchaseInformationCardViewKt.access$PurchaseInformationCardView_Preview($details, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$1 extends Lambda {
    final PurchaseInformation $details;

    public PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$1(PurchaseInformation p0) {
        $details = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        CustomerCenterConfigTestData.customerCenterData$default(CustomerCenterConfigTestData.INSTANCE, 0, 0, 2, 0);
        CustomerCenterConfigData.getLocalization();
        PurchaseInformationCardViewKt.PurchaseInformationCardView($details, CustomerCenterConfigData.getLocalization(..), 0, 0, 0, PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$1$1.INSTANCE, p0, 0x30000, 28);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$1$1 extends Lambda {
    public static final PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$1$1 INSTANCE;

    static <clinit>() {
        new PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$1$1();
        INSTANCE = new PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$1$1(..);
        return;
    }

    public PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$1$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$2 extends Lambda {
    final int $$changed;
    final PurchaseInformation $details;

    public PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$2(PurchaseInformation p0, int p1) {
        $details = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        PurchaseInformationCardViewKt$PurchaseInformationCardView_Preview_Scale2$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        PurchaseInformationCardViewKt.access$PurchaseInformationCardView_Preview_Scale2($details, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PurchaseStatusBadgeKt$PurchaseStatusBadge$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PurchaseStatusBadgeKt$PurchaseStatusBadge$1 extends Lambda {
    final int $$changed;
    final CustomerCenterConfigData$Localization $localization;
    final PurchaseInformation $purchaseInformation;

    public PurchaseStatusBadgeKt$PurchaseStatusBadge$1(PurchaseInformation p0, CustomerCenterConfigData$Localization p1, int p2) {
        $purchaseInformation = p0;
        $localization = p1;
        $$changed = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        PurchaseStatusBadgeKt$PurchaseStatusBadge$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        PurchaseStatusBadgeKt.PurchaseStatusBadge($purchaseInformation, $localization, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PurchaseStatusBadgeKt$PurchaseStatusBadge$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PurchaseStatusBadgeKt$PurchaseStatusBadge$2 extends Lambda {
    final BadgeInfo $badgeInfo;

    public PurchaseStatusBadgeKt$PurchaseStatusBadge$2(BadgeInfo p0) {
        $badgeInfo = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        PurchaseStatusBadgeKt$PurchaseStatusBadge$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v1, 2)) goto L_16;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_12;
      L_12:
        p0.Y();
        return;
      L_16:
        $badgeInfo.getText();
        p0.j(fh6.a);
        $badgeInfo.getTextColor-QN2ZGVo();
        p0.e0(2012735351);
        if (if-nez(BadgeInfo.getTextColor-QN2ZGVo(..))) goto L_43;
        p0.j(gl0.a);
      L_43:
      L_45:
        p0.q(0);
        CustomerCenterConstants$Card.getBADGE_HORIZONTAL_PADDING-D9Ej5fM();
        CustomerCenterConstants$Card.getBADGE_VERTICAL_PADDING-D9Ej5fM();
        qa7.R(xu3.d, CustomerCenterConstants$Card.getBADGE_HORIZONTAL_PADDING-D9Ej5fM(..), CustomerCenterConstants$Card.getBADGE_VERTICAL_PADDING-D9Ej5fM(..));
        h76.b(BadgeInfo.getText(..), qa7.R(..), a, v5, 0L, xu3.d, 0, 0L, v10, 0, 0L, v13, 0, 0, 0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.PurchaseStatusBadgeKt$PurchaseStatusBadge$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class PurchaseStatusBadgeKt$PurchaseStatusBadge$3 extends Lambda {
    final int $$changed;
    final CustomerCenterConfigData$Localization $localization;
    final PurchaseInformation $purchaseInformation;

    public PurchaseStatusBadgeKt$PurchaseStatusBadge$3(PurchaseInformation p0, CustomerCenterConfigData$Localization p1, int p2) {
        $purchaseInformation = p0;
        $localization = p1;
        $$changed = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        PurchaseStatusBadgeKt$PurchaseStatusBadge$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        PurchaseStatusBadgeKt.PurchaseStatusBadge($purchaseInformation, $localization, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1 extends Lambda {
    final CustomerCenterConfigData$Screen $noActiveScreen;
    final CustomerCenterConfigData $testData;

    public RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1(CustomerCenterConfigData$Screen p0, CustomerCenterConfigData p1) {
        $noActiveScreen = p0;
        $testData = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        ol0.a(wo.c, g26.T, p0, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, xu3.d);
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_43;
        p0.k(d.b);
      L_43:
        p0.r0();
      L_46:
        ha4.z(p0, ol0.a(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_64;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_67;
      L_64:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_67:
        ha4.z(p0, b.d(..), d.d);
        $noActiveScreen.getPaths();
        $testData.getAppearance();
        $testData.getLocalization();
        $testData.getSupport();
        CustomerCenterConfigData$Support.getSupportTickets();
        RelevantPurchasesListViewKt.RelevantPurchasesListView(CustomerCenterConfigData$Screen.getPaths(..), "support@revenuecat.com", 0, CustomerCenterConfigData.getAppearance(..), CustomerCenterConfigData.getLocalization(..), CustomerCenterConfigData$Support.getSupportTickets(..), RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1$1$1.INSTANCE, RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1$1$2.INSTANCE, 0, EmptyList.d, p0, 819462576, 256);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1$1$1 extends Lambda {
    public static final RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1$1$1 INSTANCE;

    static <clinit>() {
        new RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1$1$1();
        INSTANCE = new RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1$1$1(..);
        return;
    }

    public RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1$1$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchaseInformation p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1$1$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1$1$2 extends Lambda {
    public static final RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1$1$2 INSTANCE;

    static <clinit>() {
        new RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1$1$2();
        INSTANCE = new RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1$1$2(..);
        return;
    }

    public RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1$1$2() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$1$1$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterAction p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$2 extends Lambda {
    final int $$changed;

    public RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        RelevantPurchasesListViewKt$NoActiveSubscriptionsViewNoDescription_Preview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        RelevantPurchasesListViewKt.access$NoActiveSubscriptionsViewNoDescription_Preview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1 extends Lambda {
    final CustomerCenterConfigData$Screen $noActiveScreen;
    final CustomerCenterConfigData $testData;

    public RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1(CustomerCenterConfigData$Screen p0, CustomerCenterConfigData p1) {
        $noActiveScreen = p0;
        $testData = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        ol0.a(wo.c, g26.T, p0, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, xu3.d);
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_43;
        p0.k(d.b);
      L_43:
        p0.r0();
      L_46:
        ha4.z(p0, ol0.a(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_64;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_67;
      L_64:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_67:
        ha4.z(p0, b.d(..), d.d);
        $noActiveScreen.getPaths();
        $testData.getAppearance();
        $testData.getLocalization();
        $testData.getSupport();
        CustomerCenterConfigData$Support.getSupportTickets();
        RelevantPurchasesListViewKt.RelevantPurchasesListView(CustomerCenterConfigData$Screen.getPaths(..), "support@revenuecat.com", 0, CustomerCenterConfigData.getAppearance(..), CustomerCenterConfigData.getLocalization(..), CustomerCenterConfigData$Support.getSupportTickets(..), RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1$1$1.INSTANCE, RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1$1$2.INSTANCE, 0, EmptyList.d, p0, 819462576, 256);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1$1$1 extends Lambda {
    public static final RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1$1$1 INSTANCE;

    static <clinit>() {
        new RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1$1$1();
        INSTANCE = new RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1$1$1(..);
        return;
    }

    public RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1$1$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchaseInformation p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1$1$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1$1$2 extends Lambda {
    public static final RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1$1$2 INSTANCE;

    static <clinit>() {
        new RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1$1$2();
        INSTANCE = new RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1$1$2(..);
        return;
    }

    public RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1$1$2() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$1$1$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterAction p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$2 extends Lambda {
    final int $$changed;

    public RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        RelevantPurchasesListViewKt$NoActiveSubscriptionsViewPreview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        RelevantPurchasesListViewKt.access$NoActiveSubscriptionsViewPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$PurchaseListSection$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$PurchaseListSection$1$1$1 extends Lambda {
    final PurchaseInformation $info;
    final Function1 $onPurchaseSelect;

    public RelevantPurchasesListViewKt$PurchaseListSection$1$1$1(Function1 p0, PurchaseInformation p1) {
        $onPurchaseSelect = p0;
        $info = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        RelevantPurchasesListViewKt$PurchaseListSection$1$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $onPurchaseSelect.invoke($info);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$PurchaseListSection$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$PurchaseListSection$2 extends Lambda {
    final int $$changed;
    final CustomerCenterConfigData$Localization $localization;
    final Function1 $onPurchaseSelect;
    final Set $purchases;
    final int $totalPurchaseCount;

    public RelevantPurchasesListViewKt$PurchaseListSection$2(Set p0, CustomerCenterConfigData$Localization p1, int p2, Function1 p3, int p4) {
        $purchases = p0;
        $localization = p1;
        $totalPurchaseCount = p2;
        $onPurchaseSelect = p3;
        $$changed = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        RelevantPurchasesListViewKt$PurchaseListSection$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        RelevantPurchasesListViewKt.access$PurchaseListSection($purchases, $localization, $totalPurchaseCount, $onPurchaseSelect, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListView$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final CustomerCenterConfigData$Appearance $appearance;
    final String $contactEmail;
    final CustomerCenterConfigData$Localization $localization;
    final av3 $modifier;
    final Function1 $onAction;
    final Function1 $onPurchaseSelect;
    final List $purchases;
    final CustomerCenterConfigData$Support$SupportTickets $supportTickets;
    final List $supportedPaths;
    final VirtualCurrencies $virtualCurrencies;

    public RelevantPurchasesListViewKt$RelevantPurchasesListView$2(List p0, String p1, VirtualCurrencies p2, CustomerCenterConfigData$Appearance p3, CustomerCenterConfigData$Localization p4, CustomerCenterConfigData$Support$SupportTickets p5, Function1 p6, Function1 p7, av3 p8, List p9, int p10, int p11) {
        $supportedPaths = p0;
        $contactEmail = p1;
        $virtualCurrencies = p2;
        $appearance = p3;
        $localization = p4;
        $supportTickets = p5;
        $onPurchaseSelect = p6;
        $onAction = p7;
        $modifier = p8;
        $purchases = p9;
        $$changed = p10;
        $$default = p11;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        RelevantPurchasesListViewKt$RelevantPurchasesListView$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        RelevantPurchasesListViewKt.RelevantPurchasesListView($supportedPaths, $contactEmail, $virtualCurrencies, $appearance, $localization, $supportTickets, $onPurchaseSelect, $onAction, $modifier, $purchases, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1 extends Lambda {
    final CustomerCenterConfigData$Screen $managementScreen;
    final CustomerCenterConfigData $testData;

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1(CustomerCenterConfigData$Screen p0, CustomerCenterConfigData p1) {
        $managementScreen = p0;
        $testData = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, b.c);
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_41;
        p0.k(d.b);
      L_41:
        p0.r0();
      L_44:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_62;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_65;
      L_62:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_65:
        ha4.z(p0, b.d(..), d.d);
        $managementScreen.getPaths();
        $testData.getAppearance();
        $testData.getLocalization();
        $testData.getSupport();
        CustomerCenterConfigData$Support.getSupportTickets();
        CustomerCenterConfigTestData.getPurchaseInformationMonthlyRenewing();
        a.c(CustomerCenterConfigTestData.getPurchaseInformationMonthlyRenewing(..));
        RelevantPurchasesListViewKt.RelevantPurchasesListView(CustomerCenterConfigData$Screen.getPaths(..), "support@revenuecat.com", 0, CustomerCenterConfigData.getAppearance(..), CustomerCenterConfigData.getLocalization(..), CustomerCenterConfigData$Support.getSupportTickets(..), RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1$1$1.INSTANCE, RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1$1$2.INSTANCE, 0, a.c(..), p0, 14156208, 256);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1$1$1 extends Lambda {
    public static final RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1$1$1 INSTANCE;

    static <clinit>() {
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1$1$1();
        INSTANCE = new RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1$1$1(..);
        return;
    }

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1$1$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchaseInformation p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1$1$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1$1$2 extends Lambda {
    public static final RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1$1$2 INSTANCE;

    static <clinit>() {
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1$1$2();
        INSTANCE = new RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1$1$2(..);
        return;
    }

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1$1$2() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$1$1$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterAction p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$2 extends Lambda {
    final int $$changed;

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        RelevantPurchasesListViewKt$RelevantPurchasesListViewPreview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        RelevantPurchasesListViewKt.access$RelevantPurchasesListViewPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1 extends Lambda {
    final CustomerCenterConfigData$Screen $managementScreen;
    final CustomerCenterConfigData $testData;

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1(CustomerCenterConfigData$Screen p0, CustomerCenterConfigData p1) {
        $managementScreen = p0;
        $testData = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        ol0.a(wo.c, g26.T, p0, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, xu3.d);
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_43;
        p0.k(d.b);
      L_43:
        p0.r0();
      L_46:
        ha4.z(p0, ol0.a(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_64;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_67;
      L_64:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_67:
        ha4.z(p0, b.d(..), d.d);
        $managementScreen.getPaths();
        $testData.getAppearance();
        $testData.getLocalization();
        $testData.getSupport();
        CustomerCenterConfigData$Support.getSupportTickets();
        CustomerCenterConfigTestData.getPurchaseInformationLifetime();
        a.c(CustomerCenterConfigTestData.getPurchaseInformationLifetime(..));
        RelevantPurchasesListViewKt.RelevantPurchasesListView(CustomerCenterConfigData$Screen.getPaths(..), "support@revenuecat.com", 0, CustomerCenterConfigData.getAppearance(..), CustomerCenterConfigData.getLocalization(..), CustomerCenterConfigData$Support.getSupportTickets(..), RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1$1$1.INSTANCE, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1$1$2.INSTANCE, 0, a.c(..), p0, 14156208, 256);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1$1$1 extends Lambda {
    public static final RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1$1$1 INSTANCE;

    static <clinit>() {
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1$1$1();
        INSTANCE = new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1$1$1(..);
        return;
    }

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1$1$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchaseInformation p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1$1$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1$1$2 extends Lambda {
    public static final RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1$1$2 INSTANCE;

    static <clinit>() {
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1$1$2();
        INSTANCE = new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1$1$2(..);
        return;
    }

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1$1$2() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$1$1$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterAction p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$2 extends Lambda {
    final int $$changed;

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        RelevantPurchasesListViewKt$RelevantPurchasesListViewWithLifetimePurchasePreview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        RelevantPurchasesListViewKt.access$RelevantPurchasesListViewWithLifetimePurchasePreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1 extends Lambda {
    final CustomerCenterConfigData$Screen $managementScreen;
    final CustomerCenterConfigData $testData;

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1(CustomerCenterConfigData$Screen p0, CustomerCenterConfigData p1) {
        $managementScreen = p0;
        $testData = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        ol0.a(wo.c, g26.T, p0, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, xu3.d);
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_43;
        p0.k(d.b);
      L_43:
        p0.r0();
      L_46:
        ha4.z(p0, ol0.a(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_64;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_67;
      L_64:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_67:
        ha4.z(p0, b.d(..), d.d);
        $managementScreen.getPaths();
        $testData.getAppearance();
        $testData.getLocalization();
        $testData.getSupport();
        CustomerCenterConfigData$Support.getSupportTickets();
        CustomerCenterConfigTestData.getFiveVirtualCurrencies();
        CustomerCenterConfigTestData.getPurchaseInformationMonthlyRenewing();
        CustomerCenterConfigTestData.getPurchaseInformationLifetime();
        b.j(v0);
        RelevantPurchasesListViewKt.RelevantPurchasesListView(CustomerCenterConfigData$Screen.getPaths(..), "support@revenuecat.com", CustomerCenterConfigTestData.getFiveVirtualCurrencies(..), CustomerCenterConfigData.getAppearance(..), CustomerCenterConfigData.getLocalization(..), CustomerCenterConfigData$Support.getSupportTickets(..), RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1$1$1.INSTANCE, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1$1$2.INSTANCE, 0, b.j(..), p0, 14155824, 256);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1$1$1 extends Lambda {
    public static final RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1$1$1 INSTANCE;

    static <clinit>() {
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1$1$1();
        INSTANCE = new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1$1$1(..);
        return;
    }

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1$1$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchaseInformation p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1$1$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1$1$2 extends Lambda {
    public static final RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1$1$2 INSTANCE;

    static <clinit>() {
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1$1$2();
        INSTANCE = new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1$1$2(..);
        return;
    }

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1$1$2() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$1$1$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterAction p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$2 extends Lambda {
    final int $$changed;

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        RelevantPurchasesListViewKt.access$RelevantPurchasesListViewWithMultiplePurchasesAndVirtualCurrenciesPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1 extends Lambda {
    final CustomerCenterConfigData$Screen $managementScreen;
    final CustomerCenterConfigData $testData;

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1(CustomerCenterConfigData$Screen p0, CustomerCenterConfigData p1) {
        $managementScreen = p0;
        $testData = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        ol0.a(wo.c, g26.T, p0, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, xu3.d);
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_43;
        p0.k(d.b);
      L_43:
        p0.r0();
      L_46:
        ha4.z(p0, ol0.a(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_64;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_67;
      L_64:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_67:
        ha4.z(p0, b.d(..), d.d);
        $managementScreen.getPaths();
        $testData.getAppearance();
        $testData.getLocalization();
        $testData.getSupport();
        CustomerCenterConfigData$Support.getSupportTickets();
        CustomerCenterConfigTestData.getPurchaseInformationMonthlyRenewing();
        CustomerCenterConfigTestData.getPurchaseInformationYearlyExpiring();
        b.j(v0);
        RelevantPurchasesListViewKt.RelevantPurchasesListView(CustomerCenterConfigData$Screen.getPaths(..), "support@revenuecat.com", 0, CustomerCenterConfigData.getAppearance(..), CustomerCenterConfigData.getLocalization(..), CustomerCenterConfigData$Support.getSupportTickets(..), RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1$1$1.INSTANCE, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1$1$2.INSTANCE, 0, b.j(..), p0, 14156208, 256);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1$1$1 extends Lambda {
    public static final RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1$1$1 INSTANCE;

    static <clinit>() {
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1$1$1();
        INSTANCE = new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1$1$1(..);
        return;
    }

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1$1$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchaseInformation p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1$1$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1$1$2 extends Lambda {
    public static final RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1$1$2 INSTANCE;

    static <clinit>() {
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1$1$2();
        INSTANCE = new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1$1$2(..);
        return;
    }

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1$1$2() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$1$1$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterAction p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$2 extends Lambda {
    final int $$changed;

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        RelevantPurchasesListViewKt$RelevantPurchasesListViewWithMultiplePurchasesPreview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        RelevantPurchasesListViewKt.access$RelevantPurchasesListViewWithMultiplePurchasesPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1 extends Lambda {
    final CustomerCenterConfigData$Screen $managementScreen;
    final CustomerCenterConfigData $testData;

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1(CustomerCenterConfigData$Screen p0, CustomerCenterConfigData p1) {
        $managementScreen = p0;
        $testData = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        ol0.a(wo.c, g26.T, p0, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, xu3.d);
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_43;
        p0.k(d.b);
      L_43:
        p0.r0();
      L_46:
        ha4.z(p0, ol0.a(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_64;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_67;
      L_64:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_67:
        ha4.z(p0, b.d(..), d.d);
        $managementScreen.getPaths();
        $testData.getAppearance();
        $testData.getLocalization();
        $testData.getSupport();
        CustomerCenterConfigData$Support.getSupportTickets();
        CustomerCenterConfigTestData.getPurchaseInformationMonthlyRenewing();
        CustomerCenterConfigTestData.getPurchaseInformationYearlyExpiring();
        CustomerCenterConfigTestData.getPurchaseInformationLifetime();
        b.j(v0);
        RelevantPurchasesListViewKt.RelevantPurchasesListView(CustomerCenterConfigData$Screen.getPaths(..), "support@revenuecat.com", 0, CustomerCenterConfigData.getAppearance(..), CustomerCenterConfigData.getLocalization(..), CustomerCenterConfigData$Support.getSupportTickets(..), RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1$1$1.INSTANCE, RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1$1$2.INSTANCE, 0, b.j(..), p0, 14156208, 256);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1$1$1 extends Lambda {
    public static final RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1$1$1 INSTANCE;

    static <clinit>() {
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1$1$1();
        INSTANCE = new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1$1$1(..);
        return;
    }

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1$1$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchaseInformation p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1$1$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1$1$2 extends Lambda {
    public static final RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1$1$2 INSTANCE;

    static <clinit>() {
        new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1$1$2();
        INSTANCE = new RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1$1$2(..);
        return;
    }

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1$1$2() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$1$1$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterAction p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$2 extends Lambda {
    final int $$changed;

    public RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        RelevantPurchasesListViewKt$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        RelevantPurchasesListViewKt.access$RelevantPurchasesListViewWithSubscriptionsAndLifetimePurchasePreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.SelectedPurchaseDetailViewKt$SelectedPurchaseDetailView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class SelectedPurchaseDetailViewKt$SelectedPurchaseDetailView$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final String $contactEmail;
    final CustomerCenterConfigData$Localization $localization;
    final av3 $modifier;
    final Function1 $onAction;
    final PurchaseInformation $purchaseInformation;
    final List $supportedPaths;

    public SelectedPurchaseDetailViewKt$SelectedPurchaseDetailView$2(String p0, CustomerCenterConfigData$Localization p1, PurchaseInformation p2, List p3, av3 p4, Function1 p5, int p6, int p7) {
        $contactEmail = p0;
        $localization = p1;
        $purchaseInformation = p2;
        $supportedPaths = p3;
        $modifier = p4;
        $onAction = p5;
        $$changed = p6;
        $$default = p7;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        SelectedPurchaseDetailViewKt$SelectedPurchaseDetailView$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        SelectedPurchaseDetailViewKt.SelectedPurchaseDetailView($contactEmail, $localization, $purchaseInformation, $supportedPaths, $modifier, $onAction, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$1 extends Lambda {
    final CustomerCenterConfigData$Screen $managementScreen;
    final PurchaseInformation $purchaseInfo;
    final CustomerCenterConfigData $testData;

    public SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$1(CustomerCenterConfigData p0, PurchaseInformation p1, CustomerCenterConfigData$Screen p2) {
        $testData = p0;
        $purchaseInfo = p1;
        $managementScreen = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        $testData.getSupport();
        CustomerCenterConfigData$Support.getEmail();
        $testData.getLocalization();
        $managementScreen.getPaths();
        SelectedPurchaseDetailViewKt.SelectedPurchaseDetailView(CustomerCenterConfigData$Support.getEmail(..), CustomerCenterConfigData.getLocalization(..), $purchaseInfo, CustomerCenterConfigData$Screen.getPaths(..), 0, SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$1$1.INSTANCE, p0, 0x30000, 16);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$1$1 extends Lambda {
    public static final SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$1$1 INSTANCE;

    static <clinit>() {
        new SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$1$1();
        INSTANCE = new SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$1$1(..);
        return;
    }

    public SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$1$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterAction p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$2 extends Lambda {
    final int $$changed;

    public SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        SelectedPurchaseDetailViewKt$SelectedPurchaseDetailViewPreview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        SelectedPurchaseDetailViewKt.access$SelectedPurchaseDetailViewPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$1 extends Lambda {
    final CustomerCenterConfigData$Localization $localization;
    final Function1 $onAction;

    public VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$1(Function1 p0, CustomerCenterConfigData$Localization p1) {
        $onAction = p0;
        $localization = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v1, 2)) goto L_16;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_12;
      L_12:
        p0.Y();
        return;
      L_16:
        b.e(xu3.d, 1.0f);
        p0.e0(160480015);
        p0.f($onAction);
        p0.Q();
        if (if-nez(gp0.f(..))) goto L_3a;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_42;
      L_3a:
        new VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$1$1$1($onAction);
        p0.o0(new VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$1$1$1(..));
      L_42:
        p0.q(0);
        e.c(b.e(..), new VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$1$1$1(..));
        CustomerCenterConstants$Card.getCARD_PADDING-D9Ej5fM();
        qa7.R(e.c(..), CustomerCenterConstants$Card.getCARD_PADDING-D9Ej5fM(..), 12.0f);
        m95.a(wo.g, g26.R, p0, 54);
        np3.F(p0);
        p0.l();
        b.d(p0, qa7.R(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_82;
        p0.k(d.b);
      L_82:
        p0.r0();
      L_85:
        ha4.z(p0, m95.a(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_a3;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_a6;
      L_a3:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_a6:
        ha4.z(p0, b.d(..), d.d);
        $localization.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.SEE_ALL_VIRTUAL_CURRENCIES);
        p0.j(fh6.a);
        p0.j(gl0.a);
        h76.b(CustomerCenterConfigData$Localization.commonLocalizedString(..), 0, a, Integer.valueOf(..), 0L, p0, 0, 0L, v10, 0, 0L, v13, 0, 0, 0, 0);
        KeyboardArrowRightKt.getKeyboardArrowRight();
        p0.j(gl0.a);
        qj2.a(KeyboardArrowRightKt.getKeyboardArrowRight(..), 0, 0, a, 0L, p0, 48, 4);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$1$1$1 extends Lambda {
    final Function1 $onAction;

    public VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$1$1$1(Function1 p0) {
        $onAction = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$1$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $onAction.invoke(CustomerCenterAction$ShowVirtualCurrencyBalances.INSTANCE);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final CustomerCenterConfigData$Localization $localization;
    final av3 $modifier;
    final Function1 $onAction;

    public VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$2(CustomerCenterConfigData$Localization p0, Function1 p1, av3 p2, int p3, int p4) {
        $localization = p0;
        $onAction = p1;
        $modifier = p2;
        $$changed = p3;
        $$default = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VirtualCurrenciesListViewKt$ShowAllVirtualCurrenciesRow$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        VirtualCurrenciesListViewKt.access$ShowAllVirtualCurrenciesRow($localization, $onAction, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrenciesListViewKt$VirtualCurrenciesListView$$inlined$sortedByDescending$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class VirtualCurrenciesListViewKt$VirtualCurrenciesListView$$inlined$sortedByDescending$1 {
    public VirtualCurrenciesListViewKt$VirtualCurrenciesListView$$inlined$sortedByDescending$1() {
        new Object();
        return;
    }

    public final int compare(Object p0, Object p1) {
        p1.getBalance();
        Integer.valueOf(VirtualCurrency.getBalance(..));
        p0.getBalance();
        Integer.valueOf(VirtualCurrency.getBalance(..));
        Integer.valueOf(..).compareTo(Integer.valueOf(..));
        return Comparable.compareTo(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrenciesListViewKt$VirtualCurrenciesListView$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrenciesListViewKt$VirtualCurrenciesListView$1 extends Lambda {
    final int $$changed;
    final int $$default;
    final CustomerCenterConfigData$Appearance $appearance;
    final CustomerCenterConfigData$Localization $localization;
    final av3 $modifier;
    final Function1 $onAction;
    final VirtualCurrencies $virtualCurrencies;

    public VirtualCurrenciesListViewKt$VirtualCurrenciesListView$1(VirtualCurrencies p0, CustomerCenterConfigData$Appearance p1, CustomerCenterConfigData$Localization p2, Function1 p3, av3 p4, int p5, int p6) {
        $virtualCurrencies = p0;
        $appearance = p1;
        $localization = p2;
        $onAction = p3;
        $modifier = p4;
        $$changed = p5;
        $$default = p6;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VirtualCurrenciesListViewKt$VirtualCurrenciesListView$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        VirtualCurrenciesListViewKt.VirtualCurrenciesListView($virtualCurrencies, $appearance, $localization, $onAction, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrenciesListViewKt$VirtualCurrenciesListView$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrenciesListViewKt$VirtualCurrenciesListView$3 extends Lambda {
    final int $$changed;
    final int $$default;
    final CustomerCenterConfigData$Appearance $appearance;
    final CustomerCenterConfigData$Localization $localization;
    final av3 $modifier;
    final Function1 $onAction;
    final VirtualCurrencies $virtualCurrencies;

    public VirtualCurrenciesListViewKt$VirtualCurrenciesListView$3(VirtualCurrencies p0, CustomerCenterConfigData$Appearance p1, CustomerCenterConfigData$Localization p2, Function1 p3, av3 p4, int p5, int p6) {
        $virtualCurrencies = p0;
        $appearance = p1;
        $localization = p2;
        $onAction = p3;
        $modifier = p4;
        $$changed = p5;
        $$default = p6;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VirtualCurrenciesListViewKt$VirtualCurrenciesListView$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        VirtualCurrenciesListViewKt.VirtualCurrenciesListView($virtualCurrencies, $appearance, $localization, $onAction, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$1 extends Lambda {
    final CustomerCenterConfigData $testData;

    public VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$1(CustomerCenterConfigData p0) {
        $testData = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        CustomerCenterConfigTestData.getFourVirtualCurrencies();
        CustomerCenterConfigTestData.getStandardAppearance();
        $testData.getLocalization();
        VirtualCurrenciesListViewKt.VirtualCurrenciesListView(CustomerCenterConfigTestData.getFourVirtualCurrencies(..), CustomerCenterConfigTestData.getStandardAppearance(..), CustomerCenterConfigData.getLocalization(..), VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$1$1.INSTANCE, 0, p0, 3072, 16);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$1$1 extends Lambda {
    public static final VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$1$1 INSTANCE;

    static <clinit>() {
        new VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$1$1();
        INSTANCE = new VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$1$1(..);
        return;
    }

    public VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$1$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterAction p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$2 extends Lambda {
    final int $$changed;

    public VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VirtualCurrenciesListViewKt$VirtualCurrenciesListView_4_VCs_Preview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        VirtualCurrenciesListViewKt.access$VirtualCurrenciesListView_4_VCs_Preview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$1 extends Lambda {
    final CustomerCenterConfigData $testData;

    public VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$1(CustomerCenterConfigData p0) {
        $testData = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        CustomerCenterConfigTestData.getFiveVirtualCurrencies();
        CustomerCenterConfigTestData.getStandardAppearance();
        $testData.getLocalization();
        VirtualCurrenciesListViewKt.VirtualCurrenciesListView(CustomerCenterConfigTestData.getFiveVirtualCurrencies(..), CustomerCenterConfigTestData.getStandardAppearance(..), CustomerCenterConfigData.getLocalization(..), VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$1$1.INSTANCE, 0, p0, 3072, 16);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$1$1 extends Lambda {
    public static final VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$1$1 INSTANCE;

    static <clinit>() {
        new VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$1$1();
        INSTANCE = new VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$1$1(..);
        return;
    }

    public VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$1$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerCenterAction p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$2 extends Lambda {
    final int $$changed;

    public VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VirtualCurrenciesListViewKt$VirtualCurrenciesListView_5_VCs_Preview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        VirtualCurrenciesListViewKt.access$VirtualCurrenciesListView_5_VCs_Preview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrenciesListViewKt$VirtualCurrencyRow$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrenciesListViewKt$VirtualCurrencyRow$1 extends Lambda {
    final String $formattedBalance;
    final long $textColor;
    final VirtualCurrency $virtualCurrency;

    public VirtualCurrenciesListViewKt$VirtualCurrencyRow$1(VirtualCurrency p0, long p1, String p2) {
        $virtualCurrency = p0;
        $textColor = p1;
        $formattedBalance = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VirtualCurrenciesListViewKt$VirtualCurrencyRow$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v2, 2)) goto L_17;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_13;
      L_13:
        p0.Y();
        return;
      L_17:
        CustomerCenterConstants$Card.getCARD_PADDING-D9Ej5fM();
        qa7.R(xu3.d, CustomerCenterConstants$Card.getCARD_PADDING-D9Ej5fM(..), 12.0f);
        m95.a(wo.g, g26.R, p0, 54);
        np3.F(p0);
        p0.l();
        b.d(p0, qa7.R(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_56;
        p0.k(d.b);
      L_56:
        p0.r0();
      L_59:
        ha4.z(p0, m95.a(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_77;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_7a;
      L_77:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_7a:
        ha4.z(p0, b.d(..), d.d);
        new StringBuilder();
        $virtualCurrency.getName();
        new StringBuilder(..).append(VirtualCurrency.getName(..));
        new StringBuilder(..).append(" (");
        $virtualCurrency.getCode();
        new StringBuilder(..).append(VirtualCurrency.getCode(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        a36.a(5);
        h76.b(StringBuilder.toString(..), 0, $textColor, 5, 0L, $textColor, 0, 0L, p0, a36.a(..), 0L, p0, 0, 0, 2, 0);
        h76.b($formattedBalance, 0, $textColor, 5, 0L, $textColor, 0, 0L, p0, 0, 0L, p0, 0, 0, 0, 0);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrenciesListViewKt$VirtualCurrencyRow$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrenciesListViewKt$VirtualCurrencyRow$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final CustomerCenterConfigData$Appearance $appearance;
    final CustomerCenterConfigData$Localization $localization;
    final av3 $modifier;
    final ButtonPosition $position;
    final VirtualCurrency $virtualCurrency;

    public VirtualCurrenciesListViewKt$VirtualCurrencyRow$2(CustomerCenterConfigData$Appearance p0, CustomerCenterConfigData$Localization p1, VirtualCurrency p2, ButtonPosition p3, av3 p4, int p5, int p6) {
        $appearance = p0;
        $localization = p1;
        $virtualCurrency = p2;
        $position = p3;
        $modifier = p4;
        $$changed = p5;
        $$default = p6;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VirtualCurrenciesListViewKt$VirtualCurrencyRow$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        VirtualCurrenciesListViewKt.VirtualCurrencyRow($appearance, $localization, $virtualCurrency, $position, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrenciesListViewKt$VirtualCurrencyRow$textColor$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrenciesListViewKt$VirtualCurrencyRow$textColor$1 extends Lambda {
    public static final VirtualCurrenciesListViewKt$VirtualCurrencyRow$textColor$1 INSTANCE;

    static <clinit>() {
        new VirtualCurrenciesListViewKt$VirtualCurrencyRow$textColor$1();
        INSTANCE = new VirtualCurrenciesListViewKt$VirtualCurrencyRow$textColor$1(..);
        return;
    }

    public VirtualCurrenciesListViewKt$VirtualCurrencyRow$textColor$1() {
        new Lambda(1);
        return;
    }

    public final PaywallColor invoke(CustomerCenterConfigData$Appearance$ColorInformation p0) {
        p0.getClass();
        p0.getTextColor();
        return CustomerCenterConfigData$Appearance$ColorInformation.getTextColor(..);
    }

    public Object invoke(Object p0) {
        VirtualCurrenciesListViewKt$VirtualCurrencyRow$textColor$1.invoke(p0);
        return VirtualCurrenciesListViewKt$VirtualCurrencyRow$textColor$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenKt$EmptyStateView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrencyBalancesScreenKt$EmptyStateView$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final CustomerCenterConfigData$Localization $localization;
    final av3 $modifier;

    public VirtualCurrencyBalancesScreenKt$EmptyStateView$2(CustomerCenterConfigData$Localization p0, av3 p1, int p2, int p3) {
        $localization = p0;
        $modifier = p1;
        $$changed = p2;
        $$default = p3;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VirtualCurrencyBalancesScreenKt$EmptyStateView$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        VirtualCurrencyBalancesScreenKt.access$EmptyStateView($localization, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1 extends Lambda {
    final CustomerCenterConfigData$Appearance $appearance;
    final CustomerCenterConfigData$Localization $localization;
    final wk0 $textColor;
    final VirtualCurrencyBalancesScreenViewState $viewState;

    public VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1(VirtualCurrencyBalancesScreenViewState p0, CustomerCenterConfigData$Localization p1, wk0 p2, CustomerCenterConfigData$Appearance p3) {
        $viewState = p0;
        $localization = p1;
        $textColor = p2;
        $appearance = p3;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(qa3 p0) {
        p0.getClass();
        if (if-eqz(v1)) goto L_13;
        ComposableSingletons$VirtualCurrencyBalancesScreenKt.getLambda-1$revenuecatui_defaultsRelease();
        qa3.a(p0, ComposableSingletons$VirtualCurrencyBalancesScreenKt.getLambda-1$revenuecatui_defaultsRelease(..));
        return;
      L_13:
        if (if-eqz(v1)) goto L_74;
        $viewState.getVirtualCurrencyBalanceData();
        Collection.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_63;
        new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$1($localization, $textColor);
        new a(1, -853776436, new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$1(..));
        qa3.a(p0, new a(..));
        List.size();
        if (if-eqz(VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$2.INSTANCE)) goto L_4a;
        new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$1(VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$2.INSTANCE, VirtualCurrencyBalancesScreenViewState$Loaded.getVirtualCurrencyBalanceData(..));
      L_4a:
      L_4b:
        new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$2(VirtualCurrencyBalancesScreenViewState$Loaded.getVirtualCurrencyBalanceData(..));
        new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$3(VirtualCurrencyBalancesScreenViewState$Loaded.getVirtualCurrencyBalanceData(..), VirtualCurrencyBalancesScreenViewState$Loaded.getVirtualCurrencyBalanceData(..), $appearance, $localization);
        new a(1, -1091073711, new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$3(..));
        p0.a0(List.size(..), 0, new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$2(..), new a(..));
        return;
      L_63:
        new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$4($appearance);
        new a(1, -1955047837, new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$4(..));
        qa3.a(p0, new a(..));
        return;
      L_74:
        if (if-eqz(new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$4(..))) goto L_88;
        new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$5(new a(..));
        new a(1, 1044805064, new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$5(..));
        qa3.a(p0, new a(..));
      L_88:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$1 extends Lambda {
    final CustomerCenterConfigData$Localization $localization;
    final wk0 $textColor;

    public VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$1(CustomerCenterConfigData$Localization p0, wk0 p1) {
        $localization = p0;
        $textColor = p1;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$1.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(y73 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-ne(v1, 16)) goto L_1a;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_16;
      L_16:
        p1.Y();
        return;
      L_1a:
        $localization.commonLocalizedString(CustomerCenterConfigData$Localization$CommonLocalizedString.VIRTUAL_CURRENCY_BALANCES_SCREEN_HEADER);
        p1.j(fh6.a);
        p1.e0(58225184);
        if (if-nez($textColor)) goto L_46;
        p1.j(gl0.a);
      L_44:
      L_46:
      L_49:
        p1.q(0);
        qa7.U(xu3.d, 0, 0, 0, 16.0f, 7);
        h76.b(CustomerCenterConfigData$Localization.commonLocalizedString(..), qa7.U(..), o, v6, 0L, 0, 0, 0L, 16.0f, 0, 0L, v14, 0, 0, 0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$2 extends Lambda {
    public static final VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$2 INSTANCE;

    static <clinit>() {
        new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$2();
        INSTANCE = new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$2(..);
        return;
    }

    public VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$2() {
        new Lambda(2);
        return;
    }

    public final Object invoke(int p0, VirtualCurrency p1) {
        p1.getClass();
        new StringBuilder();
        p1.getCode();
        new StringBuilder(..).append(VirtualCurrency.getCode(..));
        new StringBuilder(..).append(95);
        p1.getName();
        new StringBuilder(..).append(VirtualCurrency.getName(..));
        new StringBuilder(..).append(95);
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public Object invoke(Object p0, Object p1) {
        p0.intValue();
        VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$2.invoke(Number.intValue(..), p1);
        return VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$4
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$4 extends Lambda {
    final CustomerCenterConfigData$Localization $localization;

    public VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$4(CustomerCenterConfigData$Localization p0) {
        $localization = p0;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$4.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(y73 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-ne(p0, 16)) goto L_17;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_13;
      L_13:
        p1.Y();
        return;
      L_17:
        VirtualCurrencyBalancesScreenKt.access$EmptyStateView($localization, 0, p1, 0, 2);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$5
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$5 extends Lambda {
    final VirtualCurrencyBalancesScreenViewState $viewState;

    public VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$5(VirtualCurrencyBalancesScreenViewState p0) {
        $viewState = p0;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$5.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(y73 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-ne(p0, 16)) goto L_17;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_13;
      L_13:
        p1.Y();
        return;
      L_17:
        $viewState.getError();
        new CustomerCenterState$Error(VirtualCurrencyBalancesScreenViewState$Error.getError(..));
        CustomerCenterErrorViewKt.CustomerCenterErrorView(new CustomerCenterState$Error(..), p1, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$1 extends Lambda {
    final List $items;
    final Function2 $key;

    public VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$1(Function2 p0, List p1) {
        $key = p0;
        $items = p1;
        new Lambda(1);
        return;
    }

    public final Object invoke(int p0) {
        Integer.valueOf(p0);
        $items.get(p0);
        $key.invoke(Integer.valueOf(..), List.get(..));
        return Function2.invoke(..);
    }

    public Object invoke(Object p0) {
        p0.intValue();
        VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$1.invoke(Number.intValue(..));
        return VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$1.invoke(;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$2 extends Lambda {
    final List $items;

    public VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$2(List p0) {
        $items = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(int p0) {
        $items.get(p0);
        return 0;
    }

    public Object invoke(Object p0) {
        p0.intValue();
        VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$2.invoke(Number.intValue(..));
        return VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$2.invoke(;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$3 extends Lambda {
    final CustomerCenterConfigData$Appearance $appearance$inlined;
    final List $items;
    final CustomerCenterConfigData$Localization $localization$inlined;
    final List $virtualCurrencyBalanceData$inlined;

    public VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$3(List p0, List p1, CustomerCenterConfigData$Appearance p2, CustomerCenterConfigData$Localization p3) {
        $items = p0;
        $virtualCurrencyBalanceData$inlined = p1;
        $appearance$inlined = p2;
        $localization$inlined = p3;
        new Lambda(4);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2, Object p3) {
        p1.intValue();
        p3.intValue();
        VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$1$1$invoke$$inlined$itemsIndexed$default$3.invoke(p0, Number.intValue(..), p2, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(y73 p0, int p1, yo0 p2, int p3) {
        if (if-nez(v0)) goto L_12;
        p2.f(p0);
        if (if-eqz(gp0.f(..))) goto L_f;
      L_f:
      L_10:
      L_12:
      L_13:
        if (if-nez(p3)) goto L_26;
        p2.d(p1);
        if (if-eqz(gp0.d(..))) goto L_23;
      L_23:
      L_25:
      L_26:
        if (if-ne(p3, 146)) goto L_3a;
        p2.F();
        if (if-nez(gp0.F(..))) goto L_36;
      L_36:
        p2.Y();
        return;
      L_3a:
        $items.get(p1);
        p2.e0(1805699008);
        p2.e0(58247682);
        if (if-lez(p1)) goto L_63;
        CustomerCenterConstants$Layout.getITEMS_SPACING-D9Ej5fM();
        b.o(xu3.d, CustomerCenterConstants$Layout.getITEMS_SPACING-D9Ej5fM(..));
        nf4.b(p2, b.o(..));
      L_63:
        p2.q(0);
        $virtualCurrencyBalanceData$inlined.size();
        if (if-ne(List.size(..), 1)) goto L_74;
      L_72:
      L_74:
        if (if-nez(ButtonPosition.SINGLE)) goto L_79;
      L_79:
        $virtualCurrencyBalanceData$inlined.size();
        if (if-ne(ButtonPosition.FIRST, List.size(..))) goto L_85;
      L_85:
      L_88:
        VirtualCurrenciesListViewKt.VirtualCurrencyRow($appearance$inlined, $localization$inlined, List.get(..), ButtonPosition.SINGLE, 0, p2, 0, 16);
        p2.q(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final CustomerCenterConfigData$Appearance $appearance;
    final CustomerCenterConfigData$Localization $localization;
    final av3 $modifier;
    final VirtualCurrencyBalancesScreenViewState $viewState;

    public VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$2(CustomerCenterConfigData$Appearance p0, CustomerCenterConfigData$Localization p1, VirtualCurrencyBalancesScreenViewState p2, av3 p3, int p4, int p5) {
        $appearance = p0;
        $localization = p1;
        $viewState = p2;
        $modifier = p3;
        $$changed = p4;
        $$default = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        VirtualCurrencyBalancesScreenKt.access$InternalVirtualCurrencyBalancesScreen($appearance, $localization, $viewState, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$textColor$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$textColor$1 extends Lambda {
    public static final VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$textColor$1 INSTANCE;

    static <clinit>() {
        new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$textColor$1();
        INSTANCE = new VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$textColor$1(..);
        return;
    }

    public VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$textColor$1() {
        new Lambda(1);
        return;
    }

    public final PaywallColor invoke(CustomerCenterConfigData$Appearance$ColorInformation p0) {
        p0.getClass();
        p0.getTextColor();
        return CustomerCenterConfigData$Appearance$ColorInformation.getTextColor(..);
    }

    public Object invoke(Object p0) {
        VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$textColor$1.invoke(p0);
        return VirtualCurrencyBalancesScreenKt$InternalVirtualCurrencyBalancesScreen$textColor$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreen$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreen$1 extends Lambda {
    final int $$changed;
    final int $$default;
    final CustomerCenterConfigData$Appearance $appearance;
    final CustomerCenterConfigData$Localization $localization;
    final av3 $modifier;
    final VirtualCurrencyBalancesScreenViewModel $viewModel;

    public VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreen$1(CustomerCenterConfigData$Appearance p0, CustomerCenterConfigData$Localization p1, av3 p2, VirtualCurrencyBalancesScreenViewModel p3, int p4, int p5) {
        $appearance = p0;
        $localization = p1;
        $modifier = p2;
        $viewModel = p3;
        $$changed = p4;
        $$default = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreen$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        VirtualCurrencyBalancesScreenKt.VirtualCurrencyBalancesScreen($appearance, $localization, $modifier, $viewModel, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenErrorPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenErrorPreview$1 extends Lambda {
    final int $$changed;

    public VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenErrorPreview$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenErrorPreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        VirtualCurrencyBalancesScreenKt.VirtualCurrencyBalancesScreenErrorPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoaded0VCsPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoaded0VCsPreview$1 extends Lambda {
    final int $$changed;

    public VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoaded0VCsPreview$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoaded0VCsPreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        VirtualCurrencyBalancesScreenKt.VirtualCurrencyBalancesScreenLoaded0VCsPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoaded4VCsPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoaded4VCsPreview$1 extends Lambda {
    final int $$changed;

    public VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoaded4VCsPreview$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoaded4VCsPreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        VirtualCurrencyBalancesScreenKt.VirtualCurrencyBalancesScreenLoaded4VCsPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoadedVCsPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoadedVCsPreview$1 extends Lambda {
    final int $$changed;

    public VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoadedVCsPreview$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoadedVCsPreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        VirtualCurrencyBalancesScreenKt.VirtualCurrencyBalancesScreenLoadedVCsPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoadingPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

final class VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoadingPreview$1 extends Lambda {
    final int $$changed;

    public VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoadingPreview$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VirtualCurrencyBalancesScreenKt$VirtualCurrencyBalancesScreenLoadingPreview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        VirtualCurrencyBalancesScreenKt.VirtualCurrencyBalancesScreenLoadingPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenViewState$Error
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class VirtualCurrencyBalancesScreenViewState$Error {
    public static final int $stable;
    private final PurchasesError error;

    public VirtualCurrencyBalancesScreenViewState$Error(PurchasesError p0) {
        p0.getClass();
        new Object();
        error = p0;
        return;
    }

    public static VirtualCurrencyBalancesScreenViewState$Error copy$default(VirtualCurrencyBalancesScreenViewState$Error p0, PurchasesError p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(error);
        return VirtualCurrencyBalancesScreenViewState$Error.copy(..);
    }

    public final PurchasesError component1() {
        return error;
    }

    public final VirtualCurrencyBalancesScreenViewState$Error copy(PurchasesError p0) {
        p0.getClass();
        new VirtualCurrencyBalancesScreenViewState$Error(p0);
        return new VirtualCurrencyBalancesScreenViewState$Error(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(error, error);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final PurchasesError getError() {
        return error;
    }

    public int hashCode() {
        error.hashCode();
        return PurchasesError.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Error(error=");
        new StringBuilder(..).append(error);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenViewState$Loaded
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class VirtualCurrencyBalancesScreenViewState$Loaded {
    public static final int $stable = 8;
    private final List virtualCurrencyBalanceData;

    public VirtualCurrencyBalancesScreenViewState$Loaded(List p0) {
        p0.getClass();
        new Object();
        virtualCurrencyBalanceData = p0;
        return;
    }

    public static VirtualCurrencyBalancesScreenViewState$Loaded copy$default(VirtualCurrencyBalancesScreenViewState$Loaded p0, List p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(virtualCurrencyBalanceData);
        return VirtualCurrencyBalancesScreenViewState$Loaded.copy(..);
    }

    public final List component1() {
        return virtualCurrencyBalanceData;
    }

    public final VirtualCurrencyBalancesScreenViewState$Loaded copy(List p0) {
        p0.getClass();
        new VirtualCurrencyBalancesScreenViewState$Loaded(p0);
        return new VirtualCurrencyBalancesScreenViewState$Loaded(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(virtualCurrencyBalanceData, virtualCurrencyBalanceData);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final List getVirtualCurrencyBalanceData() {
        return virtualCurrencyBalanceData;
    }

    public int hashCode() {
        Object.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Loaded(virtualCurrencyBalanceData=");
        db0.q(new StringBuilder(..), virtualCurrencyBalanceData, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.customercenter.views.VirtualCurrencyBalancesScreenViewState$Loading
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.customercenter.views;

public final class VirtualCurrencyBalancesScreenViewState$Loading {
    public static final int $stable;
    public static final VirtualCurrencyBalancesScreenViewState$Loading INSTANCE;

    static <clinit>() {
        new VirtualCurrencyBalancesScreenViewState$Loading();
        INSTANCE = new VirtualCurrencyBalancesScreenViewState$Loading(..);
        return;
    }

    private VirtualCurrencyBalancesScreenViewState$Loading() {
        new Object();
        return;
    }

}

