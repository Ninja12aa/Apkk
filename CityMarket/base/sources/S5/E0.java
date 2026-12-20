package S5;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.C1574b7;
import com.google.android.gms.internal.measurement.C1693i7;
import com.google.android.gms.internal.measurement.V6;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class E0 extends C1080f1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p080f0.a f6818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p080f0.a f6819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6820d;

    public E0(C1178s3 c1178s3) {
        super(c1178s3);
        this.f6819c = new p080f0.a();
        this.f6818b = new p080f0.a();
    }

    public final void h(long j10, String str) {
        C1178s3 c1178s3 = this.f7124a;
        if (str == null || str.length() == 0) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.a("Ad unit id must be a non-empty string");
        } else {
            V6 v10 = c1178s3.f7581g;
            C1178s3.m(v10);
            v10.q(new RunnableC1038a(this, str, j10));
        }
    }

    public final void i(long j10, String str) {
        C1178s3 c1178s3 = this.f7124a;
        if (str == null || str.length() == 0) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.a("Ad unit id must be a non-empty string");
        } else {
            V6 v10 = c1178s3.f7581g;
            C1178s3.m(v10);
            v10.q(new B(this, str, j10));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(long j10) {
        C1693i7 c1693i7 = this.f7124a.f7586l;
        C1178s3.l(c1693i7);
        C1574b7 c1574b7N = c1693i7.n(false);
        p080f0.a aVar = this.f6818b;
        for (String str : (f0.a.c) aVar.keySet()) {
            l(str, j10 - ((Long) aVar.get(str)).longValue(), c1574b7N);
        }
        if (!aVar.isEmpty()) {
            k(j10 - this.f6820d, c1574b7N);
        }
        m(j10);
    }

    public final void k(long j10, C1574b7 c1574b7) {
        C1178s3 c1178s3 = this.f7124a;
        if (c1574b7 == null) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f7003n.a("Not logging ad exposure. No active activity");
        } else {
            if (j10 < 1000) {
                N2 n11 = c1178s3.f7580f;
                C1178s3.m(n11);
                n11.f7003n.b(Long.valueOf(j10), "Not logging ad exposure. Less than 1000 ms. exposure");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j10);
            z6.i0(c1574b7, bundle, true);
            R4 r10 = c1178s3.f7587m;
            C1178s3.l(r10);
            r10.r("am", "_xa", bundle);
        }
    }

    public final void l(String str, long j10, C1574b7 c1574b7) {
        C1178s3 c1178s3 = this.f7124a;
        if (c1574b7 == null) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f7003n.a("Not logging ad unit exposure. No active activity");
        } else {
            if (j10 < 1000) {
                N2 n11 = c1178s3.f7580f;
                C1178s3.m(n11);
                n11.f7003n.b(Long.valueOf(j10), "Not logging ad unit exposure. Less than 1000 ms. exposure");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j10);
            z6.i0(c1574b7, bundle, true);
            R4 r10 = c1178s3.f7587m;
            C1178s3.l(r10);
            r10.r("am", "_xu", bundle);
        }
    }

    public final void m(long j10) {
        p080f0.a aVar = this.f6818b;
        Iterator it = ((f0.a.c) aVar.keySet()).iterator();
        while (it.hasNext()) {
            aVar.put((String) it.next(), Long.valueOf(j10));
        }
        if (aVar.isEmpty()) {
            return;
        }
        this.f6820d = j10;
    }
}
