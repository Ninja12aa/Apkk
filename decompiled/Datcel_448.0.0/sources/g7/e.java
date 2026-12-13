package g7;

import com.google.android.play.core.integrity.model.IntegrityErrorCode;
import java.util.HashMap;
import java.util.Map;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class e extends Exception {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f12302d = 0;

    /* renamed from: a, reason: collision with root package name */
    public final String f12303a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12304b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f12305c;

    public e(String str, String str2, Map map) {
        this.f12303a = str;
        this.f12304b = str2;
        if (map != null) {
            this.f12305c = map;
        } else {
            this.f12305c = new HashMap();
        }
        this.f12305c.put("code", str);
        this.f12305c.put("message", str2);
    }

    public static e a(b5.c cVar) {
        String str;
        String str2;
        int i9 = cVar.f9429a;
        if (i9 == -25) {
            str = "write-cancelled";
            str2 = "The write was canceled by the user.";
        } else if (i9 == -24) {
            str = "network-error";
            str2 = "The operation could not be performed due to a network error.";
        } else if (i9 == -4) {
            str = "disconnected";
            str2 = "The operation had to be aborted due to a network disconnect.";
        } else if (i9 == -3) {
            str = "permission-denied";
            str2 = "Client doesn't have permission to access the desired data.";
        } else if (i9 == -2) {
            str = "failure";
            str2 = "The server indicated that this operation failed.";
        } else if (i9 != -1) {
            switch (i9) {
                case IntegrityErrorCode.NONCE_TOO_SHORT /* -10 */:
                    str = "unavailable";
                    str2 = "The service is unavailable.";
                    break;
                case -9:
                    str = "overridden-by-set";
                    str2 = "The transaction was overridden by a subsequent set.";
                    break;
                case -8:
                    str = "max-retries";
                    str2 = "The transaction had too many retries.";
                    break;
                case -7:
                    str = "invalid-token";
                    str2 = "The supplied auth token was invalid.";
                    break;
                case -6:
                    str = "expired-token";
                    str2 = "The supplied auth token has expired.";
                    break;
                default:
                    str2 = "An unknown error occurred";
                    str = "unknown";
                    break;
            }
        } else {
            str = "data-stale";
            str2 = "The transaction needs to be run again with current data.";
        }
        if (str.equals("unknown")) {
            return b(cVar.f9430b);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("details", cVar.f9431c);
        return new e(str, str2, hashMap);
    }

    public static e b(String str) {
        String str2;
        HashMap hashMap = new HashMap();
        if (str == null) {
            str = "An unknown error occurred";
        }
        if (str.contains("Index not defined, add \".indexOn\"")) {
            str = str.replaceFirst("java.lang.Exception: ", StringUtils.EMPTY);
            str2 = "index-not-defined";
        } else if (str.contains("Permission denied") || str.contains("Client doesn't have permission")) {
            str2 = "permission-denied";
            str = "Client doesn't have permission to access the desired data.";
        } else {
            str2 = "unknown";
        }
        return new e(str2, str, hashMap);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f12304b;
    }
}
