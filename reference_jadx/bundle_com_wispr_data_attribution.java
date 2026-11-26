
// ===== FILE: com/wispr/data/attribution/AttributionItem.java =====
package com.wispr.data.attribution;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/data/attribution/AttributionItem;", "", DiagnosticsEntry.ID_KEY, "", "label", CustomerIOPushNotificationHandler.TITLE_KEY, "secondaryAttributes", "Lcom/wispr/data/attribution/SecondaryType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/data/attribution/SecondaryType;)V", "getId", "()Ljava/lang/String;", "getLabel", "getTitle", "getSecondaryAttributes", "()Lcom/wispr/data/attribution/SecondaryType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class AttributionItem {
    private final String id;
    private final String label;
    private final SecondaryType secondaryAttributes;
    private final String title;

    public AttributionItem(String str, String str2, String str3, SecondaryType secondaryType) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        secondaryType.getClass();
        this.id = str;
        this.label = str2;
        this.title = str3;
        this.secondaryAttributes = secondaryType;
    }

    public static /* synthetic */ AttributionItem copy$default(AttributionItem attributionItem, String str, String str2, String str3, SecondaryType secondaryType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = attributionItem.id;
        }
        if ((i & 2) != 0) {
            str2 = attributionItem.label;
        }
        if ((i & 4) != 0) {
            str3 = attributionItem.title;
        }
        if ((i & 8) != 0) {
            secondaryType = attributionItem.secondaryAttributes;
        }
        return attributionItem.copy(str, str2, str3, secondaryType);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component4, reason: from getter */
    public final SecondaryType getSecondaryAttributes() {
        return this.secondaryAttributes;
    }

    public final AttributionItem copy(String id, String label, String title, SecondaryType secondaryAttributes) {
        id.getClass();
        label.getClass();
        title.getClass();
        secondaryAttributes.getClass();
        return new AttributionItem(id, label, title, secondaryAttributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttributionItem)) {
            return false;
        }
        AttributionItem attributionItem = (AttributionItem) other;
        return Intrinsics.m14858c(this.id, attributionItem.id) && Intrinsics.m14858c(this.label, attributionItem.label) && Intrinsics.m14858c(this.title, attributionItem.title) && Intrinsics.m14858c(this.secondaryAttributes, attributionItem.secondaryAttributes);
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final SecondaryType getSecondaryAttributes() {
        return this.secondaryAttributes;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.secondaryAttributes.hashCode() + xp5.m20974f(xp5.m20974f(this.id.hashCode() * 31, this.label, 31), this.title, 31);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.label;
        String str3 = this.title;
        SecondaryType secondaryType = this.secondaryAttributes;
        StringBuilder m11491m = AbstractC2387g.m11491m("AttributionItem(id=", str, ", label=", str2, ", title=");
        m11491m.append(str3);
        m11491m.append(", secondaryAttributes=");
        m11491m.append(secondaryType);
        m11491m.append(")");
        return m11491m.toString();
    }
}

// ===== FILE: com/wispr/data/attribution/AttributionItemKt.java =====
package com.wispr.data.attribution;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.data.attribution.SecondaryType;
import com.wispr.flowapp.activity.PipAccessibilityDelayGate;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.C3328d;
import kotlin.text.StringsKt;

@Metadata(m14735d1 = {"\u0000$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0018\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0002*\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0006H\u0002\u001a\u001e\u0010\b\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0006H\u0002\u001a\u0018\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a\u001c\u0010\r\u001a\u0004\u0018\u00010\u0002*\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0006H\u0002\u001a\u001e\u0010\u000e\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0006H\u0002\"\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m14736d2 = {"parseAttributionPayload", "", "Lcom/wispr/data/attribution/AttributionItem;", PipAccessibilityDelayGate.DELAY_SOURCE_PAYLOAD, "", "toAttributionItem", "", "", "parseSecondaryType", "Lcom/wispr/data/attribution/SecondaryType;", "obj", "OTHER_SECONDARY_ATTRIBUTE_ID", "parseInlineAttributionPayload", "toInlineAttributionItem", "parseInlineSecondaryType", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AttributionItemKt {
    public static final String OTHER_SECONDARY_ATTRIBUTE_ID = "other";

    public static final List<AttributionItem> parseAttributionPayload(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            List list = obj instanceof List ? (List) obj : null;
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AttributionItem attributionItem = toAttributionItem((Map) it.next());
                if (attributionItem != null) {
                    arrayList.add(attributionItem);
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final List<AttributionItem> parseInlineAttributionPayload(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            List list = obj instanceof List ? (List) obj : null;
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AttributionItem inlineAttributionItem = toInlineAttributionItem((Map) it.next());
                if (inlineAttributionItem != null) {
                    arrayList.add(inlineAttributionItem);
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final SecondaryType parseInlineSecondaryType(Map<String, ? extends Object> map) {
        AttributionSecondaryAttribute attributionSecondaryAttribute;
        Object obj = map.get("secondaryAttributes");
        if (obj == null) {
            return SecondaryType.None.INSTANCE;
        }
        if ((obj instanceof String) && C3328d.m15207n(StringsKt.m15189h0((String) obj).toString(), "other", true)) {
            return SecondaryType.FreeText.INSTANCE;
        }
        List<Map> list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            return SecondaryType.None.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (Map map2 : list) {
            Object obj2 = map2.get(DiagnosticsEntry.ID_KEY);
            String str = obj2 instanceof String ? (String) obj2 : null;
            if (str != null) {
                Object obj3 = map2.get(CustomerIOPushNotificationHandler.TITLE_KEY);
                String str2 = obj3 instanceof String ? (String) obj3 : null;
                if (str2 != null) {
                    Object obj4 = map2.get("icon");
                    Boolean bool = obj4 instanceof Boolean ? (Boolean) obj4 : null;
                    boolean booleanValue = bool != null ? bool.booleanValue() : false;
                    boolean m15207n = C3328d.m15207n(StringsKt.m15189h0(str).toString(), "other", true);
                    if (!m15207n || !z) {
                        if (m15207n) {
                            z = true;
                        }
                        if (m15207n) {
                            str = "other";
                        }
                        attributionSecondaryAttribute = new AttributionSecondaryAttribute(str, str2, booleanValue);
                        if (attributionSecondaryAttribute == null) {
                            arrayList.add(attributionSecondaryAttribute);
                        }
                    }
                }
            }
            attributionSecondaryAttribute = null;
            if (attributionSecondaryAttribute == null) {
            }
        }
        return !arrayList.isEmpty() ? new SecondaryType.Options(arrayList) : SecondaryType.None.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0031 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final SecondaryType parseSecondaryType(Map<String, ? extends Object> map) {
        AttributionSecondaryAttribute attributionSecondaryAttribute;
        Object obj = map.get("secondaryAttributes");
        if (obj == null) {
            return SecondaryType.None.INSTANCE;
        }
        if ((obj instanceof String) && obj.equals("other")) {
            return SecondaryType.FreeText.INSTANCE;
        }
        List<Map> list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            return SecondaryType.None.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        for (Map map2 : list) {
            Object obj2 = map2.get(DiagnosticsEntry.ID_KEY);
            String str = obj2 instanceof String ? (String) obj2 : null;
            if (str != null) {
                Object obj3 = map2.get(CustomerIOPushNotificationHandler.TITLE_KEY);
                String str2 = obj3 instanceof String ? (String) obj3 : null;
                if (str2 != null) {
                    Object obj4 = map2.get("icon");
                    Boolean bool = obj4 instanceof Boolean ? (Boolean) obj4 : null;
                    attributionSecondaryAttribute = new AttributionSecondaryAttribute(str, str2, bool != null ? bool.booleanValue() : false);
                    if (attributionSecondaryAttribute == null) {
                        arrayList.add(attributionSecondaryAttribute);
                    }
                }
            }
            attributionSecondaryAttribute = null;
            if (attributionSecondaryAttribute == null) {
            }
        }
        return !arrayList.isEmpty() ? new SecondaryType.Options(arrayList) : SecondaryType.None.INSTANCE;
    }

    private static final AttributionItem toAttributionItem(Map<String, ? extends Object> map) {
        Object obj = map.get(DiagnosticsEntry.ID_KEY);
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            return null;
        }
        Object obj2 = map.get("label");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 == null) {
            str2 = "";
        }
        Object obj3 = map.get(CustomerIOPushNotificationHandler.TITLE_KEY);
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        if (str3 == null) {
            return null;
        }
        return new AttributionItem(str, str2, str3, parseSecondaryType(map));
    }

    private static final AttributionItem toInlineAttributionItem(Map<String, ? extends Object> map) {
        Object obj = map.get(DiagnosticsEntry.ID_KEY);
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            return null;
        }
        Object obj2 = map.get("label");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 == null) {
            str2 = "";
        }
        Object obj3 = map.get(CustomerIOPushNotificationHandler.TITLE_KEY);
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        if (str3 == null) {
            return null;
        }
        return new AttributionItem(str, str2, str3, parseInlineSecondaryType(map));
    }
}

// ===== FILE: com/wispr/data/attribution/AttributionSecondaryAttribute.java =====
package com.wispr.data.attribution;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/data/attribution/AttributionSecondaryAttribute;", "", DiagnosticsEntry.ID_KEY, "", CustomerIOPushNotificationHandler.TITLE_KEY, "icon", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getTitle", "getIcon", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class AttributionSecondaryAttribute {
    private final boolean icon;
    private final String id;
    private final String title;

    public AttributionSecondaryAttribute(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.id = str;
        this.title = str2;
        this.icon = z;
    }

    public static /* synthetic */ AttributionSecondaryAttribute copy$default(AttributionSecondaryAttribute attributionSecondaryAttribute, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = attributionSecondaryAttribute.id;
        }
        if ((i & 2) != 0) {
            str2 = attributionSecondaryAttribute.title;
        }
        if ((i & 4) != 0) {
            z = attributionSecondaryAttribute.icon;
        }
        return attributionSecondaryAttribute.copy(str, str2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIcon() {
        return this.icon;
    }

    public final AttributionSecondaryAttribute copy(String id, String title, boolean icon) {
        id.getClass();
        title.getClass();
        return new AttributionSecondaryAttribute(id, title, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttributionSecondaryAttribute)) {
            return false;
        }
        AttributionSecondaryAttribute attributionSecondaryAttribute = (AttributionSecondaryAttribute) other;
        return Intrinsics.m14858c(this.id, attributionSecondaryAttribute.id) && Intrinsics.m14858c(this.title, attributionSecondaryAttribute.title) && this.icon == attributionSecondaryAttribute.icon;
    }

    public final boolean getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return Boolean.hashCode(this.icon) + xp5.m20974f(this.id.hashCode() * 31, this.title, 31);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.title;
        return AbstractC2387g.m11489k(AbstractC2387g.m11491m("AttributionSecondaryAttribute(id=", str, ", title=", str2, ", icon="), this.icon, ")");
    }

    public /* synthetic */ AttributionSecondaryAttribute(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z);
    }
}

// ===== FILE: com/wispr/data/attribution/SecondaryType.java =====
package com.wispr.data.attribution;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/data/attribution/SecondaryType;", "", "Options", "FreeText", "None", "Lcom/wispr/data/attribution/SecondaryType$FreeText;", "Lcom/wispr/data/attribution/SecondaryType$None;", "Lcom/wispr/data/attribution/SecondaryType$Options;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface SecondaryType {

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/attribution/SecondaryType$FreeText;", "Lcom/wispr/data/attribution/SecondaryType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class FreeText implements SecondaryType {
        public static final FreeText INSTANCE = new FreeText();

        private FreeText() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FreeText);
        }

        public int hashCode() {
            return -1453432524;
        }

        public String toString() {
            return "FreeText";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/attribution/SecondaryType$None;", "Lcom/wispr/data/attribution/SecondaryType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class None implements SecondaryType {
        public static final None INSTANCE = new None();

        private None() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof None);
        }

        public int hashCode() {
            return -1222620109;
        }

        public String toString() {
            return "None";
        }
    }

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/data/attribution/SecondaryType$Options;", "Lcom/wispr/data/attribution/SecondaryType;", "items", "", "Lcom/wispr/data/attribution/AttributionSecondaryAttribute;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Options implements SecondaryType {
        private final List<AttributionSecondaryAttribute> items;

        public Options(List<AttributionSecondaryAttribute> list) {
            list.getClass();
            this.items = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Options copy$default(Options options, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = options.items;
            }
            return options.copy(list);
        }

        public final List<AttributionSecondaryAttribute> component1() {
            return this.items;
        }

        public final Options copy(List<AttributionSecondaryAttribute> items) {
            items.getClass();
            return new Options(items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Options) && Intrinsics.m14858c(this.items, ((Options) other).items);
        }

        public final List<AttributionSecondaryAttribute> getItems() {
            return this.items;
        }

        public int hashCode() {
            return this.items.hashCode();
        }

        public String toString() {
            return xp5.m20981m("Options(items=", ")", this.items);
        }
    }
}
