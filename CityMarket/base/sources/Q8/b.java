package Q8;

import S8.c;
import S8.e;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f6322a = {"SHA-256", "SHA-384", "SHA-512"};

    private b() {
    }

    public static String a(String str) {
        boolean z10;
        byte[] bytes;
        byte[] bArrDigest;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty("SHA-256")) {
            e.a("SHA", "content or algorithm is null.");
            return "";
        }
        String[] strArr = f6322a;
        int i10 = 0;
        while (true) {
            if (i10 >= 3) {
                z10 = false;
                break;
            }
            if (strArr[i10].equals("SHA-256")) {
                z10 = true;
                break;
            }
            i10++;
        }
        if (!z10) {
            e.a("SHA", "algorithm is not safe or legal");
            return "";
        }
        try {
            bytes = str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            bytes = new byte[0];
            e.a("SHA", "Error in generate SHA UnsupportedEncodingException");
        }
        if (bytes == null || TextUtils.isEmpty("SHA-256")) {
            e.a("SHA", "content or algorithm is null.");
            bArrDigest = new byte[0];
        } else {
            for (int i11 = 0; i11 < 3; i11++) {
                if (strArr[i11].equals("SHA-256")) {
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        messageDigest.update(bytes);
                        bArrDigest = messageDigest.digest();
                    } catch (NoSuchAlgorithmException unused2) {
                        e.a("SHA", "Error in generate SHA NoSuchAlgorithmException");
                        bArrDigest = new byte[0];
                    }
                }
            }
            e.a("SHA", "algorithm is not safe or legal");
            bArrDigest = new byte[0];
        }
        return c.a(bArrDigest);
    }
}
