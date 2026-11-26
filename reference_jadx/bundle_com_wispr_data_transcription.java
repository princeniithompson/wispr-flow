
// ===== FILE: com/wispr/data/transcription/FallbackReason.java =====
package com.wispr.data.transcription;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/data/transcription/FallbackReason;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "WebsocketError", "ServerError", "PongTimeout", "ReceiveError", "ErrorResponse", "AuthErrorTextResponse", "ErrorTextResponse", "ConnectionError", "GrpcError", "GrpcTimeout", "GrpcConnectFail", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class FallbackReason {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ FallbackReason[] $VALUES;
    private final String key;
    public static final FallbackReason WebsocketError = new FallbackReason("WebsocketError", 0, "websocket_error");
    public static final FallbackReason ServerError = new FallbackReason("ServerError", 1, "server_error");
    public static final FallbackReason PongTimeout = new FallbackReason("PongTimeout", 2, "pong_timeout");
    public static final FallbackReason ReceiveError = new FallbackReason("ReceiveError", 3, "receive_error");
    public static final FallbackReason ErrorResponse = new FallbackReason("ErrorResponse", 4, "error_response");
    public static final FallbackReason AuthErrorTextResponse = new FallbackReason("AuthErrorTextResponse", 5, "auth_error_text_response");
    public static final FallbackReason ErrorTextResponse = new FallbackReason("ErrorTextResponse", 6, "error_text_response");
    public static final FallbackReason ConnectionError = new FallbackReason("ConnectionError", 7, "connection_error");
    public static final FallbackReason GrpcError = new FallbackReason("GrpcError", 8, "grpc_error");
    public static final FallbackReason GrpcTimeout = new FallbackReason("GrpcTimeout", 9, "grpc_timeout");
    public static final FallbackReason GrpcConnectFail = new FallbackReason("GrpcConnectFail", 10, "grpc_connect_fail");

    private static final /* synthetic */ FallbackReason[] $values() {
        return new FallbackReason[]{WebsocketError, ServerError, PongTimeout, ReceiveError, ErrorResponse, AuthErrorTextResponse, ErrorTextResponse, ConnectionError, GrpcError, GrpcTimeout, GrpcConnectFail};
    }

    static {
        FallbackReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private FallbackReason(String str, int i, String str2) {
        this.key = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static FallbackReason valueOf(String str) {
        return (FallbackReason) Enum.valueOf(FallbackReason.class, str);
    }

    public static FallbackReason[] values() {
        return (FallbackReason[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }
}

// ===== FILE: com/wispr/data/transcription/FileTranscribeResult.java =====
package com.wispr.data.transcription;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/transcription/FileTranscribeResult;", "", "audioFilePath", "", "transcribeResult", "Lcom/wispr/data/transcription/TranscribeResult;", "<init>", "(Ljava/lang/String;Lcom/wispr/data/transcription/TranscribeResult;)V", "getAudioFilePath", "()Ljava/lang/String;", "getTranscribeResult", "()Lcom/wispr/data/transcription/TranscribeResult;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class FileTranscribeResult {
    private final String audioFilePath;
    private final TranscribeResult transcribeResult;

    public FileTranscribeResult(String str, TranscribeResult transcribeResult) {
        str.getClass();
        transcribeResult.getClass();
        this.audioFilePath = str;
        this.transcribeResult = transcribeResult;
    }

    public final String getAudioFilePath() {
        return this.audioFilePath;
    }

    public final TranscribeResult getTranscribeResult() {
        return this.transcribeResult;
    }
}

// ===== FILE: com/wispr/data/transcription/ServerTranscriptionStats.java =====
package com.wispr.data.transcription;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J>\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u001e"}, m14736d2 = {"Lcom/wispr/data/transcription/ServerTranscriptionStats;", "", "transcriptOrigin", "", "calledExternalAsr", "", "numWordsCorrected", "", "numDictionaryReplacements", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getTranscriptOrigin", "()Ljava/lang/String;", "getCalledExternalAsr", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNumWordsCorrected", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNumDictionaryReplacements", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/wispr/data/transcription/ServerTranscriptionStats;", "equals", "other", "hashCode", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ServerTranscriptionStats {
    private final Boolean calledExternalAsr;
    private final Integer numDictionaryReplacements;
    private final Integer numWordsCorrected;
    private final String transcriptOrigin;

    public ServerTranscriptionStats(String str, Boolean bool, Integer num, Integer num2) {
        this.transcriptOrigin = str;
        this.calledExternalAsr = bool;
        this.numWordsCorrected = num;
        this.numDictionaryReplacements = num2;
    }

    public static /* synthetic */ ServerTranscriptionStats copy$default(ServerTranscriptionStats serverTranscriptionStats, String str, Boolean bool, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = serverTranscriptionStats.transcriptOrigin;
        }
        if ((i & 2) != 0) {
            bool = serverTranscriptionStats.calledExternalAsr;
        }
        if ((i & 4) != 0) {
            num = serverTranscriptionStats.numWordsCorrected;
        }
        if ((i & 8) != 0) {
            num2 = serverTranscriptionStats.numDictionaryReplacements;
        }
        return serverTranscriptionStats.copy(str, bool, num, num2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTranscriptOrigin() {
        return this.transcriptOrigin;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getCalledExternalAsr() {
        return this.calledExternalAsr;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getNumWordsCorrected() {
        return this.numWordsCorrected;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getNumDictionaryReplacements() {
        return this.numDictionaryReplacements;
    }

    public final ServerTranscriptionStats copy(String transcriptOrigin, Boolean calledExternalAsr, Integer numWordsCorrected, Integer numDictionaryReplacements) {
        return new ServerTranscriptionStats(transcriptOrigin, calledExternalAsr, numWordsCorrected, numDictionaryReplacements);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServerTranscriptionStats)) {
            return false;
        }
        ServerTranscriptionStats serverTranscriptionStats = (ServerTranscriptionStats) other;
        return Intrinsics.m14858c(this.transcriptOrigin, serverTranscriptionStats.transcriptOrigin) && Intrinsics.m14858c(this.calledExternalAsr, serverTranscriptionStats.calledExternalAsr) && Intrinsics.m14858c(this.numWordsCorrected, serverTranscriptionStats.numWordsCorrected) && Intrinsics.m14858c(this.numDictionaryReplacements, serverTranscriptionStats.numDictionaryReplacements);
    }

    public final Boolean getCalledExternalAsr() {
        return this.calledExternalAsr;
    }

    public final Integer getNumDictionaryReplacements() {
        return this.numDictionaryReplacements;
    }

    public final Integer getNumWordsCorrected() {
        return this.numWordsCorrected;
    }

    public final String getTranscriptOrigin() {
        return this.transcriptOrigin;
    }

    public int hashCode() {
        String str = this.transcriptOrigin;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.calledExternalAsr;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.numWordsCorrected;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.numDictionaryReplacements;
        return hashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "ServerTranscriptionStats(transcriptOrigin=" + this.transcriptOrigin + ", calledExternalAsr=" + this.calledExternalAsr + ", numWordsCorrected=" + this.numWordsCorrected + ", numDictionaryReplacements=" + this.numDictionaryReplacements + ")";
    }
}

// ===== FILE: com/wispr/data/transcription/TranscribeResult.java =====
package com.wispr.data.transcription;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0013R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0013¨\u0006 "}, m14736d2 = {"Lcom/wispr/data/transcription/TranscribeResult;", "", "transcription", "Lcom/wispr/data/transcription/Transcription;", "detectedLanguage", "", "audioDurationsNanos", "", "audioDurationsSeconds", "", "signatureStatus", "llmText", "serverStats", "Lcom/wispr/data/transcription/ServerTranscriptionStats;", "<init>", "(Lcom/wispr/data/transcription/Transcription;Ljava/lang/String;IJILjava/lang/String;Lcom/wispr/data/transcription/ServerTranscriptionStats;)V", "getTranscription", "()Lcom/wispr/data/transcription/Transcription;", "getDetectedLanguage", "()Ljava/lang/String;", "getAudioDurationsNanos", "()I", "getAudioDurationsSeconds", "()J", "getSignatureStatus", "getLlmText", "getServerStats", "()Lcom/wispr/data/transcription/ServerTranscriptionStats;", "plainText", "getPlainText", "htmlText", "getHtmlText", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class TranscribeResult {
    private final int audioDurationsNanos;
    private final long audioDurationsSeconds;
    private final String detectedLanguage;
    private final String llmText;
    private final ServerTranscriptionStats serverStats;
    private final int signatureStatus;
    private final Transcription transcription;

    public TranscribeResult(Transcription transcription, String str, int i, long j, int i2, String str2, ServerTranscriptionStats serverTranscriptionStats) {
        transcription.getClass();
        this.transcription = transcription;
        this.detectedLanguage = str;
        this.audioDurationsNanos = i;
        this.audioDurationsSeconds = j;
        this.signatureStatus = i2;
        this.llmText = str2;
        this.serverStats = serverTranscriptionStats;
    }

    public final int getAudioDurationsNanos() {
        return this.audioDurationsNanos;
    }

    public final long getAudioDurationsSeconds() {
        return this.audioDurationsSeconds;
    }

    public final String getDetectedLanguage() {
        return this.detectedLanguage;
    }

    public final String getHtmlText() {
        return this.transcription.getHtmlText();
    }

    public final String getLlmText() {
        return this.llmText;
    }

    public final String getPlainText() {
        return this.transcription.getPlainText();
    }

    public final ServerTranscriptionStats getServerStats() {
        return this.serverStats;
    }

    public final int getSignatureStatus() {
        return this.signatureStatus;
    }

    public final Transcription getTranscription() {
        return this.transcription;
    }

    public /* synthetic */ TranscribeResult(Transcription transcription, String str, int i, long j, int i2, String str2, ServerTranscriptionStats serverTranscriptionStats, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(transcription, str, i, j, i2, (i3 & 32) != 0 ? null : str2, (i3 & 64) != 0 ? null : serverTranscriptionStats);
    }
}

// ===== FILE: com/wispr/data/transcription/Transcription.java =====
package com.wispr.data.transcription;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, m14736d2 = {"Lcom/wispr/data/transcription/Transcription;", "", "plainText", "", "htmlText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPlainText", "()Ljava/lang/String;", "getHtmlText", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class Transcription {
    private final String htmlText;
    private final String plainText;

    public Transcription(String str, String str2) {
        this.plainText = str;
        this.htmlText = str2;
    }

    public final String getHtmlText() {
        return this.htmlText;
    }

    public final String getPlainText() {
        return this.plainText;
    }
}

// ===== FILE: com/wispr/data/transcription/TranscriptionContractKt.java =====
package com.wispr.data.transcription;

import com.google.protobuf.Duration;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import flow_api.p014v1.LanguageOuterClass;
import flow_api.p014v1.ResponseOuterClass;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u00000\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\f\u001a\u0004\u0018\u00010\u0006*\u00020\tH\u0000\u001a\u0014\u0010\r\u001a\u0004\u0018\u00010\u0006*\b\u0012\u0004\u0012\u00020\t0\u000eH\u0000\u001a\f\u0010\u000f\u001a\u00020\u0010*\u00020\u0011H\u0000\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\" \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, m14736d2 = {"toAudioDurationSecondsDouble", "", "Lcom/wispr/data/transcription/TranscribeResult;", "getToAudioDurationSecondsDouble", "(Lcom/wispr/data/transcription/TranscribeResult;)D", "UNDETERMINED_LANGUAGE_CODE", "", "PROTO_LANGUAGE_TO_CODE", "", "Lflow_api/v1/LanguageOuterClass$Language;", "getPROTO_LANGUAGE_TO_CODE", "()Ljava/util/Map;", "toLanguageCode", "toDetectedLanguageCode", "", "toServerStats", "Lcom/wispr/data/transcription/ServerTranscriptionStats;", "Lflow_api/v1/ResponseOuterClass$Result;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class TranscriptionContractKt {
    private static final String UNDETERMINED_LANGUAGE_CODE = "xx";
    private static final Map<LanguageOuterClass.Language, String> PROTO_LANGUAGE_TO_CODE = C3248c.m14838f(new Pair(LanguageOuterClass.Language.LANGUAGE_ENGLISH_US, "en"), new Pair(LanguageOuterClass.Language.LANGUAGE_ENGLISH_UK, "engb"), new Pair(LanguageOuterClass.Language.LANGUAGE_ENGLISH_CA, "en"), new Pair(LanguageOuterClass.Language.LANGUAGE_CHINESE_SIMPLIFIED, "zhcn"), new Pair(LanguageOuterClass.Language.LANGUAGE_CHINESE_TRADITIONAL, "zh"), new Pair(LanguageOuterClass.Language.LANGUAGE_GERMAN, "de"), new Pair(LanguageOuterClass.Language.LANGUAGE_GERMAN_SWISS, "dech"), new Pair(LanguageOuterClass.Language.LANGUAGE_SPANISH, "es"), new Pair(LanguageOuterClass.Language.LANGUAGE_RUSSIAN, "ru"), new Pair(LanguageOuterClass.Language.LANGUAGE_KOREAN, "ko"), new Pair(LanguageOuterClass.Language.LANGUAGE_FRENCH, "fr"), new Pair(LanguageOuterClass.Language.LANGUAGE_JAPANESE, "ja"), new Pair(LanguageOuterClass.Language.LANGUAGE_PORTUGUESE, "pt"), new Pair(LanguageOuterClass.Language.LANGUAGE_TURKISH, "tr"), new Pair(LanguageOuterClass.Language.LANGUAGE_POLISH, "pl"), new Pair(LanguageOuterClass.Language.LANGUAGE_CATALAN, "ca"), new Pair(LanguageOuterClass.Language.LANGUAGE_DUTCH, "nl"), new Pair(LanguageOuterClass.Language.LANGUAGE_ARABIC, "ar"), new Pair(LanguageOuterClass.Language.LANGUAGE_SWEDISH, "sv"), new Pair(LanguageOuterClass.Language.LANGUAGE_ITALIAN, "it"), new Pair(LanguageOuterClass.Language.LANGUAGE_INDONESIAN, DiagnosticsEntry.ID_KEY), new Pair(LanguageOuterClass.Language.LANGUAGE_HINDI, "hi"), new Pair(LanguageOuterClass.Language.LANGUAGE_HINGLISH, "hien"), new Pair(LanguageOuterClass.Language.LANGUAGE_FINNISH, "fi"), new Pair(LanguageOuterClass.Language.LANGUAGE_VIETNAMESE, "vi"), new Pair(LanguageOuterClass.Language.LANGUAGE_HEBREW, "he"), new Pair(LanguageOuterClass.Language.LANGUAGE_UKRAINIAN, "uk"), new Pair(LanguageOuterClass.Language.LANGUAGE_GREEK, "el"), new Pair(LanguageOuterClass.Language.LANGUAGE_MALAY, "ms"), new Pair(LanguageOuterClass.Language.LANGUAGE_CZECH, "cs"), new Pair(LanguageOuterClass.Language.LANGUAGE_ROMANIAN, "ro"), new Pair(LanguageOuterClass.Language.LANGUAGE_DANISH, "da"), new Pair(LanguageOuterClass.Language.LANGUAGE_HUNGARIAN, "hu"), new Pair(LanguageOuterClass.Language.LANGUAGE_TAMIL, "ta"), new Pair(LanguageOuterClass.Language.LANGUAGE_NORWEGIAN, "no"), new Pair(LanguageOuterClass.Language.LANGUAGE_THAI, "th"), new Pair(LanguageOuterClass.Language.LANGUAGE_URDU, "ur"), new Pair(LanguageOuterClass.Language.LANGUAGE_CROATIAN, "hr"), new Pair(LanguageOuterClass.Language.LANGUAGE_BULGARIAN, "bg"), new Pair(LanguageOuterClass.Language.LANGUAGE_LITHUANIAN, "lt"), new Pair(LanguageOuterClass.Language.LANGUAGE_LATIN, "la"), new Pair(LanguageOuterClass.Language.LANGUAGE_MAORI, "mi"), new Pair(LanguageOuterClass.Language.LANGUAGE_MALAYALAM, "ml"), new Pair(LanguageOuterClass.Language.LANGUAGE_WELSH, "cy"), new Pair(LanguageOuterClass.Language.LANGUAGE_SLOVAK, "sk"), new Pair(LanguageOuterClass.Language.LANGUAGE_TELUGU, "te"), new Pair(LanguageOuterClass.Language.LANGUAGE_PERSIAN, "fa"), new Pair(LanguageOuterClass.Language.LANGUAGE_LATVIAN, "lv"), new Pair(LanguageOuterClass.Language.LANGUAGE_BENGALI, "bn"), new Pair(LanguageOuterClass.Language.LANGUAGE_SERBIAN, "sr"), new Pair(LanguageOuterClass.Language.LANGUAGE_AZERBAIJANI, "az"), new Pair(LanguageOuterClass.Language.LANGUAGE_SLOVENIAN, "sl"), new Pair(LanguageOuterClass.Language.LANGUAGE_KANNADA, "kn"), new Pair(LanguageOuterClass.Language.LANGUAGE_ESTONIAN, "et"), new Pair(LanguageOuterClass.Language.LANGUAGE_MACEDONIAN, "mk"), new Pair(LanguageOuterClass.Language.LANGUAGE_BRETON, "br"), new Pair(LanguageOuterClass.Language.LANGUAGE_BASQUE, "eu"), new Pair(LanguageOuterClass.Language.LANGUAGE_ICELANDIC, "is"), new Pair(LanguageOuterClass.Language.LANGUAGE_ARMENIAN, "hy"), new Pair(LanguageOuterClass.Language.LANGUAGE_NEPALI, "ne"), new Pair(LanguageOuterClass.Language.LANGUAGE_MONGOLIAN, "mn"), new Pair(LanguageOuterClass.Language.LANGUAGE_BOSNIAN, "bs"), new Pair(LanguageOuterClass.Language.LANGUAGE_KAZAKH, "kk"), new Pair(LanguageOuterClass.Language.LANGUAGE_ALBANIAN, "sq"), new Pair(LanguageOuterClass.Language.LANGUAGE_SWAHILI, "sw"), new Pair(LanguageOuterClass.Language.LANGUAGE_GALICIAN, "gl"), new Pair(LanguageOuterClass.Language.LANGUAGE_MARATHI, "mr"), new Pair(LanguageOuterClass.Language.LANGUAGE_PUNJABI, "pa"), new Pair(LanguageOuterClass.Language.LANGUAGE_SINHALA, "si"), new Pair(LanguageOuterClass.Language.LANGUAGE_KHMER, "km"), new Pair(LanguageOuterClass.Language.LANGUAGE_SHONA, "sn"), new Pair(LanguageOuterClass.Language.LANGUAGE_YORUBA, "yo"), new Pair(LanguageOuterClass.Language.LANGUAGE_SOMALI, "so"), new Pair(LanguageOuterClass.Language.LANGUAGE_AFRIKAANS, "af"), new Pair(LanguageOuterClass.Language.LANGUAGE_OCCITAN, "oc"), new Pair(LanguageOuterClass.Language.LANGUAGE_GEORGIAN, "ka"), new Pair(LanguageOuterClass.Language.LANGUAGE_BELARUSIAN, "be"), new Pair(LanguageOuterClass.Language.LANGUAGE_TAJIK, "tg"), new Pair(LanguageOuterClass.Language.LANGUAGE_SINDHI, "sd"), new Pair(LanguageOuterClass.Language.LANGUAGE_GUJARATI, "gu"), new Pair(LanguageOuterClass.Language.LANGUAGE_AMHARIC, "am"), new Pair(LanguageOuterClass.Language.LANGUAGE_YIDDISH, "yi"), new Pair(LanguageOuterClass.Language.LANGUAGE_LAO, "lo"), new Pair(LanguageOuterClass.Language.LANGUAGE_UZBEK, "uz"), new Pair(LanguageOuterClass.Language.LANGUAGE_FAROESE, "fo"), new Pair(LanguageOuterClass.Language.LANGUAGE_HAITIAN_CREOLE, "ht"), new Pair(LanguageOuterClass.Language.LANGUAGE_PASHTO, "ps"), new Pair(LanguageOuterClass.Language.LANGUAGE_TURKMEN, "tk"), new Pair(LanguageOuterClass.Language.LANGUAGE_NYNORSK, "nn"), new Pair(LanguageOuterClass.Language.LANGUAGE_MALTESE, "mt"), new Pair(LanguageOuterClass.Language.LANGUAGE_SANSKRIT, "sa"), new Pair(LanguageOuterClass.Language.LANGUAGE_LUXEMBOURGISH, "lb"), new Pair(LanguageOuterClass.Language.LANGUAGE_MYANMAR, "my"), new Pair(LanguageOuterClass.Language.LANGUAGE_TIBETAN, "bo"), new Pair(LanguageOuterClass.Language.LANGUAGE_TAGALOG, "tl"), new Pair(LanguageOuterClass.Language.LANGUAGE_MALAGASY, "mg"), new Pair(LanguageOuterClass.Language.LANGUAGE_ASSAMESE, "as"), new Pair(LanguageOuterClass.Language.LANGUAGE_TATAR, "tt"), new Pair(LanguageOuterClass.Language.LANGUAGE_HAWAIIAN, "haw"), new Pair(LanguageOuterClass.Language.LANGUAGE_LINGALA, "ln"), new Pair(LanguageOuterClass.Language.LANGUAGE_HAUSA, "ha"), new Pair(LanguageOuterClass.Language.LANGUAGE_BASHKIR, "ba"), new Pair(LanguageOuterClass.Language.LANGUAGE_JAVANESE, "jv"), new Pair(LanguageOuterClass.Language.LANGUAGE_SUNDANESE, "su"), new Pair(LanguageOuterClass.Language.LANGUAGE_CANTONESE, "yue"), new Pair(LanguageOuterClass.Language.LANGUAGE_UNDETERMINED, UNDETERMINED_LANGUAGE_CODE));

    public static final Map<LanguageOuterClass.Language, String> getPROTO_LANGUAGE_TO_CODE() {
        return PROTO_LANGUAGE_TO_CODE;
    }

    public static final double getToAudioDurationSecondsDouble(TranscribeResult transcribeResult) {
        transcribeResult.getClass();
        return (transcribeResult.getAudioDurationsNanos() / 1.0E9d) + transcribeResult.getAudioDurationsSeconds();
    }

    public static final String toDetectedLanguageCode(List<? extends LanguageOuterClass.Language> list) {
        Object obj;
        ArrayList m9170t = db0.m9170t(list);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String languageCode = toLanguageCode((LanguageOuterClass.Language) it.next());
            if (languageCode != null) {
                m9170t.add(languageCode);
            }
        }
        Iterator it2 = m9170t.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (!Intrinsics.m14858c((String) obj, UNDETERMINED_LANGUAGE_CODE)) {
                break;
            }
        }
        String str = (String) obj;
        return str == null ? (String) CollectionsKt.firstOrNull(m9170t) : str;
    }

    public static final String toLanguageCode(LanguageOuterClass.Language language) {
        language.getClass();
        return PROTO_LANGUAGE_TO_CODE.get(language);
    }

    public static final ServerTranscriptionStats toServerStats(ResponseOuterClass.Result result) {
        ResponseOuterClass.ResponseTime responseTime;
        result.getClass();
        ResponseOuterClass.Result result2 = result.hasStats() ? result : null;
        ResponseOuterClass.TranscriptionStats stats = result2 != null ? result2.getStats() : null;
        ResponseOuterClass.Result result3 = result.hasResponseTime() ? result : null;
        Duration externalAsrTime = (result3 == null || (responseTime = result3.getResponseTime()) == null) ? null : responseTime.getExternalAsrTime();
        String transcriptOrigin = result.getTranscriptOrigin();
        transcriptOrigin.getClass();
        if (transcriptOrigin.length() <= 0) {
            transcriptOrigin = null;
        }
        boolean z = false;
        if (externalAsrTime != null && (externalAsrTime.getSeconds() > 0 || externalAsrTime.getNanos() > 0)) {
            z = true;
        }
        return new ServerTranscriptionStats(transcriptOrigin, Boolean.valueOf(z), stats != null ? Integer.valueOf(stats.getWordDeletions()) : null, stats != null ? Integer.valueOf(stats.getWordSubstitutions()) : null);
    }
}

// ===== FILE: com/wispr/data/transcription/TranscriptionHistoryDao$insertWithCapacity$1.java =====
package com.wispr.data.transcription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.transcription.TranscriptionHistoryDao", m19201f = "TranscriptionHistoryDao.kt", m19202l = {128, 131, 133}, m19203m = "insertWithCapacity$suspendImpl", m19204v = 2)
/* loaded from: classes2.dex */
public final class TranscriptionHistoryDao$insertWithCapacity$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TranscriptionHistoryDao this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscriptionHistoryDao$insertWithCapacity$1(TranscriptionHistoryDao transcriptionHistoryDao, nv0<? super TranscriptionHistoryDao$insertWithCapacity$1> nv0Var) {
        super(nv0Var);
        this.this$0 = transcriptionHistoryDao;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return TranscriptionHistoryDao.insertWithCapacity$suspendImpl(this.this$0, null, 0, this);
    }
}

// ===== FILE: com/wispr/data/transcription/TranscriptionHistoryDao.java =====
package com.wispr.data.transcription;

import androidx.paging.AbstractC0558o;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.data.privacy.AudioSharingTelemetry;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import p000.nv0;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H§@¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\nH'¢\u0006\u0004\b\f\u0010\rJ&\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH§@¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0014\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007H§@¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0016\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007H§@¢\u0006\u0004\b\u0016\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH§@¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u0012H§@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000bH§@¢\u0006\u0004\b\u001c\u0010\tJ \u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00072\u0006\u0010\u001d\u001a\u00020\u000bH§@¢\u0006\u0004\b\u001e\u0010\u0018J\u0018\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u000bH§@¢\u0006\u0004\b\u001f\u0010\u0018J\u0018\u0010 \u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0012H§@¢\u0006\u0004\b \u0010\u001bJ\u0010\u0010!\u001a\u00020\u0004H§@¢\u0006\u0004\b!\u0010\tJ\u0018\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0007H§@¢\u0006\u0004\b\"\u0010\tJ \u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00072\u0006\u0010$\u001a\u00020#H§@¢\u0006\u0004\b%\u0010&J\u0018\u0010'\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H§@¢\u0006\u0004\b'\u0010&J\u001a\u0010)\u001a\u0004\u0018\u00010\u00022\u0006\u0010(\u001a\u00020\u0012H§@¢\u0006\u0004\b)\u0010\u001bJ\u0018\u0010*\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0012H§@¢\u0006\u0004\b*\u0010\u001bJ\u0086\u0001\u00108\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00122\b\u0010+\u001a\u0004\u0018\u00010\u00122\b\u0010,\u001a\u0004\u0018\u00010\u00122\b\u0010-\u001a\u0004\u0018\u00010\u00122\b\u0010.\u001a\u0004\u0018\u00010\u00122\b\u0010/\u001a\u0004\u0018\u00010\u00122\b\u00101\u001a\u0004\u0018\u0001002\b\u00102\u001a\u0004\u0018\u00010\u00122\b\u00103\u001a\u0004\u0018\u00010\u00122\b\u00105\u001a\u0004\u0018\u0001042\b\u00106\u001a\u0004\u0018\u00010\u000b2\b\u00107\u001a\u0004\u0018\u00010\u000bH§@¢\u0006\u0004\b8\u00109J\u0012\u0010:\u001a\u0004\u0018\u00010\u0012H§@¢\u0006\u0004\b:\u0010\tJ \u0010<\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\u000bH\u0097@¢\u0006\u0004\b<\u0010=J\u0018\u0010>\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u000bH\u0097@¢\u0006\u0004\b>\u0010\u0018¨\u0006?À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/data/transcription/TranscriptionHistoryDao;", "", "Lcom/wispr/data/transcription/TranscriptionHistoryEntity;", "entry", "", "insert", "(Lcom/wispr/data/transcription/TranscriptionHistoryEntity;Lnv0;)Ljava/lang/Object;", "", "getAll", "(Lnv0;)Ljava/lang/Object;", "Landroidx/paging/o;", "", "pagingSource", "()Landroidx/paging/o;", "limit", "maxAttempts", "getUnuploaded", "(IILnv0;)Ljava/lang/Object;", "", "ids", "markUploaded", "(Ljava/util/List;Lnv0;)Ljava/lang/Object;", "incrementUploadAttempts", "getUnuploadedCount", "(ILnv0;)Ljava/lang/Object;", DiagnosticsEntry.ID_KEY, "getById", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "getCount", "count", "getOldestAudioFileNames", "deleteOldest", "deleteById", "deleteAll", "getAllAudioFileNames", "", "cutoff", "getAudioFileNamesOlderThan", "(JLnv0;)Ljava/lang/Object;", "deleteOlderThan", "audioFileName", "getFailedEntryByAudioFileName", "deleteFailedEntriesByAudioFileName", AudioSharingTelemetry.Content.TEXT, "asrText", "llmText", "status", "detectedLanguage", "", "audioDuration", "serverFinalizedText", "transcriptOrigin", "", "calledExternalAsr", "numWordsCorrected", "numDictionaryReplacements", "updateTranscriptionResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "getLatestTranscriptionText", "maxEntries", "insertWithCapacity", "(Lcom/wispr/data/transcription/TranscriptionHistoryEntity;ILnv0;)Ljava/lang/Object;", "purgeOldest", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface TranscriptionHistoryDao {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 816)
    public static final class DefaultImpls {
        @Deprecated
        public static Object insertWithCapacity(TranscriptionHistoryDao transcriptionHistoryDao, TranscriptionHistoryEntity transcriptionHistoryEntity, int i, nv0<? super Unit> nv0Var) {
            return TranscriptionHistoryDao.super.insertWithCapacity(transcriptionHistoryEntity, i, nv0Var);
        }

        @Deprecated
        public static Object purgeOldest(TranscriptionHistoryDao transcriptionHistoryDao, int i, nv0<? super Unit> nv0Var) {
            return TranscriptionHistoryDao.super.purgeOldest(i, nv0Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a4, code lost:
    
        if (r7.insert(r8, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006b, code lost:
    
        if (r10 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Object insertWithCapacity$suspendImpl(TranscriptionHistoryDao transcriptionHistoryDao, TranscriptionHistoryEntity transcriptionHistoryEntity, int i, nv0<? super Unit> nv0Var) {
        TranscriptionHistoryDao$insertWithCapacity$1 transcriptionHistoryDao$insertWithCapacity$1;
        int i2;
        int intValue;
        TranscriptionHistoryEntity transcriptionHistoryEntity2;
        int i3;
        TranscriptionHistoryDao transcriptionHistoryDao2;
        int i4;
        if (nv0Var instanceof TranscriptionHistoryDao$insertWithCapacity$1) {
            transcriptionHistoryDao$insertWithCapacity$1 = (TranscriptionHistoryDao$insertWithCapacity$1) nv0Var;
            int i5 = transcriptionHistoryDao$insertWithCapacity$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                transcriptionHistoryDao$insertWithCapacity$1.label = i5 - Integer.MIN_VALUE;
                Object obj = transcriptionHistoryDao$insertWithCapacity$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i2 = transcriptionHistoryDao$insertWithCapacity$1.label;
                if (i2 != 0) {
                    AbstractC3244b.m14748b(obj);
                    transcriptionHistoryDao$insertWithCapacity$1.L$0 = transcriptionHistoryDao;
                    transcriptionHistoryDao$insertWithCapacity$1.L$1 = transcriptionHistoryEntity;
                    transcriptionHistoryDao$insertWithCapacity$1.I$0 = i;
                    transcriptionHistoryDao$insertWithCapacity$1.label = 1;
                    obj = transcriptionHistoryDao.getCount(transcriptionHistoryDao$insertWithCapacity$1);
                } else if (i2 == 1) {
                    i = transcriptionHistoryDao$insertWithCapacity$1.I$0;
                    transcriptionHistoryEntity = (TranscriptionHistoryEntity) transcriptionHistoryDao$insertWithCapacity$1.L$1;
                    transcriptionHistoryDao = (TranscriptionHistoryDao) transcriptionHistoryDao$insertWithCapacity$1.L$0;
                    AbstractC3244b.m14748b(obj);
                } else {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                        return Unit.f27308a;
                    }
                    i4 = transcriptionHistoryDao$insertWithCapacity$1.I$1;
                    i3 = transcriptionHistoryDao$insertWithCapacity$1.I$0;
                    transcriptionHistoryEntity2 = (TranscriptionHistoryEntity) transcriptionHistoryDao$insertWithCapacity$1.L$1;
                    transcriptionHistoryDao2 = (TranscriptionHistoryDao) transcriptionHistoryDao$insertWithCapacity$1.L$0;
                    AbstractC3244b.m14748b(obj);
                    TranscriptionHistoryEntity transcriptionHistoryEntity3 = transcriptionHistoryEntity2;
                    i = i3;
                    transcriptionHistoryEntity = transcriptionHistoryEntity3;
                    intValue = i4;
                    transcriptionHistoryDao = transcriptionHistoryDao2;
                    transcriptionHistoryDao$insertWithCapacity$1.L$0 = null;
                    transcriptionHistoryDao$insertWithCapacity$1.L$1 = null;
                    transcriptionHistoryDao$insertWithCapacity$1.I$0 = i;
                    transcriptionHistoryDao$insertWithCapacity$1.I$1 = intValue;
                    transcriptionHistoryDao$insertWithCapacity$1.label = 3;
                }
                intValue = ((Number) obj).intValue();
                if (intValue >= i) {
                    int i6 = (intValue - i) + 1;
                    transcriptionHistoryDao$insertWithCapacity$1.L$0 = transcriptionHistoryDao;
                    transcriptionHistoryDao$insertWithCapacity$1.L$1 = transcriptionHistoryEntity;
                    transcriptionHistoryDao$insertWithCapacity$1.I$0 = i;
                    transcriptionHistoryDao$insertWithCapacity$1.I$1 = intValue;
                    transcriptionHistoryDao$insertWithCapacity$1.I$2 = i6;
                    transcriptionHistoryDao$insertWithCapacity$1.label = 2;
                    if (transcriptionHistoryDao.deleteOldest(i6, transcriptionHistoryDao$insertWithCapacity$1) != coroutineSingletons) {
                        int i7 = i;
                        transcriptionHistoryEntity2 = transcriptionHistoryEntity;
                        i3 = i7;
                        transcriptionHistoryDao2 = transcriptionHistoryDao;
                        i4 = intValue;
                        TranscriptionHistoryEntity transcriptionHistoryEntity32 = transcriptionHistoryEntity2;
                        i = i3;
                        transcriptionHistoryEntity = transcriptionHistoryEntity32;
                        intValue = i4;
                        transcriptionHistoryDao = transcriptionHistoryDao2;
                    }
                    return coroutineSingletons;
                }
                transcriptionHistoryDao$insertWithCapacity$1.L$0 = null;
                transcriptionHistoryDao$insertWithCapacity$1.L$1 = null;
                transcriptionHistoryDao$insertWithCapacity$1.I$0 = i;
                transcriptionHistoryDao$insertWithCapacity$1.I$1 = intValue;
                transcriptionHistoryDao$insertWithCapacity$1.label = 3;
            }
        }
        transcriptionHistoryDao$insertWithCapacity$1 = new TranscriptionHistoryDao$insertWithCapacity$1(transcriptionHistoryDao, nv0Var);
        Object obj2 = transcriptionHistoryDao$insertWithCapacity$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i2 = transcriptionHistoryDao$insertWithCapacity$1.label;
        if (i2 != 0) {
        }
        intValue = ((Number) obj2).intValue();
        if (intValue >= i) {
        }
        transcriptionHistoryDao$insertWithCapacity$1.L$0 = null;
        transcriptionHistoryDao$insertWithCapacity$1.L$1 = null;
        transcriptionHistoryDao$insertWithCapacity$1.I$0 = i;
        transcriptionHistoryDao$insertWithCapacity$1.I$1 = intValue;
        transcriptionHistoryDao$insertWithCapacity$1.label = 3;
    }

    static Object purgeOldest$suspendImpl(TranscriptionHistoryDao transcriptionHistoryDao, int i, nv0<? super Unit> nv0Var) {
        Object deleteOldest = transcriptionHistoryDao.deleteOldest(i, nv0Var);
        return deleteOldest == CoroutineSingletons.f27361d ? deleteOldest : Unit.f27308a;
    }

    Object deleteAll(nv0<? super Unit> nv0Var);

    Object deleteById(String str, nv0<? super Unit> nv0Var);

    Object deleteFailedEntriesByAudioFileName(String str, nv0<? super Unit> nv0Var);

    Object deleteOlderThan(long j, nv0<? super Unit> nv0Var);

    Object deleteOldest(int i, nv0<? super Unit> nv0Var);

    Object getAll(nv0<? super List<TranscriptionHistoryEntity>> nv0Var);

    Object getAllAudioFileNames(nv0<? super List<String>> nv0Var);

    Object getAudioFileNamesOlderThan(long j, nv0<? super List<String>> nv0Var);

    Object getById(String str, nv0<? super TranscriptionHistoryEntity> nv0Var);

    Object getCount(nv0<? super Integer> nv0Var);

    Object getFailedEntryByAudioFileName(String str, nv0<? super TranscriptionHistoryEntity> nv0Var);

    Object getLatestTranscriptionText(nv0<? super String> nv0Var);

    Object getOldestAudioFileNames(int i, nv0<? super List<String>> nv0Var);

    Object getUnuploaded(int i, int i2, nv0<? super List<TranscriptionHistoryEntity>> nv0Var);

    Object getUnuploadedCount(int i, nv0<? super Integer> nv0Var);

    Object incrementUploadAttempts(List<String> list, nv0<? super Unit> nv0Var);

    Object insert(TranscriptionHistoryEntity transcriptionHistoryEntity, nv0<? super Unit> nv0Var);

    default Object insertWithCapacity(TranscriptionHistoryEntity transcriptionHistoryEntity, int i, nv0<? super Unit> nv0Var) {
        return insertWithCapacity$suspendImpl(this, transcriptionHistoryEntity, i, nv0Var);
    }

    Object markUploaded(List<String> list, nv0<? super Unit> nv0Var);

    AbstractC0558o pagingSource();

    default Object purgeOldest(int i, nv0<? super Unit> nv0Var) {
        return purgeOldest$suspendImpl(this, i, nv0Var);
    }

    Object updateTranscriptionResult(String str, String str2, String str3, String str4, String str5, String str6, Double d, String str7, String str8, Boolean bool, Integer num, Integer num2, nv0<? super Unit> nv0Var);
}

// ===== FILE: com/wispr/data/transcription/TranscriptionHistoryDao_Impl$insertWithCapacity$2.java =====
package com.wispr.data.transcription;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.transcription.TranscriptionHistoryDao_Impl$insertWithCapacity$2", m19201f = "TranscriptionHistoryDao_Impl.kt", m19202l = {164}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class TranscriptionHistoryDao_Impl$insertWithCapacity$2 extends SuspendLambda implements Function1<nv0<? super Unit>, Object> {
    final /* synthetic */ TranscriptionHistoryEntity $entry;
    final /* synthetic */ int $maxEntries;
    int label;
    final /* synthetic */ TranscriptionHistoryDao_Impl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscriptionHistoryDao_Impl$insertWithCapacity$2(TranscriptionHistoryDao_Impl transcriptionHistoryDao_Impl, TranscriptionHistoryEntity transcriptionHistoryEntity, int i, nv0<? super TranscriptionHistoryDao_Impl$insertWithCapacity$2> nv0Var) {
        super(1, nv0Var);
        this.this$0 = transcriptionHistoryDao_Impl;
        this.$entry = transcriptionHistoryEntity;
        this.$maxEntries = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new TranscriptionHistoryDao_Impl$insertWithCapacity$2(this.this$0, this.$entry, this.$maxEntries, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super Unit> nv0Var) {
        return ((TranscriptionHistoryDao_Impl$insertWithCapacity$2) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object insertWithCapacity;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            TranscriptionHistoryDao_Impl transcriptionHistoryDao_Impl = this.this$0;
            TranscriptionHistoryEntity transcriptionHistoryEntity = this.$entry;
            int i2 = this.$maxEntries;
            this.label = 1;
            insertWithCapacity = super/*com.wispr.data.transcription.TranscriptionHistoryDao*/.insertWithCapacity(transcriptionHistoryEntity, i2, this);
            if (insertWithCapacity == coroutineSingletons) {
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

// ===== FILE: com/wispr/data/transcription/TranscriptionHistoryDao_Impl$pagingSource$1.java =====
package com.wispr.data.transcription;

import androidx.room.RoomDatabase;
import androidx.room.paging.AbstractC0591b;
import androidx.room.util.AbstractC0598a;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import p000.ea5;
import p000.n85;
import p000.nf4;
import p000.nv0;
import p000.o85;
import p000.v95;

@Metadata(m14735d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0094@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m14736d2 = {"com/wispr/data/transcription/TranscriptionHistoryDao_Impl$pagingSource$1", "Landroidx/room/paging/b;", "Lcom/wispr/data/transcription/TranscriptionHistoryEntity;", "Lo85;", "limitOffsetQuery", "", "itemCount", "", "convertRows", "(Lo85;ILnv0;)Ljava/lang/Object;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class TranscriptionHistoryDao_Impl$pagingSource$1 extends AbstractC0591b {
    final /* synthetic */ TranscriptionHistoryDao_Impl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscriptionHistoryDao_Impl$pagingSource$1(o85 o85Var, TranscriptionHistoryDao_Impl transcriptionHistoryDao_Impl, RoomDatabase roomDatabase, String[] strArr) {
        super(o85Var, roomDatabase, strArr);
        this.this$0 = transcriptionHistoryDao_Impl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List convertRows$lambda$0(o85 o85Var, v95 v95Var) {
        int i;
        int i2;
        String mo9928n0;
        int i3;
        boolean z;
        int i4;
        int i5;
        Integer valueOf;
        Boolean bool;
        int i6;
        int i7;
        Integer valueOf2;
        Boolean bool2;
        int i8;
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(o85Var.f33106a);
        o85Var.f33107b.invoke(mo12482D0);
        try {
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "startDate");
            int m16958m3 = nf4.m16958m(mo12482D0, "endDate");
            int m16958m4 = nf4.m16958m(mo12482D0, "audioDurationSeconds");
            int m16958m5 = nf4.m16958m(mo12482D0, "asrText");
            int m16958m6 = nf4.m16958m(mo12482D0, "llmText");
            int m16958m7 = nf4.m16958m(mo12482D0, "transcriptionText");
            int m16958m8 = nf4.m16958m(mo12482D0, "detectedLanguage");
            int m16958m9 = nf4.m16958m(mo12482D0, "audioFileName");
            int m16958m10 = nf4.m16958m(mo12482D0, "appBundleId");
            int m16958m11 = nf4.m16958m(mo12482D0, "status");
            int m16958m12 = nf4.m16958m(mo12482D0, "errorMessage");
            int m16958m13 = nf4.m16958m(mo12482D0, "fallbackReason");
            int m16958m14 = nf4.m16958m(mo12482D0, "fallbackErrorMessage");
            int m16958m15 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m16 = nf4.m16958m(mo12482D0, "needsUploading");
            int m16958m17 = nf4.m16958m(mo12482D0, "uploadAttempts");
            int m16958m18 = nf4.m16958m(mo12482D0, "serverFinalizedText");
            int m16958m19 = nf4.m16958m(mo12482D0, "transcriptOrigin");
            int m16958m20 = nf4.m16958m(mo12482D0, "calledExternalAsr");
            int m16958m21 = nf4.m16958m(mo12482D0, "numWordsCorrected");
            int m16958m22 = nf4.m16958m(mo12482D0, "numDictionaryReplacements");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                String mo9928n02 = mo12482D0.mo9928n0(m16958m);
                long j = mo12482D0.getLong(m16958m2);
                Integer num = null;
                Long valueOf3 = mo12482D0.isNull(m16958m3) ? null : Long.valueOf(mo12482D0.getLong(m16958m3));
                Double valueOf4 = mo12482D0.isNull(m16958m4) ? null : Double.valueOf(mo12482D0.getDouble(m16958m4));
                String mo9928n03 = mo12482D0.isNull(m16958m5) ? null : mo12482D0.mo9928n0(m16958m5);
                String mo9928n04 = mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6);
                String mo9928n05 = mo12482D0.isNull(m16958m7) ? null : mo12482D0.mo9928n0(m16958m7);
                String mo9928n06 = mo12482D0.isNull(m16958m8) ? null : mo12482D0.mo9928n0(m16958m8);
                String mo9928n07 = mo12482D0.isNull(m16958m9) ? null : mo12482D0.mo9928n0(m16958m9);
                String mo9928n08 = mo12482D0.isNull(m16958m10) ? null : mo12482D0.mo9928n0(m16958m10);
                String mo9928n09 = mo12482D0.isNull(m16958m11) ? null : mo12482D0.mo9928n0(m16958m11);
                String mo9928n010 = mo12482D0.isNull(m16958m12) ? null : mo12482D0.mo9928n0(m16958m12);
                String mo9928n011 = mo12482D0.isNull(m16958m13) ? null : mo12482D0.mo9928n0(m16958m13);
                if (mo12482D0.isNull(m16958m14)) {
                    int i9 = m16958m;
                    i = m16958m15;
                    i2 = i9;
                    mo9928n0 = null;
                } else {
                    int i10 = m16958m;
                    i = m16958m15;
                    i2 = i10;
                    mo9928n0 = mo12482D0.mo9928n0(m16958m14);
                }
                long j2 = mo12482D0.getLong(i);
                int i11 = i;
                int i12 = m16958m3;
                int i13 = m16958m16;
                int i14 = m16958m2;
                boolean z2 = true;
                if (((int) mo12482D0.getLong(i13)) != 0) {
                    i3 = m16958m17;
                    z = true;
                } else {
                    i3 = m16958m17;
                    z = true;
                    z2 = false;
                }
                int i15 = m16958m4;
                int i16 = (int) mo12482D0.getLong(i3);
                int i17 = m16958m18;
                String mo9928n012 = mo12482D0.isNull(i17) ? null : mo12482D0.mo9928n0(i17);
                int i18 = m16958m19;
                String mo9928n013 = mo12482D0.isNull(i18) ? null : mo12482D0.mo9928n0(i18);
                m16958m19 = i18;
                int i19 = m16958m20;
                if (mo12482D0.isNull(i19)) {
                    i4 = i3;
                    i5 = i16;
                    valueOf = null;
                } else {
                    i4 = i3;
                    i5 = i16;
                    valueOf = Integer.valueOf((int) mo12482D0.getLong(i19));
                }
                if (valueOf != null) {
                    bool = Boolean.valueOf(valueOf.intValue() != 0 ? z : false);
                } else {
                    bool = null;
                }
                int i20 = m16958m21;
                if (mo12482D0.isNull(i20)) {
                    i6 = i17;
                    i7 = m16958m5;
                    valueOf2 = null;
                } else {
                    i6 = i17;
                    i7 = m16958m5;
                    valueOf2 = Integer.valueOf((int) mo12482D0.getLong(i20));
                }
                int i21 = m16958m22;
                if (mo12482D0.isNull(i21)) {
                    bool2 = bool;
                    i8 = i20;
                } else {
                    bool2 = bool;
                    i8 = i20;
                    num = Integer.valueOf((int) mo12482D0.getLong(i21));
                }
                arrayList.add(new TranscriptionHistoryEntity(mo9928n02, j, valueOf3, valueOf4, mo9928n03, mo9928n04, mo9928n05, mo9928n06, mo9928n07, mo9928n08, mo9928n09, mo9928n010, mo9928n011, mo9928n0, j2, z2, i5, mo9928n012, mo9928n013, bool2, valueOf2, num));
                m16958m2 = i14;
                m16958m5 = i7;
                m16958m16 = i13;
                m16958m17 = i4;
                m16958m18 = i6;
                m16958m21 = i8;
                m16958m3 = i12;
                m16958m20 = i19;
                m16958m22 = i21;
                m16958m4 = i15;
                m16958m = i2;
                m16958m15 = i11;
            }
            mo12482D0.close();
            return arrayList;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    @Override // androidx.room.paging.AbstractC0591b
    public Object convertRows(o85 o85Var, int i, nv0<? super List<TranscriptionHistoryEntity>> nv0Var) {
        RoomDatabase roomDatabase;
        roomDatabase = this.this$0.__db;
        n85 n85Var = new n85(1);
        n85Var.f31995e = o85Var;
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, n85Var, true, false);
    }
}

// ===== FILE: com/wispr/data/transcription/TranscriptionHistoryDao_Impl$purgeOldest$2.java =====
package com.wispr.data.transcription;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.transcription.TranscriptionHistoryDao_Impl$purgeOldest$2", m19201f = "TranscriptionHistoryDao_Impl.kt", m19202l = {168}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class TranscriptionHistoryDao_Impl$purgeOldest$2 extends SuspendLambda implements Function1<nv0<? super Unit>, Object> {
    final /* synthetic */ int $count;
    int label;
    final /* synthetic */ TranscriptionHistoryDao_Impl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscriptionHistoryDao_Impl$purgeOldest$2(TranscriptionHistoryDao_Impl transcriptionHistoryDao_Impl, int i, nv0<? super TranscriptionHistoryDao_Impl$purgeOldest$2> nv0Var) {
        super(1, nv0Var);
        this.this$0 = transcriptionHistoryDao_Impl;
        this.$count = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new TranscriptionHistoryDao_Impl$purgeOldest$2(this.this$0, this.$count, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super Unit> nv0Var) {
        return ((TranscriptionHistoryDao_Impl$purgeOldest$2) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object purgeOldest;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            TranscriptionHistoryDao_Impl transcriptionHistoryDao_Impl = this.this$0;
            int i2 = this.$count;
            this.label = 1;
            purgeOldest = super/*com.wispr.data.transcription.TranscriptionHistoryDao*/.purgeOldest(i2, this);
            if (purgeOldest == coroutineSingletons) {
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

// ===== FILE: com/wispr/data/transcription/TranscriptionHistoryDao_Impl.java =====
package com.wispr.data.transcription;

import androidx.paging.AbstractC0558o;
import androidx.room.RoomDatabase;
import androidx.room.util.AbstractC0598a;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.data.privacy.AudioSharingTelemetry;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.C3507od;
import p000.ea5;
import p000.im1;
import p000.kl4;
import p000.lc6;
import p000.mc6;
import p000.nc6;
import p000.nf4;
import p000.nv0;
import p000.nz2;
import p000.o85;
import p000.ri5;
import p000.rl2;
import p000.v95;
import p000.vk0;
import p000.wy5;
import p000.z46;

@Metadata(m14735d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 G2\u00020\u0001:\u0001GB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ \u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J&\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u001c\u0010\u0011J\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b!\u0010\u0014J \u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00122\u0006\u0010\u000f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\"\u0010\u0011J\u0018\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0012H\u0096@¢\u0006\u0004\b#\u0010\u0014J \u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00122\u0006\u0010%\u001a\u00020$H\u0096@¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u0004\u0018\u00010\u00062\u0006\u0010(\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b)\u0010 J\u0012\u0010*\u001a\u0004\u0018\u00010\u001dH\u0096@¢\u0006\u0004\b*\u0010\u0014J\u001e\u0010,\u001a\u00020\b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0012H\u0096@¢\u0006\u0004\b,\u0010-J\u001e\u0010.\u001a\u00020\b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0012H\u0096@¢\u0006\u0004\b.\u0010-J\u0018\u0010/\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b/\u0010\u0011J\u0018\u00100\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b0\u0010 J\u0010\u00101\u001a\u00020\bH\u0096@¢\u0006\u0004\b1\u0010\u0014J\u0018\u00102\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0096@¢\u0006\u0004\b2\u0010'J\u0018\u00103\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b3\u0010 J\u0086\u0001\u0010A\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u00104\u001a\u0004\u0018\u00010\u001d2\b\u00105\u001a\u0004\u0018\u00010\u001d2\b\u00106\u001a\u0004\u0018\u00010\u001d2\b\u00107\u001a\u0004\u0018\u00010\u001d2\b\u00108\u001a\u0004\u0018\u00010\u001d2\b\u0010:\u001a\u0004\u0018\u0001092\b\u0010;\u001a\u0004\u0018\u00010\u001d2\b\u0010<\u001a\u0004\u0018\u00010\u001d2\b\u0010>\u001a\u0004\u0018\u00010=2\b\u0010?\u001a\u0004\u0018\u00010\u000b2\b\u0010@\u001a\u0004\u0018\u00010\u000bH\u0096@¢\u0006\u0004\bA\u0010BR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010CR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00060D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006H"}, m14736d2 = {"Lcom/wispr/data/transcription/TranscriptionHistoryDao_Impl;", "Lcom/wispr/data/transcription/TranscriptionHistoryDao;", "Landroidx/room/RoomDatabase;", "__db", "<init>", "(Landroidx/room/RoomDatabase;)V", "Lcom/wispr/data/transcription/TranscriptionHistoryEntity;", "entry", "", "insert", "(Lcom/wispr/data/transcription/TranscriptionHistoryEntity;Lnv0;)Ljava/lang/Object;", "", "maxEntries", "insertWithCapacity", "(Lcom/wispr/data/transcription/TranscriptionHistoryEntity;ILnv0;)Ljava/lang/Object;", "count", "purgeOldest", "(ILnv0;)Ljava/lang/Object;", "", "getAll", "(Lnv0;)Ljava/lang/Object;", "Landroidx/paging/o;", "pagingSource", "()Landroidx/paging/o;", "limit", "maxAttempts", "getUnuploaded", "(IILnv0;)Ljava/lang/Object;", "getUnuploadedCount", "", DiagnosticsEntry.ID_KEY, "getById", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "getCount", "getOldestAudioFileNames", "getAllAudioFileNames", "", "cutoff", "getAudioFileNamesOlderThan", "(JLnv0;)Ljava/lang/Object;", "audioFileName", "getFailedEntryByAudioFileName", "getLatestTranscriptionText", "ids", "markUploaded", "(Ljava/util/List;Lnv0;)Ljava/lang/Object;", "incrementUploadAttempts", "deleteOldest", "deleteById", "deleteAll", "deleteOlderThan", "deleteFailedEntriesByAudioFileName", AudioSharingTelemetry.Content.TEXT, "asrText", "llmText", "status", "detectedLanguage", "", "audioDuration", "serverFinalizedText", "transcriptOrigin", "", "calledExternalAsr", "numWordsCorrected", "numDictionaryReplacements", "updateTranscriptionResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "Landroidx/room/RoomDatabase;", "Lim1;", "__insertAdapterOfTranscriptionHistoryEntity", "Lim1;", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class TranscriptionHistoryDao_Impl implements TranscriptionHistoryDao {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final RoomDatabase __db;
    private final im1 __insertAdapterOfTranscriptionHistoryEntity;

    public TranscriptionHistoryDao_Impl(RoomDatabase roomDatabase) {
        roomDatabase.getClass();
        this.__db = roomDatabase;
        this.__insertAdapterOfTranscriptionHistoryEntity = new im1() { // from class: com.wispr.data.transcription.TranscriptionHistoryDao_Impl.1
            @Override // p000.im1
            public void bind(ea5 statement, TranscriptionHistoryEntity entity) {
                statement.getClass();
                entity.getClass();
                statement.mo9929y(1, entity.getId());
                statement.mo9925k(2, entity.getStartDate());
                Long endDate = entity.getEndDate();
                if (endDate == null) {
                    statement.mo9927m(3);
                } else {
                    statement.mo9925k(3, endDate.longValue());
                }
                Double audioDurationSeconds = entity.getAudioDurationSeconds();
                if (audioDurationSeconds == null) {
                    statement.mo9927m(4);
                } else {
                    statement.mo9926l(audioDurationSeconds.doubleValue(), 4);
                }
                String asrText = entity.getAsrText();
                if (asrText == null) {
                    statement.mo9927m(5);
                } else {
                    statement.mo9929y(5, asrText);
                }
                String llmText = entity.getLlmText();
                if (llmText == null) {
                    statement.mo9927m(6);
                } else {
                    statement.mo9929y(6, llmText);
                }
                String transcriptionText = entity.getTranscriptionText();
                if (transcriptionText == null) {
                    statement.mo9927m(7);
                } else {
                    statement.mo9929y(7, transcriptionText);
                }
                String detectedLanguage = entity.getDetectedLanguage();
                if (detectedLanguage == null) {
                    statement.mo9927m(8);
                } else {
                    statement.mo9929y(8, detectedLanguage);
                }
                String audioFileName = entity.getAudioFileName();
                if (audioFileName == null) {
                    statement.mo9927m(9);
                } else {
                    statement.mo9929y(9, audioFileName);
                }
                String appBundleId = entity.getAppBundleId();
                if (appBundleId == null) {
                    statement.mo9927m(10);
                } else {
                    statement.mo9929y(10, appBundleId);
                }
                String status = entity.getStatus();
                if (status == null) {
                    statement.mo9927m(11);
                } else {
                    statement.mo9929y(11, status);
                }
                String errorMessage = entity.getErrorMessage();
                if (errorMessage == null) {
                    statement.mo9927m(12);
                } else {
                    statement.mo9929y(12, errorMessage);
                }
                String fallbackReason = entity.getFallbackReason();
                if (fallbackReason == null) {
                    statement.mo9927m(13);
                } else {
                    statement.mo9929y(13, fallbackReason);
                }
                String fallbackErrorMessage = entity.getFallbackErrorMessage();
                if (fallbackErrorMessage == null) {
                    statement.mo9927m(14);
                } else {
                    statement.mo9929y(14, fallbackErrorMessage);
                }
                statement.mo9925k(15, entity.getCreatedAt());
                statement.mo9925k(16, entity.getNeedsUploading() ? 1L : 0L);
                statement.mo9925k(17, entity.getUploadAttempts());
                String serverFinalizedText = entity.getServerFinalizedText();
                if (serverFinalizedText == null) {
                    statement.mo9927m(18);
                } else {
                    statement.mo9929y(18, serverFinalizedText);
                }
                String transcriptOrigin = entity.getTranscriptOrigin();
                if (transcriptOrigin == null) {
                    statement.mo9927m(19);
                } else {
                    statement.mo9929y(19, transcriptOrigin);
                }
                Boolean calledExternalAsr = entity.getCalledExternalAsr();
                if ((calledExternalAsr != null ? Integer.valueOf(calledExternalAsr.booleanValue() ? 1 : 0) : null) == null) {
                    statement.mo9927m(20);
                } else {
                    statement.mo9925k(20, r3.intValue());
                }
                if (entity.getNumWordsCorrected() == null) {
                    statement.mo9927m(21);
                } else {
                    statement.mo9925k(21, r3.intValue());
                }
                if (entity.getNumDictionaryReplacements() == null) {
                    statement.mo9927m(22);
                } else {
                    statement.mo9925k(22, r3.intValue());
                }
            }

            @Override // p000.im1
            public String createQuery() {
                return "INSERT OR REPLACE INTO `transcription_history` (`id`,`startDate`,`endDate`,`audioDurationSeconds`,`asrText`,`llmText`,`transcriptionText`,`detectedLanguage`,`audioFileName`,`appBundleId`,`status`,`errorMessage`,`fallbackReason`,`fallbackErrorMessage`,`createdAt`,`needsUploading`,`uploadAttempts`,`serverFinalizedText`,`transcriptOrigin`,`calledExternalAsr`,`numWordsCorrected`,`numDictionaryReplacements`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteAll$lambda$0(String str, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9923A0();
            mo12482D0.close();
            return Unit.f27308a;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteById$lambda$0(String str, String str2, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            mo12482D0.mo9923A0();
            mo12482D0.close();
            return Unit.f27308a;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteFailedEntriesByAudioFileName$lambda$0(String str, String str2, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            mo12482D0.mo9923A0();
            mo12482D0.close();
            return Unit.f27308a;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteOlderThan$lambda$0(String str, long j, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9925k(1, j);
            mo12482D0.mo9923A0();
            mo12482D0.close();
            return Unit.f27308a;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteOldest$lambda$0(String str, int i, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9925k(1, i);
            mo12482D0.mo9923A0();
            mo12482D0.close();
            return Unit.f27308a;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getAll$lambda$0(String str, v95 v95Var) {
        int i;
        int i2;
        String mo9928n0;
        int i3;
        boolean z;
        int i4;
        int i5;
        Integer valueOf;
        Boolean bool;
        int i6;
        int i7;
        Integer valueOf2;
        Boolean bool2;
        int i8;
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "startDate");
            int m16958m3 = nf4.m16958m(mo12482D0, "endDate");
            int m16958m4 = nf4.m16958m(mo12482D0, "audioDurationSeconds");
            int m16958m5 = nf4.m16958m(mo12482D0, "asrText");
            int m16958m6 = nf4.m16958m(mo12482D0, "llmText");
            int m16958m7 = nf4.m16958m(mo12482D0, "transcriptionText");
            int m16958m8 = nf4.m16958m(mo12482D0, "detectedLanguage");
            int m16958m9 = nf4.m16958m(mo12482D0, "audioFileName");
            int m16958m10 = nf4.m16958m(mo12482D0, "appBundleId");
            int m16958m11 = nf4.m16958m(mo12482D0, "status");
            int m16958m12 = nf4.m16958m(mo12482D0, "errorMessage");
            int m16958m13 = nf4.m16958m(mo12482D0, "fallbackReason");
            int m16958m14 = nf4.m16958m(mo12482D0, "fallbackErrorMessage");
            int m16958m15 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m16 = nf4.m16958m(mo12482D0, "needsUploading");
            int m16958m17 = nf4.m16958m(mo12482D0, "uploadAttempts");
            int m16958m18 = nf4.m16958m(mo12482D0, "serverFinalizedText");
            int m16958m19 = nf4.m16958m(mo12482D0, "transcriptOrigin");
            int m16958m20 = nf4.m16958m(mo12482D0, "calledExternalAsr");
            int m16958m21 = nf4.m16958m(mo12482D0, "numWordsCorrected");
            int m16958m22 = nf4.m16958m(mo12482D0, "numDictionaryReplacements");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                String mo9928n02 = mo12482D0.mo9928n0(m16958m);
                long j = mo12482D0.getLong(m16958m2);
                Integer num = null;
                Long valueOf3 = mo12482D0.isNull(m16958m3) ? null : Long.valueOf(mo12482D0.getLong(m16958m3));
                Double valueOf4 = mo12482D0.isNull(m16958m4) ? null : Double.valueOf(mo12482D0.getDouble(m16958m4));
                String mo9928n03 = mo12482D0.isNull(m16958m5) ? null : mo12482D0.mo9928n0(m16958m5);
                String mo9928n04 = mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6);
                String mo9928n05 = mo12482D0.isNull(m16958m7) ? null : mo12482D0.mo9928n0(m16958m7);
                String mo9928n06 = mo12482D0.isNull(m16958m8) ? null : mo12482D0.mo9928n0(m16958m8);
                String mo9928n07 = mo12482D0.isNull(m16958m9) ? null : mo12482D0.mo9928n0(m16958m9);
                String mo9928n08 = mo12482D0.isNull(m16958m10) ? null : mo12482D0.mo9928n0(m16958m10);
                String mo9928n09 = mo12482D0.isNull(m16958m11) ? null : mo12482D0.mo9928n0(m16958m11);
                String mo9928n010 = mo12482D0.isNull(m16958m12) ? null : mo12482D0.mo9928n0(m16958m12);
                String mo9928n011 = mo12482D0.isNull(m16958m13) ? null : mo12482D0.mo9928n0(m16958m13);
                if (mo12482D0.isNull(m16958m14)) {
                    int i9 = m16958m;
                    i = m16958m15;
                    i2 = i9;
                    mo9928n0 = null;
                } else {
                    int i10 = m16958m;
                    i = m16958m15;
                    i2 = i10;
                    mo9928n0 = mo12482D0.mo9928n0(m16958m14);
                }
                long j2 = mo12482D0.getLong(i);
                int i11 = i;
                int i12 = m16958m3;
                int i13 = m16958m16;
                int i14 = m16958m2;
                boolean z2 = true;
                if (((int) mo12482D0.getLong(i13)) != 0) {
                    i3 = m16958m17;
                    z = true;
                } else {
                    i3 = m16958m17;
                    z = true;
                    z2 = false;
                }
                int i15 = m16958m4;
                int i16 = (int) mo12482D0.getLong(i3);
                int i17 = m16958m18;
                String mo9928n012 = mo12482D0.isNull(i17) ? null : mo12482D0.mo9928n0(i17);
                int i18 = m16958m19;
                String mo9928n013 = mo12482D0.isNull(i18) ? null : mo12482D0.mo9928n0(i18);
                m16958m19 = i18;
                int i19 = m16958m20;
                if (mo12482D0.isNull(i19)) {
                    i4 = i3;
                    i5 = i16;
                    valueOf = null;
                } else {
                    i4 = i3;
                    i5 = i16;
                    valueOf = Integer.valueOf((int) mo12482D0.getLong(i19));
                }
                if (valueOf != null) {
                    bool = Boolean.valueOf(valueOf.intValue() != 0 ? z : false);
                } else {
                    bool = null;
                }
                int i20 = m16958m21;
                if (mo12482D0.isNull(i20)) {
                    i6 = i17;
                    i7 = m16958m5;
                    valueOf2 = null;
                } else {
                    i6 = i17;
                    i7 = m16958m5;
                    valueOf2 = Integer.valueOf((int) mo12482D0.getLong(i20));
                }
                int i21 = m16958m22;
                if (mo12482D0.isNull(i21)) {
                    bool2 = bool;
                    i8 = i20;
                } else {
                    bool2 = bool;
                    i8 = i20;
                    num = Integer.valueOf((int) mo12482D0.getLong(i21));
                }
                arrayList.add(new TranscriptionHistoryEntity(mo9928n02, j, valueOf3, valueOf4, mo9928n03, mo9928n04, mo9928n05, mo9928n06, mo9928n07, mo9928n08, mo9928n09, mo9928n010, mo9928n011, mo9928n0, j2, z2, i5, mo9928n012, mo9928n013, bool2, valueOf2, num));
                m16958m2 = i14;
                m16958m5 = i7;
                m16958m16 = i13;
                m16958m17 = i4;
                m16958m18 = i6;
                m16958m21 = i8;
                m16958m3 = i12;
                m16958m20 = i19;
                m16958m22 = i21;
                m16958m4 = i15;
                m16958m = i2;
                m16958m15 = i11;
            }
            mo12482D0.close();
            return arrayList;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getAllAudioFileNames$lambda$0(String str, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                arrayList.add(mo12482D0.isNull(0) ? null : mo12482D0.mo9928n0(0));
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getAudioFileNamesOlderThan$lambda$0(String str, long j, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9925k(1, j);
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                arrayList.add(mo12482D0.isNull(0) ? null : mo12482D0.mo9928n0(0));
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TranscriptionHistoryEntity getById$lambda$0(String str, String str2, v95 v95Var) {
        Boolean bool;
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "startDate");
            int m16958m3 = nf4.m16958m(mo12482D0, "endDate");
            int m16958m4 = nf4.m16958m(mo12482D0, "audioDurationSeconds");
            int m16958m5 = nf4.m16958m(mo12482D0, "asrText");
            int m16958m6 = nf4.m16958m(mo12482D0, "llmText");
            int m16958m7 = nf4.m16958m(mo12482D0, "transcriptionText");
            int m16958m8 = nf4.m16958m(mo12482D0, "detectedLanguage");
            int m16958m9 = nf4.m16958m(mo12482D0, "audioFileName");
            int m16958m10 = nf4.m16958m(mo12482D0, "appBundleId");
            int m16958m11 = nf4.m16958m(mo12482D0, "status");
            int m16958m12 = nf4.m16958m(mo12482D0, "errorMessage");
            int m16958m13 = nf4.m16958m(mo12482D0, "fallbackReason");
            int m16958m14 = nf4.m16958m(mo12482D0, "fallbackErrorMessage");
            int m16958m15 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m16 = nf4.m16958m(mo12482D0, "needsUploading");
            int m16958m17 = nf4.m16958m(mo12482D0, "uploadAttempts");
            int m16958m18 = nf4.m16958m(mo12482D0, "serverFinalizedText");
            int m16958m19 = nf4.m16958m(mo12482D0, "transcriptOrigin");
            int m16958m20 = nf4.m16958m(mo12482D0, "calledExternalAsr");
            int m16958m21 = nf4.m16958m(mo12482D0, "numWordsCorrected");
            int m16958m22 = nf4.m16958m(mo12482D0, "numDictionaryReplacements");
            TranscriptionHistoryEntity transcriptionHistoryEntity = null;
            if (mo12482D0.mo9923A0()) {
                String mo9928n0 = mo12482D0.mo9928n0(m16958m);
                long j = mo12482D0.getLong(m16958m2);
                Long valueOf = mo12482D0.isNull(m16958m3) ? null : Long.valueOf(mo12482D0.getLong(m16958m3));
                Double valueOf2 = mo12482D0.isNull(m16958m4) ? null : Double.valueOf(mo12482D0.getDouble(m16958m4));
                String mo9928n02 = mo12482D0.isNull(m16958m5) ? null : mo12482D0.mo9928n0(m16958m5);
                String mo9928n03 = mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6);
                String mo9928n04 = mo12482D0.isNull(m16958m7) ? null : mo12482D0.mo9928n0(m16958m7);
                String mo9928n05 = mo12482D0.isNull(m16958m8) ? null : mo12482D0.mo9928n0(m16958m8);
                String mo9928n06 = mo12482D0.isNull(m16958m9) ? null : mo12482D0.mo9928n0(m16958m9);
                String mo9928n07 = mo12482D0.isNull(m16958m10) ? null : mo12482D0.mo9928n0(m16958m10);
                String mo9928n08 = mo12482D0.isNull(m16958m11) ? null : mo12482D0.mo9928n0(m16958m11);
                String mo9928n09 = mo12482D0.isNull(m16958m12) ? null : mo12482D0.mo9928n0(m16958m12);
                String mo9928n010 = mo12482D0.isNull(m16958m13) ? null : mo12482D0.mo9928n0(m16958m13);
                String mo9928n011 = mo12482D0.isNull(m16958m14) ? null : mo12482D0.mo9928n0(m16958m14);
                long j2 = mo12482D0.getLong(m16958m15);
                boolean z = ((int) mo12482D0.getLong(m16958m16)) != 0;
                int i = (int) mo12482D0.getLong(m16958m17);
                String mo9928n012 = mo12482D0.isNull(m16958m18) ? null : mo12482D0.mo9928n0(m16958m18);
                String mo9928n013 = mo12482D0.isNull(m16958m19) ? null : mo12482D0.mo9928n0(m16958m19);
                Integer valueOf3 = mo12482D0.isNull(m16958m20) ? null : Integer.valueOf((int) mo12482D0.getLong(m16958m20));
                if (valueOf3 != null) {
                    bool = Boolean.valueOf(valueOf3.intValue() != 0);
                } else {
                    bool = null;
                }
                transcriptionHistoryEntity = new TranscriptionHistoryEntity(mo9928n0, j, valueOf, valueOf2, mo9928n02, mo9928n03, mo9928n04, mo9928n05, mo9928n06, mo9928n07, mo9928n08, mo9928n09, mo9928n010, mo9928n011, j2, z, i, mo9928n012, mo9928n013, bool, mo12482D0.isNull(m16958m21) ? null : Integer.valueOf((int) mo12482D0.getLong(m16958m21)), mo12482D0.isNull(m16958m22) ? null : Integer.valueOf((int) mo12482D0.getLong(m16958m22)));
            }
            mo12482D0.close();
            return transcriptionHistoryEntity;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getCount$lambda$0(String str, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            return mo12482D0.mo9923A0() ? (int) mo12482D0.getLong(0) : 0;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TranscriptionHistoryEntity getFailedEntryByAudioFileName$lambda$0(String str, String str2, v95 v95Var) {
        Boolean bool;
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "startDate");
            int m16958m3 = nf4.m16958m(mo12482D0, "endDate");
            int m16958m4 = nf4.m16958m(mo12482D0, "audioDurationSeconds");
            int m16958m5 = nf4.m16958m(mo12482D0, "asrText");
            int m16958m6 = nf4.m16958m(mo12482D0, "llmText");
            int m16958m7 = nf4.m16958m(mo12482D0, "transcriptionText");
            int m16958m8 = nf4.m16958m(mo12482D0, "detectedLanguage");
            int m16958m9 = nf4.m16958m(mo12482D0, "audioFileName");
            int m16958m10 = nf4.m16958m(mo12482D0, "appBundleId");
            int m16958m11 = nf4.m16958m(mo12482D0, "status");
            int m16958m12 = nf4.m16958m(mo12482D0, "errorMessage");
            int m16958m13 = nf4.m16958m(mo12482D0, "fallbackReason");
            int m16958m14 = nf4.m16958m(mo12482D0, "fallbackErrorMessage");
            int m16958m15 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m16 = nf4.m16958m(mo12482D0, "needsUploading");
            int m16958m17 = nf4.m16958m(mo12482D0, "uploadAttempts");
            int m16958m18 = nf4.m16958m(mo12482D0, "serverFinalizedText");
            int m16958m19 = nf4.m16958m(mo12482D0, "transcriptOrigin");
            int m16958m20 = nf4.m16958m(mo12482D0, "calledExternalAsr");
            int m16958m21 = nf4.m16958m(mo12482D0, "numWordsCorrected");
            int m16958m22 = nf4.m16958m(mo12482D0, "numDictionaryReplacements");
            TranscriptionHistoryEntity transcriptionHistoryEntity = null;
            if (mo12482D0.mo9923A0()) {
                String mo9928n0 = mo12482D0.mo9928n0(m16958m);
                long j = mo12482D0.getLong(m16958m2);
                Long valueOf = mo12482D0.isNull(m16958m3) ? null : Long.valueOf(mo12482D0.getLong(m16958m3));
                Double valueOf2 = mo12482D0.isNull(m16958m4) ? null : Double.valueOf(mo12482D0.getDouble(m16958m4));
                String mo9928n02 = mo12482D0.isNull(m16958m5) ? null : mo12482D0.mo9928n0(m16958m5);
                String mo9928n03 = mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6);
                String mo9928n04 = mo12482D0.isNull(m16958m7) ? null : mo12482D0.mo9928n0(m16958m7);
                String mo9928n05 = mo12482D0.isNull(m16958m8) ? null : mo12482D0.mo9928n0(m16958m8);
                String mo9928n06 = mo12482D0.isNull(m16958m9) ? null : mo12482D0.mo9928n0(m16958m9);
                String mo9928n07 = mo12482D0.isNull(m16958m10) ? null : mo12482D0.mo9928n0(m16958m10);
                String mo9928n08 = mo12482D0.isNull(m16958m11) ? null : mo12482D0.mo9928n0(m16958m11);
                String mo9928n09 = mo12482D0.isNull(m16958m12) ? null : mo12482D0.mo9928n0(m16958m12);
                String mo9928n010 = mo12482D0.isNull(m16958m13) ? null : mo12482D0.mo9928n0(m16958m13);
                String mo9928n011 = mo12482D0.isNull(m16958m14) ? null : mo12482D0.mo9928n0(m16958m14);
                long j2 = mo12482D0.getLong(m16958m15);
                boolean z = ((int) mo12482D0.getLong(m16958m16)) != 0;
                int i = (int) mo12482D0.getLong(m16958m17);
                String mo9928n012 = mo12482D0.isNull(m16958m18) ? null : mo12482D0.mo9928n0(m16958m18);
                String mo9928n013 = mo12482D0.isNull(m16958m19) ? null : mo12482D0.mo9928n0(m16958m19);
                Integer valueOf3 = mo12482D0.isNull(m16958m20) ? null : Integer.valueOf((int) mo12482D0.getLong(m16958m20));
                if (valueOf3 != null) {
                    bool = Boolean.valueOf(valueOf3.intValue() != 0);
                } else {
                    bool = null;
                }
                transcriptionHistoryEntity = new TranscriptionHistoryEntity(mo9928n0, j, valueOf, valueOf2, mo9928n02, mo9928n03, mo9928n04, mo9928n05, mo9928n06, mo9928n07, mo9928n08, mo9928n09, mo9928n010, mo9928n011, j2, z, i, mo9928n012, mo9928n013, bool, mo12482D0.isNull(m16958m21) ? null : Integer.valueOf((int) mo12482D0.getLong(m16958m21)), mo12482D0.isNull(m16958m22) ? null : Integer.valueOf((int) mo12482D0.getLong(m16958m22)));
            }
            mo12482D0.close();
            return transcriptionHistoryEntity;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getLatestTranscriptionText$lambda$0(String str, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            String str2 = null;
            if (mo12482D0.mo9923A0() && !mo12482D0.isNull(0)) {
                str2 = mo12482D0.mo9928n0(0);
            }
            return str2;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getOldestAudioFileNames$lambda$0(String str, int i, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9925k(1, i);
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                arrayList.add(mo12482D0.isNull(0) ? null : mo12482D0.mo9928n0(0));
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getUnuploaded$lambda$0(String str, int i, int i2, v95 v95Var) {
        int i3;
        int i4;
        String mo9928n0;
        int i5;
        int i6;
        Integer valueOf;
        Boolean bool;
        int i7;
        Boolean bool2;
        Integer valueOf2;
        int i8;
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9925k(1, i);
            mo12482D0.mo9925k(2, i2);
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "startDate");
            int m16958m3 = nf4.m16958m(mo12482D0, "endDate");
            int m16958m4 = nf4.m16958m(mo12482D0, "audioDurationSeconds");
            int m16958m5 = nf4.m16958m(mo12482D0, "asrText");
            int m16958m6 = nf4.m16958m(mo12482D0, "llmText");
            int m16958m7 = nf4.m16958m(mo12482D0, "transcriptionText");
            int m16958m8 = nf4.m16958m(mo12482D0, "detectedLanguage");
            int m16958m9 = nf4.m16958m(mo12482D0, "audioFileName");
            int m16958m10 = nf4.m16958m(mo12482D0, "appBundleId");
            int m16958m11 = nf4.m16958m(mo12482D0, "status");
            int m16958m12 = nf4.m16958m(mo12482D0, "errorMessage");
            int m16958m13 = nf4.m16958m(mo12482D0, "fallbackReason");
            int m16958m14 = nf4.m16958m(mo12482D0, "fallbackErrorMessage");
            int m16958m15 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m16 = nf4.m16958m(mo12482D0, "needsUploading");
            int m16958m17 = nf4.m16958m(mo12482D0, "uploadAttempts");
            int m16958m18 = nf4.m16958m(mo12482D0, "serverFinalizedText");
            int m16958m19 = nf4.m16958m(mo12482D0, "transcriptOrigin");
            int m16958m20 = nf4.m16958m(mo12482D0, "calledExternalAsr");
            int m16958m21 = nf4.m16958m(mo12482D0, "numWordsCorrected");
            int m16958m22 = nf4.m16958m(mo12482D0, "numDictionaryReplacements");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                String mo9928n02 = mo12482D0.mo9928n0(m16958m);
                long j = mo12482D0.getLong(m16958m2);
                Integer num = null;
                Long valueOf3 = mo12482D0.isNull(m16958m3) ? null : Long.valueOf(mo12482D0.getLong(m16958m3));
                Double valueOf4 = mo12482D0.isNull(m16958m4) ? null : Double.valueOf(mo12482D0.getDouble(m16958m4));
                String mo9928n03 = mo12482D0.isNull(m16958m5) ? null : mo12482D0.mo9928n0(m16958m5);
                String mo9928n04 = mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6);
                String mo9928n05 = mo12482D0.isNull(m16958m7) ? null : mo12482D0.mo9928n0(m16958m7);
                String mo9928n06 = mo12482D0.isNull(m16958m8) ? null : mo12482D0.mo9928n0(m16958m8);
                String mo9928n07 = mo12482D0.isNull(m16958m9) ? null : mo12482D0.mo9928n0(m16958m9);
                String mo9928n08 = mo12482D0.isNull(m16958m10) ? null : mo12482D0.mo9928n0(m16958m10);
                String mo9928n09 = mo12482D0.isNull(m16958m11) ? null : mo12482D0.mo9928n0(m16958m11);
                String mo9928n010 = mo12482D0.isNull(m16958m12) ? null : mo12482D0.mo9928n0(m16958m12);
                String mo9928n011 = mo12482D0.isNull(m16958m13) ? null : mo12482D0.mo9928n0(m16958m13);
                if (mo12482D0.isNull(m16958m14)) {
                    int i9 = m16958m;
                    i3 = m16958m15;
                    i4 = i9;
                    mo9928n0 = null;
                } else {
                    int i10 = m16958m;
                    i3 = m16958m15;
                    i4 = i10;
                    mo9928n0 = mo12482D0.mo9928n0(m16958m14);
                }
                long j2 = mo12482D0.getLong(i3);
                int i11 = i3;
                int i12 = m16958m3;
                int i13 = m16958m16;
                int i14 = m16958m2;
                boolean z = ((int) mo12482D0.getLong(i13)) != 0;
                int i15 = m16958m17;
                int i16 = m16958m4;
                int i17 = (int) mo12482D0.getLong(i15);
                int i18 = m16958m18;
                String mo9928n012 = mo12482D0.isNull(i18) ? null : mo12482D0.mo9928n0(i18);
                int i19 = m16958m19;
                String mo9928n013 = mo12482D0.isNull(i19) ? null : mo12482D0.mo9928n0(i19);
                m16958m19 = i19;
                int i20 = m16958m20;
                if (mo12482D0.isNull(i20)) {
                    i5 = i15;
                    i6 = i17;
                    valueOf = null;
                } else {
                    i5 = i15;
                    i6 = i17;
                    valueOf = Integer.valueOf((int) mo12482D0.getLong(i20));
                }
                if (valueOf != null) {
                    bool = Boolean.valueOf(valueOf.intValue() != 0);
                } else {
                    bool = null;
                }
                int i21 = m16958m21;
                if (mo12482D0.isNull(i21)) {
                    i7 = i20;
                    bool2 = bool;
                    valueOf2 = null;
                } else {
                    i7 = i20;
                    bool2 = bool;
                    valueOf2 = Integer.valueOf((int) mo12482D0.getLong(i21));
                }
                int i22 = m16958m22;
                if (mo12482D0.isNull(i22)) {
                    i8 = i21;
                } else {
                    i8 = i21;
                    num = Integer.valueOf((int) mo12482D0.getLong(i22));
                }
                arrayList.add(new TranscriptionHistoryEntity(mo9928n02, j, valueOf3, valueOf4, mo9928n03, mo9928n04, mo9928n05, mo9928n06, mo9928n07, mo9928n08, mo9928n09, mo9928n010, mo9928n011, mo9928n0, j2, z, i6, mo9928n012, mo9928n013, bool2, valueOf2, num));
                m16958m2 = i14;
                m16958m16 = i13;
                m16958m3 = i12;
                m16958m18 = i18;
                m16958m4 = i16;
                m16958m17 = i5;
                m16958m20 = i7;
                m16958m21 = i8;
                m16958m22 = i22;
                m16958m = i4;
                m16958m15 = i11;
            }
            mo12482D0.close();
            return arrayList;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getUnuploadedCount$lambda$0(String str, int i, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9925k(1, i);
            return mo12482D0.mo9923A0() ? (int) mo12482D0.getLong(0) : 0;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit incrementUploadAttempts$lambda$0(String str, List list, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            Iterator it = list.iterator();
            int i = 1;
            while (it.hasNext()) {
                mo12482D0.mo9929y(i, (String) it.next());
                i++;
            }
            mo12482D0.mo9923A0();
            mo12482D0.close();
            return Unit.f27308a;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insert$lambda$0(TranscriptionHistoryDao_Impl transcriptionHistoryDao_Impl, TranscriptionHistoryEntity transcriptionHistoryEntity, v95 v95Var) {
        v95Var.getClass();
        transcriptionHistoryDao_Impl.__insertAdapterOfTranscriptionHistoryEntity.insert(v95Var, transcriptionHistoryEntity);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit markUploaded$lambda$0(String str, List list, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            Iterator it = list.iterator();
            int i = 1;
            while (it.hasNext()) {
                mo12482D0.mo9929y(i, (String) it.next());
                i++;
            }
            mo12482D0.mo9923A0();
            mo12482D0.close();
            return Unit.f27308a;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateTranscriptionResult$lambda$0(String str, String str2, String str3, String str4, String str5, String str6, Double d, String str7, String str8, Boolean bool, Integer num, Integer num2, String str9, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            if (str2 == null) {
                mo12482D0.mo9927m(1);
            } else {
                mo12482D0.mo9929y(1, str2);
            }
            if (str3 == null) {
                mo12482D0.mo9927m(2);
            } else {
                mo12482D0.mo9929y(2, str3);
            }
            if (str4 == null) {
                mo12482D0.mo9927m(3);
            } else {
                mo12482D0.mo9929y(3, str4);
            }
            if (str5 == null) {
                mo12482D0.mo9927m(4);
            } else {
                mo12482D0.mo9929y(4, str5);
            }
            if (str6 == null) {
                mo12482D0.mo9927m(5);
            } else {
                mo12482D0.mo9929y(5, str6);
            }
            if (d == null) {
                mo12482D0.mo9927m(6);
            } else {
                mo12482D0.mo9926l(d.doubleValue(), 6);
            }
            if (str7 == null) {
                mo12482D0.mo9927m(7);
            } else {
                mo12482D0.mo9929y(7, str7);
            }
            if (str8 == null) {
                mo12482D0.mo9927m(8);
            } else {
                mo12482D0.mo9929y(8, str8);
            }
            if ((bool != null ? Integer.valueOf(bool.booleanValue() ? 1 : 0) : null) == null) {
                mo12482D0.mo9927m(9);
            } else {
                mo12482D0.mo9925k(9, r1.intValue());
            }
            if (num == null) {
                mo12482D0.mo9927m(10);
            } else {
                mo12482D0.mo9925k(10, num.intValue());
            }
            if (num2 == null) {
                mo12482D0.mo9927m(11);
            } else {
                mo12482D0.mo9925k(11, num2.intValue());
            }
            mo12482D0.mo9929y(12, str9);
            mo12482D0.mo9923A0();
            mo12482D0.close();
            return Unit.f27308a;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object deleteAll(nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        nc6 nc6Var = new nc6(0);
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, nc6Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object deleteById(String str, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        ri5 ri5Var = new ri5(13);
        ri5Var.f36535e = str;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, ri5Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object deleteFailedEntriesByAudioFileName(String str, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        ri5 ri5Var = new ri5(15);
        ri5Var.f36535e = str;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, ri5Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object deleteOlderThan(long j, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        C3507od c3507od = new C3507od(6);
        c3507od.f33282e = j;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, c3507od, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object deleteOldest(int i, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        vk0 vk0Var = new vk0(14);
        vk0Var.f40457e = i;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, vk0Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object getAll(nv0<? super List<TranscriptionHistoryEntity>> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        nc6 nc6Var = new nc6(2);
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, nc6Var, true, false);
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object getAllAudioFileNames(nv0<? super List<String>> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        wy5 wy5Var = new wy5(28);
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, wy5Var, true, false);
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object getAudioFileNamesOlderThan(long j, nv0<? super List<String>> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        C3507od c3507od = new C3507od(5);
        c3507od.f33282e = j;
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, c3507od, true, false);
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object getById(String str, nv0<? super TranscriptionHistoryEntity> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        ri5 ri5Var = new ri5(14);
        ri5Var.f36535e = str;
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, ri5Var, true, false);
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object getCount(nv0<? super Integer> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        wy5 wy5Var = new wy5(29);
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, wy5Var, true, false);
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object getFailedEntryByAudioFileName(String str, nv0<? super TranscriptionHistoryEntity> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        ri5 ri5Var = new ri5(12);
        ri5Var.f36535e = str;
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, ri5Var, true, false);
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object getLatestTranscriptionText(nv0<? super String> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        nc6 nc6Var = new nc6(1);
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, nc6Var, true, false);
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object getOldestAudioFileNames(int i, nv0<? super List<String>> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        vk0 vk0Var = new vk0(15);
        vk0Var.f40457e = i;
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, vk0Var, true, false);
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object getUnuploaded(int i, int i2, nv0<? super List<TranscriptionHistoryEntity>> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        rl2 rl2Var = new rl2(2);
        rl2Var.f36618e = i2;
        rl2Var.f36619i = i;
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, rl2Var, true, false);
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object getUnuploadedCount(int i, nv0<? super Integer> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        vk0 vk0Var = new vk0(13);
        vk0Var.f40457e = i;
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, vk0Var, true, false);
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object incrementUploadAttempts(List<String> list, nv0<? super Unit> nv0Var) {
        StringBuilder sb = new StringBuilder("UPDATE transcription_history SET uploadAttempts = uploadAttempts + 1 WHERE id IN (");
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append("?");
            if (i < size - 1) {
                sb.append(",");
            }
        }
        sb.append(")");
        String sb2 = sb.toString();
        RoomDatabase roomDatabase = this.__db;
        lc6 lc6Var = new lc6(1);
        lc6Var.f30107e = sb2;
        lc6Var.f30108i = list;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, lc6Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object insert(TranscriptionHistoryEntity transcriptionHistoryEntity, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        z46 z46Var = new z46(7);
        z46Var.f44057i = this;
        z46Var.f44056e = transcriptionHistoryEntity;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, z46Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object insertWithCapacity(TranscriptionHistoryEntity transcriptionHistoryEntity, int i, nv0<? super Unit> nv0Var) {
        Object m1999d = AbstractC0598a.m1999d(nv0Var, this.__db, new TranscriptionHistoryDao_Impl$insertWithCapacity$2(this, transcriptionHistoryEntity, i, null));
        return m1999d == CoroutineSingletons.f27361d ? m1999d : Unit.f27308a;
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object markUploaded(List<String> list, nv0<? super Unit> nv0Var) {
        StringBuilder sb = new StringBuilder("UPDATE transcription_history SET needsUploading = 0 WHERE id IN (");
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            sb.append("?");
            if (i2 < size - 1) {
                sb.append(",");
            }
        }
        sb.append(")");
        String sb2 = sb.toString();
        RoomDatabase roomDatabase = this.__db;
        lc6 lc6Var = new lc6(i);
        lc6Var.f30107e = sb2;
        lc6Var.f30108i = list;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, lc6Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public AbstractC0558o pagingSource() {
        return new TranscriptionHistoryDao_Impl$pagingSource$1(new o85("SELECT * FROM transcription_history WHERE status IS NULL OR status != 'no_audio' ORDER BY createdAt DESC", new kl4(18)), this, this.__db, new String[]{"transcription_history"});
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object purgeOldest(int i, nv0<? super Unit> nv0Var) {
        Object m1999d = AbstractC0598a.m1999d(nv0Var, this.__db, new TranscriptionHistoryDao_Impl$purgeOldest$2(this, i, null));
        return m1999d == CoroutineSingletons.f27361d ? m1999d : Unit.f27308a;
    }

    @Override // com.wispr.data.transcription.TranscriptionHistoryDao
    public Object updateTranscriptionResult(String str, String str2, String str3, String str4, String str5, String str6, Double d, String str7, String str8, Boolean bool, Integer num, Integer num2, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        mc6 mc6Var = new mc6();
        mc6Var.f31210d = str2;
        mc6Var.f31211e = str3;
        mc6Var.f31212i = str4;
        mc6Var.f31213v = str5;
        mc6Var.f31214w = str6;
        mc6Var.f31203A = d;
        mc6Var.f31204B = str7;
        mc6Var.f31205L = str8;
        mc6Var.f31206M = bool;
        mc6Var.f31207N = num;
        mc6Var.f31208O = num2;
        mc6Var.f31209P = str;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, mc6Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/data/transcription/TranscriptionHistoryDao_Impl$Companion;", "", "<init>", "()V", "", "Lnz2;", "getRequiredConverters", "()Ljava/util/List;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<nz2> getRequiredConverters() {
            return EmptyList.f27311d;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/data/transcription/TranscriptionHistoryEntity.java =====
package com.wispr.data.transcription;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.sx2;
import p000.xp5;
import p000.y13;

@Metadata(m14735d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b=\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bé\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010E\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010(J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0005HÆ\u0003J\t\u0010Q\u001a\u00020\u0015HÆ\u0003J\t\u0010R\u001a\u00020\u0017HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u0010<J\u0010\u0010V\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u0010?J\u0010\u0010W\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u0010?J\u008c\u0002\u0010X\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0017HÆ\u0001¢\u0006\u0002\u0010YJ\u0014\u0010Z\u001a\u00020\u00152\b\u0010[\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\\\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010]\u001a\u00020\u0003HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b!¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010 R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010 R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010 R\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010#R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010 R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010 R\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u0010=\u001a\u0004\b;\u0010<R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u0017¢\u0006\n\n\u0002\u0010@\u001a\u0004\b>\u0010?R\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u0017¢\u0006\n\n\u0002\u0010@\u001a\u0004\bA\u0010?Ê\u0001\f\b_\u0012\b\b`\u0012\u0004\b\b(a¨\u0006^"}, m14736d2 = {"Lcom/wispr/data/transcription/TranscriptionHistoryEntity;", "", DiagnosticsEntry.ID_KEY, "", "startDate", "", "endDate", "audioDurationSeconds", "", "asrText", "llmText", "transcriptionText", "detectedLanguage", "audioFileName", "appBundleId", "status", "errorMessage", "fallbackReason", "fallbackErrorMessage", "createdAt", "needsUploading", "", "uploadAttempts", "", "serverFinalizedText", "transcriptOrigin", "calledExternalAsr", "numWordsCorrected", "numDictionaryReplacements", "<init>", "(Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getId", "()Ljava/lang/String;", "Landroidx/room/PrimaryKey;", "getStartDate", "()J", "getEndDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAudioDurationSeconds", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getAsrText", "getLlmText", "getTranscriptionText", "getDetectedLanguage", "getAudioFileName", "getAppBundleId", "getStatus", "getErrorMessage", "getFallbackReason", "getFallbackErrorMessage", "getCreatedAt", "getNeedsUploading", "()Z", "getUploadAttempts", "()I", "getServerFinalizedText", "getTranscriptOrigin", "getCalledExternalAsr", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNumWordsCorrected", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNumDictionaryReplacements", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "(Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/wispr/data/transcription/TranscriptionHistoryEntity;", "equals", "other", "hashCode", "toString", "Flow App:shared", "Landroidx/room/Entity;", "tableName", "transcription_history"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TranscriptionHistoryEntity {
    private final String appBundleId;
    private final String asrText;
    private final Double audioDurationSeconds;
    private final String audioFileName;
    private final Boolean calledExternalAsr;
    private final long createdAt;
    private final String detectedLanguage;
    private final Long endDate;
    private final String errorMessage;
    private final String fallbackErrorMessage;
    private final String fallbackReason;
    private final String id;
    private final String llmText;
    private final boolean needsUploading;
    private final Integer numDictionaryReplacements;
    private final Integer numWordsCorrected;
    private final String serverFinalizedText;
    private final long startDate;
    private final String status;
    private final String transcriptOrigin;
    private final String transcriptionText;
    private final int uploadAttempts;

    public /* synthetic */ TranscriptionHistoryEntity(String str, long j, Long l, Double d, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, long j2, boolean z, int i, String str12, String str13, Boolean bool, Integer num, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, l, d, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, (i2 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? System.currentTimeMillis() : j2, (32768 & i2) != 0 ? true : z, (65536 & i2) != 0 ? 0 : i, (131072 & i2) != 0 ? null : str12, (262144 & i2) != 0 ? null : str13, (524288 & i2) != 0 ? null : bool, (1048576 & i2) != 0 ? null : num, (i2 & 2097152) != 0 ? null : num2);
    }

    public static /* synthetic */ TranscriptionHistoryEntity copy$default(TranscriptionHistoryEntity transcriptionHistoryEntity, String str, long j, Long l, Double d, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, long j2, boolean z, int i, String str12, String str13, Boolean bool, Integer num, Integer num2, int i2, Object obj) {
        Integer num3;
        Integer num4;
        String str14 = (i2 & 1) != 0 ? transcriptionHistoryEntity.id : str;
        long j3 = (i2 & 2) != 0 ? transcriptionHistoryEntity.startDate : j;
        Long l2 = (i2 & 4) != 0 ? transcriptionHistoryEntity.endDate : l;
        Double d2 = (i2 & 8) != 0 ? transcriptionHistoryEntity.audioDurationSeconds : d;
        String str15 = (i2 & 16) != 0 ? transcriptionHistoryEntity.asrText : str2;
        String str16 = (i2 & 32) != 0 ? transcriptionHistoryEntity.llmText : str3;
        String str17 = (i2 & 64) != 0 ? transcriptionHistoryEntity.transcriptionText : str4;
        String str18 = (i2 & 128) != 0 ? transcriptionHistoryEntity.detectedLanguage : str5;
        String str19 = (i2 & y13.f42929j) != 0 ? transcriptionHistoryEntity.audioFileName : str6;
        String str20 = (i2 & 512) != 0 ? transcriptionHistoryEntity.appBundleId : str7;
        String str21 = (i2 & 1024) != 0 ? transcriptionHistoryEntity.status : str8;
        String str22 = (i2 & 2048) != 0 ? transcriptionHistoryEntity.errorMessage : str9;
        String str23 = (i2 & 4096) != 0 ? transcriptionHistoryEntity.fallbackReason : str10;
        String str24 = str14;
        String str25 = (i2 & 8192) != 0 ? transcriptionHistoryEntity.fallbackErrorMessage : str11;
        long j4 = (i2 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? transcriptionHistoryEntity.createdAt : j2;
        boolean z2 = (i2 & 32768) != 0 ? transcriptionHistoryEntity.needsUploading : z;
        int i3 = (i2 & ETagPayloadStore.CHUNK_CHARS) != 0 ? transcriptionHistoryEntity.uploadAttempts : i;
        boolean z3 = z2;
        String str26 = (i2 & 131072) != 0 ? transcriptionHistoryEntity.serverFinalizedText : str12;
        String str27 = (i2 & ETagPayloadStore.WRITE_BUFFER_BYTES) != 0 ? transcriptionHistoryEntity.transcriptOrigin : str13;
        Boolean bool2 = (i2 & 524288) != 0 ? transcriptionHistoryEntity.calledExternalAsr : bool;
        Integer num5 = (i2 & 1048576) != 0 ? transcriptionHistoryEntity.numWordsCorrected : num;
        if ((i2 & 2097152) != 0) {
            num4 = num5;
            num3 = transcriptionHistoryEntity.numDictionaryReplacements;
        } else {
            num3 = num2;
            num4 = num5;
        }
        return transcriptionHistoryEntity.copy(str24, j3, l2, d2, str15, str16, str17, str18, str19, str20, str21, str22, str23, str25, j4, z3, i3, str26, str27, bool2, num4, num3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final String getAppBundleId() {
        return this.appBundleId;
    }

    /* renamed from: component11, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component12, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: component13, reason: from getter */
    public final String getFallbackReason() {
        return this.fallbackReason;
    }

    /* renamed from: component14, reason: from getter */
    public final String getFallbackErrorMessage() {
        return this.fallbackErrorMessage;
    }

    /* renamed from: component15, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* renamed from: component16, reason: from getter */
    public final boolean getNeedsUploading() {
        return this.needsUploading;
    }

    /* renamed from: component17, reason: from getter */
    public final int getUploadAttempts() {
        return this.uploadAttempts;
    }

    /* renamed from: component18, reason: from getter */
    public final String getServerFinalizedText() {
        return this.serverFinalizedText;
    }

    /* renamed from: component19, reason: from getter */
    public final String getTranscriptOrigin() {
        return this.transcriptOrigin;
    }

    /* renamed from: component2, reason: from getter */
    public final long getStartDate() {
        return this.startDate;
    }

    /* renamed from: component20, reason: from getter */
    public final Boolean getCalledExternalAsr() {
        return this.calledExternalAsr;
    }

    /* renamed from: component21, reason: from getter */
    public final Integer getNumWordsCorrected() {
        return this.numWordsCorrected;
    }

    /* renamed from: component22, reason: from getter */
    public final Integer getNumDictionaryReplacements() {
        return this.numDictionaryReplacements;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getEndDate() {
        return this.endDate;
    }

    /* renamed from: component4, reason: from getter */
    public final Double getAudioDurationSeconds() {
        return this.audioDurationSeconds;
    }

    /* renamed from: component5, reason: from getter */
    public final String getAsrText() {
        return this.asrText;
    }

    /* renamed from: component6, reason: from getter */
    public final String getLlmText() {
        return this.llmText;
    }

    /* renamed from: component7, reason: from getter */
    public final String getTranscriptionText() {
        return this.transcriptionText;
    }

    /* renamed from: component8, reason: from getter */
    public final String getDetectedLanguage() {
        return this.detectedLanguage;
    }

    /* renamed from: component9, reason: from getter */
    public final String getAudioFileName() {
        return this.audioFileName;
    }

    public final TranscriptionHistoryEntity copy(String id, long startDate, Long endDate, Double audioDurationSeconds, String asrText, String llmText, String transcriptionText, String detectedLanguage, String audioFileName, String appBundleId, String status, String errorMessage, String fallbackReason, String fallbackErrorMessage, long createdAt, boolean needsUploading, int uploadAttempts, String serverFinalizedText, String transcriptOrigin, Boolean calledExternalAsr, Integer numWordsCorrected, Integer numDictionaryReplacements) {
        id.getClass();
        return new TranscriptionHistoryEntity(id, startDate, endDate, audioDurationSeconds, asrText, llmText, transcriptionText, detectedLanguage, audioFileName, appBundleId, status, errorMessage, fallbackReason, fallbackErrorMessage, createdAt, needsUploading, uploadAttempts, serverFinalizedText, transcriptOrigin, calledExternalAsr, numWordsCorrected, numDictionaryReplacements);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranscriptionHistoryEntity)) {
            return false;
        }
        TranscriptionHistoryEntity transcriptionHistoryEntity = (TranscriptionHistoryEntity) other;
        return Intrinsics.m14858c(this.id, transcriptionHistoryEntity.id) && this.startDate == transcriptionHistoryEntity.startDate && Intrinsics.m14858c(this.endDate, transcriptionHistoryEntity.endDate) && Intrinsics.m14858c(this.audioDurationSeconds, transcriptionHistoryEntity.audioDurationSeconds) && Intrinsics.m14858c(this.asrText, transcriptionHistoryEntity.asrText) && Intrinsics.m14858c(this.llmText, transcriptionHistoryEntity.llmText) && Intrinsics.m14858c(this.transcriptionText, transcriptionHistoryEntity.transcriptionText) && Intrinsics.m14858c(this.detectedLanguage, transcriptionHistoryEntity.detectedLanguage) && Intrinsics.m14858c(this.audioFileName, transcriptionHistoryEntity.audioFileName) && Intrinsics.m14858c(this.appBundleId, transcriptionHistoryEntity.appBundleId) && Intrinsics.m14858c(this.status, transcriptionHistoryEntity.status) && Intrinsics.m14858c(this.errorMessage, transcriptionHistoryEntity.errorMessage) && Intrinsics.m14858c(this.fallbackReason, transcriptionHistoryEntity.fallbackReason) && Intrinsics.m14858c(this.fallbackErrorMessage, transcriptionHistoryEntity.fallbackErrorMessage) && this.createdAt == transcriptionHistoryEntity.createdAt && this.needsUploading == transcriptionHistoryEntity.needsUploading && this.uploadAttempts == transcriptionHistoryEntity.uploadAttempts && Intrinsics.m14858c(this.serverFinalizedText, transcriptionHistoryEntity.serverFinalizedText) && Intrinsics.m14858c(this.transcriptOrigin, transcriptionHistoryEntity.transcriptOrigin) && Intrinsics.m14858c(this.calledExternalAsr, transcriptionHistoryEntity.calledExternalAsr) && Intrinsics.m14858c(this.numWordsCorrected, transcriptionHistoryEntity.numWordsCorrected) && Intrinsics.m14858c(this.numDictionaryReplacements, transcriptionHistoryEntity.numDictionaryReplacements);
    }

    public final String getAppBundleId() {
        return this.appBundleId;
    }

    public final String getAsrText() {
        return this.asrText;
    }

    public final Double getAudioDurationSeconds() {
        return this.audioDurationSeconds;
    }

    public final String getAudioFileName() {
        return this.audioFileName;
    }

    public final Boolean getCalledExternalAsr() {
        return this.calledExternalAsr;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getDetectedLanguage() {
        return this.detectedLanguage;
    }

    public final Long getEndDate() {
        return this.endDate;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getFallbackErrorMessage() {
        return this.fallbackErrorMessage;
    }

    public final String getFallbackReason() {
        return this.fallbackReason;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLlmText() {
        return this.llmText;
    }

    public final boolean getNeedsUploading() {
        return this.needsUploading;
    }

    public final Integer getNumDictionaryReplacements() {
        return this.numDictionaryReplacements;
    }

    public final Integer getNumWordsCorrected() {
        return this.numWordsCorrected;
    }

    public final String getServerFinalizedText() {
        return this.serverFinalizedText;
    }

    public final long getStartDate() {
        return this.startDate;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTranscriptOrigin() {
        return this.transcriptOrigin;
    }

    public final String getTranscriptionText() {
        return this.transcriptionText;
    }

    public final int getUploadAttempts() {
        return this.uploadAttempts;
    }

    public int hashCode() {
        int m19170b = sx2.m19170b(this.id.hashCode() * 31, 31, this.startDate);
        Long l = this.endDate;
        int hashCode = (m19170b + (l == null ? 0 : l.hashCode())) * 31;
        Double d = this.audioDurationSeconds;
        int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
        String str = this.asrText;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.llmText;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.transcriptionText;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.detectedLanguage;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.audioFileName;
        int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.appBundleId;
        int hashCode8 = (hashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.status;
        int hashCode9 = (hashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.errorMessage;
        int hashCode10 = (hashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.fallbackReason;
        int hashCode11 = (hashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.fallbackErrorMessage;
        int m19169a = sx2.m19169a(this.uploadAttempts, xp5.m20973e(sx2.m19170b((hashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31, 31, this.createdAt), 31, this.needsUploading), 31);
        String str11 = this.serverFinalizedText;
        int hashCode12 = (m19169a + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.transcriptOrigin;
        int hashCode13 = (hashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Boolean bool = this.calledExternalAsr;
        int hashCode14 = (hashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.numWordsCorrected;
        int hashCode15 = (hashCode14 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.numDictionaryReplacements;
        return hashCode15 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        long j = this.startDate;
        Long l = this.endDate;
        Double d = this.audioDurationSeconds;
        String str2 = this.asrText;
        String str3 = this.llmText;
        String str4 = this.transcriptionText;
        String str5 = this.detectedLanguage;
        String str6 = this.audioFileName;
        String str7 = this.appBundleId;
        String str8 = this.status;
        String str9 = this.errorMessage;
        String str10 = this.fallbackReason;
        String str11 = this.fallbackErrorMessage;
        long j2 = this.createdAt;
        boolean z = this.needsUploading;
        int i = this.uploadAttempts;
        String str12 = this.serverFinalizedText;
        String str13 = this.transcriptOrigin;
        Boolean bool = this.calledExternalAsr;
        Integer num = this.numWordsCorrected;
        Integer num2 = this.numDictionaryReplacements;
        StringBuilder sb = new StringBuilder("TranscriptionHistoryEntity(id=");
        sb.append(str);
        sb.append(", startDate=");
        sb.append(j);
        sb.append(", endDate=");
        sb.append(l);
        sb.append(", audioDurationSeconds=");
        sb.append(d);
        xp5.m20992x(sb, ", asrText=", str2, ", llmText=", str3);
        xp5.m20992x(sb, ", transcriptionText=", str4, ", detectedLanguage=", str5);
        xp5.m20992x(sb, ", audioFileName=", str6, ", appBundleId=", str7);
        xp5.m20992x(sb, ", status=", str8, ", errorMessage=", str9);
        xp5.m20992x(sb, ", fallbackReason=", str10, ", fallbackErrorMessage=", str11);
        AbstractC2387g.m11477C(sb, ", createdAt=", j2, ", needsUploading=");
        sb.append(z);
        sb.append(", uploadAttempts=");
        sb.append(i);
        sb.append(", serverFinalizedText=");
        xp5.m20992x(sb, str12, ", transcriptOrigin=", str13, ", calledExternalAsr=");
        sb.append(bool);
        sb.append(", numWordsCorrected=");
        sb.append(num);
        sb.append(", numDictionaryReplacements=");
        return xp5.m20982n(sb, num2, ")");
    }

    public TranscriptionHistoryEntity(String str, long j, Long l, Double d, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, long j2, boolean z, int i, String str12, String str13, Boolean bool, Integer num, Integer num2) {
        str.getClass();
        this.id = str;
        this.startDate = j;
        this.endDate = l;
        this.audioDurationSeconds = d;
        this.asrText = str2;
        this.llmText = str3;
        this.transcriptionText = str4;
        this.detectedLanguage = str5;
        this.audioFileName = str6;
        this.appBundleId = str7;
        this.status = str8;
        this.errorMessage = str9;
        this.fallbackReason = str10;
        this.fallbackErrorMessage = str11;
        this.createdAt = j2;
        this.needsUploading = z;
        this.uploadAttempts = i;
        this.serverFinalizedText = str12;
        this.transcriptOrigin = str13;
        this.calledExternalAsr = bool;
        this.numWordsCorrected = num;
        this.numDictionaryReplacements = num2;
    }
}
