package okhttp3.internal.platform.android;

import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static boolean a(SocketAdapter socketAdapter, SSLSocketFactory sSLSocketFactory) {
        h.f(sSLSocketFactory, "sslSocketFactory");
        return false;
    }

    public static X509TrustManager b(SocketAdapter socketAdapter, SSLSocketFactory sSLSocketFactory) {
        h.f(sSLSocketFactory, "sslSocketFactory");
        return null;
    }
}
