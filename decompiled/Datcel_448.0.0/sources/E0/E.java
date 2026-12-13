package E0;

import java.nio.ByteBuffer;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import w0.AbstractC1409h;
import w0.C1406e;
import w0.C1407f;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class E extends AbstractC1409h {

    /* renamed from: n, reason: collision with root package name */
    public int f1877n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f1878o;

    /* renamed from: p, reason: collision with root package name */
    public int f1879p;

    /* renamed from: q, reason: collision with root package name */
    public long f1880q;

    /* renamed from: s, reason: collision with root package name */
    public byte[] f1882s;

    /* renamed from: v, reason: collision with root package name */
    public byte[] f1885v;

    /* renamed from: r, reason: collision with root package name */
    public int f1881r = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f1883t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f1884u = 0;
    public final long l = PipesConfigBase.DEFAULT_MAX_FOR_EMIT_BATCH;

    /* renamed from: i, reason: collision with root package name */
    public final float f1874i = 0.2f;
    public final long m = 2000000;

    /* renamed from: k, reason: collision with root package name */
    public final int f1876k = 10;

    /* renamed from: j, reason: collision with root package name */
    public final short f1875j = 1024;

    public E() {
        byte[] bArr = AbstractC1527v.f17732b;
        this.f1882s = bArr;
        this.f1885v = bArr;
    }

    @Override // w0.InterfaceC1408g
    public final void f(ByteBuffer byteBuffer) {
        int limit;
        int position;
        while (byteBuffer.hasRemaining() && !this.f17248g.hasRemaining()) {
            int i9 = this.f1879p;
            short s5 = this.f1875j;
            if (i9 == 0) {
                int limit2 = byteBuffer.limit();
                byteBuffer.limit(Math.min(limit2, byteBuffer.position() + this.f1882s.length));
                int limit3 = byteBuffer.limit() - 1;
                while (true) {
                    if (limit3 < byteBuffer.position()) {
                        position = byteBuffer.position();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(limit3) << 8) | (byteBuffer.get(limit3 - 1) & ForkServer.ERROR)) > s5) {
                        int i10 = this.f1877n;
                        position = ((limit3 / i10) * i10) + i10;
                        break;
                    }
                    limit3 -= 2;
                }
                if (position == byteBuffer.position()) {
                    this.f1879p = 1;
                } else {
                    byteBuffer.limit(Math.min(position, byteBuffer.capacity()));
                    k(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(limit2);
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException();
                }
                AbstractC1506a.i(this.f1883t < this.f1882s.length);
                int limit4 = byteBuffer.limit();
                int position2 = byteBuffer.position() + 1;
                while (true) {
                    if (position2 >= byteBuffer.limit()) {
                        limit = byteBuffer.limit();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(position2) << 8) | (byteBuffer.get(position2 - 1) & ForkServer.ERROR)) > s5) {
                        int i11 = this.f1877n;
                        limit = (position2 / i11) * i11;
                        break;
                    }
                    position2 += 2;
                }
                int position3 = limit - byteBuffer.position();
                int i12 = this.f1883t;
                int i13 = this.f1884u;
                int i14 = i12 + i13;
                byte[] bArr = this.f1882s;
                if (i14 < bArr.length) {
                    i12 = bArr.length;
                } else {
                    i14 = i13 - (bArr.length - i12);
                }
                int i15 = i12 - i14;
                boolean z8 = limit < limit4;
                int min = Math.min(position3, i15);
                byteBuffer.limit(byteBuffer.position() + min);
                byteBuffer.get(this.f1882s, i14, min);
                int i16 = this.f1884u + min;
                this.f1884u = i16;
                AbstractC1506a.i(i16 <= this.f1882s.length);
                boolean z9 = z8 && position3 < i15;
                m(z9);
                if (z9) {
                    this.f1879p = 0;
                    this.f1881r = 0;
                }
                byteBuffer.limit(limit4);
            }
        }
    }

    @Override // w0.AbstractC1409h
    public final C1406e g(C1406e c1406e) {
        if (c1406e.f17240c == 2) {
            return c1406e.f17238a == -1 ? C1406e.f17237e : c1406e;
        }
        throw new C1407f(c1406e);
    }

    @Override // w0.AbstractC1409h
    public final void h() {
        if (isActive()) {
            int i9 = this.f17243b.f17239b * 2;
            this.f1877n = i9;
            int i10 = ((((int) ((this.l * r0.f17238a) / 1000000)) / 2) / i9) * i9 * 2;
            if (this.f1882s.length != i10) {
                this.f1882s = new byte[i10];
                this.f1885v = new byte[i10];
            }
        }
        this.f1879p = 0;
        this.f1880q = 0L;
        this.f1881r = 0;
        this.f1883t = 0;
        this.f1884u = 0;
    }

    @Override // w0.AbstractC1409h
    public final void i() {
        if (this.f1884u > 0) {
            m(true);
            this.f1881r = 0;
        }
    }

    @Override // w0.AbstractC1409h, w0.InterfaceC1408g
    public final boolean isActive() {
        return super.isActive() && this.f1878o;
    }

    @Override // w0.AbstractC1409h
    public final void j() {
        this.f1878o = false;
        byte[] bArr = AbstractC1527v.f17732b;
        this.f1882s = bArr;
        this.f1885v = bArr;
    }

    public final int l(int i9) {
        int length = ((((int) ((this.m * this.f17243b.f17238a) / 1000000)) - this.f1881r) * this.f1877n) - (this.f1882s.length / 2);
        AbstractC1506a.i(length >= 0);
        int min = (int) Math.min((i9 * this.f1874i) + 0.5f, length);
        int i10 = this.f1877n;
        return (min / i10) * i10;
    }

    public final void m(boolean z8) {
        int length;
        int l;
        int i9 = this.f1884u;
        byte[] bArr = this.f1882s;
        if (i9 == bArr.length || z8) {
            if (this.f1881r == 0) {
                if (z8) {
                    n(i9, 3);
                    length = i9;
                } else {
                    AbstractC1506a.i(i9 >= bArr.length / 2);
                    length = this.f1882s.length / 2;
                    n(length, 0);
                }
                l = length;
            } else if (z8) {
                int length2 = i9 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int l8 = l(length2) + (this.f1882s.length / 2);
                n(l8, 2);
                l = l8;
                length = length3;
            } else {
                length = i9 - (bArr.length / 2);
                l = l(length);
                n(l, 1);
            }
            AbstractC1506a.h("bytesConsumed is not aligned to frame size: %s" + length, length % this.f1877n == 0);
            AbstractC1506a.i(i9 >= l);
            this.f1884u -= length;
            int i10 = this.f1883t + length;
            this.f1883t = i10;
            this.f1883t = i10 % this.f1882s.length;
            this.f1881r = (l / this.f1877n) + this.f1881r;
            this.f1880q += (length - l) / r2;
        }
    }

    public final void n(int i9, int i10) {
        if (i9 == 0) {
            return;
        }
        AbstractC1506a.c(this.f1884u >= i9);
        if (i10 == 2) {
            int i11 = this.f1883t;
            int i12 = this.f1884u;
            int i13 = i11 + i12;
            byte[] bArr = this.f1882s;
            if (i13 <= bArr.length) {
                System.arraycopy(bArr, i13 - i9, this.f1885v, 0, i9);
            } else {
                int length = i12 - (bArr.length - i11);
                if (length >= i9) {
                    System.arraycopy(bArr, length - i9, this.f1885v, 0, i9);
                } else {
                    int i14 = i9 - length;
                    System.arraycopy(bArr, bArr.length - i14, this.f1885v, 0, i14);
                    System.arraycopy(this.f1882s, 0, this.f1885v, i14, length);
                }
            }
        } else {
            int i15 = this.f1883t;
            int i16 = i15 + i9;
            byte[] bArr2 = this.f1882s;
            if (i16 <= bArr2.length) {
                System.arraycopy(bArr2, i15, this.f1885v, 0, i9);
            } else {
                int length2 = bArr2.length - i15;
                System.arraycopy(bArr2, i15, this.f1885v, 0, length2);
                System.arraycopy(this.f1882s, 0, this.f1885v, length2, i9 - length2);
            }
        }
        AbstractC1506a.b("sizeToOutput is not aligned to frame size: " + i9, i9 % this.f1877n == 0);
        AbstractC1506a.i(this.f1883t < this.f1882s.length);
        byte[] bArr3 = this.f1885v;
        AbstractC1506a.b("byteOutput size is not aligned to frame size " + i9, i9 % this.f1877n == 0);
        if (i10 != 3) {
            for (int i17 = 0; i17 < i9; i17 += 2) {
                int i18 = i17 + 1;
                int i19 = (bArr3[i18] << 8) | (bArr3[i17] & ForkServer.ERROR);
                int i20 = this.f1876k;
                if (i10 == 0) {
                    i20 = ((((i17 * PipesIterator.DEFAULT_QUEUE_SIZE) / (i9 - 1)) * (i20 - 100)) / PipesIterator.DEFAULT_QUEUE_SIZE) + 100;
                } else if (i10 == 2) {
                    i20 += (((i17 * PipesIterator.DEFAULT_QUEUE_SIZE) * (100 - i20)) / (i9 - 1)) / PipesIterator.DEFAULT_QUEUE_SIZE;
                }
                int i21 = (i19 * i20) / 100;
                if (i21 >= 32767) {
                    bArr3[i17] = -1;
                    bArr3[i18] = Byte.MAX_VALUE;
                } else if (i21 <= -32768) {
                    bArr3[i17] = 0;
                    bArr3[i18] = Byte.MIN_VALUE;
                } else {
                    bArr3[i17] = (byte) (i21 & 255);
                    bArr3[i18] = (byte) (i21 >> 8);
                }
            }
        }
        k(i9).put(bArr3, 0, i9).flip();
    }
}
