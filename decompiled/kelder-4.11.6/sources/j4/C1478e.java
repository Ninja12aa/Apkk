package j4;

import X2.AbstractC0358y4;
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
import android.database.sqlite.SQLiteStatement;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import k4.C1507c;
import k4.C1509e;

/* renamed from: j4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1478e {

    /* renamed from: n, reason: collision with root package name */
    public static Boolean f10291n;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f10292a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10293b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10294c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10295d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f10296e;

    /* renamed from: h, reason: collision with root package name */
    public h f10299h;

    /* renamed from: i, reason: collision with root package name */
    public SQLiteDatabase f10300i;

    /* renamed from: l, reason: collision with root package name */
    public Integer f10302l;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f10297f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f10298g = new HashMap();
    public int j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f10301k = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f10303m = 0;

    public C1478e(Context context, String str, int i5, boolean z2, int i6) {
        this.f10296e = context;
        this.f10293b = str;
        this.f10292a = z2;
        this.f10294c = i5;
        this.f10295d = i6;
    }

    public static void a(SQLiteStatement sQLiteStatement, Object[] objArr) {
        int i5 = 0;
        while (i5 < objArr.length) {
            Object obj = objArr[i5];
            i5++;
            if (obj == null) {
                sQLiteStatement.bindNull(i5);
            } else if (obj instanceof byte[]) {
                sQLiteStatement.bindBlob(i5, (byte[]) obj);
            } else if ((obj instanceof Double) || (obj instanceof Float)) {
                sQLiteStatement.bindDouble(i5, ((Number) obj).doubleValue());
            } else if (obj instanceof Number) {
                sQLiteStatement.bindLong(i5, ((Number) obj).longValue());
            } else if (obj instanceof Boolean) {
                sQLiteStatement.bindLong(i5, ((Boolean) obj).booleanValue() ? 1L : 0L);
            } else {
                sQLiteStatement.bindString(i5, obj.toString());
            }
        }
    }

    public static HashMap d(Cursor cursor, Integer num) {
        HashMap hashMap = null;
        ArrayList arrayList = null;
        int i5 = 0;
        while (cursor.moveToNext()) {
            if (hashMap == null) {
                arrayList = new ArrayList();
                hashMap = new HashMap();
                i5 = cursor.getColumnCount();
                hashMap.put("columns", Arrays.asList(cursor.getColumnNames()));
                hashMap.put("rows", arrayList);
            }
            ArrayList arrayList2 = new ArrayList(i5);
            for (int i6 = 0; i6 < i5; i6++) {
                int type = cursor.getType(i6);
                arrayList2.add(type != 1 ? type != 2 ? type != 3 ? type != 4 ? null : cursor.getBlob(i6) : cursor.getString(i6) : Double.valueOf(cursor.getDouble(i6)) : Long.valueOf(cursor.getLong(i6)));
            }
            arrayList.add(arrayList2);
            if (num != null && arrayList.size() >= num.intValue()) {
                break;
            }
        }
        return hashMap == null ? new HashMap() : hashMap;
    }

    public final void b() {
        HashMap hashMap = this.f10298g;
        if (!hashMap.isEmpty() && this.f10295d >= 1) {
            Log.d("Sqflite", i() + hashMap.size() + " cursor(s) are left opened");
        }
        this.f10300i.close();
    }

    public final void c(j jVar) {
        try {
            int i5 = jVar.f10319a;
            if (AbstractC1474a.a(this.f10295d)) {
                Log.d("Sqflite", i() + "closing cursor " + i5);
            }
            this.f10298g.remove(Integer.valueOf(i5));
            jVar.f10321c.close();
        } catch (Exception unused) {
        }
    }

    public final boolean e(AbstractC0358y4 abstractC0358y4) {
        p f6 = abstractC0358y4.f();
        if (this.f10295d >= 1) {
            Log.d("Sqflite", i() + f6);
        }
        try {
            SQLiteStatement compileStatement = this.f10300i.compileStatement(f6.f10353a);
            a(compileStatement, f6.a());
            long executeInsert = compileStatement.executeInsert();
            if (abstractC0358y4.c()) {
                abstractC0358y4.e(null);
                return true;
            }
            abstractC0358y4.e(Long.valueOf(executeInsert));
            return true;
        } catch (Exception e6) {
            j(e6, abstractC0358y4);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [j4.p, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X2.y4] */
    public final boolean f(AbstractC0358y4 abstractC0358y4) {
        Integer num = (Integer) abstractC0358y4.a("cursorPageSize");
        final ?? f6 = abstractC0358y4.f();
        if (this.f10295d >= 1) {
            Log.d("Sqflite", i() + f6);
        }
        j jVar = null;
        try {
            try {
                f6 = this.f10300i.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: j4.c
                    @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
                    public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                        List list = p.this.f10354b;
                        if (list != null) {
                            int size = list.size();
                            int i5 = 0;
                            while (i5 < size) {
                                Object b2 = p.b(list.get(i5));
                                int i6 = i5 + 1;
                                if (b2 == null) {
                                    sQLiteQuery.bindNull(i6);
                                } else if (b2 instanceof byte[]) {
                                    sQLiteQuery.bindBlob(i6, (byte[]) b2);
                                } else if (b2 instanceof Double) {
                                    sQLiteQuery.bindDouble(i6, ((Double) b2).doubleValue());
                                } else if (b2 instanceof Integer) {
                                    sQLiteQuery.bindLong(i6, ((Integer) b2).intValue());
                                } else if (b2 instanceof Long) {
                                    sQLiteQuery.bindLong(i6, ((Long) b2).longValue());
                                } else if (b2 instanceof String) {
                                    sQLiteQuery.bindString(i6, (String) b2);
                                } else {
                                    if (!(b2 instanceof Boolean)) {
                                        throw new IllegalArgumentException("Could not bind " + b2 + " from index " + i5 + ": Supported types are null, byte[], double, long, boolean and String");
                                    }
                                    sQLiteQuery.bindLong(i6, ((Boolean) b2).booleanValue() ? 1L : 0L);
                                }
                                i5 = i6;
                            }
                        }
                        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
                    }
                }, f6.f10353a, AbstractC1474a.f10286a, null);
                try {
                    HashMap d4 = d(f6, num);
                    if (num != null && !f6.isLast() && !f6.isAfterLast()) {
                        int i5 = this.f10303m + 1;
                        this.f10303m = i5;
                        d4.put("cursorId", Integer.valueOf(i5));
                        j jVar2 = new j(i5, num.intValue(), f6);
                        try {
                            this.f10298g.put(Integer.valueOf(i5), jVar2);
                            jVar = jVar2;
                        } catch (Exception e6) {
                            e = e6;
                            jVar = jVar2;
                            j(e, abstractC0358y4);
                            if (jVar != null) {
                                c(jVar);
                            }
                            if (jVar != null || f6 == 0) {
                                return false;
                            }
                            f6.close();
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            jVar = jVar2;
                            if (jVar == null && f6 != 0) {
                                f6.close();
                            }
                            throw th;
                        }
                    }
                    abstractC0358y4.e(d4);
                    if (jVar == null) {
                        f6.close();
                    }
                    return true;
                } catch (Exception e7) {
                    e = e7;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e8) {
            e = e8;
            f6 = 0;
        } catch (Throwable th3) {
            th = th3;
            f6 = 0;
        }
    }

    public final boolean g(AbstractC0358y4 abstractC0358y4) {
        p f6 = abstractC0358y4.f();
        if (this.f10295d >= 1) {
            Log.d("Sqflite", i() + f6);
        }
        try {
            SQLiteStatement compileStatement = this.f10300i.compileStatement(f6.f10353a);
            a(compileStatement, f6.a());
            int executeUpdateDelete = compileStatement.executeUpdateDelete();
            if (abstractC0358y4.c()) {
                abstractC0358y4.e(null);
                return true;
            }
            abstractC0358y4.e(Integer.valueOf(executeUpdateDelete));
            return true;
        } catch (Exception e6) {
            j(e6, abstractC0358y4);
            return false;
        }
    }

    public final boolean h(AbstractC0358y4 abstractC0358y4) {
        p f6 = abstractC0358y4.f();
        if (this.f10295d >= 1) {
            Log.d("Sqflite", i() + f6);
        }
        Object a3 = abstractC0358y4.a("inTransaction");
        Boolean bool = a3 instanceof Boolean ? (Boolean) a3 : null;
        try {
            this.f10300i.execSQL(f6.f10353a, f6.a());
            synchronized (this) {
                try {
                    if (Boolean.TRUE.equals(bool)) {
                        this.j++;
                    } else if (Boolean.FALSE.equals(bool)) {
                        this.j--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        } catch (Exception e6) {
            j(e6, abstractC0358y4);
            return false;
        }
    }

    public final String i() {
        StringBuilder sb = new StringBuilder("[");
        Thread currentThread = Thread.currentThread();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f10294c);
        sb2.append(",");
        sb2.append(currentThread.getName());
        sb2.append("(");
        sb2.append(Build.VERSION.SDK_INT >= 36 ? currentThread.threadId() : currentThread.getId());
        sb2.append(")");
        sb.append(sb2.toString());
        sb.append("] ");
        return sb.toString();
    }

    public final void j(Exception exc, AbstractC0358y4 abstractC0358y4) {
        if (exc instanceof SQLiteCantOpenDatabaseException) {
            abstractC0358y4.i("open_failed " + this.f10293b, null);
        } else {
            if (exc instanceof SQLException) {
                String message = exc.getMessage();
                p f6 = abstractC0358y4.f();
                HashMap hashMap = new HashMap();
                hashMap.put("sql", f6.f10353a);
                hashMap.put("arguments", f6.f10354b);
                abstractC0358y4.i(message, hashMap);
                return;
            }
            String message2 = exc.getMessage();
            p f7 = abstractC0358y4.f();
            HashMap hashMap2 = new HashMap();
            hashMap2.put("sql", f7.f10353a);
            hashMap2.put("arguments", f7.f10354b);
            abstractC0358y4.i(message2, hashMap2);
        }
    }

    public final synchronized boolean k() {
        return this.j > 0;
    }

    public final void l() {
        ApplicationInfo applicationInfo;
        PackageManager.ApplicationInfoFlags of;
        if (f10291n == null) {
            Context context = this.f10296e;
            boolean z2 = false;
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
                    z2 = true;
                }
            } catch (Exception e6) {
                e6.printStackTrace();
            }
            f10291n = Boolean.valueOf(z2);
            if (z2 && AbstractC1474a.a(this.f10295d)) {
                Log.d("Sqflite", i() + "[sqflite] WAL enabled");
            }
        }
        this.f10300i = SQLiteDatabase.openDatabase(this.f10293b, null, f10291n.booleanValue() ? 805306368 : 268435456);
    }

    public final void m(C1507c c1507c, Runnable runnable) {
        Integer num = (Integer) c1507c.a("transactionId");
        Integer num2 = this.f10302l;
        if (num2 == null) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.f10297f;
        if (num == null || !(num.equals(num2) || num.intValue() == -1)) {
            arrayList.add(new C1509e(runnable));
            return;
        }
        runnable.run();
        if (this.f10302l != null || arrayList.isEmpty()) {
            return;
        }
        this.f10299h.a(this, new com.facebook.appevents.b(8, this));
    }
}
