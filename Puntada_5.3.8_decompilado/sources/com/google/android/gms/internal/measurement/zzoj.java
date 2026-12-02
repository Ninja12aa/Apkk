package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zzoj implements Supplier {
    private static zzoj zza = new zzoj();
    private final Supplier zzb = Suppliers.ofInstance(new zzol());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzom) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzom) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzom) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzom) zza.get()).zzc();
    }
}
