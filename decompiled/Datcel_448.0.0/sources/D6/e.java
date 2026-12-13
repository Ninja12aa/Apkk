package D6;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: n, reason: collision with root package name */
    public static Boolean f1533n;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f1534a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1535b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1536c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1537d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f1538e;

    /* renamed from: h, reason: collision with root package name */
    public h f1541h;

    /* renamed from: i, reason: collision with root package name */
    public SQLiteDatabase f1542i;
    public Integer l;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f1539f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f1540g = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    public int f1543j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f1544k = 0;
    public int m = 0;

    public e(Context context, String str, int i9, boolean z8, int i10) {
        this.f1538e = context;
        this.f1535b = str;
        this.f1534a = z8;
        this.f1536c = i9;
        this.f1537d = i10;
    }

    public static HashMap c(Cursor cursor, Integer num) {
        HashMap hashMap = null;
        ArrayList arrayList = null;
        int i9 = 0;
        while (cursor.moveToNext()) {
            if (hashMap == null) {
                arrayList = new ArrayList();
                hashMap = new HashMap();
                i9 = cursor.getColumnCount();
                hashMap.put("columns", Arrays.asList(cursor.getColumnNames()));
                hashMap.put("rows", arrayList);
            }
            ArrayList arrayList2 = new ArrayList(i9);
            for (int i10 = 0; i10 < i9; i10++) {
                int type = cursor.getType(i10);
                arrayList2.add(type != 1 ? type != 2 ? type != 3 ? type != 4 ? null : cursor.getBlob(i10) : cursor.getString(i10) : Double.valueOf(cursor.getDouble(i10)) : Long.valueOf(cursor.getLong(i10)));
            }
            arrayList.add(arrayList2);
            if (num != null && arrayList.size() >= num.intValue()) {
                break;
            }
        }
        return hashMap == null ? new HashMap() : hashMap;
    }

    public final void a() {
        HashMap hashMap = this.f1540g;
        if (!hashMap.isEmpty() && this.f1537d >= 1) {
            Log.d("Sqflite", h() + hashMap.size() + " cursor(s) are left opened");
        }
        this.f1542i.close();
    }

    public final void b(j jVar) {
        try {
            int i9 = jVar.f1560a;
            if (a.a(this.f1537d)) {
                Log.d("Sqflite", h() + "closing cursor " + i9);
            }
            this.f1540g.remove(Integer.valueOf(i9));
            jVar.f1562c.close();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(s8.k kVar) {
        Exception e9;
        Cursor cursor;
        if (g(kVar)) {
            SQLiteCursor sQLiteCursor = 0;
            if (kVar.l()) {
                kVar.b(null);
                return true;
            }
            try {
                try {
                    cursor = this.f1542i.rawQuery("SELECT changes(), last_insert_rowid()", null);
                    if (cursor != null) {
                        try {
                            if (cursor.getCount() > 0 && cursor.moveToFirst()) {
                                int i9 = cursor.getInt(0);
                                int i10 = this.f1537d;
                                if (i9 == 0) {
                                    if (i10 >= 1) {
                                        Log.d("Sqflite", h() + "no changes (id was " + cursor.getLong(1) + ")");
                                    }
                                    kVar.b(null);
                                    cursor.close();
                                    return true;
                                }
                                long j9 = cursor.getLong(1);
                                if (i10 >= 1) {
                                    Log.d("Sqflite", h() + "inserted " + j9);
                                }
                                kVar.b(Long.valueOf(j9));
                                cursor.close();
                                return true;
                            }
                        } catch (Exception e10) {
                            e9 = e10;
                            i(e9, kVar);
                            if (cursor != null) {
                                cursor.close();
                            }
                            return false;
                        }
                    }
                    Log.e("Sqflite", h() + "fail to read changes for Insert");
                    kVar.b(null);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return true;
                } catch (Throwable th) {
                    th = th;
                    sQLiteCursor = "SELECT changes(), last_insert_rowid()";
                    if (sQLiteCursor != 0) {
                        sQLiteCursor.close();
                    }
                    throw th;
                }
            } catch (Exception e11) {
                e9 = e11;
                cursor = null;
            } catch (Throwable th2) {
                th = th2;
                if (sQLiteCursor != 0) {
                }
                throw th;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [D6.p, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v0, types: [s8.k] */
    public final boolean e(s8.k kVar) {
        Integer num = (Integer) kVar.i("cursorPageSize");
        String str = (String) kVar.i("sql");
        final ?? pVar = new p(str, (List) kVar.i("arguments"));
        if (this.f1537d >= 1) {
            Log.d("Sqflite", h() + pVar);
        }
        j jVar = null;
        try {
            try {
                pVar = this.f1542i.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: D6.c
                    @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
                    public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str2, SQLiteQuery sQLiteQuery) {
                        List list = p.this.f1597b;
                        if (list != null) {
                            int size = list.size();
                            int i9 = 0;
                            while (i9 < size) {
                                Object a2 = p.a(list.get(i9));
                                int i10 = i9 + 1;
                                if (a2 == null) {
                                    sQLiteQuery.bindNull(i10);
                                } else if (a2 instanceof byte[]) {
                                    sQLiteQuery.bindBlob(i10, (byte[]) a2);
                                } else if (a2 instanceof Double) {
                                    sQLiteQuery.bindDouble(i10, ((Double) a2).doubleValue());
                                } else if (a2 instanceof Integer) {
                                    sQLiteQuery.bindLong(i10, ((Integer) a2).intValue());
                                } else if (a2 instanceof Long) {
                                    sQLiteQuery.bindLong(i10, ((Long) a2).longValue());
                                } else if (a2 instanceof String) {
                                    sQLiteQuery.bindString(i10, (String) a2);
                                } else {
                                    if (!(a2 instanceof Boolean)) {
                                        throw new IllegalArgumentException("Could not bind " + a2 + " from index " + i9 + ": Supported types are null, byte[], double, long, boolean and String");
                                    }
                                    sQLiteQuery.bindLong(i10, ((Boolean) a2).booleanValue() ? 1L : 0L);
                                }
                                i9 = i10;
                            }
                        }
                        return new SQLiteCursor(sQLiteCursorDriver, str2, sQLiteQuery);
                    }
                }, str, a.f1528a, null);
                try {
                    HashMap c3 = c(pVar, num);
                    if (num != null && !pVar.isLast() && !pVar.isAfterLast()) {
                        int i9 = this.m + 1;
                        this.m = i9;
                        c3.put("cursorId", Integer.valueOf(i9));
                        j jVar2 = new j(i9, num.intValue(), pVar);
                        try {
                            this.f1540g.put(Integer.valueOf(i9), jVar2);
                            jVar = jVar2;
                        } catch (Exception e9) {
                            e = e9;
                            jVar = jVar2;
                            i(e, kVar);
                            if (jVar != null) {
                                b(jVar);
                            }
                            if (jVar != null || pVar == 0) {
                                return false;
                            }
                            pVar.close();
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            jVar = jVar2;
                            if (jVar == null && pVar != 0) {
                                pVar.close();
                            }
                            throw th;
                        }
                    }
                    kVar.b(c3);
                    if (jVar == null) {
                        pVar.close();
                    }
                    return true;
                } catch (Exception e10) {
                    e = e10;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e11) {
            e = e11;
            pVar = 0;
        } catch (Throwable th3) {
            th = th3;
            pVar = 0;
        }
    }

    public final boolean f(s8.k kVar) {
        if (g(kVar)) {
            Cursor cursor = null;
            try {
                if (kVar.l()) {
                    kVar.b(null);
                    return true;
                }
                try {
                    Cursor rawQuery = this.f1542i.rawQuery("SELECT changes()", null);
                    if (rawQuery != null) {
                        try {
                            if (rawQuery.getCount() > 0 && rawQuery.moveToFirst()) {
                                int i9 = rawQuery.getInt(0);
                                if (this.f1537d >= 1) {
                                    Log.d("Sqflite", h() + "changed " + i9);
                                }
                                kVar.b(Integer.valueOf(i9));
                                rawQuery.close();
                                return true;
                            }
                        } catch (Exception e9) {
                            e = e9;
                            cursor = rawQuery;
                            i(e, kVar);
                            if (cursor != null) {
                                cursor.close();
                            }
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            cursor = rawQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                    Log.e("Sqflite", h() + "fail to read changes for Update/Delete");
                    kVar.b(null);
                    if (rawQuery != null) {
                        rawQuery.close();
                    }
                    return true;
                } catch (Exception e10) {
                    e = e10;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return false;
    }

    public final boolean g(s8.k kVar) {
        String str = (String) kVar.i("sql");
        p pVar = new p(str, (List) kVar.i("arguments"));
        if (this.f1537d >= 1) {
            Log.d("Sqflite", h() + pVar);
        }
        Object i9 = kVar.i("inTransaction");
        Boolean bool = i9 instanceof Boolean ? (Boolean) i9 : null;
        try {
            SQLiteDatabase sQLiteDatabase = this.f1542i;
            ArrayList arrayList = new ArrayList();
            List list = pVar.f1597b;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(p.a(it.next()));
                }
            }
            sQLiteDatabase.execSQL(str, arrayList.toArray(new Object[0]));
            synchronized (this) {
                try {
                    if (Boolean.TRUE.equals(bool)) {
                        this.f1543j++;
                    } else if (Boolean.FALSE.equals(bool)) {
                        this.f1543j--;
                    }
                } finally {
                }
            }
            return true;
        } catch (Exception e9) {
            i(e9, kVar);
            return false;
        }
    }

    public final String h() {
        StringBuilder sb = new StringBuilder("[");
        Thread currentThread = Thread.currentThread();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f1536c);
        sb2.append(",");
        sb2.append(currentThread.getName());
        sb2.append("(");
        sb2.append(Build.VERSION.SDK_INT >= 36 ? currentThread.threadId() : currentThread.getId());
        sb2.append(")");
        sb.append(sb2.toString());
        sb.append("] ");
        return sb.toString();
    }

    public final void i(Exception exc, s8.k kVar) {
        if (exc instanceof SQLiteCantOpenDatabaseException) {
            kVar.c("open_failed " + this.f1535b, null);
            return;
        }
        if (exc instanceof SQLException) {
            String message = exc.getMessage();
            String str = (String) kVar.i("sql");
            Collection collection = (List) kVar.i("arguments");
            if (collection == null) {
                collection = new ArrayList();
            }
            HashMap hashMap = new HashMap();
            hashMap.put("sql", str);
            hashMap.put("arguments", collection);
            kVar.c(message, hashMap);
            return;
        }
        String message2 = exc.getMessage();
        String str2 = (String) kVar.i("sql");
        Collection collection2 = (List) kVar.i("arguments");
        if (collection2 == null) {
            collection2 = new ArrayList();
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("sql", str2);
        hashMap2.put("arguments", collection2);
        kVar.c(message2, hashMap2);
    }

    public final synchronized boolean j() {
        return this.f1543j > 0;
    }

    public final void k() {
        ApplicationInfo applicationInfo;
        PackageManager.ApplicationInfoFlags of;
        if (f1533n == null) {
            Context context = this.f1538e;
            boolean z8 = false;
            try {
                String packageName = context.getPackageName();
                if (Build.VERSION.SDK_INT >= 33) {
                    PackageManager packageManager = context.getPackageManager();
                    of = PackageManager.ApplicationInfoFlags.of(128L);
                    applicationInfo = packageManager.getApplicationInfo(packageName, of);
                } else {
                    applicationInfo = context.getPackageManager().getApplicationInfo(packageName, 128);
                }
                if (applicationInfo.metaData.getBoolean("com.tekartik.sqflite.wal_enabled", false)) {
                    z8 = true;
                }
            } catch (Exception e9) {
                e9.printStackTrace();
            }
            f1533n = Boolean.valueOf(z8);
            if (z8 && a.a(this.f1537d)) {
                Log.d("Sqflite", h() + "[sqflite] WAL enabled");
            }
        }
        this.f1542i = SQLiteDatabase.openDatabase(this.f1535b, null, f1533n.booleanValue() ? 805306368 : 268435456);
    }

    public final void l(E6.c cVar, Runnable runnable) {
        Integer num = (Integer) cVar.i("transactionId");
        Integer num2 = this.l;
        if (num2 == null) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.f1539f;
        if (num == null || !(num.equals(num2) || num.intValue() == -1)) {
            arrayList.add(new E6.e(runnable));
            return;
        }
        runnable.run();
        if (this.l != null || arrayList.isEmpty()) {
            return;
        }
        this.f1541h.c(this, new A6.m(this, 7));
    }
}
