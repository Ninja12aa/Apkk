package S5;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1038a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f7181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f7182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E0 f7183c;

    public RunnableC1038a(E0 e10, String str, long j10) {
        this.f7181a = str;
        this.f7182b = j10;
        Objects.requireNonNull(e10);
        this.f7183c = e10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        E0 e10 = this.f7183c;
        e10.g();
        String str = this.f7181a;
        C3247p.e(str);
        p080f0.a aVar = e10.f6819c;
        boolean zIsEmpty = aVar.isEmpty();
        long j10 = this.f7182b;
        if (zIsEmpty) {
            e10.f6820d = j10;
        }
        Integer num = (Integer) aVar.get(str);
        if (num != null) {
            aVar.put(str, Integer.valueOf(num.intValue() + 1));
            return;
        }
        if (aVar.f27214c < 100) {
            aVar.put(str, 1);
            e10.f6818b.put(str, Long.valueOf(j10));
        } else {
            N2 n10 = e10.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6998i.a("Too many ads visible");
        }
    }
}
