// Package bundle: io.sentry.android.sqlite (18 classes)

// ============================================================
// CLASS: io.sentry.android.sqlite.AppClass_295 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.android.sqlite.AppClass_295
package io.sentry.android.sqlite;

public final class AppClass_295 /* orig: a */ {
    public y0 a;
    public String b;
    public s c;

    public final Object a(String p0, Function0 p1) {
        p0.getClass();
        a.m();
        y0.m(..).getDateProvider();
        h4.b();
        p1.invoke();
        if (if-eqz(v14)) goto L_46;
        new Object();
        d = Function0.invoke(..);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        return new Object(..);
      L_42:
      L_46:
        a.c();
        if (if-eqz(y0.c(..))) goto L_54;
        y0.c(..).q("db.sql.query", p0, h4.b(..), Instrumenter.SENTRY);
      L_54:
      L_55:
        if (if-eqz(0)) goto L_5e;
        0.v();
      L_5e:
      L_5f:
        if (if-nez(0)) goto L_62;
      L_62:
        M = "auto.db.sqlite";
      L_64:
        if (if-nez(0)) goto L_67;
      L_67:
        0.a(SpanStatus.OK);
      L_6c:
        if (if-eqz(0)) goto L_99;
        a.m();
        y0.m(..).getThreadChecker();
        a.a();
        Boolean.valueOf(a.a(..));
        0.r(Boolean.valueOf(..), "blocked_main_thread");
        if (if-eqz(a.a(..))) goto L_8a;
        c.b();
        0.r(s.b(..), "call_stack");
      L_8a:
        if (if-eqz(b)) goto L_93;
        0.r("sqlite", "db.system");
        0.r(b, "db.name");
      L_93:
        0.r("in-memory", "db.system");
      L_96:
        0.e();
      L_99:
        return Function0.invoke(..);
      L_9a:
        a.c();
        if (if-eqz(y0.c(..))) goto L_ac;
        y0.c(..).q("db.sql.query", Boolean.valueOf(..), h4.b(..), Instrumenter.SENTRY);
      L_ac:
      L_af:
        if (if-eqz(0)) goto L_b6;
        0.v();
      L_b6:
      L_b7:
        if (if-nez(0)) goto L_ba;
      L_ba:
        M = "auto.db.sqlite";
      L_bc:
        if (if-nez(0)) goto L_bf;
      L_bf:
        0.a(SpanStatus.INTERNAL_ERROR);
      L_c4:
        if (if-nez(0)) goto L_c7;
      L_c7:
        0.n(s.b(..));
      L_ca:
        throw s.b(..);
      L_ce:
        if (if-eqz(0)) goto L_fb;
        a.m();
        y0.m(..).getThreadChecker();
        a.a();
        Boolean.valueOf(a.a(..));
        0.r(Boolean.valueOf(..), "blocked_main_thread");
        if (if-eqz(a.a(..))) goto L_ec;
        Instrumenter.SENTRY.b();
        0.r(s.b(..), "call_stack");
      L_ec:
        if (if-eqz(b)) goto L_f5;
        0.r("sqlite", "db.system");
        0.r(b, "db.name");
      L_f5:
        0.r("in-memory", "db.system");
      L_f8:
        0.e();
      L_fb:
        throw s.b(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.sqlite.AppClass_296 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.android.sqlite.AppClass_296
package io.sentry.android.sqlite;

public final class AppClass_296 /* orig: b */ {
    public CrossProcessCursor d;
    public a e;
    public String i;
    public boolean v;

    public final void close() {
        d.close();
        return;
    }

    public final void copyStringToBuffer(int p0, CharArrayBuffer p1) {
        d.copyStringToBuffer(p0, p1);
        return;
    }

    public final void deactivate() {
        d.deactivate();
        return;
    }

    public final void fillWindow(int p0, CursorWindow p1) {
        if (if-eqz(v)) goto L_a;
        d.fillWindow(p0, p1);
        return;
      L_a:
        v = 1;
        new SentryCrossProcessCursor$fillWindow$1(d, p0, p1);
        e.a(i, new SentryCrossProcessCursor$fillWindow$1(..));
        return;
    }

    public final byte[] getBlob(int p0) {
        d.getBlob(p0);
        return Cursor.getBlob(..);
    }

    public final int getColumnCount() {
        d.getColumnCount();
        return Cursor.getColumnCount(..);
    }

    public final int getColumnIndex(String p0) {
        d.getColumnIndex(p0);
        return Cursor.getColumnIndex(..);
    }

    public final int getColumnIndexOrThrow(String p0) {
        d.getColumnIndexOrThrow(p0);
        return Cursor.getColumnIndexOrThrow(..);
    }

    public final String getColumnName(int p0) {
        d.getColumnName(p0);
        return Cursor.getColumnName(..);
    }

    public final String[] getColumnNames() {
        d.getColumnNames();
        return Cursor.getColumnNames(..);
    }

    public final int getCount() {
        if (if-eqz(v)) goto L_b;
        d.getCount();
        return Cursor.getCount(..);
      L_b:
        v = 1;
        new SentryCrossProcessCursor$getCount$1(Cursor.getCount(..));
        e.a(i, new SentryCrossProcessCursor$getCount$1(..));
        a.a(..).intValue();
        return Number.intValue(..);
    }

    public final double getDouble(int p0) {
        d.getDouble(p0);
        return Cursor.getDouble(..);
    }

    public final Bundle getExtras() {
        d.getExtras();
        return Cursor.getExtras(..);
    }

    public final float getFloat(int p0) {
        d.getFloat(p0);
        return Cursor.getFloat(..);
    }

    public final int getInt(int p0) {
        d.getInt(p0);
        return Cursor.getInt(..);
    }

    public final long getLong(int p0) {
        d.getLong(p0);
        return Cursor.getLong(..);
    }

    public final Uri getNotificationUri() {
        d.getNotificationUri();
        return Cursor.getNotificationUri(..);
    }

    public final int getPosition() {
        d.getPosition();
        return Cursor.getPosition(..);
    }

    public final short getShort(int p0) {
        d.getShort(p0);
        return Cursor.getShort(..);
    }

    public final String getString(int p0) {
        d.getString(p0);
        return Cursor.getString(..);
    }

    public final int getType(int p0) {
        d.getType(p0);
        return Cursor.getType(..);
    }

    public final boolean getWantsAllOnMoveCalls() {
        d.getWantsAllOnMoveCalls();
        return Cursor.getWantsAllOnMoveCalls(..);
    }

    public final CursorWindow getWindow() {
        d.getWindow();
        return CrossProcessCursor.getWindow(..);
    }

    public final boolean isAfterLast() {
        d.isAfterLast();
        return Cursor.isAfterLast(..);
    }

    public final boolean isBeforeFirst() {
        d.isBeforeFirst();
        return Cursor.isBeforeFirst(..);
    }

    public final boolean isClosed() {
        d.isClosed();
        return Cursor.isClosed(..);
    }

    public final boolean isFirst() {
        d.isFirst();
        return Cursor.isFirst(..);
    }

    public final boolean isLast() {
        d.isLast();
        return Cursor.isLast(..);
    }

    public final boolean isNull(int p0) {
        d.isNull(p0);
        return Cursor.isNull(..);
    }

    public final boolean move(int p0) {
        d.move(p0);
        return Cursor.move(..);
    }

    public final boolean moveToFirst() {
        d.moveToFirst();
        return Cursor.moveToFirst(..);
    }

    public final boolean moveToLast() {
        d.moveToLast();
        return Cursor.moveToLast(..);
    }

    public final boolean moveToNext() {
        d.moveToNext();
        return Cursor.moveToNext(..);
    }

    public final boolean moveToPosition(int p0) {
        d.moveToPosition(p0);
        return Cursor.moveToPosition(..);
    }

    public final boolean moveToPrevious() {
        d.moveToPrevious();
        return Cursor.moveToPrevious(..);
    }

    public final boolean onMove(int p0, int p1) {
        if (if-eqz(v)) goto L_b;
        d.onMove(p0, p1);
        return CrossProcessCursor.onMove(..);
      L_b:
        v = 1;
        new SentryCrossProcessCursor$onMove$1(CrossProcessCursor.onMove(..), p0, p1);
        e.a(i, new SentryCrossProcessCursor$onMove$1(..));
        a.a(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    public final void registerContentObserver(ContentObserver p0) {
        d.registerContentObserver(p0);
        return;
    }

    public final void registerDataSetObserver(DataSetObserver p0) {
        d.registerDataSetObserver(p0);
        return;
    }

    public final boolean requery() {
        d.requery();
        return Cursor.requery(..);
    }

    public final Bundle respond(Bundle p0) {
        d.respond(p0);
        return Cursor.respond(..);
    }

    public final void setExtras(Bundle p0) {
        d.setExtras(p0);
        return;
    }

    public final void setNotificationUri(ContentResolver p0, Uri p1) {
        d.setNotificationUri(p0, p1);
        return;
    }

    public final void unregisterContentObserver(ContentObserver p0) {
        d.unregisterContentObserver(p0);
        return;
    }

    public final void unregisterDataSetObserver(DataSetObserver p0) {
        d.unregisterDataSetObserver(p0);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.sqlite.AppClass_297 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.android.sqlite.AppClass_297
package io.sentry.android.sqlite;

public final class AppClass_297 /* orig: c */ {
    public final jz5 d;
    public final a e;

    public c(jz5 p0, a p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        d = p0;
        e = p1;
        return;
    }

    public final int B0(ContentValues p0, Object[] p1) {
        d.B0(p0, p1);
        return jz5.B0(..);
    }

    public final void C() {
        d.C();
        return;
    }

    public final void H() {
        d.H();
        return;
    }

    public final rz5 X(String p0) {
        p0.getClass();
        d.X(p0);
        jz5.X(..).getClass();
        e.getClass();
        new Object();
        d = jz5.X(..);
        e = e;
        i = p0;
        VarHandle.storeStoreFence();
        return new Object(..);
    }

    public final void Z() {
        d.Z();
        return;
    }

    public final void close() {
        d.close();
        return;
    }

    public final void g0(Object[] p0) {
        new SentrySupportSQLiteDatabase$execSQL$2(this, p0);
        e.a("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new SentrySupportSQLiteDatabase$execSQL$2(..));
        return;
    }

    public final int getVersion() {
        d.getVersion();
        return jz5.getVersion(..);
    }

    public final Cursor h0(oz5 p0, CancellationSignal p1) {
        p0.getClass();
        p0.e();
        new SentrySupportSQLiteDatabase$query$4(this, p0, p1);
        e.a(oz5.e(..), new SentrySupportSQLiteDatabase$query$4(..));
        return a.a(..);
    }

    public final boolean isOpen() {
        d.isOpen();
        return jz5.isOpen(..);
    }

    public final Cursor k0(String p0) {
        new SentrySupportSQLiteDatabase$query$1(this, p0);
        e.a(p0, new SentrySupportSQLiteDatabase$query$1(..));
        return a.a(..);
    }

    public final void o() {
        d.o();
        return;
    }

    public final Cursor q(oz5 p0) {
        p0.getClass();
        p0.e();
        new SentrySupportSQLiteDatabase$query$3(this, p0);
        e.a(oz5.e(..), new SentrySupportSQLiteDatabase$query$3(..));
        return a.a(..);
    }

    public final void r(String p0) {
        p0.getClass();
        new SentrySupportSQLiteDatabase$execSQL$1(this, p0);
        e.a(p0, new SentrySupportSQLiteDatabase$execSQL$1(..));
        return;
    }

    public final boolean r0() {
        d.r0();
        return jz5.r0(..);
    }

    public final boolean v0() {
        d.v0();
        return jz5.v0(..);
    }

    public final void z() {
        d.z();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.sqlite.AppClass_298 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.android.sqlite.AppClass_298
package io.sentry.android.sqlite;

public final class AppClass_298 /* orig: d */ {
    public b52 d;
    public a e;
    public y63 i;

    public static final d e(b52 p0) {
        new Object();
        d = p0;
        new Object();
        a = s3.a;
        b = e;
        s3.a.m();
        new s(s3.m(..));
        c = new s(..);
        x4.d();
        x4.d(..).a("SQLite");
        VarHandle.storeStoreFence();
        e = new Object(..);
        new SentrySupportSQLiteOpenHelper$sentryWritableDatabase$2(new Object(..));
        a.b(new SentrySupportSQLiteOpenHelper$sentryWritableDatabase$2(..));
        i = a.b(..);
        new SentrySupportSQLiteOpenHelper$sentryReadableDatabase$2(new Object(..));
        a.b(new SentrySupportSQLiteOpenHelper$sentryReadableDatabase$2(..));
        VarHandle.storeStoreFence();
        return new Object(..);
    }

    public final void close() {
        d.close();
        return;
    }

    public final String getDatabaseName() {
        return e;
    }

    public final jz5 j0() {
        i.getValue();
        return y63.getValue(..);
    }

    public final void setWriteAheadLoggingEnabled(boolean p0) {
        d.setWriteAheadLoggingEnabled(p0);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.sqlite.AppClass_299 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.android.sqlite.AppClass_299
package io.sentry.android.sqlite;

public final class AppClass_299 /* orig: e */ {
    public rz5 d;
    public a e;
    public String i;

    public final void G(byte[] p0, int p1) {
        p0.getClass();
        d.G(p0, p1);
        return;
    }

    public final long T() {
        new SentrySupportSQLiteStatement$executeInsert$1(this);
        e.a(i, new SentrySupportSQLiteStatement$executeInsert$1(..));
        a.a(..).longValue();
        return Number.longValue(..);
    }

    public final void V(int p0, String p1) {
        p1.getClass();
        d.V(p0, p1);
        return;
    }

    public final void close() {
        d.close();
        return;
    }

    public final void j() {
        new SentrySupportSQLiteStatement$execute$1(this);
        e.a(i, new SentrySupportSQLiteStatement$execute$1(..));
        return;
    }

    public final void k(int p0, long p1) {
        d.k(p0, p1, v3);
        return;
    }

    public final void l(double p0, int p1) {
        d.l(p0, v2, p1);
        return;
    }

    public final void m(int p0) {
        d.m(p0);
        return;
    }

    public final int t() {
        new SentrySupportSQLiteStatement$executeUpdateDelete$1(this);
        e.a(i, new SentrySupportSQLiteStatement$executeUpdateDelete$1(..));
        a.a(..).intValue();
        return Number.intValue(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.sqlite.SentryCrossProcessCursor$fillWindow$1
// ============================================================
package io.sentry.android.sqlite;

final class SentryCrossProcessCursor$fillWindow$1 extends Lambda {
    public final b d;
    public final int e;
    public final CursorWindow i;

    public SentryCrossProcessCursor$fillWindow$1(b p0, int p1, CursorWindow p2) {
        d = p0;
        e = p1;
        i = p2;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        d.fillWindow(e, i);
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.android.sqlite.SentryCrossProcessCursor$getCount$1
// ============================================================
package io.sentry.android.sqlite;

final class SentryCrossProcessCursor$getCount$1 extends Lambda {
    public final b d;

    public SentryCrossProcessCursor$getCount$1(b p0) {
        d = p0;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        d.getCount();
        Integer.valueOf(Cursor.getCount(..));
        return Integer.valueOf(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.sqlite.SentryCrossProcessCursor$onMove$1
// ============================================================
package io.sentry.android.sqlite;

final class SentryCrossProcessCursor$onMove$1 extends Lambda {
    public final b d;
    public final int e;
    public final int i;

    public SentryCrossProcessCursor$onMove$1(b p0, int p1, int p2) {
        d = p0;
        e = p1;
        i = p2;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        d.onMove(e, i);
        Boolean.valueOf(CrossProcessCursor.onMove(..));
        return Boolean.valueOf(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.sqlite.SentrySupportSQLiteDatabase$execSQL$1
// ============================================================
package io.sentry.android.sqlite;

final class SentrySupportSQLiteDatabase$execSQL$1 extends Lambda {
    public final c d;
    public final String e;

    public SentrySupportSQLiteDatabase$execSQL$1(c p0, String p1) {
        d = p0;
        e = p1;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        d.r(e);
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.android.sqlite.SentrySupportSQLiteDatabase$execSQL$2
// ============================================================
package io.sentry.android.sqlite;

final class SentrySupportSQLiteDatabase$execSQL$2 extends Lambda {
    public final c d;
    public final Object[] e;

    public SentrySupportSQLiteDatabase$execSQL$2(c p0, Object[] p1) {
        d = p0;
        e = p1;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        d.g0(e);
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.android.sqlite.SentrySupportSQLiteDatabase$query$1
// ============================================================
package io.sentry.android.sqlite;

final class SentrySupportSQLiteDatabase$query$1 extends Lambda {
    public final c d;
    public final String e;

    public SentrySupportSQLiteDatabase$query$1(c p0, String p1) {
        d = p0;
        e = p1;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        d.k0(e);
        return jz5.k0(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.sqlite.SentrySupportSQLiteDatabase$query$3
// ============================================================
package io.sentry.android.sqlite;

final class SentrySupportSQLiteDatabase$query$3 extends Lambda {
    public final c d;
    public final oz5 e;

    public SentrySupportSQLiteDatabase$query$3(c p0, oz5 p1) {
        d = p0;
        e = p1;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        d.q(e);
        return jz5.q(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.sqlite.SentrySupportSQLiteDatabase$query$4
// ============================================================
package io.sentry.android.sqlite;

final class SentrySupportSQLiteDatabase$query$4 extends Lambda {
    public final c d;
    public final oz5 e;
    public final CancellationSignal i;

    public SentrySupportSQLiteDatabase$query$4(c p0, oz5 p1, CancellationSignal p2) {
        d = p0;
        e = p1;
        i = p2;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        d.h0(e, i);
        return jz5.h0(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper$sentryReadableDatabase$2
// ============================================================
package io.sentry.android.sqlite;

final class SentrySupportSQLiteOpenHelper$sentryReadableDatabase$2 extends Lambda {
    public final d d;

    public SentrySupportSQLiteOpenHelper$sentryReadableDatabase$2(d p0) {
        d = p0;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        A.getValue();
        y63.getValue(..).e(0);
        new c(a.e(..), e);
        return new c(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper$sentryWritableDatabase$2
// ============================================================
package io.sentry.android.sqlite;

final class SentrySupportSQLiteOpenHelper$sentryWritableDatabase$2 extends Lambda {
    public final d d;

    public SentrySupportSQLiteOpenHelper$sentryWritableDatabase$2(d p0) {
        d = p0;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        d.j0();
        new c(b52.j0(..), e);
        return new c(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.sqlite.SentrySupportSQLiteStatement$execute$1
// ============================================================
package io.sentry.android.sqlite;

final class SentrySupportSQLiteStatement$execute$1 extends Lambda {
    public final e d;

    public SentrySupportSQLiteStatement$execute$1(e p0) {
        d = p0;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        d.j();
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.android.sqlite.SentrySupportSQLiteStatement$executeInsert$1
// ============================================================
package io.sentry.android.sqlite;

final class SentrySupportSQLiteStatement$executeInsert$1 extends Lambda {
    public final e d;

    public SentrySupportSQLiteStatement$executeInsert$1(e p0) {
        d = p0;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        d.T();
        Long.valueOf(rz5.T(..), v1);
        return Long.valueOf(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.sqlite.SentrySupportSQLiteStatement$executeUpdateDelete$1
// ============================================================
package io.sentry.android.sqlite;

final class SentrySupportSQLiteStatement$executeUpdateDelete$1 extends Lambda {
    public final e d;

    public SentrySupportSQLiteStatement$executeUpdateDelete$1(e p0) {
        d = p0;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        d.t();
        Integer.valueOf(rz5.t(..));
        return Integer.valueOf(..);
    }

}

