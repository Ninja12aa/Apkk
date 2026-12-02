package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zzpn implements Supplier {
    private static zzpn zza = new zzpn();
    private final Supplier zzb = Suppliers.ofInstance(new zzpp());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzpq) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzpq) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpq) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzpq) zza.get()).zzc();
    }

    public static boolean zzd() {
        return ((zzpq) zza.get()).zzd();
    }

    public static boolean zze() {
        return ((zzpq) zza.get()).zze();
    }
}
