package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
abstract class zzbn<T> implements Iterator<T> {
    int zzb;
    int zzc;
    int zzd;
    final /* synthetic */ zzbr zze;

    /* synthetic */ zzbn(zzbr zzbrVar, zzbj zzbjVar) {
        int i10;
        this.zze = zzbrVar;
        i10 = zzbrVar.zzf;
        this.zzb = i10;
        this.zzc = zzbrVar.zzf();
        this.zzd = -1;
    }

    private final void zzb() {
        int i10;
        i10 = this.zze.zzf;
        if (i10 != this.zzb) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzc >= 0;
    }

    @Override // java.util.Iterator
    public final T next() {
        zzb();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.zzc;
        this.zzd = i10;
        T zza = zza(i10);
        this.zzc = this.zze.zzg(this.zzc);
        return zza;
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzb();
        zzaq.zza(this.zzd >= 0, "no calls to next() since the last call to remove()");
        this.zzb += 32;
        zzbr zzbrVar = this.zze;
        zzbrVar.remove(zzbrVar.zzb[this.zzd]);
        this.zzc--;
        this.zzd = -1;
    }

    abstract T zza(int i10);
}
