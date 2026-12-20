package p259q5;

import W5.C1246k;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import p275r5.C3233b;

/* JADX INFO: renamed from: q5.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3220u {
    public static <ResultT> void a(@NonNull Status status, ResultT resultt, @NonNull C1246k<ResultT> c1246k) {
        if (status.t()) {
            c1246k.b(resultt);
        } else {
            c1246k.a(C3233b.a(status));
        }
    }

    public static void b(@NonNull Status status, Object obj, @NonNull C1246k c1246k) {
        if (status.t()) {
            c1246k.f8920a.o(obj);
        } else {
            c1246k.c(C3233b.a(status));
        }
    }
}
