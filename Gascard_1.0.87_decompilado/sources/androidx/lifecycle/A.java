package androidx.lifecycle;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class A {

    /* renamed from: H, reason: collision with root package name */
    public final E f5975H;

    /* renamed from: L, reason: collision with root package name */
    public boolean f5976L;

    /* renamed from: M, reason: collision with root package name */
    public int f5977M = -1;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ B f5978Q;

    public A(B b6, E e5) {
        this.f5978Q = b6;
        this.f5975H = e5;
    }

    public final void a(boolean z3) {
        int i6;
        boolean z4;
        boolean z6;
        if (z3 != this.f5976L) {
            this.f5976L = z3;
            if (z3) {
                i6 = 1;
            } else {
                i6 = -1;
            }
            B b6 = this.f5978Q;
            int i7 = b6.f5982c;
            b6.f5982c = i6 + i7;
            if (!b6.f5983d) {
                b6.f5983d = true;
                while (true) {
                    try {
                        int i8 = b6.f5982c;
                        if (i7 == i8) {
                            break;
                        }
                        if (i7 == 0 && i8 > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (i7 > 0 && i8 == 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z4) {
                            b6.g();
                        } else if (z6) {
                            b6.h();
                        }
                        i7 = i8;
                    } catch (Throwable th) {
                        b6.f5983d = false;
                        throw th;
                    }
                }
                b6.f5983d = false;
            }
            if (this.f5976L) {
                b6.c(this);
            }
        }
    }

    public boolean c(InterfaceC0722u interfaceC0722u) {
        return false;
    }

    public abstract boolean d();

    public void b() {
    }
}
