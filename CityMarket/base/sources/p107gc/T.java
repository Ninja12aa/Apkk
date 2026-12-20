package p107gc;

import java.util.Enumeration;

/* JADX INFO: loaded from: classes3.dex */
public class T extends B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f27979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D3 f27980b;

    public T(U u10, InterfaceC2823u3 interfaceC2823u3) {
        this.f27980b = new D3(interfaceC2823u3);
        this.f27979a = u10;
    }

    public T(U u10, byte[] bArr) {
        this.f27980b = new D3(bArr);
        this.f27979a = u10;
    }

    public T(AbstractC2730f abstractC2730f) {
        D3 d10;
        if (abstractC2730f.size() != 2) {
            throw new IllegalArgumentException("Bad sequence size: " + abstractC2730f.size());
        }
        Enumeration enumerationV = abstractC2730f.v();
        this.f27979a = U.e(enumerationV.nextElement());
        Object objNextElement = enumerationV.nextElement();
        if (objNextElement == null || (objNextElement instanceof D3)) {
            d10 = (D3) objNextElement;
        } else if (objNextElement instanceof C2773m0) {
            C2773m0 c2773m0 = (C2773m0) objNextElement;
            d10 = new D3(c2773m0.f28249a, c2773m0.f28250b);
        } else {
            if (!(objNextElement instanceof byte[])) {
                throw new IllegalArgumentException("illegal object in getInstance: ".concat(objNextElement.getClass().getName()));
            }
            try {
                d10 = (D3) o5.e((byte[]) objNextElement);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        }
        this.f27980b = d10;
    }

    public static T e(Object obj) {
        if (obj instanceof T) {
            return (T) obj;
        }
        if (obj != null) {
            return new T(AbstractC2730f.s(obj));
        }
        return null;
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        B3 b10 = new B3();
        b10.b(this.f27979a);
        b10.b(this.f27980b);
        return new C2706b(b10);
    }

    public final o5 f() {
        D3 d10 = this.f27980b;
        if (d10.f28250b == 0) {
            return new C2729e4(C2761k0.d(d10.f28249a)).l();
        }
        throw new IllegalStateException("attempt to get non-octet aligned data from BIT STRING");
    }
}
