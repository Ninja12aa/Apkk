package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zznr implements Supplier {
    private static zznr zza = new zznr();
    private final Supplier zzb = Suppliers.ofInstance(new zznt());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zznu) this.zzb.get();
    }

    public static boolean zza() {
        return ((zznu) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zznu) zza.get()).zzb();
    }
}
