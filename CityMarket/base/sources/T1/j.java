package T1;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkStateTracker.kt */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final String f7937a;

    static {
        String strG = androidx.work.l.g("NetworkStateTracker");
        Intrinsics.checkNotNullExpressionValue(strG, "tagWithPrefix(\"NetworkStateTracker\")");
        f7937a = strG;
    }

    @NotNull
    public static final R1.b a(@NotNull ConnectivityManager connectivityManager) {
        boolean zB;
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z10 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        try {
            NetworkCapabilities networkCapabilitiesA = W1.i.a(connectivityManager, W1.j.a(connectivityManager));
            zB = networkCapabilitiesA != null ? W1.i.b(networkCapabilitiesA, 16) : false;
        } catch (SecurityException e10) {
            androidx.work.l.e().d(f7937a, "Unable to validate active network", e10);
        }
        return new R1.b(z10, zB, connectivityManager.isActiveNetworkMetered(), (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) ? false : true);
    }
}
