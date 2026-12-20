package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import androidx.core.content.c;

/* loaded from: classes.dex */
final class zzev implements zzes {
    private static zzev zza;
    private final Context zzb;
    private final ContentObserver zzc;

    private zzev() {
        this.zzb = null;
        this.zzc = null;
    }

    static zzev zza(Context context) {
        zzev zzevVar;
        synchronized (zzev.class) {
            try {
                if (zza == null) {
                    zza = c.c(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new zzev(context) : new zzev();
                }
                zzevVar = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzevVar;
    }

    static synchronized void zzc() {
        Context context;
        synchronized (zzev.class) {
            try {
                zzev zzevVar = zza;
                if (zzevVar != null && (context = zzevVar.zzb) != null && zzevVar.zzc != null) {
                    context.getContentResolver().unregisterContentObserver(zza.zzc);
                }
                zza = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzes
    /* renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final String zze(final String str) {
        if (this.zzb == null) {
            return null;
        }
        try {
            return (String) zzeq.zza(new zzer(this, str) { // from class: com.google.android.gms.internal.measurement.zzet
                private final zzev zza;
                private final String zzb;

                {
                    this.zza = this;
                    this.zzb = str;
                }

                @Override // com.google.android.gms.internal.measurement.zzer
                public final Object zza() {
                    return this.zza.zzd(this.zzb);
                }
            });
        } catch (IllegalStateException | SecurityException e10) {
            String valueOf = String.valueOf(str);
            Log.e("GservicesLoader", valueOf.length() != 0 ? "Unable to read GServices for: ".concat(valueOf) : new String("Unable to read GServices for: "), e10);
            return null;
        }
    }

    final /* synthetic */ String zzd(String str) {
        return zzej.zza(this.zzb.getContentResolver(), str, null);
    }

    private zzev(Context context) {
        this.zzb = context;
        zzeu zzeuVar = new zzeu(this, null);
        this.zzc = zzeuVar;
        context.getContentResolver().registerContentObserver(zzej.zza, true, zzeuVar);
    }
}
