package com.medallia.digital.mobilesdk;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.medallia.digital.mobilesdk.a0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
class e1 extends SQLiteOpenHelper implements l8 {

    /* renamed from: b, reason: collision with root package name */
    private static final String f23309b = "MedalliaDigitalDB";

    /* renamed from: c, reason: collision with root package name */
    private static final int f23310c = b.V15.ordinal();

    /* renamed from: d, reason: collision with root package name */
    private static e1 f23311d = null;

    /* renamed from: e, reason: collision with root package name */
    private static final double f23312e = 10.0d;

    /* renamed from: a, reason: collision with root package name */
    private final HashMap<String, g1> f23313a;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23314a;

        static {
            int[] iArr = new int[a0.a.values().length];
            f23314a = iArr;
            try {
                iArr[a0.a.UserJourneyData.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23314a[a0.a.FormData.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23314a[a0.a.Resource.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23314a[a0.a.Template.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23314a[a0.a.Feedback.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23314a[a0.a.AnalyticsData.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f23314a[a0.a.MediaFeedback.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f23314a[a0.a.WorkerManager.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f23314a[a0.a.LocalNotification.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f23314a[a0.a.QuarantineRule.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    private enum b {
        V0,
        V1,
        V2,
        V3,
        V4,
        V5,
        V6,
        V7,
        V8,
        V9,
        V10,
        V11,
        V12,
        V13,
        V14,
        V15,
        V16
    }

    protected e1() {
        super(g4.c().b(), f23309b, (SQLiteDatabase.CursorFactory) null, f23310c);
        HashMap<String, g1> hashMap = new HashMap<>();
        this.f23313a = hashMap;
        hashMap.put(s8.class.getSimpleName(), new s8());
        hashMap.put(i2.class.getSimpleName(), new i2());
        hashMap.put(k6.class.getSimpleName(), new k6());
        hashMap.put(p7.class.getSimpleName(), new p7());
        hashMap.put(b2.class.getSimpleName(), new b2());
        hashMap.put(f.class.getSimpleName(), new f());
        hashMap.put(f5.class.getSimpleName(), new f5());
        hashMap.put(x8.class.getSimpleName(), new x8());
        hashMap.put(t3.class.getSimpleName(), new t3());
        hashMap.put(c6.class.getSimpleName(), new c6());
    }

    public double a(double d10) {
        return d10 * 1048576.0d;
    }

    protected double b() {
        return l1.a(g4.c().b().getDatabasePath(f23309b).length());
    }

    protected long c(a0.a aVar) {
        g1<a0> b10;
        if (aVar == null || (b10 = b(aVar)) == null) {
            return 0L;
        }
        return b10.b();
    }

    @Override // com.medallia.digital.mobilesdk.l8
    public void clearAndDisconnect() {
        z3.a("Database");
        g4.c().b().deleteDatabase(f23309b);
        f23311d = null;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        for (g1 g1Var : this.f23313a.values()) {
            a(sQLiteDatabase, g1Var.d(), g1Var.c());
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        if (i10 < b.V2.ordinal()) {
            a(sQLiteDatabase, s8.class);
        }
        if (i10 < b.V3.ordinal()) {
            a(sQLiteDatabase, p7.class);
        }
        if (i10 < b.V4.ordinal() || i10 < b.V7.ordinal() || i10 < b.V8.ordinal() || i10 < b.V9.ordinal() || i10 < b.V10.ordinal() || i10 < b.V11.ordinal() || i10 < b.V12.ordinal() || i10 < b.V13.ordinal() || i10 < b.V14.ordinal()) {
            a(sQLiteDatabase, i2.class);
        }
        if (i10 < b.V5.ordinal()) {
            a(sQLiteDatabase, k6.class);
        }
        if (i10 < b.V6.ordinal()) {
            a(sQLiteDatabase, b2.class);
        }
        if (i10 < b.V9.ordinal()) {
            a(sQLiteDatabase, f.class);
        }
        if (i10 < b.V11.ordinal()) {
            a(sQLiteDatabase, f5.class);
            a(sQLiteDatabase, x8.class);
        }
        if (i10 < b.V15.ordinal()) {
            a(sQLiteDatabase, c6.class);
        }
        if (i10 < b.V16.ordinal()) {
            a(sQLiteDatabase, t3.class);
        }
    }

    public static e1 a() {
        if (f23311d == null && g4.c().b() != null) {
            f23311d = new e1();
        }
        return f23311d;
    }

    protected a0 b(a0.a aVar, Object... objArr) {
        g1<a0> b10;
        if (aVar == null || (b10 = b(aVar)) == null) {
            return null;
        }
        return b10.b(objArr);
    }

    protected ArrayList<? extends a0> c(a0.a aVar, Object... objArr) {
        g1<a0> b10;
        if (aVar == null || (b10 = b(aVar)) == null) {
            return null;
        }
        return b10.c(objArr);
    }

    private void a(SQLiteDatabase sQLiteDatabase, Class cls) {
        g1 g1Var = this.f23313a.get(cls.getSimpleName());
        if (g1Var == null) {
            return;
        }
        a(sQLiteDatabase, g1Var.d());
        a(sQLiteDatabase, g1Var.d(), g1Var.c());
    }

    private g1<a0> b(a0.a aVar) {
        HashMap<String, g1> hashMap;
        Class cls;
        switch (a.f23314a[aVar.ordinal()]) {
            case 1:
                hashMap = this.f23313a;
                cls = s8.class;
                break;
            case 2:
                hashMap = this.f23313a;
                cls = i2.class;
                break;
            case 3:
                hashMap = this.f23313a;
                cls = k6.class;
                break;
            case 4:
                hashMap = this.f23313a;
                cls = p7.class;
                break;
            case 5:
                hashMap = this.f23313a;
                cls = b2.class;
                break;
            case 6:
                hashMap = this.f23313a;
                cls = f.class;
                break;
            case 7:
                hashMap = this.f23313a;
                cls = f5.class;
                break;
            case 8:
                hashMap = this.f23313a;
                cls = x8.class;
                break;
            case 9:
                hashMap = this.f23313a;
                cls = t3.class;
                break;
            case 10:
                hashMap = this.f23313a;
                cls = c6.class;
                break;
            default:
                return null;
        }
        return hashMap.get(cls.getSimpleName());
    }

    protected boolean c(a0 a0Var) {
        return (a0Var == null || a0Var.getDataTableObjectType() == null || b(a0Var.getDataTableObjectType()) == null || !b(a0Var.getDataTableObjectType()).d(a0Var)) ? false : true;
    }

    private void a(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    protected boolean b(a0 a0Var) {
        return (a0Var == null || a0Var.getDataTableObjectType() == null || b(a0Var.getDataTableObjectType()) == null || !b(a0Var.getDataTableObjectType()).c((g1<a0>) a0Var)) ? false : true;
    }

    private void a(SQLiteDatabase sQLiteDatabase, String str, HashMap<String, String> hashMap) {
        StringBuilder sb2 = new StringBuilder("CREATE TABLE " + str + " ( _id INTEGER PRIMARY KEY AUTOINCREMENT");
        for (Map.Entry<String, String> entry : hashMap.entrySet()) {
            sb2.append(", ");
            sb2.append(entry.getKey());
            sb2.append(" ");
            sb2.append(entry.getValue());
        }
        sb2.append(" )");
        sQLiteDatabase.execSQL(sb2.toString());
    }

    protected boolean a(a0.a aVar) {
        g1<a0> b10;
        if (aVar == null || (b10 = b(aVar)) == null) {
            return false;
        }
        return b10.a();
    }

    protected boolean a(a0.a aVar, Object... objArr) {
        String str;
        if (aVar == null) {
            str = "Record: failed to clear";
        } else {
            g1<a0> b10 = b(aVar);
            if (b10 != null) {
                z3.b(aVar + " Record: cleared successfully");
                return b10.a(objArr);
            }
            str = aVar + " Record: failed to clear";
        }
        z3.f(str);
        return false;
    }

    protected boolean a(a0 a0Var) {
        a0.a dataTableObjectType;
        g1<a0> b10;
        if (a0Var == null || (dataTableObjectType = a0Var.getDataTableObjectType()) == null || (b10 = b(dataTableObjectType)) == null) {
            return false;
        }
        return b10.a((g1<a0>) a0Var);
    }

    protected boolean a(Double d10) {
        return ((double) g4.c().b().getDatabasePath(f23309b).length()) > a(d10 != null ? d10.doubleValue() : f23312e);
    }
}
