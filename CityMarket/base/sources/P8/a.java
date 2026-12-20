package P8;

import S8.b;
import S8.c;
import S8.e;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    private a() {
    }

    public static String a(String str, byte[] bArr) {
        String str2;
        String str3;
        if (TextUtils.isEmpty(str)) {
            e.a("CBC", "decrypt 2 content is null");
            return "";
        }
        if (bArr == null) {
            e.a("CBC", "decrypt 2 key is null");
            return "";
        }
        if (bArr.length < 16) {
            e.a("CBC", "decrypt 2 key error: 2 key length less than 16 bytes.");
            return "";
        }
        if (TextUtils.isEmpty(str)) {
            str2 = "";
        } else {
            try {
                str2 = str.substring(6, 12) + str.substring(16, 26) + str.substring(32, 48);
            } catch (Exception e10) {
                e.a("CBC", "getIv exception : " + e10.getMessage());
                str2 = "";
            }
        }
        if (TextUtils.isEmpty(str)) {
            str3 = "";
        } else {
            try {
                str3 = str.substring(0, 6) + str.substring(12, 16) + str.substring(26, 32) + str.substring(48);
            } catch (Exception e11) {
                e.a("CBC", "get encryptword exception : " + e11.getMessage());
                str3 = "";
            }
        }
        if (TextUtils.isEmpty(str2)) {
            e.a("CBC", "decrypt 2 iv is null");
            return "";
        }
        if (TextUtils.isEmpty(str3)) {
            e.a("CBC", "decrypt 2 encrypt content is null");
            return "";
        }
        byte[] bArrB = c.b(str2);
        if (TextUtils.isEmpty(str3)) {
            e.a("CBC", "decrypt 4 content is null");
            return "";
        }
        if (bArr.length < 16) {
            e.a("CBC", "decrypt 4 key error: 4 key length less than 16 bytes.");
            return "";
        }
        if (bArrB.length < 16) {
            e.a("CBC", "decrypt 4 iv error: 4 iv length less than 16 bytes.");
            return "";
        }
        try {
            return new String(b(c.b(str3), bArr, bArrB), "UTF-8");
        } catch (UnsupportedEncodingException e12) {
            e.a("CBC", " cbc decrypt data error" + e12.getMessage());
            return "";
        }
    }

    public static byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr.length == 0) {
            e.a("CBC", "decrypt 6 content length is 0");
            return new byte[0];
        }
        if (bArr2 == null) {
            e.a("CBC", "decrypt 6 key is null");
            return new byte[0];
        }
        if (bArr2.length < 16) {
            e.a("CBC", "decrypt 6 key error: 6 key length less than 16 bytes.");
            return new byte[0];
        }
        if (bArr3 == null) {
            e.a("CBC", "decrypt 6 iv is null");
            return new byte[0];
        }
        if (bArr3.length < 16) {
            e.a("CBC", "decrypt 6 iv error: 6 iv length less than 16 bytes.");
            return new byte[0];
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
            return cipher.doFinal(bArr);
        } catch (NullPointerException e10) {
            e.a("CBC", "NullPointerException: " + e10.getMessage());
            return new byte[0];
        } catch (InvalidAlgorithmParameterException e11) {
            e.a("CBC", "InvalidAlgorithmParameterException: " + e11.getMessage());
            return new byte[0];
        } catch (InvalidKeyException e12) {
            e.a("CBC", "InvalidKeyException: " + e12.getMessage());
            return new byte[0];
        } catch (NoSuchAlgorithmException e13) {
            e.a("CBC", "NoSuchAlgorithmException: " + e13.getMessage());
            return new byte[0];
        } catch (BadPaddingException e14) {
            e.a("CBC", "BadPaddingException: " + e14.getMessage());
            e.a("CBC", "key is not right");
            return new byte[0];
        } catch (IllegalBlockSizeException e15) {
            e.a("CBC", "IllegalBlockSizeException: " + e15.getMessage());
            return new byte[0];
        } catch (NoSuchPaddingException e16) {
            e.a("CBC", "NoSuchPaddingException: " + e16.getMessage());
            return new byte[0];
        }
    }

    public static String c(String str, byte[] bArr) {
        byte[] bArrD;
        if (TextUtils.isEmpty(str)) {
            e.a("CBC", "encrypt 2 content is null");
            return "";
        }
        if (bArr == null) {
            e.a("CBC", "encrypt 2 key is null");
            return "";
        }
        if (bArr.length < 16) {
            e.a("CBC", "encrypt 2 key error: 2 key length less than 16 bytes.");
            return "";
        }
        byte[] bArrB = b.b(16);
        if (TextUtils.isEmpty(str)) {
            e.a("CBC", "encrypt 5 content is null");
            bArrD = new byte[0];
        } else if (bArr.length < 16) {
            e.a("CBC", "encrypt 5 key error: 5 key length less than 16 bytes.");
            bArrD = new byte[0];
        } else if (bArrB.length < 16) {
            e.a("CBC", "encrypt 5 iv error: 5 iv length less than 16 bytes.");
            bArrD = new byte[0];
        } else {
            try {
                bArrD = d(str.getBytes("UTF-8"), bArr, bArrB);
            } catch (UnsupportedEncodingException e10) {
                e.a("CBC", " cbc encrypt data error" + e10.getMessage());
                bArrD = new byte[0];
            }
        }
        if (bArrD == null || bArrD.length == 0) {
            return "";
        }
        String strA = c.a(bArrB);
        String strA2 = c.a(bArrD);
        if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA2)) {
            return "";
        }
        try {
            return strA2.substring(0, 6) + strA.substring(0, 6) + strA2.substring(6, 10) + strA.substring(6, 16) + strA2.substring(10, 16) + strA.substring(16) + strA2.substring(16);
        } catch (Exception e11) {
            e.a("CBC", "mix exception: " + e11.getMessage());
            return "";
        }
    }

    public static byte[] d(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            e.a("CBC", "encrypt 6 content is null");
            return new byte[0];
        }
        if (bArr.length == 0) {
            e.a("CBC", "encrypt 6 content length is 0");
            return new byte[0];
        }
        if (bArr2 == null) {
            e.a("CBC", "encrypt 6 key is null");
            return new byte[0];
        }
        if (bArr2.length < 16) {
            e.a("CBC", "encrypt 6 key error: 6 key length less than 16 bytes.");
            return new byte[0];
        }
        if (bArr3.length < 16) {
            e.a("CBC", "encrypt 6 iv error: 6 iv length less than 16 bytes.");
            return new byte[0];
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArr3));
            return cipher.doFinal(bArr);
        } catch (NullPointerException e10) {
            e.a("CBC", "NullPointerException: " + e10.getMessage());
            return new byte[0];
        } catch (InvalidAlgorithmParameterException e11) {
            e.a("CBC", "InvalidAlgorithmParameterException: " + e11.getMessage());
            return new byte[0];
        } catch (InvalidKeyException e12) {
            e.a("CBC", "InvalidKeyException: " + e12.getMessage());
            return new byte[0];
        } catch (NoSuchAlgorithmException e13) {
            e.a("CBC", "NoSuchAlgorithmException: " + e13.getMessage());
            return new byte[0];
        } catch (BadPaddingException e14) {
            e.a("CBC", "BadPaddingException: " + e14.getMessage());
            return new byte[0];
        } catch (IllegalBlockSizeException e15) {
            e.a("CBC", "IllegalBlockSizeException: " + e15.getMessage());
            return new byte[0];
        } catch (NoSuchPaddingException e16) {
            e.a("CBC", "NoSuchPaddingException: " + e16.getMessage());
            return new byte[0];
        }
    }
}
