package D6;

import Z6.r;
import Z6.x;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public class o implements V6.b, Z6.p {

    /* renamed from: u, reason: collision with root package name */
    public static String f1589u;

    /* renamed from: y, reason: collision with root package name */
    public static h f1593y;

    /* renamed from: a, reason: collision with root package name */
    public Context f1594a;

    /* renamed from: b, reason: collision with root package name */
    public r f1595b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f1584c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f1585d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final Object f1586e = new Object();

    /* renamed from: f, reason: collision with root package name */
    public static final Object f1587f = new Object();

    /* renamed from: t, reason: collision with root package name */
    public static int f1588t = 0;

    /* renamed from: v, reason: collision with root package name */
    public static int f1590v = 0;

    /* renamed from: w, reason: collision with root package name */
    public static int f1591w = 1;

    /* renamed from: x, reason: collision with root package name */
    public static int f1592x = 0;

    public static void a(o oVar, e eVar) {
        oVar.getClass();
        try {
            if (eVar.f1537d >= 1) {
                Log.d("Sqflite", eVar.h() + "closing database ");
            }
            eVar.a();
        } catch (Exception e9) {
            Log.e("Sqflite", "error " + e9 + " while closing database " + f1592x);
        }
        synchronized (f1586e) {
            try {
                if (f1585d.isEmpty() && f1593y != null) {
                    if (eVar.f1537d >= 1) {
                        Log.d("Sqflite", eVar.h() + "stopping thread");
                    }
                    f1593y.b();
                    f1593y = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static e b(Z6.o oVar, Y6.i iVar) {
        Integer num = (Integer) oVar.a("id");
        int intValue = num.intValue();
        e eVar = (e) f1585d.get(num);
        if (eVar != null) {
            return eVar;
        }
        iVar.a(null, "sqlite_error", "database_closed " + intValue);
        return null;
    }

    public static HashMap c(int i9, boolean z8, boolean z9) {
        HashMap hashMap = new HashMap();
        hashMap.put("id", Integer.valueOf(i9));
        if (z8) {
            hashMap.put("recovered", Boolean.TRUE);
        }
        if (z9) {
            hashMap.put("recoveredInTransaction", Boolean.TRUE);
        }
        return hashMap;
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        this.f1594a = aVar.f7106a;
        x xVar = x.f8223b;
        Z6.f fVar = aVar.f7108c;
        r rVar = new r(fVar, "com.tekartik.sqflite", xVar, fVar.h());
        this.f1595b = rVar;
        rVar.b(this);
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        this.f1594a = null;
        this.f1595b.b(null);
        this.f1595b = null;
    }

    @Override // Z6.p
    public final void onMethodCall(final Z6.o oVar, Z6.q qVar) {
        e eVar;
        boolean z8;
        final int i9;
        e eVar2;
        String str = oVar.f8214a;
        str.getClass();
        eVar = null;
        z8 = false;
        switch (str) {
            case "execute":
                Y6.i iVar = (Y6.i) qVar;
                e b9 = b(oVar, iVar);
                if (b9 == null) {
                    return;
                }
                f1593y.c(b9, new k(oVar, iVar, b9, 4));
                return;
            case "closeDatabase":
                Integer num = (Integer) oVar.a("id");
                int intValue = num.intValue();
                Y6.i iVar2 = (Y6.i) qVar;
                e b10 = b(oVar, iVar2);
                if (b10 == null) {
                    return;
                }
                if (b10.f1537d >= 1) {
                    Log.d("Sqflite", b10.h() + "closing " + intValue + StringUtils.SPACE + b10.f1535b);
                }
                String str2 = b10.f1535b;
                synchronized (f1586e) {
                    try {
                        f1585d.remove(num);
                        if (b10.f1534a) {
                            f1584c.remove(str2);
                        }
                    } finally {
                    }
                }
                f1593y.c(b10, new m(this, b10, iVar2, 0));
                return;
            case "options":
                Object a2 = oVar.a("androidThreadPriority");
                if (a2 != null) {
                    f1590v = ((Integer) a2).intValue();
                }
                Object a4 = oVar.a("androidThreadCount");
                if (a4 != null && !a4.equals(Integer.valueOf(f1591w))) {
                    f1591w = ((Integer) a4).intValue();
                    h hVar = f1593y;
                    if (hVar != null) {
                        hVar.b();
                        f1593y = null;
                    }
                }
                Integer num2 = (Integer) oVar.a("logLevel");
                if (num2 != null) {
                    f1588t = num2.intValue();
                }
                ((Y6.i) qVar).c(null);
                return;
            case "insert":
                Y6.i iVar3 = (Y6.i) qVar;
                e b11 = b(oVar, iVar3);
                if (b11 == null) {
                    return;
                }
                f1593y.c(b11, new k(oVar, iVar3, b11, 1));
                return;
            case "update":
                Y6.i iVar4 = (Y6.i) qVar;
                e b12 = b(oVar, iVar4);
                if (b12 == null) {
                    return;
                }
                f1593y.c(b12, new k(oVar, iVar4, b12, 5));
                return;
            case "androidSetLocale":
                Y6.i iVar5 = (Y6.i) qVar;
                e b13 = b(oVar, iVar5);
                if (b13 == null) {
                    return;
                }
                f1593y.c(b13, new k(oVar, b13, iVar5));
                return;
            case "deleteDatabase":
                String str3 = (String) oVar.a("path");
                synchronized (f1586e) {
                    try {
                        if (a.a(f1588t)) {
                            Log.d("Sqflite", "Look for " + str3 + " in " + f1584c.keySet());
                        }
                        HashMap hashMap = f1584c;
                        Integer num3 = (Integer) hashMap.get(str3);
                        if (num3 != null) {
                            HashMap hashMap2 = f1585d;
                            e eVar3 = (e) hashMap2.get(num3);
                            if (eVar3 != null && eVar3.f1542i.isOpen()) {
                                if (a.a(f1588t)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(eVar3.h());
                                    sb.append("found single instance ");
                                    sb.append(eVar3.j() ? "(in transaction) " : StringUtils.EMPTY);
                                    sb.append(num3);
                                    sb.append(StringUtils.SPACE);
                                    sb.append(str3);
                                    Log.d("Sqflite", sb.toString());
                                }
                                hashMap2.remove(num3);
                                hashMap.remove(str3);
                                eVar = eVar3;
                            }
                        }
                    } finally {
                    }
                }
                e eVar4 = eVar;
                n nVar = new n(this, eVar4, str3, (Y6.i) qVar, 0);
                h hVar2 = f1593y;
                if (hVar2 != null) {
                    hVar2.c(eVar4, nVar);
                    return;
                } else {
                    nVar.run();
                    return;
                }
            case "debugMode":
                boolean equals = Boolean.TRUE.equals(oVar.f8215b);
                if (!equals) {
                    f1588t = 0;
                } else if (equals) {
                    f1588t = 1;
                }
                ((Y6.i) qVar).c(null);
                return;
            case "openDatabase":
                final String str4 = (String) oVar.a("path");
                final Boolean bool = (Boolean) oVar.a("readOnly");
                final boolean z9 = str4 == null || str4.equals(":memory:");
                boolean z10 = (Boolean.FALSE.equals(oVar.a("singleInstance")) || z9) ? false : true;
                if (z10) {
                    synchronized (f1586e) {
                        try {
                            if (a.a(f1588t)) {
                                Log.d("Sqflite", "Look for " + str4 + " in " + f1584c.keySet());
                            }
                            Integer num4 = (Integer) f1584c.get(str4);
                            if (num4 != null && (eVar2 = (e) f1585d.get(num4)) != null) {
                                if (eVar2.f1542i.isOpen()) {
                                    if (a.a(f1588t)) {
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(eVar2.h());
                                        sb2.append("re-opened single instance ");
                                        sb2.append(eVar2.j() ? "(in transaction) " : StringUtils.EMPTY);
                                        sb2.append(num4);
                                        sb2.append(StringUtils.SPACE);
                                        sb2.append(str4);
                                        Log.d("Sqflite", sb2.toString());
                                    }
                                    ((Y6.i) qVar).c(c(num4.intValue(), true, eVar2.j()));
                                    return;
                                }
                                if (a.a(f1588t)) {
                                    Log.d("Sqflite", eVar2.h() + "single instance database of " + str4 + " not opened");
                                }
                            }
                        } finally {
                        }
                    }
                }
                Object obj = f1586e;
                synchronized (obj) {
                    i9 = f1592x + 1;
                    f1592x = i9;
                }
                final e eVar5 = new e(this.f1594a, str4, i9, z10, f1588t);
                synchronized (obj) {
                    try {
                        if (f1593y == null) {
                            int i10 = f1591w;
                            int i11 = f1590v;
                            h kVar = i10 == 1 ? new D0.k(i11, 1) : new i(i10, i11);
                            f1593y = kVar;
                            kVar.start();
                            if (eVar5.f1537d >= 1) {
                                Log.d("Sqflite", eVar5.h() + "starting worker pool with priority " + f1590v);
                            }
                        }
                        eVar5.f1541h = f1593y;
                        if (eVar5.f1537d >= 1) {
                            Log.d("Sqflite", eVar5.h() + "opened " + i9 + StringUtils.SPACE + str4);
                        }
                        final Y6.i iVar6 = (Y6.i) qVar;
                        final boolean z11 = z10;
                        f1593y.c(eVar5, new Runnable() { // from class: D6.l
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z12 = z9;
                                String str5 = str4;
                                Y6.i iVar7 = iVar6;
                                Boolean bool2 = bool;
                                e eVar6 = eVar5;
                                Z6.o oVar2 = oVar;
                                boolean z13 = z11;
                                int i12 = i9;
                                synchronized (o.f1587f) {
                                    if (!z12) {
                                        File file = new File(new File(str5).getParent());
                                        if (!file.exists() && !file.mkdirs() && !file.exists()) {
                                            iVar7.a(null, "sqlite_error", "open_failed " + str5);
                                            return;
                                        }
                                    }
                                    try {
                                        if (Boolean.TRUE.equals(bool2)) {
                                            eVar6.f1542i = SQLiteDatabase.openDatabase(eVar6.f1535b, null, 1, new d());
                                        } else {
                                            eVar6.k();
                                        }
                                        synchronized (o.f1586e) {
                                            if (z13) {
                                                try {
                                                    o.f1584c.put(str5, Integer.valueOf(i12));
                                                } finally {
                                                }
                                            }
                                            o.f1585d.put(Integer.valueOf(i12), eVar6);
                                        }
                                        if (eVar6.f1537d >= 1) {
                                            Log.d("Sqflite", eVar6.h() + "opened " + i12 + StringUtils.SPACE + str5);
                                        }
                                        iVar7.c(o.c(i12, false, false));
                                    } catch (Exception e9) {
                                        eVar6.i(e9, new E6.c(oVar2, iVar7));
                                    }
                                }
                            }
                        });
                    } finally {
                    }
                }
                return;
            case "batch":
                Y6.i iVar7 = (Y6.i) qVar;
                e b14 = b(oVar, iVar7);
                if (b14 == null) {
                    return;
                }
                f1593y.c(b14, new k(b14, oVar, iVar7));
                return;
            case "debug":
                String str5 = (String) oVar.a("cmd");
                HashMap hashMap3 = new HashMap();
                if ("get".equals(str5)) {
                    int i12 = f1588t;
                    if (i12 > 0) {
                        hashMap3.put("logLevel", Integer.valueOf(i12));
                    }
                    HashMap hashMap4 = f1585d;
                    if (!hashMap4.isEmpty()) {
                        HashMap hashMap5 = new HashMap();
                        for (Map.Entry entry : hashMap4.entrySet()) {
                            e eVar6 = (e) entry.getValue();
                            HashMap hashMap6 = new HashMap();
                            hashMap6.put("path", eVar6.f1535b);
                            hashMap6.put("singleInstance", Boolean.valueOf(eVar6.f1534a));
                            int i13 = eVar6.f1537d;
                            if (i13 > 0) {
                                hashMap6.put("logLevel", Integer.valueOf(i13));
                            }
                            hashMap5.put(((Integer) entry.getKey()).toString(), hashMap6);
                        }
                        hashMap3.put("databases", hashMap5);
                    }
                }
                ((Y6.i) qVar).c(hashMap3);
                return;
            case "query":
                Y6.i iVar8 = (Y6.i) qVar;
                e b15 = b(oVar, iVar8);
                if (b15 == null) {
                    return;
                }
                f1593y.c(b15, new k(oVar, iVar8, b15, 2));
                return;
            case "databaseExists":
                try {
                    z8 = new File((String) oVar.a("path")).exists();
                } catch (Exception unused) {
                }
                ((Y6.i) qVar).c(Boolean.valueOf(z8));
                return;
            case "queryCursorNext":
                Y6.i iVar9 = (Y6.i) qVar;
                e b16 = b(oVar, iVar9);
                if (b16 == null) {
                    return;
                }
                f1593y.c(b16, new k(oVar, iVar9, b16, 0));
                return;
            case "getPlatformVersion":
                ((Y6.i) qVar).c("Android " + Build.VERSION.RELEASE);
                return;
            case "getDatabasesPath":
                if (f1589u == null) {
                    f1589u = this.f1594a.getDatabasePath("tekartik_sqflite.db").getParent();
                }
                ((Y6.i) qVar).c(f1589u);
                return;
            default:
                ((Y6.i) qVar).b();
                return;
        }
    }
}
