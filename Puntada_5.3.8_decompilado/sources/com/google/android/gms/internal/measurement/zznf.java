package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zznf implements Supplier {
    private static zznf zza = new zznf();
    private final Supplier zzb = Suppliers.ofInstance(new zznh());

    public static long zza() {
        return ((zzni) zza.get()).zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzni) this.zzb.get();
    }
}
