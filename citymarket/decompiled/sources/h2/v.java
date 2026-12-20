package h2;

import com.medallia.digital.mobilesdk.j3;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: c, reason: collision with root package name */
    static boolean f28584c = true;

    /* renamed from: a, reason: collision with root package name */
    private int f28585a;

    /* renamed from: b, reason: collision with root package name */
    private byte[] f28586b;

    public v() {
        this(512);
    }

    private final void a() {
        b(512);
    }

    private final void b(int i10) {
        if (i10 <= 512) {
            i10 = 512;
        }
        byte[] bArr = this.f28586b;
        byte[] bArr2 = new byte[bArr.length + i10];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        this.f28586b = bArr2;
    }

    private static boolean c(int i10) {
        return i10 > 512;
    }

    public final void d() {
        this.f28586b = new byte[512];
        this.f28585a = 0;
    }

    public final void e(int i10) {
        this.f28586b = new byte[i10];
        this.f28585a = 0;
    }

    public final byte[] f() {
        if (!f28584c) {
            int i10 = this.f28585a;
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f28586b, 0, bArr, 0, i10);
            return bArr;
        }
        if (!c(this.f28585a)) {
            int i11 = this.f28585a;
            if (i11 == 0) {
                return new byte[0];
            }
            byte[] bArr2 = new byte[i11 + 1];
            System.arraycopy(this.f28586b, 0, bArr2, 1, i11);
            return bArr2;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(this.f28585a);
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(this.f28586b, 0, this.f28585a);
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byte[] bArr3 = new byte[byteArray.length + 1];
            bArr3[0] = 1;
            System.arraycopy(byteArray, 0, bArr3, 1, byteArray.length);
            return bArr3;
        } catch (IOException unused) {
            System.err.println("Exception compressing output - sending uncompressed");
            int i12 = this.f28585a;
            byte[] bArr4 = new byte[i12 + 1];
            System.arraycopy(this.f28586b, 0, bArr4, 1, i12);
            return bArr4;
        }
    }

    public final void g(int i10) {
        if (this.f28585a >= this.f28586b.length) {
            a();
        }
        byte[] bArr = this.f28586b;
        int i11 = this.f28585a;
        this.f28585a = i11 + 1;
        bArr[i11] = (byte) i10;
    }

    public final void h(byte[] bArr) {
        i(bArr.length);
        for (int length = bArr.length - 1; length >= 0; length--) {
            g(bArr[length]);
        }
    }

    public final void i(int i10) {
        if (this.f28585a + 4 > this.f28586b.length) {
            a();
        }
        byte[] bArr = this.f28586b;
        int i11 = this.f28585a;
        bArr[i11] = (byte) ((i10 >> 24) & j3.f23711c);
        bArr[i11 + 1] = (byte) ((i10 >> 16) & j3.f23711c);
        bArr[i11 + 2] = (byte) ((i10 >> 8) & j3.f23711c);
        this.f28585a = i11 + 4;
        bArr[i11 + 3] = (byte) i10;
    }

    public void j(Object obj) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(obj);
            objectOutputStream.close();
            byteArrayOutputStream.close();
            h(byteArrayOutputStream.toByteArray());
        } catch (IOException e10) {
            throw new RuntimeException("Error writing object " + obj.toString() + " --> " + e10.toString());
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < this.f28585a; i10++) {
            stringBuffer.append((int) this.f28586b[i10]);
            stringBuffer.append(',');
        }
        return stringBuffer.toString();
    }

    public v(int i10) {
        e(i10);
    }
}
