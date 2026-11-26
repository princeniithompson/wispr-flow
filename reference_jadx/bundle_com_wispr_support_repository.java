
// ===== FILE: com/wispr/support/repository/SupportRepository$reportIssue$1.java =====
package com.wispr.support.repository;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.support.repository.SupportRepository", m19201f = "SupportRepository.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_TIBETAN_VALUE}, m19203m = "reportIssue", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupportRepository$reportIssue$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SupportRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportRepository$reportIssue$1(SupportRepository supportRepository, nv0<? super SupportRepository$reportIssue$1> nv0Var) {
        super(nv0Var);
        this.this$0 = supportRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.reportIssue(null, null, null, null, null, this);
    }
}

// ===== FILE: com/wispr/support/repository/SupportRepository$reportTranscription$1.java =====
package com.wispr.support.repository;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.support.repository.SupportRepository", m19201f = "SupportRepository.kt", m19202l = {224}, m19203m = "reportTranscription", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupportRepository$reportTranscription$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SupportRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportRepository$reportTranscription$1(SupportRepository supportRepository, nv0<? super SupportRepository$reportTranscription$1> nv0Var) {
        super(nv0Var);
        this.this$0 = supportRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.reportTranscription(null, null, null, null, null, null, null, null, null, null, null, null, this);
    }
}

// ===== FILE: com/wispr/support/repository/SupportRepository$sendFeedbackToSlack$1.java =====
package com.wispr.support.repository;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.support.repository.SupportRepository", m19201f = "SupportRepository.kt", m19202l = {151}, m19203m = "sendFeedbackToSlack", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupportRepository$sendFeedbackToSlack$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SupportRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportRepository$sendFeedbackToSlack$1(SupportRepository supportRepository, nv0<? super SupportRepository$sendFeedbackToSlack$1> nv0Var) {
        super(nv0Var);
        this.this$0 = supportRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.sendFeedbackToSlack(null, null, null, null, this);
    }
}

// ===== FILE: com/wispr/support/repository/SupportRepository.java =====
package com.wispr.support.repository;

import android.os.Build;
import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.flow.openapi.apis.HistoryApi;
import com.wispr.flow.openapi.apis.SupportApi;
import com.wispr.flow.openapi.models.Codec;
import com.wispr.flow.openapi.models.HistoryFeedbackRequest;
import com.wispr.flow.openapi.models.ImageType;
import com.wispr.flow.openapi.models.SrcCommonConstantsPlatform;
import com.wispr.flow.openapi.models.SupportFeedbackRequest;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.io.File;
import java.util.List;
import java.util.TimeZone;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import p000.jk5;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.y54;

@Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ@\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u009a\u0001\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001dH\u0086@¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010$R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, m14736d2 = {"Lcom/wispr/support/repository/SupportRepository;", "", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "<init>", "(Lcom/wispr/auth/AuthenticatorRepository;)V", "", DeviceDimensionProvider.KEY_APP_VERSION, "buildSystemInfoComment", "(Ljava/lang/String;)Ljava/lang/String;", "subject", CustomerIOPushNotificationHandler.BODY_KEY, "imageData", "imageMimeType", "", "reportIssue", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "feedback", "sendFeedbackToSlack", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "userEmail", "transcriptEntityId", "status", "asrText", "formattedText", "pastedText", "audioFilePath", "region", "architecture", "", "selectedLanguages", "reportTranscription", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/auth/AuthenticatorRepository;", "Ljk5;", "apiClient", "Ljk5;", "Lcom/wispr/flow/openapi/apis/SupportApi;", "webService", "Lcom/wispr/flow/openapi/apis/SupportApi;", "historyApiClient", "Lcom/wispr/flow/openapi/apis/HistoryApi;", "historyWebService", "Lcom/wispr/flow/openapi/apis/HistoryApi;", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SupportRepository {
    public static final String FEEDBACK_EMAIL = "support@wispr.ai";
    private final jk5 apiClient;
    private final AuthenticatorRepository authenticatorRepository;
    private final jk5 historyApiClient;
    private final HistoryApi historyWebService;
    private final SupportApi webService;

    public SupportRepository(AuthenticatorRepository authenticatorRepository) {
        authenticatorRepository.getClass();
        this.authenticatorRepository = authenticatorRepository;
        y54 y54Var = new y54();
        y54Var.m21169a(authenticatorRepository.getAuthInterceptor());
        jk5 jk5Var = new jk5(y54Var, null, false, null, 14, null);
        this.apiClient = jk5Var;
        this.webService = (SupportApi) jk5Var.m14250a(SupportApi.class);
        y54 y54Var2 = new y54();
        y54Var2.m21169a(authenticatorRepository.getAuthInterceptor());
        jk5 jk5Var2 = new jk5(y54Var2, null, false, null, 14, null);
        this.historyApiClient = jk5Var2;
        this.historyWebService = (HistoryApi) jk5Var2.m14250a(HistoryApi.class);
    }

    private final String buildSystemInfoComment(String appVersion) {
        StringBuilder sb = new StringBuilder();
        sb.append("Manufacturer: " + Build.MANUFACTURER + "\n");
        sb.append("Model Name: " + Build.MODEL + "\n");
        sb.append("Architecture: " + SupportRepositoryKt.buildArchitectureString() + "\n");
        sb.append("Region: " + TimeZone.getDefault().getID() + "\n");
        sb.append("Version: " + appVersion + "\n");
        return sb.toString();
    }

    public static /* synthetic */ Object reportIssue$default(SupportRepository supportRepository, String str, String str2, String str3, String str4, String str5, nv0 nv0Var, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        return supportRepository.reportIssue(str, str2, str3, str4, str5, nv0Var);
    }

    public static /* synthetic */ Object sendFeedbackToSlack$default(SupportRepository supportRepository, String str, String str2, String str3, String str4, nv0 nv0Var, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        return supportRepository.sendFeedbackToSlack(str, str2, str3, str4, nv0Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|(1:(2:10|11)(2:19|20))(10:21|22|(1:24)(1:39)|25|(1:27)(1:38)|(1:30)|31|(1:33)(1:37)|34|(1:36))|12|(1:14)(1:18)|15|16))|42|6|7|(0)(0)|12|(0)(0)|15|16) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0057, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0117, code lost:
    
        p000.db0.m9174x("Exception while reporting issue: ", r0.getMessage(), com.wispr.util.KotlinExtensionKt.tag(r25), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00f4 A[Catch: Exception -> 0x0057, TryCatch #0 {Exception -> 0x0057, blocks: (B:11:0x0052, B:12:0x00ec, B:14:0x00f4, B:18:0x00ff, B:22:0x0063, B:25:0x006c, B:27:0x0092, B:30:0x009f, B:31:0x00b7, B:34:0x00c2), top: B:7:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ff A[Catch: Exception -> 0x0057, TRY_LEAVE, TryCatch #0 {Exception -> 0x0057, blocks: (B:11:0x0052, B:12:0x00ec, B:14:0x00f4, B:18:0x00ff, B:22:0x0063, B:25:0x006c, B:27:0x0092, B:30:0x009f, B:31:0x00b7, B:34:0x00c2), top: B:7:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object reportIssue(String str, String str2, String str3, String str4, String str5, nv0<? super Boolean> nv0Var) {
        SupportRepository$reportIssue$1 supportRepository$reportIssue$1;
        int i;
        ImageType imageType;
        ImageType imageType2;
        n55 n55Var;
        if (nv0Var instanceof SupportRepository$reportIssue$1) {
            supportRepository$reportIssue$1 = (SupportRepository$reportIssue$1) nv0Var;
            int i2 = supportRepository$reportIssue$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                supportRepository$reportIssue$1.label = i2 - Integer.MIN_VALUE;
                Object obj = supportRepository$reportIssue$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = supportRepository$reportIssue$1.label;
                boolean z = false;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Reporting issue to Pylon: " + str + " (hasImage=" + (str3 != null) + ")");
                    String buildSystemInfoComment = buildSystemInfoComment(str5);
                    if (str4 != null) {
                        imageType2 = SupportRepositoryKt.toImageType(str4);
                        imageType = imageType2;
                    } else {
                        imageType = null;
                    }
                    if (str3 != null && imageType == null) {
                        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Unsupported image MIME type: " + str4 + ", reporting issue without image", (Throwable) null, 4, (Object) null);
                    }
                    SupportFeedbackRequest supportFeedbackRequest = new SupportFeedbackRequest(FEEDBACK_EMAIL, str2, null, str, buildSystemInfoComment, imageType != null ? str3 : null, imageType, SrcCommonConstantsPlatform.Android, 4, null);
                    SupportApi supportApi = this.webService;
                    supportRepository$reportIssue$1.L$0 = null;
                    supportRepository$reportIssue$1.L$1 = null;
                    supportRepository$reportIssue$1.L$2 = null;
                    supportRepository$reportIssue$1.L$3 = null;
                    supportRepository$reportIssue$1.L$4 = null;
                    supportRepository$reportIssue$1.L$5 = null;
                    supportRepository$reportIssue$1.L$6 = null;
                    supportRepository$reportIssue$1.L$7 = null;
                    supportRepository$reportIssue$1.label = 1;
                    obj = supportApi.frontappFeedbackWithImage(supportFeedbackRequest, supportRepository$reportIssue$1);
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
                n55Var = (n55) obj;
                if (n55Var.f31929a.f33011U) {
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Failed to report issue. Status code: " + n55Var.f31929a.f33015v, (Throwable) null, 4, (Object) null);
                } else {
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Issue reported successfully");
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }
        supportRepository$reportIssue$1 = new SupportRepository$reportIssue$1(this, nv0Var);
        Object obj2 = supportRepository$reportIssue$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = supportRepository$reportIssue$1.label;
        boolean z2 = false;
        if (i != 0) {
        }
        n55Var = (n55) obj2;
        if (n55Var.f31929a.f33011U) {
        }
        return Boolean.valueOf(z2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|(1:(2:10|11)(2:19|20))(5:21|22|(3:24|(1:26)(1:31)|27)(1:32)|28|(1:30))|12|(1:14)(1:18)|15|16))|35|6|7|(0)(0)|12|(0)(0)|15|16) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0122, code lost:
    
        p000.db0.m9174x("Exception while reporting transcription: ", r0.getMessage(), com.wispr.util.KotlinExtensionKt.tag(r34), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00fe A[Catch: Exception -> 0x006c, TryCatch #0 {Exception -> 0x006c, blocks: (B:11:0x0067, B:12:0x00f6, B:14:0x00fe, B:18:0x0109, B:22:0x0078, B:24:0x008f, B:28:0x00a1), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0109 A[Catch: Exception -> 0x006c, TRY_LEAVE, TryCatch #0 {Exception -> 0x006c, blocks: (B:11:0x0067, B:12:0x00f6, B:14:0x00fe, B:18:0x0109, B:22:0x0078, B:24:0x008f, B:28:0x00a1), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object reportTranscription(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List<String> list, nv0<? super Boolean> nv0Var) {
        SupportRepository$reportTranscription$1 supportRepository$reportTranscription$1;
        int i;
        File file;
        n55 n55Var;
        if (nv0Var instanceof SupportRepository$reportTranscription$1) {
            supportRepository$reportTranscription$1 = (SupportRepository$reportTranscription$1) nv0Var;
            int i2 = supportRepository$reportTranscription$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                supportRepository$reportTranscription$1.label = i2 - Integer.MIN_VALUE;
                Object obj = supportRepository$reportTranscription$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = supportRepository$reportTranscription$1.label;
                boolean z = false;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Reporting transcription: " + str2);
                    if (str8 != null) {
                        File file2 = new File(str8);
                        if (!file2.exists()) {
                            file2 = null;
                        }
                        file = file2;
                    } else {
                        file = null;
                    }
                    HistoryFeedbackRequest historyFeedbackRequest = new HistoryFeedbackRequest(str, str2, str3, str4, str5, str6, null, str7, file, null, null, null, str10, str9, Codec.Wav, SrcCommonConstantsPlatform.Android, null, null, str11, list, 200256, null);
                    HistoryApi historyApi = this.historyWebService;
                    supportRepository$reportTranscription$1.L$0 = null;
                    supportRepository$reportTranscription$1.L$1 = null;
                    supportRepository$reportTranscription$1.L$2 = null;
                    supportRepository$reportTranscription$1.L$3 = null;
                    supportRepository$reportTranscription$1.L$4 = null;
                    supportRepository$reportTranscription$1.L$5 = null;
                    supportRepository$reportTranscription$1.L$6 = null;
                    supportRepository$reportTranscription$1.L$7 = null;
                    supportRepository$reportTranscription$1.L$8 = null;
                    supportRepository$reportTranscription$1.L$9 = null;
                    supportRepository$reportTranscription$1.L$10 = null;
                    supportRepository$reportTranscription$1.L$11 = null;
                    supportRepository$reportTranscription$1.L$12 = null;
                    supportRepository$reportTranscription$1.L$13 = null;
                    supportRepository$reportTranscription$1.label = 1;
                    obj = historyApi.feedbackHistory(historyFeedbackRequest, supportRepository$reportTranscription$1);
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
                n55Var = (n55) obj;
                if (n55Var.f31929a.f33011U) {
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Failed to report transcription. Status code: " + n55Var.f31929a.f33015v, (Throwable) null, 4, (Object) null);
                } else {
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Transcription reported successfully");
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }
        supportRepository$reportTranscription$1 = new SupportRepository$reportTranscription$1(this, nv0Var);
        Object obj2 = supportRepository$reportTranscription$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = supportRepository$reportTranscription$1.label;
        boolean z2 = false;
        if (i != 0) {
        }
        n55Var = (n55) obj2;
        if (n55Var.f31929a.f33011U) {
        }
        return Boolean.valueOf(z2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|(1:(3:10|11|12)(2:20|21))(10:22|23|(1:25)(1:40)|26|(1:28)(1:39)|(1:31)|32|(1:34)(1:38)|35|(1:37))|13|(1:15)(1:19)|16|17))|43|6|7|(0)(0)|13|(0)(0)|16|17) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0054, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0118, code lost:
    
        p000.db0.m9174x("Exception while sending feedback to Slack: ", r0.getMessage(), com.wispr.util.KotlinExtensionKt.tag(r20), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00f4 A[Catch: Exception -> 0x0054, TryCatch #0 {Exception -> 0x0054, blocks: (B:11:0x004b, B:13:0x00ec, B:15:0x00f4, B:19:0x0100, B:23:0x0060, B:26:0x006a, B:28:0x009c, B:31:0x00a7, B:32:0x00bf, B:35:0x00ca), top: B:7:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0100 A[Catch: Exception -> 0x0054, TRY_LEAVE, TryCatch #0 {Exception -> 0x0054, blocks: (B:11:0x004b, B:13:0x00ec, B:15:0x00f4, B:19:0x0100, B:23:0x0060, B:26:0x006a, B:28:0x009c, B:31:0x00a7, B:32:0x00bf, B:35:0x00ca), top: B:7:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendFeedbackToSlack(String str, String str2, String str3, String str4, nv0<? super Boolean> nv0Var) {
        SupportRepository$sendFeedbackToSlack$1 supportRepository$sendFeedbackToSlack$1;
        int i;
        ImageType imageType;
        int i2;
        boolean z;
        Throwable th;
        Object sendFeedbackSlack$default;
        ImageType imageType2;
        n55 n55Var;
        if (nv0Var instanceof SupportRepository$sendFeedbackToSlack$1) {
            supportRepository$sendFeedbackToSlack$1 = (SupportRepository$sendFeedbackToSlack$1) nv0Var;
            int i3 = supportRepository$sendFeedbackToSlack$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                supportRepository$sendFeedbackToSlack$1.label = i3 - Integer.MIN_VALUE;
                Object obj = supportRepository$sendFeedbackToSlack$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = supportRepository$sendFeedbackToSlack$1.label;
                boolean z2 = false;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Sending feedback to Slack (hasImage=" + (str3 != null) + ")");
                    String str5 = str + "\n\n" + buildSystemInfoComment(str2);
                    if (str4 != null) {
                        imageType2 = SupportRepositoryKt.toImageType(str4);
                        imageType = imageType2;
                    } else {
                        imageType = null;
                    }
                    if (str3 != null && imageType == null) {
                        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Unsupported image MIME type: " + str4 + ", sending feedback without image", (Throwable) null, 4, (Object) null);
                    }
                    SupportApi supportApi = this.webService;
                    SrcCommonConstantsPlatform srcCommonConstantsPlatform = SrcCommonConstantsPlatform.Android;
                    String str6 = imageType != null ? str3 : null;
                    supportRepository$sendFeedbackToSlack$1.L$0 = null;
                    supportRepository$sendFeedbackToSlack$1.L$1 = null;
                    supportRepository$sendFeedbackToSlack$1.L$2 = null;
                    supportRepository$sendFeedbackToSlack$1.L$3 = null;
                    supportRepository$sendFeedbackToSlack$1.L$4 = null;
                    supportRepository$sendFeedbackToSlack$1.L$5 = null;
                    supportRepository$sendFeedbackToSlack$1.label = 1;
                    i2 = 4;
                    z = true;
                    th = null;
                    sendFeedbackSlack$default = SupportApi.sendFeedbackSlack$default(supportApi, srcCommonConstantsPlatform, null, null, null, str5, null, str6, imageType, supportRepository$sendFeedbackToSlack$1, 46, null);
                    if (sendFeedbackSlack$default == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    sendFeedbackSlack$default = obj;
                    i2 = 4;
                    z = true;
                    th = null;
                }
                n55Var = (n55) sendFeedbackSlack$default;
                if (n55Var.f31929a.f33011U) {
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Failed to send feedback to Slack. Status code: " + n55Var.f31929a.f33015v, th, i2, (Object) th);
                } else {
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Feedback sent to Slack successfully");
                    z2 = z;
                }
                return Boolean.valueOf(z2);
            }
        }
        supportRepository$sendFeedbackToSlack$1 = new SupportRepository$sendFeedbackToSlack$1(this, nv0Var);
        Object obj2 = supportRepository$sendFeedbackToSlack$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = supportRepository$sendFeedbackToSlack$1.label;
        boolean z22 = false;
        if (i != 0) {
        }
        n55Var = (n55) sendFeedbackSlack$default;
        if (n55Var.f31929a.f33011U) {
        }
        return Boolean.valueOf(z22);
    }
}

// ===== FILE: com/wispr/support/repository/SupportRepositoryKt.java =====
package com.wispr.support.repository;

import android.os.Build;
import com.wispr.flow.openapi.models.ImageType;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\u000e\u0010\u0002\u001a\u0004\u0018\u00010\u0003*\u00020\u0001H\u0002¨\u0006\u0004"}, m14736d2 = {"buildArchitectureString", "", "toImageType", "Lcom/wispr/flow/openapi/models/ImageType;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SupportRepositoryKt {
    public static final String buildArchitectureString() {
        return "Android " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageType toImageType(String str) {
        Object obj;
        Iterator<E> it = ImageType.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.m14858c(((ImageType) obj).getValue(), str)) {
                break;
            }
        }
        ImageType imageType = (ImageType) obj;
        if (imageType != null) {
            return imageType;
        }
        if (Intrinsics.m14858c(str, "image/jpg")) {
            return ImageType.ImageSlashJpeg;
        }
        return null;
    }
}

// ===== FILE: com/wispr/support/repository/SupportRepository_Factory.java =====
package com.wispr.support.repository;

import com.wispr.auth.AuthenticatorRepository;
import p000.xw4;

/* loaded from: classes3.dex */
public final class SupportRepository_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;

    private SupportRepository_Factory(xw4 xw4Var) {
        this.authenticatorRepositoryProvider = xw4Var;
    }

    public static SupportRepository_Factory create(xw4 xw4Var) {
        return new SupportRepository_Factory(xw4Var);
    }

    public static SupportRepository newInstance(AuthenticatorRepository authenticatorRepository) {
        return new SupportRepository(authenticatorRepository);
    }

    @Override // p000.yw4
    public SupportRepository get() {
        return newInstance((AuthenticatorRepository) this.authenticatorRepositoryProvider.get());
    }
}
