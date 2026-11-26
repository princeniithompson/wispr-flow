// Package bundle: com.russhwolf.settings.coroutines (4 classes)

// ============================================================
// CLASS: com.russhwolf.settings.coroutines.AppClass_014 (orig: a)
// ============================================================
// Original DEX symbol: com.russhwolf.settings.coroutines.AppClass_014
package com.russhwolf.settings.coroutines;

public final class AppClass_014 /* orig: a */ {
    public kc2 a;
    public CoroutineDispatcher b;

    public final Object a(String p0, nv0 p1) {
        new SuspendSettingsWrapper$getStringOrNull$2(this, p0, 0);
        BuildersKt.g(b, new SuspendSettingsWrapper$getStringOrNull$2(..), p1);
        return BuildersKt.g(..);
    }

    public final Object b(String p0, String p1, ContinuationImpl p2) {
        new SuspendSettingsWrapper$putString$2(this, p0, p1, 0);
        BuildersKt.g(b, new SuspendSettingsWrapper$putString$2(..), p2);
        if (if-ne(BuildersKt.g(..), CoroutineSingletons.d)) goto L_11;
        return BuildersKt.g(..);
      L_11:
        return Unit.a;
    }

    public final Object c(String p0, nv0 p1) {
        new SuspendSettingsWrapper$remove$2(this, p0, 0);
        BuildersKt.g(b, new SuspendSettingsWrapper$remove$2(..), p1);
        if (if-ne(BuildersKt.g(..), CoroutineSingletons.d)) goto L_11;
        return BuildersKt.g(..);
      L_11:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.russhwolf.settings.coroutines.SuspendSettingsWrapper$getStringOrNull$2
// ============================================================
package com.russhwolf.settings.coroutines;

final class SuspendSettingsWrapper$getStringOrNull$2 extends SuspendLambda {
    public final a d;
    public final String e;

    public SuspendSettingsWrapper$getStringOrNull$2(a p0, String p1, nv0 p2) {
        d = p0;
        e = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new SuspendSettingsWrapper$getStringOrNull$2(d, e, p1);
        return new SuspendSettingsWrapper$getStringOrNull$2(..);
    }

    public final Object invoke(Object p0, Object p1) {
        SuspendSettingsWrapper$getStringOrNull$2.create(p0, p1);
        SuspendSettingsWrapper$getStringOrNull$2.invokeSuspend(Unit.a);
        return SuspendSettingsWrapper$getStringOrNull$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        b.b(p0);
        a.f(e);
        return kc2.f(..);
    }

}


// ============================================================
// CLASS: com.russhwolf.settings.coroutines.SuspendSettingsWrapper$putString$2
// ============================================================
package com.russhwolf.settings.coroutines;

final class SuspendSettingsWrapper$putString$2 extends SuspendLambda {
    public final a d;
    public final String e;
    public final String i;

    public SuspendSettingsWrapper$putString$2(a p0, String p1, String p2, nv0 p3) {
        d = p0;
        e = p1;
        i = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new SuspendSettingsWrapper$putString$2(d, e, i, p1);
        return new SuspendSettingsWrapper$putString$2(..);
    }

    public final Object invoke(Object p0, Object p1) {
        SuspendSettingsWrapper$putString$2.create(p0, p1);
        SuspendSettingsWrapper$putString$2.invokeSuspend(Unit.a);
        return SuspendSettingsWrapper$putString$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        b.b(p0);
        a.g(e, i);
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.russhwolf.settings.coroutines.SuspendSettingsWrapper$remove$2
// ============================================================
package com.russhwolf.settings.coroutines;

final class SuspendSettingsWrapper$remove$2 extends SuspendLambda {
    public final a d;
    public final String e;

    public SuspendSettingsWrapper$remove$2(a p0, String p1, nv0 p2) {
        d = p0;
        e = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new SuspendSettingsWrapper$remove$2(d, e, p1);
        return new SuspendSettingsWrapper$remove$2(..);
    }

    public final Object invoke(Object p0, Object p1) {
        SuspendSettingsWrapper$remove$2.create(p0, p1);
        SuspendSettingsWrapper$remove$2.invokeSuspend(Unit.a);
        return SuspendSettingsWrapper$remove$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        b.b(p0);
        a.h(e);
        return Unit.a;
    }

}

