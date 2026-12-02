package i2;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayDeque;
import java.util.Queue;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    private static final OutputStream f11994a = new i();

    public static InputStream a(InputStream inputStream, long j6) {
        return new j(inputStream, 1048577L);
    }

    public static byte[] b(InputStream inputStream) {
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int i6 = 8192;
        int i7 = 0;
        while (i7 < 2147483639) {
            int min = Math.min(i6, 2147483639 - i7);
            byte[] bArr = new byte[min];
            arrayDeque.add(bArr);
            int i8 = 0;
            while (i8 < min) {
                int read = inputStream.read(bArr, i8, min - i8);
                if (read == -1) {
                    return c(arrayDeque, i7);
                }
                i8 += read;
                i7 += read;
            }
            long j6 = i6;
            long j7 = j6 + j6;
            if (j7 > 2147483647L) {
                i6 = Integer.MAX_VALUE;
            } else if (j7 < -2147483648L) {
                i6 = Integer.MIN_VALUE;
            } else {
                i6 = (int) j7;
            }
        }
        if (inputStream.read() == -1) {
            return c(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    private static byte[] c(Queue queue, int i6) {
        byte[] bArr = new byte[i6];
        int i7 = i6;
        while (i7 > 0) {
            byte[] bArr2 = (byte[]) queue.remove();
            int min = Math.min(i7, bArr2.length);
            System.arraycopy(bArr2, 0, bArr, i6 - i7, min);
            i7 -= min;
        }
        return bArr;
    }
}
