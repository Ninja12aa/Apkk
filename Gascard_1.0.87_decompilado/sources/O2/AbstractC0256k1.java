package O2;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.k1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0256k1 {
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
    
        if (r5 != (-1)) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        d(r11, r1, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        r12[r5] = (r12[r5] & r4) | (r7 & r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(Object obj, Object obj2, int i6, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int a6 = AbstractC0260k5.a(obj);
        int i7 = a6 & i6;
        int b6 = b(i7, obj3);
        if (b6 != 0) {
            int i8 = ~i6;
            int i9 = a6 & i8;
            int i10 = -1;
            while (true) {
                int i11 = b6 - 1;
                int i12 = iArr[i11];
                int i13 = i12 & i6;
                if ((i12 & i8) != i9 || !AbstractC0226h1.a(obj, objArr[i11]) || (objArr2 != null && !AbstractC0226h1.a(obj2, objArr2[i11]))) {
                    if (i13 == 0) {
                        break;
                    }
                    i10 = i11;
                    b6 = i13;
                }
            }
        }
        return -1;
    }

    public static int b(int i6, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i6] & 255;
        }
        if (obj instanceof short[]) {
            return (char) ((short[]) obj)[i6];
        }
        return ((int[]) obj)[i6];
    }

    public static Object c(int i6) {
        if (i6 >= 2 && i6 <= 1073741824 && Integer.highestOneBit(i6) == i6) {
            if (i6 <= 256) {
                return new byte[i6];
            }
            if (i6 <= 65536) {
                return new short[i6];
            }
            return new int[i6];
        }
        throw new IllegalArgumentException(AbstractC0025m0.i(i6, "must be power of 2 between 2^1 and 2^30: "));
    }

    public static void d(Object obj, int i6, int i7) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i6] = (byte) i7;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i6] = (short) i7;
        } else {
            ((int[]) obj)[i6] = i7;
        }
    }
}
