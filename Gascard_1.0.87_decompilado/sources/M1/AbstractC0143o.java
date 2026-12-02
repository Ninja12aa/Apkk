package M1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import t5.AbstractC1729h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: M1.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0143o {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f2088a = t5.v.a("8a3c4b262d721acd49a4bf97d5213199c86fa2b9", "cc2751449a350f668590264ed76692694a80308a", "a4b7452e2ed8f5f191058ca7bbfd26b0d3214bfc", "df6b721c8b4d3b6eb44c861d4415007e5a35fc95", "9b8f518b086098de3d77736f9458a3d2f6f95a37", "2438bce1ddb7bd026d5ff89f598b3b5e5bb824b3", "c56fb7d591ba6704df047fd98f535372fea00211");

    public static final boolean a(Context context, String str) {
        String str2;
        G5.i.f("context", context);
        String str3 = Build.BRAND;
        int i6 = context.getApplicationInfo().flags;
        G5.i.e("brand", str3);
        if (!O5.p.g(str3, "generic") || (i6 & 2) == 0) {
            try {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo(str, 64).signatures;
                if (signatureArr != null && signatureArr.length != 0) {
                    G5.i.e("packageInfo.signatures", signatureArr);
                    for (Signature signature : signatureArr) {
                        HashSet hashSet = f2088a;
                        byte[] byteArray = signature.toByteArray();
                        G5.i.e("it.toByteArray()", byteArray);
                        try {
                            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                            G5.i.e("hash", messageDigest);
                            messageDigest.update(byteArray);
                            byte[] digest = messageDigest.digest();
                            StringBuilder sb = new StringBuilder();
                            G5.i.e("digest", digest);
                            for (byte b6 : digest) {
                                sb.append(Integer.toHexString((b6 >> 4) & 15));
                                sb.append(Integer.toHexString(b6 & 15));
                            }
                            str2 = sb.toString();
                            G5.i.e("builder.toString()", str2);
                        } catch (NoSuchAlgorithmException unused) {
                            str2 = null;
                        }
                        if (AbstractC1729h.l(hashSet, str2)) {
                        }
                    }
                    return true;
                }
            } catch (PackageManager.NameNotFoundException unused2) {
            }
            return false;
        }
        return true;
    }
}
