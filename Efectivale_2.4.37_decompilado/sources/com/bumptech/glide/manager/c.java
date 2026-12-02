package com.bumptech.glide.manager;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.manager.ConnectivityMonitor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c implements ConnectivityMonitorFactory {
    @Override // com.bumptech.glide.manager.ConnectivityMonitorFactory
    public ConnectivityMonitor a(Context context, ConnectivityMonitor.ConnectivityListener connectivityListener) {
        boolean z6;
        if (ContextCompat.a(context, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            return new b(context, connectivityListener);
        }
        return new h();
    }
}
