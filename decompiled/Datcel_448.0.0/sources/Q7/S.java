package Q7;

/* loaded from: classes.dex */
public final class S extends U {

    /* renamed from: c, reason: collision with root package name */
    public final C0234m f5535c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W f5536d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(W w9, long j9, C0234m c0234m) {
        super(j9);
        this.f5536d = w9;
        this.f5535c = c0234m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5535c.A(this.f5536d);
    }

    @Override // Q7.U
    public final String toString() {
        return super.toString() + this.f5535c;
    }
}
