package a2;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class a {
    public static byte[] a(Context context, String str) {
        MessageDigest b7;
        PackageInfo e6 = c2.c.a(context).e(str, 64);
        Signature[] signatureArr = e6.signatures;
        if (signatureArr != null && signatureArr.length == 1 && (b7 = b("SHA1")) != null) {
            return b7.digest(e6.signatures[0].toByteArray());
        }
        return null;
    }

    public static MessageDigest b(String str) {
        MessageDigest messageDigest;
        for (int i6 = 0; i6 < 2; i6++) {
            try {
                messageDigest = MessageDigest.getInstance(str);
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }
}
