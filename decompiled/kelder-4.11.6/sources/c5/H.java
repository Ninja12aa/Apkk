package c5;

/* loaded from: classes.dex */
public final class H extends I {

    /* renamed from: U, reason: collision with root package name */
    public final C0754h f6565U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ K f6566V;

    public H(K k6, long j, C0754h c0754h) {
        this.f6566V = k6;
        this.f6567S = j;
        this.f6568T = -1;
        this.f6565U = c0754h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6565U.A(this.f6566V);
    }

    @Override // c5.I
    public final String toString() {
        return super.toString() + this.f6565U;
    }
}
