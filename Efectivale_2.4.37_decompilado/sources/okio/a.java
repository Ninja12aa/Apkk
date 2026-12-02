package okio;

import java.util.Arrays;
import okio.f;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f14158a;

    /* renamed from: b, reason: collision with root package name */
    private static final byte[] f14159b;

    static {
        f.a aVar = f.f14177g;
        f14158a = aVar.d("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").f();
        f14159b = aVar.d("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").f();
    }

    public static final byte[] a(String str) {
        int i6;
        char charAt;
        s5.h.f(str, "<this>");
        int length = str.length();
        while (length > 0 && ((charAt = str.charAt(length - 1)) == '=' || charAt == '\n' || charAt == '\r' || charAt == ' ' || charAt == '\t')) {
            length--;
        }
        int i7 = (int) ((length * 6) / 8);
        byte[] bArr = new byte[i7];
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char charAt2 = str.charAt(i11);
            if ('A' <= charAt2 && charAt2 < '[') {
                i6 = charAt2 - 'A';
            } else if ('a' <= charAt2 && charAt2 < '{') {
                i6 = charAt2 - 'G';
            } else if ('0' <= charAt2 && charAt2 < ':') {
                i6 = charAt2 + 4;
            } else if (charAt2 != '+' && charAt2 != '-') {
                if (charAt2 != '/' && charAt2 != '_') {
                    if (charAt2 != '\n' && charAt2 != '\r' && charAt2 != ' ' && charAt2 != '\t') {
                        return null;
                    }
                } else {
                    i6 = 63;
                }
            } else {
                i6 = 62;
            }
            i9 = (i9 << 6) | i6;
            i8++;
            if (i8 % 4 == 0) {
                bArr[i10] = (byte) (i9 >> 16);
                int i12 = i10 + 2;
                bArr[i10 + 1] = (byte) (i9 >> 8);
                i10 += 3;
                bArr[i12] = (byte) i9;
            }
        }
        int i13 = i8 % 4;
        if (i13 == 1) {
            return null;
        }
        if (i13 != 2) {
            if (i13 == 3) {
                int i14 = i9 << 6;
                int i15 = i10 + 1;
                bArr[i10] = (byte) (i14 >> 16);
                i10 += 2;
                bArr[i15] = (byte) (i14 >> 8);
            }
        } else {
            bArr[i10] = (byte) ((i9 << 12) >> 16);
            i10++;
        }
        if (i10 == i7) {
            return bArr;
        }
        byte[] copyOf = Arrays.copyOf(bArr, i10);
        s5.h.e(copyOf, "copyOf(...)");
        return copyOf;
    }

    public static final String b(byte[] bArr, byte[] bArr2) {
        s5.h.f(bArr, "<this>");
        s5.h.f(bArr2, "map");
        byte[] bArr3 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            byte b7 = bArr[i6];
            int i8 = i6 + 2;
            byte b8 = bArr[i6 + 1];
            i6 += 3;
            byte b9 = bArr[i8];
            bArr3[i7] = bArr2[(b7 & 255) >> 2];
            bArr3[i7 + 1] = bArr2[((b7 & 3) << 4) | ((b8 & 255) >> 4)];
            int i9 = i7 + 3;
            bArr3[i7 + 2] = bArr2[((b8 & 15) << 2) | ((b9 & 255) >> 6)];
            i7 += 4;
            bArr3[i9] = bArr2[b9 & 63];
        }
        int length2 = bArr.length - length;
        if (length2 != 1) {
            if (length2 == 2) {
                int i10 = i6 + 1;
                byte b10 = bArr[i6];
                byte b11 = bArr[i10];
                bArr3[i7] = bArr2[(b10 & 255) >> 2];
                bArr3[i7 + 1] = bArr2[((b10 & 3) << 4) | ((b11 & 255) >> 4)];
                bArr3[i7 + 2] = bArr2[(b11 & 15) << 2];
                bArr3[i7 + 3] = 61;
            }
        } else {
            byte b12 = bArr[i6];
            bArr3[i7] = bArr2[(b12 & 255) >> 2];
            bArr3[i7 + 1] = bArr2[(b12 & 3) << 4];
            bArr3[i7 + 2] = 61;
            bArr3[i7 + 3] = 61;
        }
        return z0.c(bArr3);
    }

    public static /* synthetic */ String c(byte[] bArr, byte[] bArr2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            bArr2 = f14158a;
        }
        return b(bArr, bArr2);
    }
}
