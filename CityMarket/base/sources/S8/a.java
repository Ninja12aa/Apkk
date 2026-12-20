package S8;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    @SuppressLint({"NewApi"})
    public static byte[] a(String str, String str2, String str3, byte[] bArr, int i10, boolean z10) {
        if (i10 < 16) {
            e.a("BaseKeyUtil", "exportLen length must be more than 128bit.");
            return new byte[0];
        }
        if (str == null || str.length() < i10) {
            e.a("BaseKeyUtil", "material(first) length must be Greater than or equal to export length.");
            return new byte[0];
        }
        if (str2 == null || str2.length() < i10) {
            e.a("BaseKeyUtil", "material(second) length must be Greater than or equal to export length.");
            return new byte[0];
        }
        if (str3 == null || str3.length() < i10) {
            e.a("BaseKeyUtil", "material(third) length must be Greater than or equal to export length.");
            return new byte[0];
        }
        byte[] bArrB = c.b(str);
        byte[] bArrB2 = c.b(str2);
        byte[] bArrB3 = c.b(str3);
        int length = bArrB.length;
        int length2 = bArrB2.length;
        int length3 = bArrB3.length;
        if (length2 < length) {
            length = length2;
        }
        if (length3 >= length) {
            length3 = length;
        }
        if (!(bArr.length >= 16) || !(length3 >= 16)) {
            throw new IllegalArgumentException("key length must be more than 128bit.");
        }
        char[] cArr = new char[length3];
        for (int i11 = 0; i11 < length3; i11++) {
            cArr[i11] = (char) ((bArrB[i11] ^ bArrB2[i11]) ^ bArrB3[i11]);
        }
        if (z10) {
            e.b("BaseKeyUtil", "exportRootKey: sha256");
            return Q8.a.a(cArr, bArr, i10 * 8, true);
        }
        e.b("BaseKeyUtil", "exportRootKey: sha1");
        return Q8.a.a(cArr, bArr, i10 * 8, false);
    }
}
