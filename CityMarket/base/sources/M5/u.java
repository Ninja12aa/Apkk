package M5;

import W5.C1246k;
import X5.C1262b;
import X5.C1269i;
import com.google.android.gms.common.api.Status;
import p275r5.C3233b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class u extends t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1246k f4666e;

    public u(C1246k c1246k) {
        this.f4666e = c1246k;
    }

    @Override // M5.t, M5.r
    public final void e0(Status status, C1269i c1269i) {
        int i10 = C1262b.f9445c;
        boolean zT = status.t();
        C1246k c1246k = this.f4666e;
        if (zT) {
            c1246k.b(c1269i);
        } else {
            c1246k.a(C3233b.a(status));
        }
    }
}
