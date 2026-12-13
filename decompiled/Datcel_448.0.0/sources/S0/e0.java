package S0;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.Arrays;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final W0.e f6045a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6046b;

    /* renamed from: c, reason: collision with root package name */
    public final C1521p f6047c;

    /* renamed from: d, reason: collision with root package name */
    public d0 f6048d;

    /* renamed from: e, reason: collision with root package name */
    public d0 f6049e;

    /* renamed from: f, reason: collision with root package name */
    public d0 f6050f;

    /* renamed from: g, reason: collision with root package name */
    public long f6051g;

    public e0(W0.e eVar) {
        this.f6045a = eVar;
        int i9 = eVar.f7179b;
        this.f6046b = i9;
        this.f6047c = new C1521p(32);
        d0 d0Var = new d0(i9, 0L);
        this.f6048d = d0Var;
        this.f6049e = d0Var;
        this.f6050f = d0Var;
    }

    public static d0 d(d0 d0Var, long j9, ByteBuffer byteBuffer, int i9) {
        while (j9 >= d0Var.f6037b) {
            d0Var = (d0) d0Var.f6039d;
        }
        while (i9 > 0) {
            int min = Math.min(i9, (int) (d0Var.f6037b - j9));
            W0.a aVar = (W0.a) d0Var.f6038c;
            byteBuffer.put(aVar.f7169a, ((int) (j9 - d0Var.f6036a)) + aVar.f7170b, min);
            i9 -= min;
            j9 += min;
            if (j9 == d0Var.f6037b) {
                d0Var = (d0) d0Var.f6039d;
            }
        }
        return d0Var;
    }

    public static d0 e(d0 d0Var, long j9, byte[] bArr, int i9) {
        while (j9 >= d0Var.f6037b) {
            d0Var = (d0) d0Var.f6039d;
        }
        int i10 = i9;
        while (i10 > 0) {
            int min = Math.min(i10, (int) (d0Var.f6037b - j9));
            W0.a aVar = (W0.a) d0Var.f6038c;
            System.arraycopy(aVar.f7169a, ((int) (j9 - d0Var.f6036a)) + aVar.f7170b, bArr, i9 - i10, min);
            i10 -= min;
            j9 += min;
            if (j9 == d0Var.f6037b) {
                d0Var = (d0) d0Var.f6039d;
            }
        }
        return d0Var;
    }

    public static d0 f(d0 d0Var, B0.g gVar, K0.g gVar2, C1521p c1521p) {
        int i9;
        if (gVar.p(1073741824)) {
            long j9 = gVar2.f4036b;
            c1521p.G(1);
            d0 e9 = e(d0Var, j9, c1521p.f17717a, 1);
            long j10 = j9 + 1;
            byte b9 = c1521p.f17717a[0];
            boolean z8 = (b9 & 128) != 0;
            int i10 = b9 & Byte.MAX_VALUE;
            B0.c cVar = gVar.f252d;
            byte[] bArr = cVar.f241a;
            if (bArr == null) {
                cVar.f241a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            d0Var = e(e9, j10, cVar.f241a, i10);
            long j11 = j10 + i10;
            if (z8) {
                c1521p.G(2);
                d0Var = e(d0Var, j11, c1521p.f17717a, 2);
                j11 += 2;
                i9 = c1521p.D();
            } else {
                i9 = 1;
            }
            int[] iArr = cVar.f244d;
            if (iArr == null || iArr.length < i9) {
                iArr = new int[i9];
            }
            int[] iArr2 = cVar.f245e;
            if (iArr2 == null || iArr2.length < i9) {
                iArr2 = new int[i9];
            }
            if (z8) {
                int i11 = i9 * 6;
                c1521p.G(i11);
                d0Var = e(d0Var, j11, c1521p.f17717a, i11);
                j11 += i11;
                c1521p.J(0);
                for (int i12 = 0; i12 < i9; i12++) {
                    iArr[i12] = c1521p.D();
                    iArr2[i12] = c1521p.B();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = gVar2.f4035a - ((int) (j11 - gVar2.f4036b));
            }
            a1.H h9 = (a1.H) gVar2.f4037c;
            String str = AbstractC1527v.f17731a;
            byte[] bArr2 = h9.f8268b;
            byte[] bArr3 = cVar.f241a;
            cVar.f246f = i9;
            cVar.f244d = iArr;
            cVar.f245e = iArr2;
            cVar.f242b = bArr2;
            cVar.f241a = bArr3;
            int i13 = h9.f8267a;
            cVar.f243c = i13;
            int i14 = h9.f8269c;
            cVar.f247g = i14;
            int i15 = h9.f8270d;
            cVar.f248h = i15;
            MediaCodec.CryptoInfo cryptoInfo = cVar.f249i;
            cryptoInfo.numSubSamples = i9;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i13;
            A0.l lVar = cVar.f250j;
            lVar.getClass();
            MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) lVar.f51c;
            pattern.set(i14, i15);
            ((MediaCodec.CryptoInfo) lVar.f50b).setPattern(pattern);
            long j12 = gVar2.f4036b;
            int i16 = (int) (j11 - j12);
            gVar2.f4036b = j12 + i16;
            gVar2.f4035a -= i16;
        }
        if (!gVar.p(268435456)) {
            gVar.C(gVar2.f4035a);
            return d(d0Var, gVar2.f4036b, gVar.f253e, gVar2.f4035a);
        }
        c1521p.G(4);
        d0 e10 = e(d0Var, gVar2.f4036b, c1521p.f17717a, 4);
        int B8 = c1521p.B();
        gVar2.f4036b += 4;
        gVar2.f4035a -= 4;
        gVar.C(B8);
        d0 d4 = d(e10, gVar2.f4036b, gVar.f253e, B8);
        gVar2.f4036b += B8;
        int i17 = gVar2.f4035a - B8;
        gVar2.f4035a = i17;
        ByteBuffer byteBuffer = gVar.f256u;
        if (byteBuffer == null || byteBuffer.capacity() < i17) {
            gVar.f256u = ByteBuffer.allocate(i17);
        } else {
            gVar.f256u.clear();
        }
        return d(d4, gVar2.f4036b, gVar.f256u, gVar2.f4035a);
    }

    public final void a(d0 d0Var) {
        if (((W0.a) d0Var.f6038c) == null) {
            return;
        }
        W0.e eVar = this.f6045a;
        synchronized (eVar) {
            d0 d0Var2 = d0Var;
            while (d0Var2 != null) {
                try {
                    W0.a[] aVarArr = eVar.f7183f;
                    int i9 = eVar.f7182e;
                    eVar.f7182e = i9 + 1;
                    W0.a aVar = (W0.a) d0Var2.f6038c;
                    aVar.getClass();
                    aVarArr[i9] = aVar;
                    eVar.f7181d--;
                    d0Var2 = (d0) d0Var2.f6039d;
                    if (d0Var2 == null || ((W0.a) d0Var2.f6038c) == null) {
                        d0Var2 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            eVar.notifyAll();
        }
        d0Var.f6038c = null;
        d0Var.f6039d = null;
    }

    public final void b(long j9) {
        d0 d0Var;
        if (j9 == -1) {
            return;
        }
        while (true) {
            d0Var = this.f6048d;
            if (j9 < d0Var.f6037b) {
                break;
            }
            W0.e eVar = this.f6045a;
            W0.a aVar = (W0.a) d0Var.f6038c;
            synchronized (eVar) {
                W0.a[] aVarArr = eVar.f7183f;
                int i9 = eVar.f7182e;
                eVar.f7182e = i9 + 1;
                aVarArr[i9] = aVar;
                eVar.f7181d--;
                eVar.notifyAll();
            }
            d0 d0Var2 = this.f6048d;
            d0Var2.f6038c = null;
            d0 d0Var3 = (d0) d0Var2.f6039d;
            d0Var2.f6039d = null;
            this.f6048d = d0Var3;
        }
        if (this.f6049e.f6036a < d0Var.f6036a) {
            this.f6049e = d0Var;
        }
    }

    public final int c(int i9) {
        W0.a aVar;
        d0 d0Var = this.f6050f;
        if (((W0.a) d0Var.f6038c) == null) {
            W0.e eVar = this.f6045a;
            synchronized (eVar) {
                try {
                    int i10 = eVar.f7181d + 1;
                    eVar.f7181d = i10;
                    int i11 = eVar.f7182e;
                    if (i11 > 0) {
                        W0.a[] aVarArr = eVar.f7183f;
                        int i12 = i11 - 1;
                        eVar.f7182e = i12;
                        aVar = aVarArr[i12];
                        aVar.getClass();
                        eVar.f7183f[eVar.f7182e] = null;
                    } else {
                        W0.a aVar2 = new W0.a(new byte[eVar.f7179b], 0);
                        W0.a[] aVarArr2 = eVar.f7183f;
                        if (i10 > aVarArr2.length) {
                            eVar.f7183f = (W0.a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
                        }
                        aVar = aVar2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            d0 d0Var2 = new d0(this.f6046b, this.f6050f.f6037b);
            d0Var.f6038c = aVar;
            d0Var.f6039d = d0Var2;
        }
        return Math.min(i9, (int) (this.f6050f.f6037b - this.f6051g));
    }
}
