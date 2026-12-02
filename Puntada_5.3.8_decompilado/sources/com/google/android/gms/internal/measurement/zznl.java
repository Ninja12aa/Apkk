package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zznl implements Supplier {
    private static zznl zza = new zznl();
    private final Supplier zzb = Suppliers.ofInstance(new zznn());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzno) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzno) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzno) zza.get()).zzb();
    }
}
