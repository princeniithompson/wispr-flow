// Package bundle: com.revenuecat.purchases.ui.revenuecatui.components.countdown (16 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.countdown.CountdownComponentStateKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.countdown;

public final class CountdownComponentStateKt {
    private static final int MILLIS_IN_SECOND = 1000;
    private static final int SECONDS_IN_DAY = 86400;
    private static final int SECONDS_IN_HOUR = 3600;
    private static final int SECONDS_IN_MINUTE = 60;

    public static final void access$rememberCountdownState$lambda$3(uy3 p0, CountdownTime p1) {
        CountdownComponentStateKt.rememberCountdownState$lambda$3(p0, p1);
        return;
    }

    public static final boolean access$rememberCountdownState$lambda$5(uy3 p0) {
        CountdownComponentStateKt.rememberCountdownState$lambda$5(p0);
        return CountdownComponentStateKt.rememberCountdownState$lambda$5(..);
    }

    public static final void access$rememberCountdownState$lambda$6(uy3 p0, boolean p1) {
        CountdownComponentStateKt.rememberCountdownState$lambda$6(p0, p1);
        return;
    }

    public static final CountdownState rememberCountdownState(Date p0, yo0 p1, int p2) {
        p0.getClass();
        p1.e0(280932820);
        p1.e0(-392681169);
        p1.f(p0);
        p1.Q();
        if (if-nez(gp0.f(..))) goto L_1f;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_34;
      L_1f:
        p0.getTime();
        new Date();
        new Date(..).getTime();
        Long.valueOf(Date.getTime(..), v3);
        p1.o0(Long.valueOf(..));
      L_34:
        Long.valueOf(..).longValue();
        p1.q(0);
        p1.e0(-392678500);
        p1.f(p0);
        p1.Q();
        if (if-nez(gp0.f(..))) goto L_50;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_6a;
      L_50:
        if (if-gtz(gp0.f(..))) goto L_5d;
        CountdownTime.Companion.getZERO();
      L_5d:
        CountdownTime.Companion.fromInterval(Number.longValue(..), v3);
      L_63:
        h.g(CountdownTime$Companion.fromInterval(..));
        p1.o0(h.g(..));
      L_6a:
        sx2.g(-392672454, p1, 0);
        if (if-ne(sx2.g(..), xo0.a)) goto L_7f;
        h.g(Boolean.TRUE);
        p1.o0(h.g(..));
      L_7f:
        p1.q(0);
        p1.j(oh3.a);
        p1.e0(-392667923);
        p1.h(gp0.j(..));
        p1.h(p0);
        p1.f(h.g(..));
        p1.Q();
        if (if-nez(gp0.h(..))) goto L_ad;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_ab;
      L_ab:
      L_ad:
        new CountdownComponentStateKt$rememberCountdownState$1$1(p0, gp0.j(..), h.g(..), h.g(..), 0);
        p1.o0(new CountdownComponentStateKt$rememberCountdownState$1$1(..));
      L_b8:
        p1.q(0);
        tj1.d(p1, p0, new CountdownComponentStateKt$rememberCountdownState$1$1(..));
        CountdownComponentStateKt.rememberCountdownState$lambda$2(h.g(..));
        CountdownComponentStateKt.rememberCountdownState$lambda$2(h.g(..));
        CountdownTime.Companion.getZERO();
        Intrinsics.c(CountdownComponentStateKt.rememberCountdownState$lambda$2(..), CountdownTime$Companion.getZERO(..));
        new CountdownState(CountdownComponentStateKt.rememberCountdownState$lambda$2(..), Intrinsics.c(..));
        p1.q(0);
        return new CountdownState(..);
    }

    private static final CountdownTime rememberCountdownState$lambda$2(uy3 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final void rememberCountdownState$lambda$3(uy3 p0, CountdownTime p1) {
        p0.setValue(p1);
        return;
    }

    private static final boolean rememberCountdownState$lambda$5(uy3 p0) {
        p0.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    private static final void rememberCountdownState$lambda$6(uy3 p0, boolean p1) {
        Boolean.valueOf(p1);
        p0.setValue(Boolean.valueOf(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.countdown.CountdownComponentViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.countdown;

public final class CountdownComponentViewKt {
    public static final void CountdownComponentView(CountdownComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, av3 p3, PaywallComponentInteractionTracker p4, yo0 p5, int p6, int p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p5.g0(1429805186);
        if (if-eqz(1429805186)) goto L_21;
      L_21:
        if (if-nez(p0)) goto L_32;
        p5.f(p0);
        if (if-eqz(gp0.f(..))) goto L_2f;
      L_2f:
      L_30:
      L_32:
      L_35:
        if (if-eqz(v4)) goto L_3e;
      L_3e:
        if (if-nez(v4)) goto L_50;
        p5.f(p1);
        if (if-eqz(gp0.f(..))) goto L_4d;
      L_4d:
      L_4f:
      L_50:
        if (if-eqz(16)) goto L_59;
      L_59:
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
        p5.f(p3);
        if (if-eqz(gp0.f(..))) goto L_83;
      L_83:
      L_85:
      L_86:
        if (if-eqz(1024)) goto L_8d;
      L_8d:
        if (if-nez(v10)) goto L_a8;
        if (if-nez(32768)) goto L_9c;
        p5.f(p4);
      L_9c:
        p5.h(p4);
      L_a0:
        if (if-eqz(gp0.h(..))) goto L_a5;
      L_a5:
      L_a7:
      L_a8:
        if (if-ne(8192, 9362)) goto L_bd;
        p5.F();
        if (if-nez(gp0.F(..))) goto L_b5;
      L_b5:
        p5.Y();
      L_bd:
        if (if-eqz(p3)) goto L_c3;
      L_c3:
      L_c4:
        if (if-eqz(1024)) goto L_cc;
        new p70(3);
      L_cc:
        p0.getDate();
        CountdownComponentStateKt.rememberCountdownState(CountdownComponentStyle.getDate(..), p5, 0);
        CountdownState.getHasEnded();
        if (if-eqz(CountdownState.getHasEnded(..))) goto L_e8;
        p0.getEndStackComponentStyle();
        if (if-eqz(CountdownComponentStyle.getEndStackComponentStyle(..))) goto L_e8;
        p0.getEndStackComponentStyle();
      L_e6:
      L_e8:
        p0.getCountdownStackComponentStyle();
      L_ed:
        StackComponentViewKt.StackComponentView(CountdownComponentStyle.getEndStackComponentStyle(..), p1, p2, p4, 0, 0, 0, 0, new p70(..), p5, v17, 240);
      L_103:
        p5.u();
        if (if-eqz(gp0.u(..))) goto L_117;
        new CountdownComponentViewKt$CountdownComponentView$2(p0, p1, p2, p4, new p70(..), p6, p7);
        d = new CountdownComponentViewKt$CountdownComponentView$2(..);
      L_117:
        return;
    }

    private static final void CountdownComponentView$lambda$0(PaywallComponentInteractionData p0) {
        p0.getClass();
        return;
    }

    private static final void CountdownComponentView_Preview_Running(yo0 p0, int p1) {
        p0.g0(964712165);
        if (if-nez(p1)) goto L_19;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_19:
        System.currentTimeMillis();
        new Date(System.currentTimeMillis(..), v2);
        ColorStyle$Solid.constructor-impl(wk0.b, v2);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v2);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        PreviewHelpersKt.previewTextComponentStyle$default("{{ count_days_without_zero }}d {{ count_hours_without_zero }}h {{ count_minutes_without_zero }}m {{ count_seconds_without_zero }}s", new ColorStyles(..), 24, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new Date(..), 0, 0);
        a.c(PreviewHelpersKt.previewTextComponentStyle$default(..));
        PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(a.c(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new Date(..), 0, 24574);
        new CountdownComponentStyle(new Date(..), CountdownComponent$CountFrom.DAYS, PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(..), 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new CountdownComponentViewKt$CountdownComponentView_Preview_Running$1(0);
        CountdownComponentViewKt.CountdownComponentView(new CountdownComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), new CountdownComponentViewKt$CountdownComponentView_Preview_Running$1(..), 0, 0, p0, 384, 24);
      L_8a:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_97;
        new CountdownComponentViewKt$CountdownComponentView_Preview_Running$2(p1);
        d = new CountdownComponentViewKt$CountdownComponentView_Preview_Running$2(..);
      L_97:
        return;
    }

    private static final void CountdownComponentView_Preview_TimesUp(yo0 p0, int p1) {
        p0.g0(-1982632477);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        System.currentTimeMillis();
        new Date(System.currentTimeMillis(..), v2);
        ColorStyle$Solid.constructor-impl(wk0.b, v2);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v4);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        PreviewHelpersKt.previewTextComponentStyle$default("{{ count_days_without_zero }}d {{ count_hours_without_zero }}h {{ count_minutes_without_zero }}m {{ count_seconds_without_zero }}s", new ColorStyles(..), 24, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new Date(..), 0, 0);
        ColorStyle$Solid.constructor-impl(wk0.b, v2);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v2);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        PreviewHelpersKt.previewTextComponentStyle$default("Offer expired!", new ColorStyles(..), 24, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        a.c(PreviewHelpersKt.previewTextComponentStyle$default(..));
        PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(a.c(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new Date(..), 0, 24574);
        a.c(PreviewHelpersKt.previewTextComponentStyle$default(..));
        PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(a.c(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32766);
        new CountdownComponentStyle(new Date(..), CountdownComponent$CountFrom.DAYS, PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(..), PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(..), 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$1(0);
        CountdownComponentViewKt.CountdownComponentView(new CountdownComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), new CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$1(..), 0, 0, p0, 384, 24);
      L_d3:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_e0;
        new CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$2(p1);
        d = new CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$2(..);
      L_e0:
        return;
    }

    public static void a(PaywallComponentInteractionData p0) {
        CountdownComponentViewKt.CountdownComponentView$lambda$0(p0);
        return;
    }

    public static final void access$CountdownComponentView_Preview_Running(yo0 p0, int p1) {
        CountdownComponentViewKt.CountdownComponentView_Preview_Running(p0, p1);
        return;
    }

    public static final void access$CountdownComponentView_Preview_TimesUp(yo0 p0, int p1) {
        CountdownComponentViewKt.CountdownComponentView_Preview_TimesUp(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.countdown.CountdownState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.countdown;

public final class CountdownState {
    public static final int $stable;
    private final CountdownTime countdownTime;
    private final boolean hasEnded;

    public CountdownState(CountdownTime p0, boolean p1) {
        p0.getClass();
        new Object();
        countdownTime = p0;
        hasEnded = p1;
        return;
    }

    public static CountdownState copy$default(CountdownState p0, CountdownTime p1, boolean p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(countdownTime, hasEnded);
        return CountdownState.copy(..);
    }

    public final CountdownTime component1() {
        return countdownTime;
    }

    public final boolean component2() {
        return hasEnded;
    }

    public final CountdownState copy(CountdownTime p0, boolean p1) {
        p0.getClass();
        new CountdownState(p0, p1);
        return new CountdownState(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(countdownTime, countdownTime);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(hasEnded, hasEnded)) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final CountdownTime getCountdownTime() {
        return countdownTime;
    }

    public final boolean getHasEnded() {
        return hasEnded;
    }

    public int hashCode() {
        countdownTime.hashCode();
        Boolean.hashCode(hasEnded);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CountdownState(countdownTime=");
        new StringBuilder(..).append(countdownTime);
        new StringBuilder(..).append(", hasEnded=");
        sx2.s(new StringBuilder(..), hasEnded, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.countdown.CountdownTime
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.countdown;

public final class CountdownTime {
    public static final int $stable;
    public static final CountdownTime$Companion Companion;
    private static final CountdownTime ZERO;
    private final int days;
    private final int hours;
    private final int minutes;
    private final int seconds;

    static <clinit>() {
        new CountdownTime$Companion(0);
        Companion = new CountdownTime$Companion(..);
        new CountdownTime(0, 0, 0, 0);
        ZERO = new CountdownTime(..);
        return;
    }

    public CountdownTime(int p0, int p1, int p2, int p3) {
        new Object();
        days = p0;
        hours = p1;
        minutes = p2;
        seconds = p3;
        return;
    }

    public static final CountdownTime access$getZERO$cp() {
        return CountdownTime.ZERO;
    }

    public static CountdownTime copy$default(CountdownTime p0, int p1, int p2, int p3, int p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(days, hours, minutes, seconds);
        return CountdownTime.copy(..);
    }

    public static void getTotalHours$annotations() {
        return;
    }

    public static void getTotalMinutes$annotations() {
        return;
    }

    public final int component1() {
        return days;
    }

    public final int component2() {
        return hours;
    }

    public final int component3() {
        return minutes;
    }

    public final int component4() {
        return seconds;
    }

    public final CountdownTime copy(int p0, int p1, int p2, int p3) {
        new CountdownTime(p0, p1, p2, p3);
        return new CountdownTime(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(days, days)) goto L_13;
        return 0;
      L_13:
        if (if-eq(hours, hours)) goto L_1a;
        return 0;
      L_1a:
        if (if-eq(minutes, minutes)) goto L_21;
        return 0;
      L_21:
        if (if-eq(seconds, seconds)) goto L_28;
        return 0;
      L_28:
        return 1;
    }

    public final int getDays() {
        return days;
    }

    public final int getHours() {
        return hours;
    }

    public final int getMinutes() {
        return minutes;
    }

    public final int getSeconds() {
        return seconds;
    }

    public final int getTotalHours() {
        return days;
    }

    public final int getTotalMinutes() {
        return hours;
    }

    public int hashCode() {
        Integer.hashCode(days);
        sx2.a(hours, Integer.hashCode(..), 31);
        sx2.a(minutes, sx2.a(..), 31);
        Integer.hashCode(seconds);
        return Integer.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CountdownTime(days=");
        new StringBuilder(..).append(days);
        new StringBuilder(..).append(", hours=");
        new StringBuilder(..).append(hours);
        new StringBuilder(..).append(", minutes=");
        new StringBuilder(..).append(minutes);
        new StringBuilder(..).append(", seconds=");
        db0.l(new StringBuilder(..), seconds, 41);
        return db0.l(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.countdown.CountdownComponentStateKt$rememberCountdownState$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.countdown;

final class CountdownComponentStateKt$rememberCountdownState$1$1 extends SuspendLambda {
    final uy3 $countdownTime$delegate;
    final uy3 $isCountingEnabled$delegate;
    final ec3 $lifecycleOwner;
    final Date $targetDate;
    private Object L$0;
    int label;

    public CountdownComponentStateKt$rememberCountdownState$1$1(Date p0, ec3 p1, uy3 p2, uy3 p3, nv0 p4) {
        $targetDate = p0;
        $lifecycleOwner = p1;
        $isCountingEnabled$delegate = p2;
        $countdownTime$delegate = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CountdownComponentStateKt$rememberCountdownState$1$1($targetDate, $lifecycleOwner, $isCountingEnabled$delegate, $countdownTime$delegate, p1);
        L$0 = p0;
        return new CountdownComponentStateKt$rememberCountdownState$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        CountdownComponentStateKt$rememberCountdownState$1$1.invoke(p0, p1);
        return CountdownComponentStateKt$rememberCountdownState$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        CountdownComponentStateKt$rememberCountdownState$1$1.create(p0, p1);
        CountdownComponentStateKt$rememberCountdownState$1$1.invokeSuspend(Unit.a);
        return CountdownComponentStateKt$rememberCountdownState$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_18;
        if (if-ne(label, 1)) goto L_12;
        b.b(p0);
      L_12:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_18:
        b.b(p0);
        new CountdownComponentStateKt$rememberCountdownState$1$1$1($lifecycleOwner, $isCountingEnabled$delegate, 0);
        BuildersKt.d(L$0, 0, 0, new CountdownComponentStateKt$rememberCountdownState$1$1$1(..), 3);
      L_2d:
        L$0.getCoroutineContext();
        JobKt.g(CoroutineScope.getCoroutineContext(..));
        if (if-eqz(JobKt.g(..))) goto L_7d;
        CountdownComponentStateKt.access$rememberCountdownState$lambda$5($isCountingEnabled$delegate);
        if (if-eqz(CountdownComponentStateKt.access$rememberCountdownState$lambda$5(..))) goto L_6a;
        new Date();
        new Date(..).getTime();
        $targetDate.getTime();
        if (if-gtz($targetDate)) goto L_61;
        CountdownTime.Companion.getZERO();
        CountdownComponentStateKt.access$rememberCountdownState$lambda$3($countdownTime$delegate, CountdownTime$Companion.getZERO(..));
      L_61:
        CountdownTime.Companion.fromInterval(Date.getTime(..), v7);
        CountdownComponentStateKt.access$rememberCountdownState$lambda$3($countdownTime$delegate, CountdownTime$Companion.fromInterval(..));
      L_6a:
        dd0.k0(1, DurationUnit.v);
        L$0 = L$0;
        label = 1;
        DelayKt.c(dd0.k0(..), $isCountingEnabled$delegate, CountdownTime$Companion.getZERO(..));
        if (if-ne(DelayKt.c(..), CoroutineSingletons.d)) goto L_2d;
        return CoroutineSingletons.d;
      L_7d:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.countdown.CountdownComponentStateKt$rememberCountdownState$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.countdown;

final class CountdownComponentStateKt$rememberCountdownState$1$1$1 extends SuspendLambda {
    final uy3 $isCountingEnabled$delegate;
    final ec3 $lifecycleOwner;
    int label;

    public CountdownComponentStateKt$rememberCountdownState$1$1$1(ec3 p0, uy3 p1, nv0 p2) {
        $lifecycleOwner = p0;
        $isCountingEnabled$delegate = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CountdownComponentStateKt$rememberCountdownState$1$1$1($lifecycleOwner, $isCountingEnabled$delegate, p1);
        return new CountdownComponentStateKt$rememberCountdownState$1$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        CountdownComponentStateKt$rememberCountdownState$1$1$1.invoke(p0, p1);
        return CountdownComponentStateKt$rememberCountdownState$1$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        CountdownComponentStateKt$rememberCountdownState$1$1$1.create(p0, p1);
        CountdownComponentStateKt$rememberCountdownState$1$1$1.invokeSuspend(Unit.a);
        return CountdownComponentStateKt$rememberCountdownState$1$1$1.invokeSuspend(..);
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
        $lifecycleOwner.getLifecycle();
        ec3.getLifecycle(..).getCurrentStateFlow();
        new CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1(Lifecycle.getCurrentStateFlow(..));
        FlowKt.k(new CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1(..));
        new CountdownComponentStateKt$rememberCountdownState$1$1$1$2($isCountingEnabled$delegate);
        label = 1;
        FlowKt.k(..).collect(new CountdownComponentStateKt$rememberCountdownState$1$1$1$2(..), 0);
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_3a;
        return CoroutineSingletons.d;
      L_3a:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.countdown.CountdownComponentStateKt$rememberCountdownState$1$1$1$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.countdown;

final class CountdownComponentStateKt$rememberCountdownState$1$1$1$2 {
    final uy3 $isCountingEnabled$delegate;

    public CountdownComponentStateKt$rememberCountdownState$1$1$1$2(uy3 p0) {
        $isCountingEnabled$delegate = p0;
        new Object();
        return;
    }

    public Object emit(Object p0, nv0 p1) {
        p0.booleanValue();
        CountdownComponentStateKt$rememberCountdownState$1$1$1$2.emit(Boolean.booleanValue(..), p1);
        return CountdownComponentStateKt$rememberCountdownState$1$1$1$2.emit(..);
    }

    public final Object emit(boolean p0, nv0 p1) {
        CountdownComponentStateKt.access$rememberCountdownState$lambda$6($isCountingEnabled$delegate, p0);
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.countdown.CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.countdown;

public final class CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1 {
    final Flow $this_unsafeTransform$inlined;

    public CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1(Flow p0) {
        $this_unsafeTransform$inlined = p0;
        new Object();
        return;
    }

    public Object collect(FlowCollector p0, nv0 p1) {
        new CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1$2(p0);
        $this_unsafeTransform$inlined.collect(new CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1$2(..), p1);
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_10;
        return Flow.collect(..);
      L_10:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.countdown.CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.countdown;

public final class CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1$2 {
    final FlowCollector $this_unsafeFlow;

    public CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1$2(FlowCollector p0) {
        $this_unsafeFlow = p0;
        new Object();
        return;
    }

    public final Object emit(Object p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1$2$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_2e;
        if (if-ne(label, 1)) goto L_27;
        b.b(result);
      L_27:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_2e:
        b.b(result);
        p0.b(Lifecycle$State.v);
        Boolean.valueOf(Lifecycle$State.b(..));
        label = 1;
        $this_unsafeFlow.emit(Boolean.valueOf(..), new CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1$2$1(..));
        if (if-ne(FlowCollector.emit(..), CoroutineSingletons.d)) goto L_48;
        return CoroutineSingletons.d;
      L_48:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.countdown.CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.countdown;

public final class CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1$2$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1$2 this$0;

    public CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1$2$1(CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1$2 p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.emit(0, this);
        return CountdownComponentStateKt$rememberCountdownState$1$1$1$invokeSuspend$$inlined$map$1$2.emit(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.countdown.CountdownComponentViewKt$CountdownComponentView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.countdown;

final class CountdownComponentViewKt$CountdownComponentView$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final av3 $modifier;
    final Function2 $onClick;
    final PaywallState$Loaded$Components $state;
    final CountdownComponentStyle $style;

    public CountdownComponentViewKt$CountdownComponentView$2(CountdownComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, av3 p3, PaywallComponentInteractionTracker p4, int p5, int p6) {
        $style = p0;
        $state = p1;
        $onClick = p2;
        $modifier = p3;
        $componentInteractionTracker = p4;
        $$changed = p5;
        $$default = p6;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CountdownComponentViewKt$CountdownComponentView$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CountdownComponentViewKt.CountdownComponentView($style, $state, $onClick, $modifier, $componentInteractionTracker, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.countdown.CountdownComponentViewKt$CountdownComponentView_Preview_Running$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.countdown;

final class CountdownComponentViewKt$CountdownComponentView_Preview_Running$1 extends SuspendLambda {
    int label;

    public CountdownComponentViewKt$CountdownComponentView_Preview_Running$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CountdownComponentViewKt$CountdownComponentView_Preview_Running$1(p1);
        return new CountdownComponentViewKt$CountdownComponentView_Preview_Running$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        CountdownComponentViewKt$CountdownComponentView_Preview_Running$1.create(p0, p1);
        CountdownComponentViewKt$CountdownComponentView_Preview_Running$1.invokeSuspend(Unit.a);
        return CountdownComponentViewKt$CountdownComponentView_Preview_Running$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        CountdownComponentViewKt$CountdownComponentView_Preview_Running$1.invoke(p0, p1);
        return CountdownComponentViewKt$CountdownComponentView_Preview_Running$1.invoke(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_c;
        b.b(p0);
        return Unit.a;
      L_c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.countdown.CountdownComponentViewKt$CountdownComponentView_Preview_Running$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.countdown;

final class CountdownComponentViewKt$CountdownComponentView_Preview_Running$2 extends Lambda {
    final int $$changed;

    public CountdownComponentViewKt$CountdownComponentView_Preview_Running$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CountdownComponentViewKt$CountdownComponentView_Preview_Running$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CountdownComponentViewKt.access$CountdownComponentView_Preview_Running(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.countdown.CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.countdown;

final class CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$1 extends SuspendLambda {
    int label;

    public CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$1(p1);
        return new CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$1.create(p0, p1);
        CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$1.invokeSuspend(Unit.a);
        return CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$1.invoke(p0, p1);
        return CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$1.invoke(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_c;
        b.b(p0);
        return Unit.a;
      L_c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.countdown.CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.countdown;

final class CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$2 extends Lambda {
    final int $$changed;

    public CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CountdownComponentViewKt$CountdownComponentView_Preview_TimesUp$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CountdownComponentViewKt.access$CountdownComponentView_Preview_TimesUp(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.countdown.CountdownTime$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.countdown;

public final class CountdownTime$Companion {
    private CountdownTime$Companion() {
        new Object();
        return;
    }

    public CountdownTime$Companion(DefaultConstructorMarker p0) {
        new CountdownTime$Companion();
        return;
    }

    public final CountdownTime fromInterval(long p0) {
        Math.max(0L, v1, p0, v7);
        new CountdownTime(v7, 86400L, v1, Math.max(..));
        return new CountdownTime(..);
    }

    public final CountdownTime getZERO() {
        CountdownTime.access$getZERO$cp();
        return CountdownTime.access$getZERO$cp(..);
    }

}

