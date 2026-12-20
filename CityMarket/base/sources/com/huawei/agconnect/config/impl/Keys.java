package com.huawei.agconnect.config.impl;

import android.text.TextUtils;
import android.util.Log;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class Keys {
    public static SecretKeySpec a(AesParam aesParam) throws InvalidKeySpecException {
        int i10;
        if (aesParam != null) {
            String str = aesParam.f22481a;
            if (!TextUtils.isEmpty(str)) {
                String str2 = aesParam.f22482b;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = aesParam.f22483c;
                    if (!TextUtils.isEmpty(str3)) {
                        String str4 = aesParam.f22484d;
                        if (!TextUtils.isEmpty(str4) && str.length() == str2.length() && str2.length() == str3.length()) {
                            int length = str3.length();
                            int i11 = aesParam.f22487g;
                            if (length == i11 * 2 && (i10 = aesParam.f22486f) >= 0) {
                                String str5 = aesParam.f22485e;
                                if (!TextUtils.isEmpty(str5)) {
                                    Log.d("AGC_Keys", "build aes key, iterationCount:" + i10);
                                    byte[] bArrA = Hex.a(str);
                                    byte[] bArrA2 = Hex.a(str2);
                                    byte[] bArrA3 = Hex.a(str3);
                                    b(-4, bArrA);
                                    byte[] bArrD = d(bArrA, bArrA2);
                                    b(6, bArrD);
                                    SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance(str5).generateSecret(new PBEKeySpec(Hex.b(d(bArrD, bArrA3)).toCharArray(), Hex.a(str4), i10, i11 * 8));
                                    Log.d("AGC_Keys", "build aes key end");
                                    return new SecretKeySpec(secretKeyGenerateSecret.getEncoded(), "AES");
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new IllegalArgumentException("invalid data for generating the key.");
    }

    public static void b(int i10, byte[] bArr) {
        for (int i11 = 0; i11 < bArr.length; i11++) {
            if (i10 < 0) {
                bArr[i11] = (byte) (bArr[i11] << (-i10));
            } else {
                bArr[i11] = (byte) (bArr[i11] >> i10);
            }
        }
    }

    public static byte[] c(SecretKeySpec secretKeySpec, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (secretKeySpec == null) {
            throw new NullPointerException("key or cipherText must not be null.");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 1, 17);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(bArrCopyOfRange));
        return cipher.doFinal(bArr, bArrCopyOfRange.length + 1, (bArr.length - bArrCopyOfRange.length) - 1);
    }

    public static byte[] d(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            throw new IllegalArgumentException("left and right must be the same length.");
        }
        byte[] bArr3 = new byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr3[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
        return bArr3;
    }
}
