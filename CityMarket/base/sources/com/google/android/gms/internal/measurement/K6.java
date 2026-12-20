package com.google.android.gms.internal.measurement;

import S5.C1133m;
import S5.C1178s3;
import S5.C1191u2;
import S5.C1198v2;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class K6 extends S5.G1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f17525e = {"app_version", "ALTER TABLE messages ADD COLUMN app_version TEXT;", "app_version_int", "ALTER TABLE messages ADD COLUMN app_version_int INTEGER;"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I6 f17526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17527d;

    public K6(C1178s3 c1178s3) {
        super(c1178s3);
        C1178s3 c1178s4 = this.f7124a;
        Context context = c1178s4.f7575a;
        c1178s4.getClass();
        this.f17526c = new I6(this, context, "google_app_measurement_local.db");
    }

    @Override // S5.G1
    public final boolean j() {
        return false;
    }

    public final void k() {
        int iDelete;
        C1178s3 c1178s3 = this.f7124a;
        g();
        try {
            SQLiteDatabase sQLiteDatabaseM = m();
            if (sQLiteDatabaseM == null || (iDelete = sQLiteDatabaseM.delete("messages", null, null)) <= 0) {
                return;
            }
            S5.N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f7003n.b(Integer.valueOf(iDelete), "Reset local analytics data. records");
        } catch (SQLiteException e10) {
            S5.N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6995f.b(e10, "Error resetting local analytics data. error");
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0072 A[PHI: r5
      0x0072: PHI (r5v3 int) = (r5v1 int), (r5v1 int), (r5v4 int) binds: [B:28:0x0069, B:34:0x0082, B:31:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean l() {
        g();
        if (!this.f17527d) {
            C1178s3 c1178s3 = this.f7124a;
            if (c1178s3.f7575a.getDatabasePath("google_app_measurement_local.db").exists()) {
                int i10 = 5;
                for (int i11 = 0; i11 < 5; i11++) {
                    SQLiteDatabase sQLiteDatabase = null;
                    try {
                        SQLiteDatabase sQLiteDatabaseM = m();
                        if (sQLiteDatabaseM != null) {
                            sQLiteDatabaseM.beginTransaction();
                            sQLiteDatabaseM.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                            sQLiteDatabaseM.setTransactionSuccessful();
                            sQLiteDatabaseM.endTransaction();
                            sQLiteDatabaseM.close();
                            return true;
                        }
                        this.f17527d = true;
                    } catch (SQLiteDatabaseLockedException unused) {
                        SystemClock.sleep(i10);
                        i10 += 20;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    } catch (SQLiteFullException e10) {
                        S5.N2 n10 = c1178s3.f7580f;
                        C1178s3.m(n10);
                        n10.f6995f.b(e10, "Error deleting app launch break from local database");
                        this.f17527d = true;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    } catch (SQLiteException e11) {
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
                        S5.N2 n11 = c1178s3.f7580f;
                        C1178s3.m(n11);
                        n11.f6995f.b(e11, "Error deleting app launch break from local database");
                        this.f17527d = true;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    }
                }
                S5.N2 n12 = c1178s3.f7580f;
                C1178s3.m(n12);
                n12.f6998i.a("Error deleting app launch break from local database in reasonable time");
            }
        }
        return false;
    }

    public final SQLiteDatabase m() {
        if (this.f17527d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f17526c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f17527d = true;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x011f A[PHI: r8 r11
      0x011f: PHI (r8v5 int) = (r8v3 int), (r8v3 int), (r8v6 int) binds: [B:67:0x010d, B:82:0x0138, B:75:0x011d] A[DONT_GENERATE, DONT_INLINE]
      0x011f: PHI (r11v8 android.database.sqlite.SQLiteDatabase) = 
      (r11v6 android.database.sqlite.SQLiteDatabase)
      (r11v7 android.database.sqlite.SQLiteDatabase)
      (r11v9 android.database.sqlite.SQLiteDatabase)
     binds: [B:67:0x010d, B:82:0x0138, B:75:0x011d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x0143  */
    /* JADX WARN: Code duplicated, block: B:88:0x0148  */
    public final boolean n(int i10, byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseM;
        Cursor cursorRawQuery;
        g();
        boolean z10 = false;
        z10 = false;
        if (!this.f17527d) {
            C1178s3 c1178s3 = this.f7124a;
            C1133m c1133m = c1178s3.f7578d;
            C1191u2 c1191u2 = C1198v2.f7689N0;
            Cursor cursor = null;
            cursor = null;
            S5.E6 e6K = c1133m.q(null, c1191u2) ? c1178s3.s().k(null) : null;
            ContentValues contentValues = new ContentValues();
            contentValues.put(com.medallia.digital.mobilesdk.S0.f24292a, Integer.valueOf(i10));
            contentValues.put("entry", bArr);
            if (c1178s3.f7578d.q(null, c1191u2) && e6K != null) {
                contentValues.put("app_version", e6K.f6840c);
                contentValues.put("app_version_int", Long.valueOf(e6K.f6847j));
            }
            int i11 = 5;
            int i12 = 0;
            int i13 = 5;
            while (true) {
                S5.N2 n10 = c1178s3.f7580f;
                if (i12 >= i11) {
                    C1178s3.m(n10);
                    n10.f7003n.a("Failed to write entry to local database");
                    return false;
                }
                try {
                    sQLiteDatabaseM = m();
                    if (sQLiteDatabaseM == null) {
                        this.f17527d = true;
                    } else {
                        try {
                            sQLiteDatabaseM.beginTransaction();
                            cursorRawQuery = sQLiteDatabaseM.rawQuery("select count(1) from messages", null);
                            long j10 = 0;
                            if (cursorRawQuery != null) {
                                try {
                                    if (cursorRawQuery.moveToFirst()) {
                                        j10 = cursorRawQuery.getLong(z10 ? 1 : 0);
                                    }
                                } catch (SQLiteDatabaseLockedException unused) {
                                    SystemClock.sleep(i13);
                                    i13 += 20;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabaseM != null) {
                                        sQLiteDatabaseM.close();
                                    }
                                    i12++;
                                    z10 = false;
                                    i11 = 5;
                                } catch (SQLiteFullException e10) {
                                    e = e10;
                                    C1178s3.m(n10);
                                    n10.f6995f.b(e, "Error writing entry; local database full");
                                    this.f17527d = true;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabaseM != null) {
                                        sQLiteDatabaseM.close();
                                    }
                                    i12++;
                                    z10 = false;
                                    i11 = 5;
                                } catch (SQLiteException e11) {
                                    e = e11;
                                    if (sQLiteDatabaseM != null) {
                                        try {
                                            if (sQLiteDatabaseM.inTransaction()) {
                                                sQLiteDatabaseM.endTransaction();
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            cursor = cursorRawQuery;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabaseM != null) {
                                                sQLiteDatabaseM.close();
                                            }
                                            throw th;
                                        }
                                    }
                                    C1178s3.m(n10);
                                    n10.f6995f.b(e, "Error writing entry to local database");
                                    this.f17527d = true;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabaseM != null) {
                                        sQLiteDatabaseM.close();
                                    }
                                    i12++;
                                    z10 = false;
                                    i11 = 5;
                                }
                            }
                            if (j10 >= 100000) {
                                C1178s3.m(n10);
                                S5.L2 l9 = n10.f6995f;
                                l9.a("Data loss, local db full");
                                long j11 = 100001 - j10;
                                long jDelete = sQLiteDatabaseM.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j11)});
                                if (jDelete != j11) {
                                    C1178s3.m(n10);
                                    l9.d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j11), Long.valueOf(jDelete), Long.valueOf(j11 - jDelete));
                                }
                            }
                            sQLiteDatabaseM.insertOrThrow("messages", null, contentValues);
                            sQLiteDatabaseM.setTransactionSuccessful();
                            sQLiteDatabaseM.endTransaction();
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            sQLiteDatabaseM.close();
                            return true;
                        } catch (SQLiteDatabaseLockedException unused2) {
                            cursorRawQuery = null;
                        } catch (SQLiteFullException e12) {
                            e = e12;
                            cursorRawQuery = null;
                        } catch (SQLiteException e13) {
                            e = e13;
                            cursorRawQuery = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (sQLiteDatabaseM != null) {
                                sQLiteDatabaseM.close();
                            }
                            throw th;
                        }
                    }
                } catch (SQLiteDatabaseLockedException unused3) {
                    sQLiteDatabaseM = null;
                    cursorRawQuery = null;
                } catch (SQLiteFullException e14) {
                    e = e14;
                    sQLiteDatabaseM = null;
                    cursorRawQuery = null;
                } catch (SQLiteException e15) {
                    e = e15;
                    sQLiteDatabaseM = null;
                    cursorRawQuery = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteDatabaseM = null;
                }
                i12++;
                z10 = false;
                i11 = 5;
            }
        }
        return z10;
    }
}
