package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* loaded from: classes.dex */
public final class zzou implements Supplier {
    private static zzou zza = new zzou();
    private final Supplier zzb = Suppliers.ofInstance(new zzow());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzot) this.zzb.get();
    }

    public static boolean zza() {
        return ((zzot) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzot) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzot) zza.get()).zzc();
    }
}
