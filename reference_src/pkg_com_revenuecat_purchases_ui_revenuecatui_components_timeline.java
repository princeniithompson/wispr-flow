// Package bundle: com.revenuecat.purchases.ui.revenuecatui.components.timeline (54 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.SizeConstraintParameterProvider
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class SizeConstraintParameterProvider {
    private final Sequence values;

    public SizeConstraintParameterProvider() {
        new Object();
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fixed(100, 0);
        yp.r(3);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.SizeParameterProvider
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class SizeParameterProvider {
    private final List allSizeConstraints;
    private final Sequence values;

    public SizeParameterProvider() {
        new Object();
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fixed(200, 0);
        b.j(3);
        allSizeConstraints = b.j(..);
        new ArrayList();
        b.j(..).iterator();
      L_2d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_63;
        Iterable.iterator(..).next();
        ok0.p(allSizeConstraints, 10);
        new ArrayList(ok0.p(..));
        allSizeConstraints.iterator();
      L_4a:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5f;
        Iterable.iterator(..).next();
        new Pair(Iterator.next(..), Iterator.next(..));
        new ArrayList(..).add(new Pair(..));
      L_5f:
        sk0.t(new ArrayList(..), new ArrayList(..));
      L_63:
        ok0.p(new ArrayList(..), Iterable.iterator(..));
        new ArrayList(ok0.p(..));
        new ArrayList(..).iterator();
      L_70:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_8d;
        ArrayList.iterator(..).next();
        new Size(d, e);
        new ArrayList(..).add(new Size(..));
      L_8d:
        CollectionsKt.F(new ArrayList(..));
        values = CollectionsKt.F(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

public final class TimelineComponentState {
    public static final int $stable;
    private final zt5 columnGutter$delegate;
    private final Function0 customVariablesProvider;
    private final zt5 iconAlignment$delegate;
    private final zt5 itemSpacing$delegate;
    private final zt5 items$delegate;
    private final zt5 margin$delegate;
    private final PackageAwareDelegate packageAwareDelegate;
    private final zt5 padding$delegate;
    private final zt5 presentedPartial$delegate;
    private final Function0 selectedOfferEligibilityProvider;
    private final Function0 selectedPackageInfoProvider;
    private final Function0 selectedTabIndexProvider;
    private final zt5 size$delegate;
    private final TimelineComponentStyle style;
    private final zt5 textSpacing$delegate;
    private final zt5 visible$delegate;
    private final uy3 windowSize$delegate;

    public TimelineComponentState(xu6 p0, TimelineComponentStyle p1, Function0 p2, Function0 p3, Function0 p4, Function0 p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new Object();
        style = p1;
        selectedPackageInfoProvider = p2;
        selectedTabIndexProvider = p3;
        selectedOfferEligibilityProvider = p4;
        customVariablesProvider = p5;
        h.g(p0);
        windowSize$delegate = h.g(..);
        new PackageAwareDelegate(p1, p2, p3, p4);
        packageAwareDelegate = new PackageAwareDelegate(..);
        new TimelineComponentState$presentedPartial$2(new Object(..));
        h.e(new TimelineComponentState$presentedPartial$2(..));
        presentedPartial$delegate = h.e(..);
        new TimelineComponentState$visible$2(new Object(..));
        h.e(new TimelineComponentState$visible$2(..));
        visible$delegate = h.e(..);
        new TimelineComponentState$itemSpacing$2(new Object(..));
        h.e(new TimelineComponentState$itemSpacing$2(..));
        itemSpacing$delegate = h.e(..);
        new TimelineComponentState$textSpacing$2(new Object(..));
        h.e(new TimelineComponentState$textSpacing$2(..));
        textSpacing$delegate = h.e(..);
        new TimelineComponentState$columnGutter$2(new Object(..));
        h.e(new TimelineComponentState$columnGutter$2(..));
        columnGutter$delegate = h.e(..);
        new TimelineComponentState$iconAlignment$2(new Object(..));
        h.e(new TimelineComponentState$iconAlignment$2(..));
        iconAlignment$delegate = h.e(..);
        new TimelineComponentState$size$2(new Object(..));
        h.e(new TimelineComponentState$size$2(..));
        size$delegate = h.e(..);
        new TimelineComponentState$padding$2(new Object(..));
        h.e(new TimelineComponentState$padding$2(..));
        padding$delegate = h.e(..);
        new TimelineComponentState$margin$2(new Object(..));
        h.e(new TimelineComponentState$margin$2(..));
        margin$delegate = h.e(..);
        new TimelineComponentState$items$2(new Object(..));
        h.e(new TimelineComponentState$items$2(..));
        items$delegate = h.e(..);
        return;
    }

    public TimelineComponentState(xu6 p0, TimelineComponentStyle p1, Function0 p2, Function0 p3, Function0 p4, Function0 p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        new TimelineComponentState(p0, p1, p2, p3, p4, TimelineComponentState$1.INSTANCE);
        return;
    }

    public static final Function0 access$getCustomVariablesProvider$p(TimelineComponentState p0) {
        return customVariablesProvider;
    }

    public static final PackageAwareDelegate access$getPackageAwareDelegate$p(TimelineComponentState p0) {
        return packageAwareDelegate;
    }

    public static final PresentedTimelinePartial access$getPresentedPartial(TimelineComponentState p0) {
        p0.getPresentedPartial();
        return TimelineComponentState.getPresentedPartial(..);
    }

    public static final Function0 access$getSelectedOfferEligibilityProvider$p(TimelineComponentState p0) {
        return selectedOfferEligibilityProvider;
    }

    public static final Function0 access$getSelectedPackageInfoProvider$p(TimelineComponentState p0) {
        return selectedPackageInfoProvider;
    }

    public static final Function0 access$getSelectedTabIndexProvider$p(TimelineComponentState p0) {
        return selectedTabIndexProvider;
    }

    public static final TimelineComponentStyle access$getStyle$p(TimelineComponentState p0) {
        return style;
    }

    public static final xu6 access$getWindowSize(TimelineComponentState p0) {
        p0.getWindowSize();
        return TimelineComponentState.getWindowSize(..);
    }

    private final PresentedTimelinePartial getPresentedPartial() {
        presentedPartial$delegate.getValue();
        return zt5.getValue(..);
    }

    private final xu6 getWindowSize() {
        windowSize$delegate.getValue();
        return zt5.getValue(..);
    }

    private final void setWindowSize(xu6 p0) {
        windowSize$delegate.setValue(p0);
        return;
    }

    public static void update$default(TimelineComponentState p0, xu6 p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        p0.update(0);
        return;
    }

    public final int getColumnGutter() {
        columnGutter$delegate.getValue();
        zt5.getValue(..).intValue();
        return Number.intValue(..);
    }

    public final TimelineComponent$IconAlignment getIconAlignment() {
        iconAlignment$delegate.getValue();
        return zt5.getValue(..);
    }

    public final int getItemSpacing() {
        itemSpacing$delegate.getValue();
        zt5.getValue(..).intValue();
        return Number.intValue(..);
    }

    public final List getItems() {
        items$delegate.getValue();
        return zt5.getValue(..);
    }

    public final cd4 getMargin() {
        margin$delegate.getValue();
        return zt5.getValue(..);
    }

    public final cd4 getPadding() {
        padding$delegate.getValue();
        return zt5.getValue(..);
    }

    public final Size getSize() {
        size$delegate.getValue();
        return zt5.getValue(..);
    }

    public final int getTextSpacing() {
        textSpacing$delegate.getValue();
        zt5.getValue(..).intValue();
        return Number.intValue(..);
    }

    public final boolean getVisible() {
        zt5.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    public final void update(xu6 p0) {
        if (if-eqz(p0)) goto L_5;
        TimelineComponentState.setWindowSize(p0);
      L_5:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentStateKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

public final class TimelineComponentStateKt {
    public static final TimelineComponentState rememberUpdatedTimelineComponentState(TimelineComponentStyle p0, PaywallState$Loaded$Components p1, yo0 p2, int p3) {
        p0.getClass();
        p1.getClass();
        p2.e0(-68787644);
        p2.e0(-1876023031);
        if (if-le(-1876023031, 32)) goto L_25;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_29;
      L_25:
        if (if-ne(gp0.f(..), 32)) goto L_2b;
      L_29:
      L_2b:
      L_2c:
        p2.Q();
        if (if-nez(0)) goto L_36;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_3e;
      L_36:
        new TimelineComponentStateKt$rememberUpdatedTimelineComponentState$1$1(p1);
        p2.o0(new TimelineComponentStateKt$rememberUpdatedTimelineComponentState$1$1(..));
      L_3e:
        p2.q(0);
        p2.e0(-1876020826);
        if (if-le(-1876023031, 32)) goto L_51;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_55;
      L_51:
        if (if-ne(gp0.f(..), 32)) goto L_57;
      L_55:
      L_57:
      L_58:
        p2.Q();
        if (if-nez(0)) goto L_60;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_68;
      L_60:
        new TimelineComponentStateKt$rememberUpdatedTimelineComponentState$2$1(p1);
        p2.o0(new TimelineComponentStateKt$rememberUpdatedTimelineComponentState$2$1(..));
      L_68:
        p2.q(0);
        p2.e0(-1876018450);
        if (if-le(-1876023031, 32)) goto L_7c;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_80;
      L_7c:
        if (if-ne(gp0.f(..), 32)) goto L_82;
      L_80:
      L_82:
      L_83:
        p2.Q();
        if (if-nez(0)) goto L_8b;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_93;
      L_8b:
        new TimelineComponentStateKt$rememberUpdatedTimelineComponentState$3$1(p1);
        p2.o0(new TimelineComponentStateKt$rememberUpdatedTimelineComponentState$3$1(..));
      L_93:
        p2.q(0);
        p2.e0(-1876016117);
        if (if-le(-1876023031, 32)) goto L_a6;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_ac;
      L_a6:
        if (if-ne(gp0.f(..), 32)) goto L_ab;
      L_ab:
      L_ac:
        p2.Q();
        if (if-nez(0)) goto L_b4;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_bc;
      L_b4:
        new TimelineComponentStateKt$rememberUpdatedTimelineComponentState$4$1(p1);
        p2.o0(new TimelineComponentStateKt$rememberUpdatedTimelineComponentState$4$1(..));
      L_bc:
        p2.q(0);
        TimelineComponentStateKt.rememberUpdatedTimelineComponentState(p0, new TimelineComponentStateKt$rememberUpdatedTimelineComponentState$1$1(..), new TimelineComponentStateKt$rememberUpdatedTimelineComponentState$2$1(..), new TimelineComponentStateKt$rememberUpdatedTimelineComponentState$3$1(..), new TimelineComponentStateKt$rememberUpdatedTimelineComponentState$4$1(..), p2, -1876016117);
        p2.q(0);
        return TimelineComponentStateKt.rememberUpdatedTimelineComponentState(..);
    }

    private static final TimelineComponentState rememberUpdatedTimelineComponentState(TimelineComponentStyle p0, Function0 p1, Function0 p2, Function0 p3, Function0 p4, yo0 p5, int p6) {
        p5.e0(1273616038);
        nf4.j(0, p5);
        a.a();
        p5.e0(-1875998043);
        if (if-le(-1875998043, 4)) goto L_26;
        p5.f(p0);
        if (if-nez(gp0.f(..))) goto L_2a;
      L_26:
        if (if-ne(p6, 4)) goto L_2c;
      L_2a:
      L_2c:
      L_2d:
        p5.Q();
        if (if-nez(0)) goto L_37;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_45;
      L_37:
        new TimelineComponentState(wu6.a(..), p0, p1, p2, p3, p4);
        p5.o0(new TimelineComponentState(..));
      L_45:
        p5.q(0);
        new TimelineComponentState(..).update(wu6.a(..));
        p5.q(0);
        return new TimelineComponentState(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

public final class TimelineComponentViewKt {
    public static final void TimelineComponentView(TimelineComponentStyle p0, PaywallState$Loaded$Components p1, av3 p2, yo0 p3, int p4, int p5) {
        p0.getClass();
        p1.getClass();
        p3.g0(2108618390);
        if (if-eqz(2108618390)) goto L_1d;
      L_1d:
        if (if-nez(2108618390)) goto L_2c;
        p3.f(p0);
        if (if-eqz(gp0.f(..))) goto L_29;
      L_29:
      L_2a:
      L_2c:
      L_2d:
        if (if-eqz(v7)) goto L_36;
      L_36:
        if (if-nez(v7)) goto L_45;
        p3.f(p1);
        if (if-eqz(gp0.f(..))) goto L_42;
      L_42:
      L_44:
      L_45:
        if (if-eqz(16)) goto L_50;
      L_4d:
      L_50:
        if (if-nez(p2)) goto L_4d;
        p3.f(p2);
        if (if-eqz(gp0.f(..))) goto L_5f;
      L_5f:
      L_60:
      L_61:
        if (if-ne(128, 146)) goto L_74;
        p3.F();
        if (if-nez(gp0.F(..))) goto L_6e;
      L_6e:
        p3.Y();
      L_71:
      L_74:
        if (if-eqz(16)) goto L_79;
      L_79:
        TimelineComponentStateKt.rememberUpdatedTimelineComponentState(p0, p1, p3, p4);
        TimelineComponentState.getVisible();
        if (if-nez(TimelineComponentState.getVisible(..))) goto L_96;
        p3.u();
        if (if-eqz(gp0.u(..))) goto L_344;
        new TimelineComponentViewKt$TimelineComponentView$1(p0, p1, xu3.d, p4, p5);
        d = new TimelineComponentViewKt$TimelineComponentView$1(..);
        return;
      L_96:
        TimelineComponentState.getSize();
        SizeKt.size$default(xu3.d, TimelineComponentState.getSize(..), 0, 0, 6, 0);
        TimelineComponentState.getMargin();
        qa7.P(SizeKt.size$default(..), TimelineComponentState.getMargin(..));
        TimelineComponentState.getPadding();
        qa7.P(qa7.P(..), TimelineComponentState.getPadding(..));
        gp0.u(..).e0(-1003410150);
        gp0.u(..).e0(212064437);
        gp0.u(..).q(0);
        gp0.u(..).j(m.h);
        gp0.u(..).Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_24e;
        new Object();
        new bt0(0, 0);
        new ArrayList();
        n0 = new ArrayList(..);
        new dj0(9, 0);
        new ArrayList();
        e = new ArrayList(..);
        new Object();
        i = new Object(..);
        v = new bt0(..);
        VarHandle.storeStoreFence();
        o0 = new dj0(..);
        new Object();
        a = 1;
        new ArrayList();
        d = new ArrayList(..);
        new ArrayList();
        f = 0;
        new Object();
        g = new Object(..);
        new ArrayList();
        e = new ArrayList(..);
        b = new bt0(..);
        c = new bt0(..);
        p0 = new Object(..);
        r0 = 0;
        new Object();
        a = 1000;
        b = 0;
        c = 0;
        e = 32;
        f = 32;
        h = 0;
        i = 0;
        j = 1;
        k = 0;
        l = 32;
        n = 0;
        o = 0;
        g = 0;
        new Object(..).s();
        new dj0(12, 0);
        new wo4();
        e = new wo4(..);
        new wo4();
        i = new wo4(..);
        v = 32;
        m = new dj0(..);
        new pp(new dj0(..));
        f = new wo4(..);
        g = 128;
        h = 0;
        new ls4(21, 0);
        i = new pp(..);
        VarHandle.storeStoreFence();
        i = new ls4(..);
        d = new pp(..);
        new pp(new dj0(..));
        p = new pp(..);
        VarHandle.storeStoreFence();
        s0 = new Object(..);
        t0 = 0;
        u0 = 0;
        v0 = new dj0(..);
        w0 = 4;
        x0 = 257;
        y0 = 0;
        z0 = 0;
        A0 = 0;
        B0 = 0;
        new HashSet();
        C0 = new HashSet(..);
        new Object();
        D0 = new Object(..);
        r0 = new Object(..);
        f = new Object(..);
        a = new bt0(..);
        new LinkedHashMap();
        b = new LinkedHashMap(..);
        new LinkedHashMap();
        c = new LinkedHashMap(..);
        new LinkedHashMap();
        d = new LinkedHashMap(..);
        new Object();
        b = 1;
        new HashMap();
        c = new HashMap(..);
        new HashMap();
        d = new HashMap(..);
        new HashMap();
        e = new HashMap(..);
        new vs0(new Object(..));
        f = new vs0(..);
        Integer.valueOf(0);
        g = 0;
        new ArrayList();
        h = new ArrayList(..);
        new ArrayList();
        i = new ArrayList(..);
        j = 1;
        a = Integer.valueOf(..);
        new HashMap(..).put(Integer.valueOf(..), new vs0(..));
        k = gp0.j(..);
        ht0.b(0, 0, 15);
        l = ht0.b(..);
        new ms5(1);
        e = new Object(..);
        VarHandle.storeStoreFence();
        a = new ms5(..);
        VarHandle.storeStoreFence();
        e = new Object(..);
        f = new Object(..);
        g = 2;
        new ArrayList();
        VarHandle.storeStoreFence();
        gp0.u(..).o0(new Object(..));
      L_24e:
        gp0.u(..).Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_27e;
        new Object();
        new ArrayList();
        new x90(new HashMap(..));
        a = new x90(..);
        c = 1000;
        d = 1000;
        f = 0;
        new ArrayList();
        g = new ArrayList(..);
        VarHandle.storeStoreFence();
        gp0.u(..).o0(new Object(..));
      L_27e:
        gp0.u(..).Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_28f;
        h.g(Boolean.FALSE);
        gp0.u(..).o0(h.g(..));
      L_28f:
        gp0.u(..).Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_2a1;
        new b(new Object(..));
        gp0.u(..).o0(new b(..));
      L_2a1:
        gp0.u(..).Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_2b8;
        new wg4(Unit.a, lv2.L);
        gp0.u(..).o0(new wg4(..));
      L_2b8:
        gp0.u(..).h(new Object(..));
        gp0.u(..).d(257);
        gp0.u(..).Q();
        if (if-nez(gp0.h(..))) goto L_2d5;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_2d0;
      L_2d0:
      L_2d5:
        new TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$2(new wg4(..), new Object(..), new b(..), new b(..), h.g(..));
        gp0.u(..).o0(new TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$2(..));
      L_2e7:
        gp0.u(..).Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_2f7;
        new TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$3(h.g(..), new b(..));
        gp0.u(..).o0(new TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$3(..));
      L_2f7:
        gp0.u(..).h(new Object(..));
        gp0.u(..).Q();
        if (if-nez(gp0.h(..))) goto L_306;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_30e;
      L_306:
        new TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$4(new Object(..));
        gp0.u(..).o0(new TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$4(..));
      L_30e:
        lg5.c(qa7.P(..), 0, new TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$4(..));
        new TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$5(new wg4(..), new Object(..), new TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$3(..), new TimelineComponentViewKt$TimelineComponentView$1(..), p1);
        i13.E(1200550679, new TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$5(..), gp0.u(..));
        c.a(lg5.c(..), i13.E(..), new TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$2(..), gp0.u(..), 48);
        gp0.u(..).q(0);
      L_32f:
        gp0.u(..).u();
        if (if-eqz(gp0.u(..))) goto L_344;
        new TimelineComponentViewKt$TimelineComponentView$3(p0, p1, new TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$3(..), p4, p5);
        d = new TimelineComponentViewKt$TimelineComponentView$3(..);
      L_344:
        return;
    }

    private static final bf1 TimelineComponentView$lambda$13$lambda$1(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final void TimelineComponentView_Align_TitleAndDescription_Preview(yo0 p0, int p1) {
        p0.g0(1930279475);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        PreviewHelpersKt.previewImageLoader(0, p0, 0, 1);
        ComposableSingletons$TimelineComponentViewKt.getLambda-2$revenuecatui_defaultsRelease();
        ImagePreviewsKt.ProvidePreviewImageLoader(PreviewHelpersKt.previewImageLoader(..), ComposableSingletons$TimelineComponentViewKt.getLambda-2$revenuecatui_defaultsRelease(..), p0, 48);
      L_26:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_33;
        new TimelineComponentViewKt$TimelineComponentView_Align_TitleAndDescription_Preview$1(p1);
        d = new TimelineComponentViewKt$TimelineComponentView_Align_TitleAndDescription_Preview$1(..);
      L_33:
        return;
    }

    private static final void TimelineComponentView_Align_Title_Preview(yo0 p0, int p1) {
        p0.g0(747423832);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        PreviewHelpersKt.previewImageLoader(0, p0, 0, 1);
        ComposableSingletons$TimelineComponentViewKt.getLambda-1$revenuecatui_defaultsRelease();
        ImagePreviewsKt.ProvidePreviewImageLoader(PreviewHelpersKt.previewImageLoader(..), ComposableSingletons$TimelineComponentViewKt.getLambda-1$revenuecatui_defaultsRelease(..), p0, 48);
      L_26:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_33;
        new TimelineComponentViewKt$TimelineComponentView_Align_Title_Preview$1(p1);
        d = new TimelineComponentViewKt$TimelineComponentView_Align_Title_Preview$1(..);
      L_33:
        return;
    }

    private static final void TimelineComponentView_Connector_Margin_Preview(yo0 p0, int p1) {
        p0.g0(475255038);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        PreviewHelpersKt.previewImageLoader(0, p0, 0, 1);
        ComposableSingletons$TimelineComponentViewKt.getLambda-3$revenuecatui_defaultsRelease();
        ImagePreviewsKt.ProvidePreviewImageLoader(PreviewHelpersKt.previewImageLoader(..), ComposableSingletons$TimelineComponentViewKt.getLambda-3$revenuecatui_defaultsRelease(..), p0, 48);
      L_26:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_33;
        new TimelineComponentViewKt$TimelineComponentView_Connector_Margin_Preview$1(p1);
        d = new TimelineComponentViewKt$TimelineComponentView_Connector_Margin_Preview$1(..);
      L_33:
        return;
    }

    private static final void TimelineComponentView_Size_Preview(Size p0, yo0 p1, int p2) {
        p1.g0(74978622);
        if (if-nez(74978622)) goto L_18;
        p1.f(p0);
        if (if-eqz(gp0.f(..))) goto L_15;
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
        PreviewHelpersKt.previewImageLoader(0, p1, 0, 1);
        new TimelineComponentViewKt$TimelineComponentView_Size_Preview$1(p0);
        i13.E(-111498279, new TimelineComponentViewKt$TimelineComponentView_Size_Preview$1(..), p1);
        ImagePreviewsKt.ProvidePreviewImageLoader(PreviewHelpersKt.previewImageLoader(..), i13.E(..), p1, 48);
      L_3f:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_4c;
        new TimelineComponentViewKt$TimelineComponentView_Size_Preview$2(p0, p2);
        d = new TimelineComponentViewKt$TimelineComponentView_Size_Preview$2(..);
      L_4c:
        return;
    }

    private static final void TimelineComponentView_TextSize_Preview(SizeConstraint p0, yo0 p1, int p2) {
        p1.g0(774105102);
        if (if-nez(774105102)) goto L_18;
        p1.f(p0);
        if (if-eqz(gp0.f(..))) goto L_15;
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
        PreviewHelpersKt.previewImageLoader(0, p1, 0, 1);
        new TimelineComponentViewKt$TimelineComponentView_TextSize_Preview$1(p0);
        i13.E(-408857751, new TimelineComponentViewKt$TimelineComponentView_TextSize_Preview$1(..), p1);
        ImagePreviewsKt.ProvidePreviewImageLoader(PreviewHelpersKt.previewImageLoader(..), i13.E(..), p1, 48);
      L_3f:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_4c;
        new TimelineComponentViewKt$TimelineComponentView_TextSize_Preview$2(p0, p2);
        d = new TimelineComponentViewKt$TimelineComponentView_TextSize_Preview$2(..);
      L_4c:
        return;
    }

    public static final bf1 access$TimelineComponentView$lambda$13$lambda$1(zt5 p0) {
        TimelineComponentViewKt.TimelineComponentView$lambda$13$lambda$1(p0);
        return TimelineComponentViewKt.TimelineComponentView$lambda$13$lambda$1(..);
    }

    public static final void access$TimelineComponentView_Align_TitleAndDescription_Preview(yo0 p0, int p1) {
        TimelineComponentViewKt.TimelineComponentView_Align_TitleAndDescription_Preview(p0, p1);
        return;
    }

    public static final void access$TimelineComponentView_Align_Title_Preview(yo0 p0, int p1) {
        TimelineComponentViewKt.TimelineComponentView_Align_Title_Preview(p0, p1);
        return;
    }

    public static final void access$TimelineComponentView_Connector_Margin_Preview(yo0 p0, int p1) {
        TimelineComponentViewKt.TimelineComponentView_Connector_Margin_Preview(p0, p1);
        return;
    }

    public static final void access$TimelineComponentView_Size_Preview(Size p0, yo0 p1, int p2) {
        TimelineComponentViewKt.TimelineComponentView_Size_Preview(p0, p1, p2);
        return;
    }

    public static final void access$TimelineComponentView_TextSize_Preview(SizeConstraint p0, yo0 p1, int p2) {
        TimelineComponentViewKt.TimelineComponentView_TextSize_Preview(p0, p1, p2);
        return;
    }

    public static final IconComponentStyle access$previewIcon-6xbWgXg(long p0, long p1, Size p2, cd4 p3, yo0 p4, int p5, int p6) {
        TimelineComponentViewKt.previewIcon-6xbWgXg(p0, v1, p1, v3, p2, p3, p4, p5, p6);
        return TimelineComponentViewKt.previewIcon-6xbWgXg(..);
    }

    public static final TimelineComponentStyle$ItemStyle access$previewItem(TextComponentStyle p0, TextComponentStyle p1, IconComponentStyle p2, TimelineComponentStyle$ConnectorStyle p3, yo0 p4, int p5, int p6) {
        TimelineComponentViewKt.previewItem(p0, p1, p2, p3, p4, p5, p6);
        return TimelineComponentViewKt.previewItem(..);
    }

    public static final List access$previewItems(cd4 p0, yo0 p1, int p2, int p3) {
        TimelineComponentViewKt.previewItems(p0, p1, p2, p3);
        return TimelineComponentViewKt.previewItems(..);
    }

    public static final TimelineComponentStyle access$previewStyle(int p0, int p1, int p2, TimelineComponent$IconAlignment p3, boolean p4, Size p5, cd4 p6, cd4 p7, List p8, yo0 p9, int p10, int p11) {
        TimelineComponentViewKt.previewStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return TimelineComponentViewKt.previewStyle(..);
    }

    private static final TimelineComponentStyle$ConnectorStyle previewConnectorStyle(int p0, cd4 p1, ColorStyle p2) {
        new ColorStyles(p2, 0, 2, 0);
        new TimelineComponentStyle$ConnectorStyle(p0, p1, new ColorStyles(..));
        return new TimelineComponentStyle$ConnectorStyle(..);
    }

    public static TimelineComponentStyle$ConnectorStyle previewConnectorStyle$default(int p0, cd4 p1, ColorStyle p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p4)) goto L_10;
        new gd4(0, 0, 0, 0);
      L_10:
        if (if-eqz(p3)) goto L_25;
        dd0.f(4290561265L, p3);
        ColorStyle$Solid.constructor-impl(dd0.f(..), p3);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), p3);
      L_25:
        TimelineComponentViewKt.previewConnectorStyle(8, new gd4(..), ColorStyle$Solid.box-impl(..));
        return TimelineComponentViewKt.previewConnectorStyle(..);
    }

    private static final IconComponentStyle previewIcon-6xbWgXg(long p0, long p1, Size p2, cd4 p3, yo0 p4, int p5, int p6) {
        p4.e0(-254474895);
        if (if-eqz(-254474895)) goto L_10;
      L_10:
        if (if-eqz(-254474895)) goto L_1d;
        dd0.f(4283919579L, v15);
      L_1d:
        if (if-eqz(-254474895)) goto L_34;
        new SizeConstraint$Fixed(20, 0);
        new SizeConstraint$Fixed(20, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
      L_34:
      L_36:
        if (if-eqz(new SizeConstraint$Fixed(..))) goto L_43;
        new gd4(4.0f, 4.0f, 4.0f, 4.0f);
      L_43:
      L_45:
        ColorStyle$Solid.constructor-impl(wk0.f, v13);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v13);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        ColorStyle$Solid.constructor-impl(dd0.f(..), v15);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v15);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new gd4(0, 0, 0, 0);
        PreviewHelpersKt.previewIconComponentStyle(p2, 0, new ColorStyles(..), new ColorStyles(..), p3, new gd4(..), 0, 0, 0, p4, v10, 258);
        p4.q(0);
        return PreviewHelpersKt.previewIconComponentStyle(..);
    }

    private static final TimelineComponentStyle$ItemStyle previewItem(TextComponentStyle p0, TextComponentStyle p1, IconComponentStyle p2, TimelineComponentStyle$ConnectorStyle p3, yo0 p4, int p5, int p6) {
        p4.e0(-1551417669);
        if (if-eqz(-1551417669)) goto L_1d;
        TimelineComponentViewKt.previewIcon-6xbWgXg(0L, v1, 0L, v3, 0, 0, p4, 0, 15);
      L_1d:
      L_1f:
        if (if-eqz(TimelineComponentViewKt.previewIcon-6xbWgXg(..))) goto L_2c;
        TimelineComponentViewKt.previewConnectorStyle$default(0, 0, 0, 7, 0);
      L_2c:
      L_2e:
        new TimelineComponentStyle$ItemStyle(p0, 1, p1, p2, p3, 0, 0, 0, 0, EmptyList.d, 320, 0);
        p4.q(0);
        return new TimelineComponentStyle$ItemStyle(..);
    }

    private static final TimelineComponentStyle$ItemStyle previewItem(String p0, String p1, IconComponentStyle p2, TimelineComponentStyle$ConnectorStyle p3, yo0 p4, int p5, int p6) {
        p4.e0(66138427);
        if (if-eqz(66138427)) goto L_1d;
        TimelineComponentViewKt.previewIcon-6xbWgXg(0L, v1, 0L, v3, 0, 0, p4, 0, 15);
      L_1d:
      L_1f:
        if (if-eqz(TimelineComponentViewKt.previewIcon-6xbWgXg(..))) goto L_2c;
        TimelineComponentViewKt.previewConnectorStyle$default(0, 0, 0, 7, 0);
      L_2c:
      L_2e:
        PreviewHelpersKt.previewTextComponentStyle$default(p0, 0, 0, FontWeight.BOLD, 0, HorizontalAlignment.LEADING, HorizontalAlignment.LEADING, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        PreviewHelpersKt.previewTextComponentStyle$default(p1, 0, 0, 0, 0, HorizontalAlignment.LEADING, HorizontalAlignment.LEADING, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        new TimelineComponentStyle$ItemStyle(PreviewHelpersKt.previewTextComponentStyle$default(..), 1, PreviewHelpersKt.previewTextComponentStyle$default(..), p2, p3, 0, 0, 0, 0, EmptyList.d, 320, 0);
        p4.q(0);
        return new TimelineComponentStyle$ItemStyle(..);
    }

    private static final List previewItems(cd4 p0, yo0 p1, int p2, int p3) {
        p1.e0(-2140988222);
        if (if-eqz(-2140988222)) goto L_17;
        new gd4(0, 0, 0, 0);
      L_17:
      L_19:
        TimelineComponentViewKt.previewConnectorStyle$default(0, p0, 0, 5, 0);
        TimelineComponentViewKt.previewItem("Today", "Description of what you get today if you subscribe with multiple lines to check wrapping", 0, TimelineComponentViewKt.previewConnectorStyle$default(..), p1, 54, 4);
        new SizeConstraint$Fixed(30, 0);
        new SizeConstraint$Fixed(30, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        TimelineComponentViewKt.previewIcon-6xbWgXg(0L, new SizeConstraint$Fixed(..), 0L, new SizeConstraint$Fixed(..), new Size(..), 0, p1, 384, 11);
        TimelineComponentViewKt.previewConnectorStyle$default(0, p0, 0, 5, 0);
        TimelineComponentViewKt.previewItem("Day X", "We'll remind you that your trial is ending soon", TimelineComponentViewKt.previewIcon-6xbWgXg(..), TimelineComponentViewKt.previewConnectorStyle$default(..), p1, 54, 0);
        dd0.f(4279227523L, v17);
        TimelineComponentViewKt.previewIcon-6xbWgXg(wk0.b, "We'll remind you that your trial is ending soon", dd0.f(..), TimelineComponentViewKt.previewConnectorStyle$default(..), 0, 0, p1, 54, 12);
        dd0.d(1037443);
        dd0.i0(dd0.d(..), p1);
        new ColorInfo$Gradient$Point(dd0.i0(..), 0);
        dd0.f(4279227523L, v17);
        dd0.i0(dd0.f(..), p1);
        new ColorInfo$Gradient$Point(dd0.i0(..), 100.0f);
        b.j(ColorInfo$Gradient$Point.<init>(..));
        new ColorInfo$Gradient$Linear(0, b.j(..));
        ColorStyleKt.toColorStyle(new ColorInfo$Gradient$Linear(..));
        TimelineComponentViewKt.previewConnectorStyle$default(0, p0, ColorStyleKt.toColorStyle(..), 1, 0);
        TimelineComponentViewKt.previewItem("Day Y", "You'll be charged. You can cancel anytime before.", TimelineComponentViewKt.previewIcon-6xbWgXg(..), TimelineComponentViewKt.previewConnectorStyle$default(..), p1, 54, 0);
        b.j(v0);
        p1.q(0);
        return b.j(..);
    }

    private static final TimelineComponentStyle previewStyle(int p0, int p1, int p2, TimelineComponent$IconAlignment p3, boolean p4, Size p5, cd4 p6, cd4 p7, List p8, yo0 p9, int p10, int p11) {
        p9.e0(-1453577113);
        if (if-eqz(-1453577113)) goto L_14;
      L_14:
      L_16:
        if (if-eqz(24)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(4)) goto L_27;
      L_27:
      L_29:
        if (if-eqz(8)) goto L_31;
      L_31:
      L_33:
        if (if-eqz(TimelineComponent$IconAlignment.TitleAndDescription)) goto L_3a;
      L_3a:
      L_3c:
        if (if-eqz(TimelineComponent$IconAlignment.TitleAndDescription)) goto L_4e;
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
      L_4e:
      L_50:
        if (if-eqz(SizeConstraint$Fill.INSTANCE)) goto L_5c;
        new gd4(5.0f, 5.0f, 5.0f, 5.0f);
      L_5c:
      L_5e:
        if (if-eqz(v12)) goto L_69;
        new gd4(5.0f, 5.0f, 5.0f, 5.0f);
      L_69:
      L_6b:
        if (if-eqz(p11)) goto L_75;
        TimelineComponentViewKt.previewItems(0, p9, 0, 1);
      L_75:
      L_77:
        new TimelineComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, 0, 0, 0, 0, EmptyList.d, 5120);
        p9.q(0);
        return new TimelineComponentStyle(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.ComposableSingletons$TimelineComponentViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

public final class ComposableSingletons$TimelineComponentViewKt {
    public static final ComposableSingletons$TimelineComponentViewKt INSTANCE;
    public static Function2 lambda-1;
    public static Function2 lambda-2;
    public static Function2 lambda-3;

    static <clinit>() {
        new ComposableSingletons$TimelineComponentViewKt();
        INSTANCE = new ComposableSingletons$TimelineComponentViewKt(..);
        new a(0, -1193220131, ComposableSingletons$TimelineComponentViewKt$lambda-1$1.INSTANCE);
        lambda-1 = new a(..);
        new a(0, 490589432, ComposableSingletons$TimelineComponentViewKt$lambda-2$1.INSTANCE);
        lambda-2 = new a(..);
        new a(0, -307258215, ComposableSingletons$TimelineComponentViewKt$lambda-3$1.INSTANCE);
        lambda-3 = new a(..);
        return;
    }

    public ComposableSingletons$TimelineComponentViewKt() {
        new Object();
        return;
    }

    public final Function2 getLambda-1$revenuecatui_defaultsRelease() {
        return ComposableSingletons$TimelineComponentViewKt.lambda-1;
    }

    public final Function2 getLambda-2$revenuecatui_defaultsRelease() {
        return ComposableSingletons$TimelineComponentViewKt.lambda-2;
    }

    public final Function2 getLambda-3$revenuecatui_defaultsRelease() {
        return ComposableSingletons$TimelineComponentViewKt.lambda-3;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.ComposableSingletons$TimelineComponentViewKt$lambda-1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class ComposableSingletons$TimelineComponentViewKt$lambda-1$1 extends Lambda {
    public static final ComposableSingletons$TimelineComponentViewKt$lambda-1$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$TimelineComponentViewKt$lambda-1$1();
        INSTANCE = new ComposableSingletons$TimelineComponentViewKt$lambda-1$1(..);
        return;
    }

    public ComposableSingletons$TimelineComponentViewKt$lambda-1$1() {
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ComposableSingletons$TimelineComponentViewKt$lambda-1$1.invoke(p0, Number.intValue(..));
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
        b.e(xu3.d, 1.0f);
        nx3.q(b.e(..), wk0.f, v2, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_4b;
        p0.k(d.b);
      L_4b:
        p0.r0();
      L_4e:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_6c;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_6f;
      L_6c:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_6f:
        ha4.z(p0, b.d(..), d.d);
        TimelineComponentViewKt.access$previewStyle(0, 0, 0, TimelineComponent$IconAlignment.Title, 0, 0, 0, 0, 0, p0, 3072, 503);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        TimelineComponentViewKt.TimelineComponentView(TimelineComponentViewKt.access$previewStyle(..), PreviewHelpersKt.previewEmptyState(..), 0, p0, 0, 4);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.ComposableSingletons$TimelineComponentViewKt$lambda-2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class ComposableSingletons$TimelineComponentViewKt$lambda-2$1 extends Lambda {
    public static final ComposableSingletons$TimelineComponentViewKt$lambda-2$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$TimelineComponentViewKt$lambda-2$1();
        INSTANCE = new ComposableSingletons$TimelineComponentViewKt$lambda-2$1(..);
        return;
    }

    public ComposableSingletons$TimelineComponentViewKt$lambda-2$1() {
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ComposableSingletons$TimelineComponentViewKt$lambda-2$1.invoke(p0, Number.intValue(..));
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
        b.e(xu3.d, 1.0f);
        nx3.q(b.e(..), wk0.f, v2, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_4b;
        p0.k(d.b);
      L_4b:
        p0.r0();
      L_4e:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_6c;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_6f;
      L_6c:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_6f:
        ha4.z(p0, b.d(..), d.d);
        TimelineComponentViewKt.access$previewStyle(0, 0, 0, TimelineComponent$IconAlignment.TitleAndDescription, 0, 0, 0, 0, 0, p0, 3072, 503);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        TimelineComponentViewKt.TimelineComponentView(TimelineComponentViewKt.access$previewStyle(..), PreviewHelpersKt.previewEmptyState(..), 0, p0, 0, 4);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.ComposableSingletons$TimelineComponentViewKt$lambda-3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class ComposableSingletons$TimelineComponentViewKt$lambda-3$1 extends Lambda {
    public static final ComposableSingletons$TimelineComponentViewKt$lambda-3$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$TimelineComponentViewKt$lambda-3$1();
        INSTANCE = new ComposableSingletons$TimelineComponentViewKt$lambda-3$1(..);
        return;
    }

    public ComposableSingletons$TimelineComponentViewKt$lambda-3$1() {
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ComposableSingletons$TimelineComponentViewKt$lambda-3$1.invoke(p0, Number.intValue(..));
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
        b.e(xu3.d, 1.0f);
        nx3.q(b.e(..), wk0.f, v2, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_4b;
        p0.k(d.b);
      L_4b:
        p0.r0();
      L_4e:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_6c;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_6f;
      L_6c:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_6f:
        ha4.z(p0, b.d(..), d.d);
        new gd4(0, 12.0f, 0, 12.0f);
        TimelineComponentViewKt.access$previewItems(new gd4(..), p0, 6, 0);
        TimelineComponentViewKt.access$previewStyle(0, 0, 0, TimelineComponent$IconAlignment.TitleAndDescription, 0, 0, 0, 0, TimelineComponentViewKt.access$previewItems(..), p0, 3072, 247);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        TimelineComponentViewKt.TimelineComponentView(TimelineComponentViewKt.access$previewStyle(..), PreviewHelpersKt.previewEmptyState(..), 0, p0, 0, 4);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentState$1 extends Lambda {
    public static final TimelineComponentState$1 INSTANCE;

    static <clinit>() {
        new TimelineComponentState$1();
        INSTANCE = new TimelineComponentState$1(..);
        return;
    }

    public TimelineComponentState$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        TimelineComponentState$1.invoke();
        return TimelineComponentState$1.invoke(..);
    }

    public final Map invoke() {
        c.c();
        return c.c(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$ItemState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

public final class TimelineComponentState$ItemState {
    public static final int $stable;
    private final zt5 connector$delegate;
    private final Function0 customVariablesProvider;
    private final zt5 description$delegate;
    private final zt5 icon$delegate;
    private final PackageAwareDelegate packageAwareDelegate;
    private final zt5 presentedPartial$delegate;
    private final Function0 selectedOfferEligibilityProvider;
    private final Function0 selectedPackageInfoProvider;
    private final Function0 selectedTabIndexProvider;
    private final TimelineComponentStyle$ItemStyle style;
    private final zt5 title$delegate;
    private final zt5 visible$delegate;
    private final uy3 windowSize$delegate;

    public TimelineComponentState$ItemState(xu6 p0, TimelineComponentStyle$ItemStyle p1, Function0 p2, Function0 p3, Function0 p4, Function0 p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new Object();
        style = p1;
        selectedPackageInfoProvider = p2;
        selectedTabIndexProvider = p3;
        selectedOfferEligibilityProvider = p4;
        customVariablesProvider = p5;
        h.g(p0);
        windowSize$delegate = h.g(..);
        new PackageAwareDelegate(p1, p2, p3, p4);
        packageAwareDelegate = new PackageAwareDelegate(..);
        new TimelineComponentState$ItemState$presentedPartial$2(new Object(..));
        h.e(new TimelineComponentState$ItemState$presentedPartial$2(..));
        presentedPartial$delegate = h.e(..);
        new TimelineComponentState$ItemState$visible$2(new Object(..));
        h.e(new TimelineComponentState$ItemState$visible$2(..));
        visible$delegate = h.e(..);
        new TimelineComponentState$ItemState$title$2(new Object(..));
        h.e(new TimelineComponentState$ItemState$title$2(..));
        title$delegate = h.e(..);
        new TimelineComponentState$ItemState$description$2(new Object(..));
        h.e(new TimelineComponentState$ItemState$description$2(..));
        description$delegate = h.e(..);
        new TimelineComponentState$ItemState$icon$2(new Object(..));
        h.e(new TimelineComponentState$ItemState$icon$2(..));
        icon$delegate = h.e(..);
        new TimelineComponentState$ItemState$connector$2(new Object(..));
        h.e(new TimelineComponentState$ItemState$connector$2(..));
        connector$delegate = h.e(..);
        return;
    }

    public TimelineComponentState$ItemState(xu6 p0, TimelineComponentStyle$ItemStyle p1, Function0 p2, Function0 p3, Function0 p4, Function0 p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        new TimelineComponentState$ItemState(p0, p1, p2, p3, p4, TimelineComponentState$ItemState$1.INSTANCE);
        return;
    }

    public static final Function0 access$getCustomVariablesProvider$p(TimelineComponentState$ItemState p0) {
        return customVariablesProvider;
    }

    public static final PackageAwareDelegate access$getPackageAwareDelegate$p(TimelineComponentState$ItemState p0) {
        return packageAwareDelegate;
    }

    public static final PresentedTimelineItemPartial access$getPresentedPartial(TimelineComponentState$ItemState p0) {
        p0.getPresentedPartial();
        return TimelineComponentState$ItemState.getPresentedPartial(..);
    }

    public static final Function0 access$getSelectedPackageInfoProvider$p(TimelineComponentState$ItemState p0) {
        return selectedPackageInfoProvider;
    }

    public static final TimelineComponentStyle$ItemStyle access$getStyle$p(TimelineComponentState$ItemState p0) {
        return style;
    }

    public static final xu6 access$getWindowSize(TimelineComponentState$ItemState p0) {
        p0.getWindowSize();
        return TimelineComponentState$ItemState.getWindowSize(..);
    }

    private final PresentedTimelineItemPartial getPresentedPartial() {
        presentedPartial$delegate.getValue();
        return zt5.getValue(..);
    }

    private final xu6 getWindowSize() {
        windowSize$delegate.getValue();
        return zt5.getValue(..);
    }

    private final void setWindowSize(xu6 p0) {
        windowSize$delegate.setValue(p0);
        return;
    }

    public static void update$default(TimelineComponentState$ItemState p0, xu6 p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        p0.update(0);
        return;
    }

    public final TimelineComponentStyle$ConnectorStyle getConnector() {
        connector$delegate.getValue();
        return zt5.getValue(..);
    }

    public final TextComponentStyle getDescription() {
        description$delegate.getValue();
        return zt5.getValue(..);
    }

    public final IconComponentStyle getIcon() {
        icon$delegate.getValue();
        return zt5.getValue(..);
    }

    public final TextComponentStyle getTitle() {
        title$delegate.getValue();
        return zt5.getValue(..);
    }

    public final boolean getVisible() {
        zt5.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    public final void update(xu6 p0) {
        if (if-eqz(p0)) goto L_5;
        TimelineComponentState$ItemState.setWindowSize(p0);
      L_5:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$ItemState$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentState$ItemState$1 extends Lambda {
    public static final TimelineComponentState$ItemState$1 INSTANCE;

    static <clinit>() {
        new TimelineComponentState$ItemState$1();
        INSTANCE = new TimelineComponentState$ItemState$1(..);
        return;
    }

    public TimelineComponentState$ItemState$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        TimelineComponentState$ItemState$1.invoke();
        return TimelineComponentState$ItemState$1.invoke(..);
    }

    public final Map invoke() {
        c.c();
        return c.c(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$ItemState$connector$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentState$ItemState$connector$2 extends Lambda {
    final TimelineComponentState$ItemState this$0;

    public TimelineComponentState$ItemState$connector$2(TimelineComponentState$ItemState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final TimelineComponentStyle$ConnectorStyle invoke() {
        TimelineComponentState$ItemState.access$getPresentedPartial(this$0);
        if (if-eqz(TimelineComponentState$ItemState.access$getPresentedPartial(..))) goto L_10;
        PresentedTimelineItemPartial.getConnectorStyle();
        if (if-nez(PresentedTimelineItemPartial.getConnectorStyle(..))) goto L_f;
      L_f:
        return PresentedTimelineItemPartial.getConnectorStyle(..);
      L_10:
        TimelineComponentState$ItemState.access$getStyle$p(this$0);
        TimelineComponentStyle$ItemStyle.getConnector();
        return TimelineComponentStyle$ItemStyle.getConnector(..);
    }

    public Object invoke() {
        TimelineComponentState$ItemState$connector$2.invoke();
        return TimelineComponentState$ItemState$connector$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$ItemState$description$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentState$ItemState$description$2 extends Lambda {
    final TimelineComponentState$ItemState this$0;

    public TimelineComponentState$ItemState$description$2(TimelineComponentState$ItemState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final TextComponentStyle invoke() {
        TimelineComponentState$ItemState.access$getStyle$p(this$0);
        TimelineComponentStyle$ItemStyle.getDescription();
        return TimelineComponentStyle$ItemStyle.getDescription(..);
    }

    public Object invoke() {
        TimelineComponentState$ItemState$description$2.invoke();
        return TimelineComponentState$ItemState$description$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$ItemState$icon$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentState$ItemState$icon$2 extends Lambda {
    final TimelineComponentState$ItemState this$0;

    public TimelineComponentState$ItemState$icon$2(TimelineComponentState$ItemState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final IconComponentStyle invoke() {
        TimelineComponentState$ItemState.access$getStyle$p(this$0);
        TimelineComponentStyle$ItemStyle.getIcon();
        return TimelineComponentStyle$ItemStyle.getIcon(..);
    }

    public Object invoke() {
        TimelineComponentState$ItemState$icon$2.invoke();
        return TimelineComponentState$ItemState$icon$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$ItemState$presentedPartial$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentState$ItemState$presentedPartial$2 extends Lambda {
    final TimelineComponentState$ItemState this$0;

    public TimelineComponentState$ItemState$presentedPartial$2(TimelineComponentState$ItemState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final PresentedTimelineItemPartial invoke() {
        TimelineComponentState$ItemState.access$getWindowSize(this$0);
        ScreenCondition.Companion.from(TimelineComponentState$ItemState.access$getWindowSize(..));
        TimelineComponentState$ItemState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.isSelected();
        if (if-eqz(PackageAwareDelegate.isSelected(..))) goto L_1b;
      L_1b:
      L_1d:
        TimelineComponentState$ItemState.access$getStyle$p(this$0);
        TimelineComponentStyle$ItemStyle.getOverrides();
        TimelineComponentState$ItemState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.getOfferEligibility();
        TimelineComponentState$ItemState.access$getSelectedPackageInfoProvider$p(this$0);
        Function0.invoke();
        if (if-eqz(Function0.invoke(..))) goto L_4c;
        Function0.invoke(..).getRcPackage();
        if (if-eqz(PaywallState$Loaded$Components$SelectedPackageInfo.getRcPackage(..))) goto L_4c;
        Package.getIdentifier();
      L_4c:
      L_4d:
        TimelineComponentState$ItemState.access$getCustomVariablesProvider$p(this$0);
        Function0.invoke();
        new ConditionContext(0, Function0.invoke(..), 0, 4, 0);
        PresentedPartialKt.buildPresentedPartial(TimelineComponentStyle$ItemStyle.getOverrides(..), ScreenCondition$Companion.from(..), PackageAwareDelegate.getOfferEligibility(..), ComponentViewState.DEFAULT, new ConditionContext(..));
        return PresentedPartialKt.buildPresentedPartial(..);
    }

    public Object invoke() {
        TimelineComponentState$ItemState$presentedPartial$2.invoke();
        return TimelineComponentState$ItemState$presentedPartial$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$ItemState$title$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentState$ItemState$title$2 extends Lambda {
    final TimelineComponentState$ItemState this$0;

    public TimelineComponentState$ItemState$title$2(TimelineComponentState$ItemState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final TextComponentStyle invoke() {
        TimelineComponentState$ItemState.access$getStyle$p(this$0);
        TimelineComponentStyle$ItemStyle.getTitle();
        return TimelineComponentStyle$ItemStyle.getTitle(..);
    }

    public Object invoke() {
        TimelineComponentState$ItemState$title$2.invoke();
        return TimelineComponentState$ItemState$title$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$ItemState$visible$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentState$ItemState$visible$2 extends Lambda {
    final TimelineComponentState$ItemState this$0;

    public TimelineComponentState$ItemState$visible$2(TimelineComponentState$ItemState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Boolean invoke() {
        TimelineComponentState$ItemState.access$getPresentedPartial(this$0);
        if (if-eqz(TimelineComponentState$ItemState.access$getPresentedPartial(..))) goto L_19;
        PresentedTimelineItemPartial.getPartial();
        if (if-eqz(PresentedTimelineItemPartial.getPartial(..))) goto L_19;
        PartialTimelineComponentItem.getVisible();
        if (if-eqz(PartialTimelineComponentItem.getVisible(..))) goto L_19;
        Boolean.booleanValue();
      L_19:
        TimelineComponentState$ItemState.access$getStyle$p(this$0);
        TimelineComponentStyle$ItemStyle.getVisible();
      L_23:
        Boolean.valueOf(TimelineComponentStyle$ItemStyle.getVisible(..));
        return Boolean.valueOf(..);
    }

    public Object invoke() {
        TimelineComponentState$ItemState$visible$2.invoke();
        return TimelineComponentState$ItemState$visible$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$columnGutter$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentState$columnGutter$2 extends Lambda {
    final TimelineComponentState this$0;

    public TimelineComponentState$columnGutter$2(TimelineComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Integer invoke() {
        TimelineComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TimelineComponentState.access$getPresentedPartial(..))) goto L_19;
        PresentedTimelinePartial.getPartial();
        if (if-eqz(PresentedTimelinePartial.getPartial(..))) goto L_19;
        PartialTimelineComponent.getColumnGutter();
        if (if-eqz(PartialTimelineComponent.getColumnGutter(..))) goto L_19;
        Integer.intValue();
      L_19:
        TimelineComponentState.access$getStyle$p(this$0);
        TimelineComponentStyle.getColumnGutter();
      L_23:
        Integer.valueOf(TimelineComponentStyle.getColumnGutter(..));
        return Integer.valueOf(..);
    }

    public Object invoke() {
        TimelineComponentState$columnGutter$2.invoke();
        return TimelineComponentState$columnGutter$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$iconAlignment$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentState$iconAlignment$2 extends Lambda {
    final TimelineComponentState this$0;

    public TimelineComponentState$iconAlignment$2(TimelineComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final TimelineComponent$IconAlignment invoke() {
        TimelineComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TimelineComponentState.access$getPresentedPartial(..))) goto L_16;
        PresentedTimelinePartial.getPartial();
        if (if-eqz(PresentedTimelinePartial.getPartial(..))) goto L_16;
        PartialTimelineComponent.getIconAlignment();
        if (if-nez(PartialTimelineComponent.getIconAlignment(..))) goto L_15;
      L_15:
        return PartialTimelineComponent.getIconAlignment(..);
      L_16:
        TimelineComponentState.access$getStyle$p(this$0);
        TimelineComponentStyle.getIconAlignment();
        return TimelineComponentStyle.getIconAlignment(..);
    }

    public Object invoke() {
        TimelineComponentState$iconAlignment$2.invoke();
        return TimelineComponentState$iconAlignment$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$itemSpacing$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentState$itemSpacing$2 extends Lambda {
    final TimelineComponentState this$0;

    public TimelineComponentState$itemSpacing$2(TimelineComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Integer invoke() {
        TimelineComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TimelineComponentState.access$getPresentedPartial(..))) goto L_19;
        PresentedTimelinePartial.getPartial();
        if (if-eqz(PresentedTimelinePartial.getPartial(..))) goto L_19;
        PartialTimelineComponent.getItemSpacing();
        if (if-eqz(PartialTimelineComponent.getItemSpacing(..))) goto L_19;
        Integer.intValue();
      L_19:
        TimelineComponentState.access$getStyle$p(this$0);
        TimelineComponentStyle.getItemSpacing();
      L_23:
        Integer.valueOf(TimelineComponentStyle.getItemSpacing(..));
        return Integer.valueOf(..);
    }

    public Object invoke() {
        TimelineComponentState$itemSpacing$2.invoke();
        return TimelineComponentState$itemSpacing$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$items$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentState$items$2 extends Lambda {
    final TimelineComponentState this$0;

    public TimelineComponentState$items$2(TimelineComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        TimelineComponentState$items$2.invoke();
        return TimelineComponentState$items$2.invoke(..);
    }

    public final List invoke() {
        TimelineComponentState.access$getStyle$p(this$0);
        TimelineComponentStyle.getItems();
        ok0.p(TimelineComponentStyle.getItems(..), 10);
        new ArrayList(ok0.p(..));
        TimelineComponentStyle.getItems(..).iterator();
      L_1b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_45;
        Iterable.iterator(..).next();
        TimelineComponentState.access$getWindowSize(this$0);
        TimelineComponentState.access$getSelectedPackageInfoProvider$p(this$0);
        TimelineComponentState.access$getSelectedTabIndexProvider$p(this$0);
        TimelineComponentState.access$getSelectedOfferEligibilityProvider$p(this$0);
        TimelineComponentState.access$getCustomVariablesProvider$p(this$0);
        new TimelineComponentState$ItemState(TimelineComponentState.access$getWindowSize(..), Iterator.next(..), TimelineComponentState.access$getSelectedPackageInfoProvider$p(..), TimelineComponentState.access$getSelectedTabIndexProvider$p(..), TimelineComponentState.access$getSelectedOfferEligibilityProvider$p(..), TimelineComponentState.access$getCustomVariablesProvider$p(..));
        new ArrayList(..).add(new TimelineComponentState$ItemState(..));
      L_45:
        return new ArrayList(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$margin$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentState$margin$2 extends Lambda {
    final TimelineComponentState this$0;

    public TimelineComponentState$margin$2(TimelineComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final cd4 invoke() {
        TimelineComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TimelineComponentState.access$getPresentedPartial(..))) goto L_1f;
        PresentedTimelinePartial.getPartial();
        if (if-eqz(PresentedTimelinePartial.getPartial(..))) goto L_1f;
        PartialTimelineComponent.getMargin();
        if (if-eqz(PartialTimelineComponent.getMargin(..))) goto L_1f;
        PaddingKt.toPaddingValues$default(PartialTimelineComponent.getMargin(..), 0, 1, 0);
        if (if-nez(PaddingKt.toPaddingValues$default(..))) goto L_1e;
      L_1e:
        return PaddingKt.toPaddingValues$default(..);
      L_1f:
        TimelineComponentState.access$getStyle$p(this$0);
        TimelineComponentStyle.getMargin();
        return TimelineComponentStyle.getMargin(..);
    }

    public Object invoke() {
        TimelineComponentState$margin$2.invoke();
        return TimelineComponentState$margin$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$padding$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentState$padding$2 extends Lambda {
    final TimelineComponentState this$0;

    public TimelineComponentState$padding$2(TimelineComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final cd4 invoke() {
        TimelineComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TimelineComponentState.access$getPresentedPartial(..))) goto L_1f;
        PresentedTimelinePartial.getPartial();
        if (if-eqz(PresentedTimelinePartial.getPartial(..))) goto L_1f;
        PartialTimelineComponent.getPadding();
        if (if-eqz(PartialTimelineComponent.getPadding(..))) goto L_1f;
        PaddingKt.toPaddingValues$default(PartialTimelineComponent.getPadding(..), 0, 1, 0);
        if (if-nez(PaddingKt.toPaddingValues$default(..))) goto L_1e;
      L_1e:
        return PaddingKt.toPaddingValues$default(..);
      L_1f:
        TimelineComponentState.access$getStyle$p(this$0);
        TimelineComponentStyle.getPadding();
        return TimelineComponentStyle.getPadding(..);
    }

    public Object invoke() {
        TimelineComponentState$padding$2.invoke();
        return TimelineComponentState$padding$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$presentedPartial$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentState$presentedPartial$2 extends Lambda {
    final TimelineComponentState this$0;

    public TimelineComponentState$presentedPartial$2(TimelineComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final PresentedTimelinePartial invoke() {
        TimelineComponentState.access$getWindowSize(this$0);
        ScreenCondition.Companion.from(TimelineComponentState.access$getWindowSize(..));
        TimelineComponentState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.isSelected();
        if (if-eqz(PackageAwareDelegate.isSelected(..))) goto L_1b;
      L_1b:
      L_1d:
        TimelineComponentState.access$getStyle$p(this$0);
        TimelineComponentStyle.getOverrides();
        TimelineComponentState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.getOfferEligibility();
        TimelineComponentState.access$getSelectedPackageInfoProvider$p(this$0);
        Function0.invoke();
        if (if-eqz(Function0.invoke(..))) goto L_4c;
        Function0.invoke(..).getRcPackage();
        if (if-eqz(PaywallState$Loaded$Components$SelectedPackageInfo.getRcPackage(..))) goto L_4c;
        Package.getIdentifier();
      L_4c:
      L_4d:
        TimelineComponentState.access$getCustomVariablesProvider$p(this$0);
        Function0.invoke();
        new ConditionContext(0, Function0.invoke(..), 0, 4, 0);
        PresentedPartialKt.buildPresentedPartial(TimelineComponentStyle.getOverrides(..), ScreenCondition$Companion.from(..), PackageAwareDelegate.getOfferEligibility(..), ComponentViewState.DEFAULT, new ConditionContext(..));
        return PresentedPartialKt.buildPresentedPartial(..);
    }

    public Object invoke() {
        TimelineComponentState$presentedPartial$2.invoke();
        return TimelineComponentState$presentedPartial$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$size$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentState$size$2 extends Lambda {
    final TimelineComponentState this$0;

    public TimelineComponentState$size$2(TimelineComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Size invoke() {
        TimelineComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TimelineComponentState.access$getPresentedPartial(..))) goto L_16;
        PresentedTimelinePartial.getPartial();
        if (if-eqz(PresentedTimelinePartial.getPartial(..))) goto L_16;
        PartialTimelineComponent.getSize();
        if (if-nez(PartialTimelineComponent.getSize(..))) goto L_15;
      L_15:
        return PartialTimelineComponent.getSize(..);
      L_16:
        TimelineComponentState.access$getStyle$p(this$0);
        TimelineComponentStyle.getSize();
        return TimelineComponentStyle.getSize(..);
    }

    public Object invoke() {
        TimelineComponentState$size$2.invoke();
        return TimelineComponentState$size$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$textSpacing$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentState$textSpacing$2 extends Lambda {
    final TimelineComponentState this$0;

    public TimelineComponentState$textSpacing$2(TimelineComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Integer invoke() {
        TimelineComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TimelineComponentState.access$getPresentedPartial(..))) goto L_19;
        PresentedTimelinePartial.getPartial();
        if (if-eqz(PresentedTimelinePartial.getPartial(..))) goto L_19;
        PartialTimelineComponent.getTextSpacing();
        if (if-eqz(PartialTimelineComponent.getTextSpacing(..))) goto L_19;
        Integer.intValue();
      L_19:
        TimelineComponentState.access$getStyle$p(this$0);
        TimelineComponentStyle.getTextSpacing();
      L_23:
        Integer.valueOf(TimelineComponentStyle.getTextSpacing(..));
        return Integer.valueOf(..);
    }

    public Object invoke() {
        TimelineComponentState$textSpacing$2.invoke();
        return TimelineComponentState$textSpacing$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentState$visible$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentState$visible$2 extends Lambda {
    final TimelineComponentState this$0;

    public TimelineComponentState$visible$2(TimelineComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Boolean invoke() {
        TimelineComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TimelineComponentState.access$getPresentedPartial(..))) goto L_19;
        PresentedTimelinePartial.getPartial();
        if (if-eqz(PresentedTimelinePartial.getPartial(..))) goto L_19;
        PartialTimelineComponent.getVisible();
        if (if-eqz(PartialTimelineComponent.getVisible(..))) goto L_19;
        Boolean.booleanValue();
      L_19:
        TimelineComponentState.access$getStyle$p(this$0);
        TimelineComponentStyle.getVisible();
      L_23:
        Boolean.valueOf(TimelineComponentStyle.getVisible(..));
        return Boolean.valueOf(..);
    }

    public Object invoke() {
        TimelineComponentState$visible$2.invoke();
        return TimelineComponentState$visible$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentStateKt$rememberUpdatedTimelineComponentState$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentStateKt$rememberUpdatedTimelineComponentState$1$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public TimelineComponentStateKt$rememberUpdatedTimelineComponentState$1$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final PaywallState$Loaded$Components$SelectedPackageInfo invoke() {
        $paywallState.getSelectedPackageInfo();
        return PaywallState$Loaded$Components.getSelectedPackageInfo(..);
    }

    public Object invoke() {
        TimelineComponentStateKt$rememberUpdatedTimelineComponentState$1$1.invoke();
        return TimelineComponentStateKt$rememberUpdatedTimelineComponentState$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentStateKt$rememberUpdatedTimelineComponentState$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentStateKt$rememberUpdatedTimelineComponentState$2$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public TimelineComponentStateKt$rememberUpdatedTimelineComponentState$2$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final Integer invoke() {
        $paywallState.getSelectedTabIndex();
        Integer.valueOf(PaywallState$Loaded$Components.getSelectedTabIndex(..));
        return Integer.valueOf(..);
    }

    public Object invoke() {
        TimelineComponentStateKt$rememberUpdatedTimelineComponentState$2$1.invoke();
        return TimelineComponentStateKt$rememberUpdatedTimelineComponentState$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentStateKt$rememberUpdatedTimelineComponentState$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentStateKt$rememberUpdatedTimelineComponentState$3$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public TimelineComponentStateKt$rememberUpdatedTimelineComponentState$3$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final OfferEligibility invoke() {
        $paywallState.getSelectedOfferEligibility();
        return PaywallState$Loaded$Components.getSelectedOfferEligibility(..);
    }

    public Object invoke() {
        TimelineComponentStateKt$rememberUpdatedTimelineComponentState$3$1.invoke();
        return TimelineComponentStateKt$rememberUpdatedTimelineComponentState$3$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentStateKt$rememberUpdatedTimelineComponentState$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentStateKt$rememberUpdatedTimelineComponentState$4$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public TimelineComponentStateKt$rememberUpdatedTimelineComponentState$4$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        TimelineComponentStateKt$rememberUpdatedTimelineComponentState$4$1.invoke();
        return TimelineComponentStateKt$rememberUpdatedTimelineComponentState$4$1.invoke(..);
    }

    public final Map invoke() {
        $paywallState.getMergedCustomVariables();
        return PaywallState$Loaded$Components.getMergedCustomVariables(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

public final class TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$1 extends Lambda {
    final Channel $channel;
    final z15 $compositionSource;
    final uy3 $contentTracker;
    final uy3 $end;
    final rs0 $scope;
    final uy3 $start;
    final PaywallState$Loaded$Components $state$inlined;
    final TimelineComponentState $timelineState$inlined;

    public TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$1(uy3 p0, z15 p1, rs0 p2, Channel p3, uy3 p4, uy3 p5, TimelineComponentState p6, PaywallState$Loaded$Components p7) {
        $contentTracker = p0;
        $scope = p2;
        $channel = p3;
        $start = p4;
        $end = p5;
        $timelineState$inlined = p6;
        $state$inlined = p7;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_11;
        p0.F();
        if (if-eqz(gp0.F(..))) goto L_11;
        p0.Y();
        return;
      L_11:
        $contentTracker.setValue(Unit.a);
        throw 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

public final class TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$1$1 extends Lambda {
    final Channel $channel;
    final uy3 $end;
    final rs0 $scope;
    final uy3 $start;

    public TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$1$1(rs0 p0, uy3 p1, uy3 p2, Channel p3) {
        $scope = p0;
        $start = p1;
        $end = p2;
        $channel = p3;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        a.B();
        new Object();
        a = ca0.B(..);
        new HashMap();
        new HashMap();
        new HashMap();
        VarHandle.storeStoreFence();
        $start.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_38;
        $end.getValue();
        if (if-nez(zt5.getValue(..))) goto L_32;
      L_32:
        $channel.d(new Object(..));
        return;
      L_38:
        $start.setValue(new Object(..));
        $start.getValue();
        $end.setValue(zt5.getValue(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

public final class TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$2 {
    final b $constraintSet;
    final uy3 $contentTracker;
    final wn3 $measurer;
    final int $optimizationLevel;
    final uy3 $remeasureRequesterState;

    public TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$2(uy3 p0, wn3 p1, b p2, int p3, uy3 p4) {
        $contentTracker = p0;
        $measurer = p1;
        $constraintSet = p2;
        $optimizationLevel = p3;
        $remeasureRequesterState = p4;
        new Object();
        return;
    }

    public int maxIntrinsicHeight(hs2 p0, List p1, int p2) {
        qn3.maxIntrinsicHeight(p0, p1, p2);
        return qn3.maxIntrinsicHeight(..);
    }

    public int maxIntrinsicWidth(hs2 p0, List p1, int p2) {
        qn3.maxIntrinsicWidth(p0, p1, p2);
        return qn3.maxIntrinsicWidth(..);
    }

    public final rn3 measure-3p2s80s(sn3 p0, List p1, long p2) {
        $contentTracker.getValue();
        p0.getLayoutDirection();
        p1.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_2b;
        ft0.k(p2, v41);
        ft0.j(p2, v41);
        o40.g(ft0.k(..), ft0.j(..));
      L_2b:
        ft0.g(p2, v41);
        if (if-eqz(ft0.g(..))) goto L_3c;
        ft0.i(p2, v41);
        yc1.d(ft0.i(..));
      L_3c:
        new yc1(yc1.M);
        ft0.k(p2, v41);
        if (if-ltz(ft0.k(..))) goto L_49;
        e = ft0.k(..);
      L_49:
        e0 = new yc1(..);
        ft0.f(p2, v41);
        if (if-eqz(ft0.f(..))) goto L_60;
        ft0.h(p2, v41);
        yc1.d(ft0.h(..));
      L_60:
        new yc1(yc1.M);
        ft0.j(p2, v41);
        if (if-ltz(ft0.j(..))) goto L_6d;
        e = ft0.j(..);
      L_6d:
        f0 = new yc1(..);
        e0.a(a, 0);
        f0.a(a, 1);
        l = p2;
        if (if-ne(ft0.j(..), LayoutDirection.e)) goto L_85;
      L_85:
      L_86:
        b = 0;
        b.clear();
        c.clear();
        d.clear();
        if (if-nez(v)) goto L_a8;
        p1.size();
        A.size();
        if (if-eq(List.size(..), ArrayList.size(..))) goto L_ab;
      L_a8:
      L_ab:
        p1.size();
      L_b0:
        if (if-ge(0, List.size(..))) goto L_d7;
        p1.get(0);
        List.get(..).q();
        if (if-eqz(1)) goto L_c5;
      L_c5:
      L_c6:
        A.get(0);
        Intrinsics.c(0, ArrayList.get(..));
        if (if-nez(Intrinsics.c(..))) goto L_d1;
      L_d1:
      L_d7:
        a.a(e, p1);
      L_de:
        c.keySet();
        HashMap.keySet(..).iterator();
      L_e6:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_fe;
        Set.iterator(..).next();
        c.get(Iterator.next(..));
        HashMap.get(..).a();
        b25.a(..).x();
      L_fe:
        c.clear();
        Integer.valueOf(0);
        c.put(Integer.valueOf(..), f);
        d.clear();
        e.clear();
        h.clear();
        j = 1;
        $constraintSet.d(e, p1);
        a.a(e, p1);
        n0.clear();
        e0.a(a, 0);
        f0.a(a, 1);
        d.keySet();
        HashMap.keySet(..).iterator();
      L_137:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_15d;
        Set.iterator(..).next();
        d.get(Iterator.next(..));
        HashMap.get(..).s();
        if (if-eqz(oc2.s(..))) goto L_137;
        c.get(Iterator.next(..));
        if (if-nez(HashMap.get(..))) goto L_159;
        e.b(Iterator.next(..));
      L_159:
        xt5.b(..).b(oc2.s(..));
      L_15d:
        c.keySet();
        HashMap.keySet(..).iterator();
      L_165:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_19b;
        Set.iterator(..).next();
        c.get(Iterator.next(..));
        if (if-eq(HashMap.get(..), f)) goto L_165;
        HashMap.get(..).c();
        if (if-eqz(b25.c(..))) goto L_165;
        HashMap.get(..).c();
        b25.c(..).s();
        if (if-eqz(oc2.s(..))) goto L_165;
        c.get(Iterator.next(..));
        if (if-nez(HashMap.get(..))) goto L_197;
        e.b(Iterator.next(..));
      L_197:
        xt5.b(..).b(oc2.s(..));
      L_19b:
        c.keySet();
        HashMap.keySet(..).iterator();
      L_1a3:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1ea;
        Set.iterator(..).next();
        c.get(Iterator.next(..));
        if (if-eq(HashMap.get(..), f)) goto L_1e5;
        HashMap.get(..).a();
        HashMap.get(..).getKey();
        b25.getKey(..).toString();
        f0 = Object.toString(..);
        R = 0;
        HashMap.get(..).c();
        if (if-eqz(b25.c(..))) goto L_1d1;
        HashMap.get(..).apply();
      L_1d1:
        n0.add(b25.a(..));
        if (if-eqz(R)) goto L_1e2;
        n0.remove(b25.a(..));
        b25.a(..).x();
      L_1e2:
        R = a;
      L_1e5:
        n0.b(a);
      L_1ea:
        d.keySet();
        HashMap.keySet(..).iterator();
      L_1f3:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_233;
        Set.iterator(..).next();
        d.get(Iterator.next(..));
        HashMap.get(..).s();
        if (if-eqz(oc2.s(..))) goto L_22f;
        m0.iterator();
      L_20f:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_22b;
        ArrayList.iterator(..).next();
        c.get(Iterator.next(..));
        HashMap.get(..).s();
        HashMap.get(..).a();
        oc2.s(..).K(b25.a(..));
      L_22b:
        HashMap.get(..).apply();
      L_22f:
        HashMap.get(..).apply();
      L_233:
        c.keySet();
        HashMap.keySet(..).iterator();
      L_23b:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2a9;
        Set.iterator(..).next();
        c.get(Iterator.next(..));
        if (if-eq(HashMap.get(..), f)) goto L_2a7;
        HashMap.get(..).c();
        if (if-eqz(b25.c(..))) goto L_2a7;
        HashMap.get(..).c();
        b25.c(..).s();
        if (if-eqz(oc2.s(..))) goto L_2a7;
        m0.iterator();
      L_267:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2a4;
        ArrayList.iterator(..).next();
        c.get(Iterator.next(..));
        if (if-eqz(HashMap.get(..))) goto L_281;
        HashMap.get(..).a();
        oc2.s(..).K(b25.a(..));
      L_281:
        if (if-eqz(HashMap.get(..))) goto L_28f;
        b25.a(..).a();
        oc2.s(..).K(b25.a(..));
      L_28f:
        new StringBuilder("couldn't find reference for ");
        new StringBuilder(..).append(b25.a(..));
        new StringBuilder(..).toString();
        System.out.println(StringBuilder.toString(..));
      L_2a2:
      L_2a4:
        HashMap.get(..).apply();
      L_2a7:
      L_2a9:
        c.keySet();
        HashMap.keySet(..).iterator();
      L_2b1:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d3;
        Set.iterator(..).next();
        c.get(Iterator.next(..));
        HashMap.get(..).apply();
        HashMap.get(..).a();
        if (if-eqz(b25.a(..))) goto L_2b1;
        if (if-eqz(Iterator.next(..))) goto L_2b1;
        Iterator.next(..).toString();
        k = Object.toString(..);
      L_2d3:
        ft0.i(p2, v15);
        a.H(ft0.i(..));
        ft0.h(p2, v15);
        a.E(ft0.h(..));
        o0.e0(a);
        x0 = $optimizationLevel;
        a.O(512);
        q = ct0.O(..);
        n0.size();
        a.n();
        a.k();
        if (if-ne(new StringBuilder(..), 128)) goto L_316;
      L_316:
      L_317:
        if (if-nez(0)) goto L_321;
        if (if-ne(x0, 64)) goto L_31f;
      L_31f:
      L_321:
      L_322:
        if (if-eqz(1)) goto L_38a;
      L_329:
        if (if-ge(0, ArrayList.size(..))) goto L_38a;
        n0.get(0);
        if (if-ne(Q, ConstraintWidget$DimensionBehaviour.i)) goto L_346;
      L_343:
      L_346:
      L_349:
        if (if-ne(Q, ConstraintWidget$DimensionBehaviour.i)) goto L_34f;
      L_34f:
      L_350:
        if (if-eqz(0)) goto L_35c;
        if (if-eqz(0)) goto L_35c;
        if (if-lez(U)) goto L_35c;
      L_35c:
      L_35d:
        ArrayList.get(..).s();
        if (if-eqz(bt0.s(..))) goto L_368;
        if (if-eqz(0)) goto L_368;
      L_365:
      L_368:
        ArrayList.get(..).t();
        if (if-eqz(bt0.t(..))) goto L_371;
        if (if-eqz(0)) goto L_371;
      L_371:
        if (if-eqz(0)) goto L_376;
      L_376:
        ArrayList.get(..).s();
        if (if-nez(bt0.s(..))) goto L_365;
        ArrayList.get(..).t();
        if (if-eqz(bt0.t(..))) goto L_383;
      L_383:
      L_38a:
      L_38e:
        if (if-eqz(0)) goto L_914;
        Math.min(C, 0);
        Math.min(C, 0);
        if (if-eqz(a)) goto L_550;
        n0.iterator();
      L_3b6:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_413;
        ArrayList.iterator(..).next();
        if (if-nez(d)) goto L_3d3;
        new d(Iterator.next(..));
        d = new d(..);
      L_3d3:
        if (if-nez(e)) goto L_3de;
        new e(Iterator.next(..));
        e = new e(..);
      L_3de:
        a = 0;
        j = 0;
        g = 0;
        h.c();
        j = 0;
        i.c();
        j = 0;
        j = 0;
        j = 0;
        g = 0;
        e.j();
      L_413:
        if (if-nez(d)) goto L_424;
        new d(b);
        d = new d(..);
      L_424:
        if (if-nez(e)) goto L_42f;
        new e(b);
        e = new e(..);
      L_42f:
        a = 0;
        j = 0;
        g = 0;
        h.c();
        j = 0;
        i.c();
        j = 0;
        j = 0;
        j = 0;
        g = 0;
        e.j();
        d.clear();
        d.e();
        e.e();
        d.add(d);
        d.add(e);
        n0.iterator();
      L_483:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_50c;
        ArrayList.iterator(..).next();
        if (if-eqz(p1)) goto L_4b6;
        new f(Iterator.next(..));
        d.e();
        e.e();
        f = r0;
        d.add(new f(..));
      L_4af:
      L_4b6:
        ArrayList.iterator(..).s();
        if (if-eqz(bt0.s(..))) goto L_4d6;
        if (if-nez(b)) goto L_4c8;
        new ke0(ArrayList.iterator(..), 0);
        b = new ke0(..);
      L_4c8:
        if (if-nez(0)) goto L_4d0;
        new HashSet();
      L_4d0:
        new HashSet(..).add(b);
      L_4d6:
        d.add(d);
      L_4db:
        ArrayList.iterator(..).t();
        if (if-eqz(bt0.t(..))) goto L_4fa;
        if (if-nez(c)) goto L_4ed;
        new ke0(ArrayList.iterator(..), 1);
        c = new ke0(..);
      L_4ed:
        if (if-nez(new HashSet(..))) goto L_4f4;
        new HashSet();
      L_4f4:
        new HashSet(..).add(c);
      L_4fa:
        d.add(e);
      L_4ff:
        if (if-eqz(e)) goto L_4af;
        new f(ArrayList.iterator(..));
        d.add(new f(..));
      L_50c:
        if (if-eqz(new HashSet(..))) goto L_511;
        d.addAll(new HashSet(..));
      L_511:
        d.iterator();
      L_515:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_525;
        ArrayList.iterator(..).next();
        Iterator.next(..).e();
      L_525:
        d.iterator();
      L_529:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_53e;
        ArrayList.iterator(..).next();
        if (if-ne(b, c)) goto L_53a;
      L_53a:
        Iterator.next(..).d();
      L_53e:
        e.clear();
        p0.b(d, 0, e);
        p0.b(e, 1, e);
        a = 0;
      L_550:
      L_558:
        n0.iterator();
      L_560:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_8ef;
        ArrayList.iterator(..).next();
        if (if-ne(e0, 8)) goto L_5a0;
        a = 1;
      L_5a0:
        if (if-gez(v31)) goto L_5ad;
        if (if-ne(Q, ConstraintWidget$DimensionBehaviour.i)) goto L_5ad;
        r = 2;
      L_5ad:
        if (if-gez(v32)) goto L_5bb;
        if (if-ne(p0, ConstraintWidget$DimensionBehaviour.i)) goto L_5bb;
        s = 2;
      L_5bb:
      L_5bd:
        if (if-lez(U)) goto L_5f6;
        if (if-ne(Q, ConstraintWidget$DimensionBehaviour.i)) goto L_5d1;
        if (if-eq(p0, ConstraintWidget$DimensionBehaviour.e)) goto L_5cd;
        if (if-ne(p0, ConstraintWidget$DimensionBehaviour.d)) goto L_5d1;
      L_5cd:
      L_5d1:
      L_5d5:
        r = 3;
      L_5d7:
      L_5da:
        if (if-ne(p0, ConstraintWidget$DimensionBehaviour.i)) goto L_5e3;
        if (if-eq(Q, ConstraintWidget$DimensionBehaviour.e)) goto L_5e0;
        if (if-ne(Q, ConstraintWidget$DimensionBehaviour.d)) goto L_5e3;
      L_5e0:
        s = 3;
      L_5e3:
        if (if-ne(Q, ConstraintWidget$DimensionBehaviour.i)) goto L_5d7;
        if (if-ne(p0, ConstraintWidget$DimensionBehaviour.i)) goto L_5d7;
        if (if-nez(r)) goto L_5ef;
        r = 3;
      L_5ef:
        if (if-nez(s)) goto L_5fa;
        s = 3;
      L_5f6:
      L_5fa:
        if (if-ne(Q, ConstraintWidget$DimensionBehaviour.i)) goto L_60a;
        if (if-ne(r, 1)) goto L_60a;
        if (if-eqz(f)) goto L_609;
        if (if-nez(f)) goto L_60a;
      L_609:
      L_60a:
        if (if-ne(p0, ConstraintWidget$DimensionBehaviour.i)) goto L_61b;
        if (if-ne(s, 1)) goto L_61b;
        if (if-eqz(f)) goto L_619;
        if (if-nez(f)) goto L_61b;
      L_619:
      L_61b:
      L_61c:
        d = ConstraintWidget$DimensionBehaviour.e;
        a = r;
        d = p0;
        a = s;
        if (if-eq(ConstraintWidget$DimensionBehaviour.e, ConstraintWidget$DimensionBehaviour.v)) goto L_636;
        if (if-eq(ConstraintWidget$DimensionBehaviour.e, ConstraintWidget$DimensionBehaviour.d)) goto L_636;
        if (if-ne(ConstraintWidget$DimensionBehaviour.e, ConstraintWidget$DimensionBehaviour.e)) goto L_64a;
      L_636:
        if (if-eq(p0, ConstraintWidget$DimensionBehaviour.v)) goto L_63c;
        if (if-eq(p0, ConstraintWidget$DimensionBehaviour.d)) goto L_63c;
        if (if-ne(p0, ConstraintWidget$DimensionBehaviour.e)) goto L_64a;
      L_63c:
      L_64a:
        if (if-ne(p0, ConstraintWidget$DimensionBehaviour.i)) goto L_654;
        if (if-eq(ConstraintWidget$DimensionBehaviour.d, ConstraintWidget$DimensionBehaviour.e)) goto L_652;
        if (if-ne(ConstraintWidget$DimensionBehaviour.d, 64)) goto L_654;
      L_652:
      L_654:
      L_65f:
        if (if-ne(p0, 2)) goto L_6b7;
        if (if-ne(ConstraintWidget$DimensionBehaviour.e, 64)) goto L_676;
        p0.c(Iterator.next(..), 64, 0, 64, 0);
      L_673:
      L_676:
      L_67f:
        Iterator.next(..).k();
        p0.c(Iterator.next(..), 0, 0, 0, bt0.k(..));
        Iterator.next(..).n();
        e.d(bt0.n(..));
        Iterator.next(..).k();
        e.d(bt0.k(..));
        a = 1;
      L_6a9:
      L_6ad:
      L_6b7:
        if (if-ne(p0, 1)) goto L_6d8;
        p0.c(Iterator.next(..), 64, 0, c, 0);
        Iterator.next(..).n();
        m = bt0.n(..);
      L_6d5:
      L_6d8:
        if (if-ne(p0, 2)) goto L_713;
        if (if-eq(0, 64)) goto L_6e7;
        if (if-ne(0, s)) goto L_6e3;
      L_6e3:
      L_6e7:
        c.n();
        Iterator.next(..).k();
        p0.c(Iterator.next(..), 64, c, 64, bt0.k(..));
        Iterator.next(..).n();
        e.d(bt0.n(..));
        Iterator.next(..).k();
        e.d(bt0.k(..));
        a = 1;
      L_713:
        if (if-eqz(f)) goto L_722;
        if (if-nez(f)) goto L_6e3;
      L_722:
        p0.c(Iterator.next(..), 64, 0, 64, 0);
        Iterator.next(..).n();
        e.d(bt0.n(..));
        Iterator.next(..).k();
        e.d(bt0.k(..));
        a = 1;
      L_746:
        if (if-ne(1, ConstraintWidget$DimensionBehaviour.i)) goto L_74e;
        if (if-eq(bt0.k(..), 64)) goto L_74c;
        if (if-ne(bt0.k(..), 64)) goto L_74e;
      L_74c:
      L_74e:
      L_752:
      L_756:
        if (if-ne(e, 3)) goto L_79f;
        if (if-ne(1, 64)) goto L_767;
        p0.c(Iterator.next(..), 64, 0, 64, 0);
      L_767:
      L_76c:
        Iterator.next(..).n();
        if (if-ne(V, -1)) goto L_779;
      L_779:
        p0.c(Iterator.next(..), 64, bt0.n(..), 64, 0);
        Iterator.next(..).n();
        e.d(bt0.n(..));
        Iterator.next(..).k();
        e.d(bt0.k(..));
        a = 1;
      L_79f:
        if (if-ne(U, 1)) goto L_7bd;
        p0.c(Iterator.next(..), bt0.k(..), 0, 64, 0);
        Iterator.next(..).k();
        m = bt0.k(..);
      L_7bd:
        if (if-ne(U, 2)) goto L_7f5;
        if (if-eq(bt0.k(..), 64)) goto L_7c8;
        if (if-ne(bt0.k(..), V)) goto L_752;
      L_7c8:
        Iterator.next(..).n();
        c.k();
        p0.c(Iterator.next(..), bt0.k(..), bt0.n(..), 64, 0);
        Iterator.next(..).n();
        e.d(bt0.n(..));
        Iterator.next(..).k();
        e.d(bt0.k(..));
        a = 1;
      L_7f5:
        if (if-eqz(f)) goto L_803;
        if (if-nez(f)) goto L_752;
      L_803:
        p0.c(Iterator.next(..), 64, 0, 1, 0);
        Iterator.next(..).n();
        e.d(bt0.n(..));
        Iterator.next(..).k();
        e.d(bt0.k(..));
        a = 1;
      L_828:
        if (if-ne(64, ConstraintWidget$DimensionBehaviour.i)) goto L_875;
        if (if-ne(bt0.k(..), ConstraintWidget$DimensionBehaviour.i)) goto L_875;
        if (if-eq(p0, 1)) goto L_830;
        if (if-ne(U, 1)) goto L_833;
      L_830:
      L_833:
        if (if-ne(U, 2)) goto L_875;
        if (if-ne(p0, 2)) goto L_875;
        if (if-ne(bt0.k(..), 1)) goto L_875;
        if (if-ne(bt0.k(..), 1)) goto L_875;
        c.n();
        c.k();
        p0.c(Iterator.next(..), 1, 1, 1, 0);
        Iterator.next(..).n();
        e.d(bt0.n(..));
        Iterator.next(..).k();
        e.d(bt0.k(..));
        a = 1;
      L_875:
      L_87a:
        p0.c(Iterator.next(..), 64, 0, 64, 0);
        Iterator.next(..).n();
        m = bt0.n(..);
        Iterator.next(..).k();
        m = bt0.k(..);
      L_898:
      L_89b:
        Iterator.next(..).n();
        if (if-ne(64, V)) goto L_8ad;
        c.n();
      L_8ad:
        Iterator.next(..).k();
        if (if-ne(bt0.k(..), V)) goto L_8ca;
        c.k();
      L_8bd:
      L_8ca:
      L_8cc:
        p0.c(Iterator.next(..), 64, bt0.n(..), b, bt0.k(..));
        Iterator.next(..).n();
        e.d(bt0.n(..));
        Iterator.next(..).k();
        e.d(bt0.k(..));
        a = 1;
      L_8ef:
        W = 0;
        X = 0;
        h.d(0);
        h.d(0);
        a.I(0, 0);
      L_914:
      L_922:
        if (if-lez(2)) goto L_9c8;
        n0.size();
        a.O(64);
      L_933:
        if (if-ge(0, ArrayList.size(..))) goto L_9c3;
        n0.get(0);
        if (if-eqz(b)) goto L_946;
      L_941:
      L_943:
      L_946:
        if (if-eqz(0)) goto L_94b;
      L_94b:
        ArrayList.get(..).getClass();
        if (if-eqz(ct0.O(..))) goto L_965;
        if (if-eqz(d)) goto L_965;
        if (if-eqz(e)) goto L_965;
        if (if-eqz(j)) goto L_965;
        if (if-eqz(j)) goto L_965;
      L_965:
        ArrayList.get(..).j(0);
        ArrayList.get(..).j(1);
        if (if-ne(bt0.j(..), ConstraintWidget$DimensionBehaviour.i)) goto L_97f;
        if (if-eq(r, 1)) goto L_97f;
        if (if-ne(bt0.j(..), ConstraintWidget$DimensionBehaviour.i)) goto L_97f;
        if (if-eq(s, 1)) goto L_97f;
      L_97f:
      L_980:
        if (if-nez(0)) goto L_9b5;
        a.O(1);
        if (if-eqz(ct0.O(..))) goto L_9b5;
        if (if-nez(1)) goto L_9b5;
        if (if-ne(bt0.j(..), ConstraintWidget$DimensionBehaviour.i)) goto L_99b;
        if (if-nez(r)) goto L_99b;
        if (if-eq(bt0.j(..), ConstraintWidget$DimensionBehaviour.i)) goto L_99b;
        ArrayList.get(..).s();
        if (if-nez(bt0.s(..))) goto L_99b;
      L_99b:
        if (if-ne(bt0.j(..), ConstraintWidget$DimensionBehaviour.i)) goto L_9aa;
        if (if-nez(s)) goto L_9aa;
        if (if-eq(bt0.j(..), ConstraintWidget$DimensionBehaviour.i)) goto L_9aa;
        ArrayList.get(..).s();
        if (if-nez(bt0.s(..))) goto L_9aa;
      L_9aa:
        if (if-eq(bt0.j(..), ConstraintWidget$DimensionBehaviour.i)) goto L_9ae;
        if (if-ne(bt0.j(..), ConstraintWidget$DimensionBehaviour.i)) goto L_9b5;
      L_9ae:
        if (if-lez(U)) goto L_9b5;
      L_9b5:
        if (if-eqz(1)) goto L_9b8;
      L_9b8:
        o0.M(0, ArrayList.get(..), r0);
      L_9bc:
      L_9c3:
        r0.getClass();
      L_9c8:
      L_9c9:
        o0.e0(a);
        e.size();
        if (if-lez(2)) goto L_9d5;
        o0.a0(a, 0, bt0.k(..), 0);
      L_9d5:
        if (if-lez(ArrayList.size(..))) goto L_b78;
        if (if-ne(ArrayList.size(..), e)) goto L_9e1;
      L_9de:
      L_9e1:
      L_9e3:
        if (if-ne(Q, e)) goto L_9e9;
      L_9e9:
      L_9ea:
        a.n();
        Math.max(bt0.n(..), Z);
        a.k();
        Math.max(bt0.k(..), a0);
      L_a02:
        if (if-ge(0, ArrayList.size(..))) goto L_a9c;
        e.get(0);
        if (if-nez(0)) goto L_a22;
      L_a22:
        ArrayList.get(..).n();
        ArrayList.get(..).k();
        o0.M(1, ArrayList.get(..), 64);
        ArrayList.get(..).n();
        ArrayList.get(..).k();
        if (if-eq(bt0.n(..), bt0.n(..))) goto L_a67;
        ArrayList.get(..).H(bt0.n(..));
        if (if-eqz(0)) goto L_a65;
        if (if-le(W, Math.max(..))) goto L_a65;
        ArrayList.get(..).i(ConstraintAnchor$Type.i);
        bt0.i(..).e();
        Math.max(Math.max(..), ls0.e(..));
      L_a65:
      L_a67:
        if (if-eq(bt0.k(..), bt0.k(..))) goto L_a86;
        ArrayList.get(..).E(bt0.k(..));
        if (if-eqz(0)) goto L_a84;
        if (if-le(bt0.k(..), Math.max(..))) goto L_a84;
        ArrayList.get(..).i(ConstraintAnchor$Type.v);
        bt0.i(..).e();
        Math.max(Math.max(..), ls0.e(..));
      L_a84:
      L_a86:
      L_a8c:
      L_a9c:
      L_aa9:
        if (if-ge(0, 2)) goto L_b75;
      L_aad:
        if (if-ge(0, ArrayList.size(..))) goto L_b64;
        e.get(0);
        if (if-eqz(0)) goto L_ac1;
        if (if-eqz(0)) goto L_abe;
      L_abe:
      L_ac1:
        if (if-eqz(0)) goto L_ac6;
      L_ac6:
        if (if-ne(e0, 8)) goto L_acd;
      L_acd:
        if (if-eqz(h)) goto L_ae0;
        if (if-eqz(j)) goto L_ae0;
        if (if-eqz(j)) goto L_ae0;
      L_ae0:
        if (if-eqz(j)) goto L_aec;
      L_ae4:
      L_aec:
        ArrayList.get(..).n();
        ArrayList.get(..).k();
        if (if-ne(0, 1)) goto L_afe;
      L_afe:
        o0.M(2, ArrayList.get(..), 64);
        ArrayList.get(..).n();
        ArrayList.get(..).k();
        if (if-eq(bt0.n(..), bt0.n(..))) goto L_b32;
        ArrayList.get(..).H(bt0.n(..));
        if (if-eqz(0)) goto L_b30;
        if (if-le(W, Math.max(..))) goto L_b30;
        ArrayList.get(..).i(ConstraintAnchor$Type.i);
        bt0.i(..).e();
        Math.max(Math.max(..), ls0.e(..));
      L_b30:
      L_b32:
        if (if-eq(bt0.k(..), bt0.k(..))) goto L_b51;
        ArrayList.get(..).E(bt0.k(..));
        if (if-eqz(0)) goto L_b4f;
        if (if-le(ls0.e(..), Math.max(..))) goto L_b4f;
        ArrayList.get(..).i(ConstraintAnchor$Type.v);
        bt0.i(..).e();
        Math.max(Math.max(..), ls0.e(..));
      L_b4f:
      L_b51:
        if (if-eqz(E)) goto L_b5b;
        if (if-eq(Y, Y)) goto L_b5b;
      L_b5b:
      L_b64:
        if (if-eqz(1)) goto L_b75;
        o0.a0(a, 0, bt0.k(..), 0);
      L_b75:
      L_b78:
      L_b79:
        x0 = 0;
        a.O(512);
        q = ct0.O(..);
        a.n();
        a.k();
        o40.g(bt0.n(..), bt0.k(..));
      L_b91:
        $remeasureRequesterState.getValue();
        new TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$2$1($measurer, p1);
        sn3.j0(p0, 32, o40.g(..), new TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$2$1(..));
        return sn3.j0(..);
    }

    public int minIntrinsicHeight(hs2 p0, List p1, int p2) {
        qn3.minIntrinsicHeight(p0, p1, p2);
        return qn3.minIntrinsicHeight(..);
    }

    public int minIntrinsicWidth(hs2 p0, List p1, int p2) {
        qn3.minIntrinsicWidth(p0, p1, p2);
        return qn3.minIntrinsicWidth(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

public final class TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$2$1 extends Lambda {
    final List $measurables;
    final wn3 $measurer;

    public TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$2$1(wn3 p0, List p1) {
        $measurer = p0;
        $measurables = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$2$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(h p0) {
        d.isEmpty();
        if (if-eqz(Map.isEmpty(..))) goto L_7a;
        n0.size();
      L_17:
        if (if-ge(0, ArrayList.size(..))) goto L_7a;
        n0.get(0);
        if (if-eqz(d0)) goto L_77;
        if (if-eqz(a)) goto L_38;
        b = W;
        c = X;
        j.a(j);
      L_38:
        new Object();
        a = 0;
        b = 0;
        c = 0;
        d = 0x7fc00000;
        e = 0x7fc00000;
        f = 0x7fc00000;
        g = 0x7fc00000;
        h = 0x7fc00000;
        i = 0x7fc00000;
        j = 0x7fc00000;
        k = 0x7fc00000;
        l = 0x7fc00000;
        m = 0x7fc00000;
        n = 0x7fc00000;
        o = 0;
        new HashMap();
        p = new HashMap(..);
        a = a;
        b = b;
        c = c;
        new Object(..).a(j);
        VarHandle.storeStoreFence();
        d.put(d0, new Object(..));
      L_77:
      L_7a:
        $measurables.size();
      L_7f:
        if (if-ge(0, List.size(..))) goto L_103;
        $measurables.get(0);
        d.containsKey(List.get(..));
        if (if-nez(Map.containsKey(..))) goto L_bf;
        d.keySet();
        LinkedHashMap.keySet(..).iterator();
      L_97:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_b9;
        Iterable.iterator(..).next();
        db7.B(Iterator.next(..));
        if (if-eqz(db7.B(..))) goto L_97;
        db7.B(Iterator.next(..));
        db7.B(List.get(..));
        Intrinsics.c(db7.B(..), db7.B(..));
        if (if-eqz(Intrinsics.c(..))) goto L_97;
      L_b9:
      L_ba:
        if (if-nez(0)) goto L_c0;
      L_bf:
      L_c0:
        d.get(List.get(..));
        if (if-nez(LinkedHashMap.get(..))) goto L_c9;
      L_c9:
        b.get(List.get(..));
        if (if-nez(LinkedHashMap.get(..))) goto L_d4;
      L_d4:
        d.containsKey(List.get(..));
        if (if-nez(Map.containsKey(..))) goto L_fc;
        if (if-ltz(d)) goto L_e3;
      L_e3:
      L_e4:
        if (if-ltz(e)) goto L_e7;
      L_e7:
      L_e8:
        if (if-nez(0)) goto L_f0;
        nn2.a("width and height must be >= 0");
      L_f0:
        ht0.h(d, d, e, e);
        List.get(..).P(ht0.h(..), d);
        a.b(p0, nn3.P(..), LinkedHashMap.get(..));
      L_fc:
        a.b(p0, ht0.h(..), LinkedHashMap.get(..));
      L_ff:
      L_103:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

public final class TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$3 extends Lambda {
    final b $constraintSet;
    final uy3 $remeasureRequesterState;

    public TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$3(uy3 p0, b p1) {
        $remeasureRequesterState = p0;
        $constraintSet = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$3.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $remeasureRequesterState.getValue();
        zt5.getValue(..).booleanValue();
        Boolean.valueOf(Boolean.booleanValue(..));
        $remeasureRequesterState.setValue(Boolean.valueOf(..));
        v = 1;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$4
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

public final class TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$4 extends Lambda {
    final wn3 $measurer;

    public TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$4(wn3 p0) {
        $measurer = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$4.invoke(p0);
        return Unit.a;
    }

    public final void invoke(rg5 p0) {
        la6.b.getClass();
        p0.a(la6.b, $measurer);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$5
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

public final class TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$5 extends Lambda {
    final uy3 $contentTracker;
    final Function0 $onHelpersChanged;
    final rs0 $scope;
    final PaywallState$Loaded$Components $state$inlined;
    final TimelineComponentState $timelineState$inlined;

    public TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$5(uy3 p0, rs0 p1, Function0 p2, TimelineComponentState p3, PaywallState$Loaded$Components p4) {
        $contentTracker = p0;
        $scope = p1;
        $onHelpersChanged = p2;
        $timelineState$inlined = p3;
        $state$inlined = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TimelineComponentViewKt$TimelineComponentView$$inlined$ConstraintLayout$5.invoke(p0, Number.intValue(..));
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
        $contentTracker.setValue(Unit.a);
        w.clear();
        d = c;
        b = 0;
        f = 0;
        p0.e0(-425493899);
        new ArrayList();
        new ArrayList();
        p0.e0(-290820944);
        p0.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_64;
        new TimelineComponentViewKt$TimelineComponentView$2$biggestIconWidth$2$1($timelineState$inlined);
        h.e(new TimelineComponentViewKt$TimelineComponentView$2$biggestIconWidth$2$1(..));
        p0.o0(h.e(..));
      L_64:
        p0.q(0);
        p0.e0(-290812107);
        $timelineState$inlined.getItems();
        TimelineComponentState.getItems(..).iterator();
      L_7b:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_25b;
        List.iterator(..).next();
        if (if-nez(e)) goto L_9e;
        new s85(13);
        e = $scope;
        VarHandle.storeStoreFence();
        e = new s85(..);
      L_9e:
        e.d();
        e.d();
        e.d();
        e.d();
        rs0.c($scope, 2);
        CollectionsKt.V(new ArrayList(..));
        new ArrayList(..).add(rs0.d(..));
        rs0.c($scope, 0);
        new ArrayList(..).add(rs0.c(..));
        $timelineState$inlined.getItemSpacing();
        b.g(xu3.d, TimelineComponentState.getItemSpacing(..));
        p0.e0(-290798478);
        p0.f(rs0.c(..));
        p0.Q();
        if (if-nez(gp0.f(..))) goto L_f7;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_ff;
      L_f7:
        new TimelineComponentViewKt$TimelineComponentView$2$1$1(rs0.c(..));
        p0.o0(new TimelineComponentViewKt$TimelineComponentView$2$1$1(..));
      L_ff:
        p0.q(0);
        rs0.b(b.g(..), rs0.d(..), new TimelineComponentViewKt$TimelineComponentView$2$1$1(..));
        nf4.b(p0, rs0.b(..));
        p0.e0(-290792387);
        p0.f($timelineState$inlined);
        p0.f(CollectionsKt.V(..));
        p0.f(rs0.d(..));
        p0.f(rs0.d(..));
        p0.Q();
        if (if-nez(gp0.f(..))) goto L_135;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_131;
      L_131:
      L_135:
        new TimelineComponentViewKt$TimelineComponentView$2$2$1($timelineState$inlined, rs0.d(..), rs0.d(..), rs0.d(..), h.e(..));
        p0.o0(new TimelineComponentViewKt$TimelineComponentView$2$2$1(..));
      L_14f:
        p0.q(0);
        rs0.b(xu3.d, rs0.d(..), new TimelineComponentViewKt$TimelineComponentView$2$2$1(..));
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, rs0.b(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_17f;
        p0.k(d.b);
      L_17f:
        p0.r0();
      L_182:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_1a0;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_1a3;
      L_1a0:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_1a3:
        ha4.z(p0, b.d(..), d.d);
        Iterator.next(..).getIcon();
        b50.a.a(xu3.d, g26.w);
        IconComponentViewKt.IconComponentView(TimelineComponentState$ItemState.getIcon(..), $state$inlined, b50.a(..), p0, 0, 0);
        p0.q(1);
        Iterator.next(..).getTitle();
        p0.e0(-290757642);
        p0.f($timelineState$inlined);
        p0.f(rs0.d(..));
        p0.f(rs0.d(..));
        p0.Q();
        if (if-nez(gp0.f(..))) goto L_1e8;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1f2;
      L_1e8:
        new TimelineComponentViewKt$TimelineComponentView$2$4$1($timelineState$inlined, rs0.d(..), rs0.d(..));
        p0.o0(new TimelineComponentViewKt$TimelineComponentView$2$4$1(..));
      L_1f2:
        p0.q(0);
        rs0.b(xu3.d, rs0.d(..), new TimelineComponentViewKt$TimelineComponentView$2$4$1(..));
        TextComponentViewKt.TextComponentView(TimelineComponentState$ItemState.getTitle(..), $state$inlined, rs0.b(..), 0, p0, 0, 8);
        Iterator.next(..).getDescription();
        p0.e0(-290731176);
        if (if-nez(TimelineComponentState$ItemState.getDescription(..))) goto L_215;
      L_215:
        p0.e0(149598086);
        p0.f(0);
        p0.f($timelineState$inlined);
        p0.Q();
        if (if-nez(gp0.f(..))) goto L_230;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_23a;
      L_230:
        new TimelineComponentViewKt$TimelineComponentView$2$5$1$1(0, $timelineState$inlined);
        p0.o0(new TimelineComponentViewKt$TimelineComponentView$2$5$1$1(..));
      L_23a:
        p0.q(0);
        rs0.b(xu3.d, rs0.d(..), new TimelineComponentViewKt$TimelineComponentView$2$5$1$1(..));
        TextComponentViewKt.TextComponentView(TimelineComponentState$ItemState.getDescription(..), $state$inlined, rs0.b(..), 0, p0, 0, 8);
      L_24d:
        p0.q(0);
      L_25b:
        p0.q(0);
        p0.e0(-290710782);
        $timelineState$inlined.getItems();
        TimelineComponentState.getItems(..).iterator();
      L_277:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_407;
        Iterable.iterator(..).next();
        $timelineState$inlined.getItems();
        TimelineComponentState.getItems(..).size();
        if (if-ne(0, List.size(..))) goto L_294;
      L_294:
      L_295:
        new ArrayList(..).get(0);
        CollectionsKt.P(Iterator.hasNext(..), new ArrayList(..));
        Iterator.next(..).getConnector();
        p0.e0(-290702701);
        if (if-nez(TimelineComponentState$ItemState.getConnector(..))) goto L_2b9;
      L_2b9:
        $scope.d();
        2.getIcon();
        IconComponentStyle.getSize();
        p0.e0(149622693);
        p0.f(IconComponentStyle.getSize(..));
        p0.f(rs0.d(..));
        p0.Q();
        if (if-nez(gp0.f(..))) goto L_2e0;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_32d;
      L_2e0:
        2.getIcon();
        IconComponentStyle.getSize();
        IconComponentStyle.getSize(..).getHeight();
        if (if-eqz(gp0.Q(..))) goto L_2f3;
      L_2f3:
      L_2f4:
        if (if-eqz(0)) goto L_2fe;
        0.getValue-pVg5ArA();
      L_2fe:
      L_2ff:
        TimelineComponentViewKt.access$TimelineComponentView$lambda$13$lambda$1(h.e(..));
        if (if-eqz(TimelineComponentViewKt.access$TimelineComponentView$lambda$13$lambda$1(..))) goto L_31b;
        2.getConnector();
        if (if-eqz(TimelineComponentState$ItemState.getConnector(..))) goto L_313;
        TimelineComponentStyle$ConnectorStyle.getWidth();
      L_313:
      L_315:
      L_31b:
      L_31c:
        bf1.b(0);
        bf1.b(0);
        new Pair(bf1.b(..), bf1.b(..));
        p0.o0(new Pair(..));
      L_32d:
        p0.q(0);
        $timelineState$inlined.getItems();
        CollectionsKt.P(Iterator.hasNext(..), TimelineComponentState.getItems(..));
        if (if-eqz(CollectionsKt.P(..))) goto L_35c;
        CollectionsKt.P(..).getIcon();
        if (if-eqz(TimelineComponentState$ItemState.getIcon(..))) goto L_35c;
        IconComponentStyle.getSize();
        if (if-eqz(IconComponentStyle.getSize(..))) goto L_35c;
        IconComponentStyle.getSize(..).getHeight();
        if (if-eqz(Size.getHeight(..))) goto L_35c;
        SizeConstraintExtensionsKt.dpOrNull(Size.getHeight(..));
        if (if-eqz(SizeConstraintExtensionsKt.dpOrNull(..))) goto L_35c;
      L_35c:
      L_35d:
        2.getConnector();
        if (if-eqz(TimelineComponentState$ItemState.getConnector(..))) goto L_370;
        TimelineComponentStyle$ConnectorStyle.getMargin();
        if (if-nez(TimelineComponentStyle$ConnectorStyle.getMargin(..))) goto L_36c;
      L_36c:
      L_370:
        new gd4(0, 0, 0, 0);
      L_378:
        qa7.P($state$inlined, new gd4(..));
        u26.O(qa7.P(..), 0, d, 1);
        new Object();
        d = -1.0f;
        VarHandle.storeStoreFence();
        u26.O(..).then(new Object(..));
        p0.e0(149655852);
        p0.f(new Pair(..));
        p0.f(2);
        p0.f(ArrayList.get(..));
        p0.g(0);
        p0.f(CollectionsKt.P(..));
        p0.c(0);
        p0.Q();
        if (if-nez(gp0.f(..))) goto L_3c7;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_3dd;
      L_3c7:
        new TimelineComponentViewKt$TimelineComponentView$2$6$1$1(new Pair(..), 2, ArrayList.get(..), 0, CollectionsKt.P(..), 0);
        p0.o0(new TimelineComponentViewKt$TimelineComponentView$2$6$1$1(..));
      L_3dd:
        p0.q(0);
        rs0.b(av3.then(..), rs0.d(..), new TimelineComponentViewKt$TimelineComponentView$2$6$1$1(..));
        TimelineComponentStyle$ConnectorStyle.getColor();
        ColorStyleKt.getForCurrentTheme(TimelineComponentStyle$ConnectorStyle.getColor(..), p0, 0);
        OverlayKt.overlay$default(rs0.b(..), ColorStyleKt.getForCurrentTheme(..), 0, 2, 0);
        x40.a(OverlayKt.overlay$default(..), p0, 0);
      L_3f9:
        p0.q(0);
      L_407:
        p0.q(0);
        p0.q(0);
        if (if-eq(b, b)) goto L_419;
        tj1.h($onHelpersChanged, p0);
      L_419:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentViewKt$TimelineComponentView$1 extends Lambda {
    final int $$changed;
    final int $$default;
    final av3 $modifier;
    final PaywallState$Loaded$Components $state;
    final TimelineComponentStyle $style;

    public TimelineComponentViewKt$TimelineComponentView$1(TimelineComponentStyle p0, PaywallState$Loaded$Components p1, av3 p2, int p3, int p4) {
        $style = p0;
        $state = p1;
        $modifier = p2;
        $$changed = p3;
        $$default = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TimelineComponentViewKt$TimelineComponentView$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TimelineComponentViewKt.TimelineComponentView($style, $state, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView$2$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentViewKt$TimelineComponentView$2$1$1 extends Lambda {
    final ns0 $bottomContentBarrier;

    public TimelineComponentViewKt$TimelineComponentView$2$1$1(ns0 p0) {
        $bottomContentBarrier = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        TimelineComponentViewKt$TimelineComponentView$2$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(is0 p0) {
        p0.getClass();
        ls4.D(e, $bottomContentBarrier, 0, 6);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView$2$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentViewKt$TimelineComponentView$2$2$1 extends Lambda {
    final zt5 $biggestIconWidth$delegate;
    final ns0 $currentPreviousItem;
    final js0 $descriptionRef;
    final TimelineComponentState $timelineState;
    final js0 $titleRef;

    public TimelineComponentViewKt$TimelineComponentView$2$2$1(TimelineComponentState p0, ns0 p1, js0 p2, js0 p3, zt5 p4) {
        $timelineState = p0;
        $currentPreviousItem = p1;
        $titleRef = p2;
        $descriptionRef = p3;
        $biggestIconWidth$delegate = p4;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        TimelineComponentViewKt$TimelineComponentView$2$2$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(is0 p0) {
        p0.getClass();
        $timelineState.getIconAlignment();
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_36;
        if (if-eq(Enum.ordinal(..), 2)) goto L_20;
      L_20:
        ls4.D(e, d, 0, 6);
        ls4.D(g, f, 0, 6);
        xv6.y(d, c, 0, 6);
      L_36:
        if (if-nez($currentPreviousItem)) goto L_3c;
      L_3c:
        ls4.D(g, d, 0, 6);
        xv6.y(d, c, 0, 6);
      L_44:
        TimelineComponentViewKt.access$TimelineComponentView$lambda$13$lambda$1($biggestIconWidth$delegate);
        if (if-eqz(TimelineComponentViewKt.access$TimelineComponentView$lambda$13$lambda$1(..))) goto L_59;
        bf1.b(d);
        new ad1(bf1.b(..), 0);
      L_59:
        new ad1(0, "wrap");
      L_60:
        h.setValue(p0, is0.j, new ad1(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView$2$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentViewKt$TimelineComponentView$2$4$1 extends Lambda {
    final ns0 $currentPreviousItem;
    final js0 $iconRef;
    final TimelineComponentState $timelineState;

    public TimelineComponentViewKt$TimelineComponentView$2$4$1(TimelineComponentState p0, js0 p1, ns0 p2) {
        $timelineState = p0;
        $iconRef = p1;
        $currentPreviousItem = p2;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        TimelineComponentViewKt$TimelineComponentView$2$4$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(is0 p0) {
        p0.getClass();
        $timelineState.getIconAlignment();
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_28;
        if (if-eq(Enum.ordinal(..), 2)) goto L_1d;
      L_1d:
        if (if-nez($currentPreviousItem)) goto L_23;
      L_23:
        ls4.D(e, d, 0, 6);
      L_28:
        e.C(d, 0);
        g.C(f, 0);
        new aa0(0.5f);
        b.y("vBias", new aa0(..));
      L_44:
        $timelineState.getColumnGutter();
        is0.a(p0, e, e, TimelineComponentState.getColumnGutter(..), 56);
        new ad1(0, "preferWrap");
        h.setValue(p0, 0, new ad1(..));
        new ad1(0, "preferWrap");
        i.setValue(p0, "preferWrap", new ad1(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView$2$5$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentViewKt$TimelineComponentView$2$5$1$1 extends Lambda {
    final TimelineComponentState $timelineState;
    final js0 $titleRef;

    public TimelineComponentViewKt$TimelineComponentView$2$5$1$1(js0 p0, TimelineComponentState p1) {
        $titleRef = p0;
        $timelineState = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        TimelineComponentViewKt$TimelineComponentView$2$5$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(is0 p0) {
        p0.getClass();
        $timelineState.getTextSpacing();
        ls4.D(e, f, TimelineComponentState.getTextSpacing(..), 4);
        is0.a(p0, c, e, 0, 60);
        new ad1(0, "preferWrap");
        h.setValue(p0, 0, new ad1(..));
        new ad1(0, "preferWrap");
        i.setValue(p0, 1, new ad1(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView$2$6$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentViewKt$TimelineComponentView$2$6$1$1 extends Lambda {
    final js0 $currentIconRef;
    final boolean $isLastItem;
    final TimelineComponentState$ItemState $item;
    final js0 $nextIconRef;
    final float $nextItemIconHalfSize;
    final Pair $offsets;

    public TimelineComponentViewKt$TimelineComponentView$2$6$1$1(Pair p0, TimelineComponentState$ItemState p1, js0 p2, boolean p3, js0 p4, float p5) {
        $offsets = p0;
        $item = p1;
        $currentIconRef = p2;
        $isLastItem = p3;
        $nextIconRef = p4;
        $nextItemIconHalfSize = p5;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        TimelineComponentViewKt$TimelineComponentView$2$6$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(is0 p0) {
        p0.getClass();
        xv6.y(d, c, d, 4);
        $item.getConnector();
        if (if-eqz(TimelineComponentState$ItemState.getConnector(..))) goto L_24;
        TimelineComponentStyle$ConnectorStyle.getWidth();
      L_24:
      L_25:
        bf1.b(0);
        new ad1(bf1.b(..), 0);
        h.setValue(p0, 0, new ad1(..));
        ls4.D(e, d, 0, 6);
        if (if-eqz($isLastItem)) goto L_57;
        ls4.D(g, f, d, 4);
      L_57:
        $nextIconRef.getClass();
        ls4.D(g, f, $nextItemIconHalfSize, 4);
      L_6c:
        new ad1(0, "spread");
        i.setValue(p0, 1, new ad1(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView$2$biggestIconWidth$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentViewKt$TimelineComponentView$2$biggestIconWidth$2$1 extends Lambda {
    final TimelineComponentState $timelineState;

    public TimelineComponentViewKt$TimelineComponentView$2$biggestIconWidth$2$1(TimelineComponentState p0) {
        $timelineState = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        TimelineComponentViewKt$TimelineComponentView$2$biggestIconWidth$2$1.invoke-lTKBWiU();
        return TimelineComponentViewKt$TimelineComponentView$2$biggestIconWidth$2$1.invoke-lTKBWiU(..);
    }

    public final bf1 invoke-lTKBWiU() {
        $timelineState.getItems();
        TimelineComponentState.getItems(..).iterator();
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_12;
        return 0;
      L_12:
        0.next();
        Iterator.next(..).getIcon();
        IconComponentStyle.getSize();
        IconComponentStyle.getSize(..).getWidth();
        SizeConstraintExtensionsKt.dpOrNull(Size.getWidth(..));
        if (if-eqz(SizeConstraintExtensionsKt.dpOrNull(..))) goto L_2e;
      L_2e:
      L_2f:
        bf1.b(0);
      L_33:
        0.hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_61;
        0.next();
        Iterator.next(..).getIcon();
        IconComponentStyle.getSize();
        IconComponentStyle.getSize(..).getWidth();
        SizeConstraintExtensionsKt.dpOrNull(Size.getWidth(..));
        if (if-eqz(SizeConstraintExtensionsKt.dpOrNull(..))) goto L_54;
      L_54:
      L_55:
        bf1.b(0);
        bf1.b(..).compareTo(bf1.b(..));
        if (if-gez(bf1.compareTo(..))) goto L_33;
      L_61:
        return bf1.b(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentViewKt$TimelineComponentView$3 extends Lambda {
    final int $$changed;
    final int $$default;
    final av3 $modifier;
    final PaywallState$Loaded$Components $state;
    final TimelineComponentStyle $style;

    public TimelineComponentViewKt$TimelineComponentView$3(TimelineComponentStyle p0, PaywallState$Loaded$Components p1, av3 p2, int p3, int p4) {
        $style = p0;
        $state = p1;
        $modifier = p2;
        $$changed = p3;
        $$default = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TimelineComponentViewKt$TimelineComponentView$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TimelineComponentViewKt.TimelineComponentView($style, $state, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView_Align_TitleAndDescription_Preview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentViewKt$TimelineComponentView_Align_TitleAndDescription_Preview$1 extends Lambda {
    final int $$changed;

    public TimelineComponentViewKt$TimelineComponentView_Align_TitleAndDescription_Preview$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TimelineComponentViewKt$TimelineComponentView_Align_TitleAndDescription_Preview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TimelineComponentViewKt.access$TimelineComponentView_Align_TitleAndDescription_Preview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView_Align_Title_Preview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentViewKt$TimelineComponentView_Align_Title_Preview$1 extends Lambda {
    final int $$changed;

    public TimelineComponentViewKt$TimelineComponentView_Align_Title_Preview$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TimelineComponentViewKt$TimelineComponentView_Align_Title_Preview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TimelineComponentViewKt.access$TimelineComponentView_Align_Title_Preview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView_Connector_Margin_Preview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentViewKt$TimelineComponentView_Connector_Margin_Preview$1 extends Lambda {
    final int $$changed;

    public TimelineComponentViewKt$TimelineComponentView_Connector_Margin_Preview$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TimelineComponentViewKt$TimelineComponentView_Connector_Margin_Preview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TimelineComponentViewKt.access$TimelineComponentView_Connector_Margin_Preview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView_Size_Preview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentViewKt$TimelineComponentView_Size_Preview$1 extends Lambda {
    final Size $size;

    public TimelineComponentViewKt$TimelineComponentView_Size_Preview$1(Size p0) {
        $size = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TimelineComponentViewKt$TimelineComponentView_Size_Preview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
        return;
      L_15:
        nx3.q(xu3.d, wk0.f, v13, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_4b;
        p0.k(d.b);
      L_4b:
        p0.r0();
      L_4e:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_6c;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_6f;
      L_6c:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_6f:
        ha4.z(p0, b.d(..), d.d);
        TimelineComponentViewKt.access$previewStyle(0, 0, 0, 0, 0, $size, 0, 0, 0, p0, 0, 479);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        TimelineComponentViewKt.TimelineComponentView(TimelineComponentViewKt.access$previewStyle(..), PreviewHelpersKt.previewEmptyState(..), 0, p0, 0, 4);
        new StringBuilder("timeline = w:");
        $size.getWidth();
        Size.getWidth(..).getClass();
        Object.getClass(..).getSimpleName();
        new StringBuilder(..).append(Class.getSimpleName(..));
        new StringBuilder(..).append(" x h:");
        $size.getHeight();
        Size.getHeight(..).getClass();
        Object.getClass(..).getSimpleName();
        new StringBuilder(..).append(Class.getSimpleName(..));
        new StringBuilder(..).toString();
        b50.a.a(xu3.d, g26.L);
        f95.a();
        tf4.I(b50.a(..), 16.0f, f95.a(..), 0L, v27, 0L, v29, 28);
        f95.a();
        nx3.q(tf4.I(..), wk0.f, v13, f95.a(..));
        f95.a();
        t40.j(nx3.q(..), 2.0f, wk0.b, 0, f95.a(..));
        qa7.Q(t40.j(..), 16.0f);
        h76.b(StringBuilder.toString(..), qa7.Q(..), 0L, wk0.b, 0L, f95.a(..), 0, 0L, 0, 0, 0L, 479, 0, 0, 0, 0);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView_Size_Preview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentViewKt$TimelineComponentView_Size_Preview$2 extends Lambda {
    final int $$changed;
    final Size $size;

    public TimelineComponentViewKt$TimelineComponentView_Size_Preview$2(Size p0, int p1) {
        $size = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TimelineComponentViewKt$TimelineComponentView_Size_Preview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TimelineComponentViewKt.access$TimelineComponentView_Size_Preview($size, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView_TextSize_Preview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentViewKt$TimelineComponentView_TextSize_Preview$1 extends Lambda {
    final SizeConstraint $textWidth;

    public TimelineComponentViewKt$TimelineComponentView_TextSize_Preview$1(SizeConstraint p0) {
        $textWidth = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TimelineComponentViewKt$TimelineComponentView_TextSize_Preview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
        return;
      L_15:
        nx3.q(xu3.d, wk0.f, v13, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_4b;
        p0.k(d.b);
      L_4b:
        p0.r0();
      L_4e:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_6c;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_6f;
      L_6c:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_6f:
        ha4.z(p0, b.d(..), d.d);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        new SizeConstraint$Fixed(39, 0);
        new SizeConstraint$Fixed(39, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        new gd4(8.0f, 8.0f, 8.0f, 8.0f);
        TimelineComponentViewKt.access$previewIcon-6xbWgXg(0L, new SizeConstraint$Fixed(..), 0L, 0, new Size(..), new gd4(..), p0, 3456, 3);
        new SizeConstraint$Fit(0, 1, 0);
        new Size($textWidth, new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("Today", 0, 0, FontWeight.MEDIUM, 0, HorizontalAlignment.LEADING, HorizontalAlignment.LEADING, 0, 0, new Size(..), 0, 0, 0, 0, 0, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size($textWidth, new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("Description of what you get today if you subscribe with multiple lines to check wrapping", 0, 0, 0, 0, HorizontalAlignment.LEADING, HorizontalAlignment.LEADING, 0, 0, new Size(..), 0, 0, 0, 0, 0, 0);
        TimelineComponentViewKt.access$previewItem(PreviewHelpersKt.previewTextComponentStyle$default(..), PreviewHelpersKt.previewTextComponentStyle$default(..), TimelineComponentViewKt.access$previewIcon-6xbWgXg(..), 0, p0, 0, 8);
        new SizeConstraint$Fixed(39, 0);
        new SizeConstraint$Fixed(39, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        new gd4(8.0f, 8.0f, 8.0f, 8.0f);
        TimelineComponentViewKt.access$previewIcon-6xbWgXg(0L, 8.0f, 0L, 39, new Size(..), new gd4(..), p0, 3456, 3);
        new SizeConstraint$Fit(0, 1, 0);
        new Size($textWidth, new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("Day X", 0, 0, FontWeight.MEDIUM, 0, HorizontalAlignment.LEADING, HorizontalAlignment.LEADING, 0, 0, new Size(..), 0, 0, 0, 0, 0, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size($textWidth, new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("We'll remind you that your trial is ending soon", 0, 0, 0, 0, HorizontalAlignment.LEADING, HorizontalAlignment.LEADING, 0, 0, new Size(..), 0, 0, 0, 0, 0, 0);
        TimelineComponentViewKt.access$previewItem(PreviewHelpersKt.previewTextComponentStyle$default(..), PreviewHelpersKt.previewTextComponentStyle$default(..), TimelineComponentViewKt.access$previewIcon-6xbWgXg(..), 0, p0, 0, 8);
        new SizeConstraint$Fixed(39, 0);
        new SizeConstraint$Fixed(39, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        new gd4(8.0f, 8.0f, 8.0f, 8.0f);
        TimelineComponentViewKt.access$previewIcon-6xbWgXg(0L, 8.0f, 0L, 39, new Size(..), new gd4(..), p0, 3456, 3);
        new SizeConstraint$Fit(0, 1, 0);
        new Size($textWidth, new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("Day Y", 0, 0, FontWeight.MEDIUM, 0, HorizontalAlignment.LEADING, HorizontalAlignment.LEADING, 0, 0, new Size(..), 0, 0, 0, 0, 0, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size($textWidth, new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("You'll be charged. You can cancel anytime before.", 0, 0, 0, 0, HorizontalAlignment.LEADING, HorizontalAlignment.LEADING, 0, 0, new Size(..), 0, 0, 0, 0, 0, 0);
        TimelineComponentViewKt.access$previewItem(PreviewHelpersKt.previewTextComponentStyle$default(..), PreviewHelpersKt.previewTextComponentStyle$default(..), TimelineComponentViewKt.access$previewIcon-6xbWgXg(..), 0, p0, 3072, 0);
        b.j(v0);
        TimelineComponentViewKt.access$previewStyle(0, 0, 0, 0, 0, new Size(..), 0, 0, b.j(..), p0, 0x30000, 223);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        TimelineComponentViewKt.TimelineComponentView(TimelineComponentViewKt.access$previewStyle(..), PreviewHelpersKt.previewEmptyState(..), 0, p0, 0, 4);
        new StringBuilder("text = w:");
        $textWidth.getClass();
        Object.getClass(..).getSimpleName();
        new StringBuilder(..).append(Class.getSimpleName(..));
        new StringBuilder(..).append(" x h:Fit");
        new StringBuilder(..).toString();
        b50.a.a(xu3.d, g26.L);
        f95.a();
        tf4.I(b50.a(..), 16.0f, f95.a(..), 0L, 0, 0L, p0, 28);
        f95.a();
        nx3.q(tf4.I(..), wk0.f, v13, f95.a(..));
        f95.a();
        t40.j(nx3.q(..), 2.0f, wk0.b, b50.a(..), f95.a(..));
        qa7.Q(t40.j(..), 16.0f);
        h76.b(StringBuilder.toString(..), qa7.Q(..), 0L, b50.a(..), 0L, 2.0f, 0, 0L, 0L, 0, 0L, 223, 0, 0, 0, 0);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.timeline.TimelineComponentViewKt$TimelineComponentView_TextSize_Preview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.timeline;

final class TimelineComponentViewKt$TimelineComponentView_TextSize_Preview$2 extends Lambda {
    final int $$changed;
    final SizeConstraint $textWidth;

    public TimelineComponentViewKt$TimelineComponentView_TextSize_Preview$2(SizeConstraint p0, int p1) {
        $textWidth = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TimelineComponentViewKt$TimelineComponentView_TextSize_Preview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TimelineComponentViewKt.access$TimelineComponentView_TextSize_Preview($textWidth, p0, ec4.S(..));
        return;
    }

}

