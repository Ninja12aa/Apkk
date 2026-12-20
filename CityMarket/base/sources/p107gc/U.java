package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public class U extends B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4 f27997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC2823u3 f27998b;

    public U(C4 c10) {
        this.f27997a = c10;
    }

    public U(C4 c10, InterfaceC2823u3 interfaceC2823u3) {
        this.f27997a = c10;
        this.f27998b = interfaceC2823u3;
    }

    private U(AbstractC2730f abstractC2730f) {
        if (abstractC2730f.size() < 1 || abstractC2730f.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + abstractC2730f.size());
        }
        this.f27997a = C4.s(abstractC2730f.t(0));
        this.f27998b = abstractC2730f.size() == 2 ? abstractC2730f.t(1) : null;
    }

    public static U e(Object obj) {
        if (obj instanceof U) {
            return (U) obj;
        }
        if (obj != null) {
            return new U(AbstractC2730f.s(obj));
        }
        return null;
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        B3 b10 = new B3();
        b10.b(this.f27997a);
        InterfaceC2823u3 interfaceC2823u3 = this.f27998b;
        if (interfaceC2823u3 != null) {
            b10.b(interfaceC2823u3);
        }
        return new C2706b(b10);
    }
}
