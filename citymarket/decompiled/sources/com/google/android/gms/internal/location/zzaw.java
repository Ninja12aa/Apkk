package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.location.LocationListener;

/* loaded from: classes.dex */
final class zzaw extends com.google.android.gms.location.zzat {
    private final ListenerHolder<LocationListener> zza;

    zzaw(ListenerHolder<LocationListener> listenerHolder) {
        this.zza = listenerHolder;
    }

    public final synchronized void zza() {
        this.zza.clear();
    }

    @Override // com.google.android.gms.location.zzaq
    public final synchronized void zza(Location location) {
        this.zza.notifyListener(new zzav(this, location));
    }
}
