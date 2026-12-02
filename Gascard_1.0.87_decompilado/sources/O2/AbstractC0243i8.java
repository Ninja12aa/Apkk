package O2;

import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.i8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0243i8 {
    public static void a(Status status, Object obj, b3.j jVar) {
        if (status.b()) {
            jVar.b(obj);
        } else {
            jVar.a(v2.v.l(status));
        }
    }

    public static boolean b(Status status, Object obj, b3.j jVar) {
        if (status.b()) {
            return jVar.f6233a.r(obj);
        }
        return jVar.c(v2.v.l(status));
    }
}
