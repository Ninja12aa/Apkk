package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zzne implements Supplier {
    private static zzne zza = new zzne();
    private final Supplier zzb = Suppliers.ofInstance(new zzng());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zznd) this.zzb.get();
    }

    public static boolean zza() {
        return ((zznd) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zznd) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zznd) zza.get()).zzc();
    }
}
