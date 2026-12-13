package a1;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import v0.AbstractC1382y;
import v0.InterfaceC1365h;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class n implements r {

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1365h f8366b;

    /* renamed from: c, reason: collision with root package name */
    public final long f8367c;

    /* renamed from: d, reason: collision with root package name */
    public long f8368d;

    /* renamed from: f, reason: collision with root package name */
    public int f8370f;

    /* renamed from: t, reason: collision with root package name */
    public int f8371t;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f8369e = new byte[65536];

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f8365a = new byte[4096];

    static {
        AbstractC1382y.a("media3.extractor");
    }

    public n(InterfaceC1365h interfaceC1365h, long j9, long j10) {
        this.f8366b = interfaceC1365h;
        this.f8368d = j9;
        this.f8367c = j10;
    }

    @Override // a1.r
    public final void B(int i9) {
        b(i9, false);
    }

    @Override // a1.r
    public final long C() {
        return this.f8368d;
    }

    public final boolean b(int i9, boolean z8) {
        c(i9);
        int i10 = this.f8371t - this.f8370f;
        while (i10 < i9) {
            int i11 = i9;
            boolean z9 = z8;
            i10 = h(this.f8369e, this.f8370f, i11, i10, z9);
            if (i10 == -1) {
                return false;
            }
            this.f8371t = this.f8370f + i10;
            i9 = i11;
            z8 = z9;
        }
        this.f8370f += i9;
        return true;
    }

    public final void c(int i9) {
        int i10 = this.f8370f + i9;
        byte[] bArr = this.f8369e;
        if (i10 > bArr.length) {
            this.f8369e = Arrays.copyOf(this.f8369e, AbstractC1527v.i(bArr.length * 2, 65536 + i10, i10 + 524288));
        }
    }

    @Override // a1.r
    public final boolean d(byte[] bArr, int i9, int i10, boolean z8) {
        int min;
        int i11 = this.f8371t;
        if (i11 == 0) {
            min = 0;
        } else {
            min = Math.min(i11, i10);
            System.arraycopy(this.f8369e, 0, bArr, i9, min);
            m(min);
        }
        int i12 = min;
        while (i12 < i10 && i12 != -1) {
            i12 = h(bArr, i9, i10, i12, z8);
        }
        if (i12 != -1) {
            this.f8368d += i12;
        }
        return i12 != -1;
    }

    public final int e(byte[] bArr, int i9, int i10) {
        n nVar;
        int min;
        c(i10);
        int i11 = this.f8371t;
        int i12 = this.f8370f;
        int i13 = i11 - i12;
        if (i13 == 0) {
            nVar = this;
            min = nVar.h(this.f8369e, i12, i10, 0, true);
            if (min == -1) {
                return -1;
            }
            nVar.f8371t += min;
        } else {
            nVar = this;
            min = Math.min(i10, i13);
        }
        System.arraycopy(nVar.f8369e, nVar.f8370f, bArr, i9, min);
        nVar.f8370f += min;
        return min;
    }

    @Override // a1.r
    public final long g() {
        return this.f8367c;
    }

    public final int h(byte[] bArr, int i9, int i10, int i11, boolean z8) {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int read = this.f8366b.read(bArr, i9 + i11, i10 - i11);
        if (read != -1) {
            return i11 + read;
        }
        if (i11 == 0 && z8) {
            return -1;
        }
        throw new EOFException();
    }

    public final int j(int i9) {
        n nVar;
        int min = Math.min(this.f8371t, i9);
        m(min);
        if (min == 0) {
            byte[] bArr = this.f8365a;
            nVar = this;
            min = nVar.h(bArr, 0, Math.min(i9, bArr.length), 0, true);
        } else {
            nVar = this;
        }
        if (min != -1) {
            nVar.f8368d += min;
        }
        return min;
    }

    public final boolean k(int i9, boolean z8) {
        int min = Math.min(this.f8371t, i9);
        m(min);
        int i10 = min;
        while (i10 < i9 && i10 != -1) {
            byte[] bArr = this.f8365a;
            i10 = h(bArr, -i10, Math.min(i9, bArr.length + i10), i10, z8);
        }
        if (i10 != -1) {
            this.f8368d += i10;
        }
        return i10 != -1;
    }

    public final void m(int i9) {
        int i10 = this.f8371t - i9;
        this.f8371t = i10;
        this.f8370f = 0;
        byte[] bArr = this.f8369e;
        byte[] bArr2 = i10 < bArr.length - 524288 ? new byte[65536 + i10] : bArr;
        System.arraycopy(bArr, i9, bArr2, 0, i10);
        this.f8369e = bArr2;
    }

    @Override // a1.r
    public final void o() {
        this.f8370f = 0;
    }

    @Override // a1.r
    public final void p(int i9) {
        k(i9, false);
    }

    @Override // v0.InterfaceC1365h
    public final int read(byte[] bArr, int i9, int i10) {
        n nVar;
        int i11 = this.f8371t;
        int i12 = 0;
        if (i11 != 0) {
            int min = Math.min(i11, i10);
            System.arraycopy(this.f8369e, 0, bArr, i9, min);
            m(min);
            i12 = min;
        }
        if (i12 == 0) {
            nVar = this;
            i12 = nVar.h(bArr, i9, i10, 0, true);
        } else {
            nVar = this;
        }
        if (i12 != -1) {
            nVar.f8368d += i12;
        }
        return i12;
    }

    @Override // a1.r
    public final void readFully(byte[] bArr, int i9, int i10) {
        d(bArr, i9, i10, false);
    }

    @Override // a1.r
    public final boolean t(byte[] bArr, int i9, int i10, boolean z8) {
        if (!b(i10, z8)) {
            return false;
        }
        System.arraycopy(this.f8369e, this.f8370f - i10, bArr, i9, i10);
        return true;
    }

    @Override // a1.r
    public final long u() {
        return this.f8368d + this.f8370f;
    }

    @Override // a1.r
    public final void y(byte[] bArr, int i9, int i10) {
        t(bArr, i9, i10, false);
    }
}
