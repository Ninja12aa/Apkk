package S5;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class W4 extends W3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f7140c = new byte[0];

    public W4(C1178s3 c1178s3) {
        super(c1178s3);
    }

    @Override // S5.W3
    public final boolean h() {
        return false;
    }

    public final boolean k() {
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
}
