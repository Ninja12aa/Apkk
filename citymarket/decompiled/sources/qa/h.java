package qa;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: classes3.dex */
public abstract class h {
    public static HostnameVerifier a() {
        return HttpsURLConnection.getDefaultHostnameVerifier();
    }
}
