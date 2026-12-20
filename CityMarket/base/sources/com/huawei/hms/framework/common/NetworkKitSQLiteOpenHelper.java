package com.huawei.hms.framework.common;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class NetworkKitSQLiteOpenHelper extends SQLiteOpenHelper {
    public static final int DB_VERSION = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f22881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile NetworkKitSQLiteOpenHelper f22882c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<String, SQLiteDatabase> f22883a;

    static {
        if (ContextHolder.getKitContext() != null) {
            f22881b = "networkkit_dynamic.db";
        }
    }

    private NetworkKitSQLiteOpenHelper(Context context, String str, int i10) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i10);
        this.f22883a = new ConcurrentHashMap<>();
    }

    public static NetworkKitSQLiteOpenHelper getInstance() {
        if (f22882c == null) {
            synchronized (NetworkKitSQLiteOpenHelper.class) {
                try {
                    if (f22882c == null) {
                        f22882c = new NetworkKitSQLiteOpenHelper(ContextHolder.getAppContext().createDeviceProtectedStorageContext(), f22881b, 1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f22882c;
    }

    public void deleteDbByName(String str) {
        Logger.d("PLSQLiteOpenHelper", "close old db from oldDbMaps, dbname = " + str);
        ConcurrentHashMap<String, SQLiteDatabase> concurrentHashMap = this.f22883a;
        SQLiteDatabase sQLiteDatabase = concurrentHashMap.get(str);
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
            concurrentHashMap.remove(str);
        }
    }

    public boolean deleteDbFile() {
        return deleteDbFileByPath(getNetworkKitReadableDatabase().getPath());
    }

    public boolean deleteDbFileByPath(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.delete();
        }
        Logger.i("PLSQLiteOpenHelper", "db is not exists");
        return false;
    }

    public boolean deleteUnusedDbFile() {
        String str = f22881b;
        return deleteDbFileByPath(getNetworkKitReadableDatabase().getPath().replace(str, str.equals("networkkit_dynamic.db") ? "networkkit.db" : "networkkit_dynamic.db"));
    }

    public SQLiteDatabase getDbByName(String str) {
        ConcurrentHashMap<String, SQLiteDatabase> concurrentHashMap = this.f22883a;
        SQLiteDatabase sQLiteDatabase = concurrentHashMap.get(str);
        if (sQLiteDatabase != null) {
            Logger.d("PLSQLiteOpenHelper", "get old db from oldDbMaps, dbname = " + str);
            return sQLiteDatabase;
        }
        SQLiteDatabase networkKitReadableDatabase = getNetworkKitReadableDatabase();
        if (networkKitReadableDatabase == null) {
            return networkKitReadableDatabase;
        }
        String strReplace = networkKitReadableDatabase.getPath().replace(f22881b, str);
        if (!new File(strReplace).exists()) {
            Logger.i("PLSQLiteOpenHelper", "old db is not exists");
            return networkKitReadableDatabase;
        }
        SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(strReplace, null, 0);
        concurrentHashMap.put(str, sQLiteDatabaseOpenDatabase);
        Logger.d("PLSQLiteOpenHelper", "create and put old db to oldDbMaps, dbname = " + str);
        return sQLiteDatabaseOpenDatabase;
    }

    public String getDbName() {
        return f22881b;
    }

    public String getDbNameSuffix() {
        return "-journal";
    }

    public SQLiteDatabase getNetworkKitReadableDatabase() {
        SQLiteDatabase readableDatabase;
        try {
            readableDatabase = getReadableDatabase();
        } catch (Throwable th) {
            Logger.e("PLSQLiteOpenHelper", "getReadableDatabase db error:" + th.getMessage());
            readableDatabase = null;
        }
        if (readableDatabase == null) {
            Logger.e("PLSQLiteOpenHelper", "getReadableDatabase db is null");
        }
        return readableDatabase;
    }

    public SQLiteDatabase getNetworkKitWritableDatabase() {
        SQLiteDatabase writableDatabase;
        try {
            writableDatabase = getWritableDatabase();
        } catch (Throwable th) {
            Logger.e("PLSQLiteOpenHelper", "getWritableDatabase db error:" + th.getMessage());
            writableDatabase = null;
        }
        if (writableDatabase == null) {
            Logger.e("PLSQLiteOpenHelper", "getWritableDatabase db is null");
        }
        return writableDatabase;
    }

    public SQLiteDatabase getNetworkkitUnusedDbDB() {
        return getDbByName(f22881b.equals("networkkit_dynamic.db") ? "networkkit.db" : "networkkit_dynamic.db");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }
}
