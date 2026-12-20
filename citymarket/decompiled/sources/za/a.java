package za;

import aa.g;
import aa.k;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private d f36967a;

    /* renamed from: b, reason: collision with root package name */
    private long f36968b;

    /* renamed from: c, reason: collision with root package name */
    private final String f36969c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f36970d;

    public a(String str, boolean z10) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        this.f36969c = str;
        this.f36970d = z10;
        this.f36968b = -1L;
    }

    public final boolean a() {
        return this.f36970d;
    }

    public final String b() {
        return this.f36969c;
    }

    public final long c() {
        return this.f36968b;
    }

    public final d d() {
        return this.f36967a;
    }

    public final void e(d dVar) {
        k.f(dVar, "queue");
        d dVar2 = this.f36967a;
        if (dVar2 == dVar) {
            return;
        }
        if (!(dVar2 == null)) {
            throw new IllegalStateException("task is in multiple queues".toString());
        }
        this.f36967a = dVar;
    }

    public abstract long f();

    public final void g(long j10) {
        this.f36968b = j10;
    }

    public String toString() {
        return this.f36969c;
    }

    public /* synthetic */ a(String str, boolean z10, int i10, g gVar) {
        this(str, (i10 & 2) != 0 ? true : z10);
    }
}
