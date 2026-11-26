
// ===== FILE: com/wispr/data/experiment/DictationReliabilityConfig.java =====
package com.wispr.data.experiment;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC2387g;
import p000.db0;
import p000.sx2;
import p000.xp5;
import p000.y13;

@Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 /2\u00020\u0001:\u0001/Bk\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u000eHÆ\u0003Jm\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010-\u001a\u00020.HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00060"}, m14736d2 = {"Lcom/wispr/data/experiment/DictationReliabilityConfig;", "", "commitDrainGraceMs", "", "tailDrainBudgetMs", "firstHeartbeatTimeoutMs", "heartbeatTimeoutMs", "postCommitHeartbeatTimeoutMs", "maxServerAudioLagSeconds", "", "keepAliveTimeoutMs", "audioBatchWindowMs", "channelIdleTimeoutSeconds", "immediateFirstFlushFrames", "", "<init>", "(JJJJJDJJJI)V", "getCommitDrainGraceMs", "()J", "getTailDrainBudgetMs", "getFirstHeartbeatTimeoutMs", "getHeartbeatTimeoutMs", "getPostCommitHeartbeatTimeoutMs", "getMaxServerAudioLagSeconds", "()D", "getKeepAliveTimeoutMs", "getAudioBatchWindowMs", "getChannelIdleTimeoutSeconds", "getImmediateFirstFlushFrames", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class DictationReliabilityConfig {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final DictationReliabilityConfig DEFAULT = new DictationReliabilityConfig(0, 0, 0, 0, 0, 0.0d, 0, 0, 0, 0, 1023, null);
    private final long audioBatchWindowMs;
    private final long channelIdleTimeoutSeconds;
    private final long commitDrainGraceMs;
    private final long firstHeartbeatTimeoutMs;
    private final long heartbeatTimeoutMs;
    private final int immediateFirstFlushFrames;
    private final long keepAliveTimeoutMs;
    private final double maxServerAudioLagSeconds;
    private final long postCommitHeartbeatTimeoutMs;
    private final long tailDrainBudgetMs;

    public /* synthetic */ DictationReliabilityConfig(long j, long j2, long j3, long j4, long j5, double d, long j6, long j7, long j8, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 250L : j, (i2 & 2) != 0 ? 120L : j2, (i2 & 4) != 0 ? 8000L : j3, (i2 & 8) != 0 ? 4000L : j4, (i2 & 16) != 0 ? 2000L : j5, (i2 & 32) != 0 ? 2.0d : d, (i2 & 64) == 0 ? j6 : 2000L, (i2 & 128) != 0 ? 100L : j7, (i2 & y13.f42929j) != 0 ? 30L : j8, (i2 & 512) != 0 ? 0 : i);
    }

    /* renamed from: component1, reason: from getter */
    public final long getCommitDrainGraceMs() {
        return this.commitDrainGraceMs;
    }

    /* renamed from: component10, reason: from getter */
    public final int getImmediateFirstFlushFrames() {
        return this.immediateFirstFlushFrames;
    }

    /* renamed from: component2, reason: from getter */
    public final long getTailDrainBudgetMs() {
        return this.tailDrainBudgetMs;
    }

    /* renamed from: component3, reason: from getter */
    public final long getFirstHeartbeatTimeoutMs() {
        return this.firstHeartbeatTimeoutMs;
    }

    /* renamed from: component4, reason: from getter */
    public final long getHeartbeatTimeoutMs() {
        return this.heartbeatTimeoutMs;
    }

    /* renamed from: component5, reason: from getter */
    public final long getPostCommitHeartbeatTimeoutMs() {
        return this.postCommitHeartbeatTimeoutMs;
    }

    /* renamed from: component6, reason: from getter */
    public final double getMaxServerAudioLagSeconds() {
        return this.maxServerAudioLagSeconds;
    }

    /* renamed from: component7, reason: from getter */
    public final long getKeepAliveTimeoutMs() {
        return this.keepAliveTimeoutMs;
    }

    /* renamed from: component8, reason: from getter */
    public final long getAudioBatchWindowMs() {
        return this.audioBatchWindowMs;
    }

    /* renamed from: component9, reason: from getter */
    public final long getChannelIdleTimeoutSeconds() {
        return this.channelIdleTimeoutSeconds;
    }

    public final DictationReliabilityConfig copy(long commitDrainGraceMs, long tailDrainBudgetMs, long firstHeartbeatTimeoutMs, long heartbeatTimeoutMs, long postCommitHeartbeatTimeoutMs, double maxServerAudioLagSeconds, long keepAliveTimeoutMs, long audioBatchWindowMs, long channelIdleTimeoutSeconds, int immediateFirstFlushFrames) {
        return new DictationReliabilityConfig(commitDrainGraceMs, tailDrainBudgetMs, firstHeartbeatTimeoutMs, heartbeatTimeoutMs, postCommitHeartbeatTimeoutMs, maxServerAudioLagSeconds, keepAliveTimeoutMs, audioBatchWindowMs, channelIdleTimeoutSeconds, immediateFirstFlushFrames);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DictationReliabilityConfig)) {
            return false;
        }
        DictationReliabilityConfig dictationReliabilityConfig = (DictationReliabilityConfig) other;
        return this.commitDrainGraceMs == dictationReliabilityConfig.commitDrainGraceMs && this.tailDrainBudgetMs == dictationReliabilityConfig.tailDrainBudgetMs && this.firstHeartbeatTimeoutMs == dictationReliabilityConfig.firstHeartbeatTimeoutMs && this.heartbeatTimeoutMs == dictationReliabilityConfig.heartbeatTimeoutMs && this.postCommitHeartbeatTimeoutMs == dictationReliabilityConfig.postCommitHeartbeatTimeoutMs && Double.compare(this.maxServerAudioLagSeconds, dictationReliabilityConfig.maxServerAudioLagSeconds) == 0 && this.keepAliveTimeoutMs == dictationReliabilityConfig.keepAliveTimeoutMs && this.audioBatchWindowMs == dictationReliabilityConfig.audioBatchWindowMs && this.channelIdleTimeoutSeconds == dictationReliabilityConfig.channelIdleTimeoutSeconds && this.immediateFirstFlushFrames == dictationReliabilityConfig.immediateFirstFlushFrames;
    }

    public final long getAudioBatchWindowMs() {
        return this.audioBatchWindowMs;
    }

    public final long getChannelIdleTimeoutSeconds() {
        return this.channelIdleTimeoutSeconds;
    }

    public final long getCommitDrainGraceMs() {
        return this.commitDrainGraceMs;
    }

    public final long getFirstHeartbeatTimeoutMs() {
        return this.firstHeartbeatTimeoutMs;
    }

    public final long getHeartbeatTimeoutMs() {
        return this.heartbeatTimeoutMs;
    }

    public final int getImmediateFirstFlushFrames() {
        return this.immediateFirstFlushFrames;
    }

    public final long getKeepAliveTimeoutMs() {
        return this.keepAliveTimeoutMs;
    }

    public final double getMaxServerAudioLagSeconds() {
        return this.maxServerAudioLagSeconds;
    }

    public final long getPostCommitHeartbeatTimeoutMs() {
        return this.postCommitHeartbeatTimeoutMs;
    }

    public final long getTailDrainBudgetMs() {
        return this.tailDrainBudgetMs;
    }

    public int hashCode() {
        return Integer.hashCode(this.immediateFirstFlushFrames) + sx2.m19170b(sx2.m19170b(sx2.m19170b((Double.hashCode(this.maxServerAudioLagSeconds) + sx2.m19170b(sx2.m19170b(sx2.m19170b(sx2.m19170b(Long.hashCode(this.commitDrainGraceMs) * 31, 31, this.tailDrainBudgetMs), 31, this.firstHeartbeatTimeoutMs), 31, this.heartbeatTimeoutMs), 31, this.postCommitHeartbeatTimeoutMs)) * 31, 31, this.keepAliveTimeoutMs), 31, this.audioBatchWindowMs), 31, this.channelIdleTimeoutSeconds);
    }

    public String toString() {
        long j = this.commitDrainGraceMs;
        long j2 = this.tailDrainBudgetMs;
        long j3 = this.firstHeartbeatTimeoutMs;
        long j4 = this.heartbeatTimeoutMs;
        long j5 = this.postCommitHeartbeatTimeoutMs;
        double d = this.maxServerAudioLagSeconds;
        long j6 = this.keepAliveTimeoutMs;
        long j7 = this.audioBatchWindowMs;
        long j8 = this.channelIdleTimeoutSeconds;
        int i = this.immediateFirstFlushFrames;
        StringBuilder m20984p = xp5.m20984p(j, "DictationReliabilityConfig(commitDrainGraceMs=", ", tailDrainBudgetMs=");
        m20984p.append(j2);
        AbstractC2387g.m11477C(m20984p, ", firstHeartbeatTimeoutMs=", j3, ", heartbeatTimeoutMs=");
        m20984p.append(j4);
        AbstractC2387g.m11477C(m20984p, ", postCommitHeartbeatTimeoutMs=", j5, ", maxServerAudioLagSeconds=");
        m20984p.append(d);
        AbstractC2387g.m11477C(m20984p, ", keepAliveTimeoutMs=", j6, ", audioBatchWindowMs=");
        m20984p.append(j7);
        AbstractC2387g.m11477C(m20984p, ", channelIdleTimeoutSeconds=", j8, ", immediateFirstFlushFrames=");
        return db0.m9163m(m20984p, i, ")");
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/data/experiment/DictationReliabilityConfig$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/wispr/data/experiment/DictationReliabilityConfig;", "getDEFAULT", "()Lcom/wispr/data/experiment/DictationReliabilityConfig;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DictationReliabilityConfig getDEFAULT() {
            return DictationReliabilityConfig.DEFAULT;
        }

        private Companion() {
        }
    }

    public DictationReliabilityConfig(long j, long j2, long j3, long j4, long j5, double d, long j6, long j7, long j8, int i) {
        this.commitDrainGraceMs = j;
        this.tailDrainBudgetMs = j2;
        this.firstHeartbeatTimeoutMs = j3;
        this.heartbeatTimeoutMs = j4;
        this.postCommitHeartbeatTimeoutMs = j5;
        this.maxServerAudioLagSeconds = d;
        this.keepAliveTimeoutMs = j6;
        this.audioBatchWindowMs = j7;
        this.channelIdleTimeoutSeconds = j8;
        this.immediateFirstFlushFrames = i;
    }

    public DictationReliabilityConfig() {
        this(0L, 0L, 0L, 0L, 0L, 0.0d, 0L, 0L, 0L, 0, 1023, null);
    }
}

// ===== FILE: com/wispr/data/experiment/DictationReliabilityConfigKt.java =====
package com.wispr.data.experiment;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import com.wispr.flowapp.activity.PipAccessibilityDelayGate;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import java.util.Map;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u001a$\u0010\u000b\u001a\u00020\u0007*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002\u001a$\u0010\u0010\u001a\u00020\u0005*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002\u001a$\u0010\u0011\u001a\u00020\n*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nH\u0002\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m14736d2 = {"parseDictationReliabilityConfig", "Lcom/wispr/data/experiment/DictationReliabilityConfig;", PipAccessibilityDelayGate.DELAY_SOURCE_PAYLOAD, "", "MAX_IMMEDIATE_FLUSH_FRAMES", "", "MIN_HEARTBEAT_WINDOW_MS", "", "MAX_AUDIO_BATCH_WINDOW_MS", "MIN_SERVER_AUDIO_LAG_SECONDS", "", "positiveLong", "", SubscriberAttributeKt.JSON_NAME_KEY, "", WeeklyWordLimitsSnapshot.SOURCE_FALLBACK, "nonNegativeInt", "positiveDouble", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictationReliabilityConfigKt {
    private static final long MAX_AUDIO_BATCH_WINDOW_MS = 1000;
    private static final int MAX_IMMEDIATE_FLUSH_FRAMES = 25;
    private static final long MIN_HEARTBEAT_WINDOW_MS = 500;
    private static final double MIN_SERVER_AUDIO_LAG_SECONDS = 2.0d;

    private static final int nonNegativeInt(Map<?, ?> map, String str, int i) {
        Object obj = map.get(str);
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            long longValue = number.longValue();
            if (longValue >= 0) {
                if (longValue > 2147483647L) {
                    longValue = 2147483647L;
                }
                return (int) longValue;
            }
        }
        return i;
    }

    public static final DictationReliabilityConfig parseDictationReliabilityConfig(Object obj) {
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null) {
            return DictationReliabilityConfig.INSTANCE.getDEFAULT();
        }
        DictationReliabilityConfig dictationReliabilityConfig = DictationReliabilityConfig.INSTANCE.getDEFAULT();
        long positiveLong = positiveLong(map, "commit_drain_grace_ms", dictationReliabilityConfig.getCommitDrainGraceMs());
        long positiveLong2 = positiveLong(map, "tail_drain_budget_ms", dictationReliabilityConfig.getTailDrainBudgetMs());
        long positiveLong3 = positiveLong(map, "first_heartbeat_timeout_ms", dictationReliabilityConfig.getFirstHeartbeatTimeoutMs());
        if (positiveLong3 < 500) {
            positiveLong3 = 500;
        }
        long positiveLong4 = positiveLong(map, "heartbeat_timeout_ms", dictationReliabilityConfig.getHeartbeatTimeoutMs());
        if (positiveLong4 < 500) {
            positiveLong4 = 500;
        }
        long positiveLong5 = positiveLong(map, "post_commit_heartbeat_timeout_ms", dictationReliabilityConfig.getPostCommitHeartbeatTimeoutMs());
        long j = positiveLong5 >= 500 ? positiveLong5 : 500L;
        double positiveDouble = positiveDouble(map, "max_server_audio_lag_seconds", dictationReliabilityConfig.getMaxServerAudioLagSeconds());
        if (positiveDouble < MIN_SERVER_AUDIO_LAG_SECONDS) {
            positiveDouble = 2.0d;
        }
        long positiveLong6 = positiveLong(map, "keep_alive_timeout_ms", dictationReliabilityConfig.getKeepAliveTimeoutMs());
        long positiveLong7 = positiveLong(map, "audio_batch_window_ms", dictationReliabilityConfig.getAudioBatchWindowMs());
        if (positiveLong7 > 1000) {
            positiveLong7 = 1000;
        }
        long j2 = positiveLong7;
        long positiveLong8 = positiveLong(map, "channel_idle_timeout_seconds", dictationReliabilityConfig.getChannelIdleTimeoutSeconds());
        int nonNegativeInt = nonNegativeInt(map, "immediate_first_flush_frames", dictationReliabilityConfig.getImmediateFirstFlushFrames());
        return new DictationReliabilityConfig(positiveLong, positiveLong2, positiveLong3, positiveLong4, j, positiveDouble, positiveLong6, j2, positiveLong8, nonNegativeInt > 25 ? 25 : nonNegativeInt);
    }

    private static final double positiveDouble(Map<?, ?> map, String str, double d) {
        Object obj = map.get(str);
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            double doubleValue = number.doubleValue();
            if (doubleValue > 0.0d && Math.abs(doubleValue) <= Double.MAX_VALUE) {
                return doubleValue;
            }
        }
        return d;
    }

    private static final long positiveLong(Map<?, ?> map, String str, long j) {
        Object obj = map.get(str);
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            long longValue = number.longValue();
            if (longValue > 0) {
                return longValue;
            }
        }
        return j;
    }
}

// ===== FILE: com/wispr/data/experiment/ExperimentsInteractor.java =====
package com.wispr.data.experiment;

import com.wispr.shared.flow.FlowBarExperiment;
import com.wispr.shared.flow.FlowBubbleStyle;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/data/experiment/ExperimentsInteractor;", "", "experimentsRepository", "Lcom/wispr/data/experiment/ExperimentsRepository;", "<init>", "(Lcom/wispr/data/experiment/ExperimentsRepository;)V", "Ljavax/inject/Inject;", "flowBarStyle", "Lcom/wispr/shared/flow/FlowBubbleStyle;", "isEnabled", "", "flowBarExperiment", "Lcom/wispr/shared/flow/FlowBarExperiment;", "set", "", "enabled", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ExperimentsInteractor {
    private final ExperimentsRepository experimentsRepository;

    public ExperimentsInteractor(ExperimentsRepository experimentsRepository) {
        experimentsRepository.getClass();
        this.experimentsRepository = experimentsRepository;
    }

    public final FlowBubbleStyle flowBarStyle() {
        return this.experimentsRepository.flowBarStyle();
    }

    public final boolean isEnabled(FlowBarExperiment flowBarExperiment) {
        flowBarExperiment.getClass();
        return this.experimentsRepository.isEnabled(flowBarExperiment);
    }

    public final void set(boolean enabled, FlowBarExperiment flowBarExperiment) {
        flowBarExperiment.getClass();
        this.experimentsRepository.setExperiment(enabled, flowBarExperiment);
    }
}

// ===== FILE: com/wispr/data/experiment/ExperimentsInteractor_Factory.java =====
package com.wispr.data.experiment;

import p000.xw4;

/* loaded from: classes2.dex */
public final class ExperimentsInteractor_Factory implements xw4 {
    private final xw4 experimentsRepositoryProvider;

    private ExperimentsInteractor_Factory(xw4 xw4Var) {
        this.experimentsRepositoryProvider = xw4Var;
    }

    public static ExperimentsInteractor_Factory create(xw4 xw4Var) {
        return new ExperimentsInteractor_Factory(xw4Var);
    }

    public static ExperimentsInteractor newInstance(ExperimentsRepository experimentsRepository) {
        return new ExperimentsInteractor(experimentsRepository);
    }

    @Override // p000.yw4
    public ExperimentsInteractor get() {
        return newInstance((ExperimentsRepository) this.experimentsRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/data/experiment/ExperimentsRepository.java =====
package com.wispr.data.experiment;

import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.shared.flow.FlowBarExperiment;
import com.wispr.shared.flow.FlowBubbleStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0007\u001a\u00020\b*\u0004\u0018\u00010\tH\u0002J\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b\u0014¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/data/experiment/ExperimentsRepository;", "", "sharedPrefsManager", "Lcom/wispr/data/preferences/SharedPrefsManager;", "<init>", "(Lcom/wispr/data/preferences/SharedPrefsManager;)V", "Ljavax/inject/Inject;", "toFlowBarStyle", "Lcom/wispr/shared/flow/FlowBubbleStyle;", "", "flowBarStyle", "isEnabled", "", "flowBarExperiment", "Lcom/wispr/shared/flow/FlowBarExperiment;", "setExperiment", "", "enabled", "Companion", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ExperimentsRepository {
    private static final String KEY_BAR_STYLE = "bar_style";
    private final SharedPrefsManager sharedPrefsManager;

    public ExperimentsRepository(SharedPrefsManager sharedPrefsManager) {
        sharedPrefsManager.getClass();
        this.sharedPrefsManager = sharedPrefsManager;
    }

    private final FlowBubbleStyle toFlowBarStyle(String str) {
        FlowBubbleStyle.MaterialG3Style materialG3Style = FlowBubbleStyle.MaterialG3Style.INSTANCE;
        Intrinsics.m14858c(str, materialG3Style.toString());
        return materialG3Style;
    }

    public final FlowBubbleStyle flowBarStyle() {
        return FlowBubbleStyle.MaterialG3Style.INSTANCE;
    }

    public final boolean isEnabled(FlowBarExperiment flowBarExperiment) {
        flowBarExperiment.getClass();
        return this.sharedPrefsManager.getBoolean(flowBarExperiment.toString(), false);
    }

    public final void setExperiment(boolean enabled, FlowBarExperiment flowBarExperiment) {
        flowBarExperiment.getClass();
        SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, flowBarExperiment.toString(), enabled, false, 4, null);
    }
}

// ===== FILE: com/wispr/data/experiment/ExperimentsRepository_Factory.java =====
package com.wispr.data.experiment;

import com.wispr.data.preferences.SharedPrefsManager;
import p000.xw4;

/* loaded from: classes2.dex */
public final class ExperimentsRepository_Factory implements xw4 {
    private final xw4 sharedPrefsManagerProvider;

    private ExperimentsRepository_Factory(xw4 xw4Var) {
        this.sharedPrefsManagerProvider = xw4Var;
    }

    public static ExperimentsRepository_Factory create(xw4 xw4Var) {
        return new ExperimentsRepository_Factory(xw4Var);
    }

    public static ExperimentsRepository newInstance(SharedPrefsManager sharedPrefsManager) {
        return new ExperimentsRepository(sharedPrefsManager);
    }

    @Override // p000.yw4
    public ExperimentsRepository get() {
        return newInstance((SharedPrefsManager) this.sharedPrefsManagerProvider.get());
    }
}

// ===== FILE: com/wispr/data/experiment/FlagPayloadCodec.java =====
package com.wispr.data.experiment;

import com.wispr.flowapp.activity.PipAccessibilityDelayGate;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.text.C3327c;
import kotlinx.serialization.json.AbstractC3362b;
import kotlinx.serialization.json.AbstractC3364d;
import kotlinx.serialization.json.C3361a;
import kotlinx.serialization.json.C3363c;
import kotlinx.serialization.json.JsonNull;
import p000.db7;
import p000.gv2;
import p000.in1;
import p000.ok0;
import p000.ra0;
import p000.u55;
import p000.um3;
import p000.vv2;
import p000.xu2;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\t\u001a\u00020\u000e2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0002¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/data/experiment/FlagPayloadCodec;", "", "<init>", "()V", "Lkotlinx/serialization/json/b;", "element", "toKotlin", "(Lkotlinx/serialization/json/b;)Ljava/lang/Object;", "value", "toJson", "(Ljava/lang/Object;)Lkotlinx/serialization/json/b;", "", "", "map", "Lkotlinx/serialization/json/c;", "(Ljava/util/Map;)Lkotlinx/serialization/json/c;", PipAccessibilityDelayGate.DELAY_SOURCE_PAYLOAD, "asMap", "(Ljava/lang/Object;)Ljava/util/Map;", "encode", "(Ljava/lang/Object;)Ljava/lang/String;", "encoded", "decode", "(Ljava/lang/String;)Ljava/util/Map;", "Lxu2;", "json", "Lxu2;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class FlagPayloadCodec {
    public static final FlagPayloadCodec INSTANCE = new FlagPayloadCodec();
    private static final xu2 json = db7.m9211a(new in1(9));

    private FlagPayloadCodec() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(gv2 gv2Var) {
        gv2Var.getClass();
        gv2Var.f19760c = true;
        gv2Var.f19761d = true;
        return Unit.f27308a;
    }

    private final AbstractC3362b toJson(Object value) {
        Objects.checkIndex(0, 6);
        if (value == null) {
            return JsonNull.INSTANCE;
        }
        if (value instanceof Boolean) {
            return vv2.m20269a((Boolean) value);
        }
        if (value instanceof Number) {
            return vv2.m20270b((Number) value);
        }
        if (value instanceof String) {
            return vv2.m20271c((String) value);
        }
        if (value instanceof List) {
            Iterable iterable = (Iterable) value;
            ArrayList arrayList = new ArrayList(ok0.m17613p(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(INSTANCE.toJson(it.next()));
            }
            C3361a c3361a = new C3361a();
            c3361a.f29357d = arrayList;
            return c3361a;
        }
        if (!(value instanceof Map)) {
            return vv2.m20271c(value.toString());
        }
        Set<Map.Entry> entrySet = ((Map) value).entrySet();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : entrySet) {
            Object key = entry.getKey();
            Object value2 = entry.getValue();
            String str = key instanceof String ? (String) key : null;
            Pair pair = str != null ? new Pair(str, value2) : null;
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        return toJson(C3248c.m14847o(arrayList2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object toKotlin(AbstractC3362b element) {
        Objects.checkIndex(0, 5);
        if (element != 0) {
            if (element instanceof JsonNull) {
                return null;
            }
            if (element instanceof AbstractC3364d) {
                AbstractC3364d abstractC3364d = (AbstractC3364d) element;
                if (abstractC3364d.mo10298b()) {
                    return abstractC3364d.mo10297a();
                }
                Boolean m20273e = vv2.m20273e(abstractC3364d);
                if (m20273e != null) {
                    return m20273e;
                }
                Double m15200f = C3327c.m15200f(abstractC3364d.mo10297a());
                return m15200f == null ? abstractC3364d.mo10297a() : m15200f;
            }
            if (element instanceof C3361a) {
                Iterable iterable = (Iterable) element;
                ArrayList arrayList = new ArrayList(ok0.m17613p(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(INSTANCE.toKotlin((AbstractC3362b) it.next()));
                }
                return arrayList;
            }
            if (element instanceof C3363c) {
                Map map = (Map) element;
                LinkedHashMap linkedHashMap = new LinkedHashMap(um3.m19855a(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), INSTANCE.toKotlin((AbstractC3362b) entry.getValue()));
                }
                return linkedHashMap;
            }
        }
        ra0.m18540d();
        return null;
    }

    public final Map<String, Object> asMap(Object payload) {
        Object m14747a;
        Objects.checkIndex(0, 3);
        if (payload == null) {
            return null;
        }
        if (payload instanceof Map) {
            Set<Map.Entry> entrySet = ((Map) payload).entrySet();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : entrySet) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                String str = key instanceof String ? (String) key : null;
                Pair pair = str != null ? new Pair(str, value) : null;
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            return C3248c.m14847o(arrayList);
        }
        if (!(payload instanceof String)) {
            return null;
        }
        try {
            u55 u55Var = Result.f27295e;
            m14747a = json.m21028e((String) payload);
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        if (m14747a instanceof Result.Failure) {
            m14747a = null;
        }
        AbstractC3362b abstractC3362b = (AbstractC3362b) m14747a;
        if (abstractC3362b == null) {
            return null;
        }
        C3363c c3363c = abstractC3362b instanceof C3363c ? (C3363c) abstractC3362b : null;
        if (c3363c == null) {
            return null;
        }
        Map map = c3363c.f29358d;
        LinkedHashMap linkedHashMap = new LinkedHashMap(um3.m19855a(map.size()));
        for (Map.Entry entry2 : map.entrySet()) {
            linkedHashMap.put(entry2.getKey(), INSTANCE.toKotlin((AbstractC3362b) entry2.getValue()));
        }
        return linkedHashMap;
    }

    public final Map<String, Object> decode(String encoded) {
        if (encoded != null) {
            return INSTANCE.asMap(encoded);
        }
        return null;
    }

    public final String encode(Object payload) {
        Map<String, ? extends Object> asMap = asMap(payload);
        if (asMap != null) {
            return json.m21027d(C3363c.Companion.serializer(), INSTANCE.toJson(asMap));
        }
        return null;
    }

    private final C3363c toJson(Map<String, ? extends Object> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(um3.m19855a(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), INSTANCE.toJson(entry.getValue()));
        }
        C3363c c3363c = new C3363c();
        c3363c.f29358d = linkedHashMap;
        VarHandle.storeStoreFence();
        return c3363c;
    }
}

// ===== FILE: com/wispr/data/experiment/GeneratedJsonAdapter.java =====
package com.wispr.data.experiment;

import com.squareup.moshi.C1694g;
import com.squareup.moshi.JsonAdapter;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import p000.fl6;
import p000.jl0;
import p000.ox2;
import p000.uw2;
import p000.vw2;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/data/experiment/LaunchRemoteConfigJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/wispr/data/experiment/LaunchRemoteConfig;", "Lcom/squareup/moshi/g;", "moshi", "<init>", "(Lcom/squareup/moshi/g;)V", "", "toString", "()Ljava/lang/String;", "Lvw2;", "reader", "fromJson", "(Lvw2;)Lcom/wispr/data/experiment/LaunchRemoteConfig;", "Lox2;", "writer", "value_", "", "toJson", "(Lox2;Lcom/wispr/data/experiment/LaunchRemoteConfig;)V", "Luw2;", "options", "Luw2;", "stringAdapter", "Lcom/squareup/moshi/JsonAdapter;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.data.experiment.LaunchRemoteConfigJsonAdapter, reason: from toString */
/* loaded from: classes2.dex */
public final class GeneratedJsonAdapter extends JsonAdapter<LaunchRemoteConfig> {
    private final uw2 options;
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(C1694g c1694g) {
        c1694g.getClass();
        this.options = uw2.m19895a("config_version", "force_update_version");
        this.stringAdapter = c1694g.m4971c(String.class, EmptySet.f27313d, "configVersion");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    public LaunchRemoteConfig fromJson(vw2 reader) {
        reader.getClass();
        reader.mo14452g();
        String str = null;
        String str2 = null;
        while (reader.mo14427D()) {
            int mo14429H0 = reader.mo14429H0(this.options);
            if (mo14429H0 == -1) {
                reader.mo14431J0();
                reader.mo14433K0();
            } else if (mo14429H0 == 0) {
                str = this.stringAdapter.fromJson(reader);
                if (str == null) {
                    throw fl6.m10583m("configVersion", "config_version", reader);
                }
            } else if (mo14429H0 == 1 && (str2 = this.stringAdapter.fromJson(reader)) == null) {
                throw fl6.m10583m("forceUpdateVersion", "force_update_version", reader);
            }
        }
        reader.mo14455w();
        if (str == null) {
            throw fl6.m10577g("configVersion", "config_version", reader);
        }
        if (str2 != null) {
            return new LaunchRemoteConfig(str, str2);
        }
        throw fl6.m10577g("forceUpdateVersion", "force_update_version", reader);
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(ox2 writer, LaunchRemoteConfig value_) {
        writer.getClass();
        if (value_ == null) {
            jl0.m14282d("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        writer.mo4965g();
        writer.mo4960K("config_version");
        this.stringAdapter.toJson(writer, (ox2) value_.getConfigVersion());
        writer.mo4960K("force_update_version");
        this.stringAdapter.toJson(writer, (ox2) value_.getForceUpdateVersion());
        writer.mo4956A();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(40);
        sb.append("GeneratedJsonAdapter(LaunchRemoteConfig)");
        return sb.toString();
    }
}

// ===== FILE: com/wispr/data/experiment/GhostRecoveryArm.java =====
package com.wispr.data.experiment;

import com.wispr.flowapp.sentry.BubbleVisibilityDailySampling;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.ok0;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fj\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/data/experiment/GhostRecoveryArm;", "", "variant", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getVariant", "()Ljava/lang/String;", "OFF", "PROBE_ONLY", "FRESH_ATTACH", "FULL", "probes", "", "getProbes", "()Z", "attaches", "getAttaches", "surfaces", "getSurfaces", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class GhostRecoveryArm {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ GhostRecoveryArm[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final Set<String> VARIANTS;
    private final String variant;
    public static final GhostRecoveryArm OFF = new GhostRecoveryArm("OFF", 0, "off");
    public static final GhostRecoveryArm PROBE_ONLY = new GhostRecoveryArm("PROBE_ONLY", 1, "probe_only");
    public static final GhostRecoveryArm FRESH_ATTACH = new GhostRecoveryArm("FRESH_ATTACH", 2, "fresh_attach");
    public static final GhostRecoveryArm FULL = new GhostRecoveryArm("FULL", 3, BubbleVisibilityDailySampling.VARIANT_FULL);

    private static final /* synthetic */ GhostRecoveryArm[] $values() {
        return new GhostRecoveryArm[]{OFF, PROBE_ONLY, FRESH_ATTACH, FULL};
    }

    static {
        GhostRecoveryArm[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
        INSTANCE = new Companion(null);
        qm1 entries = getEntries();
        ArrayList arrayList = new ArrayList(ok0.m17613p(entries, 10));
        Iterator<E> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(((GhostRecoveryArm) it.next()).variant);
        }
        VARIANTS = CollectionsKt.m14786q0(arrayList);
    }

    private GhostRecoveryArm(String str, int i, String str2) {
        this.variant = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static GhostRecoveryArm valueOf(String str) {
        return (GhostRecoveryArm) Enum.valueOf(GhostRecoveryArm.class, str);
    }

    public static GhostRecoveryArm[] values() {
        return (GhostRecoveryArm[]) $VALUES.clone();
    }

    public final boolean getAttaches() {
        return this == FRESH_ATTACH || this == FULL;
    }

    public final boolean getProbes() {
        return this != OFF;
    }

    public final boolean getSurfaces() {
        return this == FULL;
    }

    public final String getVariant() {
        return this.variant;
    }

    @Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/experiment/GhostRecoveryArm$Companion;", "", "<init>", "()V", "VARIANTS", "", "", "getVARIANTS", "()Ljava/util/Set;", "fromVariant", "Lcom/wispr/data/experiment/GhostRecoveryArm;", "raw", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GhostRecoveryArm fromVariant(String raw) {
            Object obj;
            Iterator<E> it = GhostRecoveryArm.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.m14858c(((GhostRecoveryArm) obj).getVariant(), raw)) {
                    break;
                }
            }
            GhostRecoveryArm ghostRecoveryArm = (GhostRecoveryArm) obj;
            return ghostRecoveryArm == null ? GhostRecoveryArm.OFF : ghostRecoveryArm;
        }

        public final Set<String> getVARIANTS() {
            return GhostRecoveryArm.VARIANTS;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/data/experiment/GhostRecoveryConfig.java =====
package com.wispr.data.experiment;

import com.wispr.p010ui.auth.viewmodel.AuthViewModel;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.db0;
import p000.sx2;
import p000.xp5;
import p000.y13;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b*\b\u0086\b\u0018\u0000 82\u00020\u0001:\u00018B\u0087\u0001\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u000e\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u0004J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\t\u0010.\u001a\u00020\u000bHÆ\u0003J\t\u0010/\u001a\u00020\u000fHÆ\u0003J\t\u00100\u001a\u00020\u000fHÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\t\u00102\u001a\u00020\u0006HÆ\u0003J\u0089\u0001\u00103\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0006HÆ\u0001J\u0014\u00104\u001a\u00020\u000f2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00106\u001a\u00020\u000bHÖ\u0081\u0004J\n\u00107\u001a\u00020\u0004HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0011\u0010\u0012\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018¨\u00069"}, m14736d2 = {"Lcom/wispr/data/experiment/GhostRecoveryConfig;", "", "manufacturers", "", "", "holdMs", "", "attachGraceMs", "retryDebounceMs", "slowRetryMin", "maxAttachPerHour", "", "maxAttachPerEpisode", "probeOnlyAfterTimeouts", "attachRequiresInteractive", "", "attachSkipPowerSave", "realertHours", "userToggleGraceMs", "<init>", "(Ljava/util/List;JJJJIIIZZJJ)V", "getManufacturers", "()Ljava/util/List;", "getHoldMs", "()J", "getAttachGraceMs", "getRetryDebounceMs", "getSlowRetryMin", "getMaxAttachPerHour", "()I", "getMaxAttachPerEpisode", "getProbeOnlyAfterTimeouts", "getAttachRequiresInteractive", "()Z", "getAttachSkipPowerSave", "getRealertHours", "getUserToggleGraceMs", "allowsManufacturer", "manufacturerGroup", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class GhostRecoveryConfig {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final GhostRecoveryConfig DEFAULT = new GhostRecoveryConfig(null, 0, 0, 0, 0, 0, 0, 0, false, false, 0, 0, 4095, null);
    public static final String WILDCARD = "*";
    private final long attachGraceMs;
    private final boolean attachRequiresInteractive;
    private final boolean attachSkipPowerSave;
    private final long holdMs;
    private final List<String> manufacturers;
    private final int maxAttachPerEpisode;
    private final int maxAttachPerHour;
    private final int probeOnlyAfterTimeouts;
    private final long realertHours;
    private final long retryDebounceMs;
    private final long slowRetryMin;
    private final long userToggleGraceMs;

    public /* synthetic */ GhostRecoveryConfig(List list, long j, long j2, long j3, long j4, int i, int i2, int i3, boolean z, boolean z2, long j5, long j6, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : list, (i4 & 2) != 0 ? AuthViewModel.COMPLETING_TIMEOUT_MS : j, (i4 & 4) != 0 ? 3000L : j2, (i4 & 8) != 0 ? 60000L : j3, (i4 & 16) != 0 ? 15L : j4, (i4 & 32) != 0 ? 6 : i, (i4 & 64) != 0 ? 12 : i2, (i4 & 128) != 0 ? 2 : i3, (i4 & y13.f42929j) != 0 ? true : z, (i4 & 512) == 0 ? z2 : true, (i4 & 1024) != 0 ? 24L : j5, (i4 & 2048) != 0 ? 180000L : j6);
    }

    public static /* synthetic */ GhostRecoveryConfig copy$default(GhostRecoveryConfig ghostRecoveryConfig, List list, long j, long j2, long j3, long j4, int i, int i2, int i3, boolean z, boolean z2, long j5, long j6, int i4, Object obj) {
        long j7;
        long j8;
        List list2;
        GhostRecoveryConfig ghostRecoveryConfig2;
        long j9;
        long j10;
        long j11;
        int i5;
        int i6;
        int i7;
        boolean z3;
        boolean z4;
        long j12;
        List list3 = (i4 & 1) != 0 ? ghostRecoveryConfig.manufacturers : list;
        long j13 = (i4 & 2) != 0 ? ghostRecoveryConfig.holdMs : j;
        long j14 = (i4 & 4) != 0 ? ghostRecoveryConfig.attachGraceMs : j2;
        long j15 = (i4 & 8) != 0 ? ghostRecoveryConfig.retryDebounceMs : j3;
        long j16 = (i4 & 16) != 0 ? ghostRecoveryConfig.slowRetryMin : j4;
        int i8 = (i4 & 32) != 0 ? ghostRecoveryConfig.maxAttachPerHour : i;
        int i9 = (i4 & 64) != 0 ? ghostRecoveryConfig.maxAttachPerEpisode : i2;
        int i10 = (i4 & 128) != 0 ? ghostRecoveryConfig.probeOnlyAfterTimeouts : i3;
        boolean z5 = (i4 & y13.f42929j) != 0 ? ghostRecoveryConfig.attachRequiresInteractive : z;
        boolean z6 = (i4 & 512) != 0 ? ghostRecoveryConfig.attachSkipPowerSave : z2;
        List list4 = list3;
        long j17 = j13;
        long j18 = (i4 & 1024) != 0 ? ghostRecoveryConfig.realertHours : j5;
        if ((i4 & 2048) != 0) {
            j8 = j18;
            j7 = ghostRecoveryConfig.userToggleGraceMs;
            j9 = j14;
            j10 = j15;
            j11 = j16;
            i5 = i8;
            i6 = i9;
            i7 = i10;
            z3 = z5;
            z4 = z6;
            j12 = j17;
            list2 = list4;
            ghostRecoveryConfig2 = ghostRecoveryConfig;
        } else {
            j7 = j6;
            j8 = j18;
            list2 = list4;
            ghostRecoveryConfig2 = ghostRecoveryConfig;
            j9 = j14;
            j10 = j15;
            j11 = j16;
            i5 = i8;
            i6 = i9;
            i7 = i10;
            z3 = z5;
            z4 = z6;
            j12 = j17;
        }
        return ghostRecoveryConfig2.copy(list2, j12, j9, j10, j11, i5, i6, i7, z3, z4, j8, j7);
    }

    public final boolean allowsManufacturer(String manufacturerGroup) {
        manufacturerGroup.getClass();
        List<String> list = this.manufacturers;
        if (list == null) {
            return true;
        }
        String lowerCase = manufacturerGroup.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (list.isEmpty()) {
            return false;
        }
        for (String str : list) {
            if (Intrinsics.m14858c(str, WILDCARD) || Intrinsics.m14858c(str, lowerCase)) {
                return true;
            }
        }
        return false;
    }

    public final List<String> component1() {
        return this.manufacturers;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getAttachSkipPowerSave() {
        return this.attachSkipPowerSave;
    }

    /* renamed from: component11, reason: from getter */
    public final long getRealertHours() {
        return this.realertHours;
    }

    /* renamed from: component12, reason: from getter */
    public final long getUserToggleGraceMs() {
        return this.userToggleGraceMs;
    }

    /* renamed from: component2, reason: from getter */
    public final long getHoldMs() {
        return this.holdMs;
    }

    /* renamed from: component3, reason: from getter */
    public final long getAttachGraceMs() {
        return this.attachGraceMs;
    }

    /* renamed from: component4, reason: from getter */
    public final long getRetryDebounceMs() {
        return this.retryDebounceMs;
    }

    /* renamed from: component5, reason: from getter */
    public final long getSlowRetryMin() {
        return this.slowRetryMin;
    }

    /* renamed from: component6, reason: from getter */
    public final int getMaxAttachPerHour() {
        return this.maxAttachPerHour;
    }

    /* renamed from: component7, reason: from getter */
    public final int getMaxAttachPerEpisode() {
        return this.maxAttachPerEpisode;
    }

    /* renamed from: component8, reason: from getter */
    public final int getProbeOnlyAfterTimeouts() {
        return this.probeOnlyAfterTimeouts;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getAttachRequiresInteractive() {
        return this.attachRequiresInteractive;
    }

    public final GhostRecoveryConfig copy(List<String> manufacturers, long holdMs, long attachGraceMs, long retryDebounceMs, long slowRetryMin, int maxAttachPerHour, int maxAttachPerEpisode, int probeOnlyAfterTimeouts, boolean attachRequiresInteractive, boolean attachSkipPowerSave, long realertHours, long userToggleGraceMs) {
        return new GhostRecoveryConfig(manufacturers, holdMs, attachGraceMs, retryDebounceMs, slowRetryMin, maxAttachPerHour, maxAttachPerEpisode, probeOnlyAfterTimeouts, attachRequiresInteractive, attachSkipPowerSave, realertHours, userToggleGraceMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GhostRecoveryConfig)) {
            return false;
        }
        GhostRecoveryConfig ghostRecoveryConfig = (GhostRecoveryConfig) other;
        return Intrinsics.m14858c(this.manufacturers, ghostRecoveryConfig.manufacturers) && this.holdMs == ghostRecoveryConfig.holdMs && this.attachGraceMs == ghostRecoveryConfig.attachGraceMs && this.retryDebounceMs == ghostRecoveryConfig.retryDebounceMs && this.slowRetryMin == ghostRecoveryConfig.slowRetryMin && this.maxAttachPerHour == ghostRecoveryConfig.maxAttachPerHour && this.maxAttachPerEpisode == ghostRecoveryConfig.maxAttachPerEpisode && this.probeOnlyAfterTimeouts == ghostRecoveryConfig.probeOnlyAfterTimeouts && this.attachRequiresInteractive == ghostRecoveryConfig.attachRequiresInteractive && this.attachSkipPowerSave == ghostRecoveryConfig.attachSkipPowerSave && this.realertHours == ghostRecoveryConfig.realertHours && this.userToggleGraceMs == ghostRecoveryConfig.userToggleGraceMs;
    }

    public final long getAttachGraceMs() {
        return this.attachGraceMs;
    }

    public final boolean getAttachRequiresInteractive() {
        return this.attachRequiresInteractive;
    }

    public final boolean getAttachSkipPowerSave() {
        return this.attachSkipPowerSave;
    }

    public final long getHoldMs() {
        return this.holdMs;
    }

    public final List<String> getManufacturers() {
        return this.manufacturers;
    }

    public final int getMaxAttachPerEpisode() {
        return this.maxAttachPerEpisode;
    }

    public final int getMaxAttachPerHour() {
        return this.maxAttachPerHour;
    }

    public final int getProbeOnlyAfterTimeouts() {
        return this.probeOnlyAfterTimeouts;
    }

    public final long getRealertHours() {
        return this.realertHours;
    }

    public final long getRetryDebounceMs() {
        return this.retryDebounceMs;
    }

    public final long getSlowRetryMin() {
        return this.slowRetryMin;
    }

    public final long getUserToggleGraceMs() {
        return this.userToggleGraceMs;
    }

    public int hashCode() {
        List<String> list = this.manufacturers;
        return Long.hashCode(this.userToggleGraceMs) + sx2.m19170b(xp5.m20973e(xp5.m20973e(sx2.m19169a(this.probeOnlyAfterTimeouts, sx2.m19169a(this.maxAttachPerEpisode, sx2.m19169a(this.maxAttachPerHour, sx2.m19170b(sx2.m19170b(sx2.m19170b(sx2.m19170b((list == null ? 0 : list.hashCode()) * 31, 31, this.holdMs), 31, this.attachGraceMs), 31, this.retryDebounceMs), 31, this.slowRetryMin), 31), 31), 31), 31, this.attachRequiresInteractive), 31, this.attachSkipPowerSave), 31, this.realertHours);
    }

    public String toString() {
        List<String> list = this.manufacturers;
        long j = this.holdMs;
        long j2 = this.attachGraceMs;
        long j3 = this.retryDebounceMs;
        long j4 = this.slowRetryMin;
        int i = this.maxAttachPerHour;
        int i2 = this.maxAttachPerEpisode;
        int i3 = this.probeOnlyAfterTimeouts;
        boolean z = this.attachRequiresInteractive;
        boolean z2 = this.attachSkipPowerSave;
        long j5 = this.realertHours;
        long j6 = this.userToggleGraceMs;
        StringBuilder sb = new StringBuilder("GhostRecoveryConfig(manufacturers=");
        sb.append(list);
        sb.append(", holdMs=");
        sb.append(j);
        AbstractC2387g.m11477C(sb, ", attachGraceMs=", j2, ", retryDebounceMs=");
        sb.append(j3);
        AbstractC2387g.m11477C(sb, ", slowRetryMin=", j4, ", maxAttachPerHour=");
        db0.m9176z(sb, i, ", maxAttachPerEpisode=", i2, ", probeOnlyAfterTimeouts=");
        sb.append(i3);
        sb.append(", attachRequiresInteractive=");
        sb.append(z);
        sb.append(", attachSkipPowerSave=");
        sb.append(z2);
        sb.append(", realertHours=");
        sb.append(j5);
        sb.append(", userToggleGraceMs=");
        sb.append(j6);
        sb.append(")");
        return sb.toString();
    }

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14736d2 = {"Lcom/wispr/data/experiment/GhostRecoveryConfig$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/wispr/data/experiment/GhostRecoveryConfig;", "getDEFAULT", "()Lcom/wispr/data/experiment/GhostRecoveryConfig;", "WILDCARD", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GhostRecoveryConfig getDEFAULT() {
            return GhostRecoveryConfig.DEFAULT;
        }

        private Companion() {
        }
    }

    public GhostRecoveryConfig(List<String> list, long j, long j2, long j3, long j4, int i, int i2, int i3, boolean z, boolean z2, long j5, long j6) {
        this.manufacturers = list;
        this.holdMs = j;
        this.attachGraceMs = j2;
        this.retryDebounceMs = j3;
        this.slowRetryMin = j4;
        this.maxAttachPerHour = i;
        this.maxAttachPerEpisode = i2;
        this.probeOnlyAfterTimeouts = i3;
        this.attachRequiresInteractive = z;
        this.attachSkipPowerSave = z2;
        this.realertHours = j5;
        this.userToggleGraceMs = j6;
    }

    public GhostRecoveryConfig() {
        this(null, 0L, 0L, 0L, 0L, 0, 0, 0, false, false, 0L, 0L, 4095, null);
    }
}

// ===== FILE: com/wispr/data/experiment/GhostRecoveryConfigKt.java =====
package com.wispr.data.experiment;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import com.wispr.flowapp.activity.PipAccessibilityDelayGate;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;
import p000.ny4;

@Metadata(m14735d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u001a\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u001a\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u001a*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000b2\u0006\u0010\f\u001a\u00020\nH\u0002\u001a:\u0010\r\u001a\u00020\u000e*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000b2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002\u001a:\u0010\u0012\u001a\u00020\u0013*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000b2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u0013H\u0002\u001a*\u0010\u0014\u001a\u00020\u0015*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000b2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0015H\u0002¨\u0006\u0016"}, m14736d2 = {"parseGhostRecoveryConfig", "Lcom/wispr/data/experiment/GhostRecoveryConfig;", PipAccessibilityDelayGate.DELAY_SOURCE_PAYLOAD, "", "parseRecoveryJobConfig", "Lcom/wispr/data/experiment/RecoveryJobConfig;", "parseGhostUpdateConfig", "Lcom/wispr/data/experiment/GhostUpdateConfig;", "manufacturerList", "", "", "", SubscriberAttributeKt.JSON_NAME_KEY, "longIn", "", WeeklyWordLimitsSnapshot.SOURCE_FALLBACK, "min", "max", "intIn", "", "bool", "", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class GhostRecoveryConfigKt {
    private static final boolean bool(Map<String, ? extends Object> map, String str, boolean z) {
        Boolean m15187f0;
        Object obj = map.get(str);
        Objects.checkIndex(0, 3);
        return obj == null ? z : obj instanceof Boolean ? ((Boolean) obj).booleanValue() : (!(obj instanceof String) || (m15187f0 = StringsKt.m15187f0((String) obj)) == null) ? z : m15187f0.booleanValue();
    }

    private static final int intIn(Map<String, ? extends Object> map, String str, int i, int i2, int i3) {
        return (int) longIn(map, str, i, i2, i3);
    }

    private static final long longIn(Map<String, ? extends Object> map, String str, long j, long j2, long j3) {
        Object obj = map.get(str);
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            double doubleValue = number.doubleValue();
            if (Math.abs(doubleValue) <= Double.MAX_VALUE) {
                return ny4.m17296h((long) doubleValue, j2, j3);
            }
        }
        return j;
    }

    private static final List<String> manufacturerList(Map<String, ? extends Object> map, String str) {
        String str2;
        String obj;
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj2 = map.get(str);
        List list = obj2 instanceof List ? (List) obj2 : null;
        if (list == null) {
            return EmptyList.f27311d;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list) {
            String str3 = obj3 instanceof String ? (String) obj3 : null;
            if (str3 == null || (obj = StringsKt.m15189h0(str3).toString()) == null) {
                str2 = null;
            } else {
                str2 = obj.toLowerCase(Locale.ROOT);
                str2.getClass();
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj4 : arrayList) {
            if (((String) obj4).length() > 0) {
                arrayList2.add(obj4);
            }
        }
        if (arrayList2.contains(GhostRecoveryConfig.WILDCARD)) {
            return null;
        }
        return arrayList2;
    }

    public static final GhostRecoveryConfig parseGhostRecoveryConfig(Object obj) {
        Map<String, Object> asMap = FlagPayloadCodec.INSTANCE.asMap(obj);
        if (asMap == null) {
            return GhostRecoveryConfig.INSTANCE.getDEFAULT();
        }
        GhostRecoveryConfig ghostRecoveryConfig = GhostRecoveryConfig.INSTANCE.getDEFAULT();
        return new GhostRecoveryConfig(manufacturerList(asMap, "manufacturers"), longIn(asMap, "hold_ms", ghostRecoveryConfig.getHoldMs(), 5000L, 60000L), longIn(asMap, "attach_grace_ms", ghostRecoveryConfig.getAttachGraceMs(), 1000L, 10000L), longIn(asMap, "retry_debounce_ms", ghostRecoveryConfig.getRetryDebounceMs(), 15000L, 600000L), longIn(asMap, "slow_retry_min", ghostRecoveryConfig.getSlowRetryMin(), 5L, 60L), intIn(asMap, "max_attach_per_hour", ghostRecoveryConfig.getMaxAttachPerHour(), 1, 12), intIn(asMap, "max_attach_per_episode", ghostRecoveryConfig.getMaxAttachPerEpisode(), 1, 24), intIn(asMap, "probe_only_after_timeouts", ghostRecoveryConfig.getProbeOnlyAfterTimeouts(), 1, 5), bool(asMap, "attach_requires_interactive", ghostRecoveryConfig.getAttachRequiresInteractive()), bool(asMap, "attach_skip_power_save", ghostRecoveryConfig.getAttachSkipPowerSave()), longIn(asMap, "realert_hours", ghostRecoveryConfig.getRealertHours(), 24L, 168L), longIn(asMap, "user_toggle_grace_ms", ghostRecoveryConfig.getUserToggleGraceMs(), 60000L, 1800000L));
    }

    public static final GhostUpdateConfig parseGhostUpdateConfig(Object obj) {
        Map<String, Object> asMap = FlagPayloadCodec.INSTANCE.asMap(obj);
        return asMap == null ? GhostUpdateConfig.INSTANCE.getDEFAULT() : new GhostUpdateConfig(longIn(asMap, "check_ttl_hours", GhostUpdateConfig.INSTANCE.getDEFAULT().getCheckTtlHours(), 1L, 48L));
    }

    public static final RecoveryJobConfig parseRecoveryJobConfig(Object obj) {
        Map<String, Object> asMap = FlagPayloadCodec.INSTANCE.asMap(obj);
        if (asMap == null) {
            return RecoveryJobConfig.INSTANCE.getDEFAULT();
        }
        RecoveryJobConfig recoveryJobConfig = RecoveryJobConfig.INSTANCE.getDEFAULT();
        long longIn = longIn(asMap, "period_min", recoveryJobConfig.getPeriodMin(), 15L, 60L);
        return new RecoveryJobConfig(longIn, longIn(asMap, "max_period_min", recoveryJobConfig.getMaxPeriodMin(), longIn, 240L), intIn(asMap, "noop_runs_before_backoff", recoveryJobConfig.getNoopRunsBeforeBackoff(), 1, 10), bool(asMap, "require_battery_exempt", recoveryJobConfig.getRequireBatteryExempt()), bool(asMap, "skip_power_save", recoveryJobConfig.getSkipPowerSave()), bool(asMap, "run_when_screen_off", recoveryJobConfig.getRunWhenScreenOff()), intIn(asMap, "max_runs_per_day", recoveryJobConfig.getMaxRunsPerDay(), 1, 96), longIn(asMap, "cancel_after_healthy_min", recoveryJobConfig.getCancelAfterHealthyMin(), 5L, 1440L), longIn(asMap, "max_episode_hours", recoveryJobConfig.getMaxEpisodeHours(), 1L, 168L));
    }
}

// ===== FILE: com/wispr/data/experiment/GhostUpdateArm.java =====
package com.wispr.data.experiment;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.ok0;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000ej\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/data/experiment/GhostUpdateArm;", "", "variant", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getVariant", "()Ljava/lang/String;", "OFF", "CARD_ONLY", "CARD_AND_NOTIFICATION", "showsCard", "", "getShowsCard", "()Z", "showsNotificationAction", "getShowsNotificationAction", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class GhostUpdateArm {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ GhostUpdateArm[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final Set<String> VARIANTS;
    private final String variant;
    public static final GhostUpdateArm OFF = new GhostUpdateArm("OFF", 0, "off");
    public static final GhostUpdateArm CARD_ONLY = new GhostUpdateArm("CARD_ONLY", 1, "card_only");
    public static final GhostUpdateArm CARD_AND_NOTIFICATION = new GhostUpdateArm("CARD_AND_NOTIFICATION", 2, "card_and_notification");

    private static final /* synthetic */ GhostUpdateArm[] $values() {
        return new GhostUpdateArm[]{OFF, CARD_ONLY, CARD_AND_NOTIFICATION};
    }

    static {
        GhostUpdateArm[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
        INSTANCE = new Companion(null);
        qm1 entries = getEntries();
        ArrayList arrayList = new ArrayList(ok0.m17613p(entries, 10));
        Iterator<E> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(((GhostUpdateArm) it.next()).variant);
        }
        VARIANTS = CollectionsKt.m14786q0(arrayList);
    }

    private GhostUpdateArm(String str, int i, String str2) {
        this.variant = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static GhostUpdateArm valueOf(String str) {
        return (GhostUpdateArm) Enum.valueOf(GhostUpdateArm.class, str);
    }

    public static GhostUpdateArm[] values() {
        return (GhostUpdateArm[]) $VALUES.clone();
    }

    public final boolean getShowsCard() {
        return this != OFF;
    }

    public final boolean getShowsNotificationAction() {
        return this == CARD_AND_NOTIFICATION;
    }

    public final String getVariant() {
        return this.variant;
    }

    @Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/experiment/GhostUpdateArm$Companion;", "", "<init>", "()V", "VARIANTS", "", "", "getVARIANTS", "()Ljava/util/Set;", "fromVariant", "Lcom/wispr/data/experiment/GhostUpdateArm;", "raw", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GhostUpdateArm fromVariant(String raw) {
            Object obj;
            Iterator<E> it = GhostUpdateArm.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.m14858c(((GhostUpdateArm) obj).getVariant(), raw)) {
                    break;
                }
            }
            GhostUpdateArm ghostUpdateArm = (GhostUpdateArm) obj;
            return ghostUpdateArm == null ? GhostUpdateArm.OFF : ghostUpdateArm;
        }

        public final Set<String> getVARIANTS() {
            return GhostUpdateArm.VARIANTS;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/data/experiment/GhostUpdateConfig.java =====
package com.wispr.data.experiment;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/data/experiment/GhostUpdateConfig;", "", "checkTtlHours", "", "<init>", "(J)V", "getCheckTtlHours", "()J", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class GhostUpdateConfig {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final GhostUpdateConfig DEFAULT;
    private final long checkTtlHours;

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        DEFAULT = new GhostUpdateConfig(0L, 1, defaultConstructorMarker);
    }

    public /* synthetic */ GhostUpdateConfig(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 6L : j);
    }

    public static /* synthetic */ GhostUpdateConfig copy$default(GhostUpdateConfig ghostUpdateConfig, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = ghostUpdateConfig.checkTtlHours;
        }
        return ghostUpdateConfig.copy(j);
    }

    /* renamed from: component1, reason: from getter */
    public final long getCheckTtlHours() {
        return this.checkTtlHours;
    }

    public final GhostUpdateConfig copy(long checkTtlHours) {
        return new GhostUpdateConfig(checkTtlHours);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GhostUpdateConfig) && this.checkTtlHours == ((GhostUpdateConfig) other).checkTtlHours;
    }

    public final long getCheckTtlHours() {
        return this.checkTtlHours;
    }

    public int hashCode() {
        return Long.hashCode(this.checkTtlHours);
    }

    public String toString() {
        return sx2.m19179k(this.checkTtlHours, "GhostUpdateConfig(checkTtlHours=", ")");
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/data/experiment/GhostUpdateConfig$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/wispr/data/experiment/GhostUpdateConfig;", "getDEFAULT", "()Lcom/wispr/data/experiment/GhostUpdateConfig;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GhostUpdateConfig getDEFAULT() {
            return GhostUpdateConfig.DEFAULT;
        }

        private Companion() {
        }
    }

    public GhostUpdateConfig(long j) {
        this.checkTtlHours = j;
    }

    public GhostUpdateConfig() {
        this(0L, 1, null);
    }
}

// ===== FILE: com/wispr/data/experiment/LaunchConfigParserKt.java =====
package com.wispr.data.experiment;

import java.util.Map;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¨\u0006\u0005"}, m14736d2 = {"toLaunchRemoteConfig", "Lcom/wispr/data/experiment/LaunchRemoteConfig;", "", "", "", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LaunchConfigParserKt {
    public static final LaunchRemoteConfig toLaunchRemoteConfig(Map<String, ? extends Object> map) {
        map.getClass();
        Object obj = map.get("config_version");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "0.8.0";
        }
        Object obj2 = map.get("force_update_version");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        return new LaunchRemoteConfig(str, str2 != null ? str2 : "0.8.0");
    }
}

// ===== FILE: com/wispr/data/experiment/LaunchRemoteConfig.java =====
package com.wispr.data.experiment;

import com.revenuecat.purchases.p006ui.revenuecatui.activity.PaywallActivityArgsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;
import p000.hv2;
import p000.yu2;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R%\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR%\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bÊ\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0007\u0010\u0002¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/data/experiment/LaunchRemoteConfig;", "", "configVersion", "", "forceUpdateVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getConfigVersion", "()Ljava/lang/String;", "Lcom/squareup/moshi/Json;", "name", "config_version", "getForceUpdateVersion", "force_update_version", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared", "Lcom/squareup/moshi/JsonClass;", "generateAdapter"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
@hv2(generateAdapter = PaywallActivityArgsKt.DEFAULT_DISPLAY_DISMISS_BUTTON)
/* loaded from: classes2.dex */
public final /* data */ class LaunchRemoteConfig {

    @yu2(name = "config_version")
    private final String configVersion;

    @yu2(name = "force_update_version")
    private final String forceUpdateVersion;

    public LaunchRemoteConfig(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.configVersion = str;
        this.forceUpdateVersion = str2;
    }

    public static /* synthetic */ LaunchRemoteConfig copy$default(LaunchRemoteConfig launchRemoteConfig, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = launchRemoteConfig.configVersion;
        }
        if ((i & 2) != 0) {
            str2 = launchRemoteConfig.forceUpdateVersion;
        }
        return launchRemoteConfig.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getConfigVersion() {
        return this.configVersion;
    }

    /* renamed from: component2, reason: from getter */
    public final String getForceUpdateVersion() {
        return this.forceUpdateVersion;
    }

    public final LaunchRemoteConfig copy(String configVersion, String forceUpdateVersion) {
        configVersion.getClass();
        forceUpdateVersion.getClass();
        return new LaunchRemoteConfig(configVersion, forceUpdateVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LaunchRemoteConfig)) {
            return false;
        }
        LaunchRemoteConfig launchRemoteConfig = (LaunchRemoteConfig) other;
        return Intrinsics.m14858c(this.configVersion, launchRemoteConfig.configVersion) && Intrinsics.m14858c(this.forceUpdateVersion, launchRemoteConfig.forceUpdateVersion);
    }

    public final String getConfigVersion() {
        return this.configVersion;
    }

    public final String getForceUpdateVersion() {
        return this.forceUpdateVersion;
    }

    public int hashCode() {
        return this.forceUpdateVersion.hashCode() + (this.configVersion.hashCode() * 31);
    }

    public String toString() {
        return db0.m9161k("LaunchRemoteConfig(configVersion=", this.configVersion, ", forceUpdateVersion=", this.forceUpdateVersion, ")");
    }
}

// ===== FILE: com/wispr/data/experiment/PerOemPipDelayConfig.java =====
package com.wispr.data.experiment;

import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.C3916yp;
import p000.C3958zu;
import p000.ny4;
import p000.sx2;

@Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001%B=\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0004H\u0002J\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003JD\u0010\u001e\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0014\u0010 \u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006&"}, m14736d2 = {"Lcom/wispr/data/experiment/PerOemPipDelayConfig;", "", "videoOverridesMs", "", "", "", "videoDefaultMs", "recoveryDefaultMs", "hardCapMs", "<init>", "(Ljava/util/Map;Ljava/lang/Long;JJ)V", "getVideoOverridesMs", "()Ljava/util/Map;", "getVideoDefaultMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRecoveryDefaultMs", "()J", "getHardCapMs", "resolve", "Lcom/wispr/data/experiment/ResolvedPipDelays;", "manufacturerKey", "isVideo", "", "resolveVideo", "oem", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/Map;Ljava/lang/Long;JJ)Lcom/wispr/data/experiment/PerOemPipDelayConfig;", "equals", "other", "hashCode", "", "toString", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class PerOemPipDelayConfig {
    public static final long DEFAULT_HARD_CAP_MS = 3500;
    public static final long DEFAULT_RECOVERY_MS = 700;
    public static final long HARD_CAP_MARGIN_MS = 500;
    public static final long MAX_FALLBACK_MS = 3000;
    public static final long MAX_HARD_CAP_MS = 5000;
    public static final long MIN_FALLBACK_MS = 300;
    public static final long SHORT_VIDEO_MS = 700;
    public static final long SLOW_VIDEO_BASELINE_MS = 2000;
    private final long hardCapMs;
    private final long recoveryDefaultMs;
    private final Long videoDefaultMs;
    private final Map<String, Long> videoOverridesMs;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final PerOemPipDelayConfig DEFAULT = new PerOemPipDelayConfig(null, null, 0, 0, 15, null);
    private static final Set<String> SHORT_VIDEO_OEMS = C3916yp.m21332P(new String[]{C3958zu.f44745b, "oneplus"});
    private static final Map<String, Long> HARDCODED_VIDEO_MS = C3248c.m14838f(new Pair("samsung", 2500L), new Pair("xiaomi", 2500L), new Pair("oppo", 2000L), new Pair("realme", 2000L), new Pair("vivo", 2000L), new Pair("motorola", 2000L), new Pair("huawei", 2000L), new Pair("transsion", 2000L));

    public /* synthetic */ PerOemPipDelayConfig(Map map, Long l, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C3248c.m14835c() : map, (i & 2) != 0 ? null : l, (i & 4) != 0 ? 700L : j, (i & 8) != 0 ? 3500L : j2);
    }

    public static /* synthetic */ PerOemPipDelayConfig copy$default(PerOemPipDelayConfig perOemPipDelayConfig, Map map, Long l, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            map = perOemPipDelayConfig.videoOverridesMs;
        }
        if ((i & 2) != 0) {
            l = perOemPipDelayConfig.videoDefaultMs;
        }
        if ((i & 4) != 0) {
            j = perOemPipDelayConfig.recoveryDefaultMs;
        }
        if ((i & 8) != 0) {
            j2 = perOemPipDelayConfig.hardCapMs;
        }
        long j3 = j2;
        return perOemPipDelayConfig.copy(map, l, j, j3);
    }

    private final long resolveVideo(String oem) {
        Long l = this.videoOverridesMs.get(oem);
        if (l != null) {
            return ny4.m17296h(l.longValue(), 300L, 3000L);
        }
        if (SHORT_VIDEO_OEMS.contains(oem)) {
            return 700L;
        }
        Long l2 = this.videoDefaultMs;
        return ny4.m17296h((l2 == null && (l2 = HARDCODED_VIDEO_MS.get(oem)) == null) ? 2000L : l2.longValue(), 300L, 3000L);
    }

    public final Map<String, Long> component1() {
        return this.videoOverridesMs;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getVideoDefaultMs() {
        return this.videoDefaultMs;
    }

    /* renamed from: component3, reason: from getter */
    public final long getRecoveryDefaultMs() {
        return this.recoveryDefaultMs;
    }

    /* renamed from: component4, reason: from getter */
    public final long getHardCapMs() {
        return this.hardCapMs;
    }

    public final PerOemPipDelayConfig copy(Map<String, Long> videoOverridesMs, Long videoDefaultMs, long recoveryDefaultMs, long hardCapMs) {
        videoOverridesMs.getClass();
        return new PerOemPipDelayConfig(videoOverridesMs, videoDefaultMs, recoveryDefaultMs, hardCapMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerOemPipDelayConfig)) {
            return false;
        }
        PerOemPipDelayConfig perOemPipDelayConfig = (PerOemPipDelayConfig) other;
        return Intrinsics.m14858c(this.videoOverridesMs, perOemPipDelayConfig.videoOverridesMs) && Intrinsics.m14858c(this.videoDefaultMs, perOemPipDelayConfig.videoDefaultMs) && this.recoveryDefaultMs == perOemPipDelayConfig.recoveryDefaultMs && this.hardCapMs == perOemPipDelayConfig.hardCapMs;
    }

    public final long getHardCapMs() {
        return this.hardCapMs;
    }

    public final long getRecoveryDefaultMs() {
        return this.recoveryDefaultMs;
    }

    public final Long getVideoDefaultMs() {
        return this.videoDefaultMs;
    }

    public final Map<String, Long> getVideoOverridesMs() {
        return this.videoOverridesMs;
    }

    public int hashCode() {
        int hashCode = this.videoOverridesMs.hashCode() * 31;
        Long l = this.videoDefaultMs;
        return Long.hashCode(this.hardCapMs) + sx2.m19170b((hashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.recoveryDefaultMs);
    }

    public final ResolvedPipDelays resolve(String manufacturerKey, boolean isVideo) {
        long m17296h;
        manufacturerKey.getClass();
        if (isVideo) {
            String lowerCase = manufacturerKey.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            m17296h = resolveVideo(lowerCase);
        } else {
            m17296h = ny4.m17296h(this.recoveryDefaultMs, 300L, 3000L);
        }
        long j = m17296h + 500;
        return new ResolvedPipDelays(m17296h, ny4.m17296h(this.hardCapMs, j, Math.max(j, 5000L)));
    }

    public String toString() {
        return "PerOemPipDelayConfig(videoOverridesMs=" + this.videoOverridesMs + ", videoDefaultMs=" + this.videoDefaultMs + ", recoveryDefaultMs=" + this.recoveryDefaultMs + ", hardCapMs=" + this.hardCapMs + ")";
    }

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/data/experiment/PerOemPipDelayConfig$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/wispr/data/experiment/PerOemPipDelayConfig;", "getDEFAULT", "()Lcom/wispr/data/experiment/PerOemPipDelayConfig;", "MIN_FALLBACK_MS", "", "MAX_FALLBACK_MS", "HARD_CAP_MARGIN_MS", "MAX_HARD_CAP_MS", "DEFAULT_RECOVERY_MS", "DEFAULT_HARD_CAP_MS", "SHORT_VIDEO_MS", "SHORT_VIDEO_OEMS", "", "", "getSHORT_VIDEO_OEMS", "()Ljava/util/Set;", "SLOW_VIDEO_BASELINE_MS", "HARDCODED_VIDEO_MS", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PerOemPipDelayConfig getDEFAULT() {
            return PerOemPipDelayConfig.DEFAULT;
        }

        public final Set<String> getSHORT_VIDEO_OEMS() {
            return PerOemPipDelayConfig.SHORT_VIDEO_OEMS;
        }

        private Companion() {
        }
    }

    public PerOemPipDelayConfig(Map<String, Long> map, Long l, long j, long j2) {
        map.getClass();
        this.videoOverridesMs = map;
        this.videoDefaultMs = l;
        this.recoveryDefaultMs = j;
        this.hardCapMs = j2;
    }

    public PerOemPipDelayConfig() {
        this(null, null, 0L, 0L, 15, null);
    }
}

// ===== FILE: com/wispr/data/experiment/PerOemPipDelayConfigKt.java =====
package com.wispr.data.experiment;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import com.wispr.flowapp.activity.PipAccessibilityDelayGate;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import kotlin.text.StringsKt;
import p000.ny4;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\b\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u001a.\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005*\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00052\u0006\u0010\b\u001a\u00020\u0006H\u0002\u001a:\u0010\t\u001a\u00020\u0007*\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00052\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0002\u001a9\u0010\r\u001a\u0004\u0018\u00010\u0007*\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00052\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"parsePerOemPipDelayConfig", "Lcom/wispr/data/experiment/PerOemPipDelayConfig;", PipAccessibilityDelayGate.DELAY_SOURCE_PAYLOAD, "", "msMap", "", "", "", SubscriberAttributeKt.JSON_NAME_KEY, "longIn", WeeklyWordLimitsSnapshot.SOURCE_FALLBACK, "min", "max", "longInOrNull", "(Ljava/util/Map;Ljava/lang/String;JJ)Ljava/lang/Long;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class PerOemPipDelayConfigKt {
    private static final long longIn(Map<String, ? extends Object> map, String str, long j, long j2, long j3) {
        Object obj = map.get(str);
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            double doubleValue = number.doubleValue();
            if (Math.abs(doubleValue) <= Double.MAX_VALUE) {
                return ny4.m17296h((long) doubleValue, j2, j3);
            }
        }
        return j;
    }

    private static final Long longInOrNull(Map<String, ? extends Object> map, String str, long j, long j2) {
        Object obj = map.get(str);
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            double doubleValue = number.doubleValue();
            if (Math.abs(doubleValue) <= Double.MAX_VALUE) {
                return Long.valueOf(ny4.m17296h((long) doubleValue, j, j2));
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0023 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final Map<String, Long> msMap(Map<String, ? extends Object> map, String str) {
        Pair pair;
        String obj;
        Object obj2 = map.get(str);
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        if (map2 == null) {
            return C3248c.m14835c();
        }
        Set<Map.Entry> entrySet = map2.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : entrySet) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            String str2 = key instanceof String ? (String) key : null;
            if (str2 != null && (obj = StringsKt.m15189h0(str2).toString()) != null) {
                String lowerCase = obj.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (lowerCase.length() <= 0) {
                    lowerCase = null;
                }
                if (lowerCase != null) {
                    Number number = value instanceof Number ? (Number) value : null;
                    if (number != null) {
                        double doubleValue = number.doubleValue();
                        Double valueOf = Double.valueOf(doubleValue);
                        if (Math.abs(doubleValue) > Double.MAX_VALUE) {
                            valueOf = null;
                        }
                        if (valueOf != null) {
                            pair = new Pair(lowerCase, Long.valueOf(ny4.m17296h((long) valueOf.doubleValue(), 300L, 3000L)));
                            if (pair == null) {
                                arrayList.add(pair);
                            }
                        }
                    }
                }
            }
            pair = null;
            if (pair == null) {
            }
        }
        return C3248c.m14847o(arrayList);
    }

    public static final PerOemPipDelayConfig parsePerOemPipDelayConfig(Object obj) {
        Map<String, Object> asMap = FlagPayloadCodec.INSTANCE.asMap(obj);
        if (asMap == null) {
            return PerOemPipDelayConfig.INSTANCE.getDEFAULT();
        }
        PerOemPipDelayConfig perOemPipDelayConfig = PerOemPipDelayConfig.INSTANCE.getDEFAULT();
        return new PerOemPipDelayConfig(msMap(asMap, "video_overrides"), longInOrNull(asMap, "video_default_ms", 300L, 3000L), longIn(asMap, "recovery_default_ms", perOemPipDelayConfig.getRecoveryDefaultMs(), 300L, 3000L), longIn(asMap, "hard_cap_ms", perOemPipDelayConfig.getHardCapMs(), 300L, 5000L));
    }
}

// ===== FILE: com/wispr/data/experiment/RecoveryJobArm.java =====
package com.wispr.data.experiment;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.ok0;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000ej\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/data/experiment/RecoveryJobArm;", "", "variant", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getVariant", "()Ljava/lang/String;", "OFF", "OBSERVE", "RECOVER", "schedules", "", "getSchedules", "()Z", "starts", "getStarts", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class RecoveryJobArm {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ RecoveryJobArm[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final Set<String> VARIANTS;
    private final String variant;
    public static final RecoveryJobArm OFF = new RecoveryJobArm("OFF", 0, "off");
    public static final RecoveryJobArm OBSERVE = new RecoveryJobArm("OBSERVE", 1, "observe");
    public static final RecoveryJobArm RECOVER = new RecoveryJobArm("RECOVER", 2, "recover");

    private static final /* synthetic */ RecoveryJobArm[] $values() {
        return new RecoveryJobArm[]{OFF, OBSERVE, RECOVER};
    }

    static {
        RecoveryJobArm[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
        INSTANCE = new Companion(null);
        qm1 entries = getEntries();
        ArrayList arrayList = new ArrayList(ok0.m17613p(entries, 10));
        Iterator<E> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(((RecoveryJobArm) it.next()).variant);
        }
        VARIANTS = CollectionsKt.m14786q0(arrayList);
    }

    private RecoveryJobArm(String str, int i, String str2) {
        this.variant = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static RecoveryJobArm valueOf(String str) {
        return (RecoveryJobArm) Enum.valueOf(RecoveryJobArm.class, str);
    }

    public static RecoveryJobArm[] values() {
        return (RecoveryJobArm[]) $VALUES.clone();
    }

    public final boolean getSchedules() {
        return this != OFF;
    }

    public final boolean getStarts() {
        return this == RECOVER;
    }

    public final String getVariant() {
        return this.variant;
    }

    @Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/experiment/RecoveryJobArm$Companion;", "", "<init>", "()V", "VARIANTS", "", "", "getVARIANTS", "()Ljava/util/Set;", "fromVariant", "Lcom/wispr/data/experiment/RecoveryJobArm;", "raw", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RecoveryJobArm fromVariant(String raw) {
            Object obj;
            Iterator<E> it = RecoveryJobArm.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.m14858c(((RecoveryJobArm) obj).getVariant(), raw)) {
                    break;
                }
            }
            RecoveryJobArm recoveryJobArm = (RecoveryJobArm) obj;
            return recoveryJobArm == null ? RecoveryJobArm.OFF : recoveryJobArm;
        }

        public final Set<String> getVARIANTS() {
            return RecoveryJobArm.VARIANTS;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/data/experiment/RecoveryJobConfig.java =====
package com.wispr.data.experiment;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC2387g;
import p000.sx2;
import p000.xp5;
import p000.y13;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 +2\u00020\u0001:\u0001+Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003Jc\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0014\u0010&\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010)\u001a\u00020*HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006,"}, m14736d2 = {"Lcom/wispr/data/experiment/RecoveryJobConfig;", "", "periodMin", "", "maxPeriodMin", "noopRunsBeforeBackoff", "", "requireBatteryExempt", "", "skipPowerSave", "runWhenScreenOff", "maxRunsPerDay", "cancelAfterHealthyMin", "maxEpisodeHours", "<init>", "(JJIZZZIJJ)V", "getPeriodMin", "()J", "getMaxPeriodMin", "getNoopRunsBeforeBackoff", "()I", "getRequireBatteryExempt", "()Z", "getSkipPowerSave", "getRunWhenScreenOff", "getMaxRunsPerDay", "getCancelAfterHealthyMin", "getMaxEpisodeHours", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class RecoveryJobConfig {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final RecoveryJobConfig DEFAULT = new RecoveryJobConfig(0, 0, 0, false, false, false, 0, 0, 0, 511, null);
    private final long cancelAfterHealthyMin;
    private final long maxEpisodeHours;
    private final long maxPeriodMin;
    private final int maxRunsPerDay;
    private final int noopRunsBeforeBackoff;
    private final long periodMin;
    private final boolean requireBatteryExempt;
    private final boolean runWhenScreenOff;
    private final boolean skipPowerSave;

    public /* synthetic */ RecoveryJobConfig(long j, long j2, int i, boolean z, boolean z2, boolean z3, int i2, long j3, long j4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 15L : j, (i3 & 2) != 0 ? 60L : j2, (i3 & 4) != 0 ? 3 : i, (i3 & 8) != 0 ? true : z, (i3 & 16) == 0 ? z2 : true, (i3 & 32) != 0 ? false : z3, (i3 & 64) != 0 ? 16 : i2, (i3 & 128) == 0 ? j3 : 60L, (i3 & y13.f42929j) != 0 ? 24L : j4);
    }

    /* renamed from: component1, reason: from getter */
    public final long getPeriodMin() {
        return this.periodMin;
    }

    /* renamed from: component2, reason: from getter */
    public final long getMaxPeriodMin() {
        return this.maxPeriodMin;
    }

    /* renamed from: component3, reason: from getter */
    public final int getNoopRunsBeforeBackoff() {
        return this.noopRunsBeforeBackoff;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getRequireBatteryExempt() {
        return this.requireBatteryExempt;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getSkipPowerSave() {
        return this.skipPowerSave;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getRunWhenScreenOff() {
        return this.runWhenScreenOff;
    }

    /* renamed from: component7, reason: from getter */
    public final int getMaxRunsPerDay() {
        return this.maxRunsPerDay;
    }

    /* renamed from: component8, reason: from getter */
    public final long getCancelAfterHealthyMin() {
        return this.cancelAfterHealthyMin;
    }

    /* renamed from: component9, reason: from getter */
    public final long getMaxEpisodeHours() {
        return this.maxEpisodeHours;
    }

    public final RecoveryJobConfig copy(long periodMin, long maxPeriodMin, int noopRunsBeforeBackoff, boolean requireBatteryExempt, boolean skipPowerSave, boolean runWhenScreenOff, int maxRunsPerDay, long cancelAfterHealthyMin, long maxEpisodeHours) {
        return new RecoveryJobConfig(periodMin, maxPeriodMin, noopRunsBeforeBackoff, requireBatteryExempt, skipPowerSave, runWhenScreenOff, maxRunsPerDay, cancelAfterHealthyMin, maxEpisodeHours);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecoveryJobConfig)) {
            return false;
        }
        RecoveryJobConfig recoveryJobConfig = (RecoveryJobConfig) other;
        return this.periodMin == recoveryJobConfig.periodMin && this.maxPeriodMin == recoveryJobConfig.maxPeriodMin && this.noopRunsBeforeBackoff == recoveryJobConfig.noopRunsBeforeBackoff && this.requireBatteryExempt == recoveryJobConfig.requireBatteryExempt && this.skipPowerSave == recoveryJobConfig.skipPowerSave && this.runWhenScreenOff == recoveryJobConfig.runWhenScreenOff && this.maxRunsPerDay == recoveryJobConfig.maxRunsPerDay && this.cancelAfterHealthyMin == recoveryJobConfig.cancelAfterHealthyMin && this.maxEpisodeHours == recoveryJobConfig.maxEpisodeHours;
    }

    public final long getCancelAfterHealthyMin() {
        return this.cancelAfterHealthyMin;
    }

    public final long getMaxEpisodeHours() {
        return this.maxEpisodeHours;
    }

    public final long getMaxPeriodMin() {
        return this.maxPeriodMin;
    }

    public final int getMaxRunsPerDay() {
        return this.maxRunsPerDay;
    }

    public final int getNoopRunsBeforeBackoff() {
        return this.noopRunsBeforeBackoff;
    }

    public final long getPeriodMin() {
        return this.periodMin;
    }

    public final boolean getRequireBatteryExempt() {
        return this.requireBatteryExempt;
    }

    public final boolean getRunWhenScreenOff() {
        return this.runWhenScreenOff;
    }

    public final boolean getSkipPowerSave() {
        return this.skipPowerSave;
    }

    public int hashCode() {
        return Long.hashCode(this.maxEpisodeHours) + sx2.m19170b(sx2.m19169a(this.maxRunsPerDay, xp5.m20973e(xp5.m20973e(xp5.m20973e(sx2.m19169a(this.noopRunsBeforeBackoff, sx2.m19170b(Long.hashCode(this.periodMin) * 31, 31, this.maxPeriodMin), 31), 31, this.requireBatteryExempt), 31, this.skipPowerSave), 31, this.runWhenScreenOff), 31), 31, this.cancelAfterHealthyMin);
    }

    public String toString() {
        long j = this.periodMin;
        long j2 = this.maxPeriodMin;
        int i = this.noopRunsBeforeBackoff;
        boolean z = this.requireBatteryExempt;
        boolean z2 = this.skipPowerSave;
        boolean z3 = this.runWhenScreenOff;
        int i2 = this.maxRunsPerDay;
        long j3 = this.cancelAfterHealthyMin;
        long j4 = this.maxEpisodeHours;
        StringBuilder m20984p = xp5.m20984p(j, "RecoveryJobConfig(periodMin=", ", maxPeriodMin=");
        m20984p.append(j2);
        m20984p.append(", noopRunsBeforeBackoff=");
        m20984p.append(i);
        m20984p.append(", requireBatteryExempt=");
        m20984p.append(z);
        m20984p.append(", skipPowerSave=");
        m20984p.append(z2);
        m20984p.append(", runWhenScreenOff=");
        m20984p.append(z3);
        m20984p.append(", maxRunsPerDay=");
        m20984p.append(i2);
        AbstractC2387g.m11477C(m20984p, ", cancelAfterHealthyMin=", j3, ", maxEpisodeHours=");
        return sx2.m19180l(j4, ")", m20984p);
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/data/experiment/RecoveryJobConfig$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/wispr/data/experiment/RecoveryJobConfig;", "getDEFAULT", "()Lcom/wispr/data/experiment/RecoveryJobConfig;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RecoveryJobConfig getDEFAULT() {
            return RecoveryJobConfig.DEFAULT;
        }

        private Companion() {
        }
    }

    public RecoveryJobConfig(long j, long j2, int i, boolean z, boolean z2, boolean z3, int i2, long j3, long j4) {
        this.periodMin = j;
        this.maxPeriodMin = j2;
        this.noopRunsBeforeBackoff = i;
        this.requireBatteryExempt = z;
        this.skipPowerSave = z2;
        this.runWhenScreenOff = z3;
        this.maxRunsPerDay = i2;
        this.cancelAfterHealthyMin = j3;
        this.maxEpisodeHours = j4;
    }

    public RecoveryJobConfig() {
        this(0L, 0L, 0, false, false, false, 0, 0L, 0L, 511, null);
    }
}

// ===== FILE: com/wispr/data/experiment/ResolvedPipDelays.java =====
package com.wispr.data.experiment;

import kotlin.Metadata;
import p000.sx2;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/data/experiment/ResolvedPipDelays;", "", "fallbackMs", "", "hardCapMs", "<init>", "(JJ)V", "getFallbackMs", "()J", "getHardCapMs", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ResolvedPipDelays {
    private final long fallbackMs;
    private final long hardCapMs;

    public ResolvedPipDelays(long j, long j2) {
        this.fallbackMs = j;
        this.hardCapMs = j2;
    }

    public static /* synthetic */ ResolvedPipDelays copy$default(ResolvedPipDelays resolvedPipDelays, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = resolvedPipDelays.fallbackMs;
        }
        if ((i & 2) != 0) {
            j2 = resolvedPipDelays.hardCapMs;
        }
        return resolvedPipDelays.copy(j, j2);
    }

    /* renamed from: component1, reason: from getter */
    public final long getFallbackMs() {
        return this.fallbackMs;
    }

    /* renamed from: component2, reason: from getter */
    public final long getHardCapMs() {
        return this.hardCapMs;
    }

    public final ResolvedPipDelays copy(long fallbackMs, long hardCapMs) {
        return new ResolvedPipDelays(fallbackMs, hardCapMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResolvedPipDelays)) {
            return false;
        }
        ResolvedPipDelays resolvedPipDelays = (ResolvedPipDelays) other;
        return this.fallbackMs == resolvedPipDelays.fallbackMs && this.hardCapMs == resolvedPipDelays.hardCapMs;
    }

    public final long getFallbackMs() {
        return this.fallbackMs;
    }

    public final long getHardCapMs() {
        return this.hardCapMs;
    }

    public int hashCode() {
        return Long.hashCode(this.hardCapMs) + (Long.hashCode(this.fallbackMs) * 31);
    }

    public String toString() {
        return sx2.m19180l(this.hardCapMs, ")", xp5.m20984p(this.fallbackMs, "ResolvedPipDelays(fallbackMs=", ", hardCapMs="));
    }
}
