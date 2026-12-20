package p359w9;

import Db.B;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;
import p343v9.b;

/* JADX INFO: compiled from: OSDatabase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000bB#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lw9/c;", "Landroid/database/sqlite/SQLiteOpenHelper;", "Lv9/b;", "LDb/B;", "_outcomeTableProvider", "Landroid/content/Context;", "context", "", "version", "<init>", "(LDb/B;Landroid/content/Context;I)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class c extends SQLiteOpenHelper implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Object f36876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final String[] f36877c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final B f36878a;

    /* JADX INFO: compiled from: OSDatabase.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0006¨\u0006\u001a"}, d2 = {"Lw9/c$a;", "", "<init>", "()V", "", "COMMA_SEP", "Ljava/lang/String;", "DATABASE_NAME", "", "DB_OPEN_RETRY_BACKOFF", "I", "DB_OPEN_RETRY_MAX", "DB_VERSION", "DEFAULT_TTL_IF_NOT_IN_PAYLOAD", "FLOAT_TYPE", "INTEGER_PRIMARY_KEY_TYPE", "INT_TYPE", "LOCK", "Ljava/lang/Object;", "SQL_CREATE_ENTRIES", "SQL_CREATE_IN_APP_MESSAGE_ENTRIES", "", "SQL_INDEX_ENTRIES", "[Ljava/lang/String;", "TEXT_TYPE", "TIMESTAMP_TYPE", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
        f36876b = new Object();
        f36877c = new String[]{"CREATE INDEX notification_notification_id_idx ON notification(notification_id); ", "CREATE INDEX notification_android_notification_id_idx ON notification(android_notification_id); ", "CREATE INDEX notification_group_id_idx ON notification(group_id); ", "CREATE INDEX notification_collapse_id_idx ON notification(collapse_id); ", "CREATE INDEX notification_created_time_idx ON notification(created_time); ", "CREATE INDEX notification_expire_time_idx ON notification(expire_time); "};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull B _outcomeTableProvider, @Nullable Context context, int i10) {
        super(context, "OneSignal.db", (SQLiteDatabase.CursorFactory) null, i10);
        Intrinsics.checkNotNullParameter(_outcomeTableProvider, "_outcomeTableProvider");
        this.f36878a = _outcomeTableProvider;
    }

    public /* synthetic */ c(B b10, Context context, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(b10, context, (i11 & 4) != 0 ? 9 : i10);
    }

    public static void m(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL(str);
        } catch (SQLiteException e10) {
            e10.printStackTrace();
        }
    }

    @Override // p343v9.b
    public final void a(@NotNull String table, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @NotNull Function1<? super p343v9.a, Unit> action) {
        Cursor cursorQuery;
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(action, "action");
        synchronized (f36876b) {
            try {
                if (str5 == null) {
                    cursorQuery = e().query(table, strArr, str, strArr2, str2, str3, str4);
                    Intrinsics.checkNotNullExpressionValue(cursorQuery, "query(...)");
                } else {
                    cursorQuery = e().query(table, strArr, str, strArr2, str2, str3, str4, str5);
                    Intrinsics.checkNotNullExpressionValue(cursorQuery, "query(...)");
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            action.invoke(new p359w9.a(cursorQuery));
            p156jd.c.a(cursorQuery, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                p156jd.c.a(cursorQuery, th2);
                throw th3;
            }
        }
    }

    public final void b(@NotNull String table, @Nullable String str, @Nullable String[] strArr) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(table, "table");
        synchronized (f36876b) {
            try {
                SQLiteDatabase sQLiteDatabaseE = e();
                try {
                    try {
                        sQLiteDatabaseE.beginTransaction();
                        sQLiteDatabaseE.delete(table, str, strArr);
                        sQLiteDatabaseE.setTransactionSuccessful();
                        try {
                            sQLiteDatabaseE.endTransaction();
                        } catch (SQLiteException e10) {
                            e = e10;
                            str3 = "Error closing transaction! ";
                            S9.a.c(str3, e);
                        } catch (IllegalStateException e11) {
                            e = e11;
                            str2 = "Error closing transaction! ";
                            S9.a.c(str2, e);
                        }
                    } catch (Throwable th) {
                        try {
                            sQLiteDatabaseE.endTransaction();
                        } catch (SQLiteException e12) {
                            S9.a.c("Error closing transaction! ", e12);
                        } catch (IllegalStateException e13) {
                            S9.a.c("Error closing transaction! ", e13);
                        }
                        throw th;
                    }
                } catch (SQLiteException e14) {
                    S9.a.c("Error deleting on table: " + table + " with whereClause: " + str + " and whereArgs: " + strArr, e14);
                    try {
                        sQLiteDatabaseE.endTransaction();
                    } catch (SQLiteException e15) {
                        e = e15;
                        str3 = "Error closing transaction! ";
                        S9.a.c(str3, e);
                    } catch (IllegalStateException e16) {
                        e = e16;
                        str2 = "Error closing transaction! ";
                        S9.a.c(str2, e);
                    }
                } catch (IllegalStateException e17) {
                    S9.a.c("Error under delete transaction under table: " + table + " with whereClause: " + str + " and whereArgs: " + strArr, e17);
                    try {
                        sQLiteDatabaseE.endTransaction();
                    } catch (SQLiteException e18) {
                        e = e18;
                        str3 = "Error closing transaction! ";
                        S9.a.c(str3, e);
                    } catch (IllegalStateException e19) {
                        e = e19;
                        str2 = "Error closing transaction! ";
                        S9.a.c(str2, e);
                    }
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final SQLiteDatabase c() {
        SQLiteDatabase writableDatabase;
        synchronized (f36876b) {
            try {
                writableDatabase = getWritableDatabase();
                Intrinsics.c(writableDatabase);
            } catch (SQLiteCantOpenDatabaseException e10) {
                throw e10;
            } catch (SQLiteDatabaseLockedException e11) {
                throw e11;
            }
        }
        return writableDatabase;
    }

    public final SQLiteDatabase e() {
        SQLiteDatabase sQLiteDatabaseC;
        synchronized (f36876b) {
            int i10 = 0;
            while (true) {
                try {
                    sQLiteDatabaseC = c();
                } catch (SQLiteCantOpenDatabaseException e10) {
                    i10++;
                    if (i10 >= 5) {
                        throw e10;
                    }
                    SystemClock.sleep(i10 * 400);
                } catch (SQLiteDatabaseLockedException e11) {
                    i10++;
                    if (i10 >= 5) {
                        throw e11;
                    }
                    SystemClock.sleep(i10 * 400);
                }
            }
        }
        return sQLiteDatabaseC;
    }

    public final void j(@NotNull String table, @Nullable ContentValues contentValues) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(table, "table");
        synchronized (f36876b) {
            try {
                SQLiteDatabase sQLiteDatabaseE = e();
                try {
                    try {
                        sQLiteDatabaseE.beginTransaction();
                        sQLiteDatabaseE.insert(table, null, contentValues);
                        sQLiteDatabaseE.setTransactionSuccessful();
                        try {
                            sQLiteDatabaseE.endTransaction();
                        } catch (SQLiteException e10) {
                            e = e10;
                            str2 = "Error closing transaction! ";
                            S9.a.c(str2, e);
                        } catch (IllegalStateException e11) {
                            e = e11;
                            str = "Error closing transaction! ";
                            S9.a.c(str, e);
                        }
                    } catch (Throwable th) {
                        try {
                            try {
                                sQLiteDatabaseE.endTransaction();
                            } catch (SQLiteException e12) {
                                S9.a.c("Error closing transaction! ", e12);
                            }
                        } catch (IllegalStateException e13) {
                            S9.a.c("Error closing transaction! ", e13);
                        }
                        throw th;
                    }
                } catch (SQLiteException e14) {
                    S9.a.c("Error inserting on table: " + table + " with nullColumnHack: null and values: " + contentValues, e14);
                    try {
                        sQLiteDatabaseE.endTransaction();
                    } catch (SQLiteException e15) {
                        e = e15;
                        str2 = "Error closing transaction! ";
                        S9.a.c(str2, e);
                    } catch (IllegalStateException e16) {
                        e = e16;
                        str = "Error closing transaction! ";
                        S9.a.c(str, e);
                    }
                } catch (IllegalStateException e17) {
                    S9.a.c("Error under inserting transaction under table: " + table + " with nullColumnHack: null and values: " + contentValues, e17);
                    try {
                        sQLiteDatabaseE.endTransaction();
                    } catch (SQLiteException e18) {
                        e = e18;
                        str2 = "Error closing transaction! ";
                        S9.a.c(str2, e);
                    } catch (IllegalStateException e19) {
                        e = e19;
                        str = "Error closing transaction! ";
                        S9.a.c(str, e);
                    }
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void k(@Nullable ContentValues contentValues) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter("notification", "table");
        synchronized (f36876b) {
            SQLiteDatabase sQLiteDatabaseE = e();
            try {
                try {
                    try {
                        sQLiteDatabaseE.beginTransaction();
                        sQLiteDatabaseE.insertOrThrow("notification", null, contentValues);
                        sQLiteDatabaseE.setTransactionSuccessful();
                        try {
                            sQLiteDatabaseE.endTransaction();
                        } catch (SQLiteException e10) {
                            e = e10;
                            str2 = "Error closing transaction! ";
                            S9.a.c(str2, e);
                        } catch (IllegalStateException e11) {
                            e = e11;
                            str = "Error closing transaction! ";
                            S9.a.c(str, e);
                        }
                    } catch (Throwable th) {
                        try {
                            try {
                                sQLiteDatabaseE.endTransaction();
                            } catch (SQLiteException e12) {
                                S9.a.c("Error closing transaction! ", e12);
                            }
                        } catch (IllegalStateException e13) {
                            S9.a.c("Error closing transaction! ", e13);
                        }
                        throw th;
                    }
                } catch (SQLiteException e14) {
                    S9.a.c("Error inserting or throw on table: notification with nullColumnHack: null and values: " + contentValues, e14);
                    try {
                        sQLiteDatabaseE.endTransaction();
                    } catch (SQLiteException e15) {
                        e = e15;
                        str2 = "Error closing transaction! ";
                        S9.a.c(str2, e);
                    } catch (IllegalStateException e16) {
                        e = e16;
                        str = "Error closing transaction! ";
                        S9.a.c(str, e);
                    }
                }
            } catch (IllegalStateException e17) {
                S9.a.c("Error under inserting or throw transaction under table: notification with nullColumnHack: null and values: " + contentValues, e17);
                try {
                    sQLiteDatabaseE.endTransaction();
                } catch (SQLiteException e18) {
                    e = e18;
                    str2 = "Error closing transaction! ";
                    S9.a.c(str2, e);
                } catch (IllegalStateException e19) {
                    e = e19;
                    str = "Error closing transaction! ";
                    S9.a.c(str, e);
                }
            }
            Unit unit = Unit.f31176a;
        }
    }

    public final synchronized void l(SQLiteDatabase db2, int i10, int i11) {
        if (i10 < 2 && i11 >= 2) {
            try {
                m(db2, "ALTER TABLE notification ADD COLUMN collapse_id TEXT;");
                m(db2, "CREATE INDEX notification_group_id_idx ON notification(group_id); ");
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i10 < 3 && i11 >= 3) {
            m(db2, "ALTER TABLE notification ADD COLUMN expire_time TIMESTAMP;");
            m(db2, "UPDATE notification SET expire_time = created_time + 259200;");
            m(db2, "CREATE INDEX notification_expire_time_idx ON notification(expire_time); ");
        }
        if (i10 < 4 && i11 >= 4) {
            m(db2, "CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_ids TEXT,name TEXT,session TEXT,params TEXT,timestamp TIMESTAMP);");
        }
        if (i10 < 5 && i11 >= 5) {
            m(db2, "CREATE TABLE cached_unique_outcome_notification (_id INTEGER PRIMARY KEY,notification_id TEXT,name TEXT);");
            o(db2);
        }
        if (i10 == 5 && i11 >= 6) {
            o(db2);
        }
        if (i10 < 7 && i11 >= 7) {
            m(db2, "CREATE TABLE in_app_message (_id INTEGER PRIMARY KEY,display_quantity INTEGER,last_display INTEGER,message_id TEXT,displayed_in_session INTEGER,click_ids TEXT);");
        }
        if (i10 < 8 && i11 >= 8) {
            synchronized (this) {
                this.f36878a.getClass();
                B.b(db2);
                this.f36878a.getClass();
                B.a(db2);
            }
        }
        if (i10 < 9 && i11 >= 9) {
            this.f36878a.getClass();
            Intrinsics.checkNotNullParameter(db2, "db");
            try {
                try {
                    db2.execSQL("BEGIN TRANSACTION;");
                    db2.execSQL("ALTER TABLE outcome ADD COLUMN session_time INTEGER DEFAULT 1;");
                } catch (SQLiteException e10) {
                    e10.printStackTrace();
                }
                db2.execSQL("COMMIT;");
            } catch (Throwable th2) {
                db2.execSQL("COMMIT;");
                throw th2;
            }
        }
    }

    public final int n(@NotNull String table, @NotNull ContentValues values, @Nullable String str, @Nullable String[] strArr) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(values, "values");
        String string = values.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        int iUpdate = 0;
        if (string.length() == 0) {
            return 0;
        }
        synchronized (f36876b) {
            try {
                SQLiteDatabase sQLiteDatabaseE = e();
                try {
                    try {
                        sQLiteDatabaseE.beginTransaction();
                        iUpdate = sQLiteDatabaseE.update(table, values, str, strArr);
                        sQLiteDatabaseE.setTransactionSuccessful();
                        try {
                            sQLiteDatabaseE.endTransaction();
                        } catch (SQLiteException e10) {
                            e = e10;
                            str3 = "Error closing transaction! ";
                            S9.a.c(str3, e);
                        } catch (IllegalStateException e11) {
                            e = e11;
                            str2 = "Error closing transaction! ";
                            S9.a.c(str2, e);
                        }
                    } catch (Throwable th) {
                        try {
                            sQLiteDatabaseE.endTransaction();
                        } catch (SQLiteException e12) {
                            S9.a.c("Error closing transaction! ", e12);
                        } catch (IllegalStateException e13) {
                            S9.a.c("Error closing transaction! ", e13);
                        }
                        throw th;
                    }
                } catch (SQLiteException e14) {
                    S9.a.c("Error updating on table: " + table + " with whereClause: " + str + " and whereArgs: " + strArr, e14);
                    try {
                        sQLiteDatabaseE.endTransaction();
                    } catch (SQLiteException e15) {
                        e = e15;
                        str3 = "Error closing transaction! ";
                        S9.a.c(str3, e);
                    } catch (IllegalStateException e16) {
                        e = e16;
                        str2 = "Error closing transaction! ";
                        S9.a.c(str2, e);
                    }
                } catch (IllegalStateException e17) {
                    S9.a.c("Error under update transaction under table: " + table + " with whereClause: " + str + " and whereArgs: " + strArr, e17);
                    try {
                        sQLiteDatabaseE.endTransaction();
                    } catch (SQLiteException e18) {
                        e = e18;
                        str3 = "Error closing transaction! ";
                        S9.a.c(str3, e);
                    } catch (IllegalStateException e19) {
                        e = e19;
                        str2 = "Error closing transaction! ";
                        S9.a.c(str2, e);
                    }
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iUpdate;
    }

    public final void o(SQLiteDatabase db2) {
        this.f36878a.getClass();
        Intrinsics.checkNotNullParameter(db2, "db");
        try {
            try {
                db2.execSQL("BEGIN TRANSACTION;");
                db2.execSQL("CREATE TEMPORARY TABLE outcome_backup(_id,session,notification_ids,name,timestamp);");
                db2.execSQL("INSERT INTO outcome_backup SELECT _id,session,notification_ids,name,timestamp FROM outcome;");
                db2.execSQL("DROP TABLE outcome;");
                db2.execSQL("CREATE TABLE outcome (_id INTEGER PRIMARY KEY,session TEXT,notification_ids TEXT,name TEXT,timestamp TIMESTAMP,weight FLOAT);");
                db2.execSQL("INSERT INTO outcome (_id,session,notification_ids,name,timestamp, weight) SELECT _id,session,notification_ids,name,timestamp, 0 FROM outcome_backup;");
                db2.execSQL("DROP TABLE outcome_backup;");
            } catch (SQLiteException e10) {
                e10.printStackTrace();
            }
        } finally {
            db2.execSQL("COMMIT;");
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(@NotNull SQLiteDatabase db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.execSQL("CREATE TABLE notification (_id INTEGER PRIMARY KEY,notification_id TEXT,android_notification_id INTEGER,group_id TEXT,collapse_id TEXT,is_summary INTEGER DEFAULT 0,opened INTEGER DEFAULT 0,dismissed INTEGER DEFAULT 0,title TEXT,message TEXT,full_data TEXT,created_time TIMESTAMP DEFAULT (strftime('%s', 'now')),expire_time TIMESTAMP);");
        db2.execSQL("CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_influence_type TEXT,iam_influence_type TEXT,notification_ids TEXT,iam_ids TEXT,name TEXT,timestamp TIMESTAMP,weight FLOAT,session_time INTEGER);");
        db2.execSQL("CREATE TABLE cached_unique_outcome (_id INTEGER PRIMARY KEY,channel_influence_id TEXT,channel_type TEXT,name TEXT);");
        db2.execSQL("CREATE TABLE in_app_message (_id INTEGER PRIMARY KEY,display_quantity INTEGER,last_display INTEGER,message_id TEXT,displayed_in_session INTEGER,click_ids TEXT);");
        for (String str : f36877c) {
            db2.execSQL(str);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(@NotNull SQLiteDatabase db2, int i10, int i11) {
        Intrinsics.checkNotNullParameter(db2, "db");
        S9.a.i("SDK version rolled back! Clearing OneSignal.db as it could be in an unexpected state.", null);
        Cursor cursorRawQuery = db2.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null);
        try {
            ArrayList<String> arrayList = new ArrayList(cursorRawQuery.getCount());
            while (cursorRawQuery.moveToNext()) {
                String string = cursorRawQuery.getString(0);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList.add(string);
            }
            for (String str : arrayList) {
                if (!n.q(str, "sqlite_", false)) {
                    db2.execSQL("DROP TABLE IF EXISTS " + str);
                }
            }
            Unit unit = Unit.f31176a;
            p156jd.c.a(cursorRawQuery, null);
            onCreate(db2);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p156jd.c.a(cursorRawQuery, th);
                throw th2;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(@NotNull SQLiteDatabase db2, int i10, int i11) {
        Intrinsics.checkNotNullParameter(db2, "db");
        S9.a.b("OneSignal Database onUpgrade from: " + i10 + " to: " + i11);
        try {
            l(db2, i10, i11);
        } catch (SQLiteException e10) {
            S9.a.c("Error in upgrade, migration may have already run! Skipping!", e10);
        }
    }
}
