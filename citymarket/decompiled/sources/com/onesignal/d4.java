package com.onesignal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;
import com.google.api.client.http.HttpStatusCodes;
import com.onesignal.w3;
import java.util.ArrayList;

/* loaded from: classes3.dex */
class d4 extends SQLiteOpenHelper implements c4 {

    /* renamed from: d, reason: collision with root package name */
    private static d4 f25039d;

    /* renamed from: a, reason: collision with root package name */
    private static final Object f25036a = new Object();

    /* renamed from: b, reason: collision with root package name */
    protected static final String[] f25037b = {"CREATE INDEX notification_notification_id_idx ON notification(notification_id); ", "CREATE INDEX notification_android_notification_id_idx ON notification(android_notification_id); ", "CREATE INDEX notification_group_id_idx ON notification(group_id); ", "CREATE INDEX notification_collapse_id_idx ON notification(collapse_id); ", "CREATE INDEX notification_created_time_idx ON notification(created_time); ", "CREATE INDEX notification_expire_time_idx ON notification(expire_time); "};

    /* renamed from: c, reason: collision with root package name */
    private static e2 f25038c = new d2();

    /* renamed from: e, reason: collision with root package name */
    private static h7.k f25040e = new h7.k();

    d4(Context context) {
        super(context, "OneSignal.db", (SQLiteDatabase.CursorFactory) null, f());
    }

    private static void C(SQLiteDatabase sQLiteDatabase) {
        p(sQLiteDatabase, "CREATE TABLE cached_unique_outcome_notification (_id INTEGER PRIMARY KEY,notification_id TEXT,name TEXT);");
        r(sQLiteDatabase);
    }

    private static void F(SQLiteDatabase sQLiteDatabase) {
        p(sQLiteDatabase, "CREATE TABLE in_app_message (_id INTEGER PRIMARY KEY,display_quantity INTEGER,last_display INTEGER,message_id TEXT,displayed_in_session INTEGER,click_ids TEXT);");
    }

    private void G(SQLiteDatabase sQLiteDatabase) {
        f25040e.c(sQLiteDatabase);
        f25040e.a(sQLiteDatabase);
    }

    private static int f() {
        return 8;
    }

    public static d4 g(Context context) {
        if (f25039d == null) {
            synchronized (f25036a) {
                try {
                    if (f25039d == null) {
                        f25039d = new d4(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f25039d;
    }

    private SQLiteDatabase h() {
        SQLiteDatabase writableDatabase;
        synchronized (f25036a) {
            try {
                try {
                    writableDatabase = getWritableDatabase();
                } finally {
                }
            } catch (SQLiteCantOpenDatabaseException e10) {
                throw e10;
            } catch (SQLiteDatabaseLockedException e11) {
                throw e11;
            }
        }
        return writableDatabase;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0018 A[Catch: all -> 0x000b, LOOP:0: B:4:0x0005->B:20:0x0018, LOOP_END, TryCatch #2 {all -> 0x000b, blocks: (B:5:0x0005, B:8:0x0009, B:18:0x0013, B:20:0x0018, B:22:0x001f), top: B:4:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x001f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private SQLiteDatabase i() {
        SQLiteDatabase h10;
        synchronized (f25036a) {
            Throwable th = null;
            int i10 = 0;
            while (true) {
                try {
                    try {
                        h10 = h();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (SQLiteCantOpenDatabaseException e10) {
                    e = e10;
                    if (th == null) {
                        th = e;
                    }
                    i10++;
                    if (i10 < 5) {
                        throw th;
                    }
                    SystemClock.sleep(i10 * HttpStatusCodes.STATUS_CODE_BAD_REQUEST);
                } catch (SQLiteDatabaseLockedException e11) {
                    e = e11;
                    if (th == null) {
                    }
                    i10++;
                    if (i10 < 5) {
                    }
                }
                SystemClock.sleep(i10 * HttpStatusCodes.STATUS_CODE_BAD_REQUEST);
            }
        }
        return h10;
    }

    private void k(SQLiteDatabase sQLiteDatabase, int i10) {
        if (i10 < 2) {
            u(sQLiteDatabase);
        }
        if (i10 < 3) {
            v(sQLiteDatabase);
        }
        if (i10 < 4) {
            w(sQLiteDatabase);
        }
        if (i10 < 5) {
            C(sQLiteDatabase);
        }
        if (i10 == 5) {
            r(sQLiteDatabase);
        }
        if (i10 < 7) {
            F(sQLiteDatabase);
        }
        if (i10 < 8) {
            G(sQLiteDatabase);
        }
    }

    static StringBuilder n() {
        long currentTimeMillis = w3.z0().getCurrentTimeMillis() / 1000;
        StringBuilder sb2 = new StringBuilder("created_time > " + (currentTimeMillis - 604800) + " AND dismissed = 0 AND opened = 0 AND is_summary = 0");
        if (w3.n0().l()) {
            sb2.append(" AND expire_time > " + currentTimeMillis);
        }
        return sb2;
    }

    private static void p(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL(str);
        } catch (SQLiteException e10) {
            e10.printStackTrace();
        }
    }

    private static void r(SQLiteDatabase sQLiteDatabase) {
        f25040e.b(sQLiteDatabase);
    }

    private static void u(SQLiteDatabase sQLiteDatabase) {
        p(sQLiteDatabase, "ALTER TABLE notification ADD COLUMN collapse_id TEXT;");
        p(sQLiteDatabase, "CREATE INDEX notification_group_id_idx ON notification(group_id); ");
    }

    private static void v(SQLiteDatabase sQLiteDatabase) {
        p(sQLiteDatabase, "ALTER TABLE notification ADD COLUMN expire_time TIMESTAMP;");
        p(sQLiteDatabase, "UPDATE notification SET expire_time = created_time + 259200;");
        p(sQLiteDatabase, "CREATE INDEX notification_expire_time_idx ON notification(expire_time); ");
    }

    private static void w(SQLiteDatabase sQLiteDatabase) {
        p(sQLiteDatabase, "CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_ids TEXT,name TEXT,session TEXT,params TEXT,timestamp TIMESTAMP);");
    }

    @Override // com.onesignal.c4
    public int a(String str, ContentValues contentValues, String str2, String[] strArr) {
        e2 e2Var;
        String str3;
        e2 e2Var2;
        String str4;
        int i10 = 0;
        if (contentValues == null || contentValues.toString().isEmpty()) {
            return 0;
        }
        synchronized (f25036a) {
            SQLiteDatabase i11 = i();
            try {
                try {
                    try {
                        i11.beginTransaction();
                        i10 = i11.update(str, contentValues, str2, strArr);
                        i11.setTransactionSuccessful();
                    } catch (Throwable th) {
                        if (i11 != null) {
                            try {
                                i11.endTransaction();
                            } catch (SQLiteException e10) {
                                e = e10;
                                e2Var2 = f25038c;
                                str4 = "Error closing transaction! ";
                                e2Var2.a(str4, e);
                                throw th;
                            } catch (IllegalStateException e11) {
                                e = e11;
                                e2Var2 = f25038c;
                                str4 = "Error closing transaction! ";
                                e2Var2.a(str4, e);
                                throw th;
                            }
                        }
                        throw th;
                    }
                } catch (IllegalStateException e12) {
                    f25038c.a("Error under update transaction under table: " + str + " with whereClause: " + str2 + " and whereArgs: " + strArr, e12);
                    if (i11 != null) {
                        try {
                            i11.endTransaction();
                        } catch (SQLiteException e13) {
                            e = e13;
                            e2Var = f25038c;
                            str3 = "Error closing transaction! ";
                            e2Var.a(str3, e);
                            return i10;
                        } catch (IllegalStateException e14) {
                            e = e14;
                            e2Var = f25038c;
                            str3 = "Error closing transaction! ";
                            e2Var.a(str3, e);
                            return i10;
                        }
                    }
                }
            } catch (SQLiteException e15) {
                f25038c.a("Error updating on table: " + str + " with whereClause: " + str2 + " and whereArgs: " + strArr, e15);
                if (i11 != null) {
                    try {
                        i11.endTransaction();
                    } catch (SQLiteException e16) {
                        e = e16;
                        e2Var = f25038c;
                        str3 = "Error closing transaction! ";
                        e2Var.a(str3, e);
                        return i10;
                    } catch (IllegalStateException e17) {
                        e = e17;
                        e2Var = f25038c;
                        str3 = "Error closing transaction! ";
                        e2Var.a(str3, e);
                        return i10;
                    }
                }
            }
            try {
                i11.endTransaction();
            } catch (SQLiteException e18) {
                e = e18;
                e2Var = f25038c;
                str3 = "Error closing transaction! ";
                e2Var.a(str3, e);
                return i10;
            } catch (IllegalStateException e19) {
                e = e19;
                e2Var = f25038c;
                str3 = "Error closing transaction! ";
                e2Var.a(str3, e);
                return i10;
            }
        }
        return i10;
    }

    @Override // com.onesignal.c4
    public Cursor b(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        Cursor query;
        synchronized (f25036a) {
            query = i().query(str, strArr, str2, strArr2, str3, str4, str5, str6);
        }
        return query;
    }

    @Override // com.onesignal.c4
    public Cursor c(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        Cursor query;
        synchronized (f25036a) {
            query = i().query(str, strArr, str2, strArr2, str3, str4, str5);
        }
        return query;
    }

    @Override // com.onesignal.c4
    public void d(String str, String str2, String[] strArr) {
        e2 e2Var;
        String str3;
        e2 e2Var2;
        String str4;
        synchronized (f25036a) {
            SQLiteDatabase i10 = i();
            try {
                try {
                    try {
                        i10.beginTransaction();
                        i10.delete(str, str2, strArr);
                        i10.setTransactionSuccessful();
                    } catch (Throwable th) {
                        if (i10 != null) {
                            try {
                                i10.endTransaction();
                            } catch (SQLiteException e10) {
                                e = e10;
                                e2Var2 = f25038c;
                                str4 = "Error closing transaction! ";
                                e2Var2.a(str4, e);
                                throw th;
                            } catch (IllegalStateException e11) {
                                e = e11;
                                e2Var2 = f25038c;
                                str4 = "Error closing transaction! ";
                                e2Var2.a(str4, e);
                                throw th;
                            }
                        }
                        throw th;
                    }
                } catch (IllegalStateException e12) {
                    f25038c.a("Error under delete transaction under table: " + str + " with whereClause: " + str2 + " and whereArgs: " + strArr, e12);
                    if (i10 != null) {
                        try {
                            i10.endTransaction();
                        } catch (SQLiteException e13) {
                            e = e13;
                            e2Var = f25038c;
                            str3 = "Error closing transaction! ";
                            e2Var.a(str3, e);
                        } catch (IllegalStateException e14) {
                            e = e14;
                            e2Var = f25038c;
                            str3 = "Error closing transaction! ";
                            e2Var.a(str3, e);
                        }
                    }
                }
            } catch (SQLiteException e15) {
                f25038c.a("Error deleting on table: " + str + " with whereClause: " + str2 + " and whereArgs: " + strArr, e15);
                if (i10 != null) {
                    try {
                        i10.endTransaction();
                    } catch (SQLiteException e16) {
                        e = e16;
                        e2Var = f25038c;
                        str3 = "Error closing transaction! ";
                        e2Var.a(str3, e);
                    } catch (IllegalStateException e17) {
                        e = e17;
                        e2Var = f25038c;
                        str3 = "Error closing transaction! ";
                        e2Var.a(str3, e);
                    }
                }
            }
            try {
                i10.endTransaction();
            } catch (SQLiteException e18) {
                e = e18;
                e2Var = f25038c;
                str3 = "Error closing transaction! ";
                e2Var.a(str3, e);
            } catch (IllegalStateException e19) {
                e = e19;
                e2Var = f25038c;
                str3 = "Error closing transaction! ";
                e2Var.a(str3, e);
            }
        }
    }

    @Override // com.onesignal.c4
    public void e(String str, String str2, ContentValues contentValues) {
        e2 e2Var;
        String str3;
        e2 e2Var2;
        String str4;
        synchronized (f25036a) {
            SQLiteDatabase i10 = i();
            try {
                try {
                    try {
                        i10.beginTransaction();
                        i10.insert(str, str2, contentValues);
                        i10.setTransactionSuccessful();
                    } catch (Throwable th) {
                        if (i10 != null) {
                            try {
                                i10.endTransaction();
                            } catch (SQLiteException e10) {
                                e = e10;
                                e2Var2 = f25038c;
                                str4 = "Error closing transaction! ";
                                e2Var2.a(str4, e);
                                throw th;
                            } catch (IllegalStateException e11) {
                                e = e11;
                                e2Var2 = f25038c;
                                str4 = "Error closing transaction! ";
                                e2Var2.a(str4, e);
                                throw th;
                            }
                        }
                        throw th;
                    }
                } catch (IllegalStateException e12) {
                    f25038c.a("Error under inserting transaction under table: " + str + " with nullColumnHack: " + str2 + " and values: " + contentValues, e12);
                    if (i10 != null) {
                        try {
                            i10.endTransaction();
                        } catch (SQLiteException e13) {
                            e = e13;
                            e2Var = f25038c;
                            str3 = "Error closing transaction! ";
                            e2Var.a(str3, e);
                        } catch (IllegalStateException e14) {
                            e = e14;
                            e2Var = f25038c;
                            str3 = "Error closing transaction! ";
                            e2Var.a(str3, e);
                        }
                    }
                }
            } catch (SQLiteException e15) {
                f25038c.a("Error inserting on table: " + str + " with nullColumnHack: " + str2 + " and values: " + contentValues, e15);
                if (i10 != null) {
                    try {
                        i10.endTransaction();
                    } catch (SQLiteException e16) {
                        e = e16;
                        e2Var = f25038c;
                        str3 = "Error closing transaction! ";
                        e2Var.a(str3, e);
                    } catch (IllegalStateException e17) {
                        e = e17;
                        e2Var = f25038c;
                        str3 = "Error closing transaction! ";
                        e2Var.a(str3, e);
                    }
                }
            }
            try {
                i10.endTransaction();
            } catch (SQLiteException e18) {
                e = e18;
                e2Var = f25038c;
                str3 = "Error closing transaction! ";
                e2Var.a(str3, e);
            } catch (IllegalStateException e19) {
                e = e19;
                e2Var = f25038c;
                str3 = "Error closing transaction! ";
                e2Var.a(str3, e);
            }
        }
    }

    public void j(String str, String str2, ContentValues contentValues) {
        e2 e2Var;
        String str3;
        e2 e2Var2;
        String str4;
        synchronized (f25036a) {
            SQLiteDatabase i10 = i();
            try {
                try {
                    try {
                        i10.beginTransaction();
                        i10.insertOrThrow(str, str2, contentValues);
                        i10.setTransactionSuccessful();
                    } catch (Throwable th) {
                        if (i10 != null) {
                            try {
                                i10.endTransaction();
                            } catch (SQLiteException e10) {
                                e = e10;
                                e2Var2 = f25038c;
                                str4 = "Error closing transaction! ";
                                e2Var2.a(str4, e);
                                throw th;
                            } catch (IllegalStateException e11) {
                                e = e11;
                                e2Var2 = f25038c;
                                str4 = "Error closing transaction! ";
                                e2Var2.a(str4, e);
                                throw th;
                            }
                        }
                        throw th;
                    }
                } catch (IllegalStateException e12) {
                    f25038c.a("Error under inserting or throw transaction under table: " + str + " with nullColumnHack: " + str2 + " and values: " + contentValues, e12);
                    if (i10 != null) {
                        try {
                            i10.endTransaction();
                        } catch (SQLiteException e13) {
                            e = e13;
                            e2Var = f25038c;
                            str3 = "Error closing transaction! ";
                            e2Var.a(str3, e);
                        } catch (IllegalStateException e14) {
                            e = e14;
                            e2Var = f25038c;
                            str3 = "Error closing transaction! ";
                            e2Var.a(str3, e);
                        }
                    }
                }
            } catch (SQLiteException e15) {
                f25038c.a("Error inserting or throw on table: " + str + " with nullColumnHack: " + str2 + " and values: " + contentValues, e15);
                if (i10 != null) {
                    try {
                        i10.endTransaction();
                    } catch (SQLiteException e16) {
                        e = e16;
                        e2Var = f25038c;
                        str3 = "Error closing transaction! ";
                        e2Var.a(str3, e);
                    } catch (IllegalStateException e17) {
                        e = e17;
                        e2Var = f25038c;
                        str3 = "Error closing transaction! ";
                        e2Var.a(str3, e);
                    }
                }
            }
            try {
                i10.endTransaction();
            } catch (SQLiteException e18) {
                e = e18;
                e2Var = f25038c;
                str3 = "Error closing transaction! ";
                e2Var.a(str3, e);
            } catch (IllegalStateException e19) {
                e = e19;
                e2Var = f25038c;
                str3 = "Error closing transaction! ";
                e2Var.a(str3, e);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        synchronized (f25036a) {
            try {
                sQLiteDatabase.execSQL("CREATE TABLE notification (_id INTEGER PRIMARY KEY,notification_id TEXT,android_notification_id INTEGER,group_id TEXT,collapse_id TEXT,is_summary INTEGER DEFAULT 0,opened INTEGER DEFAULT 0,dismissed INTEGER DEFAULT 0,title TEXT,message TEXT,full_data TEXT,created_time TIMESTAMP DEFAULT (strftime('%s', 'now')),expire_time TIMESTAMP);");
                sQLiteDatabase.execSQL("CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_influence_type TEXT,iam_influence_type TEXT,notification_ids TEXT,iam_ids TEXT,name TEXT,timestamp TIMESTAMP,weight FLOAT);");
                sQLiteDatabase.execSQL("CREATE TABLE cached_unique_outcome (_id INTEGER PRIMARY KEY,channel_influence_id TEXT,channel_type TEXT,name TEXT);");
                sQLiteDatabase.execSQL("CREATE TABLE in_app_message (_id INTEGER PRIMARY KEY,display_quantity INTEGER,last_display INTEGER,message_id TEXT,displayed_in_session INTEGER,click_ids TEXT);");
                for (String str : f25037b) {
                    sQLiteDatabase.execSQL(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        w3.a(w3.w.WARN, "SDK version rolled back! Clearing OneSignal.db as it could be in an unexpected state.");
        synchronized (f25036a) {
            try {
                Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null);
                try {
                    ArrayList<String> arrayList = new ArrayList(rawQuery.getCount());
                    while (rawQuery.moveToNext()) {
                        arrayList.add(rawQuery.getString(0));
                    }
                    for (String str : arrayList) {
                        if (!str.startsWith("sqlite_")) {
                            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
                        }
                    }
                    rawQuery.close();
                    onCreate(sQLiteDatabase);
                } catch (Throwable th) {
                    rawQuery.close();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        w3.a(w3.w.DEBUG, "OneSignal Database onUpgrade from: " + i10 + " to: " + i11);
        synchronized (f25036a) {
            try {
                k(sQLiteDatabase, i10);
            } catch (SQLiteException e10) {
                w3.b(w3.w.ERROR, "Error in upgrade, migration may have already run! Skipping!", e10);
            }
        }
    }
}
