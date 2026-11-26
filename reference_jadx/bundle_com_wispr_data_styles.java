
// ===== FILE: com/wispr/data/styles/AppCategorizer.java =====
package com.wispr.data.styles;

import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.C3328d;
import kotlin.text.StringsKt;
import p000.C3916yp;

@Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\r\b\u0007\u001a\u0002\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u001a\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u001c\u0010\n\u001a\u00020\u000b*\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0002Ê\u0001\u0002\b\u0010¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/data/styles/AppCategorizer;", "", "<init>", "()V", "Ljavax/inject/Inject;", "categorize", "Lcom/wispr/data/styles/StyleCategory;", "packageName", "", "browserHost", "matchesAny", "", "hosts", "", "Companion", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AppCategorizer {
    private static final Set<String> EMAIL_PACKAGES = C3916yp.m21332P(new String[]{"com.google.android.gm", "com.microsoft.office.outlook", "com.microsoft.outlook.lite", "com.yahoo.mobile.client.android.mail", "com.yahoo.mobile.client.android.mail.att", "com.aol.mobile.aolapp", "com.aol.mobile.aolmail", "ch.protonmail.android", "com.protonmail.android", "de.tutao.tutanota", "com.gmx.mobile.android.mail", "com.mail.mobile.android.mail", "ru.yandex.mail", "com.zoho.mail", "com.fsck.k9", "net.thunderbird.android", "me.bluemail.mail", "io.bluemail.mail", "com.superhuman.mail", "com.readdle.smartemailapp", "com.readdle.spark", "com.boxer.email", "com.ninefolders.hd2", "com.spike.app", "com.edisonmail.android", "com.android.email", "com.samsung.android.email.provider", "com.miui.email", "com.coloros.email", "com.heytap.email", "com.huawei.email", "com.htc.android.mail", "com.lge.email", "com.sonyericsson.email", "com.asus.email"});
    private static final Set<String> WORK_PACKAGES = C3916yp.m21332P(new String[]{"com.Slack", "com.microsoft.teams", "com.google.android.apps.dynamite", "com.google.android.apps.meetings", "us.zoom.videomeetings", "com.cisco.webex.meetings", "com.cisco.wx2.android", "com.facebook.workplace", "com.tencent.weworkdg", "com.alibaba.android.rimet", "com.larksuite.suite", "com.bytedance.ee.lark", "com.flock.flock", "chat.rocket.android", "com.mattermost.rn", "com.zoho.cliq", "com.glip.mobile", "ringcentral.android", "com.linkedin.android", "com.linkedin.lite", "com.linkedin.recruiter", "com.linkedin.android.learning", "com.atlassian.android.jira.core", "com.atlassian.confluence.server", "com.atlassian.android.bitbucket", "com.atlassian.trello", "com.notion.id", "com.asana.app", "com.monday.android", "com.clickup.clickup", "com.basecamp.bc3", "com.airtable.app", "com.smartsheet.smartsheet", "com.figma.figma", "com.miro.app", "com.salesforce.chatter", "com.salesforce.android", "com.zoho.crm", "com.zoho.workdrive", "com.zoho.notebook", "com.zoho.workplace.app", "com.hubspot.android", "com.intercom.android", "com.front.front", "com.zendesk.android", "com.servicenow.app", "com.google.android.apps.docs", "com.google.android.apps.docs.editors.docs", "com.google.android.apps.docs.editors.sheets", "com.google.android.apps.docs.editors.slides", "com.microsoft.skydrive", "com.microsoft.office.officehubrow", "com.microsoft.office.word", "com.microsoft.office.excel", "com.microsoft.office.powerpoint", "com.microsoft.office.onenote", "com.dropbox.android", "com.box.android", "com.github.android", "com.gitlab.gitlab"});
    private static final Set<String> PERSONAL_PACKAGES = C3916yp.m21332P(new String[]{"com.whatsapp", "com.whatsapp.w4b", "org.telegram.messenger", "org.telegram.messenger.web", "org.telegram.plus", "org.thoughtcrime.securesms", "org.thoughtcrime.securesms.beta", "com.facebook.orca", "com.facebook.mlite", "com.discord", "com.viber.voip", "com.skype.raider", "com.skype.m2", "com.imo.android.imoim", "com.imo.android.imoimbeta", "jp.naver.line.android", "com.kakao.talk", "com.tencent.mm", "com.tencent.mobileqq", "com.tencent.mobileqqi", "com.google.android.apps.messaging", "com.samsung.android.messaging", "com.android.mms", "com.huawei.message", "com.miui.smshelper", "com.google.android.apps.tachyon", "com.instagram.android", "com.instagram.lite", "com.snapchat.android", "com.facebook.katana", "com.facebook.lite", "com.twitter.android", "com.zhiliaoapp.musically", "com.zhiliaoapp.musically.go", "com.ss.android.ugc.tiktok", "com.ss.android.ugc.trill", "com.reddit.frontpage", "com.pinterest", "com.threads.app", "com.bereal.ft", "com.tumblr", "com.zhiliaoapp.musically.lite", "com.bsb.hike", "in.mohalla.sharechat", "in.mohalla.video", "com.next.innovation.takatak", "com.tinder", "co.hinge.app", "com.bumble.app", "com.match.android.matchmobile", "com.okcupid.okcupid", "com.grindrapp.android", "com.muzz.muzz", "com.pof.android", "com.coffeemeetsbagel.app", "com.shaadi.android", "com.bharatmatrimony", "com.jeevansathi.android"});
    private static final Set<String> PERSONAL_WEB_HOSTS = C3916yp.m21332P(new String[]{"web.whatsapp.com", "whatsapp.com", "web.telegram.org", "telegram.org", "t.me", "discord.com", "discordapp.com", "messenger.com", "m.me", "instagram.com", "snapchat.com", "twitter.com", "x.com", "mobile.twitter.com", "facebook.com", "m.facebook.com", "tiktok.com", "vm.tiktok.com", "reddit.com", "old.reddit.com", "new.reddit.com", "pinterest.com", "threads.net", "tumblr.com", "viber.com", "line.me", "wechat.com", "signal.org", "skype.com", "imo.im", "tinder.com", "hinge.co", "bumble.com", "match.com", "okcupid.com", "grindr.com", "muzz.com", "shaadi.com", "bharatmatrimony.com", "jeevansathi.com", "sharechat.com", "moj.app"});
    private static final Set<String> WORK_WEB_HOSTS = C3916yp.m21332P(new String[]{"slack.com", "teams.microsoft.com", "teams.live.com", "linkedin.com", "chat.google.com", "meet.google.com", "zoom.us", "webex.com", "atlassian.net", "jira.atlassian.com", "confluence.atlassian.com", "bitbucket.org", "trello.com", "notion.so", "notion.com", "asana.com", "monday.com", "clickup.com", "basecamp.com", "airtable.com", "smartsheet.com", "figma.com", "miro.com", "salesforce.com", "lightning.force.com", "zoho.com", "hubspot.com", "intercom.com", "frontapp.com", "front.com", "zendesk.com", "servicenow.com", "github.com", "gitlab.com", "docs.google.com", "drive.google.com", "sheets.google.com", "slides.google.com", "office.com", "office365.com", "sharepoint.com", "onedrive.live.com", "dropbox.com", "box.com", "app.box.com", "workplace.com", "workplace.fb.com"});
    private static final Set<String> EMAIL_WEB_HOSTS = C3916yp.m21332P(new String[]{"mail.google.com", "gmail.com", "outlook.live.com", "outlook.office.com", "outlook.office365.com", "outlook.com", "mail.yahoo.com", "mail.aol.com", "mail.proton.me", "proton.me", "protonmail.com", "tutanota.com", "mail.tutanota.com", "mail.zoho.com", "gmx.com", "gmx.net", "mail.com", "mail.icloud.com", "icloud.com", "mail.yandex.com", "mail.yandex.ru", "fastmail.com", "rediffmail.com"});

    private final boolean matchesAny(String str, Set<String> set) {
        if (str == null) {
            return false;
        }
        if (!set.contains(str)) {
            Set<String> set2 = set;
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                return false;
            }
            Iterator<T> it = set2.iterator();
            while (it.hasNext()) {
                if (C3328d.m15206m(str, "." + ((String) it.next()), false)) {
                }
            }
            return false;
        }
        return true;
    }

    public final StyleCategory categorize(String packageName, String browserHost) {
        String str = null;
        if (packageName == null || StringsKt.m15169N(packageName)) {
            packageName = null;
        }
        if (browserHost != null) {
            String lowerCase = browserHost.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            String m15173R = StringsKt.m15173R(lowerCase, "www.");
            if (!StringsKt.m15169N(m15173R)) {
                str = m15173R;
            }
        }
        return (CollectionsKt.m14751H(packageName, PERSONAL_PACKAGES) || matchesAny(str, PERSONAL_WEB_HOSTS)) ? StyleCategory.PERSONAL : (CollectionsKt.m14751H(packageName, EMAIL_PACKAGES) || matchesAny(str, EMAIL_WEB_HOSTS)) ? StyleCategory.EMAIL : (CollectionsKt.m14751H(packageName, WORK_PACKAGES) || matchesAny(str, WORK_WEB_HOSTS)) ? StyleCategory.WORK : StyleCategory.OTHER;
    }

    public final StyleCategory categorize(String packageName) {
        return categorize(packageName, null);
    }
}

// ===== FILE: com/wispr/data/styles/AppCategorizer_Factory.java =====
package com.wispr.data.styles;

import p000.xw4;

/* loaded from: classes2.dex */
public final class AppCategorizer_Factory implements xw4 {

    public static final class InstanceHolder {
        static final AppCategorizer_Factory INSTANCE = new AppCategorizer_Factory();

        private InstanceHolder() {
        }
    }

    public static AppCategorizer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AppCategorizer newInstance() {
        return new AppCategorizer();
    }

    @Override // p000.yw4
    public AppCategorizer get() {
        return newInstance();
    }
}

// ===== FILE: com/wispr/data/styles/CompletionSyncAction.java =====
package com.wispr.data.styles;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/data/styles/CompletionSyncAction;", "", "<init>", "(Ljava/lang/String;I)V", "None", "AdoptServer", "PushLocal", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class CompletionSyncAction {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ CompletionSyncAction[] $VALUES;
    public static final CompletionSyncAction None = new CompletionSyncAction("None", 0);
    public static final CompletionSyncAction AdoptServer = new CompletionSyncAction("AdoptServer", 1);
    public static final CompletionSyncAction PushLocal = new CompletionSyncAction("PushLocal", 2);

    private static final /* synthetic */ CompletionSyncAction[] $values() {
        return new CompletionSyncAction[]{None, AdoptServer, PushLocal};
    }

    static {
        CompletionSyncAction[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private CompletionSyncAction(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static CompletionSyncAction valueOf(String str) {
        return (CompletionSyncAction) Enum.valueOf(CompletionSyncAction.class, str);
    }

    public static CompletionSyncAction[] values() {
        return (CompletionSyncAction[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/data/styles/StyleCategory.java =====
package com.wispr.data.styles;

import com.wispr.analytics.CustomerIoInteractor;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C3246b;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B7\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/data/styles/StyleCategory;", "", "displayName", "", "tabLabel", "apiFieldName", "availableStyles", "", "Lcom/wispr/data/styles/WritingStyle;", "defaultStyle", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/wispr/data/styles/WritingStyle;)V", "getDisplayName", "()Ljava/lang/String;", "getTabLabel", "getApiFieldName", "getAvailableStyles", "()Ljava/util/List;", "getDefaultStyle", "()Lcom/wispr/data/styles/WritingStyle;", "PERSONAL", "WORK", "EMAIL", "OTHER", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class StyleCategory {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ StyleCategory[] $VALUES;
    public static final StyleCategory EMAIL;
    public static final StyleCategory OTHER;
    public static final StyleCategory PERSONAL;
    public static final StyleCategory WORK;
    private final String apiFieldName;
    private final List<WritingStyle> availableStyles;
    private final WritingStyle defaultStyle;
    private final String displayName;
    private final String tabLabel;

    private static final /* synthetic */ StyleCategory[] $values() {
        return new StyleCategory[]{PERSONAL, WORK, EMAIL, OTHER};
    }

    static {
        WritingStyle writingStyle = WritingStyle.FORMAL;
        WritingStyle writingStyle2 = WritingStyle.CASUAL;
        PERSONAL = new StyleCategory("PERSONAL", 0, "Personal messages", "Personal", "personal", C3246b.m14801j(writingStyle, writingStyle2, WritingStyle.VERY_CASUAL), writingStyle2);
        WritingStyle writingStyle3 = WritingStyle.EXCITED;
        WORK = new StyleCategory("WORK", 1, "Work messages", "Work", "work", C3246b.m14801j(writingStyle, writingStyle2, writingStyle3), writingStyle);
        EMAIL = new StyleCategory("EMAIL", 2, "Email", "Email", CustomerIoInteractor.TRAIT_EMAIL, C3246b.m14801j(writingStyle, writingStyle2, writingStyle3), writingStyle);
        OTHER = new StyleCategory("OTHER", 3, "Other", "Other", "other", C3246b.m14801j(writingStyle, writingStyle2, writingStyle3), writingStyle);
        StyleCategory[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private StyleCategory(String str, int i, String str2, String str3, String str4, List list, WritingStyle writingStyle) {
        this.displayName = str2;
        this.tabLabel = str3;
        this.apiFieldName = str4;
        this.availableStyles = list;
        this.defaultStyle = writingStyle;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static StyleCategory valueOf(String str) {
        return (StyleCategory) Enum.valueOf(StyleCategory.class, str);
    }

    public static StyleCategory[] values() {
        return (StyleCategory[]) $VALUES.clone();
    }

    public final String getApiFieldName() {
        return this.apiFieldName;
    }

    public final List<WritingStyle> getAvailableStyles() {
        return this.availableStyles;
    }

    public final WritingStyle getDefaultStyle() {
        return this.defaultStyle;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getTabLabel() {
        return this.tabLabel;
    }
}

// ===== FILE: com/wispr/data/styles/StyleCompletionSyncKt.java =====
package com.wispr.data.styles;

import com.squareup.moshi.JsonAdapter;
import com.wispr.data.sync.SyncResources;
import com.wispr.flow.openapi.models.PersonalizationStyles;
import java.util.Map;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import p000.u55;

@Metadata(m14735d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0002\u0010\u0005\u001a\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0000\u001a%\u0010\n\u001a\u0004\u0018\u00010\u00032\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH\u0000¢\u0006\u0002\u0010\u000e\u001a9\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00102\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0000¢\u0006\u0002\u0010\u0014\"\u000e\u0010\u0015\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m14736d2 = {"resolveCompletionSync", "Lcom/wispr/data/styles/CompletionSyncAction;", "isLocalCompleted", "", "isServerCompleted", "(ZLjava/lang/Boolean;)Lcom/wispr/data/styles/CompletionSyncAction;", "shouldSyncAfterCheck", "serverMarker", "", "storedMarker", "readServerCompletion", SyncResources.PREFERENCES, "", "", "(Ljava/util/Map;)Ljava/lang/Boolean;", "parsePersonalizationStyles", "Lkotlin/Result;", "Lcom/wispr/flow/openapi/models/PersonalizationStyles;", "adapter", "Lcom/squareup/moshi/JsonAdapter;", "(Ljava/util/Map;Lcom/squareup/moshi/JsonAdapter;)Ljava/lang/Object;", "PERSONALIZATION_ONBOARDING_COMPLETED_KEY", "PERSONALIZATION_STYLES_KEY", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class StyleCompletionSyncKt {
    private static final String PERSONALIZATION_ONBOARDING_COMPLETED_KEY = "personalizationOnboardingCompleted";
    private static final String PERSONALIZATION_STYLES_KEY = "personalization_styles";

    public static final Object parsePersonalizationStyles(Map<String, ? extends Object> map, JsonAdapter<PersonalizationStyles> jsonAdapter) {
        map.getClass();
        jsonAdapter.getClass();
        Object obj = map.get(PERSONALIZATION_STYLES_KEY);
        if (obj == null) {
            u55 u55Var = Result.f27295e;
            return null;
        }
        try {
            u55 u55Var2 = Result.f27295e;
            return jsonAdapter.fromJsonValue(obj);
        } catch (Throwable th) {
            u55 u55Var3 = Result.f27295e;
            return AbstractC3244b.m14747a(th);
        }
    }

    public static final Boolean readServerCompletion(Map<String, ? extends Object> map) {
        map.getClass();
        Object obj = map.get(PERSONALIZATION_ONBOARDING_COMPLETED_KEY);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }

    public static final CompletionSyncAction resolveCompletionSync(boolean z, Boolean bool) {
        Boolean bool2 = Boolean.TRUE;
        return (!Intrinsics.m14858c(bool, bool2) || z) ? (Intrinsics.m14858c(bool, bool2) || !z) ? CompletionSyncAction.None : CompletionSyncAction.PushLocal : CompletionSyncAction.AdoptServer;
    }

    public static final boolean shouldSyncAfterCheck(String str, String str2) {
        str.getClass();
        return !Intrinsics.m14858c(str, str2);
    }
}

// ===== FILE: com/wispr/data/styles/StyleDao$upsertIfNotPending$1.java =====
package com.wispr.data.styles;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.styles.StyleDao", m19201f = "StyleDao.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_LITHUANIAN_VALUE, 39}, m19203m = "upsertIfNotPending$suspendImpl", m19204v = 2)
/* loaded from: classes2.dex */
public final class StyleDao$upsertIfNotPending$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StyleDao this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleDao$upsertIfNotPending$1(StyleDao styleDao, nv0<? super StyleDao$upsertIfNotPending$1> nv0Var) {
        super(nv0Var);
        this.this$0 = styleDao;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return StyleDao.upsertIfNotPending$suspendImpl(this.this$0, null, this);
    }
}

// ===== FILE: com/wispr/data/styles/StyleDao.java =====
package com.wispr.data.styles;

import com.wispr.p010ui.dashboard.DashboardContractKt;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.Flow;
import p000.nv0;
import p000.ra0;

@Metadata(m14735d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH§@¢\u0006\u0004\b\u000e\u0010\bJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0004H§@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0004H\u0097@¢\u0006\u0004\b\u0013\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0004H§@¢\u0006\u0004\b\u0014\u0010\u0012J(\u0010\u0018\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H§@¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001a\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH§@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0010H§@¢\u0006\u0004\b\u001c\u0010\b¨\u0006\u001dÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/data/styles/StyleDao;", "", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/wispr/data/styles/StyleEntity;", "observeAll", "()Lkotlinx/coroutines/flow/Flow;", "getAll", "(Lnv0;)Ljava/lang/Object;", "", "category", "getByCategory", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "", "pendingSyncCount", "entity", "", "insertOrReplace", "(Lcom/wispr/data/styles/StyleEntity;Lnv0;)Ljava/lang/Object;", "upsertIfNotPending", "insertIfAbsent", DashboardContractKt.TAB_STYLE, "", "modifiedAt", "updateIfNotPending", "(Ljava/lang/String;Ljava/lang/String;JLnv0;)Ljava/lang/Object;", "clearPendingSyncIfMatches", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "deleteAll", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface StyleDao {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 816)
    public static final class DefaultImpls {
        @Deprecated
        public static Object upsertIfNotPending(StyleDao styleDao, StyleEntity styleEntity, nv0<? super Unit> nv0Var) {
            return StyleDao.super.upsertIfNotPending(styleEntity, nv0Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0071, code lost:
    
        if (r1.updateIfNotPending(r2, r3, r4, r6) != r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0073, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        if (r7.insertIfAbsent(r8, r6) == r0) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Object upsertIfNotPending$suspendImpl(StyleDao styleDao, StyleEntity styleEntity, nv0<? super Unit> nv0Var) {
        StyleDao$upsertIfNotPending$1 styleDao$upsertIfNotPending$1;
        int i;
        if (nv0Var instanceof StyleDao$upsertIfNotPending$1) {
            styleDao$upsertIfNotPending$1 = (StyleDao$upsertIfNotPending$1) nv0Var;
            int i2 = styleDao$upsertIfNotPending$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                styleDao$upsertIfNotPending$1.label = i2 - Integer.MIN_VALUE;
                StyleDao$upsertIfNotPending$1 styleDao$upsertIfNotPending$12 = styleDao$upsertIfNotPending$1;
                Object obj = styleDao$upsertIfNotPending$12.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = styleDao$upsertIfNotPending$12.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    styleDao$upsertIfNotPending$12.L$0 = styleDao;
                    styleDao$upsertIfNotPending$12.L$1 = styleEntity;
                    styleDao$upsertIfNotPending$12.label = 1;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                        return Unit.f27308a;
                    }
                    styleEntity = (StyleEntity) styleDao$upsertIfNotPending$12.L$1;
                    styleDao = (StyleDao) styleDao$upsertIfNotPending$12.L$0;
                    AbstractC3244b.m14748b(obj);
                }
                StyleDao styleDao2 = styleDao;
                String category = styleEntity.getCategory();
                String style = styleEntity.getStyle();
                long modifiedAt = styleEntity.getModifiedAt();
                styleDao$upsertIfNotPending$12.L$0 = null;
                styleDao$upsertIfNotPending$12.L$1 = null;
                styleDao$upsertIfNotPending$12.label = 2;
            }
        }
        styleDao$upsertIfNotPending$1 = new StyleDao$upsertIfNotPending$1(styleDao, nv0Var);
        StyleDao$upsertIfNotPending$1 styleDao$upsertIfNotPending$122 = styleDao$upsertIfNotPending$1;
        Object obj2 = styleDao$upsertIfNotPending$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = styleDao$upsertIfNotPending$122.label;
        if (i != 0) {
        }
        StyleDao styleDao22 = styleDao;
        String category2 = styleEntity.getCategory();
        String style2 = styleEntity.getStyle();
        long modifiedAt2 = styleEntity.getModifiedAt();
        styleDao$upsertIfNotPending$122.L$0 = null;
        styleDao$upsertIfNotPending$122.L$1 = null;
        styleDao$upsertIfNotPending$122.label = 2;
    }

    Object clearPendingSyncIfMatches(String str, String str2, nv0<? super Unit> nv0Var);

    Object deleteAll(nv0<? super Unit> nv0Var);

    Object getAll(nv0<? super List<StyleEntity>> nv0Var);

    Object getByCategory(String str, nv0<? super StyleEntity> nv0Var);

    Object insertIfAbsent(StyleEntity styleEntity, nv0<? super Unit> nv0Var);

    Object insertOrReplace(StyleEntity styleEntity, nv0<? super Unit> nv0Var);

    Flow<List<StyleEntity>> observeAll();

    Object pendingSyncCount(nv0<? super Integer> nv0Var);

    Object updateIfNotPending(String str, String str2, long j, nv0<? super Unit> nv0Var);

    default Object upsertIfNotPending(StyleEntity styleEntity, nv0<? super Unit> nv0Var) {
        return upsertIfNotPending$suspendImpl(this, styleEntity, nv0Var);
    }
}

// ===== FILE: com/wispr/data/styles/StyleDao_Impl$upsertIfNotPending$2.java =====
package com.wispr.data.styles;

import flow_api.p014v1.LanguageOuterClass;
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
@sz0(m19200c = "com.wispr.data.styles.StyleDao_Impl$upsertIfNotPending$2", m19201f = "StyleDao_Impl.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_OCCITAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class StyleDao_Impl$upsertIfNotPending$2 extends SuspendLambda implements Function1<nv0<? super Unit>, Object> {
    final /* synthetic */ StyleEntity $entity;
    int label;
    final /* synthetic */ StyleDao_Impl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleDao_Impl$upsertIfNotPending$2(StyleDao_Impl styleDao_Impl, StyleEntity styleEntity, nv0<? super StyleDao_Impl$upsertIfNotPending$2> nv0Var) {
        super(1, nv0Var);
        this.this$0 = styleDao_Impl;
        this.$entity = styleEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new StyleDao_Impl$upsertIfNotPending$2(this.this$0, this.$entity, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super Unit> nv0Var) {
        return ((StyleDao_Impl$upsertIfNotPending$2) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object upsertIfNotPending;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            StyleDao_Impl styleDao_Impl = this.this$0;
            StyleEntity styleEntity = this.$entity;
            this.label = 1;
            upsertIfNotPending = super/*com.wispr.data.styles.StyleDao*/.upsertIfNotPending(styleEntity, this);
            if (upsertIfNotPending == coroutineSingletons) {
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

// ===== FILE: com/wispr/data/styles/StyleDao_Impl.java =====
package com.wispr.data.styles;

import androidx.room.RoomDatabase;
import androidx.room.util.AbstractC0598a;
import com.wispr.p010ui.dashboard.DashboardContractKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.flow.Flow;
import p000.ax5;
import p000.bx5;
import p000.db7;
import p000.ea5;
import p000.im1;
import p000.nf4;
import p000.nv0;
import p000.nz2;
import p000.qc1;
import p000.ri5;
import p000.v95;
import p000.wj5;

@Metadata(m14735d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\nJ\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\f\u0010\nJ\u001b\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u0018\u0010\u0012J(\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010\u001e\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\bH\u0096@¢\u0006\u0004\b \u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$¨\u0006'"}, m14736d2 = {"Lcom/wispr/data/styles/StyleDao_Impl;", "Lcom/wispr/data/styles/StyleDao;", "Landroidx/room/RoomDatabase;", "__db", "<init>", "(Landroidx/room/RoomDatabase;)V", "Lcom/wispr/data/styles/StyleEntity;", "entity", "", "insertOrReplace", "(Lcom/wispr/data/styles/StyleEntity;Lnv0;)Ljava/lang/Object;", "insertIfAbsent", "upsertIfNotPending", "Lkotlinx/coroutines/flow/Flow;", "", "observeAll", "()Lkotlinx/coroutines/flow/Flow;", "getAll", "(Lnv0;)Ljava/lang/Object;", "", "category", "getByCategory", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "", "pendingSyncCount", DashboardContractKt.TAB_STYLE, "", "modifiedAt", "updateIfNotPending", "(Ljava/lang/String;Ljava/lang/String;JLnv0;)Ljava/lang/Object;", "clearPendingSyncIfMatches", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "deleteAll", "Landroidx/room/RoomDatabase;", "Lim1;", "__insertAdapterOfStyleEntity", "Lim1;", "__insertAdapterOfStyleEntity_1", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class StyleDao_Impl implements StyleDao {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final RoomDatabase __db;
    private final im1 __insertAdapterOfStyleEntity;
    private final im1 __insertAdapterOfStyleEntity_1;

    public StyleDao_Impl(RoomDatabase roomDatabase) {
        roomDatabase.getClass();
        this.__db = roomDatabase;
        this.__insertAdapterOfStyleEntity = new im1() { // from class: com.wispr.data.styles.StyleDao_Impl.1
            @Override // p000.im1
            public void bind(ea5 statement, StyleEntity entity) {
                statement.getClass();
                entity.getClass();
                statement.mo9929y(1, entity.getCategory());
                statement.mo9929y(2, entity.getStyle());
                statement.mo9925k(3, entity.getModifiedAt());
                statement.mo9925k(4, entity.getPendingSync() ? 1L : 0L);
            }

            @Override // p000.im1
            public String createQuery() {
                return "INSERT OR REPLACE INTO `personalization_styles` (`category`,`style`,`modifiedAt`,`pendingSync`) VALUES (?,?,?,?)";
            }
        };
        this.__insertAdapterOfStyleEntity_1 = new im1() { // from class: com.wispr.data.styles.StyleDao_Impl.2
            @Override // p000.im1
            public void bind(ea5 statement, StyleEntity entity) {
                statement.getClass();
                entity.getClass();
                statement.mo9929y(1, entity.getCategory());
                statement.mo9929y(2, entity.getStyle());
                statement.mo9925k(3, entity.getModifiedAt());
                statement.mo9925k(4, entity.getPendingSync() ? 1L : 0L);
            }

            @Override // p000.im1
            public String createQuery() {
                return "INSERT OR IGNORE INTO `personalization_styles` (`category`,`style`,`modifiedAt`,`pendingSync`) VALUES (?,?,?,?)";
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit clearPendingSyncIfMatches$lambda$0(String str, String str2, String str3, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            mo12482D0.mo9929y(2, str3);
            mo12482D0.mo9923A0();
            mo12482D0.close();
            return Unit.f27308a;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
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
    public static final List getAll$lambda$0(String str, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            int m16958m = nf4.m16958m(mo12482D0, "category");
            int m16958m2 = nf4.m16958m(mo12482D0, DashboardContractKt.TAB_STYLE);
            int m16958m3 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m4 = nf4.m16958m(mo12482D0, "pendingSync");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                arrayList.add(new StyleEntity(mo12482D0.mo9928n0(m16958m), mo12482D0.mo9928n0(m16958m2), mo12482D0.getLong(m16958m3), ((int) mo12482D0.getLong(m16958m4)) != 0));
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StyleEntity getByCategory$lambda$0(String str, String str2, v95 v95Var) {
        StyleEntity styleEntity;
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            int m16958m = nf4.m16958m(mo12482D0, "category");
            int m16958m2 = nf4.m16958m(mo12482D0, DashboardContractKt.TAB_STYLE);
            int m16958m3 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m4 = nf4.m16958m(mo12482D0, "pendingSync");
            if (mo12482D0.mo9923A0()) {
                styleEntity = new StyleEntity(mo12482D0.mo9928n0(m16958m), mo12482D0.mo9928n0(m16958m2), mo12482D0.getLong(m16958m3), ((int) mo12482D0.getLong(m16958m4)) != 0);
            } else {
                styleEntity = null;
            }
            return styleEntity;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertIfAbsent$lambda$0(StyleDao_Impl styleDao_Impl, StyleEntity styleEntity, v95 v95Var) {
        v95Var.getClass();
        styleDao_Impl.__insertAdapterOfStyleEntity_1.insert(v95Var, styleEntity);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertOrReplace$lambda$0(StyleDao_Impl styleDao_Impl, StyleEntity styleEntity, v95 v95Var) {
        v95Var.getClass();
        styleDao_Impl.__insertAdapterOfStyleEntity.insert(v95Var, styleEntity);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List observeAll$lambda$0(String str, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            int m16958m = nf4.m16958m(mo12482D0, "category");
            int m16958m2 = nf4.m16958m(mo12482D0, DashboardContractKt.TAB_STYLE);
            int m16958m3 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m4 = nf4.m16958m(mo12482D0, "pendingSync");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                arrayList.add(new StyleEntity(mo12482D0.mo9928n0(m16958m), mo12482D0.mo9928n0(m16958m2), mo12482D0.getLong(m16958m3), ((int) mo12482D0.getLong(m16958m4)) != 0));
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int pendingSyncCount$lambda$0(String str, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            return mo12482D0.mo9923A0() ? (int) mo12482D0.getLong(0) : 0;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateIfNotPending$lambda$0(String str, String str2, long j, String str3, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            mo12482D0.mo9925k(2, j);
            mo12482D0.mo9929y(3, str3);
            mo12482D0.mo9923A0();
            mo12482D0.close();
            return Unit.f27308a;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    @Override // com.wispr.data.styles.StyleDao
    public Object clearPendingSyncIfMatches(String str, String str2, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        qc1 qc1Var = new qc1(4);
        qc1Var.f35412e = str;
        qc1Var.f35413i = str2;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, qc1Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.styles.StyleDao
    public Object deleteAll(nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        wj5 wj5Var = new wj5(29);
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, wj5Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.styles.StyleDao
    public Object getAll(nv0<? super List<StyleEntity>> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        wj5 wj5Var = new wj5(27);
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, wj5Var, true, false);
    }

    @Override // com.wispr.data.styles.StyleDao
    public Object getByCategory(String str, nv0<? super StyleEntity> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        ri5 ri5Var = new ri5(9);
        ri5Var.f36535e = str;
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, ri5Var, true, false);
    }

    @Override // com.wispr.data.styles.StyleDao
    public Object insertIfAbsent(StyleEntity styleEntity, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        ax5 ax5Var = new ax5(0);
        ax5Var.f7287e = this;
        ax5Var.f7288i = styleEntity;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, ax5Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.styles.StyleDao
    public Object insertOrReplace(StyleEntity styleEntity, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        ax5 ax5Var = new ax5(1);
        ax5Var.f7287e = this;
        ax5Var.f7288i = styleEntity;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, ax5Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.styles.StyleDao
    public Flow<List<StyleEntity>> observeAll() {
        wj5 wj5Var = new wj5(26);
        VarHandle.storeStoreFence();
        return db7.m9231t(this.__db, new String[]{"personalization_styles"}, wj5Var);
    }

    @Override // com.wispr.data.styles.StyleDao
    public Object pendingSyncCount(nv0<? super Integer> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        wj5 wj5Var = new wj5(28);
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, wj5Var, true, false);
    }

    @Override // com.wispr.data.styles.StyleDao
    public Object updateIfNotPending(String str, String str2, long j, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        bx5 bx5Var = new bx5();
        bx5Var.f8286d = str2;
        bx5Var.f8287e = j;
        bx5Var.f8288i = str;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, bx5Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.styles.StyleDao
    public Object upsertIfNotPending(StyleEntity styleEntity, nv0<? super Unit> nv0Var) {
        Object m1999d = AbstractC0598a.m1999d(nv0Var, this.__db, new StyleDao_Impl$upsertIfNotPending$2(this, styleEntity, null));
        return m1999d == CoroutineSingletons.f27361d ? m1999d : Unit.f27308a;
    }

    @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/data/styles/StyleDao_Impl$Companion;", "", "<init>", "()V", "", "Lnz2;", "getRequiredConverters", "()Ljava/util/List;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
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

// ===== FILE: com/wispr/data/styles/StyleEntity.java =====
package com.wispr.data.styles;

import com.wispr.p010ui.dashboard.DashboardContractKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.sx2;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001$B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J1\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\r¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R%\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012Ê\u0001\f\b&\u0012\b\b'\u0012\u0004\b\b((¨\u0006%"}, m14736d2 = {"Lcom/wispr/data/styles/StyleEntity;", "", "category", "", DashboardContractKt.TAB_STYLE, "modifiedAt", "", "pendingSync", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JZ)V", "getCategory", "()Ljava/lang/String;", "Landroidx/room/PrimaryKey;", "getStyle", "getModifiedAt", "()J", "getPendingSync", "()Z", "Landroidx/room/ColumnInfo;", "defaultValue", "1", "toWritingStyle", "Lcom/wispr/data/styles/WritingStyle;", "toStyleCategory", "Lcom/wispr/data/styles/StyleCategory;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "Flow App:shared", "Landroidx/room/Entity;", "tableName", "personalization_styles"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class StyleEntity {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String category;
    private final long modifiedAt;
    private final boolean pendingSync;
    private final String style;

    public StyleEntity(String str, String str2, long j, boolean z) {
        str.getClass();
        str2.getClass();
        this.category = str;
        this.style = str2;
        this.modifiedAt = j;
        this.pendingSync = z;
    }

    public static /* synthetic */ StyleEntity copy$default(StyleEntity styleEntity, String str, String str2, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = styleEntity.category;
        }
        if ((i & 2) != 0) {
            str2 = styleEntity.style;
        }
        if ((i & 4) != 0) {
            j = styleEntity.modifiedAt;
        }
        if ((i & 8) != 0) {
            z = styleEntity.pendingSync;
        }
        boolean z2 = z;
        return styleEntity.copy(str, str2, j, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* renamed from: component2, reason: from getter */
    public final String getStyle() {
        return this.style;
    }

    /* renamed from: component3, reason: from getter */
    public final long getModifiedAt() {
        return this.modifiedAt;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getPendingSync() {
        return this.pendingSync;
    }

    public final StyleEntity copy(String category, String style, long modifiedAt, boolean pendingSync) {
        category.getClass();
        style.getClass();
        return new StyleEntity(category, style, modifiedAt, pendingSync);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StyleEntity)) {
            return false;
        }
        StyleEntity styleEntity = (StyleEntity) other;
        return Intrinsics.m14858c(this.category, styleEntity.category) && Intrinsics.m14858c(this.style, styleEntity.style) && this.modifiedAt == styleEntity.modifiedAt && this.pendingSync == styleEntity.pendingSync;
    }

    public final String getCategory() {
        return this.category;
    }

    public final long getModifiedAt() {
        return this.modifiedAt;
    }

    public final boolean getPendingSync() {
        return this.pendingSync;
    }

    public final String getStyle() {
        return this.style;
    }

    public int hashCode() {
        return Boolean.hashCode(this.pendingSync) + sx2.m19170b(xp5.m20974f(this.category.hashCode() * 31, this.style, 31), 31, this.modifiedAt);
    }

    public String toString() {
        String str = this.category;
        String str2 = this.style;
        long j = this.modifiedAt;
        boolean z = this.pendingSync;
        StringBuilder m11491m = AbstractC2387g.m11491m("StyleEntity(category=", str, ", style=", str2, ", modifiedAt=");
        m11491m.append(j);
        m11491m.append(", pendingSync=");
        m11491m.append(z);
        m11491m.append(")");
        return m11491m.toString();
    }

    public final StyleCategory toStyleCategory() {
        Object obj;
        Iterator<E> it = StyleCategory.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.m14858c(((StyleCategory) obj).getApiFieldName(), this.category)) {
                break;
            }
        }
        return (StyleCategory) obj;
    }

    public final WritingStyle toWritingStyle() {
        return WritingStyle.INSTANCE.fromValue(this.style);
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/styles/StyleEntity$Companion;", "", "<init>", "()V", "from", "Lcom/wispr/data/styles/StyleEntity;", "category", "Lcom/wispr/data/styles/StyleCategory;", DashboardContractKt.TAB_STYLE, "Lcom/wispr/data/styles/WritingStyle;", "pendingSync", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ StyleEntity from$default(Companion companion, StyleCategory styleCategory, WritingStyle writingStyle, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = true;
            }
            return companion.from(styleCategory, writingStyle, z);
        }

        public final StyleEntity from(StyleCategory category, WritingStyle style, boolean pendingSync) {
            category.getClass();
            style.getClass();
            return new StyleEntity(category.getApiFieldName(), style.getValue(), System.currentTimeMillis(), pendingSync);
        }

        private Companion() {
        }
    }

    public /* synthetic */ StyleEntity(String str, String str2, long j, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, (i & 8) != 0 ? true : z);
    }
}

// ===== FILE: com/wispr/data/styles/StylePersonalizationPrefsKt.java =====
package com.wispr.data.styles;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.shared.preferences.PreferenceKeys;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a\u001c\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0004¨\u0006\b"}, m14736d2 = {"readStylePersonalizationSnapshot", "Lcom/wispr/data/styles/StylePersonalizationSnapshot;", "Lcom/wispr/data/preferences/SharedPrefsManager;", "userId", "", "putStylePersonalizationFlag", "", SubscriberAttributeKt.JSON_NAME_KEY, "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class StylePersonalizationPrefsKt {
    public static final void putStylePersonalizationFlag(SharedPrefsManager sharedPrefsManager, String str, String str2) {
        sharedPrefsManager.getClass();
        str2.getClass();
        if (str == null) {
            SharedPrefsManager.putBoolean$default(sharedPrefsManager, str2, true, false, 4, null);
        } else {
            SharedPrefsManager.putBooleanForUser$default(sharedPrefsManager, str, str2, true, false, 8, null);
        }
    }

    public static final StylePersonalizationSnapshot readStylePersonalizationSnapshot(SharedPrefsManager sharedPrefsManager, String str) {
        sharedPrefsManager.getClass();
        return new StylePersonalizationSnapshot(str, readStylePersonalizationSnapshot$read(str, sharedPrefsManager, PreferenceKeys.KEY_STYLE_PERSONALIZATION_COMPLETED), readStylePersonalizationSnapshot$read(str, sharedPrefsManager, PreferenceKeys.KEY_STYLE_PERSONALIZATION_SERVER_CHECKED), readStylePersonalizationSnapshot$read(str, sharedPrefsManager, PreferenceKeys.KEY_STYLE_PERSONALIZATION_CARD_DISMISSED));
    }

    private static final boolean readStylePersonalizationSnapshot$read(String str, SharedPrefsManager sharedPrefsManager, String str2) {
        return str == null ? sharedPrefsManager.getBoolean(str2, false) : SharedPrefsManager.getBooleanForUser$default(sharedPrefsManager, str, str2, false, 4, null);
    }
}

// ===== FILE: com/wispr/data/styles/StylePersonalizationSnapshot.java =====
package com.wispr.data.styles;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\r¨\u0006\u001c"}, m14736d2 = {"Lcom/wispr/data/styles/StylePersonalizationSnapshot;", "", "userId", "", "completed", "", "serverChecked", "homeCardDismissed", "<init>", "(Ljava/lang/String;ZZZ)V", "getUserId", "()Ljava/lang/String;", "getCompleted", "()Z", "getServerChecked", "getHomeCardDismissed", "isHomeCardEligible", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class StylePersonalizationSnapshot {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final StylePersonalizationSnapshot SIGNED_OUT = new StylePersonalizationSnapshot(null, false, false, false, 15, null);
    private final boolean completed;
    private final boolean homeCardDismissed;
    private final boolean serverChecked;
    private final String userId;

    public /* synthetic */ StylePersonalizationSnapshot(String str, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3);
    }

    public static /* synthetic */ StylePersonalizationSnapshot copy$default(StylePersonalizationSnapshot stylePersonalizationSnapshot, String str, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stylePersonalizationSnapshot.userId;
        }
        if ((i & 2) != 0) {
            z = stylePersonalizationSnapshot.completed;
        }
        if ((i & 4) != 0) {
            z2 = stylePersonalizationSnapshot.serverChecked;
        }
        if ((i & 8) != 0) {
            z3 = stylePersonalizationSnapshot.homeCardDismissed;
        }
        return stylePersonalizationSnapshot.copy(str, z, z2, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getServerChecked() {
        return this.serverChecked;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getHomeCardDismissed() {
        return this.homeCardDismissed;
    }

    public final StylePersonalizationSnapshot copy(String userId, boolean completed, boolean serverChecked, boolean homeCardDismissed) {
        return new StylePersonalizationSnapshot(userId, completed, serverChecked, homeCardDismissed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StylePersonalizationSnapshot)) {
            return false;
        }
        StylePersonalizationSnapshot stylePersonalizationSnapshot = (StylePersonalizationSnapshot) other;
        return Intrinsics.m14858c(this.userId, stylePersonalizationSnapshot.userId) && this.completed == stylePersonalizationSnapshot.completed && this.serverChecked == stylePersonalizationSnapshot.serverChecked && this.homeCardDismissed == stylePersonalizationSnapshot.homeCardDismissed;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final boolean getHomeCardDismissed() {
        return this.homeCardDismissed;
    }

    public final boolean getServerChecked() {
        return this.serverChecked;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        String str = this.userId;
        return Boolean.hashCode(this.homeCardDismissed) + xp5.m20973e(xp5.m20973e((str == null ? 0 : str.hashCode()) * 31, 31, this.completed), 31, this.serverChecked);
    }

    public final boolean isHomeCardEligible() {
        return (!this.serverChecked || this.completed || this.homeCardDismissed) ? false : true;
    }

    public String toString() {
        return "StylePersonalizationSnapshot(userId=" + this.userId + ", completed=" + this.completed + ", serverChecked=" + this.serverChecked + ", homeCardDismissed=" + this.homeCardDismissed + ")";
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/data/styles/StylePersonalizationSnapshot$Companion;", "", "<init>", "()V", "SIGNED_OUT", "Lcom/wispr/data/styles/StylePersonalizationSnapshot;", "getSIGNED_OUT", "()Lcom/wispr/data/styles/StylePersonalizationSnapshot;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StylePersonalizationSnapshot getSIGNED_OUT() {
            return StylePersonalizationSnapshot.SIGNED_OUT;
        }

        private Companion() {
        }
    }

    public StylePersonalizationSnapshot(String str, boolean z, boolean z2, boolean z3) {
        this.userId = str;
        this.completed = z;
        this.serverChecked = z2;
        this.homeCardDismissed = z3;
    }

    public StylePersonalizationSnapshot() {
        this(null, false, false, false, 15, null);
    }
}

// ===== FILE: com/wispr/data/styles/StylePersonalizationState.java =====
package com.wispr.data.styles;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0011\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ'\u0010\u0012\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0014H\u0082\bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/data/styles/StylePersonalizationState;", "", "<init>", "()V", "_snapshot", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wispr/data/styles/StylePersonalizationSnapshot;", "snapshot", "Lkotlinx/coroutines/flow/StateFlow;", "getSnapshot", "()Lkotlinx/coroutines/flow/StateFlow;", "seed", "", "markCompleted", "userId", "", "markServerChecked", "markHomeCardDismissed", "updateFor", "transform", "Lkotlin/Function1;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class StylePersonalizationState {
    public static final StylePersonalizationState INSTANCE = new StylePersonalizationState();
    private static final MutableStateFlow<StylePersonalizationSnapshot> _snapshot;
    private static final StateFlow<StylePersonalizationSnapshot> snapshot;

    static {
        MutableStateFlow<StylePersonalizationSnapshot> m15518a = StateFlowKt.m15518a(StylePersonalizationSnapshot.INSTANCE.getSIGNED_OUT());
        _snapshot = m15518a;
        snapshot = FlowKt.m15459b(m15518a);
    }

    private StylePersonalizationState() {
    }

    private final void updateFor(String userId, Function1<? super StylePersonalizationSnapshot, StylePersonalizationSnapshot> transform) {
        Object value;
        StylePersonalizationSnapshot stylePersonalizationSnapshot;
        MutableStateFlow<StylePersonalizationSnapshot> mutableStateFlow = _snapshot;
        do {
            value = mutableStateFlow.getValue();
            stylePersonalizationSnapshot = (StylePersonalizationSnapshot) value;
            if (Intrinsics.m14858c(stylePersonalizationSnapshot.getUserId(), userId)) {
                stylePersonalizationSnapshot = (StylePersonalizationSnapshot) transform.invoke(stylePersonalizationSnapshot);
            }
        } while (!mutableStateFlow.mo15491d(value, stylePersonalizationSnapshot));
    }

    public final StateFlow<StylePersonalizationSnapshot> getSnapshot() {
        return snapshot;
    }

    public final void markCompleted(String userId) {
        Object value;
        StylePersonalizationSnapshot stylePersonalizationSnapshot;
        MutableStateFlow<StylePersonalizationSnapshot> mutableStateFlow = _snapshot;
        do {
            value = mutableStateFlow.getValue();
            stylePersonalizationSnapshot = (StylePersonalizationSnapshot) value;
            if (Intrinsics.m14858c(stylePersonalizationSnapshot.getUserId(), userId)) {
                stylePersonalizationSnapshot = StylePersonalizationSnapshot.copy$default(stylePersonalizationSnapshot, null, true, false, false, 13, null);
            }
        } while (!mutableStateFlow.mo15491d(value, stylePersonalizationSnapshot));
    }

    public final void markHomeCardDismissed(String userId) {
        Object value;
        StylePersonalizationSnapshot stylePersonalizationSnapshot;
        MutableStateFlow<StylePersonalizationSnapshot> mutableStateFlow = _snapshot;
        do {
            value = mutableStateFlow.getValue();
            stylePersonalizationSnapshot = (StylePersonalizationSnapshot) value;
            if (Intrinsics.m14858c(stylePersonalizationSnapshot.getUserId(), userId)) {
                stylePersonalizationSnapshot = StylePersonalizationSnapshot.copy$default(stylePersonalizationSnapshot, null, false, false, true, 7, null);
            }
        } while (!mutableStateFlow.mo15491d(value, stylePersonalizationSnapshot));
    }

    public final void markServerChecked(String userId) {
        Object value;
        StylePersonalizationSnapshot stylePersonalizationSnapshot;
        userId.getClass();
        MutableStateFlow<StylePersonalizationSnapshot> mutableStateFlow = _snapshot;
        do {
            value = mutableStateFlow.getValue();
            stylePersonalizationSnapshot = (StylePersonalizationSnapshot) value;
            if (Intrinsics.m14858c(stylePersonalizationSnapshot.getUserId(), userId)) {
                stylePersonalizationSnapshot = StylePersonalizationSnapshot.copy$default(stylePersonalizationSnapshot, null, false, true, false, 11, null);
            }
        } while (!mutableStateFlow.mo15491d(value, stylePersonalizationSnapshot));
    }

    public final void seed(StylePersonalizationSnapshot snapshot2) {
        snapshot2.getClass();
        _snapshot.setValue(snapshot2);
    }
}

// ===== FILE: com/wispr/data/styles/StylesInteractor$syncStyles$1.java =====
package com.wispr.data.styles;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.styles.StylesInteractor", m19201f = "StylesInteractor.kt", m19202l = {50}, m19203m = "syncStyles-gIAlu-s", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesInteractor$syncStyles$1 extends ContinuationImpl {
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StylesInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesInteractor$syncStyles$1(StylesInteractor stylesInteractor, nv0<? super StylesInteractor$syncStyles$1> nv0Var) {
        super(nv0Var);
        this.this$0 = stylesInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22697syncStylesgIAlus = this.this$0.m22697syncStylesgIAlus(false, this);
        return m22697syncStylesgIAlus == CoroutineSingletons.f27361d ? m22697syncStylesgIAlus : Result.m14742a(m22697syncStylesgIAlus);
    }
}

// ===== FILE: com/wispr/data/styles/StylesInteractor$updateStyle$1.java =====
package com.wispr.data.styles;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.styles.StylesInteractor", m19201f = "StylesInteractor.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_BELARUSIAN_VALUE}, m19203m = "updateStyle-0E7RQCE", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesInteractor$updateStyle$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StylesInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesInteractor$updateStyle$1(StylesInteractor stylesInteractor, nv0<? super StylesInteractor$updateStyle$1> nv0Var) {
        super(nv0Var);
        this.this$0 = stylesInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22698updateStyle0E7RQCE = this.this$0.m22698updateStyle0E7RQCE(null, null, this);
        return m22698updateStyle0E7RQCE == CoroutineSingletons.f27361d ? m22698updateStyle0E7RQCE : Result.m14742a(m22698updateStyle0E7RQCE);
    }
}

// ===== FILE: com/wispr/data/styles/StylesInteractor.java =====
package com.wispr.data.styles;

import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.flow.openapi.models.PersonalizationStyles;
import com.wispr.p010ui.dashboard.DashboardContractKt;
import com.wispr.shared.preferences.PreferenceKeys;
import java.util.Map;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import p000.nv0;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e0\r¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00152\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u00152\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eH\u0000¢\u0006\u0004\b \u0010!J#\u0010'\u001a\u00020$2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0000¢\u0006\u0004\b%\u0010&J\u000f\u0010*\u001a\u00020\u0013H\u0000¢\u0006\u0004\b(\u0010)J\u001c\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0086@¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u001d\u00101\u001a\b\u0012\u0004\u0012\u0002000/8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00065"}, m14736d2 = {"Lcom/wispr/data/styles/StylesInteractor;", "", "Lcom/wispr/data/styles/StylesRepository;", "repository", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManager", "<init>", "(Lcom/wispr/data/styles/StylesRepository;Lcom/wispr/data/preferences/SharedPrefsManager;)V", "", "markPersonalizationCompleted", "()V", "dismissHomeCard", "onAppForegrounded", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/wispr/data/styles/StyleCategory;", "Lcom/wispr/data/styles/WritingStyle;", "observeStyles", "()Lkotlinx/coroutines/flow/Flow;", "", "force", "Lkotlin/Result;", "syncStyles-gIAlu-s", "(ZLnv0;)Ljava/lang/Object;", "syncStyles", "category", DashboardContractKt.TAB_STYLE, "applyStyleOptimistic", "(Lcom/wispr/data/styles/StyleCategory;Lcom/wispr/data/styles/WritingStyle;)Z", "updateStyle-0E7RQCE", "(Lcom/wispr/data/styles/StyleCategory;Lcom/wispr/data/styles/WritingStyle;Lnv0;)Ljava/lang/Object;", "updateStyle", "getStylesSnapshot$Flow_App_shared", "()Ljava/util/Map;", "getStylesSnapshot", "snapshot", "Lcom/wispr/flow/openapi/models/PersonalizationStyles;", "buildPersonalizationStyles$Flow_App_shared", "(Ljava/util/Map;)Lcom/wispr/flow/openapi/models/PersonalizationStyles;", "buildPersonalizationStyles", "isPersonalizationCompleted$Flow_App_shared", "()Z", "isPersonalizationCompleted", "getStyles", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/data/styles/StylesRepository;", "Lcom/wispr/data/preferences/SharedPrefsManager;", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wispr/data/styles/StylePersonalizationSnapshot;", "personalizationSnapshot", "Lkotlinx/coroutines/flow/StateFlow;", "getPersonalizationSnapshot", "()Lkotlinx/coroutines/flow/StateFlow;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class StylesInteractor {
    private final StateFlow<StylePersonalizationSnapshot> personalizationSnapshot;
    private final StylesRepository repository;
    private final SharedPrefsManager sharedPrefsManager;

    public StylesInteractor(StylesRepository stylesRepository, SharedPrefsManager sharedPrefsManager) {
        stylesRepository.getClass();
        sharedPrefsManager.getClass();
        this.repository = stylesRepository;
        this.sharedPrefsManager = sharedPrefsManager;
        this.personalizationSnapshot = StylePersonalizationState.INSTANCE.getSnapshot();
    }

    /* renamed from: syncStyles-gIAlu-s$default, reason: not valid java name */
    public static /* synthetic */ Object m22696syncStylesgIAlus$default(StylesInteractor stylesInteractor, boolean z, nv0 nv0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return stylesInteractor.m22697syncStylesgIAlus(z, nv0Var);
    }

    public final boolean applyStyleOptimistic(StyleCategory category, WritingStyle style) {
        category.getClass();
        style.getClass();
        return this.repository.applyStyleOptimistic$Flow_App_shared(category, style);
    }

    public final PersonalizationStyles buildPersonalizationStyles$Flow_App_shared(Map<StyleCategory, ? extends WritingStyle> snapshot) {
        snapshot.getClass();
        return this.repository.buildPersonalizationStyles$Flow_App_shared(snapshot);
    }

    public final void dismissHomeCard() {
        StylePersonalizationState stylePersonalizationState = StylePersonalizationState.INSTANCE;
        String userId = ((StylePersonalizationSnapshot) stylePersonalizationState.getSnapshot().getValue()).getUserId();
        StylePersonalizationPrefsKt.putStylePersonalizationFlag(this.sharedPrefsManager, userId, PreferenceKeys.KEY_STYLE_PERSONALIZATION_CARD_DISMISSED);
        stylePersonalizationState.markHomeCardDismissed(userId);
    }

    public final StateFlow<StylePersonalizationSnapshot> getPersonalizationSnapshot() {
        return this.personalizationSnapshot;
    }

    public final Object getStyles(nv0<? super Map<StyleCategory, ? extends WritingStyle>> nv0Var) {
        return this.repository.getStyles(nv0Var);
    }

    public final Map<StyleCategory, WritingStyle> getStylesSnapshot$Flow_App_shared() {
        return this.repository.getStylesSnapshot$Flow_App_shared();
    }

    public final boolean isPersonalizationCompleted$Flow_App_shared() {
        return ((StylePersonalizationSnapshot) StylePersonalizationState.INSTANCE.getSnapshot().getValue()).getCompleted();
    }

    public final void markPersonalizationCompleted() {
        this.repository.markPersonalizationCompleted();
    }

    public final Flow<Map<StyleCategory, WritingStyle>> observeStyles() {
        return this.repository.observeStyles();
    }

    public final void onAppForegrounded() {
        this.repository.onAppForegrounded();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: syncStyles-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22697syncStylesgIAlus(boolean z, nv0<? super Result<Unit>> nv0Var) {
        StylesInteractor$syncStyles$1 stylesInteractor$syncStyles$1;
        int i;
        if (nv0Var instanceof StylesInteractor$syncStyles$1) {
            stylesInteractor$syncStyles$1 = (StylesInteractor$syncStyles$1) nv0Var;
            int i2 = stylesInteractor$syncStyles$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                stylesInteractor$syncStyles$1.label = i2 - Integer.MIN_VALUE;
                Object obj = stylesInteractor$syncStyles$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = stylesInteractor$syncStyles$1.label;
                if (i == 0) {
                    if (i == 1) {
                        AbstractC3244b.m14748b(obj);
                        return ((Result) obj).f27296d;
                    }
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                StylesRepository stylesRepository = this.repository;
                stylesInteractor$syncStyles$1.Z$0 = z;
                stylesInteractor$syncStyles$1.label = 1;
                Object m22704syncFromBackendgIAlus = stylesRepository.m22704syncFromBackendgIAlus(z, stylesInteractor$syncStyles$1);
                return m22704syncFromBackendgIAlus == coroutineSingletons ? coroutineSingletons : m22704syncFromBackendgIAlus;
            }
        }
        stylesInteractor$syncStyles$1 = new StylesInteractor$syncStyles$1(this, nv0Var);
        Object obj2 = stylesInteractor$syncStyles$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = stylesInteractor$syncStyles$1.label;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: updateStyle-0E7RQCE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22698updateStyle0E7RQCE(StyleCategory styleCategory, WritingStyle writingStyle, nv0<? super Result<Unit>> nv0Var) {
        StylesInteractor$updateStyle$1 stylesInteractor$updateStyle$1;
        int i;
        if (nv0Var instanceof StylesInteractor$updateStyle$1) {
            stylesInteractor$updateStyle$1 = (StylesInteractor$updateStyle$1) nv0Var;
            int i2 = stylesInteractor$updateStyle$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                stylesInteractor$updateStyle$1.label = i2 - Integer.MIN_VALUE;
                Object obj = stylesInteractor$updateStyle$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = stylesInteractor$updateStyle$1.label;
                if (i == 0) {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    return ((Result) obj).f27296d;
                }
                AbstractC3244b.m14748b(obj);
                StylesRepository stylesRepository = this.repository;
                stylesInteractor$updateStyle$1.L$0 = null;
                stylesInteractor$updateStyle$1.L$1 = null;
                stylesInteractor$updateStyle$1.label = 1;
                Object m22705updateStyle0E7RQCE = stylesRepository.m22705updateStyle0E7RQCE(styleCategory, writingStyle, stylesInteractor$updateStyle$1);
                return m22705updateStyle0E7RQCE == coroutineSingletons ? coroutineSingletons : m22705updateStyle0E7RQCE;
            }
        }
        stylesInteractor$updateStyle$1 = new StylesInteractor$updateStyle$1(this, nv0Var);
        Object obj2 = stylesInteractor$updateStyle$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = stylesInteractor$updateStyle$1.label;
        if (i == 0) {
        }
    }
}

// ===== FILE: com/wispr/data/styles/StylesInteractor_Factory.java =====
package com.wispr.data.styles;

import com.wispr.data.preferences.SharedPrefsManager;
import p000.xw4;

/* loaded from: classes2.dex */
public final class StylesInteractor_Factory implements xw4 {
    private final xw4 repositoryProvider;
    private final xw4 sharedPrefsManagerProvider;

    private StylesInteractor_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.repositoryProvider = xw4Var;
        this.sharedPrefsManagerProvider = xw4Var2;
    }

    public static StylesInteractor_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new StylesInteractor_Factory(xw4Var, xw4Var2);
    }

    public static StylesInteractor newInstance(StylesRepository stylesRepository, SharedPrefsManager sharedPrefsManager) {
        return new StylesInteractor(stylesRepository, sharedPrefsManager);
    }

    @Override // p000.yw4
    public StylesInteractor get() {
        return newInstance((StylesRepository) this.repositoryProvider.get(), (SharedPrefsManager) this.sharedPrefsManagerProvider.get());
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository$2$1$emit$1.java =====
package com.wispr.data.styles;

import com.wispr.data.styles.StylesRepository;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.InterfaceC3808vu;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.styles.StylesRepository$2$1", m19201f = "StylesRepository.kt", m19202l = {178, 198}, m19203m = "emit", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesRepository$2$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StylesRepository.C18012.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StylesRepository$2$1$emit$1(StylesRepository.C18012.AnonymousClass1<? super T> anonymousClass1, nv0<? super StylesRepository$2$1$emit$1> nv0Var) {
        super(nv0Var);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((InterfaceC3808vu) null, (nv0<? super Unit>) this);
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository$ensureHydrated$1.java =====
package com.wispr.data.styles;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.styles.StylesRepository", m19201f = "StylesRepository.kt", m19202l = {761, 273}, m19203m = "ensureHydrated", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesRepository$ensureHydrated$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StylesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesRepository$ensureHydrated$1(StylesRepository stylesRepository, nv0<? super StylesRepository$ensureHydrated$1> nv0Var) {
        super(nv0Var);
        this.this$0 = stylesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.ensureHydrated(this);
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository$ensureHydrated$3$1.java =====
package com.wispr.data.styles;

import java.util.Map;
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

@Metadata(m14735d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, m14736d2 = {"<anonymous>", "", "Lcom/wispr/data/styles/StyleCategory;", "Lcom/wispr/data/styles/WritingStyle;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.styles.StylesRepository$ensureHydrated$3$1", m19201f = "StylesRepository.kt", m19202l = {274}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesRepository$ensureHydrated$3$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Map<StyleCategory, ? extends WritingStyle>>, Object> {
    int label;
    final /* synthetic */ StylesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesRepository$ensureHydrated$3$1(StylesRepository stylesRepository, nv0<? super StylesRepository$ensureHydrated$3$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = stylesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new StylesRepository$ensureHydrated$3$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Map<StyleCategory, ? extends WritingStyle>> nv0Var) {
        return ((StylesRepository$ensureHydrated$3$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            StylesRepository stylesRepository = this.this$0;
            this.label = 1;
            obj = stylesRepository.loadStylesFromDb(this);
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
        this.this$0._styles.setValue((Map) obj);
        return obj;
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository$fetchFromBackend$1.java =====
package com.wispr.data.styles;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.styles.StylesRepository", m19201f = "StylesRepository.kt", m19202l = {343}, m19203m = "fetchFromBackend-gIAlu-s", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesRepository$fetchFromBackend$1 extends ContinuationImpl {
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StylesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesRepository$fetchFromBackend$1(StylesRepository stylesRepository, nv0<? super StylesRepository$fetchFromBackend$1> nv0Var) {
        super(nv0Var);
        this.this$0 = stylesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m22701fetchFromBackendgIAlus;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        m22701fetchFromBackendgIAlus = this.this$0.m22701fetchFromBackendgIAlus(false, this);
        return m22701fetchFromBackendgIAlus == CoroutineSingletons.f27361d ? m22701fetchFromBackendgIAlus : Result.m14742a(m22701fetchFromBackendgIAlus);
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository$fetchFromBackend$2.java =====
package com.wispr.data.styles;

import com.squareup.moshi.JsonAdapter;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.flow.openapi.apis.UserManagementApi;
import com.wispr.flow.openapi.models.PersonalizationStyles;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.styles.StylesRepository$fetchFromBackend$2", m19201f = "StylesRepository.kt", m19202l = {361, 363, 406, 411, 471}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesRepository$fetchFromBackend$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends Boolean>>, Object> {
    final /* synthetic */ boolean $force;
    long J$0;
    long J$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ StylesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesRepository$fetchFromBackend$2(StylesRepository stylesRepository, boolean z, nv0<? super StylesRepository$fetchFromBackend$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = stylesRepository;
        this.$force = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        StylesRepository$fetchFromBackend$2 stylesRepository$fetchFromBackend$2 = new StylesRepository$fetchFromBackend$2(this.this$0, this.$force, nv0Var);
        stylesRepository$fetchFromBackend$2.L$0 = obj;
        return stylesRepository$fetchFromBackend$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Result<Boolean>> nv0Var) {
        return ((StylesRepository$fetchFromBackend$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0167 A[Catch: all -> 0x02e9, CancellationException -> 0x0381, TryCatch #2 {CancellationException -> 0x0381, blocks: (B:20:0x004d, B:22:0x0233, B:23:0x023a, B:26:0x029a, B:31:0x02a2, B:32:0x02a9, B:35:0x02bd, B:51:0x0252, B:52:0x025e, B:54:0x0264, B:56:0x0286, B:69:0x008a, B:72:0x01a2, B:74:0x01a8, B:76:0x01b2, B:80:0x01c1, B:83:0x01c7, B:90:0x01bc, B:93:0x0208, B:102:0x00a8, B:105:0x015f, B:109:0x0167, B:111:0x016b, B:113:0x0171, B:115:0x0182, B:119:0x02ef, B:120:0x0304, B:121:0x0307, B:122:0x030f, B:123:0x0310, B:124:0x0318, B:125:0x0319, B:126:0x032f, B:134:0x0140), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0319 A[Catch: all -> 0x0305, CancellationException -> 0x0381, TryCatch #2 {CancellationException -> 0x0381, blocks: (B:20:0x004d, B:22:0x0233, B:23:0x023a, B:26:0x029a, B:31:0x02a2, B:32:0x02a9, B:35:0x02bd, B:51:0x0252, B:52:0x025e, B:54:0x0264, B:56:0x0286, B:69:0x008a, B:72:0x01a2, B:74:0x01a8, B:76:0x01b2, B:80:0x01c1, B:83:0x01c7, B:90:0x01bc, B:93:0x0208, B:102:0x00a8, B:105:0x015f, B:109:0x0167, B:111:0x016b, B:113:0x0171, B:115:0x0182, B:119:0x02ef, B:120:0x0304, B:121:0x0307, B:122:0x030f, B:123:0x0310, B:124:0x0318, B:125:0x0319, B:126:0x032f, B:134:0x0140), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02e3 A[LOOP:0: B:23:0x023a->B:28:0x02e3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x02a0 A[EDGE_INSN: B:29:0x02a0->B:30:0x02a0 BREAK  A[LOOP:0: B:23:0x023a->B:28:0x02e3], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x02a2 A[Catch: all -> 0x028a, CancellationException -> 0x0381, TryCatch #2 {CancellationException -> 0x0381, blocks: (B:20:0x004d, B:22:0x0233, B:23:0x023a, B:26:0x029a, B:31:0x02a2, B:32:0x02a9, B:35:0x02bd, B:51:0x0252, B:52:0x025e, B:54:0x0264, B:56:0x0286, B:69:0x008a, B:72:0x01a2, B:74:0x01a8, B:76:0x01b2, B:80:0x01c1, B:83:0x01c7, B:90:0x01bc, B:93:0x0208, B:102:0x00a8, B:105:0x015f, B:109:0x0167, B:111:0x016b, B:113:0x0171, B:115:0x0182, B:119:0x02ef, B:120:0x0304, B:121:0x0307, B:122:0x030f, B:123:0x0310, B:124:0x0318, B:125:0x0319, B:126:0x032f, B:134:0x0140), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a8 A[Catch: all -> 0x0096, CancellationException -> 0x0381, TryCatch #2 {CancellationException -> 0x0381, blocks: (B:20:0x004d, B:22:0x0233, B:23:0x023a, B:26:0x029a, B:31:0x02a2, B:32:0x02a9, B:35:0x02bd, B:51:0x0252, B:52:0x025e, B:54:0x0264, B:56:0x0286, B:69:0x008a, B:72:0x01a2, B:74:0x01a8, B:76:0x01b2, B:80:0x01c1, B:83:0x01c7, B:90:0x01bc, B:93:0x0208, B:102:0x00a8, B:105:0x015f, B:109:0x0167, B:111:0x016b, B:113:0x0171, B:115:0x0182, B:119:0x02ef, B:120:0x0304, B:121:0x0307, B:122:0x030f, B:123:0x0310, B:124:0x0318, B:125:0x0319, B:126:0x032f, B:134:0x0140), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0207  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x01fa -> B:67:0x01fe). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons;
        long j;
        long j2;
        Object m14747a;
        long j3;
        long j4;
        CoroutineSingletons coroutineSingletons2;
        boolean z;
        Object retryPendingSyncs;
        Object m5143r0;
        long j5;
        long j6;
        UserManagementApi userManagementApi;
        Object userPreference;
        ?? r12;
        StylesRepository stylesRepository;
        long j7;
        n55 n55Var;
        Map extractPreferencesMap;
        JsonAdapter stylesAdapter;
        PersonalizationStyles personalizationStyles;
        Map map;
        Iterator it;
        Map map2;
        String str;
        CoroutineSingletons coroutineSingletons3;
        CoroutineSingletons coroutineSingletons4;
        Object loadStylesFromDb;
        String str2;
        StyleCategory styleCategory;
        WritingStyle defaultStyle;
        StyleDao styleDao;
        CoroutineSingletons coroutineSingletons5;
        StyleEntity from;
        CoroutineSingletons coroutineSingletons6;
        MutableStateFlow mutableStateFlow;
        Object value;
        Map map3;
        CoroutineScope coroutineScope;
        Map map4;
        Map map5;
        CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.f27361d;
        ?? r5 = this.label;
        ?? r10 = 1;
        try {
            try {
            } catch (Throwable th) {
                th = th;
                coroutineSingletons = coroutineSingletons7;
                j = r5;
                j2 = r12;
            }
            if (r5 == 0) {
                AbstractC3244b.m14748b(obj);
                long currentTimeMillis = System.currentTimeMillis();
                long j8 = this.this$0.lastSyncTimestamp.get();
                if (!this.$force) {
                    long j9 = currentTimeMillis - j8;
                    if (j9 < 3600000) {
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope2), "Skipping styles sync — last sync was " + j9 + "ms ago");
                        u55 u55Var = Result.f27295e;
                        return Result.m14742a(Boolean.FALSE);
                    }
                }
                if (!this.this$0.lastSyncTimestamp.compareAndSet(j8, currentTimeMillis)) {
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope2), "Skipping styles sync — concurrent sync already in flight");
                    u55 u55Var2 = Result.f27295e;
                    return Result.m14742a(Boolean.FALSE);
                }
                AuthenticatorRepository authenticatorRepository = this.this$0.authenticatorRepository;
                this.L$0 = coroutineScope2;
                this.J$0 = currentTimeMillis;
                this.J$1 = j8;
                this.label = 1;
                m5143r0 = authenticatorRepository.m5143r0(this);
                if (m5143r0 != coroutineSingletons7) {
                    j5 = currentTimeMillis;
                    j6 = j8;
                }
                return coroutineSingletons7;
            }
            if (r5 == 1) {
                long j10 = this.J$1;
                j5 = this.J$0;
                AbstractC3244b.m14748b(obj);
                m5143r0 = obj;
                j6 = j10;
            } else if (r5 == 2) {
                long j11 = this.J$1;
                long j12 = this.J$0;
                stylesRepository = (StylesRepository) this.L$2;
                String str3 = (String) this.L$1;
                AbstractC3244b.m14748b(obj);
                j7 = j12;
                r12 = str3;
                userPreference = obj;
                r5 = j11;
                try {
                    n55Var = (n55) userPreference;
                    try {
                        if (n55Var.f31929a.f33011U) {
                            throw new StylesSyncException("Failed to fetch preferences: " + n55Var.f31929a.f33015v);
                        }
                        Object obj2 = n55Var.f31930b;
                        if (obj2 == null) {
                            throw new StylesSyncException("Empty preferences response body");
                        }
                        extractPreferencesMap = stylesRepository.extractPreferencesMap(obj2);
                        if (extractPreferencesMap == null) {
                            throw new StylesSyncException("Preferences missing from response");
                        }
                        stylesAdapter = stylesRepository.getStylesAdapter();
                        stylesAdapter.getClass();
                        Object parsePersonalizationStyles = StyleCompletionSyncKt.parsePersonalizationStyles(extractPreferencesMap, stylesAdapter);
                        Throwable m14743b = Result.m14743b(parsePersonalizationStyles);
                        if (m14743b != null) {
                            throw new StylesSyncException("Unparseable personalization styles: " + m14743b.getMessage());
                        }
                        personalizationStyles = (PersonalizationStyles) parsePersonalizationStyles;
                        map = (Map) stylesRepository._styles.getValue();
                        it = StyleCategory.getEntries().iterator();
                        j3 = j7;
                        long j13 = r5;
                        map2 = extractPreferencesMap;
                        str = r12;
                        j4 = j13;
                        if (!it.hasNext()) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = r5;
                        j2 = j7;
                        coroutineSingletons = r10;
                        u55 u55Var3 = Result.f27295e;
                        m14747a = AbstractC3244b.m14747a(th);
                        j3 = j2;
                        j4 = j;
                        coroutineSingletons2 = coroutineSingletons;
                        z = m14747a instanceof Result.Failure;
                        if (z) {
                        }
                        if (!z) {
                        }
                        u55 u55Var4 = Result.f27295e;
                        if (!(m14747a instanceof Result.Failure)) {
                        }
                        return Result.m14742a(m14747a);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r10 = coroutineSingletons7;
                }
            } else {
                if (r5 != 3) {
                    if (r5 != 4) {
                        if (r5 != 5) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        m14747a = this.L$2;
                        AbstractC3244b.m14748b(obj);
                        u55 u55Var42 = Result.f27295e;
                        if (!(m14747a instanceof Result.Failure)) {
                            m14747a = Boolean.TRUE;
                        }
                        return Result.m14742a(m14747a);
                    }
                    j = this.J$1;
                    long j14 = this.J$0;
                    Map map6 = (Map) this.L$7;
                    Map map7 = (Map) this.L$4;
                    StylesRepository stylesRepository2 = (StylesRepository) this.L$2;
                    str2 = (String) this.L$1;
                    try {
                        AbstractC3244b.m14748b(obj);
                        coroutineSingletons4 = coroutineSingletons7;
                        j3 = j14;
                        j4 = j;
                        stylesRepository = stylesRepository2;
                        map2 = map7;
                        map = map6;
                        loadStylesFromDb = obj;
                        Map map8 = (Map) loadStylesFromDb;
                        mutableStateFlow = stylesRepository._styles;
                        while (true) {
                            value = mutableStateFlow.getValue();
                            map3 = (Map) value;
                            if (map3 != null) {
                                coroutineScope = coroutineScope2;
                                map4 = map2;
                                map5 = null;
                            } else if (map == null || map3 == map) {
                                coroutineScope = coroutineScope2;
                                map4 = map2;
                                map5 = map8;
                            } else {
                                map5 = C3248c.m14850r(map8);
                                Iterator it2 = map3.entrySet().iterator();
                                while (it2.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it2.next();
                                    CoroutineScope coroutineScope3 = coroutineScope2;
                                    StyleCategory styleCategory2 = (StyleCategory) entry.getKey();
                                    Map map9 = map2;
                                    WritingStyle writingStyle = (WritingStyle) entry.getValue();
                                    Iterator it3 = it2;
                                    if (map.get(styleCategory2) != writingStyle) {
                                        map5.put(styleCategory2, writingStyle);
                                    }
                                    map2 = map9;
                                    it2 = it3;
                                    coroutineScope2 = coroutineScope3;
                                }
                                coroutineScope = coroutineScope2;
                                map4 = map2;
                            }
                            if (!mutableStateFlow.mo15491d(value, map5)) {
                                break;
                            }
                            map2 = map4;
                            coroutineScope2 = coroutineScope;
                        }
                        if (str2 != null) {
                            stylesRepository.reconcileCompletion(str2, StyleCompletionSyncKt.readServerCompletion(map4));
                        }
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Synced styles from backend (" + map8.size() + " categor" + (map8.size() != 1 ? "y" : "ies") + ")");
                        m14747a = Unit.f27308a;
                        u55 u55Var5 = Result.f27295e;
                        coroutineSingletons2 = coroutineSingletons4;
                    } catch (Throwable th4) {
                        th = th4;
                        coroutineSingletons = coroutineSingletons7;
                        j2 = j14;
                        u55 u55Var32 = Result.f27295e;
                        m14747a = AbstractC3244b.m14747a(th);
                        j3 = j2;
                        j4 = j;
                        coroutineSingletons2 = coroutineSingletons;
                        z = m14747a instanceof Result.Failure;
                        if (z) {
                        }
                        if (!z) {
                        }
                        u55 u55Var422 = Result.f27295e;
                        if (!(m14747a instanceof Result.Failure)) {
                        }
                        return Result.m14742a(m14747a);
                    }
                    z = m14747a instanceof Result.Failure;
                    if (z) {
                        this.this$0.lastSyncTimestamp.compareAndSet(j3, j4);
                    }
                    if (!z) {
                        StylesRepository stylesRepository3 = this.this$0;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = m14747a;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.L$9 = null;
                        this.L$10 = null;
                        this.L$11 = null;
                        this.L$12 = null;
                        this.J$0 = j3;
                        this.J$1 = j4;
                        this.label = 5;
                        retryPendingSyncs = stylesRepository3.retryPendingSyncs(this);
                        if (retryPendingSyncs == coroutineSingletons2) {
                            return coroutineSingletons2;
                        }
                    }
                    u55 u55Var4222 = Result.f27295e;
                    if (!(m14747a instanceof Result.Failure)) {
                    }
                    return Result.m14742a(m14747a);
                }
                j4 = this.J$1;
                j3 = this.J$0;
                it = (Iterator) this.L$9;
                map = (Map) this.L$7;
                PersonalizationStyles personalizationStyles2 = (PersonalizationStyles) this.L$6;
                Map map10 = (Map) this.L$4;
                StylesRepository stylesRepository4 = (StylesRepository) this.L$2;
                String str4 = (String) this.L$1;
                try {
                    AbstractC3244b.m14748b(obj);
                    personalizationStyles = personalizationStyles2;
                    map2 = map10;
                    stylesRepository = stylesRepository4;
                    str = str4;
                    coroutineSingletons6 = coroutineSingletons7;
                    coroutineSingletons7 = coroutineSingletons6;
                } catch (Throwable th5) {
                    th = th5;
                    coroutineSingletons3 = coroutineSingletons7;
                    j = j4;
                    j2 = j3;
                    coroutineSingletons = coroutineSingletons3;
                    u55 u55Var322 = Result.f27295e;
                    m14747a = AbstractC3244b.m14747a(th);
                    j3 = j2;
                    j4 = j;
                    coroutineSingletons2 = coroutineSingletons;
                    z = m14747a instanceof Result.Failure;
                    if (z) {
                    }
                    if (!z) {
                    }
                    u55 u55Var42222 = Result.f27295e;
                    if (!(m14747a instanceof Result.Failure)) {
                    }
                    return Result.m14742a(m14747a);
                }
                if (!it.hasNext()) {
                    try {
                        styleCategory = (StyleCategory) it.next();
                    } catch (Throwable th6) {
                        th = th6;
                        coroutineSingletons3 = coroutineSingletons5;
                        j = j4;
                        j2 = j3;
                        coroutineSingletons = coroutineSingletons3;
                        u55 u55Var3222 = Result.f27295e;
                        m14747a = AbstractC3244b.m14747a(th);
                        j3 = j2;
                        j4 = j;
                        coroutineSingletons2 = coroutineSingletons;
                        z = m14747a instanceof Result.Failure;
                        if (z) {
                        }
                        if (!z) {
                        }
                        u55 u55Var422222 = Result.f27295e;
                        if (!(m14747a instanceof Result.Failure)) {
                        }
                        return Result.m14742a(m14747a);
                    }
                    if (personalizationStyles != null) {
                        defaultStyle = stylesRepository.extractStyleForCategory(personalizationStyles, styleCategory);
                        if (defaultStyle == null) {
                        }
                        WritingStyle writingStyle2 = defaultStyle;
                        styleDao = stylesRepository.styleDao;
                        coroutineSingletons5 = coroutineSingletons7;
                        from = StyleEntity.INSTANCE.from(styleCategory, writingStyle2, false);
                        this.L$0 = coroutineScope2;
                        this.L$1 = str;
                        this.L$2 = stylesRepository;
                        this.L$3 = null;
                        this.L$4 = map2;
                        this.L$5 = null;
                        this.L$6 = personalizationStyles;
                        this.L$7 = map;
                        this.L$8 = null;
                        this.L$9 = it;
                        this.L$10 = null;
                        this.L$11 = null;
                        this.L$12 = null;
                        this.J$0 = j3;
                        this.J$1 = j4;
                        this.label = 3;
                        coroutineSingletons6 = coroutineSingletons5;
                        if (styleDao.upsertIfNotPending(from, this) == coroutineSingletons6) {
                            return coroutineSingletons6;
                        }
                        coroutineSingletons7 = coroutineSingletons6;
                        if (!it.hasNext()) {
                            coroutineSingletons4 = coroutineSingletons7;
                            try {
                                this.L$0 = coroutineScope2;
                                this.L$1 = str;
                                this.L$2 = stylesRepository;
                                this.L$3 = null;
                                this.L$4 = map2;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.L$7 = map;
                                this.L$8 = null;
                                this.L$9 = null;
                                this.L$10 = null;
                                this.L$11 = null;
                                this.L$12 = null;
                                this.J$0 = j3;
                                this.J$1 = j4;
                                this.label = 4;
                                loadStylesFromDb = stylesRepository.loadStylesFromDb(this);
                            } catch (Throwable th7) {
                                th = th7;
                                coroutineSingletons3 = coroutineSingletons4;
                                j = j4;
                                j2 = j3;
                                coroutineSingletons = coroutineSingletons3;
                                u55 u55Var32222 = Result.f27295e;
                                m14747a = AbstractC3244b.m14747a(th);
                                j3 = j2;
                                j4 = j;
                                coroutineSingletons2 = coroutineSingletons;
                                z = m14747a instanceof Result.Failure;
                                if (z) {
                                }
                                if (!z) {
                                }
                                u55 u55Var4222222 = Result.f27295e;
                                if (!(m14747a instanceof Result.Failure)) {
                                }
                                return Result.m14742a(m14747a);
                            }
                            if (loadStylesFromDb == coroutineSingletons4) {
                                return coroutineSingletons4;
                            }
                            str2 = str;
                            coroutineSingletons4 = coroutineSingletons4;
                            Map map82 = (Map) loadStylesFromDb;
                            mutableStateFlow = stylesRepository._styles;
                            while (true) {
                                value = mutableStateFlow.getValue();
                                map3 = (Map) value;
                                if (map3 != null) {
                                }
                                if (!mutableStateFlow.mo15491d(value, map5)) {
                                }
                                map2 = map4;
                                coroutineScope2 = coroutineScope;
                            }
                            if (str2 != null) {
                            }
                            if (map82.size() != 1) {
                            }
                            FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Synced styles from backend (" + map82.size() + " categor" + (map82.size() != 1 ? "y" : "ies") + ")");
                            m14747a = Unit.f27308a;
                            u55 u55Var52 = Result.f27295e;
                            coroutineSingletons2 = coroutineSingletons4;
                            z = m14747a instanceof Result.Failure;
                            if (z) {
                            }
                            if (!z) {
                            }
                            u55 u55Var42222222 = Result.f27295e;
                            if (!(m14747a instanceof Result.Failure)) {
                            }
                            return Result.m14742a(m14747a);
                        }
                    }
                    defaultStyle = styleCategory.getDefaultStyle();
                    WritingStyle writingStyle22 = defaultStyle;
                    styleDao = stylesRepository.styleDao;
                    coroutineSingletons5 = coroutineSingletons7;
                    from = StyleEntity.INSTANCE.from(styleCategory, writingStyle22, false);
                    this.L$0 = coroutineScope2;
                    this.L$1 = str;
                    this.L$2 = stylesRepository;
                    this.L$3 = null;
                    this.L$4 = map2;
                    this.L$5 = null;
                    this.L$6 = personalizationStyles;
                    this.L$7 = map;
                    this.L$8 = null;
                    this.L$9 = it;
                    this.L$10 = null;
                    this.L$11 = null;
                    this.L$12 = null;
                    this.J$0 = j3;
                    this.J$1 = j4;
                    this.label = 3;
                    coroutineSingletons6 = coroutineSingletons5;
                    if (styleDao.upsertIfNotPending(from, this) == coroutineSingletons6) {
                    }
                    coroutineSingletons7 = coroutineSingletons6;
                    if (!it.hasNext()) {
                    }
                }
            }
            String str5 = (String) m5143r0;
            StylesRepository stylesRepository5 = this.this$0;
            u55 u55Var6 = Result.f27295e;
            userManagementApi = stylesRepository5.userManagementApi;
            this.L$0 = coroutineScope2;
            this.L$1 = str5;
            this.L$2 = stylesRepository5;
            this.J$0 = j5;
            this.J$1 = j6;
            this.label = 2;
            userPreference = userManagementApi.getUserPreference(this);
            if (userPreference != coroutineSingletons7) {
                long j15 = j5;
                r12 = str5;
                stylesRepository = stylesRepository5;
                j7 = j15;
                r5 = j6;
                n55Var = (n55) userPreference;
                if (n55Var.f31929a.f33011U) {
                }
            }
            return coroutineSingletons7;
        } catch (CancellationException e) {
            throw e;
        }
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository$launchCompletionPost$1.java =====
package com.wispr.data.styles;

import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.styles.StylesRepository$launchCompletionPost$1", m19201f = "StylesRepository.kt", m19202l = {719}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesRepository$launchCompletionPost$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ String $userId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StylesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesRepository$launchCompletionPost$1(StylesRepository stylesRepository, String str, nv0<? super StylesRepository$launchCompletionPost$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = stylesRepository;
        this.$userId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        StylesRepository$launchCompletionPost$1 stylesRepository$launchCompletionPost$1 = new StylesRepository$launchCompletionPost$1(this.this$0, this.$userId, nv0Var);
        stylesRepository$launchCompletionPost$1.L$0 = obj;
        return stylesRepository$launchCompletionPost$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((StylesRepository$launchCompletionPost$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        Object postCompletion;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StylesRepository stylesRepository = this.this$0;
                String str = this.$userId;
                u55 u55Var = Result.f27295e;
                this.L$0 = coroutineScope;
                this.label = 1;
                postCompletion = stylesRepository.postCompletion(str, this);
                if (postCompletion == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            m14747a = Unit.f27308a;
            u55 u55Var2 = Result.f27295e;
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            u55 u55Var3 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope), "Error syncing Styles completion to backend", m14743b);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository$loadStylesFromDb$1.java =====
package com.wispr.data.styles;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.styles.StylesRepository", m19201f = "StylesRepository.kt", m19202l = {669}, m19203m = "loadStylesFromDb", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesRepository$loadStylesFromDb$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StylesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesRepository$loadStylesFromDb$1(StylesRepository stylesRepository, nv0<? super StylesRepository$loadStylesFromDb$1> nv0Var) {
        super(nv0Var);
        this.this$0 = stylesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object loadStylesFromDb;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        loadStylesFromDb = this.this$0.loadStylesFromDb(this);
        return loadStylesFromDb;
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository$onAppForegrounded$1.java =====
package com.wispr.data.styles;

import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.db0;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.styles.StylesRepository$onAppForegrounded$1", m19201f = "StylesRepository.kt", m19202l = {483}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesRepository$onAppForegrounded$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StylesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesRepository$onAppForegrounded$1(StylesRepository stylesRepository, nv0<? super StylesRepository$onAppForegrounded$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = stylesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        StylesRepository$onAppForegrounded$1 stylesRepository$onAppForegrounded$1 = new StylesRepository$onAppForegrounded$1(this.this$0, nv0Var);
        stylesRepository$onAppForegrounded$1.L$0 = obj;
        return stylesRepository$onAppForegrounded$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((StylesRepository$onAppForegrounded$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m22703syncIfChangedIoAF18A;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            StylesRepository stylesRepository = this.this$0;
            this.L$0 = coroutineScope;
            this.label = 1;
            m22703syncIfChangedIoAF18A = stylesRepository.m22703syncIfChangedIoAF18A(this);
            if (m22703syncIfChangedIoAF18A == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            m22703syncIfChangedIoAF18A = ((Result) obj).f27296d;
        }
        Throwable m14743b = Result.m14743b(m22703syncIfChangedIoAF18A);
        if (m14743b != null) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), db0.m9159i("Foreground styles sync check failed: ", m14743b.getMessage()), (Throwable) null, 4, (Object) null);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository$postCompletion$1.java =====
package com.wispr.data.styles;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.styles.StylesRepository", m19201f = "StylesRepository.kt", m19202l = {760, 727, 735}, m19203m = "postCompletion", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesRepository$postCompletion$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StylesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesRepository$postCompletion$1(StylesRepository stylesRepository, nv0<? super StylesRepository$postCompletion$1> nv0Var) {
        super(nv0Var);
        this.this$0 = stylesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object postCompletion;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        postCompletion = this.this$0.postCompletion(null, this);
        return postCompletion;
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository$postPendingStyles$1.java =====
package com.wispr.data.styles;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.styles.StylesRepository", m19201f = "StylesRepository.kt", m19202l = {760, 610, 615, 621}, m19203m = "postPendingStyles", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesRepository$postPendingStyles$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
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
    final /* synthetic */ StylesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesRepository$postPendingStyles$1(StylesRepository stylesRepository, nv0<? super StylesRepository$postPendingStyles$1> nv0Var) {
        super(nv0Var);
        this.this$0 = stylesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object postPendingStyles;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        postPendingStyles = this.this$0.postPendingStyles(this);
        return postPendingStyles;
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository$retryPendingSyncs$1.java =====
package com.wispr.data.styles;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.styles.StylesRepository", m19201f = "StylesRepository.kt", m19202l = {580, 587}, m19203m = "retryPendingSyncs", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesRepository$retryPendingSyncs$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StylesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesRepository$retryPendingSyncs$1(StylesRepository stylesRepository, nv0<? super StylesRepository$retryPendingSyncs$1> nv0Var) {
        super(nv0Var);
        this.this$0 = stylesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object retryPendingSyncs;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        retryPendingSyncs = this.this$0.retryPendingSyncs(this);
        return retryPendingSyncs;
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository$snapshotStylesForPost$1.java =====
package com.wispr.data.styles;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.styles.StylesRepository", m19201f = "StylesRepository.kt", m19202l = {632}, m19203m = "snapshotStylesForPost", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesRepository$snapshotStylesForPost$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StylesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesRepository$snapshotStylesForPost$1(StylesRepository stylesRepository, nv0<? super StylesRepository$snapshotStylesForPost$1> nv0Var) {
        super(nv0Var);
        this.this$0 = stylesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object snapshotStylesForPost;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        snapshotStylesForPost = this.this$0.snapshotStylesForPost(this);
        return snapshotStylesForPost;
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository$syncFromBackend$1.java =====
package com.wispr.data.styles;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.styles.StylesRepository", m19201f = "StylesRepository.kt", m19202l = {340}, m19203m = "syncFromBackend-gIAlu-s", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesRepository$syncFromBackend$1 extends ContinuationImpl {
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StylesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesRepository$syncFromBackend$1(StylesRepository stylesRepository, nv0<? super StylesRepository$syncFromBackend$1> nv0Var) {
        super(nv0Var);
        this.this$0 = stylesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22704syncFromBackendgIAlus = this.this$0.m22704syncFromBackendgIAlus(false, this);
        return m22704syncFromBackendgIAlus == CoroutineSingletons.f27361d ? m22704syncFromBackendgIAlus : Result.m14742a(m22704syncFromBackendgIAlus);
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository$syncIfChanged$1.java =====
package com.wispr.data.styles;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.styles.StylesRepository", m19201f = "StylesRepository.kt", m19202l = {487}, m19203m = "syncIfChanged-IoAF18A", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesRepository$syncIfChanged$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StylesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesRepository$syncIfChanged$1(StylesRepository stylesRepository, nv0<? super StylesRepository$syncIfChanged$1> nv0Var) {
        super(nv0Var);
        this.this$0 = stylesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m22703syncIfChangedIoAF18A;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        m22703syncIfChangedIoAF18A = this.this$0.m22703syncIfChangedIoAF18A(this);
        return m22703syncIfChangedIoAF18A == CoroutineSingletons.f27361d ? m22703syncIfChangedIoAF18A : Result.m14742a(m22703syncIfChangedIoAF18A);
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository$syncIfChanged$2.java =====
package com.wispr.data.styles;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.data.sync.SyncResources;
import com.wispr.flow.openapi.apis.SyncApi;
import com.wispr.flow.openapi.models.SyncCheckResponse;
import com.wispr.shared.preferences.PreferenceKeys;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.styles.StylesRepository$syncIfChanged$2", m19201f = "StylesRepository.kt", m19202l = {488, 490, 498, 503, 505}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesRepository$syncIfChanged$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends Unit>>, Object> {
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    final /* synthetic */ StylesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesRepository$syncIfChanged$2(StylesRepository stylesRepository, nv0<? super StylesRepository$syncIfChanged$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = stylesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new StylesRepository$syncIfChanged$2(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Result<Unit>> nv0Var) {
        return ((StylesRepository$syncIfChanged$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x017b, code lost:
    
        if (r0 == r1) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00a6, code lost:
    
        if (r2 == r1) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0096, code lost:
    
        if (r2.m5112O(r20) == r1) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x015e A[Catch: all -> 0x0195, CancellationException -> 0x01a1, TryCatch #2 {CancellationException -> 0x01a1, all -> 0x0195, blocks: (B:10:0x002c, B:12:0x017e, B:14:0x0184, B:15:0x0190, B:23:0x0055, B:25:0x0153, B:27:0x015e, B:31:0x0075, B:33:0x0102, B:35:0x010a, B:37:0x0110, B:38:0x011a, B:41:0x0122, B:43:0x012e, B:46:0x0135, B:64:0x00e3), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0121  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        Object m5143r0;
        String str;
        AtomicLong atomicLong;
        int i;
        AtomicLong atomicLong2;
        StylesRepository stylesRepository;
        SyncApi syncApi;
        Object checkSync;
        long j;
        long j2;
        n55 n55Var;
        String str2;
        SharedPrefsManager sharedPrefsManager;
        Object m22701fetchFromBackendgIAlus;
        long j3;
        String str3;
        Object obj2;
        int i2;
        StylesRepository stylesRepository2;
        Map<String, String> timestamps;
        boolean booleanValue;
        Object m5143r02;
        SharedPrefsManager sharedPrefsManager2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i3 = this.label;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            u55 u55Var = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        if (i3 == 0) {
            AbstractC3244b.m14748b(obj);
            AuthenticatorRepository authenticatorRepository = this.this$0.authenticatorRepository;
            this.label = 1;
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    AbstractC3244b.m14748b(obj);
                    m5143r0 = obj;
                    str = (String) m5143r0;
                    if (str == null) {
                        u55 u55Var2 = Result.f27295e;
                        return Result.m14742a(Unit.f27308a);
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    atomicLong = this.this$0.lastSyncCheckTimestamp;
                    long j4 = atomicLong.get();
                    i = currentTimeMillis - j4 < 30000 ? 1 : 0;
                    if (i == 0) {
                        atomicLong2 = this.this$0.lastSyncCheckTimestamp;
                        if (atomicLong2.compareAndSet(j4, currentTimeMillis)) {
                            stylesRepository = this.this$0;
                            u55 u55Var3 = Result.f27295e;
                            syncApi = stylesRepository.syncApi;
                            this.L$0 = str;
                            this.L$1 = stylesRepository;
                            this.J$0 = currentTimeMillis;
                            this.J$1 = j4;
                            this.I$0 = i;
                            this.label = 3;
                            checkSync = syncApi.checkSync(this);
                            if (checkSync == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            j = currentTimeMillis;
                            j2 = j4;
                            n55Var = (n55) checkSync;
                            SyncCheckResponse syncCheckResponse = (SyncCheckResponse) n55Var.f31930b;
                            if (syncCheckResponse != null) {
                            }
                            if (n55Var.f31929a.f33011U) {
                            }
                            sharedPrefsManager = stylesRepository.sharedPrefsManager;
                            String string$default = SharedPrefsManager.getString$default(sharedPrefsManager, PreferenceKeys.KEY_STYLES_SYNC_MARKER, null, 2, null);
                            if (str2 != null) {
                                this.L$0 = str;
                                this.L$1 = stylesRepository;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.L$4 = str2;
                                this.J$0 = j;
                                this.J$1 = j2;
                                this.I$0 = i;
                                this.label = 4;
                                m22701fetchFromBackendgIAlus = stylesRepository.m22701fetchFromBackendgIAlus(true, this);
                                if (m22701fetchFromBackendgIAlus != coroutineSingletons) {
                                }
                            }
                            m14747a = Unit.f27308a;
                            u55 u55Var4 = Result.f27295e;
                            return Result.m14742a(m14747a);
                        }
                    }
                    u55 u55Var5 = Result.f27295e;
                    return Result.m14742a(Unit.f27308a);
                }
                if (i3 == 3) {
                    i = this.I$0;
                    j2 = this.J$1;
                    j = this.J$0;
                    StylesRepository stylesRepository3 = (StylesRepository) this.L$1;
                    str = (String) this.L$0;
                    AbstractC3244b.m14748b(obj);
                    stylesRepository = stylesRepository3;
                    checkSync = obj;
                    n55Var = (n55) checkSync;
                    SyncCheckResponse syncCheckResponse2 = (SyncCheckResponse) n55Var.f31930b;
                    str2 = (syncCheckResponse2 != null || (timestamps = syncCheckResponse2.getTimestamps()) == null) ? null : timestamps.get(SyncResources.PREFERENCES);
                    if (n55Var.f31929a.f33011U) {
                        str2 = null;
                    }
                    sharedPrefsManager = stylesRepository.sharedPrefsManager;
                    String string$default2 = SharedPrefsManager.getString$default(sharedPrefsManager, PreferenceKeys.KEY_STYLES_SYNC_MARKER, null, 2, null);
                    if (str2 != null && StyleCompletionSyncKt.shouldSyncAfterCheck(str2, string$default2)) {
                        this.L$0 = str;
                        this.L$1 = stylesRepository;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = str2;
                        this.J$0 = j;
                        this.J$1 = j2;
                        this.I$0 = i;
                        this.label = 4;
                        m22701fetchFromBackendgIAlus = stylesRepository.m22701fetchFromBackendgIAlus(true, this);
                        if (m22701fetchFromBackendgIAlus != coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        j3 = j;
                        str3 = str;
                        obj2 = m22701fetchFromBackendgIAlus;
                        i2 = i;
                        stylesRepository2 = stylesRepository;
                        AbstractC3244b.m14748b(obj2);
                        booleanValue = ((Boolean) obj2).booleanValue();
                        if (booleanValue) {
                        }
                    }
                    m14747a = Unit.f27308a;
                    u55 u55Var42 = Result.f27295e;
                    return Result.m14742a(m14747a);
                }
                if (i3 != 4) {
                    if (i3 != 5) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    String str4 = (String) this.L$4;
                    stylesRepository2 = (StylesRepository) this.L$1;
                    String str5 = (String) this.L$0;
                    AbstractC3244b.m14748b(obj);
                    str3 = str5;
                    str2 = str4;
                    m5143r02 = obj;
                    if (Intrinsics.m14858c(m5143r02, str3)) {
                        sharedPrefsManager2 = stylesRepository2.sharedPrefsManager;
                        SharedPrefsManager.putString$default(sharedPrefsManager2, PreferenceKeys.KEY_STYLES_SYNC_MARKER, str2, false, 4, null);
                    }
                    m14747a = Unit.f27308a;
                    u55 u55Var422 = Result.f27295e;
                    return Result.m14742a(m14747a);
                }
                int i4 = this.I$0;
                long j5 = this.J$1;
                j3 = this.J$0;
                String str6 = (String) this.L$4;
                StylesRepository stylesRepository4 = (StylesRepository) this.L$1;
                str3 = (String) this.L$0;
                AbstractC3244b.m14748b(obj);
                obj2 = ((Result) obj).f27296d;
                str2 = str6;
                i2 = i4;
                stylesRepository2 = stylesRepository4;
                j2 = j5;
                AbstractC3244b.m14748b(obj2);
                booleanValue = ((Boolean) obj2).booleanValue();
                if (booleanValue) {
                    AuthenticatorRepository authenticatorRepository2 = stylesRepository2.authenticatorRepository;
                    this.L$0 = str3;
                    this.L$1 = stylesRepository2;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = str2;
                    this.J$0 = j3;
                    this.J$1 = j2;
                    this.I$0 = i2;
                    this.Z$0 = booleanValue;
                    this.label = 5;
                    m5143r02 = authenticatorRepository2.m5143r0(this);
                }
                m14747a = Unit.f27308a;
                u55 u55Var4222 = Result.f27295e;
                return Result.m14742a(m14747a);
            }
            AbstractC3244b.m14748b(obj);
        }
        AuthenticatorRepository authenticatorRepository3 = this.this$0.authenticatorRepository;
        this.label = 2;
        m5143r0 = authenticatorRepository3.m5143r0(this);
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository$updateStyle$1.java =====
package com.wispr.data.styles;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.styles.StylesRepository", m19201f = "StylesRepository.kt", m19202l = {527}, m19203m = "updateStyle-0E7RQCE", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesRepository$updateStyle$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StylesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesRepository$updateStyle$1(StylesRepository stylesRepository, nv0<? super StylesRepository$updateStyle$1> nv0Var) {
        super(nv0Var);
        this.this$0 = stylesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22705updateStyle0E7RQCE = this.this$0.m22705updateStyle0E7RQCE(null, null, this);
        return m22705updateStyle0E7RQCE == CoroutineSingletons.f27361d ? m22705updateStyle0E7RQCE : Result.m14742a(m22705updateStyle0E7RQCE);
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository$updateStyle$2$1$2.java =====
package com.wispr.data.styles;

import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.styles.StylesRepository$updateStyle$2$1$2", m19201f = "StylesRepository.kt", m19202l = {561}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesRepository$updateStyle$2$1$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StylesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesRepository$updateStyle$2$1$2(StylesRepository stylesRepository, nv0<? super StylesRepository$updateStyle$2$1$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = stylesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        StylesRepository$updateStyle$2$1$2 stylesRepository$updateStyle$2$1$2 = new StylesRepository$updateStyle$2$1$2(this.this$0, nv0Var);
        stylesRepository$updateStyle$2$1$2.L$0 = obj;
        return stylesRepository$updateStyle$2$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((StylesRepository$updateStyle$2$1$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        Object postPendingStyles;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StylesRepository stylesRepository = this.this$0;
                u55 u55Var = Result.f27295e;
                this.L$0 = coroutineScope;
                this.label = 1;
                postPendingStyles = stylesRepository.postPendingStyles(this);
                if (postPendingStyles == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            m14747a = Unit.f27308a;
            u55 u55Var2 = Result.f27295e;
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            u55 u55Var3 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope), "Error syncing style update to backend", m14743b);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository$updateStyle$2.java =====
package com.wispr.data.styles;

import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.styles.StylesRepository$updateStyle$2", m19201f = "StylesRepository.kt", m19202l = {535, 539}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class StylesRepository$updateStyle$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends Unit>>, Object> {
    final /* synthetic */ StyleCategory $category;
    final /* synthetic */ WritingStyle $style;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ StylesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesRepository$updateStyle$2(StylesRepository stylesRepository, StyleCategory styleCategory, WritingStyle writingStyle, nv0<? super StylesRepository$updateStyle$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = stylesRepository;
        this.$category = styleCategory;
        this.$style = writingStyle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        StylesRepository$updateStyle$2 stylesRepository$updateStyle$2 = new StylesRepository$updateStyle$2(this.this$0, this.$category, this.$style, nv0Var);
        stylesRepository$updateStyle$2.L$0 = obj;
        return stylesRepository$updateStyle$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Result<Unit>> nv0Var) {
        return ((StylesRepository$updateStyle$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d5  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        StylesRepository stylesRepository;
        Object ensureHydrated;
        StyleCategory styleCategory;
        WritingStyle writingStyle;
        StylesRepository stylesRepository2;
        StyleCategory styleCategory2;
        Map map;
        MutableStateFlow mutableStateFlow;
        Object value;
        Map map2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            u55 u55Var = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            stylesRepository = this.this$0;
            StyleCategory styleCategory3 = this.$category;
            WritingStyle writingStyle2 = this.$style;
            u55 u55Var2 = Result.f27295e;
            this.L$0 = coroutineScope;
            this.L$1 = stylesRepository;
            this.L$2 = styleCategory3;
            this.L$3 = writingStyle2;
            this.label = 1;
            ensureHydrated = stylesRepository.ensureHydrated(this);
            if (ensureHydrated == coroutineSingletons) {
                return coroutineSingletons;
            }
            styleCategory = styleCategory3;
            writingStyle = writingStyle2;
        } else {
            if (i != 1) {
                if (i != 2) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                map = (Map) this.L$4;
                writingStyle = (WritingStyle) this.L$3;
                styleCategory2 = (StyleCategory) this.L$2;
                stylesRepository2 = (StylesRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                mutableStateFlow = stylesRepository2._styles;
                do {
                    value = mutableStateFlow.getValue();
                    map2 = (Map) value;
                    if (map2 == null) {
                        map2 = map;
                    }
                } while (!mutableStateFlow.mo15491d(value, C3248c.m14843k(new Pair(styleCategory2, writingStyle), map2)));
                FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Updated style for " + styleCategory2 + " (pending sync)");
                m14747a = BuildersKt.m15240d(stylesRepository2.postScope, null, null, new StylesRepository$updateStyle$2$1$2(stylesRepository2, null), 3);
                u55 u55Var3 = Result.f27295e;
                if (!(m14747a instanceof Result.Failure)) {
                    m14747a = Unit.f27308a;
                }
                return Result.m14742a(m14747a);
            }
            writingStyle = (WritingStyle) this.L$3;
            styleCategory = (StyleCategory) this.L$2;
            StylesRepository stylesRepository3 = (StylesRepository) this.L$1;
            AbstractC3244b.m14748b(obj);
            ensureHydrated = obj;
            stylesRepository = stylesRepository3;
        }
        Map map3 = (Map) ensureHydrated;
        StyleDao styleDao = stylesRepository.styleDao;
        StyleEntity from = StyleEntity.INSTANCE.from(styleCategory, writingStyle, true);
        this.L$0 = coroutineScope;
        this.L$1 = stylesRepository;
        this.L$2 = styleCategory;
        this.L$3 = writingStyle;
        this.L$4 = map3;
        this.label = 2;
        if (styleDao.insertOrReplace(from, this) != coroutineSingletons) {
            stylesRepository2 = stylesRepository;
            styleCategory2 = styleCategory;
            map = map3;
            mutableStateFlow = stylesRepository2._styles;
            do {
                value = mutableStateFlow.getValue();
                map2 = (Map) value;
                if (map2 == null) {
                }
            } while (!mutableStateFlow.mo15491d(value, C3248c.m14843k(new Pair(styleCategory2, writingStyle), map2)));
            FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Updated style for " + styleCategory2 + " (pending sync)");
            m14747a = BuildersKt.m15240d(stylesRepository2.postScope, null, null, new StylesRepository$updateStyle$2$1$2(stylesRepository2, null), 3);
            u55 u55Var32 = Result.f27295e;
            if (!(m14747a instanceof Result.Failure)) {
            }
            return Result.m14742a(m14747a);
        }
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository.java =====
package com.wispr.data.styles;

import com.squareup.moshi.C1694g;
import com.squareup.moshi.JsonAdapter;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.data.sync.SyncResources;
import com.wispr.flow.openapi.apis.SyncApi;
import com.wispr.flow.openapi.apis.UserManagementApi;
import com.wispr.flow.openapi.models.PersonalizationStyle;
import com.wispr.flow.openapi.models.PersonalizationStyles;
import com.wispr.flow.openapi.models.UserPreference;
import com.wispr.flow.openapi.models.UserPreferencesUpdate;
import com.wispr.p010ui.dashboard.DashboardContractKt;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.AbstractC3244b;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import p000.InterfaceC3808vu;
import p000.ae5;
import p000.db0;
import p000.jk5;
import p000.l61;
import p000.n55;
import p000.nv0;
import p000.ok0;
import p000.qk5;
import p000.qm1;
import p000.ra0;
import p000.sz0;
import p000.u55;
import p000.um3;
import p000.y54;
import p000.y63;

@Metadata(m14735d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 t2\u00020\u0001:\u0001tB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0019\u001a\u00020\u00162\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\rH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!2\b\b\u0002\u0010 \u001a\u00020\u001cH\u0086@¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020\"¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\"¢\u0006\u0004\b(\u0010'J&\u0010+\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\rH\u0086@¢\u0006\u0004\b)\u0010*J\u000f\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J\u001c\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0082@¢\u0006\u0004\b/\u0010\u0011J\u001e\u00101\u001a\b\u0012\u0004\u0012\u00020\u001c0!2\u0006\u0010 \u001a\u00020\u001cH\u0082@¢\u0006\u0004\b0\u0010$J\u0016\u00103\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0082@¢\u0006\u0004\b2\u0010\u0011J\u0010\u00104\u001a\u00020\"H\u0082@¢\u0006\u0004\b4\u0010\u0011J\u0010\u00105\u001a\u00020\"H\u0082@¢\u0006\u0004\b5\u0010\u0011J\u001c\u00106\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0082@¢\u0006\u0004\b6\u0010\u0011J\u001f\u00107\u001a\u00020\u0016*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0002¢\u0006\u0004\b7\u0010\u0018J\u001c\u00108\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0082@¢\u0006\u0004\b8\u0010\u0011J%\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b*\b\u0012\u0004\u0012\u00020:09H\u0002¢\u0006\u0004\b;\u0010<J\u001f\u0010>\u001a\u00020\r2\u0006\u0010=\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b>\u0010?J!\u0010C\u001a\u00020\"2\u0006\u0010A\u001a\u00020@2\b\u0010B\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\"2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bE\u0010FJ\u0018\u0010G\u001a\u00020\"2\u0006\u0010A\u001a\u00020@H\u0082@¢\u0006\u0004\bG\u0010HJ'\u0010J\u001a\u0012\u0012\u0004\u0012\u00020@\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000b2\u0006\u0010I\u001a\u00020\u0001H\u0002¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010LR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010MR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010NR\u0014\u0010O\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010Q\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010PR\u0014\u0010S\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010V\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010Y\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR?\u0010a\u001a&\u0012\f\u0012\n \\*\u0004\u0018\u00010\u00160\u0016 \\*\u0012\u0012\f\u0012\n \\*\u0004\u0018\u00010\u00160\u0016\u0018\u00010[0[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R(\u0010c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b0b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR(\u0010f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010i\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010jR\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0014\u0010o\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010nR\u0014\u0010s\u001a\u00020p8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bq\u0010r¨\u0006u"}, m14736d2 = {"Lcom/wispr/data/styles/StylesRepository;", "", "Lcom/wispr/data/styles/StyleDao;", "styleDao", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManager", "<init>", "(Lcom/wispr/data/styles/StyleDao;Lcom/wispr/auth/AuthenticatorRepository;Lcom/wispr/data/preferences/SharedPrefsManager;)V", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/wispr/data/styles/StyleCategory;", "Lcom/wispr/data/styles/WritingStyle;", "observeStyles", "()Lkotlinx/coroutines/flow/Flow;", "getStyles", "(Lnv0;)Ljava/lang/Object;", "getStylesSnapshot$Flow_App_shared", "()Ljava/util/Map;", "getStylesSnapshot", "snapshot", "Lcom/wispr/flow/openapi/models/PersonalizationStyles;", "buildPersonalizationStyles$Flow_App_shared", "(Ljava/util/Map;)Lcom/wispr/flow/openapi/models/PersonalizationStyles;", "buildPersonalizationStyles", "category", DashboardContractKt.TAB_STYLE, "", "applyStyleOptimistic$Flow_App_shared", "(Lcom/wispr/data/styles/StyleCategory;Lcom/wispr/data/styles/WritingStyle;)Z", "applyStyleOptimistic", "force", "Lkotlin/Result;", "", "syncFromBackend-gIAlu-s", "(ZLnv0;)Ljava/lang/Object;", "syncFromBackend", "onAppForegrounded", "()V", "markPersonalizationCompleted", "updateStyle-0E7RQCE", "(Lcom/wispr/data/styles/StyleCategory;Lcom/wispr/data/styles/WritingStyle;Lnv0;)Ljava/lang/Object;", "updateStyle", "Lkotlinx/coroutines/CoroutineScope;", "newPostScope", "()Lkotlinx/coroutines/CoroutineScope;", "ensureHydrated", "fetchFromBackend-gIAlu-s", "fetchFromBackend", "syncIfChanged-IoAF18A", "syncIfChanged", "retryPendingSyncs", "postPendingStyles", "snapshotStylesForPost", "toPersonalizationStyles", "loadStylesFromDb", "", "Lcom/wispr/data/styles/StyleEntity;", "toWritingStyleMap", "(Ljava/util/List;)Ljava/util/Map;", "apiStyles", "extractStyleForCategory", "(Lcom/wispr/flow/openapi/models/PersonalizationStyles;Lcom/wispr/data/styles/StyleCategory;)Lcom/wispr/data/styles/WritingStyle;", "", "userId", "isServerCompleted", "reconcileCompletion", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "launchCompletionPost", "(Ljava/lang/String;)V", "postCompletion", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", CustomerIOPushNotificationHandler.BODY_KEY, "extractPreferencesMap", "(Ljava/lang/Object;)Ljava/util/Map;", "Lcom/wispr/data/styles/StyleDao;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lcom/wispr/data/preferences/SharedPrefsManager;", "observerScope", "Lkotlinx/coroutines/CoroutineScope;", "postScope", "Ljk5;", "apiClient", "Ljk5;", "Lcom/wispr/flow/openapi/apis/UserManagementApi;", "userManagementApi", "Lcom/wispr/flow/openapi/apis/UserManagementApi;", "Lcom/wispr/flow/openapi/apis/SyncApi;", "syncApi", "Lcom/wispr/flow/openapi/apis/SyncApi;", "Lcom/squareup/moshi/JsonAdapter;", "kotlin.jvm.PlatformType", "stylesAdapter$delegate", "Ly63;", "getStylesAdapter", "()Lcom/squareup/moshi/JsonAdapter;", "stylesAdapter", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_styles", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "styles", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/sync/Mutex;", "hydrationMutex", "Lkotlinx/coroutines/sync/Mutex;", "postMutex", "Ljava/util/concurrent/atomic/AtomicLong;", "lastSyncTimestamp", "Ljava/util/concurrent/atomic/AtomicLong;", "lastSyncCheckTimestamp", "Lcom/squareup/moshi/g;", "getMoshi", "()Lcom/squareup/moshi/g;", "moshi", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class StylesRepository {
    private static final long SYNC_CHECK_INTERVAL_MS = 30000;
    private static final long SYNC_INTERVAL_MS = 3600000;
    private final MutableStateFlow<Map<StyleCategory, WritingStyle>> _styles;
    private final jk5 apiClient;
    private final AuthenticatorRepository authenticatorRepository;
    private final Mutex hydrationMutex;
    private final AtomicLong lastSyncCheckTimestamp;
    private final AtomicLong lastSyncTimestamp;
    private final CoroutineScope observerScope;
    private final Mutex postMutex;
    private volatile CoroutineScope postScope;
    private final SharedPrefsManager sharedPrefsManager;
    private final StyleDao styleDao;
    private final StateFlow<Map<StyleCategory, WritingStyle>> styles;

    /* renamed from: stylesAdapter$delegate, reason: from kotlin metadata */
    private final y63 stylesAdapter;
    private final SyncApi syncApi;
    private final UserManagementApi userManagementApi;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.data.styles.StylesRepository$1", m19201f = "StylesRepository.kt", m19202l = {171}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.data.styles.StylesRepository$1 */
    public static final class C18001 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C18001(nv0<? super C18001> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            C18001 c18001 = StylesRepository.this.new C18001(nv0Var);
            c18001.L$0 = obj;
            return c18001;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C18001) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object m14747a;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            try {
                if (i == 0) {
                    AbstractC3244b.m14748b(obj);
                    StylesRepository stylesRepository = StylesRepository.this;
                    u55 u55Var = Result.f27295e;
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    obj = stylesRepository.ensureHydrated(this);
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
                m14747a = (Map) obj;
                u55 u55Var2 = Result.f27295e;
            } catch (CancellationException e) {
                throw e;
            } catch (Throwable th) {
                u55 u55Var3 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
            }
            Throwable m14743b = Result.m14743b(m14747a);
            if (m14743b != null) {
                FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope), "Failed initial hydration of styles cache", m14743b);
            }
            return Unit.f27308a;
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[StyleCategory.values().length];
            try {
                iArr[StyleCategory.PERSONAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StyleCategory.WORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StyleCategory.EMAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StyleCategory.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CompletionSyncAction.values().length];
            try {
                iArr2[CompletionSyncAction.AdoptServer.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CompletionSyncAction.PushLocal.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[CompletionSyncAction.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public StylesRepository(StyleDao styleDao, AuthenticatorRepository authenticatorRepository, SharedPrefsManager sharedPrefsManager) {
        styleDao.getClass();
        authenticatorRepository.getClass();
        sharedPrefsManager.getClass();
        this.styleDao = styleDao;
        this.authenticatorRepository = authenticatorRepository;
        this.sharedPrefsManager = sharedPrefsManager;
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        ContextScope m15287a = CoroutineScopeKt.m15287a(DefaultIoScheduler.f29260e.plus(SupervisorKt.m15376b()));
        this.observerScope = m15287a;
        this.postScope = newPostScope();
        y54 y54Var = new y54();
        y54Var.m21169a(authenticatorRepository.getAuthInterceptor());
        jk5 jk5Var = new jk5(y54Var, null, false, null, 14, null);
        this.apiClient = jk5Var;
        this.userManagementApi = (UserManagementApi) jk5Var.m14250a(UserManagementApi.class);
        this.syncApi = (SyncApi) jk5Var.m14250a(SyncApi.class);
        ae5 ae5Var = new ae5(12);
        ae5Var.f438e = this;
        VarHandle.storeStoreFence();
        this.stylesAdapter = C3243a.m14746b(ae5Var);
        MutableStateFlow<Map<StyleCategory, WritingStyle>> m15518a = StateFlowKt.m15518a(null);
        this._styles = m15518a;
        this.styles = FlowKt.m15459b(m15518a);
        this.hydrationMutex = new MutexImpl();
        this.postMutex = new MutexImpl();
        this.lastSyncTimestamp = new AtomicLong(0L);
        this.lastSyncCheckTimestamp = new AtomicLong(0L);
        BuildersKt.m15240d(m15287a, null, null, new C18001(null), 3);
        BuildersKt.m15240d(m15287a, null, null, new C18012(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0058, code lost:
    
        if (r8.mo15604g(r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065 A[Catch: all -> 0x0081, TRY_LEAVE, TryCatch #0 {all -> 0x0081, blocks: (B:26:0x005b, B:28:0x0065), top: B:25:0x005b }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ensureHydrated(nv0<? super Map<StyleCategory, ? extends WritingStyle>> nv0Var) {
        StylesRepository$ensureHydrated$1 stylesRepository$ensureHydrated$1;
        int i;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        Map map;
        try {
            if (nv0Var instanceof StylesRepository$ensureHydrated$1) {
                stylesRepository$ensureHydrated$1 = (StylesRepository$ensureHydrated$1) nv0Var;
                int i2 = stylesRepository$ensureHydrated$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    stylesRepository$ensureHydrated$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = stylesRepository$ensureHydrated$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = stylesRepository$ensureHydrated$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        Map map2 = (Map) this._styles.getValue();
                        if (map2 != null) {
                            return map2;
                        }
                        mutex = this.hydrationMutex;
                        stylesRepository$ensureHydrated$1.L$0 = mutex;
                        stylesRepository$ensureHydrated$1.label = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex2 = (Mutex) stylesRepository$ensureHydrated$1.L$0;
                            try {
                                AbstractC3244b.m14748b(obj);
                                map = (Map) obj;
                                mutex = mutex2;
                                mutex.mo15605p(null);
                                return map;
                            } catch (Throwable th2) {
                                th = th2;
                                mutex2.mo15605p(null);
                                throw th;
                            }
                        }
                        Mutex mutex3 = (Mutex) stylesRepository$ensureHydrated$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        mutex = mutex3;
                    }
                    map = (Map) this._styles.getValue();
                    if (map == null) {
                        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                        StylesRepository$ensureHydrated$3$1 stylesRepository$ensureHydrated$3$1 = new StylesRepository$ensureHydrated$3$1(this, null);
                        stylesRepository$ensureHydrated$1.L$0 = mutex;
                        stylesRepository$ensureHydrated$1.label = 2;
                        Object m15243g = BuildersKt.m15243g(defaultIoScheduler, stylesRepository$ensureHydrated$3$1, stylesRepository$ensureHydrated$1);
                        if (m15243g != coroutineSingletons) {
                            Mutex mutex4 = mutex;
                            obj = m15243g;
                            mutex2 = mutex4;
                            map = (Map) obj;
                            mutex = mutex2;
                        }
                        return coroutineSingletons;
                    }
                    mutex.mo15605p(null);
                    return map;
                }
            }
            map = (Map) this._styles.getValue();
            if (map == null) {
            }
            mutex.mo15605p(null);
            return map;
        } catch (Throwable th3) {
            Mutex mutex5 = mutex;
            th = th3;
            mutex2 = mutex5;
            mutex2.mo15605p(null);
            throw th;
        }
        stylesRepository$ensureHydrated$1 = new StylesRepository$ensureHydrated$1(this, nv0Var);
        Object obj2 = stylesRepository$ensureHydrated$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = stylesRepository$ensureHydrated$1.label;
        if (i != 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> extractPreferencesMap(Object body) {
        Map map = body instanceof Map ? (Map) body : null;
        if (map == null) {
            return null;
        }
        Object obj = map.get(SyncResources.PREFERENCES);
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WritingStyle extractStyleForCategory(PersonalizationStyles apiStyles, StyleCategory category) {
        PersonalizationStyle personal;
        WritingStyle writingStyle;
        int i = WhenMappings.$EnumSwitchMapping$0[category.ordinal()];
        if (i == 1) {
            personal = apiStyles.getPersonal();
        } else if (i == 2) {
            personal = apiStyles.getWork();
        } else if (i == 3) {
            personal = apiStyles.getEmail();
        } else {
            if (i != 4) {
                ra0.m18540d();
                return null;
            }
            personal = apiStyles.getOther();
        }
        return (personal == null || (writingStyle = WritingStyleKt.toWritingStyle(personal)) == null) ? category.getDefaultStyle() : writingStyle == WritingStyle.DEFAULT ? category.getDefaultStyle() : writingStyle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: fetchFromBackend-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22701fetchFromBackendgIAlus(boolean z, nv0<? super Result<Boolean>> nv0Var) {
        StylesRepository$fetchFromBackend$1 stylesRepository$fetchFromBackend$1;
        int i;
        if (nv0Var instanceof StylesRepository$fetchFromBackend$1) {
            stylesRepository$fetchFromBackend$1 = (StylesRepository$fetchFromBackend$1) nv0Var;
            int i2 = stylesRepository$fetchFromBackend$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                stylesRepository$fetchFromBackend$1.label = i2 - Integer.MIN_VALUE;
                Object obj = stylesRepository$fetchFromBackend$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = stylesRepository$fetchFromBackend$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                    StylesRepository$fetchFromBackend$2 stylesRepository$fetchFromBackend$2 = new StylesRepository$fetchFromBackend$2(this, z, null);
                    stylesRepository$fetchFromBackend$1.Z$0 = z;
                    stylesRepository$fetchFromBackend$1.label = 1;
                    obj = BuildersKt.m15243g(defaultIoScheduler, stylesRepository$fetchFromBackend$2, stylesRepository$fetchFromBackend$1);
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
                return ((Result) obj).f27296d;
            }
        }
        stylesRepository$fetchFromBackend$1 = new StylesRepository$fetchFromBackend$1(this, nv0Var);
        Object obj2 = stylesRepository$fetchFromBackend$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = stylesRepository$fetchFromBackend$1.label;
        if (i != 0) {
        }
        return ((Result) obj2).f27296d;
    }

    private final C1694g getMoshi() {
        return qk5.f35633a.m18317b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JsonAdapter<PersonalizationStyles> getStylesAdapter() {
        return (JsonAdapter) this.stylesAdapter.getF27288d();
    }

    private final void launchCompletionPost(String userId) {
        BuildersKt.m15240d(this.postScope, null, null, new StylesRepository$launchCompletionPost$1(this, userId, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadStylesFromDb(nv0<? super Map<StyleCategory, ? extends WritingStyle>> nv0Var) {
        StylesRepository$loadStylesFromDb$1 stylesRepository$loadStylesFromDb$1;
        int i;
        if (nv0Var instanceof StylesRepository$loadStylesFromDb$1) {
            stylesRepository$loadStylesFromDb$1 = (StylesRepository$loadStylesFromDb$1) nv0Var;
            int i2 = stylesRepository$loadStylesFromDb$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                stylesRepository$loadStylesFromDb$1.label = i2 - Integer.MIN_VALUE;
                Object obj = stylesRepository$loadStylesFromDb$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = stylesRepository$loadStylesFromDb$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    StyleDao styleDao = this.styleDao;
                    stylesRepository$loadStylesFromDb$1.L$0 = this;
                    stylesRepository$loadStylesFromDb$1.label = 1;
                    obj = styleDao.getAll(stylesRepository$loadStylesFromDb$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = (StylesRepository) stylesRepository$loadStylesFromDb$1.L$0;
                    AbstractC3244b.m14748b(obj);
                }
                return this.toWritingStyleMap((List) obj);
            }
        }
        stylesRepository$loadStylesFromDb$1 = new StylesRepository$loadStylesFromDb$1(this, nv0Var);
        Object obj2 = stylesRepository$loadStylesFromDb$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = stylesRepository$loadStylesFromDb$1.label;
        if (i != 0) {
        }
        return this.toWritingStyleMap((List) obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoroutineScope newPostScope() {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return CoroutineScopeKt.m15287a(DefaultIoScheduler.f29260e.plus(SupervisorKt.m15376b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0079, code lost:
    
        if (r1.mo15604g(r3) == r4) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0107 A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:13:0x003c, B:14:0x00ff, B:16:0x0107, B:17:0x0129, B:22:0x0120), top: B:12:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0120 A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:13:0x003c, B:14:0x00ff, B:16:0x0107, B:17:0x0129, B:22:0x0120), top: B:12:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1 A[Catch: all -> 0x00aa, TRY_ENTER, TryCatch #2 {all -> 0x00aa, blocks: (B:35:0x00b1, B:36:0x00bc, B:47:0x007d, B:49:0x008b), top: B:46:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bc A[Catch: all -> 0x00aa, TRY_LEAVE, TryCatch #2 {all -> 0x00aa, blocks: (B:35:0x00b1, B:36:0x00bc, B:47:0x007d, B:49:0x008b), top: B:46:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b A[Catch: all -> 0x00aa, TRY_LEAVE, TryCatch #2 {all -> 0x00aa, blocks: (B:35:0x00b1, B:36:0x00bc, B:47:0x007d, B:49:0x008b), top: B:46:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object postCompletion(String str, nv0<? super Unit> nv0Var) {
        StylesRepository$postCompletion$1 stylesRepository$postCompletion$1;
        int i;
        int i2;
        Mutex mutex;
        String str2;
        Mutex mutex2;
        Mutex mutex3;
        String str3;
        n55 n55Var;
        try {
            if (nv0Var instanceof StylesRepository$postCompletion$1) {
                stylesRepository$postCompletion$1 = (StylesRepository$postCompletion$1) nv0Var;
                int i3 = stylesRepository$postCompletion$1.label;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    stylesRepository$postCompletion$1.label = i3 - Integer.MIN_VALUE;
                    Object obj = stylesRepository$postCompletion$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = stylesRepository$postCompletion$1.label;
                    int i4 = 2;
                    i2 = 1;
                    String str4 = null;
                    Object[] objArr = 0;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        mutex = this.postMutex;
                        str2 = str;
                        stylesRepository$postCompletion$1.L$0 = str2;
                        stylesRepository$postCompletion$1.L$1 = mutex;
                        stylesRepository$postCompletion$1.label = 1;
                    } else if (i == 1) {
                        Mutex mutex4 = (Mutex) stylesRepository$postCompletion$1.L$1;
                        String str5 = (String) stylesRepository$postCompletion$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        mutex = mutex4;
                        str2 = str5;
                    } else {
                        if (i != 2) {
                            if (i != 3) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex2 = (Mutex) stylesRepository$postCompletion$1.L$1;
                            try {
                                AbstractC3244b.m14748b(obj);
                                n55Var = (n55) obj;
                                if (n55Var.f31929a.f33011U) {
                                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Failed to sync Styles completion to backend: " + n55Var.f31929a.f33015v, (Throwable) null, 4, (Object) null);
                                } else {
                                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Synced Styles completion to backend");
                                }
                                Unit unit = Unit.f27308a;
                                mutex2.mo15605p(null);
                                return unit;
                            } catch (Throwable th) {
                                th = th;
                                mutex2.mo15605p(null);
                                throw th;
                            }
                        }
                        mutex3 = (Mutex) stylesRepository$postCompletion$1.L$1;
                        str3 = (String) stylesRepository$postCompletion$1.L$0;
                        try {
                            AbstractC3244b.m14748b(obj);
                            if (!Intrinsics.m14858c(obj, str3)) {
                                mutex = mutex3;
                                if (i2 != 0) {
                                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Skipping Styles completion POST — account changed");
                                    mutex2 = mutex;
                                    Unit unit2 = Unit.f27308a;
                                    mutex2.mo15605p(null);
                                    return unit2;
                                }
                                UserPreference userPreference = new UserPreference(new UserPreferencesUpdate(null, null, null, null, null, null, null, Boolean.TRUE, null, null, null, null, null, null, null, null, null, null, 262015, null), str4, i4, objArr == true ? 1 : 0);
                                UserManagementApi userManagementApi = this.userManagementApi;
                                stylesRepository$postCompletion$1.L$0 = null;
                                stylesRepository$postCompletion$1.L$1 = mutex;
                                stylesRepository$postCompletion$1.L$2 = null;
                                stylesRepository$postCompletion$1.I$0 = i2;
                                stylesRepository$postCompletion$1.label = 3;
                                Object updateUserPreference = userManagementApi.updateUserPreference(userPreference, stylesRepository$postCompletion$1);
                                if (updateUserPreference != coroutineSingletons) {
                                    mutex2 = mutex;
                                    obj = updateUserPreference;
                                    n55Var = (n55) obj;
                                    if (n55Var.f31929a.f33011U) {
                                    }
                                    Unit unit22 = Unit.f27308a;
                                    mutex2.mo15605p(null);
                                    return unit22;
                                }
                                return coroutineSingletons;
                            }
                            mutex = mutex3;
                            i2 = 0;
                            if (i2 != 0) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            mutex2 = mutex3;
                            mutex2.mo15605p(null);
                            throw th;
                        }
                    }
                    if (this.authenticatorRepository.m5132g0().getValue() instanceof InterfaceC3808vu.a) {
                        AuthenticatorRepository authenticatorRepository = this.authenticatorRepository;
                        stylesRepository$postCompletion$1.L$0 = str2;
                        stylesRepository$postCompletion$1.L$1 = mutex;
                        stylesRepository$postCompletion$1.label = 2;
                        Object m5143r0 = authenticatorRepository.m5143r0(stylesRepository$postCompletion$1);
                        if (m5143r0 != coroutineSingletons) {
                            String str6 = str2;
                            mutex3 = mutex;
                            obj = m5143r0;
                            str3 = str6;
                            if (!Intrinsics.m14858c(obj, str3)) {
                            }
                        }
                        return coroutineSingletons;
                    }
                    i2 = 0;
                    if (i2 != 0) {
                    }
                }
            }
            if (this.authenticatorRepository.m5132g0().getValue() instanceof InterfaceC3808vu.a) {
            }
            i2 = 0;
            if (i2 != 0) {
            }
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
            mutex2.mo15605p(null);
            throw th;
        }
        stylesRepository$postCompletion$1 = new StylesRepository$postCompletion$1(this, nv0Var);
        Object obj2 = stylesRepository$postCompletion$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = stylesRepository$postCompletion$1.label;
        int i42 = 2;
        i2 = 1;
        String str42 = null;
        Object[] objArr2 = 0;
        if (i != 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(4:(2:3|(7:5|6|7|(1:(1:(1:(1:(9:13|14|15|(3:18|(2:20|21)(1:23)|16)|24|25|26|27|28)(2:30|31))(4:32|33|34|(4:36|26|27|28)(8:37|15|(1:16)|24|25|26|27|28)))(6:38|39|40|41|(3:43|34|(0)(0))|21))(1:49))(1:59)|50|51|(4:53|26|27|28)(3:54|(3:56|41|(0))|21)))|50|51|(0)(0))|62|6|7|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00a0, code lost:
    
        if (r1.mo15604g(r3) == r4) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0060, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x014e A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:14:0x005b, B:16:0x0148, B:18:0x014e, B:25:0x0187, B:26:0x01a8, B:33:0x0079, B:34:0x011f, B:36:0x0127, B:37:0x013f), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0127 A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:14:0x005b, B:16:0x0148, B:18:0x014e, B:25:0x0187, B:26:0x01a8, B:33:0x0079, B:34:0x011f, B:36:0x0127, B:37:0x013f), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013f A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:14:0x005b, B:16:0x0148, B:18:0x014e, B:25:0x0187, B:26:0x01a8, B:33:0x0079, B:34:0x011f, B:36:0x0127, B:37:0x013f), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b2 A[Catch: all -> 0x00be, TryCatch #2 {all -> 0x00be, blocks: (B:51:0x00a4, B:53:0x00b2, B:54:0x00c2), top: B:50:0x00a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c2 A[Catch: all -> 0x00be, TRY_LEAVE, TryCatch #2 {all -> 0x00be, blocks: (B:51:0x00a4, B:53:0x00b2, B:54:0x00c2), top: B:50:0x00a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference failed for: r33v0, types: [com.wispr.data.styles.StylesRepository, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v9, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object postPendingStyles(nv0<? super Unit> nv0Var) {
        StylesRepository$postPendingStyles$1 stylesRepository$postPendingStyles$1;
        int i;
        ?? r6;
        Mutex mutex;
        Mutex mutex2;
        Object updateUserPreference;
        Map map;
        Mutex mutex3;
        n55 n55Var;
        Iterator it;
        Mutex mutex4;
        try {
            if (nv0Var instanceof StylesRepository$postPendingStyles$1) {
                stylesRepository$postPendingStyles$1 = (StylesRepository$postPendingStyles$1) nv0Var;
                int i2 = stylesRepository$postPendingStyles$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    stylesRepository$postPendingStyles$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = stylesRepository$postPendingStyles$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = stylesRepository$postPendingStyles$1.label;
                    r6 = 3;
                    int i3 = 2;
                    String str = null;
                    boolean z = false;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        mutex = this.postMutex;
                        stylesRepository$postPendingStyles$1.L$0 = mutex;
                        stylesRepository$postPendingStyles$1.label = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                mutex2 = (Mutex) stylesRepository$postPendingStyles$1.L$0;
                                try {
                                    AbstractC3244b.m14748b(obj);
                                    Map map2 = (Map) obj;
                                    UserPreference userPreference = new UserPreference(new UserPreferencesUpdate(null, null, null, null, null, null, toPersonalizationStyles(map2), null, null, null, null, null, null, null, null, null, null, null, 262079, null), str, i3, z ? 1 : 0);
                                    UserManagementApi userManagementApi = this.userManagementApi;
                                    stylesRepository$postPendingStyles$1.L$0 = mutex2;
                                    stylesRepository$postPendingStyles$1.L$1 = map2;
                                    stylesRepository$postPendingStyles$1.L$2 = null;
                                    stylesRepository$postPendingStyles$1.L$3 = null;
                                    stylesRepository$postPendingStyles$1.label = 3;
                                    updateUserPreference = userManagementApi.updateUserPreference(userPreference, stylesRepository$postPendingStyles$1);
                                    if (updateUserPreference != coroutineSingletons) {
                                        Mutex mutex5 = mutex2;
                                        map = map2;
                                        obj = updateUserPreference;
                                        mutex3 = mutex5;
                                        n55Var = (n55) obj;
                                        if (n55Var.f31929a.f33011U) {
                                        }
                                    }
                                    return coroutineSingletons;
                                } catch (Throwable th) {
                                    th = th;
                                    r6 = mutex2;
                                    r6.mo15605p(null);
                                    throw th;
                                }
                            }
                            if (i == 3) {
                                map = (Map) stylesRepository$postPendingStyles$1.L$1;
                                Mutex mutex6 = (Mutex) stylesRepository$postPendingStyles$1.L$0;
                                AbstractC3244b.m14748b(obj);
                                mutex3 = mutex6;
                                n55Var = (n55) obj;
                                if (n55Var.f31929a.f33011U) {
                                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Failed to sync style update to backend: " + n55Var.f31929a.f33015v, (Throwable) null, 4, (Object) null);
                                    r6 = mutex3;
                                    Unit unit = Unit.f27308a;
                                    r6.mo15605p(null);
                                    return unit;
                                }
                                it = map.entrySet().iterator();
                                mutex4 = mutex3;
                                while (it.hasNext()) {
                                }
                                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Successfully synced style update to backend (" + map.size() + " categories)");
                                r6 = mutex4;
                                Unit unit2 = Unit.f27308a;
                                r6.mo15605p(null);
                                return unit2;
                            }
                            if (i != 4) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            it = (Iterator) stylesRepository$postPendingStyles$1.L$6;
                            map = (Map) stylesRepository$postPendingStyles$1.L$1;
                            Mutex mutex7 = (Mutex) stylesRepository$postPendingStyles$1.L$0;
                            AbstractC3244b.m14748b(obj);
                            mutex4 = mutex7;
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                StyleCategory styleCategory = (StyleCategory) entry.getKey();
                                WritingStyle writingStyle = (WritingStyle) entry.getValue();
                                StyleDao styleDao = this.styleDao;
                                String apiFieldName = styleCategory.getApiFieldName();
                                String value = writingStyle.getValue();
                                stylesRepository$postPendingStyles$1.L$0 = mutex4;
                                stylesRepository$postPendingStyles$1.L$1 = map;
                                stylesRepository$postPendingStyles$1.L$2 = null;
                                stylesRepository$postPendingStyles$1.L$3 = null;
                                stylesRepository$postPendingStyles$1.L$4 = null;
                                stylesRepository$postPendingStyles$1.L$5 = null;
                                stylesRepository$postPendingStyles$1.L$6 = it;
                                stylesRepository$postPendingStyles$1.L$7 = null;
                                stylesRepository$postPendingStyles$1.L$8 = null;
                                stylesRepository$postPendingStyles$1.L$9 = null;
                                stylesRepository$postPendingStyles$1.label = 4;
                                if (styleDao.clearPendingSyncIfMatches(apiFieldName, value, stylesRepository$postPendingStyles$1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            }
                            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Successfully synced style update to backend (" + map.size() + " categories)");
                            r6 = mutex4;
                            Unit unit22 = Unit.f27308a;
                            r6.mo15605p(null);
                            return unit22;
                        }
                        Mutex mutex8 = (Mutex) stylesRepository$postPendingStyles$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        mutex = mutex8;
                    }
                    if (this.authenticatorRepository.m5132g0().getValue() instanceof InterfaceC3808vu.a) {
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Skipping styles POST — not authenticated");
                        r6 = mutex;
                        Unit unit222 = Unit.f27308a;
                        r6.mo15605p(null);
                        return unit222;
                    }
                    stylesRepository$postPendingStyles$1.L$0 = mutex;
                    stylesRepository$postPendingStyles$1.label = 2;
                    Object snapshotStylesForPost = snapshotStylesForPost(stylesRepository$postPendingStyles$1);
                    if (snapshotStylesForPost != coroutineSingletons) {
                        mutex2 = mutex;
                        obj = snapshotStylesForPost;
                        Map map22 = (Map) obj;
                        UserPreference userPreference2 = new UserPreference(new UserPreferencesUpdate(null, null, null, null, null, null, toPersonalizationStyles(map22), null, null, null, null, null, null, null, null, null, null, null, 262079, null), str, i3, z ? 1 : 0);
                        UserManagementApi userManagementApi2 = this.userManagementApi;
                        stylesRepository$postPendingStyles$1.L$0 = mutex2;
                        stylesRepository$postPendingStyles$1.L$1 = map22;
                        stylesRepository$postPendingStyles$1.L$2 = null;
                        stylesRepository$postPendingStyles$1.L$3 = null;
                        stylesRepository$postPendingStyles$1.label = 3;
                        updateUserPreference = userManagementApi2.updateUserPreference(userPreference2, stylesRepository$postPendingStyles$1);
                        if (updateUserPreference != coroutineSingletons) {
                        }
                    }
                    return coroutineSingletons;
                }
            }
            if (this.authenticatorRepository.m5132g0().getValue() instanceof InterfaceC3808vu.a) {
            }
        } catch (Throwable th2) {
            th = th2;
            r6 = mutex;
            r6.mo15605p(null);
            throw th;
        }
        stylesRepository$postPendingStyles$1 = new StylesRepository$postPendingStyles$1(this, nv0Var);
        Object obj2 = stylesRepository$postPendingStyles$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = stylesRepository$postPendingStyles$1.label;
        r6 = 3;
        int i32 = 2;
        String str2 = null;
        boolean z2 = false;
        if (i != 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reconcileCompletion(String userId, Boolean isServerCompleted) {
        int i = WhenMappings.$EnumSwitchMapping$1[StyleCompletionSyncKt.resolveCompletionSync(SharedPrefsManager.getBooleanForUser$default(this.sharedPrefsManager, userId, PreferenceKeys.KEY_STYLE_PERSONALIZATION_COMPLETED, false, 4, null), isServerCompleted).ordinal()];
        if (i == 1) {
            SharedPrefsManager.putBooleanForUser$default(this.sharedPrefsManager, userId, PreferenceKeys.KEY_STYLE_PERSONALIZATION_COMPLETED, true, false, 8, null);
            StylePersonalizationState.INSTANCE.markCompleted(userId);
        } else if (i == 2) {
            launchCompletionPost(userId);
        } else if (i != 3) {
            ra0.m18540d();
            return;
        }
        SharedPrefsManager.putBooleanForUser$default(this.sharedPrefsManager, userId, PreferenceKeys.KEY_STYLE_PERSONALIZATION_SERVER_CHECKED, true, false, 8, null);
        StylePersonalizationState.INSTANCE.markServerChecked(userId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:(6:11|12|13|(1:15)|16|17)(2:20|21))(1:22))(3:37|38|(2:40|33))|23|24|(2:26|(2:28|29)(2:30|31))(2:34|35)))|49|6|7|(0)(0)|23|24|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0090, code lost:
    
        if (postPendingStyles(r0) == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b0, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b1, code lost:
    
        throw r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x002a, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0098, code lost:
    
        r0 = kotlin.Result.f27295e;
        r7 = kotlin.AbstractC3244b.m14747a(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00be, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bf, code lost:
    
        throw r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0037, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0057, code lost:
    
        r2 = kotlin.Result.f27295e;
        r2 = kotlin.AbstractC3244b.m14747a(r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object retryPendingSyncs(nv0<? super Unit> nv0Var) {
        StylesRepository$retryPendingSyncs$1 stylesRepository$retryPendingSyncs$1;
        int i;
        Throwable m14743b;
        if (nv0Var instanceof StylesRepository$retryPendingSyncs$1) {
            stylesRepository$retryPendingSyncs$1 = (StylesRepository$retryPendingSyncs$1) nv0Var;
            int i2 = stylesRepository$retryPendingSyncs$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                stylesRepository$retryPendingSyncs$1.label = i2 - Integer.MIN_VALUE;
                Object obj = stylesRepository$retryPendingSyncs$1.result;
                Object obj2 = CoroutineSingletons.f27361d;
                i = stylesRepository$retryPendingSyncs$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    u55 u55Var = Result.f27295e;
                    StyleDao styleDao = this.styleDao;
                    stylesRepository$retryPendingSyncs$1.label = 1;
                    obj = styleDao.pendingSyncCount(stylesRepository$retryPendingSyncs$1);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                        Object m14747a = Unit.f27308a;
                        u55 u55Var2 = Result.f27295e;
                        Throwable m14743b2 = Result.m14743b(m14747a);
                        if (m14743b2 != null) {
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Retry of pending style sync failed", m14743b2);
                        }
                        return Unit.f27308a;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                Object m14747a2 = new Integer(((Number) obj).intValue());
                u55 u55Var3 = Result.f27295e;
                m14743b = Result.m14743b(m14747a2);
                if (m14743b == null) {
                    FlowLoggerKt.logw(KotlinExtensionKt.tag(this), "Failed to count pending-sync rows", m14743b);
                    return Unit.f27308a;
                }
                int intValue = ((Number) m14747a2).intValue();
                if (intValue == 0) {
                    return Unit.f27308a;
                }
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Retrying backend sync for " + intValue + " pending style row(s)");
                stylesRepository$retryPendingSyncs$1.I$0 = intValue;
                stylesRepository$retryPendingSyncs$1.label = 2;
            }
        }
        stylesRepository$retryPendingSyncs$1 = new StylesRepository$retryPendingSyncs$1(this, nv0Var);
        Object obj3 = stylesRepository$retryPendingSyncs$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = stylesRepository$retryPendingSyncs$1.label;
        if (i != 0) {
        }
        Object m14747a22 = new Integer(((Number) obj3).intValue());
        u55 u55Var32 = Result.f27295e;
        m14743b = Result.m14743b(m14747a22);
        if (m14743b == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object snapshotStylesForPost(nv0<? super Map<StyleCategory, ? extends WritingStyle>> nv0Var) {
        StylesRepository$snapshotStylesForPost$1 stylesRepository$snapshotStylesForPost$1;
        int i;
        int m19855a;
        if (nv0Var instanceof StylesRepository$snapshotStylesForPost$1) {
            stylesRepository$snapshotStylesForPost$1 = (StylesRepository$snapshotStylesForPost$1) nv0Var;
            int i2 = stylesRepository$snapshotStylesForPost$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                stylesRepository$snapshotStylesForPost$1.label = i2 - Integer.MIN_VALUE;
                Object obj = stylesRepository$snapshotStylesForPost$1.result;
                Object obj2 = CoroutineSingletons.f27361d;
                i = stylesRepository$snapshotStylesForPost$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    stylesRepository$snapshotStylesForPost$1.label = 1;
                    obj = getStyles(stylesRepository$snapshotStylesForPost$1);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                Map map = (Map) obj;
                qm1 entries = StyleCategory.getEntries();
                m19855a = um3.m19855a(ok0.m17613p(entries, 10));
                if (m19855a < 16) {
                    m19855a = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m19855a);
                for (Object obj3 : entries) {
                    StyleCategory styleCategory = (StyleCategory) obj3;
                    WritingStyle writingStyle = (WritingStyle) map.get(styleCategory);
                    if (writingStyle == null) {
                        writingStyle = styleCategory.getDefaultStyle();
                    }
                    linkedHashMap.put(obj3, writingStyle);
                }
                return linkedHashMap;
            }
        }
        stylesRepository$snapshotStylesForPost$1 = new StylesRepository$snapshotStylesForPost$1(this, nv0Var);
        Object obj4 = stylesRepository$snapshotStylesForPost$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = stylesRepository$snapshotStylesForPost$1.label;
        if (i != 0) {
        }
        Map map2 = (Map) obj4;
        qm1 entries2 = StyleCategory.getEntries();
        m19855a = um3.m19855a(ok0.m17613p(entries2, 10));
        if (m19855a < 16) {
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(m19855a);
        while (r4.hasNext()) {
        }
        return linkedHashMap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonAdapter stylesAdapter_delegate$lambda$0(StylesRepository stylesRepository) {
        return stylesRepository.getMoshi().m4969a(PersonalizationStyles.class);
    }

    /* renamed from: syncFromBackend-gIAlu-s$default, reason: not valid java name */
    public static /* synthetic */ Object m22702syncFromBackendgIAlus$default(StylesRepository stylesRepository, boolean z, nv0 nv0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return stylesRepository.m22704syncFromBackendgIAlus(z, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: syncIfChanged-IoAF18A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22703syncIfChangedIoAF18A(nv0<? super Result<Unit>> nv0Var) {
        StylesRepository$syncIfChanged$1 stylesRepository$syncIfChanged$1;
        int i;
        if (nv0Var instanceof StylesRepository$syncIfChanged$1) {
            stylesRepository$syncIfChanged$1 = (StylesRepository$syncIfChanged$1) nv0Var;
            int i2 = stylesRepository$syncIfChanged$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                stylesRepository$syncIfChanged$1.label = i2 - Integer.MIN_VALUE;
                Object obj = stylesRepository$syncIfChanged$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = stylesRepository$syncIfChanged$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                    StylesRepository$syncIfChanged$2 stylesRepository$syncIfChanged$2 = new StylesRepository$syncIfChanged$2(this, null);
                    stylesRepository$syncIfChanged$1.label = 1;
                    obj = BuildersKt.m15243g(defaultIoScheduler, stylesRepository$syncIfChanged$2, stylesRepository$syncIfChanged$1);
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
                return ((Result) obj).f27296d;
            }
        }
        stylesRepository$syncIfChanged$1 = new StylesRepository$syncIfChanged$1(this, nv0Var);
        Object obj2 = stylesRepository$syncIfChanged$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = stylesRepository$syncIfChanged$1.label;
        if (i != 0) {
        }
        return ((Result) obj2).f27296d;
    }

    private final PersonalizationStyles toPersonalizationStyles(Map<StyleCategory, ? extends WritingStyle> map) {
        PersonalizationStyle personalizationStyle = WritingStyleKt.toPersonalizationStyle(StyleCategory.PERSONAL.getDefaultStyle());
        PersonalizationStyle personalizationStyle2 = WritingStyleKt.toPersonalizationStyle(StyleCategory.WORK.getDefaultStyle());
        PersonalizationStyle personalizationStyle3 = WritingStyleKt.toPersonalizationStyle(StyleCategory.EMAIL.getDefaultStyle());
        PersonalizationStyle personalizationStyle4 = WritingStyleKt.toPersonalizationStyle(StyleCategory.OTHER.getDefaultStyle());
        PersonalizationStyle personalizationStyle5 = personalizationStyle;
        PersonalizationStyle personalizationStyle6 = personalizationStyle2;
        PersonalizationStyle personalizationStyle7 = personalizationStyle3;
        PersonalizationStyle personalizationStyle8 = personalizationStyle4;
        for (StyleCategory styleCategory : StyleCategory.getEntries()) {
            WritingStyle writingStyle = map.get(styleCategory);
            if (writingStyle == null) {
                writingStyle = styleCategory.getDefaultStyle();
            }
            PersonalizationStyle personalizationStyle9 = WritingStyleKt.toPersonalizationStyle(writingStyle);
            int i = WhenMappings.$EnumSwitchMapping$0[styleCategory.ordinal()];
            if (i == 1) {
                personalizationStyle5 = personalizationStyle9;
            } else if (i == 2) {
                personalizationStyle6 = personalizationStyle9;
            } else if (i == 3) {
                personalizationStyle7 = personalizationStyle9;
            } else {
                if (i != 4) {
                    ra0.m18540d();
                    return null;
                }
                personalizationStyle8 = personalizationStyle9;
            }
        }
        return new PersonalizationStyles(personalizationStyle5, personalizationStyle6, personalizationStyle7, personalizationStyle8, null, 16, null);
    }

    private final Map<StyleCategory, WritingStyle> toWritingStyleMap(List<StyleEntity> list) {
        WritingStyle writingStyle;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (StyleEntity styleEntity : list) {
            StyleCategory styleCategory = styleEntity.toStyleCategory();
            if (styleCategory != null && (writingStyle = styleEntity.toWritingStyle()) != null) {
                linkedHashMap.put(styleCategory, writingStyle);
            }
        }
        return linkedHashMap;
    }

    public final boolean applyStyleOptimistic$Flow_App_shared(StyleCategory category, WritingStyle style) {
        Object value;
        Map m14843k;
        boolean z;
        category.getClass();
        style.getClass();
        MutableStateFlow<Map<StyleCategory, WritingStyle>> mutableStateFlow = this._styles;
        do {
            value = mutableStateFlow.getValue();
            Map map = (Map) value;
            if (map == null) {
                z = false;
                m14843k = null;
            } else {
                m14843k = C3248c.m14843k(new Pair(category, style), map);
                z = true;
            }
        } while (!mutableStateFlow.mo15491d(value, m14843k));
        return z;
    }

    public final PersonalizationStyles buildPersonalizationStyles$Flow_App_shared(Map<StyleCategory, ? extends WritingStyle> snapshot) {
        snapshot.getClass();
        return toPersonalizationStyles(snapshot);
    }

    public final Object getStyles(nv0<? super Map<StyleCategory, ? extends WritingStyle>> nv0Var) {
        return ensureHydrated(nv0Var);
    }

    public final Map<StyleCategory, WritingStyle> getStylesSnapshot$Flow_App_shared() {
        return (Map) this._styles.getValue();
    }

    public final void markPersonalizationCompleted() {
        StylePersonalizationState stylePersonalizationState = StylePersonalizationState.INSTANCE;
        String userId = ((StylePersonalizationSnapshot) stylePersonalizationState.getSnapshot().getValue()).getUserId();
        StylePersonalizationPrefsKt.putStylePersonalizationFlag(this.sharedPrefsManager, userId, PreferenceKeys.KEY_STYLE_PERSONALIZATION_COMPLETED);
        stylePersonalizationState.markCompleted(userId);
        if (userId != null) {
            launchCompletionPost(userId);
        }
    }

    public final Flow<Map<StyleCategory, WritingStyle>> observeStyles() {
        return FlowKt.m15468k(FlowKt.m15475r(this.styles));
    }

    public final void onAppForegrounded() {
        BuildersKt.m15240d(this.observerScope, null, null, new StylesRepository$onAppForegrounded$1(this, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: syncFromBackend-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22704syncFromBackendgIAlus(boolean z, nv0<? super Result<Unit>> nv0Var) {
        StylesRepository$syncFromBackend$1 stylesRepository$syncFromBackend$1;
        int i;
        Object m22701fetchFromBackendgIAlus;
        if (nv0Var instanceof StylesRepository$syncFromBackend$1) {
            stylesRepository$syncFromBackend$1 = (StylesRepository$syncFromBackend$1) nv0Var;
            int i2 = stylesRepository$syncFromBackend$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                stylesRepository$syncFromBackend$1.label = i2 - Integer.MIN_VALUE;
                Object obj = stylesRepository$syncFromBackend$1.result;
                Object obj2 = CoroutineSingletons.f27361d;
                i = stylesRepository$syncFromBackend$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    stylesRepository$syncFromBackend$1.Z$0 = z;
                    stylesRepository$syncFromBackend$1.label = 1;
                    m22701fetchFromBackendgIAlus = m22701fetchFromBackendgIAlus(z, stylesRepository$syncFromBackend$1);
                    if (m22701fetchFromBackendgIAlus == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    m22701fetchFromBackendgIAlus = ((Result) obj).f27296d;
                }
                u55 u55Var = Result.f27295e;
                if (!(m22701fetchFromBackendgIAlus instanceof Result.Failure)) {
                    return m22701fetchFromBackendgIAlus;
                }
                ((Boolean) m22701fetchFromBackendgIAlus).getClass();
                return Unit.f27308a;
            }
        }
        stylesRepository$syncFromBackend$1 = new StylesRepository$syncFromBackend$1(this, nv0Var);
        Object obj3 = stylesRepository$syncFromBackend$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = stylesRepository$syncFromBackend$1.label;
        if (i != 0) {
        }
        u55 u55Var2 = Result.f27295e;
        if (!(m22701fetchFromBackendgIAlus instanceof Result.Failure)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: updateStyle-0E7RQCE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22705updateStyle0E7RQCE(StyleCategory styleCategory, WritingStyle writingStyle, nv0<? super Result<Unit>> nv0Var) {
        StylesRepository$updateStyle$1 stylesRepository$updateStyle$1;
        int i;
        if (nv0Var instanceof StylesRepository$updateStyle$1) {
            stylesRepository$updateStyle$1 = (StylesRepository$updateStyle$1) nv0Var;
            int i2 = stylesRepository$updateStyle$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                stylesRepository$updateStyle$1.label = i2 - Integer.MIN_VALUE;
                Object obj = stylesRepository$updateStyle$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = stylesRepository$updateStyle$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                    StylesRepository$updateStyle$2 stylesRepository$updateStyle$2 = new StylesRepository$updateStyle$2(this, styleCategory, writingStyle, null);
                    stylesRepository$updateStyle$1.L$0 = null;
                    stylesRepository$updateStyle$1.L$1 = null;
                    stylesRepository$updateStyle$1.label = 1;
                    obj = BuildersKt.m15243g(defaultIoScheduler, stylesRepository$updateStyle$2, stylesRepository$updateStyle$1);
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
                return ((Result) obj).f27296d;
            }
        }
        stylesRepository$updateStyle$1 = new StylesRepository$updateStyle$1(this, nv0Var);
        Object obj2 = stylesRepository$updateStyle$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = stylesRepository$updateStyle$1.label;
        if (i != 0) {
        }
        return ((Result) obj2).f27296d;
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.data.styles.StylesRepository$2", m19201f = "StylesRepository.kt", m19202l = {175}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.data.styles.StylesRepository$2 */
    public static final class C18012 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C18012(nv0<? super C18012> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            C18012 c18012 = StylesRepository.this.new C18012(nv0Var);
            c18012.L$0 = obj;
            return c18012;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C18012) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<InterfaceC3808vu> m5132g0 = StylesRepository.this.authenticatorRepository.m5132g0();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(StylesRepository.this, coroutineScope);
                this.L$0 = null;
                this.label = 1;
                if (m5132g0.collect(anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            l61.m15835b();
            return null;
        }

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
        /* renamed from: com.wispr.data.styles.StylesRepository$2$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements FlowCollector {
            final /* synthetic */ CoroutineScope $$this$launch;
            final /* synthetic */ StylesRepository this$0;

            public AnonymousClass1(StylesRepository stylesRepository, CoroutineScope coroutineScope) {
                this.this$0 = stylesRepository;
                this.$$this$launch = coroutineScope;
            }

            /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|(1:(1:(8:11|12|13|14|(1:16)|17|18|19)(2:22|23))(6:24|25|(1:27)|28|18|19))(4:29|(3:31|(1:33)(2:36|(2:38|39)(1:41))|35)|43|44)))|49|6|7|(0)(0)|(1:(0))) */
            /* JADX WARN: Code restructure failed: missing block: B:34:0x0061, code lost:
            
                if (r9 == r1) goto L36;
             */
            /* JADX WARN: Code restructure failed: missing block: B:40:0x00b9, code lost:
            
                if (r9.deleteAll(r0) == r1) goto L36;
             */
            /* JADX WARN: Code restructure failed: missing block: B:42:0x00e0, code lost:
            
                if ((r9 instanceof p000.InterfaceC3808vu.c) != false) goto L48;
             */
            /* JADX WARN: Code restructure failed: missing block: B:45:0x00dc, code lost:
            
                r8 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:46:0x00dd, code lost:
            
                throw r8;
             */
            /* JADX WARN: Code restructure failed: missing block: B:47:0x0034, code lost:
            
                r9 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:48:0x00c1, code lost:
            
                r10 = kotlin.Result.f27295e;
                r9 = kotlin.AbstractC3244b.m14747a(r9);
             */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0049  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(InterfaceC3808vu interfaceC3808vu, nv0<? super Unit> nv0Var) {
                StylesRepository$2$1$emit$1 stylesRepository$2$1$emit$1;
                int i;
                Object m22702syncFromBackendgIAlus$default;
                if (nv0Var instanceof StylesRepository$2$1$emit$1) {
                    stylesRepository$2$1$emit$1 = (StylesRepository$2$1$emit$1) nv0Var;
                    int i2 = stylesRepository$2$1$emit$1.label;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        stylesRepository$2$1$emit$1.label = i2 - Integer.MIN_VALUE;
                        Object obj = stylesRepository$2$1$emit$1.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                        i = stylesRepository$2$1$emit$1.label;
                        if (i != 0) {
                            AbstractC3244b.m14748b(obj);
                            Objects.checkIndex(0, 4);
                            if (interfaceC3808vu != null) {
                                if (interfaceC3808vu instanceof InterfaceC3808vu.a) {
                                    StylesRepository stylesRepository = this.this$0;
                                    stylesRepository$2$1$emit$1.L$0 = null;
                                    stylesRepository$2$1$emit$1.label = 1;
                                    m22702syncFromBackendgIAlus$default = StylesRepository.m22702syncFromBackendgIAlus$default(stylesRepository, false, stylesRepository$2$1$emit$1, 1, null);
                                } else if (interfaceC3808vu instanceof InterfaceC3808vu.b) {
                                    CoroutineScope coroutineScope = this.this$0.postScope;
                                    StylesRepository stylesRepository2 = this.this$0;
                                    stylesRepository2.postScope = stylesRepository2.newPostScope();
                                    CoroutineScopeKt.m15288b(coroutineScope, null);
                                    this.this$0._styles.setValue(null);
                                    this.this$0.lastSyncTimestamp.set(0L);
                                    StylesRepository stylesRepository3 = this.this$0;
                                    u55 u55Var = Result.f27295e;
                                    StyleDao styleDao = stylesRepository3.styleDao;
                                    stylesRepository$2$1$emit$1.L$0 = null;
                                    stylesRepository$2$1$emit$1.L$1 = null;
                                    stylesRepository$2$1$emit$1.label = 2;
                                }
                                return coroutineSingletons;
                            }
                            ra0.m18540d();
                            return null;
                        }
                        if (i == 1) {
                            AbstractC3244b.m14748b(obj);
                            m22702syncFromBackendgIAlus$default = ((Result) obj).f27296d;
                            CoroutineScope coroutineScope2 = this.$$this$launch;
                            Throwable m14743b = Result.m14743b(m22702syncFromBackendgIAlus$default);
                            if (m14743b != null) {
                                db0.m9175y("Failed to sync styles after auth update: ", m14743b.getMessage(), KotlinExtensionKt.tag(coroutineScope2), m14743b);
                            }
                            Result.m14742a(m22702syncFromBackendgIAlus$default);
                            return Unit.f27308a;
                        }
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                        Object m14747a = Unit.f27308a;
                        u55 u55Var2 = Result.f27295e;
                        CoroutineScope coroutineScope3 = this.$$this$launch;
                        Throwable m14743b2 = Result.m14743b(m14747a);
                        if (m14743b2 != null) {
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope3), "Failed to clear styles on sign out", m14743b2);
                        }
                        Result.m14742a(m14747a);
                        return Unit.f27308a;
                    }
                }
                stylesRepository$2$1$emit$1 = new StylesRepository$2$1$emit$1(this, nv0Var);
                Object obj2 = stylesRepository$2$1$emit$1.result;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
                i = stylesRepository$2$1$emit$1.label;
                if (i != 0) {
                }
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, nv0 nv0Var) {
                return emit((InterfaceC3808vu) obj, (nv0<? super Unit>) nv0Var);
            }
        }
    }
}

// ===== FILE: com/wispr/data/styles/StylesRepository_Factory.java =====
package com.wispr.data.styles;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.preferences.SharedPrefsManager;
import p000.xw4;

/* loaded from: classes2.dex */
public final class StylesRepository_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 sharedPrefsManagerProvider;
    private final xw4 styleDaoProvider;

    private StylesRepository_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        this.styleDaoProvider = xw4Var;
        this.authenticatorRepositoryProvider = xw4Var2;
        this.sharedPrefsManagerProvider = xw4Var3;
    }

    public static StylesRepository_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        return new StylesRepository_Factory(xw4Var, xw4Var2, xw4Var3);
    }

    public static StylesRepository newInstance(StyleDao styleDao, AuthenticatorRepository authenticatorRepository, SharedPrefsManager sharedPrefsManager) {
        return new StylesRepository(styleDao, authenticatorRepository, sharedPrefsManager);
    }

    @Override // p000.yw4
    public StylesRepository get() {
        return newInstance((StyleDao) this.styleDaoProvider.get(), (AuthenticatorRepository) this.authenticatorRepositoryProvider.get(), (SharedPrefsManager) this.sharedPrefsManagerProvider.get());
    }
}

// ===== FILE: com/wispr/data/styles/StylesSyncException.java =====
package com.wispr.data.styles;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/data/styles/StylesSyncException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class StylesSyncException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylesSyncException(String str) {
        super(str);
        str.getClass();
    }
}

// ===== FILE: com/wispr/data/styles/WritingStyle.java =====
package com.wispr.data.styles;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C3328d;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/data/styles/WritingStyle;", "", "value", "", "displayName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "getDisplayName", "FORMAL", "CASUAL", "VERY_CASUAL", "EXCITED", "DEFAULT", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WritingStyle {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ WritingStyle[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String displayName;
    private final String value;
    public static final WritingStyle FORMAL = new WritingStyle("FORMAL", 0, "formal", "Formal");
    public static final WritingStyle CASUAL = new WritingStyle("CASUAL", 1, "casual", "Casual");
    public static final WritingStyle VERY_CASUAL = new WritingStyle("VERY_CASUAL", 2, "veryCasual", "Very Casual");
    public static final WritingStyle EXCITED = new WritingStyle("EXCITED", 3, "excited", "Excited");
    public static final WritingStyle DEFAULT = new WritingStyle("DEFAULT", 4, "default", "Default");

    private static final /* synthetic */ WritingStyle[] $values() {
        return new WritingStyle[]{FORMAL, CASUAL, VERY_CASUAL, EXCITED, DEFAULT};
    }

    static {
        WritingStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
        INSTANCE = new Companion(null);
    }

    private WritingStyle(String str, int i, String str2, String str3) {
        this.value = str2;
        this.displayName = str3;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static WritingStyle valueOf(String str) {
        return (WritingStyle) Enum.valueOf(WritingStyle.class, str);
    }

    public static WritingStyle[] values() {
        return (WritingStyle[]) $VALUES.clone();
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getValue() {
        return this.value;
    }

    @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/data/styles/WritingStyle$Companion;", "", "<init>", "()V", "fromValue", "Lcom/wispr/data/styles/WritingStyle;", "value", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WritingStyle fromValue(String value) {
            Object obj;
            value.getClass();
            Iterator<E> it = WritingStyle.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (C3328d.m15207n(((WritingStyle) obj).getValue(), value, true)) {
                    break;
                }
            }
            return (WritingStyle) obj;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/data/styles/WritingStyleKt.java =====
package com.wispr.data.styles;

import com.wispr.flow.openapi.models.PersonalizationStyle;
import kotlin.Metadata;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0000¨\u0006\u0004"}, m14736d2 = {"toPersonalizationStyle", "Lcom/wispr/flow/openapi/models/PersonalizationStyle;", "Lcom/wispr/data/styles/WritingStyle;", "toWritingStyle", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WritingStyleKt {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[WritingStyle.values().length];
            try {
                iArr[WritingStyle.FORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WritingStyle.CASUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WritingStyle.VERY_CASUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WritingStyle.EXCITED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WritingStyle.DEFAULT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PersonalizationStyle.values().length];
            try {
                iArr2[PersonalizationStyle.Formal.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PersonalizationStyle.Casual.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PersonalizationStyle.VeryCasual.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[PersonalizationStyle.Excited.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[PersonalizationStyle.Genz.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[PersonalizationStyle.Default.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final PersonalizationStyle toPersonalizationStyle(WritingStyle writingStyle) {
        writingStyle.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[writingStyle.ordinal()];
        if (i == 1) {
            return PersonalizationStyle.Formal;
        }
        if (i == 2) {
            return PersonalizationStyle.Casual;
        }
        if (i == 3) {
            return PersonalizationStyle.VeryCasual;
        }
        if (i == 4) {
            return PersonalizationStyle.Excited;
        }
        if (i == 5) {
            return PersonalizationStyle.Default;
        }
        ra0.m18540d();
        return null;
    }

    public static final WritingStyle toWritingStyle(PersonalizationStyle personalizationStyle) {
        personalizationStyle.getClass();
        switch (WhenMappings.$EnumSwitchMapping$1[personalizationStyle.ordinal()]) {
            case 1:
                return WritingStyle.FORMAL;
            case 2:
                return WritingStyle.CASUAL;
            case 3:
                return WritingStyle.VERY_CASUAL;
            case 4:
                return WritingStyle.EXCITED;
            case 5:
            case 6:
                return WritingStyle.DEFAULT;
            default:
                ra0.m18540d();
                return null;
        }
    }
}
