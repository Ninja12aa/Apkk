package O2;

import U1.EnumC0611a;
import android.util.Base64;
import java.security.MessageDigest;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class H5 {
    public static final String a(String str, EnumC0611a enumC0611a) {
        G5.i.f("codeVerifier", str);
        G5.i.f("codeChallengeMethod", enumC0611a);
        if (b(str)) {
            if (enumC0611a == EnumC0611a.PLAIN) {
                return str;
            }
            try {
                byte[] bytes = str.getBytes(O5.a.f3302b);
                G5.i.e("this as java.lang.String).getBytes(charset)", bytes);
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                messageDigest.update(bytes, 0, bytes.length);
                String encodeToString = Base64.encodeToString(messageDigest.digest(), 11);
                G5.i.e("{\n      // try to genera… or Base64.NO_WRAP)\n    }", encodeToString);
                return encodeToString;
            } catch (Exception e5) {
                throw new RuntimeException(e5);
            }
        }
        throw new t1.n("Invalid Code Verifier.");
    }

    public static final boolean b(String str) {
        if (str != null && str.length() != 0 && str.length() >= 43 && str.length() <= 128) {
            Pattern compile = Pattern.compile("^[-._~A-Za-z0-9]+$");
            G5.i.e("compile(...)", compile);
            return compile.matcher(str).matches();
        }
        return false;
    }
}
