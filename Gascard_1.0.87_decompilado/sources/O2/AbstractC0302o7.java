package O2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.o7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0302o7 {
    public static byte[] a(byte[] bArr) {
        if (bArr.length == 16) {
            byte[] bArr2 = new byte[16];
            for (int i6 = 0; i6 < 16; i6++) {
                byte b6 = (byte) ((bArr[i6] << 1) & 254);
                bArr2[i6] = b6;
                if (i6 < 15) {
                    bArr2[i6] = (byte) (((byte) ((bArr[i6 + 1] >> 7) & 1)) | b6);
                }
            }
            bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & 135)) ^ bArr2[15]);
            return bArr2;
        }
        throw new IllegalArgumentException("value must be a block.");
    }
}
