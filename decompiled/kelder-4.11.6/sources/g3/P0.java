package g3;

import java.util.Objects;

/* loaded from: classes.dex */
public final class P0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9280S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C0 f9281T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ long f9282U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ boolean f9283V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ T0 f9284W;

    public P0(T0 t02, C0 c02, long j, boolean z2, int i5) {
        this.f9280S = i5;
        switch (i5) {
            case 1:
                this.f9281T = c02;
                this.f9282U = j;
                this.f9283V = z2;
                Objects.requireNonNull(t02);
                this.f9284W = t02;
                break;
            default:
                this.f9281T = c02;
                this.f9282U = j;
                this.f9283V = z2;
                Objects.requireNonNull(t02);
                this.f9284W = t02;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9280S) {
            case 0:
                C0 c02 = this.f9281T;
                T0 t02 = this.f9284W;
                t02.c0(c02);
                t02.S(c02, this.f9282U, this.f9283V);
                break;
            default:
                C0 c03 = this.f9281T;
                T0 t03 = this.f9284W;
                t03.c0(c03);
                t03.S(c03, this.f9282U, this.f9283V);
                break;
        }
    }
}
