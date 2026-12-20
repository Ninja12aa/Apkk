package O;

/* JADX INFO: compiled from: TimeoutRetryPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements androidx.camera.core.o0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.o0 f5408c;

    public r0(long j10, androidx.camera.core.o0 o0Var) {
        D0.f.a("Timeout must be non-negative.", j10 >= 0);
        this.f5407b = j10;
        this.f5408c = o0Var;
    }

    @Override // androidx.camera.core.o0
    public final long a() {
        return this.f5407b;
    }

    @Override // androidx.camera.core.o0
    public final androidx.camera.core.o0.c b(B b10) {
        androidx.camera.core.o0.c cVarB = this.f5408c.b(b10);
        long j10 = this.f5407b;
        if (j10 > 0) {
            return b10.f5267b >= j10 - cVarB.f13905a ? androidx.camera.core.o0.c.f13902d : cVarB;
        }
        return cVarB;
    }
}
