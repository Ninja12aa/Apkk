package g3;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.util.ArrayList;
import java.util.Objects;

/* renamed from: g3.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1398r0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9753S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ V1 f9754T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ BinderC1413w0 f9755U;

    public RunnableC1398r0(BinderC1413w0 binderC1413w0, V1 v1, int i5) {
        this.f9753S = i5;
        switch (i5) {
            case 1:
                this.f9754T = v1;
                Objects.requireNonNull(binderC1413w0);
                this.f9755U = binderC1413w0;
                break;
            case 2:
                this.f9755U = binderC1413w0;
                this.f9754T = v1;
                break;
            default:
                this.f9754T = v1;
                Objects.requireNonNull(binderC1413w0);
                this.f9755U = binderC1413w0;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9753S) {
            case 0:
                BinderC1413w0 binderC1413w0 = this.f9755U;
                binderC1413w0.f9794c.V();
                binderC1413w0.f9794c.Y(this.f9754T);
                break;
            case 1:
                BinderC1413w0 binderC1413w02 = this.f9755U;
                binderC1413w02.f9794c.V();
                N1 n12 = binderC1413w02.f9794c;
                if (n12.q0 != null) {
                    ArrayList arrayList = new ArrayList();
                    n12.f9240r0 = arrayList;
                    arrayList.addAll(n12.q0);
                }
                C1383m c1383m = n12.f9220U;
                N1.T(c1383m);
                C1396q0 c1396q0 = (C1396q0) c1383m.f2277S;
                V1 v1 = this.f9754T;
                String str = v1.f9349S;
                F2.C.h(str);
                F2.C.e(str);
                c1383m.C();
                c1383m.D();
                try {
                    SQLiteDatabase t02 = c1383m.t0();
                    String[] strArr = {str};
                    int delete = t02.delete("apps", "app_id=?", strArr) + t02.delete("events", "app_id=?", strArr) + t02.delete("events_snapshot", "app_id=?", strArr) + t02.delete("user_attributes", "app_id=?", strArr) + t02.delete("conditional_properties", "app_id=?", strArr) + t02.delete("raw_events", "app_id=?", strArr) + t02.delete("raw_events_metadata", "app_id=?", strArr) + t02.delete("queue", "app_id=?", strArr) + t02.delete("audience_filter_values", "app_id=?", strArr) + t02.delete("main_event_params", "app_id=?", strArr) + t02.delete("default_event_params", "app_id=?", strArr) + t02.delete("trigger_uris", "app_id=?", strArr) + t02.delete("upload_queue", "app_id=?", strArr);
                    if (c1396q0.f9711V.N(null, G.f9118c1)) {
                        delete += t02.delete("no_data_mode_events", "app_id=?", strArr);
                    }
                    int delete2 = delete + t02.delete("diagnostic_signals", "app_id=?", strArr);
                    if (delete2 > 0) {
                        X x6 = c1396q0.f9713X;
                        C1396q0.i(x6);
                        x6.f9403f0.c(str, "Reset analytics data. app, records", Integer.valueOf(delete2));
                    }
                } catch (SQLiteException e6) {
                    X x7 = c1396q0.f9713X;
                    C1396q0.i(x7);
                    x7.f9395X.c(X.K(str), "Error resetting analytics data. appId, error", e6);
                }
                if (v1.f9356Z) {
                    n12.Y(v1);
                    break;
                }
                break;
            default:
                N1 n13 = this.f9755U.f9794c;
                n13.V();
                n13.n0(this.f9754T);
                break;
        }
    }
}
