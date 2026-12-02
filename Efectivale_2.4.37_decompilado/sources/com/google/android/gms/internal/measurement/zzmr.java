package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class zzmr implements Iterator {
    final Iterator zza;
    final /* synthetic */ zzms zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzmr(zzms zzmsVar) {
        zzkt zzktVar;
        this.zzb = zzmsVar;
        zzktVar = zzmsVar.zza;
        this.zza = zzktVar.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.zza.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
