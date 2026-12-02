package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zznk implements Supplier {
    private static zznk zza = new zznk();
    private final Supplier zzb = Suppliers.ofInstance(new zznm());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zznj) this.zzb.get();
    }

    public static boolean zza() {
        return ((zznj) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zznj) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zznj) zza.get()).zzc();
    }

    public static boolean zzd() {
        return ((zznj) zza.get()).zzd();
    }

    public static boolean zze() {
        return ((zznj) zza.get()).zze();
    }
}
