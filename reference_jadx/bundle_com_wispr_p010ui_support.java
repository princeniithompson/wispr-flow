
// ===== FILE: com/wispr/p010ui/support/C2196x1c46ce10.java =====
package com.wispr.p010ui.support;

/* renamed from: com.wispr.ui.support.SupportSubmissionOutcomeViewModel_HiltModules_BindsModule_Binds_LazyMapKey */
/* loaded from: classes3.dex */
public final class C2196x1c46ce10 {
    static SupportSubmissionOutcomeViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.support.SupportSubmissionOutcomeViewModel";
}

// ===== FILE: com/wispr/p010ui/support/C2197x6880c2f0.java =====
package com.wispr.p010ui.support;

import com.wispr.p010ui.support.SupportSubmissionOutcomeViewModel_HiltModules;
import p000.tz5;
import p000.xw4;

/* renamed from: com.wispr.ui.support.SupportSubmissionOutcomeViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes3.dex */
public final class C2197x6880c2f0 implements xw4 {
    public static C2197x6880c2f0 create() {
        return tz5.f39037a;
    }

    public static boolean provide() {
        return SupportSubmissionOutcomeViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/support/C2198x7b5004bc.java =====
package com.wispr.p010ui.support;

/* renamed from: com.wispr.ui.support.SupportSubmissionOutcomeViewModel_HiltModules_KeyModule_Provide_LazyMapKey */
/* loaded from: classes3.dex */
public final class C2198x7b5004bc {
    static SupportSubmissionOutcomeViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.support.SupportSubmissionOutcomeViewModel";
}

// ===== FILE: com/wispr/p010ui/support/SupportSubmissionOutcomeHostKt$SupportSubmissionOutcomeHost$1$1.java =====
package com.wispr.p010ui.support;

import android.content.Context;
import android.os.SystemClock;
import android.widget.Toast;
import com.wispr.support.submission.PendingSupportOutcome;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.support.SupportSubmissionOutcomeHostKt$SupportSubmissionOutcomeHost$1$1", m19201f = "SupportSubmissionOutcomeHost.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupportSubmissionOutcomeHostKt$SupportSubmissionOutcomeHost$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ PendingSupportOutcome f14995d;

    /* renamed from: e */
    public final /* synthetic */ SupportSubmissionOutcomeViewModel f14996e;

    /* renamed from: i */
    public final /* synthetic */ Context f14997i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportSubmissionOutcomeHostKt$SupportSubmissionOutcomeHost$1$1(PendingSupportOutcome pendingSupportOutcome, SupportSubmissionOutcomeViewModel supportSubmissionOutcomeViewModel, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14995d = pendingSupportOutcome;
        this.f14996e = supportSubmissionOutcomeViewModel;
        this.f14997i = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new SupportSubmissionOutcomeHostKt$SupportSubmissionOutcomeHost$1$1(this.f14995d, this.f14996e, this.f14997i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SupportSubmissionOutcomeHostKt$SupportSubmissionOutcomeHost$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int messageRes;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        PendingSupportOutcome pendingSupportOutcome = this.f14995d;
        if (pendingSupportOutcome == null) {
            return Unit.f27308a;
        }
        this.f14996e.consume(pendingSupportOutcome.getSequence());
        if (pendingSupportOutcome.shouldAnnounce(SystemClock.elapsedRealtime())) {
            messageRes = SupportSubmissionOutcomeHostKt.messageRes(pendingSupportOutcome.getOutcome());
            Context context = this.f14997i;
            Toast.makeText(context, context.getString(messageRes), 0).show();
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/support/SupportSubmissionOutcomeHostKt.java =====
package com.wispr.p010ui.support;

import android.content.Context;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.lifecycle.compose.AbstractC0498a;
import com.wispr.p010ui.C1966R;
import com.wispr.support.submission.PendingSupportOutcome;
import com.wispr.support.submission.SupportSubmissionFailure;
import com.wispr.support.submission.SupportSubmissionId;
import com.wispr.support.submission.SupportSubmissionOutcome;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import p000.ae3;
import p000.ec4;
import p000.f35;
import p000.gp0;
import p000.ib2;
import p000.ls2;
import p000.mp6;
import p000.qc4;
import p000.ra0;
import p000.t05;
import p000.tj1;
import p000.uh3;
import p000.vw0;
import p000.xo0;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\f²\u0006\u0012\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\nX\u008a\u0084\u0002"}, m14736d2 = {"Lcom/wispr/ui/support/SupportSubmissionOutcomeViewModel;", "viewModel", "", "SupportSubmissionOutcomeHost", "(Lcom/wispr/ui/support/SupportSubmissionOutcomeViewModel;Lyo0;II)V", "Lcom/wispr/support/submission/SupportSubmissionOutcome;", "", "messageRes", "(Lcom/wispr/support/submission/SupportSubmissionOutcome;)I", "", "Lcom/wispr/support/submission/PendingSupportOutcome;", "pendingOutcomes", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SupportSubmissionOutcomeHostKt {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SupportSubmissionId.values().length];
            try {
                iArr[SupportSubmissionId.REPORT_ISSUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SupportSubmissionId.SHARE_FEEDBACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SupportSubmissionId.REPORT_TRANSCRIPTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SupportSubmissionFailure.values().length];
            try {
                iArr2[SupportSubmissionFailure.ATTACHMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SupportSubmissionFailure.TRANSCRIPT_SYNC.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[SupportSubmissionFailure.SUBMISSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final void SupportSubmissionOutcomeHost(SupportSubmissionOutcomeViewModel supportSubmissionOutcomeViewModel, yo0 yo0Var, int i, int i2) {
        int i3;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(698135316);
        if ((i & 6) == 0) {
            i3 = (((i2 & 1) == 0 && gp0Var.m11836h(supportSubmissionOutcomeViewModel)) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = 1;
        if (gp0Var.m11817V(i3 & 1, (i3 & 3) != 2)) {
            gp0Var.m11823a0();
            if ((i & 1) != 0 && !gp0Var.m11801C()) {
                gp0Var.m11820Y();
                int i5 = i2 & 1;
            } else if ((i2 & 1) != 0) {
                mp6 m19815a = uh3.m19815a(gp0Var);
                if (m19815a == null) {
                    ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                supportSubmissionOutcomeViewModel = (SupportSubmissionOutcomeViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(SupportSubmissionOutcomeViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var);
            }
            gp0Var.m11856r();
            Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
            PendingSupportOutcome pendingSupportOutcome = (PendingSupportOutcome) CollectionsKt.firstOrNull(SupportSubmissionOutcomeHost$lambda$0(AbstractC0498a.m1665b(supportSubmissionOutcomeViewModel.getPendingOutcomes(), gp0Var, 0)));
            Long valueOf = pendingSupportOutcome != null ? Long.valueOf(pendingSupportOutcome.getSequence()) : null;
            boolean m11836h = gp0Var.m11836h(pendingSupportOutcome) | gp0Var.m11836h(supportSubmissionOutcomeViewModel) | gp0Var.m11836h(context);
            Object m11815Q = gp0Var.m11815Q();
            if (m11836h || m11815Q == xo0.f42596a) {
                m11815Q = new SupportSubmissionOutcomeHostKt$SupportSubmissionOutcomeHost$1$1(pendingSupportOutcome, supportSubmissionOutcomeViewModel, context, null);
                gp0Var.m11851o0(m11815Q);
            }
            tj1.m19490d(gp0Var, valueOf, (Function2) m11815Q);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ae3 ae3Var = new ae3(i4);
            ae3Var.f424v = supportSubmissionOutcomeViewModel;
            ae3Var.f422e = i;
            ae3Var.f423i = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ae3Var;
        }
    }

    private static final List<PendingSupportOutcome> SupportSubmissionOutcomeHost$lambda$0(zt5 zt5Var) {
        return (List) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SupportSubmissionOutcomeHost$lambda$2(SupportSubmissionOutcomeViewModel supportSubmissionOutcomeViewModel, int i, int i2, yo0 yo0Var, int i3) {
        SupportSubmissionOutcomeHost(supportSubmissionOutcomeViewModel, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int messageRes(SupportSubmissionOutcome supportSubmissionOutcome) {
        Objects.checkIndex(0, 3);
        if (supportSubmissionOutcome != null) {
            if (supportSubmissionOutcome instanceof SupportSubmissionOutcome.Succeeded) {
                int i = WhenMappings.$EnumSwitchMapping$0[((SupportSubmissionOutcome.Succeeded) supportSubmissionOutcome).getId().ordinal()];
                if (i == 1) {
                    return C1966R.string.support_submission_success_report;
                }
                if (i == 2) {
                    return C1966R.string.support_submission_success_feedback;
                }
                if (i == 3) {
                    return C1966R.string.support_submission_success_transcription;
                }
                ra0.m18540d();
                return 0;
            }
            if (supportSubmissionOutcome instanceof SupportSubmissionOutcome.Failed) {
                SupportSubmissionOutcome.Failed failed = (SupportSubmissionOutcome.Failed) supportSubmissionOutcome;
                int i2 = WhenMappings.$EnumSwitchMapping$1[failed.getReason().ordinal()];
                if (i2 == 1) {
                    return C1966R.string.support_submission_error_attachment;
                }
                if (i2 == 2) {
                    return C1966R.string.support_submission_error_transcript_sync;
                }
                if (i2 != 3) {
                    ra0.m18540d();
                    return 0;
                }
                int i3 = WhenMappings.$EnumSwitchMapping$0[failed.getId().ordinal()];
                if (i3 == 1) {
                    return C1966R.string.support_submission_error_report;
                }
                if (i3 == 2) {
                    return C1966R.string.support_submission_error_feedback;
                }
                if (i3 == 3) {
                    return C1966R.string.support_submission_error_transcription;
                }
                ra0.m18540d();
                return 0;
            }
        }
        ra0.m18540d();
        return 0;
    }
}

// ===== FILE: com/wispr/p010ui/support/SupportSubmissionOutcomeViewModel.java =====
package com.wispr.p010ui.support;

import com.wispr.support.submission.PendingSupportOutcome;
import com.wispr.support.submission.SupportSubmissionManager;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import p000.dp6;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR#\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/ui/support/SupportSubmissionOutcomeViewModel;", "Ldp6;", "Lcom/wispr/support/submission/SupportSubmissionManager;", "submissionManager", "<init>", "(Lcom/wispr/support/submission/SupportSubmissionManager;)V", "", "sequence", "", "consume", "(J)V", "Lcom/wispr/support/submission/SupportSubmissionManager;", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/wispr/support/submission/PendingSupportOutcome;", "pendingOutcomes", "Lkotlinx/coroutines/flow/StateFlow;", "getPendingOutcomes", "()Lkotlinx/coroutines/flow/StateFlow;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SupportSubmissionOutcomeViewModel extends dp6 {
    public static final int $stable = 8;
    private final StateFlow<List<PendingSupportOutcome>> pendingOutcomes;
    private final SupportSubmissionManager submissionManager;

    public SupportSubmissionOutcomeViewModel(SupportSubmissionManager supportSubmissionManager) {
        supportSubmissionManager.getClass();
        this.submissionManager = supportSubmissionManager;
        this.pendingOutcomes = supportSubmissionManager.getPendingOutcomes();
    }

    public final void consume(long sequence) {
        this.submissionManager.consumeOutcome(sequence);
    }

    public final StateFlow<List<PendingSupportOutcome>> getPendingOutcomes() {
        return this.pendingOutcomes;
    }
}

// ===== FILE: com/wispr/p010ui/support/SupportSubmissionOutcomeViewModel_Factory.java =====
package com.wispr.p010ui.support;

import com.wispr.support.submission.SupportSubmissionManager;
import p000.xw4;

/* loaded from: classes3.dex */
public final class SupportSubmissionOutcomeViewModel_Factory implements xw4 {
    private final xw4 submissionManagerProvider;

    private SupportSubmissionOutcomeViewModel_Factory(xw4 xw4Var) {
        this.submissionManagerProvider = xw4Var;
    }

    public static SupportSubmissionOutcomeViewModel_Factory create(xw4 xw4Var) {
        return new SupportSubmissionOutcomeViewModel_Factory(xw4Var);
    }

    public static SupportSubmissionOutcomeViewModel newInstance(SupportSubmissionManager supportSubmissionManager) {
        return new SupportSubmissionOutcomeViewModel(supportSubmissionManager);
    }

    @Override // p000.yw4
    public SupportSubmissionOutcomeViewModel get() {
        return newInstance((SupportSubmissionManager) this.submissionManagerProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/support/SupportSubmissionOutcomeViewModel_HiltModules.java =====
package com.wispr.p010ui.support;

import p000.dp6;

/* loaded from: classes3.dex */
public final class SupportSubmissionOutcomeViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(SupportSubmissionOutcomeViewModel supportSubmissionOutcomeViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private SupportSubmissionOutcomeViewModel_HiltModules() {
    }
}
