package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
final class zzkn implements Iterator {
    final /* synthetic */ zzko zza;
    private int zzb = 0;

    zzkn(zzko zzkoVar) {
        this.zza = zzkoVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.zzb;
        zzko zzkoVar = this.zza;
        return i10 < zzkoVar.zza() - zzkoVar.zzb();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object[] objArr;
        int i10 = this.zzb;
        zzko zzkoVar = this.zza;
        if (i10 >= zzkoVar.zza() - zzkoVar.zzb()) {
            throw new NoSuchElementException();
        }
        zzko zzkoVar2 = this.zza;
        objArr = zzkoVar2.zzb.zzb;
        Object obj = objArr[zzkoVar2.zzb() + i10];
        this.zzb = i10 + 1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
