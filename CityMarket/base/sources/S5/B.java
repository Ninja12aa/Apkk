package S5;

import com.google.android.gms.internal.measurement.C1574b7;
import com.google.android.gms.internal.measurement.C1693i7;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class B implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f6753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f6754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E0 f6755c;

    public B(E0 e10, String str, long j10) {
        this.f6753a = str;
        this.f6754b = j10;
        Objects.requireNonNull(e10);
        this.f6755c = e10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        E0 e10 = this.f6755c;
        e10.g();
        String str = this.f6753a;
        C3247p.e(str);
        p080f0.a aVar = e10.f6819c;
        Integer num = (Integer) aVar.get(str);
        C1178s3 c1178s3 = e10.f7124a;
        if (num == null) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.b(str, "Call to endAdUnitExposure for unknown ad unit id");
            return;
        }
        C1693i7 c1693i7 = c1178s3.f7586l;
        C1178s3.l(c1693i7);
        C1574b7 c1574b7N = c1693i7.n(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            aVar.put(str, Integer.valueOf(iIntValue));
            return;
        }
        aVar.remove(str);
        p080f0.a aVar2 = e10.f6818b;
        Long l9 = (Long) aVar2.get(str);
        long j10 = this.f6754b;
        N2 n11 = c1178s3.f7580f;
        if (l9 == null) {
            C1178s3.m(n11);
            n11.f6995f.a("First ad unit exposure time was never set");
        } else {
            long jLongValue = j10 - l9.longValue();
            aVar2.remove(str);
            e10.l(str, jLongValue, c1574b7N);
        }
        if (aVar.isEmpty()) {
            long j11 = e10.f6820d;
            if (j11 == 0) {
                C1178s3.m(n11);
                n11.f6995f.a("First ad exposure time was never set");
            } else {
                e10.k(j10 - j11, c1574b7N);
                e10.f6820d = 0L;
            }
        }
    }
}
