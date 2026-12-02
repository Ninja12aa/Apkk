package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zzpt implements Supplier {
    private static zzpt zza = new zzpt();
    private final Supplier zzb = Suppliers.ofInstance(new zzpv());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzpw) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzpw) zza.get()).zza();
    }
}
