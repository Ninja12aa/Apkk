package kotlinx.coroutines.scheduling;

import ia.c1;

/* loaded from: classes3.dex */
public abstract class f extends c1 {

    /* renamed from: d, reason: collision with root package name */
    private final int f30413d;

    /* renamed from: e, reason: collision with root package name */
    private final int f30414e;

    /* renamed from: f, reason: collision with root package name */
    private final long f30415f;

    /* renamed from: g, reason: collision with root package name */
    private final String f30416g;

    /* renamed from: h, reason: collision with root package name */
    private a f30417h = v();

    public f(int i10, int i11, long j10, String str) {
        this.f30413d = i10;
        this.f30414e = i11;
        this.f30415f = j10;
        this.f30416g = str;
    }

    private final a v() {
        return new a(this.f30413d, this.f30414e, this.f30415f, this.f30416g);
    }

    @Override // ia.d0
    public void g(r9.g gVar, Runnable runnable) {
        a.f(this.f30417h, runnable, null, false, 6, null);
    }

    public final void w(Runnable runnable, i iVar, boolean z10) {
        this.f30417h.e(runnable, iVar, z10);
    }
}
