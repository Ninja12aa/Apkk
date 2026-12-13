package S0;

import android.net.Uri;
import java.util.Map;
import y0.AbstractC1506a;
import y0.C1521p;

/* loaded from: classes.dex */
public final class A implements A0.h {

    /* renamed from: a, reason: collision with root package name */
    public final A0.h f5872a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5873b;

    /* renamed from: c, reason: collision with root package name */
    public final X f5874c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f5875d;

    /* renamed from: e, reason: collision with root package name */
    public int f5876e;

    public A(A0.h hVar, int i9, X x8) {
        AbstractC1506a.c(i9 > 0);
        this.f5872a = hVar;
        this.f5873b = i9;
        this.f5874c = x8;
        this.f5875d = new byte[1];
        this.f5876e = i9;
    }

    @Override // A0.h
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // A0.h
    public final void i(A0.B b9) {
        b9.getClass();
        this.f5872a.i(b9);
    }

    @Override // A0.h
    public final Map l() {
        return this.f5872a.l();
    }

    @Override // v0.InterfaceC1365h
    public final int read(byte[] bArr, int i9, int i10) {
        int i11 = this.f5876e;
        A0.h hVar = this.f5872a;
        if (i11 == 0) {
            byte[] bArr2 = this.f5875d;
            if (hVar.read(bArr2, 0, 1) != -1) {
                int i12 = (bArr2[0] & 255) << 4;
                if (i12 != 0) {
                    byte[] bArr3 = new byte[i12];
                    int i13 = i12;
                    int i14 = 0;
                    while (i13 > 0) {
                        int read = hVar.read(bArr3, i14, i13);
                        if (read != -1) {
                            i14 += read;
                            i13 -= read;
                        }
                    }
                    while (i12 > 0 && bArr3[i12 - 1] == 0) {
                        i12--;
                    }
                    if (i12 > 0) {
                        C1521p c1521p = new C1521p(bArr3, i12);
                        X x8 = this.f5874c;
                        long max = !x8.f5955y ? x8.f5952v : Math.max(x8.f5956z.y(true), x8.f5952v);
                        int a2 = c1521p.a();
                        a1.I i15 = x8.f5954x;
                        i15.getClass();
                        i15.d(c1521p, a2, 0);
                        i15.b(max, 1, a2, 0, null);
                        x8.f5955y = true;
                    }
                }
                this.f5876e = this.f5873b;
            }
            return -1;
        }
        int read2 = hVar.read(bArr, i9, Math.min(this.f5876e, i10));
        if (read2 != -1) {
            this.f5876e -= read2;
        }
        return read2;
    }

    @Override // A0.h
    public final Uri s() {
        return this.f5872a.s();
    }

    @Override // A0.h
    public final long z(A0.k kVar) {
        throw new UnsupportedOperationException();
    }
}
