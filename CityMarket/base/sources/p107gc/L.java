package p107gc;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes3.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f27828a = 0;

    public class a implements PrivilegedAction<String> {
        @Override // java.security.PrivilegedAction
        public final String run() {
            return System.getProperty("line.separator");
        }
    }

    static {
        try {
            try {
            } catch (Exception unused) {
                String.format("%n", new Object[0]);
            }
        } catch (Exception unused2) {
        }
    }

    public static void a(char[] cArr, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        while (i13 < cArr.length) {
            char c10 = cArr[i13];
            if (c10 >= 128) {
                if (c10 < 2048) {
                    i10 = c10;
                    i11 = (c10 >> 6) | 192;
                } else {
                    if (c10 < 55296 || c10 > 57343) {
                        i10 = c10;
                        i10 = c10;
                        byteArrayOutputStream.write((c10 >> '\f') | 224);
                        i11 = ((c10 >> 6) & 63) | 128;
                    } else {
                        i13++;
                        if (i13 >= cArr.length) {
                            i10 = c10;
                            throw new IllegalStateException("invalid UTF-16 codepoint");
                        }
                        char c11 = cArr[i13];
                        if (c10 > 56319) {
                            i10 = c10;
                            throw new IllegalStateException("invalid UTF-16 codepoint");
                        }
                        i10 = c10;
                        int i14 = (((c10 & 1023) << 10) | (c11 & 1023)) + 65536;
                        byteArrayOutputStream.write((i14 >> 18) | 240);
                        byteArrayOutputStream.write(((i14 >> 12) & 63) | 128);
                        byteArrayOutputStream.write(((i14 >> 6) & 63) | 128);
                        i12 = i14;
                    }
                    i10 = (i12 & 63) | 128;
                }
                byteArrayOutputStream.write(i11);
                i12 = c10;
                i10 = (i12 & 63) | 128;
            }
            i10 = c10;
            byteArrayOutputStream.write(i10);
            i13++;
        }
    }

    public static String b(String str) {
        char[] charArray = str.toCharArray();
        boolean z10 = false;
        for (int i10 = 0; i10 != charArray.length; i10++) {
            char c10 = charArray[i10];
            if ('A' <= c10 && 'Z' >= c10) {
                charArray[i10] = (char) (c10 + ' ');
                z10 = true;
            }
        }
        return z10 ? new String(charArray) : str;
    }

    public static String c(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i10 = 0; i10 != length; i10++) {
            cArr[i10] = (char) (bArr[i10] & 255);
        }
        return new String(cArr);
    }

    public static String d(String str) {
        char[] charArray = str.toCharArray();
        boolean z10 = false;
        for (int i10 = 0; i10 != charArray.length; i10++) {
            char c10 = charArray[i10];
            if ('a' <= c10 && 'z' >= c10) {
                charArray[i10] = (char) (c10 - ' ');
                z10 = true;
            }
        }
        return z10 ? new String(charArray) : str;
    }
}
