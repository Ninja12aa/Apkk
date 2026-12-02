package com.huawei.location.tiles.utils;

import com.google.common.base.Ascii;
import com.huawei.location.lite.common.log.LogLocation;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes5.dex */
public class LW {
    private static final char[] Vw = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final String yn = "LW";

    /* JADX WARN: Removed duplicated region for block: B:7:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String yn(String str, String str2) {
        String str3;
        String str4;
        BufferedInputStream bufferedInputStream;
        MessageDigest messageDigest;
        int i;
        byte[] digest;
        File file = new File(yn.yn(str));
        byte[] bytes = str2.getBytes(Charset.forName("UTF-8"));
        if (file.exists()) {
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    messageDigest = MessageDigest.getInstance("SHA-256");
                    byte[] bArr = new byte[8192];
                    i = 0;
                    for (int read = bufferedInputStream.read(bArr); read != -1; read = bufferedInputStream.read(bArr)) {
                        messageDigest.update(bArr, 0, read);
                        i += read;
                    }
                } finally {
                }
            } catch (FileNotFoundException unused) {
                str3 = yn;
                str4 = "FileNotFoundException.";
            } catch (IOException unused2) {
                str3 = yn;
                str4 = "IOException.";
            } catch (NoSuchAlgorithmException unused3) {
                str3 = yn;
                str4 = "NoSuchAlgorithmException.";
            }
            if (i <= 0) {
                bufferedInputStream.close();
                digest = null;
                if (digest != null) {
                }
                return null;
            }
            if (bytes != null && bytes.length > 0) {
                int i2 = 0;
                while (i2 < bytes.length) {
                    int i3 = i2 + 8192;
                    if (i3 <= bytes.length) {
                        messageDigest.update(bytes, i2, 8192);
                    } else {
                        messageDigest.update(bytes, i2, bytes.length - i2);
                    }
                    i2 = i3;
                }
            }
            digest = messageDigest.digest();
            bufferedInputStream.close();
            if (digest != null || digest.length <= 0) {
                return null;
            }
            char[] cArr = new char[digest.length << 1];
            int i4 = 0;
            for (byte b : digest) {
                int i5 = i4 + 1;
                char[] cArr2 = Vw;
                cArr[i4] = cArr2[(b & 240) >>> 4];
                i4 += 2;
                cArr[i5] = cArr2[b & Ascii.SI];
            }
            return new String(cArr);
        }
        str3 = yn;
        str4 = "file not exist";
        LogLocation.e(str3, str4);
        digest = null;
        if (digest != null) {
        }
        return null;
    }
}
