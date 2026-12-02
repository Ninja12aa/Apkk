package okhttp3.internal.platform.android;

import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
