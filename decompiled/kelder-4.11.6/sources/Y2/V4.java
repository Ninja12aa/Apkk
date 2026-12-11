package Y2;

/* loaded from: classes.dex */
public abstract class V4 {
    public static x5.b a(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = i5 * 2;
            bArr[i5] = (byte) (y5.b.a(str.charAt(i6 + 1)) + (y5.b.a(str.charAt(i6)) << 4));
        }
        return new x5.b(bArr);
    }
}
