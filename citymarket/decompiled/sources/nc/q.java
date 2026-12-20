package nc;

import com.medallia.digital.mobilesdk.j3;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Enumeration;

/* loaded from: classes3.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    private OutputStream f32017a;

    public q(OutputStream outputStream) {
        this.f32017a = outputStream;
    }

    public static q a(OutputStream outputStream) {
        return new q(outputStream);
    }

    public static q b(OutputStream outputStream, String str) {
        return str.equals("DER") ? new y0(outputStream) : str.equals("DL") ? new o1(outputStream) : new q(outputStream);
    }

    void c() {
    }

    y0 d() {
        return new y0(this.f32017a);
    }

    q e() {
        return new o1(this.f32017a);
    }

    final void f(int i10) {
        this.f32017a.write(i10);
    }

    final void g(byte[] bArr, int i10, int i11) {
        this.f32017a.write(bArr, i10, i11);
    }

    final void h(Enumeration enumeration) {
        while (enumeration.hasMoreElements()) {
            u(((d) enumeration.nextElement()).m(), true);
        }
    }

    final void i(d[] dVarArr) {
        for (d dVar : dVarArr) {
            u(dVar.m(), true);
        }
    }

    final void j(boolean z10, int i10, byte b10) {
        if (z10) {
            f(i10);
        }
        r(1);
        f(b10);
    }

    final void k(boolean z10, int i10, byte b10, byte[] bArr) {
        if (z10) {
            f(i10);
        }
        r(bArr.length + 1);
        f(b10);
        g(bArr, 0, bArr.length);
    }

    final void l(boolean z10, int i10, byte b10, byte[] bArr, int i11, int i12, byte b11) {
        if (z10) {
            f(i10);
        }
        r(i12 + 2);
        f(b10);
        g(bArr, i11, i12);
        f(b11);
    }

    final void m(boolean z10, int i10, int i11, byte[] bArr) {
        v(z10, i10, i11);
        r(bArr.length);
        g(bArr, 0, bArr.length);
    }

    final void n(boolean z10, int i10, byte[] bArr) {
        if (z10) {
            f(i10);
        }
        r(bArr.length);
        g(bArr, 0, bArr.length);
    }

    final void o(boolean z10, int i10, int i11, byte[] bArr) {
        v(z10, i10, i11);
        f(128);
        g(bArr, 0, bArr.length);
        f(0);
        f(0);
    }

    final void p(boolean z10, int i10, Enumeration enumeration) {
        if (z10) {
            f(i10);
        }
        f(128);
        h(enumeration);
        f(0);
        f(0);
    }

    final void q(boolean z10, int i10, d[] dVarArr) {
        if (z10) {
            f(i10);
        }
        f(128);
        i(dVarArr);
        f(0);
        f(0);
    }

    final void r(int i10) {
        if (i10 <= 127) {
            f((byte) i10);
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
        f((byte) (i12 | 128));
        for (int i13 = (i12 - 1) * 8; i13 >= 0; i13 -= 8) {
            f((byte) (i10 >> i13));
        }
    }

    public void s(d dVar) {
        if (dVar == null) {
            throw new IOException("null object detected");
        }
        u(dVar.m(), true);
        c();
    }

    public void t(s sVar) {
        if (sVar == null) {
            throw new IOException("null object detected");
        }
        u(sVar, true);
        c();
    }

    void u(s sVar, boolean z10) {
        sVar.v(this, z10);
    }

    final void v(boolean z10, int i10, int i11) {
        if (z10) {
            if (i11 < 31) {
                f(i10 | i11);
                return;
            }
            f(31 | i10);
            if (i11 < 128) {
                f(i11);
                return;
            }
            byte[] bArr = new byte[5];
            int i12 = 4;
            bArr[4] = (byte) (i11 & j3.f23712d);
            do {
                i11 >>= 7;
                i12--;
                bArr[i12] = (byte) ((i11 & j3.f23712d) | 128);
            } while (i11 > 127);
            g(bArr, i12, 5 - i12);
        }
    }
}
