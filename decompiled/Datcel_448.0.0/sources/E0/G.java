package E0;

import java.nio.ByteBuffer;
import w0.AbstractC1409h;
import w0.C1406e;
import w0.C1407f;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class G extends AbstractC1409h {

    /* renamed from: i, reason: collision with root package name */
    public int f1887i;

    /* renamed from: j, reason: collision with root package name */
    public int f1888j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f1889k;
    public int l;
    public byte[] m;

    /* renamed from: n, reason: collision with root package name */
    public int f1890n;

    /* renamed from: o, reason: collision with root package name */
    public long f1891o;

    @Override // w0.AbstractC1409h, w0.InterfaceC1408g
    public final boolean b() {
        return super.b() && this.f1890n == 0;
    }

    @Override // w0.AbstractC1409h, w0.InterfaceC1408g
    public final ByteBuffer c() {
        int i9;
        if (super.b() && (i9 = this.f1890n) > 0) {
            k(i9).put(this.m, 0, this.f1890n).flip();
            this.f1890n = 0;
        }
        return super.c();
    }

    @Override // w0.InterfaceC1408g
    public final void f(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i9 = limit - position;
        if (i9 == 0) {
            return;
        }
        int min = Math.min(i9, this.l);
        this.f1891o += min / this.f17243b.f17241d;
        this.l -= min;
        byteBuffer.position(position + min);
        if (this.l > 0) {
            return;
        }
        int i10 = i9 - min;
        int length = (this.f1890n + i10) - this.m.length;
        ByteBuffer k2 = k(length);
        int i11 = AbstractC1527v.i(length, 0, this.f1890n);
        k2.put(this.m, 0, i11);
        int i12 = AbstractC1527v.i(length - i11, 0, i10);
        byteBuffer.limit(byteBuffer.position() + i12);
        k2.put(byteBuffer);
        byteBuffer.limit(limit);
        int i13 = i10 - i12;
        int i14 = this.f1890n - i11;
        this.f1890n = i14;
        byte[] bArr = this.m;
        System.arraycopy(bArr, i11, bArr, 0, i14);
        byteBuffer.get(this.m, this.f1890n, i13);
        this.f1890n += i13;
        k2.flip();
    }

    @Override // w0.AbstractC1409h
    public final C1406e g(C1406e c1406e) {
        if (!AbstractC1527v.G(c1406e.f17240c)) {
            throw new C1407f(c1406e);
        }
        this.f1889k = true;
        return (this.f1887i == 0 && this.f1888j == 0) ? C1406e.f17237e : c1406e;
    }

    @Override // w0.AbstractC1409h
    public final void h() {
        if (this.f1889k) {
            this.f1889k = false;
            int i9 = this.f1888j;
            int i10 = this.f17243b.f17241d;
            this.m = new byte[i9 * i10];
            this.l = this.f1887i * i10;
        }
        this.f1890n = 0;
    }

    @Override // w0.AbstractC1409h
    public final void i() {
        if (this.f1889k) {
            if (this.f1890n > 0) {
                this.f1891o += r0 / this.f17243b.f17241d;
            }
            this.f1890n = 0;
        }
    }

    @Override // w0.AbstractC1409h
    public final void j() {
        this.m = AbstractC1527v.f17732b;
    }
}
