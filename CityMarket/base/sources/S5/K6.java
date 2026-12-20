package S5;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.E8;
import com.google.android.gms.internal.measurement.F8;
import com.google.android.gms.internal.measurement.J8;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class K6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F8 f6964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f6965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1070e f6967d;

    public /* synthetic */ K6(C1070e c1070e, byte[] bArr) {
        Objects.requireNonNull(c1070e);
        this.f6967d = c1070e;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x01c8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v4 */
    public final F8 a(F8 f10, String str) {
        ?? r10;
        Cursor cursorRawQuery;
        Pair pairCreate;
        Object obj;
        String strE = f10.E();
        List listB = f10.B();
        C1070e c1070e = this.f6967d;
        p6 p6Var = c1070e.f7088b;
        p6Var.k0();
        J8 j8U = t6.u(f10, "_eid");
        Long l9 = (Long) (j8U == null ? null : t6.B(j8U));
        if (l9 != null) {
            boolean zEquals = strE.equals("_ep");
            C1178s3 c1178s3 = c1070e.f7124a;
            if (zEquals) {
                p6Var.k0();
                J8 j8U2 = t6.u(f10, "_en");
                String str2 = (String) (j8U2 == null ? null : t6.B(j8U2));
                if (TextUtils.isEmpty(str2)) {
                    N2 n10 = c1178s3.f7580f;
                    C1178s3.m(n10);
                    n10.f6996g.b(l9, "Extra parameter without an event name. eventId");
                    return null;
                }
                F8 f11 = this.f6964a;
                p6 p6Var2 = c1070e.f7088b;
                if (f11 == null || this.f6965b == null || l9.longValue() != this.f6965b.longValue()) {
                    com.google.android.gms.internal.measurement.G6 g10 = p6Var.f7507c;
                    p6.V(g10);
                    C1178s3 c1178s4 = g10.f7124a;
                    g10.g();
                    g10.i();
                    try {
                        try {
                            cursorRawQuery = g10.Z().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, l9.toString()});
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    try {
                                        pairCreate = Pair.create((F8) ((E8) t6.T(F8.P(), cursorRawQuery.getBlob(0))).p(), Long.valueOf(cursorRawQuery.getLong(1)));
                                        cursorRawQuery.close();
                                    } catch (IOException e10) {
                                        N2 n11 = c1178s4.f7580f;
                                        C1178s3.m(n11);
                                        n11.f6995f.d("Failed to merge main event. appId, eventId", N2.p(str), l9, e10);
                                        cursorRawQuery.close();
                                        pairCreate = null;
                                    }
                                } else {
                                    N2 n12 = c1178s4.f7580f;
                                    C1178s3.m(n12);
                                    n12.f7003n.a("Main event not found");
                                    cursorRawQuery.close();
                                    pairCreate = null;
                                }
                            } catch (SQLiteException e11) {
                                e = e11;
                                N2 n13 = c1178s4.f7580f;
                                C1178s3.m(n13);
                                n13.f6995f.b(e, "Error selecting main event");
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                                pairCreate = null;
                                if (pairCreate != null) {
                                }
                                N2 n14 = c1178s3.f7580f;
                                C1178s3.m(n14);
                                n14.f6996g.c(str2, l9, "Extra parameter without existing main event. eventName, eventId");
                                return null;
                            }
                        } catch (Throwable th) {
                            th = th;
                            r10 = p6Var;
                            if (r10 != 0) {
                                r10.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e12) {
                        e = e12;
                        cursorRawQuery = null;
                    } catch (Throwable th2) {
                        th = th2;
                        r10 = 0;
                        if (r10 != 0) {
                            r10.close();
                        }
                        throw th;
                    }
                    if (pairCreate != null || (obj = pairCreate.first) == null) {
                        N2 n15 = c1178s3.f7580f;
                        C1178s3.m(n15);
                        n15.f6996g.c(str2, l9, "Extra parameter without existing main event. eventName, eventId");
                        return null;
                    }
                    this.f6964a = (F8) obj;
                    this.f6966c = ((Long) pairCreate.second).longValue();
                    p6Var2.k0();
                    this.f6965b = (Long) t6.w(this.f6964a, "_eid");
                }
                long j10 = this.f6966c - 1;
                this.f6966c = j10;
                if (j10 <= 0) {
                    com.google.android.gms.internal.measurement.G6 g11 = p6Var2.f7507c;
                    p6.V(g11);
                    g11.g();
                    C1178s3 c1178s5 = g11.f7124a;
                    N2 n16 = c1178s5.f7580f;
                    C1178s3.m(n16);
                    n16.f7003n.b(str, "Clearing complex main event info. appId");
                    try {
                        g11.Z().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                    } catch (SQLiteException e13) {
                        N2 n17 = c1178s5.f7580f;
                        C1178s3.m(n17);
                        n17.f6995f.b(e13, "Error clearing complex main event");
                    }
                } else {
                    com.google.android.gms.internal.measurement.G6 g12 = p6Var2.f7507c;
                    p6.V(g12);
                    g12.N(str, l9, this.f6966c, this.f6964a);
                }
                ArrayList arrayList = new ArrayList();
                for (J8 j11 : this.f6964a.B()) {
                    p6Var2.k0();
                    if (t6.u(f10, j11.z()) == null) {
                        arrayList.add(j11);
                    }
                }
                if (arrayList.isEmpty()) {
                    N2 n18 = c1178s3.f7580f;
                    C1178s3.m(n18);
                    n18.f6996g.b(str2, "No unique parameters in main event. eventName");
                } else {
                    arrayList.addAll(listB);
                    listB = arrayList;
                }
                strE = str2;
            } else {
                this.f6965b = l9;
                this.f6964a = f10;
                p6Var.k0();
                Serializable serializableW = t6.w(f10, "_epc");
                long jLongValue = ((Long) (serializableW != null ? serializableW : 0L)).longValue();
                this.f6966c = jLongValue;
                if (jLongValue <= 0) {
                    N2 n19 = c1178s3.f7580f;
                    C1178s3.m(n19);
                    n19.f6996g.b(strE, "Complex event with zero extra param count. eventName");
                } else {
                    com.google.android.gms.internal.measurement.G6 g13 = p6Var.f7507c;
                    p6.V(g13);
                    g13.N(str, l9, this.f6966c, f10);
                }
            }
        }
        E8 e14 = (E8) f10.p();
        e14.z(strE);
        e14.m();
        ((F8) e14.f17495b).T();
        e14.m();
        ((F8) e14.f17495b).S(listB);
        return (F8) e14.p();
    }
}
