package Q2;

import O2.AbstractC0243i8;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f extends h {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b3.j f3858e;

    public f(b3.j jVar) {
        this.f3858e = jVar;
    }

    @Override // Q2.h, Q2.c
    public final void e(Status status, int i6) {
        boolean b6 = status.b();
        b3.j jVar = this.f3858e;
        if (b6 && i6 == 3) {
            AbstractC0243i8.b(Status.f6533Z, null, jVar);
        } else if (i6 == 1) {
            AbstractC0243i8.b(status, 2, jVar);
        } else {
            AbstractC0243i8.b(status, Integer.valueOf(i6), jVar);
        }
    }
}
