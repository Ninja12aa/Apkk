package j5;

import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import g5.C0764g;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;

/* renamed from: j5.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0876n {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f13403a = "0123456789abcdef".toCharArray();

    public static String a(double d4) {
        StringBuilder sb = new StringBuilder(16);
        long doubleToLongBits = Double.doubleToLongBits(d4);
        for (int i9 = 7; i9 >= 0; i9--) {
            int i10 = (int) ((doubleToLongBits >>> (i9 * 8)) & 255);
            char[] cArr = f13403a;
            sb.append(cArr[(i10 >> 4) & 15]);
            sb.append(cArr[i10 & 15]);
        }
        return sb.toString();
    }

    public static void b(String str, boolean z8) {
        if (z8) {
            return;
        }
        Log.w("FirebaseDatabase", "Assertion failed: " + str);
    }

    public static void c(boolean z8) {
        b(StringUtils.EMPTY, z8);
    }

    public static C0871i d(String str) {
        String str2;
        try {
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            if (scheme == null) {
                throw new IllegalArgumentException("Database URL does not specify a URL scheme");
            }
            String host = parse.getHost();
            if (host == null) {
                throw new IllegalArgumentException("Database URL does not specify a valid host");
            }
            String queryParameter = parse.getQueryParameter("ns");
            if (queryParameter == null) {
                queryParameter = host.split("\\.", -1)[0].toLowerCase(Locale.US);
            }
            g5.o oVar = new g5.o();
            oVar.f12241a = host.toLowerCase(Locale.US);
            int port = parse.getPort();
            if (port != -1) {
                oVar.f12242b = scheme.equals("https") || scheme.equals("wss");
                oVar.f12241a += TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + port;
            } else {
                oVar.f12242b = true;
            }
            oVar.f12243c = queryParameter;
            int indexOf = str.indexOf("//");
            if (indexOf == -1) {
                throw new b5.d("Firebase Database URL is missing URL scheme");
            }
            String substring = str.substring(indexOf + 2);
            int indexOf2 = substring.indexOf("/");
            if (indexOf2 != -1) {
                int indexOf3 = substring.indexOf("?");
                str2 = indexOf3 != -1 ? substring.substring(indexOf2 + 1, indexOf3) : substring.substring(indexOf2 + 1);
            } else {
                str2 = StringUtils.EMPTY;
            }
            String replace = str2.replace("+", StringUtils.SPACE);
            AbstractC0877o.d(replace);
            C0871i c0871i = new C0871i();
            c0871i.f13398b = new C0764g(replace);
            c0871i.f13397a = oVar;
            return c0871i;
        } catch (Exception e9) {
            throw new b5.d(U4.e.h("Invalid Firebase Database url specified: ", str), e9);
        }
    }

    public static String e(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(str.getBytes("UTF-8"));
            return Base64.encodeToString(messageDigest.digest(), 2);
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 encoding is required for Firebase Database to run!");
        } catch (NoSuchAlgorithmException e9) {
            throw new RuntimeException("Missing SHA-1 MessageDigest provider.", e9);
        }
    }

    public static String f(String str) {
        String replace = str.indexOf(92) != -1 ? str.replace("\\", "\\\\") : str;
        if (str.indexOf(34) != -1) {
            replace = replace.replace("\"", "\\\"");
        }
        return "\"" + replace + '\"';
    }

    public static Integer g(String str) {
        boolean z8;
        if (str.length() > 11 || str.length() == 0) {
            return null;
        }
        int i9 = 0;
        if (str.charAt(0) == '-') {
            z8 = true;
            if (str.length() == 1) {
                return null;
            }
            i9 = 1;
        } else {
            z8 = false;
        }
        long j9 = 0;
        while (i9 < str.length()) {
            char charAt = str.charAt(i9);
            if (charAt < '0' || charAt > '9') {
                return null;
            }
            j9 = (j9 * 10) + (charAt - '0');
            i9++;
        }
        if (!z8) {
            if (j9 > 2147483647L) {
                return null;
            }
            return Integer.valueOf((int) j9);
        }
        long j10 = -j9;
        if (j10 < -2147483648L) {
            return null;
        }
        return Integer.valueOf((int) j10);
    }

    public static C0870h h() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        return new C0870h(taskCompletionSource.getTask(), new C0875m(taskCompletionSource));
    }
}
