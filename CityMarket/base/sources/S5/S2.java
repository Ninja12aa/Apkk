package S5;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.internal.measurement.P8;
import com.google.android.gms.internal.measurement.V6;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class S2 extends Z5 {
    public S2(p6 p6Var) {
        super(p6Var);
    }

    @Override // S5.Z5
    public final void k() {
    }

    public final boolean l() {
        i();
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f7124a.f7575a.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final void m(String str, C1045a6 c1045a6, P8 p10, P2 p11) {
        String str2 = c1045a6.f7218a;
        C1178s3 c1178s3 = this.f7124a;
        g();
        i();
        try {
            URL url = new URI(str2).toURL();
            this.f7088b.k0();
            byte[] bArrB = p10.b();
            V6 v10 = c1178s3.f7581g;
            C1178s3.m(v10);
            Map mapEmptyMap = c1045a6.f7219b;
            if (mapEmptyMap == null) {
                mapEmptyMap = Collections.emptyMap();
            }
            v10.t(new R2(this, str, url, bArrB, mapEmptyMap, p11));
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.c(N2.p(str), str2, "Failed to parse URL. Not uploading MeasurementBatch. appId");
        }
    }
}
