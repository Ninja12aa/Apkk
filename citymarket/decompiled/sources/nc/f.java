package nc;

import com.google.common.primitives.UnsignedBytes;

/* loaded from: classes3.dex */
public class f extends s {

    /* renamed from: c, reason: collision with root package name */
    private static f[] f31978c = new f[12];

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f31979a;

    /* renamed from: b, reason: collision with root package name */
    private final int f31980b;

    public f(byte[] bArr) {
        if (k.K(bArr)) {
            throw new IllegalArgumentException("malformed enumerated");
        }
        if ((bArr[0] & UnsignedBytes.MAX_POWER_OF_TWO) != 0) {
            throw new IllegalArgumentException("enumerated must be non-negative");
        }
        this.f31979a = xd.a.d(bArr);
        this.f31980b = k.R(bArr);
    }

    static f C(byte[] bArr) {
        if (bArr.length > 1) {
            return new f(bArr);
        }
        if (bArr.length == 0) {
            throw new IllegalArgumentException("ENUMERATED has zero length");
        }
        int i10 = bArr[0] & UnsignedBytes.MAX_VALUE;
        f[] fVarArr = f31978c;
        if (i10 >= fVarArr.length) {
            return new f(bArr);
        }
        f fVar = fVarArr[i10];
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(bArr);
        fVarArr[i10] = fVar2;
        return fVar2;
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return xd.a.j(this.f31979a);
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (sVar instanceof f) {
            return xd.a.a(this.f31979a, ((f) sVar).f31979a);
        }
        return false;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.n(z10, 10, this.f31979a);
    }

    @Override // nc.s
    int w() {
        return b2.a(this.f31979a.length) + 1 + this.f31979a.length;
    }

    @Override // nc.s
    boolean z() {
        return false;
    }
}
