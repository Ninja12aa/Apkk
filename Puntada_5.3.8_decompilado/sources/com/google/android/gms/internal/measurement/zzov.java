package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zzov implements Supplier {
    private static zzov zza = new zzov();
    private final Supplier zzb = Suppliers.ofInstance(new zzox());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzoy) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzoy) zza.get()).zza();
    }
}
