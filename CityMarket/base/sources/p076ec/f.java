package p076ec;

import C6.h;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p091fc.a;
import p091fc.d;
import p091fc.g;
import p207n1.b;

/* JADX INFO: compiled from: Database.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Boolean f26924n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f26925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final String f26926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f26928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Context f26929e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f26932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SQLiteDatabase f26933i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Integer f26936l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f26930f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f26931g = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f26934j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f26935k = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f26937m = 0;

    public f(Context context, String str, int i10, boolean z10, int i11) {
        this.f26929e = context;
        this.f26926b = str;
        this.f26925a = z10;
        this.f26927c = i10;
        this.f26928d = i11;
    }

    public static HashMap c(Cursor cursor, Integer num) {
        Object objValueOf;
        HashMap map = null;
        ArrayList arrayList = null;
        int columnCount = 0;
        while (cursor.moveToNext()) {
            if (map == null) {
                arrayList = new ArrayList();
                map = new HashMap();
                columnCount = cursor.getColumnCount();
                map.put("columns", Arrays.asList(cursor.getColumnNames()));
                map.put("rows", arrayList);
            }
            ArrayList arrayList2 = new ArrayList(columnCount);
            for (int i10 = 0; i10 < columnCount; i10++) {
                int type = cursor.getType(i10);
                if (type == 1) {
                    objValueOf = Long.valueOf(cursor.getLong(i10));
                } else if (type == 2) {
                    objValueOf = Double.valueOf(cursor.getDouble(i10));
                } else if (type != 3) {
                    objValueOf = type != 4 ? null : cursor.getBlob(i10);
                } else {
                    objValueOf = cursor.getString(i10);
                }
                arrayList2.add(objValueOf);
            }
            arrayList.add(arrayList2);
            if (num != null && arrayList.size() >= num.intValue()) {
                break;
            }
        }
        return map == null ? new HashMap() : map;
    }

    public final void a() {
        HashMap map = this.f26931g;
        if (!map.isEmpty() && l.a(this.f26928d)) {
            Log.d("Sqflite", h() + map.size() + " cursor(s) are left opened");
        }
        this.f26933i.close();
    }

    public final void b(@NonNull n nVar) {
        try {
            int i10 = nVar.f26958a;
            if (l.b(this.f26928d)) {
                Log.d("Sqflite", h() + "closing cursor " + i10);
            }
            this.f26931g.remove(Integer.valueOf(i10));
            nVar.f26960c.close();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00cd  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d(a aVar) throws Throwable {
        Exception e10;
        Cursor cursorRawQuery;
        if (!g(aVar)) {
            return false;
        }
        b.c cVar = 0;
        if (aVar.b()) {
            aVar.c(null);
            return true;
        }
        try {
            try {
                cursorRawQuery = this.f26933i.rawQuery("SELECT changes(), last_insert_rowid()", null);
                if (cursorRawQuery != null) {
                    try {
                        if (cursorRawQuery.getCount() > 0 && cursorRawQuery.moveToFirst()) {
                            int i10 = cursorRawQuery.getInt(0);
                            int i11 = this.f26928d;
                            if (i10 == 0) {
                                if (l.a(i11)) {
                                    Log.d("Sqflite", h() + "no changes (id was " + cursorRawQuery.getLong(1) + ")");
                                }
                                aVar.c(null);
                                cursorRawQuery.close();
                                return true;
                            }
                            long j10 = cursorRawQuery.getLong(1);
                            if (l.a(i11)) {
                                Log.d("Sqflite", h() + "inserted " + j10);
                            }
                            aVar.c(Long.valueOf(j10));
                            cursorRawQuery.close();
                            return true;
                        }
                    } catch (Exception e11) {
                        e10 = e11;
                        i(e10, aVar);
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        return false;
                    }
                }
                Log.e("Sqflite", h() + "fail to read changes for Insert");
                aVar.c(null);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return true;
            } catch (Throwable th) {
                th = th;
                cVar = "SELECT changes(), last_insert_rowid()";
                if (cVar != 0) {
                    cVar.close();
                }
                throw th;
            }
        } catch (Exception e12) {
            e10 = e12;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cVar != 0) {
                cVar.close();
            }
            throw th;
        }
    }

    public final boolean e(@NonNull a aVar) throws Throwable {
        Cursor cursorRawQueryWithFactory;
        Integer num = (Integer) aVar.a("cursorPageSize");
        v vVar = new v((String) aVar.a("sql"), (List) aVar.a("arguments"));
        if (l.a(this.f26928d)) {
            Log.d("Sqflite", h() + vVar);
        }
        n nVar = null;
        try {
            cursorRawQueryWithFactory = this.f26933i.rawQueryWithFactory(new d(vVar, 0), vVar.f27000a, a.f26915a, null);
            try {
                try {
                    HashMap mapC = c(cursorRawQueryWithFactory, num);
                    if (num != null && !cursorRawQueryWithFactory.isLast() && !cursorRawQueryWithFactory.isAfterLast()) {
                        int i10 = this.f26937m + 1;
                        this.f26937m = i10;
                        mapC.put("cursorId", Integer.valueOf(i10));
                        n nVar2 = new n(i10, num.intValue(), cursorRawQueryWithFactory);
                        try {
                            this.f26931g.put(Integer.valueOf(i10), nVar2);
                            nVar = nVar2;
                        } catch (Exception e10) {
                            e = e10;
                            nVar = nVar2;
                            i(e, aVar);
                            if (nVar != null) {
                                b(nVar);
                            }
                            if (nVar != null || cursorRawQueryWithFactory == null) {
                                return false;
                            }
                            cursorRawQueryWithFactory.close();
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            nVar = nVar2;
                            if (nVar == null && cursorRawQueryWithFactory != null) {
                                cursorRawQueryWithFactory.close();
                            }
                            throw th;
                        }
                    }
                    aVar.c(mapC);
                    if (nVar == null) {
                        cursorRawQueryWithFactory.close();
                    }
                    return true;
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e12) {
            e = e12;
            cursorRawQueryWithFactory = null;
        } catch (Throwable th3) {
            th = th3;
            cursorRawQueryWithFactory = null;
        }
    }

    public final boolean f(a aVar) {
        if (!g(aVar)) {
            return false;
        }
        Cursor cursor = null;
        try {
            if (aVar.b()) {
                aVar.c(null);
                return true;
            }
            try {
                Cursor cursorRawQuery = this.f26933i.rawQuery("SELECT changes()", null);
                if (cursorRawQuery != null) {
                    try {
                        if (cursorRawQuery.getCount() > 0 && cursorRawQuery.moveToFirst()) {
                            int i10 = cursorRawQuery.getInt(0);
                            if (l.a(this.f26928d)) {
                                Log.d("Sqflite", h() + "changed " + i10);
                            }
                            aVar.c(Integer.valueOf(i10));
                            cursorRawQuery.close();
                            return true;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        cursor = cursorRawQuery;
                        i(e, aVar);
                        if (cursor != null) {
                            cursor.close();
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorRawQuery;
                    }
                }
                Log.e("Sqflite", h() + "fail to read changes for Update/Delete");
                aVar.c(null);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return true;
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (cursor != null) {
            cursor.close();
        }
        throw th;
    }

    public final boolean g(a aVar) {
        v vVar = new v((String) aVar.a("sql"), (List) aVar.a("arguments"));
        if (l.a(this.f26928d)) {
            Log.d("Sqflite", h() + vVar);
        }
        Object objA = aVar.a("inTransaction");
        Boolean bool = objA instanceof Boolean ? (Boolean) objA : null;
        try {
            SQLiteDatabase sQLiteDatabase = this.f26933i;
            String str = vVar.f27000a;
            ArrayList arrayList = new ArrayList();
            List<Object> list = vVar.f27001b;
            if (list != null) {
                Iterator<Object> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(v.a(it.next()));
                }
            }
            sQLiteDatabase.execSQL(str, arrayList.toArray(new Object[0]));
            synchronized (this) {
                try {
                    if (Boolean.TRUE.equals(bool)) {
                        this.f26934j++;
                    } else if (Boolean.FALSE.equals(bool)) {
                        this.f26934j--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        } catch (Exception e10) {
            i(e10, aVar);
            return false;
        }
    }

    public final String h() {
        StringBuilder sb2 = new StringBuilder("[");
        Thread threadCurrentThread = Thread.currentThread();
        sb2.append(this.f26927c + "," + threadCurrentThread.getName() + "(" + w.a(threadCurrentThread) + ")");
        sb2.append("] ");
        return sb2.toString();
    }

    public final void i(Exception exc, a aVar) {
        if (exc instanceof SQLiteCantOpenDatabaseException) {
            aVar.f("open_failed " + this.f26926b, null);
        } else {
            if (exc instanceof SQLException) {
                String message = exc.getMessage();
                v vVar = new v((String) aVar.a("sql"), (List) aVar.a("arguments"));
                HashMap map = new HashMap();
                map.put("sql", vVar.f27000a);
                map.put("arguments", vVar.f27001b);
                aVar.f(message, map);
                return;
            }
            String message2 = exc.getMessage();
            v vVar2 = new v((String) aVar.a("sql"), (List) aVar.a("arguments"));
            HashMap map2 = new HashMap();
            map2.put("sql", vVar2.f27000a);
            map2.put("arguments", vVar2.f27001b);
            aVar.f(message2, map2);
        }
    }

    public final synchronized boolean j() {
        return this.f26934j > 0;
    }

    public final void k() {
        if (f26924n == null) {
            Context context = this.f26929e;
            boolean z10 = false;
            try {
                String packageName = context.getPackageName();
                if ((Build.VERSION.SDK_INT >= 33 ? context.getPackageManager().getApplicationInfo(packageName, PackageManager.ApplicationInfoFlags.of(128L)) : context.getPackageManager().getApplicationInfo(packageName, 128)).metaData.getBoolean("com.tekartik.sqflite.wal_enabled", false)) {
                    z10 = true;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            f26924n = Boolean.valueOf(z10);
            if (z10 && l.b(this.f26928d)) {
                Log.d("Sqflite", h() + "[sqflite] WAL enabled");
            }
        }
        this.f26933i = SQLiteDatabase.openDatabase(this.f26926b, null, f26924n.booleanValue() ? 805306368 : 268435456);
    }

    public final void l(@NonNull d dVar, Runnable runnable) {
        Integer num = (Integer) dVar.a("transactionId");
        Integer num2 = this.f26936l;
        if (num2 == null) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.f26930f;
        if (num == null || !(num.equals(num2) || num.intValue() == -1)) {
            arrayList.add(new g(dVar, runnable));
            return;
        }
        runnable.run();
        if (this.f26936l != null || arrayList.isEmpty()) {
            return;
        }
        this.f26932h.b(this, new h(this, 21));
    }
}
