package androidx.lifecycle;

/* renamed from: androidx.lifecycle.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0414z {

    /* renamed from: a, reason: collision with root package name */
    public final C f9126a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9127b;

    /* renamed from: c, reason: collision with root package name */
    public int f9128c = -1;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A f9129d;

    public AbstractC0414z(A a2, C c3) {
        this.f9129d = a2;
        this.f9126a = c3;
    }

    public final void h(boolean z8) {
        if (z8 == this.f9127b) {
            return;
        }
        this.f9127b = z8;
        int i9 = z8 ? 1 : -1;
        A a2 = this.f9129d;
        int i10 = a2.f9039c;
        a2.f9039c = i9 + i10;
        if (!a2.f9040d) {
            a2.f9040d = true;
            while (true) {
                try {
                    int i11 = a2.f9039c;
                    if (i10 == i11) {
                        break;
                    }
                    boolean z9 = i10 == 0 && i11 > 0;
                    boolean z10 = i10 > 0 && i11 == 0;
                    if (z9) {
                        a2.f();
                    } else if (z10) {
                        a2.g();
                    }
                    i10 = i11;
                } catch (Throwable th) {
                    a2.f9040d = false;
                    throw th;
                }
            }
            a2.f9040d = false;
        }
        if (this.f9127b) {
            a2.c(this);
        }
    }

    public void i() {
    }

    public boolean j(InterfaceC0408t interfaceC0408t) {
        return false;
    }

    public abstract boolean k();
}
