package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzap {
    private final zzbi<zzal> zza;
    private final Context zzb;
    private boolean zzc = false;
    private final Map<ListenerHolder.ListenerKey<LocationListener>, zzaw> zzd = new HashMap();
    private final Map<ListenerHolder.ListenerKey<Object>, zzat> zze = new HashMap();
    private final Map<ListenerHolder.ListenerKey<LocationCallback>, zzas> zzf = new HashMap();

    public zzap(Context context, zzbi<zzal> zzbiVar) {
        this.zzb = context;
        this.zza = zzbiVar;
    }

    private final zzas zzb(ListenerHolder<LocationCallback> listenerHolder) {
        zzas zzasVar;
        ListenerHolder.ListenerKey<LocationCallback> listenerKey = listenerHolder.getListenerKey();
        if (listenerKey == null) {
            return null;
        }
        synchronized (this.zzf) {
            try {
                zzasVar = this.zzf.get(listenerKey);
                if (zzasVar == null) {
                    zzasVar = new zzas(listenerHolder);
                }
                this.zzf.put(listenerKey, zzasVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzasVar;
    }

    @Deprecated
    public final Location zza() {
        this.zza.zza();
        return this.zza.zzb().zza();
    }

    public final void zzc() {
        synchronized (this.zzd) {
            try {
                for (zzaw zzawVar : this.zzd.values()) {
                    if (zzawVar != null) {
                        this.zza.zzb().zza(zzbe.zza(zzawVar, (zzai) null));
                    }
                }
                this.zzd.clear();
            } finally {
            }
        }
        synchronized (this.zzf) {
            try {
                for (zzas zzasVar : this.zzf.values()) {
                    if (zzasVar != null) {
                        this.zza.zzb().zza(zzbe.zza(zzasVar, (zzai) null));
                    }
                }
                this.zzf.clear();
            } finally {
            }
        }
        synchronized (this.zze) {
            try {
                for (zzat zzatVar : this.zze.values()) {
                    if (zzatVar != null) {
                        this.zza.zzb().zza(new zzl(2, null, zzatVar.asBinder(), null));
                    }
                }
                this.zze.clear();
            } finally {
            }
        }
    }

    public final void zzd() {
        if (this.zzc) {
            zza(false);
        }
    }

    public final Location zza(String str) {
        this.zza.zza();
        return this.zza.zzb().zza(str);
    }

    public final LocationAvailability zzb() {
        this.zza.zza();
        return this.zza.zzb().zzb(this.zzb.getPackageName());
    }

    private final zzaw zza(ListenerHolder<LocationListener> listenerHolder) {
        zzaw zzawVar;
        ListenerHolder.ListenerKey<LocationListener> listenerKey = listenerHolder.getListenerKey();
        if (listenerKey == null) {
            return null;
        }
        synchronized (this.zzd) {
            try {
                zzawVar = this.zzd.get(listenerKey);
                if (zzawVar == null) {
                    zzawVar = new zzaw(listenerHolder);
                }
                this.zzd.put(listenerKey, zzawVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzawVar;
    }

    public final void zzb(ListenerHolder.ListenerKey<LocationCallback> listenerKey, zzai zzaiVar) {
        this.zza.zza();
        Preconditions.checkNotNull(listenerKey, "Invalid null listener key");
        synchronized (this.zzf) {
            try {
                zzas remove = this.zzf.remove(listenerKey);
                if (remove != null) {
                    remove.zza();
                    this.zza.zzb().zza(zzbe.zza(remove, zzaiVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zza(PendingIntent pendingIntent, zzai zzaiVar) {
        this.zza.zza();
        this.zza.zzb().zza(new zzbe(2, null, null, pendingIntent, null, zzaiVar != null ? zzaiVar.asBinder() : null));
    }

    public final void zza(Location location) {
        this.zza.zza();
        this.zza.zzb().zza(location);
    }

    public final void zza(ListenerHolder.ListenerKey<LocationListener> listenerKey, zzai zzaiVar) {
        this.zza.zza();
        Preconditions.checkNotNull(listenerKey, "Invalid null listener key");
        synchronized (this.zzd) {
            try {
                zzaw remove = this.zzd.remove(listenerKey);
                if (remove != null) {
                    remove.zza();
                    this.zza.zzb().zza(zzbe.zza(remove, zzaiVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zza(zzai zzaiVar) {
        this.zza.zza();
        this.zza.zzb().zza(zzaiVar);
    }

    public final void zza(zzbc zzbcVar, PendingIntent pendingIntent, zzai zzaiVar) {
        this.zza.zza();
        this.zza.zzb().zza(zzbe.zza(zzbcVar, pendingIntent, zzaiVar));
    }

    public final void zza(zzbc zzbcVar, ListenerHolder<LocationCallback> listenerHolder, zzai zzaiVar) {
        this.zza.zza();
        zzas zzb = zzb(listenerHolder);
        if (zzb == null) {
            return;
        }
        this.zza.zzb().zza(new zzbe(1, zzbcVar, null, null, zzb.asBinder(), zzaiVar != null ? zzaiVar.asBinder() : null));
    }

    public final void zza(LocationRequest locationRequest, PendingIntent pendingIntent, zzai zzaiVar) {
        this.zza.zza();
        this.zza.zzb().zza(zzbe.zza(zzbc.zza(null, locationRequest), pendingIntent, zzaiVar));
    }

    public final void zza(LocationRequest locationRequest, ListenerHolder<LocationListener> listenerHolder, zzai zzaiVar) {
        this.zza.zza();
        zzaw zza = zza(listenerHolder);
        if (zza == null) {
            return;
        }
        this.zza.zzb().zza(new zzbe(1, zzbc.zza(null, locationRequest), zza.asBinder(), null, null, zzaiVar != null ? zzaiVar.asBinder() : null));
    }

    public final void zza(boolean z10) {
        this.zza.zza();
        this.zza.zzb().zza(z10);
        this.zzc = z10;
    }
}
