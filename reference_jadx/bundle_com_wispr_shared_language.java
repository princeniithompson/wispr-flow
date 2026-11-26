
// ===== FILE: com/wispr/shared/language/Language.java =====
package com.wispr.shared.language;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.bp2;
import p000.db0;
import p000.jm0;
import p000.y63;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/shared/language/Language;", "", "code", "", "displayName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getDisplayName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Language {
    private final String code;
    private final String displayName;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<String, String> LANGUAGES = C3248c.m14838f(new Pair("en", "English"), new Pair("engb", "English - British"), new Pair("zh", "Chinese - Traditional (繁體中文)"), new Pair("zhcn", "Chinese - Simplified (简体中文)"), new Pair("de", "German (Deutsch)"), new Pair("dech", "German - Swiss (Deutsch)"), new Pair("es", "Spanish (Español)"), new Pair("ru", "Russian (Русский)"), new Pair("ko", "Korean (한국어)"), new Pair("fr", "French (Français)"), new Pair("ja", "Japanese (日本語)"), new Pair("pt", "Portuguese (Português)"), new Pair("tr", "Turkish (Türkçe)"), new Pair("pl", "Polish (Polski)"), new Pair("ca", "Catalan (Català)"), new Pair("nl", "Dutch (Nederlands)"), new Pair("ar", "Arabic (العربية)"), new Pair("sv", "Swedish (Svenska)"), new Pair("it", "Italian (Italiano)"), new Pair(DiagnosticsEntry.ID_KEY, "Indonesian (Bahasa)"), new Pair("hi", "Hindi (हिन्दी)"), new Pair("hien", "Hinglish"), new Pair("fi", "Finnish (Suomi)"), new Pair("vi", "Vietnamese (Tiếng Việt)"), new Pair("he", "Hebrew (עברית)"), new Pair("uk", "Ukrainian (Українська)"), new Pair("el", "Greek (Ελληνικά)"), new Pair("ms", "Malay (Bahasa Melayu)"), new Pair("cs", "Czech (Čeština)"), new Pair("ro", "Romanian (Română)"), new Pair("da", "Danish (Dansk)"), new Pair("hu", "Hungarian (Magyar)"), new Pair("ta", "Tamil (தமிழ்)"), new Pair("no", "Norwegian (Norsk)"), new Pair("th", "Thai (ไทย)"), new Pair("ur", "Urdu (اردو)"), new Pair("hr", "Croatian (Hrvatski)"), new Pair("bg", "Bulgarian (Български)"), new Pair("lt", "Lithuanian (Lietuvių)"), new Pair("la", "Latin (Latina)"), new Pair("mi", "Maori (Māori)"), new Pair("ml", "Malayalam (മലയാളം)"), new Pair("cy", "Welsh (Cymraeg)"), new Pair("sk", "Slovak (Slovenčina)"), new Pair("te", "Telugu (తెలుగు)"), new Pair("fa", "Persian (فارسی)"), new Pair("lv", "Latvian (Latviešu)"), new Pair("bn", "Bengali (বাংলা)"), new Pair("sr", "Serbian (Српски)"), new Pair("az", "Azerbaijani (Azərbaycan)"), new Pair("sl", "Slovenian (Slovenščina)"), new Pair("kn", "Kannada (ಕನ್ನಡ)"), new Pair("et", "Estonian (Eesti)"), new Pair("mk", "Macedonian (Македонски)"), new Pair("br", "Breton (Brezhoneg)"), new Pair("eu", "Basque (Euskara)"), new Pair("is", "Icelandic (Íslenska)"), new Pair("hy", "Armenian (Հայերեն)"), new Pair("ne", "Nepali (नेपाली)"), new Pair("mn", "Mongolian (Монгол)"), new Pair("bs", "Bosnian (Bosanski)"), new Pair("kk", "Kazakh (Қазақша)"), new Pair("sq", "Albanian (Shqip)"), new Pair("sw", "Swahili (Kiswahili)"), new Pair("gl", "Galician (Galego)"), new Pair("mr", "Marathi (मराठी)"), new Pair("pa", "Punjabi (ਪੰਜਾਬੀ)"), new Pair("si", "Sinhala (සිංහල)"), new Pair("km", "Khmer (ខ្មែរ)"), new Pair("sn", "Shona (chiShona)"), new Pair("yo", "Yoruba (Yorùbá)"), new Pair("so", "Somali (Soomaali)"), new Pair("af", "Afrikaans"), new Pair("oc", "Occitan (Occitan)"), new Pair("ka", "Georgian (ქართული)"), new Pair("be", "Belarusian (Беларуская)"), new Pair("tg", "Tajik (Тоҷикӣ)"), new Pair("sd", "Sindhi (سنڌي)"), new Pair("gu", "Gujarati (ગુજરાતી)"), new Pair("am", "Amharic (አማርኛ)"), new Pair("yi", "Yiddish (ייִדיש)"), new Pair("lo", "Lao (ລາວ)"), new Pair("uz", "Uzbek (Oʻzbek)"), new Pair("fo", "Faroese (Føroyskt)"), new Pair("ht", "Haitian Creole (Kreyòl Ayisyen)"), new Pair("ps", "Pashto (پښتو)"), new Pair("tk", "Turkmen (Türkmen)"), new Pair("nn", "Nynorsk"), new Pair("mt", "Maltese (Malti)"), new Pair("sa", "Sanskrit (संस्कृतम्)"), new Pair("lb", "Luxembourgish (Lëtzebuergesch)"), new Pair("my", "Myanmar (မြန်မာ)"), new Pair("bo", "Tibetan (བོད་སྐད)"), new Pair("tl", "Tagalog"), new Pair("mg", "Malagasy"), new Pair("as", "Assamese (অসমীয়া)"), new Pair("tt", "Tatar (Татар)"), new Pair("haw", "Hawaiian (ʻŌlelo Hawaiʻi)"), new Pair("ln", "Lingala (Lingála)"), new Pair("ha", "Hausa"), new Pair("ba", "Bashkir (Башҡортса)"), new Pair("jv", "Javanese (Basa Jawa)"), new Pair("su", "Sundanese (Basa Sunda)"), new Pair("yue", "Cantonese (粵語)"));
    private static final y63 LANGUAGE_TO_CODE$delegate = C3243a.m14746b(new bp2(14));
    private static final Map<String, String> CLASHING_LANGUAGES = C3248c.m14838f(new Pair("engb", "en"), new Pair("en", "engb"), new Pair("hien", "hi"), new Pair("hi", "hien"), new Pair("zhcn", "zh"), new Pair("zh", "zhcn"), new Pair("dech", "de"), new Pair("de", "dech"));

    public Language(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.code = str;
        this.displayName = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map LANGUAGE_TO_CODE_delegate$lambda$0() {
        Map<String, String> map = LANGUAGES;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new Pair(entry.getValue(), entry.getKey()));
        }
        return C3248c.m14847o(arrayList);
    }

    public static /* synthetic */ Language copy$default(Language language, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = language.code;
        }
        if ((i & 2) != 0) {
            str2 = language.displayName;
        }
        return language.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    public final Language copy(String code, String displayName) {
        code.getClass();
        displayName.getClass();
        return new Language(code, displayName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Language)) {
            return false;
        }
        Language language = (Language) other;
        return Intrinsics.m14858c(this.code, language.code) && Intrinsics.m14858c(this.displayName, language.displayName);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public int hashCode() {
        return this.displayName.hashCode() + (this.code.hashCode() * 31);
    }

    public String toString() {
        return db0.m9161k("Language(code=", this.code, ", displayName=", this.displayName, ")");
    }

    @Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u000bJ\u0017\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u000bJ\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u000bR'\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00148\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0018R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, m14736d2 = {"Lcom/wispr/shared/language/Language$Companion;", "", "<init>", "()V", "", "Lcom/wispr/shared/language/Language;", "getAllLanguages", "()Ljava/util/List;", "", "code", "getDisplayName", "(Ljava/lang/String;)Ljava/lang/String;", "displayName", "getCode", "fromCode", "(Ljava/lang/String;)Lcom/wispr/shared/language/Language;", "language", "removeCustomLanguages", "getClashingLanguage", "toLanguageCode", "", "LANGUAGE_TO_CODE$delegate", "Ly63;", "getLANGUAGE_TO_CODE", "()Ljava/util/Map;", "LANGUAGE_TO_CODE", "CLASHING_LANGUAGES", "Ljava/util/Map;", "getCLASHING_LANGUAGES", "LANGUAGES", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Map<String, String> getLANGUAGE_TO_CODE() {
            return (Map) Language.LANGUAGE_TO_CODE$delegate.getF27288d();
        }

        public final Language fromCode(String code) {
            code.getClass();
            String str = (String) Language.LANGUAGES.get(code);
            if (str == null) {
                return null;
            }
            return new Language(code, str);
        }

        public final List<Language> getAllLanguages() {
            Map map = Language.LANGUAGES;
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new Language((String) entry.getKey(), (String) entry.getValue()));
            }
            return CollectionsKt.m14778i0(arrayList, new Comparator() { // from class: com.wispr.shared.language.Language$Companion$getAllLanguages$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return jm0.m14287a(((Language) t).getDisplayName(), ((Language) t2).getDisplayName());
                }
            });
        }

        public final Map<String, String> getCLASHING_LANGUAGES() {
            return Language.CLASHING_LANGUAGES;
        }

        public final String getClashingLanguage(String code) {
            code.getClass();
            return getCLASHING_LANGUAGES().get(code);
        }

        public final String getCode(String displayName) {
            displayName.getClass();
            return getLANGUAGE_TO_CODE().get(displayName);
        }

        public final String getDisplayName(String code) {
            code.getClass();
            return (String) Language.LANGUAGES.get(code);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String removeCustomLanguages(String language) {
            language.getClass();
            switch (language.hashCode()) {
                case 3079334:
                    return !language.equals("dech") ? language : "de";
                case 3117892:
                    if (language.equals("engb")) {
                        return "en";
                    }
                    break;
                case 3202410:
                    if (language.equals("hien")) {
                        return "hi";
                    }
                    break;
                case 3737625:
                    if (language.equals("zhcn")) {
                        return "zh";
                    }
                    break;
            }
        }

        public final String toLanguageCode(String language) {
            String str;
            language.getClass();
            return Language.LANGUAGES.containsKey(language) ? language : (!getLANGUAGE_TO_CODE().containsKey(language) || (str = getLANGUAGE_TO_CODE().get(language)) == null) ? "" : str;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/shared/language/LanguageSuggestions.java =====
package com.wispr.shared.language;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.shared.language.Language;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3245a;
import kotlin.collections.C3246b;
import kotlin.collections.C3248c;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007R#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/shared/language/LanguageSuggestions;", "", "<init>", "()V", "REGION_SUGGESTED_LANGUAGES", "", "", "", "getREGION_SUGGESTED_LANGUAGES", "()Ljava/util/Map;", "forRegion", "Lcom/wispr/shared/language/Language;", "region", "selectedLanguages", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class LanguageSuggestions {
    public static final LanguageSuggestions INSTANCE = new LanguageSuggestions();
    private static final Map<String, List<String>> REGION_SUGGESTED_LANGUAGES = C3248c.m14838f(new Pair("AE", C3246b.m14801j("en", "ar")), new Pair("AR", C3246b.m14801j("es", "en")), new Pair("AT", C3246b.m14801j("de", "en")), new Pair("AU", C3245a.m14794c("en")), new Pair("AZ", C3246b.m14801j("en", "az", "ru", "fa")), new Pair("BA", C3246b.m14801j("en", "bs", "sr", "hr")), new Pair("BD", C3246b.m14801j("en", "bn")), new Pair("BE", C3246b.m14801j("nl", "en", "fr")), new Pair("BG", C3246b.m14801j("bg", "en")), new Pair("BR", C3246b.m14801j("pt", "en")), new Pair("CA", C3246b.m14801j("en", "fr")), new Pair("CH", C3246b.m14801j("de", "en", "fr")), new Pair("CL", C3246b.m14801j("es", "en")), new Pair("CO", C3246b.m14801j("es", "en")), new Pair("CZ", C3246b.m14801j("cs", "en")), new Pair("DE", C3246b.m14801j("de", "en")), new Pair("DK", C3246b.m14801j("da", "en")), new Pair("EG", C3246b.m14801j("en", "ar")), new Pair("ES", C3246b.m14801j("es", "en")), new Pair("FI", C3246b.m14801j("en", "fi")), new Pair("FR", C3246b.m14801j("fr", "en")), new Pair("GB", C3245a.m14794c("en")), new Pair("GR", C3246b.m14801j("el", "en")), new Pair("HK", C3246b.m14801j("en", "zh")), new Pair("HU", C3246b.m14801j("hu", "en")), new Pair("ID", C3246b.m14801j("en", DiagnosticsEntry.ID_KEY)), new Pair("IE", C3245a.m14794c("en")), new Pair("IL", C3246b.m14801j("he", "en")), new Pair("IN", C3246b.m14801j("en", "hien", "hi")), new Pair("IT", C3246b.m14801j("it", "en")), new Pair("JP", C3246b.m14801j("ja", "en")), new Pair("KE", C3245a.m14794c("en")), new Pair("KR", C3246b.m14801j("ko", "en")), new Pair("MX", C3246b.m14801j("es", "en")), new Pair("MY", C3246b.m14801j("en", "ms", "zhcn")), new Pair("NG", C3245a.m14794c("en")), new Pair("NL", C3246b.m14801j("nl", "en")), new Pair("NO", C3246b.m14801j("en", "no")), new Pair("NP", C3246b.m14801j("en", "ne")), new Pair("NZ", C3245a.m14794c("en")), new Pair("PE", C3246b.m14801j("es", "en")), new Pair("PH", C3246b.m14801j("en", "tl")), new Pair("PK", C3246b.m14801j("en", "ur")), new Pair("PL", C3246b.m14801j("pl", "en", "ru")), new Pair("PT", C3246b.m14801j("pt", "en")), new Pair("RO", C3246b.m14801j("ro", "en")), new Pair("RU", C3245a.m14794c("ru")), new Pair("SA", C3246b.m14801j("en", "ar")), new Pair("SE", C3246b.m14801j("en", "sv")), new Pair("SG", C3246b.m14801j("en", "zhcn")), new Pair("TH", C3246b.m14801j("th", "en")), new Pair("TR", C3246b.m14801j("tr", "en")), new Pair("TW", C3246b.m14801j("zh", "en")), new Pair("UA", C3246b.m14801j("uk", "en")), new Pair("US", C3245a.m14794c("en")), new Pair("VN", C3246b.m14801j("vi", "en")), new Pair("ZA", C3246b.m14801j("en", "af")));

    private LanguageSuggestions() {
    }

    public final List<Language> forRegion(String region, List<Language> selectedLanguages) {
        selectedLanguages.getClass();
        if (region == null || StringsKt.m15169N(region)) {
            return EmptyList.f27311d;
        }
        HashSet hashSet = new HashSet();
        Iterator<T> it = selectedLanguages.iterator();
        while (it.hasNext()) {
            hashSet.add(((Language) it.next()).getCode());
        }
        Map<String, List<String>> map = REGION_SUGGESTED_LANGUAGES;
        String upperCase = region.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        List<String> list = map.get(upperCase);
        if (list == null) {
            list = EmptyList.f27311d;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = (String) obj;
            if (!hashSet.contains(str) && !CollectionsKt.m14751H(Language.INSTANCE.getClashingLanguage(str), hashSet)) {
                arrayList.add(obj);
            }
        }
        Language.Companion companion = Language.INSTANCE;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Language fromCode = companion.fromCode((String) it2.next());
            if (fromCode != null) {
                arrayList2.add(fromCode);
            }
        }
        return arrayList2;
    }

    public final Map<String, List<String>> getREGION_SUGGESTED_LANGUAGES() {
        return REGION_SUGGESTED_LANGUAGES;
    }
}

// ===== FILE: com/wispr/shared/language/LanguageToggleKt.java =====
package com.wispr.shared.language;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p000.b10;
import p000.sk0;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0005"}, m14736d2 = {"toggleLanguage", "", "Lcom/wispr/shared/language/Language;", "language", "selectLanguage", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class LanguageToggleKt {
    public static final List<Language> selectLanguage(List<Language> list, Language language) {
        list.getClass();
        language.getClass();
        if (list.contains(language)) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list);
        String clashingLanguage = Language.INSTANCE.getClashingLanguage(language.getCode());
        if (clashingLanguage != null) {
            b10 b10Var = new b10(25);
            b10Var.f7369e = clashingLanguage;
            VarHandle.storeStoreFence();
            sk0.m19093x(arrayList, b10Var);
        }
        arrayList.add(language);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean selectLanguage$lambda$0$0(String str, Language language) {
        language.getClass();
        return Intrinsics.m14858c(language.getCode(), str);
    }

    public static final List<Language> toggleLanguage(List<Language> list, Language language) {
        list.getClass();
        language.getClass();
        return list.contains(language) ? CollectionsKt.m14767X(language, list) : selectLanguage(list, language);
    }
}
