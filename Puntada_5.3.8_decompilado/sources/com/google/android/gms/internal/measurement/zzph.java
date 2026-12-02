package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zzph implements Supplier {
    private static zzph zza = new zzph();
    private final Supplier zzb = Suppliers.ofInstance(new zzpj());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzpk) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzpk) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpk) zza.get()).zzb();
    }
}
