package F;

import com.google.firebase.perf.util.Constants;
import io.flutter.embedding.android.KeyboardMap;
import java.io.DataOutputStream;
import java.io.FilterOutputStream;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public final class c extends FilterOutputStream {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1426S = 0;

    /* renamed from: T, reason: collision with root package name */
    public ByteOrder f1427T;

    /* renamed from: U, reason: collision with root package name */
    public final OutputStream f1428U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(OutputStream outputStream) {
        super(outputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        this.f1428U = outputStream;
        this.f1427T = byteOrder;
    }

    public void a(int i5) {
        ((DataOutputStream) this.f1428U).write(i5);
    }

    public final void c(int i5) {
        switch (this.f1426S) {
            case 0:
                ByteOrder byteOrder = this.f1427T;
                ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                OutputStream outputStream = this.f1428U;
                if (byteOrder != byteOrder2) {
                    if (byteOrder == ByteOrder.BIG_ENDIAN) {
                        outputStream.write((i5 >>> 24) & Constants.MAX_HOST_LENGTH);
                        outputStream.write((i5 >>> 16) & Constants.MAX_HOST_LENGTH);
                        outputStream.write((i5 >>> 8) & Constants.MAX_HOST_LENGTH);
                        outputStream.write(i5 & Constants.MAX_HOST_LENGTH);
                        break;
                    }
                } else {
                    outputStream.write(i5 & Constants.MAX_HOST_LENGTH);
                    outputStream.write((i5 >>> 8) & Constants.MAX_HOST_LENGTH);
                    outputStream.write((i5 >>> 16) & Constants.MAX_HOST_LENGTH);
                    outputStream.write((i5 >>> 24) & Constants.MAX_HOST_LENGTH);
                    break;
                }
                break;
            default:
                ByteOrder byteOrder3 = this.f1427T;
                ByteOrder byteOrder4 = ByteOrder.LITTLE_ENDIAN;
                DataOutputStream dataOutputStream = (DataOutputStream) this.f1428U;
                if (byteOrder3 != byteOrder4) {
                    if (byteOrder3 == ByteOrder.BIG_ENDIAN) {
                        dataOutputStream.write((i5 >>> 24) & Constants.MAX_HOST_LENGTH);
                        dataOutputStream.write((i5 >>> 16) & Constants.MAX_HOST_LENGTH);
                        dataOutputStream.write((i5 >>> 8) & Constants.MAX_HOST_LENGTH);
                        dataOutputStream.write(i5 & Constants.MAX_HOST_LENGTH);
                        break;
                    }
                } else {
                    dataOutputStream.write(i5 & Constants.MAX_HOST_LENGTH);
                    dataOutputStream.write((i5 >>> 8) & Constants.MAX_HOST_LENGTH);
                    dataOutputStream.write((i5 >>> 16) & Constants.MAX_HOST_LENGTH);
                    dataOutputStream.write((i5 >>> 24) & Constants.MAX_HOST_LENGTH);
                    break;
                }
                break;
        }
    }

    public final void d(short s6) {
        switch (this.f1426S) {
            case 0:
                ByteOrder byteOrder = this.f1427T;
                ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                OutputStream outputStream = this.f1428U;
                if (byteOrder != byteOrder2) {
                    if (byteOrder == ByteOrder.BIG_ENDIAN) {
                        outputStream.write((s6 >>> 8) & Constants.MAX_HOST_LENGTH);
                        outputStream.write(s6 & 255);
                        break;
                    }
                } else {
                    outputStream.write(s6 & 255);
                    outputStream.write((s6 >>> 8) & Constants.MAX_HOST_LENGTH);
                    break;
                }
                break;
            default:
                ByteOrder byteOrder3 = this.f1427T;
                ByteOrder byteOrder4 = ByteOrder.LITTLE_ENDIAN;
                DataOutputStream dataOutputStream = (DataOutputStream) this.f1428U;
                if (byteOrder3 != byteOrder4) {
                    if (byteOrder3 == ByteOrder.BIG_ENDIAN) {
                        dataOutputStream.write((s6 >>> 8) & Constants.MAX_HOST_LENGTH);
                        dataOutputStream.write(s6 & 255);
                        break;
                    }
                } else {
                    dataOutputStream.write(s6 & 255);
                    dataOutputStream.write((s6 >>> 8) & Constants.MAX_HOST_LENGTH);
                    break;
                }
                break;
        }
    }

    public void f(long j) {
        if (j > KeyboardMap.kValueMask) {
            throw new IllegalArgumentException("val is larger than the maximum value of a 32-bit unsigned integer");
        }
        c((int) j);
    }

    public void i(int i5) {
        if (i5 > 65535) {
            throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
        }
        d((short) i5);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) {
        switch (this.f1426S) {
            case 0:
                this.f1428U.write(bArr);
                break;
            default:
                ((DataOutputStream) this.f1428U).write(bArr);
                break;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i5, int i6) {
        switch (this.f1426S) {
            case 0:
                this.f1428U.write(bArr, i5, i6);
                break;
            default:
                ((DataOutputStream) this.f1428U).write(bArr, i5, i6);
                break;
        }
    }

    public c(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f1428U = new DataOutputStream(outputStream);
        this.f1427T = byteOrder;
    }
}
