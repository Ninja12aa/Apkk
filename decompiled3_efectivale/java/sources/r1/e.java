package r1;

import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class e {
    public static void a(Status status, com.google.android.gms.tasks.d dVar) {
        b(status, null, dVar);
    }

    public static void b(Status status, Object obj, com.google.android.gms.tasks.d dVar) {
        if (status.x0()) {
            dVar.c(obj);
        } else {
            dVar.b(t1.a.a(status));
        }
    }
}
