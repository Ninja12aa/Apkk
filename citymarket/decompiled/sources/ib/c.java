package ib;

import aa.g;
import aa.k;
import fb.m;
import java.util.List;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final a f29464a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final c a(X509TrustManager x509TrustManager) {
            k.f(x509TrustManager, "trustManager");
            return m.f27882c.g().c(x509TrustManager);
        }
    }

    public abstract List a(List list, String str);
}
