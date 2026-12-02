package M4;

import O2.AbstractC0176c1;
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
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: n, reason: collision with root package name */
    public static Boolean f2123n;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f2124a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2125b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2126c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2127d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f2128e;

    /* renamed from: h, reason: collision with root package name */
    public h f2131h;

    /* renamed from: i, reason: collision with root package name */
    public SQLiteDatabase f2132i;

    /* renamed from: l, reason: collision with root package name */
    public Integer f2134l;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f2129f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f2130g = new HashMap();
    public int j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f2133k = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f2135m = 0;

    public e(Context context, String str, int i6, boolean z3, int i7) {
        this.f2128e = context;
        this.f2125b = str;
        this.f2124a = z3;
        this.f2126c = i6;
        this.f2127d = i7;
    }

    public static HashMap c(Cursor cursor, Integer num) {
        Object valueOf;
        HashMap hashMap = null;
        ArrayList arrayList = null;
        int i6 = 0;
        while (cursor.moveToNext()) {
            if (hashMap == null) {
                arrayList = new ArrayList();
                hashMap = new HashMap();
                i6 = cursor.getColumnCount();
                hashMap.put("columns", Arrays.asList(cursor.getColumnNames()));
                hashMap.put("rows", arrayList);
            }
            ArrayList arrayList2 = new ArrayList(i6);
            for (int i7 = 0; i7 < i6; i7++) {
                int type = cursor.getType(i7);
                if (type != 1) {
                    if (type != 2) {
                        if (type != 3) {
                            if (type != 4) {
                                valueOf = null;
                            } else {
                                valueOf = cursor.getBlob(i7);
                            }
                        } else {
                            valueOf = cursor.getString(i7);
                        }
                    } else {
                        valueOf = Double.valueOf(cursor.getDouble(i7));
                    }
                } else {
                    valueOf = Long.valueOf(cursor.getLong(i7));
                }
                arrayList2.add(valueOf);
            }
            arrayList.add(arrayList2);
            if (num != null && arrayList.size() >= num.intValue()) {
                break;
            }
        }
        if (hashMap == null) {
            return new HashMap();
        }
        return hashMap;
    }

    public final void a() {
        HashMap hashMap = this.f2130g;
        if (!hashMap.isEmpty() && this.f2127d >= 1) {
            Log.d("Sqflite", h() + hashMap.size() + " cursor(s) are left opened");
        }
        this.f2132i.close();
    }

    public final void b(k kVar) {
        try {
            int i6 = kVar.f2154a;
            if (a.a(this.f2127d)) {
                Log.d("Sqflite", h() + "closing cursor " + i6);
            }
            this.f2130g.remove(Integer.valueOf(i6));
            kVar.f2156c.close();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(AbstractC0176c1 abstractC0176c1) {
        Exception e5;
        Cursor cursor;
        if (g(abstractC0176c1)) {
            SQLiteCursor sQLiteCursor = 0;
            if (abstractC0176c1.e()) {
                abstractC0176c1.a(null);
                return true;
            }
            try {
                try {
                    cursor = this.f2132i.rawQuery("SELECT changes(), last_insert_rowid()", null);
                    if (cursor != null) {
                        try {
                            if (cursor.getCount() > 0 && cursor.moveToFirst()) {
                                int i6 = cursor.getInt(0);
                                int i7 = this.f2127d;
                                if (i6 == 0) {
                                    if (i7 >= 1) {
                                        Log.d("Sqflite", h() + "no changes (id was " + cursor.getLong(1) + ")");
                                    }
                                    abstractC0176c1.a(null);
                                    cursor.close();
                                    return true;
                                }
                                long j = cursor.getLong(1);
                                if (i7 >= 1) {
                                    Log.d("Sqflite", h() + "inserted " + j);
                                }
                                abstractC0176c1.a(Long.valueOf(j));
                                cursor.close();
                                return true;
                            }
                        } catch (Exception e6) {
                            e5 = e6;
                            i(e5, abstractC0176c1);
                            if (cursor != null) {
                                cursor.close();
                            }
                            return false;
                        }
                    }
                    Log.e("Sqflite", h() + "fail to read changes for Insert");
                    abstractC0176c1.a(null);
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
            } catch (Exception e7) {
                e5 = e7;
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
    /* JADX WARN: Type inference failed for: r1v0, types: [M4.q, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v0, types: [O2.c1] */
    public final boolean e(AbstractC0176c1 abstractC0176c1) {
        Integer num = (Integer) abstractC0176c1.b("cursorPageSize");
        String str = (String) abstractC0176c1.b("sql");
        final ?? qVar = new q(str, (List) abstractC0176c1.b("arguments"));
        if (this.f2127d >= 1) {
            Log.d("Sqflite", h() + qVar);
        }
        k kVar = null;
        try {
            try {
                qVar = this.f2132i.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: M4.c
                    @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
                    public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str2, SQLiteQuery sQLiteQuery) {
                        long j;
                        List list = q.this.f2189b;
                        if (list != null) {
                            int size = list.size();
                            int i6 = 0;
                            while (i6 < size) {
                                Object a6 = q.a(list.get(i6));
                                int i7 = i6 + 1;
                                if (a6 == null) {
                                    sQLiteQuery.bindNull(i7);
                                } else if (a6 instanceof byte[]) {
                                    sQLiteQuery.bindBlob(i7, (byte[]) a6);
                                } else if (a6 instanceof Double) {
                                    sQLiteQuery.bindDouble(i7, ((Double) a6).doubleValue());
                                } else if (a6 instanceof Integer) {
                                    sQLiteQuery.bindLong(i7, ((Integer) a6).intValue());
                                } else if (a6 instanceof Long) {
                                    sQLiteQuery.bindLong(i7, ((Long) a6).longValue());
                                } else if (a6 instanceof String) {
                                    sQLiteQuery.bindString(i7, (String) a6);
                                } else if (a6 instanceof Boolean) {
                                    if (((Boolean) a6).booleanValue()) {
                                        j = 1;
                                    } else {
                                        j = 0;
                                    }
                                    sQLiteQuery.bindLong(i7, j);
                                } else {
                                    throw new IllegalArgumentException("Could not bind " + a6 + " from index " + i6 + ": Supported types are null, byte[], double, long, boolean and String");
                                }
                                i6 = i7;
                            }
                        }
                        return new SQLiteCursor(sQLiteCursorDriver, str2, sQLiteQuery);
                    }
                }, str, a.f2118a, null);
                try {
                    HashMap c6 = c(qVar, num);
                    if (num != null && !qVar.isLast() && !qVar.isAfterLast()) {
                        int i6 = this.f2135m + 1;
                        this.f2135m = i6;
                        c6.put("cursorId", Integer.valueOf(i6));
                        k kVar2 = new k(i6, num.intValue(), qVar);
                        try {
                            this.f2130g.put(Integer.valueOf(i6), kVar2);
                            kVar = kVar2;
                        } catch (Exception e5) {
                            e = e5;
                            kVar = kVar2;
                            i(e, abstractC0176c1);
                            if (kVar != null) {
                                b(kVar);
                            }
                            if (kVar == null && qVar != 0) {
                                qVar.close();
                                return false;
                            }
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            kVar = kVar2;
                            if (kVar == null && qVar != 0) {
                                qVar.close();
                            }
                            throw th;
                        }
                    }
                    abstractC0176c1.a(c6);
                    if (kVar == null) {
                        qVar.close();
                    }
                    return true;
                } catch (Exception e6) {
                    e = e6;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e7) {
            e = e7;
            qVar = 0;
        } catch (Throwable th3) {
            th = th3;
            qVar = 0;
        }
    }

    public final boolean f(AbstractC0176c1 abstractC0176c1) {
        if (g(abstractC0176c1)) {
            Cursor cursor = null;
            try {
                if (abstractC0176c1.e()) {
                    abstractC0176c1.a(null);
                    return true;
                }
                try {
                    Cursor rawQuery = this.f2132i.rawQuery("SELECT changes()", null);
                    if (rawQuery != null) {
                        try {
                            if (rawQuery.getCount() > 0 && rawQuery.moveToFirst()) {
                                int i6 = rawQuery.getInt(0);
                                if (this.f2127d >= 1) {
                                    Log.d("Sqflite", h() + "changed " + i6);
                                }
                                abstractC0176c1.a(Integer.valueOf(i6));
                                rawQuery.close();
                                return true;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            cursor = rawQuery;
                            i(e, abstractC0176c1);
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
                    abstractC0176c1.a(null);
                    if (rawQuery != null) {
                        rawQuery.close();
                    }
                    return true;
                } catch (Exception e6) {
                    e = e6;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return false;
    }

    public final boolean g(AbstractC0176c1 abstractC0176c1) {
        Boolean bool;
        String str = (String) abstractC0176c1.b("sql");
        q qVar = new q(str, (List) abstractC0176c1.b("arguments"));
        if (this.f2127d >= 1) {
            Log.d("Sqflite", h() + qVar);
        }
        Object b6 = abstractC0176c1.b("inTransaction");
        if (b6 instanceof Boolean) {
            bool = (Boolean) b6;
        } else {
            bool = null;
        }
        try {
            SQLiteDatabase sQLiteDatabase = this.f2132i;
            List list = qVar.f2189b;
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(q.a(it.next()));
                }
            }
            sQLiteDatabase.execSQL(str, arrayList.toArray(new Object[0]));
            synchronized (this) {
                try {
                    if (Boolean.TRUE.equals(bool)) {
                        this.j++;
                    } else if (Boolean.FALSE.equals(bool)) {
                        this.j--;
                    }
                } finally {
                }
            }
            return true;
        } catch (Exception e5) {
            i(e5, abstractC0176c1);
            return false;
        }
    }

    public final String h() {
        StringBuilder sb = new StringBuilder("[");
        Thread currentThread = Thread.currentThread();
        sb.append(this.f2126c + "," + currentThread.getName() + "(" + r.a(currentThread) + ")");
        sb.append("] ");
        return sb.toString();
    }

    public final void i(Exception exc, AbstractC0176c1 abstractC0176c1) {
        if (exc instanceof SQLiteCantOpenDatabaseException) {
            abstractC0176c1.c("open_failed " + this.f2125b, null);
            return;
        }
        if (exc instanceof SQLException) {
            String message = exc.getMessage();
            String str = (String) abstractC0176c1.b("sql");
            Collection collection = (List) abstractC0176c1.b("arguments");
            if (collection == null) {
                collection = new ArrayList();
            }
            HashMap hashMap = new HashMap();
            hashMap.put("sql", str);
            hashMap.put("arguments", collection);
            abstractC0176c1.c(message, hashMap);
            return;
        }
        String message2 = exc.getMessage();
        String str2 = (String) abstractC0176c1.b("sql");
        Collection collection2 = (List) abstractC0176c1.b("arguments");
        if (collection2 == null) {
            collection2 = new ArrayList();
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("sql", str2);
        hashMap2.put("arguments", collection2);
        abstractC0176c1.c(message2, hashMap2);
    }

    public final synchronized boolean j() {
        boolean z3;
        if (this.j > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        return z3;
    }

    public final void k() {
        int i6;
        ApplicationInfo applicationInfo;
        if (f2123n == null) {
            Context context = this.f2128e;
            boolean z3 = false;
            try {
                String packageName = context.getPackageName();
                if (Build.VERSION.SDK_INT >= 33) {
                    applicationInfo = context.getPackageManager().getApplicationInfo(packageName, PackageManager.ApplicationInfoFlags.of(128L));
                } else {
                    applicationInfo = context.getPackageManager().getApplicationInfo(packageName, RecognitionOptions.ITF);
                }
                if (applicationInfo.metaData.getBoolean("com.tekartik.sqflite.wal_enabled", false)) {
                    z3 = true;
                }
            } catch (Exception e5) {
                e5.printStackTrace();
            }
            f2123n = Boolean.valueOf(z3);
            if (z3 && a.a(this.f2127d)) {
                Log.d("Sqflite", h() + "[sqflite] WAL enabled");
            }
        }
        if (f2123n.booleanValue()) {
            i6 = 805306368;
        } else {
            i6 = 268435456;
        }
        this.f2132i = SQLiteDatabase.openDatabase(this.f2125b, null, i6);
    }

    public final void l(N4.c cVar, Runnable runnable) {
        Integer num = (Integer) cVar.b("transactionId");
        Integer num2 = this.f2134l;
        if (num2 == null) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.f2129f;
        if (num != null && (num.equals(num2) || num.intValue() == -1)) {
            runnable.run();
            if (this.f2134l == null && !arrayList.isEmpty()) {
                this.f2131h.c(this, new A.d(16, this));
                return;
            }
            return;
        }
        arrayList.add(new N4.e(runnable));
    }
}
