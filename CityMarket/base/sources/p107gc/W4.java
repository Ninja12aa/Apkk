package p107gc;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public class W4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OutputStream f28076a;

    public class a extends W4 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f28077b;

        public a(W4 w10, OutputStream outputStream) {
            super(outputStream);
            this.f28077b = true;
        }

        @Override // p107gc.W4
        public final void b(int i10) throws IOException {
            if (this.f28077b) {
                this.f28077b = false;
            } else {
                super.b(i10);
            }
        }
    }

    public W4(OutputStream outputStream) {
        this.f28076a = outputStream;
    }

    public c5 a() {
        return new c5(this.f28076a);
    }

    public void b(int i10) throws IOException {
        this.f28076a.write(i10);
    }

    public final void c(int i10, int i11) throws IOException {
        if (i11 < 31) {
            b(i10 | i11);
            return;
        }
        b(i10 | 31);
        if (i11 < 128) {
            b(i11);
            return;
        }
        byte[] bArr = new byte[5];
        int i12 = 4;
        bArr[4] = (byte) (i11 & 127);
        do {
            i11 >>= 7;
            i12--;
            bArr[i12] = (byte) ((i11 & 127) | 128);
        } while (i11 > 127);
        this.f28076a.write(bArr, i12, 5 - i12);
    }

    public final void d(int i10, byte[] bArr) throws IOException {
        b(i10);
        g(bArr.length);
        this.f28076a.write(bArr);
    }

    public void e(InterfaceC2823u3 interfaceC2823u3) {
        if (interfaceC2823u3 == null) {
            throw new IOException("null object detected");
        }
        interfaceC2823u3.c().f(this);
    }

    public W4 f() {
        return new C2797q0(this.f28076a);
    }

    public final void g(int i10) throws IOException {
        if (i10 <= 127) {
            b((byte) i10);
            return;
        }
        int i11 = i10;
        int i12 = 1;
        while (true) {
            i11 >>>= 8;
            if (i11 == 0) {
                break;
            } else {
                i12++;
            }
        }
        b((byte) (i12 | 128));
        for (int i13 = (i12 - 1) * 8; i13 >= 0; i13 -= 8) {
            b((byte) (i10 >> i13));
        }
    }
}
