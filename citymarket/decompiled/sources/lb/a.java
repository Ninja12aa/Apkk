package lb;

import aa.k;
import com.google.common.primitives.UnsignedBytes;
import kb.f;
import kb.t;
import kb.y;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f30584a = kb.b.a("0123456789abcdef");

    public static final byte[] a() {
        return f30584a;
    }

    public static final boolean b(y yVar, int i10, byte[] bArr, int i11, int i12) {
        k.f(yVar, "segment");
        k.f(bArr, "bytes");
        int i13 = yVar.f30288c;
        byte[] bArr2 = yVar.f30286a;
        while (i11 < i12) {
            if (i10 == i13) {
                yVar = yVar.f30291f;
                k.c(yVar);
                byte[] bArr3 = yVar.f30286a;
                bArr2 = bArr3;
                i10 = yVar.f30287b;
                i13 = yVar.f30288c;
            }
            if (bArr2[i10] != bArr[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    public static final String c(f fVar, long j10) {
        k.f(fVar, "$this$readUtf8Line");
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (fVar.h(j11) == ((byte) 13)) {
                String G = fVar.G(j11);
                fVar.skip(2L);
                return G;
            }
        }
        String G2 = fVar.G(j10);
        fVar.skip(1L);
        return G2;
    }

    public static final int d(f fVar, t tVar, boolean z10) {
        int i10;
        int i11;
        y yVar;
        int i12;
        int i13;
        k.f(fVar, "$this$selectPrefix");
        k.f(tVar, "options");
        y yVar2 = fVar.f30232a;
        if (yVar2 == null) {
            return z10 ? -2 : -1;
        }
        byte[] bArr = yVar2.f30286a;
        int i14 = yVar2.f30287b;
        int i15 = yVar2.f30288c;
        int[] s10 = tVar.s();
        y yVar3 = yVar2;
        int i16 = 0;
        int i17 = -1;
        loop0: while (true) {
            int i18 = i16 + 1;
            int i19 = s10[i16];
            int i20 = i16 + 2;
            int i21 = s10[i18];
            if (i21 != -1) {
                i17 = i21;
            }
            if (yVar3 == null) {
                break;
            }
            if (i19 >= 0) {
                i10 = i14 + 1;
                int i22 = bArr[i14] & UnsignedBytes.MAX_VALUE;
                int i23 = i20 + i19;
                while (i20 != i23) {
                    if (i22 == s10[i20]) {
                        i11 = s10[i20 + i19];
                        if (i10 == i15) {
                            yVar3 = yVar3.f30291f;
                            k.c(yVar3);
                            i10 = yVar3.f30287b;
                            bArr = yVar3.f30286a;
                            i15 = yVar3.f30288c;
                            if (yVar3 == yVar2) {
                                yVar3 = null;
                            }
                        }
                    } else {
                        i20++;
                    }
                }
                return i17;
            }
            int i24 = i20 + (i19 * (-1));
            while (true) {
                int i25 = i14 + 1;
                int i26 = i20 + 1;
                if ((bArr[i14] & UnsignedBytes.MAX_VALUE) != s10[i20]) {
                    return i17;
                }
                boolean z11 = i26 == i24;
                if (i25 == i15) {
                    k.c(yVar3);
                    y yVar4 = yVar3.f30291f;
                    k.c(yVar4);
                    i13 = yVar4.f30287b;
                    byte[] bArr2 = yVar4.f30286a;
                    i12 = yVar4.f30288c;
                    if (yVar4 != yVar2) {
                        yVar = yVar4;
                        bArr = bArr2;
                    } else {
                        if (!z11) {
                            break loop0;
                        }
                        bArr = bArr2;
                        yVar = null;
                    }
                } else {
                    yVar = yVar3;
                    i12 = i15;
                    i13 = i25;
                }
                if (z11) {
                    i11 = s10[i26];
                    i10 = i13;
                    i15 = i12;
                    yVar3 = yVar;
                    break;
                }
                i14 = i13;
                i15 = i12;
                yVar3 = yVar;
                i20 = i26;
            }
            if (i11 >= 0) {
                return i11;
            }
            i16 = -i11;
            i14 = i10;
        }
        if (z10) {
            return -2;
        }
        return i17;
    }

    public static /* synthetic */ int e(f fVar, t tVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return d(fVar, tVar, z10);
    }
}
