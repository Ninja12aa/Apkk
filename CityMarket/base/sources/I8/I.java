package I8;

import android.util.Pair;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f2976a = Charset.forName("UTF-8");

    public static String a(String str, String str2) {
        Pair pair;
        if (str == null || str.length() < 32) {
            pair = new Pair(new byte[0], str);
        } else {
            String strSubstring = str.substring(0, 32);
            pair = new Pair(S8.c.b(strSubstring), str.substring(32));
        }
        return new String(P8.a.b(S8.c.b((String) pair.second), S8.c.b(str2), (byte[]) pair.first), f2976a);
    }

    public static String b(String str, byte[] bArr) {
        byte[] bArrDoFinal;
        if (bArr == null || bArr.length == 0 || str == null) {
            W.b("AesCipher", "cbc encrypt(byte) param is not right");
            return "";
        }
        byte[] bArrB = S8.c.b(str);
        if (bArrB.length < 16) {
            W.b("AesCipher", "key length is not right");
            return "";
        }
        byte[] bArrB2 = S8.b.b(12);
        if (bArr.length == 0) {
            S8.e.a("GCM", "encrypt 6 content length is 0");
            bArrDoFinal = new byte[0];
        } else if (bArrB.length < 16) {
            S8.e.a("GCM", "encrypt 6 key error: 6 key length less than 16 bytes.");
            bArrDoFinal = new byte[0];
        } else if (bArrB2.length < 12) {
            S8.e.a("GCM", "encrypt 6 iv error: 6 iv length less than 16 bytes.");
            bArrDoFinal = new byte[0];
        } else {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArrB, "AES");
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(1, secretKeySpec, new GCMParameterSpec(128, bArrB2));
                bArrDoFinal = cipher.doFinal(bArr);
            } catch (NullPointerException e10) {
                S8.e.a("GCM", "GCM encrypt data error" + e10.getMessage());
                bArrDoFinal = new byte[0];
            } catch (GeneralSecurityException e11) {
                S8.e.a("GCM", "GCM encrypt data error" + e11.getMessage());
                bArrDoFinal = new byte[0];
            }
        }
        byte[] bArr2 = new byte[bArrB2.length + bArrDoFinal.length];
        System.arraycopy(bArrB2, 0, bArr2, 0, bArrB2.length);
        System.arraycopy(bArrDoFinal, 0, bArr2, bArrB2.length, bArrDoFinal.length);
        return S8.c.a(bArr2);
    }
}
