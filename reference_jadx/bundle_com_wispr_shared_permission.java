
// ===== FILE: com/wispr/shared/permission/MicPermissionGate.java =====
package com.wispr.shared.permission;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14736d2 = {"Lcom/wispr/shared/permission/MicPermissionGate;", "", "<init>", "()V", "NO_DIALOG_SHOWN_THRESHOLD_MS", "", "isUnpromptableAfterDenial", "", "shouldShowRationale", "dialogElapsedMs", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class MicPermissionGate {
    public static final MicPermissionGate INSTANCE = new MicPermissionGate();
    public static final long NO_DIALOG_SHOWN_THRESHOLD_MS = 250;

    private MicPermissionGate() {
    }

    public static /* synthetic */ boolean isUnpromptableAfterDenial$default(MicPermissionGate micPermissionGate, boolean z, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = Long.MAX_VALUE;
        }
        return micPermissionGate.isUnpromptableAfterDenial(z, j);
    }

    public final boolean isUnpromptableAfterDenial(boolean shouldShowRationale, long dialogElapsedMs) {
        return !shouldShowRationale || dialogElapsedMs < 250;
    }
}
