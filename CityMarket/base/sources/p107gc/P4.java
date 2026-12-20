package p107gc;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public abstract class P4 extends o5 implements V4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f27923a;

    public P4(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("string cannot be null");
        }
        this.f27923a = bArr;
    }

    public static P4 s(Object obj) {
        if (obj == null || (obj instanceof P4)) {
            return (P4) obj;
        }
        if (obj instanceof byte[]) {
            try {
                return s(o5.e((byte[]) obj));
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct OCTET STRING from byte[]: " + e10.getMessage());
            }
        }
        if (obj instanceof InterfaceC2823u3) {
            o5 o5VarC = ((InterfaceC2823u3) obj).c();
            if (o5VarC instanceof P4) {
                return (P4) o5VarC;
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: ".concat(obj.getClass().getName()));
    }

    @Override // p107gc.InterfaceC2802r0
    public final o5 a() {
        return this;
    }

    @Override // p107gc.V4
    public final InputStream b() {
        return new ByteArrayInputStream(this.f27923a);
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        if (o5Var instanceof P4) {
            return C2761k0.c(this.f27923a, ((P4) o5Var).f27923a);
        }
        return false;
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        return C2761k0.f(t());
    }

    @Override // p107gc.o5
    public final o5 p() {
        return new R4(this.f27923a);
    }

    @Override // p107gc.o5
    public final o5 q() {
        return new R4(this.f27923a);
    }

    public byte[] t() {
        return this.f27923a;
    }

    public final String toString() {
        X x10 = P.f27889a;
        byte[] bArr = this.f27923a;
        return "#".concat(L.c(P.a(bArr.length, bArr)));
    }
}
