package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zznw implements Supplier {
    private static zznw zza = new zznw();
    private final Supplier zzb = Suppliers.ofInstance(new zzny());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zznv) this.zzb.get();
    }

    public static boolean zza() {
        return ((zznv) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zznv) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zznv) zza.get()).zzc();
    }
}
