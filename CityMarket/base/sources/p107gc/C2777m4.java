package p107gc;

import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: renamed from: gc.m4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2777m4 extends o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28344a;

    public C2777m4(long j10) {
        this.f28344a = BigInteger.valueOf(j10).toByteArray();
    }

    public C2777m4(byte[] bArr, boolean z10) {
        if (!A0.a() && t(bArr)) {
            throw new IllegalArgumentException("malformed integer");
        }
        this.f28344a = z10 ? C2761k0.d(bArr) : bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C2777m4 s(InterfaceC2823u3 interfaceC2823u3) {
        if (interfaceC2823u3 == 0 || (interfaceC2823u3 instanceof C2777m4)) {
            return (C2777m4) interfaceC2823u3;
        }
        if (!(interfaceC2823u3 instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(interfaceC2823u3.getClass().getName()));
        }
        try {
            return (C2777m4) o5.e((byte[]) interfaceC2823u3);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static boolean t(byte[] bArr) {
        if (bArr.length > 1) {
            byte b10 = bArr[0];
            if (b10 == 0 && (bArr[1] & 128) == 0) {
                return true;
            }
            if (b10 == -1 && (bArr[1] & 128) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        w10.d(2, this.f28344a);
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        if (o5Var instanceof C2777m4) {
            return C2761k0.c(this.f28344a, ((C2777m4) o5Var).f28344a);
        }
        return false;
    }

    @Override // p107gc.o5
    public final int h() {
        byte[] bArr = this.f28344a;
        return C2849z.a(bArr.length) + 1 + bArr.length;
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f28344a;
            if (i10 == bArr.length) {
                return i11;
            }
            i11 ^= (bArr[i10] & 255) << (i10 % 4);
            i10++;
        }
    }

    @Override // p107gc.o5
    public final boolean i() {
        return false;
    }

    public final String toString() {
        return v().toString();
    }

    public final BigInteger v() {
        return new BigInteger(this.f28344a);
    }
}
