
// ===== FILE: com/wispr/p008di/ShareAppModule.java =====
package com.wispr.p008di;

import com.wispr.supabase.SupabaseManager;
import kotlin.Metadata;
import p000.yw4;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m14736d2 = {"Lcom/wispr/di/ShareAppModule;", "", "<init>", "()V", "Lyw4;", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager;", "sessionManagerProvider", "Lcom/wispr/supabase/SupabaseManager;", "provideSupabaseManager", "(Lyw4;)Lcom/wispr/supabase/SupabaseManager;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ShareAppModule {
    public static final ShareAppModule INSTANCE = new ShareAppModule();

    private ShareAppModule() {
    }

    public final SupabaseManager provideSupabaseManager(yw4 sessionManagerProvider) {
        sessionManagerProvider.getClass();
        return new SupabaseManager(sessionManagerProvider);
    }
}
