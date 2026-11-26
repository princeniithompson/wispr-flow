
// ===== FILE: com/wispr/support/submission/AttachmentProbe.java =====
package com.wispr.support.submission;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/support/submission/AttachmentProbe;", "", "Accepted", "UnsupportedFormat", "TooLarge", "Unreadable", "Lcom/wispr/support/submission/AttachmentProbe$Accepted;", "Lcom/wispr/support/submission/AttachmentProbe$TooLarge;", "Lcom/wispr/support/submission/AttachmentProbe$Unreadable;", "Lcom/wispr/support/submission/AttachmentProbe$UnsupportedFormat;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface AttachmentProbe {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/support/submission/AttachmentProbe$Accepted;", "Lcom/wispr/support/submission/AttachmentProbe;", "attachment", "Lcom/wispr/support/submission/SupportAttachment;", "<init>", "(Lcom/wispr/support/submission/SupportAttachment;)V", "getAttachment", "()Lcom/wispr/support/submission/SupportAttachment;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Accepted implements AttachmentProbe {
        private final SupportAttachment attachment;

        public Accepted(SupportAttachment supportAttachment) {
            supportAttachment.getClass();
            this.attachment = supportAttachment;
        }

        public static /* synthetic */ Accepted copy$default(Accepted accepted, SupportAttachment supportAttachment, int i, Object obj) {
            if ((i & 1) != 0) {
                supportAttachment = accepted.attachment;
            }
            return accepted.copy(supportAttachment);
        }

        /* renamed from: component1, reason: from getter */
        public final SupportAttachment getAttachment() {
            return this.attachment;
        }

        public final Accepted copy(SupportAttachment attachment) {
            attachment.getClass();
            return new Accepted(attachment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Accepted) && Intrinsics.m14858c(this.attachment, ((Accepted) other).attachment);
        }

        public final SupportAttachment getAttachment() {
            return this.attachment;
        }

        public int hashCode() {
            return this.attachment.hashCode();
        }

        public String toString() {
            return "Accepted(attachment=" + this.attachment + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/support/submission/AttachmentProbe$TooLarge;", "Lcom/wispr/support/submission/AttachmentProbe;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class TooLarge implements AttachmentProbe {
        public static final TooLarge INSTANCE = new TooLarge();

        private TooLarge() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof TooLarge);
        }

        public int hashCode() {
            return -1234332205;
        }

        public String toString() {
            return "TooLarge";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/support/submission/AttachmentProbe$Unreadable;", "Lcom/wispr/support/submission/AttachmentProbe;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Unreadable implements AttachmentProbe {
        public static final Unreadable INSTANCE = new Unreadable();

        private Unreadable() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Unreadable);
        }

        public int hashCode() {
            return -1833189867;
        }

        public String toString() {
            return "Unreadable";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/support/submission/AttachmentProbe$UnsupportedFormat;", "Lcom/wispr/support/submission/AttachmentProbe;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class UnsupportedFormat implements AttachmentProbe {
        public static final UnsupportedFormat INSTANCE = new UnsupportedFormat();

        private UnsupportedFormat() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UnsupportedFormat);
        }

        public int hashCode() {
            return -1705725824;
        }

        public String toString() {
            return "UnsupportedFormat";
        }
    }
}

// ===== FILE: com/wispr/support/submission/PendingSupportOutcome.java =====
package com.wispr.support.submission;

import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.support.submission.SupportSubmissionOutcome;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/support/submission/PendingSupportOutcome;", "", "sequence", "", AuthSignalTelemetry.C1705a.OUTCOME, "Lcom/wispr/support/submission/SupportSubmissionOutcome;", "createdAtElapsedMillis", "<init>", "(JLcom/wispr/support/submission/SupportSubmissionOutcome;J)V", "getSequence", "()J", "getOutcome", "()Lcom/wispr/support/submission/SupportSubmissionOutcome;", "getCreatedAtElapsedMillis", "shouldAnnounce", "", "nowElapsedMillis", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PendingSupportOutcome {
    private final long createdAtElapsedMillis;
    private final SupportSubmissionOutcome outcome;
    private final long sequence;

    public PendingSupportOutcome(long j, SupportSubmissionOutcome supportSubmissionOutcome, long j2) {
        supportSubmissionOutcome.getClass();
        this.sequence = j;
        this.outcome = supportSubmissionOutcome;
        this.createdAtElapsedMillis = j2;
    }

    public static /* synthetic */ PendingSupportOutcome copy$default(PendingSupportOutcome pendingSupportOutcome, long j, SupportSubmissionOutcome supportSubmissionOutcome, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = pendingSupportOutcome.sequence;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            supportSubmissionOutcome = pendingSupportOutcome.outcome;
        }
        SupportSubmissionOutcome supportSubmissionOutcome2 = supportSubmissionOutcome;
        if ((i & 4) != 0) {
            j2 = pendingSupportOutcome.createdAtElapsedMillis;
        }
        return pendingSupportOutcome.copy(j3, supportSubmissionOutcome2, j2);
    }

    /* renamed from: component1, reason: from getter */
    public final long getSequence() {
        return this.sequence;
    }

    /* renamed from: component2, reason: from getter */
    public final SupportSubmissionOutcome getOutcome() {
        return this.outcome;
    }

    /* renamed from: component3, reason: from getter */
    public final long getCreatedAtElapsedMillis() {
        return this.createdAtElapsedMillis;
    }

    public final PendingSupportOutcome copy(long sequence, SupportSubmissionOutcome outcome, long createdAtElapsedMillis) {
        outcome.getClass();
        return new PendingSupportOutcome(sequence, outcome, createdAtElapsedMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingSupportOutcome)) {
            return false;
        }
        PendingSupportOutcome pendingSupportOutcome = (PendingSupportOutcome) other;
        return this.sequence == pendingSupportOutcome.sequence && Intrinsics.m14858c(this.outcome, pendingSupportOutcome.outcome) && this.createdAtElapsedMillis == pendingSupportOutcome.createdAtElapsedMillis;
    }

    public final long getCreatedAtElapsedMillis() {
        return this.createdAtElapsedMillis;
    }

    public final SupportSubmissionOutcome getOutcome() {
        return this.outcome;
    }

    public final long getSequence() {
        return this.sequence;
    }

    public int hashCode() {
        return Long.hashCode(this.createdAtElapsedMillis) + ((this.outcome.hashCode() + (Long.hashCode(this.sequence) * 31)) * 31);
    }

    public final boolean shouldAnnounce(long nowElapsedMillis) {
        SupportSubmissionOutcome supportSubmissionOutcome = this.outcome;
        Objects.checkIndex(0, 3);
        if (supportSubmissionOutcome != null) {
            if (supportSubmissionOutcome instanceof SupportSubmissionOutcome.Failed) {
                return true;
            }
            if (supportSubmissionOutcome instanceof SupportSubmissionOutcome.Succeeded) {
                return nowElapsedMillis - this.createdAtElapsedMillis <= 300000;
            }
        }
        ra0.m18540d();
        return false;
    }

    public String toString() {
        return "PendingSupportOutcome(sequence=" + this.sequence + ", outcome=" + this.outcome + ", createdAtElapsedMillis=" + this.createdAtElapsedMillis + ")";
    }
}

// ===== FILE: com/wispr/support/submission/SupportAttachment.java =====
package com.wispr.support.submission;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/support/submission/SupportAttachment;", "", "uri", "Landroid/net/Uri;", "mimeType", "", "<init>", "(Landroid/net/Uri;Ljava/lang/String;)V", "getUri", "()Landroid/net/Uri;", "getMimeType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SupportAttachment {
    private final String mimeType;
    private final Uri uri;

    public SupportAttachment(Uri uri, String str) {
        uri.getClass();
        str.getClass();
        this.uri = uri;
        this.mimeType = str;
    }

    public static /* synthetic */ SupportAttachment copy$default(SupportAttachment supportAttachment, Uri uri, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            uri = supportAttachment.uri;
        }
        if ((i & 2) != 0) {
            str = supportAttachment.mimeType;
        }
        return supportAttachment.copy(uri, str);
    }

    /* renamed from: component1, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    /* renamed from: component2, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    public final SupportAttachment copy(Uri uri, String mimeType) {
        uri.getClass();
        mimeType.getClass();
        return new SupportAttachment(uri, mimeType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SupportAttachment)) {
            return false;
        }
        SupportAttachment supportAttachment = (SupportAttachment) other;
        return Intrinsics.m14858c(this.uri, supportAttachment.uri) && Intrinsics.m14858c(this.mimeType, supportAttachment.mimeType);
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public int hashCode() {
        return this.mimeType.hashCode() + (this.uri.hashCode() * 31);
    }

    public String toString() {
        return "SupportAttachment(uri=" + this.uri + ", mimeType=" + this.mimeType + ")";
    }
}

// ===== FILE: com/wispr/support/submission/SupportAttachmentReader$encodeToBase64$2.java =====
package com.wispr.support.submission;

import android.content.Context;
import android.net.Uri;
import android.util.Base64OutputStream;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.support.submission.SupportAttachmentReader$encodeToBase64$2", m19201f = "SupportAttachmentReader.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupportAttachmentReader$encodeToBase64$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super String>, Object> {
    final /* synthetic */ Uri $uri;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SupportAttachmentReader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportAttachmentReader$encodeToBase64$2(SupportAttachmentReader supportAttachmentReader, Uri uri, nv0<? super SupportAttachmentReader$encodeToBase64$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = supportAttachmentReader;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        SupportAttachmentReader$encodeToBase64$2 supportAttachmentReader$encodeToBase64$2 = new SupportAttachmentReader$encodeToBase64$2(this.this$0, this.$uri, nv0Var);
        supportAttachmentReader$encodeToBase64$2.L$0 = obj;
        return supportAttachmentReader$encodeToBase64$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super String> nv0Var) {
        return ((SupportAttachmentReader$encodeToBase64$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Context context;
        String byteArrayOutputStream;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        try {
            context = this.this$0.context;
            InputStream openInputStream = context.getContentResolver().openInputStream(this.$uri);
            if (openInputStream == null) {
                return null;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 2);
                try {
                    byte[] bArr = new byte[8192];
                    long j = 0;
                    boolean z = false;
                    while (!z) {
                        int read = openInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        j += read;
                        if (j > SupportAttachmentReaderKt.MAX_ATTACHMENT_SIZE_BYTES) {
                            z = true;
                        } else {
                            base64OutputStream.write(bArr, 0, read);
                        }
                    }
                    base64OutputStream.close();
                    if (z) {
                        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(coroutineScope), "Attachment exceeded the size limit while encoding; dropping it", (Throwable) null, 4, (Object) null);
                        byteArrayOutputStream = null;
                    } else {
                        byteArrayOutputStream = byteArrayOutputStream2.toString("UTF-8");
                    }
                    openInputStream.close();
                    return byteArrayOutputStream;
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope), "Failed to encode attachment", (Throwable) e);
            return null;
        } catch (OutOfMemoryError e2) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope), "OutOfMemoryError encoding attachment", (Throwable) e2);
            return null;
        }
    }
}

// ===== FILE: com/wispr/support/submission/SupportAttachmentReader$probe$2.java =====
package com.wispr.support.submission;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.wispr.support.submission.AttachmentProbe;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Set;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/support/submission/AttachmentProbe;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.support.submission.SupportAttachmentReader$probe$2", m19201f = "SupportAttachmentReader.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupportAttachmentReader$probe$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super AttachmentProbe>, Object> {
    final /* synthetic */ Uri $uri;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SupportAttachmentReader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportAttachmentReader$probe$2(SupportAttachmentReader supportAttachmentReader, Uri uri, nv0<? super SupportAttachmentReader$probe$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = supportAttachmentReader;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        SupportAttachmentReader$probe$2 supportAttachmentReader$probe$2 = new SupportAttachmentReader$probe$2(this.this$0, this.$uri, nv0Var);
        supportAttachmentReader$probe$2.L$0 = obj;
        return supportAttachmentReader$probe$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super AttachmentProbe> nv0Var) {
        return ((SupportAttachmentReader$probe$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Context context;
        Set set;
        Context context2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        Long l = null;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        try {
            context = this.this$0.context;
            String type = context.getContentResolver().getType(this.$uri);
            if (type == null) {
                return AttachmentProbe.Unreadable.INSTANCE;
            }
            set = SupportAttachmentReaderKt.SUPPORTED_MIME_TYPES;
            if (!set.contains(type)) {
                return AttachmentProbe.UnsupportedFormat.INSTANCE;
            }
            try {
                context2 = this.this$0.context;
                ParcelFileDescriptor openFileDescriptor = context2.getContentResolver().openFileDescriptor(this.$uri, "r");
                if (openFileDescriptor != null) {
                    try {
                        Long l2 = new Long(openFileDescriptor.getStatSize());
                        openFileDescriptor.close();
                        l = l2;
                    } finally {
                    }
                }
            } catch (Exception e) {
                FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope), "Failed to read attachment size", (Throwable) e);
            }
            if (l == null) {
                return AttachmentProbe.Unreadable.INSTANCE;
            }
            long longValue = l.longValue();
            return longValue <= 0 ? AttachmentProbe.Unreadable.INSTANCE : longValue > SupportAttachmentReaderKt.MAX_ATTACHMENT_SIZE_BYTES ? AttachmentProbe.TooLarge.INSTANCE : new AttachmentProbe.Accepted(new SupportAttachment(this.$uri, type));
        } catch (Exception e2) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope), "Failed to resolve MIME type for attachment", (Throwable) e2);
            return AttachmentProbe.Unreadable.INSTANCE;
        }
    }
}

// ===== FILE: com/wispr/support/submission/SupportAttachmentReader.java =====
package com.wispr.support.submission;

import android.content.Context;
import android.net.Uri;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.nv0;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/support/submission/SupportAttachmentReader;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/net/Uri;", "uri", "Lcom/wispr/support/submission/AttachmentProbe;", "probe", "(Landroid/net/Uri;Lnv0;)Ljava/lang/Object;", "", "encodeToBase64", "Landroid/content/Context;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SupportAttachmentReader {
    private final Context context;

    public SupportAttachmentReader(Context context) {
        context.getClass();
        this.context = context;
    }

    public final Object encodeToBase64(Uri uri, nv0<? super String> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new SupportAttachmentReader$encodeToBase64$2(this, uri, null), nv0Var);
    }

    public final Object probe(Uri uri, nv0<? super AttachmentProbe> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new SupportAttachmentReader$probe$2(this, uri, null), nv0Var);
    }
}

// ===== FILE: com/wispr/support/submission/SupportAttachmentReaderKt.java =====
package com.wispr.support.submission;

import java.util.Set;
import kotlin.Metadata;
import p000.C3916yp;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14736d2 = {"MAX_ATTACHMENT_SIZE_BYTES", "", "SUPPORTED_MIME_TYPES", "", "", "COPY_BUFFER_BYTES", "", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SupportAttachmentReaderKt {
    private static final int COPY_BUFFER_BYTES = 8192;
    public static final long MAX_ATTACHMENT_SIZE_BYTES = 10485760;
    private static final Set<String> SUPPORTED_MIME_TYPES = C3916yp.m21332P(new String[]{"image/png", "image/jpeg", "image/jpg", "image/bmp", "image/webp"});
}

// ===== FILE: com/wispr/support/submission/SupportAttachmentReader_Factory.java =====
package com.wispr.support.submission;

import android.content.Context;
import p000.xw4;

/* loaded from: classes3.dex */
public final class SupportAttachmentReader_Factory implements xw4 {
    private final xw4 contextProvider;

    private SupportAttachmentReader_Factory(xw4 xw4Var) {
        this.contextProvider = xw4Var;
    }

    public static SupportAttachmentReader_Factory create(xw4 xw4Var) {
        return new SupportAttachmentReader_Factory(xw4Var);
    }

    public static SupportAttachmentReader newInstance(Context context) {
        return new SupportAttachmentReader(context);
    }

    @Override // p000.yw4
    public SupportAttachmentReader get() {
        return newInstance((Context) this.contextProvider.get());
    }
}

// ===== FILE: com/wispr/support/submission/SupportSubmissionFailure.java =====
package com.wispr.support.submission;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/support/submission/SupportSubmissionFailure;", "", "<init>", "(Ljava/lang/String;I)V", "ATTACHMENT", "TRANSCRIPT_SYNC", "SUBMISSION", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SupportSubmissionFailure {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ SupportSubmissionFailure[] $VALUES;
    public static final SupportSubmissionFailure ATTACHMENT = new SupportSubmissionFailure("ATTACHMENT", 0);
    public static final SupportSubmissionFailure TRANSCRIPT_SYNC = new SupportSubmissionFailure("TRANSCRIPT_SYNC", 1);
    public static final SupportSubmissionFailure SUBMISSION = new SupportSubmissionFailure("SUBMISSION", 2);

    private static final /* synthetic */ SupportSubmissionFailure[] $values() {
        return new SupportSubmissionFailure[]{ATTACHMENT, TRANSCRIPT_SYNC, SUBMISSION};
    }

    static {
        SupportSubmissionFailure[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private SupportSubmissionFailure(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static SupportSubmissionFailure valueOf(String str) {
        return (SupportSubmissionFailure) Enum.valueOf(SupportSubmissionFailure.class, str);
    }

    public static SupportSubmissionFailure[] values() {
        return (SupportSubmissionFailure[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/support/submission/SupportSubmissionId.java =====
package com.wispr.support.submission;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/support/submission/SupportSubmissionId;", "", "<init>", "(Ljava/lang/String;I)V", "REPORT_ISSUE", "SHARE_FEEDBACK", "REPORT_TRANSCRIPTION", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SupportSubmissionId {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ SupportSubmissionId[] $VALUES;
    public static final SupportSubmissionId REPORT_ISSUE = new SupportSubmissionId("REPORT_ISSUE", 0);
    public static final SupportSubmissionId SHARE_FEEDBACK = new SupportSubmissionId("SHARE_FEEDBACK", 1);
    public static final SupportSubmissionId REPORT_TRANSCRIPTION = new SupportSubmissionId("REPORT_TRANSCRIPTION", 2);

    private static final /* synthetic */ SupportSubmissionId[] $values() {
        return new SupportSubmissionId[]{REPORT_ISSUE, SHARE_FEEDBACK, REPORT_TRANSCRIPTION};
    }

    static {
        SupportSubmissionId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private SupportSubmissionId(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static SupportSubmissionId valueOf(String str) {
        return (SupportSubmissionId) Enum.valueOf(SupportSubmissionId.class, str);
    }

    public static SupportSubmissionId[] values() {
        return (SupportSubmissionId[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/support/submission/SupportSubmissionKey.java =====
package com.wispr.support.submission;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/support/submission/SupportSubmissionKey;", "", DiagnosticsEntry.ID_KEY, "Lcom/wispr/support/submission/SupportSubmissionId;", "target", "", "<init>", "(Lcom/wispr/support/submission/SupportSubmissionId;Ljava/lang/String;)V", "getId", "()Lcom/wispr/support/submission/SupportSubmissionId;", "getTarget", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SupportSubmissionKey {
    private final SupportSubmissionId id;
    private final String target;

    public SupportSubmissionKey(SupportSubmissionId supportSubmissionId, String str) {
        supportSubmissionId.getClass();
        this.id = supportSubmissionId;
        this.target = str;
    }

    public static /* synthetic */ SupportSubmissionKey copy$default(SupportSubmissionKey supportSubmissionKey, SupportSubmissionId supportSubmissionId, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            supportSubmissionId = supportSubmissionKey.id;
        }
        if ((i & 2) != 0) {
            str = supportSubmissionKey.target;
        }
        return supportSubmissionKey.copy(supportSubmissionId, str);
    }

    /* renamed from: component1, reason: from getter */
    public final SupportSubmissionId getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    public final SupportSubmissionKey copy(SupportSubmissionId id, String target) {
        id.getClass();
        return new SupportSubmissionKey(id, target);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SupportSubmissionKey)) {
            return false;
        }
        SupportSubmissionKey supportSubmissionKey = (SupportSubmissionKey) other;
        return this.id == supportSubmissionKey.id && Intrinsics.m14858c(this.target, supportSubmissionKey.target);
    }

    public final SupportSubmissionId getId() {
        return this.id;
    }

    public final String getTarget() {
        return this.target;
    }

    public int hashCode() {
        int hashCode = this.id.hashCode() * 31;
        String str = this.target;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "SupportSubmissionKey(id=" + this.id + ", target=" + this.target + ")";
    }

    public /* synthetic */ SupportSubmissionKey(SupportSubmissionId supportSubmissionId, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(supportSubmissionId, (i & 2) != 0 ? null : str);
    }
}

// ===== FILE: com/wispr/support/submission/SupportSubmissionKt.java =====
package com.wispr.support.submission;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\b\n\u0000\n\u0002\u0010\t\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0002"}, m14736d2 = {"OUTCOME_FRESHNESS_MS", "", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SupportSubmissionKt {
    public static final long OUTCOME_FRESHNESS_MS = 300000;
}

// ===== FILE: com/wispr/support/submission/SupportSubmissionManager$encodeAttachment$1.java =====
package com.wispr.support.submission;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.support.submission.SupportSubmissionManager", m19201f = "SupportSubmissionManager.kt", m19202l = {246}, m19203m = "encodeAttachment", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupportSubmissionManager$encodeAttachment$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SupportSubmissionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportSubmissionManager$encodeAttachment$1(SupportSubmissionManager supportSubmissionManager, nv0<? super SupportSubmissionManager$encodeAttachment$1> nv0Var) {
        super(nv0Var);
        this.this$0 = supportSubmissionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object encodeAttachment;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        encodeAttachment = this.this$0.encodeAttachment(null, this);
        return encodeAttachment;
    }
}

// ===== FILE: com/wispr/support/submission/SupportSubmissionManager$reportIssue$1.java =====
package com.wispr.support.submission;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.support.submission.SupportSubmissionManager", m19201f = "SupportSubmissionManager.kt", m19202l = {179, 182}, m19203m = "reportIssue", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupportSubmissionManager$reportIssue$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SupportSubmissionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportSubmissionManager$reportIssue$1(SupportSubmissionManager supportSubmissionManager, nv0<? super SupportSubmissionManager$reportIssue$1> nv0Var) {
        super(nv0Var);
        this.this$0 = supportSubmissionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object reportIssue;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        reportIssue = this.this$0.reportIssue(null, this);
        return reportIssue;
    }
}

// ===== FILE: com/wispr/support/submission/SupportSubmissionManager$reportTranscription$1.java =====
package com.wispr.support.submission;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.support.submission.SupportSubmissionManager", m19201f = "SupportSubmissionManager.kt", m19202l = {214, 225}, m19203m = "reportTranscription", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupportSubmissionManager$reportTranscription$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SupportSubmissionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportSubmissionManager$reportTranscription$1(SupportSubmissionManager supportSubmissionManager, nv0<? super SupportSubmissionManager$reportTranscription$1> nv0Var) {
        super(nv0Var);
        this.this$0 = supportSubmissionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object reportTranscription;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        reportTranscription = this.this$0.reportTranscription(null, this);
        return reportTranscription;
    }
}

// ===== FILE: com/wispr/support/submission/SupportSubmissionManager$runSubmission$1.java =====
package com.wispr.support.submission;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.support.submission.SupportSubmissionManager", m19201f = "SupportSubmissionManager.kt", m19202l = {159, 160, 161}, m19203m = "runSubmission", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupportSubmissionManager$runSubmission$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SupportSubmissionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportSubmissionManager$runSubmission$1(SupportSubmissionManager supportSubmissionManager, nv0<? super SupportSubmissionManager$runSubmission$1> nv0Var) {
        super(nv0Var);
        this.this$0 = supportSubmissionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object runSubmission;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        runSubmission = this.this$0.runSubmission(null, this);
        return runSubmission;
    }
}

// ===== FILE: com/wispr/support/submission/SupportSubmissionManager$shareFeedback$1.java =====
package com.wispr.support.submission;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.support.submission.SupportSubmissionManager", m19201f = "SupportSubmissionManager.kt", m19202l = {195, 198}, m19203m = "shareFeedback", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupportSubmissionManager$shareFeedback$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SupportSubmissionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportSubmissionManager$shareFeedback$1(SupportSubmissionManager supportSubmissionManager, nv0<? super SupportSubmissionManager$shareFeedback$1> nv0Var) {
        super(nv0Var);
        this.this$0 = supportSubmissionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object shareFeedback;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        shareFeedback = this.this$0.shareFeedback(null, this);
        return shareFeedback;
    }
}

// ===== FILE: com/wispr/support/submission/SupportSubmissionManager$submit$1.java =====
package com.wispr.support.submission;

import java.util.Set;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.oj5;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/support/submission/SupportSubmissionOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.support.submission.SupportSubmissionManager$submit$1", m19201f = "SupportSubmissionManager.kt", m19202l = {113}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupportSubmissionManager$submit$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super SupportSubmissionOutcome>, Object> {
    final /* synthetic */ SupportSubmissionRequest $request;
    int label;
    final /* synthetic */ SupportSubmissionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportSubmissionManager$submit$1(SupportSubmissionManager supportSubmissionManager, SupportSubmissionRequest supportSubmissionRequest, nv0<? super SupportSubmissionManager$submit$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = supportSubmissionManager;
        this.$request = supportSubmissionRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SupportSubmissionManager$submit$1(this.this$0, this.$request, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super SupportSubmissionOutcome> nv0Var) {
        return ((SupportSubmissionManager$submit$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                SupportSubmissionManager supportSubmissionManager = this.this$0;
                SupportSubmissionRequest supportSubmissionRequest = this.$request;
                this.label = 1;
                obj = supportSubmissionManager.runSubmission(supportSubmissionRequest, this);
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
            SupportSubmissionOutcome supportSubmissionOutcome = (SupportSubmissionOutcome) obj;
            this.this$0.publishOutcome(supportSubmissionOutcome);
            mutableStateFlow2 = this.this$0._inFlight;
            SupportSubmissionRequest supportSubmissionRequest2 = this.$request;
            do {
                value2 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.mo15491d(value2, oj5.m17600e(supportSubmissionRequest2.getKey(), (Set) value2)));
            return supportSubmissionOutcome;
        } catch (Throwable th) {
            mutableStateFlow = this.this$0._inFlight;
            SupportSubmissionRequest supportSubmissionRequest3 = this.$request;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.mo15491d(value, oj5.m17600e(supportSubmissionRequest3.getKey(), (Set) value)));
            throw th;
        }
    }
}

// ===== FILE: com/wispr/support/submission/SupportSubmissionManager.java =====
package com.wispr.support.submission;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.auth.UserMetadata;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.data.transcription.TranscriptionHistoryEntity;
import com.wispr.shared.language.Language;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.support.repository.SupportRepository;
import com.wispr.support.repository.SupportRepositoryKt;
import com.wispr.support.submission.SupportSubmissionOutcome;
import com.wispr.support.submission.SupportSubmissionRequest;
import com.wispr.transcription.TranscribeRepository;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C3246b;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.coroutines.AbstractC3253e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.db0;
import p000.nv0;
import p000.oj5;
import p000.ra0;
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001YB[\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013BC\b\u0017\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f*\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0018\u0010%\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#H\u0082@¢\u0006\u0004\b%\u0010&J\u0018\u0010(\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020'H\u0082@¢\u0006\u0004\b(\u0010)J\u0018\u0010+\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020*H\u0082@¢\u0006\u0004\b+\u0010,J\u0018\u0010.\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020-H\u0082@¢\u0006\u0004\b.\u0010/J\u001c\u00103\u001a\u0004\u0018\u0001022\b\u00101\u001a\u0004\u0018\u000100H\u0082@¢\u0006\u0004\b3\u00104J\u001f\u00108\u001a\u00020\u001a2\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u0017H\u0002¢\u0006\u0004\b8\u00109J\u001f\u0010=\u001a\u00020<2\u0006\u00106\u001a\u0002052\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b=\u0010>J\u001d\u0010@\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010?2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020\u001c2\u0006\u0010B\u001a\u00020\u0010¢\u0006\u0004\bC\u0010DR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010ER\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010ER\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010ER\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010FR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010GR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010HR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010IR \u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150K0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR#\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150K0N8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR \u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010MR#\u0010T\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0N8\u0006¢\u0006\f\n\u0004\bT\u0010P\u001a\u0004\bU\u0010RR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006Z"}, m14736d2 = {"Lcom/wispr/support/submission/SupportSubmissionManager;", "", "Lx63;", "Lcom/wispr/support/repository/SupportRepository;", "supportRepository", "Lcom/wispr/transcription/TranscribeRepository;", "transcribeRepository", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManager", "Lcom/wispr/support/submission/SupportAttachmentReader;", "attachmentReader", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function0;", "", "elapsedRealtime", "<init>", "(Lx63;Lx63;Lx63;Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/support/submission/SupportAttachmentReader;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;)V", "(Lx63;Lx63;Lx63;Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/support/submission/SupportAttachmentReader;)V", "Lcom/wispr/support/submission/SupportSubmissionKey;", SubscriberAttributeKt.JSON_NAME_KEY, "", "claim", "(Lcom/wispr/support/submission/SupportSubmissionKey;)Z", "Lcom/wispr/support/submission/SupportSubmissionOutcome;", AuthSignalTelemetry.C1705a.OUTCOME, "", "publishOutcome", "(Lcom/wispr/support/submission/SupportSubmissionOutcome;)V", "", "Lcom/wispr/support/submission/PendingSupportOutcome;", "trimmedToCap", "(Ljava/util/List;)Ljava/util/List;", "Lcom/wispr/support/submission/SupportSubmissionRequest;", "request", "runSubmission", "(Lcom/wispr/support/submission/SupportSubmissionRequest;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/support/submission/SupportSubmissionRequest$ReportIssue;", "reportIssue", "(Lcom/wispr/support/submission/SupportSubmissionRequest$ReportIssue;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/support/submission/SupportSubmissionRequest$ShareFeedback;", "shareFeedback", "(Lcom/wispr/support/submission/SupportSubmissionRequest$ShareFeedback;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/support/submission/SupportSubmissionRequest$ReportTranscription;", "reportTranscription", "(Lcom/wispr/support/submission/SupportSubmissionRequest$ReportTranscription;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/support/submission/SupportAttachment;", "attachment", "Lcom/wispr/support/submission/SupportSubmissionManager$EncodedAttachment;", "encodeAttachment", "(Lcom/wispr/support/submission/SupportAttachment;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/support/submission/SupportSubmissionId;", DiagnosticsEntry.ID_KEY, "success", "outcomeOf", "(Lcom/wispr/support/submission/SupportSubmissionId;Z)Lcom/wispr/support/submission/SupportSubmissionOutcome;", "Lcom/wispr/support/submission/SupportSubmissionFailure;", "reason", "Lcom/wispr/support/submission/SupportSubmissionOutcome$Failed;", "failed", "(Lcom/wispr/support/submission/SupportSubmissionId;Lcom/wispr/support/submission/SupportSubmissionFailure;)Lcom/wispr/support/submission/SupportSubmissionOutcome$Failed;", "Lkotlinx/coroutines/Deferred;", "submit", "(Lcom/wispr/support/submission/SupportSubmissionRequest;)Lkotlinx/coroutines/Deferred;", "sequence", "consumeOutcome", "(J)V", "Lx63;", "Lcom/wispr/data/preferences/SharedPrefsManager;", "Lcom/wispr/support/submission/SupportAttachmentReader;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/jvm/functions/Function0;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_inFlight", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "inFlight", "Lkotlinx/coroutines/flow/StateFlow;", "getInFlight", "()Lkotlinx/coroutines/flow/StateFlow;", "_pendingOutcomes", "pendingOutcomes", "getPendingOutcomes", "Ljava/util/concurrent/atomic/AtomicLong;", "outcomeSequence", "Ljava/util/concurrent/atomic/AtomicLong;", "EncodedAttachment", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SupportSubmissionManager {
    private final MutableStateFlow<Set<SupportSubmissionKey>> _inFlight;
    private final MutableStateFlow<List<PendingSupportOutcome>> _pendingOutcomes;
    private final SupportAttachmentReader attachmentReader;
    private final x63 authenticatorRepository;
    private final Function0<Long> elapsedRealtime;
    private final StateFlow<Set<SupportSubmissionKey>> inFlight;
    private final AtomicLong outcomeSequence;
    private final StateFlow<List<PendingSupportOutcome>> pendingOutcomes;
    private final CoroutineScope scope;
    private final SharedPrefsManager sharedPrefsManager;
    private final x63 supportRepository;
    private final x63 transcribeRepository;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.support.submission.SupportSubmissionManager$1 */
    public static final /* synthetic */ class C19601 extends FunctionReferenceImpl implements Function0<Long> {
        public static final C19601 INSTANCE = new C19601();

        public C19601() {
            super(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(SystemClock.elapsedRealtime());
        }
    }

    public SupportSubmissionManager(x63 x63Var, x63 x63Var2, x63 x63Var3, SharedPrefsManager sharedPrefsManager, SupportAttachmentReader supportAttachmentReader, CoroutineScope coroutineScope, Function0<Long> function0) {
        x63Var.getClass();
        x63Var2.getClass();
        x63Var3.getClass();
        sharedPrefsManager.getClass();
        supportAttachmentReader.getClass();
        coroutineScope.getClass();
        function0.getClass();
        this.supportRepository = x63Var;
        this.transcribeRepository = x63Var2;
        this.authenticatorRepository = x63Var3;
        this.sharedPrefsManager = sharedPrefsManager;
        this.attachmentReader = supportAttachmentReader;
        this.scope = coroutineScope;
        this.elapsedRealtime = function0;
        MutableStateFlow<Set<SupportSubmissionKey>> m15518a = StateFlowKt.m15518a(EmptySet.f27313d);
        this._inFlight = m15518a;
        this.inFlight = FlowKt.m15459b(m15518a);
        MutableStateFlow<List<PendingSupportOutcome>> m15518a2 = StateFlowKt.m15518a(EmptyList.f27311d);
        this._pendingOutcomes = m15518a2;
        this.pendingOutcomes = FlowKt.m15459b(m15518a2);
        this.outcomeSequence = new AtomicLong(0L);
    }

    private final boolean claim(SupportSubmissionKey key) {
        Set set;
        do {
            set = (Set) this._inFlight.getValue();
            if (set.contains(key)) {
                return false;
            }
        } while (!this._inFlight.mo15491d(set, oj5.m17602g(key, set)));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0054 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object encodeAttachment(SupportAttachment supportAttachment, nv0<? super EncodedAttachment> nv0Var) {
        SupportSubmissionManager$encodeAttachment$1 supportSubmissionManager$encodeAttachment$1;
        int i;
        String str;
        if (nv0Var instanceof SupportSubmissionManager$encodeAttachment$1) {
            supportSubmissionManager$encodeAttachment$1 = (SupportSubmissionManager$encodeAttachment$1) nv0Var;
            int i2 = supportSubmissionManager$encodeAttachment$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                supportSubmissionManager$encodeAttachment$1.label = i2 - Integer.MIN_VALUE;
                Object obj = supportSubmissionManager$encodeAttachment$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = supportSubmissionManager$encodeAttachment$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    if (supportAttachment == null) {
                        return EncodedAttachment.INSTANCE.getNONE();
                    }
                    SupportAttachmentReader supportAttachmentReader = this.attachmentReader;
                    Uri uri = supportAttachment.getUri();
                    supportSubmissionManager$encodeAttachment$1.L$0 = supportAttachment;
                    supportSubmissionManager$encodeAttachment$1.label = 1;
                    obj = supportAttachmentReader.encodeToBase64(uri, supportSubmissionManager$encodeAttachment$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    supportAttachment = (SupportAttachment) supportSubmissionManager$encodeAttachment$1.L$0;
                    AbstractC3244b.m14748b(obj);
                }
                str = (String) obj;
                if (str != null) {
                    return null;
                }
                return new EncodedAttachment(str, supportAttachment.getMimeType());
            }
        }
        supportSubmissionManager$encodeAttachment$1 = new SupportSubmissionManager$encodeAttachment$1(this, nv0Var);
        Object obj2 = supportSubmissionManager$encodeAttachment$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = supportSubmissionManager$encodeAttachment$1.label;
        if (i != 0) {
        }
        str = (String) obj2;
        if (str != null) {
        }
    }

    private final SupportSubmissionOutcome.Failed failed(SupportSubmissionId id, SupportSubmissionFailure reason) {
        return new SupportSubmissionOutcome.Failed(id, reason);
    }

    private final SupportSubmissionOutcome outcomeOf(SupportSubmissionId id, boolean success) {
        return success ? new SupportSubmissionOutcome.Succeeded(id) : failed(id, SupportSubmissionFailure.SUBMISSION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publishOutcome(SupportSubmissionOutcome outcome) {
        Object value;
        PendingSupportOutcome pendingSupportOutcome = new PendingSupportOutcome(this.outcomeSequence.incrementAndGet(), outcome, ((Number) this.elapsedRealtime.invoke()).longValue());
        MutableStateFlow<List<PendingSupportOutcome>> mutableStateFlow = this._pendingOutcomes;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.mo15491d(value, trimmedToCap(CollectionsKt.m14771b0((List) value, pendingSupportOutcome))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0095, code lost:
    
        if (r11 == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0097, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        if (r11 == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object reportIssue(SupportSubmissionRequest.ReportIssue reportIssue, nv0<? super SupportSubmissionOutcome> nv0Var) {
        SupportSubmissionManager$reportIssue$1 supportSubmissionManager$reportIssue$1;
        int i;
        EncodedAttachment encodedAttachment;
        if (nv0Var instanceof SupportSubmissionManager$reportIssue$1) {
            supportSubmissionManager$reportIssue$1 = (SupportSubmissionManager$reportIssue$1) nv0Var;
            int i2 = supportSubmissionManager$reportIssue$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                supportSubmissionManager$reportIssue$1.label = i2 - Integer.MIN_VALUE;
                SupportSubmissionManager$reportIssue$1 supportSubmissionManager$reportIssue$12 = supportSubmissionManager$reportIssue$1;
                Object obj = supportSubmissionManager$reportIssue$12.result;
                Object obj2 = CoroutineSingletons.f27361d;
                i = supportSubmissionManager$reportIssue$12.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    SupportAttachment attachment = reportIssue.getAttachment();
                    supportSubmissionManager$reportIssue$12.L$0 = reportIssue;
                    supportSubmissionManager$reportIssue$12.label = 1;
                    obj = encodeAttachment(attachment, supportSubmissionManager$reportIssue$12);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        reportIssue = (SupportSubmissionRequest.ReportIssue) supportSubmissionManager$reportIssue$12.L$0;
                        AbstractC3244b.m14748b(obj);
                        return outcomeOf(reportIssue.getKey().getId(), ((Boolean) obj).booleanValue());
                    }
                    reportIssue = (SupportSubmissionRequest.ReportIssue) supportSubmissionManager$reportIssue$12.L$0;
                    AbstractC3244b.m14748b(obj);
                }
                encodedAttachment = (EncodedAttachment) obj;
                if (encodedAttachment != null) {
                    return failed(reportIssue.getKey().getId(), SupportSubmissionFailure.ATTACHMENT);
                }
                SupportRepository supportRepository = (SupportRepository) ((te1) this.supportRepository).get();
                String subject = reportIssue.getSubject();
                String body = reportIssue.getBody();
                String base64 = encodedAttachment.getBase64();
                String mimeType = encodedAttachment.getMimeType();
                String appVersion = reportIssue.getAppVersion();
                supportSubmissionManager$reportIssue$12.L$0 = reportIssue;
                supportSubmissionManager$reportIssue$12.L$1 = null;
                supportSubmissionManager$reportIssue$12.label = 2;
                obj = supportRepository.reportIssue(subject, body, base64, mimeType, appVersion, supportSubmissionManager$reportIssue$12);
            }
        }
        supportSubmissionManager$reportIssue$1 = new SupportSubmissionManager$reportIssue$1(this, nv0Var);
        SupportSubmissionManager$reportIssue$1 supportSubmissionManager$reportIssue$122 = supportSubmissionManager$reportIssue$1;
        Object obj3 = supportSubmissionManager$reportIssue$122.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = supportSubmissionManager$reportIssue$122.label;
        if (i != 0) {
        }
        encodedAttachment = (EncodedAttachment) obj3;
        if (encodedAttachment != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object reportTranscription(SupportSubmissionRequest.ReportTranscription reportTranscription, nv0<? super SupportSubmissionOutcome> nv0Var) {
        SupportSubmissionManager$reportTranscription$1 supportSubmissionManager$reportTranscription$1;
        int i;
        Object obj;
        SupportSubmissionRequest.ReportTranscription reportTranscription2;
        TranscriptionHistoryEntity transcriptionHistoryEntity;
        String str;
        SupportSubmissionRequest.ReportTranscription reportTranscription3;
        if (nv0Var instanceof SupportSubmissionManager$reportTranscription$1) {
            supportSubmissionManager$reportTranscription$1 = (SupportSubmissionManager$reportTranscription$1) nv0Var;
            int i2 = supportSubmissionManager$reportTranscription$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                supportSubmissionManager$reportTranscription$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = supportSubmissionManager$reportTranscription$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = supportSubmissionManager$reportTranscription$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj2);
                    TranscribeRepository transcribeRepository = (TranscribeRepository) ((te1) this.transcribeRepository).get();
                    String transcriptId = reportTranscription.getTranscriptId();
                    supportSubmissionManager$reportTranscription$1.L$0 = reportTranscription;
                    supportSubmissionManager$reportTranscription$1.label = 1;
                    Object ensureUploadedForReport = transcribeRepository.ensureUploadedForReport(transcriptId, supportSubmissionManager$reportTranscription$1);
                    if (ensureUploadedForReport == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj = ensureUploadedForReport;
                    reportTranscription2 = reportTranscription;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        reportTranscription3 = (SupportSubmissionRequest.ReportTranscription) supportSubmissionManager$reportTranscription$1.L$0;
                        AbstractC3244b.m14748b(obj2);
                        return outcomeOf(reportTranscription3.getKey().getId(), ((Boolean) obj2).booleanValue());
                    }
                    SupportSubmissionRequest.ReportTranscription reportTranscription4 = (SupportSubmissionRequest.ReportTranscription) supportSubmissionManager$reportTranscription$1.L$0;
                    AbstractC3244b.m14748b(obj2);
                    obj = obj2;
                    reportTranscription2 = reportTranscription4;
                }
                transcriptionHistoryEntity = (TranscriptionHistoryEntity) obj;
                if (transcriptionHistoryEntity != null) {
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("Report aborted: could not sync transcript ", reportTranscription2.getTranscriptId()), (Throwable) null, 4, (Object) null);
                    return failed(reportTranscription2.getKey().getId(), SupportSubmissionFailure.TRANSCRIPT_SYNC);
                }
                Set<String> stringSet = this.sharedPrefsManager.getStringSet(PreferenceKeys.KEY_PREFERRED_LANGUAGES, EmptySet.f27313d);
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = stringSet.iterator();
                while (it.hasNext()) {
                    String displayName = Language.INSTANCE.getDisplayName((String) it.next());
                    if (displayName != null) {
                        arrayList.add(displayName);
                    }
                }
                ArrayList arrayList2 = !arrayList.isEmpty() ? arrayList : null;
                SupportRepository supportRepository = (SupportRepository) ((te1) this.supportRepository).get();
                UserMetadata m5144s0 = ((AuthenticatorRepository) ((te1) this.authenticatorRepository).get()).m5144s0();
                if (m5144s0 == null || (str = m5144s0.getEmail()) == null) {
                    str = "";
                }
                String transcriptId2 = reportTranscription2.getTranscriptId();
                String feedback = reportTranscription2.getFeedback();
                String status = transcriptionHistoryEntity.getStatus();
                String str2 = str;
                String asrText = transcriptionHistoryEntity.getAsrText();
                String llmText = transcriptionHistoryEntity.getLlmText();
                String transcriptionText = transcriptionHistoryEntity.getTranscriptionText();
                String audioFileName = transcriptionHistoryEntity.getAudioFileName();
                String id = TimeZone.getDefault().getID();
                String str3 = Build.MANUFACTURER + " " + Build.MODEL + ", " + SupportRepositoryKt.buildArchitectureString();
                String appVersion = reportTranscription2.getAppVersion();
                supportSubmissionManager$reportTranscription$1.L$0 = reportTranscription2;
                supportSubmissionManager$reportTranscription$1.L$1 = null;
                supportSubmissionManager$reportTranscription$1.L$2 = null;
                supportSubmissionManager$reportTranscription$1.label = 2;
                Object reportTranscription5 = supportRepository.reportTranscription(str2, transcriptId2, feedback, status, asrText, llmText, transcriptionText, audioFileName, id, str3, appVersion, arrayList2, supportSubmissionManager$reportTranscription$1);
                if (reportTranscription5 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                reportTranscription3 = reportTranscription2;
                obj2 = reportTranscription5;
                return outcomeOf(reportTranscription3.getKey().getId(), ((Boolean) obj2).booleanValue());
            }
        }
        supportSubmissionManager$reportTranscription$1 = new SupportSubmissionManager$reportTranscription$1(this, nv0Var);
        Object obj22 = supportSubmissionManager$reportTranscription$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = supportSubmissionManager$reportTranscription$1.label;
        if (i != 0) {
        }
        transcriptionHistoryEntity = (TranscriptionHistoryEntity) obj;
        if (transcriptionHistoryEntity != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a2, code lost:
    
        if (r8 == r1) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object runSubmission(SupportSubmissionRequest supportSubmissionRequest, nv0<? super SupportSubmissionOutcome> nv0Var) {
        SupportSubmissionManager$runSubmission$1 supportSubmissionManager$runSubmission$1;
        int i;
        try {
            if (nv0Var instanceof SupportSubmissionManager$runSubmission$1) {
                supportSubmissionManager$runSubmission$1 = (SupportSubmissionManager$runSubmission$1) nv0Var;
                int i2 = supportSubmissionManager$runSubmission$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    supportSubmissionManager$runSubmission$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = supportSubmissionManager$runSubmission$1.result;
                    Object obj2 = CoroutineSingletons.f27361d;
                    i = supportSubmissionManager$runSubmission$1.label;
                    if (i == 0) {
                        if (i == 1) {
                            AbstractC3244b.m14748b(obj);
                            return (SupportSubmissionOutcome) obj;
                        }
                        if (i == 2) {
                            AbstractC3244b.m14748b(obj);
                            return (SupportSubmissionOutcome) obj;
                        }
                        if (i != 3) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                        return (SupportSubmissionOutcome) obj;
                    }
                    AbstractC3244b.m14748b(obj);
                    char c = 0;
                    Objects.checkIndex(0, 4);
                    if (supportSubmissionRequest == null) {
                        c = 65535;
                    } else if (!(supportSubmissionRequest instanceof SupportSubmissionRequest.ReportIssue)) {
                        c = supportSubmissionRequest instanceof SupportSubmissionRequest.ShareFeedback ? (char) 1 : supportSubmissionRequest instanceof SupportSubmissionRequest.ReportTranscription ? (char) 2 : (char) 65534;
                    }
                    if (c != 0) {
                        if (c == 1) {
                            supportSubmissionManager$runSubmission$1.L$0 = supportSubmissionRequest;
                            supportSubmissionManager$runSubmission$1.label = 2;
                            obj = shareFeedback((SupportSubmissionRequest.ShareFeedback) supportSubmissionRequest, supportSubmissionManager$runSubmission$1);
                            if (obj == obj2) {
                            }
                            return (SupportSubmissionOutcome) obj;
                        }
                        if (c != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        supportSubmissionManager$runSubmission$1.L$0 = supportSubmissionRequest;
                        supportSubmissionManager$runSubmission$1.label = 3;
                        obj = reportTranscription((SupportSubmissionRequest.ReportTranscription) supportSubmissionRequest, supportSubmissionManager$runSubmission$1);
                        if (obj == obj2) {
                        }
                        return (SupportSubmissionOutcome) obj;
                    }
                    supportSubmissionManager$runSubmission$1.L$0 = supportSubmissionRequest;
                    supportSubmissionManager$runSubmission$1.label = 1;
                    obj = reportIssue((SupportSubmissionRequest.ReportIssue) supportSubmissionRequest, supportSubmissionManager$runSubmission$1);
                    return obj2;
                }
            }
            if (i == 0) {
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Support submission " + supportSubmissionRequest.getKey() + " threw", th);
            return failed(supportSubmissionRequest.getKey().getId(), SupportSubmissionFailure.SUBMISSION);
        }
        supportSubmissionManager$runSubmission$1 = new SupportSubmissionManager$runSubmission$1(this, nv0Var);
        Object obj3 = supportSubmissionManager$runSubmission$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = supportSubmissionManager$runSubmission$1.label;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0090, code lost:
    
        if (r10 == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0092, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        if (r10 == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object shareFeedback(SupportSubmissionRequest.ShareFeedback shareFeedback, nv0<? super SupportSubmissionOutcome> nv0Var) {
        SupportSubmissionManager$shareFeedback$1 supportSubmissionManager$shareFeedback$1;
        int i;
        EncodedAttachment encodedAttachment;
        if (nv0Var instanceof SupportSubmissionManager$shareFeedback$1) {
            supportSubmissionManager$shareFeedback$1 = (SupportSubmissionManager$shareFeedback$1) nv0Var;
            int i2 = supportSubmissionManager$shareFeedback$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                supportSubmissionManager$shareFeedback$1.label = i2 - Integer.MIN_VALUE;
                SupportSubmissionManager$shareFeedback$1 supportSubmissionManager$shareFeedback$12 = supportSubmissionManager$shareFeedback$1;
                Object obj = supportSubmissionManager$shareFeedback$12.result;
                Object obj2 = CoroutineSingletons.f27361d;
                i = supportSubmissionManager$shareFeedback$12.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    SupportAttachment attachment = shareFeedback.getAttachment();
                    supportSubmissionManager$shareFeedback$12.L$0 = shareFeedback;
                    supportSubmissionManager$shareFeedback$12.label = 1;
                    obj = encodeAttachment(attachment, supportSubmissionManager$shareFeedback$12);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        shareFeedback = (SupportSubmissionRequest.ShareFeedback) supportSubmissionManager$shareFeedback$12.L$0;
                        AbstractC3244b.m14748b(obj);
                        return outcomeOf(shareFeedback.getKey().getId(), ((Boolean) obj).booleanValue());
                    }
                    shareFeedback = (SupportSubmissionRequest.ShareFeedback) supportSubmissionManager$shareFeedback$12.L$0;
                    AbstractC3244b.m14748b(obj);
                }
                encodedAttachment = (EncodedAttachment) obj;
                if (encodedAttachment != null) {
                    return failed(shareFeedback.getKey().getId(), SupportSubmissionFailure.ATTACHMENT);
                }
                SupportRepository supportRepository = (SupportRepository) ((te1) this.supportRepository).get();
                String feedback = shareFeedback.getFeedback();
                String appVersion = shareFeedback.getAppVersion();
                String base64 = encodedAttachment.getBase64();
                String mimeType = encodedAttachment.getMimeType();
                supportSubmissionManager$shareFeedback$12.L$0 = shareFeedback;
                supportSubmissionManager$shareFeedback$12.L$1 = null;
                supportSubmissionManager$shareFeedback$12.label = 2;
                obj = supportRepository.sendFeedbackToSlack(feedback, appVersion, base64, mimeType, supportSubmissionManager$shareFeedback$12);
            }
        }
        supportSubmissionManager$shareFeedback$1 = new SupportSubmissionManager$shareFeedback$1(this, nv0Var);
        SupportSubmissionManager$shareFeedback$1 supportSubmissionManager$shareFeedback$122 = supportSubmissionManager$shareFeedback$1;
        Object obj3 = supportSubmissionManager$shareFeedback$122.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = supportSubmissionManager$shareFeedback$122.label;
        if (i != 0) {
        }
        encodedAttachment = (EncodedAttachment) obj3;
        if (encodedAttachment != null) {
        }
    }

    private final List<PendingSupportOutcome> trimmedToCap(List<PendingSupportOutcome> list) {
        if (list.size() <= 8) {
            return list;
        }
        Iterator<PendingSupportOutcome> it = list.iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (it.next().getOutcome() instanceof SupportSubmissionOutcome.Succeeded) {
                break;
            }
            i2++;
        }
        if (i2 < 0) {
            return CollectionsKt.m14752I(1, list);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int i3 = i + 1;
            if (i < 0) {
                C3246b.m14806o();
                throw null;
            }
            if (i != i2) {
                arrayList.add(obj);
            }
            i = i3;
        }
        return arrayList;
    }

    public final void consumeOutcome(long sequence) {
        Object value;
        ArrayList arrayList;
        MutableStateFlow<List<PendingSupportOutcome>> mutableStateFlow = this._pendingOutcomes;
        do {
            value = mutableStateFlow.getValue();
            arrayList = new ArrayList();
            for (Object obj : (List) value) {
                if (((PendingSupportOutcome) obj).getSequence() != sequence) {
                    arrayList.add(obj);
                }
            }
        } while (!mutableStateFlow.mo15491d(value, arrayList));
    }

    public final StateFlow<Set<SupportSubmissionKey>> getInFlight() {
        return this.inFlight;
    }

    public final StateFlow<List<PendingSupportOutcome>> getPendingOutcomes() {
        return this.pendingOutcomes;
    }

    public final Deferred<SupportSubmissionOutcome> submit(SupportSubmissionRequest request) {
        request.getClass();
        if (claim(request.getKey())) {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Submitting " + request.getKey());
            return BuildersKt.m15238b(this.scope, null, new SupportSubmissionManager$submit$1(this, request, null), 3);
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Dropping duplicate submit for " + request.getKey());
        return null;
    }

    @Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/support/submission/SupportSubmissionManager$EncodedAttachment;", "", "base64", "", "mimeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBase64", "()Ljava/lang/String;", "getMimeType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class EncodedAttachment {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final EncodedAttachment NONE = new EncodedAttachment(null, null);
        private final String base64;
        private final String mimeType;

        public EncodedAttachment(String str, String str2) {
            this.base64 = str;
            this.mimeType = str2;
        }

        public static /* synthetic */ EncodedAttachment copy$default(EncodedAttachment encodedAttachment, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = encodedAttachment.base64;
            }
            if ((i & 2) != 0) {
                str2 = encodedAttachment.mimeType;
            }
            return encodedAttachment.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getBase64() {
            return this.base64;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMimeType() {
            return this.mimeType;
        }

        public final EncodedAttachment copy(String base64, String mimeType) {
            return new EncodedAttachment(base64, mimeType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EncodedAttachment)) {
                return false;
            }
            EncodedAttachment encodedAttachment = (EncodedAttachment) other;
            return Intrinsics.m14858c(this.base64, encodedAttachment.base64) && Intrinsics.m14858c(this.mimeType, encodedAttachment.mimeType);
        }

        public final String getBase64() {
            return this.base64;
        }

        public final String getMimeType() {
            return this.mimeType;
        }

        public int hashCode() {
            String str = this.base64;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.mimeType;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return db0.m9161k("EncodedAttachment(base64=", this.base64, ", mimeType=", this.mimeType, ")");
        }

        @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/support/submission/SupportSubmissionManager$EncodedAttachment$Companion;", "", "<init>", "()V", "NONE", "Lcom/wispr/support/submission/SupportSubmissionManager$EncodedAttachment;", "getNONE", "()Lcom/wispr/support/submission/SupportSubmissionManager$EncodedAttachment;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final EncodedAttachment getNONE() {
                return EncodedAttachment.NONE;
            }

            private Companion() {
            }
        }
    }

    public /* synthetic */ SupportSubmissionManager(x63 x63Var, x63 x63Var2, x63 x63Var3, SharedPrefsManager sharedPrefsManager, SupportAttachmentReader supportAttachmentReader, CoroutineScope coroutineScope, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(x63Var, x63Var2, x63Var3, sharedPrefsManager, supportAttachmentReader, coroutineScope, (i & 64) != 0 ? C19601.INSTANCE : function0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SupportSubmissionManager(x63 x63Var, x63 x63Var2, x63 x63Var3, SharedPrefsManager sharedPrefsManager, SupportAttachmentReader supportAttachmentReader) {
        this(x63Var, x63Var2, x63Var3, sharedPrefsManager, supportAttachmentReader, CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) r0, DefaultIoScheduler.f29260e)), r8, 64, null);
        x63Var.getClass();
        x63Var2.getClass();
        x63Var3.getClass();
        sharedPrefsManager.getClass();
        supportAttachmentReader.getClass();
        Job m15376b = SupervisorKt.m15376b();
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        Function0 function0 = null;
    }
}

// ===== FILE: com/wispr/support/submission/SupportSubmissionManagerKt.java =====
package com.wispr.support.submission;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0002"}, m14736d2 = {"MAX_PENDING_OUTCOMES", "", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SupportSubmissionManagerKt {
    private static final int MAX_PENDING_OUTCOMES = 8;
}

// ===== FILE: com/wispr/support/submission/SupportSubmissionManager_Factory.java =====
package com.wispr.support.submission;

import com.wispr.data.preferences.SharedPrefsManager;
import p000.te1;
import p000.x63;
import p000.xw4;

/* loaded from: classes3.dex */
public final class SupportSubmissionManager_Factory implements xw4 {
    private final xw4 attachmentReaderProvider;
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 sharedPrefsManagerProvider;
    private final xw4 supportRepositoryProvider;
    private final xw4 transcribeRepositoryProvider;

    private SupportSubmissionManager_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5) {
        this.supportRepositoryProvider = xw4Var;
        this.transcribeRepositoryProvider = xw4Var2;
        this.authenticatorRepositoryProvider = xw4Var3;
        this.sharedPrefsManagerProvider = xw4Var4;
        this.attachmentReaderProvider = xw4Var5;
    }

    public static SupportSubmissionManager_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5) {
        return new SupportSubmissionManager_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5);
    }

    public static SupportSubmissionManager newInstance(x63 x63Var, x63 x63Var2, x63 x63Var3, SharedPrefsManager sharedPrefsManager, SupportAttachmentReader supportAttachmentReader) {
        return new SupportSubmissionManager(x63Var, x63Var2, x63Var3, sharedPrefsManager, supportAttachmentReader);
    }

    @Override // p000.yw4
    public SupportSubmissionManager get() {
        return newInstance(te1.m19405a(this.supportRepositoryProvider), te1.m19405a(this.transcribeRepositoryProvider), te1.m19405a(this.authenticatorRepositoryProvider), (SharedPrefsManager) this.sharedPrefsManagerProvider.get(), (SupportAttachmentReader) this.attachmentReaderProvider.get());
    }
}

// ===== FILE: com/wispr/support/submission/SupportSubmissionOutcome.java =====
package com.wispr.support.submission;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\nÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/support/submission/SupportSubmissionOutcome;", "", DiagnosticsEntry.ID_KEY, "Lcom/wispr/support/submission/SupportSubmissionId;", "getId", "()Lcom/wispr/support/submission/SupportSubmissionId;", "Succeeded", "Failed", "Lcom/wispr/support/submission/SupportSubmissionOutcome$Failed;", "Lcom/wispr/support/submission/SupportSubmissionOutcome$Succeeded;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface SupportSubmissionOutcome {

    @Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/support/submission/SupportSubmissionOutcome$Failed;", "Lcom/wispr/support/submission/SupportSubmissionOutcome;", DiagnosticsEntry.ID_KEY, "Lcom/wispr/support/submission/SupportSubmissionId;", "reason", "Lcom/wispr/support/submission/SupportSubmissionFailure;", "<init>", "(Lcom/wispr/support/submission/SupportSubmissionId;Lcom/wispr/support/submission/SupportSubmissionFailure;)V", "getId", "()Lcom/wispr/support/submission/SupportSubmissionId;", "getReason", "()Lcom/wispr/support/submission/SupportSubmissionFailure;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Failed implements SupportSubmissionOutcome {
        private final SupportSubmissionId id;
        private final SupportSubmissionFailure reason;

        public Failed(SupportSubmissionId supportSubmissionId, SupportSubmissionFailure supportSubmissionFailure) {
            supportSubmissionId.getClass();
            supportSubmissionFailure.getClass();
            this.id = supportSubmissionId;
            this.reason = supportSubmissionFailure;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, SupportSubmissionId supportSubmissionId, SupportSubmissionFailure supportSubmissionFailure, int i, Object obj) {
            if ((i & 1) != 0) {
                supportSubmissionId = failed.id;
            }
            if ((i & 2) != 0) {
                supportSubmissionFailure = failed.reason;
            }
            return failed.copy(supportSubmissionId, supportSubmissionFailure);
        }

        /* renamed from: component1, reason: from getter */
        public final SupportSubmissionId getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final SupportSubmissionFailure getReason() {
            return this.reason;
        }

        public final Failed copy(SupportSubmissionId id, SupportSubmissionFailure reason) {
            id.getClass();
            reason.getClass();
            return new Failed(id, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return this.id == failed.id && this.reason == failed.reason;
        }

        @Override // com.wispr.support.submission.SupportSubmissionOutcome
        public SupportSubmissionId getId() {
            return this.id;
        }

        public final SupportSubmissionFailure getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode() + (this.id.hashCode() * 31);
        }

        public String toString() {
            return "Failed(id=" + this.id + ", reason=" + this.reason + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/support/submission/SupportSubmissionOutcome$Succeeded;", "Lcom/wispr/support/submission/SupportSubmissionOutcome;", DiagnosticsEntry.ID_KEY, "Lcom/wispr/support/submission/SupportSubmissionId;", "<init>", "(Lcom/wispr/support/submission/SupportSubmissionId;)V", "getId", "()Lcom/wispr/support/submission/SupportSubmissionId;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Succeeded implements SupportSubmissionOutcome {
        private final SupportSubmissionId id;

        public Succeeded(SupportSubmissionId supportSubmissionId) {
            supportSubmissionId.getClass();
            this.id = supportSubmissionId;
        }

        public static /* synthetic */ Succeeded copy$default(Succeeded succeeded, SupportSubmissionId supportSubmissionId, int i, Object obj) {
            if ((i & 1) != 0) {
                supportSubmissionId = succeeded.id;
            }
            return succeeded.copy(supportSubmissionId);
        }

        /* renamed from: component1, reason: from getter */
        public final SupportSubmissionId getId() {
            return this.id;
        }

        public final Succeeded copy(SupportSubmissionId id) {
            id.getClass();
            return new Succeeded(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Succeeded) && this.id == ((Succeeded) other).id;
        }

        @Override // com.wispr.support.submission.SupportSubmissionOutcome
        public SupportSubmissionId getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return "Succeeded(id=" + this.id + ")";
        }
    }

    SupportSubmissionId getId();
}

// ===== FILE: com/wispr/support/submission/SupportSubmissionRequest.java =====
package com.wispr.support.submission;

import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.db0;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/support/submission/SupportSubmissionRequest;", "", SubscriberAttributeKt.JSON_NAME_KEY, "Lcom/wispr/support/submission/SupportSubmissionKey;", "getKey", "()Lcom/wispr/support/submission/SupportSubmissionKey;", "ReportIssue", "ShareFeedback", "ReportTranscription", "Lcom/wispr/support/submission/SupportSubmissionRequest$ReportIssue;", "Lcom/wispr/support/submission/SupportSubmissionRequest$ReportTranscription;", "Lcom/wispr/support/submission/SupportSubmissionRequest$ShareFeedback;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface SupportSubmissionRequest {

    @Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, m14736d2 = {"Lcom/wispr/support/submission/SupportSubmissionRequest$ReportIssue;", "Lcom/wispr/support/submission/SupportSubmissionRequest;", "subject", "", CustomerIOPushNotificationHandler.BODY_KEY, "attachment", "Lcom/wispr/support/submission/SupportAttachment;", DeviceDimensionProvider.KEY_APP_VERSION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wispr/support/submission/SupportAttachment;Ljava/lang/String;)V", "getSubject", "()Ljava/lang/String;", "getBody", "getAttachment", "()Lcom/wispr/support/submission/SupportAttachment;", "getAppVersion", SubscriberAttributeKt.JSON_NAME_KEY, "Lcom/wispr/support/submission/SupportSubmissionKey;", "getKey", "()Lcom/wispr/support/submission/SupportSubmissionKey;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class ReportIssue implements SupportSubmissionRequest {
        private final String appVersion;
        private final SupportAttachment attachment;
        private final String body;
        private final SupportSubmissionKey key;
        private final String subject;

        public ReportIssue(String str, String str2, SupportAttachment supportAttachment, String str3) {
            xp5.m20991w(str, str2, str3);
            this.subject = str;
            this.body = str2;
            this.attachment = supportAttachment;
            this.appVersion = str3;
            this.key = new SupportSubmissionKey(SupportSubmissionId.REPORT_ISSUE, null, 2, null);
        }

        public static /* synthetic */ ReportIssue copy$default(ReportIssue reportIssue, String str, String str2, SupportAttachment supportAttachment, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = reportIssue.subject;
            }
            if ((i & 2) != 0) {
                str2 = reportIssue.body;
            }
            if ((i & 4) != 0) {
                supportAttachment = reportIssue.attachment;
            }
            if ((i & 8) != 0) {
                str3 = reportIssue.appVersion;
            }
            return reportIssue.copy(str, str2, supportAttachment, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getSubject() {
            return this.subject;
        }

        /* renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* renamed from: component3, reason: from getter */
        public final SupportAttachment getAttachment() {
            return this.attachment;
        }

        /* renamed from: component4, reason: from getter */
        public final String getAppVersion() {
            return this.appVersion;
        }

        public final ReportIssue copy(String subject, String body, SupportAttachment attachment, String appVersion) {
            subject.getClass();
            body.getClass();
            appVersion.getClass();
            return new ReportIssue(subject, body, attachment, appVersion);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReportIssue)) {
                return false;
            }
            ReportIssue reportIssue = (ReportIssue) other;
            return Intrinsics.m14858c(this.subject, reportIssue.subject) && Intrinsics.m14858c(this.body, reportIssue.body) && Intrinsics.m14858c(this.attachment, reportIssue.attachment) && Intrinsics.m14858c(this.appVersion, reportIssue.appVersion);
        }

        public final String getAppVersion() {
            return this.appVersion;
        }

        public final SupportAttachment getAttachment() {
            return this.attachment;
        }

        public final String getBody() {
            return this.body;
        }

        @Override // com.wispr.support.submission.SupportSubmissionRequest
        public SupportSubmissionKey getKey() {
            return this.key;
        }

        public final String getSubject() {
            return this.subject;
        }

        public int hashCode() {
            int m20974f = xp5.m20974f(this.subject.hashCode() * 31, this.body, 31);
            SupportAttachment supportAttachment = this.attachment;
            return this.appVersion.hashCode() + ((m20974f + (supportAttachment == null ? 0 : supportAttachment.hashCode())) * 31);
        }

        public String toString() {
            String str = this.subject;
            String str2 = this.body;
            SupportAttachment supportAttachment = this.attachment;
            String str3 = this.appVersion;
            StringBuilder m11491m = AbstractC2387g.m11491m("ReportIssue(subject=", str, ", body=", str2, ", attachment=");
            m11491m.append(supportAttachment);
            m11491m.append(", appVersion=");
            m11491m.append(str3);
            m11491m.append(")");
            return m11491m.toString();
        }
    }

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/support/submission/SupportSubmissionRequest$ReportTranscription;", "Lcom/wispr/support/submission/SupportSubmissionRequest;", "transcriptId", "", "feedback", DeviceDimensionProvider.KEY_APP_VERSION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTranscriptId", "()Ljava/lang/String;", "getFeedback", "getAppVersion", SubscriberAttributeKt.JSON_NAME_KEY, "Lcom/wispr/support/submission/SupportSubmissionKey;", "getKey", "()Lcom/wispr/support/submission/SupportSubmissionKey;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class ReportTranscription implements SupportSubmissionRequest {
        private final String appVersion;
        private final String feedback;
        private final SupportSubmissionKey key;
        private final String transcriptId;

        public ReportTranscription(String str, String str2, String str3) {
            xp5.m20991w(str, str2, str3);
            this.transcriptId = str;
            this.feedback = str2;
            this.appVersion = str3;
            this.key = new SupportSubmissionKey(SupportSubmissionId.REPORT_TRANSCRIPTION, str);
        }

        public static /* synthetic */ ReportTranscription copy$default(ReportTranscription reportTranscription, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = reportTranscription.transcriptId;
            }
            if ((i & 2) != 0) {
                str2 = reportTranscription.feedback;
            }
            if ((i & 4) != 0) {
                str3 = reportTranscription.appVersion;
            }
            return reportTranscription.copy(str, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTranscriptId() {
            return this.transcriptId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getFeedback() {
            return this.feedback;
        }

        /* renamed from: component3, reason: from getter */
        public final String getAppVersion() {
            return this.appVersion;
        }

        public final ReportTranscription copy(String transcriptId, String feedback, String appVersion) {
            transcriptId.getClass();
            feedback.getClass();
            appVersion.getClass();
            return new ReportTranscription(transcriptId, feedback, appVersion);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReportTranscription)) {
                return false;
            }
            ReportTranscription reportTranscription = (ReportTranscription) other;
            return Intrinsics.m14858c(this.transcriptId, reportTranscription.transcriptId) && Intrinsics.m14858c(this.feedback, reportTranscription.feedback) && Intrinsics.m14858c(this.appVersion, reportTranscription.appVersion);
        }

        public final String getAppVersion() {
            return this.appVersion;
        }

        public final String getFeedback() {
            return this.feedback;
        }

        @Override // com.wispr.support.submission.SupportSubmissionRequest
        public SupportSubmissionKey getKey() {
            return this.key;
        }

        public final String getTranscriptId() {
            return this.transcriptId;
        }

        public int hashCode() {
            return this.appVersion.hashCode() + xp5.m20974f(this.transcriptId.hashCode() * 31, this.feedback, 31);
        }

        public String toString() {
            String str = this.transcriptId;
            String str2 = this.feedback;
            return db0.m9165o(AbstractC2387g.m11491m("ReportTranscription(transcriptId=", str, ", feedback=", str2, ", appVersion="), this.appVersion, ")");
        }
    }

    @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J)\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/support/submission/SupportSubmissionRequest$ShareFeedback;", "Lcom/wispr/support/submission/SupportSubmissionRequest;", "feedback", "", "attachment", "Lcom/wispr/support/submission/SupportAttachment;", DeviceDimensionProvider.KEY_APP_VERSION, "<init>", "(Ljava/lang/String;Lcom/wispr/support/submission/SupportAttachment;Ljava/lang/String;)V", "getFeedback", "()Ljava/lang/String;", "getAttachment", "()Lcom/wispr/support/submission/SupportAttachment;", "getAppVersion", SubscriberAttributeKt.JSON_NAME_KEY, "Lcom/wispr/support/submission/SupportSubmissionKey;", "getKey", "()Lcom/wispr/support/submission/SupportSubmissionKey;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class ShareFeedback implements SupportSubmissionRequest {
        private final String appVersion;
        private final SupportAttachment attachment;
        private final String feedback;
        private final SupportSubmissionKey key;

        public ShareFeedback(String str, SupportAttachment supportAttachment, String str2) {
            str.getClass();
            str2.getClass();
            this.feedback = str;
            this.attachment = supportAttachment;
            this.appVersion = str2;
            this.key = new SupportSubmissionKey(SupportSubmissionId.SHARE_FEEDBACK, null, 2, null);
        }

        public static /* synthetic */ ShareFeedback copy$default(ShareFeedback shareFeedback, String str, SupportAttachment supportAttachment, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = shareFeedback.feedback;
            }
            if ((i & 2) != 0) {
                supportAttachment = shareFeedback.attachment;
            }
            if ((i & 4) != 0) {
                str2 = shareFeedback.appVersion;
            }
            return shareFeedback.copy(str, supportAttachment, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getFeedback() {
            return this.feedback;
        }

        /* renamed from: component2, reason: from getter */
        public final SupportAttachment getAttachment() {
            return this.attachment;
        }

        /* renamed from: component3, reason: from getter */
        public final String getAppVersion() {
            return this.appVersion;
        }

        public final ShareFeedback copy(String feedback, SupportAttachment attachment, String appVersion) {
            feedback.getClass();
            appVersion.getClass();
            return new ShareFeedback(feedback, attachment, appVersion);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShareFeedback)) {
                return false;
            }
            ShareFeedback shareFeedback = (ShareFeedback) other;
            return Intrinsics.m14858c(this.feedback, shareFeedback.feedback) && Intrinsics.m14858c(this.attachment, shareFeedback.attachment) && Intrinsics.m14858c(this.appVersion, shareFeedback.appVersion);
        }

        public final String getAppVersion() {
            return this.appVersion;
        }

        public final SupportAttachment getAttachment() {
            return this.attachment;
        }

        public final String getFeedback() {
            return this.feedback;
        }

        @Override // com.wispr.support.submission.SupportSubmissionRequest
        public SupportSubmissionKey getKey() {
            return this.key;
        }

        public int hashCode() {
            int hashCode = this.feedback.hashCode() * 31;
            SupportAttachment supportAttachment = this.attachment;
            return this.appVersion.hashCode() + ((hashCode + (supportAttachment == null ? 0 : supportAttachment.hashCode())) * 31);
        }

        public String toString() {
            String str = this.feedback;
            SupportAttachment supportAttachment = this.attachment;
            String str2 = this.appVersion;
            StringBuilder sb = new StringBuilder("ShareFeedback(feedback=");
            sb.append(str);
            sb.append(", attachment=");
            sb.append(supportAttachment);
            sb.append(", appVersion=");
            return db0.m9165o(sb, str2, ")");
        }
    }

    SupportSubmissionKey getKey();
}
