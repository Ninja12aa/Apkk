package Q;

import D.EnumC0104s;
import D.EnumC0106t;
import D.EnumC0108u;
import D.InterfaceC0110v;
import D.V0;
import F2.C;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.internal.measurement.C0996x4;
import com.google.android.gms.internal.measurement.C1005y4;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import g3.C1377k;
import g3.C1383m;
import g3.C1396q0;
import g3.P1;
import g3.X;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class h implements InterfaceC0110v {

    /* renamed from: S, reason: collision with root package name */
    public long f2926S;

    /* renamed from: T, reason: collision with root package name */
    public final Object f2927T;

    /* renamed from: U, reason: collision with root package name */
    public final Object f2928U;

    public h(C1383m c1383m, String str) {
        Objects.requireNonNull(c1383m);
        this.f2928U = c1383m;
        C.e(str);
        this.f2927T = str;
        this.f2926S = -1L;
    }

    @Override // D.InterfaceC0110v
    public V0 b() {
        return (V0) this.f2928U;
    }

    @Override // D.InterfaceC0110v
    public long c() {
        InterfaceC0110v interfaceC0110v = (InterfaceC0110v) this.f2927T;
        if (interfaceC0110v != null) {
            return interfaceC0110v.c();
        }
        long j = this.f2926S;
        if (j != -1) {
            return j;
        }
        throw new IllegalStateException("No timestamp is available.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    public List d() {
        ArrayList arrayList;
        C1383m c1383m = (C1383m) this.f2928U;
        ArrayList arrayList2 = new ArrayList();
        String valueOf = String.valueOf(this.f2926S);
        String str = (String) this.f2927T;
        Cursor cursor = null;
        try {
            try {
                cursor = c1383m.t0().query("raw_events", new String[]{"rowid", Constants.NAME, io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, "metadata_fingerprint", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "realtime", "elapsed_time"}, "app_id = ? and rowid > ?", new String[]{str, valueOf}, null, null, "rowid", "1000");
                if (cursor.moveToFirst()) {
                    do {
                        long j = cursor.getLong(0);
                        long j6 = cursor.getLong(3);
                        boolean z2 = cursor.getLong(5) == 1;
                        long j7 = cursor.getLong(6);
                        byte[] blob = cursor.getBlob(4);
                        if (j > this.f2926S) {
                            this.f2926S = j;
                        }
                        try {
                            C0996x4 c0996x4 = (C0996x4) P1.n0(C1005y4.J(), blob);
                            String string = cursor.getString(1);
                            if (string == null) {
                                string = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                            }
                            c0996x4.r(string);
                            long j8 = cursor.getLong(2);
                            c0996x4.e();
                            ((C1005y4) c0996x4.f7348T).Q(j8);
                            c0996x4.e();
                            ((C1005y4) c0996x4.f7348T).t(j7);
                            arrayList2.add(new C1377k(j, j6, z2, (C1005y4) c0996x4.h()));
                        } catch (IOException e6) {
                            X x6 = ((C1396q0) c1383m.f2277S).f9713X;
                            C1396q0.i(x6);
                            x6.f9395X.c(X.K(str), "Data loss. Failed to merge raw event. appId", e6);
                        }
                    } while (cursor.moveToNext());
                } else {
                    arrayList = Collections.EMPTY_LIST;
                }
            } finally {
                if (0 != 0) {
                    cursor.close();
                }
            }
        } catch (SQLiteException e7) {
            X x7 = ((C1396q0) c1383m.f2277S).f9713X;
            C1396q0.i(x7);
            x7.f9395X.c(X.K(str), "Data loss. Error querying raw events batch. appId", e7);
            arrayList = arrayList2;
        }
        return arrayList;
    }

    @Override // D.InterfaceC0110v
    public EnumC0104s i() {
        InterfaceC0110v interfaceC0110v = (InterfaceC0110v) this.f2927T;
        return interfaceC0110v != null ? interfaceC0110v.i() : EnumC0104s.f1161S;
    }

    @Override // D.InterfaceC0110v
    public EnumC0108u k() {
        InterfaceC0110v interfaceC0110v = (InterfaceC0110v) this.f2927T;
        return interfaceC0110v != null ? interfaceC0110v.k() : EnumC0108u.f1176S;
    }

    @Override // D.InterfaceC0110v
    public int l() {
        InterfaceC0110v interfaceC0110v = (InterfaceC0110v) this.f2927T;
        if (interfaceC0110v != null) {
            return interfaceC0110v.l();
        }
        return 1;
    }

    @Override // D.InterfaceC0110v
    public EnumC0106t p() {
        InterfaceC0110v interfaceC0110v = (InterfaceC0110v) this.f2927T;
        return interfaceC0110v != null ? interfaceC0110v.p() : EnumC0106t.f1168S;
    }

    public h(C1383m c1383m, String str, long j) {
        Objects.requireNonNull(c1383m);
        this.f2928U = c1383m;
        C.e(str);
        this.f2927T = str;
        this.f2926S = c1383m.Z("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str, String.valueOf(j)}, -1L);
    }

    public h(InterfaceC0110v interfaceC0110v, V0 v02, long j) {
        this.f2927T = interfaceC0110v;
        this.f2928U = v02;
        this.f2926S = j;
    }
}
