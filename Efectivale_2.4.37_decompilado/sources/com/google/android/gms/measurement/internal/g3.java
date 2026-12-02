package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Parcel;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import u1.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class g3 extends x3 {

    /* renamed from: c, reason: collision with root package name */
    private final f3 f8277c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f8278d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g3(v4 v4Var) {
        super(v4Var);
        Context f6 = this.f8546a.f();
        this.f8546a.z();
        this.f8277c = new f3(this, f6, "google_app_measurement_local.db");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x015c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x015c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00db  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean x(int i6, byte[] bArr) {
        SQLiteDatabase sQLiteDatabase;
        boolean z6;
        boolean z7;
        ?? r10;
        Cursor cursor;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        Cursor cursor2;
        boolean z12;
        Cursor cursor3;
        h();
        ?? r22 = 0;
        if (this.f8278d) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(i6));
        contentValues.put("entry", bArr);
        this.f8546a.z();
        int i7 = 0;
        int i8 = 5;
        for (int i9 = 5; i7 < i9; i9 = 5) {
            Cursor cursor4 = null;
            cursor4 = null;
            r8 = null;
            Cursor cursor5 = null;
            r8 = null;
            SQLiteDatabase sQLiteDatabase2 = null;
            try {
                sQLiteDatabase = o();
                if (sQLiteDatabase == null) {
                    this.f8278d = true;
                    return r22;
                }
                try {
                    try {
                        sQLiteDatabase.beginTransaction();
                        r10 = sQLiteDatabase.rawQuery("select count(1) from messages", null);
                        long j6 = 0;
                        if (r10 != 0) {
                            try {
                                try {
                                    if (r10.moveToFirst()) {
                                        j6 = r10.getLong(r22);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    cursor4 = r10;
                                    if (cursor4 != null) {
                                    }
                                    if (sQLiteDatabase != null) {
                                    }
                                    throw th;
                                }
                            } catch (SQLiteDatabaseLockedException unused) {
                                z10 = r22;
                                cursor5 = r10;
                                z6 = z10;
                                SystemClock.sleep(i8);
                                i8 += 20;
                                if (cursor5 != null) {
                                }
                                if (sQLiteDatabase == null) {
                                }
                                i7++;
                                r22 = z6;
                            } catch (SQLiteFullException e6) {
                                e = e6;
                                z9 = r22;
                                cursor3 = r10;
                                z12 = z9;
                                sQLiteDatabase2 = sQLiteDatabase;
                                cursor = cursor3;
                                z6 = z12;
                                this.f8546a.b().r().b("Error writing entry; local database full", e);
                                this.f8278d = true;
                                if (cursor != null) {
                                }
                                if (sQLiteDatabase2 == null) {
                                }
                                sQLiteDatabase2.close();
                                i7++;
                                r22 = z6;
                            } catch (SQLiteException e7) {
                                e = e7;
                                z8 = r22;
                                z7 = true;
                                cursor2 = r10;
                                z11 = z8;
                                sQLiteDatabase2 = sQLiteDatabase;
                                r10 = cursor2;
                                z6 = z11;
                                if (sQLiteDatabase2 != null) {
                                }
                                this.f8546a.b().r().b("Error writing entry to local database", e);
                                this.f8278d = z7;
                                if (r10 != 0) {
                                }
                                if (sQLiteDatabase2 == null) {
                                }
                                sQLiteDatabase2.close();
                                i7++;
                                r22 = z6;
                            }
                        }
                        if (j6 >= 100000) {
                            this.f8546a.b().r().a("Data loss, local db full");
                            long j7 = 100001 - j6;
                            long delete = sQLiteDatabase.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j7)});
                            if (delete != j7) {
                                z10 = r22;
                                try {
                                    try {
                                        z7 = true;
                                    } catch (SQLiteDatabaseLockedException unused2) {
                                        cursor5 = r10;
                                        z6 = z10;
                                        SystemClock.sleep(i8);
                                        i8 += 20;
                                        if (cursor5 != null) {
                                            cursor5.close();
                                        }
                                        if (sQLiteDatabase == null) {
                                            sQLiteDatabase.close();
                                        }
                                        i7++;
                                        r22 = z6;
                                    }
                                } catch (SQLiteFullException e8) {
                                    e = e8;
                                    z9 = z10;
                                    cursor3 = r10;
                                    z12 = z9;
                                    sQLiteDatabase2 = sQLiteDatabase;
                                    cursor = cursor3;
                                    z6 = z12;
                                    this.f8546a.b().r().b("Error writing entry; local database full", e);
                                    this.f8278d = true;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    if (sQLiteDatabase2 == null) {
                                        i7++;
                                        r22 = z6;
                                    }
                                    sQLiteDatabase2.close();
                                    i7++;
                                    r22 = z6;
                                } catch (SQLiteException e9) {
                                    e = e9;
                                    z8 = z10;
                                    z7 = true;
                                    cursor2 = r10;
                                    z11 = z8;
                                    sQLiteDatabase2 = sQLiteDatabase;
                                    r10 = cursor2;
                                    z6 = z11;
                                    if (sQLiteDatabase2 != null) {
                                        try {
                                            if (sQLiteDatabase2.inTransaction()) {
                                                sQLiteDatabase2.endTransaction();
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            sQLiteDatabase = sQLiteDatabase2;
                                            cursor4 = r10;
                                            if (cursor4 != null) {
                                                cursor4.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            throw th;
                                        }
                                    }
                                    this.f8546a.b().r().b("Error writing entry to local database", e);
                                    this.f8278d = z7;
                                    if (r10 != 0) {
                                        r10.close();
                                    }
                                    if (sQLiteDatabase2 == null) {
                                        i7++;
                                        r22 = z6;
                                    }
                                    sQLiteDatabase2.close();
                                    i7++;
                                    r22 = z6;
                                }
                                try {
                                    this.f8546a.b().r().d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j7), Long.valueOf(delete), Long.valueOf(j7 - delete));
                                    z10 = z10;
                                    sQLiteDatabase.insertOrThrow("messages", null, contentValues);
                                    sQLiteDatabase.setTransactionSuccessful();
                                    sQLiteDatabase.endTransaction();
                                    if (r10 != 0) {
                                        r10.close();
                                    }
                                    sQLiteDatabase.close();
                                    return z7;
                                } catch (SQLiteFullException e10) {
                                    e = e10;
                                    cursor3 = r10;
                                    z12 = z10;
                                    sQLiteDatabase2 = sQLiteDatabase;
                                    cursor = cursor3;
                                    z6 = z12;
                                    this.f8546a.b().r().b("Error writing entry; local database full", e);
                                    this.f8278d = true;
                                    if (cursor != null) {
                                    }
                                    if (sQLiteDatabase2 == null) {
                                    }
                                    sQLiteDatabase2.close();
                                    i7++;
                                    r22 = z6;
                                } catch (SQLiteException e11) {
                                    e = e11;
                                    cursor2 = r10;
                                    z11 = z10;
                                    sQLiteDatabase2 = sQLiteDatabase;
                                    r10 = cursor2;
                                    z6 = z11;
                                    if (sQLiteDatabase2 != null) {
                                    }
                                    this.f8546a.b().r().b("Error writing entry to local database", e);
                                    this.f8278d = z7;
                                    if (r10 != 0) {
                                    }
                                    if (sQLiteDatabase2 == null) {
                                    }
                                    sQLiteDatabase2.close();
                                    i7++;
                                    r22 = z6;
                                }
                            }
                        }
                        z10 = r22;
                        z7 = true;
                        sQLiteDatabase.insertOrThrow("messages", null, contentValues);
                        sQLiteDatabase.setTransactionSuccessful();
                        sQLiteDatabase.endTransaction();
                        if (r10 != 0) {
                        }
                        sQLiteDatabase.close();
                        return z7;
                    } catch (Throwable th3) {
                        th = th3;
                        if (cursor4 != null) {
                        }
                        if (sQLiteDatabase != null) {
                        }
                        throw th;
                    }
                } catch (SQLiteDatabaseLockedException unused3) {
                    z6 = r22;
                } catch (SQLiteFullException e12) {
                    e = e12;
                    z12 = r22;
                    cursor3 = null;
                } catch (SQLiteException e13) {
                    e = e13;
                    z11 = r22;
                    z7 = true;
                    cursor2 = null;
                }
            } catch (SQLiteDatabaseLockedException unused4) {
                z6 = r22;
                sQLiteDatabase = null;
            } catch (SQLiteFullException e14) {
                e = e14;
                z6 = r22;
                cursor = null;
            } catch (SQLiteException e15) {
                e = e15;
                z6 = r22;
                z7 = true;
                r10 = 0;
            } catch (Throwable th4) {
                th = th4;
                sQLiteDatabase = null;
            }
        }
        boolean z13 = r22;
        this.f8546a.b().v().a("Failed to write entry to local database");
        return z13;
    }

    @Override // com.google.android.gms.measurement.internal.x3
    protected final boolean n() {
        return false;
    }

    final SQLiteDatabase o() {
        if (this.f8278d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f8277c.getWritableDatabase();
        if (writableDatabase == null) {
            this.f8278d = true;
            return null;
        }
        return writableDatabase;
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0221  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List p(int i6) {
        SQLiteDatabase sQLiteDatabase;
        Cursor cursor;
        Cursor cursor2;
        long j6;
        String str;
        String[] strArr;
        Parcel obtain;
        zzlc zzlcVar;
        zzac zzacVar;
        h();
        Cursor cursor3 = null;
        if (this.f8278d) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (s()) {
            int i7 = 5;
            for (int i8 = 0; i8 < 5; i8++) {
                try {
                    sQLiteDatabase = o();
                    if (sQLiteDatabase == null) {
                        this.f8278d = true;
                        return null;
                    }
                    try {
                        sQLiteDatabase.beginTransaction();
                        try {
                            cursor2 = sQLiteDatabase.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
                            try {
                                long j7 = -1;
                                if (cursor2.moveToFirst()) {
                                    j6 = cursor2.getLong(0);
                                    cursor2.close();
                                } else {
                                    cursor2.close();
                                    j6 = -1;
                                }
                                if (j6 != -1) {
                                    str = "rowid<?";
                                    strArr = new String[]{String.valueOf(j6)};
                                } else {
                                    str = null;
                                    strArr = null;
                                }
                                cursor = sQLiteDatabase.query("messages", new String[]{"rowid", "type", "entry"}, str, strArr, null, null, "rowid asc", Integer.toString(100));
                                while (cursor.moveToNext()) {
                                    try {
                                        j7 = cursor.getLong(0);
                                        int i9 = cursor.getInt(1);
                                        byte[] blob = cursor.getBlob(2);
                                        if (i9 == 0) {
                                            obtain = Parcel.obtain();
                                            try {
                                                try {
                                                    obtain.unmarshall(blob, 0, blob.length);
                                                    obtain.setDataPosition(0);
                                                    zzaw createFromParcel = zzaw.CREATOR.createFromParcel(obtain);
                                                    if (createFromParcel != null) {
                                                        arrayList.add(createFromParcel);
                                                    }
                                                } catch (a.C0170a unused) {
                                                    this.f8546a.b().r().a("Failed to load event from local database");
                                                    obtain.recycle();
                                                }
                                            } finally {
                                            }
                                        } else if (i9 == 1) {
                                            obtain = Parcel.obtain();
                                            try {
                                                try {
                                                    obtain.unmarshall(blob, 0, blob.length);
                                                    obtain.setDataPosition(0);
                                                    zzlcVar = zzlc.CREATOR.createFromParcel(obtain);
                                                } catch (a.C0170a unused2) {
                                                    this.f8546a.b().r().a("Failed to load user property from local database");
                                                    obtain.recycle();
                                                    zzlcVar = null;
                                                }
                                                if (zzlcVar != null) {
                                                    arrayList.add(zzlcVar);
                                                }
                                            } finally {
                                            }
                                        } else if (i9 == 2) {
                                            obtain = Parcel.obtain();
                                            try {
                                                try {
                                                    obtain.unmarshall(blob, 0, blob.length);
                                                    obtain.setDataPosition(0);
                                                    zzacVar = zzac.CREATOR.createFromParcel(obtain);
                                                } catch (a.C0170a unused3) {
                                                    this.f8546a.b().r().a("Failed to load conditional user property from local database");
                                                    obtain.recycle();
                                                    zzacVar = null;
                                                }
                                                if (zzacVar != null) {
                                                    arrayList.add(zzacVar);
                                                }
                                            } finally {
                                            }
                                        } else if (i9 == 3) {
                                            this.f8546a.b().w().a("Skipping app launch break");
                                        } else {
                                            this.f8546a.b().r().a("Unknown record type in local database");
                                        }
                                    } catch (SQLiteDatabaseLockedException unused4) {
                                        SystemClock.sleep(i7);
                                        i7 += 20;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabase == null) {
                                        }
                                        sQLiteDatabase.close();
                                    } catch (SQLiteFullException e6) {
                                        e = e6;
                                        this.f8546a.b().r().b("Error reading entries from local database", e);
                                        this.f8278d = true;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabase == null) {
                                        }
                                        sQLiteDatabase.close();
                                    } catch (SQLiteException e7) {
                                        e = e7;
                                        if (sQLiteDatabase != null) {
                                            try {
                                                if (sQLiteDatabase.inTransaction()) {
                                                    sQLiteDatabase.endTransaction();
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                cursor3 = cursor;
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                }
                                                if (sQLiteDatabase != null) {
                                                    sQLiteDatabase.close();
                                                }
                                                throw th;
                                            }
                                        }
                                        this.f8546a.b().r().b("Error reading entries from local database", e);
                                        this.f8278d = true;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabase == null) {
                                        }
                                        sQLiteDatabase.close();
                                    }
                                }
                                if (sQLiteDatabase.delete("messages", "rowid <= ?", new String[]{Long.toString(j7)}) < arrayList.size()) {
                                    this.f8546a.b().r().a("Fewer entries removed from local database than expected");
                                }
                                sQLiteDatabase.setTransactionSuccessful();
                                sQLiteDatabase.endTransaction();
                                cursor.close();
                                sQLiteDatabase.close();
                                return arrayList;
                            } catch (Throwable th2) {
                                th = th2;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            cursor2 = null;
                        }
                    } catch (SQLiteDatabaseLockedException unused5) {
                        cursor = null;
                    } catch (SQLiteFullException e8) {
                        e = e8;
                        cursor = null;
                    } catch (SQLiteException e9) {
                        e = e9;
                        cursor = null;
                    } catch (Throwable th4) {
                        th = th4;
                        if (cursor3 != null) {
                        }
                        if (sQLiteDatabase != null) {
                        }
                        throw th;
                    }
                } catch (SQLiteDatabaseLockedException unused6) {
                    sQLiteDatabase = null;
                    cursor = null;
                } catch (SQLiteFullException e10) {
                    e = e10;
                    sQLiteDatabase = null;
                    cursor = null;
                } catch (SQLiteException e11) {
                    e = e11;
                    sQLiteDatabase = null;
                    cursor = null;
                } catch (Throwable th5) {
                    th = th5;
                    sQLiteDatabase = null;
                }
            }
            this.f8546a.b().w().a("Failed to read events from database in reasonable time");
            return null;
        }
        return arrayList;
    }

    public final void q() {
        int delete;
        h();
        try {
            SQLiteDatabase o6 = o();
            if (o6 != null && (delete = o6.delete("messages", null, null)) > 0) {
                this.f8546a.b().v().b("Reset local analytics data. records", Integer.valueOf(delete));
            }
        } catch (SQLiteException e6) {
            this.f8546a.b().r().b("Error resetting local analytics data. error", e6);
        }
    }

    public final boolean r() {
        return x(3, new byte[0]);
    }

    final boolean s() {
        Context f6 = this.f8546a.f();
        this.f8546a.z();
        return f6.getDatabasePath("google_app_measurement_local.db").exists();
    }

    public final boolean t() {
        h();
        if (!this.f8278d && s()) {
            int i6 = 5;
            for (int i7 = 0; i7 < 5; i7++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        SQLiteDatabase o6 = o();
                        if (o6 == null) {
                            this.f8278d = true;
                            return false;
                        }
                        o6.beginTransaction();
                        o6.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                        o6.setTransactionSuccessful();
                        o6.endTransaction();
                        o6.close();
                        return true;
                    } catch (SQLiteDatabaseLockedException unused) {
                        SystemClock.sleep(i6);
                        i6 += 20;
                        if (0 == 0) {
                        }
                        sQLiteDatabase.close();
                    }
                } catch (SQLiteFullException e6) {
                    this.f8546a.b().r().b("Error deleting app launch break from local database", e6);
                    this.f8278d = true;
                    if (0 == 0) {
                    }
                    sQLiteDatabase.close();
                } catch (SQLiteException e7) {
                    if (0 != 0) {
                        try {
                            if (sQLiteDatabase.inTransaction()) {
                                sQLiteDatabase.endTransaction();
                            }
                        } catch (Throwable th) {
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                            throw th;
                        }
                    }
                    this.f8546a.b().r().b("Error deleting app launch break from local database", e7);
                    this.f8278d = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            this.f8546a.b().w().a("Error deleting app launch break from local database in reasonable time");
        }
        return false;
    }

    public final boolean u(zzac zzacVar) {
        byte[] c02 = this.f8546a.N().c0(zzacVar);
        if (c02.length > 131072) {
            this.f8546a.b().t().a("Conditional user property too long for local database. Sending directly to service");
            return false;
        }
        return x(2, c02);
    }

    public final boolean v(zzaw zzawVar) {
        Parcel obtain = Parcel.obtain();
        u.a(zzawVar, obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        if (marshall.length > 131072) {
            this.f8546a.b().t().a("Event is too long for local database. Sending event directly to service");
            return false;
        }
        return x(0, marshall);
    }

    public final boolean w(zzlc zzlcVar) {
        Parcel obtain = Parcel.obtain();
        y9.a(zzlcVar, obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        if (marshall.length > 131072) {
            this.f8546a.b().t().a("User property too long for local database. Sending directly to service");
            return false;
        }
        return x(1, marshall);
    }
}
