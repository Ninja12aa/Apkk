package S5;

import com.google.android.gms.internal.measurement.InterfaceC1681hc;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: S5.h3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1098h3 implements InterfaceC1681hc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1151o3 f7355a;

    public C1098h3(C1151o3 c1151o3) {
        Objects.requireNonNull(c1151o3);
        this.f7355a = c1151o3;
    }

    public final void a(int i10, String str, List list, boolean z10, boolean z11) {
        L2 l9;
        int i11 = i10 - 1;
        C1151o3 c1151o3 = this.f7355a;
        if (i11 == 0) {
            N2 n10 = c1151o3.f7124a.f7580f;
            C1178s3.m(n10);
            l9 = n10.f7002m;
        } else if (i11 != 1) {
            if (i11 == 3) {
                N2 n11 = c1151o3.f7124a.f7580f;
                C1178s3.m(n11);
                l9 = n11.f7003n;
            } else if (i11 != 4) {
                N2 n12 = c1151o3.f7124a.f7580f;
                C1178s3.m(n12);
                l9 = n12.f7001l;
            } else if (z10) {
                N2 n13 = c1151o3.f7124a.f7580f;
                C1178s3.m(n13);
                l9 = n13.f6999j;
            } else if (z11) {
                N2 n14 = c1151o3.f7124a.f7580f;
                C1178s3.m(n14);
                l9 = n14.f6998i;
            } else {
                N2 n15 = c1151o3.f7124a.f7580f;
                C1178s3.m(n15);
                l9 = n15.f7000k;
            }
        } else if (z10) {
            N2 n16 = c1151o3.f7124a.f7580f;
            C1178s3.m(n16);
            l9 = n16.f6996g;
        } else if (z11) {
            N2 n17 = c1151o3.f7124a.f7580f;
            C1178s3.m(n17);
            l9 = n17.f6995f;
        } else {
            N2 n18 = c1151o3.f7124a.f7580f;
            C1178s3.m(n18);
            l9 = n18.f6997h;
        }
        int size = list.size();
        if (size == 1) {
            l9.b(list.get(0), str);
            return;
        }
        if (size == 2) {
            l9.c(list.get(0), list.get(1), str);
        } else if (size != 3) {
            l9.a(str);
        } else {
            l9.d(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
