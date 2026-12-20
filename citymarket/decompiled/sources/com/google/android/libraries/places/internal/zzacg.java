package com.google.android.libraries.places.internal;

import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
final class zzacg extends zzaci {
    final /* synthetic */ zzacp zza;
    private int zzb = 0;
    private final int zzc;

    zzacg(zzacp zzacpVar) {
        this.zza = zzacpVar;
        this.zzc = zzacpVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzack
    public final byte zza() {
        int i10 = this.zzb;
        if (i10 >= this.zzc) {
            throw new NoSuchElementException();
        }
        this.zzb = i10 + 1;
        return this.zza.zzb(i10);
    }
}
