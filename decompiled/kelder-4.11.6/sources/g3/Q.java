package g3;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;

/* loaded from: classes.dex */
public final class Q extends I {

    /* renamed from: W, reason: collision with root package name */
    public static final String[] f9287W = {"app_version", "ALTER TABLE messages ADD COLUMN app_version TEXT;", "app_version_int", "ALTER TABLE messages ADD COLUMN app_version_int INTEGER;"};

    /* renamed from: U, reason: collision with root package name */
    public final C1380l f9288U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f9289V;

    public Q(C1396q0 c1396q0) {
        super(c1396q0);
        this.f9288U = new C1380l(this, ((C1396q0) this.f2277S).f9708S);
    }

    @Override // g3.I
    public final boolean F() {
        return false;
    }

    public final void G() {
        int delete;
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        C();
        try {
            SQLiteDatabase I5 = I();
            if (I5 == null || (delete = I5.delete("messages", null, null)) <= 0) {
                return;
            }
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9403f0.b(Integer.valueOf(delete), "Reset local analytics data. records");
        } catch (SQLiteException e6) {
            X x7 = c1396q0.f9713X;
            C1396q0.i(x7);
            x7.f9395X.b(e6, "Error resetting local analytics data. error");
        }
    }

    public final void H() {
        int i5;
        C();
        if (this.f9289V) {
            return;
        }
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (c1396q0.f9708S.getDatabasePath("google_app_measurement_local.db").exists()) {
            int i6 = 5;
            while (i5 < 5) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    SQLiteDatabase I5 = I();
                    if (I5 == null) {
                        this.f9289V = true;
                        return;
                    }
                    I5.beginTransaction();
                    I5.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                    I5.setTransactionSuccessful();
                    I5.endTransaction();
                    I5.close();
                    return;
                } catch (SQLiteDatabaseLockedException unused) {
                    SystemClock.sleep(i6);
                    i6 += 20;
                    i5 = 0 == 0 ? i5 + 1 : 0;
                    sQLiteDatabase.close();
                } catch (SQLiteFullException e6) {
                    X x6 = c1396q0.f9713X;
                    C1396q0.i(x6);
                    x6.f9395X.b(e6, "Error deleting app launch break from local database");
                    this.f9289V = true;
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
                    X x7 = c1396q0.f9713X;
                    C1396q0.i(x7);
                    x7.f9395X.b(e7, "Error deleting app launch break from local database");
                    this.f9289V = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            X x8 = c1396q0.f9713X;
            C1396q0.i(x8);
            x8.f9398a0.a("Error deleting app launch break from local database in reasonable time");
        }
    }

    public final SQLiteDatabase I() {
        if (this.f9289V) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f9288U.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f9289V = true;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0125 A[Catch: all -> 0x0094, TRY_ENTER, TryCatch #8 {all -> 0x0094, blocks: (B:95:0x0089, B:97:0x008f, B:66:0x00a4, B:69:0x00ab, B:71:0x00c8, B:74:0x00d3, B:75:0x00fd, B:43:0x0125, B:45:0x012b, B:46:0x012e, B:34:0x015e, B:22:0x0149), top: B:94:0x0089 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean J(byte[] r20, int r21) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.Q.J(byte[], int):boolean");
    }
}
