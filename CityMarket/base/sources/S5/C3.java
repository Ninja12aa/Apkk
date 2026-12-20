package S5;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.util.ArrayList;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E6 f6778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U3 f6779b;

    public C3(U3 u10, E6 e10) {
        this.f6778a = e10;
        Objects.requireNonNull(u10);
        this.f6779b = u10;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        U3 u10 = this.f6779b;
        u10.f7108e.W();
        p6 p6Var = u10.f7108e;
        if (p6Var.f7530z != null) {
            ArrayList arrayList = new ArrayList();
            p6Var.f7494A = arrayList;
            arrayList.addAll(p6Var.f7530z);
        }
        com.google.android.gms.internal.measurement.G6 g10 = p6Var.f7507c;
        p6.V(g10);
        C1178s3 c1178s3 = g10.f7124a;
        E6 e10 = this.f6778a;
        String str = e10.f6838a;
        C3247p.h(str);
        C3247p.e(str);
        g10.g();
        g10.i();
        try {
            SQLiteDatabase sQLiteDatabaseZ = g10.Z();
            String[] strArr = {str};
            int iDelete = sQLiteDatabaseZ.delete("apps", "app_id=?", strArr) + sQLiteDatabaseZ.delete("events", "app_id=?", strArr) + sQLiteDatabaseZ.delete("events_snapshot", "app_id=?", strArr) + sQLiteDatabaseZ.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseZ.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseZ.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseZ.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseZ.delete("queue", "app_id=?", strArr) + sQLiteDatabaseZ.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseZ.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseZ.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseZ.delete("trigger_uris", "app_id=?", strArr) + sQLiteDatabaseZ.delete("upload_queue", "app_id=?", strArr) + sQLiteDatabaseZ.delete("diagnostic_signals", "app_id=?", strArr);
            if (iDelete > 0) {
                N2 n10 = c1178s3.f7580f;
                C1178s3.m(n10);
                n10.f7003n.c(str, Integer.valueOf(iDelete), "Reset analytics data. app, records");
            }
        } catch (SQLiteException e11) {
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6995f.c(N2.p(str), e11, "Error resetting analytics data. appId, error");
        }
        if (e10.f6845h) {
            p6Var.Z(e10);
        }
    }
}
