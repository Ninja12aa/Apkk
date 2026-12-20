package r4;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.genexus.android.core.externalobjects.NetworkAPI;
import java.util.Collections;
import u3.g0;
import w3.d;

/* loaded from: classes.dex */
public class b extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    private final Context f33413a;

    /* renamed from: b, reason: collision with root package name */
    private final ConnectivityManager f33414b;

    /* renamed from: c, reason: collision with root package name */
    private final String f33415c;

    public b(Context context, ConnectivityManager connectivityManager, String str) {
        this.f33413a = context;
        this.f33414b = connectivityManager;
        this.f33415c = str;
    }

    private void a(Network network) {
        b(this.f33414b.getNetworkCapabilities(network));
    }

    private void b(NetworkCapabilities networkCapabilities) {
        n2.a.a(this.f33413a, NetworkAPI.OBJECT_NAME, this.f33415c, Collections.emptyList());
        d.b(this.f33413a, networkCapabilities);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        g0.f34465j.b("requestNetwork onAvailable()");
        a(network);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        g0.f34465j.b("requestNetwork onLinkPropertiesChanged()");
        a(network);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLosing(Network network, int i10) {
        g0.f34465j.b("requestNetwork onLosing()");
        a(network);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        g0.f34465j.b("requestNetwork onLost()");
        a(network);
    }
}
