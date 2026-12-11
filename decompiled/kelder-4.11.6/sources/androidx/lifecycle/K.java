package androidx.lifecycle;

import android.os.Handler;

/* loaded from: classes.dex */
public final class K implements InterfaceC0695u {

    /* renamed from: a0, reason: collision with root package name */
    public static final K f6124a0 = new K();

    /* renamed from: S, reason: collision with root package name */
    public int f6125S;

    /* renamed from: T, reason: collision with root package name */
    public int f6126T;

    /* renamed from: W, reason: collision with root package name */
    public Handler f6129W;

    /* renamed from: U, reason: collision with root package name */
    public boolean f6127U = true;

    /* renamed from: V, reason: collision with root package name */
    public boolean f6128V = true;

    /* renamed from: X, reason: collision with root package name */
    public final C0697w f6130X = new C0697w(this);

    /* renamed from: Y, reason: collision with root package name */
    public final A.b f6131Y = new A.b(28, this);

    /* renamed from: Z, reason: collision with root package name */
    public final J f6132Z = new J(this);

    public final void a() {
        int i5 = this.f6126T + 1;
        this.f6126T = i5;
        if (i5 == 1) {
            if (this.f6127U) {
                this.f6130X.e(EnumC0689n.ON_RESUME);
                this.f6127U = false;
            } else {
                Handler handler = this.f6129W;
                kotlin.jvm.internal.l.c(handler);
                handler.removeCallbacks(this.f6131Y);
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC0695u
    public final AbstractC0691p getLifecycle() {
        return this.f6130X;
    }
}
