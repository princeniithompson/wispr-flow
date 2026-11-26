
// ===== FILE: com/wispr/p010ui/components/UserAvatarKt.java =====
package com.wispr.p010ui.components;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import coil3.compose.AsyncImagePainter$State$Error;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.av3;
import p000.c86;
import p000.cl2;
import p000.e95;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.kk6;
import p000.ku0;
import p000.lb4;
import p000.nx3;
import p000.qn3;
import p000.t05;
import p000.tx5;
import p000.vk2;
import p000.vo0;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.yo2;
import p000.zk2;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aC\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, m14736d2 = {"", "avatarUrl", "initials", "Lbf1;", "size", "Lwk0;", "backgroundColor", "Lc86;", "textStyle", "Lav3;", "modifier", "", "UserAvatar-1WOgKVk", "(Ljava/lang/String;Ljava/lang/String;FJLc86;Lav3;Lyo0;II)V", "UserAvatar", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class UserAvatarKt {
    /* JADX WARN: Removed duplicated region for block: B:41:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0095  */
    /* renamed from: UserAvatar-1WOgKVk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m22820UserAvatar1WOgKVk(String str, String str2, float f, long j, c86 c86Var, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        t05 m11860u;
        av3 av3Var3;
        c86 c86Var2 = c86Var;
        str2.getClass();
        c86Var2.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-493758866);
        int i4 = 2;
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11826c(f) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var.m11830e(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gp0Var.m11832f(c86Var2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        int i5 = i2 & 32;
        if (i5 != 0) {
            i3 |= 196608;
        } else if ((196608 & i) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var.m11832f(av3Var2) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
            if (gp0Var.m11817V(i3 & 1, (74899 & i3) == 74898)) {
                gp0Var.m11820Y();
            } else {
                av3 av3Var4 = i5 != 0 ? xu3.f42743d : av3Var2;
                av3 m636o = AbstractC0119b.m636o(av3Var4, f);
                e95 e95Var = f95.f17898a;
                av3 m17278w = nx3.m17278w(nx3.m17272q(m636o, j, e95Var), e95Var);
                qn3 m20769d = x40.m20769d(g26.f18678L, false);
                int i6 = i3;
                int hashCode = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l = gp0Var.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var, m17278w);
                vo0.f40536a.getClass();
                Function0 function0 = C0370d.f4407b;
                gp0Var.m11839i0();
                if (gp0Var.f19554S) {
                    gp0Var.m11842k(function0);
                } else {
                    gp0Var.m11857r0();
                }
                ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
                ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
                ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
                ha4.m12126w(gp0Var, C0370d.f4416k);
                ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
                if (str != null) {
                    gp0Var.m11831e0(-1239051514);
                    Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
                    boolean z = (i6 & 14) == 4;
                    Object m11815Q = gp0Var.m11815Q();
                    if (z || m11815Q == xo0.f42596a) {
                        vk2 vk2Var = new vk2(context);
                        vk2Var.f40461c = str;
                        cl2.m3119a(vk2Var);
                        m11815Q = vk2Var.m20082a();
                        gp0Var.m11851o0(m11815Q);
                    }
                    zk2 zk2Var = (zk2) m11815Q;
                    FillElement fillElement = AbstractC0119b.f2069c;
                    ku0.f29498a.getClass();
                    yo2 yo2Var = new yo2(i4);
                    yo2Var.f43579e = str2;
                    yo2Var.f43580i = c86Var2;
                    VarHandle.storeStoreFence();
                    av3Var3 = av3Var4;
                    lb4.m15969a(zk2Var, "Profile picture", fillElement, null, i13.m12497E(318206992, yo2Var, gp0Var), gp0Var, 1573296, 63416);
                    gp0Var.m11854q(false);
                } else {
                    av3Var3 = av3Var4;
                    gp0Var.m11831e0(-1238377140);
                    h76.m12055d(str2, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86Var, gp0Var, (i6 >> 3) & 14, (i6 << 9) & 29360128, 131070);
                    c86Var2 = c86Var;
                    gp0Var = gp0Var;
                    gp0Var.m11854q(false);
                }
                gp0Var.m11854q(true);
                av3Var2 = av3Var3;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                kk6 kk6Var = new kk6();
                kk6Var.f27096d = str;
                kk6Var.f27097e = str2;
                kk6Var.f27098i = f;
                kk6Var.f27099v = j;
                kk6Var.f27100w = c86Var2;
                kk6Var.f27093A = av3Var2;
                kk6Var.f27094B = i;
                kk6Var.f27095L = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = kk6Var;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        if (gp0Var.m11817V(i3 & 1, (74899 & i3) == 74898)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAvatar_1WOgKVk$lambda$0$1(String str, c86 c86Var, tx5 tx5Var, AsyncImagePainter$State$Error asyncImagePainter$State$Error, yo0 yo0Var, int i) {
        tx5Var.getClass();
        asyncImagePainter$State$Error.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 129) != 128)) {
            h76.m12055d(str, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86Var, gp0Var, 0, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAvatar_1WOgKVk$lambda$1(String str, String str2, float f, long j, c86 c86Var, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        m22820UserAvatar1WOgKVk(str, str2, f, j, c86Var, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}
