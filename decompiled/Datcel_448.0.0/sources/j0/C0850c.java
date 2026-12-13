package j0;

import java.io.DataOutputStream;
import java.io.FilterOutputStream;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* renamed from: j0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0850c extends FilterOutputStream {

    /* renamed from: a, reason: collision with root package name */
    public final DataOutputStream f13307a;

    /* renamed from: b, reason: collision with root package name */
    public ByteOrder f13308b;

    public C0850c(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f13307a = new DataOutputStream(outputStream);
        this.f13308b = byteOrder;
    }

    public final void a(int i9) {
        this.f13307a.write(i9);
    }

    public final void b(int i9) {
        ByteOrder byteOrder = this.f13308b;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        DataOutputStream dataOutputStream = this.f13307a;
        if (byteOrder == byteOrder2) {
            dataOutputStream.write(i9 & 255);
            dataOutputStream.write((i9 >>> 8) & 255);
            dataOutputStream.write((i9 >>> 16) & 255);
            dataOutputStream.write((i9 >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            dataOutputStream.write((i9 >>> 24) & 255);
            dataOutputStream.write((i9 >>> 16) & 255);
            dataOutputStream.write((i9 >>> 8) & 255);
            dataOutputStream.write(i9 & 255);
        }
    }

    public final void c(short s5) {
        ByteOrder byteOrder = this.f13308b;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        DataOutputStream dataOutputStream = this.f13307a;
        if (byteOrder == byteOrder2) {
            dataOutputStream.write(s5 & 255);
            dataOutputStream.write((s5 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            dataOutputStream.write((s5 >>> 8) & 255);
            dataOutputStream.write(s5 & 255);
        }
    }

    public final void d(long j9) {
        if (j9 > 4294967295L) {
            throw new IllegalArgumentException("val is larger than the maximum value of a 32-bit unsigned integer");
        }
        b((int) j9);
    }

    public final void e(int i9) {
        if (i9 > 65535) {
            throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
        }
        c((short) i9);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f13307a.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i9, int i10) {
        this.f13307a.write(bArr, i9, i10);
    }
}
