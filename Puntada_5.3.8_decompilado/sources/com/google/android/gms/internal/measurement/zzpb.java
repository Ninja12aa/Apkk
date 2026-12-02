package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zzpb implements Supplier {
    private static zzpb zza = new zzpb();
    private final Supplier zzb = Suppliers.ofInstance(new zzpd());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzpe) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzpe) zza.get()).zza();
    }
}
