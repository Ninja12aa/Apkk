package D5;

import Q4.i;
import Q4.l;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f1525c = {"*", "FCM", "GCM", StringUtils.EMPTY};

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f1526a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1527b;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0045, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c(i iVar) {
        iVar.b();
        this.f1526a = iVar.f5448a.getSharedPreferences("com.google.android.gms.appid", 0);
        iVar.b();
        l lVar = iVar.f5450c;
        String str = lVar.f5462e;
        if (str == null) {
            iVar.b();
            str = lVar.f5459b;
            if (str.startsWith("1:") || str.startsWith("2:")) {
                String[] split = str.split(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
                if (split.length == 4) {
                    str = split[1];
                }
                str = null;
            }
        }
        this.f1527b = str;
    }

    public final String a() {
        PublicKey publicKey;
        synchronized (this.f1526a) {
            String str = null;
            String string = this.f1526a.getString("|S||P|", null);
            if (string == null) {
                return null;
            }
            try {
                publicKey = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(string, 8)));
            } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e9) {
                Log.w("ContentValues", "Invalid key stored " + e9);
                publicKey = null;
            }
            if (publicKey == null) {
                return null;
            }
            try {
                byte[] digest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
                digest[0] = (byte) (((digest[0] & 15) + 112) & 255);
                str = Base64.encodeToString(digest, 0, 8, 11);
            } catch (NoSuchAlgorithmException unused) {
                Log.w("ContentValues", "Unexpected error, device missing required algorithms");
            }
            return str;
        }
    }
}
