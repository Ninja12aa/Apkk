package p174kotlin.reflect.jvm.internal.impl.protobuf;

import com.medallia.digital.mobilesdk.C2606t1;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: CodedOutputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f32452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32454c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OutputStream f32455d;

    /* JADX INFO: compiled from: CodedOutputStream.java */
    public static class a extends IOException {
        public a() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    private e(OutputStream outputStream, byte[] bArr) {
        this.f32455d = outputStream;
        this.f32452a = bArr;
        this.f32453b = bArr.length;
    }

    public static int a(int i10, int i11) {
        return c(i11) + h(i10);
    }

    public static int b(int i10, int i11) {
        return c(i11) + h(i10);
    }

    public static int c(int i10) {
        if (i10 >= 0) {
            return f(i10);
        }
        return 10;
    }

    public static int d(int i10, p pVar) {
        return e(pVar) + h(i10);
    }

    public static int e(p pVar) {
        int iD = pVar.d();
        return f(iD) + iD;
    }

    public static int f(int i10) {
        if ((i10 & (-128)) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int g(long j10) {
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (((-16384) & j10) == 0) {
            return 2;
        }
        if (((-2097152) & j10) == 0) {
            return 3;
        }
        if (((-268435456) & j10) == 0) {
            return 4;
        }
        if (((-34359738368L) & j10) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j10) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j10) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j10) == 0) {
            return 8;
        }
        return (j10 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int h(int i10) {
        return f(i10 << 3);
    }

    public static e j(OutputStream outputStream, int i10) {
        return new e(outputStream, new byte[i10]);
    }

    public final void i() throws IOException {
        if (this.f32455d != null) {
            k();
        }
    }

    public final void k() throws IOException {
        OutputStream outputStream = this.f32455d;
        if (outputStream == null) {
            throw new a();
        }
        outputStream.write(this.f32452a, 0, this.f32454c);
        this.f32454c = 0;
    }

    public final void l(int i10, int i11) {
        x(i10, 0);
        n(i11);
    }

    public final void m(int i10, int i11) {
        x(i10, 0);
        n(i11);
    }

    public final void n(int i10) {
        if (i10 >= 0) {
            v(i10);
        } else {
            w(i10);
        }
    }

    public final void o(int i10, p pVar) {
        x(i10, 2);
        p(pVar);
    }

    public final void p(p pVar) {
        v(pVar.d());
        pVar.h(this);
    }

    public final void q(int i10) throws IOException {
        byte b10 = (byte) i10;
        if (this.f32454c == this.f32453b) {
            k();
        }
        int i11 = this.f32454c;
        this.f32454c = i11 + 1;
        this.f32452a[i11] = b10;
    }

    public final void r(c cVar) {
        int size = cVar.size();
        int i10 = this.f32454c;
        int i11 = this.f32453b;
        int i12 = i11 - i10;
        byte[] bArr = this.f32452a;
        if (i12 >= size) {
            cVar.d(0, bArr, i10, size);
            this.f32454c += size;
            return;
        }
        cVar.d(0, bArr, i10, i12);
        int i13 = size - i12;
        this.f32454c = i11;
        k();
        if (i13 <= i11) {
            cVar.d(i12, bArr, 0, i13);
            this.f32454c = i13;
            return;
        }
        if (i12 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i12);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i13 < 0) {
            StringBuilder sb3 = new StringBuilder(23);
            sb3.append("Length < 0: ");
            sb3.append(i13);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        int i14 = i12 + i13;
        if (i14 <= cVar.size()) {
            if (i13 > 0) {
                cVar.x(this.f32455d, i12, i13);
            }
        } else {
            StringBuilder sb4 = new StringBuilder(39);
            sb4.append("Source end offset exceeded: ");
            sb4.append(i14);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
    }

    public final void s(byte[] bArr) throws IOException {
        int length = bArr.length;
        int i10 = this.f32454c;
        int i11 = this.f32453b;
        int i12 = i11 - i10;
        byte[] bArr2 = this.f32452a;
        if (i12 >= length) {
            System.arraycopy(bArr, 0, bArr2, i10, length);
            this.f32454c += length;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i10, i12);
        int i13 = length - i12;
        this.f32454c = i11;
        k();
        if (i13 > i11) {
            this.f32455d.write(bArr, i12, i13);
        } else {
            System.arraycopy(bArr, i12, bArr2, 0, i13);
            this.f32454c = i13;
        }
    }

    public final void t(int i10) {
        q(i10 & C2606t1.f25309c);
        q((i10 >> 8) & C2606t1.f25309c);
        q((i10 >> 16) & C2606t1.f25309c);
        q((i10 >> 24) & C2606t1.f25309c);
    }

    public final void u(long j10) {
        q(((int) j10) & C2606t1.f25309c);
        q(((int) (j10 >> 8)) & C2606t1.f25309c);
        q(((int) (j10 >> 16)) & C2606t1.f25309c);
        q(((int) (j10 >> 24)) & C2606t1.f25309c);
        q(((int) (j10 >> 32)) & C2606t1.f25309c);
        q(((int) (j10 >> 40)) & C2606t1.f25309c);
        q(((int) (j10 >> 48)) & C2606t1.f25309c);
        q(((int) (j10 >> 56)) & C2606t1.f25309c);
    }

    public final void v(int i10) {
        while ((i10 & (-128)) != 0) {
            q((i10 & 127) | 128);
            i10 >>>= 7;
        }
        q(i10);
    }

    public final void w(long j10) {
        while (((-128) & j10) != 0) {
            q((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        q((int) j10);
    }

    public final void x(int i10, int i11) {
        v((i10 << 3) | i11);
    }
}
