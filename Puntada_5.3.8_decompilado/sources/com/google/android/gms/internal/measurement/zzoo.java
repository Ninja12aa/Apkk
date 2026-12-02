package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zzoo implements Supplier {
    private static zzoo zza = new zzoo();
    private final Supplier zzb = Suppliers.ofInstance(new zzoq());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzon) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzon) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzon) zza.get()).zzb();
    }
}
