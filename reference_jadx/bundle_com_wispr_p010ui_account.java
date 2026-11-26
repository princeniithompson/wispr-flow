
// ===== FILE: com/wispr/p010ui/account/AccountScreenKt$AccountScreen$2$1.java =====
package com.wispr.p010ui.account;

import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;
import p000.C3784v6;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.account.AccountScreenKt$AccountScreen$2$1", m19201f = "AccountScreen.kt", m19202l = {131}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AccountScreenKt$AccountScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13847d;

    /* renamed from: e */
    public final /* synthetic */ AccountViewModel f13848e;

    /* renamed from: i */
    public final /* synthetic */ Function0 f13849i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountScreenKt$AccountScreen$2$1(AccountViewModel accountViewModel, Function0 function0, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13848e = accountViewModel;
        this.f13849i = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AccountScreenKt$AccountScreen$2$1(this.f13848e, this.f13849i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((AccountScreenKt$AccountScreen$2$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13847d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<Unit> signOutEvent = this.f13848e.getSignOutEvent();
            C3784v6 c3784v6 = new C3784v6(0);
            c3784v6.f40137e = this.f13849i;
            VarHandle.storeStoreFence();
            this.f13847d = 1;
            if (signOutEvent.collect(c3784v6, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        l61.m15835b();
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/account/AccountScreenKt$AccountScreen$3$1.java =====
package com.wispr.p010ui.account;

import androidx.compose.material3.C0253g0;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.account.AccountScreenKt$AccountScreen$3$1", m19201f = "AccountScreen.kt", m19202l = {137}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AccountScreenKt$AccountScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public AccountViewModel f13850d;

    /* renamed from: e */
    public int f13851e;

    /* renamed from: i */
    public final /* synthetic */ zt5 f13852i;

    /* renamed from: v */
    public final /* synthetic */ C0253g0 f13853v;

    /* renamed from: w */
    public final /* synthetic */ AccountViewModel f13854w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountScreenKt$AccountScreen$3$1(zt5 zt5Var, C0253g0 c0253g0, AccountViewModel accountViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13852i = zt5Var;
        this.f13853v = c0253g0;
        this.f13854w = accountViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AccountScreenKt$AccountScreen$3$1(this.f13852i, this.f13853v, this.f13854w, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AccountScreenKt$AccountScreen$3$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String AccountScreen$lambda$1;
        AccountViewModel accountViewModel;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13851e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            AccountScreen$lambda$1 = AccountScreenKt.AccountScreen$lambda$1(this.f13852i);
            if (AccountScreen$lambda$1 != null) {
                AccountViewModel accountViewModel2 = this.f13854w;
                this.f13850d = accountViewModel2;
                this.f13851e = 1;
                if (C0253g0.m872b(this.f13853v, AccountScreen$lambda$1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                accountViewModel = accountViewModel2;
            }
            return Unit.f27308a;
        }
        if (i != 1) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        accountViewModel = this.f13850d;
        AbstractC3244b.m14748b(obj);
        accountViewModel.clearError();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/account/AccountScreenKt.java =====
package com.wispr.p010ui.account;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.material3.AbstractC0239a;
import androidx.compose.material3.AbstractC0242b;
import androidx.compose.material3.C0253g0;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.p001ui.semantics.AbstractC0443f;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.compose.AbstractC0498a;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.AccentButtonKt;
import com.wispr.design.components.ConfirmationDialogKt;
import com.wispr.design.components.PlanLabelSize;
import com.wispr.design.components.StatsRowKt;
import com.wispr.flowapp.navigation.AppNavViewModel;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.components.UserAvatarKt;
import com.wispr.p010ui.composable.AccountPlanLabelComposableKt;
import com.wispr.p010ui.composable.LegacyPlanPillKt;
import com.wispr.p010ui.composable.PlanHeaderVisibility;
import com.wispr.p010ui.composable.PlanLabelVisibility;
import com.wispr.p010ui.extension.CompactCount;
import com.wispr.p010ui.extension.ContextExtensionKt;
import com.wispr.p010ui.extension.CountScale;
import com.wispr.p010ui.extension.NumberFormatExtensionKt;
import com.wispr.p010ui.extension.WindowGuardsKt;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import com.wispr.p010ui.view.TopBarBackNavIconKt;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.Plan;
import com.wispr.payment.repository.PlanDisplayNameKt;
import com.wispr.payment.repository.PlanFamily;
import com.wispr.payment.repository.PlanState;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import p000.AbstractC3839wo;
import p000.C0007a6;
import p000.C0671c6;
import p000.C2303f4;
import p000.C2305f6;
import p000.C2392g4;
import p000.C2431h6;
import p000.C2468i6;
import p000.C3186j6;
import p000.C3224k6;
import p000.C3386l6;
import p000.C3421m4;
import p000.C3423m6;
import p000.C3461n6;
import p000.C3500o6;
import p000.C3546p6;
import p000.C3583q6;
import p000.C3620r6;
import p000.C3665s4;
import p000.C3667s6;
import p000.C3685so;
import p000.C3707t6;
import p000.C3745u6;
import p000.a36;
import p000.av3;
import p000.ay3;
import p000.b22;
import p000.ba4;
import p000.c86;
import p000.cd4;
import p000.db0;
import p000.dd0;
import p000.e95;
import p000.ec4;
import p000.f35;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.gy3;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.ib2;
import p000.ku4;
import p000.lg5;
import p000.ls2;
import p000.m95;
import p000.mp6;
import p000.n95;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.ol0;
import p000.pw5;
import p000.qa7;
import p000.qc4;
import p000.qj2;
import p000.ql0;
import p000.qn3;
import p000.ra0;
import p000.rg5;
import p000.t05;
import p000.t10;
import p000.t40;
import p000.tf6;
import p000.tj1;
import p000.u26;
import p000.ua6;
import p000.ug4;
import p000.uh3;
import p000.uy3;
import p000.vo0;
import p000.vw0;
import p000.wk0;
import p000.x40;
import p000.xe4;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yd5;
import p000.yo0;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\u001aM\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001a{\u0010\u0015\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001ag\u0010\u001c\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010#\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b#\u0010$\u001a%\u0010'\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00172\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b'\u0010(\u001a+\u0010+\u001a\u00020\u00052\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b+\u0010,\u001a\u000f\u0010-\u001a\u00020\u0005H\u0003¢\u0006\u0004\b-\u0010.\u001a\u000f\u0010/\u001a\u00020\u0005H\u0003¢\u0006\u0004\b/\u0010.\u001a\u000f\u00100\u001a\u00020\u0005H\u0003¢\u0006\u0004\b0\u0010.\u001a\u000f\u00101\u001a\u00020\u0005H\u0003¢\u0006\u0004\b1\u0010.\u001a\u000f\u00102\u001a\u00020\u0005H\u0003¢\u0006\u0004\b2\u0010.\u001a\u000f\u00103\u001a\u00020\u0005H\u0003¢\u0006\u0004\b3\u0010.\u001a\u000f\u00104\u001a\u00020\u0005H\u0003¢\u0006\u0004\b4\u0010.\u001a\u000f\u00105\u001a\u00020\u0005H\u0003¢\u0006\u0004\b5\u0010.\u001a\u000f\u00106\u001a\u00020\u0005H\u0003¢\u0006\u0004\b6\u0010.\u001a\u000f\u00107\u001a\u00020\u0005H\u0003¢\u0006\u0004\b7\u0010.\"\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:\"\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=\"\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010=\"\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A\"\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010=\"\u0014\u0010D\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010=\"\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010=\"\u0014\u0010F\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\bF\u0010G\"\u0014\u0010H\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\bH\u0010G\"\u0014\u0010I\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J\"\u0014\u0010K\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006U²\u0006\u000e\u0010\f\u001a\u0004\u0018\u00010\u000b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010M\u001a\u0004\u0018\u00010\u00178\nX\u008a\u0084\u0002²\u0006\f\u0010O\u001a\u00020N8\nX\u008a\u0084\u0002²\u0006\u000e\u0010P\u001a\u00020N8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010Q\u001a\u00020N8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010R\u001a\u00020\u000f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0011\u001a\u00020\u000f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0013\u001a\u0004\u0018\u00010\u00128\nX\u008a\u0084\u0002²\u0006\u000e\u0010T\u001a\u00020S8\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lcom/wispr/ui/account/AccountViewModel;", "viewModel", "Lcom/wispr/ui/payment/monetization/MonetizationViewModel;", "monetizationViewModel", "Lkotlin/Function0;", "", "onBackPressed", "onSignOutClicked", "onManagePlanClicked", "AccountScreen", "(Lcom/wispr/ui/account/AccountViewModel;Lcom/wispr/ui/payment/monetization/MonetizationViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "Lc6;", "accountInfo", "Landroidx/compose/material3/g0;", "snackbarHostState", "Lcom/wispr/payment/repository/PlanState;", "planState", "legacyPlanState", "Lcom/wispr/ui/account/AccountStats;", "accountStats", "onEditProfileClicked", "AccountComposable", "(Lc6;Landroidx/compose/material3/g0;Lcom/wispr/payment/repository/PlanState;Lcom/wispr/payment/repository/PlanState;Lcom/wispr/ui/account/AccountStats;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", "avatarUrl", "initials", "fullName", CustomerIoInteractor.TRAIT_EMAIL, "ProfileCard", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/payment/repository/PlanState;Lcom/wispr/payment/repository/PlanState;Lcom/wispr/ui/account/AccountStats;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "stats", "AccountStatsRow", "(Lcom/wispr/ui/account/AccountStats;Lyo0;I)V", "Lcom/wispr/payment/repository/PlanState$PlanLoaded;", CustomerIoInteractor.TRAIT_PLAN, "accountPlanName", "(Lcom/wispr/payment/repository/PlanState$PlanLoaded;Lyo0;I)Ljava/lang/String;", AudioSharingTelemetry.Content.TEXT, "onClick", "AccountLinkItem", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "onDismiss", "onConfirmSignOut", "SignOutConfirmationDialog", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "SignOutConfirmationDialogPreview", "(Lyo0;I)V", "AccountComposableFreePlanPreview", "AccountComposableProPlanPreview", "AccountComposableGrowthPlanPreview", "AccountComposableLoadingPlanPreview", "AccountComposableErrorPlanPreview", "AccountComposableSignedOutPreview", "AccountComposableLegacyPillPreview", "AccountComposableLegacyLoadingPreview", "AccountComposableLargeFontPreview", "Lbf1;", "AvatarSize", "F", "Lh86;", "AvatarInitialsFontSize", "J", "EmailFontSize", "Le95;", "AccountCardShape", "Le95;", "Lwk0;", "AccountCardBackground", "ScreenBackground", "AvatarColor", "PRIVACY_POLICY_URL", "Ljava/lang/String;", "HOW_TO_USE_URL", "PreviewAccountInfo", "Lc6;", "PreviewStats", "Lcom/wispr/ui/account/AccountStats;", AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT, "", "isSigningOut", "showEditDialog", "showSignOutDialog", "userPlanState", "", "lastClickTime", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AccountScreenKt {
    private static final float AvatarSize = 96.0f;
    private static final String HOW_TO_USE_URL = "https://docs.wisprflow.ai/articles/8858845757-setup-wispr-flow-on-android-android-settings";
    private static final String PRIVACY_POLICY_URL = "https://wisprflow.ai/privacy-policy";
    private static final long AvatarInitialsFontSize = ba4.m2351j(36);
    private static final long EmailFontSize = ba4.m2351j(14);
    private static final e95 AccountCardShape = f95.m10457b(DpSize.INSTANCE.m22712getMediumD9Ej5fM());
    private static final long AccountCardBackground = wk0.f41513f;
    private static final long ScreenBackground = dd0.m9307f(4294309365L);
    private static final long AvatarColor = ColorKt.getWVividPurple();
    private static final C0671c6 PreviewAccountInfo = new C0671c6("Zorro Parrot", "zorrop678@gmail.com", "Zorro", "Parrot", null, 16, null);
    private static final AccountStats PreviewStats = new AccountStats(12, 23400, 120);

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CountScale.values().length];
            try {
                iArr[CountScale.Units.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CountScale.Thousands.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CountScale.Millions.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PlanFamily.values().length];
            try {
                iArr2[PlanFamily.Business.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PlanFamily.Student.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PlanFamily.Pro.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PlanFamily.Team.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PlanFamily.Basic.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[PlanFamily.Unknown.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AccountComposable(C0671c6 c0671c6, C0253g0 c0253g0, PlanState planState, PlanState planState2, AccountStats accountStats, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, yo0 yo0Var, int i, int i2) {
        C0253g0 c0253g02;
        int i3;
        AccountStats accountStats2;
        int i4;
        Function0<Unit> function05;
        int i5;
        int i6;
        gp0 gp0Var;
        Function0<Unit> function06;
        C0253g0 c0253g03;
        t05 m11860u;
        C0253g0 c0253g04;
        Function0<Unit> function07;
        Function0<Unit> function08;
        AccountStats accountStats3;
        String str;
        List split$default;
        String m2874i;
        planState.getClass();
        planState2.getClass();
        function0.getClass();
        function02.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-879430611);
        int i7 = (i & 6) == 0 ? (gp0Var2.m11836h(c0671c6) ? 4 : 2) | i : i;
        int i8 = i2 & 2;
        if (i8 != 0) {
            i7 |= 48;
        } else if ((i & 48) == 0) {
            c0253g02 = c0253g0;
            i7 |= gp0Var2.m11832f(c0253g02) ? 32 : 16;
            if ((i & 384) == 0) {
                i7 |= gp0Var2.m11836h(planState) ? y13.f42929j : 128;
            }
            if ((i & 3072) == 0) {
                i7 |= gp0Var2.m11836h(planState2) ? 2048 : 1024;
            }
            i3 = i2 & 16;
            if (i3 == 0) {
                i7 |= 24576;
            } else if ((i & 24576) == 0) {
                accountStats2 = accountStats;
                i7 |= gp0Var2.m11832f(accountStats2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                if ((196608 & i) == 0) {
                    i7 |= gp0Var2.m11836h(function0) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                }
                if ((1572864 & i) == 0) {
                    i7 |= gp0Var2.m11836h(function02) ? 1048576 : 524288;
                }
                i4 = i2 & 128;
                if (i4 != 0) {
                    i7 |= 12582912;
                } else if ((12582912 & i) == 0) {
                    function05 = function03;
                    i7 |= gp0Var2.m11836h(function05) ? 8388608 : 4194304;
                    i5 = i2 & y13.f42929j;
                    if (i5 == 0) {
                        i7 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        i6 = i7 | (gp0Var2.m11836h(function04) ? 67108864 : 33554432);
                        if (gp0Var2.m11817V(i6 & 1, (i6 & 38347923) != 38347922)) {
                            tf6 tf6Var = xo0.f42596a;
                            if (i8 != 0) {
                                Object m11815Q = gp0Var2.m11815Q();
                                if (m11815Q == tf6Var) {
                                    m11815Q = new C0253g0();
                                    gp0Var2.m11851o0(m11815Q);
                                }
                                c0253g04 = (C0253g0) m11815Q;
                            } else {
                                c0253g04 = c0253g02;
                            }
                            AccountStats accountStats4 = i3 != 0 ? null : accountStats2;
                            if (i4 != 0) {
                                Object m11815Q2 = gp0Var2.m11815Q();
                                if (m11815Q2 == tf6Var) {
                                    m11815Q2 = new C0007a6(20);
                                    gp0Var2.m11851o0(m11815Q2);
                                }
                                function07 = (Function0) m11815Q2;
                            } else {
                                function07 = function05;
                            }
                            if (i5 != 0) {
                                Object m11815Q3 = gp0Var2.m11815Q();
                                if (m11815Q3 == tf6Var) {
                                    m11815Q3 = new C0007a6(21);
                                    gp0Var2.m11851o0(m11815Q3);
                                }
                                function08 = (Function0) m11815Q3;
                            } else {
                                function08 = function04;
                            }
                            Object m11815Q4 = gp0Var2.m11815Q();
                            if (m11815Q4 == tf6Var) {
                                accountStats3 = accountStats4;
                                m11815Q4 = new ug4(0L);
                                gp0Var2.m11851o0(m11815Q4);
                            } else {
                                accountStats3 = accountStats4;
                            }
                            gy3 gy3Var = (gy3) m11815Q4;
                            Context context = (Context) gp0Var2.m11840j(AbstractC0415g.f4837b);
                            String str2 = "";
                            if (c0671c6 == null || (str = c0671c6.m2876k()) == null) {
                                str = "";
                            }
                            if (c0671c6 != null && (m2874i = c0671c6.m2874i()) != null) {
                                str2 = m2874i;
                            }
                            split$default = StringsKt__StringsKt.split$default(str, new String[]{" "}, false, 0, 6, null);
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : split$default) {
                                if (!StringsKt.m15169N((String) obj)) {
                                    arrayList.add(obj);
                                }
                            }
                            List m14779j0 = CollectionsKt.m14779j0(arrayList, 2);
                            Object m11815Q5 = gp0Var2.m11815Q();
                            if (m11815Q5 == tf6Var) {
                                m11815Q5 = new C3421m4(11);
                                gp0Var2.m11851o0(m11815Q5);
                            }
                            String m14762S = CollectionsKt.m14762S(m14779j0, "", null, null, (Function1) m11815Q5, 30);
                            if (m14762S.length() == 0) {
                                m14762S = "W";
                            }
                            int i9 = 0;
                            C3423m6 c3423m6 = new C3423m6(i9);
                            c3423m6.f30974e = function0;
                            c3423m6.f30975i = gy3Var;
                            VarHandle.storeStoreFence();
                            C0303a m12497E = i13.m12497E(929828585, c3423m6, gp0Var2);
                            C3461n6 c3461n6 = new C3461n6(i9);
                            c3461n6.f31934e = c0253g04;
                            VarHandle.storeStoreFence();
                            C0303a m12497E2 = i13.m12497E(1416902311, c3461n6, gp0Var2);
                            long j = ScreenBackground;
                            C3500o6 c3500o6 = new C3500o6(i9);
                            c3500o6.f33039e = c0671c6;
                            c3500o6.f33040i = m14762S;
                            c3500o6.f33041v = str;
                            c3500o6.f33042w = str2;
                            c3500o6.f33031A = planState;
                            c3500o6.f33032B = planState2;
                            c3500o6.f33033L = accountStats3;
                            c3500o6.f33034M = function07;
                            c3500o6.f33035N = function08;
                            c3500o6.f33036O = function02;
                            c3500o6.f33037P = context;
                            VarHandle.storeStoreFence();
                            gp0Var = gp0Var2;
                            c0253g03 = c0253g04;
                            function06 = function08;
                            ec4.m9965a(null, m12497E, null, m12497E2, null, 0, j, 0L, null, i13.m12497E(-2119185218, c3500o6, gp0Var2), gp0Var, 806882352, 437);
                            function05 = function07;
                            accountStats2 = accountStats3;
                        } else {
                            gp0Var = gp0Var2;
                            gp0Var.m11820Y();
                            function06 = function04;
                            c0253g03 = c0253g02;
                        }
                        m11860u = gp0Var.m11860u();
                        if (m11860u != null) {
                            C3546p6 c3546p6 = new C3546p6();
                            c3546p6.f34304d = c0671c6;
                            c3546p6.f34305e = c0253g03;
                            c3546p6.f34306i = planState;
                            c3546p6.f34307v = planState2;
                            c3546p6.f34308w = accountStats2;
                            c3546p6.f34298A = function0;
                            c3546p6.f34299B = function02;
                            c3546p6.f34300L = function05;
                            c3546p6.f34301M = function06;
                            c3546p6.f34302N = i;
                            c3546p6.f34303O = i2;
                            VarHandle.storeStoreFence();
                            m11860u.f38135d = c3546p6;
                            return;
                        }
                        return;
                    }
                    i6 = i7;
                    if (gp0Var2.m11817V(i6 & 1, (i6 & 38347923) != 38347922)) {
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u != null) {
                    }
                }
                function05 = function03;
                i5 = i2 & y13.f42929j;
                if (i5 == 0) {
                }
                i6 = i7;
                if (gp0Var2.m11817V(i6 & 1, (i6 & 38347923) != 38347922)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                }
            }
            accountStats2 = accountStats;
            if ((196608 & i) == 0) {
            }
            if ((1572864 & i) == 0) {
            }
            i4 = i2 & 128;
            if (i4 != 0) {
            }
            function05 = function03;
            i5 = i2 & y13.f42929j;
            if (i5 == 0) {
            }
            i6 = i7;
            if (gp0Var2.m11817V(i6 & 1, (i6 & 38347923) != 38347922)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        c0253g02 = c0253g0;
        if ((i & 384) == 0) {
        }
        if ((i & 3072) == 0) {
        }
        i3 = i2 & 16;
        if (i3 == 0) {
        }
        accountStats2 = accountStats;
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        i4 = i2 & 128;
        if (i4 != 0) {
        }
        function05 = function03;
        i5 = i2 & y13.f42929j;
        if (i5 == 0) {
        }
        i6 = i7;
        if (gp0Var2.m11817V(i6 & 1, (i6 & 38347923) != 38347922)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountComposable$lambda$10(C0253g0 c0253g0, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            AbstractC0242b.m853g(c0253g0, null, null, gp0Var, 0, 6);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountComposable$lambda$11(C0671c6 c0671c6, String str, String str2, String str3, PlanState planState, PlanState planState2, AccountStats accountStats, Function0 function0, Function0 function02, Function0 function03, Context context, cd4 cd4Var, yo0 yo0Var, int i) {
        int i2;
        Object obj;
        cd4Var.getClass();
        if ((i & 6) == 0) {
            i2 = i | (((gp0) yo0Var).m11832f(cd4Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            yd5 m19690P = u26.m19690P(gp0Var);
            xu3 xu3Var = xu3.f42743d;
            av3 m18206P = qa7.m18206P(u26.m19692R(xu3Var, m19690P, true, true).then(AbstractC0119b.f2069c), cd4Var);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(m18206P, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
            t10 t10Var = g26.f18686T;
            C3685so c3685so = AbstractC3839wo.f41611c;
            ql0 m17638a = ol0.m17638a(c3685so, t10Var, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18209S);
            vo0.f40536a.getClass();
            Function0 function04 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function04);
            } else {
                gp0Var.m11857r0();
            }
            Function2 function2 = C0370d.f4412g;
            ha4.m12129z(gp0Var, m17638a, function2);
            Function2 function22 = C0370d.f4411f;
            ha4.m12129z(gp0Var, m11844l, function22);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var, valueOf, function23);
            Function1 function1 = C0370d.f4416k;
            ha4.m12126w(gp0Var, function1);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var, m1010d, function24);
            ProfileCard(c0671c6 != null ? c0671c6.m2873h() : null, str, str2, str3, planState, planState2, accountStats, function0, function02, gp0Var, 0);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            long j = AccountCardBackground;
            e95 e95Var = AccountCardShape;
            av3 m17278w = nx3.m17278w(nx3.m17272q(m626e, j, e95Var), e95Var);
            ql0 m17638a2 = ol0.m17638a(c3685so, t10Var, gp0Var, 0);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m17278w);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function04);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a2, function2);
            ha4.m12129z(gp0Var, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function1);
            ha4.m12129z(gp0Var, m1010d2, function24);
            boolean m11836h = gp0Var.m11836h(context);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11836h || m11815Q == tf6Var) {
                C3665s4 c3665s4 = new C3665s4(2);
                c3665s4.f37142e = context;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3665s4);
                obj = c3665s4;
            } else {
                obj = m11815Q;
            }
            AccountLinkItem("View privacy policy", (Function0) obj, gp0Var, 6);
            zx6.m21720a(qa7.m18209S(xu3Var, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2), 1.0f, ScreenBackground, gp0Var, 432, 0);
            boolean m11836h2 = gp0Var.m11836h(context);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (m11836h2 || m11815Q2 == tf6Var) {
                C3665s4 c3665s42 = new C3665s4(3);
                c3665s42.f37142e = context;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3665s42);
                obj2 = c3665s42;
            }
            AccountLinkItem("How to use Wispr Flow Android", (Function0) obj2, gp0Var, 6);
            gp0Var.m11854q(true);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            av3 m18207Q = qa7.m18207Q(AbstractC0074e.m482d(nx3.m17278w(nx3.m17272q(AbstractC0119b.m626e(xu3Var, 1.0f), j, e95Var), e95Var), false, null, null, function03, 15), dpSize.m22712getMediumD9Ej5fM());
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
            int hashCode3 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l3 = gp0Var.m11844l();
            av3 m1010d3 = AbstractC0308b.m1010d(gp0Var, m18207Q);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function04);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m20769d, function2);
            ha4.m12129z(gp0Var, m11844l3, function22);
            db0.m9173w(hashCode3, gp0Var, function23, gp0Var, function1);
            ha4.m12129z(gp0Var, m1010d3, function24);
            h76.m12055d("Sign out", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getMenuItemTitleStyle(), gp0Var, 6, 0, 131070);
            gp0Var.m11854q(true);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountComposable$lambda$11$0$0$0$0(Context context) {
        ContextExtensionKt.openInBrowser(context, PRIVACY_POLICY_URL, new C3421m4(10));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountComposable$lambda$11$0$0$0$0$0(ActivityNotFoundException activityNotFoundException) {
        activityNotFoundException.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountComposable$lambda$11$0$0$1$0(Context context) {
        ContextExtensionKt.openInBrowser(context, HOW_TO_USE_URL, new C3421m4(12));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountComposable$lambda$11$0$0$1$0$0(ActivityNotFoundException activityNotFoundException) {
        activityNotFoundException.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountComposable$lambda$12(C0671c6 c0671c6, C0253g0 c0253g0, PlanState planState, PlanState planState2, AccountStats accountStats, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i, int i2, yo0 yo0Var, int i3) {
        AccountComposable(c0671c6, c0253g0, planState, planState2, accountStats, function0, function02, function03, function04, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final long AccountComposable$lambda$4(gy3 gy3Var) {
        return ((ug4) gy3Var).m19809k();
    }

    private static final void AccountComposable$lambda$5(gy3 gy3Var, long j) {
        ((ug4) gy3Var).m19810l(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence AccountComposable$lambda$7$0(String str) {
        str.getClass();
        String valueOf = String.valueOf(pw5.m18066B(str));
        valueOf.getClass();
        String upperCase = valueOf.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return upperCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountComposable$lambda$9(Function0 function0, gy3 gy3Var, yo0 yo0Var, int i) {
        int i2 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Function2<yo0, Integer, Unit> m22807getLambda$1896767059$ui = ComposableSingletons$AccountScreenKt.INSTANCE.m22807getLambda$1896767059$ui();
            C3423m6 c3423m6 = new C3423m6(i2);
            c3423m6.f30974e = function0;
            c3423m6.f30975i = gy3Var;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(1282232111, c3423m6, gp0Var);
            float f = ua6.f39355a;
            AbstractC0239a.m837d(m22807getLambda$1896767059$ui, null, m12497E, null, 0.0f, null, ua6.m19769c(ScreenBackground, 0L, 0L, 0L, 0L, 0L, gp0Var, 62), gp0Var, 390);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r3 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AccountComposable$lambda$9$0(Function0 function0, gy3 gy3Var, yo0 yo0Var, int i) {
        Object obj;
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            long AccountComposable$lambda$4 = AccountComposable$lambda$4(gy3Var);
            boolean m11832f = gp0Var.m11832f(function0);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C3583q6 c3583q6 = new C3583q6(i2);
            c3583q6.f35237e = function0;
            c3583q6.f35238i = gy3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3583q6);
            obj = c3583q6;
            TopBarBackNavIconKt.TopBarBackNavIcon(AccountComposable$lambda$4, (Function1) obj, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountComposable$lambda$9$0$0$0(Function0 function0, gy3 gy3Var, long j) {
        AccountComposable$lambda$5(gy3Var, j);
        function0.invoke();
        return Unit.f27308a;
    }

    private static final void AccountComposableErrorPlanPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1206466893);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            C0671c6 c0671c6 = PreviewAccountInfo;
            PlanState.PlanHidden planHidden = PlanState.PlanHidden.INSTANCE;
            PlanState.PlanError planError = new PlanState.PlanError("No plan info");
            AccountStats accountStats = PreviewStats;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C0007a6(26);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C0007a6(27);
                gp0Var.m11851o0(m11815Q2);
            }
            AccountComposable(c0671c6, null, planError, planHidden, accountStats, function0, (Function0) m11815Q2, null, null, gp0Var, 1797120, 386);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(10);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountComposableErrorPlanPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        AccountComposableErrorPlanPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AccountComposableFreePlanPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(413452847);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            C0671c6 c0671c6 = PreviewAccountInfo;
            PlanState.PlanHidden planHidden = PlanState.PlanHidden.INSTANCE;
            PlanState.PlanLoaded planLoaded = new PlanState.PlanLoaded(PaymentRepository.DISPLAY_NAME_FREE, false, false, false, true, null, null, null, Plan.Basic, false, false, null, null, null, 16104, null);
            AccountStats accountStats = PreviewStats;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C0007a6(18);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C0007a6(19);
                gp0Var.m11851o0(m11815Q2);
            }
            AccountComposable(c0671c6, null, planLoaded, planHidden, accountStats, function0, (Function0) m11815Q2, null, null, gp0Var, 1797120, 386);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(7);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountComposableFreePlanPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        AccountComposableFreePlanPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AccountComposableGrowthPlanPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-286369142);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            C0671c6 c0671c6 = PreviewAccountInfo;
            PlanState.PlanHidden planHidden = PlanState.PlanHidden.INSTANCE;
            PlanState.PlanLoaded planLoaded = new PlanState.PlanLoaded(PaymentRepository.DISPLAY_NAME_GROWTH, true, false, true, false, null, null, PaymentRepository.TIER_BUSINESS, Plan.BusinessMonthly, false, false, null, null, null, 15984, null);
            AccountStats accountStats = new AccountStats(1, 999, 64);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C0007a6(24);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C0007a6(25);
                gp0Var.m11851o0(m11815Q2);
            }
            AccountComposable(c0671c6, null, planLoaded, planHidden, accountStats, function0, (Function0) m11815Q2, null, null, gp0Var, 1797120, 386);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(9);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountComposableGrowthPlanPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        AccountComposableGrowthPlanPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AccountComposableLargeFontPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(2057333772);
        int i2 = 0;
        int i3 = 1;
        int i4 = 12;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            C0671c6 c0671c6 = PreviewAccountInfo;
            PlanState.PlanHidden planHidden = PlanState.PlanHidden.INSTANCE;
            PlanState.PlanLoaded planLoaded = new PlanState.PlanLoaded(PaymentRepository.DISPLAY_NAME_FREE, false, false, false, true, null, null, null, Plan.Basic, false, false, null, null, null, 16104, null);
            AccountStats accountStats = new AccountStats(12, 1200000, 120);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C3745u6(i2);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C3745u6(i3);
                gp0Var.m11851o0(m11815Q2);
            }
            AccountComposable(c0671c6, null, planLoaded, planHidden, accountStats, function0, (Function0) m11815Q2, null, null, gp0Var, 1797120, 386);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(i4);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountComposableLargeFontPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        AccountComposableLargeFontPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AccountComposableLegacyLoadingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1478693269);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            C0671c6 c0671c6 = PreviewAccountInfo;
            PlanState.PlanHidden planHidden = PlanState.PlanHidden.INSTANCE;
            PlanState.PlanLoading planLoading = PlanState.PlanLoading.INSTANCE;
            AccountStats accountStats = PreviewStats;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C0007a6(28);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C0007a6(29);
                gp0Var.m11851o0(m11815Q2);
            }
            AccountComposable(c0671c6, null, planHidden, planLoading, accountStats, function0, (Function0) m11815Q2, null, null, gp0Var, 1797504, 386);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(11);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountComposableLegacyLoadingPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        AccountComposableLegacyLoadingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AccountComposableLegacyPillPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(801069724);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            C0671c6 c0671c6 = PreviewAccountInfo;
            PlanState.PlanHidden planHidden = PlanState.PlanHidden.INSTANCE;
            PlanState.PlanLoaded planLoaded = new PlanState.PlanLoaded(PaymentRepository.DISPLAY_NAME_ENTERPRISE, true, false, false, false, null, null, null, Plan.BusinessMonthly, false, false, null, null, null, 16120, null);
            AccountStats accountStats = PreviewStats;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C0007a6(22);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C0007a6(23);
                gp0Var.m11851o0(m11815Q2);
            }
            AccountComposable(c0671c6, null, planHidden, planLoaded, accountStats, function0, (Function0) m11815Q2, null, null, gp0Var, 1794432, 386);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(8);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountComposableLegacyPillPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        AccountComposableLegacyPillPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AccountComposableLoadingPlanPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-120669977);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            C0671c6 c0671c6 = PreviewAccountInfo;
            PlanState.PlanHidden planHidden = PlanState.PlanHidden.INSTANCE;
            PlanState.PlanLoading planLoading = PlanState.PlanLoading.INSTANCE;
            AccountStats accountStats = PreviewStats;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C0007a6(12);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C0007a6(13);
                gp0Var.m11851o0(m11815Q2);
            }
            AccountComposable(c0671c6, null, planLoading, planHidden, accountStats, function0, (Function0) m11815Q2, null, null, gp0Var, 1797504, 386);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(3);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountComposableLoadingPlanPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        AccountComposableLoadingPlanPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AccountComposableProPlanPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(406305880);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            C0671c6 c0671c6 = PreviewAccountInfo;
            PlanState.PlanHidden planHidden = PlanState.PlanHidden.INSTANCE;
            PlanState.PlanLoaded planLoaded = new PlanState.PlanLoaded("Pro", false, true, true, false, null, null, null, Plan.ProMonthly, false, false, null, null, null, 16112, null);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C0007a6(9);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C0007a6(11);
                gp0Var.m11851o0(m11815Q2);
            }
            AccountComposable(c0671c6, null, planLoaded, planHidden, null, function0, (Function0) m11815Q2, null, null, gp0Var, 1772544, 402);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(5);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountComposableProPlanPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        AccountComposableProPlanPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AccountComposableSignedOutPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-664101772);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            C0671c6 c0671c6 = PreviewAccountInfo;
            PlanState.PlanHidden planHidden = PlanState.PlanHidden.INSTANCE;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C0007a6(14);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C0007a6(15);
                gp0Var.m11851o0(m11815Q2);
            }
            AccountComposable(c0671c6, null, planHidden, planHidden, null, function0, (Function0) m11815Q2, null, null, gp0Var, 1772928, 402);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(4);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountComposableSignedOutPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        AccountComposableSignedOutPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AccountLinkItem(String str, Function0<Unit> function0, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        int i3;
        String str2 = str;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-1078750777);
        if ((i & 6) == 0) {
            i2 = i | (gp0Var2.m11832f(str2) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var2.m11836h(function0) ? 32 : 16;
        }
        int i4 = i2;
        if (gp0Var2.m11817V(i4 & 1, (i4 & 19) != 18)) {
            xu3 xu3Var = xu3.f42743d;
            av3 m482d = AbstractC0074e.m482d(AbstractC0119b.m626e(xu3Var, 1.0f), false, null, null, function0, 15);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18207Q = qa7.m18207Q(m482d, dpSize.m22712getMediumD9Ej5fM());
            n95 m16404a = m95.m16404a(AbstractC3839wo.f41615g, g26.f18684R, gp0Var2, 54);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m18207Q);
            vo0.f40536a.getClass();
            Function0 function02 = C0370d.f4407b;
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function02);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m16404a, C0370d.f4412g);
            ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var2, C0370d.f4416k);
            ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
            h76.m12055d(str2, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getMenuItemTitleStyle(), gp0Var2, i4 & 14, 0, 131070);
            gp0Var = gp0Var2;
            i3 = 0;
            qj2.m18301b(nf4.m16963r(C1966R.drawable.ic_external_link, gp0Var, 0), str, AbstractC0119b.m636o(xu3Var, dpSize.m22710getLargeD9Ej5fM()), ColorKt.getNeutral500(), gp0Var, 8 | ((i4 << 3) & 112), 0);
            str2 = str;
            gp0Var.m11854q(true);
        } else {
            gp0Var = gp0Var2;
            i3 = 0;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3667s6 c3667s6 = new C3667s6(i3);
            c3667s6.f37219e = str2;
            c3667s6.f37220i = function0;
            c3667s6.f37221v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3667s6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountLinkItem$lambda$1(String str, Function0 function0, int i, yo0 yo0Var, int i2) {
        AccountLinkItem(str, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AccountScreen(AccountViewModel accountViewModel, MonetizationViewModel monetizationViewModel, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, yo0 yo0Var, int i, int i2) {
        int i3;
        int i4;
        AccountViewModel accountViewModel2;
        MonetizationViewModel monetizationViewModel2;
        gp0 gp0Var;
        int i5;
        AccountViewModel accountViewModel3;
        MonetizationViewModel monetizationViewModel3;
        AccountViewModel accountViewModel4;
        int i6;
        boolean z;
        boolean z2;
        boolean z3;
        Object m11815Q;
        AccountViewModel accountViewModel5;
        boolean m11832f;
        Object obj;
        Object m11815Q2;
        Function0 function04;
        Object obj2;
        Object m11815Q3;
        Function0 function05;
        uy3 uy3Var;
        Object obj3;
        uy3 uy3Var2;
        boolean m11832f2;
        Object obj4;
        boolean z4;
        gp0 gp0Var2;
        int i7;
        int i8;
        gp0 gp0Var3;
        uy3 uy3Var3;
        Object obj5;
        int i9;
        boolean z5;
        uy3 uy3Var4;
        Object obj6;
        int i10;
        int i11;
        function0.getClass();
        function02.getClass();
        function03.getClass();
        gp0 gp0Var4 = (gp0) yo0Var;
        gp0Var4.m11835g0(342672117);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                if ((i & 8) == 0 ? gp0Var4.m11832f(accountViewModel) : gp0Var4.m11836h(accountViewModel)) {
                    i11 = 4;
                    i3 = i11 | i;
                }
            }
            i11 = 2;
            i3 = i11 | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                if ((i & 64) == 0 ? gp0Var4.m11832f(monetizationViewModel) : gp0Var4.m11836h(monetizationViewModel)) {
                    i10 = 32;
                    i3 |= i10;
                }
            }
            i10 = 16;
            i3 |= i10;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var4.m11836h(function0) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var4.m11836h(function02) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gp0Var4.m11836h(function03) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if (gp0Var4.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
            gp0Var4.m11823a0();
            if ((i & 1) == 0 || gp0Var4.m11801C()) {
                if ((i2 & 1) != 0) {
                    mp6 m19815a = uh3.m19815a(gp0Var4);
                    if (m19815a == null) {
                        ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    }
                    int i12 = i3;
                    AccountViewModel accountViewModel6 = (AccountViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(AccountViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var4), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var4);
                    int i13 = i12 & (-15);
                    accountViewModel3 = accountViewModel6;
                    i5 = i13;
                } else {
                    i5 = i3;
                    accountViewModel3 = accountViewModel;
                }
                if ((i2 & 2) != 0) {
                    mp6 m19815a2 = uh3.m19815a(gp0Var4);
                    if (m19815a2 == null) {
                        ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    } else {
                        i6 = i5 & (-113);
                        monetizationViewModel3 = (MonetizationViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(MonetizationViewModel.class), m19815a2, null, ls2.m16230n(m19815a2, gp0Var4), m19815a2 instanceof ib2 ? ((ib2) m19815a2).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var4);
                        accountViewModel4 = accountViewModel3;
                    }
                } else {
                    monetizationViewModel3 = monetizationViewModel;
                    accountViewModel4 = accountViewModel3;
                    i6 = i5;
                }
            } else {
                gp0Var4.m11820Y();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                monetizationViewModel3 = monetizationViewModel;
                i6 = i3;
                accountViewModel4 = accountViewModel;
            }
            gp0Var4.m11856r();
            WindowGuardsKt.ObscuredTouchFilter(gp0Var4, 0);
            uy3 m1665b = AbstractC0498a.m1665b(accountViewModel4.getAccountInfoStateFlow(), gp0Var4, 0);
            uy3 m1665b2 = AbstractC0498a.m1665b(accountViewModel4.getError(), gp0Var4, 0);
            uy3 m1665b3 = AbstractC0498a.m1665b(accountViewModel4.isSigningOut(), gp0Var4, 0);
            Object m11815Q4 = gp0Var4.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q4 == tf6Var) {
                m11815Q4 = AbstractC0302h.m985g(Boolean.FALSE);
                gp0Var4.m11851o0(m11815Q4);
            }
            uy3 uy3Var5 = (uy3) m11815Q4;
            Object m11815Q5 = gp0Var4.m11815Q();
            if (m11815Q5 == tf6Var) {
                m11815Q5 = AbstractC0302h.m985g(Boolean.FALSE);
                gp0Var4.m11851o0(m11815Q5);
            }
            uy3 uy3Var6 = (uy3) m11815Q5;
            Object m11815Q6 = gp0Var4.m11815Q();
            if (m11815Q6 == tf6Var) {
                m11815Q6 = new C0253g0();
                gp0Var4.m11851o0(m11815Q6);
            }
            C0253g0 c0253g0 = (C0253g0) m11815Q6;
            uy3 m1665b4 = AbstractC0498a.m1665b(accountViewModel4.getUserPlanStateFlow(), gp0Var4, 0);
            uy3 m1665b5 = AbstractC0498a.m1665b(accountViewModel4.getLegacyPlanLabelStateFlow(), gp0Var4, 0);
            uy3 m1665b6 = AbstractC0498a.m1665b(accountViewModel4.getAccountStats(), gp0Var4, 0);
            boolean AccountScreen$lambda$2 = AccountScreen$lambda$2(m1665b3);
            Object m11815Q7 = gp0Var4.m11815Q();
            if (m11815Q7 == tf6Var) {
                m11815Q7 = new C3745u6(2);
                gp0Var4.m11851o0(m11815Q7);
            }
            u26.m19698a(AccountScreen$lambda$2, 48, (Function0) m11815Q7, gp0Var4, 0);
            Unit unit = Unit.f27308a;
            int i14 = (i6 & 14) ^ 6;
            boolean z6 = ((i14 > 4 && gp0Var4.m11836h(accountViewModel4)) || (i6 & 6) == 4) | ((i6 & 7168) == 2048);
            Object m11815Q8 = gp0Var4.m11815Q();
            if (z6 || m11815Q8 == tf6Var) {
                m11815Q8 = new AccountScreenKt$AccountScreen$2$1(accountViewModel4, function02, null);
                gp0Var4.m11851o0(m11815Q8);
            }
            tj1.m19490d(gp0Var4, unit, (Function2) m11815Q8);
            String AccountScreen$lambda$1 = AccountScreen$lambda$1(m1665b2);
            boolean m11832f3 = gp0Var4.m11832f(m1665b2);
            if (i14 <= 4 || !gp0Var4.m11836h(accountViewModel4)) {
                z = m11832f3;
                if ((i6 & 6) != 4) {
                    z2 = false;
                    z3 = z | z2;
                    m11815Q = gp0Var4.m11815Q();
                    if (!z3 || m11815Q == tf6Var) {
                        m11815Q = new AccountScreenKt$AccountScreen$3$1(m1665b2, c0253g0, accountViewModel4, null);
                        gp0Var4.m11851o0(m11815Q);
                    }
                    tj1.m19490d(gp0Var4, AccountScreen$lambda$1, (Function2) m11815Q);
                    FillElement fillElement = AbstractC0119b.f2069c;
                    qn3 m20769d = x40.m20769d(g26.f18716v, false);
                    int hashCode = Long.hashCode(gp0Var4.f19555T);
                    gj4 m11844l = gp0Var4.m11844l();
                    av3 m1010d = AbstractC0308b.m1010d(gp0Var4, fillElement);
                    vo0.f40536a.getClass();
                    Function0 function06 = C0370d.f4407b;
                    gp0Var4.m11839i0();
                    if (gp0Var4.f19554S) {
                        gp0Var4.m11857r0();
                    } else {
                        gp0Var4.m11842k(function06);
                    }
                    Function2 function2 = C0370d.f4412g;
                    ha4.m12129z(gp0Var4, m20769d, function2);
                    Function2 function22 = C0370d.f4411f;
                    ha4.m12129z(gp0Var4, m11844l, function22);
                    Integer valueOf = Integer.valueOf(hashCode);
                    Function2 function23 = C0370d.f4415j;
                    ha4.m12122s(gp0Var4, valueOf, function23);
                    Function1 function1 = C0370d.f4416k;
                    ha4.m12126w(gp0Var4, function1);
                    accountViewModel5 = accountViewModel4;
                    Function2 function24 = C0370d.f4409d;
                    ha4.m12129z(gp0Var4, m1010d, function24);
                    C0671c6 AccountScreen$lambda$0 = AccountScreen$lambda$0(m1665b);
                    PlanState AccountScreen$lambda$10 = AccountScreen$lambda$10(m1665b4);
                    PlanState AccountScreen$lambda$11 = AccountScreen$lambda$11(m1665b5);
                    AccountStats AccountScreen$lambda$12 = AccountScreen$lambda$12(m1665b6);
                    int i15 = i6;
                    m11832f = gp0Var4.m11832f(m1665b3) | ((i6 & 896) != 256);
                    Object m11815Q9 = gp0Var4.m11815Q();
                    if (!m11832f || m11815Q9 == tf6Var) {
                        C2468i6 c2468i6 = new C2468i6(0);
                        c2468i6.f21262e = function0;
                        c2468i6.f21263i = m1665b3;
                        VarHandle.storeStoreFence();
                        gp0Var4.m11851o0(c2468i6);
                        obj = c2468i6;
                    } else {
                        obj = m11815Q9;
                    }
                    Function0 function07 = (Function0) obj;
                    m11815Q2 = gp0Var4.m11815Q();
                    if (m11815Q2 != tf6Var) {
                        function04 = function07;
                        C3186j6 c3186j6 = new C3186j6(0);
                        c3186j6.f25429e = uy3Var6;
                        VarHandle.storeStoreFence();
                        gp0Var4.m11851o0(c3186j6);
                        obj2 = c3186j6;
                    } else {
                        function04 = function07;
                        obj2 = m11815Q2;
                    }
                    Function0 function08 = (Function0) obj2;
                    m11815Q3 = gp0Var4.m11815Q();
                    if (m11815Q3 != tf6Var) {
                        function05 = function08;
                        C3186j6 c3186j62 = new C3186j6(1);
                        uy3Var = uy3Var5;
                        c3186j62.f25429e = uy3Var;
                        VarHandle.storeStoreFence();
                        gp0Var4.m11851o0(c3186j62);
                        obj3 = c3186j62;
                    } else {
                        function05 = function08;
                        uy3Var = uy3Var5;
                        obj3 = m11815Q3;
                    }
                    Function0 function09 = (Function0) obj3;
                    uy3Var2 = uy3Var;
                    m11832f2 = ((((i15 & 112) ^ 48) <= 32 && gp0Var4.m11836h(monetizationViewModel3)) || (i15 & 48) == 32) | gp0Var4.m11832f(m1665b4) | ((i15 & 57344) != 16384);
                    Object m11815Q10 = gp0Var4.m11815Q();
                    if (!m11832f2 || m11815Q10 == tf6Var) {
                        C2303f4 c2303f4 = new C2303f4(1);
                        c2303f4.f17708i = monetizationViewModel3;
                        c2303f4.f17707e = function03;
                        c2303f4.f17709v = m1665b4;
                        VarHandle.storeStoreFence();
                        gp0Var4.m11851o0(c2303f4);
                        obj4 = c2303f4;
                    } else {
                        obj4 = m11815Q10;
                    }
                    i4 = 0;
                    Function0 function010 = function04;
                    MonetizationViewModel monetizationViewModel4 = monetizationViewModel3;
                    AccountComposable(AccountScreen$lambda$0, c0253g0, AccountScreen$lambda$10, AccountScreen$lambda$11, AccountScreen$lambda$12, function010, function05, function09, (Function0) obj4, gp0Var4, 14155824, 0);
                    gp0 gp0Var5 = gp0Var4;
                    if (AccountScreen$lambda$2(m1665b3)) {
                        z4 = true;
                        gp0Var5.m11831e0(-734984749);
                        gp0Var5.m11854q(false);
                        gp0Var2 = gp0Var5;
                    } else {
                        gp0Var5.m11831e0(-735614204);
                        av3 m17272q = nx3.m17272q(fillElement, wk0.m20551c(0.3f, wk0.f41509b), np3.f32564O);
                        Object m11815Q11 = gp0Var5.m11815Q();
                        if (m11815Q11 == tf6Var) {
                            m11815Q11 = t40.m19335d();
                            gp0Var5.m11851o0(m11815Q11);
                        }
                        ay3 ay3Var = (ay3) m11815Q11;
                        Object m11815Q12 = gp0Var5.m11815Q();
                        if (m11815Q12 == tf6Var) {
                            m11815Q12 = new C0007a6(10);
                            gp0Var5.m11851o0(m11815Q12);
                        }
                        av3 m480b = AbstractC0074e.m480b(m17272q, ay3Var, null, false, null, (Function0) m11815Q12, 28);
                        qn3 m20769d2 = x40.m20769d(g26.f18678L, false);
                        int hashCode2 = Long.hashCode(gp0Var5.f19555T);
                        gj4 m11844l2 = gp0Var5.m11844l();
                        av3 m1010d2 = AbstractC0308b.m1010d(gp0Var5, m480b);
                        gp0Var5.m11839i0();
                        if (gp0Var5.f19554S) {
                            gp0Var5.m11842k(function06);
                        } else {
                            gp0Var5.m11857r0();
                        }
                        ha4.m12129z(gp0Var5, m20769d2, function2);
                        ha4.m12129z(gp0Var5, m11844l2, function22);
                        db0.m9173w(hashCode2, gp0Var5, function23, gp0Var5, function1);
                        ha4.m12129z(gp0Var5, m1010d2, function24);
                        long primary800 = ColorKt.getPrimary800();
                        Object m11815Q13 = gp0Var5.m11815Q();
                        if (m11815Q13 == tf6Var) {
                            m11815Q13 = new C3421m4(9);
                            gp0Var5.m11851o0(m11815Q13);
                        }
                        ku4.m15726a(lg5.m16097c(xu3.f42743d, false, (Function1) m11815Q13), primary800, 0.0f, 0L, 0, 0.0f, gp0Var5, 0, 60);
                        gp0 gp0Var6 = gp0Var5;
                        z4 = true;
                        gp0Var6.m11854q(true);
                        gp0Var6.m11854q(false);
                        gp0Var2 = gp0Var6;
                    }
                    gp0Var2.m11854q(z4);
                    if (AccountScreen$lambda$4(uy3Var2) || AccountScreen$lambda$0(m1665b) == null) {
                        i7 = i14;
                        accountViewModel2 = accountViewModel5;
                        i8 = 4;
                        gp0Var2.m11831e0(-589146867);
                        gp0Var2.m11854q(false);
                        gp0Var3 = gp0Var2;
                    } else {
                        gp0Var2.m11831e0(-589485139);
                        C0671c6 AccountScreen$lambda$02 = AccountScreen$lambda$0(m1665b);
                        AccountScreen$lambda$02.getClass();
                        String m2875j = AccountScreen$lambda$02.m2875j();
                        C0671c6 AccountScreen$lambda$03 = AccountScreen$lambda$0(m1665b);
                        AccountScreen$lambda$03.getClass();
                        String m2877l = AccountScreen$lambda$03.m2877l();
                        Object m11815Q14 = gp0Var2.m11815Q();
                        if (m11815Q14 == tf6Var) {
                            C3186j6 c3186j63 = new C3186j6(2);
                            uy3Var4 = uy3Var2;
                            c3186j63.f25429e = uy3Var4;
                            VarHandle.storeStoreFence();
                            gp0Var2.m11851o0(c3186j63);
                            obj6 = c3186j63;
                        } else {
                            uy3Var4 = uy3Var2;
                            obj6 = m11815Q14;
                        }
                        Function0 function011 = (Function0) obj6;
                        i7 = i14;
                        i8 = 4;
                        accountViewModel2 = accountViewModel5;
                        boolean z7 = (i7 > 4 && gp0Var2.m11836h(accountViewModel2)) || (i15 & 6) == 4;
                        Object m11815Q15 = gp0Var2.m11815Q();
                        Object obj7 = m11815Q15;
                        if (z7 || m11815Q15 == tf6Var) {
                            C3224k6 c3224k6 = new C3224k6(i4);
                            c3224k6.f26696e = accountViewModel2;
                            c3224k6.f26697i = uy3Var4;
                            VarHandle.storeStoreFence();
                            gp0Var2.m11851o0(c3224k6);
                            obj7 = c3224k6;
                        }
                        gp0 gp0Var7 = gp0Var2;
                        EditProfileDialogKt.EditProfileDialog(m2875j, m2877l, function011, (Function2) obj7, gp0Var7, 384);
                        gp0 gp0Var8 = gp0Var7;
                        gp0Var8.m11854q(false);
                        gp0Var3 = gp0Var8;
                    }
                    if (AccountScreen$lambda$7(uy3Var6)) {
                        gp0Var3.m11831e0(-588875059);
                        gp0Var3.m11854q(false);
                    } else {
                        gp0Var3.m11831e0(-589110504);
                        Object m11815Q16 = gp0Var3.m11815Q();
                        if (m11815Q16 == tf6Var) {
                            C3186j6 c3186j64 = new C3186j6(3);
                            uy3Var3 = uy3Var6;
                            c3186j64.f25429e = uy3Var3;
                            VarHandle.storeStoreFence();
                            gp0Var3.m11851o0(c3186j64);
                            obj5 = c3186j64;
                        } else {
                            uy3Var3 = uy3Var6;
                            obj5 = m11815Q16;
                        }
                        Function0 function012 = (Function0) obj5;
                        if (i7 <= i8 || !gp0Var3.m11836h(accountViewModel2)) {
                            i9 = 6;
                            if ((i15 & 6) != i8) {
                                z5 = false;
                                Object m11815Q17 = gp0Var3.m11815Q();
                                Object obj8 = m11815Q17;
                                if (!z5 || m11815Q17 == tf6Var) {
                                    C2392g4 c2392g4 = new C2392g4(1);
                                    c2392g4.f18749e = accountViewModel2;
                                    c2392g4.f18750i = uy3Var3;
                                    VarHandle.storeStoreFence();
                                    gp0Var3.m11851o0(c2392g4);
                                    obj8 = c2392g4;
                                }
                                SignOutConfirmationDialog(function012, (Function0) obj8, gp0Var3, i9);
                                gp0Var3.m11854q(false);
                            }
                        } else {
                            i9 = 6;
                        }
                        z5 = true;
                        Object m11815Q172 = gp0Var3.m11815Q();
                        Object obj82 = m11815Q172;
                        if (!z5) {
                        }
                        C2392g4 c2392g42 = new C2392g4(1);
                        c2392g42.f18749e = accountViewModel2;
                        c2392g42.f18750i = uy3Var3;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(c2392g42);
                        obj82 = c2392g42;
                        SignOutConfirmationDialog(function012, (Function0) obj82, gp0Var3, i9);
                        gp0Var3.m11854q(false);
                    }
                    monetizationViewModel2 = monetizationViewModel4;
                    gp0Var = gp0Var3;
                }
            } else {
                z = m11832f3;
            }
            z2 = true;
            z3 = z | z2;
            m11815Q = gp0Var4.m11815Q();
            if (!z3) {
            }
            m11815Q = new AccountScreenKt$AccountScreen$3$1(m1665b2, c0253g0, accountViewModel4, null);
            gp0Var4.m11851o0(m11815Q);
            tj1.m19490d(gp0Var4, AccountScreen$lambda$1, (Function2) m11815Q);
            FillElement fillElement2 = AbstractC0119b.f2069c;
            qn3 m20769d3 = x40.m20769d(g26.f18716v, false);
            int hashCode3 = Long.hashCode(gp0Var4.f19555T);
            gj4 m11844l3 = gp0Var4.m11844l();
            av3 m1010d3 = AbstractC0308b.m1010d(gp0Var4, fillElement2);
            vo0.f40536a.getClass();
            Function0 function062 = C0370d.f4407b;
            gp0Var4.m11839i0();
            if (gp0Var4.f19554S) {
            }
            Function2 function25 = C0370d.f4412g;
            ha4.m12129z(gp0Var4, m20769d3, function25);
            Function2 function222 = C0370d.f4411f;
            ha4.m12129z(gp0Var4, m11844l3, function222);
            Integer valueOf2 = Integer.valueOf(hashCode3);
            Function2 function232 = C0370d.f4415j;
            ha4.m12122s(gp0Var4, valueOf2, function232);
            Function1 function12 = C0370d.f4416k;
            ha4.m12126w(gp0Var4, function12);
            accountViewModel5 = accountViewModel4;
            Function2 function242 = C0370d.f4409d;
            ha4.m12129z(gp0Var4, m1010d3, function242);
            C0671c6 AccountScreen$lambda$04 = AccountScreen$lambda$0(m1665b);
            PlanState AccountScreen$lambda$102 = AccountScreen$lambda$10(m1665b4);
            PlanState AccountScreen$lambda$112 = AccountScreen$lambda$11(m1665b5);
            AccountStats AccountScreen$lambda$122 = AccountScreen$lambda$12(m1665b6);
            int i152 = i6;
            m11832f = gp0Var4.m11832f(m1665b3) | ((i6 & 896) != 256);
            Object m11815Q92 = gp0Var4.m11815Q();
            if (m11832f) {
            }
            C2468i6 c2468i62 = new C2468i6(0);
            c2468i62.f21262e = function0;
            c2468i62.f21263i = m1665b3;
            VarHandle.storeStoreFence();
            gp0Var4.m11851o0(c2468i62);
            obj = c2468i62;
            Function0 function072 = (Function0) obj;
            m11815Q2 = gp0Var4.m11815Q();
            if (m11815Q2 != tf6Var) {
            }
            Function0 function082 = (Function0) obj2;
            m11815Q3 = gp0Var4.m11815Q();
            if (m11815Q3 != tf6Var) {
            }
            Function0 function092 = (Function0) obj3;
            uy3Var2 = uy3Var;
            m11832f2 = ((((i152 & 112) ^ 48) <= 32 && gp0Var4.m11836h(monetizationViewModel3)) || (i152 & 48) == 32) | gp0Var4.m11832f(m1665b4) | ((i152 & 57344) != 16384);
            Object m11815Q102 = gp0Var4.m11815Q();
            if (m11832f2) {
            }
            C2303f4 c2303f42 = new C2303f4(1);
            c2303f42.f17708i = monetizationViewModel3;
            c2303f42.f17707e = function03;
            c2303f42.f17709v = m1665b4;
            VarHandle.storeStoreFence();
            gp0Var4.m11851o0(c2303f42);
            obj4 = c2303f42;
            i4 = 0;
            Function0 function0102 = function04;
            MonetizationViewModel monetizationViewModel42 = monetizationViewModel3;
            AccountComposable(AccountScreen$lambda$04, c0253g0, AccountScreen$lambda$102, AccountScreen$lambda$112, AccountScreen$lambda$122, function0102, function05, function092, (Function0) obj4, gp0Var4, 14155824, 0);
            gp0 gp0Var52 = gp0Var4;
            if (AccountScreen$lambda$2(m1665b3)) {
            }
            gp0Var2.m11854q(z4);
            if (AccountScreen$lambda$4(uy3Var2)) {
            }
            i7 = i14;
            accountViewModel2 = accountViewModel5;
            i8 = 4;
            gp0Var2.m11831e0(-589146867);
            gp0Var2.m11854q(false);
            gp0Var3 = gp0Var2;
            if (AccountScreen$lambda$7(uy3Var6)) {
            }
            monetizationViewModel2 = monetizationViewModel42;
            gp0Var = gp0Var3;
        } else {
            i4 = 0;
            gp0Var4.m11820Y();
            accountViewModel2 = accountViewModel;
            monetizationViewModel2 = monetizationViewModel;
            gp0Var = gp0Var4;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2431h6 c2431h6 = new C2431h6(i4);
            c2431h6.f20193B = accountViewModel2;
            c2431h6.f20194L = monetizationViewModel2;
            c2431h6.f20196e = function0;
            c2431h6.f20197i = function02;
            c2431h6.f20198v = function03;
            c2431h6.f20199w = i;
            c2431h6.f20192A = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2431h6;
        }
    }

    private static final C0671c6 AccountScreen$lambda$0(zt5 zt5Var) {
        return (C0671c6) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AccountScreen$lambda$1(zt5 zt5Var) {
        return (String) zt5Var.getValue();
    }

    private static final PlanState AccountScreen$lambda$10(zt5 zt5Var) {
        return (PlanState) zt5Var.getValue();
    }

    private static final PlanState AccountScreen$lambda$11(zt5 zt5Var) {
        return (PlanState) zt5Var.getValue();
    }

    private static final AccountStats AccountScreen$lambda$12(zt5 zt5Var) {
        return (AccountStats) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$16$0$0(Function0 function0, zt5 zt5Var) {
        if (!AccountScreen$lambda$2(zt5Var)) {
            function0.invoke();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$16$1$0(uy3 uy3Var) {
        AccountScreen$lambda$8(uy3Var, true);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$16$2$0(uy3 uy3Var) {
        AccountScreen$lambda$5(uy3Var, true);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$16$3$0(MonetizationViewModel monetizationViewModel, Function0 function0, zt5 zt5Var) {
        monetizationViewModel.onManagePlanTapped(AccountScreen$lambda$10(zt5Var));
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$16$6$0$0(rg5 rg5Var) {
        rg5Var.getClass();
        AbstractC0443f.m1526f("Signing out", rg5Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$17$0(uy3 uy3Var) {
        AccountScreen$lambda$5(uy3Var, false);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$18$0(AccountViewModel accountViewModel, uy3 uy3Var, String str, String str2) {
        str.getClass();
        str2.getClass();
        AccountScreen$lambda$5(uy3Var, false);
        accountViewModel.updateProfile(str, str2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$19$0(uy3 uy3Var) {
        AccountScreen$lambda$8(uy3Var, false);
        return Unit.f27308a;
    }

    private static final boolean AccountScreen$lambda$2(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$20$0(AccountViewModel accountViewModel, uy3 uy3Var) {
        AccountScreen$lambda$8(uy3Var, false);
        accountViewModel.deleteAllTranscripts();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountScreen$lambda$21(AccountViewModel accountViewModel, MonetizationViewModel monetizationViewModel, Function0 function0, Function0 function02, Function0 function03, int i, int i2, yo0 yo0Var, int i3) {
        AccountScreen(accountViewModel, monetizationViewModel, function0, function02, function03, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final boolean AccountScreen$lambda$4(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    private static final void AccountScreen$lambda$5(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    private static final boolean AccountScreen$lambda$7(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    private static final void AccountScreen$lambda$8(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    private static final void AccountStatsRow(AccountStats accountStats, yo0 yo0Var, int i) {
        int i2;
        String mantissa;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1374833266);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11832f(accountStats) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 0;
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            Locale locale = ((Configuration) gp0Var.m11840j(AbstractC0415g.f4836a)).getLocales().get(0);
            boolean m11828d = gp0Var.m11828d(accountStats.getTotalWords()) | gp0Var.m11832f(locale);
            Object m11815Q = gp0Var.m11815Q();
            if (m11828d || m11815Q == xo0.f42596a) {
                int totalWords = accountStats.getTotalWords();
                locale.getClass();
                m11815Q = NumberFormatExtensionKt.toCompactCount(totalWords, locale);
                gp0Var.m11851o0(m11815Q);
            }
            CompactCount compactCount = (CompactCount) m11815Q;
            int i4 = WhenMappings.$EnumSwitchMapping$0[compactCount.getScale().ordinal()];
            if (i4 == 1) {
                gp0Var.m11831e0(1635167830);
                gp0Var.m11854q(false);
                mantissa = compactCount.getMantissa();
            } else if (i4 == 2) {
                gp0Var.m11831e0(1635169205);
                mantissa = xe4.m20883v(C1966R.string.compact_count_thousands, new Object[]{compactCount.getMantissa()}, gp0Var);
                gp0Var.m11854q(false);
            } else {
                if (i4 != 3) {
                    throw xp5.m20986r(1635165903, gp0Var, false);
                }
                gp0Var.m11831e0(1635172500);
                mantissa = xe4.m20883v(C1966R.string.compact_count_millions, new Object[]{compactCount.getMantissa()}, gp0Var);
                gp0Var.m11854q(false);
            }
            StatsRowKt.StatsRow(C3246b.m14801j(xe4.m20880s(C1966R.plurals.account_stat_weeks, accountStats.getWeekStreak(), new Object[]{Integer.valueOf(accountStats.getWeekStreak())}, gp0Var), xe4.m20883v(C1966R.string.account_stat_words, new Object[]{mantissa}, gp0Var), xe4.m20883v(C1966R.string.account_stat_wpm, new Object[]{Integer.valueOf(accountStats.getWordsPerMinute())}, gp0Var)), null, gp0Var, 0, 2);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3707t6 c3707t6 = new C3707t6(i3);
            c3707t6.f38298i = accountStats;
            c3707t6.f38297e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3707t6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountStatsRow$lambda$1(AccountStats accountStats, int i, yo0 yo0Var, int i2) {
        AccountStatsRow(accountStats, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean, int] */
    private static final void ProfileCard(String str, String str2, String str3, String str4, PlanState planState, PlanState planState2, AccountStats accountStats, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        xu3 xu3Var;
        ?? r9;
        gp0 gp0Var2;
        gp0 gp0Var3;
        boolean z;
        gp0 gp0Var4;
        PlanState planState3 = planState;
        AccountStats accountStats2 = accountStats;
        Function0<Unit> function03 = function02;
        gp0 gp0Var5 = (gp0) yo0Var;
        gp0Var5.m11835g0(-2089722371);
        if ((i & 6) == 0) {
            i2 = (gp0Var5.m11832f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var5.m11832f(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var5.m11832f(str3) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gp0Var5.m11832f(str4) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gp0Var5.m11836h(planState3) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= gp0Var5.m11836h(planState2) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        if ((1572864 & i) == 0) {
            i2 |= gp0Var5.m11832f(accountStats2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= gp0Var5.m11836h(function0) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= gp0Var5.m11836h(function03) ? 67108864 : 33554432;
        }
        int i3 = i2;
        if (gp0Var5.m11817V(i3 & 1, (i3 & 38347923) != 38347922)) {
            xu3 xu3Var2 = xu3.f42743d;
            av3 m626e = AbstractC0119b.m626e(xu3Var2, 1.0f);
            long j = AccountCardBackground;
            e95 e95Var = AccountCardShape;
            av3 m482d = AbstractC0074e.m482d(nx3.m17278w(nx3.m17272q(m626e, j, e95Var), e95Var), false, null, null, function0, 15);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18208R = qa7.m18208R(m482d, dpSize.m22710getLargeD9Ej5fM(), dpSize.m22710getLargeD9Ej5fM());
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var5, 48);
            int hashCode = Long.hashCode(gp0Var5.f19555T);
            gj4 m11844l = gp0Var5.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var5, m18208R);
            vo0.f40536a.getClass();
            Function0 function04 = C0370d.f4407b;
            gp0Var5.m11839i0();
            if (gp0Var5.f19554S) {
                gp0Var5.m11842k(function04);
            } else {
                gp0Var5.m11857r0();
            }
            ha4.m12129z(gp0Var5, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var5, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var5, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var5, C0370d.f4416k);
            ha4.m12129z(gp0Var5, m1010d, C0370d.f4409d);
            UserAvatarKt.m22820UserAvatar1WOgKVk(str, str2, AvatarSize, AvatarColor, c86.m2902a(TypeKt.getH1MobileStyle(), wk0.f41513f, AvatarInitialsFontSize, b22.f7394N, null, 0L, 0L, null, 16777208), null, gp0Var5, (i3 & 14) | 3456 | (i3 & 112), 32);
            nf4.m16947b(gp0Var5, AbstractC0119b.m628g(xu3Var2, dpSize.m22714getMediumSmallD9Ej5fM()));
            h76.m12055d(str3, null, 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getAccountProfileNameStyle(), gp0Var5, (i3 >> 6) & 14, 0, 130046);
            nf4.m16947b(gp0Var5, AbstractC0119b.m628g(xu3Var2, dpSize.m22717getXxSmallD9Ej5fM()));
            h76.m12055d(str4, null, 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getNeutral500(), EmailFontSize, null, null, 0L, 0L, null, 16777212), gp0Var5, (i3 >> 9) & 14, 0, 130046);
            int i4 = i3 >> 12;
            int i5 = i4 & 14;
            gp0 gp0Var6 = gp0Var5;
            LegacyPlanPillKt.m22828LegacyPlanPill6a0pyJM(planState, planState2, 0.0f, gp0Var6, i4 & 126, 4);
            if (PlanHeaderVisibility.INSTANCE.showsMonetized(planState, planState2) && PlanLabelVisibility.INSTANCE.shows(planState)) {
                gp0Var6.m11831e0(1842690536);
                if (planState instanceof PlanState.PlanLoaded) {
                    gp0Var6.m11831e0(1842733285);
                    nf4.m16947b(gp0Var6, AbstractC0119b.m628g(xu3Var2, dpSize.m22715getSmallD9Ej5fM()));
                    h76.m12055d(xe4.m20883v(C1966R.string.account_plan_name, new Object[]{accountPlanName((PlanState.PlanLoaded) planState, gp0Var6, i5)}, gp0Var6), null, 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getPlanFeatureStyle(), gp0Var6, 0, 0, 130046);
                    gp0 gp0Var7 = gp0Var6;
                    z = false;
                    gp0Var7.m11854q(false);
                    planState3 = planState;
                    xu3Var = xu3Var2;
                    gp0Var4 = gp0Var7;
                } else {
                    z = false;
                    z = false;
                    if (planState instanceof PlanState.PlanError) {
                        gp0Var6.m11831e0(1843220698);
                        xu3Var = xu3Var2;
                        nf4.m16947b(gp0Var6, AbstractC0119b.m628g(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM()));
                        AccountPlanLabelComposableKt.AccountPlanLabelComposable(planState, null, PlanLabelSize.Compact, gp0Var6, i5 | 384, 2);
                        planState3 = planState;
                        gp0Var6.m11854q(false);
                        gp0Var4 = gp0Var6;
                    } else {
                        planState3 = planState;
                        xu3Var = xu3Var2;
                        if (!Intrinsics.m14858c(planState3, PlanState.PlanLoading.INSTANCE) && !Intrinsics.m14858c(planState3, PlanState.PlanHidden.INSTANCE)) {
                            throw xp5.m20986r(-79105702, gp0Var6, false);
                        }
                        gp0Var6.m11831e0(-79076917);
                        gp0Var6.m11854q(false);
                        gp0Var4 = gp0Var6;
                    }
                }
                gp0Var4.m11854q(z);
                gp0Var2 = gp0Var4;
                r9 = z;
            } else {
                planState3 = planState;
                xu3Var = xu3Var2;
                r9 = 0;
                gp0Var6.m11831e0(1843610523);
                gp0Var6.m11854q(false);
                gp0Var2 = gp0Var6;
            }
            accountStats2 = accountStats;
            if (accountStats2 != null) {
                gp0Var2.m11831e0(1843650017);
                nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                AccountStatsRow(accountStats2, gp0Var2, (i3 >> 18) & 14);
                gp0Var2.m11854q(r9);
            } else {
                gp0Var2.m11831e0(1843767259);
                gp0Var2.m11854q(r9);
            }
            Objects.checkIndex((int) r9, 3);
            if (planState3 != null && ((planState3 instanceof PlanState.PlanLoaded) || (planState3 instanceof PlanState.PlanError))) {
                gp0Var2.m11831e0(1844046135);
                nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
                yo0 yo0Var2 = gp0Var2;
                AccentButtonKt.AccentButton(xe4.m20884w(gp0Var2, C1966R.string.account_manage_plan), function02, null, null, false, null, yo0Var2, (i3 >> 21) & 112, 60);
                function03 = function02;
                gp0 gp0Var8 = yo0Var2;
                gp0Var8.m11854q(r9);
                gp0Var3 = gp0Var8;
            } else {
                function03 = function02;
                gp0Var2.m11831e0(1844265243);
                gp0Var2.m11854q(r9);
                gp0Var3 = gp0Var2;
            }
            gp0Var3.m11854q(true);
            gp0Var = gp0Var3;
        } else {
            gp0 gp0Var9 = gp0Var5;
            gp0Var9.m11820Y();
            gp0Var = gp0Var9;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3386l6 c3386l6 = new C3386l6();
            c3386l6.f29872d = str;
            c3386l6.f29873e = str2;
            c3386l6.f29874i = str3;
            c3386l6.f29875v = str4;
            c3386l6.f29876w = planState3;
            c3386l6.f29867A = planState2;
            c3386l6.f29868B = accountStats2;
            c3386l6.f29869L = function0;
            c3386l6.f29870M = function03;
            c3386l6.f29871N = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3386l6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileCard$lambda$1(String str, String str2, String str3, String str4, PlanState planState, PlanState planState2, AccountStats accountStats, Function0 function0, Function0 function02, int i, yo0 yo0Var, int i2) {
        ProfileCard(str, str2, str3, str4, planState, planState2, accountStats, function0, function02, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void SignOutConfirmationDialog(Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i) {
        int i2;
        Function0<Unit> function03;
        Function0<Unit> function04;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(320546282);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11836h(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function02) ? 32 : 16;
        }
        int i3 = 0;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            int i4 = i2 << 12;
            function03 = function0;
            function04 = function02;
            ConfirmationDialogKt.ConfirmationDialog("Sign out and delete transcripts?", ComposableSingletons$AccountScreenKt.INSTANCE.m22806getLambda$1848765163$ui(), "Sign Out", "Cancel", function03, function04, gp0Var, (57344 & i4) | 3510 | (i4 & 458752), 0);
        } else {
            function03 = function0;
            function04 = function02;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3620r6 c3620r6 = new C3620r6(i3);
            c3620r6.f36140e = function03;
            c3620r6.f36141i = function04;
            c3620r6.f36142v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3620r6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignOutConfirmationDialog$lambda$0(Function0 function0, Function0 function02, int i, yo0 yo0Var, int i2) {
        SignOutConfirmationDialog(function0, function02, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void SignOutConfirmationDialogPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(242371790);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C0007a6(16);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C0007a6(17);
                gp0Var.m11851o0(m11815Q2);
            }
            SignOutConfirmationDialog(function0, (Function0) m11815Q2, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(6);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignOutConfirmationDialogPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        SignOutConfirmationDialogPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final String accountPlanName(PlanState.PlanLoaded planLoaded, yo0 yo0Var, int i) {
        switch (WhenMappings.$EnumSwitchMapping$1[PlanDisplayNameKt.getFamily(planLoaded.getPlanType()).ordinal()]) {
            case 1:
                gp0 gp0Var = (gp0) yo0Var;
                gp0Var.m11831e0(2033206992);
                String m20884w = xe4.m20884w(gp0Var, Intrinsics.m14858c(planLoaded.getTier(), PaymentRepository.TIER_BUSINESS) ? C1966R.string.account_plan_name_growth : C1966R.string.account_plan_name_enterprise);
                gp0Var.m11854q(false);
                return m20884w;
            case 2:
                gp0 gp0Var2 = (gp0) yo0Var;
                gp0Var2.m11831e0(2033214230);
                String m20884w2 = xe4.m20884w(gp0Var2, C1966R.string.account_plan_name_student);
                gp0Var2.m11854q(false);
                return m20884w2;
            case 3:
            case 4:
                gp0 gp0Var3 = (gp0) yo0Var;
                gp0Var3.m11831e0(2033217183);
                String m20884w3 = xe4.m20884w(gp0Var3, planLoaded.isTrialing() ? C1966R.string.account_plan_name_pro_trial : C1966R.string.account_plan_name_pro);
                gp0Var3.m11854q(false);
                return m20884w3;
            case 5:
            case 6:
                gp0 gp0Var4 = (gp0) yo0Var;
                gp0Var4.m11831e0(2033222600);
                gp0Var4.m11854q(false);
                return planLoaded.getPlan();
            default:
                throw xp5.m20986r(2033205521, (gp0) yo0Var, false);
        }
    }
}

// ===== FILE: com/wispr/p010ui/account/AccountStats.java =====
package com.wispr.p010ui.account;

import kotlin.Metadata;
import p000.db0;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tÊ\u0001\u0002\b\u0017¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/ui/account/AccountStats;", "", "weekStreak", "", "totalWords", "wordsPerMinute", "<init>", "(III)V", "getWeekStreak", "()I", "getTotalWords", "getWordsPerMinute", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "ui", "Landroidx/compose/runtime/Immutable;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AccountStats {
    public static final int $stable = 0;
    private final int totalWords;
    private final int weekStreak;
    private final int wordsPerMinute;

    public AccountStats(int i, int i2, int i3) {
        this.weekStreak = i;
        this.totalWords = i2;
        this.wordsPerMinute = i3;
    }

    public static /* synthetic */ AccountStats copy$default(AccountStats accountStats, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = accountStats.weekStreak;
        }
        if ((i4 & 2) != 0) {
            i2 = accountStats.totalWords;
        }
        if ((i4 & 4) != 0) {
            i3 = accountStats.wordsPerMinute;
        }
        return accountStats.copy(i, i2, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getWeekStreak() {
        return this.weekStreak;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTotalWords() {
        return this.totalWords;
    }

    /* renamed from: component3, reason: from getter */
    public final int getWordsPerMinute() {
        return this.wordsPerMinute;
    }

    public final AccountStats copy(int weekStreak, int totalWords, int wordsPerMinute) {
        return new AccountStats(weekStreak, totalWords, wordsPerMinute);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountStats)) {
            return false;
        }
        AccountStats accountStats = (AccountStats) other;
        return this.weekStreak == accountStats.weekStreak && this.totalWords == accountStats.totalWords && this.wordsPerMinute == accountStats.wordsPerMinute;
    }

    public final int getTotalWords() {
        return this.totalWords;
    }

    public final int getWeekStreak() {
        return this.weekStreak;
    }

    public final int getWordsPerMinute() {
        return this.wordsPerMinute;
    }

    public int hashCode() {
        return Integer.hashCode(this.wordsPerMinute) + sx2.m19169a(this.totalWords, Integer.hashCode(this.weekStreak) * 31, 31);
    }

    public String toString() {
        int i = this.weekStreak;
        int i2 = this.totalWords;
        return db0.m9163m(sx2.m19192x("AccountStats(weekStreak=", i, i2, ", totalWords=", ", wordsPerMinute="), this.wordsPerMinute, ")");
    }
}

// ===== FILE: com/wispr/p010ui/account/AccountViewModel$accountStats$1.java =====
package com.wispr.p010ui.account;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.gn3;
import p000.nv0;
import p000.sz0;
import p000.w52;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/ui/account/AccountStats;", "fetched", "", "weekStreak", "", "totalWords", "wordsPerMinute", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.account.AccountViewModel$accountStats$1", m19201f = "AccountViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AccountViewModel$accountStats$1 extends SuspendLambda implements w52 {

    /* renamed from: d */
    public /* synthetic */ boolean f13859d;

    /* renamed from: e */
    public /* synthetic */ int f13860e;

    /* renamed from: i */
    public /* synthetic */ int f13861i;

    /* renamed from: v */
    public /* synthetic */ float f13862v;

    @Override // p000.w52
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int intValue = ((Number) obj2).intValue();
        int intValue2 = ((Number) obj3).intValue();
        float floatValue = ((Number) obj4).floatValue();
        AccountViewModel$accountStats$1 accountViewModel$accountStats$1 = new AccountViewModel$accountStats$1(5, (nv0) obj5);
        accountViewModel$accountStats$1.f13859d = booleanValue;
        accountViewModel$accountStats$1.f13860e = intValue;
        accountViewModel$accountStats$1.f13861i = intValue2;
        accountViewModel$accountStats$1.f13862v = floatValue;
        return accountViewModel$accountStats$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.f13859d;
        int i = this.f13860e;
        int i2 = this.f13861i;
        float f = this.f13862v;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        if (z) {
            return new AccountStats(i, i2, gn3.m11743b(f));
        }
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/account/AccountViewModel$deleteAllTranscripts$1.java =====
package com.wispr.p010ui.account;

import com.wispr.transcription.TranscribeRepository;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.account.AccountViewModel$deleteAllTranscripts$1", m19201f = "AccountViewModel.kt", m19202l = {120, 122}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AccountViewModel$deleteAllTranscripts$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13863d;

    /* renamed from: e */
    public final /* synthetic */ AccountViewModel f13864e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountViewModel$deleteAllTranscripts$1(AccountViewModel accountViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13864e = accountViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AccountViewModel$deleteAllTranscripts$1(this.f13864e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AccountViewModel$deleteAllTranscripts$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
    
        if (r7.emit(r1, r6) == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        if (com.wispr.transcription.TranscribeRepository.deleteAllTranscriptionHistory$default(r7, false, r6, 1, null) == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableSharedFlow mutableSharedFlow;
        MutableStateFlow mutableStateFlow3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13863d;
        AccountViewModel accountViewModel = this.f13864e;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                mutableStateFlow2 = accountViewModel._isSigningOut;
                mutableStateFlow2.setValue(Boolean.TRUE);
                TranscribeRepository transcribeRepository = accountViewModel.transcribeRepository;
                this.f13863d = 1;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    mutableStateFlow3 = accountViewModel._isSigningOut;
                    mutableStateFlow3.setValue(Boolean.FALSE);
                    return Unit.f27308a;
                }
                AbstractC3244b.m14748b(obj);
            }
            mutableSharedFlow = accountViewModel._signOutEvent;
            Unit unit = Unit.f27308a;
            this.f13863d = 2;
        } catch (Throwable th) {
            mutableStateFlow = accountViewModel._isSigningOut;
            mutableStateFlow.setValue(Boolean.FALSE);
            throw th;
        }
    }
}

// ===== FILE: com/wispr/p010ui/account/AccountViewModel$updateProfile$1.java =====
package com.wispr.p010ui.account;

import com.wispr.auth.AuthenticatorRepository;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.account.AccountViewModel$updateProfile$1", m19201f = "AccountViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_HAWAIIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AccountViewModel$updateProfile$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13865d;

    /* renamed from: e */
    public final /* synthetic */ AccountViewModel f13866e;

    /* renamed from: i */
    public final /* synthetic */ String f13867i;

    /* renamed from: v */
    public final /* synthetic */ String f13868v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountViewModel$updateProfile$1(AccountViewModel accountViewModel, String str, String str2, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13866e = accountViewModel;
        this.f13867i = str;
        this.f13868v = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AccountViewModel$updateProfile$1(this.f13866e, this.f13867i, this.f13868v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AccountViewModel$updateProfile$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13865d;
        AccountViewModel accountViewModel = this.f13866e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutableStateFlow = accountViewModel._isUpdating;
            mutableStateFlow.setValue(Boolean.TRUE);
            mutableStateFlow2 = accountViewModel._error;
            mutableStateFlow2.setValue(null);
            AuthenticatorRepository authenticatorRepository = accountViewModel.authenticatorRepository;
            this.f13865d = 1;
            obj = authenticatorRepository.m5139n1(this.f13867i, this.f13868v, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            mutableStateFlow4 = accountViewModel._error;
            mutableStateFlow4.setValue("Failed to update profile. Please try again.");
        }
        mutableStateFlow3 = accountViewModel._isUpdating;
        mutableStateFlow3.setValue(Boolean.FALSE);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/account/AccountViewModel.java =====
package com.wispr.p010ui.account;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.auth.UserMetadata;
import com.wispr.flowapp.navigation.AppNavViewModel;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.PlanState;
import com.wispr.transcription.TranscribeRepository;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import p000.C0671c6;
import p000.C3821w6;
import p000.dp6;
import p000.fp6;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001f\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001cR\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u001d8\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b$\u0010!R\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001cR\u001f\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u001d8\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\"0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001cR\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0\u001d8\u0006¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b)\u0010!R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00120*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00120-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001d\u00103\u001a\b\u0012\u0004\u0012\u0002020\u001d8\u0006¢\u0006\f\n\u0004\b3\u0010\u001f\u001a\u0004\b4\u0010!R\u001d\u00105\u001a\b\u0012\u0004\u0012\u0002020\u001d8\u0006¢\u0006\f\n\u0004\b5\u0010\u001f\u001a\u0004\b6\u0010!R\u001f\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u001d8\u0006¢\u0006\f\n\u0004\b8\u0010\u001f\u001a\u0004\b9\u0010!¨\u0006:"}, m14736d2 = {"Lcom/wispr/ui/account/AccountViewModel;", "Ldp6;", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "Lcom/wispr/payment/repository/PaymentRepository;", "paymentRepository", "Lcom/wispr/transcription/TranscribeRepository;", "transcribeRepository", "<init>", "(Lcom/wispr/auth/AuthenticatorRepository;Lcom/wispr/payment/repository/PaymentRepository;Lcom/wispr/transcription/TranscribeRepository;)V", "Lcom/wispr/auth/UserMetadata;", "metadata", "Lc6;", "buildAccountInfo", "(Lcom/wispr/auth/UserMetadata;)Lc6;", "", "firstName", "lastName", "", "updateProfile", "(Ljava/lang/String;Ljava/lang/String;)V", "clearError", "()V", "deleteAllTranscripts", "Lcom/wispr/auth/AuthenticatorRepository;", "Lcom/wispr/transcription/TranscribeRepository;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_accountInfo", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "accountInfoStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getAccountInfoStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "", "_isUpdating", "isUpdating", "_error", AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT, "getError", "_isSigningOut", "isSigningOut", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_signOutEvent", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", "signOutEvent", "Lkotlinx/coroutines/flow/SharedFlow;", "getSignOutEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/wispr/payment/repository/PlanState;", "userPlanStateFlow", "getUserPlanStateFlow", "legacyPlanLabelStateFlow", "getLegacyPlanLabelStateFlow", "Lcom/wispr/ui/account/AccountStats;", "accountStats", "getAccountStats", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AccountViewModel extends dp6 {
    public static final int $stable = 8;
    private final MutableStateFlow<C0671c6> _accountInfo;
    private final MutableStateFlow<String> _error;
    private final MutableStateFlow<Boolean> _isSigningOut;
    private final MutableStateFlow<Boolean> _isUpdating;
    private final MutableSharedFlow<Unit> _signOutEvent;
    private final StateFlow<C0671c6> accountInfoStateFlow;
    private final StateFlow<AccountStats> accountStats;
    private final AuthenticatorRepository authenticatorRepository;
    private final StateFlow<String> error;
    private final StateFlow<Boolean> isSigningOut;
    private final StateFlow<Boolean> isUpdating;
    private final StateFlow<PlanState> legacyPlanLabelStateFlow;
    private final SharedFlow<Unit> signOutEvent;
    private final TranscribeRepository transcribeRepository;
    private final StateFlow<PlanState> userPlanStateFlow;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.account.AccountViewModel$1", m19201f = "AccountViewModel.kt", m19202l = {80}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.account.AccountViewModel$1 */
    public static final class C19741 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f13855d;

        public C19741(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return AccountViewModel.this.new C19741(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C19741) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f13855d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                AccountViewModel accountViewModel = AccountViewModel.this;
                StateFlow<UserMetadata> m5145t0 = accountViewModel.authenticatorRepository.m5145t0();
                C3821w6 c3821w6 = new C3821w6(0);
                c3821w6.f41010e = accountViewModel;
                VarHandle.storeStoreFence();
                this.f13855d = 1;
                if (m5145t0.collect(c3821w6, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            l61.m15835b();
            return null;
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.account.AccountViewModel$2", m19201f = "AccountViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_SANSKRIT_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.account.AccountViewModel$2 */
    public static final class C19752 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f13857d;

        public C19752(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return AccountViewModel.this.new C19752(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C19752) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f13857d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                TranscribeRepository transcribeRepository = AccountViewModel.this.transcribeRepository;
                this.f13857d = 1;
                if (transcribeRepository.ensureStatsFetched(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            return Unit.f27308a;
        }
    }

    public AccountViewModel(AuthenticatorRepository authenticatorRepository, PaymentRepository paymentRepository, TranscribeRepository transcribeRepository) {
        authenticatorRepository.getClass();
        paymentRepository.getClass();
        transcribeRepository.getClass();
        this.authenticatorRepository = authenticatorRepository;
        this.transcribeRepository = transcribeRepository;
        MutableStateFlow<C0671c6> m15518a = StateFlowKt.m15518a(null);
        this._accountInfo = m15518a;
        this.accountInfoStateFlow = FlowKt.m15459b(m15518a);
        Boolean bool = Boolean.FALSE;
        MutableStateFlow<Boolean> m15518a2 = StateFlowKt.m15518a(bool);
        this._isUpdating = m15518a2;
        this.isUpdating = FlowKt.m15459b(m15518a2);
        MutableStateFlow<String> m15518a3 = StateFlowKt.m15518a(null);
        this._error = m15518a3;
        this.error = FlowKt.m15459b(m15518a3);
        MutableStateFlow<Boolean> m15518a4 = StateFlowKt.m15518a(bool);
        this._isSigningOut = m15518a4;
        this.isSigningOut = FlowKt.m15459b(m15518a4);
        SharedFlowImpl m15509b = SharedFlowKt.m15509b(0, 0, null, 6);
        this._signOutEvent = m15509b;
        this.signOutEvent = FlowKt.m15458a(m15509b);
        this.userPlanStateFlow = paymentRepository.getUserPlanStateFlow();
        this.legacyPlanLabelStateFlow = paymentRepository.getLegacyPlanLabelStateFlow();
        this.accountStats = FlowKt.m15455G(FlowKt.m15465h(transcribeRepository.getStatsFetchedStateFlow(), transcribeRepository.getWeekStreakFlow(), transcribeRepository.getTotalWordCountFlow(), transcribeRepository.getWordsPerMinuteFlow(), new AccountViewModel$accountStats$1(5, null)), fp6.m11349a(this), SharingStarted.Companion.m15515a(2), null);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C19741(null), 3);
        BuildersKt.m15240d(fp6.m11349a(this), DefaultIoScheduler.f29260e, null, new C19752(null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C0671c6 buildAccountInfo(UserMetadata metadata) {
        String firstName = metadata.getFirstName();
        if (firstName == null) {
            firstName = AccountViewModelKt.justFirstName(metadata.getFullName());
        }
        String str = firstName;
        String lastName = metadata.getLastName();
        if (lastName == null) {
            lastName = AccountViewModelKt.justLastName(metadata.getFullName());
        }
        return new C0671c6(metadata.getFullName(), metadata.getEmail(), str, lastName, metadata.getAvatarUrl());
    }

    public final void clearError() {
        this._error.setValue(null);
    }

    public final void deleteAllTranscripts() {
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new AccountViewModel$deleteAllTranscripts$1(this, null), 3);
    }

    public final StateFlow<C0671c6> getAccountInfoStateFlow() {
        return this.accountInfoStateFlow;
    }

    public final StateFlow<AccountStats> getAccountStats() {
        return this.accountStats;
    }

    public final StateFlow<String> getError() {
        return this.error;
    }

    public final StateFlow<PlanState> getLegacyPlanLabelStateFlow() {
        return this.legacyPlanLabelStateFlow;
    }

    public final SharedFlow<Unit> getSignOutEvent() {
        return this.signOutEvent;
    }

    public final StateFlow<PlanState> getUserPlanStateFlow() {
        return this.userPlanStateFlow;
    }

    public final StateFlow<Boolean> isSigningOut() {
        return this.isSigningOut;
    }

    public final StateFlow<Boolean> isUpdating() {
        return this.isUpdating;
    }

    public final void updateProfile(String firstName, String lastName) {
        firstName.getClass();
        lastName.getClass();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new AccountViewModel$updateProfile$1(this, firstName, lastName, null), 3);
    }
}

// ===== FILE: com/wispr/p010ui/account/AccountViewModelKt.java =====
package com.wispr.p010ui.account;

import java.util.List;
import kotlin.Metadata;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0002\u001a\f\u0010\u0002\u001a\u00020\u0001*\u00020\u0001H\u0002¨\u0006\u0003"}, m14736d2 = {"justFirstName", "", "justLastName", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AccountViewModelKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String justFirstName(String str) {
        String obj = StringsKt.m15189h0(str).toString();
        return obj.length() == 0 ? "" : (String) new Regex("\\s+").m15160g(obj).get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String justLastName(String str) {
        String obj = StringsKt.m15189h0(str).toString();
        if (obj.length() == 0) {
            return "";
        }
        List m15160g = new Regex("\\s+").m15160g(obj);
        return m15160g.size() > 1 ? (String) m15160g.get(1) : "";
    }
}

// ===== FILE: com/wispr/p010ui/account/AccountViewModel_Factory.java =====
package com.wispr.p010ui.account;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.transcription.TranscribeRepository;
import p000.xw4;

/* loaded from: classes3.dex */
public final class AccountViewModel_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 paymentRepositoryProvider;
    private final xw4 transcribeRepositoryProvider;

    private AccountViewModel_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        this.authenticatorRepositoryProvider = xw4Var;
        this.paymentRepositoryProvider = xw4Var2;
        this.transcribeRepositoryProvider = xw4Var3;
    }

    public static AccountViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        return new AccountViewModel_Factory(xw4Var, xw4Var2, xw4Var3);
    }

    public static AccountViewModel newInstance(AuthenticatorRepository authenticatorRepository, PaymentRepository paymentRepository, TranscribeRepository transcribeRepository) {
        return new AccountViewModel(authenticatorRepository, paymentRepository, transcribeRepository);
    }

    @Override // p000.yw4
    public AccountViewModel get() {
        return newInstance((AuthenticatorRepository) this.authenticatorRepositoryProvider.get(), (PaymentRepository) this.paymentRepositoryProvider.get(), (TranscribeRepository) this.transcribeRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/account/AccountViewModel_HiltModules.java =====
package com.wispr.p010ui.account;

import p000.dp6;

/* loaded from: classes3.dex */
public final class AccountViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(AccountViewModel accountViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private AccountViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/account/AccountViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.p010ui.account;

/* loaded from: classes3.dex */
public final class AccountViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static AccountViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.account.AccountViewModel";
}

// ===== FILE: com/wispr/p010ui/account/AccountViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.account;

import com.wispr.p010ui.account.AccountViewModel_HiltModules;
import p000.AbstractC3858x6;
import p000.xw4;

/* loaded from: classes3.dex */
public final class AccountViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static AccountViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return AbstractC3858x6.f42108a;
    }

    public static boolean provide() {
        return AccountViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/account/AccountViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.p010ui.account;

/* loaded from: classes3.dex */
public final class AccountViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static AccountViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.account.AccountViewModel";
}

// ===== FILE: com/wispr/p010ui/account/ComposableSingletons$AccountScreenKt.java =====
package com.wispr.p010ui.account;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ColorKt;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.extension.WindowGuardsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.C3601qo;
import p000.a36;
import p000.c86;
import p000.gp0;
import p000.h76;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$AccountScreenKt {
    public static final ComposableSingletons$AccountScreenKt INSTANCE = new ComposableSingletons$AccountScreenKt();

    /* renamed from: lambda$-1896767059, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f44995lambda$1896767059 = new C0303a(false, -1896767059, new C3601qo(9));

    /* renamed from: lambda$-1848765163, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f44994lambda$1848765163 = new C0303a(false, -1848765163, new C3601qo(10));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1848765163$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            WindowGuardsKt.ObscuredTouchFilter(gp0Var, 0);
            h76.m12055d("Signing out will remove all transcripts stored in this device.", null, 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getNeutral500(), 0L, null, null, 0L, 0L, null, 16777214), gp0Var, 6, 0, 130046);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1896767059$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("Account", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getScreenTitleStyle(), gp0Var, 6, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1848765163$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22806getLambda$1848765163$ui() {
        return f44994lambda$1848765163;
    }

    /* renamed from: getLambda$-1896767059$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22807getLambda$1896767059$ui() {
        return f44995lambda$1896767059;
    }
}

// ===== FILE: com/wispr/p010ui/account/ComposableSingletons$EditProfileDialogKt.java =====
package com.wispr.p010ui.account;

import androidx.compose.runtime.internal.C0303a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.C3582q5;
import p000.gp0;
import p000.h76;
import p000.o95;
import p000.u52;
import p000.xn0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$EditProfileDialogKt {
    public static final ComposableSingletons$EditProfileDialogKt INSTANCE = new ComposableSingletons$EditProfileDialogKt();

    /* renamed from: lambda$-931837744, reason: not valid java name */
    private static u52 f44998lambda$931837744 = new C0303a(false, -931837744, new C3582q5(14));
    private static u52 lambda$667311314 = new C0303a(false, 667311314, new C3582q5(15));

    /* renamed from: lambda$-1746568361, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f44996lambda$1746568361 = new C0303a(false, -1746568361, new xn0(8));

    /* renamed from: lambda$-319648792, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f44997lambda$319648792 = new C0303a(false, -319648792, new xn0(9));
    private static Function2<yo0, Integer, Unit> lambda$2010787039 = new C0303a(false, 2010787039, new xn0(10));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2010787039$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("Last name", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262142);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_667311314$lambda$0(o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d("Cancel", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262142);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1746568361$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("Edit Profile", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262142);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__319648792$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("First name", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262142);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__931837744$lambda$0(o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d("Save", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262142);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1746568361$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22808getLambda$1746568361$ui() {
        return f44996lambda$1746568361;
    }

    /* renamed from: getLambda$-319648792$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22809getLambda$319648792$ui() {
        return f44997lambda$319648792;
    }

    /* renamed from: getLambda$-931837744$ui, reason: not valid java name */
    public final u52 m22810getLambda$931837744$ui() {
        return f44998lambda$931837744;
    }

    public final Function2<yo0, Integer, Unit> getLambda$2010787039$ui() {
        return lambda$2010787039;
    }

    public final u52 getLambda$667311314$ui() {
        return lambda$667311314;
    }
}

// ===== FILE: com/wispr/p010ui/account/EditProfileDialogKt$EditProfileDialog$1$1.java =====
package com.wispr.p010ui.account;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.g02;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.account.EditProfileDialogKt$EditProfileDialog$1$1", m19201f = "EditProfileDialog.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class EditProfileDialogKt$EditProfileDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ g02 f13869d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditProfileDialogKt$EditProfileDialog$1$1(g02 g02Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13869d = g02Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new EditProfileDialogKt$EditProfileDialog$1$1(this.f13869d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EditProfileDialogKt$EditProfileDialog$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        g02.m11505a(this.f13869d);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/account/EditProfileDialogKt.java =====
package com.wispr.p010ui.account;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.material3.AbstractC0242b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.DpSize;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.accessibility.OwnAppBubblePolicyKt;
import com.wispr.p010ui.extension.WindowGuardsKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import p000.AbstractC3839wo;
import p000.C2303f4;
import p000.C2477ig;
import p000.C3504oa;
import p000.C3638rf;
import p000.C3856x4;
import p000.av3;
import p000.c80;
import p000.dn3;
import p000.ec4;
import p000.fl0;
import p000.fp2;
import p000.g02;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.i13;
import p000.io0;
import p000.jj1;
import p000.kj1;
import p000.nf4;
import p000.nx3;
import p000.ol0;
import p000.q13;
import p000.ql0;
import p000.qy0;
import p000.r13;
import p000.re0;
import p000.t05;
import p000.t13;
import p000.tf6;
import p000.tj1;
import p000.uy0;
import p000.uy3;
import p000.vb4;
import p000.vo0;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001aG\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e²\u0006\u000e\u0010\f\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\r\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"", "firstName", "lastName", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function2;", "onSave", "EditProfileDialog", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lyo0;I)V", "EditProfileDialogPreview", "(Lyo0;I)V", "editedFirstName", "editedLastName", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class EditProfileDialogKt {
    public static final void EditProfileDialog(String str, String str2, Function0<Unit> function0, Function2<? super String, ? super String, Unit> function2, yo0 yo0Var, int i) {
        int i2;
        str.getClass();
        str2.getClass();
        function0.getClass();
        function2.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1528825655);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11832f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11832f(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11836h(function0) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gp0Var.m11836h(function2) ? 2048 : 1024;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 1171) != 1170)) {
            OwnAppBubblePolicyKt.AllowOwnAppBubble(gp0Var, 0);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = AbstractC0302h.m985g(str);
                gp0Var.m11851o0(m11815Q);
            }
            uy3 uy3Var = (uy3) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = AbstractC0302h.m985g(str2);
                gp0Var.m11851o0(m11815Q2);
            }
            uy3 uy3Var2 = (uy3) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new g02();
                gp0Var.m11851o0(m11815Q3);
            }
            g02 g02Var = (g02) m11815Q3;
            boolean m15169N = true ^ StringsKt.m15169N(EditProfileDialog$lambda$1(uy3Var));
            Unit unit = Unit.f27308a;
            Object m11815Q4 = gp0Var.m11815Q();
            if (m11815Q4 == tf6Var) {
                m11815Q4 = new EditProfileDialogKt$EditProfileDialog$1$1(g02Var, null);
                gp0Var.m11851o0(m11815Q4);
            }
            tj1.m19490d(gp0Var, unit, (Function2) m11815Q4);
            fl0 m18679r = re0.m18679r((Context) gp0Var.m11840j(AbstractC0415g.f4837b));
            jj1 jj1Var = new jj1();
            jj1Var.f25805d = function0;
            jj1Var.f25806e = function2;
            jj1Var.f25807i = m15169N;
            jj1Var.f25808v = uy3Var;
            jj1Var.f25809w = uy3Var2;
            jj1Var.f25804A = g02Var;
            VarHandle.storeStoreFence();
            dn3.m9563b(m18679r, null, null, i13.m12497E(-1660726005, jj1Var, gp0Var), gp0Var, 3072, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3504oa c3504oa = new C3504oa(i3);
            c3504oa.f33177w = str;
            c3504oa.f33172A = str2;
            c3504oa.f33176v = function0;
            c3504oa.f33174e = function2;
            c3504oa.f33175i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3504oa;
        }
    }

    private static final String EditProfileDialog$lambda$1(uy3 uy3Var) {
        return (String) uy3Var.getValue();
    }

    private static final String EditProfileDialog$lambda$4(uy3 uy3Var) {
        return (String) uy3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditProfileDialog$lambda$8(Function0 function0, Function2 function2, boolean z, uy3 uy3Var, uy3 uy3Var2, g02 g02Var, yo0 yo0Var, int i) {
        int i2 = 0;
        int i3 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            c80 c80Var = new c80(i3);
            c80Var.f8515v = function2;
            c80Var.f8513e = z;
            c80Var.f8514i = uy3Var;
            c80Var.f8516w = uy3Var2;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(-649899181, c80Var, gp0Var);
            C3856x4 c3856x4 = new C3856x4(3);
            c3856x4.f42049e = function0;
            VarHandle.storeStoreFence();
            C0303a m12497E2 = i13.m12497E(949249877, c3856x4, gp0Var);
            Function2<yo0, Integer, Unit> m22808getLambda$1746568361$ui = ComposableSingletons$EditProfileDialogKt.INSTANCE.m22808getLambda$1746568361$ui();
            kj1 kj1Var = new kj1(i2);
            kj1Var.f27066v = g02Var;
            kj1Var.f27064e = z;
            kj1Var.f27067w = function2;
            kj1Var.f27065i = uy3Var;
            kj1Var.f27062A = uy3Var2;
            VarHandle.storeStoreFence();
            nx3.m17245a(function0, m12497E, null, m12497E2, null, m22808getLambda$1746568361$ui, i13.m12497E(-946993832, kj1Var, gp0Var), null, 0L, 0L, 0L, 0L, null, gp0Var, 1772592, 16276);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        if (r1 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit EditProfileDialog$lambda$8$0(Function2 function2, boolean z, uy3 uy3Var, uy3 uy3Var2, yo0 yo0Var, int i) {
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            boolean m11832f = gp0Var.m11832f(function2);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C2303f4 c2303f4 = new C2303f4(14);
            c2303f4.f17708i = function2;
            c2303f4.f17709v = uy3Var;
            c2303f4.f17707e = uy3Var2;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2303f4);
            obj = c2303f4;
            AbstractC0242b.m855i((Function0) obj, null, z, null, null, null, ComposableSingletons$EditProfileDialogKt.INSTANCE.m22810getLambda$931837744$ui(), gp0Var, WordLimitSheetLaunch.FLAGS, 506);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditProfileDialog$lambda$8$0$0$0(Function2 function2, uy3 uy3Var, uy3 uy3Var2) {
        function2.invoke(StringsKt.m15189h0(EditProfileDialog$lambda$1(uy3Var)).toString(), StringsKt.m15189h0(EditProfileDialog$lambda$4(uy3Var2)).toString());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditProfileDialog$lambda$8$1(Function0 function0, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            AbstractC0242b.m855i(function0, null, false, null, null, null, ComposableSingletons$EditProfileDialogKt.INSTANCE.getLambda$667311314$ui(), gp0Var, WordLimitSheetLaunch.FLAGS, 510);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0112, code lost:
    
        if (r6 == r5) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit EditProfileDialog$lambda$8$2(g02 g02Var, boolean z, Function2 function2, uy3 uy3Var, uy3 uy3Var2, yo0 yo0Var, int i) {
        tf6 tf6Var;
        Object obj;
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            WindowGuardsKt.ObscuredTouchFilter(gp0Var, 0);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            xu3 xu3Var = xu3.f42743d;
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3Var);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            av3 m11344y = fp2.m11344y(AbstractC0119b.m626e(xu3Var, 1.0f), g02Var);
            String EditProfileDialog$lambda$1 = EditProfileDialog$lambda$1(uy3Var);
            int i3 = 118;
            t13 t13Var = new t13(i2, 6, i3);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var2 = xo0.f42596a;
            Object obj2 = m11815Q;
            if (m11815Q == tf6Var2) {
                C2477ig c2477ig = new C2477ig(8);
                c2477ig.f21557e = uy3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2477ig);
                obj2 = c2477ig;
            }
            ComposableSingletons$EditProfileDialogKt composableSingletons$EditProfileDialogKt = ComposableSingletons$EditProfileDialogKt.INSTANCE;
            vb4.m20016a(EditProfileDialog$lambda$1, (Function1) obj2, m11344y, false, null, composableSingletons$EditProfileDialogKt.m22809getLambda$319648792$ui(), null, null, false, null, t13Var, null, true, 0, 0, null, null, gp0Var, 1572912, 12779520, 8224696);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, DpSize.INSTANCE.m22715getSmallD9Ej5fM()));
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            String EditProfileDialog$lambda$4 = EditProfileDialog$lambda$4(uy3Var2);
            t13 t13Var2 = new t13(i2, 7, i3);
            boolean m11834g = gp0Var.m11834g(z) | gp0Var.m11832f(function2);
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11834g) {
                tf6Var = tf6Var2;
            } else {
                tf6Var = tf6Var2;
                obj = m11815Q2;
            }
            C3638rf c3638rf = new C3638rf(1);
            c3638rf.f36462e = z;
            c3638rf.f36463i = function2;
            c3638rf.f36464v = uy3Var;
            c3638rf.f36465w = uy3Var2;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3638rf);
            obj = c3638rf;
            r13 r13Var = new r13((Function1) obj, null, 62);
            Object m11815Q3 = gp0Var.m11815Q();
            Object obj3 = m11815Q3;
            if (m11815Q3 == tf6Var) {
                C2477ig c2477ig2 = new C2477ig(9);
                c2477ig2.f21557e = uy3Var2;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2477ig2);
                obj3 = c2477ig2;
            }
            vb4.m20016a(EditProfileDialog$lambda$4, (Function1) obj3, m626e, false, null, composableSingletons$EditProfileDialogKt.getLambda$2010787039$ui(), null, null, false, null, t13Var2, r13Var, true, 0, 0, null, null, gp0Var, 1573296, 12779520, 8159160);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditProfileDialog$lambda$8$2$0$0$0(uy3 uy3Var, String str) {
        str.getClass();
        uy3Var.setValue(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditProfileDialog$lambda$8$2$0$1$0(boolean z, Function2 function2, uy3 uy3Var, uy3 uy3Var2, q13 q13Var) {
        q13Var.getClass();
        if (z) {
            function2.invoke(StringsKt.m15189h0(EditProfileDialog$lambda$1(uy3Var)).toString(), StringsKt.m15189h0(EditProfileDialog$lambda$4(uy3Var2)).toString());
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditProfileDialog$lambda$8$2$0$2$0(uy3 uy3Var, String str) {
        str.getClass();
        uy3Var.setValue(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditProfileDialog$lambda$9(String str, String str2, Function0 function0, Function2 function2, int i, yo0 yo0Var, int i2) {
        EditProfileDialog(str, str2, function0, function2, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void EditProfileDialogPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1940228345);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qy0(25);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new io0(14);
                gp0Var.m11851o0(m11815Q2);
            }
            EditProfileDialog("John", "Doe", function0, (Function2) m11815Q2, gp0Var, 3510);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(23);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditProfileDialogPreview$lambda$1$0(String str, String str2) {
        str.getClass();
        str2.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditProfileDialogPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        EditProfileDialogPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}
