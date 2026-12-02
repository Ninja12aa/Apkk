package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zzps implements Supplier {
    private static zzps zza = new zzps();
    private final Supplier zzb = Suppliers.ofInstance(new zzpu());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzpr) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzpr) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpr) zza.get()).zzb();
    }
}
