package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* loaded from: classes.dex */
final class zzjz implements Iterator<String> {
    final Iterator<String> zza;
    final /* synthetic */ zzka zzb;

    zzjz(zzka zzkaVar) {
        zzig zzigVar;
        this.zzb = zzkaVar;
        zzigVar = zzkaVar.zza;
        this.zza = zzigVar.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ String next() {
        return this.zza.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
