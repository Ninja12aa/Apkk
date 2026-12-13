package F0;

import a1.C;
import a1.I;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import i1.C0807c;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class l implements k, a1.r, a1.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2178a;

    /* renamed from: b, reason: collision with root package name */
    public long f2179b;

    /* renamed from: c, reason: collision with root package name */
    public Object f2180c;

    public /* synthetic */ l(long j9, Object obj, int i9) {
        this.f2178a = i9;
        this.f2179b = j9;
        this.f2180c = obj;
    }

    @Override // F0.k
    public long A(long j9) {
        return ((a1.l) this.f2180c).f8352a;
    }

    @Override // a1.r
    public void B(int i9) {
        ((a1.n) this.f2180c).b(i9, false);
    }

    @Override // a1.r
    public long C() {
        return ((a1.n) this.f2180c).f8368d - this.f2179b;
    }

    @Override // F0.k
    public long D(long j9, long j10) {
        return ((a1.l) this.f2180c).f8352a;
    }

    public void E(int i9) {
        if (i9 < 64) {
            this.f2179b &= ~(1 << i9);
            return;
        }
        l lVar = (l) this.f2180c;
        if (lVar != null) {
            lVar.E(i9 - 64);
        }
    }

    public int F(int i9) {
        l lVar = (l) this.f2180c;
        if (lVar == null) {
            return i9 >= 64 ? Long.bitCount(this.f2179b) : Long.bitCount(this.f2179b & ((1 << i9) - 1));
        }
        if (i9 < 64) {
            return Long.bitCount(this.f2179b & ((1 << i9) - 1));
        }
        return Long.bitCount(this.f2179b) + lVar.F(i9 - 64);
    }

    public void G(BufferedInputStream bufferedInputStream) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[16384];
            int i9 = 0;
            while (true) {
                int read = bufferedInputStream.read(bArr, 0, 16384);
                if (read == -1) {
                    byteArrayOutputStream.flush();
                    ((TaskCompletionSource) this.f2180c).setResult(byteArrayOutputStream.toByteArray());
                    bufferedInputStream.close();
                    return;
                } else {
                    i9 += read;
                    if (i9 > this.f2179b) {
                        Log.e("StorageReference", "the maximum allowed buffer size was exceeded.");
                        throw new IndexOutOfBoundsException("the maximum allowed buffer size was exceeded.");
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            }
        } catch (Throwable th) {
            bufferedInputStream.close();
            throw th;
        }
    }

    public void H() {
        if (((l) this.f2180c) == null) {
            this.f2180c = new l();
        }
    }

    public boolean I(int i9) {
        if (i9 < 64) {
            return (this.f2179b & (1 << i9)) != 0;
        }
        H();
        return ((l) this.f2180c).I(i9 - 64);
    }

    public void J(int i9, boolean z8) {
        if (i9 >= 64) {
            H();
            ((l) this.f2180c).J(i9 - 64, z8);
            return;
        }
        long j9 = this.f2179b;
        boolean z9 = (Long.MIN_VALUE & j9) != 0;
        long j10 = (1 << i9) - 1;
        this.f2179b = ((j9 & (~j10)) << 1) | (j9 & j10);
        if (z8) {
            M(i9);
        } else {
            E(i9);
        }
        if (z9 || ((l) this.f2180c) != null) {
            H();
            ((l) this.f2180c).J(0, z9);
        }
    }

    public boolean K(int i9) {
        if (i9 >= 64) {
            H();
            return ((l) this.f2180c).K(i9 - 64);
        }
        long j9 = 1 << i9;
        long j10 = this.f2179b;
        boolean z8 = (j10 & j9) != 0;
        long j11 = j10 & (~j9);
        this.f2179b = j11;
        long j12 = j9 - 1;
        this.f2179b = (j11 & j12) | Long.rotateRight((~j12) & j11, 1);
        l lVar = (l) this.f2180c;
        if (lVar != null) {
            if (lVar.I(0)) {
                M(63);
            }
            ((l) this.f2180c).K(0);
        }
        return z8;
    }

    public void L() {
        this.f2179b = 0L;
        l lVar = (l) this.f2180c;
        if (lVar != null) {
            lVar.L();
        }
    }

    public void M(int i9) {
        if (i9 < 64) {
            this.f2179b |= 1 << i9;
        } else {
            H();
            ((l) this.f2180c).M(i9 - 64);
        }
    }

    @Override // F0.k
    public long b(long j9) {
        return ((a1.l) this.f2180c).f8356e[(int) j9] - this.f2179b;
    }

    @Override // F0.k
    public long c(long j9, long j10) {
        return AbstractC1527v.e(((a1.l) this.f2180c).f8356e, j9 + this.f2179b, true);
    }

    @Override // a1.r
    public boolean d(byte[] bArr, int i9, int i10, boolean z8) {
        return ((a1.n) this.f2180c).d(bArr, 0, i10, z8);
    }

    @Override // F0.k
    public long e(long j9, long j10) {
        return ((a1.l) this.f2180c).f8355d[(int) j9];
    }

    @Override // a1.r
    public long g() {
        return ((a1.n) this.f2180c).f8367c - this.f2179b;
    }

    @Override // a1.s
    public void h(C c3) {
        ((a1.s) this.f2180c).h(new C0807c(this, c3, c3));
    }

    @Override // a1.s
    public void j() {
        ((a1.s) this.f2180c).j();
    }

    @Override // F0.k
    public long k(long j9, long j10) {
        return 0L;
    }

    @Override // F0.k
    public long m(long j9, long j10) {
        return -9223372036854775807L;
    }

    @Override // F0.k
    public G0.j n(long j9) {
        return new G0.j(((a1.l) this.f2180c).f8354c[(int) j9], r1.f8353b[r7], null);
    }

    @Override // a1.r
    public void o() {
        ((a1.n) this.f2180c).f8370f = 0;
    }

    @Override // a1.r
    public void p(int i9) {
        ((a1.n) this.f2180c).k(i9, false);
    }

    @Override // F0.k
    public boolean q() {
        return true;
    }

    @Override // v0.InterfaceC1365h
    public int read(byte[] bArr, int i9, int i10) {
        return ((a1.n) this.f2180c).read(bArr, i9, i10);
    }

    @Override // a1.r
    public void readFully(byte[] bArr, int i9, int i10) {
        ((a1.n) this.f2180c).d(bArr, i9, i10, false);
    }

    @Override // a1.r
    public boolean t(byte[] bArr, int i9, int i10, boolean z8) {
        return ((a1.n) this.f2180c).t(bArr, i9, i10, z8);
    }

    public String toString() {
        switch (this.f2178a) {
            case 1:
                if (((l) this.f2180c) == null) {
                    return Long.toBinaryString(this.f2179b);
                }
                return ((l) this.f2180c).toString() + "xx" + Long.toBinaryString(this.f2179b);
            default:
                return super.toString();
        }
    }

    @Override // a1.r
    public long u() {
        return ((a1.n) this.f2180c).u() - this.f2179b;
    }

    @Override // F0.k
    public long v() {
        return 0L;
    }

    @Override // a1.s
    public I w(int i9, int i10) {
        return ((a1.s) this.f2180c).w(i9, i10);
    }

    @Override // a1.r
    public void y(byte[] bArr, int i9, int i10) {
        ((a1.n) this.f2180c).t(bArr, i9, i10, false);
    }

    public /* synthetic */ l(Object obj, long j9, int i9) {
        this.f2178a = i9;
        this.f2180c = obj;
        this.f2179b = j9;
    }

    public l(a1.n nVar, long j9) {
        this.f2178a = 5;
        this.f2180c = nVar;
        AbstractC1506a.c(nVar.f8368d >= j9);
        this.f2179b = j9;
    }

    public l() {
        this.f2178a = 1;
        this.f2179b = 0L;
    }
}
