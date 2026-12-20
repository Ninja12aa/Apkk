package S5;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.C1743l7;
import com.medallia.digital.mobilesdk.C2527f4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import p227o5.C3129f;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class H5 extends G1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B5 f6899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InterfaceC1219y2 f6900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Boolean f6901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1108i5 f6902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ScheduledExecutorService f6903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final R5 f6904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f6905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C1139m5 f6906j;

    public H5(C1178s3 c1178s3) {
        super(c1178s3);
        this.f6905i = new ArrayList();
        this.f6904h = new R5(c1178s3.f7585k);
        this.f6899c = new B5(this);
        this.f6902f = new C1108i5(this, c1178s3);
        this.f6906j = new C1139m5(this, c1178s3);
    }

    /* JADX WARN: Code duplicated, block: B:212:0x0399 A[Catch: all -> 0x0185, TryCatch #44 {all -> 0x0185, blocks: (B:210:0x0393, B:212:0x0399, B:213:0x039c, B:220:0x03bf, B:228:0x03df, B:57:0x0154, B:60:0x015d, B:62:0x0162, B:64:0x0169, B:66:0x0174, B:84:0x01a8, B:88:0x01be, B:90:0x01c3, B:103:0x01e9, B:104:0x01ec, B:102:0x01e5, B:111:0x01f8, B:113:0x020c, B:120:0x0222, B:121:0x022b, B:122:0x022e, B:118:0x021c, B:125:0x0232, B:127:0x0246, B:134:0x025c, B:135:0x0266, B:136:0x0269, B:132:0x0256, B:139:0x026d, B:143:0x0281, B:153:0x029b, B:155:0x02a5, B:156:0x02a8, B:151:0x0295, B:159:0x02ad, B:164:0x02be, B:179:0x0307, B:181:0x0326, B:182:0x0330), top: B:338:0x0393 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:223:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:225:0x03cb A[PHI: r5 r9 r24 r25 r26 r28 r34 r37
      0x03cb: PHI (r5v5 int) = (r5v3 int), (r5v3 int), (r5v6 int) binds: [B:216:0x03ac, B:231:0x03ef, B:224:0x03c9] A[DONT_GENERATE, DONT_INLINE]
      0x03cb: PHI (r9v12 android.database.sqlite.SQLiteDatabase) = 
      (r9v9 android.database.sqlite.SQLiteDatabase)
      (r9v10 android.database.sqlite.SQLiteDatabase)
      (r9v13 android.database.sqlite.SQLiteDatabase)
     binds: [B:216:0x03ac, B:231:0x03ef, B:224:0x03c9] A[DONT_GENERATE, DONT_INLINE]
      0x03cb: PHI (r24v6 java.lang.String) = (r24v3 java.lang.String), (r24v4 java.lang.String), (r24v7 java.lang.String) binds: [B:216:0x03ac, B:231:0x03ef, B:224:0x03c9] A[DONT_GENERATE, DONT_INLINE]
      0x03cb: PHI (r25v6 java.lang.String) = (r25v3 java.lang.String), (r25v4 java.lang.String), (r25v7 java.lang.String) binds: [B:216:0x03ac, B:231:0x03ef, B:224:0x03c9] A[DONT_GENERATE, DONT_INLINE]
      0x03cb: PHI (r26v6 S5.m) = (r26v3 S5.m), (r26v4 S5.m), (r26v7 S5.m) binds: [B:216:0x03ac, B:231:0x03ef, B:224:0x03c9] A[DONT_GENERATE, DONT_INLINE]
      0x03cb: PHI (r28v6 java.lang.String) = (r28v3 java.lang.String), (r28v4 java.lang.String), (r28v7 java.lang.String) binds: [B:216:0x03ac, B:231:0x03ef, B:224:0x03c9] A[DONT_GENERATE, DONT_INLINE]
      0x03cb: PHI (r34v6 S5.s3) = (r34v3 S5.s3), (r34v4 S5.s3), (r34v7 S5.s3) binds: [B:216:0x03ac, B:231:0x03ef, B:224:0x03c9] A[DONT_GENERATE, DONT_INLINE]
      0x03cb: PHI (r37v8 S5.E6) = (r37v5 S5.E6), (r37v6 S5.E6), (r37v9 S5.E6) binds: [B:216:0x03ac, B:231:0x03ef, B:224:0x03c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:230:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:235:0x0407  */
    /* JADX WARN: Code duplicated, block: B:237:0x040c  */
    /* JADX WARN: Code duplicated, block: B:242:0x0428  */
    /* JADX WARN: Code duplicated, block: B:243:0x0433  */
    /* JADX WARN: Code duplicated, block: B:245:0x0438  */
    /* JADX WARN: Code duplicated, block: B:247:0x043e  */
    /* JADX WARN: Code duplicated, block: B:248:0x044b  */
    /* JADX WARN: Code duplicated, block: B:251:0x0456  */
    /* JADX WARN: Code duplicated, block: B:253:0x046b  */
    /* JADX WARN: Code duplicated, block: B:255:0x0473  */
    /* JADX WARN: Code duplicated, block: B:256:0x0507  */
    /* JADX WARN: Code duplicated, block: B:259:0x0511  */
    /* JADX WARN: Code duplicated, block: B:261:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:285:0x062d  */
    /* JADX WARN: Code duplicated, block: B:286:0x0649  */
    /* JADX WARN: Code duplicated, block: B:292:0x0662  */
    /* JADX WARN: Code duplicated, block: B:298:0x0678  */
    /* JADX WARN: Code duplicated, block: B:306:0x0699  */
    /* JADX WARN: Code duplicated, block: B:328:0x0650 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x0666 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x0393 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:0x05c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:384:0x03f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:385:0x03f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:387:0x03f2 A[SYNTHETIC] */
    public final void A(InterfaceC1219y2 interfaceC1219y2, p291s5.a aVar, E6 e10) throws Throwable {
        ArrayList arrayList;
        int i10;
        C1178s3 c1178s3;
        p370x5.b bVar;
        E6 e11;
        int i11;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabaseM;
        C1178s3 c1178s4;
        Cursor cursorQuery;
        Cursor cursorQuery2;
        long j10;
        String str;
        String[] strArr;
        long j11;
        String string;
        C1191u2 c1191u2;
        C1223z c1223zCreateFromParcel;
        C1102i c1102iCreateFromParcel;
        u6 u6VarCreateFromParcel;
        int size;
        E6 e12;
        int size2;
        int i12;
        com.google.android.gms.internal.measurement.J6 j12;
        p291s5.a aVar2;
        C1191u2 c1191u3;
        C1178s3 c1178s5;
        C1133m c1133m;
        boolean z10;
        N2 n10;
        E6 e13;
        long jElapsedRealtime;
        long j13;
        long jCurrentTimeMillis;
        String str2;
        g();
        h();
        t();
        C1178s3 c1178s6 = this.f7124a;
        c1178s6.getClass();
        p370x5.b bVar2 = c1178s6.f7585k;
        E6 e14 = e10;
        int i13 = 100;
        int i14 = 0;
        for (int i15 = 100; i14 < 1001 && i13 == i15; i15 = 100) {
            ArrayList arrayList2 = new ArrayList();
            com.google.android.gms.internal.measurement.K6 k6P = c1178s6.p();
            String str3 = "entry";
            String str4 = com.medallia.digital.mobilesdk.S0.f24292a;
            String str5 = "rowid";
            k6P.g();
            if (k6P.f17527d) {
                c1178s3 = c1178s6;
                bVar = bVar2;
                e11 = e14;
                i10 = i14;
            } else {
                arrayList = new ArrayList();
                C1178s3 c1178s7 = k6P.f7124a;
                Context context = c1178s7.f7575a;
                C1133m c1133m2 = c1178s7.f7578d;
                i10 = i14;
                if (context.getDatabasePath("google_app_measurement_local.db").exists()) {
                    int i16 = 5;
                    c1178s3 = c1178s6;
                    bVar = bVar2;
                    int i17 = 5;
                    int i18 = 0;
                    while (true) {
                        N2 n11 = c1178s7.f7580f;
                        if (i18 < i16) {
                            try {
                                sQLiteDatabaseM = k6P.m();
                                if (sQLiteDatabaseM == null) {
                                    c1178s4 = c1178s7;
                                    try {
                                        try {
                                            k6P.f17527d = true;
                                            e11 = e14;
                                        } catch (Throwable th) {
                                            th = th;
                                            cursor = null;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabaseM != null) {
                                                sQLiteDatabaseM.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteDatabaseLockedException unused) {
                                        e11 = e14;
                                        str3 = str3;
                                        str4 = str4;
                                        str5 = str5;
                                        cursorQuery = null;
                                        SystemClock.sleep(i17);
                                        i17 += 20;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabaseM != null) {
                                            sQLiteDatabaseM.close();
                                        }
                                        i18++;
                                        str3 = str3;
                                        str4 = str4;
                                        c1133m2 = c1133m2;
                                        str5 = str5;
                                        c1178s7 = c1178s4;
                                        e14 = e11;
                                        i16 = 5;
                                    } catch (SQLiteFullException e15) {
                                        e = e15;
                                        e11 = e14;
                                        str3 = str3;
                                        str4 = str4;
                                        str5 = str5;
                                        cursorQuery = null;
                                        C1178s3.m(n11);
                                        n11.f6995f.b(e, "Error reading entries from local database");
                                        k6P.f17527d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabaseM != null) {
                                            sQLiteDatabaseM.close();
                                        }
                                        i18++;
                                        str3 = str3;
                                        str4 = str4;
                                        c1133m2 = c1133m2;
                                        str5 = str5;
                                        c1178s7 = c1178s4;
                                        e14 = e11;
                                        i16 = 5;
                                    } catch (SQLiteException e16) {
                                        e = e16;
                                        e11 = e14;
                                        str3 = str3;
                                        str4 = str4;
                                        str5 = str5;
                                        cursorQuery = null;
                                        if (sQLiteDatabaseM != null) {
                                            try {
                                                if (sQLiteDatabaseM.inTransaction()) {
                                                    sQLiteDatabaseM.endTransaction();
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                cursor = cursorQuery;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                if (sQLiteDatabaseM != null) {
                                                    sQLiteDatabaseM.close();
                                                }
                                                throw th;
                                            }
                                        }
                                        C1178s3.m(n11);
                                        n11.f6995f.b(e, "Error reading entries from local database");
                                        k6P.f17527d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabaseM != null) {
                                            sQLiteDatabaseM.close();
                                        }
                                        i18++;
                                        str3 = str3;
                                        str4 = str4;
                                        c1133m2 = c1133m2;
                                        str5 = str5;
                                        c1178s7 = c1178s4;
                                        e14 = e11;
                                        i16 = 5;
                                    }
                                } else {
                                    c1178s4 = c1178s7;
                                    sQLiteDatabaseM.beginTransaction();
                                    try {
                                        cursorQuery2 = sQLiteDatabaseM.query("messages", new String[]{str5}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
                                        try {
                                            long j14 = -1;
                                            if (cursorQuery2.moveToFirst()) {
                                                e11 = e14;
                                                try {
                                                    j10 = cursorQuery2.getLong(0);
                                                    try {
                                                        cursorQuery2.close();
                                                    } catch (SQLiteDatabaseLockedException unused2) {
                                                        str3 = str3;
                                                        str4 = str4;
                                                        str5 = str5;
                                                        cursorQuery = null;
                                                        SystemClock.sleep(i17);
                                                        i17 += 20;
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        if (sQLiteDatabaseM != null) {
                                                            sQLiteDatabaseM.close();
                                                        }
                                                        i18++;
                                                        str3 = str3;
                                                        str4 = str4;
                                                        c1133m2 = c1133m2;
                                                        str5 = str5;
                                                        c1178s7 = c1178s4;
                                                        e14 = e11;
                                                        i16 = 5;
                                                    } catch (SQLiteFullException e17) {
                                                        e = e17;
                                                        str3 = str3;
                                                        str4 = str4;
                                                        str5 = str5;
                                                        cursorQuery = null;
                                                        C1178s3.m(n11);
                                                        n11.f6995f.b(e, "Error reading entries from local database");
                                                        k6P.f17527d = true;
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        if (sQLiteDatabaseM != null) {
                                                            sQLiteDatabaseM.close();
                                                        }
                                                        i18++;
                                                        str3 = str3;
                                                        str4 = str4;
                                                        c1133m2 = c1133m2;
                                                        str5 = str5;
                                                        c1178s7 = c1178s4;
                                                        e14 = e11;
                                                        i16 = 5;
                                                    } catch (SQLiteException e18) {
                                                        e = e18;
                                                        str3 = str3;
                                                        str4 = str4;
                                                        str5 = str5;
                                                        cursorQuery = null;
                                                        if (sQLiteDatabaseM != null) {
                                                            if (sQLiteDatabaseM.inTransaction()) {
                                                                sQLiteDatabaseM.endTransaction();
                                                            }
                                                        }
                                                        C1178s3.m(n11);
                                                        n11.f6995f.b(e, "Error reading entries from local database");
                                                        k6P.f17527d = true;
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        if (sQLiteDatabaseM != null) {
                                                            sQLiteDatabaseM.close();
                                                        }
                                                        i18++;
                                                        str3 = str3;
                                                        str4 = str4;
                                                        c1133m2 = c1133m2;
                                                        str5 = str5;
                                                        c1178s7 = c1178s4;
                                                        e14 = e11;
                                                        i16 = 5;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    if (cursorQuery2 != null) {
                                                        try {
                                                            cursorQuery2.close();
                                                        } catch (SQLiteDatabaseLockedException unused3) {
                                                            cursorQuery = null;
                                                            SystemClock.sleep(i17);
                                                            i17 += 20;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            if (sQLiteDatabaseM != null) {
                                                                sQLiteDatabaseM.close();
                                                            }
                                                            i18++;
                                                            str3 = str3;
                                                            str4 = str4;
                                                            c1133m2 = c1133m2;
                                                            str5 = str5;
                                                            c1178s7 = c1178s4;
                                                            e14 = e11;
                                                            i16 = 5;
                                                        } catch (SQLiteFullException e19) {
                                                            e = e19;
                                                            cursorQuery = null;
                                                            C1178s3.m(n11);
                                                            n11.f6995f.b(e, "Error reading entries from local database");
                                                            k6P.f17527d = true;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            if (sQLiteDatabaseM != null) {
                                                                sQLiteDatabaseM.close();
                                                            }
                                                            i18++;
                                                            str3 = str3;
                                                            str4 = str4;
                                                            c1133m2 = c1133m2;
                                                            str5 = str5;
                                                            c1178s7 = c1178s4;
                                                            e14 = e11;
                                                            i16 = 5;
                                                        } catch (SQLiteException e20) {
                                                            e = e20;
                                                            cursorQuery = null;
                                                            if (sQLiteDatabaseM != null) {
                                                                if (sQLiteDatabaseM.inTransaction()) {
                                                                    sQLiteDatabaseM.endTransaction();
                                                                }
                                                            }
                                                            C1178s3.m(n11);
                                                            n11.f6995f.b(e, "Error reading entries from local database");
                                                            k6P.f17527d = true;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            if (sQLiteDatabaseM != null) {
                                                                sQLiteDatabaseM.close();
                                                            }
                                                            i18++;
                                                            str3 = str3;
                                                            str4 = str4;
                                                            c1133m2 = c1133m2;
                                                            str5 = str5;
                                                            c1178s7 = c1178s4;
                                                            e14 = e11;
                                                            i16 = 5;
                                                        }
                                                    }
                                                    throw th;
                                                }
                                            } else {
                                                e11 = e14;
                                                cursorQuery2.close();
                                                j10 = -1;
                                            }
                                            if (j10 != -1) {
                                                str = "rowid<?";
                                                strArr = new String[]{String.valueOf(j10)};
                                            } else {
                                                str = null;
                                                strArr = null;
                                            }
                                            String[] strArr2 = {str5, str4, str3};
                                            C1191u2 c1191u4 = C1198v2.f7689N0;
                                            if (c1133m2.q(null, c1191u4)) {
                                                strArr2 = new String[]{str5, str4, str3, "app_version", "app_version_int"};
                                            }
                                            cursorQuery = sQLiteDatabaseM.query("messages", strArr2, str, strArr, null, null, "rowid asc", Integer.toString(100));
                                            while (cursorQuery.moveToNext()) {
                                                try {
                                                    str3 = str3;
                                                    try {
                                                        j14 = cursorQuery.getLong(0);
                                                        try {
                                                            int i19 = cursorQuery.getInt(1);
                                                            str4 = str4;
                                                            try {
                                                                byte[] blob = cursorQuery.getBlob(2);
                                                                if (c1133m2.q(null, c1191u4)) {
                                                                    string = cursorQuery.getString(3);
                                                                    j11 = cursorQuery.getLong(4);
                                                                } else {
                                                                    j11 = 0;
                                                                    string = null;
                                                                }
                                                                if (i19 == 0) {
                                                                    c1191u2 = c1191u4;
                                                                    try {
                                                                        Parcel parcelObtain = Parcel.obtain();
                                                                        try {
                                                                            str5 = str5;
                                                                            try {
                                                                                try {
                                                                                    parcelObtain.unmarshall(blob, 0, blob.length);
                                                                                    parcelObtain.setDataPosition(0);
                                                                                    C cCreateFromParcel = C.CREATOR.createFromParcel(parcelObtain);
                                                                                    try {
                                                                                        parcelObtain.recycle();
                                                                                        if (cCreateFromParcel != null) {
                                                                                            arrayList.add(new com.google.android.gms.internal.measurement.J6(cCreateFromParcel, string, j11));
                                                                                        }
                                                                                    } catch (SQLiteDatabaseLockedException unused4) {
                                                                                        SystemClock.sleep(i17);
                                                                                        i17 += 20;
                                                                                        if (cursorQuery != null) {
                                                                                            cursorQuery.close();
                                                                                        }
                                                                                        if (sQLiteDatabaseM != null) {
                                                                                            sQLiteDatabaseM.close();
                                                                                        }
                                                                                        i18++;
                                                                                        str3 = str3;
                                                                                        str4 = str4;
                                                                                        c1133m2 = c1133m2;
                                                                                        str5 = str5;
                                                                                        c1178s7 = c1178s4;
                                                                                        e14 = e11;
                                                                                        i16 = 5;
                                                                                    } catch (SQLiteFullException e21) {
                                                                                        e = e21;
                                                                                        C1178s3.m(n11);
                                                                                        n11.f6995f.b(e, "Error reading entries from local database");
                                                                                        k6P.f17527d = true;
                                                                                        if (cursorQuery != null) {
                                                                                            cursorQuery.close();
                                                                                        }
                                                                                        if (sQLiteDatabaseM != null) {
                                                                                            sQLiteDatabaseM.close();
                                                                                        }
                                                                                        i18++;
                                                                                        str3 = str3;
                                                                                        str4 = str4;
                                                                                        c1133m2 = c1133m2;
                                                                                        str5 = str5;
                                                                                        c1178s7 = c1178s4;
                                                                                        e14 = e11;
                                                                                        i16 = 5;
                                                                                    } catch (SQLiteException e22) {
                                                                                        e = e22;
                                                                                        if (sQLiteDatabaseM != null) {
                                                                                            if (sQLiteDatabaseM.inTransaction()) {
                                                                                                sQLiteDatabaseM.endTransaction();
                                                                                            }
                                                                                        }
                                                                                        C1178s3.m(n11);
                                                                                        n11.f6995f.b(e, "Error reading entries from local database");
                                                                                        k6P.f17527d = true;
                                                                                        if (cursorQuery != null) {
                                                                                            cursorQuery.close();
                                                                                        }
                                                                                        if (sQLiteDatabaseM != null) {
                                                                                            sQLiteDatabaseM.close();
                                                                                        }
                                                                                        i18++;
                                                                                        str3 = str3;
                                                                                        str4 = str4;
                                                                                        c1133m2 = c1133m2;
                                                                                        str5 = str5;
                                                                                        c1178s7 = c1178s4;
                                                                                        e14 = e11;
                                                                                        i16 = 5;
                                                                                    }
                                                                                } catch (Throwable th4) {
                                                                                    th = th4;
                                                                                    parcelObtain.recycle();
                                                                                    throw th;
                                                                                }
                                                                            } catch (s5.b.a unused5) {
                                                                                C1178s3.m(n11);
                                                                                n11.f6995f.a("Failed to load event from local database");
                                                                                parcelObtain.recycle();
                                                                            }
                                                                        } catch (s5.b.a unused6) {
                                                                            str5 = str5;
                                                                        } catch (Throwable th5) {
                                                                            th = th5;
                                                                        }
                                                                    } catch (SQLiteDatabaseLockedException unused7) {
                                                                        str5 = str5;
                                                                        SystemClock.sleep(i17);
                                                                        i17 += 20;
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        if (sQLiteDatabaseM != null) {
                                                                            sQLiteDatabaseM.close();
                                                                        }
                                                                        i18++;
                                                                        str3 = str3;
                                                                        str4 = str4;
                                                                        c1133m2 = c1133m2;
                                                                        str5 = str5;
                                                                        c1178s7 = c1178s4;
                                                                        e14 = e11;
                                                                        i16 = 5;
                                                                    } catch (SQLiteFullException e23) {
                                                                        e = e23;
                                                                        str5 = str5;
                                                                        C1178s3.m(n11);
                                                                        n11.f6995f.b(e, "Error reading entries from local database");
                                                                        k6P.f17527d = true;
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        if (sQLiteDatabaseM != null) {
                                                                            sQLiteDatabaseM.close();
                                                                        }
                                                                        i18++;
                                                                        str3 = str3;
                                                                        str4 = str4;
                                                                        c1133m2 = c1133m2;
                                                                        str5 = str5;
                                                                        c1178s7 = c1178s4;
                                                                        e14 = e11;
                                                                        i16 = 5;
                                                                    } catch (SQLiteException e24) {
                                                                        e = e24;
                                                                        str5 = str5;
                                                                        if (sQLiteDatabaseM != null) {
                                                                            if (sQLiteDatabaseM.inTransaction()) {
                                                                                sQLiteDatabaseM.endTransaction();
                                                                            }
                                                                        }
                                                                        C1178s3.m(n11);
                                                                        n11.f6995f.b(e, "Error reading entries from local database");
                                                                        k6P.f17527d = true;
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        if (sQLiteDatabaseM != null) {
                                                                            sQLiteDatabaseM.close();
                                                                        }
                                                                        i18++;
                                                                        str3 = str3;
                                                                        str4 = str4;
                                                                        c1133m2 = c1133m2;
                                                                        str5 = str5;
                                                                        c1178s7 = c1178s4;
                                                                        e14 = e11;
                                                                        i16 = 5;
                                                                    }
                                                                } else {
                                                                    c1191u2 = c1191u4;
                                                                    str5 = str5;
                                                                    if (i19 == 1) {
                                                                        Parcel parcelObtain2 = Parcel.obtain();
                                                                        try {
                                                                            try {
                                                                                parcelObtain2.unmarshall(blob, 0, blob.length);
                                                                                parcelObtain2.setDataPosition(0);
                                                                                u6VarCreateFromParcel = u6.CREATOR.createFromParcel(parcelObtain2);
                                                                                parcelObtain2.recycle();
                                                                            } catch (s5.b.a unused8) {
                                                                                C1178s3.m(n11);
                                                                                n11.f6995f.a("Failed to load user property from local database");
                                                                                parcelObtain2.recycle();
                                                                                u6VarCreateFromParcel = null;
                                                                            }
                                                                            if (u6VarCreateFromParcel != null) {
                                                                                arrayList.add(new com.google.android.gms.internal.measurement.J6(u6VarCreateFromParcel, string, j11));
                                                                            }
                                                                        } catch (Throwable th6) {
                                                                            parcelObtain2.recycle();
                                                                            throw th6;
                                                                        }
                                                                    } else {
                                                                        if (i19 == 2) {
                                                                            Parcel parcelObtain3 = Parcel.obtain();
                                                                            try {
                                                                                try {
                                                                                    parcelObtain3.unmarshall(blob, 0, blob.length);
                                                                                    parcelObtain3.setDataPosition(0);
                                                                                    c1102iCreateFromParcel = C1102i.CREATOR.createFromParcel(parcelObtain3);
                                                                                    parcelObtain3.recycle();
                                                                                } catch (Throwable th7) {
                                                                                    parcelObtain3.recycle();
                                                                                    throw th7;
                                                                                }
                                                                            } catch (s5.b.a unused9) {
                                                                                C1178s3.m(n11);
                                                                                n11.f6995f.a("Failed to load conditional user property from local database");
                                                                                parcelObtain3.recycle();
                                                                                c1102iCreateFromParcel = null;
                                                                            }
                                                                            if (c1102iCreateFromParcel != null) {
                                                                                arrayList.add(new com.google.android.gms.internal.measurement.J6(c1102iCreateFromParcel, string, j11));
                                                                            }
                                                                        } else if (i19 == 4) {
                                                                            Parcel parcelObtain4 = Parcel.obtain();
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        parcelObtain4.unmarshall(blob, 0, blob.length);
                                                                                        parcelObtain4.setDataPosition(0);
                                                                                        c1223zCreateFromParcel = C1223z.CREATOR.createFromParcel(parcelObtain4);
                                                                                        try {
                                                                                            parcelObtain4.recycle();
                                                                                            if (c1223zCreateFromParcel != null) {
                                                                                                arrayList.add(new com.google.android.gms.internal.measurement.J6(c1223zCreateFromParcel, string, j11));
                                                                                            }
                                                                                        } catch (SQLiteDatabaseLockedException unused10) {
                                                                                            SystemClock.sleep(i17);
                                                                                            i17 += 20;
                                                                                            if (cursorQuery != null) {
                                                                                                cursorQuery.close();
                                                                                            }
                                                                                            if (sQLiteDatabaseM != null) {
                                                                                                sQLiteDatabaseM.close();
                                                                                            }
                                                                                            i18++;
                                                                                            str3 = str3;
                                                                                            str4 = str4;
                                                                                            c1133m2 = c1133m2;
                                                                                            str5 = str5;
                                                                                            c1178s7 = c1178s4;
                                                                                            e14 = e11;
                                                                                            i16 = 5;
                                                                                        } catch (SQLiteFullException e25) {
                                                                                            e = e25;
                                                                                            C1178s3.m(n11);
                                                                                            n11.f6995f.b(e, "Error reading entries from local database");
                                                                                            k6P.f17527d = true;
                                                                                            if (cursorQuery != null) {
                                                                                                cursorQuery.close();
                                                                                            }
                                                                                            if (sQLiteDatabaseM != null) {
                                                                                                sQLiteDatabaseM.close();
                                                                                            }
                                                                                            i18++;
                                                                                            str3 = str3;
                                                                                            str4 = str4;
                                                                                            c1133m2 = c1133m2;
                                                                                            str5 = str5;
                                                                                            c1178s7 = c1178s4;
                                                                                            e14 = e11;
                                                                                            i16 = 5;
                                                                                        } catch (SQLiteException e26) {
                                                                                            e = e26;
                                                                                            if (sQLiteDatabaseM != null) {
                                                                                                if (sQLiteDatabaseM.inTransaction()) {
                                                                                                    sQLiteDatabaseM.endTransaction();
                                                                                                }
                                                                                            }
                                                                                            C1178s3.m(n11);
                                                                                            n11.f6995f.b(e, "Error reading entries from local database");
                                                                                            k6P.f17527d = true;
                                                                                            if (cursorQuery != null) {
                                                                                                cursorQuery.close();
                                                                                            }
                                                                                            if (sQLiteDatabaseM != null) {
                                                                                                sQLiteDatabaseM.close();
                                                                                            }
                                                                                            i18++;
                                                                                            str3 = str3;
                                                                                            str4 = str4;
                                                                                            c1133m2 = c1133m2;
                                                                                            str5 = str5;
                                                                                            c1178s7 = c1178s4;
                                                                                            e14 = e11;
                                                                                            i16 = 5;
                                                                                        }
                                                                                    } catch (s5.b.a unused11) {
                                                                                        C1178s3.m(n11);
                                                                                        n11.f6995f.a("Failed to load default event parameters from local database");
                                                                                        parcelObtain4.recycle();
                                                                                        c1223zCreateFromParcel = null;
                                                                                    }
                                                                                } catch (Throwable th8) {
                                                                                    th = th8;
                                                                                    parcelObtain4.recycle();
                                                                                    throw th;
                                                                                }
                                                                            } catch (s5.b.a unused12) {
                                                                            } catch (Throwable th9) {
                                                                                th = th9;
                                                                            }
                                                                        } else if (i19 == 3) {
                                                                            C1178s3.m(n11);
                                                                            n11.f7003n.a("Skipping app launch break");
                                                                        } else {
                                                                            C1178s3.m(n11);
                                                                            n11.f6995f.a("Unknown record type in local database");
                                                                        }
                                                                        str3 = str3;
                                                                        str4 = str4;
                                                                        c1133m2 = c1133m2;
                                                                        c1191u4 = c1191u2;
                                                                        str5 = str5;
                                                                    }
                                                                }
                                                                str3 = str3;
                                                                str4 = str4;
                                                                c1133m2 = c1133m2;
                                                                c1191u4 = c1191u2;
                                                                str5 = str5;
                                                            } catch (SQLiteDatabaseLockedException unused13) {
                                                                c1133m2 = c1133m2;
                                                            } catch (SQLiteFullException e27) {
                                                                e = e27;
                                                                c1133m2 = c1133m2;
                                                            } catch (SQLiteException e28) {
                                                                e = e28;
                                                                c1133m2 = c1133m2;
                                                            }
                                                        } catch (SQLiteDatabaseLockedException unused14) {
                                                            str4 = str4;
                                                            str5 = str5;
                                                            SystemClock.sleep(i17);
                                                            i17 += 20;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            if (sQLiteDatabaseM != null) {
                                                                sQLiteDatabaseM.close();
                                                            }
                                                            i18++;
                                                            str3 = str3;
                                                            str4 = str4;
                                                            c1133m2 = c1133m2;
                                                            str5 = str5;
                                                            c1178s7 = c1178s4;
                                                            e14 = e11;
                                                            i16 = 5;
                                                        } catch (SQLiteFullException e29) {
                                                            e = e29;
                                                            str4 = str4;
                                                            str5 = str5;
                                                            C1178s3.m(n11);
                                                            n11.f6995f.b(e, "Error reading entries from local database");
                                                            k6P.f17527d = true;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            if (sQLiteDatabaseM != null) {
                                                                sQLiteDatabaseM.close();
                                                            }
                                                            i18++;
                                                            str3 = str3;
                                                            str4 = str4;
                                                            c1133m2 = c1133m2;
                                                            str5 = str5;
                                                            c1178s7 = c1178s4;
                                                            e14 = e11;
                                                            i16 = 5;
                                                        } catch (SQLiteException e30) {
                                                            e = e30;
                                                            str4 = str4;
                                                            str5 = str5;
                                                            if (sQLiteDatabaseM != null) {
                                                                if (sQLiteDatabaseM.inTransaction()) {
                                                                    sQLiteDatabaseM.endTransaction();
                                                                }
                                                            }
                                                            C1178s3.m(n11);
                                                            n11.f6995f.b(e, "Error reading entries from local database");
                                                            k6P.f17527d = true;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            if (sQLiteDatabaseM != null) {
                                                                sQLiteDatabaseM.close();
                                                            }
                                                            i18++;
                                                            str3 = str3;
                                                            str4 = str4;
                                                            c1133m2 = c1133m2;
                                                            str5 = str5;
                                                            c1178s7 = c1178s4;
                                                            e14 = e11;
                                                            i16 = 5;
                                                        }
                                                    } catch (SQLiteDatabaseLockedException unused15) {
                                                        c1133m2 = c1133m2;
                                                        str4 = str4;
                                                        str5 = str5;
                                                    } catch (SQLiteFullException e31) {
                                                        e = e31;
                                                        c1133m2 = c1133m2;
                                                        str4 = str4;
                                                        str5 = str5;
                                                    } catch (SQLiteException e32) {
                                                        e = e32;
                                                        c1133m2 = c1133m2;
                                                        str4 = str4;
                                                        str5 = str5;
                                                    }
                                                } catch (SQLiteDatabaseLockedException unused16) {
                                                    str3 = str3;
                                                } catch (SQLiteFullException e33) {
                                                    e = e33;
                                                    str3 = str3;
                                                } catch (SQLiteException e34) {
                                                    e = e34;
                                                    str3 = str3;
                                                }
                                            }
                                            i11 = 0;
                                            if (sQLiteDatabaseM.delete("messages", "rowid <= ?", new String[]{Long.toString(j14)}) < arrayList.size()) {
                                                C1178s3.m(n11);
                                                n11.f6995f.a("Fewer entries removed from local database than expected");
                                            }
                                            sQLiteDatabaseM.setTransactionSuccessful();
                                            sQLiteDatabaseM.endTransaction();
                                            cursorQuery.close();
                                            sQLiteDatabaseM.close();
                                        } catch (Throwable th10) {
                                            th = th10;
                                            e11 = e14;
                                        }
                                    } catch (Throwable th11) {
                                        th = th11;
                                        c1133m2 = c1133m2;
                                        e11 = e14;
                                        cursorQuery2 = null;
                                    }
                                }
                            } catch (SQLiteDatabaseLockedException unused17) {
                                c1133m2 = c1133m2;
                                c1178s4 = c1178s7;
                                e11 = e14;
                                str3 = str3;
                                str4 = str4;
                                str5 = str5;
                                cursorQuery = null;
                                sQLiteDatabaseM = null;
                            } catch (SQLiteFullException e35) {
                                e = e35;
                                c1133m2 = c1133m2;
                                c1178s4 = c1178s7;
                                e11 = e14;
                                str3 = str3;
                                str4 = str4;
                                str5 = str5;
                                cursorQuery = null;
                                sQLiteDatabaseM = null;
                            } catch (SQLiteException e36) {
                                e = e36;
                                c1133m2 = c1133m2;
                                c1178s4 = c1178s7;
                                e11 = e14;
                                str3 = str3;
                                str4 = str4;
                                str5 = str5;
                                cursorQuery = null;
                                sQLiteDatabaseM = null;
                            } catch (Throwable th12) {
                                th = th12;
                                cursor = null;
                                sQLiteDatabaseM = null;
                            }
                            i18++;
                            str3 = str3;
                            str4 = str4;
                            c1133m2 = c1133m2;
                            str5 = str5;
                            c1178s7 = c1178s4;
                            e14 = e11;
                            i16 = 5;
                        } else {
                            e11 = e14;
                            i11 = 0;
                            C1178s3.m(n11);
                            n11.f6998i.a("Failed to read events from database in reasonable time");
                            arrayList = null;
                        }
                    }
                } else {
                    c1178s3 = c1178s6;
                    bVar = bVar2;
                    e11 = e14;
                    i11 = 0;
                }
                if (arrayList != null) {
                    arrayList2.addAll(arrayList);
                    size = arrayList.size();
                } else {
                    size = i11;
                }
                if (aVar != 0) {
                    e12 = e11;
                    if (size < 100) {
                        arrayList2.add(new com.google.android.gms.internal.measurement.J6(aVar, e12.f6840c, e12.f6847j));
                    }
                } else {
                    e12 = e11;
                }
                size2 = arrayList2.size();
                i12 = i11;
                while (i12 < size2) {
                    j12 = (com.google.android.gms.internal.measurement.J6) arrayList2.get(i12);
                    aVar2 = j12.f17502a;
                    c1191u3 = C1198v2.f7689N0;
                    c1178s5 = c1178s3;
                    c1133m = c1178s5.f7578d;
                    if (c1133m.q(null, c1191u3)) {
                        str2 = j12.f17503b;
                        if (!TextUtils.isEmpty(str2)) {
                            e12 = new E6(e12.f6838a, e12.f6839b, str2, j12.f17504c, e12.f6841d, e12.f6842e, e12.f6843f, e12.f6844g, e12.f6845h, e12.f6846i, e12.f6848k, e12.f6849l, e12.f6850m, e12.f6851n, e12.f6852o, e12.f6853p, e12.f6854q, e12.f6855r, e12.f6856s, e12.f6857t, e12.f6858u, e12.f6859v, e12.f6860w, e12.f6861x, e12.f6862y, e12.f6863z, e12.f6829A, e12.f6830B, e12.f6831C, e12.f6832D, e12.f6833E, e12.f6834F, e12.f6835G, e12.f6836H, e12.f6837I);
                        }
                    }
                    if (c1133m.q(null, C1198v2.f7731f1)) {
                        String str6 = e12.f6838a;
                        C1042a3 c1042a3 = c1178s5.f7579e;
                        C1178s3.k(c1042a3);
                        long jA = c1042a3.f7200o.a();
                        C1743l7 c1743l7 = c1178s5.f7582h;
                        C1178s3.l(c1743l7);
                        c1743l7.g();
                        e12 = new E6(str6, e12.f6839b, e12.f6840c, e12.f6847j, e12.f6841d, e12.f6842e, e12.f6843f, e12.f6844g, e12.f6845h, e12.f6846i, e12.f6848k, e12.f6849l, e12.f6850m, e12.f6851n, e12.f6852o, e12.f6853p, e12.f6854q, e12.f6855r, e12.f6856s, e12.f6857t, e12.f6858u, e12.f6859v, e12.f6860w, e12.f6861x, e12.f6862y, e12.f6863z, e12.f6829A, e12.f6830B, e12.f6831C, e12.f6832D, e12.f6833E, e12.f6834F, jA, c1743l7.f18136d, c1042a3.f7196k.a());
                    }
                    z10 = aVar2 instanceof C;
                    n10 = c1178s5.f7580f;
                    if (z10) {
                        try {
                            bVar.getClass();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                bVar.getClass();
                                jElapsedRealtime = SystemClock.elapsedRealtime();
                                try {
                                    try {
                                        interfaceC1219y2.m1((C) aVar2, e12);
                                        C1178s3.m(n10);
                                        n10.f7003n.a("Logging telemetry for logEvent from database");
                                        J2 j2A = J2.a(c1178s5);
                                        bVar.getClass();
                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                        bVar.getClass();
                                        e13 = e12;
                                        try {
                                            j2A.b(0, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis, jCurrentTimeMillis2);
                                        } catch (RemoteException e37) {
                                            e = e37;
                                            j13 = jCurrentTimeMillis;
                                            C1178s3.m(n10);
                                            n10.f6995f.b(e, "Failed to send event to the service");
                                            if (j13 != 0) {
                                                J2 j2A2 = J2.a(c1178s5);
                                                bVar.getClass();
                                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                                bVar.getClass();
                                                j2A2.b(13, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), j13, jCurrentTimeMillis3);
                                            }
                                        }
                                    } catch (RemoteException e38) {
                                        e = e38;
                                        e13 = e12;
                                        j13 = jCurrentTimeMillis;
                                        C1178s3.m(n10);
                                        n10.f6995f.b(e, "Failed to send event to the service");
                                        if (j13 != 0) {
                                            J2 j2A3 = J2.a(c1178s5);
                                            bVar.getClass();
                                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                                            bVar.getClass();
                                            j2A3.b(13, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), j13, jCurrentTimeMillis4);
                                        }
                                        i12++;
                                        e12 = e13;
                                        size = size;
                                        c1178s3 = c1178s5;
                                    }
                                } catch (RemoteException e39) {
                                    e = e39;
                                }
                            } catch (RemoteException e40) {
                                e = e40;
                                e13 = e12;
                                j13 = jCurrentTimeMillis;
                                jElapsedRealtime = 0;
                            }
                        } catch (RemoteException e41) {
                            e = e41;
                            e13 = e12;
                            jElapsedRealtime = 0;
                            j13 = 0;
                        }
                    } else {
                        e13 = e12;
                        if (aVar2 instanceof u6) {
                            try {
                                interfaceC1219y2.Z0((u6) aVar2, e13);
                            } catch (RemoteException e42) {
                                C1178s3.m(n10);
                                n10.f6995f.b(e42, "Failed to send user property to the service");
                            }
                        } else {
                            if (aVar2 instanceof C1102i) {
                                try {
                                    interfaceC1219y2.n2((C1102i) aVar2, e13);
                                } catch (RemoteException e43) {
                                    C1178s3.m(n10);
                                    n10.f6995f.b(e43, "Failed to send conditional user property to the service");
                                }
                            } else if (c1133m.q(null, c1191u3) || !(aVar2 instanceof C1223z)) {
                                C1178s3.m(n10);
                                n10.f6995f.a("Discarding data. Unrecognized parcel type.");
                            } else {
                                try {
                                    interfaceC1219y2.O0(((C1223z) aVar2).y(), e13);
                                } catch (RemoteException e44) {
                                    C1178s3.m(n10);
                                    n10.f6995f.b(e44, "Failed to send default event parameters to the service");
                                }
                            }
                            i12++;
                            e12 = e13;
                            size = size;
                            c1178s3 = c1178s5;
                        }
                    }
                    i12++;
                    e12 = e13;
                    size = size;
                    c1178s3 = c1178s5;
                }
                i14 = i10 + 1;
                e14 = e12;
                i13 = size;
                c1178s6 = c1178s3;
                bVar2 = bVar;
            }
            i11 = 0;
            arrayList = null;
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
                size = arrayList.size();
            } else {
                size = i11;
            }
            if (aVar != 0) {
                e12 = e11;
                if (size < 100) {
                    arrayList2.add(new com.google.android.gms.internal.measurement.J6(aVar, e12.f6840c, e12.f6847j));
                }
            } else {
                e12 = e11;
            }
            size2 = arrayList2.size();
            i12 = i11;
            while (i12 < size2) {
                j12 = (com.google.android.gms.internal.measurement.J6) arrayList2.get(i12);
                aVar2 = j12.f17502a;
                c1191u3 = C1198v2.f7689N0;
                c1178s5 = c1178s3;
                c1133m = c1178s5.f7578d;
                if (c1133m.q(null, c1191u3)) {
                    str2 = j12.f17503b;
                    if (!TextUtils.isEmpty(str2)) {
                        e12 = new E6(e12.f6838a, e12.f6839b, str2, j12.f17504c, e12.f6841d, e12.f6842e, e12.f6843f, e12.f6844g, e12.f6845h, e12.f6846i, e12.f6848k, e12.f6849l, e12.f6850m, e12.f6851n, e12.f6852o, e12.f6853p, e12.f6854q, e12.f6855r, e12.f6856s, e12.f6857t, e12.f6858u, e12.f6859v, e12.f6860w, e12.f6861x, e12.f6862y, e12.f6863z, e12.f6829A, e12.f6830B, e12.f6831C, e12.f6832D, e12.f6833E, e12.f6834F, e12.f6835G, e12.f6836H, e12.f6837I);
                    }
                }
                if (c1133m.q(null, C1198v2.f7731f1)) {
                    String str7 = e12.f6838a;
                    C1042a3 c1042a4 = c1178s5.f7579e;
                    C1178s3.k(c1042a4);
                    long jA2 = c1042a4.f7200o.a();
                    C1743l7 c1743l8 = c1178s5.f7582h;
                    C1178s3.l(c1743l8);
                    c1743l8.g();
                    e12 = new E6(str7, e12.f6839b, e12.f6840c, e12.f6847j, e12.f6841d, e12.f6842e, e12.f6843f, e12.f6844g, e12.f6845h, e12.f6846i, e12.f6848k, e12.f6849l, e12.f6850m, e12.f6851n, e12.f6852o, e12.f6853p, e12.f6854q, e12.f6855r, e12.f6856s, e12.f6857t, e12.f6858u, e12.f6859v, e12.f6860w, e12.f6861x, e12.f6862y, e12.f6863z, e12.f6829A, e12.f6830B, e12.f6831C, e12.f6832D, e12.f6833E, e12.f6834F, jA2, c1743l8.f18136d, c1042a4.f7196k.a());
                }
                z10 = aVar2 instanceof C;
                n10 = c1178s5.f7580f;
                if (z10) {
                    bVar.getClass();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    bVar.getClass();
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    interfaceC1219y2.m1((C) aVar2, e12);
                    C1178s3.m(n10);
                    n10.f7003n.a("Logging telemetry for logEvent from database");
                    J2 j2A4 = J2.a(c1178s5);
                    bVar.getClass();
                    long jCurrentTimeMillis5 = System.currentTimeMillis();
                    bVar.getClass();
                    e13 = e12;
                    j2A4.b(0, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis, jCurrentTimeMillis5);
                } else {
                    e13 = e12;
                    if (aVar2 instanceof u6) {
                        interfaceC1219y2.Z0((u6) aVar2, e13);
                    } else {
                        if (aVar2 instanceof C1102i) {
                            interfaceC1219y2.n2((C1102i) aVar2, e13);
                        } else if (c1133m.q(null, c1191u3)) {
                            C1178s3.m(n10);
                            n10.f6995f.a("Discarding data. Unrecognized parcel type.");
                        } else {
                            C1178s3.m(n10);
                            n10.f6995f.a("Discarding data. Unrecognized parcel type.");
                        }
                        i12++;
                        e12 = e13;
                        size = size;
                        c1178s3 = c1178s5;
                    }
                }
                i12++;
                e12 = e13;
                size = size;
                c1178s3 = c1178s5;
            }
            i14 = i10 + 1;
            e14 = e12;
            i13 = size;
            c1178s6 = c1178s3;
            bVar2 = bVar;
        }
    }

    public final void B(C1102i c1102i) {
        boolean zN;
        g();
        h();
        C1178s3 c1178s3 = this.f7124a;
        c1178s3.getClass();
        com.google.android.gms.internal.measurement.K6 k6P = c1178s3.p();
        C1178s3 c1178s4 = k6P.f7124a;
        C1178s3.k(c1178s4.f7583i);
        byte[] bArrS = z6.S(c1102i);
        if (bArrS.length > 131072) {
            N2 n10 = c1178s4.f7580f;
            C1178s3.m(n10);
            n10.f6996g.a("Conditional user property too long for local database. Sending directly to service");
            zN = false;
        } else {
            zN = k6P.n(2, bArrS);
        }
        boolean z10 = zN;
        v(new RunnableC1167q5(this, true, x(true), z10, new C1102i(c1102i), c1102i));
    }

    @Override // S5.G1
    public final boolean j() {
        return false;
    }

    public final void k(AtomicReference atomicReference) {
        g();
        h();
        v(new RunnableC1060c5(this, atomicReference, x(false)));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    /* JADX WARN: Code duplicated, block: B:14:0x0055  */
    public final void l(Bundle bundle) {
        boolean z10;
        boolean zN;
        g();
        h();
        C1223z c1223z = new C1223z(bundle);
        t();
        C1178s3 c1178s3 = this.f7124a;
        if (c1178s3.f7578d.q(null, C1198v2.f7689N0)) {
            com.google.android.gms.internal.measurement.K6 k6P = c1178s3.p();
            C1178s3 c1178s4 = k6P.f7124a;
            C1178s3.k(c1178s4.f7583i);
            byte[] bArrS = z6.S(c1223z);
            N2 n10 = c1178s4.f7580f;
            if (bArrS == null) {
                C1178s3.m(n10);
                n10.f6996g.a("Null default event parameters; not writing to database");
            } else {
                if (bArrS.length > 131072) {
                    C1178s3.m(n10);
                    n10.f6996g.a("Default event parameters too long for local database. Sending directly to service");
                } else {
                    zN = k6P.n(4, bArrS);
                }
                if (zN) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            zN = false;
            if (zN) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        v(new RunnableC1124k5(this, true, x(false), z10, c1223z, bundle));
    }

    public final void m() {
        g();
        h();
        if (y()) {
            return;
        }
        if (n()) {
            B5 b10 = this.f6899c;
            H5 h10 = b10.f6768c;
            h10.g();
            Context context = h10.f7124a.f7575a;
            synchronized (b10) {
                try {
                    if (b10.f6766a) {
                        N2 n10 = b10.f6768c.f7124a.f7580f;
                        C1178s3.m(n10);
                        n10.f7003n.a("Connection attempt already in progress");
                        return;
                    } else {
                        if (b10.f6767b != null && (b10.f6767b.isConnecting() || b10.f6767b.isConnected())) {
                            N2 n11 = b10.f6768c.f7124a.f7580f;
                            C1178s3.m(n11);
                            n11.f7003n.a("Already awaiting connection attempt");
                            return;
                        }
                        b10.f6767b = new G2(context, Looper.getMainLooper(), b10, b10);
                        N2 n12 = b10.f6768c.f7124a.f7580f;
                        C1178s3.m(n12);
                        n12.f7003n.a("Connecting to remote service");
                        b10.f6766a = true;
                        C3247p.h(b10.f6767b);
                        b10.f6767b.r();
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C1178s3 c1178s3 = this.f7124a;
        if (c1178s3.f7578d.i()) {
            return;
        }
        List<ResolveInfo> listQueryIntentServices = c1178s3.f7575a.getPackageManager().queryIntentServices(new Intent().setClassName(c1178s3.f7575a, "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            N2 n13 = c1178s3.f7580f;
            C1178s3.m(n13);
            n13.f6995f.a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(c1178s3.f7575a, "com.google.android.gms.measurement.AppMeasurementService"));
        B5 b11 = this.f6899c;
        H5 h11 = b11.f6768c;
        h11.g();
        Context context2 = h11.f7124a.f7575a;
        p355w5.a aVarB = p355w5.a.b();
        synchronized (b11) {
            try {
                if (b11.f6766a) {
                    N2 n14 = b11.f6768c.f7124a.f7580f;
                    C1178s3.m(n14);
                    n14.f7003n.a("Connection attempt already in progress");
                } else {
                    H5 h12 = b11.f6768c;
                    N2 n15 = h12.f7124a.f7580f;
                    C1178s3.m(n15);
                    n15.f7003n.a("Using local app measurement service");
                    b11.f6766a = true;
                    aVarB.a(context2, intent, h12.f6899c, 129);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean n() {
        g();
        h();
        if (this.f6901e == null) {
            g();
            h();
            C1178s3 c1178s3 = this.f7124a;
            C1042a3 c1042a3 = c1178s3.f7579e;
            C1178s3.k(c1042a3);
            c1042a3.g();
            boolean z10 = false;
            Boolean boolValueOf = !c1042a3.l().contains("use_service") ? null : Boolean.valueOf(c1042a3.l().getBoolean("use_service", false));
            boolean z11 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                D2 d2S = this.f7124a.s();
                d2S.h();
                if (d2S.f6800n == 1) {
                    z10 = true;
                } else {
                    N2 n10 = c1178s3.f7580f;
                    C1178s3.m(n10);
                    n10.f7003n.a("Checking service availability");
                    z6 z6Var = c1178s3.f7583i;
                    C1178s3.k(z6Var);
                    int iC = C3129f.f33903b.c(z6Var.f7124a.f7575a, 12451000);
                    if (iC == 0) {
                        N2 n11 = c1178s3.f7580f;
                        C1178s3.m(n11);
                        n11.f7003n.a("Service available");
                    } else if (iC == 1) {
                        N2 n12 = c1178s3.f7580f;
                        C1178s3.m(n12);
                        n12.f7003n.a("Service missing");
                    } else if (iC != 2) {
                        if (iC == 3) {
                            N2 n13 = c1178s3.f7580f;
                            C1178s3.m(n13);
                            n13.f6998i.a("Service disabled");
                        } else if (iC == 9) {
                            N2 n14 = c1178s3.f7580f;
                            C1178s3.m(n14);
                            n14.f6998i.a("Service invalid");
                        } else if (iC != 18) {
                            N2 n15 = c1178s3.f7580f;
                            C1178s3.m(n15);
                            n15.f6998i.b(Integer.valueOf(iC), "Unexpected service status");
                        } else {
                            N2 n16 = c1178s3.f7580f;
                            C1178s3.m(n16);
                            n16.f6998i.a("Service updating");
                        }
                        z11 = false;
                    } else {
                        N2 n17 = c1178s3.f7580f;
                        C1178s3.m(n17);
                        n17.f7002m.a("Service container out of date");
                        z6 z6Var2 = c1178s3.f7583i;
                        C1178s3.k(z6Var2);
                        if (z6Var2.U() >= 17443) {
                            z10 = boolValueOf == null;
                            z11 = false;
                        }
                    }
                    z10 = true;
                }
                if (!z10 && c1178s3.f7578d.i()) {
                    N2 n18 = c1178s3.f7580f;
                    C1178s3.m(n18);
                    n18.f6995f.a("No way to upload. Consider using the full version of Analytics");
                } else if (z11) {
                    C1042a3 c1042a4 = c1178s3.f7579e;
                    C1178s3.k(c1042a4);
                    c1042a4.g();
                    SharedPreferences.Editor editorEdit = c1042a4.l().edit();
                    editorEdit.putBoolean("use_service", z10);
                    editorEdit.apply();
                }
                z11 = z10;
            }
            this.f6901e = Boolean.valueOf(z11);
        }
        return this.f6901e.booleanValue();
    }

    public final void o() {
        g();
        h();
        B5 b10 = this.f6899c;
        if (b10.f6767b != null && (b10.f6767b.isConnected() || b10.f6767b.isConnecting())) {
            b10.f6767b.disconnect();
        }
        b10.f6767b = null;
        try {
            p355w5.a.b().c(this.f7124a.f7575a, b10);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f6900d = null;
    }

    public final boolean p() {
        g();
        h();
        if (!n()) {
            return true;
        }
        z6 z6Var = this.f7124a.f7583i;
        C1178s3.k(z6Var);
        return z6Var.U() >= ((Integer) C1198v2.f7679I0.a(null)).intValue();
    }

    public final boolean q() {
        g();
        h();
        if (!n()) {
            return true;
        }
        z6 z6Var = this.f7124a.f7583i;
        C1178s3.k(z6Var);
        return z6Var.U() >= 234200;
    }

    public final boolean r() {
        g();
        h();
        if (!n()) {
            return true;
        }
        z6 z6Var = this.f7124a.f7583i;
        C1178s3.k(z6Var);
        return z6Var.U() >= 241200;
    }

    public final void s(ComponentName componentName) {
        g();
        if (this.f6900d != null) {
            this.f6900d = null;
            N2 n10 = this.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f7003n.b(componentName, "Disconnected from device MeasurementService");
            g();
            m();
        }
    }

    public final void t() {
        this.f7124a.getClass();
    }

    public final void u() {
        g();
        R5 r10 = this.f6904h;
        ((p370x5.b) r10.f7079a).getClass();
        r10.f7080b = SystemClock.elapsedRealtime();
        this.f7124a.getClass();
        this.f6902f.b(((Long) C1198v2.f7739i0.a(null)).longValue());
    }

    public final void v(Runnable runnable) {
        g();
        if (y()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.f6905i;
        long size = arrayList.size();
        C1178s3 c1178s3 = this.f7124a;
        c1178s3.getClass();
        if (size >= 1000) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.a("Discarding data. Max runnable queue size reached");
        } else {
            arrayList.add(runnable);
            this.f6906j.b(C2527f4.b.f24736b);
            m();
        }
    }

    public final void w() {
        g();
        C1178s3 c1178s3 = this.f7124a;
        N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        ArrayList arrayList = this.f6905i;
        n10.f7003n.b(Integer.valueOf(arrayList.size()), "Processing queued up service tasks");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e10) {
                N2 n11 = c1178s3.f7580f;
                C1178s3.m(n11);
                n11.f6995f.b(e10, "Task exception while flushing queue");
            }
        }
        arrayList.clear();
        this.f6906j.d();
    }

    public final E6 x(boolean z10) {
        long jAbs;
        Pair pair;
        C1178s3 c1178s3 = this.f7124a;
        c1178s3.getClass();
        D2 d2S = c1178s3.s();
        String string = null;
        if (z10) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            C1178s3 c1178s4 = n10.f7124a;
            C1042a3 c1042a3 = c1178s4.f7579e;
            C1178s3.k(c1042a3);
            if (c1042a3.f7190e != null) {
                C1042a3 c1042a4 = c1178s4.f7579e;
                C1178s3.k(c1042a4);
                Y2 y10 = c1042a4.f7190e;
                C1042a3 c1042a5 = y10.f7157e;
                c1042a5.g();
                c1042a5.g();
                long j10 = y10.f7157e.l().getLong(y10.f7153a, 0L);
                if (j10 == 0) {
                    y10.a();
                    jAbs = 0;
                } else {
                    c1042a5.f7124a.f7585k.getClass();
                    jAbs = Math.abs(j10 - System.currentTimeMillis());
                }
                long j11 = y10.f7156d;
                if (jAbs < j11) {
                    pair = null;
                } else if (jAbs > j11 + j11) {
                    y10.a();
                    pair = null;
                } else {
                    String string2 = c1042a5.l().getString(y10.f7155c, null);
                    long j12 = c1042a5.l().getLong(y10.f7154b, 0L);
                    y10.a();
                    pair = (string2 == null || j12 <= 0) ? C1042a3.f7187x : new Pair(string2, Long.valueOf(j12));
                }
                if (pair != null && pair != C1042a3.f7187x) {
                    String strValueOf = String.valueOf(pair.second);
                    String str = (String) pair.first;
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + String.valueOf(str).length());
                    sb2.append(strValueOf);
                    sb2.append(':');
                    sb2.append(str);
                    string = sb2.toString();
                }
            }
        }
        return d2S.k(string);
    }

    public final boolean y() {
        g();
        h();
        return this.f6900d != null;
    }

    public final void z(@NonNull final List list) {
        g();
        h();
        if (this.f7124a.f7578d.q(null, C1198v2.f7695Q0)) {
            final E6 e6X = x(true);
            v(new Runnable() { // from class: S5.D5
                @Override // java.lang.Runnable
                public final void run() {
                    E6 e10 = e6X;
                    List list2 = list;
                    H5 h10 = this.f6812a;
                    InterfaceC1219y2 interfaceC1219y2 = h10.f6900d;
                    C1178s3 c1178s3 = h10.f7124a;
                    if (interfaceC1219y2 == null) {
                        N2 n10 = c1178s3.f7580f;
                        C1178s3.m(n10);
                        n10.f6995f.a("Discarding data. Failed to record diagnostic signal.");
                        return;
                    }
                    h10.g();
                    h10.h();
                    if (h10.n()) {
                        z6 z6Var = c1178s3.f7583i;
                        C1178s3.k(z6Var);
                        if (z6Var.U() < 261300) {
                            N2 n11 = c1178s3.f7580f;
                            C1178s3.m(n11);
                            n11.f6998i.a("Discarding data. Service does not support recordDiagnosticSignals.");
                            return;
                        }
                    }
                    try {
                        interfaceC1219y2.F(e10, list2);
                        h10.u();
                    } catch (RemoteException e11) {
                        N2 n12 = c1178s3.f7580f;
                        C1178s3.m(n12);
                        n12.f6995f.b(e11, "Failed to record diagnostic signal, exception");
                    }
                }
            });
        }
    }
}
