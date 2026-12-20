package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class zzdb extends zzhn<zzdc, zzdb> implements zzix {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private zzdb() {
        super(r0);
        zzdc zzdcVar;
        zzdcVar = zzdc.zzj;
    }

    public final List<zzdg> zza() {
        return Collections.unmodifiableList(((zzdc) this.zza).zza());
    }

    public final int zzb() {
        return ((zzdc) this.zza).zzb();
    }

    public final zzdg zzc(int i10) {
        return ((zzdc) this.zza).zzc(i10);
    }

    public final zzdb zzd(int i10, zzdg zzdgVar) {
        if (this.zzb) {
            zzax();
            this.zzb = false;
        }
        zzdc.zzn((zzdc) this.zza, i10, zzdgVar);
        return this;
    }

    public final zzdb zze(int i10, zzdf zzdfVar) {
        if (this.zzb) {
            zzax();
            this.zzb = false;
        }
        zzdc.zzn((zzdc) this.zza, i10, zzdfVar.zzaA());
        return this;
    }

    public final zzdb zzf(zzdg zzdgVar) {
        if (this.zzb) {
            zzax();
            this.zzb = false;
        }
        zzdc.zzo((zzdc) this.zza, zzdgVar);
        return this;
    }

    public final zzdb zzg(zzdf zzdfVar) {
        if (this.zzb) {
            zzax();
            this.zzb = false;
        }
        zzdc.zzo((zzdc) this.zza, zzdfVar.zzaA());
        return this;
    }

    public final zzdb zzh(Iterable<? extends zzdg> iterable) {
        if (this.zzb) {
            zzax();
            this.zzb = false;
        }
        zzdc.zzp((zzdc) this.zza, iterable);
        return this;
    }

    public final zzdb zzi() {
        if (this.zzb) {
            zzax();
            this.zzb = false;
        }
        ((zzdc) this.zza).zze = zzhr.zzbE();
        return this;
    }

    public final zzdb zzj(int i10) {
        if (this.zzb) {
            zzax();
            this.zzb = false;
        }
        zzdc.zzr((zzdc) this.zza, i10);
        return this;
    }

    public final String zzk() {
        return ((zzdc) this.zza).zzd();
    }

    public final zzdb zzl(String str) {
        if (this.zzb) {
            zzax();
            this.zzb = false;
        }
        zzdc.zzs((zzdc) this.zza, str);
        return this;
    }

    public final boolean zzm() {
        return ((zzdc) this.zza).zze();
    }

    public final long zzn() {
        return ((zzdc) this.zza).zzf();
    }

    public final zzdb zzo(long j10) {
        if (this.zzb) {
            zzax();
            this.zzb = false;
        }
        zzdc.zzt((zzdc) this.zza, j10);
        return this;
    }

    public final long zzp() {
        return ((zzdc) this.zza).zzh();
    }

    public final zzdb zzq(long j10) {
        if (this.zzb) {
            zzax();
            this.zzb = false;
        }
        zzdc.zzu((zzdc) this.zza, j10);
        return this;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    /* synthetic */ zzdb(zzct zzctVar) {
        super(r1);
        zzdc zzdcVar;
        zzdcVar = zzdc.zzj;
    }
}
