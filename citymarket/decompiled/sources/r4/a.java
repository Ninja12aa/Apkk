package r4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.genexus.android.core.externalobjects.NetworkAPI;
import java.util.Collections;
import w3.d;

/* loaded from: classes.dex */
public class a extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectivityManager f33411a;

    /* renamed from: b, reason: collision with root package name */
    private final String f33412b;

    public a(ConnectivityManager connectivityManager, String str) {
        this.f33411a = connectivityManager;
        this.f33412b = str;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        NetworkInfo a10 = androidx.core.net.a.a(this.f33411a, intent);
        n2.a.a(context, NetworkAPI.OBJECT_NAME, this.f33412b, Collections.emptyList());
        d.c(context, a10);
    }
}
