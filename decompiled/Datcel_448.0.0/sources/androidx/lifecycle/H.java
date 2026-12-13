package androidx.lifecycle;

import android.os.Handler;

/* loaded from: classes.dex */
public final class H implements InterfaceC0408t {

    /* renamed from: v, reason: collision with root package name */
    public static final H f9049v = new H();

    /* renamed from: a, reason: collision with root package name */
    public int f9050a;

    /* renamed from: b, reason: collision with root package name */
    public int f9051b;

    /* renamed from: e, reason: collision with root package name */
    public Handler f9054e;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9052c = true;

    /* renamed from: d, reason: collision with root package name */
    public boolean f9053d = true;

    /* renamed from: f, reason: collision with root package name */
    public final C0410v f9055f = new C0410v(this);

    /* renamed from: t, reason: collision with root package name */
    public final A6.m f9056t = new A6.m(this, 27);

    /* renamed from: u, reason: collision with root package name */
    public final G f9057u = new G(this, 0);

    public final void c() {
        int i9 = this.f9051b + 1;
        this.f9051b = i9;
        if (i9 == 1) {
            if (this.f9052c) {
                this.f9055f.e(EnumC0402m.ON_RESUME);
                this.f9052c = false;
            } else {
                Handler handler = this.f9054e;
                kotlin.jvm.internal.k.c(handler);
                handler.removeCallbacks(this.f9056t);
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC0408t
    public final C0410v k() {
        return this.f9055f;
    }
}
