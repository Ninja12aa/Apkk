package v1;

import A0.n;
import a1.I;
import a1.s;
import y0.C1521p;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: b, reason: collision with root package name */
    public I f17070b;

    /* renamed from: c, reason: collision with root package name */
    public s f17071c;

    /* renamed from: d, reason: collision with root package name */
    public f f17072d;

    /* renamed from: e, reason: collision with root package name */
    public long f17073e;

    /* renamed from: f, reason: collision with root package name */
    public long f17074f;

    /* renamed from: g, reason: collision with root package name */
    public long f17075g;

    /* renamed from: h, reason: collision with root package name */
    public int f17076h;

    /* renamed from: i, reason: collision with root package name */
    public int f17077i;

    /* renamed from: k, reason: collision with root package name */
    public long f17079k;
    public boolean l;
    public boolean m;

    /* renamed from: a, reason: collision with root package name */
    public final n f17069a = new n(2);

    /* renamed from: j, reason: collision with root package name */
    public l5.g f17078j = new l5.g(18);

    public void a(long j9) {
        this.f17075g = j9;
    }

    public abstract long b(C1521p c1521p);

    public abstract boolean c(C1521p c1521p, long j9, l5.g gVar);

    public void d(boolean z8) {
        if (z8) {
            this.f17078j = new l5.g(18);
            this.f17074f = 0L;
            this.f17076h = 0;
        } else {
            this.f17076h = 1;
        }
        this.f17073e = -1L;
        this.f17075g = 0L;
    }
}
