package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class zzas implements Iterator {
    final /* synthetic */ zzat zza;
    private int zzb = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzas(zzat zzatVar) {
        this.zza = zzatVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String str;
        int i6 = this.zzb;
        str = this.zza.zza;
        if (i6 < str.length()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        String str;
        String str2;
        int i6 = this.zzb;
        zzat zzatVar = this.zza;
        str = zzatVar.zza;
        if (i6 < str.length()) {
            str2 = zzatVar.zza;
            this.zzb = i6 + 1;
            return new zzat(String.valueOf(str2.charAt(i6)));
        }
        throw new NoSuchElementException();
    }
}
