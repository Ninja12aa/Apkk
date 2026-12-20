package h2;

import com.google.common.primitives.UnsignedBytes;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.zip.GZIPInputStream;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    private int f28587a;

    /* renamed from: b, reason: collision with root package name */
    private byte[] f28588b;

    /* renamed from: c, reason: collision with root package name */
    private int f28589c;

    public w() {
        this.f28587a = 0;
        this.f28588b = null;
    }

    public final byte a() {
        byte[] bArr = this.f28588b;
        int i10 = this.f28587a;
        this.f28587a = i10 + 1;
        return bArr[i10];
    }

    public final byte[] b() {
        int c10 = c();
        byte[] bArr = new byte[c10];
        for (int i10 = c10 - 1; i10 >= 0; i10--) {
            bArr[i10] = a();
        }
        return bArr;
    }

    public final int c() {
        byte[] bArr = this.f28588b;
        int i10 = this.f28587a;
        int i11 = i10 + 3;
        int i12 = ((bArr[i10] & UnsignedBytes.MAX_VALUE) << 24) + ((bArr[i10 + 1] & UnsignedBytes.MAX_VALUE) << 16) + ((bArr[i10 + 2] & UnsignedBytes.MAX_VALUE) << 8);
        this.f28587a = i10 + 4;
        return i12 + (bArr[i11] & UnsignedBytes.MAX_VALUE);
    }

    public final Object d() {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(b());
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            Object readObject = objectInputStream.readObject();
            objectInputStream.close();
            byteArrayInputStream.close();
            return readObject;
        } catch (IOException e10) {
            throw new RuntimeException("Error reading object --> " + e10.getMessage());
        } catch (ClassNotFoundException e11) {
            throw new RuntimeException("Error reading object --> " + e11.getMessage());
        }
    }

    public void e(byte[] bArr) {
        this.f28587a = 0;
        if (!v.f28584c) {
            this.f28588b = bArr;
            return;
        }
        if (bArr.length == 0) {
            this.f28588b = new byte[0];
            return;
        }
        if (bArr[0] == 0) {
            byte[] bArr2 = new byte[bArr.length - 1];
            this.f28588b = bArr2;
            System.arraycopy(bArr, 1, bArr2, 0, bArr.length - 1);
        } else {
            try {
                this.f28588b = g.M1(new GZIPInputStream(new ByteArrayInputStream(bArr, 1, bArr.length - 1)));
            } catch (IOException unused) {
                System.err.println("Error decompressing parameters");
                throw new InternalError("Error decompressing parameters");
            }
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f28588b;
            if (i10 >= bArr.length) {
                stringBuffer.append("count: ");
                stringBuffer.append(this.f28587a);
                stringBuffer.append("length: ");
                stringBuffer.append(this.f28588b.length);
                return stringBuffer.toString();
            }
            stringBuffer.append((int) bArr[i10]);
            stringBuffer.append(',');
            i10++;
        }
    }

    public w(byte[] bArr) {
        this.f28587a = 0;
        this.f28589c = bArr.length;
        e(bArr);
    }
}
