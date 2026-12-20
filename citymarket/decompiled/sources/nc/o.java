package nc;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public abstract class o extends s implements p {

    /* renamed from: a, reason: collision with root package name */
    byte[] f32014a;

    public o(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.f32014a = bArr;
    }

    public static o C(Object obj) {
        if (obj == null || (obj instanceof o)) {
            return (o) obj;
        }
        if (obj instanceof byte[]) {
            try {
                return C(s.y((byte[]) obj));
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct OCTET STRING from byte[]: " + e10.getMessage());
            }
        }
        if (obj instanceof d) {
            s m10 = ((d) obj).m();
            if (m10 instanceof o) {
                return (o) m10;
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static o D(y yVar, boolean z10) {
        if (z10) {
            if (yVar.H()) {
                return C(yVar.D());
            }
            throw new IllegalArgumentException("object implicit - explicit expected.");
        }
        s D = yVar.D();
        if (yVar.H()) {
            o C = C(D);
            return yVar instanceof j0 ? new d0(new o[]{C}) : (o) new d0(new o[]{C}).B();
        }
        if (D instanceof o) {
            o oVar = (o) D;
            return yVar instanceof j0 ? oVar : (o) oVar.B();
        }
        if (D instanceof t) {
            t tVar = (t) D;
            return yVar instanceof j0 ? d0.I(tVar) : (o) d0.I(tVar).B();
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + yVar.getClass().getName());
    }

    @Override // nc.s
    s A() {
        return new w0(this.f32014a);
    }

    @Override // nc.s
    s B() {
        return new w0(this.f32014a);
    }

    public byte[] E() {
        return this.f32014a;
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return xd.a.j(E());
    }

    @Override // nc.p
    public InputStream l() {
        return new ByteArrayInputStream(this.f32014a);
    }

    @Override // nc.v1
    public s o() {
        return m();
    }

    public String toString() {
        return "#" + xd.g.b(yd.c.b(this.f32014a));
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (sVar instanceof o) {
            return xd.a.a(this.f32014a, ((o) sVar).f32014a);
        }
        return false;
    }
}
