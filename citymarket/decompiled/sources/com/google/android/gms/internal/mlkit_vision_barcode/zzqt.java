package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Iterator;

/* loaded from: classes.dex */
final class zzqt implements Iterator<String> {
    final Iterator<String> zza;
    final /* synthetic */ zzqu zzb;

    zzqt(zzqu zzquVar) {
        zzpb zzpbVar;
        this.zzb = zzquVar;
        zzpbVar = zzquVar.zza;
        this.zza = zzpbVar.iterator();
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
