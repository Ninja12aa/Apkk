package s5;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f11755a = new char[117];

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f11756b = new byte[126];

    static {
        int i5 = 0;
        for (int i6 = 0; i6 < 32; i6++) {
        }
        a('b', 8);
        a('t', 9);
        a('n', 10);
        a('f', 12);
        a('r', 13);
        a('/', 47);
        a('\"', 34);
        a('\\', 92);
        while (true) {
            byte[] bArr = f11756b;
            if (i5 >= 33) {
                bArr[9] = 3;
                bArr[10] = 3;
                bArr[13] = 3;
                bArr[32] = 3;
                bArr[44] = 4;
                bArr[58] = 5;
                bArr[123] = 6;
                bArr[125] = 7;
                bArr[91] = 8;
                bArr[93] = 9;
                bArr[34] = 1;
                bArr[92] = 2;
                return;
            }
            bArr[i5] = Byte.MAX_VALUE;
            i5++;
        }
    }

    public static void a(char c6, int i5) {
        if (c6 != 'u') {
            f11755a[c6] = (char) i5;
        }
    }
}
