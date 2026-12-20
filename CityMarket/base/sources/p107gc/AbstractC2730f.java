package p107gc;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

/* JADX INFO: renamed from: gc.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2730f extends o5 implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Vector f28229a = new Vector();

    public AbstractC2730f() {
    }

    public AbstractC2730f(B3 b10) {
        for (int i10 = 0; i10 != b10.f27639a.size(); i10++) {
            this.f28229a.addElement(b10.a(i10));
        }
    }

    public static AbstractC2730f s(Object obj) {
        if (obj == null || (obj instanceof AbstractC2730f)) {
            return (AbstractC2730f) obj;
        }
        if (obj instanceof InterfaceC2766l) {
            return s(((InterfaceC2766l) obj).c());
        }
        if (obj instanceof byte[]) {
            try {
                return s(o5.e((byte[]) obj));
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct sequence from byte[]: " + e10.getMessage());
            }
        }
        if (obj instanceof InterfaceC2823u3) {
            o5 o5VarC = ((InterfaceC2823u3) obj).c();
            if (o5VarC instanceof AbstractC2730f) {
                return (AbstractC2730f) o5VarC;
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: ".concat(obj.getClass().getName()));
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        if (!(o5Var instanceof AbstractC2730f)) {
            return false;
        }
        AbstractC2730f abstractC2730f = (AbstractC2730f) o5Var;
        if (size() != abstractC2730f.size()) {
            return false;
        }
        Enumeration enumerationV = v();
        Enumeration enumerationV2 = abstractC2730f.v();
        while (enumerationV.hasMoreElements()) {
            InterfaceC2823u3 interfaceC2823u3 = (InterfaceC2823u3) enumerationV.nextElement();
            InterfaceC2823u3 interfaceC2823u4 = (InterfaceC2823u3) enumerationV2.nextElement();
            o5 o5VarC = interfaceC2823u3.c();
            o5 o5VarC2 = interfaceC2823u4.c();
            if (o5VarC != o5VarC2 && !o5VarC.equals(o5VarC2)) {
                return false;
            }
        }
        return true;
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        Enumeration enumerationV = v();
        int size = size();
        while (enumerationV.hasMoreElements()) {
            size = (size * 17) ^ ((InterfaceC2823u3) enumerationV.nextElement()).hashCode();
        }
        return size;
    }

    @Override // p107gc.o5
    public final boolean i() {
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC2823u3> iterator() {
        return new C2761k0.a(w());
    }

    @Override // p107gc.o5
    public o5 p() {
        C2706b c2706b = new C2706b();
        c2706b.f28229a = this.f28229a;
        return c2706b;
    }

    @Override // p107gc.o5
    public o5 q() {
        C2832w0 c2832w0 = new C2832w0();
        c2832w0.f28229a = this.f28229a;
        return c2832w0;
    }

    public int size() {
        return this.f28229a.size();
    }

    public InterfaceC2823u3 t(int i10) {
        return (InterfaceC2823u3) this.f28229a.elementAt(i10);
    }

    public final String toString() {
        return this.f28229a.toString();
    }

    public Enumeration v() {
        return this.f28229a.elements();
    }

    public final InterfaceC2823u3[] w() {
        InterfaceC2823u3[] interfaceC2823u3Arr = new InterfaceC2823u3[size()];
        for (int i10 = 0; i10 != size(); i10++) {
            interfaceC2823u3Arr[i10] = t(i10);
        }
        return interfaceC2823u3Arr;
    }
}
