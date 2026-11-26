// Package bundle: com.revenuecat.purchases.customercenter.events (13 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.events.CustomerCenterDisplayMode
// ============================================================
package com.revenuecat.purchases.customercenter.events;

public final class CustomerCenterDisplayMode extends Enum {
    private static final CustomerCenterDisplayMode[] $VALUES;
    private static final y63 $cachedSerializer$delegate;
    public static final CustomerCenterDisplayMode$Companion Companion;
    public static final CustomerCenterDisplayMode FULL_SCREEN;

    private static final CustomerCenterDisplayMode[] $values() {
        return v0;
    }

    static <clinit>() {
        new CustomerCenterDisplayMode("FULL_SCREEN", 0);
        FULL_SCREEN = new CustomerCenterDisplayMode(..);
        CustomerCenterDisplayMode.$values();
        $VALUES = CustomerCenterDisplayMode.$values(..);
        new CustomerCenterDisplayMode$Companion(0);
        Companion = new CustomerCenterDisplayMode$Companion(..);
        a.a(LazyThreadSafetyMode.e, CustomerCenterDisplayMode$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private CustomerCenterDisplayMode(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return CustomerCenterDisplayMode.$cachedSerializer$delegate;
    }

    public static CustomerCenterDisplayMode valueOf(String p0) {
        Enum.valueOf(CustomerCenterDisplayMode.class, p0);
        return Enum.valueOf(..);
    }

    public static CustomerCenterDisplayMode[] values() {
        CustomerCenterDisplayMode.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.events.CustomerCenterEventType
// ============================================================
package com.revenuecat.purchases.customercenter.events;

public final class CustomerCenterEventType extends Enum {
    private static final CustomerCenterEventType[] $VALUES;
    private static final y63 $cachedSerializer$delegate;
    public static final CustomerCenterEventType$Companion Companion;
    public static final CustomerCenterEventType IMPRESSION;
    public static final CustomerCenterEventType SURVEY_OPTION_CHOSEN;

    private static final CustomerCenterEventType[] $values() {
        return v0;
    }

    static <clinit>() {
        new CustomerCenterEventType("IMPRESSION", 0);
        IMPRESSION = new CustomerCenterEventType(..);
        new CustomerCenterEventType("SURVEY_OPTION_CHOSEN", 1);
        SURVEY_OPTION_CHOSEN = new CustomerCenterEventType(..);
        CustomerCenterEventType.$values();
        $VALUES = CustomerCenterEventType.$values(..);
        new CustomerCenterEventType$Companion(0);
        Companion = new CustomerCenterEventType$Companion(..);
        a.a(LazyThreadSafetyMode.e, CustomerCenterEventType$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private CustomerCenterEventType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return CustomerCenterEventType.$cachedSerializer$delegate;
    }

    public static CustomerCenterEventType valueOf(String p0) {
        Enum.valueOf(CustomerCenterEventType.class, p0);
        return Enum.valueOf(..);
    }

    public static CustomerCenterEventType[] values() {
        CustomerCenterEventType.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.events.CustomerCenterImpressionEvent
// ============================================================
package com.revenuecat.purchases.customercenter.events;

public final class CustomerCenterImpressionEvent {
    private final CustomerCenterImpressionEvent$CreationData creationData;
    private final CustomerCenterImpressionEvent$Data data;

    public CustomerCenterImpressionEvent(CustomerCenterImpressionEvent$CreationData p0, CustomerCenterImpressionEvent$Data p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        creationData = p0;
        data = p1;
        return;
    }

    public CustomerCenterImpressionEvent(CustomerCenterImpressionEvent$CreationData p0, CustomerCenterImpressionEvent$Data p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_b;
        new CustomerCenterImpressionEvent$CreationData(0, 0, 3, 0);
      L_b:
        new CustomerCenterImpressionEvent(new CustomerCenterImpressionEvent$CreationData(..), p1);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(creationData, creationData);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(data, data);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final CustomerCenterImpressionEvent$CreationData getCreationData() {
        return creationData;
    }

    public final CustomerCenterImpressionEvent$Data getData() {
        return data;
    }

    public int hashCode() {
        creationData.hashCode();
        data.hashCode();
        return CustomerCenterImpressionEvent$Data.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CustomerCenterImpressionEvent(creationData=");
        new StringBuilder(..).append(creationData);
        new StringBuilder(..).append(", data=");
        new StringBuilder(..).append(data);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.events.CustomerCenterSurveyOptionChosenEvent
// ============================================================
package com.revenuecat.purchases.customercenter.events;

public final class CustomerCenterSurveyOptionChosenEvent {
    public static final CustomerCenterSurveyOptionChosenEvent$Companion Companion;
    private static final wu2 json;
    private final CustomerCenterSurveyOptionChosenEvent$CreationData creationData;
    private final CustomerCenterSurveyOptionChosenEvent$Data data;

    static <clinit>() {
        new CustomerCenterSurveyOptionChosenEvent$Companion(0);
        Companion = new CustomerCenterSurveyOptionChosenEvent$Companion(..);
        json = xu2.d;
        return;
    }

    public CustomerCenterSurveyOptionChosenEvent(CustomerCenterSurveyOptionChosenEvent$CreationData p0, CustomerCenterSurveyOptionChosenEvent$Data p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        creationData = p0;
        data = p1;
        return;
    }

    public CustomerCenterSurveyOptionChosenEvent(CustomerCenterSurveyOptionChosenEvent$CreationData p0, CustomerCenterSurveyOptionChosenEvent$Data p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_b;
        new CustomerCenterSurveyOptionChosenEvent$CreationData(0, 0, 3, 0);
      L_b:
        new CustomerCenterSurveyOptionChosenEvent(new CustomerCenterSurveyOptionChosenEvent$CreationData(..), p1);
        return;
    }

    public static final wu2 access$getJson$cp() {
        return CustomerCenterSurveyOptionChosenEvent.json;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(creationData, creationData);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(data, data);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final CustomerCenterSurveyOptionChosenEvent$CreationData getCreationData() {
        return creationData;
    }

    public final CustomerCenterSurveyOptionChosenEvent$Data getData() {
        return data;
    }

    public int hashCode() {
        creationData.hashCode();
        data.hashCode();
        return CustomerCenterSurveyOptionChosenEvent$Data.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CustomerCenterSurveyOptionChosenEvent(creationData=");
        new StringBuilder(..).append(creationData);
        new StringBuilder(..).append(", data=");
        new StringBuilder(..).append(data);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.events.CustomerCenterDisplayMode$Companion
// ============================================================
package com.revenuecat.purchases.customercenter.events;

public final class CustomerCenterDisplayMode$Companion {
    private CustomerCenterDisplayMode$Companion() {
        new Object();
        return;
    }

    public CustomerCenterDisplayMode$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterDisplayMode$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        CustomerCenterDisplayMode.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        CustomerCenterDisplayMode$Companion.get$cachedSerializer();
        return CustomerCenterDisplayMode$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.events.CustomerCenterDisplayMode$Companion$1
// ============================================================
package com.revenuecat.purchases.customercenter.events;

final class CustomerCenterDisplayMode$Companion$1 extends Lambda {
    public static final CustomerCenterDisplayMode$Companion$1 INSTANCE;

    static <clinit>() {
        new CustomerCenterDisplayMode$Companion$1();
        INSTANCE = new CustomerCenterDisplayMode$Companion$1(..);
        return;
    }

    public CustomerCenterDisplayMode$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CustomerCenterDisplayMode$Companion$1.invoke();
        return CustomerCenterDisplayMode$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        CustomerCenterDisplayMode.values();
        db7.s("com.revenuecat.purchases.customercenter.events.CustomerCenterDisplayMode", CustomerCenterDisplayMode.values(..), v0, v1);
        return db7.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.events.CustomerCenterEventType$Companion
// ============================================================
package com.revenuecat.purchases.customercenter.events;

public final class CustomerCenterEventType$Companion {
    private CustomerCenterEventType$Companion() {
        new Object();
        return;
    }

    public CustomerCenterEventType$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterEventType$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        CustomerCenterEventType.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        CustomerCenterEventType$Companion.get$cachedSerializer();
        return CustomerCenterEventType$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.events.CustomerCenterEventType$Companion$1
// ============================================================
package com.revenuecat.purchases.customercenter.events;

final class CustomerCenterEventType$Companion$1 extends Lambda {
    public static final CustomerCenterEventType$Companion$1 INSTANCE;

    static <clinit>() {
        new CustomerCenterEventType$Companion$1();
        INSTANCE = new CustomerCenterEventType$Companion$1(..);
        return;
    }

    public CustomerCenterEventType$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CustomerCenterEventType$Companion$1.invoke();
        return CustomerCenterEventType$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        CustomerCenterEventType.values();
        db7.s("com.revenuecat.purchases.customercenter.events.CustomerCenterEventType", CustomerCenterEventType.values(..), v0, v1);
        return db7.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.events.CustomerCenterImpressionEvent$CreationData
// ============================================================
package com.revenuecat.purchases.customercenter.events;

public final class CustomerCenterImpressionEvent$CreationData {
    private final Date date;
    private final UUID id;

    public CustomerCenterImpressionEvent$CreationData() {
        new CustomerCenterImpressionEvent$CreationData(0, 0, 3, 0);
        return;
    }

    public CustomerCenterImpressionEvent$CreationData(UUID p0, Date p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        id = p0;
        date = p1;
        return;
    }

    public CustomerCenterImpressionEvent$CreationData(UUID p0, Date p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p3)) goto L_b;
        UUID.randomUUID();
        UUID.randomUUID(..).getClass();
      L_b:
        if (if-eqz(p2)) goto L_14;
        new Date();
      L_14:
        new CustomerCenterImpressionEvent$CreationData(UUID.randomUUID(..), new Date(..));
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(id, id);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(date, date);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final Date getDate() {
        return date;
    }

    public final UUID getId() {
        return id;
    }

    public int hashCode() {
        id.hashCode();
        date.hashCode();
        return Date.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CreationData(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", date=");
        new StringBuilder(..).append(date);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.events.CustomerCenterImpressionEvent$Data
// ============================================================
package com.revenuecat.purchases.customercenter.events;

public final class CustomerCenterImpressionEvent$Data {
    private final boolean darkMode;
    private final CustomerCenterDisplayMode displayMode;
    private final String locale;
    private final int revisionID;
    private final Date timestamp;
    private final CustomerCenterEventType type;
    private final int version;

    public CustomerCenterImpressionEvent$Data(Date p0, boolean p1, String p2, int p3, int p4, CustomerCenterDisplayMode p5) {
        p0.getClass();
        p2.getClass();
        p5.getClass();
        new Object();
        timestamp = p0;
        darkMode = p1;
        locale = p2;
        version = p3;
        revisionID = p4;
        displayMode = p5;
        type = CustomerCenterEventType.IMPRESSION;
        return;
    }

    public CustomerCenterImpressionEvent$Data(Date p0, boolean p1, String p2, int p3, int p4, CustomerCenterDisplayMode p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        if (if-eqz(p6)) goto L_11;
      L_11:
        new CustomerCenterImpressionEvent$Data(p0, p1, p2, 1, 1, CustomerCenterDisplayMode.FULL_SCREEN);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(timestamp, timestamp);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(darkMode, darkMode)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(locale, locale);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        if (if-eq(version, version)) goto L_30;
        return 0;
      L_30:
        if (if-eq(revisionID, revisionID)) goto L_37;
        return 0;
      L_37:
        if (if-eq(displayMode, displayMode)) goto L_3e;
        return 0;
      L_3e:
        return 1;
    }

    public final boolean getDarkMode() {
        return darkMode;
    }

    public final CustomerCenterDisplayMode getDisplayMode() {
        return displayMode;
    }

    public final String getLocale() {
        return locale;
    }

    public final int getRevisionID() {
        return revisionID;
    }

    public final Date getTimestamp() {
        return timestamp;
    }

    public final CustomerCenterEventType getType() {
        return type;
    }

    public final int getVersion() {
        return version;
    }

    public int hashCode() {
        timestamp.hashCode();
        xp5.e(Date.hashCode(..), 31, darkMode);
        xp5.f(xp5.e(..), locale, 31);
        displayMode.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Data(timestamp=");
        new StringBuilder(..).append(timestamp);
        new StringBuilder(..).append(", darkMode=");
        new StringBuilder(..).append(darkMode);
        new StringBuilder(..).append(", locale=");
        new StringBuilder(..).append(locale);
        new StringBuilder(..).append(", version=");
        new StringBuilder(..).append(version);
        new StringBuilder(..).append(", revisionID=");
        new StringBuilder(..).append(revisionID);
        new StringBuilder(..).append(", displayMode=");
        new StringBuilder(..).append(displayMode);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.events.CustomerCenterSurveyOptionChosenEvent$Companion
// ============================================================
package com.revenuecat.purchases.customercenter.events;

public final class CustomerCenterSurveyOptionChosenEvent$Companion {
    private CustomerCenterSurveyOptionChosenEvent$Companion() {
        new Object();
        return;
    }

    public CustomerCenterSurveyOptionChosenEvent$Companion(DefaultConstructorMarker p0) {
        new CustomerCenterSurveyOptionChosenEvent$Companion();
        return;
    }

    public static void getJson$purchases_defaultsRelease$annotations() {
        return;
    }

    public final wu2 getJson$purchases_defaultsRelease() {
        CustomerCenterSurveyOptionChosenEvent.access$getJson$cp();
        return CustomerCenterSurveyOptionChosenEvent.access$getJson$cp(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.events.CustomerCenterSurveyOptionChosenEvent$CreationData
// ============================================================
package com.revenuecat.purchases.customercenter.events;

public final class CustomerCenterSurveyOptionChosenEvent$CreationData {
    private final Date date;
    private final UUID id;

    public CustomerCenterSurveyOptionChosenEvent$CreationData() {
        new CustomerCenterSurveyOptionChosenEvent$CreationData(0, 0, 3, 0);
        return;
    }

    public CustomerCenterSurveyOptionChosenEvent$CreationData(UUID p0, Date p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        id = p0;
        date = p1;
        return;
    }

    public CustomerCenterSurveyOptionChosenEvent$CreationData(UUID p0, Date p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p3)) goto L_b;
        UUID.randomUUID();
        UUID.randomUUID(..).getClass();
      L_b:
        if (if-eqz(p2)) goto L_14;
        new Date();
      L_14:
        new CustomerCenterSurveyOptionChosenEvent$CreationData(UUID.randomUUID(..), new Date(..));
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(id, id);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(date, date);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final Date getDate() {
        return date;
    }

    public final UUID getId() {
        return id;
    }

    public int hashCode() {
        id.hashCode();
        date.hashCode();
        return Date.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CreationData(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", date=");
        new StringBuilder(..).append(date);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.customercenter.events.CustomerCenterSurveyOptionChosenEvent$Data
// ============================================================
package com.revenuecat.purchases.customercenter.events;

public final class CustomerCenterSurveyOptionChosenEvent$Data {
    private final String additionalContext;
    private final boolean darkMode;
    private final CustomerCenterDisplayMode displayMode;
    private final String locale;
    private final CustomerCenterConfigData$HelpPath$PathType path;
    private final int revisionID;
    private final String surveyOptionID;
    private final Date timestamp;
    private final CustomerCenterEventType type;
    private final String url;
    private final int version;

    public CustomerCenterSurveyOptionChosenEvent$Data(Date p0, boolean p1, String p2, int p3, int p4, CustomerCenterDisplayMode p5, CustomerCenterConfigData$HelpPath$PathType p6, String p7, String p8, String p9) {
        p0.getClass();
        p2.getClass();
        p5.getClass();
        p6.getClass();
        p8.getClass();
        new Object();
        timestamp = p0;
        darkMode = p1;
        locale = p2;
        version = p3;
        revisionID = p4;
        displayMode = p5;
        path = p6;
        url = p7;
        surveyOptionID = p8;
        additionalContext = p9;
        type = CustomerCenterEventType.SURVEY_OPTION_CHOSEN;
        return;
    }

    public CustomerCenterSurveyOptionChosenEvent$Data(Date p0, boolean p1, String p2, int p3, int p4, CustomerCenterDisplayMode p5, CustomerCenterConfigData$HelpPath$PathType p6, String p7, String p8, String p9, int p10, DefaultConstructorMarker p11) {
        if (if-eqz(p11)) goto L_6;
      L_6:
        if (if-eqz(p11)) goto L_b;
      L_b:
        if (if-eqz(p11)) goto L_11;
      L_11:
        if (if-eqz(p10)) goto L_16;
      L_16:
        new CustomerCenterSurveyOptionChosenEvent$Data(p0, p1, p2, 1, 1, CustomerCenterDisplayMode.FULL_SCREEN, p6, p7, p8, 0);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(timestamp, timestamp);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(darkMode, darkMode)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(locale, locale);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        if (if-eq(version, version)) goto L_30;
        return 0;
      L_30:
        if (if-eq(revisionID, revisionID)) goto L_37;
        return 0;
      L_37:
        if (if-eq(displayMode, displayMode)) goto L_3e;
        return 0;
      L_3e:
        if (if-eq(path, path)) goto L_45;
        return 0;
      L_45:
        Intrinsics.c(url, url);
        if (if-nez(Intrinsics.c(..))) goto L_50;
        return 0;
      L_50:
        Intrinsics.c(surveyOptionID, surveyOptionID);
        if (if-nez(Intrinsics.c(..))) goto L_5b;
        return 0;
      L_5b:
        Intrinsics.c(additionalContext, additionalContext);
        if (if-nez(Intrinsics.c(..))) goto L_66;
        return 0;
      L_66:
        return 1;
    }

    public final String getAdditionalContext() {
        return additionalContext;
    }

    public final boolean getDarkMode() {
        return darkMode;
    }

    public final CustomerCenterDisplayMode getDisplayMode() {
        return displayMode;
    }

    public final String getLocale() {
        return locale;
    }

    public final CustomerCenterConfigData$HelpPath$PathType getPath() {
        return path;
    }

    public final int getRevisionID() {
        return revisionID;
    }

    public final String getSurveyOptionID() {
        return surveyOptionID;
    }

    public final Date getTimestamp() {
        return timestamp;
    }

    public final CustomerCenterEventType getType() {
        return type;
    }

    public final String getUrl() {
        return url;
    }

    public final int getVersion() {
        return version;
    }

    public int hashCode() {
        timestamp.hashCode();
        xp5.e(Date.hashCode(..), 31, darkMode);
        xp5.f(xp5.e(..), locale, 31);
        displayMode.hashCode();
        path.hashCode();
        if (if-nez(url)) goto L_34;
      L_34:
        0.hashCode();
      L_38:
        xp5.f(Object.hashCode(..), surveyOptionID, 31);
        if (if-nez(additionalContext)) goto L_45;
      L_45:
        additionalContext.hashCode();
      L_49:
        return xp5.f(..);
    }

    public String toString() {
        new StringBuilder("Data(timestamp=");
        new StringBuilder(..).append(timestamp);
        new StringBuilder(..).append(", darkMode=");
        new StringBuilder(..).append(darkMode);
        new StringBuilder(..).append(", locale=");
        new StringBuilder(..).append(locale);
        new StringBuilder(..).append(", version=");
        new StringBuilder(..).append(version);
        new StringBuilder(..).append(", revisionID=");
        new StringBuilder(..).append(revisionID);
        new StringBuilder(..).append(", displayMode=");
        new StringBuilder(..).append(displayMode);
        new StringBuilder(..).append(", path=");
        new StringBuilder(..).append(path);
        new StringBuilder(..).append(", url=");
        new StringBuilder(..).append(url);
        new StringBuilder(..).append(", surveyOptionID=");
        new StringBuilder(..).append(surveyOptionID);
        new StringBuilder(..).append(", additionalContext=");
        sx2.r(new StringBuilder(..), additionalContext, 41);
        return sx2.r(..);
    }

}

