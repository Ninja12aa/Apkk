package S5;

import W5.InterfaceC1241f;
import android.content.Context;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;
import p275r5.C3245n;
import p275r5.C3250t;
import p275r5.C3252v;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class J2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static J2 f6922d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1178s3 f6923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p307t5.i f6924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicLong f6925c = new AtomicLong(-1);

    private J2(Context context, C1178s3 c1178s3) {
        C3252v c3252v = C3252v.f35650c;
        C3252v.a aVar = new C3252v.a(null);
        aVar.f35652a = "measurement:api";
        this.f6924b = new p307t5.i(context, new C3252v(aVar.f35652a, null));
        this.f6923a = c1178s3;
    }

    public static J2 a(C1178s3 c1178s3) {
        if (f6922d == null) {
            f6922d = new J2(c1178s3.f7575a, c1178s3);
        }
        return f6922d;
    }

    public final synchronized void b(int i10, int i11, long j10, long j11) {
        this.f6923a.f7585k.getClass();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        AtomicLong atomicLong = this.f6925c;
        if (atomicLong.get() != -1 && jElapsedRealtime - atomicLong.get() <= 1800000) {
            return;
        }
        this.f6924b.i(new C3250t(0, Arrays.asList(new C3245n(36301, i10, 0, j10, j11, null, null, 0, i11)))).c(new InterfaceC1241f() { // from class: S5.I2
            @Override // W5.InterfaceC1241f
            public final /* synthetic */ void onFailure(Exception exc) {
                this.f6911a.f6925c.set(jElapsedRealtime);
            }
        });
    }
}
