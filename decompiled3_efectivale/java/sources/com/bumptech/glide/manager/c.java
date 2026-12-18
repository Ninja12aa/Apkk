package com.bumptech.glide.manager;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.manager.ConnectivityMonitor;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
