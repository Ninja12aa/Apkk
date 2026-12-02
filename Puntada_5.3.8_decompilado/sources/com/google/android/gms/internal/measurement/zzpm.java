package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zzpm implements Supplier {
    private static zzpm zza = new zzpm();
    private final Supplier zzb = Suppliers.ofInstance(new zzpo());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzpl) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzpl) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpl) zza.get()).zzb();
    }
}
