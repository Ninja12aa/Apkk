package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zzod implements Supplier {
    private static zzod zza = new zzod();
    private final Supplier zzb = Suppliers.ofInstance(new zzof());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzog) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzog) zza.get()).zza();
    }
}
