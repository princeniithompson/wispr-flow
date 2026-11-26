
// ===== FILE: com/wispr/shared/flow/FlowActions.java =====
package com.wispr.shared.flow;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/shared/flow/FlowActions;", "", "CancelTranscribe", "Stop", "Lcom/wispr/shared/flow/FlowActions$CancelTranscribe;", "Lcom/wispr/shared/flow/FlowActions$Stop;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface FlowActions {

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/flow/FlowActions$CancelTranscribe;", "Lcom/wispr/shared/flow/FlowActions;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class CancelTranscribe implements FlowActions {
        public static final CancelTranscribe INSTANCE = new CancelTranscribe();

        private CancelTranscribe() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof CancelTranscribe);
        }

        public int hashCode() {
            return -709638691;
        }

        public String toString() {
            return "CancelTranscribe";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/flow/FlowActions$Stop;", "Lcom/wispr/shared/flow/FlowActions;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Stop implements FlowActions {
        public static final Stop INSTANCE = new Stop();

        private Stop() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Stop);
        }

        public int hashCode() {
            return -1784421680;
        }

        public String toString() {
            return "Stop";
        }
    }
}

// ===== FILE: com/wispr/shared/flow/FlowBarExperiment.java =====
package com.wispr.shared.flow;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bv\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/shared/flow/FlowBarExperiment;", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface FlowBarExperiment {
}

// ===== FILE: com/wispr/shared/flow/FlowBubbleStyle.java =====
package com.wispr.shared.flow;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/shared/flow/FlowBubbleStyle;", "", "MaterialG3Style", "Lcom/wispr/shared/flow/FlowBubbleStyle$MaterialG3Style;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface FlowBubbleStyle {

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/flow/FlowBubbleStyle$MaterialG3Style;", "Lcom/wispr/shared/flow/FlowBubbleStyle;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class MaterialG3Style implements FlowBubbleStyle {
        public static final MaterialG3Style INSTANCE = new MaterialG3Style();

        private MaterialG3Style() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof MaterialG3Style);
        }

        public int hashCode() {
            return -957666376;
        }

        public String toString() {
            return "MaterialG3Style";
        }
    }
}

// ===== FILE: com/wispr/shared/flow/FlowErrorType.java =====
package com.wispr.shared.flow;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/flow/FlowErrorType;", "", "actionLabel", "", "<init>", "(Ljava/lang/String;)V", "getActionLabel", "()Ljava/lang/String;", "FailedToPaste", "FailedToTranscribe", "Lcom/wispr/shared/flow/FlowErrorType$FailedToPaste;", "Lcom/wispr/shared/flow/FlowErrorType$FailedToTranscribe;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public abstract class FlowErrorType {
    private final String actionLabel;

    private FlowErrorType(String str) {
        this.actionLabel = str;
    }

    public String getActionLabel() {
        return this.actionLabel;
    }

    public /* synthetic */ FlowErrorType(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/shared/flow/FlowErrorType$FailedToPaste;", "Lcom/wispr/shared/flow/FlowErrorType;", "failedText", "", "actionLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFailedText", "()Ljava/lang/String;", "getActionLabel", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class FailedToPaste extends FlowErrorType {
        private final String actionLabel;
        private final String failedText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FailedToPaste(String str, String str2) {
            super(str2, null);
            str.getClass();
            str2.getClass();
            this.failedText = str;
            this.actionLabel = str2;
        }

        public static /* synthetic */ FailedToPaste copy$default(FailedToPaste failedToPaste, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failedToPaste.failedText;
            }
            if ((i & 2) != 0) {
                str2 = failedToPaste.actionLabel;
            }
            return failedToPaste.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getFailedText() {
            return this.failedText;
        }

        /* renamed from: component2, reason: from getter */
        public final String getActionLabel() {
            return this.actionLabel;
        }

        public final FailedToPaste copy(String failedText, String actionLabel) {
            failedText.getClass();
            actionLabel.getClass();
            return new FailedToPaste(failedText, actionLabel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FailedToPaste)) {
                return false;
            }
            FailedToPaste failedToPaste = (FailedToPaste) other;
            return Intrinsics.m14858c(this.failedText, failedToPaste.failedText) && Intrinsics.m14858c(this.actionLabel, failedToPaste.actionLabel);
        }

        @Override // com.wispr.shared.flow.FlowErrorType
        public String getActionLabel() {
            return this.actionLabel;
        }

        public final String getFailedText() {
            return this.failedText;
        }

        public int hashCode() {
            return this.actionLabel.hashCode() + (this.failedText.hashCode() * 31);
        }

        public String toString() {
            return db0.m9161k("FailedToPaste(failedText=", this.failedText, ", actionLabel=", this.actionLabel, ")");
        }

        public /* synthetic */ FailedToPaste(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? "Paste" : str2);
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/shared/flow/FlowErrorType$FailedToTranscribe;", "Lcom/wispr/shared/flow/FlowErrorType;", "lastRecordingFilePath", "", "actionLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLastRecordingFilePath", "()Ljava/lang/String;", "getActionLabel", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class FailedToTranscribe extends FlowErrorType {
        private final String actionLabel;
        private final String lastRecordingFilePath;

        public /* synthetic */ FailedToTranscribe(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? "Retry" : str2);
        }

        public static /* synthetic */ FailedToTranscribe copy$default(FailedToTranscribe failedToTranscribe, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failedToTranscribe.lastRecordingFilePath;
            }
            if ((i & 2) != 0) {
                str2 = failedToTranscribe.actionLabel;
            }
            return failedToTranscribe.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLastRecordingFilePath() {
            return this.lastRecordingFilePath;
        }

        /* renamed from: component2, reason: from getter */
        public final String getActionLabel() {
            return this.actionLabel;
        }

        public final FailedToTranscribe copy(String lastRecordingFilePath, String actionLabel) {
            actionLabel.getClass();
            return new FailedToTranscribe(lastRecordingFilePath, actionLabel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FailedToTranscribe)) {
                return false;
            }
            FailedToTranscribe failedToTranscribe = (FailedToTranscribe) other;
            return Intrinsics.m14858c(this.lastRecordingFilePath, failedToTranscribe.lastRecordingFilePath) && Intrinsics.m14858c(this.actionLabel, failedToTranscribe.actionLabel);
        }

        @Override // com.wispr.shared.flow.FlowErrorType
        public String getActionLabel() {
            return this.actionLabel;
        }

        public final String getLastRecordingFilePath() {
            return this.lastRecordingFilePath;
        }

        public int hashCode() {
            String str = this.lastRecordingFilePath;
            return this.actionLabel.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public String toString() {
            return db0.m9161k("FailedToTranscribe(lastRecordingFilePath=", this.lastRecordingFilePath, ", actionLabel=", this.actionLabel, ")");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FailedToTranscribe(String str, String str2) {
            super(str2, null);
            str2.getClass();
            this.lastRecordingFilePath = str;
            this.actionLabel = str2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public FailedToTranscribe() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
    }
}

// ===== FILE: com/wispr/shared/flow/FlowState.java =====
package com.wispr.shared.flow;

import com.wispr.shared.flow.FlowActions;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C3246b;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.hh5;

@hh5
@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\bw\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\rÊ\u0001\u0002\b\u000f¨\u0006\u000eÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/shared/flow/FlowState;", "", "Idle", "Ready", "Recording", "Processing", "Error", "Repair", "Lcom/wispr/shared/flow/FlowState$Error;", "Lcom/wispr/shared/flow/FlowState$Idle;", "Lcom/wispr/shared/flow/FlowState$Processing;", "Lcom/wispr/shared/flow/FlowState$Ready;", "Lcom/wispr/shared/flow/FlowState$Recording;", "Lcom/wispr/shared/flow/FlowState$Repair;", "Flow App:shared", "Lkotlinx/serialization/Serializable;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface FlowState {

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/flow/FlowState$Idle;", "Lcom/wispr/shared/flow/FlowState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Idle implements FlowState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Idle);
        }

        public int hashCode() {
            return -698536242;
        }

        public String toString() {
            return "Idle";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/shared/flow/FlowState$Ready;", "Lcom/wispr/shared/flow/FlowState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Ready implements FlowState {
        public static final Ready INSTANCE = new Ready();

        private Ready() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Ready);
        }

        public int hashCode() {
            return -171456023;
        }

        public String toString() {
            return "Ready";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/shared/flow/FlowState$Repair;", "Lcom/wispr/shared/flow/FlowState;", "kind", "Lcom/wispr/shared/flow/RepairKind;", "<init>", "(Lcom/wispr/shared/flow/RepairKind;)V", "getKind", "()Lcom/wispr/shared/flow/RepairKind;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Repair implements FlowState {
        private final RepairKind kind;

        public Repair(RepairKind repairKind) {
            repairKind.getClass();
            this.kind = repairKind;
        }

        public static /* synthetic */ Repair copy$default(Repair repair, RepairKind repairKind, int i, Object obj) {
            if ((i & 1) != 0) {
                repairKind = repair.kind;
            }
            return repair.copy(repairKind);
        }

        /* renamed from: component1, reason: from getter */
        public final RepairKind getKind() {
            return this.kind;
        }

        public final Repair copy(RepairKind kind) {
            kind.getClass();
            return new Repair(kind);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Repair) && this.kind == ((Repair) other).kind;
        }

        public final RepairKind getKind() {
            return this.kind;
        }

        public int hashCode() {
            return this.kind.hashCode();
        }

        public String toString() {
            return "Repair(kind=" + this.kind + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/shared/flow/FlowState$Processing;", "Lcom/wispr/shared/flow/FlowState;", "isHoldToDictate", "", "message", "", "<init>", "(ZLjava/lang/String;)V", "()Z", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Processing implements FlowState {
        private final boolean isHoldToDictate;
        private final String message;

        public /* synthetic */ Processing(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? null : str);
        }

        public static /* synthetic */ Processing copy$default(Processing processing, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = processing.isHoldToDictate;
            }
            if ((i & 2) != 0) {
                str = processing.message;
            }
            return processing.copy(z, str);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsHoldToDictate() {
            return this.isHoldToDictate;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Processing copy(boolean isHoldToDictate, String message) {
            return new Processing(isHoldToDictate, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Processing)) {
                return false;
            }
            Processing processing = (Processing) other;
            return this.isHoldToDictate == processing.isHoldToDictate && Intrinsics.m14858c(this.message, processing.message);
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            int hashCode = Boolean.hashCode(this.isHoldToDictate) * 31;
            String str = this.message;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public final boolean isHoldToDictate() {
            return this.isHoldToDictate;
        }

        public String toString() {
            return "Processing(isHoldToDictate=" + this.isHoldToDictate + ", message=" + this.message + ")";
        }

        public Processing(boolean z, String str) {
            this.isHoldToDictate = z;
            this.message = str;
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/shared/flow/FlowState$Error;", "Lcom/wispr/shared/flow/FlowState;", "errorType", "Lcom/wispr/shared/flow/FlowErrorType;", "loading", "", "<init>", "(Lcom/wispr/shared/flow/FlowErrorType;Z)V", "getErrorType", "()Lcom/wispr/shared/flow/FlowErrorType;", "getLoading", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Error implements FlowState {
        private final FlowErrorType errorType;
        private final boolean loading;

        public Error(FlowErrorType flowErrorType, boolean z) {
            flowErrorType.getClass();
            this.errorType = flowErrorType;
            this.loading = z;
        }

        public static /* synthetic */ Error copy$default(Error error, FlowErrorType flowErrorType, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                flowErrorType = error.errorType;
            }
            if ((i & 2) != 0) {
                z = error.loading;
            }
            return error.copy(flowErrorType, z);
        }

        /* renamed from: component1, reason: from getter */
        public final FlowErrorType getErrorType() {
            return this.errorType;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        public final Error copy(FlowErrorType errorType, boolean loading) {
            errorType.getClass();
            return new Error(errorType, loading);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.m14858c(this.errorType, error.errorType) && this.loading == error.loading;
        }

        public final FlowErrorType getErrorType() {
            return this.errorType;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        public int hashCode() {
            return Boolean.hashCode(this.loading) + (this.errorType.hashCode() * 31);
        }

        public String toString() {
            return "Error(errorType=" + this.errorType + ", loading=" + this.loading + ")";
        }

        public /* synthetic */ Error(FlowErrorType flowErrorType, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(flowErrorType, (i & 2) != 0 ? false : z);
        }
    }

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/shared/flow/FlowState$Recording;", "Lcom/wispr/shared/flow/FlowState;", "isHoldToDictate", "", "flowActions", "", "Lcom/wispr/shared/flow/FlowActions;", "<init>", "(ZLjava/util/List;)V", "()Z", "getFlowActions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Recording implements FlowState {
        private final List<FlowActions> flowActions;
        private final boolean isHoldToDictate;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Recording(boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? z ? EmptyList.f27311d : C3246b.m14801j(FlowActions.CancelTranscribe.INSTANCE, FlowActions.Stop.INSTANCE) : list);
            z = (i & 1) != 0 ? false : z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Recording copy$default(Recording recording, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = recording.isHoldToDictate;
            }
            if ((i & 2) != 0) {
                list = recording.flowActions;
            }
            return recording.copy(z, list);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsHoldToDictate() {
            return this.isHoldToDictate;
        }

        public final List<FlowActions> component2() {
            return this.flowActions;
        }

        public final Recording copy(boolean isHoldToDictate, List<? extends FlowActions> flowActions) {
            flowActions.getClass();
            return new Recording(isHoldToDictate, flowActions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Recording)) {
                return false;
            }
            Recording recording = (Recording) other;
            return this.isHoldToDictate == recording.isHoldToDictate && Intrinsics.m14858c(this.flowActions, recording.flowActions);
        }

        public final List<FlowActions> getFlowActions() {
            return this.flowActions;
        }

        public int hashCode() {
            return this.flowActions.hashCode() + (Boolean.hashCode(this.isHoldToDictate) * 31);
        }

        public final boolean isHoldToDictate() {
            return this.isHoldToDictate;
        }

        public String toString() {
            return "Recording(isHoldToDictate=" + this.isHoldToDictate + ", flowActions=" + this.flowActions + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Recording(boolean z, List<? extends FlowActions> list) {
            list.getClass();
            this.isHoldToDictate = z;
            this.flowActions = list;
        }

        public Recording() {
            this(false, null, 3, null);
        }
    }
}

// ===== FILE: com/wispr/shared/flow/RepairKind.java =====
package com.wispr.shared.flow;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.hh5;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@hh5
@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0018\u0002\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006Ê\u0001\u0002\b\b¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/shared/flow/RepairKind;", "", "<init>", "(Ljava/lang/String;I)V", "Rebinding", "ServiceUnresponsive", "PermissionRevoked", "Flow App:shared", "Lkotlinx/serialization/Serializable;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class RepairKind {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ RepairKind[] $VALUES;
    public static final RepairKind Rebinding = new RepairKind("Rebinding", 0);
    public static final RepairKind ServiceUnresponsive = new RepairKind("ServiceUnresponsive", 1);
    public static final RepairKind PermissionRevoked = new RepairKind("PermissionRevoked", 2);

    private static final /* synthetic */ RepairKind[] $values() {
        return new RepairKind[]{Rebinding, ServiceUnresponsive, PermissionRevoked};
    }

    static {
        RepairKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private RepairKind(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static RepairKind valueOf(String str) {
        return (RepairKind) Enum.valueOf(RepairKind.class, str);
    }

    public static RepairKind[] values() {
        return (RepairKind[]) $VALUES.clone();
    }
}
