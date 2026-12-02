package a2;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
