package H;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class J implements B.v0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1182b;

    /* renamed from: c, reason: collision with root package name */
    public final B.v0 f1183c;

    public J(long j, int i6) {
        this.f1182b = i6;
        switch (i6) {
            case 1:
                this.f1183c = new S0(j, new I(j));
                return;
            default:
                this.f1183c = new J(j, 1);
                return;
        }
    }

    @Override // B.v0
    public final B.u0 a(H h6) {
        switch (this.f1182b) {
            case 0:
                if (!((S0) ((J) this.f1183c).f1183c).a(h6).f322b) {
                    Throwable th = (Throwable) h6.f1172c;
                    if (th instanceof P) {
                        E1.x.c("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                        if (((P) th).f1202H > 0) {
                            return B.u0.f320f;
                        }
                    }
                    return B.u0.f318d;
                }
                return B.u0.f319e;
            default:
                return ((S0) this.f1183c).a(h6);
        }
    }

    @Override // B.v0
    public final long b() {
        switch (this.f1182b) {
            case 0:
                return ((S0) ((J) this.f1183c).f1183c).f1226b;
            default:
                return ((S0) this.f1183c).f1226b;
        }
    }
}
