package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzbb implements Iterator {
    private Iterator zza;
    private final /* synthetic */ zzbc zzb;

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return (String) this.zza.next();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbb(zzbc zzbcVar) {
        Bundle bundle;
        this.zzb = zzbcVar;
        bundle = zzbcVar.zza;
        this.zza = bundle.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }
}
