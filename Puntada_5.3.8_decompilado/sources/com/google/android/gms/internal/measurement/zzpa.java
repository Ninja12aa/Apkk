package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zzpa implements Supplier {
    private static zzpa zza = new zzpa();
    private final Supplier zzb = Suppliers.ofInstance(new zzpc());

    public static double zza() {
        return ((zzoz) zza.get()).zza();
    }

    public static long zzb() {
        return ((zzoz) zza.get()).zzb();
    }

    public static long zzc() {
        return ((zzoz) zza.get()).zzc();
    }

    public static long zzd() {
        return ((zzoz) zza.get()).zzd();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzoz) this.zzb.get();
    }

    public static String zze() {
        return ((zzoz) zza.get()).zze();
    }

    public static boolean zzf() {
        return ((zzoz) zza.get()).zzf();
    }
}
