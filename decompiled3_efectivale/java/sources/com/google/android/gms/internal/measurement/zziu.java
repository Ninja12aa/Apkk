package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class zziu extends zziw {
    final /* synthetic */ zzjd zza;
    private int zzb = 0;
    private final int zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zziu(zzjd zzjdVar) {
        this.zza = zzjdVar;
        this.zzc = zzjdVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zzb < this.zzc) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public final byte zza() {
        int i6 = this.zzb;
        if (i6 < this.zzc) {
            this.zzb = i6 + 1;
            return this.zza.zzb(i6);
        }
        throw new NoSuchElementException();
    }
}
