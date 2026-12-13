package A4;

import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f117a;

    static {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i9 = 0; i9 < 10; i9++) {
            bArr[i9 + 48] = (byte) i9;
        }
        for (int i10 = 0; i10 < 26; i10++) {
            byte b9 = (byte) (i10 + 10);
            bArr[i10 + 65] = b9;
            bArr[i10 + 97] = b9;
        }
        f117a = bArr;
    }
}
