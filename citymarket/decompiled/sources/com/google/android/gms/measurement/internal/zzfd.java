package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* loaded from: classes2.dex */
public final class zzfd implements ServiceConnection {
    final /* synthetic */ zzfe zza;
    private final String zzb;

    zzfd(zzfe zzfeVar, String str) {
        this.zza = zzfeVar;
        this.zzb = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.zza.zza.zzau().zze().zza("Install Referrer connection returned with null binder");
            return;
        }
        try {
            com.google.android.gms.internal.measurement.zzf zzb = com.google.android.gms.internal.measurement.zze.zzb(iBinder);
            if (zzb == null) {
                this.zza.zza.zzau().zze().zza("Install Referrer Service implementation was not found");
            } else {
                this.zza.zza.zzau().zzk().zza("Install Referrer Service connected");
                this.zza.zza.zzav().zzh(new zzfc(this, zzb, this));
            }
        } catch (Exception e10) {
            this.zza.zza.zzau().zze().zzb("Exception occurred while calling Install Referrer API", e10);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.zza.zza.zzau().zzk().zza("Install Referrer Service disconnected");
    }
}
