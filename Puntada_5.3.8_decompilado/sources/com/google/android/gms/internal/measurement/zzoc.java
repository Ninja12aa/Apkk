package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zzoc implements Supplier {
    private static zzoc zza = new zzoc();
    private final Supplier zzb = Suppliers.ofInstance(new zzoe());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzob) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzob) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzob) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzob) zza.get()).zzc();
    }

    public static boolean zzd() {
        return ((zzob) zza.get()).zzd();
    }
}
