package w0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import y0.AbstractC1506a;

/* renamed from: w0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1411j implements InterfaceC1408g {

    /* renamed from: b, reason: collision with root package name */
    public int f17271b;

    /* renamed from: c, reason: collision with root package name */
    public float f17272c;

    /* renamed from: d, reason: collision with root package name */
    public float f17273d;

    /* renamed from: e, reason: collision with root package name */
    public C1406e f17274e;

    /* renamed from: f, reason: collision with root package name */
    public C1406e f17275f;

    /* renamed from: g, reason: collision with root package name */
    public C1406e f17276g;

    /* renamed from: h, reason: collision with root package name */
    public C1406e f17277h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f17278i;

    /* renamed from: j, reason: collision with root package name */
    public C1410i f17279j;

    /* renamed from: k, reason: collision with root package name */
    public ByteBuffer f17280k;
    public ShortBuffer l;
    public ByteBuffer m;

    /* renamed from: n, reason: collision with root package name */
    public long f17281n;

    /* renamed from: o, reason: collision with root package name */
    public long f17282o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f17283p;

    @Override // w0.InterfaceC1408g
    public final void a() {
        this.f17272c = 1.0f;
        this.f17273d = 1.0f;
        C1406e c1406e = C1406e.f17237e;
        this.f17274e = c1406e;
        this.f17275f = c1406e;
        this.f17276g = c1406e;
        this.f17277h = c1406e;
        ByteBuffer byteBuffer = InterfaceC1408g.f17242a;
        this.f17280k = byteBuffer;
        this.l = byteBuffer.asShortBuffer();
        this.m = byteBuffer;
        this.f17271b = -1;
        this.f17278i = false;
        this.f17279j = null;
        this.f17281n = 0L;
        this.f17282o = 0L;
        this.f17283p = false;
    }

    @Override // w0.InterfaceC1408g
    public final boolean b() {
        if (this.f17283p) {
            C1410i c1410i = this.f17279j;
            if (c1410i != null) {
                AbstractC1506a.i(c1410i.m >= 0);
                if (c1410i.m * c1410i.f17251b * 2 == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // w0.InterfaceC1408g
    public final ByteBuffer c() {
        C1410i c1410i = this.f17279j;
        if (c1410i != null) {
            AbstractC1506a.i(c1410i.m >= 0);
            int i9 = c1410i.m;
            int i10 = c1410i.f17251b;
            int i11 = i9 * i10 * 2;
            if (i11 > 0) {
                if (this.f17280k.capacity() < i11) {
                    ByteBuffer order = ByteBuffer.allocateDirect(i11).order(ByteOrder.nativeOrder());
                    this.f17280k = order;
                    this.l = order.asShortBuffer();
                } else {
                    this.f17280k.clear();
                    this.l.clear();
                }
                ShortBuffer shortBuffer = this.l;
                AbstractC1506a.i(c1410i.m >= 0);
                int min = Math.min(shortBuffer.remaining() / i10, c1410i.m);
                int i12 = min * i10;
                shortBuffer.put(c1410i.l, 0, i12);
                int i13 = c1410i.m - min;
                c1410i.m = i13;
                short[] sArr = c1410i.l;
                System.arraycopy(sArr, i12, sArr, 0, i13 * i10);
                this.f17282o += i11;
                this.f17280k.limit(i11);
                this.m = this.f17280k;
            }
        }
        ByteBuffer byteBuffer = this.m;
        this.m = InterfaceC1408g.f17242a;
        return byteBuffer;
    }

    @Override // w0.InterfaceC1408g
    public final C1406e d(C1406e c1406e) {
        if (c1406e.f17240c != 2) {
            throw new C1407f(c1406e);
        }
        int i9 = this.f17271b;
        if (i9 == -1) {
            i9 = c1406e.f17238a;
        }
        this.f17274e = c1406e;
        C1406e c1406e2 = new C1406e(i9, c1406e.f17239b, 2);
        this.f17275f = c1406e2;
        this.f17278i = true;
        return c1406e2;
    }

    @Override // w0.InterfaceC1408g
    public final void e() {
        C1410i c1410i = this.f17279j;
        if (c1410i != null) {
            int i9 = c1410i.f17260k;
            float f9 = c1410i.f17252c;
            float f10 = c1410i.f17253d;
            double d4 = f9 / f10;
            int i10 = c1410i.m + ((int) (((((((i9 - r6) / d4) + c1410i.f17265r) + c1410i.f17270w) + c1410i.f17262o) / (c1410i.f17254e * f10)) + 0.5d));
            c1410i.f17270w = 0.0d;
            short[] sArr = c1410i.f17259j;
            int i11 = c1410i.f17257h * 2;
            c1410i.f17259j = c1410i.c(sArr, i9, i11 + i9);
            int i12 = 0;
            while (true) {
                int i13 = c1410i.f17251b;
                if (i12 >= i11 * i13) {
                    break;
                }
                c1410i.f17259j[(i13 * i9) + i12] = 0;
                i12++;
            }
            c1410i.f17260k = i11 + c1410i.f17260k;
            c1410i.f();
            if (c1410i.m > i10) {
                c1410i.m = Math.max(i10, 0);
            }
            c1410i.f17260k = 0;
            c1410i.f17265r = 0;
            c1410i.f17262o = 0;
        }
        this.f17283p = true;
    }

    @Override // w0.InterfaceC1408g
    public final void f(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            C1410i c1410i = this.f17279j;
            c1410i.getClass();
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.f17281n += remaining;
            int remaining2 = asShortBuffer.remaining();
            int i9 = c1410i.f17251b;
            int i10 = remaining2 / i9;
            short[] c3 = c1410i.c(c1410i.f17259j, c1410i.f17260k, i10);
            c1410i.f17259j = c3;
            asShortBuffer.get(c3, c1410i.f17260k * i9, ((i10 * i9) * 2) / 2);
            c1410i.f17260k += i10;
            c1410i.f();
            byteBuffer.position(byteBuffer.position() + remaining);
        }
    }

    @Override // w0.InterfaceC1408g
    public final void flush() {
        if (isActive()) {
            C1406e c1406e = this.f17274e;
            this.f17276g = c1406e;
            C1406e c1406e2 = this.f17275f;
            this.f17277h = c1406e2;
            if (this.f17278i) {
                this.f17279j = new C1410i(c1406e.f17238a, c1406e.f17239b, this.f17272c, this.f17273d, c1406e2.f17238a);
            } else {
                C1410i c1410i = this.f17279j;
                if (c1410i != null) {
                    c1410i.f17260k = 0;
                    c1410i.m = 0;
                    c1410i.f17262o = 0;
                    c1410i.f17263p = 0;
                    c1410i.f17264q = 0;
                    c1410i.f17265r = 0;
                    c1410i.f17266s = 0;
                    c1410i.f17267t = 0;
                    c1410i.f17268u = 0;
                    c1410i.f17269v = 0;
                    c1410i.f17270w = 0.0d;
                }
            }
        }
        this.m = InterfaceC1408g.f17242a;
        this.f17281n = 0L;
        this.f17282o = 0L;
        this.f17283p = false;
    }

    @Override // w0.InterfaceC1408g
    public final boolean isActive() {
        if (this.f17275f.f17238a != -1) {
            return Math.abs(this.f17272c - 1.0f) >= 1.0E-4f || Math.abs(this.f17273d - 1.0f) >= 1.0E-4f || this.f17275f.f17238a != this.f17274e.f17238a;
        }
        return false;
    }
}
