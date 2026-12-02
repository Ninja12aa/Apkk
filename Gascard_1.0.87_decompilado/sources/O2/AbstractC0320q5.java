package O2;

import O3.C0416d;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.ArrayDeque;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.q5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0320q5 {
    public static byte[] a(ArrayDeque arrayDeque, int i6) {
        if (arrayDeque.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) arrayDeque.remove();
        if (bArr.length == i6) {
            return bArr;
        }
        int length = i6 - bArr.length;
        byte[] copyOf = Arrays.copyOf(bArr, i6);
        while (length > 0) {
            byte[] bArr2 = (byte[]) arrayDeque.remove();
            int min = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, copyOf, i6 - length, min);
            length -= min;
        }
        return copyOf;
    }

    public static byte[] b(C0416d c0416d) {
        int i6;
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int min = Math.min(8192, Math.max(RecognitionOptions.ITF, Integer.highestOneBit(0) * 2));
        int i7 = 0;
        while (i7 < 2147483639) {
            int min2 = Math.min(min, 2147483639 - i7);
            byte[] bArr = new byte[min2];
            arrayDeque.add(bArr);
            int i8 = 0;
            while (i8 < min2) {
                int read = c0416d.read(bArr, i8, min2 - i8);
                if (read == -1) {
                    return a(arrayDeque, i7);
                }
                i8 += read;
                i7 += read;
            }
            long j = min;
            if (min < 4096) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            long j6 = j * i6;
            if (j6 > 2147483647L) {
                min = Integer.MAX_VALUE;
            } else if (j6 < -2147483648L) {
                min = Integer.MIN_VALUE;
            } else {
                min = (int) j6;
            }
        }
        if (c0416d.read() == -1) {
            return a(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }
}
