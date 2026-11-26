
// ===== FILE: com/wispr/design/AnimKt.java =====
package com.wispr.design;

import androidx.compose.animation.core.RepeatMode;
import kotlin.Metadata;
import p000.dn2;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, m14736d2 = {"Landroidx/compose/animation/core/RepeatMode;", "repeatMode", "Ldn2;", "", "normalInfinitePulsating", "(Landroidx/compose/animation/core/RepeatMode;)Ldn2;", "slowInfinitePulsating", "design"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AnimKt {
    public static final dn2 normalInfinitePulsating(RepeatMode repeatMode) {
        repeatMode.getClass();
        return zx6.m21702H(zx6.m21727d0(600, 0, null, 6), repeatMode, 4);
    }

    public static /* synthetic */ dn2 normalInfinitePulsating$default(RepeatMode repeatMode, int i, Object obj) {
        if ((i & 1) != 0) {
            repeatMode = RepeatMode.f1155e;
        }
        return normalInfinitePulsating(repeatMode);
    }

    public static final dn2 slowInfinitePulsating(RepeatMode repeatMode) {
        repeatMode.getClass();
        return zx6.m21702H(zx6.m21727d0(1200, 0, null, 6), repeatMode, 4);
    }

    public static /* synthetic */ dn2 slowInfinitePulsating$default(RepeatMode repeatMode, int i, Object obj) {
        if ((i & 1) != 0) {
            repeatMode = RepeatMode.f1154d;
        }
        return slowInfinitePulsating(repeatMode);
    }
}

// ===== FILE: com/wispr/design/C1803R.java =====
package com.wispr.design;

/* renamed from: com.wispr.design.R */
/* loaded from: classes2.dex */
public final class C1803R {

    /* renamed from: com.wispr.design.R$drawable */
    public static final class drawable {
        public static int ic_attach = 2131230959;
        public static int ic_auth_apple = 2131230960;
        public static int ic_auth_google = 2131230961;
        public static int ic_bug = 2131230974;
        public static int ic_check = 2131230981;
        public static int ic_chevron_right = 2131230983;
        public static int ic_clear = 2131230984;
        public static int ic_clipboard = 2131230985;
        public static int ic_feedback = 2131230992;
        public static int ic_font = 2131230993;
        public static int ic_hide_flow_bubble = 2131230994;
        public static int ic_high_priority = 2131230995;
        public static int ic_how_to_use_flow = 2131230996;
        public static int ic_item_selected = 2131230997;
        public static int ic_kebab_menu = 2131230998;
        public static int ic_lock_privacy = 2131231002;
        public static int ic_log_out = 2131231003;
        public static int ic_mic_sm = 2131231006;
        public static int ic_mood = 2131231008;
        public static int ic_obfuscated = 2131231020;
        public static int ic_privacy_lock = 2131231023;
        public static int ic_restart_onboarding = 2131231025;
        public static int ic_retry_bubble = 2131231027;
        public static int ic_search = 2131231032;
        public static int ic_send = 2131231033;
        public static int ic_social_discord = 2131231036;
        public static int ic_social_facebook = 2131231037;
        public static int ic_social_instagram = 2131231038;
        public static int ic_social_linkedin = 2131231039;
        public static int ic_social_reddit = 2131231040;
        public static int ic_social_threads = 2131231041;
        public static int ic_social_tiktok = 2131231042;
        public static int ic_social_twitter = 2131231043;
        public static int ic_sparkle_bordered = 2131231044;
        public static int ic_star_burst = 2131231045;
        public static int ic_star_burst2 = 2131231046;
        public static int ic_star_burst3 = 2131231047;
        public static int ic_star_burst4 = 2131231048;
        public static int ic_tap = 2131231049;

        private drawable() {
        }
    }

    /* renamed from: com.wispr.design.R$font */
    public static final class font {
        public static int eb_garamond_italic_variable_font_wght = 2131296256;
        public static int eb_garamond_variable_font_wght = 2131296257;
        public static int figtree_italic_variable_font_wght = 2131296258;
        public static int figtree_variable_font_wght = 2131296259;

        private font() {
        }
    }

    private C1803R() {
    }
}

// ===== FILE: com/wispr/design/ColorKt.java =====
package com.wispr.design;

import kotlin.Metadata;
import p000.dd0;

@Metadata(m14735d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b{\"\u0017\u0010\u0001\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0004\"\u0017\u0010\u0007\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\u0004\"\u0017\u0010\t\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0004\"\u0017\u0010\u000b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\u0004\"\u0017\u0010\r\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u0004\"\u0017\u0010\u000f\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0004\"\u0017\u0010\u0011\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0002\u001a\u0004\b\u0012\u0010\u0004\"\u0017\u0010\u0013\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0002\u001a\u0004\b\u0014\u0010\u0004\"\u0017\u0010\u0015\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0002\u001a\u0004\b\u0016\u0010\u0004\"\u0017\u0010\u0017\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0002\u001a\u0004\b\u0018\u0010\u0004\"\u0017\u0010\u0019\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0002\u001a\u0004\b\u001a\u0010\u0004\"\u0017\u0010\u001b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0002\u001a\u0004\b\u001c\u0010\u0004\"\u0017\u0010\u001d\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0002\u001a\u0004\b\u001e\u0010\u0004\"\u0017\u0010\u001f\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0002\u001a\u0004\b \u0010\u0004\"\u0017\u0010!\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b!\u0010\u0002\u001a\u0004\b\"\u0010\u0004\"\u0017\u0010#\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b#\u0010\u0002\u001a\u0004\b$\u0010\u0004\"\u0017\u0010%\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b%\u0010\u0002\u001a\u0004\b&\u0010\u0004\"\u0017\u0010'\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b'\u0010\u0002\u001a\u0004\b(\u0010\u0004\"\u0017\u0010)\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b)\u0010\u0002\u001a\u0004\b*\u0010\u0004\"\u0017\u0010+\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b+\u0010\u0002\u001a\u0004\b,\u0010\u0004\"\u0017\u0010-\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b-\u0010\u0002\u001a\u0004\b.\u0010\u0004\"\u0017\u0010/\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b/\u0010\u0002\u001a\u0004\b0\u0010\u0004\"\u0017\u00101\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b1\u0010\u0002\u001a\u0004\b2\u0010\u0004\"\u0017\u00103\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b3\u0010\u0002\u001a\u0004\b4\u0010\u0004\"\u0017\u00105\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b5\u0010\u0002\u001a\u0004\b6\u0010\u0004\"\u0017\u00107\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b7\u0010\u0002\u001a\u0004\b8\u0010\u0004\"\u0017\u00109\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b9\u0010\u0002\u001a\u0004\b:\u0010\u0004\"\u0017\u0010;\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b;\u0010\u0002\u001a\u0004\b<\u0010\u0004\"\u0017\u0010=\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b=\u0010\u0002\u001a\u0004\b>\u0010\u0004\"\u0017\u0010?\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b?\u0010\u0002\u001a\u0004\b@\u0010\u0004\"\u0017\u0010A\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bA\u0010\u0002\u001a\u0004\bB\u0010\u0004\"\u0017\u0010C\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bC\u0010\u0002\u001a\u0004\bD\u0010\u0004\"\u0017\u0010E\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bE\u0010\u0002\u001a\u0004\bF\u0010\u0004\"\u0017\u0010G\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bG\u0010\u0002\u001a\u0004\bH\u0010\u0004\"\u0017\u0010I\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bI\u0010\u0002\u001a\u0004\bJ\u0010\u0004\"\u0017\u0010K\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bK\u0010\u0002\u001a\u0004\bL\u0010\u0004\"\u0017\u0010M\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bM\u0010\u0002\u001a\u0004\bN\u0010\u0004\"\u0017\u0010O\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bO\u0010\u0002\u001a\u0004\bP\u0010\u0004\"\u0017\u0010Q\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bQ\u0010\u0002\u001a\u0004\bR\u0010\u0004\"\u0017\u0010S\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bS\u0010\u0002\u001a\u0004\bT\u0010\u0004\"\u0017\u0010U\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bU\u0010\u0002\u001a\u0004\bV\u0010\u0004\"\u0017\u0010W\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bW\u0010\u0002\u001a\u0004\bX\u0010\u0004\"\u0017\u0010Y\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bY\u0010\u0002\u001a\u0004\bZ\u0010\u0004\"\u0017\u0010[\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b[\u0010\u0002\u001a\u0004\b\\\u0010\u0004\"\u0017\u0010]\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b]\u0010\u0002\u001a\u0004\b^\u0010\u0004\"\u0017\u0010_\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b_\u0010\u0002\u001a\u0004\b`\u0010\u0004\"\u0017\u0010a\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\ba\u0010\u0002\u001a\u0004\bb\u0010\u0004\"\u0017\u0010c\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bc\u0010\u0002\u001a\u0004\bd\u0010\u0004\"\u0017\u0010e\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\be\u0010\u0002\u001a\u0004\bf\u0010\u0004\"\u0017\u0010g\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bg\u0010\u0002\u001a\u0004\bh\u0010\u0004\"\u0017\u0010i\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bi\u0010\u0002\u001a\u0004\bj\u0010\u0004\"\u0017\u0010k\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bk\u0010\u0002\u001a\u0004\bl\u0010\u0004\"\u0017\u0010m\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bm\u0010\u0002\u001a\u0004\bn\u0010\u0004\"\u0017\u0010o\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bo\u0010\u0002\u001a\u0004\bp\u0010\u0004\"\u0017\u0010q\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bq\u0010\u0002\u001a\u0004\br\u0010\u0004\"\u0017\u0010s\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bs\u0010\u0002\u001a\u0004\bt\u0010\u0004\"\u0017\u0010u\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bu\u0010\u0002\u001a\u0004\bv\u0010\u0004\"\u0017\u0010w\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bw\u0010\u0002\u001a\u0004\bx\u0010\u0004\"\u0017\u0010y\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\by\u0010\u0002\u001a\u0004\bz\u0010\u0004¨\u0006{"}, m14736d2 = {"Lwk0;", "Lumen", "J", "getLumen", "()J", "Pulse", "getPulse", "Dawn", "getDawn", "Vast", "getVast", "vividPurple", "getVividPurple", "WVividPurple", "getWVividPurple", "M3Pink", "getM3Pink", "M3Gray", "getM3Gray", "BorderLight", "getBorderLight", "BorderDark", "getBorderDark", "Neutral50", "getNeutral50", "Neutral100", "getNeutral100", "Neutral200", "getNeutral200", "Neutral300", "getNeutral300", "Neutral400", "getNeutral400", "Neutral500", "getNeutral500", "Neutral800", "getNeutral800", "Neutral850", "getNeutral850", "Neutral900", "getNeutral900", "Primary200", "getPrimary200", "Primary300", "getPrimary300", "Primary400", "getPrimary400", "Primary800", "getPrimary800", "SurfaceContainerHigh", "getSurfaceContainerHigh", "SecondaryContainer", "getSecondaryContainer", "SurfaceLight", "getSurfaceLight", "DividerGray", "getDividerGray", "PageNavigationBarBackground", "getPageNavigationBarBackground", "BottomNavBarBackground", "getBottomNavBarBackground", "PlayStoreReviewNudgeBackground", "getPlayStoreReviewNudgeBackground", "PlayStoreReviewNudgeCream", "getPlayStoreReviewNudgeCream", "ProfileCardBackground", "getProfileCardBackground", "LoadingIndicatorColor", "getLoadingIndicatorColor", "EmptyStateTextColor", "getEmptyStateTextColor", "LabelError", "getLabelError", "IndicatorInactive", "getIndicatorInactive", "SendButtonColor", "getSendButtonColor", "BetaGreen", "getBetaGreen", "DeleteActionColor", "getDeleteActionColor", "SuccessGreen", "getSuccessGreen", "ShimmerBaseColor", "getShimmerBaseColor", "StatsGreen", "getStatsGreen", "StatsOrange", "getStatsOrange", "onBoardingDarkTint", "getOnBoardingDarkTint", "TiyHighlightOrange", "getTiyHighlightOrange", "flowBubbleColor", "getFlowBubbleColor", "flowBubbleDarkColor", "getFlowBubbleDarkColor", "EducationDismissBackground", "getEducationDismissBackground", "ErrorCardBackground", "getErrorCardBackground", "AccentPurple", "getAccentPurple", "HighlightPink", "getHighlightPink", "SemanticsWarning", "getSemanticsWarning", "Neutral600", "getNeutral600", "UsageBarTrack", "getUsageBarTrack", "CardBorder", "getCardBorder", "PlanCardHighlightBorder", "getPlanCardHighlightBorder", "LinkBlue", "getLinkBlue", "PlanPageBackground", "getPlanPageBackground", "OverlayScrim", "getOverlayScrim", "SheetDragHandle", "getSheetDragHandle", "design"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ColorKt {
    private static final long AccentPurple;
    private static final long BetaGreen;
    private static final long BorderDark;
    private static final long BorderLight;
    private static final long BottomNavBarBackground;
    private static final long CardBorder;
    private static final long Dawn;
    private static final long DeleteActionColor;
    private static final long DividerGray;
    private static final long EducationDismissBackground;
    private static final long EmptyStateTextColor;
    private static final long ErrorCardBackground;
    private static final long HighlightPink;
    private static final long IndicatorInactive;
    private static final long LabelError;
    private static final long LinkBlue;
    private static final long LoadingIndicatorColor;
    private static final long Lumen;
    private static final long M3Gray;
    private static final long M3Pink;
    private static final long Neutral100;
    private static final long Neutral200;
    private static final long Neutral300;
    private static final long Neutral400;
    private static final long Neutral50;
    private static final long Neutral500;
    private static final long Neutral600;
    private static final long Neutral800;
    private static final long Neutral850;
    private static final long Neutral900;
    private static final long OverlayScrim;
    private static final long PageNavigationBarBackground;
    private static final long PlanCardHighlightBorder;
    private static final long PlanPageBackground;
    private static final long PlayStoreReviewNudgeBackground;
    private static final long PlayStoreReviewNudgeCream;
    private static final long Primary200;
    private static final long Primary300;
    private static final long Primary400;
    private static final long Primary800;
    private static final long ProfileCardBackground;
    private static final long Pulse;
    private static final long SecondaryContainer;
    private static final long SemanticsWarning;
    private static final long SendButtonColor;
    private static final long SheetDragHandle;
    private static final long ShimmerBaseColor;
    private static final long StatsGreen;
    private static final long StatsOrange;
    private static final long SuccessGreen;
    private static final long SurfaceContainerHigh;
    private static final long SurfaceLight;
    private static final long TiyHighlightOrange;
    private static final long UsageBarTrack;
    private static final long Vast;
    private static final long WVividPurple;
    private static final long flowBubbleColor;
    private static final long flowBubbleDarkColor;
    private static final long onBoardingDarkTint;
    private static final long vividPurple;

    static {
        long m9307f = dd0.m9307f(4294967275L);
        Lumen = m9307f;
        Pulse = dd0.m9307f(4286520372L);
        Dawn = dd0.m9307f(4293974015L);
        Vast = dd0.m9307f(4279900698L);
        vividPurple = dd0.m9307f(4290152959L);
        WVividPurple = dd0.m9307f(4289889023L);
        M3Pink = dd0.m9307f(4293582335L);
        M3Gray = dd0.m9307f(4282991951L);
        BorderLight = dd0.m9307f(4293650924L);
        BorderDark = dd0.m9307f(4280754990L);
        Neutral50 = dd0.m9307f(4294638074L);
        Neutral100 = dd0.m9307f(4293848816L);
        Neutral200 = dd0.m9307f(4289768370L);
        Neutral300 = dd0.m9307f(4292075222L);
        Neutral400 = dd0.m9307f(4291413199L);
        Neutral500 = dd0.m9307f(4286544769L);
        Neutral800 = dd0.m9307f(4281412919L);
        Neutral850 = dd0.m9307f(4280097568L);
        Neutral900 = dd0.m9307f(4279833889L);
        Primary200 = dd0.m9307f(4294506238L);
        long m9307f2 = dd0.m9307f(4294437887L);
        Primary300 = m9307f2;
        Primary400 = dd0.m9307f(4294238719L);
        long m9307f3 = dd0.m9307f(4285281676L);
        Primary800 = m9307f3;
        SurfaceContainerHigh = dd0.m9307f(4294176247L);
        SecondaryContainer = dd0.m9307f(4291478736L);
        SurfaceLight = dd0.m9307f(4294309365L);
        DividerGray = dd0.m9307f(4292467161L);
        PageNavigationBarBackground = dd0.m9307f(4292664541L);
        BottomNavBarBackground = dd0.m9307f(4293322472L);
        PlayStoreReviewNudgeBackground = m9307f;
        PlayStoreReviewNudgeCream = dd0.m9307f(4294901229L);
        ProfileCardBackground = dd0.m9307f(4294046193L);
        LoadingIndicatorColor = dd0.m9307f(4289637552L);
        EmptyStateTextColor = dd0.m9307f(4290840631L);
        LabelError = dd0.m9307f(4294929484L);
        IndicatorInactive = dd0.m9307f(4291086026L);
        SendButtonColor = dd0.m9307f(4280754990L);
        BetaGreen = dd0.m9307f(4278221402L);
        DeleteActionColor = dd0.m9307f(4293877160L);
        SuccessGreen = dd0.m9307f(4278556265L);
        ShimmerBaseColor = dd0.m9307f(4292927712L);
        StatsGreen = dd0.m9307f(4278221402L);
        StatsOrange = dd0.m9307f(4294945094L);
        onBoardingDarkTint = dd0.m9303d(2100374839);
        TiyHighlightOrange = dd0.m9307f(4294538006L);
        flowBubbleColor = m9307f2;
        flowBubbleDarkColor = m9307f3;
        EducationDismissBackground = dd0.m9307f(4291611852L);
        ErrorCardBackground = dd0.m9307f(4294958299L);
        AccentPurple = dd0.m9307f(4289502425L);
        HighlightPink = dd0.m9307f(4291128245L);
        SemanticsWarning = dd0.m9307f(4293548044L);
        Neutral600 = dd0.m9307f(4284833895L);
        UsageBarTrack = dd0.m9307f(4293254649L);
        CardBorder = dd0.m9307f(4293058276L);
        PlanCardHighlightBorder = dd0.m9307f(4292989691L);
        LinkBlue = dd0.m9307f(4281036543L);
        PlanPageBackground = dd0.m9307f(4294046193L);
        OverlayScrim = dd0.m9307f(2147483648L);
        SheetDragHandle = dd0.m9307f(4292927712L);
    }

    public static final long getAccentPurple() {
        return AccentPurple;
    }

    public static final long getBetaGreen() {
        return BetaGreen;
    }

    public static final long getBorderDark() {
        return BorderDark;
    }

    public static final long getBorderLight() {
        return BorderLight;
    }

    public static final long getBottomNavBarBackground() {
        return BottomNavBarBackground;
    }

    public static final long getCardBorder() {
        return CardBorder;
    }

    public static final long getDawn() {
        return Dawn;
    }

    public static final long getDeleteActionColor() {
        return DeleteActionColor;
    }

    public static final long getDividerGray() {
        return DividerGray;
    }

    public static final long getEducationDismissBackground() {
        return EducationDismissBackground;
    }

    public static final long getEmptyStateTextColor() {
        return EmptyStateTextColor;
    }

    public static final long getErrorCardBackground() {
        return ErrorCardBackground;
    }

    public static final long getFlowBubbleColor() {
        return flowBubbleColor;
    }

    public static final long getFlowBubbleDarkColor() {
        return flowBubbleDarkColor;
    }

    public static final long getHighlightPink() {
        return HighlightPink;
    }

    public static final long getIndicatorInactive() {
        return IndicatorInactive;
    }

    public static final long getLabelError() {
        return LabelError;
    }

    public static final long getLinkBlue() {
        return LinkBlue;
    }

    public static final long getLoadingIndicatorColor() {
        return LoadingIndicatorColor;
    }

    public static final long getLumen() {
        return Lumen;
    }

    public static final long getM3Gray() {
        return M3Gray;
    }

    public static final long getM3Pink() {
        return M3Pink;
    }

    public static final long getNeutral100() {
        return Neutral100;
    }

    public static final long getNeutral200() {
        return Neutral200;
    }

    public static final long getNeutral300() {
        return Neutral300;
    }

    public static final long getNeutral400() {
        return Neutral400;
    }

    public static final long getNeutral50() {
        return Neutral50;
    }

    public static final long getNeutral500() {
        return Neutral500;
    }

    public static final long getNeutral600() {
        return Neutral600;
    }

    public static final long getNeutral800() {
        return Neutral800;
    }

    public static final long getNeutral850() {
        return Neutral850;
    }

    public static final long getNeutral900() {
        return Neutral900;
    }

    public static final long getOnBoardingDarkTint() {
        return onBoardingDarkTint;
    }

    public static final long getOverlayScrim() {
        return OverlayScrim;
    }

    public static final long getPageNavigationBarBackground() {
        return PageNavigationBarBackground;
    }

    public static final long getPlanCardHighlightBorder() {
        return PlanCardHighlightBorder;
    }

    public static final long getPlanPageBackground() {
        return PlanPageBackground;
    }

    public static final long getPlayStoreReviewNudgeBackground() {
        return PlayStoreReviewNudgeBackground;
    }

    public static final long getPlayStoreReviewNudgeCream() {
        return PlayStoreReviewNudgeCream;
    }

    public static final long getPrimary200() {
        return Primary200;
    }

    public static final long getPrimary300() {
        return Primary300;
    }

    public static final long getPrimary400() {
        return Primary400;
    }

    public static final long getPrimary800() {
        return Primary800;
    }

    public static final long getProfileCardBackground() {
        return ProfileCardBackground;
    }

    public static final long getPulse() {
        return Pulse;
    }

    public static final long getSecondaryContainer() {
        return SecondaryContainer;
    }

    public static final long getSemanticsWarning() {
        return SemanticsWarning;
    }

    public static final long getSendButtonColor() {
        return SendButtonColor;
    }

    public static final long getSheetDragHandle() {
        return SheetDragHandle;
    }

    public static final long getShimmerBaseColor() {
        return ShimmerBaseColor;
    }

    public static final long getStatsGreen() {
        return StatsGreen;
    }

    public static final long getStatsOrange() {
        return StatsOrange;
    }

    public static final long getSuccessGreen() {
        return SuccessGreen;
    }

    public static final long getSurfaceContainerHigh() {
        return SurfaceContainerHigh;
    }

    public static final long getSurfaceLight() {
        return SurfaceLight;
    }

    public static final long getTiyHighlightOrange() {
        return TiyHighlightOrange;
    }

    public static final long getUsageBarTrack() {
        return UsageBarTrack;
    }

    public static final long getVast() {
        return Vast;
    }

    public static final long getVividPurple() {
        return vividPurple;
    }

    public static final long getWVividPurple() {
        return WVividPurple;
    }
}

// ===== FILE: com/wispr/design/DimenKt.java =====
package com.wispr.design;

import kotlin.Metadata;
import p000.cd4;
import p000.gd4;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0010\b\n\u0002\b1\"\u0017\u0010\u0001\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0017\u0010\n\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\u0004\"\u0017\u0010\f\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u0004\"\u0017\u0010\u000e\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0002\u001a\u0004\b\u000f\u0010\u0004\"\u0017\u0010\u0010\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0002\u001a\u0004\b\u0011\u0010\u0004\"\u0017\u0010\u0012\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0002\u001a\u0004\b\u0013\u0010\u0004\"\u0017\u0010\u0014\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0002\u001a\u0004\b\u0015\u0010\u0004\"\u0017\u0010\u0016\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0002\u001a\u0004\b\u0017\u0010\u0004\"\u0017\u0010\u0018\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0002\u001a\u0004\b\u0019\u0010\u0004\"\u0017\u0010\u001a\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0002\u001a\u0004\b\u001b\u0010\u0004\"\u0017\u0010\u001c\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0002\u001a\u0004\b\u001d\u0010\u0004\"\u0017\u0010\u001e\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0002\u001a\u0004\b\u001f\u0010\u0004\"\u0017\u0010 \u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b \u0010\u0002\u001a\u0004\b!\u0010\u0004\"\u0017\u0010\"\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\"\u0010\u0002\u001a\u0004\b#\u0010\u0004\"\u0017\u0010$\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b$\u0010\u0002\u001a\u0004\b%\u0010\u0004\"\u0017\u0010&\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b&\u0010\u0002\u001a\u0004\b'\u0010\u0004\"\u0017\u0010(\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b(\u0010\u0002\u001a\u0004\b)\u0010\u0004\"\u0017\u0010*\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b*\u0010\u0002\u001a\u0004\b+\u0010\u0004\"\u0017\u0010,\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b,\u0010\u0002\u001a\u0004\b-\u0010\u0004\"\u0017\u0010.\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b.\u0010\u0002\u001a\u0004\b/\u0010\u0004\"\u0017\u00100\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b0\u0010\u0002\u001a\u0004\b1\u0010\u0004\"\u0017\u00102\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b2\u0010\u0002\u001a\u0004\b3\u0010\u0004\"\u0017\u00104\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b4\u0010\u0002\u001a\u0004\b5\u0010\u0004\"\u0017\u00106\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b6\u0010\u0002\u001a\u0004\b7\u0010\u0004\"\u0017\u00108\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b8\u0010\u0002\u001a\u0004\b9\u0010\u0004\"\u0017\u0010:\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b:\u0010\u0002\u001a\u0004\b;\u0010\u0004\"\u0017\u0010<\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b<\u0010\u0002\u001a\u0004\b=\u0010\u0004\"\u0017\u0010>\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b>\u0010\u0002\u001a\u0004\b?\u0010\u0004\"\u0017\u0010@\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b@\u0010\u0002\u001a\u0004\bA\u0010\u0004\"\u0017\u0010B\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bB\u0010\u0002\u001a\u0004\bC\u0010\u0004\"\u0017\u0010D\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bD\u0010\u0002\u001a\u0004\bE\u0010\u0004\"\u0017\u0010F\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bF\u0010\u0002\u001a\u0004\bG\u0010\u0004\"\u0014\u0010I\u001a\u00020H8\u0006X\u0086T¢\u0006\u0006\n\u0004\bI\u0010J\"\u0017\u0010K\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bK\u0010\u0002\u001a\u0004\bL\u0010\u0004\"\u0017\u0010M\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bM\u0010\u0002\u001a\u0004\bN\u0010\u0004\"\u0017\u0010O\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bO\u0010\u0002\u001a\u0004\bP\u0010\u0004\"\u0017\u0010Q\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bQ\u0010\u0002\u001a\u0004\bR\u0010\u0004\"\u0017\u0010S\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bS\u0010\u0002\u001a\u0004\bT\u0010\u0004\"\u0017\u0010U\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bU\u0010\u0002\u001a\u0004\bV\u0010\u0004\"\u0017\u0010W\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bW\u0010\u0002\u001a\u0004\bX\u0010\u0004\"\u0017\u0010Y\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bY\u0010\u0002\u001a\u0004\bZ\u0010\u0004\"\u0017\u0010[\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b[\u0010\u0002\u001a\u0004\b\\\u0010\u0004\"\u0017\u0010]\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b]\u0010\u0002\u001a\u0004\b^\u0010\u0004\"\u0017\u0010_\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b_\u0010\u0002\u001a\u0004\b`\u0010\u0004\"\u0017\u0010a\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\ba\u0010\u0002\u001a\u0004\bb\u0010\u0004\"\u0017\u0010c\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bc\u0010\u0002\u001a\u0004\bd\u0010\u0004\"\u0017\u0010e\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\be\u0010\u0002\u001a\u0004\bf\u0010\u0004\"\u0017\u0010g\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bg\u0010\u0002\u001a\u0004\bh\u0010\u0004\"\u0017\u0010i\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bi\u0010\u0002\u001a\u0004\bj\u0010\u0004\"\u0017\u0010k\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bk\u0010\u0002\u001a\u0004\bl\u0010\u0004\"\u0017\u0010m\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bm\u0010\u0002\u001a\u0004\bn\u0010\u0004\"\u0017\u0010o\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bo\u0010\u0002\u001a\u0004\bp\u0010\u0004\"\u0017\u0010q\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bq\u0010\u0002\u001a\u0004\br\u0010\u0004\"\u0017\u0010s\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bs\u0010\u0002\u001a\u0004\bt\u0010\u0004\"\u0017\u0010u\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bu\u0010\u0002\u001a\u0004\bv\u0010\u0004\"\u0017\u0010w\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bw\u0010\u0002\u001a\u0004\bx\u0010\u0004¨\u0006y"}, m14736d2 = {"Lbf1;", "insightsCardHeight", "F", "getInsightsCardHeight", "()F", "Lcd4;", "actionCardContentPadding", "Lcd4;", "getActionCardContentPadding", "()Lcd4;", "flowBubbleHeight", "getFlowBubbleHeight", "flowBubbleMinimizedSize", "getFlowBubbleMinimizedSize", "buttonComponentHeight", "getButtonComponentHeight", "selectableComponentMinWidth", "getSelectableComponentMinWidth", "ghostSelectorDashLength", "getGhostSelectorDashLength", "flowBubbleElementSpacing", "getFlowBubbleElementSpacing", "flowBubbleInternalSpacing", "getFlowBubbleInternalSpacing", "flowBubbleWaveformHorizontalPadding", "getFlowBubbleWaveformHorizontalPadding", "flowBubbleWaveformVerticalPadding", "getFlowBubbleWaveformVerticalPadding", "flowBubblePttExtendedPadding", "getFlowBubblePttExtendedPadding", "flowBubbleIconPadding", "getFlowBubbleIconPadding", "flowBubbleEdgeMargin", "getFlowBubbleEdgeMargin", "flowBubbleShadowElevation", "getFlowBubbleShadowElevation", "flowBubbleShadowPadding", "getFlowBubbleShadowPadding", "flowBubblePttContainerWidth", "getFlowBubblePttContainerWidth", "flowBubblePopoWaveformContainerWidth", "getFlowBubblePopoWaveformContainerWidth", "flowBubblePttWaveformLeadingPadding", "getFlowBubblePttWaveformLeadingPadding", "flowBubblePttCancelSpacing", "getFlowBubblePttCancelSpacing", "wideFontTextWidth", "getWideFontTextWidth", "transcriptLogCardPillBorderWidth", "getTranscriptLogCardPillBorderWidth", "transcriptLogCardIconSizeMedium", "getTranscriptLogCardIconSizeMedium", "transcriptLogCardOverflowIconSize", "getTranscriptLogCardOverflowIconSize", "transcriptLogCardCopiedIconSize", "getTranscriptLogCardCopiedIconSize", "transcriptLogCardMenuMinWidth", "getTranscriptLogCardMenuMinWidth", "playStoreReviewNudgeCardWidth", "getPlayStoreReviewNudgeCardWidth", "playStoreReviewNudgeButtonWidth", "getPlayStoreReviewNudgeButtonWidth", "playStoreReviewNudgeButtonHeight", "getPlayStoreReviewNudgeButtonHeight", "playStoreReviewNudgeImageWidth", "getPlayStoreReviewNudgeImageWidth", "playStoreReviewNudgeImageHeight", "getPlayStoreReviewNudgeImageHeight", "playStoreReviewNudgeImageWidthCompact", "getPlayStoreReviewNudgeImageWidthCompact", "playStoreReviewNudgeImageHeightCompact", "getPlayStoreReviewNudgeImageHeightCompact", "", "playStoreReviewNudgeCompactScreenHeightDp", "I", "listItemHeight", "getListItemHeight", "navigationBarHeight", "getNavigationBarHeight", "scrollbarThickness", "getScrollbarThickness", "scrollbarMinThumbHeight", "getScrollbarMinThumbHeight", "languageSelectorEditModeBottomPadding", "getLanguageSelectorEditModeBottomPadding", "educationCardSubtitleHorizontalPadding", "getEducationCardSubtitleHorizontalPadding", "educationCardCompactWidthBreakpoint", "getEducationCardCompactWidthBreakpoint", "educationCardVideoSize", "getEducationCardVideoSize", "stepIndicatorWidth", "getStepIndicatorWidth", "stepIndicatorCornerRadius", "getStepIndicatorCornerRadius", "buttonCornerRadius", "getButtonCornerRadius", "smallButtonHeight", "getSmallButtonHeight", "appIconOverlapOffset", "getAppIconOverlapOffset", "appIconSize", "getAppIconSize", "appIconInnerSize", "getAppIconInnerSize", "bottomSheetTopPadding", "getBottomSheetTopPadding", "personalizationSubtitleWidth", "getPersonalizationSubtitleWidth", "styleCardPlaceholderHeight", "getStyleCardPlaceholderHeight", "highlightCircleVerticalOffset", "getHighlightCircleVerticalOffset", "accentButtonHeight", "getAccentButtonHeight", "planFeatureCheckSize", "getPlanFeatureCheckSize", "statsRowSeparatorSize", "getStatsRowSeparatorSize", "cardDismissIconSize", "getCardDismissIconSize", "design"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DimenKt {
    private static final float accentButtonHeight;
    private static final cd4 actionCardContentPadding;
    private static final float appIconInnerSize;
    private static final float appIconOverlapOffset;
    private static final float appIconSize;
    private static final float bottomSheetTopPadding;
    private static final float buttonComponentHeight;
    private static final float buttonCornerRadius;
    private static final float cardDismissIconSize;
    private static final float educationCardCompactWidthBreakpoint;
    private static final float educationCardSubtitleHorizontalPadding;
    private static final float educationCardVideoSize;
    private static final float flowBubbleEdgeMargin;
    private static final float flowBubbleElementSpacing;
    private static final float flowBubbleHeight;
    private static final float flowBubbleIconPadding;
    private static final float flowBubbleInternalSpacing;
    private static final float flowBubbleMinimizedSize;
    private static final float flowBubblePopoWaveformContainerWidth;
    private static final float flowBubblePttCancelSpacing;
    private static final float flowBubblePttContainerWidth;
    private static final float flowBubblePttExtendedPadding;
    private static final float flowBubblePttWaveformLeadingPadding;
    private static final float flowBubbleShadowElevation;
    private static final float flowBubbleShadowPadding;
    private static final float flowBubbleWaveformHorizontalPadding;
    private static final float flowBubbleWaveformVerticalPadding;
    private static final float ghostSelectorDashLength;
    private static final float highlightCircleVerticalOffset;
    private static final float insightsCardHeight = 224.0f;
    private static final float languageSelectorEditModeBottomPadding;
    private static final float listItemHeight;
    private static final float navigationBarHeight;
    private static final float personalizationSubtitleWidth;
    private static final float planFeatureCheckSize;
    private static final float playStoreReviewNudgeButtonHeight;
    private static final float playStoreReviewNudgeButtonWidth;
    private static final float playStoreReviewNudgeCardWidth;
    public static final int playStoreReviewNudgeCompactScreenHeightDp = 770;
    private static final float playStoreReviewNudgeImageHeight;
    private static final float playStoreReviewNudgeImageHeightCompact;
    private static final float playStoreReviewNudgeImageWidth;
    private static final float playStoreReviewNudgeImageWidthCompact;
    private static final float scrollbarMinThumbHeight;
    private static final float scrollbarThickness;
    private static final float selectableComponentMinWidth;
    private static final float smallButtonHeight;
    private static final float statsRowSeparatorSize;
    private static final float stepIndicatorCornerRadius;
    private static final float stepIndicatorWidth;
    private static final float styleCardPlaceholderHeight;
    private static final float transcriptLogCardCopiedIconSize;
    private static final float transcriptLogCardIconSizeMedium;
    private static final float transcriptLogCardMenuMinWidth;
    private static final float transcriptLogCardOverflowIconSize;
    private static final float transcriptLogCardPillBorderWidth;
    private static final float wideFontTextWidth;

    static {
        DpSize dpSize = DpSize.INSTANCE;
        float m22712getMediumD9Ej5fM = dpSize.m22712getMediumD9Ej5fM();
        float m22715getSmallD9Ej5fM = dpSize.m22715getSmallD9Ej5fM();
        actionCardContentPadding = new gd4(m22712getMediumD9Ej5fM, m22715getSmallD9Ej5fM, m22712getMediumD9Ej5fM, m22715getSmallD9Ej5fM);
        flowBubbleHeight = 56.0f;
        flowBubbleMinimizedSize = 36.0f;
        buttonComponentHeight = 54.0f;
        selectableComponentMinWidth = 220.0f;
        ghostSelectorDashLength = 6.0f;
        flowBubbleElementSpacing = 6.0f;
        flowBubbleInternalSpacing = 8.0f;
        flowBubbleWaveformHorizontalPadding = 20.0f;
        flowBubbleWaveformVerticalPadding = 12.0f;
        flowBubblePttExtendedPadding = 76.0f;
        flowBubbleIconPadding = 14.0f;
        flowBubbleEdgeMargin = 20.0f;
        flowBubbleShadowElevation = 2.0f;
        flowBubbleShadowPadding = 16.0f;
        flowBubblePttContainerWidth = 160.0f;
        flowBubblePopoWaveformContainerWidth = 106.0f;
        flowBubblePttWaveformLeadingPadding = 30.0f;
        flowBubblePttCancelSpacing = 5.0f;
        wideFontTextWidth = 280.0f;
        transcriptLogCardPillBorderWidth = 1.0f;
        transcriptLogCardIconSizeMedium = 20.0f;
        transcriptLogCardOverflowIconSize = 24.0f;
        transcriptLogCardCopiedIconSize = 16.0f;
        transcriptLogCardMenuMinWidth = 160.0f;
        playStoreReviewNudgeCardWidth = 318.0f;
        playStoreReviewNudgeButtonWidth = 270.0f;
        playStoreReviewNudgeButtonHeight = 52.0f;
        playStoreReviewNudgeImageWidth = 280.0f;
        playStoreReviewNudgeImageHeight = 200.0f;
        playStoreReviewNudgeImageWidthCompact = 180.0f;
        playStoreReviewNudgeImageHeightCompact = 130.0f;
        listItemHeight = 56.0f;
        navigationBarHeight = 80.0f;
        scrollbarThickness = 3.0f;
        scrollbarMinThumbHeight = 24.0f;
        languageSelectorEditModeBottomPadding = 80.0f;
        educationCardSubtitleHorizontalPadding = 18.0f;
        educationCardCompactWidthBreakpoint = 600.0f;
        educationCardVideoSize = 345.0f;
        stepIndicatorWidth = 20.0f;
        stepIndicatorCornerRadius = 10.0f;
        buttonCornerRadius = 6.0f;
        smallButtonHeight = 36.0f;
        appIconOverlapOffset = 38.0f;
        appIconSize = 50.0f;
        appIconInnerSize = 28.0f;
        bottomSheetTopPadding = 15.0f;
        personalizationSubtitleWidth = 311.0f;
        styleCardPlaceholderHeight = 112.0f;
        highlightCircleVerticalOffset = 5.0f;
        accentButtonHeight = 44.0f;
        planFeatureCheckSize = 20.0f;
        statsRowSeparatorSize = 3.0f;
        cardDismissIconSize = 20.0f;
    }

    public static final float getAccentButtonHeight() {
        return accentButtonHeight;
    }

    public static final cd4 getActionCardContentPadding() {
        return actionCardContentPadding;
    }

    public static final float getAppIconInnerSize() {
        return appIconInnerSize;
    }

    public static final float getAppIconOverlapOffset() {
        return appIconOverlapOffset;
    }

    public static final float getAppIconSize() {
        return appIconSize;
    }

    public static final float getBottomSheetTopPadding() {
        return bottomSheetTopPadding;
    }

    public static final float getButtonComponentHeight() {
        return buttonComponentHeight;
    }

    public static final float getButtonCornerRadius() {
        return buttonCornerRadius;
    }

    public static final float getCardDismissIconSize() {
        return cardDismissIconSize;
    }

    public static final float getEducationCardCompactWidthBreakpoint() {
        return educationCardCompactWidthBreakpoint;
    }

    public static final float getEducationCardSubtitleHorizontalPadding() {
        return educationCardSubtitleHorizontalPadding;
    }

    public static final float getEducationCardVideoSize() {
        return educationCardVideoSize;
    }

    public static final float getFlowBubbleEdgeMargin() {
        return flowBubbleEdgeMargin;
    }

    public static final float getFlowBubbleElementSpacing() {
        return flowBubbleElementSpacing;
    }

    public static final float getFlowBubbleHeight() {
        return flowBubbleHeight;
    }

    public static final float getFlowBubbleIconPadding() {
        return flowBubbleIconPadding;
    }

    public static final float getFlowBubbleInternalSpacing() {
        return flowBubbleInternalSpacing;
    }

    public static final float getFlowBubbleMinimizedSize() {
        return flowBubbleMinimizedSize;
    }

    public static final float getFlowBubblePopoWaveformContainerWidth() {
        return flowBubblePopoWaveformContainerWidth;
    }

    public static final float getFlowBubblePttCancelSpacing() {
        return flowBubblePttCancelSpacing;
    }

    public static final float getFlowBubblePttContainerWidth() {
        return flowBubblePttContainerWidth;
    }

    public static final float getFlowBubblePttExtendedPadding() {
        return flowBubblePttExtendedPadding;
    }

    public static final float getFlowBubblePttWaveformLeadingPadding() {
        return flowBubblePttWaveformLeadingPadding;
    }

    public static final float getFlowBubbleShadowElevation() {
        return flowBubbleShadowElevation;
    }

    public static final float getFlowBubbleShadowPadding() {
        return flowBubbleShadowPadding;
    }

    public static final float getFlowBubbleWaveformHorizontalPadding() {
        return flowBubbleWaveformHorizontalPadding;
    }

    public static final float getFlowBubbleWaveformVerticalPadding() {
        return flowBubbleWaveformVerticalPadding;
    }

    public static final float getGhostSelectorDashLength() {
        return ghostSelectorDashLength;
    }

    public static final float getHighlightCircleVerticalOffset() {
        return highlightCircleVerticalOffset;
    }

    public static final float getInsightsCardHeight() {
        return insightsCardHeight;
    }

    public static final float getLanguageSelectorEditModeBottomPadding() {
        return languageSelectorEditModeBottomPadding;
    }

    public static final float getListItemHeight() {
        return listItemHeight;
    }

    public static final float getNavigationBarHeight() {
        return navigationBarHeight;
    }

    public static final float getPersonalizationSubtitleWidth() {
        return personalizationSubtitleWidth;
    }

    public static final float getPlanFeatureCheckSize() {
        return planFeatureCheckSize;
    }

    public static final float getPlayStoreReviewNudgeButtonHeight() {
        return playStoreReviewNudgeButtonHeight;
    }

    public static final float getPlayStoreReviewNudgeButtonWidth() {
        return playStoreReviewNudgeButtonWidth;
    }

    public static final float getPlayStoreReviewNudgeCardWidth() {
        return playStoreReviewNudgeCardWidth;
    }

    public static final float getPlayStoreReviewNudgeImageHeight() {
        return playStoreReviewNudgeImageHeight;
    }

    public static final float getPlayStoreReviewNudgeImageHeightCompact() {
        return playStoreReviewNudgeImageHeightCompact;
    }

    public static final float getPlayStoreReviewNudgeImageWidth() {
        return playStoreReviewNudgeImageWidth;
    }

    public static final float getPlayStoreReviewNudgeImageWidthCompact() {
        return playStoreReviewNudgeImageWidthCompact;
    }

    public static final float getScrollbarMinThumbHeight() {
        return scrollbarMinThumbHeight;
    }

    public static final float getScrollbarThickness() {
        return scrollbarThickness;
    }

    public static final float getSelectableComponentMinWidth() {
        return selectableComponentMinWidth;
    }

    public static final float getSmallButtonHeight() {
        return smallButtonHeight;
    }

    public static final float getStatsRowSeparatorSize() {
        return statsRowSeparatorSize;
    }

    public static final float getStepIndicatorCornerRadius() {
        return stepIndicatorCornerRadius;
    }

    public static final float getStepIndicatorWidth() {
        return stepIndicatorWidth;
    }

    public static final float getStyleCardPlaceholderHeight() {
        return styleCardPlaceholderHeight;
    }

    public static final float getTranscriptLogCardCopiedIconSize() {
        return transcriptLogCardCopiedIconSize;
    }

    public static final float getTranscriptLogCardIconSizeMedium() {
        return transcriptLogCardIconSizeMedium;
    }

    public static final float getTranscriptLogCardMenuMinWidth() {
        return transcriptLogCardMenuMinWidth;
    }

    public static final float getTranscriptLogCardOverflowIconSize() {
        return transcriptLogCardOverflowIconSize;
    }

    public static final float getTranscriptLogCardPillBorderWidth() {
        return transcriptLogCardPillBorderWidth;
    }

    public static final float getWideFontTextWidth() {
        return wideFontTextWidth;
    }
}

// ===== FILE: com/wispr/design/DpSize.java =====
package com.wispr.design;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\b¨\u0006!"}, m14736d2 = {"Lcom/wispr/design/DpSize;", "", "<init>", "()V", "Lbf1;", "hairline", "F", "getHairline-D9Ej5fM", "()F", "xxSmall", "getXxSmall-D9Ej5fM", "extraSmall", "getExtraSmall-D9Ej5fM", "small", "getSmall-D9Ej5fM", "mediumSmall", "getMediumSmall-D9Ej5fM", "medium", "getMedium-D9Ej5fM", "mediumRounded", "getMediumRounded-D9Ej5fM", "large", "getLarge-D9Ej5fM", "largeRounded", "getLargeRounded-D9Ej5fM", "extraLarge", "getExtraLarge-D9Ej5fM", "xxLarge", "getXxLarge-D9Ej5fM", "xxxLarge", "getXxxLarge-D9Ej5fM", "huge", "getHuge-D9Ej5fM", "design"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DpSize {
    public static final int $stable = 0;
    public static final DpSize INSTANCE = new DpSize();
    private static final float hairline = 1.0f;
    private static final float xxSmall = 2.0f;
    private static final float extraSmall = 4.0f;
    private static final float small = 8.0f;
    private static final float mediumSmall = 12.0f;
    private static final float medium = 16.0f;
    private static final float mediumRounded = 14.0f;
    private static final float large = 24.0f;
    private static final float largeRounded = 22.5f;
    private static final float extraLarge = 32.0f;
    private static final float xxLarge = 40.0f;
    private static final float xxxLarge = 48.0f;
    private static final float huge = 64.0f;

    private DpSize() {
    }

    /* renamed from: getExtraLarge-D9Ej5fM, reason: not valid java name */
    public final float m22706getExtraLargeD9Ej5fM() {
        return extraLarge;
    }

    /* renamed from: getExtraSmall-D9Ej5fM, reason: not valid java name */
    public final float m22707getExtraSmallD9Ej5fM() {
        return extraSmall;
    }

    /* renamed from: getHairline-D9Ej5fM, reason: not valid java name */
    public final float m22708getHairlineD9Ej5fM() {
        return hairline;
    }

    /* renamed from: getHuge-D9Ej5fM, reason: not valid java name */
    public final float m22709getHugeD9Ej5fM() {
        return huge;
    }

    /* renamed from: getLarge-D9Ej5fM, reason: not valid java name */
    public final float m22710getLargeD9Ej5fM() {
        return large;
    }

    /* renamed from: getLargeRounded-D9Ej5fM, reason: not valid java name */
    public final float m22711getLargeRoundedD9Ej5fM() {
        return largeRounded;
    }

    /* renamed from: getMedium-D9Ej5fM, reason: not valid java name */
    public final float m22712getMediumD9Ej5fM() {
        return medium;
    }

    /* renamed from: getMediumRounded-D9Ej5fM, reason: not valid java name */
    public final float m22713getMediumRoundedD9Ej5fM() {
        return mediumRounded;
    }

    /* renamed from: getMediumSmall-D9Ej5fM, reason: not valid java name */
    public final float m22714getMediumSmallD9Ej5fM() {
        return mediumSmall;
    }

    /* renamed from: getSmall-D9Ej5fM, reason: not valid java name */
    public final float m22715getSmallD9Ej5fM() {
        return small;
    }

    /* renamed from: getXxLarge-D9Ej5fM, reason: not valid java name */
    public final float m22716getXxLargeD9Ej5fM() {
        return xxLarge;
    }

    /* renamed from: getXxSmall-D9Ej5fM, reason: not valid java name */
    public final float m22717getXxSmallD9Ej5fM() {
        return xxSmall;
    }

    /* renamed from: getXxxLarge-D9Ej5fM, reason: not valid java name */
    public final float m22718getXxxLargeD9Ej5fM() {
        return xxxLarge;
    }
}

// ===== FILE: com/wispr/design/FlowColors.java =====
package com.wispr.design;

import kotlin.Metadata;
import p000.dd0;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/design/FlowColors;", "", "<init>", "()V", "Lwk0;", "idleBubbleBackground", "J", "getIdleBubbleBackground-0d7_KjU", "()J", "defaultBubbleBackground", "getDefaultBubbleBackground-0d7_KjU", "disabledBubbleBackground", "getDisabledBubbleBackground-0d7_KjU", "initBorderColor", "getInitBorderColor-0d7_KjU", "initBackgroundColor", "getInitBackgroundColor-0d7_KjU", "tipBackgroundColor", "getTipBackgroundColor-0d7_KjU", "dictatingBorderColor", "getDictatingBorderColor-0d7_KjU", "errorColor", "getErrorColor-0d7_KjU", "defaultTipColor", "getDefaultTipColor-0d7_KjU", "design"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class FlowColors {
    public static final int $stable = 0;
    public static final FlowColors INSTANCE = new FlowColors();
    private static final long idleBubbleBackground = dd0.m9303d(857281825);
    private static final long defaultBubbleBackground = dd0.m9307f(3690987520L);
    private static final long disabledBubbleBackground = dd0.m9307f(2295978457L);
    private static final long initBorderColor = dd0.m9307f(4292071126L);
    private static final long initBackgroundColor = dd0.m9307f(2147483648L);
    private static final long tipBackgroundColor = dd0.m9307f(4279833889L);
    private static final long dictatingBorderColor = dd0.m9307f(4282991949L);
    private static final long errorColor = dd0.m9307f(3439263744L);
    private static final long defaultTipColor = dd0.m9307f(4294967295L);

    private FlowColors() {
    }

    /* renamed from: getDefaultBubbleBackground-0d7_KjU, reason: not valid java name */
    public final long m22719getDefaultBubbleBackground0d7_KjU() {
        return defaultBubbleBackground;
    }

    /* renamed from: getDefaultTipColor-0d7_KjU, reason: not valid java name */
    public final long m22720getDefaultTipColor0d7_KjU() {
        return defaultTipColor;
    }

    /* renamed from: getDictatingBorderColor-0d7_KjU, reason: not valid java name */
    public final long m22721getDictatingBorderColor0d7_KjU() {
        return dictatingBorderColor;
    }

    /* renamed from: getDisabledBubbleBackground-0d7_KjU, reason: not valid java name */
    public final long m22722getDisabledBubbleBackground0d7_KjU() {
        return disabledBubbleBackground;
    }

    /* renamed from: getErrorColor-0d7_KjU, reason: not valid java name */
    public final long m22723getErrorColor0d7_KjU() {
        return errorColor;
    }

    /* renamed from: getIdleBubbleBackground-0d7_KjU, reason: not valid java name */
    public final long m22724getIdleBubbleBackground0d7_KjU() {
        return idleBubbleBackground;
    }

    /* renamed from: getInitBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m22725getInitBackgroundColor0d7_KjU() {
        return initBackgroundColor;
    }

    /* renamed from: getInitBorderColor-0d7_KjU, reason: not valid java name */
    public final long m22726getInitBorderColor0d7_KjU() {
        return initBorderColor;
    }

    /* renamed from: getTipBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m22727getTipBackgroundColor0d7_KjU() {
        return tipBackgroundColor;
    }
}

// ===== FILE: com/wispr/design/ThemeKt.java =====
package com.wispr.design;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p001ui.platform.AbstractC0415g;
import io.sentry.android.core.AbstractC2691j0;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.dn3;
import p000.e95;
import p000.ec4;
import p000.f95;
import p000.fl0;
import p000.gl0;
import p000.gp0;
import p000.ky4;
import p000.ls2;
import p000.re0;
import p000.t05;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a1\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n\"\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\n\"\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010\"\u0017\u0010\u0013\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010\"\u0017\u0010\u0015\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010\"\u0017\u0010\u0017\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0018\u0010\u0010\"\u0017\u0010\u0019\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u001a\u0010\u0010¨\u0006\u001b"}, m14736d2 = {"", "darkTheme", "dynamicColor", "Lkotlin/Function0;", "", "content", "FlowAppTheme", "(ZZLkotlin/jvm/functions/Function2;Lyo0;II)V", "Lfl0;", "DarkColorScheme", "Lfl0;", "LightColorScheme", "Le95;", "defaultLargeRoundedCornerShape", "Le95;", "getDefaultLargeRoundedCornerShape", "()Le95;", "defaultMediumRoundedCornerShape", "getDefaultMediumRoundedCornerShape", "defaultRoundedCornerShape", "getDefaultRoundedCornerShape", "topRoundedShape", "getTopRoundedShape", "bottomRoundedShape", "getBottomRoundedShape", "pillShape", "getPillShape", "design"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ThemeKt {
    private static final fl0 DarkColorScheme = gl0.m11723d(ColorKt.getPrimary300(), 0, 0, 0, 0, ColorKt.getNeutral300(), 0, 0, 0, ColorKt.getPrimary300(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -546, 65535);
    private static final fl0 LightColorScheme = gl0.m11727h(ColorKt.getPrimary800(), 0, 0, 0, 0, ColorKt.getNeutral500(), 0, 0, 0, ColorKt.getNeutral900(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -546, 65535);
    private static final e95 bottomRoundedShape;
    private static final e95 defaultLargeRoundedCornerShape;
    private static final e95 defaultMediumRoundedCornerShape;
    private static final e95 defaultRoundedCornerShape;
    private static final e95 pillShape;
    private static final e95 topRoundedShape;

    static {
        DpSize dpSize = DpSize.INSTANCE;
        defaultLargeRoundedCornerShape = f95.m10457b(dpSize.m22711getLargeRoundedD9Ej5fM());
        defaultMediumRoundedCornerShape = f95.m10457b(dpSize.m22712getMediumD9Ej5fM());
        defaultRoundedCornerShape = f95.m10457b(dpSize.m22715getSmallD9Ej5fM());
        topRoundedShape = f95.m10458c(dpSize.m22711getLargeRoundedD9Ej5fM(), dpSize.m22711getLargeRoundedD9Ej5fM(), 0.0f, 0.0f);
        bottomRoundedShape = f95.m10458c(0.0f, 0.0f, dpSize.m22711getLargeRoundedD9Ej5fM(), dpSize.m22711getLargeRoundedD9Ej5fM());
        pillShape = f95.m10456a();
    }

    public static final void FlowAppTheme(boolean z, boolean z2, Function2<? super yo0, ? super Integer, Unit> function2, yo0 yo0Var, int i, int i2) {
        int i3;
        Function2<? super yo0, ? super Integer, Unit> function22;
        fl0 fl0Var;
        function2.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1089129752);
        if ((i & 6) == 0) {
            i3 = (((i2 & 1) == 0 && gp0Var.m11834g(z)) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= gp0Var.m11834g(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11836h(function2) ? y13.f42929j : 128;
        }
        int i5 = 1;
        if (gp0Var.m11817V(i3 & 1, (i3 & 147) != 146)) {
            gp0Var.m11823a0();
            if ((i & 1) == 0 || gp0Var.m11801C()) {
                if ((i2 & 1) != 0) {
                    z = ls2.m16242z(gp0Var);
                    i3 &= -15;
                }
                if (i4 != 0) {
                    z2 = true;
                }
            } else {
                gp0Var.m11820Y();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            }
            gp0Var.m11856r();
            if (z2) {
                gp0Var.m11831e0(-2081185596);
                Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
                try {
                    fl0Var = z ? re0.m18678q(context) : re0.m18679r(context);
                } catch (Resources.NotFoundException e) {
                    AbstractC2691j0.m13152p("FlowAppTheme", "Dynamic color unavailable, falling back to static scheme", e);
                    fl0Var = z ? DarkColorScheme : LightColorScheme;
                }
                gp0Var.m11854q(false);
            } else if (z) {
                gp0Var.m11831e0(1318353527);
                gp0Var.m11854q(false);
                fl0Var = DarkColorScheme;
            } else {
                gp0Var.m11831e0(1318354488);
                gp0Var.m11854q(false);
                fl0Var = LightColorScheme;
            }
            function22 = function2;
            dn3.m9563b(fl0Var, null, TypeKt.getFlowTypography(), function22, gp0Var, (i3 << 3) & 7168, 2);
        } else {
            function22 = function2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ky4 ky4Var = new ky4(i5);
            ky4Var.f29599e = z;
            ky4Var.f29600i = z2;
            ky4Var.f29597A = function22;
            ky4Var.f29601v = i;
            ky4Var.f29602w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ky4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowAppTheme$lambda$0(boolean z, boolean z2, Function2 function2, int i, int i2, yo0 yo0Var, int i3) {
        FlowAppTheme(z, z2, function2, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    public static final e95 getBottomRoundedShape() {
        return bottomRoundedShape;
    }

    public static final e95 getDefaultLargeRoundedCornerShape() {
        return defaultLargeRoundedCornerShape;
    }

    public static final e95 getDefaultMediumRoundedCornerShape() {
        return defaultMediumRoundedCornerShape;
    }

    public static final e95 getDefaultRoundedCornerShape() {
        return defaultRoundedCornerShape;
    }

    public static final e95 getPillShape() {
        return pillShape;
    }

    public static final e95 getTopRoundedShape() {
        return topRoundedShape;
    }
}

// ===== FILE: com/wispr/design/TypeKt.java =====
package com.wispr.design;

import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import com.revenuecat.purchases.p006ui.revenuecatui.helpers.ColorExtractionConstants;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import p000.C3775uz;
import p000.a22;
import p000.b22;
import p000.ba4;
import p000.c12;
import p000.c55;
import p000.c86;
import p000.ck5;
import p000.d46;
import p000.dd0;
import p000.dz0;
import p000.eh6;
import p000.ir5;
import p000.v12;
import p000.w12;
import p000.w66;
import p000.wh3;
import p000.x02;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b-\"\u0014\u0010\u0001\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0002\"\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\b\"\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\b\"\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\b\"\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\b\"\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\b\"\u0017\u0010\u001c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\b\"\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\b\"\u0017\u0010 \u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\b\"\u0017\u0010\"\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010\u000b\u001a\u0004\b#\u0010\r\"\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b%\u0010\b\"\u0017\u0010&\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b'\u0010\b\"\u0017\u0010(\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b)\u0010\b\"\u0017\u0010*\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u0006\u001a\u0004\b+\u0010\b\"\u0017\u0010,\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\u0006\u001a\u0004\b-\u0010\b\"\u0017\u0010.\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b/\u0010\b\"\u0017\u00100\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u0010\u0006\u001a\u0004\b1\u0010\b\"\u0017\u00102\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u0010\u0006\u001a\u0004\b3\u0010\b\"\u0017\u00104\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b5\u0010\b\"\u0017\u00106\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b6\u0010\u0006\u001a\u0004\b7\u0010\b\"\u0017\u00108\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b8\u0010\u0006\u001a\u0004\b9\u0010\b\"\u0017\u0010:\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010\u0006\u001a\u0004\b;\u0010\b\"\u0017\u0010=\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0017\u0010A\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bA\u0010\u0006\u001a\u0004\bB\u0010\b\"\u0017\u0010C\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\bD\u0010\b\"\u0017\u0010E\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bE\u0010\u0006\u001a\u0004\bF\u0010\b\"\u0017\u0010G\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bG\u0010\u0006\u001a\u0004\bH\u0010\b\"\u0017\u0010I\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bI\u0010\u0006\u001a\u0004\bJ\u0010\b\"\u0017\u0010K\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bK\u0010\u0006\u001a\u0004\bL\u0010\b\"\u0017\u0010M\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bM\u0010\u0006\u001a\u0004\bN\u0010\b\"\u0017\u0010O\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bO\u0010\u0006\u001a\u0004\bP\u0010\b\"\u0017\u0010Q\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010\u0006\u001a\u0004\bR\u0010\b\"\u0017\u0010S\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bS\u0010\u0006\u001a\u0004\bT\u0010\b\"\u0017\u0010U\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bU\u0010\u0006\u001a\u0004\bV\u0010\b\"\u0017\u0010W\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bW\u0010\u0006\u001a\u0004\bX\u0010\b\"\u0017\u0010Y\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bY\u0010\u0006\u001a\u0004\bZ\u0010\b\"\u0017\u0010[\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b[\u0010\u0006\u001a\u0004\b\\\u0010\b\"\u0017\u0010]\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b]\u0010\u0006\u001a\u0004\b^\u0010\b\"\u0017\u0010_\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b_\u0010\u0006\u001a\u0004\b`\u0010\b\"\u0017\u0010a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\ba\u0010\u0006\u001a\u0004\bb\u0010\b\"\u0017\u0010c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bc\u0010\u0006\u001a\u0004\bd\u0010\b\"\u0017\u0010e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\be\u0010\u0006\u001a\u0004\bf\u0010\b\"\u0017\u0010g\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bg\u0010\u0006\u001a\u0004\bh\u0010\b¨\u0006i"}, m14736d2 = {"Lx02;", "figTreeFontFamily", "Lx02;", "ebGaramond", "Lc86;", "h1MobileStyle", "Lc86;", "getH1MobileStyle", "()Lc86;", "Lir5;", "h1MobilePurpleStyle", "Lir5;", "getH1MobilePurpleStyle", "()Lir5;", "h2MobileStyle", "getH2MobileStyle", "smallTextStyle", "getSmallTextStyle", "pillLabelStyle", "getPillLabelStyle", "flowBubbleButtonLabelStyle", "getFlowBubbleButtonLabelStyle", "defaultTextStyle", "getDefaultTextStyle", "mediumTextStyle", "getMediumTextStyle", "largeTextStyle", "getLargeTextStyle", "largeBoldTextStyle", "getLargeBoldTextStyle", "extraLargeTextStyle", "getExtraLargeTextStyle", "extraExtraLargeTextStyle", "getExtraExtraLargeTextStyle", "defaultPurpleTextStyle", "getDefaultPurpleTextStyle", "dayHeaderStyle", "getDayHeaderStyle", "transcriptBodyStyle", "getTranscriptBodyStyle", "transcriptTimeStyle", "getTranscriptTimeStyle", "wordCountNumberStyle", "getWordCountNumberStyle", "wordCountNumberSmallStyle", "getWordCountNumberSmallStyle", "navBarLabelStyle", "getNavBarLabelStyle", "screenTitleStyle", "getScreenTitleStyle", "menuItemTitleStyle", "getMenuItemTitleStyle", "menuItemSubtitleStyle", "getMenuItemSubtitleStyle", "settingsSectionHeaderStyle", "getSettingsSectionHeaderStyle", "homeDateSectionHeaderStyle", "getHomeDateSectionHeaderStyle", "tiyRepInputTextFieldStyle", "getTiyRepInputTextFieldStyle", "Leh6;", "flowTypography", "Leh6;", "getFlowTypography", "()Leh6;", "fadedDefaultTextStyle", "getFadedDefaultTextStyle", "nudgeBodyStyle", "getNudgeBodyStyle", "nudgeButtonTextStyle", "getNudgeButtonTextStyle", "personalizationTitleStyle", "getPersonalizationTitleStyle", "buttonTextStyle", "getButtonTextStyle", "sheetActionTextStyle", "getSheetActionTextStyle", "educationCardTitleStyle", "getEducationCardTitleStyle", "educationCardSubtitleStyle", "getEducationCardSubtitleStyle", "accountProfileNameStyle", "getAccountProfileNameStyle", "wordLimitCardTitleStyle", "getWordLimitCardTitleStyle", "planCardHeadingStyle", "getPlanCardHeadingStyle", "planCardPriceStyle", "getPlanCardPriceStyle", "planCardLabelStyle", "getPlanCardLabelStyle", "planFeatureStyle", "getPlanFeatureStyle", "planFooterStyle", "getPlanFooterStyle", "accentButtonLabelStyle", "getAccentButtonLabelStyle", "statChipStyle", "getStatChipStyle", "linkTextStyle", "getLinkTextStyle", "compactPlanLabelStyle", "getCompactPlanLabelStyle", "overlaySheetTitleStyle", "getOverlaySheetTitleStyle", "design"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class TypeKt {
    private static final c86 accentButtonLabelStyle;
    private static final c86 accountProfileNameStyle;
    private static final c86 buttonTextStyle;
    private static final c86 compactPlanLabelStyle;
    private static final c86 dayHeaderStyle;
    private static final ir5 defaultPurpleTextStyle;
    private static final c86 defaultTextStyle;
    private static final x02 ebGaramond;
    private static final c86 educationCardSubtitleStyle;
    private static final c86 educationCardTitleStyle;
    private static final c86 extraExtraLargeTextStyle;
    private static final c86 extraLargeTextStyle;
    private static final c86 fadedDefaultTextStyle;
    private static final x02 figTreeFontFamily;
    private static final c86 flowBubbleButtonLabelStyle;
    private static final eh6 flowTypography;
    private static final ir5 h1MobilePurpleStyle;
    private static final c86 h1MobileStyle;
    private static final c86 h2MobileStyle;
    private static final c86 homeDateSectionHeaderStyle;
    private static final c86 largeBoldTextStyle;
    private static final c86 largeTextStyle;
    private static final c86 linkTextStyle;
    private static final c86 mediumTextStyle;
    private static final c86 menuItemSubtitleStyle;
    private static final c86 menuItemTitleStyle;
    private static final c86 navBarLabelStyle;
    private static final c86 nudgeBodyStyle;
    private static final c86 nudgeButtonTextStyle;
    private static final c86 overlaySheetTitleStyle;
    private static final c86 personalizationTitleStyle;
    private static final c86 pillLabelStyle;
    private static final c86 planCardHeadingStyle;
    private static final c86 planCardLabelStyle;
    private static final c86 planCardPriceStyle;
    private static final c86 planFeatureStyle;
    private static final c86 planFooterStyle;
    private static final c86 screenTitleStyle;
    private static final c86 settingsSectionHeaderStyle;
    private static final c86 sheetActionTextStyle;
    private static final c86 smallTextStyle;
    private static final c86 statChipStyle;
    private static final c86 tiyRepInputTextFieldStyle;
    private static final c86 transcriptBodyStyle;
    private static final c86 transcriptTimeStyle;
    private static final c86 wordCountNumberSmallStyle;
    private static final c86 wordCountNumberStyle;
    private static final c86 wordLimitCardTitleStyle;

    static {
        int i = C1803R.font.figtree_variable_font_wght;
        b22 b22Var = b22.f7392L;
        c55 c55Var = new c55(i, b22Var, 0, new a22(dz0.m9710V(RCHTTPStatusCodes.BAD_REQUEST)));
        int i2 = C1803R.font.figtree_variable_font_wght;
        b22 b22Var2 = b22.f7393M;
        c55 c55Var2 = new c55(i2, b22Var2, 0, new a22(dz0.m9710V(500)));
        int i3 = C1803R.font.figtree_variable_font_wght;
        b22 b22Var3 = b22.f7394N;
        c55 c55Var3 = new c55(i3, b22Var3, 0, new a22(dz0.m9710V(600)));
        int i4 = C1803R.font.figtree_variable_font_wght;
        b22 b22Var4 = b22.f7395O;
        List asList = Arrays.asList(c55Var, c55Var2, c55Var3, new c55(i4, b22Var4, 0, new a22(dz0.m9710V(ColorExtractionConstants.MAXIMUM_BRIGHTNESS_THRESHOLD))), new c55(C1803R.font.figtree_italic_variable_font_wght, b22Var, 1, new a22(dz0.m9710V(RCHTTPStatusCodes.BAD_REQUEST))), new c55(C1803R.font.figtree_italic_variable_font_wght, b22Var2, 1, new a22(dz0.m9710V(500))), new c55(C1803R.font.figtree_italic_variable_font_wght, b22Var3, 1, new a22(dz0.m9710V(600))), new c55(C1803R.font.figtree_italic_variable_font_wght, b22Var4, 1, new a22(dz0.m9710V(ColorExtractionConstants.MAXIMUM_BRIGHTNESS_THRESHOLD))));
        asList.getClass();
        c12 c12Var = new c12(asList);
        figTreeFontFamily = c12Var;
        List asList2 = Arrays.asList(dd0.m9309g(C1803R.font.eb_garamond_variable_font_wght, b22Var, 0), dd0.m9309g(C1803R.font.eb_garamond_italic_variable_font_wght, b22Var, 1));
        asList2.getClass();
        c12 c12Var2 = new c12(asList2);
        ebGaramond = c12Var2;
        h1MobileStyle = new c86(ColorKt.getNeutral800(), ba4.m2351j(20), b22Var2, c12Var, 0L, 0, 0, ba4.m2351j(24), 16646104);
        h1MobilePurpleStyle = new ir5(ColorKt.getWVividPurple(), 0L, b22Var2, v12.m19911a(0), (w12) null, c12Var, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65490);
        h2MobileStyle = new c86(ColorKt.getNeutral800(), ba4.m2351j(18), b22Var2, c12Var, 0L, 0, 0, ba4.m2351j(28), 16646104);
        c86 c86Var = new c86(ColorKt.getNeutral850(), ba4.m2351j(12), b22Var2, c12Var, 0L, 0, 0, ba4.m2351j(17), 16646104);
        smallTextStyle = c86Var;
        pillLabelStyle = new c86(ColorKt.getM3Gray(), ba4.m2351j(13), b22Var2, c12Var, 0L, 0, 0, ba4.m2351j(17), 16646104);
        flowBubbleButtonLabelStyle = c86.m2902a(c86Var, 0L, ba4.m2351j(14), b22Var2, null, 0L, 0L, null, 16777209);
        c86 c86Var2 = new c86(ColorKt.getNeutral850(), ba4.m2351j(16), b22Var2, c12Var, 0L, 0, 0, ba4.m2351j(24), 16646104);
        defaultTextStyle = c86Var2;
        mediumTextStyle = new c86(ColorKt.getNeutral850(), ba4.m2351j(20), b22Var2, c12Var, 0L, 0, 0, ba4.m2351j(28), 16646104);
        c86 c86Var3 = new c86(0L, ba4.m2351j(24), b22Var2, c12Var, ba4.m2351j(0), 0, 0, ba4.m2351j(32), 16645977);
        largeTextStyle = c86Var3;
        largeBoldTextStyle = c86.m2902a(c86Var3, 0L, 0L, b22Var4, null, 0L, 0L, null, 16777211);
        extraLargeTextStyle = new c86(ColorKt.getM3Gray(), ba4.m2351j(36), b22Var, c12Var2, 0L, 0, 0, ba4.m2351j(38), 16646104);
        extraExtraLargeTextStyle = new c86(ColorKt.getLumen(), ba4.m2351j(48), b22Var2, c12Var2, 0L, 0, 0, 0L, 16777176);
        defaultPurpleTextStyle = new ir5(ColorKt.getWVividPurple(), ba4.m2351j(16), b22Var2, v12.m19911a(0), (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65520);
        dayHeaderStyle = new c86(0L, ba4.m2351j(36), b22Var, c12Var2, ba4.m2351j(0), 0, 0, ba4.m2351j(42), 16645977);
        c86 c86Var4 = new c86(ColorKt.getNeutral800(), ba4.m2351j(18), b22Var2, c12Var, ba4.m2351j(0), 0, 0, ba4.m2351j(24), 16645976);
        transcriptBodyStyle = c86Var4;
        c86 c86Var5 = new c86(ColorKt.getNeutral200(), ba4.m2351j(14), b22Var2, c12Var, ba4.m2351j(0), 0, 0, ba4.m2351j(20), 16645976);
        transcriptTimeStyle = c86Var5;
        c86 c86Var6 = new c86(ColorKt.getBetaGreen(), ba4.m2351j(60), b22Var, c12Var2, ba4.m2351j(0), 0, 0, ba4.m2351j(57), 16645976);
        wordCountNumberStyle = c86Var6;
        wordCountNumberSmallStyle = c86.m2902a(c86Var6, 0L, ba4.m2351j(52), null, null, 0L, 0L, null, 16777213);
        navBarLabelStyle = new c86(0L, ba4.m2351j(12), b22Var2, c12Var, ba4.m2350i(0.5d), 0, 0, ba4.m2351j(16), 16645977);
        c86 c86Var7 = new c86(ColorKt.getVast(), ba4.m2351j(18), b22Var3, c12Var, 0L, 0, 0, ba4.m2351j(28), 16646104);
        screenTitleStyle = c86Var7;
        menuItemTitleStyle = new c86(ColorKt.getVast(), ba4.m2351j(16), b22Var3, c12Var, 0L, 0, 0, ba4.m2351j(24), 16646104);
        c86 c86Var8 = new c86(ColorKt.getNeutral500(), ba4.m2351j(15), b22Var2, c12Var, 0L, 0, 0, ba4.m2351j(20), 16646104);
        menuItemSubtitleStyle = c86Var8;
        settingsSectionHeaderStyle = new c86(ColorKt.getNeutral500(), ba4.m2351j(14), b22Var3, c12Var, ba4.m2350i(0.28d), 0, 0, ba4.m2351j(14), 16645976);
        homeDateSectionHeaderStyle = new c86(ColorKt.getNeutral500(), ba4.m2351j(16), b22Var3, c12Var, 0L, 0, 0, ba4.m2351j(24), 16646104);
        tiyRepInputTextFieldStyle = new c86(dd0.m9307f(4278190080L), ba4.m2351j(14), new b22(RCHTTPStatusCodes.BAD_REQUEST), c12Var, 0L, 0, 0, ba4.m2351j(21), 16646104);
        flowTypography = new eh6(c86Var2, 32255);
        fadedDefaultTextStyle = c86.m2902a(c86Var2, ColorKt.getNeutral500(), 0L, null, null, 0L, 0L, null, 16777214);
        nudgeBodyStyle = c86.m2902a(c86Var4, ColorKt.getVast(), ba4.m2351j(16), null, null, 0L, ba4.m2351j(24), null, 16613372);
        nudgeButtonTextStyle = c86.m2902a(c86Var4, 0L, ba4.m2351j(16), null, null, 0L, ba4.m2351j(24), null, 16613373);
        personalizationTitleStyle = new c86(ColorKt.getNeutral800(), ba4.m2351j(32), b22Var, c12Var2, 0L, 0, 0, ba4.m2351j(40), 16646104);
        buttonTextStyle = new c86(0L, ba4.m2351j(16), b22Var3, c12Var, 0L, 0, 0, ba4.m2351j(24), 16646105);
        sheetActionTextStyle = new c86(0L, ba4.m2351j(14), b22Var3, c12Var, 0L, 0, 0, ba4.m2351j(20), 16646105);
        c86 c86Var9 = new c86(ColorKt.getM3Gray(), ba4.m2351j(36), b22Var, c12Var2, 0L, 0, 0, ba4.m2351j(42), 16646104);
        educationCardTitleStyle = c86Var9;
        c86 c86Var10 = new c86(ColorKt.getM3Gray(), ba4.m2351j(16), b22Var2, c12Var, 0L, 0, 0, ba4.m2351j(24), 16646104);
        educationCardSubtitleStyle = c86Var10;
        accountProfileNameStyle = c86.m2902a(c86Var7, ColorKt.getNeutral800(), 0L, null, null, 0L, ba4.m2351j(28), null, 16646142);
        wordLimitCardTitleStyle = c86.m2902a(c86Var10, 0L, 0L, b22Var4, null, 0L, 0L, null, 16777211);
        planCardHeadingStyle = new c86(ColorKt.getNeutral800(), ba4.m2351j(28), b22Var3, c12Var, 0L, 0, 0, ba4.m2351j(34), 16646104);
        planCardPriceStyle = new c86(ColorKt.getNeutral600(), ba4.m2351j(20), b22Var3, c12Var, 0L, 0, 0, ba4.m2351j(28), 16646104);
        planCardLabelStyle = c86.m2902a(c86Var2, ColorKt.getNeutral800(), 0L, b22Var3, null, 0L, 0L, null, 16777210);
        planFeatureStyle = c86.m2902a(c86Var8, ColorKt.getNeutral600(), 0L, null, null, 0L, 0L, null, 16777214);
        planFooterStyle = c86.m2902a(c86Var8, ColorKt.getVast(), 0L, null, null, 0L, 0L, null, 16777214);
        accentButtonLabelStyle = c86.m2902a(c86Var8, ColorKt.getVast(), 0L, b22Var3, null, 0L, 0L, null, 16777210);
        statChipStyle = c86.m2902a(c86Var5, ColorKt.getM3Gray(), 0L, b22Var3, null, 0L, 0L, null, 16777210);
        linkTextStyle = c86.m2902a(c86Var2, ColorKt.getVividPurple(), 0L, b22Var3, null, 0L, 0L, null, 16777210);
        compactPlanLabelStyle = c86.m2902a(c86Var, 0L, 0L, b22Var3, null, 0L, ba4.m2351j(16), null, 16646139);
        overlaySheetTitleStyle = c86.m2902a(c86Var9, 0L, 0L, null, null, 0L, 0L, null, 16744447);
    }

    public static final c86 getAccentButtonLabelStyle() {
        return accentButtonLabelStyle;
    }

    public static final c86 getAccountProfileNameStyle() {
        return accountProfileNameStyle;
    }

    public static final c86 getButtonTextStyle() {
        return buttonTextStyle;
    }

    public static final c86 getCompactPlanLabelStyle() {
        return compactPlanLabelStyle;
    }

    public static final c86 getDayHeaderStyle() {
        return dayHeaderStyle;
    }

    public static final ir5 getDefaultPurpleTextStyle() {
        return defaultPurpleTextStyle;
    }

    public static final c86 getDefaultTextStyle() {
        return defaultTextStyle;
    }

    public static final c86 getEducationCardSubtitleStyle() {
        return educationCardSubtitleStyle;
    }

    public static final c86 getEducationCardTitleStyle() {
        return educationCardTitleStyle;
    }

    public static final c86 getExtraExtraLargeTextStyle() {
        return extraExtraLargeTextStyle;
    }

    public static final c86 getExtraLargeTextStyle() {
        return extraLargeTextStyle;
    }

    public static final c86 getFadedDefaultTextStyle() {
        return fadedDefaultTextStyle;
    }

    public static final c86 getFlowBubbleButtonLabelStyle() {
        return flowBubbleButtonLabelStyle;
    }

    public static final eh6 getFlowTypography() {
        return flowTypography;
    }

    public static final ir5 getH1MobilePurpleStyle() {
        return h1MobilePurpleStyle;
    }

    public static final c86 getH1MobileStyle() {
        return h1MobileStyle;
    }

    public static final c86 getH2MobileStyle() {
        return h2MobileStyle;
    }

    public static final c86 getHomeDateSectionHeaderStyle() {
        return homeDateSectionHeaderStyle;
    }

    public static final c86 getLargeBoldTextStyle() {
        return largeBoldTextStyle;
    }

    public static final c86 getLargeTextStyle() {
        return largeTextStyle;
    }

    public static final c86 getLinkTextStyle() {
        return linkTextStyle;
    }

    public static final c86 getMediumTextStyle() {
        return mediumTextStyle;
    }

    public static final c86 getMenuItemSubtitleStyle() {
        return menuItemSubtitleStyle;
    }

    public static final c86 getMenuItemTitleStyle() {
        return menuItemTitleStyle;
    }

    public static final c86 getNavBarLabelStyle() {
        return navBarLabelStyle;
    }

    public static final c86 getNudgeBodyStyle() {
        return nudgeBodyStyle;
    }

    public static final c86 getNudgeButtonTextStyle() {
        return nudgeButtonTextStyle;
    }

    public static final c86 getOverlaySheetTitleStyle() {
        return overlaySheetTitleStyle;
    }

    public static final c86 getPersonalizationTitleStyle() {
        return personalizationTitleStyle;
    }

    public static final c86 getPillLabelStyle() {
        return pillLabelStyle;
    }

    public static final c86 getPlanCardHeadingStyle() {
        return planCardHeadingStyle;
    }

    public static final c86 getPlanCardLabelStyle() {
        return planCardLabelStyle;
    }

    public static final c86 getPlanCardPriceStyle() {
        return planCardPriceStyle;
    }

    public static final c86 getPlanFeatureStyle() {
        return planFeatureStyle;
    }

    public static final c86 getPlanFooterStyle() {
        return planFooterStyle;
    }

    public static final c86 getScreenTitleStyle() {
        return screenTitleStyle;
    }

    public static final c86 getSettingsSectionHeaderStyle() {
        return settingsSectionHeaderStyle;
    }

    public static final c86 getSheetActionTextStyle() {
        return sheetActionTextStyle;
    }

    public static final c86 getSmallTextStyle() {
        return smallTextStyle;
    }

    public static final c86 getStatChipStyle() {
        return statChipStyle;
    }

    public static final c86 getTiyRepInputTextFieldStyle() {
        return tiyRepInputTextFieldStyle;
    }

    public static final c86 getTranscriptBodyStyle() {
        return transcriptBodyStyle;
    }

    public static final c86 getTranscriptTimeStyle() {
        return transcriptTimeStyle;
    }

    public static final c86 getWordCountNumberSmallStyle() {
        return wordCountNumberSmallStyle;
    }

    public static final c86 getWordCountNumberStyle() {
        return wordCountNumberStyle;
    }

    public static final c86 getWordLimitCardTitleStyle() {
        return wordLimitCardTitleStyle;
    }
}
