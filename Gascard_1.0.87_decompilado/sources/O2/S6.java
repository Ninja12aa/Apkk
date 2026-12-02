package O2;

import java.util.UUID;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class S6 {
    public static String a() {
        byte[] bArr = new byte[16];
        io.sentry.util.n.a().b(bArr);
        byte b6 = (byte) (bArr[6] & 15);
        bArr[6] = b6;
        bArr[6] = (byte) (b6 | 64);
        byte b7 = (byte) (bArr[8] & 63);
        bArr[8] = b7;
        bArr[8] = (byte) (b7 | 128);
        long j = 0;
        long j6 = 0;
        for (int i6 = 0; i6 < 8; i6++) {
            j6 = (j6 << 8) | (bArr[i6] & 255);
        }
        for (int i7 = 8; i7 < 16; i7++) {
            j = (j << 8) | (bArr[i7] & 255);
        }
        return io.sentry.util.s.b(new UUID(j6, j));
    }
}
