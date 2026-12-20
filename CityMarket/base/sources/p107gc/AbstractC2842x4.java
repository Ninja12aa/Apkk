package p107gc;

/* JADX INFO: renamed from: gc.x4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2842x4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f28513a;

    static {
        int[] iArr = new int[256];
        for (int i10 = 0; i10 < 256; i10++) {
            int i11 = 0;
            for (int i12 = 7; i12 >= 0; i12--) {
                if (((1 << i12) & i10) != 0) {
                    i11 ^= (-520093696) >>> (7 - i12);
                }
            }
            iArr[i10] = i11;
        }
        f28513a = iArr;
    }

    public static void a(int[] iArr, int[] iArr2) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < 4; i18++) {
            int i19 = iArr2[i18];
            for (int i20 = 0; i20 < 32; i20++) {
                int i21 = i19 >> 31;
                i19 <<= 1;
                i14 ^= i10 & i21;
                i15 ^= i11 & i21;
                i16 ^= i12 & i21;
                i17 ^= i21 & i13;
                int i22 = (i13 << 31) >> 8;
                i13 = (i13 >>> 1) | (i12 << 31);
                i12 = (i12 >>> 1) | (i11 << 31);
                i11 = (i11 >>> 1) | (i10 << 31);
                i10 = (i10 >>> 1) ^ (i22 & (-520093696));
            }
        }
        iArr[0] = i14;
        iArr[1] = i15;
        iArr[2] = i16;
        iArr[3] = i17;
    }

    public static void b(byte[] bArr, byte[] bArr2) {
        int i10 = 0;
        do {
            bArr[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
            int i11 = i10 + 1;
            bArr[i11] = (byte) (bArr[i11] ^ bArr2[i11]);
            int i12 = i10 + 2;
            bArr[i12] = (byte) (bArr[i12] ^ bArr2[i12]);
            int i13 = i10 + 3;
            bArr[i13] = (byte) (bArr[i13] ^ bArr2[i13]);
            i10 += 4;
        } while (i10 < 16);
    }

    public static void c(int[] iArr, int[] iArr2) {
        int i10 = iArr[0];
        int i11 = i10 >>> 1;
        iArr2[0] = i11;
        int i12 = iArr[1];
        iArr2[1] = (i10 << 31) | (i12 >>> 1);
        int i13 = i12 << 31;
        int i14 = iArr[2];
        iArr2[2] = i13 | (i14 >>> 1);
        int i15 = iArr[3];
        iArr2[3] = (i14 << 31) | (i15 >>> 1);
        iArr2[0] = (((i15 << 31) >> 8) & (-520093696)) ^ i11;
    }
}
