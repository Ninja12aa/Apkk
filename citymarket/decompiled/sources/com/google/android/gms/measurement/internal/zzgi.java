package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import org.checkerframework.dataflow.qual.Pure;

/* loaded from: classes2.dex */
class zzgi implements zzgk {
    protected final zzfp zzs;

    zzgi(zzfp zzfpVar) {
        Preconditions.checkNotNull(zzfpVar);
        this.zzs = zzfpVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    @Pure
    public final zzz zzat() {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    @Pure
    public final zzem zzau() {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    @Pure
    public final zzfm zzav() {
        throw null;
    }

    public void zzaw() {
        this.zzs.zzav().zzaw();
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    @Pure
    public final Context zzax() {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    @Pure
    public final Clock zzay() {
        throw null;
    }

    public void zzg() {
        this.zzs.zzav().zzg();
    }
}
