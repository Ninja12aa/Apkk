package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zznx implements Supplier {
    private static zznx zza = new zznx();
    private final Supplier zzb = Suppliers.ofInstance(new zznz());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzoa) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzoa) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzoa) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzoa) zza.get()).zzc();
    }
}
