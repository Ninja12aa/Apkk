package r1;

import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
