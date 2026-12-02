package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zznq implements Supplier {
    private static zznq zza = new zznq();
    private final Supplier zzb = Suppliers.ofInstance(new zzns());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zznp) this.zzb.get();
    }

    public static boolean zza() {
        return ((zznp) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zznp) zza.get()).zzb();
    }
}
