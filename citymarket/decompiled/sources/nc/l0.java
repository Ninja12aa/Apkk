package nc;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
class l0 extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    private final x f32003a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f32004b = true;

    /* renamed from: c, reason: collision with root package name */
    private InputStream f32005c;

    l0(x xVar) {
        this.f32003a = xVar;
    }

    private p a() {
        d b10 = this.f32003a.b();
        if (b10 == null) {
            return null;
        }
        if (b10 instanceof p) {
            return (p) b10;
        }
        throw new IOException("unknown object encountered: " + b10.getClass());
    }

    @Override // java.io.InputStream
    public int read() {
        p a10;
        if (this.f32005c == null) {
            if (!this.f32004b || (a10 = a()) == null) {
                return -1;
            }
            this.f32004b = false;
            this.f32005c = a10.l();
        }
        while (true) {
            int read = this.f32005c.read();
            if (read >= 0) {
                return read;
            }
            p a11 = a();
            if (a11 == null) {
                this.f32005c = null;
                return -1;
            }
            this.f32005c = a11.l();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        p a10;
        int i12 = 0;
        if (this.f32005c == null) {
            if (!this.f32004b || (a10 = a()) == null) {
                return -1;
            }
            this.f32004b = false;
            this.f32005c = a10.l();
        }
        while (true) {
            int read = this.f32005c.read(bArr, i10 + i12, i11 - i12);
            if (read >= 0) {
                i12 += read;
                if (i12 == i11) {
                    return i12;
                }
            } else {
                p a11 = a();
                if (a11 == null) {
                    this.f32005c = null;
                    if (i12 < 1) {
                        return -1;
                    }
                    return i12;
                }
                this.f32005c = a11.l();
            }
        }
    }
}
