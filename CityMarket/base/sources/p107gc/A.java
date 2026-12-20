package p107gc;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class A extends o5 implements InterfaceC2802r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f27613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC2823u3 f27614c;

    public A(boolean z10, int i10, InterfaceC2823u3 interfaceC2823u3) {
        this.f27614c = null;
        this.f27613b = z10;
        this.f27612a = i10;
        if (!z10) {
            boolean z11 = interfaceC2823u3.c() instanceof AbstractC2796q;
        }
        this.f27614c = interfaceC2823u3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static A s(InterfaceC2823u3 interfaceC2823u3) {
        if (interfaceC2823u3 == 0 || (interfaceC2823u3 instanceof A)) {
            return (A) interfaceC2823u3;
        }
        if (!(interfaceC2823u3 instanceof byte[])) {
            throw new IllegalArgumentException("unknown object in getInstance: ".concat(interfaceC2823u3.getClass().getName()));
        }
        try {
            return s(o5.e((byte[]) interfaceC2823u3));
        } catch (IOException e10) {
            throw new IllegalArgumentException("failed to construct tagged object from byte[]: " + e10.getMessage());
        }
    }

    @Override // p107gc.InterfaceC2802r0
    public final o5 a() {
        return this;
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        if (!(o5Var instanceof A)) {
            return false;
        }
        A a10 = (A) o5Var;
        if (this.f27612a != a10.f27612a || this.f27613b != a10.f27613b) {
            return false;
        }
        InterfaceC2823u3 interfaceC2823u3 = a10.f27614c;
        InterfaceC2823u3 interfaceC2823u4 = this.f27614c;
        if (interfaceC2823u4 == null) {
            return interfaceC2823u3 == null;
        }
        return interfaceC2823u4.c().equals(interfaceC2823u3.c());
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        int i10 = this.f27612a;
        InterfaceC2823u3 interfaceC2823u3 = this.f27614c;
        return interfaceC2823u3 != null ? i10 ^ interfaceC2823u3.hashCode() : i10;
    }

    @Override // p107gc.o5
    public final o5 p() {
        return new C(this.f27613b, this.f27612a, this.f27614c);
    }

    @Override // p107gc.o5
    public final o5 q() {
        return new J0(this.f27613b, this.f27612a, this.f27614c);
    }

    public final o5 t() {
        InterfaceC2823u3 interfaceC2823u3 = this.f27614c;
        if (interfaceC2823u3 != null) {
            return interfaceC2823u3.c();
        }
        return null;
    }

    public final String toString() {
        return "[" + this.f27612a + "]" + this.f27614c;
    }
}
