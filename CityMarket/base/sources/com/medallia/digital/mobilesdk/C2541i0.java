package com.medallia.digital.mobilesdk;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2541i0 extends SQLiteOpenHelper implements InterfaceC2533g4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f24823b = "MedalliaDigitalDB";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f24824c = b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static C2541i0 f24825d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final double f24826e = 10.0d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, AbstractC2559l0> f24827a;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.i0$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24828a;

        static {
            int[] iArr = new int[A.a.values().length];
            f24828a = iArr;
            try {
                iArr[A.a.UserJourneyData.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24828a[A.a.FormData.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24828a[A.a.Resource.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24828a[A.a.Template.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24828a[A.a.Feedback.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24828a[A.a.AnalyticsData.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f24828a[A.a.MediaFeedback.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f24828a[A.a.WorkerManager.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f24828a[A.a.LocalNotification.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f24828a[A.a.QuarantineRule.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.i0$b */
    public enum b {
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
        V16,
        V17,
        V18,
        V19
    }

    public C2541i0() {
        super(S1.c().b(), f24823b, (SQLiteDatabase.CursorFactory) null, f24824c);
        HashMap<String, AbstractC2559l0> map = new HashMap<>();
        this.f24827a = map;
        map.put("p4", new C2587p4());
        map.put("Q0", new Q0());
        map.put("e3", new C2520e3());
        map.put("M3", new M3());
        map.put("H0", new H0());
        map.put("g", new C2528g());
        map.put("z2", new C2637z2());
        map.put("u4", new u4());
        map.put("D1", new D1());
        map.put("W2", new W2());
    }

    public static C2541i0 a() {
        if (f24825d == null && S1.c().b() != null) {
            f24825d = new C2541i0();
        }
        return f24825d;
    }

    private void a(SQLiteDatabase sQLiteDatabase, Class cls) {
        AbstractC2559l0 abstractC2559l0 = this.f24827a.get(cls.getSimpleName());
        if (abstractC2559l0 == null) {
            return;
        }
        a(sQLiteDatabase, abstractC2559l0.d());
        a(sQLiteDatabase, abstractC2559l0.d(), abstractC2559l0.c());
    }

    private void a(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    private void a(SQLiteDatabase sQLiteDatabase, String str, HashMap<String, String> map) {
        StringBuilder sb2 = new StringBuilder(android.support.v4.media.session.c.k("CREATE TABLE ", str, " ( _id INTEGER PRIMARY KEY AUTOINCREMENT"));
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb2.append(", ");
            sb2.append(entry.getKey());
            sb2.append(" ");
            sb2.append(entry.getValue());
        }
        sb2.append(" )");
        sQLiteDatabase.execSQL(sb2.toString());
    }

    private static int b() {
        b[] bVarArrValues = b.values();
        if (bVarArrValues.length > 0) {
            return bVarArrValues[bVarArrValues.length - 1].ordinal();
        }
        return 0;
    }

    private AbstractC2559l0<A> b(A.a aVar) {
        switch (a.f24828a[aVar.ordinal()]) {
            case 1:
                return this.f24827a.get("p4");
            case 2:
                return this.f24827a.get("Q0");
            case 3:
                return this.f24827a.get("e3");
            case 4:
                return this.f24827a.get("M3");
            case 5:
                return this.f24827a.get("H0");
            case 6:
                return this.f24827a.get("g");
            case 7:
                return this.f24827a.get("z2");
            case 8:
                return this.f24827a.get("u4");
            case 9:
                return this.f24827a.get("D1");
            case 10:
                return this.f24827a.get("W2");
            default:
                return null;
        }
    }

    public double a(double d10) {
        return d10 * 1048576.0d;
    }

    public boolean a(A.a aVar) {
        AbstractC2559l0<A> abstractC2559l0B;
        if (aVar == null || (abstractC2559l0B = b(aVar)) == null) {
            return false;
        }
        return abstractC2559l0B.a();
    }

    public boolean a(A.a aVar, Object... objArr) {
        if (aVar == null) {
            J1.f("Record: failed to clear");
            return false;
        }
        AbstractC2559l0<A> abstractC2559l0B = b(aVar);
        if (abstractC2559l0B == null) {
            J1.f(aVar + " Record: failed to clear");
            return false;
        }
        J1.b(aVar + " Record: cleared successfully");
        return abstractC2559l0B.a(objArr);
    }

    public boolean a(A a10) {
        A.a dataTableObjectType;
        AbstractC2559l0<A> abstractC2559l0B;
        if (a10 == null || (dataTableObjectType = a10.getDataTableObjectType()) == null || (abstractC2559l0B = b(dataTableObjectType)) == null) {
            return false;
        }
        return abstractC2559l0B.a(a10);
    }

    public boolean a(Double d10) {
        return ((double) S1.c().b().getDatabasePath(f24823b).length()) > a(d10 != null ? d10.doubleValue() : f24826e);
    }

    public A b(A.a aVar, Object... objArr) {
        AbstractC2559l0<A> abstractC2559l0B;
        if (aVar == null || (abstractC2559l0B = b(aVar)) == null) {
            return null;
        }
        return abstractC2559l0B.b(objArr);
    }

    public boolean b(A a10) {
        return (a10 == null || a10.getDataTableObjectType() == null || b(a10.getDataTableObjectType()) == null || !b(a10.getDataTableObjectType()).c(a10)) ? false : true;
    }

    public double c() {
        return C2589q0.a(S1.c().b().getDatabasePath(f24823b).length());
    }

    public long c(A.a aVar) {
        AbstractC2559l0<A> abstractC2559l0B;
        if (aVar == null || (abstractC2559l0B = b(aVar)) == null) {
            return 0L;
        }
        return abstractC2559l0B.b();
    }

    public ArrayList<? extends A> c(A.a aVar, Object... objArr) {
        AbstractC2559l0<A> abstractC2559l0B;
        if (aVar == null || (abstractC2559l0B = b(aVar)) == null) {
            return null;
        }
        return abstractC2559l0B.c(objArr);
    }

    public boolean c(A a10) {
        return (a10 == null || a10.getDataTableObjectType() == null || b(a10.getDataTableObjectType()) == null || !b(a10.getDataTableObjectType()).d(a10)) ? false : true;
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2533g4
    public void clearAndDisconnect() {
        J1.a("Database");
        S1.c().b().deleteDatabase(f24823b);
        f24825d = null;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        for (AbstractC2559l0 abstractC2559l0 : this.f24827a.values()) {
            a(sQLiteDatabase, abstractC2559l0.d(), abstractC2559l0.c());
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        if (i10 < b.V2.ordinal()) {
            a(sQLiteDatabase, C2587p4.class);
        }
        if (i10 < b.V3.ordinal()) {
            a(sQLiteDatabase, M3.class);
        }
        if (i10 < b.V5.ordinal()) {
            a(sQLiteDatabase, C2520e3.class);
        }
        if (i10 < b.V6.ordinal()) {
            a(sQLiteDatabase, H0.class);
        }
        if (i10 < b.V9.ordinal()) {
            a(sQLiteDatabase, C2528g.class);
        }
        if (i10 < b.V11.ordinal()) {
            a(sQLiteDatabase, C2637z2.class);
            a(sQLiteDatabase, u4.class);
        }
        if (i10 < b.V15.ordinal()) {
            a(sQLiteDatabase, W2.class);
        }
        if (i10 < b.V16.ordinal()) {
            a(sQLiteDatabase, D1.class);
        }
        if (i10 < b.V19.ordinal()) {
            a(sQLiteDatabase, Q0.class);
        }
    }
}
