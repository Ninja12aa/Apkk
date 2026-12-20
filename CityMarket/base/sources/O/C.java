package O;

/* JADX INFO: compiled from: CameraProviderInitRetryPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public final class C implements j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r0 f5269b;

    /* JADX INFO: compiled from: CameraProviderInitRetryPolicy.java */
    public class a implements androidx.camera.core.o0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f5270b;

        public a(C c10, long j10) {
            this.f5270b = j10;
        }

        @Override // androidx.camera.core.o0
        public final long a() {
            return this.f5270b;
        }

        @Override // androidx.camera.core.o0
        public final androidx.camera.core.o0.c b(B b10) {
            return b10.f5266a == 1 ? androidx.camera.core.o0.c.f13902d : androidx.camera.core.o0.c.f13903e;
        }
    }

    /* JADX INFO: compiled from: CameraProviderInitRetryPolicy.java */
    public static final class b implements j0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C f5271b;

        public b(long j10) {
            this.f5271b = new C(j10);
        }

        @Override // androidx.camera.core.o0
        public final long a() {
            return this.f5271b.f5269b.f5407b;
        }

        @Override // androidx.camera.core.o0
        public final androidx.camera.core.o0.c b(B b10) {
            if (this.f5271b.f5269b.b(b10).f13906b) {
                return androidx.camera.core.o0.c.f13903e;
            }
            Throwable th = b10.f5268c;
            if (th instanceof G.a) {
                androidx.camera.core.h0.b("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                if (((G.a) th).f5279a > 0) {
                    return androidx.camera.core.o0.c.f13904f;
                }
            }
            return androidx.camera.core.o0.c.f13902d;
        }

        @Override // O.j0
        public final androidx.camera.core.o0 c(long j10) {
            return new b(j10);
        }
    }

    public C(long j10) {
        this.f5269b = new r0(j10, new a(this, j10));
    }

    @Override // androidx.camera.core.o0
    public final long a() {
        return this.f5269b.f5407b;
    }

    @Override // androidx.camera.core.o0
    public final androidx.camera.core.o0.c b(B b10) {
        return this.f5269b.b(b10);
    }

    @Override // O.j0
    public final androidx.camera.core.o0 c(long j10) {
        return new C(j10);
    }
}
