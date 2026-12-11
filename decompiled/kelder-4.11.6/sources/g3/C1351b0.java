package g3;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.internal.measurement.E4;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Collections;
import java.util.Map;

/* renamed from: g3.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1351b0 extends G1 {

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ int f9444V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1351b0(N1 n12, int i5) {
        super(n12);
        this.f9444V = i5;
    }

    @Override // g3.G1
    public final void F() {
        int i5 = this.f9444V;
    }

    public boolean G() {
        D();
        ConnectivityManager connectivityManager = (ConnectivityManager) ((C1396q0) this.f2277S).f9708S.getSystemService("connectivity");
        NetworkInfo networkInfo = null;
        if (connectivityManager != null) {
            try {
                networkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return networkInfo != null && networkInfo.isConnected();
    }

    public void J(String str, H1 h12, E4 e42, Z z2) {
        String str2;
        URL url;
        byte[] a3;
        C1390o0 c1390o0;
        Map map;
        String str3 = h12.f9179a;
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        C();
        D();
        try {
            url = new URI(str3).toURL();
            this.f9019T.j0();
            a3 = e42.a();
            c1390o0 = c1396q0.f9714Y;
            C1396q0.i(c1390o0);
            map = h12.f9180b;
            if (map == null) {
                map = Collections.EMPTY_MAP;
            }
            str2 = str;
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
            str2 = str;
        }
        try {
            c1390o0.O(new RunnableC1348a0(this, str2, url, a3, map, z2));
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9395X.c(X.K(str2), "Failed to parse URL. Not uploading MeasurementBatch. appId", str3);
        }
    }

    private final void H() {
    }

    private final void I() {
    }
}
