package p174kotlin.reflect.jvm.internal.impl.protobuf;

import com.google.mlkit.common.MlKitException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: CodedInputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f32443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InputStream f32447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32450h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32451i;

    private d(InputStream inputStream) {
        this.f32450h = Integer.MAX_VALUE;
        this.f32443a = new byte[4096];
        this.f32444b = 0;
        this.f32446d = 0;
        this.f32449g = 0;
        this.f32447e = inputStream;
    }

    private d(o oVar) {
        this.f32450h = Integer.MAX_VALUE;
        this.f32443a = oVar.f32491b;
        int iZ = oVar.z();
        this.f32446d = iZ;
        this.f32444b = oVar.size() + iZ;
        this.f32449g = -this.f32446d;
        this.f32447e = null;
    }

    public static d c(InputStream inputStream) {
        return new d(inputStream);
    }

    public final void a(int i10) throws j {
        if (this.f32448f != i10) {
            throw new j("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final int b() {
        int i10 = this.f32450h;
        if (i10 == Integer.MAX_VALUE) {
            return -1;
        }
        return i10 - (this.f32449g + this.f32446d);
    }

    public final void d(int i10) {
        this.f32450h = i10;
        p();
    }

    public final int e(int i10) throws j {
        if (i10 < 0) {
            throw new j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i11 = this.f32449g + this.f32446d + i10;
        int i12 = this.f32450h;
        if (i11 > i12) {
            throw j.a();
        }
        this.f32450h = i11;
        p();
        return i12;
    }

    public final o f() {
        int iL = l();
        int i10 = this.f32444b;
        int i11 = this.f32446d;
        if (iL > i10 - i11 || iL <= 0) {
            return iL == 0 ? c.f32436a : new o(i(iL));
        }
        o oVar = c.f32436a;
        byte[] bArr = new byte[iL];
        System.arraycopy(this.f32443a, i11, bArr, 0, iL);
        o oVar2 = new o(bArr);
        this.f32446d += iL;
        return oVar2;
    }

    public final int g() {
        return l();
    }

    public final <T extends p> T h(r<T> rVar, f fVar) throws j {
        int iL = l();
        if (this.f32451i >= 64) {
            throw new j("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iE = e(iL);
        this.f32451i++;
        T tA = rVar.a(this, fVar);
        a(0);
        this.f32451i--;
        d(iE);
        return tA;
    }

    public final byte[] i(int i10) throws j {
        if (i10 <= 0) {
            if (i10 == 0) {
                return i.f32484a;
            }
            throw new j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i11 = this.f32449g;
        int i12 = this.f32446d;
        int i13 = i11 + i12 + i10;
        int i14 = this.f32450h;
        if (i13 > i14) {
            s((i14 - i11) - i12);
            throw j.a();
        }
        byte[] bArr = this.f32443a;
        if (i10 < 4096) {
            byte[] bArr2 = new byte[i10];
            int i15 = this.f32444b - i12;
            System.arraycopy(bArr, i12, bArr2, 0, i15);
            this.f32446d = this.f32444b;
            int i16 = i10 - i15;
            if (i16 > 0) {
                q(i16);
            }
            System.arraycopy(bArr, 0, bArr2, i15, i16);
            this.f32446d = i16;
            return bArr2;
        }
        int i17 = this.f32444b;
        this.f32449g = i11 + i17;
        this.f32446d = 0;
        this.f32444b = 0;
        int length = i17 - i12;
        int i18 = i10 - length;
        ArrayList<byte[]> arrayList = new ArrayList();
        while (i18 > 0) {
            int iMin = Math.min(i18, 4096);
            byte[] bArr3 = new byte[iMin];
            int i19 = 0;
            while (i19 < iMin) {
                InputStream inputStream = this.f32447e;
                int i20 = inputStream == null ? -1 : inputStream.read(bArr3, i19, iMin - i19);
                if (i20 == -1) {
                    throw j.a();
                }
                this.f32449g += i20;
                i19 += i20;
            }
            i18 -= iMin;
            arrayList.add(bArr3);
        }
        byte[] bArr4 = new byte[i10];
        System.arraycopy(bArr, i12, bArr4, 0, length);
        for (byte[] bArr5 : arrayList) {
            System.arraycopy(bArr5, 0, bArr4, length, bArr5.length);
            length += bArr5.length;
        }
        return bArr4;
    }

    public final int j() throws j {
        int i10 = this.f32446d;
        if (this.f32444b - i10 < 4) {
            q(4);
            i10 = this.f32446d;
        }
        this.f32446d = i10 + 4;
        byte[] bArr = this.f32443a;
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public final long k() throws j {
        int i10 = this.f32446d;
        if (this.f32444b - i10 < 8) {
            q(8);
            i10 = this.f32446d;
        }
        this.f32446d = i10 + 8;
        byte[] bArr = this.f32443a;
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    public final int l() {
        int i10;
        int i11 = this.f32446d;
        int i12 = this.f32444b;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f32443a;
            byte b10 = bArr[i11];
            if (b10 >= 0) {
                this.f32446d = i13;
                return b10;
            }
            if (i12 - i13 >= 9) {
                int i14 = i11 + 2;
                int i15 = (bArr[i13] << 7) ^ b10;
                long j10 = i15;
                if (j10 < 0) {
                    i10 = (int) ((-128) ^ j10);
                } else {
                    int i16 = i11 + 3;
                    int i17 = (bArr[i14] << 14) ^ i15;
                    long j11 = i17;
                    if (j11 >= 0) {
                        i10 = (int) (16256 ^ j11);
                    } else {
                        int i18 = i11 + 4;
                        int i19 = i17 ^ (bArr[i16] << 21);
                        long j12 = i19;
                        if (j12 < 0) {
                            i10 = (int) ((-2080896) ^ j12);
                        } else {
                            i16 = i11 + 5;
                            byte b11 = bArr[i18];
                            int i20 = (int) (((long) (i19 ^ (b11 << 28))) ^ 266354560);
                            if (b11 < 0) {
                                i18 = i11 + 6;
                                if (bArr[i16] < 0) {
                                    i16 = i11 + 7;
                                    if (bArr[i18] < 0) {
                                        i18 = i11 + 8;
                                        if (bArr[i16] < 0) {
                                            i16 = i11 + 9;
                                            if (bArr[i18] < 0) {
                                                int i21 = i11 + 10;
                                                if (bArr[i16] >= 0) {
                                                    i14 = i21;
                                                    i10 = i20;
                                                }
                                            }
                                        }
                                    }
                                }
                                i10 = i20;
                            }
                            i10 = i20;
                        }
                        i14 = i18;
                    }
                    i14 = i16;
                }
                this.f32446d = i14;
                return i10;
            }
        }
        return (int) n();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b6, code lost:
    
        if (r3[r2] < 0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long m() {
        /*
            r12 = this;
            int r0 = r12.f32446d
            int r1 = r12.f32444b
            if (r1 != r0) goto L8
            goto Lb8
        L8:
            int r2 = r0 + 1
            byte[] r3 = r12.f32443a
            r4 = r3[r0]
            if (r4 < 0) goto L14
            r12.f32446d = r2
            long r0 = (long) r4
            return r0
        L14:
            int r1 = r1 - r2
            r5 = 9
            if (r1 >= r5) goto L1b
            goto Lb8
        L1b:
            int r1 = r0 + 2
            r2 = r3[r2]
            int r2 = r2 << 7
            r2 = r2 ^ r4
            long r4 = (long) r2
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L2e
            r2 = -128(0xffffffffffffff80, double:NaN)
        L2b:
            long r2 = r2 ^ r4
            goto Lc1
        L2e:
            int r2 = r0 + 3
            r1 = r3[r1]
            int r1 = r1 << 14
            long r8 = (long) r1
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L42
            r0 = 16256(0x3f80, double:8.0315E-320)
        L3c:
            long r0 = r0 ^ r4
            r10 = r0
            r1 = r2
            r2 = r10
            goto Lc1
        L42:
            int r1 = r0 + 4
            r2 = r3[r2]
            int r2 = r2 << 21
            long r8 = (long) r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L52
            r2 = -2080896(0xffffffffffe03f80, double:NaN)
            goto L2b
        L52:
            int r2 = r0 + 5
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 28
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L63
            r0 = 266354560(0xfe03f80, double:1.315966377E-315)
            goto L3c
        L63:
            int r1 = r0 + 6
            r2 = r3[r2]
            long r8 = (long) r2
            r2 = 35
            long r8 = r8 << r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L76
            r2 = -34093383808(0xfffffff80fe03f80, double:NaN)
            goto L2b
        L76:
            int r2 = r0 + 7
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 42
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L89
            r0 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
            goto L3c
        L89:
            int r1 = r0 + 8
            r2 = r3[r2]
            long r8 = (long) r2
            r2 = 49
            long r8 = r8 << r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L9c
            r2 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
            goto L2b
        L9c:
            int r2 = r0 + 9
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 56
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            r8 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 >= 0) goto Lbf
            int r1 = r0 + 10
            r0 = r3[r2]
            long r2 = (long) r0
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 >= 0) goto Lbd
        Lb8:
            long r0 = r12.n()
            return r0
        Lbd:
            r2 = r4
            goto Lc1
        Lbf:
            r1 = r2
            goto Lbd
        Lc1:
            r12.f32446d = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p174kotlin.reflect.jvm.internal.impl.protobuf.d.m():long");
    }

    public final long n() throws j {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            if (this.f32446d == this.f32444b) {
                q(1);
            }
            int i11 = this.f32446d;
            this.f32446d = i11 + 1;
            byte b10 = this.f32443a[i11];
            j10 |= ((long) (b10 & 127)) << i10;
            if ((b10 & 128) == 0) {
                return j10;
            }
        }
        throw new j("CodedInputStream encountered a malformed varint.");
    }

    public final int o() throws j {
        if (this.f32446d == this.f32444b && !t(1)) {
            this.f32448f = 0;
            return 0;
        }
        int iL = l();
        this.f32448f = iL;
        if ((iL >>> 3) != 0) {
            return iL;
        }
        throw new j("Protocol message contained an invalid tag (zero).");
    }

    public final void p() {
        int i10 = this.f32444b + this.f32445c;
        this.f32444b = i10;
        int i11 = this.f32449g + i10;
        int i12 = this.f32450h;
        if (i11 <= i12) {
            this.f32445c = 0;
            return;
        }
        int i13 = i11 - i12;
        this.f32445c = i13;
        this.f32444b = i10 - i13;
    }

    public final void q(int i10) throws j {
        if (!t(i10)) {
            throw j.a();
        }
    }

    public final boolean r(int i10, e eVar) throws j {
        int iO;
        int i11 = i10 & 7;
        if (i11 == 0) {
            long jM = m();
            eVar.v(i10);
            eVar.w(jM);
            return true;
        }
        if (i11 == 1) {
            long jK = k();
            eVar.v(i10);
            eVar.u(jK);
            return true;
        }
        if (i11 == 2) {
            o oVarF = f();
            eVar.v(i10);
            eVar.v(oVarF.size());
            eVar.r(oVarF);
            return true;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw new j("Protocol message tag had invalid wire type.");
            }
            int iJ = j();
            eVar.v(i10);
            eVar.t(iJ);
            return true;
        }
        eVar.v(i10);
        do {
            iO = o();
            if (iO == 0) {
                break;
            }
        } while (r(iO, eVar));
        int i12 = ((i10 >>> 3) << 3) | 4;
        a(i12);
        eVar.v(i12);
        return true;
    }

    public final void s(int i10) throws j {
        int i11 = this.f32444b;
        int i12 = this.f32446d;
        int i13 = i11 - i12;
        if (i10 <= i13 && i10 >= 0) {
            this.f32446d = i12 + i10;
            return;
        }
        if (i10 < 0) {
            throw new j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i14 = this.f32449g;
        int i15 = i14 + i12 + i10;
        int i16 = this.f32450h;
        if (i15 > i16) {
            s((i16 - i14) - i12);
            throw j.a();
        }
        this.f32446d = i11;
        q(1);
        while (true) {
            int i17 = i10 - i13;
            int i18 = this.f32444b;
            if (i17 <= i18) {
                this.f32446d = i17;
                return;
            } else {
                i13 += i18;
                this.f32446d = i18;
                q(1);
            }
        }
    }

    public final boolean t(int i10) throws IOException {
        InputStream inputStream;
        int i11 = this.f32446d;
        int i12 = i11 + i10;
        int i13 = this.f32444b;
        if (i12 <= i13) {
            StringBuilder sb2 = new StringBuilder(77);
            sb2.append("refillBuffer() called when ");
            sb2.append(i10);
            sb2.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb2.toString());
        }
        if (this.f32449g + i11 + i10 <= this.f32450h && (inputStream = this.f32447e) != null) {
            byte[] bArr = this.f32443a;
            if (i11 > 0) {
                if (i13 > i11) {
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f32449g += i11;
                this.f32444b -= i11;
                this.f32446d = 0;
            }
            int i14 = this.f32444b;
            int i15 = inputStream.read(bArr, i14, bArr.length - i14);
            if (i15 == 0 || i15 < -1 || i15 > bArr.length) {
                StringBuilder sb3 = new StringBuilder(MlKitException.MODEL_HASH_MISMATCH);
                sb3.append("InputStream#read(byte[]) returned invalid result: ");
                sb3.append(i15);
                sb3.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb3.toString());
            }
            if (i15 > 0) {
                this.f32444b += i15;
                if ((this.f32449g + i10) - 67108864 > 0) {
                    throw new j("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
                }
                p();
                if (this.f32444b >= i10) {
                    return true;
                }
                return t(i10);
            }
        }
        return false;
    }
}
