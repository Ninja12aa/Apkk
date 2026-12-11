package D;

/* loaded from: classes.dex */
public final class I implements B.t0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f913b;

    /* renamed from: c, reason: collision with root package name */
    public final B.t0 f914c;

    public I(long j, int i5) {
        this.f913b = i5;
        switch (i5) {
            case 1:
                this.f914c = new X0(j, new H(j));
                break;
            default:
                this.f914c = new I(j, 1);
                break;
        }
    }

    @Override // B.t0
    public final B.s0 a(G g2) {
        switch (this.f913b) {
            case 0:
                if (((X0) ((I) this.f914c).f914c).a(g2).f275b) {
                    return B.s0.f272e;
                }
                Throwable th = (Throwable) g2.f911c;
                if (th instanceof L) {
                    B5.a.c("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                    if (((L) th).f930S > 0) {
                        return B.s0.f273f;
                    }
                }
                return B.s0.f271d;
            default:
                return ((X0) this.f914c).a(g2);
        }
    }

    @Override // B.t0
    public final long b() {
        switch (this.f913b) {
            case 0:
                return ((X0) ((I) this.f914c).f914c).f1024b;
            default:
                return ((X0) this.f914c).f1024b;
        }
    }
}
