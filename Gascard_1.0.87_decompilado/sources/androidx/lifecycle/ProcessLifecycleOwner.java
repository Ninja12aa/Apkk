package androidx.lifecycle;

import android.os.Handler;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ProcessLifecycleOwner implements InterfaceC0722u {

    /* renamed from: b0, reason: collision with root package name */
    public static final ProcessLifecycleOwner f6008b0 = new ProcessLifecycleOwner();

    /* renamed from: H, reason: collision with root package name */
    public int f6009H;

    /* renamed from: L, reason: collision with root package name */
    public int f6010L;

    /* renamed from: X, reason: collision with root package name */
    public Handler f6013X;

    /* renamed from: M, reason: collision with root package name */
    public boolean f6011M = true;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f6012Q = true;

    /* renamed from: Y, reason: collision with root package name */
    public final C0724w f6014Y = new C0724w(this);

    /* renamed from: Z, reason: collision with root package name */
    public final G f6015Z = new G(0, this);

    /* renamed from: a0, reason: collision with root package name */
    public final A2.f f6016a0 = new A2.f(20, this);

    private ProcessLifecycleOwner() {
    }

    @Override // androidx.lifecycle.InterfaceC0722u
    public final C0724w a() {
        return this.f6014Y;
    }

    public final void d() {
        int i6 = this.f6010L + 1;
        this.f6010L = i6;
        if (i6 == 1) {
            if (this.f6011M) {
                this.f6014Y.e(EnumC0716n.ON_RESUME);
                this.f6011M = false;
            } else {
                Handler handler = this.f6013X;
                G5.i.c(handler);
                handler.removeCallbacks(this.f6015Z);
            }
        }
    }
}
