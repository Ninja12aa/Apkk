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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.onesignal.OneSignal;
import com.onesignal.OneSignalDbContract;
import com.onesignal.outcomes.data.OSOutcomeTableProvider;
import com.onesignal.outcomes.data.OutcomesDbContract;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class OneSignalDbHelper extends SQLiteOpenHelper implements OneSignalDb {
    private static final String COMMA_SEP = ",";
    private static final String DATABASE_NAME = "OneSignal.db";
    static final int DATABASE_VERSION = 8;
    private static final int DB_OPEN_RETRY_BACKOFF = 400;
    private static final int DB_OPEN_RETRY_MAX = 5;
    private static final String FLOAT_TYPE = " FLOAT";
    private static final String INTEGER_PRIMARY_KEY_TYPE = " INTEGER PRIMARY KEY";
    private static final String INT_TYPE = " INTEGER";
    protected static final String SQL_CREATE_ENTRIES = "CREATE TABLE notification (_id INTEGER PRIMARY KEY,notification_id TEXT,android_notification_id INTEGER,group_id TEXT,collapse_id TEXT,is_summary INTEGER DEFAULT 0,opened INTEGER DEFAULT 0,dismissed INTEGER DEFAULT 0,title TEXT,message TEXT,full_data TEXT,created_time TIMESTAMP DEFAULT (strftime('%s', 'now')),expire_time TIMESTAMP);";
    private static final String SQL_CREATE_IN_APP_MESSAGE_ENTRIES = "CREATE TABLE in_app_message (_id INTEGER PRIMARY KEY,display_quantity INTEGER,last_display INTEGER,message_id TEXT,displayed_in_session INTEGER,click_ids TEXT);";
    private static final String TEXT_TYPE = " TEXT";
    private static final String TIMESTAMP_TYPE = " TIMESTAMP";
    private static OneSignalDbHelper sInstance;
    private static final Object LOCK = new Object();
    protected static final String[] SQL_INDEX_ENTRIES = {OneSignalDbContract.NotificationTable.INDEX_CREATE_NOTIFICATION_ID, OneSignalDbContract.NotificationTable.INDEX_CREATE_ANDROID_NOTIFICATION_ID, OneSignalDbContract.NotificationTable.INDEX_CREATE_GROUP_ID, OneSignalDbContract.NotificationTable.INDEX_CREATE_COLLAPSE_ID, OneSignalDbContract.NotificationTable.INDEX_CREATE_CREATED_TIME, OneSignalDbContract.NotificationTable.INDEX_CREATE_EXPIRE_TIME};
    private static OSLogger logger = new OSLogWrapper();
    private static OSOutcomeTableProvider outcomeTableProvider = new OSOutcomeTableProvider();

    OneSignalDbHelper(Context context) {
        super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, getDbVersion());
    }

    private static int getDbVersion() {
        return 8;
    }

    public static OneSignalDbHelper getInstance(Context context) {
        if (sInstance == null) {
            synchronized (LOCK) {
                try {
                    if (sInstance == null) {
                        sInstance = new OneSignalDbHelper(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private SQLiteDatabase getSQLiteDatabase() {
        SQLiteDatabase writableDatabase;
        synchronized (LOCK) {
            try {
                try {
                    writableDatabase = getWritableDatabase();
                } finally {
                }
            } catch (SQLiteCantOpenDatabaseException e6) {
                throw e6;
            } catch (SQLiteDatabaseLockedException e7) {
                throw e7;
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
    private SQLiteDatabase getSQLiteDatabaseWithRetries() {
        SQLiteDatabase sQLiteDatabase;
        synchronized (LOCK) {
            Throwable th = null;
            int i6 = 0;
            while (true) {
                try {
                    try {
                        sQLiteDatabase = getSQLiteDatabase();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (SQLiteCantOpenDatabaseException e6) {
                    e = e6;
                    if (th == null) {
                        th = e;
                    }
                    i6++;
                    if (i6 >= 5) {
                        SystemClock.sleep(i6 * DB_OPEN_RETRY_BACKOFF);
                    } else {
                        throw th;
                    }
                } catch (SQLiteDatabaseLockedException e7) {
                    e = e7;
                    if (th == null) {
                    }
                    i6++;
                    if (i6 >= 5) {
                    }
                }
                SystemClock.sleep(i6 * DB_OPEN_RETRY_BACKOFF);
            }
        }
        return sQLiteDatabase;
    }

    private void internalOnUpgrade(SQLiteDatabase sQLiteDatabase, int i6) {
        if (i6 < 2) {
            upgradeToV2(sQLiteDatabase);
        }
        if (i6 < 3) {
            upgradeToV3(sQLiteDatabase);
        }
        if (i6 < 4) {
            upgradeToV4(sQLiteDatabase);
        }
        if (i6 < 5) {
            upgradeToV5(sQLiteDatabase);
        }
        if (i6 == 5) {
            upgradeFromV5ToV6(sQLiteDatabase);
        }
        if (i6 < 7) {
            upgradeToV7(sQLiteDatabase);
        }
        if (i6 < 8) {
            upgradeToV8(sQLiteDatabase);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static StringBuilder recentUninteractedWithNotificationsWhere() {
        long currentTimeMillis = OneSignal.getTime().getCurrentTimeMillis() / 1000;
        StringBuilder sb = new StringBuilder("created_time > " + (currentTimeMillis - 604800) + " AND " + OneSignalDbContract.NotificationTable.COLUMN_NAME_DISMISSED + " = 0 AND " + OneSignalDbContract.NotificationTable.COLUMN_NAME_OPENED + " = 0 AND " + OneSignalDbContract.NotificationTable.COLUMN_NAME_IS_SUMMARY + " = 0");
        if (OneSignal.getRemoteParamController().isRestoreTTLFilterActive()) {
            sb.append(" AND expire_time > " + currentTimeMillis);
        }
        return sb;
    }

    private static void safeExecSQL(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL(str);
        } catch (SQLiteException e6) {
            e6.printStackTrace();
        }
    }

    private static void upgradeFromV5ToV6(SQLiteDatabase sQLiteDatabase) {
        outcomeTableProvider.upgradeOutcomeTableRevision1To2(sQLiteDatabase);
    }

    private static void upgradeToV2(SQLiteDatabase sQLiteDatabase) {
        safeExecSQL(sQLiteDatabase, "ALTER TABLE notification ADD COLUMN collapse_id TEXT;");
        safeExecSQL(sQLiteDatabase, OneSignalDbContract.NotificationTable.INDEX_CREATE_GROUP_ID);
    }

    private static void upgradeToV3(SQLiteDatabase sQLiteDatabase) {
        safeExecSQL(sQLiteDatabase, "ALTER TABLE notification ADD COLUMN expire_time TIMESTAMP;");
        safeExecSQL(sQLiteDatabase, "UPDATE notification SET expire_time = created_time + 259200;");
        safeExecSQL(sQLiteDatabase, OneSignalDbContract.NotificationTable.INDEX_CREATE_EXPIRE_TIME);
    }

    private static void upgradeToV4(SQLiteDatabase sQLiteDatabase) {
        safeExecSQL(sQLiteDatabase, OutcomesDbContract.SQL_CREATE_OUTCOME_ENTRIES_V1);
    }

    private static void upgradeToV5(SQLiteDatabase sQLiteDatabase) {
        safeExecSQL(sQLiteDatabase, OutcomesDbContract.SQL_CREATE_UNIQUE_OUTCOME_ENTRIES_V1);
        upgradeFromV5ToV6(sQLiteDatabase);
    }

    private static void upgradeToV7(SQLiteDatabase sQLiteDatabase) {
        safeExecSQL(sQLiteDatabase, SQL_CREATE_IN_APP_MESSAGE_ENTRIES);
    }

    private void upgradeToV8(SQLiteDatabase sQLiteDatabase) {
        outcomeTableProvider.upgradeOutcomeTableRevision2To3(sQLiteDatabase);
        outcomeTableProvider.upgradeCacheOutcomeTableRevision1To2(sQLiteDatabase);
    }

    @Override // com.onesignal.OneSignalDb
    public void delete(@NonNull String str, @Nullable String str2, @Nullable String[] strArr) {
        OSLogger oSLogger;
        OSLogger oSLogger2;
        synchronized (LOCK) {
            SQLiteDatabase sQLiteDatabaseWithRetries = getSQLiteDatabaseWithRetries();
            try {
                try {
                    try {
                        sQLiteDatabaseWithRetries.beginTransaction();
                        sQLiteDatabaseWithRetries.delete(str, str2, strArr);
                        sQLiteDatabaseWithRetries.setTransactionSuccessful();
                    } finally {
                    }
                } catch (SQLiteException e6) {
                    logger.error("Error deleting on table: " + str + " with whereClause: " + str2 + " and whereArgs: " + strArr, e6);
                    if (sQLiteDatabaseWithRetries != null) {
                        try {
                            sQLiteDatabaseWithRetries.endTransaction();
                        } catch (SQLiteException e7) {
                            e = e7;
                            oSLogger2 = logger;
                            oSLogger2.error("Error closing transaction! ", e);
                        } catch (IllegalStateException e8) {
                            e = e8;
                            oSLogger = logger;
                            oSLogger.error("Error closing transaction! ", e);
                        }
                    }
                }
            } catch (IllegalStateException e9) {
                logger.error("Error under delete transaction under table: " + str + " with whereClause: " + str2 + " and whereArgs: " + strArr, e9);
                if (sQLiteDatabaseWithRetries != null) {
                    try {
                        sQLiteDatabaseWithRetries.endTransaction();
                    } catch (SQLiteException e10) {
                        e = e10;
                        oSLogger2 = logger;
                        oSLogger2.error("Error closing transaction! ", e);
                    } catch (IllegalStateException e11) {
                        e = e11;
                        oSLogger = logger;
                        oSLogger.error("Error closing transaction! ", e);
                    }
                }
            }
            try {
                sQLiteDatabaseWithRetries.endTransaction();
            } catch (SQLiteException e12) {
                e = e12;
                oSLogger2 = logger;
                oSLogger2.error("Error closing transaction! ", e);
            } catch (IllegalStateException e13) {
                e = e13;
                oSLogger = logger;
                oSLogger.error("Error closing transaction! ", e);
            }
        }
    }

    @Override // com.onesignal.OneSignalDb
    public void insert(@NonNull String str, @Nullable String str2, @Nullable ContentValues contentValues) {
        OSLogger oSLogger;
        OSLogger oSLogger2;
        synchronized (LOCK) {
            SQLiteDatabase sQLiteDatabaseWithRetries = getSQLiteDatabaseWithRetries();
            try {
                try {
                    try {
                        sQLiteDatabaseWithRetries.beginTransaction();
                        sQLiteDatabaseWithRetries.insert(str, str2, contentValues);
                        sQLiteDatabaseWithRetries.setTransactionSuccessful();
                    } finally {
                    }
                } catch (SQLiteException e6) {
                    logger.error("Error inserting on table: " + str + " with nullColumnHack: " + str2 + " and values: " + contentValues, e6);
                    if (sQLiteDatabaseWithRetries != null) {
                        try {
                            sQLiteDatabaseWithRetries.endTransaction();
                        } catch (SQLiteException e7) {
                            e = e7;
                            oSLogger2 = logger;
                            oSLogger2.error("Error closing transaction! ", e);
                        } catch (IllegalStateException e8) {
                            e = e8;
                            oSLogger = logger;
                            oSLogger.error("Error closing transaction! ", e);
                        }
                    }
                }
            } catch (IllegalStateException e9) {
                logger.error("Error under inserting transaction under table: " + str + " with nullColumnHack: " + str2 + " and values: " + contentValues, e9);
                if (sQLiteDatabaseWithRetries != null) {
                    try {
                        sQLiteDatabaseWithRetries.endTransaction();
                    } catch (SQLiteException e10) {
                        e = e10;
                        oSLogger2 = logger;
                        oSLogger2.error("Error closing transaction! ", e);
                    } catch (IllegalStateException e11) {
                        e = e11;
                        oSLogger = logger;
                        oSLogger.error("Error closing transaction! ", e);
                    }
                }
            }
            try {
                sQLiteDatabaseWithRetries.endTransaction();
            } catch (SQLiteException e12) {
                e = e12;
                oSLogger2 = logger;
                oSLogger2.error("Error closing transaction! ", e);
            } catch (IllegalStateException e13) {
                e = e13;
                oSLogger = logger;
                oSLogger.error("Error closing transaction! ", e);
            }
        }
    }

    @Override // com.onesignal.OneSignalDb
    public void insertOrThrow(@NonNull String str, @Nullable String str2, @Nullable ContentValues contentValues) {
        OSLogger oSLogger;
        OSLogger oSLogger2;
        synchronized (LOCK) {
            SQLiteDatabase sQLiteDatabaseWithRetries = getSQLiteDatabaseWithRetries();
            try {
                try {
                    try {
                        sQLiteDatabaseWithRetries.beginTransaction();
                        sQLiteDatabaseWithRetries.insertOrThrow(str, str2, contentValues);
                        sQLiteDatabaseWithRetries.setTransactionSuccessful();
                    } finally {
                    }
                } catch (SQLiteException e6) {
                    logger.error("Error inserting or throw on table: " + str + " with nullColumnHack: " + str2 + " and values: " + contentValues, e6);
                    if (sQLiteDatabaseWithRetries != null) {
                        try {
                            sQLiteDatabaseWithRetries.endTransaction();
                        } catch (SQLiteException e7) {
                            e = e7;
                            oSLogger2 = logger;
                            oSLogger2.error("Error closing transaction! ", e);
                        } catch (IllegalStateException e8) {
                            e = e8;
                            oSLogger = logger;
                            oSLogger.error("Error closing transaction! ", e);
                        }
                    }
                }
            } catch (IllegalStateException e9) {
                logger.error("Error under inserting or throw transaction under table: " + str + " with nullColumnHack: " + str2 + " and values: " + contentValues, e9);
                if (sQLiteDatabaseWithRetries != null) {
                    try {
                        sQLiteDatabaseWithRetries.endTransaction();
                    } catch (SQLiteException e10) {
                        e = e10;
                        oSLogger2 = logger;
                        oSLogger2.error("Error closing transaction! ", e);
                    } catch (IllegalStateException e11) {
                        e = e11;
                        oSLogger = logger;
                        oSLogger.error("Error closing transaction! ", e);
                    }
                }
            }
            try {
                sQLiteDatabaseWithRetries.endTransaction();
            } catch (SQLiteException e12) {
                e = e12;
                oSLogger2 = logger;
                oSLogger2.error("Error closing transaction! ", e);
            } catch (IllegalStateException e13) {
                e = e13;
                oSLogger = logger;
                oSLogger.error("Error closing transaction! ", e);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        synchronized (LOCK) {
            try {
                sQLiteDatabase.execSQL(SQL_CREATE_ENTRIES);
                sQLiteDatabase.execSQL(OutcomesDbContract.SQL_CREATE_OUTCOME_ENTRIES_V3);
                sQLiteDatabase.execSQL(OutcomesDbContract.SQL_CREATE_UNIQUE_OUTCOME_ENTRIES_V2);
                sQLiteDatabase.execSQL(SQL_CREATE_IN_APP_MESSAGE_ENTRIES);
                for (String str : SQL_INDEX_ENTRIES) {
                    sQLiteDatabase.execSQL(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
        int i8;
        OneSignal.Log(OneSignal.LOG_LEVEL.WARN, "SDK version rolled back! Clearing OneSignal.db as it could be in an unexpected state.");
        synchronized (LOCK) {
            try {
                Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null);
                try {
                    ArrayList arrayList = new ArrayList(rawQuery.getCount());
                    while (true) {
                        i8 = 0;
                        if (!rawQuery.moveToNext()) {
                            break;
                        } else {
                            arrayList.add(rawQuery.getString(0));
                        }
                    }
                    int size = arrayList.size();
                    while (i8 < size) {
                        Object obj = arrayList.get(i8);
                        i8++;
                        String str = (String) obj;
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
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
        OneSignal.Log(OneSignal.LOG_LEVEL.DEBUG, "OneSignal Database onUpgrade from: " + i6 + " to: " + i7);
        synchronized (LOCK) {
            try {
                internalOnUpgrade(sQLiteDatabase, i6);
            } catch (SQLiteException e6) {
                OneSignal.Log(OneSignal.LOG_LEVEL.ERROR, "Error in upgrade, migration may have already run! Skipping!", e6);
            }
        }
    }

    @Override // com.onesignal.OneSignalDb
    public Cursor query(@NonNull String str, @Nullable String[] strArr, @Nullable String str2, String[] strArr2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        Cursor query;
        synchronized (LOCK) {
            query = getSQLiteDatabaseWithRetries().query(str, strArr, str2, strArr2, str3, str4, str5);
        }
        return query;
    }

    void setOutcomeTableProvider(OSOutcomeTableProvider oSOutcomeTableProvider) {
        outcomeTableProvider = oSOutcomeTableProvider;
    }

    @Override // com.onesignal.OneSignalDb
    public int update(@NonNull String str, @NonNull ContentValues contentValues, @Nullable String str2, @Nullable String[] strArr) {
        OSLogger oSLogger;
        OSLogger oSLogger2;
        int i6 = 0;
        if (contentValues == null || contentValues.toString().isEmpty()) {
            return 0;
        }
        synchronized (LOCK) {
            SQLiteDatabase sQLiteDatabaseWithRetries = getSQLiteDatabaseWithRetries();
            try {
                try {
                    try {
                        sQLiteDatabaseWithRetries.beginTransaction();
                        i6 = sQLiteDatabaseWithRetries.update(str, contentValues, str2, strArr);
                        sQLiteDatabaseWithRetries.setTransactionSuccessful();
                    } finally {
                    }
                } catch (SQLiteException e6) {
                    logger.error("Error updating on table: " + str + " with whereClause: " + str2 + " and whereArgs: " + strArr, e6);
                    if (sQLiteDatabaseWithRetries != null) {
                        try {
                            sQLiteDatabaseWithRetries.endTransaction();
                        } catch (SQLiteException e7) {
                            e = e7;
                            oSLogger2 = logger;
                            oSLogger2.error("Error closing transaction! ", e);
                            return i6;
                        } catch (IllegalStateException e8) {
                            e = e8;
                            oSLogger = logger;
                            oSLogger.error("Error closing transaction! ", e);
                            return i6;
                        }
                    }
                }
            } catch (IllegalStateException e9) {
                logger.error("Error under update transaction under table: " + str + " with whereClause: " + str2 + " and whereArgs: " + strArr, e9);
                if (sQLiteDatabaseWithRetries != null) {
                    try {
                        sQLiteDatabaseWithRetries.endTransaction();
                    } catch (SQLiteException e10) {
                        e = e10;
                        oSLogger2 = logger;
                        oSLogger2.error("Error closing transaction! ", e);
                        return i6;
                    } catch (IllegalStateException e11) {
                        e = e11;
                        oSLogger = logger;
                        oSLogger.error("Error closing transaction! ", e);
                        return i6;
                    }
                }
            }
            try {
                sQLiteDatabaseWithRetries.endTransaction();
            } catch (SQLiteException e12) {
                e = e12;
                oSLogger2 = logger;
                oSLogger2.error("Error closing transaction! ", e);
                return i6;
            } catch (IllegalStateException e13) {
                e = e13;
                oSLogger = logger;
                oSLogger.error("Error closing transaction! ", e);
                return i6;
            }
        }
        return i6;
    }

    @Override // com.onesignal.OneSignalDb
    public Cursor query(@NonNull String str, @Nullable String[] strArr, @Nullable String str2, @Nullable String[] strArr2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        Cursor query;
        synchronized (LOCK) {
            query = getSQLiteDatabaseWithRetries().query(str, strArr, str2, strArr2, str3, str4, str5, str6);
        }
        return query;
    }
}
